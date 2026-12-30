<style type="text/css">
.selectivity-placeholder {
	padding-left: 20px;
}

.selectivity-single-select-input {
	background: none !important;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body form-horizontal">
		<form name="spcaReportForm" method="post" class="form-horizontal"
				novalidate >
				<div class="row m-t-sm" >
					<input type="hidden" name="id" value="id">
<label class="col-md-7 control-label text-left"  ng-if="spcaReport.spcaError==true">Error Message
        </label>
					<div class="col-sm-12"  ng-if="spcaReport.spcaError==true">
					<div class="panel-body">
   <form class="form-horizontal">
    <div class="row book-widget-row" >
    <div class="col-sm-12 col-md-2 col-lg-2"></div>
    <div class="col-sm-12 col-md-5 col-lg-7">
      <fieldset>
       <div class="form-group" >
        
        <div class="col-md-9 inputGroupContainer">
             <label class="control-label text-left">{{spcaReport.errorMsg}}</label>
                </div>
       </div>
        
        
        </fieldset>
        </div>
        </div>
        </div>
        </div>
        </form>
        
        
		
		
		
			<form name="spcaReportForm" method="post" class="form-horizontal"
				novalidate>
				<div class="row m-t-sm">
					<input type="hidden" name="id" value="id">

					<div class="col-sm-12">
						<fieldset>
						<div class="form-group form-group-label-left col-md-5 col-lg-4">
						        <label class="col-md-5 control-label ">Vessel</label>
						        <div class="col-md-7">
						        <selectivity  list="vesselList" property="spcaReport.vessel" ng-model="spcaReport.vessel" id="vessel" name="vessel" object="vessel" form-name="spcaReportForm" validation="required"
										friendly-name="Vessel"></selectivity>
						        </div>
						       </div>
							

							<div class="form-group form-group-label-left col-md-5 col-lg-4">
						        <label class="col-md-5 control-label ">Voyage</label>
						        <div class="col-md-7">
						        <selectivity  list="voyageList" property="spcaReport.voyageNo" ng-model="spcaReport.voyageNo" 
						        id="voyageNo" name="voyageNo"  form-name="spcaReportForm" validation="required"
										friendly-name="Voyage"></selectivity>
						        </div>
						    </div>

						

							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label">Direction </label>
								<div class="col-md-7 control-label">

									<input type="text" class="form-control input-sm"
										ng-model="spcaReport.direction" name="direction"
										form-name="spcaReportForm" validation="required"
										friendly-name="direction" value="{{spcaReport.direction}}">
								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-12">
						<fieldset>
					<div class="form-group form-group-label-left col-md-5 col-lg-4">
						        <label class="col-md-5 control-label ">Port Arrived</label>
						        <div class="col-md-7">
						        <selectivity  list="portList" property="spcaReport.arrivalPort" ng-model="spcaReport.arrivalPort" id="arrivalPort" name="arrivalPort" object="arrivalPort" form-name="spcaReportForm" validation="required"
										friendly-name="Port Arrived"></selectivity>
						        </div>
						    </div>
						

							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label"> End of sea
									passage (EOSP) date and time </label>
								<div class="col-md-7 control-label">
								<bootstrapdatetimepicker  property="spcaReport.eosp" ng-model="spcaReport.eosp" id="eosp" name="eosp" form-name="spcaReportForm" validation="required"
										friendly-name="EOSP"></bootstrapdatetimepicker>
									<!-- <ng-bs3-datepicker data-ng-model="spcaReport.eosp"
										date-format="DD/MM/YYYY HH:mm" id="eosp"
										form-name="spcaReportForm" name="eosp" friendly-name="eosp"
										validation="required" /> -->
								</div>
							</div>
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label"> Distance covered
									pilot </label>
								<div class="col-md-7 control-label">
									<input type="text" class="form-control input-sm"
										ng-model="spcaReport.distanceCoveredPilot"
										name="distanceCoveredPilot" form-name="spcaReportForm"
										 validation="pattern=/^[0-9-]+(\.[0-9-]{1,5})?$/:alt=Distance Covered Pilot Should be 5 digit|required" friendly-name="Distance Covered Pilot"
										value="{{spcaReport.distanceCoveredPilot}}">
								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-12">
						<fieldset>
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label">Time taken
									Pilot-pilot </label>
								<div class="col-md-7 control-label">

									<input type="text" class="form-control input-sm"
										ng-model="spcaReport.timetakenPilot" name="timetakenPilot"
										form-name="spcaReportForm" validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=Time taken Pilot-pilot Should be 2 digit|required"
										friendly-name="Time taken Pilot"
										value="{{spcaReport.TimetakenPilot}}">

								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label">HFO ROB </label>
								<div class="col-md-7 control-label">
									<input type="text" class="form-control input-sm"
										ng-model="spcaReport.hfoRob" name="hfoRob"
										form-name="spcaReportForm" validation="pattern=/^[0-9-]+(\.[0-9-]{1,5})?$/:alt=HFO ROB Should be 5 digit|required"
										friendly-name="HFO ROB" value="{{spcaReport.hfoRob}}">
								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label">MGO ROB </label>
								<div class="col-md-7 control-label">
									<input type="text" class="form-control input-sm"
										ng-model="spcaReport.mgoRob" name="mgoRob"
										form-name="spcaReportForm" validation="pattern=/^[0-9-]+(\.[0-9-]{1,5})?$/:alt=MGO ROB Should be 5 digit|required"
										friendly-name="mgo Rob " value="{{spcaReport.mgoRob}}">
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12">
						<fieldset>

							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label">HFO Consumption </label>
								<div class="col-md-7 control-label">
									<input type="text" class="form-control input-sm"
										ng-model="spcaReport.hfoConsump" name="hfoConsump"
										form-name="spcaReportForm" validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=HFO Consumption Should be 2 digit|required"
										friendly-name="HFO Consumption"
										value="{{spcaReport.hfoConsump}}">
								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label">MGO Consumption </label>
								<div class="col-md-7 control-label">
									<input type="text" class="form-control input-sm"
										ng-model="spcaReport.mgoConsump" name="mgoConsump"
										form-name="spcaReportForm" validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=MGO Consumption Should be 2 digit|required"
										friendly-name="MGO Consumption"
										value="{{spcaReport.mgoConsump}}">
								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label">Pilot Boarding
									Date and time </label>
								<div class="col-md-7 control-label">
								<bootstrapdatetimepicker  property="spcaReport.pilotBoardDateTime" ng-model="spcaReport.pilotBoardDateTime" id="pilotBoardDateTime" name="pilotBoardDateTime" form-name="spcaReportForm" validation="required"
										friendly-name="Pilot Boarding Date and time"></bootstrapdatetimepicker>
									<!-- <ng-bs3-datepicker
										data-ng-model="spcaReport.pilotBoardDateTime"
										date-format="DD/MM/YYYY HH:mm" id="pilotBoardDateTime"
										form-name="spcaReportForm" name="pilotBoardDateTime"
										friendly-name="Pilot Boarding Date and time"
										validation="required" /> -->
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12">
						<fieldset>
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label">HFO ROB during
									pilot boarding </label>
								<div class="col-md-7 control-label">
									<input type="text" class="form-control input-sm"
										ng-model="spcaReport.hFoRobPilotBoard" name="hFoRobPilotBoard"
										form-name="spcaReportForm" validation="pattern=/^[0-9-]+(\.[0-9-]{1,5})?$/:alt=HFO ROB during pilot boarding Should be 5 digit|required"
										friendly-name="HFO  ROB during pilot boarding"
										value="{{spcaReport.hFoRobPilotBoard}}">
								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label"> MGO ROB during
									pilot boarding </label>
								<div class="col-md-7 control-label">
									<input type="text" class="form-control input-sm"
										ng-model="spcaReport.hGoRobPilotBoard" name="hGoRobPilotBoard"
										form-name="spcaReportForm" validation="pattern=/^[0-9-]+(\.[0-9-]{1,5})?$/:alt=MGO ROB during pilot boarding Should be 5 digit|required"
										friendly-name="  MGO ROB during pilot boarding"
										value="{{spcaReport.hGoRobPilotBoard}}">
								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label">Sea Condition </label>
								<div class="col-md-7 control-label">
									<input type="text" class="form-control input-sm"
										ng-model="spcaReport.seaCondition" name="seaCondition"
										form-name="spcaReportForm" validation="required"
										friendly-name="Sea Condition"
										value="{{spcaReport.seaCondition}}">
								</div>
							</div>
						</fieldset>
					</div>

					<div class="col-sm-12">
						<fieldset>
						<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label">Arrival berth </label>
								<div class="col-md-7 control-label">
								<bootstrapdatetimepicker  property="spcaReport.pilotArrivalBerth" ng-model="spcaReport.pilotArrivalBerth" id="pilotArrivalBerth" name="pilotArrivalBerth" form-name="spcaReportForm" validation="required"
										friendly-name="GMT"></bootstrapdatetimepicker> 
									
								</div>
							</div>
						
							

							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label">HFO ROB during
									arrival berth </label>
								<div class="col-md-7 control-label">
									<input type="text" class="form-control input-sm"
										ng-model="spcaReport.hfoRobArrivalBerth"
										name="hfoRobArrivalBerth" form-name="spcaReportForm"
										validation="pattern=/^[0-9-]+(\.[0-9-]{1,5})?$/:alt=HFO ROB during arrival berth Should be 5 digit|required"
										friendly-name=" HFO  ROB during arrival berth"
										value="{{spcaReport.hfoRobArrivalBerth}}">
								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label">MGO ROB during
									arrival berth </label>
								<div class="col-md-7 control-label">
									<input type="text" class="form-control input-sm"
										ng-model="spcaReport.hgoRobArrivalBerth"
										name="hgoRobArrivalBerth" form-name="spcaReportForm"
										validation="pattern=/^[0-9-]+(\.[0-9-]{1,5})?$/:alt=MGO ROB during arrival berth Should be 5 digit|required"
										friendly-name="MGO ROB during arrival berth"
										value="{{spcaReport.hgoRobArrivalBerth}}">
								</div>
							</div>


						</fieldset>
					</div>
					<div class="col-sm-12">
						<fieldset>

							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label">Draft Aft </label>
								<div class="col-md-7 control-label">
									<input type="text" class="form-control input-sm"
										ng-model="spcaReport.drafAft" name="drafAft"
										form-name="spcaReportForm" validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=Draft Aft Should be 2 digit|required"
										friendly-name="Draft Aft" value="{{spcaReport.drafAft}}">
								</div>
							</div>
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label">Draft Fwd </label>
								<div class="col-md-7 control-label">
									<input type="text" class="form-control input-sm"
										ng-model="spcaReport.draftFwd" name="draftFwd"
										form-name="spcaReportForm" validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=Draft Fwd Should be 2 digit|required"
										friendly-name="Draft Fwd" value="{{spcaReport.draftFwd}}">
								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label">Average Speed </label>
								<div class="col-md-7 control-label">
									<input type="text" class="form-control input-sm"
										ng-model="spcaReport.averageSpeed" name="averageSpeed"
										form-name="spcaReportForm" validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=Average Speed Should be 2 digit|required"
										friendly-name="Average Speed"
										value="{{spcaReport.averageSpeed}}">
								</div>
							</div>


						</fieldset>
					</div>

					<div class="col-sm-12">
						<fieldset>
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label">RPM </label>
								<div class="col-md-7 control-label">
									<input type="text" class="form-control input-sm"
										ng-model="spcaReport.rpm" name="rpm"
										form-name="spcaReportForm" validation="required"
										friendly-name="RPM" value="{{spcaReport.rpm}}">
								</div>
							</div>
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label">pitch </label>
								<div class="col-md-7 control-label">
									<input type="text" class="form-control input-sm"
										ng-model="spcaReport.pitch" name="pitch"
										form-name="spcaReportForm" validation="required"
										friendly-name="pitch " value="{{spcaReport.pitch}}">
								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label">Slip </label>
								<div class="col-md-7 control-label">
									<input type="text" class="form-control input-sm"
										ng-model="spcaReport.slip" name="slip"
										form-name="spcaReportForm" validation="required"
										friendly-name="Slip" value="{{spcaReport.slip}}">
								</div>
							</div>
						</fieldset>
					</div>

					<div class="col-sm-12">
						<fieldset>
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label">Wind direction </label>
								<div class="col-md-7 control-label">
									<input type="text" class="form-control input-sm"
										ng-model="spcaReport.windDirection" name="windDirection"
										form-name="spcaReportForm" validation="required"
										friendly-name="Wind direction"
										value="{{spcaReport.windDirection}}">
								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label">Wind force </label>
								<div class="col-md-7 control-label">
									<input type="text" class="form-control input-sm"
										ng-model="spcaReport.windForce" name="windForce"
										form-name="spcaReportForm" validation="required"
										friendly-name="Wind Force" value="{{spcaReport.windForce}}">
								</div>
							</div>
							<div class="form-group form-group-label-left col-md-5 col-lg-4">
						        <label class="col-md-5 control-label ">Country</label>
						        <div class="col-md-7">
						        <selectivity  list="countryList" property="spcaReport.country" ng-model="spcaReport.country" id="country" name="country" object="country" form-name="spcaReportForm" validation="required"
										friendly-name="Country"></selectivity>
						        </div>
						    </div>
							
	 	<!-- <div class="form-group col-md-5 col-lg-4">
									<label class="col-md-5 control-label">Country </label>
									<div class="col-md-7 control-label">
										<selectivity list="countryList" property="spcaReport.country"
										id="country" ng-model="spcaReport.country" name="country"
										form-name="spcaReportForm" validation="required"></selectivity>
									</div>
							</div> -->

						</fieldset>
					</div>
					<div class="col-sm-12">
						<fieldset>
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label">GMT </label>
								<div class="col-md-7 control-label">
								<bootstrapdatetimepicker  property="spcaReport.gmt" ng-model="spcaReport.gmt" id="gmt" name="gmt" form-name="spcaReportForm" validation="required"
										friendly-name="GMT"></bootstrapdatetimepicker> 
									
								</div>
							</div>
							</fieldset>
							</div>
				</div>
				<div class="row form-actions">
					<div class="col-md-12 text-center">
						<button ng-model="add" class="btn btn-success" type="button"
							ng-if="arrEdit!=true" class="btn btn-success" ng-click="submitArr(spcaReportForm);">
							<i class="fa fa-plus"></i> Save
						</button>
						<button ng-model="add" class="btn btn-success" type="button"
							ng-if="arrEdit==true" class="btn btn-success" ng-click="update(spcaReportForm);">
							<i class="fa fa-plus"></i> Update
						</button>
						<button class="btn btn-danger" type="reset"
							class="btn btn-success" ng-click="cancel()">
							<i class="fa fa-close"></i> Cancel
						</button>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
