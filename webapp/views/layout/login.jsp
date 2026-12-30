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
  <div class="lg-card">
   <div class="lg-logo"><img src="img/ParagonLogo.png" alt="Logo"></div>
   <h1>MARSA LINER</h1>
   <p class="lg-sub">Sign in to your account</p>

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

     <div class="lg-field">
      <i class="fa fa-user" aria-hidden="true"></i>
      <input type="text" id="lgUser" class="lg-input" placeholder=" " ng-model="user.email" required>
      <label for="lgUser">User Id</label>
     </div>
     <input type="hidden" name="j_username" ng-model="user.encryptemail" value="{{user.encryptemail}}">

     <div class="lg-field">
      <i class="fa fa-lock" aria-hidden="true"></i>
      <input type="password" id="lgPassword" class="lg-input" placeholder=" " ng-model="user.password" required>
      <label for="lgPassword">Password</label>
      <button type="button" class="lg-eye" aria-label="Show password"
       onclick="var p=document.getElementById('lgPassword');var show=p.type==='password';p.type=show?'text':'password';this.setAttribute('aria-label',show?'Hide password':'Show password');this.firstElementChild.className=show?'fa fa-eye-slash':'fa fa-eye';"><i class="fa fa-eye" aria-hidden="true"></i></button>
     </div>
     <input type="hidden" name="j_password" ng-model="user.encryptpassword" value="{{user.encryptpassword}}">

     <div class="lg-forgot"><a href="/MARSALINER/forgotpwd">Forgot password?</a></div>

     <button type="submit" class="lg-button" ng-click="loginencrypt()">Sign In</button>
    </form>

    <p class="lg-copy">MARSA LINER &copy; <fmt:formatDate value="${date}" pattern="yyyy" /></p>
  </div>

  <svg class="lg-waves" viewBox="0 0 1440 220" preserveAspectRatio="none" aria-hidden="true">
   <path class="lg-wave1" d="M0 110 C240 40 480 40 720 110 S1200 180 1440 100 V220 H0 Z"/>
   <path class="lg-wave2" d="M0 150 C240 90 480 90 720 150 S1200 200 1440 140 V220 H0 Z"/>
   <path class="lg-wave3" d="M0 185 C240 145 480 145 720 185 S1200 215 1440 175 V220 H0 Z"/>
  </svg>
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
