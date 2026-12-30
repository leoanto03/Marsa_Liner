<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		 <input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" novalidate name="vesselwiseaudreport">

				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-4 control-label">VESSEL</label>
								<div class="col-md-8">

									<selectivity list="vesselList" property="auditrept.vessel"
										id="vessel_id" ng-model="auditrept.vessel" name="vessel_id"
										validation="required" friendly-name="VESSEL"
										form-name="vesselwiseaudreport"></selectivity>


								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">POL</label>
								<div class="col-md-8">

									<selectivity list="port" property="auditrept.pol" id="pol_id"
										ng-model="auditrept.pol" name="pol_id" friendly-name="POL"
										form-name="vesselwiseaudreport"></selectivity>



								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">CUSTOMER</label>
								<div class="col-md-8">


									<selectivity list="mlomaster" property="auditrept.mlo"
										id="mlo_id" ng-model="auditrept.mlo" name="mlo_id"
										friendly-name="CUSTOMER" form-name="vesselwiseaudreport"></selectivity>


								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-4 control-label">INVOICE FROM</label>
								<div class="col-md-8">
									<div class="input-group input-append date" id="invoiceValidFromDate">
										<input type="text" class="form-control input-sm"
											name="invoiceValidFrom" id="invoiceValidFrom"
											ng-model="auditrept.invoiceValidFrom" placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>

								</div>
							</div>
							
						</fieldset>
					</div>

					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-4 control-label">VOYAGE</label>
								<div class="col-md-8">

									<selectivity list="voyageList" property="auditrept.voyage"
										id="voyage_id" ng-model="auditrept.voyage" name="voyage_id"
										validation="required" friendly-name="VOYAGE"
										form-name="vesselwiseaudreport"></selectivity>

								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">POD</label>
								<div class="col-md-8">

									<selectivity list="port" property="auditrept.pod" id="pod_id"
										ng-model="auditrept.pod" name="pod_id" friendly-name="POD"
										form-name="vesselwiseaudreport"></selectivity>

								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">SLOT</label>
								<div class="col-md-8">


									<selectivity list="slotacs" property="auditrept.slotac"
										id="slotac_id" ng-model="auditrept.slotac" name="slotac_id"
										friendly-name="POD" form-name="vesselwiseaudreport"></selectivity>

								</div>
							</div>
							
								<div class="form-group">
								<label class="col-md-4 control-label">INVOICE TO</label>
								<div class="col-md-8">
									<div class="input-group input-append date" id="invoiceValidToDate">
										<input type="text" class="form-control input-sm"
											name="invoiceValidTo" id="invoiceValidTo"
											ng-model="auditrept.invoiceValidTo" placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>

								</div>
							</div>
							
						</fieldset>
					</div>

					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-4 control-label">VALID FROM</label>
								<div class="col-md-7">
									<div class="input-group input-append date" id="validFromDate">
										<input type="text" class="form-control input-sm"
											name="validFrom" id="validFrom"
											ng-model="auditrept.validFrom" placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>

								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">VALID TO</label>
								<div class="col-md-7">
									<div class="input-group input-append date" id="validToDate">
										<input type="text" class="form-control input-sm"
											name="validTo" id="validTo" ng-model="auditrept.validTo"
											placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>

								</div>
							</div>

						</fieldset>
					</div>
				
				</div>


				<div class="form-actions">
					<div class="row">
						<!-- <div class="col-md-12 "> -->
							<security:authorize access="hasRole('${form_code}_${search}')">
								<button class="btn btn-success" type="submit" tooltip="Search"
									ng-click="onSearch(vesselwiseaudreport)">
									<i class="fa fa-search"></i> Submit
								</button>
							</security:authorize>
							<!-- <button id="exportXl" class="btn btn-success"
				data-ng-click="exportData(auditrept);"
				type="button">
				<i class="fa"></i> Export Excel
			</button> -->
								 <button type="button" id="exportXl" class="btn btn-info"	ng-click="exportData(auditrept)"> 	
								
									<i class="fa"></i> Excel Export
								</button> 
							<button type="reset" class="btn btn-danger" tooltip="Reset">
								<i class="fa fa-undo"></i> Reset
							</button>
							<security:authorize access="hasRole('${form_code}_${search}')">
								<button type="button" class="btn btn-default"
									tooltip="INVOICE RECONCILIATION"
									ng-click="onInvoiceSearch(auditrept)">
									<i class="fa"></i> Invoice Reconciliation
								</button>
							</security:authorize>
							
							<button type="button" class="btn btn-info"
									tooltip="INVOICE RECONCILIATION"
									ng-click="onInvoiceExport(auditrept)">
									<i class="fa"></i> Invoice Reconciliation Excel Export
								</button>
								<div class="excel"></div>
								
							<button type="button" class="btn btn-info"
									tooltip="INVOICE RECONCILIATION"
									ng-click="onInvoiceDateExport(auditrept)" style="margin-top: 10px;">
									<i class="fa"></i> Invoice Reconciliation With Invoice date
								</button>
								<div class="excel1"></div>	
					<!-- 	</div> -->
					</div>
				</div>
			</form>
		</div>
	</div>
</div>

