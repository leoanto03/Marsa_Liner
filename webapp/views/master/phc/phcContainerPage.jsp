<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
<div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
<%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body float-left padding-0">
   <div class="table-responsive ">
    <table class="table table-striped b-t b-light table-hover dataTable no-footer" style="border:0px solid Red">
     <thead class="dataTables-Main-Head">
      <tr>
        <th class="width_1" style="border:0px solid Red">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </th>
       <th class="sorting width_20" st-sort="containerType">Container Type</th>
       <th class="sorting width_20" st-sort="containerGroupId">Container Group</th>
       <th class="sorting width_20" st-sort="containerDescription">Container Description</th>
       <th>Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objphccontainerItem in displayedCollection">
      
       <td class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></td>
       <td>{{objphccontainerItem.containerType}}</td>
       <td>{{objphccontainerItem.containerGroupId}}</td>
       <td>{{objphccontainerItem.containerDescription}}</td>
        <td class=" td-actions text-center">
        <security:authorize access="hasRole('${form_code}_${modify}')">
         <span>
          <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objphccontainerItem,$index)"></i>
         </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')">
         <span>
          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objphccontainerItem.containerTypeId,$index)"></i>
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