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
						<tr>
							<th class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox" name="post[]"> <i></i>
							</label></th>
							<th class="sorting width_12" st-sort="tenderContract"> Code</th>
							<th class="sorting width_12" st-sort="tenderContract">Type of Survey</th>
							<th class="sorting width_15" st-sort="customer">Vendor</th>
							<th class="sorting width_15" st-sort="customer">Currency</th>
							<th class="sorting width_15" st-sort="customer">Vendor Fee</th>
							<th class="sorting width_15" st-sort="startDate">From Date</th>
							<th class="sorting width_15" st-sort="startDate">To Date</th>
						<!-- 	<th class="sorting width_10" st-sort="revalidDate">Agreement Details</th> -->
					
							<th class="width_10">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objPortMasterItem in displayedCollection">
							<td class=""><label class="i-checks m-b-none"> <input
									type="checkbox" name="post[]"> <i></i>
							</label></td>
							<!--        <td>
        <input type="hidden" ng-model="objPortMasterItem.countryName">
        {{objPortMasterItem.portCode}}
       </td> -->
						
							<td>{{objPortMasterItem.code}}</td> 
														<td>{{objPortMasterItem.type}}</td>
							
							<td>{{objPortMasterItem.vendor}}</td>
								<td>{{objPortMasterItem.currency}}</td>
							<td>{{objPortMasterItem.vendorFee}}</td>
							<td>{{objPortMasterItem.fromDate}}</td>
		                    <td>{{objPortMasterItem.toDate}}</td>
							<td class="width_10 td-actions text-center"  ><security:authorize
									access="hasRole('${form_code}_${modify}')">
									<span > <i class="fa  fa-pencil text-success text"
										data-ng-click="EditRow(objPortMasterItem.code,$index)"></i>
									</span>
								</security:authorize> <security:authorize access="hasRole('${form_code}_${delete}')">
									<span > <i class="fa fa-trash-o text-danger-dker text"
										data-ng-click="deleteRow(objPortMasterItem.code,$index)"></i>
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
