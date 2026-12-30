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

								<!-- <div class="form-group col-md-5 col-lg-4"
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
								</div> -->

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
								

								<!-- <div class="form-group col-md-5 col-lg-4"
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
								</div> -->

								<!-- <div class="form-group col-md-5 col-lg-4"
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
								</div> -->
							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								
								<!-- <div class="form-group col-md-5 col-lg-4" ng-if="showcosp">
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
								</div> -->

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
								<!-- <div class="form-group col-md-5 col-lg-4"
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
 -->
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
						
						<!-- ADDED BY SUNDAR FOR YEHOD PORT (PORT TARIFF UPDATION _YEHOD) && (PORT TARIFF - UPDATION) -->

						<div class="col-sm-12"
							ng-if="newdepartureReport.portCode==='YEHOD'">
							<fieldset ng-disabled="viewDisable">

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showLashingUnlashingContainerCountOnHoliday">
									<label class="col-md-5 control-label" style="color: tomato;">
										LASHING AND UNLASHING CONTAINER COUNT ON HOLIDAY </label>
									<div class="col-md-7 padding-top-10">
										{{newdepartureReport.lashingUnlashingContainerCountOnHoliday}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showLashingUnlashingContainerCountOnHoliday">
									<label class="col-md-5 control-label"> LASHING AND
										UNLASHING CONTAINER COUNT ON HOLIDAY </label>
									<div class="col-md-7 padding-top-10">
										{{newdepartureReport.lashingUnlashingContainerCountOnHoliday}}</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showLashingUnlashingContainerCountAfterMidNight">
									<label class="col-md-5 control-label" style="color: tomato;">
										LASHING AND UNLASHING CONTAINER COUNT AFTER MIDNIGHT </label>
									<div class="col-md-7 padding-top-10">
										{{newdepartureReport.lashingUnlashingContainerCountAfterMidNight}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showLashingUnlashingContainerCountAfterMidNight">
									<label class="col-md-5 control-label"> LASHING AND
										UNLASHING CONTAINER COUNT AFTER MIDNIGHT </label>
									<div class="col-md-7 padding-top-10">
										{{newdepartureReport.lashingUnlashingContainerCountAfterMidNight}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showReHatchCover">
									<label class="col-md-5 control-label" style="color: tomato;">
										RE HATCH COVER </label>
									<div class="col-md-7 padding-top-10">
										{{newdepartureReport.reHatchCover}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showReHatchCover">
									<label class="col-md-5 control-label"> RE HATCH COVER </label>
									<div class="col-md-7 padding-top-10">
										{{newdepartureReport.reHatchCover}}</div>
								</div>

							</fieldset>
						</div>
						
						<div class="col-sm-12"
							ng-if="newdepartureReport.portCode==='YEHOD'">
							<fieldset ng-disabled="viewDisable">

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showHatchCoverMovesDuringTheHoliday">
									<label class="col-md-5 control-label" style="color: tomato;">
										HATCH COVER MOVES DURING THE HOLIDAY </label>
									<div class="col-md-7 padding-top-10">
										{{newdepartureReport.hatchCoverMovesDuringTheHoliday}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showHatchCoverMovesDuringTheHoliday">
									<label class="col-md-5 control-label"> HATCH COVER
										MOVES DURING THE HOLIDAY </label>
									<div class="col-md-7 padding-top-10">
										{{newdepartureReport.hatchCoverMovesDuringTheHoliday}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showHatchCoverMovesAfterMidNight">
									<label class="col-md-5 control-label" style="color: tomato;">
										HATCH COVER MOVES AFTER MIDNIGHT </label>
									<div class="col-md-7 padding-top-10">
										{{newdepartureReport.hatchCoverMovesAfterMidNight}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showHatchCoverMovesAfterMidNight">
									<label class="col-md-5 control-label"> HATCH COVER
										MOVES AFTER MIDNIGHT </label>
									<div class="col-md-7 padding-top-10">
										{{newdepartureReport.hatchCoverMovesAfterMidNight}}</div>
								</div>

							</fieldset>
						</div>

						<!-- ADDED BY SUNDAR FOR YEHOD PORT (PORT TARIFF UPDATION _YEHOD) -->
						
						<div class="col-sm-12"
							ng-if="newdepartureReport.portCode==='INCCU'">
							<fieldset ng-disabled="viewDisable">

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showDoubleBanging">
									<label class="col-md-5 control-label" style="color: tomato;">
										DOUBLE BANGING </label>
									<div class="col-md-7 padding-top-10">{{newdepartureReport.doubleBanging}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showDoubleBanging">
									<label class="col-md-5 control-label"> DOUBLE BANGING </label>
									<div class="col-md-7 padding-top-10">{{newdepartureReport.doubleBanging}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showNsdIdleBerthDate">
									<label class="col-md-5 control-label" style="color: tomato;">
										NSD IDLE BERTH </label>
									<div class="col-md-7 padding-top-10">
										{{newdepartureReport.nsdIdleBerthDate}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showNsdIdleBerthDate">
									<label class="col-md-5 control-label"> NSD IDLE BERTH </label>
									<div class="col-md-7 padding-top-10">
										{{newdepartureReport.nsdIdleBerthDate}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showNsdIdleUnberthDate">
									<label class="col-md-5 control-label" style="color: tomato;">
										NSD IDLE UNBERTH </label>
									<div class="col-md-7 padding-top-10">
										{{newdepartureReport.nsdIdleUnberthDate}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showNsdIdleUnberthDate">
									<label class="col-md-5 control-label"> NSD IDLE UNBERTH
									</label>
									<div class="col-md-7 padding-top-10">
										{{newdepartureReport.nsdIdleUnberthDate}}</div>
								</div>

							</fieldset>
						</div>
						
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">

								<div class="form-group col-md-5 col-lg-4" ng-if="showgearBox20">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											Gearbox 20</label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.gearBox20}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showgearBox20">
									<div class="control-label">
										<label class="col-md-5 control-label"> Gearbox 20</label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.gearBox20}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showgearBox40">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											Gearbox 40</label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.gearBox40}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showgearBox40">
									<div class="control-label">
										<label class="col-md-5 control-label"> Gearbox 40</label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.gearBox40}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showgearBox">
									<!-- <div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											Gearbox </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.gearBox}}</div>
									</div> -->
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showgearBox">
									<!-- <div class="control-label">
										<label class="col-md-5 control-label"> Gearbox </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.gearBox}}</div>
									</div> -->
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
								<!-- <div class="form-group col-md-5 col-lg-4" ng-if="showslotLoss">
									<label class="col-md-5 control-label" style="color: tomato;">Slot
										Loss</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.slotLoss}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showslotLoss">
									<label class="col-md-5 control-label">Slot Loss</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.slotLoss}}</div>
								</div> -->

							</fieldset>
						</div>

<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4" ng-if="showpilotHrs">
									<label class="col-md-5 control-label" style="color: tomato;">
										Pilotage Hrs </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.pilotHrs}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showpilotHrs">
									<label class="col-md-5 control-label"> Pilotage Hrs </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.pilotHrs}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showmoorBoattHrs">
									<label class="col-md-5 control-label" style="color: tomato;">
										Mooring Boat hours </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.moorBoattHrs}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showmoorBoattHrs">
									<label class="col-md-5 control-label"> Mooring Boat
										hours </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.moorBoattHrs}}</div>
								</div>
							</fieldset>
						</div>
						<!-- <div class="col-sm-12">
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
						</div> -->
						<!-- <div class="col-sm-12">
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
						</div> -->

						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">

								<!-- <div class="form-group col-md-5 col-lg-4"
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
									ng-if="showlsMgoQty">
									<label class="col-md-5 control-label" style="color: tomato;">LSMGO Qty
										</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.lsMgoQty}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showlsMgoQty">
									<label class="col-md-5 control-label">LSMGO Qty</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.lsMgoQty}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showlsMgoRate">
									<label class="col-md-5 control-label" style="color: tomato;">LSMGO Rate
										</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.lsMgoRate}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showlsMgoRate">
									<label class="col-md-5 control-label">LSMGO Rate</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.lsMgoRate}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showvlsFoQty">
									<label class="col-md-5 control-label" style="color: tomato;">VLSFO Qty
										</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.vlsFoQty}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showvlsFoQty">
									<label class="col-md-5 control-label">VLSFO Qty</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.vlsFoQty}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showvlsFoRate">
									<label class="col-md-5 control-label" style="color: tomato;">VLSFO Rate
										</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.vlsFoRate}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showvlsFoRate">
									<label class="col-md-5 control-label">VLSFO Rate</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.vlsFoRate}}</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showNoOfPilotage">
									<label class="col-md-5 control-label" style="color: tomato;">No Of Pilotage
										</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.noOfPilotage}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showNoOfPilotage">
									<label class="col-md-5 control-label">No Of Pilotage</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.noOfPilotage}}</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showHkgTugInTime">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											HKG TUG IN TIME </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.hkgTugInTime}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showHkgTugInTime">
									<div class="control-label">
										<label class="col-md-5 control-label"> HKG TUG IN TIME </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.hkgTugInTime}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showHkgTugOutTime">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											HKG TUG OUT TIME </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.hkgTugOutTime}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showHkgTugOutTime">
									<div class="control-label">
										<label class="col-md-5 control-label"> HKG TUG OUT TIME </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.hkgTugOutTime}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showBunkerAdjHours">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											BUNKER ADJ HOURS </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.bunkerAdjHours}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showBunkerAdjHours">
									<div class="control-label">
										<label class="col-md-5 control-label"> BUNKER ADJ HOURS </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.bunkerAdjHours}}</div>
									</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showNumberOfMarineEventAlert">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											NUMBER OF MARINE EVENT ALERT </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.numberOfMarineEventAlert}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showNumberOfMarineEventAlert">
									<div class="control-label">
										<label class="col-md-5 control-label"> NUMBER OF
											MARINE EVENT ALERT </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.numberOfMarineEventAlert}}</div>
									</div>
								</div>
								
								ADDED BY JAWAHIR FOR ESTTI PORT (TT2500023)

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showNumberOfRopesUsed">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											Number of Ropes Used </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.numberOfRopesUsed}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showNumberOfRopesUsed">
									<div class="control-label">
										<label class="col-md-5 control-label"> Number of Ropes Used </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.numberOfRopesUsed}}</div>
									</div>
								</div>

								ADDED BY PRATHAP FOR LIBYA PORTS (TT2500077)

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showHatchCoverCbmM3">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											Hatch cover CBM(M3) </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.hatchCoverCbmM3}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showHatchCoverCbmM3">
									<div class="control-label">
										<label class="col-md-5 control-label"> Hatch cover CBM(M3) </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.hatchCoverCbmM3}}</div>
									</div>
								</div>
								ADDED BY JAWAHIR FOR IDSUB PORT (TT2500047)

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showTotalOilConsumption">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											Total Oil Consumption </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.totalOilConsumption}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showTotalOilConsumption">
									<div class="control-label">
										<label class="col-md-5 control-label"> Total Oil Consumption </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.totalOilConsumption}}</div>
									</div>
								</div>
								
								ADDED BY JAWAHIR FOR AECSP, AEKHL PORT (TT2500111)

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showFuelPriceForMgo">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											Fuel Price for MGO </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.fuelPriceForMgo}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showFuelPriceForMgo">
									<div class="control-label">
										<label class="col-md-5 control-label"> Fuel Price for MGO </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.fuelPriceForMgo}}</div>
									</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showLashingUnlashingCtnr">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											Lashing/Unlashing CTNR </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.lashingUnlashingCtnr}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showLashingUnlashingCtnr">
									<div class="control-label">
										<label class="col-md-5 control-label"> Lashing/Unlashing CTNR </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.lashingUnlashingCtnr}}</div>
									</div>
								</div>
								
								ADDED BY JAWAHIR FOR ESCSP PORT (TT2500147)

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showHatchCoverOvertimeShift">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											Hatch Cover Overtime Shift </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.hatchCoverOvertimeShift.join(', ')}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showHatchCoverOvertimeShift">
									<div class="control-label">
										<label class="col-md-5 control-label"> Hatch Cover Overtime Shift </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.hatchCoverOvertimeShift.join(', ')}}</div>
									</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showNoOfOvertimeHatchesShift1">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											Number of Overtime Hatches - Shift 1</label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.noOfOvertimeHatchesShift1}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showNoOfOvertimeHatchesShift1">
									<div class="control-label">
										<label class="col-md-5 control-label"> Number of Overtime Hatches - Shift 1</label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.noOfOvertimeHatchesShift1}}</div>
									</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showNoOfOvertimeHatchesShift2">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											Number of Overtime Hatches - Shift 2</label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.noOfOvertimeHatchesShift2}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showNoOfOvertimeHatchesShift2">
									<div class="control-label">
										<label class="col-md-5 control-label"> Number of Overtime Hatches - Shift 2</label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.noOfOvertimeHatchesShift2}}</div>
									</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showNoOfOvertimeHatchesShift3">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											Number of Overtime Hatches - Shift 3</label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.noOfOvertimeHatchesShift3}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showNoOfOvertimeHatchesShift3">
									<div class="control-label">
										<label class="col-md-5 control-label"> Number of Overtime Hatches - Shift 3</label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.noOfOvertimeHatchesShift3}}</div>
									</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showNoOfOvertimeHatchesShift4">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											Number of Overtime Hatches - Shift 4</label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.noOfOvertimeHatchesShift4}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showNoOfOvertimeHatchesShift4">
									<div class="control-label">
										<label class="col-md-5 control-label"> Number of Overtime Hatches - Shift 4</label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.noOfOvertimeHatchesShift4}}</div>
									</div>
								</div>
								
								ADDED BY JAWAHIR FOR EGSUZ PORT (TT2500044 UPDATED)

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showScnt">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											SCNT </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.scnt}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showScnt">
									<div class="control-label">
										<label class="col-md-5 control-label"> SCNT </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.scnt}}</div>
									</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showSdrRate">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">SDR RATE </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.sdrRate}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showSdrRate">
									<div class="control-label">
										<label class="col-md-5 control-label"> SDR RATE </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.sdrRate}}</div>
									</div>
								</div>

								<div class="form-group col-md-5 col-lg-4" >
								    <div class="control-label" ng-if="newdepartureReport.portCode==='EGSUZ'">	
								         <label class="col-md-5 control-label"> South Bound Vessel </label> <label
										class="col-md-7 control-label text-left">{{newdepartureReport.southBondVessel}}</label>
								  	</div>
								</div>

								<div class="form-group col-md-5 col-lg-4" >
								    <div class="control-label" ng-if="newdepartureReport.portCode==='EGSUZ'">	
								         <label class="col-md-5 control-label"> North Bound Vessel </label> <label
										class="col-md-7 control-label text-left">{{newdepartureReport.northBondVessel}}</label>
								  	</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showTiresOnDeck">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											Tires On Deck </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.tiresOnDeck}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showTiresOnDeck">
									<div class="control-label">
										<label class="col-md-5 control-label"> Tires On Deck </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.tiresOnDeck}}</div>
									</div>
								</div>
								
								ADDED BY JAWAHIR FOR EGYPT PORTS (TT2500064)
								
								<div class="form-group col-md-5 col-lg-4" >
								    <div class="control-label">	
								         <label class="col-md-5 control-label"> Berth to Berth Shifting </label> <label
										class="col-md-7 control-label text-left">{{newdepartureReport.berthToBerthShifting}}</label>
								  	</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showLashingUnlashing">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											LASHING/UNLASHING </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.lashingUnlashing}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showLashingUnlashing">
									<div class="control-label">
										<label class="col-md-5 control-label"> LASHING/UNLASHING </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.lashingUnlashing}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showNmOverTenMiles">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											NM Over 10 Miles </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.nmOverTenMiles}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showNmOverTenMiles">
									<div class="control-label">
										<label class="col-md-5 control-label"> NM Over 10 Miles </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.nmOverTenMiles}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showShorePowerUsage">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											SHORE POWER USAGE </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.shorePowerUsage}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showShorePowerUsage">
									<div class="control-label">
										<label class="col-md-5 control-label"> SHORE POWER USAGE </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.shorePowerUsage}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showCraneOtHours">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											CRANE OT HOURS </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.craneOtHours}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showCraneOtHours">
									<div class="control-label">
										<label class="col-md-5 control-label"> CRANE OT HOURS </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.craneOtHours}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showSuezCanalTransitCharges">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											SUEZ CANAL TRANSIT CHARGES </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.suezCanalTransitCharges}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showSuezCanalTransitCharges">
									<div class="control-label">
										<label class="col-md-5 control-label"> SUEZ CANAL TRANSIT CHARGES </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.suezCanalTransitCharges}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showMotorBoatUsedDays">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											MOTOR BOAT USED DAYS </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.motorBoatUsedDays}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showMotorBoatUsedDays">
									<div class="control-label">
										<label class="col-md-5 control-label"> MOTOR BOAT USED DAYS </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.motorBoatUsedDays}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showLastLineAshore">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											LAST LINE ASHORE </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.lastLineAshore}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showLastLineAshore">
									<div class="control-label">
										<label class="col-md-5 control-label"> LAST LINE ASHORE </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.lastLineAshore}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showNoOfWatchman">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											NO OF WATCHMAN </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.noOfWatchman}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showNoOfWatchman">
									<div class="control-label">
										<label class="col-md-5 control-label"> NO OF WATCHMAN </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.noOfWatchman}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showNoOfShift">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											NO OF SHIFT </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.noOfShift}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showNoOfShift">
									<div class="control-label">
										<label class="col-md-5 control-label"> NO OF SHIFT </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.noOfShift}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showNoOfGangsUsed">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											NO OF GANGS USED </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.noOfGangsUsed}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showNoOfGangsUsed">
									<div class="control-label">
										<label class="col-md-5 control-label"> NO OF GANGS USED </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.noOfGangsUsed}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showDepartureSpeedBoatHrs">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											DEPARTURE SPEEDBOAT HRS(QTY) </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.departureSpeedBoatHrs}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showDepartureSpeedBoatHrs">
									<div class="control-label">
										<label class="col-md-5 control-label"> DEPARTURE SPEEDBOAT HRS(QTY) </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.departureSpeedBoatHrs}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showDieselPrice">
									<label class="col-md-5 control-label" style="color: tomato;">Diesel Price
										</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.dieselPrice}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showDieselPrice">
									<label class="col-md-5 control-label">Diesel Price</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.dieselPrice}}</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showCustomsOvertimeHrsLoading">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											CUSTOMS OVERTIME HRS(Loading)</label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.customsOvertimeHrsLoading}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showCustomsOvertimeHrsLoading">
									<div class="control-label">
										<label class="col-md-5 control-label"> CUSTOMS OVERTIME HRS(Loading) </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.customsOvertimeHrsLoading}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showCustomsOvertimeHrsDischarge">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											CUSTOMS OVERTIME HRS(Discharge)</label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.customsOvertimeHrsDischarge}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showCustomsOvertimeHrsDischarge">
									<div class="control-label">
										<label class="col-md-5 control-label"> CUSTOMS OVERTIME HRS(Discharge) </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.customsOvertimeHrsDischarge}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showItt20Container">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;" ng-if="newdepartureReport.portCode!=='IMICT'">
											ITT 20 CONTAINER </label>
										<label class="col-md-5 control-label" style="color: tomato;" ng-if="newdepartureReport.portCode==='IMICT'">
											ITT LADEN 20 CONTAINER </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.itt20Container}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showItt20Container">
									<div class="control-label">
										<label class="col-md-5 control-label" ng-if="newdepartureReport.portCode!=='IMICT'"> ITT 20 CONTAINER </label>
										<label class="col-md-5 control-label" ng-if="newdepartureReport.portCode==='IMICT'"> ITT LADEN 20 CONTAINER </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.itt20Container}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showItt40Container">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;" ng-if="newdepartureReport.portCode!=='IMICT'">
											ITT 40 CONTAINER </label>
										<label class="col-md-5 control-label" style="color: tomato;" ng-if="newdepartureReport.portCode==='IMICT'">
											ITT LADEN 40 CONTAINER </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.itt40Container}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showItt40Container">
									<div class="control-label">
										<label class="col-md-5 control-label" ng-if="newdepartureReport.portCode!=='IMICT'"> ITT 40 CONTAINER </label>
										<label class="col-md-5 control-label" ng-if="newdepartureReport.portCode==='IMICT'"> ITT LADEN 40 CONTAINER </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.itt40Container}}</div>
									</div>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="showIttEmpty20Container && newdepartureReport.portCode==='IMICT'">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											ITT EMPTY 20 CONTAINER </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.ittEmpty20Container}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showIttEmpty20Container && newdepartureReport.portCode==='IMICT">
									<div class="control-label">
										<label class="col-md-5 control-label"> ITT EMPTY 20 CONTAINER </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.ittEmpty20Container}}</div>
									</div>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="showIttEmpty40Container && newdepartureReport.portCode==='IMICT'">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											ITT EMPTY 40 CONTAINER </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.ittEmpty40Container}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showIttEmpty40Container && newdepartureReport.portCode==='IMICT">
									<div class="control-label">
										<label class="col-md-5 control-label"> ITT EMPTY 40 CONTAINER </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.ittEmpty40Container}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showItt45Container && newdepartureReport.portCode!=='IMICT'">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											ITT 45 CONTAINER </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.itt45Container}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showItt45Container && newdepartureReport.portCode!=='IMICT'">
									<div class="control-label">
										<label class="col-md-5 control-label"> ITT 45 CONTAINER </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.itt45Container}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showShipGarbageVolume">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											SHIP GARBAGE VOLUME (IN METRIC CUBES) </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.shipGarbageVolume}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showShipGarbageVolume">
									<div class="control-label">
										<label class="col-md-5 control-label"> SHIP GARBAGE VOLUME (IN METRIC CUBES) </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.shipGarbageVolume}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4"
									ng-if="newdepartureReport.port.indexOf('CNTAG') > -1">
									<label class="col-md-5 control-label">Pilotage River hours</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.pilotageRiverHrs}}</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4"
									ng-if="newdepartureReport.port.indexOf('CNTAG') > -1">
									<label class="col-md-5 control-label">Pilotage Sea hours</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.pilotageSeaHrs}}</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" >
						                      <div class="control-label" ng-if="newdepartureReport.portCode==='ESCSP' || newdepartureReport.portCode==='ESBCN' || newdepartureReport.portCode==='ESTPN' || newdepartureReport.portCode==='ESBST' || newdepartureReport.portCode==='AEJE1' || newdepartureReport.portCode==='AEJE2' || newdepartureReport.portCode==='AEJE3' || newdepartureReport.portCode==='AEJE4' || newdepartureReport.portCode==='ESAPM'">
						                     	
							                    <label class="col-md-5 control-label"> SHIFTING </label> <label
										class="col-md-7 control-label text-left">{{newdepartureReport.shifting}}</label>
						        	</div>
						      </div>
						      
						      <div class="form-group col-md-5 col-lg-4" >
						                      <div class="control-label" ng-if="newdepartureReport.portCode==='SASCT' || newdepartureReport.portCode==='SARGT'">
						                     	
							                    <label class="col-md-5 control-label"> ADDITIONAL SHIFTING </label> <label
										class="col-md-7 control-label text-left">{{newdepartureReport.additionalShifting}}</label>
						        	</div>
						      </div>
						      
						      <div class="form-group col-md-5 col-lg-4" >
						                      <div class="control-label" ng-if="newdepartureReport.portCode==='MYPKG'">
						                     	
							                    <label class="col-md-5 control-label"> ADDITIONAL TUG USED </label> <label
										class="col-md-7 control-label text-left">{{newdepartureReport.additionalTugUsed}}</label>
						        	</div>
						      </div>
						      
						      <div class="form-group col-md-5 col-lg-4" >
						                      <div class="control-label" ng-if="newdepartureReport.portCode==='PICT' || newdepartureReport.portCode==='SAPT' || newdepartureReport.portCode==='KGTL'">
						                     	
							                    <label class="col-md-5 control-label"> BERTH 1 & 2 </label> <label
										class="col-md-7 control-label text-left">{{newdepartureReport.berthOneAndTwo}}</label>
						        	</div>
						      </div>
						      
						      <div class="form-group col-md-5 col-lg-4" >
						                      <div class="control-label" ng-if="newdepartureReport.portCode==='TRKMX' || newdepartureReport.portCode==='TRDIL' || newdepartureReport.portCode==='TRALI' || newdepartureReport.portCode==='TRSOC' || newdepartureReport.portCode==='TRAMB' || newdepartureReport.portCode==='TRGEM'">
						                     	
							                    <label class="col-md-5 control-label"> DARDANELLES PASSAGE </label> <label
										class="col-md-7 control-label text-left">{{newdepartureReport.dardanellesPassage}}</label>
						        	</div>
						      </div>
						      
						      <div class="form-group col-md-5 col-lg-4" >
						                      <div class="control-label" ng-if="newdepartureReport.portCode==='ITVDL'">
						                     	
							                    <label class="col-md-5 control-label"> TUG SERVICE WITHOUT SHIP AID </label> <label
										class="col-md-7 control-label text-left">{{newdepartureReport.tugServiceWithoutShipAid}}</label>
						        	</div>
						      </div>
						      
						      <div class="form-group col-md-5 col-lg-4" >
						                      <div class="control-label" ng-if="newdepartureReport.portCode==='ITVDL'">
						                     	
							                    <label class="col-md-5 control-label"> TUG PUSHING/MANOEUVRING </label> <label
										class="col-md-7 control-label text-left">{{newdepartureReport.tugPushing}}</label>
						        	</div>
						      </div>
								
                               <div class="form-group col-md-5 col-lg-4" >
						                      <div class="control-label" ng-if="newdepartureReport.port.indexOf('EGSOK') > -1">
						                     	
							                    <label class="col-md-5 control-label"> Tug Usage Overtime </label> <label
										class="col-md-7 control-label text-left">{{newdepartureReport.tugOvertime}}</label>
						        	</div>
						      </div>
						      
						      <div class="form-group col-md-5 col-lg-4" >
						                      <div class="control-label" ng-if="newdepartureReport.port.indexOf('SOBBO') > -1">
						                     	
							                    <label class="col-md-5 control-label"> Under Deck </label> <label
										class="col-md-7 control-label text-left">{{newdepartureReport.underDeck}}</label>
						        	</div>
						      </div>
						      
						      <div class="form-group col-md-5 col-lg-4" >
						                      <div class="control-label" ng-if="newdepartureReport.port.indexOf('SOBBO') > -1">
						                     	
							                    <label class="col-md-5 control-label"> On Deck </label> <label
										class="col-md-7 control-label text-left">{{newdepartureReport.onDeck}}</label>
						        	</div>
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
								</div> -->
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

								<!-- <div class="form-group col-md-5 col-lg-4">
									<label class="col-md-5 control-label" >
										Tug-1-hp : </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.tug1hp}}</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" >
									<label class="col-md-5 control-label" >
										Tug-2-hp : </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.tug2hp}}</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" >
									<label class="col-md-5 control-label" >
										Tug-3-hp : </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.tug3hp}}</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" >
									<label class="col-md-5 control-label" >
										Tug-4-hp : </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.tug4hp}}</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showLightingDues">
									<label class="col-md-5 control-label" style="color: tomato;">Light Dues(is Applicable) : </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.tuesCheck}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showLightingDues">
									<label class="col-md-5 control-label">Light Dues(is Applicable) : </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.tuesCheck}}</div>
								</div> -->

									<div class="form-group col-md-5 col-lg-4"
									ng-if="newdepartureReport.port.indexOf('KRPUS') > -1  || newdepartureReport.port.indexOf('KRKAN') > -1 || newdepartureReport.port.indexOf('KRPUS') > -1  ">
									<label class="col-md-5 control-label" >
										No of Tractors : </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.noofTractor}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="newdepartureReport.port.indexOf('KWSWK') > -1  || newdepartureReport.port.indexOf('KWKWI') > -1 || newdepartureReport.port.indexOf('KWSAA') > -1  ">
									<label class="col-md-5 control-label"> Number Of Berth
									</label> <label class="col-md-7 control-label text-left">{{newdepartureReport.numOfBerth}}</label>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="newdepartureReport.portCode==='CNSHA' || newdepartureReport.portCode==='CNNGB' || newdepartureReport.portCode==='CNDCB'
						|| newdepartureReport.portCode==='CNTAO' || newdepartureReport.portCode==='CNXMN' || newdepartureReport.portCode==='CNTSN' || newdepartureReport.portCode==='CNHUA'
						 || newdepartureReport.portCode==='CNSHK' || newdepartureReport.portCode==='CNTAG' || newdepartureReport.portCode==='CNNSA'" >
									<label class="col-md-5 control-label" >
										Tonnage Dues : </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.tonnageDues}}</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="newdepartureReport.portCode==='CNSHA' || newdepartureReport.portCode==='CNNGB' || newdepartureReport.portCode==='CNDCB'
						|| newdepartureReport.portCode==='CNTAO' || newdepartureReport.portCode==='CNXMN'" >
									<label class="col-md-5 control-label" >
										Holiday : </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newdepartureReport.holiday}}</div>
								</div>


								<div class="col-sm-12 control-label">Note: To Calculate
									Total Tug-UnBerthing Time, Each Tug mins is rounded-off to 15
									mins</div>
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
														<!-- 1. Bunker Supply -->
														<tr>
															<td class="text-center" style="vertical-align: middle;">Bunker
																Supply</td>
															<td class="text-center"
																ng-style="changebunkerSupplyFoQty ? {'color':'tomato'} : {}">{{newdepartureReport.bunkerSupplyFoQty}}</td>
															<td class="text-center"
																ng-style="changebunkerSupplyDate ? {'color':'tomato'} : {}">{{newdepartureReport.bunkerSupplyDate}}</td>
															<td class="text-center"
																ng-style="changebunkerSupplyDoQty ? {'color':'tomato'} : {}">{{newdepartureReport.bunkerSupplyDoQty}}</td>
														</tr>
														<!-- 2. Vessel Ready for Sailing -->
														<tr>
															<td class="text-center" style="vertical-align: middle;">Vessel
																Ready for Sailing <span style="color: red;">*</span>
															</td>
															<td class="text-center"
																ng-style="changevesselReadyForSailFoQty ? {'color':'tomato'} : {}">{{newdepartureReport.vesselReadyForSailFoQty}}</td>
															<td class="text-center"
																ng-style="showvesselReadyForSail ? {'color':'tomato'} : {}">{{newdepartureReport.vesselReadyForSail}}</td>
															<td class="text-center"
																ng-style="changevesselReadyForSailDoQty ? {'color':'tomato'} : {}">{{newdepartureReport.vesselReadyForSailDoQty}}</td>
														</tr>
														<!-- 3. Pilot on Board for Sailing -->
														<tr>
															<td class="text-center" style="vertical-align: middle;">Pilot
																on Board for Sailing <span style="color: red;">*</span>
															</td>
															<td class="text-center"
																ng-style="changepobForSailingFoQty ? {'color':'tomato'} : {}">{{newdepartureReport.pobForSailingFoQty}}</td>
															<td class="text-center"
																ng-style="changepobForSailing ? {'color':'tomato'} : {}">{{newdepartureReport.pobForSailing}}</td>
															<td class="text-center"
																ng-style="changepobForSailingDoQty ? {'color':'tomato'} : {}">{{newdepartureReport.pobForSailingDoQty}}</td>
														</tr>
														<!-- 4. Vessel unberthed -->
														<tr>
															<td class="text-center" style="vertical-align: middle;">Vessel
																unberthed <span style="color: red;">*</span>
															</td>
															<td class="text-center"
																ng-style="changevesselUnberthedFoQty ? {'color':'tomato'} : {}">{{newdepartureReport.vesselUnberthedFoQty}}</td>
															<td class="text-center"
																ng-style="changevesselUnberthed ? {'color':'tomato'} : {}">{{newdepartureReport.vesselUnberthed}}</td>
															<td class="text-center"
																ng-style="changevesselUnberthedDoQty ? {'color':'tomato'} : {}">{{newdepartureReport.vesselUnberthedDoQty}}</td>
														</tr>
														<!-- 5. BOSP -->
														<tr>
															<td class="text-center" style="vertical-align: middle;">BOSP</td>
															<td class="text-center"
																ng-style="changebospFoQty ? {'color':'tomato'} : {}">{{newdepartureReport.bospFoQty}}</td>
															<td class="text-center"
																ng-style="changebospDate ? {'color':'tomato'} : {}">{{newdepartureReport.bospDate}}</td>
															<td class="text-center"
																ng-style="changebospDoQty ? {'color':'tomato'} : {}">{{newdepartureReport.bospDoQty}}</td>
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
											ng_model="newdepartureReport.additionalTugUsed" value="YES"
											name="additionalTugUsed" disabled> <i></i> yes
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="newdepartureReport.additionalTugUsed" value="NO"
											name="additionalTugUsed" disabled> <i></i> No
										</label>
									</div>
								</div>

							</div>
						</div>

						<div class="col-sm-12"
							ng-if="newdepartureReport.additionalTugUsed == 'YES'"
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
													ng-model="newdepartureReport.tugsMand.mandTugsUsed"
													value="{{newdepartureReport.tugsMand.mandTugsUsed}}" ng-disabled="true"></td>
												<td class="text-center"><label class="i-checks">
														<input type="radio" class="radiobox style-0"
														ng_model="newdepartureReport.tugsMand.isBowThrustOpr" value="Y"
														name="isBowThrustOpr" disabled> <i></i> Yes
												</label> <label class="i-checks"> <input type="radio"
														class="radiobox style-0"
														ng_model="newdepartureReport.tugsMand.isBowThrustOpr" value="N"
														name="isBowThrustOpr" disabled> <i></i> No
												</label></td>
												<td class="text-center"><input type="number" style="text-align: center;"
													class="form-control input-sm"
													ng-model="newdepartureReport.tugsMand.bowThrustUsed"
													value="{{newdepartureReport.tugsMand.bowThrustUsed}}" ng-disabled="true"></td>
												<td class="text-center">
													<!-- <input type="text" class="form-control input-sm" ng-model="tugsMand.mandRemarks" value="{{tugsMand.mandRemarks}}"> -->
													<textarea class="form-control input-sm" rows="2" cols="105" style="text-align: center;"
														ng-model="newdepartureReport.tugsMand.mandRemarks"
														value="{{newdepartureReport.tugsMand.mandRemarks}}" readonly/></textarea>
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
							<div class="panel-body ">
								<div class="widget-body no-padding ">
									<div class="table-responsive ">
										<!-- <table class="table b-t b-light dataTable no-footer">
											<thead>
												<tr>
													<th class="width_30 text-center">Bunker</th>
													<th class="text-center"
														ng-repeat="bunkerType in newdepartureReport.bunkerTypeList track by $index">{{bunkerType.bunkerDescription}}</th>
												</tr>
											</thead>
											<tbody>
											<tr
												ng-if="newdepartureReport.bunkerTypeList.length > 0 && departureReport.bunkerTypeList[0].robStatus == 'Y'"">
												<td class="width_30 text-center">ROB Arrival</td>

												<td class="text-center"
													ng-if="showrobArrivalfuelquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[0].robArrival"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showrobArrivalfuelquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[0].robArrival" readonly></td>
												<td class="text-center"
													ng-if="showrobArrivalgasquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[1].robArrival"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showrobArrivalgasquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[1].robArrival" readonly></td>
												<td class="text-center"
													ng-if="showrobArrivalwaterquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[2].robArrival"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showrobArrivalwaterquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[2].robArrival" readonly></td>
												<td class="text-center"
													ng-if="showrobArrivalmiscellaneousquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[3].robArrival"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showrobArrivalmiscellaneousquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[3].robArrival" readonly></td>
												<td class="text-center"
													ng-if="showrobArrivalfobargingquantityrate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[4].robArrival"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showrobArrivalfobargingquantityrate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[4].robArrival" readonly></td>
												<td class="text-center"
													ng-if="showrobArrivalgobargingquantityrate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[5].robArrival"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showrobArrivalgobargingquantityrate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[5].robArrival" readonly></td>
												<td class="text-center"
													ng-if="showrobArrivalartilleryquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[6].robArrival"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showrobArrivalartilleryquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[6].robArrival" readonly></td>
												<td class="text-center"
													ng-if="showrobArrivalindustrialquantityrate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[7].robArrival"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showrobArrivalindustrialquantityrate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[7].robArrival" readonly></td>
											</tr>
											<tr>
												<td class="width_30 text-center">Received</td>
												<td class="text-center" ng-if="showreceivedfuelquantityRate">
													<input type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[0].bunkerReceived"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showreceivedfuelquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[0].bunkerReceived" readonly>
												</td>
												<td class="text-center" ng-if="showreceivedgasquantityRate">
													<input type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[1].bunkerReceived"
													style="background-color: #3CBC8D; color: tomato;" readonly>
													
												</td>
												<td class="text-center" ng-if="!showreceivedgasquantityRate">
													<input type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[1].bunkerReceived" readonly>
												</td>
												<td class="text-center"
													ng-if="showreceivedwaterquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[2].bunkerReceived"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showreceivedwaterquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[2].bunkerReceived" readonly>
												</td>
												<td class="text-center"
													ng-if="showreceivedmiscellaneousquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[3].bunkerReceived"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showreceivedmiscellaneousquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[3].bunkerReceived" readonly></td>
												<td class="text-center"
													ng-if="showreceivedfobargingquantityrate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[4].bunkerReceived"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showreceivedfobargingquantityrate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[4].bunkerReceived" readonly></td>
												<td class="text-center"
													ng-if="showreceivedgobargingquantityrate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[5].bunkerReceived"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showreceivedgobargingquantityrate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[5].bunkerReceived" readonly></td>
												<td class="text-center"
													ng-if="showreceivedartilleryquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[6].bunkerReceived"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showreceivedartilleryquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[6].bunkerReceived" readonly></td>
												<td class="text-center"
													ng-if="showreceivedindustrialquantityrate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[7].bunkerReceived"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showreceivedindustrialquantityrate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[7].bunkerReceived" readonly></td>
											</tr>
											<tr>
												<td class="width_30 text-center">Departure</td>
												<td class="text-center"
													ng-if="showdeparturefuelquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[0].bunkerDeparture"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showdeparturefuelquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[0].bunkerDeparture" readonly>
												</td>
												<td class="text-center" ng-if="showdeparturegasquantityRate">
													<input type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[1].bunkerDeparture"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showdeparturegasquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[1].bunkerDeparture" readonly>
												</td>
												<td class="text-center"
													ng-if="showdeparturewaterquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[2].bunkerDeparture"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showdeparturewaterquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[2].bunkerDeparture" readonly>
												</td>
												<td class="text-center"
													ng-if="showdeparturemiscellaneousquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[3].bunkerDeparture"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showdeparturemiscellaneousquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[3].bunkerDeparture" readonly>
												</td>
												<td class="text-center"
													ng-if="showdeparturefobargingquantityrate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[4].bunkerDeparture"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showdeparturefobargingquantityrate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[4].bunkerDeparture" readonly>
												</td>
												<td class="text-center"
													ng-if="showdeparturegobargingquantityrate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[5].bunkerDeparture"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showdeparturegobargingquantityrate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[5].bunkerDeparture" readonly>
												</td>
												<td class="text-center"
													ng-if="showdepartureartilleryquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[6].bunkerDeparture"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showdepartureartilleryquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[6].bunkerDeparture" readonly>
												</td>
												<td class="text-center"
													ng-if="showdepartureindustrialquantityrate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[7].bunkerDeparture"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showdepartureindustrialquantityrate"><input
													type="text" class="form-control input-sm"
													ng-model="newdepartureReport.bunkerTypeList[7].bunkerDeparture" readonly>
												</td>
											</tr>
											
											
											
											
											
											
											
											
											</tbody>
										</table> -->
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
													<th colspan=1 class="width_13 text-center">Remarks<span style="color: red;">*</span></th>
													<th colspan=1 class="width_7 text-center">Uploaded Files</th>
												</tr>
											</thead>

											<tbody
												ng-repeat="(trIndex, row) in departureReport.miscelListCr">
												<tr>
												    <td></td>
													<td><label class="col-md-7 control-label text-center">{{row.description}}</label></td>
													<td><label class="col-md-7 control-label text-center">{{row.costType}}</label></td>
													<td><label class="col-md-7 control-label text-center">{{row.currency}}</label></td>
													<td><label class="col-md-7 control-label text-center">{{row.exChange}}</label></td>
													<td><label class="col-md-7 control-label text-center">{{row.cost}}</label></td>
													<td><label class="col-md-7 control-label text-center">{{row.amount}}</label></td>
													<td><label class="col-md-7 control-label text-center">{{row.remarks}}</label></td>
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
												</tr>
											</tbody>

										</table>

									</div>
								</div>
							</div>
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

								<!-- <div class="form-group col-md-5 col-lg-4"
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
								</div> -->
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
									ng-if="!showcompletedLoading">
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

								<!-- <div class="form-group col-md-5 col-lg-4"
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
								</div> -->

								<!-- <div class="form-group col-md-5 col-lg-4"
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
								</div> -->
							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								

								<!-- <div class="form-group col-md-5 col-lg-4" ng-if="showcosp">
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
								</div> -->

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

								<!-- <div class="form-group col-md-5 col-lg-4"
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
								</div> -->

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
						
						<!-- ADDED BY SUNDAR FOR YEHOD PORT (PORT TARIFF UPDATION _YEHOD) && (PORT TARIFF - UPDATION) -->

						<div class="col-sm-12"
							ng-if="olddepartureReport.portCode==='YEHOD'">
							<fieldset ng-disabled="viewDisable">

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showLashingUnlashingContainerCountOnHoliday">
									<label class="col-md-5 control-label" style="color: tomato;">
										LASHING AND UNLASHING CONTAINER COUNT ON HOLIDAY </label>
									<div class="col-md-7 padding-top-10">
										{{olddepartureReport.lashingUnlashingContainerCountOnHoliday}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showLashingUnlashingContainerCountOnHoliday">
									<label class="col-md-5 control-label"> LASHING AND
										UNLASHING CONTAINER COUNT ON HOLIDAY </label>
									<div class="col-md-7 padding-top-10">
										{{olddepartureReport.lashingUnlashingContainerCountOnHoliday}}</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showLashingUnlashingContainerCountAfterMidNight">
									<label class="col-md-5 control-label" style="color: tomato;">
										LASHING AND UNLASHING CONTAINER COUNT AFTER MIDNIGHT </label>
									<div class="col-md-7 padding-top-10">
										{{olddepartureReport.lashingUnlashingContainerCountAfterMidNight}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showLashingUnlashingContainerCountAfterMidNight">
									<label class="col-md-5 control-label"> LASHING AND
										UNLASHING CONTAINER COUNT AFTER MIDNIGHT </label>
									<div class="col-md-7 padding-top-10">
										{{olddepartureReport.lashingUnlashingContainerCountAfterMidNight}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showReHatchCover">
									<label class="col-md-5 control-label" style="color: tomato;">
										RE HATCH COVER </label>
									<div class="col-md-7 padding-top-10">
										{{olddepartureReport.reHatchCover}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showReHatchCover">
									<label class="col-md-5 control-label"> RE HATCH COVER </label>
									<div class="col-md-7 padding-top-10">
										{{olddepartureReport.reHatchCover}}</div>
								</div>

							</fieldset>
						</div>
						
						<div class="col-sm-12"
							ng-if="olddepartureReport.portCode==='YEHOD'">
							<fieldset ng-disabled="viewDisable">

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showHatchCoverMovesDuringTheHoliday">
									<label class="col-md-5 control-label" style="color: tomato;">
										HATCH COVER MOVES DURING THE HOLIDAY </label>
									<div class="col-md-7 padding-top-10">
										{{olddepartureReport.hatchCoverMovesDuringTheHoliday}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showHatchCoverMovesDuringTheHoliday">
									<label class="col-md-5 control-label"> HATCH COVER
										MOVES DURING THE HOLIDAY </label>
									<div class="col-md-7 padding-top-10">
										{{olddepartureReport.hatchCoverMovesDuringTheHoliday}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showHatchCoverMovesAfterMidNight">
									<label class="col-md-5 control-label" style="color: tomato;">
										HATCH COVER MOVES AFTER MIDNIGHT </label>
									<div class="col-md-7 padding-top-10">
										{{olddepartureReport.hatchCoverMovesAfterMidNight}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showHatchCoverMovesAfterMidNight">
									<label class="col-md-5 control-label"> HATCH COVER
										MOVES AFTER MIDNIGHT </label>
									<div class="col-md-7 padding-top-10">
										{{olddepartureReport.hatchCoverMovesAfterMidNight}}</div>
								</div>

							</fieldset>
						</div>
						
						<!-- ADDED BY SUNDAR FOR YEHOD PORT (PORT TARIFF UPDATION _YEHOD) -->
						
						<div class="col-sm-12"
							ng-if="olddepartureReport.portCode==='INCCU'">
							<fieldset ng-disabled="viewDisable">

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showDoubleBanging">
									<label class="col-md-5 control-label" style="color: tomato;">
										DOUBLE BANGING </label>
									<div class="col-md-7 padding-top-10">{{olddepartureReport.doubleBanging}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showDoubleBanging">
									<label class="col-md-5 control-label"> DOUBLE BANGING </label>
									<div class="col-md-7 padding-top-10">{{olddepartureReport.doubleBanging}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showNsdIdleBerthDate">
									<label class="col-md-5 control-label" style="color: tomato;">
										NSD IDLE BERTH </label>
									<div class="col-md-7 padding-top-10">
										{{olddepartureReport.nsdIdleBerthDate}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showNsdIdleBerthDate">
									<label class="col-md-5 control-label"> NSD IDLE BERTH </label>
									<div class="col-md-7 padding-top-10">
										{{olddepartureReport.nsdIdleBerthDate}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showNsdIdleUnberthDate">
									<label class="col-md-5 control-label" style="color: tomato;">
										NSD IDLE UNBERTH </label>
									<div class="col-md-7 padding-top-10">
										{{olddepartureReport.nsdIdleUnberthDate}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showNsdIdleUnberthDate">
									<label class="col-md-5 control-label"> NSD IDLE UNBERTH
									</label>
									<div class="col-md-7 padding-top-10">
										{{olddepartureReport.nsdIdleUnberthDate}}</div>
								</div>

							</fieldset>
						</div>
						
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">

								<div class="form-group col-md-5 col-lg-4" ng-if="showgearBox20">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											Gearbox 20</label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.gearBox20}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showgearBox20">
									<div class="control-label">
										<label class="col-md-5 control-label"> Gearbox 20</label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.gearBox20}}</div>
									</div>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="showgearBox40">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											Gearbox 40</label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.gearBox40}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showgearBox40">
									<div class="control-label">
										<label class="col-md-5 control-label"> Gearbox 40</label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.gearBox40}}</div>
									</div>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="showgearBox">
									<!-- <div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											Gearbox </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.gearBox}}</div>
									</div> -->
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showgearBox">
									<!-- <div class="control-label">
										<label class="col-md-5 control-label"> Gearbox </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.gearBox}}</div>
									</div> -->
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
								<!-- <div class="form-group col-md-5 col-lg-4" ng-if="showslotLoss">
									<label class="col-md-5 control-label" style="color: tomato;">Slot
										Loss</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.slotLoss}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="showslotLoss">
									<label class="col-md-5 control-label">Slot Loss</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.slotLoss}}</div>
								</div> -->

							</fieldset>
						</div>
						
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4" ng-if="showpilotHrs">
									<label class="col-md-5 control-label" style="color: tomato;">
										Pilotage Hrs </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.pilotHrs}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showpilotHrs">
									<label class="col-md-5 control-label"> Pilotage Hrs </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.pilotHrs}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showmoorBoattHrs">
									<label class="col-md-5 control-label" style="color: tomato;">
										Mooring Boat hours </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.moorBoattHrs}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showmoorBoattHrs">
									<label class="col-md-5 control-label"> Mooring Boat
										hours </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.moorBoattHrs}}</div>
								</div>
							</fieldset>
						</div>

						<!-- <div class="col-sm-12">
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
						</div> -->
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<!-- <div class="form-group col-md-5 col-lg-4"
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
									ng-if="showlsMgoQty">
									<label class="col-md-5 control-label" style="color: tomato;">LSMGO Qty
										</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.lsMgoQty}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showlsMgoQty">
									<label class="col-md-5 control-label">LSMGO Qty</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.lsMgoQty}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showlsMgoRate">
									<label class="col-md-5 control-label" style="color: tomato;">LSMGO Rate
										</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.lsMgoRate}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showlsMgoRate">
									<label class="col-md-5 control-label">LSMGO Rate</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.lsMgoRate}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showvlsFoQty">
									<label class="col-md-5 control-label" style="color: tomato;">VLSFO Qty
										</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.vlsFoQty}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showvlsFoQty">
									<label class="col-md-5 control-label">VLSFO Qty</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.vlsFoQty}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showvlsFoRate">
									<label class="col-md-5 control-label" style="color: tomato;">VLSFO Rate
										</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.vlsFoRate}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showvlsFoRate">
									<label class="col-md-5 control-label">VLSFO Rate</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.vlsFoRate}}</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showNoOfPilotage">
									<label class="col-md-5 control-label" style="color: tomato;">No Of Pilotage
										</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.noOfPilotage}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showNoOfPilotage">
									<label class="col-md-5 control-label">No Of Pilotage</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.noOfPilotage}}</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showHkgTugInTime">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											HKG TUG IN TIME </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.hkgTugInTime}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showHkgTugInTime">
									<div class="control-label">
										<label class="col-md-5 control-label"> HKG TUG IN TIME </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.hkgTugInTime}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showHkgTugOutTime">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											HKG TUG OUT TIME </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.hkgTugOutTime}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showHkgTugOutTime">
									<div class="control-label">
										<label class="col-md-5 control-label"> HKG TUG OUT TIME </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.hkgTugOutTime}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showBunkerAdjHours">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											BUNKER ADJ HOURS </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.bunkerAdjHours}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showBunkerAdjHours">
									<div class="control-label">
										<label class="col-md-5 control-label"> BUNKER ADJ HOURS </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.bunkerAdjHours}}</div>
									</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showNumberOfMarineEventAlert">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											NUMBER OF MARINE EVENT ALERT </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.numberOfMarineEventAlert}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showNumberOfMarineEventAlert">
									<div class="control-label">
										<label class="col-md-5 control-label"> NUMBER OF
											MARINE EVENT ALERT </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.numberOfMarineEventAlert}}</div>
									</div>
								</div>
								
								ADDED BY JAWAHIR FOR ESTTI PORT (TT2500023)

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showNumberOfRopesUsed">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											Number of Ropes Used </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.numberOfRopesUsed}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showNumberOfRopesUsed">
									<div class="control-label">
										<label class="col-md-5 control-label"> Number of Ropes Used </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.numberOfRopesUsed}}</div>
									</div>
								</div>

								ADDED BY PRATHAP FOR LIBYA PORTS (TT2500077)

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showHatchCoverCbmM3">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											Hatch cover CBM(M3)</label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.hatchCoverCbmM3}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showHatchCoverCbmM3">
									<div class="control-label">
										<label class="col-md-5 control-label"> Hatch cover CBM(M3) </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.hatchCoverCbmM3}}</div>
									</div>
								</div>
								
								ADDED BY JAWAHIR FOR IDSUB PORT (TT2500047)

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showTotalOilConsumption">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											Total Oil Consumption </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.totalOilConsumption}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showTotalOilConsumption">
									<div class="control-label">
										<label class="col-md-5 control-label"> Total Oil Consumption </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.totalOilConsumption}}</div>
									</div>
								</div>

								ADDED BY JAWAHIR FOR AECSP, AEKHL PORT (TT2500111)

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showFuelPriceForMgo">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											Fuel Price for MGO </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.fuelPriceForMgo}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showFuelPriceForMgo">
									<div class="control-label">
										<label class="col-md-5 control-label"> Fuel Price for MGO </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.fuelPriceForMgo}}</div>
									</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showLashingUnlashingCtnr">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											Fuel Price for MGO </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.lashingUnlashingCtnr}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showLashingUnlashingCtnr">
									<div class="control-label">
										<label class="col-md-5 control-label"> Lashing/Unlashing CTNR </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.lashingUnlashingCtnr}}</div>
									</div>
								</div>

								ADDED BY JAWAHIR FOR ESCSP PORT (TT2500147)

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showHatchCoverOvertimeShift">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											Hatch Cover Overtime Shift </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.hatchCoverOvertimeShift.join(', ')}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showHatchCoverOvertimeShift">
									<div class="control-label">
										<label class="col-md-5 control-label"> Hatch Cover Overtime Shift </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.hatchCoverOvertimeShift.join(', ')}}</div>
									</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showNoOfOvertimeHatchesShift1">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											Number of Overtime Hatches - Shift 1 </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.noOfOvertimeHatchesShift1}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showNoOfOvertimeHatchesShift1">
									<div class="control-label">
										<label class="col-md-5 control-label"> Number of Overtime Hatches - Shift 1 </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.noOfOvertimeHatchesShift1}}</div>
									</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showNoOfOvertimeHatchesShift2">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											Number of Overtime Hatches - Shift 2 </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.noOfOvertimeHatchesShift2}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showNoOfOvertimeHatchesShift2">
									<div class="control-label">
										<label class="col-md-5 control-label"> Number of Overtime Hatches - Shift 2 </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.noOfOvertimeHatchesShift2}}</div>
									</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showNoOfOvertimeHatchesShift3">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											Number of Overtime Hatches - Shift 3 </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.noOfOvertimeHatchesShift3}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showNoOfOvertimeHatchesShift3">
									<div class="control-label">
										<label class="col-md-5 control-label"> Number of Overtime Hatches - Shift 3 </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.noOfOvertimeHatchesShift3}}</div>
									</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showNoOfOvertimeHatchesShift4">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											Number of Overtime Hatches - Shift 4 </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.noOfOvertimeHatchesShift4}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showNoOfOvertimeHatchesShift4">
									<div class="control-label">
										<label class="col-md-5 control-label"> Number of Overtime Hatches - Shift 4 </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.noOfOvertimeHatchesShift4}}</div>
									</div>
								</div>
								
								ADDED BY JAWAHIR FOR EGSUZ PORT (TT2500044 UPDATED)

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showScnt">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											SCNT </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.scnt}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showScnt">
									<div class="control-label">
										<label class="col-md-5 control-label"> SCNT </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.scnt}}</div>
									</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showSdrRate">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">SDR RATE </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.sdrRate}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showSdrRate">
									<div class="control-label">
										<label class="col-md-5 control-label"> SDR RATE </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.sdrRate}}</div>
									</div>
								</div>

								<div class="form-group col-md-5 col-lg-4" >
								    <div class="control-label" ng-if="newdepartureReport.portCode==='EGSUZ'">	
								         <label class="col-md-5 control-label"> South Bound Vessel </label> <label
										class="col-md-7 control-label text-left">{{olddepartureReport.southBondVessel}}</label>
								  	</div>
								</div>

								<div class="form-group col-md-5 col-lg-4" >
								    <div class="control-label" ng-if="newdepartureReport.portCode==='EGSUZ'">	
								         <label class="col-md-5 control-label"> North Bound Vessel </label> <label
										class="col-md-7 control-label text-left">{{olddepartureReport.northBondVessel}}</label>
								  	</div>
								</div>

								<div class="form-group col-md-5 col-lg-4"
									ng-if="showTiresOnDeck">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											Tires On Deck </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.tiresOnDeck}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showTiresOnDeck">
									<div class="control-label">
										<label class="col-md-5 control-label"> Tires On Deck </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.tiresOnDeck}}</div>
									</div>
								</div>
								
								ADDED BY JAWAHIR FOR EGYPT PORTS (TT2500064)

								<div class="form-group col-md-5 col-lg-4" >
								    <div class="control-label">	
								         <label class="col-md-5 control-label"> Berth to Berth Shifting </label> <label
										class="col-md-7 control-label text-left">{{olddepartureReport.berthToBerthShifting}}</label>
								  	</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showLashingUnlashing">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											LASHING/UNLASHING </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.lashingUnlashing}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showLashingUnlashing">
									<div class="control-label">
										<label class="col-md-5 control-label"> LASHING/UNLASHING </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.lashingUnlashing}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showNmOverTenMiles">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											NM Over 10 Miles </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.nmOverTenMiles}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showNmOverTenMiles">
									<div class="control-label">
										<label class="col-md-5 control-label"> NM Over 10 Miles </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.nmOverTenMiles}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showShorePowerUsage">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											SHORE POWER USAGE </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.shorePowerUsage}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showShorePowerUsage">
									<div class="control-label">
										<label class="col-md-5 control-label"> SHORE POWER USAGE </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.shorePowerUsage}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showCraneOtHours">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											CRANE OT HOURS </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.craneOtHours}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showCraneOtHours">
									<div class="control-label">
										<label class="col-md-5 control-label"> CRANE OT HOURS </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.craneOtHours}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showSuezCanalTransitCharges">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											SUEZ CANAL TRANSIT CHARGES </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.suezCanalTransitCharges}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showSuezCanalTransitCharges">
									<div class="control-label">
										<label class="col-md-5 control-label"> SUEZ CANAL TRANSIT CHARGES </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.suezCanalTransitCharges}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showMotorBoatUsedDays">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											MOTOR BOAT USED DAYS </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.motorBoatUsedDays}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showMotorBoatUsedDays">
									<div class="control-label">
										<label class="col-md-5 control-label"> MOTOR BOAT USED DAYS </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.motorBoatUsedDays}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showLastLineAshore">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											LAST LINE ASHORE </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.lastLineAshore}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showLastLineAshore">
									<div class="control-label">
										<label class="col-md-5 control-label"> LAST LINE ASHORE </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.lastLineAshore}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showNoOfWatchman">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											NO OF WATCHMAN </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.noOfWatchman}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showNoOfWatchman">
									<div class="control-label">
										<label class="col-md-5 control-label"> NO OF WATCHMAN </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.noOfWatchman}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showNoOfShift">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											NO OF SHIFT </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.noOfShift}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showNoOfShift">
									<div class="control-label">
										<label class="col-md-5 control-label"> NO OF SHIFT </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.noOfShift}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showNoOfGangsUsed">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											NO OF GANGS USED </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.noOfGangsUsed}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showNoOfGangsUsed">
									<div class="control-label">
										<label class="col-md-5 control-label"> NO OF GANGS USED </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.noOfGangsUsed}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showDepartureSpeedBoatHrs">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											DEPARTURE SPEEDBOAT HRS(QTY) </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.departureSpeedBoatHrs}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showDepartureSpeedBoatHrs">
									<div class="control-label">
										<label class="col-md-5 control-label"> DEPARTURE SPEEDBOAT HRS(QTY) </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.departureSpeedBoatHrs}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showDieselPrice">
									<label class="col-md-5 control-label" style="color: tomato;">Diesel Price
										</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.dieselPrice}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showDieselPrice">
									<label class="col-md-5 control-label">Diesel Price</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.dieselPrice}}</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showCustomsOvertimeHrsLoading">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											CUSTOMS OVERTIME HRS(Loading)</label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.customsOvertimeHrsLoading}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showCustomsOvertimeHrsLoading">
									<div class="control-label">
										<label class="col-md-5 control-label"> CUSTOMS OVERTIME HRS(Loading) </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.customsOvertimeHrsLoading}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showCustomsOvertimeHrsDischarge">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											CUSTOMS OVERTIME HRS(Discharge)</label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.customsOvertimeHrsDischarge}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showCustomsOvertimeHrsDischarge">
									<div class="control-label">
										<label class="col-md-5 control-label"> CUSTOMS OVERTIME HRS(Discharge) </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.customsOvertimeHrsDischarge}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showItt20Container">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;" ng-if="olddepartureReport.portCode!=='IMICT'">
											ITT 20 CONTAINER </label>
										<label class="col-md-5 control-label" style="color: tomato;" ng-if="olddepartureReport.portCode==='IMICT'">
											ITT LADEN 20 CONTAINER </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.itt20Container}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showItt20Container">
									<div class="control-label">
										<label class="col-md-5 control-label" ng-if="olddepartureReport.portCode!=='IMICT'"> ITT 20 CONTAINER </label>
										<label class="col-md-5 control-label" style="color: tomato;" ng-if="olddepartureReport.portCode==='IMICT'"> ITT LADEN 20 CONTAINER </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.itt20Container}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showItt40Container">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;" ng-if="olddepartureReport.portCode!=='IMICT'">
											ITT 40 CONTAINER </label>
										<label class="col-md-5 control-label" style="color: tomato;" ng-if="olddepartureReport.portCode==='IMICT'">
											ITT LADEN 40 CONTAINER </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.itt40Container}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showItt40Container">
									<div class="control-label">
										<label class="col-md-5 control-label" ng-if="olddepartureReport.portCode!=='IMICT'"> ITT 40 CONTAINER </label>
										<label class="col-md-5 control-label" style="color: tomato;" ng-if="olddepartureReport.portCode==='IMICT'">
											ITT LADEN 40 CONTAINER </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.itt40Container}}</div>
									</div>
								</div>
								
								ADDED BY JAWAHIR FOR IMICT PORT TT2500098

								<div class="form-group col-md-5 col-lg-4" ng-if="showIttEmpty20Container && olddepartureReport.portCode==='IMICT'">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											ITT EMPTY 20 CONTAINER </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.ittEmpty20Container}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showIttEmpty20Container && olddepartureReport.portCode==='IMICT">
									<div class="control-label">
										<label class="col-md-5 control-label"> ITT EMPTY 20 CONTAINER </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.ittEmpty20Container}}</div>
									</div>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="showIttEmpty40Container && olddepartureReport.portCode==='IMICT'">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											ITT EMPTY 40 CONTAINER </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.ittEmpty40Container}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showIttEmpty40Container && olddepartureReport.portCode==='IMICT">
									<div class="control-label">
										<label class="col-md-5 control-label"> ITT EMPTY 40 CONTAINER </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.ittEmpty40Container}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showItt45Container && olddepartureReport.portCode!=='IMICT'">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											ITT 45 CONTAINER </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.itt45Container}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showItt45Container && olddepartureReport.portCode!=='IMICT'">
									<div class="control-label">
										<label class="col-md-5 control-label"> ITT 45 CONTAINER </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.itt45Container}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="showShipGarbageVolume">
									<div class="control-label">
										<label class="col-md-5 control-label" style="color: tomato;">
											SHIP GARBAGE VOLUME (IN METRIC CUBES) </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.shipGarbageVolume}}</div>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!showShipGarbageVolume">
									<div class="control-label">
										<label class="col-md-5 control-label"> SHIP GARBAGE VOLUME (IN METRIC CUBES) </label>
										<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.shipGarbageVolume}}</div>
									</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" >
						                      <div class="control-label" ng-if="olddepartureReport.portCode==='ESCSP' || olddepartureReport.portCode==='ESBCN' || olddepartureReport.portCode==='ESTPN' || olddepartureReport.portCode==='ESBST' || olddepartureReport.portCode==='AEJE1' || olddepartureReport.portCode==='AEJE2' || olddepartureReport.portCode==='AEJE3' || olddepartureReport.portCode==='AEJE4' || olddepartureReport.portCode==='ESAPM'">
						                     	
							                    <label class="col-md-5 control-label"> SHIFTING </label> <label
										class="col-md-7 control-label text-left">{{olddepartureReport.shifting}}</label>
						        	</div>
						      </div>
						      
						      <div class="form-group col-md-5 col-lg-4" >
						                      <div class="control-label" ng-if="olddepartureReport.portCode==='SASCT' || olddepartureReport.portCode==='SARGT'">
						                     	
							                    <label class="col-md-5 control-label"> ADDITIONAL SHIFTING </label> <label
										class="col-md-7 control-label text-left">{{olddepartureReport.additionalShifting}}</label>
						        	</div>
						      </div>
						      
						      <div class="form-group col-md-5 col-lg-4" >
						                      <div class="control-label" ng-if="olddepartureReport.portCode==='MYPKG'">
						                     	
							                    <label class="col-md-5 control-label"> ADDITIONAL TUG USED </label> <label
										class="col-md-7 control-label text-left">{{olddepartureReport.additionalTugUsed}}</label>
						        	</div>
						      </div>
						      
						      <div class="form-group col-md-5 col-lg-4" >
						                      <div class="control-label" ng-if="olddepartureReport.portCode==='PICT' || olddepartureReport.portCode==='SAPT' || olddepartureReport.portCode==='KGTL'">
						                     	
							                    <label class="col-md-5 control-label"> BERTH 1 & 2 </label> <label
										class="col-md-7 control-label text-left">{{olddepartureReport.berthOneAndTwo}}</label>
						        	</div>
						      </div>
						      
						      <div class="form-group col-md-5 col-lg-4" >
						                      <div class="control-label" ng-if="olddepartureReport.portCode==='TRKMX' || olddepartureReport.portCode==='TRDIL' || olddepartureReport.portCode==='TRALI' || olddepartureReport.portCode==='TRSOC' || olddepartureReport.portCode==='TRAMB' || olddepartureReport.portCode==='TRGEM'">
						                     	
							                    <label class="col-md-5 control-label"> DARDANELLES PASSAGE </label> <label
										class="col-md-7 control-label text-left">{{olddepartureReport.dardanellesPassage}}</label>
						        	</div>
						      </div>
						      
						      <div class="form-group col-md-5 col-lg-4" >
						                      <div class="control-label" ng-if="newdepartureReport.portCode==='ITVDL'">
						                     	
							                    <label class="col-md-5 control-label"> TUG SERVICE WITHOUT SHIP AID </label> <label
										class="col-md-7 control-label text-left">{{olddepartureReport.tugServiceWithoutShipAid}}</label>
						        	</div>
						      </div>
						      
						      <div class="form-group col-md-5 col-lg-4" >
						                      <div class="control-label" ng-if="newdepartureReport.portCode==='ITVDL'">
						                     	
							                    <label class="col-md-5 control-label"> TUG PUSHING/MANOEUVRING </label> <label
										class="col-md-7 control-label text-left">{{olddepartureReport.tugPushing}}</label>
						        	</div>
						      </div>
								
								 <div class="form-group col-md-5 col-lg-4" >
						                      <div class="control-label" ng-if="olddepartureReport.port.indexOf('EGSOK') > -1">
						                     	
							                    <label class="col-md-5 control-label"> Tug Usage Overtime </label> <label
										class="col-md-7 control-label text-left">{{olddepartureReport.tugOvertime}}</label>
						        	</div>
						      </div>
						      
						      <div class="form-group col-md-5 col-lg-4" >
						                      <div class="control-label" ng-if="olddepartureReport.port.indexOf('SOBBO') > -1">
						                     	
							                    <label class="col-md-5 control-label"> Under Deck </label> <label
										class="col-md-7 control-label text-left">{{olddepartureReport.underDeck}}</label>
						        	</div>
						      </div>
						      
						      <div class="form-group col-md-5 col-lg-4" >
						                      <div class="control-label" ng-if="olddepartureReport.port.indexOf('SOBBO') > -1">
						                     	
							                    <label class="col-md-5 control-label"> On Deck </label> <label
										class="col-md-7 control-label text-left">{{olddepartureReport.onDeck}}</label>
						        	</div>
						      </div>
								
								ADDED BY SUGAND
								<div class="form-group col-md-5 col-lg-4"
									ng-if="olddepartureReport.port.indexOf('CNTAG') > -1">
									<label class="col-md-5 control-label">Pilotage River hours
										</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.pilotageRiverHrs}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="olddepartureReport.port.indexOf('CNTAG') > -1">
									<label class="col-md-5 control-label">Pilotage Sea hours</label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.pilotageSeaHrs}}</div>
								</div>
								
								END
								
								
								<div class="form-group col-md-5 col-lg-4"
									ng-if="noOfTugsForSailing">
									<label class="col-md-5 control-label" style="color: tomato;">
										No.of Tugs </label> <label class="col-md-7 control-label text-left">{{olddepartureReport.noOfTugsForSailing}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!noOfTugsForSailing">
									<label class="col-md-5 control-label"> No.of Tugs </label> <label
										class="col-md-7 control-label text-left">{{olddepartureReport.noOfTugsForSailing}}</label>
								</div> -->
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
									<label class="col-md-5 control-label" style="color: tomato;">
										Total Tug-UnBerthing Time </label> <label
										class="col-md-7 control-label text-left">{{olddepartureReport.totalUnBerthingTime}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="!totalUnBerthingTime">
									<label class="col-md-5 control-label"> Total
										Tug-UnBerthing Time </label> <label
										class="col-md-7 control-label text-left">{{olddepartureReport.totalUnBerthingTime}}</label>
								</div>
								<!-- <div class="form-group col-md-5 col-lg-4">
									<label class="col-md-5 control-label" >
										Tug-1-hp : </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.tug1hp}}</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" >
									<label class="col-md-5 control-label" >
										Tug-2-hp  : </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.tug2hp}}</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" >
									<label class="col-md-5 control-label">
										Tug-3-hp : </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.tug3hp}}</div>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" >
									<label class="col-md-5 control-label" >
										Tug-4-hp :  </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.tug4hp}}</div>
								</div>
								
								
								<div class="form-group col-md-5 col-lg-4"
									ng-if="showLightingDues">
									<label class="col-md-5 control-label" style="color: tomato;">Light Dues(is Applicable) : </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.tuesCheck}}</div>
								</div>
								<div class="form-group col-md-5 col-lg-4"
									ng-if="!showLightingDues">
									<label class="col-md-5 control-label">Light Dues(is Applicable) : </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.tuesCheck}}</div>
								</div> -->

									<div class="form-group col-md-5 col-lg-4" 
									ng-if="newdepartureReport.port.indexOf('KRPUS') > -1  || newdepartureReport.port.indexOf('KRKAN') > -1 || newdepartureReport.port.indexOf('KRPUS') > -1  ">
									<label class="col-md-5 control-label">
										No of Tractors </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{olddepartureReport.noofTractor}}</div>
								</div>

								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="olddepartureReport.port.indexOf('KWSWK') > -1  || olddepartureReport.port.indexOf('KWKWI') > -1 || olddepartureReport.port.indexOf('KWSAA') > -1  ">
									<label class="col-md-5 control-label"> Number Of Berth
									</label> <label class="col-md-7 control-label text-left">{{olddepartureReport.numOfBerth}}</label>
								</div>
								
								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="olddepartureReport.portCode==='CNSHA' || olddepartureReport.portCode==='CNNGB' || olddepartureReport.portCode==='CNDCB'
						|| olddepartureReport.portCode==='CNTAO' || olddepartureReport.portCode==='CNXMN' || olddepartureReport.portCode==='CNTSN' || olddepartureReport.portCode==='CNHUA'
						 || olddepartureReport.portCode==='CNSHK' || olddepartureReport.portCode==='CNTAG' || olddepartureReport.portCode==='CNNSA'">
									<label class="col-md-5 control-label" >
										Tonnage Dues </label> <label
										class="col-md-7 control-label text-left">{{olddepartureReport.tonnageDues}}</label>
								</div>


								<div class="col-sm-12 control-label">Note: To Calculate
									Total Tug-UnBerthing Time, Each Tug mins is rounded-off to 15
									mins</div>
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
												<!-- 1. Bunker Supply -->
												<tr>
													<td class="text-center" style="vertical-align: middle;">Bunker
														Supply</td>
													<td class="text-center"
														ng-style="changebunkerSupplyFoQty ? {'color':'tomato'} : {}">{{olddepartureReport.bunkerSupplyFoQty}}</td>
													<td class="text-center"
														ng-style="changebunkerSupplyDate ? {'color':'tomato'} : {}">{{olddepartureReport.bunkerSupplyDate}}</td>
													<td class="text-center"
														ng-style="changebunkerSupplyDoQty ? {'color':'tomato'} : {}">{{olddepartureReport.bunkerSupplyDoQty}}</td>
												</tr>
												<!-- 2. Vessel Ready for Sailing -->
												<tr>
													<td class="text-center" style="vertical-align: middle;">Vessel
														Ready for Sailing <span style="color: red;">*</span>
													</td>
													<td class="text-center"
														ng-style="changevesselReadyForSailFoQty ? {'color':'tomato'} : {}">{{olddepartureReport.vesselReadyForSailFoQty}}</td>
													<td class="text-center"
														ng-style="showvesselReadyForSail ? {'color':'tomato'} : {}">{{olddepartureReport.vesselReadyForSail}}</td>
													<td class="text-center"
														ng-style="changevesselReadyForSailDoQty ? {'color':'tomato'} : {}">{{olddepartureReport.vesselReadyForSailDoQty}}</td>
												</tr>
												<!-- 3. Pilot on Board for Sailing -->
												<tr>
													<td class="text-center" style="vertical-align: middle;">Pilot
														on Board for Sailing <span style="color: red;">*</span>
													</td>
													<td class="text-center"
														ng-style="changepobForSailingFoQty ? {'color':'tomato'} : {}">{{olddepartureReport.pobForSailingFoQty}}</td>
													<td class="text-center"
														ng-style="changepobForSailing ? {'color':'tomato'} : {}">{{olddepartureReport.pobForSailing}}</td>
													<td class="text-center"
														ng-style="changepobForSailingDoQty ? {'color':'tomato'} : {}">{{olddepartureReport.pobForSailingDoQty}}</td>
												</tr>
												<!-- 4. Vessel unberthed -->
												<tr>
													<td class="text-center" style="vertical-align: middle;">Vessel
														unberthed <span style="color: red;">*</span>
													</td>
													<td class="text-center"
														ng-style="changevesselUnberthedFoQty ? {'color':'tomato'} : {}">{{olddepartureReport.vesselUnberthedFoQty}}</td>
													<td class="text-center"
														ng-style="changevesselUnberthed ? {'color':'tomato'} : {}">{{olddepartureReport.vesselUnberthed}}</td>
													<td class="text-center"
														ng-style="changevesselUnberthedDoQty ? {'color':'tomato'} : {}">{{olddepartureReport.vesselUnberthedDoQty}}</td>
												</tr>
												<!-- 5. BOSP -->
												<tr>
													<td class="text-center" style="vertical-align: middle;">BOSP</td>
													<td class="text-center"
														ng-style="changebospFoQty ? {'color':'tomato'} : {}">{{olddepartureReport.bospFoQty}}</td>
													<td class="text-center"
														ng-style="changebospDate ? {'color':'tomato'} : {}">{{olddepartureReport.bospDate}}</td>
													<td class="text-center"
														ng-style="changebospDoQty ? {'color':'tomato'} : {}">{{olddepartureReport.bospDoQty}}</td>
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
											ng_model="olddepartureReport.additionalTugUsed" value="YES"
											name="additionalTugUsed" disabled> <i></i> yes
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng_model="olddepartureReport.additionalTugUsed" value="NO"
											name="additionalTugUsed" disabled> <i></i> No
										</label>
									</div>
								</div>

							</div>
						</div>

						<div class="col-sm-12"
							ng-if="olddepartureReport.additionalTugUsed == 'YES'"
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
													ng-model="olddepartureReport.tugsMand.mandTugsUsed"
													value="{{olddepartureReport.tugsMand.mandTugsUsed}}" ng-disabled="true"></td>
												<td class="text-center"><label class="i-checks">
														<input type="radio" class="radiobox style-0"
														ng_model="olddepartureReport.tugsMand.isBowThrustOpr" value="Y"
														name="isBowThrustOpr" disabled> <i></i> Yes
												</label> <label class="i-checks"> <input type="radio"
														class="radiobox style-0"
														ng_model="olddepartureReport.tugsMand.isBowThrustOpr" value="N"
														name="isBowThrustOpr" disabled> <i></i> No
												</label></td>
												<td class="text-center"><input type="number" style="text-align: center;"
													class="form-control input-sm"
													ng-model="olddepartureReport.tugsMand.bowThrustUsed"
													value="{{olddepartureReport.tugsMand.bowThrustUsed}}" ng-disabled="true"></td>
												<td class="text-center">
													<!-- <input type="text" class="form-control input-sm" ng-model="tugsMand.mandRemarks" value="{{tugsMand.mandRemarks}}"> -->
													<textarea class="form-control input-sm" rows="2" cols="105" style="text-align: center;"
														ng-model="olddepartureReport.tugsMand.mandRemarks"
														value="{{olddepartureReport.tugsMand.mandRemarks}}" readonly/></textarea>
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
							<div class="panel-body ">
								<div class="widget-body no-padding ">
									<div class="table-responsive ">
										<!-- <table class="table b-t b-light dataTable no-footer">
											<thead>
												<tr>
													<th class="width_30 text-center">Bunker</th>
													<th class="text-center"
														ng-repeat="bunkerType in olddepartureReport.bunkerTypeList track by $index">{{bunkerType.bunkerDescription}}</th>
												</tr>
											</thead>
											<tbody>
											<tr
												ng-if="olddepartureReport.bunkerTypeList.length > 0 && departureReport.bunkerTypeList[0].robStatus == 'Y'" ">
												<td class="width_30 text-center">ROB Arrival</td>

												<td class="text-center"
													ng-if="showrobArrivalfuelquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[0].robArrival"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showrobArrivalfuelquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[0].robArrival" readonly></td>
												<td class="text-center"
													ng-if="showrobArrivalgasquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[1].robArrival"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showrobArrivalgasquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[1].robArrival" readonly></td>
												<td class="text-center"
													ng-if="showrobArrivalwaterquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[2].robArrival"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showrobArrivalwaterquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[2].robArrival" readonly></td>
												<td class="text-center"
													ng-if="showrobArrivalmiscellaneousquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[3].robArrival"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showrobArrivalmiscellaneousquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[3].robArrival" readonly></td>
												<td class="text-center"
													ng-if="showrobArrivalfobargingquantityrate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[4].robArrival"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showrobArrivalfobargingquantityrate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[4].robArrival" readonly></td>
												<td class="text-center"
													ng-if="showrobArrivalgobargingquantityrate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[5].robArrival"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showrobArrivalgobargingquantityrate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[5].robArrival" readonly></td>
												<td class="text-center"
													ng-if="showrobArrivalartilleryquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[6].robArrival"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showrobArrivalartilleryquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[6].robArrival" readonly></td>
												<td class="text-center"
													ng-if="showrobArrivalindustrialquantityrate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[7].robArrival"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showrobArrivalindustrialquantityrate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[7].robArrival" readonly></td>
											</tr>
											<tr>
												<td class="width_30 text-center">Received</td>
												<td class="text-center" ng-if="showreceivedfuelquantityRate">
													<input type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[0].bunkerReceived"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showreceivedfuelquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[0].bunkerReceived" readonly>
												</td>
												<td class="text-center" ng-if="showreceivedgasquantityRate">
													<input type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[1].bunkerReceived"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center" ng-if="!showreceivedgasquantityRate">
													<input type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[1].bunkerReceived" readonly>
												</td>
												<td class="text-center"
													ng-if="showreceivedwaterquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[2].bunkerReceived"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showreceivedwaterquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[2].bunkerReceived" readonly>
												</td>
												<td class="text-center"
													ng-if="showreceivedmiscellaneousquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[3].bunkerReceived"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showreceivedmiscellaneousquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[3].bunkerReceived" readonly></td>
												<td class="text-center"
													ng-if="showreceivedfobargingquantityrate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[4].bunkerReceived"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showreceivedfobargingquantityrate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[4].bunkerReceived" readonly></td>
												<td class="text-center"
													ng-if="showreceivedgobargingquantityrate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[5].bunkerReceived"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showreceivedgobargingquantityrate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[5].bunkerReceived" readonly></td>
												<td class="text-center"
													ng-if="showreceivedartilleryquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[6].bunkerReceived"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showreceivedartilleryquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[6].bunkerReceived" readonly></td>
												<td class="text-center"
													ng-if="showreceivedindustrialquantityrate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[7].bunkerReceived"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showreceivedindustrialquantityrate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[7].bunkerReceived" readonly></td>
											</tr>
											<tr>
												<td class="width_30 text-center">Departure</td>
												<td class="text-center"
													ng-if="showdeparturefuelquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[0].bunkerDeparture"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showdeparturefuelquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[0].bunkerDeparture" readonly>
												</td>
												<td class="text-center" ng-if="showdeparturegasquantityRate">
													<input type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[1].bunkerDeparture"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showdeparturegasquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[1].bunkerDeparture" readonly>
												</td>
												<td class="text-center"
													ng-if="showdeparturewaterquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[2].bunkerDeparture"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showdeparturewaterquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[2].bunkerDeparture" readonly>
												</td>
												<td class="text-center"
													ng-if="showdeparturemiscellaneousquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[3].bunkerDeparture"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showdeparturemiscellaneousquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[3].bunkerDeparture" readonly>
												</td>
												<td class="text-center"
													ng-if="showdeparturefobargingquantityrate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[4].bunkerDeparture"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showdeparturefobargingquantityrate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[4].bunkerDeparture" readonly>
												</td>
												<td class="text-center"
													ng-if="showdeparturegobargingquantityrate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[5].bunkerDeparture"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showdeparturegobargingquantityrate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[5].bunkerDeparture" readonly>
												</td>
												<td class="text-center"
													ng-if="showdepartureartilleryquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[6].bunkerDeparture"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showdepartureartilleryquantityRate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[6].bunkerDeparture" readonly>
												</td>
												<td class="text-center"
													ng-if="showdepartureindustrialquantityrate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[7].bunkerDeparture"
													style="background-color: #3CBC8D; color: tomato;" readonly>
												</td>
												<td class="text-center"
													ng-if="!showdepartureindustrialquantityrate"><input
													type="text" class="form-control input-sm"
													ng-model="olddepartureReport.bunkerTypeList[7].bunkerDeparture" readonly>
												</td>
											</tr>
											</tbody>
										</table> -->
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
							<fieldset>
								<div class="form-group col-md-5 col-lg-4">
									<label class="col-md-5 control-label">No.of Cranes Used</label>
									<div class="col-md-7 control-label" ng-if="showusedCranes">
										<input type="text" class="form-control input-sm"
											ng-model="departureReport.usedCranes" name="usedCranes"
											form-name="departureReportForm"
											value="{{departureReport.usedCranes}}"
											style="background-color: #3CBC8D; color: tomato;" readonly>
									</div>
									<div class="col-md-7 control-label" ng-if="!showusedCranes">
										<input type="text" class="form-control input-sm"
											ng-model="departureReport.usedCranes" name="usedCranes"
											form-name="departureReportForm"
											value="{{departureReport.usedCranes}}" readonly>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-8">
									<label class="col-md-2 control-label" style="width: 20%">Remarks</label>
									<div class="col-md-9 control-label"
										style="width: 76%; resize: vertical;" ng-if="showremarks">
										<textarea class="form-control input-sm" rows="2" cols="105"
											ng-model="departureReport.remarks"
											tabindex="42+(departureReport.bunkerTypeList.length*2)+2"
											value="{{departureReport.remarks}}"
											style="background-color: #3CBC8D; color: tomato;" readonly /></textarea>
									</div>
									<div class="col-md-9 control-label"
										style="width: 76%; resize: vertical;" ng-if="!showremarks">
										<textarea class="form-control input-sm" rows="2" cols="105"
											ng-model="departureReport.remarks"
											tabindex="42+(departureReport.bunkerTypeList.length*2)+2"
											value="{{departureReport.remarks}}" readonly /></textarea>
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset>
								<div class="form-group col-md-5 col-lg-4"
									ng-repeat="crane in departureReport.craneList track by $index">
									<div>
										<label class="col-md-5 control-label"> Crane -
											{{$index+1}} <span style="color: red;">*</span>
										</label>
										<div class="col-md-3"
											ng-if="departureReport.craneList[$index].statushour">
											<input type="text" class="form-control input-sm"
												ng-model="crane.craneHours" name="craneHours"
												form-name="departureReportForm"
												tabindex="42+(departureReport.bunkerTypeList.length*2)+1+$index"
												value="{{crane.craneHours}}"
												style="background-color: #3CBC8D; color: tomato;" readonly>
										</div>
										<div class="col-md-3 control-label"
											ng-if="!departureReport.craneList[$index].statushour">
											<input type="text" class="form-control input-sm"
												ng-model="crane.craneHours" name="craneHours"
												form-name="departureReportForm"
												tabindex="42+(departureReport.bunkerTypeList.length*2)+1+$index"
												value="{{crane.craneHours}}" readonly>
										</div>
										<div class="col-md-3"
											ng-if="departureReport.craneList[$index].statusmin">
											<input type="text" class="form-control input-sm"
												ng-model="crane.craneMins" name="craneMins"
												form-name="departureReportForm" value="{{crane.craneMins}}"
												tabindex="42+(departureReport.bunkerTypeList.length*2)+2+$index"
												style="background-color: #3CBC8D; color: tomato;" readonly>
										</div>
										<div class="col-md-3 control-label"
											ng-if="!departureReport.craneList[$index].statusmin">
											<input type="text" class="form-control input-sm"
												ng-model="crane.craneMins" name="craneMins"
												form-name="departureReportForm"
												tabindex="42+(departureReport.bunkerTypeList.length*2)+2+$index"
												value="{{crane.craneMins}}" readonly>
										</div>
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset>
								<div class="form-group col-md-5 col-lg-4">
									<label class="col-md-5 control-label">Total Crane
										Working Hours </label>
									<div class="col-md-7 control-label"
										ng-if="showtotalCraneWrkHrs">
										<input type="text" class="form-control input-sm"
											ng-model="departureReport.totalCraneWrkHrs"
											name="totalCraneWrkHrs" form-name="departureReportForm"
											value="{{departureReport.totalCraneWrkHrs}}"
											style="background-color: #3CBC8D; color: tomato;" readonly>
									</div>
									<div class="col-md-7 control-label"
										ng-if="!showtotalCraneWrkHrs">
										<input type="text" class="form-control input-sm"
											ng-model="departureReport.totalCraneWrkHrs"
											name="totalCraneWrkHrs" form-name="departureReportForm"
											value="{{departureReport.totalCraneWrkHrs}}" readonly>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4">
									<label class="col-md-5 control-label">Total Moves</label>
									<div class="col-md-7 control-label" ng-if="showtotalMoves">
										<input type="text" class="form-control input-sm"
											tabindex="42+(departureReport.bunkerTypeList.length*2)+1+(departureReport.craneList.length*)+1"
											ng-model="departureReport.totalMoves" validation="integer"
											name="totalMoves" value="{{departureReport.totalMoves}}"
											style="background-color: #3CBC8D; color: tomato;" readonly>
									</div>
									<div class="col-md-7 control-label" ng-if="!showtotalMoves">
										<input type="text" class="form-control input-sm"
											tabindex="42+(departureReport.bunkerTypeList.length*2)+1+(departureReport.craneList.length*)+1"
											ng-model="departureReport.totalMoves" validation="integer"
											name="totalMoves" value="{{departureReport.totalMoves}}"
											readonly>
									</div>
								</div>
								<div class="form-group col-md-5 col-lg-4">
									<label class="col-md-5 control-label">Net Productivity</label>
									<div class="col-md-7 control-label" ng-if="shownetProductvity">
										<input type="text" class="form-control input-sm"
											ng-model="departureReport.netProductvity"
											name="netProductvity" form-name="departureReportForm"
											value="{{departureReport.netProductvity}}"
											style="background-color: #3CBC8D; color: tomato;" readonly>
									</div>
									<div class="col-md-7 control-label" ng-if="!shownetProductvity">
										<input type="text" class="form-control input-sm"
											ng-model="departureReport.netProductvity"
											name="netProductvity" form-name="departureReportForm"
											value="{{departureReport.netProductvity}}" readonly>
									</div>

								</div>
							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset>
								<div class="form-group col-md-5 col-lg-4">
									<label class="col-md-5 control-label">Estimate Over
										Time </label>
									<div class="col-md-7 control-label"
										ng-if="showestimateOverTime">
										<input type="text" class="form-control input-sm"
											ng-model="olddepartureReport.estimateOverTime"
											ng-pattern-restrict="{{numExp}}" name="estimateOverTime"
											tabindex="42+(departureReport.bunkerTypeList.length*2)+1+(departureReport.craneList.length*2)+2"
											style="background-color: #3CBC8D; color: tomato;" readonly>
									</div>
									<div class="col-md-7 control-label"
										ng-if="!showestimateOverTime">
										<input type="text" class="form-control input-sm"
											ng-model="olddepartureReport.estimateOverTime"
											ng-pattern-restrict="{{numExp}}" name="estimateOverTime"
											tabindex="42+(departureReport.bunkerTypeList.length*2)+1+(departureReport.craneList.length*2)+2"
											readonly>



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
													<th colspan=1 class="width_13 text-center">Remarks</th>
													<th colspan=1 class="width_7 text-center">Uploaded Files</th>
												</tr>
											</thead>

											<tbody
												ng-repeat="(trIndex, row) in departureReport.miscelListCr">
												<tr>
												    <td></td>
													<td><label class="col-md-7 control-label text-center">{{row.description}}</label></td>
													<td><label class="col-md-7 control-label text-center">{{row.costType}}</label></td>
													<td><label class="col-md-7 control-label text-center">{{row.currency}}</label></td>
													<td><label class="col-md-7 control-label text-center">{{row.exChange}}</label></td>
													<td><label class="col-md-7 control-label text-center">{{row.cost}}</label></td>
													<td><label class="col-md-7 control-label text-center">{{row.amount}}</label></td>
													<td><label class="col-md-7 control-label text-center">{{row.remarks}}</label></td>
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
</div>
