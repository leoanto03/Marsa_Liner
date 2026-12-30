 
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>

<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		 
		<div class="panel-body">
			<form class="form-horizontal" name="Stackusageform" novalidate
				method="post">
					<div class="panel panel-default panel-default-list"
					st-table="displayedCollection" st-safe-src="rowCollection"
					 >
					<%@include file="/views/layout/panel-header.jsp"%>
					<div class="panel-body">
						<div class="table-responsive ">
							<table
								class="table table-striped b-t b-light table-hover dataTable no-footer">
								<thead class="dataTables-Main-Head">
									<tr>

										<th class="width_12" st-sort="fromdate1">From Date</th>
										<th class="width_12" st-sort="todate1">To Date</th>
										<th class="width_12" st-sort="location">Company</th>
											<th class="width_12" style="text-align:center"
										 type="button"  st-sort="location">Action</th>
                               </tr>
								</thead>
								<tbody ng-repeat="data in displayedCollection">
									<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
 										<td class="width_12"><span
											tooltip="{{data.fromdate}}" class="tool-tip-span">
												{{data.fromdate}}</span></td>
										<td class="width_12"><span tooltip="{{data.todate}}"
											class="tool-tip-span"> {{data.todate}}</span></td>
											 
										<td class="width_20"><span tooltip="{{data.rotationNo}}"
											class="tool-tip-span"> {{data.location}}</span></td>
													<td class="width_6"  style="text-align:center">
												<security:authorize access="hasRole('${form_code}_${unlock}')">
													
													<button type="submit" class="btn btn-primary"
																ng-click="update(data,$index)">Unlock</button>
																 </security:authorize>
																 </td>
										 
									</tr>
								</tbody>


							</table>


						</div>
						<table>
						</table>
						<footer class="panel-footer">
							<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
						</footer>

					</div>
				</div>
			 
			</form>
		</div>
	</div>
</div> 