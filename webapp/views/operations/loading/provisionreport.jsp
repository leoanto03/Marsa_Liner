<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style>
.ngdialog-content {
	width: 76% !important;
	bottom: 160px !important;
	margin: 0 auto !important;
}
</style>
<div class="wrapper-md" ng-init="getDropdownvalue()">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Operation</a></li>
				<li><a x-ui-sref="">Loading</a></li>
				<li><a x-ui-sref="">DF Excess Report</a></li>
				
			</ol>
		</div>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<div class="col-sm-12 col-md-4 col-lg-4">
				<fieldset>
					<div class="form-group">
						<label class="col-md-4 control-label">Vessel</label>
						<div class="col-md-8">
							<selectivity list="vesselList" property="robreport.vesselId"
								name="vesselId" data-ng-model="robreport.vesselId"
								object="vesselId"></selectivity>
						</div>
					</div>
					<br><br>
					<div class="form-group">
						<label class="col-md-4 control-label">Customer</label>
						<div class="col-md-8">
							<selectivity list="customerList"
								property="robreport.customer" id="customerCode"
								friendly-name="Customer" name="customer"
								data-ng-model="robreport.customer"></selectivity>
						</div>
					</div>
				</fieldset>
			</div>
			<div class="col-sm-12 col-md-4 col-lg-4">
				<fieldset>
					<div class="form-group">
						<label class="col-md-4 control-label">Voyage</label>
						<div class="col-md-8">
							<selectivity list="voyageList" data-ng-model="robreport.voyage"
								property="robreport.voyage" name="voyageNo" object="voyage"></selectivity>
						</div>
					</div>
					<br><br>
					<div class="form-group">
						<label class="col-md-4 control-label">POL</label>
						<div class="col-md-8">
							<selectivity list="port" property="robreport.pol" id="pol_id"
								object="pol" ng-model="robreport.pol"></selectivity>
						</div>
					</div>
				</fieldset>
			</div>
			
			<div class="col-sm-12 col-md-4 col-lg-4">
				<fieldset>
					<div class="form-group">
						<label class="col-md-4 control-label">Sector</label>
						<div class="col-md-8">
							<selectivity list="sectorList" data-ng-model="robreport.sector"
								property="robreport.sector" name="sector" object="sector"></selectivity>
						</div>
					</div>
					<br><br>
					<div class="form-group">
						<label class="col-md-4 control-label">POD</label>
						<div class="col-md-8">
							<selectivity list="port" property="robreport.pod" id="pod_id"
								object="pod" ng-model="robreport.pod"></selectivity>
						</div>
					</div>
				</fieldset>
			</div>
		</div>
		<div class="form-actions">
			<div class="col-md-12 ">
				<button id="exportXl" type="button" class="btn btn-success btn-m"
					ng-click="export(robreport)">Export To Excel</button>
				<a id="excelExportDF" style="display: none"
					ng-href={{robreport.filePath}} download={{robreport.fileName}}></a>
				<button class="btn btn-info" type="reset" class="btn btn-success" ng-click="formreset()">
						            <i class="fa fa-undo"> </i>Reset
						           </button>
				
			</div>
		</div>

	</div>
</div>


