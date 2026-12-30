<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list" st-persist="gateOutTable" st-table="displayedCollection" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>
		<div class="panel-body float-left padding-0" style="width: 100%;">
			<div class="table-responsive ">
				<table id="dt_basic"
					class="table table-striped table-bordered table-hover dataTable no-footer"
					role="grid" aria-describedby="dt_basic_info">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="sorting text-center" st-sort="lctcCode">Tariff Id</th>
							<th class="sorting text-center" st-sort="agent">Agent</th>
							<th class="sorting text-center" st-sort="terminal">Terminal</th>
							<th class="sorting text-center" st-sort="validFrom">Valid From</th>
							<th class="sorting text-center" st-sort="validTill">Valid Till</th>
							<th class=" text-center">Actions</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="collection in displayedCollection">
					 
					 		<td class="sorting text-center"><a href="" data-ng-click="view(collection.lctcCode)">{{collection.lctcCode}}</a></td>
					 		<td class="sorting text-center">{{collection.agent}}</td>
							<td class="sorting text-center">{{collection.terminal}}</td>
		             		<td class="sorting text-center">{{collection.validFrom}}</td>
		             		<td class="sorting text-center">{{collection.validTill}}</td>
							
							<td class=" td-actions text-center">
								<i class="fa fa-edit" style="cursor: pointer;" tooltip="Edit" data-ng-click="edit(collection.lctcCode)"></i>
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