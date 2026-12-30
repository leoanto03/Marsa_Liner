<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en" data-ng-app="app" class="ng-scope">
<head>
<meta charset="utf-8">
<title>Marsa Ocean</title>
<meta name="viewport" content="width=device-width, initial-scale=1, maximum-scale=1">
<meta name="description"
 content="app, web app, responsive, responsive layout, admin, admin panel, admin dashboard, flat, flat ui, ui kit, AngularJS, ui route, charts, widgets, components">
<link rel="icon" type="image/png" sizes="32x32" href="img/favicon.png">
<!-- Css -->
<%@include file="styles.jsp"%>
<!-- <link rel="stylesheet" href="css/styles.min.css" type="text/css" /> -->
<%@include file="userrights.jsp"%>
<!-- Css -->
</head>
<body data-ng-controller="AppCtrl" class="{{app.settings.bodyStyle}} {{fontSizeClass}}">
 <toaster-container toaster-options="{'time-out': 3000, 'close-button':true, 'animation-class': 'toast-top-right'}"> </toaster-container>
 <div class="app app-aside-custom app-aside-folded app-framed" id="app" data-ui-view="root"></div>
<!-- Scripts -->
 <%@include file="scripts.jsp"%>
 <!-- <script src="js/scripts.js"></script> -->
 <%@include file="templates.jsp"%>
 <script type="text/javascript">
    app.config([ '$stateProvider', '$urlRouterProvider', function($stateProvider, $urlRouterProvider) {
        $urlRouterProvider.otherwise('vessel/master');
        $stateProvider.state('app', {
            abstract : true,
            views : {
                root : {
                    templateUrl : 'homepagelayoutframed'
                }
            }
        });
    } ]);
 </script>
 <!-- Scripts -->
</body>
</html>