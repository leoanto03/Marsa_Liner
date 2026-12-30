<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 	<div class="panel panel-default panel-default-list"  st-table="displayedCollection" st-safe-src="rowCollection">
  		<%@include file="/views/layout/panel-header.jsp"%>
			
				<div class="table-responsive ">
 					<table class="table table-striped table-hover dataTable no-footer">
    					 <thead class="dataTables-Main-Head">
          					<tr>
	           				    <th class="width_02">
		            				<label class="i-checks m-b-none">
			            				<input type="checkbox" name="post[]" >
			             				<i></i>
		          				    </label>
	                            </th>
	           					<th class="sorting width_05" st-sort="companycode" ng-show="false">Company Group Id</th>
	           					<th class="sorting width_45" st-sort="companyname" ng-show="true">Company Group Name</th>
	           					<th class="width_08">Action</th>
          					</tr>
                         </thead>
                         <tbody class="dataTables-Main-Body">
          					<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="CompanyGroupCollections in displayedCollection" data-ng-click="CheckboxSelect($index)" >
          						<td class="width_1">
        							<label class="i-checks m-b-none">
	         							<input type="checkbox" name="post[]" ng-model="CompanyGroupCollections.selected" >
	        							<i></i>
        							</label>
      						    </td>
           						<td ng-show="false">{{CompanyGroupCollections.groupid}}</td>
          						<td ng-show="true">{{CompanyGroupCollections.groupname}}</td>
          						<%-- <td class="width_05 td-actions text-center">
          						 <security:authorize access="hasRole('F0190_M')">
	          						<span>
	              						<i class="fa  fa-pencil text-success text" data-ng-click="editedRow(CompanyGroupCollections,$index)"></i>
	             					</span>
	             					</security:authorize>
	             					<security:authorize access="hasRole('F0190_D')">
	            					<span>
	              						<i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(CompanyGroupCollections.groupid,$index)"></i>
	             					</span>
	             					</security:authorize>
          						</td> --%>
          						<td class=" td-actions text-center">
        <security:authorize access="hasRole('${form_code}_${modify}')">
         <span>
          <i class="fa  fa-pencil text-success text" data-ng-click="editedRow(CompanyGroupCollections,$index)"></i>
         </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')">
         <span>
          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(CompanyGroupCollections.groupid,$index)"></i>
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