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
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </th>
       <th class="sorting width_20" st-sort="vesselName">Vessel Name</th>
       <th class="sorting width_15" st-sort="status">Status</th>
       <th class="sorting width_15" >Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objVesselApproval in displayedCollection">
       <td class="">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </td>
       <td> <a ng-click="view(objVesselApproval.vesselApprovalId)">
		             <span tooltip="{{objVesselApproval.vesselName}}" class="tool-tip-span font-blue">{{objVesselApproval.vesselName}}</span>
		         </a>
       </td>
       <td>{{objVesselApproval.statusName}}</td>
       <td class="td-actions text-center">
        <security:authorize access="hasRole('${form_code}_${modify}')">
         <span>
          <i class="fa  fa-pencil text-success text" data-ng-click="vesselApprovalEdit(objVesselApproval.vesselApprovalId)"></i>
         </span>
        </security:authorize>
       
        <!-- <span>
         <i class="fa  fa-pencil text-success text" data-ng-click="vesselApprovalEdit(objVesselApproval.vesselApprovalId)"></i>
        </span> -->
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