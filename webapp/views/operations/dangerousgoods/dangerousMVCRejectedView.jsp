<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
 <%@ taglib uri='http://java.sun.com/jsp/jstl/core' prefix='c'%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="security"%>
<script type="text/javascript" src="js/vendor/crypto-js.js"></script>
<!DOCTYPE html>
<html>
<head>
 <meta charset="ISO-8859-1">
<title>MARSALINER DG APPROVED </title>
<link rel="icon" type="image/png" sizes="32x32" href="/img/MARSALINER/favicon.jpg">
<c:set var="hdr" value="${dangerousGoodsList}" />

</head>

<div>
	<img src="https://80.227.247.14:8041/MARSALINER/img/marsalogo.png"
		style="float: left !important; padding: 0px 0px 0px 15px !important; float: left !important; height: 40px; width: 200px;">
 	 
 	 
 	 
</div>

<body>
<br><br><br><br>
<div style="padding: 2%; font-family: Ubuntu !important; margin-top: -15px;">
	
	<p style="text-align:center"><b>${hdr.dgReqNo}</b>   Request Rejected  Successfully....</p>
	
	</div>
</body>
</html>