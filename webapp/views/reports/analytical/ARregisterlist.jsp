<%@ taglib prefix="security"
 uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
  <%@include file="/views/layout/panel-header-form.jsp"%>
    	<input type="hidden" value="${form_code}" id="form_code_id">
  <div class="panel-body">
   <form class="form-horizontal" novalidate name="arform">

    <div class="row book-widget-row">
         <div class="col-sm-12 col-md-3 col-lg-3">
          <div class="form-group">
        <label class="col-md-4 control-label">COMPANY</label>
        <div class="col-md-7">
            <selectivity list="companyList" ng-model="ARregister.company"
             property="ARregister.company" id="company"  object="company"  name="company"
             validation="required" friendly-name="Company Name" form-name = "ARregisterform">
             </selectivity>
        </div>
       </div>  
              </div> 
            <div class="col-sm-12 col-md-3 col-lg-3">
       <div class="form-group">
        <label class="col-md-4 control-label">SERVICE</label>
        <div class="col-md-7">
             <selectivity list="serviceList" ng-model="ARregister.sectorId"
             property="ARregister.sectorId" id="sectorId"  object="sectorId"  name="sectorId"
             validation="required" friendly-name="Service Name" form-name = "ARregisterform">
             </selectivity>
        </div>
       </div>
              </div> 
              
                    <div class="col-sm-12 col-md-3 col-lg-3">
       <div class="form-group">
        <label class="col-md-4 control-label">FROM DATE</label>
        <div class="col-md-7">
       <ng-bs3-datepicker data-ng-model="ARregister.fromDate" name="fromDate" id="fromDate"  />
      <label class="control-label"   id="fromDate" name="fromDate" >{{ARregister.fromDate}}</label>
        </div>
       </div>    
     </div> 
     <div class="col-sm-12 col-md-3 col-lg-3">
       <div class="form-group">
        <label class="col-md-4 control-label">TO DATE</label>
        <div class="col-md-7">
       <ng-bs3-datepicker data-ng-model="ARregister.toDate" name="toDate" id="toDate"  />
      <label class="control-label "  id="toDate" name="toDate" data-ng-model="ARregister.toDate">{{ARregister.toDate}}</label>
        </div>
       </div>
              </div> 

  </div>  
  <div>
   <header id="btntoggle" data-role="heading" class="btn btn-default col-sm-12 col-md-12 col-lg-12"  data-ng-click="isCollapsed = !isCollapsed">
    <div class="row"><a>Report Header</a> </div>
    </header>
  <div  data-role="content" class="form-horizontal panel"  data-collapse="isCollapsed">
   <ul class="dragList row list-unstyled">     
          <li class="col-md-3 col-sm-3 col-lg-3" >
              <div class="row" >
              <label  class="control-label col-md-8" style="width: 61%">SELECT ALL :</label> 
           <div class="col-md-4" style="padding-left: 36px;">
           <label class="i-checks m-b-none checkbox">
            <input type="checkbox"  data-ng-click="selectAll(selectall)" 
          data-ng-model="selectall" /><i style="margin-left: -12px;" ></i> 
            </label>
           </div>
           </div>
         </li>
          <li data-ng-repeat="column in messageHeaderList" 
          class="col-sm-3 col-md-3 col-lg-3">
         <div  class="row" data-ng-drag="column.isDraggable" data-ng-drop="column.isDraggable" data-ng-drop-success="onDropComplete($index, $data,$event)" 
         data-ng-drag-data="column" style="width: 100%">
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
   </div>
  </div>
           <div class="form-actions">
     <div class="row">
      <div class="col-md-12 ">
        <button class="btn btn-success" type="submit" tooltip="Search"
         ng-click="onSearch(ARregister)">
         <i class="fa fa-search"></i> Submit
        </button>
       <button type="reset" class="btn btn-info" tooltip="Reset"   ng-click="reset()">
        <i class="fa fa-undo"></i>Reset
       </button>
       
                    <button id="exportXl" class="btn btn-primary"
           data-ng-click="excel();"
           type="button">
           <i class="fa fa-print"></i> Export Excel
          </button>
      </div>
     </div>
    </div> 
    
         <div class="panel-body " st-table="displayedCollection"
   st-safe-src="rowCollection">
   <div class="widget-body no-padding ">
    <div class="table-responsive ">
     <table
      class="table table-striped b-t b-light table-hover dataTable no-footer">
             <thead class="tr-thead dataTables-Main-Head">
           <th class="width_6"  data-ng-repeat ="column in messageHeaderList" 
            data-ng-class={hide:(!column.visible)}>{{column.title}}</th>
          
       </thead>
      
       <tbody class="tr-tbody"  >
        <tr ng-repeat="ARRegister in rowCollection">
         <td class="width_6 padding-number-align text-center "   data-ng-repeat ="column in messageHeaderList" 
            data-ng-class={hide:(!column.visible)}>
            <span>{{ARRegister[column.id]}}</span>
            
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
  </form>
  </div>
</div>
</div>
