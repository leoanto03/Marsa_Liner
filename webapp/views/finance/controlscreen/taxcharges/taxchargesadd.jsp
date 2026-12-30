<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<!-- <div class="panel-heading panel-heading-form font-bold"> -->
		<div class="panel panel-default panel-default-form ">
			<%@include file="/views/layout/panel-header-form.jsp"%>
			<!-- <ol class="breadcrumb inline-block padding-left-0">
				<li><a>Finance</a></li>
				<li><a x-ui-sref="app.master.controlscreen">Control Screen</a>
				</li>
				<li><a x-ui-sref="app.finance.controlscreen.subgroupaccount">Account
						Head</a></li>
				<li><a
					x-ui-sref="app.finance.controlscreen.subgroupaccountform">Add</a></li>
			</ol> -->
		</div>
		<div class="panel-body">
			<form class="form-horizontal" name="manageTaxForm" novalidate
				method="POST">
				<fieldset>
					<div class="row">
						<div class="col-sm-12 col-md-12 col-lg-12">

							<div class="col-md-6">
								<div class="form-group">
									<label class="col-md-5 control-label"> Tax Code <span
										style="color: red;">*</span></label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm"
											data-message-id="code" ng-model="manageTax.code" name="code"
											friendly-name="Tax Code" validation="alpha||required"
											id="code" data-valid-method="save" maxlength="20">
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-5 control-label"> Tax Name <span
										style="color: red;">*</span></label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm"
											ng-model="manageTax.taxName" name="taxName"
											data-message-id="taxName" validation="required"
											friendly-name="Tax Name" data-valid-method="save"
											maxlength="40">
									</div>
								</div>

								<div class="form-group">
									<label for="inputPassword" class="col-md-5 control-label">Currency
										<span style="color: red;">*</span>
									</label>
									<div class="col-md-6">
										<selectivity list="currencyList" id="currency"
											property="manageTax.currency" ng-model="manageTax.currency"
											name="currency" form-name="manageTaxForm"
											validation="required" friendly-name="Currency"></selectivity>

									</div>
								</div>


								<div class="form-group">
									<label class="col-md-5 control-label"> Tax Method <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-3">

										<select class="form-control input-sm" name="taxMethodId"
											id="manageTaxMethod" ng-model="manageTax.taxMethodId"
											ng-change="onchange1(manageTax.taxMethodId)"
											form-name="manageTaxForm" validation="required"
											friendly-name="Tax Method">
											<option value="">--Select--</option>
											<option value="9">Percentage</option>
											<option value="10">Fixed Amount</option>
										</select>


									</div>
									<div class="col-md-3">
										<input type="text" class="form-control input-sm text-right"
											ng-model="manageTax.taxMethodAmount" name="taxMethodAmount"
											id="taxMethodAmount" validation="numeric|required"
											ng-blur="changeAmountDiscount(manageTax.taxMethodAmount)"
											friendly-name="Tax Amount" placeholder=""
											ng-pattern-restrict="^[0-9.]*$"
											data-ng-keyup="onChangeNumber(manageTax.taxMethodAmount)"
											data-valid-method="save" maxlength="10">
									</div>
									<div class="form-group" id="percentage">
										<label class="control-label"> % </label>
									</div>
								</div>
								<!-- 								<div class="form-group"> -->
								<!-- 									<label class="col-md-5 control-label"> Child Tax </label> -->
								<!-- 									<div class="col-md-6"> -->
								<!-- 										<selectivity list="SubTaxList" property="manageTax.subTaxId" -->
								<!-- 											ng-model="manageTax.subTaxId" name="subTaxId" id="subTaxId"> -->
								<!-- 										</selectivity> -->
								<!-- 									</div> -->
								<!-- 								</div> -->





								<div class="form-group">
									<label class="col-md-5 control-label">From Date<span
										style="color: red;">*</span></label>
									<div class="col-md-6 inputGroupContainer">


										<div class="input-group input-append date">
											<input type="text" class="form-control input-sm"
												id="fromdate" name="fromdate" ng-model="manageTax.fromDate"
												validation="required" friendly-name="From Date" /> <span
												class="input-group-addon add-on"><span
												class="glyphicon glyphicon-calendar"></span></span>
										</div>

									</div>
								</div>




								<div class="form-group">
									<label class="col-md-5 control-label">To Date<span
										style="color: red;">*</span></label>
									<div class="col-md-6 inputGroupContainer">


										<div class="input-group input-append date">
											<input type="text" class="form-control input-sm" id="todate"
												name="todate" ng-model="manageTax.toDate"
												validation="required" friendly-name="From Date" /> <span
												class="input-group-addon add-on"><span
												class="glyphicon glyphicon-calendar"></span></span>
										</div>

									</div>
								</div>







							</div>
							<div class="col-md-6">
								<!-- 								<div class="form-group"> -->
								<!-- 									<label class="col-md-4 control-label"> Tax Type <span -->
								<!-- 										style="color: red;">*</span></label> -->
								<!-- 									<div class="col-md-6"> -->
								<!-- 										<select class="form-control input-sm" name="taxTypeId" -->
								<!-- 											ng-model="manageTax.taxTypeId" -->
								<!-- 											ng-options="type.taxTypeId as type.taxType for type in ValueList1" -->
								<!-- 											validation="required" friendly-name="Tax Type" -->
								<!-- 											ng-change="focusTypes(manageTax.taxTypeId)" id="manageSubTax"> -->
								<!-- 										</select> -->
								<!-- 									</div> -->
								<!-- 								</div> -->
								<div class="form-group" id="salesType">
									<label class="col-md-4 control-label">Account Head<span
										style="color: red;">*</span>
									</label>
									<div class="col-md-6" >
										<selectivity list="taxAccountList"
											property="manageTax.taxAccount" id="salesTypeId"
											ng-model="manageTax.taxAccount" name="saleAcc"
											form-name="manageTaxForm" validation="required"
											friendly-name="Tax Account"></selectivity>
									</div>
									<!-- 									<div class="col-md-6" data-ng-if="haveCode"> -->
									<!-- 										<input type="text" class="form-control input-sm" -->
									<!-- 											ng-model="manageTax.acctName" readonly> -->
									<!-- 									</div> -->
								</div>
								<!-- 								<div class="form-group" id="purchaseType"> -->
								<!-- 									<label class="col-md-4 control-label"> Purchase Tax -->
								<!-- 										Account<span style="color: red;">* </span> -->
								<!-- 									</label> -->
								<!-- 									<div class="col-md-6" data-ng-if="!haveCode"> -->
								<!-- 										<selectivity list="taxAccountList" -->
								<!-- 											property="manageTax.taxAccount" id="purTypeId"></selectivity> -->
								<!-- 									</div> -->
								<!-- 									<div class="col-md-6" data-ng-if="haveCode"> -->
								<!-- 										<input type="text" class="form-control input-sm" -->
								<!-- 											ng-model="manageTax.acctName" readonly> -->
								<!-- 									</div> -->
								<!-- 								</div> -->
								<div class="form-group" id="serviceType">
									<label class="col-md-4 control-label"> Service Tax
										Account<span style="color: red;">*</span>
									</label>
									<div class="col-md-6" data-ng-if="!haveCode">
										<selectivity list="taxAccountList"
											property="manageTax.taxAccount" id="serTypeId"></selectivity>
									</div>
									<div class="col-md-6" data-ng-if="haveCode">
										<input type="text" class="form-control input-sm"
											ng-model="manageTax.acctName" readonly>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label">Is Active</label>
									<div class="col-md-6">
										<div class="checkbox">
											<label> <input class="checkbox style-0"
												type="checkbox" ng-model="manageTax.isactive"><span></span>
											</label>
										</div>
									</div>
								</div>
								<!-- 								<div class="form-group"> -->
								<!-- 									<label class="col-md-4 control-label"> Child Tax Method -->
								<!-- 									</label> -->
								<!-- 									<div class="col-md-3"> -->
								<!-- 										<label ng-bind="subTaxMethod" -->
								<!-- 											class="form-control input-sm text-left"> </label> -->
								<!-- 									</div> -->
								<!-- 									<div class="col-md-3"> -->
								<!-- 										<label class="form-control input-sm text-right" -->
								<!-- 											ng-bind="subTaxValue"></label> -->
								<!-- 									</div> -->
								<!-- 									<div class="form-group" ng-if="isSubTaxPercentage"> -->
								<!-- 										<label class="control-label"> % </label> -->
								<!-- 									</div> -->
								<!-- 								</div> -->
							</div>

						</div>

					</div>
				</fieldset>
				<!-- /row -->
				<br>

				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" ng-if="!edit"
						ng-click="save(manageTaxForm,manageTax)">
								<i class="fa fa-save"></i> Save
							</button>
							<button class="btn btn-success"
								ng-click="update(manageTaxForm,manageTax)" ng-if="edit" type="submit">
								<i class="fa fa-save"></i> Update
							</button>

							<button class="btn btn-info" 
								type="reset" ng-click="reset()">
								<i class="fa fa-reply"></i> Reset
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

