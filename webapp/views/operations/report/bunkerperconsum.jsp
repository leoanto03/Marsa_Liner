<style>
.ui-select-bootstrap .pull-left {
	float: left !important;
}
</style>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <input type="hidden" value="${form_code}" id="form_code_id">
  <div class="panel-body">
   <form name="reportForm" class="form-horizontal" novalidate>
    <div class="page-header">
     <h4 class="text-center">
      <b>BUNKER PERFORMANCE VS BUNKER CONSUMPTION</b>
     </h4>
    </div>
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-6 col-lg-6">
      <fieldset>
       <div class="form-group ">
        <label class="col-md-5 control-label">VESSEL</label>
        <div class="col-md-7">
         <selectivity list="vesselList" property="bunkervessel" id="bunkervessel_id" name="bunkervessel_id" ng-model="bunkervessel" friendly-name="VESSEL"
          form-name="reportForm"></selectivity>
        </div>
       </div>
       <div class="form-group ">
        <label class="col-md-5 control-label">VOYAGE</label>
        <div class="col-md-7">
         <selectivity list="voyageList" property="bunkervoyage" id="bunkervoyage_id" name="bunkervoyage_id" ng-model="bunkervoyage" friendly-name="VOYAGE"
          form-name="reportForm"></selectivity>
        </div>
       </div>
       <div class="form-group ">
        <label class="col-md-5 control-label">YEAR</label>
        <div class="col-md-7">
         <selectivity list="yearList" property="bunkerYear" id="bunkerYear_id" name="bunkerYear_id" ng-model="bunkerYear" friendly-name="YEAR" form-name="reportForm"></selectivity>
        </div>
       </div>
       <div class="form-group ">
        <label class="col-md-5 control-label">MONTH</label>
        <div class="col-md-7">
         <selectivity list="monthList" property="bunkerMonth" id="bunkerMonth_id" name="bunkerMonth_id" ng-model="bunkerMonth" friendly-name="MONTH" form-name="reportForm"></selectivity>
        </div>
       </div>
       <div class="form-group ">
        <label class="col-md-5 control-label">GRAPH TYPE</label>
        <div class="col-md-7">
         <selectivity list="graphList" property="graphtype" id="graphtype_id" name="graphtype_id" ng-model="graphtype" friendly-name="GRAPH TYPE" validation="required"
          form-name="reportForm"></selectivity>
        </div>
       </div>
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-3 col-lg-3">
      <button class="btn btn-success" type="button" ng-click="showconsumption(reportForm)">Show</button>
     </div>
    </div>
    
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-1 col-lg-1"></div>
     <div class="col-sm-12 col-md-10 col-lg-10">
      <div id="bunkerconsumDataVLSFO"></div>
     </div>
     <div class="col-sm-12 col-md-1 col-lg-1"></div>
    </div>
    
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-1 col-lg-1"></div>
     <div class="col-sm-12 col-md-10 col-lg-10">
      <div id="bunkerconsumDataLSMGO"></div>
     </div>
     <div class="col-sm-12 col-md-1 col-lg-1"></div>
    </div>
    
      <div class="row book-widget-row">
     <div class="col-sm-12 col-md-1 col-lg-1"></div>
     <div class="col-sm-12 col-md-10 col-lg-10">
      <div id="bunkerconsumDataFO"></div>
     </div>
     <div class="col-sm-12 col-md-1 col-lg-1"></div>
    </div>
    
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-1 col-lg-1"></div>
     <div class="col-sm-12 col-md-10 col-lg-10">
      <div id="bunkerconsumDataGO"></div>
     </div>
     <div class="col-sm-12 col-md-1 col-lg-1"></div>
    </div>
    
    
   </form>
  </div>
 </div>
</div>
