<%@ taglib uri='http://java.sun.com/jsp/jstl/core' prefix='c'%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="security"%>
<script type="text/javascript" src="js/vendor/crypto-js.js"></script>
<jsp:useBean id="date" class="java.util.Date" />
<html lang="en" data-ng-app="app" class="ng-scope">
<head>
<meta charset="utf-8">
<title>MARSA LINER </title>
<meta name="description"
 content="app, web app, responsive, responsive layout, admin, admin panel, admin dashboard, flat, flat ui, ui kit, AngularJS, ui route, charts, widgets, components">
<meta name="viewport" content="width=device-width, initial-scale=1, maximum-scale=1">
<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;500;600;700&display=swap" rel="stylesheet">
<link rel="icon" type="image/png" sizes="32x32" href="img/ParagonLogo.png">
<%@include file="loginstyles.jsp"%>
</head>
<body data-ng-controller="demoController" class="body-login-bg">
 <div class="lg-page">
  <div class="lg-shell">
   <div class="lg-brand">
    <div class="lg-logo"><img src="img/ParagonLogo.png" alt="Logo"></div>
    <div>
     <h1>MARSA LINER </h1>
     <p>Login to continue with MARSA LINER </p>
    </div>
   </div>

   <div class="lg-panel">
    <h2>Welcome Back</h2>
    <p class="lg-sub">Enter your User Id and password</p>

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

    <form action="j_perform_login" method="POST">
     <div class="text-danger wrapper text-center ng-binding ng-hide" ng-show="authError"></div>

     <label for="lgUser">User Id</label>
     <input type="text" id="lgUser" class="lg-input" placeholder="User Id" ng-model="user.email" required>
     <input type="hidden" name="j_username" ng-model="user.encryptemail" value="{{user.encryptemail}}">

     <label for="lgPassword">Password</label>
     <input type="password" id="lgPassword" class="lg-input" placeholder="Password" ng-model="user.password" required>
     <input type="hidden" name="j_password" ng-model="user.encryptpassword" value="{{user.encryptpassword}}">

     <div class="lg-forgot"><a href="/MARSALINER/forgotpwd">Forgot password?</a></div>

     <button type="submit" class="lg-button" ng-click="loginencrypt()">Login</button>
    </form>

    <p class="lg-copy">MARSA LINER &copy; <fmt:formatDate value="${date}" pattern="yyyy" /></p>
   </div>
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
