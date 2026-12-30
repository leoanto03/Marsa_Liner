
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>MIS</a></li>
				<li><a>Operation</a></li>
				<li><a>P/A Performance</a></li>
			</ol>
		</div>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form name="salesReportForm" class="form-horizontal" novalidate>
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
								<label class="col-md-5 control-label">SECTOR</label>
								<div class="col-md-7">
									<selectivity list="sectorList" property="actsector"
										id="sector_id" name="sector_id"
										ng-model="actsector"
										friendly-name="SECTOR" form-name="salesReportForm"></selectivity>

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
							ng-click="show(salesReportForm)">
							Show
						</button>
					</div>
				</div>
				<ul class="nav nav-tabs" role="tablist">
					<li><a style="background-color: #cccc10;"
						ng-click="SetIFrame('teus')"> TEUS PERFORMANCE</a></li>
					<li><a style="background-color: #cc7110;"
						ng-click="SetIFrame('weight')">WEIGHT PERFORMANCE</a></li>
				</ul>

				<div class="tab-content">
					<div role="tabpanel" class="{{tabclass}}" ng-show="tab == 'teus'">
						<div class="page-header">
							<h4 class="text-center">
								<b>ACTUAL / PROJECTION TEUS PERFORMANCE</b>

							</h4>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
							<div class="col-sm-12 col-md-10 col-lg-10">
								<div id="projecttuesData" ></div>
							</div>
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
						</div>
					</div>
					<div role="tabpanel" class="{{tabclass}}" ng-show="tab == 'weight'">

						<div class="page-header">
							<h4 class="text-center">
								<b>ACTUAL / PROJECTION WEIGHT PERFORMANCE</b>

							</h4>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
							<div class="col-sm-12 col-md-10 col-lg-10">
								<div id="projectWeightData" style="width:75%"></div>
							</div>
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
						</div>
					</div>
				</div>





			</form>

		</div>
	</div>
</div>
