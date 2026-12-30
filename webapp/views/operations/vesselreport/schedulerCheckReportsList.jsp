<style>
.level_class2 {
	background: #6ca5ee;
	color: #fff;
	font-size: 15px;
	font-weight: bold;
}

.level_class1, .level_class1:hover {
	background: #e58b90;
	color: #fff;
	font-size: 15px;
	font-weight: bold;
}

.level_class3 {
	background: #79c07c;
	color: #fff;
	font-size: 15px;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="wrapper-md">
			<div class="panel panel-default panel-default-form">
				<%@include file="/views/layout/panel-header-form.jsp"%>
				<input type="hidden" value="${form_code}" id="form_code_id">
				<div class="panel-body">
					<form class="form-horizontal" name="finalloadingSummaryList">
						<div class="row book-widget-row">
							<br />
							<div class="col-sm-12 col-md-6 ol-lg-6">
								<fieldset>
									<div class="form-group form-group-label-left">
										<div class="row">
											<fieldset>
												<label class="col-md-3 control-label">Port ISO <span style="color: red;">*</span></label>
												<div class="col-md-9 padding-left-20"
													style="width: 75% !important"
													class="selectivity-input example-input selectivity-slot voyage_sel">
													<select id="lpol" multiple="multiple" name="pol"
														ng-model="scheduleCheck.lpolList"
														ng-options="option.id for option in polList"
														data-dropdownmultiselect>
														<option data-ng-repeat="option in polList"
															value="{{getOptionId(option)}}"
															data-ng-bind-template="{{option.lpol}}"></option>
													</select>
												</div>
											</fieldset>
										</div>
									</div>
								</fieldset>
							</div>

							<div class="col-sm-12 col-md-6 ol-lg-6">
								<fieldset>
									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-2 col-md-offset-1">From Date (ETA) <span style="color: red;">*</span></label>
										<div class="col-md-9">
											<div class="input-group input-append date">
											<ng-bs3-datepicker data-ng-model="scheduleCheck.fromDate"
												name="fromDate" friendly-name="From Date"
												id="validfromDate" name="fromDate" validation="required" />
											</div>
										</div>
									</div>
									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-2 col-md-offset-1">To Date (ETA) <span style="color: red;">*</span></label>
										<div class="col-md-9">
											<div class="input-group input-append date">
											<ng-bs3-datepicker data-ng-model="scheduleCheck.toDate"
												name="toDate" friendly-name="To Date"
												id="validtoDate" name="toDate" validation="required" />
											</div>
										</div>
									</div>
								</fieldset>
							</div>

						</div>

						<div class="form-actions">
							<div class="row">
								<div class="col-md-12 ">
									<button class="btn btn-primary" type="button"
										data-ng-click="exportExcel1()">
										<span class="fa fa-file-excel-o"> Export Excel</span> 
										<a id="scheduleCheckReport" stype="display:none" href="filePath/ScheduleCheckReport.xls" download="ScheduleCheckReport.xls"></a>
									</button>
									<button class="btn btn-info" type="reset"
										class="btn btn-success" ng-click="formreset()">
										<i class="fa fa-undo"> </i>Reset
									</button>
								</div>
							</div>
						</div>
					</form>

				</div>
				<!-- /panel-body -->
			</div>
			<!-- /panel-default -->
		</div>
	</div>
</div>