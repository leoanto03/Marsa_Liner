<style>
table.dataTable thead .sorting:after {
	content: "";
}

select {
	-webkit-appearance: none;
	padding: 0;
	text-indent: 8px;
	padding: 0 !important;
}

.input-group-addon {
	display: none !important;
}

.form-control[disabled], .form-control[readonly], fieldset[disabled] .form-control
	{
	background-color: white !important;
	border: 0px !important;
}

.b-grey {
	border: 0px !important;
}
</style>

<style>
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

<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body form-horizontal">
			<div class="col-md-12 text-center">
				<button class="btn btn-info" type="reset" class="btn btn-success"
					style="margin-top: 1%;" ng-click="toggleBlocknew('new')"">New</button>
			</div>
			<div id="new">
				<div class="panel-body form-horizontal">
					<div class="row m-t-sm">
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4" ng-if="change">
									<label class="col-md-5 control-label" style="color: tomato;">
										Correction Arrival id </label> <label
										class="col-md-7 control-label text-left">{{correctionReqId}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!change">
									<label class="col-md-5 control-label"> Correction
										Arrival id </label> <label class="col-md-7 control-label text-left">{{correctionReqId}}</label>
								</div>

							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="changevesselName">
									<label class="col-md-5 control-label" style="color: tomato;">
										Vessel </label> <label class="col-md-7 control-label text-left">{{newarrivalReport.vesselName}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!changevesselName">
									<label class="col-md-5 control-label"> Vessel </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.vesselName}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="changevoyageId">
									<label class="col-md-5 control-label" style="color: tomato;">
										Voyage </label> <label class="col-md-7 control-label text-left">{{newarrivalReport.voyageId}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!changevoyageId">
									<label class="col-md-5 control-label"> Voyage </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.voyageId}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="changeport">
									<label class="col-md-5 control-label" style="color: tomato;">
										Port </label> <label class="col-md-7 control-label text-left">{{newarrivalReport.port}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="!changeport">
									<label class="col-md-5 control-label"> Port </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.port}}</label>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset>
								<div class="form-group col-md-5 col-lg-4" ng-if="changecallSign">
									<label class="col-md-5 control-label" style="color: tomato;">
										Call Sign </label> <label class="col-md-7 control-label text-left">{{newarrivalReport.callSign}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!changecallSign">
									<label class="col-md-5 control-label"> Call Sign </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.callSign}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="changevesselFlag">
									<label class="col-md-5 control-label" style="color: tomato;">
										Vessel Flag </label> <label class="col-md-7 control-label text-left">{{newarrivalReport.vesselFlag}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!changevesselFlag">
									<label class="col-md-5 control-label"> Vessel Flag </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.vesselFlag}}</label>
								</div>
								<!-- <div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> TUG BERTHING HRS </label>
							<div class="col-md-7">
         <timepicker ng-model="mytime" show-meridian='showMeridian'/></div>
							<div class="col-md-5 control-label">
								<div class='input-group date timepick'>
									<input type='text' class="form-control" placeholder="hh:mm"
										id="tug_birthing_id" ng-model="newarrivalReport.tugBirthTime"
										value="{{newarrivalReport.tugBirthTime}}" /> <span
										class="input-group-addon"> <span
										class="glyphicon glyphicon-calendar"></span>
									</span>
								</div>
							</div>
						</div> -->
							</fieldset>
						</div>
						<!-- <div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4"
									ng-if="changeharbourDate">
									<label class="col-md-5 control-label" style="color: tomato;">
										Vessel Arrived Outer Harbour(EOSP) ON </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.harbourDate}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!changeharbourDate">
									<label class="col-md-5 control-label"> Vessel Arrived
										Outer Harbour(EOSP) ON </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.harbourDate}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="changepilotStationDate">
									<label class="col-md-5 control-label" style="color: tomato;">
										Vessel Arrived Pilot Station ON </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.pilotStationDate}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!changepilotStationDate">
									<label class="col-md-5 control-label"> Vessel Arrived
										Pilot Station ON </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.pilotStationDate}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="changeanchoredDate">
									<label class="col-md-5 control-label" style="color: tomato;">
										Anchored ON </label> <label class="col-md-7 control-label text-left">{{newarrivalReport.anchoredDate}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!changeanchoredDate">
									<label class="col-md-5 control-label"> Anchored ON </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.anchoredDate}}</label>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4"
									ng-if="changeanchoredAwayDate">
									<label class="col-md-5 control-label padding-top-10"
										style="color: tomato;"> Anchor Aweigh </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.anchoredAwayDate}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!changeanchoredAwayDate">
									<label class="col-md-5 control-label padding-top-10">
										Anchor Aweigh </label> <label class="col-md-7 control-label text-left">{{newarrivalReport.anchoredAwayDate}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="changepilotOnBoardDate">
									<label class="col-md-5 control-label padding-top-10"
										style="color: tomato;"> Pilot On Board ON </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.pilotOnBoardDate}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="!changepilotOnBoardDate">
									<label class="col-md-5 control-label padding-top-10">
										Pilot On Board ON </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.pilotOnBoardDate}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="changepilotAway">
									<label class="col-md-5 control-label padding-top-10"
										style="color: tomato;"> Pilot Away/FWE </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.pilotAway}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="!changepilotAway">
									<label class="col-md-5 control-label padding-top-10">
										Pilot Away/FWE </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.pilotAway}}</label>
								</div>

							</fieldset>
						</div> -->
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
							<!-- 	<div class="form-group col-md-5 col-lg-4"
									ng-if="changebirthedOnDate">
									<label class="col-md-5 control-label" style="color: tomato;">
										Berthed ON </label> <label class="col-md-7 control-label text-left">{{newarrivalReport.birthedOnDate}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!changebirthedOnDate">
									<label class="col-md-5 control-label"> Berthed ON </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.birthedOnDate}}</label>
								</div> -->

								<div class="form-group col-md-5 col-lg-4" ng-if="changebirthNo">
									<label class="col-md-5 control-label" style="color: tomato;">Berth
										Number</label> <label class="col-md-7 control-label text-left">{{newarrivalReport.birthNo}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!changebirthNo">
									<label class="col-md-5 control-label">Berth Number</label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.birthNo}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="changeforward">
									<label class="col-md-5 control-label" style="color: tomato;">Arrival
										Draft FWD</label> <label class="col-md-7 control-label text-left">{{newarrivalReport.forward}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="!changeforward">
									<label class="col-md-5 control-label">Arrival Draft FWD</label>
									<label class="col-md-7 control-label text-left">{{newarrivalReport.forward}}</label>
								</div>

							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4" ng-if="changeafter">
									<label class="col-md-5 control-label" style="color: tomato;">Arrival
										Draft AFT</label> <label class="col-md-7 control-label text-left">{{newarrivalReport.after}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!changeafter">
									<label class="col-md-5 control-label">Arrival Draft AFT</label>
									<label class="col-md-7 control-label text-left">{{newarrivalReport.after}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="changeexpectDepartDate">
									<label class="col-md-5 control-label" style="color: tomato;">
										Expected Time of Departure </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.expectDepartDate}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!changeexpectDepartDate">
									<label class="col-md-5 control-label"> Expected Time of
										Departure </label> <label class="col-md-7 control-label text-left">{{newarrivalReport.expectDepartDate}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="changeberthingDelay">
									<label class="col-md-5 control-label" style="color: tomato;">
										Berthing Delay </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.berthingDelay}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!changeberthingDelay">
									<label class="col-md-5 control-label"> Berthing Delay </label>

									<label class="col-md-7 control-label text-left">{{newarrivalReport.berthingDelay}}</label>
								</div>

							</fieldset>
						</div>

						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4"
									ng-if="newarrivalReport.portCode==='THLCH'">
									<label class="col-md-5 control-label"> Diesel Price </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newarrivalReport.dieselPrice}}</div>
								</div>
							</fieldset>
						</div>
						
						<!-- ADDED BY SUNDAR FOR ESVGO PORT (FLA & LLA - Spain Port) -->

						<div class="col-sm-12" ng-if="newarrivalReport.portCode==='ESVGO'">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showFirstLineAshore">
									<label class="col-md-5 control-label" style="color: tomato;">
										FIRST LINE ASHORE </label>
									<div class="col-md-7 padding-top-10">
										{{newarrivalReport.firstLineAshore}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showFirstLineAshore">
									<label class="col-md-5 control-label"> FIRST LINE
										ASHORE </label>
									<div class="col-md-7 padding-top-10">
										{{newarrivalReport.firstLineAshore}}</div>
								</div>
							</fieldset>
						</div>

						<!-- END -->
						
						<!-- ADDED BY SUNDAR FOR MAAGA PORT (PORT TARIFF _ MAAGA) -->

						<div class="col-sm-12" ng-if="newarrivalReport.portCode==='MAAGA'">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showArrivalSpeedBoatHrs">
									<label class="col-md-5 control-label" style="color: tomato;">
										ARRIVAL SPEEDBOAT HRS(QTY) </label>
									<div class="col-md-7 padding-top-10">
										{{newarrivalReport.arrivalSpeedBoatHrs}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showArrivalSpeedBoatHrs">
									<label class="col-md-5 control-label"> ARRIVAL SPEEDBOAT HRS(QTY) </label>
									<div class="col-md-7 padding-top-10">
										{{newarrivalReport.arrivalSpeedBoatHrs}}</div>
								</div>
							</fieldset>
						</div>

						<!-- END -->
						
						<!-- ADDED BY SUNDAR FOR INCCU PORT (INCCU - Report update) -- (PORT TARIFF NEW Request - INCCU - TT2500045) -->

						<div class="col-sm-12" ng-if="newarrivalReport.portCode==='INCCU'">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showNsdIdleBerthDate">
									<label class="col-md-5 control-label" style="color: tomato;">
										NSD IDLE BERTH </label>
									<div class="col-md-7 padding-top-10">
										{{newarrivalReport.nsdIdleBerthDate}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showNsdIdleBerthDate">
									<label class="col-md-5 control-label"> NSD IDLE BERTH </label>
									<div class="col-md-7 padding-top-10">
										{{newarrivalReport.nsdIdleBerthDate}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4">
									<div class="control-label">
										<label class="col-md-5 control-label"> NEAPING
											PRIORITY </label>
										<div class="col-md-6 control-label">
											<div class="radio radio-inline">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0"
													ng_model="newarrivalReport.neapingPriority" value="YES"
													name="neapingPriority"> <i></i> yes
												</label>
											</div>
											<div class="radio radio-inline">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0"
													ng_model="newarrivalReport.neapingPriority" value="NO"
													name="neapingPriority"> <i></i> No
												</label>
											</div>
										</div>
									</div>
								</div>
							</fieldset>
						</div>

						<div class="col-sm-12" ng-if="newarrivalReport.portCode==='INCCU'">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showNsdIdleUnBerthDate">
									<label class="col-md-5 control-label" style="color: tomato;">
										NSD IDLE UNBERTH </label>
									<div class="col-md-7 padding-top-10">
										{{newarrivalReport.nsdIdleUnBerthDate}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showNsdIdleUnBerthDate">
									<label class="col-md-5 control-label"> NSD IDLE UNBERTH
									</label>
									<div class="col-md-7 padding-top-10">
										{{newarrivalReport.nsdIdleUnBerthDate}}</div>
								</div>
							</fieldset>
						</div>

						<!-- ADDED BY JAWAHIR FOR ESTTI PORT (TT2500023) -->

						<div class="col-sm-12" ng-if="newarrivalReport.portCode==='ESTTI'">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showNumberOfRopesUsed">
									<label class="col-md-5 control-label" style="color: tomato;"> No of Ropes Used </label>
									<div class="col-md-7 padding-top-10">
										{{newarrivalReport.numberOfRopesUsed}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showNumberOfRopesUsed">
									<label class="col-md-5 control-label"> No of Ropes Used </label>
									<div class="col-md-7 padding-top-10">
										{{newarrivalReport.numberOfRopesUsed}}</div>
								</div>
							</fieldset>
						</div>

						<!-- END -->
						
						<!-- ADDED BY JAWAHIR FOR MYPKG PORT (TT2500034) -->
						
						<!-- <div class="col-sm-12" ng-if="newarrivalReport.portCode==='MYPKG'">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showAdditionalTugUsed">
									<label class="col-md-5 control-label" style="color: tomato;"> ADDITIONAL TUG USED </label>
									<div class="col-md-7 padding-top-10">
										{{newarrivalReport.additionalTugUsed}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showAdditionalTugUsed">
									<label class="col-md-5 control-label"> ADDITIONAL TUG USED </label>
									<div class="col-md-7 padding-top-10">
										{{newarrivalReport.additionalTugUsed}}</div>
								</div>
							</fieldset>
						</div> -->
						
						<!-- END -->

						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="changenoOfTugs">
									<label class="col-md-5 control-label" style="color: tomato;">
										No.of Tugs </label> <label class="col-md-7 control-label text-left">{{newarrivalReport.noOfTugs}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="!changenoOfTugs">
									<label class="col-md-5 control-label"> No.of Tugs </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.noOfTugs}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="changetug1">
									<label class="col-md-5 control-label" style="color: tomato;">
										Tug-1 </label> <label class="col-md-7 control-label text-left">{{newarrivalReport.tug1}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="!changetug1">
									<label class="col-md-5 control-label"> Tug-1 </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.tug1}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="changetug2">
									<label class="col-md-5 control-label" style="color: tomato;">
										Tug-2 </label> <label class="col-md-7 control-label text-left">{{newarrivalReport.tug2}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="!changetug2">
									<label class="col-md-5 control-label"> Tug-2 </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.tug2}}</label>
								</div>

							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="changetug3">
									<label class="col-md-5 control-label" style="color: tomato;">
										Tug-3 </label> <label class="col-md-7 control-label text-left">{{newarrivalReport.tug3}}</label>
								</div>


								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="!changetug3">
									<label class="col-md-5 control-label"> Tug-3 </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.tug3}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="changetug4">
									<label class="col-md-5 control-label" style="color: tomato;">
										Tug-4 </label> <label class="col-md-7 control-label text-left">{{newarrivalReport.tug4}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="!changetug4">
									<label class="col-md-5 control-label"> Tug-4 </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.tug4}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="changetugBirthTime">
									<label class="col-md-5 control-label" style="color: tomato;">
										Total Tug-Berthing Time </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.tugBirthTime}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="!changetugBirthTime">
									<label class="col-md-5 control-label"> Total
										Tug-Berthing Time </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.tugBirthTime}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4">
									<label class="col-md-5 control-label"> Comments </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.comments}}</label>
								</div>
								
								 <div class="form-group col-md-5 col-lg-4" >
						                      <div class="control-label" ng-if="newarrivalReport.port.indexOf('EGSOK') > -1">
						                     	
							                    <label class="col-md-5 control-label"> Tug Usage Overtime </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.tugOvertime}}</label>
						        	</div>
						      </div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="newarrivalReport.portCode==='CNSHA' || newarrivalReport.portCode==='CNNGB' || newarrivalReport.portCode==='CNDCB'
						|| newarrivalReport.portCode==='CNTAO' || newarrivalReport.portCode==='CNXMN'" >
									<label class="col-md-5 control-label" >
										Holiday : </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newarrivalReport.holiday}}</div>
								</div>
								
							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset>

