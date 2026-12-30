<style>
#adminApprove .table>tbody>tr>td, .table>tfoot>tr>td {
	padding: 4px 20px;
	font-size: 12px;
}

#adminApprove .table>thead>tr>th {
	padding: 0px 16px 0px 16px;
	font-size: 11px;
}

.subcolor1 {
	background: #42a5f5 !important;
	color: #fff !important;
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
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Operation</a></li>
				<li><a x-ui-sref="app.operations.loading">Loading</a></li>
				<li><a x-ui-sref="app.operations.loading.loadingsummary">Loading
						Summary</a></li>
				<li data-ng-if="loadingSummaryValidate.isEdit"><a x-ui-sref="">Edit</a></li>
				<li data-ng-if="loadingSummaryValidate.isView"><a x-ui-sref="">Approve</a></li>
				<li data-ng-if="loadingSummaryValidate.isAdminView"><a
					x-ui-sref="">Admin Approve</a></li>
			</ol>
		</div>
		<div class="panel-body">
			<section widget-grid id="widget-grid">
				<div class="row">
					<article class="col-sm-12">
						<div class="panel-body">
							<form class="form-horizontal" name="loadingSummaryviewForm"
								novalidate>
								<div data-ng-if="!loadingSummaryValidate.isAdminView">
									<div class="row">
										<div class="col-lg-12">
											<div class="col-sm-12 col-md-3 col-lg-3">

												<div class="form-group">
													<label class="col-md-5 control-label">Vessel</label>
													<div class="col-md-7">
														<label class="col-md-5 control-label">{{loadingSummaryAdd.vessel}}</label>
													</div>
												</div>
											</div>
											<div class="col-sm-12 col-md-3 col-lg-3">
												<div class="form-group">
													<label class="col-md-5 control-label">Voyage</label>
													<div class="col-md-7">
														<label class="col-md-15 control-label text-left">{{loadingSummaryAdd.voyage}}</label>
													</div>
												</div>
											</div>
											<div class="col-sm-12 col-md-3 col-lg-3">

												<div class="form-group">
													<label class="col-md-5 control-label">POL</label>
													<div class="col-md-7">
														<label class="col-md-15 control-label text-left">{{loadingSummaryAdd.pol}}</label>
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
												<div class="form-group" id="isView">
													<label class="col-md-4 control-label">Sailing Date</label>
													<div class="col-md-7">
														<input type="text" class="form-control input-sm"
															name="sailingDate" id="sailingDate"
															ng-model="loadingSummaryAdd.sailingDate"
															placeholder='dd/mm/yyyy' readonly />
													</div>
												</div>
												<div class="form-group" id="isEdit">
													<label class="col-md-4 control-label">Sailing Date</label>
													<div class="col-md-7">
														<div class="input-group input-append date"
															id="validSailingDates">
															<bootstrapdatetimepicker
																property="loadingSummaryAdd.sailingDate"
																id="sailingDate"></bootstrapdatetimepicker>
														</div>
													</div>

												</div>
											</div>
										</div>
									</div>
									<div class="row" data-ng-if="loadingSummaryValidate.isView">
										<div
											class="panel-body jarvis-content col-sm-12 col-md-12 col-lg-12">
											<div class="widget-body no-padding ">
												<div class="table-responsive ">
												<scrollable-table watch="rowCollectionView" resizable>
													<table id="dt_basic"
														class="table table-striped table-bordered table-hover dataTable no-footer">
														<thead class="dataTables-Main-Head">
															<tr>
																<th class="width_12" rowspan="2"><label
																	class="i-checks m-b-none"> <input
																		type="checkbox" data-ng-model="globalCheck"
																		data-ng-click="globalCheckBox(globalCheck)"> <i></i></label></th>
																<th class="width_7" rowspan="2">Loading Id</th>
																<th class="width_7" rowspan="2">MLO</th>
																<th class="width_7" rowspan="2">STACK</th>
																<th class="width_7" rowspan="2">SLOT ACCOUNT</th>
																<th class="width_7" rowspan="2">SUB SLOT</th>
																<th class="width_7" rowspan="2">POD</th>
																<th class="width_7" rowspan="2">FPOD</th>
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
																<th class="width_7" rowspan="2">OOG SLOT LOSS</th>
																<th class="width_7" rowspan="2">SHIPMENT</th>
																<th class="width_7" rowspan="2">REMARKS</th>
																<th class="width_7" rowspan="2">SPECIAL</th>
																<th class="width_7" rowspan="2">BILLING TERMS</th>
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
																data-ng-repeat="(trIndex, objLoadingSummary) in rowCollectionView">
																<td><label class="i-checks m-b-none"> <input
																		type="checkbox"
																		data-ng-model="objLoadingSummary.defaultcheckBoxId">
																		<i></i>
																</label></td>
																<td>{{objLoadingSummary.loadingId}}</td>
																<td>{{objLoadingSummary.mloName}}</td>
																<td>{{objLoadingSummary.stack}}</td>
																<td>{{objLoadingSummary.slotName}}</td>
																<td>{{objLoadingSummary.subSlot}}</td>
																<td>{{objLoadingSummary.pod}}</td>
																<td>{{objLoadingSummary.fpod}}</td>
																<td>{{objLoadingSummary.m20}}</td>
																<td>{{objLoadingSummary.m40}}</td>
																<td>{{objLoadingSummary.m45}}</td>
																<td>{{objLoadingSummary.d20}}</td>
																<td>{{objLoadingSummary.d40}}</td>
																<td>{{objLoadingSummary.d45}}</td>
																<td>{{objLoadingSummary.r20}}</td>
																<td>{{objLoadingSummary.r40}}</td>
																<td>{{objLoadingSummary.oog20}}</td>
																<td>{{objLoadingSummary.oog40}}</td>
																<td>{{objLoadingSummary.rI20}}</td>
																<td>{{objLoadingSummary.rI40}}</td>
																<td>{{objLoadingSummary.total20}}</td>
																<td>{{objLoadingSummary.total40}}</td>
																<td>{{objLoadingSummary.totalTues}}</td>
																<td>{{objLoadingSummary.weight}}</td>
																<td>{{objLoadingSummary.mH40}}</td>
																<td>{{objLoadingSummary.dh40}}</td>
																<td>{{objLoadingSummary.rH40}}</td>
																<td>{{objLoadingSummary.dI20}}</td>
																<td>{{objLoadingSummary.dI40}}</td>
																<td>{{objLoadingSummary.dI45}}</td>
																<td>{{objLoadingSummary.mI20}}</td>
																<td>{{objLoadingSummary.mI40}}</td>
																<td>{{objLoadingSummary.odo20}}</td>
																<td>{{objLoadingSummary.odo40}}</td>
																<td>{{objLoadingSummary.oogi20}}</td>
																<td>{{objLoadingSummary.oogi40}}</td>
																<td>{{objLoadingSummary.flexi20}}</td>
																<td>{{objLoadingSummary.flexi40}}</td>
																<td>{{objLoadingSummary.im20}}</td>
																<td>{{objLoadingSummary.im40}}</td>
																<td>{{objLoadingSummary.oogslotLoss}}</td>
																<td>{{objLoadingSummary.shipment}}</td>
																<td>{{objLoadingSummary.remarks}}</td>
																<td>{{objLoadingSummary.special}}</td>
																<td>{{objLoadingSummary.billingTerms}}</td>
															</tr>
														</tbody>
													</table>
													</scrollable-table>
												</div>
											</div>
										</div>
										<div class="col-md-5 padding-left-10"
											style="font-size: 14px; padding: 0; color: red;">
											<span>*If Loadings are not approved within 24 hours
												the same will be deleted</span>
										</div>
								<div class="widget-body no-padding margin-top-2" id="LoadingSummaryDetailsforSlot">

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
																		<td class="text-center" colspan=4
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
																			class="text-center padding-both-side-2 padding-top-bottom-2" data-ng-repeat-end><span
																			class="bold padding-spac">{{objSlotvalue.columnWeight}}</span></td>
																		<td class="text-center padding-both-side-2"><span
																			class="bold padding-spac">20'S</span></td>
																		<td class="text-center padding-both-side-2"><span
																			class="bold padding-spac">40'S</span></td>
																		<td class="text-center padding-both-side-2"><span
																			class="bold padding-spac">Total Teus</span></td>
																		<td class="text-center padding-both-side-2"><span
																			class="bold padding-spac">Weight</span></td>
																	</tr>
																	<tbody >
																		<tr class="subcolor padding-spac" data-ng-repeat="objrowValues in  SlotWiseDetails">

																			<td class='text-center'>{{objrowValues.pol}}</td>
																			<td class='text-center'>{{objrowValues.pod}}</td>
																			<td
																				data-ng-repeat-start="slotListvalues1 in objrowValues.polWiseSlotlistDetails track by $index"
																				class='text-right padding-right-3'
																				style='text-align: right;'>
																				{{slotListvalues1.total20}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{slotListvalues1.tota40}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{slotListvalues1.totaltues}}</td>
																			<td data-ng-repeat-end class="text-right padding-right-3"
																				style='text-align: right;'>{{slotListvalues1.totalweight}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{objrowValues.finaltotal20}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{objrowValues.finaltota40}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{objrowValues.finaltotaltues}}</td>
																			<td class='text-right padding-right-3'
																				style='text-align: right;'>{{objrowValues.finaltotalweight}}</td>
																		</tr>
																		
																		<tr	class="table_custom1Colors subcolor padding-spac">
																			<td colspan=2>Sub Total {{loadingSummaryAdd.pol}}</td>
																			<td
																				data-ng-repeat-start="slotSubTotalListvalues in totSubSlot "
																				class='text-right' style='text-align: right;'>{{slotSubTotalListvalues.total20}}</td>
																			<td class='text-right' style='text-align: right;'>{{slotSubTotalListvalues.tota40}}</td>
																			<td class='text-right' style='text-align: right;'>{{slotSubTotalListvalues.totaltues}}</td>
																			<td data-ng-repeat-end class="text-right" style='text-align: right;'>{{slotSubTotalListvalues.totalweight}}</td>
																		</tr>
																		<tr
																			class="table_customGrandTotalColor subcolor padding-spac">
																			<td colspan=2>Grand Total</td>
																			<td
																				data-ng-repeat-start="slotfinalListvalues in totSubSlot "
																				class='text-right' style='text-align: right;'>{{slotfinalListvalues.total20}}</td>
																			<td class='text-right' style='text-align: right;'>{{slotfinalListvalues.tota40}}</td>
																			<td class='text-right' style='text-align: right;'>{{slotfinalListvalues.totaltues}}</td>
																			<td data-ng-repeat-end class="text-right" style='text-align: right;'>{{slotfinalListvalues.totalweight}}</td>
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
									</div>
					
									<div class="row" data-ng-if="loadingSummaryValidate.isEdit">
										<div class="col-sm-12 col-md-12 col-lg-12">
											<div class="well book-widget-well">
												<div
													style="overflow: scroll; height: 265px; width: 100%; overflow-x: hidden; overflow-y: hidden;">
													<div id="loadingSummaryUpdateHandson" class="handsontable"></div>
												</div>
											</div>
										</div>

									</div>
									<div class="form-actions">
										<div class="row">
											<div class="col-md-12"
												data-ng-if="loadingSummaryValidate.isView">
												<button class="btn btn-success" type="submit"
													data-ng-disabled="disflag"
													data-ng-click="loadViewApproveSummary(loadingSummaryAdd)">
													<i class="fa fa-save"></i> Confirm Approve
												</button>
												<button class="btn btn-danger"
													data-ng-click="cancelloadingsummary()" type="button">
													<i class="fa fa-close"></i> Cancel
												</button>
											</div>
											<div class="col-md-12 "
												data-ng-if="loadingSummaryValidate.isEdit">
												<button class="btn btn-success" type="submit"
													data-ng-click="update(loadingSummaryAdd)">
													<i class="fa fa-save"></i> Update
												</button>
												<button class="btn btn-danger"
													data-ng-click="cancelloadingsummary()" type="button">
													<i class="fa fa-close"></i> Cancel
												</button>
											</div>
										</div>
									</div>
								</div>
								<div data-ng-if="loadingSummaryValidate.isAdminView">
	<marquee style="color: #FF4500;font-weight: 400;" onmouseover="this.stop();" onmouseout="this.start();"  scrolldelay="100" 
  	>Latest Changes:- Only the look and feel is changed ,functionality remains the same.   </marquee>
									<div class="col-lg-12">
										<div class="col-sm-12 col-md-4 col-lg-4">
											<div class="form-group">
												<div class="col-md-7 p-t-6">
													<label class="i-checks m-b-none"> <input
														type="checkbox" data-ng-model="globalCheck"
														data-ng-click="globalCheckBoxApprove(globalCheck)">
														<i></i><span class="padder-md">Check All</span></label>
												</div>
											</div>
										</div>

										<div class="row">
											<div class="col-sm-12 col-md-12 col-lg-12">
												<div class="well book-widget-well">
													<div
														style="overflow: scroll; height: 400px; width: 100%; overflow-x: hidden; overflow-y: hidden;">
														<div id="loadingSummaryApproveHandson"
															class="handsontable"></div>
													</div>
												</div>
											</div>

										</div>
									</div>
									<div class="form-actions">
										<div class="row">
											<div class="col-md-12">
												<button class="btn btn-success" type="submit"
													data-ng-disabled="disflag"
													data-ng-click="loadAdminApproveSummary()">
													<i class="fa fa-save"></i> Confirm Approve
												</button>
												<button class="btn btn-success"
													data-ng-click="printloadingsummary()" type="button">
													<i class="fa fa-print"></i> Print
												</button>

												<button class="btn btn-danger"
													data-ng-click="cancelloadingsummary()" type="button">
													<i class="fa fa-close"></i> Cancel
												</button>
											</div>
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
<script type="text/ng-template" id="approve_popup">  
  <div class="wrapper-md">
    <div class="panel-body padding-1 padding-top-0">
      <div class="row">
        <legend style="text-align: center; margin-top: 7px">Approval Date Exceeded</legend>
		<div style="width: 100%; overflow-x: scroll;">
          <label class="col-12 control-label text-md" style="padding-left: 0; white-space: nowrap;">Loadings selected : {{exceededLoadingIds}}</label>
        </div>
          <form name="popupForm" ng-submit="popupForm.$valid && popupConfirm()">
            <div class="col-12 control-label">
              <textarea class="ng-pristine ng-untouched ng-valid" data-ng-model="popupReason" rows="5" name="reason" placeholder='Reason' style="width: 100%;" required></textarea>
              <div ng-show="popupForm.reason.$error.required && popupForm.$submitted" class="text-danger">Reason is required.</div>
            </div>
            <div class="row">
              <div class="col-md-12">
                <span>
                  <button class="btn btn-success btn-m" type="submit">Confirm</button>
                </span>
                <span>
                  <button class="btn btn-danger" type="button" ng-click="popupCancel()">Close</button>
                </span>
              </div>
            </div>
          </form>
      </div>
    </div>
  </div>
</script>
<script type="text/ng-template" id="approve_popup_normal">  
  <div class="wrapper-md">
    <div class="panel-body padding-1 padding-top-0">
      <div class="row">
        <legend style="text-align: center; margin-top: 7px">Approval Date Exceeded</legend>
		<div style="width: 100%; overflow-x: scroll;">
          <label class="col-12 control-label text-md" style="padding-left: 0; white-space: nowrap;">Loadings selected : {{exceededLoadingIds}}</label>
        </div>
          <form name="popupForm" ng-submit="popupForm.$valid && popupConfirm()">
            <div class="col-12 control-label">
              <textarea class="ng-pristine ng-untouched ng-valid" data-ng-model="popupReason" rows="5" name="reason" placeholder='Reason' style="width: 100%;" required></textarea>
              <div ng-show="popupForm.reason.$error.required && popupForm.$submitted" class="text-danger">Reason is required.</div>
            </div>
            <div class="row">
              <div class="col-md-12">
                <span>
                  <button class="btn btn-success btn-m" type="button" ng-click="popconfirm(popupReason)">Confirm</button>
                </span>
                <span>
                  <button class="btn btn-danger" type="button" ng-click="popupCancel()">Close</button>
                </span>
              </div>
            </div>
          </form>
      </div>
    </div>
  </div>
</script>