<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
	<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body form-horizontal">
		<form  name="departureReportForm" method="post" class="form-horizontal" novalidate>
			<div class="row m-t-sm">
				<div class="col-sm-12">
					<fieldset>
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
					<fieldset>
						<!-- <div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Tug Unberthing Time </label>
							<div class="col-md-6 control-label">
								<bootstraptimepicker  property="departureReport.tugUnBirthTime" id="tug_birthing_id"></bootstraptimepicker>
						</div>
						</div> -->
						
						<!-- <div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Departure Date
							 <span style="color: red;">*</span>
								 </label>
								<div class="col-md-7 control-label">
									<bootstrapdatetimepicker  property="departureReport.departureDate" id="departureDate_id" ng-model="departureReport.departureDate" 
									name = "departureDate" validation="required" friendly-name=" Departure Date" ></bootstrapdatetimepicker>
									<ng-bs3-datepicker data-ng-model="departureReport.departureDate" date-format="DD/MM/YYYY HH:mm" form-name="departureReportForm" 
         name="departureDate" tabindex="9" id="depart_date"/>
							</div>
						</div> -->
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Commenced Discharge
							  <span style="color: red;">*</span>
							  </label>
								<div class="col-md-7 control-label">
									<!-- <bootstrapdatetimepicker  property="departureReport.commencedDischarge" id="commenced_discharged_id"></bootstrapdatetimepicker> -->
									<ng-bs3-datepicker data-ng-model="departureReport.commencedDischarge" date-format="DD/MM/YYYY HH:mm" form-name="departureReportForm"
         name="commencedDischarge"  tabindex="1" autofocus id="comm_disc" />
							</div>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Completed
								Discharge 
								 <span style="color: red;">*</span>
								</label>
								<div class="col-md-7 control-label">
									<!-- <bootstrapdatetimepicker  property="departureReport.completedDischarge" id="completed_discharge_id"></bootstrapdatetimepicker> -->
									<ng-bs3-datepicker data-ng-model="departureReport.completedDischarge" date-format="DD/MM/YYYY HH:mm" form-name="departureReportForm"
         name="completedDischarge"  tabindex="2" id="comp_disc"/>
							</div>
						</div>
						

					</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Commenced Loading
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<!-- <bootstrapdatetimepicker  property="departureReport.commencedLoading" id="commenced_loading_id"></bootstrapdatetimepicker> -->
								<ng-bs3-datepicker data-ng-model="departureReport.commencedLoading" date-format="DD/MM/YYYY HH:mm" form-name="departureReportForm"
         name="commencedLoading"  tabindex="3" id="comm_loading"/>
							</div>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Completed Loading
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<!-- <bootstrapdatetimepicker  property="departureReport.completedLoading" id="completed_Loading_id"></bootstrapdatetimepicker> -->
								<ng-bs3-datepicker data-ng-model="departureReport.completedLoading" date-format="DD/MM/YYYY HH:mm" form-name="departureReportForm"
         name="completedLoading"  tabindex="4" id="comp_loading"/>
							</div>
						</div>
						

						
						<!-- <div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Vessel Ready For
								Sailing 
								 <span style="color: red;">*</span>
								</label>
								<div class="col-md-7 control-label">
									<bootstrapdatetimepicker  property="departureReport.vesselReadyForSail" id="vessel_ready_for_sail_id"></bootstrapdatetimepicker>
									<ng-bs3-datepicker data-ng-model="departureReport.vesselReadyForSail" date-format="DD/MM/YYYY HH:mm" form-name="departureReportForm"
         name="vesselReadyForSail"  tabindex="5" id = "ready_sail"/>
								</div>
						</div> -->
						
							<!-- <div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Commencement of Sea
								Passage(COSP) 
								 <span style="color: red;">*</span>
								</label>
							<div class="col-md-7 control-label">
								<bootstrapdatetimepicker  property="departureReport.cosp" id="cosp_id"></bootstrapdatetimepicker>
								<ng-bs3-datepicker data-ng-model="departureReport.cosp" date-format="DD/MM/YYYY HH:mm" form-name="departureReportForm"
         name="cosp" tabindex="8" id="cosp"/>
							</div>
						</div> -->
						
					</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset>
					
						<!-- 					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> P.O.B for Sailing
							 <span style="color: red;">*</span>
							</label>
								<div class="col-md-7 control-label">
									<bootstrapdatetimepicker  property="departureReport.pobForSailing" id="pob_sailing_id"></bootstrapdatetimepicker>
								<ng-bs3-datepicker data-ng-model="departureReport.pobForSailing" date-format="DD/MM/YYYY HH:mm" form-name="departureReportForm"
         name="pobForSailing"  tabindex="6" id="pob_sail"/>
         
							</div>
						</div> -->
						
					<!-- 		<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Vessel Unberthed 
							 <span style="color: red;">*</span>
							</label>
								<div class="col-md-7 control-label">
									<bootstrapdatetimepicker  property="departureReport.vesselUnberthed" id="vessel_unberthed_id"></bootstrapdatetimepicker>
									<ng-bs3-datepicker data-ng-model="departureReport.vesselUnberthed" date-format="DD/MM/YYYY HH:mm" form-name="departureReportForm"
         name="vesselUnberthed"  tabindex="7" id="vsl_unberthed"/>
								</div>
						</div> -->
						
					
						

						
					</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset>
					<div class="form-group col-md-5 col-lg-4 padding-top-10">
							<label class="col-md-5 control-label"> Sailing Delay
							 <span style="color: red;">*</span>
							 </label>
						<div class="col-md-3">
									<!-- <select class="form-control input-sm" name="sailingDelayHrs" ng-model="departureReport.sailingDelayHrs" 
									 ng-options="hrs as hrs for hrs in hourList"
									 friendly-name="Sailing Delay Hour" validation="required" tabindex="10">
										<option value="">--Select--</option>
									</select> -->
									
									<input type='text' class="form-control" maxlength="5"
									name="sailingDelayHrs"
									validation="integer" friendly-name="Sailing Delay Hour"
										ng-model="departureReport.sailingDelayHrs" tabindex="10"
										value="{{departureReport.sailingDelayHrs}}" />
									<span>&nbsp;&nbsp;Hour</span>
							</div>
							<div class="col-md-3">
								<!-- <select class="form-control input-sm" name="sailingDelayMin" ng-model="departureReport.sailingDelayMin"  
								ng-options="min as min for min in minuteList"
								friendly-name="Sailing Delay Minute" validation="required" tabindex="11">
								<option value="">--Select--</option>
								</select> -->
								
								<input type='text' class="form-control" maxlength="5"
									name="sailingDelayMin"
									validation="integer" friendly-name="Sailing Delay Minute"
										ng-model="departureReport.sailingDelayMin" tabindex="11"
										value="{{departureReport.sailingDelayMin}}" />
								<span>&nbsp;&nbsp;Mins</span>
							</div>
							</div>
							
						<div class="form-group col-md-5 col-lg-4 padding-top-10">
							<label class="col-md-5 control-label"> Vessel Related Delay 
							 <span style="color: red;">*</span>
							</label>
						<div class="col-md-3">
									<select class="form-control input-sm" name="vesselRelatedHrs" ng-model="departureReport.vesselRelatedHrs" 
									 ng-options="hrs as hrs for hrs in hourList"
									 friendly-name="Vessel Related Delay Hour" validation="required" tabindex="12">
										<option value="">--Select--</option>
									</select><span>&nbsp;&nbsp;Hour</span>
							</div>
							<div class="col-md-3">
								<select class="form-control input-sm" name="vesselRelatedMin" ng-model="departureReport.vesselRelatedMin" 
								 ng-options="min as min for min in minuteList"
								 friendly-name="Vessel Related Delay Minute" validation="required" tabindex="13">
								<option value="">--Select--</option>
								</select><span>&nbsp;&nbsp;Mins</span>
							</div>
							</div>
							
							<div class="form-group col-md-5 col-lg-4 padding-top-10">
							<label class="col-md-5 control-label"> Operational Delay 
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-3">
									<select class="form-control input-sm" name="operationalDelayHrs" 
									ng-model="departureReport.operationalDelayHrs"  ng-options="hrs as hrs for hrs in hourList"
									friendly-name="Operational Delay Hour" validation="required" tabindex="14">
										<option value="">--Select--</option>
									</select><span>&nbsp;&nbsp;Hour</span>
							</div>
							<div class="col-md-3">
								<select class="form-control input-sm" name="operationalDelayMins" 
								ng-model="departureReport.operationalDelayMin"  ng-options="min as min for min in minuteList"
								friendly-name="Operational Delay Minute" validation="required" tabindex="15">
								<option value="">--Select--</option>
								</select><span>&nbsp;&nbsp;Mins</span>
							</div>
							</div>
						
					</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Next Port </label>

							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.nextport}}</div>
						</div>
					
					

				<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Draft Aft 
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="departureReport.dftAft" name="dftAft"
									validation="required|numeric" friendly-name="Draft Aft"
									value="{{departureReport.dftAft}}" tabindex="16">
							</div>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Draft Fwd 
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="departureReport.dftFwd" name="dftFwd"
									validation="required|numeric" friendly-name="Draft Fwd"
									value="{{departureReport.dftFwd}}" tabindex="17">
							</div>
						</div>
						</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset>

							<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> ETA Next Port 
							 <span style="color: red;">*</span>
							</label>
								<div class="col-md-7 control-label">
									<!-- <bootstrapdatetimepicker  property="departureReport.etaNextPort" id="eta_next_port_id"></bootstrapdatetimepicker> -->
									<ng-bs3-datepicker data-ng-model="departureReport.etaNextPort" date-format="DD/MM/YYYY HH:mm" form-name="departureReportForm"
         name="etaNextPort"  tabindex="18" id="eta_next_port"/>
								</div>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Speed 
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm" maxlength="20"
								name="speed"
									validation="required|numeric" friendly-name="Speed" tabindex="19"
									ng-model="departureReport.speed">
							</div>
						</div>
						
						<!-- <div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Miscellaneous Cost 
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="departureReport.miscellaneousCost"
									name="miscellaneousCost" tabindex="20"
									validation="required|numeric" friendly-name="Miscellaneous Cost"
									value="{{departureReport.miscellaneousCost}}">
							</div>
						</div> -->
						
					</fieldset>
				</div>

				<div class="col-sm-12">
					<fieldset>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">No of Hatches 
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"  onkeypress="return event.charCode >= 48 && event.charCode <= 57"
									ng-model="departureReport.hatchCoverMoves" tabindex="21"
									value="{{departureReport.hatchCoverMoves}}" name="hatchCoverMoves"
									 validation="required|numeric" friendly-name="Hatch Cover Moves">
							</div>
						</div>
							<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Total Hatch Cover Moves</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="departureReport.totalHatchCoverMoves" 
									value="{{departureReport.totalHatchCoverMoves}}" disabled="disabled" >
							</div>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
						<div class="control-label">
							<label class="col-md-5 control-label"> Gearbox 
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-6 control-label">
								<div class='input-group date'>
									<input type='text' class="form-control" maxlength="5"
									name="gearBox" tabindex="22" onkeypress="return event.charCode >= 48 && event.charCode <= 57"
									validation="required|numeric" friendly-name="Gearbox"
										ng-model="departureReport.gearBox"
										value="{{departureReport.gearBox}}" />
								</div>
							</div>
							</div>
						</div>
					</fieldset>
				</div>
				
				<div class="col-sm-12">
					<fieldset>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Gearbox 20 
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-6 control-label">
								<div class='input-group date'>
									<input type='text' class="form-control" maxlength="5"
									name="gearBox20" tabindex="22" onkeypress="return event.charCode >= 48 && event.charCode <= 57"
									validation="required|numeric" friendly-name="Gearbox20"
										ng-model="departureReport.gearBox20"
										value="{{departureReport.gearBox20}}" />
								</div>
							</div>
						</div>
							
						
						<div class="form-group col-md-5 col-lg-4">
						<div class="control-label">
							<label class="col-md-5 control-label"> Gearbox 40
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-6 control-label">
								<div class='input-group date'>
									<input type='text' class="form-control" maxlength="5"
									name="gearBox40" tabindex="22" onkeypress="return event.charCode >= 48 && event.charCode <= 57"
									validation="required|numeric" friendly-name="Gearbox40"
										ng-model="departureReport.gearBox40"
										value="{{departureReport.gearBox40}}" />
								</div>
							</div>
							</div>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"></label>
							<div class="col-md-7 control-label">
								<!-- <input type="text" class="form-control input-sm"
									ng-model="departureReport.totalHatchCoverMoves" 
									value="{{departureReport.totalHatchCoverMoves}}" disabled="disabled" > -->
							</div>
						</div>
					</fieldset>
				</div>
				
				<div class="col-sm-12">
					<fieldset>
						<div class="form-group col-md-5 col-lg-4">
							<div class="form-group">
								<label class="col-md-5 control-label">Port Stay	</label>
								<div class="col-md-7">
								<div class="col-md-5 p-l-0">
							         				   		
          				   		<!-- <select class="form-control input-sm" name="portStayDays" ng-model="departureReport.portStayDays"  ng-options="hrs as hrs for hrs in departureReport.portStayDaysList"></select><span>&nbsp;&nbsp;Days</span> -->
          				   		<input type='text' class="form-control" maxlength="5"
									name="portStaryHours"
									validation="integer" friendly-name="Portstay Hours"
										ng-model="departureReport.portStayHours" tabindex="23"
										value="{{departureReport.portStayHours}}" />
										<span>&nbsp;&nbsp;Hours</span>
          				   		</div>
          				   		
          				   		<div class="col-md-5 p-r-0">
          				   		<!-- <select class="form-control input-sm" name="portStayHours" ng-model="departureReport.portStayHours"  ng-options="hrs as hrs for hrs in departureReport.portStayTimeList"></select><span>&nbsp;&nbsp;Hours</span> -->
								<input type='text' class="form-control" maxlength="5"
									name="portStaryMins"
									validation="integer" friendly-name="Portstay Mins"
										ng-model="departureReport.portStayMins" tabindex="24"
										value="{{departureReport.portStayMins}}" />
										<span>&nbsp;&nbsp;Mins</span>
								</div> 
								</div>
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
							<label class="col-md-5 control-label">No. Of Auxillaries 
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text"  placeholder="00" class="form-control input-sm"
									ng-model="departureReport.ancillaries" tabindex="25"
									value="{{departureReport.ancillaries}}" validation="required|numeric" friendly-name="No. Of Auxillaries" name="ancillaries">
							</div>
						</div>
					<!-- 	<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Slot Loss 
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
								name="slotLoss" tabindex="26"
									validation="required|numeric" friendly-name="Slot Loss"
									ng-model="departureReport.slotLoss"
									value="{{departureReport.slotLoss}}">
							</div>
						</div> -->
						
					</fieldset>
				</div>
				
				<!-- <div class="col-sm-12">
					<fieldset>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Fo Consumption Qty 
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm" tabindex="27"
									ng-model="departureReport.foConsumpionQty" ng-disabled="isFOApproved"
									value="{{departureReport.foConsumpionQty}}" name="foConsumpionQty"
									 validation="required|numeric" friendly-name="Fo Consumption Qty">
							</div>
						</div>
							<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Go Consumption Qty 
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm" tabindex="28"
									ng-model="departureReport.goConsumptionQty" ng-disabled="isGOApproved"
									value="{{departureReport.goConsumptionQty}}" name="goConsumptionQty"
									 validation="required|numeric" friendly-name="Go Consumption Qty">
							</div>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
						<div class="control-label">
							<label class="col-md-5 control-label"> Fuel Supplied Date </label>
							<div class="col-md-7 control-label">
								<div class='input-group date'>
									<bootstrapdatetimepicker  property="departureReport.fuelSuppliedDate" id="fuelSuppliedDate"></bootstrapdatetimepicker>
								<ng-bs3-datepicker data-ng-model="departureReport.fuelSuppliedDate" date-format="DD/MM/YYYY HH:mm" 
								name="fuelSuppliedDate" tabindex="29" id = "fuel_supp_date"/>
							</div>
							</div>
							</div>
						</div>
					</fieldset>
				</div> -->
				
				<!-- <div class="col-sm-12">
					<fieldset>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Fo Supplied Qty 
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm" ng-disabled="isFOApproved"
									ng-model="departureReport.foSuppliedQty" tabindex="30"
									value="{{departureReport.foSuppliedQty}}" name="foSuppliedQty"
									ng-change="foSupplyReceive(departureReport.foSuppliedQty)"
									 validation="required|numeric" friendly-name="Fo Supplied Qty">
							</div>
						</div>
							<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Fo Supplied Rate 
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm" tabindex="31"
									ng-model="departureReport.foSuppliedRate" ng-disabled="isFOApproved"
									value="{{departureReport.foSuppliedRate}}" name="foSuppliedRate"
									 validation="required|numeric" friendly-name="Fo Supplied Rate">
							</div>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
						<div class="control-label">
							<label class="col-md-5 control-label"> Go Supplied Qty 
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<div class='c'>
									<input type='text' class="form-control" maxlength="5"
										ng-model="departureReport.goSuppliedQty" tabindex="32" ng-disabled="isGOApproved"
										value="{{departureReport.goSuppliedQty}}" name="goSuppliedQty"
										ng-change="goSupplyReceive(departureReport.goSuppliedQty)"
									 validation="required|numeric" friendly-name="Go Supplied Qty"/>
								</div>
							</div>
							</div>
						</div>
					</fieldset>
				</div> -->
				
				<!-- <div class="col-sm-12">
					<fieldset>
					<div class="form-group col-md-5 col-lg-4">
					<label class="col-md-5 control-label"> Go Supplied Rate 
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
									<input type='text' class="form-control" maxlength="5"
										ng-model="departureReport.goSuppliedRate" tabindex="33" ng-disabled="isGOApproved"
										value="{{departureReport.goSuppliedRate}}" name="goSuppliedRate"
									 validation="required|numeric" friendly-name="Go Supplied Rate"/>
							</div>
							
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
					<label class="col-md-5 control-label">LSMGO Qty 
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm" ng-disabled="isFOApproved"
									ng-model="departureReport.lsMgoQty" tabindex="30"
									value="{{departureReport.lsMgoQty}}" name="lsMgoQty"
									ng-change="lsMGOReceive(departureReport.lsMgoQty)" validation="required|numeric"
									 friendly-name="LS MGO Qty">
							</div>
							
						</div>
							<div class="form-group col-md-5 col-lg-4">
							
							<label class="col-md-5 control-label">LSMGO Rate 
							  <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm" tabindex="31"
									ng-model="departureReport.lsMgoRate" ng-disabled="isFOApproved"
									value="{{departureReport.lsMgoRate}}" name="lsMgoRate" validation="required|numeric"
									  friendly-name="LSMGO Rate"> 
							</div>
							
						</div>
							<div class="form-group col-md-5 col-lg-4">
							
							<label class="col-md-5 control-label">LS FO Qty 
							 <span style="color: red;"></span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm" ng-disabled="isFOApproved"
									ng-model="departureReport.lsFoqty" tabindex="30"
									value="{{departureReport.lsFoqty}}" name="lsFoqty"
									ng-change="lsFuelOilReceive(departureReport.lsFoqty)"
									 friendly-name="LS fuel Oil Qty">
							</div>
							
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
						<label class="col-md-5 control-label">LS FO Rate 
							 <span style="color: red;"></span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm" tabindex="31"
									ng-model="departureReport.lsFoRate" ng-disabled="isFOApproved"
									value="{{departureReport.lsFoRate}}" name="lsFoRate"
									 friendly-name="LS Fuel Oil Rate">
							</div>
							
						</div> 
						
					</fieldset>
					</div> -->
					
					
					
					
					<div class="col-sm-12">
					<fieldset>
					<!-- <div class="form-group col-md-5 col-lg-4">
					<label class="col-md-5 control-label">LSMGO Qty 
							 <span style="color: red;"></span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm" ng-disabled="isFOApproved"
									ng-model="departureReport.lsMgoQty" tabindex="30"
									value="{{departureReport.lsMgoQty}}" name="lsMgoQty"
									ng-change="lsMGOReceive(departureReport.lsMgoQty)"
									 friendly-name="LS MGO Qty">
							</div>
							
						</div>
							<div class="form-group col-md-5 col-lg-4">
							
							<label class="col-md-5 control-label">LSMGO Rate 
							 <span style="color: red;"></span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm" tabindex="31"
									ng-model="departureReport.lsMgoRate" ng-disabled="isFOApproved"
									value="{{departureReport.lsMgoRate}}" name="lsMgoRate"
									  friendly-name="LSMGO Rate">
							</div>
							
						</div> -->
						
						<!-- <div class="form-group col-md-5 col-lg-4">
						<label class="col-md-5 control-label">HSFO Qty 
							 <span style="color: red;"></span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm" ng-disabled="isFOApproved"
									ng-model="departureReport.hsFoQty" tabindex="30"
									value="{{departureReport.hsFoQty}}" name="hsFoQty"
									ng-change="hsFOReceive(departureReport.hsFoQty)"
									 friendly-name="HSFO Qty">
							</div>
							
						</div> -->
						
					</fieldset>
					</div>
					
					<div class="col-sm-12">
					<fieldset>
					<!-- <div class="form-group col-md-5 col-lg-4">
					
					 <label class="col-md-5 control-label">HSFO Rate 
							 <span style="color: red;"></span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm" tabindex="31"
									ng-model="departureReport.hsFoRate" ng-disabled="isFOApproved"
									value="{{departureReport.hsFoRate}}" name="hsFoRate"
									  friendly-name="HSFO Rate">
							</div>
					
							
						</div> -->
							
							
							<!-- <div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">VLSFO Qty 
								 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm" ng-disabled="isFOApproved"
									ng-model="departureReport.vlsFoQty" tabindex="30"
									value="{{departureReport.vlsFoQty}}" name="vlsFoQty"
									ng-change="vlSFOReceive(departureReport.vlsFoQty)" validation="required|numeric"
									 friendly-name="VLSFO Qty">
							</div>
							
							
						</div>
						<div class="form-group col-md-5 col-lg-4">
						<div class="control-label">
							 <label class="col-md-5 control-label">VLSFO Rate 
							  <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm" tabindex="31"
									ng-model="departureReport.vlsFoRate" ng-disabled="isFOApproved"
									value="{{departureReport.vlsFoRate}}" name="vlsFoRate" validation="required|numeric"
									  friendly-name="VLSFO Rate">
							</div>
							  
							</div>
						</div> -->
						
						<!-- ADDED BY SUNDAR FOR TZDAR PORT (GANG OVERTIME _TZDAR PORT_WITH EFFECTIVE FROM 01.04.2024) -->

							<div class="form-group col-md-5 col-lg-4"
								ng-if=" departureReport.portCode==='TZDAR' ">
								<div class="control-label">
									<label class="col-md-5 control-label"> NO OF GANGS USED
										<span style="color: red;">*</span>
									</label>
									<div class="col-md-7 control-label">
										<input type='number' class="form-control input-sm"
											maxlength="10" ng-model="departureReport.noOfGangsUsed"
											name="noOfGangsUsed" friendly-name="No Of Gangs Used" />
									</div>
								</div>
							</div>

							<!-- END -->
						
						<!-- ADDED BY SUNDAR FOR MAAGA PORT (PORT TARIFF _ MAAGA) -->

							<div class="form-group col-md-5 col-lg-4"
								ng-if=" departureReport.portCode==='MAAGA' ">
								<div class="control-label">
									<label class="col-md-5 control-label"> DEPARTURE
										SPEEDBOAT HRS(QTY) <span style="color: red;">*</span>
									</label>
									<div class="col-md-7 control-label">
										<input type='number' class="form-control input-sm"
											maxlength="10"
											ng-model="departureReport.departureSpeedBoatHrs"
											name="departureSpeedBoatHrs"
											friendly-name="Departure SpeedBoat Hrs(Qty)" />
									</div>
								</div>
							</div>

							<!-- ADDED BY SUNDAR FOR MAAGA PORT (PORT TARIFF _ MAAGA) -->

					 <!-- ADDED BY SUNDAR FOR CITPL PORT (Lashing / Unlashing - CITPL) && (Lashing and Unlashing charges at YEADE port) -->
					
					   <div class="form-group col-md-5 col-lg-4"
						ng-if=" departureReport.portCode==='CITPL' || departureReport.portCode==='YEADE' ">
						  <div class="control-label">
							<label class="col-md-5 control-label"> LASHING/UNLASHING <span
								style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type='text' class="form-control input-sm" maxlength="10"
									ng-model="departureReport.lashingUnlashing" name="lashingUnlashing"
									friendly-name="Lashing UnLashing" />
							</div>
						  </div>
					  </div>
					
					<!-- END -->
					
					<!-- ADDED BY SUNDAR FOR CHINA PORTS (Pilotage -China) -->
					
					<div class="form-group col-md-5 col-lg-4"
						ng-if=" departureReport.portCode==='CNSHA'">
						  <div class="control-label">
							<label class="col-md-5 control-label"> NM Over 10 Miles <span
								style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type='text' class="form-control input-sm" maxlength="10"
									ng-model="departureReport.nmOverTenMiles" name="nmOverTenMiles"
									friendly-name="NM Over 10 Miles" />
							</div>
						  </div>
					  </div>
					
					<!-- END -->
					
					<!-- ADDED BY SUNDAR FOR CHSHA PORT (CNSHA _ SHORE POWER CHARGES) -->
					
					<div class="form-group col-md-5 col-lg-4"
						ng-if=" departureReport.portCode==='CNSHA'">
						  <div class="control-label">
							<label class="col-md-5 control-label"> SHORE POWER USAGE <span
								style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type='text' class="form-control input-sm" maxlength="10"
									ng-model="departureReport.shorePowerUsage" name="shorePowerUsage"
									friendly-name="Shore Power Usage" ng-pattern-restrict="^[0-9\.]+$"/>
							</div>
						  </div>
					  </div>
					  
					  <!-- END -->
					
					<!-- ADDED BY SUNDAR FOR OMSOH PORT (Port Tariff - OMSOH) -->
					
					<div class="form-group col-md-5 col-lg-4"
						ng-if=" departureReport.portCode==='OMSOH'">
						  <div class="control-label">
							<label class="col-md-5 control-label"> CRANE OT HOURS <span
								style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type='text' class="form-control input-sm" maxlength="10"
									ng-model="departureReport.craneOtHours" name="craneOtHours"
									friendly-name="Crane OT Hours" />
							</div>
						  </div>
					  </div>
					
					<!-- END -->
					
					<!-- ADDED BY SUNDAR FOR EGSUZ PORT (Suez canal transit / Dardanelles / Lashing & Unlashing / MIsc cost) -->
					
					<div class="form-group col-md-5 col-lg-4"
						ng-if=" departureReport.portCode==='EGSUZ'">
						  <div class="control-label">
							<label class="col-md-5 control-label"> SUEZ CANAL TRANSIT CHARGES <span
								style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type='text' class="form-control input-sm" maxlength="10"
									ng-model="departureReport.suezCanalTransitCharges" name="suezCanalTransitCharges"
									friendly-name="Suez Canal Transit Charges" ng-pattern-restrict="^[0-9\.]+$"/>
							</div>
						  </div>
					  </div>
					  
					  <!-- ADDED BY JAWAHIR FOR EGSUZ PORT (TT2500044 UPDATED) -->

					  <div class="form-group col-md-5 col-lg-4"
					  	ng-if=" departureReport.portCode==='EGSUZ'">
					  	<div class="control-label">
					  		<label class="col-md-5 control-label"> SCNT <span
					  			style="color: red;">*</span>
					  		</label>
					  		<div class="col-md-7 control-label">
					  			<input type='number' class="form-control input-sm"
					  				maxlength="10" step="0.00001" ng-model="departureReport.scnt"
					  				name="scnt" friendly-name="SCNT" />
					  		</div>
					  	</div>
					  </div>
					  
						<div class="form-group col-md-5 col-lg-4"
							ng-if=" departureReport.portCode==='EGSUZ'">
							<div class="control-label">
								<label class="col-md-5 control-label"> SDR RATE <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-7 control-label">
									<input type='number' class="form-control input-sm"
										maxlength="10" step="0.00001" ng-model="departureReport.sdrRate"
										name="sdrRate" friendly-name="SDR RATE" />
								</div>
							</div>
						</div>

						<div class="form-group col-md-5 col-lg-4">
							<div class="control-label"
								ng-if="departureReport.portCode==='EGSUZ'">
								<label class="col-md-6 control-label"> South Bound Vessel <span style="color: red;">*</span>
								</label>
								<div class="col-md-5 control-label">
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="departureReport.southBondVessel" value="YES"
											name="southBondVessel"> <i></i> yes
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="departureReport.southBondVessel" value="NO"
											name="southBondVessel"> <i></i> No
										</label>
									</div>
								</div>
	
							</div>
						</div>

						<div class="form-group col-md-5 col-lg-4">
							<div class="control-label"
								ng-if="departureReport.portCode==='EGSUZ'">
								<label class="col-md-6 control-label"> North Bound Vessel <span style="color: red;">*</span>
								</label>
								<div class="col-md-5 control-label">
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="departureReport.northBondVessel" value="YES"
											name="northBondVessel"> <i></i> yes
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="departureReport.northBondVessel" value="NO"
											name="northBondVessel"> <i></i> No
										</label>
									</div>
								</div>

							</div>
						</div>
						

						<div class="form-group col-md-5 col-lg-4"
							ng-if=" departureReport.portCode==='EGSUZ'">
							<div class="control-label">
								<label class="col-md-5 control-label"> Tires On Deck <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-7 control-label">
									<input type='number' class="form-control input-sm"
										maxlength="10" ng-model="departureReport.tiresOnDeck"
										name="tiresOnDeck" friendly-name="Tires On Deck" />
								</div>
							</div>
						</div>
						
						<!-- ADDED BY JAWAHIR FOR EGYPT PORTS (TT2500064) -->

						<div class="form-group col-md-5 col-lg-4">
							<div class="control-label"
								ng-if="berthToBerthShiftingPorts.includes(departureReport.portCode)">
								<label class="col-md-6 control-label"> Berth to Berth Shifting <span style="color: red;">*</span>
								</label>
								<div class="col-md-5 control-label">
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="departureReport.berthToBerthShifting" value="YES"
											name="berthToBerthShifting"> <i></i> yes
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="departureReport.berthToBerthShifting" value="NO"
											name="berthToBerthShifting"> <i></i> No
										</label>
									</div>
								</div>

							</div>
						</div>
					
					<!-- END -->
					
					<!-- ADDED BY SUNDAR FOR EGPSE & EGPSD PORT (PORT TARIFF UPDATION _ EGPSE,EGPSD,EGALI,EGALY & EGDAM) -->
					
					<div class="form-group col-md-5 col-lg-4"
						ng-if=" departureReport.portCode==='EGPSE' || departureReport.portCode==='EGPSD' ">
						  <div class="control-label">
							<label class="col-md-5 control-label"> MOTOR BOAT USED DAYS <span
								style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type='text' class="form-control input-sm" maxlength="10"
									ng-model="departureReport.motorBoatUsedDays" name="motorBoatUsedDays"
									friendly-name="Motor Boat Used Days" ng-pattern-restrict="^[0-9\.]+$"/>
							</div>
						  </div>
					  </div>
					
					<!-- END -->

					<!-- ADDED BY SUNDAR FOR ESVGO PORT (FLA & LLA - Spain Port) -->

					<div class="form-group col-md-5 col-lg-4"
						ng-if="departureReport.portCode==='ESVGO'">
							<label class="col-md-5 control-label"> LAST LINE ASHORE
								<span style="color: red;">*</span>
							</label>
					        <div class="col-md-7 control-label">
								<ng-bs3-datepicker
									data-ng-model="departureReport.lastLineAshore"
									date-format="DD/MM/YYYY HH:mm" form-name="departureReportForm"
									name="lastLineAshore" id="last_line_ashore" />
							</div>
					</div>

					<!-- END -->

							<!-- NEWLY ADDED BY SUNDAR FOR ESCSP & ESBCN PORT && (Port Tariff update - ESTPN) && (Port tariff - ESBST) --> <!-- JEA _ Port Shifting charge -->

							<div class="form-group col-md-5 col-lg-4">
								<div class="control-label"
									ng-if="departureReport.portCode==='ESCSP' || departureReport.portCode==='ESBCN' || departureReport.portCode==='ESTPN' || 
									departureReport.portCode==='ESBST' || departureReport.portCode==='AEJE1' || departureReport.portCode==='AEJE2' || 
									departureReport.portCode==='AEJE3' || departureReport.portCode==='AEJE4' || departureReport.portCode==='ESAPM'">
									<label class="col-md-5 control-label"> SHIFTING <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-6 control-label">
										<div class="radio radio-inline">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0" ng_model="departureReport.shifting"
												value="YES" name="shifting"> <i></i> yes
											</label>
										</div>
										<div class="radio radio-inline">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0" ng_model="departureReport.shifting"
												value="NO" name="shifting"> <i></i> No
											</label>
										</div>
									</div>

								</div>
							</div>

							<!-- NEWLY ADDED BY SUNDAR FOR ESCSP & ESBCN PORT -->

							<!-- NEWLY ADDED BY SUNDAR FOR SASCT PORT START --> <!-- && (PORT TARIFF UPDATION_ SARGT & SCT_SHIFTING CHARGES) -->

							<div class="form-group col-md-5 col-lg-4">
								<div class="control-label"
									ng-if="departureReport.portCode==='SASCT' || departureReport.portCode==='SARGT'">
									<label class="col-md-6 control-label"> ADDITIONAL SHIFTING <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-5 control-label">
										<div class="radio radio-inline">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0"
												ng_model="departureReport.additionalShifting" value="YES"
												name="additionalShifting"> <i></i> yes
											</label>
										</div>
										<div class="radio radio-inline">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0"
												ng_model="departureReport.additionalShifting" value="NO"
												name="additionalShifting"> <i></i> No
											</label>
										</div>
									</div>

								</div>
							</div>

							<!-- NEWLY ADDED BY SUNDAR FOR SASCT PORT END -->
							
							<!-- NEWLY ADDED BY SUNDAR FOR PICT & SAPT PORT START [ATTENDANCE FEES _ SAPT & PICT] -->

							<div class="form-group col-md-5 col-lg-4">
								<div class="control-label"
									ng-if="departureReport.portCode==='SAPT' || departureReport.portCode==='PICT' || departureReport.portCode==='KGTL'">
									<label class="col-md-6 control-label"> BERTH 1 & 2 <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-5 control-label">
										<div class="radio radio-inline">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0"
												ng_model="departureReport.berthOneAndTwo" value="YES"
												name="berthOneAndTwo"> <i></i> yes
											</label>
										</div>
										<div class="radio radio-inline">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0"
												ng_model="departureReport.berthOneAndTwo" value="NO"
												name="berthOneAndTwo"> <i></i> No
											</label>
										</div>
									</div>

								</div>
							</div>

							<!-- NEWLY ADDED BY SUNDAR FOR PICT & SAPT PORT END -->
							
							<!-- ADDED BY SUNDAR FOR IDJKT PORT (SHIP GARBAGE COST AT IDJKT) -->
					
							<div class="form-group col-md-5 col-lg-4"
								ng-if=" departureReport.portCode==='IDJKT'">
						  		<div class="control-label">
									<label class="col-md-5 control-label"> SHIP GARBAGE VOLUME (IN METRIC CUBES) <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-7 control-label">
										<input type='text' class="form-control input-sm" maxlength="10"
											ng-model="departureReport.shipGarbageVolume" name="shipGarbageVolume"
											friendly-name="Ship Garbage Volume" ng-pattern-restrict="^[0-9\.]+$"/>
									</div>
						  		</div>
					  		</div>
					
							<!-- END -->
							
							<!-- NEWLY ADDED BY SUNDAR FOR TURKEY PORTS START [DARDANELLES passage Use - Option in Departure Report -Turkey] --> <!-- Port tariff - TRGEM -->

							<!-- <div class="form-group col-md-5 col-lg-4">
								<div class="control-label"
									ng-if="departureReport.portCode==='TRKMX' || departureReport.portCode==='TRDIL' || departureReport.portCode==='TRALI' || departureReport.portCode==='TRSOC' || departureReport.portCode==='TRAMB' || departureReport.portCode==='TRGEM'">
									<label class="col-md-5 control-label"> DARDANELLES
										PASSAGE <span style="color: red;">*</span>
									</label>
									<div class="col-md-7 control-label">
										<div class="radio radio-inline">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0"
												ng_model="departureReport.dardanellesPassage" value="YES"
												name="dardanellesPassage"> <i></i> yes
											</label>
										</div>
										<div class="radio radio-inline">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0"
												ng_model="departureReport.dardanellesPassage" value="NO"
												name="dardanellesPassage"> <i></i> No
											</label>
										</div>
									</div>

								</div>
							</div> -->

							<!-- NEWLY ADDED BY SUNDAR FOR TURKEY PORTS END -->

							<div class="form-group col-md-5 col-lg-4" >
						<div class="control-label" ng-if="departureReport.port.indexOf('EGSOK') > -1">
							<label class="col-md-5 control-label"> Tug Usage Overtime
							
							</label>
							<div class="col-md-6 control-label">
							<div class="radio radio-inline">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0" ng_model="departureReport.tugOvertime"
													value="YES" name="tugOvertime"> <i></i> yes
												</label>
											</div>
											<div class="radio radio-inline">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0" ng_model="departureReport.tugOvertime"
													value="NO" name="tugOvertime"> <i></i> No
												</label>
											</div>
                           </div>
							
							</div>
						</div>
					
					</fieldset>
					</div>
					
					<!-- ADDED BY SUNDAR FOR YEHOD PORT (PORT TARIFF UPDATION _YEHOD) && (PORT TARIFF - UPDATION) -->

					<div class="col-sm-12" ng-if="departureReport.portCode==='YEHOD'">
						<fieldset>
							<div class="form-group col-md-5 col-lg-4">
								<div class="control-label">
									<label class="col-md-5 control-label"> LASHING AND
										UNLASHING CONTAINER COUNT ON HOLIDAY <span style="color: red;">*</span>
									</label>
									<div class="col-md-7 control-label">
										<input type='text' class="form-control input-sm"
											maxlength="10"
											ng-model="departureReport.lashingUnlashingContainerCountOnHoliday"
											name="lashingUnlashingContainerCountOnHoliday"
											friendly-name="Lashing Unlashing Container Count On Holiday"
											ng-pattern-restrict="^[0-9\.]+$" />
									</div>
								</div>
							</div>
							<div class="form-group col-md-5 col-lg-4">
								<div class="control-label">
									<label class="col-md-5 control-label"> LASHING AND
										UNLASHING CONTAINER COUNT AFTER MIDNIGHT <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-7 control-label">
										<input type='text' class="form-control input-sm"
											maxlength="10"
											ng-model="departureReport.lashingUnlashingContainerCountAfterMidNight"
											name="lashingUnlashingContainerCountAfterMidNight"
											friendly-name="Lashing Unlashing Container Count After MidNight"
											ng-pattern-restrict="^[0-9\.]+$" />
									</div>
								</div>
							</div>
							<div class="form-group col-md-5 col-lg-4">
								<div class="control-label">
									<label class="col-md-5 control-label"> RE HATCH COVER <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-7 control-label">
										<input type='text' class="form-control input-sm"
											maxlength="10" ng-model="departureReport.reHatchCover"
											name="reHatchCover" friendly-name="Re Hatch Cover"
											ng-pattern-restrict="^[0-9\.]+$" />
									</div>
								</div>
							</div>
						</fieldset>
					</div>
					
					<div class="col-sm-12" ng-if="departureReport.portCode==='YEHOD'">
						<fieldset>
							<div class="form-group col-md-5 col-lg-4">
								<div class="control-label">
									<label class="col-md-5 control-label"> HATCH COVER MOVES DURING THE HOLIDAY <span style="color: red;">*</span>
									</label>
									<div class="col-md-7 control-label">
										<input type='text' class="form-control input-sm"
											maxlength="10"
											ng-model="departureReport.hatchCoverMovesDuringTheHoliday"
											name="hatchCoverMovesDuringTheHoliday"
											friendly-name="Hatch Cover Moves During The Holiday"
											ng-pattern-restrict="^[0-9\.]+$" />
									</div>
								</div>
							</div>
							<div class="form-group col-md-5 col-lg-4">
								<div class="control-label">
									<label class="col-md-5 control-label"> HATCH COVER MOVES AFTER MIDNIGHT <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-7 control-label">
										<input type='text' class="form-control input-sm"
											maxlength="10"
											ng-model="departureReport.hatchCoverMovesAfterMidNight"
											name="hatchCoverMovesAfterMidNight"
											friendly-name="Hatch Cover Moves After MidNight"
											ng-pattern-restrict="^[0-9\.]+$" />
									</div>
								</div>
							</div>
						</fieldset>
					</div>

					<!-- ADDED BY SUNDAR FOR YEHOD PORT (PORT TARIFF UPDATION _YEHOD) -->
					
					<!-- NEWLY ADDED BY SUNDAR FOR INCCU PORT START [INCCU port Report - Update] -->

					<div class="col-sm-12" ng-if="departureReport.portCode==='INCCU'">
						<fieldset>
							<div class="form-group col-md-5 col-lg-4">
								<div class="control-label">
									<label class="col-md-6 control-label"> DOUBLE BANGING <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-5 control-label">
										<div class="radio radio-inline">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0"
												ng_model="departureReport.doubleBanging" value="YES"
												name="doubleBanging"> <i></i> yes
											</label>
										</div>
										<div class="radio radio-inline">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0"
												ng_model="departureReport.doubleBanging" value="NO"
												name="doubleBanging"> <i></i> No
											</label>
										</div>
									</div>
								</div>
							</div>
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label"> NSD IDLE BERTH <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-7 control-label">
									<ng-bs3-datepicker
										data-ng-model="departureReport.nsdIdleBerthDate"
										date-format="DD/MM/YYYY HH:mm" form-name="departureReportForm"
										name="nsdIdleBerthDate" id="nsd_berth_date" />
								</div>
							</div>
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label"> NSD IDLE UNBERTH
									<span style="color: red;">*</span>
								</label>
								<div class="col-md-7 control-label">
									<ng-bs3-datepicker
										data-ng-model="departureReport.nsdIdleUnberthDate"
										date-format="DD/MM/YYYY HH:mm" form-name="departureReportForm"
										name="nsdIdleUnberthDate" id="nsd_unberth_date" />
								</div>
							</div>
						</fieldset>
					</div>

					<!-- NEWLY ADDED BY SUNDAR FOR INCCU PORT END -->
					
					<!-- NEWLY ADDED BY SUNDAR FOR MAROC & MASOM PORT START [Morocco PORT Tariff] --> <!-- PORT TARIFF _ MAAGA -->

					<div class="col-sm-12">
						<fieldset>
							<div class="form-group col-md-5 col-lg-4"
								ng-if=" departureReport.portCode==='MAROC' || departureReport.portCode==='MASOM' || departureReport.portCode==='MAAGA' ">
								<div class="control-label">
									<label class="col-md-5 control-label"> NO OF WATCHMAN <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-7 control-label">
										<input type='number' class="form-control input-sm"
											maxlength="10" ng-model="departureReport.noOfWatchman"
											name="noOfWatchman" friendly-name="No Of Watchman" />
									</div>
								</div>
							</div>
							<div class="form-group col-md-5 col-lg-4"
								ng-if=" departureReport.portCode==='MAROC' || departureReport.portCode==='MASOM' || departureReport.portCode==='MAAGA' ">
								<div class="control-label">
									<label class="col-md-5 control-label"> NO OF SHIFT <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-7 control-label">
										<input type='number' class="form-control input-sm"
											maxlength="10" ng-model="departureReport.noOfShift"
											name="noOfShift" friendly-name="No Of Shift" />
									</div>
								</div>
							</div>
						</fieldset>
					</div>

					<!-- END -->

					<div class="col-sm-12">
						<fieldset>
						
							<!-- NEWLY ADDED BY SUNDAR FOR ITVDL PORT START [Port Tariff update - ITVDL] -->

							<div class="form-group col-md-5 col-lg-4">
								<div class="control-label"
									ng-if="departureReport.portCode==='ITVDL'">
									<label class="col-md-4 control-label"> TUG SERVICE
										WITHOUT SHIP AID <span style="color: red;">*</span>
									</label>
									<div class="col-md-6 control-label">
										<div class="radio radio-inline">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0"
												ng_model="departureReport.tugServiceWithoutShipAid"
												value="YES" name="tugServiceWithoutShipAid"> <i></i>
												yes
											</label>
										</div>
										<div class="radio radio-inline">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0"
												ng_model="departureReport.tugServiceWithoutShipAid"
												value="NO" name="tugServiceWithoutShipAid"> <i></i>
												No
											</label>
										</div>
									</div>

								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4">
								<div class="control-label"
									ng-if="departureReport.portCode==='ITVDL'">
									<label class="col-md-4 control-label"> TUG
										PUSHING/MANOEUVRING <span style="color: red;">*</span>
									</label>
									<div class="col-md-6 control-label">
										<div class="radio radio-inline">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0"
												ng_model="departureReport.tugPushing" value="YES"
												name="tugPushing"> <i></i> yes
											</label>
										</div>
										<div class="radio radio-inline">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0"
												ng_model="departureReport.tugPushing" value="NO"
												name="tugPushing"> <i></i> No
											</label>
										</div>
									</div>

								</div>
							</div>

							<!-- NEWLY ADDED BY SUNDAR FOR ITVDL PORT END -->

						</fieldset>
					</div>

					<!-- NEWLY ADDED BY SUNDAR FOR TRIZM PORT -->  <!-- TRIZM to TRALI --> <!-- Port Tariff update - TRMPT --> <!-- Port tariff - TRGEM -->

					<div class="col-sm-12" ng-if=" departureReport.portCode==='TRALI' || departureReport.portCode==='TRSOC' || departureReport.portCode==='TRKMX' || departureReport.portCode==='TRDIL' || departureReport.portCode==='TRMPT' || departureReport.portCode==='TRGEM' || departureReport.portCode==='TRIST' || departureReport.portCode==='TRMER'">
						<fieldset>
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label">CUSTOMS OVERTIME
									HRS(Loading) <span style="color: red;">*</span>
								</label>
								<div class="col-md-7 control-label">
									<input type="number" class="form-control input-sm"
										ng-model="departureReport.customsOvertimeHrsLoading"
										value="{{departureReport.customsOvertimeHrsLoading}}"
										name="customsOvertimeHrsLoading" validation="required"
										friendly-name="Customs Overtime Hrs Loading">
								</div>


							</div>
							<div class="form-group col-md-5 col-lg-4">
								<div class="control-label">
									<label class="col-md-5 control-label">CUSTOMS OVERTIME
										HRS(Discharge) <span style="color: red;">*</span>
									</label>
									<div class="col-md-7 control-label">
										<input type="number" class="form-control input-sm"
											ng-model="departureReport.customsOvertimeHrsDischarge"
											value="{{departureReport.customsOvertimeHrsDischarge}}"
											name="customsOvertimeHrsDischarge" validation="required"
											friendly-name="Customs Overtime Hrs Discharge">
									</div>

								</div>
							</div>

						</fieldset>
					</div>
					
					
					<!-- ADDED BY SUGAND - KEMBA Tariff -->
					<div class="col-sm-12" ng-if=" departureReport.portCode==='KEMBA'">
						<fieldset>
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label">LASHING/UNLASHING EMPTY CONTAINER <span style="color: red;">*</span>
								</label>
								<div class="col-md-7 control-label">
									<input type="text" class="form-control input-sm"
										ng-model="departureReport.lashingUnlashingEmptyCont"
										value="{{departureReport.lashingUnlashingEmptyCont}}"
										name="lashingUnlashingEmptyCont" validation="required"
										friendly-name="Lashing/Unlashing Empty Container">
								</div>


							</div>
							<div class="form-group col-md-5 col-lg-4">
								<div class="control-label">
									<label class="col-md-5 control-label">LASHING/UNLASHING FULL CONTAINER <span style="color: red;">*</span>
									</label>
									<div class="col-md-7 control-label">
										<input type="text" class="form-control input-sm"
											ng-model="departureReport.lashingUnlashingFullCont"
											value="{{departureReport.lashingUnlashingFullCont}}"
											name="lashingUnlashingFullCont" validation="required"
											friendly-name="Lashing/Unlashing Full Container">
									</div>

								</div>
							</div>

						</fieldset>
					</div>

					<!-- END -->

					<!-- NEWLY ADDED BY SUNDAR FOR CICT PORT START -->

					<div class="col-sm-12" ng-if=" departureReport.portCode==='CICT'">
						<fieldset>
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label"> ITT 20 CONTAINER
									<span style="color: red;">*</span>
								</label>
								<div class="col-md-7 control-label">
									<input type="text" class="form-control input-sm"
										ng-model="departureReport.itt20Container"
										value="{{departureReport.itt20Container}}"
										name="itt20Container" validation="required"
										friendly-name="ITT 20 Container">
								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4">
								<div class="control-label">
									<label class="col-md-5 control-label"> ITT 40 CONTAINER
										<span style="color: red;">*</span>
									</label>
									<div class="col-md-7 control-label">
										<input type="text" class="form-control input-sm"
											ng-model="departureReport.itt40Container"
											value="{{departureReport.itt40Container}}"
											name="itt40Container" validation="required"
											friendly-name="ITT 40 Container">
									</div>

								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4">
								<div class="control-label">
									<label class="col-md-5 control-label"> ITT 45 CONTAINER
										<span style="color: red;">*</span>
									</label>
									<div class="col-md-7 control-label">
										<input type="text" class="form-control input-sm"
											ng-model="departureReport.itt45Container"
											value="{{departureReport.itt45Container}}"
											name="itt45Container" validation="required"
											friendly-name="ITT 45 Container">
									</div>

								</div>
							</div>

						</fieldset>
					</div>

					<!-- NEWLY ADDED BY SUNDAR FOR CICT PORT END -->
					
					<!-- ADDED BY JAWAHIR FOR TT2500098 -->

					<div class="col-sm-12" ng-if=" departureReport.portCode==='IMICT'">
						<fieldset>
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label"> ITT LADEN 20 CONTAINER
									<span style="color: red;">*</span>
								</label>
								<div class="col-md-7 control-label">
									<input type="text" class="form-control input-sm"
										ng-model="departureReport.itt20Container"
										value="{{departureReport.itt20Container}}"
										name="itt20Container" validation="required"
										friendly-name="ITT 20 Container">
								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4">
								<div class="control-label">
									<label class="col-md-5 control-label"> ITT LADEN 40 CONTAINER
										<span style="color: red;">*</span>
									</label>
									<div class="col-md-7 control-label">
										<input type="text" class="form-control input-sm"
											ng-model="departureReport.itt40Container"
											value="{{departureReport.itt40Container}}"
											name="itt40Container" validation="required"
											friendly-name="ITT 40 Container">
									</div>

								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4">
								<div class="control-label">
									<label class="col-md-5 control-label"> ITT EMPTY 20 CONTAINER
										<span style="color: red;">*</span>
									</label>
									<div class="col-md-7 control-label">
										<input type="text" class="form-control input-sm"
											ng-model="departureReport.ittEmpty20Container"
											value="{{departureReport.ittEmpty20Container}}"
											name="ittEmpty20Container" validation="required"
											friendly-name="ITT 20 EMPTY CONTAINER">
									</div>

								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4">
								<div class="control-label">
									<label class="col-md-5 control-label"> ITT EMPTY 40 CONTAINER
										<span style="color: red;">*</span>
									</label>
									<div class="col-md-7 control-label">
										<input type="text" class="form-control input-sm"
											ng-model="departureReport.ittEmpty40Container"
											value="{{departureReport.ittEmpty40Container}}"
											name="ittEmpty40Container" validation="required"
											friendly-name="ITT 40 EMPTY CONTAINER">
									</div>

								</div>
							</div>

						</fieldset>
					</div>

					
					<!-- NEWLY ADDED BY SUNDAR FOR SAGT PORT START --> <!-- (ITT tariff _ JEA) -->

					<div class="col-sm-12"
						ng-if=" departureReport.portCode==='SAGT' || departureReport.portCode==='AEJE1' || departureReport.portCode==='AEJE2' || departureReport.portCode==='AEJE3' || departureReport.portCode==='AEJE4' ">
						<fieldset>
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label"> ITT 20 CONTAINER
									<span style="color: red;">*</span>
								</label>
								<div class="col-md-7 control-label">
									<input type="text" class="form-control input-sm"
										ng-model="departureReport.itt20Container"
										value="{{departureReport.itt20Container}}"
										name="itt20Container" validation="required"
										friendly-name="ITT 20 Container">
								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4">
								<div class="control-label">
									<label class="col-md-5 control-label"> ITT 40 CONTAINER
										<span style="color: red;">*</span>
									</label>
									<div class="col-md-7 control-label">
										<input type="text" class="form-control input-sm"
											ng-model="departureReport.itt40Container"
											value="{{departureReport.itt40Container}}"
											name="itt40Container" validation="required"
											friendly-name="ITT 40 Container">
									</div>

								</div>
							</div>

						</fieldset>
					</div>

					<!-- NEWLY ADDED BY SUNDAR FOR SAGT PORT END -->

					<div class="form-group col-md-5 col-lg-4"
						ng-if=" departureReport.portCode==='CNDCB' || departureReport.portCode==='CNSHK' ">
						<div class="control-label">
							<label class="col-md-5 control-label"> No Of Pilotage <span
								style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type='text' class="form-control input-sm" maxlength="5"
									ng-model="departureReport.noOfPilotage"
									name="noOfPilotage" friendly-name="No Of Pilotages" />
							</div>
						</div>
					</div>

					<div class="form-group col-md-5 col-lg-4"
						ng-if=" departureReport.portCode==='CNDCB' || departureReport.portCode==='CNSHK' ">
						<div class="control-label">
							<label class="col-md-5 control-label"> HKG TUG IN TIME <span
								style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type='text' class="form-control input-sm" maxlength="5"
									ng-model="departureReport.hkgTugInTime" name="hkgTugInTime"
									value="{{departureReport.hkgTugInTime}}" validation="required"
									friendly-name="HKG Tug In Time" />
							</div>
						</div>
					</div>

					<div class="form-group col-md-5 col-lg-4"
						ng-if=" departureReport.portCode==='CNDCB' || departureReport.portCode==='CNSHK' ">
						<div class="control-label">
							<label class="col-md-5 control-label"> HKG TUG OUT TIME <span
								style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type='text' class="form-control input-sm" maxlength="5"
									ng-model="departureReport.hkgTugOutTime" name="hkgTugOutTime"
									value="{{departureReport.hkgTugOutTime}}" validation="required"
									friendly-name="HKG Tug Out Time" />
							</div>
						</div>
					</div>

					<div class="form-group col-md-5 col-lg-4"
						ng-if=" departureReport.portCode==='THLCH'">
						<div class="control-label">
							<label class="col-md-5 control-label"> Diesel Price <span
								style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type='text' class="form-control input-sm" maxlength="10"
									ng-model="departureReport.dieselPrice" name="dieselPrice"
									friendly-name="Diesel Price" />
							</div>
						</div>
					</div>
					
					<div class="form-group col-md-5 col-lg-4"
						ng-if=" departureReport.portCode==='PSA'">
						<div class="control-label">
							<label class="col-md-5 control-label"> BUNKER ADJ HOURS <span
								style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type='text' class="form-control input-sm" maxlength="10"
									ng-model="departureReport.bunkerAdjHours" name="bunkerAdjHours"
									friendly-name="Bunker Adj Hours" />
							</div>
						</div>
					</div>

					<div class="form-group col-md-5 col-lg-4"
						ng-if=" departureReport.portCode==='PSA'">
						<div class="control-label">
							<label class="col-md-5 control-label"> NUMBER OF MARINE
								EVENT ALERT <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type='text' class="form-control input-sm" maxlength="10"
									ng-model="departureReport.numberOfMarineEventAlert"
									name="numberOfMarineEventAlert"
									friendly-name="Number Of Marine Event Alert" />
							</div>
						</div>
					</div>
					
					<!-- ADDED BY JAWAHIR FOR ESTTI PORT (TT2500023) -->

					<div class="form-group col-md-5 col-lg-4"
						ng-if="departureReport.portCode==='ESTTI'">
						<div class="control-label">
							<label class="col-md-5 control-label"> Number of Ropes Used <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type='text' class="form-control input-sm" maxlength="10"
									ng-model="departureReport.numberOfRopesUsed"
									name="numberOfRopesUsed"
									friendly-name="Number of Ropes Used" />
							</div>
						</div>
					</div>

					<!-- ADDED BY JAWAHIR FOR LIBYA PORTS (TT2500077) -->

					<div class="form-group col-md-5 col-lg-4"
						ng-if="libyaPorts.includes(departureReport.portCode)">
						<div class="control-label">
							<label class="col-md-5 control-label"> Hatch cover CBM(M3) <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type='text' class="form-control input-sm" maxlength="10"
									ng-model="departureReport.hatchCoverCbmM3"
									name="hatchCoverCbmM3"
									friendly-name="Hatch cover CBM(M3)" />
							</div>
						</div>
					</div>
					
					<!-- ADDED BY JAWAHIR FOR IDSUB PORT (TT2500047) -->

					<div class="form-group col-md-5 col-lg-4"
						ng-if="departureReport.portCode==='IDSUB'">
						<div class="control-label">
							<label class="col-md-5 control-label"> Total Oil Consumption <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type='text' class="form-control input-sm" maxlength="10"
									ng-model="departureReport.totalOilConsumption"
									name="totalOilConsumption"
									friendly-name="Total Oil Consumption" />
							</div>
						</div>
					</div>

					<!-- ADDED BY JAWAHIR FOR AECSP, AEKHL PORT (TT2500111) -->

					<div class="form-group col-md-5 col-lg-4"
						ng-if="departureReport.portCode==='AECSP' || departureReport.portCode==='AEKHL'">
						<div class="control-label">
							<label class="col-md-5 control-label"> Fuel Price for MGO <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type='text' class="form-control input-sm" maxlength="10"
									ng-model="departureReport.fuelPriceForMgo"
									name="fuelPriceForMgo"
									friendly-name="Fuel Price for MGO" />
							</div>
						</div>
					</div>

					<div class="form-group col-md-5 col-lg-4"
						ng-if="departureReport.portCode==='AECSP' || departureReport.portCode==='AEKHL'">
						<div class="control-label">
							<label class="col-md-5 control-label"> Lashing/Unlashing CTNR <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type='text' class="form-control input-sm" maxlength="10"
									ng-model="departureReport.lashingUnlashingCtnr"
									name="lashingUnlashingCtnr"
									friendly-name="Lashing/Unlashing CTNR" />
							</div>
						</div>
					</div>

					<div class="col-sm-12">
					<fieldset>
					
						
						
						<div class="form-group col-md-5 col-lg-4">
						<div class="control-label">
							<label class="col-md-5 control-label"> Pilotage Hrs 
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
<!-- 								<div class='input-group date'> -->
									<input type='text' class="form-control input-sm" maxlength="5"
											ng-model="departureReport.pilotHrs" tabindex="33"
											name="pilotageHrs" validation="required"
											friendly-name="Pilotage Hrs" />
											<span class="text-danger" style="font-size: 11px;"
										          ng-show="!isValidNumber(departureReport.pilotHrs)">
										        Enter a valid number (e.g. 1 or 1.5).
										    </span>
