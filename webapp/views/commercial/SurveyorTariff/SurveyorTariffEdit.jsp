<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
  <%@include file="/views/layout/panel-header-form.jsp"%>
   <input type="hidden" value="${form_code}" id="form_code_id">
  <div class="panel-body">
   <form class="form-horizontal"  name="TenderCalenderForm" novalidate method="post">
    <div class="row">
     <div class="col-sm-12 col-md-12 col-lg-6 col-lg-offset-3">
      <fieldset>
     
     <div class="form-group">
        <label class="col-md-4 control-label">
     Type Of Survey 
         <span style="color: red;"> *</span>
        </label>
        <div class="col-md-4">
     <selectivity  list="surveyorTypeList" property="tariff.type" id="type" name="type" ng-model="tariff.type" 	validation="required" 
        friendly-name="Surveyor Type"  	form-name="TenderCalenderForm" disabled="true"></selectivity>
        </div>
       </div>
      <div class="form-group">
        <label class="col-md-4 control-label">
       Surveyor
         <span style="color: red;"> *</span>
        </label>
        <div class="col-md-4">
       	<selectivity list="supplierList" property="tariff.surveyor"
											id="surveyor" ng-model="tariff.surveyor" name="surveyor"
											validation="required" friendly-name="Surveyor"
											form-name="TenderCalenderForm" disabled="true"></selectivity>
        </div>
       </div>
       
            <div class="form-group">
        <label class="col-md-4 control-label">
       Currency
         <span style="color: red;"> *</span>
        </label>
        <div class="col-md-4">
       	<selectivity list="currencyList" property="tariff.currency"
											id="surveyor" ng-model="tariff.currency" name="currency"
											validation="required" friendly-name="Currency"
											form-name="TenderCalenderForm" ></selectivity>
        </div>
       </div>
         <div class="form-group">
        <label class="col-md-4 control-label">
       Surveyor Fee
         <span style="color: red;"> *</span>
        </label>
        <div class="col-md-4">
      <input type="text" class="form-control input-sm" name="surveyFee"
          ng-model="tariff.surveyFee" validation="required" friendly-name="Survey Fee"
											form-name="TenderCalenderForm">  
        </div>
       </div>
           <div class="form-group">
        <label class="col-md-4 control-label">
     From Date
         <span style="color: red;"> *</span>
        </label>
        <div class="col-md-4">
   <ng-bs3-datepicker data-ng-model="tariff.fromDate" date-format="DD/MM/YYYY HH:mm" form-name="TenderCalenderForm"
         name="fromDate"  id="fromDate"  validation="required"
          friendly-name="From Date" disabled="true" />
        </div>
       </div>
           <div class="form-group">
        <label class="col-md-4 control-label">
     To Date
         <span style="color: red;"> *</span>
        </label>
        <div class="col-md-4">
   <ng-bs3-datepicker data-ng-model="tariff.toDate" date-format="DD/MM/YYYY HH:mm" form-name="TenderCalenderForm"
         name="toDate"  id="toDate"  validation="required"
          friendly-name="To Date" disabled="true" />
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