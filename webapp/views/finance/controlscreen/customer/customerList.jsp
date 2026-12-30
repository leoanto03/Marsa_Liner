<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="customerList">
		<%@include file="/views/layout/panel-header.jsp"%>
		<div class="panel-body float-left padding-0">
			<div class="table-responsive ">
				<table
					class="table table-striped b-t b-light table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="width_1"></th>
							<th class="sorting width_4" st-sort="customerCode">Customer
								Code</th>
							<th class="sorting width_4" st-sort="acctHead">Account Head
								Code</th>
							<th class="sorting width_10" st-sort="customerName">Customer
								Name</th>
							<th class="sorting width_4" st-sort="customerShortName">Customer
								Short Name</th>
							<th class="sorting width_4" st-sort="countryName">Country
								Name</th>
							<th class="sorting width_4" st-sort="paymentCenter">Payment
								Center</th>
							<th class="sorting width_3" st-sort="isVesselGrp">Is Vessel
								Operator</th>
							<th class="sorting width_3" st-sort="approvedby">Legal
								Approval</th>
							<th class="sorting width_3" st-sort="active">Active</th>
							<th class="text-center  width_2">Action</th>
						</tr>
						<tr>
							<th></th>
							<th><input st-search="customerCode"
								placeholder="Customer Code" class="input-sm form-control"
								type="search" /></th>
							<th><input st-search="acctHead" placeholder="acctHead"
								class="input-sm form-control" type="search" /></th>
							<th><input st-search="customerName"
								placeholder="Customer Name" class="input-sm form-control"
								type="search" /></th>
							<th><input st-search="customerShortName"
								placeholder="Customer Short Name" class="input-sm form-control"
								type="search" /></th>
							<th><input st-search="countryName"
								placeholder="Country Name" class="input-sm form-control"
								type="search" /></th>
							<th><input st-search="paymentCenter"
								placeholder="Payment Center" class="input-sm form-control"
								type="search" /></th>
							<th><input st-search="isVesselGrp"
								placeholder="Is Vessel Operator" class="input-sm form-control"
								type="search" /></th>
							<th><input st-search="approvedby"
								placeholder="Legal Approval" class="input-sm form-control"
								type="search" /></th>
							<th><input st-search="active" placeholder="Active"
								class="input-sm form-control" type="search" /></th>
							<th></th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objCustomerItem in displayedCollection">

							<!-- 1 -->
							<td class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox" name="post[]"> <i></i>
							</label></td>

							<!-- 2 Customer Code -->
							<td class="sorting width_4"><a
								ng-click="viewRow(objCustomerItem,$index)"> <span
									tooltip="{{objCustomerItem.customerCode}}"
									ng-class="{
                'font-blue': objCustomerItem.active=='YES',
                'font-red': objCustomerItem.active=='NO'
              }">
										{{objCustomerItem.customerCode}} </span>
							</a></td>

							<!-- 3 -->
							<td class="sorting width_4"
								ng-class="{'text-danger': objCustomerItem.active=='NO'}">
								{{objCustomerItem.acctHead}}</td>

							<!-- 4 -->
							<td class="sorting width_10"
								ng-class="{'text-danger': objCustomerItem.active=='NO'}">
								{{objCustomerItem.customerName}}</td>

							<!-- 5 -->
							<td class="sorting width_4"
								ng-class="{'text-danger': objCustomerItem.active=='NO'}">
								{{objCustomerItem.customerShortName}}</td>

							<!-- 6 -->
							<td class="sorting width_4"
								ng-class="{'text-danger': objCustomerItem.active=='NO'}">
								{{objCustomerItem.countryName}}</td>

							<!-- 7 -->
							<td class="sorting width_4"
								ng-class="{'text-danger': objCustomerItem.active=='NO'}">
								{{objCustomerItem.paymentCenter}}</td>

							<!-- 8 -->
							<td class="sorting width_3"
								ng-class="{'text-danger': objCustomerItem.active=='NO'}">
								{{objCustomerItem.isVesselGrp}}</td>

							<!-- 9 -->
							<td class="sorting width_3"
								ng-class="{'text-danger': objCustomerItem.active=='NO'}">
								{{objCustomerItem.approvedby}}</td>

							<!-- 10 -->
							<td class="sorting width_3"
								ng-class="{'text-danger': objCustomerItem.active=='NO'}">
								{{objCustomerItem.active}}</td>

							<!-- 11 Action -->
							<td class="td-actions text-center"><security:authorize
									access="hasRole('${form_code}_${modify}')">
									<span ng-if="!isAgent || objCustomerItem.createdby == userId" > <i class="fa fa-pencil text-success text"
										data-ng-click="editRow(objCustomerItem,$index)"></i>
									</span>
								</security:authorize> <security:authorize access="hasRole('${form_code}_${delete}')">
									<span> <i class="fa fa-trash-o text-danger-dker text"
										data-ng-click="deleteCustomer(objCustomerItem.customerCode,$index)"></i>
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
		<!-- end widget content -->
	</div>
</div>