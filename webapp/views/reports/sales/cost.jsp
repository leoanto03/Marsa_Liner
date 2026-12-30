
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>MIS</a></li>
				<li><a>Operation</a></li>
				<li><a>Cost</a></li>
			</ol>
		</div>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">




			<ul class="nav nav-tabs" role="tablist">
				<li><a style="background-color: #cccc10;"
					ng-click="SetIFrame('hire')">HIRE</a></li>
				<li><a style="background-color: #cc7110;"
					ng-click="SetIFrame('bunker')">BUNKER </a></li>
				<li><a style="background-color: #cccc10;"
					ng-click="SetIFrame('portAgency')">PORT & AGENCY </a></li>
				<li><a style="background-color: #cc7110;"
					ng-click="SetIFrame('miscellaneous')">MISCELLANEOUS </a></li>
			</ul>

			<div class="tab-content">
				<div role="tabpanel" class="{{tabclass}}" ng-show="tab == 'hire'">
					<form name="salesReporthireForm" class="form-horizontal" novalidate>
						<div class="page-header">
							<h4 class="text-center">
								<b>HIRE COST</b>

							</h4>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-6 col-lg-6">
								<fieldset>
									<div class="form-group ">
										<label class="col-md-5 control-label">VESSEL</label>
										<div class="col-md-7">

											<selectivity list="vesselList" property="hirevessel"
												id="hirevessel_id" name="hirevessel_id"
												ng-model="hirevessel" validation="required"
												friendly-name="VESSEL" form-name="salesReporthireForm"></selectivity>


										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">YEAR</label>
										<div class="col-md-7">
											<selectivity list="yearList" property="hirelastyear"
												id="hirelastyear_id" name="hirelastyear_id"
												ng-model="hirelastyear" validation="required"
												friendly-name="YEAR" form-name="salesReporthireForm"></selectivity>



										</div>
									</div>
								</fieldset>


							</div>
							<div class="col-sm-12 col-md-3 col-lg-3">
								<button class="btn btn-success" type="button"
									ng-click="showhire(salesReporthireForm)">Show</button>
							</div>
						</div>

						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
							<div class="col-sm-12 col-md-10 col-lg-10">
								<div id="hireGridtestData"></div>
								
							</div>
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
						</div>
					</form>
				</div>
				<div role="tabpanel" class="{{tabclass}}" ng-show="tab == 'bunker'">
					<form name="salesReportbunkerForm" class="form-horizontal"
						novalidate>
						<div class="page-header">
							<h4 class="text-center">
								<b>BUNKER COST</b>

							</h4>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-6 col-lg-6">
								<fieldset>
									<div class="form-group ">
										<label class="col-md-5 control-label">YEAR</label>
										<div class="col-md-7">
											<selectivity list="yearList" property="bunkerYear"
												id="bunkerYear_id" name="bunkerYear_id"
												ng-model="bunkerYear" validation="required"
												friendly-name="YEAR" form-name="salesReportbunkerForm"></selectivity>

										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">MONTH</label>
										<div class="col-md-7">
											<selectivity list="monthList" property="bunkerMonth"
												id="bunkerMonth_id" name="bunkerMonth_id"
												ng-model="bunkerMonth" validation="required"
												friendly-name="MONTH" form-name="salesReportbunkerForm"></selectivity>


										</div>
									</div>
								</fieldset>


							</div>
							<div class="col-sm-12 col-md-3 col-lg-3">
								<button class="btn btn-success" type="button"
									ng-click="showbunker(salesReportbunkerForm)">Show</button>
							</div>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
							<div class="col-sm-12 col-md-10 col-lg-10">
								<div id="bunkerCostData" style="width:75%"></div>
							</div>
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
						</div>
					</form>
				</div>

				<div role="tabpanel" class="{{tabclass}}"
					ng-show="tab == 'portAgency'">
					<form name="salesReportportAgencyForm" class="form-horizontal"
						novalidate>
						<div class="page-header">
							<h4 class="text-center">
								<b>PORT & AGENCY COST</b>

							</h4>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-6 col-lg-6">
								<fieldset>
								<div class="form-group ">
										<label class="col-md-5 control-label">YEAR</label>
										<div class="col-md-7">
											<selectivity list="yearList" property="portAgentyear"
												id="portAgentyear_id" name="portAgentyear_id"
												ng-model="portAgentyear" validation="required"
												friendly-name="YEAR" form-name="salesReportportAgencyForm"></selectivity>

										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">Month</label>
										<div class="col-md-7">



											<selectivity list="monthList" property="portagentmonth"
												id="portagentmonth_id" name="portagentmonth_id"
												ng-model="portagentmonth" 
												friendly-name="MONTH" form-name="salesReportportAgencyForm"></selectivity>
										</div>
									</div>
									
									<div class="form-group ">
										<label class="col-md-5 control-label">VESSEL</label>
										<div class="col-md-7">
											<selectivity list="vesselList" property="portagentvessel"
												id="portagentvessel_id" name="portagentvessel_id"
												ng-model="portagentvessel" validation="required"
												friendly-name="VESSEL" form-name="salesReportportAgencyForm"></selectivity>

										</div>
									</div>
								</fieldset>


							</div>
							<div class="col-sm-12 col-md-3 col-lg-3">
								<button class="btn btn-success" type="button"
									ng-click="showportAgent(salesReportportAgencyForm)">Show</button>
							</div>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
							<div class="col-sm-12 col-md-10 col-lg-10">
								<div id="portagentData" style="width: 75%"></div>
							</div>
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
						</div>
					</form>
				</div>

				<div role="tabpanel" class="{{tabclass}}"
					ng-show="tab == 'miscellaneous'">
					<form name="salesReportmiscellForm" class="form-horizontal"
						novalidate>
						<div class="page-header">
							<h4 class="text-center">
								<b>MISCELLANEOUS COST</b>

							</h4>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-6 col-lg-6">
								<fieldset>
									<div class="form-group ">
										<label class="col-md-5 control-label">MONTH</label>
										<div class="col-md-7">
<selectivity list="monthList" property="miscellaneousmonth"
												id="miscellaneousmonth_id" name="miscellaneousmonth_id"
												ng-model="miscellaneousmonth" 
												friendly-name="MONTH" form-name="salesReportmiscellForm"></selectivity>

											
										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">YEAR</label>
										<div class="col-md-7">
<selectivity list="yearList" property="miscellaneousyear"
												id="miscellaneousyear_id" name="miscellaneousyear_id"
												ng-model="miscellaneousyear" validation="required"
												friendly-name="YEAR" form-name="salesReportmiscellForm"></selectivity>

										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">VESSEL</label>
										<div class="col-md-7">
<selectivity list="vesselList" property="miscellaneousvessel"
												id="miscellaneousvessel_id" name="miscellaneousvessel_id"
												ng-model="miscellaneousvessel" validation="required"
												friendly-name="VESSEL" form-name="salesReportmiscellForm"></selectivity>

										
										</div>
									</div>
								</fieldset>


							</div>
							<div class="col-sm-12 col-md-3 col-lg-3">
								<button class="btn btn-success" type="button"
									ng-click="showmiscell(salesReportmiscellForm)">Show</button>
							</div>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
							<div class="col-sm-12 col-md-10 col-lg-10">
								<div id="miscellaneousData" style="width: 75%"></div>
							</div>
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
						</div>
					</form>
				</div>

			</div>







		</div>
	</div>
</div>
