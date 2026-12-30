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
							<th class="sorting" st-sort="sectorCode">Invoice No</th>
							<th class="sorting" st-sort="sectorName">BL No</th>
							<th class="sorting" st-sort="sectorName">Invoice date</th>
							<th class="sorting" st-sort="sectorName">Vessel</th>
							<th class="sorting" st-sort="sectorName">Voyage</th>
							<th class="sorting" st-sort="sectorName">POL</th>
							<th class="sorting" st-sort="sectorName">POD</th>
							<!-- <th class="sorting" st-sort="sectorName">Customer</th> -->
							<!-- <th class="sorting" st-sort="sectorName">Payer</th>
							<th class="sorting" st-sort="sectorName">Currency</th>
							<th class="sorting" st-sort="sectorName">Exchange Rate</th> -->
							<!-- <th class="sorting" st-sort="sectorName">BC Amount</th>
							<th class="sorting" st-sort="sectorName">TC Amount</th> -->
							<th class="width_5">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objInvoiceLsit in rowCollection">
							<td class=""><label class="i-checks m-b-none"> <input
									type="checkbox" name="post[]"> <i></i>
							</label></td>

							<td><a ng-click="view(objInvoiceLsit.invoiceNo)"> <span
									tooltip="{{objInvoiceLsit.invoiceNo}}"
									class="tool-tip-span font-blue">{{objInvoiceLsit.invoiceNo}}</span>
							</a></td>

							<td>{{objInvoiceLsit.blNo}}</td>
							<td>{{objInvoiceLsit.safeenInvoiceDate}}</td>
							<td>{{objInvoiceLsit.vessel}}</td>
							<td>{{objInvoiceLsit.voyage}}</td>
							<td>{{objInvoiceLsit.pol}}</td>
							<td>{{objInvoiceLsit.pod}}</td>
							<!-- <td>{{objInvoiceLsit.customername}}</td> -->
							<!-- <td>{{objInvoiceLsit.agent}}</td>
							<td>{{objInvoiceLsit.currency}}</td>
							<td>{{objInvoiceLsit.exchangerate}}</td> -->
							<!-- <td>{{objInvoiceLsit.bcAmount}}</td>
							 <td>{{objInvoiceLsit.tcAmount}}</td>  -->
							<td class=" td-actions text-center"><span> <i
									class="fa  fa-pencil text-success text" ng-if="objInvoiceLsit.creditnoteno ==''"
									data-ng-click="editRow(objInvoiceLsit.invoiceNo,$index)"></i>
									<i class="fa fa-info-circle" aria-hidden="true" title="Credit Note ( {{objInvoiceLsit.creditnoteno}} ) for full amount available against the Safeen Invoice" ng-if="objInvoiceLsit.creditnoteno!=''"></i>
									
							</span> </td>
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
