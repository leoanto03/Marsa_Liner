<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<style>
.text-wrap{white-space:nowrap;}
.text-wrap-amtusd{  padding: 8px 5px 8px 5px !important;}
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <div class="panel-heading panel-heading-list padding-right-0 padding-left-0">

   <%@include file="/views/layout/panel-header.jsp"%>
    <input type="hidden" value="${form_code}" id="form_code_id">
  </div><!-- /panel-heading -->
  <div class="panel panel-default">
   <div class="panel-body" st-table="displayedCollection" st-safe-src="rowCollection">
   <div class="table-responsive">
    <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%" role="grid" aria-describedby="dt_basic_info">
     <thead class="dataTables-Main-Head">
      <tr role="row">
       <th class="width_1"></th>
       <th class="sorting width_12" st-sort="objListItem.customerCode">Customer Code</th>
       <th class="sorting width_30" st-sort="objListItem.customerName">Customer Name</th>
        <th class="sorting width_10" st-sort="objListItem.payerCode">Payer Code</th>
       <th class="sorting width_30" st-sort="objListItem.payerName">Payer Name</th>
       <th class="sorting width_8">Action</th>
       <!-- <th>Action</th> -->
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="collection in displayedCollection">
       <td class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></td>
       <td>{{collection.customerCode}}</td>
       <td>{{collection.customerName}}</td>
       <td>{{collection.payerCode}}</td>
       <td>{{collection.payerName}}</td>
	 <td class=" td-actions text-center">
        
        <security:authorize access="hasRole('${form_code}_${delete}')">
         <span>
          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(collection.customerCode,collection.payerCode)"></i>
         </span>
        </security:authorize>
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
 