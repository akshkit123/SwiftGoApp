@include('header')

<div class="container mt-5">
    <h1>Order Detail</h1>
    <!-- Start card -->
    <div class="border border-default-200 rounded-lg bg-white dark:bg-default-50 h-fit">
        <div class="border-t border-dashed border-default-200">
        <div class="overflow-x-auto">
            <div class="min-w-full inline-block align-middle">
            <div class="overflow-hidden">
                <table class="min-w-full divide-y divide-default-200">
                <thead>
                    <tr>
                    <th scope="col" class="px-6 py-3 text-left text-xs font-medium text-default-600 uppercase">SR.No</th>
                    <th scope="col" class="px-6 py-3 text-left text-xs font-medium text-default-600 uppercase">Product Name</th>
                    <th scope="col" class="px-6 py-3 text-left text-xs font-medium text-default-600 uppercase">qty</th>
                    <th scope="col" class="px-6 py-3 text-left text-xs font-medium text-default-600 uppercase">date</th>
                    <th scope="col" class="px-6 py-3 text-left text-xs font-medium text-default-600 uppercase">Price</th>
                    <th scope="col" class="px-6 py-3 text-left text-xs font-medium text-default-600 uppercase">CASH/ONLINE</th>
                    <th scope="col" class="px-6 py-3 text-left text-xs font-medium text-default-600 uppercase">Status</th>
                    </tr>
                </thead>
                <tbody class="divide-y divide-default-200">
                    @foreach ($order as $item)
                        <tr>
                            <td class="px-6 py-4 whitespace-nowrap text-sm font-medium text-default-800">#OD00{{$loop->iteration}}</td>
                            <td class="px-6 py-4 whitespace-nowrap text-sm font-medium text-default-800">{{$item->pname}}</td>
                            <td class="px-6 py-4 whitespace-nowrap text-sm font-medium text-default-800">{{$item->qty}}</td>
                            <td class="px-6 py-4 whitespace-nowrap text-sm text-default-800">{{$item->date}}</td>
                            <td class="px-6 py-4 whitespace-nowrap text-sm text-default-800">₹{{$item->amount}}</td>
                            <td class="px-6 py-4 whitespace-nowrap text-sm text-default-800">{{$item->c_o}}</td>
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
                </tbody>
                </table>
            </div>
            </div>
        </div>
        </div>
    </div>
    <!-- end card -->
</div>


@include('footer')