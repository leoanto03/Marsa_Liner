<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<security:authentication var="user" property="principal" />
<input type="hidden" id="userId" value="${user.userId}">
<input type="hidden" id="userName" value="${user.username}">
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<style>
.tableFixed {
	overflow-y: scroll;
	table-layout: fixed;
	width: auto;
	height: 700px;
}

#mySpan {
	writing-mode: vertical-lr;
	transform: rotate(180deg);
}

.width_17 {
	width: 19% !important;
}

.custom-color-1 .table-striped>tbody>tr>td {
	border: 1px solid rgba(8, 8, 8, 0.15);
	border-bottom: none;
	color: #1a1a1a;
}

.table>tbody>tr>td, .table>tfoot>tr>td {
	padding: 4px 10px;
	font-size: 12px;
}

.table>thead>tr>th {
	padding: 0px 10px 0px 10px;
	font-size: 12px;
}

.icon-autoscroll-disabled {
	/*   display: inline-block; */
	background-color: rgba(255, 0, 0, 0.57) !important;
}

.strike {
	text-decoration: line-through;
}

.bold {
	font-weight: bold;
}

.red {
	color: red;
}

.has-error {
	color: red;
	background-color: yellow;
}

.orange {
	color: orange;
}

.sticky-col {
	position: sticky;
	position: -webkit-sticky;
	background-color: white;
}

.first-col {
	width: 100px;
	min-width: 100px;
	max-width: 150px;
	left: 0px;
}

.sec-col {
	width: 100px;
	min-width: 100px;
	max-width: 100px;
	left: 85px;
}

.third-col {
	width: 100px;
	min-width: 100px;
	max-width: 100px;
	left: 170px;
}

.fourth-col {
	width: 100px;
	min-width: 100px;
	max-width: 100px;
	left: 255px;
}

.fifth-col {
	width: 100px;
	min-width: 100px;
	max-width: 100px;
	left: 340px;
}

.sixth-col {
	width: 100px;
	min-width: 100px;
	max-width: 100px;
	left: 425px;
}

.barchart_container {
	box-shadow: 0 4px 8px 0 rgba(0, 0, 0, 0.2);
	transition: 0.3s;
	width: 100%;
	border-radius: 9px;
}

.barchart_container:hover {
	box-shadow: 0 10px 16px 0 rgba(0, 0, 0, 0.2);
}

.highcharts-figure, .highcharts-data-table table {
	min-width: 310px;
	max-width: 800px;
	margin: 1em auto;
}

#container {
	height: 400px;
}

.highcharts-data-table table {
	font-family: Verdana, sans-serif;
	border-collapse: collapse;
	border: 1px solid #ebebeb;
	margin: 10px auto;
	text-align: center;
	width: 100%;
	max-width: 500px;
}

.highcharts-data-table caption {
	padding: 1em 0;
	font-size: 1.2em;
	color: #555;
}

.highcharts-data-table th {
	font-weight: 600;
	padding: 0.5em;
}

.highcharts-data-table td, .highcharts-data-table th,
	.highcharts-data-table caption {
	padding: 0.5em;
}

.highcharts-data-table thead tr, .highcharts-data-table tr:nth-child(even)
	{
	background: #f8f8f8;
}

.highcharts-data-table tr:hover {
	background: #f1f7ff;
}

.highcharts-description {
	margin: 0.3rem 10px;
}

.highcharts-figure, .highcharts-data-table table {
	min-width: 320px;
	max-width: 800px;
	margin: 1em auto;
}

.highcharts-data-table table {
	font-family: Verdana, sans-serif;
	border-collapse: collapse;
	border: 1px solid #ebebeb;
	margin: 10px auto;
	text-align: center;
	width: 100%;
	max-width: 500px;
}

.highcharts-data-table caption {
	padding: 1em 0;
	font-size: 1.2em;
	color: #555;
}

.highcharts-data-table th {
	font-weight: 600;
	padding: 0.5em;
}

.highcharts-data-table td, .highcharts-data-table th,
	.highcharts-data-table caption {
	padding: 0.5em;
}

.highcharts-data-table thead tr, .highcharts-data-table tr:nth-child(even)
	{
	background: #f8f8f8;
}

.highcharts-data-table tr:hover {
	background: #f1f7ff;
}