<!-- 

								<div class="form-group col-md-5 col-lg-4">
									<label class="col-md-5 control-label"> Remarks </label>

									<div class="col-md-7">
										<label class="col-md-7 control-label text-left">{{newarrivalReport.remarks_first_approval}}</label>

									</div>
								</div>

								<div class="form-group col-md-5 col-lg-4">
									<label class="col-md-5 control-label">Cost Type</label>
									<div class="col-md-7">
										<label class="col-md-7 control-label text-left">{{newarrivalReport.cntype}}</label>


									</div>
								</div>

								<div class="form-group col-md-5 col-lg-4">
									<label class="col-md-5 control-label">Cost <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-7 control-label">
										<select class="form-control input-sm" name="birthNo" ng-model="arrivalReport.birthNo"  ng-options="hrs as hrs for hrs in berthNumberList">
										<option value="">--Select--</option>
									</select>

										<label class="col-md-7 control-label text-left">{{newarrivalReport.cost}}</label>


									</div>
								</div>
 -->
 
 					<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Remarks </label>

							<div class="col-md-7">
								<textarea rows="3" cols="20"
									ng-model="arrivalReport.remarks_first_approval"
									class="form-control input-sm"></textarea>
							</div>
						</div>

						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Cost Type <span style="color: red;">*</span></label>
							<div class="col-md-7">
								<selectivity list="cnTypeList" property="arrivalReport.cntype"
									id="cntype" object="cntype" required></selectivity>
							</div>
						</div>

						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Cost <span
								style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<!-- <select class="form-control input-sm" name="birthNo" ng-model="arrivalReport.birthNo"  ng-options="hrs as hrs for hrs in berthNumberList">
										<option value="">--Select--</option>
									</select> -->
								<input type="text" class="form-control input-sm" name="cost"
									disabled validation="required" friendly-name="Cost"
									ng-model="arrivalReport.cost">
							</div>
						</div>

							</fieldset>
						</div>
						<div class="col-sm-12 control-label">Note: To Calculate
							Total Tug-Berthing Time, Each Tug mins is rounded-off to 15 mins.
						</div>

						<div class="col-sm-12">
							<div class="panel panel-default">
								<div class="panel-heading">
									<strong>Bunker ROB</strong> / Event Date &amp; Time Details
								</div>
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
												<tr>
													<td class="text-center">Vessel Arrived Outer Harbour
														(EOSP) ON</td>
													<td class="text-center"
														ng-style="changeharbourDateFoQty ? {'color':'tomato'} : {}">{{newarrivalReport.harbourDateFoQty}}</td>
													<td class="text-center"
														ng-style="changeharbourDate ? {'color':'tomato'} : {}">{{newarrivalReport.harbourDate}}</td>
													<td class="text-center"
														ng-style="changeharbourDateDoQty ? {'color':'tomato'} : {}">{{newarrivalReport.harbourDateDoQty}}</td>
												</tr>
												<tr>
													<td class="text-center">Vessel Arrived Pilot Station
														ON</td>
													<td class="text-center"
														ng-style="changepilotStationDateFoQty ? {'color':'tomato'} : {}">{{newarrivalReport.pilotStationDateFoQty}}</td>
													<td class="text-center"
														ng-style="changepilotStationDate ? {'color':'tomato'} : {}">{{newarrivalReport.pilotStationDate}}</td>
													<td class="text-center"
														ng-style="changepilotStationDateDoQty ? {'color':'tomato'} : {}">{{newarrivalReport.pilotStationDateDoQty}}</td>
												</tr>
												<tr>
													<td class="text-center">Anchor Drop</td>
													<td class="text-center"
														ng-style="changeanchorDropFoQty ? {'color':'tomato'} : {}">{{newarrivalReport.anchorDropFoQty}}</td>
													<td class="text-center"
														ng-style="changeanchorDropDate ? {'color':'tomato'} : {}">{{newarrivalReport.anchorDropDate}}</td>
													<td class="text-center"
														ng-style="changeanchorDropDoQty ? {'color':'tomato'} : {}">{{newarrivalReport.anchorDropDoQty}}</td>
												</tr>
												<tr>
													<td class="text-center">Anchored ON</td>
													<td class="text-center"
														ng-style="changeanchoredDateFoQty ? {'color':'tomato'} : {}">{{newarrivalReport.anchoredDateFoQty}}</td>
													<td class="text-center"
														ng-style="changeanchoredDate ? {'color':'tomato'} : {}">{{newarrivalReport.anchoredDate}}</td>
													<td class="text-center"
														ng-style="changeanchoredDateDoQty ? {'color':'tomato'} : {}">{{newarrivalReport.anchoredDateDoQty}}</td>
												</tr>
												<tr>
													<td class="text-center">Anchor Aweigh</td>
													<td class="text-center"
														ng-style="changeanchoredAwayDateFoQty ? {'color':'tomato'} : {}">{{newarrivalReport.anchoredAwayDateFoQty}}</td>
													<td class="text-center"
														ng-style="changeanchoredAwayDate ? {'color':'tomato'} : {}">{{newarrivalReport.anchoredAwayDate}}</td>
													<td class="text-center"
														ng-style="changeanchoredAwayDateDoQty ? {'color':'tomato'} : {}">{{newarrivalReport.anchoredAwayDateDoQty}}</td>
												</tr>
												<tr>
													<td class="text-center">Pilot On Board ON</td>
													<td class="text-center"
														ng-style="changepilotOnBoardDateFoQty ? {'color':'tomato'} : {}">{{newarrivalReport.pilotOnBoardDateFoQty}}</td>
													<td class="text-center"
														ng-style="changepilotOnBoardDate ? {'color':'tomato'} : {}">{{newarrivalReport.pilotOnBoardDate}}</td>
													<td class="text-center"
														ng-style="changepilotOnBoardDateDoQty ? {'color':'tomato'} : {}">{{newarrivalReport.pilotOnBoardDateDoQty}}</td>
												</tr>
												<tr>
													<td class="text-center">Berthed ON</td>
													<td class="text-center"
														ng-style="changebirthedOnDateFoQty ? {'color':'tomato'} : {}">{{newarrivalReport.birthedOnDateFoQty}}</td>
													<td class="text-center"
														ng-style="changebirthedOnDate ? {'color':'tomato'} : {}">{{newarrivalReport.birthedOnDate}}</td>
													<td class="text-center"
														ng-style="changebirthedOnDateDoQty ? {'color':'tomato'} : {}">{{newarrivalReport.birthedOnDateDoQty}}</td>
												</tr>
												<tr>
													<td class="text-center">Pilot Away/FWE</td>
													<td class="text-center"
														ng-style="changepilotAwayFoQty ? {'color':'tomato'} : {}">{{newarrivalReport.pilotAwayFoQty}}</td>
													<td class="text-center"
														ng-style="changepilotAway ? {'color':'tomato'} : {}">{{newarrivalReport.pilotAway}}</td>
													<td class="text-center"
														ng-style="changepilotAwayDoQty ? {'color':'tomato'} : {}">{{newarrivalReport.pilotAwayDoQty}}</td>
												</tr>
											</tbody>
										</table>
									</div>
								</div>
							</div>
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
											ng_model="newarrivalReport.additionalTugUsed" value="YES"
											name="additionalTugUsed" disabled> <i></i> yes
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="newarrivalReport.additionalTugUsed" value="NO"
											name="additionalTugUsed" disabled> <i></i> No
										</label>
									</div>
								</div>

							</div>
						</div>

						<div class="col-sm-12"
							ng-if="newarrivalReport.additionalTugUsed == 'YES'"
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
													ng-model="newarrivalReport.tugsMand.mandTugsUsed"
													value="{{newarrivalReport.tugsMand.mandTugsUsed}}" ng-disabled="true"></td>
												<td class="text-center"><label class="i-checks">
														<input type="radio" class="radiobox style-0"
														ng_model="newarrivalReport.tugsMand.isBowThrustOpr" value="Y"
														name="isBowThrustOpr" disabled> <i></i> Yes
												</label> <label class="i-checks"> <input type="radio"
														class="radiobox style-0"
														ng_model="newarrivalReport.tugsMand.isBowThrustOpr" value="N"
														name="isBowThrustOpr" disabled> <i></i> No
												</label></td>
												<td class="text-center"><input type="number" style="text-align: center;"
													class="form-control input-sm"
													ng-model="newarrivalReport.tugsMand.bowThrustUsed"
													value="{{newarrivalReport.tugsMand.bowThrustUsed}}" ng-disabled="true"></td>
												<td class="text-center">
													<!-- <input type="text" class="form-control input-sm" ng-model="tugsMand.mandRemarks" value="{{tugsMand.mandRemarks}}"> -->
													<textarea class="form-control input-sm" rows="2" cols="105" style="text-align: center;"
														ng-model="newarrivalReport.tugsMand.mandRemarks"
														value="{{newarrivalReport.tugsMand.mandRemarks}}" readonly/></textarea>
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

						<div class="col-sm-12">
							<!-- <div class="panel-body">
								<div class="widget-body no-padding ">
									<div class="table-responsive ">
										<table class="table b-t b-light dataTable no-footer">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="width_30 text-center">Bunker</th>
													<th class="text-center"
														ng-repeat="bunkerType in newbunkerTypeList track by $index">{{bunkerType.bunkerDescription}}</th>
												</tr>
											</thead>
											<tbody>
												<tr>
													<td class="width_30 text-center">ROB</td>
													<td class="text-center" ng-if="showfuelquantityRate">
														<input type="text" class="form-control input-sm"
														ng-model="bunkerTypeList[0].quantityRate"
														style="color: tomato;" readonly>
													</td>
													<td class="text-center" ng-if="!showfuelquantityRate">
														<input type="text" class="form-control input-sm"
														ng-model="bunkerTypeList[0].quantityRate" readonly>
													</td>
													<td class="text-center" ng-if="showgasquantityRate"><input
														type="text" class="form-control input-sm"
														ng-model="bunkerTypeList[1].quantityRate"
														style="color: tomato;" readonly></td>
													<td class="text-center" ng-if="!showgasquantityRate">
														<input type="text" class="form-control input-sm"
														ng-model="bunkerTypeList[1].quantityRate" readonly>
													</td>
													<td class="text-center" ng-if="showwaterquantityRate">
														<input type="text" class="form-control input-sm"
														ng-model="bunkerTypeList[2].quantityRate"
														style="color: tomato;" readonly>
													</td>
													<td class="text-center" ng-if="!showwaterquantityRate">
														<input type="text" class="form-control input-sm"
														ng-model="bunkerTypeList[2].quantityRate" readonly>
													</td>
													<td class="text-center"
														ng-if="showmiscellaneousquantityRate"><input
														type="text" class="form-control input-sm"
														ng-model="bunkerTypeList[3].quantityRate"
														style="color: tomato;" readonly></td>
													<td class="text-center"
														ng-if="!showmiscellaneousquantityRate"><input
														type="text" class="form-control input-sm"
														ng-model="bunkerTypeList[3].quantityRate" readonly>
													</td>
													<td class="text-center" ng-if="showfobargingquantityrate">
														<input type="text" class="form-control input-sm"
														ng-model="bunkerTypeList[4].quantityRate"
														style="color: tomato;" readonly>
													</td>
													<td class="text-center" ng-if="!showfobargingquantityrate">
														<input type="text" class="form-control input-sm"
														ng-model="bunkerTypeList[4].quantityRate" readonly>
													</td>
													<td class="text-center" ng-if="showgobargingquantityrate">
														<input type="text" class="form-control input-sm"
														ng-model="bunkerTypeList[5].quantityRate"
														style="color: tomato;" readonly>
													</td>
													<td class="text-center" ng-if="!showgobargingquantityrate">
														<input type="text" class="form-control input-sm"
														ng-model="bunkerTypeList[5].quantityRate" readonly>
													</td>
													<td class="text-center" ng-if="showartilleryquantityRate">
														<input type="text" class="form-control input-sm"
														ng-model="bunkerTypeList[6].quantityRate"
														style="color: tomato;" readonly>
													</td>
													<td class="text-center" ng-if="!showartilleryquantityRate">
														<input type="text" class="form-control input-sm"
														ng-model="bunkerTypeList[6].quantityRate" readonly>
													</td>
													<td class="text-center" ng-if="showindustrialquantityrate">
														<input type="text" class="form-control input-sm"
														ng-model="bunkerTypeList[7].quantityRate"
														style="color: tomato;" readonly>
													</td>
													<td class="text-center" ng-if="!showindustrialquantityrate">
														<input type="text" class="form-control input-sm"
														ng-model="bunkerTypeList[7].quantityRate" readonly>
													</td>
												</tr>
											</tbody>
										</table>
									</div>
								</div>
							</div> -->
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
														ng-repeat="container in newcontainerList track by $index">
														{{container}}</td>
												</tr>
											</tbody>
										</table>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>

	<!-- ########################################################################################################################################################################## -->

	<div class="wrapper-md">
		<div class="panel panel-default panel-default-form">
			<div class="panel-body form-horizontal">
				<div class="col-md-12 text-center">
					<button class="btn btn-info" type="reset" class="btn btn-success"
						ng-click="toggleBlockold('old')">&nbsp;Old&nbsp;</button>
				</div>
				<br> <br>
				<div id="old">


					<div class="row m-t-sm">
						<div class="col-sm-12">
							<fieldset>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="changevesselName">
									<label class="col-md-5 control-label" style="color: tomato;">
										Vessel </label> <label class="col-md-7 control-label text-left">{{oldarrivalReport.vesselName}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!changevesselName">
									<label class="col-md-5 control-label"> Vessel </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.vesselName}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="changevoyageId">
									<label class="col-md-5 control-label" style="color: tomato;">
										Voyage </label> <label class="col-md-7 control-label text-left">{{oldarrivalReport.voyageId}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!changevoyageId">
									<label class="col-md-5 control-label"> Voyage </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.voyageId}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="changeport">
									<label class="col-md-5 control-label" style="color: tomato;">
										Port </label> <label class="col-md-7 control-label text-left">{{oldarrivalReport.port}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!changeport">
									<label class="col-md-5 control-label"> Port </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.port}}</label>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset>
								<div class="form-group col-md-5 col-lg-4" ng-if="changecallSign">
									<label class="col-md-5 control-label" style="color: tomato;">
										Call Sign </label> <label class="col-md-7 control-label text-left">{{oldarrivalReport.callSign}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!changecallSign">
									<label class="col-md-5 control-label"> Call Sign </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.callSign}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="changevesselFlag">
									<label class="col-md-5 control-label" style="color: tomato;">
										Vessel Flag </label> <label class="col-md-7 control-label text-left">{{oldarrivalReport.vesselFlag}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!changevesselFlag">
									<label class="col-md-5 control-label"> Vessel Flag </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.vesselFlag}}</label>
								</div>
							</fieldset>
						</div>
						<!-- <div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4"
									ng-if="changeharbourDate">
									<label class="col-md-5 control-label" style="color: tomato;">
										Vessel Arrived Outer Harbour(EOSP) ON </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.harbourDate}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!changeharbourDate">
									<label class="col-md-5 control-label"> Vessel Arrived
										Outer Harbour(EOSP) ON </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.harbourDate}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="changepilotStationDate">
									<label class="col-md-5 control-label" style="color: tomato;">
										Vessel Arrived Pilot Station ON </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.pilotStationDate}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!changepilotStationDate">
									<label class="col-md-5 control-label"> Vessel Arrived
										Pilot Station ON </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.pilotStationDate}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="changeanchoredDate">
									<label class="col-md-5 control-label" style="color: tomato;">
										Anchored ON </label> <label class="col-md-7 control-label text-left">{{oldarrivalReport.anchoredDate}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!changeanchoredDate">
									<label class="col-md-5 control-label"> Anchored ON </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.anchoredDate}}</label>
								</div>
							</fieldset>
						</div> -->
						<!-- <div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4"
									ng-if="changeanchoredAwayDate">
									<label class="col-md-5 control-label padding-top-10"
										style="color: tomato;"> Anchor Aweigh </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.anchoredAwayDate}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!changeanchoredAwayDate">
									<label class="col-md-5 control-label padding-top-10">
										Anchor Aweigh </label> <label class="col-md-7 control-label text-left">{{oldarrivalReport.anchoredAwayDate}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="changepilotOnBoardDate">
									<label class="col-md-5 control-label padding-top-10"
										style="color: tomato;"> Pilot On Board ON </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.pilotOnBoardDate}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!changepilotOnBoardDate">
									<label class="col-md-5 control-label padding-top-10">
										Pilot On Board ON </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.pilotOnBoardDate}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="changepilotAway">
									<label class="col-md-5 control-label padding-top-10"
										style="color: tomato;"> Pilot Away/FWE </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.pilotAway}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="!changepilotAway">
									<label class="col-md-5 control-label padding-top-10">
										Pilot Away/FWE </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.pilotAway}}</label>
								</div>


							</fieldset>
						</div> -->
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<!-- <div class="form-group col-md-5 col-lg-4"
									ng-if="changebirthedOnDate">
									<label class="col-md-5 control-label" style="color: tomato;">
										Berthed ON </label> <label class="col-md-7 control-label text-left">{{oldarrivalReport.birthedOnDate}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!changebirthedOnDate">
									<label class="col-md-5 control-label"> Berthed ON </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.birthedOnDate}}</label>
								</div> -->

								<div class="form-group col-md-5 col-lg-4" ng-if="changebirthNo">
									<label class="col-md-5 control-label" style="color: tomato;">Berth
										Number</label> <label class="col-md-7 control-label text-left">{{oldarrivalReport.birthNo}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!changebirthNo">
									<label class="col-md-5 control-label">Berth Number</label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.birthNo}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="changeforward">
									<label class="col-md-5 control-label" style="color: tomato;">Arrival
										Draft FWD</label> <label class="col-md-7 control-label text-left">{{oldarrivalReport.forward}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!changeforward">
									<label class="col-md-5 control-label">Arrival Draft FWD</label>
									<label class="col-md-7 control-label text-left">{{oldarrivalReport.forward}}</label>
								</div>

							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4" ng-if="changeafter">
									<label class="col-md-5 control-label" style="color: tomato;">Arrival
										Draft AFT</label> <label class="col-md-7 control-label text-left">{{oldarrivalReport.after}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!changeafter">
									<label class="col-md-5 control-label">Arrival Draft AFT</label>
									<label class="col-md-7 control-label text-left">{{oldarrivalReport.after}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="changeexpectDepartDate">
									<label class="col-md-5 control-label" style="color: tomato;">
										Expected Time of Departure </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.expectDepartDate}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!changeexpectDepartDate">
									<label class="col-md-5 control-label"> Expected Time of
										Departure </label> <label class="col-md-7 control-label text-left">{{oldarrivalReport.expectDepartDate}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="changeberthingDelay">
									<label class="col-md-5 control-label" style="color: tomato;">
										Berthing Delay </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.berthingDelay}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!changeberthingDelay">
									<label class="col-md-5 control-label"> Berthing Delay </label>

									<label class="col-md-7 control-label text-left">{{oldarrivalReport.berthingDelay}}</label>
								</div>

							</fieldset>
						</div>

						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4"
									ng-if="oldarrivalReport.portCode==='THLCH'">
									<label class="col-md-5 control-label"> Diesel Price </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{oldarrivalReport.dieselPrice}}</div>
								</div>
							</fieldset>
						</div>
						
						<!-- ADDED BY SUNDAR FOR ESVGO PORT (FLA & LLA - Spain Port) -->

						<div class="col-sm-12" ng-if="oldarrivalReport.portCode==='ESVGO'">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showFirstLineAshore">
									<label class="col-md-5 control-label" style="color: tomato;">
										FIRST LINE ASHORE </label>
									<div class="col-md-7 padding-top-10">
										{{oldarrivalReport.firstLineAshore}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showFirstLineAshore">
									<label class="col-md-5 control-label"> FIRST LINE
										ASHORE </label>
									<div class="col-md-7 padding-top-10">
										{{oldarrivalReport.firstLineAshore}}</div>
								</div>
							</fieldset>
						</div>

						<!-- END -->
						
						<!-- ADDED BY SUNDAR FOR MAAGA PORT (PORT TARIFF _ MAAGA) -->

						<div class="col-sm-12" ng-if="oldarrivalReport.portCode==='MAAGA'">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showArrivalSpeedBoatHrs">
									<label class="col-md-5 control-label" style="color: tomato;">
										ARRIVAL SPEEDBOAT HRS(QTY) </label>
									<div class="col-md-7 padding-top-10">
										{{oldarrivalReport.arrivalSpeedBoatHrs}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showArrivalSpeedBoatHrs">
									<label class="col-md-5 control-label"> ARRIVAL SPEEDBOAT HRS(QTY) </label>
									<div class="col-md-7 padding-top-10">
										{{oldarrivalReport.arrivalSpeedBoatHrs}}</div>
								</div>
							</fieldset>
						</div>

						<!-- END -->
						
						<!-- ADDED BY SUNDAR FOR INCCU PORT (INCCU - Report update) -- (PORT TARIFF NEW Request - INCCU - TT2500045) -->

						<div class="col-sm-12" ng-if="oldarrivalReport.portCode==='INCCU'">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showNsdIdleBerthDate">
									<label class="col-md-5 control-label" style="color: tomato;">
										NSD IDLE BERTH </label>
									<div class="col-md-7 padding-top-10">
										{{oldarrivalReport.nsdIdleBerthDate}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showNsdIdleBerthDate">
									<label class="col-md-5 control-label"> NSD IDLE BERTH </label>
									<div class="col-md-7 padding-top-10">
										{{oldarrivalReport.nsdIdleBerthDate}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4">
									<div class="control-label">
										<label class="col-md-5 control-label"> NEAPING
											PRIORITY </label>
										<div class="col-md-6 control-label">
											<div class="radio radio-inline">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0"
													ng_model="oldarrivalReport.neapingPriority" value="YES"
													name="neapingPriority"> <i></i> yes
												</label>
											</div>
											<div class="radio radio-inline">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0"
													ng_model="oldarrivalReport.neapingPriority" value="NO"
													name="neapingPriority"> <i></i> No
												</label>
											</div>
										</div>
									</div>
								</div>
							</fieldset>
						</div>

						<div class="col-sm-12" ng-if="oldarrivalReport.portCode==='INCCU'">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showNsdIdleUnBerthDate">
									<label class="col-md-5 control-label" style="color: tomato;">
										NSD IDLE UNBERTH </label>
									<div class="col-md-7 padding-top-10">
										{{oldarrivalReport.nsdIdleUnBerthDate}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showNsdIdleUnBerthDate">
									<label class="col-md-5 control-label"> NSD IDLE UNBERTH
									</label>
									<div class="col-md-7 padding-top-10">
										{{oldarrivalReport.nsdIdleUnBerthDate}}</div>
								</div>
							</fieldset>
						</div>

						<!-- ADDED BY JAWAHIR FOR ESTTI PORT (TT2500023) -->

						<div class="col-sm-12" ng-if="oldarrivalReport.portCode==='ESTTI'">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showNumberOfRopesUsed">
									<label class="col-md-5 control-label" style="color: tomato;"> No of Ropes Used </label>
									<div class="col-md-7 padding-top-10">
										{{oldarrivalReport.numberOfRopesUsed}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showNumberOfRopesUsed">
									<label class="col-md-5 control-label"> No of Ropes Used </label>
									<div class="col-md-7 padding-top-10">
										{{oldarrivalReport.numberOfRopesUsed}}</div>
								</div>
							</fieldset>
						</div>

						<!-- END -->

						<!-- ADDED BY JAWAHIR FOR MYPKG PORT (TT2500034) -->

						<div class="col-sm-12" ng-if="oldarrivalReport.portCode==='MYPKG'">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showAdditionalTugUsed">
									<label class="col-md-5 control-label" style="color: tomato;"> ADDITIONAL TUG USED </label>
									<div class="col-md-7 padding-top-10">
										{{oldarrivalReport.additionalTugUsed}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showAdditionalTugUsed">
									<label class="col-md-5 control-label"> ADDITIONAL TUG USED </label>
									<div class="col-md-7 padding-top-10">
										{{oldarrivalReport.additionalTugUsed}}</div>
								</div>
							</fieldset>
						</div>

						<!-- END -->

						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="changenoOfTugs">
									<label class="col-md-5 control-label" style="color: tomato;">
										No.of Tugs </label> <label class="col-md-7 control-label text-left">{{oldarrivalReport.noOfTugs}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="!changenoOfTugs">
									<label class="col-md-5 control-label"> No.of Tugs </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.noOfTugs}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="changetug1">
									<label class="col-md-5 control-label" style="color: tomato;">
										Tug-1 </label> <label class="col-md-7 control-label text-left">{{oldarrivalReport.tug1}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="!changetug1">
									<label class="col-md-5 control-label"> Tug-1 </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.tug1}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="changetug2">
									<label class="col-md-5 control-label" style="color: tomato;">
										Tug-2 </label> <label class="col-md-7 control-label text-left">{{oldarrivalReport.tug2}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="!changetug2">
									<label class="col-md-5 control-label"> Tug-2 </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.tug2}}</label>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="changetug3">
									<label class="col-md-5 control-label" style="color: tomato;">
										Tug-3 </label> <label class="col-md-7 control-label text-left">{{oldarrivalReport.tug3}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="!changetug3">
									<label class="col-md-5 control-label"> Tug-3 </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.tug3}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="changetug4">
									<label class="col-md-5 control-label" style="color: tomato;">
										Tug-4 </label> <label class="col-md-7 control-label text-left">{{oldarrivalReport.tug4}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="!changetug4">
									<label class="col-md-5 control-label"> Tug-4 </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.tug4}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="changetugBirthTime">
									<label class="col-md-5 control-label" style="color: tomato;">
										Total Tug-Berthing Time </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.tugBirthTime}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="!changetugBirthTime">
									<label class="col-md-5 control-label"> Total
										Tug-Berthing Time </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.tugBirthTime}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4">
									<label class="col-md-5 control-label"> Comments </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.comments}}</label>
								</div>
								
									 <div class="form-group col-md-5 col-lg-4" >
						                      <div class="control-label" ng-if="oldarrivalReport.port.indexOf('EGSOK') > -1">
						                     	
							                    <label class="col-md-5 control-label"> Tug Usage Overtime </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.tugOvertime}}</label>
						        	</div>
						      </div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="oldarrivalReport.portCode==='CNSHA' || oldarrivalReport.portCode==='CNNGB' || oldarrivalReport.portCode==='CNDCB'
						|| oldarrivalReport.portCode==='CNTAO' || oldarrivalReport.portCode==='CNXMN'" >
									<label class="col-md-5 control-label" >
										Holiday : </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{oldarrivalReport.holiday}}</div>
								</div>
							</fieldset>
						</div>

						<div class="col-sm-12">
							<div class="panel panel-default">
								<div class="panel-heading">
									<strong>Bunker ROB</strong> / Event Date &amp; Time Details
								</div>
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
												<tr>
													<td class="text-center">Vessel Arrived Outer Harbour
														(EOSP) ON</td>
													<td class="text-center"
														ng-style="changeharbourDateFoQty ? {'color':'tomato'} : {}">{{oldarrivalReport.harbourDateFoQty}}</td>
													<td class="text-center"
														ng-style="changeharbourDate ? {'color':'tomato'} : {}">{{oldarrivalReport.harbourDate}}</td>
													<td class="text-center"
														ng-style="changeharbourDateDoQty ? {'color':'tomato'} : {}">{{oldarrivalReport.harbourDateDoQty}}</td>
												</tr>
												<tr>
													<td class="text-center">Vessel Arrived Pilot Station
														ON</td>
													<td class="text-center"
														ng-style="changepilotStationDateFoQty ? {'color':'tomato'} : {}">{{oldarrivalReport.pilotStationDateFoQty}}</td>
													<td class="text-center"
														ng-style="changepilotStationDate ? {'color':'tomato'} : {}">{{oldarrivalReport.pilotStationDate}}</td>
													<td class="text-center"
														ng-style="changepilotStationDateDoQty ? {'color':'tomato'} : {}">{{oldarrivalReport.pilotStationDateDoQty}}</td>
												</tr>
												<tr>
													<td class="text-center">Anchor Drop</td>
													<td class="text-center"
														ng-style="changeanchorDropFoQty ? {'color':'tomato'} : {}">{{oldarrivalReport.anchorDropFoQty}}</td>
													<td class="text-center"
														ng-style="changeanchorDropDate ? {'color':'tomato'} : {}">{{oldarrivalReport.anchorDropDate}}</td>
													<td class="text-center"
														ng-style="changeanchorDropDoQty ? {'color':'tomato'} : {}">{{oldarrivalReport.anchorDropDoQty}}</td>
												</tr>
												<tr>
													<td class="text-center">Anchored ON</td>
													<td class="text-center"
														ng-style="changeanchoredDateFoQty ? {'color':'tomato'} : {}">{{oldarrivalReport.anchoredDateFoQty}}</td>
													<td class="text-center"
														ng-style="changeanchoredDate ? {'color':'tomato'} : {}">{{oldarrivalReport.anchoredDate}}</td>
													<td class="text-center"
														ng-style="changeanchoredDateDoQty ? {'color':'tomato'} : {}">{{oldarrivalReport.anchoredDateDoQty}}</td>
												</tr>
												<tr>
													<td class="text-center">Anchor Aweigh</td>
													<td class="text-center"
														ng-style="changeanchoredAwayDateFoQty ? {'color':'tomato'} : {}">{{oldarrivalReport.anchoredAwayDateFoQty}}</td>
													<td class="text-center"
														ng-style="changeanchoredAwayDate ? {'color':'tomato'} : {}">{{oldarrivalReport.anchoredAwayDate}}</td>
													<td class="text-center"
														ng-style="changeanchoredAwayDateDoQty ? {'color':'tomato'} : {}">{{oldarrivalReport.anchoredAwayDateDoQty}}</td>
												</tr>
												<tr>
													<td class="text-center">Pilot On Board ON</td>
													<td class="text-center"
														ng-style="changepilotOnBoardDateFoQty ? {'color':'tomato'} : {}">{{oldarrivalReport.pilotOnBoardDateFoQty}}</td>
													<td class="text-center"
														ng-style="changepilotOnBoardDate ? {'color':'tomato'} : {}">{{oldarrivalReport.pilotOnBoardDate}}</td>
													<td class="text-center"
														ng-style="changepilotOnBoardDateDoQty ? {'color':'tomato'} : {}">{{oldarrivalReport.pilotOnBoardDateDoQty}}</td>
												</tr>
												<tr>
													<td class="text-center">Berthed ON</td>
													<td class="text-center"
														ng-style="changebirthedOnDateFoQty ? {'color':'tomato'} : {}">{{oldarrivalReport.birthedOnDateFoQty}}</td>
													<td class="text-center"
														ng-style="changebirthedOnDate ? {'color':'tomato'} : {}">{{oldarrivalReport.birthedOnDate}}</td>
													<td class="text-center"
														ng-style="changebirthedOnDateDoQty ? {'color':'tomato'} : {}">{{oldarrivalReport.birthedOnDateDoQty}}</td>
												</tr>
												<tr>
													<td class="text-center">Pilot Away/FWE</td>
													<td class="text-center"
														ng-style="changepilotAwayFoQty ? {'color':'tomato'} : {}">{{oldarrivalReport.pilotAwayFoQty}}</td>
													<td class="text-center"
														ng-style="changepilotAway ? {'color':'tomato'} : {}">{{oldarrivalReport.pilotAway}}</td>
													<td class="text-center"
														ng-style="changepilotAwayDoQty ? {'color':'tomato'} : {}">{{oldarrivalReport.pilotAwayDoQty}}</td>
												</tr>
											</tbody>
										</table>
									</div>
								</div>
							</div>
						</div>


						<div class="col-sm-12 control-label">Note: To Calculate
							Total Tug-Berthing Time, Each Tug mins is rounded-off to 15 mins.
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
											ng_model="oldarrivalReport.additionalTugUsed" value="YES"
											name="additionalTugUsed" disabled> <i></i> yes
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="oldarrivalReport.additionalTugUsed" value="NO"
											name="additionalTugUsed" disabled> <i></i> No
										</label>
									</div>
								</div>

							</div>
						</div>

						<div class="col-sm-12"
							ng-if="oldarrivalReport.additionalTugUsed == 'YES'"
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
													ng-model="oldarrivalReport.tugsMand.mandTugsUsed"
													value="{{oldarrivalReport.tugsMand.mandTugsUsed}}" ng-disabled="true"></td>
												<td class="text-center"><label class="i-checks">
														<input type="radio" class="radiobox style-0"
														ng_model="oldarrivalReport.tugsMand.isBowThrustOpr" value="Y"
														name="isBowThrustOpr" disabled> <i></i> Yes
												</label> <label class="i-checks"> <input type="radio"
														class="radiobox style-0"
														ng_model="oldarrivalReport.tugsMand.isBowThrustOpr" value="N"
														name="isBowThrustOpr" disabled> <i></i> No
												</label></td>
												<td class="text-center"><input type="number" style="text-align: center;"
													class="form-control input-sm"
													ng-model="oldarrivalReport.tugsMand.bowThrustUsed"
													value="{{oldarrivalReport.tugsMand.bowThrustUsed}}" ng-disabled="true"></td>
												<td class="text-center">
													<!-- <input type="text" class="form-control input-sm" ng-model="tugsMand.mandRemarks" value="{{tugsMand.mandRemarks}}"> -->
													<textarea class="form-control input-sm" rows="2" cols="105" style="text-align: center;"
														ng-model="oldarrivalReport.tugsMand.mandRemarks"
														value="{{oldarrivalReport.tugsMand.mandRemarks}}" readonly/></textarea>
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
							<div class="panel-body">
								<div class="widget-body no-padding ">
									<div class="table-responsive ">
										<table class="table b-t b-light dataTable no-footer">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="width_30 text-center">Bunker</th>
													<th class="text-center"
														ng-repeat="bunkerType in oldbunkerTypeList track by $index">{{bunkerType.bunkerDescription}}</th>
												</tr>
											</thead>
											<tbody>
												<tr>
													<td class="width_30 text-center">ROB</td>
													<td class="text-center" ng-if="showfuelquantityRate">
														<input type="text" class="form-control input-sm"
														ng-model="oldbunkerTypeList[0].quantityRate"
														style="color: tomato;" readonly>
													</td>
													<td class="text-center" ng-if="!showfuelquantityRate">
														<input type="text" class="form-control input-sm"
														ng-model="oldbunkerTypeList[0].quantityRate" readonly>
													</td>
													<td class="text-center" ng-if="showgasquantityRate"><input
														type="text" class="form-control input-sm"
														ng-model="oldbunkerTypeList[1].quantityRate"
														style="color: tomato;" readonly></td>
													<td class="text-center" ng-if="!showgasquantityRate">
														<input type="text" class="form-control input-sm"
														ng-model="oldbunkerTypeList[1].quantityRate" readonly>
													</td>
													<td class="text-center" ng-if="showwaterquantityRate">
														<input type="text" class="form-control input-sm"
														ng-model="oldbunkerTypeList[2].quantityRate"
														style="color: tomato;" readonly>
													</td>
													<td class="text-center" ng-if="!showwaterquantityRate">
														<input type="text" class="form-control input-sm"
														ng-model="oldbunkerTypeList[2].quantityRate" readonly>
													</td>
													<td class="text-center"
														ng-if="showmiscellaneousquantityRate"><input
														type="text" class="form-control input-sm"
														ng-model="oldbunkerTypeList[3].quantityRate"
														style="color: tomato;" readonly></td>
													<td class="text-center"
														ng-if="!showmiscellaneousquantityRate"><input
														type="text" class="form-control input-sm"
														ng-model="oldbunkerTypeList[3].quantityRate" readonly>
													</td>
													<td class="text-center" ng-if="showfobargingquantityrate">
														<input type="text" class="form-control input-sm"
														ng-model="oldbunkerTypeList[4].quantityRate"
														style="color: tomato;" readonly>
													</td>
													<td class="text-center" ng-if="!showfobargingquantityrate">
														<input type="text" class="form-control input-sm"
														ng-model="oldbunkerTypeList[4].quantityRate" readonly>
													</td>
													<td class="text-center" ng-if="showgobargingquantityrate">
														<input type="text" class="form-control input-sm"
														ng-model="oldbunkerTypeList[5].quantityRate"
														style="color: tomato;" readonly>
													</td>
													<td class="text-center" ng-if="!showgobargingquantityrate">
														<input type="text" class="form-control input-sm"
														ng-model="oldbunkerTypeList[5].quantityRate" readonly>
													</td>
													<td class="text-center" ng-if="showartilleryquantityRate">
														<input type="text" class="form-control input-sm"
														ng-model="oldbunkerTypeList[6].quantityRate"
														style="color: tomato;" readonly>
													</td>
													<td class="text-center" ng-if="!showartilleryquantityRate">
														<input type="text" class="form-control input-sm"
														ng-model="oldbunkerTypeList[6].quantityRate" readonly>
													</td>
													<td class="text-center" ng-if="showindustrialquantityrate">
														<input type="text" class="form-control input-sm"
														ng-model="oldbunkerTypeList[7].quantityRate"
														style="color: tomato;" readonly>
													</td>
													<td class="text-center" ng-if="!showindustrialquantityrate">
														<input type="text" class="form-control input-sm"
														ng-model="oldbunkerTypeList[7].quantityRate" readonly>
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
														ng-repeat="container in oldcontainerList track by $index">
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
							<button class="btn btn-success"
								ng-click="secondapprove(newarrivalReport)" type="button" ng-disabled="isSubmitCheck">Submit</button>

							<!-- <button class="btn btn-success"
								ng-click="secondreject(newarrivalReport)" type="button">Reject</button>
 -->

							<button class="btn btn-danger" type="reset"
								class="btn btn-success" ng-click="cancel()">
								<i class="fa fa-arrow-left"></i> Back
							</button>


						</div>
					</div>
				</div>
			</div>
		</div>
	</div>

	<script type="text/ng-template"
		id="vesselarrivalestimatepopupdialogbox">

