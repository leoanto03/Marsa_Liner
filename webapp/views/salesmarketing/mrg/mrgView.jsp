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
<div class="breadcrumb-wrapper ng-scope">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div
			style="width: 30%; position: absolute; margin-top: -40px; margin-left: 80%;">
			<label style="color: #e25d5d; float: left;">Quick Links
				&nbsp;&nbsp; </label>
			
			<!-- <selectivity style="float: left;" list="qlList"
				ng-init="qlList='Select'" ng-model="qukLinkVal"
				property="qukLinkVal" name="qukLinkVal" friendly-name="qukLinkVal"></selectivity> -->
				<select ng-change="quickLinkMethd(mrg,qukLinkVal)" ng-init="qukLinkVal='Select'" ng-model="qukLinkVal">
		 <option value="Select">Select</option>
		  <option value="SRG">Standard Routing Guide</option>
		  <option value="Cost Matrix">Cost Matrix</option>
		  <option value="Sailing schedule">Sailing schedule</option>
		  <option value="Feeder Matrix">Feeder Matrix</option>		  
		  <option value="Rate request">Rate request </option>
		</select>
		</div>
		<div class="panel-body">
			<form name="mrgForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>

							<div class="form-group" ng-if="edit">
								<label class="col-md-5 control-label" style="padding-top: 9px;">MRG
									No <!-- <span style="color: red">*</span> -->
								</label>
								<div class="col-md-7" style="padding-top: 9px;">
									<label style="padding-left: 14px; font-weight: bold;">{{mrg.mrgNo}}</label>
								</div>
							</div>
							

							<!-- <div class="form-group " >
								<label class="col-md-5 control-label">Customer <span
									style="color: red">*</span></label>
								<div class="col-md-7" style="padding-top: 9px;" >
									<selectivity list="customerDropList"
										property="mrg.customer" id="customer" name="customer"
										ng-model="mrg.customer" object="customer"
										friendly-name="Customer" 
										form-name="mrgForm"></selectivity>
										<span style="font-weight: bold;">{{mrg.customername}}</span>
								</div>
							</div>
								
							<div class="form-group">
								<label class="col-md-5 control-label"> Customer Category
									<span style="color: blue;"></span>
								</label>
								<div class="col-md-7"  style="padding-top: 9px;" >
									     <selectivity list="customerCategoryList" property="customer.customer_category" id="customer_category_id"></selectivity>
									<selectivity list="CustList" ng-model="mrg.custcategory"
										 property="mrg.custcategory"
										id="custcategory" object="custcategory" name="custcategory"
										friendly-name="Customer Category"
										form-name="CustomerMasterForm"></selectivity>
											<span style="font-weight: bold;">{{mrg.custcategory}}</span>
								</div>
							</div> -->

<div class="form-group ">
								<label class="col-md-5 control-label">POL <!-- <span
									style="color: red">*</span> --></label>
								<div class="col-md-7"  style="padding-top: 9px;">
									<!-- <selectivity list="polList" property="mrg.pol" id="pol"
										name="pol" ng-model="mrg.pol" object="pol"
										friendly-name="pol" validation="required"
										form-name="mrgForm"></selectivity> -->
										<span style="font-weight: bold;" hidden="true">{{mrg.pol}}</span>
										<selectivity list="podList" property="mrg.pol1" id="pol"
										name="pol" ng-model="mrg.pol1" object="pol"
										friendly-name="pol" validation="required"
										form-name="mrgForm"></selectivity>
								</div>
							</div>
							
						<div class="form-group" >
									<label class="col-md-5 control-label"> POT </label>
									<div class="col-md-7"   style="padding-top: 9px;">
										<!-- <selectivity list="potList" ng-model="mrg.pot"
											validation="required" friendly-name="pot"
											property="mrg.pot" id="pot" name="pot"
											form-name="salesreportform"></selectivity> -->
												<span style="font-weight: bold;" >{{mrg.pot}}</span>
												
											
									</div>
						</div> 
					<div class="form-group ">
								<label class="col-md-5 control-label">POD <!-- <span
									style="color: red">*</span> --></label>
								<div class="col-md-7"  style="padding-top: 9px;">
									<!-- <selectivity list="portList" property="mrg.pod" id="pod"
										name="pod" ng-model="mrg.pod" object="pod"
										friendly-name="pod" validation="required"
										form-name="mrgForm"></selectivity> -->
										<span style="font-weight: bold;" hidden="true;">{{mrg.pod}}</span>
										<selectivity list="portList" property="mrg.pod1" id="pod"
										name="podd" ng-model="mrg.pod1" object="podd"
										friendly-name="podd" validation="required"
										form-name="mrgForm"></selectivity>
								</div>
							</div>


 							<!-- <div class="form-group ">
								<label class="col-md-5 control-label">Cargo Type <span
									style="color: red"></span></label>
								<div class="col-md-7"  style="padding-top: 9px;" >
									<selectivity list="cargoType" ng-model="mrg.cargoType"
										 property="mrg.cargoType"
										id="cargoType" 
										friendly-name="cargoType"
										form-name="mrgForm"
										></selectivity>
											<span style="font-weight: bold;">{{mrg.cargoType}}</span>
								</div>
							</div> 
							<div class="form-group "  ng-if ="rfrFlag">
								<label class="col-md-5 control-label">Temp in Celcius
 <span
									style="color: red">*</span></label>
								<div class="col-md-7"  style="padding-top: 9px;" >
								
									<span style="font-weight: bold;">{{mrg.temp}}</span>
								</div>
							</div> 
							<div class="form-group "  ng-if ="rfrFlag">
								<label class="col-md-5 control-label">Humidity Setting
 <span
									style="color: red">*</span></label>
								<div class="col-md-7"  style="padding-top: 9px;" >
							
									<span style="font-weight: bold;">{{mrg.humiditySetting}}</span>
								</div>
							</div> 
							<div class="form-group "  ng-if ="rfrFlag">
								<label class="col-md-5 control-label">Vent Setting
 <span
									style="color: red">*</span></label>
								<div class="col-md-7"  style="padding-top: 9px;" >
								
									<span style="font-weight: bold;">{{mrg.ventsetting}}</span>
								</div>
							</div> 
							<div class="form-group " ng-if ="remarksFlag">
								<label class="col-md-5 control-label">Remarks<span
									style="color: red"></span></label>
								<div class="col-md-7"  style="padding-top: 9px;" >
								
										<span style="font-weight: bold;">{{mrg.cargoRemarks}}</span>
								</div>
							</div> 
							<div class="form-group ">
								<label class="col-md-5 control-label">Cargo Description <span
									style="color: red"></span></label>
								<div class="col-md-7"  style="padding-top: 9px;" >
								
									<span style="font-weight: bold;">{{mrg.cargoDesc}}</span>
								</div>
							</div> 
						
							 -->
							
							<!-- <div class="form-group">
								<label class="col-md-5 control-label"> Special
									<span style="color: blue;"></span>
								</label>
								<div class="col-md-7">
									<selectivity list="SpecialList" ng-model="mrg.special"
										 property="mrg.special"
										id="special" object="special" name="special"
										friendly-name="special"
										form-name="mrgForm"></selectivity>
								</div>
							</div> -->
