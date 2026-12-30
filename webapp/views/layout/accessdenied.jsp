<%@ taglib uri='http://java.sun.com/jsp/jstl/core' prefix='c'%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="security"%>
<jsp:useBean id="date" class="java.util.Date" />
<!doctype html>
<!--[if gt IE 8]><!-->
<html class="no-js">
<!--<![endif]-->
<head>
<meta charset="utf-8">
<meta http-equiv="X-UA-Compatible" content="IE=edge,chrome=1">
<title>Access Denied</title>
<meta name="description" content="">
<meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0">
<link rel="stylesheet" href="/css/bootstrap.css" type="text/css" />
<link rel="stylesheet" href="/css/font-awesome.min.css" type="text/css" />
<link rel="stylesheet" href="/css/simple-line-icons.css" type="text/css" />
<style type="text/css">
.p-t-50 {
	padding-top: 50px;
}
</style>
</head>
<body>
 <div>
  <div class="view-container">
   <section id="content" class="animate-fade-up p-t-50">
    <div class="page-err">
     <div class="err-container">
      <div class="text-center">
       <div class="err-status">
        <h1>404</h1>
       </div>
       <div class="err-message">
        <h2>Page not found</h2>
       </div>
       <div class="err-body">
        <a href="/" class="btn btn-lg btn-goback">
         <span class="glyphicon glyphicon-home"></span>
         <span class="space"></span>
         Go Back to Home Page
        </a>
       </div>
      </div>
     </div>
     <div class="footer text-center">Marsa &copy; 2014</div>
    </div>
   </section>
  </div>
 </div>
</body>
</html>