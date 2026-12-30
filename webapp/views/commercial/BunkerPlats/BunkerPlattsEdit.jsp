<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <form class="form-horizontal"  name="TenderCalenderForm" novalidate method="post">
    <div class="row">
     <div class="col-sm-12 col-md-12 col-lg-6 col-lg-offset-3">
      <fieldset>
        <div class="form-group">
        <label class="col-md-4 control-label">
       Port
         <span style="color: red;"> *</span>
        </label>
        <div class="col-md-4"> 
        <selectivity  list="polList"  data-ng-model="databank.port" property="databank.port"   form-name="TenderCalenderForm"
		id="port"  name="port"  validation="required" friendly-name="port" ></selectivity>
        </div>
       </div>
         <div class="form-group">
        <label class="col-md-4 control-label">
         Date
         <span style="color: red;"> *</span>
        </label>
         <div class="col-md-4">
                      <ng-bs3-datepicker data-ng-model="databank.date" date-format="DD/MM/YYYY " form-name="TenderCalenderForm"
         name="Date"  id="Date"  validation="required"
          friendly-name="Valid From" />
				              </div>
       </div>
       	 <fieldset>
    <legend>Mean Platts Price:</legend>
   
  </fieldset>
       <div class="form-group">
        <label class="col-md-4 control-label">
           LOW SULPHUR FO 0.5%
         <span style="color: red;"> *</span>
        </label>
        <div class="col-md-4">
         <input type="text" class="form-control input-sm" name="lowsulphur" ng-model="databank.lowsulphur" validation="required" friendly-name="Low Sulphur"
											form-name="TenderCalenderForm">
        </div>
       </div>
 <div class="form-group">
        <label class="col-md-4 control-label">
   HIGH SULPHUR FO (380cst)
           <span style="color: red;"> *</span>
        </label>
        <div class="col-md-4" >
         <input type="text" class="form-control input-sm" name="highsulphur" ng-model="databank.highsulphur" validation="required" friendly-name="High Sulphur"
											form-name="TenderCalenderForm">
        </div>
       </div>
        <div class="form-group">
        <label class="col-md-4 control-label">
        LOW SULPHUR MGO 0.1%
         <span style="color: red;"> *</span>
        </label>
        <div class="col-md-4" >
         <input type="text" class="form-control input-sm" name="mgsulphur" ng-model="databank.mgsulphur" validation="required" friendly-name="MGO Low Sulphur"
											form-name="TenderCalenderForm">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
        MGO 0.5%
         <span style="color: red;"> *</span>
        </label>
        <div class="col-md-4" >
        <div class="control-label"  ng-if="databank.port=='AEFUJ'|| databank.port=='PSA'" >
         <input type="text" class="form-control input-sm" name="mgohighsulphur" ng-model="databank.mgohighsulphur" validation="required" friendly-name="MGO High Sulphur 0.5%"
											form-name="TenderCalenderForm">
        </div>
       </div>
       </div>
       
       <!-- <div class="form-group">
        <label class="col-md-4 control-label">
        MGO 0.5%
         <span style="color: red;"> *</span>
        </label>
        <div class="col-md-4" >
        <div class="control-label"  ng-if="databank.port=='AEFUJ'|| databank.port=='PSA'" >
         <input type="text" class="form-control input-sm" name="sulphurmgo" ng-model="databank.sulphurmgo" validation="required" friendly-name="MGO Sulphur 0.5%"
											form-name="TenderCalenderForm">
        </div>
       </div>
       </div> -->
       
          
       <div class="form-group">
        <label class="col-md-4 control-label">
        <div class="control-label"  ng-if="databank.port=='PSA'" >
      MOPS GO 10PPM</div>
        </label>
        <div class="col-md-4" >
        <div class="control-label"  ng-if="databank.port=='PSA'" >
         <input type="text" class="form-control input-sm" name="goppmsulphur" ng-model="databank.goppmsulphur"  friendly-name="MOPS GO 10PPM"
											form-name="TenderCalenderForm">
        </div>
       </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
        <div class="control-label"  ng-if="databank.port=='PSA'" >
        MOPS FO 0.5%
         <span style="color: red;"> *</span> </div>
        </label>
        <div class="col-md-4" >
        <div class="control-label"  ng-if="databank.port=='PSA'" >
         <input type="text" class="form-control input-sm" name="mop ssulphur" ng-model="databank.mopssulphur" validation="required" friendly-name="MOPS  Sulphur 0.5%"
											form-name="TenderCalenderForm">
        </div>
       </div>
         </div>
      </fieldset>
     </div>
    </div>
    <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
       <button ng-model="add" class="btn btn-success" ng-if="!isEdit" type="button" class="btn btn-success"  ng-click="save(TenderCalenderForm,tenderCalendar)">
        <i class="fa fa-save"></i>
        Save
       </button>
       <button ng-model="add" class="btn btn-success" ng-if="isEdit" type="button" class="btn btn-success" ng-click="update(TenderCalenderForm,tenderCalendar)">
        <i class="fa fa-save"></i>
        Update
       </button>
       <button class="btn btn-info" type="button"  ng-click="reset()">
        <i class="fa fa-undo"></i>
        Reset
       </button>
       
       <button class="btn btn-danger" type="reset" class="btn btn-success"  ng-click="cancel()">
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