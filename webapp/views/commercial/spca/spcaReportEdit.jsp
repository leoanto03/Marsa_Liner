<style type="text/css">
.selectivity-placeholder{
	padding-left: 20px;
}
.selectivity-single-select-input{
background: none !important;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
	<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body form-horizontal">
		<form  name="spcaReportForm" method="post" class="form-horizontal" novalidate>
			<div class="row m-t-sm">
				  <input type="hidden" name="id" value="id">
				
				<div class="col-sm-12">
					<fieldset>
					
					   <div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Vessel
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
							
					 <selectivity list="vesselList" property="spcaReport.vessel" id="vessel" ng-model="spcaReport.vessel" name="vessel"  
					 form-name = "spcaReportForm" validation="required"    ></selectivity>							
								 
							</div>
						</div>
					
						 <div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Voyage
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="spcaReport.voyageNo"
									name="voyageNo" form-name = "spcaReportForm"
									validation="required" friendly-name="voyageNo"
									value="{{spcaReport.voyageNo}}">
							</div>
						</div>
						
						 
						 <div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Report Type
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
							
							 <selectivity list="reportTypeList" property="spcaReport.reportType" id="reportType" ng-model="spcaReport.reportType" name="reportType"  
					 form-name = "spcaReportForm" validation="required"    ></selectivity>	
							
								<!-- <input type="text" class="form-control input-sm"
									ng-model="spcaReport.reportType"
									name="reportType" form-name = "spcaReportForm"
									validation="required" friendly-name="report Type"
									value="{{spcaReport.reportType}}"> -->
							</div>
						</div>
					 
					</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> GMT
								 <span style="color: red;">*</span>
								</label>
								<div class="col-md-7 control-label">
										<ng-bs3-datepicker data-ng-model="spcaReport.gmt" date-format="DD/MM/YYYY HH:mm"  id="gmt" form-name="spcaReportForm"
         name="gmt" friendly-name="gmt" validation="required" />
									</div>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Departure Date
								 <span style="color: red;">*</span>
								</label>
								<div class="col-md-7 control-label">
										<ng-bs3-datepicker data-ng-model="spcaReport.eospDeptDatetime" date-format="DD/MM/YYYY HH:mm" id="eospDeptDatetime" form-name="spcaReportForm"
         name="eospDeptDatetime" friendly-name="eospDeptDatetime" validation="required" />
									</div>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Arrival Next Port
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
							
								 <selectivity list="portList" property="spcaReport.arrivalPort" id="arrivalPort" ng-model="spcaReport.arrivalPort" name="arrivalPort"  
					 form-name = "spcaReportForm" validation="required"    ></selectivity>	
					 
								<!-- <input type="text" class="form-control input-sm"
									ng-model="spcaReport.arrivalPort"
									name="arrivalPort" form-name = "spcaReportForm"
									validation="required" friendly-name="arrival Next Port"
									value="{{spcaReport.arrivalPort}}"> -->
							</div>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset>
					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Country
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
							
								 <selectivity list="countryList" property="spcaReport.country" id="country" ng-model="spcaReport.country" name="country"  
					 form-name = "spcaReportForm" validation="required"    ></selectivity>
							 <!--   <input type="text" class="form-control input-sm"
									ng-model="spcaReport.country"
									name="country" form-name = "spcaReportForm"
									validation="required" friendly-name="country"
									value="{{spcaReport.country}}">   -->
							</div>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Distance Covered
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="spcaReport.distanceCover"
									name="distanceCover" form-name = "spcaReportForm"
									validation="required" friendly-name="distance Covered"
									value="{{spcaReport.distanceCover}}">
							</div>
						</div>

					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Speed
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="spcaReport.speed"
									name="speed" form-name = "spcaReportForm"
									validation="required" friendly-name="speed"
									value="{{spcaReport.speed}}">
							</div>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset>
					
					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">FO Supplied
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="spcaReport.bunkerFO"
									name="bunkerFO" form-name = "spcaReportForm"
									validation="required" friendly-name="Fo Supplied"
									value="{{spcaReport.bunkerFO}}">
							</div>
						</div>
						
					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">GO Supplied
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="spcaReport.bunkerGO"
									name="bunkerGO" form-name = "spcaReportForm"
									validation="required" friendly-name="Go Supplied"
									value="{{spcaReport.bunkerGO}}">
							</div>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">FO ROB
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="spcaReport.eospFoDeptRob"
									name="eospFoDeptRob" form-name = "spcaReportForm"
									validation="required" friendly-name="GO ROB"
									value="{{spcaReport.eospFoDeptRob}}">
							</div>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">GO ROB
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="spcaReport.eospGoDeptRob"
									name="eospGoDeptRob" form-name = "spcaReportForm"
									validation="required" friendly-name="report Type"
									value="{{spcaReport.eospGoDeptRob}}">
							</div>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Wind Force
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="spcaReport.windForce"
									name="windForce" form-name = "spcaReportForm"
									validation="required" friendly-name="Wind Force"
									value="{{spcaReport.windForce}}">
							</div>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Sea Condition 
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="spcaReport.seaCondition"
									name="seaCondition" form-name = "spcaReportForm"
									validation="required" friendly-name="Sea Condition"
									value="{{spcaReport.seaCondition}}">
							</div>
						</div>
						</fieldset>
						</div>
						
						<div class="col-sm-12">
					<fieldset>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Reefer Arrival
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="spcaReport.reeferA"
									name="reeferA" form-name = "spcaReportForm"
									validation="required" friendly-name="Reefer Arrival"
									value="{{spcaReport.reeferA}}">
							</div>
						</div>
					
							<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Reefer Discharged
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="spcaReport.reeferD"
									name="reeferD" form-name = "spcaReportForm"
									validation="required" friendly-name="Reefer Discharged"
									value="{{spcaReport.reeferD}}">
							</div>
						</div>
						
							<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Reefer Loading
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="spcaReport.reeferL"
									name="reeferL" form-name = "spcaReportForm"
									validation="required" friendly-name="Reefer Loading"
									value="{{spcaReport.reeferL}}">
							</div>
						</div>
						
							
					</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset>
						
							<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Reefer Total
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="spcaReport.reeferT"
									name="reeferT" form-name = "spcaReportForm"
									validation="required" friendly-name="Reefer Total"
									value="{{spcaReport.reeferT}}">
							</div>
						</div>
						
							<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">TCP Speed
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="spcaReport.tcpSpeed"
									name="tcpSpeed" form-name = "spcaReportForm"
									validation="required" friendly-name="tcpSpeed"
									value="{{spcaReport.tcpSpeed}}">
							</div>
						</div>
						
							<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Act
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="spcaReport.act"
									name="act" form-name = "spcaReportForm"
									validation="required" friendly-name="Act"
									value="{{spcaReport.act}}">
							</div>
						</div>
					</fieldset>
					</div>
					
					
					<div class="col-sm-12">
					<fieldset>
						
							<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Cargo Weight On Board
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="spcaReport.CragoWeightONBoard"
									name="CragoWeightONBoard" form-name = "spcaReportForm"
									validation="required" friendly-name="Cargo Weight On Board"
									value="{{spcaReport.CragoWeightONBoard}}">
							</div>
						</div>
						
							<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Cargo Weight Loaded
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="spcaReport.cargoWeightL"
									name="cargoWeightL" form-name = "spcaReportForm"
									validation="required" friendly-name="Cargo Weight Loaded"
									value="{{spcaReport.cargoWeightL}}">
							</div>
						</div>
						
							<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Under Cargo On Board
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="spcaReport.undescCargo"
									name="undescCargo" form-name = "spcaReportForm"
									validation="required" friendly-name="Under Cargo On Board"
									value="{{spcaReport.undescCargo}}">
							</div>
						</div>
					</fieldset>
					</div>
					
					<div class="col-sm-12">
					<fieldset>
						
							<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Eosp Draft Fwd
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="spcaReport.eospDraftFwd"
									name="eospDraftFwd" form-name = "spcaReportForm"
									validation="required" friendly-name="Eosp Draft Fwd"
									value="{{spcaReport.eospDraftFwd}}">
							</div>
						</div>
						
							<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Eosp Draft Aft
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="spcaReport.eospDraftAft"
									name="eospDraftAft" form-name = "spcaReportForm"
									validation="required" friendly-name="Eosp Draft Aft"
									value="{{spcaReport.eospDraftAft}}">
							</div>
						</div>
						
							<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Dept Draft Fwd
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="spcaReport.deptDraftFwd"
									name="deptDraftFwd" form-name = "spcaReportForm"
									validation="required" friendly-name="Dept Draft Fwd"
									value="{{spcaReport.deptDraftFwd}}">
							</div>
						</div>
					</fieldset>
					</div>
					
						<div class="col-sm-12">
					<fieldset>
						
							<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Dept Draft Aft
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="spcaReport.deptDraftAft"
									name="deptDraftAft" form-name = "spcaReportForm"
									validation="required" friendly-name="Dept Draft Aft"
									value="{{spcaReport.deptDraftAft}}">
							</div>
						</div>
							<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">TCP
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="spcaReport.tcp"
									name="tcp" form-name = "spcaReportForm"
									validation="required" friendly-name="Tcp"
									value="{{spcaReport.tcp}}">
							</div>
						</div>
							<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Act Days
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="spcaReport.timeACTDays"
									name="timeACTDays" form-name = "spcaReportForm"
									validation="required" friendly-name="timeACTDays"
									value="{{spcaReport.timeACTDays}}">
							</div>
						</div>
						
							 
					</fieldset>
					</div>
					
						<div class="col-sm-12">
					<fieldset>
						
							<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Act hrs
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="spcaReport.timeACTHrs"
									name="timeACTHrs" form-name = "spcaReportForm"
									validation="required" friendly-name="timeACTHrs"
									value="{{spcaReport.timeACTHrs}}">
							</div>
						</div>
							<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">FO Act
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="spcaReport.fuelOilACT"
									name="tcp" form-name = "spcaReportForm"
									validation="required" friendly-name="fuelOilACT"
									value="{{spcaReport.fuelOilACT}}">
							</div>
						</div>
							<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Fo Tcp
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="spcaReport.fuelOilTCP"
									name="fuelOilTCP" form-name = "spcaReportForm"
									validation="required" friendly-name="fuelOilTCP"
									value="{{spcaReport.fuelOilTCP}}">
							</div>
						</div>
						
							 
					</fieldset>
					</div>
					
						<div class="col-sm-12">
					<fieldset>
						
							<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">GO Act
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="spcaReport.gasOilACT"
									name="gasOilACT" form-name = "spcaReportForm"
									validation="required" friendly-name="gasOilACT"
									value="{{spcaReport.gasOilACT}}">
							</div>
						</div>
							<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Go Tcp
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="spcaReport.gasOilTCP"
									name="gasOilTCP" form-name = "spcaReportForm"
									validation="required" friendly-name="gasOilTCP"
									value="{{spcaReport.gasOilTCP}}">
							</div>
						</div>
							<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Per Day Fo
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="spcaReport.perDayFO"
									name="perDayFO" form-name = "spcaReportForm"
									validation="required" friendly-name="perDayFO"
									value="{{spcaReport.perDayFO}}">
							</div>
						</div>
						
							 
					</fieldset>
					</div>
			</div>
			<div class="row form-actions">
				<div class="col-md-12 text-center">
					<button ng-model="add" class="btn btn-success" ng-if="!isEdit"
						class="btn btn-success" ng-click="onSubmit(spcaReport);">
						<i class="fa fa-plus"></i> Save
					</button>
					<button class="btn btn-success" ng-if="isEdit" type="button"
						ng-click="onSubmit(spcaReport)">
						<i class="fa fa-save"></i> Update
					</button>
					<button class="btn btn-danger" type="reset" class="btn btn-success"
						ng-click="cancel()">
						<i class="fa fa-close"></i> Cancel
					</button>
				</div>
			</div>
			</form>
		</div>
	</div>
</div>
