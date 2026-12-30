<%-- <!DOCTYPE html>
<html lang="en" ng-app="noonReportApp">

<meta charset="UTF-8">


<style>
.section-header {
	background-color: #aebce0;
	font-weight: bold;
	text-align: center;
	border: 1px solid #7a8bba;
}

.form-group label {
	font-size: 11px;
	margin-bottom: 2px;
}

.form-control[readonly] {
	background-color: #f9f9f9;
	cursor: not-allowed;
}

table th, table td {
	font-size: 11px;
	text-align: center;
	vertical-align: middle !important;
	border: 1px solid #7a8bba !important;
}

.table-container {
	overflow-x: auto;
	margin-top: 15px;
}

.main-container {
	background-color: #cdd6eb;
	padding: 20px;
}
</style>

<body ng-controller="NoonReportController" class="main-container">
	<div class="wrapper-md">
		<div class="panel panel-default panel-default-form">
			<div class="panel-heading panel-heading-form font-bold">
				<ol class="breadcrumb inline-block padding-left-10">
					<li><a>Operations</a></li>
					<li><a>Vessel Report</a></li>
					<li><a>Noon Report View</a></li>
				</ol>
			</div>
			<br>
			<input type="hidden" value="${form_code}" id="form_code_id">
			<div class="container-fluid">
				<div class="row">
					<div class="col-md-3">
						<div class="form-group">
							<label>Vessel *</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.hdr.vessel_code" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Report Date *</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.hdr.report_date" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Location</label><input type="text"
								class="form-control input-sm" ng-model="reportData.hdr.location"
								readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Voy No</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.hdr.voyage_no" readonly>
						</div>
					</div>
				</div>

				<div class="row">
					<div class="col-md-3">
						<div class="form-group">
							<label>START VOYAGE (FROM)</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.hdr.voyagefrom" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>DESTINATION (TO)</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.hdr.destination" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>ETA *</label><input type="text"
								class="form-control input-sm" ng-model="reportData.hdr.eta"
								readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Latitude</label><input type="text"
								class="form-control input-sm" ng-model="reportData.hdr.latitude"
								readonly>
						</div>
					</div>
				</div>

				<div class="row">
					<div class="col-md-3">
						<div class="form-group">
							<label>Longitude</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.hdr.langitude" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Sea & Swell (Relative Dir) *</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.hdr.sea_state_dir" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Sea & Swell (Height) *</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.hdr.sea_state_dir_high" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Wind (Relative Dir & Force)</label><input type="text"
								class="form-control input-sm" ng-model="reportData.hdr.wind"
								readonly>
						</div>
					</div>
				</div>

				<div class="row">
					<div class="col-md-3">
						<div class="form-group">
							<label>Current (Direction & Speed)</label><input type="text"
								class="form-control input-sm" ng-model="reportData.hdr.current"
								readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Steaming Time (Hrs)</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.hdr.steaming_time" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Total Steaming Time (Hrs) Voyage</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.hdr.steaming_time_total" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Avg Engine RPM for 24 hrs</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.hdr.avg_engine_rpm" readonly>
						</div>
					</div>
				</div>

				<div class="row">
					<div class="col-md-3">
						<div class="form-group">
							<label>Engine RPM voyage (Average)</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.hdr.engine_rpm" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Weather Condition</label><input type="text"
								class="form-control input-sm" ng-model="reportData.hdr.weather"
								readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Wind Forces</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.hdr.wind_force" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>True Course (at Noon)</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.hdr.true_course" readonly>
						</div>
					</div>
				</div>

				<div class="row">
					<div class="col-md-3">
						<div class="form-group">
							<label>B.O.S.P (Date & Time)</label><input type="text"
								class="form-control input-sm" ng-model="reportData.hdr.bosp"
								readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Harbour (Manoeuvring) Distance</label><input type="text"
								class="form-control input-sm" ng-model="reportData.hdr.harbour"
								readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Main Engine Load /Pitch(CPP)</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.hdr.main_engine" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Distance Run in last 24 hrs (Nm)</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.hdr.distance_run" readonly>
						</div>
					</div>
				</div>

				<div class="row">
					<div class="col-md-3">
						<div class="form-group">
							<label>Total Observed Distance Run (Nm)</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.hdr.total_observed" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Engine Distance (Nm) Today</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.hdr.eng_distance" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Total Engine Distance (Nm) Voyage</label><input
								type="text" class="form-control input-sm"
								ng-model="reportData.hdr.total_engine" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Distance To Go (Nm)</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.hdr.total_distance_to_go" readonly>
						</div>
					</div>
				</div>

				<div class="row">
					<div class="col-md-3">
						<div class="form-group">
							<label>Average Speed (Knt) since last N/N</label><input
								type="text" class="form-control input-sm"
								ng-model="reportData.hdr.avg_speed" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Total Average Speed (Knt) Voyage</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.hdr.total_avg_speed" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Slip %</label><input type="text"
								class="form-control input-sm" ng-model="reportData.hdr.slip"
								readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Av. Slip%</label><input type="text"
								class="form-control input-sm" ng-model="reportData.hdr.avg_slip"
								readonly>
						</div>
					</div>
				</div>

				<div class="row">
					<div class="col-md-3">
						<div class="form-group">
							<label>Navigation days</label><input type="text"
								class="form-control input-sm" ng-model="reportData.hdr.nav_days"
								readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Navigation Hrs</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.hdr.nav_hrsone" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Manoeuvring Hours today</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.hdr.manoeuvring" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Anchor Hours today</label><input type="text"
								class="form-control input-sm" ng-model="reportData.hdr.anchor"
								readonly>
						</div>
					</div>
				</div>

				<div class="row">
					<div class="col-md-3">
						<div class="form-group">
							<label>M/E Exhaust Temp (MAX)</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.hdr.me_exhaust" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Jacket Cooling</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.hdr.jacket_cooling" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Engine Room Temp</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.hdr.eng_room_temp" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Sea Water Temp</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.hdr.sea_water_temp" readonly>
						</div>
					</div>
				</div>

				<div class="row">
					<div class="col-md-3">
						<div class="form-group">
							<label>Intercooler Air</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.hdr.intercooler" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Scavenge Air Pressure</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.hdr.scavenge_air_press" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Scavenge Air Temp</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.hdr.scavenge_air_temp" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Turbo Charger RPM</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.hdr.turbo_charger" readonly>
						</div>
					</div>
				</div>

				<div class="row">
					<div class="col-md-3">
						<div class="form-group">
							<label>M/E Fuel Oil Temp</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.hdr.me_fuel_oil" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Total Manoeuvring Hours Voyage</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.hdr.total_manoeuvring_hours" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Total Anchor Hours Voyage</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.hdr.total_anchor_hours" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Total Reefers Onboard</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.hdr.total_reefers" readonly>
						</div>
					</div>
				</div>

				<div class="table-container">
					<div class="section-header">LOAD & RUNNING HOURS</div>
					<table class="table table-bordered">
						<thead>
							<tr>
								<th rowspan="2"></th>
								<th colspan="2">Main Engine</th>
								<th colspan="2">AE #1</th>
								<th colspan="2">AE #2</th>
								<th colspan="2">AE #3</th>
								<th colspan="2">AE #4</th>
								<th colspan="2">SHAFT GEN</th>
								<th>Boiler (R/H)</th>
							</tr>
							<tr>
								<th>R/H</th>
								<th>KW</th>
								<th>R/H</th>
								<th>KW</th>
								<th>R/H</th>
								<th>KW</th>
								<th>R/H</th>
								<th>KW</th>
								<th>R/H</th>
								<th>KW</th>
								<th>R/H</th>
								<th>KW</th>
								<th>R/H</th>
							</tr>
						</thead>
						<tbody>
							<tr>
								<td style="font-weight: bold; background-color: #aebce0;">Total
									Last Running Hrs</td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[0].main_engine_rh" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[0].main_engine_kw" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[0].ae_one_rh" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[0].ae_one_kw" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[0].ae_two_rh" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[0].ae_two_kw" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[0].ae_three_rh" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[0].ae_three_kw" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[0].ae_four_rh" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[0].ae_four_kw" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[0].shaft_gen_rh" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[0].shaft_gen_kw" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[0].boiler_rh" readonly></td>
							</tr>
							<tr>
								<td style="font-weight: bold; background-color: #aebce0;">RH
									Steaming today</td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[1].main_engine_rh" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[1].main_engine_kw" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[1].ae_one_rh" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[1].ae_one_kw" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[1].ae_two_rh" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[1].ae_two_kw" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[1].ae_three_rh" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[1].ae_three_kw" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[1].ae_four_rh" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[1].ae_four_kw" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[1].shaft_gen_rh" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[1].shaft_gen_kw" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[1].boiler_rh" readonly></td>
							</tr>
							<tr>
								<td style="font-weight: bold; background-color: #aebce0;">RH
									Manoeuvering today</td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[2].main_engine_rh" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[2].main_engine_kw" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[2].ae_one_rh" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[2].ae_one_kw" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[2].ae_two_rh" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[2].ae_two_kw" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[2].ae_three_rh" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[2].ae_three_kw" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[2].ae_four_rh" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[2].ae_four_kw" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[2].shaft_gen_rh" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[2].shaft_gen_kw" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[2].boiler_rh" readonly></td>
							</tr>
							<tr>
								<td style="font-weight: bold; background-color: #aebce0;">TOTAL
									R/H at TODAY</td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[3].main_engine_rh" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[3].main_engine_kw" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[3].ae_one_rh" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[3].ae_one_kw" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[3].ae_two_rh" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[3].ae_two_kw" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[3].ae_three_rh" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[3].ae_three_kw" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[3].ae_four_rh" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[3].ae_four_kw" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[3].shaft_gen_rh" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[3].shaft_gen_kw" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.runningHrsList[3].boiler_rh" readonly></td>
							</tr>
						</tbody>
					</table>
				</div>

				<div class="table-container">
					<div class="section-header">RUNNING HOURS FOR AIR COMPRESSOR
						AND PURIFIER</div>
					<table class="table table-bordered">
						<thead>
							<tr>
								<th rowspan="2"></th>
								<th colspan="4">Air compressor</th>
								<th colspan="4">HFO purifier</th>
								<th colspan="2">ME LO Purif</th>
								<th colspan="2">AE LO Purif</th>
								<th>DO Purif</th>
							</tr>
							<tr>
								<th>No. 1</th>
								<th>No. 2</th>
								<th>No. 3</th>
								<th>No. 4 (Serv)</th>
								<th>No. 1</th>
								<th>No. 2</th>
								<th>No. 3</th>
								<th>No. 4</th>
								<th>No. 1</th>
								<th>No. 2</th>
								<th>No. 1</th>
								<th>No. 2</th>
								<th>No. 1</th>
							</tr>
						</thead>
						<tbody>
							<tr>
								<td style="font-weight: bold; background-color: #aebce0;">Purifier
									1 Running Hrs</td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.purifierList[0].air_com_one" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.purifierList[0].air_com_two" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.purifierList[0].air_com_three" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.purifierList[0].air_com_four" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.purifierList[0].hfo_pur_one" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.purifierList[0].hfo_pur_two" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.purifierList[0].hfo_pur_three" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.purifierList[0].hfo_pur_four" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.purifierList[0].me_lo_one" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.purifierList[0].me_lo_two" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.purifierList[0].ae_lo_one" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.purifierList[0].ae_lo_two" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.purifierList[0].do_pur" readonly></td>
							</tr>
							<tr>
								<td style="font-weight: bold; background-color: #aebce0;">Purifier
									2 Running Hrs</td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.purifierList[1].air_com_one" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.purifierList[1].air_com_two" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.purifierList[1].air_com_three" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.purifierList[1].air_com_four" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.purifierList[1].hfo_pur_one" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.purifierList[1].hfo_pur_two" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.purifierList[1].hfo_pur_three" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.purifierList[1].hfo_pur_four" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.purifierList[1].me_lo_one" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.purifierList[1].me_lo_two" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.purifierList[1].ae_lo_one" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.purifierList[1].ae_lo_two" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.purifierList[1].do_pur" readonly></td>
							</tr>
							<tr>
								<td style="font-weight: bold; background-color: #aebce0;">Total
									Running Hrs</td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.purifierList[2].air_com_one" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.purifierList[2].air_com_two" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.purifierList[2].air_com_three" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.purifierList[2].air_com_four" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.purifierList[2].hfo_pur_one" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.purifierList[2].hfo_pur_two" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.purifierList[2].hfo_pur_three" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.purifierList[2].hfo_pur_four" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.purifierList[2].me_lo_one" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.purifierList[2].me_lo_two" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.purifierList[2].ae_lo_one" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.purifierList[2].ae_lo_two" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.purifierList[2].do_pur" readonly></td>
							</tr>
						</tbody>
					</table>
				</div>

				<div class="table-container">
					<div class="section-header">RECORD OF CONSUMPTION</div>
					<table class="table table-bordered">
						<thead>
							<tr>
								<th>1200-1200</th>
								<th>Last R.O.B</th>
								<th>Consum</th>
								<th>Produced / Received</th>
								<th>Current (R.O.B)</th>
								<th>M.E</th>
								<th>AE #1</th>
								<th>AE #2</th>
								<th>AE #3</th>
								<th>AE #4</th>
								<th>BOILER</th>
							</tr>
						</thead>
						<tbody>
							<tr>
								<td style="font-weight: bold; background-color: #aebce0;">Fresh
									Water (MT)</td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[0].last_rob" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[0].consump" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[0].produced_rec" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[0].current_rob" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[0].me" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[0].ae_one" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[0].ae_two" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[0].ae_three" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[0].ae_four" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[0].boiler" readonly></td>
							</tr>
							<tr>
								<td style="font-weight: bold; background-color: #aebce0;">Total
									Fuel oil</td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[1].last_rob" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[1].consump" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[1].produced_rec" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[1].current_rob" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[1].me" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[1].ae_one" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[1].ae_two" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[1].ae_three" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[1].ae_four" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[1].boiler" readonly></td>
							</tr>
							<tr>
								<td style="font-weight: bold; background-color: #aebce0;">Total
									Diesel Oil (MT)</td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[2].last_rob" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[2].consump" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[2].produced_rec" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[2].current_rob" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[2].me" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[2].ae_one" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[2].ae_two" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[2].ae_three" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[2].ae_four" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[2].boiler" readonly></td>
							</tr>
							<tr>
								<td style="font-weight: bold; background-color: #aebce0;">M/E
									Lub Oil (Ltr) - System</td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[3].last_rob" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[3].consump" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[3].produced_rec" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[3].current_rob" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[3].me" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[3].ae_one" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[3].ae_two" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[3].ae_three" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[3].ae_four" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[3].boiler" readonly></td>
							</tr>
							<tr>
								<td style="font-weight: bold; background-color: #aebce0;">M/E
									CYL Oil (Ltr)</td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[4].last_rob" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[4].consump" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[4].produced_rec" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[4].current_rob" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[4].me" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[4].ae_one" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[4].ae_two" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[4].ae_three" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[4].ae_four" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[4].boiler" readonly></td>
							</tr>
							<tr>
								<td style="font-weight: bold; background-color: #aebce0;">A/E
									Lub Oil (Ltr)</td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[5].last_rob" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[5].consump" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[5].produced_rec" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[5].current_rob" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[5].me" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[5].ae_one" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[5].ae_two" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[5].ae_three" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[5].ae_four" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[5].boiler" readonly></td>
							</tr>
							<tr>
								<td style="font-weight: bold; background-color: #aebce0;">Gear
									Oil (Ltr)</td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[6].last_rob" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[6].consump" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[6].produced_rec" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[6].current_rob" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[6].me" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[6].ae_one" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[6].ae_two" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[6].ae_three" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[6].ae_four" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[6].boiler" readonly></td>
							</tr>
							<tr>
								<td style="font-weight: bold; background-color: #aebce0;">Hyd
									Oil (Ltr)</td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[7].last_rob" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[7].consump" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[7].produced_rec" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[7].current_rob" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[7].me" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[7].ae_one" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[7].ae_two" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[7].ae_three" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[7].ae_four" readonly></td>
								<td><input type="text" class="form-control input-sm"
									ng-model="reportData.consumptionList[7].boiler" readonly></td>
							</tr>
						</tbody>
					</table>
				</div>

			</div>
		</div>
	</div>

	<script
		src="https://ajax.googleapis.com/ajax/libs/angularjs/1.8.2/angular.min.js"></script>
	<script src="app.js"></script>
