<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>MIS</a></li>
				<li><a>Management</a></li>
				<li><a>System Updates</a></li>
			</ol>
		</div>
		<div class="panel-body">
			<form name="salesReportForm" class="form-horizontal" novalidate>
				<ul class="nav nav-tabs" role="tablist">
					<li><a style="background-color: #cccc10;"
						ng-click="SetIFrame('billingper')"> BILLING </a></li>
					<li><a style="background-color: #cc7110;"
						ng-click="SetIFrame('tdrperform')"> TDR </a></li>
					<li><a style="background-color: #cccc10;"
						ng-click="SetIFrame('flsperform')"> FLS </a></li>
					<li><a style="background-color: #cc7110;"
						ng-click="SetIFrame('flsapproval')"> FLS APPROVAL AND UNLOCK </a>
					</li>
					<li><a style="background-color: #cccc10;"
						ng-click="SetIFrame('incomesummary')"> INCOME SUMMARY </a></li>
					<li><a style="background-color: #cc7110;"
						ng-click="SetIFrame('expensesummary')"> EXPENSE SUMMARY </a></li>
				</ul>
				<div class="tab-content">

					<div role="tabpanel" class="{{tabclass}}"
						ng-show="tab == 'expensesummary'">
						<div class="page-header">
							<h4 class="text-center">
								<b>EXPENSE SUMMARY PERFORMANCE</b>
							</h4>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-3 col-lg-3">
								<fieldset>

									<div class="form-group ">
										<label class="col-md-5 control-label">YEAR</label>
										<div class="col-md-7">
											<selectivity list="yearList" property="expensesummaryYear"
												id="expensesummaryYear_id"></selectivity>
										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">MONTH</label>
										<div class="col-md-7">
											<selectivity list="monthList" property="expensesummaryMonth"
												id="expensesummaryMonth_id"></selectivity>
										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">ACCOUNT</label>
										<div class="col-md-7">
											<selectivity list="expenseList"
												property="expensesummaryAccount"
												id="expensesummaryAccount_id"></selectivity>
										</div>
									</div>

								</fieldset>
							</div>
							<div class="col-sm-12 col-md-3 col-lg-3">
								<button class="btn btn-success" type="button"
									ng-click="expensefunction()">Show</button>
							</div>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
							<div class="col-sm-12 col-md-10 col-lg-10">
								<div id="expensechartData"></div>
							</div>
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
						</div>
					</div>

					<div role="tabpanel" class="{{tabclass}}"
						ng-show="tab == 'incomesummary'">
						<div class="page-header">
							<h4 class="text-center">
								<b>INCOME SUMMARY PERFORMANCE</b>
							</h4>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-3 col-lg-3">
								<fieldset>

									<div class="form-group ">
										<label class="col-md-5 control-label">YEAR</label>
										<div class="col-md-7">
											<selectivity list="yearList" property="incomesummaryYear"
												id="incomesummaryYear_id"></selectivity>
										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">MONTH</label>
										<div class="col-md-7">
											<selectivity list="monthList" property="incomesummaryMonth"
												id="incomesummaryMonth_id"></selectivity>
										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">ACCOUNT</label>
										<div class="col-md-7">
											<selectivity list="incomeList"
												property="incomesummaryAccount" id="incomesummaryAccount_id"></selectivity>
										</div>
									</div>


								</fieldset>
							</div>
							<div class="col-sm-12 col-md-3 col-lg-3">
								<button class="btn btn-success" type="button"
									ng-click="incomefunction()">Show</button>
							</div>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
							<div class="col-sm-12 col-md-10 col-lg-10">
								<div id="incomechartData"></div>
							</div>
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
						</div>
					</div>

					<div role="tabpanel" class="{{tabclass}}"
						ng-show="tab == 'flsapproval'">
						<div class="page-header">
							<h4 class="text-center">
								<b>FLS APPROVAL AND UNLOCK PERFORMANCE</b>
							</h4>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-3 col-lg-3">
								<fieldset>

									<div class="form-group ">
										<label class="col-md-5 control-label">YEAR</label>
										<div class="col-md-7">
											<selectivity list="yearList" property="flsapproveYear"
												id="flsapproveYear_id"></selectivity>
										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">MONTH</label>
										<div class="col-md-7">
											<selectivity list="monthList" property="flsapproveMonth"
												id="flsapproveMonth_id"></selectivity>
										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">APPROVED</label>
										<div class="col-md-7">
											<selectivity list="userList" property="flsapproveApproved"
												id="flsapproveApproved_id"></selectivity>
										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">UNLOCKED</label>
										<div class="col-md-7">
											<selectivity list="userList" property="flsapproveUnlocked"
												id="flsapproveUnlocked_id"></selectivity>
										</div>
									</div>

								</fieldset>
							</div>
							<div class="col-sm-12 col-md-3 col-lg-3">
								<button class="btn btn-success" type="button"
									ng-click="flsApprovalUnlock()">Show</button>
							</div>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
							<div class="col-sm-12 col-md-10 col-lg-10">
								<div id="flsApprovalUnlockData"></div>
							</div>
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
						</div>
					</div>

					<div role="tabpanel" class="{{tabclass}}"
						ng-show="tab == 'flsperform'">
						<div class="page-header">
							<h4 class="text-center">
								<b>FLS PERFORMANCE PERCENTAGE</b>
							</h4>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-3 col-lg-3">
								<fieldset>
									<div class="form-group ">
										<label class="col-md-5 control-label">COMPANY</label>
										<div class="col-md-7">
											<selectivity list="companyList" property="flscompany"
												id="flscompany_id"></selectivity>
										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">YEAR</label>
										<div class="col-md-7">
											<selectivity list="yearList" property="flsYear"
												id="flsYear_id"></selectivity>
										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">VESSEL</label>
										<div class="col-md-7">
											<selectivity list="vesselList" property="flsvessel"
												id="flsvessel_id"></selectivity>
										</div>
									</div>

								</fieldset>
							</div>
							<div class="col-sm-12 col-md-3 col-lg-3">
								<button class="btn btn-success" type="button"
									ng-click="flsPerformance()">Show</button>
							</div>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
							<div class="col-sm-12 col-md-10 col-lg-10">
								<div id="flsperformanceData"></div>
							</div>
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
						</div>
					</div>

					<div role="tabpanel" class="{{tabclass}}"
						ng-show="tab == 'tdrperform'">
						<div class="page-header">
							<h4 class="text-center">
								<b>TDR PERFORMANCE PERCENTAGE</b>
							</h4>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-3 col-lg-3">
								<fieldset>
									<div class="form-group ">
										<label class="col-md-5 control-label">COMPANY</label>
										<div class="col-md-7">
											<selectivity list="companyList" property="tdrcompany"
												id="tdrcompany_id"></selectivity>
										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">YEAR</label>
										<div class="col-md-7">
											<selectivity list="yearList" property="tdrYear"
												id="tdrYear_id"></selectivity>
										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">VESSEL</label>
										<div class="col-md-7">
											<selectivity list="vesselList" property="tdrvessel"
												id="tdrvessel_id"></selectivity>
										</div>
									</div>

								</fieldset>
							</div>
							<div class="col-sm-12 col-md-3 col-lg-3">
								<button class="btn btn-success" type="button"
									ng-click="tdrPerformance()">Show</button>
							</div>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
							<div class="col-sm-12 col-md-10 col-lg-10">
								<div id="tdrperformanceData"></div>
							</div>
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
						</div>
					</div>

					<div role="tabpanel" class="{{tabclass}}"
						ng-show="tab == 'billingper'">
						<div class="page-header">
							<h4 class="text-center">
								<b>BILLING PERFORMANCE</b>
							</h4>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-3 col-lg-3">
								<fieldset>
									<div class="form-group ">
										<label class="col-md-5 control-label">USER</label>
										<div class="col-md-7">
											<selectivity list="userList" property="billUser"
												id="billUser_id"></selectivity>
										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">YEAR</label>
										<div class="col-md-7">
											<selectivity list="yearList" property="billYear"
												id="billYear_id"></selectivity>
										</div>
									</div>

								</fieldset>
							</div>
							<div class="col-sm-12 col-md-3 col-lg-3">
								<button class="btn btn-success" type="button"
									ng-click="billingPerbut()">Show</button>
							</div>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
							<div class="col-sm-12 col-md-10 col-lg-10">
								<div id="billingPerData"></div>
							</div>
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
