<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body float-left padding-0">
   <div class="table-responsive ">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
       <th class="width_1">
       <label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label>
       </th>
       <th class="sorting" st-sort="subGroupCode">Group Code</th>
       <th class="sorting" st-sort="subGroupName">Group Name</th>
       <th class="sorting" st-sort="grpHeadCode">Category</th>
       <th class="text-center">Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objSubGrpAcctBean in displayedCollection">
       <td class="">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </td>
<!--        <td class="">{{objSubGrpAcctBean.subGroupCode}}</td> -->
       <td><a ng-click="view(objSubGrpAcctBean.subGroupCode)">
		             <span tooltip="{{objSubGrpAcctBean.subGroupCode}}" class="tool-tip-span font-blue">{{objSubGrpAcctBean.subGroupCode}}</span>
		         </a>
       </td>
       <td class="sorting ">{{objSubGrpAcctBean.subGroupName}}</td>
       <td class="sorting ">{{objSubGrpAcctBean.grpHeadCode}}</td>
       <td class=" td-actions text-center">
        <security:authorize access="hasRole('${form_code}_${modify}')">
         <span>
          <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objSubGrpAcctBean,$index)"></i>
         </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')">
         <span>
          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objSubGrpAcctBean.subGroupCode,$index)"></i>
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