<div class="row">
 <div class=" col-lg-6">
  <div class="form-group">
   <label class="col-md-4 control-label">
    Vessel Name 
    <span style="color: red;">*</span>
   </label>
   <div class="col-md-4">
    <input type="text" class="form-control input-sm" name="period" ng-model="vesselRequestobj.vesselName" friendly-name="Period"
     validation="required" ng-readonly="approved">
   </div>
  </div>
  <div class="form-group">
   <label class="col-md-4 control-label">
    Period 
    <span style="color: red;">*</span>
   </label>
   <div class="col-md-4">
    <input type="text" class="form-control input-sm" name="period" ng-model="vesselRequestobj.periodApproved" friendly-name="Period"
     validation="required" ng-readonly="approved">
   </div>
  </div>
  <div class="form-group">
   <label class="col-md-4 control-label">
    Hire Rate
    <span style="color: red;">*</span>
   </label>
   <div class="col-md-4">
    <input type="text" class="form-control input-sm text-right" name="hireRate" friendly-name="Hire Rate"
     ng-model="vesselRequestobj.hireRateApproved" validation="required" ng-readonly="approved">
   </div>
  </div>
  <div class="form-group">
   <label class="col-md-4 control-label">
    Delivery Port
    <span style="color: red;">*</span>
   </label>
   <div class="col-md-4">
    <input type="text" class="form-control input-sm" name="deliveryPort" name="Delivery Port" friendly-name="Delivery Port"
     ng-model="vesselRequestobj.deliveryPortApproved" validation="required" ng-readonly="approved">
   </div>
  </div>
  <div class="form-group">
   <label class="col-md-4 control-label">Remarks</label>
   <div class="col-md-4">
    <textarea type="text" class="form-control input-sm" rows="3" cols="12" name="remarks" friendly-name="Remarks"
     ng-model="vesselRequestobj.remarksApproved" style="resize: none" ng-readonly="approved"></textarea>
   </div>
  </div>
 </div>
 <div class=" col-lg-6">
  <div class="form-group">
   <label class="col-md-4 control-label">
    Nominal Teus
    <span style="color: red;">*</span>
   </label>
   <div class="col-md-4">
    <input type="text" class="form-control input-sm text-right" name="NominalTues" friendly-name="Nominal Tues"
     ng-model="vesselRequestobj.nominalTuesApproved" validation="integer|required" ng-readonly="approved">
   </div>
  </div>
  <div class="form-group">
   <label class="col-md-4 control-label">
    Effective Teus
    <span style="color: red;">*</span>
   </label>
   <div class="col-md-4">
    <input type="text" class="form-control input-sm text-right" name="EffectiveTues" friendly-name="Effective Tues"
     ng-model="vesselRequestobj.effectiveTuesApproved" validation="integer|required" ng-readonly="approved">
   </div>
  </div>
  <div class="form-group">
   <label class="col-md-4 control-label">
    Re Delivery Port
    <span style="color: red;">*</span>
   </label>
   <div class="col-md-4">
    <input type="text" class="form-control input-sm" name="ReDeliveryPort" friendly-name="Re Delivery Port"
     ng-model="vesselRequestobj.reDeliveryPortApproved" validation="required" ng-readonly="approved">
   </div>
  </div>
  <div class="form-group">
   <label class="col-md-4 control-label">
    LAYCAN
    <span style="color: red;">*</span>
   </label>
   <div class="col-md-4">
    <input type="text" class="form-control input-sm" name="LAYCAN" friendly-name="LAYCAN" ng-model="vesselRequestobj.layCanApproved"
     validation="required" ng-readonly="approved">
   </div>
  </div>
 </div>
</div>