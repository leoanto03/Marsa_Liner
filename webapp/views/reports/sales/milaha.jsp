<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
	 <input type="hidden" value="${form_code}" id="form_code_id" />
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>MIS</a></li>
				<li><a>Pricing</a></li>
				<li><a>Utilization Reports</a></li>
			</ol>
		</div>
		<div class="panel-body">
			<form name="salesReportForm" class="form-horizontal" novalidate>
				<ul class="nav nav-tabs" role="tablist">
					<li><a style="background-color: #cccc10;"
						ng-click="SetIFrame('feetavail')">FLEET AVAILABILITY</a></li>
					<li><a style="background-color: #cc7110;"
						ng-click="SetIFrame('capacityutil')">CAPACITY UTILIZATION </a></li>
					<li><a style="background-color: #cccc10;"
						ng-click="SetIFrame('laden')">LADEN</a></li>
					<li><a style="background-color: #cc7110;"
						ng-click="SetIFrame('costpettues')">COST PER TUES </a></li>
					<!-- <li><a style="background-color: #cccc10;"
						ng-click="SetIFrame('totalbif')"> TOTAL BIFURCATION </a></li>
					<li><a style="background-color: #cc7110;"
						ng-click="SetIFrame('qatarMarket')">Qatar Market Share</a></li> -->

				</ul>
				<div class="tab-content">
					<div role="tabpanel" class="{{tabclass}}"
						ng-show="tab == 'totalbif'">
						<div class="page-header">
							<h4 class="text-center">
								<b>TOTAL BIFURCATION</b>
							</h4>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-5 col-lg-5">
								<fieldset>
									<div class="form-group ">
										<label class="col-md-5 control-label">START</label>
										<div class="col-md-4">
											<selectivity list="yearList" property="startYear"
												id="startYear_id"></selectivity>
										</div>
										
										<div class="col-md-4">
											<selectivity list="monthList" property="startMonth"
												id="startMonth_id"></selectivity>
										</div>
									</div>
									
									<div class="form-group ">
										<label class="col-md-5 control-label">END</label>
										<div class="col-md-4">
											<selectivity list="yearList" property="endYear"
												id="endYear_id"></selectivity>
										</div>
										
										<div class="col-md-4">
											<selectivity list="monthList" property="endMonth"
												id="endMonth_id"></selectivity>
										</div>
									</div>
									
									<div class="form-group ">
										<label class="col-md-5 control-label">VESSEL</label>
										<div class="col-md-7">
											<selectivity list="voyageList" property="costperVessel"
												id="costperVessel_id"></selectivity>
										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">SECTOR</label>
										<div class="col-md-7">
											<selectivity list="sectorList" property="costperSector"
												id="costperSector_id"></selectivity>
										</div>
									</div>

									<div class="form-group ">
										<label class="col-md-5 control-label">MONTH</label>
										<div class="col-md-3">
											<selectivity list="monthList" property="costperMonth1"
												id="costperMonth1_id"></selectivity>
										</div>
										<div class="col-md-3">
											<selectivity list="monthList" property="costperMonth2"
												id="costperMonth2_id"></selectivity>
										</div>
									</div>
									<button ng-click="tesycostperGridDataFunc()">Show</button>
								</fieldset>
							</div>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
							<div class="col-sm-12 col-md-10 col-lg-10">
								<div id="testcostperGridData"></div>
							</div>
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
						</div>
					</div>

					<div role="tabpanel" class="{{tabclass}}"
						ng-show="tab == 'costpettues'">
						<div class="page-header">
							<h4 class="text-center">
								<b>COST PER TUES</b>
							</h4>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-5 col-lg-5">
								<fieldset>
									<div class="form-group ">
										<label class="col-md-5 control-label">YEAR</label>
										<div class="col-md-7">
											<selectivity list="yearList" property="costperYear"
												id="costperYear_id"></selectivity>
										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">VESSEL</label>
										<div class="col-md-7">
											<selectivity list="vesselList" property="costperVessel"
												id="costperVessel_id"></selectivity>
										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">SECTOR</label>
										<div class="col-md-7">
											<selectivity list="sectorList" property="costperSector"
												id="costperSector_id"></selectivity>
										</div>
									</div>

									<div class="form-group ">
										<label class="col-md-5 control-label">MONTH</label>
										<div class="col-md-4">
											<selectivity list="monthList" property="costperMonth1"
												id="costperMonth1_id"></selectivity>
										</div>
										<div class="col-md-3">
											<selectivity list="monthList" property="costperMonth2"
												id="costperMonth2_id"></selectivity>
										</div>
									</div>

								</fieldset>
							</div>
							<div class="col-sm-12 col-md-3 col-lg-3">
								<button class="btn btn-success" type="button"
									ng-click="costperGridDataFunc()">Show</button>
							</div>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
							<div class="col-sm-12 col-md-10 col-lg-10">
								<div id="costperGridData"></div>
							</div>
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
						</div>
					</div>

					<div role="tabpanel" class="{{tabclass}}" ng-show="tab == 'laden'">
						<div class="page-header">
							<h4 class="text-center">
								<b>LADEN</b>
							</h4>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-5 col-lg-5">
								<fieldset>
									<div class="form-group ">
										<label class="col-md-5 control-label">YEAR</label>
										<div class="col-md-7">
											<selectivity list="yearList" property="ladenYear"
												id="ladenYear_id"></selectivity>
										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">VESSEL</label>
										<div class="col-md-7">
											<selectivity list="vesselList" property="ladenVessel"
												id="ladenVessel_id"></selectivity>
										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">SECTOR</label>
										<div class="col-md-7">
											<selectivity list="sectorList" property="ladenSector"
												id="ladenSector_id"></selectivity>
										</div>
									</div>

									<div class="form-group ">
										<label class="col-md-5 control-label">MONTH</label>
										<div class="col-md-4">
											<selectivity list="monthList" property="ladenMonth1"
												id="ladenMonth1_id"></selectivity>
										</div>
										<div class="col-md-3">
											<selectivity list="monthList" property="ladenMonth2"
												id="ladenMonth2_id"></selectivity>
										</div>
									</div>

								</fieldset>
							</div>
							<div class="col-sm-12 col-md-3 col-lg-3">
								<button class="btn btn-success" type="button"
									ng-click="ladenGridDataFunc()">Show</button>
							</div>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
							<div class="col-sm-12 col-md-10 col-lg-10">
								<div id="ladenGridData"></div>
							</div>
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
						</div>
					</div>

					<div role="tabpanel" class="{{tabclass}}"
						ng-show="tab == 'capacityutil'">
						<div class="page-header">
							<h4 class="text-center">
								<b>CAPACITY UTILIZATION</b>
							</h4>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-5 col-lg-5">
								<fieldset>
									<div class="form-group ">
										<label class="col-md-5 control-label">YEAR</label>
										<div class="col-md-7">
											<selectivity list="yearList" property="capacityYear"
												id="capacityYear_id"></selectivity>
										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">VESSEL</label>
										<div class="col-md-7">
											<selectivity list="vesselList" property="capacityVessel"
												id="capacityVessel_id"></selectivity>
										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">SECTOR</label>
										<div class="col-md-7">
											<selectivity list="sectorList" property="capacitySector"
												id="capacitySector_id"></selectivity>
										</div>
									</div>

									<div class="form-group ">
										<label class="col-md-5 control-label">MONTH</label>
										<div class="col-md-4">
											<selectivity list="monthList" property="capacityMonth1"
												id="capacityMonth1_id"></selectivity>
										</div>
										<div class="col-md-3">
											<selectivity list="monthList" property="capacityMonth2"
												id="capacityMonth2_id"></selectivity>
										</div>
									</div>

								</fieldset>
							</div>
							<div class="col-sm-12 col-md-3 col-lg-3">
								<button class="btn btn-success" type="button"
									ng-click="capacityGridDataFunc()">Show</button>
							</div>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
							<div class="col-sm-12 col-md-10 col-lg-10">
								<div id="capacityGridData"></div>
							</div>
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
						</div>
					</div>
					<div role="tabpanel" class="{{tabclass}}"
						ng-show="tab == 'feetavail'">
						<div class="page-header">
							<h4 class="text-center">
								<b>FLEET AVAILABILITY</b>
							</h4>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-5 col-lg-5">
								<fieldset>
									<div class="form-group ">
										<label class="col-md-5 control-label">YEAR</label>
										<div class="col-md-7">
											<selectivity list="yearList" property="feetYear"
												id="feetYear_id"></selectivity>
										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">SECTOR</label>
										<div class="col-md-7">
											<selectivity list="sectorList" property="feetSector"
												id="feetSector_id"></selectivity>
										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">VOYAGE</label>
										<div class="col-md-7">
											<selectivity list="voyageList" property="feetVoyage"
												id="feetVoyage_id"></selectivity>
										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">MONTH</label>
										<div class="col-md-3">
											<selectivity list="monthList" property="feetMonth1"
												id="feetMonth1_id"></selectivity>
										</div>
										<div class="col-md-4">
											<selectivity list="monthList" property="feetMonth2"
												id="feetMonth2_id"></selectivity>
										</div>
									</div>

								</fieldset>
							</div>
							<div class="col-sm-12 col-md-3 col-lg-3">
								<button class="btn btn-success" type="button"
									ng-click="feetGridDataFunc()">Show</button>
							</div>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
							<div class="col-sm-12 col-md-10 col-lg-10">
								<div id="feetGridData"></div>
							</div>
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
