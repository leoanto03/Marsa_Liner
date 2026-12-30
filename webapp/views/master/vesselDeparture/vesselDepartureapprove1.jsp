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

<!-- ######################################################################################################################## -->
<div class="row form-actions"></div>

<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body form-horizontal">
			<div class="col-md-12 text-center">
				<button class="btn btn-info" type="reset" class="btn btn-success"
					ng-click="toggleBlocknew('new')"">New</button>
			</div>
			<div id="new">

				<form name="newdepartureReportForm" method="post"
					class="form-horizontal" novalidate>
					<div class="row m-t-sm">
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4">
									<label class="col-md-5 control-label"> Correction
										Departure id </label> <label class="col-md-7 control-label text-left">{{correctionReqId}}</label>
								</div>

							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4">
									<label class="col-md-5 control-label"> Vessel </label> <label
										class="col-md-7 control-label text-left">{{newdepartureReport.vesselName}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4">
									<label class="col-md-5 control-label"> Voyage </label> <label
										class="col-md-7 control-label text-left">{{newdepartureReport.voyageId}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4">
									<label class="col-md-5 control-label"> Port </label> <label
										class="col-md-7 control-label text-left">{{newdepartureReport.port}}</label>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<!-- <div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Tug Unberthing Time </label>
							<div class="col-md-6 control-label">
								<bootstraptimepicker  property="newdepartureReport.tugUnBirthTime" id="tug_birthing_id"></bootstraptimepicker>
						</div>
						</div> -->

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showdepartureDate">
									<label class="col-md-5 control-label" style="color: tomato;">
										Departure Date </label>
									<div class="col-md-7 padding-top-10">
										{{newdepartureReport.departureDate}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showdepartureDate">
									<label class="col-md-5 control-label"> Departure Date </label>
									<div class="col-md-7 padding-top-10">
										{{newdepartureReport.departureDate}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showcommencedLoading">
									<label class="col-md-5 control-label" style="color: tomato;">
										Commenced Loading </label>
									<div class="col-md-7 padding-top-10">
										{{newdepartureReport.commencedLoading}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showcommencedLoading">
									<label class="col-md-5 control-label"> Commenced
										Loading </label>
									<div class="col-md-7 padding-top-10">
										{{newdepartureReport.commencedLoading}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showcompletedLoading">
									<label class="col-md-5 control-label" style="color: tomato;">
										Completed Loading </label>
									<div class="col-md-7 padding-top-10">
										{{newdepartureReport.completedLoading}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showcompletedLoading">
									<label class="col-md-5 control-label"> Completed
										Loading </label>
									<div class="col-md-7 padding-top-10">
										{{newdepartureReport.completedLoading}}</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showcommencedDischarge">
									<label class="col-md-5 control-label" style="color: tomato;">
										Commenced Discharge </label>
									<div class="col-md-7 padding-top-10">
										{{newdepartureReport.commencedDischarge}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showcommencedDischarge">
									<label class="col-md-5 control-label"> Commenced
										Discharge </label>
									<div class="col-md-7 padding-top-10">
										{{newdepartureReport.commencedDischarge}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showpobForSailing">
									<label class="col-md-5 control-label" style="color: tomato;">
										P.O.B for Sailing </label>
									<div class="col-md-7 padding-top-10">
										{{newdepartureReport.pobForSailing}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showpobForSailing">
									<label class="col-md-5 control-label"> P.O.B for
										Sailing </label>
									<div class="col-md-7 padding-top-10">
										{{newdepartureReport.pobForSailing}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showvesselReadyForSail">
									<label class="col-md-5 control-label" style="color: tomato;">
										Vessel Ready for Sailing </label>
									<div class="col-md-7 padding-top-10">
										{{newdepartureReport.vesselReadyForSail}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showvesselReadyForSail">
									<label class="col-md-5 control-label"> Vessel Ready for
										Sailing </label>
									<div class="col-md-7 padding-top-10">
										{{newdepartureReport.vesselReadyForSail}}</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showcompletedDischarge">
									<label class="col-md-5 control-label" style="color: tomato;">
										Completed Discharge </label>
									<div class="col-md-7 padding-top-10">
										{{newdepartureReport.completedDischarge}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showcompletedDischarge">
									<label class="col-md-5 control-label"> Completed
										Discharge </label>
									<div class="col-md-7 padding-top-10">
										{{newdepartureReport.completedDischarge}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="showcosp">
									<label class="col-md-5 control-label" style="color: tomato;">Commencement
										of Sea Passage(COSP)</label>
									<div class="col-md-7 padding-top-10">
										{{newdepartureReport.cosp}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="!showcosp">
									<label class="col-md-5 control-label">Commencement of
										Sea Passage(COSP)</label>
									<div class="col-md-7 padding-top-10">
										{{newdepartureReport.cosp}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showvesselUnberthed">
									<label class="col-md-5 control-label" style="color: tomato;">
										Vessel Unberthed </label>
									<div class="col-md-7 padding-top-10">
										{{newdepartureReport.vesselUnberthed}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showvesselUnberthed">
									<label class="col-md-5 control-label"> Vessel Unberthed
									</label>
									<div class="col-md-7 padding-top-10">
										{{newdepartureReport.vesselUnberthed}}</div>
								</div>

							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="showsailingDelay">
									<label class="col-md-5 control-label" style="color: tomato;">
										Sailing Delay </label>
									<div class="col-md-3 padding-top-10">
										<!-- <select class="form-control input-sm" name="sailingDelayHrs" ng-model="newdepartureReport.sailingDelayHrs"  ng-options="hrs as hrs for hrs in hourList">
										<option value="">--Select--</option>
									</select><span>&nbsp;&nbsp;Hour</span> -->
										{{newdepartureReport.sailingDelay}}
									</div>
									<!-- <div class="col-md-3">
								<select class="form-control input-sm" name="sailingDelayMin" ng-model="newdepartureReport.sailingDelayMin"  ng-options="min as min for min in minuteList">
								<option value="">--Select--</option>
								</select><span>&nbsp;&nbsp;Mins</span>
							</div> -->
								</div>

								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="!showsailingDelay">
									<label class="col-md-5 control-label"> Sailing Delay </label>
									<div class="col-md-3 padding-top-10">
										<!-- <select class="form-control input-sm" name="sailingDelayHrs" ng-model="newdepartureReport.sailingDelayHrs"  ng-options="hrs as hrs for hrs in hourList">
										<option value="">--Select--</option>
									</select><span>&nbsp;&nbsp;Hour</span> -->
										{{newdepartureReport.sailingDelay}}
									</div>
									<!-- <div class="col-md-3">
								<select class="form-control input-sm" name="sailingDelayMin" ng-model="newdepartureReport.sailingDelayMin"  ng-options="min as min for min in minuteList">
								<option value="">--Select--</option>
								</select><span>&nbsp;&nbsp;Mins</span>
							</div> -->
								</div>

								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="showvesselRelatedDelay">
									<label class="col-md-5 control-label" style="color: tomato;">
										Vessel Related Delay </label>
									<div class="col-md-3 padding-top-10">
										{{newdepartureReport.vesselRelatedDelay}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="!showvesselRelatedDelay">
									<label class="col-md-5 control-label"> Vessel Related
										Delay </label>
									<div class="col-md-3 padding-top-10">
										{{newdepartureReport.vesselRelatedDelay}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="showoperationalDelay">
									<label class="col-md-5 control-label" style="color: tomato;">
										Operational Delay </label>
									<div class="col-md-3 padding-top-10">
										{{newdepartureReport.operationalDelay}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="!showoperationalDelay">
									<label class="col-md-5 control-label"> Operational
										Delay </label>
									<div class="col-md-3 padding-top-10">
										{{newdepartureReport.operationalDelay}}</div>
								</div>


							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4" ng-if="shownextport">
									<label class="col-md-5 control-label" style="color: tomato;">
										Next Port </label>

									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.nextport}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="!shownextport">
									<label class="col-md-5 control-label"> Next Port </label>

									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.nextport}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="showdftAft">
									<label class="col-md-5 control-label" style="color: tomato;">Draft
										Aft</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.dftAft}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showdftAft">
									<label class="col-md-5 control-label">Draft Aft</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.dftAft}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="showdftFwd">
									<label class="col-md-5 control-label" style="color: tomato;">Draft
										Fwd</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.dftFwd}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showdftFwd">
									<label class="col-md-5 control-label">Draft Fwd</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.dftFwd}}</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showetaNextPort">
									<label class="col-md-5 control-label" style="color: tomato;">
										ETA Next Port </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.etaNextPort}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showetaNextPort">
									<label class="col-md-5 control-label"> ETA Next Port </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.etaNextPort}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="showspeed">
									<label class="col-md-5 control-label" style="color: tomato;">
										Speed </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.speed}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showspeed">
									<label class="col-md-5 control-label"> Speed </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.speed}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showmiscellaneousCost">
									<label class="col-md-5 control-label" style="color: tomato;">Miscellaneous
										Cost</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.miscellaneousCost}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showmiscellaneousCost">
									<label class="col-md-5 control-label">Miscellaneous
										Cost</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.miscellaneousCost}}</div>
								</div>

							</fieldset>
						</div>

						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showhatchCoverMoves">
									<label class="col-md-5 control-label" style="color: tomato;">No
										of Hatches</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.hatchCoverMoves}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showhatchCoverMoves">
									<label class="col-md-5 control-label">No of Hatches</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.hatchCoverMoves}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showtotalHatchCoverMoves">
									<label class="col-md-5 control-label" style="color: tomato;">Total
										Hatch Cover Moves</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.totalHatchCoverMoves}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showtotalHatchCoverMoves">
									<label class="col-md-5 control-label">Total Hatch Cover
										Moves</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.totalHatchCoverMoves}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="showgearBox">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											Gearbox </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.gearBox}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showgearBox">
									<div class="control-label">
										<label class="col-md-5 control-label"> Gearbox </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.gearBox}}</div>
									</div>
								</div>
							</fieldset>
						</div>

						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showportStayHours">
									<div class="form-group">
										<label class="col-md-5 control-label" style="color: tomato;">Port
											Stay </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.portStayDays}}
											Days {{newdepartureReport.portStayHours}} Hours</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showportStayHours">
									<div class="form-group">
										<label class="col-md-5 control-label">Port Stay </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.portStayDays}}
											Days {{newdepartureReport.portStayHours}} Hours</div>
									</div>
								</div>

								<!-- <div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">No of Tugs for
								Sailing</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="newdepartureReport.noOfTugsForSailing"
									value="{{newdepartureReport.noOfTugsForSailing}}">
							<select class="form-control input-sm" ng-model="newdepartureReport.noOfTugsForSailing">
          				   		<option ng-repeat="tugNo in  noOfTugsForSailingList" value="{{tugNo}}"> {{tugNo}}</option>
          				   </select> 
          				   
							</div>
						</div> -->

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showancillaries">
									<label class="col-md-5 control-label" style="color: tomato;">No.
										Of Auxillaries</label>

									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.ancillaries}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showancillaries">
									<label class="col-md-5 control-label">No. Of
										Auxillaries</label>

									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.ancillaries}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="showslotLoss">
									<label class="col-md-5 control-label" style="color: tomato;">Slot
										Loss</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.slotLoss}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showslotLoss">
									<label class="col-md-5 control-label">Slot Loss</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.slotLoss}}</div>
								</div>

							</fieldset>
						</div>

						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showfoConsumpionQty">
									<div class="form-group">
										<label class="col-md-5 control-label" style="color: tomato;">Fo
											Consumption Qty</label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.foConsumpionQty}}
										</div>
									</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showfoConsumpionQty">
									<div class="form-group">
										<label class="col-md-5 control-label">Fo Consumption
											Qty</label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.foConsumpionQty}}
										</div>
									</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showgoConsumptionQty">
									<label class="col-md-5 control-label" style="color: tomato;">Go
										Consumption Qty</label>

									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.goConsumptionQty}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showgoConsumptionQty">
									<label class="col-md-5 control-label">Go Consumption
										Qty</label>

									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.goConsumptionQty}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showfuelSuppliedDate">
									<label class="col-md-5 control-label" style="color: tomato;">Fuel
										Supplied Date</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.fuelSuppliedDate}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showfuelSuppliedDate">
									<label class="col-md-5 control-label">Fuel Supplied
										Date</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.fuelSuppliedDate}}</div>
								</div>

							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showfoSuppliedQty">
									<div class="form-group">
										<label class="col-md-5 control-label" style="color: tomato;">Fo
											Supply Qty</label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.foSuppliedQty}}
										</div>
									</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showfoSuppliedQty">
									<div class="form-group">
										<label class="col-md-5 control-label">Fo Supply Qty</label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.foSuppliedQty}}
										</div>
									</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showfoSuppliedRate">
									<label class="col-md-5 control-label" style="color: tomato;">Fo
										Supplied Rate</label>

									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.foSuppliedRate}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showfoSuppliedRate">
									<label class="col-md-5 control-label">Fo Supplied Rate</label>

									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.foSuppliedRate}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showgoSuppliedQty">
									<label class="col-md-5 control-label" style="color: tomato;">Go
										Supplied Qty</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.goSuppliedQty}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showgoSuppliedQty">
									<label class="col-md-5 control-label">Go Supplied Qty</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.goSuppliedQty}}</div>
								</div>

							</fieldset>
						</div>

						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showgoSuppliedRate">
									<label class="col-md-5 control-label" style="color: tomato;">Go
										Supplied Rate</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.goSuppliedRate}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showgoSuppliedRate">
									<label class="col-md-5 control-label">Go Supplied Rate</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.goSuppliedRate}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="shownoOfTugsForSailing">
									<label class="col-md-5 control-label" style="color: tomato;">
										No.of Tugs </label> <label class="col-md-7 control-label text-left">{{newdepartureReport.noOfTugsForSailing}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!shownoOfTugsForSailing">
									<label class="col-md-5 control-label"> No.of Tugs </label> <label
										class="col-md-7 control-label text-left">{{newdepartureReport.noOfTugsForSailing}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="showtug1">
									<label class="col-md-5 control-label" style="color: tomato;">
										Tug-1 </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.tug1}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showtug1">
									<label class="col-md-5 control-label"> Tug-1 </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.tug1}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="showtug2">
									<label class="col-md-5 control-label" style="color: tomato;">
										Tug-2 </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.tug2}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="!showtug2">
									<label class="col-md-5 control-label"> Tug-2 </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.tug2}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="showtug3">
									<label class="col-md-5 control-label" style="color: tomato;">
										Tug-3 </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.tug3}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showtug3">
									<label class="col-md-5 control-label"> Tug-3 </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.tug3}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="showtug4">
									<label class="col-md-5 control-label" style="color: tomato;">
										Tug-4 </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.tug4}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="!showtug4">
									<label class="col-md-5 control-label"> Tug-4 </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.tug4}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="showtotalUnBerthingTime">
									<label class="col-md-5 control-label" style="color: tomato;">
										Total Tug-UnBerthing Time </label> <label
										class="col-md-7 control-label text-left">{{newdepartureReport.totalUnBerthingTime}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="!showtotalUnBerthingTime">
									<label class="col-md-5 control-label"> Total
										Tug-UnBerthing Time </label> <label
										class="col-md-7 control-label text-left">{{newdepartureReport.totalUnBerthingTime}}</label>
								</div>


								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="newdepartureReport.port.indexOf('KWSWK') > -1  || newdepartureReport.port.indexOf('KWKWI') > -1 || newdepartureReport.port.indexOf('KWSAA') > -1  ">
									<label class="col-md-5 control-label"> Number Of Berth
									</label> <label class="col-md-7 control-label text-left">{{newdepartureReport.numOfBerth}}</label>
								</div>

								<div class="col-sm-12">
									<fieldset>



										<div class="form-group col-md-5 col-lg-4">
											<label class="col-md-5 control-label"> Remarks </label>

											<div class="col-md-7">
												<textarea rows="3" cols="20"
													ng-model="newdepartureReport.remarks_first_approval"
													class="form-control input-sm"></textarea>
											</div>
										</div>

										<div class="form-group col-md-5 col-lg-4">
											<label class="col-md-5 control-label">Cost Type</label>
											<div class="col-md-7">
												<selectivity list="cnTypeList"
													property="newdepartureReport.cntype" id="cntype"
													object="cntype"></selectivity>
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
													validation="required" friendly-name="Cost"
													ng-model="newdepartureReport.cost">
											</div>
										</div>


									</fieldset>
								</div>
								<div class="col-sm-12 control-label">Note: To Calculate
									Total Tug-UnBerthing Time, Each Tug mins is rounded-off to 15
									mins</div>
							</fieldset>
						</div>
						<div class="col-sm-12">
							<div class="panel-body ">
								<div class="widget-body no-padding ">
									<div class="table-responsive ">
										<table class="table b-t b-light dataTable no-footer">
											<thead>
												<tr>
													<th class="width_30 text-center">Bunker</th>
													<th class="text-center"
														ng-repeat="bunkerType in newdepartureReport.bunkerTypeList track by $index">{{bunkerType.bunkerDescription}}</th>
												</tr>
											</thead>
											<!-- <tbody> -->
											<tr
												ng-if="newdepartureReport.bunkerTypeList.length > 0 && newdepartureReport.bunkerTypeList[0].robStatus == 'Y'">
												<td class="width_30 text-center">ROB Arrival</td>
												<td class="text-center"
													ng-repeat="bunkerType in newdepartureReport.bunkerTypeList track by $index">
													{{bunkerType.robArrival}}</td>
											</tr>
											<tr>
												<td class="width_30 text-center">Received</td>
												<td class="text-center"
													ng-repeat="bunkerType in newdepartureReport.bunkerTypeList track by $index">
													{{bunkerType.bunkerReceived}}</td>
											</tr>
											<tr>
												<td class="width_30 text-center">Departure</td>
												<td class="text-center"
													ng-repeat="bunkerType in newdepartureReport.bunkerTypeList track by $index">
													{{bunkerType.bunkerDeparture}}</td>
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
										<table class="table b-t b-light dataTable no-footer">
											<thead>
												<tr>
													<th class="width_30 text-center">Containers</th>
													<th class="width_30 text-center">Total20</th>
													<th class="width_30 text-center">Total40</th>
												</tr>
											</thead>
											<tbody>
												<tr ng-if="newdepartureReport.countStatus > 0">
													<td class="width_30 text-center">Discharged</td>
													<td class="width_30 text-center"
														ng-repeat="container in newdepartureReport.containerDischargeList track by $index">
														{{container}}</td>
												</tr>
												<tr ng-if="newdepartureReport.countStatus > 0">
													<td class="width_30 text-center">Loaded</td>
													<td class="width_30 text-center"
														ng-repeat="container in newdepartureReport.containerLoadList track by $index">
														{{container}}</td>
												</tr>
												<tr ng-if="newdepartureReport.countStatus > 0">
													<td class="width_30 text-center">Total On Board</td>
													<td class="width_30 text-center"
														ng-repeat="container in newdepartureReport.containerBoardList track by $index">
														{{container}}</td>
												</tr>
												<tr ng-if="newdepartureReport.countStatus == 0">
													<td class="width_30 text-center" colspan="3"><span
														class="bold">No Details Found in Bunker(s) and
															Container(s) Table</span></td>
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
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.usedCranes}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-8">
									<label class="col-md-2 control-label" style="width: 20%">Remarks</label>
									<div class="col-md-9 control-label"
										style="width: 3%; resize: vertical;">
										{{newdepartureReport.remarks}}</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4"
									ng-repeat="crane in newdepartureReport.craneList">
									<!-- <div>
							<label class="col-md-5 control-label">Crane - {{$index+1}}</label>
							<div class="col-md-7 control-label">
								<bootstraptimepicker  property="crane.craneHours"></bootstraptimepicker>
							</div>
							</div>
						</div> -->
									<div>
										<label class="col-md-5 control-label"> Crane -
											{{$index+1}}</label>

										<div class="col-md-5 control-label" style="text-align: left;">{{crane.craneHours}}:{{crane.craneMins}}</div>
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4">
									<label class="col-md-5 control-label">Total Crane
										Working Hours </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.totalCraneWrkHrs}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4">
									<label class="col-md-5 control-label">Total Moves</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.totalMoves}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4">
									<label class="col-md-5 control-label">Net Productivity</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.netProductvity}}</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset>
							<div class="form-group col-md-5 col-lg-4" ng-if="showestimateOverTime">
									<label class="col-md-5 control-label" style="color: tomato;">Estimate Over
										Time </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.estimateOverTime}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showestimateOverTime">
									<label class="col-md-5 control-label">Estimate Over
										Time </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.estimateOverTime}}</div>
								</div>
							</fieldset>
						</div>
					</div>
					<!-- <div class="row form-actions">
				<div class="col-md-12 text-center">
					<button class="btn btn-danger" type="reset" class="btn btn-success"
						ng-click="cancel()">
						<i class="fa fa-arrow-left"></i> Back
					</button>
				</div>
			</div> -->
				</form>
			</div>
		</div>
	</div>
