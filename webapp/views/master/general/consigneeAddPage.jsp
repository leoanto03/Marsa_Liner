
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
     <a x-ui-sref="app.master.general.consignee">Consignee</a>
    </li>
    <li>
     <a x-ui-sref="app.master.general.countryAdd">Add</a>
    </li>
   </ol>
  </div>
  <div class="panel panel-default">
   <div class="panel-body">
    <form class="form-horizontal" name="consigneeAddForm" role="form" novalidate method="post">
     <div class="row">
      <div class="col-sm-12 col-md-12 col-lg-6 col-lg-offset-3">
       <fieldset>
        <div class="form-group " ng-if="consigneeValidateData.conIdEdit">
         <label class="col-md-4 control-label">
          Consignee ID
          <span style="color: red;"></span>
         </label>
         <label class="col-md-1 control-label" ng-if="consigneeValidateData.isEdit">{{consigneeData.conId}}</label>
         <div class="col-md-5">
          <input type="text" class="form-control input-sm" name="conId" ng-model="consigneeData.conId"
           ng-if="!consigneeValidateData.isEdit">
         </div>
        </div>
        <div class="form-group">
         <label class="col-md-4 control-label">
          Consignee Name
          <span style="color: red;"> *</span>
         </label>
         <label class="col-md-1 control-label" ng-if="consigneeData.isEdit"> {{consigneeData.conName}}</label>
         <div class="col-md-5">
         <!--  <input type="text" class="form-control input-sm" name="conName" ng-model="consigneeData.conName"
           ng-if="!consigneeData.isEdit" validation="required" friendly-name="Consignee Name"> -->
           
           <input type="text" class="form-control input-sm" id="txtAcctHeadName" name="Consignee Name"  
			ng-model="consigneeData.conName"  	ng-if="!consigneeData.isEdit" 
				validation="required" friendly-name="Consignee Name" form-name="consigneeAddForm"
				typeahead="ac.conName as ac.conName for ac in consigneeTypeHeadList| filter:$viewValue |limitTo:10"  
				typeahead-min-length='1' typeahead-input-formatter="fetchSelectedConsigneeName($model,consigneeData)"/>
         </div>
        </div>
        <div class="form-group">
         <label class="col-md-4 control-label">
          Consignee Detail
          <span style="color: red;"> *</span>
          <span style="color: red;"></span>
         </label>
         <div class="col-md-5  control-label">
          <textarea rows="5" cols="35" name="consigneedetail" class="form-control input-sm resize-none"
           ng-model="consigneeData.consigneedetail" validation="required" friendly-name="Consignee Detail"></textarea>
         </div>
        </div>
        <div class="form-group">
         <label class="col-md-4 control-label">
          Active
         </label>
         <div class="col-md-5">
          <div class="checkbox">
                    <label class="i-checks"> <input type="checkbox"
           class="checkbox style-0" checked="checked"
           ng-true-value="'Y'" 
           ng-false-value="'N'" name="isActive"
           ng-model="consigneeData.isActive"
         > <i></i>
          </label>
      <!--      <label class="i-checks">
            <input type="checkbox" id="isActive" class="checkbox style-0" name="isActive"
             ng-model="consigneeData.isActive">
            <i></i>
           </label> -->
          </div>
         </div>
        </div>
       </fieldset>
      </div>
     </div>
     <div class="form-actions">
      <div class="row">
       <div class="col-md-12">
        <button class="btn btn-success" type="button" ng-if="!consigneeValidateData.isEdit"
         ng-click="save(consigneeAddForm,consigneeData,consigneeValidateData)">
         <i class="fa fa-save"></i>
         Save
        </button>
        <button class="btn btn-success"  type="button" ng-if="consigneeValidateData.isEdit"
         ng-click="update(consigneeAddForm,consigneeData,consigneeValidateData)">
         <i class="fa fa-save"></i>
         Update
        </button>
            <button class="btn btn-info" type="button" ng-click="reset()">
               <i class="fa fa-undo"></i>
               Reset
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
