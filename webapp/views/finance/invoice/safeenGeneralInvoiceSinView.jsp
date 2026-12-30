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
									<label class="col-md-6 control-label">Company </label> <label
										class="col-md-6 text-left control-label"
										ng-bind="safeenInvoice.companycode"> </label>

								</div>
							</div>
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-6 control-label">Invoice Date </label> <label
										class="col-md-6 text-left control-label"
										ng-bind="safeenInvoice.invoicedate"> </label>
								</div>
							</div>
							<div class="col-md-4">
								<div class="form-group">


									<label class="col-md-6 control-label">Invoice No</label> <label
										class="col-md-6 text-left control-label"
										ng-bind="safeenInvoice.invoiceno"> </label>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12">
						<fieldset>
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-6 control-label">Vessel</label> <label
										class="col-md-6 text-left control-label"
										ng-bind="safeenInvoice.vesselid"> </label>

								</div>
							</div>
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-6 control-label">Voyage</label> <label
										class="col-md-6 text-left control-label"
										ng-bind="safeenInvoice.voyage"> </label>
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
									<label class="col-md-6 control-label">Customer</label> <label
										class="col-md-6 text-left control-label"
										ng-bind="safeenInvoice.customername"> </label>
								</div>
							</div>
							<div class="col-md-4">
								<div class="form-group">

									<label class="col-md-6 control-label">Payer</label> <label
										class="col-md-6 text-left control-label"
										ng-bind="safeenInvoice.payername"> </label>
								</div>
							</div>
							<div class="col-md-4" id="blcheck">
								<div class="form-group">
									<label class="col-md-6 control-label">BL</label> <label
										class="col-md-6 text-left control-label"
										ng-bind="safeenInvoice.blno"> </label>

								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12">
						<fieldset>
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-6 control-label">Currency</label> <label
										class="col-md-6 text-left control-label"
										ng-bind="safeenInvoice.currency"> </label>
								</div>
							</div>
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-6 control-label">Exchange Rate</label> <label
										class="col-md-6 text-left control-label"
										ng-bind="safeenInvoice.exchangerate"> </label>
								</div>
							</div>
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-6 control-label">Subject</label> <label
										class="col-md-6 text-left control-label"
										ng-bind="safeenInvoice.subject"> </label>

								</div>
							</div>
						</fieldset>
					</div>

					<div class="col-sm-12">
						<fieldset>
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-6 control-label">POL</label> <label
										class="col-md-6 text-left control-label"
										ng-bind="safeenInvoice.pol"> </label>
								</div>
							</div>
							<div class="col-md-4">
								<div class="form-group">

									<label class="col-md-6 control-label">POD</label> <label
										class="col-md-6 text-left control-label"
										ng-bind="safeenInvoice.pod"> </label>
								</div>
							</div>
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-6 control-label">Service</label> <label
										class="col-md-6 text-left control-label"
										ng-bind="safeenInvoice.sector"> </label>
								</div>
							</div>
						</fieldset>
					</div>

					<div class="col-sm-12">
						<fieldset>
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-6 control-label">Safeen Invoice No
									</label> <label class="col-md-6 text-left control-label"
										ng-bind="safeenInvoice.safeeninvoicereferenceno"> </label>
								</div>
							</div>

						</fieldset>
					</div>
				</div>
				<div class="table-responsive">
					<table class="table table-striped b-t b-light">
						<thead>
							<tr>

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

						<tbody ng-repeat="objItem in safeenInvoice.invoiceDraftDetailList">
							<tr>
								<td class="sorting width_10" ng-bind="objItem.voyage"></td>
								<td class="sorting width_10" ng-bind="objItem.vesselid"></td>
								<td class="sorting width_10" ng-bind="objItem.sector"></td>
								<td class="sorting width_10" ng-bind="objItem.description"></td>
								<td class="sorting width_10"
									ng-bind="safeenInvoice.exchangerate"></td>
								<td class="sorting width_10" ng-bind="objItem.tcamount"></td>
								<td class="sorting width_10" ng-bind="objItem.bcamount"></td>
							</tr>
						</tbody>
					</table>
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
							<button class="btn btn-danger" ng-click="cancel()" type="button">
								<i class="fa fa-close"></i> Cancel
							</button>

							<button class="btn btn-success" type="button"
								ng-click="clickInvoiceFunction(safeenInvoice.invoiceno,'both')">
								<i class="fa fa-print"></i> Print Both
							</button>


						</div>
					</div>
				</div>
				<!-- sub table Ends -->
			</form>
		</div>
	</div>
</div>



