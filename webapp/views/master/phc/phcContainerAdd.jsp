<div class="wrapper-md">
 <div class="panel panel-default panel-default-form" style="border:0px solid Red">
  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb inline-block padding-left-10" style="border:0px solid Red">
    <li>
     <a>Master</a>
    </li>
   
    <li>
     <a x-ui-sref="app.master.phc.container">Phc Container</a>
    </li>
    <li>
     <a x-ui-sref="app.master.phc.phcContainerAdd">Add</a>
    </li>
   </ol>
  </div>
 
   
    
    <div class="panel-body">
     <form class="form-horizontal" name="ContainerAddForm" role="form"  novalidate method="post">
      <div class="row">
       <div class="col-sm-12 col-md-12 col-lg-6 col-lg-offset-3">
        <fieldset>
         
         <div class="form-group">
          <label class="col-md-4 control-label">
            Container Type
           <span style="color: red;">*</span>
          </label>
          <label class="col-md-1 control-label"> </label>
          <div class="col-md-5">
           <input type="text" class="text-left form-control input-sm" name="containerType"
           ng-model="containerData.containerType" validation="required" friendly-name="Container Type">
          </div>
         </div>
         <div class="form-group">
          <label class="col-md-4 control-label">
            Container Group Id
          </label>
          <label class="col-md-1 control-label"> </label>
          <div class="col-md-5">
           <input type="text" class="text-right form-control input-sm" placeholder="0.00" name="containerGroupId" ng-model="containerData.containerGroupId">
          </div>
         </div>
         <div class="form-group">
          <label class="col-md-4 control-label">
           Container Description
           </label>
          <label class="col-md-1 control-label"> </label>
          <div class="col-md-5">
           <input type="text" class="text-left form-control input-sm" name="containerDescription" ng-model="containerData.containerDescription">
          </div>
         </div>
        </fieldset>
       </div>
      </div>
      <div class="form-actions">
       <div class="row">
        <div class="col-md-12">
         <button class="btn btn-success" ng-if="!containerValidateData.isEdit" type="button" ng-click="save(ContainerAddForm,containerData,containerValidateData)">
          <i class="fa fa-save"></i>
          Save
         </button>
         <button class="btn btn-success"
            ng-if="containerValidateData.isEdit" type="button" ng-click="update(ContainerAddForm,containerData,containerValidateData)">
            <i class="fa fa-save"></i> Update
           </button>
        
         <button class="btn btn-danger" ng-click="cancelContainer()" type="button">
                 <i class="fa fa-close"></i>
                 Cancel
                </button>
        </div>
       </div>
      </div>
     </form>
    
 
 </div>
</div>
