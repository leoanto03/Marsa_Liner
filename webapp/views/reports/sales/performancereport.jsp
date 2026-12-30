<script src="js/vendor/angular-chart/Chart.min1.js"></script>
<style>
.panel-default-list {
	overflow: auto;
}

.app-content-body {
	background: #fff;
}

.font-set {
	font-family: Source Sans Pro, Helvetica Neue, Helvetica, Arial,
		sans-serif;
	font-size: 16px;
}

.filter-align {
	float: left;
	height: 30px;
}

.chart-sima {
	text-align: center;
}

.align-text {
	padding-left: 0px !important;
	line-height: 30px !important;
	white-space: pre-wrap;
	overflow: hidden;
	text-overflow: ellipsis;
}

.align-text-th {
	padding: 0px !important;
	line-height: 35px !important;
}

.ui-select-bootstrap .ui-select-choices-row>a, .pt-lr-0 {
	padding: 0px !important;
	text-indent: 5px;
	overflow: auto;
}

.ui-select-bootstrap  .pull-left {
	overflow: hidden;
	display: inline-block;
	border-right: 1px solid #333;
}

.ui-select-bootstrap  .pt-lr-1 {
	padding-left: 0px !important;
	padding-right: 0px !important;
	line-height: 30px;
}

.wrap {
	width: 100%;
}

.wrap table {
	table-layout: fixed;
	width: 95%;
}

table tr td {
	padding: 5px;
	border: 1px solid #eee;
	width: 100px;
	word-wrap: break-word;
}

.cm_align_text {
	white-space: nowrap !important;
	display: block;
}

.bnk-bl .panel-footer .col-md-6 {
	width: 210px;
	padding: 0;
}

.min-ht {
	height: 280px !important;
	overflow: auto;
}

.w-no {
	white-space: nowrap;
}

.header-bg-color {
	background: #42a5f5 !important;
}

.color-white {
	color: white;
}

.pagination-bottom {
	left: 60px;
	position: relative;
}

.width_60p {
	width: 60px;
}

