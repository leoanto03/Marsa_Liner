<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">

	<div class="panel panel-default panel-default-list" st-persist="quotationTable"
		st-table="displayedCollection" st-safe-src="rowCollection">

		<%@include file="/views/templates/panel-header.jsp"%>

		<div class="panel-body float-left padding-0" style="width: 100%;">
			<div class="table-responsive ">

				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
					<thead>
						<tr>
							<th class="sorting width_8" st-sort="quotation">Quotation</th>
							<th class="sorting width_8" st-sort="dataOfIssues">Quotation
								Date</th>
							<th class="sorting width_8" st-sort="customer">Customer</th>
							<th class="sorting width_8" st-sort="customer">AOL</th>
							<th class="sorting width_8" st-sort="customer">AOD</th>
							<th class="sorting width_8" st-sort="quotationType">Origin</th>
							<th class="sorting width_8" st-sort="quotationType">Destination</th>
							<th class="sorting width_8" st-sort="quotationType">Created
								By</th>
							<th class="sorting width_8" st-sort="quotationType">Created
								Date</th>
								<th class="sorting width_8" st-sort="quotationType">Modified
								By</th>
							<th class="sorting width_8" st-sort="quotationType">Modified
								Date</th>
							<!-- <th class="sorting width_20" st-sort="tripNo">Trip No</th> -->
							<th class="text-center">Action</th>

						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="row in displayedCollection">
							<td class="sorting"><a ng-click="view(row.quotation)"> <security:authorize
										access="hasRole('${form_code}_${view}')">

										<span tooltip="{{row.quotation}}"
											class="tool-tip-span font-blue">{{row.quotation}}</span>
									</security:authorize></a></td>

							<td class="">{{row.dataOfIssues}}</td>
							<td class="sorting">{{row.customer}}</td>
							<td class="sorting">{{row.quotationType}}</td>
							<td class="sorting">{{row.quotationType}}</td>
							<td class="sorting">{{row.quotationType}}</td>
							<td class="sorting">{{row.quotationType}}</td>
							<td class="sorting">{{row.quotationType}}</td>
							<td class="sorting">{{row.quotationType}}</td>
							<td class="sorting">{{row.quotationType}}</td>
							<td class="sorting">{{row.quotationType}}</td>
							
							<!-- 	<td class="sorting">{{row.tripNo}}</td> -->

							<td class=" td-actions text-center"><%--<security:authorize
									access="hasRole('${form_code}_${modify}')"> --%>
									<span> <i class="fa fa-pencil text-success text"
										data-ng-click="editRow(row.quotation)"></i>
									</span>
								<%--</security:authorize> --%> <security:authorize access="hasRole('${form_code}_${delete}')">
									<span> <i class="fa fa-trash-o text-danger-dker text"
										data-ng-click="deleteRow(row.quotation)"></i>
									</span>
								</security:authorize> <security:authorize access="hasRole('${form_code}_${approve}')">
									<span> <i class="fa fa-trash-o text-warning text"
										data-ng-click="approveRow(row.quotation)"></i>
									</span>
								</security:authorize></td>
						</tr>
					</tbody>

				</table>
			</div>
			<footer class="panel-footer panel-footer-list">
				<%@include file="/views/templates/panel-footer-static.jsp"%>
			</footer>
		</div>
		<!-- end widget content -->
	</div>
</div>