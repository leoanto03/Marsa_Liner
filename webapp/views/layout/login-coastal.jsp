<%@ taglib uri='http://java.sun.com/jsp/jstl/core' prefix='c'%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="security"%>
<jsp:useBean id="date" class="java.util.Date" />
<html lang="en" data-ng-app="app" class="ng-scope">
<head>
<meta charset="utf-8">
<title>Coastal</title>
<meta name="description"
 content="app, web app, responsive, responsive layout, admin, admin panel, admin dashboard, flat, flat ui, ui kit, AngularJS, ui route, charts, widgets, components">
<meta name="viewport" content="width=device-width, initial-scale=1, maximum-scale=1">
<link rel="icon" type="image/png" sizes="32x32" href="img/favicon.png">
<%@include file="loginstyles.jsp"%>
</head>
<body data-ng-controller="demoController" class="body-login-bg">
 <div class="app1" id="app1">
  <div class="demo">
   <div class="backstretch" backstretch backstretch-images="images" backstretch-duration="5000" backstretch-fade="1">
    <div class="fade-in-right-big smooth ng-scope">
     <div class="container w-xxl w-auto-xs ng-scope well margin-top-5 p-t-b-0 well-light">
      <a href="#" class="navbar-brand block ng-binding">Coastal</a>
      <div class="wrapper text-center">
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
        <c:if test="${not empty sessionScope['SPRING_SECURITY_LAST_EXCEPTION'].message}">
         <div>
          <span class="text-danger">${sessionScope["SPRING_SECURITY_LAST_EXCEPTION"].message}</span>
         </div>
        </c:if>
       </strong>
      </div>
      <form name="form" class="form-validation ng-dirty ng-valid-parse ng-valid ng-valid-required p-b-0" action="j_perform_login" method="POST">
       <div class="text-danger wrapper text-center ng-binding ng-hide" ng-show="authError"></div>
       <div class="list-group list-group-sm">
        <div class="list-group-item p-0">
         <input type="text" placeholder="User Id" class="form-control no-border" ng-model="user.email" name="j_username" required>
        </div>
        <div class="list-group-item p-0">
         <input type="password" placeholder="Password" class="form-control no-border" ng-model="user.password" name="j_password" required>
        </div>
       </div>
       <button type="submit" class="btn btn-lg btn-success btn-block" ng-click="login()">Log in</button>
       <div class="text-center m-t m-b">
        <a ui-sref="access.forgotpwd" href="#/forgotpwd">Forgot password?</a>
       </div>
      </form>
      <div class="text-center">
       <p>
        Coastal &copy;
        <fmt:formatDate value="${date}" pattern="yyyy" />
       </p>
      </div>
     </div>
    </div>
   </div>
  </div>
 </div>
 <%@include file="loginscripts.jsp"%>
</body>
</html>