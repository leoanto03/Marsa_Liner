<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>

<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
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
										
										<th class="width_12" st-sort="service">Service</th>
										<th class="width_12" st-sort="number">Cycle Number</th>
										<th class="width_12" st-sort="savestatus">Costs Pairing Status</th>
										<th class="width_12" st-sort="allocationstatus">Cost Allocation Status</th>
										<th class="width_12" st-sort="commenceMent">Cycle COMMENCEMENT Date</th>										 
										<th class="width_12">Actions</th>

									</tr>
								</thead>
								<tbody ng-repeat="data in displayedCollection ">
									<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">

										

										<td class="width_12"><span
											tooltip="{{data.service}}" class="tool-tip-span">
												{{data.service}}</span></td>
												
												<td><span> <a
														ng-click="view(data.jounalNo)"> {{data.number}} &nbsp  &nbsp  &nbsp <span
															tooltip="{{data.jounalNo}}"
															class="tool-tip-span font-blue">{{data.jounalNo}}</span>
													</a></td>


										<!-- <td class="width_12"><span tooltip="{{data.number}}"
											class="tool-tip-span"> {{data.number}} &nbsp  &nbsp  &nbsp{{data.jounalNo}}</span></td> -->
										<td class="width_12"><span tooltip="{{data.savestatus}}"
											class="tool-tip-span"> {{data.savestatus}}</span></td>

										<td class="width_12"><span tooltip="{{data.allocationstatus}}"
											class="tool-tip-span"> {{data.allocationstatus}}</span></td>
										<td class="width_12"><span tooltip="{{data.validto}}"
											class="tool-tip-span"> {{data.commenceMent}}</span></td>

 


									 <td class="td-actions text-center">
										<security:authorize access="hasRole('${form_code}_${modify}')">
										<span> <i
												class="fa  fa-pencil text-success text"
												data-ng-click="edit(data.number)"></i>
										</span>
										</security:authorize>
										  <security:authorize access="hasRole('${form_code}_${delete}')">
										 <span> <i class="fa fa-trash-o text-danger-dker text"
												data-ng-click="deleteRow(data.number)"></i>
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
