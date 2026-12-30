<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" name="TenderCalenderForm" novalidate
				method="post">
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-6 col-lg-offset-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-4 control-label"> Surveyor Type <span
									style="color: red;"> *</span>
								</label>
								<div class="col-md-4">
									<selectivity list="surveyorTypeList" property="bunker.type"
										id="type" disabled=true></selectivity>
								</div>
							</div>


							<div class="form-group">
								<label class="col-md-4 control-label"
									ng-if="bunker.type ==='Bunker Quantity Survey'"> Bunker
									Confirmation Number <span style="color: red;"> *</span>
								</label>
								<div class="col-md-4"
									ng-if="bunker.type ==='Bunker Quantity Survey' && isEdit">
									<input type="text" class="form-control input-sm"
										name="bunkerconfNumber" property="bunker.bunkerconfNumber"
										id="bunkerconfNumber" ng-model="bunker.bunkerconfNumber"
										validation="required" friendly-name="bunkerconfNumber"
										form-name="TenderCalenderForm" disabled>
								</div>


							</div>
							<!--     <div class="form-group">
        <label class="col-md-4 control-label"  ng-if="isEdit">
         Bunker Confirmation Number
         <span style="color: red;"> *</span>
        </label>
        <div class="col-md-4" ng-if="isEdit">
   <input type="text" class="form-control input-sm" name="bunkerconfNumber"property="bunker.bunkerconfNumber" id="bunkerconfNumber"
             ng-model="bunker.bunkerconfNumber" validation="required" friendly-name="bunkerconfNumber"
											form-name="TenderCalenderForm" disabled>        </div>
        
        
       </div> -->

							<div class="form-group">
								<label class="col-md-4 control-label"> Vessel <span
									style="color: red;"> *</span>
								</label>

								<div class="col-md-4"" >
									<input type="text" class="form-control input-sm" name="port"
										property="bunker.vessel" id="vessel" ng-model="bunker.vessel"
										validation="required" friendly-name="Vessel"
										form-name="TenderCalenderForm" disabled>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label"> Voyage No. <span
									style="color: red;"> *</span>
								</label>

								<div class="col-md-4">
									<input type="text" class="form-control input-sm" name="port"
										property="bunker.voyage" id="voyage" ng-model="bunker.voyage"
										validation="required" friendly-name="Voyage"
										form-name="TenderCalenderForm" disabled>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label"> Date of Survey <span
									style="color: red;"> *</span>
								</label>
								<div class="col-md-4"
									ng-if="bunker.type !='Bunker Quantity Survey'">
									<ng-bs3-datepicker data-ng-model="bunker.surveyorDate"
										date-format="DD/MM/YYYY " form-name="TenderCalenderForm"
										name="surveyorDate" id="surveyorDate" validation="required"
										disabled />
								</div>
								<div class="col-md-4"
									ng-if="bunker.type ==='Bunker Quantity Survey'">
									<ng-bs3-datepicker data-ng-model="bunker.surveyorDate"
										date-format="DD/MM/YYYY " form-name="TenderCalenderForm"
										name="surveyorDate" id="surveyorDate" validation="required"
										disabled />
								</div>

							</div>

							<div class="form-group">
								<label class="col-md-4 control-label"> Port <span
									style="color: red;"> *</span>
								</label>
								<div class="col-md-4"
									ng-if="bunker.type !='Bunker Quantity Survey'">
									<selectivity list="polList" property="bunker.port" id="port"
										disabled=true></selectivity>
								</div>
								<div class="col-md-4"
									ng-if="bunker.type ==='Bunker Quantity Survey'">
									<input type="text" class="form-control input-sm" name="port"
										property="bunker.port" id="port" ng-model="bunker.port"
										validation="required" friendly-name="Port"
										form-name="TenderCalenderForm" disabled>
								</div>
							</div>



							<div class="form-group">
								<label class="col-md-4 control-label"> Surveyor <span
									style="color: red;"> *</span>
								</label>

								<div class="col-md-4">
									<!-- <selectivity list="surveyorList" property="bunker.surveyor"
										id="surveyor" disabled=true></selectivity> -->
									<input type="text" class="form-control input-sm"
										name="mgsulphur" ng-model="bunker.surveyorName"
										validation="required" friendly-name="Survey Name"
										form-name="TenderCalenderForm" disabled>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label"> Surveyor Fee <span
									style="color: red;"> *</span>
								</label>
								<div class="col-md-4">
									<input type="text" class="form-control input-sm"
										name="mgsulphur" ng-model="bunker.surveyFee"
										validation="required" friendly-name="Survey Fee"
										form-name="TenderCalenderForm" disabled>
								</div>
							</div>
						</fieldset>
						<div class="row book-widget-row">
					
					<div class="col-sm-12 col-md-12 col-lg-12" style="text-align: center;">
						<div class="" ng-repeat="(tIndex, filelist) in bunker.files">
								<a id="tbnewExport{{tIndex}}" style="display: none"
											href="{{filelist.filepath}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											<div ng-if="filelist.bunkerCode!=''">
											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)" style="color:green">{{filelist.filename}}</a>
											</div>
							</div>
					</div>
					</div>
					</div>
				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<!--        <button ng-model="add" class="btn btn-success" ng-if="!isEdit" type="button" class="btn btn-success"  ng-click="save(TenderCalenderForm,tenderCalendar)">
        <i class="fa fa-save"></i>
        Save
       </button>
       <button ng-model="add" class="btn btn-success" ng-if="isEdit" type="button" class="btn btn-success" ng-click="update(TenderCalenderForm,tenderCalendar)">
        <i class="fa fa-save"></i>
        Update
       </button>
       <button class="btn btn-info" type="button"  ng-click="reset()">
        <i class="fa fa-undo"></i>
        Reset
       </button> -->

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