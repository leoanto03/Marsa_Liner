<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>MIS</a></li>
				<li><a>Pricing</a></li>
				<li><a>Sector Wise Rate Report</a></li>
			</ol>
		</div>
		<div class="panel-body">
			<form class="form-horizontal">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Sector</label>
								<div class="col-md-7">
									<div>
										<selectivity list="sectorList" property="swRate.sector"
											id="sector_id"></selectivity>
									</div>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label  vessel-text">Sailing Date 
									From </label>
								<div class="col-md-7">
									<ng-bs3-datepicker data-ng-model="swRate.fromDate"
										id="fromDate" />
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label  vessel-text">sailing Date 
									Till </label>
								<div class="col-md-7">
									<ng-bs3-datepicker data-ng-model="swRate.toDate" id="fromDate" />
								</div>
							</div>
						</fieldset>
					</div>

					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-5 control-label ">Vessel</label>
								<div class="col-md-7">
									<selectivity list="vesselList" property="swRate.vesselId"
										id="vesselId"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Customer</label>
								<div class="col-md-7">
									<div>
										<selectivity list="mloList" property="swRate.mlo"
											id="mloshortname_id"></selectivity>
									</div>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-5 control-label ">Voyage</label>
								<div class="col-md-7">
									<selectivity list="voyageList" property="swRate.voyageNo"
										id="voyageNo"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">POL</label>
								<div class="col-md-7">
									<div class="input-group">
										<selectivity list="pollist" property="swRate.pol" id="pol_id"></selectivity>
									</div>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">POD</label>
								<div class="col-md-7">
									<div class="input-group">
										<selectivity list="podlist" property="swRate.pod" id="pod_id"></selectivity>
									</div>
								</div>
							</div>
						</fieldset>
					</div>
				</div>
				<div class="row text-center">
					<div class="row">
						<div class="col-md-15 ">
							<security:authorize access="hasRole('${form_code}_${export}')">
								<button class="btn btn-success" type="button"
									ng-click="excelexport(swRate)">
									<i class="fa fa-upload"></i> Excel Export
								</button>
								<a id="swRateexcrpt" href="filePath/SectorWiseRateReport.xlsx"
									download="SectorWiseRateReport.xlsx"></a>
							</security:authorize>
							<button class="btn btn-info" type="reset" id="reset"
								data-ng-click="resetAll()">
								<i class="fa fa-undo"></i> Reset
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
<div class="LoadingIndicator" style="display: none;">
	<div id="loading-bar-spinner">
		<div class="cg-busy-default-sign">
			<div class="cg-busy-default-spinner">
				<div class="bar1"></div>
				<div class="bar2"></div>
				<div class="bar3"></div>
				<div class="bar4"></div>
				<div class="bar5"></div>
				<div class="bar6"></div>
				<div class="bar7"></div>
				<div class="bar8"></div>
				<div class="bar9"></div>
				<div class="bar10"></div>
				<div class="bar11"></div>
				<div class="bar12"></div>
			</div>
			<div class="cg-busy-default-text ng-binding">Loading...</div>
		</div>
	</div>
</div>