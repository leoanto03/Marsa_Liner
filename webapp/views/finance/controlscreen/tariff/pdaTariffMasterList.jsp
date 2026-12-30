<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body float-left padding-0">
   <div class="table-responsive">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
       <th class="sorting width_3" st-sort="vesselName">Vessel Name</th>
       <th class="sorting width_05" st-sort="portCode">Port</th>
       <th class="sorting width_05" st-sort="terminalCode">Terminal</th>
       <th class="sorting width_05" st-sort="validityFrom">Valid From</th>
       <th class="sorting width_05" st-sort="validityTo">Valid To</th>
       <th class="sorting width_05 text-right" st-sort="grandTotal">Total</th>
       <th class="width_05">Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="item in displayedCollection">
       <td><span class="tool-tip-span font-blue">{{item.vesselName || item.vesselCode}}</span></td>
       <td>{{item.portCode}}</td>
       <td>{{item.terminalCode}}</td>
       <td>{{item.validityFrom}}</td>
       <td>{{item.validityTo}}</td>
       <td class="text-right">{{item.currencyCode}} {{item.grandTotal | number:2}}</td>
       <td class="td-actions text-center">
        <span><i class="fa fa-eye text-info text" title="View" data-ng-click="onView(item)"></i></span> 
        <security:authorize access="hasRole('${form_code}_${modify}')">
         <span><i class="fa fa-pencil text-success text" title="Edit" data-ng-click="editRow(item)"></i></span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')">
         <span><i class="fa fa-trash-o text-danger-dker text" title="Delete" data-ng-click="deleteRow(item)"></i></span>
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

<script type="text/ng-template" id="pdaDeleteModal">
<div class="modal-header">Are you sure you want to delete the tariff for {{deleteItem.vesselName || deleteItem.vesselCode}} at {{deleteItem.portCode}}?</div>
<div class="modal-footer">
 <button class="btn btn-info" type="button" ng-click="confirm()">OK</button>
 <button class="btn btn-danger" type="button" ng-click="closeThisDialog()">Cancel</button>
</div>
</script>
