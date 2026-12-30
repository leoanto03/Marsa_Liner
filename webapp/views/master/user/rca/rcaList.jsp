<style>
.tab-checkbox {
	width: 18px;
	height: 18px;
	display: flex;
	align-items: center;
	justify-content: center;
	border-radius: 3px;
	border: 1px solid #ccc;
	font-size: 12px;
}

.completed-tab {
	background-color: #4CAF50; /* Green */
	color: white;
	border-color: #4CAF50;
}

.incomplete-tab {
	background-color: #f0f0f0; /* Gray */
	color: transparent;
	border-color: #ccc;
}

.tick-icon {
	font-size: 12px;
}

.action-icon {
	font-weight: bold;
	font-size: 18px;
	padding: 4px;
	cursor: pointer;
}

.edit-icon {
	color: #007bff; /* Blue */
}

.edit-icon:hover {
	color: #0056b3;
}

.view-icon {
	color: #28a745; /* Green */
}

.view-icon:hover {
	color: #1e7e34;
}
</style>
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">

<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>
		<div class="panel-body float-left padding-0">
			<div class="table-responsive ">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
					<thead>
						<tr>
							<th class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox" name="post[]"> <i></i>
							</label></th>
							<!-- <th class="sorting width_10" st-sort="dNo">Id</th> -->
							<th class="sorting width_15" st-sort="ticketNumber">TKT No</th>
							<th class="sorting width_10" st-sort="module">Module</th>
							<th class="sorting width_10" st-sort="raisedBy">Raised By</th>
							<th class="sorting width_10" st-sort="requestDate">Request
								Date</th>
							<th class="sorting width_25" st-sort="subject">Subject</th>
							<th class="sorting width_10" st-sort="wfucAssignPerson">Assigned
								To Support User</th>
							<th class="sorting width_10" st-sort="Tabs">Completed Tabs</th>
							<th class="text-center">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objDistanceItem in displayedCollection">
							<td class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox" name="post[]"> <i></i>
							</label></td>
							<!--  <td><a ng-click="view(objDistanceItem.dNo)">
		             <span tooltip="{{objDistanceItem.fromPort}}" class="tool-tip-span font-blue">{{objDistanceItem.fromPort}}</span>
		         </a>
       </td> -->
							<td><span tooltip="{{objDistanceItem.fromPort}}"
								class="tool-tip-span font-red">{{objDistanceItem.issueId}}</span></td>
							<td>{{objDistanceItem.module}}</td>
							<td>{{objDistanceItem.raisedBy}}</td>
							<td>{{objDistanceItem.requestDate}}</td>
							<td>{{objDistanceItem.subject}}</td>
							<td>{{objDistanceItem.assignedToSupportTeam}}</td>
							<!-- <td>{{objDistanceItem.tabCompleted}}</td> -->
							<td>
								<div style="display: flex; gap: 15px;">
									<span ng-repeat="n in [].constructor(6) track by $index"
										ng-class="{'completed-tab': $index < objDistanceItem.tabCompleted, 'incomplete-tab': $index >= objDistanceItem.tabCompleted}"
										class="tab-checkbox"> <i
										ng-if="$index < objDistanceItem.tabCompleted"
										class="fa fa-check tick-icon"></i>
									</span>
								</div>
							</td>


							<td class="td-actions text-center"><security:authorize
									access="hasRole('${form_code}_${modify}')">
									<span> <i
										class="fa fa-plus-square action-icon edit-icon"
										data-ng-click="editRow(objDistanceItem.issueId, $index)"></i>
									</span>
								</security:authorize> <!-- Show eye only when 6 tabs are completed --> <!-- <span
								ng-if="objDistanceItem.tabCompleted == 6"> <i
									class="fa fa-eye action-icon view-icon"
									data-ng-click="view(objDistanceItem.issueId, $index)"></i>
							</span> --></td>

							<%-- <security:authorize access="hasRole('${form_code}_${delete}')">
									<span> <i class="fa fa-trash-o text-danger-dker text"
										data-ng-click="deleteRow(objDistanceItem.dNo,$index)"></i>
									</span>
								</security:authorize></td> --%>
						</tr>
					</tbody>
				</table>
			</div>
			<footer class="panel-footer panel-footer-list">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
		<!-- end widget content -->
	</div>
</div>