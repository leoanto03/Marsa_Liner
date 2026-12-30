<div class="panel-body">
 <form novalidate name="insformLOH" method="POST" class="form-horizontal">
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
      Daily Amount
     </label>
     <div class="col-md-6">
      <input type="text" class="form-control input-sm text-right"  id="dailyAmount" name="dailyAmount"
       ng-model="insuranceMasterBean.insuranceTypeLOHBean.dailyAmount" validation="required" friendly-name="Daily Amount"
      ng-pattern-restrict="^\d+(?:\.\d{0,5})?$"
       data-ng-change="calculateLOHSumValue(insuranceMasterBean.insuranceTypeLOHBean)" >
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">
      No of Days
     </label>
     <div class="col-md-6">
      <input type="text" class="form-control input-sm text-right" friendly-name="No of Days" name="noOfDays" id="noOfDays"
       ng-model="insuranceMasterBean.insuranceTypeLOHBean.noOfDays" validation="integer|required"
       ng-pattern-restrict="{{numExp}}"
       data-ng-change="calculateLOHSumValue(insuranceMasterBean.insuranceTypeLOHBean)" ">
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">
      Rate
     </label>
     <div class="col-md-6">
      <input type="text" class="form-control input-sm text-right" friendly-name="Rate" name="rateL" id="rateL"
       ng-model="insuranceMasterBean.insuranceTypeLOHBean.rate" validation="required" 
       ng-pattern-restrict="^\d+(?:\.\d{0,5})?$"
       data-ng-change="calculateLOHSumValue(insuranceMasterBean.insuranceTypeLOHBean)" ">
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
     <label class="col-md-6 control-label"> Sum</label>
     <div class="col-md-6">
      <input type="text" class="form-control input-sm text-right" friendly-name="Sum" name="Sum"
        ng-model="insuranceMasterBean.insuranceTypeLOHBean.sum" readonly>
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">Premium</label>
     <div class="col-md-6">
      <input type="text" class="form-control input-sm text-right" friendly-name="Premium" name="Premium"
       ng-model="insuranceMasterBean.insuranceTypeLOHBean.premium" readonly>
     </div>
    </div>
   </div>
  </div>
  <div class="form-actions">
   <div class="row">
    <div class="col-md-12">
     <button class="btn btn-success" ng-click=saveLOH(insuranceMasterBean,insformLOH) type="submit">
      <i class="fa fa-save"></i>
      Save
     </button>
    </div>
   </div>
  </div>
 </form>
</div>