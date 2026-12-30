<style type="text/css">
.nav-justified>li, .nav-tabs.nav-justified>li {
	background-color: #3B8A8A;
}

.tab-content {
	padding: 0px !important;
}
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <tabset justified="true" class="tab-container"> <tab heading="VESSEL DETAILS"> <%@include
    file="postFixtureVesselDetailView.jsp"%> </tab> <tab heading="CHARTER HIRE MASTER" > <%@include
    file="charterHireView.jsp"%> </tab> <tab heading="INSURANCE MASTER"> <%@include
    file="insuranceMasterView.jsp"%> </tab> </tabset>
  </div>
 </div>
</div>