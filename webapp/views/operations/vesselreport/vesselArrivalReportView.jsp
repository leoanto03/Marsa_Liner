<%-- <style>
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
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Window Start time </label> <label
								class="col-md-7 control-label text-left">{{arrivalReport.wfm}}</label>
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

				<div class="col-sm-12" ng-if="arrivalReport.portCode==='THLCH'">
					<fieldset>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Diesel Price </label> <label
								class="col-md-7 control-label text-left">{{arrivalReport.dieselPrice}}</label>
						</div>
					</fieldset>
				</div>
				
				<!-- ADDED BY SUNDAR FOR ESVGO PORT (FLA & LLA - Spain Port) -->

				<div class="col-sm-12" ng-if="arrivalReport.portCode==='ESVGO'">
					<fieldset>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> FIRST LINE ASHORE
							</label>
							<div class="col-md-7 padding-top-10">
								{{arrivalReport.firstLineAshore}}</div>
						</div>
					</fieldset>
				</div>
				
				<!-- END -->
				
				<!-- ADDED BY SUNDAR FOR MAAGA PORT (PORT TARIFF _ MAAGA) -->

				<div class="col-sm-12" ng-if="arrivalReport.portCode==='MAAGA'">
					<fieldset>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> ARRIVAL SPEEDBOAT HRS(QTY)
							</label>
							<div class="col-md-7 padding-top-10">
								{{arrivalReport.arrivalSpeedBoatHrs}}</div>
						</div>
					</fieldset>
				</div>
				
				<!-- END -->
				
				<!-- ADDED BY SUNDAR FOR INCCU PORT (INCCU - Report update) -- (PORT TARIFF NEW Request - INCCU - TT2500045) -->

				<div class="col-sm-12" ng-if="arrivalReport.portCode==='INCCU'">
					<fieldset ng-disabled="viewDisable">
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> NSD IDLE BERTH </label>
							<div class="col-md-7 padding-top-10">
								{{arrivalReport.nsdIdleBerthDate}}</div>
						</div>

						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> NSD IDLE UNBERTH </label>
							<div class="col-md-7 padding-top-10">
								{{arrivalReport.nsdIdleUnberthDate}}</div>
						</div>

						<div class="form-group col-md-5 col-lg-4">
							<div class="control-label">
								<label class="col-md-5 control-label"> NEAPING PRIORITY
								</label>
								<div class="col-md-6 control-label">
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="arrivalReport.neapingPriority" value="YES"
											name="neapingPriority"> <i></i> yes
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="arrivalReport.neapingPriority" value="NO"
											name="neapingPriority"> <i></i> No
										</label>
									</div>
								</div>
							</div>
						</div>
					</fieldset>
				</div>

				<!-- END -->

				<!-- ADDED BY JAWAHIR FOR ESTTI PORT (TT2500023) -->

				<div class="col-sm-12" ng-if="arrivalReport.portCode==='ESTTI'">
					<fieldset ng-disabled="viewDisable">
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> No of Ropes Used </label>
							<div class="col-md-7 padding-top-10">
								{{arrivalReport.numberOfRopesUsed}}</div>
						</div>
					</fieldset>
				</div>

				<!-- END -->
				
				<!-- ADDED BY JAWAHIR FOR MYPKG PORT (TT2500034) -->
				
				<!-- <div class="col-sm-12" ng-if="arrivalReport.portCode==='MYPKG'">
				   <fieldset ng-disabled="viewDisable">
				      <div class="form-group col-md-5 col-lg-4" >
				         <div class="control-label">
				            <label class="col-md-5 control-label"> ADDITIONAL TUG USED
				            </label>
				            <div class="col-md-6 control-label">
				               <div class="radio radio-inline">
				                  <label class="i-checks"> <input type="radio" ng-disabled="viewDisable"
				                     class="radiobox style-0" ng_model="arrivalReport.additionalTugUsed"
				                     value="YES" name="additionalTugUsed"> <i></i> yes
				                  </label>
				               </div>
				               <div class="radio radio-inline">
				                  <label class="i-checks"> <input type="radio"  ng-disabled="viewDisable"
				                     class="radiobox style-0" ng_model="arrivalReport.additionalTugUsed"
				                     value="NO" name="additionalTugUsed"> <i></i> No
				                  </label>
				               </div>
				            </div>
				         </div>
				      </div>
				   </fieldset>
				</div> -->
				
				<!-- END -->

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
						
						<div class="form-group col-md-5 col-lg-4 padding-top-10">
							<label class="col-md-5 control-label"> Window duration </label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport.wdu}}</label>
						</div>
						
						<div class="form-group col-md-5 col-lg-4 padding-top-10" ng-if="arrivalReport.port.indexOf('KRPUS') > -1 || arrivalReport.port.indexOf('KRKAN') > -1">
							<label class="col-md-5 control-label"> Tug-1-Hp</label> <label
								class="col-md-7 control-label text-left">{{arrivalReport.tug1hp}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4 padding-top-10" ng-if="arrivalReport.port.indexOf('KRPUS') > -1 || arrivalReport.port.indexOf('KRKAN') > -1">
							<label class="col-md-5 control-label"> Tug-2-Hp  </label> <label
								class="col-md-7 control-label text-left">{{arrivalReport.tug2hp}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4 padding-top-10" ng-if="arrivalReport.port.indexOf('KRPUS') > -1 || arrivalReport.port.indexOf('KRKAN') > -1">
							<label class="col-md-5 control-label"> Tug-3-Hp </label> <label
								class="col-md-7 control-label text-left">{{arrivalReport.tug3hp}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4 padding-top-10" ng-if="arrivalReport.port.indexOf('KRPUS') > -1 || arrivalReport.port.indexOf('KRKAN') > -1">
							<label class="col-md-5 control-label"> Tug-4-Hp   </label> <label
								class="col-md-7 control-label text-left">{{arrivalReport.tug4hp}}</label>
						</div>
					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">  Berth/Delay/Shift remarks </label>

							<label
								class="col-md-7 control-label text-left">{{arrivalReport.comments}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">  Window moves</label>

							<label
								class="col-md-7 control-label text-left">{{arrivalReport.wmv}}</label>
						</div>
							
						<div class="form-group col-md-5 col-lg-4" >
						<div class="control-label" ng-if="arrivalReport.port.indexOf('EGSOK') > -1" >
							<label class="col-md-5 control-label"> Tug Usage Overtime
							
							</label>
							<div class="col-md-6 control-label">
							<div class="radio radio-inline">
												<label class="i-checks"> <input type="radio" ng-disabled="viewDisable"
													class="radiobox style-0" ng_model="arrivalReport.tugOvertime"
													value="YES" name="tugOvertime"> <i></i> yes
												</label>
											</div>
											<div class="radio radio-inline">
												<label class="i-checks"> <input type="radio"  ng-disabled="viewDisable"
													class="radiobox style-0" ng_model="arrivalReport.tugOvertime"
													value="NO" name="tugOvertime"> <i></i> No
												</label>
											</div>
                           </div>
							
							</div>
						</div>
						
						
						<div class="form-group col-md-5 col-lg-4">
						<div class="control-label" ng-if="arrivalReport.portCode==='CNSHA' || arrivalReport.portCode==='CNNGB' || arrivalReport.portCode==='CNDCB'
						|| arrivalReport.portCode==='CNTAO' || arrivalReport.portCode==='CNXMN'">
							<label class="col-md-5 control-label"> Holiday </label>
						
						<div class="col-md-5 control-label" style="text-align: left;">{{arrivalReport.holiday}}</div>
						</div>
						</div>

					</fieldset>
					</div>
					
					<div class="col-sm-12">
					<fieldset>
					

						<!-- NEWLY ADDED - ADDITIONAL TUG USAGE -->

						<div class="form-group col-md-5 col-lg-4"
							style="padding-bottom: 2%;">
							<div class="control-label">
								<label class="col-md-6 control-label"> ADDITIONAL TUG
									USED <span style="color: red;">*</span>
								</label>
								<div class="col-md-5 control-label">
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="arrivalReport.additionalTugUsed" value="YES"
											name="additionalTugUsed" disabled> <i></i> yes
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="arrivalReport.additionalTugUsed" value="NO"
											name="additionalTugUsed" disabled> <i></i> No
										</label>
									</div>
								</div>

							</div>
						</div>

						<div class="col-sm-12"
							ng-if="arrivalReport.additionalTugUsed == 'YES'"
							style="padding-bottom: 2%;">
							<div class="panel-body"
								style="color: crimson; background-color: lavender; border-block-color: black;">
								<div class="widget-body no-padding ">
									<div class="table-responsive ">
										<table class="table b-t b-light dataTable no-footer">
											<thead>
												<tr>
													<th class="width_5 text-center">Mandatory Tugs Used</th>
													<th class="width_5 text-center">Is Bow Thruster
														Operational</th>
													<th class="width_5 text-center">No. of Bow Thruster
														Used</th>
													<th class="width_20 text-center">Remarks for
														Additional Tugs Used</th>
												</tr>
											</thead>
											<!-- <tbody> -->
											<tr style="color: black;">
												<td class="text-center"><input type="number"
													class="form-control input-sm"
													ng-model="tugsMand.mandTugsUsed"
													value="{{tugsMand.mandTugsUsed}}" ng-disabled="true"></td>
												<td class="text-center"><label class="i-checks">
														<input type="radio" class="radiobox style-0"
														ng_model="tugsMand.isBowThrustOpr" value="Y"
														name="isBowThrustOpr" disabled> <i></i> Yes
												</label> <label class="i-checks"> <input type="radio"
														class="radiobox style-0"
														ng_model="tugsMand.isBowThrustOpr" value="N"
														name="isBowThrustOpr" disabled> <i></i> No
												</label></td>
												<td class="text-center"><input type="number"
													class="form-control input-sm"
													ng-model="tugsMand.bowThrustUsed"
													value="{{tugsMand.bowThrustUsed}}" ng-disabled="true"></td>
												<td class="text-center">
													<!-- <input type="text" class="form-control input-sm" ng-model="tugsMand.mandRemarks" value="{{tugsMand.mandRemarks}}"> -->
													<textarea class="form-control input-sm" rows="2" cols="105"
														ng-model="tugsMand.mandRemarks"
														value="{{tugsMand.mandRemarks}}" readonly/></textarea>
												</td>
											</tr>
											<!-- </tbody> -->
										</table>
									</div>
								</div>
							</div>
						</div>

						<br> <br>
						<!-- NEWLY ADDED - ADDITIONAL TUG USAGE END -->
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
 --%>
 
 
 
 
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
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Window Start time </label> <label
								class="col-md-7 control-label text-left">{{arrivalReport.wfm}}</label>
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
				
				<!-- ========================================== -->
				<!-- START: COMMENTED OUT OLD 7 FIELDS -->
				<!-- ========================================== -->
				<!--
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
				-->
				<!-- ========================================== -->
				<!-- END: COMMENTED OUT OLD 7 FIELDS -->
				<!-- ========================================== -->

				<div class="col-sm-12">
					<fieldset ng-disabled="viewDisable">
					
					<!-- ========================================== -->
					<!-- START: COMMENTED OUT BERTHED ON -->
					<!-- ========================================== -->
					<!--
					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Berthed ON </label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport.birthedOnDate}}</label>
						</div>
					-->
					<!-- ========================================== -->
					<!-- END: COMMENTED OUT BERTHED ON -->
					<!-- ========================================== -->
						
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

				<div class="col-sm-12" ng-if="arrivalReport.portCode==='THLCH'">
					<fieldset>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Diesel Price </label> <label
								class="col-md-7 control-label text-left">{{arrivalReport.dieselPrice}}</label>
						</div>
					</fieldset>
				</div>
				
				<!-- ADDED BY SUNDAR FOR ESVGO PORT (FLA & LLA - Spain Port) -->

				<div class="col-sm-12" ng-if="arrivalReport.portCode==='ESVGO'">
					<fieldset>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> FIRST LINE ASHORE
							</label>
							<div class="col-md-7 padding-top-10">
								{{arrivalReport.firstLineAshore}}</div>
						</div>
					</fieldset>
				</div>
				
				<!-- END -->
				
				<!-- ADDED BY SUNDAR FOR MAAGA PORT (PORT TARIFF _ MAAGA) -->

				<div class="col-sm-12" ng-if="arrivalReport.portCode==='MAAGA'">
					<fieldset>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> ARRIVAL SPEEDBOAT HRS(QTY)
							</label>
							<div class="col-md-7 padding-top-10">
								{{arrivalReport.arrivalSpeedBoatHrs}}</div>
						</div>
					</fieldset>
				</div>
				
				<!-- END -->
				
				<!-- ADDED BY SUNDAR FOR INCCU PORT (INCCU - Report update) -- (PORT TARIFF NEW Request - INCCU - TT2500045) -->

				<div class="col-sm-12" ng-if="arrivalReport.portCode==='INCCU'">
					<fieldset ng-disabled="viewDisable">
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> NSD IDLE BERTH </label>
							<div class="col-md-7 padding-top-10">
								{{arrivalReport.nsdIdleBerthDate}}</div>
						</div>

						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> NSD IDLE UNBERTH </label>
							<div class="col-md-7 padding-top-10">
								{{arrivalReport.nsdIdleUnberthDate}}</div>
						</div>

						<div class="form-group col-md-5 col-lg-4">
							<div class="control-label">
								<label class="col-md-5 control-label"> NEAPING PRIORITY
								</label>
								<div class="col-md-6 control-label">
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="arrivalReport.neapingPriority" value="YES"
											name="neapingPriority"> <i></i> yes
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="arrivalReport.neapingPriority" value="NO"
											name="neapingPriority"> <i></i> No
										</label>
									</div>
								</div>
							</div>
						</div>
					</fieldset>
				</div>

				<!-- END -->

				<!-- ADDED BY JAWAHIR FOR ESTTI PORT (TT2500023) -->

				<div class="col-sm-12" ng-if="arrivalReport.portCode==='ESTTI'">
					<fieldset ng-disabled="viewDisable">
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> No of Ropes Used </label>
							<div class="col-md-7 padding-top-10">
								{{arrivalReport.numberOfRopesUsed}}</div>
						</div>
					</fieldset>
				</div>

				<!-- END -->
				
				<!-- ADDED BY JAWAHIR FOR MYPKG PORT (TT2500034) -->
				
				<!-- <div class="col-sm-12" ng-if="arrivalReport.portCode==='MYPKG'">
				   <fieldset ng-disabled="viewDisable">
				      <div class="form-group col-md-5 col-lg-4" >
				         <div class="control-label">
				            <label class="col-md-5 control-label"> ADDITIONAL TUG USED
				            </label>
				            <div class="col-md-6 control-label">
				               <div class="radio radio-inline">
				                  <label class="i-checks"> <input type="radio" ng-disabled="viewDisable"
				                     class="radiobox style-0" ng_model="arrivalReport.additionalTugUsed"
				                     value="YES" name="additionalTugUsed"> <i></i> yes
				                  </label>
				               </div>
				               <div class="radio radio-inline">
				                  <label class="i-checks"> <input type="radio"  ng-disabled="viewDisable"
				                     class="radiobox style-0" ng_model="arrivalReport.additionalTugUsed"
				                     value="NO" name="additionalTugUsed"> <i></i> No
				                  </label>
				               </div>
				            </div>
				         </div>
				      </div>
				   </fieldset>
				</div> -->
				
				<!-- END -->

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
						
						<div class="form-group col-md-5 col-lg-4 padding-top-10">
							<label class="col-md-5 control-label"> Window duration </label>
							<label
								class="col-md-7 control-label text-left">{{arrivalReport.wdu}}</label>
						</div>
						
						<div class="form-group col-md-5 col-lg-4 padding-top-10" ng-if="arrivalReport.port.indexOf('KRPUS') > -1 || arrivalReport.port.indexOf('KRKAN') > -1">
							<label class="col-md-5 control-label"> Tug-1-Hp</label> <label
								class="col-md-7 control-label text-left">{{arrivalReport.tug1hp}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4 padding-top-10" ng-if="arrivalReport.port.indexOf('KRPUS') > -1 || arrivalReport.port.indexOf('KRKAN') > -1">
							<label class="col-md-5 control-label"> Tug-2-Hp  </label> <label
								class="col-md-7 control-label text-left">{{arrivalReport.tug2hp}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4 padding-top-10" ng-if="arrivalReport.port.indexOf('KRPUS') > -1 || arrivalReport.port.indexOf('KRKAN') > -1">
							<label class="col-md-5 control-label"> Tug-3-Hp </label> <label
								class="col-md-7 control-label text-left">{{arrivalReport.tug3hp}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4 padding-top-10" ng-if="arrivalReport.port.indexOf('KRPUS') > -1 || arrivalReport.port.indexOf('KRKAN') > -1">
							<label class="col-md-5 control-label"> Tug-4-Hp   </label> <label
								class="col-md-7 control-label text-left">{{arrivalReport.tug4hp}}</label>
						</div>
					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">  Berth/Delay/Shift remarks </label>

							<label
								class="col-md-7 control-label text-left">{{arrivalReport.comments}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">  Window moves</label>

							<label
								class="col-md-7 control-label text-left">{{arrivalReport.wmv}}</label>
						</div>
							
						<div class="form-group col-md-5 col-lg-4" >
						<div class="control-label" ng-if="arrivalReport.port.indexOf('EGSOK') > -1" >
							<label class="col-md-5 control-label"> Tug Usage Overtime
							
							</label>
							<div class="col-md-6 control-label">
							<div class="radio radio-inline">
												<label class="i-checks"> <input type="radio" ng-disabled="viewDisable"
													class="radiobox style-0" ng_model="arrivalReport.tugOvertime"
													value="YES" name="tugOvertime"> <i></i> yes
												</label>
											</div>
											<div class="radio radio-inline">
												<label class="i-checks"> <input type="radio"  ng-disabled="viewDisable"
													class="radiobox style-0" ng_model="arrivalReport.tugOvertime"
													value="NO" name="tugOvertime"> <i></i> No
												</label>
											</div>
                           </div>
							
							</div>
						</div>
						
						
						<div class="form-group col-md-5 col-lg-4">
						<div class="control-label" ng-if="arrivalReport.portCode==='CNSHA' || arrivalReport.portCode==='CNNGB' || arrivalReport.portCode==='CNDCB'
						|| arrivalReport.portCode==='CNTAO' || arrivalReport.portCode==='CNXMN'">
							<label class="col-md-5 control-label"> Holiday </label>
						
						<div class="col-md-5 control-label" style="text-align: left;">{{arrivalReport.holiday}}</div>
						</div>
						</div>

					</fieldset>
					</div>
					
					<div class="col-sm-12">
					<fieldset>
					

						<!-- NEWLY ADDED - ADDITIONAL TUG USAGE -->

						<div class="form-group col-md-5 col-lg-4"
							style="padding-bottom: 2%;">
							<div class="control-label">
								<label class="col-md-6 control-label"> ADDITIONAL TUG
									USED <span style="color: red;">*</span>
								</label>
								<div class="col-md-5 control-label">
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="arrivalReport.additionalTugUsed" value="YES"
											name="additionalTugUsed" disabled> <i></i> yes
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="arrivalReport.additionalTugUsed" value="NO"
											name="additionalTugUsed" disabled> <i></i> No
										</label>
									</div>
								</div>

							</div>
						</div>

						<div class="col-sm-12"
							ng-if="arrivalReport.additionalTugUsed == 'YES'"
							style="padding-bottom: 2%;">
							<div class="panel-body"
								style="color: crimson; background-color: lavender; border-block-color: black;">
								<div class="widget-body no-padding ">
									<div class="table-responsive ">
										<table class="table b-t b-light dataTable no-footer">
											<thead>
												<tr>
													<th class="width_5 text-center">Mandatory Tugs Used</th>
													<th class="width_5 text-center">Is Bow Thruster
														Operational</th>
													<th class="width_5 text-center">No. of Bow Thruster
														Used</th>
													<th class="width_20 text-center">Remarks for
														Additional Tugs Used</th>
												</tr>
											</thead>
											<!-- <tbody> -->
											<tr style="color: black;">
												<td class="text-center"><input type="number"
													class="form-control input-sm"
													ng-model="tugsMand.mandTugsUsed"
													value="{{tugsMand.mandTugsUsed}}" ng-disabled="true"></td>
												<td class="text-center"><label class="i-checks">
														<input type="radio" class="radiobox style-0"
														ng_model="tugsMand.isBowThrustOpr" value="Y"
														name="isBowThrustOpr" disabled> <i></i> Yes
												</label> <label class="i-checks"> <input type="radio"
														class="radiobox style-0"
														ng_model="tugsMand.isBowThrustOpr" value="N"
														name="isBowThrustOpr" disabled> <i></i> No
												</label></td>
												<td class="text-center"><input type="number"
													class="form-control input-sm"
													ng-model="tugsMand.bowThrustUsed"
													value="{{tugsMand.bowThrustUsed}}" ng-disabled="true"></td>
												<td class="text-center">
													<!-- <input type="text" class="form-control input-sm" ng-model="tugsMand.mandRemarks" value="{{tugsMand.mandRemarks}}"> -->
													<textarea class="form-control input-sm" rows="2" cols="105"
														ng-model="tugsMand.mandRemarks"
														value="{{tugsMand.mandRemarks}}" readonly/></textarea>
												</td>
											</tr>
											<!-- </tbody> -->
										</table>
									</div>
								</div>
							</div>
						</div>

						<br> <br>
						<!-- NEWLY ADDED - ADDITIONAL TUG USAGE END -->
					</fieldset>
					</div>

<div class="col-sm-12 control-label">
 Note: To Calculate Total Tug-Berthing Time, Each Tug mins is rounded-off to 15 mins.
</div>

				<!-- ========================================== -->
				<!-- START: ADDED NEW ROB EVENTS TABLE FOR VIEW -->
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
											<th class="text-center">Event Date & Time (ROB Date)</th>
											<th class="text-center">ROB LSMGO Qty</th>
											<!-- <th class="text-center">ROB D.O Date</th> -->
										</tr>
									</thead>
									<tbody>
										<!-- 1. EOSP -->
										<tr>
											<td class="text-center" style="vertical-align: middle;">Vessel Arrived Outer Harbour (EOSP) ON</td>
											<td class="text-center">{{arrivalReport.harbourDateFoQty}}</td>
											<td class="text-center">{{arrivalReport.harbourDate}}</td>
											<td class="text-center">{{arrivalReport.harbourDateDoQty}}</td>
											<!-- <td class="text-center">{{arrivalReport.harbourDateDoDate}}</td> -->
										</tr>
										<!-- 2. Pilot Station -->
										<tr>
											<td class="text-center" style="vertical-align: middle;">Vessel Arrived Pilot Station ON</td>
											<td class="text-center">{{arrivalReport.pilotStationDateFoQty}}</td>
											<td class="text-center">{{arrivalReport.pilotStationDate}}</td>
											<td class="text-center">{{arrivalReport.pilotStationDateDoQty}}</td>
											<!-- <td class="text-center">{{arrivalReport.pilotStationDateDoDate}}</td> -->
										</tr>
										<!-- 3. Anchor Drop -->
										<tr>
											<td class="text-center" style="vertical-align: middle;">Anchor Drop</td>
											<td class="text-center">{{arrivalReport.anchorDropFoQty}}</td>
											<td class="text-center">{{arrivalReport.anchorDropDate}}</td>
											<td class="text-center">{{arrivalReport.anchorDropDoQty}}</td>
											<!-- <td class="text-center">{{arrivalReport.anchorDropDoDate}}</td> -->
										</tr>
										<!-- 4. Anchored ON -->
										<tr>
											<td class="text-center" style="vertical-align: middle;">Anchored ON</td>
											<td class="text-center">{{arrivalReport.anchoredDateFoQty}}</td>
											<td class="text-center">{{arrivalReport.anchoredDate}}</td>
											<td class="text-center">{{arrivalReport.anchoredDateDoQty}}</td>
										<!-- 	<td class="text-center">{{arrivalReport.anchoredDateDoDate}}</td> -->
										</tr>
										<!-- 5. Anchor Aweigh -->
										<tr>
											<td class="text-center" style="vertical-align: middle;">Anchor Aweigh</td>
											<td class="text-center">{{arrivalReport.anchoredAwayDateFoQty}}</td>
											<td class="text-center">{{arrivalReport.anchoredAwayDate}}</td>
											<td class="text-center">{{arrivalReport.anchoredAwayDateDoQty}}</td>
											<!-- <td class="text-center">{{arrivalReport.anchoredAwayDateDoDate}}</td> -->
										</tr>
										<!-- 6. Pilot On Board -->
										<tr>
											<td class="text-center" style="vertical-align: middle;">Pilot On Board ON</td>
											<td class="text-center">{{arrivalReport.pilotOnBoardDateFoQty}}</td>
											<td class="text-center">{{arrivalReport.pilotOnBoardDate}}</td>
											<td class="text-center">{{arrivalReport.pilotOnBoardDateDoQty}}</td>
											<!-- <td class="text-center">{{arrivalReport.pilotOnBoardDateDoDate}}</td> -->
										</tr>
										<!-- 7. Berthing POB -->
										<!-- <tr>
											<td class="text-center" style="vertical-align: middle;">Berthing POB</td>
											<td class="text-center">{{arrivalReport.berthingPobFoQty}}</td>
											<td class="text-center">{{arrivalReport.berthingPobDate}}</td>
											<td class="text-center">{{arrivalReport.berthingPobDoQty}}</td>
											<td class="text-center">{{arrivalReport.berthingPobDoDate}}</td>
										</tr> -->
										<!-- 8. Berthed ON -->
										<tr>
											<td class="text-center" style="vertical-align: middle;">Berthed ON</td>
											<td class="text-center">{{arrivalReport.birthedOnDateFoQty}}</td>
											<td class="text-center">{{arrivalReport.birthedOnDate}}</td>
											<td class="text-center">{{arrivalReport.birthedOnDateDoQty}}</td>
											<!-- <td class="text-center">{{arrivalReport.birthedOnDateDoDate}}</td> -->
										</tr>
										<!-- 9. All Fast -->
									<!-- 	<tr>
											<td class="text-center" style="vertical-align: middle;">All Fast</td>
											<td class="text-center">{{arrivalReport.allFastFoQty}}</td>
											<td class="text-center">{{arrivalReport.allFastDate}}</td>
											<td class="text-center">{{arrivalReport.allFastDoQty}}</td>
											<td class="text-center">{{arrivalReport.allFastDoDate}}</td>
										</tr> -->
										<!-- 10. Pilot Away -->
										<tr>
											<td class="text-center" style="vertical-align: middle;">Pilot Away/FWE</td>
											<td class="text-center">{{arrivalReport.pilotAwayFoQty}}</td>
											<td class="text-center">{{arrivalReport.pilotAway}}</td>
											<td class="text-center">{{arrivalReport.pilotAwayDoQty}}</td>
											<!-- <td class="text-center">{{arrivalReport.pilotAwayDoDate}}</td> -->
										</tr>
									</tbody>
								</table>
							</div>
						</div>
					</div>
				</div>
				<!-- ========================================== -->
				<!-- END: ADDED NEW ROB EVENTS TABLE FOR VIEW -->
				<!-- ========================================== -->

				<!-- <div class="col-sm-12">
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
				</div> -->
				
				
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