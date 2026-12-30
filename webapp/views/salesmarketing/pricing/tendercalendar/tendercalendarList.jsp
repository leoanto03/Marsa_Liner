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
							<th class="sorting width_12" st-sort="tenderContract">T/C</th>
							<th class="sorting width_20" st-sort="customer">MLO</th>
							<th class="sorting width_15" st-sort="startDate1">Start
								Date</th>
							<th class="sorting width_15" st-sort="endDate1">End Date</th>
							<th class="sorting width_10" st-sort="revalidDate1">Revalid
								Date</th>
							<th class="sorting width_10" st-sort="contactPerson">Contact
								Person</th>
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
							<td><a ng-click="view(objPortMasterItem)"> <span
									tooltip="{{objPortMasterItem.tenderContract}}"
									class="tool-tip-span font-blue">{{objPortMasterItem.tenderContract}}</span>
							</a></td>
							<td>{{objPortMasterItem.customer}}</td>
							<td>{{objPortMasterItem.startDate}}</td>
							<td>{{objPortMasterItem.endDate}}</td>

							<td>{{objPortMasterItem.revalidDate}}</td>
							<td>{{objPortMasterItem.contactPerson}}</td>
							<td class="width_10 td-actions text-center"  ><security:authorize
									access="hasRole('${form_code}_${modify}')">
									<span ng-if="objPortMasterItem.isExpire == 'f' && objPortMasterItem.status == 't'  "> <i class="fa  fa-pencil text-success text"
										data-ng-click="EditRow(objPortMasterItem.tenderCalendarId,$index)"></i>
									</span>
								</security:authorize> <security:authorize access="hasRole('${form_code}_${delete}')">
									<span ng-if="objPortMasterItem.isExpire == 'f' && objPortMasterItem.status == 't'  "> <i class="fa fa-trash-o text-danger-dker text"
										data-ng-click="deleteRow(objPortMasterItem.tenderCalendarId,$index)"></i>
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
