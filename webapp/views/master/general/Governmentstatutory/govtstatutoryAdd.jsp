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
     <a x-ui-sref="app.master.general.govtstatutory">Govrenment & Other Statutory</a>
    </li>
    <li>
     <a x-ui-sref="app.master.general.govtstatutoryAdd">Add</a>
    </li>
   </ol>
  </div>
  <div class="wrapper-md">
   <div class="panel panel-default">
    <div class="panel-heading font-bold">Govrenment & Other Statutory Add</div>
    <div class="panel-body">
     <form class="form-horizontal" name="govtstatutoryAddForm" role="form"  novalidate method="post" >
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
           <input type="text" class="text-left form-control input-sm" ng-model="govtstatutoryData.name"  name="name" required>
          </div>
         </div>
         <div class="form-group">
          <label class="col-md-4 control-label">
           Department Name
           <span style="color: red;">*</span>
          </label>
          <label class="col-md-1 control-label"> </label>
          <div class="col-md-5">
           <select class="form-control input-sm" name="deptName" ng-model="govtstatutoryData.deptName" ng-options="d.gsdId  as d.gsdName for d in departmentList" required>
              <option value="">--Select--</option>
             </select>
          </div>
         </div>
         
         <div class="form-group">
          <label class="col-md-4 control-label">
           Designation
           <span style="color: red;">*</span>
          </label>
          <label class="col-md-1 control-label"> </label>
          <div class="col-md-5">
           <input type="text" class="text-left form-control input-sm" ng-model="govtstatutoryData.designation"  name="designation" required>
          </div>
         </div>
        <div class="form-group">
          <label class="col-md-4 control-label">
           Country Name
           <span style="color: red;">*</span>
          </label>
          <label class="col-md-1 control-label"> </label>
          <div class="col-md-5">
           <select class="form-control input-sm" name="countryName" ng-model="govtstatutoryData.countryName" ng-options="d.gscId  as d.gscName for d in countryList" required>
              <option value="">--Select--</option>
             </select>
          </div>
         </div>
         <div class="form-group">
          <label class="col-md-4 control-label">
           Nature
           <span style="color: red;">*</span>
          </label>
          <label class="col-md-1 control-label"> </label>
          <div class="col-md-5">
           <select class="form-control input-sm" name="nature" ng-model="govtstatutoryData.nature" ng-options="d.gsnId  as d.gsnName for d in natureList" required>
              <option value="">--Select--</option>
             </select>
          </div>
         </div>
        </fieldset>
       </div>
      </div>
      <div class="form-actions">
       <div class="row">
        <div class="col-md-12">
         <button class="btn btn-success" type="button" ng-if="!govtstatutoryValidateData.isEdit" ng-submit="save(govtstatutoryAddForm, govtstatutoryData, govtstatutoryValidateData)">
          <i class="fa fa-save"></i>
          Save
         </button>
       <button class="btn btn-success"
            ng-if="govtstatutoryValidateData.isEdit" type="button" ng-submit="update(govtstatutoryAddForm, govtstatutoryData, govtstatutoryValidateData)">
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
