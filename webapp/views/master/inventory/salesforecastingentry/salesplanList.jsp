<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="breadcrumb-wrapper ng-scope">
	<div class="panel panel-default panel-default-list" st-persist="salesPlanTable"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<!-- <div class="panel-heading panel-heading-list padding-right-0 padding-left-0 float-left font-bold"> -->
		<%@include file="/views/templates/panel-header.jsp"%>
		<!-- </div> -->
		<style>
table {
	width: 100%;
	table-layout: fixed;
}

table td {
	word-wrap: break-word;
}
</style>
		<div class="panel-body float-left padding-10" style="width: 100%;">
		<div style="font-size: 15px;color: red;">
		<label>Note:</label><span > This screen is used for Periodical plan with Potential Customers. </span></div>
			<div class="table-responsive" style="border: 1px solid #CCC;">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
					<thead style="background-color: #e2e2e2;">
						<tr>
							<th class="sorting width_15" st-sort="code">Sales Plan Code</th>
							<!-- 	<th class="sorting width_30" st-sort="agent">Account Head</th> -->
							
							<th class="sorting width_25" st-sort="customerId">Customer</th>
							<th class="sorting width_15" st-sort="regionName">Region</th>
							<th class="sorting width_15" st-sort="country">Country</th>
							<th class="sorting width_15" st-sort="period">Time/Period</th>
							<!-- <th class="sorting width_15" st-sort="salesPerson">Assign To</th> -->
							<!-- <th class="sorting width_10" st-sort="year">Year</th> -->
						<!-- 	<th class="sorting width_10" st-sort="toDate">To Dt</th> -->
							<!-- 	<th class="sorting width_30" st-sort="port">Type</th> -->
							<th class="sorting width_15" st-sort="createdBy">Created By</th>
							<th class="sorting width_15" st-sort="createdOn">Created On</th>
							<th class="sorting width_15" st-sort="updatedBy">Modified By</th>
							<th class="sorting width_15" st-sort="updatedOn">Modified On</th>
							
							<th class="sorting width_10 text-center table-heading">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="item in displayedCollection">

							<td class="" data-toggle="tooltip" title="{{item.code}}">
							<a ng-click="view(item.hdrId)">
									<span tooltip="{{item.code}}"
									class="tool-tip-span font-blue">{{item.code}}</span>
							</a>
							
							</td>
							<!--     <td class="sorting" data-toggle="tooltip"
												title="{{item.surcharge}}">{{item.surcharge}}</td> -->
						   
						   <td class="" data-toggle="tooltip" title="{{item.customerId}}">{{item.customerId}}</td>						
							<td class="" data-toggle="tooltip" title="{{item.regionName}}">{{item.regionName}}</td>
							<td class="sorting" data-toggle="tooltip" title="{{item.country}}">{{item.country}}</td>
							<td class="" data-toggle="tooltip" title="{{item.period}}">{{item.period}}</td>
							<!-- <td class="" data-toggle="tooltip" title="{{item.salesPerson}}">{{item.salesPerson}}</td> -->
							<!-- <td class="sorting" data-toggle="tooltip" title="{{item.year}}">{{item.year}}</td> -->
<!-- 							<td class="sorting" data-toggle="tooltip" title="{{item.port}}">{{item.toDate}}</td>
 -->							<!-- <td class="sorting" data-toggle="tooltip"
												title="{{item.port}}">{{item.type}}</td>
							<td class="sorting" data-toggle="tooltip"
												title="{{item.agent}}">{{item.agent}}</td> -->
							<td class="" data-toggle="tooltip" title="{{item.createdBy}}">{{item.createdBy}}</td>
							<td class="" data-toggle="tooltip" title="{{item.createdOn}}">{{item.createdOn}}</td>
							<td class="" data-toggle="tooltip" title="{{item.updatedBy}}">{{item.updatedBy}}</td>
							<td class="" data-toggle="tooltip" title="{{item.updatedOn}}">{{item.updatedOn}}</td>					
							<td class=" td-actions text-center"><security:authorize
									access="hasRole('${form_code}_${modify}')">
									<span> <i class="fa fa-pencil text-success text"
										data-toggle="tooltip" title="Edit"
										data-ng-click="editRow(item.hdrId)"></i>
									</span>
								</security:authorize> <security:authorize access="hasRole('${form_code}_${delete}')">
									<span> <i class="fa fa-trash-o text-danger-dker text"
										data-toggle="tooltip" title="Delete"
										data-ng-click="deleteRow(item.hdrId)"></i>
									</span>
								</security:authorize></td>
						</tr>
					</tbody>

				</table>
			</div>
			<footer class="panel-footer panel-footer-list" style="padding: 0px;">
				<%@include file="/views/templates/panel-footer-static.jsp"%>
			</footer>
		</div>
		<!-- end widget content -->
	</div>
</div>