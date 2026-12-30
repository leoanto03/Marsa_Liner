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
									<selectivity list="vesselList" property="bookingrequest.vessel"
										ng-model="bookingrequest.vessel" name="vessel"></selectivity>


								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Voyage</label>
								<div class="col-md-7">
									<selectivity list="voyageList" property="bookingrequest.voyage"
										ng-model="bookingrequest.voyage" name="voyage"></selectivity>
								</div>

							</div>

						</fieldset>
					</div>


				</div>
				<div class="row book-widget-row "> 
					<div class="row">
                      <div class="col-md-6 pull-left">        
                           <span class ="padding-left-10">
                        <a class="btn btn-success btn-sm" data-ng-click="helpVideo('Transhipment_Booking_Request','Transhipment Booking Request Help')">Help video</a>           
                         </span>
                      </div>
						<div class="col-md-6 pull-right">
						 
							<security:authorize access="hasRole('${form_code}_${search}')">
								<button class="btn btn-success" type="button"
									style="background-color: #83adf2; border-color: #83adf2;"
									ng-click="search()">
									<i class="fa "></i> Search
								</button>
							</security:authorize>
							
							<security:authorize access="hasRole('${form_code}_${search}')">
								<button class="btn btn-info" type="button"									
									ng-click="reset()">
									<i class="fa refersh"></i> Reset
								</button>
							</security:authorize>
							
							
						<%-- 	<security:authorize access="hasRole('${form_code}_${delete}')">
								<button class="btn btn-danger" type="button"
									style="background-color: #ec6157; border-color: #ec6157;"
									ng-click="deleteAssignvoyage()">

									<i class="fa "></i> Delete T/S Assigned Voyage
								</button>
							</security:authorize> --%>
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
								<th class="width_1"><label class="i-checks m-b-none">
										<input type="checkbox" name="post[]"> <i></i>
								</label></th>
								<th class="sorting" st-sort="bookingRequestNo">REQ. ID</th>
								<th class="sorting" st-sort="bookingDetailId">REQ. DTL ID</th>
								<th class="sorting" st-sort="vesselId">VESSEL</th>
								<th class="sorting" st-sort="voyageNo">VOYAGE</th>
<!-- 								<th class="sorting" st-sort="pol">POL</th> -->
<!-- 								<th class="sorting" st-sort="pot">POT</th> -->
<!-- 								<th class="sorting" st-sort="fpod">FPOD</th> -->
<!-- 								<th class="sorting" st-sort="mloname">CUST</th> -->
								<th class="text-center">ACTION</th>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="objItem in displayedCollection">
								<td class=""><label class="i-checks m-b-none"> <input
										type="checkbox" name="post[]"> <i></i>
								</label></td>
								<td>{{objItem.bookingRequestNo}}</td>
								<td>{{objItem.bookingDetailId}}</td>
								<td>{{objItem.vesselId}}</td>
								<td>{{objItem.voyageNo}}</td>
<!-- 								<td>{{objItem.pol}}</td> -->
<!-- 								<td>{{objItem.pot}}</td> -->
<!-- 								<td>{{objItem.fpod}}</td> -->
<!-- 								<td>{{objItem.mloname}}</td> -->
								<td class="td-actions text-center"><security:authorize
										access="hasRole('${form_code}_${modify}')">
										<span> <i class="fa  fa-pencil text-success text"
											data-ng-click="edit(objItem.bookingRequestNo)"></i>
										</span>
									</security:authorize> <security:authorize access="hasRole('${form_code}_${delete}')">
										<span> <i class="fa fa-trash-o text-danger-dker text"
											data-ng-click="deleteRow(objItem.bookingDetailId,$index)"></i>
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
<script type="text/ng-template" id="transhipmentBkRequestHelpModal">
<div class="modal-header"> Transhipment Request Help </div>
<div class="row">
<div class="width_94 m-n-auto">
 	<!--<video src="feederhelpvideos/TBR_Final.mp4" width="950" height="500" controls></video>-->
	<iframe title='YouTube video player' class='booking-request-video-player' type='text/html'
        width='950' height='500' src='feederhelpvideos/TBR_Final.mp4'
        type='application/x-shockwave-flash' allowscriptaccess='always' allowfullscreen='true' frameborder='0' align="center"></iframe>
</div>
</div>
<div class="modal-footer">
	<button class="btn btn-danger" ng-click="closeHelpDialog()">Close</button>
</div>
</script>

<script type="text/ng-template" id="algorithmModal">
<div class="modal-header"> Transhipment Booking Request Algorithm </div>
<div class="row">
<div class="width_60 m-n-auto">
	<iframe title='Transhipment Booking Request Algorithm' class='' 
        width='625' height='500' src='assets/algorithm_Docs/Transshipment_Booking_Request_Algorithm.pdf'
         allowfullscreen='true' frameborder='0' align="center"></iframe>
</div>
</div>
<div class="modal-footer">
	<button class="btn btn-danger" ng-click="closeHelpDialog()">Close</button>
</div>
</script>
