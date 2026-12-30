<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>
		<div class="panel-body padding-0">
			<div class="table-responsive ">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox" name="post[]"> <i></i>
							</label></th>
							<th class="sorting width_10" st-sort="vendorCode">Vendor
								Code</th>
							<th class="sorting width_11" st-sort="accountHeadCode">Account
								Head Code</th>
							<th class="sorting width_15" st-sort="vendorName">Vendor
								Name</th>
							<th class="sorting width_11" st-sort="vendorShortName">Vendor
								Short Name</th>
							<th class="sorting width_15" st-sort="countryName">Country
								Name</th>
							<th class="sorting width_5" st-sort="vendorCreditPeriod">Credit
								Terms</th>
							<th class="sorting width_5" st-sort="vendorActive">Active</th>
							<th class="width_5">Action</th>
						</tr>
						<tr>
							<th></th>
							<th><input st-search="vendorCode" placeholder="Vendor Code"
								class="input-sm form-control" type="search" /></th>
							<th><input st-search="accountHeadCode"
								placeholder="Account Head Code" class="input-sm form-control"
								type="search" /></th>
							<th><input st-search="vendorName" placeholder="Vendor Name"
								class="input-sm form-control" type="search" /></th>
							<th><input st-search="vendorShortName"
								placeholder="Vendor Short Name" class="input-sm form-control"
								type="search" /></th>
							<th><input st-search="countryName"
								placeholder="Country Name" class="input-sm form-control"
								type="search" /></th>
							<th><input st-search="vendorCreditPeriod"
								placeholder="Credit Terms" class="input-sm form-control"
								type="search" /></th>
							<th><input st-search="vendorActive" placeholder="Active"
								class="input-sm form-control" type="search" /></th>
							<th></th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objvendorMaster in displayedCollection">
							<td class=""><label class="i-checks m-b-none"> <input
									type="checkbox" name="post[]"> <i></i>
							</label></td>

							<td ng-if="objvendorMaster.vendorActive=='Y'"><a
								ng-click="view(objvendorMaster)"> <span
									tooltip="{{objvendorMaster.vendorCode}}"
									class="tool-tip-span font-blue">{{objvendorMaster.vendorCode}}</span>
							</a></td>
							<td ng-if="objvendorMaster.vendorActive=='N'"><a
								ng-click="view(objvendorMaster)"> <span
									tooltip="{{objvendorMaster.vendorCode}}"
									class="tool-tip-span font-red">{{objvendorMaster.vendorCode}}</span>
							</a></td>
							<!-- <td>{{objvendorMaster.vendorCode}}</td> -->
							<td ng-if="objvendorMaster.vendorActive=='Y'">{{objvendorMaster.accountHeadCode}}</td>
							<td ng-if="objvendorMaster.vendorActive=='N'"
								style="color: #FF0000;">{{objvendorMaster.accountHeadCode}}</td>
							<td ng-if="objvendorMaster.vendorActive=='Y'">{{objvendorMaster.vendorName}}</td>
							<td ng-if="objvendorMaster.vendorActive=='N'"
								style="color: #FF0000;">{{objvendorMaster.vendorName}}</td>
							<td ng-if="objvendorMaster.vendorActive=='Y'">{{objvendorMaster.vendorShortName}}</td>
							<td ng-if="objvendorMaster.vendorActive=='N'"
								style="color: #FF0000;">{{objvendorMaster.vendorShortName}}</td>
							<td ng-if="objvendorMaster.vendorActive=='Y'">{{objvendorMaster.countryName}}</td>
							<td ng-if="objvendorMaster.vendorActive=='N'"
								style="color: #FF0000;">{{objvendorMaster.countryName}}</td>
							<td ng-if="objvendorMaster.vendorActive=='Y'">{{objvendorMaster.vendorCreditPeriod}}</td>
							<td ng-if="objvendorMaster.vendorActive=='N'"
								style="color: #FF0000;">{{objvendorMaster.vendorCreditPeriod}}</td>
							<td ng-if="objvendorMaster.vendorActive=='Y'">{{objvendorMaster.vendorActive}}</td>
							<td ng-if="objvendorMaster.vendorActive=='N'"
								style="color: #FF0000;">{{objvendorMaster.vendorActive}}</td>

							<td class="td-actions text-center"><security:authorize
									access="hasRole('${form_code}_${modify}')">
									<span> <i class="fa  fa-pencil text-success text"
										data-ng-click="editVendorMaster(objvendorMaster.vendorCode)"></i>
									</span>
								</security:authorize> <security:authorize access="hasRole('${form_code}_${delete}')">
									<span> <i class="fa fa-trash-o text-danger-dker text"
										data-ng-click="deleteRow(objvendorMaster.vendorCode)"></i>
									</span>
								</security:authorize>
								 <security:authorize access="hasRole('${form_code}_${loc_flag}')"> 
									<span> <i class="fa fa-refresh text-success"
										style="color: blue;" title="VendorSync" aria-hidden="true"
										data-ng-click="syncVendor(objvendorMaster.vendorCode)"></i>
									</span>
								 </security:authorize>  
								
								</td>
								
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