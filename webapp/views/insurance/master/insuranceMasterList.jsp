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
         <th class="sorting width_25" st-sort="vesselCode">Vessel</th>
       <th class="sorting width_25" st-sort="vesselCode">Vessel Name</th>
       <th class="sorting width_25" st-sort="ownerName">Owned/Chartered</th>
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
        <td>{{objItem.vesselCode}}</td>
        <td>{{objItem.vesselName}}</td>
       <td>{{objItem.ownerName}}</td>
       <td class="td-actions text-left">
       <security:authorize access="hasRole('${form_code}_${modify}')">
        <span>
         <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objItem.vesselCode,objItem.ownerType)"></i></span>
         </security:authorize>
         <security:authorize access="hasRole('${form_code}_${delete}')">
         <span>
         <i class="fa  fa-trash-o text-danger text" data-ng-click="deleteRow(objItem.insuranceMasterId)"></i>
        </span>
        </security:authorize>
       </td>
      </tr>
     </tbody>
    </table>
     <footer class="panel-footer panel-footer-list">
	    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
	   </footer>
   </div>
  </div>
  <!-- wrapper-md -->
 </div>
 <!-- Panel Body close -->
</div>
