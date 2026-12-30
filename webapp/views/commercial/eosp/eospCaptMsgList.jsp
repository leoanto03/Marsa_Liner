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
       <th class="sorting width_15" st-sort="serviceCode">Voyage</th>
       <th class="sorting width_15" st-sort="period">Port</th>
       <th class="sorting width_15" st-sort="layCan">Eosp Dt.</th>
       <th class="sorting width_25" st-sort="status">Distance</th>
       <th class="sorting width_25" st-sort="status">Hfo Rob</th>
       <th class="sorting width_25" st-sort="status">Mgo Rob</th>
       <th class="sorting width_25" st-sort="status">Fw Rob</th>
       <th class="sorting width_25" st-sort="status">Wind Direction</th>
       <th class="sorting width_25" st-sort="status">Sea Condition</th>
       <th class="text-center">Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objEospCaptMsg in displayedCollection">
       <td class="">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </td>
       <td>{{objEospCaptMsg.voyage}}</td>
       <td>{{objEospCaptMsg.port}}</td>
       <td>{{objEospCaptMsg.eospDate}}</td>
       <td>{{objEospCaptMsg.distanceCovered}}</td>
       <td>{{objEospCaptMsg.hfo_Rob}}</td>
       <td>{{objEospCaptMsg.mgo_Rob}}</td>
       <td>{{objEospCaptMsg.fw_Rob}}</td>
       <td>{{objEospCaptMsg.windforce}}</td>
       <td>{{objEospCaptMsg.seaCondition}}</td>       
       <td class="width_05 td-actions text-center">
       <security:authorize access="hasRole('${form_code}_${modify}')">
         <span>
          <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objEospCaptMsg.requestId,objEospCaptMsg.status)"></i>
         </span>
         <span>
          <i class="fa fa fa-history text-info text" data-ng-click="getObjectHistory(objEospCaptMsg.requestId)"></i>
         </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')">
         <span>
          <!-- <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objEospCaptMsg.requestId,$index)"></i> -->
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