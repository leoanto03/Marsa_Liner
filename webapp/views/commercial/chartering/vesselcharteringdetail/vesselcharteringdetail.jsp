<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollectionlist">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div style="display: flex;flex-direction: row-reverse;margin-left: 33.5%;">
 <button class="btn btn-sm btn-success" ng-click="add()">
      <span class="fa fa-plus">Add</span>
     </button>
     </div>
  
    <div class="panel-body float-left padding-0">
				<div class="table-responsive ">
					<table class="table table-striped table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr>
								<th class="width_1"></th>
								<th class="sorting" st-sort="vesselCode">Vessel</th>
							<!--  	<th class="sorting" st-sort="charterfromdate">From
									Date</th>
								<th class="sorting" st-sort="chartertodate">To Date</th>
								<th class="sorting" st-sort="charteramount">CharterType</th>  -->
								<th class="text-center">Action</th>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="objBean in displayedCollection">
								<td></td>
								<td class="sorting ">{{objBean.vesselCode}}</td>
							<!--	<td class="sorting ">{{objBean.fromdate}}</td>
								<td class="sorting ">{{objBean.todate}}</td>
								<td class="sorting ">{{objBean.charterty}}</td>  -->
								<td>
										<span> <i class="fa  fa-pencil text-success text "
											data-ng-click="editRow(objBean.vesselCode,$index)"></i>
										</span>
									
										<span> <i class="fa fa-trash-o text-danger-dker text "
											data-ng-click="deleteRow(objBean.vesselCode,$index)"></i></span>
									</td>
							</tr>
						</tbody>
					</table>
				</div>
  
  
  
  
  
  
  
  
   </div>
   <footer class="panel-footer panel-footer-list">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
 </div>
</div>