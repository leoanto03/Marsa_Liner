<style>
/*  table.dataTable thead .sorting:after { 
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
} */
.toggleBlock-currsor {
	cursor: pointer;
}

#otherBlock table>tbody>tr>td {
	padding: 2px !important;
}

.ngdialog-overlay {
	
}

.ngdialog.ngdialog-theme-plain .ngdialog-content {
	max-width: 100%;
	width: 75%;
	position: absolute;
	top: 20%;
	left: 7%;
	margin: 0 auto;
}

.bootstrap-datetimepicker-widget {
	z-index: 10000 !important;
}
</style>

<%-- <div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body form-horizontal">
			<form name="arrivalReportForm" method="post" class="form-horizontal"
				novalidate>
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
							<label class="col-md-5 control-label"> Window Start time
								 
								</label>
								<div class="col-md-7 control-label">
										<ng-bs3-datepicker data-ng-model="arrivalReport.wfm" date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm"
         name="harbourDate" 
         data-ng-change="checkDateFormat(arrivalReport.wfm)" id="wfm"/>
									</div>
						</div>
						</fieldset>
					</div>
					<div class="col-sm-12">
						<fieldset>
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label"> Vessel Arrived
									Outer Harbour(EOSP) ON <span style="color: red;">*</span>
								</label>
								<div class="col-md-7 control-label">
									<ng-bs3-datepicker data-ng-model="arrivalReport.harbourDate"
										date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm"
										name="harbourDate"
										data-ng-change="checkDateFormat(arrivalReport.harbourDate)"
										id="harbour_date" />
								</div>
							</div>
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label"> Vessel Arrived
									Pilot Station ON <span style="color: red;">*</span>
								</label>
								<div class="col-md-7 control-label">
									<ng-bs3-datepicker
										data-ng-model="arrivalReport.pilotStationDate"
										date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm"
										name="pilotStationDate" id="vsl_arrd_pilot_date" />
								</div>
							</div>
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label"> Anchored ON <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-7 control-label">
									<ng-bs3-datepicker data-ng-model="arrivalReport.anchoredDate"
										date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm"
										name="anchoredDate" id="anchored_date" />
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12">
						<fieldset>
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label"> Anchor Aweigh <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-7 control-label">
									<ng-bs3-datepicker
										data-ng-model="arrivalReport.anchoredAwayDate"
										date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm"
										name="anchoredAwayDate" id="anchored_aweigh" />
								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label"> Pilot On Board ON
									<span style="color: red;">*</span>
								</label>
								<div class="col-md-7 control-label">
									<ng-bs3-datepicker
										data-ng-model="arrivalReport.pilotOnBoardDate"
										date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm"
										name="pilotOnBoardDate" id="pil_board_on" />
								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label"> Pilot Away/FWE </label>
								<div class="col-md-7 control-label">
									<ng-bs3-datepicker data-ng-model="arrivalReport.pilotAway"
										date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm"
										name="pilotAway" id="pilot_away" />
								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-12">
						<fieldset>

							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label"> Berthed ON <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-7 control-label">
									<ng-bs3-datepicker data-ng-model="arrivalReport.birthedOnDate"
										date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm"
										name="birthedOnDate" id="berthed_on" />
								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label">Berth Number <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-3 control-label">
									<!-- <select class="form-control input-sm" name="birthNo" ng-model="arrivalReport.birthNo"  ng-options="hrs as hrs for hrs in berthNumberList">
										<option value="">--Select--</option>
									</select> -->
									<input type="text" class="form-control input-sm" name="birthNo"
										validation="required" friendly-name="Berth Number"
										ng-model="arrivalReport.birthNo"
										value="{{arrivalReport.birthNo}}">
								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label">Arrival Draft FWD
									<span style="color: red;">*</span>
								</label>
								<div class="col-md-7 control-label">
									<input type="text" class="form-control input-sm"
										ng-model="arrivalReport.forward" name="dftFwd"
										form-name="arrivalReportForm" validation="required|numeric"
										friendly-name="Arrival Draft FWD"
										value="{{arrivalReport.forward}}">
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12">
						<fieldset>
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label">Arrival Draft AFT
									<span style="color: red;">*</span>
								</label>
								<div class="col-md-7 control-label">
									<input type="text" class="form-control input-sm" name="dftAft"
										validation="required|numeric"
										friendly-name="Arrival Draft AFT"
										ng-model="arrivalReport.after" value="{{arrivalReport.after}}">
								</div>
							</div>
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label"> Expected Time of
									Departure <span style="color: red;">*</span>
								</label>
								<div class="col-md-7 control-label">
									<ng-bs3-datepicker
										data-ng-model="arrivalReport.expectDepartDate"
										date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm"
										name="expectDepartDate" id="etd_date" />
								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4 padding-top-10">
								<label class="col-md-5 control-label"> Berthing Delay <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-3">
									<select class="form-control input-sm" name="berthingDelayHour"
										ng-model="arrivalReport.berthingDelayHour"
										ng-options="hrs as hrs for hrs in hourList"
										friendly-name="Berthing Delay Hour" validation="required">
										<option value="">--Select--</option>
									</select><span>&nbsp;&nbsp;Hour</span>
								</div>
								<div class="col-md-3">
									<select class="form-control input-sm" name="berthingDelayMin"
										ng-model="arrivalReport.berthingDelayMin"
										ng-options="min as min for min in minuteList"
										friendly-name="Berthing Delay Minute" validation="required">
										<option value="">--Select--</option>
									</select><span>&nbsp;&nbsp;Mins</span>
								</div>
							</div>
							
							
							
							

						</fieldset>
					</div>

					<div class="col-sm-12" ng-if="arrivalReport.portCode==='THLCH'">
						<fieldset>
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label">Diesel Price <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-7 control-label">
									<input type='text' class="form-control input-sm" maxlength="10"
										ng-model="arrivalReport.dieselPrice" name="dieselPrice"
										friendly-name="Diesel Price" />
								</div>
							</div>
						</fieldset>
					</div>

					<!-- ADDED BY SUNDAR FOR ESVGO PORT (FLA & LLA - Spain Port) -->

					<div class="form-group col-md-5 col-lg-4"
						ng-if="arrivalReport.portCode==='ESVGO'">
						<label class="col-md-5 control-label"> FIRST LINE ASHORE <span
							style="color: red;">*</span>
						</label>
						<div class="col-md-7 control-label">
							<ng-bs3-datepicker data-ng-model="arrivalReport.firstLineAshore"
								date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm"
								name="firstLineAshore" id="first_line_ashore" />
						</div>
					</div>

					<!-- END -->
							
					<!-- ADDED BY SUNDAR FOR MAAGA PORT (PORT TARIFF _ MAAGA) -->

					<div class="form-group col-md-5 col-lg-4"
						ng-if=" arrivalReport.portCode==='MAAGA' ">
						<div class="control-label">
							<label class="col-md-5 control-label"> ARRIVAL
								SPEEDBOAT HRS(QTY) <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type='number' class="form-control input-sm"
									maxlength="10"
									ng-model="arrivalReport.arrivalSpeedBoatHrs"
									name="arrivalSpeedBoatHrs"
									friendly-name="Arrival SpeedBoat Hrs(Qty)" />
							</div>
						</div>
					</div>

							<!-- END -->

					<!-- ADDED BY SUNDAR FOR INCCU PORT (INCCU - Report update) -- (PORT TARIFF NEW Request - INCCU - TT2500045) -->

					<div class="form-group col-md-5 col-lg-4"
						ng-if="arrivalReport.portCode==='INCCU'">
						<label class="col-md-5 control-label"> NSD IDLE BERTH <span
							style="color: red;">*</span>
						</label>
						<div class="col-md-7 control-label">
							<ng-bs3-datepicker data-ng-model="arrivalReport.nsdIdleBerthDate"
								date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm"
								name="nsdIdleBerthDate" id="nsd_berth_date" />
						</div>
					</div>
					<div class="form-group col-md-5 col-lg-4"
						ng-if="arrivalReport.portCode==='INCCU'">
						<label class="col-md-5 control-label"> NSD IDLE UNBERTH <span
							style="color: red;">*</span>
						</label>
						<div class="col-md-7 control-label">
							<ng-bs3-datepicker
								data-ng-model="arrivalReport.nsdIdleUnberthDate"
								date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm"
								name="nsdIdleUnberthDate" id="nsd_unberth_date" />
						</div>
					</div>
					<div class="form-group col-md-5 col-lg-4">
						<div class="control-label"
							ng-if="arrivalReport.portCode==='INCCU'">
							<label class="col-md-6 control-label"> NEAPING PRIORITY <span
								style="color: red;">*</span>
							</label>
							<div class="col-md-5 control-label">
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

					<!-- END -->

					<div class="col-sm-12">
						<fieldset>
							<div class="form-group col-md-5 col-lg-4 padding-top-10">
								<label class="col-md-5 control-label"> Tug-1 </label>
								<div class="col-md-3">
									<select class="form-control input-sm" name="tug1Hour"
										ng-model="arrivalReport.tug1Hour"
										ng-options="hrs as hrs for hrs in hourList">
										<option value="">--Select--</option>
									</select><span>&nbsp;&nbsp;Hour</span>
								</div>
								<div class="col-md-3">
									<select class="form-control input-sm" name="tug1Min"
										ng-model="arrivalReport.tug1Min"
										ng-options="min as min for min in minuteList">
										<option value="">--Select--</option>
									</select><span>&nbsp;&nbsp;Mins</span>
								</div>
							</div>
							<div class="form-group col-md-5 col-lg-4 padding-top-10">
								<label class="col-md-5 control-label"> Tug-2 </label>
								<div class="col-md-3">
									<select class="form-control input-sm" name="tug2Hour"
										ng-model="arrivalReport.tug2Hour"
										ng-options="hrs as hrs for hrs in hourList">
										<option value="">--Select--</option>
									</select><span>&nbsp;&nbsp;Hour</span>
								</div>
								<div class="col-md-3">
									<select class="form-control input-sm" name="tug2Min"
										ng-model="arrivalReport.tug2Min"
										ng-options="min as min for min in minuteList">
										<option value="">--Select--</option>
									</select><span>&nbsp;&nbsp;Mins</span>
								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4 padding-top-10">
								<label class="col-md-5 control-label"> Tug-3 </label>
								<div class="col-md-3">
									<select class="form-control input-sm" name="tug3Hour"
										ng-model="arrivalReport.tug3Hour"
										ng-options="hrs as hrs for hrs in hourList">
										<option value="">--Select--</option>
									</select><span>&nbsp;&nbsp;Hour</span>
								</div>
								<div class="col-md-3">
									<select class="form-control input-sm" name="tug3Min"
										ng-model="arrivalReport.tug3Min"
										ng-options="min as min for min in minuteList">
										<option value="">--Select--</option>
									</select><span>&nbsp;&nbsp;Mins</span>
								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4 padding-top-10">
								<label class="col-md-5 control-label"> Tug-4 </label>
								<div class="col-md-3">
									<select class="form-control input-sm" name="tug4Hour"
										ng-model="arrivalReport.tug4Hour"
										ng-options="hrs as hrs for hrs in hourList">
										<option value="">--Select--</option>
									</select><span>&nbsp;&nbsp;Hour</span>
								</div>
								<div class="col-md-3">
									<select class="form-control input-sm" name="tug4Min"
										ng-model="arrivalReport.tug4Min"
										ng-options="min as min for min in minuteList">
										<option value="">--Select--</option>
									</select><span>&nbsp;&nbsp;Mins</span>
								</div>
							</div>
							
							<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Window duration
							 <span style="color: red;"> </span>
							</label>
						<div class="col-md-3 control-label">
								
								<input type="text" class="form-control input-sm"
								name="wdu"
									
									ng-model="arrivalReport.wdu" value="{{arrivalReport.wdu}}">
							</div>
							</div>

							<div class="form-group col-md-5 col-lg-4" ng-if="arrivalReport.port.indexOf('KRPUS') > -1 || arrivalReport.port.indexOf('KRKAN') > -1">
							<label class="col-md-5 control-label">Tug1Hp
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="arrivalReport.tug1hp"
									name="dftFwd" form-name = "arrivalReportForm"
									validation="required|numeric" 
									value="{{arrivalReport.tug1hp}}">
							</div>
						</div>
							<div class="form-group col-md-5 col-lg-4" ng-if="arrivalReport.port.indexOf('KRPUS') > -1  || arrivalReport.port.indexOf('KRKAN') > -1">
							<label class="col-md-5 control-label">Tug2Hp
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="arrivalReport.tug2hp"
									name="dftFwd" form-name = "arrivalReportForm"
									validation="required|numeric"
									value="{{arrivalReport.tug2hp}}">
							</div>
						</div>
							<div class="form-group col-md-5 col-lg-4" ng-if="arrivalReport.port.indexOf('KRPUS') > -1  || arrivalReport.port.indexOf('KRKAN') > -1">
							<label class="col-md-5 control-label">Tug3Hp
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="arrivalReport.tug3hp"
									name="dftFwd" form-name = "arrivalReportForm"
									validation="required|numeric" 
									value="{{arrivalReport.tug3hp}}">
							</div>
						</div>
						
							<div class="form-group col-md-5 col-lg-4" ng-if="arrivalReport.port.indexOf('KRPUS') > -1  || arrivalReport.port.indexOf('KRKAN') > -1">
							<label class="col-md-5 control-label">Tug4Hp
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="arrivalReport.tug4hp"
									name="dftFwd" form-name = "arrivalReportForm"
									validation="required|numeric"
									value="{{arrivalReport.tug4hp}}">
							</div>
						</div>
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label"> Berth/Delay/Shift remarks </label>

								<div class="col-md-7">
									<textarea rows="3" cols="20" ng-model="arrivalReport.comments"
										class="form-control input-sm"></textarea>
								</div>
							</div>
							
							<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Window moves
							 <span style="color: red;"> </span>
							</label>
							<div class="col-md-3 control-label">
								
								<input type="text" class="form-control input-sm"
								name="wmv"
									
									ng-model="arrivalReport.wmv" value="{{arrivalReport.wmv}}">
							</div>
						
						</div>

						<!-- ADDED BY JAWAHIR FOR ESTTI PORT (TT2500023) -->

						<div class="form-group col-md-5 col-lg-4"
							ng-if="arrivalReport.portCode==='ESTTI'">
							<label class="col-md-5 control-label"> No of Ropes Used <span
								style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm" placeholder="0" ng-pattern-restrict="^\d+(?:\.\d{0,3})?$"
									name="numberOfRopesUsed" ng-model="arrivalReport.numberOfRopesUsed" >
							</div>
						</div>
						
						<!-- ADDED BY JAWAHIR FOR MYPKG PORT (TT2500034) -->

						<!-- <div class="form-group col-md-5 col-lg-4">
							<div class="control-label"
								ng-if="arrivalReport.portCode==='MYPKG'">
								<label class="col-md-6 control-label"> ADDITIONAL TUG
									USED <span style="color: red;">*</span>
								</label>
								<div class="col-md-5 control-label">
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="arrivalReport.additionalTugUsed" value="YES"
											name="additionalTugUsed"> <i></i> yes
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="arrivalReport.additionalTugUsed" value="NO"
											name="additionalTugUsed"> <i></i> No
										</label>
									</div>
								</div>

							</div>
						</div> -->

						<!-- END -->		
							<div class="form-group col-md-5 col-lg-4" >
						<div class="control-label" ng-if="arrivalReport.port.indexOf('EGSOK') > -1" >
							<label class="col-md-5 control-label"> Tug Usage Overtime
							
							</label>
							<div class="col-md-6 control-label">
							<div class="radio radio-inline">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0" ng_model="arrivalReport.tugOvertime"
													value="YES" name="tugOvertime"> <i></i> yes
												</label>
											</div>
											<div class="radio radio-inline">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0" ng_model="arrivalReport.tugOvertime"
													value="NO" name="tugOvertime"> <i></i> No
												</label>
											</div>
                           </div>
							
							</div>
						</div>
							
							
							
							<div class="form-group col-md-5 col-lg-4" >
						<div class="control-label" ng-if="arrivalReport.portCode==='CNSHA' || arrivalReport.portCode==='CNNGB' || arrivalReport.portCode==='CNDCB'
						|| arrivalReport.portCode==='CNTAO' || arrivalReport.portCode==='CNXMN'">
							<label class="col-md-6 control-label"> Holiday
							
							</label>
							<div class="col-md-5 control-label">
							<div class="radio radio-inline">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0" ng_model="arrivalReport.holiday"
													value="YES" name="holiday"> <i></i> yes
												</label>
											</div>
											<div class="radio radio-inline">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0" ng_model="arrivalReport.holiday"
													value="NO" name="holiday"> <i></i> No
												</label>
											</div>
