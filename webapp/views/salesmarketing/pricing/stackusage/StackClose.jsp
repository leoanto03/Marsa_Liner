<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>

<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="Stackusageform" novalidate
				method="post">
				<div class="row book-widget-row">
				<div class="col-sm-12 col-md-6 col-lg-6">
					<div class="form-group">
						<label class="col-md-5 control-label">Select Invoice Status</label>
						<div class="col-md-7">
							<selectivity list="invoiceTypeList" ng-model="invoiceType" property="invoiceType" id="invoiceType_id" name="invoiceType_id"></selectivity>
						</div>
					</div>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
					<button class="btn btn-primary" type="button" tooltip="Close"
								ng-click="close()">
								Close
							</button>
						
							</div>
				</div>
				<div class="panel panel-default panel-default-list"
					st-table="displayedCollection" st-safe-src="rowCollection">
					<%@include file="/views/layout/panel-header.jsp"%>
					<div class="panel-body">
						<div class="table-responsive ">
							<table
								class="table table-striped b-t b-light table-hover dataTable no-footer">
								<thead class="dataTables-Main-Head">
									<tr>
									
										<th class="width_12" st-sort=""></th>
										<th class="width_20" st-sort="stackclose">Invoice Status</th>
										<th class="width_12" st-sort="stackUsageId">StackUsageId</th>
										<th class="width_12" st-sort="dischargeDt">Discharge&nbsp;Dt.</th>
										<th class="width_12" st-sort="customer">Customer</th>
										<th class="width_12" st-sort="pol">POL</th>
										<th class="width_12" st-sort="pod">POD</th>
										<th class="width_12" st-sort="exvoyage">EX-VESSEL</th>
										<th class="width_12" st-sort="vesselname">LOAD-VESSEL</th>
										<th class="width_12" st-sort="d20">D20</th>
										<th class="width_12" st-sort="d40">D40</th>
										<th class="width_12" st-sort="d45">D45</th>
										<th class="width_12" st-sort="m20">M20</th>
										<th class="width_12" st-sort="m40">M40</th>
										<th class="width_12" st-sort="m45">M45</th>
										<th class="width_12" st-sort="r20">R20</th>
										<th class="width_12" st-sort="r40">R40</th>
										<th class="width_12" st-sort="ri20">RI20</th>
										<th class="width_12" st-sort="ri40">RI40</th>
										<th class="width_12" st-sort="oog20">OOG20</th>
										<th class="width_12" st-sort="oog40">OOG40</th>
										<th class="width_12" st-sort="imco20">IMCO20</th>
										<th class="width_12" st-sort="imco40">IMCO40</th>
									

									</tr>
								</thead>
								<tbody ng-repeat="data in displayedCollection ">
									<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">

										<td class="width_12"><input type="checkbox" ng-model="data.select" ></td>
<td class="width_20"><span
											tooltip="{{data.stackclose}}" class="tool-tip-span">
												{{data.stackclose}}</span></td>
										<td class="width_12"><span
											tooltip="{{data.stackUsageId}}" class="tool-tip-span">
												{{data.stackUsageId}}</span></td>

										<td class="width_12"><span tooltip="{{data.customer}}"
											class="tool-tip-span"> {{data.dischargeDt}}</span></td>

										<td class="width_12"><span tooltip="{{data.customer}}"
											class="tool-tip-span"> {{data.customer}}</span></td>
										<td class="width_12"><span tooltip="{{data.pol}}"
											class="tool-tip-span"> {{data.pol}}</span></td>

										<td class="width_12"><span tooltip="{{data.pod}}"
											class="tool-tip-span"> {{data.pod}}</span></td>

										<td class="width_12"><span tooltip="{{data.exvoyage}}"
											class="tool-tip-span"> {{data.exvoyage}}</span></td>
										<td class="width_12"><span tooltip="{{data.vesselname}}"
											class="tool-tip-span"> {{data.vesselname}}</span></td>


										<td class="width_12"><span tooltip="{{data.d20}}"
											class="tool-tip-span"> {{data.d20}}</span></td>
										<td class="width_12"><span tooltip="{{data.d40}}"
											class="tool-tip-span"> {{data.d40}}</span></td>
										<td class="width_12"><span tooltip="{{data.d45}}"
											class="tool-tip-span"> {{data.d45}}</span></td>

										<td class="width_12"><span tooltip="{{data.m20}}"
											class="tool-tip-span"> {{data.m20}}</span></td>
										<td class="width_12"><span tooltip="{{data.m40}}"
											class="tool-tip-span"> {{data.m40}}</span></td>
										<td class="width_12"><span tooltip="{{data.m45}}"
											class="tool-tip-span"> {{data.m45}}</span></td>

										<td class="width_12"><span tooltip="{{data.r20}}"
											class="tool-tip-span"> {{data.r20}}</span></td>
										<td class="width_12"><span tooltip="{{data.r40}}"
											class="tool-tip-span"> {{data.r40}}</span></td>

										<td class="width_12"><span tooltip="{{data.ri20}}"
											class="tool-tip-span"> {{data.ri20}}</span></td>
										<td class="width_12"><span tooltip="{{data.ri40}}"
											class="tool-tip-span"> {{data.ri40}}</span></td>
										<td class="width_12"><span tooltip="{{data.oog20}}"
											class="tool-tip-span"> {{data.oog20}}</span></td>
										<td class="width_12"><span tooltip="{{data.oog40}}"
											class="tool-tip-span"> {{data.oog40}}</span></td>

										<td class="width_12"><span tooltip="{{data.imco20}}"
											class="tool-tip-span"> {{data.imco20}}</span></td>
										<td class="width_12"><span tooltip="{{data.imco40}}"
											class="tool-tip-span"> {{data.imco40}}</span></td>

										
									</tr>
								</tbody>
							</table>
						</div>
					<%-- 	<footer class="panel-footer">
							<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
						</footer> --%>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
