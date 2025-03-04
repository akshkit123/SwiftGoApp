<?php

namespace App\Http\Controllers;

use App\Models\Category;
use App\Models\subCategory;
use Illuminate\Http\Request;

class SubCategoryController extends Controller
{
    /**
     * Display a listing of the resource.
     */
    public function index()
    {
        //
        $data=subCategory::get();
        return view('subcategory.index',compact('data'));
    }

    /**
     * Show the form for creating a new resource.
     */
    public function create()
    {
        //
        $category=Category::get();
        return view('subcategory.create', compact('category'));
    }

    /**
     * Store a newly created resource in storage.
     */
    public function store(Request $request)
    {
        //
        $request->validate(
            [
                "subcategory_name"=>"required | unique:categories",
                "subcategory_pic"=>"required"
            ]
        );
        //Img code
        $imgName="subcategory_".time().".".$request->subcategory_pic->extension();
        $request->subcategory_pic->move(public_path('img'),$imgName);

         //insert code
        $subcategory=new subCategory();
        $subcategory->category_type=$request->category_type;
        $subcategory->subcategory_name=$request->subcategory_name;
        $subcategory->subcategory_pic=asset('img')."/".$imgName;
        $subcategory->save();

        return redirect("subcategory")->withSuccess("Insert successfully!!!");
    }

    /**
     * Display the specified resource.
     */
    public function show(subCategory $subCategory)
    {
        //
    }

    /**
     * Show the form for editing the specified resource.
     */
    public function edit( $id)
    {
        //
        $category=Category::get();
        $subCategory=subCategory::find($id);
        return view("subcategory.edit",compact('subCategory','category'));
    }

    /**
     * Update the specified resource in storage.
     */
    public function update(Request $request,$id)
    {
        //
        $request->validate(
            [
                "subcategory_name"=>"required",
                
            ]
        );
        //Img code
        $table=subCategory::find($id);
        // $table=subCategory::find($subcategory->_id);
        if(isset($request->subcategory_pic)){
            $imgName="subcategory_".time().".".$request->subcategory_pic->extension();
            $request->subcategory_pic->move(public_path('img'),$imgName);
            $table->subcategory_pic=asset('img')."/".$imgName;
        }
      

         //insert code
        $table->subcategory_name=$request->subcategory_name;
        $table->category_type=$request->category_type;

        
        $table->save();

        return redirect("subcategory")->withSuccess("Updated successfully!!!");
    }

    /**
     * Remove the specified resource from storage.
     */
    public function destroy( $id)
    {
        //
        subCategory::find($id)->delete();
        return redirect("subcategory")->withSuccess("Deleted successfully!!!");
    }

    /**
     * ✅ API: Get Subcategories by Category Name
     */
    public function getSubcategories(Request $request)
    {
        $categoryName = $request->query('category_name'); // Get category_name from URL
        if (!$categoryName) {
            return response()->json(['error' => 'category_name parameter is required'], 400);
        }

        // Fetch subcategories where category_type matches categoryName
        $subcategories = subCategory::where('category_type', $categoryName)->get();

        if ($subcategories->isEmpty()) {
            return response()->json(['error' => 'No subcategories found'], 404);
        }

         // ✅ Convert image paths to full URLs
    foreach ($subcategories as $subcategory) {
        $subcategory->subcategory_pic = url($subcategory->subcategory_pic);
    }

        return response()->json(['subcategories' => $subcategories]);
    }
}
