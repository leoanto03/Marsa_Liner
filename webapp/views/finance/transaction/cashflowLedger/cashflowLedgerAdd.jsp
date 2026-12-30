<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel panel-default panel-default-form ">
			<%@include file="/views/layout/panel-header-form.jsp"%>
		</div>
		<input type="hidden" value="${form_code}" id="form_code_id">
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
											friendly-name="Company" form-name="cashflowLedgerForm"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
							
							<div class="form-group">
									<label class="col-md-4 control-label">Expense Type</label>
									<div class="col-md-5">
										<autocomplete ng-model="cashflowLedgermodel.expenseCode"
											attr-inputclass="form-control" name="expenseCode"
											attr-placeholder="Expense Type" click-activation="true"
											data="expenseList" friendly-name="Expense Type"
											validation="required"></autocomplete>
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
											friendly-name="Mode Of Payment"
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
									<label class="col-md-4 control-label">Payment<span
										style="color: red;">*</span></label>
									<div class="col-md-5">
										<selectivity list="paymentList"
											property="cashflowLedgermodel.voucherNo"
											id="voucherNo" name="voucherNo"
											ng-model="cashflowLedgermodel.voucherNo"
											validation="required" friendly-name="Payment"
											form-name="cashflowLedgerForm"></selectivity>
									</div>
								</div>

							</fieldset>
								
						</div>
						<div class="col-sm-4 col-md-4 col-lg-4">
						
                        <fieldset>
								<div class="form-group">
								
								
									<label class="col-md-4 control-label">Supplier<span
										style="color: red;">*</span></label>
									<div class="col-md-5">

										<selectivity list="localtionList" id="vendorId"
											name="vendorCode" property="cashflowLedgermodel.vendorCode"
											ng-model="cashflowLedgermodel.vendorCode"
											validation="required" friendly-name="Supplier"
											form-name="cashflowLedgerForm"></selectivity>
									</div>
									</div>
								
							</fieldset>
						</div>
						<div class="col-sm-4 col-md-4 col-lg-4">
						
							
							<div class="form-group">
								<label class="col-md-4 control-label">Ledger Date</label>

									<div class="col-md-5">
										<ng-bs3-datepicker data-ng-model="cashflowLedgermodel.date"
											id="date" name="date" form-name="toForm" friendly-name="date"
											validation="required" />
									</div>
								</div>
								
								</div>
						
						</div>
					</div>
<!-- 					<div class="col-sm-12 col-md-12 col-lg-12"> -->
						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
							
							<div class="form-group">
									<label class="col-md-4 control-label">Amount USD</label>
									<div class="col-md-5">

										<input type="text" class="form-control input-sm"
											id="amountUsd" name="amountUsd"
											ng-model="cashflowLedgermodel.amountUsd"											
											ng-pattern-restrict="^[0-9.]*$"
											validation="pattern=/^[0-9-]+(\.[0-9-]{1,3})?$/:alt=TC Amount Should be 2 digit|required"
											step="0.01" validation="required" friendly-name="Amount Usd"
											form-name="cashflowLedgerForm">
									</div>
								</div>
									
							</fieldset>
						</div>
<!-- 						<div class="col-sm-4 col-md-4 col-lg-4"> -->
<!-- 							<fieldset> -->
<!-- 								<div class="form-group"> -->
<!-- 									<label class="col-md-4 control-label">Amount TC</label> -->

<!-- 									<div class="col-md-5"> -->
<!-- 										<input type="text" class="form-control input-sm" -->
<!-- 											id="amountKsh" name="amountKsh" -->
<!-- 											ng-model="cashflowLedgermodel.amountKsh" -->
<!-- 											validation="required" -->
<!-- 											ng-keyup="tcToBcHdrAmtCalculation(cashflowLedgermodel.amountKsh)" -->
<!-- 											ng-pattern-restrict="^[0-9.]*$" -->
<!-- 											validation="pattern=/^[0-9-]+(\.[0-9-]{1,3})?$/:alt=TC Amount Should be 2 digit|required" -->
<!-- 											step="0.01" friendly-name="Amount Ksh" -->
<!-- 											form-name="cashflowLedgerForm"> -->
<!-- 									</div> -->
<!-- 								</div> -->

<!-- 							</fieldset> -->
<!-- 						</div> -->
<!-- 						<div class="col-sm-4 col-md-4 col-lg-4"> -->
<!-- 							<fieldset> -->
<!-- 								<div class="form-group"> -->
<!-- 									<label class="col-md-4 control-label">Exchange Rate</label> -->
									
									
<!-- 									<div class="col-md-5"> -->

<!-- 										<input type="text" class="form-control input-sm" -->
<!-- 											id="exchangeRate" name="exchangeRate" -->
<!-- 											ng-model="cashflowLedgermodel.exchangeRate" -->
<!-- 											ng-pattern-restrict="^[0-9.]*$" -->
<!-- 											ng-keyup="exchageratehdr(cashflowLedgermodel.exchangeRate)" -->
<!-- 											validation="required" friendly-name="Exchange Rate" -->
<!-- 											form-name="cashflowLedgerForm"> -->
<!-- 									</div> -->
<!-- 								</div> -->
<!-- 							</fieldset> -->
<!-- 						</div> -->



