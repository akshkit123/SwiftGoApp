<?php

namespace App\Http\Controllers;

use App\Models\Category;
use App\Models\Product;
use App\Models\subCategory;
use Illuminate\Http\Request;

class ProductController extends Controller
{
    /**
     * Display a listing of the resource.
     */
    public function index()
    {
        //
        $data=Product::paginate(50);
        return view('product.index',compact('data'));
    }

    public function before() {
        $category=Category::get();
        return view('product.before',compact('category'));

    }

    /**
     * Show the form for creating a new resource.
     */
    public function create($id)
    {
        //

        $category=Category::find($id);
        $subcategory = subCategory::where('category_type',$category->category_name)->get();
        return view('product.create',compact('category','subcategory'));
    }

    /**
     * Store a newly created resource in storage.
     */
    public function store(Request $request)
    {
        //
        $request->validate([
            "product_name" => "required",
            "category_type" => "required",
            "subcategory_type" => "required",
            "product_sp" => "required | min:1 | numeric",
            "product_cp" => "required | min:1 | numeric",
            "product_qty" => "required",
            "product_dis" => "required | numeric",
            "product_desc" => "required",
            "product_mpic" => "required|mimes:jpeg,png,jpg,gif",
            "product_pic" => "required|mimes:jpeg,png,jpg,gif",
        ]);
        //Img code
        $mainimgName="product_mainpic_".time().".".$request->product_mpic->extension();
        $pimgName="product_pic_".time().".".$request->product_pic->extension();
        $request->product_mpic->move(public_path('img'), $mainimgName);
        $request->product_pic->move(public_path('img'), $pimgName);
        
         //insert code
        $product=new Product();
        $product->product_name=$request->product_name;
        $product->category_type=$request->category_type;
        $product->subcategory_type=$request->subcategory_type;
        $product->product_sp=$request->product_sp;
        $product->product_cp=$request->product_cp;
        $product->product_qty=$request->product_qty;
        $product->product_dis=$request->product_dis;
        $product->product_desc=$request->product_desc;
        $product->product_mpic="/img/".$mainimgName;
        $product->product_pic="/img/".$pimgName;
        $product->save();

        return redirect("product")->withSuccess("Insert successfully!!!");
    }

    /**
     * Display the specified resource.
     */
    public function show(Product $product)
    {
        //
        return view('product.show',compact('product'));
    }

    /**
     * Show the form for editing the specified resource.
     */
    public function edit(Product $product)
    {
        //
        $category=Product::find($product->_id);
        $subcategory = subCategory::where('category_type',$category->category_type)->get();
        return view("product.edit",compact('product','category','subcategory'));
    }

    /**
     * Update the specified resource in storage.
     */
    public function update(Request $request, Product $product)
    {
        //
        $request->validate([
            "product_name" => "required",
            // "category_type" => "required",
            "subcategory_type" => "required",
            "product_sp" => "required| min:1 | numeric",
            "product_cp" => "required| min:1 | numeric",
            "product_qty" => "required",
            "product_dis" => "required| numeric",
            "product_desc" => "required",
        ]);  
        



        //Img code
        // $table=Product::find($product->_id);
        $table = $product;
        if ($request->hasFile('product_mpic') && $request->hasFile('product_pic')) {
            $mainimgName = "product_mainpic_" . time() . "." . $request->product_mpic->extension();
            $pimgName = "product_pic_" . time() . "." . $request->product_pic->extension();
            $request->product_mpic->move(public_path('img'), $mainimgName);
            $request->product_pic->move(public_path('img'), $pimgName);
            $table->product_mpic = asset('img') . "/" . $mainimgName;
            $table->product_pic = asset('img') . "/" . $pimgName;
        }
        
        //insert code
        // $path = $request->file('product_mpic')->store('product_images', 'public');
        // $product->product_mpic = asset('storage/' . $path);

        $product->product_name=$request->product_name;
        // $product->category_type=$request->category_type;
        $product->subcategory_type=$request->subcategory_type;
        $product->product_sp=$request->product_sp;
        $product->product_cp=$request->product_cp;
        $product->product_qty=$request->product_qty;
        $product->product_dis=$request->product_dis;
        $product->product_desc=$request->product_desc;
        
        $table->save();

        return redirect("product")->withSuccess("Updated successfully!!!");
    }

    /**
     * Remove the specified resource from storage.
     */
    public function destroy(Product $product)
    {
        //
        $product->delete();
        return redirect("product")->withSuccess("Deleted successfully!!!");
    }

    public function getProductsBySubcategory(Request $request)
    {
        // Validate request
        if (!$request->has('subcategory_name')) {
            return response()->json(['error' => 'Subcategory Name is required'], 400);
        }

        $subcategoryName = $request->subcategory_name;

        // Fetch products where subcategory_type matches the subcategory name
        $products = Product::where('subcategory_type', $subcategoryName)->get();

        if ($products->isEmpty()) {
            return response()->json(['error' => 'No products found'], 404);
        }

        // Convert image paths to full URLs
        foreach ($products as $product) {
            $product->product_mpic = asset($product->product_mpic);
            $product->product_pic = asset($product->product_pic);
        }

        return response()->json(['products' => $products]);
    }
}