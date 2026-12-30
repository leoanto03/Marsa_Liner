<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
<div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
	  <div class="panel-heading panel-heading-list  font-bold">
  
   <%@include file="/views/layout/panel-header.jsp"%>
  </div>
<div class="panel-body float-left padding-0">
  <div class="table-responsive ">
    <a id="tbPdfExport" style="display:none" href="filePath/BillOfLadding.pdf" download="BillOfLadding.pdf"></a>
 <table class="table table-striped table-hover dataTable no-footer">
	     <thead class="dataTables-Main-Head">
	      <tr>
	       <th class="width_1">
	        <label class="i-checks m-b-none">
	         <input type="checkbox" name="post[]">
	         <i></i>
	        </label>
    </th>
       <th class="sorting width_30" st-sort="billNo">Bill No</th>
       <th class="sorting width_20" st-sort="billDate">Bill Date</th>
       <th class="sorting width_20" st-sort="mloName">Mlo Name</th>
       <th class="sorting width_30" st-sort="voyage">Voyage</th>
		<th class="text-center">Action</th>
      </tr>
     </thead>
    <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objTranslationItem in displayedCollection">
       <td class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></td>
   <!--   
     <tbody ng-repeat="objTranslationItem in displayedCollection">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
       <td class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></td>  -->
       <td> <a data-ng-click="view(objTranslationItem.billNo)">{{objTranslationItem.billNo}}</a></td>
       <td>{{objTranslationItem.billDate}}</td>
       <td>{{objTranslationItem.mloName}}</td>
       <td>{{objTranslationItem.voyage}}</td>
       <td class=" td-actions text-center">
        <security:authorize access="hasRole('${form_code}_${modify}')">
        <span>
         <i class="fa fa-pencil text-success text" data-ng-click="edit(objTranslationItem.billNo)"></i>
        </span>
        </security:authorize>
         <security:authorize access="hasRole('${form_code}_${delete}')">
         <span>
         <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objTranslationItem.billNo,$index)"></i>
        </span>
       </security:authorize>
       </td >
      </tr>
     </tbody>
    </table>
    </div>
   </div>
   <footer class="panel-footer">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
  <!-- end widget content -->
 </div>
</div>