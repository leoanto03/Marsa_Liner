
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>MIS</a></li>
				<li><a>PRICING</a></li>
				<li><a>PUNCTUALITY</a></li>
			</ol>
		</div>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">

			<div class="page-header">
				<h4 class="text-center">
					<b>COST OF VOYAGE</b>
				</h4>
			</div>
			<form name="salesReportForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group ">
								<label class="col-md-5 control-label">VESSEL</label>
								<div class="col-md-7">

									
											<selectivity list="vesselList" property="costofvessel"
										id="costofvessel_id" name="costofvessel_id" ng-model="costofvessel"
										validation="required" friendly-name="VESSEL"
										form-name="salesReportForm"></selectivity>
								</div>
							</div>
							<div class="form-group ">
								<label class="col-md-5 control-label">VOYAGE</label>
								<div class="col-md-7">

											<selectivity list="costofvoyageList" property="costofvoyage"
										id="costofvoyage_id" name="costofvoyage_id" ng-model="costofvoyage"
										validation="required" friendly-name="VOYAGE"
										form-name="salesReportForm"></selectivity>
									
								</div>
							</div>
								<div class="form-group ">
								<label class="col-md-5 control-label">SECTOR</label>
								<div class="col-md-7">

											<selectivity list="sectorList" property="sector"
										id="sector_id" name="sector_id" ng-model="sector"
										 friendly-name="SECTOR"
										form-name="salesReportForm"></selectivity>
									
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
				</div><br>

				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-1 col-lg-1"></div>
					<div class="col-sm-12 col-md-10 col-lg-10">
						<div id="costofvoyagegraph"></div>
					</div>
					<div class="col-sm-12 col-md-1 col-lg-1"></div>
				</div>




			</form>

		</div>
	</div>
</div>
