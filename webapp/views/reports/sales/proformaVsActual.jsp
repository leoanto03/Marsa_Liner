<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style>
#loadButton {
	/*  position: absolute;
		    bottom: 13px;
		    left: 472px; */
	box-shadow: 0px 2px 3px #000000b8;
	font-weight: 600;
	/* font-size: 14px; */
	padding: 3px;
	background-color: #fbbc05;
	border: 1px solid #fbbc05;
	border-radius: 4px;
	cursor: pointer;
}

#dischargeButton {
	/* position: absolute;
		    bottom: 13px;
		    left: 307px; */
	font-weight: 600;
	box-shadow: 0px 2px 3px #000000b8;
	padding: 3px;
	background-color: #34A853;
	border: 1px solid #34A853;
	border-radius: 4px;
	cursor: pointer;
}

#prodButton {
	/* position: absolute;
		    bottom: 13px;
		    left: 100px; */
	font-weight: 600;
	box-shadow: 0px 2px 3px #000000b8;
	padding: 3px;
	background-color: #4285F4;
	border: 1px solid #4285F4;
	border-radius: 4px;
	cursor: pointer;
}

#mphButton {
	/*  position: absolute;
		    bottom: 13px;
		    left: 605px; */
	font-weight: 600;
	box-shadow: 0px 2px 3px #000000b8;
	padding: 3px;
	background-color: #c64bf1;
	border: 1px solid #c64bf1;
	border-radius: 4px;
	cursor: pointer;
}

#backButton {
	position: absolute;
	bottom: 13px;
	right: 50px;
	font-weight: 600;
	padding: 5px 30px;
	background-color: #ff3d3d;
	border: 1px solid #ff3d3d;
	border-radius: 4px;
	color: white;
	cursor: pointer;
}

#mphbackButton {
	position: absolute;
	bottom: 13px;
	right: 50px;
	font-weight: 600;
	padding: 5px 30px;
	background-color: #ff3d3d;
	border: 1px solid #ff3d3d;
	border-radius: 4px;
	color: white;
	cursor: pointer;
}

#dischargebackButton {
	position: absolute;
	bottom: 13px;
	right: 50px;
	font-weight: 600;
	padding: 5px 30px;
	background-color: #ff3d3d;
	border: 1px solid #ff3d3d;
	border-radius: 4px;
	color: white;
	cursor: pointer;
}

#prodbackButton {
	position: absolute;
	bottom: 13px;
	right: 50px;
	font-weight: 600;
	padding: 5px 30px;
	background-color: #ff3d3d;
	border: 1px solid #ff3d3d;
	border-radius: 4px;
	color: white;
	cursor: pointer;
}

/* Consolidate */
#ConsolidateloadButton {
	box-shadow: 0px 2px 3px #000000b8;
	font-weight: 600;
	padding: 3px;
	background-color: #fbbc05;
	border: 1px solid #fbbc05;
	border-radius: 4px;
	cursor: pointer;
}

#ConsolidatedischargeButton {
	font-weight: 600;
	box-shadow: 0px 2px 3px #000000b8;
	padding: 3px;
	background-color: #34A853;
	border: 1px solid #34A853;
	border-radius: 4px;
	cursor: pointer;
}

#ConsolidateprodButton {
	font-weight: 600;
	box-shadow: 0px 2px 3px #000000b8;
	padding: 3px;
	background-color: #4285F4;
	border: 1px solid #4285F4;
	border-radius: 4px;
	cursor: pointer;
}

#ConsolidatemphButton {
	font-weight: 600;
	box-shadow: 0px 2px 3px #000000b8;
	padding: 3px;
	background-color: #c64bf1;
	border: 1px solid #c64bf1;
	border-radius: 4px;
	cursor: pointer;
}

#ConsolidateTeusButton {
	font-weight: 600;
	box-shadow: 0px 2px 3px #000000b8;
	padding: 3px;
	background-color: #4bf1e2;
	border: 1px solid #4bf1e2;
	border-radius: 4px;
	cursor: pointer;
}

#tuesButton {
	font-weight: 600;
	box-shadow: 0px 2px 3px #000000b8;
	padding: 3px;
	background-color: #4bf1e2;
	border: 1px solid #4bf1e2;
	border-radius: 4px;
	cursor: pointer;
}

#tonnageButton {
	font-weight: 600;
	box-shadow: 0px 2px 3px #000000b8;
	padding: 3px;
	background-color: #777;
	border: 1px solid #777;
	border-radius: 4px;
	cursor: pointer;
}

#tonButton {
	font-weight: 600;
	box-shadow: 0px 2px 3px #000000b8;
	padding: 3px;
	background-color: #777;
	border: 1px solid #777;
	border-radius: 4px;
	cursor: pointer;
}

#ConsolidatebackButton {
	position: absolute;
	bottom: 13px;
	right: 50px;
	font-weight: 600;
	padding: 5px 30px;
	background-color: #ff3d3d;
	border: 1px solid #ff3d3d;
	border-radius: 4px;
	color: white;
	cursor: pointer;
}

#ConsolidatemphbackButton {
	position: absolute;
	bottom: 13px;
	right: 50px;
	font-weight: 600;
	padding: 5px 30px;
	background-color: #ff3d3d;
	border: 1px solid #ff3d3d;
	border-radius: 4px;
	color: white;
	cursor: pointer;
}

#ConsolidatedischargebackButton {
	position: absolute;
	bottom: 13px;
	right: 50px;
	font-weight: 600;
	padding: 5px 30px;
	background-color: #ff3d3d;
	border: 1px solid #ff3d3d;
	border-radius: 4px;
	color: white;
	cursor: pointer;
}

