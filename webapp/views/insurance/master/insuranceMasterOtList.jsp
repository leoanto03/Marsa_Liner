<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body float-left padding-0">
   <div class="table-responsive " style="border: 0px solid red">
    <table class="table table-striped b-t b-light table-hover dataTable no-footer" style="border: 0px solid Red">
     <thead class="dataTables-Main-Head">
      <tr>
       <th class="width_1" style="border: 0px solid Red">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       <th class="sorting width_30" st-sort="name">Name</th>
       <th class="sorting width_30" st-sort="forYear">From Date</th>
       <th class="sorting width_30" st-sort="forYear">To Date</th>
       <th class="width_9">Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in displayedCollection">
       <td class="width_1">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </td>
       <td>{{objItem.name}}</td>
       <td>{{objItem.fromDate}}</td>
       <td>{{objItem.toDate}}</td>
       <td class="td-actions">
         <security:authorize access="hasRole('${form_code}_${modify}')">
         <span>
          <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objItem.insuranceMasterId)"></i>
         </span>
        </security:authorize>
        
         <security:authorize access="hasRole('${form_code}_${delete}')">
         <span>
          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objItem.insuranceMasterId)"></i>
         </span>
        </security:authorize>
       
        <security:authorize access="hasRole('${form_code}_${view}')">
       
       
        <span>
          <i class=" fa fa-eye" data-ng-click="viewRow(objItem.insuranceMasterId)"></i>
         </span>
        </security:authorize>
       <!--  <span>
         <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objItem.insuranceMasterId)"></i>
        </span> -->
       <!--  <span>
         <i class="fa  fa-trash-o text-danger text" data-ng-click="deleteRow(objItem.insuranceMasterId)"></i>
        </span> -->
       <!--  <span> <i class="fa   fa-eye text-success text" data-ng-click="viewRow(objItem.insuranceMasterId)"></i>
		</span> --> </td>
       </td>
      </tr>
     </tbody>
    </table>
   </div>
  </div>
  <!-- wrapper-md -->
 </div>
 <!-- Panel Body close -->
</div>
