<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
 <div class="panel panel-default panel-default-form">
 <%@include file="/views/layout/panel-header-form.jsp"%>
  <!-- <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb inline-block padding-left-10">
    <li>
     <a>Operation</a>
    </li>
    <li>
     <a>Reports</a>
    </li>
    <li>
     <a x-ui-sref="app.operation.report">Port Costing</a>
    </li>
    
   </ol> -->
  </div>
  <input type="hidden" value="${form_code}" id="form_code_id">
  <div class="panel-body">
   <form class="form-horizontal" name="portCostingForm" role="form" novalidate>
   
    <div class="row book-widget-row">
     <div class="col-sm-10 col-md-5 col-lg-5">
      <fieldset>
       <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-1 control-label ">Vessel</label>
        <div class="col-md-7">
        <selectivity  list="vesselList" property="portCosting.vesselId" id="vesselId" object="vessel"></selectivity>
        </div>
       </div>
      
      </fieldset>
     </div>
      <div class="col-sm-10 col-md-5 col-lg-5">
      <fieldset>
       <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-1 control-label ">Voyage</label>
        <div class="col-md-7">
     	<selectivity list="voyageList" property="portCosting.voyageNo" id="voyageNo"></selectivity>
        </div>
       </div>
      
      </fieldset>
     </div>
     <div class="col-sm-10 col-md-5 col-lg-5">
      <fieldset>
       <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-1 control-label ">GRT</label>
        <div class="col-md-7">
     	<input type="text" class="form-control input-sm text-right"
										name="grt"
										ng-model="portCosting.grt"
										ng-pattern-restrict="^\d+(?:\.\d{0,3})?$"
										 friendly-name="grt"
										form-name="disbursementAccountForm" id="grt"
										>
        </div>
       </div>
      
      </fieldset>
     </div>
     <div class="col-sm-10 col-md-5 col-lg-5">
      <fieldset>
       <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-1 control-label ">Port</label>
        <div class="col-md-7">
     	<selectivity list="portList" property="portCosting.port" id="port"></selectivity>
        </div>
       </div>
      
      </fieldset>
     </div>
     <div class="col-sm-10 col-md-5 col-lg-5">
      <fieldset>
       <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-1 control-label ">NRT</label>
        <div class="col-md-7">
     	<input type="text" class="form-control input-sm text-right"
										name="nrt"
										ng-model="portCosting.nrt"
										ng-pattern-restrict="^\d+(?:\.\d{0,3})?$"
										 friendly-name="nrt"
										form-name="disbursementAccountForm" id="nrt"
										>
        </div>
       </div>
      
      </fieldset>
     </div>
    </div>
   
      <div class="form-actions">
       <div class="row">
        <div class="col-md-12">
         <security:authorize access="hasRole('${form_code}_${export}')">
         <button id="exportXl" type="submit" class="btn btn-primary " ng-click="exportData()">Export To Excel</button>
         </security:authorize>
         <button class="btn btn-info" type="reset" id="reset"   data-ng-click="resetAll()" ><i class="fa fa-undo"></i> Reset</button>
        </div>
       </div>
      </div>
   </form>
  </div>
 </div>
</div>
