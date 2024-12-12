<!DOCTYPE html>
<html lang="en" dir="ltr">
  <head>
    <meta charset="utf-8">
    <title>Register Form</title>
    <link rel="stylesheet" href="registerassets/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.7.2/css/all.min.css" integrity="sha512-Evv84Mr4kqVGRNSgIGL/F/aIDqQb7xQ2vcrdIwxfjThSH8CSR7PBEakCr51Ck+w+/U6swU2Im1vVX0SVk9ABhg==" crossorigin="anonymous" referrerpolicy="no-referrer" />
  </head>
  <body>
    <div class="container">
      <header>Signup Form</header>
      <div class="progress-bar">
        <div class="step">
          <p>Name</p>
          <div class="bullet">
            <span>1</span>
          </div>
          <div class="check fas fa-check"></div>
        </div>
        <div class="step">
          <p>Role</p>
          <div class="bullet">
            <span>2</span>
          </div>
          <div class="check fas fa-check"></div>
        </div>
        <div class="step">
          <p>Contact</p>
          <div class="bullet">
            <span>3</span>
          </div>
          <div class="check fas fa-check"></div>
        </div>
        <div class="step">
          <p>Submit</p>
          <div class="bullet">
            <span>4</span>
          </div>
          <div class="check fas fa-check"></div>
        </div>
      </div>
      <div class="form-outer">
        <form action="/register_user" method="POST" enctype="multipart/form-data">
          @csrf
          <div class="page slide-page">
            <div class="title">Basic Info:</div>
            <div class="field">
              <div class="label">First Name</div>
              <input type="text" name="fname" placeholder="Enter Your First Name">
            </div>
            <div class="field">
              <div class="label">Last Name</div>
              <input type="text" name="lname" placeholder="Enter Your Last Name">
            </div>
            <div class="field">
              <button class="firstNext next">Next</button>
            </div>
          </div>

          <div class="page">
            <div class="title">Role & Img:</div>
            <div class="field">
              <div class="label">Role</div>
              <select name="role">
                <option value="default">Select Role</option>
                <option value="Admin">Admin</option>
                <option value="User">User</option>
              </select>
            </div>
            <div class="field">
              <div class="label">Profile Image</div>
              <input type="file" name="profileimg">
            </div>
            <div class="field btns">
              <button class="prev-1 prev">Previous</button>
              <button class="next-1 next">Next</button>
            </div>
          </div>

          <div class="page">
            <div class="title">Contact Info:</div>
            <div class="field">
              <div class="label">Email</div>
              <input type="email" name="email" placeholder="Enter Your Email">
            </div>
            <div class="field">
              <div class="label">Password</div>
              <input type="password" name="password" placeholder="Enter Your Password">
            </div>
            <div class="field btns">
              <button class="prev-2 prev">Previous</button>
              <button class="next-2 next">Next</button>
            </div>
          </div>

          <div class="page">
            <div class="title">Que/Ans:</div>
            <div class="field">
              <div class="label">Securityque Type</div>
              <select name="securityque_type">
                <option value="default">Select Que Type</option>
                <option value="What is Your Birth Date">What is Your Birth Date</option>
                <option value="What is Your Future Dreams">What is Your Future Dreams</option>
                <option value="What is Your Birth Place">What is Your Birth Place</option>
              </select>
            </div>
            <div class="field">
              <div class="label">Securityans Type</div>
              <input type="text" name="securityans_type" placeholder="Enter Your Answer">
            </div>
            <div class="field btns">
              <button class="prev-3 prev">Previous</button>
              <button class="submit">Submit</button>
            </div>
          </div>
        </form>
        <div class="sign-txt">Not yet member? <a href="/">Login</a></div>
      </div>
    </div>
    <script src="registerassets/script.js"></script>

  </body>
</html>
