<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<head>
<META HTTP-EQUIV="Pragma" CONTENT="no-cache">
<META HTTP-EQUIV="Expires" CONTENT="-1">
</head>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
				<%@include file="/views/layout/panel-header-form.jsp"%>
			</div>
		<div class="panel panel-default">
			<form name="userLogForm" method="post" class="form-horizontal"
				novalidate>
				<div class="row pl2pc pr10pc">
					<div class="col-md-3">
						<div class="form-group">
							<label class="col-md-5 control-label" id="validdateFrom"
								placeholder='dd/mm/yyyy'>From Date</label>
							<div class="col-md-7">
								<ng-bs3-datepicker data-ng-model="userLog.dateFrom" />
							</div>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label class="col-md-5 control-label" id="validdateTo"
								placeholder='dd/mm/yyyy'>To Date</label>
							<div class="col-md-7">
								<ng-bs3-datepicker data-ng-model="userLog.dateTo" />
							</div>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label class="col-md-5 control-label">Form Name</label>
							<div class="col-md-7">
								<selectivity list="formCodeList" property="userLog.formCode"
									data-ng-model="userLog.formCode" form-name="userLogForm"
									friendly-name="form_code"> </selectivity>
							</div>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label class="col-md-5 control-label">Employee</label>
							<div class="col-md-7">
								<selectivity list="employeeList" property="userLog.employeeId"
									id="employeeId" data-ng-model="userLog.employeeId"
									name="employeeId" form-name="userLogForm"
									friendly-name="employeeId"> </selectivity>
							</div>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label class="col-md-5 control-label">Domain Name</label>
							<div class="col-md-7">
								<selectivity list="tableNameList" property="userLog.tableName"
									id="tableNameId" ng-model="userLog.tableName" name="tableName"
									form-name="userLogForm" friendly-name="Table Name">
								</selectivity>
							</div>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label class="col-md-5 control-label">Action</label>
							<div class="col-md-7">
								<selectivity list="actionList" property="userLog.actionType"
									data-ng-model="userLog.actionType" form-name="userLogForm"
									friendly-name="Table Name"> </selectivity>
							</div>
						</div>
					</div>
				</div>
				<!-- /row -->
				<div class="form-actions text-center">
					<div class="row ">
						<div class="col-md-offset-5 col-md-2">
							<button class="btn btn-success" type="button"
								ng-click="getUserLogList()">
								<i class="fa fa-search"></i> Search
							</button>
							<button class="btn btn-primary" type="button" id="exportXlReport"
								ng-click="excelReport()">Export Excel</button>
						</div>
					</div>
				</div>

				<div class="panel panel-default panel-default-list"
					st-table="displayedCollection" st-safe-src="rowCollection">
					<div class="panel-heading panel-heading-list  font-bold">
						<%@include file="/views/layout/panel-header.jsp"%>
					</div>
					<div class="panel-body float-left padding-0" style="width: 100%">
						<div class="table-responsive ">
							<table
								class="table table-striped b-t b-light table-hover dataTable no-footer"
								style="border: 0px solid Red">
								<thead class="dataTables-Main-Head">
									<tr>
										<th class="sorting width_10" st-sort="employeeId">Employee</th>
										<th class="sorting width_10" st-sort="formId">Form Name</th>
										<th class="sorting width_10" st-sort="action">Action</th>
										<th class="sorting width_10" st-sort="action">Identifier</th>
										<th class="sorting width_40" st-sort="fieldName">Description</th>
										<th class="sorting width_10" st-sort="createdOn">Date
											Time</th>
										<th class="sorting width_10" st-sort="createdOn">IP</th>
									</tr>
								</thead>
								<tbody class="dataTables-Main-Body">
									<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
										ng-repeat="userLogItem in displayedCollection">
										<td>{{userLogItem.employeeId}} -
											{{userLogItem.employeeName}}</td>
										<td>{{userLogItem.formCode}} - {{userLogItem.formName}}</td>
										<td>{{userLogItem.actionType}}</td>
										<td>{{userLogItem.primaryDataId}}</td>
										<td>{{userLogItem.logDescription}}</td>
										<td>{{userLogItem.logdate}}</td>
										<td>{{userLogItem.ipAddres}}</td>
									</tr>
								</tbody>
							</table>
						</div>
						<footer class="panel-footer panel-footer-list">
							<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
						</footer>
						<!-- /panel-body -->						
					</div>					
				</div>
			</form>
		</div>
		<!-- Panel Body close -->
	</div>
	<!-- wrapper-md -->
<!-- </div> -->

