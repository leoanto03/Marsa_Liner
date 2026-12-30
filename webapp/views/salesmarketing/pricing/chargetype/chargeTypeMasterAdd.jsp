
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <form name="chargeTypemasterForm" class="form-horizontal" novalidate>
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-12 col-md-12">
      <fieldset>
      
           <div class="form-group" ng-if="edit" >
        <label class="col-md-5 control-label">Charge Type Code</label>
        <div class="col-md-5">
          <label class="col-md-5 control-label text-left">{{input.id}}</label>
        </div>
       </div>
        <div class="form-group "  ng-if="edit">
        <label class="col-md-5 control-label">Charge Type Name</label>
        <div class="col-md-5">
         <input type="text" class="form-control" name="chargetype" data-ng-model="input.chargeType" ng-blur="checkChargeTypeedit()" 
         friendly-name="Charge Type Name" validation="required" id="chargetype">
        </div>
       </div>
       <div class="form-group "  ng-if="!edit">
        <label class="col-md-5 control-label">Charge Type Name</label>
        <div class="col-md-5">
         <input type="text" class="form-control" name="chargetype" data-ng-model="input.chargeType" ng-blur="checkChargeType()" 
         friendly-name="Charge Type Name" validation="required" id="chargetype">
        </div>
       </div>
       <div class="form-group ">
        <label class="col-md-5 control-label">Remarks</label>
        <div class="col-md-5">
         <input type="text" class="form-control"   name="remarks" id="remarks"   data-ng-model="input.remarks" >
        </div>
       </div>
       
        <div class="form-group ">
        <label class="col-md-5 control-label"></label>
        <div class="col-md-5">
        <input type="checkbox"  data-ng-model="input.active"  id="active"  name="active"   /> Active
        </div>
       </div>
      </fieldset>
     </div>
  
    </div>
 
    <div class="row">
     <div class="col-sm-12 col-md-12 col-lg-12">
      <div class="content">
       <div class="form-actions">
        <div class="row">
         <div class="col-md-12">
          <button class="btn btn-success" type="button" ng-if="!edit" ng-click="save()">
           <i class="fa fa-save"></i>
           Save
          </button>
          <button class="btn btn-success" type="button" ng-if="edit" ng-click="update()">
           <i class="fa fa-save"></i>
           Update
          </button>
          <button class="btn btn-danger" ng-click="cancel()" type="button">
           <i class="fa fa-close"></i>
           Cancel
          </button>
         </div>
        </div>
       </div>
      </div>
     </div>
    </div>
   </form>
  </div>
 </div>
</div>