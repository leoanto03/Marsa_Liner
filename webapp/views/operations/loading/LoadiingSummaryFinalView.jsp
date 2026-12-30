<style>
.subcolor {
	background: #42a5f5 !important;
	color: #fff !important;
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

.ls_flag_Color {
	background: #dff7bb !important;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Operation</a></li>
				<li><a x-ui-sref="app.operations.loading">Loading</a></li>
				<li><a x-ui-sref="app.operations.loading.loadingsummary">Loading
						Summary</a></li>
				<li><a x-ui-sref="">Loading Summary View</a></li>
			</ol>
		</div>
		<div class="panel-body">

			<section widget-grid id="widget-grid">
				<div class="row">
					<article class="col-sm-12">

						<div class="panel-body">
							<form class="form-horizontal" name="loadingSummaryViewForm"
								novalidate>
								<div class="row">
									<div class="col-lg-12">
										<div class="col-sm-12 col-md-3 col-lg-3">

											<div class="form-group">
												<label class="col-md-5 control-label">Vessel</label>
												<div class="col-md-7">
													<label class="padding-left-10 control-label">{{loadingSummaryView.vesselName}}</label>
												</div>
											</div>
										</div>
										<div class="col-sm-12 col-md-3 col-lg-3">

											<div class="form-group">
												<label class="col-md-5 control-label">Voyage</label>
												<div class="col-md-7">
													<label class="col-md-15 control-label text-left">{{loadingSummaryView.voyage}}</label>
												</div>
											</div>


										</div>
										<div class="col-sm-12 col-md-3 col-lg-3">

											<div class="form-group">
												<label class="col-md-5 control-label">POL</label>
												<div class="col-md-7">
													<label class="col-md-15 control-label text-left">{{loadingSummaryView.pol}}</label>
												</div>
											</div>


										</div>
										<div class="col-sm-12 col-md-3 col-lg-3">

											<div class="form-group">
												<label class="col-md-5 control-label">Rotation No:</label>
												<div class="col-md-7"></div>
											</div>


										</div>


									</div>
									<div class="col-lg-12">
										<div class="col-sm-12 col-md-4 col-lg-4">
											<div class="form-group">
												<label class="col-md-4 control-label">Sailing Date</label>
												<div class="col-md-7">
													<label class="control-label">{{loadingSummaryView.sailingDate}}</label>
												</div>
											</div>


										</div>
									</div>
								</div>

								<div class="col-md-5"
									style="font-size: 14px; padding: 0; color: red;">
									<span
										style="width: 15px; height: 15px; float: left; background: #dff7bb !important;"></span><span>
										*Loading's are Approved.</span><br>
								</div>
								<div data-ng-if="messageHeaderList.length > 0">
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
																data-ng-model="selectall" /><i style="margin-left: -12px;"></i>
															</label>
														</div>
													</div>
												</li>
												<li data-ng-repeat="column in messageHeaderList"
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
											<scrollable-table watch="messageHeaderList" resizable>
												<div id="LoadingSummaryDetails">
													<table border=1 cellspacing=0 cellpadding=0
														bordercolor="#808080"
														class="table table-striped table-bordered table-hover dataTable no-footer custom-tcolor">
														<thead class="dataTables-Main-Head">
															<tr>

																<th class="width_5 text-center bold"
																	style="text-align: center;"
																	data-ng-repeat="column in messageHeaderList "
																	data-ng-class={hide:(!column.visible)}
																	rowspan={{column.rowspan}} colspan={{column.colspan}}>{{column.title}}</th>
															</tr>

														</thead>
														<tbody id="viewLoadingSummary">
														</tbody>
													</table>
												</div>
												</scrollable-table>
											</div>
										</div>

									</div>
								</div>
								<div class="widget-body no-padding margin-top-2"
									id="LoadingSummaryDetailsforSlot" data-ng-show="slotDetails">
									<table style="width: 100%" align="center" class="">
										<tr>
											<td>
												<table bgcolor=white>
													<tr>
														<td>
															<table class="" cellspacing="0" cellpadding="0"
																bordercolor="#808080" border="1" bgcolor="#ffffff">

																<tr class="subcolor">
																	<td class="text-center" rowspan=2><span class=bold>POL</span></td>
																	<td class="text-center" rowspan=2><span class=bold>POD</span></td>
																	<th class="text-center" colspan=4
																		data-ng-repeat="objSlotvalue in slotList"><span
																		class="bold">{{objSlotvalue.slotName}}</span></th>
																	<th colspan=4 class="text-center"><span
																		class="bold">Total</span></th>
																</tr>
																<tr class="subcolor">
																	<td class="text-center padding-both-side-2"
																		data-ng-repeat-start="objSlotvalue in slotList"><span
																		class="bold">{{objSlotvalue.column20 }}</span></td>
																	<td class="text-center padding-both-side-2"><span
																		class="bold">{{objSlotvalue.column40}}</span></td>
																	<td class="text-center padding-both-side-2"><span
																		class="bold">{{objSlotvalue.columntotal}}</span></td>
																	<td class="text-center padding-both-side-2"
																		data-ng-repeat-end><span class="bold">{{objSlotvalue.columnWeight}}</span></td>
																	<td class="text-center padding-both-side-2"><span
																		class="bold">20'S</span></td>
																	<td class="text-center padding-both-side-2"><span
																		class="bold">40'S</span></td>
																	<td class="text-center padding-both-side-2"><span
																		class="bold">Total Teus</span></td>
																	<td class="text-center padding-both-side-2"><span
																		class="bold">Weight</span></td>

																</tr>


																<tr data-ng-repeat="objValues in  rows">
																	<td class='text-center'>{{objValues.pol}}</td>
																	<td class='text-center'>{{objValues.pod}}</td>
																	<td
																		data-ng-repeat-start="slotListvalues in objValues.slotList track by $index"
																		class='text-right' style='text-align: right;'>
																		{{slotListvalues.total20}}</td>
																	<td class='text-right' style='text-align: right;'>{{slotListvalues.tota40}}</td>
																	<td class='text-right' style='text-align: right;'>{{slotListvalues.totaltues}}</td>
																	<td data-ng-repeat-end class='text-right'
																		style='text-align: right;'>{{slotListvalues.totalweight}}</td>
																	<td class='text-right' style='text-align: right;'>{{objValues.finaltotal20}}</td>
																	<td class='text-right' style='text-align: right;'>{{objValues.finaltotal40}}</td>
																	<td class='text-right' style='text-align: right;'>{{objValues.finaltotaltues}}</td>
																	<td class='text-right' style='text-align: right;'>{{objValues.finaltotalweight}}</td>
																</tr>

																<tr class="table_custom1Colors" style='color: green;'>
																	<td colspan=2>Sub Total For {{subTotalRow.pol}}</td>
																	<td class='text-right' style='text-align: right;'
																		data-ng-repeat-start="slotfinalListvalues in subTotalRow.subTotalRowValues[0] ">{{slotfinalListvalues.total20}}</td>
																	<td class='text-right' style='text-align: right;'>{{slotfinalListvalues.tota40}}</td>
																	<td class='text-right' style='text-align: right;'>{{slotfinalListvalues.totaltues}}</td>
																	<td data-ng-repeat-end class='text-right'
																		style='text-align: right;'>{{slotfinalListvalues.totalweight}}</td>
																	<td class='text-right' style='text-align: right;'>{{subTotalRow.finalt20}}</td>
																	<td class='text-right' style='text-align: right;'>{{subTotalRow.finalt40}}</td>
																	<td class='text-right' style='text-align: right;'>{{subTotalRow.finaltot}}</td>
																	<td class='text-right' style='text-align: right;'>{{subTotalRow.finalweight}}</td>

																</tr>
																<tr class="table_customGrandTotalColor"
																	style='color: blue;'>
																	<td colspan=2>Grand Total</td>
																	<td
																		data-ng-repeat-start="slotfinalListvalues in subTotalRow.subTotalRowValues[0] "
																		class='text-right' style='text-align: right;'>{{slotfinalListvalues.total20}}</td>
																	<td class='text-right' style='text-align: right;'>{{slotfinalListvalues.tota40}}</td>
																	<td class='text-right' style='text-align: right;'>{{slotfinalListvalues.totaltues}}</td>
																	<td data-ng-repeat-end class='text-right'
																		style='text-align: right;'>{{slotfinalListvalues.totalweight}}</td>
																	<td class='text-right' style='text-align: right;'>{{subTotalRow.finalt20}}</td>
																	<td class='text-right' style='text-align: right;'>{{subTotalRow.finalt40}}</td>
																	<td class='text-right' style='text-align: right;'>{{subTotalRow.finaltot}}</td>
																	<td class='text-right' style='text-align: right;'>{{subTotalRow.finalweight}}</td>
																</tr>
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
									data-ng-if="masterLoadingSummaryList.length > 0">
									<div class="col-md-12">
										<div class="col-md-6">
											<div class="form-group">
												<label class="col-md-4 control-label">File Name</label>
												<div class="col-md-5">
													<input type="text"
														data-ng-model="loadingSummaryView.fileName"
														class="form-control input-sm ">
												</div>
											</div>
										</div>
										<div class="col-md-6">
											<div class="form-group">
												<label class="col-md-4 control-label">Email Id</label>
												<div class="col-md-5">
													<input type="text" data-ng-model="loadingSummaryView.email"
														class="form-control input-sm" data-ng-pattern="emailFormat"/>
												</div>
												<button class="btn btn-success"
													data-ng-click="sendEmail(loadingSummaryView,rows,subTotalRow.subTotalRowValues[0]);">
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
															Allocation ({{loadingSummaryView.vessel}})</th>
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
										<div class="col-sm-6 col-md-6 col-lg-6">
											<div id="container"></div>
										</div>

									</div>
								</div>
								<table ng-if=" allocationList.length == 0">
									<tr>
										<td><B>No Allocation Found</B></td>
									</tr>
								</table>

								<div class="form-actions">
									<div class="row">
										<button class="btn btn-success"
											data-ng-click="printloadingsummary(loadingSummaryView)"
											type="button">
											<i class="fa fa-print"></i> Print
										</button>
										<button id="exportXl" class="btn btn-success"
											data-ng-click="Exportloadingsummary(loadingSummaryView,rows,subTotalRow.subTotalRowValues[0])"
											type="button">
											<i class="fa fa-print"></i> Export
										</button>

										<button class="btn btn-danger"
											data-ng-click="cancelloadingsummary()" type="button">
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