#ConsolidateprodbackButton {
	position: absolute;
	bottom: 13px;
	right: 50px;
	font-weight: 600;
	padding: 5px 30px;
	background-color: #ff3d3d;
	border: 1px solid #ff3d3d;
	border-radius: 4px;
	color: white;
	cursor: pointer;
}

#ConsolidateTeusbackButton {
	position: absolute;
	bottom: 13px;
	right: 50px;
	font-weight: 600;
	padding: 5px 30px;
	background-color: #ff3d3d;
	border: 1px solid #ff3d3d;
	border-radius: 4px;
	color: white;
	cursor: pointer;
}

#tuesBackButton {
	position: absolute;
	bottom: 13px;
	right: 50px;
	font-weight: 600;
	padding: 5px 30px;
	background-color: #ff3d3d;
	border: 1px solid #ff3d3d;
	border-radius: 4px;
	color: white;
	cursor: pointer;
}

#tonnageBackButton {
	position: absolute;
	bottom: 13px;
	right: 50px;
	font-weight: 600;
	padding: 5px 30px;
	background-color: #ff3d3d;
	border: 1px solid #ff3d3d;
	border-radius: 4px;
	color: white;
	cursor: pointer;
}

#tonBackButton {
	position: absolute;
	bottom: 13px;
	right: 50px;
	font-weight: 600;
	padding: 5px 30px;
	background-color: #ff3d3d;
	border: 1px solid #ff3d3d;
	border-radius: 4px;
	color: white;
	cursor: pointer;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Operations</a></li>
				<li><a>Vessel Report</a></li>
				<li><a>Proforma VS Actual Speed</a></li>

			</ol>
		</div>
		<div class="panel panel-default panel-default-list"
			st-table="displayedCollection" st-safe-src="rowCollection">

			<div class="panel-body">
				<form class="form-horizontal" name="porformaActualfForm" novalidate
					method="POST">
					<div class="row">
						<div class="col-sm-12">
							<fieldset>
								<div class="col-md-3">
									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-5">From
											Date </label>
										<div class="col-md-7">
											<ng-bs3-datepicker data-ng-model="vesselPerf.fromDate"
												id="txtfromDate" name="Date" />
										</div>
									</div>
								</div>
								<div class="col-md-3">
									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-5">To
											Date </label>
										<div class="col-md-7">
											<ng-bs3-datepicker data-ng-model="vesselPerf.toDate"
												id="txttoDate" name="Date" />
										</div>


									</div>
								</div>
								<div class="col-md-3">
									<div class="form-group">
										<label class="col-md-5 control-label"> Sector </label>
										<div class="col-md-7">
											<selectivity list="serviceList" property="vesselPerf.sector"
												id="sectorId" name="sectorName" ng-model="vesselPerf.sector"></selectivity>
										</div>
									</div>
								</div>
								<div class="col-md-3">
									<div class="form-group">
										<label class="col-md-5 control-label"> Vessel </label>
										<div class="col-md-6">
											<selectivity list="vesselList"
												property="vesselPerf.vesselCode" id="vesselCode"
												name="vesselCode" ng-model="vesselPerf.vesselCode"
												friendly-name="vesselCode" form-name="porformaActualfForm"></selectivity>
										</div>
									</div>
								</div>

								<br> <br> <br>


							</fieldset>
						</div>

						<div class="col-sm-12">
							<fieldset>
								<div class="col-md-3">
									<div class="form-group">
										<label class="col-md-5 control-label"> Voyage </label>
										<div class="col-md-6">
											<select ng-model="vesselPerf.voyageCodes" multiple="multiple"
												id="sector_id" name="sector_id"
												ng-options="option.id as option.text for option in voaygeList">
											</select>
										</div>
									</div>
								</div>
								<div class="col-md-3">
									<div class="form-group">
										<label class="col-md-5 control-label"> Port Pair </label>
										<div class="col-md-7">
											<selectivity list="portPairList"
												property="vesselPerf.portPair" id="portPiar" name="portPiar"
												ng-model="vesselPerf.portPair"></selectivity>
										</div>
									</div>
								</div>
								<br> <br> <br>


								<div class="col-md-12"
									style="display: flex; justify-content: center;">
									<div class="col-md-6">
										<figure class="highcharts-figure">
											<div id="container"
												style="box-shadow: rgb(0 0 0/ 44%) 0px 0px 10px; border-radius: 15px; padding: 8px 0px 0px 0px;"></div>

										</figure>
									</div>
								</div>
								<!-- <div class="col-md-12"
									style="display: flex; justify-content: center;">
									<div class="col-md-6">
										<figure class="highcharts-figure">
											<div id="container"
												style="box-shadow: rgb(0 0 0/ 44%) 0px 0px 10px; border-radius: 15px; padding: 8px 0px 0px 0px;"></div>

										</figure>
									</div>
								</div> -->

							</fieldset>
						</div>
					</div>
					<br>
					<div class="form-actions">
						<div class="row">
							<div class="col-md-12">
								<div class="btn btn-success"
									style="background: #2386d6; border-color: #2386d6;"
									data-ng-click="chartfunction()">
									<i class="fa fa-line-chart"></i>Proforma VS Actual Chart
								</div>

								<div class="btn btn-success" data-ng-click="reset()"
									type="button">
									<i class="fa fa-refresh"></i> Refresh
								</div>
								<button id="exportXl" class="btn btn-primary"
									data-ng-click="exportfile()" type="button">
									<i class="fa fa-print"></i> Export
								</button>
								<a ng-hide=true id="Exportatt"
										href="filePath/SpeedProfvsActual.xls"
										download="SpeedProfvsActual.xls"></a>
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



