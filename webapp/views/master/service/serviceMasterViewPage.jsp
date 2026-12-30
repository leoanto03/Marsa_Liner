<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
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
								<!-- <div class="col-md-5">
									<input type="text" class="form-control input-sm"
										data-ng-model="serviceMaster.sectorCode"
										data-ng-if="!serviceMaster.isEdit" validation="required"
										friendly-name="Service Code" name="sectorCode"
										typeahead-min-length='1'
										typeahead="r.sectorCode as r.sectorCode for r in serviceList | filter:$viewValue | limitTo:10"
										id="sectorCode" />
								</div> -->
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Commencement Date</label>
								<div class="col-md-5">
									<div class='input-group date datetimepick'>
										<input type="text" class="form-control" disabled="true"
											data-ng-model="serviceMaster.commenceDate"
											placeholder="dd/mm/yyyy" id="commenceDate"
											name="commenceDate" value="{{objServiceMasterItem.commenceDate}}" />
										<span class="input-group-addon"> <span
											class="glyphicon glyphicon-calendar"> </span>
										</span>
									</div>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> Equipment Control
									Enabled <span style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio" 
											class="radiobox style-0" checked="checked"
											name="eqmtCntrlEnable"
											data-ng_model="serviceMaster.eqmtCntrlEnable" value="Y"
											checked="checked"> <i></i> Yes
										</label>
									</div>
									<div class="radio  radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											data-ng_model="serviceMaster.eqmtCntrlEnable" value="N"
											checked="checked" name="eqmtCntrlEnable"> <i></i> No
										</label>
									</div>
								</div>




							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> Operation since <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" disabled="true"
										data-ng-model="serviceMaster.operationSince" name="operationSince"
										validation="required" friendly-name="Operation since"
										id="operationSince">
								</div>
							</div>
							
							      <div class="form-group">
        <label class="col-md-4 control-label" > Created By</label>
        <div class="col-md-5">
<!--          <input type="text" class="text-left form-control input-sm"
          name="modifiedBy" ng-model="surchargeData.modifiedBy:" > -->
           <label class="col-md-12 control-label" style="text-align: left;">{{serviceMaster.createdBy}}</label>
        </div>
       </div>
        <div class="form-group">
        <label class="col-md-4 control-label">Created Date</label>
        <div class="col-md-5">
<!--          <input type="text" class="text-left form-control input-sm"
          name="modifiedDate" ng-model="surchargeData.modifiedDate" > -->
           <label class="col-md-12 control-label" style="text-align: left;">{{serviceMaster.createdDate}}</label>
        </div>
       </div>
						</fieldset>
					</div>
					<div class="col-sm-6 col-md-6 col-lg-6">
						<fieldset>
							<div class="form-group">
								<label class="col-md-4 control-label"> Service Name <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" disabled="true"
										data-ng-model="serviceMaster.sectorName" name="sectorName"
										validation="required" friendly-name="Service Name"
										id="sectorName" typeahead-min-length='1'
										typeahead="r.sectorName as r.sectorName for r in serviceList | filter:$viewValue | limitTo:10" />

									<!-- <input type="text" class="form-control input-sm journalVoucher-textBox" ng-model="serviceMaster.sectorName"  name="sector Name" id="sectorName" validator="required" message-id="sectorName"  valid-method="submit"
          typeahead-min-length='1' typeahead="r.sectorName as r.sectorName for r in serviceList | filter:$viewValue | limitTo:10" />
          
           -->
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Completion Date</label>
								<div class="col-md-5">
									<div class='input-group date datetimepick'>
										<input type="text" class="form-control" disabled="true"
											data-ng-model="serviceMaster.completionDate"
											placeholder="dd/mm/yyyy" name="completionDate"
											id="completionDate" value="{{serviceMaster.completionDate}}" />
										<span class="input-group-addon"> <span
											class="glyphicon glyphicon-calendar"> </span>
										</span>
									</div>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Active</label>

								<div class="col-md-5">
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio" 
											class="radiobox style-0" checked="checked" name="isActive"
											data-ng_model="serviceMaster.isActive" value="Y" checked="checked">
											<i></i> Yes
										</label>
									</div>
									<div class="radio  radio-inline">
										<label class="i-checks"> <input type="radio" 
											class="radiobox style-0" data-ng_model="serviceMaster.isActive"
											value="N" checked="checked" name="isActive"> <i></i>
											No
										</label>
									</div>
								</div>






							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Company Location </label>
								<div class="col-md-5 inputGroupContainer">
									<selectivity list="companyList"
										property="serviceMaster.companyCode" id="companyCode" disabled="true"
										ng-model="serviceMaster.companyCode" name="companyCode"
										form-name="serviceMasterForm" validation="required"
										friendly-name="Company Location"></selectivity>
								</div>
							</div>
							
													      <div class="form-group">
        <label class="col-md-4 control-label" > Modified By</label>
        <div class="col-md-5">
           <label class="col-md-12 control-label" style="text-align: left;">{{serviceMaster.modifiedBy}}</label>
        </div>
       </div>
        <div class="form-group">
        <label class="col-md-4 control-label">Modified Date</label>
        <div class="col-md-5">
