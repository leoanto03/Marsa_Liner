<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>
		<div class="panel-body padding-0">
			<div class="table-responsive ">
				<table
					class="table table-striped b-t-b-light table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox" name="post[]"> <i></i>
							</label></th>
							<th class="sorting width_10" st-sort="odrId">OneOff ID</th>
							<th class="sorting width_20" st-sort="customerName">Customer</th>
							<th class="sorting width_10" st-sort="voyage">Voyage</th>
							<th class="sorting width_10" st-sort="type">Type</th>
							<th class="sorting width_10" st-sort="conType">Container
								Type</th>
							<th class="sorting width_10" st-sort="conSize">Container
								Size</th>
							<th class="sorting width_10" st-sort="ladenType">Laden Type</th>
							<th class="sorting width_10" st-sort="shipment">Shipment</th>
							<th class="text-center">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objItem in displayedCollection">
							<td class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox" name="post[]"> <i></i>
							</label></td>
							<td>{{objItem.odrId}}</td>
							<td>{{objItem.customerName}}</td>
							<td>{{objItem.voyage}}</td>
							<td>{{objItem.type}}</td>
							<td>{{objItem.conType}}</td>
							<td>{{objItem.conSize}}</td>
							<td>{{objItem.ladenType}}</td>
							<td>{{objItem.shipment}}</td>
							<td class=" td-actions text-center"><security:authorize
									access="hasRole('${form_code}_${modify}')">
									<span ng-if="objItem.senddraft!='YES'"> <i
										class="fa fa-pencil text-success text"
										data-ng-click="editRow(objItem.odrId,$index)"></i>
									</span>
									<span ng-if="objItem.senddraft!='YES'"> <i
										class="fa fa-plus text"
										data-ng-click="adddraft(objItem.odrId,$index)"></i>
									</span>
								</security:authorize> <%--  <security:authorize access="hasRole('${form_code}_${delete}')"> 
				         
				             </security:authorize> --%> <security:authorize
									access="hasRole('${form_code}_${approve}')">

									<span> <i class="fa  fa-eye text-success text"
										data-ng-click="viewdraft(objItem.odrId,$index)"></i>
									</span>
								</security:authorize> <security:authorize access="hasRole('${form_code}_${delete}')">
									<span ng-if="objItem.senddraft!='YES'"> <i
										class="fa fa-trash-o text-danger-dker text"
										data-ng-click="deleteRow(objItem.odrId,$index)"></i>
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

