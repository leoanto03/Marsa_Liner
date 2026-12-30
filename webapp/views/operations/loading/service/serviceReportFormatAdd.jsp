<style>
.list-unstyled {
	max-height: 15em;
	overflow-y: auto;
	overflow-x: hidden;
	background: rgb(255, 255, 255);
	border-radius: 4px;
	box-shadow: rgba(0, 0, 0, 0.15) 0px 1px 5px 1px, rgba(0, 0, 0, 0.2) 0px
		10px 16px 0px;
	position: absolute;
	white-space: nowrap;
	z-index: 1000000;
}

.important-message {
	font-weight: bold;
}

/* #test{
position: absolute;
right: 10px;
top: 5px;
} */
@keyframes blink {
  0% {
    opacity: 1;
  }
  50% {
    opacity: 0;
  }
  100% {
    opacity: 1;
  }
}

.blink {
  animation: blink 1s infinite;
}
</style>

<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%-- 		<%@include file="/views/layout/panel-header-form.jsp"%>
 --%>


		<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
		<%@ taglib prefix="security"
			uri="http://www.springframework.org/security/tags"%>

		<div class="panel-heading panel-heading-form font-bold">
				<ol class="breadcrumb padding-left-0">
					<li><a> Master </a></li>
					<li><a>General</a></li>
					<li><a>Project Declaration Add</a></li>
				</ol>
			</div>

		<div class="panel-body">
			<form class="form-horizontal" name="ServiceReportForm" novalidate>
				<!-- <div class="col-sm-12 col-md-12 col-lg-12">
						<button class="btn btn-success" type="button"
							ng-if="service.isEdit"
							ng-click="viewprojectDetails(ServiceReportForm,service)"
							style="float: right;">
							<i class="fa fa-eye"></i> VIEW REPORT
						</button>
					</div> -->
				<div class="row" ng-if="!viewHide">
					<div class="col-sm-12 col-md-12 col-lg-12" ng-if="serviceHide">

						<div class="col-sm-5 col-md-5 col-lg-5">
							<fieldset>
								<div class="form-group form-group-label-left">
									<label class="col-md-6 control-label"> PROJECT CODE </label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.serviceCode" maxlength="500"
											name="serviceCode" readonly />
									</div>
								</div>
							</fieldset>
						</div>
					</div>



					<div class="col-sm-12 col-md-12 col-lg-12">

						<div class="col-sm-5 col-md-5 col-lg-5">
							<fieldset>
							
							<div class="form-group form-group-label-left" ng-if="service.isEdit">
									<label class="col-md-6 control-label">PROJECT CODE <span
										style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.serviceCode" maxlength="500"
											name="serviceCode" readonly />
									</div>
								</div>

								<div class="form-group form-group-label-left">
									<label class="col-md-6 control-label">Service <span
										style="color: red;"></span>
									</label>
									<div class="col-md-6">

										<autocomplete ng-model="service.serviceName"
											ng-if="!serviceHide" attr-inputclass="form-control"
											name="serviceName" attr-placeholder="Service"
											click-activation="true" data="serviceList"></autocomplete>

										<selectivity list="serviceList" id="serviceId"
											ng-if="serviceHide" name="serviceName"
											property="service.serviceName" ng-model="service.serviceName"
											form-name="ServiceReportForm" disabled="true"></selectivity>

									</div>
								</div>
								<div class="form-group form-group-label-left">
									<label class="col-md-6 control-label">Vessel <span
										style="color: red;"></span>
									</label>
									<div class="col-md-6">

										<autocomplete ng-model="service.vesselId" ng-if="!vesselHide"
											attr-inputclass="form-control" name="vesselId"
											attr-placeholder="vesselId" click-activation="true"
											data="vesselList"></autocomplete>

										<selectivity list="vesselList" id="vesselId" name="vesselId"
											ng-if="vesselHide" property="service.vesselId"
											validation="required" friendly-name="Vessel"
											ng-model="service.vesselId" form-name="ServiceReportForm"
											disabled="true"></selectivity>

									</div>
								</div>

								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> Ports <span
										style="color: red;"></span>
									</label>
									<div class="col-md-5">
										<input type="text" class="form-control input-sm "
											ng-model="service.portName" maxlength="500" name=portName
											readonly />
										<div style="margin-left: 112%; margin-top: -9%;">
											<button ng-click="addPorts(service)"
												class="btn btn-sm  btn-primary" type="button"
												data-toggle="tooltip" title="Port Rotation"
												style="background-color: red;">
												<i class="fa fa-list-alt"></i>
											</button>
										</div>
									</div>
								</div>

								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> Service Speed
										<span style="color: red;"></span>
									</label>
									<div class="col-md-5">
										<input type="text" class="form-control input-sm "
											ng-model="service.speed" maxlength="500" name="speed"
											validation="required|numeric"
											ng-pattern-restrict="^[0-9\.]+$"
											ng-keyup="speedculc(service.speed,service.distanceIn)"
											readonly />

										<div style="margin-left: 112%; margin-top: -9%;">
											<button ng-click="adddetails(service)"
												class="btn btn-sm  btn-primary" type="button"
												data-toggle="tooltip" title="Proforma Details"
												style="background-color: rgb(51, 51, 51);">
												<i class="fa fa-list-alt"></i>
											</button>
										</div>
									</div>
								</div>
								<div class="form-group" ng-if="service.zerocheck">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> </label>
									<div class="col-md-5">
										<span ng-if="service.zerocheck" class="blink"
											style="color: red;">*Please note that one of the
											values displayed in the pop-up is zero,Kindly correct the
											zero values</span>
									</div>
								</div>

								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6">CHARTER HIRE /
										DAY <span style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.chireDays" maxlength="500" name="chireDays"
											ng-keyup="charterhireCalc(service.voyageDays,service.chireDays)"
											validation="required|numeric"
											ng-pattern-restrict="^[0-9\.]+$" />
									</div>
								</div>

								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> IFO
										Consumption at Port/Idle (Per day) <span style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.ifoport" maxlength="500" name="ifoport"
											ng-keyup="ProjectDccalc(service.ifosea,service.seatimeDays,service.mgosea,service.mdrateperton,
             											service.mdconsumptiontonport,service.mdtonPort,service.ifoport,service.porttimeDays,
			 											service.mgoport,service.iforateperton,service.ifoconsumptiontonSea,service.ifotonPort)"
											validation="required|numeric"
											ng-pattern-restrict="^[0-9\.]+$" />
									</div>
								</div>

								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> MGO rate per Ton <span style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.mdrateperton" maxlength="500"
											name="mdrateperton"
											ng-keyup="ProjectDccalc(service.ifosea,service.seatimeDays,service.mgosea,service.mdrateperton,
             											service.mdconsumptiontonport,service.mdtonPort,service.ifoport,service.porttimeDays,
			 											service.mgoport,service.iforateperton,service.ifoconsumptiontonSea,service.ifotonPort)"
											validation="required|numeric"
											ng-pattern-restrict="^[0-9\.]+$" />
									</div>
								</div>

								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> MGO
										Consumption at Sea <span style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.mgosea" maxlength="500" name="mgosea"
											validation="required|numeric"
											ng-pattern-restrict="^[0-9\.]+$"
											ng-keyup="ProjectDccalc(service.ifosea,service.seatimeDays,service.mgosea,service.mdrateperton,
             											service.mdconsumptiontonport,service.mdtonPort,service.ifoport,service.porttimeDays,
			 											service.mgoport,service.iforateperton,service.ifoconsumptiontonSea,service.ifotonPort)" />
									</div>
								</div>


								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> MGO
										Consumption at Port/Idle <span style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.mgoport" maxlength="500" name="mgoport"
											ng-keyup="ProjectDccalc(service.ifosea,service.seatimeDays,service.mgosea,service.mdrateperton,
             											service.mdconsumptiontonport,service.mdtonPort,service.ifoport,service.porttimeDays,
			 											service.mgoport,service.iforateperton,service.ifoconsumptiontonSea,service.ifotonPort)"
											validation="required|numeric"
											ng-pattern-restrict="^[0-9\.]+$" />
									</div>
								</div>

								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> IFO Rate Per
										Ton <span style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.iforateperton" maxlength="500"
											name="iforateperton"
											ng-keyup="ProjectDccalc(service.ifosea,service.seatimeDays,service.mgosea,service.mdrateperton,
             											service.mdconsumptiontonport,service.mdtonPort,service.ifoport,service.porttimeDays,
			 											service.mgoport,service.iforateperton,service.ifoconsumptiontonSea,service.ifotonPort)"
											validation="required|numeric"
											ng-pattern-restrict="^[0-9\.]+$" />
									</div>
								</div>

								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> </label>
									<div class="col-md-2">
										<label for="inputPassword"
											style="color: red; margin-left: 10px;">Port Cost
											System Amount Total</label>
									</div>
									<div class="col-md-2">
										<label for="inputPassword"
											style="color: red; margin-left: 15px;">Port Cost
											Manual Amount Total</label>
									</div>

									<div class="form-group">
										<label for="inputPassword"
											class="control-label col-md-6 col-lg-6">TTL PORT COST
											<span style="color: red;"></span>
										</label>
										<div class="col-md-2">
											<input type="text" class="form-control input-sm "
												ng-model="service.ttlportCost" maxlength="500"
												name="ttlportCost" readonly />
										</div>
										<div class="col-md-2">
											<input type="text" class="form-control input-sm "
												ng-model="service.ttlportCostmanual" maxlength="500"
												name="ttlportCostmanual" readonly />
											<div style="margin-left: 120%; margin-top: -24%;" ng-if="service.ttlportCostmanual > 0"> <!-- ng-if="service.ttlportCost > 0" -->
												<button ng-click="chargesInfo(service.ttlportCost)"
													class="btn btn-sm  btn-primary" type="button"
													data-toggle="tooltip" title="Port Cost Detail"
													style="background-color: #0f766e; cursor: pointer;">
													<i class="fa fa-list-alt"></i>
												</button>
											</div>
										</div>
									</div>

									<div class="form-group">
										<label for="inputPassword"
											class="control-label col-md-6 col-lg-6">ARMED GUARD COST<span style="color: red;"></span>
										</label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm "
												ng-model="service.guardCode" maxlength="500"
												name="guardCode" validation="required|numeric"
												ng-pattern-restrict="^[0-9\.]+$" />
										</div>
									</div>
									
									<div class="form-group">
										<label for="inputPassword"
											class="control-label col-md-6 col-lg-6">CREW BONUS<span
											style="color: red;"></span>
										</label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm "
												ng-model="service.crewbonus" maxlength="500"
												name="agencyFee" validation="required|numeric"
												ng-pattern-restrict="^[0-9\.]+$" />
										</div>
									</div>
									
									<div class="form-group">
										<label for="inputPassword"
											class="control-label col-md-6 col-lg-6">CL COVER<span
											style="color: red;"></span>
										</label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm "
												ng-model="service.clcover" maxlength="500"
												name="agencyFee" validation="required|numeric"
												ng-pattern-restrict="^[0-9\.]+$" />
										</div>
									</div>

									<div class="form-group">
										<label for="inputPassword"
											class="control-label col-md-6 col-lg-6">AGENCY FEES<span
											style="color: red;"></span>
										</label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm "
												ng-model="service.agencyFee" maxlength="500"
												name="agencyFee" validation="required|numeric"
												ng-pattern-restrict="^[0-9\.]+$" />
										</div>
									</div>
									
									<div class="form-group">
										<label for="inputPassword"
											class="control-label col-md-6 col-lg-6">SUEZ CANAL TOLL<span
											style="color: red;"></span>
										</label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm "
												ng-model="service.suezcanaltool" maxlength="500"
												name="agencyFee" validation="required|numeric"
												ng-pattern-restrict="^[0-9\.]+$" />
										</div>
									</div>
									
									<div class="form-group">
										<label for="inputPassword"
											class="control-label col-md-6 col-lg-6">DARDANELLES STRAIT (N/B + S/B)<span
											style="color: red;"></span>
										</label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm "
												ng-model="service.daradanellesnbsb" maxlength="500"
												name="agencyFee" validation="required|numeric"
												ng-pattern-restrict="^[0-9\.]+$" />
										</div>
									</div>
									
									

									<div class="form-group">
										<label for="inputPassword"
											class="control-label col-md-6 col-lg-6">EWRI & other
											premiums <span style="color: red;"></span>
										</label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm "
												ng-model="service.ewriCost" maxlength="500" name="ewriCost"
												validation="required|numeric"
												ng-pattern-restrict="^[0-9\.]+$" />
										</div>
									</div>
									<div class="form-group">
										<label for="inputPassword"
											class="control-label col-md-6 col-lg-6">MISC &
											VARIABLES- SDR <span style="color: red;"></span>
										</label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm "
												ng-model="service.miscCost" maxlength="500" name="miscCost"
												validation="required|numeric"
												ng-pattern-restrict="^[0-9\.]+$" />
										</div>
									</div>
									<div class="form-group">
										<label for="inputPassword"
											class="control-label col-md-6 col-lg-6">TOTAL COST<span
											style="color: red;"></span>
										</label>
										<div class="col-md-3">
											<input type="text" class="form-control input-sm "
												ng-model="service.totalCost" maxlength="500"
												name="totalCost"
												title="FUEL COST + R/V CHARTER HIRE + R/V BUNKER COST + TTL PORT COST +  ARMED GUARD COST + CREW BONUS + CL COVER +  AGENCY FEES + SUEZ CANAL TOLL + DARDANELLES STRAIT (N/B + S/B) + EWRI & other premiums + MISC & VARIABLES- SDR" />
										</div>
										<div class="col-md-3">
											<span style="color: red;">R/V CHARTER HIRE + R/V
												BUNKER COST + TTL PORT COST + ARMED GUARD COST + CREW BONUS + CL COVER + AGENCY FEES + SUEZ CANAL TOLL + DARDANELLES STRAIT (N/B + S/B)
												+ EWRI & other premiums + MISC & VARIABLES- SDR</span>
										</div>
									</div>

									<div class="form-group">
										<label for="inputPassword"
											class="control-label col-md-6 col-lg-6">Expected
											Teus(utilization)<span style="color: red;"></span>
										</label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm "
												ng-model="service.teusUtilization" maxlength="500"
												name="teusUtilization" validation="required|numeric"
												ng-pattern-restrict="^[0-9\.]+$" />
										</div>
									</div>

									<div class="form-group">
										<label for="inputPassword"
											class="control-label col-md-6 col-lg-6">SLOT COST PER
											TEU<span style="color: red;"></span>
										</label>
										<div class="col-md-3">
											<input type="text" class="form-control input-sm "
												ng-model="service.slotperTeus" maxlength="500"
												name="slotperTeus"
												title="TOTAL COST % Expected Teus(utilization)" readonly />
										</div>
										<div class="col-md-3">
											<span style="color: red;">TOTAL COST % Expected
												Teus(utilization)</span>
										</div>
									</div>
									
									<div class="form-group" ng-if="service.isEdit">
										<label for="inputPassword"
											class="control-label col-md-6 col-lg-6" style="color: red;">Created By</span>
										</label>
										<div class="col-md-3">
											<input type="text" class="form-control input-sm "
												ng-model="service.created_by" name="created_by" readonly />
										</div>
									</div>
									
									<div class="form-group" ng-if="service.isEdit">
										<label for="inputPassword"
											class="control-label col-md-6 col-lg-6" style="color: red;">Created Date</span>
										</label>
										<div class="col-md-3">
											<b>{{service.created_dt}}</b>
										</div>
									</div>


									<!-- <div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6">CHARTER HIRE<span
										style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.charterhireCost" maxlength="500"
											name="charterhireCost"/>
									</div>
								</div> -->

									<!-- <div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6">PORT COST<span
										style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.postCost" maxlength="500" name="postCost" />
									</div>
								</div> -->

									<!-- <div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6">FUEL COST <span
										style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.fuelCost" maxlength="500" name="fuelCost" validation="required|numeric" ng-pattern-restrict="^[0-9\.]+$"  />
									</div>
								</div> -->
							</fieldset>
						</div>

						<div class="col-sm-5 col-md-5 col-lg-5">
							<fieldset>
								<!-- <div class="form-group form-group-label-left">
									<label class="col-md-6 control-label">Port Type <span
										style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<selectivity list="portList" id="portId" name="portName"
											property="service.portName" ng-model="service.portName"
											form-name="ServiceReportForm"></selectivity>

									</div>
								</div> -->



								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> NRT<span
										style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.nrt" maxlength="500" name=nrt
											validation="required|numeric"
											ng-pattern-restrict="^[0-9\.]+$" />
									</div>
								</div>

								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> Reefer Points
										<span style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.reefer" maxlength="500" name="reefer"
											validation="required|numeric"
											ng-pattern-restrict="^[0-9\.]+$" />
									</div>
								</div>


								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> DRAFT <span
										style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.draft" maxlength="500" name="draft"
											validation="required|numeric"
											ng-pattern-restrict="^[0-9\.]+$" />
									</div>
								</div>


								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> BEAM <span
										style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.beam" maxlength="500" name="beam"
											validation="required|numeric"
											ng-pattern-restrict="^[0-9\.]+$" />
									</div>
								</div>


								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6">Nominal
										Capacity (in teus) <span style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.nominalcapacity" maxlength="500"
											name="nominalcapacity" validation="required|numeric"
											ng-pattern-restrict="^[0-9\.]+$" />
									</div>
								</div>

								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> GRT <span
										style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.grt" maxlength="500" name="grt"
											validation="required|numeric"
											ng-pattern-restrict="^[0-9\.]+$" />
									</div>
								</div>
								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> DWT <span
										style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.dwt" maxlength="500" name="dwt"
											validation="required|numeric"
											ng-pattern-restrict="^[0-9\.]+$" />
									</div>
								</div>


								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> LOA <span
										style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.loa" maxlength="500" name="loa"
											validation="required|numeric"
											ng-pattern-restrict="^[0-9\.]+$" />
									</div>
								</div>

								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6">Effective
										Capacity (@ 14.0 MT) <span style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.effectivecapacity" maxlength="500"
											name="effectivecapacity" validation="required|numeric"
											ng-pattern-restrict="^[0-9\.]+$" />
									</div>
								</div>

								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> Round Voyage
										Days </label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.voyageDays" maxlength="500"
											name="voyageDays"
											ng-keyup="charterhireCalc(service.voyageDays,service.chireDays)"
											validation="required|numeric"
											ng-pattern-restrict="^[0-9\.]+$" readonly />
									</div>
								</div>

								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> Distance in
										NM <span style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.distanceIn" maxlength="500"
											name="distanceIn" validation="required|numeric"
											ng-pattern-restrict="^[0-9\.]+$"
											ng-keyup="speedculc(service.speed,service.distanceIn)"
											readonly />
									</div>
								</div>

								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> IFO
										Consumption at Sea (Per day)<span
										ng-if="service.vesselconEntry === 'M'">(M)</span> <span
										ng-if="service.vesselconEntry === 'A'">(A)</span> <span
										style="color: red;"></span>
									</label>
									<!-- <label for="inputPassword" 
										class="control-label col-md-6 col-lg-6"> IFO Consumption at Sea (Per day)(A) <span style="color: red;"></span>
									</label> -->
									<div class="col-md-4">
										<input type="text" class="form-control input-sm "
											ng-model="service.ifosea" maxlength="500" name="ifosea"
											ng-keyup="ProjectDccalc(service.ifosea,service.seatimeDays,service.mgosea,service.mdrateperton,
             											service.mdconsumptiontonport,service.mdtonPort,service.ifoport,service.porttimeDays,
			 											service.mgoport,service.iforateperton,service.ifoconsumptiontonSea,service.ifotonPort)"
											validation="required|numeric"
											ng-pattern-restrict="^[0-9\.]+$"/> 
											<!-- ng-readonly="!service.vesselconcheck"  -->
									</div>
									<div class="col-md-2">
									<button class="btn btn-info"
										class="btn btn-success" style="cursor:pointer;" ng-click="refershCon(service.vesselId)" >
										<i class="fa fa-refresh" data-toggle="tooltip" data-original-title="Refersh Con." tooltip></i>
									</button>
									
									<!-- <i class="fa fa-info-circle text-primary" ></i> -->
									</div>
								</div>
								<!-- <div class="form-group" ng-if="service.manul">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> </label>
									<div class="col-md-5">
										<span class="blink" style="color: red;">IFO Consumption at Sea (Per day) Manually</span>
									</div>
								</div> -->
								<div class="form-group" ng-if="service.vesselconcheckalert">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> </label>
									<div class="col-md-5">
										<span class="blink" style="color: red;">The consumption
											for this vessel is not provided.!,Hence Add</span>
									</div>
								</div>

								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> Sea Time in
										Days <span style="color: red;"></span>
									</label>
									<div class="col-md-3">
										<input type="text" class="form-control input-sm "
											ng-model="service.seatimeDays" maxlength="500"
											name="seatimeDays"
											ng-keyup="ProjectDccalc(service.ifosea,service.seatimeDays,service.mgosea,service.mdrateperton,
             											service.mdconsumptiontonport,service.mdtonPort,service.ifoport,service.porttimeDays,
			 											service.mgoport,service.iforateperton,service.ifoconsumptiontonSea,service.ifotonPort)"
											validation="required|numeric"
											ng-pattern-restrict="^[0-9\.]+$" readonly />
									</div>
									<div class="col-md-3">
										<span style="color: red;">(Service Speed / Distance in
											NM)/24</span>
									</div>
								</div>

								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> Streaming Consumption </label>
									<div class="col-md-3">
										<input type="text" class="form-control input-sm "
											ng-model="service.seaCons" name="seaCons" readonly />
									</div>
									<div class="col-md-3">
										<span style="color: red;">Sea Time in Days * IFO
											Consumption at Sea</span>
									</div>
								</div>

								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> Port Time in
										Days <span style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.porttimeDays" maxlength="500"
											name="porttimeDays"
											ng-keyup="ProjectDccalc(service.ifosea,service.seatimeDays,service.mgosea,service.mdrateperton,
             											service.mdconsumptiontonport,service.mdtonPort,service.ifoport,service.porttimeDays,
			 											service.mgoport,service.iforateperton,service.ifoconsumptiontonSea,service.ifotonPort)"
											validation="required|numeric"
											ng-pattern-restrict="^[0-9\.]+$" / readonly>
									</div>
								</div>

								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> Port
										Consumption </label>
									<div class="col-md-3">
										<input type="text" class="form-control input-sm "
											ng-model="service.portCons" name="portCons" readonly />
									</div>
									<div class="col-md-3">
										<span style="color: red;">Port Time in Days * IFO
											Consumption at Port/Idle</span>
									</div>
								</div>

								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6">R/V CHARTER
										HIRE<span style="color: red;"></span>
									</label>
									<div class="col-md-3">
										<input type="text" class="form-control input-sm "
											ng-model="service.rvcharterHire" maxlength="500"
											name="rvcharterHire" readonly
											title="Round Voyage Days * CHARTER HIRE / DAY "
											validation="required|numeric"
											ng-pattern-restrict="^[0-9\.]+$" />
									</div>
									<div class="col-md-3">
										<span style="color: red;">Round Voyage Days * CHARTER
											HIRE / DAY</span>
									</div>
								</div>

								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6">R/V BUNKER
										COST<span style="color: red;"></span>
									</label>
									<div class="col-md-3">
										<input type="text" class="form-control input-sm "
											ng-model="service.bunkerCost" maxlength="500"
											name="bunkerCost" readonly />
									</div>
									<div class="col-md-3">
										<span style="color: red;">IFO consumption $
											{{service.iforateperton}} /ton at Sea + IFO consumption $
											{{service.iforateperton}} /ton at Port/Idle + MGO consumption
											$ {{service.mdrateperton}} ton at Sea + MGO consumption $
											{{service.mdrateperton}} ton at Port/Idle</span>
									</div>
								</div>

								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6">MGO consumption $ {{service.mdrateperton}} ton at Sea </label>
									<div class="col-md-3">
										<input type="text" class="form-control input-sm "
											ng-model="service.mdconsumptiontonport" maxlength="500"
											name="mdconsumptiontonport"
											title="MGO Consumption at Sea * Sea Time in Days * MGO rate per Ton"
											ng-keyup="ProjectDccalc(service.ifosea,service.seatimeDays,service.mgosea,service.mdrateperton,
             											service.mdconsumptiontonport,service.mdtonPort,service.ifoport,service.porttimeDays,
			 											service.mgoport,service.iforateperton,service.ifoconsumptiontonSea,service.ifotonPort)"
											ng-disabled="true" />
									</div>
									<div class="col-md-3">
										<span style="color: red;">Sea Time in Days * MGO
											Consumption at Sea * MGO rate per Ton</span>
									</div>
								</div>

								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6">MGO consumption $ {{service.mdrateperton}} ton at Port/Idle<span
										style="color: red;"></span>
									</label>
									<div class="col-md-3">
										<input type="text" class="form-control input-sm "
											ng-model="service.mdtonPort" maxlength="500" name="mdtonPort"
											title="Port Time in Days * MGO Consumption at Port/Idle * MGO rate per Ton "
											ng-keyup="ProjectDccalc(service.ifosea,service.seatimeDays,service.mgosea,service.mdrateperton,
             											service.mdconsumptiontonport,service.mdtonPort,service.ifoport,service.porttimeDays,
			 											service.mgoport,service.iforateperton,service.ifoconsumptiontonSea,service.ifotonPort)"
											ng-disabled="true" />
									</div>
									<div class="col-md-3">
										<span style="color: red;">Port Time in Days * MGO
											Consumption at Port/Idle * MGO rate per Ton</span>
									</div>
								</div>

								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6">IFO
										consumption $ {{service.iforateperton}} /ton at Sea<span
										style="color: red;"></span>
									</label>
									<div class="col-md-3">
										<input type="text" class="form-control input-sm "
											ng-pattern-restrict="^[0-9.]*$"
											ng-model="service.ifoconsumptiontonSea" maxlength="500"
											name="ifoconsumptiontonSea" ng-disabled="true"
											ng-keyup="ProjectDccalc(service.ifosea,service.seatimeDays,service.mgosea,service.mdrateperton,
             											service.mdconsumptiontonport,service.mdtonPort,service.ifoport,service.porttimeDays,
			 											service.mgoport,service.iforateperton,service.ifoconsumptiontonSea,service.ifotonPort)" />
									</div>
									<div class="col-md-3">
										<span style="color: red;">Sea Time in Days * IFO
											Consumption at Sea (Per day) * IFO Rate Per Ton</span>
									</div>
								</div>

								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6">IFO
										consumption $ {{service.iforateperton}} /ton at Port/Idle<span
										style="color: red;"></span>
									</label>
									<div class="col-md-3">
										<input type="text" class="form-control input-sm "
											ng-model="service.ifotonPort" maxlength="500"
											name="ifotonPort"
											title="Port Time in Days * IFO Consumption at Port/Idle * IFO Rate Per Ton "
											ng-disabled="true"
											ng-keyup="ProjectDccalc(service.ifosea,service.seatimeDays,service.mgosea,service.mdrateperton,
             											service.mdconsumptiontonport,service.mdtonPort,service.ifoport,service.porttimeDays,
			 											service.mgoport,service.iforateperton,service.ifoconsumptiontonSea,service.ifotonPort)" />
									</div>
									<div class="col-md-3">
										<span style="color: red;">Port Time in Days * IFO
											Consumption at Port/Idle (Per day) * IFO Rate Per Ton</span>
									</div>
								</div>
								<div class="form-group">
								</div>
								
								<div class="form-group" ng-if="service.isEdit">
										<label for="inputPassword"
											class="control-label col-md-6 col-lg-6" style="color: red;">Modified By</span>
										</label>
										<div class="col-md-3">
											<input type="text" class="form-control input-sm "
												ng-model="service.modified_by" name="created_by" readonly />
										</div>
									</div>
									
									<div class="form-group" ng-if="service.isEdit">
										<label for="inputPassword"
											class="control-label col-md-6 col-lg-6" style="color: red;"> Modified Date</span>
										</label>
										<div class="col-md-3">
											<b>{{service.modified_dt}}</b>
										</div>
									</div>
							</fieldset>
						</div>
					</div>

				</div>
				<table border="1" ng-if="viewHide" style="margin-left: 21.5%;">
					<th>SERVICE : {{surestest[0].serviceName}}</th>
					<th ng-repeat="row in surestest"
						style="width: 15%; text-align: center;">{{row.vesselId}}</th>
					<tr>
						<th>PORTS</th>
						<td ng-repeat="row in surestest"
							style="width: 15%; text-align: center;">{{row.portName}}</td>
					</tr>
					<tr>
						<th>NRT</th>
						<td ng-repeat="row in surestest"
							style="width: 15%; text-align: center;">{{row.nrt}}</td>
					</tr>
					<tr>
						<th>GRT</th>
						<td ng-repeat="row in surestest"
							style="width: 15%; text-align: center;">{{row.grt}}</td>
					</tr>
					<tr>
						<th>DWT</th>
						<td ng-repeat="row in surestest"
							style="width: 15%; text-align: center;">{{row.dwt}}</td>
					</tr>
					<tr>
						<th>REEFER POINTS</th>
						<td ng-repeat="row in surestest"
							style="width: 15%; text-align: center;">{{row.reefer}}</td>
					</tr>
					<tr>
						<th>LOA</th>
						<td ng-repeat="row in surestest"
							style="width: 15%; text-align: center;">{{row.loa}}</td>
					</tr>
					<tr>
						<th>DRAFT</th>
						<td ng-repeat="row in surestest"
							style="width: 15%; text-align: center;">{{row.draft}}</td>
					</tr>
					<tr>
						<th>SERVICE SPEED</th>
						<td ng-repeat="row in surestest"
							style="width: 15%; text-align: center;">{{row.speed}}</td>
					</tr>
					<tr>
						<th>BEAM</th>
						<td ng-repeat="row in surestest"
							style="width: 15%; text-align: center;">{{row.beam}}</td>
					</tr>
					<tr>
						<th>EFFECTIVE CAPACITY (@ 14.0 MT)</th>
						<td ng-repeat="row in surestest"
							style="width: 15%; text-align: center;">{{row.effectivecapacity}}</td>
					</tr>
					<tr>
						<th>NOMINAL CAPACITY (IN TEUS)</th>
						<td ng-repeat="row in surestest"
							style="width: 15%; text-align: center;">{{row.nominalcapacity}}</td>
					</tr>
					<tr>
						<th>DISTANCE IN NM</th>
						<td ng-repeat="row in surestest"
							style="width: 15%; text-align: center;">{{row.distanceIn}}</td>
					</tr>
					<tr>
						<th></th>
						<td ng-repeat="row in surestest"
							style="width: 15%; text-align: center;">{{row.ifosea}}</td>
					</tr>
					<tr>
						<th>PORT TIME IN DAYS</th>
						<td ng-repeat="row in surestest"
							style="width: 15%; text-align: center;">{{row.porttimeDays}}</td>
					</tr>
					<tr>
						<th>MGO CONSUMPTION AT SEA</th>
						<td ng-repeat="row in surestest"
							style="width: 15%; text-align: center;">{{row.mgosea}}</td>
					</tr>
					<tr>
						<th>IFO CONSUMPTION AT PORT/IDLE</th>
						<td ng-repeat="row in surestest"
							style="width: 15%; text-align: center;">{{row.ifoport}}</td>
					</tr>
					<tr>
						<th>SEA TIME IN DAYS</th>
						<td ng-repeat="row in surestest"
							style="width: 15%; text-align: center;">{{row.seatimeDays}}</td>
					</tr>
					<tr>
						<th>PORT CONSUMPTION</th>
						<td ng-repeat="row in surestest"
							style="width: 15%; text-align: center;">{{row.portCons}}</td>
					</tr>
					<tr>
						<th>SEA CONSUMPTION</th>
						<td ng-repeat="row in surestest"
							style="width: 15%; text-align: center;">{{row.seaCons}}</td>
					</tr>
					<tr>
						<th>MD rate per Ton</th>
						<td ng-repeat="row in surestest"
							style="width: 15%; text-align: center;">{{row.mdrateperton}}</td>
					</tr>
					<tr>
						<th>IFO Rate Per Ton</th>
						<td ng-repeat="row in surestest"
							style="width: 15%; text-align: center;">{{row.iforateperton}}</td>
					</tr>
					<tr>
						<th>IFO CONSUMPTION $ {{service.iforateperton}}/TON AT
							PORT/IDLE</th>
						<td ng-repeat="row in surestest"
							style="width: 15%; text-align: center;">{{row.ifotonPort}}</td>
						<!-- <td style="border: none;"><span style="color: red;">&nbsp;&nbsp;&nbsp;Port Time in Days * IFO Consumption at Port/Idle * IFO Rate Per Ton</span></td> -->
					</tr>
					<tr>
						<th>MD CONSUMPTION $ {{service.mdrateperton}} TON AT
							PORT/IDLE</th>
						<td ng-repeat="row in surestest"
							style="width: 15%; text-align: center;">{{row.mdconsumptiontonport}}</td>
						<!-- <td style="border: none;"><span style="color: red;">&nbsp;&nbsp;&nbsp;MGO Consumption at Sea * Sea Time in Days * MD rate per Ton</span></td> -->
					</tr>
					<tr>
						<th>MGO CONSUMPTION AT PORT/IDLE</th>
						<td ng-repeat="row in surestest"
							style="width: 15%; text-align: center;">{{row.mgoport}}</td>
					</tr>
					<tr>
						<th>ROUND VOYAGE DAYS</th>
						<td ng-repeat="row in surestest"
							style="width: 15%; text-align: center;">{{row.voyageDays}}</td>
					</tr>
					<tr>
						<th>MD CONSUMPTION $ {{service.mdrateperton}}/TON AT
							PORT/IDLE</th>
						<td ng-repeat="row in surestest"
							style="width: 15%; text-align: center;">{{row.mdtonPort}}</td>
						<!-- <td style="border: none;"><span style="color: red;">&nbsp;&nbsp;&nbsp;Port Time in Days * MGO Consumption at Port/Idle * MD rate per Ton</span></td> -->
					</tr>
					<tr>
						<th>CHARTER HIRE / DAY</th>
						<td ng-repeat="row in surestest"
							style="width: 15%; text-align: center;">{{row.chireDays}}</td>
					</tr>
					<tr>
						<th>IFO CONSUMPTION $ {{service.iforateperton}}/TON AT SEA</th>
						<td ng-repeat="row in surestest"
							style="width: 15%; text-align: center;">{{row.ifoconsumptiontonSea}}</td>
					</tr>
					<tr>
						<th>R/V CHARTER HIRE</th>
						<td ng-repeat="row in surestest"
							style="width: 15%; text-align: center;">{{row.rvcharterHire}}</td>
						<!-- <td style="border: none;"><span style="color: red;">&nbsp;&nbsp;&nbsp;Round Voyage Days * CHARTER HIRE / DAY</span></td> -->
					</tr>
					<tr>
						<th>R/V BUNKER COST</th>
						<td ng-repeat="row in surestest"
							style="width: 15%; text-align: center;">{{row.bunkerCost}}</td>
						<!-- <td style="border: none;"><span style="color: red;">&nbsp;&nbsp;&nbsp;IFO consumption $446/ton at Port/Idle + MD consumption $710ton at Port/Idle</span></td> -->
					</tr>
					<tr>
						<th>ARMED GUARD COST</th>
						<td ng-repeat="row in surestest"
							style="width: 15%; text-align: center;">{{row.guardCode}}</td>
					</tr>
					<tr>
						<th>TTL PORT COST</th>
						<td ng-repeat="row in surestest"
							style="width: 15%; text-align: center;">{{row.ttlportCost}}</td>
					</tr>
					<tr>
						<th>FUEL COST</th>
						<td ng-repeat="row in surestest"
							style="width: 15%; text-align: center;">{{row.fuelCost}}</td>
					</tr>
					<tr>
						<th>EWRI & OTHER PREMIUMS</th>
						<td ng-repeat="row in surestest"
							style="width: 15%; text-align: center;">{{row.ewriCost}}</td>
					</tr>
					<tr>
						<th>AGENCY FEES</th>
						<td ng-repeat="row in surestest"
							style="width: 15%; text-align: center;">{{row.agencyFee}}</td>
					</tr>
					<tr>
						<th>MISC & VARIABLES- SDR</th>
						<td ng-repeat="row in surestest"
							style="width: 15%; text-align: center;">{{row.miscCost}}</td>
					</tr>
					<tr>
						<th>EXPECTED TEUS(UTILIZATION)</th>
						<td ng-repeat="row in surestest"
							style="width: 15%; text-align: center;">{{row.teusUtilization}}</td>
					</tr>
					<tr>
						<th>TOTAL COST</th>
						<td ng-repeat="row in surestest"
							style="width: 15%; text-align: center;"><span
							class="important-message">{{row.totalCost}}</span></td>
						<!-- <td style="border: none;"><span style="color: red;">&nbsp;&nbsp;&nbsp;FUEL COST + R/V CHARTER HIRE + R/V BUNKER COST + TTL PORT COST +  ARMED GUARD COST +  AGENCY FEES +  EWRI & other premiums + MISC & VARIABLES- SDR</span></td> -->
					</tr>
					<tr>
						<th>SLOT COST PER TEU</th>
						<td ng-repeat="row in surestest"
							style="width: 15%; text-align: center;"><span
							class="important-message">{{row.slotperTeus}}</span></td>
						<!-- <td style="border: none;"><span style="color: red;">&nbsp;&nbsp;&nbsp;TOTAL COST % Expected Teus(utilization)</span></td>	 -->
					</tr>
				</table>




				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button ng-model="add" class="btn btn-success"
								ng-if="!service.isEdit" type="button" class="btn btn-success"
								ng-click="save(ServiceReportForm,service)">
								<i class="fa fa-save"></i> Save
							</button>

							<button ng-model="add" class="btn btn-success"
								ng-if="service.isEdit && !viewHide && hide" type="button"
								class="btn btn-success"
								ng-click="update(ServiceReportForm,service)">
								<i class="fa fa-save"></i> Update
							</button> 
							
							 <button ng-model="add"
								ng-if="service.isEdit && !viewHide && !hide" type="button"
								class="btn btn-danger"
								ng-click="Saveascopy(ServiceReportForm,service)">
								<i class="fa fa-save"></i> Save as copy
							</button> 

							<!-- <button class="btn btn-info" type="button" ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button> -->

							<button ng-model="add" class="btn btn-success"
								ng-if="service.isEdit" type="button" class="btn btn-success"
								ng-click="exportExcel(ServiceReportForm,service)">
								<i class="fa fa-download"></i> Export Excel
							</button>
							<a id="projectDeclarationDetail" href="" download=""></a>
							<button class="btn btn-danger" type="reset"
								class="btn btn-success" ng-click="cancel()">
								<i class="fa fa-close"></i> Cancel
							</button>


						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
