
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>MIS</a></li>
				<li><a>Operation</a></li>
				<li><a>Vessel Punctuality </a></li>
			</ol>
		</div>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">




			<ul class="nav nav-tabs" role="tablist">
				<li><a style="background-color: #cccc10;"
					ng-click="SetIFrame('vessel')"> VESSEL</a></li>
				<li><a style="background-color: #cc7110;"
					ng-click="SetIFrame('bunker')">BUNKER </a></li>
			</ul>

			<div class="tab-content">
				<div role="tabpanel" class="{{tabclass}}" ng-show="tab == 'vessel'">
					<form name="salesReportForm" class="form-horizontal" novalidate>
						<div class="page-header">
							<h4 class="text-center">
								<b>VESSEL PUNCTUALITY</b>

							</h4>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-3 col-lg-3">
								<fieldset>
									<div class="form-group ">
										<label class="col-md-5 control-label">VESSEL</label>
										<div class="col-md-7">



											<selectivity list="vesselList" property="actvessel"
												id="actvessel_id" name="actvessel_id" ng-model="actvessel"
												validation="required" friendly-name="VESSEL"
												form-name="salesReportForm"></selectivity>
										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">YEAR</label>
										<div class="col-md-7">
											<selectivity list="lastyearList" property="actlastyear"
												id="actlastyear_id" name="actlastyear_id"
												ng-model="actlastyear" validation="required"
												friendly-name="YEAR" form-name="salesReportForm"></selectivity>

										</div>
									</div>
								</fieldset>


							</div>
							<div class="col-sm-12 col-md-3 col-lg-3">
								<button class="btn btn-success" type="button"
									ng-click="showves(salesReportForm)">Show</button>
							</div>
						</div>
						<br>

						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
							<div class="col-sm-12 col-md-10 col-lg-10">
								<div id="vesselPunctualityData"></div>
							</div>
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
						</div>
					</form>
				</div>
				<div role="tabpanel" class="{{tabclass}}" ng-show="tab == 'bunker'">
					<form name="salesReportForm1" class="form-horizontal" novalidate>
						<div class="page-header">
							<h4 class="text-center">
								<b>BUNKER PUNCTUALITY</b>

							</h4>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-5 col-lg-5">
								<fieldset>
									<div class="form-group ">
										<label class="col-md-5 control-label">SUPPLIER</label>
										<div class="col-md-7">

											<selectivity list="supplierList" property="supplier"
												id="supplier_id" name="supplier_id" ng-model="supplier"
												validation="required" friendly-name="SUPPLIER"
												form-name="salesReportForm1"></selectivity>

										</div>
									</div>
									<div class="form-group ">
										<label class="col-md-5 control-label">YEAR</label>
										<div class="col-md-7">

											<selectivity list="supplierYearList" property="supplieryear"
												id="supplieryear_id" name="supplieryear_id"
												ng-model="supplieryear" validation="required"
												friendly-name="YEAR" form-name="salesReportForm1"></selectivity>


										</div>
									</div>
								</fieldset>


							</div>
							<div class="col-sm-12 col-md-3 col-lg-3">
								<button class="btn btn-success" type="button"
									ng-click="showsup(salesReportForm1)">Show</button>
							</div>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
							<div class="col-sm-12 col-md-10 col-lg-10">
								<div id="bunkerPuncData" style="width:75%"></div>
							</div>
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
						</div>

					</form>

				</div>
			</div>





		</div>
	</div>
</div>
