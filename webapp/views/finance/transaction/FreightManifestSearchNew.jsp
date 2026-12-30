<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md" ng-init="getDropdownvalue()">
	<div class="panel panel-default panel-default-form">
		<!--   <div class="panel-heading panel-heading-form font-bold"> -->
		<div class="wrapper-md">
			<div class="panel panel-default panel-default-form">
				<%@include file="/views/layout/panel-header-form.jsp"%>
				<div class="panel-body">
					<form class="form-horizontal" name="freightManifestForm"
						role="form" novalidate>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
								<div class="form-group form-group-label-left">
										<label class="col-md-4 col-md-offset-1 control-label">Service</label>
										<!-- <div class="col-md-7">
											<selectivity list="sectorList"
												property="freightManifest.sectorId" id="sectorId"
												friendly-name="Service" form-name="freightManifestForm"></selectivity>
										</div> -->
										<div class="col-md-7 inputGroupContainer">
											<select ng-model="freightManifest.lsector"
												multiple="multiple" id="sectorId" name="sectorId"
												ng-options="option.id as option.text for option in sectorList">
											</select>
										</div>
									</div>

									<div class="form-group form-group-label-left">
										<label class="col-md-4 col-md-offset-1 control-label">Customer</label>
										<!-- <div class="col-md-7">
											<selectivity list="mloList" property="freightManifest.mloId"
												id="mloId" friendly-name="Customer"
												form-name="freightManifestForm"></selectivity>
										</div> -->
										<div class="col-md-7 inputGroupContainer">
											<select ng-model="freightManifest.lmlo" multiple="multiple"
												id="mloId" name="mloId"
												ng-options="option.id as option.text for option in mloList">
											</select>
										</div>
									</div>
									<div class="form-group form-group-label-left">
										<label class="col-md-4 col-md-offset-1 control-label">Slot
											A/C</label>
										<!-- <div class="col-md-7">
											<selectivity list="slotList"
												property="freightManifest.slotId" id="slotId"
												friendly-name="Slot A/C" form-name="freightManifestForm"></selectivity>
										</div> -->
										<div class="col-md-7 inputGroupContainer">
											<select ng-model="freightManifest.lslot"
												multiple="multiple" id="slotId" name="slotId"
												ng-options="option.id as option.text for option in slotList">
											</select>
										</div>
									</div>
									<div class="form-group form-group-label-left">
										<label for="inputPassword" class="control-label col-md-5">Sailing
											From Date </label>
										<div class="col-md-7">
											<div class="input-group input-append date"
												id="sailing_from_date">
												<input type="text" class="form-control input-sm"
													placeholder="dd/mm/yyyy"
													ng-model="freightManifest.sailingFromDate"
													name="sailingFromDate" id="sailingFromDate"> <span
													class="input-group-addon add-on"> <span
													class="glyphicon glyphicon-calendar"></span>
												</span>
											</div>
										</div>
									</div>

									<div class="form-group form-group-label-left">
										<label for="inputPassword" class="control-label col-md-5">Voucher
											From Date </label>
										<div class="col-md-7">
											<div class="input-group input-append date"
												id="voucher_from_date">
												<input type="text" class="form-control input-sm"
													placeholder="dd/mm/yyyy"
													ng-model="freightManifest.voucherFromDate"
													name="voucherFromDate" id="voucherFromDate"> <span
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
									<div class="form-group form-group-label-left">
										<label class="col-md-4 col-md-offset-1 control-label">Vessel</label>
										<!-- <div class="col-md-7">
											<selectivity list="vesselList"
												property="freightManifest.vesselId" id="vesselId"
												friendly-name="Vessel" form-name="freightManifestForm"></selectivity>
										</div> -->
										<div class="col-md-7 inputGroupContainer">
											<select ng-model="freightManifest.lvessel"
												multiple="multiple" id="vesselId" name="vesselId"
												ng-options="option.id as option.text for option in vesselList">
											</select>
										</div>
									</div>
									<div class="form-group form-group-label-left">
										<label class="col-md-4 col-md-offset-1 control-label">POL</label>
										<!-- <selectivity list="polList" property="freightManifest.pol" id="pol" object="podObj" friendly-name="POL" form-name = "freightManifestForm"></selectivity> -->
										<div class="col-md-7 inputGroupContainer">
											<select ng-model="freightManifest.polList"
												multiple="multiple" id="pol" name="pol"
												ng-options="option.id as option.id for option in polList">
											</select>
										</div>
									</div>
									<div class="form-group form-group-label-left">
										<label class="col-md-4 col-md-offset-1 control-label">Sub
											Slot</label>
										<!-- <div class="col-md-7">
											<selectivity list="subSlotList"
												property="freightManifest.subSlotCode" id="subSlotCode"
												friendly-name="Sub Slot" form-name="freightManifestForm"></selectivity>
										</div> -->
										<div class="col-md-7 inputGroupContainer">
											<select ng-model="freightManifest.lsubslot"
												multiple="multiple" id="subSlotCode" name="subSlotCode"
												ng-options="option.id as option.text for option in subSlotList">
											</select>
										</div>
									</div>
									<div class="form-group form-group-label-left">
										<label for="inputPassword" class="control-label col-md-5">Sailing
											To Date </label>
										<div class="col-md-7">
											<div class="input-group input-append date"
												id="sailing_to_date">
												<input type="text" class="form-control input-sm"
													placeholder="dd/mm/yyyy"
													ng-model="freightManifest.sailingToDate"
													name="sailingToDate" id="sailingToDate"> <span
													class="input-group-addon add-on"> <span
													class="glyphicon glyphicon-calendar"></span>
												</span>
											</div>
										</div>
									</div>
									<div class="form-group form-group-label-left">
										<label for="inputPassword" class="control-label col-md-5">Voucher
											To Date </label>
										<div class="col-md-7">
											<div class="input-group input-append date"
												id="voucher_to_date">
												<input type="text" class="form-control input-sm"
													placeholder="dd/mm/yyyy"
													ng-model="freightManifest.voucherToDate"
													name="voucherToDate" id="voucherToDate"> <span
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
									
									<div class="form-group form-group-label-left">
										<label class="col-md-4 col-md-offset-1 control-label">Voyage</label>
										<!-- <div class="col-md-7">
											<selectivity list="voyageList"
												property="freightManifest.voyageNo" id="voyageNo"
												friendly-name="Voyage" form-name="freightManifestForm"></selectivity>
										</div> -->
										<div class="col-md-7 inputGroupContainer">
											<select ng-model="freightManifest.lvoyage"
												multiple="multiple" id="voyageNo" name="voyageNo"
												ng-options="option.id as option.text for option in voyageList">
											</select>
										</div>
									</div>
									
									
									<div class="form-group form-group-label-left">
										<label class="col-md-4 col-md-offset-1 control-label">POD</label>
										<div class="col-md-7 inputGroupContainer">
											<select ng-model="freightManifest.podList"
												multiple="multiple" id="pod" name="pod"
												ng-options="option.id as option.id for option in podList">
											</select>
										</div>
									</div>





								</fieldset>
							</div>
						</div>

						<div class="form-actions">
							<div class="row">
								<div class="col-md-12">
									<div class="col-md-1">

										<span class="padding-left-10"> <a
											class="btn btn-success btn-sm"
											data-ng-click="helpVideo('Freight_Manifest','Freight Manifest Help')">Help
												video</a>
										</span>
									</div>
									<div class="excel"></div>
									<security:authorize access="hasRole('${form_code}_${search}')">
										<button class="btn btn-success" type="button" id="search"
											ng-model="search"
											ng-click="viewFreightManifestReport(freightManifestForm,freightManifest)">
											<!--  ng-disabled="validated && freightManifestForm.$pristine || freightManifestForm.$dirty && freightManifestForm.$invalid" -->
											<i class="fa fa-search"></i> Search
										</button>
									</security:authorize>
									<a id="freightManifestExcelLink" stype="display:none"
										href="filePath/FreightManifest.xlsx"
										download="FreightManifest.xlsx"></a> <a
										id="freightManifestExcelRightsLink" stype="display:none"
										href="filePath/FreightManifestRights.xlsx"
										download="FreightManifestRights.xlsx"></a> <a
										id="fMCustomerWiseExcelLink" stype="display:none"
										href="filePath/FreightManifest-CustomerWise.xlsx"
										download="FreightManifest-CustomerWise.xlsx"></a>
									<security:authorize access="hasRole('${form_code}_${export}')">
										<button class="btn btn-primary" ng-click="exportExcel()" ng-disabled="isExportingData">Export
											Excel</button>
									</security:authorize>

									<!--export excel with Rights -->
									<security:authorize access="hasRole('${form_code}_${advice}')">
										<button class="btn btn-warning" ng-click="exportExcelRights()" 
										style="color: black !important;">Export
											Excel (Break Up Amount)</button>
									</security:authorize>
									<security:authorize access="hasRole('${form_code}_${export}')">
										<button class="btn btn-primary"
											ng-click="excelExportCustomerWise()" ng-disabled="isCustomerWiseExporting">Export Excel 
											Customer Wise</button>
									</security:authorize>
									<button class="btn btn-info" type="reset" id="reset"
										ng-click="resetFM()" ng-model="cancel">
										<i class="fa fa-undo"></i> Reset
									</button>
								</div>
							</div>
						</div>
					</form>
				</div>
			</div>
		</div>
	</div>
</div>
