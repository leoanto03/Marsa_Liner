<div class="panel-body">
 <form novalidate name="insformClassTwo" method="POST" class="form-horizontal">
  <div class="row   book-widget-row">
   <div class="col-md-6">
    
    <div class="form-group">
     <label class="col-md-6 control-label">Built</label>
     <div class="col-md-6">
       <input type="text" class="form-control input-sm text-right" friendly-name="Built" name="Built"
       ng-model="built" readonly>
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">DWT</label>
     <div class="col-md-6">
    <input type="text" class="form-control input-sm text-right" friendly-name="DWT" name="DWT"
       ng-model="draft" readonly>
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">
      Daily Running Cost
     </label>
     <div class="col-md-6">
      <input type="text" class="form-control input-sm text-right"  name="dailyAmountTwo" id="dailyAmountTwo"
       ng-model="insuranceMasterBean.insuranceTypeClassTWOBean.dailyAmount" validation="required" friendly-name="Daily Running Cost"
       ng-pattern-restrict="^\d+(?:\.\d{0,5})?$"
       data-ng-change="calculateClassOTPremiumValue(insuranceMasterBean.insuranceTypeClassTWOBean)" >
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">
      Rate
     </label>
     <div class="col-md-6">
      <input type="text" class="form-control input-sm text-right"  name="rateTwo" id="rateTwo"
       ng-model="insuranceMasterBean.insuranceTypeClassTWOBean.rate" validation="required"
       ng-pattern-restrict="^\d+(?:\.\d{0,5})?$" friendly-name="Rate"
       data-ng-change="calculateClassOTPremiumValue(insuranceMasterBean.insuranceTypeClassTWOBean)" ">
     </div>
    </div>
   </div>
   <!-- end !st Div -->
   <div class="col-md-6">
    
    <div class="form-group">
     <label class="col-md-6 control-label">GT</label>
     <div class="col-md-6">
     <input type="text" class="form-control input-sm text-right" friendly-name="Gt" name="GT"
       ng-model="grt" readonly>
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">Class</label>
     <div class="col-md-6">
      <input type="text" class="form-control input-sm text-right" friendly-name="Class" name="Class"
       ng-model="class" readonly>
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">Annual Premium</label>
     <div class="col-md-6">
      <input type="text" class="form-control input-sm text-right" friendly-name="Premium" name="Premium"
       ng-model="insuranceMasterBean.insuranceTypeClassTWOBean.premium" readonly>
     </div>
    </div>
   </div>
  </div>
  <div class="form-actions">
   <div class="row">
    <div class="col-md-12">
     <button class="btn btn-success" ng-click=saveClassTwo(insuranceMasterBean,insformClassTwo) type="submit">
      <i class="fa fa-save"></i>
      Save
     </button>
    </div>
   </div>
  </div>
 </form>
</div>