<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Operation</a></li>
				<li><a x-ui-sref="app.operations.loading">Loading</a></li>
				<li><a x-ui-sref="app.operations.loading.loadingsummary">Loading Work Order</a></li>
			</ol>
		</div>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" name="loadingWOListForm">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Vessel<span style="color: red;">*</span></label>
								<div class="col-md-7">
									<selectivity list="vesselist" property="vessel" name="vessel" id="vessel" 
										object="loadinglist.vessel" form-name = "loadingWOListForm"></selectivity>


								</div>
							</div>	
							<div class="form-group">
								<label class="col-md-5 control-label">POL<span style="color: red;">*</span></label>
								<div class="col-md-7">
									<selectivity list="voyagePolList" id="pol"
										property="loadinglist.pol" name="pol" form-name = "loadingWOListForm"></selectivity>
								</div>

							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Voyage<span style="color: red;">*</span></label>
								<div class="col-md-7">
									<selectivity list="voyageList"
										property="loadinglist.voyage" name="voyage" id="voyage"
										object="voyage" form-name = "loadingWOListForm"></selectivity>
								</div>

							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">POD</label>
								<div class="col-md-7">
									<selectivity list="voyagePodList" id="pod"  form-name = "loadingWOListForm"
										property="loadinglist.pod" name="pod"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
					
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Customer</label>
								<div class="col-md-7">
									<selectivity list="customerList"  form-name = "loadingWOListForm"
										property="loadinglist.mlo" name="mlo"  id="mlo" ng-model="loadinglist.mlo"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
				</div>
				<center>
					<div class="row">
						<div class="col-md-12 ">
							<security:authorize access="hasRole('${form_code}_${view }')">
								<button class="btn btn-success" type="button"
									data-ng-click="getLoadingSearchList(loadingWOListForm,loadinglist)">
									<i class="fa "></i>View
								</button>
							</security:authorize>
						</div>
					</div>
				</center>
			</form>
		</div>

		<div class="panel panel-default panel-default-list"
			st-table="displayedCollection" st-safe-src="rowCollectionS">
			<%@include file="/views/layout/panel-header.jsp"%>
			<div class="panel-body float-left padding-0">
				<div class="table-responsive ">
					<br>
					<table class="table table-striped table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr>
								<th class="sorting width_10" st-sort="loadingID">LOADING ID</th>
								<th class="sorting width_10" st-sort="blNo">BL NO</th>
								<th class="sorting width_10" st-sort="sailingDate">SAILING DATE</th>
								<th class="sorting width_10" st-sort="vessel">VESSEL</th>
								<th class="sorting width_10" st-sort="voyage">VOYAGE</th>
								<th class="sorting width_5" st-sort="pol">POL</th>
								<th class="sorting width_5" st-sort="pod">POD</th>
								<th class="sorting width_10" st-sort="bookingID">BOOKING ID</th>
								<th class="sorting width_10" st-sort="mloname">CUST</th>
								<th class="sorting width_10">WO No</th>
								<th class="width_5">ACTION</th>
							</tr>

						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								data-ng-repeat="objLoadingSummary in displayedCollection">
								<td>{{objLoadingSummary.loadingID}}</td>
								<td>{{objLoadingSummary.blNo}}</td>
								<td>{{objLoadingSummary.sailingDate}}</td>
								<td>{{objLoadingSummary.vessel}}</td>
								<td>{{objLoadingSummary.voyage}}</td>
								<td>{{objLoadingSummary.pol}}</td>
								<td>{{objLoadingSummary.pod}}</td>
								<td>{{objLoadingSummary.bookingID}}</td>
								<td>{{objLoadingSummary.mloname}}</td>
								<td>
                   					<textarea rows="2" cols="4" class="form-control resize-vertical" name="workOrderout" ng-model="objLoadingSummary.workOrder"></textarea>
                   				</td>
                    			<td>
									<span data-toggle="tooltip" title="Save" class="text-right" style="margin-left: 10px;">
         								<i class="fa fa-floppy-o text-info-dker text" data-ng-click="update(objLoadingSummary,objLoadingSummary.loadingID)" ></i>
        							</span>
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
	</div>
</div>
