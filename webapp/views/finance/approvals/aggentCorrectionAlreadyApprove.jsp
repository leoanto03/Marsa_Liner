<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>

<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<%@ page contentType="text/html; charset=UTF-8" %>
<meta name="GENERATOR" content="IBM WebSphere Studio">
<meta http-equiv="Content-Style-Type" content="text/css">

<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Already Approved</title>
</head>
<body>

<br><br><br><br><br><br><br>

<c:set var="object1" value="${agentCorrectionResultBean}" />

<center><img style="width:325px" src="/MARSALINER/img/AlreadyApprove.png"></center>

<center><span><b style="font-size:30px" >${object1.claimId} ${object1.errorMessage}</b></span></center>
    
</body>
</html>