@include('header')

<div class="container">
  <div class="row">
    <form action="{{route('coupon.update',$coupon->_id)}}" method="POST" enctype="multipart/form-data">
      {{ csrf_field() }}
      @method('put')
      <div class="p-6 space-y-6">
        <div class="flex w-full items-center justify-between print:hidden">
          <h4 class="text-lg font-semibold text-default-900">Coupon Edit Form</h4>

          <ol aria-label="Breadcrumb" class="hidden min-w-0 items-center gap-2 whitespace-nowrap md:flex">
            <li class="text-sm">
              <a class="flex items-center gap-2 align-middle font-medium text-default-800 transition-all hover:text-primary" href="javascript:void(0)">
                SwiftGo
                <i class="h-4 w-4" data-lucide="chevron-right"></i>
              </a>
            </li>

            <li class="text-sm">
              <a class="flex items-center gap-2 align-middle font-medium text-default-800 transition-all hover:text-primary" href="javascript:void(0)">
                coupon
                <i class="h-4 w-4" data-lucide="chevron-right"></i>
              </a>
            </li>

            <li aria-current="page" class="truncate text-sm font-medium text-primary-600 hover:text-primary">
              Coupon Edit Form
            </li>
          </ol>
        </div>
        <div class="border border-default-200 rounded-lg">
          <div class="px-6 py-4 flex items-center justify-between gap-4">
            <h4 class="grow text-lg font-medium text-default-900">Coupon Edit Form </h4>
          </div>
          <div class="p-5 border-t border-dashed border-default-200">
            <div class="grid gap-6 mb-6">
              <div>
                <label class="block text-sm font-medium text-default-900 mb-2" for="categoryName">Coupon Code</label>
                <input id="category_name"  name="c_code" class="block w-full rounded-md py-2.5 px-4 text-default-800 text-sm focus:ring-transparent border-default-200 dark:bg-default-50" type="text" placeholder="Enter Your Coupon Code" style="border: 1px solid black" value="{{$coupon->c_code}}">
              </div>
              <span class="text-danger">
                @error('c_code')
                    {{ $message }}
                @enderror
              </span>

              <div>
                <label class="block text-sm font-medium text-default-900 mb-2" for="categoryName">Coupon Desc</label>
                <textarea class="block w-full rounded-md py-2.5 px-4 text-default-800 text-sm focus:ring-transparent border-default-200 dark:bg-default-50" value="{{ old('c_desc') }}" placeholder="Category Desc" name="c_desc" cols="30" rows="3" style="border: 1px solid black">{{$coupon->c_desc}}</textarea>
              </div>
              <span class="text-danger">
                @error('c_desc')
                    {{ $message }}
                @enderror
              </span>

              <div>
                <label class="block text-sm font-medium text-default-900 mb-2" for="categoryName">Coupon Discount Percentage</label>
                <input id="c_discount"  name="c_discount" class="block w-full rounded-md py-2.5 px-4 text-default-800 text-sm focus:ring-transparent border-default-200 dark:bg-default-50" type="number" placeholder="Enter Your Coupon Discount Percentage" style="border: 1px solid black" value="{{$coupon->c_discount}}">
              </div>
              <span class="text-danger">
                @error('c_discount')
                    {{ $message }}
                @enderror
              </span>

              <div>
                <label class="block text-sm font-medium text-default-900 mb-2" for="categoryName">Max Amount</label>
                <input id="c_max_amt"  name="c_max_amt" class="block w-full rounded-md py-2.5 px-4 text-default-800 text-sm focus:ring-transparent border-default-200 dark:bg-default-50" type="number" placeholder="Enter Your Max Amount" style="border: 1px solid black" value="{{$coupon->c_max_amt}}">
              </div>
              <span class="text-danger">
                @error('c_max_amt')
                    {{ $message }}
                @enderror
              </span>

              <div class="mb-3">
                <label class="block text-sm font-medium text-default-900 mb-2" for="c_pic">Coupon Pic</label>
                <input type="file" name="c_pic" id="c_pic" class="block w-full rounded-md py-2.5 px-4 text-default-800 text-sm focus:ring-transparent border-default-200 dark:bg-default-50" style="border: 1px solid black">

                @if (!@empty($coupon->c_pic) && file_exists(public_path($coupon->c_pic)))
                  <div class="mt-2">
                    <img src="{{ asset($coupon->c_pic) }}" height="100" width="100" alt="Current subcategory Pic" />
                  </div>
                @endif

                <span class="text-danger">
                  @error('c_pic')
                      {{ $message }}
                  @enderror
                </span>
              </div>

              <div class="flex flex-col gap-3">
                <h6 class="text-sm mb-2">Status</h6>
                
                <div class="flex items-center">
                  @if ($coupon->status)
                  <input class="w-9 h-5 flex items-center appearance-none bg-default-200 border-2 border-transparent rounded-full focus:ring-0 focus:ring-offset-0 cursor-pointer transition-colors ease-in-out duration-200 checked:bg-none before:content-[''] before:inline-block before:w-4 before:h-4 before:bg-white before:rounded-full before:translate-x-0 before:transform before:transition before:ease-in-out before:checked:translate-x-full before:duration-200 text-primary" type="checkbox" role="switch" id="flexSwitchCheckChecked" name="status" checked>
                  @else
                  <input class="w-9 h-5 flex items-center appearance-none bg-default-200 border-2 border-transparent rounded-full focus:ring-0 focus:ring-offset-0 cursor-pointer transition-colors ease-in-out duration-200 checked:bg-none before:content-[''] before:inline-block before:w-4 before:h-4 before:bg-white before:rounded-full before:translate-x-0 before:transform before:transition before:ease-in-out before:checked:translate-x-full before:duration-200 text-primary" type="checkbox" role="switch" id="flexSwitchCheckChecked" name="status">
                  @endif
                  <label class="ms-1.5" for="flexSwitchCheckChecked">Status</label>
                </div>
              </div>

              <div class="flex justify-end gap-4">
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