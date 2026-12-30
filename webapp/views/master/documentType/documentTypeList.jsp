<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md"> <!-- NEW: MARSALINER Wrapper -->
	<div class="panel panel-default panel-default-list" st-persist="gateOutTable" st-table="displayedCollection" st-safe-src="rowCollection">
		
		<!-- NEW: Updated Header Path -->
		<%@include file="/views/layout/panel-header.jsp"%>
		
		<div class="panel-body float-left padding-0" style="width: 100%;">
			
			<!-- Export Section (Updated to Document Type) -->
			<div style="text-align: center; margin-bottom: 15px; margin-top: 10px;">
			    <button class="btn btn-primary" type="button" data-ng-click="exportExcel()">
			        <i class="fa fa-file-excel-o"></i> Export Excel
			    </button>
			</div>
			
			<a id="documentExportLink" style="display:none"
			    href="filePath/documentType.xls"
			    download="documentType.xls"></a>
		
			<div class="table-responsive">
				<table id="dt_basic"
					class="table table-striped table-bordered table-hover dataTable no-footer"
					role="grid" aria-describedby="dt_basic_info">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="sorting text-center" st-sort="claimType">Claim Type</th>
							<th class="sorting text-center" st-sort="documentType">Document Type</th>
							<th class="sorting text-center" st-sort="mandatory">Mandatory</th>
							<th class="sorting text-center" st-sort="createdBy">Created By</th>
							<th class="sorting text-center" st-sort="createdDate">Created Date</th>
							<th class="sorting text-center" st-sort="modifiedBy">Modified By</th>
							<th class="sorting text-center" st-sort="modifiedDate">Modified Date</th>
							<th class="text-center">Actions</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="collection in displayedCollection">
					 
					 		<td class="text-center">{{collection.claimType}}</td>
							<td class="text-center">{{collection.documentType}}</td>
		             		<td class="text-center">{{collection.mandatory}}</td>
		             		<td class="text-center">{{collection.createdBy}}</td>
		             		<td class="text-center">{{collection.createdDate}}</td>
		             		<td class="text-center">{{collection.modifiedBy}}</td>
		             		<td class="text-center">{{collection.modifiedDate}}</td>
		             		
							<td class="td-actions text-center">
								<!-- Security Tags from Old Project kept here -->
								<security:authorize access="hasRole('${form_code}_${modify}')">
									<i class="fa fa-edit text-info" style="cursor:pointer; margin-right: 5px;" 
									   data-ng-click="edit(collection.lctcCode)" title="Edit"></i>
								</security:authorize>

								<i class="fa fa-eye text-success" style="cursor:pointer; margin-right: 5px;" 
								   data-ng-click="view(collection.lctcCode)" title="View"></i>
								
								<security:authorize access="hasRole('${form_code}_${delete}')"> 
									<i class="fa fa-trash text-danger" style="cursor:pointer;" 
									   data-ng-click="deleteRow(collection.lctcCode)" title="Delete"></i>
								</security:authorize>
							</td>
						</tr>
					</tbody>
				</table>
			</div>

			<!-- NEW: Updated Footer Path -->
			<footer class="panel-footer panel-footer-list">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
	</div>
</div>