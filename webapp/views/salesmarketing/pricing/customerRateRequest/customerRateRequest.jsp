<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body padding-0">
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
       <th class="sorting" st-sort="custReqId">REQ. ID</th>
       <th class="sorting" st-sort="custName">CUSTOMER</th>
       <th class="sorting" st-sort="status">STATUS</th>
       <th class="text-center">Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objCustomerRateReqItem in displayedCollection">
       <td class="">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </td>
       <td class="">{{objCustomerRateReqItem.custReqId}}</td>
       <td class="sorting ">{{objCustomerRateReqItem.custName}}</td>
       <td class="sorting ">{{objCustomerRateReqItem.status}}</td>
       <td class=" td-actions text-center">
        <span>
         <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objCustomerRateReqItem.vesselCode,$index)"></i>
        </span>
        <span>
         <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objCustomerRateReqItem.vesselCode,$index)"></i>
        </span>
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