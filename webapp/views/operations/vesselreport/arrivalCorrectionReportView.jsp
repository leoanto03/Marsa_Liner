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
					

	<label class="col-md-6 control-label"> Vessel Arrival Correction ID </label> <label
								class="col-md-6 control-label text-left">{{arrivalReport.correctionId}}</label>
					
		</div>
			<div class="row m-t-sm">
				<div class="col-sm-12">
					<fieldset>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Vessel </label> <label
								class="col-md-7 control-label text-left">{{arrivalReport.vesselName}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Voyage </label> <label
								class="col-md-7 control-label text-left">{{arrivalReport.voyageId}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Port </label> <label
								class="col-md-7 control-label text-left">{{arrivalReport.port}}</label>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Call Sign </label> <label
								class="col-md-7 control-label text-left">{{arrivalReport.callSign}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Vessel Flag </label> <label
								class="col-md-7 control-label text-left">{{arrivalReport.vesselFlag}}</label>
						</div>
						<!-- <div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> TUG BERTHING HRS </label>
							<div class="col-md-7">
         <timepicker ng-model="mytime" show-meridian='showMeridian'/></div>
							<div class="col-md-5 control-label">
								<div class='input-group date timepick'>
									<input type='text' class="form-control" placeholder="hh:mm"
										id="tug_birthing_id" ng-model="arrivalReport.tugBirthTime"
										value="{{arrivalReport.tugBirthTime}}" /> <span
										class="input-group-addon"> <span
										class="glyphicon glyphicon-calendar"></span>
									</span>
								</div>
							</div>
						</div> -->
					</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset ng-disabled="viewDisable">
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Vessel Arrived
								Outer Harbour(EOSP) ON </label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport.harbourDate}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Vessel Arrived
								Pilot Station ON </label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport.pilotStationDate}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Anchored ON </label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport.anchoredDate}}</label>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset ng-disabled="viewDisable">
					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label padding-top-10"> Anchor Aweigh
							</label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport.anchoredAwayDate}}</label>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label padding-top-10"> Pilot On Board ON
							</label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport.pilotOnBoardDate}}</label>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label padding-top-10"> Pilot Away/FWE
							</label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport.pilotAway}}</label>
						</div>

					</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset ng-disabled="viewDisable">
					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Berthed ON </label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport.birthedOnDate}}</label>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Berth Number</label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport.birthNo}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Arrival Draft FWD</label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport.forward}}</label>
						</div>
						
					</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset ng-disabled="viewDisable">
					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Arrival Draft AFT</label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport.after}}</label>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Expected Time of
								Departure </label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport.expectDepartDate}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Berthing Delay </label>

								<label
								class="col-md-7 control-label text-left">{{arrivalReport.berthingDelay}}</label>
						</div>
						
						</fieldset>
						</div>
					<div class="col-sm-12">
					<fieldset ng-disabled="viewDisable">
					<div class="form-group col-md-5 col-lg-4 padding-top-10">
							<label class="col-md-5 control-label"> No.of Tugs </label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport.noOfTugs}}</label>
						</div>
						
						<div class="form-group col-md-5 col-lg-4 padding-top-10">
							<label class="col-md-5 control-label"> Tug-1 </label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport.tug1}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4 padding-top-10">
							<label class="col-md-5 control-label"> Tug-2 </label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport.tug2}}</label>
						</div>
						
					</fieldset>
				</div>
<div class="col-sm-12">
					<fieldset ng-disabled="viewDisable">
					<div class="form-group col-md-5 col-lg-4 padding-top-10">
							<label class="col-md-5 control-label"> Tug-3 </label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport.tug3}}</label>
						</div>
						
					<div class="form-group col-md-5 col-lg-4 padding-top-10">
							<label class="col-md-5 control-label"> Tug-4 </label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport.tug4}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4 padding-top-10">
							<label class="col-md-5 control-label"> Total Tug-Berthing Time </label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport.tugBirthTime}}</label>
						</div>
					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Comments </label>

							<label
								class="col-md-7 control-label text-left">{{arrivalReport.comments}}</label>
						</div>
					</fieldset>
					</div>

