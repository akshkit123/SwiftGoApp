@include('header')

<div class="container py-5">
    <div class="flex items-center justify-between gap-6 mb-5">
        <h2 class="text-xl font-semibold text-default-900">Before Product</h2>
        <a href="/product" class="py-[5px] px-4 inline-block font-semibold tracking-wide align-middle duration-500 text-sm text-center bg-primary hover:bg-primary-700 border-primary hover:border-primary-700 text-white rounded">View All</a>
    </div>
    
    <div class="grid xl:grid-cols-6 md:grid-cols-2 grid-cols-1 gap-6">
        @foreach ($category as $item)
        <div class="border border-default-200 rounded-lg">
            <div class="p-5 relative">
                <div class="text-center">
                    <img src="{{$item->category_pic}}" alt="" class="flex mx-auto my-4">
                    <h6 class="font-semibold text-xl text-default-700 mb-1">{{$item->category_name}}</h6>
                    <a href="/product/create/{{$item->_id}}" class="font-medium text-base text-primary">Explore</a>
                </div>
            </div>
        </div><!-- end grid-cols --> 
        @endforeach
    </div><!-- end grid -->
</div>

@include('footer')
