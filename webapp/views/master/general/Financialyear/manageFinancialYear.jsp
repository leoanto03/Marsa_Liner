<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<security:authorize access="hasRole('F0161_S')" var="isSearch" />
<security:authorize access="hasRole('F0161_A')" var="isAdd" />
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body float-left padding-0">
   <div class="table-responsive ">
    <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer"
     role="grid" aria-describedby="dt_basic_info" >
     <thead>
      <tr>
       <th class="width_1 text-center table-heading"><label class="i-checks m-b-none"><input type="checkbox" ><i></i>
       </label></th>
       <th class="sorting width_15" st-sort="finyearId">Financial Year Id</th>
       <th class="sorting width_15" st-sort="finyearStart">Financial Year Start</th>
       <th class="sorting width_15" st-sort="finyearEnd">Financial Year End</th>
       <th class="sorting width_15" st-sort="finyearShortId">Financial Short Id</th>
       <th class="sorting width_30" st-sort="">Remarks</th>
       <th class="sorting width_8">Action</th>
      </tr>
     </thead>
      <tbody class="dataTables-Main-Body">
          <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" data-ng-repeat="financialYear in displayedCollection">
           <td data-cs-select="designation"></td>
           <td>{{financialYear.fyId}}</td>
           <td>{{financialYear.fyFrom}}</td>
           <td>{{financialYear.fyTo}}</td>
           <td>{{financialYear.fyShortId}}</td>
           <td>{{financialYear.remarks}}</td>

            <td class=" td-actions text-center">
	        <span>
	         <i class="fa  fa-pencil text-success text" data-ng-click="editRow(financialYear.fyShortId)"></i>
	        </span>
	        <span>
	         <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(financialYear.fyShortId,$index)"></i>
	        </span>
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