<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="approvedList">
		<%-- <%@include file="/views/layout/panel-header.jsp"%> --%>
		<input type="text" st-search=""
			class="form-control  input-sm p-tb-10 bg-white rounded padder"
			placeholder="Search" style="width: 226px; float: right;"> <br></br>
		<div class="panel-body float-left padding-0">
			<div class="table-responsive ">

				<div class="panel-body">

					<table
						class="table table-striped b-t b-light table-hover dataTable no-footer"
						style="border: 0px solid Red">
						<thead class="dataTables-Main-Head">
							<tr>
								<th class="width_1" style="border: 0px solid Red"><label
									class="i-checks m-b-none"> <input type="checkbox"
										name="post[]"> <i></i>
								</label></th>
								<th class="width_1 text-center">Vessel</th>
								<th class="width_7 text-center">Voyage</th>
                                <th class="width_7 text-center">Sector</th>
							    <th class="width_15 text-center">Sailing Date</th>
								<th class="width_7 text-center">Customer</th>
								<th class="width_7 text-center">Quotation No</th>
								<th class="width_7 text-center">DF Invoices</th>
								<th class="width_7 text-center">DF Excess Invoice</th>
							</tr>
						</thead>
						<tbody>
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="objItem in displayedCollection"
								class="bunker_type_cls">
								<td class="width_1"><label class="i-checks m-b-none">
										<input type="checkbox" name="post[]"> <i></i>
								</label></td>
								<!-- <td><a ng-click="view(objItem.quotNo)"> <span
										tooltip="{{objItem.requestNo}}"
										class="tool-tip-span font-blue">{{objItem.quotNo}}</span>
								</a></td> -->
								<td class="text-center">{{objItem.vessel}}</td>
								<td class="text-center">{{objItem.voyageid}}</td>
								<td class="text-center">{{objItem.sectorid}}</td>
								<td class="text-center">{{objItem.dfsailingdate}}</td>
								<td class="text-center">{{objItem.customer}}</td>
								<td class="text-center">{{objItem.quotation_no}}</td>
								<td class="text-center">{{objItem.giInv}}</td>
								<td class="text-center">{{objItem.excessInv}}</td>
							</tr>
							<tr x-ng-show="showEmptyLabel">
								<td colspan="6">No Records Found</td>
							</tr>
						</tbody>
					</table>
				</div>
				<footer class="panel-footer">
					<div class="form-actions">
						<div class="row">
							<div class="col-md-12">
								<button class="btn btn-danger" ng-click="cancelConfirm()"
									type="button">
									<i class="fa fa-close"></i> Cancel
								</button>
							</div>
						</div>
					</div>

					<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
				</footer>
			</div>
		</div>
	</div>
</div>
