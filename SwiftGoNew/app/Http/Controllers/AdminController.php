<?php

namespace App\Http\Controllers;

use App\Models\Admin;
use App\Models\Banner;
use App\Models\Category;
use App\Models\Coupon;
use App\Models\Order;
use App\Models\Person;
use App\Models\Product;
use App\Models\subCategory;
use Illuminate\Support\Facades\Auth;
use Illuminate\Support\Facades\Hash;
use Illuminate\Http\Request;
use App\Models\User;
use App\Notifications\AdminActivityNotification;
use App\Models\Notification;

class AdminController extends Controller
{
    //

    public function open_login(){
        return view('login');
    }

    public function login(Request $request) {
        
        $request->validate([
            "email"=>"required",
            "password"=>"required",
        ]);
        $data=Admin::where("email",$request->email)->where("password",$request->password)->first();

        if(strcasecmp($request->email,"admin@gmail.com")==0 && strcasecmp($request->password,"admin")==0){
            return redirect('/home');
        }
        else if($data!=null){
            session()->put("user",$data);
            // Store login notification in MongoDB
            Notification::create([
                'admin_id' => $data->id,
                'message' => 'Admin logged in: ' . $data->fname . ' ' . $data->lname,
                'type' => 'login',
                'status' => 'unread',
                'created_at' => now(),
            ]);
            return redirect('/home');
        }else{
            return back()->withSuccess("Invalid Username/Password");
        }
    }


    public function open_register() {
        return view('register');
    }

    public function register(Request $request) {
        
        $request->validate([
            "fname"=> "required",
            "lname"=> "required",
            "role" => "required",
            "profileimg" => "required",
            "email"=>"required | email",
            "password"=>"required | min:8 | max:12",
            "securityque_type" => "required",
            "securityans_type" => "required",
            
        ]);

        //Img code
        $imgName="profileimg_".time().".".$request->profileimg->extension();
        $request->profileimg->move(public_path('img'),$imgName);

        $table = new Admin();
        $table->fname = $request->fname;
        $table->lname = $request->lname;
        $table->role = $request->role;
        $table->profileimg=asset('img')."/".$imgName;
        $table->email = $request->email;
        $table->password = $request->password;
        $table->securityque_type = $request->securityque_type;
        $table->securityans_type = $request->securityans_type;
        
        $table->save();

        // Store Notification in MongoDB
        Notification::create([
            'admin_id' => $table->id,
            'message' => "New Admin Registered: {$table->fname} {$table->lname}",
            'type' => 'registration',
            'status' => 'unread',
            'created_at' => now(),
        ]);
        
        return redirect('/')->withSuccess("Registered Success");
    }


    public function home() {
        $banner_count=Banner::count();
        $category_count=Category::count();
        $subcategory_count=subCategory::count();
        $coupon_count=Coupon::count();
        $order_count=Order::where('status',">=",1)->count();
        $person_count=Person::count();
        $product_count=Product::count();

        
        $totorder=Order::where('status','>=',1)->sum('tot_amount');
        $gst = $totorder * 0.12;
        $total=$gst+ $totorder +40;
        $orders=Order::where('status','>=',1)->latest()->get();
        return view('home',compact('banner_count','category_count','subcategory_count','coupon_count','order_count','person_count','product_count','orders','total'));
    }

    public function getallperson() {
        $data=Person::get();
        return view('person',compact('data'));
    }

    public function profile(Request $request) {

        $request->validate([
            "fname"=> "required",
            "lname"=> "required",
            "email"=>"required | email",
            "securityque_type" => "required",
            "securityans_type" => "required",
        ]);

        
        
        // $cats=Category::get();
        $user=session()->get('user');
        $table=Admin::find($user->_id)->first();

        $table->fname = $request->fname;
        $table->lname = $request->lname;
        $table->email = $request->email;
        $table->securityque_type = $request->securityque_type;
        $table->securityans_type = $request->securityans_type;

        if(isset($request->profileimg)) {
            $imgName="profileimg_".time().".".$request->profileimg->extension();
            $request->profileimg->move(public_path('img'),$imgName);
            $table->profileimg = "/img/".$imgName;
        }

        $table->save();


        session()->put('user',$table);
        return redirect("/home");
        
    }

    public function logout(){
        session()->flush();  // Clears all session data
        return redirect('/');
    }

    public function destroy($id)
    {
        $admin = Admin::find($id);
        if ($admin) {
            $admin->delete();
            session()->flush(); // Clear session
            return redirect('/register')->with('success', 'Admin profile deleted. Please register a new admin.');
            //return redirect()->route('/register')->with('success', 'Admin profile deleted. Please register a new admin.');
        }
        return redirect()->back()->with('error', 'Profile Delete successfully!!');
    }

    public function verifyEmail(Request $request)
    {
        $request->validate([
            'email' => 'required|email'
        ]);

        // Manually check if the email exists in MongoDB
        $user = Admin::where('email', $request->email)->first();

        if (!$user) {
            return back()->withErrors(['email' => 'This email is not registered.']);
        }

        // Proceed to the next step (security question)
        $email=$request->email;

        return view('security_question',compact('user'));
    }

    public function verifySecurityAnswer(Request $request) {
        // $request->validate([
        //     'securityque_type' => 'required',
        //     'securityans_type' => 'required',
        // ]);
    
        $user = Admin::where('email', $request->email)->first();
        // dd($user);
        if (strcasecmp($user->securityans_type,$request->securityans_type)==0) {
            return view('resetpassword',compact('user'));
        } else {
            return back()->withErrors(['securityans_type' => 'Incorrect security answer']);
        }
    }

    public function resetPassword(Request $request)
    {
        // $request->validate([
        //     'newpassword' => 'required|min:8|confirmed',
        //     'retypepassword' => 'required | same:newpassword'
        // ]);

        $user = Admin::find($request->id);
        
        if ($user) {
            $user->password =$request->newpassword;
            $user->save();
            return redirect('/')->with('success', 'Password reset successfully!');
        } else {
            return back()->withErrors(['email' => 'User not found.']);
        }
    }
    
    public function changePass(Request $request)
    {
        // Validate input
        $request->validate([
            "old_password" => "required",
            "new_password" => "required|min:8|max:12",
            "confirm_password" => "required|same:new_password",
        ]);

        // Get the admin from session and refresh from database
        $admin = Admin::find(session()->get('user')->id);
        if (!$admin) {
            return back()->withErrors(['error' => 'Admin not found or not logged in']);
        }

        // Check if old password is correct
        if (strcmp(trim($request->old_password), $admin->password)) {
            return back()->withErrors(['old_password' => 'Old password is incorrect']);
        }

        // Update password
        $admin->password = $request->new_password; // Storing as plain text (insecure)  

        try {
            $admin->save();

            // Logout the user and clear session
            session()->forget('user'); 
            auth()->logout();  // Ensure Laravel auth is used

            // Redirect to login with success message
            return redirect('/')->with('success', 'Password changed successfully! Please log in again.');
        } catch (\Exception $e) {
            return back()->withErrors(['error' => 'Failed to update password: ' . $e->getMessage()]);
        }
    }

    public function notification() {
        $notifications = Admin::user()->notifications;
        return view('home', compact('notifications'));
    }

    
}
