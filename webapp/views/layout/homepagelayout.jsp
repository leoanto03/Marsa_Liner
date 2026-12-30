<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!-- navbar -->
<div class="app-header navbar">
 <%@include file="header.jsp"%>
</div>
<!-- / navbar -->
<!-- menu -->
<div class="app-aside hidden-xs {{app.settings.asideColor}}">
 <%@include file="aside.jsp"%>
</div>
<!-- / menu -->
<!-- content -->
<div class="app-content">
 <!-- deployment alert banner (controller on the always-present wrapper so the poll keeps running while hidden) -->
 <div ng-controller="deploymentAlertBannerCtrl">
  <div class="deployment-alert-bar" ng-if="alert.visible"
       ng-class="{'da-info':alert.severity=='INFO','da-warning':alert.severity=='WARNING','da-critical':alert.severity=='CRITICAL'}">
   <i class="fa fa-exclamation-triangle"></i>
   <span class="da-msg">{{alert.message}}</span>
   <a class="da-close" ng-click="dismiss()" title="Dismiss"><i class="fa fa-times"></i></a>
  </div>
 </div>
 <!-- / deployment alert banner -->
 <div ui-butterbar></div>
 <a href class="off-screen-toggle hide" ui-toggle-class="off-screen" data-target=".app-aside"></a>
 <div class="app-content-body fade-in-up" data-ui-view="content"></div>
</div>
<!-- /content -->
<!-- footer -->
<%@include file="footer.jsp"%>
<!-- / footer -->
<!-- settings -->
<div class="settings panel panel-default">
 <%@include file="settings.jsp"%>
</div>
<!-- / settings -->
<!-- chat -->
<div class="chat-screen panel panel-default">
 <%@include file="chats.jsp"%>
</div>
<!-- / chat -->
<!-- TodoList -->
<div class="chat-screen panel panel-default">
<%@include file="todoList.jsp"%>
</div>
<!-- /TodoList -->
<!-- Search -->
<div class="chat-screen panel panel-default">
<%@include file="searchScreens.jsp"%>
</div>  
<!-- /Search -->