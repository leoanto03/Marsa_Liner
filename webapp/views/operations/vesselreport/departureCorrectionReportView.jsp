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
		<form  name="departureReportForm" method="post" class="form-horizontal" novalidate>
			<div class="row m-t-sm">
				<div class="col-sm-12">
					<fieldset ng-disabled="viewDisable">
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Vessel </label> <label
								class="col-md-7 control-label text-left">{{departureReport.vesselName}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Voyage </label> <label
								class="col-md-7 control-label text-left">{{departureReport.voyageId}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Port </label> <label
								class="col-md-7 control-label text-left">{{departureReport.port}}</label>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset ng-disabled="viewDisable">
						<!-- <div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Tug Unberthing Time </label>
							<div class="col-md-6 control-label">
								<bootstraptimepicker  property="departureReport.tugUnBirthTime" id="tug_birthing_id"></bootstraptimepicker>
						</div>
						</div> -->
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Departure Date
								 </label>
								<div class="col-md-7 padding-top-10">
								{{departureReport.departureDate}}
							</div>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Commenced Loading
							</label>
							<div class="col-md-7 padding-top-10">
							{{departureReport.commencedLoading}}
							</div>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Completed Loading
							</label>
							<div class="col-md-7 padding-top-10">
							{{departureReport.completedLoading}}
							</div>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset ng-disabled="viewDisable">
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Commenced
								Discharge </label>
							<div class="col-md-7 padding-top-10">
							{{departureReport.commencedDischarge}}
							</div>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> P.O.B for Sailing
							</label>
							<div class="col-md-7 padding-top-10">
							{{departureReport.pobForSailing}}
							</div>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Vessel Ready for
								Sailing </label>
								<div class="col-md-7 padding-top-10">
							{{departureReport.vesselReadyForSail}}
							</div>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset ng-disabled="viewDisable">
					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Completed
								Discharge </label>
							<div class="col-md-7 padding-top-10">
							{{departureReport.completedDischarge}}
							</div>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Commencement of Sea
								Passage(COSP)</label>
							<div class="col-md-7 padding-top-10">
							{{departureReport.cosp}}
							</div>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Vessel Unberthed </label>
								<div class="col-md-7 padding-top-10">
							{{departureReport.vesselUnberthed}}
							</div>
						</div>
						
					</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset ng-disabled="viewDisable">
					<div class="form-group col-md-5 col-lg-4 padding-top-10">
							<label class="col-md-5 control-label"> Sailing Delay </label>
						<div class="col-md-3 padding-top-10">
									<!-- <select class="form-control input-sm" name="sailingDelayHrs" ng-model="departureReport.sailingDelayHrs"  ng-options="hrs as hrs for hrs in hourList">
										<option value="">--Select--</option>
									</select><span>&nbsp;&nbsp;Hour</span> -->
									{{departureReport.sailingDelay}}
							</div>
							<!-- <div class="col-md-3">
								<select class="form-control input-sm" name="sailingDelayMin" ng-model="departureReport.sailingDelayMin"  ng-options="min as min for min in minuteList">
								<option value="">--Select--</option>
								</select><span>&nbsp;&nbsp;Mins</span>
							</div> -->
							</div>
							
						<div class="form-group col-md-5 col-lg-4 padding-top-10">
							<label class="col-md-5 control-label"> Vessel Related Delay </label>
						<div class="col-md-3 padding-top-10">
						{{departureReport.vesselRelatedDelay}}
							</div>
							</div>
							
							<div class="form-group col-md-5 col-lg-4 padding-top-10">
							<label class="col-md-5 control-label"> Operational Delay </label>
							<div class="col-md-3 padding-top-10">
							{{departureReport.operationalDelay}}
							</div>
							</div>
						
					</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset ng-disabled="viewDisable">
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Next Port </label>

							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.nextport}}</div>
						</div>
					
					

				<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Draft Aft</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.dftAft}}</div>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Draft Fwd</label>
						<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.dftFwd}}</div>
						</div>
						</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset ng-disabled="viewDisable">

							<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> ETA Next Port </label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.etaNextPort}}</div>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Speed </label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.speed}}</div>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Miscellaneous Cost</label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.miscellaneousCost}}</div>
						</div>
						
					</fieldset>
				</div>

				<div class="col-sm-12">
					<fieldset ng-disabled="viewDisable">
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">No of Hatches</label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.hatchCoverMoves}}</div>
						</div>
							<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Total Hatch Cover Moves</label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.totalHatchCoverMoves}}</div>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
						<div class="control-label">
							<label class="col-md-5 control-label"> Gearbox </label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.gearBox}}</div>
							</div>
						</div>
					</fieldset>
				</div>
				
				<div class="col-sm-12">
					<fieldset ng-disabled="viewDisable">
						<div class="form-group col-md-5 col-lg-4">
							<div class="form-group">
								<label class="col-md-5 control-label">Port Stay	</label>
								<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.portStayDays}} Days {{departureReport.portStayHours}} Hours</div>
							</div>
						</div>
						
						<!-- <div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">No of Tugs for
								Sailing</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="departureReport.noOfTugsForSailing"
									value="{{departureReport.noOfTugsForSailing}}">
							<select class="form-control input-sm" ng-model="departureReport.noOfTugsForSailing">
          				   		<option ng-repeat="tugNo in  noOfTugsForSailingList" value="{{tugNo}}"> {{tugNo}}</option>
          				   </select> 
          				   
							</div>
						</div> -->
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">No. Of Auxillaries</label>
							
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.ancillaries}}</div>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Slot Loss</label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.slotLoss}}</div>
						</div>
						
					</fieldset>
				</div>
				
				<div class="col-sm-12">
					<fieldset ng-disabled="viewDisable">
						<div class="form-group col-md-5 col-lg-4">
							<div class="form-group">
								<label class="col-md-5 control-label">Fo Consumption Qty</label>
								<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.foConsumpionQty}} </div>
							</div>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Go Consumption Qty</label>
							
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.goConsumptionQty}}</div>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Fuel Supplied Date</label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.fuelSuppliedDate}}</div>
						</div>
						
					</fieldset>
				</div>	
				<div class="col-sm-12">
					<fieldset ng-disabled="viewDisable">
						<div class="form-group col-md-5 col-lg-4">
							<div class="form-group">
								<label class="col-md-5 control-label">Fo Supply Qty</label>
								<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.foSuppliedQty}} </div>
							</div>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Fo Supplied Rate</label>
							
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.foSuppliedRate}}</div>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Go Supplied Qty</label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.goSuppliedQty}}</div>
						</div>
						
					</fieldset>
				</div>			
				
				<div class="col-sm-12">
					<fieldset ng-disabled="viewDisable">
					
					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Go Supplied Rate</label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.goSuppliedRate}}</div>
						</div>
					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> No.of Tugs </label>
							<label
								class="col-md-7 control-label text-left">{{departureReport.noOfTugsForSailing}}</label>
						</div>
					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Tug-1 </label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.tug1}}</div>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Tug-2 </label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.tug2}}</div>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Tug-3 </label>
						<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.tug3}}</div>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Tug-4 </label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.tug4}}</div>
						</div>
						
						<div class="form-group col-md-5 col-lg-4 padding-top-10">
							<label class="col-md-5 control-label"> Total Tug-UnBerthing Time </label>
							<label
								class="col-md-7 control-label text-left">{{departureReport.totalUnBerthingTime}}</label>
						</div>
						
						<div class="form-group col-md-5 col-lg-4 padding-top-10" ng-if="departureReport.port.indexOf('KWSWK') > -1  || departureReport.port.indexOf('KWKWI') > -1 || departureReport.port.indexOf('KWSAA') > -1  ">
							<label class="col-md-5 control-label"> Number Of Berth </label>
							<label
								class="col-md-7 control-label text-left">{{departureReport.numOfBerth}}</label>
						</div>
						
						
						<div class="col-sm-12 control-label">
 		Note: To Calculate Total Tug-UnBerthing Time, Each Tug mins is rounded-off to 15 mins
		</div>
					</fieldset>
				</div>		
				<div class="col-sm-12">
					<div class="panel-body ">
						<div class="widget-body no-padding ">
							<div class="table-responsive ">
								<table
									class="table b-t b-light dataTable no-footer">
									<thead>
									<tr>
										<th class="width_30 text-center">Bunker
										</th>
										<th class="text-center"
											ng-repeat="bunkerType in departureReport.bunkerTypeList track by $index">{{bunkerType.bunkerDescription}}</th>
									</tr>
									</thead>
									<!-- <tbody> -->
									<tr ng-if="departureReport.bunkerTypeList.length > 0 && departureReport.bunkerTypeList[0].robStatus == 'Y'">
										<td class="width_30 text-center">ROB Arrival
										</td>
										<td class="text-center"
											ng-repeat="bunkerType in departureReport.bunkerTypeList track by $index">
											{{bunkerType.robArrival}}
										</td>
									</tr>
									<tr>
										<td class="width_30 text-center">Received
										</td>
										<td class="text-center"
											ng-repeat="bunkerType in departureReport.bunkerTypeList track by $index">
											{{bunkerType.bunkerReceived}}
										</td>
									</tr>
									<tr>
										<td class="width_30 text-center">Departure
										</td>
										<td class="text-center"
											ng-repeat="bunkerType in departureReport.bunkerTypeList track by $index">
											{{bunkerType.bunkerDeparture}}
										</td>
									</tr>
									<!-- </tbody> -->
								</table>
							</div>
						</div>
					</div>
				</div>
				<div class="col-sm-12">
					<div class="panel-body ">
						<div class="widget-body no-padding ">
							<div class="table-responsive ">
								<table
									class="table b-t b-light dataTable no-footer">
									<thead>
									<tr>
										<th class="width_30 text-center">Containers
										</th>
										<th class="width_30 text-center">Total20</th>
										<th class="width_30 text-center">Total40</th>
									</tr>
									</thead>
									<tbody>
									<tr ng-if="departureReport.countStatus > 0">
										<td class="width_30 text-center">
											Discharged
										</td>
										<td class="width_30 text-center"
											ng-repeat="container in departureReport.containerDischargeList track by $index">
											{{container}}</td>
									</tr>
									<tr ng-if="departureReport.countStatus > 0">
										<td class="width_30 text-center">
											Loaded
										</td>
										<td class="width_30 text-center"
											ng-repeat="container in departureReport.containerLoadList track by $index">
											{{container}}</td>
									</tr>
									<tr ng-if="departureReport.countStatus > 0">
										<td class="width_30 text-center">
											Total On Board
										</td>
										<td class="width_30 text-center"
											ng-repeat="container in departureReport.containerBoardList track by $index">
											{{container}}</td>
									</tr>
									<tr ng-if="departureReport.countStatus == 0">
										<td class="width_30 text-center" colspan="3"><span class="bold">No
													Details Found in Bunker(s) and Container(s) Table</span></td>
									</tr>
									</tbody>
								</table>
							</div>
						</div>
					</div>
				</div>
				<div class="col-sm-12">
					<fieldset ng-disabled="viewDisable">
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">No.of Cranes Used</label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.usedCranes}}</div>
						</div>
						<div class="form-group col-md-5 col-lg-8">
							<label class="col-md-2 control-label" style="width: 20%">Remarks</label>
							<div class="col-md-9 control-label" style="width: 76%;resize: vertical;">
									{{departureReport.remarks}}
							</div>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset ng-disabled="viewDisable">
						<div class="form-group col-md-5 col-lg-4" ng-repeat="crane in departureReport.craneList">
						<!-- <div>
							<label class="col-md-5 control-label">Crane - {{$index+1}}</label>
							<div class="col-md-7 control-label">
								<bootstraptimepicker  property="crane.craneHours"></bootstraptimepicker>
							</div>
							</div>
						</div> -->
						<div>
							<label class="col-md-5 control-label"> Crane - {{$index+1}}</label>
							
							<div class="col-md-5 control-label" style="text-align: left;">{{crane.craneHours}}:{{crane.craneMins}}</div>
						</div>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset ng-disabled="viewDisable">
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Total Crane Working Hours </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.totalCraneWrkHrs}}</div>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Total Moves</label>
								<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.totalMoves}}</div>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Net Productivity</label>
								<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.netProductvity}}</div>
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
			</form>
		</div>
		
	</div>
</div>