<!-- <div class="form-group">
								<label class="col-md-5 control-label"> Service
									<span style="color: blue;"></span>
								</label>
								<div class="col-md-7">
									<selectivity list="ServiceList" ng-model="mrg.serviceType"
										 property="mrg.serviceType"
										id="service" object="serviceType" name="serviceType"
										friendly-name="service"
										form-name="mrgForm"></selectivity>
								</div>
							</div> -->
							<!-- <div class="form-group">
								<label class="col-md-5 control-label"> BL Type
									<span style="color: blue;"></span>
								</label>
								<div class="col-md-7">
									<selectivity list="blTypeList" ng-model="mrg.bltype"
										 property="mrg.bltype"
										id="bltype" object="bltype" name="bltype"
										friendly-name="bltype"
										form-name="mrgForm"></selectivity>
								</div>
							</div> -->
						
                             <!-- <div class="form-group ">
								<label class="col-md-5 control-label">Special <span
									style="color: red"></span></label>
								<div class="col-md-7">
								
									<selectivity list="SpecialList" ng-model="mrg.special"
										 property="mrg.special"
										id="special" 
										friendly-name="special"
										form-name="mrgForm"></selectivity>
								</div>
							</div> -->
						

						</fieldset>
					</div>

					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
						<!-- <div class="form-group " ng-if = "mrg.rejectedRemarks !=null">
								<label class="col-md-5 control-label" >Rejected Remarks<span
									style="color: red"></span></label>
								<div class="col-md-7"  style="padding-top: 9px;">
								
									<span style="font-weight: bold;">{{mrg.rejectedRemarks}}</span>
								</div>
							</div>  -->
						<!-- <div class="form-group ">
								<label class="col-md-5 control-label">mrg Valid Date<span
								<label class="col-md-5 control-label">Request Date<span
									style="color: red">*</span></label>
								<div class="col-md-7 ">
									<ng-bs3-datepicker ng-disabled="true"
										data-ng-model="mrg.issueDate" id="issueDate"
										name="issueDate"
										
										friendly-name="issueDate" validation="required" />
								</div>
							</div> -->
							<div class="form-group ">
<!-- 								<label class="col-md-5 control-label">mrg Date <span
 -->								<label class="col-md-5 control-label">Valid From <!-- <span
									style="color: red">*</span> --></label>
								<div class="col-md-7 "  style="padding-top: 9px;">
									<!-- <ng-bs3-datepicker data-ng-model="mrg.mrgDate"
										id="mrgDate" name="mrgDate"
										data-ng-change="checkDatesCL(mrg.mrgDate)"
										friendly-name="Valid From" validation="required" /> -->
											<span style="font-weight: bold;">{{mrg.mrgDate}}</span>
								</div>
							</div>
							<div class="form-group ">
<!-- 								<label class="col-md-5 control-label">mrg Valid Date<span
 -->								<label class="col-md-5 control-label">Valid Till <!-- <span
									style="color: red">*</span> --></label>
								<div class="col-md-7 "  style="padding-top: 9px;">
									<!-- <ng-bs3-datepicker ng-disabled="createQuote"
										data-ng-model="mrg.validTill" id="validTill"
										name="validTill"
										data-ng-change="checkDatesCL(mrg.validTill)"
										friendly-name="Valid From" validation="required" /> -->
											<span style="font-weight: bold;">{{mrg.validTill}}</span>
								</div>
							</div>
							
							<div class="form-group ">
								<label class="col-md-5 control-label">Created By</label>
								<div class="col-md-7 "  style="padding-top: 9px;">
											<span style="font-weight: bold;">{{mrg.created_by}}</span>
								</div>
							</div>
							
							<div class="form-group ">
								<label class="col-md-5 control-label">Created Date</label>
								<div class="col-md-7 "  style="padding-top: 9px;">
											<span style="font-weight: bold;">{{mrg.created_date}}</span>
								</div>
							</div>
							
							<div class="form-group ">
								<label class="col-md-5 control-label">Minimum Acceptable Freight</label>
								<div class="col-md-7 "  style="padding-top: 9px;">
											<span style="font-weight: bold;">{{mrg.isMinimumAcceptableFreightflag}}</span>
								</div>
							</div>
							
					<!-- <div class="form-group ">
								<label class="col-md-5 control-label">Freight Terms<span
									style="color: red"></span></label>
								<div class="col-md-7"  style="padding-top: 9px;">
									<selectivity list="shipmentTermlist"
										property="mrg.freight" id="freight" name="freight"
										ng-model="mrg.freight" object="freight"
										friendly-name="freight" validation="required"
										form-name="mrgForm"></selectivity>
											<span style="font-weight: bold;">{{mrg.freight}}</span>
								</div>
							</div> -->
							<!-- <div class="form-group " ng-if ="freightothersFlag">
								<label class="col-md-5 control-label">Freight term remarks<span
									style="color: red">*</span></label>
								<div class="col-md-7"  style="padding-top: 9px;">
								
										<span style="font-weight: bold;">{{mrg.freightRemarks}}</span>
								</div>
							</div> 
							<div class="form-group " >
								<label class="col-md-5 control-label">Freight Requested<span
									style="color: red"></span></label>
								<div class="col-md-7"  style="padding-top: 9px;">
								
									<span style="font-weight: bold;">{{mrg.freightRequested}}</span>
								</div>
							</div>  -->
									<!-- <div class="form-group ">
								<label class="col-md-5 control-label">Allow Other Port <span
									style="color: red"></span></label>
								<div class="col-md-7" style="margin-top: 6px;">
									<label class="i-checks m-b-none"> <input
											type="checkbox" ng-model="mrg.allowOtherPort" id="allowOtherPort" 
											ng-change="loadAllPorts(mrg.allowOtherPort)">
											<i></i>
									</label>
								</div>
							</div> -->
							
							
							
							<!-- <div class="form-group " ng-hide ="true";>
								<label class="col-md-5 control-label"> Detention mrg Type <span
									style="color: red"></span></label>
								<div class="col-md-7" style="margin-top: 6px;">
									<selectivity list="mrgList" ng-model="mrg.detentionmrgType"
										 property="mrg.detentionmrgType"
										id="detentionmrgType" 
										friendly-name="detentionmrgType"
										form-name="mrgForm" ></selectivity>
								</div>
							</div>  -->


