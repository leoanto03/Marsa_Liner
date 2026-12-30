
<<style>
<!--
.bootstrap-datetimepicker-widget{
 z-index:10000 !important;
}

.ngdialog.ngdialog-theme-plain .ngdialog-content {
     max-width: 100%;
    width: 75%;
    position: absolute;
    top: 20%;
    left: 7%;
    margin: 0 auto;
}
-->
</style>

<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
<%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel panel-default panel-default-form">
  <!-- <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb padding-left-0">
    <li>
     <a> Finance </a>
    </li>
    <li>
     <a>Control Screen</a>
    </li>
    <li>
     <a>Tariff</a>
    </li>
     <li>
     <a>Agency Tariff Detail</a>
    </li>
   </ol> -->
  </div>
  <div class="panel-body">
   <form class="form-horizontal" novalidate>
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label">Vessel</label>
        <div class="col-md-7">
          <selectivity list="vesselList" property="agencyTariff.vessel" id="vessel_id"></selectivity>
          
       <!--   <select class="form-control input-sm" id="vessel" ng-model="porttariff.vessel" ng-options="c.vesselName for c in vesselList"
          ng-change="onSelectVessel(porttariff.vessel)">
          <option value="" selected="selected">Select</option>
         </select> -->
        </div>
       </div>
      <!--  <div class="form-group">
        <label class="col-md-5 control-label">Port Seq No </label>
        <div class="col-md-7 inputGroupContainer">
         <select class="form-control input-sm" id="portseq" ng-model="porttariff.portseq" ng-options="c.portseq for c in portseqList"
          ng-change="onSelectportseq(porttariff.portseq)">
          <option value="" selected="selected">Select</option>
         </select>
        </div>
       </div> -->
     
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label">Voyage</label>
        <div class="col-md-7">
        <!--  <select class="form-control input-sm" id="voyage" ng-model="porttariff.voyage" ng-options="c.voyageCode for c in voyageList"
          ng-change="onSelectVoyage(porttariff.voyage)">
          <option value="" selected="selected">Select</option>
         </select> -->
          <selectivity list="voyageList" property="agencyTariff.voyage" id="voyage_id"></selectivity>
        </div>
       </div>
     
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label">Port Code</label>
        <div class="col-md-6 inputGroupContainer">
        <!--  <select class="form-control input-sm" id="port" ng-model="porttariff.port" ng-options="c.portCode for c in  portList" ng-change="onSelectPort(porttariff.port)">
          <option value="" selected="selected">Select</option>
         </select> -->
         
          <selectivity list="portList" property="agencyTariff.port" id="port_id" ></selectivity>
        </div>
       </div>
      
      </fieldset>
     </div>
    </div>

   <div class="row text-center">
     <div class="row">
      <div class="col-md-12 ">
       <button class="btn btn-success" type="button" tooltip="Search" ng-click="onSearch(agencyTariff)">
        <i class="fa fa-search"></i>
        Search
       </button>
      
       <button type="button" class="btn btn-info" tooltip="Reset"  ng-click="resetValue()">
        <i class="fa fa-undo"></i>
        Reset
       </button>
     
      <button class="btn btn-danger" type="button"   ng-click="refreshdata(agencyTariff)">
        <i class="fa fa-refresh"></i>
        Refresh
       </button>
        <button class="btn btn-primary" type="button"   ng-click="agencyComm()">
        <i class="fa "></i>
        Agency Commission
       </button>
       <button type="button" class="btn btn-success btn-m" ng-click="exportagencyTariffData()" ng-if="userDetails.userId =='M001'"> 
		<i class="fa fa fa-file-excel-o zoom"></i> Export Agency Tariff
		</button>
      </div>
     </div>
     <br>
	<div class="row">
		<div class="col-md-12">
		<a id="tbagencyExcelExport" style="display: none"
									href={{agencyTariff.filePath}}
									download={{agencyTariff.fileName}}></a>
		<!-- <a id="tbagencyExcelExport" style="display: none"
			href="filePath/AgencyTariffDetails.xlsX"
			download="AgencyTariffDetails.xlsX"></a> -->
		</div>
	</div>
    </div>
    
   </form>
  </div>
 </div>