</div>
							
							
							
							
							</div>
						</div>
						

						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Reason <span style="color: red;">*</span></label>

							<div class="col-md-7">
								<textarea rows="3" cols="20" ng-model="arrivalReport.reason"
									class="form-control input-sm"></textarea>
							</div>
						</div>

							<!-- 						<div class="form-group col-md-5 col-lg-4"> -->
							<!-- 						<div class="control-label"> -->
							<!-- 							<label class="col-md-5 control-label"> Pilotage Hrs  -->
							<!-- 							 <span style="color: red;"></span> -->
							<!-- 							</label> -->
							<!-- 							<div class="col-md-7 control-label"> -->
							<!-- <!-- 								<div class='input-group date'> -->
							<!-- 									<input type='text' class="form-control input-sm" maxlength="5" -->
							<!-- 											ng-model="arrivalReport.pilotHrs" tabindex="33" -->
							<!-- 											name="pilotageHrs" validation="numeric" -->
							<!-- 											friendly-name="Pilotage Hrs" /> -->
							<!-- <!-- 								</div> -->
							<!-- 							</div> -->
							<!-- 							</div> -->
							<!-- 						</div> -->

							<!-- NEWLY ADDED - ADDITIONAL TUG USAGE -->
							<div class="col-sm-12">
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
													name="additionalTugUsed"> <i></i> yes
												</label>
											</div>
											<div class="radio radio-inline">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0"
													ng_model="arrivalReport.additionalTugUsed" value="NO"
													name="additionalTugUsed"> <i></i> No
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
															value="{{tugsMand.mandTugsUsed}}"></td>
														<td class="text-center"><label class="i-checks">
																<input type="radio" class="radiobox style-0"
																ng_model="tugsMand.isBowThrustOpr" value="Y"
																name="isBowThrustOpr"> <i></i> Yes
														</label> <label class="i-checks"> <input type="radio"
																class="radiobox style-0"
																ng_model="tugsMand.isBowThrustOpr" value="N"
																name="isBowThrustOpr"> <i></i> No
														</label></td>
														<td class="text-center"><input type="number"
															class="form-control input-sm"
															ng-model="tugsMand.bowThrustUsed"
															value="{{tugsMand.bowThrustUsed}}"></td>
														<td class="text-center">
															<!-- <input type="text" class="form-control input-sm" ng-model="tugsMand.mandRemarks" value="{{tugsMand.mandRemarks}}"> -->
															<textarea class="form-control input-sm" rows="2"
																cols="105" ng-model="tugsMand.mandRemarks"
																value="{{tugsMand.mandRemarks}}" /></textarea>
														</td>
													</tr>
													<!-- </tbody> -->
												</table>
											</div>
										</div>
									</div>
								</div>
							</div>

							<br> <br>
							<!-- NEWLY ADDED - ADDITIONAL TUG USAGE END -->

						</fieldset>
					</div>



					<div class="col-sm-12">
						<div class="panel-body">
							<div class="widget-body no-padding ">
								<div class="table-responsive ">
									<table class="table b-t b-light dataTable no-footer">
										<thead class="dataTables-Main-Head">
											<tr>
												<th class="width_30 text-center">Bunker</th>
												<th class="text-center"
													ng-repeat="bunkerType in bunkerTypeList track by $index">{{bunkerType.bunkerDescription}}</th>
											</tr>
										</thead>
										<tbody>
											<tr>
												<td class="width_30 text-center">ROB</td>
												<td class="text-center"
													ng-repeat="bunkerType in bunkerTypeList track by $index">
													<input type="text" class="form-control input-sm"
													ng-model="bunkerType.quantityRate"
													value="{{bunkerType.quantityRate}}">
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
									<table class="table b-t b-light dataTable no-footer">
										<thead class="dataTables-Main-Head">
											<tr>
												<th class="width_30 text-center">Containers</th>
												<th class="width_30 text-center">Total20
												</td>
												<th class="width_30 text-center">Total40
												</td>
											</tr>
										</thead>
										<tbody>
											<tr>
												<td class="width_30 text-center">Containers To Be
													Discharged</td>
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
						<button ng-model="add" id="add" class="btn btn-success"
							ng-if="!isEdit" ng-disabled="saveClick" class="btn btn-success"
							ng-click="checkArriavalExists(arrivalReportForm);">
							<i class="fa fa-plus"></i> Save
						</button>
						<button class="btn btn-success" id="update" ng-if="isEdit"
							type="button" ng-click="submit(arrivalReportForm)"
							ng-disabled="saveClick">
							<i class="fa fa-save"></i> Submit
						</button>
						<button class="btn btn-danger" type="reset"
							class="btn btn-success" ng-click="cancel()">
							<i class="fa fa-arrow-left"></i> Back
						</button>
					</div>
				</div>
			</form>
		</div>
	</div>
</div> --%>


