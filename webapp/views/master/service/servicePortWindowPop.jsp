<style type="text/css">
.textareath {
	resize: vertical;
	max-height: 124px;
}

.ngdialog-content {
	width: 80% !important;
	bottom: 60px !important;
	margin: 2 auto !important;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<p>Window Data</p>
		<%-- 		<%@include file="/views/layout/panel-header-form.jsp"%> --%>
	</div>
	<div class="panel-body">
		<form class="form-horizontal" method="POST" name="servicePopForm"
			novalidate>
			<div class="row">
				<div class="col-sm-3 col-md-3 col-lg-3">
					<div class="form-group">
						<label class="col-md-4 control-label">From Day <span
							style="color: red;"></span>
						</label>
						<div class="col-md-7">
							<selectivity list="dayList" property="serviceMasterPop.windowDay"
								id="windowDay" ng-model="serviceMasterPop.windowDay"
								name="windowDay" form-name="serviceMasterForm"
								validation="required" friendly-name="Day"></selectivity>
						</div>
					</div>
				</div>
				<div class="col-sm-3 col-md-3 col-lg-3">
					<div class="form-group">
						<label class="col-md-3 control-label"> From Time<span
							style="color: red;"></span>
						</label>
						<div class="col-md-9">
						<ng-bs3-datepicker data-ng-model="serviceMasterPop.fromDate" date-format="HH:mm" form-name="servicePopForm"
         name="fromDate"  tabindex="3" id="popFromDate"/>
<!-- 							<div class='input-group date datetimepick'> -->
<!-- 								<ng-bs3-datepicker -->
<!-- 										data-ng-model="serviceMasterPop.fromDate" -->
<!-- 										id="fromDateTime" name="fromDateTime" -->
<!-- 										form-name="servicePopForm"  -->
<!-- 										friendly-name="From Date" /> -->
<!-- 								<bootstrapdatetimepicker -->
<!-- 											data-ng-model="serviceMasterPop.fromDate" -->
<!-- 											property="serviceMasterPop.fromDate" id="fromDateTime" -->
<!-- 											name="fromDateTime" form-name="servicePopForm"></bootstrapdatetimepicker> -->
<!-- 								<input type="text" class="form-control" -->
<!-- 									data-ng-model="serviceMasterPop.fromDate" -->
<!-- 									placeholder="dd/mm/yyyy" name="completionDate" -->
<!-- 									id="completionDate" value="{{serviceMasterPop.fromDate}}" /> <span -->
<!-- 									class="input-group-addon"> <span -->
<!-- 									class="glyphicon glyphicon-calendar"> </span> -->
<!-- 								</span> -->
<!-- 							</div> -->
						</div>
					</div>
				</div>
				<div class="col-sm-3 col-md-3 col-lg-3">
					<div class="form-group">
						<label class="col-md-4 control-label">To Day <span
							style="color: red;"></span>
						</label>
						<div class="col-md-7">
						<selectivity list="dayList" property="serviceMasterPop.windowToDay"
								id="windowToDay" ng-model="serviceMasterPop.windowToDay"
								name="windowToDay" form-name="serviceMasterForm"
								validation="required" friendly-name="To Day"></selectivity>
						</div>
					</div>
				</div>
				<div class="col-sm-3 col-md-3 col-lg-3">

					<div class="form-group">
						<label class="col-md-3 control-label"> To Time<span
							style="color: red;"></span>
						</label>
						<div class="col-md-9">
						<ng-bs3-datepicker data-ng-model="serviceMasterPop.toDate" date-format="HH:mm" form-name="servicePopForm"
         name="toDate"  tabindex="3" id="toDate"/>
<!-- 							<div class='input-group date datetimepick'> -->
<!-- 							<bootstrapdatetimepicker -->
<!-- 											data-ng-model="serviceMasterPop.fromDate" -->
<!-- 											property="serviceMasterPop.toDate" id="toDateTime" -->
<!-- 											name="toDateTime" form-name="servicePopForm"></bootstrapdatetimepicker> -->
<!-- 								<input type="text" class="form-control" -->
<!-- 									data-ng-model="serviceMasterPop.toDate" -->
<!-- 									placeholder="dd/mm/yyyy" name="toData" id="completionDate" -->
<!-- 									value="{{serviceMasterPop.toDate}}" /> <span -->
<!-- 									class="input-group-addon"> <span -->
<!-- 									class="glyphicon glyphicon-calendar"> </span> -->
<!-- 								</span> -->
<!-- 							</div> -->
						</div>
					</div>
				</div>

			</div>


			<div class="form-actions">
				<div class="row">
					<div class="col-md-12">

						<button class="btn btn-success" ng-click=savePop(servicePopForm)
							type="button">
							<i class="fa fa-trash"></i> Save
						</button>

						<button class="btn btn-danger" type="reset"
							class="btn btn-success" ng-click="cancel()">
							<i class="fa fa-close"></i> Close
						</button>
					</div>
				</div>
			</div>
		</form>

	</div>
</div>

