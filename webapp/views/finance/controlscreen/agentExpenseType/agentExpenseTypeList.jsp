<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<div class="table-responsive ">
				<table id="dt_basic"
					class="table table-striped table-bordered table-hover dataTable no-footer"
					role="grid" aria-describedby="dt_basic_info">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="sorting width_10" st-sort=agentName>Agent Name</th>
							<th class="sorting width_10" st-sort="expenseTypeName">Expense Type Names</th>
							<th class="sorting width_10" st-sort="createdBy">Created By</th>
							<th class="sorting width_10" st-sort="createdDate">Created
								Date</th>
							<th class="width_10 text-center">Action</th>
						</tr>

					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="agentExp in displayedCollection">
							<td>{{agentExp.agentName}}</td>
							<td>{{agentExp.expenseTypeName}}</td>
							<td>{{agentExp.createdBy}}</td>
							<td>{{agentExp.createdDate}}</td>
							<td class="td-actions text-center"><span> <i
									class="fa fa-pencil text-success text"
									data-ng-click="editEquipment(agentExp.agentExpenseTypeId)"></i>
							</span> <span> <i class="fa fa-trash-o text-danger-dker text"
									data-ng-click="deleteEquipment(agentExp.agentExpenseTypeId)"></i>
							</span></td>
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