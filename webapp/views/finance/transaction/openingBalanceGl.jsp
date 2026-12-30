<div class="breadcrumb-wrapper ng-scope">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">

			<form class="form-horizontal" name="openingBalanceForm">
				<fieldset disabled>

					<div class="row">
						<div class="col-sm-12 col-md-12 col-lg-6">
							<fieldset>

								<div class="form-group">
									<label class="col-md-6 control-label"> Invoice No </label>
									<div class="col-md-5">
										<input type="text" class="form-control input-sm"
											ng-model="openingBalance.invoiceNo" name="Invoice No"
											form-name="openingBalanceForm" friendly-name="Invoice No">
									</div>
								</div>

								<div class="form-group">
									<label class="col-md-6 control-label"> Transaction Date <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-5">
										<ng-bs3-datepicker
											data-ng-model="openingBalance.invoiceDate"
											name="invoiceDate" id="invoiceDate"
											form-name="openingBalanceForm"
											friendly-name="Invoice Date" validation="required" />
									</div>
								</div>

								<div class="form-group">
									<label class="col-md-6 control-label">BC Amount<span
										style="color: red;">*</span>
									</label>
									<div class="col-md-5">
										<input type="text" class="form-control input-sm"
											form-name="openingBalanceForm" validation="required"
											ng-blur="bcToTcAmountCalculation(openingBalance.bcAmount)"
											validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=BC Amount Should be 2 digit|required"
											friendly-name="BC Amount"
											ng-model="openingBalance.bcAmount" name="Branch name" />
									</div>
								</div>

								<div class="form-group">
									<label class="col-md-6 control-label">TC Amount<span
										style="color: red;">*</span>
									</label>
									<div class="col-md-5">
										<input type="text" class="form-control input-sm"
											form-name="openingBalanceForm" validation="required"
											ng-keyup="tcToBcAmountCalculation(openingBalance.tcAmount)"
											validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=TC Amount Should be 2 digit|required"
											friendly-name="TC Amount"
											ng-model="openingBalance.tcAmount" name="TC Amount" />
									</div>
								</div>

								<div class="form-group">
									<label class="col-md-6 control-label"> Currency<span
										style="color: red;">*</span>
									</label>
									<div class="col-md-5">
										<selectivity list="currencyList"
											property="openingBalance.currency" id="Currency"
											ng-model="openingBalance.currency" name="Currency"
											form-name="openingBalanceForm" validation="required"
											friendly-name="Currency"></selectivity>
									</div>
								</div>

								<div class="form-group">
									<label class="col-md-6 control-label">Exchange Rate<span
										style="color: red;">*</span>
									</label>
									<div class="col-md-5">
										<input class="form-control input-sm" maxlength="10"
											form-name="openingBalanceForm" validation="required"
											friendly-name="Exchange Rate"
											ng-model="openingBalance.exchangeRate" name="Exchange Rate"
											ng-keyup="amountCalculationexchange(openingBalance.exchangeRate)" />
									</div>
								</div>

							</fieldset>
						</div>

						<div class="col-sm-12 col-md-12 col-lg-6">
							<fieldset>

								<div class="form-group">
									<label class="col-md-4 control-label"> Customer </label>
									<div class="col-md-5">
										<selectivity list="customerList"
											property="openingBalance.customer" id="customer"
											ng-model="openingBalance.customer" name="customer"
											form-name="openingBalanceForm"
											friendly-name="Customer"></selectivity>
									</div>
								</div>

								<div class="form-group">
									<label class="col-md-4 control-label"> Vendor </label>
									<div class="col-md-5">
										<selectivity list="vendorList"
											property="openingBalance.vendor" id="vendor"
											ng-model="openingBalance.vendor" name="vendor"
											form-name="openingBalanceForm"
											friendly-name="Vendor"></selectivity>
									</div>
								</div>

								<div class="form-group">
									<label class="col-md-4 control-label"> Company<span
										style="color: red;">*</span>
									</label>
									<div class="col-md-5">
										<selectivity list="companyList"
											property="openingBalance.companyId" id="Company"
											ng-model="openingBalance.companyId" name="Company"
											form-name="openingBalanceForm" validation="required"
											friendly-name="Company"></selectivity>
									</div>
								</div>

								<div class="form-group">
									<label class="col-md-4 control-label"> Account Head<span
										style="color: red;">*</span>
									</label>
									<div class="col-md-5">
										<selectivity list="cbpdtlAcctHeadList"
											property="openingBalance.accountHead" id="accountHead"
											ng-model="openingBalance.accountHead" name="accountHead"
											form-name="openingBalanceForm" validation="required"
											friendly-name="Company"></selectivity>
									</div>
								</div>

								<div class="form-group">
									<label class="col-md-4 control-label">Sundry Status<span
										style="color: red;">*</span></label>
									<div class="col-md-5">

										<label style="display: block;"> <input type="radio"
											ng-model="openingBalance.sundryStatus" value="C">
											Credit
										</label> <label style="display: block;"> <input type="radio"
											ng-model="openingBalance.sundryStatus" value="D">
											Debit
										</label><br />

									</div>
								</div>

							</fieldset>
						</div>
					</div>

				</fieldset>
			</form>

		</div>
	</div>
</div>