<!-- 					<div class="col-sm-12 col-md-12 col-lg-12"> -->
						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group" ng-if="checkOpen">
									<label class="col-md-4 control-label">Cheque No</label>
									<div class="col-md-5">

										<input type="text" class="form-control input-sm" id="checkNo"
											name="checkNo" ng-model="cashflowLedgermodel.checkNo"
											friendly-name="Check No" form-name="cashflowLedgerForm">
									</div>
								</div>
							</fieldset>
						</div>
					</div>
<!-- 				</div> -->
									</div>
				<!-- /row -->
				<br>

				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" ng-if="edit"
								ng-click="validate(cashflowLedgerForm)">
								<i class="fa fa-save"></i> Save
							</button>
							<button class="btn btn-success"
								ng-click="validate(cashflowLedgerForm)" ng-if="!edit"
								type="submit">
								<i class="fa fa-save"></i> Update
							</button>

							<button class="btn btn-info" type="reset" ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>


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















<%-- 
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">

		<div class="panel panel-default panel-default-form ">
			<%@include file="/views/templates/panel-header-form.jsp"%>
		</div>
		<div class="panel-body">
			<form class="form-horizontal" name="cashflowLedgerForm" novalidate
				method="POST">
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group">
									<label class="col-md-4 control-label">Ledger Date</label>

									<div class="col-md-5">
										<ng-bs3-datepicker data-ng-model="cashflowLedgermodel.date"
											id="date" name="date" form-name="toForm" friendly-name="date"
											validation="required" />
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group">
									<label class="col-md-4 control-label">Supplier<span
										style="color: red;">*</span></label>
									<div class="col-md-5">

										<selectivity list="localtionList" id="vendorCode"
											name="vendorCode" property="cashflowLedgermodel.vendorCode"
											ng-model="cashflowLedgermodel.vendorCode"
											validation="required" friendly-name="Supplier"
											form-name="cashflowLedgerForm"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group">
									<label class="col-md-4 control-label">Expense Type<span
										style="color: red;">*</span></label>
									<div class="col-md-5">

										<selectivity list="expenseList" id="expenseCode"
											name="expenseCode" property="cashflowLedgermodel.expenseCode"
											ng-model="cashflowLedgermodel.expenseCode"
											validation="required" friendly-name="Expense Type"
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
									<label class="col-md-4 control-label">Amount Ksh</label>

									<div class="col-md-5">
										<input type="text" class="form-control input-sm"
											id="amountKsh" name="amountKsh"
											ng-model="cashflowLedgermodel.amountKsh"
											validation="required"
											ng-keyup="tcToBcHdrAmtCalculation(cashflowLedgermodel.amountKsh)"
											validation="pattern=/^[0-9-]+(\.[0-9-]{1,3})?$/:alt=TC Amount Should be 3 digit|required"
											step="0.01" friendly-name="Amount Ksh"
											form-name="cashflowLedgerForm">
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group">
									<label class="col-md-4 control-label">Exchange Rate</label>
									<div class="col-md-5">

										<input type="text" class="form-control input-sm"
											id="exchangeRate" name="exchangeRate"
											ng-model="cashflowLedgermodel.exchangeRate"
											ng-keyup="exchageratehdr(cashflowLedgermodel.exchangeRate)"
											validation="required" friendly-name="Exchange Rate"
											form-name="cashflowLedgerForm">
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group">
									<label class="col-md-4 control-label">Amount Usd</label>
									<div class="col-md-5">

										<input type="text" class="form-control input-sm"
											id="amountUsd" name="amountUsd"
											ng-model="cashflowLedgermodel.amountUsd"
											ng-keyup="bcToTcHdrAmtCalculation(cashflowLedgermodel.amountUsd)"
											validation="pattern=/^[0-9-]+(\.[0-9-]{1,3})?$/:alt=TC Amount Should be 3 digit|required"
											step="0.01" validation="required" friendly-name="Amount Usd"
											form-name="cashflowLedgerForm">
									</div>
								</div>
							</fieldset>
						</div>
					</div>
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group">
									<label class="col-md-4 control-label">Mode Of Payment</label>

									<div class="col-md-5">
										<selectivity list="paymodeList" id="paymode" name="paymode"
											property="cashflowLedgermodel.paymode"
											ng-model="cashflowLedgermodel.paymode" validation="required"
											friendly-name="Mode Of Payment"
											form-name="cashflowLedgerForm"></selectivity>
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
											validation="required" friendly-name="Check No"
											form-name="cashflowLedgerForm">
									</div>
								</div>
							</fieldset>
						</div>
					</div>
				</div>
				<!-- /row -->
				<br>

				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" ng-if="edit"
								ng-click="validate(cashflowLedgerForm)">
								<i class="fa fa-save"></i> Save
							</button>
							<button class="btn btn-success"
								ng-click="validate(cashflowLedgerForm)" ng-if="!edit"
								type="submit">
								<i class="fa fa-save"></i> Update
							</button>

							<button class="btn btn-info" type="reset" ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>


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
</div> --%>



