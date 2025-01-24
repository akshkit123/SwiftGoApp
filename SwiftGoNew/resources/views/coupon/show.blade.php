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
                <div class="swiper-slide">
                  <div class="h-full w-full flex items-center justify-center">
                    <img src="{{$product->product_pic}}" alt="" class="w-full h-full mx-auto">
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
                <div class="swiper-slide cursor-pointer !w-16 !h-16 sm:!w-24 sm:!h-24 lg:!w-32 lg:!h-32 p-2 border border-default-200 rounded-lg ring-2 ring-transparent [&.swiper-slide-thumb-active]:border-primary [&.swiper-slide-thumb-active]:ring-primary">
                  <img src="assets/product-2-2ed642c2.png" alt="" class="w-full h-full rounded">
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
            {{-- <span class="inline-flex items-center justify-center align-middle bg-orange-600/20 text-orange-500 py-1 px-2 mb-4 md:mb-0 rounded text-xs font-normal">In Stock</span> --}}
          </h3>
          <p class="text-base text-default-700 mb-4">{{$product->product_desc}}</p>

          {{-- <ul class="list-disc space-y-1.5 text-default-600 ps-6">
            <li>Nutrient-Rich: Packed with potassium, vitamin C, vitamin B6, and fiber.</li>
            <li>Quick Energy: Convenient and natural energy boost.</li>
            <li>Heart Health: High potassium aids blood pressure regulation.</li>
            <li>Digestive Aid: Fiber content supports digestion.</li>
            <li>Weight-Friendly: Low-calorie, high-fiber for satiety.</li>
            <li>Blood Sugar Support: Low glycemic index benefits diabetes management.</li>
            <li>Antioxidants: Dopamine and catechins combat oxidative stress.</li>
            <li>Mood Booster: Serotonin precursors may enhance mood.</li>
          </ul> --}}

          {{-- <div class="flex items-center gap-2 my-4">
            <div class="flex gap-1.5">
              <i data-lucide="star" class="w-5 h-5 fill-yellow-400 stroke-yellow-400"></i>
              <i data-lucide="star" class="w-5 h-5 fill-yellow-400 stroke-yellow-400"></i>
              <i data-lucide="star" class="w-5 h-5 fill-yellow-400 stroke-yellow-400"></i>
              <i data-lucide="star" class="w-5 h-5 fill-yellow-400 stroke-yellow-400"></i>
              <i data-lucide="star" class="w-5 h-5 fill-yellow-400 stroke-yellow-400"></i>
            </div>
            <h6 class="text-sm font-medium text-default-600">(1.2k)</h6>
          </div><!-- end ratings --> --}}

          <div class="my-6">
            <h6 class="text-base text-default-800 mb-2">
              <span>Category : </span>
              <span class="text-default-400">{{$product->category_type}}</span>
            </h6>
          </div><!-- end category && Tags -->
        </div>
      </div><!-- end grid-cols -->
    </div><!-- end grid -->
  </div><!-- end container -->
</section>