</div>

<!-- ################################################################################################################################################## -->




<div class="wrapper-md ">
	<div class="panel panel-default panel-default-form">
		<%-- <%@include file="/views/layout/panel-header-form.jsp"%> --%>
		<div class="panel-body form-horizontal">

			<div class="col-md-12 text-center">
				<button class="btn btn-info" type="reset" class="btn btn-success"
					ng-click="toggleBlockold('old')"">&nbsp;Old&nbsp;</button>
			</div>
			<div id="old">
				<br> <br>
				<form name="olddepartureReportForm" method="post"
					class="form-horizontal" novalidate>
					<div class="row m-t-sm">
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4">
									<label class="col-md-5 control-label"> Vessel </label> <label
										class="col-md-7 control-label text-left">{{olddepartureReport.vesselName}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4">
									<label class="col-md-5 control-label"> Voyage </label> <label
										class="col-md-7 control-label text-left">{{olddepartureReport.voyageId}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4">
									<label class="col-md-5 control-label"> Port </label> <label
										class="col-md-7 control-label text-left">{{olddepartureReport.port}}</label>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showdepartureDate">
									<label class="col-md-5 control-label" style="color: tomato;">
										Departure Date </label>
									<div class="col-md-7 padding-top-10">
										{{olddepartureReport.departureDate}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showdepartureDate">
									<label class="col-md-5 control-label"> Departure Date </label>
									<div class="col-md-7 padding-top-10">
										{{olddepartureReport.departureDate}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showcommencedLoading">
									<label class="col-md-5 control-label" style="color: tomato;">
										Commenced Loading </label>
									<div class="col-md-7 padding-top-10">
										{{olddepartureReport.commencedLoading}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showcommencedLoading">
									<label class="col-md-5 control-label"> Commenced
										Loading </label>
									<div class="col-md-7 padding-top-10">
										{{olddepartureReport.commencedLoading}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showcompletedLoading">
									<label class="col-md-5 control-label" style="color: tomato;">
										Completed Loading </label>
									<div class="col-md-7 padding-top-10">
										{{olddepartureReport.completedLoading}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showcompletedLoading">
									<label class="col-md-5 control-label"> Completed
										Loading </label>
									<div class="col-md-7 padding-top-10">
										{{olddepartureReport.completedLoading}}</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showcommencedDischarge">
									<label class="col-md-5 control-label" style="color: tomato;">
										Commenced Discharge </label>
									<div class="col-md-7 padding-top-10">
										{{olddepartureReport.commencedDischarge}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showcommencedDischarge">
									<label class="col-md-5 control-label"> Commenced
										Discharge </label>
									<div class="col-md-7 padding-top-10">
										{{olddepartureReport.commencedDischarge}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showpobForSailing">
									<label class="col-md-5 control-label" style="color: tomato;">
										P.O.B for Sailing </label>
									<div class="col-md-7 padding-top-10">
										{{olddepartureReport.pobForSailing}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showpobForSailing">
									<label class="col-md-5 control-label"> P.O.B for
										Sailing </label>
									<div class="col-md-7 padding-top-10">
										{{olddepartureReport.pobForSailing}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showvesselReadyForSail">
									<label class="col-md-5 control-label" style="color: tomato;">
										Vessel Ready for Sailing </label>
									<div class="col-md-7 padding-top-10">
										{{olddepartureReport.vesselReadyForSail}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showvesselReadyForSail">
									<label class="col-md-5 control-label"> Vessel Ready for
										Sailing </label>
									<div class="col-md-7 padding-top-10">
										{{olddepartureReport.vesselReadyForSail}}</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showcompletedDischarge">
									<label class="col-md-5 control-label" style="color: tomato;">
										Completed Discharge </label>
									<div class="col-md-7 padding-top-10">
										{{olddepartureReport.completedDischarge}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showcompletedDischarge">
									<label class="col-md-5 control-label"> Completed
										Discharge </label>
									<div class="col-md-7 padding-top-10">
										{{olddepartureReport.completedDischarge}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="showcosp">
									<label class="col-md-5 control-label" style="color: tomato;">Commencement
										of Sea Passage(COSP)</label>
									<div class="col-md-7 padding-top-10">
										{{olddepartureReport.cosp}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showcosp">
									<label class="col-md-5 control-label">Commencement of
										Sea Passage(COSP)</label>
									<div class="col-md-7 padding-top-10">
										{{olddepartureReport.cosp}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showvesselUnberthed">
									<label class="col-md-5 control-label" style="color: tomato;">
										Vessel Unberthed </label>
									<div class="col-md-7 padding-top-10">
										{{olddepartureReport.vesselUnberthed}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showvesselUnberthed">
									<label class="col-md-5 control-label"> Vessel Unberthed
									</label>
									<div class="col-md-7 padding-top-10">
										{{olddepartureReport.vesselUnberthed}}</div>
								</div>

							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="showsailingDelay">
									<label class="col-md-5 control-label" style="color: tomato;">
										Sailing Delay </label>
									<div class="col-md-3 padding-top-10">
										<!-- <select class="form-control input-sm" name="sailingDelayHrs" ng-model="olddepartureReport.sailingDelayHrs"  ng-options="hrs as hrs for hrs in hourList">
										<option value="">--Select--</option>
									</select><span>&nbsp;&nbsp;Hour</span> -->
										{{olddepartureReport.sailingDelay}}
									</div>
									<!-- <div class="col-md-3">
								<select class="form-control input-sm" name="sailingDelayMin" ng-model="olddepartureReport.sailingDelayMin"  ng-options="min as min for min in minuteList">
								<option value="">--Select--</option>
								</select><span>&nbsp;&nbsp;Mins</span>
							</div> -->
								</div>

								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="!showsailingDelay">
									<label class="col-md-5 control-label"> Sailing Delay </label>
									<div class="col-md-3 padding-top-10">
										<!-- <select class="form-control input-sm" name="sailingDelayHrs" ng-model="olddepartureReport.sailingDelayHrs"  ng-options="hrs as hrs for hrs in hourList">
										<option value="">--Select--</option>
									</select><span>&nbsp;&nbsp;Hour</span> -->
										{{olddepartureReport.sailingDelay}}
									</div>
									<!-- <div class="col-md-3">
								<select class="form-control input-sm" name="sailingDelayMin" ng-model="olddepartureReport.sailingDelayMin"  ng-options="min as min for min in minuteList">
								<option value="">--Select--</option>
								</select><span>&nbsp;&nbsp;Mins</span>
							</div> -->
								</div>

								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="showvesselRelatedDelay">
									<label class="col-md-5 control-label" style="color: tomato;">
										Vessel Related Delay </label>
									<div class="col-md-3 padding-top-10">
										{{olddepartureReport.vesselRelatedDelay}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="!showvesselRelatedDelay">
									<label class="col-md-5 control-label"> Vessel Related
										Delay </label>
									<div class="col-md-3 padding-top-10">
										{{olddepartureReport.vesselRelatedDelay}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="showoperationalDelay">
									<label class="col-md-5 control-label" style="color: tomato;">
										Operational Delay </label>
									<div class="col-md-3 padding-top-10">
										{{olddepartureReport.operationalDelay}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="!showoperationalDelay">
									<label class="col-md-5 control-label"> Operational
										Delay </label>
									<div class="col-md-3 padding-top-10">
										{{olddepartureReport.operationalDelay}}</div>
								</div>

							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4" ng-if="shownextport">
									<label class="col-md-5 control-label" style="color: tomato;">
										Next Port </label>

									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.nextport}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="!shownextport">
									<label class="col-md-5 control-label"> Next Port </label>

									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.nextport}}</div>
								</div>


								<div class="form-group col-md-5 col-lg-4" ng-if="showdftAft">
									<label class="col-md-5 control-label" style="color: tomato;">Draft
										Aft</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.dftAft}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showdftAft">
									<label class="col-md-5 control-label">Draft Aft</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.dftAft}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="showdftFwd">
									<label class="col-md-5 control-label" style="color: tomato;">Draft
										Fwd</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.dftFwd}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showdftFwd">
									<label class="col-md-5 control-label">Draft Fwd</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.dftFwd}}</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showetaNextPort">
									<label class="col-md-5 control-label" style="color: tomato;">
										ETA Next Port </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.etaNextPort}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showetaNextPort">
									<label class="col-md-5 control-label"> ETA Next Port </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.etaNextPort}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="showspeed">
									<label class="col-md-5 control-label" style="color: tomato;">
										Speed </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.speed}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showspeed">
									<label class="col-md-5 control-label"> Speed </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.speed}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showmiscellaneousCost">
									<label class="col-md-5 control-label" style="color: tomato;">Miscellaneous
										Cost</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.miscellaneousCost}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showmiscellaneousCost">
									<label class="col-md-5 control-label">Miscellaneous
										Cost</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.miscellaneousCost}}</div>
								</div>

							</fieldset>
						</div>

						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showhatchCoverMoves">
									<label class="col-md-5 control-label" style="color: tomato;">No
										of Hatches</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.hatchCoverMoves}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showhatchCoverMoves">
									<label class="col-md-5 control-label">No of Hatches</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.hatchCoverMoves}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showtotalHatchCoverMoves">
									<label class="col-md-5 control-label" style="color: tomato;">Total
										Hatch Cover Moves</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.totalHatchCoverMoves}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showtotalHatchCoverMoves">
									<label class="col-md-5 control-label">Total Hatch Cover
										Moves</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.totalHatchCoverMoves}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="showgearBox">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											Gearbox </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.gearBox}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showgearBox">
									<div class="control-label">
										<label class="col-md-5 control-label"> Gearbox </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.gearBox}}</div>
									</div>
								</div>
							</fieldset>
						</div>

						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showportStayHours">
									<div class="form-group">
										<label class="col-md-5 control-label" style="color: tomato;">Port
											Stay </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.portStayDays}}
											Days {{olddepartureReport.portStayHours}} Hours</div>
									</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showportStayHours">
									<div class="form-group">
										<label class="col-md-5 control-label">Port Stay </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.portStayDays}}
											Days {{olddepartureReport.portStayHours}} Hours</div>
									</div>
								</div>

								<!-- <div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">No of Tugs for
								Sailing</label>
							<div class="col-md-7 control-label">
								<input type="text" class="form-control input-sm"
									ng-model="olddepartureReport.noOfTugsForSailing"
									value="{{olddepartureReport.noOfTugsForSailing}}">
							<select class="form-control input-sm" ng-model="olddepartureReport.noOfTugsForSailing">
          				   		<option ng-repeat="tugNo in  noOfTugsForSailingList" value="{{tugNo}}"> {{tugNo}}</option>
          				   </select> 
          				   
							</div>
						</div> -->

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showancillaries">
									<label class="col-md-5 control-label" style="color: tomato;">No.
										Of Auxillaries</label>

									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.ancillaries}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showancillaries">
									<label class="col-md-5 control-label">No. Of
										Auxillaries</label>

									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.ancillaries}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="showslotLoss">
									<label class="col-md-5 control-label" style="color: tomato;">Slot
										Loss</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.slotLoss}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="showslotLoss">
									<label class="col-md-5 control-label">Slot Loss</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.slotLoss}}</div>
								</div>

							</fieldset>
						</div>

						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showfoConsumpionQty">
									<div class="form-group">
										<label class="col-md-5 control-label" style="color: tomato;">Fo
											Consumption Qty</label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.foConsumpionQty}}
										</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showfoConsumpionQty">
									<div class="form-group">
										<label class="col-md-5 control-label">Fo Consumption
											Qty</label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.foConsumpionQty}}
										</div>
									</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showgoConsumptionQty">
									<label class="col-md-5 control-label" style="color: tomato;">Go
										Consumption Qty</label>

									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.goConsumptionQty}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showgoConsumptionQty">
									<label class="col-md-5 control-label">Go Consumption
										Qty</label>

									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.goConsumptionQty}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showfuelSuppliedDate">
									<label class="col-md-5 control-label" style="color: tomato;">Fuel
										Supplied Date</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.fuelSuppliedDate}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showfuelSuppliedDate">
									<label class="col-md-5 control-label">Fuel Supplied
										Date</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.fuelSuppliedDate}}</div>
								</div>

							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showfoSuppliedQty">
									<div class="form-group">
										<label class="col-md-5 control-label" style="color: tomato;">Fo
											Supply Qty</label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.foSuppliedQty}}
										</div>
									</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showfoSuppliedQty">
									<div class="form-group">
										<label class="col-md-5 control-label">Fo Supply Qty</label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.foSuppliedQty}}
										</div>
									</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showfoSuppliedRate">
									<label class="col-md-5 control-label" style="color: tomato;">Fo
										Supplied Rate</label>

									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.foSuppliedRate}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showfoSuppliedRate">
									<label class="col-md-5 control-label">Fo Supplied Rate</label>

									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.foSuppliedRate}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showgoSuppliedQty">
									<label class="col-md-5 control-label" style="color: tomato;">Go
										Supplied Qty</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.goSuppliedQty}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showgoSuppliedQty">
									<label class="col-md-5 control-label">Go Supplied Qty</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.goSuppliedQty}}</div>
								</div>

							</fieldset>
						</div>

						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showgoSuppliedRate">
									<label class="col-md-5 control-label" style="color: tomato;">Go
										Supplied Rate</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.goSuppliedRate}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showgoSuppliedRate">
									<label class="col-md-5 control-label">Go Supplied Rate</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.goSuppliedRate}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="noOfTugsForSailing">
									<label class="col-md-5 control-label" style="color: tomato;">
										No.of Tugs </label> <label class="col-md-7 control-label text-left">{{olddepartureReport.noOfTugsForSailing}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!noOfTugsForSailing">
									<label class="col-md-5 control-label"> No.of Tugs </label> <label
										class="col-md-7 control-label text-left">{{olddepartureReport.noOfTugsForSailing}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="showtug1">
									<label class="col-md-5 control-label" style="color: tomato;">
										Tug-1 </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.tug1}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showtug1">
									<label class="col-md-5 control-label"> Tug-1 </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.tug1}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="showtug2">
									<label class="col-md-5 control-label" style="color: tomato;">
										Tug-2 </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.tug2}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showtug2">
									<label class="col-md-5 control-label"> Tug-2 </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.tug2}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="showtug3">
									<label class="col-md-5 control-label" style="color: tomato;">
										Tug-3 </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.tug3}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showtug3">
									<label class="col-md-5 control-label"> Tug-3 </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.tug3}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="showtug4">
									<label class="col-md-5 control-label" style="color: tomato;">
										Tug-4 </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.tug4}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showtug4">
									<label class="col-md-5 control-label"> Tug-4 </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.tug4}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="totalUnBerthingTime">
									<label class="col-md-5 control-label"> Total
										Tug-UnBerthing Time </label> <label
										class="col-md-7 control-label text-left">{{olddepartureReport.totalUnBerthingTime}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="totalUnBerthingTime">
									<label class="col-md-5 control-label"> Total
										Tug-UnBerthing Time </label> <label
										class="col-md-7 control-label text-left">{{olddepartureReport.totalUnBerthingTime}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="olddepartureReport.port.indexOf('KWSWK') > -1  || olddepartureReport.port.indexOf('KWKWI') > -1 || olddepartureReport.port.indexOf('KWSAA') > -1  ">
									<label class="col-md-5 control-label"> Number Of Berth
									</label> <label class="col-md-7 control-label text-left">{{olddepartureReport.numOfBerth}}</label>
								</div>


								<div class="col-sm-12 control-label">Note: To Calculate
									Total Tug-UnBerthing Time, Each Tug mins is rounded-off to 15
									mins</div>
							</fieldset>
						</div>
						<div class="col-sm-12">
							<div class="panel-body ">
								<div class="widget-body no-padding ">
									<div class="table-responsive ">
										<table class="table b-t b-light dataTable no-footer">
											<thead>
												<tr>
													<th class="width_30 text-center">Bunker</th>
													<th class="text-center"
														ng-repeat="bunkerType in olddepartureReport.bunkerTypeList track by $index">{{bunkerType.bunkerDescription}}</th>
												</tr>
											</thead>
											<!-- <tbody> -->
											<tr
												ng-if="olddepartureReport.bunkerTypeList.length > 0 && olddepartureReport.bunkerTypeList[0].robStatus == 'Y'">
												<td class="width_30 text-center">ROB Arrival</td>
												<td class="text-center"
													ng-repeat="bunkerType in olddepartureReport.bunkerTypeList track by $index">
													{{bunkerType.robArrival}}</td>
											</tr>
											<tr>
												<td class="width_30 text-center">Received</td>
												<td class="text-center"
													ng-repeat="bunkerType in olddepartureReport.bunkerTypeList track by $index">
													{{bunkerType.bunkerReceived}}</td>
											</tr>
											<tr>
												<td class="width_30 text-center">Departure</td>
												<td class="text-center"
													ng-repeat="bunkerType in olddepartureReport.bunkerTypeList track by $index">
													{{bunkerType.bunkerDeparture}}</td>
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
										<table class="table b-t b-light dataTable no-footer">
											<thead>
												<tr>
													<th class="width_30 text-center">Containers</th>
													<th class="width_30 text-center">Total20</th>
													<th class="width_30 text-center">Total40</th>
												</tr>
											</thead>
											<tbody>
												<tr ng-if="olddepartureReport.countStatus > 0">
													<td class="width_30 text-center">Discharged</td>
													<td class="width_30 text-center"
														ng-repeat="container in olddepartureReport.containerDischargeList track by $index">
														{{container}}</td>
												</tr>
												<tr ng-if="olddepartureReport.countStatus > 0">
													<td class="width_30 text-center">Loaded</td>
													<td class="width_30 text-center"
														ng-repeat="container in olddepartureReport.containerLoadList track by $index">
														{{container}}</td>
												</tr>
												<tr ng-if="olddepartureReport.countStatus > 0">
													<td class="width_30 text-center">Total On Board</td>
													<td class="width_30 text-center"
														ng-repeat="container in olddepartureReport.containerBoardList track by $index">
														{{container}}</td>
												</tr>
												<tr ng-if="olddepartureReport.countStatus == 0">
													<td class="width_30 text-center" colspan="3"><span
														class="bold">No Details Found in Bunker(s) and
															Container(s) Table</span></td>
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
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.usedCranes}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-8">
									<label class="col-md-2 control-label" style="width: 20%">Remarks</label>
									<div class="col-md-9 control-label"
										style="width: 3%; resize: vertical;">
										{{olddepartureReport.remarks}}</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4"
									ng-repeat="crane in olddepartureReport.craneList">
									<!-- <div>
							<label class="col-md-5 control-label">Crane - {{$index+1}}</label>
							<div class="col-md-7 control-label">
								<bootstraptimepicker  property="crane.craneHours"></bootstraptimepicker>
							</div>
							</div>
						</div> -->
									<div>
										<label class="col-md-5 control-label"> Crane -
											{{$index+1}}</label>

										<div class="col-md-5 control-label" style="text-align: left;">{{crane.craneHours}}:{{crane.craneMins}}</div>
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4">
									<label class="col-md-5 control-label">Total Crane
										Working Hours </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.totalCraneWrkHrs}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4">
									<label class="col-md-5 control-label">Total Moves</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.totalMoves}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4">
									<label class="col-md-5 control-label">Net Productivity</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.netProductvity}}</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset>
								<div class="form-group col-md-5 col-lg-4" ng-if="showestimateOverTime">
									<label class="col-md-5 control-label" style="color: tomato;">Estimate Over
										Time </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.estimateOverTime}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showestimateOverTime">
									<label class="col-md-5 control-label">Estimate Over
										Time </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.estimateOverTime}}</div>
								</div>
							</fieldset>
						</div>
					</div>
					<div class="row form-actions">
				<div class="col-md-12 text-center">
				<!-- <button class="btn btn-success"
						ng-click="firstapprove(newdepartureReport)" type="button">Approve</button> -->
						
						
						<button class="btn btn-success"
						ng-click="secondapprove(newdepartureReport)" type="button">Approve</button>

					<button class="btn btn-success"
						ng-click="firstreject(newdepartureReport)" type="button">Reject</button>
				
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
</div>

