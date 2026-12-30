<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list" st-persist="legalStageTable"
		st-table="displayedCollection" st-safe-src="rowCollection">
		
		<%@include file="/views/layout/panel-header.jsp"%>

		<div class="panel-body float-left padding-0" style="width: 100%;">
			<div class="table-responsive ">
				<table class="table table-striped table-bordered table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="sorting width_10" st-sort="legalCode">Legal Code</th>
							<th class="sorting width_10" st-sort="legalName">Legal Name</th>
							<th class="sorting width_10" st-sort="flowOrderNo">Flow Order Number</th>
							<th class="sorting width_10" st-sort="createdby">Created by</th>
							<th class="sorting width_10" st-sort="createddate">Created date</th>
							<th class="sorting width_10" st-sort="status">Status</th>
							<th class="sorting width_10 text-center" >Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in displayedCollection">
							 <td>
                                <a ng-click="view(objItem.legalCode)">
		            		 	    <span tooltip="{{objItem.legalCode}}" class="tool-tip-span font-blue">{{objItem.legalCode}}</span>
                                </a>
                             </td>
							<td data-toggle="tooltip" title="{{objItem.legalName}}">{{objItem.legalName}}</td>
							<td data-toggle="tooltip" title="{{objItem.flowOrderNo}}">{{objItem.flowOrderNo}}</td>
							<td data-toggle="tooltip" title="{{objItem.createdby}}">{{objItem.createdby}}</td>
							<td data-toggle="tooltip" title="{{objItem.createddate}}">{{objItem.createddate}}</td>
                            <td data-toggle="tooltip" title="{{objItem.liststatus}}">{{objItem.liststatus}}</td>
												
							<td class="td-actions text-center">
								<span class="edit-button padding-right-5" style="cursor: pointer;"
									data-ng-click="editRow(objItem.legalCode)" tooltip="Edit"> 
                                    <i class="fa fa-pencil text-success text"></i>
								</span>
								<span class="delete-button" style="cursor: pointer;"
									data-ng-click="deleteRow(objItem.legalCode)" tooltip="Delete"> 
                                    <i class="fa fa-trash-o text-danger-dker tex"></i>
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