<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body form-horizontal">
			<form name="arrivalReportForm" method="post" class="form-horizontal"
				novalidate>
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
							<label class="col-md-5 control-label"> Window Start time
								 
								</label>
								<div class="col-md-7 control-label">
										<ng-bs3-datepicker data-ng-model="arrivalReport.wfm" date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm"
         name="harbourDate" 
         data-ng-change="checkDateFormat(arrivalReport.wfm)" id="wfm"/>
									</div>
						</div>
						</fieldset>
					</div>
					
					<!-- ========================================== -->
					<!-- START: COMMENTED OUT OLD 7 FIELDS (MAIN FORM) -->
					<!-- ========================================== -->
					<!--
					<div class="col-sm-12">
						<fieldset>
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label"> Vessel Arrived
									Outer Harbour(EOSP) ON <span style="color: red;">*</span>
								</label>
								<div class="col-md-7 control-label">
									<ng-bs3-datepicker data-ng-model="arrivalReport.harbourDate"
										date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm"
										name="harbourDate"
										data-ng-change="checkDateFormat(arrivalReport.harbourDate)"
										id="harbour_date" />
								</div>
							</div>
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label"> Vessel Arrived
									Pilot Station ON <span style="color: red;">*</span>
								</label>
								<div class="col-md-7 control-label">
									<ng-bs3-datepicker
										data-ng-model="arrivalReport.pilotStationDate"
										date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm"
										name="pilotStationDate" id="vsl_arrd_pilot_date" />
								</div>
							</div>
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label"> Anchored ON <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-7 control-label">
									<ng-bs3-datepicker data-ng-model="arrivalReport.anchoredDate"
										date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm"
										name="anchoredDate" id="anchored_date" />
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12">
						<fieldset>
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label"> Anchor Aweigh <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-7 control-label">
									<ng-bs3-datepicker
										data-ng-model="arrivalReport.anchoredAwayDate"
										date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm"
										name="anchoredAwayDate" id="anchored_aweigh" />
								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label"> Pilot On Board ON
									<span style="color: red;">*</span>
								</label>
								<div class="col-md-7 control-label">
									<ng-bs3-datepicker
										data-ng-model="arrivalReport.pilotOnBoardDate"
										date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm"
										name="pilotOnBoardDate" id="pil_board_on" />
								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label"> Pilot Away/FWE </label>
								<div class="col-md-7 control-label">
									<ng-bs3-datepicker data-ng-model="arrivalReport.pilotAway"
										date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm"
										name="pilotAway" id="pilot_away" />
								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-12">
						<fieldset>

							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label"> Berthed ON <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-7 control-label">
									<ng-bs3-datepicker data-ng-model="arrivalReport.birthedOnDate"
										date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm"
										name="birthedOnDate" id="berthed_on" />
								</div>
							</div>
					-->
					<!-- ========================================== -->
					<!-- END: COMMENTED OUT OLD 7 FIELDS (MAIN FORM) -->
					<!-- ========================================== -->

					<div class="col-sm-12">
						<fieldset>
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label">Berth Number <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-3 control-label">
									<!-- <select class="form-control input-sm" name="birthNo" ng-model="arrivalReport.birthNo"  ng-options="hrs as hrs for hrs in berthNumberList">
										<option value="">--Select--</option>
									</select> -->
									<input type="text" class="form-control input-sm" name="birthNo"
										validation="required" friendly-name="Berth Number"
										ng-model="arrivalReport.birthNo"
										value="{{arrivalReport.birthNo}}">
								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label">Arrival Draft FWD
									<span style="color: red;">*</span>
								</label>
								<div class="col-md-7 control-label">
									<input type="text" class="form-control input-sm"
										ng-model="arrivalReport.forward" name="dftFwd"
										form-name="arrivalReportForm" validation="required|numeric"
										friendly-name="Arrival Draft FWD"
										value="{{arrivalReport.forward}}">
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12">
						<fieldset>
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label">Arrival Draft AFT
									<span style="color: red;">*</span>
								</label>
								<div class="col-md-7 control-label">
									<input type="text" class="form-control input-sm" name="dftAft"
										validation="required|numeric"
										friendly-name="Arrival Draft AFT"
										ng-model="arrivalReport.after" value="{{arrivalReport.after}}">
								</div>
							</div>
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label"> Expected Time of
									Departure <span style="color: red;">*</span>
								</label>
								<div class="col-md-7 control-label">
									<ng-bs3-datepicker
										data-ng-model="arrivalReport.expectDepartDate"
										date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm"
										name="expectDepartDate" id="etd_date" />
								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4 padding-top-10">
								<label class="col-md-5 control-label"> Berthing Delay <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-3">
									<select class="form-control input-sm" name="berthingDelayHour"
										ng-model="arrivalReport.berthingDelayHour"
										ng-options="hrs as hrs for hrs in hourList"
										friendly-name="Berthing Delay Hour" validation="required">
										<option value="">--Select--</option>
									</select><span>&nbsp;&nbsp;Hour</span>
								</div>
								<div class="col-md-3">
									<select class="form-control input-sm" name="berthingDelayMin"
										ng-model="arrivalReport.berthingDelayMin"
										ng-options="min as min for min in minuteList"
										friendly-name="Berthing Delay Minute" validation="required">
										<option value="">--Select--</option>
									</select><span>&nbsp;&nbsp;Mins</span>
								</div>
							</div>
							
							
							
							

						</fieldset>
					</div>

					<div class="col-sm-12" ng-if="arrivalReport.portCode==='THLCH'">
						<fieldset>
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label">Diesel Price <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-7 control-label">
									<input type='text' class="form-control input-sm" maxlength="10"
										ng-model="arrivalReport.dieselPrice" name="dieselPrice"
										friendly-name="Diesel Price" />
								</div>
							</div>
						</fieldset>
					</div>

					<!-- ADDED BY SUNDAR FOR ESVGO PORT (FLA & LLA - Spain Port) -->

					<div class="form-group col-md-5 col-lg-4"
						ng-if="arrivalReport.portCode==='ESVGO'">
						<label class="col-md-5 control-label"> FIRST LINE ASHORE <span
							style="color: red;">*</span>
						</label>
						<div class="col-md-7 control-label">
							<ng-bs3-datepicker data-ng-model="arrivalReport.firstLineAshore"
								date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm"
								name="firstLineAshore" id="first_line_ashore" />
						</div>
					</div>

					<!-- END -->
							
					<!-- ADDED BY SUNDAR FOR MAAGA PORT (PORT TARIFF _ MAAGA) -->

					<div class="form-group col-md-5 col-lg-4"
						ng-if=" arrivalReport.portCode==='MAAGA' ">
						<div class="control-label">
							<label class="col-md-5 control-label"> ARRIVAL
								SPEEDBOAT HRS(QTY) <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type='number' class="form-control input-sm"
									maxlength="10"
									ng-model="arrivalReport.arrivalSpeedBoatHrs"
									name="arrivalSpeedBoatHrs"
									friendly-name="Arrival SpeedBoat Hrs(Qty)" />
							</div>
						</div>
					</div>

							<!-- END -->

					<!-- ADDED BY SUNDAR FOR INCCU PORT (INCCU - Report update) -- (PORT TARIFF NEW Request - INCCU - TT2500045) -->

					<div class="form-group col-md-5 col-lg-4"
						ng-if="arrivalReport.portCode==='INCCU'">
						<label class="col-md-5 control-label"> NSD IDLE BERTH <span
							style="color: red;">*</span>
						</label>
						<div class="col-md-7 control-label">
							<ng-bs3-datepicker data-ng-model="arrivalReport.nsdIdleBerthDate"
								date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm"
								name="nsdIdleBerthDate" id="nsd_berth_date" />
						</div>
					</div>
					<div class="form-group col-md-5 col-lg-4"
						ng-if="arrivalReport.portCode==='INCCU'">
						<label class="col-md-5 control-label"> NSD IDLE UNBERTH <span
							style="color: red;">*</span>
						</label>
						<div class="col-md-7 control-label">
							<ng-bs3-datepicker
								data-ng-model="arrivalReport.nsdIdleUnberthDate"
								date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm"
								name="nsdIdleUnberthDate" id="nsd_unberth_date" />
						</div>
					</div>
					<div class="form-group col-md-5 col-lg-4">
						<div class="control-label"
							ng-if="arrivalReport.portCode==='INCCU'">
							<label class="col-md-6 control-label"> NEAPING PRIORITY <span
								style="color: red;">*</span>
							</label>
							<div class="col-md-5 control-label">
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

					<!-- END -->

					<div class="col-sm-12">
						<fieldset>
							<div class="form-group col-md-5 col-lg-4 padding-top-10">
								<label class="col-md-5 control-label"> Tug-1 </label>
								<div class="col-md-3">
									<select class="form-control input-sm" name="tug1Hour"
										ng-model="arrivalReport.tug1Hour"
										ng-options="hrs as hrs for hrs in hourList">
										<option value="">--Select--</option>
									</select><span>&nbsp;&nbsp;Hour</span>
								</div>
								<div class="col-md-3">
									<select class="form-control input-sm" name="tug1Min"
										ng-model="arrivalReport.tug1Min"
										ng-options="min as min for min in minuteList">
										<option value="">--Select--</option>
									</select><span>&nbsp;&nbsp;Mins</span>
								</div>
							</div>
							<div class="form-group col-md-5 col-lg-4 padding-top-10">
								<label class="col-md-5 control-label"> Tug-2 </label>
								<div class="col-md-3">
									<select class="form-control input-sm" name="tug2Hour"
										ng-model="arrivalReport.tug2Hour"
										ng-options="hrs as hrs for hrs in hourList">
										<option value="">--Select--</option>
									</select><span>&nbsp;&nbsp;Hour</span>
								</div>
								<div class="col-md-3">
									<select class="form-control input-sm" name="tug2Min"
										ng-model="arrivalReport.tug2Min"
										ng-options="min as min for min in minuteList">
										<option value="">--Select--</option>
									</select><span>&nbsp;&nbsp;Mins</span>
								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4 padding-top-10">
								<label class="col-md-5 control-label"> Tug-3 </label>
								<div class="col-md-3">
									<select class="form-control input-sm" name="tug3Hour"
										ng-model="arrivalReport.tug3Hour"
										ng-options="hrs as hrs for hrs in hourList">
										<option value="">--Select--</option>
									</select><span>&nbsp;&nbsp;Hour</span>
								</div>
								<div class="col-md-3">
									<select class="form-control input-sm" name="tug3Min"
										ng-model="arrivalReport.tug3Min"
										ng-options="min as min for min in minuteList">
										<option value="">--Select--</option>
									</select><span>&nbsp;&nbsp;Mins</span>
								</div>
							</div>

							<div class="form-group col-md-5 col-lg-4 padding-top-10">
								<label class="col-md-5 control-label"> Tug-4 </label>
								<div class="col-md-3">
									<select class="form-control input-sm" name="tug4Hour"
										ng-model="arrivalReport.tug4Hour"
										ng-options="hrs as hrs for hrs in hourList">
										<option value="">--Select--</option>
									</select><span>&nbsp;&nbsp;Hour</span>
								</div>
								<div class="col-md-3">
									<select class="form-control input-sm" name="tug4Min"
										ng-model="arrivalReport.tug4Min"
										ng-options="min as min for min in minuteList">
										<option value="">--Select--</option>
									</select><span>&nbsp;&nbsp;Mins</span>
								</div>
							</div>
							
							<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Window duration
							 <span style="color: red;"> </span>
							</label>
						<div class="col-md-3 control-label">
								
								<input type="text" class="form-control input-sm"
								name="wdu"
									
									ng-model="arrivalReport.wdu" value="{{arrivalReport.wdu}}">
							</div>
							</div>

							<div class="form-group col-md-5 col-lg-4" ng-if="arrivalReport.port.indexOf('KRPUS') > -1 || arrivalReport.port.indexOf('KRKAN') > -1">
							<label class="col-md-5 control-label">Tug1Hp
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="arrivalReport.tug1hp"
									name="dftFwd" form-name = "arrivalReportForm"
									validation="required|numeric" 
									value="{{arrivalReport.tug1hp}}">
							</div>
						</div>
							<div class="form-group col-md-5 col-lg-4" ng-if="arrivalReport.port.indexOf('KRPUS') > -1  || arrivalReport.port.indexOf('KRKAN') > -1">
							<label class="col-md-5 control-label">Tug2Hp
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="arrivalReport.tug2hp"
									name="dftFwd" form-name = "arrivalReportForm"
									validation="required|numeric"
									value="{{arrivalReport.tug2hp}}">
							</div>
						</div>
							<div class="form-group col-md-5 col-lg-4" ng-if="arrivalReport.port.indexOf('KRPUS') > -1  || arrivalReport.port.indexOf('KRKAN') > -1">
							<label class="col-md-5 control-label">Tug3Hp
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="arrivalReport.tug3hp"
									name="dftFwd" form-name = "arrivalReportForm"
									validation="required|numeric" 
									value="{{arrivalReport.tug3hp}}">
							</div>
						</div>
						
							<div class="form-group col-md-5 col-lg-4" ng-if="arrivalReport.port.indexOf('KRPUS') > -1  || arrivalReport.port.indexOf('KRKAN') > -1">
							<label class="col-md-5 control-label">Tug4Hp
							 <span style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="arrivalReport.tug4hp"
									name="dftFwd" form-name = "arrivalReportForm"
									validation="required|numeric"
									value="{{arrivalReport.tug4hp}}">
							</div>
						</div>
							<div class="form-group col-md-5 col-lg-4">
								<label class="col-md-5 control-label"> Berth/Delay/Shift remarks </label>

								<div class="col-md-7">
									<textarea rows="3" cols="20" ng-model="arrivalReport.comments"
										class="form-control input-sm"></textarea>
								</div>
							</div>
							
							<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Window moves
							 <span style="color: red;"> </span>
							</label>
							<div class="col-md-3 control-label">
								
								<input type="text" class="form-control input-sm"
								name="wmv"
									
									ng-model="arrivalReport.wmv" value="{{arrivalReport.wmv}}">
							</div>
						
						</div>

						<!-- ADDED BY JAWAHIR FOR ESTTI PORT (TT2500023) -->

						<div class="form-group col-md-5 col-lg-4"
							ng-if="arrivalReport.portCode==='ESTTI'">
							<label class="col-md-5 control-label"> No of Ropes Used <span
								style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm" placeholder="0" ng-pattern-restrict="^\d+(?:\.\d{0,3})?$"
									name="numberOfRopesUsed" ng-model="arrivalReport.numberOfRopesUsed" >
							</div>
						</div>
						
						<!-- ADDED BY JAWAHIR FOR MYPKG PORT (TT2500034) -->

						<!-- <div class="form-group col-md-5 col-lg-4">
							<div class="control-label"
								ng-if="arrivalReport.portCode==='MYPKG'">
								<label class="col-md-6 control-label"> ADDITIONAL TUG
									USED <span style="color: red;">*</span>
								</label>
								<div class="col-md-5 control-label">
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="arrivalReport.additionalTugUsed" value="YES"
											name="additionalTugUsed"> <i></i> yes
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="arrivalReport.additionalTugUsed" value="NO"
											name="additionalTugUsed"> <i></i> No
										</label>
									</div>
								</div>

							</div>
						</div> -->

						<!-- END -->		
							<div class="form-group col-md-5 col-lg-4" >
						<div class="control-label" ng-if="arrivalReport.port.indexOf('EGSOK') > -1" >
							<label class="col-md-5 control-label"> Tug Usage Overtime
							
							</label>
							<div class="col-md-6 control-label">
							<div class="radio radio-inline">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0" ng_model="arrivalReport.tugOvertime"
													value="YES" name="tugOvertime"> <i></i> yes
												</label>
											</div>
											<div class="radio radio-inline">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0" ng_model="arrivalReport.tugOvertime"
													value="NO" name="tugOvertime"> <i></i> No
												</label>
											</div>
                           </div>
							
							</div>
						</div>
							
							
							
							<div class="form-group col-md-5 col-lg-4" >
						<div class="control-label" ng-if="arrivalReport.portCode==='CNSHA' || arrivalReport.portCode==='CNNGB' || arrivalReport.portCode==='CNDCB'
						|| arrivalReport.portCode==='CNTAO' || arrivalReport.portCode==='CNXMN'">
							<label class="col-md-6 control-label"> Holiday
							
							</label>
							<div class="col-md-5 control-label">
							<div class="radio radio-inline">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0" ng_model="arrivalReport.holiday"
													value="YES" name="holiday"> <i></i> yes
												</label>
											</div>
											<div class="radio radio-inline">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0" ng_model="arrivalReport.holiday"
													value="NO" name="holiday"> <i></i> No
												</label>
											</div>
