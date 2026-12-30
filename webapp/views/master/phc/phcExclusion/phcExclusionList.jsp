<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<div class="panel-heading panel-heading-list  font-bold">
			<%@include file="/views/layout/panel-header.jsp"%>
		</div>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class=" alert-info alert-dismissable"
			style="padding: 10px !important; margin-bottom: 5px !important; border: 1px solid transparent !important; border-radius: 4px !important; border-color: #96c9d4 !important; font-size: 15px !important; letter-spacing: 0.5px; font-weight: bold;">
			<i class="fa fa-asterisk" style="margin-right: 10px; font-size: 11px"></i>
			We consider MLO, Service and ETA(plan voyage) of POL for the loading whether
			falls on the exclusion date (From and To Date). If all satisfied, we
			never take it for PHC Billing. <br>
			<i class="fa fa-asterisk" style="margin-right: 10px; font-size: 11px"></i>
			Record can be created for same MLO, Service with different date
			range(From and To Date). <br>
			<i class="fa fa-asterisk" style="margin-right: 10px; font-size: 11px"></i>
			On deleting any of the below records will re-open old loadings for
			PHC Billing. <br>
			<i class="fa fa-asterisk" style="margin-right: 10px; font-size: 11px"></i>
			If PHC billing is not necessary for a particular MLO and Service just
			enter the from date and the default to date as 31/12/2099.
		</div>
<div class="excelexp"></div>
		<div class="panel-body float-left padding-0">
			<div class="table-responsive ">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox" name="post[]"> <i></i>
							</label></th>
							<th class="sorting width_25" st-sort="sectorName">Sector</th>
							<th class="sorting width_35" st-sort="mloshtname">Customer
								Name</th>
							<th class="sorting width_10" st-sort="fromDate">Start Date</th>
							<th class="sorting width_10" st-sort="toDate">End Date</th>
							<th class="sorting width_20" st-sort="toDate">Included Voyages</th>
							<th class="text-center">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="phcexclusion in displayedCollection">
							<td class=""><label class="i-checks m-b-none"> <input
									type="checkbox" name="post[]"> <i></i>
							</label></td>

							<td>{{phcexclusion.sectorName}}</td>
							<td>{{phcexclusion.mloshtname}}</td>
							<td>{{phcexclusion.fromDate}}</td>
							<td>{{phcexclusion.toDate}}</td>
							<td>{{phcexclusion.voyages}}</td>
							<td class=" td-actions text-center"><span> <i
									class="fa  fa-pencil text-success text"
									data-ng-click="editRow(phcexclusion.id)"></i>
							</span> <span> <i class="fa fa-trash-o text-danger-dker text"
									data-ng-click="deleteRow(phcexclusion.id,$index)"></i>
							</span></td>
						</tr>
					</tbody>
				</table>
			</div>
			<footer class="panel-footer">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
	</div>
</div>