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
			<form class="form-horizontal" name="vesselSectorForm" role="form"
				novalidate method="post">
				<div class="row">
					<fieldset>
						<div class="col-md-4">
							<div class="form-group">
								<label class="col-md-4 control-label"> Service Name <span
									style="color: red;">*</span>
								</label> <label class="col-md-1 control-label"></label>
								<div class="col-md-5 inputGroupContainer">
									<selectivity list="sectorList"
										property="vesselSectorData.sector" id="sector"
										ng-model="vesselSectorData.sector" name="sector"
										form-name="vesselSectorForm" validation="required"
										friendly-name="Service Name"></selectivity>
								</div>
							</div>
						</div>
						<div class="col-md-4">
							<div class="form-group">
								<label class="col-md-4 control-label"> Vessel Name <span
									style="color: red;">*</span>
								</label> <label class="col-md-1 control-label"></label>
								<div custom-select ng-model="fruit"></div>
								<div class="col-md-6 inputGroupContainer">
									<selectivity list="vesselList"
										property="vesselSectorData.vesselCode" id="vesselCode"
										ng-model="vesselSectorData.vesselCode" name="vesselCode"
										form-name="vesselSectorForm" validation="required"
										friendly-name="Vessel Name"></selectivity>
								</div>
							</div>
						</div>
						<div class="col-md-4">
							<div class="form-group">
								<label class="col-md-4 control-label">Capacity(General)
								</label>
								<div class="col-md-5">
									<input type="text" class="text-right form-control input-sm"
										name="vesselCapacity"
										ng-model="vesselSectorData.vesselCapacity" readonly="readonly" />
								</div>
							</div>
						</div>
					</fieldset>
				</div>
				<div class="row ">
					<div class="col-sm-12 col-md-12">
						<fieldset class="capacity-fieldset"
							style="width: 100%; border: 1px solid #a0a0a0; margin: 0px auto; padding: 0px 8px 0px 13px; border-radius: 10px;">
							<legend class="capacity-legend"
								style="padding: 0px 0px 0px 10px; border: none; width: 8%;">Capacity</legend>
							<div class="tab-content well">
								<!-- ngRepeat: tab in tabs -->
								<div class="tab-pane active">
									<div class="row book-widget-row">
									<div class="col-sm-12 col-md-6 col-lg-6">
										<fieldset>											
												
													<div class="form-group">
														<label class="col-md-5 control-label"> Total Capacity <span
															style="color: red;">*</span>
														</label>
														<div class="col-md-6">
															<input type="text"
																class="text-right form-control input-sm"
															    name="totalCapacity"
																ng-model="vesselSectorData.totalCapacity"
																validation="required|numeric"
																friendly-name="Total Capacity">
														</div>
													</div>
												
												
													<div class="form-group">
														<label class="col-md-5 control-label"> Weight <span
															style="color: red;">*</span>
														</label>
														<div class="col-md-6">
															<input type="text"
																class="text-right form-control input-sm"
																name="totalWeight"
																ng-model="vesselSectorData.totalWeight"
																validation="required|numeric" friendly-name="Weight">
														</div>
													</div>
											
											
													<div class="form-group">
														<label class="col-md-5 control-label"> Total IMCO
															Capacity(Tonnes) <span style="color: red;">*</span>
														</label>
														<div class="col-md-6">
															<input type="text"
																class="text-right form-control input-sm"
																name="totalImcoCapacity"
																ng-model="vesselSectorData.totalImcoCapacity"
																 validation="required|numeric"
																friendly-name="Total IMCO Capacity">
														</div>
													</div>
												
												
													<div class="form-group">
														<label class="col-md-5 control-label"> Total Refer
															Capacity(Points) <span style="color: red;">*</span>
														</label>
														<div class="col-md-6">
															<input type="text"
																class="text-right form-control input-sm"
																name="totalReferCapacity"
																ng-model="vesselSectorData.totalReferCapacity"
																
																validation="required|numeric"
																friendly-name=" Total Refer Capacity">
														</div>
													</div>
												
											
											
												<div class="form-group">
													<label class="col-md-5 control-label"> OOG Capacity
														<span style="color: red;">*</span>
													</label>
													<div class="col-md-6">
														<input type="text"
															class="text-right form-control input-sm"
															name="oogCapacity"
															ng-model="vesselSectorData.oogCapacity"
															validation="required|numeric"
															friendly-name=" OOG Capacity ">
													</div>
												</div>
											
												
												</fieldset>
											</div>
											
				                         	<div class="col-sm-12 col-md-10 col-lg-6">
											<fieldset>												
													 <div class="form-group col-md-5 col-lg-4">
														<label class="col-md-10 control-label">EB
															Allocation</label>
															</div>
															<div class="form-group col-md-5 col-lg-4">
														<div class="col-md-7 inputGroupContainer"><span>Total Tues</span>
															<input type="text" class="form-control input-sm"
																data-ng-model="vesselSectorData.ebAllocation"
																name="ebAllocation" friendly-name="EB Allocation"
																validation="numeric" id="ebAllocation" />
														</div>
														</div>
														<div class="form-group col-md-5 col-lg-4">
														<div class="col-md-7 inputGroupContainer"><span>Weight</span>
															<input type="text" class="form-control input-sm"
																data-ng-model="vesselSectorData.ebAllocationWeight"
																name="ebAllocationWeight" friendly-name="EB Allocation Weight"
																validation="numeric" id="ebAllocationWeight" />
														</div>
														</div>
													  <div class="form-group col-md-5 col-lg-4">
														<label class="col-md-10 control-label">WB
															Allocation</label>
															</div>
															<div class="form-group col-md-5 col-lg-4">
														<div class="col-md-7 inputGroupContainer"><span>Total Tues</span>
															<input type="text" class="form-control input-sm"
																data-ng-model="vesselSectorData.wbAllocation"
																name="wbAllocation" friendly-name="WB Allocation"
																validation="numeric" id="wbAllocation" />
														</div>	
														</div>
														<div class="form-group col-md-5 col-lg-4">
														<div class="col-md-7 inputGroupContainer"><span>Weight</span>
															<input type="text" class="form-control input-sm"
																data-ng-model="vesselSectorData.wbAllocationWeight"
																name="wbAllocationWeight" friendly-name="WB Allocation Weight"
																validation="numeric" id="wbAllocationWeight" />
														</div>
														</div>
														<div class="form-group col-md-5 col-lg-4">												
													<label class="col-md-10 control-label">NB Allocation</label>
													</div>
															<div class="form-group col-md-5 col-lg-4">
													<div class="col-md-7 inputGroupContainer"><span>Total Tues</span>
														<input type="text" class="form-control input-sm"
															data-ng-model="vesselSectorData.nbAllocation"
															name="nbAllocation" friendly-name="NB Allocation"
															validation="numeric" id="nbAllocation" />
													</div>
													</div>
													<div class="form-group col-md-5 col-lg-4">
														<div class="col-md-7 inputGroupContainer"><span>Weight</span>
															<input type="text" class="form-control input-sm"
																data-ng-model="vesselSectorData.nbAllocationWeight"
																name="nbAllocationWeight" friendly-name="NB Allocation Weight"
																validation="numeric" id="nbAllocationWeight" />
														</div>
														</div>
													<div class="form-group col-md-5 col-lg-4">
													<label class="col-md-10 control-label">SB Allocation</label>
													</div>
															<div class="form-group col-md-5 col-lg-4">
													<div class="col-md-7 inputGroupContainer"><span>Total Tues</span>
														<input type="text" class="form-control input-sm"
															data-ng-model="vesselSectorData.sbAllocation"
															name="sbAllocation" friendly-name="SB Allocation"
															validation="numeric" id="sbAllocation" />
													</div> 
												</div>	
												<div class="form-group col-md-5 col-lg-4">
														<div class="col-md-7 inputGroupContainer"><span>Weight</span>
															<input type="text" class="form-control input-sm"
																data-ng-model="vesselSectorData.sbAllocationWeight"
																name="sbAllocationWeight" friendly-name="SB Allocation Weight"
																validation="numeric" id="sbAllocationWeight" />
														</div>
														</div> 								
										</fieldset>
										</div>										
									</div>
								</div>
							</div>
						</fieldset>
					</div>
				</div>
				<div>
					<br>
				</div>
				<div class="row">
					<div class="col-sm-12 col-md-12">
						<tabset justified="true" class="tab-container" Customer="true">
						<tab heading="Vessel Allocation">
						<div class="well">
							<div class="row">
								<div class="col-sm-12 col-md-12 col-lg-12">
									<div>
										<div class="row ">
											<fieldset>
												<div class="col-sm-12 col-md-4 col-lg-4">
													<div class="form-group">
														<label class="col-md-6 control-label"> From Date <span
															style="color: red;">*</span>
														</label>
														<div class="col-md-6">
															<ng-bs3-datepicker
																data-ng-model="vesselSectorData.vesFromDate"
																property="vesselSectorData.vesFromDate" id="vesFromDate"
																name="vesFromDate" validation="required"
																friendly-name="From Date" form-name="vesselSectorForm" />
														</div>
													</div>
												</div>
												<div class="col-sm-12 col-md-4 col-lg-4">
													<div class="form-group">
														<label class="col-md-6 control-label"> To Date <span
															style="color: red;">*</span>
														</label>
														<div class="col-md-6">
															<ng-bs3-datepicker property="vesselSectorData.vesToDate"
																ng-model="vesselSectorData.vesToDate" id="vesToDate"
																name="vesToDate" validation="required"
																friendly-name="To Date" form-name="vesselSectorForm"></ng-bs3-datepicker>
														</div>
													</div>
												</div>
											</fieldset>
										</div>
										<div class="row padding-top-15">
											<div class="col-md-12">
												<table class="table table-striped b-t b-light">
													<thead>
														<tr>
															<th class="width_1">SELECT</th>
															<th class="width_1">S.No</th>
															<th class="width_6 text-center">JV Partner Account <span
																style="color: red;">*</span>
															</th>
															<th class="width_3 text-center">Total Teus <span
																style="color: red;">*</span>
															</th>
															<th class="width_3 text-center">Weight <span
																style="color: red;">*</span>
															</th>
															<th class="width_3 text-center">Percentage <span
																style="color: red;">*</span>
															</th>
															<th class="width_3 text-center">TOTAL NSA MVS <span
																style="color: red;">*</span>
															</th>


														</tr>
													</thead>
													<tbody
														ng-repeat="(tIndex, vesselAllocation) in vesselSectorData.vesselTab">
														<tr>
															<td><label class="i-checks m-b-none"> <input
																	type="checkbox" ng-model="vesselAllocation.select"
																	id="section{{tIndex}}"> <i></i>
															</label></td>
															<td><label for="serialNo"
																class="control-label col-xs-4">{{tIndex+1}}</label></td>
															<td>
																<div class="row">
																	<div class="col-xs-12">
																		<selectivity list="slotAccountList"
																			property="vesselAllocation.mloCode"
																			id="mloCode{{tIndex+1}}"
																			name="{{ 'mloCode' + tIndex }}"
																			form-name="vesselSectorForm"
																			ng-model="vesselAllocation.mloCode"
																			validation="required"
																			friendly-name="{{ 'Row' + (tIndex+1) + '(JV Partner Account)'}}"></selectivity>
																	</div>
																</div>
															</td>
															<td>
																<div class="row">
																	<div class="col-xs-12">
																		<input type="text"
																			class="text-right form-control input-sm"
																			id="totalTeus{{tIndex+1}}"
																			name="{{ 'totalTeus' + tIndex }}"
																			data-ng-model="vesselAllocation.totalTeus"
																			property="vesselAllocation.totalTeus"
																			validation="required|numeric"
																			friendly-name="{{ 'Row' + (tIndex+1) + '(Total Teus)'}}"
																			form-name="vesselSectorForm" />
																	</div>
																</div>
															</td>
															<td>
																<div class="row">
																	<div class="col-xs-12">
																		<input type="text"
																			class="text-right form-control input-sm"
																			id="weight{{tIndex+1}}"
																			name="{{ 'weight' + tIndex }}"
																			data-ng-model="vesselAllocation.weight"
																			property="vesselAllocation.weight"
																			validation="required|numeric"
																			friendly-name="{{ 'Row' + (tIndex+1) + '(Weight)'}}"
																			form-name="vesselSectorForm" />
																	</div>
																</div>
															</td>
															<td>
																<div class="row">
																	<div class="col-xs-12">
																		<input type="text"
																			class="text-right form-control input-sm"
																			id="percentage{{tIndex+1}}"
																			name="{{ 'percentage' + tIndex }}"
																			property="vesselAllocation.percentage"
																			data-ng-model="vesselAllocation.percentage"
																			validation="required|numeric"
																			form-name="vesselSectorForm"
																			friendly-name="{{ 'Row' + (tIndex+1) + '(Percentage)'}}" />
																	</div>
																</div>
															</td>
															<td>
																<div class="row">
																	<div class="col-xs-12">
																		<input type="text"
																			class="text-right form-control input-sm"
																			id="nhsmoves{{tIndex+1}}"
																			name="{{ 'nhsmoves' + tIndex }}"
																			property="vesselAllocation.nhsmoves"
																			data-ng-model="vesselAllocation.nhsmoves"
																			validation="required|numeric"
																			form-name="vesselSectorForm"
																			friendly-name="{{ 'Row' + (tIndex+1) + '(Total NHS Moves)'}}" />
																	</div>
																</div>
															</td>

														</tr>
													</tbody>
												</table>
												<div class="padding-right-5">
													<button ng-click="addRow(vesselSectorData.vesselTab)"
														class="btn btn-sm btn-info" tooltip="Add Row"
														type="button">
														<i class="fa fa-plus"></i>
													</button>
													<button ng-click="removeRow(vesselSectorData.vesselTab)"
														class="btn btn-sm btn-danger" type="button"
														tooltip="Delete">
														<i class="fa  fa-trash-o"></i>
													</button>
													<div></div>
												</div>
											</div>
										</div>
									</div>
								</div>
							</div>
						</div>
						</tab> <tab heading="Priority Allocation">
						<div class="well">
							<div class="row">
								<div class="col-sm-12 col-md-12 col-lg-12">
									<div>
										<div class="row ">
											<!--  <fieldset>
            <div class="col-sm-12 col-md-4 col-lg-4">
             <div class="form-group">
              <label class="col-md-6 control-label">
               From Date
              </label>
              <div class="col-md-6">
               <ng-bs3-datepicker property="vesselSectorData.priFromDate" ng-model="vesselSectorData.priFromDate" id="priFromDate" name="priFromDate"
               ></ng-bs3-datepicker>
              </div>
             </div>
            </div>
            <div class="col-sm-12 col-md-4 col-lg-4">
             <div class="form-group">
              <label class="col-md-6 control-label">
               To Date
              </label>
              <div class="col-md-6">
               <ng-bs3-datepicker property="vesselSectorData.priToDate" ng-model="vesselSectorData.priToDate" id="priToDate" name="priToDate"
               ></ng-bs3-datepicker>
              </div>
             </div>
            </div>
           </fieldset> -->
										</div>
										<div class="row padding-top-15">
											<div class="col-md-12">
												<table class="table table-striped b-t b-light">
													<thead>
														<tr>
															<th class="width_1">SELECT</th>
															<th class="width_1">S.No</th>
															<th class="width_4">Customer</th>
															<th class="width_4 text-center">POL</th>
															<th class="width_4 text-center">Total Teus</th>
															<th class="width_4 text-center">Weight</th>
															<th class="width_4 text-center">Percentage</th>

														</tr>
													</thead>
													<tbody
														ng-repeat="(trIndex, priorityAllocation) in vesselSectorData.priorityTab">
														<tr>
															<td><label class="i-checks m-b-none"> <input
																	type="checkbox" ng-model="priorityAllocation.select"
																	id="section{{trIndex}}"> <i></i>
															</label></td>
															<td><label for="serialNo"
																class="control-label col-xs-4">{{trIndex+1}}</label></td>
															<td>
																<div class="row">
																	<div class="col-xs-12">
																		<selectivity list="customerList"
																			property="priorityAllocation.mloCode"
																			id="mloCode{{trIndex+1}}"
																			ng-model="priorityAllocation.mloCode"></selectivity>
																	</div>
																</div>
															</td>
															<td>
																<div class="row">
																	<div class="col-xs-12">
																		<selectivity list="polList"
																			property="priorityAllocation.polCode"
																			id="polCode{{trIndex+1}}"
																			name="{{ 'polCode' + trIndex }}"
																			ng-model="priorityAllocation.polCode"></selectivity>
																	</div>
																</div>
															</td>
															<td>
																<div class="row">
																	<div class="col-xs-12">
																		<input type="text"
																			class="text-right form-control input-sm"
																			name="totalTeus"
																			data-ng-model="priorityAllocation.totalTeus"
																			property="priorityAllocation.totalTeus"
																			ng-pattern-restrict="{{numExp}}" />
																	</div>
																</div>
															</td>
															<td>
																<div class="row">
																	<div class="col-xs-12">
																		<input type="text"
																			class="text-right form-control input-sm"
																			name="weight"
																			data-ng-model="priorityAllocation.weight"
																			property="priorityAllocation.weight"
																			ng-pattern-restrict="{{numExp}}" />
																	</div>
																</div>
															</td>
															<td>
																<div class="row">
																	<div class="col-xs-12">
																		<input type="text"
																			class="text-right form-control input-sm"
																			name="percentage"
																			data-ng-model="priorityAllocation.percentage"
																			property="priorityAllocation.percentage"
																			ng-pattern-restrict="{{numExp}}" />
																	</div>
																</div>
															</td>

														</tr>
													</tbody>
												</table>
												<div class="padding-right-5">
													<button
														ng-click="addRowPriority(vesselSectorData.priorityTab)"
														class="btn btn-sm btn-info" tooltip="Add Row"
														type="button">
														<i class="fa fa-plus"></i>
													</button>
													<button
														ng-click="removePriRow(vesselSectorData.priorityTab)"
														class="btn btn-sm btn-danger" type="button"
														tooltip="Delete">
														<i class="fa  fa-trash-o"></i>
													</button>
													<div></div>
												</div>
											</div>
										</div>
									</div>
								</div>
							</div>
						</div>
						</tab> </tabset>
					</div>
				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button ng-model="add" class="btn btn-success"
								ng-if="!vesselSectorData.isEdit" type="button"
								class="btn btn-success"
								ng-click="save(vesselSectorForm,vesselSectorData)">
								<i class="fa fa-save"></i> Save
							</button>
							<button class="btn btn-success" ng-if="vesselSectorData.isEdit"
								type="button"
								ng-click="update(vesselSectorForm,vesselSectorData)">
								<i class="fa fa-save"></i> Update
							</button>
							<button class="btn btn-danger" type="reset"
								class="btn btn-success" ng-click="cancel()">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>
				<div class="dt-toolbar-footer">
					<div class="col-sm-6 col-xs-12 hidden-xs"></div>
					<div class="col-xs-12 col-sm-6">
						<div class="dataTables_paginate paging_simple_numbers"
							id="dt_basic_paginate">
							<div st-pagination="" st-items-by-page="itemsByPage"
								st-template="pagination.custom.html"
								style="display: inline;; float: right;"></div>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>