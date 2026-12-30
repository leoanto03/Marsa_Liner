<!-- link and dropdown -->
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<security:authentication var="user" property="principal" />
<!-- Left nav -->
<script src="js/vendor/smartmenu/jquery.smartmenus.bootstrap.js"></script>
<script>
    document.addEventListener("keydown", function(event) {
        // Check if the "S" key is pressed
        if (event.ctrlKey && event.shiftKey && (event.key === "F" || event.key === "f")) {
            // Find the element with the "search-list" id
            var searchListElement = document.getElementById("search-list");

            // Perform your desired action on the element, e.g., show/hide, toggle a class, etc.
            if (searchListElement) {
                // For example, you can toggle a class to show/hide the element
                searchListElement.classList.toggle("active");
            }
        }
    });
</script>
<!-- navbar header -->
<div class="navbar-header {{app.settings.navbarHeaderColor}}">
 <button class="pull-right visible-xs dk" ui-toggle-class="show" data-target=".navbar-collapse">
  <i class="glyphicon glyphicon-align-justify"></i>
 </button>
 <!-- brand -->
  <c:if test="${user.companyCode == 'C0003'}">
  <a href="#/" class="navbar-brand text-lt">
  <img src="img/marsalogo.png" alt="." class="white" ng-show="app.settings.themeID!=5">
  <img src="img/marsalogo.png" alt="." class="white" ng-show="app.settings.themeID==5">
  <!-- <span class="hidden-folded m-l-xs">{{app.name}}</span> -->
 </a>
 </c:if>
 <c:if test="${user.companyCode !='C0003'}">
 <a href="#/" class="navbar-brand text-lt">
 <img src="img/ParagonLogo.png" alt="."  ng-show="app.settings.themeID!=5" >
  
  <img src="img/ParagonLogo.png" alt="." ng-show="app.settings.themeID==5">
  <!-- <span class="hidden-folded m-l-xs">{{app.name}}</span> -->
 </a>
 </c:if>
 <!-- / brand -->
