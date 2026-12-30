<div class="panel-body">
 <form novalidate name="insformClassOT" method="POST" class="form-horizontal">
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
      <input type="text" class="form-control input-sm text-right"  name="dailyAmountOT"
       ng-model="insuranceMasterBean.insuranceTypeClassOTBean.dailyAmount" validation="required" friendly-name="Daily Running Cost"
       ng-pattern-restrict="^\d+(?:\.\d{0,5})?$"
       data-ng-change="calculateClassOTPremiumValue(insuranceMasterBean.insuranceTypeClassOTBean)" >
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">
      Rate
     </label>
     <div class="col-md-6">
      <input type="text" class="form-control input-sm text-right"  name="rateOT" id="rateOT"
       ng-model="insuranceMasterBean.insuranceTypeClassOTBean.rate" validation="required"
       ng-pattern-restrict="^\d+(?:\.\d{0,5})?$" friendly-name="Rate"
       data-ng-change="calculateClassOTPremiumValue(insuranceMasterBean.insuranceTypeClassOTBean)" ">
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
       ng-model="insuranceMasterBean.insuranceTypeClassOTBean.premium" readonly>
     </div>
    </div>
   </div>
  </div>
  <div class="form-actions">
   <div class="row">
    <div class="col-md-12">
     <button class="btn btn-success" ng-click=saveClassOT(insuranceMasterBean,insformClassOT) type="submit">
      <i class="fa fa-save"></i>
      Save
     </button>
    </div>
   </div>
  </div>
 </form>
</div>