<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <form class="form-horizontal" name="BunkerTypeForm" ng-submit="save(BunkerTypeForm,BunkerTypeData,BunkerTypeDataValidateData)" novalidate>
    <div class="row">
     <div class="col-sm-12 col-md-12 col-lg-6 col-lg-offset-3">
      <fieldset>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Bunker Type Name
         <span style="color: red;"> *</span>
        </label>
        <div class="col-md-4" ng-class="{'show-error':BunkerTypeForm.bunkerType.$error.required && submitted }">
         <input type="text" class="form-control input-sm" name="bunkerDescription" ng-model="BunkerTypeData.bunkerDescription" required>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Active
         <span style="color: red;"> *</span>
        </label>
        <div class="col-md-6">
         <div class="checkbox">
          <label class="i-checks">
           <input type="checkbox" class="checkbox style-0" name="activeFlag" ng-model="BunkerTypeData.activeFlag" ng-true-value="'Y'" ng-false-value="'N'">
           <i></i>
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
       <button class="btn btn-success" ng-if="!BunkerTypeDataValidateData.isEdit" type="submit">
        <i class="fa fa-save"></i>
        Save
       </button>
       <button class="btn btn-success" ng-if="BunkerTypeDataValidateData.isEdit" type="submit">
        <i class="fa fa-save"></i>
        Update
       </button>
       <button class="btn btn-info" type="button" ng-click="reset()">
        <i class="fa fa-undo"></i>
        Reset
       </button>
       <button class="btn btn-danger" ng-click="cancelb()" type="button">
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