<style>
 table.dataTable thead .sorting:after { 
   content: ""; 
 } 
 select{ 
 -webkit-appearance: none; 
   padding: 0; 
  text-indent: 8px; 
   padding : 0 !important; 
 } 
 .input-group-addon{ 
 display:none !important; 
 }
 .form-control[disabled], .form-control[readonly], fieldset[disabled] .form-control 


 { 
  background-color:white !important; 
  border:0px !important; 
 } 
 .b-grey{ 
 border:0px !important;
}
</style>

<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
	<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body form-horizontal">
			<div class="row m-t-sm">
				<div class="col-sm-12">
					<fieldset>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Voyage </label> <label
								class="col-md-7 control-label text-left">{{arrivalReport.voyageId}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Mail Subject</label> <label
								class="col-md-7 control-label text-left" style="overflow-wrap: break-word;">{{arrivalReport.mailSubject}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Mail Date</label> <label
								class="col-md-7 control-label text-left">{{arrivalReport.mailDate}}</label>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Report Date</label> <label
								class="col-md-7 control-label text-left">{{arrivalReport.reportDate}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">From Mail ID</label> <label
								class="col-md-7 control-label text-left" style="overflow-wrap: break-word;">{{arrivalReport.fromMailID}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">To Mail ID</label> <label
								class="col-md-7 control-label text-left" style="overflow-wrap: break-word;">{{arrivalReport.toMailID}}</label>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Latitude</label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport.latitude}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Longitude</label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport.longitude}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">HRs Sea Pass Last Noon</label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport.hrsSeaPassLastNoon}}</label>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset>
					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label padding-top-10">Average Speed</label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport.averageSpeed}}</label>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label padding-top-10">Distance Covered</label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport.distanceCovered}}</label>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label padding-top-10">Distance Remaining</label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport.distanceRemaining}}</label>
						</div>

					</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">FO Consumption in MT</label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport.foConsumptioninMT}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">FO ROB in MT</label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport.foROBinMT}}</label>
						</div>						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Wind Direction</label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport.windDirection}}</label>
						</div>
						
					</fieldset>
				</div>
					<div class="col-sm-12">
					<fieldset>
						<div class="form-group col-md-5 col-lg-4 padding-top-10">
							<label class="col-md-5 control-label">FW Consumption in MT</label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport.fwConsumptioninMT}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4 padding-top-10">
							<label class="col-md-5 control-label">FW ROB in MT</label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport.fwROBinMT}}</label>
						</div>
						
						<div class="form-group col-md-5 col-lg-4 padding-top-10">
							<label class="col-md-5 control-label">Scavenge Press Temp</label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport.scavengePressTemp}}</label>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset>
					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Sea Condition</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.seaCondtion}}</label>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">ETA Next Port</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.etaNextPort}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">ETA Date Time</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.etaDateTime}}</label>
						</div>
						</fieldset>
						</div>
					<div class="col-sm-12">
					<fieldset>
					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">DO Consumption in MT</label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport.doConsumptioninMT}}</label>
						</div>
						
					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">DO ROB in MT</label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport.doROBinMT}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Fuel Index ECR</label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport.fuelIndexECR}}</label>
						</div>
					</fieldset>
					</div>
				<div class="col-sm-12">
					<fieldset>
					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Power ECR</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.powerECR}}</label>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">CCP Pitch</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.ccpPitch}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Slip</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.slip}}</label>
						</div>
						</fieldset>
						</div>
				<div class="col-sm-12">
					<fieldset>
					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">No of AUX engine First</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.noOfAUXengineFirst}}</label>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">No of AUX engine HRs First</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.noOfAUXengineHRSFirst}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">No of AUX engine Second</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.noOfAUXengineSecond}}</label>
						</div>
						</fieldset>
						</div>
				<div class="col-sm-12">
					<fieldset>
					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">RPM</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.rpm}}</label>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Owner ID</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.ownerID}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Company Code</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.companyCode}}</label>
						</div>
						</fieldset>
						</div>
						<div class="col-sm-12">
					<fieldset>
					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">No of AUX engine Third</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.noOfAUXengineThird}}</label>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">No of AUX engine Hrs Third</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.noOfAUXengineHRSThird}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">No of AUX engine Hrs Fourth</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.noOfAUXengineHRSFourth}}</label>
						</div>
						</fieldset>
						</div>
						<div class="col-sm-12">
					<fieldset>
					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Voyage Trim</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.voyagetrim}}</label>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Sea Condition</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.seaCondition}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Present Speed</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.presentSpeed}}</label>
						</div>
						</fieldset>
						</div>
						<div class="col-sm-12">
					<fieldset>
					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">No of AUX engine Cons Fourth</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.noOfAUXengineConsFourth}}</label>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">No of AUX engine Load Fourth</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.noOfAUXengineLoadFourth}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Current Direction</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.currentDirection}}</label>
						</div>
						</fieldset>
						</div>
						<div class="col-sm-12">
					<fieldset>
					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">MGO Consumption in MT</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.mgoConsumptioninMT}}</label>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">MGO ROB in MT</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.mgoROBinMT}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Current Speed</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.currentSpeed}}</label>
						</div>
						</fieldset>
						</div>
						<div class="col-sm-12">
					<fieldset>
					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">LSMGO Consumption in MT</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.lsmgoConsumptioninMT}}</label>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">LSMGO ROB in MT</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.lsmgoROBinMT}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Scavenge Temp</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.scavengeTemp}}</label>
						</div>
						</fieldset>
						</div>
						<div class="col-sm-12">
					<fieldset>
					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">FW Production</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.fwProduction}}</label>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">No of AUX engine Cons First</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.noOfAUXengineConsFirst}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">No of AUX engine Load First</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.noOfAUXengineLoadFirst}}</label>
						</div>
						</fieldset>
						</div>
						<div class="col-sm-12">
					<fieldset>
					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">No of AUX engine Cons Second</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.noOfAUXengineConsSecond}}</label>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">No of AUX engine Load Second</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.noOfAUXengineLoadSecond}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">No of AUX engine Cons Third</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.noOfAUXengineConsThird}}</label>
						</div>
						</fieldset>
						</div>
						<div class="col-sm-12">
					<fieldset>
					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">No of AUX engine Load Third</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.noOfAUXengineLoadThird}}</label>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Live Reefer</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.liveReefer}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Ballast MT</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.ballastMT}}</label>
						</div>
						</fieldset>
						</div>
						<div class="col-sm-12">
					<fieldset>
					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Cargo MT</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.cargoMT}}</label>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Displacement</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.displacement}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Draft FWD</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.draftFWD}}</label>
						</div>
						</fieldset>
						</div>
						<div class="col-sm-12">
					<fieldset>
					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Draft Aft</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.draftAft}}</label>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Running AE</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.runningAE}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Direction</label>
							<label class="col-md-7 control-label text-left">{{arrivalReport.direction}}</label>
						</div>
						</fieldset>
						</div>
			</div>
			<div class="row form-actions">
				<div class="col-md-12 text-center">
					<button class="btn btn-danger" type="reset" class="btn btn-success"
						ng-click="cancel()">
						<i class="fa fa-arrow-left"></i> Back
					</button>
				</div>
			</div>
		</div>
	</div>
</div>