<!--          <input type="text" class="text-left form-control input-sm"
          name="modifiedDate" ng-model="surchargeData.modifiedDate" > -->
           <label class="col-md-12 control-label" style="text-align: left;">{{serviceMaster.modifiedDate}}</label>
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
										<table class="table table-striped table-hover dataTable no-footer">
											<thead>
												<tr>
													<th colspan="5" ></th>
													<th colspan="2" class="text-center">Berthing Time</th>
													<th colspan="2" class="text-center">Port Stay Time</th>
													<th colspan="4" ></th>
													<th colspan="3" class="text-center">Steaming Time</th>
												</tr>
												<tr >
													<th class="text-center width_1"></th>
													<th class="text-center width_1">Sl.No</th>
													<th class="text-center width_5">Ports Transitted</th>
													<th class="text-center width_6">Trans. Hub</th>
													<th class="text-center width_14">Leg Declaration</th>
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
											<tbody data-ng-repeat="(trIndex, row) in table.row">
												<tr>

													<td><label class="i-checks m-b-none">
															<input type="checkbox" data-ng-model="row.section[$index]"><i></i>
													</label></td>

													<td>{{trIndex+1}}</td>
													<td><selectivity list="portList" disabled="true"
															property="row.portCode" ng-model="row.portCode"
															></selectivity>
													</td>
													<td><selectivity list="hubList" disabled="true"
															ng-model="row.transhipmentHub"
															property="row.transhipmentHub"
															>
														</selectivity></td>
													<td><selectivity list="legList" disabled="true"
															ng-model="row.legDescription"
															property="row.legDescription" id="legDescription"
															name="legDescription" 
															object="legDescription"></selectivity>
													</td>
													<td><input type="text" class="form-control input-sm" disabled="true"
														data-ng-model="row.berthHour" 
														name="berthHour" id="berthHour" /></td>
													<td><input type="text" class="form-control input-sm" disabled="true"
														data-ng-model="row.berthMin" 
														name="berthMin" id="berthMin" /></td>
													<td><input type="text" class="form-control input-sm" disabled="true"
														data-ng-model="row.stayHour" 
														name="stayHour" id="stayHour" /></td>
													<td><input type="text" class="form-control input-sm" disabled="true"
														data-ng-model="row.stayMin" 
														name="stayMin" id="stayMin" /></td>
													<td><input type="text" disabled="true"
														class="form-control input-sm" data-ng-model="row.outValue"
														name="out" id="out" /></td>
													<td><input type="text" disabled="true"
														class="form-control input-sm" data-ng-model="row.zoneValue"
														 name="zone" id="zone" /></td>
													<td><input type="text" disabled="true"
														class="form-control input-sm" data-ng-model="row.distance"
														 name="distance" id="distance"
														data-ng-blur="calcSeaTime(row)" /></td>
													<td><input type="text" disabled="true"
														class="form-control input-sm" data-ng-model="row.speed"
														 name="speed" id="speed"
														data-ng-blur="calcSeaTime(row)" /></td>
													<td><input type="text" class="form-control input-sm" disabled="true"
														data-ng-model="row.steamingHour" 
														name="steamingHour" id="steamingHour" /></td>
													<td><input type="text" class="form-control input-sm" disabled="true"
														data-ng-model="row.steamingMin" 
														name="steamingMin" id="steamingMin" /></td>
													<!-- <td>
													<button data-ng-click="addRow(table,trIndex)" class="btn btn-success"
											type="button">
													 <i class="fa fa-plus"
														 aria-hidden="true"></i></button>
													</td> -->
												</tr>
											</tbody>
										</table>
<!-- 										<button ng-click="addRow(table)" class="btn btn-primary"
											type="button">
											<i class="fa fa-plus"></i> Add Row
										</button>
 -->			
 										<!-- <div class="padding-top-10"><button data-ng-click="removeRow(table)" class="btn btn-danger"
											type="button">
											<i class="fa fa-trash-o"></i> 
										</button>
										</div> -->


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
							<!-- <button class="btn btn-success ng-scope" type="button"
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
								data-ng-if="!serviceMaster.isEdit" data-ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>
							<button class="btn btn-primary" type="button"
								data-ng-if="serviceMaster.isEdit" data-ng-click="reset1()">
								<i class="fa fa-undo"></i> Reset
							</button> -->

							<button class="btn btn-danger" data-ng-click="cancel()" type="button">
								<i class="fa fa-close"></i>Cancel
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>