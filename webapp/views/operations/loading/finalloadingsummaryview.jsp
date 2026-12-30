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
	white-space: nowrap;
}

.table>tbody>tr>td, .table>tfoot>tr>td {
	padding: 4px 12px;
	font-size: 11px;
}

.table>thead>tr>th {
	padding: 0px 12px 0px 12px;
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

.fls_flag_Gr_Color {
	background-color: #98fb98 !important;
}

.fls_flag_Bl_Color {
	background-color: #33CCCC !important;
}

.fls_flag_CYFO_Color {
	background-color: #f0c5f8 !important;
}

.fls_flag_or_Color {
	background-color: #FFA500 !important;
}

.scrollableContainer {
	height: 600px !important;
	position: relative;
	padding-top: 35px;
	overflow: hidden;
}
</style>
<div id="FinalLoadingSummarySubmit">
	<div class="wrapper-md">
		<div class="panel panel-default panel-default-form">
			<div class="panel-heading panel-heading-form font-bold">
				<ol class="breadcrumb inline-block padding-left-10">
					<li><a>Operation</a></li>
					<li><a x-ui-sref="app.operations.loading">Loading</a></li>
					<li><a x-ui-sref="app.operations.loading.finalloadingsummary">Final
							Loading Summary</a></li>

					<li><a x-ui-sref="">Final Loading Summary View</a></li>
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

									<div class="col-md-5"
										style="font-size: 14px; padding: 0; color: red;">
										<span
											style="width: 15px; height: 15px; float: left; background: #98fb98 !important;"></span><span>
											* First Leg Transhipment Loading.</span><br> <span
											style="width: 15px; height: 15px; float: left; background: #33CCCC !important;"></span><span>
											* Second Leg Transhipment Loading.</span> <br> <span
											style="width: 15px; height: 15px; float: left; background: #FFA500 !important;"></span><span>
											* Third Leg Transhipment Loading.</span><br> <span
											style="width: 15px; height: 15px; float: left; background: #f0c5f8 !important;"></span><span>
											* CY/FO Loading.</span> 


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
													<li class="col-md-3 col-sm-3 col-lg-3">
														<div class="row">
															<label class="control-label col-md-8" style="width: 61%">SELECT
																ALL :</label>
															<div class="col-md-4" style="padding-left: 36px;">
																<label class="i-checks m-b-none checkbox"> <input
																	type="checkbox" data-ng-click="selectAll(selectall)"
																	data-ng-model="selectall" /><i
																	style="margin-left: -22px;"></i>
																</label>
															</div>
														</div>
													</li>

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
														<scrollable-table watch="flsmessageHeaderList" resizable>
														<table border=1 cellspacing=0 cellpadding=0
															bordercolor="#808080"
															class="table table-striped table-bordered table-hover dataTable no-footer">
															<thead class="dataTables-Main-Head">
																<tr>
																	<th class="width_5 text-center bold"
																		style="text-align: center;"
																		data-ng-repeat="column in flsmessageHeaderList "
																		data-ng-class={hide:(!column.visible)}
																		rowspan={{column.rowspan}} colspan={{column.colspan}}>{{column.title}}</th>
																</tr>
															</thead>
															<tbody id="viewLoadingSummary">
															</tbody>
														</table>
														</scrollable-table>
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
															ng-model="finalloadingSummaryView.email" data-ng-pattern="emailFormat"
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
													ng-if="allocationList.length >0">
													<tbody st-table="displayedCollection"
														st-safe-src="allocationList">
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
											<button class="btn btn-success" class="printsa"
												data-ng-click="printfloadingsummary()" type="button">
												<i class="fa fa-print"></i> Print
											</button>

											<button id="exportXl" class="btn btn-primary"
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
<div id="FinalLoadingSummaryConatiner">
	<div class="wrapper-md">
		<div class="panel panel-default panel-default-form">
			<div class="panel-heading panel-heading-form font-bold">
				<ol class="breadcrumb inline-block padding-left-10">
					<li><a>Operation</a></li>
					<li><a x-ui-sref="app.operations.loading">Loading</a></li>
					<li><a x-ui-sref="app.operations.loading.loadingsummary">FinalLoading
							Summary</a></li>
					<li><a x-ui-sref="">FinalLoading Summary ContainerMap</a></li>
				</ol>
			</div>
			<div class="panel-body">

				<section widget-grid id="widget-grid">
					<div class="row">
						<article class="col-sm-12">

							<div class="panel-body" id="flsSubmit">
								<form class="form-horizontal"
									name="finalloadingSummaryContainerForm" novalidate>
									<div class="row">
										<div class="col-sm-12">
											<div class="col-lg-4 col-sm-4 col-md-4">


												<div class="form-group">
													<label class="col-md-5 control-label">Vessel</label>
													<div class="col-md-7">
														<label class="control-label">{{finalloadingSummaryContainer.vesselName}}</label>
													</div>
												</div>
												<div class="form-group">
													<label class="col-md-5 control-label">Activity</label>
													<div class="col-md-7">
														<label class="control-label">{{finalloadingSummaryContainer.activity}}</label>
													</div>
												</div>


											</div>
											<div class="col-lg-4 col-sm-4 col-md-4">

												<div class="form-group">
													<label class="col-md-5 control-label">Voyage</label>
													<div class="col-md-7">
														<label class="control-label text-left">{{finalloadingSummaryContainer.voyage}}</label>
													</div>
												</div>
												<div class="form-group">
													<label class="col-md-5 control-label">Vessel
														Operator</label>
													<div class="col-md-7">
														<label class="control-label">{{finalloadingSummaryContainer.vesseloperator}}</label>
													</div>
												</div>


											</div>
											<div class="col-lg-4 col-sm-4 col-md-4">

												<div class="form-group">
													<label class="col-md-5 control-label">Service</label>
													<div class="col-md-7">
														<label class="control-label text-left">{{finalloadingSummaryContainer.service}}</label>
													</div>
												</div>
												<div class="form-group">
													<label class="col-md-5 control-label">Company
														Location</label>
													<div class="col-md-7">
														<label class="control-label">{{finalloadingSummaryContainer.companyLocation}}</label>
													</div>
												</div>


											</div>

										</div>
									</div>
									<div class="row">
										<div
											class="panel-body jarvis-content col-sm-12 col-md-12 col-lg-12">
											<div class="widget-body no-padding ">

												<div class="table-responsive ">
													<div id="LoadingSummaryContainerDetails">
														<table id="dt_basic"
															class="table table-striped b-t b-light table-hover dataTable no-footer">
															<thead class="dataTables-Main-Head">
																<tr>
																	<th class="width_7" rowspan="2"></th>
																	<th class="width_7" rowspan="2">LOADING ID</th>
																	<th class="width_7" rowspan="2">BL NO</th>
																	<th class="width_7" rowspan="2">POL</th>
																	<th class="width_7" rowspan="2">POD</th>
																	<th class="width_7" rowspan="2">FPOD</th>
																	<th class="width_7" rowspan="2">MLO</th>
																	<th class="width_7" rowspan="2">SLOT A/C</th>
																	<th class="width_7" rowspan="2">SUB SLOT A/C</th>
																	<th class="width_7" rowspan="2">STACK</th>
																	<th class="width_7 text-center" colspan="12">No of
																		Containers</th>
																	<th class="width_7 text-center" colspan="3">Total</th>
																	<th class="width_7" rowspan="2">Weight</th>
																	<th class="width_7" rowspan="2">MH40</th>
																	<th class="width_7" rowspan="2">DH40</th>
																	<th class="width_7" rowspan="2">RH40</th>
																	<th class="width_7" rowspan="2">DI20</th>
																	<th class="width_7" rowspan="2">DI40</th>
																	
																	<th class="width_7" rowspan="2">DI45</th>
																	
																	<th class="width_7" rowspan="2">MI20</th>
																	<th class="width_7" rowspan="2">MI40</th>
																	
																	<th class="width_7" rowspan="2">ODO20</th>
																    <th class="width_7" rowspan="2">ODO40</th>
																    <th class="width_7" rowspan="2">OOGI20</th>
																    <th class="width_7" rowspan="2">OOGI40</th>
																
																	<th class="width_7" rowspan="2">FLEXI-20</th>
																	<th class="width_7" rowspan="2">FLEXI-40</th>
																	<th class="width_7" rowspan="2">IMC0-20</th>
																	<th class="width_7" rowspan="2">IMC0-40</th>
																	<th class="width_7" rowspan="2">OOG SL</th>

																	<th class="width_7" rowspan="2">REMARKS</th>
																	<th class="width_7" rowspan="2">Slot Status</th>


																</tr>
																<tr>
																	<th class="width_1">M20</th>
																	<th class="width_1">M40</th>
																	<th class="width_1">M45</th>
																	<th class="width_1">D20</th>
																	<th class="width_1">D40</th>
																	<th class="width_1">D45</th>
																	<th class="width_1">R20</th>
																	<th class="width_1">R40</th>
																	<th class="width_1">OOG20</th>
																	<th class="width_1">OOG40</th>
																	<th class="width_1">RI20</th>
																	<th class="width_1">RI40</th>
																	<th class="width_1">20'S</th>
																	<th class="width_1">40'S</th>
																	<th class="width_1">Total Teus</th>

																</tr>
															</thead>
															<tbody
																data-ng-repeat="(tindex,objlistLoadingSummary) in listForLoadingSummaryDetails">
																<tr>
																	<!-- 	<td class="td-actions text-center"><span> <i
																			class="fa  fa-pencil text-success text"
																			data-ng-click="expandForContainerDetails(tindex,objlistLoadingSummary,finalloadingSummaryContainer)"></i>
																	</span></td> -->
																	<td><label class="i-checks m-b-none"> <input
																			type="checkbox"
																			data-ng-model="objlistLoadingSummary.defaultcheckBoxId"
																			data-ng-change="onchangeContainerCheck1(tindex,objlistLoadingSummary.defaultcheckBoxId,objlistLoadingSummary)">
																			<i></i>
																	</label></td>

																	<td>{{ objlistLoadingSummary.loadingId }}</td>
																	<td>{{ objlistLoadingSummary.blNo }}</td>
																	<td>{{ objlistLoadingSummary.pol }}</td>
																	<td>{{ objlistLoadingSummary.pod }}</td>
																	<td>{{ objlistLoadingSummary.fpod }}</td>
																	<td>{{ objlistLoadingSummary.mloName }}</td>
																	<td>{{ objlistLoadingSummary.slotName }}</td>
																	<td>{{ objlistLoadingSummary.subSlot }}</td>
																	<td>{{ objlistLoadingSummary.stack }}</td>

																	<td class='text-right'>{{
																		objlistLoadingSummary.m20 }}</td>
																	<td class='text-right'>{{
																		objlistLoadingSummary.m40 }}</td>
																	<td class='text-right'>{{
																		objlistLoadingSummary.m45 }}</td>
																	<td class='text-right'>{{
																		objlistLoadingSummary.d20 }}</td>
																	<td class='text-right'>{{
																		objlistLoadingSummary.d40 }}</td>
																	<td class='text-right'>{{
																		objlistLoadingSummary.d45 }}</td>
																	<td class='text-right'>{{
																		objlistLoadingSummary.r20 }}</td>
																	<td class='text-right'>{{
																		objlistLoadingSummary.r40 }}</td>
																	<td class='text-right'>{{
																		objlistLoadingSummary.oog20 }}</td>
																	<td class='text-right'>{{
																		objlistLoadingSummary.oog40 }}</td>
																	<td class='text-right'>{{
																		objlistLoadingSummary.rI20 }}</td>
																	<td class='text-right'>{{
																		objlistLoadingSummary.rI40 }}</td>
																	<td class='text-right'>{{
																		objlistLoadingSummary.total20 }}</td>
																	<td class='text-right'>{{
																		objlistLoadingSummary.total40 }}</td>
																	<td class='text-right'>{{
																		objlistLoadingSummary.totalTues }}</td>
																	<td class='text-right'>{{
																		objlistLoadingSummary.weight }}</td>
																	<td class='text-right'>{{
																		objlistLoadingSummary.mH40 }}</td>
																	<td class='text-right'>{{
																		objlistLoadingSummary.dh40 }}</td>
																	<td class='text-right'>{{
																		objlistLoadingSummary.rH40 }}</td>
																	<td class='text-right'>{{
																		objlistLoadingSummary.dI20 }}</td>
																	<td class='text-right'>{{
																		objlistLoadingSummary.dI40 }}</td>
																		<td class='text-right'>{{
																		objlistLoadingSummary.dI45 }}</td>
																	<td class='text-right'>{{
																		objlistLoadingSummary.mI20 }}</td>
																	<td class='text-right'>{{
																		objlistLoadingSummary.mI40 }}</td>
																	<td class='text-right'>{{
																		objlistLoadingSummary.odo20 }}</td>
																		<td class='text-right'>{{
																		objlistLoadingSummary.odo40 }}</td>
																		<td class='text-right'>{{
																		objlistLoadingSummary.oogi20 }}</td>
																		<td class='text-right'>{{
																		objlistLoadingSummary.oogi40 }}</td>
																	<td class='text-right'>{{
																		objlistLoadingSummary.flexi20 }}</td>
																	<td class='text-right'>{{
																		objlistLoadingSummary.flexi40 }}</td>
																	<td class='text-right'>{{
																		objlistLoadingSummary.im20 }}</td>
																	<td class='text-right'>{{
																		objlistLoadingSummary.im40 }}</td>
																	<td class='text-right'>{{
																		objlistLoadingSummary.oogslotLoss }}</td>
																	<td>{{ objlistLoadingSummary.remarks }}</td>
																	<td><span
																		data-ng-if="objlistLoadingSummary.slotStatusFlag"><i
																			class='fa  fa-thumbs-up  text-success'></i></span> <span
																		data-ng-if="!objlistLoadingSummary.slotStatusFlag"><i
																			class='fa  fa-thumbs-down  text-danger-dker'></i></span></td>

																</tr>	
																<tr data-ng-if="objlistLoadingSummary.flsContavailable">
																	<td colspan="26">
																		<table
																			class="table table-striped b-t b-light table-hover dataTable no-footer">
																			<thead class="dataTables-Main-Head">
																				<tr>
																					<th  class="text-center">S.No</th>
																					<th class="text-center">Select</th>
																					<th class="text-center">CONTR NO.</th>
																					<th class="text-center">TYPE ID</th>
																					<th class="text-center">SIZE</th>
																					<th class="text-center">TYPE</th>
																					<th class="text-center">CLAS</th>
																					<th class="text-center">SET TEMP</th>
																					<th class="text-center">SLOT LOSS</th>
																					<th class="text-center">POL Seq</th>
																					<th class="text-center">POL</th>
																					<th class="text-center">POD</th>
																					<th class="text-center">FPOD</th>
																					<th class="text-center">MLO</th>
																					<th class="text-center">SLOT</th>
																					<th class="text-center">SUB SLOT</th>
																					<th class="text-center">STACK</th>
																					<th class="text-center">Remarks</th>

																				</tr>
																			</thead>
																			<tbody>
																				<tr
																					data-ng-repeat="(trIndex, objContainerDtl) in objlistLoadingSummary.finalloadingSummarContBean">
																					<td >{{objContainerDtl.slNO}}</td>
																					<td ><label class="i-checks m-b-none">
																							<input type="checkbox"
																							data-ng-model="objContainerDtl.containerMap"
																							data-ng-change="onchangeContainerCheck(tindex,trIndex,objContainerDtl.containerMap,objContainerDtl)"
																							data-ng-disabled="objContainerDtl.containerMapDisabled"
																							id="container{{trIndex}}"> <i></i>
																					</label></td>
																					<td >{{objContainerDtl.containerno}}</td>
																					<td >{{objContainerDtl.typeId}}</td>
																					<td >{{objContainerDtl.slotSize}}</td>
																					<td >{{objContainerDtl.containertype}}</td>
																					<td >{{objContainerDtl.containerClass}}</td>
																					<td style="width: 10px;">{{objContainerDtl.containerSetting}}</td>
																					<td style="width: 5px;">{{objContainerDtl.slotLoss}}</td>
																					<td style="width: 5px;">{{objContainerDtl.polSeq}}</td>
																					<td >{{objContainerDtl.pol}}</td>
																					<td >{{objContainerDtl.pod}}</td>
																					<td >{{objContainerDtl.fpod}}</td>
																					<td >{{objContainerDtl.mlo}}</td>
																					<td >{{objContainerDtl.slot}}</td>
																					<td>{{objContainerDtl.subSlot}}</td>
																					<td >{{objContainerDtl.stack}}</td>
																					<td class='w-s-no'>{{objContainerDtl.remarks}}</td>


																				</tr>

																			</tbody>
																		</table>
																	</td>
																</tr>

															</tbody>
														</table>
													</div>
												</div>
											</div>
										</div>
									</div>
									<div class="form-actions">
										<div class="row">
											<button class="btn btn-success" 
												data-ng-click="containerMap(listForLoadingSummaryDetails,globalfinalLoadingSummary.method)"
												type="button">
												<i class="fa fa-floppy-o"></i> Container Map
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
<div id="FinalLoadingSummaryDF">
	<div class="wrapper-md">
		<div class="panel panel-default panel-default-form">
			<div class="panel-heading panel-heading-form font-bold">
				<ol class="breadcrumb inline-block padding-left-10">
					<li><a>Operation</a></li>
					<li><a x-ui-sref="app.operations.loading">Loading</a></li>
					<li><a x-ui-sref="app.operations.loading.finalloadingsummary">Final
							Loading Summary</a></li>

					<li><a x-ui-sref="">DF View</a></li>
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

									<div class="col-md-5"
										style="font-size: 14px; padding: 0; color: red;">
										<span
											style="width: 15px; height: 15px; float: left; background: #98fb98 !important;"></span><span>
											* First Leg Transhipment Loading.</span><br> <span
											style="width: 15px; height: 15px; float: left; background: #33CCCC !important;"></span><span>
											* Second Leg Transhipment Loading.</span> <br> <span
											style="width: 15px; height: 15px; float: left; background: #FFA500 !important;"></span><span>
											* Third Leg Transhipment Loading.</span><br> <span
											style="width: 15px; height: 15px; float: left; background: #f0c5f8 !important;"></span><span>
											* CY/FO Loading.</span> 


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
													<li class="col-md-3 col-sm-3 col-lg-3">
														<div class="row">
															<label class="control-label col-md-8" style="width: 61%">SELECT
																ALL :</label>
															<div class="col-md-4" style="padding-left: 36px;">
																<label class="i-checks m-b-none checkbox"> <input
																	type="checkbox" data-ng-click="selectAll(selectall)"
																	data-ng-model="selectall" /><i
																	style="margin-left: -22px;"></i>
																</label>
															</div>
														</div>
													</li>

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
														<scrollable-table watch="flsmessageHeaderList" resizable>
														<table border=1 cellspacing=0 cellpadding=0
															bordercolor="#808080"
															class="table table-striped table-bordered table-hover dataTable no-footer">
															<thead class="dataTables-Main-Head">
																<tr>
																	<th class="width_5 text-center bold"
																		style="text-align: center;"
																		data-ng-repeat="column in flsmessageHeaderList "
																		data-ng-class={hide:(!column.visible)}
																		rowspan={{column.rowspan}} colspan={{column.colspan}}>{{column.title}}</th>
																</tr>
															</thead>
															<tbody id="viewLoadingSummaryDF">
															</tbody>
														</table>
														</scrollable-table>
													</div>
												</div>
											</div>
										</div>
									</div>
									<div class="widget-body no-padding margin-top-2"
										id="LoadingSummaryDetailsforSlotWithoutPOlDF">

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
									<!-- <div class="row"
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
															ng-model="finalloadingSummaryView.email" data-ng-pattern="emailFormat"
															class="form-control input-sm ">
													</div>
													<button class="btn btn-success"
														data-ng-click="sendEmail(finalloadingSummaryView,rows,subTotalRow.subTotalRowValues[0],samePol);">
														<i class="fa fa-envelope"></i> Send Email
													</button>
												</div>
											</div>
										</div>
									</div> -->
									<div class="row">
										<div class="col-sm-12 col-md-12 col-lg-12">
											<div class="col-sm-6 col-md-6 col-lg-6">
												<table class="table table-striped table-hover"
													ng-if="allocationList.length >0">
													<tbody st-table="displayedCollection"
														st-safe-src="allocationList">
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
											<!-- <button class="btn btn-success" class="printsa"
												data-ng-click="printfloadingsummary()" type="button">
												<i class="fa fa-print"></i> Print
											</button>

											<button id="exportXl" class="btn btn-primary"
												data-ng-click="Exportfloadingsummary(finalloadingSummaryView,rows,subTotalRow.subTotalRowValues[0],samePol)"
												type="button">
												<i class="fa fa-print"></i> Export
											</button> -->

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

<script type="text/ng-template" id="rowAuditPopup">
	<div class="modal-header">
		<h4 class="font-bold">Booking / Loading Trail</h4>
	</div>
	<div class="modal-body">
		<div class="table-responsive">
			<table
				class="table table-striped table-bordered table-hover dataTable no-footer">
				<tbody>
					<tr>
						<td class="width_2 bold">Loading ID</td>
						<td class="width_3">{{rowAudit.loadingId}}</td>
						<td class="width_2 bold">BL No</td>
						<td class="width_3">{{rowAudit.blNo}}</td>
					</tr>
					<tr>
						<td class="width_2 bold">Booking Detail ID</td>
						<td class="width_3" colspan="3">{{rowAudit.bookDetailId}}</td>
					</tr>
					<tr data-ng-if="rowAuditFound">
						<td class="width_2 bold">Booking Created</td>
						<td class="width_3">{{rowAudit.bookingCreatedDt}}</td>
						<td class="width_2 bold">By</td>
						<td class="width_3">{{rowAudit.bookingCreatedBy}}</td>
					</tr>
					<tr data-ng-if="rowAuditFound">
						<td class="width_2 bold">Loading Created</td>
						<td class="width_3">{{rowAudit.loadingCreatedDt}}</td>
						<td class="width_2 bold">By</td>
						<td class="width_3">{{rowAudit.loadingCreatedBy}}</td>
					</tr>
					<tr data-ng-if="rowAuditFound">
						<td class="width_2 bold">Loading Approved</td>
						<td class="width_3">{{rowAudit.loadingApprovedDt}}</td>
						<td class="width_2 bold">By</td>
						<td class="width_3">{{rowAudit.loadingApprovedBy}}</td>
					</tr>
					<tr data-ng-if="rowAuditFound">
						<td class="width_2 bold">Sailing Date</td>
						<td class="width_3" colspan="3">{{rowAudit.sailingDt}}</td>
					</tr>
					<tr data-ng-if="!rowAuditFound">
						<td colspan="4">No booking / loading trail found for this row.</td>
					</tr>
				</tbody>
			</table>
		</div>
	</div>
	<div class="modal-footer">
		<button type="button" class="btn btn-default"
			data-ng-click="closeRowAudit()">Close</button>
	</div>
</script>
<script type="text/ng-template" id="containerPopup">

	<div class="model-lg">
		<div class="modal-header"></div>
		<div class="modal-body">
			<div class="table-responsive ">
				<table id="dt_basic"
					class="table table-striped table-bordered table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th>S.No</th>
							<th>Select</th>
							<th>CONTR NO.</th>
							<th>TYPE ID</th>
							<th>SIZE</th>
							<th>TYPE</th>
							<th>CLAS</th>
							<th>SET TEMP</th>
							<th>SLOT LOSS</th>
							<th>POL</th>
							<th>POD</th>
							<th>FPOD</th>
							<th>MLO</th>
							<th>SLOT</th>
							<th>SUB SLOT</th>
							<th>STACK</th>
							<th>POL Seq</th>

						</tr>
					</thead>
					<tbody>
						<tr ng-repeat="(trIndex, objLoadingSummary) in rowContainerList">
							<td>{{objLoadingSummary.slNO}}</td>
							<td><label class="i-checks m-b-none"> <input
									type="checkbox" ng-mmodel="objLoadingSummary.containerMap">
									<i></i>
							</label></td>
							<td>{{objLoadingSummary.containerno}}</td>
							<td>{{objLoadingSummary.typeId}}</td>
							<td>{{objLoadingSummary.slotSize}}</td>
							<td>{{objLoadingSummary.containertype}}</td>
							<td>{{objLoadingSummary.containerClass}}</td>
							<td>{{objLoadingSummary.containerSetting}}</td>
							<td>{{objLoadingSummary.slotLoss}}</td>
							<td>{{objLoadingSummary.pol}}</td>
							<td>{{objLoadingSummary.pod}}</td>
							<td>{{objLoadingSummary.fpod}}</td>
							<td>{{objLoadingSummary.mlo}}</td>
							<td>{{objLoadingSummary.slot}}</td>
							<td>{{objLoadingSummary.subSlot}}</td>
							<td>{{objLoadingSummary.stack}}</td>
							<td>{{objLoadingSummary.polSeq}}</td>


						</tr>

					</tbody>
				</table>
			</div>
			<div class="modal-footer">
				<button type="button" class="btn btn-default "
					data-ng-click="closeContainerDialog()">Close</button>
			</div>

		</div>
	</div>
</div>
</div>
  </script>
