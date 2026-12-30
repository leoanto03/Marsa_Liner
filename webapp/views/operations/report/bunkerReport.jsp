<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb inline-block padding-left-10">
    <li>
     <a>Operation</a>
    </li>
    <li>
     <a>Reports</a>
    </li>
    <li>
     <a x-ui-sref="app.operation.report">Bunker Report</a>
    </li>
    
   </ol>
  </div>
  <input type="hidden" value="${form_code}" id="form_code_id">
  <div class="panel-body">
   <form class="form-horizontal" name="bunkerReportForm" role="form"  
   ng-submit= "exportData(bunkerReportForm,bunkerReport)" novalidate>
   
    <div class="row book-widget-row">
     <div class="col-sm-10 col-md-5 col-lg-5">
      <fieldset>
       <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-3 control-label ">VESSEL</label>
        <div class="col-md-5">
        <selectivity  list="vesselList" property="bunkerReport.vesselId" id="vesselId"  ></selectivity>
        <span class="input-group-btn ">
          <button class="btn btn-info input-sm" type="button" ng-click="clearData('VESSEL')" style="margin-top:-30px;margin-left: 180px;">
           <i class="fa fa-times"></i>
          </button>
         </span>
        </div>
       </div>
      
      </fieldset>
     </div>
<!--       <div class="col-sm-10 col-md-5 col-lg-5"> -->
<!--       <fieldset> -->
<!--        <div class="form-group form-group-label-left"> -->
<!--         <label class="col-md-4 col-md-offset-0 control-label ">VOYAGE</label> -->
<!--         <div class="col-md-5"> -->
<!--      	<selectivity list="voyageList" property="bunkerReport.voyageNo" id="voyageNo"></selectivity> -->
<!--      	<span class="input-group-btn "> -->
<!--           <button class="btn btn-info input-sm" type="button" ng-click="clearData('VOYAGE')" style="margin-top:-30px;margin-left: 181px;"> -->
<!--            <i class="fa fa-times"></i> -->
<!--           </button> -->
<!--          </span> -->
<!--         </div> -->
<!--        </div> -->
      
<!--       </fieldset> -->
<!--      </div> -->
    </div>
   
      <div class="form-actions">
       <div class="row">
        <div class="col-md-12">
          <security:authorize access="hasRole('${form_code}_${export}')">
         <button id="exportXl" type="button" class="btn btn-success btn-m" ng-click="exportData()">Export To Excel</button>
       <a id="voyCostXLExport" style="display:none" href={{bunkerReport.filePath}} download={{bunkerReport.fileName}}></a>
         </security:authorize>
          
        </div>
       </div>
      </div>
   </form>
  </div>
 </div>
</div>