</div>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb padding-left-0">
    <li>
     <a>Agency Tariff Detail</a>
    </li>
   </ol>
  </div>
  <div class="panel-body " st-table="displayedCollection" st-safe-src="rowCollection">
   <div class="widget-body no-padding ">
    <div class="table-responsive ">
     <table class="table table-striped b-t b-light table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
       <tr>
        <th class="width_12" st-sort="port">Agency Tariff Code</th>
        <th class="width_12" st-sort="validFrom">Port Code</th>
        <th class="width_12" st-sort="validTo">Port Seq.</th>
        <th class="width_12" st-sort="chargeType">Vessel</th>
        <th class="width_12" st-sort="currency">Voyage</th>
        <th class="width_12" st-sort="currency">Amount</th>
       <!--  <th class="width_12" st-sort="currency">USD</th>         -->
        <th class="width_12">Action</th>
       </tr>
      </thead>
      <tbody ng-repeat="objPorttariffItem in displayedCollection ">
       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
        <td class="width_12">
         <span tooltip="{{objPorttariffItem.tariffCode}}" class="tool-tip-span"> {{objPorttariffItem.agencyTariffCode}}</span>
        </td>
        <td class="width_12">
         <span tooltip="{{objPorttariffItem.port}}" class="tool-tip-span"> {{objPorttariffItem.portCode}}</span>
        </td>
        <td class="width_12">
         <span tooltip="{{objPorttariffItem.portSequence}}" class="tool-tip-span"> {{objPorttariffItem.portseq}}</span>
        </td>
        <td class="width_12">
         <span tooltip="{{objPorttariffItem.vesselName}}" class="tool-tip-span">{{objPorttariffItem.vessel}}</span>
        </td>
        <td class="width_12">
         <span tooltip="{{objPorttariffItem.voyage}}" class="tool-tip-span">{{objPorttariffItem.voyage}}</span>
        </td>
            <td class="width_12 text-right">
         <span tooltip="{{objPorttariffItem.calctariff}}" class="tool-tip-span ">{{objPorttariffItem.amount | number:2}}</span>
        </td>
            <!-- <td class="width_12">
         <span tooltip="{{objPorttariffItem.calcUsd}}" class="tool-tip-span">{{objPorttariffItem.calcUsd}}</span>
        </td> -->
         <td class="td-actions text-center">
             <span>
              <i class="fa  fa-eye text-success text" data-ng-click="viewRowBtn(objPorttariffItem.agencyTariffCode)" tooltip="View"></i>
             </span>
            <!-- <span>
              <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objPorttariffItem.tariffCode,$index)" tooltip="Delete"></i>
             </span>-->
              <security:authorize access="hasRole('${form_code}_${approve}')">
                 <span>
                  <i class="fa fa-check text-info-dker text padding-left-10"  id="approvebutton" class="btn btn-success" ng-click="openDatePopup(objPorttariffItem)" tooltip="Approve"></i>
                 <!-- data-ng-if="(objPorttariffItem.voyageclose=='Y')" -->
                 </span>
              </security:authorize>
       </td> 
       </tr>
      </tbody>
     </table>
    </div>
    <footer class="panel-footer">
     <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
    </footer>
   </div>
  </div>
 </div>

</div>


<script type="text/ng-template" id="estimateacctposting">  
 
<div class="wrapper-md">
  <div class="panel-body float-right padding-0">
    <div class="row">
    <div class="col-sm-12 col-md-12 col-lg-12 ">
     <fieldset>
      <legend>JV Date</legend>
      <div class="form-group">
             <label class="col-md-2 control-label line-height-30">JV Date<span style="color:red;">*</span></label>
             <div class="col-md-3 inputGroupContainer">
                <div class="input-group input-append date" id="estimate_approve_Date">
                 <input type="text" class="form-control input-sm" name="approvedDt" id="approvedDt"
                 ng-model="agencyTariff.jvCreatedDate"  placeholder='dd/mm/yyyy' friendly-name="approvedDt"/>
                 <span class="input-group-addon add-on">
                   <span class="glyphicon glyphicon-calendar"></span>
                 </span>
              </div>
             </div>
          </div>
     </fieldset>
    </div>
   </div>
   <div class="row">
        <div class="col-sm-12 col-md-12 col-lg-12">        
          <div class="form-actions m-b-none">          
            <button class="btn btn-info" type="button" ng-click="confirm()">OK</button>
      <button class="btn btn-danger" ng-click="closePopup()">Cancel</button>           
          </div>
        </div>
       </div>
  </div>
 </div>
  </script>
