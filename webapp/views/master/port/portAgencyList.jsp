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
           <th class="sorting width_15" st-sort="vesselName">Vessel Name</th>
           <th class="sorting width_15" st-sort="portName">Port Name</th>
           <th class="sorting width_20" st-sort="portDues">Port Dues</th>
           <th class="sorting width_30" st-sort="agencyCharges">Agency Charges</th>
           <th class="sorting width_5">Action</th>
          </tr>
     </thead>
     <tbody>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objTranslationItem in displayedCollection">
            <td class="">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </td>
        <!--ssss <td><input type="hidden" ng-model="objTranslationItem.slNo" >{{objTranslationItem.slNo}}</td> -->
           <td>{{objTranslationItem.vesselName}}</td>
           <td>{{objTranslationItem.portName}}</td>
           <td>{{objTranslationItem.portDues}}</td>
           <td>{{objTranslationItem.agencyCharges}}</td>
     <td class=" td-actions text-center">
        <security:authorize access="hasRole('${form_code}_${modify}')">
         <span>
          <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objTranslationItem.slNo,$index)"></i>
         </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')">
         <span>
          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objTranslationItem.slNo,$index)"></i>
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