<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style>
.ngdialog-content {
	width: 76% !important;
	bottom: 160px !important;
	margin: 0 auto !important;
}
</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" name="loadingSummaryListForm">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Vessel</label>
								<div class="col-md-7">
									<selectivity list="vesselList" property="trans.vesselId"
										ng-model="trans.vesselId" name="vessel"></selectivity>


								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Voyage</label>
								<div class="col-md-7">
									<selectivity list="voyageList" property="trans.voyageNo"
										ng-model="trans.voyageNo" name="voyage"></selectivity>
								</div>

							</div>

						</fieldset>
					</div>


				</div>
				<div class="pull-right">
					<div class="row">
						<div class="col-md-12 ">
						
							<security:authorize access="hasRole('${form_code}_${search}')">
								<button class="btn btn-success" type="button"
									style="background-color: #83adf2; border-color: #83adf2;"
									ng-click="search()">
									<i class="fa "></i> Search
								</button>
							</security:authorize>
					
						</div>
					</div>
				</div>
			</form>
		</div>
		<div class="panel panel-default panel-default-list"
			st-table="displayedCollection" st-safe-src="rowCollection">
			<%@include file="/views/layout/panel-header.jsp"%>
			<div class="panel-body padding-0">
				<div class="table-responsive ">
					<table class="table table-striped table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr>
							
								<th class="sorting" st-sort="bookingRequestNo">REQ. ID</th>
								<th class="sorting" st-sort="bookingDetailId">REQ. DTL ID</th>
								<th class="sorting" st-sort="vesselId">VESSEL</th>
								<th class="sorting" st-sort="voyageNo">VOYAGE</th>
								<th class="sorting" st-sort="exvoyage">EX VOYAGE</th>
								<th class="sorting" st-sort="pol">POL</th>
								<th class="sorting" st-sort="pod">POD</th>
								<th class="sorting" st-sort="fpod">FPOD</th>
								<th class="sorting" st-sort="mloname">CUST</th>
								<th class="sorting" st-sort="totalteus">Total Teus</th>
								<th class="text-center">ACTION</th>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="objItem in displayedCollection">
							
								<td>{{objItem.bookingRequestNo}}</td>
								<td>{{objItem.bookingDetailId}}</td>
								<td>{{objItem.vesselId}}</td>
								<td>{{objItem.voyageNo}}</td>
								<td>{{objItem.exvoyage}}</td>
								<td>{{objItem.pol}}</td>
								<td>{{objItem.pod}}</td>
								<td>{{objItem.fpod}}</td>
								<td>{{objItem.mloname}}</td>
								<td>{{objItem.totalteus}}</td>
								<td class="td-actions text-center"> <security:authorize access="hasRole('${form_code}_${delete}')">
										<span> <i class="fa fa-trash-o text-danger-dker text"
											data-ng-click="deleteRow(objItem)"></i>
										</span>
									</security:authorize></td>
							</tr>
							<tr x-ng-show="showEmptyLabel">
								<td colspan="6" class="text-center">No Records Found</td>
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
</div>