</div>
							
							
							
							
							</div>
						</div>
						

						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Reason <span style="color: red;">*</span></label>

							<div class="col-md-7">
								<textarea rows="3" cols="20" ng-model="arrivalReport.reason"
									class="form-control input-sm"></textarea>
							</div>
						</div>

							<!-- 						<div class="form-group col-md-5 col-lg-4"> -->
							<!-- 						<div class="control-label"> -->
							<!-- 							<label class="col-md-5 control-label"> Pilotage Hrs  -->
							<!-- 							 <span style="color: red;"></span> -->
							<!-- 							</label> -->
							<!-- 							<div class="col-md-7 control-label"> -->
							<!-- <!-- 								<div class='input-group date'> -->
							<!-- 									<input type='text' class="form-control input-sm" maxlength="5" -->
							<!-- 											ng-model="arrivalReport.pilotHrs" tabindex="33" -->
							<!-- 											name="pilotageHrs" validation="numeric" -->
							<!-- 											friendly-name="Pilotage Hrs" /> -->
							<!-- <!-- 								</div> -->
							<!-- 							</div> -->
							<!-- 							</div> -->
							<!-- 						</div> -->

							<!-- NEWLY ADDED - ADDITIONAL TUG USAGE -->
							<div class="col-sm-12">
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
													name="additionalTugUsed"> <i></i> yes
												</label>
											</div>
											<div class="radio radio-inline">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0"
													ng_model="arrivalReport.additionalTugUsed" value="NO"
													name="additionalTugUsed"> <i></i> No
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
															value="{{tugsMand.mandTugsUsed}}"></td>
														<td class="text-center"><label class="i-checks">
																<input type="radio" class="radiobox style-0"
																ng_model="tugsMand.isBowThrustOpr" value="Y"
																name="isBowThrustOpr"> <i></i> Yes
														</label> <label class="i-checks"> <input type="radio"
																class="radiobox style-0"
																ng_model="tugsMand.isBowThrustOpr" value="N"
																name="isBowThrustOpr"> <i></i> No
														</label></td>
														<td class="text-center"><input type="number"
															class="form-control input-sm"
															ng-model="tugsMand.bowThrustUsed"
															value="{{tugsMand.bowThrustUsed}}"></td>
														<td class="text-center">
															<!-- <input type="text" class="form-control input-sm" ng-model="tugsMand.mandRemarks" value="{{tugsMand.mandRemarks}}"> -->
															<textarea class="form-control input-sm" rows="2"
																cols="105" ng-model="tugsMand.mandRemarks"
																value="{{tugsMand.mandRemarks}}" /></textarea>
														</td>
													</tr>
													<!-- </tbody> -->
												</table>
											</div>
										</div>
									</div>
								</div>
							</div>

							<br> <br>
							<!-- NEWLY ADDED - ADDITIONAL TUG USAGE END -->

						</fieldset>
					</div>

					<!-- ========================================== -->
					<!-- START: ADDED NEW ROB EVENTS TABLE FOR EDIT -->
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
												<th class="text-center">Event Date & Time </th>
												<th class="text-center">ROB LSMGO Qty</th>
												<!-- <th class="text-center">ROB D.O Date</th> -->
											</tr>
										</thead>
										<tbody>
											<!-- 1. EOSP -->
											<tr>
												<td class="text-center" style="vertical-align: middle;">Vessel Arrived Outer Harbour (EOSP) ON <span style="color: red;">*</span></td>
												<td><input type="text" class="form-control input-sm" ng-model="arrivalReport.harbourDateFoQty" placeholder="Qty" /></td>
												<td><ng-bs3-datepicker data-ng-model="arrivalReport.harbourDate" date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm" name="harbourDate" id="harbour_date" ng-blur="calculateBerthingDelay()" /></td>
												<td><input type="text" class="form-control input-sm" ng-model="arrivalReport.harbourDateDoQty" placeholder="Qty" /></td>
												<!-- <td><ng-bs3-datepicker data-ng-model="arrivalReport.harbourDateDoDate" date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm" name="harbourDateDoDate" /></td> -->
											</tr>
											<!-- 2. Pilot Station -->
											<tr>
												<td class="text-center" style="vertical-align: middle;">Vessel Arrived Pilot Station ON <span style="color: red;">*</span></td>
												<td><input type="text" class="form-control input-sm" ng-model="arrivalReport.pilotStationDateFoQty" placeholder="Qty" /></td>
												<td><ng-bs3-datepicker data-ng-model="arrivalReport.pilotStationDate" date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm" name="pilotStationDate" id="vsl_arrd_pilot_date" /></td>
												<td><input type="text" class="form-control input-sm" ng-model="arrivalReport.pilotStationDateDoQty" placeholder="Qty" /></td>
											<!-- 	<td><ng-bs3-datepicker data-ng-model="arrivalReport.pilotStationDateDoDate" date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm" name="pilotStationDateDoDate" /></td> -->
											</tr>
											<!-- 3. Anchor Drop -->
											<tr>
												<td class="text-center" style="vertical-align: middle;">Anchor Drop</td>
												<td><input type="text" class="form-control input-sm" ng-model="arrivalReport.anchorDropFoQty" placeholder="Qty" /></td>
												<td><ng-bs3-datepicker data-ng-model="arrivalReport.anchorDropDate" date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm" name="anchorDropDate" /></td>
												<td><input type="text" class="form-control input-sm" ng-model="arrivalReport.anchorDropDoQty" placeholder="Qty" /></td>
												<!-- <td><ng-bs3-datepicker data-ng-model="arrivalReport.anchorDropDoDate" date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm" name="anchorDropDoDate" /></td> -->
											</tr>
											<!-- 4. Anchored ON -->
											<tr>
												<td class="text-center" style="vertical-align: middle;">Anchored ON <span style="color: red;">*</span></td>
												<td><input type="text" class="form-control input-sm" ng-model="arrivalReport.anchoredDateFoQty" placeholder="Qty" /></td>
												<td><ng-bs3-datepicker data-ng-model="arrivalReport.anchoredDate" date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm" name="anchoredDate" id="anchored_date" /></td>
												<td><input type="text" class="form-control input-sm" ng-model="arrivalReport.anchoredDateDoQty" placeholder="Qty" /></td>
												<!-- <td><ng-bs3-datepicker data-ng-model="arrivalReport.anchoredDateDoDate" date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm" name="anchoredDateDoDate" /></td> -->
											</tr>
											<!-- 5. Anchor Aweigh -->
											<tr>
												<td class="text-center" style="vertical-align: middle;">Anchor Aweigh <span style="color: red;">*</span></td>
												<td><input type="text" class="form-control input-sm" ng-model="arrivalReport.anchoredAwayDateFoQty" placeholder="Qty" /></td>
												<td><ng-bs3-datepicker data-ng-model="arrivalReport.anchoredAwayDate" date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm" name="anchoredAwayDate" id="anchored_aweigh" /></td>
												<td><input type="text" class="form-control input-sm" ng-model="arrivalReport.anchoredAwayDateDoQty" placeholder="Qty" /></td>
												<!-- <td><ng-bs3-datepicker data-ng-model="arrivalReport.anchoredAwayDateDoDate" date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm" name="anchoredAwayDateDoDate" /></td> -->
											</tr>
											<!-- 6. Pilot On Board -->
											<tr>
												<td class="text-center" style="vertical-align: middle;">Pilot On Board ON <span style="color: red;">*</span></td>
												<td><input type="text" class="form-control input-sm" ng-model="arrivalReport.pilotOnBoardDateFoQty" placeholder="Qty" /></td>
												<td><ng-bs3-datepicker data-ng-model="arrivalReport.pilotOnBoardDate" date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm" name="pilotOnBoardDate" id="pil_board_on" /></td>
												<td><input type="text" class="form-control input-sm" ng-model="arrivalReport.pilotOnBoardDateDoQty" placeholder="Qty" /></td>
												<!-- <td><ng-bs3-datepicker data-ng-model="arrivalReport.pilotOnBoardDateDoDate" date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm" name="pilotOnBoardDateDoDate" /></td> -->
											</tr>
											<!-- 7. Berthing POB -->
											<!-- <tr>
												<td class="text-center" style="vertical-align: middle;">Berthing POB</td>
												<td><input type="text" class="form-control input-sm" ng-model="arrivalReport.berthingPobFoQty" placeholder="Qty" /></td>
												<td><ng-bs3-datepicker data-ng-model="arrivalReport.berthingPobDate" date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm" name="berthingPobDate" /></td>
												<td><input type="text" class="form-control input-sm" ng-model="arrivalReport.berthingPobDoQty" placeholder="Qty" /></td>
												<td><ng-bs3-datepicker data-ng-model="arrivalReport.berthingPobDoDate" date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm" name="berthingPobDoDate" /></td>
											</tr> -->
											<!-- 8. Berthed ON -->
											<tr>
												<td class="text-center" style="vertical-align: middle;">Berthed ON <span style="color: red;">*</span></td>
												<td><input type="text" class="form-control input-sm" ng-model="arrivalReport.birthedOnDateFoQty" placeholder="Qty" /></td>
												<td><ng-bs3-datepicker data-ng-model="arrivalReport.birthedOnDate" date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm" name="birthedOnDate" id="berthed_on" ng-blur="calculateBerthingDelay()" /></td>
												<td><input type="text" class="form-control input-sm" ng-model="arrivalReport.birthedOnDateDoQty" placeholder="Qty" /></td>
												<!-- <td><ng-bs3-datepicker data-ng-model="arrivalReport.birthedOnDateDoDate" date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm" name="birthedOnDateDoDate" /></td> -->
											</tr>
											<!-- 9. All Fast -->
										<!-- 	<tr>
												<td class="text-center" style="vertical-align: middle;">All Fast</td>
												<td><input type="text" class="form-control input-sm" ng-model="arrivalReport.allFastFoQty" placeholder="Qty" /></td>
												<td><ng-bs3-datepicker data-ng-model="arrivalReport.allFastDate" date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm" name="allFastDate" /></td>
												<td><input type="text" class="form-control input-sm" ng-model="arrivalReport.allFastDoQty" placeholder="Qty" /></td>
												<td><ng-bs3-datepicker data-ng-model="arrivalReport.allFastDoDate" date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm" name="allFastDoDate" /></td>
											</tr> -->
											<!-- 10. Pilot Away -->
											<tr>
												<td class="text-center" style="vertical-align: middle;">Pilot Away/FWE <span style="color: red;">*</span></td>
												<td><input type="text" class="form-control input-sm" ng-model="arrivalReport.pilotAwayFoQty" placeholder="Qty" /></td>
												<td><ng-bs3-datepicker data-ng-model="arrivalReport.pilotAway" date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm" name="pilotAway" id="pilot_away" /></td>
												<td><input type="text" class="form-control input-sm" ng-model="arrivalReport.pilotAwayDoQty" placeholder="Qty" /></td>
												<!-- <td><ng-bs3-datepicker data-ng-model="arrivalReport.pilotAwayDoDate" date-format="DD/MM/YYYY HH:mm" form-name="arrivalReportForm" name="pilotAwayDoDate" /></td> -->
											</tr>
										</tbody>
									</table>
								</div>
							</div>
						</div>
					</div>
					<!-- ========================================== -->
					<!-- END: ADDED NEW ROB EVENTS TABLE FOR EDIT -->
					<!-- ========================================== -->

					<!-- <div class="col-sm-12">
						<div class="panel-body">
							<div class="widget-body no-padding ">
								<div class="table-responsive ">
									<table class="table b-t b-light dataTable no-footer">
										<thead class="dataTables-Main-Head">
											<tr>
												<th class="width_30 text-center">Bunker</th>
												<th class="text-center"
													ng-repeat="bunkerType in bunkerTypeList track by $index">{{bunkerType.bunkerDescription}}</th>
											</tr>
										</thead>
										<tbody>
											<tr>
												<td class="width_30 text-center">ROB</td>
												<td class="text-center"
													ng-repeat="bunkerType in bunkerTypeList track by $index">
													<input type="text" class="form-control input-sm"
													ng-model="bunkerType.quantityRate"
													value="{{bunkerType.quantityRate}}">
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
									<table class="table b-t b-light dataTable no-footer">
										<thead class="dataTables-Main-Head">
											<tr>
												<th class="width_30 text-center">Containers</th>
												<th class="width_30 text-center">Total20
												</td>
												<th class="width_30 text-center">Total40
												</td>
											</tr>
										</thead>
										<tbody>
											<tr>
												<td class="width_30 text-center">Containers To Be
													Discharged</td>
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
						<button ng-model="add" id="add" class="btn btn-success"
							ng-if="!isEdit" ng-disabled="saveClick" class="btn btn-success"
							ng-click="checkArriavalExists(arrivalReportForm);">
							<i class="fa fa-plus"></i> Save
						</button>
						<button class="btn btn-success" id="update" ng-if="isEdit"
							type="button" ng-click="submit(arrivalReportForm)"
							ng-disabled="saveClick">
							<i class="fa fa-save"></i> Submit
						</button>
						<button class="btn btn-danger" type="reset"
							class="btn btn-success" ng-click="cancel()">
							<i class="fa fa-arrow-left"></i> Back
						</button>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>


