<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
	  <div class="panel-heading panel-heading-list  font-bold">
	   <%@include file="/views/layout/panel-header.jsp"%>
	  </div>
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
	       	<th class="sorting width_30" st-sort="feeId">Fees Id</th>
	       <th class="sorting width_30" st-sort="mloName">Payer Name</th>
	       <th class="sorting width_30" st-sort="location">Location</th>
	       <th class="sorting width_30" st-sort="billfees">Bill Fees</th>
	       <th class="sorting width_30" st-sort="billamount">Bill Amount</th>
	       <th class="sorting width_30" st-sort="documentfees">Document Fees</th>
	       <th class="sorting width_30" st-sort="documentamount">Document Amount</th>
		   <th class="text-center">Action</th>
	      </tr>
	     </thead>
	     <tbody class="dataTables-Main-Body">
	      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="billCollections in displayedCollection">
	       <td class="">
	        <label class="i-checks m-b-none">
	         <input type="checkbox" name="post[]">
	         <i></i>
	        </label>
	       </td>
	       <td>{{billCollections.feeId}}</td>
	       <td>{{billCollections.mloName}}</td>
	       <td>{{billCollections.location}}</td>
	       <td>{{billCollections.billfees}}</td>
	       <td>{{billCollections.billamount}}</td>
	       <td>{{billCollections.documentfees}}</td>
	        <td>{{billCollections.documentamount}}</td>
	        <td class=" td-actions text-center">
        <security:authorize access="hasRole('${form_code}_${modify}')">
         <span>
          <i class="fa  fa-pencil text-success text" data-ng-click="editRow(billCollections.feeId,$index)"></i>
         </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')">
         <span>
          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(billCollections.feeId,$index)"></i>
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