<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <form class="form-horizontal" >
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
   
       <div class="form-group">
        <label class="col-md-5 control-label">Customer</label>
        <div class="col-md-7">
        
  		<div class="input-group">
            <selectivity list="mlomastershortname" property="quotation.mloshtname" id="mloshortname_id" ng-model="quotation.mloshtname"></selectivity>
          <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('MLO')" style="margin-top:-4px">
            <i class="fa fa-times"></i>
           </button>
          </span>
         </div>
         
        </div>
       </div>
       
         <div class="form-group">
        <label class="col-md-5 control-label">Payer</label>
        <div class="col-md-7">
        
  		<div class="input-group">
            <selectivity list="payerList" property="quotation.payerCode" id="payer_id" ng-model="quotation.payerCode"></selectivity>
          <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('PAYER')" style="margin-top:-4px">
            <i class="fa fa-times"></i>
           </button>
          </span>
         </div>
         
        </div>
       </div>
        <div class="form-group">
        <label class="col-md-5 control-label">Valid From </label>
        <div class="col-md-7 inputGroupContainer">
         <div class="input-group input-append date" id="validFromDate">
          <input type="text" class="form-control input-sm" name="validFrom" id="validFrom" ng-model="quotation.validFrom" placeholder='dd/mm/yyyy' />
          <span class="input-group-addon add-on">
           <span class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
        </div>
       </div>
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label">POL</label>
        <div class="col-md-7">
        <div class="input-group">
         <!-- <selectivity list="port" property="pol" id="pol_id" object="quotation.pol"></selectivity> -->
         <selectivity list="port" property="quotation.pol" id="pol_id" ng-model="quotation.pol"></selectivity>
          <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('POL')" style="margin-top:-4px">
            <i class="fa fa-times"></i>
           </button>
          </span>
         </div>
        </div>
       </div>
       
          <div class="form-group">
        <label class="col-md-5 control-label">POL ISO CODE</label>
        <div class="col-md-7">
        <div class="input-group">
         <!-- <selectivity list="port" property="pol" id="pol_id" object="quotation.pol"></selectivity> -->
         <selectivity list="portiso" property="quotation.poliso" id="poliso_id" ng-model="quotation.poliso"></selectivity>
          <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('POLISO')" style="margin-top:-4px">
            <i class="fa fa-times"></i>
           </button>
          </span>
         </div>
        </div>
       </div>
      
        <div class="form-group">
        <label class="col-md-5 control-label">Valid To </label>
        <div class="col-md-7 inputGroupContainer">
         <div class="input-group input-append date" id="validToDate">
          <input type="text" class="form-control input-sm" name="validTo" id="validTo" ng-model="quotation.validTo" placeholder='dd/mm/yyyy' />
          <span class="input-group-addon add-on">
           <span class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
        </div>
       </div>
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label">POD</label>
        <div class="col-md-6">
         <div class="input-group">
         <!-- <selectivity list="port" property="pod" id="pod_id" object="quotation.pod"></selectivity> -->
         <selectivity list="port" property="quotation.pod" id="pod_id" ng-model="quotation.pod"></selectivity>
          <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('POD')" style="margin-top:-4px">
            <i class="fa fa-times"></i>
           </button>
          </span>
          </div>
        </div>
       </div>
           <div class="form-group">
        <label class="col-md-5 control-label">POD ISO CODE</label>
        <div class="col-md-6">
        <div class="input-group">
         <!-- <selectivity list="port" property="pol" id="pol_id" object="quotation.pol"></selectivity> -->
         <selectivity list="portiso" property="quotation.podiso" id="podiso_id" ng-model="quotation.podiso"></selectivity>
          <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('PODISO')" style="margin-top:-4px">
            <i class="fa fa-times"></i>
           </button>
          </span>
         </div>
        </div>
       </div>
          <div class="form-group" ng-if="companyCode=='C0001'">
        <label class="col-md-5 control-label">Service Hub</label>
        <div class="col-md-6">
        
       
       	<selectivity list="companyList"
										property="quotation.servicehub" id="servicehub_id"
										name="servicehub_id" ng-model="quotation.servicehub"></selectivity>  
          
        </div>
       </div>
       
      </fieldset>
     </div>
    </div>
    <div class="row text-center">
     <div class="row">
      <div class="col-md-12 ">
       <div class="form-group">
      <%--  <security:authorize access="hasRole('${form_code}_${export}')">
        <button class="btn btn-success" type="button" tooltip="Search" ng-click="currentrateonfile()">
         <i class="fa fa-export"></i> Current Rate On File
        </button>
       </security:authorize>
       
         <security:authorize access="hasRole('${form_code}_${export}')">
        <button class="btn btn-warning" type="button" tooltip="Search" ng-click="currentRateOnFileThroughCargo()">
         <i class="fa fa-export"></i> Current Rate On File (THROUGH CARGO)
        </button>
       </security:authorize>
       
          <security:authorize access="hasRole('${form_code}_${export}')">
        <button class="btn btn-info" type="button" tooltip="Search" ng-click="currentRateOnFilePrmoc()">
         <i class="fa fa-export"></i> Current Rate On File (Prmoc)
        </button>
       </security:authorize>
       </div>
       </div>
       
            <div class="form-group">
           <security:authorize access="hasRole('${form_code}_${export}')">
        <button class="btn btn-danger" type="button" tooltip="Search" ng-click="currentRateOnFileCYFO()">
         <i class="fa fa-export"></i> Current Rate On File (CYFO/FICY)
        </button>
       </security:authorize> --%>
        
           <security:authorize access="hasRole('${form_code}_${export}')">
        <button class="btn btn-info" type="button" tooltip="Search" ng-click="tendershareandvolume(quotation)">
         <i class="fa fa-export"></i> TENDER SHARE & VOLUME
        </button>
       </security:authorize>
        
            <security:authorize access="hasRole('${form_code}_${export}')">
        <button class="btn btn-info" type="button" tooltip="Search" ng-click="jvtariffRateCompare(quotation)">
         <i class="fa fa-export"></i> RATE COMPARE WITH JV
        </button>
       </security:authorize>
       
       
            <security:authorize access="hasRole('${form_code}_${export}')">
        <button class="btn btn-info" type="button" tooltip="Search" ng-click="currentRateVsJV(quotation)">
         <i class="fa fa-export"></i> CURRENT RATE VS JV
        </button>
       </security:authorize>
       </div>
       
        <div class="form-group">
         <%--  <security:authorize access="hasRole('${form_code}_${export}')">
        <button class="btn btn-info" type="button" tooltip="Search" ng-click="transcostsreport()">
         <i class="fa fa-export"></i> T/S COSTS REPORT
        </button>
       </security:authorize> --%>
       
       
       
       <button class="btn btn-info" type="reset" tooltip="Reset" ng-click="resetData()">
        <i class="fa fa-undo"></i> Reset
       </button></div>
    
   <div class="excel"></div>
      </div>
     </div>
   
   </form>
  </div>
 </div>
</div>

