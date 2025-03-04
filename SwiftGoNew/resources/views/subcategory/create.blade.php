@include('header')

<div class="container">
  <div class="row">
    <form action="{{ route('subcategory.store') }}" method="POST" enctype="multipart/form-data">
      {{ csrf_field() }}
      <div class="p-6 space-y-6">
        <div class="flex w-full items-center justify-between print:hidden">
          <h4 class="text-lg font-semibold text-default-900">Sub Category Add Form</h4>

          <ol aria-label="Breadcrumb" class="hidden min-w-0 items-center gap-2 whitespace-nowrap md:flex">
            <li class="text-sm">
              <a class="flex items-center gap-2 align-middle font-medium text-default-800 transition-all hover:text-primary" href="javascript:void(0)">
                GreenCart
                <i class="h-4 w-4" data-lucide="chevron-right"></i>
              </a>
            </li>

            <li class="text-sm">
              <a class="flex items-center gap-2 align-middle font-medium text-default-800 transition-all hover:text-primary" href="javascript:void(0)">
                Sub Category
                <i class="h-4 w-4" data-lucide="chevron-right"></i>
              </a>
            </li>

            <li aria-current="page" class="truncate text-sm font-medium text-primary-600 hover:text-primary">
              Sub Category Add Form
            </li>
          </ol>
        </div>
        <div class="border border-default-200 rounded-lg">
          <div class="px-6 py-4 flex items-center justify-between gap-4">
            <h4 class="grow text-lg font-medium text-default-900">Sub Category Add Form </h4>
          </div>

          <div class="p-5 border-t border-dashed border-default-200">
            <div class="grid gap-6 mb-6">

              {{-- <div class="relative">
                <select id="product-category" name="category_type" class="block w-full rounded-md py-2.5 px-4 text-default-800 text-sm focus:ring-transparent border-default-200 dark:bg-default-50" style="border: 1px solid black">
                  <option value="default">Select Category Type</option>
                  @foreach ($category as $item)
                    <option value="{{$item->category_name}}">{{$item->category_name}}</option>
                  @endforeach
                </select>

                @if(isset($category) && count($category) > 0)
                  <p>Categories are available</p>
                @else
                  <p>No categories found.</p>
                @endif
              </div> --}}
              <div class="relative">
                <select id="product-category" name="category_type" class="block w-full rounded-md py-2.5 px-4 text-default-800 text-sm focus:ring-transparent border-default-200 dark:bg-default-50" style="border: 1px solid black">
                  <option value="default">Select Category Type</option>
                  @foreach ($category as $item)
                    <option value="{{$item->category_name}}">{{$item->category_name}}</option>
                  @endforeach
                </select>


                <div class="absolute -inset-y-0 end-3 flex items-center">
                  <i class="ti ti-selector shrink text-base/none text-default-500"></i>
                </div>
              </div>
              
              <div>
                <label class="block text-sm font-medium text-default-900 mb-2" for="categoryName">Sub Category Name</label>
                <input id="category_name"  name="subcategory_name" class="block w-full rounded-md py-2.5 px-4 text-default-800 text-sm focus:ring-transparent border-default-200 dark:bg-default-50" type="text" placeholder="Enter Your First Name">
              </div>
              <span class="text-danger">
                @error('subcategory_name')
                    {{ $message }}
                @enderror
              </span>

              <div class="mb-3">
                <label class="block text-sm font-medium text-default-900 mb-2" for="categoryPic">Sub Category Pic</label>
                <input
                  class="block w-full rounded-md py-2.5 px-4 text-default-800 text-sm focus:ring-transparent border-default-200 dark:bg-default-50"  
                  type="file"
                  id="category_pic" 
                  name="subcategory_pic" 
                />
                <span class="text-danger">
                  @error('subcategory_pic')
                      {{ $message }}
                  @enderror
                </span>
              </div>

              <div class="flex justify-end gap-4">
                {{-- <button class="flex items-center justify-center gap-2 rounded-md bg-primary/10 px-6 py-2.5 text-center text-sm font-semibold text-primary shadow-sm transition-all duration-200 hover:bg-primary hover:text-white">
                  <i class="ti ti-arrow-back-up text-lg"></i>
                  Undo
                </button> --}}
                <button type="submit" class="flex items-center justify-center gap-2 rounded-md bg-primary px-6 py-2.5 text-center text-sm font-semibold text-white shadow-sm transition-all duration-200 hover:bg-primary-500">
                  <i class="ti ti-device-floppy text-lg"></i>
                  Save
                </button>
              </div>
          </div>
        </div>
      </div>
    </form>



    {{-- <form action="{{ route('category.store') }}" method="POST" enctype="multipart/form-data" class="space-y-5">
      {{ csrf_field() }}

      <div class="col-xl">
        <div class="card mt-4">
          <div class="card-header d-flex justify-content-between align-items-center">
            <h5 class="mb-0">Category Add Form</h5>
          </div>
          <div class="card-body">
            <div class="mb-3">
              <label class="form-label" for="basic-default-fullname">Category Name</label>
              <input 
                type="text" 
                class="form-control" 
                id="basic-default-fullname" 
                placeholder="Category" 
                name="category_name" 
                value="{{ old('category_name') }}"
              />
              <span class="text-danger">
                @error('category_name')
                    {{ $message }}
                @enderror
              </span>
            </div>

            <div class="mb-3">
              <label for="formFile" class="form-label">Category Pic</label>
              <input 
                class="form-control" 
                type="file" 
                id="formFile" 
                name="category_pic" 
              />
              <span class="text-danger">
                @error('category_pic')
                    {{ $message }}
                @enderror
              </span>
            </div>
            <button type="submit" class="btn btn-primary">Add</button>
          </div>
      
        </div>
      </div>
    </form> --}}
  </div>
</div>



@include('footer')