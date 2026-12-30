<style type="text/css">

.nav-justified>li, .nav-tabs.nav-justified>li{background-color:#3B8A8A;}
.textareath{resize:vertical;max-height:124px;}

/* Mirroring Agent Tracker Filter Box Layout */
.tab-filter-box {
    background-color: #fff !important;
    padding: 12px 15px !important;
    margin-bottom: 15px;
    border: 1px solid #e4e4e4;
    border-radius: 2px;
}
.filter-label {
    font-size: 11px;
    font-weight: 700;
    text-transform: uppercase;
    color: #4c5a67;
    margin-bottom: 4px;
    display: block;
}
/* Controls the compact, crisp scale of inputs */
.tab-filter-box .form-control {
    height: 30px !important;
    padding: 4px 8px !important;
    font-size: 12px !important;
    border-radius: 3px !important;
    border: 1px solid #ccc;
}
/* Align action buttons to base level of inputs */
.filter-btn-alignment {
    margin-top: 19px; 
}
.custom-btn {
    height: 30px;
    padding: 4px 14px;
    font-size: 12px;
    font-weight: 600;
    border-radius: 3px;
    background-color: #27c24c !important;
    border-color: #27c24c !important;
}
.custom-btn-reset {
    height: 30px;
    padding: 4px 14px;
    font-size: 12px;
    font-weight: 600;
    border-radius: 3px;
    background-color: #fff !important;
    border: 1px solid #ccc !important;
    color: #333 !important;
    margin-left: 5px;
}
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
 		<%@include file="/views/layout/panel-header-form.jsp"%>
 
<!-- <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb inline-block padding-left-0">
    <li>
     <a>Master</a>
    </li>
    <li>
     <a x-ui-sref="app.finance.controlscreen">Control Screen</a>
    </li>
    <li>
     <a x-ui-sref="app.finance.controlscreen.customer">Customer List</a>
    </li>
    <li>
     <a x-ui-sref="app.finance.controlscreen.customer-add">Add</a>
    </li>
   </ol> -->
  </div>
<tabset justified="true" class="tab-container">
          <tab heading="{{tabs[0].title}}">
  <div class="panel-body">
      <form class="form-horizontal" name="CustomerMasterForm"  >

      <div class="row">
     <div class="col-sm-12 col-md-12 col-lg-6">
     <div class="form-group" ng-if="CustomerMasterEditData.conIdEdit">
          <label class="col-md-4 control-label">Customer ID:<span style="color: red;"></span></label>
          <div class="col-md-5">
           <label class="col-md-12 control-label" style="text-align: left;">{{CustomerMasterData.customerCode}}</label>
          </div>
         </div>
	       <div class="form-group">
	        <label class="col-md-4 control-label">
	         Customer Name:
	        </label>
	        <div class="col-md-5">
	         <label class="col-md-12 control-label" style="text-align: left;">{{CustomerMasterData.customerName}}</label>
	        </div>
	       </div>
     </div>

     <div class="col-sm-12 col-md-12 col-lg-6">
     
      <div class="form-group">
        <label class="col-md-4 control-label">Customer ShortName
        </label>
        <div class="col-md-5">
 	<label class="col-md-12 control-label" style="text-align: left;">{{CustomerMasterData.customerShortName}}</label>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">Account Head Code
        </label>
        <div class="col-md-5">
        <label class="col-md-12 control-label" style="text-align: left;">{{CustomerMasterData.acctHead}}</label>
        </div>
       </div>
     </div>
     </div>


      <div class="row">
     <div class="col-sm-12 col-md-12 col-lg-12">
     <div class="wrapper-md" >
 <div class="panel panel-default">
  <section widget-grid id="widget-grid">
   <div class="row ">
    <article class="col-sm-12">
     <div>
      <div class="" st-table="" st-safe-src="">
       <div class="widget-body no-padding ">
        <div class=" ">
         <table class="table table-striped b-t b-light table-hover dataTable no-footer">
          <thead class="dataTables-Main-Head">
           <tr>
            <th class="width_20 text-center" background="red" colspan="7">Customer Ranking</th>
           </tr>
            </thead>
            <tbody>
 			<tr>
            <th class="width_20 text-center info" colspan="2">Teus</th>
            <th class="width_20 text-center danger" colspan="2" >Income</th>
            <th class="width_20 text-center success" colspan="2">Outstanding Amount</th>
            <th class="width_20 text-center success">Outstanding More Than 30 days</th>
           </tr>
           <tr>
            <th class="width_10 text-center info" >Rank</th>
            <th class="width_10 text-center info" >Total</th>
             <th class="width_10 text-center danger" >Rank</th>
            <th class="width_10 text-center danger" >Total(USD)</th>
             <th class="width_10 text-center success"  >Rank</th>
            <th class="width_10 text-center success" >Total(USD)</th>
            <th class="width_10 text-center success" >Total(USD)</th>
           </tr>
             <tr>
            <th class="width_10 text-center info" >{{CustomerMasterData.customerTeusRank}}</th>
            <th class="width_10 text-center info" >{{CustomerMasterData.customerTeus}}</th>
             <th class="width_10 text-center danger" >{{CustomerMasterData.customerRank}}</th>
            <th class="width_10 text-center danger" >{{CustomerMasterData.customerAmount}}</th>
             <th class="width_10 text-center success" >{{CustomerMasterData.customerOutRank}}</th>
            <th class="width_10 text-center success" >{{CustomerMasterData.customerOutAmount}}</th>
            <th class="width_10 text-center success" >{{CustomerMasterData.outstandingLocal}}</th>
           </tr>
             <tr>
            <th class="width_10 text-center" colspan="1">Credit Rating</th>
            <th class="width_90 text-left"colspan="6" >{{CustomerMasterData.crediRating}}(Total Billed Amount/Outstanding Amount)</th>

           </tr>
         </tbody>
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
     </div>
     </div>

    <div class="row">
     <div class="col-sm-12 col-md-12 col-lg-6">
      <fieldset>


 			<div class="form-group">
           <label  class="control-label col-md-4">Address
            </label>
           <div class="col-md-5">
           <label class="col-md-12 control-label" style="text-align: left;">{{CustomerMasterData.address}}</label>
           </div>
          </div>
         <div class="form-group">
        <label class="col-md-4 control-label">
         Area
        </label>
        <div class="col-md-5">
         <label class="col-md-12 control-label" style="text-align: left;">{{CustomerMasterData.area}}</label>
        </div>
       </div>
         <div class="form-group">
        <label class="col-md-4 control-label">
         Country Name:
        </label>
        <div class="col-md-5">
        <selectivity list="countryList" property="CustomerMasterData.countryName" id="country_id" disabled="true"></selectivity>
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
									friendly-name="territoryCode" form-name="CustomerMasterForm" disabled="true"></selectivity>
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
        <label class="col-md-4 control-label">
         Fax No:
        </label>
        <div class="col-md-5">
         <label class="col-md-12 control-label" style="text-align: left;">{{CustomerMasterData.faxNo}}</label>
        </div>
       </div>

       <div class="form-group">
        <label class="col-md-4 control-label">
         Email:
        </label>
        <div class="col-md-5">
         <label class="col-md-12 control-label" style="text-align: left;">{{CustomerMasterData.email}}</label>
        </div>
       </div>


         <div class="form-group">
        <label class="col-md-4 control-label">
         Currency
        </label>
        <div class="col-md-5">
 		<selectivity list="currencyList" property="CustomerMasterData.currency" id="currency_id" disabled="true"></selectivity>
        </div>
       </div>

            <div class="form-group">
        <label class="col-md-4 control-label">
         Booking Contact Person:
        </label>
        <div class="col-md-5">
         <label class="col-md-12 control-label" style="text-align: left;">{{CustomerMasterData.bookingCntctPrsn}}</label>
        </div>
       </div>

            <div class="form-group">
        <label class="col-md-4 control-label">
         Pricing/Sales Contact Person:
        </label>
        <div class="col-md-5">
        <label class="col-md-12 control-label" style="text-align: left;">{{CustomerMasterData.pricingCntctPrsn}}</label>
        </div>
       </div>

            <div class="form-group">
        <label class="col-md-4 control-label">
         Operations Contact Person:
        </label>
        <div class="col-md-5">
          <label class="col-md-12 control-label" style="text-align: left;">{{CustomerMasterData.operationsCntctPrsn}}</label>
        </div>
       </div>
            <div class="form-group">
        <label class="col-md-4 control-label">
         Finance Contact Person:
        </label>
        <div class="col-md-5">
          <label class="col-md-12 control-label" style="text-align: left;">{{CustomerMasterData.financeCntctPrsn}}</label>
        </div>
       </div>

         <div class="form-group">
        <label class="col-md-4 control-label">Tel Number:
         </label>
        <div class="col-md-5">
         <label class="col-md-12 control-label" style="text-align: left;">{{CustomerMasterData.teleNumber}}</label>
        </div>
       </div>
          <div class="form-group">
        <label class="col-md-4 control-label">Type:
         </label>
        <div class="col-md-6">
           <div class="checkbox">
          <label class="i-checks checkbox-inline">
           <input type="checkbox" class="checkbox style-0"   onclick="return false" name="shipper" ng-model="CustomerMasterData.shipper">
           <i></i>Shipper
          </label>


          <label class="i-checks checkbox-inline">
           <input type="checkbox" class="checkbox style-0" onclick="return false" name="consignee" ng-model="CustomerMasterData.consignee">
           <i></i>Consignee
          </label>


          <label class="i-checks checkbox-inline">
           <input type="checkbox" class="checkbox style-0" onclick="return false" name="notifyParty" ng-model="CustomerMasterData.notifyParty">
           <i></i>Notify Party
          </label>

             <label class="i-checks checkbox-inline" style="margin-left: 0px;">
           <input type="checkbox" class="checkbox style-0" onclick="return false" name="agreementParty"  ng-model="CustomerMasterData.agreementParty">
           <i></i>Agreement Party
          </label>
             <label class="i-checks checkbox-inline">
           <input type="checkbox" class="checkbox style-0" onclick="return false" name="jVPartner" ng-model="CustomerMasterData.jVPartner">
           <i></i>JV Partner
          </label>
        </div>
       </div>
       </div>

            <div class="form-group" ng-if="CustomerMasterData.jVPartner">
        <label class="col-md-4 control-label"> JV Type:
         </label>
        <div class="col-md-5">
         <label class="i-checks checkbox-inline">
           <input type="checkbox" class="checkbox style-0" onclick="return false" name="ShareofRVC"  ng-true-value="'ShareofRVC'" ng-false-value="''" ng-model="CustomerMasterData.shareOfRVC">
           <i></i>Share of RVC
          </label>
           <label class="i-checks checkbox-inline">
           <input type="checkbox" class="checkbox style-0" onclick="return false" name="SlotSwap" ng-true-value="'SlotSwap'" ng-false-value="''" ng-model="CustomerMasterData.slotSwap">
           <i></i>Slot Swap
          </label>
           <label class="i-checks checkbox-inline">
           <input type="checkbox" class="checkbox style-0" onclick="return false" name="CRSS" ng-true-value="'CRSS'"  ng-false-value="''" ng-model="CustomerMasterData.costRevenueSpaceShare">
           <i></i>Cost / Revenue / Space Sharing
          </label>
           <label class="i-checks checkbox-inline">
           <input type="checkbox" class="checkbox style-0" onclick="return false" name="DeadFreight" ng-true-value="'DeadFreight'" ng-false-value="''" ng-model="CustomerMasterData.deadFreight">
           <i></i>Dead Freight
          </label>
        </div>
       </div>

         <div class="form-group">
        <label class="col-md-4 control-label">Payment Center:
         </label>
        <div class="col-md-5">
         <selectivity list="paymentCenterList" property="CustomerMasterData.paymentCenter" id="paymentCenter_id" disabled="true"></selectivity>
        </div>
       </div>

 		<div class="form-group">
        <label class="col-md-4 control-label">Active:
         </label>
        <div class="col-md-5">
           <div class="checkbox">
          <label class="i-checks">
           <input type="checkbox" class="checkbox style-0" onclick="return false"  name="active" onclick="return false" ng-model="CustomerMasterData.active"
            ng-true-value="'Y'" ng-false-value="'N'">
           <i></i>
          </label>
         </div>
        </div>
       </div>
       		<div class="form-group">
        <label class="col-md-4 control-label">Slot Operator:
         </label>
        <div class="col-md-5">
         <div class="checkbox">
          <label class="i-checks">
           <input type="checkbox" class="checkbox style-0" onclick="return false" name="slotOperator" ng-model="CustomerMasterData.slotOperator"
            ng-true-value="'Y'" ng-false-value="'N'">
           <i></i>
          </label>
         </div>
        </div>
       </div>
         <div class="form-group">
        <label class="col-md-4 control-label">Email:
         </label>
        <div class="col-md-8">
         <label class="i-checks checkbox-inline">
         <input type="checkbox"  name="booking" onclick="return false" ng-model="CustomerMasterData.emailBooking" ng-true-value="'B'"  ng-false-value="''">
         <i></i>Booking</label>
         <label class="i-checks checkbox-inline">
         <input type="checkbox"  name="pricing" onclick="return false" ng-model="CustomerMasterData.emailPricing" ng-true-value="'P'" ng-false-value="''">
         <i></i>Pricing/Sales</label>
         <label class="i-checks checkbox-inline">
         <input type="checkbox"  name="operations" onclick="return false" ng-model="CustomerMasterData.emailOperations"  ng-true-value="'O'" ng-false-value="''">
         <i></i>Operations</label>
         <label class="i-checks checkbox-inline">
         <input type="checkbox"  name="finance" onclick="return false" ng-model="CustomerMasterData.emailFinance" ng-true-value="'F'" ng-false-value="''">
         <i></i>Finance</label>
        </div>
       </div>
	<div class="form-group">
        <label class="col-md-4 control-label">BL Related:
         </label>
        <div class="col-md-5">
         <label class="i-checks">
         <input type="checkbox"  name="blRelated" onclick="return false" ng-model="CustomerMasterData.blRelated" ng-true-value="'Y'" ng-false-value="'N'">
         <i></i></label>
        </div>
       </div>

       	<div class="form-group">
        <label class="col-md-4 control-label">City:
         </label>
        <div class="col-md-5">
         <selectivity list="portList" property="CustomerMasterData.city" id="city_id" disabled="true"></selectivity>
        </div>
       </div>

         <div class="form-group">
        <label class="col-md-4 control-label">Attached File Format:

        </label>
        <div class="col-md-5">
         <div class="radio radio-inline" style="padding-left: 0px;">
          <label class="i-checks">
           <input type="radio" class="radiobox style-0"  ng_model="CustomerMasterData.attachFileGroup" value="P" name="attachFileGroup"
            checked="checked"  >
            <i></i>PDF
          </label>
          </div><div class="radio radio-inline">
 <label class="i-checks">
           <input type="radio" class="radiobox style-0" ng_model="CustomerMasterData.attachFileGroup" value="E" name="attachFileGroup"
            checked="checked" >
            <i></i>EDI
          </label>
          </div><div class="radio radio-inline">
          <label class="i-checks">
           <input type="radio" class="radiobox style-0" ng_model="CustomerMasterData.attachFileGroup" value="H" name="attachFileGroup"
            checked="checked" >
            <i></i>HTML
          </label>
          </div>
        </div>
       </div>

         <div class="form-group">
        <label class="col-md-4 control-label">Is Vessel Operator?
        </label>
        <div class="col-md-5">
         <div class="radio radio-inline" style="padding-left: 0px;">
          <label class="i-checks">
           <input type="radio" class="radiobox style-0"  name="isVesselGrp" ng_model="CustomerMasterData.isVesselGrp" value="Y">
           <i></i>
           Yes
          </label>
         </div>
         <div class="radio  radio-inline">
          <label class="i-checks">
           <input type="radio" class="radiobox style-0" name="isVesselGrp" ng_model="CustomerMasterData.isVesselGrp" value="N" checked="checked"
            name="gear">
           <i></i>
           No
          </label>
         </div>
        </div>
       </div>
						<div class="form-group"
							ng-if="userId=='M001' || userId=='E046' || userId=='E276' 
							|| userId=='E825' || userId=='E894' || userId=='E812' || userId=='E640' || userId=='E1447' || userId=='E1086' || userId=='E907' || userId=='E807' || userId=='E374'  || userId=='E476' || userId=='E1026' || userId=='E365' || userId=='E1226' || userId=='E1255' || userId=='E1382'">
							<label class="col-md-4 control-label">Centralized/Local</label>
							<div class="col-md-6">
								<div class="radio radio-inline" style="padding-left: -100px;">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0" ng-disabled="disabled"
										ng_model="CustomerMasterData.centralizedactive" value="Y"
										name="centralizedactive" checked="checked"> <i></i>
										Centralized
									</label>
								</div>
								<div class="radio radio-inline">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0" ng-disabled="disabled"
										ng_model="CustomerMasterData.centralizedactive" value="N"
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
										class="radiobox style-0" ng-disabled="true"
										ng_model="CustomerMasterData.legalapprove"
										value="Y"
										name="legalapprove" checked="checked"> <i></i>
										YES
									</label>
								</div>
								<div class="radio radio-inline">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0" ng-disabled="true"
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
       <!--   <div class="form-group">
        <label class="col-md-4 control-label">Address1:
        </label>
        <div class="col-md-5">
        <label class="col-md-12 control-label" style="text-align: left;">{{CustomerMasterData.address1}}</label>
        </div>
       </div> -->

        <div class="form-group">
        <label class="col-md-4 control-label">Type CUSTOMER/PAYER:
        </label>
        <div class="col-md-5">
        <selectivity list="typeofCustomerList" property="CustomerMasterData.typeofCustomer" id="typeofCustomer_id" disabled="true"></selectivity>
        </div>
       </div>

   		<div class="form-group">
        <label class="col-md-4 control-label">Tel Office No:
        </label>
        <div class="col-md-5">
         <label class="col-md-12 control-label" style="text-align: left;">{{CustomerMasterData.telOfficeNum}}</label>
        </div>
       </div>
          		<div class="form-group">
        <label class="col-md-4 control-label">Telex No:
        </label>
        <div class="col-md-5">
         <label class="col-md-12 control-label" style="text-align: left;">{{CustomerMasterData.telexNum}}</label>
        </div>
       </div>

          		<div class="form-group">
        <label class="col-md-4 control-label">Cr-Limit(USD):
        </label>
        <div class="col-md-5">
         <label class="col-md-12 control-label" style="text-align: left;">{{CustomerMasterData.crLimit}}</label>
        </div>
       </div>

        		<div class="form-group">
        <label class="col-md-4 control-label">Exchange Rate:
        </label>
        <div class="col-md-5">
         <label class="col-md-12 control-label" style="text-align: left;">{{CustomerMasterData.exchangeRate}}</label>
        </div>
       </div>

        <div class="form-group">
        <label class="col-md-4 control-label">
         Booking Contact Person Email:
        </label>
        <div class="col-md-5">
         <label class="col-md-12 control-label" style="max-width: 200px; word-wrap: break-word;text-align: left;">{{CustomerMasterData.bookingCntctPrsnEmail}}</label>
        </div>
       </div>

        <div class="form-group">
        <label class="col-md-4 control-label">
         Pricing/Sales Contact Person Email:
        </label>
        <div class="col-md-5">
                <label class="col-md-12 control-label" style="max-width: 200px; word-wrap: break-word;text-align: left;">{{CustomerMasterData.pricingCntctPrsnEmail}}</label>
        </div>
       </div>

            <div class="form-group">
        <label class="col-md-4 control-label">
         Operations Contact Person Email:
        </label>
        <div class="col-md-5">
         <label class="col-md-12 control-label" style="max-width: 200px; word-wrap: break-word;text-align: left;">{{CustomerMasterData.operationsCntctPrsnEmail}}</label>
        </div>
       </div>
        <div class="form-group">
        <label class="col-md-4 control-label">
         Finance Contact Person Email:
        </label>
        <div class="col-md-5">
         <label class="col-md-12 control-label" style="max-width: 200px; word-wrap: break-word;text-align: left;">{{CustomerMasterData.financeCntctPrsnEmail}}</label>
        </div>
       </div>

            <div class="form-group">
        <label class="col-md-4 control-label">
        Fax Num:
        </label>
        <div class="col-md-5">
        <label class="col-md-12 control-label" style="text-align: left;">{{CustomerMasterData.faxNum}}</label>
        </div>
       </div>
       
       		<div class="form-group">
        <label class="col-md-4 control-label">
        VAT Reg. No:
        </label>
        <div class="col-md-5">
        <label class="col-md-12 control-label" style="text-align: left;">{{CustomerMasterData.vatNo}}</label>
        </div>
       </div>

            <div class="form-group">
        <label class="col-md-4 control-label">
        Customer Category:
        </label>
        <div class="col-md-5">
         <selectivity list="customerCategoryList" property="CustomerMasterData.customer_category" id="customer_category_id" disabled="true"></selectivity>

        </div>
       </div>

<div class="form-group">
        <label class="col-md-4 control-label">Credit Customer Type:
         </label>
        <div class="col-md-5">
          <div class="checkbox">
          <label class="i-checks">
         <input type="checkbox"  name="creditCustType"  ng-model="CustomerMasterData.creditCustType" ng-true-value="'Y'" ng-false-value="'N'" >
         <i></i></label>
        </div>
       </div>
       </div>
     <div class="form-group">
        <label class="col-md-4 control-label">Type Of Customer:
        </label>
        <div class="col-md-7">
          <div class="radio radio-inline" style="padding-left: 0px;">
           <label class="i-checks">
           <input type="radio" class="radiobox style-0" ng_model="CustomerMasterData.typeOfCustGrp" value="C" name="typeOfCustGrp"
            checked="checked"  >
           <i></i>Credit
          </label>
          </div>
          <div class="radio radio-inline">
          <label class="i-checks">
           <input type="radio" class="radiobox style-0" ng_model="CustomerMasterData.typeOfCustGrp" value="P" name="typeOfCustGrp"
            checked="checked" >
           <i></i>Prior Loading
          </label>
          </div>
          <div class="radio radio-inline">
          <label class="i-checks">
           <input type="radio" class="radiobox style-0" ng_model="CustomerMasterData.typeOfCustGrp" value="D" name="typeOfCustGrp"
            checked="checked" >
           <i></i>Deposit Check
          </label>
          </div>
        </div>
       </div>
        <div class="form-group" ng-if="CustomerMasterData.typeOfCustGrp=='D'">
        <label class="col-md-4 control-label">
       Deposit Amount:
        </label>
        <div class="col-md-5">
        <label class="col-md-12 control-label" style="text-align: left;">{{CustomerMasterData.depositAmt}}</label>
        </div>
       </div>

           <div class="form-group">
        <label class="col-md-4 control-label">Company Type:

        </label>
        <div class="col-md-7">
         <div class="radio radio-inline" style="padding-left: 0px;">
           <label class="i-checks">
           <input type="radio" class="radiobox style-0" ng_model="CustomerMasterData.companyTypeGrp" value="MLO" name="companyTypeGrp"
            checked="checked"  >
           <i></i>MLO
          </label>
          </div>
          <div class="radio radio-inline">
           <label class="i-checks">
           <input type="radio" class="radiobox style-0" ng_model="CustomerMasterData.companyTypeGrp" value="NVOCC" name="companyTypeGrp"
            checked="checked" >
           <i></i>NVOCC
          </label>
          </div>
          <div class="radio radio-inline">
          <label class="i-checks">
           <input type="radio" class="radiobox style-0" ng_model="CustomerMasterData.companyTypeGrp" value="JV" name="Company TypeGrp"
            checked="checked" >
          <i></i>JV
          </label>
          <div class="radio radio-inline">
            <label class="i-checks">
           <input type="radio" class="radiobox style-0" ng_model="CustomerMasterData.companyTypeGrp" value="AGENT" name="companyTypeGrp"
            checked="checked" >
           <i></i>AGENT
          </label>
          </div>
          </div>
        </div>
       </div>
  <div class="form-group" ng-if="CustomerMasterData.companyTypeGrp=='NVOCC'">
        <label class="col-md-4 control-label">
        Category :
        </label>
        <div class="col-md-5">
         <selectivity list="categoryWiseList" property="CustomerMasterData.categoryWise" id="categoryWise_id" disabled="true"></selectivity>
              </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">  Controlling Agent
         </label>
       <div class="col-md-5">
		<selectivity list="controllingAgentList" property="CustomerMasterData.controllingAgent" id="controllingAgent_id" disabled="true"></selectivity>
        </div>
        </div>
               <div class="form-group">
        <label class="col-md-4 control-label">  Modified By
         </label>
            <div class="col-md-4">
                <label class="col-md-12 control-label" style="text-align: left;">{{CustomerMasterData.modifiedBy}}</label>
        </div>
        </div>
               <div class="form-group">
        <label class="col-md-4 control-label">  Modified Date
         </label>
                 <div class="col-md-4">
                <label class="col-md-12 control-label" style="text-align: left;">{{CustomerMasterData.modifiedDate}}</label>
        </div>
        </div>
                   <div class="form-group">
        <label class="col-md-4 control-label"> Created By
         </label>
            <div class="col-md-4">
                <label class="col-md-12 control-label" style="text-align: left;">{{CustomerMasterData.createdBy}}</label>
        </div>
        </div>
               <div class="form-group">
        <label class="col-md-4 control-label">  Created Date
         </label>
                 <div class="col-md-4">
                <label class="col-md-12 control-label" style="text-align: left;">{{CustomerMasterData.createdDate}}</label>
        </div>
        </div>

      <div class="form-group" ng-if="!isAgent">
       <label class="control-label col-md-4">Remarks</label>
       <div class="col-md-5">
        <textarea data-ng-model="CustomerMasterData.oldremarks" id="oldremarks" name="Remarks" 
        class="form-control custom-scroll width_100 textareath" rows="5" friendly-name="Remarks" disabled>
        </textarea>
       </div>
      </div>
   
      <div class="form-group">
										<label class="col-md-4 control-label bold">Attached
											Files</label>
										<div class=""
											ng-repeat="(tIndex, filelist) in CustomerMasterData.fileList">
											<a id="tbnewExport{{$index}}" style="display: none"
												href="reportFile/Customer/{{filelist.customerCode}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a> {{$index+1}} ) <a
												href="reportFile/Customer/{{filelist.customerCode}}/{{filelist.filename}}"
												download="{{filelist.filename}}" style="color: green">{{filelist.filename}}</a>
											<br>
											<!-- <button class="btn btn-default input-sm" type="button"
												ng-click="deleteuploadfiles(filelist.filename)"
												data-toggle="tooltip" title="Delete file">
												<i class="fa fa-trash" style="font-size: 24px; color: red"></i>
											</button> -->
										</div>
									</div>
						


					</fieldset>
     </div>
    </div>


   <!--  <div class="wrapper-md" >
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
            <th class="width_1 text-center" >Select</th>
           	<th class="width_1 text-center" >S.No</th>
            <th class="width_20 text-center" >POL</th>
            <th class="width_20 text-center" >POD</th>
            <th class="width_30 text-center">Payer</th>
            <th class="width_5 text-center">Email Id</th>
           </tr>
          </thead>
          <tbody class="dataTables-Main-Body">
           <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"  ng-repeat="customerVoyage in displayedCollection track by $index">
            <td class="width_1 text-center">
             <label class="i-checks m-b-none">
              <input type="checkbox" name="post[]" ng-model="customerVoyage.checked" class="bulk-delete">
              <i></i>
             </label>
            </td>
             <td class="width_1 text-center">
					{{$index+1}}
            </td>
            <td class="width_20 text-center">
 			<div class="col-md-6" style="width: 100%">
 			  <selectivity list="portList" property="customerVoyage.polCode" id="polCode{{$index}}" disabled="true"></selectivity>
 			 	<span id="polCode{{$index}}">{{customerVoyage.polCode}}</span>
        	 </div>
            </td>
             <td class="width_20 text-center">
      		  <div class="col-md-6" style="width: 100%">
				<selectivity list="portList" property="customerVoyage.podCode" id="podCode{{$index}}" disabled="true"></selectivity> 
				<span id="podCode{{$index}}">{{customerVoyage.podCode}}</span>
     		 </div>
            </td>
             <td class="width_20 text-center">
 			<div class="col-md-6" style="width: 100%">
 			 <selectivity list="payerList" property="customerVoyage.payerCode" id="payerCode{{$index}}" disabled="true"></selectivity>
 			 <select id="payerCode{{trIndex}}" multiple="multiple" name="payerCode{{trIndex}}"
											data-ng-model="customerVoyage.payerCode"
											ng-options="option.text as option.text for option in customerVoyage.payerList"
											 disabled="true">
											<option data-ng-repeat="option in customerVoyage.payerList"
												value="{{getOptionId(option)}}"
												ng-selected="isOptionSelected(option)"
												data-ng-bind-template="{{option.text}}" ></option>
												
										</select>
										 <textarea ng-model="customerVoyage.payername" style="width: 100%" disabled="true" ></textarea>  
										 <selectivity list="payerList"
										  								disabled="true"
																		ng-model="customerVoyage.payerCode"
																		property="customerVoyage.payerCode"
																		id="payerCode{{$index}}" name="payerCode{{$index}}"
																		validation="required"
																		friendly-name="{{ 'Row' + $index + '(Payer)'}}"
																		form-name="CustomerMasterForm"></selectivity>
				<span id="payerName{{$index}}">{{customerVoyage.payername}}</span>
      		  </div>
            </td>
            <td class="width_20  text-center">
				<input type="text" class="form-control input-sm" name="Email" disabled="disabled"
        		  ng-model="customerVoyage.email" >
            </td>
           </tr>
            </tbody>
         </table>

        </div>
       </div>
      </div>
     </div>
    </article>
   </div>
  </section>
 </div>
</div> -->



    <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
        <button class="btn btn-danger" type="reset" class="btn btn-success" ng-click="cancel()">
        <i class="fa fa-arrow-left"></i>
        Back To Lists
       </button>
       <button class="btn btn-primary" type="button" ng-click="saveAsPayer()"
        ng-disabled="!CustomerMasterData.customerCode">
        <i class="fa fa-share"></i>
        Save as Payer
       </button>

      		</div>
     	</div>
    	</div>
  	</form>
<!--  </div>
</div>
</div> -->
</div>
 </tab>


 <tab heading="{{tabs[1].title}}"  active="tabs[1].active">
 <div class="panel-body"  ng-hide="isShow">
	<form class="form-horizontal ng-pristine ng-pending" name="CustCommForm">
	<div class="row">
    <div class="col-sm-12 col-md-12 col-lg-6">
      <div class="row">
      <fieldset ng-disabled="customComm.isLead == 'true'">
            <div class="form-group">
        <label class="col-md-4 control-label">
         Cust Name:
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-5">
          <label class="col-md-12 control-label text-left"> {{CustomerMasterData.customerName}}</label>
        </div>
       </div>
      <div class="form-group">
        <label class="col-md-4 control-label">Meeting/Call Date
         <span style="color: red;">*</span>
         </label>
        <div class="col-md-5">
        <bootstrapdatetimepicker  property="customComm.meetCallDate" id="meetCallDate"></bootstrapdatetimepicker>
        </div>
       </div>
       
       <div class="form-group">
        <label class="col-md-4 control-label">Communication
        </label>
        <div class="col-md-8" style="padding-top:4px;">
        <div class="radio radio-inline" style="padding-left: 0px;">
        <label class="i-checks">
        <input type="radio" class="radiobox style-0" ng-model="customComm.customCommunicate" name="isPhone" id="isPhone" value="0" />
        <i></i>
        Phone 
        </label>
        </div>
       
        <div class="radio radio-inline">
        <label class="i-checks">
        <input type="radio" class="radiobox style-0" ng-model="customComm.customCommunicate" name="isPhone" id="isPhone" value="1" />
        <i></i>
        In Person
        </label>
       </div>
       <div class="radio radio-inline">
        <label class="i-checks">
        <input type="radio" class="radiobox style-0" ng-model="customComm.customCommunicate" name="isPhone" id="isPhone" value="3" />
        <i></i>
        Email
        </label>
       </div>
       <div class="radio radio-inline">
        <label class="i-checks">
        <input type="radio" class="radiobox style-0" ng-model="customComm.customCommunicate" name="isPhone" id="isPhone" value="2" />
        <i></i>
        General Feedback
        </label>
       </div>
       </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Subject
        </label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="subject" message-id="subject" id="subject"  ng-model="customComm.subject"  
         validator="required" valid-method="submit" >
        </div>
       </div>
       
       <div class="form-group">
        <label class="col-md-4 control-label">
         Next FollowUp Date
        </label>
        <div class="col-md-5">
        <bootstrapdatetimepicker  property="customComm.nextFollowUpDate" id="nextFollowUpDate"></bootstrapdatetimepicker>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">Assigned To
         </label>
        <div class="col-md-5" >
         <input type="text" class="form-control input-sm" 
          ng-model="customComm.assignedName" name="assignTo" message-id="assignTo" 
          id="assignTo" typeahead="r.text as r.text for r in employeeList| filter:$viewValue |limitTo:10"  
          typeahead-min-length='1'   typeahead-input-formatter="formatLabel($model)"/>
        </div>
       </div>
         <div class="form-group">
        <label class="col-md-4 control-label">Person Met </label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" ng-model="customComm.personmet" name="assignTo" id="personmet"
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
        <label class="col-md-4 control-label">
         Cust ShortName:
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-5">
         <label class="col-md-12 control-label text-left"> {{CustomerMasterData.customerShortName}}</label>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">Referral Source
        <span style="color: red;">*</span>
        </label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" 
          ng-model="customComm.referral" name="referral" message-id="referral" 
          id="referral" typeahead="r.text as r.text for r in referralList| filter:$viewValue |limitTo:10"  
          typeahead-min-length='1'   />
          <!-- <input type="text" class="form-control input-sm"  ng-model="customComm.referral" name="referral" message-id="referral" 
          id="referral"   /> -->
       </div>
       </div>
       
         <div class="form-group">
        <label class="col-md-4 control-label">Direction
        </label>
        <div class="col-md-8" style="padding-top: 4px;">
        <div class="radio radio-inline" style="padding-left: 0px;">
        <label class="i-checks">
        <input type="radio" class="radiobox style-0" ng-model="customComm.customBound" name="isBound" id="isBound" value="0" />
        <i></i>
        Inbound
        </label>
        </div>
        <div class="radio radio-inline">
        <label class="i-checks">
        <input type="radio" class="radiobox style-0" ng-model="customComm.customBound" name="isBound" id="isBound" value="1" />
        <i></i>
        Outbound
        </label>
        </div>
        </div>
       </div>
         
       <div class="form-group">
        <label class="col-md-4 control-label">
         Message
        </label>
        <div class="col-md-5">
         <textarea ng-model="customComm.message"  message-id="message" id="message"  
            name="message" class="custom-scroll width_100 textareath" rows="6"  ></textarea>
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
        <button ng-model="add" class="btn btn-success" type="submit"  ng-click="submitDetail(customComm)" class="btn btn-success" >
        <i class="fa fa-plus"  ></i>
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
        <button ng-model="add" class="btn btn-danger" type="submit"  ng-click="cancelCustomDetail()" class="btn btn-success" >
        <i class="fa fa-arrow-left"  ></i>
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
<div class="wrapper-md" >
 <div class="panel panel-default">
  <section widget-grid id="widget-grid">
   <div class="row ">

    <article class="col-sm-12">
     <div>
      <div class="" st-table="displayedCollectionFollowup" st-safe-src="rowCollectionFollowup">
       <div class="widget-body no-padding ">
        <div class=" ">
         <!-- <table class="table table-striped b-t b-light table-hover dataTable no-footer">
          <thead class="dataTables-Main-Head">
           <tr>
			<th class="width_5 text-center" >Meeting/Call Date</th>
			<th class="width_5 text-center">Referral Source</th>
            <th class="width_10 text-center" >Communication Mode</th>
            <th class="width_20 text-center">Direction</th>
            <th class="width_20 text-center">Subject</th>
            <th class="width_20 text-center">Message</th>
            <th class="width_5 text-center" >Next FollowUp Date</th>
            <th class="width_15 text-center">Assigned To</th>
              <th class="width_15 text-center">Person Met</th>
            <th class="text-center  width_5">Action</th>
           </tr>
          </thead>
          <tbody class="dataTables-Main-Body">
           
           <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="customComm in displayedCollectionFollowup track by $index">
            <td class="width_20  text-center">
				{{customComm.meetCallDate}}
            </td>
            <td class="width_20  text-center">
				{{customComm.referral}}
            </td>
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
             <td class="width_20 text-center">
      		      {{customComm.subject}}
            </td>
             <td class="width_20 text-center">
 			      {{customComm.message}}
            </td>
            <td class="width_20  text-center">
				{{customComm.nextFollowUpDate}}
            </td>
             <td class="width_20 text-center">
 			      {{customComm.assignedName}}
            </td>
               <td class="width_20 text-center">
 			      {{customComm.personmet}}
            </td>
            <td class="td-actions text-center width_5" >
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
              <i class="fa  fa-eye text-success text" data-ng-click="editFollowRow(customComm,$index)"></i>
             </span>
             </div>
            </td>
           </tr>
        </tbody>
         </table> -->
         
         <div class="row">
    <div class="col-sm-12 col-md-12 col-lg-6">
        <div class="form-group" ng-if="CustomerMasterEditData.conIdEdit">
            <label class="col-md-4 control-label">Customer ID:</label>
            <div class="col-md-5">
                <label class="col-md-12 control-label" style="text-align: left;">{{CustomerMasterData.customerCode}}</label>
            </div>
        </div>
        <div class="form-group">
            <label class="col-md-4 control-label">Customer Name:</label>
            <div class="col-md-5">
                <label class="col-md-12 control-label" style="text-align: left;">{{CustomerMasterData.customerName}}</label>
            </div>
        </div>
    </div>

    <div class="col-sm-12 col-md-12 col-lg-6">
        <div class="form-group">
            <label class="col-md-4 control-label">Customer ShortName</label>
            <div class="col-md-5">
                <label class="col-md-12 control-label" style="text-align: left;">{{CustomerMasterData.customerShortName}}</label>
            </div>
        </div>
        <div class="form-group">
            <label class="col-md-4 control-label">Account Head Code</label>
            <div class="col-md-5">
                <label class="col-md-12 control-label" style="text-align: left;">{{CustomerMasterData.acctHead}}</label>
            </div>
        </div>
    </div>
</div>

<hr class="line-dashed"/>

<table class="table table-striped b-t b-light table-hover dataTable no-footer">
    <thead class="dataTables-Main-Head">
        <tr>
            <th class="width_5 text-center">Meeting/Call Date</th>
            <th class="width_5 text-center">Referral Source</th>
            <th class="width_10 text-center">Communication Mode</th>
            <th class="width_20 text-center">Direction</th>
            <th class="width_20 text-center">Subject</th>
            <th class="width_20 text-center">Message</th>
            <th class="width_5 text-center">Next FollowUp Date</th>
            <th class="width_15 text-center">Assigned To</th>
            <th class="width_15 text-center">Person Met</th>
            <th class="text-center width_5">Action</th>
        </tr>
    </thead>
    <tbody class="dataTables-Main-Body">
        <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="customComm in displayedCollectionFollowup track by $index">
            <td class="width_20 text-center">{{customComm.meetCallDate}}</td>
            <td class="width_20 text-center">{{customComm.referral}}</td>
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
            <td class="width_20 text-center">{{customComm.nextFollowUpDate}}</td>
            <td class="width_20 text-center">{{customComm.assignedName}}</td>
            <td class="width_20 text-center">{{customComm.personmet}}</td>
            <td class="td-actions text-center width_5">
                <div ng-hide="customComm.isLead == 'true'">
                    <span>
                        <i class="fa fa-pencil text-success text" data-ng-click="editFollowRow(customComm,$index)"></i>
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
                <i class="fa fa-plus"></i> Add FollowUp</button>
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
	        <button ng-model="add" class="btn btn-danger" type="submit"  ng-click="cancel()" class="btn btn-success" >
	        <i class="fa fa-arrow-left"  ></i>
	        Back To Lists
	       </button>
        </div>
     </div>
   </div>
    	
 </tab>
 
 <!-- TAB 3: CRR LIST SUMMARY -->
<tab heading="CRR" active="tabs[2].active" ng-click="fetchCrrList()">
    <div class="panel-body">
        <div class="wrapper-md">
            <div class="panel panel-default">
                <div class="table-responsive">
                    <table class="table table-striped table-bordered table-hover dataTable no-footer" st-table="displayedCrrList" st-safe-src="crrList" width="100%">
                       <div class="row bg-light padding-10 m-b-md line-dashed b-b">
    <div class="col-sm-12 col-md-12 col-lg-6">
        <div class="form-group margin-bottom-5" ng-if="CustomerMasterEditData.conIdEdit">
            <label class="col-md-4 control-label font-bold">Customer ID:</label>
            <div class="col-md-7">
                <label class="control-label text-left font-normal">{{CustomerMasterData.customerCode}}</label>
            </div>
        </div>
        <div class="form-group margin-bottom-5">
            <label class="col-md-4 control-label font-bold">Customer Name:</label>
            <div class="col-md-7">
                <label class="control-label text-left font-normal text-info">{{CustomerMasterData.customerName}}</label>
            </div>
        </div>
    </div>

    <div class="col-sm-12 col-md-12 col-lg-6">
        <div class="form-group margin-bottom-5">
            <label class="col-md-4 control-label font-bold">Customer Short Name:</label>
            <div class="col-md-7">
                <label class="control-label text-left font-normal">{{CustomerMasterData.customerShortName}}</label>
            </div>
        </div>
        <div class="form-group margin-bottom-5">
            <label class="col-md-4 control-label font-bold">Account Head Code:</label>
            <div class="col-md-7">
                <label class="control-label text-left font-normal">{{CustomerMasterData.acctHead}}</label>
            </div>
        </div>
    </div>
</div>

<div class="tab-filter-box m-b-md">
    <div class="row">
        <div class="col-xs-6 col-sm-3 col-md-2">
            <label class="filter-label">From Date</label>
            <bootstrapdatetimepicker property="tabDateFilter.crr.fromDate" id="crrFromDate"></bootstrapdatetimepicker>
        </div>

        <div class="col-xs-6 col-sm-3 col-md-2">
            <label class="filter-label">To Date</label>
            <bootstrapdatetimepicker property="tabDateFilter.crr.toDate" id="crrToDate"></bootstrapdatetimepicker>
        </div>

        <div class="col-xs-12 col-sm-6 col-md-4 filter-btn-alignment">
            <button class="btn btn-success custom-btn" type="button" ng-click="applyCrrDateFilter()">
                <i class="fa fa-filter"></i> Apply
            </button>
            <button class="btn btn-default custom-btn-reset" type="button" ng-click="resetCrrDateFilter()">
                <i class="fa fa-refresh"></i> Reset
            </button>
        </div>
    </div>
</div>

                       
                        <thead class="dataTables-Main-Head">
                        
                        <tr>
				            <th colspan="13" class="padding-10 bg-white b-none text-right">
				                <div class="inline-block width_15 text-left">
				                    <div class="input-group">
				                        <span class="input-group-addon"><i class="fa fa-search"></i></span>
				                        <input type="text" st-search="" class="form-control input-sm" placeholder="Search ...">
				                    </div>
				                </div>
				            </th>
				        </tr>
                        
                           <tr>
					        <th class="text-center width_12 sorting" st-sort="quotationNo">Request Id</th>
					        <th class="text-center width_10 sorting" st-sort="quotatondt">Request Date</th>
					        <th class="text-center width_10 sorting" st-sort="quotationType">Request Type</th>
					       <!--  <th class="text-center width_15 sorting" st-sort="mloName">Customer</th> -->
					        <th class="text-center width_15 sorting" st-sort="mloCategory">Customer Category</th>
					        <th class="text-center width_10 sorting" st-sort="termsofshipment">Shipment</th>
					        <th class="text-center width_12 sorting" st-sort="sector">Service</th>
					        <th class="text-center width_8 sorting" st-sort="pol">POL</th>
					        <th class="text-center width_8 sorting" st-sort="pod">POD</th>
					        <th class="text-center width_10 sorting" st-sort="validFrom">Valid From</th>
					        <th class="text-center width_10 sorting" st-sort="validTill">Valid To</th>
					        <th class="text-center width_12 sorting" st-sort="reqStatus">Cust. Response</th>
					    </tr>
                        </thead>
                        <tbody class="dataTables-Main-Body">
                           <!--  <tr ng-repeat="row in displayedCrrList track by $index" ng-class="$index % 2 == 0 ? 'even' : 'odd'"> -->
                          <tr ng-repeat="row in displayedCrrList" ng-class="$index % 2 == 0 ? 'even' : 'odd'">
                               <!--  <td class="text-center">{{$index + 1}}</td> -->
                              <!--   <td>
                                    <span class="font-bold text-success">{{row.quotationNo}}</span>
                                </td> -->
                                <td class="text-center" >
								    <a x-ui-sref="app.salesmarketing.pricing.custRateRequest-view({ quotationNo: row.quotationNo })" 
								       class="text-info text-u-l font-bold">
								       {{row.quotationNo}}
								    </a>
								</td>
                                <td class="text-center">{{row.quotatondt}}</td>
                                <td class="text-center">{{row.quotationType}}</td>
                                <!-- New Requested Fields Below -->
                               <!--  <td><span tooltip="{{row.mloName}}" class="tool-tip-span">{{row.mloName}}</span></td> -->
                                <td><span tooltip="{{row.mloCategory}}" class="tool-tip-span">{{row.mloCategory}}</span></td>
                                <td class="text-center">{{row.termsofshipment}}</td>
                                <!-- Operational Fields -->
                                <td><span tooltip="{{row.sector}}" class="tool-tip-span">{{row.sector}}</span></td>
                                <td class="text-center">{{row.pol}}</td>
                                <td class="text-center">{{row.pod}}</td>
                                <td class="text-center">{{row.validFrom}}</td>
                                <td class="text-center">{{row.validTill}}</td>
                                <td class="text-center font-bold">
                                    <span ng-if="row.autoapprove == 'Y' && row.reqStatus === 'ACCEPTED'" class="text-success">AUTO APPROVE</span>
                                    <span ng-if="row.autoapprove != 'Y'" ng-class="{'text-success': row.reqStatus==='ACCEPTED', 'text-danger': row.reqStatus==='REJECTED'}">{{row.reqStatus}}</span>
                                </td>
                            </tr>
                            <tr ng-if="crrList.length == 0">
                                <td colspan="13" class="text-center text-muted padding-10">
                                    No Customer Rate Requests found for this customer.
                                </td>
                            </tr>
                        </tbody>
                        
                        <tfoot>
						    <tr>
						        <td colspan="13" class="padding-0">
						            <footer class="panel-footer bg-white b-t-none">
						                <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
						            </footer>
						        </td>
						    </tr>
						</tfoot>
                    </table>
                </div>
            </div>
        </div>
    </div>
</tab>



<tab heading="Quote" active="tabs[3].active" ng-click="fetchQuoteList()">
    <div class="panel-body">
        <div class="wrapper-md">
            <div class="panel panel-default panel-default-list" st-table="displayedQuoteList" st-safe-src="quoteList" style="overflow-x: auto;">
                <div class="panel-body padding-0">
                    
                    <div class="row bg-light padding-10 m-b-md line-dashed b-b">
                        <div class="col-sm-12 col-md-12 col-lg-6">
                            <div class="form-group margin-bottom-5" ng-if="CustomerMasterEditData.conIdEdit">
                                <label class="col-md-4 control-label font-bold">Customer ID:</label>
                                <div class="col-md-7">
                                    <label class="control-label text-left font-normal">{{CustomerMasterData.customerCode}}</label>
                                </div>
                            </div>
                            <div class="form-group margin-bottom-5">
                                <label class="col-md-4 control-label font-bold">Customer Name:</label>
                                <div class="col-md-7">
                                    <label class="control-label text-left font-normal text-info">{{CustomerMasterData.customerName}}</label>
                                </div>
                            </div>
                        </div>
                        <div class="col-sm-12 col-md-12 col-lg-6">
                            <div class="form-group margin-bottom-5">
                                <label class="col-md-4 control-label font-bold">Customer Short Name:</label>
                                <div class="col-md-7">
                                    <label class="control-label text-left font-normal">{{CustomerMasterData.customerShortName}}</label>
                                </div>
                            </div>
                            <div class="form-group margin-bottom-5">
                                <label class="col-md-4 control-label font-bold">Account Head Code:</label>
                                <div class="col-md-7">
                                    <label class="control-label text-left font-normal">{{CustomerMasterData.acctHead}}</label>
                                </div>
                            </div>
                        </div>
                    </div>

<div class="tab-filter-box m-b-md">
    <div class="row">
        <div class="col-xs-6 col-sm-3 col-md-2">
            <label class="filter-label">From Date</label>
            <bootstrapdatetimepicker property="tabDateFilter.quote.fromDate" id="quoteFromDate"></bootstrapdatetimepicker>
        </div>

        <div class="col-xs-6 col-sm-3 col-md-2">
            <label class="filter-label">To Date</label>
            <bootstrapdatetimepicker property="tabDateFilter.quote.toDate" id="quoteToDate"></bootstrapdatetimepicker>
        </div>

        <div class="col-xs-12 col-sm-6 col-md-4 filter-btn-alignment">
            <button class="btn btn-success custom-btn" type="button" ng-click="applyQuoteDateFilter()">
                <i class="fa fa-filter"></i> Apply
            </button>
            <button class="btn btn-default custom-btn-reset" type="button" ng-click="resetQuoteDateFilter()">
                <i class="fa fa-refresh"></i> Reset
            </button>
        </div>
    </div>
</div>

                    <div class="table-responsive">
                        <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%">
                            <thead class="dataTables-Main-Head">
                                <tr>
                                    <th colspan="18" class="padding-10 bg-white b-none text-right">
                                        <div class="inline-block width_15 text-left">
                                            <div class="input-group">
                                                <span class="input-group-addon"><i class="fa fa-search"></i></span>
                                                <input type="text" st-search="" class="form-control input-sm" placeholder="Search ...">
                                            </div>
                                        </div>
                                    </th>
                                </tr>
                                <tr role="row">
                                    <th class="sorting width_10" st-sort="quotationNo">Quot #</th>
                                    <th class="sorting width_10" st-sort="quotatondt">Quot Date</th>
                                    <th class="sorting width_8" st-sort="quotationType">Quotation Type</th>
                                  <!--   <th class="sorting width_18" st-sort="mloName">Customer</th> -->
                                    <th class="sorting width_12" st-sort="mloCategory">Customer Category</th>
                                  <!--   <th class="sorting width_18" st-sort="payername">Payer</th> -->
                                    <th class="sorting width_5" st-sort="termsofshipment">Shipment</th>
                                    <th class="sorting width_5" st-sort="sector">Service</th>
                                    <th class="sorting width_5" st-sort="sectorcompany">Service Hub</th> 
                                    <th class="sorting width_5" st-sort="vessel">Vessel</th>
                                    <th class="sorting width_5" st-sort="voyage">Voyage</th>      
                                    <th class="sorting width_5" st-sort="pol">POL</th>
                                    <th class="sorting width_5" st-sort="pod">POD</th>
                                    <th class="sorting width_18" st-sort="remarks">Remarks</th>
                                    <th class="sorting width_12" st-sort="validFrom">Valid From</th>
                                    <th class="sorting width_10" st-sort="validTill">Valid To</th>
                                </tr>
                            </thead>
                            <tbody class="dataTables-Main-Body">
                                <tr data-ng-class="$index % 2 == 0 ? 'even' : 'odd'" ng-repeat="objTranslationItem in displayedQuoteList">
                                    <td class="font-bold text-center">
                                        <a x-ui-sref="app.salesmarketing.pricing.quotationview({ quotationNo: objTranslationItem.quotationNo })" 
											   class="text-u-l text-info font-bold">
											    {{objTranslationItem.quotationNo}}
											</a>
                                    </td>
                                    <td class="text-center">{{objTranslationItem.quotatondt}}</td>
                                    <td class="text-center">
                                        <span tooltip="{{objTranslationItem.quotationType}}" class="tool-tip-span">{{objTranslationItem.quotationType}}</span>
                                    </td>
                                  <!--   <td>
                                        <span tooltip="{{objTranslationItem.mloName}}" class="tool-tip-span">{{objTranslationItem.mloName}}</span>
                                    </td> -->
                                    <td class="text-center">
                                        <span tooltip="{{objTranslationItem.mloCategory}}" class="tool-tip-span">{{objTranslationItem.mloCategory}}</span>
                                    </td>
                                   <!--  <td>
                                        <span tooltip="{{objTranslationItem.payername}}" class="tool-tip-span">{{objTranslationItem.payername}}</span>
                                    </td> -->  
                                    <td class="text-center">{{objTranslationItem.termsofshipment}}</td>
                                    <td>
                                        <span tooltip="{{objTranslationItem.sector}}" class="tool-tip-span">{{objTranslationItem.sector}}</span>
                                    </td>
                                    <td>
                                        <span tooltip="{{objTranslationItem.sectorcompany}}" class="tool-tip-span">{{objTranslationItem.sectorcompany}}</span>
                                    </td>
                                    <td>
                                        <span tooltip="{{objTranslationItem.vessel}}" class="tool-tip-span">{{objTranslationItem.vessel}}</span>
                                    </td>
                                    <td>
                                        <span tooltip="{{objTranslationItem.voyage}}" class="tool-tip-span">{{objTranslationItem.voyage}}</span>
                                    </td>  
                                    <td class="text-center">
                                        <span tooltip="{{objTranslationItem.pol}}" class="tool-tip-span">{{objTranslationItem.pol}}</span>
                                    </td>
                                    <td class="text-center">
                                        <span tooltip="{{objTranslationItem.pod}}" class="tool-tip-span">{{objTranslationItem.pod}}</span>
                                    </td>
                                    <td>
                                        <span tooltip="{{objTranslationItem.remarks}}" class="tool-tip-span">{{objTranslationItem.remarks}}</span>
                                    </td>
                                    <td class="text-center">{{objTranslationItem.validFrom}}</td>
                                    <td class="text-center">{{objTranslationItem.validTill}}</td>
                                </tr>
                                <tr ng-if="showQuoteEmptyLabel">
                                    <td colspan="18" class="text-center text-muted padding-10">
                                        No Quotation Records Found for this Customer.
                                    </td>
                                </tr>
                            </tbody>
                            <tfoot>
                                <tr>
                                    <td colspan="18" class="padding-0">
                                        <footer class="panel-footer bg-white b-t-none">
                                            <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
                                        </footer>
                                    </td>
                                </tr>
                            </tfoot>
                        </table>
                    </div>
                </div>
            </div>
        </div>
    </div>
</tab>

<!-- TAB 4: BOOKING LIST FOR SPECIFIC CUSTOMER -->
<tab heading="Booking" active="tabs[4].active" ng-click="fetchBookingList()">
    <div class="panel-body">
        <div class="wrapper-md">
            <div class="panel panel-default panel-default-list" st-table="displayedBookingList" st-safe-src="bookingList">
                <div class="panel-body padding-0">
                    <div class="table-responsive">
                        <table class="table table-striped table-hover dataTable no-footer">
                        <div class="row bg-light padding-10 m-b-md line-dashed b-b">
    <div class="col-sm-12 col-md-12 col-lg-6">
        <div class="form-group margin-bottom-5" ng-if="CustomerMasterEditData.conIdEdit">
            <label class="col-md-4 control-label font-bold">Customer ID:</label>
            <div class="col-md-7">
                <label class="control-label text-left font-normal">{{CustomerMasterData.customerCode}}</label>
            </div>
        </div>
        <div class="form-group margin-bottom-5">
            <label class="col-md-4 control-label font-bold">Customer Name:</label>
            <div class="col-md-7">
                <label class="control-label text-left font-normal text-info">{{CustomerMasterData.customerName}}</label>
            </div>
        </div>
    </div>

    <div class="col-sm-12 col-md-12 col-lg-6">
        <div class="form-group margin-bottom-5">
            <label class="col-md-4 control-label font-bold">Customer Short Name:</label>
            <div class="col-md-7">
                <label class="control-label text-left font-normal">{{CustomerMasterData.customerShortName}}</label>
            </div>
        </div>
        <div class="form-group margin-bottom-5">
            <label class="col-md-4 control-label font-bold">Account Head Code:</label>
            <div class="col-md-7">
                <label class="control-label text-left font-normal">{{CustomerMasterData.acctHead}}</label>
            </div>
        </div>
    </div>
</div>
                    
                    
                    <div class="tab-filter-box m-b-md">
    <div class="row">
        <div class="col-xs-6 col-sm-3 col-md-2">
            <label class="filter-label">From Date</label>
            <bootstrapdatetimepicker property="tabDateFilter.booking.fromDate" id="bookingFromDate"></bootstrapdatetimepicker>
        </div>

        <div class="col-xs-6 col-sm-3 col-md-2">
            <label class="filter-label">To Date</label>
            <bootstrapdatetimepicker property="tabDateFilter.booking.toDate" id="bookingToDate"></bootstrapdatetimepicker>
        </div>

        <div class="col-xs-12 col-sm-6 col-md-4 filter-btn-alignment">
            <button class="btn btn-success custom-btn" type="button" ng-click="applyBookingDateFilter()">
                <i class="fa fa-filter"></i> Apply
            </button>
            <button class="btn btn-default custom-btn-reset" type="button" ng-click="resetBookingDateFilter()">
                <i class="fa fa-refresh"></i> Reset
            </button>
        </div>
    </div>
</div>
                        
                            <thead class="dataTables-Main-Head">
                            <tr>
					            <th colspan="9" class="padding-10 bg-white b-none text-right">
					                <div class="inline-block width_15 text-left">
					                    <div class="input-group">
					                        <span class="input-group-addon"><i class="fa fa-search"></i></span>
					                        <input type="text" st-search="" class="form-control input-sm" placeholder="Search ...">
					                    </div>
					                </div>
					            </th>
					        </tr>       
                                <tr>
                                    <th class="sorting" st-sort="bookingRequestNo">REQ. ID</th>
                                    <th class="sorting" st-sort="bookingDetailId">REQ. DTL ID</th>
                                    <th class="sorting" st-sort="bookReqDt">BOOKING DATE</th>
                                    <th class="sorting" st-sort="vesselId">VESSEL</th>
                                    <th class="sorting" st-sort="voyageNo">VOYAGE</th>
                                    <th class="sorting" st-sort="pol">POL</th>
                                    <th class="sorting" st-sort="pod">POD</th>
                                  <!--   <th class="sorting" st-sort="mloname">CUST</th> -->
                                    <th class="sorting" st-sort="stackCode">STACK</th>
                                </tr>
                            </thead>
                            <tbody class="dataTables-Main-Body">
                                <tr ng-repeat="objItem in displayedBookingList" ng-class="$index % 2 == 0 ? 'even' : 'odd'">
                                  <!--   <td>
                                        <span ng-if="objItem.urIsView == 't'">
                                            <a class="text-u-l text-info font-bold" data-ng-click="viewBookingRequest(objItem.bookingRequestNo)">{{objItem.bookingRequestNo}}</a>
                                        </span>
                                        <span ng-if="objItem.urIsView != 't'">
                                            <a class="text-u-l">{{objItem.bookingRequestNo}}</a>
                                        </span>
                                    </td> --> 
                                    <td class="text-center">
									        <a x-ui-sref="app.salesmarketing.bookingrequest.customerview({ bookingReqId: objItem.bookingRequestNo, mloCode: CustomerMasterData.customerCode })" 
											   class="text-u-l text-info font-bold">
											    {{objItem.bookingRequestNo}}
											</a>
									</td>                                   
                                    <td>{{objItem.bookingDetailId}}</td>
                                    <td>{{objItem.bookReqDt}}</td>
                                    <td>{{objItem.vesselId}}</td>
                                    <td>{{objItem.voyageNo}}</td>
                                    <td>{{objItem.pol}}</td>
                                    <td>{{objItem.pod}}</td>
                                    <!-- <td>{{objItem.mloname}}</td>  -->    
                                    <td>
                                        <span ng-class="{'label label-success': objItem.stackCode == 'VERESK'}">{{objItem.stackCode}}</span>
                                    </td>       
                                </tr>
                                <tr ng-if="showBookingEmptyLabel">
                                    <td colspan="9" class="text-center text-muted padding-10">No Booking Records Found for this Customer</td>
                                </tr>
                            </tbody>
                            <tfoot>
							    <tr>
							        <td colspan="9" class="padding-0">
							            <footer class="panel-footer bg-white b-t-none">
							                <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
							            </footer>
							        </td>
							    </tr>
							</tfoot>
                        </table>
                    </div>
                </div>
            </div>
        </div>
    </div>
</tab>

<!-- TAB 5: INVOICE LIST -->
<tab heading="Invoice" active="tabs[5].active" ng-click="fetchInvoiceList()">
    <div class="panel-body">
        <div class="wrapper-md">
            <div class="panel panel-default panel-default-list" st-table="displayedInvoiceList" st-safe-src="invoiceList" style="overflow-x: auto;">
                <div class="panel-body padding-0 float-left">
                    <div class="table-responsive">
                        <table class="table table-striped table-bordered table-hover dataTable no-footer" width="100%">
                        
                        <div class="row bg-light padding-10 m-b-md line-dashed b-b">
    <div class="col-sm-12 col-md-12 col-lg-6">
        <div class="form-group margin-bottom-5" ng-if="CustomerMasterEditData.conIdEdit">
            <label class="col-md-4 control-label font-bold">Customer ID:</label>
            <div class="col-md-7">
                <label class="control-label text-left font-normal">{{CustomerMasterData.customerCode}}</label>
            </div>
        </div>
        <div class="form-group margin-bottom-5">
            <label class="col-md-4 control-label font-bold">Customer Name:</label>
            <div class="col-md-7">
                <label class="control-label text-left font-normal text-info">{{CustomerMasterData.customerName}}</label>
            </div>
        </div>
    </div>

    <div class="col-sm-12 col-md-12 col-lg-6">
        <div class="form-group margin-bottom-5">
            <label class="col-md-4 control-label font-bold">Customer Short Name:</label>
            <div class="col-md-7">
                <label class="control-label text-left font-normal">{{CustomerMasterData.customerShortName}}</label>
            </div>
        </div>
        <div class="form-group margin-bottom-5">
            <label class="col-md-4 control-label font-bold">Account Head Code:</label>
            <div class="col-md-7">
                <label class="control-label text-left font-normal">{{CustomerMasterData.acctHead}}</label>
            </div>
        </div>
    </div>
</div>


<div class="tab-filter-box m-b-md">
    <div class="row">
        <div class="col-xs-6 col-sm-3 col-md-2">
            <label class="filter-label">From Date</label>
            <bootstrapdatetimepicker property="tabDateFilter.invoice.fromDate" id="invoiceFromDate"></bootstrapdatetimepicker>
        </div>

        <div class="col-xs-6 col-sm-3 col-md-2">
            <label class="filter-label">To Date</label>
            <bootstrapdatetimepicker property="tabDateFilter.invoice.toDate" id="invoiceToDate"></bootstrapdatetimepicker>
        </div>

        <div class="col-xs-12 col-sm-6 col-md-4 filter-btn-alignment">
            <button class="btn btn-success custom-btn" type="button" ng-click="applyInvoiceDateFilter()">
                <i class="fa fa-filter"></i> Apply
            </button>
            <button class="btn btn-default custom-btn-reset" type="button" ng-click="resetInvoiceDateFilter()">
                <i class="fa fa-refresh"></i> Reset
            </button>
        </div>
    </div>
</div>

                            <thead class="dataTables-Main-Head">
                            
                            <tr>
					            <th colspan="16" class="padding-10 bg-white b-none text-right">
					                <div class="inline-block width_15 text-left">
					                    <div class="input-group">
					                        <span class="input-group-addon"><i class="fa fa-search"></i></span>
					                        <input type="text" st-search="" class="form-control input-sm" placeholder="Search ...">
					                    </div>
					                </div>
					            </th>
					        </tr>
                                <tr>
                                    <th class="sorting width_8" st-sort="invoiceNo">Invoice No.</th>
                                    <th class="sorting width_6" st-sort="blno">BL No.</th>
                                    <th class="sorting width_8" st-sort="quotationNo">Quotation</th>
                                    <th class="sorting width_8" st-sort="invoiceDate">Invoice Dt.</th>
                                    <th class="sorting width_10" st-sort="vessel">Vessel</th>
                                    <th class="sorting width_10" st-sort="voyage">Voyage</th>
                                    <th class="sorting width_5" st-sort="pol">POL</th>
                                    <th class="sorting width_5" st-sort="pod">POD</th>
                                    <th class="sorting width_10" st-sort="payerName">Payer</th>
                                    <th class="sorting width_8" st-sort="currency">Currency</th>
                                    <th class="sorting width_8" st-sort="exchangeRate">Ex. Rate</th>
                                    <th class="sorting width_8" st-sort="usdamount">BC Amount (USD)</th>
                                    <th class="sorting width_8" st-sort="total">TC Amount</th>
                                    <th class="sorting width_8" st-sort="amt_aed">AED Amount</th>
                                    <th class="sorting width_8" st-sort="ref_no">Ref. No</th>
                                    <th class="sorting width_8" st-sort="ldShipment">Shipment</th>
                                </tr>
                            </thead>
                            <tbody class="dataTables-Main-Body">
                                <tr ng-repeat="row in displayedInvoiceList" ng-class="$index % 2 == 0 ? 'even' : 'odd'">
                                   <!--  <td class="font-bold">
                                        <a href="#/invoice/singleInvoiceView//{{row.invoiceNo}}" class="text-info text-u-l">{{row.invoiceNo}}</a>
                                    </td> -->
                                    <td class="font-bold">
									    <a x-ui-sref="app.finance.invoice.viewsingleinvoice({ invoiceNo: row.invoiceNo })" 
									       class="text-info text-u-l">
									       {{row.invoiceNo}}
									    </a>
									</td>
                                    <td>{{row.blno}}</td>
                                    <td>{{row.quotationNo}}</td>
                                    <td class="text-center">{{row.invoiceDate}}</td>
                                    <td>{{row.vessel}}</td>
                                    <td>{{row.voyage}}</td>
                                    <td class="text-center">{{row.pol}}</td>
                                    <td class="text-center">{{row.pod}}</td>
                                    <td>{{row.payerName}}</td>
                                    <td class="text-center">{{row.currency}}</td>
                                    <td class="text-right">{{row.exchangeRate}}</td>
                                    <td class="text-right text-success font-bold">{{row.usdamount | number:2}}</td>
                                    <td class="text-right font-bold">{{row.total | number:2}}</td>
                                    <td class="text-right text-danger font-bold">{{row.amt_aed | number:2}}</td>
                                    <td>{{row.ref_no}}</td>
                                    <td>{{row.ldShipment}}</td>
                                    
                                </tr>
                                <tr ng-if="showInvoiceEmptyLabel">
                                    <td colspan="16" class="text-center text-muted padding-10">No Invoice Records Found for this Customer.</td>
                                </tr>
                            </tbody>
                            <tfoot>
							    <tr>
							        <td colspan="16" class="padding-0">
							            <footer class="panel-footer bg-white b-t-none">
							                <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
							            </footer>
							        </td>
							    </tr>
							</tfoot>                        
                        </table>
                    </div>
                </div>
            </div>
        </div>
    </div>
</tab>
 
 
        </tabset>
</div>

