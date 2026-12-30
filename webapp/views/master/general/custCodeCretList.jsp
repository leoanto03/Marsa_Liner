<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"  st-table="displayedCollection" st-safe-src="rowCollection">
	<%@include file="/views/layout/panel-header.jsp"%>
		<div class="panel-body float-left padding-0">
			<div class="table-responsive ">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="width_1"><label class="i-checks m-b-none"><input type="checkbox" name="post[]" ><i></i></label></th>
							<th class="sorting width_10" st-sort="companycode" ng-show="true">Customer Code</th>
							<th class="sorting width_10" st-sort="companyname" ng-show="true">Customer Name</th>
							<th class="sorting width_10" st-sort="type" ng-show="true">Type</th>
							<th class="sorting width_10" st-sort="mlocode" ng-show="true">Mapped Mlo Code</th>
							<th class="sorting width_10" st-sort="location" ng-show="true">Country</th>
							<th class="sorting width_10" st-sort="status" ng-show="true">Legal Status</th>
							<th class="width_15">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="customerDet in displayedCollection" data-ng-click="" >
							<td class="width_1">
							<label class="i-checks m-b-none"><input type="checkbox" name="post[]" ng-model="customerDet.selected" ><i></i></label>
							</td>
							<td>{{customerDet.customerCode}}</td>
							<td>{{customerDet.customerName}}</td>
							<td>{{customerDet.type}}</td>
							<td>{{customerDet.mlocode}}</td>
							<td>{{customerDet.location}}</td>
							<td>{{customerDet.status}}</td>
							<td class=" td-actions text-center" ng-if = "customerDet.status == 'WAITING'">
        <security:authorize access="hasRole('${form_code}_${modify}')">
         <span>
          <i class="fa  fa-pencil text-success text" data-ng-click="editRow(customerDet.customerCode,$index)"></i>
         </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')">
         <span>
          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(customerDet.customerCode,$index)"></i>
         </span>
        </security:authorize>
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