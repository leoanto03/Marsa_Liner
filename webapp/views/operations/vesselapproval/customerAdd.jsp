<style type="text/css">
 
.textareath {
	resize: vertical;
	max-height: 124px;
}

.ngdialog-content {
	width: 80% !important;
	bottom: 60px !important;
	margin: 2 auto !important;
}
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <%@include file="/views/layout/panel-header-form.jsp"%>
 </div>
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
         typeahead-min-length='1' typeahead-input-formatter="fetchSelectedCustomerName($model,CustomerMasterData)" maxlength="100"/>
       </div>
      </div>
      <div class="form-group">
       <label class="control-label col-md-4">
        Address
        <span style="color: red;">*</span>
            
       </label>
       <div class="col-md-5">
        <textarea data-ng-model="CustomerMasterData.address" id="address" name="Address" class="form-control custom-scroll width_100 textareath" rows="2"
         maxlength="200" friendly-name="Address" validation="required" maxlength="200">
			            </textarea>
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label">
        Area
        <span style="color: red;">*</span>
       </label>
       <div class="col-md-5">
        <input type="text" class="form-control input-sm" id="area" name="area" ng-model="CustomerMasterData.area" friendly-name="Area" maxlength="50" validation="required">
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label">
        Country Name
        <span style="color: red;">*</span>
       </label>
       <div class="col-md-5">
        <selectivity list="countryList" data-ng-model="CustomerMasterData.countryName" property="CustomerMasterData.countryName" id="countryName"
         object="countryName" name="countryName" validation="required" friendly-name="Country Name" form-name="CustomerMasterForm"></selectivity>
       </div>
      </div>
       
      <div class="form-group">
       <label class="col-md-4 control-label"> Email </label>
       <div class="col-md-5">
        <input type="text" class="form-control input-sm" name="Email" ng-model="CustomerMasterData.email" id="email" maxlength="500">
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label">
        Currency
        <span style="color: red;">*</span>
       </label>
       <div class="col-md-5">
        <selectivity list="currencyList" ng-model="CustomerMasterData.currency" property="CustomerMasterData.currency" id="currency" object="currency"
         name="currency" validation="required" friendly-name="Currency Name" form-name="CustomerMasterForm"></selectivity>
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
         id="txtCustomerShortName" validator="required" valid-method="submit" maxlength="50"
         typeahead="r.id as r.id for r in customerShortNameList| filter:$viewValue |limitTo:10 | concatCustomerShortName:$viewValue" typeahead-min-length='1' />
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label">
        Address1
        <span style="color: red;">*</span>
       </label>
       <div class="col-md-5">
        <textarea data-ng-model="CustomerMasterData.address1" id="address1" name="Address1" class="custom-scroll width_100 textareath" rows="2"
         friendly-name="Address1" maxlength="200" validation="required">
	            </textarea>
       </div>
      </div>
 
      <div class="form-group">
       <label class="col-md-4 control-label">Tel Office No </label>
       <div class="col-md-5">
        <input type="text" class="form-control input-sm" name="Tel Office No" ng-model="CustomerMasterData.telOfficeNum" id="telOfficeNum" maxlength="40">
       </div>
      </div>
      
      
      <div class="form-group">
       <label class="col-md-4 control-label">Exchange Rate </label>
       <div class="col-md-5">
        <input type="text" class="form-control input-sm text-right" name="Exchange Rate" ng-pattern-restrict="^\d+(?:\.\d{0,3})?$" ng-model="CustomerMasterData.exchangeRate" id="exchangeRate">
       </div>
      </div>
      
      
        <div class="form-group">
       <label class="col-md-4 control-label">Active </label>
       <div class="col-md-5">
        <div class="checkbox">
         <label class="i-checks">
          <input type="checkbox" class="checkbox style-0" name="active" ng-model="CustomerMasterData.active" ng-true-value="'Y'" ng-false-value="'N'">
          <i></i>
         </label>
        </div>
       </div>
      </div>
      
         
      <div class="form-group">
       <label class="col-md-4 control-label">Is Charter ? </label>
       <div class="col-md-5">
        <div class="radio radio-inline" style="padding-left: 0px;">
         <label class="i-checks">
          <input type="radio" class="radiobox style-0" name="isCharter" ng_model="CustomerMasterData.isCharter" value="Y" checked="checked"  name="gear">
          <i></i>
          Yes
         </label>
        </div>
        <div class="radio  radio-inline">
         <label class="i-checks">
          <input type="radio" class="radiobox style-0" name="isCharter" ng_model="CustomerMasterData.isCharter" value="N"  >
          <i></i>
          No
         </label>
        </div>
       </div>
      </div>
      
     </fieldset>
    </div>
   </div>
    
   <div class="form-actions">
    <div class="row">
     <div class="col-md-12">
     
      <button class="btn btn-success"   ng-click=saveData(CustomerMasterForm,CustomerMasterData,displayedCollection)
       type="button">
       <i class="fa fa-save"></i>
       Save  
      </button>
     
      <button class="btn btn-danger" type="reset" class="btn btn-success" ng-click="cancel()">
       <i class="fa fa-close"></i>
       Close
      </button>
     </div>
    </div>
   </div>
  </form>
 
 </div>
</div>
 