<!-- <div class="form-group ">
								<label class="col-md-5 control-label">Cargo Type<span
									style="color: red"></span></label>
								<div class="col-md-7">
									<textarea type="text" class="form-control input-sm"
										name="cargoType" form-name="mrgForm"
										class="custom-scroll width_250 resize-none" rows="3" disabled="true"
										ng-model="mrg.cargoType">
															</textarea>
								</div>
							</div> -->
							
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
						
							
<div class="form-group ">
								<label class="col-md-5 control-label">Currency<!-- <span
									style="color: red">*</span> --></label>
								<div class="col-md-7"  style="padding-top: 9px;" >
									<!-- <selectivity list="currencyList"
										property="mrg.currencyName" id="currencyName"
										name="currencyName" ng-model="mrg.currencyName"
										object="currencyName" friendly-name="currencyName"
										validation="required" form-name="mrgForm"></selectivity> -->
										
										<span style="font-weight: bold;">{{mrg.currecyCode}}</span>
										<span style="font-weight: bold;" hidden="true">{{mrg.currencyName}}</span>
								</div>
							</div>
							
							
							<div class="form-group ">
								<label class="col-md-5 control-label">Origin</label>
								<div class="col-md-7"  style="padding-top: 9px;">
									<!-- <selectivity list="originList" property="mrg.origin" id="origin"
										name="origin" ng-model="mrg.origin" object="origin"
										friendly-name="origin" 
					
					
										form-name="mrgForm"></selectivity> -->
										<span style="font-weight: bold;" hidden="true">{{mrg.origin}}</span>

										<span style="font-weight: bold;">{{mrg.origin1}}</span>
								</div>
							</div>
							
							<div class="form-group ">
								<label class="col-md-5 control-label">Destination </label>
								<div class="col-md-7"  style="padding-top: 9px;">
									<!-- <selectivity list="destinationList" property="mrg.destination1" id="origin"
										name="destination" ng-model="mrg.destination1" object="destination"
										friendly-name="destination" 
										form-name="mrgForm"></selectivity> -->
										<span style="font-weight: bold;" hidden="true">{{mrg.destination1}}</span>
										
										<span style="font-weight: bold;">{{mrg.destinationName}}</span>
								</div>
							</div>
							
							<div class="form-group ">
								<label class="col-md-5 control-label">Modified By</label>
								<div class="col-md-7 "  style="padding-top: 9px;">
											<span style="font-weight: bold;">{{mrg.modified_by}}</span>
								</div>
							</div>
							
							<div class="form-group ">
								<label class="col-md-5 control-label">Modified Date</label>
								<div class="col-md-7 "  style="padding-top: 9px;">
											<span style="font-weight: bold;">{{mrg.modified_date}}</span>
								</div>
							</div>
							<!-- <div class="form-group ">
								<label class="col-md-5 control-label">Other Charges<span
									style="color: red"></span></label>
								<div class="col-md-7">
									<selectivity list="shipmentTermlist"
										property="mrg.otCharge" id="otCharge" name="otCharge"
										ng-model="mrg.otCharge" object="otCharge"
										friendly-name="otCharge" validation="required"
										form-name="mrgForm"></selectivity>
								</div>
							</div> -->
							
						
							<!-- <div class="form-group" ng-if="edit">

								<label class="col-md-5 control-label">Status <span
									style="color: red"></span></label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm" name="status"
										property="mrg.status" id="origin"
										ng-model="mrg.status" friendly-name="status"
										disabled="true" />
								</div>

							</div> -->



						</fieldset>
					</div>

				</div>
				<div class="col-sm-12  align="center" style="max-width:1100px; border: 1px dotted black;position: relative;left: 10%;">
			 <legend class="width_25 b-none " style=" font-size: 12px;width: 14%;margi"></legend>
						      
				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
					<div class="form-group">
							<label class="col-md-6 control-label"> Container Type <span
								style="color: red;"></span>
							</label>
							<div class="col-md-5">
