<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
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
							<th class="sorting width_15" st-sort="bankCode">Bank Code</th>
							<th class="sorting width_15" st-sort="bankName">Name of Bank</th>
							<th class="sorting width_15" st-sort="branchName">Branch
								Name</th>
							<th class="sorting width_15" st-sort="accountHeadName">Account
								Head</th>
							<th class="width_5">Action</th>
						</tr>
						<!-- <tr>
												<th></th>
												<th><input st-search="bankCode" placeholder="Bank Code"
													class="input-sm form-control" type="search" /></th>
												<th><input st-search="bankName"
													placeholder="Name of Bank" class="input-sm form-control"
													type="search" /></th>
												<th><input st-search="branchName"
													placeholder="Branch Name" class="input-sm form-control"
													type="search" /></th>
												<th><input st-search="accountHeadName"
													placeholder="Account Head" class="input-sm form-control"
													type="search" /></th>
												<th></th>
											</tr> -->
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objcashandbank in displayedCollection">
							<td class=""><label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label></td>
							<td>{{objcashandbank.bankCode}}</td>
							<td>{{objcashandbank.bankName}}</td>
							<td>{{objcashandbank.branchName}}</td>
							<td>{{objcashandbank.accountHeadName}}</td>
							<%-- <td class="td-actions text-center">
							<security:authorize access="hasRole('F0027_M')">
							<span> <i
									class="fa  fa-pencil text-success text"
									data-ng-click="editRow(objcashandbank)"></i>
								
							</span></security:authorize><security:authorize access="hasRole('F0027_D')"> <span> <i class="fa fa-trash-o text-danger-dker text"
									data-ng-click="deleteRow(objcashandbank.bankCode)"></i>
							</span></security:authorize></td> --%>
							
							<td class=" td-actions text-center">
        <security:authorize access="hasRole('${form_code}_${modify}')">
         <span>
          <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objcashandbank)"></i>
         </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')">
         <span>
          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objcashandbank.bankCode)"></i>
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