.multiselect {
	width: 244px !important
}
</style>
<input type="hidden" value="F0140" id="form_code_id">
<div class="panel-body padder-lg">
	<div class="body1" style="background-color: none">
		<div class="row">
			<div class="col-md-12 col-lg-12 col-sm-12">
				<div class="form-group ">
					<h4 class="control-label font-set chart-sima font-bold">Voyages
						Closed</h4>
					<div class="form-group chart-sima">
						<div class="wrapper-md">
							<div class="panel panel-default panel-default-list"
								st-table="displayedCollectionVoyclosed"
								st-safe-src="rowCollectionVoyclosed">
								<div
									class="panel-heading panel-heading-list padding-right-0 padding-left-0">
									<div class="row  m-n">
										<div
											class="col-md-6 padding-right-0 padding-left-0 header-with-breadcrumb font-bold">
										</div>
										<div class="col-md-6 text-right padding-right-0">
											<div class="row">
												<div class="col-md-6 p-r-3">
													<div class="btn btn-sm btn-info">
														<span ng-click="changeFont(3)"
															class="inline-block padding-both-side-2"> <i
															class="fa fa-font"></i>
														</span> <span ng-click="changeFont(1)"
															class="inline-block padding-both-side-2"> <i
															class="fa fa-plus"></i>
														</span> <span ng-click="changeFont(2)"
															class="inline-block padding-both-side-2"> <i
															class="fa fa-minus"></i>
														</span>
													</div>

												</div>
												<div class="col-md-6  p-l-0">
													<input type="text" st-search=""
														class="form-control input-sm p-tb-14 bg-white rounded padder"
														placeholder="Search">
												</div>
											</div>
										</div>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-5 control-label">Selection Based
										On</label>
									<div class="col-md-7">
										<div class="radio radio-inline">
											<label class="i-checks"> <input
												ng-click="getVoyagesClosed()" type="radio"
												class="radiobox style-0" ng_model="voyagesClosedFlag"
												value="A" name="closeVoyage"> <i></i> All Voyages
											</label>
										</div>
										<div class="radio  radio-inline">
											<label class="i-checks"> <input
												ng-click="getVoyagesClosed()" type="radio"
												class="radiobox style-0" ng_model="voyagesClosedFlag"
												value="S" name="closeVoyage"> <i></i> Own Voyages
											</label>
										</div>
										<div class="radio  radio-inline">
											<label class="i-checks"> <input
												ng-click="getVoyagesClosed()" type="radio"
												class="radiobox style-0" ng_model="voyagesClosedFlag"
												value="T" name="closeVoyage"> <i></i> Third Party
											</label>
										</div>
									</div>
								</div>
								<div class="form-group">
									<div class="col-md-6">
										<div class="col-sm-12 col-md-4 col-lg-6">
											<fieldset>
												<div class="form-group">
													<label for="inputPassword" class="control-label col-md-5">From
														Date </label>
													<div class="col-md-7">
														<ng-bs3-datepicker data-ng-model="voyageClosed.fromDate"
															date-format="DD/MM/YYYY" id="voyageClosedFromDate" />
													</div>
												</div>
											</fieldset>
										</div>

										<div class="col-sm-12 col-md-4 col-lg-6">
											<fieldset>
												<div class="form-group">
													<label for="inputPassword" class="control-label col-md-5">To
														Date </label>
													<div class="col-md-7">
														<ng-bs3-datepicker data-ng-model="voyageClosed.toDate"
															date-format="DD/MM/YYYY" id="voyageClosedToDate" />
													</div>
												</div>
											</fieldset>
										</div>
									</div>
								</div>
								<div class="panel-body float-left padding-0">
									<div class="table-responsive ">
										<table
											class="table table-striped table-hover dataTable no-footer">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="width_5 text-center" st-sort="vesselName"
														style="background-color: #E3969B !important;">Vessel
														Name</th>
													<th class="width_10 text-center" st-sort="voyageName"
														style="background-color: #E3969B !important;">Voyage</th>
													<th class="width_10 text-center" st-sort="serviceName"
														style="background-color: #E3969B !important;">Service</th>
													<th class="width_5 text-center" st-sort="startDate"
														style="background-color: #E3969B !important;">Start
														Date</th>
													<th class="width_5 text-center" st-sort="closeDate"
														style="background-color: #E3969B !important;">Close
														Date</th>
													<th class="width_5 text-center" st-sort="portRotation"
														style="background-color: #E3969B !important;">Port
														Rotation</th>
													<th class="width_5 text-center" st-sort="teus"
														style="background-color: #E3969B !important;">Teus</th>
													<th class="width_5 text-center" st-sort="revenue"
														style="background-color: #E3969B !important;">Revenue</th>
													<th class="width_5 text-center" st-sort="cost"
														style="background-color: #E3969B !important;">Cost</th>
													<th class="width_5 text-center" st-sort="pl"
														style="background-color: #E3969B !important;">P/L</th>
												</tr>
											</thead>
											<tbody class="dataTables-Main-Body">
												<tr bgcolor="#eee"
													ng-repeat="objdepartmentItemVoyclosed in displayedCollectionVoyclosed">
													<td class="text-center" bgcolor="#eee">{{objdepartmentItemVoyclosed.vesselName}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItemVoyclosed.voyageName}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItemVoyclosed.serviceName}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItemVoyclosed.startDate}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItemVoyclosed.closeDate}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItemVoyclosed.portRotation}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItemVoyclosed.teus}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItemVoyclosed.revenue|currency:"$
														":0}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItemVoyclosed.cost|currency:"$
														":0}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItemVoyclosed.pl|currency:"$
														":0}}</td>
												</tr>
											</tbody>
										</table>
										<footer class="panel-footer panel-footer-list">
											<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
										</footer>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
		<div class="row">
			<div class="col-md-12 col-lg-12 col-sm-12">
				<div class="form-group ">
					<h4 class="control-label font-set chart-sima font-bold">Voyages
						to be Closed</h4>
					<div class="form-group chart-sima">
						<div class="wrapper-md">
							<div class="panel panel-default panel-default-list"
								st-table="displayedCollectionV2BClosed"
								st-safe-src="rowCollectionV2BClosed">
								<div
									class="panel-heading panel-heading-list padding-right-0 padding-left-0">
									<div class="row  m-n">
										<div
											class="col-md-6 padding-right-0 padding-left-0 header-with-breadcrumb font-bold">
										</div>
										<div class="col-md-6 text-right padding-right-0">
											<div class="row">
												<div class="col-md-6 p-r-3">
													<div class="btn btn-sm btn-info">
														<span ng-click="changeFont(3)"
															class="inline-block padding-both-side-2"> <i
															class="fa fa-font"></i>
														</span> <span ng-click="changeFont(1)"
															class="inline-block padding-both-side-2"> <i
															class="fa fa-plus"></i>
														</span> <span ng-click="changeFont(2)"
															class="inline-block padding-both-side-2"> <i
															class="fa fa-minus"></i>
														</span>
													</div>

												</div>
												<div class="col-md-6  p-l-0">
													<input type="text" st-search=""
														class="form-control input-sm p-tb-14 bg-white rounded padder"
														placeholder="Search">
												</div>
											</div>
										</div>
									</div>
								</div>

								<div class="panel-body float-left padding-0">
									<div class="table-responsive ">
										<table
											class="table table-striped table-hover dataTable no-footer">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="width_5 text-center" st-sort="vesselName"
														style="background-color: #c6c47b !important;">Vessel
														Name</th>
													<th class="width_5 text-center" st-sort="voyageName"
														style="background-color: #c6c47b !important;">Voyage</th>
													<th class="width_5 text-center" st-sort="serviceName"
														style="background-color: #c6c47b !important;">Service</th>
													<th class="width_5 text-center" st-sort="startDate"
														style="background-color: #c6c47b !important;">Start
														Date</th>
													<th class="width_5 text-center"
														st-sort="estimatedCloseDate"
														style="background-color: #c6c47b !important;">End
														Date</th>
													<th class="width_10 text-center" st-sort="portRotation"
														style="background-color: #c6c47b !important;">Port
														Rotation</th>
													<th class="width_5 text-center" st-sort="teus"
														style="background-color: #c6c47b !important;">Teus</th>
													<th class="width_5 text-center" st-sort="revenue"
														style="background-color: #c6c47b !important;">Revenue</th>
													<th class="width_5 text-center" st-sort="cost"
														style="background-color: #c6c47b !important;">Cost</th>
													<th class="width_5 text-center" st-sort="pl"
														style="background-color: #c6c47b !important;">P/L</th>
												</tr>
											</thead>
											<tbody class="dataTables-Main-Body">
												<tr bgcolor="#eee"
													ng-repeat="objdepartmentItem in displayedCollectionV2BClosed">
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.vesselName}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.voyageName}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.serviceName}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.startDate}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.estimatedCloseDate}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.portRotation}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.teus}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.revenue|currency:"$
														":0}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.cost|currency:"$
														":0}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.pl|currency:"$
														":0}}</td>
												</tr>
											</tbody>
										</table>
										<footer class="panel-footer panel-footer-list">
											<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
										</footer>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>

		<div class="row">
			<div class="col-md-12 col-lg-12 col-sm-12">
				<div class="form-group ">
					<h4 class="control-label font-set chart-sima font-bold">Current
						Voyages - Voyages Initiated in Last 10 Days</h4>
					<div class="form-group chart-sima">
						<div class="wrapper-md">
							<div class="panel panel-default panel-default-list"
								st-table="displayedCollectionClsVoyages"
								st-safe-src="rowCollectionClsVoyages">
								<div
									class="panel-heading panel-heading-list padding-right-0 padding-left-0">
									<div class="row  m-n">
										<div
											class="col-md-6 padding-right-0 padding-left-0 header-with-breadcrumb font-bold">
										</div>
										<div class="col-md-6 text-right padding-right-0">
											<div class="row">
												<div class="col-md-6 p-r-3">
													<div class="btn btn-sm btn-info">
														<span ng-click="changeFont(3)"
															class="inline-block padding-both-side-2"> <i
															class="fa fa-font"></i>
														</span> <span ng-click="changeFont(1)"
															class="inline-block padding-both-side-2"> <i
															class="fa fa-plus"></i>
														</span> <span ng-click="changeFont(2)"
															class="inline-block padding-both-side-2"> <i
															class="fa fa-minus"></i>
														</span>
													</div>

												</div>
												<div class="col-md-6  p-l-0">
													<input type="text" st-search=""
														class="form-control input-sm p-tb-14 bg-white rounded padder"
														placeholder="Search">
												</div>
											</div>
										</div>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-5 control-label">Based On</label>
									<div class="col-md-7">
										<div class="radio radio-inline">
											<label class="i-checks"> <input
												ng-click="getCurrentVoyages()" type="radio"
												class="radiobox style-0" ng_model="currentvoyagesFlag"
												value="A" name="currentVoyage"> <i></i> All Voyages
											</label>
										</div>
										<div class="radio  radio-inline">
											<label class="i-checks"> <input
												ng-click="getCurrentVoyages()" type="radio"
												class="radiobox style-0" ng_model="currentvoyagesFlag"
												value="S" name="currentVoyage"> <i></i> Own Voyages
											</label>
										</div>
										<div class="radio  radio-inline">
											<label class="i-checks"> <input
												ng-click="getCurrentVoyages()" type="radio"
												class="radiobox style-0" ng_model="currentvoyagesFlag"
												value="T" name="currentVoyage"> <i></i> Third Party
											</label>
										</div>
									</div>
								</div>
								<div class="panel-body float-left padding-0">
									<div class="table-responsive ">
										<table
											class="table table-striped table-hover dataTable no-footer">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="width_5 text-center" st-sort="vesselName"
														style="background-color: #0f766e !important;">Vessel
														Name</th>
													<th class="width_5 text-center" st-sort="voyageName"
														style="background-color: #0f766e !important;">Voyage</th>
													<th class="width_5 text-center" st-sort="serviceName"
														style="background-color: #0f766e !important;">Service</th>
													<th class="width_5 text-center" st-sort="teus"
														style="background-color: #0f766e !important;">Teus</th>
													<th class="width_5 text-center" st-sort="voyageStartDate"
														style="background-color: #0f766e !important;">Voyage
														Start Date</th>
													<th class="width_5 text-center"
														st-sort="estimatedCloseDate"
														style="background-color: #0f766e !important;">Estimated
														End Date</th>
													<th class="width_5 text-center" st-sort="proforma"
														style="background-color: #0f766e !important;">Proforma</th>
													<th class="width_10 text-center" st-sort="portRotation"
														style="background-color: #0f766e !important;">Port
														Rotation</th>
												</tr>
											</thead>
											<tbody class="dataTables-Main-Body">
												<tr
													ng-repeat="objdepartmentItem in displayedCollectionClsVoyages">
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.vesselName}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.voyageName}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.serviceName}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.teus}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.voyageStartDate}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.estimatedCloseDate}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.proforma}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.portRotation}}</td>
												</tr>
											</tbody>
										</table>
										<footer class="panel-footer panel-footer-list">
											<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
										</footer>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>


		<div class="row">
			<div class="col-md-12 col-lg-12 col-sm-12">
				<div class="form-group ">
					<h4 class="control-label font-set chart-sima font-bold">Expected
						Voyages (From Today)</h4>
					<div class="form-group chart-sima">
						<div class="wrapper-md">
							<div class="panel panel-default panel-default-list"
								st-table="displayedCollectionExpVoyages"
								st-safe-src="rowCollectionExpVoyages">
								<div
									class="panel-heading panel-heading-list padding-right-0 padding-left-0">
									<div class="row  m-n">
										<div
											class="col-md-6 padding-right-0 padding-left-0 header-with-breadcrumb font-bold">
										</div>
										<div class="col-md-6 text-right padding-right-0">
											<div class="row">
												<div class="col-md-6 p-r-3">
													<div class="btn btn-sm btn-info">
														<span ng-click="changeFont(3)"
															class="inline-block padding-both-side-2"> <i
															class="fa fa-font"></i>
														</span> <span ng-click="changeFont(1)"
															class="inline-block padding-both-side-2"> <i
															class="fa fa-plus"></i>
														</span> <span ng-click="changeFont(2)"
															class="inline-block padding-both-side-2"> <i
															class="fa fa-minus"></i>
														</span>
													</div>

												</div>
												<div class="col-md-6  p-l-0">
													<input type="text" st-search=""
														class="form-control input-sm p-tb-14 bg-white rounded padder"
														placeholder="Search">
												</div>
											</div>
										</div>
									</div>
								</div>

								<div class="panel-body float-left padding-0">
									<div class="table-responsive ">
										<table
											class="table table-striped table-hover dataTable no-footer">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="width_5 text-center" st-sort="vesselName"
														style="background-color: #edb571 !important;">Vessel
														Name</th>
													<th class="width_10 text-center" st-sort="voyageName"
														style="background-color: #edb571 !important;">Voyage</th>
													<th class="width_10 text-center" st-sort="serviceName"
														style="background-color: #edb571 !important;">Service</th>
													<th class="width_5 text-center"
														st-sort="scheduledStartDate"
														style="background-color: #edb571 !important;">Estimated
														Start Date</th>
													<th class="width_10 text-center" st-sort="serviceName"
														style="background-color: #edb571 !important;">Port
														Rotation</th>
												</tr>
											</thead>
											<tbody class="dataTables-Main-Body">
												<tr
													ng-repeat="objdepartmentItem in displayedCollectionExpVoyages">
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.vesselName}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.voyageName}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.serviceName}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.scheduledStartDate}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.portRotation}}</td>
												</tr>
											</tbody>
										</table>
										<footer class="panel-footer panel-footer-list">
											<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
										</footer>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
		<div class="form-actions">
			<div class="row">
				<a id="perfExcelExport"
					stype="display:none" href="filePath/PerformanceReport.xls" download="PerformanceReport.xls"></a>
				<div class="col-md-12" id="divLikId">
					<button class="btn btn-primary" type="button" id="exportXl"
						ng-click="excelReport()">Export Excel</button>
				</div>
			</div>
		</div>
	</div>
</div>