<script type="text/ng-template" id="port_addition">  
 
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" name="DgMloForm" role="form">
				<div class="row">
						<fieldset>
								<table class="table table-striped b-t b-light">
									<thead>
										<tr>
                                            <th colspan=1 class="width_1"></th>
											<th colspan=1 class="width_1">port Sequence</th>
											<th colspan=1 class="width_5 text-center">Port Code<span
												style="color: red;">*</span></th>
											<th colspan=1 class="width_1">Next Voyage(Flag)</th>
										</tr>
									</thead>
									<tbody ng-repeat="(trIndex, row) in service.portCodes">
										<tr>
                                            <td><label class="i-checks m-b-none"> <input
													type="checkbox" ng-model="row.select"><i></i></label></td>
											<td><input type="text" class="form-control input-sm "
											ng-model="row.sequence" name="sequence" readonly/></td>
                                            
                                            <td><selectivity list="portList" property="row.port"
													id="port{{trIndex}}" ng-model="row.port"
													name="port{{trIndex}}"
													friendly-name="{{ 'Row' + $index + '(Port)'}}"></selectivity></td>
											<td style="padding-left: 65px;"><input type="checkbox" name="nextVoyage" ng-model="row.nextvoyage"></td>
										</tr>
									</tbody>
								</table>
								<div class="padding-right-5">
									<div class="col-md-4">
										<button ng-click="addRow(service.portCodes)"
											class="btn btn-sm btn-info" tooltip="Add Row" type="button">
											<i class="fa fa-plus"></i>
										</button>
										<button ng-click="removeRow(service.portCodes)"
											class="btn btn-sm btn-danger" type="button" tooltip="Delete">
											<i class="fa  fa-trash-o"></i>
										</button>
									</div>
								</div>
						</fieldset>
				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" ng-click="saveportcost(service)" type="button">
								<i class="fa fa-save"></i> Save <i class="fa fa-plus"></i>
							</button>
							<button class="btn btn-danger" ng-click="closeDialog()" type="button">
								Cancel
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
  </script>

