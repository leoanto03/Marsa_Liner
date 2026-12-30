<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<script src="https://cdnjs.cloudflare.com/ajax/libs/angular-ui-bootstrap/2.5.0/ui-bootstrap-tpls.min.js"></script>
<div class="wrapper-md">
	 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>
		<div class="panel panel-default">
			<div class="panel-body">
				<div class="table-responsive">
					<table class="table table-striped table-hover dataTable no-footer">
				      <thead class="dataTables-Main-Head">
				          <tr>
				           <th class="width_1 text-center table-heading">
				           	<label class="i-checks m-b-none">
				             <input type="checkbox" ng-model="selectedAll" ng-change="checkAll(displayedCollection,selectedAll)">
							 <i></i>
				           	</label>
				           </th>
				           <th class="sorting width_5" st-sort="Name">Stack Name</th>	
				           <th class="sorting width_5" st-sort="No">Stack Description</th>				           			          
				           <th class="sorting width_5 text-center table-heading" st-sort="Action">Action</th>
				          </tr>
				      </thead>
				      <tbody class="dataTables-Main-Body">
				          <tr ng-repeat="objManageLocation in displayedCollection" data-ng-class="$index % 2 == 0 ? 'even' : 'odd'" ng-class="{'inactive-row': objManageLocation.active === 'N'}">				          
					          <td class="text-center">
						           <div class="checkbox">
						           	<label class="i-checks m-b-none">
									  <input type="checkbox" ng-model="objManageLocation.select" ng-change="checkSelected(objManageLocation.select,objManageLocation.locationId)"><i></i>
									</label>
									</div>
					           </td>	
					           
					           <td ng-if="objManageLocation.active == 'Y' ">
					           <span ng-bind="objManageLocation.stackName"></span>
					           </td>
					           <td ng-if="objManageLocation.active == 'Y' ">
					           <span ng-bind="objManageLocation.stackDescription"></span>
					           </td>
					           
					           <td ng-if="objManageLocation.active == 'N' ">
					           <span class="tool-tip-span font-red" ng-bind="objManageLocation.stackName"></span>
					           </td>
					           <td ng-if="objManageLocation.active == 'N' ">
					           <span class="tool-tip-span font-red" ng-bind="objManageLocation.stackDescription"></span>
					           </td>		
					                     
					           <td class=" td-actions text-center">
						          <%-- <security:authorize access="hasRole('${form_code}_${modify}')">
							        <span>
						         		<i class="fa  fa-pencil text-success text" data-ng-click="editRow(objManageLocation)"></i>
						        	</span>
							        </security:authorize> --%>
							        <security:authorize access="hasRole('${form_code}_${delete}')">
							        <span>
						         		<i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objManageLocation.rowid)"></i>
						        	</span>
							        </security:authorize>
							        <security:authorize access="hasRole('${form_code}_${advice}')">
							        <span style="margin-left: 2%;color: limegreen !important;" ng-if="objManageLocation.active == 'Y' ">
							        <i class="fa fa-minus-circle" title = "De-Activate" aria-hidden="true" data-ng-click="deactiveRow(objManageLocation.rowid,'DA')"></i>
						        	</span>
						        	
						        	<span style="margin-left: 2%;color: black !important;" ng-if="objManageLocation.active == 'N' ">
							        <i class="fa fa-check-circle" title = "Activate" aria-hidden="true" data-ng-click="deactiveRow(objManageLocation.rowid,'A')"></i>
						        	</span>
							        </security:authorize>
							   </td>
				          </tr>
				        </tbody>
				     </table>
				</div> <!-- /table-responsive -->
		<footer class="panel-footer">
			<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
		</footer>
     </div> 
    </div>  
   </div> 
</div>