<script type="text/ng-template" id="vesselarrivalpopupdialogbox">

    <div class="wrapper-md">
        <div class="panel-body float-left padding-0">
            <div class="row">
                <div class="col-sm-12 col-md-12 col-lg-12 ">
                    <fieldset>
                        <legend> <bold style="
    color: red;
">Note :USD 50 will be billed as correction charges ,invoice will be delivered to your registered email id .</bold> </legend>
                        <div class="panel-body form-horizontal">
                            <form name="arrivalReportForm" method="post" class="form-horizontal" novalidate>
                                <div class="row m-t-sm">
                                    <div class="col-sm-12">
                                        <fieldset>
                                            <div class="form-group col-md-5 col-lg-4">
                                                <label class="col-md-5 control-label"> Vessel </label> <label
                                                    class="col-md-7 control-label text-left">{{ arrivalReport.vesselName }}</label>
                                            </div>
                                            <div class="form-group col-md-5 col-lg-4">
                                                <label class="col-md-5 control-label"> Voyage </label> <label
                                                    class="col-md-7 control-label text-left">{{ arrivalReport.voyageId }}</label>
                                            </div>
                                            <div class="form-group col-md-5 col-lg-4">
                                                <label class="col-md-5 control-label"> Port </label> <label
                                                    class="col-md-7 control-label text-left">{{ arrivalReport.port }}</label>
                                            </div>
                                        </fieldset>
                                    </div>
                                    <div class="col-sm-12">
                                        <fieldset>
                                            <div class="form-group col-md-5 col-lg-4">
                                                <label class="col-md-5 control-label"> Call Sign </label> <label
                                                    class="col-md-7 control-label text-left">{{ arrivalReport.callSign }}</label>
                                            </div>
                                            <div class="form-group col-md-5 col-lg-4">
                                                <label class="col-md-5 control-label"> Vessel Flag </label> <label
                                                    class="col-md-7 control-label text-left">{{ arrivalReport.vesselFlag }}</label>
                                            </div>
                                            <!-- <div class="form-group col-md-5 col-lg-4">
                                                <label class="col-md-5 control-label"> TUG BERTHING HRS </label>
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

                                            <div class="form-group col-md-5 col-lg-4">
                                                <label class="col-md-5 control-label"> Window Start time
                                                    <span style="color: red;">*</span>
                                                </label>
                                                <div class="col-md-7 control-label">
                                                    <input type="text" class="form-control input-sm" ng-model="arrivalReport.wfm" name="harbourDate" form-name="arrivalReportForm" value="{{arrivalReport.wfm}}" readonly>

                                                </div>
                                            </div>
                                        </fieldset>
                                    </div>


                                    <div class="col-sm-12">
                                        <fieldset>



                                            <div class="form-group col-md-5 col-lg-4">
                                                <label class="col-md-5 control-label">Berth Number
                                                    <span style="color: red;">*</span>
                                                </label>
                                                <div class="col-md-3 control-label" ng-if="showbirthNo">
                                                    <input type="text" class="form-control input-sm" ng-model="arrivalReport.birthNo" name="birthNo" form-name="arrivalReportForm" value="{{arrivalReport.birthNo}}" style="background-color: #3CBC8D;color: white;" readonly>
                                                </div>
                                                <div class="col-md-3 control-label" ng-if="!showbirthNo">
                                                    <input type="text" class="form-control input-sm" ng-model="arrivalReport.birthNo" name="birthNo" form-name="arrivalReportForm" value="{{arrivalReport.birthNo}}" readonly>
                                                </div>
                                            </div>

                                            <div class="form-group col-md-5 col-lg-4">
                                                <label class="col-md-5 control-label">Arrival Draft FWD
                                                    <span style="color: red;">*</span>
                                                </label>
                                                <div class="col-md-7 control-label" ng-if="showforward">
                                                    <input type="text" class="form-control input-sm" ng-model="arrivalReport.forward" name="dftFwd" form-name="arrivalReportForm" value="{{arrivalReport.forward}}" style="background-color: #3CBC8D;color: white;" readonly>
                                                </div>
                                                <div class="col-md-7 control-label" ng-if="!showforward">
                                                    <input type="text" class="form-control input-sm" ng-model="arrivalReport.forward" name="dftFwd" form-name="arrivalReportForm" value="{{arrivalReport.forward}}" readonly>
                                                </div>
                                            </div>
                                        </fieldset>
                                    </div>
                                    <div class="col-sm-12">
                                        <fieldset>
                                            <div class="form-group col-md-5 col-lg-4">
                                                <label class="col-md-5 control-label">Arrival Draft AFT
                                                    <span style="color: red;">*</span>
                                                </label>
                                                <div class="col-md-7 control-label" ng-if="showafter">
                                                    <input type="text" class="form-control input-sm" ng-model="arrivalReport.after" name="dftAft" form-name="arrivalReportForm" value="{{arrivalReport.after}}" style="background-color: #3CBC8D;color: white;" readonly>
                                                </div>
                                                <div class="col-md-7 control-label" ng-if="!showafter">
                                                    <input type="text" class="form-control input-sm" ng-model="arrivalReport.after" name="dftAft" form-name="arrivalReportForm" value="{{arrivalReport.after}}" readonly>
                                                </div>

                                            </div>
                                            <div class="form-group col-md-5 col-lg-4">
                                                <label class="col-md-5 control-label"> Expected Time of
                                                    Departure
                                                    <span style="color: red;">*</span>
                                                </label>
                                                <div class="col-md-7 control-label" ng-if="showexpectDepartDate">
                                                    <input type="text" class="form-control input-sm" ng-model="arrivalReport.expectDepartDate" name="expectDepartDate" form-name="arrivalReportForm" value="{{arrivalReport.expectDepartDate}}" style="background-color: #3CBC8D;color: white;" readonly>
                                                </div>
                                                <div class="col-md-7 control-label" ng-if="!showexpectDepartDate">
                                                    <input type="text" class="form-control input-sm" ng-model="arrivalReport.expectDepartDate" name="expectDepartDate" form-name="arrivalReportForm" value="{{arrivalReport.expectDepartDate}}" readonly>
                                                </div>
                                            </div>

                                            <div class="form-group col-md-5 col-lg-4 padding-top-10">
                                                <label class="col-md-5 control-label"> Berthing Delay
                                                    <span style="color: red;">*</span>
                                                </label>
                                                <div class="col-md-3" ng-if="showberthingDelayHour">
                                                    <input type="text" class="form-control input-sm" ng-model="arrivalReport.berthingDelayHour" name="berthingDelayHour" form-name="arrivalReportForm" value="{{arrivalReport.berthingDelayHour}}" style="background-color: #3CBC8D;color: white;" readonly>
                                                </div>
                                                <div class="col-md-3 control-label" ng-if="!showberthingDelayHour">
                                                    <input type="text" class="form-control input-sm" ng-model="arrivalReport.berthingDelayHour" name="berthingDelayHour" form-name="arrivalReportForm" value="{{arrivalReport.berthingDelayHour}}" readonly>
                                                </div>
                                                <div class="col-md-3" ng-if="showberthingDelayMin">
                                                    <input type="text" class="form-control input-sm" ng-model="arrivalReport.berthingDelayMin" name="berthingDelayMin" form-name="arrivalReportForm" value="{{arrivalReport.berthingDelayMin}}" style="background-color: #3CBC8D;color: white;" readonly>
                                                </div>
                                                <div class="col-md-3 control-label" ng-if="!showberthingDelayMin">
                                                    <input type="text" class="form-control input-sm" ng-model="arrivalReport.berthingDelayMin" name="berthingDelayMin" form-name="arrivalReportForm" value="{{arrivalReport.berthingDelayMin}}" readonly>
                                                </div>
                                            </div>

                                        </fieldset>
                                    </div>
                                    <div class="col-sm-12">
                                        <fieldset>
                                            <div class="form-group col-md-5 col-lg-4 padding-top-10">
                                                <label class="col-md-5 control-label"> Tug-1 </label>

                                                <div class="col-md-3" ng-if="showtug1Hour">
                                                    <input type="text" class="form-control input-sm" ng-model="arrivalReport.tug1Hour" name="tug1Hour" form-name="arrivalReportForm" value="{{arrivalReport.tug1Hour}}" style="background-color: #3CBC8D;color: white;" readonly>
                                                </div>
                                                <div class="col-md-3 control-label" ng-if="!showtug1Hour">
                                                    <input type="text" class="form-control input-sm" ng-model="arrivalReport.tug1Hour" name="tug1Hour" form-name="arrivalReportForm" value="{{arrivalReport.tug1Hour}}" readonly>
                                                </div>
                                                <div class="col-md-3" ng-if="showtug1Min">
                                                    <input type="text" class="form-control input-sm" ng-model="arrivalReport.tug1Min" name="tug1Min" form-name="arrivalReportForm" value="{{arrivalReport.tug1Min}}" style="background-color: #3CBC8D;color: white;" readonly>
                                                </div>
                                                <div class="col-md-3 control-label" ng-if="!showtug1Min">
                                                    <input type="text" class="form-control input-sm" ng-model="arrivalReport.tug1Min" name="tug1Min" form-name="arrivalReportForm" value="{{arrivalReport.tug1Min}}" readonly>
                                                </div>
                                            </div>
                                            <div class="form-group col-md-5 col-lg-4 padding-top-10">
                                                <label class="col-md-5 control-label"> Tug-2 </label>
                                                <div class="col-md-3" ng-if="showtug2Hour">
                                                    <input type="text" class="form-control input-sm" ng-model="arrivalReport.tug2Hour" name="tug2Hour" form-name="arrivalReportForm" value="{{arrivalReport.tug2Hour}}" style="background-color: #3CBC8D;color: white;" readonly>
                                                </div>
                                                <div class="col-md-3 control-label" ng-if="!showtug2Hour">
                                                    <input type="text" class="form-control input-sm" ng-model="arrivalReport.tug2Hour" name="tug2Hour" form-name="arrivalReportForm" value="{{arrivalReport.tug2Hour}}" readonly>
                                                </div>
                                                <div class="col-md-3" ng-if="showtug2Min">
                                                    <input type="text" class="form-control input-sm" ng-model="arrivalReport.tug2Min" name="tug2Min" form-name="arrivalReportForm" value="{{arrivalReport.tug2Min}}" style="background-color: #3CBC8D;color: white;" readonly>
                                                </div>
                                                <div class="col-md-3 control-label" ng-if="!showtug2Min">
                                                    <input type="text" class="form-control input-sm" ng-model="arrivalReport.tug2Min" name="tug2Min" form-name="arrivalReportForm" value="{{arrivalReport.tug2Min}}" readonly>
                                                </div>
                                            </div>

                                            <div class="form-group col-md-5 col-lg-4 padding-top-10">
                                                <label class="col-md-5 control-label"> Tug-3 </label>
                                                <div class="col-md-3" ng-if="showtug3Hour">
                                                    <input type="text" class="form-control input-sm" ng-model="arrivalReport.tug3Hour" name="tug3Hour" form-name="arrivalReportForm" value="{{arrivalReport.tug3Hour}}" style="background-color: #3CBC8D;color: white;" readonly>
                                                </div>
                                                <div class="col-md-3 control-label" ng-if="!showtug3Hour">
                                                    <input type="text" class="form-control input-sm" ng-model="arrivalReport.tug3Hour" name="tug3Hour" form-name="arrivalReportForm" value="{{arrivalReport.tug3Hour}}" readonly>
                                                </div>
                                                <div class="col-md-3" ng-if="showtug3Min">
                                                    <input type="text" class="form-control input-sm" ng-model="arrivalReport.tug3Min" name="tug3Min" form-name="arrivalReportForm" value="{{arrivalReport.tug3Min}}" style="background-color: #3CBC8D;color: white;" readonly>
                                                </div>
                                                <div class="col-md-3 control-label" ng-if="!showtug3Min">
                                                    <input type="text" class="form-control input-sm" ng-model="arrivalReport.tug3Min" name="tug3Min" form-name="arrivalReportForm" value="{{arrivalReport.tug3Min}}" readonly>
                                                </div>
                                            </div>

                                            <div class="form-group col-md-5 col-lg-4 padding-top-10">
                                                <label class="col-md-5 control-label"> Tug-4 </label>

                                                <div class="col-md-3" ng-if="showtug4Hour">
                                                    <input type="text" class="form-control input-sm" ng-model="arrivalReport.tug4Hour" name="tug4Hour" form-name="arrivalReportForm" value="{{arrivalReport.tug4Hour}}" style="background-color: #3CBC8D;color: white;" readonly>
                                                </div>
                                                <div class="col-md-3 control-label" ng-if="!showtug4Hour">
                                                    <input type="text" class="form-control input-sm" ng-model="arrivalReport.tug4Hour" name="tug4Hour" form-name="arrivalReportForm" value="{{arrivalReport.tug4Hour}}" readonly>
                                                </div>
                                                <div class="col-md-3" ng-if="showtug4Min">
                                                    <input type="text" class="form-control input-sm" ng-model="arrivalReport.tug4Min" name="tug4Min" form-name="arrivalReportForm" value="{{arrivalReport.tug4Min}}" style="background-color: #3CBC8D;color: white;" readonly>
                                                </div>
                                                <div class="col-md-3 control-label" ng-if="!showtug4Min">
                                                    <input type="text" class="form-control input-sm" ng-model="arrivalReport.tug4Min" name="tug4Min" form-name="arrivalReportForm" value="{{arrivalReport.tug4Min}}" readonly>
                                                </div>
                                            </div>
                                            <div class="form-group col-md-5 col-lg-4">
                                                <label class="col-md-5 control-label">Window duration
                                                    <span style="color: red;">*</span>
                                                </label>
                                                <div class="col-md-7 control-label">
                                                    <input type="text" class="form-control input-sm"
                                                        ng-model="arrivalReport.wdu"
                                                        name="dftFwd" form-name="arrivalReportForm"

                                                        value="{{arrivalReport.wdu}}" readonly>
                                                </div>
                                            </div>


                                            <div class="form-group col-md-5 col-lg-4">
                                                <label class="col-md-5 control-label"> Berth/Delay/Shift remarks </label>

                                                <div class="col-md-7" ng-if="showcomments">
                                                    <textarea rows="3" cols="20" ng-model="arrivalReport.comments" class="form-control input-sm" style="background-color: #3CBC8D;color: white;" readonly></textarea>
                                                </div>
                                                <div class="col-md-7" ng-if="!showcomments">
                                                    <textarea rows="3" cols="20" ng-model="arrivalReport.comments" class="form-control input-sm" readonly></textarea>
                                                </div>
                                            </div>

                                            <div class="form-group col-md-5 col-lg-4">
                                                <label class="col-md-5 control-label">Window moves
                                                    <span style="color: red;">*</span>
                                                </label>
                                                <div class="col-md-7 control-label">
                                                    <input type="text" class="form-control input-sm"
                                                        ng-model="arrivalReport.wmv"
                                                        name="dftFwd" form-name="arrivalReportForm"

                                                        value="{{arrivalReport.wmv}}" readonly>
                                                </div>
                                            </div>

                                            <!-- ADDED BY JAWAHIR FOR ESTTI PORT (TT2500023)-->

                                            <div class="form-group col-md-5 col-lg-4">
                                                <div class="control-label" ng-if="arrivalReport.portCode==='ESTTI'">
                                                    <label class="col-md-5 control-label"> No of Ropes Used
                                                        <span style="color: red;">*</span>
                                                    </label>
                                                    <div class="col-md-7 control-label" ng-if="showNumberOfRopesUsed">
                                                        <input type="text" class="form-control input-sm" ng-model="arrivalReport.numberOfRopesUsed"
                                                            name="numberOfRopesUsed" form-name="arrivalReportForm" value="{{arrivalReport.numberOfRopesUsed}}"
                                                            style="background-color: #3CBC8D; color: white;" readonly>
                                                    </div>
                                                    <div class="col-md-7 control-label" ng-if="!showNumberOfRopesUsed">
                                                        <input type="text" class="form-control input-sm" ng-model="arrivalReport.numberOfRopesUsed"
                                                            name="numberOfRopesUsed" form-name="arrivalReportForm" value="{{arrivalReport.numberOfRopesUsed}}" readonly>
                                                    </div>
                                                </div>
                                            </div>

                                            <div class="form-group col-md-5 col-lg-4" ng-if="arrivalReport.port.indexOf('EGSOK') > -1" >
                                                <label class="col-md-5 control-label"> Tug Usage Overtime

                                                </label>
                                                <div class="col-md-6 control-label">
                                                    <div class="radio radio-inline">
                                                        <label class="i-checks"> <input type="radio"
                                                            class="radiobox style-0" ng_model="arrivalReport.tugOvertime"
                                                            value="YES" name="tugOvertime" disabled> <i></i> yes
                                                        </label>
                                                    </div>
                                                    <div class="radio radio-inline">
                                                        <label class="i-checks"> <input type="radio"
                                                            class="radiobox style-0" ng_model="arrivalReport.tugOvertime"
                                                            value="NO" name="tugOvertime" disabled> <i></i> No
                                                        </label>
                                                    </div>
                                                </div>

                                            </div>

                                            <div class="form-group col-md-5 col-lg-4">
                                                <div class="control-label" ng-if="arrivalReport.portCode==='THLCH'">
                                                    <label class="col-md-5 control-label"> Diesel Price
                                                        <span style="color: red;">*</span>
                                                    </label>
                                                    <div class="col-md-7 control-label" ng-if="showDieselPrice">
                                                        <input type="text" class="form-control input-sm" ng-model="arrivalReport.dieselPrice" name="dieselPrice" form-name="arrivalReportForm" value="{{arrivalReport.dieselPrice}}" style="background-color: #3CBC8D;color: white;" readonly>
                                                    </div>
                                                    <div class="col-md-7 control-label" ng-if="!showDieselPrice">
                                                        <input type="text" class="form-control input-sm" ng-model="arrivalReport.dieselPrice" name="dieselPrice" form-name="arrivalReportForm" value="{{arrivalReport.dieselPrice}}" readonly>
                                                    </div></div>
                                            </div>

                                            <div class="form-group col-md-5 col-lg-4">
                                                <div class="control-label" ng-if="arrivalReport.portCode==='ESVGO'">
                                                    <label class="col-md-5 control-label"> FIRST LINE ASHORE
                                                        <span style="color: red;">*</span>
                                                    </label>
                                                    <div class="col-md-7 control-label" ng-if="showFirstLineAshore">
                                                        <input type="text" class="form-control input-sm" ng-model="arrivalReport.firstLineAshore"
                                                            name="firstLineAshore" form-name="arrivalReportForm" value="{{arrivalReport.firstLineAshore}}"
                                                            style="background-color: #3CBC8D; color: white;" readonly>
                                                    </div>
                                                    <div class="col-md-7 control-label" ng-if="!showFirstLineAshore">
                                                        <input type="text" class="form-control input-sm" ng-model="arrivalReport.firstLineAshore"
                                                            name="firstLineAshore" form-name="arrivalReportForm" value="{{arrivalReport.firstLineAshore}}" readonly>
                                                    </div>
                                                </div>
                                            </div>

                                            <div class="form-group col-md-5 col-lg-4">
                                                <div class="control-label" ng-if="arrivalReport.portCode==='MAAGA'">
                                                    <label class="col-md-5 control-label"> ARRIVAL SPEEDBOAT HRS(QTY)
                                                        <span style="color: red;">*</span>
                                                    </label>
                                                    <div class="col-md-7 control-label" ng-if="showArrivalSpeedBoatHrs">
                                                        <input type="text" class="form-control input-sm" ng-model="arrivalReport.arrivalSpeedBoatHrs"
                                                            name="arrivalSpeedBoatHrs" form-name="arrivalReportForm" value="{{arrivalReport.arrivalSpeedBoatHrs}}"
                                                            style="background-color: #3CBC8D; color: white;" readonly>
                                                    </div>
                                                    <div class="col-md-7 control-label" ng-if="!showArrivalSpeedBoatHrs">
                                                        <input type="text" class="form-control input-sm" ng-model="arrivalReport.arrivalSpeedBoatHrs"
                                                            name="arrivalSpeedBoatHrs" form-name="arrivalReportForm" value="{{arrivalReport.arrivalSpeedBoatHrs}}" readonly>
                                                    </div>
                                                </div>
                                            </div>

                                            <div class="form-group col-md-5 col-lg-4">
                                                <div class="control-label" ng-if="arrivalReport.portCode==='INCCU'">
                                                    <label class="col-md-5 control-label"> NSD IDLE BERTH
                                                        <span style="color: red;">*</span>
                                                    </label>
                                                    <div class="col-md-7 control-label" ng-if="showNsdIdleBerthDate">
                                                        <input type="text" class="form-control input-sm" ng-model="arrivalReport.nsdIdleBerthDate"
                                                            name="nsdIdleBerthDate" form-name="arrivalReportForm" value="{{arrivalReport.nsdIdleBerthDate}}"
                                                            style="background-color: #3CBC8D; color: white;" readonly>
                                                    </div>
                                                    <div class="col-md-7 control-label" ng-if="!showNsdIdleBerthDate">
                                                        <input type="text" class="form-control input-sm" ng-model="arrivalReport.nsdIdleBerthDate"
                                                            name="nsdIdleBerthDate" form-name="arrivalReportForm" value="{{arrivalReport.nsdIdleBerthDate}}" readonly>
                                                    </div>
                                                </div>
                                            </div>

                                            <div class="form-group col-md-5 col-lg-4">
                                                <div class="control-label" ng-if="arrivalReport.portCode==='INCCU'">
                                                    <label class="col-md-5 control-label"> NSD IDLE UNBERTH
                                                        <span style="color: red;">*</span>
                                                    </label>
                                                    <div class="col-md-7 control-label" ng-if="showNsdIdleUnberthDate">
                                                        <input type="text" class="form-control input-sm" ng-model="arrivalReport.nsdIdleUnberthDate"
                                                            name="nsdIdleUnberthDate" form-name="arrivalReportForm" value="{{arrivalReport.nsdIdleUnberthDate}}"
                                                            style="background-color: #3CBC8D; color: white;" readonly>
                                                    </div>
                                                    <div class="col-md-7 control-label" ng-if="!showNsdIdleUnberthDate">
                                                        <input type="text" class="form-control input-sm" ng-model="arrivalReport.nsdIdleUnberthDate"
                                                            name="nsdIdleUnberthDate" form-name="arrivalReportForm" value="{{arrivalReport.nsdIdleUnberthDate}}" readonly>
                                                    </div>
                                                </div>
                                            </div>

                                            <div class="form-group col-md-5 col-lg-4" >
                                                <div class="control-label" ng-if="arrivalReport.portCode==='INCCU'">
                                                    <label class="col-md-5 control-label"> NEAPING PRIORITY
                                                    </label>
                                                    <div class="col-md-6 control-label">
                                                        <div class="radio radio-inline">
                                                            <label class="i-checks"> <input type="radio"
                                                                class="radiobox style-0" ng_model="arrivalReport.neapingPriority"
                                                                value="YES" name="neapingPriority" disabled> <i></i> yes
                                                            </label>
                                                        </div>
                                                        <div class="radio radio-inline">
                                                            <label class="i-checks"> <input type="radio"
                                                                class="radiobox style-0" ng_model="arrivalReport.neapingPriority"
                                                                value="NO" name="neapingPriority" disabled> <i></i> No
                                                            </label>
                                                        </div>
                                                    </div>

                                                </div>
                                            </div>

                                            <div class="form-group col-md-5 col-lg-4">
                                                <div class="control-label" ng-if="arrivalReport.portCode==='CNSHA' || arrivalReport.portCode==='CNNGB' || arrivalReport.portCode==='CNDCB'
						|| arrivalReport.portCode==='CNTAO' || arrivalReport.portCode==='CNXMN'">
                                                    <label class="col-md-5 control-label"> Holiday </label>

                                                    <div class="col-md-5 control-label" style="text-align: left; readonly ">{{ arrivalReport.holiday }}</div>
                                                </div>
                                            </div>

                                        </fieldset>
                                    </div>
                                    <div class="col-sm-12">
                                        <fieldset>
                                            <div class="panel panel-default">
                                                <div class="panel-heading"><strong>Bunker ROB</strong> / Event Date &amp; Time Details</div>
                                                <div class="panel-body">
                                                    <div class="table-responsive">
                                                        <table class="table b-t b-light dataTable no-footer">
                                                            <thead class="dataTables-Main-Head">
                                                                <tr>
                                                                    <th class="text-center">Event</th>
                                                                    <th class="text-center">ROB VLSFO Qty</th>
                                                                    <th class="text-center">Event Date & Time</th>
                                                                    <th class="text-center">ROB LSMGO Qty</th>
                                                                </tr>
                                                            </thead>
                                                            <tbody>
                                                                <!-- 1. EOSP -->
                                                                <tr>
                                                                    <td class="text-center" style="vertical-align: middle;">Vessel Arrived Outer Harbour (EOSP) ON <span style="color: red;">*</span></td>
                                                                    <td class="text-center">
                                                                        <input type="text" class="form-control input-sm" ng-model="arrivalReport.harbourDateFoQty" ng-style="showharbourDateFoQty ? {'background-color':'#3CBC8D', 'color':'white'} : {}" readonly>
                                                                    </td>
                                                                    <td class="text-center">
                                                                        <input type="text" class="form-control input-sm" ng-model="arrivalReport.harbourDate" ng-style="showharbourDate ? {'background-color':'#3CBC8D', 'color':'white'} : {}" readonly>
                                                                    </td>
                                                                    <td class="text-center">
                                                                        <input type="text" class="form-control input-sm" ng-model="arrivalReport.harbourDateDoQty" ng-style="showharbourDateDoQty ? {'background-color':'#3CBC8D', 'color':'white'} : {}" readonly>
                                                                    </td>
                                                                </tr>
                                                                <!-- 2. Pilot Station -->
                                                                <tr>
                                                                    <td class="text-center" style="vertical-align: middle;">Vessel Arrived Pilot Station ON <span style="color: red;">*</span></td>
                                                                    <td class="text-center">
                                                                        <input type="text" class="form-control input-sm" ng-model="arrivalReport.pilotStationDateFoQty" ng-style="showpilotStationDateFoQty ? {'background-color':'#3CBC8D', 'color':'white'} : {}" readonly>
                                                                    </td>
                                                                    <td class="text-center">
                                                                        <input type="text" class="form-control input-sm" ng-model="arrivalReport.pilotStationDate" ng-style="showpilotStationDate ? {'background-color':'#3CBC8D', 'color':'white'} : {}" readonly>
                                                                    </td>
                                                                    <td class="text-center">
                                                                        <input type="text" class="form-control input-sm" ng-model="arrivalReport.pilotStationDateDoQty" ng-style="showpilotStationDateDoQty ? {'background-color':'#3CBC8D', 'color':'white'} : {}" readonly>
                                                                    </td>
                                                                </tr>
                                                                <!-- 3. Anchor Drop -->
                                                                <tr>
                                                                    <td class="text-center" style="vertical-align: middle;">Anchor Drop</td>
                                                                    <td class="text-center">
                                                                        <input type="text" class="form-control input-sm" ng-model="arrivalReport.anchorDropFoQty" ng-style="showanchorDropFoQty ? {'background-color':'#3CBC8D', 'color':'white'} : {}" readonly>
                                                                    </td>
                                                                    <td class="text-center">
                                                                        <input type="text" class="form-control input-sm" ng-model="arrivalReport.anchorDropDate" ng-style="showanchorDropDate ? {'background-color':'#3CBC8D', 'color':'white'} : {}" readonly>
                                                                    </td>
                                                                    <td class="text-center">
                                                                        <input type="text" class="form-control input-sm" ng-model="arrivalReport.anchorDropDoQty" ng-style="showanchorDropDoQty ? {'background-color':'#3CBC8D', 'color':'white'} : {}" readonly>
                                                                    </td>
                                                                </tr>
                                                                <!-- 4. Anchored ON -->
                                                                <tr>
                                                                    <td class="text-center" style="vertical-align: middle;">Anchored ON <span style="color: red;">*</span></td>
                                                                    <td class="text-center">
                                                                        <input type="text" class="form-control input-sm" ng-model="arrivalReport.anchoredDateFoQty" ng-style="showanchoredDateFoQty ? {'background-color':'#3CBC8D', 'color':'white'} : {}" readonly>
                                                                    </td>
                                                                    <td class="text-center">
                                                                        <input type="text" class="form-control input-sm" ng-model="arrivalReport.anchoredDate" ng-style="showanchoredDate ? {'background-color':'#3CBC8D', 'color':'white'} : {}" readonly>
                                                                    </td>
                                                                    <td class="text-center">
                                                                        <input type="text" class="form-control input-sm" ng-model="arrivalReport.anchoredDateDoQty" ng-style="showanchoredDateDoQty ? {'background-color':'#3CBC8D', 'color':'white'} : {}" readonly>
                                                                    </td>
                                                                </tr>
                                                                <!-- 5. Anchor Aweigh -->
                                                                <tr>
                                                                    <td class="text-center" style="vertical-align: middle;">Anchor Aweigh <span style="color: red;">*</span></td>
                                                                    <td class="text-center">
                                                                        <input type="text" class="form-control input-sm" ng-model="arrivalReport.anchoredAwayDateFoQty" ng-style="showanchoredAwayDateFoQty ? {'background-color':'#3CBC8D', 'color':'white'} : {}" readonly>
                                                                    </td>
                                                                    <td class="text-center">
                                                                        <input type="text" class="form-control input-sm" ng-model="arrivalReport.anchoredAwayDate" ng-style="showanchoredAwayDate ? {'background-color':'#3CBC8D', 'color':'white'} : {}" readonly>
                                                                    </td>
                                                                    <td class="text-center">
                                                                        <input type="text" class="form-control input-sm" ng-model="arrivalReport.anchoredAwayDateDoQty" ng-style="showanchoredAwayDateDoQty ? {'background-color':'#3CBC8D', 'color':'white'} : {}" readonly>
                                                                    </td>
                                                                </tr>
                                                                <!-- 6. Pilot On Board -->
                                                                <tr>
                                                                    <td class="text-center" style="vertical-align: middle;">Pilot On Board ON <span style="color: red;">*</span></td>
                                                                    <td class="text-center">
                                                                        <input type="text" class="form-control input-sm" ng-model="arrivalReport.pilotOnBoardDateFoQty" ng-style="showpilotOnBoardDateFoQty ? {'background-color':'#3CBC8D', 'color':'white'} : {}" readonly>
                                                                    </td>
                                                                    <td class="text-center">
                                                                        <input type="text" class="form-control input-sm" ng-model="arrivalReport.pilotOnBoardDate" ng-style="showpilotOnBoardDate ? {'background-color':'#3CBC8D', 'color':'white'} : {}" readonly>
                                                                    </td>
                                                                    <td class="text-center">
                                                                        <input type="text" class="form-control input-sm" ng-model="arrivalReport.pilotOnBoardDateDoQty" ng-style="showpilotOnBoardDateDoQty ? {'background-color':'#3CBC8D', 'color':'white'} : {}" readonly>
                                                                    </td>
                                                                </tr>
                                                                <!-- 8. Berthed ON -->
                                                                <tr>
                                                                    <td class="text-center" style="vertical-align: middle;">Berthed ON <span style="color: red;">*</span></td>
                                                                    <td class="text-center">
                                                                        <input type="text" class="form-control input-sm" ng-model="arrivalReport.birthedOnDateFoQty" ng-style="showbirthedOnDateFoQty ? {'background-color':'#3CBC8D', 'color':'white'} : {}" readonly>
                                                                    </td>
                                                                    <td class="text-center">
                                                                        <input type="text" class="form-control input-sm" ng-model="arrivalReport.birthedOnDate" ng-style="showbirthedOnDate ? {'background-color':'#3CBC8D', 'color':'white'} : {}" readonly>
                                                                    </td>
                                                                    <td class="text-center">
                                                                        <input type="text" class="form-control input-sm" ng-model="arrivalReport.birthedOnDateDoQty" ng-style="showbirthedOnDateDoQty ? {'background-color':'#3CBC8D', 'color':'white'} : {}" readonly>
                                                                    </td>
                                                                </tr>
                                                                <!-- 10. Pilot Away -->
                                                                <tr>
                                                                    <td class="text-center" style="vertical-align: middle;">Pilot Away/FWE <span style="color: red;">*</span></td>
                                                                    <td class="text-center">
                                                                        <input type="text" class="form-control input-sm" ng-model="arrivalReport.pilotAwayFoQty" ng-style="showpilotAwayFoQty ? {'background-color':'#3CBC8D', 'color':'white'} : {}" readonly>
                                                                    </td>
                                                                    <td class="text-center">
                                                                        <input type="text" class="form-control input-sm" ng-model="arrivalReport.pilotAway" ng-style="showpilotAway ? {'background-color':'#3CBC8D', 'color':'white'} : {}" readonly>
                                                                    </td>
                                                                    <td class="text-center">
                                                                        <input type="text" class="form-control input-sm" ng-model="arrivalReport.pilotAwayDoQty" ng-style="showpilotAwayDoQty ? {'background-color':'#3CBC8D', 'color':'white'} : {}" readonly>
                                                                    </td>
                                                                </tr>
                                                            </tbody>
                                                        </table>
                                                    </div>
                                                </div>
                                            </div>
                                        </fieldset>
                                    </div>

                                    <div class="col-sm-12">
                                        <fieldset>

                                            <!-- NEWLY ADDED - ADDITIONAL TUG USAGE -->

                                            <div class="form-group col-md-5 col-lg-4" style="padding-bottom: 2%;">
                                                <div class="control-label">
                                                    <label class="col-md-6 control-label"> ADDITIONAL TUG
                                                        USED <span style="color: red;">*</span>
                                                    </label>
                                                    <div class="col-md-6 control-label">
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

                                            <div class="col-sm-12" ng-if="arrivalReport.additionalTugUsed == 'YES'" style="padding-bottom: 2%;">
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
                                                                            <input type="text" class="form-control input-sm" ng-if="showmandTugsUsed" ng-model="tugsMand.mandTugsUsed" style="background-color: #3CBC8D; color: white;" readonly>
                                                                                <input type="text" class="form-control input-sm" ng-if="!showmandTugsUsed" ng-model="tugsMand.mandTugsUsed" readonly>
                                                                                </td>
                                                                                <td class="text-center">
                                                                                    <input type="text" class="form-control input-sm" ng-if="showisBowThrustOpr" ng-model="tugsMand.isBowThrustOpr" style="background-color: #3CBC8D; color: white;" readonly>
                                                                                        <input type="text" class="form-control input-sm" ng-if="!showisBowThrustOpr" ng-model="tugsMand.isBowThrustOpr" readonly>
                                                                                        </td>
                                                                                        <td class="text-center">
                                                                                            <input type="text" class="form-control input-sm" ng-if="showbowThrustUsed" ng-model="tugsMand.bowThrustUsed" style="background-color: #3CBC8D; color: white;" readonly>
                                                                                                <input type="text" class="form-control input-sm" ng-if="!showbowThrustUsed" ng-model="tugsMand.bowThrustUsed" readonly>
                                                                                                </td>
                                                                                                <td class="text-center">
                                                                                                    <textarea ng-if="showmandRemarks" class="form-control input-sm" rows="2" cols="105" ng-model="tugsMand.mandRemarks" style="background-color: #3CBC8D; color: white;" readonly /></textarea>
                                                                                                <textarea ng-if="!showmandRemarks" class="form-control input-sm" rows="2" cols="105" ng-model="tugsMand.mandRemarks" readonly /></textarea>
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

                                                    <div class="col-sm-12">
                                                        <div class="panel-body">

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
                                                                                    {{ container }}</td>
                                                                            </tr>
                                                                        </tbody>
                                                                    </table>
                                                                </div>
                                                            </div>
                                                        </div>
                                                    </div>
                                                </div>
                                            </form>
                                    </div>

                                </fieldset>
                        </div>
                </div>
                <div class="row">
                    <div class="col-sm-12 col-md-12 col-lg-12">
                        <div class="form-actions m-b-none">
                            <button class="btn btn-info" type="button" ng-click="confirm()">OK</button>
                            <button class="btn btn-danger" ng-click="closePopup()">Cancel</button>
                        </div>
                    </div>
                </div>
            </div>
        </div>
</script>

