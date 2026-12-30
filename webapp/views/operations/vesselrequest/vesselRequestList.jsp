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
        <th class="sorting width_15" st-sort="serviceCode">Vessel</th>
       <th class="sorting width_15" st-sort="serviceCode">Service Name</th>
       <th class="sorting width_15" st-sort="period">Period</th>
       <th class="sorting width_15" st-sort="layCan">Laycan</th>
       <th class="sorting width_25" st-sort="status">Status</th>
       <th class="text-center">Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objVesselRequest in displayedCollection">
       <td class="">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </td>
        <td>{{objVesselRequest.vesselName}}</td>
       <td>{{objVesselRequest.sectorCode}}</td>
       <td>{{objVesselRequest.period}}</td>
       <td>{{objVesselRequest.layCan}}</td>
       <td>{{objVesselRequest.statusText}}</td>
       <td class="width_05 td-actions text-center">
       <security:authorize access="hasRole('${form_code}_${modify}')">
         <span>
          <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objVesselRequest.requestId,objVesselRequest.status)"></i>
         </span>
         <span>
          <i class="fa fa fa-history text-info text" data-ng-click="getObjectHistory(objVesselRequest.requestId)"></i>
         </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')">
         <span>
          <!-- <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objVesselRequest.requestId,$index)"></i> -->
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