</div>
<!-- / navbar header -->
<!-- navbar collapse -->
<div class="collapse pos-rlt navbar-collapse box-shadow {{app.settings.navbarCollapseColor}}">
 <!-- buttons -->
 <div class="nav navbar-nav hidden-xs" data-ng-show="visibility">
  <a href class="btn no-shadow navbar-btn" ng-click="app.settings.asideFolded = !app.settings.asideFolded">
   <i class="fa {{app.settings.asideFolded ? 'fa-indent' : 'fa-dedent'}} fa-fw"></i>
  </a>
 </div>
 <!-- / buttons -->
 <div data-ng-show="visibility"><%@include file="menu.jsp"%></div>
 <!-- / link and dropdown -->
 <!-- nabar right -->
 	<ul class="nav navbar-nav navbar-right top-menu-profile">
 	<li class="hidden-xs user-menu-align" tooltip="Screen Search" tooltip-placement="bottom" tooltip-trigger="mouseenter">
	   <a class="padding-top-5 padding-bottom-0 padding-right-0 padding-left-0" id="search" ui-toggle-class="active" target="#search-list" data-tooltip="Screen Search">
	    <i class="fa fa-search fontSize15 text-md wrapper-sm"></i>
	   </a>
	  </li>
	  <li class="hidden-xs user-menu-align" tooltip="Todo List" tooltip-placement="bottom" tooltip-trigger="mouseenter">
	   <a class="padding-top-5 padding-bottom-0 padding-right-0 padding-left-0" id="todo" ui-toggle-class="active" target="#todo-list">
	    <i class="fa fa-tasks fontSize15 text-md wrapper-sm"></i>
	   </a>
	  </li>
	  <%-- Approval notifications. The badge shows unread only; the bell opens the screen. --%>
	  <li class="hidden-xs user-menu-align cbp-bell-li" ng-controller="cbpNotificationBellCtrl"
	      tooltip="Notifications" tooltip-placement="bottom" tooltip-trigger="mouseenter">
	   <a class="padding-top-5 padding-bottom-0 padding-right-0 padding-left-0" ng-click="goToNotifications()">
	    <%-- Icon turns red as well as the badge, so the alert reads at a glance and does
	         not rely on noticing a small number. --%>
	    <i class="fa fa-bell fontSize15 text-md wrapper-sm"
	       ng-class="{'cbp-bell-alert': unreadCount > 0}"></i>
	    <span class="cbp-bell-badge" ng-if="unreadCount > 0">{{unreadCount > 99 ? '99+' : unreadCount}}</span>
	   </a>
	  </li>
	  <%-- IT Support tickets: open count for the signed-in user, red when something waits for them.
	       Shown to everyone, like the bell. The counts are worked out on the server from the session
	       user (ITSupportController.getMyTicketSummary); the script is supportTicketCtrl.js. --%>
	  <li class="hidden-xs user-menu-align it-ticket-li" ng-controller="supportTicketCtrl">
	   <a class="it-ticket-btn padding-top-5 padding-bottom-0 padding-right-0 padding-left-0" ui-sref="app.master.user.itsupport"
	      ng-class="{'has-action': hasAction}" title="{{titleText}}" aria-label="{{titleText}}">
	    <i class="fa fa-ticket fontSize15 text-md wrapper-sm" aria-hidden="true"></i>
	    <span class="it-ticket-badge" ng-show="badgeText">{{badgeText}}</span>
	   </a>
	  </li>
	  <c:if test="${user.userId == 'M001'}">
	  <li class="user-menu-align">
	   <a class="no-shadow pos-abt padding-top-15 padding-bottom-0 padding-right-0 padding-left-10" ui-toggle-class="active" target=".settings">
	    <i class="fa fa-gear"></i>
	   </a>
	  </li>
	  </c:if>
	<!--   <li class="hidden-xs user-menu-align" tooltip="Open Chat" tooltip-placement="bottom" tooltip-trigger="mouseenter">
	   <a class="padding-top-5 padding-bottom-0 padding-right-0 padding-left-0" ui-toggle-class="active" target=".chat-screen">
	    <i class="glyphicon glyphicon-comment text-md wrapper-sm"></i>
	   </a>
	  </li> -->
	  <li class="hidden-xs user-menu-align" tooltip="Full Screen Mode" tooltip-placement="bottom" tooltip-trigger="mouseenter">
	   <a class="padding-top-15 padding-bottom-0 padding-right-0 padding-left-10" ui-fullscreen></a>
	  </li>
 </ul>
 	<!-- Welcome User -->
  <ul class="nav navbar-nav navbar-right top-menu-welcome">
  	  <li class="hidden-xs pull-right" tooltip="">
	   <a class="padding-top-0 padding-bottom-0">
	    Welcome! <span class="text-capitalize" style ="text-transform: uppercase !important;"><c:out value="${fn:toLowerCase(user.username)}" /></span>
	   </a>
	  </li>
  </ul>
  <!-- User Profile -->
  <ul class="nav navbar-nav navbar-right">
  	<li class="dropdown" dropdown>
	   <a href class="dropdown-toggle clear" dropdown-toggle>
	    <span class="thumb-sm avatar pull-right m-t-n-sm m-b-n-sm m-l-sm">
	    
	    					<img src="<c:out value="${user.profileImg}" />"  onError="this.onerror=null;this.src='img/a0.jpg';" alt="..."> <i
					class="on md b-white bottom"></i>
			</span> <b class="caret"></b>
	    <%--  <img src="<c:out value="${user.profileImg}" />" alt="...">
	     <i class="on md b-white bottom"></i>
	    </span>
	    <b class="caret"></b> --%>
	   </a>
	   <!-- dropdown -->
	   <ul class="dropdown-menu animated fadeInRight w">
	    <li>
	     <a data-ui-sref="app.user.update">
	      <span class="text-capitalize">
	       <c:out value="${fn:toLowerCase(user.username)}" />
	      </span>
	      <span class="text-capitalize">
	       (
	       <c:out value="${user.companyCountry}" />
	       )
	      </span>
	     </a>
	    </li>
	    <li class="divider"></li>
	    <li>
	     <a href="logout">Logout</a>
	    </li>
	   </ul>
	   <!-- / dropdown -->
	  </li>
  </ul>
 <!-- / navbar right -->
</div>
<!-- / navbar collapse -->