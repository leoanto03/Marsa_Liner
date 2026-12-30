<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <div class="panel-heading panel-heading-list  font-bold">
   <%@include file="/views/layout/panel-header.jsp"%>
  </div>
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
       <th class="sorting width_30" st-sort="currencyCode">Currency Code</th>
       <th class="sorting width_20" st-sort="currencyName">Currency Name</th>
       <th class="sorting width_20" st-sort="currencyDefault">Currency Default Value</th>
       <th class="sorting width_30" st-sort="currencyFraction">Currency Fraction</th>
       <th class="text-center">Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objTranslationItem in displayedCollection">
       <td class="">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </td>
<!--        <td>{{objTranslationItem.currencyCode}}</td> -->
       <td><a ng-click="view(objTranslationItem)">
		             <span tooltip="{{objTranslationItem.currencyCode}}" class="tool-tip-span font-blue">{{objTranslationItem.currencyCode}}</span>
		         </a>
       </td>
       <td>{{objTranslationItem.currencyName}}</td>
       <td class="text-right">{{objTranslationItem.currencyDefault}}</td>
       <td class="text-right">{{objTranslationItem.currencyFraction}}</td>
      <%--  <td class=" td-actions text-center">
        <security:authorize access="hasRole('F0012_M')">
         <span>
          <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objTranslationItem,$index)"></i>
         </span>
        </security:authorize>
        <security:authorize access="hasRole('F0012_D')">
         <span>
          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objTranslationItem.currencyCode,$index)"></i>
         </span>
        </security:authorize>
       </td> --%>
       <td class=" td-actions text-center">
        <security:authorize access="hasRole('${form_code}_${modify}')">
         <span>
          <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objTranslationItem,$index)"></i>
         </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')">
         <span>
          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objTranslationItem.currencyCode,$index)"></i>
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
  <!-- end widget content -->
 </div>
</div>