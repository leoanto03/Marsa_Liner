<%@ taglib uri='http://java.sun.com/jsp/jstl/core' prefix='c'%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<!DOCTYPE html>
<html lang="en-us" data-ng-app="app">
<head>
<meta charset="utf-8">
<title>
 <tiles:insertAttribute name="title" ignore="true" />
</title>
<meta name="description" content="">
<meta name="author" content="">
<meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no">
<!-- #FAVICONS -->
<!-- <link rel="shortcut icon" href="img/favicon/favicon.ico" type="image/x-icon"> -->
<link rel="icon" type="image/png" sizes="32x32" href="img/favicon/favicon-32x32.png">
<!-- <link rel="icon" href="img/favicon/favicon.ico" type="image/x-icon"> -->
<!-- Basic Styles -->
<link rel="stylesheet" type="text/css" media="screen" href="css/vendor/bootstrap.min.css">
<link rel="stylesheet" type="text/css" media="screen" href="css/vendor/font-awesome.min.css">
<link rel="stylesheet" type="text/css" media="screen" href="css/vendor/loading-bar.css" />
<link rel="stylesheet" type="text/css" media="screen" href="css/app/smartadmin-production-plugins.min.css">
<link rel="stylesheet" type="text/css" media="screen" href="css/app/smartadmin-production.min.css">
<link rel="stylesheet" type="text/css" media="screen" href="css/app/smartadmin-skins.min.css">
<link rel="stylesheet" type="text/css" media="screen" href="css/app/demo.min.css">
<!-- #GOOGLE FONT -->
<link rel="stylesheet" href="http://fonts.googleapis.com/css?family=Open+Sans:400italic,700italic,300,400,700">
</head>
<body class="desktop-detected menu-on-top" data-ng-controller="AppCtrl">
 <tiles:insertAttribute name="header" />
 <tiles:insertAttribute name="menu" />
 <tiles:insertAttribute name="body" />
 <tiles:insertAttribute name="footer" />
 <!-- Javascript Libs -->
 <tiles:insertAttribute name="libscripts" />
 <!-- App Libs -->
 <tiles:insertAttribute name="appscripts" />
</body>
</html>