<div class="modal-header bold"> Estimation Details </div>
<div class="row">
   <legend> <bold style="
    color: red;
">Note :Unless otherwise you reject the correction the corrected values will be persisted.
 Balance shows as Zero, since there is no difference in amount before and after correction. </bold> </legend>
 <div class="col-lg-12">
  <div class="col-lg-12">  
  <div class="table-responsive tr-fixed">

   <table border=1 cellspacing=0 cellpadding=0
              bordercolor="#808080"
              class="table table-striped table-hover dataTable no-footer booksfixed">
       <thead class="tr-thead dataTables-Main-Head">

        <tr>
<th class="width_6">Charter Hire Cost</th>
<th class="width_6">Estimate amount</th>
<th class="width_6">After Correction amount</th>
<th class="width_6">Balance</th>

           </tr>
       </thead>
      
       <tbody class="tr-tbody" >
        <tr>
<td>Charter Hire Cost</td> 
<td class="width_6 padding-text-align text-left "  >
            <span>{{estimatescharterHireCost.charterHireCost}}</span>            
         </td>
         <td class="width_6 padding-text-align text-left " >
            <span>{{estimatescharterHireCost.charterHireCostcrt}}</span>            
         </td>
  			<td class="width_6 padding-text-align text-center " >
            <span>{{estimatescharterHireCost.charterHireCostbalance}}</span>            
         </td>
  		
        </tr>

     
       </tbody>
 
    </table>

   </div> 
  </div>
