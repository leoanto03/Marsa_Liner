<style>
.ui-select-bootstrap .pull-left {
	float: left !important;
}

.ngdialog-content {
	width: 50% !important;
	bottom: 160px !important;
	margin: 0 auto !important;
}
</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form name="TenderCalenderForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group ">
								<label class="col-md-5 control-label">Customer
								  <span style="color: red;">*</span>
								</label>
								
								<div class="col-md-7">
									<div class="input-group">

					<label for="inputPassword" class="form-label-control" ng-bind="misc.custName"></label>

									</div>

								</div>
							</div>

<div class="form-group ">
								<label class="col-md-5 control-label">Charge
								
								  <span style="color: red;">*</span>
								</label>
								<div class="col-md-7">
									<div class="input-group">
		<label for="inputPassword" class="form-label-control" ng-bind="misc.contype"></label>

									</div>

								</div>
							</div>
						


						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group ">
								<label class="col-md-5 control-label">Payer
								
								  <span style="color: red;">*</span>
								</label>
								<div class="col-md-7">
									<div class="input-group">
		<label for="inputPassword" class="form-label-control" ng-bind="misc.payerName"></label>

									</div>



								</div>
							</div>
							<div class="form-group " ng-if="misc.contype!='REEFER MONITORING CHARGES'">
								<label class="col-md-5 control-label">D20</label>
								<div class="col-md-5">
									<div class="input-group">
										
									<input type="text" ng-model="misc.d20rate"
											class="form-control input-sm text-right"
											disabled="true">
											<span>&nbsp;&nbsp;Rate</span>
									</div>



								</div>
							</div>
						  	<div class="form-group " ng-if="misc.contype!='REEFER MONITORING CHARGES'">
								<label class="col-md-5 control-label">D40</label>
								<div class="col-md-5">
									<div class="input-group">
									<input type="text" ng-model="misc.d40rate"
											class="form-control input-sm text-right"
										disabled="true">
											<span>&nbsp;&nbsp;Rate</span>
									</div>



								</div>
							</div>
								<div class="form-group  " ng-if="misc.contype=='REEFER MONITORING CHARGES'">
			<label class="col-md-5 control-label">D20</label>
								<div class="col-md-2">
									<div class="input-group">
									<input type="text" ng-model="misc.d20hour" 
											class="form-control input-sm text-right"
											disabled="true"><span>&nbsp;&nbsp;Hour</span>
											
									</div>



								</div>
								<div class="col-md-5">
								<div class="input-group">
									<input type="text" ng-model="misc.d20rate"
											class="form-control input-sm text-right"
											disabled="true"><span>&nbsp;&nbsp;Rate</span>
											</div>
							</div>
								
							</div>
							<div	class="form-group " ng-if="misc.contype=='REEFER MONITORING CHARGES'">
			<label class="col-md-5 control-label">D40</label>
								<div class="col-md-2">
									<div class="input-group">
									<input type="text" ng-model="misc.d40hour"
											class="form-control input-sm text-right"
											disabled="true"><span>&nbsp;&nbsp;Hour</span>
											
									</div>



								</div>
								<div class="col-md-5">
									<input type="text" ng-model="misc.d40rate"
											class="form-control input-sm text-right"
											disabled="true"><span>&nbsp;&nbsp;Rate</span>
							</div>
								
							</div>
							<div	class="form-group " ng-if="misc.contype=='REEFER MONITORING CHARGES'">
			<label class="col-md-5 control-label">M20</label>
								<div class="col-md-2">
									<div class="input-group">
									<input type="text" ng-model="misc.m20hour"
											class="form-control input-sm text-right"
											disabled="true"><span>&nbsp;&nbsp;Hour</span>
											
									</div>



								</div>
								<div class="col-md-5">
									<input type="text" ng-model="misc.m20rate"
											class="form-control input-sm text-right"
											disabled="true"><span>&nbsp;&nbsp;Rate</span>
							</div>
								
							</div>
							<div	class="form-group " ng-if="misc.contype=='REEFER MONITORING CHARGES'">
			<label class="col-md-5 control-label">M40</label>
								<div class="col-md-2">
									<div class="input-group">
									<input type="text" ng-model="misc.m40hour"
											class="form-control input-sm text-right"
											disabled="true"><span>&nbsp;&nbsp;Hour</span>
											
									</div>



								</div>
								<div class="col-md-5">
									<input type="text" ng-model="misc.m40rate"
											class="form-control input-sm text-right"
										disabled="true"><span>&nbsp;&nbsp;Rate</span>
							</div>
								
							</div>
						  
								
								  	<div class="form-group " ng-if="misc.contype!='REEFER MONITORING CHARGES'">
								<label class="col-md-5 control-label">M20 </label>
								<div class="col-md-5">
									<div class="input-group">
									<input type="text" ng-model="misc.m20rate"
											class="form-control input-sm text-right"
											disabled="true">
											<span>&nbsp;&nbsp;Rate</span>
									</div>



								</div>
							</div>
							
								  	<div class="form-group " ng-if="misc.contype!='REEFER MONITORING CHARGES'">
								<label class="col-md-5 control-label">M40</label>
								<div class="col-md-5">
									<div class="input-group">
									<input type="text" ng-model="misc.m40rate"
											class="form-control input-sm text-right"
											disabled="true">
											<span>&nbsp;&nbsp;Rate</span>
									</div>



								</div>
							</div>
							

						</fieldset>
					</div>
					
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Valid From
								  <span style="color: red;">*</span>
								 </label>
								<div class="col-md-6">
     	<label for="inputPassword" class="form-label-control" ng-bind="misc.validFrom"></label>
        </div>
							</div>
							  <div class="form-group">
        <label for="inputPassword" class="control-label col-md-5">Active</label>
        <div class="col-md-5">
         <div class="checkbox">
          <label class="i-checks">
           <input type="checkbox" class="checkbox style-0" name="misc" ng-model="misc.active" ng-true-value="'true'" ng-false-value="'false'" disabled="true">
           <i></i>
          </label>
         </div>
        </div>
       </div>
						
							

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label">Valid To 
								  <span style="color: red;">*</span>
								
								</label>
								<div class="col-md-6">
       	<label for="inputPassword" class="form-label-control" ng-bind="misc.validTo"></label>
        </div>
							</div>
									
						

						</fieldset>
					</div>


				</div>
		
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="content">
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12">
								
       
       <button class="btn btn-danger" type="reset" class="btn btn-success"  ng-click="cancel()">
        <i class="fa fa-close"></i>
        Cancel
       </button>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>

</div>
