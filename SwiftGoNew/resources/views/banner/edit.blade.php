@include('header')

<div class="container">
  <div class="row">
    <form action="{{ route('banner.update', $banner->_id) }}" method="POST" enctype="multipart/form-data">
      {{ csrf_field() }}
      @method("PUT")
      <div class="p-6 space-y-6">
        <div class="flex w-full items-center justify-between print:hidden">
          <h4 class="text-lg font-semibold text-default-900">Banner Add Form</h4>

          <ol aria-label="Breadcrumb" class="hidden min-w-0 items-center gap-2 whitespace-nowrap md:flex">
            <li class="text-sm">
              <a class="flex items-center gap-2 align-middle font-medium text-default-800 transition-all hover:text-primary" href="javascript:void(0)">
                GreenCart
                <i class="h-4 w-4" data-lucide="chevron-right"></i>
              </a>
            </li>

            <li class="text-sm">
              <a class="flex items-center gap-2 align-middle font-medium text-default-800 transition-all hover:text-primary" href="javascript:void(0)">
                Banner
                <i class="h-4 w-4" data-lucide="chevron-right"></i>
              </a>
            </li>

            <li aria-current="page" class="truncate text-sm font-medium text-primary-600 hover:text-primary">
              Banner Update Form
            </li>
          </ol>
        </div>
        <div class="border border-default-200 rounded-lg">
          <div class="px-6 py-4 flex items-center justify-between gap-4">
            <h4 class="grow text-lg font-medium text-default-900">Banner Update Form </h4>
          </div>
          <div class="p-5 border-t border-dashed border-default-200">
            <div class="grid gap-6 mb-6">
              <div class="mb-3">
                <label class="block text-sm font-medium text-default-900 mb-2" for="categoryPic">Banner Pic</label>
                <input
                  class="block w-full rounded-md py-2.5 px-4 text-default-800 text-sm focus:ring-transparent border-default-200 dark:bg-default-50"  
                  type="file"
                  name="banner_pic" 
                />

                @if (!@empty($banner->banner_pic) && file_exists(public_path($banner->banner_pic)))
                  <div class="mt-2">
                    <img src="{{ asset($banner->banner_pic) }}" height="100" width="100" alt="Current subcategory Pic" />
                  </div>
                @endif

                <span class="text-danger">
                  @error('banner_pic')
                      {{ $message }}
                  @enderror
                </span>
              </div>
              
              <div class="flex flex-col gap-3">
                <h6 class="text-sm mb-2">Status</h6>
                
                <div class="flex items-center">
                  @if ($banner->status)
                  <input class="w-9 h-5 flex items-center appearance-none bg-default-200 border-2 border-transparent rounded-full focus:ring-0 focus:ring-offset-0 cursor-pointer transition-colors ease-in-out duration-200 checked:bg-none before:content-[''] before:inline-block before:w-4 before:h-4 before:bg-white before:rounded-full before:translate-x-0 before:transform before:transition before:ease-in-out before:checked:translate-x-full before:duration-200 text-primary" type="checkbox" role="switch" id="flexSwitchCheckChecked" name="status" checked>
                  @else
                  <input class="w-9 h-5 flex items-center appearance-none bg-default-200 border-2 border-transparent rounded-full focus:ring-0 focus:ring-offset-0 cursor-pointer transition-colors ease-in-out duration-200 checked:bg-none before:content-[''] before:inline-block before:w-4 before:h-4 before:bg-white before:rounded-full before:translate-x-0 before:transform before:transition before:ease-in-out before:checked:translate-x-full before:duration-200 text-primary" type="checkbox" role="switch" id="flexSwitchCheckChecked" name="status">
                  @endif
                  <label class="ms-1.5" for="flexSwitchCheckChecked">Status</label>
                </div>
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