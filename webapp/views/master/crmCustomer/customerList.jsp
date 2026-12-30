

<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<%-- <div class="row ">
							<div class="col-md-12 ">
							
							<div class="col-md-12" style ="text-align:center;">
									<security:authorize access="hasRole('${form_code}_${export}')">
								<button class="btn btn-primary" type="button" ng-click="exportExcelmain()">
        <span class="fa fa-file-excel-o"> </span> Export to Excel 
        <a id="customerProfile" stype="display:none"
					href="filePath/CustomerProfile.xlsx" download="CustomerProfile.xlsx"></a>
       </button>
       </security:authorize>
                             </div>

							</div>--%>
	<div class="panel panel-default panel-default-list" st-persist="customerListTable"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>
		
		<div class="wrapper-md">

			<div class="panel panel-default panel-default-form ">
				<div class="panel-body">
					<form name="customerListform" method="post" class="form-horizontal">

						<div class="row">


							<div class="col-md-3">
								<label class="col-md-5 control-label">Region</label>
								<div class="col-md-6">
									<selectivity list="regionlist"
										property="customer.region" id="region"
										ng-model="customer.region" 
										name="region" form-name="customerListform"
										friendly-name="region"></selectivity>
								</div>
							</div>



							<div class="col-md-3">
								<div class="form-group">
									<label class="col-md-5 control-label">Country</label>
									<div class="col-md-6">
										<selectivity list="countryListnew"
											property="customer.country" id="country"
											ng-model="customer.country" 
											name="country" form-name="customerListform"
											friendly-name="country"></selectivity>
									</div>
								</div>
							</div>
							
                           
							<div class="col-md-3">
								<div class="form-group">
									<label class="col-md-5 control-label">Location</label>
									<div class="col-md-6">
										<selectivity list="portList"
											property="customer.customerLocation" id="customerLocation"
											ng-model="customer.customerLocation" 
											name="customerLocation" form-name="customerListform"
											friendly-name="Customer Location"></selectivity>
									</div>
								</div>
							</div>
							
							<div class="col-md-3">
								<label class="col-md-5 control-label">Active/Inactive</label>
								<div class="col-md-6">
									<selectivity list="activelist"
										property="customer.activecheck" id="activecheck"
										ng-model="customer.activecheck" 
										name="activecheck" form-name="customerListform"
										friendly-name="activecheck"></selectivity>
								</div>
							</div>
							
					
                           
						</div>

						
					</form>
					<br> <br>


					<div class="col-md-12 text-center">
						<button class="btn btn-success" type="button"
							ng-click="getSearch()">
							<i class="fa fa-search"></i> Search
						</button>
						<security:authorize access="hasRole('${form_code}_${export}')">
								<button class="btn btn-primary" type="button" ng-click="exportExcelmain()">
        <span class="fa fa-file-excel-o"> </span> Export to Excel 
        <a id="customerProfile" stype="display:none"
					href="filePath/CustomerProfile.xlsx" download="CustomerProfile.xlsx"></a>
       </button>
       </security:authorize>
       
						<button class="btn btn-info" type="button" data-ng-click="reset()">
							<i class="fa fa-undo"></i> Reset
						</button>


					</div>
					<div class="col-md-4"></div>



				</div>

			</div>
		
		
		
		<div class="panel-body float-left padding-0">
			<div class="table-responsive" style="border: 1px solid #CCC;">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head" style="background-color:blue !important;">
					<!-- <thead > -->
						<tr>
							<th class="sorting width_2" st-sort="custCode">CAP Code</th>
								<th class="sorting width_2" st-sort="acctHead">Account Head	 Code</th>
							<th class="sorting width_2" st-sort="custname">Customer Name</th>
							<th class="sorting width_3" st-sort="custshortname">Cust. Short Name</th>
								<th class="sorting width_3" st-sort="countryname">Country</th>
								<th class="sorting width_3" st-sort="countryname">Location</th>
								<th class="sorting width_3" st-sort="paymentcenter">Payment Center</th>
								<!-- <th class="sorting width_3" st-sort="active">Is Vessel Operator</th> -->
							<th class="sorting width_1" st-sort="activeStatus">Active</th>
							<!-- <th class="sorting width_2" st-sort="createdby">Created By</th> -->
							<th class="sorting width_1">Action</th>
						</tr>
						
						
						<!-- <tr>

