<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>
		<div class="panel-body float-left padding-0">
			<div class="table-responsive ">

				<div class="row">
					<div class="col-md-11 text-right">
						<security:authorize access="hasRole('${form_code}_${export}')">
							<button class="btn btn-primary" type="button" ng-click="excel()"
								tooltip="Import">Export Excel</button>
						</security:authorize>
						<a id="tbPdfExport" style="display: none"
							href="filePath/MloStartPort.xls" download="MloStartPort.xls"></a>
					</div>
				</div>
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox" name="post[]"> <i></i>
							</label></th>
							<th class="sorting width_12" st-sort="dfId">DF Id</th>
							<th class="sorting width_12" st-sort="customerName">MLO</th>
							<th class="sorting width_12" st-sort="sector">Sector</th>
							<th class="sorting width_15" st-sort="port">Start Port</th>
							<th class="width_10">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objDfMloItem in displayedCollection">
							<td class=""><label class="i-checks m-b-none"> <input
									type="checkbox" name="post[]"> <i></i>
							</label></td>
							<td>{{objDfMloItem.dfId}}</td>
							<td>{{objDfMloItem.customerName}}</td>
							<td>{{objDfMloItem.sector}}</td>
							<td>{{objDfMloItem.port}}</td>

							<td class="width_10 td-actions text-center"><security:authorize
									access="hasRole('${form_code}_${modify}')">
									<span> <i class="fa  fa-pencil text-success text"
										data-ng-click="EditRow(objDfMloItem.dfId,$index)"></i>
									</span>
								</security:authorize> <security:authorize access="hasRole('${form_code}_${delete}')">
									<span> <i class="fa fa-trash-o text-danger-dker text"
										data-ng-click="deleteRow(objDfMloItem.dfId,$index)"></i>
									</span>
								</security:authorize></td>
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