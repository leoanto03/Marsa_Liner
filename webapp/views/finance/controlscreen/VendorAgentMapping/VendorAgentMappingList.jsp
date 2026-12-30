<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body padding-0">
   <div class="table-responsive ">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
      <th class="width_1"><label class="i-checks m-b-none">
							</label></th>
       <th class="sorting width_10" st-sort="empId">Employee Id</th>
       <th class="sorting width_11" st-sort="empName">Employee Name</th>
<!--        <th class="sorting width_15" st-sort="port">Port</th> -->
	   <th class="sorting width_5" st-sort="vendorCode">Vendor Code</th>
       <th class="sorting width_11" st-sort="vendorName">Vendor Name</th>
       <th class="sorting width_15" st-sort="vendorCountry">Country Name</th>
   	   <th class="text-center width_10">Action</th>
      </tr>
     
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="vendoragentmapping in displayedCollection">
       <td class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></td>
                             <td class="width_8" ng-bind="vendoragentmapping.empId"></td> 
							 <td class="width_20" ng-bind="vendoragentmapping.empName"></td> 
							 <!-- <td class="width_20" ng-bind="vendoragentmapping.port"></td> -->
							 <td class="width_15" ng-bind="vendoragentmapping.vendorCode"></td>
							<td class="width_28" ng-bind="vendoragentmapping. vendorName"></td>
							<td class="width_30" ng-bind="vendoragentmapping.vendorCountry"></td>
							<td class=" td-actions text-center">
							<security:authorize access="hasRole('${form_code}_${delete}')">
							<span> <i
									class="fa fa-trash-o text-danger-dker text"
									data-ng-click="deleteRow($index, vendoragentmapping.empId, vendoragentmapping.vendorCode)"></i>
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