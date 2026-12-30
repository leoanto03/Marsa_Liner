<style>
.important-message {
	font-weight: bold;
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
					<li><a>Project Declaration VIEW</a></li>
				</ol>
			</div>

		<div class="panel-body">
			<form class="form-horizontal" name="ServiceReportForm" novalidate>
				<!-- <div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-5 col-md-5 col-lg-5">
							<fieldset>

								<div class="form-group form-group-label-left">
									<label class="col-md-6 control-label">Service <span
										style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<selectivity list="serviceList" id="serviceId"
											name="serviceName" property="service.serviceName"
											ng-model="service.serviceName" form-name="ServiceReportForm" disabled="true"></selectivity>

									</div>
								</div>
								<div class="form-group form-group-label-left">
									<label class="col-md-6 control-label">Vessel <span
										style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<selectivity list="vesselList" id="vesselId" name="vesselId"
											property="service.vesselId" validation="required"
											friendly-name="Vessel" ng-model="service.vesselId"
											form-name="ServiceReportForm" disabled="true"></selectivity>

									</div>
								</div>
								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> NRT<span
										style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.nrt" maxlength="500" name=nrt readonly/>
									</div>
								</div>

								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> Reefer Points
										<span style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.reefer" maxlength="500" name="reefer" readonly/>
									</div>
								</div>


								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> DRAFT <span
										style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.draft" maxlength="500" name="draft" readonly/>
									</div>
								</div>


								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> BEAM <span
										style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.beam" maxlength="500" name="beam" readonly/>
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
											name="nominalcapacity" readonly/>
									</div>
								</div>

								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> IFO
										Consumption at Sea <span style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.ifosea" maxlength="500" name="ifosea" readonly/>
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
											ng-keyup="mdconsumptiontonportPlus(service.seatimeDays,service.mgosea)" readonly/>
									</div>
								</div>
								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> Sea Time in
										Days <span style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.seatimeDays" maxlength="500"
											name="seatimeDays"
											ng-keyup="mdconsumptiontonportPlus(service.seatimeDays,service.mgosea)" readonly/>
									</div>
								</div>
								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6">MD consumption
										$710ton at Port/Idle<span style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.mdconsumptiontonport" maxlength="500"
											name="mdconsumptiontonport" readonly />
									</div>
								</div>																
								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> Round Voyage
										Days<span style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.voyageDays" maxlength="500"
											name="voyageDays"
											ng-keyup="charterhireCalc(service.voyageDays,service.charterhireCost)" readonly/>
									</div>
								</div>
								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6">CHARTER HIRE /
										DAY <span style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.chireDays" maxlength="500" name="chireDays" ng-keyup="charterhireCalc(service.voyageDays,service.chireDays)" readonly/>
									</div>
								</div>								
								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6">R/V CHARTER
										HIRE<span style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.rvcharterHire" maxlength="500"
											name="rvcharterHire" readonly />
									</div>
								</div>
								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6">CHARTER HIRE<span
										style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.charterhireCost" maxlength="500"
											name="charterhireCost"/>
									</div>
								</div>
								
								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6">PORT COST<span
										style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.postCost" maxlength="500" name="postCost" />
									</div>
								</div>
								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6">ARMED GUARD
										COST<span style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.guardCode" maxlength="500" name="guardCode" readonly/>
									</div>
								</div>
								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6">FUEL COST <span
										style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.fuelCost" maxlength="500" name="fuelCost" readonly/>
									</div>
								</div>
								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6">AGENCY FEES<span
										style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.agencyFee" maxlength="500" name="agencyFee" readonly/>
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
											name="teusUtilization"
											ng-keyup="slotperTeusAdd(service.totalCost,service.teusUtilization)" readonly/>
									</div>
								</div>




							</fieldset>
						</div>
						<div class="col-sm-5 col-md-5 col-lg-5">
							<fieldset>
								<div class="form-group form-group-label-left">
									<label class="col-md-6 control-label">Port Type <span
										style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<selectivity list="portList" id="portId" name="portName"
											property="service.portName" ng-model="service.portName"
											form-name="ServiceReportForm"></selectivity>

									</div>
								</div>
								
								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> Ports <span
										style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.portName" maxlength="500" name=portName readonly/>
									</div>
								</div>

								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> GRT <span
										style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.grt" maxlength="500" name="grt" readonly/>
									</div>
								</div>
								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> DWT <span
										style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.dwt" maxlength="500" name="dwt" readonly/>
									</div>
								</div>


								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> LOA <span
										style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.loa" maxlength="500" name="loa" readonly/>
									</div>
								</div>
								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> Service Speed
										<span style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.speed" maxlength="500" name="speed" readonly/>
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
											name="effectivecapacity" readonly/>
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
											name="distanceIn" readonly/>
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
											ng-keyup="ifotonportCalc(service.porttimeDays,service.ifoport,service.mgoport)" readonly/>
									</div>
								</div>			

								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> IFO
										Consumption at Port/Idle <span style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.ifoport" maxlength="500" name="ifoport"
											ng-keyup="ifotonportCalc(service.porttimeDays,service.ifoport,service.mgoport)" readonly/>
									</div>
								</div>
								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6">IFO
										consumption $446/ton at Port/Idle<span style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.ifotonPort" maxlength="500"
											name="ifotonPort" readonly />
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
											ng-keyup="ifotonportCalc(service.porttimeDays,service.ifoport,service.mgoport)" readonly/>
									</div>
								</div>
								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6">MD consumption
										$710/ton at Port/Idle<span style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.mdtonPort" maxlength="500" name="mdtonPort"
											readonly />
									</div>
								</div>
								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6">IFO
										consumption $446/ton at Sea<span style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-pattern-restrict="^[0-9.]*$"
											ng-model="service.ifoconsumptiontonSea" maxlength="500"
											ng-keyup="bunkerCostPlus(service.ifoconsumptiontonSea,service.mdtonPort)"
											name="ifoconsumptiontonSea" readonly/>
									</div>
								</div>
								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6">R/V BUNKER
										COST<span style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.bunkerCost" maxlength="500"
											name="bunkerCost" readonly />
									</div>
								</div>
								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6">TTL PORT COST
										<span style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.ttlportCost" maxlength="500"
											name="ttlportCost" readonly/>
									</div>
								</div>
								
								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6">EWRI & other
										premiums <span style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.ewriCost" maxlength="500" name="ewriCost" readonly/>
									</div>
								</div>
								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6">MISC &
										VARIABLES- SDR <span style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.miscCost" maxlength="500" name="miscCost" readonly/>
									</div>
								</div>
								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6">TOTAL COST<span
										style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.totalCost" maxlength="500" name="totalCost"
											ng-keyup="slotperTeusAdd(service.totalCost,service.ifoport)" readonly/>
									</div>
								</div>
								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6">SLOT COST PER
										TEU<span style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="service.slotperTeus" maxlength="500"
											name="slotperTeus" readonly/>
									</div>
								</div>
							</fieldset>
						</div>
					</div>

				</div> -->

				<table border="1" style="margin-left: 40%;">
					<th bgcolor="#42a5f5">SERVICE : {{service.serviceName}}</th>
					<th style="width: 40%; text-align: center;" bgcolor="#42a5f5">{{service.vesselId}}</th>
					<tr>
						<th>PORTS</th>
						<td style="width: 40%; text-align: center;">{{service.portName}}</td>
					</tr>
					<tr>
						<th>ROUND VOYAGE DAYS</th>
						<td style="width: 40%; text-align: center;">{{service.voyageDays}}</td>
					</tr>
					<tr>
						<th>NOMINAL CAPACITY (IN TEUS)</th>
						<td style="width: 40%; text-align: center;">{{service.nominalcapacity}}</td>
					</tr>
					<tr>
						<th>EFFECTIVE CAPACITY (@ 14.0 MT)</th>
						<td style="width: 40%; text-align: center;">{{service.effectivecapacity}}</td>
					</tr>
					<tr>
						<th>SERVICE SPEED</th>
						<td style="width: 40%; text-align: center;">{{service.speed}}</td>
					</tr>
					<tr>
						<th>IFO CONSUMPTION AT SEA</th>
						<td style="width: 40%; text-align: center;">{{service.ifosea}}</td>
					</tr>
					<tr>
						<th>IFO CONSUMPTION AT PORT/IDLE</th>
						<td style="width: 40%; text-align: center;">{{service.ifoport}}</td>
					</tr>
					<tr>
						<th>MGO CONSUMPTION AT SEA</th>
						<td style="width: 40%; text-align: center;">{{service.mgosea}}</td>
					</tr>
						<tr>
						<th>MGO CONSUMPTION AT PORT/IDLE</th>
						<td style="width: 40%; text-align: center;">{{service.mgoport}}</td>
					</tr>
					
					<tr>
						<th>DISTANCE IN NM</th>
						<td style="width: 40%; text-align: center;">{{service.distanceIn}}</td>
					</tr>
					
					<tr>
						<th>SEA TIME IN DAYS</th>
						<td style="width: 40%; text-align: center;">{{service.seatimeDays}}</td>
					</tr>
					
						<tr>
						<th>PORT TIME IN DAYS</th>
						<td style="width: 40%; text-align: center;">{{service.porttimeDays}}</td>
					</tr>
				
					<tr>
						<th>GRT</th>
						<td style="width: 40%; text-align: center;">{{service.grt}}</td>
					</tr>
					
					<tr>
						<th>NRT</th>
						<td style="width: 40%; text-align: center;">{{service.nrt}}</td>
					</tr>
					
					<tr>
						<th>REEFER POINTS</th>
						<td style="width: 40%; text-align: center;">{{service.reefer}}</td>
					</tr>
					
					<tr>
						<th>DWT</th>
						<td style="width: 40%; text-align: center;">{{service.dwt}}</td>
					</tr>
					<tr>
						<th>DRAFT</th>
						<td style="width: 40%; text-align: center;">{{service.draft}}</td>
					</tr>
					
					<tr>
						<th>LOA</th>
						<td style="width: 40%; text-align: center;">{{service.loa}}</td>
					</tr>
					
					<tr>
						<th>BEAM</th>
						<td style="width: 40%; text-align: center;">{{service.beam}}</td>
					</tr>
					
					<tr>
						<th>CHARTER HIRE / DAY</th>
						<td style="width: 40%; text-align: center;">{{service.chireDays}}</td>
					</tr>
					
					<tr>
						<th>R/V CHARTER HIRE</th>
						<td style="width: 40%; text-align: center;">{{service.rvcharterHire}}</td>
					</tr>
					
					<tr>
						<th>IFO Rate Per Ton</th>
						<td style="width: 40%; text-align: center;">{{service.iforateperton}}</td>
					</tr>
					
					
					<tr>
						<th>IFO consumption $ {{service.iforateperton}} /ton at Sea</th>
						<td style="width: 40%; text-align: center;">{{service.ifoconsumptiontonSea}}</td>
					</tr>
					
					<tr>
						<th>IFO CONSUMPTION $ {{service.iforateperton}}/TON AT PORT/IDLE</th>
						<td style="width: 40%; text-align: center;">{{service.ifotonPort}}</td>
					</tr>
					
					<tr>
						<th>MGO rate per Ton</th>
						<td style="width: 40%; text-align: center;">{{service.mdrateperton}}</td>
					</tr>
					
					
					<tr>
						<th>MGO consumption $ {{service.mdrateperton}} ton at Sea</th>
						<td style="width: 40%; text-align: center;">{{service.mdconsumptiontonport}}</td>
					</tr>
				
					
					<tr>
						<th>MGO consumption $ {{service.mdrateperton}} ton at Port/Idle</th>
						<td style="width: 40%; text-align: center;">{{service.mdtonPort}}</td>
					</tr>
					<tr>
						<th>R/V BUNKER COST</th>
						<td style="width: 40%; text-align: center;">{{service.bunkerCost}}</td>
					</tr>
					
					<tr>
						<th>TTL PORT COST</th>
						<td style="width: 40%; text-align: center;">{{service.ttlportCostmanual}}</td>
					</tr>
					
					<tr>
						<th>CHARTER HIRE</th>
						<td style="width: 40%; text-align: center;">{{service.rvcharterHire}}</td>
					</tr>
					
					<tr>
						<th>FUEL COST</th>
						<td style="width: 40%; text-align: center;">{{service.bunkerCost}}</td>
					</tr>
					
					<tr>
						<th>ARMED GUARD COST</th>
						<td style="width: 40%; text-align: center;">{{service.guardCode}}</td>
					</tr>
					
					<tr>
						<th>CREW BONUS</th>
						<td style="width: 40%; text-align: center;">{{service.crewbonus}}</td>
					</tr>
					
					<tr>
						<th>CL COVER</th>
						<td style="width: 40%; text-align: center;">{{service.clcover}}</td>
					</tr>
					
					<tr>
						<th>AGENCY FEES</th>
						<td style="width: 40%; text-align: center;">{{service.agencyFee}}</td>
					</tr>
					
					<tr>
						<th>SUEZ CANAL TOLL</th>
						<td style="width: 40%; text-align: center;">{{service.suezcanaltool}}</td>
					</tr>
					
					<tr>
						<th>DARDANELLES STRAIT (N/B + S/B)</th>
						<td style="width: 40%; text-align: center;">{{service.daradanellesnbsb}}</td>
					</tr>
					
					<tr>
						<th>EWRI & OTHER PREMIUMS</th>
						<td style="width: 40%; text-align: center;">{{service.ewriCost}}</td>
					</tr>
					
					<tr>
						<th>MISC & VARIABLES- SDR</th>
						<td style="width: 40%; text-align: center;">{{service.miscCost}}</td>
					</tr>
					<tr>
						<th>EXPECTED TEUS(UTILIZATION)</th>
						<td style="width: 40%; text-align: center;">{{service.teusUtilization}}</td>
					</tr>
					<tr>
						<th>TOTAL COST</th>
						<td style="width: 40%; text-align: center;"><span
							class="important-message">{{service.totalCost}}</span></td>
					</tr>
					<tr>
						<th>SLOT COST PER TEU</th>
						<td style="width: 40%; text-align: center;"><span
							class="important-message">{{service.slotperTeus}}</span></td>
					</tr>
				</table>


				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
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