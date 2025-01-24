@include('header')

<div class="container mt-5">
    <!-- Start card -->
    <div class="border border-default-200 rounded-lg bg-white dark:bg-default-50 h-fit">
        <div class="border-t border-dashed border-default-200">
        <div class="overflow-x-auto">
            <div class="min-w-full inline-block align-middle">
            <div class="overflow-hidden">
                <table class="min-w-full divide-y divide-default-200">
                <thead>
                    <tr>
                    <th scope="col" class="px-6 py-3 text-left text-xs font-medium text-default-600 uppercase">User No</th>
                    <th scope="col" class="px-6 py-3 text-left text-xs font-medium text-default-600 uppercase">Username</th>
                    <th scope="col" class="px-6 py-3 text-left text-xs font-medium text-default-600 uppercase">Email</th>
                    <th scope="col" class="px-6 py-3 text-left text-xs font-medium text-default-600 uppercase">Mobile No</th>
                    </tr>
                </thead>
                <tbody class="divide-y divide-default-200">
                    @foreach ($data as $item) 
                        <tr class="hover:bg-default-100">
                            <td class="px-6 py-4 whitespace-nowrap text-sm font-medium text-default-800">{{ $loop->iteration }}</td>
                            <td class="px-6 py-4 whitespace-nowrap text-sm text-default-800">{{$item->username}}</td>
                            <td class="px-6 py-4 whitespace-nowrap text-sm text-default-800">{{$item->email}}</td>
                            <td class="px-6 py-4 whitespace-nowrap text-sm text-default-800">{{$item->mobileno}}</td>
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