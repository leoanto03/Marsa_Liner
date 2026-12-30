<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel panel-default" ng-if=PortWiseData.typeOfCustGrp=='C'>
			
			<%@include file="/views/layout/panel-header.jsp"%>
			<div class="col-md-7">
				<div class="radio radio-inline" style="padding-left: 500px;">
					<label class="i-checks"> <input type="radio"
						class="radiobox style-0" ng_model="PortWiseData.typeOfCustGrp"
						value="C" name="typeOfCustGrp" checked="checked"> <i></i><b>
							Port Pair Wise</b>
					</label>
				</div>
				<div class="radio radio-inline">
					<label class="i-checks"> <input type="radio"
						class="radiobox style-0" ng_model="PortWiseData.typeOfCustGrp"
						value="P" name="typeOfCustGrp" checked="checked"> <i></i><b>
							Port Wise Loading</b>
					</label>
				</div>
			</div>
			<div class="panel-body float-left padding-0">
			
				<div class="table-responsive ">
					<table class="table table-striped table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr>
								<th class="width_1"></th>
								<th class="sorting" st-sort="sector">Service</th>
								<th class="sorting" st-sort="voyage">From Port</th>
								<th class="sorting" st-sort="payername">To Port</th>
								<th class="text-center">Action</th>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="objBean in displayedCollection">
								<td></td>
								<td class="sorting ">{{objBean.sector}}</td>
								<td class="sorting ">{{objBean.fromport}}</td>
								<td class="sorting ">{{objBean.toport}}</td>
								<td><security:authorize
										access="hasRole('${form_code}_${delete}')">
										<span> <i class="fa fa-trash-o text-danger-dker text"
											data-ng-click="deleteRow(objBean.qppid,$index)"></i></span>
									</security:authorize></td>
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

</div>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollectionlist" st-safe-src="rowCollectionlist">
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel panel-default" ng-if=PortWiseData.typeOfCustGrp=='P'>
			

			<%@include file="/views/layout/panel-header.jsp"%>
			<div class="col-md-7">
				<div class="radio radio-inline" style="padding-left: 500px;">
					<label class="i-checks"> <input type="radio"
						class="radiobox style-0" ng_model="PortWiseData.typeOfCustGrp"
						value="C" name="typeOfCustGrp" checked="checked"> <i></i><b>
							Port Pair Wise</b>
					</label>
				</div>
				<div class="radio radio-inline">
					<label class="i-checks"> <input type="radio"
						class="radiobox style-0" ng_model="PortWiseData.typeOfCustGrp"
						value="P" name="typeOfCustGrp" checked="checked"> <i></i><b>
							Port Wise Loading</b>
					</label>
				</div>
			</div>
			<div class="panel-body float-left padding-0">
				<div class="table-responsive ">
					<table class="table table-striped table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr>
								<th class="width_1"></th>
								<th class="sorting" st-sort="sector">Service</th>
								<th class="sorting" st-sort="portiso">Port</th>
								<th class="text-center">Action</th>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="objBean in displayedCollectionlist">
								<td class="">
								<td class="sorting ">{{objBean.sector}}</td>
								<td class="sorting ">{{objBean.portiso}}</td>
								<td><security:authorize
										access="hasRole('${form_code}_${delete}')">
										<span> <i class="fa fa-trash-o text-danger-dker text"
											data-ng-click="deletePort(objBean.qppisoid,$index)"></i></span>
									</security:authorize></td>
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
</div>