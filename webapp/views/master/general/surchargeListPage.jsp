<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body padding-0">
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
       <th class="sorting" st-sort="surchargeCode">Surcharge Code</th>
       <th class="sorting" st-sort="surchargeName">Surcharge Name</th>
       <th class="sorting" st-sort="shortName">Short Name</th>
       <th class="sorting" st-sort="accountHeadName">Account Head Name</th>
       <th class="sorting" st-sort="isActive">Active</th>
       <th class="width_5">Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="surchargeCollections in displayedCollection">
        <td class="">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </td>
<!--        <td>{{surchargeCollections.surchargeCode}}</td> -->
       <td><a ng-click="view(surchargeCollections.surchargeCode)">
		             <span tooltip="{{surchargeCollections.surchargeCode}}" class="tool-tip-span font-blue">{{surchargeCollections.surchargeCode}}</span>
		         </a>
       </td>
       <td>{{surchargeCollections.surchargeName}}</td>
       <td>{{surchargeCollections.shortName}}</td>
       <td>{{surchargeCollections.accountHeadName}}</td>
       <td>{{surchargeCollections.isActive}}</td>
        <td class=" td-actions text-center">
        <security:authorize access="hasRole('${form_code}_${modify}')">
         <span>
          <i class="fa  fa-pencil text-success text" data-ng-click="editRow(surchargeCollections.surchargeCode,$index)"></i>
         </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')">
         <span>
          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(surchargeCollections.surchargeCode,$index)"></i>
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
