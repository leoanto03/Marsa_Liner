<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="wrapper-md">
			<div class="panel panel-default panel-default-form">

				<%@include file="/views/layout/panel-header-form.jsp"%>
				<input type="hidden" value="${form_code}" id="form_code_id">
				<div class="panel-body">
					<form name="trialBalanceForm" class="form-horizontal">
						<div class="row">

							<div class="col-sm-12 col-md-3 col-lg-3">
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label"> Type </label>
										<div class="col-md-7">
											<selectivity list="CategoryList" property="categoryType"
												id="categoryType" object="categoryType"></selectivity>
										</div>
									</div>
									<div class="form-group">
										<label class="col-md-5 control-label"> No.of Customer
										</label>
										<div class="col-md-7">
											<input type="number" class="form-control input-sm"
												name="limit" id="limit" value="10" validation="required" friendly-name="No Of Customers"
												ng-model="soa.limit"  form-name="trialBalanceForm"/>
										</div>
									</div>

								</fieldset>
							</div>

							<div class="col-sm-12 col-md-3 col-lg-3" ng-if="!isPayementCentre">
								<fieldset>
									<div class="form-group" >
										<label class="col-md-5 control-label"> Company <span
											style="color: red;">*</span>
										</label>
										<div class="col-md-7">
										<!-- 	<selectivity list="companyList" ng-model="soa.companyCode"
												property="soa.companyCode" id="companyCode"
												object="companyCode" name="companyCode"
												validation="required" friendly-name="Company"
												form-name="trialBalanceForm"></selectivity> -->

											<select id="txtCompanyCode" multiple="multiple"
												name="multiselect[]" ng-model="soa.companyCodes"
												ng-options="option.id as option.text for option in companyList"
												data-dropdownmultiselect>
											</select>
										</div>
									</div>

								</fieldset>
							</div>
							<div class="col-sm-12 col-md-3 col-lg-3" ng-if="isPayementCentre">
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label"> Payment centre
											<span style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<selectivity list="paymentList" ng-model="soa.paymentCode"
												property="soa.paymentCode" id="paymentCode"
												object="paymentCode" name="paymentCode"
												validation="required" friendly-name="Payment centre"
												form-name="trialBalanceForm"></selectivity>
										</div>
									</div>
								</fieldset>
							</div>


							<div class="col-sm-12 col-md-3 col-lg-3">
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label"> Payer Country </label>
										<div class="col-md-7">
											<selectivity list="payerCountryList" id="countryCode"
												name="countryCode" data-ng-model="soa.countryCode"
												property="soa.countryCode" object="countryCode"
												validation="required" friendly-name="country Code"
												form-name="trialBalanceForm" maxlength="50"></selectivity>
										</div>
									</div>


								</fieldset>

							</div>

							<div class="col-sm-12 col-md-3 col-lg-3">
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label">To Date</label>
										<div class="col-md-7">
											<div class="input-group input-append date" id="soaToDate">
												<input type="text" class="form-control input-sm"
													name="To Date" id="txtToDate" data-ng-model="soa.toDate"
													placeholder='dd/mm/yyyy' /> <span
													class="input-group-addon add-on"> <span
													class="glyphicon glyphicon-calendar"></span>
												</span>
											</div>
										</div>
									</div>


								</fieldset>

							</div>

						</div>
						<a id="SOACustomerExport" stype="display:none"
							href="filePath/SOACustomer.xls" download="SOACustomer.xls"></a>
						<!-- Form Action -->
						<div class="form-actions">
							<div class="row">
								<div class="col-md-12 ">
									  <button class="btn btn-success" ng-click="viewoutstandingReport(trialBalanceForm)">
            								<i class="fa fa-search"></i>View Report
           							</button>  
									<button class="btn btn-primary"
										ng-click="exportoutstandingReport() "  >
										Export Report</button>
									<button class="btn btn-info" type="reset"
										class="btn btn-success" ng-click="formreset()">
										<i class="fa fa-undo"></i>Reset
									</button>
								</div>
							</div>
						</div>
						<br>

						<div class="row">
							<div class="col-xs-12">
								<div id="jqgrid">
									<table id="soaCustomerGrid"></table>
									<div id="soaCustomerPage"></div>
								</div>
							</div>
						</div>

					</form>
				</div>
				<!-- /panel-body -->
			</div>
			<!-- /panel-default -->
		</div>
	</div>
</div>