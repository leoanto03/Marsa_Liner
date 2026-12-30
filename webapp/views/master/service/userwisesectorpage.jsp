<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection4" st-safe-src="rowCollection4">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body float-left padding-0">
   <div class="table-responsive ">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
          <thead>
           <tr role="row">
           <th class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></th>
             <!--   <th class="sorting width_15" st-sort="empId">Employee Id</th> -->
               <th class="sorting width_20" st-sort="empName">Employee Name</th>
       <th class="sorting width_30" st-sort="sectorCode">Sector</th>
       <th class="sorting width_30" st-sort="portCode">Port</th>
      <th class="width_5">Action</th>
           </tr>
          </thead>
          <tbody class="dataTables-Main-Body">
           <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objTranslationItem in displayedCollection4">
           <td class="" >
         <label class="i-checks m-b-none" ng-if="displayedCollection4[$index].empId != displayedCollection4[$index-1].empId">
          <input type="checkbox" name="post[]">
          <i></i>
         </label>
        </td>
            <!--  <td><span class="tool-tip-span" ng-if="displayedCollection4[$index].empId != displayedCollection4[$index-1].empId">{{objTranslationItem.empId}}</span></td> -->
           <td><span class="tool-tip-span" ng-if="displayedCollection4[$index].empName != displayedCollection4[$index-1].empName">{{objTranslationItem.empName}}</span></td>
          <!-- <td>{{objTranslationItem.empName}}</td> -->
            <td>{{objTranslationItem.sectorCode}}</td>
            <td>{{objTranslationItem.portCode}}</td>
            <%-- <td class="td-actions">
               <security:authorize access="hasRole('F0042_M')">
            <span>
         <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objTranslationItem.empId,$index)" ng-if="displayedCollection4[$index].empId!=displayedCollection4[$index-1].empId"></i>
        </span>
        </security:authorize>
           <security:authorize access="hasRole('F0042_D')">
             <span class="delete-button" data-ng-click="deleteRow(objTranslationItem.empId,$index)" tooltip="Delete Row" ng-if="displayedCollection4[$index].empId!=displayedCollection4[$index-1].empId">
              <i class="fa fa-trash-o text-danger-dker text"></i>
             </span>
             </security:authorize>
            </td> --%>
            
             <td class=" td-actions text-center">
        <security:authorize access="hasRole('${form_code}_${modify}')">
         <span>
          <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objTranslationItem.empId,$index)" ng-if="displayedCollection4[$index].empId!=displayedCollection4[$index-1].empId"></i>
         </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')">
         <span>
          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objTranslationItem.empId,$index)" tooltip="Delete Row" ng-if="displayedCollection4[$index].empId!=displayedCollection4[$index-1].empId"></i>
         </span>
        </security:authorize>
       </td>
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
     
  

        
     