@include("header")
<div class="container">
  <div class="p-6 space-y-6">
    <div class="border border-default-200 rounded-lg bg-white dark:bg-default-50 h-fit">
      <div class="px-6 py-4 flex items-center justify-between gap-4">
        <h5 class="grow text-lg font-medium text-default-900">Create Product</h5>
        <div class="shrink hs-dropdown relative [--placement:bottom-right]">
          <button type="button" class="hs-dropdown-toggle h-8 w-8 inline-flex items-center justify-center bg-default-950/5 border border-default-200 rounded-full text-base focus:rotate-90 transition-all duration-500"><i class="ti ti-dots-vertical"></i></button>

          <div class="hs-dropdown-menu hs-dropdown-open:opacity-100 min-w-[180px] transition-[opacity,margin] mt-4 opacity-0 z-10 bg-white dark:bg-default-50 shadow-lg rounded-lg border border-default-100 p-1.5 hidden">
            <ul class="flex flex-col gap-1">
              <li>
                <a class="flex items-center font-normal text-default-600 py-2 px-3 transition-all hover:text-default-700 hover:bg-default-400/10 rounded" href="#">Action</a>
              </li>
              <li>
                <a class="flex items-center font-normal text-default-600 py-2 px-3 transition-all hover:text-default-700 hover:bg-default-400/10 rounded" href="#">Another Action</a>
              </li>
              <li>
                <a class="flex items-center font-normal text-default-600 py-2 px-3 transition-all hover:text-default-700 hover:bg-default-400/10 rounded" href="#">Somthing else here</a>
              </li>
            </ul>
          </div>
        </div>
      </div>

      <form action="{{ route('product.store') }}" method="POST" enctype="multipart/form-data">
        @csrf
        <div class="p-5 border-t border-dashed border-default-200">
          <div class="grid lg:grid-cols-3 gap-6">
            <div class="">
              <div class="product-dropzone dropzone h-60 mb-6" style="border: 1px solid black">
                <div class="fallback">
                  <input name="product_mpic" type="file" multiple="multiple">
                </div>
                <div class="dz-message needsclick w-full">
                  <div class="mb-3">
                    <svg  xmlns="http://www.w3.org/2000/svg"  width="24"  height="24"  viewBox="0 0 24 24"  fill="none"  stroke="currentColor"  stroke-width="2"  stroke-linecap="round"  stroke-linejoin="round"  class="icon icon-tabler icons-tabler-outline icon-tabler-photo-circle text-primary"><path stroke="none" d="M0 0h24v24H0z" fill="none"/><path d="M15 8h.01" /><path d="M4 15l4 -4c.928 -.893 2.072 -.893 3 0l5 5" /><path d="M14 14l1 -1c.928 -.893 2.072 -.893 3 0l2 2" /><path d="M3 12a9 9 0 0 0 9 9a9 9 0 0 0 9 -9a9 9 0 0 0 -9 -9a9 9 0 0 0 -9 9" /></svg>
                  </div>
  
                  <h5 class="text-xl text-default-600"><i class="ti ti-cloud-upload text-lg text-default-600"></i> Upload Image.</h5>
                  <p class="text-sm text-default-600 mb-2">Upload a cover image for your product.</p>
                  <p class="text-sm text-default-600">
                    File Format
                    <span class="text-default-800">jpeg, png</span>
                    Recommened Size
                    <span class="text-default-800">600x600 (1:1)</span>
                  </p>
                </div>
              </div>
  
              <h4 class="text-base font-medium text-default-800 mb-4">Additional Images</h4>
  
              <div class="product-dropzone dropzone h-60 mb-6" style="border: 1px solid black">
                <div class="fallback">
                  <input name="product_pic" type="file" multiple="multiple">
                </div>
                <div class="dz-message needsclick w-full">
                  <div class="mb-3">
                    <svg  xmlns="http://www.w3.org/2000/svg"  width="24"  height="24"  viewBox="0 0 24 24"  fill="none"  stroke="currentColor"  stroke-width="2"  stroke-linecap="round"  stroke-linejoin="round"  class="icon icon-tabler icons-tabler-outline icon-tabler-photo-circle text-primary"><path stroke="none" d="M0 0h24v24H0z" fill="none"/><path d="M15 8h.01" /><path d="M4 15l4 -4c.928 -.893 2.072 -.893 3 0l5 5" /><path d="M14 14l1 -1c.928 -.893 2.072 -.893 3 0l2 2" /><path d="M3 12a9 9 0 0 0 9 9a9 9 0 0 0 9 -9a9 9 0 0 0 -9 -9a9 9 0 0 0 -9 9" /></svg>
                  </div>
  
                  <h5 class="text-xl text-default-600"><i class="ti ti-cloud-upload text-lg text-default-600"></i> Upload Image.</h5>
                  <p class="text-sm text-default-600 mb-2">Upload a cover image for your product.</p>
                  <p class="text-sm text-default-600">
                    File Format
                    <span class="text-default-800">jpeg, png</span>
                    Recommened Size
                    <span class="text-default-800">600x600 (1:1)</span>
                  </p>
                </div>
              </div>
            </div>
  
            <div class="lg:col-span-2">
              <div class="grid lg:grid-cols-2 gap-6 mb-6">
                <div class="space-y-6">
                  <div>
                    <input class="block w-full rounded-md py-2.5 px-4 text-default-800 text-sm focus:ring-transparent border-default-200 dark:bg-default-50 mt-3" type="text" placeholder="Product Name" name="product_name" style="border: 1px solid black">
                  </div>
                  <span class="text-danger">
                    @error('product_name')
                        {{ $message }}
                    @enderror
                  </span>
  
                  <div class="relative">
                    <input class="block w-full rounded-md py-2.5 px-4 text-default-800 text-sm focus:ring-transparent border-default-200 dark:bg-default-50 mt-3" type="text" name="category_type" value="{{$category->category_name}}" style="border: 1px solid black">
                    {{-- <input type="text" name="category_type" value="{{$category->category_name}}" disabled/> --}}
                  </div>
                  <!-- End Select -->

                  <select id="subcategory_type" name="subcategory_type" class="block w-full rounded-md py-2.5 px-4 text-default-800 text-sm focus:ring-transparent border-default-200 dark:bg-default-50 mt-4" style="border: 1px solid black">
                    <option value="default">Select Sub Category Type</option>
                    @foreach ($subcategory as $item)
                      <option value="{{ $item->subcategory_name }}" data-category="{{ $item->subcategory_name }}">{{ $item->subcategory_name }}</option>
                    @endforeach
                  </select>
  
                  <div class="grid lg:grid-cols-2 gap-6">
                    <div>
                      <input class="block w-full rounded-md py-2.5 px-4 text-default-800 text-sm focus:ring-transparent border-default-200 dark:bg-default-50" type="text" placeholder="Selling Price" name="product_sp" style="border: 1px solid black">
                    </div>
  
                    <div>
                      <input class="block w-full rounded-md py-2.5 px-4 text-default-800 text-sm focus:ring-transparent border-default-200 dark:bg-default-50" type="text" placeholder="Cost Price" name="product_cp" style="border: 1px solid black">
                    </div>
                  </div>
  
                  <div>
                    <input class="block w-full rounded-md py-2.5 px-4 text-default-800 text-sm focus:ring-transparent border-default-200 dark:bg-default-50" type="number" placeholder="Quantity in Stock" name="product_qty" style="border: 1px solid black">
                  </div>

                  <div>
                    <input class="block w-full rounded-md py-2.5 px-4 text-default-800 text-sm focus:ring-transparent border-default-200 dark:bg-default-50" type="text" placeholder="Product Dis" name="product_dis" style="border: 1px solid black">
                  </div>
                  <span class="text-danger">
                    @error('product_dis')
                        {{ $message }}
                    @enderror
                  </span>

                  
                </div>
  
                <div class="space-y-6">
                  <div>
                    <textarea style="border: 1px solid black" class="block w-full rounded-md py-2.5 px-4 text-default-800 text-sm focus:ring-transparent border-default-200 dark:bg-default-50" rows="25" placeholder="Short Description" name="product_desc"></textarea>
                  </div>
                </div>
              </div>
            </div>
  
            <div class="lg:col-span-3">
              <div class="flex flex-wrap justify-end items-center gap-4">
                <div class="flex flex-wrap items-center gap-4">
                  {{-- <div class="hs-dropdown relative inline-flex [--placement:bottom-right]">
                    <button  type="button" class="hs-dropdown-toggle flex items-center gap-2 font-medium text-default-700 text-sm py-2.5 px-4 rounded-md bg-default-100 transition-all">
                      Save as Draft <i data-lucide="chevron-down" class="h-4 w-4"></i>
                    </button>
  
                    <div class="hs-dropdown-menu hs-dropdown-open:opacity-100 min-w-[200px] transition-[opacity,margin] mt-4 opacity-0 hidden z-20 bg-white shadow-[rgba(17,_17,_26,_0.1)_0px_0px_16px] rounded-lg border border-default-100 p-1.5 dark:bg-default-50">
                      <ul class="flex flex-col gap-1">
                        <li><a class="flex items-center gap-3 font-normal text-default-600 py-2 px-3 transition-all hover:text-default-700 hover:bg-default-100 rounded" href="javascript:void(0)">Publish</a></li>
                        <li><a class="flex items-center gap-3 font-normal text-default-600 py-2 px-3 transition-all hover:text-default-700 hover:bg-default-100 rounded" href="javascript:void(0)">Save as Darft</a></li>
                        <li><a class="flex items-center gap-3 font-normal text-default-600 py-2 px-3 transition-all hover:text-default-700 hover:bg-default-100 rounded" href="javascript:void(0)">Discard</a></li>
                      </ul><!-- end dropdown items -->
                    </div><!-- end dropdown menu -->
                  </div> --}}
                  <button type="submit" class="py-2.5 px-4 inline-flex rounded-lg text-sm font-medium bg-primary text-white transition-all hover:bg-primary-500">Save</button>
                </div>
              </div>
            </div>
          </div>
        </div>
      </form>
    </div>
  </div>
</div>
@include("footer")