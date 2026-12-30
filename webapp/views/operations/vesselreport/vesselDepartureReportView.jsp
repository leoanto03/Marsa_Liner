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
							<label class="col-md-5 control-label"> P.O.B for Sailing
							</label>
							<div class="col-md-7 padding-top-10">
							{{departureReport.pobForSailing}}
							</div>
						</div> -->
						
					<!-- 	<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Vessel Ready for
								Sailing </label>
								<div class="col-md-7 padding-top-10">
							{{departureReport.vesselReadyForSail}}
							</div>
						</div> -->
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
							<label class="col-md-5 control-label"> Completed
								Discharge </label>
							<div class="col-md-7 padding-top-10">
							{{departureReport.completedDischarge}}
							</div>
						</div>
						
						<!-- <div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Commencement of Sea
								Passage(COSP)</label>
							<div class="col-md-7 padding-top-10">
							{{departureReport.cosp}}
							</div>
						</div> -->
						
						
						
					<!-- 	<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Vessel Unberthed </label>
								<div class="col-md-7 padding-top-10">
							{{departureReport.vesselUnberthed}}
							</div>
						</div> -->
						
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
						
						<!-- <div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Departure Date
								 </label>
								<div class="col-md-7 padding-top-10">
								{{departureReport.departureDate}}
							</div>
						</div> -->
						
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
						<div class="control-label">
							<label class="col-md-5 control-label"> Gearbox 20</label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.gearBox20}}</div>
							</div>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
						<div class="control-label">
							<label class="col-md-5 control-label"> Gearbox 40</label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.gearBox40}}</div>
							</div>
						</div>
						
							<div class="form-group col-md-5 col-lg-4">
							<!-- <label class="col-md-5 control-label">Total Hatch Cover Moves</label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.totalHatchCoverMoves}}</div> -->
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
							
							<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.portCode==='CNDCB' || departureReport.portCode==='CNSHK'">
								<div class="form-group">
									<label class="col-md-5 control-label"> No Of Pilotage </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.noOfPilotage}}
									</div>
									<i></i>
								</div>
							</div>
							
							<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.portCode==='CNDCB' || departureReport.portCode==='CNSHK'">
								<div class="form-group">
									<label class="col-md-5 control-label"> HKG TUG IN TIME </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.hkgTugInTime}}
									</div>
									<i></i>
								</div>
							</div>
							
							<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.portCode==='CNDCB' || departureReport.portCode==='CNSHK'">
								<div class="form-group">
									<label class="col-md-5 control-label"> HKG TUG OUT TIME </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.hkgTugOutTime}}
									</div>
									<i></i>
								</div>
							</div>
							
							<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.portCode==='THLCH'">
								<div class="form-group">
									<label class="col-md-5 control-label"> Diesel Price </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.dieselPrice}}
									</div>
									<i></i>
								</div>
							</div>
							
							<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.portCode==='PSA'">
								<div class="form-group">
									<label class="col-md-5 control-label"> BUNKER ADJ HOURS </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.bunkerAdjHours}}
									</div>
									<i></i>
								</div>
							</div>
							
							<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.portCode==='PSA'">
								<div class="form-group">
									<label class="col-md-5 control-label"> NUMBER OF MARINE EVENT ALERT </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.numberOfMarineEventAlert}}
									</div>
									<i></i>
								</div>
							</div>
							
							<!-- ADDED BY JAWAHIR FOR ESTTI PORT (TT2500023) -->

							<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.portCode==='ESTTI'">
								<div class="form-group">
									<label class="col-md-5 control-label"> Number of Ropes Used </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.numberOfRopesUsed}}
									</div>
									<i></i>
								</div>
							</div>

							<!-- ADDED BY PRATHAP FOR LIBYA PORTS (TT2500077) -->

							<div class="form-group col-md-5 col-lg-4" ng-if="libyaPorts.includes(departureReport.portCode)">
								<div class="form-group">
									<label class="col-md-5 control-label"> Hatch Covert CBM(M3) </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.hatchCoverCbmM3}}
									</div>
									<i></i>
								</div>
							</div>
							
							<!-- ADDED BY JAWAHIR FOR IDSUB PORT (TT2500047) -->

							<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.portCode==='IDSUB'">
								<div class="form-group">
									<label class="col-md-5 control-label"> Total Oil Consumption </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.totalOilConsumption}}
									</div>
									<i></i>
								</div>
							</div>

							<!-- ADDED BY JAWAHIR FOR AECSP, AEKHL PORT (TT2500111) -->

							<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.portCode==='AECSP' || departureReport.portCode==='AEKHL'">
								<div class="form-group">
									<label class="col-md-5 control-label"> Fuel Price for MGO </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.fuelPriceForMgo}}
									</div>
									<i></i>
								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.portCode==='AECSP' || departureReport.portCode==='AEKHL'">
								<div class="form-group">
									<label class="col-md-5 control-label"> Lashing/Unlashing CTNR </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.lashingUnlashingCtnr}}
									</div>
									<i></i>
								</div>
							</div>

							<!-- ADDED BY JAWAHIR FOR ESCSP PORT (TT2500147) -->

							<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.portCode==='ESCSP'">
								<div class="form-group">
									<label class="col-md-5 control-label"> Hatch Cover Overtime Shift </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.hatchCoverOvertimeShift.join(', ')}}
									</div>
									<i></i>
								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.portCode==='ESCSP'">
								<div class="form-group">
									<label class="col-md-5 control-label"> Number of Overtime Hatches - Shift 1 </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.noOfOvertimeHatchesShift1}}
									</div>
									<i></i>
								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.portCode==='ESCSP'">
								<div class="form-group">
									<label class="col-md-5 control-label"> Number of Overtime Hatches - Shift 2 </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.noOfOvertimeHatchesShift2}}
									</div>
									<i></i>
								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.portCode==='ESCSP'">
								<div class="form-group">
									<label class="col-md-5 control-label"> Number of Overtime Hatches - Shift 3 </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.noOfOvertimeHatchesShift3}}
									</div>
									<i></i>
								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.portCode==='ESCSP'">
								<div class="form-group">
									<label class="col-md-5 control-label"> Number of Overtime Hatches - Shift 4 </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.noOfOvertimeHatchesShift4}}
									</div>
									<i></i>
								</div>
							</div>
							
						</fieldset>
					</div>
					
					<!-- TRIZM to TRALI -->   <!-- TRIZM to TRALI --> <!-- Port Tariff update - TRMPT --> <!-- Port tariff - TRGEM -->
					
					<div class="col-sm-12" ng-if="departureReport.portCode==='TRALI' || departureReport.portCode==='TRSOC' || departureReport.portCode==='TRKMX' || departureReport.portCode==='TRDIL' || departureReport.portCode==='TRMPT' || departureReport.portCode==='TRGEM' || departureReport.portCode==='TRIST' || departureReport.portCode==='TRMER'">
						<fieldset ng-disabled="viewDisable">
							
							<div class="form-group col-md-5 col-lg-4">
								<div class="form-group">
									<label class="col-md-5 control-label"> CUSTOMS OVERTIME HRS(Loading) </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.customsOvertimeHrsLoading}}
									</div>
									<i></i>
								</div>
							</div>
							
							<div class="form-group col-md-5 col-lg-4">
								<div class="form-group">
									<label class="col-md-5 control-label"> CUSTOMS OVERTIME HRS(Discharge) </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.customsOvertimeHrsDischarge}}
									</div>
									<i></i>
								</div>
							</div>
							
						</fieldset>
					</div>
					
					<!-- ADDED BY SUGAND -->
					
					<div class="col-sm-12" ng-if="departureReport.portCode==='KEMBA'">
						<fieldset ng-disabled="viewDisable">
							
							<div class="form-group col-md-5 col-lg-4">
								<div class="form-group">
									<label class="col-md-5 control-label"> LASHING/UNLASHING EMPTY CONTAINER </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.lashingUnlashingEmptyCont}}
									</div>
									<i></i>
								</div>
							</div>
							
							<div class="form-group col-md-5 col-lg-4">
								<div class="form-group">
									<label class="col-md-5 control-label"> LASHING/UNLASHING FULL CONTAINER </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.lashingUnlashingFullCont}}
									</div>
									<i></i>
								</div>
							</div>
							
						</fieldset>
					</div>
					
					<!-- END -->

					<!-- NEWLY ADDED BY SUNDAR FOR CICT PORT START -->

					<div class="col-sm-12" ng-if="departureReport.portCode==='CICT'">
						<fieldset ng-disabled="viewDisable">

							<div class="form-group col-md-5 col-lg-4">
								<div class="form-group">
									<label class="col-md-5 control-label"> ITT 20 CONTAINER
									</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.itt20Container}}
									</div>
									<i></i>
								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4">
								<div class="form-group">
									<label class="col-md-5 control-label"> ITT 40 CONTAINER
									</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.itt40Container}}
									</div>
									<i></i>
								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4">
								<div class="form-group">
									<label class="col-md-5 control-label"> ITT 45 CONTAINER
									</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.itt45Container}}
									</div>
									<i></i>
								</div>
							</div>

						</fieldset>
					</div>

					<!-- NEWLY ADDED BY SUNDAR FOR CICT PORT END -->
					
					<!-- NEWLY ADDED BY SUNDAR FOR SAGT PORT START --> <!-- (ITT tariff _ JEA) -->

					<div class="col-sm-12"
						ng-if="departureReport.portCode==='SAGT' || departureReport.portCode==='AEJE1' || departureReport.portCode==='AEJE2' || departureReport.portCode==='AEJE3' || departureReport.portCode==='AEJE4'">
						<fieldset ng-disabled="viewDisable">

							<div class="form-group col-md-5 col-lg-4">
								<div class="form-group">
									<label class="col-md-5 control-label"> ITT 20 CONTAINER
									</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.itt20Container}}
									</div>
									<i></i>
								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4">
								<div class="form-group">
									<label class="col-md-5 control-label"> ITT 40 CONTAINER
									</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.itt40Container}}
									</div>
									<i></i>
								</div>
							</div>

						</fieldset>
					</div>
					
					<div class="col-sm-12"
						ng-if="departureReport.portCode==='IMICT'">
						<fieldset ng-disabled="viewDisable">

							<div class="form-group col-md-5 col-lg-4">
								<div class="form-group">
									<label class="col-md-5 control-label"> ITT LADEN 20 CONTAINER
									</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.itt20Container}}
									</div>
									<i></i>
								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4">
								<div class="form-group">
									<label class="col-md-5 control-label"> ITT LADEN 40 CONTAINER
									</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.itt40Container}}
									</div>
									<i></i>
								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4">
								<div class="form-group">
									<label class="col-md-5 control-label"> ITT EMPTY 20 CONTAINER
									</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.ittEmpty20Container}}
									</div>
									<i></i>
								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4">
								<div class="form-group">
									<label class="col-md-5 control-label"> ITT EMPTY 40 CONTAINER
									</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.ittEmpty40Container}}
									</div>
									<i></i>
								</div>
							</div>

						</fieldset>
					</div>

					<!-- NEWLY ADDED BY SUNDAR FOR SAGT PORT END -->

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
				<!--  -->
				<div class="col-sm-12">
					<fieldset ng-disabled="viewDisable">
					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Go Supplied Rate</label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.goSuppliedRate}}</div>
						</div>
						
						<div class="form-group col-md-5 col-lg-4">
 							<label class="col-md-5 control-label">LSMGO Qty</label>
							
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.lsMgoQty}}</div>
 						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">LSMGO Rate</label>
							
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.lsMgoRate}}</div>
						</div>
						
						<!-- 
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">LS FO Qty</label>
							
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.lsFoqty}}</div>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">LS FO Rate</label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.lsFoRate}}</div>
						</div> -->
						
					</fieldset>
				</div>		
				<!--  -->
				<div class="col-sm-12">
					<fieldset ng-disabled="viewDisable">
						<!-- <div class="form-group col-md-5 col-lg-4">
 							<label class="col-md-5 control-label">LSMGO Qty</label>
							
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.lsMgoQty}}</div>
 						</div>
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">LSMGO Rate</label>
							
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.lsMgoRate}}</div>
						</div> -->
						<!-- <div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">HSFO Qty</label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.hsFoQty}}</div>
						</div> -->
						
					</fieldset>
				</div>	
				<!--  -->
				<div class="col-sm-12">
					<fieldset ng-disabled="viewDisable">
						<!-- <div class="form-group col-md-5 col-lg-4">
 							<label class="col-md-5 control-label">HSFO Rate</label>
							
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.hsFoRate}}</div>
 						</div> -->
						
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">VLSFO Qty</label>
							
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.vlsFoQty}}</div>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">VLSFO Rate</label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.vlsFoRate}}</div>
						</div>
						<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.portCode==='TZDAR'">
							<label class="col-md-5 control-label"> NO OF GANGS USED </label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.noOfGangsUsed}}</div>
						</div>
						<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.portCode==='MAAGA'">
							<label class="col-md-5 control-label"> DEPARTURE SPEEDBOAT HRS(QTY) </label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.departureSpeedBoatHrs}}</div>
						</div>
						<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.portCode==='CITPL' || departureReport.portCode==='YEADE'">
							<label class="col-md-5 control-label"> LASHING/UNLASHING </label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.lashingUnlashing}}</div>
						</div>
						<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.portCode==='CNSHA'">
							<label class="col-md-5 control-label"> NM Over 10 Miles </label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.nmOverTenMiles}}</div>
						</div>
						<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.portCode==='CNSHA'">
							<label class="col-md-5 control-label"> Shore Power Usage </label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.shorePowerUsage}}</div>
						</div>
						<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.portCode==='OMSOH'">
							<label class="col-md-5 control-label"> CRANE OT HOURS </label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.craneOtHours}}</div>
						</div>
						<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.portCode==='EGSUZ'">
							<label class="col-md-5 control-label"> SUEZ CANAL TRANSIT CHARGES </label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.suezCanalTransitCharges}}</div>
						</div>
						
						<!------------ ADDED BY JAWAHIR FOR EGSUZ PORT (TT2500044 UPDATED)------------>
						<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.portCode==='EGSUZ'">
							<label class="col-md-5 control-label"> SCNT </label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.scnt}}</div>
						</div>
						<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.portCode==='EGSUZ'">
							<label class="col-md-5 control-label"> SDR RATE </label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.sdrRate}}</div>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<div class="control-label"
								ng-if="departureReport.portCode==='EGSUZ'">
								<label class="col-md-6 control-label"> South Bound Vessel <span style="color: red;">*</span></label>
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
								<label class="col-md-6 control-label"> North Bound Vessel <span style="color: red;">*</span></label>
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
						<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.portCode==='EGSUZ'">
							<label class="col-md-5 control-label"> Tires On Deck </label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.tiresOnDeck}}</div>
						</div>
						
						<!-- ADDED BY JAWAHIR FOR EGYPT PORTS (TT2500064) -->
						
						<div class="form-group col-md-5 col-lg-4">
							<div class="control-label"
								ng-if="berthToBerthShiftingPorts.includes(departureReport.portCode)">
								<label class="col-md-6 control-label"> Berth to Berth Shifting <span style="color: red;">*</span></label>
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
						
						<div class="form-group col-md-5 col-lg-4" ng-if="(departureReport.portCode==='EGPSE' || departureReport.portCode==='EGPSD')">
							<label class="col-md-5 control-label"> MOTOR BOAT USED DAYS </label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.motorBoatUsedDays}}</div>
						</div>
						<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.portCode==='ESVGO'">
							<label class="col-md-5 control-label"> LAST LINE ASHORE </label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.lastLineAshore}}</div>
						</div>
						<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.portCode==='IDJKT'">
							<label class="col-md-5 control-label"> SHIP GARBAGE VOLUME (IN METRIC CUBES) </label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.shipGarbageVolume}}</div>
						</div>
						
						<!--  ADDED BY SUGAND FOR CNTAG PORT -->
						
						<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.portCode==='CNTAG'">
							<label class="col-md-5 control-label">Pilotage River hours</label>
							
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.pilotageRiverHrs}}</div>
						</div>
						<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.portCode==='CNTAG'">
							<label class="col-md-5 control-label">Pilotage Sea hours</label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.pilotageSeaHrs}}</div>
						</div>
						
						<!-- END -->
						
						<!-- NEWLY ADDED BY SUNDAR FOR ESCSP & ESBCN PORT && (Port Tariff update - ESTPN) && (Port tariff - ESBST) --> <!-- JEA _ Port Shifting charge -->

							<div class="form-group col-md-5 col-lg-4">
								<div class="control-label"
									ng-if="departureReport.portCode==='ESCSP' || departureReport.portCode==='ESBCN' || departureReport.portCode==='ESTPN' || 
									departureReport.portCode==='ESBST' || departureReport.portCode==='AEJE1' || departureReport.portCode==='AEJE2' ||
									departureReport.portCode==='AEJE3' || departureReport.portCode==='AEJE4' || departureReport.portCode==='ESAPM'">
									<label class="col-md-5 control-label"> SHIFTING </label>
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
									<label class="col-md-5 control-label"> ADDITIONAL SHIFTING </label>
									<div class="col-md-6 control-label">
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
							
							<!-- NEWLY ADDED BY SUNDAR FOR MYPKG PORT START (PORT TARIFF UPDATION _ MYPKG PORT ( ADDITIONAL TUG USAGE )) -->

							<!-- <div class="form-group col-md-5 col-lg-4">
								<div class="control-label"
									ng-if="departureReport.portCode==='MYPKG'">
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
							</div> -->

							<!-- NEWLY ADDED BY SUNDAR FOR MYPKG PORT END -->
							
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
							
							<!-- NEWLY ADDED BY SUNDAR FOR TURKEY PORTS START [DARDANELLES passage Use - Option in Departure Report -Turkey] --> <!-- Port tariff - TRGEM -->

							<!-- <div class="form-group col-md-5 col-lg-4">
								<div class="control-label"
									ng-if="departureReport.portCode==='TRKMX' || departureReport.portCode==='TRSOC' || departureReport.portCode==='TRDIL' || departureReport.portCode==='TRALI' || departureReport.portCode==='TRAMB' || departureReport.portCode==='TRGEM'">
									<label class="col-md-5 control-label"> DARDANELLES PASSAGE </label>
									<div class="col-md-6 control-label">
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
												<label class="i-checks"> <input type="radio" ng-disabled="viewDisable"
													class="radiobox style-0" ng_model="departureReport.tugOvertime"
													value="YES" name="tugOvertime"> <i></i> yes
												</label>
											</div>
											<div class="radio radio-inline">
												<label class="i-checks"> <input type="radio" ng-disabled="viewDisable"
													class="radiobox style-0" ng_model="departureReport.tugOvertime"
													value="NO" name="tugOvertime"> <i></i> No
												</label>
											</div>
                           </div>
							
							</div>
						</div>
						
					</fieldset>
				</div>	
				<!--  -->
				
				<!--  -->
					
					<!-- ADDED BY SUNDAR FOR YEHOD PORT (PORT TARIFF UPDATION _YEHOD) && (PORT TARIFF - UPDATION) -->

					<div class="col-sm-12" ng-if="departureReport.portCode==='YEHOD'">
						<fieldset>
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label"> LASHING AND
									UNLASHING CONTAINER COUNT ON HOLIDAY </label>
								<div class="col-md-7 padding-top-10">
									{{departureReport.lashingUnlashingContainerCountOnHoliday}}</div>
							</div>
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label"> LASHING AND
									UNLASHING CONTAINER COUNT AFTER MIDNIGHT </label>
								<div class="col-md-7 padding-top-10">
									{{departureReport.lashingUnlashingContainerCountAfterMidNight}}</div>
							</div>
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label"> RE HATCH COVER </label>
								<div class="col-md-7 padding-top-10">
									{{departureReport.reHatchCover}}</div>
							</div>
						</fieldset>
					</div>

					<div class="col-sm-12" ng-if="departureReport.portCode==='YEHOD'">
						<fieldset>
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label"> HATCH COVER MOVES
									DURING THE HOLIDAY </label>
								<div class="col-md-7 padding-top-10">
									{{departureReport.hatchCoverMovesDuringTheHoliday}}</div>
							</div>
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label"> HATCH COVER MOVES
									AFTER MIDNIGHT </label>
								<div class="col-md-7 padding-top-10">
									{{departureReport.hatchCoverMovesAfterMidNight}}</div>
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
								<label class="col-md-5 control-label"> NSD IDLE BERTH </label>
								<div class="col-md-7 padding-top-10">
									{{departureReport.nsdIdleBerthDate}}</div>
							</div>
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label"> NSD IDLE UNBERTH
								</label>
								<div class="col-md-7 padding-top-10">
									{{departureReport.nsdIdleUnberthDate}}</div>
							</div>
						</fieldset>
					</div>

					<!-- NEWLY ADDED BY SUNDAR FOR INCCU PORT END -->
				
				    <!-- NEWLY ADDED BY SUNDAR FOR MAROC & MASOM PORT START [Morocco PORT Tariff] --> <!-- PORT TARIFF _ MAAGA -->

					<div class="col-sm-12">
						<fieldset ng-disabled="viewDisable">

							<div class="form-group col-md-5 col-lg-4"
								ng-if="departureReport.portCode==='MAROC' || departureReport.portCode==='MASOM' || departureReport.portCode==='MAAGA'">
								<label class="col-md-5 control-label">NO OF WATCHMAN</label>

								<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.noOfWatchman}}</div>
							</div>

							<div class="form-group col-md-5 col-lg-4"
								ng-if="departureReport.portCode==='MAROC' || departureReport.portCode==='MASOM' || departureReport.portCode==='MAAGA'">
								<label class="col-md-5 control-label">NO OF SHIFT</label>
								<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.noOfShift}}</div>
							</div>

						</fieldset>
					</div>

					<!-- END -->

					<div class="col-sm-12">
						<fieldset ng-disabled="viewDisable">
						
							<!-- NEWLY ADDED BY SUNDAR FOR ITVDL PORT START [Port Tariff update - ITVDL] -->

							<div class="form-group col-md-5 col-lg-4">
								<div class="control-label"
									ng-if="departureReport.portCode==='ITVDL'">
									<label class="col-md-5 control-label"> TUG SERVICE
										WITHOUT SHIP AID </label>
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
									<label class="col-md-5 control-label"> TUG
										PUSHING/MANOEUVRING </label>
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
					
					<!-- ADDED BY SUNDAR FOR INCCU PORT START [INCCU - Report update] [United Shipping Agency Jan-25 MSA]-->

					<div class="col-sm-12">
						<fieldset ng-disabled="viewDisable">
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label"> Pilotage Hrs </label> <label
									class="col-md-7 control-label text-left">{{departureReport.pilotHrs}}</label>
							</div>
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label"> Mooring Boat
									hours </label> <label class="col-md-7 control-label text-left">{{departureReport.moorBoattHrs}}</label>
							</div>
						</fieldset>
					</div>

					<!-- END -->

					<!--  -->
				<div class="col-sm-12">
					<fieldset ng-disabled="viewDisable">
					
					
					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> No.of Tugs </label>
							<label
								class="col-md-7 control-label text-left">{{departureReport.noOfTugsForSailing}}</label>
						</div>
						
						<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.port.indexOf('SOBBO') > -1 ">
						<div class="control-label">
							<label class="col-md-5 control-label"> On Deck 
							 <span style="color: red;">*</span>
							</label>
								<label
								class="col-md-7 control-label text-left">{{departureReport.onDeck}}</label>
							</div>
						</div>
						<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.port.indexOf('SOBBO') > -1 ">
						<div class="control-label">
							<label class="col-md-5 control-label"> Under Deck 
							 <span style="color: red;">*</span>
							</label>
								<label
								class="col-md-7 control-label text-left">{{departureReport.underDeck}}</label>
							</div>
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
						 
						
						
						<div class="form-group col-md-5 col-lg-4">
						<div class="control-label" ng-if="tuesCheck">
							<label class="col-md-5 control-label"> Light Dues(is Applicable) </label>
						
						<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.tuesCheck}}</div>
						</div>
						</div>
						
						
						
						<div class="form-group col-md-5 col-lg-4 padding-top-10">
							<label class="col-md-5 control-label"> Total Tug-UnBerthing Time </label>
							<label
							
								class="col-md-7 control-label text-left">{{departureReport.totalUnBerthingTime}}</label>
						</div>
						
						
						
						<div class="form-group col-md-5 col-lg-4">
						<div class="control-label" ng-if="departureReport.portCode==='CNSHA' || departureReport.portCode==='CNNGB' || departureReport.portCode==='CNDCB'
						|| departureReport.portCode==='CNTAO' || departureReport.portCode==='CNXMN' || departureReport.portCode==='CNTSN' || departureReport.portCode==='CNHUA'
						 || departureReport.portCode==='CNSHK' || departureReport.portCode==='CNTAG' || departureReport.portCode==='CNNSA'">
							<label class="col-md-5 control-label"> Tonnage Dues(is Applicable) </label>
						
						<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.tonnageDues}}</div>
						</div>
						</div>
						
						
						<div class="form-group col-md-5 col-lg-4">
						<div class="control-label" ng-if="departureReport.portCode==='CNSHA' || departureReport.portCode==='CNNGB' || departureReport.portCode==='CNDCB'
						|| departureReport.portCode==='CNTAO' || departureReport.portCode==='CNXMN'">
							<label class="col-md-5 control-label"> Holiday </label>
						
						<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.holiday}}</div>
						</div>
						</div>
						
						<div class="form-group col-md-5 col-lg-4 padding-top-10" ng-if="departureReport.port.indexOf('KWSWK') > -1  || departureReport.port.indexOf('KWKWI') > -1 || departureReport.port.indexOf('KWSAA') > -1  ">
							<label class="col-md-5 control-label"> Number Of Berth </label>
							<label
								class="col-md-7 control-label text-left">{{departureReport.numOfBerth}}</label>
						</div>
						
						
						<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.port.indexOf('KRPUS') > -1 || departureReport.port.indexOf('KRKAN') > -1">
							<label class="col-md-5 control-label" >
								Tug-1-hp : </label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.tug1hp}}</div>
						</div>
						
						<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.port.indexOf('KRPUS') > -1 || departureReport.port.indexOf('KRKAN') > -1">
							<label class="col-md-5 control-label" >
								Tug-2-hp : </label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.tug2hp}}</div>
						</div>
						
						<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.port.indexOf('KRPUS') > -1 || departureReport.port.indexOf('KRKAN') > -1">
							<label class="col-md-5 control-label" >
								Tug-3-hp : </label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.tug3hp}}</div>
						</div>
						
						<div class="form-group col-md-5 col-lg-4" ng-if="departureReport.port.indexOf('KRPUS') > -1 || departureReport.port.indexOf('KRKAN') > -1">
							<label class="col-md-5 control-label" >
								Tug-4-hp : </label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.tug4hp}}</div>
						</div>
							<div class="form-group col-md-5 col-lg-4"
							ng-if="departureReport.port.indexOf('KRPUS') > -1 || departureReport.port.indexOf('KRKAN') > -1">
							<label class="col-md-5 control-label" >
								No of Tractors : </label>
							<div class="col-md-5 control-label" style="text-align: left;">{{departureReport.noofTractor}}</div>
						</div>
						
						
						<div class="col-sm-12 control-label">
 		Note: To Calculate Total Tug-UnBerthing Time, Each Tug mins is rounded-off to 15 mins
		</div>
					</fieldset>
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
										<!-- 1. Bunker Supply -->
										<tr>
											<td class="text-center" style="vertical-align: middle;">Bunker Supply</td>
											<td class="text-center">{{departureReport.bunkerSupplyFoQty}}</td>
											<td class="text-center">{{departureReport.bunkerSupplyDate}}</td>
											<td class="text-center">{{departureReport.bunkerSupplyDoQty}}</td>
										<!-- 	<td class="text-center">{{departureReport.bunkerSupplyDoDate}}</td> -->
										</tr>
										<!-- 2. Vessel Ready for Sailing -->
										<tr>
											<td class="text-center" style="vertical-align: middle;">Vessel Ready for Sailing</td>
											<td class="text-center">{{departureReport.vesselReadyForSailFoQty}}</td>
											<td class="text-center">{{departureReport.vesselReadyForSail}}</td>
											<td class="text-center">{{departureReport.vesselReadyForSailDoQty}}</td>
										<!-- 	<td class="text-center">{{departureReport.vesselReadyForSailDoDate}}</td> -->
										</tr>
										<!-- 3. Pilot on Board for Sailing -->
										<tr>
											<td class="text-center" style="vertical-align: middle;">Pilot on Board for Sailing</td>
											<td class="text-center">{{departureReport.pobForSailingFoQty}}</td>
											<td class="text-center">{{departureReport.pobForSailing}}</td>
											<td class="text-center">{{departureReport.pobForSailingDoQty}}</td>
											<!-- <td class="text-center">{{departureReport.pobForSailingDoDate}}</td> -->
										</tr>
										<!-- 4. Vessel unberthed -->
										<tr>
											<td class="text-center" style="vertical-align: middle;">Vessel unberthed</td>
											<td class="text-center">{{departureReport.vesselUnberthedFoQty}}</td>
											<td class="text-center">{{departureReport.vesselUnberthed}}</td>
											<td class="text-center">{{departureReport.vesselUnberthedDoQty}}</td>
										<!-- 	<td class="text-center">{{departureReport.vesselUnberthedDoDate}}</td> -->
										</tr>
										<!-- 5. BOSP -->
										<tr>
											<td class="text-center" style="vertical-align: middle;">BOSP</td>
											<td class="text-center">{{departureReport.bospFoQty}}</td>
											<td class="text-center">{{departureReport.bospDate}}</td>
											<td class="text-center">{{departureReport.bospDoQty}}</td>
											<!-- <td class="text-center">{{departureReport.bospDoDate}}</td> -->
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

		
					

						<!-- NEWLY ADDED - ADDITIONAL TUG USAGE -->	
				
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
											ng_model="departureReport.additionalTugUsed" value="YES"
											name="additionalTugUsed" disabled> <i></i> yes
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="departureReport.additionalTugUsed" value="NO"
											name="additionalTugUsed" disabled> <i></i> No
										</label>
									</div>
								</div>

							</div>
						</div>

						<div class="col-sm-12"
							ng-if="departureReport.additionalTugUsed == 'YES'"
							style="padding-bottom: 2%;">
							<div class="panel-body"
								style="color: crimson; background-color: snow; border-block-color: black;">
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
												<td class="text-center"><input type="number" style="text-align: center;"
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
												<td class="text-center"><input type="number" style="text-align: center;"
													class="form-control input-sm"
													ng-model="tugsMand.bowThrustUsed"
													value="{{tugsMand.bowThrustUsed}}" ng-disabled="true"></td>
												<td class="text-center">
													<!-- <input type="text" class="form-control input-sm" ng-model="tugsMand.mandRemarks" value="{{tugsMand.mandRemarks}}"> -->
													<textarea class="form-control input-sm" rows="2" cols="105" style="text-align: center;"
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
					
				<!-- <div class="col-sm-12">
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
									<tbody>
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
									</tbody>
								</table>
							</div>
						</div>
					</div>
				</div> -->
				
				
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
							<label class="col-md-2 control-label" style="width: 20%">Other Remarks</label>
							<div class="col-md-9 control-label" style="width: 76%;resize: vertical;">
									{{departureReport.remarks}}
							</div>
						</div>
						
						<div class="form-group col-md-5 col-lg-8">
							<label class="col-md-2 control-label" style="width: 20%">Operational delay Remarks</label>
							<div class="col-md-9 control-label" style="width: 76%;resize: vertical;">
									{{departureReport.opremarks}}
							</div>
						</div>
						
						<div class="form-group col-md-5 col-lg-8">
							<label class="col-md-2 control-label" style="width: 20%">>SailedDelay Remarks</label>
							<div class="col-md-9 control-label" style="width: 76%;resize: vertical;">
									{{departureReport.sdremarks}}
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
								<!-- <th colspan=1 class="width_10 text-center">Upload</th> -->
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
															ng-change="calculate(row)" id="currency" name="currency">	
												</td>
												
												<td><input class="form-control input-sm text-right" type="text"
									ng-model="row.exChange" id="ExChance{{$index}}"  step="0.01" ng-change="cal(row)" 
									name="ExChance{{$index}}"  step="0.01" friendly-name="{{ 'Row' + $index + '(ExChance)'}}">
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
								<!-- <td class="width_12">
									<div class="form-group">
								<div class="col-md-9" style="border: 0px solid red">
									<input type="file" class="form-control btn-primary"
										class="form-control input-sm" name="excelfile"
										onchange="angular.element(this).scope().uploadFile(this)" />
								</div>
								<div class="col-md-1" style = "margin-left: -30px;">
									<button class="btn btn-primary" type="button"
										ng-click="addFile(trIndex)">Add</button>
								</div>
							</div>
							</td> -->
							<td>
							<div ng-repeat="(tIndex, filelist) in row.files">
										<a id="tbnewExport{{tIndex}}" style="display: block"
											href="miscFile/{{filelist.departureId}}/{{filelist.departureDetailId}}/{{filelist.description}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a> {{tIndex+1}} ) <a
											ng-click="downloadNewFile(tIndex)" style="color: green">
											{{filelist.filename}}</a>
										<!-- <button class="btn btn-default input-sm" type="button"
											ng-click="deleteuploadfiles(row.files,filelist.filename,tIndex,trIndex)"
											data-toggle="tooltip" title="Delete ">
											<i class="fa fa-trash"></i>
										</button> -->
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

					<!-- <div class="padding-right-5">
						<div class="col-md-4">
							<button ng-click="addRow(departureReport.miscelList)" class="btn btn-sm btn-info"
								tooltip="Add Row" ng-disabled="" type="button">
								<i class="fa fa-plus"></i>
							</button>
							<button ng-click="removeRow(departureReport.miscelList)" class="btn btn-sm btn-danger"
								type="button" tooltip="Delete">
								<i class="fa  fa-trash-o"></i>
							</button>
						</div> -->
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
					<!-- </div> -->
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
			</form>
		</div>
		
	</div>
</div>
