<style>
/* 7. ACTION BUTTONS (FIXES CENTERING) */
.form-actions-centered {
	margin-top: 30px !important;
	padding: 20px;
	text-align: center; /* Centers the buttons */
	width: 100%;
	display: block;
	clear: both;
}

.btn-action-large {
	padding: 10px 30px !important;
	font-size: 14px !important;
	border-radius: 4px !important;
	font-weight: bold;
	text-transform: uppercase;
	min-width: 120px; /* Ensures consistent width */
	transition: all 0.2s;
	display: inline-block; /* Allows text-align center to work */
	margin: 0 10px; /* Adds space between Update and Cancel */
}
/* 1. TABLE FOUNDATION (KEEP) */
.excel-header-table {
	border-collapse: collapse !important;
	border: 2px solid #000 !important;
	font-family: 'Segoe UI', Arial, sans-serif;
	font-size: 12px !important; /* Slightly larger for readability */
	width: max-content !important;
	/* ALLOWS TABLE TO EXPAND HORIZONTALLY */
	min-width: 100%;
}

.excel-header-table th {
	border: 1px solid #000 !important;
	color: #002060;
	padding: 6px 4px;
	text-align: center;
	vertical-align: middle;
	font-weight: bold;
	text-transform: uppercase;
}

/* 2. COLORS (KEEP) */
.bg-peach {
	background-color: #FDE9D9 !important;
}

.bg-green {
	background-color: #EBF1DE !important;
}

.bg-white {
	background-color: #FFFFFF !important;
}

/* 3. NEW EXPANDED WIDTHS (UPDATED) */
.col-vsl-voy {
	min-width: 130px !important;
}

.col-eta {
	min-width: 140px !important;
}

.col-port {
	min-width: 120px !important;
} /* POL, POD, FPOD */
.col-bsa-btl {
	min-width: 90px !important;
}

.col-customer-name {
	min-width: 320px !important;
} /* Extra wide for dropdown + buttons */
.col-cust-code {
	min-width: 110px !important;
}

.col-cargo-type {
	min-width: 140px !important;
}

.col-forecast {
	min-width: 85px !important;
} /* 20FT, 40FT, etc */
.col-remarks {
	min-width: 250px !important;
}

/* 4. DATA ROW & INPUT STYLING (KEEP & IMPROVED) */
.excel-header-table td {
	border: 1px solid #000 !important;
	padding: 2px 5px;
	height: 28px; /* Slightly taller for better visibility */
}

.cell-edit {
	width: 100%;
	border: none;
	background: transparent;
	text-align: center;
	outline: none;
	padding: 4px;
}

/* 5. BUTTON STYLES (KEEP) */
.btn-duplicate {
	padding: 0px 6px;
	font-size: 12px;
	color: green;
	cursor: pointer;
	border: 1px solid green;
	margin-right: 4px;
	font-weight: bold;
}

.btn-remove {
	padding: 0px 8px;
	font-size: 12px;
	color: #d9534f;
	cursor: pointer;
	border: 1px solid #d9534f;
	margin-right: 4px;
	font-weight: bold;
}

.btn-duplicate:hover {
	background: green;
	color: white;
}

.btn-remove:hover {
	background: #d9534f;
	color: white;
}

/* 6. TOTALS & OVERLAYS (KEEP) */
.row-subtotal {
	background-color: #EBF1DE !important;
	font-weight: bold;
}

