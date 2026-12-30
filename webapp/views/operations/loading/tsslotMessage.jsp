<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form"  data-st-table="displayedCollection"  data-st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body jarvis-content "  data-st-table="slotMessageItems"  data-st-safe-src="slotMessageList">
   <div class="widget-body ">
   <input type="hidden" value="${form_code}" id="form_code_id">
    <div class="form-horizontal">
      <form class="form-horizontal " name="reportHeaderForm">
    <div class="row book-widget-row">
    <div class="col-sm-12 col-md-12 col-lg-12">
     <div class="col-sm-4 col-md-4 col-lg-4">
      <fieldset>
       <!-- <div class="form-group">
        <label class="col-md-4 control-label">
         Service
        </label>
        <div class="col-md-8">
        <selectivity list="serviceList" property="reportHeader.serviceName" id="service"></selectivity>
        </div>
       </div> -->
       <div class="form-group">
        <label class="col-md-4 control-label">
         Vessel
        </label>
        <div class="col-md-8">
        <selectivity list="vesselList" property="reportHeader.vesselCode" id="vesselCode"></selectivity>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         ORGIN PORT
        </label>
        <div class="col-md-8">
       
        <selectivity list="polList" property="reportHeader.portOfOrgin" id="portOfOrgin"></selectivity>
         
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Container No.
        </label>
        <div class="col-md-8">
        <input type="text" class="form-control input-sm" name="container_no" ng-model="reportHeader.container_no" id="container_no">
       </div>
       </div>
      </fieldset>
     </div>
     <div class="col-sm-4 col-md-4 col-lg-4">
      <fieldset>
      <div class="form-group">
        <label class="col-md-5 control-label">
         Voyage
        </label>
        <div class="col-md-7">
        <selectivity list="voyageList" property="reportHeader.voyage" id="voyage"></selectivity>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">
         DESTINATION PORT
        </label>
        <div class="col-md-7">
       
        <selectivity list="polList" property="reportHeader.portOfDestination" id="portOfDestination"></selectivity>
         
        </div>
       </div>
       <div class="form-group">
          <label for="inputPassword" class="control-label col-md-5">From
           Date <span style="color: red;">*</span>
          </label>
          <div class="col-md-7">
           <div class="input-group input-append date" id="tb_fromDate">
            <input type="text" class="form-control input-sm"
             placeholder="dd/mm/yyyy" ng-model="reportHeader.fromDate"
             name="fromDate" id="fromDate"> <span
             class="input-group-addon add-on"> <span
             class="glyphicon glyphicon-calendar"></span>
            </span>
           </div>
          </div>
         </div>
    </fieldset>
     </div>
     <div class="col-sm-4 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label">
         Customer
        </label>
        <div class="col-md-7">
        <selectivity list="customerList" property="reportHeader.mlocode" id="mlocode"></selectivity>
       </div>
       </div>
         <div class="form-group">
        <label class="col-md-5 control-label">
         DISCHARGE PORT
        </label>
        <div class="col-md-7">
       
        <selectivity list="polList" property="reportHeader.portOfDischarge" id="portOfDischarge"></selectivity>
         
        </div>
       </div>
        <div class="form-group">
          <label for="inputPassword" class="control-label col-md-5">To
           Date <span style="color: red;">*</span>
          </label>
          <div class="col-md-7">
           <div class="input-group input-append date" id="tb_toDate">
            <input type="text" class="form-control input-sm"
             placeholder="dd/mm/yyyy" ng-model="reportHeader.toDate"
             name="toDate" id="toDate"> <span
             class="input-group-addon add-on"> <span
             class="glyphicon glyphicon-calendar"></span>
            </span>
           </div>
          </div>
         </div>
    </fieldset>
     </div>
    </div>
    </div>
    <!-- <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
        <button class="btn  btn-success" ng-click="view()">
        View
       </button>
       <button class="btn btn-danger" type="reset" ng-click="cancel()">
        Reset
       </button>
      </div>
    
     </div>
    
    </div> -->
    
   </form>
    </div>
    <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
        <security:authorize access="hasRole('${form_code}_${upload}')">
        <button class="btn btn-danger" type="button" style=" background-color: blueviolet; border-color: blueviolet;" ng-click="fileUpload()">
        Upload
       </button>
       </security:authorize>
        <security:authorize access="hasRole('${form_code}_${view}')">
        <button class="btn btn-success" ng-click="view()">
        View
       </button>
       </security:authorize>
         <security:authorize access="hasRole('${form_code}_${export}')">
       <button class="btn btn-primary" ng-click="exportSMExcel()">
   Export Excel
  </button>
  </security:authorize>
   <security:authorize access="hasRole('${form_code}_${view}')">
       <button class="btn btn-success" ng-click="bulkView()">
   Bulk View
  </button>
  </security:authorize>
   <security:authorize access="hasRole('${form_code}_${delete}')">
  <button class="btn btn-danger" ng-click="bulkDelete()">
   Bulk Delete
  </button>
  </security:authorize>
  <button class="btn btn-info ng-scope" ng-click="reset()">
            Reset
       </button>
        
        
           <a id="tbPdfExport" style="display:none" href="filePath/TS-SLOTMSGSample.xls" download="TS-SLOTMSGSample.xls"></a>
      </div>
     
     </div>
    </div>
    <div class="dynamic-table m-t-sm" data-ng-if="messageHeaderList.length > 0">
    <header id="btntoggle" data-role="heading" class="btn btn-default col-sm-12 col-md-12 col-lg-12"  data-ng-click="isCollapsed = !isCollapsed">
    <div class="row"><a>Report Header</a></div>
    </header>
 	<div  data-role="content" class="form-horizontal panel"  data-collapse="isCollapsed">
   <ul class="dragList row list-unstyled">     
          <li data-ng-repeat="column in messageHeaderList" data-ng-drop="true" 
          data-ng-drop-success="onDropComplete($index, $data,$event)" 
          class="col-sm-3 col-md-3 col-lg-3">
	        <div  class="row" data-ng-drag="true" 
	        data-ng-drag-data="column">
	        <label  class="control-label col-md-8">{{column.title}} :</label> 
	        <div class="col-md-4">
	        <label class="i-checks m-b-none checkbox">
	        <input type="checkbox"  data-ng-click="getSelectedColumn(column)" 
	         data-ng-model="column.visible"  data-ng-disabled="column.isDefault"/><i></i>
	         </label>
	        </div>
	        </div>
        </li>
	       <li class="col-md-3 col-sm-3 col-lg-3 last-child" data-ng-drop="true" 
          		data-ng-drop-success="onDropComplete($index, $data,$event)" >
	             <div class="row" >
			        <div class="col-md-4">
			        <label class="i-checks m-b-none checkbox">
			         </label>
			        </div>
			        </div>
	        </li>
        </ul>
    <a id="slotExport" stype="display:none" href="filePath/Ts-SlotMessage.xlsx" download="Ts-SlotMessage.xlsx"></a>
    <!-- <div class="form-actions">
    <div class="row">
    <div class=" col-md-12">
    <button class="btn btn-default btn-success" data-ng-click="filterColumn()">Filter</button>
    </div>
    </div>
    </div> -->
    
    
    </div>
    <div class="table-responsive col-sm-12 col-md-12 col-lg-12 m-t-sm" data-ng-if="columnHeader.length > 0 && slotMessageItems.length > 0" >
    <!-- <table class="table table-striped b-t b-light table-hover dataTable no-footer">
         <thead class="dataTables-Main-Head">
         <tr>
         <th  class="sorting"  data-st-sort="column.id"  data-ng-repeat ="column in columnHeader" 
          data-ng-class={hide:(!column.visible)}><span ng-if="column.columnType == null ">{{column.title}}</span>
          <label class="i-checks m-b-none" ng-if="column.columnType != null">
	         <input type="checkbox" id="slotMsgChkAll" ng-model="slotMsgChkAll" ng-change="checkSlotMsgAll(slotMsgChkAll)">
	        <i></i>
	        </label>
          </th>
         </tr>
         </thead>
    	<tr data-ng-repeat="item in slotMessageItems" data-item="item"  data-columns="columnHeader">
    	</tr>
  	</table> -->
  	<table class="table table-striped b-t b-light table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
       <th class="sorting" data-st-sort="column.id" data-ng-repeat ="column in columnHeader" 
          data-ng-class={hide:(!column.visible)}><span ng-if="column.columnType == null ">{{column.title}}</span>
          <label class="i-checks m-b-none" ng-if="column.columnType != null">
	         <input type="checkbox" ng-model="selectedAll" ng-change="checkSlotMsgAll(slotMessageItems,selectedAll)">
	        <i></i>
	        </label>
          </th>
      </tr>
     </thead>
     <tbody>
      <tr ng-repeat="slot in slotMessageItems" ng-if="slotMessageItems.length>0">
       <td ng-repeat="column in columnHeader" data-ng-class={hide:(!column.visible)}><span ng-if="column.columnType == null ">{{slot[column.id]}}</span>
          <label class="i-checks m-b-none" ng-if="column.columnType != null">
	         <input type="checkbox" ng-model="slot.select" ng-change="checkSlotMsg(slot.select)">
	        <i></i>
	        </label>
       </td>
      </tr>
     </tbody>
    </table>
    <footer class="panel-footer">
     <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
    </footer>
    </div> 
     </div>
     
    </div> 
  </div>
 </div>
</div>
<div class="col-md-5" style="font-size: 14px;padding: 0;color:red;">
      <span> &nbsp;&nbsp;&nbsp;* Use Port Code instead of Port ISO Code in the uploading excel</span><br>
     </div>
<script type="text/ng-template" id="fileModal">
 <div class="modal-header"> File Upload</div>
  <div class="row">
   <div class="col-lg-12">
    <div class="col-lg-12">
     <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFile(this)"  accept=".xls,.xlsx,.xlsm" />
    </div>
   </div> 
  </div>
  <div class="modal-footer">
	<a ng-click="downloadFile()">Download sample excel file</a>
  
   <button class="btn btn-info" type="button" ng-click="uploadSlotMessage()">OK</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  </div>
 </script>