</body>
</html> --%>





































































<!DOCTYPE html>
<html lang="en" ng-app="noonReportApp">
<head>
<meta charset="UTF-8">
<style>
.section-header {
	background-color: #aebce0;
	font-weight: bold;
	text-align: center;
	border: 1px solid #7a8bba;
}

.form-group label {
	font-size: 11px;
	margin-bottom: 2px;
}

.form-control[readonly] {
	background-color: #f9f9f9;
	cursor: not-allowed;
}

table th, table td {
	font-size: 11px;
	text-align: center;
	vertical-align: middle !important;
	border: 1px solid #7a8bba !important;
}

.table-container {
	overflow-x: auto;
	margin-top: 15px;
}

.main-container {
	background-color: #cdd6eb;
	padding: 20px;
}
</style>
</head>
<body ng-controller="NoonReportController" class="main-container">
	<div class="wrapper-md">
		<div class="panel panel-default panel-default-form">
			<div class="panel-heading panel-heading-form font-bold">
				<ol class="breadcrumb inline-block padding-left-10">
					<li><a>Operations</a></li>
					<li><a>Vessel Report</a></li>
					<li><a>Noon Report View</a></li>
				</ol>
			</div>
			<br>
			<input type="hidden" value="${form_code}" id="form_code_id">
			<div class="container-fluid">
				
				<div class="row">
					<div class="col-md-3">
						<div class="form-group">
							<label>Vessel *</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.noonReportEntryBean.vessel" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Report Date *</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.noonReportEntryBean.date" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Location</label><input type="text"
								class="form-control input-sm" ng-model="reportData.noonReportEntryBean.location"
								readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Voy No</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.noonReportEntryBean.voyNo" readonly>
						</div>
					</div>
				</div>

				<div class="row">
					<div class="col-md-3">
						<div class="form-group">
							<label>START VOYAGE (FROM)</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.noonReportEntryBean.voyageFrom" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>DESTINATION (TO)</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.noonReportEntryBean.destination" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>ETA *</label><input type="text"
								class="form-control input-sm" ng-model="reportData.noonReportEntryBean.etaDate"
								readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Latitude</label><input type="text"
								class="form-control input-sm" ng-model="reportData.noonReportEntryBean.latitude"
								readonly>
						</div>
					</div>
				</div>

				<div class="row">
					<div class="col-md-3">
						<div class="form-group">
							<label>Longitude</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.noonReportEntryBean.langitude" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Sea & Swell (Relative Dir) *</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.noonReportEntryBean.seaStateDir" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Sea & Swell (Height) *</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.noonReportEntryBean.seaStateDirHigh" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Wind (Relative Dir & Force)</label><input type="text"
								class="form-control input-sm" ng-model="reportData.noonReportEntryBean.wind"
								readonly>
						</div>
					</div>
				</div>

				<div class="row">
					<div class="col-md-3">
						<div class="form-group">
							<label>Current (Direction & Speed)</label><input type="text"
								class="form-control input-sm" ng-model="reportData.noonReportEntryBean.current"
								readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Steaming Time (Hrs)</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.noonReportEntryBean.steamingTime" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Total Steaming Time (Hrs) Voyage</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.noonReportEntryBean.steamingTimeTotal" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Avg Engine RPM for 24 hrs</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.noonReportEntryBean.avgEngineRpm" readonly>
						</div>
					</div>
				</div>

				<div class="row">
					<div class="col-md-3">
						<div class="form-group">
							<label>Engine RPM voyage (Average)</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.noonReportEntryBean.engineRpm" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Weather Condition</label><input type="text"
								class="form-control input-sm" ng-model="reportData.noonReportEntryBean.weather"
								readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Wind Forces</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.noonReportEntryBean.windForce" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>True Course (at Noon)</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.noonReportEntryBean.trueCourse" readonly>
						</div>
					</div>
				</div>

				<div class="row">
					<div class="col-md-3">
						<div class="form-group">
							<label>B.O.S.P (Date & Time)</label><input type="text"
								class="form-control input-sm" ng-model="reportData.noonReportEntryBean.bosp"
								readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Harbour (Manoeuvring) Distance</label><input type="text"
								class="form-control input-sm" ng-model="reportData.noonReportEntryBean.harbour"
								readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Main Engine Load /Pitch(CPP)</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.noonReportEntryBean.mainEngine" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Distance Run in last 24 hrs (Nm)</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.noonReportEntryBean.distanceRun" readonly>
						</div>
					</div>
				</div>

				<div class="row">
					<div class="col-md-3">
						<div class="form-group">
							<label>Total Observed Distance Run (Nm)</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.noonReportEntryBean.totalObserved" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Engine Distance (Nm) Today</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.noonReportEntryBean.engDistance" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Total Engine Distance (Nm) Voyage</label><input
								type="text" class="form-control input-sm"
								ng-model="reportData.noonReportEntryBean.totalEngine" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Distance To Go (Nm)</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.noonReportEntryBean.totalDistanceToGo" readonly>
						</div>
					</div>
				</div>

				<div class="row">
					<div class="col-md-3">
						<div class="form-group">
							<label>Average Speed (Knt) since last N/N</label><input
								type="text" class="form-control input-sm"
								ng-model="reportData.noonReportEntryBean.avgSpeed" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Total Average Speed (Knt) Voyage</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.noonReportEntryBean.totalAvgSpeed" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Slip %</label><input type="text"
								class="form-control input-sm" ng-model="reportData.noonReportEntryBean.slip"
								readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Av. Slip%</label><input type="text"
								class="form-control input-sm" ng-model="reportData.noonReportEntryBean.avgSlip"
								readonly>
						</div>
					</div>
				</div>

				<div class="row">
					<div class="col-md-3">
						<div class="form-group">
							<label>Navigation days</label><input type="text"
								class="form-control input-sm" ng-model="reportData.noonReportEntryBean.navDays"
								readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Navigation Hrs</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.noonReportEntryBean.navHrsone" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Manoeuvring Hours today</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.noonReportEntryBean.manoeuvring" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Anchor Hours today</label><input type="text"
								class="form-control input-sm" ng-model="reportData.noonReportEntryBean.anchor"
								readonly>
						</div>
					</div>
				</div>

				<div class="row">
					<div class="col-md-3">
						<div class="form-group">
							<label>M/E Exhaust Temp (MAX)</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.noonReportEntryBean.meExhaust" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Jacket Cooling</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.noonReportEntryBean.jacketCooling" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Engine Room Temp</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.noonReportEntryBean.engRoomTemp" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Sea Water Temp</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.noonReportEntryBean.seaWaterTemp" readonly>
						</div>
					</div>
				</div>

				<div class="row">
					<div class="col-md-3">
						<div class="form-group">
							<label>Intercooler Air</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.noonReportEntryBean.intercooler" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Scavenge Air Pressure</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.noonReportEntryBean.scavengeAirPress" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Scavenge Air Temp</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.noonReportEntryBean.scavengeAirTemp" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Turbo Charger RPM</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.noonReportEntryBean.turboCharger" readonly>
						</div>
					</div>
				</div>

				<div class="row">
					<div class="col-md-3">
						<div class="form-group">
							<label>M/E Fuel Oil Temp</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.noonReportEntryBean.meFuelOil" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Total Manoeuvring Hours Voyage</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.noonReportEntryBean.totalManoeuvringHours" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Total Anchor Hours Voyage</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.noonReportEntryBean.totalAnchorHours" readonly>
						</div>
					</div>
					<div class="col-md-3">
						<div class="form-group">
							<label>Total Reefers Onboard</label><input type="text"
								class="form-control input-sm"
								ng-model="reportData.noonReportEntryBean.totalReefers" readonly>
						</div>
					</div>
				</div>

				<div class="table-container">
					<div class="section-header">LOAD & RUNNING HOURS</div>
					<table class="table table-bordered">
						<thead>
							<tr>
								<th rowspan="2"></th>
								<th colspan="2">Main Engine</th>
								<th colspan="2">AE #1</th>
								<th colspan="2">AE #2</th>
								<th colspan="2">AE #3</th>
								<th colspan="2">AE #4</th>
								<th colspan="2">SHAFT GEN</th>
								<th>Boiler (R/H)</th>
							</tr>
							<tr>
								<th>R/H</th><th>KW</th>
								<th>R/H</th><th>KW</th>
								<th>R/H</th><th>KW</th>
								<th>R/H</th><th>KW</th>
								<th>R/H</th><th>KW</th>
								<th>R/H</th><th>KW</th>
								<th>R/H</th>
							</tr>
						</thead>
						<tbody>
							<tr>
								<td style="font-weight: bold; background-color: #aebce0;">Total Last Running Hrs</td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[0].col1" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[0].col2" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[0].col3" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[0].col4" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[0].col5" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[0].col6" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[0].col7" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[0].col8" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[0].col9" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[0].col10" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[0].col11" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[0].col12" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[0].col13" readonly></td>
							</tr>
							<tr>
								<td style="font-weight: bold; background-color: #aebce0;">RH Steaming today</td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[1].col1" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[1].col2" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[1].col3" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[1].col4" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[1].col5" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[1].col6" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[1].col7" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[1].col8" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[1].col9" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[1].col10" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[1].col11" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[1].col12" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[1].col13" readonly></td>
							</tr>
							<tr>
								<td style="font-weight: bold; background-color: #aebce0;">RH Manoeuvering today</td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[2].col1" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[2].col2" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[2].col3" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[2].col4" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[2].col5" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[2].col6" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[2].col7" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[2].col8" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[2].col9" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[2].col10" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[2].col11" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[2].col12" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[2].col13" readonly></td>
							</tr>
							<tr>
								<td style="font-weight: bold; background-color: #aebce0;">TOTAL R/H at TODAY</td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[3].col1" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[3].col2" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[3].col3" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[3].col4" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[3].col5" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[3].col6" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[3].col7" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[3].col8" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[3].col9" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[3].col10" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[3].col11" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[3].col12" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.loadingTblData[3].col13" readonly></td>
							</tr>
						</tbody>
					</table>
				</div>

				<div class="table-container">
					<div class="section-header">RUNNING HOURS FOR AIR COMPRESSOR AND PURIFIER</div>
					<table class="table table-bordered">
						<thead>
							<tr>
								<th rowspan="2"></th>
								<th colspan="4">Air compressor</th>
								<th colspan="4">HFO purifier</th>
								<th colspan="2">ME LO Purif</th>
								<th colspan="2">AE LO Purif</th>
								<th>DO Purif</th>
							</tr>
							<tr>
								<th>No. 1</th><th>No. 2</th><th>No. 3</th><th>No. 4 (Serv)</th>
								<th>No. 1</th><th>No. 2</th><th>No. 3</th><th>No. 4</th>
								<th>No. 1</th><th>No. 2</th>
								<th>No. 1</th><th>No. 2</th>
								<th>No. 1</th>
							</tr>
						</thead>
						<tbody>
							<tr>
								<td style="font-weight: bold; background-color: #aebce0;">Purifier 1 Running Hrs</td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.purifierTblData[0].col1" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.purifierTblData[0].col2" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.purifierTblData[0].col3" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.purifierTblData[0].col4" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.purifierTblData[0].col5" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.purifierTblData[0].col6" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.purifierTblData[0].col7" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.purifierTblData[0].col8" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.purifierTblData[0].col9" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.purifierTblData[0].col10" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.purifierTblData[0].col11" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.purifierTblData[0].col12" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.purifierTblData[0].col13" readonly></td>
							</tr>
							<tr>
								<td style="font-weight: bold; background-color: #aebce0;">Purifier 2 Running Hrs</td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.purifierTblData[1].col1" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.purifierTblData[1].col2" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.purifierTblData[1].col3" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.purifierTblData[1].col4" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.purifierTblData[1].col5" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.purifierTblData[1].col6" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.purifierTblData[1].col7" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.purifierTblData[1].col8" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.purifierTblData[1].col9" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.purifierTblData[1].col10" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.purifierTblData[1].col11" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.purifierTblData[1].col12" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.purifierTblData[1].col13" readonly></td>
							</tr>
							<tr>
								<td style="font-weight: bold; background-color: #aebce0;">Total Running Hrs</td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.purifierTblData[2].col1" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.purifierTblData[2].col2" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.purifierTblData[2].col3" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.purifierTblData[2].col4" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.purifierTblData[2].col5" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.purifierTblData[2].col6" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.purifierTblData[2].col7" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.purifierTblData[2].col8" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.purifierTblData[2].col9" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.purifierTblData[2].col10" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.purifierTblData[2].col11" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.purifierTblData[2].col12" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.purifierTblData[2].col13" readonly></td>
							</tr>
						</tbody>
					</table>
				</div>

				<div class="table-container">
					<div class="section-header">RECORD OF CONSUMPTION</div>
					<table class="table table-bordered">
						<thead>
							<tr>
								<th>1200-1200</th>
								<th>Last R.O.B</th>
								<th>Consum</th>
								<th>Produced / Received</th>
								<th>Current (R.O.B)</th>
								<th>M.E</th>
								<th>AE #1</th>
								<th>AE #2</th>
								<th>AE #3</th>
								<th>AE #4</th>
								<th>BOILER</th>
							</tr>
						</thead>
						<tbody>
							<tr>
								<td style="font-weight: bold; background-color: #aebce0;">Fresh Water (MT)</td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[0].col1" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[0].col2" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[0].col3" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[0].col4" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[0].col5" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[0].col6" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[0].col7" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[0].col8" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[0].col9" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[0].col10" readonly></td>
							</tr>
							<tr>
								<td style="font-weight: bold; background-color: #aebce0;">Total Fuel oil</td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[1].col1" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[1].col2" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[1].col3" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[1].col4" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[1].col5" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[1].col6" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[1].col7" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[1].col8" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[1].col9" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[1].col10" readonly></td>
							</tr>
							<tr>
								<td style="font-weight: bold; background-color: #aebce0;">Total Diesel Oil (MT)</td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[2].col1" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[2].col2" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[2].col3" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[2].col4" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[2].col5" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[2].col6" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[2].col7" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[2].col8" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[2].col9" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[2].col10" readonly></td>
							</tr>
							<tr>
								<td style="font-weight: bold; background-color: #aebce0;">M/E Lub Oil (Ltr) - System</td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[3].col1" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[3].col2" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[3].col3" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[3].col4" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[3].col5" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[3].col6" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[3].col7" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[3].col8" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[3].col9" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[3].col10" readonly></td>
							</tr>
							<tr>
								<td style="font-weight: bold; background-color: #aebce0;">M/E CYL Oil (Ltr)</td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[4].col1" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[4].col2" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[4].col3" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[4].col4" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[4].col5" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[4].col6" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[4].col7" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[4].col8" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[4].col9" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[4].col10" readonly></td>
							</tr>
							<tr>
								<td style="font-weight: bold; background-color: #aebce0;">A/E Lub Oil (Ltr)</td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[5].col1" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[5].col2" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[5].col3" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[5].col4" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[5].col5" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[5].col6" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[5].col7" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[5].col8" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[5].col9" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[5].col10" readonly></td>
							</tr>
							<tr>
								<td style="font-weight: bold; background-color: #aebce0;">Gear Oil (Ltr)</td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[6].col1" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[6].col2" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[6].col3" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[6].col4" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[6].col5" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[6].col6" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[6].col7" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[6].col8" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[6].col9" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[6].col10" readonly></td>
							</tr>
							<tr>
								<td style="font-weight: bold; background-color: #aebce0;">Hyd Oil (Ltr)</td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[7].col1" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[7].col2" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[7].col3" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[7].col4" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[7].col5" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[7].col6" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[7].col7" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[7].col8" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[7].col9" readonly></td>
								<td><input type="text" class="form-control input-sm" ng-model="reportData.consumptionTblData[7].col10" readonly></td>
							</tr>
						</tbody>
					</table>
				</div>
				<div class="form-actions" style="margin-top: 15px;">
					<button class="btn btn-danger" type="button" ng-click="cancel();">
						<i class="fa fa-close"></i> Cancel
					</button>
				</div>
			</div>
		</div>
	</div>

	<script src="https://ajax.googleapis.com/ajax/libs/angularjs/1.8.2/angular.min.js"></script>
	<script src="app.js"></script>
</body>
</html>