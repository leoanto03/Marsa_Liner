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
				<li><a x-ui-sref="app.operations.loading.loadingsummary"> Voyage Wise Cost Report
						</a></li>
			</ol>
		</div>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="wrapper-md">
			<div class="panel panel-default panel-default-form">
				<div class="panel-body">
					<form name="summaryObjensesForm" class="form-horizontal">
						<div class="row">
						<!-- 	<div class="col-xs-4 col-md-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-4 control-label">Vessel</label>
										<div class="col-md-7">
											<selectivity list="defaultvesselist"
												property="robreport.vesselId" id="vesselId"></selectivity>

										</div>
									</div>
								</fieldset>
							</div> -->
							<!-- <div class="col-xs-4 col-md-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-4 control-label">Voyage</label>
										<div class="col-md-7">
											<selectivity list="voyageList"
												property="robreport.voyageNo" name="voyage"
												data-ng-model="robreport.voyageNo" object="voyage"></selectivity>
										</div>

									</div>
								</fieldset>
							</div>
							<div class="col-xs-4 col-md-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-4 control-label">POL</label>
										<div class="col-md-7">
											<selectivity list="polList" property="robreport.pol"
												name="pol"></selectivity>
										</div>
									</div>
								</fieldset>
							</div> -->
						</div>
						<div class="row">
							<!-- <div class="col-xs-4 col-md-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-4 control-label">POD</label>
										<div class="col-md-7">
											<selectivity list="podList" property="robreport.pod"
												name="pod"></selectivity>
										</div>
									</div>
								</fieldset>
							</div> -->
							<div class="col-xs-4 col-md-4">
								<fieldset>
									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-4">From
											Date </label>
										<div class="col-md-7">
											<ng-bs3-datepicker data-ng-model="robreport.fromDate"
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
											<ng-bs3-datepicker data-ng-model="robreport.toDate"
												date-format="DD/MM/YYYY" id="sch_start_date" />
										</div>
									</div>
								</fieldset>
							</div>
							
							
							<div class="col-xs-4 col-md-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-4 control-label">Service</label>
										<div class="col-md-7">
											<selectivity list="sectorList" property="robreport.sectorId"
												name="sectorId"></selectivity>
										</div>
									</div>
								</fieldset>
							</div> 
							
							
						</div>
						<div class="row">
					

						</div>
					</form>
					<div class="form-actions">
						<div class="row">
							<div class="col-md-12 ">
							
								<%-- <security:authorize access="hasRole('${form_code}_${export}')"> --%>
								  <button id="exportXl" type="button" class="btn btn-success btn-m" ng-click="exportVoyageCosting(robreport)">
								  Export To Excel</button>
       <a id="voyCostXLExport" style="display:none" href={{voyageCosting.filePath}} download={{voyageCosting.fileName}}></a>
									
							<%-- 	</security:authorize> --%>
								
							</div>
						</div>
					</div>
					
				</div>
				<%-- <div class="panel-body">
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
												
												<th class="width_1 text-center">S.No</th>
												<th class="width_7 text-center">ROB/COD Code</th>
												<th class="width_7 text-center">Vessel</th>
												<th class="width_15 text-center">Voyage</th>
												<th class="width_7 text-center">MLO</th>
												<th class="width_7 text-center">POL</th>
												<th class="width_7 text-center">POD</th>
												<th class="width_7 text-center">Slot</th>
												<th class="width_7 text-center">Sailing Date</th>
												<th class="width_7 text-center">Payer</th>
												<th class="width_7 text-center">Unit 20</th>
												<th class="width_7 text-center">Unit 40</th>
												<th class="width_7 text-center">ROB Cost</th>
												<th class="width_7 text-center">COD Fee</th>
												<th class="width_7 text-center">Empty/Laden</th>
												<th class="width_7 text-center">Chargeable To</th>
												<th class="width_7 text-center">ROB/COD Reason</th>
												<th class="width_7 text-center">Approver Comments</th>
												<th class="width_7 text-center">Requested by</th>
												<th class="width_7 text-center">Requested Date</th>
												<th class="width_7 text-center">Status</th>
												 <th class="width_7 text-center">Approved/Rejected by</th>
												<th class="width_7 text-center">Approved/Rejected Date</th> 
												
											</tr>
										</thead>
										<tbody class="dataTables-Main-Body"
											data-ng-class="$index % 2 == 0? 'even' : 'odd'"
											data-ng-repeat="objCorrection in displayedCollection">
											<tr style="background: #B6C6CA;">
												<!-- <td><span
													data-ng-if="objCorrection.subCorrectionReqList.length > 0"><i
														data-ng-class="!objCorrection.isSubList ? 'glyphicon glyphicon-plus' : 'glyphicon glyphicon-minus' "
														data-ng-click="loadSubList($index)"></i></span></td> -->
												<td class="sorting">{{$index+1}}</td>
												<td class="sorting">{{objCorrection.robCode}}</td>
												<td class="sorting">{{objCorrection.vessel}}</td>
												<td class="sorting">{{objCorrection.voyage}}</td>
												<td class="sorting">{{objCorrection.mloName}}</td>
												<td class="sorting">{{objCorrection.pol}}</td>
												<td class="sorting">{{objCorrection.pod}}</td>
											    <td class="sorting">{{objCorrection.slotName}}</td>
												<td class="sorting">{{objCorrection.sailingDate}}</td>
												<td class="sorting">{{objCorrection.payerName}}</td>
												<td class="sorting">{{objCorrection.unit20}}</td>
												<td class="sorting">{{objCorrection.unit40}}</td>
												<td class="sorting">{{objCorrection.robCost}}</td>
												<td class="sorting">{{objCorrection.codFee}}</td>
												<td class="sorting">{{objCorrection.emptyLaden}}</td>
												<td class="sorting">{{objCorrection.charge}}</td>
												<td class="sorting">{{objCorrection.robReason}}</td>
												<td class="sorting">{{objCorrection.comments}}</td>
												<td class="sorting">{{objCorrection.createdBy}}</td>
												<td class="sorting">{{objCorrection.createdDate}}</td>
												<td class="sorting">{{objCorrection.trade}}</td>
												 <td class="sorting">{{objCorrection.approvedBy}}</td>
												<td class="sorting">{{objCorrection.approvedDate}}</td> 
												
												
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
				</div> --%>
			</div>
		</div>
	</div>
</div>
