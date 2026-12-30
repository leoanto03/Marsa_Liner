<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <form class="form-horizontal" name="activityMasterForm" novalidate >
    <div class="row">
      <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group" ng-if="activityMaster.edit">
        <label class="col-md-6 control-label">
         Activity Code
         
        </label>
        <label class="col-md-6 control-label">{{activityMaster.activityCode}}</label>
        <input type="hidden" ng-model="activityMaster.activityCode"  name="acitivityCode" /> 
       </div>
   
        <!-- <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6">Activity Short Code<span style="color: red;">*</span></label>
        <div class="col-md-6 inputGroupContainer">
		<input type="text" class="form-control input-sm  text-left" ng-model="activityMaster.activityShortCode" maxlength="20" name="activityShortCode" 
		 validation="required" friendly-name="Activity Short Code"  />        </div>
       </div> -->
       <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6">Direct Billing Misc Activity Name<span style="color: red;">*</span></label>
        <div class="col-md-6 inputGroupContainer">
           		<input type="text" class="form-control input-sm  text-left" ng-model="activityMaster.activityName" maxlength="20" name="activityName" 
           		validation="required" friendly-name="Activity Name" />        </div>

        </div>
        
        <!-- <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">Active</label>
        <div class="col-md-6">
         <div class="checkbox">
          <label class="i-checks">
           <input type="checkbox" class="checkbox style-0" checked="checked" name="activityFlag" ng-true-value = "'Y'" ng-false-value = "'N'" ng-model="activityMaster.activityFlag">
           <i></i>
          </label>
         </div>
        </div>
       </div> -->
       
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       
        <!-- <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">Active</label>
        <div class="col-md-6">
         <div class="checkbox">
          <label class="i-checks">
           <input type="checkbox" class="checkbox style-0" checked="checked" name="activityFlag" ng-true-value = "'Y'" ng-false-value = "'N'" ng-model="activityMaster.activityFlag">
           <i></i>
          </label>
         </div>
        </div>
       </div> -->
       
      <!-- <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">Applicable For</label>
        <div class="col-md-6">
         <selectivity  list="applicablefor" property="activityMaster.applicablefor" id="applicablefor" name="applicablefor"
         validation="required" friendly-name="Applicable for"  ng-model="activityMaster.applicablefor" form-name = "activityMasterForm"></selectivity>
        </div>
       </div> -->
       
      </fieldset>
     </div>
    </div>
    <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
       <button ng-model="add" class="btn btn-success" type="button" class="btn btn-success" ng-if="!activityMaster.edit" ng-click="onSubmit(activityMasterForm,activityMaster)">
        <i class="fa fa-save"></i>
        Save
       </button>
       <button ng-model="add" class="btn btn-success" type="button" class="btn btn-success" ng-if="activityMaster.edit" ng-click="update(activityMasterForm,activityMaster)">
        <i class="fa fa-save"></i>
        Update
       </button>
       
           <button class="btn btn-info" type="button"  ng-if="!activityMaster.isEdit" ng-click="reset()">
               <i class="fa fa-undo"></i>
               Reset
              </button>
              <button class="btn btn-primary" type="button"  ng-if="activityMaster.isEdit" ng-click="reset1()">
               <i class="fa fa-undo"></i>
               Reset
              </button>
       

       <button class="btn btn-danger" type="reset" class="btn btn-success" ng-if="!activityMaster.isEdit"  ng-click="cancel()">
        <i class="fa fa-close"></i>
        Cancel
       </button>
        <button class="btn btn-danger" type="reset" class="btn btn-success" ng-if="activityMaster.isEdit"  ng-click="cancel1()">
        <i class="fa fa-close"></i>
        Cancel
       </button>
      </div>
     </div>
    </div>
   </form>
  </div>
 </div>
</div>