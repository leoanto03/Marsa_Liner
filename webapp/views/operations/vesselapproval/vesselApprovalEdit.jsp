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
  <form novalidate name="vesselDetailForm" method="POST" class="form-horizontal">
   <tabset justified="true" class="tab-container"> <tab heading="VESSEL DETAILS"> <%@include
    file="vesselApprovalVesselDetail.jsp"%> </tab> </tabset>
    </form>
  </div>
 </div>
</div>