<div class="col-lg-12">  
</div>
<div class="col-lg-12" style="
    padding-top: 3%;
">  
  <div class="table-responsive tr-fixed">

   <table border=1 cellspacing=0 cellpadding=0
              bordercolor="#808080"
              class="table table-striped table-hover dataTable no-footer booksfixed">
       <thead class="tr-thead dataTables-Main-Head">

        <tr>
<th class="width_6">Bunker Fo Cost</th>
<th class="width_6">Estimate amount</th>
<th class="width_6">After Correction amount</th>
<th class="width_6">Balance</th>

           </tr>
       </thead>
      
       <tbody class="tr-tbody" >
        <tr>
<td>Bunker FO Cost</td> 
<td class="width_6 padding-text-align text-left "  >
            <span>{{estimatesbunkerFOCost.fuelOilCost}}</span>            
         </td>
         <td class="width_6 padding-text-align text-left " >
            <span>{{estimatesbunkerFOCost.fuelOilCostcrt}}</span>            
         </td>
  			<td class="width_6 padding-text-align text-center " >
            <span>{{estimatesbunkerFOCost.fuelOilCostbalance}}</span>            
         </td>
  		
        </tr>

     
       </tbody>
 
    </table>

   </div> 
  </div>


<div class="col-lg-12" style="
    padding-top: 3%;
