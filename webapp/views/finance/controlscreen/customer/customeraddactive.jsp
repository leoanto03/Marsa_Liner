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
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <%@include file="/views/layout/panel-header-form.jsp"%>
 </div>
 <tabset justified="true" class="tab-container">
  <tab heading="{{tabs[0].title}}">
 <div class="panel-body">
  <form class="form-horizontal" method="POST" name="CustomerMasterForm" novalidate>
   <div class="row">
    <div class="col-sm-12 col-md-12 col-lg-6">
     <fieldset>
      <div class="form-group" ng-if="CustomerMasterEditData.conIdEdit">
       <label class="col-md-4 control-label">
        Customer ID
        <span style="color: red;"></span>
       </label>
       <div class="col-md-5">
        <label class="col-md-6 control-label" ng-if="CustomerMasterEditData.isEdit">{{CustomerMasterData.customerCode}}</label>
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label">
        Customer Name
        <span style="color: red;">*</span>
       </label>
       <div class="col-md-5">
        <input type="text" class="form-control input-sm text-uppercase" id="txtCustomerName" name="Customer Name" ng-model="CustomerMasterData.customerName"
         maxlength="100" validation="required" friendly-name="Customer Name" form-name="CustomerMasterForm"
         typeahead="ac.customerName as ac.customerName for ac in customerTypeHeadList| filter:$viewValue |limitTo:10 | concatCustomerName:$viewValue"
         typeahead-min-length='1' typeahead-input-formatter="fetchSelectedCustomerName($model,CustomerMasterData)" />
       </div>
      </div>
      <div class="form-group">
       <label class="control-label col-md-4">
        Address
        <span style="color: red;">*</span>
           <!-- <span class="error" ng-show="CustomerMasterData.address.$error.maxlength">
                                                              Too long!</span>    -->     
       </label>
       <div class="col-md-5">
        <textarea data-ng-model="CustomerMasterData.address" id="address" name="Address" class="form-control custom-scroll width_100 textareath" rows="2"
         maxlength="200" friendly-name="Address" validation="required" >
			            </textarea>
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label">
        Area
        <span style="color: red;">*</span>
       </label>
       <div class="col-md-5">
        <input type="text" class="form-control input-sm" id="area" name="area" ng-model="CustomerMasterData.area" friendly-name="Area" maxlength="50" validation="required" >
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label">
        Country Name
        <span style="color: red;">*</span>
       </label>
       <div class="col-md-5">
        <selectivity list="countryList" data-ng-model="CustomerMasterData.countryName" property="CustomerMasterData.countryName" id="countryName"
         object="countryName" name="countryName" validation="required" friendly-name="Country Name" form-name="CustomerMasterForm" ></selectivity>
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label"> Fax No </label>
       <div class="col-md-5">
        <input type="text" class="form-control input-sm" name="Fax No" " ng-model="CustomerMasterData.faxNo" id="faxNo" maxlength="40" disabled>
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label"> Email </label>
       <div class="col-md-5">
        <input type="text" class="form-control input-sm" name="Email" ng-model="CustomerMasterData.email" id="email" maxlength="50" disabled>
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label">
        Currency
        <span style="color: red;">*</span>
       </label>
       <div class="col-md-5">
        <selectivity list="currencyList" ng-model="CustomerMasterData.currency" property="CustomerMasterData.currency" id="currency" object="currency"
         name="currency" validation="required" friendly-name="Currency Name" form-name="CustomerMasterForm" ></selectivity>
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label"> Booking Contact Person </label>
       <div class="col-md-5">
        <input type="text" class="form-control input-sm" name="Booking Contact Person" ng-model="CustomerMasterData.bookingCntctPrsn" id="bookingCntctPrsn" maxlength="100" disabled>
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label"> Pricing/Sales Contact Person </label>
       <div class="col-md-5">
        <input type="text" class="form-control input-sm" name="Pricing/Sales Contact Person" disabled ng-model="CustomerMasterData.pricingCntctPrsn" id="pricingCntctPrsn" maxlength="100">
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label"> Operations Contact Person </label>
       <div class="col-md-5">
        <input type="text" class="form-control input-sm" name="Operations Contact Person" disabled ng-model="CustomerMasterData.operationsCntctPrsn" maxlength="100"
         id="operationsCntctPrsn">
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label"> Finance Contact Person </label>
       <div class="col-md-5">
        <input type="text" class="form-control input-sm" name="Finance Contact Person" disabled ng-model="CustomerMasterData.financeCntctPrsn" id="financeCntctPrsn" maxlength="100">
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label">Tel Number </label>
       <div class="col-md-5">
        <input type="text" class="form-control input-sm" name="Tel Number" ng-model="CustomerMasterData.teleNumber" id="teleNumber" maxlength="20" disabled>
       </div>
      </div>
      
            <div class="form-group">
       <label class="col-md-4 control-label">Finance Attn </label>
       <div class="col-md-5">
        <input type="text" class="form-control input-sm" name="Tel Number" ng-model="CustomerMasterData.financeAttn" id="teleNumber" maxlength="20" disabled>
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label">Type </label>
       <div class="col-md-7">
        <div class="checkbox" >
         <label class="i-checks checkbox-inline">
          <input type="checkbox" class="checkbox style-0" name="shipper" ng-model="CustomerMasterData.shipper" disabled>
          <i></i>
          Shipper
         </label>
         <label class="i-checks checkbox-inline">
          <input type="checkbox" class="checkbox style-0" name="consignee" ng-model="CustomerMasterData.consignee" disabled>
          <i></i>
          Consignee
         </label>
         <label class="i-checks checkbox-inline">
          <input type="checkbox" class="checkbox style-0" name="notifyParty" ng-model="CustomerMasterData.notifyParty" disabled>
          <i></i>
          Notify Party
         </label>
         <label class="i-checks checkbox-inline" style="margin-left: 0px">
          <input type="checkbox" class="checkbox style-0" name="agreementParty" ng-model="CustomerMasterData.agreementParty" disabled>
          <i></i>
          Agreement Party
         </label>
         <label class="i-checks checkbox-inline" style="margin-left: 0px;">
          <input type="checkbox" class="checkbox style-0" name="jVPartner" ng-model="CustomerMasterData.jVPartner" disabled>
          <i></i>
          JV Partner
         </label>
         <!--                 <label class="i-checks checkbox-inline" style="margin-left: 0px;">
            <input type="checkbox" class="checkbox style-0"  name="subSlot" ng-model="CustomerMasterData.subSlot">
            <i></i>Sub Slot
           </label> -->
        </div>
       </div>
      </div>
      <div class="form-group" ng-if="CustomerMasterData.jVPartner">
       <label class="col-md-4 control-label">
        JV Type
        <span style="color: red;">*</span>
       </label>
       <div class="col-md-5">
        <label class="i-checks checkbox-inline">
         <input type="checkbox" class="checkbox style-0" name="ShareofRVC" ng-true-value="'ShareofRVC'" ng-false-value="''"
          ng-model="CustomerMasterData.shareOfRVC" >
         <i></i>
         Share of RVC
        </label>
        <label class="i-checks checkbox-inline">
         <input type="checkbox" class="checkbox style-0" name="SlotSwap" ng-true-value="'SlotSwap'" ng-false-value="''" disabled ng-model="CustomerMasterData.slotSwap">
         <i></i>
         Slot Swap
        </label>
        <label class="i-checks checkbox-inline">
         <input type="checkbox" class="checkbox style-0" name="CRSS" ng-true-value="'CRSS'" ng-false-value="''" disabled
          ng-model="CustomerMasterData.costRevenueSpaceShare">
         <i></i>
         Cost / Revenue / Space Sharing
        </label>
        <label class="i-checks checkbox-inline">
         <input type="checkbox" class="checkbox style-0" name="DeadFreight" ng-true-value="'DeadFreight'" ng-false-value="''" disabled
          ng-model="CustomerMasterData.deadFreight">
         <i></i>
         Dead Freight
        </label>
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label">
        Payment Center
        <span style="color: red;">*</span>
       </label>
       <div class="col-md-5">
        <selectivity list="paymentCenterList" disabled="disabled" ng-model="CustomerMasterData.paymentCenter" property="CustomerMasterData.paymentCenter" id="paymentCenter"
         object="paymentCenter" name="paymentCenter" friendly-name="Payment Center" validation="required" form-name="CustomerMasterForm" ></selectivity>
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label">Active </label>
       <div class="col-md-5">
        <div class="checkbox">
         <label class="i-checks">
          <input type="checkbox" class="checkbox style-0"  name="active" ng-model="CustomerMasterData.active" ng-true-value="'Y'" ng-false-value="'N'">
          <i></i>
         </label>
        </div>
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label">Slot Operator </label>
       <div class="col-md-5">
        <div class="checkbox">
         <label class="i-checks">
          <input type="checkbox" class="checkbox style-0" disabled name="slotOperator" ng-model="CustomerMasterData.slotOperator" ng-true-value="'Y'" ng-false-value="'N'">
          <i></i>
         </label>
        </div>
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label">Email </label>
       <div class="col-md-7">
        <label class="i-checks checkbox-inline">
         <input type="checkbox" name="booking" ng-model="CustomerMasterData.emailBooking" ng-true-value="'B'" disabled ng-false-value="''">
         <i></i>
         Booking
        </label>
        <label class="i-checks checkbox-inline">
         <input type="checkbox" name="pricing" ng-model="CustomerMasterData.emailPricing" ng-true-value="'P'" disabled ng-false-value="''">
         <i></i>
         Pricing/Sales
        </label>
        <label class="i-checks checkbox-inline">
         <input type="checkbox" name="operations" ng-model="CustomerMasterData.emailOperations" ng-true-value="'O'"  disabled ng-false-value="''">
         <i></i>
         Operations
        </label>
        <label class="i-checks checkbox-inline">
         <input type="checkbox" name="finance" ng-model="CustomerMasterData.emailFinance" ng-true-value="'F'" disabled ng-false-value="''">
         <i></i>
         Finance
        </label>
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label">BL Related </label>
       <div class="col-md-5">
        <label class="i-checks">
         <input type="checkbox" name="blRelated" ng-model="CustomerMasterData.blRelated" ng-true-value="'Y'" disabled ng-false-value="'N'">
         <i></i>
        </label>
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label">City </label>
       <div class="col-md-5">
        <selectivity list="portList" ng-model="CustomerMasterData.city" property="CustomerMasterData.city" disabled="true" id="city" object="city" name="city"
         friendly-name="City  Name" form-name="CustomerMasterForm"></selectivity>
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label">Attached File Format </label>
       <div class="col-md-5">
        <div class="radio radio-inline" style="padding-left: 0px;">
         <label class="i-checks">
          <input type="radio" class="radiobox style-0" ng_model="CustomerMasterData.attachFileGroup" disabled value="P" name="attachFileGroup" checked="checked">
          <i></i>
          PDF
         </label>
        </div>
        <div class="radio radio-inline">
         <label class="i-checks">
          <input type="radio" class="radiobox style-0" ng_model="CustomerMasterData.attachFileGroup" disabled value="E" name="attachFileGroup" checked="checked">
          <i></i>
          EDI
         </label>
        </div>
        <div class="radio radio-inline">
         <label class="i-checks">
          <input type="radio" class="radiobox style-0" ng_model="CustomerMasterData.attachFileGroup" disabled value="H" name="attachFileGroup" checked="checked">
          <i></i>
          HTML
         </label>
        </div>
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label">Is Vessel Operator? </label>
       <div class="col-md-5">
        <div class="radio radio-inline" style="padding-left: 0px;">
         <label class="i-checks">
          <input type="radio" class="radiobox style-0" name="isVesselGrp" disabled ng_model="CustomerMasterData.isVesselGrp" value="Y">
          <i></i>
          Yes
         </label>
        </div>
        <div class="radio  radio-inline">
         <label class="i-checks">
          <input type="radio" class="radiobox style-0" name="isVesselGrp" disabled ng_model="CustomerMasterData.isVesselGrp" value="N" checked="checked" name="gear">
          <i></i>
          No
         </label>
        </div>
       </div>
      </div>
     </fieldset>
    </div>
    <div class="col-sm-12 col-md-12 col-lg-6">
     <fieldset>
      <div class="form-group">
       <label class="col-md-4 control-label">
        Customer ShortName
        <span style="color: red;">*</span>
       </label>
       <div class="col-md-5">
        <input type="text" class="form-control input-sm text-uppercase" name="Customer Short Name" ng-model="CustomerMasterData.customerShortName" message-id="customerShortName"
         id="txtCustomerShortName" validation="required" friendly-name="Customer Short Name" ng-disabled="true" form-name="CustomerMasterForm" maxlength="50" 
         typeahead="r.id as r.id for r in customerShortNameList| filter:$viewValue |limitTo:10 | concatCustomerShortName:$viewValue" typeahead-min-length='1' />
       </div>
      </div>
     <!--  <div class="form-group">
       <label class="col-md-4 control-label">
        Address1
       
       </label>
       <div class="col-md-5">
        <textarea data-ng-model="CustomerMasterData.address1" id="address1" disabled name="Address1" class="custom-scroll width_100 textareath" rows="2"
         friendly-name="Address1" maxlength="200" >
	            </textarea>
       </div>
      </div> -->
      <!--  <selectivity list="typeofCustomerList" property="CustomerMasterData.typeofCustomer" id="typeofCustomer_id" disabled="true"></selectivity> -->
      <!--   <input type="hidden" class="text-right form-control input-sm pull-right"  id="typeofCustomer_id" value="Customer" disabled> -->
      <div class="form-group">
       <label class="col-md-4 control-label">Tel Office No </label>
       <div class="col-md-5">
        <input type="text" class="form-control input-sm" disabled name="Tel Office No" ng-model="CustomerMasterData.telOfficeNum" id="telOfficeNum"  maxlength="40">
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label">Telex No </label>
       <div class="col-md-5">
        <input type="text" class="form-control input-sm" disabled name="Telex No" ng-model="CustomerMasterData.telexNum" id="telexNum" maxlength="20">
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label">Cr-Limit(USD) <span style="color: red;">*</span></label>
       <div class="col-md-5">
        <input type="text" text-align="right" placeholder="0.00" class="text-right form-control input-sm pull-right" name="Cr-Limit(USD)"
         ng-model="CustomerMasterData.crLimit" id="crLimit" disabled validation="required" friendly-name="Cr-Limit(USD)" ng-pattern-restrict="^\d+(?:\.\d{0,2})?$">
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label">Exchange Rate </label>
       <div class="col-md-5">
        <input type="text" class="form-control input-sm text-right" disabled name="Exchange Rate" ng-pattern-restrict="^\d+(?:\.\d{0,3})?$" ng-model="CustomerMasterData.exchangeRate" id="exchangeRate">
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label"> Booking Contact Person Email </label>
       <div class="col-md-5">
        <input type="text" class="form-control input-sm" disabled name="Booking Contact Person Email" ng-model="CustomerMasterData.bookingCntctPrsnEmail"
         maxlength="500" id="bookingCntctPrsnEmail">
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label"> Pricing/Sales Contact Person Email </label>
       <div class="col-md-5">
        <input type="text" class="form-control input-sm" disabled name="Pricing/Sales Contact Person Email" ng-model="CustomerMasterData.pricingCntctPrsnEmail"
         maxlength="500" id="pricingCntctPrsnEmail">
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label"> Operations Contact Person Email </label>
       <div class="col-md-5">
        <input type="text" class="form-control input-sm" disabled name="Operations Contact Person Email" ng-model="CustomerMasterData.operationsCntctPrsnEmail"
         id="operationsCntctPrsnEmail" validator="email" valid-method="submit" message-id="operationsCntctPrsnEmail" maxlength="500">
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label"> Finance Contact Person Email </label>
       <div class="col-md-5">
        <input type="text" class="form-control input-sm" disabled name="Finance Contact Person Email" ng-model="CustomerMasterData.financeCntctPrsnEmail"
         id="financeCntctPrsnEmail" validator="email" valid-method="submit" maxlength="500" message-id="financeCntctPrsnEmail">
       </div>
      </div>
      <div class="form-group">
							<label class="col-md-4 control-label"> TDR Contact Email </label>
							<div class="col-md-5">
								<input type="text" class="form-control input-sm" disabled
									 name="Arrival Contact Person Email"
									ng-model="CustomerMasterData.arrivalnoticeEmail"
									id="arrivalnoticeEmail" 
									valid-method="submit" maxlength="500"
									message-id="arrivalnoticeEmail">
							</div>
						</div>
      <div class="form-group">
       <label class="col-md-4 control-label"> Fax Num </label>
       <div class="col-md-5">
        <input type="text" class="form-control input-sm" disabled name="Fax No" id="faxNum" ng-model="CustomerMasterData.faxNum" maxlength="20">
       </div>
      </div>
      
        <div class="form-group">
       <label class="col-md-4 control-label"> Invoice Email Id </label>
       <div class="col-md-5">
        <input type="text" class="form-control input-sm" name="Invoice Email Id" disabled id="invoiceEmailId" ng-model="CustomerMasterData.invoiceEmailId" maxlength="500">
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label">
        Customer Category
        <span style="color: red;">*</span>
       </label>
       <div class="col-md-5">
        <!--      <selectivity list="customerCategoryList" property="CustomerMasterData.customer_category" id="customer_category_id"></selectivity> -->
        <selectivity list="customerCategoryList"  ng-model="CustomerMasterData.customer_category" property="CustomerMasterData.customer_category"
         id="customer_category" object="customer_category" validation="required" name="customer_category" friendly-name="Customer Category"
         form-name="CustomerMasterForm"></selectivity>
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label">SubSlot </label>
       <div class="col-md-5">
        <div class="checkbox">
         <label class="i-checks">
          <input type="checkbox" class="checkbox style-0" disabled name="subSlot" ng-model="CustomerMasterData.subSlot" ng-true-value="'Y'" ng-false-value="'N'">
          <i></i>
         </label>
        </div>
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label">Credit Customer Type </label>
       <div class="col-md-5">
        <div class="checkbox">
         <label class="i-checks">
          <input type="checkbox" name="creditCustType" disabled ng-model="CustomerMasterData.creditCustType" ng-true-value="'Y'" ng-false-value="'N'">
          <i></i>
         </label>
        </div>
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label">Type Of Customer </label>
       <div class="col-md-7">
        <div class="radio radio-inline" style="padding-left: 0px;">
         <label class="i-checks">
          <input type="radio" class="radiobox style-0" disabled ng_model="CustomerMasterData.typeOfCustGrp" value="C" name="typeOfCustGrp" checked="checked">
          <i></i>
          Credit
         </label>
        </div>
        <div class="radio radio-inline">
         <label class="i-checks">
          <input type="radio" class="radiobox style-0" disabled ng_model="CustomerMasterData.typeOfCustGrp" value="P" name="typeOfCustGrp" checked="checked">
          <i></i>
          Prior Loading
         </label>
        </div>
        <div class="radio radio-inline">
         <label class="i-checks">
          <input type="radio" class="radiobox style-0" disabled ng_model="CustomerMasterData.typeOfCustGrp" value="D" name="typeOfCustGrp" checked="checked">
          <i></i>
          Deposit Check
         </label>
        </div>
       </div>
      </div>
      <div class="form-group" ng-if="CustomerMasterData.typeOfCustGrp=='C'">
       <div class="col-md-6">
        <label class="col-md-7 control-label">
         Credit Amount
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-5">
         <input type="text" class="text-right form-control input-sm"  placeholder="0.00" name="Credit Amount" ng-model="CustomerMasterData.creditLimitAmt">
        </div>
       </div>
       <div class="col-md-6">
        <label class="col-md-7 control-label">
         Credit Days
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-5"> 
         <input type="text" class="text-right form-control input-sm"  placeholder="0.00" name="Credit Days" ng-model="CustomerMasterData.creditLimitDays">
        </div>
       </div>
      </div>
      <div class="form-group" ng-if="CustomerMasterData.typeOfCustGrp=='D'">
       <label class="col-md-4 control-label">
        Deposit Amount
        <span style="color: red;">*</span>
       </label>
       <div class="col-md-5">
        <input type="text" class="text-right form-control input-sm" placeholder="0.00" name="Deposit Amount" ng-model="CustomerMasterData.depositAmt"
         message-id="depositAmt" id="depositAmt" validator="required"  valid-method="submit">
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label">Company Type </label>
       <div class="col-md-7">
        <div class="radio radio-inline" style="padding-left: 0px;">
         <label class="i-checks">
          <input type="radio" class="radiobox style-0"  ng_model="CustomerMasterData.companyTypeGrp" value="MLO" name="companyTypeGrp" checked="checked">
          <i></i>
          MLO
         </label>
        </div>
        <div class="radio radio-inline">
         <label class="i-checks">
          <input type="radio" class="radiobox style-0"  disabled ng_model="CustomerMasterData.companyTypeGrp" value="NVOCC" name="companyTypeGrp" checked="checked">
          <i></i>
          NVOCC
         </label>
        </div>
        <div class="radio radio-inline">
         <label class="i-checks">
          <input type="radio" class="radiobox style-0" disabled ng_model="CustomerMasterData.companyTypeGrp" value="JV" name="Company TypeGrp" checked="checked">
          <i></i>
          JV
         </label>
         <div class="radio radio-inline">
          <label class="i-checks">
           <input type="radio" class="radiobox style-0" disabled ng_model="CustomerMasterData.companyTypeGrp" value="AGENT" name="companyTypeGrp" checked="checked">
           <i></i>
           AGENT
          </label>
         </div>
        </div>
       </div>
      </div>
      <div class="form-group " ng-if="CustomerMasterData.companyTypeGrp=='NVOCC'">
       <label class="col-md-4 control-label">
        Category
        <span style="color: red;">*</span>
       </label>
       <div class="col-md-5">
        <selectivity list="categoryWiseList" property="CustomerMasterData.categoryWise"  id="categoryWise" friendly-name="Category" form-name="CustomerMasterForm">
       </div>
       <!--    <div class="col-md-5">
	          <selectivity list="categoryWiseList" property="CustomerMasterData.categoryWise" id="categoryWise"
	             validation="required" friendly-name= "Customer Category" form-name = "CustomerMasterForm" >
	              </div> -->
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label"> Controlling Agent </label>
       <div class="col-md-5">
        <selectivity list="controllingAgentList" property="CustomerMasterData.controllingAgent" disabled="true" id="controllingAgent" friendly-name="Customer Category"
         form-name="CustomerMasterForm">
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label"> Related Party </label>
       <div class="col-md-5">
        <label class="i-checks">
         <input type="checkbox" class="checkbox style-0" name="relatedParty" disabled ng-model="CustomerMasterData.relatedParty" ng-true-value="'Y'" ng-false-value="'N'">
         <i></i>
        </label>
       </div>
      </div>
      
      
      <div class="form-group">
       <label class="control-label col-md-4">Old Remarks</label>
       <div class="col-md-5">
        <textarea data-ng-model="CustomerMasterData.oldremarks" id="oldremarks" name="Old Remarks" 
        class="form-control custom-scroll width_100 textareath" rows="4" friendly-name="Old Remarks" disabled>
		</textarea>
       </div>
      </div>
             
       <div class="form-group" ng-if="!reasonFieldforActive && !reasonFieldforAddress">
       <label class="control-label col-md-4">Remarks</label>
       <div class="col-md-5">
        <textarea data-ng-model="CustomerMasterData.remarks" id="remarks" name="Remarks" class="form-control custom-scroll width_100 textareath" rows="2"
         maxlength="200" friendly-name="Remarks">
			            </textarea>
       </div>
      </div>
      <div class="form-group" ng-if="(reasonFieldforActive || reasonFieldforAddress)">
       <label class="control-label col-md-4">Remarks<span style="color: red;">*</span></label>
       <div class="col-md-5">
        <textarea data-ng-model="CustomerMasterData.remarks" id="remarks" name="Remarks" class="form-control custom-scroll width_100 textareath" rows="2"
         maxlength="200" friendly-name="Remarks" validation="required">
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
											<button class="btn btn-default input-sm" type="button"
												ng-click="deleteuploadfiles(filelist.filename,$index)"
												data-toggle="tooltip" title="Delete file">
												<i class="fa fa-trash" style="font-size: 24px; color: red"></i>
											</button>
											<!-- <div ng-if="filelist.customerCode==''">
											<button class="btn btn-default input-sm" type="button"
												ng-click="deleteuploadfiles(filelist.filename)"
												data-toggle="tooltip" title="Delete file">
												<i class="fa fa-trash" style="font-size: 24px; color: red"></i>
											</button>
										</div> -->
										
										</div>
										
									</div>
     </fieldset>
    </div>
   </div>
   <div class="wrapper-md">
    <div class="panel panel-default">
     <section widget-grid id="widget-grid">
      <div class="row ">
       <article class="col-sm-12">
        <div>
         <div class="" st-table="displayedCollection" st-safe-src="rowCollection">
          <div class="widget-body no-padding ">
           <div class=" ">
            <table class="table table-striped b-t b-light table-hover dataTable no-footer">
             <thead class="dataTables-Main-Head">
              <tr>
               <th class="width_1 text-center">Select</th>
               <th class="width_1 text-center">S.No</th>
               <th class="width_20 text-center">POL</th>
               <th class="width_20 text-center">POD</th>
               <th class="width_30 text-center">Payer</th>
               <!-- <th class="width_5 text-center">Email Id</th> -->
              </tr>
             </thead>
             <tbody class="dataTables-Main-Body">
              <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="customerVoyage in displayedCollection track by $index">
               <td class="width_1 text-center">
                <label class="i-checks m-b-none">
                 <input type="checkbox" name="post[]" ng-model="customerVoyage.checked" class="bulk-delete">
                 <i></i>
                </label>
               </td>
               <td class="width_1 text-center">{{$index+1}}</td>
               <td class="width_20">
                <div class="col-md-6" style="width: 100%">
                 <selectivity list="portList" disabled="true" property="customerVoyage.polCode" id="polCode{{$index}}" 
                  ng-model="customerVoyage.polCode" name ="polCode{{$index}}" validation="required"
          friendly-name="{{ 'Row' + $index + '(POL)'}}" form-name = "CustomerMasterForm"></selectivity>
                </div>
               </td>
               <td class="width_20">
                <div class="col-md-6" style="width: 100%">
                <selectivity list="portList"  disabled="true" property="customerVoyage.podCode" id="podCode{{$index}}" 
                  ng-model="customerVoyage.podCode" name ="podCode{{$index}}" validation="required"
          friendly-name="{{ 'Row' + $index + '(POD)'}}" form-name = "CustomerMasterForm"></selectivity>
                 
                </div>
               </td>
               <td class="width_20">
                <div class="col-md-6" style="width: 100%">
                 <selectivity list="payerList" ng-model="customerVoyage.payerCode"  disabled="true" property="customerVoyage.payerCode" id="payerCode{{$index}}" name ="payerCode{{$index}}" validation="required"
										friendly-name="{{ 'Row' + $index + '(Payer)'}}" form-name = "CustomerMasterForm"></selectivity>
                </div>
               </td>
               <!-- <td class="width_20  text-center">
                <input type="text" class="form-control input-sm" name="Email" ng-model="customerVoyage.email" validator="email" valid-method="submit"
                 message-id="email"  maxlength="500">
               </td> -->
              </tr>
             </tbody>
            </table>
            <table class="odd table-hover ">
             <tfoot>
              <tr>
               <td class="width_100">
                <button data-ng-click="addRow()" class="btn btn-primary" type="button" disabled>
                 <i class="fa fa-plus"></i>
                 Add Row
                </button>
                <button ng-click="deleteAll(displayedCollection)" class="btn btn-danger" type="button" disabled>
                 <i class="fa fa-trash-o"></i>
                 Delete Row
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
   <br>
   <div class="form-actions">
    <div class="row">
     <div class="col-md-12">
      <!-- <button class="btn btn-success btn-sm" data-ng-click="saveData(CustomerMasterForm,CustomerMasterData)">
	        <i class="fa fa-save"></i> Save
	       </button> -->
      <button class="btn btn-success" ng-if="!CustomerMasterEditData.conIdEdit" ng-click=saveData(CustomerMasterForm,CustomerMasterData,displayedCollection)
       type="button">
       <i class="fa fa-save"></i>
       Save And Continue
      </button>
      <button class="btn btn-success" ng-if="CustomerMasterEditData.conIdEdit" ng-click=saveData(CustomerMasterForm,CustomerMasterData,displayedCollection)
       type="button">
       <i class="fa fa-save"></i>
       Update
      </button>
      <button class="btn btn-danger" type="reset" class="btn btn-success" ng-click="cancel()">
       <i class="fa fa-close"></i>
       Cancel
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
  <form class="form-horizontal ng-pristine ng-pending" method="POST" name="CustCommForm" method="post" novalidate>
   <div class="row">
    <div class="col-sm-12 col-md-12 col-lg-6">
     <div class="row">
      <fieldset ng-disabled="customComm.isLead == 'true'">
      
             <div class="form-group">
        <label class="col-md-4 control-label text-left">
         Cust Name:
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-5">
          <label class="col-md-12 control-label"> {{CustomerMasterData.customerName}}</label>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Meeting/Call Date
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-5">
         <bootstrapdatetimepicker property="customComm.meetCallDate" id="meetCallDate" disabled></bootstrapdatetimepicker>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">Communication </label>
        <div class="col-md-8" style="padding-top: 4px;">
         <div class="radio radio-inline" style="padding-left: 0px;">
          <label class="i-checks">
           <input type="radio" class="radiobox style-0" ng-model="customComm.customCommunicate" name="isPhone" id="isPhone" value="0" disabled />
           <i></i>
           Phone
          </label>
         </div>
         <div class="radio radio-inline">
          <label class="i-checks">
           <input type="radio" class="radiobox style-0" ng-model="customComm.customCommunicate" name="isPhone" id="isPhone" value="1" disabled/>
           <i></i>
           In Person
          </label>
         </div>
         <div class="radio radio-inline">
          <label class="i-checks">
           <input type="radio" class="radiobox style-0" ng-model="customComm.customCommunicate" name="isPhone" id="isPhone" value="3" disabled/>
           <i></i>
           Email
          </label>
         </div>
         <div class="radio radio-inline">
          <label class="i-checks">
           <input type="radio" class="radiobox style-0" ng-model="customComm.customCommunicate" name="isPhone" id="isPhone" value="2" disabled/>
           <i></i>
           General Feedback
          </label>
         </div>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label"> Subject </label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="subject" id="subject" ng-model="customComm.subject" maxlength="50" disabled> 
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Next FollowUp Date
         
        </label>
        <div class="col-md-5">
         <bootstrapdatetimepicker property="customComm.nextFollowUpDate" id="nextFollowUpDate" disabled></bootstrapdatetimepicker>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">Assigned To </label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" ng-model="customComm.assignedName" name="assignTo" id="assignTo"
          typeahead="r.text as r.text for r in employeeList| filter:$viewValue |limitTo:10 | concatAssignedTo:$viewValue" typeahead-min-length='1'
          typeahead-input-formatter="formatLabel($model)" maxlength="50" disabled />
        </div>
       </div>
       
         <div class="form-group">
        <label class="col-md-4 control-label">Person Met </label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" ng-model="customComm.personmet" name="assignTo" id="personmet"
          maxlength="500" disabled/>
        </div>
       </div>
      </fieldset>
     </div>
    </div>
    <div class="col-sm-12 col-md-12 col-lg-6">
     <div class="row">
      <fieldset ng-disabled="customComm.isLead == 'true'">
            <div class="form-group">
        <label class="col-md-4 control-label">
         Cust ShortName:
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-5">
         <label class="col-md-12 control-label text-left"> {{CustomerMasterData.customerShortName}}</label>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Referral Source
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" ng-model="customComm.referral" name="referral" message-id="referral" id="referral"
          typeahead="r.text as r.text for r in referralList| filter:$viewValue |limitTo:10" typeahead-min-length='1' maxlength="50" disabled/>
         <!--  <input type="text" class="form-control input-sm"  ng-model="customComm.referral" name="referral" message-id="referral"
	          id="referral"   validator="required"   valid-method="submit"/> -->
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">Direction </label>
        <div class="col-md-8" style="padding-top: 4px;">
         <div class="radio radio-inline" style="padding-left: 0px;">
          <label class="i-checks">
           <input type="radio" class="radiobox style-0" ng-model="customComm.customBound" name="isBound" id="isBound" value="0" disabled/>
           <i></i>
           Inbound
          </label>
         </div>
         <div class="radio radio-inline">
          <label class="i-checks">
           <input type="radio" class="radiobox style-0" ng-model="customComm.customBound" name="isBound" id="isBound" value="1" disabled/>
           <i></i>
           Outbound
          </label>
         </div>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label"> Message </label>
        <div class="col-md-5">
         <textarea ng-model="customComm.message" id="message" name="message" class="custom-scroll width_100 textareath" rows="6" maxlength="250" disabled></textarea>
        </div>
       </div>
      </fieldset>
     </div>
    </div>
   </div>
  </form>
  <div class="form-actions" ng-show="!isShow" ng-hide="customComm.isLead == 'true'">
   <div class="row">
    <div class="col-md-12">
     <button ng-model="add" class="btn btn-success" type="submit" ng-click="submitDetail(customComm)" class="btn btn-success">
      <i class="fa fa-plus"></i>
      Save
     </button>
     <button class="btn btn-danger" type="reset" class="btn btn-success" ng-click="cancelCustomDetail()">
      <i class="fa fa-close"></i>
      Cancel
     </button>
    </div>
   </div>
  </div>
  <div class="form-actions" ng-show="customComm.isLead == 'true'">
   <div class="row">
    <div class="col-md-12">
     <button ng-model="add" class="btn btn-danger" type="submit" ng-click="cancelCustomDetail()" class="btn btn-success">
      <i class="fa fa-arrow-left"></i>
      Back To Lists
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
           <div class="" st-table="displayedCollectionFollowup" st-safe-src="rowCollectionFollowup">
            <div class="widget-body no-padding ">
             <div class=" ">
              <table class="table table-striped b-t b-light table-hover dataTable no-footer">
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
                <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="customComm in displayedCollectionFollowup track by $index">
                 <td class="width_20  text-center">{{customComm.meetCallDate}}</td>
                 <td class="width_20  text-center">{{customComm.referral}}</td>
                 <td class="width_20  text-center">{{customComm.nextFollowUpDate}}</td>
                 <td class="width_1 text-center">
                  <span ng-if="customComm.customCommunicate == '0'">Phone</span>
                  <span ng-if="customComm.customCommunicate == '1'">In Person</span>
                  <span ng-if="customComm.customCommunicate == '2'">General Feedback</span>
                  <span ng-if="customComm.customCommunicate == '3'">Email</span>
                 </td>
                 <td class="width_20 text-center">
                  <span ng-if="customComm.customBound == '0'">In Bound</span>
                  <span ng-if="customComm.customBound == '1'">Out Bound</span>
                 </td>
                 <td class="width_20 text-center">{{customComm.subject}}</td>
                 <td class="width_20 text-center">{{customComm.message}}</td>
                 <td class="width_20 text-center">{{customComm.assignedName}}</td>
                  <td class="width_20 text-center">{{customComm.personmet}}</td>
                 <td class="td-actions text-center width_5">
                  <div ng-hide="customComm.isLead == 'true'">
                   <span>
                    <i class="fa  fa-pencil text-success text" data-ng-click="editFollowRow(customComm,$index)"></i>
                   </span>
                   <span>
                    <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteFollow(customComm.customId,customComm.customCommId)"></i>
                   </span>
                  </div>
                  <div ng-show="customComm.isLead == 'true'">
                   <span>
                    <i class="fa fa-eye text-success text" data-ng-click="editFollowRow(customComm,$index)"></i>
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
                  <button data-ng-click="addFollowUpRow()" class="btn btn-primary" type="button">
                   <i class="fa fa-plus"></i>
                   Add FollowUp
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
 <div class="form-actions" ng-show="isShow">
  <div class="row">
   <div class="col-md-12">
    <button ng-model="add" class="btn btn-danger" type="submit" ng-click="cancel()" class="btn btn-success">
     <i class="fa fa-arrow-left"></i>
     Back To Lists
    </button>
   </div>
  </div>
 </div>
 </tab> </tabset>
</div>
<div class="row">
 <div class="col-sm-12 col-md-12 col-lg-12">
  <span class="padding-left-10">
   <a class="btn btn-primary btn-sm" data-ng-click="algorithmView()"> Algorithm </a>
  </span>
 </div>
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
