<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <input type="hidden" value="${form_code}" id="form_code_id">
  <div class="panel-body">
   <form name="tscondetaForm" class="form-horizontal" novalidate>
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label">VESSEL</label>
        <div class="col-md-7">
         <selectivity list="vesselList" property="translo.vessel" id="vessel_id" ng-model="translo.vessel" name="vessel_id" friendly-name="VESSEL" form-name="tscondetaForm"></selectivity>
        </div>
       </div>
         <div class="form-group">
        <label class="col-md-5 control-label">EX-VESSEL</label>
        <div class="col-md-7">
         <selectivity list="vesselList" property="translo.exvessel" id="exvessel_id" ng-model="translo.exvessel" name="exvessel_id" friendly-name="EX-VESSEL" form-name="tscondetaForm"></selectivity>
        </div>
       </div>
       <div class="form-group ">
        <label class="col-md-5 control-label">FROM DT</label>
        <div class="col-md-7 ">
         <div class="input-group input-append date" id="fromdateDate">
          <input type="text" class="form-control input-sm" name="fromdate" id="fromdate" ng-model="translo.fromdate" placeholder='dd/mm/yyyy' friendly-name="FROM DATE"
           validation="required" />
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
        <label class="col-md-5 control-label">VOYAGE</label>
        <div class="col-md-7">
         <selectivity list="voyageList" property="translo.voyage" id="voyage_id" ng-model="translo.voyage" name="voyage_id" friendly-name="VOYAGE" form-name="tscondetaForm"></selectivity>
        </div>
       </div>
          <div class="form-group">
        <label class="col-md-5 control-label">EX-VOYAGE</label>
        <div class="col-md-7">
         <selectivity list="exvoyageList" property="translo.exvoyage" id="exvoyage_id" ng-model="translo.exvoyage" name="exvoyage_id" friendly-name="EX-VOYAGE" form-name="tscondetaForm"></selectivity>
        </div>
       </div>
       <div class="form-group ">
        <label class="col-md-5 control-label">TO DT</label>
        <div class="col-md-7 ">
         <div class="input-group input-append date" id="todateDate">
          <input type="text" class="form-control input-sm" name="todate" id="todate" ng-model="translo.todate" placeholder='dd/mm/yyyy' friendly-name="TO DATE"
           validation="required" />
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
       <div class="form-group ">
        <label class="col-md-5 control-label">POL</label>
        <div class="col-md-7">
         <selectivity list="portList" property="translo.pol" id="pol_id" ng-model="translo.pol" name="pol_id" validation="required" friendly-name="PORT"
          form-name="tscondetaForm"></selectivity>
        </div>
       </div>
       
          <div class="form-group ">
        <label class="col-md-5 control-label">POD</label>
        <div class="col-md-7">
         <selectivity list="portList" property="translo.pod" id="pod_id" ng-model="translo.pod" name="pod_id" validation="required" friendly-name="PORT"
          form-name="tscondetaForm"></selectivity>
        </div>
       </div>
     <div class="form-group ">
        <label class="col-md-5 control-label">Quot #</label>
        <div class="col-md-7">
         <input type="text" ng-model="translo.quotation" class="form-control input-sm">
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
    <div class="row">
     <div class="col-sm-12 col-md-12 col-lg-12">
      <div class="content">
       <div class="form-actions">
        <div class="row">
         <div class="col-md-12">
          <button class="btn btn-success" type="button" ng-click="submit() ;isCollapsed=true">
           <i class="fa fa-save"></i>
           Submit
          </button>
          <button class="btn btn-info" type="button" ng-click="reset()">
           <i class="fa fa-close"></i>
           Reset
          </button>
          <button class="btn btn-primary"  data-ng-click="exportData()" type="button">
           <i class="fa fa-print"></i>
           Export Excel
          </button>
           
         </div>
         <div class="excel"></div>
         
        </div>
       </div>
      </div>
     </div>
    </div>
  </div>
  
  <div class="panel-body " st-table="displayedCollection" st-safe-src="rowCollection">
   <div class="table-responsive ">
    <table class="table table-striped b-t b-light table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
       <th class="width_7 text-center" data-ng-repeat="column in messageHeaderList " st-sort="{{column.id}}" data-ng-class={hide:(!column.visible)} rowspan={{column.rowspan}}
        colspan={{column.colspan}}>{{column.title}}</th>
      </tr>
      
     </thead>
     <tbody ng-repeat="objTranslationItem in displayedCollection" ng-if="displayedCollection.length>0">
      <tr>
       <td ng-repeat="column in messageHeaderList"    data-ng-class={hide:(!column.visible)}> {{objTranslationItem[column.id]}}
        <table style="width: 100%">
          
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
  
  
  </form>
 </div>
</div>