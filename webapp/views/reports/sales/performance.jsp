
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>MIS</a></li>
				<li><a>Operation</a></li>
				<li><a>Performance</a></li>
			</ol>
		</div>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">

			<ul class="nav nav-tabs" role="tablist">
				<li><a style="background-color: #cccc10;"
					ng-click="SetIFrame('bunkerconsumption')">BUNKER CONSUMPTION</a></li>
				<li><a style="background-color: #cc7110;"
					ng-click="SetIFrame('portstay')">PORT STAY </a></li>
				<li><a style="background-color: #cccc10;"
					ng-click="SetIFrame('berthstay')">BERTH STAY </a></li>
				<li><a style="background-color: #cc7110;"
					ng-click="SetIFrame('roundvoyagetime')">ROUND VOYAGE TIME </a></li>
				<li><a style="background-color: #cccc10;"
					ng-click="SetIFrame('numbMove')">NUMBER OF MOVES </a></li>
				<li><a style="background-color: #cc7110;"
					ng-click="SetIFrame('vesselspeed')">VESSEL SPEED </a></li>
				<li><a style="background-color: #cccc10;"
					ng-click="SetIFrame('berthProduct')">BERTH PRODUCTIVITY </a></li>
				<li><a style="background-color: #cc7110;"
					ng-click="SetIFrame('costteus')">COST OF TEUS</a></li>
			</ul>
			<div class="tab-content">
				<div role="tabpanel" class="{{tabclass}}"
					ng-show="tab == 'costteus'">
					<form name="salesReportcostofteusForm" class="form-horizontal"
						novalidate>
					<div class="page-header">
						<h4 class="text-center">
							<b>COST OF TEUS</b>
						</h4>
					</div>
					<div class="row book-widget-row">
						<div class="col-sm-12 col-md-3 col-lg-3">
							<fieldset>
								<div class="form-group ">
									<label class="col-md-5 control-label">YEAR</label>
									<div class="col-md-7">
										
											
											<selectivity list="yearList" property="costofvoyageYear"
												id="costofvoyageYear_id" name="costofvoyageYear_id"
												ng-model="costofvoyageYear" validation="required"
												friendly-name="YEAR" form-name="salesReportcostofteusForm"></selectivity>
									
									</div>
								</div>
								<div class="form-group ">
									<label class="col-md-5 control-label">VOYAGE</label>
									<div class="col-md-7">
										<selectivity list="voyageList" property="costofvoyageVoyage"
												id="costofvoyageVoyage_id" name="costofvoyageVoyage_id"
												ng-model="costofvoyageVoyage" validation="required"
												friendly-name="VOYAGE" form-name="salesReportcostofteusForm"></selectivity>
									
										
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12 col-md-3 col-lg-3">
								<button class="btn btn-success" type="button"
									ng-click="showcostofteus(salesReportcostofteusForm)">Show</button>
							</div>
					</div>
					<div class="row book-widget-row">
						<div class="col-sm-12 col-md-1 col-lg-1"></div>
						<div class="col-sm-12 col-md-10 col-lg-10">
							<div id="costofvoyageData"></div>
						</div>
						<div class="col-sm-12 col-md-1 col-lg-1"></div>
					</div>
					</form>
				</div>
				<div role="tabpanel" class="{{tabclass}}"
					ng-show="tab == 'berthProduct'">
					<form name="salesReportberthProductForm" class="form-horizontal"
						novalidate>
					<div class="page-header">
						<h4 class="text-center">
							<b>BERTH PRODUCTIVITY</b>
						</h4>
					</div>
					<div class="row book-widget-row">
						<div class="col-sm-12 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group ">
									<label class="col-md-5 control-label">VESSEL</label>
									<div class="col-md-7">
														<selectivity list="vesselList" property="berthProvessel"
												id="berthProvessel_id" name="berthProvessel_id"
												ng-model="berthProvessel" validation="required"
												friendly-name="VESSEL" form-name="salesReportberthProductForm"></selectivity>
									
									
										
									</div>
								</div>
								<div class="form-group ">
									<label class="col-md-5 control-label">YEAR</label>
									<div class="col-md-7">
									<selectivity list="yearList" property="berthProYear"
												id="berthProYear_id" name="berthProYear_id"
												ng-model="berthProYear" validation="required"
												friendly-name="YEAR" form-name="salesReportberthProductForm"></selectivity>
									
										
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12 col-md-3 col-lg-3">
								<button class="btn btn-success" type="button"
									ng-click="showberthProduct(salesReportberthProductForm)">Show</button>
							</div>
					</div>
					<div class="row book-widget-row">
						<div class="col-sm-12 col-md-1 col-lg-1"></div>
						<div class="col-sm-12 col-md-10 col-lg-10">
							<div id="berthProData"></div>
						</div>
						<div class="col-sm-12 col-md-1 col-lg-1"></div>
					</div>
					</form>
				</div>
				<div role="tabpanel" class="{{tabclass}}"
					ng-show="tab == 'vesselspeed'">
					<form name="salesReportvesselspeedForm" class="form-horizontal"
						novalidate>
					<div class="page-header">
						<h4 class="text-center">
							<b>VESSEL SPEED</b>
						</h4>
					</div>
					<div class="row book-widget-row">
						<div class="col-sm-12 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group ">
									<label class="col-md-5 control-label">YEAR</label>
									<div class="col-md-7">
									
												<selectivity list="yearList" property="vesslspeedYear"
												id="vesslspeedYear_id" name="vesslspeedYear_id"
												ng-model="vesslspeedYear" validation="required"
												friendly-name="YEAR" form-name="salesReportvesselspeedForm"></selectivity>
									
									
									</div>
								</div>
								<div class="form-group ">
									<label class="col-md-5 control-label">VESSEL</label>
									<div class="col-md-7">
														<selectivity list="vesselList" property="vesslspeedvessel"
												id="vesslspeedvessel_id" name="vesslspeedvessel_id"
												ng-model="vesslspeedvessel" validation="required"
												friendly-name="VESSEL" form-name="salesReportvesselspeedForm"></selectivity>
									
									
										
									</div>
								</div>
								<div class="form-group ">
									<label class="col-md-5 control-label">SECTOR</label>
									<div class="col-md-7">
									<selectivity list="sectorList" property="vesslspeedsector"
												id="vesslspeedsector_id" name="vesslspeedsector_id"
												ng-model="vesslspeedsector" validation="required"
												friendly-name="SECTOR" form-name="salesReportvesselspeedForm"></selectivity>
									
									
										
									
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12 col-md-3 col-lg-3">
								<button class="btn btn-success" type="button"
									ng-click="showvoyagespeed(salesReportvesselspeedForm)">Show</button>
							</div>
					</div>
					<div class="row book-widget-row">
						<div class="col-sm-12 col-md-1 col-lg-1"></div>
						<div class="col-sm-12 col-md-10 col-lg-10">
							<div id="voyagspeedData"></div>
						</div>
						<div class="col-sm-12 col-md-1 col-lg-1"></div>
					</div>
					</form>
				</div>
				<div role="tabpanel" class="{{tabclass}}"
					ng-show="tab == 'numbMove'">
					<form name="salesReportnoofmoveForm" class="form-horizontal"
						novalidate>
					<div class="page-header">
						<h4 class="text-center">
							<b>NUMBER OF MOVES</b>
						</h4>
					</div>
					<div class="row book-widget-row">
						<div class="col-sm-12 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group ">
									<label class="col-md-5 control-label">YEAR</label>
									<div class="col-md-7">
										
												<selectivity list="yearList" property="numbMoveYear"
												id="numbMoveYear_id" name="numbMoveYear_id"
												ng-model="numbMoveYear" validation="required"
												friendly-name="YEAR" form-name="salesReportnoofmoveForm"></selectivity>
									
									</div>
								</div>
								<div class="form-group ">
									<label class="col-md-5 control-label">VOYAGE</label>
									<div class="col-md-7">
									
											
												<selectivity list="voyageList" property="numbMovevoyage"
												id="numbMovevoyage_id" name="numbMovevoyage_id"
												ng-model="numbMovevoyage" validation="required"
												friendly-name="VOYAGE" form-name="salesReportnoofmoveForm"></selectivity>
									
									</div>
								</div>
							</fieldset>
						</div>
							<div class="col-sm-12 col-md-3 col-lg-3">
								<button class="btn btn-success" type="button"
									ng-click="shownoofmove(salesReportnoofmoveForm)">Show</button>
							</div>
					</div>
					<div class="row book-widget-row">
						<div class="col-sm-12 col-md-1 col-lg-1"></div>
						<div class="col-sm-12 col-md-10 col-lg-10">
							<div id="numbMoveData"></div>
						</div>
						<div class="col-sm-12 col-md-1 col-lg-1"></div>
					</div>
					</form>
				</div>
				<div role="tabpanel" class="{{tabclass}}"
					ng-show="tab == 'roundvoyagetime'">
					<form name="salesReportroundvoyageForm" class="form-horizontal"
						novalidate>
					<div class="page-header">
						<h4 class="text-center">
							<b>ROUND VOYAGE TIME</b>
						</h4>
					</div>
					<div class="row book-widget-row">
						<div class="col-sm-12 col-md-6 col-lg-6">
							<fieldset>
							<div class="form-group ">
										<label class="col-md-5 control-label">VESSEL</label>
										<div class="col-md-7">

											<selectivity list="vesselList" property="roundvoyagevessel"
												id="roundvoyagevessel_id" name="roundvoyagevessel_id"
												ng-model="roundvoyagevessel" validation="required"
												friendly-name="VESSEL" form-name="salesReportroundvoyageForm"></selectivity>


										</div>
									</div>
								<div class="form-group ">
									<label class="col-md-5 control-label">YEAR</label>
									<div class="col-md-7">
									<selectivity list="yearList" property="roundvoyagetimeYear"
												id="roundvoyagetimeYear_id" name="roundvoyagetimeYear_id"
												ng-model="roundvoyagetimeYear" validation="required"
												friendly-name="YEAR" form-name="salesReportroundvoyageForm"></selectivity>
									
										
									</div>
								</div>
								<div class="form-group ">
									<label class="col-md-5 control-label">MONTH</label>
									<div class="col-md-7">
														<selectivity list="monthList" property="roundvoyagetimeMonth"
												id="roundvoyagetimeMonth_id" name="roundvoyagetimeMonth_id"
												ng-model="roundvoyagetimeMonth"
												friendly-name="MONTH" form-name="salesReportroundvoyageForm"></selectivity>
									
										
										
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12 col-md-3 col-lg-3">
								<button class="btn btn-success" type="button"
									ng-click="showRoundvoyage(salesReportroundvoyageForm)">Show</button>
							</div>
					</div>
					<div class="row book-widget-row">
						<div class="col-sm-12 col-md-1 col-lg-1"></div>
						<div class="col-sm-12 col-md-10 col-lg-10">
							<div id="roundvoyagetimeData"></div>
						</div>
						<div class="col-sm-12 col-md-1 col-lg-1"></div>
					</div>
					</form>
				</div>
				<div role="tabpanel" class="{{tabclass}}"
					ng-show="tab == 'berthstay'">
					<form name="salesReportberthStayForm" class="form-horizontal"
						novalidate>
					<div class="page-header">
						<h4 class="text-center">
							<b>BERTH STAY</b>
						</h4>
					</div>
					<div class="row book-widget-row">
						<div class="col-sm-12 col-md-6 col-lg-6">
							<fieldset>
							<div class="form-group ">
										<label class="col-md-5 control-label">VESSEL</label>
										<div class="col-md-7">

											<selectivity list="vesselList" property="berthstayvessel"
												id="berthstayvessel_id" name="berthstayvessel_id"
												ng-model="berthstayvessel" validation="required"
												friendly-name="VESSEL" form-name="salesReportberthStayForm"></selectivity>


										</div>
									</div>
								<div class="form-group ">
									<label class="col-md-5 control-label">YEAR</label>
									<div class="col-md-7">
									<selectivity list="yearList" property="berthstayYear"
												id="berthstayYear_id" name="berthstayYear_id"
												ng-model="berthstayYear" validation="required"
												friendly-name="YEAR" form-name="salesReportberthStayForm"></selectivity>
									
										
									</div>
								</div>
								<div class="form-group ">
									<label class="col-md-5 control-label">Month</label>
									<div class="col-md-7">
										
											<selectivity list="monthList" property="berthstayMonth"
												id="berthstayMonth_id" name="berthstayMonth_id"  validation="required"
												ng-model="berthstayMonth" 
												friendly-name="MONTH" form-name="salesReportberthStayForm"></selectivity>
									
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12 col-md-3 col-lg-3">
								<button class="btn btn-success" type="button"
									ng-click="showBerthStay(salesReportberthStayForm)">Show</button>
							</div>
					</div>
					<div class="row book-widget-row">
						<div class="col-sm-12 col-md-1 col-lg-1"></div>
						<div class="col-sm-12 col-md-10 col-lg-10">
							<div id="berthstayData"></div>
						</div>
						<div class="col-sm-12 col-md-1 col-lg-1"></div>
					</div>
					</form>
				</div>
				<div role="tabpanel" class="{{tabclass}}"
					ng-show="tab == 'portstay'">
					<form name="salesReportportStayForm" class="form-horizontal"
						novalidate>
						<div class="page-header">
							<h4 class="text-center">
								<b>PORT STAY</b>
							</h4>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-6 col-lg-6">
								<fieldset>
									<div class="form-group ">
										<label class="col-md-5 control-label">VESSEL</label>
										<div class="col-md-7">

											<selectivity list="vesselList" property="portstayvessel"
												id="portstayvessel_id" name="portstayvessel_id"
												ng-model="portstayvessel" validation="required"
												friendly-name="VESSEL" form-name="salesReportportStayForm"></selectivity>


										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">YEAR</label>
										<div class="col-md-7">
											<selectivity list="yearList" property="portstayYear"
												id="portstayYear_id" name="portstayYear_id"
												ng-model="portstayYear" validation="required"
												friendly-name="YEAR" form-name="salesReportportStayForm"></selectivity>


											
										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">MONTH</label>
										<div class="col-md-7">
											<selectivity list="monthList" property="portstayMonth"
												id="portstayMonth_id" name="portstayMonth_id"
												ng-model="portstayMonth" 
												friendly-name="MONTH" form-name="salesReportportStayForm"></selectivity>


										</div>
									</div>
									
								</fieldset>
							</div>
							<div class="col-sm-12 col-md-3 col-lg-3">
								<button class="btn btn-success" type="button"
									ng-click="showPortStay(salesReportportStayForm)">Show</button>
							</div>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
							<div class="col-sm-12 col-md-10 col-lg-10">
								<div id="portstayData"></div>
							</div>
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
						</div>
					</form>
				</div>
				<div role="tabpanel" class="{{tabclass}}"
					ng-show="tab == 'bunkerconsumption'">
					<form name="salesReportconsumptionForm" class="form-horizontal" novalidate>
						<div class="page-header">
							<h4 class="text-center">
								<b>BUNKER CONSUMPTION</b>
							</h4>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-6 col-lg-6">
							
								<fieldset>
									<div class="form-group ">
										<label class="col-md-5 control-label">VESSEL</label>
										<div class="col-md-7">

											<selectivity list="vesselList" property="bunkervessel"
												id="bunkervessel_id" name="bunkervessel_id"
												ng-model="bunkervessel" validation="required"
												friendly-name="VESSEL" form-name="salesReportconsumptionForm"></selectivity>


										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">YEAR</label>
										<div class="col-md-7">
											<selectivity list="yearList" property="bunkerYear"
												id="bunkerYear_id" name="bunkerYear_id"
												ng-model="bunkerYear" validation="required"
												friendly-name="YEAR" form-name="salesReportconsumptionForm"></selectivity>


										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">MONTH</label>
										<div class="col-md-7">
											<selectivity list="monthList" property="bunkerMonth"
												id="bunkerMonth_id" name="bunkerMonth_id"
												ng-model="bunkerMonth" friendly-name="MONTH" 
												form-name="salesReportconsumptionForm"></selectivity>


										</div>
									</div>
								</fieldset>
							</div>
							<div class="col-sm-12 col-md-3 col-lg-3">
								<button class="btn btn-success" type="button"
									ng-click="showconsumption(salesReportconsumptionForm)">Show</button>
							</div>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
							<div class="col-sm-12 col-md-10 col-lg-10">
								<div id="bunkerconsumData"></div>
							</div>
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
						</div>
					</form>
				</div>
			</div>

		</div>
	</div>
</div>
