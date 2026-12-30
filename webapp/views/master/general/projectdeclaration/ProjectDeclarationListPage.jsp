<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"  st-table="displayedCollection" st-safe-src="rowCollection">
	<%@include file="/views/layout/panel-header.jsp"%>
		<div class="panel-body float-left padding-0">
			<div class="table-responsive ">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
						   <th class="width_05"><label class="i-checks m-b-none"><input type="checkbox" name="post[]"><i></i></label></th>
						   <th class="sorting width_5" st-sort="projectcode" ng-show="true">Project Code</th>
						   <th class="sorting width_5" st-sort="projectname" ng-show="true">Project Name</th>
						   <th class="sorting width_5" st-sort="acctheadcode" ng-show="false">Acct_Head_Code</th>
					       <th class="sorting width_5" st-sort="acctheadname" ng-show="true">Acct_Head_Name</th>
						   <th class="width_05">Action</th>
						</tr>
					</thead> 
					<tbody class="dataTables-Main-Body">          
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="ProjectCollections in displayedCollection" >
							<td class="width_1">
							<label class="i-checks m-b-none"><input type="checkbox" name="post[]"><i></i></label>
							</td>           
							<td ng-show="true">{{ProjectCollections.projectcode}}</td>
							<td ng-show="true">{{ProjectCollections.projectname}}</td>
							<td ng-show="false">{{ProjectCollections.acctheadcode}}</td>
							<td ng-show="true">{{ProjectCollections.acctheadname}}</td>							
							<td class=" td-actions text-center">
        <security:authorize access="hasRole('${form_code}_${modify}')">
         <span>
          <i class="fa  fa-pencil text-success text" data-ng-click="editedRow(ProjectCollections.projectcode,$index)"></i>
         </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')">
         <span>
          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(ProjectCollections.projectcode,$index)"></i>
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

