<style>
#checkboxLabel {
	display: block;
}

#radioButton {
	background-color: #f5f5f5;
}

#checkboxDiv {
	min-height: 200px !important;
	overflow-y: scroll;
	overflow-x: hidden;
	max-height: 300px;
}
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb inline-block padding-left-0">
    <li>
     <a>Master</a>
    </li>
    <li>
     <a x-ui-sref="app.master.general">General</a>
    </li>
    <li>
     <a x-ui-sref="app.master.general.companygroup.list">Company Group</a>
    </li>
    <li>
     <a x-ui-sref="">Add</a>
    </li>
   </ol>
  </div>
  <div class="panel-body" ng-init="init()">
   <form class="form-horizontal" name="CompanyDetailsMasterForm" novalidate method="post">
    <div class="row">
     <div class="col-sm-12 col-md-12 col-lg-6">
      <fieldset>
       <input type="hidden" class="form-control input-sm" name="groupid" ng-model="CompanyGroupMasterData.groupid"
        valid-method="submit" message-id="groupid" id="groupid">
       <div class="form-group">
        <label class="col-md-4 control-label">
         Group Name
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="groupname" ng-model="CompanyGroupMasterData.groupname"
          validation="required" friendly-name="Group Name" id="groupname">
        </div>
       </div>
       <label class="col-md-4 control-label">
        COMPANY LIST:
        <span style="color: red;"></span>
       </label>
      </fieldset>
     </div>
     <div class="col-sm-12">
      <br>
      <div class="col-sm-1"></div>
      <div class="col-sm-10" id="checkboxDiv">
       <div class="form-group">
        <div class="form-group">
         <label id="checkboxLabel" ng-repeat="role in companyList" class="col-md-5">
          <input type="checkbox" checklist-model="user" checklist-value="role.companycode">
          {{role.companyname}}
         </label>
         <br>
        </div>
       </div>
      </div>
     </div>
    </div>
    <br>
    <div class="form-actions">
     <br>
     <br>
     <div class="row">
      <div class="col-md-12">
       <button class="btn btn-success" type="button" ng-click="save(CompanyDetailsMasterForm,CompanyGroupMasterData)"
        ng-if="!CompanyGroupMasterData.edit">
        <i class="fa fa-save"></i>
        Save
       </button>
       <!-- <button class="btn btn-primary" type="button"  ng-if="!CompanyGroupMasterData.edit"  ng-click="reset()">
		        					<i class="fa fa-undo"></i>
		        					Reset
	       						</button> -->
       <button class="btn btn-success" type="button" ng-if="CompanyGroupMasterData.edit"
        ng-click="update(CompanyDetailsMasterForm,CompanyGroupMasterData)">
        <i class="fa fa-save"></i>
        Update
       </button>
       <button class="btn btn-info" type="button" ng-if="!CompanyGroupMasterData.edit" ng-click="reset()">
        <i class="fa fa-undo"></i>
        Reset
       </button>
       <button class="btn btn-info" type="button" ng-if="CompanyGroupMasterData.edit" ng-click="reset1()">
        <i class="fa fa-undo"></i>
        Reset
       </button>
       <button class="btn btn-danger" type="reset" ng-click="cancel()">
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