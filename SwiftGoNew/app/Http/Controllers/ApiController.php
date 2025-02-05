<?php

namespace App\Http\Controllers;

use App\Models\Banner;
use App\Models\Category;
use App\Models\Coupon;
use App\Models\Order;
use Illuminate\Http\Request;
use App\Models\Person;
use App\Models\PinCode;
use App\Models\Product;
use Carbon\Carbon;

class ApiController extends Controller
{
    //
    public function register_user(Request $request){

        if(!isset($request->username) ||
        !isset($request->password) ||
        !isset($request->email) ||
        !isset($request->mobileno)){

            return 
            [
                "status"=>false,
                "message"=>"Not Sufficient Parameter",
                "person"=>null
            ];
        }else{
            // $request->validate([
            //     "username"=>"required",
            //     "mobileno"=>"required | numeric | digits:10",
            //     "email"=>"required | email",
            //     "password"=>"required | min:6 | max:10"
            // ]);

            $table=new Person();
            $table->username=$request->username;
            $table->email=$request->email;
            $table->mobileno=$request->mobileno;
            $table->password=$request->password;
            $table->status=true;
            $table->save();

            return
            [
                "status"=>true,
                "message"=>"Registered Successfully!!!",
                "person"=>$table
            ];

        }

    }

    public function login_user( Request $request)  {
        if(isset($request->email) && isset($request->password))
        {
            $table = Person::where('email', $request->email)->
                            where('password', $request->password)->first();
            if(isset($table)){
                return[
                    'status' => 'true',
                    'message' => 'User Found',
                    'person' => $table
                ];
            }else{
                return[
                    'status' => 'false',
                    'message' => 'User Not Found',
                    'person' => null
                ];
            }
        }else{
            return[
                'status' => 'false',
                'message' => 'Insufficient Parameter',
                'person' => null
            ];
        }
    }

    public function getData() {
        $bannerData = Banner::where('status',true)->get();
        $couponData = Coupon::where('status',true)->get();
        $productData = Product::get();
        $categoryData = Category::get();
        //$pincodeData = PinCode::get();

        return[
            'status' => true,
            'message' =>"Data Get Success",
            'banner' => $bannerData,
            'coupon' => $couponData,
            'product' => $productData,
            'category' => $categoryData,    
            //'pincode' => $pincodeData
        ];
    }

    public function add_order(Request $request) {
        $uid=$request->uid;
        $pid=$request->pid;
        $data=Order::where('uid',$uid)
        ->where('pid',$pid)
        ->where('status',0)->first();
        if($data==null){
            $table=new Order();
            $product=Product::find($pid);
            $table->pid=$pid;
            $table->uid=$uid;
            $table->pname=$product->product_name;
            $table->pic1=$product->product_mpic;
            $table->qty=1;
            $table->amount=(int)$product->product_sp;
            $table->amount=(int)$product->product_sp;
            $table->tot_amount=(int)$product->product_sp;
            $table->c_discount=(int)$request->product_dis;
            $table->date=$request->date;
            $table->time=$request->time;
            $table->status=0;
            $table->c_o=$request->c_o;

            $table->c_code=$request->c_code;
            $table->address=$request->address;
            $table->save();


            $data=Order::where('uid',$uid)
           
            ->where('status',0)->get();
            return [
                "status"=>true,
                "message"=>"Added to cart",
                "order"=>$data
            ];
        }
        else{
            $data->qty=$data->qty+1;
            $data->tot_amount=(int)$request->qty * (int) $data->amount;
            $data->save();
            $data=Order::where('uid',$uid)
            
            ->where('status',0)->get();

            return [
                "status"=>true,
                "message"=>"Added to cart",
                "order"=>$data
            ];

            
        }
    }

    public function getOrder(Request $request) {

        $data=Order::where('uid',$request->uid)
        ->where('status',0)->get();
        
        return [
            "status"=>true,
            "message"=>"Added to cart",
            "order"=>$data
        ];
        
    }

    public function updateQty(Request $request){

        $id=$request->id;
        $uid=$request->uid;
        $data=Order::where('id',$id)->first();

        $data->qty=(int)$request->qty;
        $data->tot_amount=(int)$request->qty * (int) $data->amount;
        $data->save();


        $data=Order::where('uid',$uid)
        ->where('status',0)->get();
        return [
            "status"=>true,
            "message"=>"update to cart",
            "order"=>$data
        ];
    }

    public function removeorder(Request $request)  {
        $id = $request->id;
        $uid= $request->uid;
        if(isset($id)){
            Order::find($id)->delete();
            $data=Order::where('uid',$uid)->where('status',0)->get();
            return[
                "status"=>true,
                "message"=>"Remove from cart",
                "order"=>$data
            ];
        }
        
    }

    public function confirmOrder(Request $request)  {
        $uid=$request->uid;
        $time = Carbon::now()->format('H:i');
        $date = Carbon::now()->format('d/m/Y'); 

         $data=Order::where('uid',$uid)
        ->where('status',0)->get();
        foreach($data as $item){
            $item->status=1;
            $item->address=$request->address;
            $item->c_code=$request->c_code;
            $item->c_o=$request->c_o;
            $item->time=$time;
            $item->date=$date;
            $item->c_discount=$request->c_discount;
            $item->save();
        } 
        $data=Order::where('uid',$uid)
        ->where('status',0)->get(); 
        return [
            "status"=>true,
            "message"=>"Order placed successfully",
            "order"=>$data
        ];
    }

    public function getCouponFromCode(Request $request) {
        if(isset($request->code)) {
            $table = coupon::where('c_code',$request->code)->first(); 

            if(isset($table)) {
                return [
                    'status' => true,
                    'message' => 'Coupon Applyed',
                    'coupon_data' => $table
                ];
            } else {
                return [
                    'status' => false,
                    'message' => 'Invalid Coupon Code',
                    'coupon_data' => null
                ];
            }
        } else {
            return [
                'status' => false,
                'message' => 'Insufficient parameters',
                'coupon_data' => null
            ];
        }
    }

    public function getOrderhistory(Request $request) {

        $data=Order::where('uid',$request->uid)
        ->where('status','>=',1)->get();
        return [
            "status"=>true,
            "message"=>"getting cart",
            "order"=>$data
        ];
    }

    public function personeditprofile(Request $request){

        $user=Person::find($request->uid);
        $user->email=$request->email;
        $user->mobileno=$request->mobileno;
        $user->username=$request->username;

        $user->save();

        return
        [
            "status" => true,
            "message" => "profile updated Successfully!!!",
            "person" => $user
        ];
    }


}
