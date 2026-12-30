<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="panel-heading panel-heading-form font-bold">
     <ol class="breadcrumb padding-left-0">
    <li>
     <a> Master </a>
    </li>
    <li>
     <a>General</a>
    </li>
     <li>
     <a>Port Cost Calc</a>
    </li>
    
   </ol>
  </div>
   <input type="hidden" value="${form_code}" id="form_code_id">
  <div class="panel-body">
   <form class="form-horizontal" novalidate>
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label">Vessel</label>
        <div class="col-md-7">
          <selectivity list="vesselList" property="vessel" id="vessel_id" object="porttariff.vessel"></selectivity>
          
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
          <selectivity list="voyageList" property="voyage" id="voyage_id" object="porttariff.voyage"></selectivity>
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
         
          <selectivity list="portList" property="port" id="port_id" object="porttariff.port"></selectivity>
        </div>
       </div>
      
      </fieldset>
     </div>
    </div>

  <div class="row text-center">
     <div class="row">
      <div class="col-md-12 ">
     <%--  <security:authorize access="hasRole('${form_code}_${search}')"> --%>
       <button class="btn btn-success" type="submit" tooltip="Search" ng-click="onSearch(porttariff)">
        <i class="fa fa-search"></i>
        Search
       </button>
     <%--  </security:authorize> --%>
       <button type="button" class="btn btn-info" tooltip="Reset"  ng-click="resetValue()">
        <i class="fa fa-undo"></i>
        Reset
       </button>
       
        <%-- <security:authorize access="hasRole('${form_code}_${add}')"> --%>
       <button type="button" class="btn btn-primary" ng-click="addPortTariff()">
        <i class="fa fa-plus"></i>
        Add
       </button> 
       <%-- </security:authorize>  --%>
    
      <%--  <security:authorize access="hasRole('${form_code}_${export}')"> --%>
      <!--   <button type="button" class="btn btn-primary btn-m" ng-click="exportportTariffData()">
        <i class="fa fa-export"></i>
        Export Excel
       </button> -->
      <%--  </security:authorize> --%>
       <a id="tbExcelExport" stype="display:none" href="filePath/PortTariffDetails.xls" download="PortTariffDetails.xls"></a>
    <!--     <button type="button" class="btn btn-info" ng-click="testCalold()">
        <i class="fa fa-export"></i>
        Test Calculation OLD
        </button>
        -->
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
     <a>Port Tariff Detail</a>
    </li>
   </ol>
  </div>
  <div class="panel-body " st-table="displayedCollection" st-safe-src="rowCollection">
   <div class="widget-body no-padding ">
    <div class="table-responsive ">
     <table class="table table-striped b-t b-light table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
       <tr>
        <th class="width_12" st-sort="port">Port Tariff Code</th>
       <!--  <th class="width_12" st-sort="validTo">Port Seq.</th> -->
        <th class="width_12" st-sort="chargeType">Vessel</th>
        <th class="width_12" st-sort="currency">Voyage</th>
         <th class="width_12" st-sort="validFrom">Port Code</th>
        <th class="width_12" st-sort="currency">Amount</th>
        <th class="width_12" st-sort="currency">USD</th>        
        <th class="width_12">Action</th>
       </tr>
      </thead>
      <tbody ng-repeat="objPorttariffItem in displayedCollection ">
       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
        <td class="width_12">
         <span tooltip="{{objPorttariffItem.tariffCode}}" class="tool-tip-span"> {{objPorttariffItem.tariffCode}}</span>
        </td>
       
        <!-- <td class="width_12">
         <span tooltip="{{objPorttariffItem.portSequence}}" class="tool-tip-span"> {{objPorttariffItem.portSequence}}</span>
        </td> -->
        <td class="width_12">
         <span tooltip="{{objPorttariffItem.vesselName}}" class="tool-tip-span">{{objPorttariffItem.vesselName}}</span>
        </td>
        <td class="width_12">
         <span tooltip="{{objPorttariffItem.voyage}}" class="tool-tip-span">{{objPorttariffItem.voyage }}</span>
        </td>
         <td class="width_12">
         <span tooltip="{{objPorttariffItem.port}}" class="tool-tip-span"> {{objPorttariffItem.port}}</span>
        </td>
            <td class="width_12">
         <span tooltip="{{objPorttariffItem.calctariff}}" class="tool-tip-span">{{objPorttariffItem.calctariff}}</span>
        </td>
            <td class="width_12">
         <span tooltip="{{objPorttariffItem.calcUsd}}" class="tool-tip-span">{{objPorttariffItem.calcUsd}}</span>
        </td>
        <td class="td-actions text-center">
        <%--  <security:authorize access="hasRole('${form_code}_${modify}')"> --%>
       <!--  <span>
         <i class="fa  fa-pencil text-success text" data-ng-click="editRowBtn(objPorttariffItem.tariffCode)" tooltip="Edit"></i>
        </span> -->
        <%-- </security:authorize> --%>
       <%--  <security:authorize access="hasRole('${form_code}_${delete}')"> --%>
      
         <span>
         <i class="fa fa-file-excel-o text-success text" data-ng-click="excelDownload(objPorttariffItem.tariffCode)" tooltip="Excel Download"></i>
        </span>  &nbsp;&nbsp;&nbsp;  
        <span>
         <i class="fa  fa-pencil text-success text" data-ng-click="editRowBtn(objPorttariffItem.tariffCode)" tooltip="Edit"></i>
        </span>
        
        <span>
         <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objPorttariffItem.tariffCode,$index)" tooltip="Delete"></i>
        </span>
       <%--  </security:authorize>   --%>
        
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
