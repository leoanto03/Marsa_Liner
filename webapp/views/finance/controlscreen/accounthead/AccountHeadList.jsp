<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <!-- <div class="panel-heading panel-heading-list padding-right-0 padding-left-0 float-left font-bold"> -->   
   <%@include file="/views/layout/panel-header.jsp"%>
  <!-- </div> -->
  <div class="panel-body float-left padding-0">
   <div class="table-responsive ">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
     <thead>
     <tr>
       <th class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></th>
       <th class="sorting width_30" st-sort="groupHeadCode">Group Code</th>
       <th class="sorting width_35" st-sort="subGroupAcctCode">Account Head Code</th>
       <th class="sorting width_30" st-sort="subGrpAcctName">Account Head Name</th>
       	<th class="sorting width_5" st-sort="Active">Active</th>
       
       <th class="text-center">Action</th>
      </tr>
      </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objGroupHeadItem in displayedCollection">
       <td class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></td>
<!--         <td class="sorting">{{objGroupHeadItem.subGroupAccountCode}}</td> -->
        <td class="sorting" ng-if="objGroupHeadItem.acctHeadStatus=='Y'"><a ng-click="view(objGroupHeadItem.accountHeadCode)">
		             <span tooltip="{{objGroupHeadItem.subGroupAccountCode}}" class="tool-tip-span font-blue">{{objGroupHeadItem.subGroupAccountCode}}</span>
		         </a>
       </td>
       
       <td class="sorting" ng-if="objGroupHeadItem.acctHeadStatus=='N'" style="color: #FF0000;"><a ng-click="view(objGroupHeadItem.accountHeadCode)">
		             <span tooltip="{{objGroupHeadItem.subGroupAccountCode}}" class="tool-tip-span font-red">{{objGroupHeadItem.subGroupAccountCode}}</span>
		         </a>
       </td>
       
       <td class="" ng-if="objGroupHeadItem.acctHeadStatus=='Y'">{{objGroupHeadItem.accountHeadCode}}</td>
              <td class="" ng-if="objGroupHeadItem.acctHeadStatus=='N'" style="color: #FF0000;">{{objGroupHeadItem.accountHeadCode}}</td>
       
       <td class="sorting" ng-if="objGroupHeadItem.acctHeadStatus=='Y'">{{objGroupHeadItem.accountHeadName}}</td>
              <td class="sorting" ng-if="objGroupHeadItem.acctHeadStatus=='N'" style="color: #FF0000;">{{objGroupHeadItem.accountHeadName}}</td>
       
              <td class="sorting" ng-if="objGroupHeadItem.acctHeadStatus=='Y'">{{objGroupHeadItem.acctHeadStatus}}</td>
                            <td class="sorting" ng-if="objGroupHeadItem.acctHeadStatus=='N'" style="color: #FF0000;">{{objGroupHeadItem.acctHeadStatus}}</td>
              
       
       <td class=" td-actions text-center">
        <security:authorize access="hasRole('${form_code}_${modify}')">
         <span>
          <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objGroupHeadItem.accountHeadCode,$index)"></i>
         </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')">
         <span>
          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objGroupHeadItem.accountHeadCode,$index)"></i>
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