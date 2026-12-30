<style>
.table>tbody>tr>td, .table>tfoot>tr>td {
	padding: 4px 10px;
	font-size: 11px;
}

.table>thead>tr>th {
	padding: 0px 10px 0px 10px;
	font-size: 12px;
}

.width_55 {
	width: 55px;
}

.selectivity-input {
	display: inline-block;
	width: 90px !important;
}

.scrollableContainer {
	height: 400px !important;
	position: relative;
	padding-top: 35px;
	overflow: hidden;
}

.partial-approved {
	background: #edba44 !important;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Operation</a></li>
				<li><a x-ui-sref="app.operations.loading">Loading</a></li>
				<li><a x-ui-sref="app.operations.loading.loadingsummary">Loading
						Summary</a></li>
				<li data-ng-if="loadingSummaryAdminValidate.isCorrectionAdvice"><a
					x-ui-sref="">Correction Request</a></li>
				<li data-ng-if="loadingSummaryAdminValidate.isCorrectionApprove"><a
					x-ui-sref="">Correction Approve</a></li>
			</ol>
		</div>
		<div class="panel-body">
			<section id="widget-grid">
				<div class="row">
					<article class="col-sm-12">
						<div class="panel-body">
							<form class="form-horizontal" name="loadingSummaryCorrectionForm"
								novalidate>
								<div class="row"
									data-ng-if="loadingSummaryAdminValidate.isCorrectionAdvice">
									<div class="col-lg-12">
										<div class="col-sm-12 col-md-3 col-lg-3">
											<div class="form-group">
												<label class="col-md-5 control-label">Vessel</label>
												<div class="col-md-7">
													<label class="padding-left-10 control-label">{{vesselName}}</label>
												</div>
											</div>
										</div>
										<div class="col-sm-12 col-md-3 col-lg-3">
											<div class="form-group">
												<label class="col-md-5 control-label">Voyage</label>
												<div class="col-md-7">
													<label class="col-md-15 control-label text-left">{{loadingSummaryCorrection.voyage}}</label>
												</div>
											</div>
										</div>
										<div class="col-sm-12 col-md-3 col-lg-3">
											<div class="form-group">
												<label class="col-md-5 control-label">POL</label>
												<div class="col-md-7">
													<label class="col-md-15 control-label text-left">{{loadingSummaryCorrection.pol}}</label>
												</div>
											</div>
										</div>
										<div class="col-sm-12 col-md-3 col-lg-3">
											<div class="form-group">
												<label class="col-md-5 control-label">Rotation No:</label>
												<div class="col-md-7"></div>
											</div>
										</div>
									</div>
									<div class="col-lg-12">
										<div class="col-sm-12 col-md-4 col-lg-4">
											<div class="form-group">
												<label class="col-md-4 control-label">Sailing Date</label>
												<div class="col-md-7">
													<label class="control-label">{{loadingSummaryCorrection.sailingDate}}</label>
												</div>
											</div>
										</div>
									</div>
								</div>
								<div class="row"
									data-ng-if="loadingSummaryAdminValidate.isCorrectionAdvice">
									<div
										class="panel-body jarvis-content col-sm-12 col-md-12 col-lg-12">
										<div class="widget-body no-padding ">
											<div class="table-responsive ">
											<scrollable-table watch="rowCollectionAdvice" resizable>
												<table id="dt_basic"
													class="table table-striped table-bordered table-hover dataTable no-footer">
													<thead class="dataTables-Main-Head">
														<tr>
															<th class="width_1">S.No</th>
															<th class="width_5"><label class="i-checks m-b-none">
																	<input type="checkbox" data-ng-model="globalCheck"
																	data-ng-click="globalCheckBox(globalCheck)"> <i></i>
															</label></th>
															<th class="width_4 text-center">Invoice No.</th>
															<th class="width_4 text-center">Loading Id.</th>
															<th class="width_4 text-center">Customer</th>
															<th class="width_4 text-center">Pol</th>
															<th class="width_4 text-center">Pod</th>
															<th class="width_4 text-center">Fpod</th>
															<th class="width_4 text-center">Slot</th>
															<th class="width_4 text-center">Sub Slot</th>
															<th class="width_4 text-center">Stack</th>
															<th class="width_1 text-center">M20</th>
															<th class="width_1 text-center">M40</th>
															<th class="width_1 text-center">M45</th>
															<th class="width_1 text-center">D20</th>
															<th class="width_1 text-center">D40</th>
															<th class="width_1 text-center">D45</th>
															<th class="width_1 text-center">R20</th>
															<th class="width_1 text-center">R40</th>
															<th class="width_1 text-center">OOG20</th>
															<th class="width_1 text-center">OOG40</th>
															<th class="width_1 text-center">RI20</th>
															<th class="width_1 text-center">RI40</th>
															<th class="width_1 text-center">FLEXI-20</th>
															<th class="width_1 text-center">FLEXI-40</th>
															<th class="width_1 text-center">IMCO-20</th>
															<th class="width_1 text-center">IMCO-40</th>
															<th class="width_1 text-center">OOG SL</th>
															<th class="width_1 text-center">20'S</th>
															<th class="width_1 text-center">40'S</th>
															<th class="width_1 text-center">TOT</th>
															<th class="width_5 text-center">WGT</th>
															<th class="width_1 text-center">MH40</th>
															<th class="width_1 text-center">DH40</th>
															<th class="width_1 text-center">RH40</th>
															<th class="width_1 text-center">DI20</th>
															<th class="width_1 text-center">DI40</th>
															<th class="width_1 text-center">DI45</th>
															<th class="width_1 text-center">MI20</th>
															<th class="width_1 text-center">MI40</th>
															<th class="width_1 text-center">ODO20</th>
															<th class="width_1 text-center">ODO40</th>
															<th class="width_1 text-center">OOGI20</th>
															<th class="width_1 text-center">OOGI40</th>
															<th class="width_3 text-center">WO</th>
															<th class="width_4 text-center">Special</th>
															<th class="width_4 text-center">Billing Terms</th>
															<th class="width_4 text-center">Shipment</th>
															<th class="width_4 text-center">Invoice To</th>
															<th class="width_4 text-center">Remarks</th>
															<th class="width_4 text-center">Reason</th>
															<th class="width_4 text-center">Department</th>
															<th class="width_4 text-center">File Attachment</th>
														</tr>

													</thead>
													<tbody
														data-ng-repeat="(tIndex, objLoadingSummary) in rowCollectionAdvice" 
														data-ng-controller="mloWiseListDetails">
														<tr>
															<td class="">{{objLoadingSummary.index}}</td>
															<td>
																<div class="checkbox">
																	<span data-ng-if="objLoadingSummary.reference === 'B'">
																		<label class="i-checks"> <input
																			type="checkbox"
																			data-ng-model="objLoadingSummary.defaultcheckBoxId"
																			data-ng-click="globalCheckBox1(objLoadingSummary.defaultcheckBoxId,0,objLoadingSummary.loadingId,'')">
																			<i></i>
																	</label> <i class="glyphicon glyphicon-plus"
																		data-ng-click="loadSubList(tIndex)"></i>
																	</span>
																</div> <span data-ng-if="objLoadingSummary.reference === 'A'">-</span>
															</td>
															<td class="w-s-no padding-top-10 padding-left-5">{{objLoadingSummary.correctionInv}}
																{{objLoadingSummary.phcInvoiceNo}}</td>
															<td class="w-s-no padding-top-10 padding-left-5">{{objLoadingSummary.loadingId}}</td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'">
																	<selectivity list="objLoadingSummary.mloList"
																		property="objLoadingSummary.mlo" name="mlo"></selectivity>
															</span> <span class='padding-top-10 padding-left-10'
																data-ng-if="objLoadingSummary.reference === 'A'">
																	{{objLoadingSummary.mloName}} </span></td>
															<td class="w-s-no"><span
																data-ng-if="objLoadingSummary.reference === 'B'">
																	<selectivity list="objLoadingSummary.polList"
																		property="objLoadingSummary.pol" name="pol"></selectivity>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">{{objLoadingSummary.pol}}
															</span></td>
															<td class="w-s-no"><span
																data-ng-if="objLoadingSummary.reference === 'B'">
																	<selectivity list="objLoadingSummary.podList"
																		property="objLoadingSummary.pod" name="pol"></selectivity>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">{{objLoadingSummary.pod}}
															</span></td>
															<td class="w-s-no"><span
																data-ng-if="objLoadingSummary.reference === 'B'">
																	<selectivity list="objLoadingSummary.fpodList"
																		property="objLoadingSummary.fpod" name="fpod"></selectivity>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">{{objLoadingSummary.fpod}}
															</span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'">
																	<selectivity list="objLoadingSummary.slotList"
																		property="objLoadingSummary.slotId" name="slotId"></selectivity>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">{{objLoadingSummary.slotName}}
															</span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'">
																	<selectivity list="objLoadingSummary.subSlotList"
																		property="objLoadingSummary.subSlotId"
																		name="subSlotId"></selectivity>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">{{objLoadingSummary.subSlot}}
															</span></td>
															<td><span id="refB{{tIndex}}"
																data-ng-if="objLoadingSummary.reference === 'B'">
<!-- 																	<ui-select multiple ng-model="objLoadingSummary.stack" -->
<!-- 																		ng-property="objLoadingSummary.stack" -->
<!-- 																		search-enabled="searchEnabled" ng-disabled="disabled" -->
<!-- 																		id="stack{{tIndex}}" friendly-name="Stack" -->
<!-- 																		validation="required" theme="select2" name="stack" -->
<!-- 																		style="width: 300px;"> <ui-select-match -->
<!-- 																		placeholder="Select...">{{$item.text}} -->
<!-- 																	</ui-select-match> <ui-select-choices -->
<!-- 																		repeat="r.id as r in objLoadingSummary.stackList| filter: $select.search">{{r.id}} -->
<!-- 																	</ui-select-choices> </ui-select>  -->
<!-- 																	<autocomplete ng-model="objLoadingSummary.stack" -->
<!-- 																		attr-inputclass="form-control" name="stack" -->
<!-- 																		attr-placeholder="Stack" click-activation="true" -->
<!-- 																		data="objLoadingSummary.stackList" -->
<!-- 																		friendly-name="Stack" validation="required"></autocomplete> -->
																																	<input type="text" readonly	 ng-click="addStackCorrReq(tIndex,objLoadingSummary)"																class="form-control input-sm width_55"
																																		data-ng-model="objLoadingSummary.stack">
																	<!-- 																<multiselectivity list="objLoadingSummary.stackList" property="objLoadingSummary.stack" id="stack" ng-model="objLoadingSummary.stack"  ></multiselectivity> -->
																	<!-- 																	<select ng-model="objLoadingSummary.stack" multiple="multiple" id="stack" -->
																	<!-- 																	name="stack" ng-options="option.id for option in objLoadingSummary.stackList"></select> -->
																	<!-- 																	<selectivity list="objLoadingSummary.stackList" -->
																	<!-- 																		property="objLoadingSummary.stack" name="stack"></selectivity> -->
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">{{objLoadingSummary.stack}}
															</span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'"><input
																	type="text" class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.m20"> </span> <span
																class="padding-top-10 padding-left-10 text-left"
																data-ng-if="objLoadingSummary.reference === 'A'">{{objLoadingSummary.m20}}
															</span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.m40"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">
																	{{objLoadingSummary.m40}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.m45"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">
																	{{objLoadingSummary.m45}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.d20"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">
																	{{objLoadingSummary.d20}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.d40"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">
																	{{objLoadingSummary.d40}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.d45"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">
																	{{objLoadingSummary.d45}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.r20"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">
																	{{objLoadingSummary.r20}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.r40"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">
																	{{objLoadingSummary.r40}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.oog20"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">
																	{{objLoadingSummary.oog20}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.oog40"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">
																	{{objLoadingSummary.oog40}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.rI20"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">
																	{{objLoadingSummary.rI20}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.rI40"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">
																	{{objLoadingSummary.rI40}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.flexi20"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">
																	{{objLoadingSummary.flexi20}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.flexi40"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">
																	{{objLoadingSummary.flexi40}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.im20"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">
																	{{objLoadingSummary.im20}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.im40"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">
																	{{objLoadingSummary.im40}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.oogslotLoss"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">
																	{{objLoadingSummary.oogslotLoss}} </span></td>
															<td>{{ objLoadingSummary.m20 * 1 +
																objLoadingSummary.d20 * 1 + objLoadingSummary.r20 * 1 +
																objLoadingSummary.oog20 * 1 +
																objLoadingSummary.oogslotLoss * 1 +
																objLoadingSummary.rI20 * 1 + objLoadingSummary.flexi20 *
																1 + objLoadingSummary.im20 * 1 }}</td>
															<td>{{ objLoadingSummary.m40 * 1 +
																objLoadingSummary.m45 * 1 + objLoadingSummary.d40 * 1 +
																objLoadingSummary.d45 * 1 +objLoadingSummary.r40 * 1
																+objLoadingSummary.oog40 * 1 + objLoadingSummary.rI40 *
																1 + objLoadingSummary.flexi40 * 1 +
																objLoadingSummary.im40 * 1 }}</td>
															<td>{{ (objLoadingSummary.m20 * 1 +
																objLoadingSummary.d20 * 1 + objLoadingSummary.r20 * 1 +
																objLoadingSummary.oog20 * 1 + objLoadingSummary.rI20 * 1
																+ objLoadingSummary.flexi20 * 1 + objLoadingSummary.im20
																* 1 + objLoadingSummary.oogslotLoss * 1 ) +
																(objLoadingSummary.m40 * 2 + objLoadingSummary.m45 * 2 +
																objLoadingSummary.d40 * 2 + objLoadingSummary.d45 * 2
																+objLoadingSummary.r40 * 2 +objLoadingSummary.oog40 * 2
																+ objLoadingSummary.rI40 * 2 + objLoadingSummary.flexi40
																* 2 + objLoadingSummary.im40 * 2)}}</td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.weight"
																	ng-pattern-restrict="^\d+(?:\.\d{0,3})?$">
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">
																	{{objLoadingSummary.weight}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.mH40"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">
																	{{objLoadingSummary.mH40}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.dh40"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">
																	{{objLoadingSummary.dh40}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.rH40"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">
																	{{objLoadingSummary.rH40}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.dI20"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">
																	{{objLoadingSummary.dI20}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.dI40"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">
																	{{objLoadingSummary.dI40}} </span></td>

															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.dI45"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">
																	{{objLoadingSummary.dI45}} </span></td>

															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.mI20"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">
																	{{objLoadingSummary.mI20}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'"><input
																	type="text" class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.mI40"
																	allow-only-numbers></span> <span
																class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">
																	{{objLoadingSummary.mI40}} </span></td>


															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.odo20"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">
																	{{objLoadingSummary.odo20}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'"><input
																	type="text" class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.odo40"
																	allow-only-numbers></span> <span
																class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">
																	{{objLoadingSummary.odo40}} </span></td>

															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.oogi20"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">
																	{{objLoadingSummary.oogi20}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'"><input
																	type="text" class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.oogi40"
																	allow-only-numbers></span> <span
																class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">
																	{{objLoadingSummary.oogi40}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'"><input
																	type="text" class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.woNumber"></span> <span
																class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">
																	{{objLoadingSummary.woNumber}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'">
																	<selectivity list="objLoadingSummary.specialList"
																		property="objLoadingSummary.special" name="special"></selectivity>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">{{objLoadingSummary.special}}
															</span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'">
																	<selectivity list="objLoadingSummary.billingTermsList"
																		property="objLoadingSummary.billingTerms"
																		name="billingTerms"></selectivity>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">{{objLoadingSummary.billingTerms}}
															</span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'">
																	<selectivity list="objLoadingSummary.shipmentList"
																		property="objLoadingSummary.shipment" name="shipment"></selectivity>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">{{objLoadingSummary.shipment}}
															</span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'">
																	<selectivity list="objLoadingSummary.payerList"
																		property="objLoadingSummary.invoiceTo"
																		name="invoiceTo"></selectivity>
															</span> <span class='padding-top-10 padding-left-10'
																data-ng-if="objLoadingSummary.reference === 'A'">
																	{{objLoadingSummary.invoiceToName}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'">
																	<input type="text" class="form-control input-sm"
																	style="width: 250px"
																	data-ng-model="objLoadingSummary.correctionremarks">
															</span> <span
																class="padding-top-10 padding-left-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">
																	{{objLoadingSummary.remarks}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'">
																	<input type="text" class="form-control input-sm"
																	style="width: 250px"
																	data-ng-model="objLoadingSummary.correctionReason">
															</span> <span
																class="padding-top-10 padding-left-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference === 'A'">
																	- </span></td>
															<td>
															    <span data-ng-if="objLoadingSummary.reference === 'B'">-</span>
															    <span class='padding-top-10 padding-left-10'
																          data-ng-if="objLoadingSummary.reference === 'A'">
															        <span ng-if="isInvoicePresent(objLoadingSummary)">FINANCE</span>
													 <selectivity ng-if="!isInvoicePresent(objLoadingSummary)"
															      list="departmentList" id="dept{{$index}}"
															       property="objLoadingSummary.department" name="department">
													 </selectivity>
															</span>
													</td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'B'">-
															</span> <span class='padding-top-10 padding-left-10'
																data-ng-if="objLoadingSummary.reference === 'A'">
																<button ng-click="fileUpload($index)"
																		class="btn btn-sm btn-info"
																		ng-disabled="subForm.$invalid" type="button"
																		style="border-radius: 31%; background-color: mediumblue; color: white !important; font-size: 11px; font-style: oblique;">
																		<i class="fa fa-plus"></i> Add Files
																	</button>
																	<div class=""
																		ng-repeat="(tIndex, files) in rowCollectionAdvice[$index].filelist">
																		<div ng-if="rowCollectionAdvice[$index].loadingId!=''">
																			{{tIndex+1}} ) <a style="color: green">{{files.filename}}</a>
<!-- 																			<button class="btn btn-default input-sm" -->
<!-- 																				type="button" -->
<!-- 																				ng-click="deleteuploadfiles(files.filename)" -->
<!-- 																				data-toggle="tooltip" title="Delete file"> -->
<!-- 																				<i class="fa fa-trash"></i> -->
<!-- 																			</button> -->
																		</div>
																	</div>
															</span></td>
														</tr>

														<tr
															data-ng-repeat="(trIndex, objSubLoadingSummaryCa) in objLoadingSummary.subCorrectionReqList"
															data-ng-if="objLoadingSummary.subCorrectionReqList.length > 0 && objLoadingSummary.reference === 'B'"
															data-ng-controller="mloWiseSubListDetails">
															<td></td>
															<td><label class="i-checks m-b-none"> <input
																	type="checkbox"
																	data-ng-model="objSubLoadingSummaryCa.defaultcheckBoxId">
																	<i></i>
															</label><i class="glyphicon glyphicon-trash"
																data-ng-click="deleteSubList(tIndex,trIndex)"></i></td>
															<td>-</td>
															<td>{{objSubLoadingSummaryCa.loadingId}}</td>
															<td><selectivity
																	list="objSubLoadingSummaryCa.mloList"
																	property="objSubLoadingSummaryCa.mlo" name="mlo"></selectivity>
															</td>
															<td><selectivity
																	list="objSubLoadingSummaryCa.polList"
																	property="objSubLoadingSummaryCa.pol" name="pol"></selectivity></td>
															<td><selectivity
																	list="objSubLoadingSummaryCa.podList"
																	property="objSubLoadingSummaryCa.pod" name="pol"></selectivity></td>
															<td><selectivity
																	list="objSubLoadingSummaryCa.fpodList"
																	property="objSubLoadingSummaryCa.fpod" name="fpod"></selectivity></td>
															<td><selectivity
																	list="objSubLoadingSummaryCa.slotList"
																	property="objSubLoadingSummaryCa.slotId" name="slotId"></selectivity></td>
															<td><selectivity
																	list="objSubLoadingSummaryCa.subSlotList"
																	property="objSubLoadingSummaryCa.subSlotId"
																	name="subSlotId"></selectivity></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.stack">
																<!-- 																<selectivity --> <!-- 																	list="objSubLoadingSummaryCa.stackList" -->
																<!-- 																	property="objSubLoadingSummaryCa.stack" name="stack"></selectivity> -->
															</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.m20"
																allow-only-numbers></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.m40"
																allow-only-numbers></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.m45"
																allow-only-numbers></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.d20"
																allow-only-numbers></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.d40"
																allow-only-numbers></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.d45"
																allow-only-numbers></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.r20"
																allow-only-numbers></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.r40"
																allow-only-numbers></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.oog20"
																allow-only-numbers></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.oog40"
																allow-only-numbers></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.rI20"
																allow-only-numbers></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.rI40"
																allow-only-numbers></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.flexi20"
																allow-only-numbers></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.flexi40"
																allow-only-numbers></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.im20"
																allow-only-numbers></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.im40"
																allow-only-numbers></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.oogslotLoss"
																allow-only-numbers></td>
															<td>{{ objSubLoadingSummaryCa.m20 * 1 +
																objSubLoadingSummaryCa.d20 * 1 +
																objSubLoadingSummaryCa.r20 * 1 +
																objSubLoadingSummaryCa.oog20 * 1 +
																objSubLoadingSummaryCa.oogslotLoss * 1 +
																objSubLoadingSummaryCa.rI20 * 1 +
																objSubLoadingSummaryCa.flexi20 * 1 +
																objSubLoadingSummaryCa.im20 * 1 }}</td>
															<td>{{ objSubLoadingSummaryCa.m40 * 1 +
																objSubLoadingSummaryCa.m45 * 1 +
																objSubLoadingSummaryCa.d40 * 1 +
																objSubLoadingSummaryCa.d45 * 1
																+objSubLoadingSummaryCa.r40 * 1
																+objSubLoadingSummaryCa.oog40 * 1 +
																objSubLoadingSummaryCa.rI40 * 1 +
																objSubLoadingSummaryCa.flexi40 * 1 +
																objSubLoadingSummaryCa.im40 * 1 }}</td>
															<td>{{ (objSubLoadingSummaryCa.m20 * 1 +
																objSubLoadingSummaryCa.d20 * 1 +
																objSubLoadingSummaryCa.r20 * 1 +
																objSubLoadingSummaryCa.oog20 * 1 +
																objSubLoadingSummaryCa.rI20 * 1 +
																objSubLoadingSummaryCa.flexi20 * 1 +
																objSubLoadingSummaryCa.im20 * 1 +
																objSubLoadingSummaryCa.oogslotLoss * 1 ) +
																(objSubLoadingSummaryCa.m40 * 2 +
																objSubLoadingSummaryCa.m45 * 2 +
																objSubLoadingSummaryCa.d40 * 2 +
																objSubLoadingSummaryCa.d45 * 2
																+objSubLoadingSummaryCa.r40 * 2
																+objSubLoadingSummaryCa.oog40 * 2 +
																objSubLoadingSummaryCa.rI40 * 2 +
																objSubLoadingSummaryCa.flexi40 * 2 +
																objSubLoadingSummaryCa.im40 * 2)}}</td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.weight"
																ng-pattern-restrict="^\d+(?:\.\d{0,3})?$"></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.mH40"
																allow-only-numbers></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.dh40"
																allow-only-numbers></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.rH40"
																allow-only-numbers></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.dI20"
																allow-only-numbers></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.dI40"
																allow-only-numbers></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.dI45"
																allow-only-numbers></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.mI20"
																allow-only-numbers></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.mI40"
																allow-only-numbers></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.odo20"
																allow-only-numbers></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.odo40"
																allow-only-numbers></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.oogi20"
																allow-only-numbers></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.oogi40"
																allow-only-numbers></td>
															<td><input type="text"
																class="form-control input-sm width_55"
																data-ng-model="objSubLoadingSummaryCa.woNumber"></td>
															<td><selectivity
																	list="objSubLoadingSummaryCa.specialList"
																	property="objSubLoadingSummaryCa.special"
																	name="special" ></selectivity></td>
															<td><selectivity
																	list="objSubLoadingSummaryCa.billingTermsList"
																	property="objSubLoadingSummaryCa.billingTerms"
																	name="billingTerms"></selectivity></td>
															<td><selectivity
																	list="objSubLoadingSummaryCa.shipmentList"
																	property="objSubLoadingSummaryCa.shipment"
																	name="shipment"></selectivity></td>
															<td><selectivity
																	list="hansonpayer"
																	property="objSubLoadingSummaryCa.invoiceTo"
																	name="invoiceTo"></selectivity></td>
															<td><input type="text" class="form-control input-sm"
																style="width: 250px"
																data-ng-model="objSubLoadingSummaryCa.correctionremarks"></td>
															<td><input type="text" class="form-control input-sm"
																style="width: 250px"
																data-ng-model="objSubLoadingSummaryCa.correctionReason"></td>
															<td>-</td>
															<td>-</td>
														</tr>

													</tbody>
												</table>
												</scrollable-table>
											</div>
										</div>
									</div>
								</div>
								<div class="row"
									data-ng-if="loadingSummaryAdminValidate.isCorrectionApprove">
									<div class=" jarvis-content col-sm-12 col-md-12 col-lg-12">
										<div class="widget-body no-padding ">

											<div class="table-responsive ">
												<table id="dt_basic"
													class="table table-striped table-bordered table-hover dataTable no-footer">
													<thead class="dataTables-Main-Head">
														<tr>
															<th class="width_2 text-center">S.No</th>
															<th class="width_2 text-center"><label
																class="i-checks m-b-none"> <input
																	type="checkbox" data-ng-model="globalCheck"
																	data-ng-click="globalCheckBox(globalCheck)"> <i></i></label></th>
															<th class="width_7 text-center">Request No</th>
															<th class="width_7 text-center">Vessel</th>
															<th class="width_7 text-center">Voyage</th>
															<!-- <th class="width_7 text-center">Sailing Date</th> -->
															<th class="width_7 text-center">Invoice No.</th>
															<th class="width_7 text-center">Loading id</th>
															<th class="width_7 text-center">Customer</th>
															<th class="width_7 text-center">POL</th>
															<th class="width_7 text-center">POD</th>
															<th class="width_7 text-center">FPOD</th>
															<th class="width_7 text-center">SLOT</th>
															<th class="width_7 text-center">Sub SLOT</th>
															<th class="width_7 text-center">Stack</th>
															<th class="width_1 text-center">M20</th>
															<th class="width_1 text-center">M40</th>
															<th class="width_1 text-center">M45</th>
															<th class="width_1 text-center">D20</th>
															<th class="width_1 text-center">D40</th>
															<th class="width_1 text-center">D45</th>
															<th class="width_1 text-center">R20</th>
															<th class="width_1 text-center">R40</th>
															<th class="width_1 text-center">OOG20</th>
															<th class="width_1 text-center">OOG40</th>
															<th class="width_1 text-center">RI20</th>
															<th class="width_1 text-center">RI40</th>
															<th class="width_7 text-center">FLEXI-20</th>
															<th class="width_7 text-center">FLEXI-40</th>
															<th class="width_7 text-center">IMCO-20</th>
															<th class="width_7 text-center">IMCO-40</th>
															<th class="width_7 text-center">OOG SL</th>
															<th class="width_7 text-center">Cost(USD)</th>
															<th class="width_7 text-center">Type</th>
															<th class="width_1 text-center">20'S</th>
															<th class="width_1 text-center">40'S</th>
															<th class="width_1 text-center">TOT</th>
															<th class="width_7 text-center">Weight</th>
															<th class="width_7 text-center">MH40</th>
															<th class="width_7 text-center">DH40</th>
															<th class="width_7 text-center">RH40</th>
															<th class="width_7 text-center">DI20</th>
															<th class="width_7 text-center">DI40</th>
															<th class="width_7 text-center">DI45</th>
															<th class="width_7 text-center">MI20</th>
															<th class="width_7 text-center">MI40</th>
															<th class="width_7 text-center">ODO20</th>
															<th class="width_7 text-center">ODO40</th>
															<th class="width_7 text-center">OOGI20</th>
															<th class="width_7 text-center">OOGI40</th>
															<th class="width_7 text-center">WO</th>
															<th class="width_7 text-center">Special</th>
															<th class="width_7 text-center">Billing Terms</th>
															<th class="width_7 text-center">Shipment</th>
															<th class="width_4 text-center">Invoice To</th>
															<th class="width_7 text-center">Department</th>
															<th class="width_7 text-center">Advice Remarks</th>
															<th class="width_7 text-center">Reason</th>
															<th class="width_7 text-center">Attachments</th>
														</tr>
													</thead>
													<tbody>
														<tr
															data-ng-repeat="(trIndex, objLoadingSummary) in rowCollectionApprove"
															data-ng-controller="mloWiseApproListDetails"
															data-ng-class="(objLoadingSummary.status === 'PA') ? 'partial-approved'  : ''">
															<td class="">{{objLoadingSummary.index}}</td>
															<td class="padding-top-10 padding-left-5"><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	- </span> <span
																data-ng-if="objLoadingSummary.reference !== 'C'"><label
																	class="i-checks m-b-none"> <input
																		type="checkbox"
																		data-ng-model="objLoadingSummary.defaultcheckBoxId"
																		data-ng-click="globalCheckBox1(objLoadingSummary.defaultcheckBoxId,1,objLoadingSummary.correctionId,objLoadingSummary.correctionReqDtlId)">
																		<i></i>
																</label></span></td>

															<td class="padding-top-10 padding-left-10">{{objLoadingSummary.correctionId}}</td>
															<td class="w-s-no padding-top-10 padding-left-10">{{objLoadingSummary.vessel}}</td>
															<td class="w-s-no padding-top-10 padding-left-10">{{objLoadingSummary.voyage}}</td>
															<td class="w-s-no padding-top-10 padding-left-10">{{objLoadingSummary.correctionInv}}</td>
															<td class="w-s-no padding-top-10 padding-left-10">{{objLoadingSummary.loadingId}}</td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<selectivity list="objLoadingSummary.mloList"
																		property="objLoadingSummary.mlo" name="mlo"></selectivity>
															</span> <span data-ng-if="objLoadingSummary.reference !== 'C'"
																class='padding-left-10'>{{objLoadingSummary.mloName}}
															</span></td>
															<td class="w-s-no"><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<selectivity list="objLoadingSummary.polList"
																		property="objLoadingSummary.pol" name="pol"></selectivity>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">{{objLoadingSummary.pol}}
															</span></td>
															<td class="w-s-no"><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<selectivity list="objLoadingSummary.podList"
																		property="objLoadingSummary.pod" name="pol"></selectivity>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">{{objLoadingSummary.pod}}
															</span></td>
															<td class="w-s-no"><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<selectivity list="objLoadingSummary.fpodList"
																		property="objLoadingSummary.fpod" name="fpod"></selectivity>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">{{objLoadingSummary.fpod}}
															</span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<selectivity list="objLoadingSummary.slotList"
																		property="objLoadingSummary.slotId" name="slotId"></selectivity>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">{{objLoadingSummary.slotName}}
															</span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<selectivity list="objLoadingSummary.subSlotList"
																		property="objLoadingSummary.subSlotId"
																		name="subSlotId"></selectivity>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">{{objLoadingSummary.subSlot}}
															</span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<input type="text" readonly
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.stack"
																	allow-only-numbers> <!-- 																	<selectivity list="objLoadingSummary.stackList" -->
																	<!-- 																		property="objLoadingSummary.stack" name="stack"></selectivity> -->
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">{{objLoadingSummary.stack}}
															</span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'"><input
																	type="text" class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.m20"
																	allow-only-numbers> </span> <span
																class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">
																	{{objLoadingSummary.m20}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.m40"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">
																	{{objLoadingSummary.m40}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.m45"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">
																	{{objLoadingSummary.m45}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.d20"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">
																	{{objLoadingSummary.d20}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.d40"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">
																	{{objLoadingSummary.d40}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.d45"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">
																	{{objLoadingSummary.d45}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.r20"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">
																	{{objLoadingSummary.r20}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.r40"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">
																	{{objLoadingSummary.r40}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.oog20"
																	allow-only-numbers>
															</span> <span class="padding-top-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">
																	{{objLoadingSummary.oog20}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.oog40"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">
																	{{objLoadingSummary.oog40}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.rI20"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">
																	{{objLoadingSummary.rI20}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.rI40"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">
																	{{objLoadingSummary.rI40}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.flexi20"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">
																	{{objLoadingSummary.flexi20}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.flexi40"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">
																	{{objLoadingSummary.flexi40}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.im20"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">
																	{{objLoadingSummary.im20}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.im40"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">
																	{{objLoadingSummary.im40}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.oogslotLoss"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">
																	{{objLoadingSummary.oogslotLoss}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.correctionCost"
																	allow-numbers-with-decimal>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">-</span>
															</td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<select class="form-control input-sm"
																	data-ng-model="objLoadingSummary.costType"
																	style="width: 78px;">
																		<option value="FOC">FOC</option>
																		<option value="AGENT">AGENT</option>
																</select>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">-</span>
															</td>

															<td class="padding-top-10 padding-left-10">{{
																objLoadingSummary.m20 * 1 + objLoadingSummary.d20 * 1 +
																objLoadingSummary.r20 * 1 + objLoadingSummary.oog20 * 1
																+ objLoadingSummary.rI20 * 1 + objLoadingSummary.flexi20
																* 1 + objLoadingSummary.im20 * 1 +
																objLoadingSummary.oogslotLoss * 1 }}</td>
															<td class="padding-top-10 padding-left-10">{{
																objLoadingSummary.m40 * 1 + objLoadingSummary.m45 * 1 +
																objLoadingSummary.d40 * 1 + objLoadingSummary.d45 * 1
																+objLoadingSummary.r40 * 1 +objLoadingSummary.oog40 * 1
																+ objLoadingSummary.rI40 * 1 + objLoadingSummary.flexi40
																* 1 + objLoadingSummary.im40 * 1 }}</td>
															<td class="padding-top-10 padding-left-10">{{
																(objLoadingSummary.m20 * 1 + objLoadingSummary.d20 * 1 +
																objLoadingSummary.r20 * 1 + objLoadingSummary.oog20 * 1
																+ objLoadingSummary.rI20 * 1 + objLoadingSummary.flexi20
																* 1 + objLoadingSummary.im20 * 1 +
																objLoadingSummary.oogslotLoss * 1 ) +
																(objLoadingSummary.m40 * 2 + objLoadingSummary.m45 * 2 +
																objLoadingSummary.d40 * 2 + objLoadingSummary.d45 * 2
																+objLoadingSummary.r40 * 2 +objLoadingSummary.oog40 * 2
																+ objLoadingSummary.rI40 * 2 + objLoadingSummary.flexi40
																* 2 + objLoadingSummary.im40 * 2)}}</td>
															<td class="padding-top-10 padding-left-10"><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.weight"
																	ng-pattern-restrict="^\d+(?:\.\d{0,3})?$">
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">
																	{{objLoadingSummary.weight}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.mH40"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">
																	{{objLoadingSummary.mH40}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.dh40"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">
																	{{objLoadingSummary.dh40}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.rH40"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">
																	{{objLoadingSummary.rH40}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.dI20"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">
																	{{objLoadingSummary.dI20}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.dI40"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">
																	{{objLoadingSummary.dI40}} </span></td>

															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.dI45"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">
																	{{objLoadingSummary.dI45}} </span></td>


															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.mI20"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">
																	{{objLoadingSummary.mI20}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'"><input
																	type="text" class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.mI40"
																	allow-only-numbers></span> <span
																class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">
																	{{objLoadingSummary.mI40}} </span></td>


															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.odo20"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">
																	{{objLoadingSummary.odo20}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'"><input
																	type="text" class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.odo40"
																	allow-only-numbers></span> <span
																class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">
																	{{objLoadingSummary.odo40}} </span></td>

															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<input type="text"
																	class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.oogi20"
																	allow-only-numbers>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">
																	{{objLoadingSummary.oogi20}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'"><input
																	type="text" class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.oogi40"
																	allow-only-numbers></span> <span
																class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">
																	{{objLoadingSummary.oogi40}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'"><input
																	type="text" class="form-control input-sm width_55"
																	data-ng-model="objLoadingSummary.woNumber"></span> <span
																class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">
																	{{objLoadingSummary.woNumber}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<selectivity list="objLoadingSummary.specialList"
																		property="objLoadingSummary.special" name="special"></selectivity>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">{{objLoadingSummary.special}}
															</span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<selectivity list="objLoadingSummary.billingTermsList"
																		property="objLoadingSummary.billingTerms"
																		name="billingTerms"></selectivity>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">{{objLoadingSummary.billingTerms}}
															</span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<selectivity list="objLoadingSummary.shipmentList"
																		property="objLoadingSummary.shipment" name="shipment"></selectivity>
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">
																	{{objLoadingSummary.shipment}} </span></td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<selectivity list="objLoadingSummary.payerList"
																		property="objLoadingSummary.invoiceTo"
																		name="invoiceTo"></selectivity>
															</span> <span class='padding-top-10 padding-left-10'
																data-ng-if="objLoadingSummary.reference !== 'C'">
																	{{objLoadingSummary.invoiceToName}} </span></td>
															<td>
																<!-- L1 (post-invoicing) partial-approve: Finance approver picks L2 dept here.
																     Editable on the L row of a status='W' + invoiced CA only;
																     read-only everywhere else (PA rows, single-level pre-invoicing rows, C detail rows). -->
																<span data-ng-if="objLoadingSummary.reference === 'L' && objLoadingSummary.status === 'W' && objLoadingSummary.correctionInv">
																	<selectivity list="approvalDepartmentList" id="apprDept{{trIndex}}"
																		property="objLoadingSummary.department" name="approvalDepartment"></selectivity>
																</span>
																<span class='padding-top-10 padding-left-10'
																	data-ng-if="!(objLoadingSummary.reference === 'L' && objLoadingSummary.status === 'W' && objLoadingSummary.correctionInv)">
																	{{ deptLabel(objLoadingSummary.department) }}
																</span>
															</td>
															<td><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	<input type="text" class="form-control input-sm"
																	style="width: 250px"
																	data-ng-model="objLoadingSummary.correctionremarks">
															</span> <span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">
																	- </span></td>
															<td class="w-s-no"><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																	{{objLoadingSummary.correctionReason}} </span> <span
																class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'">
																	- </span></td>
																	<td class="w-s-no"><span
																data-ng-if="objLoadingSummary.reference === 'C'">
																- </span> 
											<span class="padding-top-10 padding-left-10"
																data-ng-if="objLoadingSummary.reference !== 'C'" ng-repeat="(tIndex, files) in objLoadingSummary.filelist" id="tbExport{{trIndex}}">
																	<a id="tbnewExport{{tIndex}}" style="display: none" href="quotationfilePath/{{files.filepath}}/{{files.filename}}"
											                            download="{{files.filename}}"></a>{{tIndex+1}} ) 
											                        <a ng-click="downloadNewFile(tIndex,'quotationfilePath',files.filepath,files.filename)" style="color:green">{{files.filename}}</a>
											<br>  </span></td>
														</tr>
													</tbody>
												</table>

											</div>
										</div>
									</div>
								</div>


								<div class="form-actions">
									<div class="row">
										<div class="col-md-12"
											data-ng-if="loadingSummaryAdminValidate.isCorrectionAdvice">
											<button class="btn btn-success" type="button" ng-disabled="correctionReqButton"
												data-ng-click="loadcorrectionAdvice(loadingSummaryCorrection)">
												<i class="fa fa-save"></i> Correction Request
											</button>
											<button class="btn btn-danger"
												data-ng-click="cancelloadingsummary()" type="button">
												<i class="fa fa-close"></i> Back To List
											</button>
										</div>
										<div class="col-md-12"
											data-ng-if="loadingSummaryAdminValidate.isCorrectionApprove">
											<button class="btn btn-success" type="button"
												data-ng-disabled="!isPApprove"
												data-ng-click="loadPreCorrectionApprove(loadingSummaryCorrection)">
												<i class="fa fa-save"></i> Approve
											</button>
											<button class="btn btn-success" type="button"
												data-ng-disabled="!isFApprove"
												data-ng-click="loadcorrectionApprove(loadingSummaryCorrection)">
												<i class="fa fa-save"></i>Final Approve
											</button>
											<button class="btn btn-danger" type="button"
												data-ng-click="deletecorrectionApprove()">
												<i class="fa fa-save"></i> Reject
											</button>
											<button class="btn btn-danger"
												data-ng-click="cancelloadingsummary()" type="button">
												<i class="fa fa-close"></i> Back To List
											</button>
										</div>

									</div>
								</div>
							</form>
						</div>
					</article>
				</div>
			</section>
		</div>

	</div>
</div>

<script type="text/ng-template" id="file_upload">  
 
<div class="wrapper-md" style="background-color: khaki;">
  <div class="panel-body padding-0">
    <div class="row"><br>
	<div class="form-group">
		<label class="control-label col-md-6 col-lg-6" style="font-size: x-large;font-style: oblique;font-weight: bolder;font-family: cursive;">File Upload <span style="color: red;"></span></label>
			<div class="col-md-6" style="margin-top: 5%;margin-left: -49%;">
				<div class="input-group">
                     <input type="file" class="form-control btn-primary" name="excelfile" ng-model="excelfile" friendly-name="File Upload" form-name="loadingSummaryCorrectionForm"
						onchange="angular.element(this).scope().uploadFile(this)" />
                           <span class="input-group-btn ">
						<button class="btn btn-info input-sm" type="button" ng-click="adduploadfiles()" data-toggle="tooltip" title="Add File"> <i class="fa fa-plus"></i> </button>
							</span>
						</div>
					</div>
				</div>
				<div class="control-label col-md-6 col-lg-6" style="margin-left: 50%;margin-top: 2%;">
					<div class="" ng-repeat="(tIndex, filelist) in rowCollectionAdvice[loadingSummaryCorrection.ind].filelist">
				         <div ng-if="rowCollectionAdvice[$index].loadingId!=''">
																			{{tIndex+1}} ) <a style="color: green">{{filelist.filename}}</a>
								<button class="btn btn-default input-sm" type="button" ng-click="deleteuploadfiles(filelist.filename)" data-toggle="tooltip" title="Delete file">
									    <i class="fa fa-trash"></i>
								</button>
</div>
                    </div>
				</div>
	<div class="col-sm-12 col-md-12 col-lg-12">        
        <div class="form-actions m-b-none" style="backdrop-filter: contrast(0.5);"> 
            <span style="display: grid;">Note : Clicking on Remove will clears all the files that have added for this loading.</span>   
            <button class="btn btn-success" ng-click="addDialog()" style="margin-top: 1%;">ADD <i class="fa fa-add"></i></button>          
      		<button class="btn btn-danger" ng-click="closeDialog()" style="margin-top: 1%;">Remove</button>           
         </div>
    </div>
   </div>
  </div>
 </div>
  </script>