<!-- 								</div> -->
							</div>
							</div>
						</div>
						
		 		<div class="form-group col-md-5 col-lg-4 ">
						<div class="control-label">
							<label class="col-md-5 control-label"> Mooring Boat hours 
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
<!-- 								<div class='input-group date'> -->
						 			<input type='text' class="form-control input-sm" maxlength="5"
											ng-model="departureReport.moorBoattHrs" tabindex="33"
											name="moorBoattHrs" 
											friendly-name="Moor Boat Hrs" />
											<span class="text-danger" style="font-size: 11px;"
										          ng-show="!isValidNumber(departureReport.moorBoattHrs)">
										        Enter a valid number (e.g. 1 or 1.5). 
										    </span>
<!-- 								</div> -->
						 	</div>
							</div>
						</div>	 
						<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.port.indexOf('SOBBO') > -1 ">
						<div class="control-label">
							<label class="col-md-5 control-label"> On Deck 
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<div class='input-group date'>
										<input type='text' class="form-control" maxlength="5"
										ng-model="departureReport.onDeck" 
										 name="onDeck"
									 validation="required|numeric" />
								</div>
							</div>
							</div>
						</div>
						
						
						<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.port.indexOf('SOBBO') > -1 ">
						<div class="control-label">
							<label class="col-md-5 control-label"> Under Deck 
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<div class='input-group date'>
									<input type='text' class="form-control" maxlength="5"
										ng-model="departureReport.underDeck" 
										 name="underDeck"
									 validation="required|numeric" />
								</div>
							</div>
							</div>
						</div>
						
						<!-- ADDED BY SUGAND FOR CNTAG PORT -->
						
						<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.portCode==='CNTAG'">
						<div class="control-label">
							<label class="col-md-5 control-label"> Pilotage River hours 
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
<!-- 								<div class='input-group date'> -->
									<input type='text' class="form-control input-sm" maxlength="5"
											ng-model="departureReport.pilotageRiverHrs" tabindex="33"
											name="Pilotage River hours"
											friendly-name="Pilotage River hours" />
