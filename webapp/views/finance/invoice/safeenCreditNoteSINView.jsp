<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<script src="js/vendor/signaturepad/jquery.signaturepad.js"></script>
<style>
table.dataTable thead .sorting:after {
	content: "";
}

.input-group-addon {
	display: none !important;
}

.form-control {
	background-color: white !important;
	border: 0px !important;
}

.b-grey {
	border: 0px !important;
}

.form-label-control {
	line-height: 35px;
}
</style>

<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body" id="generatePdf">
			<form name="creditNoteForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12">
						<div class="col-sm-4">
							<div class="form-group">
								<label class="col-md-5 control-label bold">Credit Note
									Date</label>
								<div class="col-md-7">
									<div class="input-group input-append date" id="creditnotedate">
										<input type="text" class="form-control input-sm"
											placeholder="dd/mm/yyyy"
											ng-model="invoiceViewHeader.creditnotedate" name="Date"
											id="creditnotedate" readonly />


									</div>
								</div>
							</div>
							<div class="form-group ">
								<label class="col-md-5 control-label bold">Payer </label>
								<div class="col-md-7">

									<label class="form-label-control"
										ng-bind="invoiceViewHeader.payername"></label>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label bold">Invoice
									Number</label>
								<div class="col-md-7 ">
									<input type="text" class="form-control input-sm"
										ng-model="invoiceViewHeader.creditnoteinvoiceno" name="Date"
										id="creditnoteinvoiceno" readonly>
								</div>
							</div>


						</div>
						<div class="col-sm-4">
							<div class="form-group">
								<label class="col-md-5 control-label bold">Invoice Date</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm" id="invoicedt"
										name="invoicedt" ng-model="invoiceViewHeader.invoicedt"
										required ng-disabled="true" readonly />
								</div>
							</div>
							<div class="form-group ">
								<label class="col-md-5 control-label bold">Currency</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm"
										id="creditnotecurrency" name="creditnotecurrency"
										ng-model="invoiceViewHeader.creditnotecurrency" required
										readonly />
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label bold">Exchange Rate</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm"
										id="creditnoteexchangerate" name="creditnoteexchangerate"
										ng-model="invoiceViewHeader.creditnoteexchangerate" required
										readonly />
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-5 control-label bold">Credit Note No</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm"
										id="creditnoteno" name="creditnoteno"
										ng-model="invoiceViewHeader.creditnoteno" required
										readonly />
								</div>
							</div>

						</div>
						<div class="col-sm-4">
							<div class="form-group">
								<label class="col-md-5 control-label bold">Company</label>
								<div class="col-md-7">

									<input type="text" class="form-control input-sm"
										id="companycode" name="companycode"
										data-ng-model="invoiceViewHeader.companycode" readonly />
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label bold">Narration</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm"
										id="creditnotenarration" name="creditnotenarration"
										data-ng-model="invoiceViewHeader.creditnotenarration" required
										readonly />
								</div>
							</div>
						</div>
					</div>
				</div>
				<!-- /row -->
				<div class="table-responsive clear">
					<table class="table table-striped b-t b-light">
						<thead>
							<tr>
								<!-- <th colspan=1 class="width_13 text-center">Account Head</th>
								<th colspan=1 class="width_10 text-center">Sub Account</th> -->
								<th colspan=1 class="width_15 text-center">Narration</th>
								<th colspan=1 class=" width_10 text-center">TC Amt
									({{invoiceViewHeader.currencyCode}})</th>
								<th colspan=1 class="width_10 text-center">BC Amt
									({{invoiceViewHeader.companyCurrency}})</th>
								<th colspan=1 class="width_1"></th>
							</tr>
						</thead>
						<tbody ng-repeat="row in viewInvoiceHeaderDtl">

							<tr>
								<!-- <td>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												id="accountHeadCode{{trIndex}}"
												name="dtlcreditnoteaccounthead"
												data-ng-model="row.dtlcreditnoteaccounthead" readonly />

										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12">

											<input type="text" class="form-control input-sm"
												id="subAcctName{{$trIndex}}" name="narration"
												ng-model="row.subAcctName" required readonly />

										</div>
									</div>
								</td> -->
								<td class="width_12">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												name="narration" data-ng-model="row.dtlcreditnotenarration"
												required readonly />
										</div>
									</div>
								</td>
								<td align="right">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												name="tcamount" data-ng-model="row.dtlcreditnoteamount"
												ng-pattern="/^[0-9]+(\.[0-9]{1,2})?$/" step="0.01"
												ng-keyup="amountCalculation(row.tcamount,trIndex,row)"
												required readonly />
										</div>
									</div>
								</td>
								<td align="right">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm text-right"
												name="bcamount" data-ng-model="row.dtlcreditnoteamountusd"
												required readonly />
										</div>
									</div>
								</td>
							</tr>
							<tr>
								<td colspan="12">
									<div class="col-sm-12">

										<div class="col-sm-2 padding-top-5">

											<label class="col-md-5 control-label bold"> Voyage </label>
											<div class="col-md-7">

												<label ng-bind="row.voyage"></label>
											</div>
										</div>
										<div class="col-sm-2 padding-top-5">

											<label class="col-md-5 control-label bold"> Vessel </label>
											<div class="col-md-7">


												<label ng-bind="row.vessel"></label>


											</div>
										</div>
										<div class="col-sm-2 padding-top-5">
											<!-- ng-if="row.isService" -->
											<label class="col-md-5 control-label bold"> Service </label>
											<div class="col-md-7">


												<label ng-bind="row.sector"></label>

											</div>
										</div>

										<div class="col-sm-2 padding-top-5" ng-if="row.isPort">
											<label class="col-md-5 control-label bold"> Port </label>
											<div class="col-md-7">
												<input type="text" class="form-control input-sm"
													name="portCode" ng-model="row.portCode"
													id="portCode{{trIndex}}" required readonly />

											</div>
										</div>

										<div class="col-sm-2 padding-top-5" ng-if="row.isPortSequence">
											<label class="col-md-5 control-label bold"> Port.Seq
											</label>
											<div class="col-md-7">
												<input type="text" class="form-control input-sm"
													id="PortSequence{{trIndex}}" ng-model="row.portSequence"
													name="PortSequence" />
											</div>
										</div>

										<div class="col-sm-2 padding-top-5" ng-if="row.isDepartment">
											<label class="col-md-5 control-label bold">
												Department </label>
											<div class="col-md-7">
												<input type="text" class="form-control input-sm"
													name="departmentCode" ng-model="row.departmentCode"
													id="departmentCode{{trIndex}}" required readonly />

											</div>
										</div>


									</div>
								</td>
							</tr>
						</tbody>
					</table>
				</div>
				<div class="row">
					<div class="col-sm-12">
						<div class="form-group pull-right">
							<label class="col-md-3 control-label">Total Tc Amt
								({{invoiceViewHeader.creditnotecurrency}})</label>
							<div class="col-md-3">
								<input type="text" class="form-control input-sm"
									name="totalTCAmount" data-ng-model="invoiceViewHeader.tcamount"
									ng-pattern="/^[0-9]+(\.[0-9]{1,2})?$/" step="0.01" disabled />
							</div>
							<label class="col-md-3 control-label">Total Bc Amt
								({{invoiceViewHeader.creditnotecurrency}})</label>
							<div class="col-md-3">
								<input type="text" class="form-control input-sm"
									name="totalBCAmount" data-ng-model="invoiceViewHeader.bcamount"
									ng-pattern="/^[0-9]+(\.[0-9]{1,2})?$/" step="0.01" disabled />
							</div>
						</div>
					</div>
				</div>




				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="content">
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12">

										<button class="btn btn-success" type="button"
											ng-click="clickInvoiceFunction(invoiceViewHeader.invoiceno,'both')">
											<i class="fa fa-print"></i> Print Both
										</button>

										<button class="btn btn-danger" ng-click="cancel()"
											type="button">Cancel</button>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
				<!-- /row -->
			</form>
		</div>
		<!-- /panel-body -->
	</div>
	<!-- /panel-default-form -->
</div>
<!-- /wrapper-md -->