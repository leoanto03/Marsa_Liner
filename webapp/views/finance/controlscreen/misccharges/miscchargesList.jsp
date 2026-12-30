<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>

<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" ng-submit="search(reportBuilder)"
				name="Stackusageform" novalidate method="post">
							<div class="panel panel-default panel-default-list"
					st-table="displayedCollection" st-safe-src="rowCollection">
					<%@include file="/views/layout/panel-header.jsp"%>
					<div class="panel-body">
						<div class="table-responsive ">
							<table
								class="table table-striped b-t b-light table-hover dataTable no-footer">
								<thead class="dataTables-Main-Head">
									<tr>
										
										<th class="width_12" st-sort="stackCostId">Tariff Id</th>
										<th class="width_12" st-sort="customer">Customer</th>
										<th class="width_12" st-sort="payer">Payer</th>
										<th class="width_12" st-sort="validfrom">Valid From</th>
										<th class="width_12" st-sort="validto">Valid To</th>
										<th class="width_12" st-sort="validto">Charge</th>
										<th class="width_12" st-sort="d20">D20Rate</th>
										<th class="width_12" st-sort="d40">D40Rate</th>
										
										<th class="width_12" st-sort="m20">M20Rate</th>
										<th class="width_12" st-sort="m40">M40Rate</th>
										<th class="width_12" st-sort="m40">Active</th>
										<th class="width_12">Action</th>

									</tr>
								</thead>
								<tbody ng-repeat="data in displayedCollection ">
									<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">

									
												 <td><a ng-click="view(data.id,$index)"> <span
									tooltip="{{data.id}}"
									class="tool-tip-span font-blue">{{data.id}}</span>
							</a></td> 
										<td class="width_12"><span tooltip="{{data.mlo}}"
											class="tool-tip-span"> {{data.mlo}}</span></td>
											<td class="width_12"><span tooltip="{{data.payer}}"
											class="tool-tip-span"> {{data.payer}}</span></td>

										<td class="width_12"><span tooltip="{{data.validFrom}}"
											class="tool-tip-span"> {{data.validFrom}}</span></td>
										<td class="width_12"><span tooltip="{{data.validTo}}"
											class="tool-tip-span"> {{data.validTo}}</span></td>
<td class="width_12"><span tooltip="{{data.validTo}}"
											class="tool-tip-span"> {{data.contype}}</span></td>

										<td class="width_12"><span tooltip="{{data.d20rate}}"
											class="tool-tip-span"> {{data.d20rate}}</span></td>
										<td class="width_12"><span tooltip="{{data.d40rate}}"
											class="tool-tip-span"> {{data.d40rate}}</span></td>
									

										<td class="width_12"><span tooltip="{{data.m20rate}}"
											class="tool-tip-span"> {{data.m20rate}}</span></td>
										<td class="width_12"><span tooltip="{{data.m40rate}}"
											class="tool-tip-span"> {{data.m40rate}}</span></td>
										<td class="width_12"><span tooltip="{{data.active}}"
											class="tool-tip-span"> {{data.active}}</span></td>
										<td class="td-actions text-center">
										<security:authorize access="hasRole('${form_code}_${modify}')">
										<span ng-if="data.invcount == 0"> <i
												class="fa  fa-pencil text-success text"
												data-ng-click="EditRow(data.id,$index)"></i>
										</span>
										</security:authorize>
										  <security:authorize access="hasRole('${form_code}_${delete}')">
										 <span ng-if="data.invcount == 0"> <i class="fa fa-trash-o text-danger-dker text"
												data-ng-click="deleteRow(data.id)"></i>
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
			</form>
		</div>
	</div>
</div>
