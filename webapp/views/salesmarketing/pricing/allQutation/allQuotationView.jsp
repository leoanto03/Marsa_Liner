<style>
.multiselect {
	width: 217px !important
}
</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<div class="panel-body">
		<div ng-if="type=='QO'">
		 <%@include file="quotView.jsp"%>
		 </div>
		 <div ng-if="type=='QT'">
		 <%@include file="transQuotView.jsp"%>
		 </div>
		  <div ng-if="type=='CRR'">
		 <%@include file="custRateReqView.jsp"%>
		 </div>
		  <div ng-if="type=='CRRT'">
		 <%@include file="transcustRateReqView.jsp"%>
		 </div>
		</div>
	</div>
</div>
 
