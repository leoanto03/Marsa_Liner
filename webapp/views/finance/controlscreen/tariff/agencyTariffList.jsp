<div class="wrapper-md">
 <div class="panel panel-default panel-default-list"  st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
   <div class="panel panel-default panel-default-form">
  <div class="panel-body">

	</div>
	</div>
  <div class="panel-body float-left padding-0">
<div class="table-responsive ">
 <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
          <tr>
            <th class="width_05">
            <label class="i-checks m-b-none">
            <input type="checkbox" name="post[]" >
             <i></i>
           </label>
       </th>
           <th class="sorting width_05" st-sort="agentCode" ng-show="true">Agent Code</th>
           <th class="sorting width_05" st-sort="validForm" ng-show="true">Valid From</th>
           <th class="sorting width_05" st-sort="validTo" ng-show="true">Valid To</th>
           <th class="sorting width_3" st-sort="agentName" ng-show="true">Agent Name</th>
             <th class="sorting width_3" st-sort="agentName" ng-show="true">Port</th>
           <!-- <th class="sorting width_05" st-sort="port" ng-show="true">Port</th> -->
          <!--  <th class="sorting width_1" st-sort="sectorcode" ng-show="true">Sector Code</th> -->
           <th class="width_05">Action</th>
          </tr>
          </thead>
	      <tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objAgencyTariffItem in displayedCollection">
							<td class=" "><label class="i-checks m-b-none"> <input
									type="checkbox" name="post[]"> <i></i>
							</label></td>
							<td><a ng-click="onView(objAgencyTariffItem,$index)"> <span
									tooltip="{{objAgencyTariffItem.agentCode}}"
									class="tool-tip-span font-blue">{{objAgencyTariffItem.agentCode}}</span>
							</a></td>
							<td>{{objAgencyTariffItem.effectiveDate}}</td>
							<td>{{objAgencyTariffItem.effectiveToDate}}</td>
							<td>{{objAgencyTariffItem.agentName}}</td>
							<td>{{objAgencyTariffItem.pol}}</td>
							<!--  <td>{{objAgencyTariffItem.service}}</td> -->
							<td class=" td-actions text-center"><security:authorize
									access="hasRole('${form_code}_${modify}')">
									<span> <i class="fa  fa-pencil text-success text"
										data-ng-click="editRow(objAgencyTariffItem,$index)"></i>
									</span>
								</security:authorize> <security:authorize access="hasRole('${form_code}_${delete}')">
									<span> <i class="fa fa-trash-o text-danger-dker text"
										data-ng-click="deleteRow(objAgencyTariffItem,$index)"></i>
									</span>
								</security:authorize>
								
							    &nbsp;&nbsp;<span
										data-ng-click="generateDatas(objAgencyTariffItem)"
										id="" title="Print"
										class=" glyphicon glyphicon-print "
										style="cursor: pointer; color: gray;"></span>
								&nbsp;&nbsp;<span
								data-ng-click="generateDatasMOS(objAgencyTariffItem)" title="MOS"
								class="glyphicon glyphicon-print"
								style="cursor: pointer; color: red;"> </span></td>
						</tr>
					</tbody>
          </table>
        </div>
      <footer class="panel-footer panel-footer-list">
   		 <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   		<!--  <button class="btn btn-primary" type="button" ng-click="openFileModal()" >Upload Statement</button>  -->
   	  </footer>
       </div>
  </div>
  </div>
   <script type="text/ng-template" id="fileModal">

 </script>