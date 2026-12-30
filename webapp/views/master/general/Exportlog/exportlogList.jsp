<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<%-- <%@include file="/views/layout/panel-header.jsp"%> --%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form name="userLogForm" method="post" class="form-horizontal"
				novalidate>
				<div class="row pl2pc pr10pc">
					<div class="col-md-3">
						<div class="form-group">
							<label class="col-md-5 control-label" id="validFromDate"
								placeholder='dd/mm/yyyy'>From Date</label>
							<div class="col-md-7">
								<ng-bs3-datepicker data-ng-model="userLog.dateFrom"/>
							</div>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label class="col-md-5 control-label" id="validToDate"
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
								<selectivity list="formCodeList" property="userLog.formname"
									data-ng-model="userLog.formname" form-name="userLogForm"
									friendly-name="form_code"> </selectivity>
							</div>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label class="col-md-5 control-label">User Name</label>
							<div class="col-md-7">
								<selectivity list="employeeList" property="userLog.empname"
									id="empname" data-ng-model="userLog.empname"
									name="empname" form-name="userLogForm"
									friendly-name="employeeId"> </selectivity>
							</div>
						</div>
					</div>
				</div>
			</form>
		</div>

		<div class="row text-center">
			<div class="row">
				<div class="col-md-12 ">
					<security:authorize access="hasRole('${form_code}_${search}')">
						<button class="btn btn-success" type="submit" tooltip="Search"
							ng-click="search(userLog)" id="search">
							<i class="fa fa-search"></i>
						</button>
					</security:authorize>
					<button class="btn btn-info" type="button" tooltip="Reset"
						ng-click="reset(userLog)">
						<i class="fa fa-undo"></i>
					</button>

					<button class="fa fa-download" style="width:21px" height="10px" ;type="button"
						ng-click="excel(userLog)">
						 <a id="customerExport" href="filePath/ExportLogDetails.xls"
							download="ExportLogDetails.xls"></a>
					</button>
				</div>
			</div>
		</div>
		<div class="wrapper-md">
			<div class="panel panel-default panel-default-form">
				<div class="panel-heading panel-heading-form font-bold">
					<ol class="breadcrumb padding-left-0">
						<li><a>Log List</a></li>
					</ol>
				</div>

				<div class="panel panel-default">

					<div class="panel-body float-left padding-0">
						<div class="table-responsive ">
							<table
								class="table table-striped table-hover dataTable no-footer">
								<thead class="dataTables-Main-Head">
									<tr>
										<th class="width_1"></th>
										<th class="sorting" st-sort=logid>Sl.No</th>
										<th class="sorting" st-sort=formname>Form Name</th>
										<th class="sorting" st-sort="empname">User Name</th>
										<th class="sorting" st-sort="exportname">Export Name</th>
										<th class="sorting" st-sort="exporttype">Export Type</th>
										<th class="sorting" st-sort="exportdate">Export Date</th>

										<!-- <th class="text-center">Action</th> -->
									</tr>
								</thead>
								<tbody class="dataTables-Main-Body">
									<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
										ng-repeat="objBean in displayedCollection">
										<td class=""><label class="i-checks m-b-none"> <input
												type="checkbox" name="post[]"> <i></i>
										</label>
										<td class="sorting ">{{objBean.logid}}</td>
										<td class="sorting ">{{objBean.formname}}</td>
										<td class="sorting ">{{objBean.empname}}</td>
										<td class="sorting ">{{objBean.exportname}}</td>
										<td class="sorting ">{{objBean.exporttype}}</td>
										<td class="sorting ">{{objBean.exportdate}}</td>




									</tr>
								</tbody>
							</table>
						</div>
						<footer class="panel-footer panel-footer-list">
							<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
						</footer>
					</div>

				</div>
			</div>
		</div>
	</div>
</div>

