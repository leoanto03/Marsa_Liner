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
							<th class="sorting width_4" >MARSALINER MLO Code</th>
							<th class="sorting width_8" >MARSALINER MLO Acct. Code</th>
							<th class="sorting width_12" >MARSALINER MLO Name</th>
							<th class="sorting width_6" >Safeen MLO Code</th>
							<th class="sorting width_8" >Safeen MLO Acct. Code</th>
							<th class="sorting width_12" >Safeen MLO Name</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objItem in displayedCollection">
							<td class=""><label class="i-checks m-b-none"> <input
									type="checkbox" name="post[]"> <i></i>
							</label></td>
							<td>{{objItem.gfscust}}</td>
							<td>{{objItem.gfsaccCode}}</td>
							<td>{{objItem.gfscustName}}</td>
							<td>{{objItem.safcust}}</td>
							<td>{{objItem.safaccCode}}</td>
							<td>{{objItem.safcustName}}</td>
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