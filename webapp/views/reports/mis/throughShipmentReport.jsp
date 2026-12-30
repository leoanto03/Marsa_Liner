<style>
.multiselect {
	width: 244px !important
}
</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Operations</a></li>
				<li><a>Transhipment</a></li>
				<li><a>Through Shipment Report</a></li>
			</ol>
		</div>
		<div class="panel-body">
			<form class="form-horizontal" name="loadingAvgReportForm" role="form">
				<div class="row">

					<!-- First Column -->
					<div class="col-md-4">
						<div class="form-group">
							<label class="col-md-4 control-label">SECTOR</label>
							<div class="col-md-8">
								<select id="sectorList_id" multiple name="sectorList_id"
									ng-model="throughShipmentReport.sector"
									ng-options="option.id as option.text for option in sectorList"
									data-dropdownmultiselect>
								</select>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">CUSTOMER</label>
							<div class="col-md-7">
								<selectivity list="mlomaster"
									property="throughShipmentReport.mlo" id="mlo_id"
									ng-model="throughShipmentReport.mlo" name="mlo_id"></selectivity>
							</div>
						</div>
					</div>

					<!-- Second Column -->
					<div class="col-md-4">
						<div class="form-group">
							<label class="col-md-4 control-label">VOYAGE</label>
							<div class="col-md-8">
								<select id="voyage_id" multiple name="voyage_id"
									ng-model="throughShipmentReport.voyage"
									ng-options="option.id as option.text for option in voyageList"
									data-dropdownmultiselect>
								</select>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">VALID FROM</label>
							<div class="col-md-7">
								<ng-bs3-datepicker ng-model="throughShipmentReport.validFrom" />
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">VALID TO</label>
							<div class="col-md-7">
								<ng-bs3-datepicker ng-model="throughShipmentReport.validTo" />
							</div>
						</div>
					</div>

					<!-- Third Column -->
					<!-- <div class="col-md-4">
						<div class="form-group">
							<label class="col-md-4 control-label">POL</label>
							<div class="col-md-8">
								<select id="pol_id" multiple name="pol_id" ng-model="pol"
									ng-options="option.id as option.text for option in podList"
									data-dropdownmultiselect>
								</select>
							</div>
						</div>

						<div class="form-group">
							<label class="col-md-4 control-label">POD</label>
							<div class="col-md-8">
								<select id="pod_id" multiple name="pod_id" ng-model="pod"
									ng-options="option.id as option.text for option in podList"
									data-dropdownmultiselect>
								</select>
							</div>
						</div>
					</div> -->
				</div>
			</form>

			<div class="excelexportdata"></div>
			<div class="form-actions">
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<!-- <button class="btn btn-success" type="submit"
							ng-click="viewMonthReport(loadingAvgReport)">
							<i class="fa fa-search"></i>View Report
						</button> -->


						<button class="btn btn-primary"
							ng-click="reportexcelexport(throughShipmentReport)">
							Export Excel</button>
						<button class="btn btn-info" type="button" class="btn btn-success"
							tooltip="Reset" ng-click="reset()">
							<i class="fa fa-undo"></i> Reset
						</button>

					</div>
				</div>
			</div>
		</div>
	</div>
</div>




