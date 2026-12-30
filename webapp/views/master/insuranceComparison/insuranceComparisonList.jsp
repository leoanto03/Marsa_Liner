<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list" st-persist="icTable"
		st-table="displayedCollection" st-safe-src="rowCollection">

		<%@include file="/views/layout/panel-header.jsp"%>

		<div class="panel-body float-left padding-0" style="width: 100%;">
			<div class="table-responsive">
				<table class="table table-striped table-bordered table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="sorting" st-sort="comparisonId">Code</th>
							<th class="sorting" st-sort="comparisonName">Name</th>
							<th class="sorting" st-sort="comparisonDate">Date</th>
							<th class="sorting" st-sort="leftBroker">Current Broker</th>
							<th class="sorting" st-sort="rightBroker">Compared With</th>
							<th class="sorting" st-sort="createdBy">Created By</th>
							<th class="text-center">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in displayedCollection">
							<td>
								<a ng-click="view(objItem.comparisonId)">
									<span class="font-blue">{{objItem.comparisonId}}</span>
								</a>
							</td>
							<td>{{objItem.comparisonName}}</td>
							<td>{{objItem.comparisonDate}}</td>
							<td>{{objItem.leftBroker}}</td>
							<td>{{objItem.rightBroker}}</td>
							<td>{{objItem.createdBy}}</td>
							<td class="td-actions text-center">
								<span style="cursor:pointer;" ng-click="editRow(objItem.comparisonId)" tooltip="Edit">
									<i class="fa fa-pencil text-success"></i>
								</span>
								<span style="cursor:pointer; margin-left:10px;" ng-click="deleteRow(objItem.comparisonId)" tooltip="Delete">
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
