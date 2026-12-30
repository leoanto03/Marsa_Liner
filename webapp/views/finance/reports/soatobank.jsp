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

							<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label"> Type </label>
										<div class="col-md-7">
											<selectivity list="CategoryList" property="categoryType"
												id="categoryType" object="categoryType"></selectivity>
										</div>

									</div>


								</fieldset>
							</div>

							<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group" ng-if="!isPayementCentre">
										<label class="col-md-5 control-label"> Company <span
											style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<selectivity list="companyList" ng-model="soa.companyCode"
												property="soa.companyCode" id="companyCode"
												object="companyCode" name="companyCode"
												validation="required" friendly-name="Company"
												form-name="trialBalanceForm"></selectivity>
											<!-- 											<selectivity list="companyList" property="soa.companyCode" id="companyCode" object="companyCode" validation="required" friendly-name="Company" form-name="trialBalanceForm"></selectivity> -->
										</div>
									</div>


									<div class="form-group" ng-if="isPayementCentre">
										<label class="col-md-5 control-label"> Payment centre
											<span style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<selectivity list="paymentList" ng-model="soa.paymentCode"
												property="soa.paymentCode" id="paymentCode"
												object="paymentCode" name="paymentCode"
												validation="required" friendly-name="Payment centre"
												form-name="trialBalanceForm"></selectivity>
											<!-- <selectivity list="paymentList" property="soa.paymentCode" id="paymentCode" object="paymentCode" validation="required" friendly-name="Payment Centre" form-name="trialBalanceForm"></selectivity> -->
										</div>
									</div>

								</fieldset>
							</div>


							<div class="col-sm-12 col-md-4 col-lg-4">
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

								</fieldset>
							</div>

						</div>
						<a id="SOACustomerExport" stype="display:none"
							href="filePath/SOACustomer.xls" download="SOACustomer.xls"></a> <a
							id="SOACustomerExport1" stype="display:none"
							href="filePath/Receivables.xls" download="Receivables.xls"></a> <a
							id="SOACustomerExportAdrian" stype="display:none"
							href="filePath/SOA_TO_BANK.xls" download="SOA_TO_BANK.xls"></a>
						<!-- Form Action -->
						<div class="form-actions">
							<div class="row">
								<div class="col-md-12 ">

									<button class="btn btn-success"
										ng-click="viewsoaCustomerReport(trialBalanceForm)">
										<i class="fa fa-search"></i>View Report
									</button>
									<button class="btn btn-primary"
										ng-click="exportsoaConsolidatedExcelAdrianChanges()">SOA
										TO BANK</button>

									<button class="btn btn-success"
										ng-click="exportsoaConsolidatedExcelAdrian()">All SOA
										Invoices</button>


									<button class="btn btn-success" ng-click="fileUpload()">
										<span class="fa fa-upload"> Upload </span>
									</button>



									<button class="btn btn-info" type="reset"
										class="btn btn-success" ng-click="formreset()">
										<i class="fa fa-undo"></i>Reset
									</button>
								</div>
							</div>
						</div>
						<br>
						<div class="row" ng-if="isBulkMail">
							<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label"> Invoice Type <span
											style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<selectivity list="invoiceTypeList"
												property="objsoa.invoiceType" id="invoiceType"
												object="invoiceType"></selectivity>
										</div>
									</div>
								</fieldset>
							</div>

							<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group" ng-if="isPayerselected">
										<label class="col-md-5 control-label"> Invoice <span
											style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<select id="txtInvoice" multiple="multiple"
												name="multiselect[]" ng-model="objsoa.bulkInvoice"
												ng-options="option.text for option in invoiceList"
												data-dropdownmultiselect>
												<option data-ng-repeat="option in invoiceList"
													value="{{getOptionId(option)}}"
													ng-selected="isOptionSelected(option)"
													data-ng-bind-template="{{option.text}}"></option>
											</select>
										</div>
									</div>
								</fieldset>
							</div>

							<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group">
										<button class="btn btn-success" ng-click="bulkPrint()">
											Bulk Print</button>
									</div>
								</fieldset>
							</div>


						</div>
						<div class="row">
							<div class="col-xs-12">
								<div id="jqgrid" ng-if=!isConsolidated>
									<table id="soaCustomerGrid"></table>
									<div id="soaCustomerPage"></div>
								</div>
							</div>
						</div>

						<div class="row">
							<div class="col-xs-12">
								<div id="jqgrid1" ng-if="isConsolidated && !soa.isInvoiceAmount">
									<table id="soaConsolidatedGrid"></table>
									<div id="soaConsolidatedPage"></div>
								</div>
							</div>
						</div>

						<div class="row">
							<div class="col-xs-12">
								<div id="jqgrid1" ng-if="isConsolidated && soa.isInvoiceAmount">
									<table id="soaConsolidatedGridinv"></table>
									<div id="soaConsolidatedPageinv"></div>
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


<script type="text/ng-template" id="fileModal">

<div class="modal-header"> File Upload</div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">
   <!--<input type="file"  class="form-control btn-primary" id="file" name="file">-->
   <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadPIFile(this)"  accept=".xls,.xlsx,.xlsm" />
  </div>
 </div> 
</div>
<div class="modal-footer">
<a href="assets/docs/JOURNAL_VOUCHER_UPLOAD.xlsx" class="control-label">Download sample excel file</a>
 <button class="btn btn-info" type="button" ng-click="uploadPIStatement()">OK</button>
 <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>
</div>
 </script>