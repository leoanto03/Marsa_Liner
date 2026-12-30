<style>
.ui-select-bootstrap .pull-left {
	float: left !important;
}

.ngdialog-content {
	width: 50% !important;
	bottom: 160px !important;
	margin: 0 auto !important;
}
</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form name="quotationForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group ">
								<label class="col-md-5 control-label">Customer</label>
								<div class="col-md-7">

									<div class="input-group">
										<selectivity list="mloList" property="quotation.mloCode"
											id="mlo_id" ng-model="quotation.mloCode" name="mlo_id"
											validation="required" friendly-name="CUSTOMER"
											form-name="quotationForm" disabled="disabled"></selectivity>
										<span class="input-group-btn ">
											<button class="btn btn-info input-sm" type="button"
												ng-click="clearData('MLO')" style="margin-top: -4px">
												<i class="fa fa-times"></i>
											</button>
										</span>
									</div>


									<!--  <ui-select ng-model="quotation.mloCode" ng-disabled="disabled" appendToBody="true" validation="required" ui-select-required name="mlo_id" id="mlo_id"
          friendly-name="CUSTOMER"> <ui-select-match placeholder="Select a mlo...">{{$select.selected.text}}</ui-select-match> <ui-select-choices
          repeat="mlo.id as mlo in mloList | propsFilter: {id: $select.search,text: $select.search, mloName: $select.search}">
         <div class="col-md-12 col-sm-12 col-lg-12 pt-lr-0">
          <div class="col-md-4 pull-left pt-lr-1" ng-bind-html="mlo.text | highlight: $select.search"></div>
          <div class="col-md-8 pull-left pt-lr-1" ng-bind-html="mlo.mloName | highlight: $select.search"></div>
         </div>
         </ui-select-choices>
         <div></div>
         </ui-select> -->
								</div>
							</div>
							<div class="form-group ">
								<label class="col-md-5 control-label">Date of Issue</label>
								<div class="col-md-7 ">
									<input type="text" class="form-control input-sm"
										name="dataOfIssues" id="dataOfIssues"
										ng-model="quotation.dataOfIssues" disabled
										friendly-name="Date of Issue" disabled="disabled" />
								</div>
							</div>
						<!-- 	<div class="form-group"
								ng-show="quotation.quotationType == 'ONEOFF'">
								<label class="col-md-5 control-label">Vessel</label>
								<div class="col-md-7">
								  <div class="input-group">
									<selectivity list="vesselList" property="quotation.vessel"
										id="vessel_id" ng-model="quotation.vessel" name="vessel_id"
										friendly-name="VESSEL" form-name="quotationForm"
										disabled="disabled"></selectivity>
									<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-click="clearData('VESSEL')" style="margin-top: -4px">
											<i class="fa fa-times"></i>
										</button>
									</span>
									</div>
								</div>
							</div> -->
							
								<div class="form-group" ng-if ="isccat && userDetails.agent"
								ng-show="quotation.quotationType == 'ONEOFF'">
								<label class="col-md-5 control-label">Vessel</label>
								<div class="col-md-7">
								  <div class="input-group">
									<selectivity list="vesselList" property="quotation.vessel"
										id="vessel_id" ng-model="quotation.vessel" name="vessel_id"
										friendly-name="VESSEL" form-name="quotationForm"
										disabled="true"></selectivity>
									<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-click="clearData('VESSEL')" style="margin-top: -4px">
											<i class="fa fa-times"></i>
										</button>
									</span>
									</div>
								</div>
							</div>
							
							<div class="form-group" ng-if ="!isccat && userDetails.agent"
								ng-show="quotation.quotationType == 'ONEOFF'">
								<label class="col-md-5 control-label">Vessel</label>
								<div class="col-md-7">
								  <div class="input-group">
									<selectivity list="vesselList" property="quotation.vessel"
										id="vessel_id" ng-model="quotation.vessel" name="vessel_id"
										friendly-name="VESSEL" form-name="quotationForm"
										disabled="disabled"></selectivity>
									<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-click="clearData('VESSEL')" style="margin-top: -4px">
											<i class="fa fa-times"></i>
										</button>
									</span>
									</div>
								</div>
							</div>
							
							<div class="form-group" ng-if ="!userDetails.agent"
								ng-show="quotation.quotationType == 'ONEOFF'">
								<label class="col-md-5 control-label">Vessel</label>
								<div class="col-md-7">
								  <div class="input-group">
									<selectivity list="vesselList" property="quotation.vessel"
										id="vessel_id" ng-model="quotation.vessel" name="vessel_id"
										friendly-name="VESSEL" form-name="quotationForm"
										disabled="disabled"></selectivity>
									<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-click="clearData('VESSEL')" style="margin-top: -4px">
											<i class="fa fa-times"></i>
										</button>
									</span>
									</div>
								</div>
							</div>
							 <div class="form-group"
								ng-show="quotation.quotationType == 'ONEOFF'">
								<label class="col-md-5 control-label">TEUS</label>
								<div class="col-md-7">								   
									<!-- <input type="text" ng-if ="isccat && userDetails.agent"
									ng-model="quotation.teus" id="teus"  disabled ="true"
									class="form-control input-sm text-right" > -->
									
									 <input type="text" ng-if ="isccat && userDetails.agent" text-align="right" placeholder="0.00"
									class="text-right form-control input-sm pull-right"
									name="teus" ng-model="quotation.teus" ng-disabled="disabled"
									id="teus" friendly-name="Teus"
									ng-pattern-restrict="^\d+(?:\.\d{0,2})?$">
									
									<!-- <input type="text" ng-if ="!isccat && userDetails.agent"
									ng-model="quotation.teus" id="teus"  
									class="form-control input-sm text-right" > --> 
									
									 <input type="text" ng-if ="!isccat && userDetails.agent text-align="right" placeholder="0.00"
									class="text-right form-control input-sm pull-right"
									name="teus" ng-model="quotation.teus"
									id="teus" friendly-name="Teus"
									ng-pattern-restrict="^\d+(?:\.\d{0,2})?$">
									 
									<!--  <input type="text" ng-if ="!userDetails.agent"
									ng-model="quotation.teus" id="teus"  
									class="form-control input-sm text-right" >  -->
									
									 <input type="text" ng-if ="!userDetails.agent" text-align="right" placeholder="0.00"
									class="text-right form-control input-sm pull-right"
									name="teus" ng-model="quotation.teus"
									id="teus" friendly-name="Teus"
									ng-pattern-restrict="^\d+(?:\.\d{0,2})?$">
									 
									 
									</div>
								</div>
							
							<div class="form-group" ng-if ="isccat && userDetails.agent"
								ng-show="quotation.quotationType == 'TENDER'">
								<label class="col-md-5 control-label">Tender Share</label>
								<div class="col-md-7">								   
									<input type="text"
									ng-model="quotation.tendershare" id="tendershare" ng-disabled="true"
									class="form-control input-sm text-right"> 
									 
									</div>
								</div>
								
							<div class="form-group" ng-if ="!isccat && userDetails.agent"
								ng-show="quotation.quotationType == 'TENDER'">
								<label class="col-md-5 control-label">Tender Share</label>
								<div class="col-md-7">								   
									<input type="text"
									ng-model="quotation.tendershare" id="tendershare" ng-disabled="disabled"
									class="form-control input-sm text-right"> 
									 
									</div>
								</div>
								
								
									<div class="form-group" ng-if ="!userDetails.agent"
								ng-show="quotation.quotationType == 'TENDER'">
								<label class="col-md-5 control-label">Tender Share</label>
								<div class="col-md-7">								   
									<input type="text"
									ng-model="quotation.tendershare" id="tendershare" ng-disabled="disabled"
									class="form-control input-sm text-right"> 
									 
									</div>
								</div>
								
								<div class="form-group" >
								<label class="col-md-5 control-label">WO NO.</label>
								<div class="col-md-7">
									<input type="text" ng-model="quotation.woNo" id="woNo"
										class="form-control input-sm text-right">

								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group ">
								<label class="col-md-5 control-label">Currency</label>
								<div class="col-md-7">
									<div class="input-group">
										<selectivity list="currencyList"
											property="quotation.currencyCode" id="currency_id"
											ng-model="quotation.currencyCode" name="currencyCode"
											validation="required" friendly-name="Currency"
											form-name="quotationForm" disabled="disabled"></selectivity>
										<span class="input-group-btn ">
											<button class="btn btn-info input-sm" type="button"
												ng-click="clearData('CURRENCY')" style="margin-top: -4px">
												<i class="fa fa-times"></i>
											</button>
										</span>
									</div>
								</div>
							</div>
							<div class="form-group ">
								<label for="inputPassword" class="col-md-5 control-label">Quotation
									Type</label>
								<div class="col-md-7">
								  <div class="input-group">
									<selectivity list="quotationTypeList"
										property="quotation.quotationType" id="quotationType_id"
										name="quotationType_id" ng-model="quotation.quotationType"
										object="quotationType" friendly-name="Quotation Type"
										validation="required" form-name="quotationForm"
										disabled="disabled"></selectivity>

									<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-click="clearData('QUOTTYPE')" style="margin-top: -4px">
											<i class="fa fa-times"></i>
										</button>
									</span>
									</div>
								</div>
							</div>
							<div class="form-group"  ng-if ="isccat && userDetails.agent" 
								ng-show="quotation.quotationType == 'ONEOFF'">
								<label class="col-md-5 control-label">Voyage</label>
								<div class="col-md-7">
								  <div class="input-group">
									<selectivity list="voyageList" property="quotation.voyage"
										id="voyage_id" ng-model="quotation.voyage" name="voyage_id"
										friendly-name="VOYAGE" form-name="quotationForm"
										disabled="true"></selectivity>

									<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-click="clearData('VOYAGE')" style="margin-top: -4px">
											<i class="fa fa-times"></i>
										</button>
									</span>
									</div>
								</div>

							</div>
							
							
							<div class="form-group"  ng-if ="!isccat && userDetails.agent" 
								ng-show="quotation.quotationType == 'ONEOFF'">
								<label class="col-md-5 control-label">Voyage</label>
								<div class="col-md-7">
								  <div class="input-group">
									<selectivity list="voyageList" property="quotation.voyage"
										id="voyage_id" ng-model="quotation.voyage" name="voyage_id"
										friendly-name="VOYAGE" form-name="quotationForm"
										disabled="disabled"></selectivity>

									<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-click="clearData('VOYAGE')" style="margin-top: -4px">
											<i class="fa fa-times"></i>
										</button>
									</span>
									</div>
								</div>

							</div>
							
								<div class="form-group"  ng-if ="!userDetails.agent" 
								ng-show="quotation.quotationType == 'ONEOFF'">
								<label class="col-md-5 control-label">Voyage</label>
								<div class="col-md-7">
								  <div class="input-group">
									<selectivity list="voyageList" property="quotation.voyage"
										id="voyage_id" ng-model="quotation.voyage" name="voyage_id"
										friendly-name="VOYAGE" form-name="quotationForm"
										disabled="disabled"></selectivity>

									<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-click="clearData('VOYAGE')" style="margin-top: -4px">
											<i class="fa fa-times"></i>
										</button>
									</span>
									</div>
								</div>

							</div>
							
							<div class="form-group"
								ng-show="quotation.quotationType == 'ONEOFF'">
								<label class="col-md-5 control-label">Projected Volume</label>
								<div class="col-md-7">								   
									<input type="text" ng-if ="isccat && userDetails.agent"
									ng-model="quotation.projVolume" id="projVolume"  disabled ="true"
									class="form-control input-sm text-right" >
									
									<input type="text" ng-if ="!isccat && userDetails.agent"
									ng-model="quotation.projVolume" id="projVolume"  
									class="form-control input-sm text-right" > 
									 
									 <input type="text" ng-if ="!userDetails.agent"
									ng-model="quotation.projVolume" id="projVolume"  
									class="form-control input-sm text-right" > 
									 
									 
									</div>
								</div>
							
							<div class="form-group ">
								<label for="inputPassword" class="col-md-5 control-label">Sub
									Slot</label>
								<div class="col-md-7">
								  <div class="input-group">
									<selectivity list="slotList" ng-if ="isccat && userDetails.agent"
										property="quotation.subslot" id="subslot_id"
										name="subslot_id" ng-model="quotation.subslot"
										object="subslot" friendly-name="Sub Slot"
										 form-name="quotationForm"
										disabled="true"></selectivity>
										
										<selectivity list="slotList" ng-if ="!isccat && userDetails.agent"
										property="quotation.subslot" id="subslot_id"
										name="subslot_id" ng-model="quotation.subslot"
										object="subslot" friendly-name="Sub Slot"
										 form-name="quotationForm"
										disabled="disabled"></selectivity>
										
										
										<selectivity list="slotList" ng-if ="!userDetails.agent"
										property="quotation.subslot" id="subslot_id"
										name="subslot_id" ng-model="quotation.subslot"
										object="subslot" friendly-name="Sub Slot"
										 form-name="quotationForm"
										disabled="disabled"></selectivity>
										

									<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-click="clearData('SLOTTYPE')" style="margin-top: -4px">
											<i class="fa fa-times"></i>
										</button>
									</span>
									</div>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Freight Status</label>
								<div class="col-md-7 ">
									<label class="control-label">SOC</label>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Exchange Rate</label>
								<div class="col-md-7">
									<label class="control-label">1</label>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<div class="form-group">
							<label class="col-md-6 control-label">Payment Terms</label>
							<div class="col-md-5">
								<label class="control-label">{{quotation.paymentTerms}}</label>
							</div>
						</div>
							<!-- <div class="form-group ">
								<label class="col-md-5 control-label">Email</label>
								<div class="col-md-7 ">
								
								  <input type="text" class="form-control input-sm" ng-if ="isccat && userDetails.agent"
								  ng-model="quotation.custEmailId"  validation="required" id="custEmailId"
	          friendly-name="Email" name="custEmailId" disabled="true">
	          
	           <input type="text" class="form-control input-sm" ng-if ="!isccat && userDetails.agent"
	           ng-model="quotation.custEmailId"  validation="required" id="custEmailId"
	          friendly-name="Email" name="custEmailId">
	          
	           <input type="text" class="form-control input-sm"  ng-if ="!userDetails.agent"
	           ng-model="quotation.custEmailId"  validation="required" id="custEmailId"
	          friendly-name="Email" name="custEmailId">
									
								</div>
							</div> -->

							<div class="form-group">
								<label class="col-md-5 control-label">Container Type</label>
								<div class="col-md-7">
									<div class="input-group">
										<selectivity list="containerTypeList"
											property="quotation.containerType" id="containerType_id"
											ng-model="quotation.containerType" name="containerType_id"
											friendly-name="containerType" form-name="quotationForm"
											disabled="disabled"></selectivity>

										<span class="input-group-btn ">
											<button class="btn btn-info input-sm" type="button"
												ng-click="clearData('ContainerType')"
												style="margin-top: -4px">
												<i class="fa fa-times"></i>
											</button>
										</span>
									</div>
								</div>

							</div>
							
							<div class="form-group">
								<label class="col-md-5 control-label">Container Type for Billing Terms</label>
								<div class="col-md-7">
								  <div class="input-group">
										<selectivity list="containerTypeBillingList" property="quotation.containerTypeBilling"
											id="containerType_id_Billing" ng-model="quotation.containerTypeBilling" name="containerType_id_Billing"
											friendly-name="containerTypeBilling" form-name="quotationForm"
											disabled="disabled">
										</selectivity>
										<span class="input-group-btn ">
											<button class="btn btn-info input-sm" type="button"
												ng-click="clearData('containerTypeBilling')" style="margin-top: -4px">
												<i class="fa fa-times"></i>
											</button>
										</span>
									</div>
								</div>
							</div>
					
					</div>
				</div>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-6 col-lg-6">
					
					<div class="form-group" >							
							<label class="col-md-3 control-label">File Upload </label>
								<div class="col-md-7">
								<div class="input-group">
								 <input type="file" class="form-control btn-primary" name="excelfile"
								  onchange="angular.element(this).scope().uploadFile(this)" />
								  
								  	<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-click="adduploadfiles()" data-toggle="tooltip" title="Add File">
											<i class="fa fa-plus"></i>
										</button>
									</span>
									</div>
								</div>
							</div>
					</div>
					<div class="col-sm-12 col-md-6 col-lg-6">
						<div class="" ng-repeat="(tIndex, filelist) in quotation.files">
								<a id="tbnewExport{{tIndex}}" style="display: none"
											href="{{filelist.filepath}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											<div ng-if="filelist.quotation!=''">
											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)" style="color:green">{{filelist.filename}}</a>
											</div>
											
											<div ng-if="filelist.quotation==''">
											{{tIndex+1}} ) <a style="color:green">{{filelist.filename}}</a>
											<button class="btn btn-default input-sm" type="button"
											ng-click="deleteuploadfiles(filelist.filename)" data-toggle="tooltip" title="Delete file">
											<i class="fa fa-trash"></i>
										</button>
											</div>
							
							</div>
					</div>
					</div>
				<div class="" ng-repeat="(tIndex, table) in quotation.charges">
					<table class="table table-striped b-t b-light">
						<tr>
							<th colspan=1 class="width_1 text-center"></th>
							<th colspan=1 class="width_10 text-center">Terms Of Shipment</th>
							<th colspan=1 class="width_10 text-center">SERVICE</th>
							<th colspan=1 class="width_9 text-center">POL</th>
							<th colspan=1 class=" width_9 text-center">POD</th>
							<th colspan=1 class=" width_10 text-center">PAYER</th>						 
							<th colspan=1 class="width_13 text-center">VALID FROM</th>
							<th colspan=1 class="width_13 text-center">VALID TILL</th>
							<th colspan=1 class="width_1 text-center">T/S</th>						 
							<th colspan=1 class="width_1"></th>
							<th colspan=1 class="width_1"></th>
						</tr>
						<tbody ng-repeat="(trIndex, row) in table.chargesDetails"
							ng-controller="customerratereqtableCtrl">
							<tr>
								<td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.select" id="section{{trIndex}}"
										ng-disabled="row.disabled"> <i></i>
								</label></td>
								<td class=" width_10">
									<div class="row">
										<div class="col-xs-12">
											<selectivity list="termsofshipmentList" ng-if ="isccat && userDetails.agent"
												property="row.termsofshipment"
												id="termsofshipment{{trIndex}}"
												ng-model="row.termsofshipment" validation="required"
												name="termsofshipment{{trIndex}}"
												friendly-name="{{ 'Row' + ($index+1) + '(Terms Of Shipment )'}}"
												form-name="quotationForm" disabled="true"></selectivity>
												
												
												<selectivity list="termsofshipmentList" ng-if ="!isccat && userDetails.agent"
												property="row.termsofshipment"
												id="termsofshipment{{trIndex}}"
												ng-model="row.termsofshipment" validation="required"
												name="termsofshipment{{trIndex}}"
												friendly-name="{{ 'Row' + ($index+1) + '(Terms Of Shipment )'}}"
												form-name="quotationForm" disabled="row.disabled"></selectivity>
												
												
												<selectivity list="termsofshipmentList" ng-if ="!userDetails.agent"
												property="row.termsofshipment"
												id="termsofshipment{{trIndex}}"
												ng-model="row.termsofshipment" validation="required"
												name="termsofshipment{{trIndex}}"
												friendly-name="{{ 'Row' + ($index+1) + '(Terms Of Shipment )'}}"
												form-name="quotationForm" disabled="row.disabled"></selectivity>
										</div>
									</div>
								</td>
								<td class=" width_10" ng-if="companydetails.text =='C0003'">
								
								<selectivity list="sectorList" 
										property="row.service" id="service{{trIndex}}" validation="required"
										ng-model="row.service"  
										name="service{{trIndex}}"  
										friendly-name="{{ 'Row' + ($index+1) + '(Service)'}}"
										form-name="quotationForm" ></selectivity>
										
										</td>
										
										
										<td class=" width_10" ng-if="companydetails.text !='C0003'">
										<selectivity list="sectorList" ng-if ="isccat && userDetails.agent"
										property="row.service" id="service{{trIndex}}" 
										ng-model="row.service"  
										name="service{{trIndex}}"  
										friendly-name="{{ 'Row' + ($index+1) + '(Service)'}}"
										form-name="quotationForm" disabled="true"></selectivity>
										
										<selectivity list="sectorList" ng-if ="!isccat && userDetails.agent"
										property="row.service" id="service{{trIndex}}" 
										ng-model="row.service"  
										name="service{{trIndex}}"  
										friendly-name="{{ 'Row' + ($index+1) + '(Service)'}}"
										form-name="quotationForm" disabled="row.disabled"></selectivity>
										
										<selectivity list="sectorList" ng-if ="!userDetails.agent"
										property="row.service" id="service{{trIndex}}" 
										ng-model="row.service"  
										name="service{{trIndex}}"  
										friendly-name="{{ 'Row' + ($index+1) + '(Service)'}}"
										form-name="quotationForm" disabled="row.disabled"></selectivity>
										
										</td>
										
										
								<td class=" width_9">
								<selectivity list="row.polportList"  ng-if ="isccat && userDetails.agent"
										property="row.pol" id="pol{{trIndex}}" ng-model="row.pol"
										validation="required" name="pol{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(Pol)'}}"
										form-name="quotationForm" disabled="true"></selectivity>
										
								<selectivity list="row.polportList" ng-if ="!isccat && userDetails.agent"
										property="row.pol" id="pol{{trIndex}}" ng-model="row.pol"
										validation="required" name="pol{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(Pol)'}}"
										form-name="quotationForm" disabled="row.disabled"></selectivity>
										
								<selectivity list="row.polportList" ng-if ="!userDetails.agent"
										property="row.pol" id="pol{{trIndex}}" ng-model="row.pol"
										validation="required" name="pol{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(Pol)'}}"
										form-name="quotationForm" disabled="row.disabled"></selectivity>
										
										</td>
								<td class=" width_9">
								<selectivity list="row.portList" ng-if ="isccat && userDetails.agent"
										property="row.pod" id="pod{{trIndex}}" ng-model="row.pod"
										validation="required" name="pod{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(Pod)'}}"
										form-name="quotationForm" disabled="true"></selectivity>
										
											<selectivity list="row.portList" ng-if ="!isccat && userDetails.agent"
										property="row.pod" id="pod{{trIndex}}" ng-model="row.pod"
										validation="required" name="pod{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(Pod)'}}"
										form-name="quotationForm" disabled="row.disabled"></selectivity>
										
											<selectivity list="row.portList" ng-if ="!userDetails.agent"
										property="row.pod" id="pod{{trIndex}}" ng-model="row.pod"
										validation="required" name="pod{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(Pod)'}}"
										form-name="quotationForm" disabled="row.disabled"></selectivity>
										
										</td>
								<td class=" width_10" ng-if="companydetails.text!='C0001'">
					
										<selectivity list="quotation.payerList"
										property="row.payer" id="payer{{trIndex}}"
										ng-model="row.payer" validation="required"
										name="payer{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(Payer)'}}"
										form-name="quotationForm" disabled="row.disabled"></selectivity>
										
										
								</td>
									<td class=" width_10" ng-if="companydetails.text=='C0001'">
						  <selectivity list="quotation.payerList"
										property="row.payer" id="payer{{trIndex}}"
										ng-model="row.payer" 
										name="payer{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(Payer)'}}"
										form-name="quotationForm" disabled="row.disabled"></selectivity>
								</td>
							<!-- 	<td class=" width_9"><input type="text"
									ng-model="row.payment" id="payment{{trIndex}}" disabled
									class="form-control input-sm"></td> -->
									
							
								
								
								 <td class=" width_10" >
									<div class="input-group input-append date"
										id="subValidfromDate{{trIndex}}">
										<input type="text" class="form-control input-sm" ng-if ="userDetails.agent"
											name="subValidfrom{{trIndex}}" id="subValidfrom{{trIndex}}" friendly-name="{{ 'Row' + ($index+1) + '(VALID FROM)'}}"
											ng-model="row.subValidfroms" placeholder='dd/mm/yyyy'
											 ng-disabled="true" validation="date_picker" /> <span ng-if ="userDetails.agent"
											class="input-group-addon add-on"> <span  ng-if ="userDetails.agent"
											class="glyphicon glyphicon-calendar"></span>
										</span>
										
										
										
										
										<input type="text" class="form-control input-sm" ng-if ="!userDetails.agent"
											name="subValidfrom{{trIndex}}" id="subValidfrom{{trIndex}}" friendly-name="{{ 'Row' + ($index+1) + '(VALID FROM)'}}"
											ng-model="row.subValidfroms" placeholder='dd/mm/yyyy'
											validation="date_picker" /> <span ng-if ="!userDetails.agent"
											class="input-group-addon add-on"> <span ng-if ="!userDetails.agent"
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</td>
								
								<td class=" width_10">
									<div class="input-group input-append date"
										id="subValidToDate{{trIndex}}">
										<input type="text" class="form-control input-sm"  ng-if ="userDetails.agent"
											name="subValidTo{{trIndex}}" id="subValidTo{{trIndex}}" friendly-name="{{ 'Row' + ($index+1) + '(VALID TILL)'}}"
											ng-model="row.subValidTos" placeholder='dd/mm/yyyy'  ng-disabled="true" validation="date_picker" />
											 <span ng-if ="userDetails.agent"
											class="input-group-addon add-on"> <span  ng-if ="userDetails.agent"
											class="glyphicon glyphicon-calendar"></span>
										</span>
										
										
										
										<input type="text" class="form-control input-sm" ng-if="!userDetails.agent"
											name="subValidTo{{trIndex}}" id="subValidTo{{trIndex}}" friendly-name="{{ 'Row' + ($index+1) + '(VALID TILL)'}}"
											ng-model="row.subValidTos" placeholder='dd/mm/yyyy'  validation="date_picker" /> <span ng-if ="!userDetails.agent"
											class="input-group-addon add-on"> <span ng-if ="!userDetails.agent"
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</td>
								
					
							
								 	<td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.trans" id="isTrans{{trIndex}}"
										> <i></i>
								</label></td>
								<td class=" width_1" rowspan=2>
									<button ng-click="doubleshowTable(trIndex,row)"
										class="btn btn-sm  btn-primary" type="button"
										data-toggle="tooltip" title="Charges">
										<i class="fa fa-bolt"></i>
									</button>
								</td>
								<td class=" width_1" rowspan=2>
									<button ng-click="copyQuot(trIndex,row)" ng-if="trIndex!=0"
										class="btn btn-sm  btn-primary" type="button"
										data-toggle="tooltip" title="Copy" ng-disabled="row.disabled">
										<i class="fa fa-copyright"></i>
									</button>
								</td>
							</tr>
							<tr>
								<td></td>
								<td><b>REMARKS</b></td>
								<td colspan="1"><textarea ng-model="row.remarks" ng-if ="isccat && userDetails.agent"
										id="remarks" rows="2" class="form-control"  disabled="disabled"></textarea>
										<textarea ng-model="row.remarks"  ng-if ="!isccat && userDetails.agent"
										id="remarks" rows="2" class="form-control"></textarea>
										<textarea ng-model="row.remarks" ng-if ="!userDetails.agent"
										id="remarks" rows="2" class="form-control"></textarea>
								</td>
												<td ><b ng-if="companydetails.text=='C0001'">PRICING REFERENCE</b></td>
								<td colspan="2"> <span ng-if="companydetails.text=='C0001'">
								<textarea ng-model="row.pricingremarks" ng-if ="isccat && userDetails.agent"
										id="pricingremarks" rows="2" class="form-control" ng-disabled ="true"></textarea>
								<textarea ng-model="row.pricingremarks" ng-if ="!isccat && userDetails.agent"
										id="pricingremarks" rows="2" class="form-control"></textarea>
								<textarea ng-model="row.pricingremarks" ng-if ="!userDetails.agent"
										id="pricingremarks" rows="2" class="form-control"></textarea>
										
										</span></td>
										   <td><b>PHC PAYER</b></td>
        <td colspan="1"> 
          <selectivity list="payerList" ng-if ="isccat && userDetails.agent"
          property="row.phcpayer" id="phcpayer{{trIndex}}"
          ng-model="row.phcpayer"  
          name="phcpayer{{trIndex}}"
          friendly-name="{{ 'Row' + ($index+1) + '(PHC Payer)'}}"
          form-name="quotationForm" disabled="true"></selectivity>
          
              <selectivity list="payerList" ng-if ="!isccat && userDetails.agent"
          property="row.phcpayer" id="phcpayer{{trIndex}}"
          ng-model="row.phcpayer"  
          name="phcpayer{{trIndex}}"
          friendly-name="{{ 'Row' + ($index+1) + '(PHC Payer)'}}"
          form-name="quotationForm" disabled="row.disabled"></selectivity>
          
          
              <selectivity list="payerList"  ng-if ="!userDetails.agent"
          property="row.phcpayer" id="phcpayer{{trIndex}}"
          ng-model="row.phcpayer"  
          name="phcpayer{{trIndex}}"
          friendly-name="{{ 'Row' + ($index+1) + '(PHC Payer)'}}"
          form-name="quotationForm" disabled="row.disabled"></selectivity>
          </td>
							</tr>
							
							<tr>
          <td></td>
          <td></td>
         
          <td><b>THC JEA PAYER</b></td>
           
           <td colspan="1"> 
          <selectivity list="payerList" ng-if ="isccat && userDetails.agent"
          property="row.thcjeapayer" id="thcjeapayer{{trIndex}}"
          ng-model="row.thcjeapayerr"  
          name="thcjeapayer{{trIndex}}"
          friendly-name="{{ 'Row' + ($index+1) + '(THC JEA Payer)'}}"
          form-name="quotationForm" disabled="true"></selectivity>
          
          <selectivity list="payerList" ng-if ="!isccat && userDetails.agent"
          property="row.thcjeapayer" id="thcjeapayer{{trIndex}}"
          ng-model="row.thcjeapayerr"  
          name="thcjeapayer{{trIndex}}"
          friendly-name="{{ 'Row' + ($index+1) + '(THC JEA Payer)'}}"
          form-name="quotationForm" disabled="row.disabled"></selectivity>
          
          <selectivity list="payerList" ng-if ="!userDetails.agent"
          property="row.thcjeapayer" id="thcjeapayer{{trIndex}}"
          ng-model="row.thcjeapayerr"  
          name="thcjeapayer{{trIndex}}"
          friendly-name="{{ 'Row' + ($index+1) + '(THC JEA Payer)'}}"
          form-name="quotationForm" disabled="row.disabled"></selectivity>
          </td>

 	<td><b>THC UQR PAYER</b></td>
        <td colspan="1" class=" width_8"> 
          <selectivity list="payerList" ng-if ="isccat && userDetails.agent"
          property="row.thcuqrpayer" id="thcuqrpayer{{trIndex}}"
          ng-model="row.thcuqrpayer"  
          name="thcuqrpayer{{trIndex}}"
          friendly-name="{{ 'Row' + ($index+1) + '(THC UQR Payer)'}}"
          form-name="quotationForm" disabled="true"></selectivity>
          
          <selectivity list="payerList" ng-if ="!isccat && userDetails.agent"
          property="row.thcuqrpayer" id="thcuqrpayer{{trIndex}}"
          ng-model="row.thcuqrpayer"  
          name="thcuqrpayer{{trIndex}}"
          friendly-name="{{ 'Row' + ($index+1) + '(THC UQR Payer)'}}"
          form-name="quotationForm" disabled="row.disabled"></selectivity>
          
          <selectivity list="payerList" ng-if ="! userDetails.agent"
          property="row.thcuqrpayer" id="thcuqrpayer{{trIndex}}"
          ng-model="row.thcuqrpayer"  
          name="thcuqrpayer{{trIndex}}"
          friendly-name="{{ 'Row' + ($index+1) + '(THC UQR Payer)'}}"
          form-name="quotationForm" disabled="row.disabled"></selectivity>
          </td>
         <td><b>THC QAHMD Payer</b></td>
           
           <td colspan="1"> 
          <selectivity list="payerList" ng-if ="isccat && userDetails.agent"
          property="row.thcqahmdpayer" id="thcqahmdpayer{{trIndex}}"
          ng-model="row.thcqahmdpayer"  
          name="thcqahmdpayer{{trIndex}}"
          friendly-name="{{ 'Row' + ($index+1) + '(THC QAHMD Payer)'}}"
          form-name="quotationForm" disabled="true"></selectivity>
          
           <selectivity list="payerList" ng-if ="!isccat && userDetails.agent"
          property="row.thcqahmdpayer" id="thcqahmdpayer{{trIndex}}"
          ng-model="row.thcqahmdpayer"  
          name="thcqahmdpayer{{trIndex}}"
          friendly-name="{{ 'Row' + ($index+1) + '(THC QAHMD Payer)'}}"
          form-name="quotationForm" disabled="row.disabled"></selectivity>
          
           <selectivity list="payerList" ng-if ="!userDetails.agent"
          property="row.thcqahmdpayer" id="thcqahmdpayer{{trIndex}}"
          ng-model="row.thcqahmdpayer"  
          name="thcqahmdpayer{{trIndex}}"
          friendly-name="{{ 'Row' + ($index+1) + '(THC QAHMD Payer)'}}"
          form-name="quotationForm" disabled="row.disabled"></selectivity>
          </td>
          
        
          </tr>