<script type="text/ng-template" id="chargesInfo">  
 
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" name="DgMloFormNew" role="form">
				<div class="row">
				<fieldset>
							<table class="table table-striped b-t b-light">
									<thead>
										<tr>
											<th colspan=1 class="width_3">Port</th>
											<th colspan=1 class="width_5 text-center">Port Cost System Amount<span
												style="color: red;">*</span></th>
											<th colspan=1 class="width_5 text-center">Port Cost Manual Amount<span
												style="color: red;">*</span></th>
										</tr>
									</thead>
									<tbody ng-repeat="(Index, row) in service.portcostlist">
										<tr>
										<td><input type="text" class="form-control input-sm "
											ng-model="row.portName" name="portName" readonly/></td>
										<td><input type="text" class="form-control input-sm "
											ng-model="row.portCost" name="portCost" readonly/></td>
										<td><input type="text" class="form-control input-sm "
											ng-model="row.portCostmanual" name="portCostmanual" ng-change="portCostmulChanged(Index)"/></td>
										</tr>
									</tbody>
								</table>
					</fieldset>
				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-16">
						<!--<button class="btn btn-success"  ng-click="saveportcostdetail(service)"  type="button">
								<i class="fa fa-save"></i> Save <i class="fa fa-plus"></i>
							</button> -->  
							<button class="btn btn-danger" ng-click="closeDialog()" type="button">
								Cancel
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
  </script>

