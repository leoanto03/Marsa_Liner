<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb inline-block padding-left-10">
    <li>
     <a>Master</a>
    </li>
    <li>
     <a>General</a>
    </li>
    <li>
     <a x-ui-sref="app.master.general.formmaster">Form Master</a>
    </li>
    <li>
     <a x-ui-sref="app.master.general.formmasterAdd">Add</a>
    </li>
   </ol>
  </div>
  <div class="wrapper-md">
   <div class="panel panel-default">
    <div class="panel-heading font-bold">Form Master</div>
    <div class="panel-body">
     <form class="form-horizontal" name="formmasterAddForm" role="form" ng-submit="save(formmasterAddForm, formmasterData, formmasterValidateData)">
      <div class="row">
       <div class="col-sm-12 col-md-12 col-lg-6 col-lg-offset-3">
        <fieldset>
        <div class="form-group">
          <label class="col-md-4 control-label">
           Name
           <span style="color: red;">*</span>
          </label>
          <label class="col-md-1 control-label"> </label>
          <div class="col-md-5">
           <input type="text" class="text-left form-control input-sm" ng-model="formmasterData.formName"  name="formName" validator="required"
           valid-method="submit" message-id="formName" id="formName">
          </div>
         </div>
         <div class="form-group">
          <label class="col-md-4 control-label">
           Department Name
           <span style="color: red;">*</span>
          </label>
          <label class="col-md-1 control-label"> </label>
          <div class="col-md-5">
           <select class="form-control input-sm" name="formCtry" ng-model="formmaster.formCtry" ng-options="d.gsdId  as d.gsdName for d in departmentList" >
              <option value="">--Select--</option>
             </select>
          </div>
         </div>
        <div class="form-group">
          <label class="col-md-4 control-label">
           Form SubLink Name
           <span style="color: red;">*</span>
          </label>
          <label class="col-md-1 control-label"> </label>
          <div class="col-md-5">
           <input type="text" class="text-left form-control input-sm" ng-model="formmasterData.formSublName"  name="formSublName" >
          </div>
         </div>
          <div class="form-group">
          <label class="col-md-4 control-label">
           Second Level Link Name
          </label>
          <label class="col-md-1 control-label"> </label>
          <div class="col-md-5">
           <input type="text" class="text-left form-control input-sm" ng-model="formmasterData.secondLevlName"  name="secondLevlName">
          </div>
         </div>
          <div class="form-group">
          <label class="col-md-4 control-label">
           Third Level Link Name
          </label>
          <label class="col-md-1 control-label"> </label>
          <div class="col-md-5">
           <input type="text" class="text-left form-control input-sm" ng-model="formmasterData.thirdLevlName"  name="thirdLevlName">
          </div>
         </div>
          <div class="form-group">
          <label class="col-md-4 control-label">
           File Name
          </label>
          <label class="col-md-1 control-label"> </label>
          <div class="col-md-5">
           <input type="text" class="text-left form-control input-sm" ng-model="formmasterData.fileName"  name="fileName">
          </div>
         </div>
         <div class="form-group">
          <label class="col-md-4 control-label">
           Operation
          </label>
          <label class="col-md-1 control-label"> </label>
          <div class="col-md-5">
          <div class="checkbox">
 <label>
          <input type="checkbox" class="checkbox style-0" checked="checked" name="operationAdd" ng-model="formmasterData.operationAdd">
           <span>Add</span>
          </label>
<label>
          <input type="checkbox" class="checkbox style-0" checked="checked" name="operationModify" ng-model="formmasterData.operationModify">
           <span>Modify</span>
          </label>
          <label>
          <input type="checkbox" class="checkbox style-0" checked="checked" name="operationDelete" ng-model="formmasterData.operationDelete">
           <span>Delete</span>
          </label>
          <label>
          <input type="checkbox" class="checkbox style-0" checked="checked" name="operationView" ng-model="formmasterData.operationView">
           <span>View</span>
          </label>
          <label>
          <input type="checkbox" class="checkbox style-0" checked="checked" name="operationApprove" ng-model="formmasterData.operationApprove">
           <span>Approve</span>
          </label>
          <label>
          <input type="checkbox" class="checkbox style-0" checked="checked" name="operationSearch" ng-model="formmasterData.operationSearch">
           <span>Search</span>
          </label>
          </div>
         </div>
         </div>
         <div class="form-group">
          <label class="col-md-4 control-label">
           Remarks
          </label>
          <label class="col-md-1 control-label"> </label>
          <div class="col-md-5">
           <textarea rows="2" cols="35" name="remarks"
              ng-model="formmasterData.remarks"></textarea>
          </div>
         </div>
        </fieldset>
       </div>
      </div>
      <div class="form-actions">
       <div class="row">
        <div class="col-md-12">
         <button class="btn btn-success"  ng-if="!formmasterValidateData.isEdit" type="submit">
          <i class="fa fa-save"></i>
          Save
         </button>
       <button class="btn btn-success"
            ng-if="formmasterValidateData.isEdit" type="submit">
            <i class="fa fa-save"></i> Update
           </button>
         <button class="btn btn-danger" ng-click="cancel()" type="button">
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
 </div>
</div>