">  
  <div class="table-responsive tr-fixed">

   <table border=1 cellspacing=0 cellpadding=0
              bordercolor="#808080"
              class="table table-striped table-hover dataTable no-footer booksfixed">
       <thead class="tr-thead dataTables-Main-Head">

        <tr>
<th class="width_6">Bunker GO Cost</th>
<th class="width_6">Estimate amount</th>
<th class="width_6">After Correction amount</th>
<th class="width_6">Balance</th>

           </tr>
       </thead>
      
       <tbody class="tr-tbody" >
        <tr>
<td>Bunker GO Cost</td> 
<td class="width_6 padding-text-align text-left "  >
            <span>{{estimatesbunkerGOCost.gasOilCost}}</span>            
         </td>
         <td class="width_6 padding-text-align text-left " >
            <span>{{estimatesbunkerGOCost.gasOilCostcrt}}</span>            
         </td>
  			<td class="width_6 padding-text-align text-center " >
            <span>{{estimatesbunkerGOCost.gasOilCostbalance}}</span>            
         </td>
  		
        </tr>

     
       </tbody>
 
    </table>

   </div> 
  </div>


<div class="col-lg-12" style="
    padding-top: 3%;
">  
  <div class="table-responsive tr-fixed">

   <table border=1 cellspacing=0 cellpadding=0
              bordercolor="#808080"
              class="table table-striped table-hover dataTable no-footer booksfixed">
       <thead class="tr-thead dataTables-Main-Head">

        <tr>
<th class="width_6">Port Cost</th>
<th class="width_6">Estimate amount</th>
<th class="width_6">After Correction amount</th>
<th class="width_6">Balance</th>

           </tr>
       </thead>
      
       <tbody class="tr-tbody" >
        <tr ng-repeat="slotCostDtl in portCostList">
<td>Port Cost</td> 
<td class="width_6 padding-text-align text-left "  >
            <span>{{slotCostDtl.bcAmount}}</span>            
         </td>
         <td class="width_6 padding-text-align text-left " >
            <span>{{slotCostDtl.bcAmountcrt}}</span>            
         </td>
  			<td class="width_6 padding-text-align text-center " >
            <span>{{slotCostDtl.bcAmountbal}}</span>            
         </td>
  		
        </tr>

     
       </tbody>
 
    </table>

   </div> 
  </div>

 </div> 
</div>
 

<div class="modal-footer">

             <button class="btn btn-info" type="button" ng-click="confirm()" ng-disabled="newarrivalReport.isCheck">Approve</button>

 <button class="btn btn-danger" type="button" ng-click="reject()">Reject</button>
</div>
 </script>