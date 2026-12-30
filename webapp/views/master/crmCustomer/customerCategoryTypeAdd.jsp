<div class="breadcrumb-wrapper ng-scope">
 <div class="panel panel-default panel-default-form">
  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb inline-block padding-left-0">
    <li>
     <a x-ui-sref="app.master">Master</a>
    </li>
    <li>
     <a x-ui-sref="app.master.customerType">Customer Type</a>
    </li>
    <li>
     <a x-ui-sref="app.master.customerType.customerCategory">Add</a>
    </li>
    <li>
     <a>Add</a>
    </li>
   </ol>
  </div>
  <div class="panel-body">
   <form class="form-horizontal" name="CompanyDetailsMasterForm" novalidate method="post">
    <div class="row">
     <div class="col-sm-12 col-md-12 col-lg-6">
      <fieldset>
       <div class="form-group" ng-if="CompanyDetailsMasterData.edit">
        <label class="col-md-4 control-label">
         Customer Category Code
         <span style="color: red;">*</span>
        </label>
        <label class="col-md-1 control-label">{{CompanyDetailsMasterData.customerCode}}</label>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
        Customer Type Name
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" maxlength=50 name="CustomerName"
          ng-model="CompanyDetailsMasterData.customername" id="customername" validation="required" friendly-name="customername"
          typeahead-min-length='1' typeahead="r.companyname for r in companynameList | filter:$viewValue | limitTo:10">
        </div>
       </div>
      
     
      
       
       
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-12 col-lg-6">
      <fieldset>
         <div class="form-group">
        <label for="inputPassword" class="control-label col-md-4">
         Customer Type Desc
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-5">
         <textarea ng-model="CompanyDetailsMasterData.customerDesc" name="customerDesc" class="form-control input-sm resize-none" maxlength=500
          validation="required" friendly-name="customerDesc" id="customerDesc"></textarea>
        </div>
       </div>
       
      
    
      </fieldset>
     </div>
    </div>
    <br>
    <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
       <button class="btn btn-success" type="button" ng-click="save(CompanyDetailsMasterForm,CompanyDetailsMasterData)"
        ng-if="!CompanyDetailsMasterData.edit">
        <i class="fa fa-save"></i>
        Save
       </button>
      
       <button class="btn btn-success" type="button" ng-if="CompanyDetailsMasterData.edit"
        ng-click="update(CompanyDetailsMasterForm,CompanyDetailsMasterData)">
        <i class="fa fa-save"></i>
        Update
       </button>
       	<button class="btn btn-info" type="button"  ng-if="!CompanyDetailsMasterData.edit"   ng-click="reset()">
		<i class="fa fa-undo"></i>
		  Reset
	      </button>
              
                  <button class="btn btn-info" type="button"  ng-if="CompanyDetailsMasterData.edit"   ng-click="reset1()">
               <i class="fa fa-undo"></i>
               Reset
              </button>
       <button class="btn btn-danger" type="reset"  ng-click="cancel()">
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
