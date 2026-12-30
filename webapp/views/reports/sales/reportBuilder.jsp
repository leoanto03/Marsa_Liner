<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<style>
.border-color{
border-width: thin;
border-bottom-style: solid;
border-left-style: solid;
border-right-style: solid;
border-left-color: rgb(209, 208, 208);
border-right-color: rgb(209, 208, 208);
border-bottom-color: rgb(209, 208, 208);
}
</style>
<div class="wrapper-md">
  <div class="panel panel-default panel-default-form"> 
  <div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
   <!--
     <div class="panel-heading panel-heading-form font-bold">
    <ol class="breadcrumb padding-left-0">
    <li>
     <a>Sales & Marketing</a>
    </li>
    <li>
     <a>Reports</a>
    </li>
    <li>
     <a x-ui-sref="app.master.vessel">Report Builder</a>
    </li>
   </ol> -->
  </div>
   <input type="hidden" value="${form_code}" id="form_code_id">
  <div class="panel-body">
   <form class="form-horizontal" ng-submit="search(reportBuilder)">
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-3 col-lg-3">
      <fieldset>
      
       
      <div class="form-group">
        <label class="col-md-5 control-label">Customer</label>
        <div class="col-md-7">
        <selectivity list="customerList" property="reportBuilder.customer" id="customer_id"
										></selectivity>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">Pod</label>
        <div class="col-md-7">
         <selectivity list="portList" property="reportBuilder.pod" id="pod_id"
          ></selectivity>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label"> From Date </label>
        <div class="col-md-7 inputGroupContainer">
         <div class="input-group input-append date" id="validFromDate">
          <input type="text" class="form-control " name="fromDate" id="fromDate" ng-model="reportBuilder.fromDate" placeholder='dd/mm/yyyy' />
          <span class="input-group-addon add-on">
           <span class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
        </div>
       </div>
       
       
       
        
       
        
       
       <!-- <div class="form-group">
        <label class="col-md-5 control-label">Top</label>
        <div class="col-md-7">
         <selectivity list="limitList" property="reportBuilder.topnum" id="limit_id"
										></selectivity>
        </div>
       </div> -->
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-3 col-lg-3">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label">Vessel</label>
        <div class="col-md-7">
        <selectivity list="vesselList" property="reportBuilder.vessel" id="vessel_id"
										></selectivity>
        </div>
       </div>
      <div class="form-group">
        <label class="col-md-5 control-label">Pot</label>
        <div class="col-md-7">
         <selectivity list="portList" property="reportBuilder.pot" id="pot_id"
          ></selectivity>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label"> To Date </label>
        <div class="col-md-7 inputGroupContainer">
         <div class="input-group input-append date" id="validToDate">
          <input type="text" class="form-control " name="toDate" id="toDate" ng-model="reportBuilder.toDate" placeholder='dd/mm/yyyy' />
          <span class="input-group-addon add-on">
           <span class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
        </div>
       </div>
       
        <!-- <div class="form-group">
        <label class="col-md-5 control-label">Group By</label>
        <div class="col-md-7">
         <selectivity list="groupByList" property="reportBuilder.groupBy" id="groupBy_id"
										></selectivity>
        </div>
       </div> -->
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-3 col-lg-3">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label">Voyage</label>
        <div class="col-md-7">
         <selectivity list="voyageList" property="reportBuilder.voyage" id="voyage_id"
										></selectivity>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">Slot</label>
        <div class="col-md-7">
         <selectivity list="slotList" property="reportBuilder.slotact" id="slotact_id"
          ></selectivity>
        </div>
       </div>     
       
      
        <div class="form-group">
        <label class="col-md-5 control-label">Activity</label>
        <div class="col-md-7">
         <selectivity list="activityList" property="reportBuilder.activity" id="activity_id"
										></selectivity>
        </div>
       </div>
      </fieldset>
     </div>
     
     
     <div class="col-sm-12 col-md-3 col-lg-3">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label">Pol</label>
        <div class="col-md-7">
         <selectivity list="portList" property="reportBuilder.pol" id="pol_id"
										></selectivity>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">Service</label>
        <div class="col-md-7">
         <selectivity list="serviceList" property="reportBuilder.service" id="service_id"
          ></selectivity>
        </div>
       </div>        
       <div class="form-group">
        <label class="col-md-5 control-label">Location</label>
        <div class="col-md-7">
         <selectivity list="locationList" property="reportBuilder.location" id="location_id"
          ></selectivity>
        </div>
       </div>      
        
      </fieldset>
     </div>
    </div>
        <div class="row book-widget-row">
    <div class="col-sm-12 col-md-12 col-lg-12">
     <div class="col-sm-12 col-md-8 col-lg-8">
      <fieldset>
    <div ng-if="messageHeaderList.length > 0" class=" col-sm-12 col-md-12 col-lg-12">
     <div class="col-sm-12 col-md-12 col-lg-12">
      <header id="btntoggle" data-role="heading" class="btn btn-default col-sm-12 col-md-12 col-lg-12" data-ng-click="isCollapsed = !isCollapsed">
       <div class="row">
        <a>Report Header</a>
       </div>
      </header>
      <div data-role="content" class="col-sm-12 col-md-12 col-lg-12 form-horizontal border-color" data-collapse="isCollapsed"  >
       <ul class="dragList row list-unstyled">
       <li class="col-md-3 col-sm-3 col-lg-3" >
              <div class="row" style="width: 100%" >
              <label  class="control-label col-md-9" >SELECT ALL :</label> 
           <div class="col-md-3">
           <label class="i-checks m-b-none checkbox">
            <input type="checkbox"  data-ng-click="selectAll(selectall)" 
                 data-ng-model="selectall" /><i></i> 
            </label>
           </div>
           </div>
         </li>
        <li data-ng-repeat="column in messageHeaderList" class="col-sm-3 col-md-3 col-lg-3">
         <div class="row" data-ng-drag="column.isDraggable" data-ng-drop="column.isDraggable" data-ng-drop-success="onDropComplete($index, $data,$event)"
          data-ng-drag-data="column" style="width: 100%">
          <label class="control-label col-md-9">{{column.title}} :</label>
          <div class="col-md-3">
           <label class="i-checks m-b-none checkbox">
            <input type="checkbox" data-ng-click="getSelectedColumn(column)" data-ng-model="column.visible" data-ng-disabled="column.isDefault" />
            <i></i>
           </label>
          </div>
         </div>
        </li>
        <li class="col-md-3 col-sm-3 col-lg-3 last-child" data-ng-drop="true" data-ng-drop-success="onDropComplete($index, $data,$event)">
         <div class="row">
          <div class="col-md-4">
           <label class="i-checks m-b-none checkbox"> </label>
          </div>
         </div>
        </li>
       </ul>
       </div>
        
     </div>
    </div>    
   </fieldset>
   </div>
   <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
      <div ng-if="messageHeaderList.length > 0" class="col-sm-12 col-md-12 col-lg-12">
     
      <header id="btntoggle" data-role="heading" class="btn btn-default col-sm-12 col-md-12 col-lg-12" data-ng-click="isCollapsed = !isCollapsed">
       <div class="row">
        <a>Group By</a>
       </div>
      </header>
      
        <div data-role="content" class=" col-sm-12 col-md-12 col-lg-12 form-horizontal border-color" data-collapse="isCollapsed" >
       <ul class="dragList row list-unstyled">
       <li class="col-md-6 col-sm-6 col-lg-6" >
              <div class="row" style="width: 100%">
              <label  class="control-label col-md-9">SELECT ALL :</label> 
           <div class="col-md-3">
           <label class="i-checks m-b-none checkbox">
            <input type="checkbox"  data-ng-click="selectAllGroup(selectallGroup)" 
                 data-ng-model="selectallGroup" /><i></i> 
            </label>
           </div>
           </div>
         </li>
        <li data-ng-repeat="column in messageHeaderList1" class="col-sm-12 col-md-6 col-lg-6">
         <div class="row" data-ng-drag="column.isDraggable" data-ng-drop="column.isDraggable" data-ng-drop-success="onDropComplete1($index, $data,$event)"
          data-ng-drag-data="column" style="width: 100%">
          <label class="control-label col-md-9">{{column.title}} :</label>
          <div class="col-md-3">
           <label class="i-checks m-b-none checkbox">
            <input type="checkbox" data-ng-click="getSelectedColumn1(column)" data-ng-model="column.visible" data-ng-disabled="column.isDefault" />
            <i></i>
           </label>
          </div>
         </div>
        </li>
        <li class="col-sm-12 col-md-2  col-lg-2 last-child" data-ng-drop="true" data-ng-drop-success="onDropComplete1($index, $data,$event)">
         <div class="row">
          <div class="col-md-3">
           <label class="i-checks m-b-none checkbox"> </label>
          </div>
         </div>
        </li>
       </ul>
      </div>
    
    </div>
      
      </fieldset>
   </div>
   </div>
  </div>  
    <div class="form-actions">
     <div class="row">
      <div class="col-md-12 ">
      <a id="salesReportExportLink" stype="display:none"
       href="filePath/SalesReportBuilder.xls" download="SalesReportBuilder.xls"></a>
       <security:authorize access="hasRole('${form_code}_${export}')">
       <button class="btn btn-primary" type="button" class="btn btn-success" ng-click="exportSalesReportExcel()">
        <i class="fa fa-export"></i>
        Export Excel
       </button>
       </security:authorize>
       <security:authorize access="hasRole('${form_code}_${view}')">
      <button class="btn btn-success" ng-click="viewReport()">
            								<i class="fa fa-search"></i>View Report
           							</button></security:authorize>
       <a id="tbPdfExport" stype="display:none" href="filePath/ReportBuilder.xls" download="ReportBuilder.xls"></a>
      </div>
     
      <div class="table-responsive col-sm-12 col-md-12 col-lg-12 m-t-sm" data-ng-if="messageHeaderList.length > 0 && rowCollection.length>0" st-table="displayedCollection" st-safe-src="rowCollection" >
    <table class="table table-striped b-t b-light table-hover dataTable no-footer">
         <thead class="dataTables-Main-Head">
         <tr>
         <th class="width_6"  data-ng-repeat ="column1 in messageHeaderList1" 
          data-ng-class={hide:(!column1.visible)}>{{column1.title}}</th>
          <th class="width_6"  data-ng-repeat ="column in messageHeaderList" 
          data-ng-class={hide:(!column.visible)}>{{column.title}}</th>
         </tr>
        <!--  <tr>
         <th  data-ng-repeat ="column in columnHeader"  data-ng-class={hide:(!column.visible)}>
         <input  data-st-search="{{column.id}}" placeholder="{{column.title}}" class="input-sm form-control" type="search" />
         </th>
         </tr> -->
         </thead>
         <tbody>
     <tr data-ng-repeat ="reportObj in displayedCollection">
       <td class="width_6 padding-number-align text-left"   data-ng-repeat ="column1 in messageHeaderList1" 
          data-ng-class={hide:(!column1.visible)}>
          <span>{{reportObj[column1.id]}}</span>
          
      </td>  
     <td class="width_6 padding-number-align text-right"   data-ng-repeat ="column in messageHeaderList" 
          data-ng-class={hide:(!column.visible)}>
          <span>{{reportObj[column.id]}}</span>
          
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
   </form>
  </div>
 </div>
</div>
