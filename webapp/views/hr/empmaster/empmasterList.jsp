<style>


.brk{
width:120px;
     display:block;
    word-break:break-all;
}


.inactive {
    color: red !important;
    
}
 


</style>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
    <div class="panel-body padding-0">
   <div class="table-responsive ">
   <table class="table table-striped b-t b-light table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
      <tr>
       <th class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></th>
       <th class="sorting width_15" st-sort="empName">User Name</th>
       <th class="sorting width_11" st-sort="empIdNew">User Id</th>
       <th class="sorting width_10" st-sort="company">Location</th>
       <th class="sorting width_20" st-sort="dept">Department</th>
       <th class="sorting width_20" st-sort="dsgn">Designation</th>
       <th class="sorting width_10" st-sort="doj">Date Of Joining</th>
       <th class="sorting width_8" st-sort="doj">Is Agent</th>
       <th class="sorting width_5 " st-sort="doj">Port</th> 
        <th class="sorting width_5 " st-sort="isActive">Active</th> 
       
         <th class="text-center">Action</th>
      </tr>
      <tr>
      <th>
      </th>
      <th>
         <input st-search="empName" placeholder="Name" class="input-sm form-control" type="search" />
        </th>
         <th>
         <input st-search="empId" placeholder="ID" class="input-sm form-control" type="search" />
        </th>
        <th>
         <input st-search="company" placeholder="Location" class="input-sm form-control" type="search" />
        </th>
        <th>
         <input st-search="dept" placeholder="Dept" class="input-sm form-control" type="search" />
        </th>
        <th>
         <input st-search="dsgn" placeholder="Dsgn" class="input-sm form-control" type="search" />
        </th>
        <th>
         <input st-search="doj" placeholder="DOJ" class="input-sm form-control" type="search" />
        </th>
        <th>
         <input st-search="agent" placeholder="Agent" class="input-sm form-control" type="search" />
        </th>
        <th>
         <input st-search="port" placeholder="Port" class="input-sm form-control" type="search" />
        </th> 
          <th>
         <input st-search="isActive" placeholder="Active" class="input-sm form-control" type="search" />
        </th> 
        <th></th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objempmasterItem in displayedCollection">
       <td class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></td>
       
<!--        <td>{{objempmasterItem.empName}}</td> -->
	   <td> 
	   <a ng-click="view(objempmasterItem.empId)">
		             <span tooltip="{{objempmasterItem.empName}}" class="tool-tip-span font-blue">{{objempmasterItem.empName}}</span>
		         </a>
       </td>
       <td data-ng-class="{inactive:objempmasterItem.isActive=='NO'}" >{{objempmasterItem.empId}}</td>
       <td data-ng-class="{inactive:objempmasterItem.isActive=='NO'}">{{objempmasterItem.company}}</td>
       <td data-ng-class="{inactive:objempmasterItem.isActive=='NO'}">{{objempmasterItem.dept}}</td>
       <td data-ng-class="{inactive:objempmasterItem.isActive=='NO'}">{{objempmasterItem.dsgn}}</td>
       <td data-ng-class="{inactive:objempmasterItem.isActive=='NO'}">{{objempmasterItem.doj}}</td>
       <td data-ng-class="{inactive:objempmasterItem.isActive=='NO'}">{{objempmasterItem.agent}}</td>
       <td class="brk" data-ng-class="{inactive:objempmasterItem.isActive=='NO'}">{{objempmasterItem.port}}</td> 
       <td data-ng-class="{inactive:objempmasterItem.isActive=='NO'}" >{{objempmasterItem.isActive}}</td>
        
        
	 <td class=" td-actions text-center">
        <security:authorize access="hasRole('${form_code}_${modify}')">
         <span>
          <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objempmasterItem.empId,$index)"></i>
         </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')">
         <span>
          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objempmasterItem.empId,$index)"></i>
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