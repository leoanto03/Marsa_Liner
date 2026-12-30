<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<security:authorize access="hasRole('F0241_S')" var="isSearch" />
<security:authorize access="hasRole('F0241_A')" var="isAdd" />
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="leadList">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body float-left padding-0">
   <div class="table-responsive ">
         <table class="table table-striped b-t b-light table-hover dataTable no-footer">
          <thead class="dataTables-Main-Head">
           <tr>
            <th class="width_1">
             <!-- <label class="i-checks m-b-none">
              <input type="checkbox" name="post[]">
              <i></i>
             </label> -->
            </th>
            <th class="sorting width_15" st-sort="leadName">Lead Name</th>
            <th class="sorting width_5" st-sort="leadShortName">Lead Short Name</th>
            <th class="sorting width_5" st-sort="countryName">Country Name</th>
            <th class="text-center  width_5" >Action</th>
           </tr>
          </thead>
          <tbody class="dataTables-Main-Body">
           <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objLeadItem in displayedCollection" >
            <td class="width_1">
             <label class="i-checks m-b-none">
              <input type="checkbox" name="post[]">
              <i></i>
             </label>
            </td>
            <td class="sorting width_15">{{objLeadItem.leadName}}</td>
            <td class="sorting width_5">{{objLeadItem.leadShortName}}</td>
            <td class="sorting width_5">{{objLeadItem.countryName}}</td>
            <td class="td-actions text-center width_5" >
            <security:authorize access="hasRole('F0241_M')"> 
             <span>
              <i class="fa  fa-pencil text-success text" data-ng-click="editLeadRow(objLeadItem,$index)"></i>
             </span>
             </security:authorize>
             <security:authorize access="hasRole('F0241_D')">
             <span>
              <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteLead(objLeadItem.leadId,$index)"></i>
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