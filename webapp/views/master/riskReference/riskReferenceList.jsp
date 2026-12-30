<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list" st-persist="riskReferenceTable"
		st-table="displayedCollection" st-safe-src="rowCollection">

		<%@include file="/views/layout/panel-header.jsp"%>

		<div class="panel-body float-left padding-0" style="width: 100%;">
			<div class="table-responsive ">
				<table class="table table-striped table-bordered table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="sorting width_10" st-sort="riskReferenceCode">Id</th>
							<th class="sorting width_10" st-sort="riskReferenceName">Risk Reference Name</th>
							<th class="sorting width_10" st-sort="createdby">Created By</th>
							<th class="sorting width_10" st-sort="createddate">Created Date</th>
							<th class="sorting width_10" st-sort="liststatus">Status</th>
							<th class="sorting width_10 text-center">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in displayedCollection">
							<td>
								<a ng-click="view(objItem.riskReferenceCode)">
									<span tooltip="{{objItem.riskReferenceCode}}" class="tool-tip-span font-blue">{{objItem.riskReferenceCode}}</span>
								</a>
							</td>
							<td data-toggle="tooltip" title="{{objItem.riskReferenceName}}">{{objItem.riskReferenceName}}</td>
							<td data-toggle="tooltip" title="{{objItem.createdby}}">{{objItem.createdby}}</td>
							<td data-toggle="tooltip" title="{{objItem.createddate}}">{{objItem.createddate}}</td>
							<td data-toggle="tooltip" title="{{objItem.liststatus}}">{{objItem.liststatus}}</td>
							<td class="td-actions text-center">
								<span class="edit-button padding-right-5" style="cursor: pointer;"
									data-ng-click="editRow(objItem.riskReferenceCode)" tooltip="Edit">
									<i class="fa fa-pencil text-success text"></i>
								</span>
								<span class="delete-button" style="cursor: pointer;"
									data-ng-click="deleteRow(objItem.riskReferenceCode)" tooltip="Delete">
									<i class="fa fa-trash-o text-danger-dker tex"></i>
								</span>
							</td>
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
