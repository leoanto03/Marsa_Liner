<style>
.subcolor1 {
	background: #42a5f5 !important;
	color: #fff !important;
}

.ngdialog .ngdialog-content {
	width: 1124px !important;
}

.custom-color-1 .table-striped>tbody>tr>td, .custom-color-1 .table-striped>tfoot>tr>th
	{
	border: 1px solid #000;
	border-bottom: 1px solid #000;
	color: #1a1a1a;
}

.custom-color-1 .table-striped>thead>tr>th {
	border: 1px solid #000;
	color: #fff;
	border-bottom: 1px solid #000;
	border-left: 1px solid #000;
	border-top: black;
}

.table>tbody>tr>td, .table>tfoot>tr>td {
	padding: 4px 10px;
	font-size: 11px;
}

.table>thead>tr>th {
	padding: 0px 10px 0px 10px;
	font-size: 11px;
}

.subcolor {
	background-color: #ffffff;
	color: #000000;
	font-family: Arial, Helvetica, sans-serif;
	font-size: 8pt;
	font-style: normal;
	text-decoration: none;
}

</style>
<div id="FinalLoadingSummarySubmit">
	<div class="wrapper-md">
		<div class="panel panel-default panel-default-form">
			<div class="panel-heading panel-heading-form font-bold">
				<ol class="breadcrumb inline-block padding-left-10">
					<li><a>Operation</a></li>
					<li><a x-ui-sref="">Vessel Report</a></li>
					<li><a x-ui-sref="app.operations.vesselreport.dischargeSummary">Discharge Summary</a></li>
					<li><a x-ui-sref="">View</a></li>
				</ol>
			</div>
			<div class="panel-body">

				<section widget-grid id="widget-grid">
					<div class="row">
						<article class="col-sm-12">

							<div class="panel-body" id="flsSubmit">
								<form class="form-horizontal" name="finalloadingSummaryViewForm"
									novalidate>
									<div class="row">
										<div class="col-sm-12">
											<div class="col-lg-4 col-sm-4 col-md-4">


												<div class="form-group">
													<label class="col-md-5 control-label">Vessel</label>
													<div class="col-md-7">
														<label class="control-label">{{finalloadingSummaryView.vesselName}}</label>
													</div>
												</div>
												<div class="form-group">
													<label class="col-md-5 control-label">Activity</label>
													<div class="col-md-7">
														<label class="control-label">{{finalloadingSummaryView.activity}}</label>
													</div>
												</div>


											</div>
											<div class="col-lg-4 col-sm-4 col-md-4">

												<div class="form-group">
													<label class="col-md-5 control-label">Voyage</label>
													<div class="col-md-7">
														<label class="control-label text-left">{{finalloadingSummaryView.voyage}}</label>
													</div>
												</div>
												<div class="form-group">
													<label class="col-md-5 control-label">Vessel
														Operator</label>
													<div class="col-md-7">
														<label class="control-label">{{finalloadingSummaryView.vesseloperator}}</label>
													</div>
												</div>


											</div>
											<div class="col-lg-4 col-sm-4 col-md-4">

												<div class="form-group">
													<label class="col-md-5 control-label">Service</label>
													<div class="col-md-7">
														<label class="control-label text-left">{{finalloadingSummaryView.service}}</label>
													</div>
												</div>
												<div class="form-group">
													<label class="col-md-5 control-label">Company
														Location</label>
													<div class="col-md-7">
														<label class="control-label">{{finalloadingSummaryView.companyLocation}}</label>
													</div>
												</div>


											</div>

										</div>
									</div>
									<div data-ng-if="flsmessageHeaderList.length > 0">
										<div>
											<header id="btntoggle" data-role="heading"
												class="btn btn-default col-sm-12 col-md-12 col-lg-12"
												data-ng-click="isCollapsed = !isCollapsed">
												<div class="row">
													<a>Report Header</a>
												</div>
											</header>
											<div data-role="content" class="form-horizontal"
												data-collapse="isCollapsed">
												<ul class="dragList row list-unstyled">
													<li data-ng-repeat="column in flsmessageHeaderList"
														class="col-sm-3 col-md-3 col-lg-3">
														<div class="row" data-ng-drag="column.isDraggable"
															data-ng-drop="column.isDraggable"
															data-ng-drop-success="onDropComplete($index, $data,$event)"
															data-ng-drag-data="column" style="width: 100%">
															<label class="control-label col-md-8">{{column.title}}
																:</label>
															<div class="col-md-4">
																<label class="i-checks m-b-none checkbox"> <input
																	type="checkbox"
																	data-ng-click="getSelectedColumn(column)"
																	data-ng-model="column.visible"
																	data-ng-disabled="column.isDefault" /> <i></i>
																</label>
															</div>
														</div>
													</li>
													<li class="col-md-3 col-sm-3 col-lg-3 last-child"
														data-ng-drop="true"
														data-ng-drop-success="onDropComplete($index, $data,$event)">
														<div class="row">
															<div class="col-md-4">
																<label class="i-checks m-b-none checkbox"> </label>
															</div>
														</div>
													</li>
												</ul>
											</div>
										</div>
									</div>

									<div class="row">
										<div
											class="panel-body jarvis-content col-sm-12 col-md-12 col-lg-12">
											<div class="widget-body no-padding ">

												<div class="table-responsive ">
													<div id="LoadingSummaryDetails">
														<table border=1 cellspacing=0 cellpadding=0
															bordercolor="#808080"
															class="table table-striped table-bordered table-hover dataTable no-footer">
															<thead class="dataTables-Main-Head">
																<tr>
																	<th class="width_7 text-center bold"
																		data-ng-repeat="column in flsmessageHeaderList "
																		data-ng-class={hide:(!column.visible)}
																		rowspan={{column.rowspan}} colspan={{column.colspan}}>{{column.title}}</th>
																</tr>

															</thead>
															<tbody id="viewLoadingSummary">
															</tbody>
														</table>
													</div>
												</div>
											</div>
										</div>
									</div>

									
									<div class="widget-body no-padding margin-top-2"
										id="LoadingSummaryDetailsforSlotWithoutPOl">

										<table style="width: 100%" align=center>
											<tr>
												<td>
													<table bgcolor=white>
														<tr>
															<td>
																<table cellspacing="0" cellpadding="0"
																	bordercolor="#808080" border="1" bgcolor="#ffffff">

																	<tr class="subcolor1">
																		<td class="text-center" rowspan=2><span
																			class=bold>POL</span></td>
																		<td class="text-center" rowspan=2><span
																			class=bold>POD</span></td>
																		<td class="text-center" colspan=5
																			style='text-align: center;'
																			data-ng-repeat="objSlotvalue in slotList"><span
																			class="bold padding-spac">{{objSlotvalue.slotName}}</span></td>
																		<td colspan=5 class="text-center"><span
																			class="bold padding-spac">Total</span></td>
																	</tr>
																	<tr class="subcolor1">
																		<td
																			class="text-center padding-both-side-2 padding-top-bottom-2"
																			data-ng-repeat-start="objSlotvalue in slotList"><span
																			class="bold padding-spac">{{objSlotvalue.column20
																				}}</span></td>
																		<td
																			class="text-center padding-both-side-2 padding-top-bottom-2"><span
																			class="bold padding-spac">{{objSlotvalue.column40}}</span></td>


																		<td
																			class="text-center padding-both-side-2 padding-top-bottom-2"><span
																			class="bold padding-spac">{{objSlotvalue.columntotal}}</span></td>
																		<td
																			class="text-center padding-both-side-2 padding-top-bottom-2"><span
																			class="bold padding-spac">{{objSlotvalue.columnWeight}}</span></td>
																		<td
																			class="text-center padding-both-side-2 padding-top-bottom-2"
																			data-ng-repeat-end><span class="bold">{{objSlotvalue.columnSlotLoss}}</span></td>
																		<td class="text-center padding-both-side-2"><span
																			class="bold padding-spac">20'S</span></td>
																		<td class="text-center padding-both-side-2"><span
																			class="bold padding-spac">40'S</span></td>
																		<td class="text-center padding-both-side-2"><span
																			class="bold padding-spac">Total Teus</span></td>
																		<td class="text-center padding-both-side-2"><span
																			class="bold padding-spac">Weight</span></td>
																		<td class="text-center padding-both-side-2"><span
																			class="bold padding-spac">Slot Loss</span></td>

																	</tr>
																	<tbody data-ng-repeat="objValues in  rows">
																		<!-- <tr class="hide"> <td ng-model="pindex = $index"></td></tr> -->
																		<tr class="subcolor padding-spac"
																			ng-if="$index==0 || objValues.pol === rows[$index-1].pol">

																			<td class='text-center'>{{objValues.pol}}</td>
																			<td class='text-center'>{{objValues.pod}}</td>
																			<td
																				data-ng-repeat-start="slotListvalues in objValues.slotList track by $index"
																				class='text-right padding-right-3'
																				style='text-align: right;'>
																				{{slotListvalues.total20}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{slotListvalues.tota40}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{slotListvalues.totaltues}}</td>
																			<td class="text-right padding-right-3"
																				style='text-align: right;'>{{slotListvalues.totalweight}}</td>
																			<td data-ng-repeat-end
																				class="text-right padding-right-3"
																				style='text-align: right;'>{{slotListvalues.totalSlotLoss}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{objValues.finaltotal20}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{objValues.finaltotal40}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{objValues.finaltotaltues}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{objValues.finaltotalweight}}</td>
																			<td class="text-right padding-right-3"
																				style='text-align: right;'>{{objValues.finaltotalSlotLoss}}</td>
																		</tr>
																		<tr class="subcolor padding-spac"
																			ng-if="$index!=0 && objValues.pol != rows[$index-1].pol">
																			<td class='text-center'>{{objValues.pol}}</td>
																			<td class='text-center'>{{objValues.pod}}</td>
																			<td
																				data-ng-repeat-start="slotListvalues in objValues.slotList track by $index"
																				class='text-right padding-right-3'
																				style='text-align: right;'>
																				{{slotListvalues.total20}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{slotListvalues.tota40}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{slotListvalues.totaltues}}</td>
																			<td class="text-right padding-right-3"
																				style='text-align: right;'>{{slotListvalues.totalweight}}</td>
																			<td data-ng-repeat-end
																				class="text-right padding-right-3"
																				style='text-align: right;'>{{slotListvalues.totalSlotLoss}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{objValues.finaltotal20}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{objValues.finaltotal40}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{objValues.finaltotaltues}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{objValues.finaltotalweight}}</td>
																			<td class="text-right padding-right-3"
																				style='text-align: right;'>{{objValues.finaltotalSlotLoss}}</td>
																		</tr>
																		<tr class="subcolor padding-spac"
																			ng-if="$index!=0 || objValues.pol != rows[$index-1].pol"
																			class="table_custom1Colors" style='color: green;'
																			ng-show="objValues.repeat">
																			<td colspan=2>Sub Total For {{objValues.pol}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'
																				data-ng-repeat-start="slotvalues in objValues.subTotal.slotSubTotalList track by $index ">{{slotvalues.total20}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{slotvalues.tota40}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{slotvalues.totaltues}}</td>
																			<td class="text-right padding-right-3"
																				style='text-align: right;'>{{slotvalues.totalweight}}</td>
																			<td data-ng-repeat-end
																				class="text-right padding-right-3"
																				style='text-align: right;'>{{slotvalues.totalSlotLoss}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{objValues.subTotal.finaltotal20}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{objValues.subTotal.finaltotal40}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{objValues.subTotal.finaltotaltues}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{objValues.subTotal.finaltotalweight}}</td>
																			<td class="text-right padding-right-3"
																				style='text-align: right;'>{{objValues.subTotal.finaltotalSlotLoss}}</td>

																		</tr>

																	</tbody>
																	<tbody>


																		<tr
																			class="table_customGrandTotalColor subcolor padding-spac"
																			style='color: blue;'>
																			<td colspan=2>Grand Total</td>
																			<td
																				data-ng-repeat-start="slotfinalListvalues in gradTotalForVesslVoy.slot "
																				class='text-right' style='text-align: right;'>{{slotfinalListvalues.total20}}</td>
																			<td class='text-right' style='text-align: right;'>{{slotfinalListvalues.tota40}}</td>
																			<td class='text-right' style='text-align: right;'>{{slotfinalListvalues.totaltues}}</td>
																			<td class="text-right" style='text-align: right;'>{{slotfinalListvalues.totalweight}}</td>
																			<td data-ng-repeat-end class="text-right"
																				style='text-align: right;'>{{slotfinalListvalues.totalSlotLoss}}</td>
																			<td class='text-right' style='text-align: right;'>{{gradTotalForVesslVoy.finaltotal20}}</td>
																			<td class='text-right' style='text-align: right;'>{{gradTotalForVesslVoy.finaltotal40}}</td>
																			<td class='text-right' style='text-align: right;'>{{gradTotalForVesslVoy.finaltotaltues}}</td>
																			<td class='text-right' style='text-align: right;'>{{gradTotalForVesslVoy.finaltotalweight}}</td>
																			<td class="text-right" style='text-align: right;'>{{gradTotalForVesslVoy.finaltotalSlotLoss}}</td>
																		</tr>
																	</tbody>
																</table>

															</td>

														</tr>
													</table>
												</td>
											</tr>
											<tr>
												<td>&nbsp;</td>
											</tr>
										</table>
									</div>
									<div class="row"
										data-ng-if="globalLoadingSummaryDetails.length > 0">
										<div class="col-md-12">
											<div class="col-md-6">
												<div class="form-group">
													<label class="col-md-4 control-label">File Name</label>
													<div class="col-md-5">
														<input type="text"
															ng-model="finalloadingSummaryView.fileName"
															class="form-control input-sm ">
													</div>
												</div>
											</div>
											<div class="col-md-6">
												<div class="form-group">
													<label class="col-md-4 control-label">Email Id</label>
													<div class="col-md-5">
														<input type="text"
															ng-model="finalloadingSummaryView.email"
															class="form-control input-sm ">
													</div>
													<button class="btn btn-success"
														data-ng-click="sendEmail(finalloadingSummaryView,rows,subTotalRow.subTotalRowValues[0],samePol);">
														<i class="fa fa-envelope"></i> Send Email
													</button>
												</div>
											</div>
										</div>
									</div>
									<div class="row">
										<div class="col-sm-12 col-md-12 col-lg-12">
											<div class="col-sm-6 col-md-6 col-lg-6">
												<table class="table table-striped table-hover"
													data-ng-if="allocationList.length >0">
													<tbody data-st-table="displayedCollection"
														data-st-safe-src="allocationList">
														<tr>
															<th class="subTable-brs text-center" colspan=12>Vessel
																Allocation ({{finalloadingSummaryView.vessel}})</th>
														</tr>
														<tr>
															<th rowspan=2 colspan=2 class="subTable-brs text-center">JV
																Share</th>
															<th rowspan=2 colspan=2 class="subTable-brs text-center">Slot</th>
															<th colspan=2 class="subTable-brs text-center">Allocation</th>
															<th colspan=2 class="subTable-brs text-center">Loadings</th>
															<th colspan=2 class="subTable-brs text-center">Utilization</th>
														</tr>
														<tr>
															<th class="width_2 subTable-brs text-center">Teus</th>
															<th class="width_2 subTable-brs text-center">Tons</th>
															<th class="width_2 subTable-brs text-center">Teus</th>
															<th class="width_2 subTable-brs text-center">Tons</th>
															<th class="width_2 subTable-brs text-center">Teus</th>
															<th class="width_2 subTable-brs text-center">Tons</th>

														</tr>
														<tr
															ng-repeat="objallocation in displayedCollection track by $index">
															<td class="width_2 subTable-brs" colspan=2>{{objallocation.slotallocpercentage}}</td>
															<td class="width_2 subTable-brs" colspan=2>{{objallocation.slotName}}</td>
															<td class="width_2 subTable-brs">{{objallocation.slotallocteus}}</td>
															<td class="width_2 subTable-brs">{{objallocation.slotallocweight}}</td>
															<td class="width_2 subTable-brs">{{objallocation.utilizedTues}}</td>
															<td class="width_2 subTable-brs">{{objallocation.utilizedWeight}}</td>
															<td class="width_2 subTable-brs">{{objallocation.slotutilpercentage}}</td>
															<td class="width_2 subTable-brs">{{objallocation.slotweightpercentage}}</td>
														</tr>
													</tbody>
												</table>
											</div>
											<!-- //6 -->
											<div class="col-sm-6 col-md-6 col-lg-6">
												<div id="container"></div>
											</div>

										</div>
										<!-- //12 -->
									</div>
									<!-- /row -->
									<table data-ng-if=" allocationList.length == 0">
										<tr>
											<td><B>No Allocation Found</B></td>
										</tr>
									</table>
									<div class="form-actions">
										<div class="row">
											<button class="btn btn-success" class="printsa" data-ng-if=!isConfirmed
												 type="button" disabled>
												<span data-ng-if="code === 'R'">Rejected</span>
												<span data-ng-if="code === 'C'">Confirmed</span> 
											</button> 
											<button class="btn btn-success" class="printsa" data-ng-if=isConfirmed
												 type="button" data-ng-click="checkTotalTeus()">
												Confirm 
											</button> 
												<button class="btn btn-success" class="printsa"
												data-ng-click="printfloadingsummary()" type="button">
												<i class="fa fa-print"></i> Print
											</button>
											<button id="exportXl" class="btn btn-success"
												data-ng-click="Exportfloadingsummary(finalloadingSummaryView,rows,subTotalRow.subTotalRowValues[0],samePol)"
												type="button">
												<i class="fa fa-print"></i> Export
											</button>
											<button class="btn btn-danger" data-ng-click="cancelfls()"
												type="button">
												<i class="fa fa-close"></i> Cancel
											</button>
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
</div>
<script type="text/ng-template" id="myModalContentl">
<div class="modal-header"></div>
<div class="form-horizontal">
	<div class="col-sm-12">
		<div class="col-lg-4 col-sm-4 col-md-4">
			<div class="form-group">
				<label class="col-md-5 control-label">Final Loading Total Teus</label>
				<div class="col-md-7">
					<label class="control-label">{{totContainerDetails.totTeus}}</label>
				</div>
			</div>
			<div class="form-group">
				<label class="col-md-5 control-label">Final Loading Total Containers</label>
				<div class="col-md-7">
					<label class="control-label">{{totContainerDetails.totContainers}}</label>
				</div>
			</div>

		</div>
		<div class="col-lg-4 col-sm-4 col-md-4">
			<div class="form-group">
				<label class="col-md-5 control-label">Discharge Total Teus</label>
				<div class="col-md-7">
					<label class="control-label">{{totContainerDetails.totTeus}}</label>
				</div>
			</div>
			<div class="form-group">
				<label class="col-md-5 control-label">Discharge Total Containers</label>
				<div class="col-md-7">
					<label class="control-label">{{totContainerDetails.totContainers}}</label>
				</div>
			</div>

		</div>
	</div>
	<div class="modal-footer">
	<button class="btn btn-success" ng-click="confrimValues(totContainerDetails)">Confirm</button>
	<button class="btn btn-danger" ng-click="rejectValues()">Reject</button>	
	<button class="btn btn-danger" ng-click="closeErrorDialog()">Close</button>
	</div>
</div>
</script>
<script type="text/ng-template" id="fileModal">
 <div class="modal-header"> File Upload</div>
  <div class="row">
   <div class="col-lg-12">
    <div class="col-lg-12">
     <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFile(this)"  accept=".xls,.xlsx,.xlsm" />
    </div>
   </div> 
  </div>
  <div class="modal-footer">
   <a href="assets/docs/DischargeSummary.xls" class="control-label">Download sample excel file</a>
   <button class="btn btn-info" type="button" ng-click="uploadSlotMessage()">OK</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  </div>
 </script>