<section class="py-10">
  <div class="container">
    <div class="border border-default-200 rounded-2xl p-10">
      <div class="flex flex-wrap items-center justify-between gap-6 mb-10">
        <h1 class="inline-block text-2xl font-semibold text-default-800">Return & Seller Information</h1>
        <nav class="flex flex-wrap gap-x-4 gap-y-2 lg:mt-0 mt-4" aria-label="Tabs" role="tablist">
          <button type="button" class="hs-tab-active:border-primary/10 hs-tab-active:bg-primary/10 hs-tab-active:text-primary py-2.5 px-4 inline-flex items-center justify-center gap-2 border border-default-200 lg:text-base text-sm rounded-lg whitespace-nowrap text-default-800 hover:text-primary max-sm:w-full font-medium active" id="descriptions-item" data-hs-tab="#descriptions" aria-controls="descriptions" role="tab">
            Return Policy
          </button>
          <button type="button" class="hs-tab-active:border-primary/10 hs-tab-active:bg-primary/10 hs-tab-active:text-primary py-2.5 px-4 inline-flex items-center justify-center gap-2 border border-default-200 lg:text-base text-sm rounded-lg whitespace-nowrap text-default-800 hover:text-primary max-sm:w-full font-medium" id="seller-information-item" data-hs-tab="#seller-information" aria-controls="seller-information" role="tab">
            Seller Information
          </button>
        </nav><!-- end nav -->
      </div>

      <div class="mt-6">
        <div id="descriptions" role="tabpanel" aria-labelledby="descriptions-item">
          <div class="">
            <p class="text-base text-default-600 mb-10">{{$product->returnPolicy}}</p>

            <div class="max-w-3xl border border-default-200 rounded-lg p-6">
              <div class="grid md:grid-cols-2">
                <div class="flex  items-center">
                  <i data-lucide="tag" class="text-primary w-8 h-8 me-4"></i>
                  <div class="">
                    <h6 class="text-base font-semibold text-default-800 mb-2">{{$product->product_dis}}% Discount</h6>
                    <p>Save your {{$product->product_dis}}% money with us</p>
                  </div>
                </div>
                <div class="flex items-center">
                  <i data-lucide="hop-off" class="text-primary w-8 h-8 me-4"></i>
                  <div class="">
                    <h6 class="text-base font-semibold text-default-800">100% Organic</h6>
                    <p>100% Organic Vegetables</p>
                  </div>
                </div>
              </div>
            </div>
          </div><!-- end grid -->
        </div><!-- end descriptions -->

        <div id="seller-information" class="hidden" role="tabpanel" aria-labelledby="seller-information-item">
          <div class="">
            <div class="mb-10">
              <table class="w-full">
                <tbody class="">
                  <tr>
                    <td class="text-base text-default-700 font-semibold py-2 w-36">Weight :</td>
                    <td class="text-base text-default-600 py-2">03</td>
                  </tr>
                  <tr>
                    <td class="text-base text-default-700 font-semibold py-2 w-36">Color :</td>
                    <td class="text-base text-default-600 py-2">Green</td>
                  </tr>
                  <tr>
                    <td class="text-base text-default-700 font-semibold py-2 w-36">Type :</td>
                    <td class="text-base text-default-600 py-2">Organic</td>
                  </tr>
                  <tr>
                    <td class="text-base text-default-700 font-semibold py-2 w-36">Category :</td>
                    <td class="text-base text-default-600 py-2">Vegetables</td>
                  </tr>
                  <tr>
                    <td class="text-base text-default-700 font-semibold py-2 w-36">Stock Status :</td>
                    <td class="text-base text-default-600 py-2">Available</td>
                  </tr>
                  <tr>
                    <td class="text-base text-default-700 font-semibold py-2 w-36">Tags :</td>
                    <td class="text-base text-default-600 py-2">Vegetables, Healthy, Cabbage, Green Cabbage, Food, Salad</td>
                  </tr>
                  <tr>
                    <td class="text-base text-default-700 font-semibold py-2 w-36">SKU :</td>
                    <td class="text-base text-default-600 py-2">FWG15VFK</td>
                  </tr>
                  <tr>
                    <td class="text-base text-default-700 font-semibold py-2 w-36">MFG :</td>
                    <td class="text-base text-default-600 py-2">23 March, 2023</td>
                  </tr>
                  <tr>
                    <td class="text-base text-default-700 font-semibold py-2 w-36">Stock Items :</td>
                    <td class="text-base text-default-600 py-2">15 Items in Stock</td>
                  </tr>
                </tbody>
              </table>
            </div>

            <div class="max-w-3xl border border-default-200 rounded-lg p-6">
              <div class="grid grid-cols-2">
                <div class="flex  items-center">
                  <i data-lucide="tag" class="text-primary w-8 h-8 me-4"></i>
                  <div class="">
                    <h6 class="text-base font-semibold text-default-800 mb-2">50% Discount</h6>
                    <p>Save your 50% money with us</p>
                  </div>
                </div><!-- end grid-cols -->

                <div class="flex items-center">
                  <i data-lucide="hop-off" class="text-primary w-8 h-8 me-4"></i>
                  <div class="">
                    <h6 class="text-base font-semibold text-default-800">100% Organic</h6>
                    <p>100% Organic Vegetables</p>
                  </div>
                </div><!-- end grid-cols -->
              </div><!-- end grid -->
            </div>
          </div><!-- end grid -->
        </div><!-- end additional-information -->
      </div>
    </div>
  </div><!-- end container -->
</section>

@include('footer')