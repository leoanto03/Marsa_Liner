<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 	<div class="panel panel-default panel-default-list"  st-table="displayedCollection" st-safe-src="rowCollection">
    <%@include file="/views/layout/panel-header.jsp"%>
			<div class="panel-body float-left padding-0">
				<div class="table-responsive ">
 					<table class="table table-striped table-hover dataTable no-footer">
    					 <thead class="dataTables-Main-Head">
          					<tr>
	           				    <th class="width_1">
		            				<label class="i-checks m-b-none">
			            				<input type="checkbox" name="post[]" >
			             				<i></i>
		          				    </label>
	                            </th>
	           					<th class="sorting width_4" st-sort="natureCode" ng-show="true">Nature Code</th>
	           					<th class="sorting width_4" st-sort="nature" ng-show="true">Nature</th>
	           					<th class="sorting width_4" st-sort="section" ng-show="true">Section</th>
	           					<th class="width_05 text-center">Action</th>
          					</tr>
                         </thead>
                         <tbody class="dataTables-Main-Body">
          					<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="tdsNature in displayedCollection" data-ng-click="CheckboxSelect({{$index}})" >
          						<td class="width_1">
        							<label class="i-checks m-b-none">
	         							<input type="checkbox" name="post[]">
	        							<i></i>
        							</label>
      						    </td>           						
          						<td>{{tdsNature.natureCode}}</td>
          						<td>{{tdsNature.nature}}</td>
          						<td>{{tdsNature.section}}</td>
          						<td class="width_05 td-actions text-center">
                  <security:authorize access="hasRole('${form_code}_${modify}')">
	          						<span>
	              						<i class="fa  fa-pencil text-success text" data-ng-click="edit(tdsNature.natureCode)"></i>
	             					</span>
                   </security:authorize>
                     <security:authorize access="hasRole('${form_code}_${delete}')">
	            					<span>
	              						<i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteTdsNature(tdsNature.natureCode,$index)"></i>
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