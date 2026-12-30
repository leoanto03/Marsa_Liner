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
							<th class="sorting" st-sort="sectorCode">CN Code</th>
							<th class="sorting" st-sort="sectorName">Date</th>
							<th class="sorting" st-sort="sectorName">Payer</th>
							<th class="sorting" st-sort="sectorName">Inv No</th>
							<th class="sorting" st-sort="sectorName">Locn</th>
							<th class="sorting" st-sort="sectorName">Company</th>
							<th class="sorting" st-sort="sectorName">TC Amt</th>
							<th class="sorting" st-sort="sectorName">BC Amt</th>
							<!-- <th class="sorting" st-sort="sectorName">Rebill Invoice</th>
							<th class="sorting" st-sort="sectorName">Rebill Amt</th> -->
							<!-- <th class="width_5">Action</th> -->
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objInvoiceLsit in rowCollection">
							<td class=""><label class="i-checks m-b-none"> <input
									type="checkbox" name="post[]"> <i></i>
							</label></td>

							<td><a ng-click="viewCN(objInvoiceLsit.creditnoteno)"> <span
									tooltip="{{objInvoiceLsit.creditnoteno}}"
									class="tool-tip-span font-blue">{{objInvoiceLsit.creditnoteno}}</span>
							</a></td>

							<td>{{objInvoiceLsit.creditnotedate}}</td>
							<td>{{objInvoiceLsit.creditnoteaccounthead}}</td>
							<td>{{objInvoiceLsit.creditnoteinvoiceno}}</td>
							<td>{{objInvoiceLsit.sflocation}}</td>
							<td>{{objInvoiceLsit.companycode}}</td>
							<td>{{objInvoiceLsit.bcamount}}</td>
							<td>{{objInvoiceLsit.tcamount}}</td>


							 <!-- <td class=" td-actions text-center"><span> <i
									class="fa  fa-pencil text-success text"
									data-ng-click="editRow(objInvoiceLsit.creditnoteno,$index)"></i>
							</span></td>  -->
						</tr>
					</tbody>
				</table>
			</div>
			<footer class="panel-footer panel-footer-list">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
			<div>
				<div class="col-md-7 col-md-offset-5">

					<button class="btn btn-danger" class="btn btn-success"
						ng-click="cancel()">
						<i class="fa fa-close"></i> Cancel
					</button>

				</div>
			</div>
		</div>
	</div>
</div>
