<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body float-left padding-0">
   <div class="table-responsive ">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
     <thead>
      <tr>
       <th class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></th>
       <th class="sorting width_15" st-sort="statutoryCode">Statutory Code</th>
       <th class="sorting width_15" st-sort="name">Name</th>
       <th class="sorting width_15" st-sort="deptName">Dept Name</th>
       <th class="sorting width_15" st-sort="designation">Designation</th>
       <th class="sorting width_15" st-sort="countryName">Country Name</th>
       <th class="sorting width_20" st-sort="nature">Nature</th>
       <th class="text-center">Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objgovtstatutoryItem in displayedCollection">
       <td class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></td>
       <td>{{objgovtstatutoryItem.statutoryCode}}</td>
       <td>{{objgovtstatutoryItem.name}}</td>
       <td>{{objgovtstatutoryItem.deptName}}</td>
       <td>{{objgovtstatutoryItem.designation}}</td>
       <td>{{objgovtstatutoryItem.countryName}}</td>
       <td>{{objgovtstatutoryItem.nature}}</td>
       <td class=" td-actions text-center">
        <security:authorize access="hasRole('${form_code}_${modify}')">
         <span>
          <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objgovtstatutoryItem,$index)"></i>
         </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')">
         <span>
          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objgovtstatutoryItem.statutoryCode,$index)"></i>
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
  <!-- end widget content -->
 </div>
</div>