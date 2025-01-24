@include('header')
{{-- <div class="headings">
  <h1 style="font-size:50px;color:black">Product Details</h1>
</div> --}}
<section class="py-10">
  <div class="container">
    <div class="grid lg:grid-cols-12 gap-10">
      <div class="lg:col-span-4">
        <div class="grid grid-cols-1 gap-6">
          <div class="col-span-1">
            <div class="swiper product-swiper border border-default-200 rounded-xl">
              <div class="swiper-wrapper">
                <div class="swiper-slide">
                  <div class="h-full w-full flex items-center justify-center">
                    <img src="{{$product->product_mpic}}" alt="/img/no_image.jpg" class="h-full w-full mx-auto">
                  </div>
                </div>
              </div>
            </div>
            <!-- end swiper nav slide -->
          </div><!-- end grid-cols -->

          <div class="col-span-1">
            <div class="swiper product-swiper-pagination justify-center py-2">
              <div class="swiper-wrapper justify-center gap-2 w-full">
                <div class="swiper-slide cursor-pointer !w-16 !h-16 sm:!w-24 sm:!h-24 lg:!w-32 lg:!h-32 p-2 border border-default-200 rounded-lg ring-2 ring-transparent [&.swiper-slide-thumb-active]:border-primary [&.swiper-slide-thumb-active]:ring-primary">
                  <img src="{{$product->product_pic}}" alt="" class="w-full h-full rounded">
                </div>
              </div>
            </div>
            <!-- end swiper thumbnail slide -->
          </div><!-- end grid-cols -->
        </div><!-- end grid -->
      </div><!-- end grid-cols -->

      <div class="lg:col-span-8">
        <div class="">
          <h3 class="mb-4 font-semibold text-3xl text-default-800">
            {{$product->product_name}}
          </h3>
          <div class="my-6">
            <h6 class="text-base text-default-800 mb-2">
              <span>Product Desc : </span>
              <p class="text-base text-default-700 mb-4">{{$product->product_desc}}</p>
            </h6>
          </div>

          <div class="my-6">
            <h6 class="text-base text-default-800 mb-2">
              <span>Category : </span>
              <span class="text-default-400">{{$product->category_type}}</span>
            </h6>
          </div>
          <div class="my-6">
            <h6 class="text-base text-default-800 mb-2">
              <span>Sub Category : </span>
              <span class="text-default-400">{{$product->subcategory_type}}</span>
            </h6>
          </div>
          <div class="my-6">
            <h6 class="text-base text-default-800 mb-2">
              <span>Selling Price : </span>
              <span class="text-default-400">{{$product->product_sp}}</span>
            </h6>
          </div>
          <div class="my-6">
            <h6 class="text-base text-default-800 mb-2">
              <span>Cost Price : </span>
              <span class="text-default-400">{{$product->product_cp}}</span>
            </h6>
          </div>
          <div class="my-6">
            <h6 class="text-base text-default-800 mb-2">
              <span>Quantity: </span> 
              <span class="text-default-400">{{$product->product_qty}}</span>
            </h6>
          </div>
          <!-- end category && Tags -->
        </div>
      </div><!-- end grid-cols -->
    </div><!-- end grid -->
  </div><!-- end container -->
</section>

@include('footer')