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
	text-align: right;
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
										<input type="text" class="form-control input-sm"
											id="companycode" ng-model="safeenInvoice.companycode"
											readonly>
										<!-- <selectivity list="companyList"
											property="safeenInvoice.CompanyCode" name="companyCode"
											ng-model="safeenInvoice.CompanyCode" validation="required"
											friendly-name="Company" form-name="safeenInvoiceForm"></selectivity> -->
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
											id="InvoiceDate" name="InvoiceDate"
											form-name="safeenInvoiceForm"
											data-ng-change="checkDatesCL(safeenInvoice.InvoiceDate)"
											friendly-name="Invoice Date" validation="required" />

									</div>
								</div>
							</div>



							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">General Invoice
										No</label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm"
											id="invoiceNo" ng-model="safeenInvoice.invoiceNo" readonly>
									</div>
								</div>
							</div>

							<!-- <div class="col-md-4 pull-right">
								<div class="form-group">
									<label class="col-md-5 control-label">BL Related</label> <label
										class="col-md-1 control-label"> <input type="checkbox"
										name="blrelated" id="blrelated"
										ng-model="safeenInvoice.BlRelated">
									</label>


								</div>

							</div> -->

						</fieldset>
					</div>

					<div class="col-sm-12">
						<fieldset>
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Vessel<span
										style="color: red;"></span></label>
									<div class="col-md-7">

										<input type="text" class="form-control input-sm"
											name="vesselid" id="vesselid"
											ng-model="safeenInvoice.vesselid" disabled="true">
										<!-- <selectivity list="VesselhdrList"
											property="safeenInvoice.VesselName" id="VesselName"
											ng-model="safeenInvoice.VesselName" name="VesselName"></selectivity> -->

									</div>
								</div>
							</div>
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Voyage<span
										style="color: red;"></span></label>
									<div class="col-md-7">

										<input type="text" class="form-control input-sm" name="voyage"
											id="voyage" ng-model="safeenInvoice.voyage" disabled="true">

										<!-- <selectivity list="voyagehdrList"
											property="safeenInvoice.Voyage"
											ng-model="safeenInvoice.Voyage" name="Voyage" id="Voyage"></selectivity> -->


									</div>
								</div>
							</div>

							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Units</label>
									<div class="col-md-7">
										<div class="row">
											<div class="col-md-6 custom-col-md-6 pull-left ">
												<label class="col-md-3 custom-col-md-3 control-label">20'</label>
												<input type="text" class="col-md-5 input-sm" id="tues20"
													ng-model="safeenInvoice.tues20" />
											</div>
											<div class="col-md-6 custom-col-md-6 pull-left">
												<label class="col-md-3 custom-col-md-3 control-label">40'</label>
												<input type="text" class="col-md-5 input-sm" id="tues40"
													ng-model="safeenInvoice.tues40" />
											</div>
										</div>
									</div>
								</div>
							</div>


						</fieldset>
					</div>
					<div class="col-sm-12">
						<fieldset>

							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Customer<span
										style="color: red;">*</span></label>
									<div class="col-md-7">

										<input type="text" class="form-control input-sm"
											name="customer" id="customer"
											ng-model="safeenInvoice.customer" disabled="true">
										<!-- <selectivity list="customerhdrList"
											property="safeenInvoice.CustomerName" id="customer"
											name="customer" ng-model="safeenInvoice.CustomerName"
											validation="required" friendly-name="Customer"
											form-name="safeenInvoiceForm"></selectivity> -->


									</div>
								</div>
							</div>

							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Payer<span
										style="color: red;">*</span></label>
									<div class="col-md-7">
										<selectivity list="payerList"
											property="safeenInvoice.payercode" id="payercode"
											name="payercode" ng-model="safeenInvoice.payercode"
											friendly-name="Customer" form-name="safeenInvoiceForm"></selectivity>

									</div>
								</div>
							</div>


							<div class="col-md-4" id="blcheck">
								<div class="form-group">
									<label class="col-md-5 control-label">BL</label>
									<div class="col-md-7">

										<input type="text" class="form-control input-sm" name="blno"
											id="blno" ng-model="safeenInvoice.blno" disabled="true">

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
										<input type="text" class="form-control input-sm"
											name="currency" id="currency"
											ng-model="safeenInvoice.currency" disabled="true">
									</div>
								</div>
							</div>
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Exchange Rate <span
										style="color: red;">*</span></label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm"
											name="exchangerate" ng-model="safeenInvoice.exchangerate"
											id="exchangerate" friendly-name="Exchange Rate"
											disabled="true" />
									</div>
								</div>
							</div>
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Subject</label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm" id="subject"
											ng-model="safeenInvoice.subject" name="subject"
											disabled="true">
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

										<input type="text" class="form-control input-sm" name="voyage"
											id="voyage" ng-model="safeenInvoice.pol" disabled="true">



									</div>
								</div>
							</div>



							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">POD</label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm" name="voyage"
											id="voyage" ng-model="safeenInvoice.pod" disabled="true">
										<!-- <selectivity list="PorthdrList" property="safeenInvoice.Pod"
											id="Pod"></selectivity> -->



									</div>
								</div>


							</div>

							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Service</label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm" id="sector"
											ng-model="safeenInvoice.sector" readonly>


									</div>
								</div>
							</div>

						</fieldset>
					</div>



				</div>


				<div class="table-responsive">
					<table class="table table-striped b-t b-light">
						<thead>
							<tr>
								<!-- <th colspan=1 class="width_1"></th> -->

								<!-- <th colspan=1 class="width_2 text-center visible-left">Sl
									No</th> -->
								<!-- <th colspan=1 class="width_13 text-center">Account Head</th>
								<th colspan=1 class="width_13 text-center">Sub Accout Code</th> -->
								<!-- <th colspan=1 class="width_13 text-center">Charges Name</th> -->
								<th colspan=1 class="width_13 text-center">Voyage</th>
								<th colspan=1 class="width_13 text-center">Vessel</th>
								<th colspan=1 class="width_13 text-center">Service</th>
								<th colspan=1 class="width_13 text-center">Narration</th>
								<th colspan=1 class="width_13 text-center">Exchange Rate</th>
								<th colspan=1 class="width_10 text-center">TC Amount</th>
								<th colspan=1 class=" width_10 text-center">BC
									Amount({{companyCurrency}})</th>
							</tr>
						</thead>

						<tbody
							ng-repeat="(trIndex, row) in safeenInvoice.invoiceDraftDetailList">
							<tr>
								<!-- <td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.select" id="section{{$index}}"><i></i></label></td>
								<td class="visible-left"><label ng-model="row.slNo"
									id="slNo{{$index}}" ng-bind="row.slNo"></label></td> -->

								<!-- <td><selectivity list="AccountHeadList"
										property="row.accountHead" id="accountHead{{$index}}"
										ng-model="row.accountHead" form-name="safeenInvoiceForm"
										name="{{ 'accountHead' + $index }}" validation="required"
										friendly-name="{{ 'Row' + $index + '(Account Head)'}}"></selectivity></td> -->
								<!-- <td>
									<div class="col-xs-12">
										<selectivity list="row.subAccountCodeList"
											property="row.subAccountCode"
											id="txtSubAccountCode{{$index}}"
											disabled="!row.isSubAccountCode"></selectivity>
									</div>

								</td> -->

								<!-- <td><input class="form-control input-sm" type="text" readonly
									ng-model="row.particulars" id="particulars{{$index}}"
									name="particulars{{$index}}"></td> -->


								<td><input class="form-control input-sm" type="text"
									readonly ng-model="row.voyage" id="voyage{{$index}}"
									name="voyage{{$index}}"></td>

								<td><input class="form-control input-sm" type="text"
									readonly ng-model="row.vesselid" id="vesselid{{$index}}"
									name="vesselid{{$index}}"></td>

								<td><input class="form-control input-sm" type="text"
									readonly ng-model="row.sector" id="sector{{$index}}"
									name="sector{{$index}}"></td>

								<td><input class="form-control input-sm" type="text"
									readonly ng-model="row.description" id="description{{$index}}"
									name="description{{$index}}"></td>

								<td><input class="form-control input-sm" type="text"
									class="form-control input-sm" type="text"
									ng-model="row.exchangerate" id="exchangerate{{$index}}"
									ng-blur="exchagerateGIhdr(safeenInvoice.currency,row.exchangerate,$index)"
									name="exchangerate{{$index}}"></td>

								<td><input class="form-control input-sm text-right"
									readonly type="text" ng-model="row.tcamount"
									id="tcAmount{{$index}}"
									ng-keyup="calculateTCtoBCAmount(row.tcAmount,$index,row)"
									name="tcAmount{{$index}}"></td>
								<td><input class="form-control input-sm text-right"
									readonly type="text" ng-model="row.bcamount"
									id="bcamount{{$index}}"
									ng-keyup="calculateBCtoTCAmount(row.bcamount,$index,row)"
									name="bcamount{{$index}}"></td>
							</tr>



							<!-- <tr>
								<td colspan="12">
									<div class="col-sm-12">

										<div class="col-sm-2 padding-top-5">
											<label class="col-md-4 control-label"> Voyage </label>
											<div class="col-md-8">
												<selectivity list="voyageList" property="row.voyageCode"
													id="voyageCode{{trIndex}}"></selectivity>
												<input class="form-control input-sm" type="text" readonly
													ng-model="row.voyage" id="voyage{{$index}}"
													name="voyage{{$index}}">
											</div>
										</div>

										<div class="col-sm-2 padding-top-5">
											<label class="col-md-5 control-label"> Vessel </label>
											<div class="col-md-7">
												<selectivity list="vesselList" property="row.vesselCode"
													id="vesselCode{{trIndex}}"></selectivity>
												<input class="form-control input-sm" type="text" readonly
													ng-model="row.vesselid" id="vesselid{{$index}}"
													name="vesselid{{$index}}">
											</div>
										</div>

										<div class="col-sm-2 padding-top-5">
											<label class="col-md-5 control-label"> Service </label>
											<div class="col-md-7">
												<selectivity list="sectorList" property="row.sectorCode"
													id="sectorCode{{trIndex}}"></selectivity>
												<input class="form-control input-sm" type="text" readonly
													ng-model="row.sector" id="sector{{$index}}"
													name="sector{{$index}}">
											</div>
										</div>



									</div>
								</td>
							</tr> -->

						</tbody>

					</table>

					<!-- <div class="padding-right-5">
						<div class="col-md-4">
							<button ng-click="addRow(safeenInvoice.invoiceDraftDetailList)"
								class="btn btn-sm btn-info" tooltip="Add Row" ng-disabled=""
								type="button">
								<i class="fa fa-plus"></i>
							</button>
							<button
								ng-click="removeRow(safeenInvoice.invoiceDraftDetailList)"
								class="btn btn-sm btn-danger" type="button" tooltip="Delete">
								<i class="fa  fa-trash-o"></i>
							</button>
						</div>

					</div> -->
				</div>
				<div class="col-md-8" style="margin-top: -1%; margin-left: 30%;">
					<div class="form-group">
						<label class="col-md-6 control-label">Total</label>
						<div class="col-md-3">
							<input type="text" class="form-control input-sm text-right"
								id="tottcAmount" name="tottcAmount"
								ng-model="safeenInvoice.tottcAmount" readonly>
						</div>
						<div class="col-md-3">
							<input type="text" class="form-control input-sm text-right"
								id="totbcAmount" name="totbcAmount"
								ng-model="safeenInvoice.totbcAmount" readonly>
						</div>
					</div>
				</div>


				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" type="button"
								ng-if="!safeenInvoice.isEdit"
								ng-click="onSubmit(safeenInvoiceForm,safeenInvoice)">
								<i class="fa fa-save"></i> Invoice Generate
							</button>

							<button class="btn btn-danger" ng-click="cancel()" type="button">
								<i class="fa fa-close"></i> Cancel
							</button>

						</div>
					</div>
				</div>
				<!-- sub table Ends -->
			</form>
		</div>
	</div>