<div class="col-sm-12 control-label">
 Note: To Calculate Total Tug-Berthing Time, Each Tug mins is rounded-off to 15 mins.
</div>

				<div class="col-sm-12">
					<div class="panel-body">
  					 <div class="widget-body no-padding ">
    					<div class="table-responsive ">
								<table
									class="table b-t b-light dataTable no-footer">
									 <thead class="dataTables-Main-Head">
									<tr>
										<th class="width_30 text-center">Bunker
										</th>
										<th class="text-center"
											ng-repeat="bunkerType in bunkerTypeList track by $index">{{bunkerType.bunkerDescription}}</th>
									</tr>
									</thead>
									<tbody>
									<tr>
										<td class="width_30 text-center">ROB
										</td>
										<td class="text-center"
											ng-repeat="bunkerType in bunkerTypeList track by $index">
											<input type="text" class="form-control input-sm"
											ng-model="bunkerType.quantityRate"
											value="{{bunkerType.quantityRate}}" ng-disabled="viewDisable">
										</td>
									</tr>
									</tbody>
								</table>
							</div>
						</div>
					</div>
				</div>
				<div class="col-sm-12">
				<div class="panel-body">
  					 <div class="widget-body no-padding ">
    					<div class="table-responsive ">
								<table
									class="table b-t b-light dataTable no-footer">
									<thead class="dataTables-Main-Head">
									<tr>
										<th class="width_30 text-center">Containers
										</th>
										<th class="width_30 text-center">Total20</td>
										<th class="width_30 text-center">Total40</td>
									</tr>
									</thead>
									<tbody>
									<tr>
										<td class="width_30 text-center">Containers To Be
											Discharged
										</td>
										<td class="width_30 text-center"
											ng-repeat="container in containerList track by $index">
											{{container}}</td>
									</tr>
									</tbody>
								</table>
							</div>
						</div>
					</div>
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




<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
	<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body form-horizontal">
		
					<div class="row m-t-sm">
					

	<label class="col-md-6 control-label"> Vessel Arrival ID </label> <label
								class="col-md-6 control-label text-left">{{arrivalReport1.arrivalId}}</label>
					
		</div>
			<div class="row m-t-sm">
				<div class="col-sm-12">
					<fieldset>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Vessel </label> <label
								class="col-md-7 control-label text-left">{{arrivalReport1.vesselNameCR}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Voyage </label> <label
								class="col-md-7 control-label text-left">{{arrivalReport1.voyageIdCR}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Port </label> <label
								class="col-md-7 control-label text-left">{{arrivalReport1.portCR}}</label>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Call Sign </label> <label
								class="col-md-7 control-label text-left">{{arrivalReport1.callSignCR}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Vessel Flag </label> <label
								class="col-md-7 control-label text-left">{{arrivalReport1.vesselFlagCR}}</label>
						</div>
						<!-- <div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> TUG BERTHING HRS </label>
							<div class="col-md-7">
         <timepicker ng-model="mytime" show-meridian='showMeridian'/></div>
							<div class="col-md-5 control-label">
								<div class='input-group date timepick'>
									<input type='text' class="form-control" placeholder="hh:mm"
										id="tug_birthing_id" ng-model="arrivalReport.tugBirthTime"
										value="{{arrivalReport.tugBirthTime}}" /> <span
										class="input-group-addon"> <span
										class="glyphicon glyphicon-calendar"></span>
									</span>
								</div>
							</div>
						</div> -->
					</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset ng-disabled="viewDisable">
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Vessel Arrived
								Outer Harbour(EOSP) ON </label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport1.harbourDateCR}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Vessel Arrived
								Pilot Station ON </label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport1.pilotStationDateCR}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Anchored ON </label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport1.anchoredDateCR}}</label>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset ng-disabled="viewDisable">
					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label padding-top-10"> Anchor Aweigh
							</label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport1.anchoredAwayDateCR}}</label>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label padding-top-10"> Pilot On Board ON
							</label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport1.pilotOnBoardDateCR}}</label>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label padding-top-10"> Pilot Away/FWE
							</label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport1.pilotAwayCR}}</label>
						</div>

					</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset ng-disabled="viewDisable">
					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Berthed ON </label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport1.birthedOnDateCR}}</label>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Berth Number</label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport1.birthNoCR}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Arrival Draft FWD</label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport1.forwardCR}}</label>
						</div>
						
					</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset ng-disabled="viewDisable">
					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Arrival Draft AFT</label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport1.afterCR}}</label>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Expected Time of
								Departure </label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport1.expectDepartDateCR}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Berthing Delay </label>

								<label
								class="col-md-7 control-label text-left">{{arrivalReport1.berthingDelayCR}}</label>
						</div>
						
						</fieldset>
						</div>
					<div class="col-sm-12">
					<fieldset ng-disabled="viewDisable">
					<div class="form-group col-md-5 col-lg-4 padding-top-10">
							<label class="col-md-5 control-label"> No.of Tugs </label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport1.noOfTugsCR}}</label>
						</div>
						
						<div class="form-group col-md-5 col-lg-4 padding-top-10">
							<label class="col-md-5 control-label"> Tug-1 </label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport1.tug1CR}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4 padding-top-10">
							<label class="col-md-5 control-label"> Tug-2 </label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport1.tug2CR}}</label>
						</div>
						
					</fieldset>
				</div>