<th>
<input st-search="custCode" placeholder="Customer Code" class="input-sm form-control" type="custCode" />
</th>
<th>
<input st-search="acctHead" placeholder="acctHead" class="input-sm form-control" type="search" />
</th>
<th>
<input st-search="custname" placeholder="Customer Short Name" class="input-sm form-control" type="search" />
</th>
<th>
<input st-search="custshortname" placeholder="Customer Short Name" class="input-sm form-control" type="search" />
</th>
<th>
<input st-search="countryName" placeholder="Country Name" class="input-sm form-control" type="search" />
</th>
<th>
<input st-search="paymentcenter" placeholder="Payment Center" class="input-sm form-control" type="search" />
</th>
<th>
<input st-search="vesselOpr" placeholder="Is Vessel Operator" class="input-sm form-control" type="search" />
</th>
<th>
<input st-search="activeStatus" placeholder="Active" class="input-sm form-control" type="search" />
</th>
<th></th>
</tr> -->
						
						
					</thead>



					<tbody class="dataTables-Main-Body">

						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objItem in displayedCollection">							
							<td class="sorting"><a ng-click="view(objItem.custCode)">
									<span tooltip="{{objItem.custCode}}"
									class="tool-tip-span font-blue">{{objItem.custCode}}</span>
							</a></td>


							
							<td class="">{{objItem.acctHead}}</td>
							<td class="" style = "text-transform: uppercase;">{{objItem.custname}}</td>
							<td class="" style = "text-transform: uppercase;">{{objItem.custshortname}}</td>
 							<td class="">{{objItem.countryname}}</td>
							<td class="">{{objItem.custLocation}}</td>
							<td class="">{{objItem.paymentcenter}}</td>
							<!-- <td class="">{{objItem.vesselOpr}}</td> -->
							<td class="">{{objItem.activeStatus}}</td>
							<!-- <td class="">{{objItem.createdby}}</td> -->
							
							
							<td class="td-actions text-center"><security:authorize
									access="hasRole('${form_code}_${modify}')">
									<span  class="edit-button  padding-right-5"
										data-ng-click="editRow(objItem)"
										tooltip="Edit Row"> <i
										class="fa  fa-pencil fa-lg text-success text"></i>
									</span>
								</security:authorize> <security:authorize access="hasRole('${form_code}_${delete}')">
									<span class="delete-button"
										data-ng-click="deleteCustomer(objItem.custCode,$index)"
										tooltip="Delete Row"> <i
										class="fa fa-trash-o fa-lg text-danger-dker tex"></i>
									</span>
								</security:authorize></td>
								
						<!-- 	<td class="td-actions text-center"><span
								class="edit-button  padding-right-5"
								data-ng-click="editRow(objItem)" tooltip="Edit Row"> <i
									class="fa  fa-pencil text-success text"></i>
							</span> <span class="delete-button"
								data-ng-click="deleteCustomer(objItem.custCode,$index)"
								tooltip="Delete Row"> <i
									class="fa fa-trash-o text-danger-dker tex"></i>
							</span></td> -->
						</tr>
					</tbody>


				</table>
			</div>
			<footer class="panel-footer panel-footer-list">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
		<div class="form-actions">
					<div class="row">
						<div class="col-md-12 ">
						</div>
					</div>
				</div>
		<!-- end widget content -->
	</div>
		<div class="form-actions">
					<div class="row">
						<div class="col-md-12 ">
						</div>
					</div>
				</div>
</div>
