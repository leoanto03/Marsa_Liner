<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
     <form class="form-horizontal" name="costCentreAddForm" role="form"  novalidate method="post">
      <div class="row">
       <div class="col-sm-12 col-md-12 col-lg-6 col-lg-offset-3">
        <fieldset>
        <!-- <input type = "hidden" name = "cCode" ng-model="costCentreData.cCode"> -->
         <div class="form-group">
          <label class="col-md-4 control-label">
           Cost Center Name
           <span style="color: red;">*</span>
          </label>
          <label class="col-md-1 control-label"> </label>
          <div class="col-md-5"
           >
           <input type="text" class="text-left form-control input-sm" name="ccName"
           ng-model="costCentreData.ccName" validation="required" friendly-name="Cost Center Name">
          </div>
         </div>
         <div class="form-group">
          <label class="col-md-4 control-label">
           Managing Office
           <span style="color: red;">*</span>
          </label>
          <label class="col-md-1 control-label"> </label>
          <div class="col-md-5">
            <selectivity list="companyList" property="costCentreData.company" id="company" name="company" validation="required" form-name="costCentreAddForm" ng-model="costCentreData.company" friendly-name="Managing Office"></selectivity>
            
          </div>
         </div>
         <div class="form-group">
          <label class="col-md-4 control-label">
           Type
           <span style="color: red;">*</span>
          </label>
          <label class="col-md-1 control-label"></label>
          <div class="col-md-5">
              <selectivity list="typeList" property="costCentreData.type" id="type" name="type" validation="required" form-name="costCentreAddForm" ng-model="costCentreData.type" friendly-name="Type"></selectivity>
          </div>
         </div>
         <div class="form-group">
          <label class="col-md-4 control-label">
           Project Name
           <span style="color: red;">*</span>
          </label>
          <label class="col-md-1 control-label"></label>
          <div class="col-md-5">
               <selectivity list="projectList" property="costCentreData.project" id="project" name="project" validation="required" form-name="costCentreAddForm" ng-model="costCentreData.project" friendly-name=" Project Name"></selectivity>
          </div>
         </div>
        </fieldset>
       </div>
      </div>
      <div class="form-actions">
       <div class="row">
        <div class="col-md-12">
         <button class="btn btn-success" type="button"  ng-click="save(costCentreAddForm,costCentreData)">
          <i class="fa fa-save"></i>
          Save
         </button>
          <button class="btn btn-primary" type="reset" ng-click="reset()">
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
</div>
