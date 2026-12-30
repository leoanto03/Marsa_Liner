<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Operation</a></li>
				<li><a x-ui-sref="app.operations.loading">Loading</a></li>
				<li><a x-ui-sref="app.operations.loading.loadingsummary">Loading Summary</a></li>
				<li data-ng-if="loadingSummaryAdminValidate.isAdminUnlock"><a x-ui-sref="">Admin Unlock</a></li>
				<li data-ng-if="loadingSummaryAdminValidate.isAdminUnlockApprove"><a x-ui-sref="">Admin Unlock Approve</a></li>
			</ol>
		</div>
		<div class="panel-body">

			<section widget-grid id="widget-grid">
				<div class="row">
					<article class="col-sm-12">

						<div class="panel-body">
							<form class="form-horizontal" name="loadingSummaryAdminForm"
								novalidate>
								<div class="row">
									<div class="col-lg-12">
										<div class="col-sm-12 col-md-3 col-lg-3">

											<div class="form-group">
												<label class="col-md-5 control-label">Vessel</label>
												<div class="col-md-7">
													 <label	class="col-md-5 control-label" >{{loadingSummaryAdmin.vessel}}</label></div>
											</div>
										</div>
										<div class="col-sm-12 col-md-3 col-lg-3">

											<div class="form-group">
												<label class="col-md-5 control-label">Voyage</label>
												<div class="col-md-7">
													<label class="col-md-15 control-label text-left">{{loadingSummaryAdmin.voyage}}</label>
												</div>
											</div>


										</div>
										<div class="col-sm-12 col-md-3 col-lg-3">

											<div class="form-group">
												<label class="col-md-5 control-label">POL</label>
												<div class="col-md-7">
													<label class="col-md-15 control-label text-left">{{loadingSummaryAdmin.pol}}</label>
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
									</div>
									<div class="col-lg-12">
										<div class="col-sm-12 col-md-4 col-lg-4">

											<div class="form-group">
												<label class="col-md-4 control-label">Sailing Date</label>
												<div class="col-md-7"  data-ng-show="!sailindateNtExist">
													<div class="input-group input-append date"
														>
														<!-- <input type="text" class="form-control input-sm"
															name="sailingDate" id="sailingDate"
															ng-model="loadingSummaryAdmin.sailingDate"
															placeholder='dd/mm/yyyy' /> <span
															class="input-group-addon add-on"><span
															class="glyphicon glyphicon-calendar"></span></span> -->
															<!-- <bootstrapdatetimepicker  property="loadingSummaryAdmin.sailingDate" id="sailingDate"></bootstrapdatetimepicker> -->
															<ng-bs3-datepicker data-ng-model="loadingSummaryAdmin.sailingDate" date-format="DD/MM/YYYY HH:mm"  />
															
													</div>
												</div>
												<div class="col-md-7"  data-ng-show="sailindateNtExist">
												<div class="col-md-7">
														<input type="text" class="form-control input-sm"
															name="sailingDate" id="sailingDate"
															ng-model="loadingSummaryAdmin.sailingDate"
															placeholder='dd/mm/yyyy' readonly/> 
													
												</div>
										 
											
												</div>
												
											</div>


										</div>
								</div>
								<div class="row">
									<div class="col-sm-12 col-md-12 col-lg-12" id="validAdminUnlock">
										<div class="col-lg-12" >
										<div class="col-sm-12 col-md-4 col-lg-4">
											<div class="form-group">
												<div class="col-md-7 p-t-6">
													<label class="i-checks m-b-none"> <input
														type="checkbox" data-ng-model="globalCheck"
														data-ng-click="globalCheckBox1(globalCheck)"> <i></i><span class="padder-md">Check All</span></label>
												</div>
											</div>
										</div>
									</div>
										<div class="well book-widget-well">
												<div style="overflow: scroll; height: 375px; width: 100%;overflow-x: hidden; overflow-y: hidden;">
											<div id="loadingSummaryAdminUnlockHandson" class="handsontable"></div>
										</div>
									</div>	
									</div>
										<div class="col-sm-12 col-md-12 col-lg-12" id="validAdminUnlockApprove">
										<div class="col-lg-12" >
										<div class="col-sm-12 col-md-4 col-lg-4">
											<div class="form-group">
												<div class="col-md-7 p-t-6">
													<label class="i-checks m-b-none"> <input
														type="checkbox" data-ng-model="globalCheck"
														data-ng-click="globalCheckBox1(globalCheck)"> <i></i><span class="padder-md">Check All</span></label>
												</div>
											</div>
										</div>
									</div>
										<div class="well book-widget-well">
												<div style="overflow: scroll; height: 375px; width: 100%;overflow-x: hidden; overflow-y: hidden;">
											<div id="loadingSummaryAdminUnlockApproveHandson" class="handsontable"></div>
										</div>
										</div>
									</div>			
								</div>
								<div class="form-actions">
									<div class="row">
										<div class="col-md-12" data-ng-if="loadingSummaryAdminValidate.isAdminUnlock">
											<button class="btn btn-success"	 type="submit"
												data-ng-click="loadDraftModifyLoadingSummary(loadingSummaryAdmin,'adminUnlock')">
												<i class="fa fa-save"></i> Draft Modify
											</button>
												<button class="btn btn-danger" ng-click="cancelloadingsummary()"
												type="button">
												<i class="fa fa-close"></i> Cancel
											</button>
										</div>
										<div class="col-md-12" data-ng-if="loadingSummaryAdminValidate.isAdminUnlockApprove">
											<button class="btn btn-success"	 type="submit"
												data-ng-click="loadDraftModifyLoadingSummary(loadingSummaryAdmin,'adminUnlockApprove')">
												<i class="fa fa-save"></i> Modify
											</button>
											
											<button class="btn btn-success"	 type="submit"
												data-ng-click="viewAdminUnlockOldDraft(loadingSummaryAdmin)">
												<i class="fa fa-eye"></i> View Old Data
											</button>
											<button class="btn btn-success"
											data-ng-click="printloadingsummary()"
											type="button">
											<i class="fa fa-print"></i> Print
											</button>
												<button class="btn btn-danger" ng-click="cancelloadingsummary()"
												type="button">
												<i class="fa fa-close"></i> Cancel
											</button>
										</div>
										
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
<!-- <button data-ng-click="viewAdminUnlockOldDraft(loadingSummaryAdmin)" id="openBtn" data-toggle="modal" class="btn btn-default">Modal</button> -->

