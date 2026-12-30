<div class="wrapper-md">
	<div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" novalidate name="eInvoiceForm">
				<div class="row">
					<div class="col-sm-4">
						<div class="form-group">
							<label class="col-md-4 control-label">Type <span class="text-danger">*</span></label>
							<div class="col-md-8">
								<select class="form-control input-sm" id="invoiceType" name="invoiceType"
									ng-model="eInvoice.invoiceType" ng-change="clearResult()">
									<option value="AR">AR - Sales Invoices</option>
									<option value="AP">AP - Supplier Invoices</option>
								</select>
							</div>
						</div>
					</div>
					<div class="col-sm-4">
						<div class="form-group">
							<label class="col-md-4 control-label">From Date <span class="text-danger">*</span></label>
							<div class="col-md-8">
								<div class="input-group input-append date" id="eInvoice_fromDate">
									<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
										id="fromDate" name="fromDate" ng-model="eInvoice.fromDate">
									<span class="input-group-addon add-on"><span class="glyphicon glyphicon-calendar"></span></span>
								</div>
							</div>
						</div>
					</div>
					<div class="col-sm-4">
						<div class="form-group">
							<label class="col-md-4 control-label">To Date <span class="text-danger">*</span></label>
							<div class="col-md-8">
								<div class="input-group input-append date" id="eInvoice_toDate">
									<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
										id="toDate" name="toDate" ng-model="eInvoice.toDate">
									<span class="input-group-addon add-on"><span class="glyphicon glyphicon-calendar"></span></span>
								</div>
							</div>
						</div>
					</div>
				</div>

				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" type="button" ng-click="search()" ng-disabled="isBusy">
								<i class="fa fa-search"></i> Search
							</button>
							<button class="btn btn-primary" type="button" ng-click="exportExcel()" ng-disabled="isBusy">
								<i class="fa fa-file-excel-o"></i> Export Excel
							</button>
							<button class="btn btn-info" type="button" ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>
							<a id="eInvoiceExcel" class="hide" href="" download=""></a>
						</div>
					</div>
				</div>
			</form>

			<div ng-if="isSearched">
				<div class="alert alert-warning" ng-if="missingSummary.length">
					<strong>Details missing in the system ({{rowCollection.length}} documents).</strong>
					These cells are left blank in the Excel.
					<div class="row">
						<div class="col-sm-4" ng-repeat="item in missingSummary">
							{{item.fieldName}} : <strong>{{item.documentCount}}</strong>
						</div>
					</div>
				</div>

				<div class="table-responsive">
					<table class="table table-striped table-bordered table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr>
								<th class="sorting" st-sort="docSource">Document</th>
								<th class="sorting" st-sort="erpNo">Number</th>
								<th class="sorting" st-sort="docNo" ng-if="isPayable">Supplier Invoice No</th>
								<th>Invoice Date</th>
								<th class="sorting" st-sort="customerName" ng-if="!isPayable">Customer</th>
								<th class="sorting" st-sort="partyName">{{isPayable ? 'Supplier' : 'Payer (billed to)'}}</th>
								<th class="sorting" st-sort="currency">Currency</th>
								<th class="sorting text-right" st-sort="netAmount">Amount</th>
								<th class="sorting text-right" st-sort="vatAmount">VAT</th>
								<th class="sorting text-right" st-sort="totalAmount">Total</th>
								<th>Missing Details</th>
								<th>Please Check</th>
							</tr>
							<tr>
								<th><input st-search="docSource" class="input-sm form-control" type="search" /></th>
								<th><input st-search="erpNo" class="input-sm form-control" type="search" /></th>
								<th ng-if="isPayable"><input st-search="docNo" class="input-sm form-control" type="search" /></th>
								<th><input st-search="docDate" class="input-sm form-control" type="search" /></th>
								<th ng-if="!isPayable"><input st-search="customerName" class="input-sm form-control" type="search" /></th>
								<th><input st-search="partyName" class="input-sm form-control" type="search" /></th>
								<th><input st-search="currency" class="input-sm form-control" type="search" /></th>
								<th></th>
								<th></th>
								<th></th>
								<th><input st-search="missingText" class="input-sm form-control" type="search" /></th>
								<th><input st-search="checkText" class="input-sm form-control" type="search" /></th>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr ng-repeat="row in displayedCollection">
								<td>{{row.docSource}}</td>
								<td>{{row.erpNo}}</td>
								<td ng-if="isPayable">{{row.docNo}}</td>
								<td>{{row.docDate}}</td>
								<td ng-if="!isPayable">{{row.customerName}}</td>
								<td>{{row.partyName}}</td>
								<td>{{row.currency}}</td>
								<td class="text-right">{{row.netAmount | number:2}}</td>
								<td class="text-right">{{row.vatAmount | number:2}}</td>
								<td class="text-right">{{row.totalAmount | number:2}}</td>
								<td>{{row.missingText}}</td>
								<td>{{row.checkText}}</td>
							</tr>
							<tr ng-if="!rowCollection.length">
								<td colspan="11" class="text-center">No invoices found for this period.</td>
							</tr>
						</tbody>
					</table>
				</div>
			</div>
			<footer class="panel-footer panel-footer-list" ng-show="isSearched">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
	</div>
</div>