<selectivity list="containerTypeList" property="containerType" id="containerType"
										name="containerType" ng-model="containerType" object="containerType"
										friendly-name="podd" validation="required"
										form-name="mrgForm"></selectivity>
								<!-- <selectivity list="polList" property="AgencyTariffData.pol" id="pol"></selectivity> -->
								<!-- <select id="containerTypeId" multiple="multiple"
									name="containerType" ng-model="containerType"
									ng-options="option.text for option in containerTypeList"
									friendly-name="pol" data-dropdownmultiselect>
									<option data-ng-repeat="option in containerTypeList"
										value="{{getOptionId(option)}}"
										ng-selected="isOptionSelected(option)"
										data-ng-bind-template="{{option.text}}"></option>
								</select> -->
							</div>
						</div>
					<!-- <div class="form-group ">
								<label class="col-md-5 control-label">POL <span
									style="color: red"></span></label>
								<div class="col-md-7">
									<selectivity list="polList" property="mrg.pol1" id="pol"
										name="pol" ng-model="mrg.pol1" object="pol"
										friendly-name="pol" validation="required"
										form-name="mrgForm"></selectivity>
								</div>
							</div>
							<div class="form-group ">
								<label class="col-md-5 control-label">FPOD <span
									style="color: red"></span></label>
								<div class="col-md-7">
									<selectivity list="portList" property="mrg.pod1" id="pod"
										name="podd" ng-model="mrg.pod1" object="podd"
										friendly-name="podd" validation="required"
										form-name="mrgForm"></selectivity>
								</div>
							</div>
						 -->

					</fieldset>
				</div>
				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
						<div class="form-group">
							<label class="col-md-6 control-label"> Hazardous <span
								style="color: red;"></span>
							</label>
							<div class="col-md-5" style="margin-top: 1.5%;">

								<!-- <selectivity list="polList" property="AgencyTariffData.pol" id="pol"></selectivity> -->
								<input type="checkbox" data-ng-model="hazardous"
									id="hazardous{{trIndex}}" name="hazardous"
									friendly-name="hazardous">
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-6 control-label"> RFR <span
								style="color: red;"></span>
							</label>
							<div class="col-md-5" style="margin-top: 1.5%;">

								<!-- <selectivity list="polList" property="AgencyTariffData.pol" id="pol"></selectivity> -->
								<input type="checkbox" data-ng-model="reefer"
									id="reefer{{trIndex}}" name="reefer"
									friendly-name="reefer">
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-6 control-label"> OOG <span
								style="color: red;"></span>
							</label>
							<div class="col-md-5" style="margin-top: 1.5%;">

								<!-- <selectivity list="polList" property="AgencyTariffData.pol" id="pol"></selectivity> -->
								<input type="checkbox" data-ng-model="oog"
									id="oog{{trIndex}}" name="oog"
									friendly-name="reefer">
							</div>
						</div>
						
						
					</fieldset>
				</div>
				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
						<!-- <div class="form-group">
							<label class="col-md-6 control-label"> Total <span
								style="color: red;"></span>
							</label>
							<div class="col-md-5" style="margin-top: 1.5%;">

								<selectivity list="polList" property="AgencyTariffData.pol" id="pol"></selectivity>
								<label><b>{{mrgtotal}}</b></label>
							</div>
						</div> -->
					</fieldset>
				</div>
				</div>
				<br>
				<div class ="row">
				<div class="col-md-12">
					<br>
										<!-- <button class="btn btn-success" type="button" ng-if="!edit"
											ng-click="draftSubmit(mrgForm,mrg)" id="mrgsave">
											<i class="fa fa-save"></i> Save as Draft
										</button> -->
										<button class="btn btn-success" type="button" style="position: relative;left: 50%;"
											ng-click="searchView(mrg.pol1,mrg.pod1,mrg.pol,mrg.pod,containerType,hazardous,reefer,oog)" id="mrgsave">
											<i class="fa fa-search"></i> Search
										</button>
										</div>
				</div>
				<br>
								<br>
				<br>
				<div>
					<tabset justified="true" class="tab-container"> <tab
						heading="Freight Charges"
						style="background:#5F9EA0;  ">
					<div>
						<table class="table table-striped b-t b-light">
							<tr>

								<th colspan=1 class="width_1 "><label
									class="i-checks m-b-none"> <input type="checkbox"
										ng-click="checkAll()" ng-model="mrg.checkAll"> <i></i>
								</label></th>

								<th >Charge Type<span
									style="color: red"></span></th>
								<th >Container Type<span
									style="color: red"></span></th>
									<th >Hazardous<span
									style="color: red;"> </span></th>
								<th >Is OOG<span
									style="color: red;"> </span></th>
								<!-- <th >Tariff<span
									style="color: red"></span></th> -->
									<th >Currency<span
									style="color: red"></span></th>
								<th >Rate<span
									style="color: red"></span></th>
								<!-- <th >Volume</th> -->
								<!-- 	<th >Free Days<span
									style="color: red;"> </span></th>	 -->

							</tr>
							<tbody ng-repeat="(trIndex, row) in mrg.mrgDtl"
								>
								<tr>
									<td><label class="i-checks m-b-none"> <input
											type="checkbox" ng-model="row.select" id="section{{trIndex}}">
											<i></i>
									</label></td>


									<td >
									<!-- <selectivity list="chargeTypeList"
											property="row.chargeType" id="chargeType{{trIndex}}"
											ng-model="row.chargeType" 
											name="chargeType{{trIndex}}"
											friendly-name="{{ 'Row' + ($index+1) + '(chargeType)'}}"											
											form-name="mrgForm1"></selectivity> -->
											<span>{{row.chargeType}}</span>
											</td>
									<td >
									<!-- <selectivity list="conTypeList"
											property="row.conType"  
											ng-model="row.conType"  
											name="conType{{trIndex}}" ></selectivity> -->
												<span>{{row.conType}}</span>
											
											</td>
											<td class="width_1" align="center">
										<div class="row">

											<input type="checkbox" data-ng-model="row.hazardous"
												id="hazardous{{trIndex}}" name="hazardous{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(hazardous)'}}">


										</div>
									</td>
									<td class="width_1" align="center">
										<div class="row">

											<input type="checkbox" data-ng-model="row.oog" id="oog"
												name="oog{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(oog)'}}">


										</div>
									</td>
									<!-- <td ><input type="text"
										class="form-control input-sm text-right" name="mrg"
										property="row.mrg" id="mrg{{trIndex}}"
										ng-model="row.mrg"
										friendly-name="{{ 'Row' + ($index+1) + '(mrg)'}}"
										disabled="true" /></td> -->
										<td >
										<!-- <selectivity list="currencyList"
											property="row.localCurrency" 
											ng-model="row.localCurrency"  
											name="localCurrency{{trIndex}}"></selectivity> -->
												<span>{{row.currencyName}}</span></td>
									<td >
									<!-- <input type="text"
										class="form-control input-sm text-right" name="quotedRate"
										property="row.quotedRate" id="quotedRate{{trIndex}}"
										ng-model="row.quotedRate"
										
										friendly-name="{{ 'Row' + ($index+1) + '(quotedRate)'}}" /> -->
										<span>{{row.quotedRate}}</span>
										</td>

									<!-- <td >
									<input type="text"
										class="form-control input-sm text-right" name="volume"
										property="row.volume" id="volume{{trIndex}}"
										ng-model="row.volume"
										
										friendly-name="{{ 'Row' + ($index+1) + '(volume)'}}" />
										</td> -->
									
										<!-- <td ><input type="text"
										class="form-control input-sm text-right" name="freeDays"
										property="row.freeDays" id="freeDays{{trIndex}}"
										ng-model="row.freeDays"
										friendly-name="{{ 'Row' + ($index+1) + '(freeDays)'}}"
										 /></td> -->
								</tr>
							</tbody>
						</table>

						<!-- <button ng-click="addRow()" class="btn btn-sm btn-info"
							ng-disabled="subForm.$invalid" type="button">
							<i class="fa fa-plus"></i>
						</button>
						<button ng-click="removeRow()" class="btn btn-sm btn-danger"
							ng-disabled="userForm{{$index}}.$invalid" type="button">
							<i class="fa  fa-trash-o"></i>
						</button> -->
						<br>
						<br>
						</div>
