<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" name="completedVoyageListForm">
				<div class="row" style="padding-right: 51px";>
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group">
									<label class="control-label col-md-5"> From Date <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-6">
										<div class="input-group input-append date"
											id="completedVoyageList_fromDate">
											<input type="text" class="form-control input-sm"
												placeholder="dd/mm/yyyy"
												ng-model="completedVoyageList.fromDate" name="fromDate"
												id="fromDate"> <span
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
									<label class="control-label col-md-5"> To Date <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-6">
										<div class="input-group input-append date"
											id="completedVoyageList_toDate">
											<input type="text" class="form-control input-sm"
												placeholder="dd/mm/yyyy"
												ng-model="completedVoyageList.toDate" name="toDate"
												id="toDate"> <span class="input-group-addon add-on">
												<span class="glyphicon glyphicon-calendar"></span>
											</span>
										</div>
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group">
									<label class="control-label col-md-5"> Company <span
										style="color: red;">*</span></label>
									<div class="col-md-6">
										<selectivity list="companyList"
											property="completedVoyageList.companyCode"
											ng-model="completedVoyageList.companyCode" id="companyCode"
											name="companyCode" object="tempDropDownObj"
											friendly-name="Company Code"
											form-name="completedVoyageListForm"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>
					</div>
				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12 ">
							<a id="CompletedVoyageListExcelExport" style="display: none"
								href="filePath/CompletedVoyageListExcelExport.xls"
								download="CompletedVoyageListExcelExport.xls"></a>
							<button class="btn btn-success"
								ng-click="viewCompletedVoyageListReport()">
								<i class="fa fa-search"></i>View Report
							</button>
							<security:authorize access="hasRole('${form_code}_${export}')">
								<button class="btn btn-primary" type="button"
									ng-click="exportCompletedVoyageListExcel()">
									<i class="fa fa-export"></i>&nbsp;Export Excel
								</button>
							</security:authorize>
							<button class="btn btn-info" type="reset" class="btn btn-success"
								ng-click="formreset()">
								<i class="fa fa-undo"> </i>Reset
							</button>
						</div>
					</div>
				</div>
				<div ng-if="completedVoyageListDetails"><label>OWN VOYAGE LIST</label></div>
				<div class="panel panel-default panel-default-list"
					ng-if="completedVoyageListDetails" st-table="displayedCollection"
					st-safe-src="searchList">
					<div class="panel-body padding-0">
						<div class="table-responsive ">
							<table
								class="table table-striped table-hover dataTable no-footer">
								<thead class="dataTables-Main-Head">
									<tr>
										<th class="sorting width_12" st-sort="vesselName">VESSEL NAME</th>
										<th class="sorting width_12" st-sort="voyageCode">VOYAGE CODE</th>
										<th class="sorting width_12" st-sort="vesselOptr">VESSEL OPERATOR</th>
										<th class="sorting width_12" st-sort="sectorCode">SECTOR CODE</th>
										<th class="sorting width_12" st-sort="activityName">ACTIVITY NAME</th>
										<th class="sorting width_12" st-sort="completionDate">COMPLETION DATE</th>
										<th class="sorting width_12" st-sort="voyageStatus">VOYAGE STATUS</th>
										<th class="sorting width_12" st-sort="rvcStatus">RVC STATUS</th>
										<th class="sorting width_12" st-sort="estimateApprovalStatus">ESTIMATE APPROVAL STATUS</th>
									</tr>
								</thead>
								<tbody class="dataTables-Main-Body">
									<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
										ng-repeat="objtds in displayedCollection">
										<td>{{objtds.vesselName}}</td>
										<td>{{objtds.voyageCode}}</td>
										<td>{{objtds.vesselOptr}}</td>
										<td>{{objtds.sectorCode}}</td>
										<td>{{objtds.activityName}}</td>
										<td>{{objtds.completionDate}}</td>
										<td>{{objtds.voyageStatus}}</td>
										<td>{{objtds.rvcStatus}}</td>
										<td>{{objtds.estimateApprovalStatus}}</td>
									</tr>
									<tr x-ng-show="showEmptyLabel">
										<td colspan="6" class="text-right">No Records Found</td>
									</tr>
								</tbody>
							</table>
						</div>
						<footer class="panel-footer">
							<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
						</footer>
					</div>
				</div>
				<br>
				<div ng-if="completedVoyageListDetailsNew"><label>THIRD PARTY VOYAGE LIST</label></div>
				<div class="panel panel-default panel-default-list"
					ng-if="completedVoyageListDetailsNew" st-table="displayedCollection1"
					st-safe-src="searchListNew">
					<div class="panel-body padding-0">
						<div class="table-responsive ">
							<table
								class="table table-striped table-hover dataTable no-footer">
								<thead class="dataTables-Main-Head">
									<tr>
										<th class="sorting width_12" st-sort="vesselName">VESSEL NAME</th>
										<th class="sorting width_12" st-sort="voyageCode">VOYAGE CODE</th>
										<th class="sorting width_12" st-sort="vesselOptr">VESSEL OPERATOR</th>
										<th class="sorting width_12" st-sort="sectorCode">SECTOR CODE</th>
										<th class="sorting width_12" st-sort="activityName">ACTIVITY NAME</th>
										<th class="sorting width_12" st-sort="completionDate">COMPLETION DATE</th>
										<th class="sorting width_12" st-sort="voyageStatus">VOYAGE STATUS</th>
										<th class="sorting width_12" st-sort="rvcStatus">RVC STATUS</th>
										<th class="sorting width_12" st-sort="estimateApprovalStatus">ESTIMATE APPROVAL STATUS</th>
									</tr>
								</thead>
								<tbody class="dataTables-Main-Body">
									<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
										ng-repeat="objtds in displayedCollection1">
										<td>{{objtds.vesselName}}</td>
										<td>{{objtds.voyageCode}}</td>
										<td>{{objtds.vesselOptr}}</td>
										<td>{{objtds.sectorCode}}</td>
										<td>{{objtds.activityName}}</td>
										<td>{{objtds.completionDate}}</td>
										<td>{{objtds.voyageStatus}}</td>
										<td>{{objtds.rvcStatus}}</td>
										<td>{{objtds.estimateApprovalStatus}}</td>
									</tr>
									<tr x-ng-show="showEmptyLabel">
										<td colspan="6" class="text-right">No Records Found</td>
									</tr>
								</tbody>
							</table>
						</div>
						<footer class="panel-footer">
							<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
						</footer>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>