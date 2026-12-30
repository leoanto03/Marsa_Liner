<style type="text/css">
.nav-justified>li, .nav-tabs.nav-justified>li {
	background-color: #3B8A8A;
}

.textareath {
	resize: vertical;
	max-height: 124px;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="slotswapaccountForm" novalidate
				method="POST">
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-6">
						<fieldset>							
							<div class="form-group">
								<label class="col-md-4 control-label">Main Service<span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<selectivity list="swapaList" name="swapaName"
										property="slotswapaccount.swapaName"
										ng-model="slotswapaccount.swapaName" validation="required"
										friendly-name="Main Service" form-name="slotswapaccountForm"></selectivity>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label">Main Operator<span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<selectivity list="swapaoperatorList" name="swapaoperatorName"
										property="slotswapaccount.swapaoperatorName"
										ng-model="slotswapaccount.swapaoperatorName"
										validation="required" friendly-name="Main Operator"
										form-name="slotswapaccountForm"></selectivity>
								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-12 col-lg-6">
						<div class="form-group">
							<label class="col-md-4 control-label">Swap Service<span
								style="color: red;">*</span>
							</label>
							<div class="col-md-5">
								<selectivity list="swapaList" name="swapbName"
									property="slotswapaccount.swapbName"
									ng-model="slotswapaccount.swapbName" validation="required"
									friendly-name="Swap Service" form-name="slotswapaccountForm"></selectivity>
							</div>
						</div>

						<div class="form-group">
							<label class="col-md-4 control-label">Swap Operator<span
								style="color: red;">*</span>
							</label>
							<div class="col-md-5">
								<selectivity list="swapboperatorList" name="swapboperatorName"
									property="slotswapaccount.swapboperatorName"
									ng-model="slotswapaccount.swapboperatorName"
									validation="required" friendly-name="Swap Operator"
									form-name="slotswapaccountForm"></selectivity>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">Status<span
								style="color: red;">*</span></label>
							<div class="col-md-5 inputGroupContainer">
								<selectivity list="statusList" id="statusName" name="statusName"
									property="slotswapaccount.statusName"
									ng-model="slotswapaccount.statusName" validation="required"
									friendly-name="Status" form-name="slotswapaccountForm"></selectivity>
							</div>
						</div>
					</div>
				</div>


				<div class="wrapper-md">
					<div class="panel panel-default">
						<section widget-grid id="widget-grid">
							<div class="row ">
								<article class="col-sm-12">
									<table
										class="table table-striped table-hover dataTable no-footer">
										<tr>
											<th colspan=1 class="width_1 text-center"></th>
											<th colspan=1 class="width_5 text-center">Week Selection<span
												style="color: red">*</span>
											</th>
											<th colspan=1 class="width_10 text-center">Main Vessel<span
												style="color: red">*</span>
											</th>
											<th colspan=1 class=" width_10 text-center">Main Voyage<span
												style="color: red">*</span>
											</th>
											<th colspan=1 class=" width_10 text-center">Main Voyage
												"E" or "W"<span style="color: red">*</span>
											</th>
											<th colspan=1 class="width_10 text-center">Main Teus<span
												style="color: red">*</span>
											</th>
											<th colspan=1 class="width_10 text-center">Main Notional
												Apportionment<span style="color: red">*</span></th>
											<th colspan=1 class="width_10 text-center">Swap Vessel<span
												style="color: red">*</span></th>
											<th colspan=1 class=" width_10 text-center">Swap Voyage<span
												style="color: red">*</span></th>
											<th colspan=1 class=" width_10 text-center">Swap Voyage
												"E" or "W"<span style="color: red">*</span>
											</th>
											<th colspan=1 class="width_10 text-center">Swap Teus<span
												style="color: red">*</span></th>
											<th colspan=1 class="width_10 text-center">Swap Notional
												Apportionment<span style="color: red">*</span></th>
										</tr>
										<tbody
											ng-repeat="(trIndex, row) in slotswapaccount.slotswapaccountList">
											<tr>
												<td><label class="i-checks m-b-none"> <input
														type="checkbox" ng-model="row.select"
														id="section{{trIndex}}" ng-disabled="row.disabled">
														<i></i>
												</label></td>
												<td class="width_5">															
													<input type="text" 
													class="form-control input-sm" id="weekselect{{trIndex}}"
													name="weekselect{{trIndex}}" ng-model="row.weekselect" 
													validation="required"
													friendly-name="{{ 'Row' + ($index+1) + '(Week Selection)'}}"
													form-name="slotswapaccountForm" />												
												
												</td>
												<td class=" width_9"><input type="text"
													class="form-control input-sm" id="avessel{{trIndex}}" 
													validation="required" 
													name="avessel{{trIndex}}" ng-model="row.avessel" 
													friendly-name="{{ 'Row' + ($index+1) + '(Main Vessel)'}}"
													form-name="slotswapaccountForm" disabled="true"></td>
												<td class=" width_9"><selectivity
														list="swapavoyageList" property="row.avoyage"
														id="avoyage{{trIndex}}" ng-model="row.avoyage"
														disabled="createQuote" validation="required"
														name="avoyage{{trIndex}}" 
														friendly-name="{{ 'Row' + ($index+1) + '(Main Voyage)'}}"
														form-name="slotswapaccountForm" disabled="row.disabled"></selectivity></td>
												<td class=" width_10"><selectivity list="swapweList"
														property="row.aswapwe" id="aswapwe{{trIndex}}"
														ng-model="row.aswapwe" validation="required"
														name="aswapwe{{trIndex}}"
														friendly-name="{{ 'Row' + ($index+1) + '(Main Voyage E or W)'}}"
														form-name="slotswapaccountForm" disabled="row.disabled"></selectivity>
												</td>
												<td class=" width_10"><input type="text" style="text-align:right;"
													class="form-control input-sm" id="astexus{{trIndex}}"
													name="astexus{{trIndex}}" ng-model="row.astexus" ng-pattern-restrict="^[0-9.-]*$"
													validation="required"
													friendly-name="{{ 'Row' + ($index+1) + '(Main Teus)'}}"
													form-name="slotswapaccountForm" /></td>
												<td class=" width_10"><input type="text" style="text-align:right;"
													class="form-control input-sm" id="anationalapp{{trIndex}}"
													name="anationalapp{{trIndex}}" ng-model="row.anationalapp"
													validation="required" ng-pattern-restrict="^[0-9.-]*$"
													friendly-name="{{ 'Row' + ($index+1) + '(anationalapp)'}}"
													form-name="slotswapaccountForm" /></td>
												<td class=" width_10"><input type="text" disabled="true"
													class="form-control input-sm" id="bvessel{{trIndex}}"
													name="avessel{{trIndex}}" ng-model="row.bvessel"
													friendly-name="{{ 'Row' + ($index+1) + '(Swap Vessel)'}}"
													validation="required" form-name="slotswapaccountForm">
												</td>
												<td class=" width_10"><selectivity
														list="swapbvoyageList" property="row.bvoyage"
														id="bvoyage{{trIndex}}" ng-model="row.bvoyage"
														disabled="createQuote" validation="required"
														name="bvoyage{{trIndex}}"
														friendly-name="{{ 'Row' + ($index+1) + '(Swap Voyage)'}}"
														form-name="slotswapaccountForm" disabled="row.disabled"></selectivity></td>
												<td class=" width_10"><selectivity list="swapweList"
														property="row.bswapbwe" id="bswapbwe{{trIndex}}"
														ng-model="row.bswapbwe" validation="required"
														name="swapbwe{{trIndex}}"
														friendly-name="{{ 'Row' + ($index+1) + '(Swap Voyage E or W)'}}"
														form-name="slotswapaccountForm" disabled="row.disabled"></selectivity></td>
												<td class=" width_10"><input type="text" style="text-align:right;"
													class="form-control input-sm" id="bstexusb{{trIndex}}"
													name="bstexusb{{trIndex}}" ng-model="row.bstexusb"
													validation="required" ng-pattern-restrict="^[0-9.-]*$"
													friendly-name="{{ 'Row' + ($index+1) + '(Swap Teus)'}}"
													form-name="slotswapaccountForm" /></td>
												<td class=" width_10"><input type="text" style="text-align:right;"
													class="form-control input-sm" id="bnationalapp{{trIndex}}"
													name="bnationalapp{{trIndex}}" ng-model="row.bnationalapp"
													validation="required" ng-pattern-restrict="^[0-9.-]*$"
													friendly-name="{{ 'Row' + ($index+1) + '(Swap Notional Apportionment)'}}"
													form-name="slotswapaccountForm" /></td>
												<td class=" width_1" rowspan=2>
													<button ng-click="addslab(row,trIndex)"
														class="btn btn-sm  btn-primary" type="button"
														data-toggle="tooltip" title="Add Slab">
														<i class="fa fa-plus"></i>
													</button>
												</td>

											</tr>
											<tr>
												<td></td>
												<td></td>
												<td></td>
												<td></td>
												<td></td>
												<td></td>
												<td colspan="7">
													<table class="table table-striped b-t b-light">
														<tr>
															<th colspan=1 class="width_5 text-center"></th>
															<th colspan=1 class=" width_5 text-center"></th>
															<th colspan=1 class=" width_5 text-center"></th>
															<th colspan=1 class=" width_5 text-center"></th>
															<th colspan=1 class=" width_5 text-center"></th>
															<th colspan=1 class=" width_5 text-center"></th>
															<th colspan=1 class=" width_5 text-center"></th>
														</tr>
														<tbody ng-repeat="(wtIndex, wtrow) in row.weightslab"
															ng-controller="quotationtablesCtrl">
															<tr>

																<td colspan=1 class=" width_10 text_center"><label
																	class="i-checks m-b-none"> <input
																		type="checkbox" ng-model="wtrow.select"
																		id="wtrowsection{{trIndex}}"> <i></i>
																</label></td>
																<td colspan=1 class="width_11" ng-if="wtIndex==0">
																	<input type="text" class="form-control input-sm"
																	id="inbvessel{{trIndex}}{{wtIndex}}" disabled="true"
																	name="inbvessel{{trIndex}}{{wtIndex}}"
																	ng-model="wtrow.inbvessel"
																	friendly-name="{{ 'Row' + ($index+1) + '(Swap Vessel)'}}"
																	validation="required" form-name="slotswapaccountForm">
																</td>
																<td colspan=1 class="width_11" ng-if="wtIndex!=0"">
																<input type="text" class="form-control input-sm"
																	id="inbvessel{{trIndex}}{{wtIndex}}" disabled="true"
																	name="inbvessel{{trIndex}}{{wtIndex}}"
																	ng-model="wtrow.inbvessel"
																	friendly-name="{{ 'Row' + ($index+1) + '(Swap Vessel)'}}"
																	validation="required" form-name="slotswapaccountForm">																
																</td>
																<td colspan=1 class="width_11" ng-if="wtIndex==0"">
																	<selectivity list="swapbvoyageList"
																		property="wtrow.inbvoyage"
																		id="inbvoyage{{trIndex}}{{wtIndex}}"
																		ng-model="wtrow.inbvoyage" validation="required"
																		name="inbvoyage{{trIndex}}{{wtIndex}}"
																		friendly-name="{{ 'Row' + ($index+1) + '(Swap Voyage)'}}"
																		form-name="slotswapaccountForm"
																		disabled="wtrow.disabled"></selectivity>
																</td>

																<td colspan=1 class="width_11" ng-if="wtIndex!=0""><selectivity
																		list="swapbvoyageList" property="wtrow.inbvoyage"
																		id="inbvoyage{{trIndex}}{{wtIndex}}"
																		ng-model="wtrow.inbvoyage" validation="required"
																		name="toweight{{trIndex}}{{wtIndex}}"
																		friendly-name="{{ 'Row' + ($index+1) + '(Swap Voyage)'}}"
																		form-name="slotswapaccountForm"
																		disabled="wtrow.disabled"></selectivity></td>

																<td colspan=1 class="width_11" ng-if="wtIndex==0"">
																	<selectivity list="swapweList"
																		property="wtrow.inbswapwe"
																		id="inbswapwe{{trIndex}}{{wtIndex}}"
																		ng-model="wtrow.inbswapwe" validation="required"
																		name="inbswapwe{{trIndex}}{{wtIndex}}"
																		friendly-name="{{ 'Row' + ($index+1) + '(Swap Voyage E or W)'}}"
																		form-name="slotswapaccountForm"
																		disabled="wtrow.disabled"></selectivity>
																</td>

																<td colspan=1 class="width_11" ng-if="wtIndex!=0""><selectivity
																		list="swapweList" property="wtrow.inbswapwe"
																		id="inbswapwe{{trIndex}}{{wtIndex}}"
																		ng-model="wtrow.inbswapwe" validation="required"
																		name="inbswapwe{{trIndex}}{{wtIndex}}"
																		friendly-name="{{ 'Row' + ($index+1) + '(Swap Voyage E or W)'}}"
																		form-name="slotswapaccountForm"
																		disabled="wtrow.disabled"></selectivity></td>

																<td colspan=1 class="width_11" ng-if="wtIndex==0"">
																	<input type="text" class="form-control input-sm"
																	id="inbstexus{{trIndex}}{{wtIndex}}" style="text-align:right;"
																	name="inbstexus{{trIndex}}{{wtIndex}}" ng-pattern-restrict="^[0-9.-]*$"
																	ng-model="wtrow.inbstexus" validation="required"
																	friendly-name="{{ 'Row' + ($index+1) + '(Swap Teus)'}}"
																	form-name="slotswapaccountForm" />
																</td>
																<td colspan=1 class="width_11" ng-if="wtIndex!=0"">
																	<input type="text" class="form-control input-sm"
																	id="inbstexus{{trIndex}}{{wtIndex}}" style="text-align:right;"
																	name="inbstexus{{trIndex}}{{wtIndex}}" ng-pattern-restrict="^[0-9.-]*$"
																	ng-model="wtrow.inbstexus" validation="required"
																	friendly-name="{{ 'Row' + ($index+1) + '(Swap Teus)'}}"
																	form-name="slotswapaccountForm" />
																</td>

																<td colspan=1 class="width_11" ng-if="wtIndex==0"">
																	<input type="text" class="form-control input-sm"
																	id="inbnationalapp{{trIndex}}{{wtIndex}}" style="text-align:right;"
																	name="inbnationalapp{{trIndex}}{{wtIndex}}" ng-pattern-restrict="^[0-9.-]*$"
																	ng-model="wtrow.inbnationalapp" validation="required"
																	friendly-name="{{ 'Row' + ($index+1) + '(Swap Notional Apportionment)'}}"
																	form-name="slotswapaccountForm" />
																</td>

																<td colspan=1 class="width_11" ng-if="wtIndex!=0"">
																	<input type="text" class="form-control input-sm"
																	id="inbnationalapp{{trIndex}}{{wtIndex}}" style="text-align:right;"
																	name="inbnationalapp{{trIndex}}{{wtIndex}}" ng-pattern-restrict="^[0-9.-]*$"
																	ng-model="wtrow.inbnationalapp" validation="required"
																	friendly-name="{{ 'Row' + ($index+1) + '(Swap Notional Apportionment)'}}"
																	form-name="slotswapaccountForm" />
																</td>




																<td class="width_1">
																	<button ng-click="removeslab(wtIndex,slotswapaccount)"
																		class="btn btn-sm  btn-danger" type="button"
																		data-toggle="tooltip" title="Remove Slab">
																		<i class="fa fa-trash"></i>
																	</button>
																</td>

															</tr>
															<tr>
																<td colspan="7">
																	<div id="handsondiv{{row.id}}{{wtrow.wid}}"
																		ng-show="addindex==row.id+''+wtrow.wid ">
																		<div
																			style="width: 100%; height: 200px; overflow: inherit; z-index: 9999999-trIndex;">
																			<div id="handson{{row.id}}{{wtrow.wid}}"
																				class="handsontable"></div>
																		</div>
																	</div>
																</td>
															</tr>
														</tbody>
													</table>
												</td>
											</tr>
										</tbody>
									</table>
									 <button data-ng-click="addRow()" class="btn btn-primary"
										type="button">
										<i class="fa fa-plus"></i> Add Row
									</button>
									<button ng-click="removeRow()" class="btn btn-sm btn-danger"
										type="button">
										<i class="fa fa-trash-o"></i> Delete Row
									</button> 
								</article>
							</div>
						</section>
					</div>
				</div>

				<div class="col-md-12">
					<div class="col-md-6"
						style="font-size: 14px; padding: 0; color: red;">
						<span>*Swap Service A is for Notional Revenue Only /
							Receiving Party</span>
					</div>
				</div>
				<div class="form-actions padding-top-10">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" type="button" ng-if="edit"
								data-ng-click="validate(slotswapaccountForm)">
								<i class="fa fa-save"></i>Submit</button>
							<button class="btn btn-success" type="button" ng-if="!edit"
								data-ng-click="validate(slotswapaccountForm)">
								<i class="fa fa-save"></i>Update</button>
							<button class="btn btn-danger" type="reset" ng-click="cancel()">
								<i class="fa fa-danger"></i>Cancel</button>
						</div>
					</div>
				</div>
			</form>
		</div>
		</tab>
	</div>
</div>



<%-- <div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="slotswapaccountForm"
				method="post" novalidate>
				<div class="row">
					<div class="col-md-12">
						<div class="col-md-6">
							<fieldset>
								<div class="form-group">
									<label class="col-md-3 control-label">Swap Service A<span
										style="color: red;">*</span></label>
									<div class="col-md-5 inputGroupContainer">
										<selectivity list="mainserviceList" name="mainserviceName"
											property="slotswapaccount.mainserviceName"
											ng-model="slotswapaccount.mainserviceName"
											validation="required" friendly-name="Main Service"
											form-name="slotswapaccountForm"></selectivity>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-3 control-label">Swap Service A
										Operator<span style="color: red;">*</span>
									</label>
									<div class="col-md-5 inputGroupContainer">
										<selectivity list="mainvoyageList" name="mainvoyagePairing"
											property="slotswapaccount.mainvoyagePairing"
											ng-model="slotswapaccount.mainvoyagePairing"
											validation="required" friendly-name="Main Service"
											form-name="slotswapaccountForm"></selectivity>

									</div>
								</div>
							</fieldset>
							
							

						</div>
						
							<div class="panel panel-default">
								<section widget-grid id="widget-grid">
									<div class="row ">
										<article class="col-sm-12">
											<div>
												<div class="" st-table="displayedCollection"
													st-safe-src="rowCollection">
													<div class="widget-body no-padding ">
														<div class=" ">
															<table
																class="table table-striped b-t b-light table-hover dataTable no-footer">
																<thead class="dataTables-Main-Head">
																	<tr>
																		<th class="width_1 text-center">Select</th>
																		<th class="width_1 text-center">S.No</th>
																		<th class="width_20 text-center">Swap Service A
																			Vessel</th>
																		<th class="width_20 text-center">Swap Service A
																			Voyage</th>
																		<th class="width_20 text-center">Swap Service A
																			Voyage "W" or "E"</th>
																		<th class="width_20 text-center">Swap Service A
																			Teus</th>
																		<th class="width_20 text-center">Swap Service A
																			Notional Apportionment</th>
																	</tr>
																</thead>
																<tbody class="dataTables-Main-Body">
																	<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
																		ng-repeat="leadVoyage in displayedCollection track by $index">
																		<td class="width_1 text-center"><label
																			class="i-checks m-b-none"> <input
																				type="checkbox" class="bulk-delete" name="post[]"
																				ng-model="leadVoyage.checked"> <i></i>
																		</label></td>
																		<td class="width_1 text-center">{{$index+1}}</td>
																		<td class="width_20 text-center">
																			<div class="col-md-6" style="width: 100%">
																				<selectivity list="portList"
																					property="leadVoyage.polCode"
																					id="polCode{{$index}}"></selectivity>
																			</div>
																		</td>
																		<td class="width_20 text-center">
																			<div class="col-md-6" style="width: 100%">
																				<selectivity list="portList"
																					property="leadVoyage.podCode"
																					id="podCode{{$index}}"></selectivity>
																			</div>
																		</td>
																		<td class="width_20 text-center">
																			<div class="col-md-6" style="width: 100%">
																				<selectivity list="payerList"
																					property="leadVoyage.payerCode"
																					id="payerCode{{$index}}"></selectivity>
																			</div>
																		</td>
																		<td class="width_20  text-center"><input
																			type="text" class="form-control input-sm"
																			name="Email1" ng-model="leadVoyage.email"></td>
																		<td class="width_20  text-center"><input
																			type="text" class="form-control input-sm"
																			name="Email1" ng-model="leadVoyage.email2">
																		</td>
																	</tr>
																</tbody>
															</table>
															<table class="odd table-hover ">
																<tfoot>
																	<tr>
																		<td class="width_100">
																			<button data-ng-click="addRow()"
																				class="btn btn-primary" type="button">
																				<i class="fa fa-plus"></i> Add Row
																			</button>
																			<button ng-click="deleteAll()" class="btn btn-danger"
																				type="button">
																				<i class="fa fa-trash-o"></i> Delete Row
																			</button>
																		</td>
																	</tr>
																</tfoot>
															</table>
														</div>
													</div>
												</div>
											</div>
										</article>
									</div>
								</section>
							</div>
						
					</div>
				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" type="button" ng-if="edit"
								data-ng-click="validate(slotswapaccountForm)">
								<i class="fa fa-save"></i> Submit
							</button>
							<button class="btn btn-success" type="button" ng-if="!edit"
								data-ng-click="validate(slotswapaccountForm)">
								<i class="fa fa-save"></i> Update
							</button>
							<button class="btn btn-info" ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>
							<button class="btn btn-danger" type="button"
								class="btn btn-success" data-ng-click="cancel();">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div> --%>