<tr>
	<td colspan="2"><b>LUMP SUM</b></td>
		<td colspan="1">QTY-1
		<input type="text" ng-model="row.qty1" ng-if ="isccat && userDetails.agent"
										id="qty1"  class="form-control text-right" ng-disabled="true">
										
		<input type="text" ng-model="row.qty1" ng-if ="!isccat && userDetails.agent"
										id="qty1"  class="form-control text-right">
		<input type="text" ng-model="row.qty1" ng-if ="!userDetails.agent"
										id="qty1"  class="form-control text-right">
		</td>
		<td colspan="1">RATE-1
		<input type="text" ng-model="row.rate1" ng-if ="isccat && userDetails.agent"
										id="rate1"  class="form-control text-right" ng-disabled="true">
										
		<input type="text" ng-model="row.rate1" ng-if ="!isccat && userDetails.agent"
										id="rate1"  class="form-control text-right">
	 	<input type="text" ng-model="row.rate1" ng-if ="!userDetails.agent"
										id="rate1"  class="form-control text-right">
										</td>
		<td colspan="1">QTY-2
		<input type="text" ng-model="row.qty2" ng-if ="isccat && userDetails.agent"
										id="qty2"  class="form-control text-right" ng-disabled="true">
	  <input type="text" ng-model="row.qty2" ng-if ="!isccat && userDetails.agent"
										id="qty2"  class="form-control text-right">
		<input type="text" ng-model="row.qty2" ng-if ="!userDetails.agent"
										id="qty2"  class="form-control text-right">										
										</td>
		<td colspan="1">RATE-2<input type="text" ng-model="row.rate2" ng-if ="isccat && userDetails.agent"
										id="rate2"  class="form-control text-right"  ng-disabled="true">
		<input type="text" ng-model="row.rate2" ng-if ="!isccat && userDetails.agent"
										id="rate2"  class="form-control text-right">
		<input type="text" ng-model="row.rate2" ng-if ="!userDetails.agent"
										id="rate2"  class="form-control text-right">																				
										</td>
																				
	    <td colspan="1">QTY-3
	    <input type="text" ng-model="row.qty3"  ng-if ="isccat && userDetails.agent"
										id="qty3"  class="form-control text-right" ng-disabled="true">
		<input type="text" ng-model="row.qty3"  ng-if ="!isccat && userDetails.agent"
										id="qty3"  class="form-control text-right">
		<input type="text" ng-model="row.qty3"  ng-if ="!userDetails.agent"
										id="qty3"  class="form-control text-right">																
										</td>
		<td colspan="1">RATE-3
		<input type="text" ng-model="row.rate3" ng-if ="isccat && userDetails.agent"
										id="rate3"  class="form-control text-right" ng-disabled="true">
		<input type="text" ng-model="row.rate3" ng-if ="!isccat && userDetails.agent"
										id="rate3"  class="form-control text-right">
		<input type="text" ng-model="row.rate3" ng-if ="!userDetails.agent"
										id="rate3"  class="form-control text-right">								
										
										</td> 
	</tr>
			
							<tr>
								<td colspan="5">
									<div id="handsondiv{{trIndex}}" style="display: none"
										ng-show="addindex==trIndex">
										<div
											style="width: 100%; height: 200px; overflow: inherit; z-index: 9999999-trIndex;">
											<div id="handson{{trIndex}}" class="handsontable"></div>
										</div>
									</div>
								</td>
								<td colspan="5">
									<div id="handsonprevdiv{{trIndex}}" style="display: none"
										ng-show="addindex==trIndex">
										<div
											style="width: 100%; height: 200px; overflow: inherit; z-index: 9999999-trIndex;">
											<div id="handsonPrev{{trIndex}}" class="handsontable"></div>
										</div>
									</div>
								</td>  
							</tr>
						</tbody>
					</table>
					<button ng-click="addRow(table)" class="btn btn-sm btn-info"
						ng-disabled="subForm.$invalid" type="button">
						<i class="fa fa-plus"></i>
					</button>
					<button ng-click="removeRow(table)" class="btn btn-sm btn-danger"
						ng-disabled="userForm{{$index}}.$invalid" type="button">
						<i class="fa  fa-trash-o"></i>
					</button>
				</div>
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="content">
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12">
										<button class="btn btn-success" type="button" ng-if="!edit" ng-disabled="disableSaveBut"
											ng-click="submit(quotationForm,quotation)">
											<i class="fa fa-save"></i> Save AS
										</button>										 
										<button class="btn btn-danger" ng-click="cancel()"
											type="button">
											<i class="fa fa-close"></i> Back
										</button>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
	<div class="row">
		<div class="col-sm-12 col-md-12 col-lg-12">
			<span class="padding-left-10"> <a
				class="btn btn-primary btn-sm" data-ng-click="algorithmView()">
					Algorithm </a>
			</span>
		</div>
	</div>
</div>
<script type="text/ng-template" id="algorithmModal">
<div class="modal-header"> Quotation Algorithm </div>
<div class="row">
<div class="width_90 m-n-auto">
	<iframe title='Quotation Algorithm' class='' 
        width='625' height='500' src='assets/algorithm_Docs/Quotation_Algorithm.pdf'
         allowfullscreen='true' frameborder='0' align="center"></iframe>
</div>
</div>
<div class="modal-footer">
	<button class="btn btn-danger" ng-click="closeHelpDialog()">Close</button>
</div>
</script>
