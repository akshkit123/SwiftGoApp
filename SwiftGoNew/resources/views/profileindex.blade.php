@include('header')
@php
  $user=session()->get('user');
@endphp

<div class="lg:col-span-1">
  <div class="p-6 rounded-lg border border-default-200">
    <img src="{{$user->profileimg}}" alt="" class="w-24 mx-auto rounded-full p-1 border-2 border-dashed border-default-300 bg-default-100">
    <h4 class="mb-1 mt-3 text-lg text-default-900 text-center">{{$user->fname}}</h4>
    <p class="text-default-600 text-center mb-4">{{$user->role}}</p>

    <div class="flex items-center justify-center gap-2 mb-3">
      <a href="/profileEdit" type="button" class="py-1.5 px-4 inline-flex items-center justify-center gap-2 font-semibold tracking-wide border align-middle duration-500 text-sm text-center bg-default-100 hover:bg-default-200 border-default-100 hover:border-default-200 text-default-900 rounded"><i class="ti ti-edit-circle"></i> Edit</a>
      <form action="{{ route('profile.destroy', $user->_id) }}" method="post" onsubmit="confirmDelete(event)" style="display: inline;">
        @csrf
        @method('delete')
        <button type="submit" class="py-1.5 px-4 inline-flex items-center justify-center gap-2 font-semibold tracking-wide border align-middle duration-500 text-sm text-center bg-red-500 hover:bg-red-600 border-red-500 hover:border-red-600 text-white rounded"><i class="ti ti-trash"></i> Delete</button>
      </form>
    </div>

    <div class="text-center mt-6">
      <div class="p-6 space-y-6">
        <div class="flex w-full items-center justify-between print:hidden">
          <h4 class="text-lg font-semibold text-default-900">Profile Display</h4>
        </div>

        <div class="text-start mt-6">
          <p class="text-default-600 mb-3"><b class="text-default-700">Full Name :</b> <span class="ms-2">{{$user->fname}} {{$user->lname}}</span></p>
          <p class="text-default-600 mb-3"><b class="text-default-700">Email :</b> <span class="ms-2 ">{{$user->email}}</span></p>
          <p class="text-default-600 mb-3"><b class="text-default-700">Securityque Type :</b> <span class="ms-2 ">{{$user->securityque_type}}</span></p>
          <p class="text-default-600 mb-3"><b class="text-default-700">Securityans Type :</b> <span class="ms-2 ">{{$user->securityans_type}}</span></p>
        </div>
      </div>
    </div>
  </div>
</div>
  
<script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>

@if(Session::has('success'))
<script>
    Swal.fire({
        icon: "success",
        title: "{{ Session::get('success') }}",
        showConfirmButton: false,
        timer: 3000
    });
</script>
@endif

<script>
function confirmDelete(event) {
    event.preventDefault();
    Swal.fire({
        title: "Are you sure?",
        text: "You won't be able to Admin Profile!",
        icon: "warning",
        showCancelButton: true,
        confirmButtonColor: "#3085d6",
        cancelButtonColor: "#d33",
        confirmButtonText: "Yes, delete it!"
    }).then((result) => {
        if (result.isConfirmed) {
            event.target.submit(); // Submit the form after confirmation
        }
    });
}
</script>

@include('footer')