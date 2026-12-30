<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list" st-persist="vivTable"
		st-table="displayedCollection" st-safe-src="rowCollection">

		<%@include file="/views/layout/panel-header.jsp"%>

		<div class="panel-body float-left padding-0" style="width: 100%;">
			<div class="table-responsive ">
				<table class="table table-striped table-bordered table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="sorting" st-sort="vivCode">Code</th>
							<th class="sorting" st-sort="vesselName">Vessel</th>
							<th class="sorting" st-sort="tiv">TIV</th>
							<th class="sorting" st-sort="hnmValue">H&amp;M</th>
							<th class="sorting" st-sort="ivValue">IV</th>
							<th class="sorting" st-sort="liststatus">Status</th>
							<th class="text-center">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in displayedCollection">
							<td>
								<a ng-click="view(objItem.vivCode)">
									<span class="font-blue">{{objItem.vivCode}}</span>
								</a>
							</td>
							<td>{{objItem.vesselName}}</td>
							<td class="text-right">{{objItem.tiv | number:0}}</td>
							<td class="text-right">{{objItem.hnmValue | number:0}}</td>
							<td class="text-right">{{objItem.ivValue | number:0}}</td>
							<td>{{objItem.liststatus}}</td>
							<td class="td-actions text-center">
								<span style="cursor: pointer;" data-ng-click="editRow(objItem.vivCode)" tooltip="Edit">
									<i class="fa fa-pencil text-success"></i>
								</span>
								<span style="cursor: pointer; margin-left:10px;" data-ng-click="deleteRow(objItem.vivCode)" tooltip="Delete">
									<i class="fa fa-trash-o text-danger-dker"></i>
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
