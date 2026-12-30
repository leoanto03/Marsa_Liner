<style type="text/css">
/* .panel-body {
 padding-left: 0px;
 padding-right: 0px;
} */
.property-head-code {
	font-size: 14px;
}

.property-head-name {
	font-size: 9px;
}
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <form class="form-horizontal" name="userMasterForm" role="form" novalidate method="post">
    <div class="row">
     <div class="col-md-4">
      <fieldset>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Designation
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-8">
         <!-- <select ng-model="designation" class="text-uppercase form-control input-sm" ng-change="getDesignationPermissions()" validation="required"
          friendly-name="Designation Name"
          ng-options="objDesignation as objDesignation.designationName +''+objDesignation.designationDesc for objDesignation in designationList"
          name="designation"></select> -->
          <selectivity list="designationList"  property="designation.designationCode"></selectivity> 
          
        </div>
       </div>
      </fieldset>
     </div>
     <div class="col-md-4">
      <fieldset>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Module
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-8">
        
        <!--  <select ng-model="module" class="form-control input-sm" name="module" ng-change="getDesignationPermissions()" validation="required"
          friendly-name="Module" ng-options="objModule as objModule.moduleName for objModule in moduleList"></select> -->
         <selectivity list="moduleList"  property="module.moduleCode"></selectivity>
          
        </div>
       </div>
      </fieldset>
     </div>
     <div class="col-md-4">
      <fieldset>
       <div class="form-group text-center">
        <button class="btn btn-success" type="submit" ng-click="saveDesignationPermissions(userMasterForm)">
         <i class="fa fa-save"></i>
         Save
        </button>
        <button class="btn btn-success" type="submit" ng-click="getDesignationPermissions()">
         <i class="fa fa-refresh"></i>
         Refresh
        </button>
       </div>
      </fieldset>
     </div>
    </div>
    <div class="table-responsive " ng-show="formList.length > 0">
     <table class="table table-striped  b table-bordered table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
       <tr>
        <th class="text-center">Form Name</th>
        <th class="text-center">#</th>
        <th class="text-center" ng-repeat="objProperty in propertyList">
         <small class="property-head-name">{{objProperty.propertyName}}</small>
         <small class="property-head-code">{{objProperty.propertyCode}}</small>
        </th>
       </tr>
       <tr>
        <th class="text-center"></th>
        <th class="text-center">
         <input type="checkbox" ng-change="changePropertyAll()" ng-model="propertyAll">
        </th>
        <th class="text-center" ng-repeat="objProperty in propertyList">
         <input type="checkbox" ng-change="changePropertyMod(objProperty.enabled,$index)" ng-model="objProperty.enabled">
        </th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">
       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objFormMasterBean in formList">
        <td class="width_15">{{objFormMasterBean.formName}}</td>
        <td class="text-center" ng-hide="objFormMasterBean.parentForm">
         <input type="checkbox" ng-change="changePropertyRow(objFormMasterBean,objFormMasterBean.propertyRow)" ng-model="objFormMasterBean.propertyRow">
        </td>
        <td class="text-center" ng-repeat="objFormProperty in objFormMasterBean.lFormPropertyBean">
         <input type="checkbox" ng-model="objFormProperty.enabled" ng-show="objFormProperty.available==1">
        </td>
       </tr>
      </tbody>
     </table>
    </div>
   </form>
  </div>
 </div>
</div>