</div>
<script>
    //select all desired input fields and attach tooltips to them
    $("#myform :input").tooltip({

        // place tooltip on the right edge
        position : "center right",

        // a little tweaking of the position
        offset : [ -2, 10 ],

        // use the built-in fadeIn/fadeOut effect
        effect : "fade",

        // custom opacity setting
        opacity : 0.7

    });
</script>
<script type="text/ng-template" id="myModalContentl">
<div class="modal-header"></div>
<div class="row">
<div class="col-lg-12">
		<div class="form-group">
<label class="control-label padder-v padder fontSize16">{{errorName}}</label>
		</div>
</div>
</div>
<div class="modal-footer">
	<button class="btn btn-info" type="button" ng-click="generateConfirm()">OK</button>

	<button class="btn btn-warning" ng-click="closeErrorDialog()">Close</button>
</div>
</div>
</div>
</script>

<script type="text/ng-template" id="checkDuplicateInvoiceModal">

<div class="modal-header"> Invoice has been generated for the customer, Do you want to continue further Billing </div>
<div class="row">
</div>
<div class="modal-footer">
	<button class="btn btn-info" type="button" ng-click="ConfirmInvoice()">OK</button>
	<button class="btn btn-danger" ng-click="closeDialogBox()">Cancel</button>
</div>
 </script>

