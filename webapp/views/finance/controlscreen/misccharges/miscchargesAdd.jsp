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

										<selectivity list="mloList" property="misc.mlo"
											id="mlo_id" ng-model="misc.mlo" name="mlo_id"
											validation="required" friendly-name="Customer"
											form-name="TenderCalenderForm" disabled="disabled"></selectivity>
										<span class="input-group-btn ">
											<button class="btn btn-info input-sm" type="button"
												ng-click="clearData('MLO')" style="margin-top: -4px"
												ng-disabled="disabled">
												<i class="fa fa-times"></i>
											</button>
										</span>
									</div>

								</div>
							</div>

<div class="form-group ">
								<label class="col-md-5 control-label">Charge
								
								  <span style="color: red;">*</span>
								</label>
								<div class="col-md-7">
									<div class="input-group">

										<selectivity list="chargeList" property="misc.contype"
											id="contype_id" ng-model="misc.contype" name="contype_id"
											validation="required" friendly-name="Charge"
										form-name="TenderCalenderForm"  disabled="disabled"></selectivity>
										<span class="input-group-btn ">
											<button class="btn btn-info input-sm" type="button"
												ng-click="clearData('contype')" style="margin-top: -4px"
												ng-disabled="disabled">
												<i class="fa fa-times"></i>
											</button>
										</span>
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
										<selectivity list="payerList" property="misc.payer"
											id="payer_id" ng-model="misc.payer" name="payer_id"
											validation="required" friendly-name="Payer"
											form-name="TenderCalenderForm"  disabled="disabled"></selectivity>
										<span class="input-group-btn ">
											<button class="btn btn-info input-sm" type="button"
												ng-click="clearData('PAYER')" style="margin-top: -4px"
												ng-disabled="disabled">
												<i class="fa fa-times"></i>
											</button>
										</span>
									</div>



								</div>
							</div>
							<div class="form-group " ng-if="misc.contype!='REEFER MONITORING CHARGES'">
								<label class="col-md-5 control-label">D20</label>
								<div class="col-md-5">
									<div class="input-group">
										
									<input type="text" ng-model="misc.d20rate"
											class="form-control input-sm text-right"
											ng-disabled="disabled">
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
											ng-disabled="disabled">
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
											ng-disabled="disabled"><span>&nbsp;&nbsp;Rate</span>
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
											ng-disabled="disabled"><span>&nbsp;&nbsp;Rate</span>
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
											ng-disabled="disabled"><span>&nbsp;&nbsp;Rate</span>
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
											ng-disabled="disabled"><span>&nbsp;&nbsp;Rate</span>
							</div>
								
							</div>
						  
								
								  	<div class="form-group " ng-if="misc.contype!='REEFER MONITORING CHARGES'">
								<label class="col-md-5 control-label">M20 </label>
								<div class="col-md-5">
									<div class="input-group">
									<input type="text" ng-model="misc.m20rate"
											class="form-control input-sm text-right"
											ng-disabled="disabled">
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
											ng-disabled="disabled">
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
        <ng-bs3-datepicker data-ng-model="misc.validFrom" date-format="DD/MM/YYYY " form-name="TenderCalenderForm"
         name="validFrom"  id="validFrom" validation="required"
          friendly-name="Valid From"/>
        </div>
							</div>
							  <div class="form-group">
        <label for="inputPassword" class="control-label col-md-5">Active</label>
        <div class="col-md-5">
         <div class="checkbox">
          <label class="i-checks">
           <input type="checkbox" class="checkbox style-0" name="misc" ng-model="misc.active" ng-true-value="'true'" ng-false-value="'false'">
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
        <ng-bs3-datepicker data-ng-model="misc.validTo" date-format="DD/MM/YYYY " form-name="TenderCalenderForm"
         name="validTo"  id="validTo" validation="required"
          friendly-name="Valid Till"/>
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
								<button ng-model="add" class="btn btn-success" ng-if="!isEdit" type="button" class="btn btn-success"  ng-click="save(TenderCalenderForm,tenderCalendar)">
        <i class="fa fa-save"></i>
        Save
       </button>
       <button ng-model="add" class="btn btn-success" ng-if="isEdit" type="button" class="btn btn-success" ng-click="update(TenderCalenderForm,tenderCalendar)">
        <i class="fa fa-save"></i>
        Update
       </button>
       <button class="btn btn-info" type="button"  ng-click="reset()">
        <i class="fa fa-undo"></i>
        Reset
       </button>
       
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
