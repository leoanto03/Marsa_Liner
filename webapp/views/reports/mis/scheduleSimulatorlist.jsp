<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>
		<div class="panel-body float-left padding-0">
			<div class="table-responsive ">

				 <div class="row">
					<div class="col-md-11 text-right">
						<%-- <security:authorize access="hasRole('${form_code}_${export}')">
							<button class="btn btn-primary" type="button" ng-click="excel()"
								tooltip="Import">Export Excel</button>
						</security:authorize>
						<a id="tbPdfExport" style="display: none"
							href="filePath/MloStartPort.xls" download="MloStartPort.xls"></a> --%>
					</div>
				</div> 
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<!-- <th class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox" name="post[]"> <i></i>
							</label></th> -->
							<th class="sorting width_8" st-sort="sector">Proforma Version </th>
							<th class="sorting width_8" st-sort="dfId">Service</th>
							<th class="sorting width_8" st-sort="customerName">Vessel</th>
							<th class="sorting width_8" st-sort="customerName">Actual voyageCode</th>
							<th class="sorting width_8" st-sort="customerName">Proforma voyageCode</th>
							<th class="sorting width_8" st-sort="sector">Fuel Price </th>
							<th class="sorting width_8" st-sort="sector">Vessels minimum speed</th>
							<th class="sorting width_8" st-sort="sector">Vessels maximum speed</th>
							
							
							<th class="width_10">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="(index,collection) in displayedCollection">
							<!-- <td class=""><label class="i-checks m-b-none"> <input 	
									type="checkbox" name="post[]"> <i></i>
							</label></td> -->
							<td>{{collection.proformaName}}</td>
							<td>{{collection.service}}</td>
							<td>{{collection.vesselCode}}</td>
							<td>{{collection.actvoyage}}</td>
							<td>{{collection.provoyage}}</td>
							<td>{{collection.fuelPrice}}</td>
							<td>{{collection.vesselsminsp}}</td>
							<td>{{collection.vesselsmaxsp}}</td>
							
							
							
							<td class="width_10 td-actions text-center">
									<span> <i class="fa  fa-pencil text-success text"
										data-ng-click="EditRow(collection.proformaName,index)"></i>
									</span>
								
									<span> <i class="fa fa-trash-o text-danger-dker text"
										data-ng-click="deleteRow(collection.proformaName,index)"></i>
									</span>
							</td>
						</tr>
					</tbody>
				</table>
			</div>
			<footer class="panel-footer panel-footer-list">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
	</div>
</div>