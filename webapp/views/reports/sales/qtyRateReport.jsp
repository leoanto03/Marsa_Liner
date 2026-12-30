<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="panel-heading panel-heading-form font-bold">
 <%--  <div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%> --%>
   <ol class="breadcrumb padding-left-0">
    <li>
     <a>Sales & Marketing</a>
    </li>
    <li>
     <a>Reports</a>
    </li>
    <li>
      Qty Vs Rate
    </li>
   </ol>
  </div>
  <div class="panel-body">
   <form class="form-horizontal" ng-submit="search(qtyrate)">
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label">Customer</label>
        <div class="col-md-7">
             <selectivity list="mlomaster" property="qtyrate.mloshtname" id="mlo_id" ng-model="qtyrate.mloshtname" name="mlo_id" ></selectivity>
          
       
        </div>
       </div>
       
        <div class="form-group">
        <label class="col-md-5 control-label">SECTOR</label>
        <div class="col-md-7">
             <selectivity list="sectorList" property="qtyrate.sector" id="sector_id" ng-model="qtyrate.sector" name="sector_id" ></selectivity>
          
       
        </div>
       </div>
    
       <div class="form-group">
        <label class="col-md-5 control-label">Container Type</label>
        <div class="col-md-7">
    
         <selectivity list="containerList" property="qtyrate.contType" id="contType_id" ng-model="qtyrate.contType" name="contType_id" ></selectivity>
        </div>
       </div>
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label">POL</label>
        <div class="col-md-7">
        <selectivity list="port" property="qtyrate.pol" id="pol_id" ng-model="qtyrate.pol" name="pol_id" ></selectivity>
        
     
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">POD</label>
        <div class="col-md-7">
          <selectivity list="port" property="qtyrate.pod" id=pod_id" ng-model="qtyrate.pod" name="pod_id" ></selectivity>
        
     
     
        </div>
       </div>
         <div class="form-group">
        <label class="col-md-5 control-label">Shipment Terms</label>
        <div class="col-md-7">
          <selectivity list="termsofshipmentList" property="qtyrate.shipmentterms" id=shipmentterms_id" ng-model="qtyrate.shipmentterms" name="shipmentterms_id" ></selectivity>
        
     
     
        </div>
       </div>
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label">Valid From </label>
        <div class="col-md-6 inputGroupContainer">
         <div class="input-group input-append date" id="validFromDate">
          <input type="text" class="form-control " name="validFrom" id="validFrom" ng-model="qtyrate.validFrom" placeholder='dd/mm/yyyy' />
          <span class="input-group-addon add-on">
           <span class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">Valid To </label>
        <div class="col-md-6 inputGroupContainer">
         <div class="input-group input-append date" id="validToDate">
          <input type="text" class="form-control " name="validTo" id="validTo" ng-model="qtyrate.validTo" placeholder='dd/mm/yyyy' />
          <span class="input-group-addon add-on">
           <span class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
        </div>
       </div>
     
      </fieldset>
     </div>
    </div>
    <div ng-if="messageHeaderList.length > 0">
     <div>
      <header id="btntoggle" data-role="heading" class="btn btn-default col-sm-12 col-md-12 col-lg-12" data-ng-click="isCollapsed = !isCollapsed">
       <div class="row">
        <a>Report Header</a>
       </div>
      </header>
      <div data-role="content" class="form-horizontal" data-collapse="isCollapsed">
       <ul class="dragList row list-unstyled">
        <li data-ng-repeat="column in messageHeaderList" class="col-sm-3 col-md-3 col-lg-3">
         <div class="row" data-ng-drag="column.isDraggable" data-ng-drop="column.isDraggable" data-ng-drop-success="onDropComplete($index, $data,$event)"
          data-ng-drag-data="column" style="width: 100%">
          <label class="control-label col-md-8">{{column.title}} :</label>
          <div class="col-md-4">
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
   
    <div class="form-actions">
     <div class="row">
      <div class="col-md-12 ">
            <div class="col-md-1 ">
      
      <span class ="padding-left-10">
		 		<a class="btn btn-success btn-sm" data-ng-click="helpVideo('Quantity_vs_Rate','Quantity vs Rate Help')"> Help video </a>	         	
		    </span>
		    </div>
		   
       <security:authorize access="hasRole('${form_code}_${search}')">
       <button class="btn btn-success" type="submit" tooltip="Search">
        <i class="fa fa-search"></i>
        Search
       </button>
       </security:authorize>
       
       <button class="btn btn-info" type="button" class="btn btn-success" tooltip="Reset" ng-click="resetData()">
        <i class="fa fa-undo"></i>
        Reset
       </button>
        <security:authorize access="hasRole('${form_code}_${export}')">
       <button class="btn btn-primary" type="button" class="btn btn-success" ng-click="exportData(qtyrate)">
        <i class="fa fa-export"></i>
        Export Excel
       </button>
       </security:authorize>
       <div class="excel"></div>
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
     <a>Qty Vs Rate</a>
    </li>
   </ol>
  </div>
  <div class="panel-body " st-table="displayedCollection" st-safe-src="rowCollection">
   <div class="table-responsive ">
    <table class="table table-striped b-t b-light table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
       <th class="width_7 text-center" data-ng-repeat="column in messageHeaderList " data-ng-class={hide:(!column.visible)} rowspan={{column.rowspan}}
        colspan={{column.colspan}}>{{column.title}}</th>
      </tr>
      <tr>
       <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('D20'))} >Rate</th>
       <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('D20'))} >Qty</th>
      <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('D40'))} >Rate</th>
       <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('D40'))} >Qty</th>
       <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('M20'))} >Rate</th>
       <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('M20'))} >Qty</th>
       <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('M40'))} >Rate</th>
       <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('M40'))} >Qty</th>
       <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('R20'))} >Rate</th>
       <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('R20'))} >Qty</th>
       <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('R40'))} >Rate</th>
       <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('R40'))} >Qty</th>
        <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('OOG20'))} >Rate</th>
       <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('OOG20'))} >Qty</th>
       <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('OOG40'))} >Rate</th>
       <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('OOG40'))} >Qty</th>
       
      </tr>
     </thead>
     <tbody ng-repeat="objTranslationItem in displayedCollection" ng-if="displayedCollection.length>0">
      <tr>
       <td ng-repeat="column in messageHeaderList" ng-switch on="column.title" rowspan={{column.rowspan}} colspan={{column.colspan}} data-ng-class={hide:(!column.visible)}>
        <table style="width: 100%">
         <tr>
          <td class="width_10" ng-switch-when="Customer">{{objTranslationItem.mloshortname}}</td>
          <td class="width_10" ng-switch-when="TERMS OF SHIPMENT">{{objTranslationItem.shipment}}</td>
          <td class="width_10" ng-switch-when="Quotation">{{objTranslationItem.quotationNo}}</td>
          <td class="width_15" ng-switch-when="Quotation Date">{{objTranslationItem.quotationdt}}</td>
          <td class="width_15" ng-switch-when="Quotation Type">{{objTranslationItem.quotationType}}</td>
          <td class="width_15" ng-switch-when="Sailing Date">{{objTranslationItem.sailingdt}}</td>          
          <td class="width_15" ng-switch-when="POL">{{objTranslationItem.pol}}</td>
          <td class="width_10" ng-switch-when="POD">{{objTranslationItem.pod}}</td>
          <td class="width_10" ng-switch-when="Valid From">{{objTranslationItem.validfrom}}</td>
          <td class="width_10" ng-switch-when="Valid To">{{objTranslationItem.validto}}</td>
          <td class="width_10" ng-switch-when="D20">{{objTranslationItem.rateD20}}</td>
          <td class="width_10" ng-switch-when="D20">{{objTranslationItem.quatityD20}}</td>
          <td class="width_10" ng-switch-when="D40">{{objTranslationItem.rateD40}}</td>
          <td class="width_10" ng-switch-when="D40">{{objTranslationItem.quatityD40}}</td>
          <td class="width_10" ng-switch-when="M20">{{objTranslationItem.rateM20}}</td>
          <td class="width_10" ng-switch-when="M20">{{objTranslationItem.quatityM20}}</td>
          <td class="width_10" ng-switch-when="M40">{{objTranslationItem.rateM40}}</td>
          <td class="width_10" ng-switch-when="M40">{{objTranslationItem.quatityM40}}</td>
          <td class="width_10" ng-switch-when="R20">{{objTranslationItem.rateR20}}</td>
          <td class="width_10" ng-switch-when="R20">{{objTranslationItem.quatityR20}}</td>
          <td class="width_10" ng-switch-when="R40">{{objTranslationItem.rateR40}}</td>
          <td class="width_10" ng-switch-when="R40">{{objTranslationItem.quatityR40}}</td>
           <td class="width_10" ng-switch-when="OOG20">{{objTranslationItem.rateOOG20}}</td>
          <td class="width_10" ng-switch-when="OOG20">{{objTranslationItem.quatityOOG20}}</td>
          <td class="width_10" ng-switch-when="OOG40">{{objTranslationItem.rateOOG40}}</td>
          <td class="width_10" ng-switch-when="OOG40">{{objTranslationItem.quatityOOG40}}</td>
         </tr>
        </table>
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