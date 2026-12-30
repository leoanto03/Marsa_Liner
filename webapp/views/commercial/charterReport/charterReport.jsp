<script src="js/vendor/angular-chart/Chart.min1.js"></script>
<style>
.panel-default-list {
	overflow: auto;
}

.app-content-body {
	background: #fff;
}

.font-set {
	font-family: Source Sans Pro, Helvetica Neue, Helvetica, Arial,
		sans-serif;
	font-size: 16px;
}

.filter-align {
	float: left;
	height: 30px;
}

.chart-sima {
	text-align: center;
}

.align-text {
	padding-left: 0px !important;
	line-height: 30px !important;
	white-space: pre-wrap;
	overflow: hidden;
	text-overflow: ellipsis;
}

.align-text-th {
	padding: 0px !important;
	line-height: 35px !important;
}

.ui-select-bootstrap .ui-select-choices-row>a, .pt-lr-0 {
	padding: 0px !important;
	text-indent: 5px;
	overflow: auto;
}

.ui-select-bootstrap  .pull-left {
	overflow: hidden;
	display: inline-block;
	border-right: 1px solid #333;
}

.ui-select-bootstrap  .pt-lr-1 {
	padding-left: 0px !important;
	padding-right: 0px !important;
	line-height: 30px;
}

.wrap {
	width: 100%;
}

.wrap table {
	table-layout: fixed;
	width: 95%;
}

table tr td {
	padding: 5px;
	border: 1px solid #eee;
	width: 100px;
	word-wrap: break-word;
}

.cm_align_text {
	white-space: nowrap !important;
	display: block;
}

.bnk-bl .panel-footer .col-md-6 {
	width: 210px;
	padding: 0;
}

.min-ht {
	height: 280px !important;
	overflow: auto;
}

.w-no {
	white-space: nowrap;
}

.header-bg-color {
	background: #42a5f5 !important;
}

.color-white {
	color: white;
}

.pagination-bottom {
	left: 60px;
	position: relative;
}

.width_60p {
	width: 60px;
}

