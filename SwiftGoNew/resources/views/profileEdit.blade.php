@include('header')
@php
  $user=session()->get('user');
@endphp

<div class="border border-default-200 rounded-lg">      
    <div class="text-center mt-6">
      <div class="p-6 space-y-6">
        <div class="flex w-full items-center justify-between print:hidden">
          <h4 class="text-lg font-semibold text-default-900">Edit Profile</h4>
        </div>
        <div class="border border-default-200 rounded-lg">
          <div class="p-5 border-t border-dashed border-default-200">
            <form action="/profile" method="post" enctype="multipart/form-data">
              @csrf
              <div class="grid lg:grid-cols-2 gap-6 mb-6">
                <div>
                  <label class="block text-sm font-medium text-default-900 mb-2 text-start" for="firstName">First Name</label>
                  <input style="border: 1px soild black" id="firstName" class="block w-full rounded-md py-2.5 px-4 text-default-800 text-sm focus:ring-transparent border-default-200 dark:bg-default-50" type="text" placeholder="Enter Your First Name" name="fname" value="{{$user->fname}}">
                </div>
    
                <div>
                  <label class="block text-sm font-medium text-default-900 mb-2 text-start" for="lastName">Last Name</label>
                  <input style="border: 1px soild black" id="lastName" class="block w-full rounded-md py-2.5 px-4 text-default-800 text-sm focus:ring-transparent border-default-200 dark:bg-default-50" type="text" placeholder="Enter Your Last Name" name="lname" value="{{$user->lname}}">
                </div>
    
                <div>
                  <label class="block text-sm font-medium text-default-900 mb-2 text-start" for="emailAddress">Securityque Type</label>
                  <select name="securityque_type" class="block w-full rounded-md py-2.5 px-4 text-default-800 text-sm focus:ring-transparent border-default-200 dark:bg-default-50" value="{{$user->securityque_type}}">
                    <option value="default">Select Que Type</option>
                    <option value="What is Your Birth Date">What is Your Birth Date</option>
                    <option value="What is Your Future Dreams">What is Your Future Dreams</option>
                    <option value="What is Your Birth Place">What is Your Birth Place</option>
                  </select>
                </div>

                <div>
                  <label class="block text-sm font-medium text-default-900 mb-2 text-start" for="emailAddress">Securityans Type</label>
                  <input style="border: 1px soild black"  class="block w-full rounded-md py-2.5 px-4 text-default-800 text-sm focus:ring-transparent border-default-200 dark:bg-default-50" type="text" placeholder="demoexample@mail.com"  name="securityans_type" value="{{$user->securityans_type}}">
                </div>

                <div>
                  <label class="block text-sm font-medium text-default-900 mb-2 text-start" for="emailAddress">Email</label>
                  <input style="border: 1px soild black" id="emailAddress" class="block w-full rounded-md py-2.5 px-4 text-default-800 text-sm focus:ring-transparent border-default-200 dark:bg-default-50" type="email" placeholder="demoexample@mail.com"  name="email" value="{{$user->email}}">
                </div>

                <div>
                  <label class="block text-sm font-medium text-default-900 mb-2 text-start" for="Profile Image">Profile Image</label>
                  <input style="border: 4px soild black" id="profileimg" class="block w-full rounded-md py-2.5 px-4 text-default-800 text-sm focus:ring-transparent border-default-200 dark:bg-default-50" type="file"  name="profileimg">
                </div>
    
                <div class="flex justify-end gap-4">
                  <button type="submit" class="flex items-center justify-center gap-2 rounded-md bg-primary px-6 py-2.5 text-center text-sm font-semibold text-white shadow-sm transition-all duration-200 hover:bg-primary-500">
                    <i class="ti ti-device-floppy text-lg"></i>
                    Save
                  </button>
                  <a href="/profileindex" type="submit" class="flex items-center justify-center gap-2 rounded-md bg-primary px-6 py-2.5 text-center text-sm font-semibold text-white shadow-sm transition-all duration-200 hover:bg-primary-500">
                    <i class="ti ti-device-floppy text-lg"></i>
                    Back
                  </a>
                </div>
              </div>
            </form>
          </div>
        </div>
      </div>
    </div>
  </div>

@include('footer')