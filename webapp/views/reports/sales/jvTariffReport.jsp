<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Operation</a></li>
				<li><a>Reports</a></li>
				<li><a x-ui-sref="app.operation.report">JV TARIFF REPORT</a></li>

			</ol>
		</div>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" name="voyageCostingForm" role="form"
				ng-submit="exportData(voyageCostingForm,voyageCosting)" novalidate>

				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 control-label ">VESSEL</label>
								<div class="col-md-7">
									<selectivity list="vesselList"
										property="jvtariffreport.vesselId" id="vesselId"
										ng-model="jvtariffreport.vesselId"></selectivity>
								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-4  control-label ">VOYAGE</label>
								<div class="col-md-7">
									<selectivity list="voyageList"
										property="jvtariffreport.voyageNo" id="voyageNo"
										ng-model="jvtariffreport.voyageNo"></selectivity>

								</div>
							</div>

						</fieldset>
					</div>

					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-4  control-label ">JV Type</label>
								<div class="col-md-7">
									<selectivity list="jvPartnerList"
										property="jvtariffreport.jvType" id="voyageNo"
										ng-model="jvtariffreport.jvType"></selectivity>

								</div>
							</div>

						</fieldset>
					</div>
				</div>

				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<security:authorize access="hasRole('${form_code}_${export}')">
								<button type="button" class="btn btn-success btn-m"
									ng-click="jvtariffInvoice()">JV Tariff VS Invoice</button>

							</security:authorize>

							<security:authorize access="hasRole('${form_code}_${export}')">
								<button type="button" class="btn btn-info btn-m"
									ng-click="jvtariffPendingInvoice()">JV Tariff VS
									Pending to Invoice</button>

							</security:authorize>
							<div id="excelExport"></div>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
