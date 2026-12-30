<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default"  st-table="displayedCollection" st-safe-src="rowCollection" >
   <%@include file="/views/layout/panel-header.jsp"%> 
  
   <div class="panel-body float-left padding-0">
   <div class="table-responsive ">
    <table class="table table-striped b-t b-light table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
       <th class="width_1"></th>
       <th class="sorting width_2" st-sort="container_type_id">Container ID</th>
       <th class="sorting width_3" st-sort="container_type">Container Type</th>
       <th class="sorting width_2" st-sort="group_id">Group ID</th>
       <th class="sorting width_3" st-sort="description">Description</th>
       <th class="sorting width_2">Action</th>
      </tr>
     </thead>
     <tbody>
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in displayedCollection">
       <td class="width_1"><label class="i-checks m-b-none">
              <input type="checkbox" name="selectedTypes[]" ng-checked="selection.indexOf(objItem.container_type_id) > -1" value="{{objItem.container_type_id}}"  ng-click="toggleSelection(objItem.bunkerId)"  class="bulk-delete">
              <i></i>
             </label></td>
       <td class="sorting width_5">{{objItem.container_type_id}}</td>
       <td class="sorting width_10">{{objItem.container_type}}</td>
       <td class="sorting width_5">{{objItem.group_id}}</td>
       <td class="sorting width_10">{{objItem.description}}</td>
       <td class="td-actions text-center width_1">
        <security:authorize access="hasRole('${form_code}_${modify}')">
        <span class="edit-button  padding-right-5" data-ng-click="editbookingRequest(objItem)" tooltip="Edit Row">
         <i class="fa  fa-pencil text-success text"></i>
        </span>
        </security:authorize>
         <security:authorize access="hasRole('${form_code}_${delete}')">
        <span class="delete-button" data-ng-click="deleteRow(objItem.container_type_id)" tooltip="Delete Row">
         <i class="fa fa-trash-o text-danger-dker tex"></i>
        </span>
        </security:authorize>
       </td>
      </tr>
      <tr x-ng-show="showEmptyLabel">
       <td colspan="6">No Records Found</td>
      </tr>
     </tbody>
    </table>
   </div>
   <footer class="panel-footer">
	   
     <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>					
  </div>
 </div>
</div>

