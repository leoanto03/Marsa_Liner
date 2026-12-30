<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default" st-table="displayCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body padding-0">
   <div class="table-responsive ">
    <table class="table table-striped b-t b-light table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
       
       <th class="sorting width_10">Bunker ROB Id</th>
       <th class="sorting width_10">Vessel</th>
       <th class="sorting width_10">Voyage</th>
       <th class="sorting width_10">Last Port</th>
        <th class="sorting width_10">Date</th>
       <th class="sorting width_10">LSFO</th>
       <th class="sorting width_10">LSGO</th>
              <th class="sorting width_10">VSFO</th>
       <th class="sorting width_10">VSGO</th>
       <th class="text-center width_10">Action</th>
      </tr>
     </thead>
     <tbody>
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in displayCollection" class="bunker_type_cls">
      <!--  <td class="width_1 text-center">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="selectedTypes[]" ng-checked="selection.indexOf(objItem.bunkerId) > -1" value="{{objItem.bunkerId}}"
          ng-click="toggleSelection(objItem.bunkerId)" class="bulk-delete">
         <i></i>
        </label>
       </td> -->
       <td class="sorting">{{objItem.id}}</td>
       <td class="sorting">{{objItem.vesselCode}}</td>
       <td class="sorting">{{objItem.voyageCode}}</td>
       <td class="sorting">{{objItem.lastPort}}</td>
       <td class="sorting">{{objItem.date}}</td>
       <td class="sorting">{{objItem.lsfo}}</td>
       <td class="sorting">{{objItem.lsgo}}</td>
        <td class="sorting">{{objItem.vsfo}}</td>
       <td class="sorting">{{objItem.vsgo}}</td>
       
      <td class="td-actions text-center">
        <security:authorize access="hasRole('${form_code}_${modify}')">
         <span>
          <i class="fa  fa-pencil text-success text" data-ng-click="editBunker(objItem.id)"></i>
         </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')">
         <span>
          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objItem.id,$index)"></i>
         </span>
        </security:authorize>
       </td>
       <!-- <td class="td-actions text-center width_1">
        <span class="edit-button  padding-right-5" data-ng-click="editBunker(objItem)" tooltip="Edit Row">
         <i class="fa  fa-pencil text-success text"></i>
        </span>
        <span class="delete-button" data-ng-click="deleteRow(objItem.bunkerId,$index)" tooltip="Delete Row">
         <i class="fa fa-trash-o text-danger-dker text"></i>
        </span>
       </td> -->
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
