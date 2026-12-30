<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body padding-0">
   <div class="table-responsive ">
    <table class="table table-striped b-t b-light table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
       <tr>
        <th class="width_12" st-sort="templateName">EDI </th>
        <th class="width_12"></th>
        
        <th class="width_12">Action</th>
       </tr>
      </thead>
      <tbody ng-repeat="objItem in displayedCollection ">
       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
        <td class="width_12">
         <span tooltip="{{objItem.templateName}}" class="tool-tip-span"> {{objItem.templateName}}</span>
        </td>
        <td class="width_12">
        <security:authorize access="hasRole('${form_code}_${add}')">
        <button data-ng-click="GenerateEDI(objItem.id)" class="btn" style="background: rgb(189, 207, 197);">Generate Sample EDI</button></security:authorize>
        </td>
      <td class="td-actions text-center">
      <security:authorize access="hasRole('${form_code}_${modify}')">
        <span>
         <i class="fa  fa-pencil text-success text" data-ng-click="editRowBtn(objItem.id)" tooltip="Edit"></i>
        </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')">
        <span>
         <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objItem.id,$index)" tooltip="Delete"></i>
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