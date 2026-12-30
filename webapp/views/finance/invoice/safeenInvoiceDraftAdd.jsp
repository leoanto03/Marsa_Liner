<style>
.custom-col-md-6 {
	padding-right: 0px;
	padding-left: 0px;
}

.custom-col-md-3 {
	padding-right: 25px;
}

.tooltip {
	background-color: #000;
	border: 1px solid #fff;
	padding: 10px 15px;
	width: 200px;
	display: none;
	color: #fff;
	text-align: left;
	font-size: 12px;
	/* outline radius for mozilla/firefox only */
	-moz-box-shadow: 0 0 10px #000;
	-webkit-box-shadow: 0 0 10px #000;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form name="safeenInvoiceForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					<input type="hidden" ng-model="safeenInvoice.ExchangeRateFrom"
						id="ExchangeRateFrom" /> <input type="hidden"
						ng-model="safeenInvoice.ExchangeRateTo" id="ExchangeRateTo" /> <input
						type="hidden" ng-model="safeenInvoice.currencyValue"
						id="currencyValue" /> <input type="hidden"
						ng-model="safeenInvoice.fraction" id="fraction" />

					<div class="col-sm-12">
						<fieldset>
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Company<span
										style="color: red;">*</span></label>
									<div class="col-md-7">
										<selectivity list="companyList"
											property="safeenInvoice.companycode" name="companycode"
											ng-model="safeenInvoice.companycode" 
											friendly-name="Company" form-name="safeenInvoiceForm" disabled="true"></selectivity>
									</div>

								</div>
							</div> 
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Safeen Invoice<span
										style="color: red;">*</span></label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm text-right"
											name="invoiceNo" ng-model="safeenInvoice.invoiceNo"
											id="invoiceNo" disabled="true"/>
									</div>
								</div>
							</div>

							<div class="col-md-4">
								<div class="form-group">
									<label for="inputPassword" class="control-label col-md-5">Invoice
										Date<span style="color: red;">*</span>
									</label>
									<div class="col-md-7">
										<ng-bs3-datepicker data-ng-model="safeenInvoice.invoicedate"
											id="invoicedate" name="invoicedate"
											form-name="safeenInvoiceForm"
											data-ng-change="checkDatesCL(safeenInvoice.invoicedate)"
											friendly-name="Invoice Date" />
									</div>
								</div>
							</div>

							



						</fieldset>
					</div>

					<div class="col-sm-12">
						<fieldset>
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Vessel<span
										style="color: red;"></span></label>
									<div class="col-md-7">

										<input type="text" class="form-control input-sm text-right"
											name="vesselid" id="vesselid"
											ng-model="safeenInvoice.vesselid" disabled="true">

										<!-- <selectivity list="vesselList"
											property="safeenInvoice.vesselid" id="vesselid"
											ng-model="safeenInvoice.vesselid" name="vesselid"></selectivity> -->

									</div>
								</div>
							</div>
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Voyage<span
										style="color: red;"></span></label>
									<div class="col-md-7">

										<input type="text" class="form-control input-sm text-right"
											name="voyage" id="voyage" ng-model="safeenInvoice.voyage" disabled="true">

										<!-- <selectivity list="voyageList" property="safeenInvoice.voyage"
											ng-model="safeenInvoice.voyage" name="voyage" id="voyage"></selectivity> -->


									</div>
								</div>
							</div>

							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Payer<span
										style="color: red;">*</span></label>
									<div class="col-md-7">

										<!-- 		<input type="text" class="form-control input-sm text-right"
											name="payercode" id="payercode" ng-model="safeenInvoice.payercode"> -->

										<selectivity list="payerList"
											property="safeenInvoice.payercode" id="payercode"
											name="payercode" ng-model="safeenInvoice.payercode"
											friendly-name="Customer" form-name="safeenInvoiceForm"></selectivity>


									</div>
								</div>
							</div>



						</fieldset>
					</div>
					<div class="col-sm-12">
						<fieldset>
						
						<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">POL</label>
									<div class="col-md-7">
<!-- 										<selectivity list="portList" property="safeenInvoice.pol" -->
<!-- 											id="pol"></selectivity> -->
											<input type="text" class="form-control input-sm text-right"
											name="pol" id="pol" ng-model="safeenInvoice.pol" disabled="true">
									</div>
								</div>
							</div>

							<!-- <div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Customer<span
										style="color: red;">*</span></label>
									<div class="col-md-7">
									
									<input type="text" class="form-control input-sm text-right"
											name="customer" id="customer" ng-model="safeenInvoice.customer">
										
										 <selectivity list="customerList" id="customer" name="customer"
											 property="safeenInvoice.customer" ng-model="safeenInvoice.customer"
											friendly-name="Customer" form-name="safeenInvoiceForm"></selectivity> 


									</div>
								</div>
							</div> -->

							
							
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">POD</label>
									<div class="col-md-7">
<!-- 										<selectivity list="portList" property="safeenInvoice.pod" -->
<!-- 											id="pod"></selectivity> -->
											<input type="text" class="form-control input-sm text-right"
											name="pod" id="pod" ng-model="safeenInvoice.pod" disabled="true">



									</div>
								</div>
							</div>

							<div class="col-md-4" id="blcheck">
								<div class="form-group">
									<label class="col-md-5 control-label">BL</label>
									<div class="col-md-7">

										<selectivity list="blList" property="safeenInvoice.blno"
											name="blno" friendly-name="BL No."
											form-name="safeenInvoiceForm" id="blno"
											ng-model="safeenInvoice.bl" object="blno" disabled="true"></selectivity>

									</div>
								</div>
							</div>


						</fieldset>
					</div>

					<div class="col-sm-12">
						<fieldset>
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Currency<span
										style="color: red;">*</span></label>
									<div class="col-md-7">

										<input type="text" class="form-control input-sm text-right"
											name="Currency" id="currency"
											ng-model="safeenInvoice.currency" disabled="true">


									</div>

								</div>
							</div>
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Exchange Rate <span
										style="color: red;">*</span></label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm text-right"
											name="exchangerate" ng-model="safeenInvoice.exchangerate"
											id="exchangerate"
											friendly-name="Exchange Rate" disabled="true" />
									</div>
								</div>
							</div>
							
							<!-- <div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Safeen Invoice<span
										style="color: red;">*</span></label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm text-right"
											name="invoiceNo" ng-model="safeenInvoice.invoiceNo"
											id="invoiceNo" disabled="true"/>
									</div>
								</div>
							</div> -->


						</fieldset>
					</div>





					<div class="col-sm-12">
						<fieldset>
					</div>

					<!-- <div class="col-md-4">
						<div class="form-group">
							<label class="col-md-5 control-label">Service</label>
							<div class="col-md-7">

								<selectivity list="sectorList" id="servicename"
									ng-model="safeenInvoice.servicename"></selectivity>


							</div>
						</div>
					</div> -->

					<!-- <div class="col-md-4">
						<div class="form-group">
							<label class="col-md-5 control-label">Quotation<span
								style="color: red;">*</span></label>
							<div class="col-md-7">

								<input type="text" class="form-control input-sm" id="quotation"
									ng-model="safeenInvoice.quotation">
							</div>
						</div>
					</div> -->


				</div>
			</form>
		</div>


		<div class="table-responsive">
			<table class="table table-striped b-t b-light">
				<thead>
					<tr>
						<th colspan=1 class="width_2 text-center visible-left">Sl No</th>
						<th colspan=1 class="width_13 text-center">POL</th>
						<th colspan=1 class="width_13 text-center">POD</th>
						<th colspan=1 class="width_13 text-center">Charges Name</th>
						<th colspan=1 class="width_13 text-center">Container Type</th>
						<th colspan=1 class="width_5 text-center">QTY</th>
						<th colspan=1 class="width_5 text-center">Rate</th>
						<th colspan=1 class="width_10 text-center">Exchange Rate</th>
						<th colspan=1 class="width_10 text-center">TC Amount</th>
						<th colspan=1 class=" width_10 text-center">BC Amount</th>
					</tr>
				</thead>

				<tbody ng-repeat="(trIndex, row) in safeenInvoice.invoiceDraftDetailList" ng-controller="invoiceCtrl">
					<tr>

						<td class="visible-left"><label ng-model="row.slNo"
							id="slNo{{$index}}" ng-bind="row.slNo"></label></td>

						<td>

								<input class="form-control input-sm" type="text"
							class="form-control input-sm" type="text"
							ng-model="row.dtlpol" id="dtlpol{{trIndex}}"
							name="dtlpol{{trIndex}}" disabled="true" ></td>

						<td>

								<input class="form-control input-sm" type="text"
							class="form-control input-sm" type="text"
							ng-model="row.dtlpod" id="dtlpod{{trIndex}}"
							name="dtlpod{{trIndex}}" disabled="true" ></td>

						<td><input class="form-control input-sm" type="text"
							class="form-control input-sm" type="text"
							ng-model="row.subject" id="subject{{$index}}"
							name="subject{{$index}}" disabled="true" ></td>

						<td><input class="form-control input-sm" type="text"
							class="form-control input-sm" type="text"
							ng-model="row.conatainername" id="conatainername{{$index}}"
							name="conatainername{{$index}}" disabled="true" ></td>

						<td><input class="form-control input-sm" type="text"
							class="form-control input-sm" type="text" ng-model="row.qty"
							id="rate{{$index}}" name="rate{{$index}}" disabled="true"
							></td>



						<td><input class="form-control input-sm" type="text"
							class="form-control input-sm" type="text" ng-model="row.rate"
							id="rate{{$index}}" name="rate{{$index}}" disabled="true"
							></td>

						<td><input class="form-control input-sm" type="text"
							class="form-control input-sm" type="text"
							ng-model="row.exchangerate" id="exchangerate{{$index}}"
							ng-blur="exchagerateGIhdr(safeenInvoice.currency,row.exchangerate,$index)"
							name="exchangerate{{$index}}" ></td>

						<td><input class="form-control input-sm" type="text"
							class="form-control input-sm" type="text" ng-model="row.tcAmount"
							id="tcAmount{{$index}}" name="tcAmount{{$index}}" disabled="true"
							></td>

						<td><input class="form-control input-sm" type="text"
							class="form-control input-sm" type="text" ng-model="row.bcAmount"
							id="bcAmount{{$index}}" name="bcAmount{{$index}}" disabled="true"
							></td>

					</tr>
					<tr ng-if="trIndex == indexFlag">
					 
					
                        <td><label>Currency (MYR) Ex Rate:4.79</label></td>
						<td>
						    <selectivity list="vatAccountList"
								property="row.vatAccount" id="vatAccount{{$index}}"
								ng-model="row.vatAccount" form-name="generalInvoiceForm"
								name="{{ 'accountHead' + $index }}" disabled="true"
								friendly-name="{{ 'Row' + $index + '(Account Head)'}}"></selectivity>
								
						<td><selectivity list="vatTypeList" property="row.vatType"
								id="vatType{{$index}}" ng-model="row.vatType" disabled="true"
								form-name="generalInvoiceForm" name="{{ 'vatType' + $index }}"
								friendly-name="{{ 'Row' + $index + 'VAT Type)'}}"></selectivity>
								
						<td><selectivity list="vatPercList" property="row.vatPerc"
								id="vatPerc{{$index}}" ng-model="row.vatPerc" disabled="true"
								form-name="generalInvoiceForm" name="{{ 'vatPerc' + $index }}"
								friendly-name="{{ 'Row' + $index + 'VAT PERC)'}}"></selectivity>
						<td></td>
						<td></td>
						<td></td>
						
						<td><input class="form-control input-sm" type="text"
							class="form-control input-sm" type="text" 
							ng-model="row.vatTcAmount" id="vatTcAmount{{$index}}"
							name="vatTcAmount{{$index}}" disabled="true"></td>
						<td><input class="form-control input-sm" type="text"
							class="form-control input-sm" type="text"
							ng-model="row.vatBcAmount" id="vatBcAmount{{$index}}"
							name="vatBcAmount{{$index}}" disabled="true"></td>
					</tr>



				</tbody>
				

			</table>


			<!-- <div class="col-md-12" style="margin-top: 2%;">
				
				<div class="">

					<label class="col-md-1 control-label">Currency (MYR) Ex Rate:3.67</label>

					<div class="col-md-3"
						style="margin-left: 0%; width: 20% !important;">
						<selectivity list="vatAccountList" property="row.vatAccount"
							id="vatAccount{{$index}}" ng-model="row.vatAccount"
							form-name="generalInvoiceForm"
							name="{{ 'accountHead' + $index }}"
							friendly-name="{{ 'Row' + $index + '(Account Head)'}}"></selectivity>
					</div>
					<div class="col-md-3" style="width: 18% !important;">
						<selectivity list="vatTypeList" property="row.vatType"
							id="vatType{{$index}}" ng-model="row.vatType"
							form-name="generalInvoiceForm" name="{{ 'vatType' + $index }}"
							friendly-name="{{ 'Row' + $index + 'VAT Type)'}}">
					</div>
					<div class="col-md-3" style="width: 18% !important;">
						<selectivity list="vatPercList" property="row.vatPerc"
							id="vatPerc{{$index}}" ng-model="row.vatPerc"
							form-name="generalInvoiceForm" name="{{ 'vatPerc' + $index }}"
							friendly-name="{{ 'Row' + $index + 'VAT PERC)'}}">
					</div>
					 <div class="col-md-3"
						style="margin-left: 13%; width: 11% !important;">
						<input type="text" class="form-control input-sm text-right"
							id="vatTcAmount" name="vatTcAmount"
							ng-model="safeenInvoice.vatTcAmount" readonly>
					</div>
					<div class="col-md-3" style="width: 11% !important;">
						<input type="text" class="form-control input-sm text-right"
							id="vatBcAmount" name="vatBcAmount"
							ng-model="safeenInvoice.vatBcAmount" readonly>
					</div> 
					
				</div>
			</div> -->

			<div class="col-md-12" style="margin-top: 1%;">
					<div class="">
						<div class="col-md-3" style="margin-left: 78%;width: 11% !important;">
							<label style="padding-left: 21%;">Total Tc Amt</label> <input type="text"
								class="form-control input-sm text-right" id="tottcAmount"
								name="tottcAmount" ng-model="safeenInvoice.tottcAmount" readonly>
						</div>
						<div class="col-md-3" style="width: 11% !important;">
							<label style="padding-left: 21%;">Total Bc Amt</label> <input type="text"
								class="form-control input-sm text-right" id="totbcAmount"
								name="totbcAmount" ng-model="safeenInvoice.totbcAmount" readonly>
						</div>
					</div>
				</div>
			</div>
		</div>

		<div class="form-actions">
			<div class="row">
				<div class="col-md-12">
					<button class="btn btn-success" type="button"
						ng-if="!safeenInvoice.isEdit" ng-click="onSubmit(safeenInvoice,safeenInvoice.invoiceDraftDetailList)">
						<i class="fa fa-save"></i> Invoice Generate
					</button>

					<button class="btn btn-danger" ng-click="cancel()" type="button">
						<i class="fa fa-close"></i> Cancel
					</button>
					<!-- <button class="btn btn-success" type="button"
						ng-if="!safeenInvoice.isEdit"
						ng-click="onSubmitPrintPreview(safeenInvoiceForm,safeenInvoice)">
						<i class="fa fa-print"></i> Print Preview
					</button> -->
				</div>
			</div>
		</div>
		<!-- sub table Ends -->
		</form>
	</div>
</div>



