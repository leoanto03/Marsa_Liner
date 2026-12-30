<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" name="VesselCharterCreationForm" role="form"
				novalidate method="post">

				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-6 col-lg-offset-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-4 control-label"> Vessel Code<span
									style="color: red;"> *</span>
								</label>
								<div class="col-md-4">
									<selectivity list="vesselList" ng-model="vesselchar.vesselid" property="vesselchar.vesselid"
										id="vessel_Code" name="vesselCode"></selectivity>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label">Service<span
									style="color: red;"> *</span>
								</label>
								<div class="col-md-4">
									<selectivity list=sectorList ng-model="vesselchar.sectorid" property="vesselchar.sectorid"
										id="sector_code" name="sector"></selectivity>
								</div>
							</div>
							
							<div class="form-group">

								<label class="col-md-4 control-label">Charter From Date<span
									style="color: red;"> *</span>
								</label>
								<div class="col-md-4">
									<ng-bs3-datepicker ng-model="vesselchar.charfromdate"
										 id="charter_fromdate"
										 name="charterfromdate" 
										date-format="DD/MM/YYYY"/>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> Charter To Date<span
									style="color: red;"> *</span>
								</label>
								<div class="col-md-4">
									<ng-bs3-datepicker ng-model="vesselchar.chartodate"
										id="charterto_date" 
										 date-format="DD/MM/YYYY"/>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Effective Capacity
								</label>
								<div class="col-md-4">
									<input rows="2" class="form-control" name="Description"
										ng-pattern-restrict="^\d+(?:\.\d{0,3})?$" id="charter_amount"
										name="charteramount" ng-model="vesselchar.effcapacity">
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label">Daily Charter/Hire
								</label>
								<div class="col-md-4">
									<input rows="2" class="form-control" name="Description"
										ng-pattern-restrict="^\d+(?:\.\d{0,3})?$" id="charter_amount"
										name="charteramount" ng-model="vesselchar.charteramount">
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label">Revised
									Charter/Hire </label>
								<div class="col-md-4">
									<input rows="2" class="form-control" name="Description"
										ng-pattern-restrict="^\d+(?:\.\d{0,3})?$" id="charter_amount"
										name="charteramount" ng-model="vesselchar.revisehire">
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label">Notice to be
									issued (days) </label>
								<div class="col-md-4">
									<input rows="2" class="form-control" name="Description"
										ng-pattern-restrict="^\d+(?:\.\d{0,3})?$" id="charter_amount"
										name="charteramount" ng-model="vesselchar.noticedays">
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> Charter
									Period(Min) </label>
								<div class="col-md-5">
									<select class="input-md  width_48"
										ng-model="vesselchar.charterPeriodMinType" validation="required"
										friendly-name="{{ 'Tab ' + ($index+1) + '(Charter Period Min Type)'}}"
										name="charterPeriodMinType"
										ng-options="periodType.id as periodType.text for periodType in periodTypes"
										ng-change="changeMin(vesselchar.charterPeriodMinType)">
									</select> <input type="text" class="input-md width_48"
										data-ng-model="vesselchar.charterPeriodMinCount" allow-only-numbers>

								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> Charter
									Period(Max) </label>
								<div class="col-md-5">
									<select class="input-md  width_48"
										ng-model="vesselchar.charterPeriodMaxType" validation="required"
										friendly-name="{{ 'Tab ' + ($index+1) + '(Charter Period Max Type)'}}"
										name="charterPeriodMaxType"
										ng-options="periodType.id as periodType.text for periodType in periodTypes"
										ng-change="changeMax(vesselchar.charterPeriodMaxType)">
									</select> <input type="text" class="input-md width_48"
										data-ng-model="vesselchar.charterPeriodMaxCount" allow-only-numbers>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label">EWRI </label>
								<div class="col-md-4">
									<input rows="2" class="form-control" name="Description"
										ng-pattern-restrict="^\d+(?:\.\d{0,3})?$" id="charter_amount"
										name="charteramount" ng-model="vesselchar.ewriamount">
								</div>
							</div>
							

						</fieldset>
					</div>
				</div>

				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<!-- <button class="btn btn-success" type="button" ng-if="!edit"
								class="btn btn-success" ng-click="savefunction(vesselchar)">
								<i class="fa fa-save"></i> Save
							</button>
							<button class="btn btn-success" ng-if="edit"
								ng-click="update(vesselchar)">
								<i class="fa fa-save"></i> Update
							</button> -->
							<button class="btn btn-info" type="button" ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>
							<button class="btn btn-danger" type="reset"
								class="btn btn-success" ng-click="cancel()">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>

			</form>
		</div>
	</div>
</div>