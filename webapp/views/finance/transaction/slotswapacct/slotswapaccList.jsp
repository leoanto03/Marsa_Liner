<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>

<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>
		<div class="panel panel-default">
			<div class="panel-body">
				<div class="table-responsive">
					<table class="table table-striped table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr>
								<th class="width_1 text-center table-heading"><label
									class="i-checks m-b-none"> <input type="checkbox"
										ng-model="selectedAll"
										ng-change="checkAll(displayedCollection,selectedAll)">
										<i></i>
								</label></th>
								<th class="sorting width_5" st-sort="Name">S/No.</th>
								<th class="sorting width_5" st-sort="No">Main Service</th>
								<th class="sorting width_5" st-sort="No">Main Operator</th>
								<th class="sorting width_5" st-sort="No">Swap Service</th>
								<th class="sorting width_5" st-sort="No">Swap Operator</th>	
								<th class="sorting width_5" st-sort="No">Status</th>							
								<th class="sorting width_5 text-center table-heading"
									st-sort="Action">Action</th>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="objManageLocation in displayedCollection">
								<td class="text-center">
									<div class="checkbox">
										<label class="i-checks m-b-none"> <input
											type="checkbox" ng-model="objManageLocation.select"
											ng-change="checkSelected(objManageLocation.select,objManageLocation.locationId)"><i></i>
										</label>
									</div>
								</td>

								<td ng-bind="objManageLocation.rowId"></td>
								<td ng-bind="objManageLocation.swapaName"></td>
								<td ng-bind="objManageLocation.swapaoperatorName"></td>
								<td ng-bind="objManageLocation.swapbName"></td>
								<td ng-bind="objManageLocation.swapboperatorName"></td>		
								<td ng-if="objManageLocation.statusName==0">Pending</td>
								<td ng-if="objManageLocation.statusName==1">Completed</td>						
								<td class=" td-actions text-center"><security:authorize
										access="hasRole('${form_code}_${modify}')">
										<span> <i class="fa  fa-pencil text-success text" ng-hide="objManageLocation.statusName==1"
											data-ng-click="editRow(objManageLocation)"></i>
										</span>
									</security:authorize> <security:authorize access="hasRole('${form_code}_${delete}')">
										<span> <i class="fa fa-trash-o text-danger-dker text" ng-hide="objManageLocation.statusName==1"
											data-ng-click="deleteRow(objManageLocation.rowId)"></i>
										</span>
									</security:authorize></td>
							</tr>
						</tbody>
					</table>
				</div>
				<!-- /table-responsive -->
				<footer class="panel-footer">
					<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
				</footer>
			</div>
		</div>
	</div>
</div>