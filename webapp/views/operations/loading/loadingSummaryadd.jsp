<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Operation</a></li>
				<li><a x-ui-sref="app.operations.loading">Loading</a></li>
				<li><a x-ui-sref="app.operations.loading.loadingsummary">Loading
						Summary</a></li>
				<li data-ng-if="loadingSummaryValidate.isAdd"><a x-ui-sref="">Add</a></li>
				<li data-ng-if="loadingSummaryValidate.isUnlock"><a
					x-ui-sref="">Unlock</a></li>
				<li data-ng-if="loadingSummaryValidate.isModify"><a
					x-ui-sref="">Modify</a></li>
				<li data-ng-if="loadingSummaryValidate.isDelete"><a
					x-ui-sref="">Delete</a></li>
				<li data-ng-if="loadingSummaryValidate.isAddAdmin"><a
					x-ui-sref="">Add</a></li>
			</ol>
		</div>
		<div class="panel-body">

			<section widget-grid id="widget-grid">
				<div class="row">
					<article class="col-sm-12">

						<div class="panel-body">
							<form class="form-horizontal" name="loadingSummaryForm"
								novalidate>
								<div class="row book-widget-row">
									<div class="col-lg-12">
										<div class="col-sm-12 col-md-3 col-lg-3">
											<div class="form-group">
												<label class="col-md-5 control-label">Vessel</label>
												<div class="col-md-7">
													<label class="padding-left-10 control-label">{{loadingSummaryAdd.vessel}}</label>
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
											<div class="form-group" data-ng-show="!sailindateNtExist">
												<label class="col-md-4 control-label">Sailing Date</label>
												<div class="col-md-7">
													<div class="input-group input-append date"
														>
														<!-- <input type="text" class="form-control input-sm"
															name="sailingDate" id="sailingDate"
															data-ng-model="loadingSummaryAdd.sailingDate"
															placeholder='dd/mm/yyyy' /> <span
															class="input-group-addon add-on"><span
															class="glyphicon glyphicon-calendar"></span></span> -->
														<!-- <bootstrapdatetimepicker
															property="loadingSummaryAdd.sailingDate" id="sailingDate">
															</bootstrapdatetimepicker> -->
														<ng-bs3-datepicker data-ng-model="loadingSummaryAdd.sailingDate" date-format="DD/MM/YYYY HH:mm"  />
													</div>
												</div>

											</div>
											<div class="form-group" data-ng-show="sailindateNtExist">
												<label class="col-md-4 control-label">Sailing Date</label>
												<div class="col-md-7">
													<input type="text" class="form-control input-sm"
														name="sailingDate" id="sailingDate"
														ng-model="loadingSummaryAdd.sailingDate"
														placeholder='dd/mm/yyyy' readonly />

												</div>
											</div>
										</div>
									</div>
									
									<div class="row">
										<div class="col-sm-12 col-md-12 col-lg-12" id="viewAddLoading">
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
												<div
													style="overflow: scroll; height: 350px; width: 100%; overflow-x: hidden; overflow-y: hidden;">
													<div id="loadingSummaryAddHandson" class="handsontable"></div>
												</div>
											</div>
										</div>
										<div class="col-sm-12 col-md-12 col-lg-12"
											id="viewModifyLoading">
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
												<div
													style="overflow: scroll; height: 350px; width: 100%; overflow-x: hidden; overflow-y: hidden;">
													<div id="loadingSummaryModifyHandson" class="handsontable"></div>
												</div>
											</div>
										</div>
									</div>


									<!-- <div class="col-sm-12 col-md-12 col-lg-12"
										id="viewAdminModifyLoading">
										<div
											style="overflow: scroll; height: 260px; width: 100%; overflow-x: hidden; overflow-y: hidden;">
											<div id="loadingSummaryModifyHandson" class="handsontable"></div>
										</div>
									</div> -->


									<div class="row" data-ng-if="loadingSummaryValidate.isDelete">
										<div
											class="panel-body jarvis-content col-sm-12 col-md-12 col-lg-12">
											<div class="widget-body no-padding ">

												<div class="table-responsive ">
													<table id="dt_basic"
														class="table table-striped table-bordered table-hover dataTable no-footer">
														<thead class="dataTables-Main-Head">
															<tr>
																<th class="width_2" rowspan="2"><label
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
																<th class="width_7" rowspan="2">REMARKS</th>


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
																<td>{{objLoadingSummary.remarks}}</td>

															</tr>
														</tbody>
													</table>
												</div>
											</div>
										</div>
									</div>
									<div class="row" data-ng-if="loadingSummaryValidate.isUnlock">
										<div
											class="panel-body jarvis-content col-sm-12 col-md-12 col-lg-12">
											<div class="widget-body no-padding ">

												<div class="table-responsive ">
													<table id="dt_basic"
														class="table table-striped table-bordered table-hover dataTable no-footer">
														<thead class="dataTables-Main-Head">
															<tr>
																<th class="width_2" rowspan="2"><label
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
																<th class="width_7" rowspan="2">REMARKS</th>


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
																data-ng-repeat="(trIndex, objLoadingSummary) in rowCollectionUnlock">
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
																<td>{{objLoadingSummary.remarks}}</td>

															</tr>
														</tbody>
													</table>
												</div>
											</div>
										</div>
									</div>
									<div data-ng-if="loadingSummaryValidate.isAdd">
									<div class="col-md-5 padding-left-10" style="font-size: 14px; padding: 0; color: red;">
										<span>*If Loadings are not approved within 24 hours the	same will be deleted</span>
									</div> 
									</div><br>
									
									<div class="form-actions">
										<div class="row">
											<div class="col-md-12" ng-if="loadingSummaryValidate.isAdd">
												<button class="btn btn-success" type="submit"
													ng-click="loadSummary(loadingSummaryAdd)">
													<i class="fa fa-save"></i> Load
												</button>

												<button class="btn btn-danger"
													ng-click="cancelloadingsummary()" type="button">
													<i class="fa fa-close"></i> Cancel
												</button>
											</div>
											<div class="col-md-12"
												ng-if="loadingSummaryValidate.isModify">
												<button class="btn btn-success" type="submit"
													ng-click="loadModifySummary(loadingSummaryAdd)">
													<i class="fa fa-save"></i> Modify
												</button>
												<button class="btn btn-danger"
													ng-click="cancelloadingsummary()" type="button">
													<i class="fa fa-close"></i> Cancel
												</button>

											</div>
											<div class="col-md-12"
												ng-if="loadingSummaryValidate.isDelete">
												<button class="btn btn-danger" type="submit"
													data-ng-click="loadDeleteSummary(loadingSummaryAdd,rowCollection)">
													<i class="fa fa-save"></i> Delete
												</button>
												<button class="btn btn-danger"
													ng-click="cancelloadingsummary()" type="button">
													<i class="fa fa-close"></i> Cancel
												</button>

											</div>
											<div class="col-md-12"
												ng-if="loadingSummaryValidate.isAddAdmin">
												<button class="btn btn-success" type="submit"
													ng-click="loadAddAdminSummary(loadingSummaryAdd)">
													<i class="fa fa-save"></i> Load
												</button>
												<button class="btn btn-danger"
													ng-click="cancelloadingsummary()" type="button">
													<i class="fa fa-close"></i> Cancel
												</button>

											</div>
											<!-- <div class="col-md-12">
											<button class="btn btn-success"
												ng-if="loadingSummaryValidate.isModify" type="submit"
												ng-click="loadAdminModifySummary(loadingSummaryAdd)">
												<i class="fa fa-save"></i>Admin Modify
											</button>
										</div> -->
											<div class="col-md-12"
												ng-if="loadingSummaryValidate.isUnlock">
												<button class="btn btn-success" type="submit"
													ng-click="loadUnlockSummary(loadingSummaryAdd)">
													<i class="fa fa-save"></i> Unlock
												</button>
												<button class="btn btn-danger"
													ng-click="cancelloadingsummary()" type="button">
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
<script type="text/ng-template" id="LoadingSummaryConfrm">
<div class="padding-0">
	<div class="panel panel-default padding-0">
		<div class="panel-heading font-bold">CONFIRMATION</div>
		<div class="panel-body">
			<div>
				<span class="font-bold">{{confirmationMessage}}</span>
			</div>
		</div>
		<div class="modal-footer">
			<button data-ng-model="add" class="btn btn-success" type="submit"
				class="btn btn-success" data-ng-click="confirmNotification(ok)">
				<i class="fa fa-check"></i> Yes
			</button>
			<button class="btn btn-danger" type="reset" class="btn btn-success"
				data-ng-click="confirmNotification(cancel)">
				<i class="fa fa-close"></i> No
			</button>
		</div>
	</div>
</div>
</script>
<script type="text/ng-template" id="myModalContentlErrorLoad">
<div class="modal-header"><h5>There are T/S Bookings which are not updated by T/S Desk for the Following customers</h5></div>
<div class="row">
<div class="col-lg-12">
		<div class="form-group">
<h5 class="padding-left-10">{{errorName}}</h5>
		</div>
</div>
</div>
<div class="modal-footer">
	<button class="btn btn-warning" ng-click="closeErrorDialog1()">Close</button>
</div>
</div>
</div>
</script>