</tab><tab
						heading="MRG User Log"
						style="background:#5F9EA0;  ">
					<div>
						<table class="table table-striped b-t b-light">
							<tr>

								<th >Action Type<span
									style="color: red"></span></th>
								<th >Action By	<span
									style="color: red"></span></th>
									<th >Action Date	<span
									style="color: red;"> </span></th>
								<th >Charge Name	<span
									style="color: red;"> </span></th>
								<th >Description	<span
									style="color: red;"> </span></th>
							
							</tr>
							<tbody ng-repeat="(trIndex, row) in lmrgBeanUserLog"
								>
								<tr>
									
										<td >
										<span>{{row.actionType}}</span>
										</td><td >
										<span>{{row.empname}}</span>
										</td><td >
										<span>{{row.logDate}}</span>
										</td><td >
										<span>{{row.chargeTypeName}}</span>
										</td><td >
										<span>{{row.description}}</span>
										</td>

								</tr>
							</tbody>
						</table>

						<br>
						<br>
						</div>
</tab>
						</tabset>
						<div class="col-sm-12 col-md-4 col-lg-4" style="position: relative;left: 74%;">
					<fieldset>
						<div class="form-group">
							<label class="col-md-6 control-label"> Total <span
								style="color: red;"></span>
							</label>
							<div class="col-md-5" style="margin-top: 1.5%;">

								<!-- <selectivity list="polList" property="AgencyTariffData.pol" id="pol"></selectivity> -->
								<label><b>{{mrgFreighttotal}}</b></label>
							</div>
						</div>
					</fieldset>
				</div>
					</div>
					
					<br><br>
					<tabset justified="true" class="tab-container">
					
					<!--  <tab
						
						style="background:#5F9EA0;  ">
					<div>
					</div>
					</tab> -->
					</tabset>
					<tabset justified="true" class="tab-container">
					
					 <tab
						heading="Local Charges (Origin)"
						style="background:#5F9EA0;  ">
					<div>
						<table class="table table-striped b-t b-light">
							<tr>

								<th colspan=1 class="width_1 "><label
									class="i-checks m-b-none"> <input type="checkbox"
										ng-click="checkAll()" ng-model="mrg.checkAll"> <i></i>
								</label></th>

								<th >Charge Type<span
									style="color: red"></span></th>
								<th >Container Type<span
									style="color: red"></span></th>
									<th >Hazardous<span
									style="color: red;"> </span></th>
								<th >Is OOG<span
									style="color: red;"> </span></th>
								<!-- <th >Tariff<span
									style="color: red"></span></th> -->
									<th >Currency<span
									style="color: red"></span></th>
								<th >Rate<span
									style="color: red"></span></th>
								<!-- <th >Volume</th> -->
								<!-- 	<th >Free Days<span
									style="color: red;"> </span></th>	 -->

							</tr>
							<tbody ng-repeat="(trIndex, row) in mrg.mrgDtlorigin"
								ng-controller="mrgtableCtrl">
								<tr>
									<td><label class="i-checks m-b-none"> <input
											type="checkbox" ng-model="row.select" id="section{{trIndex}}">
											<i></i>
									</label></td>


									<td >
									<!-- <selectivity list="chargeTypeList"
											property="row.chargeType" id="chargeType{{trIndex}}"
											ng-model="row.chargeType" 
											name="chargeType{{trIndex}}"
											friendly-name="{{ 'Row' + ($index+1) + '(chargeType)'}}"											
											form-name="mrgForm1"></selectivity> -->
											<span>{{row.chargeType}}</span>
											</td>
									<td >
									<!-- <selectivity list="conTypeList"
											property="row.conType"  
											ng-model="row.conType"  
											name="conType{{trIndex}}" ></selectivity> -->
												<span>{{row.conType}}</span>
											
											</td>
											<td class="width_1" align="center">
										<div class="row">

											<input type="checkbox" data-ng-model="row.hazardous"
												id="hazardous{{trIndex}}" name="hazardous{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(hazardous)'}}">


										</div>
									</td>
									<td class="width_1" align="center">
										<div class="row">

											<input type="checkbox" data-ng-model="row.oog" id="oog"
												name="oog{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(oog)'}}">


										</div>
									</td>
									<!-- <td ><input type="text"
										class="form-control input-sm text-right" name="mrg"
										property="row.mrg" id="mrg{{trIndex}}"
										ng-model="row.mrg"
										friendly-name="{{ 'Row' + ($index+1) + '(mrg)'}}"
										disabled="true" /></td> -->
										<td >
										<!-- <selectivity list="currencyList"
											property="row.localCurrency" 
											ng-model="row.localCurrency"  
											name="localCurrency{{trIndex}}"></selectivity> -->
												<span>{{row.currencyName}}</span></td>
									<td >
									<!-- <input type="text"
										class="form-control input-sm text-right" name="quotedRate"
										property="row.quotedRate" id="quotedRate{{trIndex}}"
										ng-model="row.quotedRate"
										
										friendly-name="{{ 'Row' + ($index+1) + '(quotedRate)'}}" /> -->
										<span>{{row.quotedRate}}</span>
										</td>

									<!-- <td >
									<input type="text"
										class="form-control input-sm text-right" name="volume"
										property="row.volume" id="volume{{trIndex}}"
										ng-model="row.volume"
										
										friendly-name="{{ 'Row' + ($index+1) + '(volume)'}}" />
										</td> -->
									
										<!-- <td ><input type="text"
										class="form-control input-sm text-right" name="freeDays"
										property="row.freeDays" id="freeDays{{trIndex}}"
										ng-model="row.freeDays"
										friendly-name="{{ 'Row' + ($index+1) + '(freeDays)'}}"
										 /></td> -->
								</tr>
							</tbody>
						</table>

						<!-- <button ng-click="addRow()" class="btn btn-sm btn-info"
							ng-disabled="subForm.$invalid" type="button">
							<i class="fa fa-plus"></i>
						</button>
						<button ng-click="removeRow()" class="btn btn-sm btn-danger"
							ng-disabled="userForm{{$index}}.$invalid" type="button">
							<i class="fa  fa-trash-o"></i>
						</button> -->
						<div class="col-sm-12 col-md-4 col-lg-4" style="position: relative;left: 74%;">
					<fieldset>
						<div class="form-group">
							<label class="col-md-6 control-label"> Total <span
								style="color: red;"></span>
							</label>
							<div class="col-md-5" style="margin-top: 1.5%;">

								<!-- <selectivity list="polList" property="AgencyTariffData.pol" id="pol"></selectivity> -->
								<label><b>{{mrgOrigintotal}}</b></label>
							</div>
						</div>
					</fieldset>
					
				</div>
				
					</div>
					<br><br>
						<br><br>
							<br><br>
					</tab>
					</tabset>
					<tabset justified="true" class="tab-container"> <tab
						heading="Local Charges (Destination)"
						style="background:#5F9EA0;  ">
					<div>
						<table class="table table-striped b-t b-light">
							<tr>

								<th colspan=1 class="width_1 "><label
									class="i-checks m-b-none"> <input type="checkbox"
										ng-click="checkAll()" ng-model="mrg.checkAll"> <i></i>
								</label></th>

								<th >Charge Type<span
									style="color: red"></span></th>
								<th >Container Type<span
									style="color: red"></span></th>
									<th >Hazardous<span
									style="color: red;"> </span></th>
								<th >Is OOG<span
									style="color: red;"> </span></th>
								<!-- <th >Tariff<span
									style="color: red"></span></th> -->
									<th >Currency<span
									style="color: red"></span></th>
								<th >Rate<span
									style="color: red"></span></th>
								<!-- <th >Volume</th> -->
								<!-- 	<th >Free Days<span
									style="color: red;"> </span></th>	 -->

							</tr>
							<tbody ng-repeat="(trIndex, row) in mrg.mrgDtldestination"
								ng-controller="mrgtableCtrl">
								<tr>
									<td><label class="i-checks m-b-none"> <input
											type="checkbox" ng-model="row.select" id="section{{trIndex}}">
											<i></i>
									</label></td>


									<td >
									<!-- <selectivity list="chargeTypeList"
											property="row.chargeType" id="chargeType{{trIndex}}"
											ng-model="row.chargeType" 
											name="chargeType{{trIndex}}"
											friendly-name="{{ 'Row' + ($index+1) + '(chargeType)'}}"											
											form-name="mrgForm1"></selectivity> -->
											<span>{{row.chargeType}}</span>
											</td>
									<td >
									<!-- <selectivity list="conTypeList"
											property="row.conType"  
											ng-model="row.conType"  
											name="conType{{trIndex}}" ></selectivity> -->
												<span>{{row.conType}}</span>
											
											</td>
											<td class="width_1" align="center">
										<div class="row">

											<input type="checkbox" data-ng-model="row.hazardous"
												id="hazardous{{trIndex}}" name="hazardous{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(hazardous)'}}">


										</div>
									</td>
									<td class="width_1" align="center">
										<div class="row">

											<input type="checkbox" data-ng-model="row.oog" id="oog"
												name="oog{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(oog)'}}">


										</div>
									</td>
									<!-- <td ><input type="text"
										class="form-control input-sm text-right" name="mrg"
										property="row.mrg" id="mrg{{trIndex}}"
										ng-model="row.mrg"
										friendly-name="{{ 'Row' + ($index+1) + '(mrg)'}}"
										disabled="true" /></td> -->
										<td >
										<!-- <selectivity list="currencyList"
											property="row.localCurrency" 
											ng-model="row.localCurrency"  
											name="localCurrency{{trIndex}}"></selectivity> -->
												<span>{{row.currencyName}}</span></td>
									<td >
									<!-- <input type="text"
										class="form-control input-sm text-right" name="quotedRate"
										property="row.quotedRate" id="quotedRate{{trIndex}}"
										ng-model="row.quotedRate"
										
										friendly-name="{{ 'Row' + ($index+1) + '(quotedRate)'}}" /> -->
										<span>{{row.quotedRate}}</span>
										</td>

									<!-- <td >
									<input type="text"
										class="form-control input-sm text-right" name="volume"
										property="row.volume" id="volume{{trIndex}}"
										ng-model="row.volume"
										
										friendly-name="{{ 'Row' + ($index+1) + '(volume)'}}" />
										</td> -->
									
										<!-- <td ><input type="text"
										class="form-control input-sm text-right" name="freeDays"
										property="row.freeDays" id="freeDays{{trIndex}}"
										ng-model="row.freeDays"
										friendly-name="{{ 'Row' + ($index+1) + '(freeDays)'}}"
										 /></td> -->
								</tr>
							</tbody>
						</table>

						<!-- <button ng-click="addRow()" class="btn btn-sm btn-info"
							ng-disabled="subForm.$invalid" type="button">
							<i class="fa fa-plus"></i>
						</button>
						<button ng-click="removeRow()" class="btn btn-sm btn-danger"
							ng-disabled="userForm{{$index}}.$invalid" type="button">
							<i class="fa  fa-trash-o"></i>
						</button> -->
						<div class="col-sm-12 col-md-4 col-lg-4" style="position: relative;left: 74%;">
					<fieldset>
						<div class="form-group">
							<label class="col-md-6 control-label"> Total <span
								style="color: red;"></span>
							</label>
							<div class="col-md-5" style="margin-top: 1.5%;">

								<!-- <selectivity list="polList" property="AgencyTariffData.pol" id="pol"></selectivity> -->
								<label><b>{{mrgDesttotal}}</b></label>
							</div>
						</div>
					</fieldset>
				</div>
					</div>
					<br><br>
					</tab>
					</tabset>
					<div>
						<table class="table table-striped b-t b-light">
							<tr>

								<th colspan=1 class="width_1 "><label
									class="i-checks m-b-none"> <input type="checkbox"
										ng-click="checkAllFreeDays()" ng-model="mrg.checkAllFreeDays"> <i></i>
								</label></th>
 
								<th >Container Type<span
									style="color: red"></span></th>
								 
									<th >POL Free Days<span
									style="color: red;"> </span></th>	
									<th >POL Free Days (Demurrage)<span
									style="color: red;"> </span></th>
								<th >POD Free Days (Detention)<span
									style="color: red;"> </span></th>			
								<th >POD Free Days (Demurrage)<span
									style="color: red;"> </span></th>		
							</tr>
							<tbody ng-repeat="(trIndex1, row) in mrg.mrgFreeDaysDtl"
								ng-controller="mrgtableCtrl">
								<tr>
									<td><label class="i-checks m-b-none"> <input
											type="checkbox" ng-model="row.select" id="section{{trIndex1}}">
											<i></i>
									</label></td>
 
									<td >
									<!-- <selectivity list="conTypeList"
											property="row.conType" 
											ng-model="row.conType"  
											name="conType{{trIndex1}}" ></selectivity> -->
												<span>{{row.conType}}</span>
											</td>
									  
									 
									
									 

									
										<td >
										<!-- <input type="text"
										class="form-control input-sm text-right" name="freeDays"
										property="row.polFreeDays" id="polFreeDays{{trIndex}}"
										ng-model="row.polFreeDays"
										friendly-name="{{ 'Row' + ($index+1) + '(Pol FreeDays)'}}"
										 /> -->
										 	<span>{{row.polFreeDays}}</span>
										 </td>
										<td >
										<!-- <input type="text"
										class="form-control input-sm text-right" name="freeDaysdemurrage"
										property="row.polFreeDaysdemurrage" id="polFreeDaysdemurrage{{trIndex}}"
										ng-model="row.polFreeDaysdemurrage"
										friendly-name="{{ 'Row' + ($index+1) + '(Pol FreeDaysdemurrage)'}}"
										 /> -->
										  	<span>{{row.polFreeDaysdemurrage}}</span>
										 </td>
										 <td >
										 <!-- <input type="text"
										class="form-control input-sm text-right" name="freeDays"
										property="row.podFreeDays" id="podFreeDays{{trIndex1}}"
										ng-model="row.podFreeDays"
										friendly-name="{{ 'Row' + ($index+1) + '(Pod FreeDays)'}}"
										 /> -->
										 	<span>{{row.podFreeDays}}</span>
										 </td>
										 <td >
										 <!-- <input type="text"
										class="form-control input-sm text-right" name="freeDaysdemurrage"
										property="row.podFreeDaysdemurrage" id="podFreeDaysdemurrage{{trIndex1}}"
										ng-model="row.podFreeDaysdemurrage"
										friendly-name="{{ 'Row' + ($index+1) + '(Pod FreeDaysdemurrage)'}}"
										 /> -->
										 	 	<span>{{row.podFreeDaysdemurrage}}</span>
										 </td>
								</tr>
							</tbody>
						</table>

						<!-- <button ng-click="addRowFreeDays()" class="btn btn-sm btn-info"
							ng-disabled="subForm.$invalid" type="button">
							<i class="fa fa-plus"></i>
						</button> -->
						<button ng-click="removeRowFreeDays()" class="btn btn-sm btn-danger"
							ng-disabled="userForm{{$index}}.$invalid" type="button">
							<i class="fa  fa-trash-o"></i>
						</button>
					</div>
					
					</tab></tabset>
				</div>
				
				
				
				
				
				
				
				
				
				
				
				
				
							
							
							
							
							
							
			 <div class="row pl2pc pr10pc">
