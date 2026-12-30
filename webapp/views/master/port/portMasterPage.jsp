<style>
.inactive {
    color: red !important;
    
}
 
</style> 
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body float-left padding-0">
   <div class="table-responsive ">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
       <th class="width_1">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </th>
       <th class="sorting width_12" st-sort="portCode">Port Code</th>
       <th class="sorting width_20" st-sort="portName">Port Name</th>
       <th class="sorting width_15" st-sort="portIsoCode">Port ISO Code</th>
       <th class="sorting width_15" st-sort="countryName">Country</th>
        <th class="sorting width_10" st-sort="portIsoCode">Type</th>
         <th class="sorting width_10" st-sort="portStatus">Active</th>
       <th class="width_10">Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr   ng-repeat="objPortMasterItem in displayedCollection">
       <td class="">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </td>
 
       <td   >
       	   <a ng-click="view(objPortMasterItem)" ng-if="objPortMasterItem.portStatus=='N'">
		             <span tooltip="{{objPortMasterItem.portCode}}" class="tool-tip-span font-red">{{objPortMasterItem.portCode}}</span>
		         </a>
		           <a ng-click="view(objPortMasterItem)" ng-if="objPortMasterItem.portStatus=='Y'">
		             <span tooltip="{{objPortMasterItem.portCode}}" class="tool-tip-span font-blue">{{objPortMasterItem.portCode}}</span>
		         </a>
	</td>
       <td data-ng-class="{inactive:objPortMasterItem.portStatus=='N'}">{{objPortMasterItem.portName}}</td> 
       <td data-ng-class="{inactive:objPortMasterItem.portStatus=='N'}">{{objPortMasterItem.portIsoCode}}</td>
       <td data-ng-class="{inactive:objPortMasterItem.portStatus=='N'}">{{objPortMasterItem.countryName}}</td>
       <td data-ng-class="{inactive:objPortMasterItem.portStatus=='N'}"> {{objPortMasterItem.portType}}</td>
         <td data-ng-class="{inactive:objPortMasterItem.portStatus=='N'}">{{objPortMasterItem.portStatus}}</td>
       <td class="width_10 td-actions text-center">
        <security:authorize access="hasRole('${form_code}_${modify}')">
         <span>
          <i class="fa  fa-pencil text-success text" data-ng-click="EditRow(objPortMasterItem.portCode,$index)"></i>
         </span>
        </security:authorize>
       <security:authorize access="hasRole('${form_code}_${delete}')">
         <span>
          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objPortMasterItem.portCode,$index)"></i>
         </span>
        </security:authorize>
         <security:authorize access="hasRole('${form_code}_${loc_flag}')"> 
									<span> <i class="fa fa-refresh text-success"
										style="color: blue;" title="SyncVoyage" aria-hidden="true"
										data-ng-click="syncVoyage(objPortMasterItem.portCode,$index)"></i>
									</span>
								 </security:authorize>  
       </td>
      </tr>
     </tbody>
    </table>
   </div>
   <footer class="panel-footer panel-footer-list">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
 </div>
</div>
