<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style>
.border-color {
	border-width: thin;
	border-bottom-style: solid;
	border-left-style: solid;
	border-right-style: solid;
	border-left-color: rgb(209, 208, 208);
	border-right-color: rgb(209, 208, 208);
	border-bottom-color: rgb(209, 208, 208);
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" ng-submit="search(reportBuilder)">
				<div class="row book-widget-row">
					<div class="col-sm-4 col-md-4 col-lg-4">
						<fieldset>




							<div class="form-group">
								<label class="col-md-5 control-label">Type Of Operation</label>
								<div class="col-md-6">
									<select class="form-control" name="reportType"
										data-ng-model="reportBuilder.vesselType">
										<option value="" selected="selected">Select</option>
										<option value="All" selected="selected">All</option>
										<option value="Owned" selected="selected">Owned</option>
										<!-- <option value="" selected="selected">Charter</option> -->
										<option value="ThirdParty" selected="selected">Third
											Party</option>
									</select>

								</div>
							</div>
									<div class="form-group">
								<label class="col-md-5 control-label"> From Date </label>
								<div class="col-md-6 inputGroupContainer">
									<div class="input-group input-append date" id="validFromDate">
										<input type="text" class="form-control " name="fromDate"
											id="fromDate" ng-model="reportBuilder.fromDate"
											placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
							<!-- <div class="form-group">
								<label class="col-md-5 control-label">Charter</label>
								<div class="col-md-6">
									<selectivity list="charterList"
										property="reportBuilder.charterCode" id="customer_id"></selectivity>
								</div>
							</div> -->
						</fieldset>
					</div>

					<div class="col-sm-4 col-md-4 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label">Active Vessel</label>
								<div class="col-md-6">
									<selectivity list="activevesselList"
										property="reportBuilder.vesselCode" id="vessel_id"></selectivity>
								</div>
							</div>
								<div class="form-group">
								<label class="col-md-5 control-label"> To Date </label>
								<div class="col-md-6 inputGroupContainer">
									<div class="input-group input-append date" id="validToDate">
										<input type="text" class="form-control " name="toDate"
											id="toDate" ng-model="reportBuilder.toDate"
											placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
							
				


						</fieldset>
					</div>
					<div class="col-sm-4 col-md-4 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label">Vessel</label>
								<div class="col-md-6">
									<selectivity list="allvesselList"
										property="reportBuilder.vessel" id="vessel_id"></selectivity>
								</div>
							</div>
						

						</fieldset>
					</div>
					<!-- <div class="col-sm-4 col-md-4 col-lg-4">
						<fieldset>
							


						</fieldset>
					</div> -->
				</div>
			<!-- 	<div class="row book-widget-row">
						<div class="col-sm-12 col-md-12 col-lg-12">
							<fieldset>
								<div ng-if="messageHeaderList.length > 0"
									class=" col-sm-12 col-md-12 col-lg-12 padding-top-20">
									<div class="col-sm-12 col-md-12 col-lg-12">
										<header id="btntoggle" data-role="heading"
											class="btn btn-default col-sm-12 col-md-12 col-lg-12"
											data-ng-click="isCollapsed = !isCollapsed">
											<div class="row">
												<a>Report Header</a>
											</div>
										</header>
										<div data-role="content"
											class="col-sm-12 col-md-12 col-lg-12 form-horizontal border-color"
											data-collapse="isCollapsed">
											<ul class="dragList row list-unstyled">
												<li class="col-md-3 col-sm-3 col-lg-3">
													<div class="row" style="width: 100%">
														<label class="control-label col-md-9">SELECT ALL :</label>
														<div class="col-md-3">
															<label class="i-checks m-b-none checkbox"> <input
																type="checkbox" data-ng-click="selectAll(selectall)"
																data-ng-model="selectall" /><i></i>
															</label>
														</div>
													</div>
												</li>
												<li data-ng-repeat="column in messageHeaderList"
													class="col-sm-3 col-md-3 col-lg-3">
													<div class="row" data-ng-drag="column.isDraggable"
														data-ng-drop="column.isDraggable"
														data-ng-drop-success="onDropComplete($index, $data,$event)"
														data-ng-drag-data="column" style="width: 100%">
														<label class="control-label col-md-9">{{column.title}}
															:</label>
														<div class="col-md-3">
															<label class="i-checks m-b-none checkbox"> <input
																type="checkbox"
																data-ng-click="getSelectedColumn(column)"
																data-ng-model="column.visible"
																data-ng-disabled="column.isDefault" /> <i></i>
															</label>
														</div>
													</div>
												</li>
												<li class="col-md-3 col-sm-3 col-lg-3 last-child"
													data-ng-drop="true"
													data-ng-drop-success="onDropComplete($index, $data,$event)">
													<div class="row">
														<div class="col-md-4">
															<label class="i-checks m-b-none checkbox"> </label>
														</div>
													</div>
												</li>
											</ul>
										</div>

									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12 col-md-6 col-lg-6" style="
    margin-left: 14px;
">
							<fieldset>
								<div ng-if="messageHeaderList.length > 0"
									class="col-sm-12 col-md-12 col-lg-12 padding-top-20">

									<header id="btntoggle" data-role="heading"
										class="btn btn-default col-sm-12 col-md-12 col-lg-12"
										data-ng-click="isCollapsed = !isCollapsed">
										<div class="row">
											<a>Group By</a>
										</div>
									</header>

									<div data-role="content"
										class=" col-sm-12 col-md-12 col-lg-12 form-horizontal border-color"
										data-collapse="isCollapsed">
										<ul class="dragList row list-unstyled">
											<li class="col-md-6 col-sm-6 col-lg-6">
												<div class="row" style="width: 100%">
													<label class="control-label col-md-9">SELECT ALL :</label>
													<div class="col-md-3">
														<label class="i-checks m-b-none checkbox"> <input
															type="checkbox"
															data-ng-click="selectAllGroup(selectallGroup)"
															data-ng-model="selectallGroup" /><i></i>
														</label>
													</div>
												</div>
											</li>
											<li data-ng-repeat="column in messageHeaderList1"
												class="col-sm-12 col-md-6 col-lg-6">
												<div class="row" data-ng-drag="column.isDraggable"
													data-ng-drop="column.isDraggable"
													data-ng-drop-success="onDropComplete1($index, $data,$event)"
													data-ng-drag-data="column" style="width: 100%">
													<label class="control-label col-md-9">{{column.title}}
														:</label>
													<div class="col-md-3">
														<label class="i-checks m-b-none checkbox"> <input
															type="checkbox"
															data-ng-click="getSelectedColumn1(column)"
															data-ng-model="column.visible"
															data-ng-disabled="column.isDefault" /> <i></i>
														</label>
													</div>
												</div>
											</li>
											<li class="col-sm-12 col-md-2  col-lg-2 last-child"
												data-ng-drop="true"
												data-ng-drop-success="onDropComplete1($index, $data,$event)">
												<div class="row">
													<div class="col-md-3">
														<label class="i-checks m-b-none checkbox"> </label>
													</div>
												</div>
											</li>
										</ul>
									</div>

								</div>

							</fieldset>
						</div>
					
				</div> -->
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12 ">
							<a id="excel" stype="display:none"
								href="filePath/CharterHireRateReport.xls"
								download="CharterHireRateReport.xls"></a>
							<security:authorize access="hasRole('${form_code}_${export}')">
								<button class="btn btn-primary" type="button"
									class="btn btn-success" ng-click="exportExcel()">
									<i class="fa fa-export"></i> Export Excel
								</button>
							</security:authorize>
							<security:authorize access="hasRole('${form_code}_${view}')">
								<button class="btn btn-primary" data-ng-click="viewReport('charterHireRate')">
									<i class="fa fa-search"></i>Charter Hire Rates
								</button>
							</security:authorize>
							<security:authorize access="hasRole('${form_code}_${view}')">
								<button class="btn btn-primary" data-ng-click="viewReport('charterHireInvoice')">
									<i class="fa fa-search"></i>Charter Hire Invoice
								</button>
							</security:authorize>
							<a id="tbPdfExport" stype="display:none"
								href="filePath/ReportBuilder.xls" download="ReportBuilder.xls"></a>
						</div>

						<div class="table-responsive col-sm-12 col-md-12 col-lg-12 m-t-sm"
							data-ng-if="messageHeaderList.length > 0 && rowCollection.length>0"
							st-table="displayedCollection" st-safe-src="rowCollection">
							<table
								class="table table-striped b-t b-light table-hover dataTable no-footer">
								<thead class="dataTables-Main-Head">
									<tr>
										<th class="width_12 text-center"
											data-ng-repeat="column1 in messageHeaderList1"
											data-ng-class={hide:(!column1.visible)}>{{column1.title}}</th>
										<th class="width_12 text-center"
											data-ng-repeat="column in messageHeaderList"
											data-ng-class={hide:(!column.visible)}>{{column.title}}</th>
									</tr>

								</thead>
								<tbody>
									<tr data-ng-repeat="reportObj in displayedCollection">
										<td class="width_12 padding-right-5 text-left"
											data-ng-repeat="column1 in messageHeaderList1"
											data-ng-class={hide:(!column1.visible)}><span>{{reportObj[column1.id]}}</span>

										</td>
										<td class="width_12 padding-number-align text-center"
											data-ng-repeat="column in messageHeaderList"
											data-ng-class={hide:(!column.visible)}><span>{{reportObj[column.id]}}</span>

										</td>
									</tr>
								</tbody>
							</table>

							<footer class="panel-footer">
								<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
							</footer>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
