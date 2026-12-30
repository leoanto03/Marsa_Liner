<style>
/* .table {
	height: 400px;
} */

#sticky{
 position: sticky;
    top: 0px;
}
</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Operation</a></li>
				<li><a x-ui-sref="app.operations.loading">Loading</a></li>
				<li><a x-ui-sref="app.operations.loading.loadingsummary">Loading
						Summary</a></li>
			</ol>
		</div>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" name="loadingSummaryListForm">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Vessel</label>
								<div class="col-md-7">
									<selectivity list="vesselist" property="vessel" name="vessel"
										object="loadingSummarylist.vessel"></selectivity>


								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Slot A/c</label>
								<div class="col-md-7">
									<selectivity list="slotList" property="loadingSummarylist.slot"
										name="slot"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Voyage</label>
								<div class="col-md-7">
									<selectivity list="voyageList"
										property="loadingSummarylist.voyage" name="voyage"
										object="voyage"></selectivity>
								</div>

							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Stack</label>
								<div class="col-md-7">
									<selectivity list="stackList"
										property="loadingSummarylist.stack" name="stack"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
					
					
					
					
					
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">POL</label>
								<div class="col-md-7">
									<selectivity list="voyagePolList"
										property="loadingSummarylist.pol" name="pol"></selectivity>
								</div>

							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Customer</label>
								<div class="col-md-7">
									<selectivity list="customerList"
										property="loadingSummarylist.mloName" name="mloName"  id="mloName_id" ng-model="loadingSummarylist.mloName"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
					
					
					
					<!-- <div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">POL</label>
								<div class="col-md-7">
									
									<selectivity list="voyagePolList"
										property="loadingSummarylist.pol" name="pol"></selectivity>
								</div>
								
						
								 
		 <div class="form-group">
        <label class="col-md-5 control-label">Customer</label>
        <div class="col-md-7">
         
            <selectivity list="customerList" property="loadingSummarylist.mloName" id="mloName_id" ng-model="loadingSummarylist.mloName"></selectivity>
        
         
        </div>
       </div>   
								
							</div>
						</fieldset>
					</div> -->
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">POD</label>
								<div class="col-md-7">
									<selectivity list="voyagePodList"
										property="loadingSummarylist.pod" name="pod"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
				</div>
				<div class="pull-right">
					<div class="row">
						<div class="col-md-12 ">
							<security:authorize access="hasRole('${form_code}_${add}')">
								<button class="btn btn-success" type="button" 
									data-ng-click="loadingSummaryMethdCall(loadingSummarylist,'AddView')">
									<i class="fa">Add</i>
								</button>
							</security:authorize>
							<security:authorize access="hasRole('${form_code}_${modify}')">
								<button class="btn btn-success" type="button"
									data-ng-click="loadingSummaryMethdCall(loadingSummarylist,'ModifyView')">
									<i class="fa "></i> Modify
								</button>
							</security:authorize>
							<security:authorize access="hasRole('${form_code}_${delete}')">
								<button class="btn btn-danger" type="button"
									data-ng-click="loadingSummaryMethdCall(loadingSummarylist,'DeleteView')">
									<i class="fa "></i> Delete
								</button>
							</security:authorize>
							<security:authorize access="hasRole('${form_code}_${approve}')">
								<button class="btn btn-info" type="button"
									data-ng-click="loadingSummaryMethdCall(loadingSummarylist,'ApproveView')">
									<i class="fa "></i> Approve
								</button>
							</security:authorize>
							<security:authorize access="hasRole('${form_code}_${unlock}')">
								<button class="btn btn-success" type="button"
									data-ng-click="loadingSummaryMethdCall(loadingSummarylist,'unlockView')">
									<i class="fa "></i> Unlock
								</button>
							</security:authorize>
							<security:authorize
								access="hasRole('${form_code}_${add_update}')">
								<!-- ng-click="unlockViewLoadingSummary(loadingSummarylist)"  data-ui-sref="app.operations.loading.loadingsummaryAdd({ vessel: vessel })"-->
								<button class="btn btn-primary" type="button"
									data-ng-click="loadingSummaryMethdCall(loadingSummarylist,'AdminView')">
									<i class="fa "></i> Admin Add
								</button>
							</security:authorize>
							<security:authorize
								access="hasRole('${form_code}_${admin_unlock}')">
								<button class="btn btn-primary" type="button"
									data-ng-click="loadingSummaryMethdCall(loadingSummarylist,'AdminUnlock')">
									<i class="fa "></i> Admin Unlock
								</button>
							</security:authorize>
							<security:authorize
								access="hasRole('${form_code}_${admin_add_update}')">
								<button class="btn btn-primary" type="button"
									data-ng-click="loadingSummaryMethdCall(loadingSummarylist,'AdminUnlockApprove')">
									<i class="fa "></i> Admin Unlock Approve
								</button>
							</security:authorize>
							<security:authorize
								access="hasRole('${form_code}_${admin_unlock }')">
								<button class="btn btn-primary" type="button"
									data-ng-click="loadingSummaryMethdCall(loadingSummarylist,'AdminUnlockView')">
									<i class="fa "></i> Admin Remove
								</button>
							</security:authorize>
							<security:authorize access="hasRole('${form_code}_${advice }')">
								<button class="btn btn-info" type="button"
									data-ng-click="loadingSummaryMethdCall(loadingSummarylist,'correctionAdvice')">
									<i class="fa "></i>Request For Correction
								</button>
							</security:authorize>
							<security:authorize
								access="hasRole('${form_code}_${correction_approve }')">
								<button class="btn btn-info" type="button"
								data-ng-click="loadingSummaryMethdCall(loadingSummarylist,'cA')">
								 	<!-- data-ng-click="loadCorrectionApproveDetails(loadingSummarylist)"> -->
								 	
									
									<i class="fa "></i>Correction Approve
								</button>
							</security:authorize>
							<%-- <security:authorize
								access="hasRole('${form_code}_${correction_approve }')">
								<button class="btn btn-info" type="button"
								  data-ng-click="loadingSummaryMethdCall(loadingSummarylist,'cApproval')"> 
									
									<i class="fa "></i>CA Approval
								</button>
							</security:authorize> --%>
							<security:authorize access="hasRole('${form_code}_${view }')">
								<button class="btn btn-success" type="button"
									data-ng-click="loadingSummaryMethdCall(loadingSummarylist,'FinalView')">
									<i class="fa "></i>View
								</button>
							</security:authorize>
							<security:authorize
								access="hasRole('${form_code}_${admin_add_update}')">
								<button class="btn btn-primary" type="button"
									data-ng-click="loadAdminApproveDetails(loadingSummarylist)">
									<i class="fa "></i> Admin Approve
								</button>
							</security:authorize>
							<security:authorize
								access="hasRole('${form_code}_${admin_delete}')">
								<button class="btn btn-info" type="button"
									data-ng-click="loadingSummaryMethdCall(loadingSummarylist,'adminDelete')">
									<i class="fa "></i>Admin Delete
								</button>
							</security:authorize>
							<security:authorize access="hasRole('${form_code}_${invoice_alloc}')">
								<button class="btn btn-success" type="button" style="margin-top: 0.2%;background-color: darkmagenta !important;"
									data-ng-click="loadingSummaryMethdCall(loadingSummarylist,'AddNilView')">
									<i class="fa">NIL Loading</i>
								</button>
							</security:authorize>
							<security:authorize
								access="hasRole('${form_code}_${correction_approve }')">
								<span class="padding-left-10"> <a
									class="btn btn-success btn-sm"
									data-ng-click="helpVideo('Admin_Approval','Loading Summary Help')">Help
										video</a>
								</span>
							</security:authorize>
							<security:authorize access="hasRole('${form_code}_${add}')">
								<span class="padding-left-10"> <a
									class="btn btn-success btn-sm"
									data-ng-click="helpVideo('Loading_Summary','Loading Summary Help')">Help
										video</a>
								</span>
							</security:authorize>
							<%-- <security:authorize access="hasRole('${form_code}_${upload}')">
								<button class="btn btn-danger" type="button"
									style="background-color: blueviolet; border-color: blueviolet;"
									data-ng-click="fileUpload()">Upload</button>
							</security:authorize> --%>
						</div>
					</div>
				</div>
				<div class="col-md-12">
					<div class="col-md-6"
						style="font-size: 14px; padding: 0; color: red;">
						<span>*For DPA conversion with multi stack do not add
							loadings again through Loading summary</span><br>
						<security:authorize access="hasRole('${form_code}_${advice }')">
							<span>*Approved Records will be shown in Request For
								Correction</span>
							<br>
						</security:authorize>
						<security:authorize
							access="hasRole('${form_code}_${correction_approve }')">
							<span>*Only Correction Requested Records will be shown in
								"Correction Approve" Screen</span>
							<br>
						</security:authorize>

					</div>
				</div>
			</form>
		</div>

		<div class="panel panel-default panel-default-list"
			st-table="displayedCollection" st-safe-src="rowCollectionS">
			<%@include file="/views/layout/panel-header.jsp"%>
			<div class="panel-body float-left padding-0">
				<div class="table-responsive ">
					<br>
					<div style="width: 100%;height: 400px;overflow: auto;">
					<table class="table table-striped table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr  id="sticky">
								<th class="width_1" id="sticky"><label class="i-checks m-b-none">
										<input type="checkbox" name="post[]"> <i></i>
								</label></th>
								<th class="sorting width_10" st-sort="loadingId" id="sticky">LOADING ID</th>
								<th class="sorting width_10" st-sort="sailingDate" id="sticky">SAILING
									DATE</th>
								<th class="sorting width_5" st-sort="pol">POL</th>
								<th class="sorting width_5" st-sort="pod">POD</th>
								<th class="sorting width_10" st-sort="voyage">VOYAGE</th>
								<th class="sorting width_10" st-sort="vessel">VESSEL</th>
								<th class="sorting width_10" st-sort="bookDetailId">BOOKING
									ID</th>
								<th class="sorting width_10" st-sort="mloName">CUST</th>
								<th class="sorting width_10" st-sort="dtlSLOT">Slot</th>

								<!-- <th class="width_5">ACTION</th> -->
							</tr>

						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								data-ng-repeat="objLoadingSummary in displayedCollection">
								<td class=""><label class="i-checks m-b-none"> <input
										type="checkbox" name="post[]"> <i></i>
								</label></td>
								<td><span data-ng-if="objLoadingSummary.urIsView=='t'">
										<a class="tool-tip-span font-blue"
										data-ng-click="singleRowPrint(objLoadingSummary.loadingId)">{{objLoadingSummary.loadingId}}</a>
								</span> <span data-ng-if="objLoadingSummary.urIsView=='f'"> <a
										class="tool-tip-span font-blue"
										data-ng-click="singleRowPrint(objLoadingSummary.loadingId)">{{objLoadingSummary.loadingId}}</a>
								</span></td>
								<td>{{objLoadingSummary.sailingDate}}</td>
								<td>{{objLoadingSummary.pol}}</td>
								<td>{{objLoadingSummary.pod}}</td>
								<td>{{objLoadingSummary.voyage}}</td>
								<td>{{objLoadingSummary.vessel}}</td>
								<td>{{objLoadingSummary.bookDetailId}}</td>
								<td>{{objLoadingSummary.mloName}}</td>
								<td>{{objLoadingSummary.slotName}}</td>
								<%-- <td class="td-actions text-center"><security:authorize
										access="hasRole('${form_code}_${modify }')">
										<span data-ng-if="objLoadingSummary.urIsEdit=='t'"> <i
											class="fa  fa-pencil text-success text"
											data-ng-click="editLoadingSummaryRow(objLoadingSummary.loadingId,objLoadingSummary.voyage,objLoadingSummary.vessel)"></i>
										</span>
									</security:authorize> <security:authorize
										access="hasRole('${form_code}_${delete }')">
										<span data-ng-if="objLoadingSummary.urIsDelete=='t'"> <i
											class="fa fa-trash-o text-danger-dker text"
											data-ng-click="deleteRowLoadingSummary(objLoadingSummary.loadingId,objLoadingSummary.bookDetailId,$index)"></i>
										</span>
									</security:authorize></td> --%>
							</tr>
						</tbody>
					</table>
					</div>
				</div>
				<footer class="panel-footer">
					 <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
				</footer>
			</div>
		</div>
	</div>
</div>
<script type="text/ng-template" id="myModalContentl">
<div class="modal-header"></div>
<div class="row">
<div class="col-lg-12">
		<div class="form-group">
<h4 class="padding-left-10">{{errorName}}</h4>
		</div>
</div>
</div>
<div class="modal-footer">
	<button class="btn btn-warning" ng-click="closeErrorDialog()">Close</button>
</div>
</div>
</div>
</script>
<script type="text/ng-template" id="fileModal">
 <div class="modal-header"> File Upload</div>
  <div class="row">
   <div class="col-lg-12">
    <div class="col-lg-12">
     <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFile(this)"  
	accept=".xls,.xlsx" />
    </div>
   </div> 
  </div>
  <div class="modal-footer">
   <a href="assets/docs/Loading_summary.xls" class="control-label">Download sample excel file</a>
   <button class="btn btn-info" type="button" ng-click="uploadLoadingSummary()">OK</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  </div>
 </script>