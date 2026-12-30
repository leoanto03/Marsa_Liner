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
			<form  class="form-horizontal" name="manageTaxForm"  novalidate method="POST">
				<fieldset>
					<div class="row">
						<div class="col-sm-12 col-md-12 col-lg-12">

							<div class="col-md-6">
								<div class="form-group">
									<label class="col-md-5 control-label"> Tax Codeewrew <span
										style="color: red;">*</span></label>
									<div class="col-md-6">{{manageTax.code}}
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-5 control-label"> Tax Name <span
										style="color: red;">*</span></label>
									<div class="col-md-6">{{manageTax.taxName}}
									</div>
								</div>

								<div class="form-group">
									<label for="inputPassword" class="col-md-5 control-label">Currency
										<span style="color: red;">*</span>
									</label>
									<div class="col-md-6">{{manageTax.currency}}

									</div>
								</div>


								<div class="form-group">
									<label class="col-md-5 control-label"> Tax Method <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-3">{{manageTax.taxMethod}}
									</div>
									<div class="col-md-3">{{manageTax.taxMethodAmount}}
									</div>
									<div class="form-group" id="percentage">
										<label class="control-label"> % </label>
									</div>
								</div>
<!-- 								<div class="form-group"> -->
<!-- 									<label class="col-md-5 control-label"> Child Tax </label> -->
<!-- 									<div class="col-md-6">{{manageTax.subTaxId}} -->
<!-- 									</div> -->
<!-- 								</div> -->





								<div class="form-group">
									<label class="col-md-5 control-label">From Date<span
										style="color: red;">*</span></label>
									<div class="col-md-6 inputGroupContainer">{{manageTax.fromDate}}



									</div>
								</div>




								<div class="form-group">
									<label class="col-md-5 control-label">To Date<span
										style="color: red;">*</span></label>
									<div class="col-md-6 inputGroupContainer">{{manageTax.toDate}}



									</div>
								</div>







							</div>
							<div class="col-md-6">
<!-- 								<div class="form-group"> -->
<!-- 									<label class="col-md-4 control-label"> Tax Type <span -->
<!-- 										style="color: red;">*</span></label> -->
<!-- 									<div class="col-md-6">{{manageTax.taxTypeId}} -->
<!-- 									</div> -->
<!-- 								</div> -->
								<div class="form-group" id="salesType">
									<label class="col-md-4 control-label">Sales Tax Account<span
										style="color: red;">*</span>
									</label>
									<div class="col-md-6" data-ng-if="!haveCode">{{manageTax.taxAccount}}
									</div>
									<div class="col-md-6" data-ng-if="haveCode">{{manageTax.acctName}}
									</div>
								</div>
								<div class="form-group" id="purchaseType">
									<label class="col-md-4 control-label"> Purchase Tax
										Account<span style="color: red;">* </span>
									</label>
									<div class="col-md-6" data-ng-if="!haveCode">{{manageTax.taxAccount}}
									</div>
									<div class="col-md-6" data-ng-if="haveCode">{{manageTax.acctName}}
									</div>
								</div>
								<div class="form-group" id="serviceType">
									<label class="col-md-4 control-label"> Service Tax
										Account<span style="color: red;">*</span>
									</label>
									<div class="col-md-6" data-ng-if="!haveCode">{{manageTax.taxAccount}}
									</div>
									<div class="col-md-6" data-ng-if="haveCode">{{manageTax.acctName}}
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label">Is Active</label>
									<div class="col-md-6">
										<div class="checkbox">
											<label> <input class="checkbox style-0"
												type="checkbox" ng-model="manageTax.isactive" disabled><span></span>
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
<!-- 							<button class="btn btn-success" ng-if="!accountHeadData.edit" -->
<!-- 								ng-click="submit(accountHeadData,SubGroupAccountForm)"> -->
<!-- 								<i class="fa fa-save"></i> Save -->
<!-- 							</button> -->
<!-- 							<button class="btn btn-success" -->
<!-- 								ng-click="submit(accountHeadData,SubGroupAccountForm)" -->
<!-- 								ng-if="accountHeadData.edit" type="submit"> -->
<!-- 								<i class="fa fa-save"></i> Update -->
<!-- 							</button> -->

<!-- 							<button class="btn btn-info" ng-if="!accountHeadData.edit" -->
<!-- 								type="reset" ng-click="reset()"> -->
<!-- 								<i class="fa fa-reply"></i> Reset -->
<!-- 							</button> -->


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

