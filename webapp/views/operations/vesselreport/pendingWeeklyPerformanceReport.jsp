<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%-- <%@include file="/views/layout/panel-header-form.jsp"%> --%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>MIS</a></li>
				<li><a>Management</a></li>
				<li><a>Pending WPR</a></li>
			</ol>
		</div>
		<div class="panel-body">

			
			<form class="form-horizontal" name="ManageractualvoyageForm">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<fieldset>
							<div class="col-sm-6 col-md-6 col-lg-6">
								<div class="col-sm-3 col-md-3 col-lg-3 padding-both-side-2">
									<div class="form-group">
										<label class="col-md-2 control-label"> Year </label>
										<div class="col-md-8">
											<selectivity list="yearList" name="yearName"
												ng-model="manageractualvoyage.yearName"
												property="manageractualvoyage.yearName"></selectivity>
										</div>
									</div>
								</div>
								<div class="col-sm-3 col-md-3 col-lg-3 padding-both-side-2">
									<div class="form-group">
										<label class="col-md-3 control-label"> Week </label>
										<div class="col-md-8">
											<selectivity list="weekList"
												property="manageractualvoyage.weekName" name="weekName"
												ng-model="manageractualvoyage.weekName"></selectivity>
										</div>
									</div>
								</div>
								<div class="col-sm-3 col-md-3 col-lg-3 padding-both-side-2">
									<div class="form-group">
										<label class="col-md-3 control-label"> Type </label>
										<div class="col-md-8">
											<selectivity list="typeList"
												property="manageractualvoyage.listType" name="listType"
												ng-model="manageractualvoyage.listType"></selectivity>
										</div>
									</div>
								</div>
								
								<div class="col-sm-3 col-md-3 col-lg-3 padding-both-side-2">
									<fieldset>
										<button class="btn btn-success" type="button" tooltip="Assign"
											ng-click="showmanageractualvoyage('showList')">Show</button>
									</fieldset>
								</div>
							</div>
							
							   <div class="col-sm-6 col-md-6 col-lg-6"  ng-if="manageractualvoyage.listType=='D'" id="divLikId">
							   
							   	<div class="col-sm-3 col-md-3 col-lg-3 padding-both-side-2">
									<fieldset>
										<button class="btn btn-primary" type="button" id="exportXl"
						           ng-click="excelReport()">Export Excel</button>
									</fieldset>
								</div>
							
							
								</div>
							<br>
								<div class="col-sm-6 col-md-6 col-lg-6"  ng-if="manageractualvoyage.listType=='D'" id="divLikId">
							   
							   	<div class="col-sm-3 col-md-3 col-lg-3 padding-both-side-2">
									<fieldset>
										<button class="btn btn-primary" type="button" id="exportXl" ng-if="userDetails.userId =='M001'||userDetails.userId =='E046'||userDetails.userId =='E1060'"
						           ng-click="excelReportOpr()" style="background-color: #ffb7c5;border-color: #00cdc9;">Export Excel(Operations)</button>
									</fieldset>
								</div>
							
							
								</div>
								
								
								
								
							<br> <hr>
								<div class="col-sm-12 col-md-12 col-lg-12">
								
								<div class="col-sm-3 col-md-3 col-lg-3 padding-both-side-2" style="margin-left: -2%;">
									<div class="form-group">
										<label class="col-md-3 control-label"> Vessel  </label>
										<div class="col-md-5" style="margin-left: -8%;">
											<selectivity list="vesselList"
												property="manageractualvoyage.vessel" name="vessel"
												ng-model="manageractualvoyage.vessel"></selectivity>
										</div>
									</div>
								</div>
								<div class="col-sm-3 col-md-3 col-lg-3 padding-both-side-2" style="margin-left: -11%;">
									<div class="form-group">
										<label class="col-md-3 control-label"> Voyage  </label>
										<div class="col-md-5" style="margin-left: -7%;">
											<selectivity list="voyageList"
												property="manageractualvoyage.voyage" name="voyage"
												ng-model="manageractualvoyage.voyage"></selectivity>
										</div>
									</div>
								</div>
								</div>
								
								
						</fieldset>
					</div>
		    	</div>
				</div>
		
			<br> <br> <br>
			<div class="panel panel-default panel-default-list"
				st-table="voyageDetails" st-safe-src="rowvoyagecomDetails">

				<div class="panel-body float-left padding-0">
					<div class="table-responsive ">
						<table class="table table-striped table-hover dataTable no-footer">
							<thead class="dataTables-Main-Head">
								<tr>
									<th class="width_5">S.No</th>
									<!-- <th class="width_10  text-center">Wk Nos</th> -->
									<th class="width_5 text-center">Year</th>
									<th class="width_5 text-center">Week</th>
									<th class="width_15 text-center">Voyage</th>
									<!-- 	<th class="width_15 text-center">Commencment Date</th>
									<th class="width_15 text-center">Completion Date</th> -->
									<th class="width_15 text-center">Sector</th>
									<th class="width_15 text-center">3rd party/MARSALINER</th>
									<!-- <th class="width_15 text-center">Activity</th> -->
									<!-- <th class="width_15 text-center">Vessel Operator</th>
									<th class="width_15 text-center">Voyage Created PIC Name</th> -->

									<th class="width_15 text-center">JV Accounting Person -
										VANDHANA</th>
									<th class="width_15 text-center">JV Accounting Person -
										MRUDULA</th>
									<th class="width_15 text-center">BILLING Person - VINAY</th>

									<th class="width_15 text-center">WPR Accounting Person -
										GIREESH</th>
									<!-- <th class="width_15 text-center">Revenue</th>
									<th class="width_15 text-center">Cost</th>
	                                <th class="width_15 text-center">P&L</th> -->
									<th class="width_15 text-center">Status</th>
									<th class="width_15 text-center">Action</th>

								</tr>
							</thead>
							<tbody class="dataTables-Main-Body">
								<tr ng-repeat="voyageDetail in voyageDetails">
									<td class="width_5 text-center">{{$index+1}}</td>
									<!-- <td class="width_10 text-center">{{voyageDetail.weekdays}}</td> -->
									
									<td class="width_5 text-center">{{voyageDetail.yearName}}</td>
									<td class="width_5 text-center">{{voyageDetail.weekName}}</td>

									<td class="text-left">{{voyageDetail.voyageId}}</td>
									<!-- <td class="text-left">{{voyageDetail.actualStartDate}}</td>
									<td class="text-left">{{voyageDetail.actualEndDate}}</td> -->
									<td class="text-left">{{voyageDetail.sectorName}}</td>
									<td class="text-left">{{voyageDetail.thirdpartyName}}</td>
									<!--<td class="text-left">{{voyageDetail.activityType}}</td>
									<td class="text-left">{{voyageDetail.vesselOptr}}</td>
									<td class="text-left">{{voyageDetail.createdBy}}</td> -->
									<td class="text-left">{{voyageDetail.status2}}</td>
									<td class="text-left">{{voyageDetail.status3}}</td>
									<!-- 								 <td class="text-left">{{voyageDetail.status4}}</td> -->
									<td class="text-left">{{voyageDetail.status5}}</td>
									<td class="text-left">{{voyageDetail.status1}}</td>

									<!-- <td class="text-left">{{voyageDetail.revenue}}</td>
									<td class="text-left">{{voyageDetail.cost}}</td>
									<td class="text-left">{{voyageDetail.pandl}}</td> -->
									
									<td class="text-left">{{voyageDetail.pendingWprStatus}}</td>

									<td class=" td-actions text-center">
									<span>
											<i class="fa fa-eye  text"
											data-ng-click="viewPendingWeekReport(voyageDetail)"></i>
									</span>
									<security:authorize access="hasRole('F3650_${unlock}')">
										<span data-toggle="tooltip" title="Unlock" class="text-right" style="margin-left: 20%;" ng-if="voyageDetail.pendingWprStatus != 'Pending'"> 
										<i class="fa fa-unlock" data-ng-click="unlockRow(voyageDetail)"
											style="color: orange;"></i>
										</span>
									</security:authorize>
								</td>
							</tbody>
						</table>
					</div>
					<footer class="panel-footer panel-footer-list" style="padding-left: 400px;">
						<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
					</footer>
				</div>
			</div>
		</div>
	</div>
</div>
<script type="text/ng-template" id="remarks_popup">  
  <div class="wrapper-md">
    <div class="panel-body padding-1 padding-top-0">
      <div class="row">
        <legend style="text-align: center; margin-top: 7px">Unlock Remarks</legend>
          <form name="popupForm" ng-submit="popupForm.$valid && popupConfirm()">
            <div class="col-12 control-label">
              <textarea class="ng-pristine ng-untouched ng-valid" data-ng-model="popupReason" rows="5" name="reason" placeholder='Reason' style="width: 100%;" required></textarea>
              <div ng-show="popupForm.reason.$error.required && popupForm.$submitted" class="text-danger">Reason is required.</div>
            </div>
            <div class="row">
              <div class="col-md-12" style="display: flex;justify-content: center;">
                <span>
                  <button class="btn btn-success btn-m" type="submit">Confirm</button>
                </span>
                <span>
                  <button class="btn btn-danger" type="button" ng-click="popupCancel()" style="margin-left: 5%;">Close</button>
                </span>
              </div>
            </div>
         </form>
      </div>
    </div>
  </div>
</script>
