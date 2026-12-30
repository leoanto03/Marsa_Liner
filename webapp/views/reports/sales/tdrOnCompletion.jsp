<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="wrapper-md">
			<div class="panel panel-default panel-default-form">
				<%@include file="/views/layout/panel-header-form.jsp"%>
				<div class="panel-body">
					<form name="sailingsReportForm" class="form-horizontal">
						<div class="row">
							<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>



									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-5">From
											Date <span style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<ng-bs3-datepicker data-ng-model="weeklybill.fromDate"
												id="txtfromDate" name="Date" />
										</div>
									</div>

									<div class="form-group">
										<label class="col-md-5 control-label"> Sector </label>
										<div class="col-md-7">
											<selectivity list="serviceList" property="weeklybill.sector"
												id="portCode" name="portCode" ng-model="weeklybill.sector"></selectivity>
										</div>
									</div>


								</fieldset>
							</div>

							<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-5">To
											Date<span style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<ng-bs3-datepicker data-ng-model="weeklybill.toDate"
												id="txttoDate" name="Date" />
										</div>


									</div>

									<div class="form-group " style="text-align: center;">
										<div class="col-md-5">
											<label> <input type="radio"
												data-ng-model="weeklybill.portOption"
												ng-click="showPortField('port')" name="portType"
												value="port"> Port
											</label>
										</div>
										<div class="col-md-5">
											<label> <input type="radio"
												data-ng-model="weeklybill.portOption"
												ng-click="showPortField('portISO')" name="portType"
												value="portISO"> Port ISO
											</label>
										</div>
									</div>
									<div class="form-group " ng-if="portflag">
										<label class="col-md-5 control-label">Port</label>
										<div class="col-md-7">
											<selectivity list="portList" property="weeklybill.port"
												id="portCode" name="portCode" ng-model="weeklybill.port"></selectivity>

										</div>
									</div>
									<div class="form-group " ng-if="portISOflag">
										<label class="col-md-5 control-label">Port ISO</label>
										<div class="col-md-7">
											<selectivity list="portISOList" property="weeklybill.port"
												id="portCode" name="portCode" ng-model="weeklybill.port"></selectivity>

										</div>

									</div>


								</fieldset>
							</div>

							<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label"> Vessel Type </label>
										<div class="col-md-7">
											<selectivity list="typeList" property="weeklybill.vesselType"
												id="vesselType" name="vesselType"
												ng-model="weeklybill.vesselType"></selectivity>
										</div>
									</div>


								</fieldset>
							</div>
						</div>
						<!-- Form Action -->
						<div class="form-actions">
							<div class="row">
								<div class="col-md-12 ">
									<button class="btn btn-success" ng-click="onFilter(weeklybill)">
										<i class="fa fa-search"></i>View Chart
									</button>
									<button style="background: #264898; border: 1px solid #264898;"
										class="btn btn-success"
										ng-click="tdrWorstPerformer(weeklybill)">
										<i class="fa fa-bar-chart"></i>TDR Worst Performers Chart
									</button>
									<button style="background: #98265b; border: 1px solid #98265b;"
										class="btn btn-success"
										ng-click="tdrWorstPerformerPortWise(weeklybill)">
										<i class="fa fa-bar-chart"></i>TDR Worst Performers Port Wise
									</button>
									<button style="background: #34495e; border: 1px solid #34495e;"
										class="btn btn-success"
										ng-click="tdrWorstPerformerUserWise(weeklybill)">
										<i class="fa fa-bar-chart"></i>TDR Worst Performers User Wise
									</button>
									<button style="background: #f5487f; border: 1px solid #f5487f;"
										class="btn btn-success"
										ng-click="tdrMonthWise(weeklybill)">
										<i class="fa fa-bar-chart"></i>TDR Month Wise
									</button>
									<button class="btn btn-info" type="reset"
										class="btn btn-success" ng-click="formreset()">
										<i class="fa fa-undo"></i>Reset
									</button>
									<button id="exportXl" class="btn btn-primary"
										data-ng-click="exportfile(weeklybill)" type="button">
										<i class="fa fa-print"></i> Export
									</button>
									<a ng-if="portflag" id="ExportAnalysisid"
										href="filePath/TDRonCompletionByPort.xls"
										download="TDRonCompletionByPort.xls"></a> <a
										ng-if="portISOflag" id="ExportAnalysisid"
										href="filePath/TDRonCompletionByPortISO.xls"
										download="TDRonCompletionByPortISO.xls"></a>
								</div>
							</div>
						</div>
						<br>


						<div class="col-md-12"
							style="display: flex; justify-content: center;">
							
							<!-- ********** Added Piechart here *************  -->
							<div class="col-md-6">
								<figure class="highcharts-figurePie highcharts-figure">
									<!-- <div class="barchart_container"> -->
									<div id="trdCompletionStats"
										style="box-shadow: rgb(0 0 0/ 44%) 0px 0px 10px; border-radius: 15px;"></div>

									<!-- </div> -->
								</figure>
								<div></div>
							</div>
							<!-- ********** End of logic for Piechart **************  -->
							
							<div class="col-md-6">
								<figure class="highcharts-figure">
									<div id="speedometer"
										style="box-shadow: rgb(0 0 0/ 44%) 0px 0px 10px; border-radius: 15px;"></div>
								</figure>
								<div></div>
							</div>
						</div>
						<div class="col-md-12"
							style="display: flex; justify-content: center;">
							<div class="col-md-6">
								<figure class="highcharts-figure">
									<div id="container"
										style="box-shadow: rgb(0 0 0/ 44%) 0px 0px 10px; border-radius: 15px;"></div>
								</figure>
								<div></div>
							</div>
						</div>
						<div class="col-md-12"
							style="display: flex; justify-content: center;">
							<div class="col-md-6">
								<figure class="highcharts-figure">
									<div id="tdrMonthWiseChart"
										style="box-shadow: rgb(0 0 0/ 44%) 0px 0px 10px; border-radius: 15px;"></div>
								</figure>
								<div></div>
							</div>
						</div>
					</form>
				</div>
				<!-- /panel-body -->
			</div>
			<!-- /panel-default -->
		</div>
	</div>
</div>