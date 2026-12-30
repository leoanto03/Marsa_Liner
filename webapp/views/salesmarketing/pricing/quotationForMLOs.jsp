<style>
.multiselect {
	width: 244px !important
}
</style>

<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel panel-default panel-default-form">
			<!-- <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb padding-left-0">
    <li>
     <a> Sales & Marketing </a>
    </li>
    <li>
     <a>Pricing</a>
    </li>
    <li>
     <a>Quotation For MLOs</a>
    </li>
   </ol> -->
		</div>
		<div class="panel-body">
			<form class="form-horizontal" novalidate>

				<div class="row book-widget-row">
					<div class="col-sm-1 col-md-6 col-lg-6">
						<fieldset>
							<div class="form-group">
								<label class="col-md-4 control-label">POL</label>
								<div class="col-md-5">


									<select ng-model="pol" multiple="multiple" id="pol_id"
										name="pol_id"
										ng-options="option.id as option.text for option in port">
									</select>

								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">POL ISO</label>
								<div class="col-md-5">


									<select ng-model="polIso" multiple="multiple" id="polIso_id"
										name="polIso_id"
										ng-options="option.id as option.text for option in portiso">
									</select>

								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Service</label>
								<div class="col-md-5">
									<select ng-model="service" multiple="multiple" id="service_id"
										name="service_id"
										ng-options="option.id as option.text for option in sectorList">
									</select>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Valid From</label>
								<div class="col-md-5">
									<div class="input-group input-append date" id="validFromDate">
										<input type="text" class="form-control input-sm"
											name="validFrom" id="validFrom"
											ng-model="quotatMlo.validFrom" placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
							<div class="form-group ">
								<label for="inputPassword" class="col-md-4 control-label">Quotation
									Type</label>

								<div class="col-md-5">

									<selectivity list="quotationTypeList"
										property="quotatMlo.quotationType" id="quotationType_id"
										name="quotationType_id" ng-model="quotatMlo.quotationType"></selectivity>

								</div>



							</div>

	<div class="form-group " ng-if="companyCode=='C0001'">
								<label for="inputPassword" class="col-md-4 control-label">Service Hub
									 </label>

								<div class="col-md-5">

									<selectivity list="companyList"
										property="quotatMlo.servicehub" id="servicehub_id"
										name="servicehub_id" ng-model="quotatMlo.servicehub"></selectivity>

								</div>



							</div>

						</fieldset>
					</div>


					<div class="col-sm-6 col-md-6 col-lg-6">
						<fieldset>
							<div class="form-group">
								<label class="col-md-4 control-label">POD</label>
								<div class="col-md-5">
									<select ng-model="pod" multiple="multiple" id="pod_id"
										name="pod_id"
										ng-options="option.id as option.text for option in port">
									</select>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">POD ISO</label>
								<div class="col-md-5">


									<select ng-model="podIso" multiple="multiple" id="podIso_id"
										name="podIso_id"
										ng-options="option.id as option.text for option in portiso">
									</select>

								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Customer</label>
								<div class="col-md-5">
									<select ng-model="mlo" multiple="multiple" id="mlo_id"
										name="mlo_id"
										ng-options="option.id as option.text for option in mloList">
									</select>
								</div>
							</div>


							<div class="form-group">
								<label class="col-md-4 control-label">Valid To</label>
								<div class="col-md-5">
									<div class="input-group input-append date" id="validToDate">
										<input type="text" class="form-control input-sm"
											name="validTo" id="validTo" ng-model="quotatMlo.validTo"
											placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>

								</div>
							</div>

							<div class="form-group ">
								<label for="inputPassword" class="col-md-4 control-label">Customer
									Type</label>

								<div class="col-md-5">

									<selectivity list="customerTypeList"
										property="quotatMlo.customerType" id="customerType_id"
										name="customerType_id" ng-model="quotatMlo.customerType"></selectivity>

								</div>



							</div>
						</fieldset>
					</div>




				</div>


				<div class="form-actions">
					<div class="row">
						<div class="col-md-12 ">
							<security:authorize access="hasRole('${form_code}_${search}')">
								<button class="btn btn-success" type="submit" tooltip="Search"
									ng-click="onSubmit(quotatMlo)">
									<i class="fa fa-search"></i> Search
								</button>
							</security:authorize>
							<security:authorize access="hasRole('${form_code}_${search}')">
								<button class="btn btn-success" type="submit" tooltip="Search"
									ng-click="onLatestRates(quotatMlo)">
									<i class="fa fa-search"></i> Latest Rates On File
								</button>
							</security:authorize>
							<security:authorize access="hasRole('${form_code}_${search}')">
								<button class="btn btn-success" type="submit" tooltip="Search"
									ng-click="onValidTodayRates(quotatMlo)">
									<i class="fa fa-search"></i> All Valid Quotes as on Today
								</button>
							</security:authorize>

							<button type="button" class="btn btn-info" tooltip="Reset"
								ng-click="clearalldata()">
								<i class="fa fa-undo"></i> Reset
							</button>
							<div class="btn-info"></div>
							<a id="tbPdfExport" stype="display:none"
								href="filePath/QuotationForMlo.xlsx"
								download="QuotationForMlo.xlsx"></a> <a id="tbPdfExport"
								stype="display:none" href="filePath/QuotationForMlo.xlsx"
								download="LatestRates.xlsx"></a>

						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>

