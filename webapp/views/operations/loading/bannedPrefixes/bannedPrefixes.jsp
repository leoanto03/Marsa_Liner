<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>			
			<div class="panel-body padding-0">																
			<div class="table-responsive ">
				<table class="table table-striped b-t-b-light table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							 <th class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox" name="post[]"> <i></i>
							</label></th> 
							<th class="sorting width_10" st-sort="bpId">Bp Id</th>	
							<th class="sorting width_20" st-sort="fromDate">From Date</th>
							<th class="sorting width_20" st-sort="toDate">To Date</th>		
							<th class="sorting width_20" st-sort="vesselCode">Vessel</th>
							<th class="sorting width_30" st-sort="prefixes">Banned Prefixes</th>
							<th class="text-center">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objbpItem in displayedCollection">
							<td class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox" name="post[]"> <i></i>
							</label></td> 
							<td>{{objbpItem.bpId}}</td>
							<td>{{objbpItem.fromDate}}</td>
							<td>{{objbpItem.toDate}}</td>
							<td>{{objbpItem.vesselCode}}</td>
							<td>{{objbpItem.prefixes}}</td>
							<td class=" td-actions text-center">
							<security:authorize access="hasRole('${form_code}_${modify}')"> 
				            <span>
					        <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objbpItem.bpId,$index)"></i>
				            </span>
			                </security:authorize> 
			                <security:authorize access="hasRole('${form_code}_${delete}')"> 
				            <span>
					        <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objbpItem.bpId,$index)"></i>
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
		<!-- end widget content -->
	</div>
</div>

 