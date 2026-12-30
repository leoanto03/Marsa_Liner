
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <form name="chargeTypemasterForm" class="form-horizontal" novalidate>
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-12 col-md-12">
      <fieldset>
      
           <div class="form-group">
        <label class="col-md-5 control-label">Charge Type Code</label>
        <div class="col-md-5">
          <label class="col-md-5 control-label text-left">{{input.id}}</label>
        </div>
       </div>
        <div class="form-group " >
        <label class="col-md-5 control-label">Charge Type Name</label>
        <div class="col-md-5">
          <label class="col-md-5 control-label text-left">{{input.chargeType}}</label>
      
        </div>
       </div>
     
       <div class="form-group ">
        <label class="col-md-5 control-label">Remarks</label>
        <div class="col-md-5">
         <label class="col-md-5 control-label text-left">{{input.remarks}}</label>
       
        </div>
       </div>
       
        <div class="form-group ">
        <label class="col-md-5 control-label"></label>
        <div class="col-md-5">
         <label class="col-md-5 control-label text-left">{{input.active}}</label>
      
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