<script type="text/ng-template" id="Proforma_details"> 
 
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" name="DgMloForm" role="form">
				<div class="row">
						<fieldset>
								<table class="table table-striped b-t b-light">
									<thead>
										<tr>
											<th colspan=1 class="width_1">From_Port</th>
											<th colspan=1 class="width_1">To_Port</th>
											<th colspan=1 class="width_1">Distance</th>
											<th colspan=1 class="width_1">Speed</th>
											<th colspan=1 class="width_1">Port Stay</th>
											<th colspan=1 class="width_1">Streaming Hours</th>
										</tr>
									</thead>
									<tbody ng-repeat="(index, row) in service.proformadetails">
										<tr>
											<td><input type="text" class="form-control input-sm "
											ng-model="row.fromport" name="fromport" readonly/></td>
                                            
                                            <td><input type="text" class="form-control input-sm "
											ng-model="row.toport" name="toport" readonly/></td>

 											<td><input type="text" class="form-control input-sm "
											ng-model="row.distance" name="distance" ng-change="distanceChanged(index)"/></td>

											 <td><input type="text" class="form-control input-sm "
											ng-model="row.speed" name="speed" ng-change="speedChanged(index)"/></td>

											<td><input type="text" class="form-control input-sm "
											ng-model="row.portstay" name="portstay" ng-change="portstayChanged(index)"/></td>

 											<td><input type="text" class="form-control input-sm "
											ng-model="row.steaming_hour" name="steaming" ng-change="steaminghanged(index)" readonly/></td>

										</tr>
									</tbody>
									<tbody>
										<tr>
											<td></td>

 											<td style="text-align: center; color: red;">Total</td>

											 <td><input type="text" class="form-control input-sm "
											ng-model="service.distanceIn" name="distanceIn" readonly/></td>

											<td><input type="text" class="form-control input-sm "
											ng-model="service.speed" name="speed" readonly/></td>

 											<td><input type="text" class="form-control input-sm "
											ng-model="service.portstay" name="portstay" readonly/></td>

											<td><input type="text" class="form-control input-sm "
											ng-model="service.steaminghr" name="steaminghr" readonly/></td>
										</tr>
									</tbody>
								</table>
						</fieldset>
				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-16">
							<button class="btn btn-success" ng-click="saveprofo(service)" type="button">
								<i class="fa fa-save"></i> Save <i class="fa fa-plus"></i>
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
  </script>