.highcharts-description {
	margin: 0.3rem 10px;
}
</style>
<div class="breadcrumb-wrapper ng-scope">
	<div class="panel panel-default panel-default-list"
		st-persist="itSupportTable" st-table="displayedCollection"
		st-safe-src="rowCollection">

		<div class="wrapper-md">
			<div class="panel panel-default panel-default-form ">
				<div class="panel panel-default panel-default-form ">
					<%@include file="/views/layout/panel-header-form.jsp"%>
					<div class="panel-body">
						<div name="reStowStatsForm" method="post" class="form-horizontal"
							novalidate>

							<div class="col-sm-12 col-md-12 col-lg-12"
								style="margin-bottom: 0px; padding-top: 1%;">

								<div class="col-sm-2 col-md-2 col-lg-2"
									style="text-align: center; margin-left: 7%;">
									<h2
										style="margin-top: 5px; font-weight: 500; color: black; text-align: center; font-size: 35px;"
										class="ng-binding">{{reStowstats.opencnt}}</h2>
									<!--ng-click="countPopup('Opened',reStowstats.opencnt,reStowstats.year,reStowstats.month)" -->
									<h2
										style="margin: 0px; margin-top: 8px; font-weight: 300; color: black; text-align: center; font-size: 18px;">Not
										Yet Approved / Rejected</h2>
								</div>

								<div class="col-sm-2 col-md-2 col-lg-2"
									style="text-align: center;">
									<h2
										style="margin-top: 5px; font-weight: 500; color: #019117; text-align: center; font-size: 35px;"
										class="ng-binding">{{reStowstats.aprcnt}}</h2>
									<!-- ng-click="countPopup('Approved',reStowstats.aprcnt,reStowstats.year,reStowstats.month)" -->
									<h2
										style="margin: 0px; margin-top: 8px; font-weight: 300; color: black; text-align: center; font-size: 18px;">HOD
										Approved</h2>
								</div>

								<div class="col-sm-2 col-md-2 col-lg-2"
									style="text-align: center;">
									<!-- <h2
										style="margin-top: 5px; font-weight: 500; color: #fb0505; text-align: center; font-size: 35px;"
										class="ng-binding">{{reStowstats.rejcnt}}</h2>
									ng-click="countPopup('Rejected',reStowstats.rejcnt,reStowstats.year,reStowstats.month)"
									<h2
										style="margin: 0px; margin-top: 8px; font-weight: 300; color: black; text-align: center; font-size: 18px;">HOD
										Rejected</h2> -->
								</div>

								<div
									style="border-left: 1px solid #bebebe; height: 100px; position: absolute; left: 50%; top: 15px;"></div>

								<div class="col-sm-1 col-md-1 col-lg-1"
									style="font-size: 17px; margin-top: 14px; font-weight: bold; margin-left: -7%; color: orangered;">
									<span id="mySpan" style="margin-top: 0px;"> Statistics </span>
								</div>

								<div class="col-sm-1 col-md-1 col-lg-1"
									style="text-align: center; margin-left: 6%;">
									<h2
										style="margin-top: 27px; font-weight: 500; color: #0ca918; text-align: center; font-size: 22px;"
										class="ng-binding">
										<i class="fa fa-clock-o" aria-hidden="true"></i>
										{{reStowstats.tot}}
									</h2>
									<!-- ng-click="countPopup('ALL',reStowstats.tot,reStowstats.year,reStowstats.month)" -->
									<h2
										style="margin: 0px; margin-top: 8px; font-weight: bold; color: #0ca918; text-align: center; font-size: 12px;">
										Total Re-Stow Entry Count</h2>
								</div>

								<div class="col-sm-2 col-md-2 col-lg-2"
									style="text-align: center; margin-left: 4%;">
									<h2
										style="margin-top: 5px; font-weight: 500; color: #019117; text-align: center; font-size: 35px;"
										class="ng-binding">{{formatUSD(reStowstats.apramt)}}</h2>
									<!-- ng-click="countPopup('Approved',reStowstats.aprcnt,reStowstats.year,reStowstats.month)" -->
									<h2
										style="margin: 0px; margin-top: 8px; font-weight: 300; color: black; text-align: center; font-size: 18px;">HOD
										Total Approved Amount(USD)</h2>
								</div>

								<!-- <div class="col-sm-2 col-md-2 col-lg-2"
									style="text-align: center;">
									<h2
										style="margin-top: 5px; font-weight: 500; color: #fb0505; text-align: center; font-size: 35px;"
										class="ng-binding">{{formatUSD(reStowstats.rejamt)}}</h2>
									ng-click="countPopup('Rejected',reStowstats.rejcnt,reStowstats.year,reStowstats.month)"
									<h2
										style="margin: 0px; margin-top: 8px; font-weight: 300; color: black; text-align: center; font-size: 18px;">HOD
										Total Rejected Amount(USD)</h2>
								</div> -->

								<!-- <div class="col-sm-2 col-md-2 col-lg-2"
									style="text-align: center;">
									<h2
										style="margin-top: 5px; font-weight: 500; color: black; text-align: center; font-size: 35px;"
										class="ng-binding">{{formatUSD(reStowstats.openamt)}}</h2>
									ng-click="countPopup('Rejected',reStowstats.rejcnt,reStowstats.year,reStowstats.month)"
									<h2
										style="margin: 0px; margin-top: 8px; font-weight: 300; color: black; text-align: center; font-size: 18px;">HOD
										Total Not Yet Approved / Rejected Amount(USD)</h2>
								</div>
								
								<div class="col-sm-2 col-md-2 col-lg-2"
									style="text-align: center;">
									<h2
										style="margin-top: 5px; font-weight: 500; color: #019117; text-align: center; font-size: 35px;"
										class="ng-binding">{{formatUSD(reStowstats.tolamt)}}</h2>
									ng-click="countPopup('Rejected',reStowstats.rejcnt,reStowstats.year,reStowstats.month)"
									<h2
										style="margin: 0px; margin-top: 8px; font-weight: 300; color: black; text-align: center; font-size: 18px;">
										Total Amount (USD)</h2>
								</div> -->

							</div>

							<div class="col-sm-12 col-md-12 col-lg-12"
								style="margin-bottom: 35px; padding-top: 1%;">

								<div class="col-sm-2 col-md-2 col-lg-2"
									style="text-align: center; margin-left: 7%;">
									<h2
										style="margin-top: 5px; font-weight: 500; color: black; text-align: center; font-size: 35px;"
										class="ng-binding">{{formatUSD(reStowstats.openamt)}}</h2>
									<!--ng-click="countPopup('Rejected',reStowstats.rejcnt,reStowstats.year,reStowstats.month)" -->
									<h2
										style="margin: 0px; margin-top: 8px; font-weight: 300; color: black; text-align: center; font-size: 18px;">HOD
										Total Not Yet Approved / Rejected Amount(USD)</h2>
								</div>

								<div class="col-sm-2 col-md-2 col-lg-2"
									style="text-align: center;">
									<h2
										style="margin-top: 5px; font-weight: 500; color: #019117; text-align: center; font-size: 35px;"
										class="ng-binding">{{formatUSD(reStowstats.tolamt)}}</h2>
									<!--ng-click="countPopup('Rejected',reStowstats.rejcnt,reStowstats.year,reStowstats.month)" -->
									<h2
										style="margin: 0px; margin-top: 8px; font-weight: 300; color: black; text-align: center; font-size: 18px;">
										Total Amount (USD)</h2>
								</div>

								<div class="col-sm-2 col-md-2 col-lg-2"
									style="text-align: center;"></div>

								<div
									style="border-left: 1px solid #bebebe; height: 100px; position: absolute; left: 50%; top: 15px;"></div>


								<div class="col-sm-2 col-md-2 col-lg-2"
									style="text-align: center; margin-left: -5%;">
									<h2
										style="margin-top: 5px; font-weight: 500; color: #019117; text-align: center; font-size: 35px;"
										class="ng-binding">{{formatUSD(reStowstats.cmOptolamt)}}</h2>
									<!--ng-click="countPopup('Rejected',reStowstats.rejcnt,reStowstats.year,reStowstats.month)" -->
									<h2
										style="margin: 0px; margin-top: 8px; font-weight: 300; color: black; text-align: center; font-size: 18px;">Commercial
										Optimization Total Approved Amount (USD)</h2>
								</div>

								<div class="col-sm-2 col-md-2 col-lg-2"
									style="text-align: center;">
									<h2
										style="margin-top: 5px; font-weight: 500; color: #019117; text-align: center; font-size: 35px;"
										class="ng-binding">{{formatUSD(reStowstats.sttolamt)}}</h2>
									<!--ng-click="countPopup('Rejected',reStowstats.rejcnt,reStowstats.year,reStowstats.month)" -->
									<h2
										style="margin: 0px; margin-top: 8px; font-weight: 300; color: black; text-align: center; font-size: 18px;">Stability
										requirement Total Approved Amount (USD)</h2>
								</div>


								<div class="col-sm-2 col-md-2 col-lg-2"
									style="text-align: center; margin-left: -2%;">
									<h2
										style="margin-top: 5px; font-weight: 500; color: #019117; text-align: center; font-size: 35px;"
										class="ng-binding">{{formatUSD(reStowstats.planOttolamt)}}</h2>
									<!--ng-click="countPopup('Rejected',reStowstats.rejcnt,reStowstats.year,reStowstats.month)" -->
									<h2
										style="margin: 0px; margin-top: 8px; font-weight: 300; color: black; text-align: center; font-size: 18px;">Planner
										mistake / Others Total Approved Amount (USD)</h2>
								</div>
							</div>

							<!-- /row -->
							<div class="panel-body">
								<div class=" col-md-12" style="border: 1px; margin-left: 2%;">

									<div class="col-md-3">
										<label class="col-md-2 control-label"> Year </label>

										<div class="col-md-4">
											<selectivity list="yearList" property="reStowstats.year"
												ng-model="reStowstats.year" id="year" name="year"
												validation="required" friendly-name="year"
												form-name="reStowStatsForm"></selectivity>
										</div>
									</div>

									<div class="col-md-3">
										<label class="col-md-2 control-label"> Month </label>

										<div class="col-md-7">

											<select id="txtmonth" multiple="multiple"
												name="multiselect[]" ng-model="reStowstats.monthobj"
												ng-options="option.id as option.text for option in monthList"
												data-dropdownmultiselect>
												<option data-ng-repeat="option in monthList"
													value="{{getOptionId(option)}}"
													ng-selected="isOptionSelected(option)"
													data-ng-bind-template="{{option.text}}"></option>
											</select>
										</div>
									</div>

									<div class="col-md-3">
										<label class="col-md-5 control-label">Sector</label>
										<div class="col-md-7">
											<selectivity list="sectorList"
												property="reStowstats.sectorCode" id="sector_code"
												ng-model="reStowstats.sectorCode"></selectivity>
										</div>
									</div>

									<div class="col-md-3">
										<label class="col-md-4 control-label">Port</label>
										<div class="col-md-6">
											<!-- <selectivity list="portList" property="searchObj.port" id="port" name="port" data-ng-model="searchObj.port"></selectivity> -->
											<select ng-model="reStowstats.portCode" multiple="multiple"
												id="portListDropdown" name="portList"
												ng-options="option.id as option.text for option in portList">
											</select>
										</div>
									</div>

									<div class=" col-md-6" style="margin-left: 45%;">
										<button class="btn btn-success" type="button"
											ng-click="search()">
											<i class="fa fa-search"></i> Search
										</button>

										<button class="btn btn-info" type="button"
											class="btn btn-success" tooltip="Reset"
											ng-click="resetButton()">
											<i class="fa fa-undo"></i> Reset
										</button>
									</div>
								</div>
							</div>
							<div class="row">

								<div class="col-sm-12 col-md-12 col-lg-12"
									style="margin-bottom: 35px;">

									<div class="col-md-6" style="padding-top: 13px;">

										<figure class="highcharts-figurePie">
											<div class="barchart_container">
												<div id="container_pie"></div>
											</div>
										</figure>
									</div>

									<div class="col-md-6" style="padding-top: 13px;">

										<figure class="highcharts-figurePie">
											<div class="barchart_container">
												<div id="containerGraph"></div>
											</div>
										</figure>
									</div>

									<div class="col-md-6" style="padding-top: 13px;">

										<figure class="highcharts-figurePie">
											<div class="barchart_container">
												<div id="barchartcontainer"></div>
											</div>
										</figure>

									</div>

									<div class="col-md-6" style="padding-top: 13px;">

										<figure class="highcharts-figurePie">
											<div class="barchart_container">
												<div id="worstPerformersPortWise"></div>
											</div>
										</figure>

									</div>


								</div>
							</div>

						</div>
					</div>
				</div>
			</div>
		</div>
	</div>
</div>