<div class="col-sm-12">
					<fieldset ng-disabled="viewDisable">
					<div class="form-group col-md-5 col-lg-4 padding-top-10">
							<label class="col-md-5 control-label"> Tug-3 </label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport1.tug3CR}}</label>
						</div>
						
					<div class="form-group col-md-5 col-lg-4 padding-top-10">
							<label class="col-md-5 control-label"> Tug-4 </label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport1.tug4CR}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4 padding-top-10">
							<label class="col-md-5 control-label"> Total Tug-Berthing Time </label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport1.tugBirthTimeCR}}</label>
						</div>
					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Comments </label>

							<label
								class="col-md-7 control-label text-left">{{arrivalReport1.commentsCR}}</label>
						</div>
					</fieldset>
					</div>

<div class="col-sm-12 control-label">
 Note: To Calculate Total Tug-Berthing Time, Each Tug mins is rounded-off to 15 mins.
</div>

				<div class="col-sm-12">
					<div class="panel-body">
  					 <div class="widget-body no-padding ">
    					<div class="table-responsive ">
								<table
									class="table b-t b-light dataTable no-footer">
									 <thead class="dataTables-Main-Head">
									<tr>
										<th class="width_30 text-center">Bunker
										</th>
										<th class="text-center"
											ng-repeat="bunkerType in bunkerTypeList track by $index">{{bunkerType.bunkerDescription}}</th>
									</tr>
									</thead>
									<tbody>
									<tr>
										<td class="width_30 text-center">ROB
										</td>
										<td class="text-center"
											ng-repeat="bunkerType in bunkerTypeList track by $index">
											<input type="text" class="form-control input-sm"
											ng-model="bunkerType.quantityRate"
											value="{{bunkerType.quantityRate}}" ng-disabled="viewDisable">
										</td>
									</tr>
									</tbody>
								</table>
							</div>
						</div>
					</div>
				</div>
				<div class="col-sm-12">
				<div class="panel-body">
  					 <div class="widget-body no-padding ">
    					<div class="table-responsive ">
								<table
									class="table b-t b-light dataTable no-footer">
									<thead class="dataTables-Main-Head">
									<tr>
										<th class="width_30 text-center">Containers
										</th>
										<th class="width_30 text-center">Total20</td>
										<th class="width_30 text-center">Total40</td>
									</tr>
									</thead>
									<tbody>
									<tr>
										<td class="width_30 text-center">Containers To Be
											Discharged
										</td>
										<td class="width_30 text-center"
											ng-repeat="container in containerList track by $index">
											{{container}}</td>
									</tr>
									</tbody>
								</table>
							</div>
						</div>
					</div>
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






