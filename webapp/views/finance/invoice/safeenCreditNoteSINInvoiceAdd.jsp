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
											id="companycode" ng-model="invoiceViewHeader.companycode"
											readonly>

									</div>

								</div>
							</div>

							<div class="col-md-4">
								<div class="form-group">
									<label for="inputPassword" class="control-label col-md-5">Credit
										Note Date<span style="color: red;">*</span>
									</label>
									<div class="col-md-7">
										<ng-bs3-datepicker
											data-ng-model="invoiceViewHeader.creditnotedate"
											id="creditnotedate" name="creditnotedate"
											form-name="safeenInvoiceForm"
											data-ng-change="checkDatesCL(invoiceViewHeader.creditnotedate)"
											friendly-name="Invoice Date" validation="required" />

									</div>
								</div>
							</div>

							<div class="col-md-4">
								<div class="form-group">
									<label for="inputPassword" class="control-label col-md-5">Invoice
										Date<span style="color: red;">*</span>
									</label>
									<div class="col-md-7">
										<ng-bs3-datepicker data-ng-model="invoiceViewHeader.invoicedt"
											id="invoicedt" name="invoicedt" form-name="safeenInvoiceForm"
											data-ng-change="checkDatesCL(invoiceViewHeader.invoicedt)"
											friendly-name="Invoice Date" validation="required"/>

									</div>
								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-12">
						<fieldset>
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Payer<span
										style="color: red;">*</span></label>
									<div class="col-md-7">
										<selectivity list="payerList"
											property="invoiceViewHeader.payercode" id="payercode"
											name="payercode" ng-model="invoiceViewHeader.payercode"
											friendly-name="Customer" form-name="safeenInvoiceForm"></selectivity>

									</div>
								</div>
							</div>

							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Currency<span
										style="color: red;">*</span></label>

									<div class="col-md-7">
										<input type="text" class="form-control input-sm"
											name="creditnotecurrency" id="creditnotecurrency"
											ng-model="invoiceViewHeader.creditnotecurrency"
											disabled="true">
									</div>
								</div>
							</div>
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Subject</label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm"
											id="creditnotenarration"
											ng-model="invoiceViewHeader.creditnotenarration"
											name="creditnotenarration" disabled="true">
									</div>
								</div>
							</div>




						</fieldset>
					</div>

					<div class="col-sm-12">
						<fieldset>

							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Invoice No</label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm"
											id="creditnoteinvoiceno"
											ng-model="invoiceViewHeader.creditnoteinvoiceno" readonly>
									</div>
								</div>
							</div>
							
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Credit Note No</label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm"
											id="creditnoteno"
											ng-model="invoiceViewHeader.creditnoteno" readonly>
									</div>
								</div>
							</div>

							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Exchange Rate <span
										style="color: red;">*</span></label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm"
											name="creditnoteexchangerate"
											ng-model="invoiceViewHeader.creditnoteexchangerate"
											id="creditnoteexchangerate" friendly-name="Exchange Rate"
											disabled="true" />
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

						<tbody ng-repeat="(trIndex, row) in invoiceViewHeader.creditNoteInvoiceViewdetails">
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
									readonly ng-model="row.vessel" id="vessel{{$index}}"
									name="vessel{{$index}}"></td>

								<td><input class="form-control input-sm" type="text"
									readonly ng-model="row.sector" id="sector{{$index}}"
									name="sector{{$index}}"></td>

								<td><input class="form-control input-sm" type="text"
									readonly ng-model="row.dtlcreditnotenarration"
									id="dtlcreditnotenarration{{$index}}"
									name="dtlcreditnotenarration{{$index}}"></td>

								<td><input class="form-control input-sm" type="text"
									class="form-control input-sm" type="text"
									ng-model="row.exchangerate" id="exchangerate{{$index}}"
									ng-blur="exchagerateGIhdr(safeenInvoice.currency,row.exchangerate,$index)"
									name="exchangerate{{$index}}"></td>

								<td><input class="form-control input-sm text-right"
									readonly type="text" ng-model="row.dtlcreditnoteamount"
									id="dtlcreditnoteamount{{$index}}"
									ng-keyup="calculateTCtoBCAmount(row.dtlcreditnoteamount,$index,row)"
									name="dtlcreditnoteamount{{$index}}"></td>

								<td><input class="form-control input-sm text-right"
									readonly type="text" ng-model="row.dtlcreditnoteamountusd"
									id="dtlcreditnoteamountusd{{$index}}"
									ng-keyup="calculateBCtoTCAmount(row.dtlcreditnoteamountusd,$index,row)"
									name="dtlcreditnoteamountusd{{$index}}"></td>
							</tr>
						</tbody>
					</table>
				</div>
				<div class="col-md-8" style="margin-top: -1%; margin-left: 30%;">
					<div class="form-group">
						<label class="col-md-6 control-label">Total</label>
						<div class="col-md-3">
							<input type="text" class="form-control input-sm text-right"
								id="tcamount" name="tcamount"
								ng-model="invoiceViewHeader.tcamount" readonly>
						</div>
						<div class="col-md-3">
							<input type="text" class="form-control input-sm text-right"
								id="bcamount" name="bcamount"
								ng-model="invoiceViewHeader.bcamount" readonly>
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

