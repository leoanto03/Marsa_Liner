<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a x-ui-sref="app.finance">Operation</a></li>
				<li><a>Report</a></li>
				<li><a>RV Report</a></li>
			</ol>
		</div>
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
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel body">
			<form class="form-horizontal" name="flsSlotVarianceListForm"
				role="form" novalidate>
				<div class="row book-widget-row">
					<br />

					<div class="col-sm-12 col-md-5 ol-lg-4">
						<fieldset>

							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label ">Service</label>
								<div class="col-md-6">
									<div id="slot_select"
										class="selectivity-input example-input selectivity-slot slot_sel">
										<select ng-model="report.serviceList" multiple="multiple"
											id="service" name="service"
											ng-options="option.id as option.id for option in sectorList"></select>
									</div>
								</div>
							</div>
							<div class="form-group">
								<label class="control-label col-md-5">From Date </label>
								<div class="col-md-7">
									<ng-bs3-datepicker data-ng-model="report.commenceDate"
										date-format="DD/MM/YYYY" id="startDate" />
								</div>
							</div>

							<div class="form-group">
								<label class="control-label col-md-5">To Date </label>
								<div class="col-md-7">
									<ng-bs3-datepicker data-ng-model="report.completionDate"
										date-format="DD/MM/YYYY" id="closeDate" />
								</div>
							</div>
						</fieldset>
					</div>


					<!-- 					<div class="col-sm-12 col-md-5 ol-lg-4"> -->
					<!-- 						<fieldset> -->
					<!-- 							<div class="form-group form-group-label-left"> -->
					<!-- 								<label class="col-md-4 col-md-offset-1 control-label ">Service</label> -->
					<!-- 								<input type="text" data-ng-model="service" disabled="disabled" -->
					<!-- 									class="col-md-6 control-label text-left " /> -->
					<!-- 							</div> -->
					<!-- 							<div class="form-group form-group-label-left"> -->
					<!-- 								<label class="col-md-4 col-md-offset-1 control-label ">Activity</label> -->
					<!-- 								<input type="text" data-ng-model="activity" disabled="disabled" -->
					<!-- 									class="col-md-6 control-label text-left " /> -->
					<!-- 							</div> -->
					<!-- 						</fieldset> -->
					<!-- 					</div> -->

				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<security:authorize access="hasRole('${form_code}_${view}')">
								<button class="btn btn-success" type="button" tooltip="Export"
									ng-click="rvExport(report)">
									Export<a id="rvExport" stype="display:none"
										href="filePath/RV_Report.xlsx" download="RV_Report.xlsx"></a>
								</button>
							</security:authorize>
							<button class="btn btn-info" type="button" ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>
						</div>
					</div>
				</div>
			</form>

		</div>
	</div>
</div>
<script type="text/ng-template" id="myModalContentl">
<div class="modal-header"></div>
<div class="row">
<div class="col-lg-12">
		<div class="form-group">
<label class="control-label padder-v padder fontSize16">{{errorName}}</label>
		</div>
</div>
</div>
<div class="modal-footer">
	<button class="btn btn-warning" ng-click="closeErrorDialog()">Close</button>
</div>
</div>
</div>
</script>