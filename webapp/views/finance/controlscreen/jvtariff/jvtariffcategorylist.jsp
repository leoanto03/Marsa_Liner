<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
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
       <th class="sorting" st-sort="jvTariffNo">JV Tariff No</th>
       <th class="sorting" st-sort="dataOfIssues1">JV Tariff Date</th>
       <th class="sorting" st-sort="jvPartnerName">JV Type</th>
       <th class="sorting" st-sort="jvCategory">JV Category</th>
       <th class="text-center">Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in displayedCollection">
       <td class="">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </td>     
       <td>
        <a ng-click="view(objItem.jvTariffNo)">
         <span tooltip="{{objItem.jvTariffNo}}" class="tool-tip-span font-blue">{{objItem.jvTariffNo}}</span>
        </a>
       </td>
       <td class="sorting ">{{objItem.dataOfIssues}}</td>
       <td class="sorting ">{{objItem.jvPartnerName}}</td>
       <td class="sorting ">{{objItem.jvCategory}}</td>
       <td class=" td-actions text-center">
        <security:authorize access="hasRole('${form_code}_${modify}')">
         <span>
          <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objItem.jvTariffNo,$index)"></i>
         </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')">
         <span>
          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objItem.jvTariffNo,$index)"></i>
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