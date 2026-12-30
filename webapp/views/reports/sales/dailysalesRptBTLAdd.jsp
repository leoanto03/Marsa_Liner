<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style>
.custom-grid th {
	background-color: #0f4c5c !important;
	color: white !important;
	vertical-align: middle !important;
	text-align: center;
	border: 1px solid #ccc;
	white-space: nowrap;
	padding: 6px;
}

/* ADD THIS TO YOUR STYLE BLOCK */
.custom-grid .pol-subtotal-row td {
	background-color: #ffe0b2 !important;
	font-weight: bold !important;
	border-top: 2px solid #0f4c5c !important;
	border-bottom: 3px solid #0f4c5c !important;
}

.custom-grid .grand-total-row {
	background: linear-gradient(90deg, #0f4c5c 0%, #33435a 100%) !important;
	color: #ffffff !important;
	font-weight: 700 !important;
	border-top: 2px solid #f2c9ab !important;
	border-bottom: 3px solid #f2c9ab !important;
}

.custom-grid .grand-total-row td {
	padding: 10px 8px !important;
	vertical-align: middle !important;
	border-color: #0f4c5c !important;
	color: #ffffff !important;
	background-color: transparent !important;
}

.custom-grid .grand-total-row td.grand-total-label {
	text-align: right !important;
	font-size: 14px !important;
	padding-right: 18px !important;
	text-transform: uppercase;
	letter-spacing: 0.02em;
}

.custom-grid .grand-total-row td:not(.grand-total-label) {
	text-align: right !important;
}

.custom-grid td {
	vertical-align: middle !important;
	text-align: center;
	border: 1px solid #ccc;
	white-space: nowrap;
	padding: 0 !important;
}

.custom-grid .sub-header-orange {
	background-color: #f2c9ab !important;
	color: black !important;
	font-weight: bold;
}

.custom-grid .calc-cell {
	background-color: #fcf4ed !important;
	font-weight: bold;
}

.negative-value {
	color: #dc3545 !important;
	font-weight: bold !important;
}

.view-cell:hover {
	background-color: #e3f2fd;
}

.read-only-block {
	pointer-events: none;
}
.data-restriction-banner {
    background-color: #fff9db;
    border: 1px solid #ffec99;
    border-left: 5px solid #fcc419;
    padding: 12px 20px;
    margin-bottom: 20px;
    font-size: 13px;
    color: #f70646;
    display: flex;
    align-items: center;
    border-radius: 4px;
}
.data-restriction-banner i {
    margin-right: 12px;
    font-size: 18px;
}
</style>

<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Sales</a></li>
				<li><a>Reports</a></li>
				<li><a>Performance Tracker Report</a></li>
			</ol>
		</div>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" name="bookingRequestForm"
				ng-submit="saveVoyage();" novalidate>

				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4"
						ng-class="{'read-only-block': isEdit}">
						<div class="form-group">
							<label class="col-md-3 control-label vessel-text">Service</label>
							<div class="col-md-6">
								<selectivity list="serviceList"
									property="vesselHeader.serviceCode" id="service_id"></selectivity>
							</div>
						</div>
					</div>

					<div class="col-sm-12 col-md-4 col-lg-4"
						ng-class="{'read-only-block': isEdit}">
						<div class="form-group">
							<label class="col-md-3 control-label vessel-text">Vessel</label>
							<div class="col-md-6">
								<selectivity list="vesselList"
									property="vesselHeader.vesselCode" id="vessel_id"></selectivity>
							</div>
						</div>
					</div>

					<div class="col-sm-12 col-md-4 col-lg-4"
						ng-class="{'read-only-block': isEdit}">
						<div class="form-group">
							<label class="col-md-3 control-label vessel-text">Voyage</label>
							<div class="col-md-6">
								<select id="voyage" multiple="multiple" name="voyage"
									ng-model="vesselHeader.voyage"
									ng-options="option.voyage as option.voyage for option in voyageList"
									data-dropdownmultiselect></select>
							</div>
						</div>
					</div>
				</div>

				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="table-responsive"
							style="max-height: 600px; overflow: auto;">
							<table class="table table-bordered table-hover custom-grid"
								style="font-size: 11px; margin-bottom: 0;">
								<thead style="position: sticky; top: 0; z-index: 10;">

									<tr>
										<th rowspan="3">VESSEL NAME - VOYAGE</th>
										<th colspan="2">TRADE<br>SERVICE BSA
										</th>
										<!--  <th colspan="4">SYSTEM CAPTURE</th> -->
										<th rowspan="2">ETA</th>
										<th rowspan="2">POL</th>
										<th colspan="2">ACTUAL BTL</th>
										<th rowspan="3">POD</th>
										<th rowspan="3">FPOD</th>
										<th colspan="6">FORECAST (TEU) @ 130% @ 14MT</th>
										<th colspan="6">BOOKING (TEU) @ 110% @ 14MT</th>
										<th colspan="6">LOAD (ACTUALS)</th>
										<th colspan="3">VARIANCE</th>
										<th colspan="2">Filling Factor %</th>
										<th rowspan="3">SALES REMARKS</th>
									</tr>
									<tr>
										<th rowspan="2">TEUs</th>
										<th rowspan="2">TONs</th>
										<th>TEUs</th>
										<th>TONs</th>
										<!--         <th rowspan="2">ETA</th>
                                        <th rowspan="2">POL</th>
                                        <th colspan="2">ACTUAL BTL</th> -->

										<th rowspan="2">20FT</th>
										<th rowspan="2">40FT</th>
										<th rowspan="2">20RF</th>
										<th rowspan="2">40RF</th>
										<th class="sub-header-orange" rowspan="2">TTL<br>(TEUs)
										</th>
										<th class="sub-header-orange" rowspan="2">TTL<br>(TONs)
										</th>
										<th rowspan="2">20FT</th>
										<th rowspan="2">40FT</th>
										<th rowspan="2">20RF</th>
										<th rowspan="2">40RF</th>
										<th class="sub-header-orange" rowspan="2">TTL<br>(TEUs)
										</th>
										<th class="sub-header-orange" rowspan="2">TTL<br>(TONs)
										</th>
										<th rowspan="2">20FT</th>
										<th rowspan="2">40FT</th>
										<th rowspan="2">20RF</th>
										<th rowspan="2">40RF</th>
										<th class="sub-header-orange" rowspan="2">TTL<br>(TEUs)
										</th>
										<th class="sub-header-orange" rowspan="2">LDG<br>(TONS)
										</th>

										<th rowspan="2">BTL<br>vs FORE
										</th>
										<th rowspan="2">S.FCT<br>vs BKG
										</th>
										<th rowspan="2">BKG<br>vs ACT LD
										</th>

										<th rowspan="2">TEU</th>
										<th rowspan="2">TONS</th>
									</tr>
									<!--   <tr>
                                        <th>TEUs</th><th>TONs</th>
                                    </tr> -->
								</thead>


								<tbody>
									<tr ng-repeat-start="row in handsonData track by $index">

										<td ng-if="row.showVessel" rowspan="{{row.vesselSpan}}"
											style="background-color: #f9f9f9; font-weight: bold;">
											{{ row.voyageId || row.voyageNo }}</td>

										<td ng-if="row.showEta" rowspan="{{row.etaSpan}}"
											editable-grid-cell is-read-only="isView" cell-value="row.bsa"
											row-context="row" calculate-fn="processRowSpans()"></td>
										<td ng-if="row.showEta" rowspan="{{row.etaSpan}}"
											editable-grid-cell is-read-only="isView"
											cell-value="row.tonnage" row-context="row"
											calculate-fn="processRowSpans()"></td>
										<td ng-if="row.showEta" rowspan="{{row.etaSpan}}">{{
											(row.eta.replace(' ', 'T')) | date:'dd-MM-yyyy HH:mm' }}</td>
										<td ng-if="row.showEta" rowspan="{{row.etaSpan}}">{{
											row.pol }}</td>
										<td ng-if="row.showEta" rowspan="{{row.etaSpan}}"
											editable-grid-cell is-read-only="isView"
											cell-value="row.btlTeu" row-context="row"
											calculate-fn="processRowSpans()"></td>
										<td ng-if="row.showEta" rowspan="{{row.etaSpan}}"
											editable-grid-cell is-read-only="isView"
											cell-value="row.btlTonnage" row-context="row"
											calculate-fn="processRowSpans()"></td>

										<td style="font-weight: bold; background-color: #fafafa;">{{
											row.destination }}</td>
											<td style="font-weight: bold; background-color: #fafafa;">{{ row.fpod }}</td>

										<!--                                         <td editable-grid-cell is-read-only="isView" cell-value="row.projection_20ft" row-context="row" calculate-fn="processRowSpans()"></td>
                                        <td editable-grid-cell is-read-only="isView" cell-value="row.projection_40ft" row-context="row" calculate-fn="processRowSpans()"></td>
                                        <td editable-grid-cell is-read-only="isView" cell-value="row.projection_20rf" row-context="row" calculate-fn="processRowSpans()"></td>
                                        <td editable-grid-cell is-read-only="isView" cell-value="row.projection_40rf" row-context="row" calculate-fn="processRowSpans()"></td> -->
										<td editable-grid-cell is-read-only="isView" is-link="true"
											on-link-click="goToAgentForecast(row)"
											cell-value="row.projection_20ft" row-context="row"
											calculate-fn="processRowSpans()"></td>
										<td editable-grid-cell is-read-only="isView" is-link="true"
											on-link-click="goToAgentForecast(row)"
											cell-value="row.projection_40ft" row-context="row"
											calculate-fn="processRowSpans()"></td>
										<td editable-grid-cell is-read-only="isView" is-link="true"
											on-link-click="goToAgentForecast(row)"
											cell-value="row.projection_20rf" row-context="row"
											calculate-fn="processRowSpans()"></td>
										<td editable-grid-cell is-read-only="isView" is-link="true"
											on-link-click="goToAgentForecast(row)"
											cell-value="row.projection_40rf" row-context="row"
											calculate-fn="processRowSpans()"></td>
										<!--  <td class="calc-cell"><a href="" ng-click="goToAgentForecast(row)">{{ row.projection_teus }}</a></td> -->
										<td class="calc-cell" ng-click="goToAgentForecast(row)"
											style="cursor: pointer; color: #0056b3; text-decoration: underline;">{{
											row.projection_teus }}</td>
										<td editable-grid-cell is-read-only="tonns" is-link="true"
											on-link-click="goToAgentForecast(row)"
											cell-value="row.projectionTonnage" row-context="row"
											calculate-fn="processRowSpans()"></td>

										<td editable-grid-cell is-read-only="isView" is-link="true"
											on-link-click="goToBookingDetails(row)"
											cell-value="row.booking_20ft" row-context="row"
											calculate-fn="processRowSpans()"></td>
										<td editable-grid-cell is-read-only="isView" is-link="true"
											on-link-click="goToBookingDetails(row)"
											cell-value="row.booking_40ft" row-context="row"
											calculate-fn="processRowSpans()"></td>
										<td editable-grid-cell is-read-only="isView" is-link="true"
											on-link-click="goToBookingDetails(row)"
											cell-value="row.booking_20rf" row-context="row"
											calculate-fn="processRowSpans()"></td>
										<td editable-grid-cell is-read-only="isView" is-link="true"
											on-link-click="goToBookingDetails(row)"
											cell-value="row.booking_40rf" row-context="row"
											calculate-fn="processRowSpans()"></td>
										<td  ng-click="goToBookingDetails(row)"
											style="cursor: pointer; color: #0056b3; text-decoration: underline;"class="calc-cell">{{ row.booking_teus
											}}</td>
										<td editable-grid-cell is-read-only="tonns"  is-link="true" on-link-click="goToBookingDetails(row)" 
											cell-value="row.bookingTonnage" row-context="row"
											calculate-fn="processRowSpans()"></td>

										<td editable-grid-cell is-read-only="tonns" is-link="true"
											on-link-click="goToLoadingDetails(row)"
											cell-value="row.loading_20ft" row-context="row"
											calculate-fn="processRowSpans()"></td>
										<td editable-grid-cell is-read-only="tonns" is-link="true"
											on-link-click="goToLoadingDetails(row)"
											cell-value="row.loading_40ft" row-context="row"
											calculate-fn="processRowSpans()"></td>
										<td editable-grid-cell is-read-only="tonns" is-link="true"
											on-link-click="goToLoadingDetails(row)"
											cell-value="row.loading_20rf" row-context="row"
											calculate-fn="processRowSpans()"></td>
										<td editable-grid-cell is-read-only="tonns" is-link="true"
											on-link-click="goToLoadingDetails(row)"
											cell-value="row.loading_40rf" row-context="row"
											calculate-fn="processRowSpans()"></td>
										<td  ng-click="goToLoadingDetails(row)"
											style="cursor: pointer; color: #0056b3; text-decoration: underline;" class="calc-cell">{{ row.loading_teus }}</td>
										<td editable-grid-cell is-read-only="tonns"  is-link="true"
											on-link-click="goToLoadingDetails(row)"
											cell-value="row.loadingTonnage" row-context="row"
											calculate-fn="processRowSpans()"></td>

										<td ng-if="row.showEta" rowspan="{{row.etaSpan}}"
											class="calc-cell">{{ row.btlVsFore }}%</td>
										<td ng-if="row.showEta" rowspan="{{row.etaSpan}}"
											ng-class="{'negative-value': row.bsaBookingVariance < 0}"
											class="calc-cell">{{ row.bsaBookingVariance }}</td>
										<td ng-if="row.showEta" rowspan="{{row.etaSpan}}"
											ng-class="{'negative-value': row.bsaLoadingVariance < 0}"
											class="calc-cell">{{ row.bsaLoadingVariance }}</td>

										<td ng-if="row.showEta" rowspan="{{row.etaSpan}}"
											class="calc-cell">{{ row.ff_teus_pct }}%</td>
										<td ng-if="row.showEta" rowspan="{{row.etaSpan}}"
											class="calc-cell">{{ row.ff_tons_pct }}%</td>

										<td editable-grid-cell is-read-only="isView" is-text="true"
											cell-value="row.sales_remarks" row-context="row"></td>
									</tr>

									<%-- <tr ng-repeat-end ng-if="row.isLastInVessel"
										style="background-color: #ffe0b2; font-weight: bold;">
										<td colspan="8"
											style="text-align: right; padding-right: 15px !important;">Sub
											Total ({{ row.voyageId || row.voyageNo }})</td>

										<td class="calc-cell">{{ row.vesselSubTotal.f_20 }}</td>
										<td class="calc-cell">{{ row.vesselSubTotal.f_40 }}</td>
										<td class="calc-cell">{{ row.vesselSubTotal.f_20rf }}</td>
										<td class="calc-cell">{{ row.vesselSubTotal.f_r40 }}</td>
										<td class="calc-cell">{{ row.vesselSubTotal.f_teu }}</td>
										<td class="calc-cell">{{ row.vesselSubTotal.f_ton }}</td>

										<td class="calc-cell">{{ row.vesselSubTotal.b_20 }}</td>
										<td class="calc-cell">{{ row.vesselSubTotal.b_40 }}</td>
										<td class="calc-cell">{{ row.vesselSubTotal.b_20rf }}</td>
										<td class="calc-cell">{{ row.vesselSubTotal.b_r40 }}</td>
										<td class="calc-cell">{{ row.vesselSubTotal.b_teu }}</td>
										<td class="calc-cell">{{ row.vesselSubTotal.b_ton }}</td>

										<td class="calc-cell">{{ row.vesselSubTotal.l_20 }}</td>
										<td class="calc-cell">{{ row.vesselSubTotal.l_40 }}</td>
										<td class="calc-cell">{{ row.vesselSubTotal.l_20rf }}</td>
										<td class="calc-cell">{{ row.vesselSubTotal.l_r40 }}</td>
										<td class="calc-cell">{{ row.vesselSubTotal.l_teu }}</td>
										<td class="calc-cell">{{ row.vesselSubTotal.l_ton }}</td>

										<td class="calc-cell">{{ row.vesselSubTotal.btlVsFore }}%</td>
										<td ng-class="{'negative-value': row.vesselSubTotal.v1 < 0}">{{
											row.vesselSubTotal.v1 }}</td>
										<td ng-class="{'negative-value': row.vesselSubTotal.v2 < 0}">{{
											row.vesselSubTotal.v2 }}</td>

										<td class="calc-cell"></td>
										<td class="calc-cell"></td>

										<td></td>
									</tr> --%>

									<!-- REPLACE YOUR EXISTING ng-repeat-end ROW WITH THIS -->
									<tr ng-repeat-end ng-if="row.isLastInPol"
										class="pol-subtotal-row">
										<td colspan="9"
											style="text-align: right; padding-right: 15px !important;">
											Sub Total ({{row.pol }})</td>

										<td class="calc-cell">{{ row.polSubTotal.f_20 }}</td>
										<td class="calc-cell">{{ row.polSubTotal.f_40 }}</td>
										<td class="calc-cell">{{ row.polSubTotal.f_20rf }}</td>
										<td class="calc-cell">{{ row.polSubTotal.f_r40 }}</td>
										<td class="calc-cell">{{ row.polSubTotal.f_teu }}</td>
										<td class="calc-cell">{{ row.polSubTotal.f_ton | number:2 }}</td>

										<td class="calc-cell">{{ row.polSubTotal.b_20 }}</td>
										<td class="calc-cell">{{ row.polSubTotal.b_40 }}</td>
										<td class="calc-cell">{{ row.polSubTotal.b_20rf }}</td>
										<td class="calc-cell">{{ row.polSubTotal.b_r40 }}</td>
										<td class="calc-cell">{{ row.polSubTotal.b_teu }}</td>
										<td class="calc-cell">{{ row.polSubTotal.b_ton | number:2 }}</td>

										<td class="calc-cell">{{ row.polSubTotal.l_20 }}</td>
										<td class="calc-cell">{{ row.polSubTotal.l_40 }}</td>
										<td class="calc-cell">{{ row.polSubTotal.l_20rf }}</td>
										<td class="calc-cell">{{ row.polSubTotal.l_r40 }}</td>
										<td class="calc-cell">{{ row.polSubTotal.l_teu }}</td>
										<td class="calc-cell">{{ row.polSubTotal.l_ton | number:2 }}</td>

										<td class="calc-cell">{{ row.polSubTotal.btlVsFore }}%</td>
										<td ng-class="{'negative-value': row.polSubTotal.v1 < 0}">{{
											row.polSubTotal.v1 }}</td>
										<td ng-class="{'negative-value': row.polSubTotal.v2 < 0}">{{
											row.polSubTotal.v2 }}</td>

										<td class="calc-cell"></td>
										<td class="calc-cell"></td>
										<td></td>
									</tr>

								</tbody>

								<!-- ADD THIS EXACTLY BEFORE </tbody> -->
								<tr ng-if="handsonData.length > 0" class="grand-total-row">
						<td colspan="9" class="grand-total-label">GRAND TOTAL</td>
									<td>{{ grandTotal.f_20 }}</td>
									<td>{{ grandTotal.f_40 }}</td>
									<td>{{ grandTotal.f_20rf }}</td>
									<td>{{ grandTotal.f_r40 }}</td>
									<td class="highlight-text">{{ grandTotal.f_teu }}</td>
									<td class="highlight-text">{{ grandTotal.f_ton | number:3 }}</td>

									<td>{{ grandTotal.b_20 }}</td>
									<td>{{ grandTotal.b_40 }}</td>
									<td>{{ grandTotal.b_20rf }}</td>
									<td>{{ grandTotal.b_r40 }}</td>
									<td class="highlight-text">{{ grandTotal.b_teu }}</td>
									<td class="highlight-text">{{ grandTotal.b_ton | number:3 }}</td>

									<td>{{ grandTotal.l_20 }}</td>
									<td>{{ grandTotal.l_40 }}</td>
									<td>{{ grandTotal.l_20rf }}</td>
									<td>{{ grandTotal.l_r40 }}</td>
									<td class="highlight-text">{{ grandTotal.l_teu }}</td>
									<td class="highlight-text">{{ grandTotal.l_ton | number:3 }}</td>

									<td>{{ grandTotal.btlVsFore }}%</td>
									<td ng-class="{'negative-value': grandTotal.v1 < 0}">{{
										grandTotal.v1 }}</td>
									<td ng-class="{'negative-value': grandTotal.v2 < 0}">{{
										grandTotal.v2 }}</td>

									<td></td>
									<td></td>
									<td></td>
								</tr>

							</table>
						</div>
						<div class="data-restriction-banner">
							<i class="fa fa-exclamation-circle"></i> <span> <strong>Note:</strong> This Performance Tracker Report is restricted to <strong>D20,
									D40, R20, and R40</strong> container types only. All other equipment
								types are excluded from Agent Forecast, Booking, and Loading Details.
							</span>
						</div>
					</div>
				</div>

				<div class="form-actions" style="margin-top: 15px;">
					<button class="btn btn-success" id="save" type="submit">
						<i class="fa fa-save"></i> Save / Update
					</button>
					
					<button class="btn btn-primary" type="button" ng-if="actionFlag ==='E' " ng-click="exportExcel();">
				        <i class="fa fa-file-excel-o"></i> Export Excel
				    </button>
					
					<button class="btn btn-danger" type="button" ng-click="cancel();">
						<i class="fa fa-close"></i> Cancel
					</button>
				</div>
			</form>
		</div>
	</div>
</div>