.performance-grandtotal {
	background: linear-gradient(90deg, #03396c 0%, #00509e 100%) !important;
	color: #ffffff !important;
	font-weight: 700;
	border-top: 3px solid #ffcc00 !important;
}

.performance-grandtotal td {
	color: #ffffff !important;
}

.table-overlay {
	position: absolute;
	top: 0;
	left: 0;
	right: 0;
	bottom: 0;
	background: rgba(255, 255, 255, 0.7);
	z-index: 10;
	display: flex;
	justify-content: center;
	align-items: center;
}
</style>

<div class="wrapper-md">
	<div class="panel panel-default" style="border-radius: 0px;">
		<div class="panel-body">

			<div class="row row-margin-bottom"
				style="background: #f1f1f1; padding: 15px; margin-bottom: 20px; border: 1px solid #ccc;"
				ng-if="!isHyperlink">

				<!-- COUNTRY -->
				<div class="col-md-3">
					<label class="font-bold">COUNTRY</label>
					<selectivity list="countryList" property="filter.country"
						disabled="isEdit"> </selectivity>
				</div>

				<!-- POL -->
				<div class="col-md-3">
					<label class="font-bold">POL</label>

					<!-- ADD MODE -->
					<div ng-if="!isEdit">
						<select id="pol" multiple="multiple" class="form-control"
							ng-model="filter.pol"
							ng-options="p.id as p.text for p in portList">
						</select>
					</div>

					<!-- EDIT MODE -->
					<div ng-if="isEdit">
						<input type="text" class="form-control input-sm"
							ng-model="filter.pol" readonly style="background-color: #eee;">
					</div>
				</div>

				<!-- <div class="col-md-3">
					<label class="font-bold">VESSEL</label>

					ADD MODE: Show Dropdown
					<div ng-if="!isEdit">
						<select id="vessel_id" multiple="multiple" class="form-control"
							ng-model="filter.vesselCode"
							ng-options="option.id as option.text for option in vesselList"
							>
						</select>
					</div>

					EDIT MODE: Show Read-Only Text
					<div ng-if="isEdit">
						<input type="text" class="form-control input-sm"
							ng-model="filter.displayVessels" readonly
							style="background-color: #eee; cursor: not-allowed;"
							title="{{filter.displayVessels}}">
					</div>
				</div>

				VOYAGE
				<div class="col-md-3">
					<label class="font-bold">VOYAGE</label>

					ADD MODE: Show Dropdown
					<div ng-if="!isEdit">
						<select id="voyage" multiple="multiple" class="form-control"
							ng-model="filter.voyage"
							ng-options="option.vslVoy as option.vslVoy for option in voyageList"
							>
						</select>
					</div>

					EDIT MODE: Show Read-Only Text
					<div ng-if="isEdit">
						<input type="text" class="form-control input-sm"
							ng-model="filter.displayVoyages" readonly
							style="background-color: #eee; cursor: not-allowed;"
							title="{{filter.displayVoyages}}">
					</div>
				</div> -->

				<div class="col-md-3">
					<label class="font-bold">VESSEL</label>

					<!-- ADD MODE -->
					<div ng-if="!isEdit">
						<select id="vessel_id" class="form-control"
							ng-model="filter.vesselCode"
							ng-options="option.id as option.text for option in vesselList">

							<option value="">-- Select Vessel --</option>
						</select>
					</div>

					<!-- EDIT MODE -->
					<div ng-if="isEdit">
						<input type="text" class="form-control input-sm"
							ng-model="filter.displayVessels" readonly
							style="background-color: #eee; cursor: not-allowed;"
							title="{{filter.displayVessels}}">
					</div>
				</div>

				<!-- VOYAGE -->
				<div class="col-md-3">
					<label class="font-bold">VOYAGE</label>

					<!-- ADD MODE -->
					<div ng-if="!isEdit">
						<select id="voyage" class="form-control" ng-model="filter.voyage"
							ng-options="option.vslVoy as option.vslVoy for option in voyageList">

							<option value="">-- Select Voyage --</option>
						</select>
					</div>

					<!-- EDIT MODE -->
					<div ng-if="isEdit">
						<input type="text" class="form-control input-sm"
							ng-model="filter.displayVoyages" readonly
							style="background-color: #eee; cursor: not-allowed;"
							title="{{filter.displayVoyages}}">
					</div>
				</div>


			</div>

			<div class="table-responsive">

				<div class="table-overlay" ng-show="isTableLoading">
					<i class="fa fa-spinner fa-spin" style="margin-right: 8px;"></i>
				</div>
				<!-- <table class="table excel-header-table">
					<thead>
						<tr>
							<th rowspan="2" class="bg-peach">VSL/VOY</th>
							<th rowspan="2" class="bg-peach">ETA</th>
							<th rowspan="2" class="bg-peach">POL</th>
							<th rowspan="2" class="bg-green">POD</th>
							<th rowspan="2" class="bg-green">CUSTOMER NAME</th>
							<th rowspan="2" class="bg-green">CUSTOMER CODE</th>
							<th colspan="6" class="bg-white">FORECAST (TEU) @ 130% @
								14MT (TEU)</th>
						</tr>
						<tr>
							<th>20FT</th>
							<th>40FT</th>
							<th>20RF</th>
							<th>40RF</th>
							<th>TTL (TEUs)</th>
							<th>TTL (TONs)</th>
						</tr>
					</thead>

					<tbody>
						<tr ng-repeat="row in agentDataList track by row._rowKey">
							<td ng-if="row.showVsl && !row.isSubTotal" rowspan="{{row.vslRowspan}}" style="vertical-align: middle;">{{row.vslVoy}}</td>
					        <td ng-if="row.showVsl && !row.isSubTotal" rowspan="{{row.vslRowspan}}" style="vertical-align: middle;">{{row.eta}}</td>
					        <td ng-if="row.showVsl && !row.isSubTotal" rowspan="{{row.vslRowspan}}" style="vertical-align: middle;">{{row.pol}}</td>

							<td ng-if="!row.isSubTotal && row.showVsl"
								rowspan="{{row.vslRowspan}}" style="vertical-align: middle;">{{row.vslVoy}}</td>
							<td ng-if="!row.isSubTotal && row.showVsl"
								rowspan="{{row.vslRowspan}}" style="vertical-align: middle;">{{
								(row.eta.replace(' ', 'T')) | date:'dd-MM-yyyy HH:mm' }}</td>
							<td ng-if="!row.isSubTotal && row.showVsl"
								rowspan="{{row.vslRowspan}}" style="vertical-align: middle;"
								class="col-pol">{{row.pol}}</td>

							<td colspan="3" ng-if="row.isSubTotal"
								style="text-align: center; background-color: #EBF1DE;">Sub
								Total ({{row.vslVoy}} | {{row.pol}} | {{row.pod}})</td>

							<td ng-if="!row.isSubTotal" class="col-pol">
								<select
								ng-model="row.pod" class="form-control input-sm cell-edit"
								ng-options="p.id as p.text for p in getFilteredPods(row.vslVoy)"
								ng-model-options="{ debounce: 300 }"
								ng-change="!isHyperlink && processDataWithSubTotals()"
								ng-disabled="isHyperlink || row.isSubTotal">
							</select> <select ng-model="row.pod"
								class="form-control input-sm cell-edit"
								ng-options="p.id as p.text for p in getFilteredPods(row.vslVoy, row.pol)"
								ng-model-options="{ debounce: 300 }"
								ng-change="onPodChange(row)"
								ng-disabled="isHyperlink || row.isSubTotal || actionFlag === 'V'">
							</select>


							</td>
							<td ng-if="!row.isSubTotal">
								<div style="display: flex; align-items: center;">
									<span class="btn-duplicate" ng-click="addRow($index, row)"
										title="Add Row">+</span>
									<span class="btn-duplicate"
										ng-click="!isHyperlink && addRow($index, row)"
										ng-class="{'disabled': isHyperlink}"> + </span> <select
										ng-model="row.customer"
										class="form-control input-sm cell-edit"
										ng-options="cust.text as cust.text for cust in customerList"
										ng-readonly="row.isSubTotal || isHyperlink"
										ng-change="!isHyperlink && onCustomerChange(row)"
										ng-disabled="isHyperlink || row.isSubTotal">
										<option value="">Select Customer</option>
									</select>
								</div>
							</td>

							<td ng-if="!row.isSubTotal">
								<div style="display: flex; align-items: center;">
									REMOVE ROW BUTTON (-)
									<span class="btn-remove" ng-if="!isHyperlink && actionFlag !== 'V'"
										ng-click="!isHyperlink && removeRow(row)"
										ng-class="{'disabled': isHyperlink}" title="Remove Row">
										- </span>

									DUPLICATE ROW BUTTON (+)
									<span class="btn-duplicate" ng-if="!isHyperlink && actionFlag !== 'V'"
										ng-click="!isHyperlink && addRow($index, row)"
										ng-class="{'disabled': isHyperlink}" title="Add Row"> +
									</span> <select ng-model="row.customer"
										class="form-control input-sm cell-edit"
										ng-options="cust.text as cust.text for cust in customerList"
										ng-readonly="row.isSubTotal || isHyperlink"
										ng-change="!isHyperlink && onCustomerChange(row)"
										ng-disabled="isHyperlink || row.isSubTotal || actionFlag === 'V'">
										<option value="">Select Customer</option>
									</select>
								</div>
							</td>

							<td ng-if="!row.isSubTotal" class="col-cust-code">{{row.custCode}}</td>

							<td class="col-cust-code"><input type="number"
								ng-model="row.f20" class="cell-edit"
								ng-model-options="{ debounce: 300 }" ng-change="updateCalcs()"
								ng-readonly="row.isSubTotal || isHyperlink || actionFlag === 'V'"></td>
							<td class="col-cust-code"><input type="number"
								ng-model="row.f40" class="cell-edit"
								ng-model-options="{ debounce: 300 }" ng-change="updateCalcs()"
								ng-readonly="row.isSubTotal || isHyperlink || actionFlag === 'V'"></td>
							<td class="col-cust-code"><input type="number"
								ng-model="row.f20rf" class="cell-edit"
								ng-model-options="{ debounce: 300 }" ng-change="updateCalcs()"
								ng-readonly="row.isSubTotal || isHyperlink || actionFlag === 'V'"></td>
							<td class="col-cust-code"><input type="number"
								ng-model="row.f40rf" class="cell-edit"
								ng-model-options="{ debounce: 300 }" ng-change="updateCalcs()"
								ng-readonly="row.isSubTotal || isHyperlink || actionFlag === 'V'"></td>

							<td class="col-cust-code" style="font-weight: bold;">{{
								row.teus || 0 }}</td>
														<td style="font-weight: bold;">{{ row.tons || 0 }}</td>

							<td class="col-cust-code"><input type="number"
								ng-model="row.tons" class="cell-edit"
								ng-model-options="{ debounce: 300 }" ng-change="updateCalcs()"
								ng-readonly="row.isSubTotal || isHyperlink || actionFlag === 'V'"></td>
						</tr>
					</tbody>

					<tfoot>
						<tr class="row-grandtotal">
							<td colspan="6" style="text-align: center;">GRAND TOTAL</td>
							<td style="text-align: center;">{{grandTotal.f20}}</td>
							<td style="text-align: center;">{{grandTotal.f40}}</td>
							<td style="text-align: center;">{{grandTotal.f20rf}}</td>
							<td style="text-align: center;">{{grandTotal.f40rf}}</td>
							<td style="text-align: center;">{{grandTotal.teus}}</td>
							<td style="text-align: center;">{{grandTotal.tons}}</td>
						</tr>
					</tfoot>
				</table> -->

				<table class="table excel-header-table">
					<thead>
						<tr>
							<th rowspan="2" class="bg-peach col-vsl-voy">VSL/VOY</th>
							<th rowspan="2" class="bg-peach col-eta">ETA</th>
							<th rowspan="2" class="bg-peach col-port">POL</th>
							<th colspan="2" class="bg-peach">TRADE SERVICE BSA</th>
							<th colspan="2" class="bg-peach">ACTUAL BTL</th>
							<th rowspan="2" class="bg-green col-port">POD</th>
							<th rowspan="2" class="bg-green col-port">FPOD</th>
							<th rowspan="2" class="bg-green col-customer-name">CUSTOMER
								NAME</th>
							<th rowspan="2" class="bg-green col-cust-code">CUSTOMER CODE</th>
							<th rowspan="2" class="bg-green col-cargo-type">CARGO TYPE</th>
							<th colspan="6" class="bg-white">FORECAST</th>
							<th rowspan="2" class="bg-white col-remarks">REMARKS</th>
						</tr>
						<tr>
							<th class="col-bsa-btl">TEUs</th>
							<th class="col-bsa-btl">TONs</th>
							<th class="col-bsa-btl">TEUs</th>
							<th class="col-bsa-btl">TONs</th>
							<th class="col-forecast">20FT</th>
							<th class="col-forecast">40FT</th>
							<th class="col-forecast">20RF</th>
							<th class="col-forecast">40RF</th>
							<th class="col-forecast">TTL (TEUs)</th>
							<th class="col-forecast">TTL (TONs)</th>
						</tr>
					</thead>

					<tbody>
						<tr ng-repeat="row in agentDataList track by row._rowKey">

							<!-- 1. VSL/VOY (Grouped) -->
							<td ng-if="!row.isSubTotal && row.showVsl"
								rowspan="{{row.vslRowspan}}" class="col-vsl-voy"
								style="vertical-align: middle;">{{row.vslVoy}}</td>

							<!-- 2. ETA (Grouped) -->
							<td ng-if="!row.isSubTotal && row.showVsl"
								rowspan="{{row.vslRowspan}}" class="col-eta"
								style="vertical-align: middle;">{{ (row.eta.replace(' ',
								'T')) | date:'dd-MM-yyyy HH:mm' }}</td>

							<!-- 3. POL (Grouped) -->
							<td ng-if="!row.isSubTotal && row.showVsl"
								rowspan="{{row.vslRowspan}}" class="col-port"
								style="vertical-align: middle;">{{row.pol}}</td>

							<!-- 4 & 5. TRADE SERVICE BSA (Grouped) -->
							<td ng-if="!row.isSubTotal && row.showVsl"
								rowspan="{{row.vslRowspan}}" class="col-bsa-btl"
								style="vertical-align: middle; background-color: #eee;"
								title="Entered in Performance Tracker">{{ row.bsa || 0 }}</td>
							<td ng-if="!row.isSubTotal && row.showVsl"
								rowspan="{{row.vslRowspan}}" class="col-bsa-btl"
								style="vertical-align: middle; background-color: #eee;"
								title="Entered in Performance Tracker">{{ row.tonnage || 0
								}}</td>

							<!-- 6 & 7. ACTUAL BTL (Grouped & Editable) -->
							<td ng-if="!row.isSubTotal && row.showVsl"
								rowspan="{{row.vslRowspan}}" class="col-bsa-btl"
								style="vertical-align: middle;"><input type="number"
								ng-model="row.btlTeu" class="cell-edit"
								ng-model-options="{ debounce: 300 }"
								ng-change="onBtlChange(row)"
								ng-readonly="isHyperlink || actionFlag === 'V'"></td>
							<td ng-if="!row.isSubTotal && row.showVsl"
								rowspan="{{row.vslRowspan}}" class="col-bsa-btl"
								style="vertical-align: middle;"><input type="number"
								ng-model="row.btlTonnage" class="cell-edit"
								ng-model-options="{ debounce: 300 }"
								ng-change="onBtlChange(row)"
								ng-readonly="isHyperlink || actionFlag === 'V'"></td>

							<!-- SUB-TOTAL ROW LABEL (Spans POD to Cargo Type) -->
							<td colspan="5" ng-if="row.isSubTotal"
								style="text-align: center; background-color: #EBF1DE; font-weight: bold;">
								Sub Total ({{row.vslVoy}} | {{row.pol}} | {{row.pod}})</td>

							<!-- 8. POD -->
							<td ng-if="!row.isSubTotal" class="col-port"><select
								ng-model="row.pod" class="form-control input-sm cell-edit"
								ng-options="p.id as p.text for p in getFilteredPods(row.vslVoy, row.pol)"
								ng-model-options="{ debounce: 300 }"
								ng-change="onPodChange(row)"
								ng-disabled="isHyperlink || row.isSubTotal || actionFlag === 'V'">
							</select></td>

							<!-- 9. FPOD -->
							<td ng-if="!row.isSubTotal" class="col-port"><select
								ng-model="row.fpod" class="form-control input-sm cell-edit"
								ng-options="f.id as f.text for f in fpodList"
								ng-disabled="row.isSubTotal || isHyperlink || actionFlag === 'V'">
							</select></td>

							<!-- 10. CUSTOMER NAME (With Action Buttons) -->
							<td ng-if="!row.isSubTotal" class="col-customer-name">
								<div style="display: flex; align-items: center;">
									<span class="btn-remove"
										ng-if="!isHyperlink && actionFlag !== 'V'"
										ng-click="!isHyperlink && removeRow(row)"
										ng-class="{'disabled': isHyperlink}" title="Remove Row">
										- </span> <span class="btn-duplicate"
										ng-if="!isHyperlink && actionFlag !== 'V'"
										ng-click="!isHyperlink && addRow($index, row)"
										ng-class="{'disabled': isHyperlink}" title="Add Row"> +
									</span> <select ng-model="row.customer"
										class="form-control input-sm cell-edit"
										ng-options="cust.text as cust.text for cust in customerList"
										ng-readonly="row.isSubTotal || isHyperlink"
										ng-change="!isHyperlink && onCustomerChange(row)"
										ng-disabled="isHyperlink || row.isSubTotal || actionFlag === 'V'">
										<option value="">Select Customer</option>
									</select>
								</div>
							</td>

							<!-- 11. CUSTOMER CODE -->
							<td ng-if="!row.isSubTotal" class="col-cust-code">{{row.custCode}}</td>

							<!-- 12. CARGO TYPE -->
							<td ng-if="!row.isSubTotal" class="col-cargo-type"><select
								ng-model="row.cargoType" class="form-control input-sm cell-edit"
								ng-options="cargo.text as cargo.text for cargo in cargoTypeList"
								ng-disabled="row.isSubTotal || isHyperlink || actionFlag === 'V'">
									<option value="">Select</option>
							</select></td>

							<!-- 13-16. FORECAST INPUTS (20FT, 40FT, 20RF, 40RF) -->
							<td class="col-forecast"><input type="number"
								ng-model="row.f20" class="cell-edit"
								ng-model-options="{ debounce: 300 }" ng-change="updateCalcs()"
								ng-readonly="row.isSubTotal || isHyperlink || actionFlag === 'V'">
							</td>
							<td class="col-forecast"><input type="number"
								ng-model="row.f40" class="cell-edit"
								ng-model-options="{ debounce: 300 }" ng-change="updateCalcs()"
								ng-readonly="row.isSubTotal || isHyperlink || actionFlag === 'V'">
							</td>
							<td class="col-forecast"><input type="number"
								ng-model="row.f20rf" class="cell-edit"
								ng-model-options="{ debounce: 300 }" ng-change="updateCalcs()"
								ng-readonly="row.isSubTotal || isHyperlink || actionFlag === 'V'">
							</td>
							<td class="col-forecast"><input type="number"
								ng-model="row.f40rf" class="cell-edit"
								ng-model-options="{ debounce: 300 }" ng-change="updateCalcs()"
								ng-readonly="row.isSubTotal || isHyperlink || actionFlag === 'V'">
							</td>

							<!-- 17. TTL TEUS (Calculated) -->
							<td class="col-forecast" style="font-weight: bold;">{{
								row.teus || 0 }}</td>

							<!-- 18. TTL TONS -->
							<td class="col-forecast"><input type="number"
								ng-model="row.tons" class="cell-edit"
								ng-model-options="{ debounce: 300 }" ng-change="updateCalcs()"
								ng-readonly="row.isSubTotal || isHyperlink || actionFlag === 'V'">
							</td>

							<!-- 19. REMARKS -->
							<td ng-if="!row.isSubTotal" class="col-remarks"><input
								type="text" ng-model="row.remarks" class="cell-edit"
								style="text-align: left;"
								ng-readonly="row.isSubTotal || isHyperlink || actionFlag === 'V'">
							</td>

							<!-- Empty cell for Remarks column on Subtotal row -->
							<td ng-if="row.isSubTotal" class="col-remarks"
								style="background-color: #EBF1DE;"></td>
						</tr>
					</tbody>

					<tfoot>
						<tr class="row-grandtotal performance-grandtotal">
							<!-- GRAND TOTAL spans the first 12 columns (VSL, ETA, POL, BSA TEUs, BSA TONs,
							     BTL TEUs, BTL TONs, POD, FPOD, CUST NAME, CUST CODE, CARGO TYPE).
							     BSA and BTL are per (voyage, POL) values, not per-row quantities, so they
							     are deliberately absorbed by the label rather than summed. -->
							<td colspan="12" class="grand-total-label">GRAND TOTAL</td>
							<td style="text-align: center;">{{grandTotal.f20}}</td>
							<td style="text-align: center;">{{grandTotal.f40}}</td>
							<td style="text-align: center;">{{grandTotal.f20rf}}</td>
							<td style="text-align: center;">{{grandTotal.f40rf}}</td>
							<td style="text-align: center;">{{grandTotal.teus}}</td>
							<td style="text-align: center;">{{grandTotal.tons}}</td>
							<td></td>
							<!-- Empty space for the Remarks column -->
						</tr>
					</tfoot>
				</table>

			</div>
			<div class="form-actions-centered">
				<button type="button" class="btn btn-primary btn-action-large"
					ng-if="actionFlag !== 'E' && actionFlag !== 'V' && !isHyperlink"
					ng-click="savePerformanceData()"
					ng-disabled="!filter.country || rawList.length === 0">
					<i class="fa fa-save"></i> Save
				</button>

				<button type="button" class="btn btn-success btn-action-large"
					ng-if="actionFlag === 'E' && actionFlag !== 'V'"
					ng-click="savePerformanceData()"
					ng-disabled="!filter.country || rawList.length === 0">
					<i class="fa fa-save"></i> Update
				</button>
				
				<button type="button" class="btn btn-info btn-action-large"
					ng-if="actionFlag === 'E' && actionFlag !== 'V'"
			        ng-click="exportExcel()"
			        ng-disabled="agentDataList.length === 0">
			        <i class="fa fa-file-excel-o"></i> Export Excel
			    </button>

				<button type="button" class="btn btn-danger btn-action-large"
					ng-if="!isHyperlink" ng-click="cancel()" style="margin-left: 20px;">
					<i class="fa fa-times"></i> Cancel
				</button>
				<!-- <button type="button" class="btn btn-warning btn-action-large"
					ng-if="isHyperlink" ng-click="backToPerformanceTracker()"
					style="margin-left: 20px;">
					<i class="fa fa-arrow-left"></i> Back
				</button> -->
			</div>
		</div>
	</div>
</div>