<!-- 								</div> -->
							</div>
							</div>
						</div>
						
		 		<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.portCode==='CNTAG'">
						<div class="control-label">
							<label class="col-md-5 control-label"> Pilotage Sea hours 
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
<!-- 								<div class='input-group date'> -->
						 			<input type='text' class="form-control input-sm" maxlength="5"
											ng-model="departureReport.pilotageSeaHrs" tabindex="33"
											name="Pilotage Sea Hours" 
											friendly-name="Pilotage Sea Hours" />
<!-- 								</div> -->
						 	</div>
							</div>
						</div>	 
						
						
						<!-- END -->
						
					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Tug-1 </label>
							<div class="col-md-3">
									<select class="form-control input-sm" name="tug1Hour" ng-model="departureReport.tug1Hour"  
									ng-options="hrs as hrs for hrs in hourList" tabindex="34">
										<option value="">--Select--</option>
									</select><span>&nbsp;&nbsp;Hour</span>
							</div>
							<div class="col-md-3">
								<select class="form-control input-sm" name="tug1Min" ng-model="departureReport.tug1Min"  
								ng-options="min as min for min in minuteList" tabindex="35">
								<option value="">--Select--</option>
								</select><span>&nbsp;&nbsp;Mins</span>
							</div>
						</div>
						
						
						
						<div class="form-group col-md-5 col-lg-4 padding-top-10">
							<label class="col-md-5 control-label"> Tug-2 </label>
							<div class="col-md-3">
									<select class="form-control input-sm" name="tug2Hour" ng-model="departureReport.tug2Hour"  
									ng-options="hrs as hrs for hrs in hourList" tabindex="36">
									<option value="">--Select--</option>
									</select><span>&nbsp;&nbsp;Hour</span>
							</div>
							<div class="col-md-3">
							<select class="form-control input-sm" name="tug2Min" ng-model="departureReport.tug2Min"  
							ng-options="min as min for min in minuteList" tabindex="37">
							<option value="">--Select--</option>
							</select><span>&nbsp;&nbsp;Mins</span>
							</div>
						</div>
						
						<div class="form-group col-md-5 col-lg-4 padding-top-10">
							<label class="col-md-5 control-label"> Tug-3 </label>
							<div class="col-md-3">
								<select class="form-control input-sm" name="tug3Hour" ng-model="departureReport.tug3Hour" 
								 ng-options="hrs as hrs for hrs in hourList" tabindex="38">
								<option value="">--Select--</option>
								</select><span>&nbsp;&nbsp;Hour</span>
							</div>
							<div class="col-md-3">
							<select class="form-control input-sm" name="tug3Min" ng-model="departureReport.tug3Min"  
							ng-options="min as min for min in minuteList" tabindex="39">
							<option value="">--Select--</option>
							</select><span>&nbsp;&nbsp;Mins</span>
							</div>
						</div>
						
						<div class="form-group col-md-5 col-lg-4 padding-top-10">
							<label class="col-md-5 control-label"> Tug-4 </label>
							<div class="col-md-3">
								<select class="form-control input-sm" name="tug4Hour" ng-model="departureReport.tug4Hour" 
								 ng-options="hrs as hrs for hrs in hourList" tabindex="40">
								<option value="">--Select--</option>
								</select><span>&nbsp;&nbsp;Hour</span>
							</div>
							<div class="col-md-3">
							<select class="form-control input-sm" name="tug4Min" ng-model="departureReport.tug4Min" 
							 ng-options="min as min for min in minuteList" tabindex="41">
							<option value="">--Select--</option>
							</select><span>&nbsp;&nbsp;Mins</span>
							</div>
						</div>
						
						<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.port.indexOf('KWSWK') > -1  || departureReport.port.indexOf('KWKWI') > -1 || departureReport.port.indexOf('KWSAA') > -1  ">
						<div class="control-label">
							<label class="col-md-5 control-label"> Number Of Berth
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<div class='input-group date'>
									<input type='text' class="form-control" maxlength="5"
										ng-model="departureReport.numOfBerth" tabindex="42" 
										name="numOfBerth"
									 validation="required|numeric" friendly-name="Number Of Berth"/>
								</div>
							</div>
							</div>
						</div>
							<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.portCode==='KRPUS' || departureReport.portCode==='KRKAN'">
						<div class="control-label" >
							<label class="col-md-5 control-label"> No of Tractor
							 
							</label>
							<div class="col-md-7 control-label">
								<div class='input-group date'>
									<input type='text' class="form-control" maxlength="5"
										ng-model="departureReport.noofTractor" tabindex="42" 
										name="noofTractor"
									 validation="required|numeric" friendly-name="Number Of Tractor"/>
								</div>
							</div>
							</div>
						</div>
							<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.portCode==='KRPUS' || departureReport.portCode==='KRKAN'">
						<div class="control-label">
							<label class="col-md-5 control-label"> Tug1Hp
							
							</label>
							<div class="col-md-7 control-label">
								<div class='input-group date'>
									<input type='text' class="form-control" maxlength="5"
										ng-model="departureReport.tug1hp" tabindex="42" 
										name="tug1hp"
									 validation="required|numeric" friendly-name="Tug 1 Hp"/>
								</div>
							</div>
							</div>
						</div>
							<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.portCode==='KRPUS' || departureReport.portCode==='KRKAN'">
						<div class="control-label">
							<label class="col-md-5 control-label">Tug2Hp
						
							</label>
							<div class="col-md-7 control-label">
								<div class='input-group date'>
									<input type='text' class="form-control" maxlength="5"
										ng-model="departureReport.tug2hp" tabindex="42" 
										name="tug2hp"
									 validation="required|numeric" friendly-name="Tug 2 Hp"/>
								</div>
							</div>
							</div>
						</div>
							<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.portCode==='KRPUS' || departureReport.portCode==='KRKAN'">
						<div class="control-label">
							<label class="col-md-5 control-label"> Tug3Hp
							
							</label>
							<div class="col-md-7 control-label">
								<div class='input-group date'>
									<input type='text' class="form-control" maxlength="5"
										ng-model="departureReport.tug3hp" tabindex="42" 
										name="tug3hp"
									 validation="required|numeric" friendly-name="Tug 3 Hp"/>
								</div>
							</div>
							</div>
						</div> 
							<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.portCode==='KRPUS' || departureReport.portCode==='KRKAN'">
						<div class="control-label">
							<label class="col-md-5 control-label"> Tug4Hp
							
							</label>
							<div class="col-md-7 control-label">
								<div class='input-group date'>
									<input type='text' class="form-control" maxlength="5"
										ng-model="departureReport.tug4hp" tabindex="42" 
										name="tug4hp"
									 validation="required|numeric" friendly-name="Tug 4 Hp"/>
								</div>
							</div>
							</div>
						</div>
								<div class="form-group col-md-5 col-lg-4" >
						<div class="control-label" ng-if="tuesCheck">
							<label class="col-md-5 control-label"> Light Dues(is Applicable)
							
							</label>
							<div class="col-md-5 control-label">
							<div class="radio radio-inline">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0" ng_model="departureReport.tuesCheck"
													value="YES" name="tuesCheck"> <i></i> yes
												</label>
											</div>
											<div class="radio radio-inline">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0" ng_model="departureReport.tuesCheck"
													value="NO" name="tuesCheck"> <i></i> No
												</label>
											</div>
