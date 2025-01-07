@include('header')



<div class="container">
    <div class="row">
      <form action="{{ route('category.update', $category->_id) }}" method="POST" enctype="multipart/form-data">
        {{ csrf_field() }}
        @method('PUT')
        <div class="p-6 space-y-6">
          <div class="flex w-full items-center justify-between print:hidden">
            <h4 class="text-lg font-semibold text-default-900">Category Update Form</h4>
  
            <ol aria-label="Breadcrumb" class="hidden min-w-0 items-center gap-2 whitespace-nowrap md:flex">
              <li class="text-sm">
                <a class="flex items-center gap-2 align-middle font-medium text-default-800 transition-all hover:text-primary" href="javascript:void(0)">
                  GreenCart
                  <i class="h-4 w-4" data-lucide="chevron-right"></i>
                </a>
              </li>
  
              <li class="text-sm">
                <a class="flex items-center gap-2 align-middle font-medium text-default-800 transition-all hover:text-primary" href="javascript:void(0)">
                  Category
                  <i class="h-4 w-4" data-lucide="chevron-right"></i>
                </a>
              </li>
  
              <li aria-current="page" class="truncate text-sm font-medium text-primary-600 hover:text-primary">
                Category Update Form
              </li>
            </ol>
          </div>
          <div class="border border-default-200 rounded-lg">
            <div class="px-6 py-4 flex items-center justify-between gap-4">
              <h4 class="grow text-lg font-medium text-default-900">Category Update Form </h4>
            </div>
            <div class="p-5 border-t border-dashed border-default-200">
              <div class="grid gap-6 mb-6">
                <div>
                  <label class="block text-sm font-medium text-default-900 mb-2" for="categoryName">First Name</label>
                  <input id="category_name" value="{{$category->category_name}}"  name="category_name" class="block w-full rounded-md py-2.5 px-4 text-default-800 text-sm focus:ring-transparent border-default-200 dark:bg-default-50" type="text" placeholder="Enter Your First Name">
                </div>
                <span class="text-danger">
                  @error('category_name')
                      {{ $message }}
                  @enderror
                </span>
  
                <div class="mb-3">
                  <label class="block text-sm font-medium text-default-900 mb-2" for="categoryPic">Category Pic</label>
                  <input
                    class="block w-full rounded-md py-2.5 px-4 text-default-800 text-sm focus:ring-transparent border-default-200 dark:bg-default-50"  
                    type="file"
                    id="category_pic" 
                    name="category_pic" 
                  />

                  @if (!@empty($category->category_pic) && file_exists(public_path($category->category_pic)))
                    <div class="mt-2">
                      <img src="{{ asset($category->category_pic) }}" height="100" width="100" alt="Current Category Pic" />
                    </div>
                  @endif

                  <span class="text-danger">
                    @error('category_pic')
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
    </div>
</div>
@include('footer')