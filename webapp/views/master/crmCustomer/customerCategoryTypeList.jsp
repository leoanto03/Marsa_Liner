<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="breadcrumb-wrapper ng-scope">
	<div class="panel panel-default panel-default-list"  st-persist="customerCategoryTable" 
	st-table="displayedCollection" st-safe-src="rowCollection">
	<%@include file="/views/layout/panel-header.jsp"%>
		<div class="panel-body float-left padding-0" style="width:100%">
			 <div class="table-responsive" style=" border: 1px solid #CCC;">
			
 <style>
	table {width:100%; table-layout: fixed;}
table td {word-wrap:break-word;}

</style>
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head" style="background-color: #e2e2e2;"><br/>
						<tr>
							<!-- <th class="width_1"><label class="i-checks m-b-none"><input type="checkbox" name="post[]" ><i></i></label></th> -->
							<th class="sorting width_1" st-sort="companycode" ng-show="true">Customer Type Code</th>
							<th class="sorting width_2" st-sort="companyname" ng-show="true">Customer Type Name</th>
							<th class="sorting width_3" st-sort="location" ng-show="true">Customer Type Desc</th>
							
							<th class="width_1">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="CompanyDetailsCollections in displayedCollection" data-ng-click="" >
							<!-- <td class="width_1">
							<label class="i-checks m-b-none"><input type="checkbox" name="post[]" ng-model="CompanyDetailsCollections.selected" ><i></i></label>
							</td> -->
							 <%-- <td class=""><a ng-click="view(CompanyDetailsCollections.companycode)">
							 <security:authorize access="hasRole('${form_code}_${view}')"> 
		             <span tooltip="{{CompanyDetailsCollections.companycode}}" class="tool-tip-span font-blue">{{CompanyDetailsCollections.companycode}}</span>
		         </security:authorize> 
		         </a></td> --%>
<!-- 							<td ng-show="true">{{CompanyDetailsCollections.companycode}}</td> -->
							<td ng-show="true"><a ng-click="view(CompanyDetailsCollections.customerCode)"> <span
								tooltip="{{CompanyDetailsCollections.customerCode}}"
								class="tool-tip-span font-blue">{{CompanyDetailsCollections.customerCode}}</span></a></td>
							<td ng-show="true">{{CompanyDetailsCollections.customername}}</td>
							<td ng-show="true">{{CompanyDetailsCollections.customerDesc}}</td>
						   
							<td class=" td-actions text-center">
       
         <span>
          <i class="fa  fa-pencil text-success text" data-toggle="tooltip" title="Edit"
          data-ng-click="editedRow(CompanyDetailsCollections.customerCode,$index)"></i>
         </span>
       
         <span>
          <i class="fa fa-trash-o text-danger-dker text"  data-toggle="tooltip" title="Delete"
          data-ng-click="deleteRow(CompanyDetailsCollections.customerCode,$index)"></i>
         </span>
       </td>
						</tr>
					</tbody>
				</table>
			 </div> 
			<footer class="panel-footer panel-footer-list" style="padding:0px;">
			<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
	</div>
</div>