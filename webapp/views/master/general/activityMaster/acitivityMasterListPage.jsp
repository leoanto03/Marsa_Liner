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
       <th class="sorting width_15" st-sort="portCode">Activity Code</th>
       <th class="sorting width_20" st-sort="portName">Activity Name</th>
       <th class="sorting width_30" st-sort="portIsoCode">Activity Short Code</th>
        <th class="sorting width_30" st-sort="portIsoCode">Applicable For</th>
         
       <th class="width_5">Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objActivityMasterItem in displayedCollection">
       <td class="">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </td>
       <td>
         {{objActivityMasterItem.activityCode}}
       </td>
         <td>{{objActivityMasterItem.activityName}}</td>
       <td>{{objActivityMasterItem.activityShortCode}}</td>
       <td>{{objActivityMasterItem.applicablefor}}</td>
       <td class="width_05 td-actions text-center">
        <security:authorize access="hasRole('${form_code}_${modify}')">
         <span>
          <i class="fa  fa-pencil text-success text" data-ng-click="EditRow(objActivityMasterItem.activityCode,$index)"></i>
         </span>
        </security:authorize>
       <security:authorize access="hasRole('${form_code}_${delete}')">
         <span>
          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objActivityMasterItem.activityCode,$index)"></i>
         </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${loc_flag}')"> 
									<span> <i class="fa fa-refresh text-success"
										style="color: blue;" title="ActivitySync" aria-hidden="true"
										data-ng-click="activitySync(objActivityMasterItem.activityCode,$index)"></i>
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
