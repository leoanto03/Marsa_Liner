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
		<button class="btn btn-default" data-ng-click="addTab()"><i class="fa fa-plus"></i> Add Tab</button>
  		<button class="btn btn-default" data-ng-click="removeTab(charterHireHDRDynamicBean.charterHirDynObj)"><i class="fa fa-trash"></i> Remove Tab</button>
	  	<span style="float: right;"><b>Vessel : {{vesselMasterBean.vesselName}}</b></span>
	  	<tabset justified="true" class="tab-container"> 
	  	<tab heading="VESSEL DETAILS"> <%@include  file="postFixtureVesselDetail.jsp"%> </tab>
<%-- 	    <tab heading="CHARTER PARTY"> <%@include file="charterPartyDetails.jsp"%> </tab> --%>
			<%-- <tab heading="CHARTER HIRE MASTER" > <%@include file="vesselApprovalCharterHire.jsp"%> </tab> 
	    	<tab heading="CHARTER HIRE STATEMENT"> <%@include file="charterHireStatement.jsp"%> </tab>   
	    	<tab heading="INSURANCE MASTER"> <%@include   file="vesselApprovalInsuranceMaster.jsp"%> </tab> --%>
	    	
			<tab heading="{{row.title}}" ng-repeat="(trIndex, row) in charterHireHDRDynamicBean.charterHirDynObj" id="SubTab{{trIndex+1}}" >
			    <%@include file="vessApprCharterDynamicStatement.jsp"%>
			</tab>
	  	</tabset>
  </div>
 </div>
</div>
