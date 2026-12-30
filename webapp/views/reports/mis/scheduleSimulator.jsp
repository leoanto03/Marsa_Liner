<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<meta name="viewport" content="width=device-width, initial-scale=1">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.7.0/css/font-awesome.min.css">
<style>
.table {
	/*  width: 150%;
    max-width: 200%;  */
	border: 1px;
	font-size: 12px;
}

.table td, .table th {
	padding: 4px;
	margin: 0;
	width: 5%;
	/* white-space: nowrap;
    overflow: hidden; */
	/* text-overflow: ellipsis; */
}

.table-responsive {
	max-height: 500px;
	overflow-y: auto;
}

table {
	width: 100%;
	border-collapse: collapse;
}

th, td {
	border: 1px solid #ddd;
	padding: 8px;
	text-align: left;
}

th {
	background-color: #f2f2f2;
	position: sticky;
	top: 0;
	z-index: 1;
}

.table-striped>thead>tr>th {
	border-left: 2px solid rgb(250, 250, 250) !important;
}

.input-group {
	position: relative;
	z-index: 0 !important;
	display: table;
	border-collapse: separate;
}

td.highlighted {
	font-weight: bold;
	background-color: yellow;
	/* Change the color to your desired highlight color */
}

.fa-info-circle:before {
	color: gold;
	content: "\f05a";
	float: left;
	padding-left: 5px
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a> Operations </a></li>
				<li><a>Reports</a></li>
				<li><a>Schedule Simulator</a></li>

			</ol>
		</div>
		<div class="panel panel-default panel-default-list"
			st-table="displayedCollection1" st-safe-src="rowCollection">

			<%-- <%@include file="/views/layout/panel-header-form.jsp"%> --%>
			<div class="wrapper-md">
				<div class="panel panel-default panel-default-form">
					<div class="panel-body">
						<form class="form-horizontal" name="ScheduleSimulatorForm"
							novalidate method="POST">
							<div class="row">
								<div class="col-xs-4 col-md-4">
									<fieldset>
										<div class="form-group" ng-if="!isEdit">
											<label class="col-md-4 control-label"> Service </label>
											<div class="col-md-7">
												<select id="txtGroupCode" multiple="multiple"
													name="multiselect[]" ng-model="vesselPerf.objSectorCodes"
													ng-options="option.text for option in serviceList"
													data-dropdownmultiselect>
													<option data-ng-repeat="option in companyList"
														value="{{getOptionId(option)}}"
														ng-selected="isOptionSelected(option)"
														data-ng-bind-template="{{option.text}}"></option>
												</select>
											</div>
										</div>
									</fieldset>
								</div>

								<!-- <div class="form-group">
										<label class="col-md-5 control-label"> Voyage </label>
										<div class="col-md-6">
											<selectivity list="voyageList"
												property="vesselPerf.voyageCode" id="voyageCode"
												name="voyageCode" ng-model="vesselPerf.voyageCode"
												friendly-name="voyagecode" form-name="ScheduleSimulatorForm"></selectivity>
										</div>
									</div>  -->

								<div class="col-xs-4 col-md-4">
									<fieldset>
										<div class="form-group" ng-if="!isEdit">
											<label class="col-md-4 control-label"> Vessel </label>
											<div class="col-md-7">
												<selectivity list="vesselList"
													property="vesselPerf.vesselCode" id="vesselCode"
													name="vesselCode" ng-model="vesselPerf.vesselCode"
													friendly-name="Vessel" form-name="ScheduleSimulatorForm"></selectivity>
											</div>
										</div>
									</fieldset>
								</div>


								<div class="col-xs-4 col-md-4">
									<fieldset>
										<div class="form-group">
											<label class="col-md-4 control-label">Vessels minimum
												speed</label>
											<div class="col-md-7">
												<label class="control-label">{{vesselPerf.vesselsminsp}}<!-- <input type="text"
							class="text-right form-control input-sm" 
							ng-model="vesselPerf.vesselsminsp"
							name="vesselsminsp"> -->
												</label>
											</div>
										</div>
									</fieldset>
								</div>

							</div>

							<div class="row">

								<div class="col-xs-4 col-md-4">
									<fieldset>
										<div class="form-group">
											<label class="col-md-4 control-label"> Proforma
												Version </label>
											<div class="col-md-7">
												<input type="text" class="form-control input-sm"
													id="proformaName" name="proformaName"
													ng-model="vesselPerf.proformaName"
													style="text-transform: uppercase"
													friendly-name="proformaName"
													form-name="ScheduleSimulatorForm" />
											</div>
										</div>
									</fieldset>
								</div>

								<div class="col-xs-4 col-md-4">
									<fieldset>


										<div class="form-group">
											<label class="col-md-4 control-label">Fuel Price</label>
											<div class="col-md-7">

												<input type="text" class="form-control input-sm"
													id="fuelPrice" name="fuelPrice"
													ng-model="vesselPerf.fuelPrice" friendly-name="fuelPrice"
													form-name="ScheduleSimulatorForm" />
											</div>
										</div>
									</fieldset>
								</div>

								<div class="col-xs-4 col-md-4">
									<fieldset>

										<div class="form-group">
											<label class="col-md-4 control-label">Vessels maximum
												speed</label>
											<div class="col-md-7">
												<label class="control-label">{{vesselPerf.vesselsmaxsp}}
												</label>
											</div>
										</div>
									</fieldset>
								</div>

							</div>

							<div class="row">
								<!-- <div class="col-xs-4 col-md-4">
									<fieldset>
										<div class="form-group">
										</div>
										</fieldset>
										</div> -->
								<div class="col-xs-4 col-md-4">
									<fieldset>
										<div class="form-group">
											<label class="col-md-4 control-label">Comments &
												Remarks<span style="color: red;">*</span>
											</label>
											<div class="col-md-7">
												<textarea data-ng-model="vesselPerf.remarks" id="remarks"
													name="Remarks"
													class="form-control custom-scroll width_100 textareath"
													rows="3" maxlength="200" friendly-name="Remarks"
													validation="required"> <!-- style="width: 1010px;" -->
			            						</textarea>
											</div>
										</div>

									</fieldset>
								</div>

								<div class="col-xs-4 col-md-4">
									<fieldset>
										<div class="form-group">
											<label class="col-md-4 control-label">Voyage Seq.</label>
											<div class="col-md-7">
												<selectivity list="voyagerseqlist"
													property="vesselPerf.voyagerseq"
													ng-model="vesselPerf.voyagerseq" id="voyagerseq"></selectivity>
											</div>
										</div>
									</fieldset>
								</div>

								<!-- <div class="col-xs-4 col-md-4">
									<fieldset>
										<div class="form-group">
											<label class="col-md-4 control-label">Bunker Rate</label>
											<div class="col-md-7">
												<label class="control-label">{{vesselPerf.bunkerrate}}
												</label>
											</div>
										</div>
									</fieldset>
								</div> -->
							</div>

							<br>
							<div class="form-actions">
								<div class="row">


									<div class="col-md-12">
										<div class="btn btn-success" ng-if="!isEdit"
											data-ng-click="search(ScheduleSimulatorForm)">
											<i class="fa fa-search"></i> Search
										</div>
										<div class="btn btn-primary" id="exportXl"
											ng-click="exportExcel()">
											<i class="fa fa-search"></i>Export Excel
										</div>
										<a id="excelForRef" stype="display:none"
											href="filePath/PortProdWithCalls.xls"
											download="PortProdWithCalls.xls"></a>
										<!-- <div class="btn btn-primary" ng-click="exportExcelForRef()">
									<i class="fa fa-search"></i>Export Excel With Calls
								</div> -->
										<div class="btn btn-success" data-ng-click="reset()"
											type="button">
											<i class="fa fa-refresh"></i> Refresh
										</div>
										<button class="btn btn-success" type="button"
											tooltip="Send Mail JAL Loadings"
											ng-click="SendtoMail(ScheduleSimulatorForm)">
											<i class="icon-envelope green "></i> Send e-mail
										</button>
										<span>
											<button ng-click="chargesOprInfo(ScheduleSimulatorForm)"
												class="btn btn-sm  btn-primary" type="button"
												data-toggle="tooltip" title="Vessel Consumtion Tabel"
												ng-if="showtable" style="background-color: red;">
												<i class="fa fa-list-alt"></i>
											</button>
										</span> <span>
											<button ng-click="Timezone1(ScheduleSimulatorForm)"
												class="btn btn-sm  btn-primary" type="button"
												data-toggle="tooltip" title="Time Zone Table"
												ng-if="showtable" style="background-color: #333;">
												<i class="fa fa-list-alt"></i>
											</button>
										</span>
									</div>



								</div>
							</div>
							<button id="toggleTable1" class="btn btn-primary">Previous(Last)
								Voyage</button>
							<span> <label class="control-label ng-binding"
								style="margin-left: 77px; background: #42f59a;"
								ng-if="showtable">Voyage Number -
									{{vesselPerf.voyageCode}}</label>
							</span>
							<div class="panel panel-default panel-default-list"
								st-table="displayedCollection" st-safe-src="searchList">
								<div class="table-responsive ">
									<table id="table1"
										class="table table-striped table-hover dataTable no-footer">
										<thead class="dataTables-Main-Head">
										<thead>
											<tr>

												<!-- <th>Voyage Number</th> -->
												<!-- <th>Port</th> -->
												<th>Terminal</th>
												<th>Idle time<i class="fa fa-info-circle"
													title="idle time = IF(((distance to next port / vesselminspeed)<((next port eta - ETD)*24)),(next port eta - ( ETD + (distance to next port/vesselminspeed)/24))*24,0)"></i></th>
												<th class="sticky-header">ETA</th>
												<th class="sticky-header">Pilot time</th>
												<th class="sticky-header">ETB</th>
												<th>Del. vs pro. ETB<i class="fa fa-info-circle"
													title="Delay vs proforma ETB = PILOT IN (Hrs) (Actual) - PILOT IN (Hrs) (Proforma)"></i></th>
												<th class="sticky-header">ETD</th>
												<th>Del. vs pro. ETD<i class="fa fa-info-circle"
													title="Delay vs proforma ETD = PILOT OUT (Hrs) (Actual) - PILOT OUT (Hrs) (Proforma)"></i></th>
												<th class="sticky-header">Pilot time out (BOSP)</th>
												<th>Port stay<i class="fa fa-info-circle"
													title="Port stay = (Pilot time out - ETA)*24"></i></th>
												<th>Moves</th>
												<th title="Berth Productivity">BMPH<i
													class="fa fa-info-circle"
													title="BMPH = Moves / (ETB - ETD)*24"></i></th>

												<th>Buffer time<i class="fa fa-info-circle"
													title="Buffer time = ((distance / min vessel speed) - (ditance / max vessel speed))"></i></th>
												<th>Distance to next port</th>

												<th title="Proforma speed to next port">Pro. speed next
													port</th>
												<th title="Planned speed next port">Plan. speed next
													port<i class="fa fa-info-circle"
													title="Plan speed next port = (distance / (NEXT Port ETA - Pilot time out)*24)"></i>
												</th>
												<!-- <th >Vessels minimum speed</th>
									<th>Vessels maximum speed</th> -->
												<th title="Proforma fuel consumption MT">Pro. Fuel Con.</th>
												<th title="Planned fuel consumption MT">Plan. Fuel Con.</th>
												<th title="Estimated additional fuel consumption MT">EC<i
													class="fa fa-info-circle"
													title="EC = Plan Fuel Con.- Pro Fuel Con."></i></th>
												<th title="Estimated fuel cost difference USD">EFCD USD<i
													class="fa fa-info-circle"
													title="EFCD USD = EC * Fuel Price"></i></th>

											</tr>

										</thead>


										<tbody class="dataTables-Main-Body"
											ng-repeat="objact in displayedCollection"
											ng-controller="scheduleSimulatorDetailCtrl">
											<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
												style="border-bottom: 3px solid #dfdfdf;">


												<!-- <td ng-if="objact.simulatorPreVoy == 'prevoy'"
											style="color: #FF0000;">{{objact.voyageCode}}</td> -->


												<!-- <td ng-if="objact.simulatorPreVoy == 'prevoy'"
											style="color: #FF0000;">{{objact.port}}</td> -->


												<td ng-if="objact.simulatorPreVoy == 'prevoy'"
													style="color: #FF0000; text-align: center; padding-top: 10px;">{{objact.terminal}}</td>

												<td ng-if="objact.simulatorPreVoy == 'prevoy'"
													style="color: #FF0000; text-align: center; padding-top: 10px;">{{objact.idletime}}</td>


												<td ng-if="objact.simulatorPreVoy == 'prevoy'"
													style="color: #FF0000;" class="date-column"><ng-bs3-datepicker
														date-format="DD/MM/YYYY HH:mm" style="width: 108px;"
														ng-model="objact.eta" ng-change="dateChanged(index)"
														property="objact.eta" name="eta{{index}}"
														id="eta{{index}}"
														friendly-name="{{ 'Row' + ($index+1) + '(ETA)'}}"
														ng-disabled="true" /></td>

												<td ng-if="objact.simulatorPreVoy == 'prevoy'"
													"style="color: #FF0000;" class="date-column"><ng-bs3-datepicker
														date-format="DD/MM/YYYY HH:mm" style="width: 108px;"
														ng-model="objact.pilottime" property="objact.pilottime"
														id="pilottime{{$index}}" ng-disabled="true" /></td>



												<td ng-if="objact.simulatorPreVoy == 'prevoy'"
													"style="color: #FF0000;" class="date-column"><ng-bs3-datepicker
														date-format="DD/MM/YYYY HH:mm" style="width: 108px;"
														ng-model="objact.etb" ng-change="dateChanged1(index)"
														property="objact.etb" name="etb{{index}}"
														id="etb{{index}}"
														friendly-name="{{ 'Row' + ($index+1) + '(ETB)'}}"
														ng-disabled="true" /></td>


												<td ng-if="objact.simulatorPreVoy == 'prevoy'"
													style="color: #FF0000; text-align: center; padding-top: 10px;">{{objact.delayvsproformaETB}}</td>


												<td ng-if="objact.simulatorPreVoy == 'prevoy'"
													style="color: #FF0000;" class="date-column"><ng-bs3-datepicker
														date-format="DD/MM/YYYY HH:mm" style="width: 108px;"
														ng-model="objact.etd" property="objact.etd"
														id="etd{{$index}}" ng-disabled="true" /></td>


												<td ng-if="objact.simulatorPreVoy == 'prevoy'"
													style="color: #FF0000; text-align: center; padding-top: 10px;">{{objact.delayvsproformaETD}}</td>

												<td ng-if="objact.simulatorPreVoy == 'prevoy'"
													style="color: #FF0000;" class="date-column"><ng-bs3-datepicker
														date-format="DD/MM/YYYY HH:mm" style="width: 108px;"
														ng-model="objact.pilottimeout"
														property="objact.pilottimeout" id="pilottimeout{{$index}}"
														ng-disabled="true" /></td>


												<td ng-if="objact.simulatorPreVoy == 'prevoy'"
													style="color: #FF0000; text-align: center; padding-top: 10px;">{{objact.portstay}}</td>

												<td ng-if="objact.simulatorPreVoy == 'prevoy'"
													style="color: #FF0000; text-align: center;"
													class="padding-both-side-2"><input type="text"
													class="text-right form-control input-sm" placeholder="0.00"
													ng-model="objact.moves" name="moves" friendly-name="moves"
													validation="required|numeric" ng-disabled="true"></td>


												<td ng-if="objact.simulatorPreVoy == 'prevoy'"
													style="color: #FF0000; text-align: center; padding-top: 10px;">{{objact.berthProductivity}}</td>

												<td ng-if="objact.simulatorPreVoy == 'prevoy'"
													style="color: #FF0000; text-align: center; padding-top: 10px;">{{objact.buffertime}}</td>


												<td ng-if="objact.simulatorPreVoy == 'prevoy'"
													style="color: #FF0000; text-align: center; padding-top: 10px;">{{objact.distancetonextport}}</td>


												<td ng-if="objact.simulatorPreVoy == 'prevoy'"
													style="color: #FF0000; text-align: center; padding-top: 10px;">{{objact.proformaport}}</td>


												<td ng-if="objact.simulatorPreVoy == 'prevoy'"
													style="color: #FF0000; text-align: center; padding-top: 10px;">{{objact.plannedport}}</td>


												<td ng-if="objact.simulatorPreVoy == 'prevoy'"
													style="color: #FF0000; text-align: center; padding-top: 10px;">{{objact.proformafuel}}</td>


												<td ng-if="objact.simulatorPreVoy == 'prevoy'"
													style="color: #FF0000; text-align: center; padding-top: 10px;">{{objact.plannedfuel}}</td>


												<td ng-if="objact.simulatorPreVoy == 'prevoy'"
													style="color: #FF0000; text-align: center; padding-top: 10px;">{{objact.estimatedadditional}}</td>


												<td ng-if="objact.simulatorPreVoy == 'prevoy'"
													style="color: #FF0000; text-align: center; padding-top: 10px;"><label
													class="form-label-control"
													ng-bind="objact.estimatedfuelcost"></label></td>

											</tr>
										</tbody>
										<tr ng-if="showtable">
											<!-- <td> </td> -->
											<td class="highlighted">Totals
											<td class="highlighted"><label
												class="form-label-control"
												ng-bind="vesselPerf.totalideltime"></label></td>
											<td></td>
											<!-- <td></td> -->

											<td></td>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
											<td class="highlighted"><label
												class="form-label-control"
												ng-bind="vesselPerf.totalPortStay"></label></td>
											<td class="highlighted"><label
												class="form-label-control" ng-bind="vesselPerf.totalmoves"
												style="margin-left: 35%;"></label></td>
											<td class="highlighted"><label
												class="form-label-control" ng-bind="vesselPerf.totalberth"></label></td>
											<td class="highlighted"><label
												class="form-label-control"
												ng-bind="vesselPerf.totalbuffertime"></label></td>
											<td class="highlighted"><label
												class="form-label-control"
												ng-bind="vesselPerf.totaldistance"></label></td>
											<td class="highlighted"><label
												class="form-label-control"
												ng-bind="vesselPerf.totalProformaport"></label></td>
											<td class="highlighted"><label
												class="form-label-control"
												ng-bind="vesselPerf.totalPlannedport"></label></td>
											<td class="highlighted"><label
												class="form-label-control"
												ng-bind="vesselPerf.totalProformafuel"></label></td>
											<td class="highlighted"><label
												class="form-label-control"
												ng-bind="vesselPerf.totalPlannedfuel"></label></td>
											<td class="highlighted"><label
												class="form-label-control"
												ng-bind="vesselPerf.totalEstimatedadditional"></label></td>
											<td class="highlighted"><label
												class="form-label-control"
												ng-bind="vesselPerf.totalestimatedfuelcost"></label></td>

										</tr>
									</table>
								</div>
							</div>
							<br>

							<button id="toggleTable2" class="btn btn-primary">Simulated
								Current Voyage Seq. - 1</button>
							<span> <label class="control-label ng-binding"
								style="margin-left: 54px; background: #42f59a;"
								ng-if="showtable">Voyage Number -
									{{vesselPerf.voyageCodepp}}</label>

								<button id="toggleTable4" class="btn"
									ng-class="{ 'btn-success': showTable4, 'btn-danger': !showTable4 }"
									ng-if="showtable" ng-click="toggleTable4()"
									style="margin-left: 54px;">Report Header</button> <span
								id="table4" ng-if="showTable4"> <label
									style="margin-left: 54px;"> <input type="checkbox"
										ng-model="vesselPerf.showPilotIn"> Show PILOT IN (Hrs)
										{{showPilotIn}}
								</label> <label style="margin-left: 54px;"> <input
										type="checkbox" ng-model="vesselPerf.showWindow"> Show
										Window (Hrs) {{showWindow}}
								</label> <label style="margin-left: 54px;"> <input
										type="checkbox" ng-model="vesselPerf.showPilotOut">
										Show PILOT OUT (Hrs) {{showPilotOut}}
								</label>
							</span>
							</span>
							<div class="panel panel-default panel-default-list"
								st-table="displayedCollection1">
								<div class="table-responsive ">
									<table id="table2"
										class="table table-striped table-hover dataTable no-footer">
										<thead class="dataTables-Main-Head">
										<thead>
											<tr>
												<th>Terminal</th>
												<th>Idle time<i class="fa fa-info-circle"
													title="idle time = IF(((distance to next port / vesselminspeed)<((next port eta - ETD)*24)),(next port eta - ( ETD + (distance to next port/vesselminspeed)/24))*24,0)"></i></th>
												<th class="sticky-header">ETA<i
													class="fa fa-info-circle"
													title="ETA = BOSP + (Distance to next port / Speed)"></i></th>
												<th class="sticky-header" ng-if="vesselPerf.showPilotIn">PILOT IN Hrs (Pro.)<i class="fa fa-info-circle"
													title="PILOT IN Hrs(Proforma) = Data taken from this form Proforma Schedule"></i></th>
												<!-- <i
													class="fa fa-info-circle"
													title="PILOT IN (Hrs) = (ETB - ETA)*24"></i> -->
												<!-- <th class="sticky-header">Pilot time</th> -->
												<th class="sticky-header">ETB<i
													class="fa fa-info-circle"
													title="ETB = ETA + PILOT IN Hrs (Proforma)"></i></th>
												<th class="sticky-header">ETB DAYS</th>
												<th>Del. vs pro. ETB<i class="fa fa-info-circle"
														title="PILOT IN Hrs (Actual) = (ETB(After change)-ETA)*24 , Delay vs proforma ETB = PILOT IN Hrs (Actual) - PILOT IN Hrs (Proforma)"></i></th>
												<th class="sticky-header" ng-if="vesselPerf.showWindow"><i
													class="fa fa-info-circle"
													title="Window (Hrs) = (ETD - ETB)*24"></i>Window (Hrs)</th>
												<th class="sticky-header">ETD<i
													class="fa fa-info-circle"
													title="ETD = ETB + Window Hrs"></i></th>
												<th>Del. vs pro. ETD<i class="fa fa-info-circle"
														title="PILOT OUT Hrs (Actual) = (BOSP(After change)-ETD)*24 , Delay vs proforma ETD = PILOT OUT Hrs (Actual) - PILOT OUT Hrs (Proforma)"></i></th>
												<th class="sticky-header" ng-if="vesselPerf.showPilotOut">PILOT OUT Hrs (Pro.)<i class="fa fa-info-circle"
													title="PILOT OUT Hrs (Proforma) = Data taken from this form Proforma Schedule"></i></th>
												<th class="sticky-header">Pilot time out (BOSP)<i
													class="fa fa-info-circle"
													title="Pilot time out(BOSP) = ETD + PILOT OUT (Hrs) (Proforma)"></i></th>
												<th>Port stay<i class="fa fa-info-circle"
													title="Port stay = (BOSP - ETA)*24"></i></th>

												<th>Moves<i class="fa fa-info-circle"
													title="Moves = Data taken from this form Proforma Schedule"></i></th>
												<th title="Berth Productivity">BMPH<i
													class="fa fa-info-circle"
													title="BMPH = Moves / (ETB - ETD)*24 Berth Productivity changes respect to the Moves & ETD"></i></th>

												<th>Buffer time<i class="fa fa-info-circle"
													title="Buffer time = ((distance / min vessel speed) - (ditance / max vessel speed))"></i></th>
												<th>Distance to next port<i class="fa fa-info-circle"
													title="Distance to next port = Data taken from this form Proforma Schedule"></i></th>

												<th title="Proforma speed to next port">Pro. speed next port <i class="fa fa-info-circle"
													title="Pro. speed next port = Data taken from this form Proforma Schedule"></i>
												</th>
												<th title="Planned speed next port">Plan. speed next port<i class="fa fa-info-circle"
													title="Plan speed next port = (distance / (NEXT Port ETA - Pilot time out)*24)"></i>
												</th>
												<!-- <th >Vessels minimum speed</th>
									<th>Vessels maximum speed</th> -->
												<th title="Proforma fuel consumption MT">Pro. Fuel Con.<i
													class="fa fa-info-circle"
													title="Pro. Fuel Con. = (Steaming_time * (Consumption as per speed - ME))/24 "></i></th>
												<th title="Planned fuel consumption MT">Plan. Fuel Con.<i
													class="fa fa-info-circle"
													title="Pro. Fuel Con. = (Steaming_time * (Consumption as per speed - ME))/24 "></i></th>
												<th title="Estimated additional fuel consumption MT">EC<i
													class="fa fa-info-circle"
													title="EC = Plan Fuel Con.- Pro Fuel Con."></i></th>
												<th title="Estimated fuel cost difference USD">EFCD USD<i
													class="fa fa-info-circle"
													title="EFCD USD = EC * Fuel Price"></i></th>
											</tr>

										</thead>
										<tbody class="dataTables-Main-Body"
											ng-repeat="(index, objcur) in displayedCollection1"
											ng-controller="scheduleSimulatorDetailCtrl">
											<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
												style="border-bottom: 3px solid #dfdfdf;">

												<!-- <td ng-if="objcur.simulatorPreVoy == '-'">{{objcur.voyageCode}}</td> -->
												<!-- <td ng-if="objcur.simulatorPreVoy == '-'">{{objcur.port}}</td> -->

												<td ng-if="objcur.simulatorPreVoy == '-'"
													style="text-align: center; padding-top: 10px;">{{objcur.terminal}}</td>

												<td ng-if="objcur.simulatorPreVoy == '-'"
													style="text-align: center; padding-top: 10px;">{{objcur.idletime}}</td>

												<td ng-if="objcur.simulatorPreVoy == '-'"
													class="date-column"><ng-bs3-datepicker
														date-format="DD/MM/YYYY HH:mm" style="width: 108px;"
														ng-model="objcur.eta" ng-change="dateChanged(index)"
														property="objcur.eta" name="eta{{index}}"
														id="eta{{index}}"
														friendly-name="{{ 'Row' + ($index+1) + '(ETA)'}}" init-date-directive field="eta" /></td>

												<td
													ng-if="objcur.simulatorPreVoy == '-' && vesselPerf.showPilotIn"
													style="text-align: center; padding-top: 10px;">{{objcur.pilot_in_hrs}}</td>

												<td ng-if="objcur.simulatorPreVoy == '-'"
													class="date-column"><ng-bs3-datepicker
														date-format="DD/MM/YYYY HH:mm" style="width: 108px;"
														ng-model="objcur.etb" ng-change="dateChanged1(index)"
														property="objcur.etb" name="etb{{index}}"
														id="etb{{index}}"
														friendly-name="{{ 'Row' + ($index+1) + '(ETB)'}}" init-date-directive field="etb" /></td>

												<td ng-if="objcur.simulatorPreVoy == '-'"
													style="text-align: center; padding-top: 10px;">{{objcur.ETBWeeks}}</td>


												<td ng-if="objcur.simulatorPreVoy == '-'"
													style="text-align: center; padding-top: 10px;">{{objcur.delayvsproformaETB}}</td>

												<td
													ng-if="objcur.simulatorPreVoy == '-' && vesselPerf.showWindow"
													style="text-align: center; padding-top: 10px;">{{objcur.window_hrs}}</td>

												<td ng-if="objcur.simulatorPreVoy == '-'"
													class="date-column"><ng-bs3-datepicker
														date-format="DD/MM/YYYY HH:mm" style="width: 108px;"
														ng-model="objcur.etd" ng-change="dateChanged5(index)"
														property="objcur.etd" id="etd{{$index}}"
														friendly-name="{{ 'Row' + ($index+1) + '(ETD)'}}" init-date-directive field="etd" /></td>


												<td ng-if="objcur.simulatorPreVoy == '-'"
													style="text-align: center; padding-top: 10px;">{{objcur.delayvsproformaETD}}</td>

												<td
													ng-if="objcur.simulatorPreVoy == '-' && vesselPerf.showPilotOut"
													style="text-align: center; padding-top: 10px;">{{objcur.pilot_out_hrs}}</td>

												<td ng-if="objcur.simulatorPreVoy == '-'"
													class="date-column"><ng-bs3-datepicker
														date-format="DD/MM/YYYY HH:mm" style="width: 108px;"
														ng-model="objcur.pilottimeout"
														ng-change="pilotouttimeChanged(index)"
														property="objcur.pilottimeout" id="pilottimeout{{$index}}"
														friendly-name="{{ 'Row' + ($index+1) + '(pilottimeout)'}}" init-date-directive field="pilottimeout" /></td>
												<!-- ng-disabled="true" -->


												<td ng-if="objcur.simulatorPreVoy == '-'"
													class="padding-both-side-2"><input type="text"
													class="text-right form-control input-sm" placeholder="0.00"
													ng-change="portstayChanged(index)"
													ng-model="objcur.portstay" name="portstay"
													friendly-name="portstay" ng-pattern-restrict="^[0-9\.]+$"
													validation="required|numeric"></td>

												<td ng-if="objcur.simulatorPreVoy == '-'"
													class="padding-both-side-2"><input type="text"
													class="text-right form-control input-sm" placeholder="0.00"
													ng-change="dateChanged2(index)" ng-model="objcur.moves"
													name="moves" friendly-name="moves"
													ng-pattern-restrict="^[0-9\.]+$"
													validation="required|numeric"></td>

												<td ng-if="objcur.simulatorPreVoy == '-'"
													class="padding-both-side-2"><input type="text"
													class="text-right form-control input-sm" placeholder="0.00"
													ng-change="berthProductivityChanged(index)"
													ng-model="objcur.berthProductivity"
													name="berthProductivity" friendly-name="berthProductivity"
													ng-pattern-restrict="^[0-9\.]+$"
													validation="required|numeric"></td>

												<td ng-if="objcur.simulatorPreVoy == '-'"
													style="text-align: center; padding-top: 10px;">{{objcur.buffertime}}</td>

												<td ng-if="objcur.simulatorPreVoy == '-'"
													class="padding-both-side-2"><input type="text"
													class="text-right form-control input-sm" placeholder="0.00"
													ng-blur="distancetonextportChanged(index)"
													ng-model="objcur.distancetonextport"
													name="distancetonextport"
													friendly-name="distancetonextport"
													ng-pattern-restrict="^[0-9\.]+$"
													validation="required|numeric"></td>

												<td ng-if="objcur.simulatorPreVoy == '-'"
													style="text-align: center; padding-top: 10px;">{{objcur.proformaport}}</td>

												<td ng-if="objcur.simulatorPreVoy == '-'"
													class="padding-both-side-2"><input type="text"
													class="text-right form-control input-sm" placeholder="0.00"
													ng-model="objcur.plannedport" ng-blur="dateChanged3(index)"
													name="plannedport" friendly-name="plannedport"
													ng-pattern-restrict="^[0-9\.]+$"
													validation="required|numeric"></td>

												<td ng-if="objcur.simulatorPreVoy == '-'"
													style="text-align: center; padding-top: 10px;">{{objcur.proformafuel}}</td>


												<td ng-if="objcur.simulatorPreVoy == '-'"
													style="text-align: center; padding-top: 10px;">{{objcur.plannedfuel}}</td>

												<td ng-if="objcur.simulatorPreVoy == '-'"
													style="text-align: center; padding-top: 10px;">{{objcur.estimatedadditional}}</td>

												<td ng-if="objcur.simulatorPreVoy == '-'"
													style="text-align: center; padding-top: 10px;"><label
													class="form-label-control"
													ng-bind="objcur.estimatedfuelcost"></label></td>


											</tr>
										</tbody>

										<tr ng-if="showtable">
											<!-- <td> </td> -->
											<td class="highlighted">Totals</td>
											<td class="highlighted"><label
												class="form-label-control"
												ng-bind="vesselPerf.totalideltime1"></label></td>
											<td></td>
											<td ng-if="vesselPerf.showPilotIn"></td>
											<td ng-if="vesselPerf.showWindow"></td>
											<td ng-if="vesselPerf.showPilotOut"></td>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
											<td></td>
											<td class="highlighted"><label
												class="form-label-control"
												ng-bind="vesselPerf.totalPortStay1"
												style="margin-left: 40%;"></label></td>
											<td class="highlighted"><label
												class="form-label-control" ng-bind="vesselPerf.totalmoves1"
												style="margin-left: 35%;"></label></td>
											<td class="highlighted"><label
												class="form-label-control" ng-bind="vesselPerf.totalberth1"
												style="margin-left: 40%;"></label></td>
											<td class="highlighted"><label
												class="form-label-control"
												ng-bind="vesselPerf.totalbuffertime1"
												style="margin-left: 15%;"></label></td>
											<td class="highlighted"><label
												class="form-label-control"
												ng-bind="vesselPerf.totaldistance1"
												style="margin-left: 35%;"></label></td>
											<td class="highlighted"><label
												class="form-label-control"
												ng-bind="vesselPerf.totalProformaport1"
												style="margin-left: 15%;"></label></td>
											<td class="highlighted"><label
												class="form-label-control"
												ng-bind="vesselPerf.totalPlannedport1"
												style="margin-left: 50%;"></label></td>
											<td class="highlighted"><label
												class="form-label-control"
												ng-bind="vesselPerf.totalProformafuel1"></label></td>
											<td class="highlighted"><label
												class="form-label-control"
												ng-bind="vesselPerf.totalPlannedfuel1"></label></td>
											<td class="highlighted"><label
												class="form-label-control"
												ng-bind="vesselPerf.totalEstimatedadditional1"
												style="margin-left: 10%;"></label></td>
											<td class="highlighted"><label
												class="form-label-control"
												ng-bind="vesselPerf.totalestimatedfuelcost1"
												style="margin-left: 15%;"></label></td>

										</tr>
									</table>
								</div>
							</div>
							<br>
							<div ng-if="suq">
								<button id="toggleTable3" class="btn btn-primary">Simulated Current Voyage Seq. - 2</button>
								<span> <label class="control-label ng-binding"
									style="margin-left: 54px; background: #42f59a;"
									ng-if="showtable">Voyage Number -
										{{vesselPerf.voyageCodefu}}</label>
									<button id=toggleTable5 class="btn"
										ng-class="{ 'btn-success': showTable5, 'btn-danger': !showTable5 }"
										ng-if="showtable" ng-click="toggleTable5()"
										style="margin-left: 54px;">Report Header</button> <span
									id="table5" ng-if="showTable5"> <label
										style="margin-left: 54px;"> <input type="checkbox"
											ng-model="vesselPerf.showPilotIn"> Show PILOT IN
											(Hrs) {{showPilotIn}}
									</label> <label style="margin-left: 54px;"> <input
											type="checkbox" ng-model="vesselPerf.showWindow">
											Show Window (Hrs) {{showWindow}}
									</label> <label style="margin-left: 54px;"> <input
											type="checkbox" ng-model="vesselPerf.showPilotOut">
											Show PILOT OUT (Hrs) {{showPilotOut}}
									</label>
								</span>
								</span>
								<div class="panel panel-default panel-default-list"
									st-table="displayedCollection1">
									<div class="table-responsive ">
										<table id="table3"
											class="table table-striped table-hover dataTable no-footer">
											<thead class="dataTables-Main-Head">
											<thead>
												<tr>
												<th>Terminal</th>
												<th>Idle time<i class="fa fa-info-circle"
													title="idle time = IF(((distance to next port / vesselminspeed)<((next port eta - ETD)*24)),(next port eta - ( ETD + (distance to next port/vesselminspeed)/24))*24,0)"></i></th>
												<th class="sticky-header">ETA<i
													class="fa fa-info-circle"
													title="ETA = BOSP + (Distance to next port / Speed)"></i></th>
												<th class="sticky-header" ng-if="vesselPerf.showPilotIn">PILOT IN Hrs (Pro.)</th>
												<!-- <th class="sticky-header">Pilot time</th> -->
												<th class="sticky-header">ETB<i
													class="fa fa-info-circle"
													title="ETB = ETA + PILOT IN (Hrs) (Proforma)"></i></th>
													<th class="sticky-header">ETB DAYS</th>
												<th>Del. vs pro. ETB<i class="fa fa-info-circle"
														title="PILOT IN Hrs (Actual) = (ETB(After change)-ETA)*24 , Delay vs proforma ETB = PILOT IN Hrs (Actual) - PILOT IN Hrs (Proforma)"></i></th>
												<th class="sticky-header" ng-if="vesselPerf.showWindow"><i
													class="fa fa-info-circle"
													title="Window (Hrs) = (ETD - ETB)*24"></i>Window (Hrs)</th>
												<th class="sticky-header">ETD<i
													class="fa fa-info-circle"
													title="ETD = ETB + Window Hrs"></i></th>
												<th>Del. vs pro. ETD<i class="fa fa-info-circle"
														title="PILOT OUT Hrs (Actual) = (BOSP(After change)-ETD)*24 , Delay vs proforma ETD = PILOT OUT Hrs (Actual) - PILOT OUT Hrs (Proforma)"></i></th>
												<th class="sticky-header" ng-if="vesselPerf.showPilotOut">PILOT OUT Hrs (Pro.)<i class="fa fa-info-circle"
													title="PILOT OUT Hrs (Proforma) = Data taken from this form Proforma Schedule"></i></th>
												<th class="sticky-header">Pilot time out (BOSP)<i
													class="fa fa-info-circle"
													title="Pilot time out(BOSP) = ETD + PILOT OUT (Hrs) (Proforma)"></i></th>
												<th>Port stay<i class="fa fa-info-circle"
													title="Port stay = (BOSP - ETA)*24"></i></th>
												
												<th>Moves<i class="fa fa-info-circle"
													title="Moves = Data taken from this form Proforma Schedule"></i></th>
												<th title="Berth Productivity">BMPH<i
													class="fa fa-info-circle"
													title="BMPH = Moves / (ETB - ETD)*24 Berth Productivity changes respect to the Moves & ETD"></i></th>

												<th>Buffer time<i class="fa fa-info-circle"
													title="Buffer time = ((distance / min vessel speed) - (ditance / max vessel speed))"></i></th>
												<th>Distance to next port<i class="fa fa-info-circle"
													title="Distance to next port = Data taken from this form Proforma Schedule"></i></th>

												<th title="Proforma speed to next port">Pro. speed next
													port <i class="fa fa-info-circle"
													title="Pro. speed next port = Data taken from this form Proforma Schedule"></i>
												</th>
												<th title="Planned speed next port">Plan. speed next
													port<i class="fa fa-info-circle"
													title="Plan speed next port = (distance / (NEXT Port ETA - Pilot time out)*24)"></i>
												</th>
												<!-- <th >Vessels minimum speed</th>
									<th>Vessels maximum speed</th> -->
												<th title="Proforma fuel consumption MT">Pro. Fuel Con.<i
													class="fa fa-info-circle"
													title="Pro. Fuel Con. = (Steaming_time * (Consumption as per speed - ME))/24 "></i></th>
												<th title="Planned fuel consumption MT">Plan. Fuel Con.<i
													class="fa fa-info-circle"
													title="Pro. Fuel Con. = (Steaming_time * (Consumption as per speed - ME))/24 "></i></th>
												<th title="Estimated additional fuel consumption MT">EC<i
													class="fa fa-info-circle"
													title="EC = Plan Fuel Con.- Pro Fuel Con."></i></th>
												<th title="Estimated fuel cost difference USD">EFCD USD<i
													class="fa fa-info-circle"
													title="EFCD USD = EC * Fuel Price"></i></th>
											</tr>

											</thead>
											<tbody class="dataTables-Main-Body"
												ng-repeat="(index, objcur) in displayedCollection1"
												ng-controller="scheduleSimulatorDetailCtrl">
												<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
													style="border-bottom: 3px solid #dfdfdf;">

													<td ng-if="objcur.simulatorPreVoy == '+'"
														style="text-align: center; padding-top: 10px;">{{objcur.terminal}}</td>

													<td ng-if="objcur.simulatorPreVoy == '+'"
														style="text-align: center; padding-top: 10px;">{{objcur.idletime}}</td>


													<td ng-if="objcur.simulatorPreVoy == '+'"
														class="date-column"><ng-bs3-datepicker
															date-format="DD/MM/YYYY HH:mm" style="width: 108px;"
															ng-model="objcur.eta" ng-change="dateChanged(index)"
															property="objcur.eta" name="eta{{index}}"
															id="eta{{index}}"
															friendly-name="{{ 'Row' + ($index+1) + '(ETA)'}}" init-date-directive field="eta" /></td>

													<td
														ng-if="objcur.simulatorPreVoy == '+' && vesselPerf.showPilotIn"
														style="text-align: center; padding-top: 10px;">{{objcur.pilot_in_hrs}}</td>

													<td ng-if="objcur.simulatorPreVoy == '+'"
														class="date-column"><ng-bs3-datepicker
															date-format="DD/MM/YYYY HH:mm" style="width: 108px;"
															ng-model="objcur.etb" ng-change="dateChanged1(index)"
															property="objcur.etb" name="etb{{index}}"
															id="etb{{index}}"
															friendly-name="{{ 'Row' + ($index+1) + '(ETB)'}}" init-date-directive field="etb" /></td>

													<td ng-if="objcur.simulatorPreVoy == '+'"
														style="text-align: center; padding-top: 10px;">{{objcur.ETBWeeks}}</td>

													<td ng-if="objcur.simulatorPreVoy == '+'"
														style="text-align: center; padding-top: 10px;">{{objcur.delayvsproformaETB}}</td>

													<td
														ng-if="objcur.simulatorPreVoy == '+' && vesselPerf.showWindow"
														style="text-align: center; padding-top: 10px;">{{objcur.window_hrs}}</td>

													<td ng-if="objcur.simulatorPreVoy == '+'"
														class="date-column"><ng-bs3-datepicker
															date-format="DD/MM/YYYY HH:mm" style="width: 108px;"
															ng-model="objcur.etd" ng-change="dateChanged5(index)"
															property="objcur.etd" id="etd{{$index}}"
															friendly-name="{{ 'Row' + ($index+1) + '(ETD)'}}"  init-date-directive field="etd"/></td>

													<td ng-if="objcur.simulatorPreVoy == '+'"
														style="text-align: center; padding-top: 10px;">{{objcur.delayvsproformaETD}}</td>

													<td
														ng-if="objcur.simulatorPreVoy == '+' && vesselPerf.showPilotOut"
														style="text-align: center; padding-top: 10px;">{{objcur.pilot_out_hrs}}</td>

													<td ng-if="objcur.simulatorPreVoy == '+'"
													class="date-column"><ng-bs3-datepicker
														date-format="DD/MM/YYYY HH:mm" style="width: 108px;"
														ng-model="objcur.pilottimeout"
														ng-change="pilotouttimeChanged(index)"
														property="objcur.pilottimeout" id="pilottimeout{{$index}}"
														friendly-name="{{ 'Row' + ($index+1) + '(pilottimeout)'}}" init-date-directive field="pilottimeout"/></td>

													<td ng-if="objcur.simulatorPreVoy == '+'"
														class="padding-both-side-2"><input type="text"
														class="text-right form-control input-sm"
														placeholder="0.00" ng-change="portstayChanged(index)"
														ng-model="objcur.portstay" name="portstay"
														friendly-name="portstay" ng-pattern-restrict="^[0-9\.]+$"
														validation="required|numeric"></td>

													<td ng-if="objcur.simulatorPreVoy == '+'"
														class="padding-both-side-2"><input type="text"
														class="text-right form-control input-sm"
														placeholder="0.00" ng-change="dateChanged2(index)"
														ng-model="objcur.moves" name="moves" friendly-name="moves"
														ng-pattern-restrict="^[0-9\.]+$"
														validation="required|numeric"></td>

													<td ng-if="objcur.simulatorPreVoy == '+'"
														class="padding-both-side-2"><input type="text"
														class="text-right form-control input-sm"
														placeholder="0.00"
														ng-change="berthProductivityChanged(index)"
														ng-model="objcur.berthProductivity"
														name="berthProductivity" friendly-name="berthProductivity"
														ng-pattern-restrict="^[0-9\.]+$"
														validation="required|numeric"></td>

													<td ng-if="objcur.simulatorPreVoy == '+'"
														style="text-align: center; padding-top: 10px;">{{objcur.buffertime}}</td>


													<td ng-if="objcur.simulatorPreVoy == '+'"
														class="padding-both-side-2"><input type="text"
														class="text-right form-control input-sm"
														placeholder="0.00"
														ng-blur="distancetonextportChanged(index)"
														ng-model="objcur.distancetonextport"
														name="distancetonextport"
														friendly-name="distancetonextport"
														ng-pattern-restrict="^[0-9\.]+$"
														validation="required|numeric"></td>

													<td ng-if="objcur.simulatorPreVoy == '+'"
														style="text-align: center; padding-top: 10px;">{{objcur.proformaport}}</td>

													<td ng-if="objcur.simulatorPreVoy == '+'"
														class="padding-both-side-2"><input type="text"
														class="text-right form-control input-sm"
														placeholder="0.00" ng-model="objcur.plannedport"
														ng-blur="dateChanged3(index)" name="plannedport"
														friendly-name="plannedport"
														ng-pattern-restrict="^[0-9\.]+$"
														validation="required|numeric"></td>

													<td ng-if="objcur.simulatorPreVoy == '+'"
														style="text-align: center; padding-top: 10px;">{{objcur.proformafuel}}</td>

													<td ng-if="objcur.simulatorPreVoy == '+'"
														style="text-align: center; padding-top: 10px;">{{objcur.plannedfuel}}</td>

													<td ng-if="objcur.simulatorPreVoy == '+'"
														style="text-align: center; padding-top: 10px;">{{objcur.estimatedadditional}}</td>

													<td ng-if="objcur.simulatorPreVoy == '+'"
														style="text-align: center; padding-top: 10px;"><label
														class="form-label-control"
														ng-bind="objcur.estimatedfuelcost"></label></td>


												</tr>
											</tbody>

											<tr ng-if="showtable">
												<!-- <td> </td> -->
												<td class="highlighted">Totals</td>
												<td class="highlighted"><label
													class="form-label-control"
													ng-bind="vesselPerf.totalideltime2"></label></td>
												<td ng-if="vesselPerf.showPilotIn"></td>
												<td ng-if="vesselPerf.showWindow"></td>
												<td ng-if="vesselPerf.showPilotOut"></td>
												<td></td>
												<td></td>
												<td></td>
												<td></td>
												<td></td>
												<td></td>
												<td></td>
												<td class="highlighted"><label
													class="form-label-control"
													ng-bind="vesselPerf.totalPortStay2"
													style="margin-left: 40%;"></label></td>
												<td class="highlighted"><label
													class="form-label-control" ng-bind="vesselPerf.totalmoves2"
													style="margin-left: 35%;"></label></td>
												<td class="highlighted"><label
													class="form-label-control" ng-bind="vesselPerf.totalberth2"
													style="margin-left: 40%;"></label></td>
												<td class="highlighted"><label
													class="form-label-control"
													ng-bind="vesselPerf.totalbuffertime2"
													style="margin-left: 15%;"></label></td>
												<td class="highlighted"><label
													class="form-label-control"
													ng-bind="vesselPerf.totaldistance2"
													style="margin-left: 35%;"></label></td>
												<td class="highlighted"><label
													class="form-label-control"
													ng-bind="vesselPerf.totalProformaport2"
													style="margin-left: 15%;"></label></td>
												<td class="highlighted"><label
													class="form-label-control"
													ng-bind="vesselPerf.totalPlannedport2"
													style="margin-left: 50%;"></label></td>
												<td class="highlighted"><label
													class="form-label-control"
													ng-bind="vesselPerf.totalProformafuel2"></label></td>
												<td class="highlighted"><label
													class="form-label-control"
													ng-bind="vesselPerf.totalPlannedfuel2"></label></td>
												<td class="highlighted"><label
													class="form-label-control"
													ng-bind="vesselPerf.totalEstimatedadditional2"
													style="margin-left: 10%;"></label></td>
												<td class="highlighted"><label
													class="form-label-control"
													ng-bind="vesselPerf.totalestimatedfuelcost2"
													style="margin-left: 15%;"></label></td>

											</tr>
										</table>
									</div>
								</div>
							</div>
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12">
										<button class="btn btn-success" id="save" type="submit"
											ng-if="!isEdit"
											ng-click="save(ScheduleSimulatorForm,displayedCollection,displayedCollection1)"
											type="submit">
											<i class="fa fa-save"></i>Save
										</button>
										<button ng-model="add" class="btn btn-success" ng-if="isEdit"
											type="button" class="btn btn-success"
											ng-click="update(ScheduleSimulatorForm,displayedCollection,displayedCollection1)">
											<i class="fa fa-save"></i> Update
										</button>
										<button class="btn btn-info" ng-if="!isEdit" type="button"
											ng-click="resetdl()">
											<i class="fa fa-undo"></i> Reset
										</button>
										<button class="btn btn-info" ng-if="isEdit" type="button"
											ng-click="reset()">
											<i class="fa fa-undo"></i> Reset
										</button>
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
		</div>
	</div>
</div>

<script type="text/ng-template" id="vessel_consumption">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row"><br>
	<legend style="
    text-align: center;
    background-color: #00f3ff;"> Vessel Consumption Table - {{vesselPerf.vesselCode}} </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
       <tr>
        <th class="text-center">Vessel Speed</th>
		<th class="text-center">ME Cons.(Per day)</th>
		
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">
       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="vesselconsumption in getvesselconsumption">
		<td style= "text-align: center;">{{vesselconsumption.speed}}</td>
		<td style= "text-align: center;">{{vesselconsumption.main_eng_cons}}</td>

       </tr>
      </tbody>
     </table>   
    </div>
	<div class="col-sm-12 col-md-12 col-lg-12">        
        <div class="form-actions m-b-none">          
      		<button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>           
         </div>
    </div>
   </div>

  </div>
 </div>
  </script>

<script type="text/ng-template" id="time_zone">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
<br>
	<legend style="
    text-align: center;
    background-color: #00f3ff;"> TimeZone STD/DST Calculation Table</legend>
<div class="form-group">
								<label class="col-md-4 control-label" style=" padding-left: 233px;">Date</label>
								<div class="col-md-5 control-label">
<ng-bs3-datepicker data-ng-model="vesselPerf.qdate"
										date-format="DD/MM/YYYY " form-name="ScheduleSimulatorForm"
										name="qdate" id="qdate" 
										friendly-name="qdate"/>
								</div>
							</div><br><br>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
       <tr>
        <th class="text-center">Port_Code</th>
<th class="text-center">STD/DST</th>
		<th class="text-center">Timezone</th>
		
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">
       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="timezone in Timezone">
		<td style= "text-align: center;">{{timezone.portcode}}</td>
		<td style= "text-align: center;">{{timezone.timezonestand}}</td>
		<td style= "text-align: center;">{{timezone.timezone}}  </td>

       </tr>
      </tbody>
     </table> 
    </div>
<label>Notes<span style="color: red;">*</span></label><br>
<label>
<ul>
  <li>STD - Standard Time  </li>
  <li>DST -  Daylight Saving Time</li>
</ul>
</label>
	<div class="col-sm-12 col-md-12 col-lg-12">        
        <div class="form-actions m-b-none">          
      		<button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>           
         </div>
    </div>
   </div>

  </div>
 </div>
  </script>