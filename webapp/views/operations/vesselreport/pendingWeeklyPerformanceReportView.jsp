<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>

<style>
.toggleBlock-currsor {
	cursor: pointer;
}

#otherBlock table>tbody>tr>td {
	padding: 2px !important;
}

.ngdialog-overlay {
	
}

.ngdialog.ngdialog-theme-plain .ngdialog-content {
	max-width: 100%;
	width: 75%;
	position: absolute;
	top: 20%;
	left: 7%;
	margin: 0 auto;
}

.bootstrap-datetimepicker-widget {
	z-index: 10000 !important;
}
</style>
<div class="wrapper-md">
	<!--  <div class="panel panel-default panel-default-form">
 -->
	<!-- <div class="panel-heading panel-heading-form font-bold"> -->
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<!-- <ol class="breadcrumb inline-block padding-left-10">
    <li><a>Finance</a></li>
    <li><a>Control Screen</a></li>
    <li><a x-ui-sref="#">Estimates</a>
    </li>
   </ol> -->
		<!-- </div> -->
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<section widget-grid id="widget-grid">
				<div class="row">
					<article class="col-sm-12">
						<div class="panel-body">
							<form class="form-horizontal" name="PendingWprForm" novalidate>
								<div class="row">
									<div class="col-lg-12">
										<div class="col-lg-12">
											<fieldset>

												<div class="col-lg-4">
													<div class="form-group">
														<label class="col-md-5 control-label bold">Voyage</label>
														<div class="col-md-7">
															<!-- <selectivity list="voyageList" property="estimates.voyageId" id="voyage_id" ></selectivity> -->
															<label class="col-md-4 form-control b-none"
																ng-bind="pendingwpr.voyageId"></label>
														</div>
													</div>
												</div>

												<div class="col-lg-4">
													<div class="form-group">
														<label class="col-md-5 control-label bold">Vessel
															Operator</label>
														<div class="col-md-7">
															<!-- <selectivity list="vesselList" property="estimates.vesselCode" id="vesselCode" ></selectivity> -->
															<label class="col-md-4 form-control b-none"
																ng-bind="pendingwpr.vesselOperator"></label>
														</div>
													</div>
												</div>


												<div class="col-lg-4">
													<div class="form-group">
														<label class="col-md-5 control-label bold">Port
															Rotation</label>
														<div class="col-md-7">
															<label class="control-label col-md-12"
																style="padding-right: 58px; padding-left: 2px; border-right-width: 20px; margin-right: 0px;">{{pendingwpr.portRotation}}</label>
														</div>
													</div>
												</div>


											</fieldset>
										</div>
										<div class="col-lg-12">
											<fieldset>
												<div class="col-lg-4">
													<div class="form-group">
														<label class="col-md-5 control-label bold">Service</label>
														<div class="col-md-7">
															<!-- <input type="text" class="form-control input-sm"
                                                   data-ng-model="estimates.sectorName" /> -->
															<label class="col-md-4 form-control b-none"
																ng-bind="pendingwpr.sectorName"></label>
														</div>
													</div>
												</div>
												<div class="col-lg-4">
													<div class="form-group">
														<label class="col-md-5 control-label bold">Activity</label></label>
														<div class="col-md-7">
															<label class="control-label">{{pendingwpr.activity}}</label>
														</div>
													</div>
												</div>

												

											</fieldset>
										</div>

										<div class="col-lg-12">

											<fieldset>
												<div class="col-lg-4">
													<div class="form-group">
														<label class="col-md-5 control-label bold"> Year </label>
														<div class="col-md-5">
															<selectivity list="yearList" name="year"  
																ng-model="pendingwpr.year"
																property="pendingwpr.year"></selectivity>
														</div>
													</div>
												</div>
												<div class="col-lg-4">
													<div class="form-group">
														<label class="col-md-5 control-label bold"> Week </label>
														<div class="col-md-5">
															<selectivity list="weekList"   disabled="approve!='A'"
																property="pendingwpr.week" name="week"
																ng-model="pendingwpr.week"></selectivity>
														</div>
													</div>
												</div>
												
												<div class="col-lg-4" style="padding-left: 90px;">

													<table class="table table-bordered" width="100%"
														role="grid" style="width: 60%;">

														<tr class="active">


															<th colspan=1 class="width_2">Slot Account</th>
															<th colspan=1 class="width_10">Teu</th>


														</tr>
														<tr
															ng-repeat-start="(tIndex, objTransrowItem) in pendingwpr.slotTueslist"
															style="background-color: #d49f9f">

															<td colspan=1 class="width_10">{{objTransrowItem.slot}}</td>
															<td colspan=1 class="width_10">{{objTransrowItem.slotTues}}</td>
														</tr>
														<tr ng-repeat-end></tr>

													</table>

												</div>

											</fieldset>
										</div>
									</div>
									<div class="col-lg-12"></div>
								</div>
						</div>

						<!-- <button id="exportXlVC" type="button" class="btn btn-success btn-m"
							ng-click="exportVoyageCosting(pendingwpr.voyageId)">Voyage
							Costing Report</button>
						<a id="voyCostXLExport" 
							href={{voyageCosting.filePath}}
							download={{voyageCosting.fileName}}></a>

						<button id="exportXl" type="button" class="btn btn-success btn-m"
							ng-click="exportExcel(pendingwpr.voyageId)">Freight
							Manifest</button>
							
							
							
							<button id="exportXlPBL" type="button" class="btn btn-success btn-m"
							ng-click="ExportPendingBl(pendingwpr.voyageId)">Pending
							BL</button>
							
							<a id="tbExcelExportPBL" style="display: none"
									ng-href={{pendingblList.filePath}}
									download={{pendingblList.fileName}}></a> -->



						<button id="exportXlVC" type="button"
							class="btn btn-success btn-m"
							ng-click="viewVoyageCosting(pendingwpr.voyageId)">Voyage
							Costing View</button>


						<button id="exportXl" type="button" class="btn btn-success btn-m"
							ng-click="ViewFreightDetails(pendingwpr.voyageId)">Freight
							Manifest View</button>


						<button id="exportXlPBL" type="button"
							class="btn btn-success btn-m"
							ng-click="ViewPendingBl(pendingwpr.voyageId)">Pending BL
							View</button>


						<div style="float: right;">
							<button id="exportXlVC" type="button"
								class="btn btn-success btn-m"
								ng-click="exportVoyageCosting(pendingwpr.voyageId)">Voyage
								Costing Report</button>
								
							<a id="voyCostXLExport" href={{voyageCosting.filePath}}
								download={{voyageCosting.fileName}}></a>

							<button id="exportXl" type="button" class="btn btn-success btn-m"
								ng-click="exportExcel(pendingwpr.voyageId,'freight')">Freight
								Manifest Report</button>



							<button id="exportXlPBL" type="button"
								class="btn btn-success btn-m"
								ng-click="exportExcel(pendingwpr.voyageId,'blFreight')">Pending
								BL Report</button>

					<!-- 		<a id="tbExcelPlExport" style="display: none"
									ng-href={{pendingblList.filePath}}
									download={{pendingblList.fileName}}></a> -->
						</div>



						<div>
							<h4>
								<b> Revenue </b>
								<h4>
						</div>

						<table class="table table-bordered" width="100%" role="grid">

							<tr class="active">

								<th colspan=1 class="width_2">Sl #</th>
								<th colspan=4 class="width_15">Account Head</th>
								<th colspan=1 class="width_10">USD Debit</th>
								<th colspan=1 class="width_10">USD Credit</th>
								<th colspan=1 class="width_10">Balance</th>


							</tr>
							<tr
								ng-repeat-start="(tIndex, objTransrowItem) in pendingwpr.mainaccountRev"
								style="background-color: #d49f9f">
								<td colspan=1 class="width_2">{{tIndex+1}}</td>
								<td colspan=4 class="width_15">{{objTransrowItem.accountName}}</td>
								<td colspan=1 class="width_10">{{objTransrowItem.usdDebit}}</td>
								<td colspan=1 class="width_10">{{objTransrowItem.usdCredit}}</td>
								<td colspan=1 class="width_10">{{objTransrowItem.balance}}</td>
							</tr>
							<tr ng-repeat-end></tr>


							<tr class="active">

								<th colspan=1 class="width_2"></th>
								<td colspan=4 class="width_15"></td>
								<td colspan=1 class="width_10"></td>
								<th colspan=1 class="width_10">Total</th>
								<td colspan=1 class="width_10">{{revTotal|number:2}}</td>

							</tr>

						</table>
						<!-- 	Revenue JV -->

						<div>
							<h4>
								<b>JV Revenue </b>
								<h4>
						</div>

						<table class="table table-bordered" width="100%" role="grid">

							<tr class="active">

								<th colspan=1 class="width_2">Sl #</th>
								<th colspan=4 class="width_15">Account Head</th>
								<th colspan=1 class="width_10">USD Debit</th>
								<th colspan=1 class="width_10">USD Credit</th>
								<th colspan=1 class="width_10">Balance</th>


							</tr>
							<tr
								ng-repeat-start="(tIndex, objTransrowItem) in pendingwpr.mainaccountRevJv"
								style="background-color: #d49f9f">
								<td colspan=1 class="width_2">{{tIndex+1}}</td>
								<td colspan=4 class="width_15">{{objTransrowItem.accountName}}</td>
								<td colspan=1 class="width_10">{{objTransrowItem.usdDebit}}</td>
								<td colspan=1 class="width_10">{{objTransrowItem.usdCredit}}</td>
								<td colspan=1 class="width_10">{{objTransrowItem.balance}}</td>
							</tr>
							<tr ng-repeat-end></tr>

							<tr class="active">

								<th colspan=1 class="width_2"></th>
								<td colspan=4 class="width_10"></td>
								<td colspan=1 class="width_10"></td>
								<th colspan=1 class="width_10">Total</th>
								<td colspan=1 class="width_10">{{revTotalJV1|number:2}}</td>

							</tr>

							<tr class="active">

								<th colspan=1 class="width_2"></th>
								<td colspan=4 class="width_15"></td>
								<td colspan=1 class="width_10"></td>
								<th colspan=1 class="width_10">Billing Provision</th>
                <td colspan=1 class="width_10" ng-if="approve=='A' && pendingwpr.pendingWprStatus=='Pending'"> <input type="text" class="form-control input-sm" name="provisionAmt"
              ng-model="pendingwpr.provisionAmt" ng-keyup="calTotal()"></td>
								<td colspan=1 class="width_10" ng-if="pendingwpr.pendingWprStatus!='Pending'">{{pendingwpr.provisionAmt}}</td> 

							</tr>

							<tr class="active">

								<th colspan=1 class="width_2"></th>
								<td colspan=4 class="width_15"></td>
								<td colspan=1 class="width_10"></td>
								<th colspan=1 class="width_10">Total Revenue</th>
								<td colspan=1 class="width_10">{{finalRevTotal|number:2}}</td>

							</tr>

						</table>

						<div>

							<h4>
								<b> Cost </b>
								<h4>
						</div>

						<table class="table table-bordered" width="100%" role="grid">

							<tr class="active">

								<th colspan=1 class="width_2">Sl #</th>
								<th colspan=4 class="width_15">Account Head</th>
								<th colspan=1 class="width_10">USD Debit</th>
								<th colspan=1 class="width_10">USD Credit</th>
								<th colspan=1 class="width_10">Balance</th>


							</tr>
							<tr
								ng-repeat-start="(tIndex, objTransrowItem) in pendingwpr.mainaccountCost"
								style="background-color: #d49f9f">
								<td colspan=1 class="width_2">{{tIndex+1}}</td>
								<td colspan=4 class="width_15">{{objTransrowItem.accountName}}</td>
								<td colspan=1 class="width_10">{{objTransrowItem.usdDebit}}</td>
								<td colspan=1 class="width_10">{{objTransrowItem.usdCredit}}</td>
								<td colspan=1 class="width_10">{{objTransrowItem.balance}}</td>
							</tr>

							<tr ng-repeat-end></tr>

							<tr class="active">

								<th colspan=1 class="width_2"></th>
								<td colspan=4 class="width_15"></td>
								<td colspan=1 class="width_10"></td>
								<th colspan=1 class="width_10">Total</th>
								<td colspan=1 class="width_10">{{costTotal|number:2}}</td>

							</tr>
						</table>

						<!-- 	cost JV -->

						<div>

							<h4>
								<b> JV Cost </b>
								<h4>
						</div>

						<table class="table table-bordered" width="100%" role="grid">

							<tr class="active">

								<th colspan=1 class="width_2">Sl #</th>
								<th colspan=4 class="width_15">Account Head</th>
								<th colspan=1 class="width_10">USD Debit</th>
								<th colspan=1 class="width_10">USD Credit</th>
								<th colspan=1 class="width_10">Balance</th>


							</tr>
							<tr
								ng-repeat-start="(tIndex, objTransrowItem) in pendingwpr.mainaccountCostJv"
								style="background-color: #d49f9f">
								<td colspan=1 class="width_2">{{tIndex+1}}</td>
								<td colspan=4 class="width_15">{{objTransrowItem.accountName}}</td>
								<td colspan=1 class="width_10">{{objTransrowItem.usdDebit}}</td>
								<td colspan=1 class="width_10">{{objTransrowItem.usdCredit}}</td>
								<td colspan=1 class="width_10">{{objTransrowItem.balance}}</td>
							</tr>

							<tr ng-repeat-end></tr>

							<tr class="active">

								<th colspan=1 class="width_2"></th>
								<td colspan=4 class="width_15"></td>
								<td colspan=1 class="width_10"></td>
								<th colspan=1 class="width_10">Total</th>
								<td colspan=1 class="width_10">{{costTotalJv1|number:2}}</td>

							</tr>

							<tr class="active">

								<th colspan=1 class="width_2"></th>
								<td colspan=4 class="width_15"></td>
								<td colspan=1 class="width_10"></td>
								<th colspan=1 class="width_10">Total Cost</th>
								<td colspan=1 class="width_10">{{finalCostTotal|number:2}}</td>

							</tr>

							<tr class="active" ng-repeat-end>

								<th colspan=1 class="width_2"></th>
								<td colspan=4 class="width_15"></td>
								<td colspan=1 class="width_10"></td>
								<th colspan=1 class="width_10">Voyage P & L</th>
								<td colspan=1 class="width_10">{{(finalRevTotal-finalCostTotal)|number:2}}</td>

							</tr>


						</table>
						<div class="form-actions">
						
					
							<button class="btn btn-success"
								ng-click="savePendingWpr(pendingwpr,'update')"
								ng-if="approve=='A' && pendingwpr.pendingWprStatus!='Pending'">
								<i class="fa fa-save"></i> Update
							</button>
							
							<button class="btn btn-success"
								ng-click="savePendingWpr(pendingwpr,'approve')"
								ng-if="approve=='A' && pendingwpr.pendingWprStatus=='Pending'">
								<i class="fa fa-save"></i> Approve
							</button>
					

							<button class="btn btn-danger" type="reset"
								class="btn btn-success" ng-click="cancel()">
								<i class="fa fa-close"></i> Cancel
							</button>

							<div></div>
						</div>
				</div>

				</form>
		</div>
		</article>
	</div>
	</section>
</div>
</div>
</div>
