<%@ taglib uri='http://java.sun.com/jsp/jstl/core' prefix='c'%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="security"%>
<script type="text/javascript" src="js/vendor/crypto-js.js"></script>
<jsp:useBean id="date" class="java.util.Date" />
<html lang="en" data-ng-app="app" class="ng-scope">
<head>
<meta charset="utf-8">
<title>MARSA LINER</title>
<meta name="description"
 content="app, web app, responsive, responsive layout, admin, admin panel, admin dashboard, flat, flat ui, ui kit, AngularJS, ui route, charts, widgets, components">
<meta name="viewport" content="width=device-width, initial-scale=1, maximum-scale=1">
<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600;700&display=swap" rel="stylesheet">
<link rel="icon" type="image/png" sizes="32x32" href="img/ParagonLogo.png">
<!-- <link rel="stylesheet" href="css/loginstyles.min.css" type="text/css"> -->
<%@include file="loginstyles.jsp"%>
</head>
<body data-ng-controller="demoController" class="body-login-bg">
 <div class="app1" id="app1">
  <div class="demo">
  <style>
  #cont_abut2{
 
    /* -webkit-margin-before: 0.67em;
    -webkit-margin-after: 0.67em;
    -webkit-margin-start: 0px;
    -webkit-margin-end: 0px;
       /*  width: 100%; */ */
    
    }
  
  </style>
   <!-- <div class="backstretch" backstretch backstretch-images="images" backstretch-duration="5000" backstretch-fade="1"> -->
    
   <!--  <div class="fade-in-right-big smooth ng-scope text-center"> -->
    <!--  <div class="container w-xxl w-auto-xs ng-scope well margin-top-5 p-t-b-0"> -->
      <!-- <a href="http://www.marsaocean.com" target="_blank" class="navbar-brand block ng-binding"><div style="text-align: -webkit-center;"><img src="/MARSALINER/img/GFSLandingLogo.png" id="cont_abut2" /></div></a> -->
     <!--  <div class="wrapper text-center"> -->
       
    <!--   </div> -->
      <!-- <form name="form" class="form-validation ng-dirty ng-valid-parse ng-valid ng-valid-required p-b-0" action="j_perform_login" method="POST">
       <div class="text-danger wrapper text-center ng-binding ng-hide" ng-show="authError"></div>
       <div class="list-group list-group-sm">
        <div class="list-group-item p-0">
         <input type="text" placeholder="User Id" class="form-control no-border" ng-model="user.email" required>
         	<input type="hidden" name="j_username" ng-model="user.encryptemail" value="{{user.encryptemail}}">
        </div>
        <div class="list-group-item p-0">
         <input type="password" placeholder="Password" class="form-control no-border" ng-model="user.password" required>
         <input type="hidden" name="j_password" ng-model="user.encryptpassword" value="{{user.encryptpassword}}" >
        </div>
       </div>
       <button type="submit" class="btn btn-lg btn-success btn-block" ng-click="loginencrypt()">Log in</button>
       <div class="text-center m-t m-b">
        <a ui-sref="access.forgotpwd" href="/MARSALINER/forgotpwd">Forgot password ?</a>
       </div>
      </form> -->
    <!--  </div> -->
    </div>
   </div>
   
   
   <style>
     /* The picture (bg-home-6.png, 1519x387) is a wide banner. Cover would zoom it and cut the ship, so on
        wide screens the sharp picture is shown at full width, undistorted, in the middle (::before, 25.48vw =
        width x 387/1519). The sky colour above it and the sea colour below it fill the rest, and the picture's
        top and bottom edges fade into them. */
     .login-bg { background: linear-gradient(to bottom, #9fb1d1 0, #9fb1d1 50%, #263b57 50%, #263b57 100%); isolation: isolate; overflow: hidden; }
     .login-bg::before {
       content: ''; position: absolute; left: 0; right: 0; top: 50%; height: 25.48vw; transform: translateY(-50%); z-index: -1;
       background: url('img/bg-home-6.png') center center / 100% 100% no-repeat;
       -webkit-mask-image: linear-gradient(to bottom, transparent 0, #000 16%, #000 84%, transparent 100%);
       mask-image: linear-gradient(to bottom, transparent 0, #000 16%, #000 84%, transparent 100%);
     }
     /* narrow or tall windows: a full-width banner would be tiny, so fill the window and keep the ship in view */
     @media (max-width: 991px), (max-aspect-ratio: 5/4) {
       .login-bg::before { top: 0; height: 100%; transform: none; background-size: cover; -webkit-mask-image: none; mask-image: none; }
     }
     /* wide screens: the card sits in the open sea to the right of the ship (the ship ends at 76% of the picture width) */
     @media (min-width: 992px) and (min-aspect-ratio: 5/4) {
       .login-card { width: clamp(300px, 22vw, 440px) !important; margin-right: -8px; }
     }
     /* short screens: tighter spacing */
     @media (min-width: 992px) and (min-aspect-ratio: 5/4) and (max-height: 720px) {
       .login-card { padding: 16px 24px !important; }
       .login-card p { margin: 0 0 8px 0 !important; }
       .login-card input { padding: 8px 12px !important; margin: 4px 0 10px 0 !important; }
       .login-card button { padding: 9px !important; }
       .login-card form > div { margin-bottom: 10px !important; }
     }
   </style>
   <div class="login-bg" style="margin:0; font-family:'Poppins', sans-serif; display:flex; align-items:center; justify-content:flex-end; padding-right:24px; box-sizing:border-box; position:relative; height:100vh;">

  <!-- Brand: top left -->
  <div style="position:absolute; top:24px; left:24px; display:flex; align-items:center; gap:12px;">
    <div style="background:#fff; border-radius:10px; padding:8px 10px; box-shadow:0 4px 12px rgba(0,0,0,0.15);">
      <img src="img/ParagonLogo.png" alt="WAVES Logo" style="height:52px; display:block;">
    </div>
    <div style="color:#0d2851;">
      <div style="font-size:21px; font-weight:700; line-height:1.2;">MARSA LINER</div>
    </div>
  </div>

  <div class="login-card" style="background:rgba(255,255,255,0.62); backdrop-filter:blur(12px); -webkit-backdrop-filter:blur(12px); border:1px solid rgba(255,255,255,0.75); padding:30px 26px; border-radius:14px; width:350px; box-sizing:border-box; box-shadow:0 12px 30px rgba(0,0,0,0.25); font-family:'Poppins', sans-serif;">

    <div style="width:36px; height:3px; background:#16a34a; border-radius:2px; margin-bottom:14px;"></div>

    <!-- Title -->
    <h2 style="text-align:left; color:#0d2851; margin:0 0 6px 0; font-size:23px; font-weight:700;">Welcome Back</h2>
    <p style="text-align:left; color:#3f4a5a; font-size:13px; margin-bottom:22px; font-weight:400;">
      Login to continue with MARSA LINER
    </p>
    
    <strong>
        <c:if test="${param['l'] eq 'true' && param['s'] eq 'true' }">
         <div>
          <span class="text-danger">Session Timed Out. Please Login Again.</span>
         </div>
        </c:if>
        <c:if test="${param['l'] eq 'true' && param['s'] eq 'false' }">
         <div>
          <span class="text-success">Logged Out Successfully</span>
         </div>
        </c:if>
        <c:if test="${param['l'] eq 'false' && param['s'] eq 'false' }">
         <div>
          <span class="text-danger">Please login again</span>
         </div>
        </c:if>
        
        <c:if test="${param['error'] eq 'true'}">
         <div>
          <span class="text-danger">${sessionScope["SPRING_SECURITY_LAST_EXCEPTION"].message}</span>
         </div>
        </c:if>
        <c:if test="${not empty sessionScope['SPRING_SECURITY_LAST_EXCEPTION'].message}">
         <div>
          <span class="text-danger">${sessionScope["SPRING_SECURITY_LAST_EXCEPTION"].message}</span>
         </div>
        </c:if>
        <c:if test="${not empty requestScope['SPRING_SECURITY_LAST_EXCEPTION'].message}">
		  <div class="text-danger">
		    ${requestScope['SPRING_SECURITY_LAST_EXCEPTION'].getMessage()}
		  </div>
		</c:if>
		
		<c:if test="${not empty param.error}">
			<div class="text-danger">${param.error}</div>
		</c:if>
      </strong>

    <!-- Form -->
    <form ng-dirty ng-valid-parse ng-valid ng-valid-required p-b-0" action="j_perform_login" method="POST">
    <div class="text-danger wrapper text-center ng-binding ng-hide" ng-show="authError"></div>
      <label style="font-size:11px; color:#3f4a5a; font-weight:600; text-transform:uppercase; letter-spacing:1.5px;">User Id</label>
      
      <input type="text" placeholder="User Id"  ng-model="user.email" required style="width:100%; padding:12px; margin:8px 0 18px 0; border:1px solid #ccc; border-radius:10px; box-sizing:border-box; font-family:'Poppins', sans-serif;">
         	<input type="hidden" name="j_username" ng-model="user.encryptemail" value="{{user.encryptemail}}">

      <label style="font-size:11px; color:#3f4a5a; font-weight:600; text-transform:uppercase; letter-spacing:1.5px;">Password</label>
      
      <input type="password" placeholder="Password" ng-model="user.password" required style="width:100%; padding:12px; margin:8px 0 15px 0; border:1px solid #ccc; border-radius:10px; box-sizing:border-box; font-family:'Poppins', sans-serif;">
         <input type="hidden" name="j_password" ng-model="user.encryptpassword" value="{{user.encryptpassword}}" >
      <!-- Remember + Forgot -->
      <div style="display:flex; justify-content:center; align-items:center; font-size:13px; margin-bottom:20px;">
      <!--   <label style="font-weight:400;">
          <input type="checkbox" style="margin-right:6px;"> Remember me
        </label> -->
        <a href="/MARSALINER/forgotpwd" style="color:#16a34a; text-decoration:none; font-weight:500;">Forgot password?</a>
      </div>

      <!-- Login Button -->
      <button type="submit"
        style="width:100%; background-color:#16a34a; color:white; padding:12px; border:none; border-radius:10px; font-size:15px; font-weight:600; cursor:pointer; font-family:'Poppins', sans-serif;" ng-click="loginencrypt()">
        Login
      </button>
    </form>

    <!-- Divider -->

    <!-- Signup link -->
    <p style="text-align:center; font-size:14px; color:#555; font-weight:400;">
      MARSA LINER  &copy;
        <fmt:formatDate value="${date}" pattern="yyyy" />
    </p>
  </div>

</div>

<script>
  window.addEventListener('DOMContentLoaded', function () {
    const url = new URL(window.location.href);
    if (url.searchParams.has('error')) {
      // Show alert if you like (optional)
      alert(url.searchParams.get('error'));

      // Remove error param from the URL without refreshing the page
      url.searchParams.delete('error');
      window.history.replaceState({}, document.title, url.pathname);
    }
  });
</script>
   
 <!--  </div> -->
<!--  </div> -->
<!--  <script src="js/loginscripts.js"></script> -->
  <%@include file="loginscripts.jsp"%>
</body>
</html>