.multiselect {
	width: 244px !important
}
</style>
<input type="hidden" value="F0140" id="form_code_id">
<div class="panel-body padder-lg">
	<div class="body1" style="background-color: none">

		<div class="row">
			<div class="col-md-12 col-lg-12 col-sm-12">
				<div class="form-group ">
					<h4 class="control-label font-set chart-sima font-bold">Active
						Charter Vessels</h4>
					<div class="form-group chart-sima">
						<div class="wrapper-md">
							<div class="panel panel-default panel-default-list"
								st-table="displayedCollectionV2BClosed"
								st-safe-src="rowCollectionV2BClosed">
								<div
									class="panel-heading panel-heading-list padding-right-0 padding-left-0">
									<div class="row  m-n">
										<div
											class="col-md-6 padding-right-0 padding-left-0 header-with-breadcrumb font-bold">
										</div>
										<div class="col-md-6 text-right padding-right-0">
											<div class="row">
												<div class="col-md-6 p-r-3">
													<div class="btn btn-sm btn-info">
														<span ng-click="changeFont(3)"
															class="inline-block padding-both-side-2"> <i
															class="fa fa-font"></i>
														</span> <span ng-click="changeFont(1)"
															class="inline-block padding-both-side-2"> <i
															class="fa fa-plus"></i>
														</span> <span ng-click="changeFont(2)"
															class="inline-block padding-both-side-2"> <i
															class="fa fa-minus"></i>
														</span>
													</div>

												</div>
												<div class="col-md-6  p-l-0">
													<input type="text" st-search=""
														class="form-control input-sm p-tb-14 bg-white rounded padder"
														placeholder="Search">
												</div>
											</div>
										</div>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-5 control-label">Based On</label>
									<div class="col-md-7">
										<div class="radio radio-inline">
											<label class="i-checks"> <input
												ng-click="getActiveVessel(currentvoyagesFlag)" type="radio"
												class="radiobox style-0" ng_model="currentvoyagesFlag"
												value="PE" name="currentVoyage"> <i></i> Pending
											</label>
										</div>
										<div class="radio  radio-inline">
											<label class="i-checks"> <input
												ng-click="getActiveVessel(currentvoyagesFlag)" type="radio"
												class="radiobox style-0" ng_model="currentvoyagesFlag"
												value="PA" name="currentVoyage"> <i></i> Paid
											</label>
										</div>
									</div>
								</div>
								<div class="panel-body float-left padding-0">
									<div class="table-responsive ">
										<table
											class="table table-striped table-hover dataTable no-footer">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="width_5 text-center" st-sort="vesselName"
														style="background-color: #c6c47b !important;">Vessel
														Name</th>
													<th class="width_5 text-center" st-sort="charterPerDay"
														style="background-color: #c6c47b !important;">Charter
														Per Day</th>
													<th class="width_5 text-center" st-sort="charterFrom"
														style="background-color: #c6c47b !important;">Charter
														From</th>
													<th class="width_5 text-center" st-sort="charterTo"
														style="background-color: #c6c47b !important;">Charter
														Paid To</th>
													<th class="width_5 text-center" st-sort="owner"
														style="background-color: #c6c47b !important;">Owner</th>
													<th class="width_10 text-center" st-sort="operator"
														style="background-color: #c6c47b !important;">Operator</th>
													<th class="width_5 text-center" st-sort="delayDays"
														style="background-color: #c6c47b !important;">Delay
														in Days</th>
													<th class="width_5 text-center" st-sort="drafts"
														style="background-color: #c6c47b !important;">Draft</th>
													<th class="width_5 text-center" st-sort="voucher"
														style="background-color: #c6c47b !important;">Voucher</th>
													<th class="width_5 text-center" st-sort="paymentMade"
														style="background-color: #c6c47b !important;">Payment
														Made</th>
													<th class="width_5 text-center" st-sort="status"
														style="background-color: #c6c47b !important;">Status</th>
												</tr>
											</thead>
											<tbody class="dataTables-Main-Body">
												<tr bgcolor="#eee"
													ng-repeat="objdepartmentItem in displayedCollectionV2BClosed">
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.vesselName}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.charterPerDay}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.charterFrom}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.charterTo}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.owner}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.operator}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.delayDays}}</td>
													<td class="text-center" bgcolor="#eee"><a
														href="#/invoice/purchaseinvoice/PurchaseInvoiceEditTemp/{{objdepartmentItem.drafts}}"
														target="_blank" ng-bind="objdepartmentItem.drafts"
														class="font-blue">{{objdepartmentItem.drafts}}</a></td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.voucher}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.paymentMade}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.status}}</td>
												</tr>
											</tbody>
										</table>
										<footer class="panel-footer panel-footer-list">
											<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
										</footer>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>



		<div class="row">
			<div class="col-md-12 col-lg-12 col-sm-12">
				<div class="form-group ">
					<h4 class="control-label font-set chart-sima font-bold">Offhired
						Charter Vessels</h4>
					<div class="form-group chart-sima">
						<div class="wrapper-md">
							<div class="panel panel-default panel-default-list"
								st-table="displayedCollectionExpVoyages"
								st-safe-src="rowCollectionExpVoyages">
								<div
									class="panel-heading panel-heading-list padding-right-0 padding-left-0">
									<div class="row  m-n">
										<div
											class="col-md-6 padding-right-0 padding-left-0 header-with-breadcrumb font-bold">
										</div>
										<div class="col-md-6 text-right padding-right-0">
											<div class="row">
												<div class="col-md-6 p-r-3">
													<div class="btn btn-sm btn-info">
														<span ng-click="changeFont(3)"
															class="inline-block padding-both-side-2"> <i
															class="fa fa-font"></i>
														</span> <span ng-click="changeFont(1)"
															class="inline-block padding-both-side-2"> <i
															class="fa fa-plus"></i>
														</span> <span ng-click="changeFont(2)"
															class="inline-block padding-both-side-2"> <i
															class="fa fa-minus"></i>
														</span>
													</div>

												</div>
												<div class="col-md-6  p-l-0">
													<input type="text" st-search=""
														class="form-control input-sm p-tb-14 bg-white rounded padder"
														placeholder="Search">
												</div>
											</div>
										</div>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-5 control-label">Based On</label>
									<div class="col-md-7">
										<div class="radio radio-inline">
											<label class="i-checks"> <input
												ng-click="getOffhireVessel()" type="radio"
												class="radiobox style-0" ng_model="redeliveredVoyagesFlag"
												value="PE" name="redeliveredVoyage"> <i></i> Pending
											</label>
										</div>
										<div class="radio  radio-inline">
											<label class="i-checks"> <input
												ng-click="getOffhireVessel()" type="radio"
												class="radiobox style-0" ng_model="redeliveredVoyagesFlag"
												value="PA" name="redeliveredVoyage"> <i></i> Paid
											</label>
										</div>
									</div>
								</div>
								<div class="panel-body float-left padding-0">
									<div class="table-responsive ">
										<table
											class="table table-striped table-hover dataTable no-footer">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="width_5 text-center" st-sort="vesselName"
														style="background-color: #c6c47b !important;">Vessel
														Name</th>
													<th class="width_5 text-center" st-sort="charterPerDay"
														style="background-color: #c6c47b !important;">Charter
														Per Day</th>
													<th class="width_5 text-center" st-sort="charterFrom"
														style="background-color: #c6c47b !important;">Charter
														From</th>
													<th class="width_5 text-center" st-sort="charterTo"
														style="background-color: #c6c47b !important;">Charter
														Paid To</th>
													<th class="width_5 text-center" st-sort="owner"
														style="background-color: #c6c47b !important;">Owner</th>
													<th class="width_10 text-center" st-sort="operator"
														style="background-color: #c6c47b !important;">Operator</th>
													<th class="width_5 text-center" st-sort="delayDays"
														style="background-color: #c6c47b !important;">Delay
														in Days</th>
													<th class="width_5 text-center" st-sort="drafts"
														style="background-color: #c6c47b !important;">Apprv.
														Draft</th>
													<th class="width_5 text-center" st-sort="voucher"
														style="background-color: #c6c47b !important;">Voucher</th>
													<th class="width_5 text-center" st-sort="paymentMade"
														style="background-color: #c6c47b !important;">Payment
														Made</th>
													<th class="width_5 text-center" st-sort="status"
														style="background-color: #c6c47b !important;">Status</th>
												</tr>
											</thead>
											<tbody class="dataTables-Main-Body">
												<tr
													ng-repeat="objdepartmentItem in displayedCollectionExpVoyages">
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.vesselName}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.charterPerDay}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.charterFrom}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.charterTo}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.owner}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.operator}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.delayDays}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.drafts}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.voucher}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.paymentMade}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.status}}</td>
												</tr>
											</tbody>
										</table>
										<footer class="panel-footer panel-footer-list">
											<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
										</footer>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>

		<div class="row">
			<div class="col-md-12 col-lg-12 col-sm-12">
				<div class="form-group ">
					<h4 class="control-label font-set chart-sima font-bold">Chartered
						Out Vessels</h4>
					<div class="form-group chart-sima">
						<div class="wrapper-md">
							<div class="panel panel-default panel-default-list"
								st-table="displayedCollectionExpVoyages1"
								st-safe-src="rowCollectionExpVoyages1">
								<div
									class="panel-heading panel-heading-list padding-right-0 padding-left-0">
									<div class="row  m-n">
										<div
											class="col-md-6 padding-right-0 padding-left-0 header-with-breadcrumb font-bold">
										</div>
										<div class="col-md-6 text-right padding-right-0">
											<div class="row">
												<div class="col-md-6 p-r-3">
													<div class="btn btn-sm btn-info">
														<span ng-click="changeFont(3)"
															class="inline-block padding-both-side-2"> <i
															class="fa fa-font"></i>
														</span> <span ng-click="changeFont(1)"
															class="inline-block padding-both-side-2"> <i
															class="fa fa-plus"></i>
														</span> <span ng-click="changeFont(2)"
															class="inline-block padding-both-side-2"> <i
															class="fa fa-minus"></i>
														</span>
													</div>

												</div>
												<div class="col-md-6  p-l-0">
													<input type="text" st-search=""
														class="form-control input-sm p-tb-14 bg-white rounded padder"
														placeholder="Search">
												</div>
											</div>
										</div>
									</div>
								</div>

								<div class="panel-body float-left padding-0">
									<div class="table-responsive ">
										<table
											class="table table-striped table-hover dataTable no-footer">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="width_5 text-center" st-sort="vesselName"
														style="background-color: #c6c47b !important;">Vessel
														Name</th>
													<th class="width_5 text-center" st-sort="charterPerDay"
														style="background-color: #c6c47b !important;">Charter
														Per Day</th>
													<th class="width_5 text-center" st-sort="charterFrom"
														style="background-color: #c6c47b !important;">Charter
														From</th>
													<th class="width_5 text-center" st-sort="charterTo"
														style="background-color: #c6c47b !important;">Charter
														Paid To</th>
													<th class="width_5 text-center" st-sort="owner"
														style="background-color: #c6c47b !important;">Owner</th>
													<th class="width_10 text-center" st-sort="operator"
														style="background-color: #c6c47b !important;">Operator</th>
													<th class="width_5 text-center" st-sort="delayDays"
														style="background-color: #c6c47b !important;">Delay
														in Days</th>
													<th class="width_5 text-center" st-sort="drafts"
														style="background-color: #c6c47b !important;">Apprv.
														Draft</th>
													<th class="width_5 text-center" st-sort="voucher"
														style="background-color: #c6c47b !important;">Voucher</th>
													<th class="width_5 text-center" st-sort="paymentMade"
														style="background-color: #c6c47b !important;">Payment
														Made</th>
													<th class="width_5 text-center" st-sort="status"
														style="background-color: #c6c47b !important;">Status</th>
												</tr>
											</thead>
											<tbody class="dataTables-Main-Body">
												<tr
													ng-repeat="objdepartmentItem in displayedCollectionExpVoyages">
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.vesselName}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.charterPerDay}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.charterFrom}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.charterTo}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.owner}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.operator}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.delayDays}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.drafts}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.voucher}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.paymentMade}}</td>
													<td class="text-center" bgcolor="#eee">{{objdepartmentItem.status}}</td>
												</tr>
											</tbody>
										</table>
										<footer class="panel-footer panel-footer-list">
											<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
										</footer>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>

		<div class="form-actions">
			<div class="row">
				<a id="perfExcelExport" stype="display:none"
					href="filePath/PerformanceReport.xls"
					download="PerformanceReport.xls"></a>
				<div class="col-md-12" id="divLikId">
					<button class="btn btn-primary" type="button" id="exportXl"
						ng-click="excelReport()">Export Excel</button>
				</div>
			</div>
		</div>
	</div>
</div>