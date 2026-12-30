<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<head>
<style>
.main_head {
	background-color: #7E7EB8 !important;
	color: white;
	padding: 10px 15px;
	border-bottom: 1px solid transparent;
	border-radius: 2px 2px 0 0;
}

.data-table {
	margin-bottom: 7px !important;
}
</style>
</head>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb in line-block padding-left-10">
				<li><a>Operations</a></li>
				<li><a>Transhipment</a></li>
				<li><a>DPW T/S</a></li>
			</ol>
		</div>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" name="dpwtransForm">
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group">
									<label for="inputPassword" class="control-label col-md-5">
										Port <span style="color: red;">*</span>
									</label>
									<div class="col-md-7">
										<selectivity list="portList" property="dpwtrans.port"
											id="port_id" ng-model="dpwtrans.port" name="port_id"></selectivity>


									</div>
								</div>
							</fieldset>
						</div>

						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group">
									<label for="inputPassword" class="control-label col-md-5">
										FROM <span style="color: red;">*</span>
									</label>
									<div class="col-md-7">
										<ng-bs3-datepicker data-ng-model="dpwtrans.fromDate"
											id="fromDate" name="fromDate"
											data-ng-change="checkDatesCL(dpwtrans.fromDate)" />


									</div>
								</div>
							</fieldset>
						</div>

						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								<!-- <div class="form-group">
										<label for="inputPassword" class="control-label col-md-5"> Year 
 
										<span style="color: red;">*</span></label>
										<div class="col-md-7">
										<selectivity list="lastyearList" property="dpwtrans.year"
											id="year_id" ng-model="dpwtrans.year" name="year_id"
										 ></selectivity> 
										</div>
								</div> -->


								<div class="form-group">
									<label for="inputPassword" class="control-label col-md-5">
										TO <span style="color: red;">*</span>
									</label>
									<div class="col-md-7">
										<ng-bs3-datepicker data-ng-model="dpwtrans.toDate" id="toDate"
											name="toDate" data-ng-change="checkDatesCL(dpwtrans.toDate)" />
									</div>
								</div>

							</fieldset>
						</div>
					</div>
				</div>

				<div class="form-actions" ng-if="userDetails.userId !== 'E046' && userDetails.userId !== 'E070' && userDetails.userId !== 'M001'">
					<div class="row">
						<div class="col-md-12 ">
							<div id="excel"></div>

							<button class="btn btn-primary" ng-click="showNew()">
								<i class="fa fa-search"></i> Show
							</button>


							<button class="btn btn-danger" type="button" ng-click="reset()"
								class="btn btn-success">
								<i class="fa fa-undo"></i> Reset
							</button>

							<button class="btn btn-success" ng-click="saveNew()"
								id="savebuttonNew" ng-show="checkhandson">
								<i class="fa fa-save"></i> Save
							</button>

							<div class="excel"></div>
						</div>
					</div>
				</div>

				<div class="form-actions" ng-if="userDetails.userId === 'E046' || userDetails.userId === 'E070'|| userDetails.userId === 'M001'">
					<div class="row">
						<div class="col-md-12 ">
							<div id="excel"></div>

							<button class="btn btn-primary" ng-click="show()">
								<i class="fa fa-search"></i> Show
							</button>


							<button class="btn btn-danger" type="button" ng-click="reset()"
								class="btn btn-success">
								<i class="fa fa-undo"></i> Reset
							</button>

							<button class="btn btn-success" ng-click="save()" id="savebutton"
								ng-show="checkhandson">
								<i class="fa fa-save"></i> Save
							</button>

							<div class="excel"></div>
						</div>
					</div>
				</div>


			</form>

		</div>
		<!-- /panel-body -->
		<div class="panel-body" ng-show="checkhandson">

			<div class="row">
				<div class="col-sm-12 col-md-12 col-lg-12">
					<fieldset>
						<h4 style="text-align: center;">
							<!-- <b>{{dpwtrans.port}} PORT- TRANSHIPMENT-{{dpwtrans.year}}(MOVE COUNT)</b> -->
							<b>{{dpwtrans.port}} PORT- TRANSHIPMENT-(MOVE COUNT)</b>
						</h4>

					</fieldset>
				</div>

				<br> <br>

				<div class="row"
					ng-if="userDetails.userId === 'E046' || userDetails.userId === 'E070'|| userDetails.userId === 'M001'"
					style="justify-content: flex-end; display: flex; margin-right: 0px;">

					<div class="col-md-3">
						<label class="control-label">Yearly budget<span
							style="color: red;">*</span></label> <input type="text"
							class="form-control input-sm" name="yearlybudget"
							ng-model="dpwtrans.yearlybudget" id="yearlybudget"
							friendly-name="Yearly Budget" />
					</div>

					<div class="col-md-3">
						<label class="control-label">Monthly budget<span
							style="color: red;">*</span></label> <input type="text"
							class="form-control input-sm" name="monthlybudget"
							ng-model="dpwtrans.monthlybudget" id="monthlybudget"
							friendly-name="Monthly Budget" disabled="true" 1/>
					</div>

				</div>

				<br> <br>

				<div class="row"
					ng-if="userDetails.userId === 'E046' || userDetails.userId === 'E070'|| userDetails.userId === 'M001'"
					style="justify-content: flex-end; display: flex; margin-right: 0px;">
					<div class="col-sm-12 col-md-12 col-lg-12">

						<div id="example1"
							class="hot handsontable htRowHeaders htColumnHeaders"
							style="font-weight: bold;"></div>

					</div>
				</div>


				<div class="row"
					ng-if="userDetails.userId !== 'E046' && userDetails.userId !== 'E070' && userDetails.userId !== 'M001'"
					style="justify-content: flex-end; display: flex; margin-right: 0px;">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div id="example2"
							class="hot1 handsontable htRowHeaders htColumnHeaders"
							style="font-weight: bold;"></div>

					</div>
				</div>



				<h4 style="text-align: left;">
					<label class="col-md-12 control-label"
						style="color: red; font-size: 18px;">*** Loaded the list
						with available data...</label>
				</h4>
			</div>


		</div>
	</div>
	<!-- /panel-default -->
</div>
<!-- /wrapper-md -->

<div class="LoadingIndicator" style="display: none;">
	<div id="loading-bar-spinner">
		<div class="cg-busy-default-sign">
			<div class="cg-busy-default-spinner">
				<div class="bar1"></div>
				<div class="bar2"></div>
				<div class="bar3"></div>
				<div class="bar4"></div>
				<div class="bar5"></div>
				<div class="bar6"></div>
				<div class="bar7"></div>
				<div class="bar8"></div>
				<div class="bar9"></div>
				<div class="bar10"></div>
				<div class="bar11"></div>
				<div class="bar12"></div>
			</div>
			<div class="cg-busy-default-text ng-binding">Loading...</div>
		</div>
	</div>
</div>