</div>
							
							
							
							
							</div>
						</div>
						
					
						
						<div class="form-group col-md-5 col-lg-4" >
						<div class="control-label" ng-if="departureReport.portCode==='CNSHA' || departureReport.portCode==='CNNGB' || departureReport.portCode==='CNDCB'
						|| departureReport.portCode==='CNTAO' || departureReport.portCode==='CNXMN' || departureReport.portCode==='CNTSN' || departureReport.portCode==='CNHUA'
						 || departureReport.portCode==='CNSHK' || departureReport.portCode==='CNTAG' || departureReport.portCode==='CNNSA'">
							<label class="col-md-5 control-label"> Tonnage Dues(is Applicable)
							
							</label>
							<div class="col-md-6 control-label">
							<div class="radio radio-inline">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0" ng_model="departureReport.tonnageDues"
													value="YES" name="tonnageDues"> <i></i> yes
												</label>
											</div>
											<div class="radio radio-inline">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0" ng_model="departureReport.tonnageDues"
													value="NO" name="tonnageDues"> <i></i> No
												</label>
											</div>
</div>
							
							
							
							
							</div>
						</div>
						
						
						<div class="form-group col-md-5 col-lg-4" >
						<div class="control-label" ng-if="departureReport.portCode==='CNSHA' || departureReport.portCode==='CNNGB' || departureReport.portCode==='CNDCB'
						|| departureReport.portCode==='CNTAO' || departureReport.portCode==='CNXMN'">
							<label class="col-md-6 control-label"> Holiday
							
							</label>
							<div class="col-md-5 control-label">
							<div class="radio radio-inline">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0" ng_model="departureReport.holiday"
													value="YES" name="holiday"> <i></i> yes
												</label>
											</div>
											<div class="radio radio-inline">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0" ng_model="departureReport.holiday"
													value="NO" name="holiday"> <i></i> No
												</label>
											</div>
