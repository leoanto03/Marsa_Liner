<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style>
.border-color {
	border-width: thin;
	border-bottom-style: solid;
	border-left-style: solid;
	border-right-style: solid;
	border-left-color: rgb(209, 208, 208);
	border-right-color: rgb(209, 208, 208);
	border-bottom-color: rgb(209, 208, 208);
}

#container {
	max-width: 800px;
	height: 400px;
	margin: 1em auto;
}
</style>

<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel panel-default panel-default-list">
			<%@include file="/views/layout/panel-header-form.jsp"%>
		</div>



		<div class="panel-body">
			<form name="salesReportForm" class="form-horizontal" novalidate>
				<ul class="nav nav-tabs" role="tablist">
					<li><a style="background-color: #FE2E64;"
						ng-click="SetIFrame('foQty')">Bunker Quantity</a></li>
					<li><a style="background-color: #8181F7;"
						ng-click="SetIFrame('foRate')">Bunker Rate </a></li>
					<li><a style="background-color: #FE2E64;"
						ng-click="SetIFrame('bunkerSuppliedPerSupplier')">Bunker
							Supplied - per Supplier</a></li>
					<li><a style="background-color: #8181F7;"
						ng-click="SetIFrame('bunkerSuppliedVessels')">Bunker Supplied
							to Vessels </a></li>


				</ul>
				<div class="tab-content">
					<div role="tabpanel" class="{{tabclass}}" ng-show="tab == 'foQty'">
						<div class="page-header">
							<h4 class="text-center">
								<b>Bunker Quantity</b>
							</h4>
						</div>
						<div class="row book-widget-row">
						<div class="col-sm-12 col-md-12 col-lg-12">
							<fieldset>
								<div class="form-group ">
									<div class="col-sm-5 col-md-5 col-lg-5">
										<div class="col-md-5"></div>
										<div class="col-md-5">
											<selectivity list="yearList" property="bunkerReaport.yearId"></selectivity>
										</div>
									</div>
									<div class="col-sm-5 col-md-5 col-lg-5">
										<div class="col-md-5"></div>
										<div class="col-md-5">
											<selectivity list="bunkerTypeList" property="bunkerReaport.bunkerType"></selectivity>
										</div>
									</div>
								</div>
							</fieldset>
						</div>
					</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-2 col-lg-2"></div>
							<div class="col-sm-12 col-md-8 col-lg-8">
								<div id="container"></div>
							</div>
							<div class="col-sm-12 col-md-2 col-lg-2"></div>
						</div>
					</div>
				</div>

				<!-- fo bunker Rate -->
				<div role="tabpanel" class="{{tabclass}}" ng-show="tab == 'foRate'">
					<div class="page-header">
						<h4 class="text-center">
							<b>{{bunkerRateReport.bunkerName}} - Bunker Rate </b>
						</h4>
					</div>
					<div class="row book-widget-row">
						<div class="col-sm-12 col-md-2 col-lg-2">
							<fieldset>
								<div class="form-group ">
									<label class="col-md-5 control-label">YEAR</label>
									<div class="col-md-7">
										<selectivity list="yearList"
											property="bunkerRateReport.yearId"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12 col-md-2 col-lg-2">
							<fieldset>
								<div class="form-group ">
									<label class="col-md-5 control-label">PORT</label>
									<div class="col-md-7">
										<selectivity list="portList" property="bunkerRateReport.port"
											id="port"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>
						
						<div class="col-sm-12 col-md-3 col-lg-3">
							<fieldset>
								<div class="form-group ">
									<label class="col-md-5 control-label">PORT ISO CODE</label>
									<div class="col-md-7">
										<selectivity list="getPortISOList_port" property="bunkerRateReport.portIso"
											id="portIso"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12 col-md-3 col-lg-3">
							<fieldset>
						<div class="form-group ">
									<label class="col-md-5 control-label">Bunker Type</label>
									<div class="col-md-7">
												<selectivity list="bunkerTypeList" property="bunkerRateReport.bunkerType"></selectivity>
											</div>
									</div>
							</fieldset>
						</div>
						<div class="col-sm-12 col-md-1 col-lg-1">
							<button class="btn btn-success" type="button"
								ng-click="fetchbunkerRate(bunkerRateReport)">Show</button>
						</div>
					</div>
					<div class="row book-widget-row">
						<div class="col-sm-12 col-md-2 col-lg-2"></div>
						<div class="col-sm-12 col-md-8 col-lg-8">
							<div id="bunkerRate"
								style="width: 800px; height: 500px; margin: 2 auto"></div>
						</div>
						<div class="col-sm-12 col-md-2 col-lg-2"></div>
					</div>


				</div>

				<div role="tabpanel" class="{{tabclass}}"
					ng-show="tab == 'bunkerSuppliedPerSupplier'">
					<div class="page-header">
						<h4 class="text-center">
							<b>Bunker Supplied Per Supplier</b>
						</h4>
					</div>
					<div class="row book-widget-row">
						<div class="col-sm-12 col-md-12 col-lg-12">
							<fieldset>
								<div class="form-group ">
									<div class="col-sm-5 col-md-5 col-lg-5">
										<div class="col-md-5"></div>
										<div class="col-md-5">
											<selectivity list="yearList" property="bunkerSupplied.yearId"></selectivity>
										</div>
									</div>
									<div class="col-sm-5 col-md-5 col-lg-5">
										<div class="col-md-5"></div>
										<div class="col-md-5">
											<selectivity list="bunkerTypeList" property="bunkerSupplied.bunkerType"></selectivity>
										</div>
									</div>
								</div>
							</fieldset>
						</div>
					</div>

					<div class="row book-widget-row">
						<div class="col-sm-12 col-md-1 col-lg-1"></div>
						<div class="col-sm-12 col-md-10 col-lg-10">
							<div id="supplierWiseQty"
								style="padding-top: 71px; width: 1000px; height: 600px; margin: 2 auto"></div>
						</div>
						<div class="col-sm-12 col-md-1 col-lg-1"></div>
					</div>

					<div class="row book-widget-row">
						<div class="col-sm-12 col-md-1 col-lg-1"></div>
						<div class="col-sm-12 col-md-10 col-lg-10">
							<div id="supplierWiseRate"
								style="padding-top: 71px; width: 1000px; height: 600px; margin: 2 auto"></div>
						</div>
						<div class="col-sm-12 col-md-1 col-lg-1"></div>
					</div>
				</div>

				<div role="tabpanel" class="{{tabclass}}"
					ng-show="tab == 'bunkerSuppliedVessels'">
					<div class="page-header">
						<h4 class="text-center">
							<b>Bunker Supplied To Vessels</b>
						</h4>
					</div>
					<div class="row book-widget-row">
						<div class="col-sm-12 col-md-12 col-lg-12">
							<fieldset>
								<div class="col-sm-12 col-md-4 col-lg-4">
									<div class="form-group ">
										<label class="col-md-5 control-label">YEAR</label>
										<div class="col-md-7">
											<selectivity list="yearList"
												property="bunkerVesselReport.yearId"></selectivity>
										</div>
									</div>
								</div>
								<div class="col-sm-12 col-md-4 col-lg-4">
									<div class="form-group ">
										<label class="col-md-5 control-label">VESSEL TYPE</label>
										<div class="col-md-7">
											<select class="form-control input-sm"
												ng-model="bunkerVesselReport.vesselType"
												ng-options="yr.id as yr.text for yr in vesselTypeList"
												name="FinYear" friendly-name="FinYear" validation="required">
												<option value="">Select</option>
											</select>
										</div>
									</div>
								</div>

								<div class="col-sm-12 col-md-4 col-lg-4">
									<div class="form-group ">
										<label class="col-md-5 control-label">REGION</label>
										<div class="col-md-7">
											<select class="form-control input-sm"
												ng-model="bunkerVesselReport.region"
												ng-options="yr.id as yr.text for yr in regionList"
												name="FinYear" friendly-name="FinYear" validation="required">
												<option value="">Select</option>
											</select>
										</div>
									</div>
								</div>

							</fieldset>
						</div>

						<div class="col-sm-12 col-md-12 col-lg-12">
							<fieldset>
								<div class="col-sm-12 col-md-4 col-lg-4">
									<div class="form-group ">
										<label class="col-md-5 control-label">PORT</label>
										<div class="col-md-7">
                          <select id="lport" multiple="multiple" name="lport"
										ng-model="bunkerVesselReport.lport"
										ng-options="option.id for option in portList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in portList"
											value="{{getportId(option)}}"
											data-ng-bind-template="{{option.lport}}"></option>
									</select>
                        <!--  <selectivity list="portList" property="loadingAvgReport.pol" id="pol"   friendly-name="POL" form-name = "loadingAvgReportForm"></selectivity> -->
                         </div>
										<!-- <div class="col-md-7">
											<selectivity list="portList"
												property="bunkerVesselReport.port"></selectivity>
										</div> -->
									</div>
								</div>

										<div class="col-sm-12 col-md-4 col-lg-4">
																	<fieldset>
																		<div class="form-group ">
																			<label class="col-md-5 control-label">PORT ISO CODE</label>
																			<div class="col-md-7">
																			<select id="lportISO" multiple="multiple" name="lportISO"
										ng-model="bunkerVesselReport.lportISO"
										ng-options="option.text for option in getPortISOList_port"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in getPortISOList_port"
											value="{{getportId(option)}}"
											data-ng-bind-template="{{option.lportISO}}"></option>
									</select>
																				<!-- <selectivity list="getPortISOList_port" property="bunkerVesselReport.portIso"
																					id="port"></selectivity> -->
																			</div>
																		</div>
																	</fieldset>
																</div>
								<div class="col-sm-12 col-md-4 col-lg-4">
									<fieldset>
										<div class="form-group ">
											<label class="col-md-5 control-label">Bunker Type</label>
											<div class="col-md-7">
												<selectivity list="bunkerTypeList"
													property="bunkerVesselReport.bunkerType"></selectivity>
											</div>
										</div>
									</fieldset>
								</div>

							</fieldset>
						</div>
						<div class="col-sm-12 col-md-12 col-lg-12">
							<fieldset>
								<div class="col-sm-12 col-md-4 col-lg-4">
								</div>
								<div class="col-sm-12 col-md-4 col-lg-4">
									<div class="form-group ">
										<label class="col-md-5 control-label"></label>
										<div class="col-md-7">
											<button class="btn btn-success " type="button"
												ng-click="bunkerSuppliedVessels(bunkerVesselReport)">Show</button>
										</div>
									</div>
								</div>
								<div class="col-sm-12 col-md-4 col-lg-4">
								</div>
							</fieldset>
						</div>

					</div>

					<div class="row book-widget-row">
						<div class="col-sm-12 col-md-1 col-lg-1"></div>
						<div class="col-sm-12 col-md-10 col-lg-10">
							<div id="vesselWiseFoQty"></div>
						</div>
						<div class="col-sm-12 col-md-1 col-lg-1"></div>
					</div>

					<div class="row book-widget-row">
						<div class="col-sm-12 col-md-1 col-lg-1"></div>
						<div class="col-sm-12 col-md-10 col-lg-10">
							<div id="vesselWiseFoRate" style="padding-top: 71px;"></div>
						</div>

						<div class="col-sm-12 col-md-1 col-lg-1"></div>
					</div>

					<div class="row book-widget-row">
						<div class="col-sm-12 col-md-1 col-lg-1"></div>
						<div class="col-sm-12 col-md-10 col-lg-10">
							<div id="vesselWiseRate" style="padding-top: 71px;"></div>
						</div>
						<div class="col-sm-12 col-md-1 col-lg-1"></div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>



