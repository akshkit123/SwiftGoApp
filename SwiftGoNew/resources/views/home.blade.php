@include('header')

<style>
  .hover-card:hover {
    box-shadow: 0 4px 10px rgba(0, 0, 0, 0.1);
    transform: translateY(-2px);
    transition: all 0.2s ease-in-out;
}

</style>
  <div class="space-y-6 p-6">

    <div class="flex w-full items-center justify-between print:hidden">
      <h4 class="text-lg font-semibold text-default-900">Dashboard</h4>
    </div>

    <div class="grid lg:grid-cols-4 sm:grid-cols-2 gap-6">
      <a href="/banner" style="background-color: #B7E0FF; border-radius: 20px;" class="rounded-lg border border-default-200 bg-white dark:bg-default-50 overflow-hidden hover-card">
        <div class="p-5">
          <div class="flex gap-4">
            <div class="grow">
              <h6 class="text-base font-medium text-default-600s">Total Banner</h6>
              <h4 class="my-3 text-2xl font-semibold text-default-900">{{ $banner_count }}</h4>
            </div>
            <div class="shrink h-14 w-14 inline-flex items-center justify-center bg-blue-500/20 text-blue-500 rounded-md">
                <svg  xmlns="http://www.w3.org/2000/svg"  width="32"  height="32"  viewBox="0 0 24 24"  fill="none"  stroke="currentColor"  stroke-width="2"  stroke-linecap="round"  stroke-linejoin="round"  class="icon icon-tabler icons-tabler-outline icon-tabler-shopping-bag"><path stroke="none" d="M0 0h24v24H0z" fill="none"/><path d="M6.331 8h11.339a2 2 0 0 1 1.977 2.304l-1.255 8.152a3 3 0 0 1 -2.966 2.544h-6.852a3 3 0 0 1 -2.965 -2.544l-1.255 -8.152a2 2 0 0 1 1.977 -2.304z" /><path d="M9 11v-5a3 3 0 0 1 6 0v5" /></svg>
            </div>
          </div>
        </div>
      </a><!-- end grid-col -->

      <a href="/category" style="background-color: #FFF5CD; border-radius: 20px;" class="rounded-lg border border-default-200 bg-white dark:bg-default-50 overflow-hidden hover-card">
        <div class="p-5">
          <div class="flex gap-4">
            <div class="grow">
              <h6 class="text-base font-medium text-default-600s">Total Category</h6>
              <h4 class="my-3 text-2xl font-semibold text-default-900">{{ $category_count }}</h4>
            </div>
            <div class="shrink h-14 w-14 inline-flex items-center justify-center bg-primary/20 text-primary rounded-md">
                <svg  xmlns="http://www.w3.org/2000/svg"  width="32"  height="32"  viewBox="0 0 24 24"  fill="none"  stroke="currentColor"  stroke-width="2"  stroke-linecap="round"  stroke-linejoin="round"  class="icon icon-tabler icons-tabler-outline icon-tabler-cheese"><path stroke="none" d="M0 0h24v24H0z" fill="none"/><path d="M4.519 20.008l16.481 -.008v-3.5a2 2 0 1 1 0 -4v-3.5h-16.722" /><path d="M21 9l-9.385 -4.992c-2.512 .12 -4.758 1.42 -6.327 3.425c-1.423 1.82 -2.288 4.221 -2.288 6.854c0 2.117 .56 4.085 1.519 5.721" /><path d="M15 13v.01" /><path d="M8 13v.01" /><path d="M11 16v.01" /></svg>
            </div>
          </div>
        </div>
      </a><!-- end grid-col -->

      <a href="/subcategory" style="background-color: #FFCFB3; border-radius: 20px;" class="rounded-lg border border-default-200 bg-white dark:bg-default-50 overflow-hidden hover-card">
        <div class="p-5">
          <div class="flex gap-4">
            <div class="grow">
              <h6 class="text-base font-medium text-default-600s">Total SubCategory</h6>
              <h4 class="my-3 text-2xl font-semibold text-default-900">{{ $subcategory_count }}</h4>
            </div>
            <div class="shrink h-14 w-14 inline-flex items-center justify-center bg-yellow-500/20 text-yellow-500 rounded-md">
                <svg  xmlns="http://www.w3.org/2000/svg"  width="32"  height="32"  viewBox="0 0 24 24"  fill="none"  stroke="currentColor"  stroke-width="2"  stroke-linecap="round"  stroke-linejoin="round"  class="icon icon-tabler icons-tabler-outline icon-tabler-users"><path stroke="none" d="M0 0h24v24H0z" fill="none"/><path d="M9 7m-4 0a4 4 0 1 0 8 0a4 4 0 1 0 -8 0" /><path d="M3 21v-2a4 4 0 0 1 4 -4h4a4 4 0 0 1 4 4v2" /><path d="M16 3.13a4 4 0 0 1 0 7.75" /><path d="M21 21v-2a4 4 0 0 0 -3 -3.85" /></svg>
            </div>
          </div>
        </div>
      </a><!-- end grid-col -->

      <a href="/coupon" style="background-color: #DFA67B; border-radius: 20px;" class="rounded-lg border border-default-200 bg-white dark:bg-default-50 overflow-hidden hover-card">
        <div class="p-5">
          <div class="flex gap-4">
            <div class="grow">
              <h6 class="text-base font-medium text-default-600s">Total Coupon</h6>
              <h4 class="my-3 text-2xl font-semibold text-default-900">{{ $coupon_count }}</h4>
            </div>
            <div class="shrink h-14 w-14 inline-flex items-center justify-center bg-cyan-500/20 text-cyan-500 rounded-md">
                <svg  xmlns="http://www.w3.org/2000/svg"  width="32"  height="32"  viewBox="0 0 24 24"  fill="none"  stroke="currentColor"  stroke-width="2"  stroke-linecap="round"  stroke-linejoin="round"  class="icon icon-tabler icons-tabler-outline icon-tabler-star"><path stroke="none" d="M0 0h24v24H0z" fill="none"/><path d="M12 17.75l-6.172 3.245l1.179 -6.873l-5 -4.867l6.9 -1l3.086 -6.253l3.086 6.253l6.9 1l-5 4.867l1.179 6.873z" /></svg>
            </div>
          </div>
        </div>
      </a><!-- end grid-col -->

        <a href="/person" style="background-color: #F4B183; border-radius: 20px;" class="rounded-lg border border-default-200 bg-white dark:bg-default-50 overflow-hidden hover-card">
          <div class="p-5">
            <div class="flex gap-4">
              <div class="grow">
                <h6 class="text-base font-medium text-default-600s">Total Person</h6>
                <h4 class="my-3 text-2xl font-semibold text-default-900">{{ $person_count }}</h4>
              </div>
              <div class="shrink h-14 w-14 inline-flex items-center justify-center bg-primary/20 text-primary rounded-md">
                  <svg  xmlns="http://www.w3.org/2000/svg"  width="32"  height="32"  viewBox="0 0 24 24"  fill="none"  stroke="currentColor"  stroke-width="2"  stroke-linecap="round"  stroke-linejoin="round"  class="icon icon-tabler icons-tabler-outline icon-tabler-cheese"><path stroke="none" d="M0 0h24v24H0z" fill="none"/><path d="M4.519 20.008l16.481 -.008v-3.5a2 2 0 1 1 0 -4v-3.5h-16.722" /><path d="M21 9l-9.385 -4.992c-2.512 .12 -4.758 1.42 -6.327 3.425c-1.423 1.82 -2.288 4.221 -2.288 6.854c0 2.117 .56 4.085 1.519 5.721" /><path d="M15 13v.01" /><path d="M8 13v.01" /><path d="M11 16v.01" /></svg>
              </div>
            </div>
          </div>
        </a><!-- end grid-col -->

      <a href="/order" style="background-color: #A6D0DD; border-radius: 20px;" class="rounded-lg border border-default-200 bg-white dark:bg-default-50 overflow-hidden hover-card">
        <div class="p-5">
          <div class="flex gap-4">
            <div class="grow">
              <h6 class="text-base font-medium text-default-600s">Total Order</h6>
              <h4 class="my-3 text-2xl font-semibold text-default-900">{{ $order_count }}</h4>
            </div>
            <div class="shrink h-14 w-14 inline-flex items-center justify-center bg-primary/20 text-primary rounded-md">
                <svg  xmlns="http://www.w3.org/2000/svg"  width="32"  height="32"  viewBox="0 0 24 24"  fill="none"  stroke="currentColor"  stroke-width="2"  stroke-linecap="round"  stroke-linejoin="round"  class="icon icon-tabler icons-tabler-outline icon-tabler-cheese"><path stroke="none" d="M0 0h24v24H0z" fill="none"/><path d="M4.519 20.008l16.481 -.008v-3.5a2 2 0 1 1 0 -4v-3.5h-16.722" /><path d="M21 9l-9.385 -4.992c-2.512 .12 -4.758 1.42 -6.327 3.425c-1.423 1.82 -2.288 4.221 -2.288 6.854c0 2.117 .56 4.085 1.519 5.721" /><path d="M15 13v.01" /><path d="M8 13v.01" /><path d="M11 16v.01" /></svg>
            </div>
          </div>
        </div>
      </a><!-- end grid-col -->

      <a href="/home" style="background-color: #FFD3B0; border-radius: 20px;" class="rounded-lg border border-default-200 bg-white dark:bg-default-50 overflow-hidden hover-card">
        <div class="p-5">
          <div class="flex gap-4">
            <div class="grow">
              <h6 class="text-base font-medium text-default-600s">Total Order Revenue</h6>
              <h4 class="my-3 text-2xl font-semibold text-default-900">{{ $total}}</h4>
            </div>
            <div class="shrink h-14 w-14 inline-flex items-center justify-center bg-primary/20 text-primary rounded-md">
                <svg  xmlns="http://www.w3.org/2000/svg"  width="32"  height="32"  viewBox="0 0 24 24"  fill="none"  stroke="currentColor"  stroke-width="2"  stroke-linecap="round"  stroke-linejoin="round"  class="icon icon-tabler icons-tabler-outline icon-tabler-cheese"><path stroke="none" d="M0 0h24v24H0z" fill="none"/><path d="M4.519 20.008l16.481 -.008v-3.5a2 2 0 1 1 0 -4v-3.5h-16.722" /><path d="M21 9l-9.385 -4.992c-2.512 .12 -4.758 1.42 -6.327 3.425c-1.423 1.82 -2.288 4.221 -2.288 6.854c0 2.117 .56 4.085 1.519 5.721" /><path d="M15 13v.01" /><path d="M8 13v.01" /><path d="M11 16v.01" /></svg>
            </div>
          </div>
        </div>
      </a><!-- end grid-col -->

      <a href="/product" style="background-color: #FFF5CD; border-radius: 20px;" class="rounded-lg border border-default-200 bg-white dark:bg-default-50 overflow-hidden hover-card">
        <div class="p-5">
          <div class="flex gap-4">
            <div class="grow">
              <h6 class="text-base font-medium text-default-600s">Total Product</h6>
              <h4 class="my-3 text-2xl font-semibold text-default-900">{{ $product_count }}</h4>
            </div>
            <div class="shrink h-14 w-14 inline-flex items-center justify-center bg-primary/20 text-primary rounded-md">
                <svg  xmlns="http://www.w3.org/2000/svg"  width="32"  height="32"  viewBox="0 0 24 24"  fill="none"  stroke="currentColor"  stroke-width="2"  stroke-linecap="round"  stroke-linejoin="round"  class="icon icon-tabler icons-tabler-outline icon-tabler-cheese"><path stroke="none" d="M0 0h24v24H0z" fill="none"/><path d="M4.519 20.008l16.481 -.008v-3.5a2 2 0 1 1 0 -4v-3.5h-16.722" /><path d="M21 9l-9.385 -4.992c-2.512 .12 -4.758 1.42 -6.327 3.425c-1.423 1.82 -2.288 4.221 -2.288 6.854c0 2.117 .56 4.085 1.519 5.721" /><path d="M15 13v.01" /><path d="M8 13v.01" /><path d="M11 16v.01" /></svg>
            </div>
          </div>
        </div>
      </a><!-- end grid-col -->
    </div><!-- end grid -->

    <div class="border border-default-200 rounded-lg bg-white dark:bg-default-50 h-fit">
      <div class="flex items-center justify-between py-4 px-5">
        <h4 class="text-lg font-medium text-default-950 capitalize">Recent Order</h4>
      </div>
      <div class="border-t border-dashed border-default-200">
        <div class="overflow-x-auto">
          <div class="min-w-full inline-block align-middle">
            <div class="overflow-hidden">
              <table class="min-w-full divide-y divide-default-200">
                <thead class="bg-default-100">
                  <tr>
                    <th scope="col" class="px-6 py-3 text-start text-xs font-medium text-default-600 uppercase">Order Number</th>
                    <th scope="col" class="px-6 py-3 text-start text-xs font-medium text-default-600 uppercase">Product Name</th>
                    <th scope="col" class="px-6 py-3 text-start text-xs font-medium text-default-600 uppercase">Order Date</th>
                    <th scope="col" class="px-6 py-3 text-start text-xs font-medium text-default-600 uppercase">Price</th>
                    <th scope="col" class="px-6 py-3 text-center text-xs font-medium text-default-600 uppercase">Action</th>
                  </tr>
                </thead>
                <tbody class="divide-y divide-default-200">
                  @foreach ($orders as $item)
                    <tr>
                      <td class="px-6 py-4 whitespace-nowrap text-sm font-medium text-default-800">#OD00{{$loop->iteration}}</td>
                      <td class="px-6 py-4 whitespace-nowrap text-sm font-medium text-default-800">{{$item->pname}}</td>
                      <td class="px-6 py-4 whitespace-nowrap text-sm text-default-800">{{$item->date}}</td>
                      <td class="px-6 py-4 whitespace-nowrap text-sm text-default-800">₹{{$item->amount}}</td>
                      @if ($item->status==1)
                        <td class="px-6 py-4 whitespace-nowrap text-center text-sm font-medium">
                          <a href="/ostatus/{{$item->_id}}">
                            <span class="px-3 py-1 text-xs font-medium rounded-md bg-amber-500/20 text-amber-500">Order Placed</span>
                          </a>
                        </td>
                      @elseif ($item->status==2)
                        <td class="px-6 py-4 whitespace-nowrap text-center text-sm font-medium">
                          <a href="/ostatus/{{$item->_id}}">
                            <span class="px-3 py-1 text-xs font-medium rounded-md bg-blue-500/10 text-blue-500">Dispatch</span>
                          </a>
                        </td>
                        
                      @elseif ($item->status==3)
                        <td class="px-6 py-4 whitespace-nowrap text-center text-sm font-medium">
                          <a href="/ostatus/{{$item->_id}}">
                            <span class="px-3 py-1 text-xs font-medium rounded-md bg-primary/10 text-primary">Shipping</span>
                          </a> 
                        </td>
                        
                      @elseif ($item->status==4)
                        <td class="px-6 py-4 whitespace-nowrap text-center text-sm font-medium">
                          <a href="/ostatus/{{$item->_id}}">
                            <span class="px-3 py-1 text-xs font-medium rounded-md bg-red-500/10 text-blue-500">Out for Delivery</span>
                          </a>
                        </td>
                      @else
                        <td class="px-6 py-4 whitespace-nowrap text-center text-sm font-medium">
                          <a href="/ostatus/{{$item->_id}}">
                            <span class="px-3 py-1 text-xs font-medium rounded-md bg-red-500/10 text-red-500">Delivery</span>
                          </a>
                        </td>
                      @endif
                    </tr>
                  @endforeach
                  {{-- <tr>
                    <td class="px-6 py-4 whitespace-nowrap text-sm font-medium text-default-800">#CT0023</td>
                    <td class="px-6 py-4 whitespace-nowrap text-sm font-medium text-default-800">Nuts And Berries</td>
                    <td class="px-6 py-4 whitespace-nowrap text-sm text-default-800">28 Mar 2023</td>
                    <td class="px-6 py-4 whitespace-nowrap text-sm text-default-800">$12.23</td>
                    <td class="px-6 py-4 whitespace-nowrap text-center text-sm font-medium">
                      <span class="px-3 py-1 text-xs font-medium rounded-md bg-amber-500/20 text-amber-500">Pending</span>
                    </td>
                  </tr>

                  <tr>
                    <td class="px-6 py-4 whitespace-nowrap text-sm font-medium text-default-800">#CT0023</td>
                    <td class="px-6 py-4 whitespace-nowrap text-sm font-medium text-default-800">Protinex Powder</td>
                    <td class="px-6 py-4 whitespace-nowrap text-sm text-default-800">27 Apr 2023</td>
                    <td class="px-6 py-4 whitespace-nowrap text-sm text-default-800">$42.36</td>
                    <td class="px-6 py-4 whitespace-nowrap text-center text-sm font-medium">
                      <span class="px-3 py-1 text-xs font-medium rounded-md bg-primary/10 text-primary">Shipped</span>
                    </td>
                  </tr>

                  <tr>
                    <td class="px-6 py-4 whitespace-nowrap text-sm font-medium text-default-800">#CT0024</td>
                    <td class="px-6 py-4 whitespace-nowrap text-sm font-medium text-default-800">Banana Chips</td>
                    <td class="px-6 py-4 whitespace-nowrap text-sm text-default-800">31 Jan 2023</td>
                    <td class="px-6 py-4 whitespace-nowrap text-sm text-default-800">$62.12</td>
                    <td class="px-6 py-4 whitespace-nowrap text-center text-sm font-medium">
                      <span class="px-3 py-1 text-xs font-medium rounded-md bg-red-500/10 text-red-500">Cancel</span>
                    </td>
                  </tr>

                  <tr>
                    <td class="px-6 py-4 whitespace-nowrap text-sm font-medium text-default-800">#CT0026</td>
                    <td class="px-6 py-4 whitespace-nowrap text-sm font-medium text-default-800">Cashew Nut</td>
                    <td class="px-6 py-4 whitespace-nowrap text-sm text-default-800">45 Feb 2023</td>
                    <td class="px-6 py-4 whitespace-nowrap text-sm text-default-800">$52.12</td>
                    <td class="px-6 py-4 whitespace-nowrap text-center text-sm font-medium">
                      <span class="px-3 py-1 text-xs font-medium rounded-md bg-blue-500/10 text-blue-500">Processing</span>
                    </td>
                  </tr> --}}
                </tbody>
              </table>
            </div>
          </div>
        </div>
      </div><!-- end card-body -->
    </div><!-- end card -->
  </div>

@include('footer')
