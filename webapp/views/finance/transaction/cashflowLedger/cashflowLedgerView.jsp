<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel panel-default panel-default-form ">
			<%@include file="/views/layout/panel-header-form.jsp"%>
		</div>
		<div class="panel-body">
			<form class="form-horizontal" name="cashflowLedgerForm" novalidate
				method="POST">
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group">
									<label class="col-md-4 control-label">Company</label>
									<div class="col-md-5">
										<selectivity list="companyList" id="companyCode"
											name="companyCode" property="cashflowLedgermodel.companyCode"
											ng-model="cashflowLedgermodel.companyCode"
											friendly-name="Company" form-name="cashflowLedgerForm"
											disabled="true"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group">
									<label class="col-md-4 control-label">Ledger Date</label>

									<div class="col-md-5">
										<ng-bs3-datepicker data-ng-model="cashflowLedgermodel.date"
											id="date" name="date" form-name="toForm" friendly-name="date"
											disabled validation="required" />
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group">
									<label class="col-md-4 control-label">Supplier</label>
									<div class="col-md-5">

										<selectivity list="localtionList" id="vendorCode"
											name="vendorCode" property="cashflowLedgermodel.vendorCode"
											ng-model="cashflowLedgermodel.vendorCode"
											validation="required" friendly-name="Supplier"
											disabled="true" form-name="cashflowLedgerForm"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>
					</div>
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group">
									<label class="col-md-4 control-label">Expense Type</label>
									<div class="col-md-5">

										<selectivity list="expenseList" id="expenseCode"
											name="expenseCode" property="cashflowLedgermodel.expenseCode"
											ng-model="cashflowLedgermodel.expenseCode"
											validation="required" friendly-name="Expense Type"
											disabled="true" form-name="cashflowLedgerForm"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group">
									<label class="col-md-4 control-label">Payment No<span
										style="color: red;">*</span></label>
									<div class="col-md-5">
										<selectivity list="paymentList"
											property="cashflowLedgermodel.voucherNo" id="voucherNo"
											name="voucherNo" ng-model="cashflowLedgermodel.voucherNo"
											validation="required" friendly-name="VoucherNo"
											form-name="cashflowLedgerForm" disabled="true"></selectivity>
									</div>
								</div>

							</fieldset>
						</div>
						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group">
									<label class="col-md-4 control-label">Mode Of Payment</label>

									<div class="col-md-5">
										<selectivity list="paymodeList" id="paymode" name="paymode"
											property="cashflowLedgermodel.paymode"
											ng-model="cashflowLedgermodel.paymode" validation="required"
											friendly-name="Mode Of Payment" disabled="true"
											form-name="cashflowLedgerForm"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>
					</div>
					<div class="col-sm-12 col-md-12 col-lg-12">



						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group">
									<label class="col-md-4 control-label">Amount USD</label>
									<div class="col-md-5">

										<input type="text" class="form-control input-sm"
											id="amountUsd" name="amountUsd"
											ng-model="cashflowLedgermodel.amountUsd | number:2"
											validation="required" disabled friendly-name="Amount Usd"
											form-name="cashflowLedgerForm">
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group" ng-if="checkOpen">
									<label class="col-md-4 control-label">Check No</label>
									<div class="col-md-5">

										<input type="text" class="form-control input-sm" id="checkNo"
											name="checkNo" ng-model="cashflowLedgermodel.checkNo"
											friendly-name="Check No" form-name="cashflowLedgerForm"
											disabled>
									</div>
								</div>
							</fieldset>
						</div>

					</div>
					<div class="col-sm-12 col-md-12 col-lg-12"></div>
				</div>
				<!-- /row -->
				<br>

				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-danger" type="reset"
								class="btn btn-success" ng-click="cancel()">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>







