<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Operation</a></li>
				<li><a>Reports</a></li>
				<li><a x-ui-sref="app.operation.report">JV Voyage Costing</a></li>

			</ol>
		</div>
		<div class="panel-body">
			<form class="form-horizontal" name="JVVoyageCostingForm" role="form"
				ng-submit="exportData(JVVoyageCostingForm,JVVoyageCosting)" novalidate>

				<div class="row book-widget-row">
					<div class="col-sm-10 col-md-5 col-lg-5">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label ">Vessel</label>
								<div class="col-md-7">
									<selectivity list="vesselList" property="JVVoyageCosting.vesselId"
										id="vesselId" object="vessel"></selectivity>
								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-10 col-md-5 col-lg-5">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label ">Voyage</label>
								<div class="col-md-7">
									<selectivity list="voyageList" property="JVVoyageCosting.voyageNo"
										id="voyageNo"></selectivity>
								</div>
							</div>

						</fieldset>
					</div>
				</div>

				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							
								<button id="exportXl" type="submit"
									class="btn btn-primary btn-m" ng-click="exportData()">Export
									To Excel</button>
							
							<button class="btn btn-danger" type="reset" id="reset"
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
