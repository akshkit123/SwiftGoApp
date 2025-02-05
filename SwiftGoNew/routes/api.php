<?php

use App\Http\Controllers\ProductController;
use App\Http\Controllers\SubCategoryController;
use App\Models\Notification;
use Illuminate\Http\Request;
use Illuminate\Support\Facades\Route;

/*
|--------------------------------------------------------------------------
| API Routes
|--------------------------------------------------------------------------
|
| Here is where you can register API routes for your application. These
| routes are loaded by the RouteServiceProvider and all of them will
| be assigned to the "api" middleware group. Make something great!
|
*/

Route::middleware('auth:sanctum')->get('/user', function (Request $request) {
    return $request->user();
});

Route::get('/notifications', function () {
    return response()->json(Notification::where('status', 'unread')->orderBy('created_at', 'desc')->get());
});

Route::post('/notifications/mark-all-read', function () {
    Notification::where('status', 'unread')->update(['status' => 'read']);
    return response()->json(['message' => 'Notifications marked as read']);
});

Route::get('/getSubcategories', [SubCategoryController::class, 'getSubcategories']);
Route::get('/getProductsBySubcategory', [ProductController::class, 'getProductsBySubcategory']);