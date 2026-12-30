<style type="text/css">
.textareath {
	resize: vertical;
	max-height: 124px;
}

.ngdialog-content {
	width: 80% !important;
	bottom: 60px !important;
	margin: 2 auto !important;
}
</style>
<div class="wrapper-md">

	<div class="panel-body">
		<form class="form-horizontal" method="POST" name="modifyQuoteFormPop"
			novalidate>
			<div class="panel-body padding-0">
				<div class="wrapper-md">
					<div class="panel panel-default panel-default-list">
						<div class="table-responsive ">
							<table
								class="table table-striped table-hover dataTable no-footer">
								<thead class="dataTables-Main-Head">
									<tr>
										<th class="sorting" >Old Quotation No.</th>
										<th class="sorting" >New
											Quotation No.</th>
									</tr>
								</thead>
								<tbody class="dataTables-Main-Body">
									<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
										ng-repeat="objItem in popUpList">
										<td><a href="#/quotation/view/{{objItem.oldQuotationNo}}"
											target="_blank" ng-bind="objItem.oldQuotationNo"
											class="col-md-6 text-left control-label">{{objItem.oldQuotationNo}}</a></td>
										<td><a href="#/quotation/view/{{objItem.quotationNo}}"
											target="_blank" ng-bind="objItem.quotationNo"
											class="col-md-6 text-left control-label">{{objItem.quotationNo}}</a></td>
									</tr>
									<!-- 									<tr x-ng-show="showEmptyLabel"> -->
									<!-- 										<td colspan="6" class="text-center">No Records Found</td> -->
									<!-- 									</tr> -->
								</tbody>
							</table>
						</div>
					</div>
				</div>

			</div>
			<div class="form-actions">
				<div class="row">
					<div class="col-md-12">
						<button class="btn btn-danger" type="button"
							class="btn btn-success" ng-click="cancelPopup()">
							<i class="fa fa-close"></i> Close
						</button>
					</div>
				</div>
			</div>
		</form>

	</div>
</div>
