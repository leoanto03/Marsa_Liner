<style>
.ngdialog-overlay {
	
}

.ngdialog {
	z-index: 1000;
}

.inactive {
	color: red !important;
}

.ngdialog.ngdialog-theme-plain .ngdialog-content {
	max-width: 35%;
	width: 85%;
	position: absolute;
	top: 20%;
	left: 30%;
	margin: 0 auto;
}
</style>
<div class="wrapper-md">

	<div class="panel-body float-left padding-0">
		<form name="purchaseInvoiceDueDateForm" class="form-horizontal"
			novalidate>
			<div class="row">
				<h4 class="text-center">Cost Details!</h4>
				<div class="col-sm-12">
					<div class="table-responsive clear">
						<table class="table table-striped b-t b-light">
							<thead>
								<tr>

									<th colspan=1 class="width_25 text-center">Voyage<span
										style="color: red;"></span></th>
									<th colspan=1 class="width_25 text-center">Port<span
										style="color: red;"></span></th>
									<th colspan=1 class="width_25 text-center">Agency Cost
										Status<span style="color: red;"></span>
									</th>
									<th colspan=1 class="width_28 text-center">Port Cost
										Status<span style="color: red;"></span>
									</th>


								</tr>
							</thead>
							<tbody>
								<tr ng-repeat="(trIndex, row) in  costList ">


									<td class="width_25">
										<div class="row">
											<div class="col-xs-12">

												<span tooltip="{{row.voyageId}}"
													class="tool-tip-span text-right" ng-bind="row.voyageCode"></span>


											</div>
										</div>
									</td>


									<td class="width_25">
										<div class="row">
											<div class="col-xs-12">

												<span tooltip="{{row.port}}"
													class="tool-tip-span text-right" ng-bind="row.portCode"></span>


											</div>
										</div>
									</td>

									<td class="width_25"
										data-ng-class="{inactive:(row.agenctCostStatus=='TARIFF NOT AVAILABLE'||row.agenctCostStatus=='NOT AVAILABLE')}">
										<div class="row">
											<div class="col-xs-12">

												<span tooltip="{{row.port}}"
													class="tool-tip-span text-right"
													ng-bind="row.agenctCostStatus"></span>


											</div>
										</div>
									</td>

									<td class="width_28"
										data-ng-class="{inactive:(row.portCostStatus=='TARIFF NOT AVAILABLE'||row.portCostStatus=='NOT AVAILABLE')}">
										<div class="row">
											<div class="col-xs-12">

												<span tooltip="{{row.port}}"
													class="tool-tip-span text-right"
													ng-bind="row.portCostStatus"></span>


											</div>
										</div>
									</td>



								</tr>

							</tbody>
						</table>



						<div class="row">
							<div class="col-md-12">
								<span>
									<button class="btn btn-success btn-m" type="button"
										ng-click="exportRVCReport()">Export RVC</button>
								</span><span>
									<button class="btn btn-danger" type="button"
										ng-click="popupCancel()">Close</button>
								</span>
							</div>
						</div>

					</div>
				</div>
			</div>

		</form>
		<div class="row">
			<br>
		</div>
	</div>
	<footer class="panel-footer"> </footer>
</div>