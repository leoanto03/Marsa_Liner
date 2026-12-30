<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<%--  <div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%> --%>
			<ol class="breadcrumb padding-left-0">
				<li><a>Pricing </a></li>
				<li><a>Reports</a></li>
				<li>Quotation v/s General Tariff Report</li>
			</ol>
		</div>
		<div class="panel-body">
			<form class="form-horizontal">
				<div class="row book-widget-row">
					<input type="hidden" value="${form_code}" id="form_code_id">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Customer</label>
								<div class="col-md-7">
									<selectivity list="mlomaster"
										property="freightReport.mloshtname" id="mlo_id"
										ng-model="freightReport.mloshtname" name="mlo_id"></selectivity>
								</div>
							</div>

						</fieldset>
					</div>
					
					<div class="col-sm-12 col-md-4 col-lg-4">
                      	<div class="form-group form-group-label-left">
                         <label class="col-md-4 col-md-offset-1 control-label">Sector</label>
                          <div class="col-md-7">
                           <select id="sectorid" multiple="multiple" name="sector"
										ng-model="freightReport.lsector"
										ng-options="option.id for option in sectorList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in sectorList"
											value="{{getpolId(option)}}"
											data-ng-bind-template="{{option.sector}}"></option>
									</select> 
<!-- 									<selectivity list="sectorList" property="freightReport.sector" -->
<!-- 										id="sectorid" name="sector" ng-model="freightReport.sector" friendly-name="Sector" ></selectivity> -->
                         </div>
                        </div>
                        </div>
                        
					<div class="col-sm-12 col-md-4 col-lg-4" style="padding-bottom: 1%;">
						<fieldset>
							<div class="form-group">
							<label class="col-md-4 col-md-offset-1 control-label"> Date Range Based On </label>
							<div class="col-md-7">
								<div class="radio radio-inline" style="padding-left: 0px;">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0"
										ng_model="freightReport.bason"
										ng-disabled="disabled" value="CRD" name="bason"
										checked="checked"> <i></i> Created Date
									</label>
								</div>
								<div class="radio radio-inline">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0"
										ng_model="freightReport.bason"
										ng-disabled="disabled" value="VP" name="bason"
										checked="checked"> <i></i> Validity Period
									</label>
								</div>
							</div>
						</div>
						</fieldset>
					</div>
					
					<div class="col-sm-12 col-md-4 col-lg-4">
                      	<div class="form-group form-group-label-left">
                         <label class="col-md-4 col-md-offset-1 control-label">POL ISO</label>
                          <div class="col-md-7">
                          <select id="poliso_id" multiple="multiple" name="polIso"
										ng-model="freightReport.lpoliso"
										ng-options="option.id for option in portpolIsoList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in portpolIsoList"
											value="{{getpolId(option)}}"
											data-ng-bind-template="{{option.poliso}}"></option>
									</select>
                         </div>
                        </div>
                        </div>
                         <div class="col-sm-12 col-md-4 col-lg-4">
                      	<div class="form-group form-group-label-left">
                         <label class="col-md-4 col-md-offset-1 control-label">POD ISO</label>
                          <div class="col-md-7">
                          <select id="podiso_id" multiple="multiple" name="podIso"
										ng-model="freightReport.lpodiso"
										ng-options="option.id for option in portpodIsoList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in portpodIsoList"
											value="{{getpolId(option)}}"
											data-ng-bind-template="{{option.podiso}}"></option>
									</select>
                         </div>
                        </div>
                        </div>
                        
                        
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label  vessel-text" ng-if="freightReport.bason=='VP'">Valid
									From </label>
									<label class="col-md-5 control-label  vessel-text" ng-if="freightReport.bason=='CRD'">Created Date
									From </label>
								<div class="col-md-7">
									<ng-bs3-datepicker data-ng-model="freightReport.frmDate"
										id="fromDate" />
								</div>
							</div>
						</fieldset>
					</div>
                        
					 <div class="col-sm-12 col-md-4 col-lg-4">
                      	<div class="form-group form-group-label-left">
                         <label class="col-md-4 col-md-offset-1 control-label">POL</label>
                          <div class="col-md-7">
                          <select id="pol" multiple="multiple" name="pol"
										ng-model="freightReport.lpol"
										ng-options="option.id for option in polList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in polList"
											value="{{getpolId(option)}}"
											data-ng-bind-template="{{option.pol}}"></option>
									</select>
                         </div>
                        </div>
                        </div>

					<div class="col-sm-12 col-md-4 col-lg-4">
						<div class="form-group form-group-label-left">
							<label class="col-md-4 col-md-offset-1 control-label">POD</label>
							<div class="col-md-7">
								<select id="fpod" multiple="multiple" name="fpod"
										ng-model="freightReport.lfpod"
										ng-options="option.id for option in fpodList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in fpodList"
											value="{{getfpodId(option)}}"
											data-ng-bind-template="{{option.pod}}"></option>
									</select>
							</div>
						</div>
					</div>

					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label  vessel-text" ng-if="freightReport.bason=='VP'">Valid
									To</label>
									<label class="col-md-5 control-label  vessel-text" ng-if="freightReport.bason=='CRD'">Created Date
									To </label>
								<div class="col-md-7">
									<ng-bs3-datepicker data-ng-model="freightReport.toDate"
										id="fromDate" />
								</div>
							</div>
						</fieldset>
					</div>
					
				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12 ">
							<security:authorize access="hasRole('${form_code}_${export}')">
								<button class="btn btn-primary" type="button"
									class="btn btn-success" ng-click="exportData()">
									<i class="fa fa-export"></i> Export Excel
								</button>
								<button class="btn btn-primary" type="button" style="background-color: forestgreen !important;"
									class="btn btn-success" ng-click="exportDataOneOff()">
									<i class="fa fa-export"></i> Export Excel <b>(ONE OFF)</b>
								</button>
							</security:authorize>
							<div class="excel"></div>
							<!-- <a id="tbExport" stype="display:none"
								href="filePath/filename" download="filename"></a>
								<a id="tbPdfExport" stype="display:none"
								href="filePath/CustomerTariff.pdf" download="CustomerTariff.pdf"></a> -->
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>