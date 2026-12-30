<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<style type="text/css">
.nav-justified>li, .nav-tabs.nav-justified>li {
	background-color: #3B8A8A;
}

.textareath {
	resize: vertical;
	max-height: 124px;
}

.ngdialog-content {
	width: 50% !important;
	bottom: 160px !important;
	margin: 0 auto !important;
}
.special-table th, .special-table td {
  border: 1px solid black;
  border-radius: 10px;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
	</div>
	<tabset justified="true" class="tab-container"> <tab
		heading="{{tabs[0].title}}">
	<div class="panel-body">
		<form class="form-horizontal" method="POST" name="CustomerMasterForm"
			novalidate>
			<div class="row">
				<div class="col-sm-12 col-md-12 col-lg-6">
					<fieldset>
						<div class="form-group" ng-if="CustomerMasterEditData.conIdEdit">
							<label class="col-md-4 control-label"> Customer ID <span
								style="color: red;"></span>
							</label>
							<div class="col-md-5">
								<label class="col-md-6 control-label"
									ng-if="CustomerMasterEditData.isEdit">{{CustomerMasterData.customerCode}}</label>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> Customer Name <span
								style="color: red;">*</span>
							</label>
							<div class="col-md-5">
								<input type="text" class="form-control input-sm text-uppercase"
									id="txtCustomerName" name="Customer Name"
									ng-model="CustomerMasterData.customerName" maxlength="100"
									validation="required" friendly-name="Customer Name"
									form-name="CustomerMasterForm"
									typeahead="ac.customerName as ac.customerName for ac in customerTypeHeadList| filter:$viewValue |limitTo:10 | concatCustomerName:$viewValue"
									typeahead-min-length='1'
									typeahead-input-formatter="fetchSelectedCustomerName($model,CustomerMasterData)"
									ng-disabled=" ((CustomerMasterData.customerCode!=undefined && CustomerMasterData.customerCode!=null && CustomerMasterData.customerCode !='') ?true:disabled) && (userId !='M001')" />
							</div>
						</div>
						<div class="form-group">
							<label class="control-label col-md-4"> Address <span
								style="color: red;">*</span> <!-- <span class="error" ng-show="CustomerMasterData.address.$error.maxlength">
                                                              Too long!</span>    -->
							</label>
							<div class="col-md-5">
								<textarea data-ng-model="CustomerMasterData.address"
									id="address" name="Address"
									class="form-control custom-scroll width_100 textareath"
									rows="2" maxlength="200" friendly-name="Address"
									validation="required" ng-disabled="disabled">
			            </textarea>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> Area <span
								style="color: red;">*</span>
							</label>
							<div class="col-md-5">
								<input type="text" class="form-control input-sm" id="area"
									name="area" ng-model="CustomerMasterData.area"
									friendly-name="Area" maxlength="50" validation="required"
									ng-disabled="disabled">
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> Country Name <span
								style="color: red;">*</span>
							</label>
							<div class="col-md-5">
								<selectivity list="countryList"
									data-ng-model="CustomerMasterData.countryName"
									property="CustomerMasterData.countryName" id="countryName"
									object="countryName" name="countryName" validation="required"
									friendly-name="Country Name" form-name="CustomerMasterForm"
									disabled="disabled"></selectivity>
							</div>
						</div>
						
							<div class="form-group">
							<label class="col-md-4 control-label"> Territory Code <span
								style="color: red;">*</span>
							</label>
							<div class="col-md-5">
								<selectivity list="territoryCodeList"
									ng-model="CustomerMasterData.territoryCode"
									
									property="CustomerMasterData.territoryCode" 
									 data-value-property="text"
    								data-text-property="text"
									id="territoryCode"
									name="territoryCode" validation="required"
									friendly-name="territoryCode" form-name="CustomerMasterForm"></selectivity>
							</div>
						</div>
						
						
							
							<div class="form-group">
								<label class="col-md-4 control-label">Sales Person
								</label>
								<div class="col-md-5">
								<label class="col-md-6 control-label" style="text-align: left;">{{CustomerMasterData.salesPerson}}</label>
								</div>
								
						</div>
						
						<div class="form-group">
							<label class="col-md-4 control-label"> Fax No </label>
							<div class="col-md-5">
								<input type="text" class="form-control input-sm" name="Fax No"
									" ng-model="CustomerMasterData.faxNo" id="faxNo" maxlength="40"
									ng-disabled="disabled">
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> Email </label>
							<div class="col-md-5">
								<input type="text" class="form-control input-sm" name="Email"
									ng-model="CustomerMasterData.email" id="email" maxlength="50"
									ng-disabled="disabled">
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> Currency <span
								style="color: red;">*</span>
							</label>
							<div class="col-md-5">
								<selectivity list="currencyList"
									ng-model="CustomerMasterData.currency"
									property="CustomerMasterData.currency" id="currency"
									object="currency" name="currency" validation="required"
									friendly-name="Currency Name" form-name="CustomerMasterForm"
									disabled="disabled"></selectivity>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> Booking Contact
								Person </label>
							<div class="col-md-5">
								<input type="text" class="form-control input-sm"
									name="Booking Contact Person"
									ng-model="CustomerMasterData.bookingCntctPrsn"
									id="bookingCntctPrsn" maxlength="100" ng-disabled="disabled"">
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> Pricing/Sales
								Contact Person </label>
							<div class="col-md-5">
								<input type="text" class="form-control input-sm"
									name="Pricing/Sales Contact Person" ng-disabled="disabled"
									ng-model="CustomerMasterData.pricingCntctPrsn"
									id="pricingCntctPrsn" maxlength="100">
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> Operations Contact
								Person </label>
							<div class="col-md-5">
								<input type="text" class="form-control input-sm"
									name="Operations Contact Person" ng-disabled="disabled"
									ng-model="CustomerMasterData.operationsCntctPrsn"
									maxlength="100" id="operationsCntctPrsn">
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> Finance Contact
								Person </label>
							<div class="col-md-5">
								<input type="text" class="form-control input-sm"
									name="Finance Contact Person" ng-disabled="disabled"
									ng-model="CustomerMasterData.financeCntctPrsn"
									id="financeCntctPrsn" maxlength="100">
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">Tel Number </label>
							<div class="col-md-5">
								<input type="text" class="form-control input-sm"
									name="Tel Number" ng-model="CustomerMasterData.teleNumber"
									id="teleNumber" maxlength="20" ng-disabled="disabled">
							</div>
						</div>

						<div class="form-group">
							<label class="col-md-4 control-label">Finance Attn </label>
							<div class="col-md-5">
								<input type="text" class="form-control input-sm"
									name="Tel Number" ng-model="CustomerMasterData.financeAttn"
									id="teleNumber" maxlength="20" ng-disabled="disabled">
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">Type </label>
							<div class="col-md-7">
								<div class="checkbox">
									<label class="i-checks checkbox-inline"> <input
										type="checkbox" class="checkbox style-0" name="shipper"
										ng-model="CustomerMasterData.shipper" ng-disabled="disabled">
										<i></i> Shipper
									</label> <label class="i-checks checkbox-inline"> <input
										type="checkbox" class="checkbox style-0" name="consignee"
										ng-model="CustomerMasterData.consignee" ng-disabled="disabled">
										<i></i> Consignee
									</label> <label class="i-checks checkbox-inline"> <input
										type="checkbox" class="checkbox style-0" name="notifyParty"
										ng-model="CustomerMasterData.notifyParty"
										ng-disabled="disabled"> <i></i> Notify Party
									</label> <label class="i-checks checkbox-inline"
										style="margin-left: 0px"> <input type="checkbox"
										class="checkbox style-0" name="agreementParty"
										ng-model="CustomerMasterData.agreementParty"
										ng-disabled="disabled"> <i></i> Agreement Party
									</label> <label class="i-checks checkbox-inline"
										style="margin-left: 0px;"> <input type="checkbox"
										class="checkbox style-0" name="jVPartner"
										ng-model="CustomerMasterData.jVPartner" ng-disabled="disabled">
										<i></i> JV Partner
									</label>
									<!--                 <label class="i-checks checkbox-inline" style="margin-left: 0px;">
            <input type="checkbox" class="checkbox style-0"  name="subSlot" ng-model="CustomerMasterData.subSlot">
            <i></i>Sub Slot
           </label> -->
								</div>
							</div>
						</div>
						<div class="form-group" ng-if="CustomerMasterData.jVPartner">
							<label class="col-md-4 control-label"> JV Type <span
								style="color: red;">*</span>
							</label>
							<div class="col-md-5">
								<label class="i-checks checkbox-inline"> <input
									type="checkbox" class="checkbox style-0" name="ShareofRVC"
									ng-true-value="'ShareofRVC'" ng-false-value="''"
									ng-model="CustomerMasterData.shareOfRVC" ng-disabled="disabled">
									<i></i> Share of RVC
								</label> <label class="i-checks checkbox-inline"> <input
									type="checkbox" class="checkbox style-0" name="SlotSwap"
									ng-true-value="'SlotSwap'" ng-false-value="''"
									ng-disabled="disabled" ng-model="CustomerMasterData.slotSwap">
									<i></i> Slot Swap
								</label> <label class="i-checks checkbox-inline"> <input
									type="checkbox" class="checkbox style-0" name="CRSS"
									ng-true-value="'CRSS'" ng-false-value="''"
									ng-disabled="disabled"
									ng-model="CustomerMasterData.costRevenueSpaceShare"> <i></i>
									Cost / Revenue / Space Sharing
								</label> <label class="i-checks checkbox-inline"> <input
									type="checkbox" class="checkbox style-0" name="DeadFreight"
									ng-true-value="'DeadFreight'" ng-false-value="''"
									ng-disabled="disabled"
									ng-model="CustomerMasterData.deadFreight"> <i></i> Dead
									Freight
								</label>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> Payment Center <span
								style="color: red;">*</span>
							</label>
							<div class="col-md-5">
								<selectivity list="paymentCenterList" disabled="disabled"
									ng-model="CustomerMasterData.paymentCenter"
									property="CustomerMasterData.paymentCenter" id="paymentCenter"
									object="paymentCenter" name="paymentCenter"
									friendly-name="Payment Center" validation="required"
									form-name="CustomerMasterForm"></selectivity>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">Active </label>
							<div class="col-md-5">
								<div class="checkbox">
									<label class="i-checks"> <input type="checkbox"
										class="checkbox style-0" ng-disabled="disabled" name="active"
										ng-model="CustomerMasterData.active" ng-true-value="'Y'"
										ng-false-value="'N'"> <i></i>
									</label>
								</div>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">Slot Operator </label>
							<div class="col-md-5">
								<div class="checkbox">
									<label class="i-checks"> <input type="checkbox"
										class="checkbox style-0" ng-disabled="disabled"
										name="slotOperator" ng-model="CustomerMasterData.slotOperator"
										ng-true-value="'Y'" ng-false-value="'N'"> <i></i>
									</label>
								</div>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">Email </label>
							<div class="col-md-7">
								<label class="i-checks checkbox-inline"> <input
									type="checkbox" name="booking"
									ng-model="CustomerMasterData.emailBooking" ng-true-value="'B'"
									ng-disabled="disabled" ng-false-value="''"> <i></i>
									Booking
								</label> <label class="i-checks checkbox-inline"> <input
									type="checkbox" name="pricing"
									ng-model="CustomerMasterData.emailPricing" ng-true-value="'P'"
									ng-disabled="disabled" ng-false-value="''"> <i></i>
									Pricing/Sales
								</label> <label class="i-checks checkbox-inline"> <input
									type="checkbox" name="operations"
									ng-model="CustomerMasterData.emailOperations"
									ng-true-value="'O'" ng-disabled="disabled" ng-false-value="''">
									<i></i> Operations
								</label> <label class="i-checks checkbox-inline"> <input
									type="checkbox" name="finance"
									ng-model="CustomerMasterData.emailFinance" ng-true-value="'F'"
									ng-disabled="disabled" ng-false-value="''"> <i></i>
									Finance
								</label>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">BL Related </label>
							<div class="col-md-5">
								<label class="i-checks"> <input type="checkbox"
									name="blRelated" ng-model="CustomerMasterData.blRelated"
									ng-true-value="'Y'" ng-disabled="disabled" ng-false-value="'N'">
									<i></i>
								</label>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">City </label>
							<div class="col-md-5">
								<selectivity list="portList" ng-model="CustomerMasterData.city"
									property="CustomerMasterData.city" disabled="disabled"
									id="city" object="city" name="city" friendly-name="City  Name"
									form-name="CustomerMasterForm"></selectivity>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">Attached File
								Format </label>
							<div class="col-md-5">
								<div class="radio radio-inline" style="padding-left: 0px;">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0"
										ng_model="CustomerMasterData.attachFileGroup"
										ng-disabled="disabled" value="P" name="attachFileGroup"
										checked="checked"> <i></i> PDF
									</label>
								</div>
								<div class="radio radio-inline">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0"
										ng_model="CustomerMasterData.attachFileGroup"
										ng-disabled="disabled" value="E" name="attachFileGroup"
										checked="checked"> <i></i> EDI
									</label>
								</div>
								<div class="radio radio-inline">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0"
										ng_model="CustomerMasterData.attachFileGroup"
										ng-disabled="disabled" value="H" name="attachFileGroup"
										checked="checked"> <i></i> HTML
									</label>
								</div>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">Is Vessel Operator?
							</label>
							<div class="col-md-5">
								<div class="radio radio-inline" style="padding-left: 0px;">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0" name="isVesselGrp"
										ng-disabled="disabled"
										ng_model="CustomerMasterData.isVesselGrp" value="Y"> <i></i>
										Yes
									</label>
								</div>
								<div class="radio  radio-inline">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0" name="isVesselGrp"
										ng-disabled="disabled"
										ng_model="CustomerMasterData.isVesselGrp" value="N"
										checked="checked" name="gear"> <i></i> No
									</label>
								</div>
							</div>
						</div>
						<div class="form-group"
							ng-if="userId=='M001' || userId=='E046' || userId=='E276' || userId=='E825' || userId=='E894' || userId=='E812' || 
							userId=='E640' || userId=='E1447' ||  userId=='E1086' || userId=='E907' || userId=='E807' || userId=='E374' || userId=='E476' || userId=='E1026' || userId=='E365' || userId=='E1226' || userId=='E1255' || userId=='E1382'">
							<label class="col-md-4 control-label">Centralized/Local</label>
							
							<div class="col-md-6">
								<div class="radio radio-inline" style="padding-left: -100px;">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0" ng-disabled="disabled"
										ng_model="CustomerMasterData.centralizedactive"
										value="Y"
										name="centralizedactive" checked="checked"> <i></i>
										Centralized
									</label>
								</div>
								<div class="radio radio-inline">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0" ng-disabled="disabled"
										ng_model="CustomerMasterData.centralizedactive"
										 value="N"
										name="centralizedactive" checked="checked"> <i></i>
										Local
									</label>
								</div>

							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">Approved By Legal</label>
							
							<div class="col-md-6">
								<div class="radio radio-inline" style="padding-left: -100px;">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0" 
										ng_model="CustomerMasterData.legalapprove"
										value="Y"
										name="legalapprove" checked="checked"> <i></i>
										YES
									</label>
								</div>
								<div class="radio radio-inline">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0" 
										ng_model="CustomerMasterData.legalapprove"
										 value="N"
										name="legalapprove" checked="checked"> <i></i>
										NO
									</label>
								</div>

							</div>
						</div>
						
							
						
					</fieldset>
				</div>
				<div class="col-sm-12 col-md-12 col-lg-6">
					<fieldset>
						<div class="form-group">
							<label class="col-md-4 control-label"> Customer ShortName
								<span style="color: red;">*</span>
							</label>
							<div class="col-md-5">
								<input type="text" class="form-control input-sm text-uppercase"
									name="Customer Short Name"
									ng-model="CustomerMasterData.customerShortName"
									message-id="customerShortName" id="txtCustomerShortName"
									validation="required" friendly-name="Customer Short Name"
									form-name="CustomerMasterForm" maxlength="10"
									ng-disabled="(CustomerMasterData.customerCode!=undefined && CustomerMasterData.customerCode!=null && CustomerMasterData.customerCode !=''  && !CustomerMasterData.customerCode.startsWith('CP')) ?true:disabled"
									typeahead="r.id as r.id for r in customerShortNameList| filter:$viewValue |limitTo:10 | concatCustomerShortName:$viewValue"
									typeahead-min-length='1' />
							</div>
							<!--   <div class="col-md-5" ng-if="(CustomerMasterData.customerCode!=undefined && CustomerMasterData.customerCode!=null && CustomerMasterData.customerCode !='') ">
         <input type="text" class="form-control input-sm text-uppercase" name="Customer Short Name" ng-model="CustomerMasterData.customerShortName" message-id="customerShortName"
         id="txtCustomerShortName"   friendly-name="Customer Short Name" form-name="CustomerMasterForm" maxlength="6" ng-disabled="true"
          />
        </div>
         <div class="col-md-5" ng-if="(CustomerMasterData.customerCode==undefined || CustomerMasterData.customerCode==null || CustomerMasterData.customerCode =='') ">
        <input type="text" class="form-control input-sm text-uppercase" name="Customer Short Name" ng-model="CustomerMasterData.customerShortName" message-id="customerShortName"
         id="txtCustomerShortName" validation="required" friendly-name="Customer Short Name" form-name="CustomerMasterForm" maxlength="6" ng-disabled="disabled"
         typeahead="r.id as r.id for r in customerShortNameList| filter:$viewValue |limitTo:10 | concatCustomerShortName:$viewValue" typeahead-min-length='1' />
        -->
						</div>
						<!--  <div class="form-group">
       <label class="col-md-4 control-label">
        Address1
       
       </label>
       <div class="col-md-5">
        <textarea data-ng-model="CustomerMasterData.address1" id="address1" ng-disabled="disabled" name="Address1" class="custom-scroll width_100 textareath" rows="2"
         friendly-name="Address1" maxlength="200" >
	            </textarea>
       </div>
      </div> -->
						<!--  <selectivity list="typeofCustomerList" property="CustomerMasterData.typeofCustomer" id="typeofCustomer_id" disabled="true"></selectivity> -->
						<!--   <input type="hidden" class="text-right form-control input-sm pull-right"  id="typeofCustomer_id" value="Customer" disabled> -->
						<div class="form-group">
							<label class="col-md-4 control-label">Tel Office No </label>
							<div class="col-md-5">
								<input type="text" class="form-control input-sm"
									ng-disabled="disabled" name="Tel Office No"
									ng-model="CustomerMasterData.telOfficeNum" id="telOfficeNum"
									maxlength="40">
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">Telex No </label>
							<div class="col-md-5">
								<input type="text" class="form-control input-sm"
									ng-disabled="disabled" name="Telex No"
									ng-model="CustomerMasterData.telexNum" id="telexNum"
									maxlength="20">
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">Cr-Limit(USD) <span
								style="color: red;">*</span></label>
							<div class="col-md-5">
								<input type="text" text-align="right" placeholder="0.00"
									class="text-right form-control input-sm pull-right"
									name="Cr-Limit(USD)" ng-model="CustomerMasterData.crLimit"
									id="crLimit" ng-disabled="disabled" validation="required"
									friendly-name="Cr-Limit(USD)"
									ng-pattern-restrict="^\d+(?:\.\d{0,2})?$">
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">Exchange Rate </label>
							<div class="col-md-5">
								<input type="text" class="form-control input-sm text-right"
									ng-disabled="disabled" name="Exchange Rate"
									ng-pattern-restrict="^\d+(?:\.\d{0,3})?$"
									ng-model="CustomerMasterData.exchangeRate" id="exchangeRate">
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> Arrival Notice Contact Person Email</label>
							<div class="col-md-5">
								<input type="text" class="form-control input-sm"
									ng-disabled="disabled" name="Booking Contact Person Email"
									ng-model="CustomerMasterData.bookingCntctPrsnEmail"
									maxlength="500" id="bookingCntctPrsnEmail">
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> Pricing/Sales
								Contact Person Email </label>
							<div class="col-md-5">
								<input type="text" class="form-control input-sm"
									ng-disabled="disabled"
									name="Pricing/Sales Contact Person Email"
									ng-model="CustomerMasterData.pricingCntctPrsnEmail"
									maxlength="500" id="pricingCntctPrsnEmail">
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> Operations Contact
								Person Email </label>
							<div class="col-md-5">
								<input type="text" class="form-control input-sm"
									ng-disabled="disabled" name="Operations Contact Person Email"
									ng-model="CustomerMasterData.operationsCntctPrsnEmail"
									id="operationsCntctPrsnEmail" validator="email"
									valid-method="submit" message-id="operationsCntctPrsnEmail"
									maxlength="500">
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> Finance Contact
								Person Email </label>
							<div class="col-md-5">
								<input type="text" class="form-control input-sm"
									ng-disabled="disabled" name="Finance Contact Person Email"
									ng-model="CustomerMasterData.financeCntctPrsnEmail"
									id="financeCntctPrsnEmail" validator="email"
									valid-method="submit" maxlength="500"
									message-id="financeCntctPrsnEmail">
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> TDR Contact Email </label>
							<div class="col-md-5">
								<input type="text" class="form-control input-sm"
									ng-disabled="disabled" name="Arrival Contact Person Email"
									ng-model="CustomerMasterData.arrivalnoticeEmail"
									id="arrivalnoticeEmail" validator="email"
									valid-method="submit" maxlength="500"
									message-id="arrivalnoticeEmail">
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> Fax Num </label>
							<div class="col-md-5">
								<input type="text" class="form-control input-sm"
									ng-disabled="disabled" name="Fax No" id="faxNum"
									ng-model="CustomerMasterData.faxNum" maxlength="20">
							</div>
						</div>

						<div class="form-group">
							<label class="col-md-4 control-label"> Invoice Email Id </label>
							<div class="col-md-5">
								<input type="text" class="form-control input-sm" name="Fax No"
									ng-disabled="disabled" id="invoiceEmailId"
									ng-model="CustomerMasterData.invoiceEmailId" maxlength="500">
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> Customer Category
								<span style="color: red;">*</span>
							</label>
							<div class="col-md-5">
							<!-- <select class="form-control input-sm" ng-model="CustomerMasterData.customer_category">
											<option value="">Select</option>
											<option value="1">CAT A</option>
											<option value="2">CAT B NVOCC</option>
											<option value="3">CAT B MLO</option>
											<option value="4">CAT C SPL</option>
											<option value="5">CAT C</option>

										</select> -->
								<!--      <selectivity list="customerCategoryList" property="CustomerMasterData.customer_category" id="customer_category_id"></selectivity> -->
								<selectivity list="customerCategoryList" disabled="disabled"
									ng-model="CustomerMasterData.customer_category"
									property="CustomerMasterData.customer_category"
									id="customer_category" object="customer_category"
									validation="required" name="customer_category"
									friendly-name="Customer Category"
									form-name="CustomerMasterForm"></selectivity> 
							</div>
								<button style="color: blue;" ng-click=checkCateHistory(CustomerMasterData.customerCode)><i class="fa fa-info"></i></button>
						</div>
						<div class="form-group" ng-if = "checkCategory && isEdit"  >
								<label class="col-md-4 control-label">From Date<span
									style="color: red;">*</span></label>
								<div class="col-md-5">
									<ng-bs3-datepicker data-ng-model="CustomerMasterData.fromDate"
										date-format="DD/MM/YYYY HH:mm" form-name="CustomerMasterForm"
										name="fromDate" id="fromDate" validation="required"
										friendly-name="from Date" />
								</div>
							</div>
							<!-- <div class="form-group" ng-if = "checkCategory"> 
								<label class="col-md-4 control-label">To Date<span
									style="color: red;">*</span></label>
								<div class="col-md-5">
									<ng-bs3-datepicker data-ng-model="CustomerMasterData.toDate"
										date-format="DD/MM/YYYY HH:mm" form-name="CustomerMasterForm"
										name="toDate" id="toDate" validation="required"
										friendly-name="to Date" />
								</div>
							</div> -->
						<div class="form-group" >
							<label class="col-md-4 control-label">SubSlot </label>
							<div class="col-md-5">
								<div class="checkbox">
									<label class="i-checks"> <input type="checkbox"
										class="checkbox style-0" ng-disabled="disabled" name="subSlot"
										ng-model="CustomerMasterData.subSlot" ng-true-value="'Y'"
										ng-false-value="'N'"> <i></i>
									</label>
								</div>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">Credit Customer
								Type </label>
							<div class="col-md-5">
								<div class="checkbox">
									<label class="i-checks"> <input type="checkbox"
										name="creditCustType" ng-disabled="disabled"
										ng-model="CustomerMasterData.creditCustType"
										ng-true-value="'Y'" ng-false-value="'N'"> <i></i>
									</label>
								</div>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">Type Of Customer </label>
							<div class="col-md-7">
								<div class="radio radio-inline" style="padding-left: 0px;">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0" ng-disabled="disabled"
										ng_model="CustomerMasterData.typeOfCustGrp" value="C"
										name="typeOfCustGrp" checked="checked"> <i></i> Credit
									</label>
								</div>
								<div class="radio radio-inline">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0" ng-disabled="disabled"
										ng_model="CustomerMasterData.typeOfCustGrp" value="P"
										name="typeOfCustGrp" checked="checked"> <i></i> Prior
										Loading
									</label>
								</div>
								<div class="radio radio-inline">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0" ng-disabled="disabled"
										ng_model="CustomerMasterData.typeOfCustGrp" value="D"
										name="typeOfCustGrp" checked="checked"> <i></i>
										Deposit Check
									</label>
								</div>
							</div>
						</div>
						<div class="form-group"
							ng-if="CustomerMasterData.typeOfCustGrp=='C'">
							<div class="col-md-6">
								<label class="col-md-7 control-label"> Credit Amount <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<input type="text" class="text-right form-control input-sm"
										ng-disabled="disabled" placeholder="0.00" name="Credit Amount"
										ng-model="CustomerMasterData.creditLimitAmt">
								</div>
							</div>
							<div class="col-md-6">
								<label class="col-md-7 control-label"> Credit Days <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<input type="text" class="text-right form-control input-sm"
										ng-disabled="disabled" placeholder="0.00" name="Credit Days"
										ng-model="CustomerMasterData.creditLimitDays">
								</div>
							</div>
						</div>
						<div class="form-group"
							ng-if="CustomerMasterData.typeOfCustGrp=='D'">
							<label class="col-md-4 control-label"> Deposit Amount <span
								style="color: red;">*</span>
							</label>
							<div class="col-md-5">
								<input type="text" class="text-right form-control input-sm"
									placeholder="0.00" name="Deposit Amount"
									ng-model="CustomerMasterData.depositAmt"
									message-id="depositAmt" id="depositAmt" validator="required"
									ng-disabled="disabled" valid-method="submit">
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label">Company Type </label>
							<div class="col-md-7">
								<div class="radio radio-inline" style="padding-left: 0px;">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0" ng-disabled="disabled"
										ng_model="CustomerMasterData.companyTypeGrp" value="MLO"
										name="companyTypeGrp" checked="checked"> <i></i> MLO
									</label>
								</div>
								<div class="radio radio-inline">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0" ng-disabled="disabled"
										ng_model="CustomerMasterData.companyTypeGrp" value="NVOCC"
										name="companyTypeGrp" checked="checked"> <i></i> NVOCC
									</label>
								</div>
								<div class="radio radio-inline">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0" ng-disabled="disabled"
										ng_model="CustomerMasterData.companyTypeGrp" value="JV"
										name="Company TypeGrp" checked="checked"> <i></i> JV
									</label>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" ng-disabled="disabled"
											ng_model="CustomerMasterData.companyTypeGrp" value="AGENT"
											name="companyTypeGrp" checked="checked"> <i></i>
											AGENT
										</label>
									</div>
								</div>
							</div>
						</div>
						<div class="form-group "
							ng-if="CustomerMasterData.companyTypeGrp=='NVOCC'">
							<label class="col-md-4 control-label"> Category <span
								style="color: red;">*</span>
							</label>
							<div class="col-md-5">
								<selectivity list="categoryWiseList"
									property="CustomerMasterData.categoryWise"
									ng-disabled="disabled" id="categoryWise"
									friendly-name="Category" form-name="CustomerMasterForm">
							</div>
							<!--    <div class="col-md-5">
	          <selectivity list="categoryWiseList" property="CustomerMasterData.categoryWise" id="categoryWise"
	             validation="required" friendly-name= "Customer Category" form-name = "CustomerMasterForm" >
	              </div> -->
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> Controlling Agent
							</label>
							<div class="col-md-5">
								<selectivity list="controllingAgentList"
									property="CustomerMasterData.controllingAgent"
									disabled="disabled" id="controllingAgent"
									friendly-name="Customer Category"
									form-name="CustomerMasterForm">
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> Related Party </label>
							<div class="col-md-5">
								<label class="i-checks"> <input type="checkbox"
									class="checkbox style-0" name="relatedParty"
									ng-disabled="disabled"
									ng-model="CustomerMasterData.relatedParty" ng-true-value="'Y'"
									ng-false-value="'N'"> <i></i>
								</label>
							</div>
						</div>

						<div class="form-group">
							<label class="col-md-4 control-label"> GST / TRN / VAT
								Reg No </label>
							<div class="col-md-5">
								<input type="text" class="form-control input-sm" name="VAT No"
									id="vatNo" ng-model="CustomerMasterData.vatNo" maxlength="20">
							</div>
						</div>
						
						
									

						<div class="form-group" ng-if="reasonField">
							<label class="control-label col-md-4">Old Remarks</label>
							<div class="col-md-5">
								<textarea data-ng-model="CustomerMasterData.oldremarks"
									id="oldremarks" name="Old Remarks"
									class="form-control custom-scroll width_100 textareath"
									rows="4" friendly-name="Old Remarks" disabled>
        </textarea>
							</div>
						</div>

						<div class="form-group"
							ng-if="reasonField && !reasonFieldforActive && !reasonFieldforAddress">
							<label class="control-label col-md-4">Remarks</label>
							<div class="col-md-5">
								<textarea data-ng-model="CustomerMasterData.remarks"
									id="remarks" name="Remarks"
									class="form-control custom-scroll width_100 textareath"
									rows="2" maxlength="200" friendly-name="Remarks">
			            </textarea>
							</div>
						</div>
						<div class="form-group"
							ng-if="reasonField && (reasonFieldforActive || reasonFieldforAddress)">
							<label class="control-label col-md-4">Remarks<span
								style="color: red;">*</span></label>
							<div class="col-md-5">
								<textarea data-ng-model="CustomerMasterData.remarks"
									id="remarks" name="Remarks"
									class="form-control custom-scroll width_100 textareath"
									rows="2" maxlength="200" friendly-name="Remarks"
									validation="required">
			            </textarea>
							</div>
						</div>
						
						<div class="form-group"
							ng-if="!reasonFieldforActive&&!isEdit">
							<label class="control-label col-md-4">Remarks</label>
							<div class="col-md-5">
								<textarea data-ng-model="CustomerMasterData.remarks"
									id="remarks" name="Remarks"
									class="form-control custom-scroll width_100 textareath"
									rows="2" maxlength="200" friendly-name="Remarks">
			            </textarea>
							</div>
						</div>
						<div class="form-group"
							ng-if="!isEdit &&reasonFieldforActive">
							<label class="control-label col-md-4">Remarks<span
								style="color: red;">*</span></label>
							<div class="col-md-5">
								<textarea data-ng-model="CustomerMasterData.remarks"
									id="remarks" name="Remarks"
									class="form-control custom-scroll width_100 textareath"
									rows="2" maxlength="200" friendly-name="Remarks"
									validation="required">
			            </textarea>
							</div>
						</div>
						
						<div class="form-group">
										<label class="col-md-4 control-label">File Upload</label>
										<div class="col-md-6">
											<div class="input-group">
												<input type="file" class="form-control btn-primary"
													name="excelfile" ng-model="excelfile"
													onchange="angular.element(this).scope().uploadFile(this)" />

												<span class="input-group-btn ">
													<button class="btn btn-info input-sm" type="button"
														ng-click="adduploadfiles()" data-toggle="tooltip"
														title="Add File" form-name="CustomerMasterForm">
														<i class="fa fa-plus"></i>
													</button>
												</span>
											</div>
										</div>
									</div>
									
									<div class="col-sm-12 col-md-12 col-lg-12c">
										<div class=""
											ng-repeat="($index,filelist) in CustomerMasterData.fileList">
											<a id="tbnewExport{{$index}}" style="display: none"
												href="reportFile/Customer/{{filelist.customerCode}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a> {{$index+1}} ) <a
												href="reportFile/Customer/{{filelist.customerCode}}/{{filelist.filename}}"
												download="{{filelist.filename}}" style="color: green">{{filelist.filename}}</a>
												
												<button class="btn btn-default input-sm" type="button" ng-if = "!editdata"
												ng-click="deleteuploadfiles(filelist.filename,$index)"
												data-toggle="tooltip" title="Delete file">
												<i class="fa fa-trash" style="font-size: 24px; color: red"></i>
											</button>
												
												
												<%-- <security:authorize access="hasRole('F0200_D')">
											<button class="btn btn-default input-sm" type="button" ng-if = "editdata"
												ng-click="deleteuploadfiles(filelist.filename,$index)"
												data-toggle="tooltip" title="Delete file">
												<i class="fa fa-trash" style="font-size: 24px; color: red"></i>
											</button>
											</security:authorize> --%>
											<!-- <div ng-if="filelist.customerCode==''">
											<button class="btn btn-default input-sm" type="button"
												ng-click="deleteuploadfiles(filelist.filename)"
												data-toggle="tooltip" title="Delete file">
												<i class="fa fa-trash" style="font-size: 24px; color: red"></i>
											</button>
										</div> -->
										
										</div>
										
									</div>
						
						<!-- <div class="form-group"ng-if="!isEdit">
							<label class="col-md-4 control-label">Save As a Payer</label>
							
							<div class="col-md-6">
								<div class="radio radio-inline" style="padding-left: -100px;">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0" 
										ng_model="CustomerMasterData.savepayer"
										value="Y"
										name="savepayer" checked="checked"> <i></i>
										YES
									</label>
								</div>
								<div class="radio radio-inline">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0" 
										ng_model="CustomerMasterData.savepayer"
										 value="N"
										name="savepayer" checked="checked"> <i></i>
										NO
									</label>
								</div>

							</div>
						</div> -->


					</fieldset>
				</div>
			</div>
			
			<!-- 
			
			<div class="wrapper-md">
				<div class="panel panel-default">
					<section widget-grid id="widget-grid">
						<div class="row ">
							<article class="col-sm-12">
								<div>
									<div class="" st-table="displayedCollection"
										st-safe-src="rowCollection">
										<div class="widget-body no-padding ">
											<div class=" ">
												<table
													class="table table-striped b-t b-light table-hover dataTable no-footer">
													<thead class="dataTables-Main-Head">
														<tr>
															<th class="width_1 text-center">Select</th>
															<th class="width_1 text-center">S.No</th>
															<th class="width_20 text-center">POL</th>
															<th class="width_20 text-center">POD</th>
															<th class="width_30 text-center">Payer</th>
															<th class="width_5 text-center">Email Id</th>
														</tr>
													</thead>
													<tbody class="dataTables-Main-Body">
														<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
															ng-repeat="customerVoyage in displayedCollection track by $index">
															<td class="width_1 text-center"><label
																class="i-checks m-b-none"> <input
																	type="checkbox" name="post[]"
																	ng-model="customerVoyage.checked" class="bulk-delete">
																	<i></i>
															</label></td>
															<td class="width_1 text-center">{{$index+1}}</td>
															<td class="width_20">
																<div class="col-md-6" style="width: 100%">
																	<selectivity list="portList"
																		property="customerVoyage.polCode"
																		id="polCode{{$index}}"
																		ng-model="customerVoyage.polCode"
																		name="polCode{{$index}}" validation="required"
																		friendly-name="{{ 'Row' + $index + '(POL)'}}"
																		form-name="CustomerMasterForm"></selectivity>
																</div>
															</td>
															<td class="width_20">
																<div class="col-md-6" style="width: 100%">
																	<selectivity list="portList"
																		property="customerVoyage.podCode"
																		id="podCode{{$index}}"
																		ng-model="customerVoyage.podCode"
																		name="podCode{{$index}}" validation="required"
																		friendly-name="{{ 'Row' + $index + '(POD)'}}"
																		form-name="CustomerMasterForm"></selectivity>

																</div>
															</td>
															<td class="width_20">
																<div class="col-md-6" style="width: 100%">
																	<selectivity list="payerList"
																		ng-model="customerVoyage.payerCode"
																		property="customerVoyage.payerCode"
																		id="payerCode{{$index}}" name="payerCode{{$index}}"
																		validation="required"
																		friendly-name="{{ 'Row' + $index + '(Payer)'}}"
																		form-name="CustomerMasterForm"></selectivity>
																</div>
															</td>
															<td class="width_20  text-center">
                <input type="text" class="form-control input-sm" name="Email" ng-model="customerVoyage.email" validator="email" valid-method="submit"
                 message-id="email"  maxlength="500">
               </td>
														</tr>
													</tbody>
												</table>
												<table class="odd table-hover ">
													<tfoot>
														<tr>
															<td class="width_100">
																<button data-ng-click="addRow()" class="btn btn-primary"
																	type="button">
																	<i class="fa fa-plus"></i> Add Row
																</button>
																<button ng-click="deleteAll(displayedCollection)"
																	class="btn btn-danger" type="button">
																	<i class="fa fa-trash-o"></i> Delete Row
																</button>
															</td>
														</tr>
													</tfoot>
												</table>
											</div>
										</div>
									</div>
								</div>
							</article>
						</div>
					</section>
				</div>
			</div>
			 -->
			
			
			<br>
			<div class="form-actions">
				<div class="row">
					<div class="col-md-12">
						<!-- <button class="btn btn-success btn-sm" data-ng-click="saveData(CustomerMasterForm,CustomerMasterData)">
	        <i class="fa fa-save"></i> Save
	       </button> -->
						<button class="btn btn-success"
							ng-if="!CustomerMasterEditData.conIdEdit"
							ng-click=saveData(CustomerMasterForm,CustomerMasterData,displayedCollection)
							type="button">
							<i class="fa fa-save"></i> Save And Continue
						</button>
						<button class="btn btn-success"
							ng-if="CustomerMasterEditData.conIdEdit"
							ng-click=saveData(CustomerMasterForm,CustomerMasterData,displayedCollection)
							type="button">
							<i class="fa fa-save"></i> Update
						</button>
						<button class="btn btn-danger" type="reset"
							class="btn btn-success" ng-click="cancel()">
							<i class="fa fa-close"></i> Cancel
						</button>
					</div>
				</div>
			</div>
		</form>
		<!--  </div>
	</div>
	</div> -->
	</div>
	</tab> <tab heading="{{tabs[1].title}}" active="tabs[1].active">
	<div class="panel-body" ng-hide="isShow">
		<form class="form-horizontal ng-pristine ng-pending" method="POST"
			name="CustCommForm" method="post" novalidate>
			<div class="row">
				<div class="col-sm-12 col-md-12 col-lg-6">
					<div class="row">
						<fieldset ng-disabled="customComm.isLead == 'true'">

							<div class="form-group">
								<label class="col-md-4 control-label text-left"> Cust
									Name: <span style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<label class="col-md-12 control-label">
										{{CustomerMasterData.customerName}}</label>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> Meeting/Call Date
									<span style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<bootstrapdatetimepicker property="customComm.meetCallDate"
										id="meetCallDate"></bootstrapdatetimepicker>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Communication </label>
								<div class="col-md-8" style="padding-top: 4px;">
									<div class="radio radio-inline" style="padding-left: 0px;">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng-model="customComm.customCommunicate" name="isPhone"
											id="isPhone" value="0" /> <i></i> Phone
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng-model="customComm.customCommunicate" name="isPhone"
											id="isPhone" value="1" /> <i></i> In Person
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng-model="customComm.customCommunicate" name="isPhone"
											id="isPhone" value="3" /> <i></i> Email
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng-model="customComm.customCommunicate" name="isPhone"
											id="isPhone" value="2" /> <i></i> General Feedback
										</label>
									</div>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> Subject </label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="subject"
										id="subject" ng-model="customComm.subject" maxlength="50">
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> Next FollowUp
									Date </label>
								<div class="col-md-5">
									<bootstrapdatetimepicker property="customComm.nextFollowUpDate"
										id="nextFollowUpDate"></bootstrapdatetimepicker>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Assigned To </label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										ng-model="customComm.assignedName" name="assignTo"
										id="assignTo"
										typeahead="r.text as r.text for r in employeeList| filter:$viewValue |limitTo:10 | concatAssignedTo:$viewValue"
										typeahead-min-length='1'
										typeahead-input-formatter="formatLabel($model)" maxlength="50" />
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label">Person Met </label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										ng-model="customComm.personmet" name="assignTo" id="personmet"
										maxlength="500" />
								</div>
							</div>
						</fieldset>
					</div>
				</div>
				<div class="col-sm-12 col-md-12 col-lg-6">
					<div class="row">
						<fieldset ng-disabled="customComm.isLead == 'true'">
							<div class="form-group">
								<label class="col-md-4 control-label"> Cust ShortName: <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<label class="col-md-12 control-label text-left">
										{{CustomerMasterData.customerShortName}}</label>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> Referral Source <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
										ng-model="customComm.referral" name="referral"
										message-id="referral" id="referral"
										typeahead="r.text as r.text for r in referralList| filter:$viewValue |limitTo:10"
										typeahead-min-length='1' maxlength="50" />
									<!--  <input type="text" class="form-control input-sm"  ng-model="customComm.referral" name="referral" message-id="referral"
	          id="referral"   validator="required"   valid-method="submit"/> -->
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Direction </label>
								<div class="col-md-8" style="padding-top: 4px;">
									<div class="radio radio-inline" style="padding-left: 0px;">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" ng-model="customComm.customBound"
											name="isBound" id="isBound" value="0" /> <i></i> Inbound
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" ng-model="customComm.customBound"
											name="isBound" id="isBound" value="1" /> <i></i> Outbound
										</label>
									</div>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> Message </label>
								<div class="col-md-5">
									<textarea ng-model="customComm.message" id="message"
										name="message" class="custom-scroll width_100 textareath"
										rows="6" maxlength="250"></textarea>
								</div>
							</div>
						</fieldset>
					</div>
				</div>
			</div>
		</form>
		<div class="form-actions" ng-show="!isShow"
			ng-hide="customComm.isLead == 'true'">
			<div class="row">
				<div class="col-md-12">
					<button ng-model="add" class="btn btn-success" type="submit"
						ng-click="submitDetail(customComm)" class="btn btn-success">
						<i class="fa fa-plus"></i> Save
					</button>
					<button class="btn btn-danger" type="reset" class="btn btn-success"
						ng-click="cancelCustomDetail()">
						<i class="fa fa-close"></i> Cancel
					</button>
				</div>
			</div>
		</div>
		<div class="form-actions" ng-show="customComm.isLead == 'true'">
			<div class="row">
				<div class="col-md-12">
					<button ng-model="add" class="btn btn-danger" type="submit"
						ng-click="cancelCustomDetail()" class="btn btn-success">
						<i class="fa fa-arrow-left"></i> Back To Lists
					</button>
				</div>
			</div>
		</div>
	</div>
	<div class="panel-body" ng-hide="!isShow">
		<div class="row">
			<div class="col-sm-12 col-md-12 col-lg-12">
				<fieldset>
					<div class="wrapper-md">
						<div class="panel panel-default">
							<section widget-grid id="widget-grid">
								<div class="row ">
									<article class="col-sm-12">
										<div>
											<div class="" st-table="displayedCollectionFollowup"
												st-safe-src="rowCollectionFollowup">
												<div class="widget-body no-padding ">
													<div class=" ">
														<table
															class="table table-striped b-t b-light table-hover dataTable no-footer">
															<thead class="dataTables-Main-Head">
																<tr>
																	<th class="width_5 text-center">Meeting/Call Date</th>
																	<th class="width_5 text-center">Referral Source</th>
																	<th class="width_5 text-center">Next FollowUp Date</th>
																	<th class="width_10 text-center">Communication</th>
																	<th class="width_20 text-center">Direction</th>
																	<th class="width_20 text-center">Subject</th>
																	<th class="width_20 text-center">Message</th>
																	<th class="width_15 text-center">Assigned To</th>
																	<th class="width_15 text-center">Person Met</th>
																	<th class="text-center  width_5">Action</th>
																</tr>
															</thead>
															<tbody class="dataTables-Main-Body">
																<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
																	ng-repeat="customComm in displayedCollectionFollowup track by $index">
																	<td class="width_20  text-center">{{customComm.meetCallDate}}</td>
																	<td class="width_20  text-center">{{customComm.referral}}</td>
																	<td class="width_20  text-center">{{customComm.nextFollowUpDate}}</td>
																	<td class="width_1 text-center"><span
																		ng-if="customComm.customCommunicate == '0'">Phone</span>
																		<span ng-if="customComm.customCommunicate == '1'">In
																			Person</span> <span
																		ng-if="customComm.customCommunicate == '2'">General
																			Feedback</span> <span
																		ng-if="customComm.customCommunicate == '3'">Email</span>
																	</td>
																	<td class="width_20 text-center"><span
																		ng-if="customComm.customBound == '0'">In Bound</span>
																		<span ng-if="customComm.customBound == '1'">Out
																			Bound</span></td>
																	<td class="width_20 text-center">{{customComm.subject}}</td>
																	<td class="width_20 text-center">{{customComm.message}}</td>
																	<td class="width_20 text-center">{{customComm.assignedName}}</td>
																	<td class="width_20 text-center">{{customComm.personmet}}</td>
																	<td class="td-actions text-center width_5">
																		<div ng-hide="customComm.isLead == 'true'">
																			<span> <i
																				class="fa  fa-pencil text-success text"
																				data-ng-click="editFollowRow(customComm,$index)"></i>
																			</span> <span> <i
																				class="fa fa-trash-o text-danger-dker text"
																				data-ng-click="deleteFollow(customComm.customId,customComm.customCommId)"></i>
																			</span>
																		</div>
																		<div ng-show="customComm.isLead == 'true'">
																			<span> <i class="fa fa-eye text-success text"
																				data-ng-click="editFollowRow(customComm,$index)"></i>
																			</span>
																		</div>
																	</td>
																</tr>
															</tbody>
														</table>
														<table class="odd table-hover ">
															<tfoot>
																<tr>
																	<td class="width_100">
																		<button data-ng-click="addFollowUpRow()"
																			class="btn btn-primary" type="button">
																			<i class="fa fa-plus"></i> Add FollowUp
																		</button>
																	</td>
																</tr>
															</tfoot>
														</table>
													</div>
												</div>
											</div>
										</div>
									</article>
								</div>
							</section>
						</div>
					</div>
				</fieldset>
			</div>
		</div>
	</div>
	<div class="form-actions">
		<div class="row">
			<div class="col-md-12">
				<button ng-model="add" class="btn btn-danger" type="submit"
					ng-click="cancel()" class="btn btn-success">
					<i class="fa fa-arrow-left"></i> Back To Lists
				</button>
			</div>
		</div>
	</div>
	</tab> <tab heading="{{tabs[2].title}}" active="tabs[2].active" ng-if="(CustomerMasterData.customerCode!=undefined && CustomerMasterData.customerCode!=null && CustomerMasterData.customerCode !=''  && !CustomerMasterData.customerCode.startsWith('CP')) ?true:false">
	<div class="panel-body">
		<form class="form-horizontal ng-pristine ng-pending" method="POST"
			name="CustCommForm" method="post" novalidate>
			<div class="row">
				<div class="col-sm-12 col-md-12 col-lg-6">
					<fieldset>
						<div class="form-group">
							<label class="col-md-4 control-label">CCA File Upload</label>
							<div class="col-md-6">
								<div class="input-group">
									<input type="file" class="form-control btn-primary"
										name="excelfile" ng-model="excelfile"
										onchange="angular.element(this).scope().uploadFile(this)" />

									<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-click="adduploadfilesCCA()" data-toggle="tooltip"
											title="Add File" form-name="CustomerMasterForm">
											<i class="fa fa-plus"></i>
										</button>
									</span>
								</div>
							</div>
						</div>
					</fieldset>
					</div>
					<div class="col-sm-12 col-md-12 col-lg-6" style="margin-left: -3%">
						<table class="special-table">
						<thead class="dataTables-Main-Head">
									<tr style="background-color: lavender;">
										<th colspan = 1 class="text-center" style="width: 8%;">Pass Key</th>
										<th colspan = 3 class="text-center" style="width: 15%;">Files</th>
									</tr>
								</thead>
							<tbody>
							<tr ng-repeat="($index,filelist) in CustomerMasterData.fileListCCA">
									
							<td colspan = 1 ng-show = "filelist.newFile">
								<input type="text" class="form-control input-sm" id="area" placeholder="Provide Pass Key Here"
									name="passkey" ng-model="filelist.passkey"
									friendly-name="Passkey" maxlength="10">
							</td>
							
							<td colspan = 3 style="text-align: center;padding-top: 0.5%;" ng-show = "filelist.newFile">
							<label style="color: green">{{filelist.filename}}</label>
							<button class="btn btn-default input-sm" type="button" ng-if="!editdata"
								ng-click="deleteuploadfiles(filelist.filename,$index)"
								data-toggle="tooltip" title="Delete file">
								<i class="fa fa-trash" style="font-size: 24px; color: red"></i>
							</button>
							</td>
							
							<td colspan = 3 style="text-align: center;padding-top: 0.5%;" ng-show = "!filelist.newFile">
							<label ng-click="passCheck(filelist,filelist.filename,$index)" style="color: green">{{filelist.filename}}</label>
							</td>
							
							</tr>
							</tbody>
						</table>
				</div>
			</div>
			<div class="form-actions">
			<div class="row">
				<div class="col-md-12">
					<button ng-model="add" class="btn btn-info" type="submit" ng-click="uploadCCA(CustomerMasterData)" style="color: black !important;">
						<i class="fa fa-upload"></i> Upload
					</button>
					<button class="btn btn-warning" type="reset" ng-click="resetCCA()" style="color: black !important;">
						<i class="fa fa-reset"></i> Reset CCA
					</button>
				</div>
			</div>
		</div>
		</form>
	</div>
	</tab>
	
	
	 <!-- <tab heading="{{tabs[2].title}}" active="tabs[2].active">
	<div class="wrapper-md">
		<form class="form-horizontal" name="CustCategoryForm" role="form">
			<div class="row" ng-repeat="(tIndex,table) in customerCategory.customerCategoryList">
				<div class="col-sm-12 col-md-12 col-lg-12 ">
					<fieldset>


						<div class="table-responsive clear">

							<table class="table table-striped b-t b-light">
								<thead>
									<tr>
										<th colspan=1 class="width_1"></th>
										<th class="text-center padding-both-side-2">Si no.<span
											style="color: red;"></span></th>
										<th class="text-center padding-both-side-15">From Date<span
											style="color: red;">*</span></th>
										<th class="text-center padding-both-side-15">To Date<span
											style="color: red;">*</span></th>
										<th class="text-center padding-both-side-20">Customer
											Category<span style="color: red;">*</span>
										</th>
										<th class="text-center">Action</th>
									</tr>
								</thead>
								<tbody ng-repeat="(trIndex, row) in table.row">
									<tr>
										<td><label class="i-checks m-b-none"> <input
												type="checkbox" ng-model="row.select"><i></i></label></td>


										<td class="width_1 text-center">{{$index+1}}</td>
										<td class="padding-both-side-2">
											<div class="input-group input-append date"
												id="subValidfromDate{{trIndex}}">
												<input type="text" class="form-control input-sm"
													name="fromDate" id="fromDate{{trIndex}}"
													ng-model="row.fromDate"
													placeholder='dd/mm/yyyy' /> <span
													class="input-group-addon add-on"> <span
													class="glyphicon glyphicon-calendar"></span>
												</span>
											</div>
										</td>
										<td class="padding-both-side-2">
											<div class="input-group input-append date"
												id="subValidToDate{{trIndex}}">
												<input type="text" class="form-control input-sm"
													name="toDate" id="toDate{{trIndex}}"
													ng-model="row.toDate" placeholder='dd/mm/yyyy' />
												<span class="input-group-addon add-on"> <span
													class="glyphicon glyphicon-calendar"></span>
												</span>
											</div>
										</td>
										<td class="width_20">
											<div class="col-md-6" style="width: 100%">
												<selectivity list="customerCategoryList"
													ng-model="row.customer_category"
													property="row.customer_category"
													id="customer_category{{$index}}"
													name="customer_category{{$index}}" validation="required"
													friendly-name="{{ 'Row' + $index + '(Customer Category)'}}"
													form-name="CustCategoryForm"></selectivity>
											</div>
										</td>
										<td class="td-actions text-center"><span
									style="display: inline-block; margin: 2px;"> <i
										class="fa  fa-trash-o text-danger text"
										data-ng-click="removeRowForm(table,$index)"></i>
								</span> </td>

									</tr>
								</tbody>
							</table>
							<div class="padding-right-5">
								<div class="col-md-4">
									<button
										ng-click="addRowCategory(table)"
										class="btn btn-sm btn-info" tooltip="Add Row" type="button">
										<i class="fa fa-plus"></i>
									</button>
									<button
										ng-click="removeRowCategory(customerCategory.customerCategoryList)"
										class="btn btn-sm btn-danger" type="button" tooltip="Delete">
										<i class="fa  fa-trash-o"></i>
									</button>
								</div>
							</div>

						</div>
					</fieldset>
				</div>
			</div>
			<div class="form-actions">
				<div class="row">
					<div class="col-md-12">
						<button class="btn btn-success" type="button" ng-if="!edit"
							ng-click="saveData1(CustCategoryForm,customerCategory)">
							<i class="fa fa-save"></i> Save
						</button>
						<button class="btn btn-success" type="button" ng-if="edit"
							ng-click="saveData1(CustCategoryForm,customerCategory)">
							<i class="fa fa-save"></i> Save
						</button>
						<button class="btn btn-danger" ng-click="cancel()" type="button">
							<i class="fa fa-close"></i> Cancel
						</button>
					</div>
				</div>
			</div>
		</form>
	</div>
	</tab> --> </tabset>
</div>
<div class="row">
	<div class="col-sm-12 col-md-12 col-lg-12">
		<span class="padding-left-10"> <a
			class="btn btn-primary btn-sm" data-ng-click="algorithmView()">
				Algorithm </a>
		</span>
	</div>
</div>

<!-- /wrapper-md -->
<script type="text/ng-template" id="algorithmModal">
<div class="modal-header"> Customer Master Algorithm </div>
<div class="row">
<div class="width_90 m-n-auto">
	<iframe title='Customer Master Algorithm' class=''
        width='625' height='500' src='assets/algorithm_Docs/Customer_Master_Algorithm.pdf'
         allowfullscreen='true' frameborder='0' align="center"></iframe>
</div>
</div>
<div class="modal-footer">
	<button class="btn btn-danger" ng-click="closeHelpDialog()">Close</button>
</div>
</script>
<script type="text/ng-template" id="CCA_PASS_CHECK">
<div class="padding-0">
	<div class="panel panel-default padding-0">
		<div class="panel-heading font-bold">Please Provide the Pass Key to Download the file</div>
		<div class="panel-body">
			<div>
				<input type="text" class="form-control input-sm" ng-property="passkeyTemp" id="passkey" name="passkey" ng-model="passkeyTemp" friendly-name="Pass Key" maxlength="10">
			</div>
		</div>
		<div class="modal-footer">
			<button data-ng-model="add" class="btn btn-success" type="submit"
				class="btn btn-success" data-ng-click="downloadFile(passkeyTemp)">
				<i class="fa fa-check"></i> Download File
			</button>
			<button class="btn btn-danger" type="reset" class="btn btn-success"
				data-ng-click="closePopUp()">
				<i class="fa fa-close"></i> Close
			</button>
		</div>
	</div>
</div>
</script>