</div>
							
							
							
							
							</div>
						</div>
						
						<!-- ========================================== -->
				<!-- START: ADDED NEW ROB EVENTS TABLE (MAIN FORM) -->
				<!-- ========================================== -->
				<div class="col-sm-12">
					<div class="panel panel-default">
						<div class="panel-heading"><strong>Bunker ROB</strong> / Event Date &amp; Time Details</div>
						<div class="panel-body">
							<div class="table-responsive">
								<table class="table b-t b-light dataTable no-footer">
									<thead class="dataTables-Main-Head">
										<tr>
											<th class="text-center">Event</th>
											<th class="text-center">ROB VLSFO Qty</th>
											<th class="text-center">ROB Date</th>
											<th class="text-center">ROB LSMGO Qty</th>
											<!-- <th class="text-center">ROB D.O Date</th> -->
										</tr>
									</thead>
									<tbody>
										<!-- 1. Bunker Supply (NEW BEAN) -->
										<tr>
											<td class="text-center" style="vertical-align: middle;">Bunker Supply</td>
											<td><input type="text" class="form-control input-sm" ng-model="departureReport.bunkerSupplyFoQty" placeholder="Qty" /></td>
											<td><ng-bs3-datepicker data-ng-model="departureReport.bunkerSupplyDate" date-format="DD/MM/YYYY HH:mm" form-name="departureReportForm" name="bunkerSupplyDate" /></td>
											<td><input type="text" class="form-control input-sm" ng-model="departureReport.bunkerSupplyDoQty" placeholder="Qty" /></td>
										<!-- 	<td><ng-bs3-datepicker data-ng-model="departureReport.bunkerSupplyDoDate" date-format="DD/MM/YYYY HH:mm" form-name="departureReportForm" name="bunkerSupplyDoDate" /></td> -->
										</tr>
										<!-- 2. Vessel Ready for Sailing (OLD BEAN) -->
										<tr>
											<td class="text-center" style="vertical-align: middle;">Vessel Ready for Sailing <span style="color: red;">*</span></td>
											<td><input type="text" class="form-control input-sm" ng-model="departureReport.vesselReadyForSailFoQty" placeholder="Qty" /></td>
											<td><ng-bs3-datepicker data-ng-model="departureReport.vesselReadyForSail" date-format="DD/MM/YYYY HH:mm" form-name="departureReportForm" name="vesselReadyForSail" id="ready_sail" /></td>
											<td><input type="text" class="form-control input-sm" ng-model="departureReport.vesselReadyForSailDoQty" placeholder="Qty" /></td>
											<!-- <td><ng-bs3-datepicker data-ng-model="departureReport.vesselReadyForSailDoDate" date-format="DD/MM/YYYY HH:mm" form-name="departureReportForm" name="vesselReadyForSailDoDate" /></td> -->
										</tr>
										<!-- 3. Pilot on Board for Sailing (OLD BEAN) -->
										<tr>
											<td class="text-center" style="vertical-align: middle;">Pilot on Board for Sailing <span style="color: red;">*</span></td>
											<td><input type="text" class="form-control input-sm" ng-model="departureReport.pobForSailingFoQty" placeholder="Qty" /></td>
											<td><ng-bs3-datepicker data-ng-model="departureReport.pobForSailing" date-format="DD/MM/YYYY HH:mm" form-name="departureReportForm" name="pobForSailing" id="pob_sail" /></td>
											<td><input type="text" class="form-control input-sm" ng-model="departureReport.pobForSailingDoQty" placeholder="Qty" /></td>
											<!-- <td><ng-bs3-datepicker data-ng-model="departureReport.pobForSailingDoDate" date-format="DD/MM/YYYY HH:mm" form-name="departureReportForm" name="pobForSailingDoDate" /></td> -->
										</tr>
										<!-- 4. Vessel unberthed (OLD BEAN) -->
										<tr>
											<td class="text-center" style="vertical-align: middle;">Vessel unberthed <span style="color: red;">*</span></td>
											<td><input type="text" class="form-control input-sm" ng-model="departureReport.vesselUnberthedFoQty" placeholder="Qty" /></td>
											<td><ng-bs3-datepicker data-ng-model="departureReport.vesselUnberthed" date-format="DD/MM/YYYY HH:mm" form-name="departureReportForm" name="vesselUnberthed" id="vsl_unberthed" /></td>
											<td><input type="text" class="form-control input-sm" ng-model="departureReport.vesselUnberthedDoQty" placeholder="Qty" /></td>
										<!-- 	<td><ng-bs3-datepicker data-ng-model="departureReport.vesselUnberthedDoDate" date-format="DD/MM/YYYY HH:mm" form-name="departureReportForm" name="vesselUnberthedDoDate" /></td> -->
										</tr>
										<!-- 5. BOSP (NEW BEAN) -->
										<tr>
											<td class="text-center" style="vertical-align: middle;">BOSP <span style="color: red;">*</span></td>
											<td><input type="text" class="form-control input-sm" ng-model="departureReport.bospFoQty" placeholder="Qty" /></td>
											<td><ng-bs3-datepicker data-ng-model="departureReport.bospDate" date-format="DD/MM/YYYY HH:mm" form-name="departureReportForm" name="bospDate" id="bosp_dt"/></td>
											<td><input type="text" class="form-control input-sm" ng-model="departureReport.bospDoQty" placeholder="Qty" /></td>
											<!-- <td><ng-bs3-datepicker data-ng-model="departureReport.bospDoDate" date-format="DD/MM/YYYY HH:mm" form-name="departureReportForm" name="bospDoDate" /></td> -->
										</tr>
									</tbody>
								</table>
							</div>
						</div>
					</div>
				</div>
				<!-- ========================================== -->
				<!-- END: ADDED NEW ROB EVENTS TABLE (MAIN FORM) -->
				<!-- ========================================== -->
						
							
							<!-- NEWLY ADDED - ADDITIONAL TUG USAGE -->

							<div class="form-group col-md-5 col-lg-4" style="padding-bottom: 2%;">
								<div class="control-label">
									<label class="col-md-6 control-label"> ADDITIONAL TUG
										USED <span style="color: red;">*</span>
									</label>
									<div class="col-md-5 control-label">
										<div class="radio radio-inline">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0"
												ng_model="departureReport.additionalTugUsed" value="YES"
												name="additionalTugUsed"> <i></i> yes
											</label>
										</div>
										<div class="radio radio-inline">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0"
												ng_model="departureReport.additionalTugUsed" value="NO"
												name="additionalTugUsed"> <i></i> No
											</label>
										</div>
									</div>

								</div>
							</div>

							<div class="col-sm-12" ng-if="departureReport.additionalTugUsed == 'YES'" style="padding-bottom: 2%;">
								<div class="panel-body" style="color: crimson;background-color: lavender;border-block-color: black;">
									<div class="widget-body no-padding ">
										<div class="table-responsive ">
											<table class="table b-t b-light dataTable no-footer">
												<thead>
													<tr>
														<th class="width_5 text-center">Mandatory Tugs Used</th>
														<th class="width_5 text-center">Is Bow Thruster Operational</th>
														<th class="width_5 text-center">No. of Bow Thruster Used</th>
														<th class="width_20 text-center">Remarks for Additional Tugs Used</th>
													</tr>
												</thead>
												<!-- <tbody> -->
												<tr style="color: black;">
													<td class="text-center">
														<input type="number" class="form-control input-sm" ng-model="tugsMand.mandTugsUsed" value="{{tugsMand.mandTugsUsed}}">
													</td>
													<td class="text-center">
														<label class="i-checks"> <input type="radio"
															class="radiobox style-0"
															ng_model="tugsMand.isBowThrustOpr" value="Y"
															name="isBowThrustOpr"> <i></i> Yes
													</label> 
													<label class="i-checks"> <input
															type="radio" class="radiobox style-0"
															ng_model="tugsMand.isBowThrustOpr" value="N"
															name="isBowThrustOpr"> <i></i> No
													</label>
													</td>
													<td class="text-center">
														<input type="number" class="form-control input-sm" ng-model="tugsMand.bowThrustUsed" value="{{tugsMand.bowThrustUsed}}">
													</td>
													<td class="text-center">
														<!-- <input type="text" class="form-control input-sm" ng-model="tugsMand.mandRemarks" value="{{tugsMand.mandRemarks}}"> -->
														<textarea class="form-control input-sm" rows="2" cols="105" ng-model="tugsMand.mandRemarks" value="{{tugsMand.mandRemarks}}"  /></textarea>
													</td>
												</tr>
												<!-- </tbody> -->
											</table>
										</div>
									</div>
								</div>
							</div>

				<br>
				<br>
							<!-- NEWLY ADDED - ADDITIONAL TUG USAGE END -->
					</fieldset>
				</div>	
				
				<br>
				<br>
						
				<!-- <div class="col-sm-12">
					<div class="panel-body ">
						<div class="widget-body no-padding ">
							<div class="table-responsive ">
								<table
									class="table b-t b-light dataTable no-footer">
									<thead>
									<tr>
										<th class="width_10 text-center">Bunker
										</th>
										<th class="text-center"
											ng-repeat="bunkerType in departureReport.bunkerTypeList track by $index">{{bunkerType.bunkerDescription}}</th>
									</tr>
									</thead>
									<tbody>
									<tr ng-if="departureReport.bunkerTypeList.length > 0 && departureReport.bunkerTypeList[0].robStatus == 'Y'">
										<td class="width_10 text-center">ROB Arrival
										</td>
										<td class="text-center"
											ng-repeat="bunkerType in departureReport.bunkerTypeList track by $index">
											{{bunkerType.robArrival}}
										</td>
									</tr>
									<tr>
										<td class="width_10 text-center">Received
										</td>
										<td class="text-center"
											ng-repeat="bunkerType in departureReport.bunkerTypeList track by $index">
											<input type="text" class="form-control input-sm"
											ng-model="bunkerType.bunkerReceived" tabindex="42+$index"
											ng-disabled = "(bunkerType.bunkerId == 'BT001' && isFOApproved) || (bunkerType.bunkerId == 'BT002' && isGOApproved) || (bunkerType.bunkerId == 'BT010' && isGOApproved) || (bunkerType.bunkerId == 'BT011' && isGOApproved) || (bunkerType.bunkerId == 'BT012' && isGOApproved)"
											ng-change = "oilSupplyReceive(bunkerType.bunkerId,bunkerType.bunkerReceived);"
											value="{{bunkerType.bunkerReceived}}">
										</td>
									</tr>
									<tr>
										<td class="width_10 text-center">Departure
										</td>
										<td class="text-center"
											ng-repeat="bunkerType in departureReport.bunkerTypeList track by $index">
											<input type="text" class="form-control input-sm"
											ng-model="bunkerType.bunkerDeparture"
											ng-disabled = "(bunkerType.bunkerId == 'BT001' && isFOApproved) || (bunkerType.bunkerId == 'BT002' && isGOApproved) || (bunkerType.bunkerId == 'BT010' && isGOApproved) || (bunkerType.bunkerId == 'BT011' && isGOApproved) || (bunkerType.bunkerId == 'BT012' && isGOApproved)"
											value="{{bunkerType.bunkerDeparture}}" tabindex="42+departureReport.bunkerTypeList.length+$index">
										</td>
									</tr>
									</tbody>
								</table>
							</div>
						</div>
					</div>
				</div> -->
				
				
				
				<div class="col-sm-12" style="padding-bottom: 2%;">
					<div class="panel-body ">
						<div class="widget-body no-padding ">
							<div class="table-responsive ">
								<table
									class="table b-t b-light dataTable no-footer">
									<thead>
									<tr>
										<th class="width_30 text-center">Containers
										</th>
										<th class="width_30 text-center">Total 20 Containers</th>
										<th class="width_30 text-center">Total 40 Containers</th>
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
					<fieldset>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">No.of Cranes Used</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="departureReport.usedCranes" validation="integer"
									name="usedCranes" tabindex="42+(departureReport.bunkerTypeList.length*2)+1"
									value="{{departureReport.usedCranes}}">
							</div>
						</div>
						<div class="form-group col-md-5 col-lg-8">
							<label class="col-md-2 control-label" style="width: 20%">Other Remarks</label>
							<div class="col-md-9 control-label" style="width: 76%;resize: vertical;">
								<textarea class="form-control input-sm" rows="2" cols="105"
									ng-model="departureReport.remarks" tabindex="42+(departureReport.bunkerTypeList.length*2)+2"
									value="{{departureReport.remarks}}"  /></textarea>
							</div>
						</div>
						
						<div class="form-group col-md-5 col-lg-8">
							<label class="col-md-2 control-label" style="width: 20%">Operational delay Remarks</label>
							<div class="col-md-9 control-label" style="width: 76%;resize: vertical;">
								<textarea class="form-control input-sm" rows="2" cols="105"
									ng-model="departureReport.opremarks" tabindex="42+(departureReport.bunkerTypeList.length*2)+2"
									value="{{departureReport.opremarks}}"  /></textarea>
							</div>
						</div>
						
							<div class="form-group col-md-5 col-lg-8">
							<label class="col-md-2 control-label" style="width: 20%">SailedDelay Remarks</label>
							<div class="col-md-9 control-label" style="width: 76%;resize: vertical;">
								<textarea class="form-control input-sm" rows="2" cols="105"
									ng-model="departureReport.sdremarks" tabindex="42+(departureReport.bunkerTypeList.length*2)+2"
									value="{{departureReport.sdremarks}}"  /></textarea>
							</div>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset>
						<div class="form-group col-md-5 col-lg-4" ng-repeat="crane in departureReport.craneList">
						<!-- <div>
							<label class="col-md-5 control-label">Crane - {{$index+1}}</label>
							<div class="col-md-7 control-label">
								<bootstraptimepicker  property="crane.craneHours"></bootstraptimepicker>
							</div>
							</div>
						</div> -->
						<div>
							<label class="col-md-5 control-label"> Crane - {{$index+1}}  <span style="color: red;">*</span></label>
							<div class="col-md-3">
								<!-- <select class="form-control input-sm" name="craneHours" ng-model="crane.craneHours"  ng-options="hrs as hrs for hrs in hourList">
								<option value="">--Select--</option>
								</select> -->
								<input type="text" class="form-control input-sm"
									ng-model="crane.craneHours" validation="integer"
									name="crane.craneHours" tabindex="42+(departureReport.bunkerTypeList.length*2)+1+$index"
									value="{{crane.craneHours}}">
								<span>&nbsp;&nbsp;Hour</span>
							</div>
							<div class="col-md-3">
							<select class="form-control input-sm" name="craneMins" ng-model="crane.craneMins"  
							ng-options="min as min for min in minuteList" tabindex="42+(departureReport.bunkerTypeList.length*2)+2+$index">
							<option value="">--Select--</option>
							</select><span>&nbsp;&nbsp;Mins</span>
							</div>
						</div>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Total Crane Working Hours </label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm" 
									ng-model="departureReport.totalCraneWrkHrs" name="totalCraneWrkHrs"
									value="{{departureReport.totalCraneWrkHrs}}" readonly="true">
							</div>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Total Moves</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"  tabindex="42+(departureReport.bunkerTypeList.length*2)+1+(departureReport.craneList.length*)+1"
									ng-model="departureReport.totalMoves" validation="integer"
									name = "totalMoves"
									value="{{departureReport.totalMoves}}">
							</div>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Net Productivity</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="departureReport.netProductvity"
									value="{{departureReport.netProductvity}}" readonly="true">
							</div>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Estimate Over TIme </label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="departureReport.estimateOverTime" 
       ng-pattern-restrict="{{numExp}}" name="estimateOverTime" tabindex="42+(departureReport.bunkerTypeList.length*2)+1+(departureReport.craneList.length*2)+2"
									 >
							</div>
						</div>
						</fieldset>
						</div>
						
						<div class="col-sm-12">
					<div class="panel-body ">
					<label class="control-label"><span class="bold">Miscellaneous Cost</span> </label>
						<div class="widget-body no-padding ">
				<div class="table-responsive">
					<table class="table table-striped b-t b-light">
						<thead>
							<tr>
								<th colspan=1 class="width_1"></th>
								<!-- <th colspan=1 class="width_13 text-center">Sub Group</th> -->
								<th colspan=1 class="width_1 text-center visible-left">Sl No</th>
								<th colspan=1 class="width_5 text-center">Description</th>	
								<th colspan=1 class="width_5 text-center">Cost Type</th>								
								<th colspan=1 class="width_3 text-center">Currency</th>
								<th colspan=1 class="width_1 text-center">Ex.Change</th>
								<th colspan=1 class="width_5 text-center">Cost</th>
								<th colspan=1 class=" width_1 text-center">Amount(USD)</th>
								<th colspan=1 class="width_13 text-center">Remarks <span style="color: red;">*</span></th>
								<th colspan=1 class="width_10 text-center">Upload</th>
								<th colspan=1 class="width_7 text-center">Uploaded Files</th>								
							</tr>
						</thead>
						
						<tbody ng-repeat="(trIndex, row) in departureReport.miscelList"  >
							<tr>
								<td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.select" id="section{{$index}}"><i></i></label></td>
								<td class="visible-left"><label ng-model="row.slNo" id="slNo{{$index}}" ng-bind="row.slNo"></label></td>
							
								<td>	<select class="form-control" ng-model="row.description"
															ng-change="typeChange(description)" id="description" name="description">
															<option value="">Select</option>
															<option value="reStowCost">Re-stow Cost</option>
															<option value="reeferPlug"> Reefer plug in charges</option>
															<option value="hazardousSurcharge">IMCO units-  T/S Hazardous surcharge</option>
															<option value="lashingunlashingCharge">Lashing And Unlashing Labour Charges</option>
															<option value="ittCost">ITT Cost</option>
															<option value="others">Others</option>
															<option value="etsEmissionTradingScheme">ETS-EMISSION TRADING SCHEME</option>
															
															
														</select>
												</td>
												
												<td>	<select class="form-control" ng-model="row.costType"
															ng-change="typeChange(costType)" id="costType" name="costType">
															<option value="">Select</option>
															<option value="MARSALINER Expenses">MARSALINER Expenses</option>
															<option value="Recoverable">Recoverable</option>
															
															
														</select>
												</td>
												
												<td>	<input class="form-control input-sm text-right" type="text" ng-model="row.currency"
															ng-change="calculate(row)" id="currency" name="currency" disabled="disabled">	
												</td>
												
												<td><input class="form-control input-sm text-right" type="text"
									ng-model="row.exChange" id="ExChance{{$index}}"  step="0.01" ng-change="cal(row)" 
									name="ExChance{{$index}}"  step="0.01" friendly-name="{{ 'Row' + $index + '(ExChance)'}}" disabled="disabled">
								</td>
												
								<td>
								<input class="form-control input-sm text-right" type="text"
									ng-model="row.cost" id="cost{{$index}}"  step="0.01"  ng-change="cal(row)" 
									name="Cost{{$index}}"  step="0.01"  validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=Amount Should be 2 digit"  friendly-name="{{ 'Row' + $index + '(Cost)'}}">
								</td>
								
								
								
								<!-- <div class="form-group">
													<label class="col-md-3 col-md-offset-2 control-label-left">Currency  <span style="color:red;">*</span></label>
													<div class="col-md-2 col-md-offset-1"> -->
													
								
								<!-- <td><selectivity list="AccountHeadList"	property="row.currency" id="currency{{$index}}"  
								ng-model="row.description" form-name = "departureReportForm"
								 name="{{ 'currency' + $index }}" validation="required" friendly-name="{{ 'Row' + $index + '(Currency)'}}" ></selectivity></td> -->
								
								
								<td><input class="form-control input-sm text-right" type="text"
									ng-model="row.amount" id="Amount{{$index}}" step="0.01" ng-change="calAmt(row)" 
									name="Amount{{$index}}" step="0.01" friendly-name="{{ 'Row' + $index + '(Amount)'}}" >
								</td>
								<td><input class="form-control input-sm text-right" type="text"
									ng-model="row.remarks">
								</td>
								<td class="width_12">
									<div class="form-group">
								<div class="col-md-9" style="border: 0px solid red">
									<input type="file" class="form-control btn-primary"
										class="form-control input-sm" name="excelfile"
										onchange="angular.element(this).scope().uploadFile(this.files)" />
								</div>
								<div class="col-md-1" style = "margin-left: -30px;">
									<button class="btn btn-primary" type="button"
										ng-click="addFile(trIndex)">Add</button>
								</div>
							</div>
							</td>
							<td>
							<div ng-repeat="(tIndex, filelist) in row.files">
										<a id="tbnewExport{{tIndex}}" style="display: block"
											href="miscFile/{{filelist.departureId}}/{{filelist.departureDetailId}}/{{filelist.description}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a> {{tIndex+1}} ) <a
											ng-click="downloadNewFile(tIndex)" style="color: green">
											{{filelist.filename}}</a>
										<button class="btn btn-default input-sm" type="button"
											ng-click="deleteuploadfiles(row.files,filelist.filename,tIndex,trIndex)"
											data-toggle="tooltip" title="Delete ">
											<i class="fa fa-trash"></i>
										</button>
									</div>
							</td>
								<!-- <td style="text-align: center"
											ng-show="row.file!='' && row.file!=null"><a
											id="lnk" href="{{row.file}}"
											target="_blank" style="border-bottom-style: none;"> <img
												id="imgPhoto" ng-src="css/images/File.png">
										</a></td> -->
							</tr>
				          </tbody>

					</table>

					<div class="padding-right-5">
						<div class="col-md-4">
							<button ng-click="addRow(departureReport.miscelList)" class="btn btn-sm btn-info"
								tooltip="Add Row" ng-disabled="" type="button">
								<i class="fa fa-plus"></i>
							</button>
							<button ng-click="removeRow(departureReport.miscelList)" class="btn btn-sm btn-danger"
								type="button" tooltip="Delete">
								<i class="fa  fa-trash-o"></i>
							</button>
						</div>
						<!-- <div class="col-md-8">
							<div class="form-group">
								<label class="col-md-6 control-label">Total</label>
								<div class="col-md-3">
									<input type="text" class="form-control input-sm text-right"
										id="TxtTotalTcAmt" name="totalTcAmt"
										ng-model="generalinvoice.TotalTCamount" readonly>
								</div>
								<div class="col-md-3">
									<input type="text" class="form-control input-sm text-right"
										id="TxtTotalBcAmt" name="totalBcAmt"
										ng-model="generalinvoice.TotalBCamount" readonly>
								</div>
							</div>
						</div> -->
					</div>
				</div>
			</div>
			</div>
			</div>
						
			</div>
			</form>
			<div class="row form-actions">
				<div class="col-md-12 text-center">
					<button ng-model="add" id="add" class="btn btn-success" ng-if="!isEdit" ng-disabled="saveClick"
						class="btn btn-success" ng-click="checkDepartureExist(departureReportForm);">
						<i class="fa fa-plus"></i> Save
					</button>
					<button class="btn btn-success" id="update" ng-if="isEdit" type="button"
						ng-click="update(departureReportForm)" ng-disabled="saveClick">
						<i class="fa fa-save"></i> Update
					</button>
					<button class="btn btn-danger" type="reset" class="btn btn-success"
						ng-click="cancel()">
						<i class="fa fa-arrow-left"></i> Back
					</button>
				</div>
			</div>
		</div>
	</div>
</div>
