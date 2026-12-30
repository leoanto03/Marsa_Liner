<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>
		<div class="panel-body float-left padding-0">
 
			<div class="table-responsive ">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox" name="post[]"> <i></i>
							</label></th>

								<th class="sorting width_8" st-sort="tenderContract">Lab Invoice Code</th>
								<th class="sorting width_10" st-sort="endDate">Bunker Confirmation</th>
								<th class="sorting width_14" st-sort="endDate">Invoice No</th>
								
							<th class="sorting width_18" st-sort="tenderContract">Vessel</th>
							<!-- <th class="sorting width_8" st-sort="customer">Voyage</th> -->
							<th class="sorting width_8" st-sort="customer">Port</th>
							<th class="sorting width_8" st-sort="startDate">Date</th>
							<th class="sorting width_14" st-sort="endDate">Vendor</th>
							<th class="sorting width_12" st-sort="endDate">Lab Analysis Type</th>
							<th class="sorting width_6" st-sort="endDate">Vendor Fee</th>
							<!-- <th class="sorting width_8" st-sort="currencyCode">Vendor Currency</th> -->
								
								<th class="sorting width_12">Files</th>
								<th class="sorting width_10" st-sort="remarks">Purchase Order Status</th>
								
								<th class="width_6" ng-if="userDetails.userId !='U0004' || userDetails.userId == 'U0151'">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objPortMasterItem in displayedCollection">
							<td class=""><label class="i-checks m-b-none"> <input
									type="checkbox" name="post[]"> <i></i>
							</label></td>
							 <td><a ng-click="view(objPortMasterItem.bunkerCode,$index)"> <span
									tooltip="{{objPortMasterItem.porefNo}}"
									class="tool-tip-span font-blue">{{objPortMasterItem.bunkerCode}}</span>
<!-- 									  <td>{{objPortMasterItem.porefNo}}</td> -->
							</a></td> 
														<td>{{objPortMasterItem.bunkerconfNumber}}</td>
														<td>{{objPortMasterItem.inv}}</td>
							
							<!-- <td>{{objPortMasterItem.dbCode}}</td> -->
							<td>{{objPortMasterItem.vessel}}</td>
							<!-- <td>{{objPortMasterItem.voyage}}</td>-->
							<td>{{objPortMasterItem.port}}</td>
							<td>{{objPortMasterItem.vendorDate}}</td>
							<td>{{objPortMasterItem.vendor}}</td>
	                        <td>{{objPortMasterItem.type}}</td>
	                        <td>{{objPortMasterItem.vendorFee}}</td>
	                        <!-- <td>{{objPortMasterItem.currencyCode}}</td> -->
		                    
		                    <td>
		                    	<div class="" ng-repeat="(tIndex, filelist) in objPortMasterItem.files">
								<a id="tbnewExport{{tIndex}}" style="display: none"
											href="{{filelist.filepath}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											<div ng-if="filelist.bunkerCode!=''">
											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex,filelist.filepath,filelist.filename)" style="color:green">{{filelist.filename}}</a>
											</div>
								</div>
							</td>
		                    
		                   
		            
		                    <td>{{objPortMasterItem.remarks}}</td>
			<!-- 				<td>{{objPortMasterItem.contactPerson}}</td> -->
							<td class="width_10 td-actions text-center" ng-if="userDetails.userId =='E006' || userDetails.userId == 'E1007'">
									<span ng-if="objPortMasterItem.verify=='delete'" > <i class="fa  fa-pencil text-success text"
										data-ng-click="EditRow(objPortMasterItem.bunkerCode,$index)"></i>
									</span>
								
									<span ng-if="objPortMasterItem.verify=='delete'" > <i class="fa fa-trash-o text-danger-dker text"
										data-ng-click="deleteRow(objPortMasterItem.bunkerCode,$index)"></i>
									</span>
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
