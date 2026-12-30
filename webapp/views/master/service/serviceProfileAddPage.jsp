<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<tabset justified="true" class="tab-container"> <tab
			heading="Profile Details">
		<div class="panel-body">
			<form class="form-horizontal" name="serviceMasterForm" novalidate
				method="post">
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="col-md-4 control-label"> Service Code <span
										style="color: red;">*</span>
									</label> <label class="col-md-1 control-label"
										data-ng-if="serviceMaster.isEdit">{{serviceMaster.sectorCode}}</label>
									<div class="col-md-5">
										<selectivity list="sectorMasterList" name="sectorLst"
											property="serviceMaster.sectorCode"
											ng-model="serviceMaster.sectorCode" validation="required"
											friendly-name="Sector" id="sectorLst" object="sectorObj"></selectivity>
										<!-- 										<input type="text" class="form-control input-sm" -->
										<!-- 											data-ng-model="serviceMaster.sectorCode" -->
										<!-- 											data-ng-if="!serviceMaster.isEdit" validation="required" -->
										<!-- 											friendly-name="Service Code" name="sectorCode" -->
										<!-- 											typeahead-min-length='1' -->
										<!-- 											typeahead="r.sectorCode as r.sectorCode for r in serviceList | filter:$viewValue | limitTo:10" -->
										<!-- 											id="sectorCode" /> -->
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label">Commencement Date</label>
									<div class="col-md-5">
										<ng-bs3-datepicker data-ng-model="serviceMaster.commenceDate"
											id="commenceDate" name="commenceDate"
											form-name="serviceMasterForm"
											friendly-name="Commencement Date" />
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> Frequency <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-5">
										<selectivity list="frequencyList" name="frequency"
											property="serviceMaster.frequency"
											ng-model="serviceMaster.frequency" validation="required"
											friendly-name="Frequency" id="frequency"></selectivity>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> Own/JV <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-5">
										<selectivity list="ownJvHdrList" name="ownJvHdr"
											property="serviceMaster.ownJv" ng-model="serviceMaster.ownJv"
											validation="required" friendly-name="ownJv" id="ownJvHdr"></selectivity>
									</div>
								</div>
								<!-- 								<div class="form-group"> -->
								<!-- 									<label class="col-md-4 control-label"> Own/JV <span -->
								<!-- 										style="color: red;">*</span> -->
								<!-- 									</label> -->
								<!-- 									<div class="col-md-6"> -->
								<!-- 										<selectivity list="ownJvHdrList" name="ownJvHdr" -->
								<!-- 											property="serviceMaster.ownJv" ng-model="serviceMaster.ownJv" -->
								<!-- 											validation="required" friendly-name="ownJvHdr" id="ownJvHdr"></selectivity> -->
								<!-- 									</div> -->
								<!-- 								</div> -->
							</fieldset>
						</div>
						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="col-md-4 control-label"> Service Name <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-5">
										<input type="text" class="form-control input-sm" disabled
											data-ng-model="sectorObj.sectorName" name="sectorName"
											validation="required" friendly-name="Service Name"
											id="sectorName" typeahead-min-length='1' />

									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label">Completion Date</label>
									<div class="col-md-5">
										<ng-bs3-datepicker
											data-ng-model="serviceMaster.completionDate"
											id="completionDate" name="completionDate"
											form-name="serviceMasterForm" friendly-name="Completion Date" />
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label">Active</label>

									<div class="col-md-5">
										<div class="radio radio-inline">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0" checked="checked" name="isActive"
												data-ng_model="serviceMaster.isActive" value="Y"
												checked="checked"> <i></i> Yes
											</label>
										</div>
										<div class="radio  radio-inline">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0"
												data-ng_model="serviceMaster.isActive" value="N"
												checked="checked" name="isActive"> <i></i> No
											</label>
										</div>
									</div>






								</div>
							</fieldset>
						</div>
					</div>
				</div>
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="content well">
							<div data-ng-repeat="(trIndex, table) in serviceMaster.tables">
								<div class="row padding-top-15">
									<div class="col-md-12">
										<table
											class="table table-striped table-hover dataTable no-footer">
											<thead>
												<tr>
													<th colspan="5"></th>
													<th colspan="2" class="text-center">Berthing Time</th>
													<th colspan="2" class="text-center">Port Stay Time</th>
													<th colspan="4"></th>
													<th colspan="3" class="text-center">Steaming Time</th>
												</tr>
												<tr>
													<th class="text-center width_1"></th>
													<th class="text-center width_1">Sl.No</th>
													<th class="text-center width_10">Port ISO</th>
													<th class="text-center width_5">Ports Transitted</th>
													<!-- 													<th class="text-center width_6">Trans. Hub</th> -->
													<th class="text-center width_8">Leg Declaration</th>
													<th class="text-center width_7">Hr</th>
													<th class="text-center width_6">Min</th>
													<th class="text-center width_7">Hr</th>
													<th class="text-center width_6">Min</th>
													<th class="text-center width_8">Out</th>
													<th class="text-center width_8">Zone</th>
													<th class="text-center width_8">Dist</th>
													<th class="text-center width_8">Speed</th>
													<th class="text-center width_7">Hr</th>
													<th class="text-center width_6">Min</th>
													<th class="text-center width_1"></th>
												</tr>
											</thead>
											<tbody data-ng-repeat="(trIndex, row) in table.row"
												ng-controller="ServiceProfTableCtrl">
												<tr>

													<td><label class="i-checks m-b-none"> <input
															type="checkbox" data-ng-model="row.section[$index]"><i></i>
													</label></td>

													<td>{{trIndex+1}}</td>
													<td><selectivity list="portIsoList"
															property="row.portIsoCode" ng-model="row.portIsoCode"></selectivity>
													</td>
													<td><selectivity list="row.portList"
															property="row.portCode" ng-model="row.portCode"></selectivity>
													</td>
													<td><selectivity list="legList"
															ng-model="row.legDescription"
															property="row.legDescription"
															id="legDescription{{trIndex+1}}"
															name="legDescription{{trIndex+1}}"
															object="legDescription"></selectivity></td>
													<td><input type="text" class="form-control input-sm"
														data-ng-model="row.berthHour"
														name="berthHour{{trIndex+1}}" id="berthHour{{trIndex+1}}" /></td>
													<td><input type="text" class="form-control input-sm"
														data-ng-model="row.berthMin" name="berthMin{{trIndex+1}}"
														id="berthMin{{trIndex+1}}" /></td>
													<td><input type="text" class="form-control input-sm"
														data-ng-model="row.stayHour" name="stayHour{{trIndex+1}}"
														id="stayHour{{trIndex+1}}" /></td>
													<td><input type="text" class="form-control input-sm"
														data-ng-model="row.stayMin" name="stayMin{{trIndex+1}}"
														id="stayMin{{trIndex+1}}" /></td>
													<td><input type="text" class="form-control input-sm"
														data-ng-model="row.outValue" name="out{{trIndex+1}}"
														id="out{{trIndex+1}}" /></td>
													<td><input type="text" class="form-control input-sm"
														data-ng-model="row.zoneValue" name="zone{{trIndex+1}}"
														id="zone{{trIndex+1}}" /></td>
													<td><input type="text" class="form-control input-sm"
														data-ng-model="row.distance" name="distance{{trIndex+1}}"
														id="distance{{trIndex+1}}" data-ng-blur="calcSeaTime(row)" /></td>
													<td><input type="text" class="form-control input-sm"
														data-ng-model="row.speed" name="speed{{trIndex+1}}"
														id="speed{{trIndex+1}}" data-ng-blur="calcSeaTime(row)" /></td>
													<td><input type="text" class="form-control input-sm"
														data-ng-model="row.steamingHour"
														name="steamingHour{{trIndex+1}}"
														id="steamingHour{{trIndex+1}}" /></td>
													<td><input type="text" class="form-control input-sm"
														data-ng-model="row.steamingMin"
														name="steamingMin{{trIndex+1}}"
														id="steamingMin{{trIndex+1}}" /></td>
													<td><span class="line-height-30 cursor-pointer">
															<i class="fa fa-expand"
															data-ng-click="showPortPopup(row,$index)"
															title="Port Window Details"> </i>
													</span>
														<button data-ng-click="addRow(table,trIndex)"
															class="btn btn-success" type="button">
															<i class="fa fa-plus" aria-hidden="true"></i>
														</button></td>
												</tr>
											</tbody>
										</table>
										<!-- 										<button ng-click="addRow(table)" class="btn btn-primary"
											type="button">
											<i class="fa fa-plus"></i> Add Row
										</button>
 -->
										<div class="padding-top-10">
											<button data-ng-click="removeRow(table)"
												class="btn btn-danger" type="button">
												<i class="fa fa-trash-o"></i>
											</button>
										</div>


									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
				<br>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success ng-scope" type="button"
								class="btn btn-success" data-ng-if="!serviceMaster.isEdit"
								data-ng-click="save(serviceMasterForm,serviceMaster)">
								<i class="fa fa-save"></i> Save
							</button>

							<button class="btn btn-success ng-scope" type="button"
								class="btn btn-success" data-ng-if="serviceMaster.isEdit"
								data-ng-click="update(serviceMasterForm,serviceMaster)">
								<i class="fa fa-save"></i> Update
							</button>

							<button class="btn btn-info" type="button"
								data-ng-if="!serviceMaster.isEdit" data-ng-click="reset(serviceMasterForm)">
								<i class="fa fa-undo"></i> Reset
							</button>
							<button class="btn btn-primary" type="button"
								data-ng-if="serviceMaster.isEdit" data-ng-click="reset1()">
								<i class="fa fa-undo"></i> Reset
							</button>

							<button class="btn btn-danger" data-ng-click="cancel()"
								type="button">
								<i class="fa fa-close"></i>Cancel
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
		</tab> <tab heading="Details">
		<div class="panel-body">
			<form class="form-horizontal" name="serviceMasterDetailForm"
				novalidate method="post">
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="content well">
							<div>
								<div class="row padding-top-15">
									<div class="col-md-12">
										<table
											class="table table-striped table-hover dataTable no-footer">
											<thead>
												<tr>
													<th class="text-center width_1"></th>
													<!-- 													<th class="text-center width_1">Frequency</th> -->
													<th class="text-center width_5">Vsl. Optr</th>
													<th class="text-center width_6">Vessel</th>
													<th class="text-center width_14">Nominal Capacity</th>
													<th class="text-center width_7">Effective Capacity</th>
												</tr>
											</thead>
											<tbody>
												<tr
													data-ng-repeat="(tIndex, row) in serviceMaster.detailTables">

													<td><label class="i-checks m-b-none"> <input
															type="checkbox" ng-model="row.section"><i></i>
													</label></td>

													<td><selectivity list="ownjvList" ng-model="row.ownJv"
															property="row.ownJv"> </selectivity></td>
													<td><selectivity list="vesselList"
															ng-model="row.vessel" property="row.vessel"
															id="vessel{{trIndex+1}}" name="vessel{{trIndex+1}}"></selectivity>
													</td>
													<td><input type="text" class="form-control input-sm"
														data-ng-model="row.nominalCapacity"
														name="nominalCapacity{{trIndex+1}}"
														id="nominalCapacity{{trIndex+1}}" /></td>
													<td><input type="text" class="form-control input-sm"
														data-ng-model="row.effectiveCapacity"
														name="effectiveCapacity{{trIndex+1}}"
														id="effectiveCapacity{{trIndex+1}}" /></td>
												</tr>
											</tbody>
										</table>
										<div class="padding-top-10">
											<button ng-click="addDetRow(table)" class="btn btn-primary"
												type="button">
												<i class="fa fa-plus"></i> Add Row
											</button>
											<button data-ng-click="removeDetRow()" class="btn btn-danger"
												type="button">
												<i class="fa fa-trash-o"></i>
											</button>
										</div>


									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
				<br>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success ng-scope" type="button"
								class="btn btn-success" data-ng-if="!serviceMaster.isEdit"
								data-ng-click="saveDet(serviceMasterDetailForm,serviceMaster)">
								<i class="fa fa-save"></i> Save
							</button>

							<button class="btn btn-success ng-scope" type="button"
								class="btn btn-success" data-ng-if="serviceMaster.isEdit"
								data-ng-click="updateDet(serviceMasterDetailForm,serviceMaster)">
								<i class="fa fa-save"></i> Update
							</button>

							<button class="btn btn-info" type="button"
								data-ng-if="!serviceMaster.isEdit" data-ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>
							<button class="btn btn-primary" type="button"
								data-ng-if="serviceMaster.isEdit" data-ng-click="reset1()">
								<i class="fa fa-undo"></i> Reset
							</button>

							<button class="btn btn-danger" data-ng-click="cancel()"
								type="button">
								<i class="fa fa-close"></i>Cancel
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
		</tab> </tabset>
	</div>
</div>