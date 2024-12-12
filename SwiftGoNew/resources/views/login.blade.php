<!DOCTYPE html>
<!-- Created By CodingNepal -->
<html lang="en" dir="ltr">
   <head>
      <meta charset="utf-8">
      <title>Login Form</title>
      <link rel="stylesheet" href="login.css">
      <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.3/css/all.min.css"/>
   
      <style>
        .password-container {
          position: relative;
          width: 100%;
        }
      
        .password-container input {
           width: 100%;
           height: 150%;
           padding-right: 40px; /* Space for the icon */
           border: 1px solid #ccc;
           font-size: 16px;
           box-sizing: border-box;
        }
      
        .password-container svg {
          position: absolute;
          right: 10px;
          top: 100%;
          transform: translateY(-50%);
          cursor: pointer;
        }
      </style>
    </head>
   <body>
      <div class="center">
         <div class="container">
             
            <div class="text">
               Login Form
            </div>
            <form action="/login_user" method="POST">
               @csrf
               <div class="data">
                  <label>Email</label>
                  <input type="text" name="email">
               </div>
               <span>
                  @error('email')
                      {{$message}}
                  @enderror
               </span>

               {{-- <div class="data">
                  <label>Password</label>
                  <input type="password" name="password">
               </div> --}}
               <div class="password-container data mt-3">
                  <label>Password</label>
                  <input type="password" id="password" name="password">
                  <svg id="togglePassword" xmlns="http://www.w3.org/2000/svg" width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" class="icon icon-tabler icons-tabler-outline icon-tabler-eye">
                    <path stroke="none" d="M0 0h24v24H0z" fill="none"/>
                    <path d="M10 12a2 2 0 1 0 4 0a2 2 0 0 0 -4 0" />
                    <path d="M21 12c-2.4 4 -5.4 6 -9 6c-3.6 0 -6.6 -2 -9 -6c2.4 -4 5.4 -6 9 -6c3.6 0 6.6 2 9 6" />
                  </svg>
                </div>
               <span>
                  @error('password')
                      {{$message}}
                  @enderror
                </span>

                <div class="forgot-pass">
                  <a href="/forgetpass">Forgot Password?</a>
               </div>
               <div class="btn">
                  <div class="inner"></div>
                  <button type="submit">login</button>
               </div>
               <div class="signup-link">
                  Not a member? <a href="/register">Register</a>
               </div>
            </form>
         </div>
      </div>
   </body>
</html>

<script>
  document.addEventListener("DOMContentLoaded", function () {
    const passwordInput = document.getElementById("password");
    const toggleIcon = document.getElementById("togglePassword");

    toggleIcon.addEventListener("click", function () {
      if (passwordInput.type === "password") {
        passwordInput.type = "text";
        toggleIcon.innerHTML = `<path stroke="none" d="M0 0h24v24H0z" fill="none"/>
                                <path d="M3 3l18 18" />
                                <path d="M10.585 10.585a2 2 0 0 0 2.83 2.83" />
                                <path d="M9.363 5.347a9 9 0 0 1 5.634 0m3.493 2.414a14.6 14.6 0 0 1 2.51 2.239c.622 .683 .622 1.771 0 2.454a14.6 14.6 0 0 1 -2.51 2.239a9 9 0 0 1 -9.93 0a14.6 14.6 0 0 1 -2.51 -2.239a1.8 1.8 0 0 1 0 -2.454a14.6 14.6 0 0 1 2.51 -2.239" />`;
      } else {
        passwordInput.type = "password";
        toggleIcon.innerHTML = `<path stroke="none" d="M0 0h24v24H0z" fill="none"/>
                                <path d="M10 12a2 2 0 1 0 4 0a2 2 0 0 0 -4 0" />
                                <path d="M21 12c-2.4 4 -5.4 6 -9 6c-3.6 0 -6.6 -2 -9 -6c2.4 -4 5.4 -6 9 -6c3.6 0 6.6 2 9 6" />`;
      }
    });
  });
</script>