<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list"
      st-table="displayedCollection"
      st-safe-src="rowCollection">

  <div class="panel-heading panel-heading-list font-bold">
   <%@include file="/views/layout/panel-header.jsp"%>
  </div>

  <div class="panel-body float-left padding-0">
   <div class="table-responsive">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
       <th class="width_1">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]"><i></i>
        </label>
       </th>
       <th class="sorting width_20" st-sort="docNo">Doc No</th>
       <th class="sorting width_20" st-sort="finalizedOn">Finalized On</th>
       <th class="sorting width_15" st-sort="monthYear">Months</th>
       <th class="sorting width_15 text-right" st-sort="outputVat">Output VAT</th>
       <th class="sorting width_15 text-right" st-sort="inputVat">Input VAT</th>
       <th class="sorting width_15 text-right" st-sort="netPayable">Payable</th>
       <th class="sorting width_15" st-sort="paymentVoucher">Payment Voucher</th>
       <th class="sorting width_10">Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0 ? 'even' : 'odd'"
          ng-repeat="item in displayedCollection">

       <td>
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]"><i></i>
        </label>
       </td>

       <td>
        <a ng-click="view(item.docNo)">
         <span tooltip="{{item.docNo}}" ng-click="view(item.docNo)"
               class="tool-tip-span font-blue">{{item.docNo}}</span>
        </a>
       </td>

       <td>{{item.finalizedOn | date:'dd-MM-yyyy HH:mm'}}</td>

       <td>{{formatMonthYear(item.monthYear)}}</td>

       <td class="text-right">{{item.outputVat | number:2}}</td>

       <td class="text-right">{{item.inputVat | number:2}}</td>

       <td class="text-right">{{item.netPayable | number:2}}</td>

       <td>{{item.paymentVoucher || '-'}}</td>

       <!-- Actions -->
       <td class="td-actions text-center">
<%--         <security:authorize access="hasRole('${form_code}_${modify}')">
         <span>
          <i class="fa fa-pencil text-success text"
             data-ng-click="editRow(item, $index)"></i>
         </span>
        </security:authorize> --%>
        <security:authorize access="hasRole('${form_code}_${delete}')">
         <span ng-if="!item.paymentVoucher">
          <i class="fa fa-trash-o text-danger-dker text"
             data-ng-click="deleteRow(item.docNo, $index)"></i>
         </span>
        </security:authorize>
       </td>

      </tr>

      <!-- Empty state -->
      <tr ng-if="displayedCollection.length === 0">
       <td colspan="9" class="text-center" style="padding:20px;">
        No VAT Return records found.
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