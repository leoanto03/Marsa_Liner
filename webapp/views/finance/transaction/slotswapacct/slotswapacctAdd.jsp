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
											<th colspan=1 class="width_10 text-center">Week Selection<span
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
												<th colspan=1 class="width_10 text-center">Remarks</th>
												<th colspan=1 class="width_10 text-center"> </th>
										</tr>
										
										<tbody
											>
										
										<tr ng-repeat-start="(trIndex, row) in slotswapaccount.slotswapaccountList" ng-controller="swapaccountTblCtrl">
												<td><label class="i-checks m-b-none"> <input
														type="checkbox" ng-model="row.select"
														id="section{{trIndex}}" ng-disabled="row.disabled">
														<i></i>
												</label></td>
											 
									        		 
										        <td>															
													<input type="text" 
													class="form-control input-sm" id="weekselect{{trIndex}}"
													name="weekselect{{trIndex}}" ng-model="row.weekselect" 
													validation="required"
													friendly-name="{{ 'Row' + ($index+1) + '(Week Selection)'}}"
													form-name="slotswapaccountForm" />												
												
												</td>
												<td class=" width_9"><selectivity
														list="swapavoyageList" property="row.avoyage"
														id="avoyage{{trIndex}}" ng-model="row.avoyage"
														disabled="createQuote" validation="required"
														name="avoyage{{trIndex}}" 
														friendly-name="{{ 'Row' + ($index+1) + '(Main Voyage)'}}"
														form-name="slotswapaccountForm" disabled="row.disabled"></selectivity></td>
												<td class=" width_9"><input type="text"
													class="form-control input-sm" id="avessel{{trIndex}}" 
													validation="required" 
													name="avessel{{trIndex}}" ng-model="row.avessel" 
													friendly-name="{{ 'Row' + ($index+1) + '(Main Vessel)'}}"
													form-name="slotswapaccountForm" disabled="true"></td>
													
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
													<td colspan=5>	</td>
														<td colspan="1"><textarea ng-model="row.remarks"
										id="remarks" rows="2" class="form-control"></textarea></td>
													<td class=" width_1">
													<button ng-click="addSwap(row,trIndex)"
														class="btn btn-sm  btn-primary" type="button"
														data-toggle="tooltip" title="Add Swap Voyage">
														<i class="fa fa-plus"></i>
													</button>
												</td>
											

											</tr>
											
											
											 
									 
											<tr ng-repeat="(wtrIndex, wrow) in row.weightslab" ng-controller="swapaccountSwapTblCtrl">
											<td colspan=7>	</td>
												 
												 
											 
											
												<td class=" width_10"><selectivity
														list="swapbvoyageList" property="wrow.bvoyage"
														id="bvoyage{{trIndex}}" ng-model="wrow.bvoyage"
														disabled="createQuote" validation="required"
														name="bvoyage{{trIndex}}"
														friendly-name="{{ 'Row' + ($index+1) + '(Swap Voyage)'}}"
														form-name="slotswapaccountForm" disabled="row.disabled"></selectivity></td>
															<td class=" width_10"><input type="text" disabled="true"
													class="form-control input-sm" id="bvessel{{trIndex}}"
													name="avessel{{trIndex}}" ng-model="wrow.bvessel" 
													friendly-name="{{ 'Row' + ($index+1) + '(Swap Vessel)'}}"
													validation="required" form-name="slotswapaccountForm">
												</td>
												<td class=" width_10"><selectivity list="swapweList"
														property="wrow.bswapbwe" id="bswapbwe{{trIndex}}"
														ng-model="wrow.bswapbwe" validation="required"
														name="swapbwe{{trIndex}}"
														friendly-name="{{ 'Row' + ($index+1) + '(Swap Voyage E or W)'}}"
														form-name="slotswapaccountForm" disabled="row.disabled"></selectivity></td>
												<td class=" width_10"><input type="text" style="text-align:right;"
													class="form-control input-sm" id="bstexusb{{trIndex}}"
													name="bstexusb{{trIndex}}" ng-model="wrow.bstexusb"
													validation="required" ng-pattern-restrict="^[0-9.-]*$"
													friendly-name="{{ 'Row' + ($index+1) + '(Swap Teus)'}}"
													form-name="slotswapaccountForm" /></td>
												<td class=" width_10"><input type="text" style="text-align:right;"
													class="form-control input-sm" id="bnationalapp{{trIndex}}"
													name="bnationalapp{{trIndex}}" ng-model="wrow.bnationalapp"
													validation="required" ng-pattern-restrict="^[0-9.-]*$"
													friendly-name="{{ 'Row' + ($index+1) + '(Swap Notional Apportionment)'}}"
													form-name="slotswapaccountForm" /></td>
										<td ><textarea ng-model="wrow.remarks"
										id="remarks" rows="2" class="form-control"></textarea></td>
												<td class=" width_1" >
													<button ng-click="removeSwap(wtrIndex,trIndex)"
														class="btn btn-sm  btn-danger" type="button"
														data-toggle="tooltip" title="Remove Swap Voyage">
														<i class="fa fa-trash"></i>
													</button>
												</td>

											</tr>
										<tr ng-repeat-end></tr>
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
							<button class="btn btn-success" type="button" ng-if="!edit"
								data-ng-click="validate(slotswapaccountForm)">
								<i class="fa fa-save"></i>Submit</button>
							<button class="btn btn-success" type="button" ng-if="edit"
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
