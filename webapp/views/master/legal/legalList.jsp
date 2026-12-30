<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md"> <!-- MARSALINER Wrapper Added -->
	<div class="panel panel-default panel-default-list" st-persist="gateOutTable" st-table="displayedCollection" st-safe-src="rowCollection">
		
		<!-- CORRECT HEADER FOR LIST PAGE ADDED HERE -->
		<%@include file="/views/layout/panel-header.jsp"%>
		
		<div class="panel-body float-left padding-0" style="width: 100%;">
			<!-- excel export -->
			<div style="text-align: center; margin-bottom: 15px; margin-top: 10px;">
			    <button class="btn btn-primary" type="button" data-ng-click="exportExcel()">
			        <i class="fa fa-file-excel-o"></i> Export Excel
			    </button>
			</div>
			
			<a id="legalExportLink" style="display:none"
			    href="filePath/LegalClaimsReport.xlsx"
			    download="LegalClaimsReport.xlsx"></a>
			
			<div class="table-responsive">
				<table id="dt_basic"
					class="table table-striped table-bordered table-hover dataTable no-footer"
					role="grid" aria-describedby="dt_basic_info">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="sorting text-center" st-sort="claimCode">Claim Code</th>
							<th class="sorting text-center" st-sort="blNo">Bl No</th>
							<th class="sorting text-center" st-sort="pod">Port</th>
							<th class=" text-center">Actions</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="collection in displayedCollection">
					 
							<td class="sorting text-center"><a href="" data-ng-click="view(collection.claimCode)">{{collection.claimCode}}</a></td>
		             		<td class="sorting text-center">{{collection.blNo}}</td>
		             		<td class="sorting text-center">{{collection.pod}}</td>
							
							<td class=" td-actions text-center">
								<i class="fa fa-edit" data-ng-click="edit(collection.claimCode)" style="cursor:pointer;"></i>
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