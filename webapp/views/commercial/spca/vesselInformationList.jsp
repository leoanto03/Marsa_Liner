<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<security:authorize access="hasRole('F0216_S')" var="isSearch" />
<security:authorize access="hasRole('F0216_A')" var="isAdd" />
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
	                            
	           					<!-- <th class="sorting width_05" st-sort="vesselCode" ng-show="true">Vessel Code</th> -->
	           					<th class="sorting width_05" st-sort="vesselName" ng-show="true">Vessel Name</th>
	           					<th class="sorting width_05" st-sort="tcpSpeed" ng-show="true">TCP Speed</th>
	           					
	           					<th class="sorting width_05" st-sort="meCons" ng-show="true">ME Cons.</th>
	           					<th class="sorting width_05" st-sort="aux1Cons" ng-show="true">Aux1 Cons.</th>
	           					<th class="sorting width_05" st-sort="aux2Cons" ng-show="true">Aux2 Cons.</th>
	           					<th class="sorting width_05" st-sort="aux3Cons" ng-show="true">Aux3 Cons.</th>
	           					           					
	          				    <th class="sorting width_05" st-sort="noOfReefer" ng-show="true">Per Reefer Cons</th>
	          				    <th class="sorting width_05" st-sort="boiler" ng-show="true">Boiler</th>
	          				    <th class="sorting width_05" st-sort="fo" ng-show="true">FO P/D</th>
	          				    <th class="sorting width_05" st-sort="mgo" ng-show="true">MGO</th>
	          				    
                              <th class="sorting width_1" st-sort="consumptionType" ng-show="true">Consumption Type</th>
	           					<th class="width_05 text-center">Action</th>
          					</tr>
                         </thead>
                         <tbody class="dataTables-Main-Body">
          					<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="vesselInfo in displayedCollection" data-ng-click="CheckboxSelect({{$index}})" >
          						<td class="width_1">
        							<label class="i-checks m-b-none">
	         							<input type="checkbox" name="post[]" ng-model="vesselInfo.selected" >
	        							<i></i>
        							</label>
      						    </td>           						
          						<!-- <td ng-show="true">{{vesselInfo.vesselCode}}</td> -->
          						<td ng-show="true">{{vesselInfo.vesselName}}</td>
          						<td ng-show="true" class="text-right">{{vesselInfo.tcpSpeed}}</td>
          						
          						<td ng-show="true" class="text-right">{{vesselInfo.meCons}}</td>
          						<td ng-show="true" class="text-right">{{vesselInfo.aux1Cons}}</td>
          						<td ng-show="true" class="text-right">{{vesselInfo.aux2Cons}}</td>
          						<td ng-show="true" class="text-right">{{vesselInfo.aux3Cons}}</td>
          						
          						
          						<td ng-show="true" class="text-right">{{vesselInfo.noOfReefer}}</td>
          						
           						<td ng-show="true" class="text-right">{{vesselInfo.boiler}}</td>
           						<td ng-show="true" class="text-right">{{vesselInfo.fo}}</td>
           						<td ng-show="true" class="text-right">{{vesselInfo.mgo}}</td>
           						  
                                <td ng-show="true">{{vesselInfo.consumptionType}}</td>        						
          						<td class="width_05 td-actions text-center">
                 <security:authorize access="hasRole('F0216_M')">
	          						<span>
	              						<i class="fa  fa-pencil text-success text" data-ng-click="edit(vesselInfo.vesselInfoId)"></i>
	             					</span>
                   </security:authorize>
                    <security:authorize access="hasRole('F0216_D')">
	            					<span>
	              						<i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(vesselInfo.vesselInfoId,$index)"></i>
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