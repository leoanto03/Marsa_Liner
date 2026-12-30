<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>

<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>
		<div class="panel-body padding-0">
			<div class="table-responsive ">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="sorting width_15" st-sort="agencyJobName">Job Name</th>
							<th class="sorting width_15" st-sort="agencyJobCategory">Job Category</th>
							<th class="sorting width_15" st-sort="actualCost">Actual Cost</th>
							<th class="sorting width_15" st-sort="revenue">Revenue</th>
							<th class="sorting width_15" st-sort="revenue">Request By</th>
							<th class="width_5">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							data-ng-repeat="agencyJobMaster in displayedCollection">
							<td><a data-ng-click="viewForm(agencyJobMaster.agencyJobId)">
									<span tooltip="{{agencyJobMaster.agencyJobName}}"
									class="tool-tip-span font-blue">{{agencyJobMaster.agencyJobName}}</span>
							</a></td>
							<td>{{agencyJobMaster.agencyJobCategory}}</td>
							<td>{{agencyJobMaster.actualCost}}</td>
							<td>{{agencyJobMaster.revenue}}</td>
							<td>{{agencyJobMaster.requestBy}}</td>
							<td class="td-actions text-center"><security:authorize
									access="hasRole('${form_code}_${modify}')">
									<span> <i class="fa  fa-pencil text-success text"
										data-ng-click="editRow(agencyJobMaster.agencyJobId,$index)"></i>
									</span>
								</security:authorize> <security:authorize access="hasRole('${form_code}_${delete}')">
									<span> <i class="fa fa-trash-o text-danger-dker text"
										data-ng-click="deleteRow(agencyJobMaster.agencyJobId,$index)"></i>
									</span>
								</security:authorize></td>
						</tr>
					</tbody>
				</table>
			</div>
			<footer class="panel-footer">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>

	</div>
</div>


 
 