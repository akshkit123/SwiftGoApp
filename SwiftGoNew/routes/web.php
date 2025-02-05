<?php

use App\Http\Controllers\AdminController;
use App\Http\Controllers\CategoryController;
use App\Http\Controllers\BannerController;
use App\Http\Controllers\CouponController;
use App\Http\Controllers\ApiController;
use App\Http\Controllers\NotificationController;
use App\Http\Controllers\OrderController;
use App\Http\Controllers\ProductController;
use App\Http\Controllers\SubCategoryController;
use App\Models\Admin;
use App\Models\Notification;
use App\Models\SubCategory;
use Illuminate\Http\Request;
use Illuminate\Support\Facades\Route;

/*
|--------------------------------------------------------------------------
| Web Routes
|--------------------------------------------------------------------------
|
| Here is where you can register web routes for your application. These
| routes are loaded by the RouteServiceProvider and all of them will
| be assigned to the "web" middleware group. Make something great!
|
*/


//Register
Route::get('/register', function () {
    return view('register');
});
Route::post('/register_user',[AdminController::class,'register']);

//login
Route::get('/', function () {
    return view('login');
});
Route::post('/login_user',[AdminController::class,'login']);

//forget password
Route::get('/forgetpass', function () {
    return view('forgetpassword');
});
Route::post('/verify_email', [AdminController::class, 'verifyEmail']);

//Reset password
Route::get('/resetpass', function () {
    return view('resetpassword');
});
Route::post('/reset_password', [AdminController::class, 'resetPassword']);

//Change password
Route::get('/changepass', function () {
    return view('changepassword');
});
Route::post('/changepass_user',[AdminController::class,'changepass']);

//Que/Ans security
Route::get('/security_question', function () {
    return view('security_question');
});
Route::post('/verify_security_answer', [AdminController::class, 'verifySecurityAnswer']);


//Home
Route::get('/home', [AdminController::class,'home']);

// category
Route::resource("/category",CategoryController::class);

// subcategory
Route::resource("/subcategory",SubCategoryController::class);
Route::get('/getSubcategories', [SubCategoryController::class, 'getSubcategories']);

Route::get('/get-subcategories', function (Request $request) {
    $subcategories = SubCategory::where('category_id', $request->category_id)->get();
    return response()->json($subcategories);
});

// Banner
Route::resource("/banner",BannerController::class);

//coupon
Route::resource('/coupon',CouponController::class);

//order
Route::get('/order', [OrderController::class,'index']);
Route::get('/ostatus/{id}',[OrderController::class,'status']);

//Api
Route::post('/api_register',[ApiController::class,'register_user']);
Route::post('/api_login',[ApiController::class,'login_user']);
Route::get('/api_data', [ApiController::class,'getData']);
Route::post('/addorder',[ApiController::class,'add_order']);
Route::post('/getorder',[ApiController::class,'getOrder']);
Route::post('/updateqty',[ApiController::class,'updateQty']);
Route::post('/removeorder',[ApiController::class,'removeorder']);
Route::post('/confirmorder',[ApiController::class,'confirmOrder']);
Route::post('/applycoupon',[ApiController::class,'getCouponFromCode']);
Route::post('/orderhistory',[ApiController::class,'getOrderhistory']);
Route::post('/api_edituser',[ApiController::class,'personeditprofile']);

//product
Route::resource("/product",ProductController::class);
Route::get('/before',[ProductController::class,'before']);
Route::get('/product/create/{id}',[ProductController::class,'create']);

//profile
Route::get('/profileindex', function () {
    return view('profileindex');
});

Route::get('/profileEdit', function () {
    return view('profileEdit');
});

Route::post('/profile',[AdminController::class,'profile']);

//person
Route::get('/person',[AdminController::class,'getallperson']);

//logout
Route::get('/logout', [AdminController::class,'logout']);

//admin profile Delete
Route::delete('/profile/{id}', [AdminController::class, 'destroy'])->name('profile.destroy');

//Notification
Route::get('/notifications', [NotificationController::class, 'fetchNotifications']);
Route::post('/notifications/mark-read', [NotificationController::class, 'markAsRead']);
Route::get('/notifications', function () {
    return response()->json(Notification::orderBy('created_at', 'desc')->get());
});



