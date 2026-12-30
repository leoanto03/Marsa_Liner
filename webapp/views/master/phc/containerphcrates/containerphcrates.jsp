<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"  st-table="displayedCollection" st-safe-src="rowCollection">
	<%@include file="/views/layout/panel-header.jsp"%>  
		<div class="panel-body float-left padding-0">
			<div class="table-responsive ">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="width_05"><label class="i-checks m-b-none"><input type="checkbox" name="post[]" ><i></i></label></th>
							<th class="sorting width_5" st-sort="phc_rate_id" ng-show="true">PHC Rate Code</th>
							<th class="sorting width_5" st-sort="containertype" ng-show="true">Container Type</th>
							<th class="sorting width_5" st-sort="location" ng-show="true">Location Name</th>
							<th class="sorting width_5" st-sort="service" ng-show="true">Service</th>
							<th class="sorting width_5" st-sort="portisocode" ng-show="true">Port ISO Code</th>
							<th class="sorting width_5" st-sort="rate" ng-show="true">Rate</th>
							<th class="sorting width_5" st-sort="descr" ng-show="true">Description</th>
							<th class="width_05">Action</th>
						</tr>      
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="ContainerRateCollections in displayedCollection" data-ng-click="CheckboxSelect(ContainerRateCollections.phc_rate_id)" >
							<td class="width_1">
							<label class="i-checks m-b-none">
							<input type="checkbox" name="post[]" ng-model="ContainerRateCollections.selected" >
							<i></i>
							</label>
							</td>
							<td ng-show="true">{{ContainerRateCollections.phc_rate_id}}</td>
							<td ng-show="true">{{ContainerRateCollections.containertype}}</td>
							<td ng-show="true">{{ContainerRateCollections.locationname}}</td>
							<td ng-show="true">{{ContainerRateCollections.service}}</td>
							<td ng-show="true">{{ContainerRateCollections.portisocode}}</td>
							<td ng-show="true">{{ContainerRateCollections.rate}}</td>
							<td ng-show="true">{{ContainerRateCollections.descr}}</td>
							 <td class=" td-actions text-center">
        <security:authorize access="hasRole('${form_code}_${modify}')">
         <span>
          <i class="fa  fa-pencil text-success text" data-ng-click="editedRow(ContainerRateCollections.phc_rate_id,$index)"></i>
         </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')">
         <span>
          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(ContainerRateCollections.phc_rate_id,$index)"></i>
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