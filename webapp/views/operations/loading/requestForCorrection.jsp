<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style>
.table>tbody>tr>td, .table>tfoot>tr>td {
	padding: 4px 12px;
	font-size: 14px;
	vertical-align: middle;
}

.table>thead>tr>th {
	padding: 0px 14px 0px 14px;
	font-size: 12px;
}
/*  .tempColor>th {
  background: #4caf50 !important;
}	 */
.tempColor>th {
	padding: 0px 14px 0px 14px !important;
	font-size: 12px !important;
	background: #42a5f5 !important;
	vertical-align: bottom !important;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Operation</a></li>
				<li><a x-ui-sref="app.operations.loading">Report</a></li>
				<li><a x-ui-sref="app.operations.loading.loadingsummary">Loading
						Summary Correction</a></li>
			</ol>
		</div>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="wrapper-md">
			<div class="panel panel-default panel-default-form">
				<div class="panel-body">
					<form name="summaryObjensesForm" class="form-horizontal">
						<div class="row">
							<div class="col-xs-4 col-md-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-4 control-label">Vessel</label>
										<div class="col-md-7">
											<selectivity list="defaultvesselist"
												property="loadingSummary.vesselId" id="vesselId"></selectivity>

										</div>
									</div>
								</fieldset>
							</div>
							<div class="col-xs-4 col-md-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-4 control-label">Voyage</label>
										<div class="col-md-7">
											<selectivity list="voyageList"
												property="loadingSummary.voyageNo" name="voyage"
												data-ng-model="loadingSummary.voyageNo" object="voyage"></selectivity>
										</div>

									</div>
								</fieldset>
							</div>
							<div class="col-xs-4 col-md-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-4 control-label">POL</label>
										<div class="col-md-7">
											<selectivity list="polList" property="loadingSummary.pol"
												name="pol"></selectivity>
										</div>
									</div>
								</fieldset>
							</div>
						</div>
						<div class="row">
							<div class="col-xs-4 col-md-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-4 control-label">POD</label>
										<div class="col-md-7">
											<selectivity list="podList" property="loadingSummary.pod"
												name="pod"></selectivity>
										</div>
									</div>
								</fieldset>
							</div>
							<div class="col-xs-4 col-md-4">
								<fieldset>
									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-4">From
											Date </label>
										<div class="col-md-7">
											<ng-bs3-datepicker data-ng-model="loadingSummary.fromDate"
												date-format="DD/MM/YYYY" id="sch_start_date" />
										</div>
									</div>
								</fieldset>
							</div>
							<div class="col-xs-4 col-md-4">
								<fieldset>
									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-4">To
											Date </label>
										<div class="col-md-7">
											<ng-bs3-datepicker data-ng-model="loadingSummary.toDate"
												date-format="DD/MM/YYYY" id="sch_start_date" />
										</div>
									</div>
								</fieldset>
							</div>
						</div>
						<div class="row">
							<div class="col-xs-4 col-md-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-4 control-label"> Status </label>
										<div class="col-md-7">
											<select class="form-control"
												data-ng-model="loadingSummary.status">
												<option value="B">All</option>
												<option value="A">Correction Approved</option>
												<option value="R">Correction Rejected</option>
												<option value="W">Correction Requested</option>
												<option value="PA">Department Approved</option>
											</select>
										</div>
									</div>
								</fieldset>
							</div>
							<div class="col-xs-4 col-md-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-4 control-label">HUB</label>
										<div class="col-md-7">
											<selectivity list="companyList"
												property="loadingSummary.companyCode" name="companyCode"></selectivity>
										</div>
									</div>
								</fieldset>
							</div>
							<div class="col-xs-4 col-md-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-4 control-label">Correction Id</label>
										<div class="col-md-7">
											<input type="text" id="correctionId" class="form-control input-sm"
												ng-model="loadingSummary.correctionId" name="correctionId">
										</div>
									</div>
								</fieldset>
							</div>
							<div class="col-xs-4 col-md-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-4 control-label">Request By Dept.</label>
										<div class="col-md-7">
											<selectivity list="deptList"
												property="loadingSummary.crDeptId" name="crDeptId"></selectivity>
										</div>
									</div>
								</fieldset>
							</div>
							
							<div class="col-xs-4 col-md-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-4 control-label">CA Dept.</label>
										<div class="col-md-7">
											<selectivity list="deptList"
												property="loadingSummary.caDeptId" name="caDeptId"></selectivity>
										</div>
									</div>
								</fieldset>
							</div>

						</div>
					</form>
					<div class="form-actions">
						<div class="row">
							<div class="col-md-12 ">
								<security:authorize access="hasRole('${form_code}_${search}')">
									<button class="btn btn-success" type="button"
										ng-click="requestForCorrection(loadingSummary)">
										<i class="fa fa-search"> </i> View Report
									</button>
								</security:authorize>
								<security:authorize access="hasRole('${form_code}_${export}')">
									<button id="exportDtlxl" class="btn btn-primary"
										data-ng-if="correction.length > 0"
										data-ng-click="excelDetail();" type="button">
										<i class="fa fa-print"></i> Export Excel
									</button>
								</security:authorize>
								<security:authorize access="hasRole('${form_code}_${export}')">
									<button id="exportXl" class="btn btn-primary"
										data-ng-if="correction.length > 0" data-ng-click="excel();"
										type="button">
										<i class="fa fa-print"></i> Export Excel Detailed
									</button>
								</security:authorize>
							</div>
						</div>
					</div>
				</div>
				<div class="panel-body">
					<div class="wrapper-md">
						<div class="panel panel-default panel-default-list"
							st-table="displayedCollection" st-safe-src="correction">
							<div class="panel-body padding-0">
								<div class="table-responsive ">
									<br>
									<table
										class="table table-striped table-hover dataTable no-footer">
										<thead class="dataTables-Main-Head">
											<tr>
												<th></th>
												<th class="width_1 text-center">S.No</th>
												<th class="width_7 text-center">Correction Id</th>
												<th class="width_7 text-center">Loading Id</th>
												<th class="width_7 text-center">Invoice No</th>
												<th class="width_7 text-center">Vessel</th>
												<th class="width_15 text-center">Voyage</th>
												<th class="width_7 text-center">MLO</th>
												<th class="width_7 text-center">POL</th>
												<th class="width_7 text-center">POD</th>
												<th class="width_7 text-center">FPOD</th>
												<th class="width_7 text-center">Slot</th>
												<th class="width_7 text-center">Sub SLot</th>
												<th class="width_7 text-center">Stack</th>
												<th class="width_7 text-center">Sailing Date</th>
												<th class="width_1 text-center">M20</th>
												<th class="width_1 text-center">M40</th>
												<th class="width_1 text-center">M45</th>
												<th class="width_1 text-center">D20</th>
												<th class="width_1 text-center">D40</th>
												<th class="width_1 text-center">D45</th>
												<th class="width_1 text-center">R20</th>
												<th class="width_1 text-center">R40</th>
												<th class="width_1 text-center">OOG20</th>
												<th class="width_1 text-center">OOG40</th>
												<th class="width_1 text-center">RI20</th>
												<th class="width_1 text-center">RI40</th>
												<th class="width_1 text-center">TOT</th>
												<th class="width_1 text-center">MH40</th>
												<th class="width_1 text-center">DH40</th>
												<th class="width_1 text-center">RH40</th>
												<th class="width_1 text-center">DI20</th>
												<th class="width_1 text-center">DI40</th>
												<th class="width_1 text-center">DI45</th>
												<th class="width_1 text-center">MI20</th>
												<th class="width_1 text-center">MI40</th>
												<th class="width_1 text-center">ODO20</th>
												<th class="width_1 text-center">ODO40</th>
												<th class="width_1 text-center">OOGI20</th>
												<th class="width_1 text-center">OOGI40</th>
												<th class="width_1 text-center">FLEXI-20</th>
												<th class="width_1 text-center">FLEXI-40</th>
												<th class="width_1 text-center">IMCO-20</th>
												<th class="width_1 text-center">IMCO-40</th>
												<th class="width_1 text-center">OOG SL</th>
												<th class="width_7 text-center">Wo No</th>
												<th class="width_7 text-center">Special</th>
												<th class="width_7 text-center">Shipment</th>
												<th class="width_7 text-center">Billing Terms</th>
												<th class="width_7 text-center">Requested by</th>
												<th class="width_7 text-center">Requested Date</th>
												<th class="width_7 text-center">Status</th>
												<th class="width_7 text-center">Approved/Rejected by</th>
												<th class="width_7 text-center">Approved/Rejected Date</th>
												<th class="width_7 text-center">Request By Dept.</th>
												<th class="width_7 text-center">CA Dept.</th>
												<th class="width_7 text-center">Attachments</th>
												<security:authorize access="hasRole('${form_code}_${send_mail}')">
													<th class="width_7 text-center">Action</th>
												</security:authorize>
											</tr>
										</thead>
										<tbody class="dataTables-Main-Body"
											data-ng-class="$index % 2 == 0? 'even' : 'odd'"
											data-ng-repeat="objCorrection in displayedCollection">
											<tr style="background: #B6C6CA;">
												<td><span
													data-ng-if="objCorrection.subCorrectionReqList.length > 0"><i
														data-ng-class="!objCorrection.isSubList ? 'glyphicon glyphicon-plus' : 'glyphicon glyphicon-minus' "
														data-ng-click="loadSubList($index)"></i></span></td>
												<td class="sorting">{{$index+1}}</td>
												<td class="sorting">{{objCorrection.correctionId}}</td>
												<td class="sorting">{{objCorrection.loadingId}}</td>
												<td class="sorting">{{objCorrection.correctionInv}}</td>
												<td class="sorting">{{objCorrection.vessel}}</td>
												<td class="w-s-no">{{objCorrection.voyage}}</td>
												<td class="w-s-no">{{objCorrection.mlo}}</td>
												<td class="w-s-no">{{objCorrection.pol}}</td>
												<td class="w-s-no">{{objCorrection.pod}}</td>
												<td class="sorting">{{objCorrection.fpod}}</td>
												<td class="sorting">{{objCorrection.slotName}}</td>
												<td class="sorting">{{objCorrection.subSlot}}</td>
												<td class="sorting">{{objCorrection.stack}}</td>
												<td class="sorting">{{objCorrection.sailingDate}}</td>
												<td class="sorting">{{objCorrection.m20}}</td>
												<td class="sorting">{{objCorrection.m40}}</td>
												<td class="sorting">{{objCorrection.m45}}</td>
												<td class="sorting">{{objCorrection.d20}}</td>
												<td class="sorting">{{objCorrection.d40}}</td>
												<td class="sorting">{{objCorrection.d45}}</td>
												<td class="sorting">{{objCorrection.r20}}</td>
												<td class="sorting">{{objCorrection.r40}}</td>
												<td class="sorting">{{objCorrection.oog20}}</td>
												<td class="sorting">{{objCorrection.oog40}}</td>
												<td class="sorting">{{objCorrection.rI20}}</td>
												<td class="sorting">{{objCorrection.rI40}}</td>
												<td class="sorting">{{objCorrection.totalTeus}}</td>
												<td class="sorting">{{objCorrection.mH40}}</td>
												<td class="sorting">{{objCorrection.dh40}}</td>
												<td class="sorting">{{objCorrection.rH40}}</td>
												<td class="sorting">{{objCorrection.dI20}}</td>
												<td class="sorting">{{objCorrection.dI40}}</td>
												<td class="sorting">{{objCorrection.dI45}}</td>
												<td class="sorting">{{objCorrection.mI20}}</td>
												<td class="sorting">{{objCorrection.mI40}}</td>
												<td class="sorting">{{objCorrection.odo20}}</td>
												<td class="sorting">{{objCorrection.odo40}}</td>
												<td class="sorting">{{objCorrection.oogi20}}</td>
												<td class="sorting">{{objCorrection.oogi40}}</td>
												<td class="sorting">{{objCorrection.flexi20}}</td>
												<td class="sorting">{{objCorrection.flexi40}}</td>
												<td class="sorting">{{objCorrection.im20}}</td>
												<td class="sorting">{{objCorrection.im40}}</td>
												<td class="sorting">{{objCorrection.oogslotLoss}}</td>
												<td class="sorting">{{objCorrection.woNumber}}</td>
												<td class="sorting">{{objCorrection.special}}</td>
												<td class="sorting">{{objCorrection.shipment}}</td>
												<td class="sorting">{{objCorrection.billingTerms}}</td>
												<td class="sorting">{{objCorrection.createdBy}}</td>
												<td class="sorting">{{objCorrection.createdDate}}</td>
												<td class="sorting">{{objCorrection.status}}</td>
												<td class="sorting">{{objCorrection.operatedBy}}</td>
												<td class="sorting">{{objCorrection.operatedDt}}</td>
												<td class="sorting">{{objCorrection.department}}</td>
												<td class="sorting">{{objCorrection.reqdepartment}}</td>
												<td>
		                    	<div class="" ng-repeat="(tIndex, files) in objCorrection.filelist">
								<a id="tbnewExport{{tIndex}}" style="display: none"
											href="quotationfilePath/{{files.filepath}}/{{files.filename}}"
											download="{{files.filename}}"></a>
											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex,'quotationfilePath',files.filepath,files.filename)" style="color:green">{{files.filename}}</a>
								</div>
							</td>
												<security:authorize access="hasRole('${form_code}_${send_mail}')">
													<td class="sorting">
							    						<span data-ng-if="objCorrection.status != null && objCorrection.status=='Approved'">
							    							<i class="icon-envelope red" title="Email" data-ng-click="clickMail(objCorrection.correctionId)" 
							    							style="cursor: pointer; color: gray;"></i>
							    						</span>
													</td>
												</security:authorize>
											</tr>
											<tr class="tempColor"
												data-ng-if="objCorrection.subCorrectionReqList.length > 0 && objCorrection.isSubList">
												<th></th>
												<th class="width_1 text-center">S.No</th>
												<th colspan=3 class="width_7 text-center">Correct
													Loading Id</th>
												<th class="width_7 text-center">Vessel</th>
												<th class="width_15 text-center">Voyage</th>
												<th class="width_7 text-center">MLO</th>
												<th class="width_7 text-center">POL</th>
												<th class="width_7 text-center">POD</th>
												<th class="width_7 text-center">FPOD</th>
												<th class="width_7 text-center">Slot</th>
												<th class="width_7 text-center">Sub Slot</th>
												<th class="width_7 text-center">Stack</th>
												<th class="width_7 text-center">Sailing Date</th>
												<th class="width_1 text-center">M20</th>
												<th class="width_1 text-center">M40</th>
												<th class="width_1 text-center">M45</th>
												<th class="width_1 text-center">D20</th>
												<th class="width_1 text-center">D40</th>
												<th class="width_1 text-center">D45</th>
												<th class="width_1 text-center">R20</th>
												<th class="width_1 text-center">R40</th>
												<th class="width_1 text-center">OOG20</th>
												<th class="width_1 text-center">OOG40</th>
												<th class="width_1 text-center">RI20</th>
												<th class="width_1 text-center">RI40</th>
												<th class="width_1 text-center">TOT</th>
												<th class="width_1 text-center">MH40</th>
												<th class="width_1 text-center">DH40</th>
												<th class="width_1 text-center">RH40</th>
												<th class="width_1 text-center">DI20</th>
												<th class="width_1 text-center">DI40</th>
												<th class="width_1 text-center">DI45</th>
												<th class="width_1 text-center">MI20</th>
												<th class="width_1 text-center">MI40</th>
												<th class="width_1 text-center">ODO20</th>
												<th class="width_1 text-center">ODO40</th>
												<th class="width_1 text-center">OOGI20</th>
												<th class="width_1 text-center">OOGI40</th>
												<th class="width_1 text-center">FLEXI-20</th>
												<th class="width_1 text-center">FLEXI-40</th>
												<th class="width_1 text-center">IMCO-20</th>
												<th class="width_1 text-center">IMCO-40</th>
												<th class="width_1 text-center">OOG SL</th>
												<th class="width_7 text-center">Wo No</th>
												<th class="width_7 text-center">Special</th>
												<th class="width_7 text-center">Shipment</th>
												<th class="width_7 text-center">Billing Terms</th>
												<th class="width_7 text-center">Cost</th>
												<th class="width_7 text-center">Cost Type</th>
												<th colspan=4 class="width_7 text-center">Reason</th>
											</tr>
											<tr
												data-ng-repeat="(trIndex, objSubLoadingSummaryCa) in objCorrection.subCorrectionReqList"
												data-ng-if="objCorrection.subCorrectionReqList.length > 0 && objCorrection.isSubList">
												<td></td>
												<td class="sorting ">{{trIndex+1}}</td>
												<td colspan=3 class="text-center">{{objSubLoadingSummaryCa.refLoadingId}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.vessel}}</td>
												<td class="w-s-no">{{objSubLoadingSummaryCa.voyage}}</td>
												<td class="w-s-no">{{objSubLoadingSummaryCa.mlo}}</td>
												<td class="w-s-no">{{objSubLoadingSummaryCa.pol}}</td>
												<td class="w-s-no">{{objSubLoadingSummaryCa.pod}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.fpod}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.slotName}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.subSlot}}</td>
												<td class="sorting "><span
													data-ng-if="objSubLoadingSummaryCa.stack === ''">-</span><span
													data-ng-if="objSubLoadingSummaryCa.stack !== ''">{{objSubLoadingSummaryCa.stack}}</span></td>
												<td class="sorting ">{{objSubLoadingSummaryCa.sailingDate}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.m20}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.m40}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.m45}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.d20}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.d40}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.d45}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.r20}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.r40}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.oog20}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.oog40}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.rI20}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.rI40}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.totalTeus}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.mH40}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.dh40}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.rH40}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.dI20}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.dI40}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.dI45}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.mI20}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.mI40}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.odo20}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.odo40}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.oogi20}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.oogi40}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.flexi20}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.flexi40}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.im20}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.im40}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.oogslotLoss}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.woNumber}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.special}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.shipment}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.billingTerms}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.correctionCost}}</td>
												<td class="sorting ">{{objSubLoadingSummaryCa.costType}}</td>
												<td colspan=4 class="sorting ">{{objSubLoadingSummaryCa.correctionReason}}</td>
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
			</div>
		</div>
	</div>
</div>

<script type="text/ng-template" id="caApprovedMail">

<div class="modal-header"> Are you sure to send Email? </div>
<div class="row">
</div>
<div class="modal-footer">
	<button class="btn btn-info" type="button" ng-click="SendConfirm()">OK</button>
	<button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>
</div>
 </script>
