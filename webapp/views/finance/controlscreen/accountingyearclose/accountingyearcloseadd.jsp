<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<!-- <div class="panel-heading panel-heading-form font-bold"> -->
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="accountingyearcloseForm"
				ng-submit="save(accountingyearcloseForm)"
				novalidate>
				
				
				
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-6 col-lg-offset-3">
						<fieldset>


							<div class="form-group">
								<label class="col-md-4 control-label">From Date<span style="color: red;">*</span></label>
								<div class="col-md-6 inputGroupContainer">


									<div class="input-group input-append date">
										<input type="text" class="form-control input-sm" 
											id="previousClosedYear" name="previousClosedYear" 
											ng-model="accountingYearClose.fromdate" validation="required" friendly-name="From Date"/> <span
											class="input-group-addon add-on"><span
											class="glyphicon glyphicon-calendar"></span></span>
									</div>

								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label">To Date<span style="color: red;">*</span></label>
								<div class="col-md-6 inputGroupContainer">

									<div class="input-group input-append date">
										<input type="text" class="form-control input-sm" 
											id="yearToBeClosed" name="yearToBeClosed" 
											ng-model="accountingYearClose.todate" validation="required" friendly-name="To Date"/> <span
											class="input-group-addon add-on"><span
											class="glyphicon glyphicon-calendar"></span></span>
									</div>
<!-- 
									<div class="input-group input-append date">
										<input type="text" class="form-control input-sm" 
											id="yearToBeClosed" ng-model="accountingYearClose.todate"  validation="required" friendly-name="To Date"/> <span
											class="input-group-addon add-on"><span
											class="glyphicon glyphicon-calendar"></span></span>
									</div> -->

								</div>
							</div>


							<div class="form-group">
						
										<label class="col-md-4 control-label"> Company Group
										</label>
										<div class="col-md-6">
										<selectivity list="companyGroupList" ng-model="accountingYearClose.groupid"
					             property="accountingYearClose.groupid" id="groupid"  object="groupid"  name="groupid"
					              friendly-name="Company" form-name="profitLossSearchForm"></selectivity>
											<!-- <selectivity list="companyList" property="soa.companyCode" id="companyCode" object="companyCode" validation="required" friendly-name="Company" form-name="trialBalanceForm"></selectivity> -->
										</div>
								
<!-- 								<label class="col-md-4 control-label"> Location <span style="color: red;">*</span></label> -->
<!-- 								<div class="col-md-6 inputGroupContainer"> -->
<!-- 									<selectivity list="companyList" ng-model="accountingYearClose.location" name="location" form-name="accountingyearcloseForm" -->
<!-- 										property="accountingYearClose.location" id="location" validation="required" friendly-name="Location"></selectivity> -->
<!-- 								</div> -->
							</div>
							
								
						
									<div class="form-group">
										<label class="col-md-4 control-label"> Company
											<span style="color: red;">*</span>
										</label>
										<div class="col-md-6">
											
											 <select id="txtCompanyCode" multiple="multiple" name="multiselect[]" ng-model="companyCodes"
											 ng-options="option.id as option.text for option in companyList" data-dropdownmultiselect>    
											   <option data-ng-repeat="option in companyList" value="{{getOptionId(option)}}" 
											   ng-selected="isOptionSelected(option)" data-ng-bind-template="{{option.text}}"></option>
											</select>
										</div>
									</div>
<!-- 									<div class="form-group"> -->
<!-- 							<label class="col-md-4 control-label"> Location <span style="color: red;">*</span></label>  -->
<!-- 								<div class="col-md-6 inputGroupContainer"> -->
<!-- 									<selectivity list="companyList" ng-model="accountingYearClose.location" name="location" form-name="accountingyearcloseForm" -->
<!-- 										property="accountingYearClose.location" id="location" validation="required" friendly-name="Location"></selectivity> -->
<!-- 								</div>  -->
<!-- 							</div> -->

						</fieldset>
					</div>
				</div>


				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
						 
							<button class="btn btn-success" ng-disabled="saveCheck" type="submit">
								<i class="fa fa-save"></i> Save
							</button>
						 
							
							<button class="btn btn-info" type="button" ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>
							<button class="btn btn-danger" ng-click="cancel()" type="button">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