<!-- <tr  ng-class-odd="'oddLoading'" ng-class-even="'evenLoading'" ng-repeat="(trIndex, objLoadingSummary) in rowCollection"> -->
<script type="text/ng-template" id="openBtn">
<style>
.table>tbody>tr>td, .table>tfoot>tr>td {
	padding: 4px 10px;
	font-size: 11px;
}

.table>thead>tr>th {
	padding: 0px 10px 0px 10px;
	font-size: 11px;
}
</style>
<div class="modal-header">
	<h3 class="modal-title">Old Loading Summary Values</h3>
</div>
<div class="modal-body">
	<div class="row">
		<div class="panel-body jarvis-content col-sm-12 col-md-12 col-lg-12">
			<div class="widget-body no-padding ">
				<div class="table-responsive ">
				<scrollable-table watch="rowCollection" resizable>
					<table id="dt_basic"
						class="table table-striped table-bordered table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr>
								<th class="width_1" rowspan="2">Loading Id</th>
								<th class="width_1" rowspan="2">Sailing Date</th>
								<th class="width_1" rowspan="2">MLO</th>
								<th class="width_1" rowspan="2">POL</th>
								<th class="width_1" rowspan="2">POD</th>
								<th class="width_1" rowspan="2">SLOT ACCOUNT</th>
								<th class="width_1" rowspan="2">SUB SLOT</th>
								<th class="width_7 text-center" colspan="12">No of
									Containers</th>
								<th class="width_7 text-center" colspan="3">Totals</th>
								<th class="width_1" rowspan="2">Weight</th>
								<th class="width_1" rowspan="2">MH40</th>
								<th class="width_1" rowspan="2">DH40</th>
								<th class="width_1" rowspan="2">RH40</th>
								<th class="width_1" rowspan="2">DI20</th>
								<th class="width_1" rowspan="2">DI40</th>

								<th class="width_1" rowspan="2">DI45</th>

								<th class="width_1" rowspan="2">MI20</th>
								<th class="width_1" rowspan="2">MI40</th>

								<th class="width_1" rowspan="2">ODO20</th>
								<th class="width_1" rowspan="2">ODO40</th>
								<th class="width_1" rowspan="2">OOGI20</th>
								<th class="width_1" rowspan="2">OOGI40</th>

								<th class="width_1" rowspan="2">FLEXI-20</th>
								<th class="width_1" rowspan="2">FLEXI-40</th>
								<th class="width_1" rowspan="2">IM51-20</th>
								<th class="width_1" rowspan="2">IM51-40</th>
								<th class="width_1" rowspan="2">OOG SLOT LOSS</th>
								<th class="width_1" rowspan="2">REMARKS</th>
								<th class="width_1" rowspan="2">WO</th>
								<th class="width_1" rowspan="2">STACK</th>
								<th class="width_1" rowspan="2">INVOICE TO</th>
								<th class="width_1" rowspan="2">IMCHARGE</th>
								<th class="width_1" rowspan="2">SHIPMENT</th>
								<th class="width_1" rowspan="2">SPECIAL</th>
								<th class="width_1" rowspan="2">BILLING TERMS</th>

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
						<tbody>

							<tr
								data-ng-repeat="(trIndex, objLoadingSummary) in rowCollection">
								<td>{{objLoadingSummary.loadingId}}</td>
								<td
									data-ng-class="(trIndex%2 == 0) ? '' : (rowCollection[trIndex].sailingDate === rowCollection[trIndex-1].sailingDate ? '' : 'draftTable') ">{{objLoadingSummary.sailingDate}}</td>
								<td>{{objLoadingSummary.mloName}}</td>
								<td>{{objLoadingSummary.pol}}</td>
								<td>{{objLoadingSummary.pod}}</td>
								<td>{{objLoadingSummary.slotName}}</td>
								<td>{{objLoadingSummary.subSlot}}</td>
								<td
									data-ng-class="(trIndex%2 == 0) ? '' : (rowCollection[trIndex].m20 === rowCollection[trIndex-1].m20 ? '' : 'draftTable') ">{{objLoadingSummary.m20}}</td>
								<td
									data-ng-class="(trIndex%2 == 0) ? '' : (rowCollection[trIndex].m40 === rowCollection[trIndex-1].m40 ? '' : 'draftTable') ">{{objLoadingSummary.m40}}</td>
								<td
									data-ng-class="(trIndex%2 == 0) ? '' : (rowCollection[trIndex].m45 === rowCollection[trIndex-1].m45 ? '' : 'draftTable') ">{{objLoadingSummary.m45}}</td>
								<td
									data-ng-class="(trIndex%2 == 0) ? '' : (rowCollection[trIndex].d20 === rowCollection[trIndex-1].d20 ? '' : 'draftTable') ">{{objLoadingSummary.d20}}</td>
								<td
									data-ng-class="(trIndex%2 == 0) ? '' : (rowCollection[trIndex].d40 === rowCollection[trIndex-1].d40 ? '' : 'draftTable') ">{{objLoadingSummary.d40}}</td>
								<td
									data-ng-class="(trIndex%2 == 0) ? '' : (rowCollection[trIndex].d45 === rowCollection[trIndex-1].d45 ? '' : 'draftTable') ">{{objLoadingSummary.d45}}</td>
								<td
									data-ng-class="(trIndex%2 == 0) ? '' : (rowCollection[trIndex].r20 === rowCollection[trIndex-1].r20 ? '' : 'draftTable') ">{{objLoadingSummary.r20}}</td>
								<td
									data-ng-class="(trIndex%2 == 0) ? '' : (rowCollection[trIndex].r40 === rowCollection[trIndex-1].r40 ? '' : 'draftTable') ">{{objLoadingSummary.r40}}</td>
								<td
									data-ng-class="(trIndex%2 == 0) ? '' : (rowCollection[trIndex].oog20 === rowCollection[trIndex-1].oog20 ? '' : 'draftTable') ">{{objLoadingSummary.oog20}}</td>
								<td
									data-ng-class="(trIndex%2 == 0) ? '' : (rowCollection[trIndex].oog40 === rowCollection[trIndex-1].oog40 ? '' : 'draftTable') ">{{objLoadingSummary.oog40}}</td>
								<td
									data-ng-class="(trIndex%2 == 0) ? '' : (rowCollection[trIndex].rI20 === rowCollection[trIndex-1].rI20 ? '' : 'draftTable') ">{{objLoadingSummary.rI20}}</td>
								<td
									data-ng-class="(trIndex%2 == 0) ? '' : (rowCollection[trIndex].rI40 === rowCollection[trIndex-1].rI40 ? '' : 'draftTable') ">{{objLoadingSummary.rI40}}</td>
								<td
									data-ng-class="(trIndex%2 == 0) ? '' : (rowCollection[trIndex].total20 === rowCollection[trIndex-1].total20 ? '' : 'draftTable') ">{{objLoadingSummary.total20}}</td>
								<td
									data-ng-class="(trIndex%2 == 0) ? '' : (rowCollection[trIndex].total40 === rowCollection[trIndex-1].total40 ? '' : 'draftTable') ">{{objLoadingSummary.total40}}</td>
								<td
									data-ng-class="(trIndex%2 == 0) ? '' : (rowCollection[trIndex].totalTues === rowCollection[trIndex-1].totalTues ? '' : 'draftTable') ">{{objLoadingSummary.totalTues}}</td>
								<td
									data-ng-class="(trIndex%2 == 0) ? '' : (rowCollection[trIndex].weight === rowCollection[trIndex-1].weight ? '' : 'draftTable') ">{{objLoadingSummary.weight}}</td>
								<td
									data-ng-class="(trIndex%2 == 0) ? '' : (rowCollection[trIndex].mH40 === rowCollection[trIndex-1].mH40 ? '' : 'draftTable') ">{{objLoadingSummary.mH40}}</td>
								<td
									data-ng-class="(trIndex%2 == 0) ? '' : (rowCollection[trIndex].dh40 === rowCollection[trIndex-1].dh40 ? '' : 'draftTable') ">{{objLoadingSummary.dh40}}</td>
								<td
									data-ng-class="(trIndex%2 == 0) ? '' : (rowCollection[trIndex].rH40 === rowCollection[trIndex-1].rH40 ? '' : 'draftTable') ">{{objLoadingSummary.rH40}}</td>
								<td
									data-ng-class="(trIndex%2 == 0) ? '' : (rowCollection[trIndex].dI20 === rowCollection[trIndex-1].dI20 ? '' : 'draftTable') ">{{objLoadingSummary.dI20}}</td>
								<td
									data-ng-class="(trIndex%2 == 0) ? '' : (rowCollection[trIndex].dI40 === rowCollection[trIndex-1].dI40 ? '' : 'draftTable') ">{{objLoadingSummary.dI40}}</td>
								<td
									data-ng-class="(trIndex%2 == 0) ? '' : (rowCollection[trIndex].dI45 === rowCollection[trIndex-1].dI45 ? '' : 'draftTable') ">{{objLoadingSummary.dI45}}</td>


								<td
									data-ng-class="(trIndex%2 == 0) ? '' : (rowCollection[trIndex].mI20 === rowCollection[trIndex-1].mI20 ? '' : 'draftTable') ">{{objLoadingSummary.mI20}}</td>
								<td
									data-ng-class="(trIndex%2 == 0) ? '' : (rowCollection[trIndex].mI40 === rowCollection[trIndex-1].mI40 ? '' : 'draftTable') ">{{objLoadingSummary.mI40}}</td>



								<td
									data-ng-class="(trIndex%2 == 0) ? '' : (rowCollection[trIndex].odo20 === rowCollection[trIndex-1].odo20 ? '' : 'draftTable') ">{{objLoadingSummary.odo20}}</td>
								<td
									data-ng-class="(trIndex%2 == 0) ? '' : (rowCollection[trIndex].odo40 === rowCollection[trIndex-1].odo40 ? '' : 'draftTable') ">{{objLoadingSummary.odo40}}</td>
								<td
									data-ng-class="(trIndex%2 == 0) ? '' : (rowCollection[trIndex].oogi20 === rowCollection[trIndex-1].oogi20 ? '' : 'draftTable') ">{{objLoadingSummary.oogi20}}</td>
								<td
									data-ng-class="(trIndex%2 == 0) ? '' : (rowCollection[trIndex].oogi40 === rowCollection[trIndex-1].oogi40 ? '' : 'draftTable') ">{{objLoadingSummary.oogi40}}</td>



								<td
									data-ng-class="(trIndex%2 == 0) ? '' : (rowCollection[trIndex].flexi20 === rowCollection[trIndex-1].flexi20 ? '' : 'draftTable') ">{{objLoadingSummary.flexi20}}</td>
								<td
									data-ng-class="(trIndex%2 == 0) ? '' : (rowCollection[trIndex].flexi40 === rowCollection[trIndex-1].flexi40 ? '' : 'draftTable') ">{{objLoadingSummary.flexi40}}</td>
								<td
									data-ng-class="(trIndex%2 == 0) ? '' : (rowCollection[trIndex].im20 === rowCollection[trIndex-1].im20 ? '' : 'draftTable') ">{{objLoadingSummary.im20}}</td>
								<td
									data-ng-class="(trIndex%2 == 0) ? '' : (rowCollection[trIndex].im40 === rowCollection[trIndex-1].im40 ? '' : 'draftTable') ">{{objLoadingSummary.im40}}</td>
								<td
									data-ng-class="(trIndex%2 == 0) ? '' : (rowCollection[trIndex].oogslotLoss === rowCollection[trIndex-1].oogslotLoss ? '' : 'draftTable') ">{{objLoadingSummary.oogslotLoss}}</td>
								<td data-ng-class="(trIndex%2 == 0) ? '' : (rowCollection[trIndex].remarks === rowCollection[trIndex-1].remarks ? '' : 'draftTable') ">{{objLoadingSummary.remarks}}</td>
								<td>{{objLoadingSummary.woNumber}}</td>
								<td>{{objLoadingSummary.stack}}</td>
								<td>{{objLoadingSummary.invoiceTo}}</td>
								<td>{{objLoadingSummary.imCharge}}</td>
								<td data-ng-class="(trIndex%2 == 0) ? '' : (rowCollection[trIndex].shipment === rowCollection[trIndex-1].shipment ? '' : 'draftTable') ">{{objLoadingSummary.shipment}}</td>
								<td data-ng-class="(trIndex%2 == 0) ? '' : (rowCollection[trIndex].special === rowCollection[trIndex-1].special ? '' : 'draftTable') ">{{objLoadingSummary.special}}</td>
								<td>{{objLoadingSummary.billingTerms}}</td>
							</tr>

						</tbody>
					</table>
					<scrollable-table>
				</div>
			</div>
		</div>
	</div>
</div>
<div class="col-md-5" style="font-size: 14px; padding: 0; color: red;">
<span style="width: 15px; height: 15px; float: left; background: #dff7bb !important;"></span><span>
*The Modifed Loading's.</span><br>
</div>
<div class="modal-footer">
					<button class="btn btn-danger"
						data-ng-click="closeOldRecordsDialog()" type="button">
						<i class="fa fa-close"></i> Back To List
					</button>
</div>

</script>