<legend>Trade Management</legend>
     	<div class="row ">




     <div class="col-md-4">
      <div class="form-group">
       <label class="col-md-5 control-label">Person-1</label>
       <div class="col-md-7">
       
									<input type="text" class="form-control input-sm" placeholder="Please Enter Person-1"
										ng-disabled="disabled" name="floperson1"  data-toggle="tooltip" title="Please Enter Company Constitution"
										ng-model="mrg.floperson1" id="floperson1"  validation="required" 
										form-name="mrgForm" >
    
       </div>
      </div>
     </div>
     
       <div class="col-md-4">
      <div class="form-group">
       <label class="col-md-5 control-label">P-1-Review Date</label>
       <div class="col-md-7">
       <ng-bs3-datepicker
									    data-ng-model="mrg.reviewdateflo1" 
										id="reviewdateflo1" name="reviewdateflo1"
										friendly-name="reviewdateflo1" />
       </div>
      </div>
     </div>
     
       <div class="col-md-4">
      <div class="form-group">
       <label class="col-md-5 control-label">Revisions Made 1</label>
       <div class="col-md-7">
       
									<input type="text" class="form-control input-sm" placeholder="Please Enter Revision Made"
									 name="revesion1"  data-toggle="tooltip" title="Please Enter Company Constitution"
										ng-model="mrg.revesion1" id="revesion1"  validation="required" 
										form-name="mrgForm" >
    
       </div>
      </div>
     </div>
     </div>
     <br>
     
     <div class="row">
     
     <div class="col-md-4">
      <div class="form-group">
       <label class="col-md-5 control-label">Person-2</label>
       <div class="col-md-7">
       
									<input type="text" class="form-control input-sm" placeholder="Please Enter Person-2"
										ng-disabled="disabled" name="floperson2"  data-toggle="tooltip" 
										ng-model="mrg.floperson2" id="floperson2"  validation="required" 
										form-name="mrgForm" >
       </div>
      </div>
     </div>
     
     <div class="col-md-4">
      <div class="form-group">
       <label class="col-md-5 control-label">P-2-Review Date</label>
       <div class="col-md-7">
       <ng-bs3-datepicker
									    data-ng-model="mrg.reviewdateflo" 
										id="reviewdateflo" name="reviewdateflo"
										friendly-name="reviewdateflo" />
       </div>
      </div>
     </div>
     
         <div class="col-md-4">
      <div class="form-group">
       <label class="col-md-5 control-label">Revisions Made 2</label>
       <div class="col-md-7">
       
									<input type="text" class="form-control input-sm" placeholder="Please Enter Revision Made"
										 name="revesion2"  data-toggle="tooltip" 
										ng-model="mrg.revesion2" id="revesion2"  validation="required" 
										form-name="mrgForm" >
       </div>
      </div>
     </div>
     </div>
     <br> <br>
     	<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
						<%--  <security:authorize access="hasRole('F4014_${export}')">
								<button ng-if="local.review!='REVIEWED'" class="btn btn-primary" type="reset"
								class="btn btn-success" ng-click="review(local)">
								<i class="fa fa-review"></i> Review
							</button>
							</security:authorize> --%>
				  <security:authorize access="hasRole('F4014_${export}')">
     <button   class="btn btn-primary" type="reset"
								class="btn btn-success" ng-click="reviewflo(mrg)">
								<i class="fa fa-review"></i> Review
							</button>
							</security:authorize>
						</div>
					</div>
				</div>
   
   
    </div>
    
     <%-- <div class="row pl2pc pr10pc">
