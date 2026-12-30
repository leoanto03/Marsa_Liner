<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style>
.table {
	width: 150%;
	max-width: 150%;
	margin-bottom: 20px;
}
</style>
<div class="wrapper-md">
	<div class="panel-body" st-table="displayedCollection"
		st-safe-src="rowCollection">
		<div class="panel panel-default panel-default-form">
			<div class="panel-heading panel-heading-form font-bold"
				style="display: flex; align-items: center;">
				<%--  <div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%> --%>
				<ol class="breadcrumb padding-left-0" style="width: 65%;">
					<li><a>Sales </a></li>
					<li><a>Pricing</a></li>
					<li>THC AT JAKARTA</li>
				</ol>
				<div class="col-md-8 text-right" style="width: 35%;">
					<div class="row">
						<div class="col-md-8 p-r-3">
							<div class="btn btn-sm btn-info">
								<span ng-click="changeFont(3)"
									class="inline-block padding-both-side-2"> <i
									class="fa fa-font"></i>
								</span> <span ng-click="changeFont(1)"
									class="inline-block padding-both-side-2"> <i
									class="fa fa-plus"></i>
								</span> <span ng-click="changeFont(2)"
									class="inline-block padding-both-side-2"> <i
									class="fa fa-minus"></i>
								</span>
							</div>
							<button class="btn btn-sm btn-info" ng-click="refresh()">
								<i class="icon-refresh"></i>
							</button>
							<security:authorize access="hasRole('${form_code}_${export}')">
								<button class="btn btn-sm btn-primary" ng-click="excel()">
									<span class="fa fa-file-excel-o"></span>
								</button>
								<a id="exportXl" stype="display:none"
									href="filePath/JAKARTA_TS_THC_COST_GFS.xlsx"
									download="JAKARTA_TS_THC_COST_GFS.xlsx"></a>
							</security:authorize>
							<security:authorize access="hasRole('${form_code}_${add}')">
								<button class="btn btn-sm btn-success" ng-click="add()"
									ng-hide="hideAddIcon">
									<span class="fa fa-plus"></span>
								</button>
							</security:authorize>


						</div>
						<div class="col-md-4  p-l-0 p-r-0">
							<input type="text" st-search=""
								class="form-control input-sm p-tb-14 bg-white rounded padder"
								placeholder="Search">
						</div>
					</div>
				</div>
			</div>
		</div>

		<br>

		<div class="table-responsive ">
			<table id="dt_basic"
				class="table table-striped table-bordered table-hover dataTable no-footer"
				role="grid" aria-describedby="dt_basic_info">
				<thead class="dataTables-Main-Head">
					<tr>
						<th rowspan=2 class="width_1"><label
							class="i-checks m-b-none"> <input type="checkbox"
								name="post[]"> <i></i>
						</label></th>
						<th rowspan=1 class="sorting width_5" st-sort="rateControlCode">Cost
							Id</th>
							<th rowspan=2 class="sorting width_10" st-sort="pol">Customer</th>
							<th rowspan=2 class="sorting width_10" st-sort="pol">Payer</th>
						<th rowspan=1 class="sorting width_5" st-sort="pol">Port</th>
						<th rowspan=1 class="sorting width_5" st-sort="pod">Cur.</th>
						<th rowspan=1 class="sorting width_5" st-sort="pod">Slot</th>
						<th rowspan=1 class="sorting width_5" st-sort="pod">Shipment</th>
						<th rowspan=1 class="sorting width_8" st-sort="fromdate">From
							Date</th>
						<th rowspan=1 class="sorting width_8" st-sort="todate">To
							Date</th>
						<th rowspan=1 class="sorting width_5" st-sort="rateType">RATE
							TYPE</th>
						<th rowspan=1 class="width_5 text-center">Action</th>
					</tr>

				</thead>
				<tbody>
					<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
						ng-repeat="lRateControlBean in displayedCollection">
						<td class=""><label class="i-checks m-b-none"> <input
								type="checkbox" name="post[]"> <i></i>
						</label></td>
						<td><a ng-click="view(lRateControlBean.rateControlCode)"><span
								tooltip="{{lRateControlBean.rateControlCode}}"
								class="tool-tip-span font-blue">{{lRateControlBean.rateControlCode}}</span></a></td>
						<td>{{lRateControlBean.mlo}}</td>
						<td>{{lRateControlBean.payer}}</td>
						<td>{{lRateControlBean.pol}}</td>
						<td>{{lRateControlBean.currency}}</td>
						<td>{{lRateControlBean.stack}}</td>
						<td>{{lRateControlBean.shipment}}</td>
						<td>{{lRateControlBean.fromdate}}</td>
						<td>{{lRateControlBean.todate}}</td>
						<td>{{lRateControlBean.rateType}}</td>
						<td class="width_05 td-actions text-center"><security:authorize
								access="hasRole('${form_code}_${modify}')">
								<span> <i class="fa  fa-pencil text-success text"
									data-ng-click="editRow(lRateControlBean.rateControlCode,$index)"></i>
								</span>
							</security:authorize> <security:authorize access="hasRole('${form_code}_${delete}')">
								<span style="margin-left: 10px;"> <i class="fa fa-trash-o text-danger-dker text"
									data-ng-click="deleteRow(lRateControlBean.rateControlCode,$index)"></i>
								</span>
							</security:authorize>
							<span data-toggle="tooltip" title="Save As" class="text-right" style="margin-left: 10px;" >
         						<i class="fa fa-floppy-o text-info-dker text" data-ng-click="copyRow(lRateControlBean.rateControlCode,$index)" ></i>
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