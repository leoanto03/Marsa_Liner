<style>
.ui-select-bootstrap .pull-left {
	float: left !important;
}

 
.ngdialog {
	z-index: 1000;
}

.ngdialog.ngdialog-theme-plain .ngdialog-content {
	max-width: 50%;
	width: 50%;
	position: absolute;
	top: 20%;
	left: 42%;
	margin: 0 auto;
}
</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<!-- <div class="breadcrumb-wrapper ng-scope"> -->

	<div class="panel panel-default panel-default-form ">
 		<%@include file="/views/layout/panel-header-form.jsp"%> 
		<div class="panel-body">
			<form name="followupRemForm" class="form-horizontal" novalidate>
				<br>
				<div class="row">
					<div class="col-sm-6 col-md-6 col-lg-6">
						<fieldset>
						 
						 
						 	<div class="form-group" style=" font-size: 17px; " >
								<label class="control-label col-md-4 col-lg-4">DG TKT ID :</label> 
								<div class="col-md-5">
 								<label class="control-label col-md-4 col-lg-4">{{dgtkt}} </label> 	 
										
								</div>
							</div>
							
							
                           	
							<div class="form-group" style=" font-size: 17px; " >
								<label class="control-label col-md-4 col-lg-4">Follow-Up  Remarks</label> 
								<div class="col-md-5">
 										<textarea type="text" class="form-control input-sm" name="followupRemarks" 
										ng-model="followupRemarks" ></textarea>
										
								</div>
							</div>
						</fieldset>
					</div>
					  
					 <br> <br>
					  <br> <br>
						<div class="row">
							<div class="col-md-12" style ="padding-left: 235px;">
								<button class="btn btn-success" type="button" 
									class="btn btn-success"
									ng-click="updateRemarks(dgtkt,followupRemarks)">
									<i class="fa fa-save"></i> Update
								</button>
								<button class="btn btn-danger" type="button"
									class="btn btn-danger" ng-click="popupCancel()">
									<i class="fa fa-close"></i> Cancel
								</button>
							</div>
						</div>
					</div>
			</form>
		</div>
	</div>
<!-- </div> -->
<script>
$(".ngdialog-close").remove();
</script>