<legend>Agent</legend>
     <div class="col-md-3">
      <div class="form-group">
       <label class="col-md-5 control-label">Person-1</label>
       <div class="col-md-7"><input type="text" class="form-control input-sm" placeholder="Please Enter Person-1"
										ng-disabled="disabled" name="agentperson1"  data-toggle="tooltip" 
										ng-model="mrg.agentperson1" id="agentperson1"  validation="required" 
										form-name="localForm" >
       </div>
      </div>
     </div>
          <div class="col-md-3">
      <div class="form-group">
       <label class="col-md-5 control-label">P-1-Review Date</label>
       <div class="col-md-7">
       <ng-bs3-datepicker
									    data-ng-model="mrg.agentreviewdate1" 
										id="agentreviewdate1" name="agentreviewdate1"
										friendly-name="agentreviewdate1" />
       </div>
      </div>
      
     </div>
     <div class="col-md-3">
      <div class="form-group">
       <label class="col-md-5 control-label">Person-2</label>
       <div class="col-md-7">
      <input type="text" class="form-control input-sm" placeholder="Please Enter Person-2"
										ng-disabled="disabled" name="agentperson2"  data-toggle="tooltip" 
										ng-model="mrg.agentperson2" id="agentperson2"  validation="required" 
										form-name="localForm" >
       </div>
      </div>
     </div>
     <div class="col-md-3">
      <div class="form-group">
       <label class="col-md-5 control-label">P-2-Review Date</label>
       <div class="col-md-7">
       <ng-bs3-datepicker
									    data-ng-model="local.agentreviewdate" 
										id="agentreviewdate" name="agentreviewdate"
										friendly-name="agentreviewdate" />
       </div>
      </div>
      
     </div>
      <br> <br>
			<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
						 <security:authorize access="hasRole('F4014_${export}')">
								<button ng-if="local.review!='REVIEWED'" class="btn btn-primary" type="reset"
								class="btn btn-success" ng-click="review(local)">
								<i class="fa fa-review"></i> Review
							</button>
							</security:authorize>
						 <security:authorize access="hasRole('F4014_${export}')">
   <button  class="btn btn-success" type="reset"
								class="btn btn-success" ng-click="reviewagent(mrg)">
								<i class="fa fa-review"></i> Review
							</button>
							</security:authorize>
						</div>
					</div>
				</div>
							
							
							
    </div>		 --%>		
				
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="content">
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12">
										<!-- <button class="btn btn-success" type="button" ng-if="!edit"
											ng-click="draftSubmit(mrgForm,mrg)" id="mrgsave">
											<i class="fa fa-save"></i> Save as Draft
										</button> -->
										<!-- <button class="btn btn-success" type="button" ng-if="!edit" ng-disabled="check"
											ng-click="Submit(mrgForm,mrg)" id="mrgsave">
											<i class="fa fa-save"></i> Save
										</button> -->
										<!-- <button class="btn btn-success" type="button" ng-if="edit"
											ng-click="submitupdatePending(mrgForm,mrg)">
											<i class="fa fa-save"></i> Submit
										</button> -->
										<!-- <button class="btn btn-success" type="button" ng-if="edit"
											ng-click="submitupdate(mrgForm,mrg)">
											<i class="fa fa-save"></i> Update
										</button> -->
										
										<!-- <button class="btn btn-success" type="button" ng-if="rejectflag == 'Rejected'"
											ng-click="submitupdate(mrgForm,mrg)">
											<i class="fa fa-save"></i> ReSubmit
										</button> -->
										<button class="btn btn-danger" ng-click="cancelDraft()"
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
</div>



