<%--
    Voyage Profitability body: company / date filter, View Report / View Summary / Export Excel,
    KPI cards, ledger detail, invoice-wise summary and voyage details.

    Shared by two screens, so they can never drift apart:
      - Voyage Financial Report  > Profitability tab   (voyageFinancialReportCtrl.js)
      - Voyage Forecast Vs Actual > VOYAGE PROFITABILITY tab (rptProfitTabCtrl, VoyageEstimationReportTabs.js)
    Both scopes provide voyprofrep, companyList, viewVoyProfit(), viewSummary(), exportExcel(),
    totals, rowCollection / displayedCollection, show*Section flags, voyageSchedule and openVoucher().
    Moved out of voyageFinancialReport.jsp unchanged on 27-Oct-2026 (MOTKT05102026944).
--%>

    <!-- ================= FILTER SECTION =================
         Company + From Date + To Date all live in the same row.
         The date pickers use <ng-bs3-datepicker> (same directive as
         offHireClaimReportList.jsp) so the calendar popup is selectable;
         the previous plain <input type="text"> had no datepicker bound,
         which is why date selection was broken. -->
    		<div class="row m-b-sm">

    <!-- Company -->
    <div class="col-md-4">
        <div class="form-group">
            <label class="col-md-5 control-label">
                Company <span style="color:red">*</span>
            </label>
            <div class="col-md-7">
                <select class="form-control input-sm"
                    ng-model="voyprofrep.companyCode"
                    ng-options="c.id as c.text for c in companyList">
                    <option value="">-- Select Company --</option>
                </select>
            </div>
        </div>
    </div>

    <!-- From Date -->
    <div class="col-md-4">
        <div class="form-group">
            <label for="voyprof_fromDate" class="control-label col-md-5">From Date</label>
            <div class="col-md-7">
                <ng-bs3-datepicker data-ng-model="voyprofrep.fromDate"
                    date-format="DD/MM/YYYY" id="voyprof_fromDate" />
            </div>
        </div>
    </div>

    <!-- To Date -->
    <div class="col-md-4">
        <div class="form-group">
            <label for="voyprof_toDate" class="control-label col-md-5">To Date</label>
            <div class="col-md-7">
                <ng-bs3-datepicker data-ng-model="voyprofrep.toDate"
                    date-format="DD/MM/YYYY" id="voyprof_toDate" />
            </div>
        </div>
    </div>

</div>

    <!-- ================= BUTTONS ================= -->
    <div class="form-actions">
    <div class="row">
        <div class="col-md-12">
        <button class="btn btn-success btn-sm" ng-click="viewVoyProfit()">
            <i class="fa fa-list-alt"></i> View Report
        </button>

        <button class="btn btn-info btn-sm" ng-click="viewSummary()">
            <i class="fa fa-bar-chart"></i> View Summary
        </button>

        <button class="btn btn-primary btn-sm" ng-click="exportExcel()">
            <i class="fa fa-file-excel-o"></i> Export Excel
        </button>
    </div>
    </div>
    </div>

    <style>
    /* ============================================================
       Voyage Profitability (Financial Report → Profitability tab)
       vp- styling, copied verbatim from the standalone Voyage
       Profitability Report so the two screens stay visually identical.
       Scoped to vp- classes (plus td.num/th.num) so the Cost Summary
       and Estimates tabs are unaffected. */

    /* ---- Context meta strip ---------------------------------- */
    .vp-meta-strip {
        display: flex;
        flex-wrap: wrap;
        gap: 8px 30px;
        align-items: center;
        justify-content: center;
        background: linear-gradient(90deg, #f3f3fb 0%, #fafafe 100%);
        border: 1px solid #e4e4f1;
        border-left: 4px solid #7E7EB8;
        border-radius: 4px;
        padding: 10px 18px;
        margin-bottom: 14px;
    }
    .vp-meta-item { font-size: 11px; line-height: 1.2; text-align: center; }
    .vp-meta-item .vp-meta-label {
        display: block;
        text-transform: uppercase;
        letter-spacing: .05em;
        font-size: 9px;
        color: #9a9ab5;
        font-weight: 600;
    }
    .vp-meta-item .vp-meta-val { font-size: 12px; color: #34344e; font-weight: 600; }
    .vp-meta-item i { color: #7E7EB8; margin-right: 5px; }

    /* ---- KPI summary cards ----------------------------------- */
    .vp-kpi-row { margin-bottom: 16px; }
    .vp-kpi {
        position: relative;
        background: #fff;
        border: 1px solid #e7e7ef;
        border-radius: 6px;
        padding: 14px 16px 12px 20px;
        box-shadow: 0 1px 2px rgba(40, 40, 80, .06);
        overflow: hidden;
        min-height: 104px;
    }
    .vp-kpi:before {
        content: "";
        position: absolute;
        left: 0; top: 0; bottom: 0;
        width: 4px;
    }
    .vp-kpi-income:before  { background: #2e9e5b; }
    .vp-kpi-expense:before { background: #e0833a; }
    .vp-kpi-net:before     { background: #7E7EB8; }
    .vp-kpi-teu:before     { background: #3f94b6; }
    
    .vp-kpi-title {
        font-size: 11px;
        text-transform: uppercase;
        letter-spacing: .05em;
        color: #8a8aa0;
        font-weight: 700;
        margin: 0 0 9px;
    }
    .vp-kpi-title i { font-size: 13px; margin-right: 6px; }
    .vp-kpi-income  .vp-kpi-title i { color: #2e9e5b; }
    .vp-kpi-expense .vp-kpi-title i { color: #e0833a; }
    .vp-kpi-net     .vp-kpi-title i { color: #7E7EB8; }
    .vp-kpi-teu     .vp-kpi-title i { color: #3f94b6; }
    
    .vp-kpi-amt {
        display: flex;
        justify-content: space-between;
        align-items: baseline;
        padding: 3px 0;
        border-top: 1px dashed #f0f0f5;
    }
    .vp-kpi-amt:first-of-type { border-top: 0; }
    .vp-kpi-amt .ccy {
        font-size: 10px;
        font-weight: 700;
        color: #a6a6bb;
        letter-spacing: .04em;
    }
    .vp-kpi-amt .val {
        font-size: 17px;
        font-weight: 700;
        color: #34344e;
        font-variant-numeric: tabular-nums;
    }
    .vp-kpi-net .vp-kpi-amt .val.pos { color: #2e9e5b; }
    .vp-kpi-net .vp-kpi-amt .val.neg { color: #d9534f; }
    .vp-kpi-badge {
        position: absolute;
        top: 13px;
        right: 14px;
        font-size: 10px;
        font-weight: 700;
        letter-spacing: .03em;
        padding: 2px 9px;
        border-radius: 10px;
    }
    .vp-badge-profit { background: #e4f6ec; color: #1f7a44; }
    .vp-badge-loss   { background: #fdecec; color: #c9302c; }

    /* ---- Numeric cell alignment ------------------------------ */
    td.num, th.num {
        text-align: right !important;
        font-variant-numeric: tabular-nums;
        white-space: nowrap;
    }

    /* ============================================================
       Rich data table  (View Report / View Summary)
       ============================================================ */
    .vp-rich-table {
        width: 100%;
        margin: 0;
        border: 1px solid #e3e3ef;
        border-collapse: separate !important;
        border-spacing: 0;
    }

    /* ---- header (two-tier, colour-grouped) ------------------- */
    .vp-rich-table thead th {
        background: linear-gradient(180deg, #8b8bc4 0%, #7676ae 100%);
        color: #fff !important;
        font-weight: 600;
        font-size: 11px;
        text-transform: uppercase;
        letter-spacing: .03em;
        padding: 10px 10px;
        border: 0 !important;
        border-bottom: 2px solid #6c6ca6 !important;
        box-shadow: inset 0 -3px 0 rgba(0, 0, 0, .06);
        vertical-align: middle;
        white-space: nowrap;
    }
    .vp-rich-table thead tr:first-child th { border-bottom: 1px solid rgba(255,255,255,.20) !important; }
    .vp-rich-table thead th.vp-grp-income,
    .vp-rich-table thead th.vp-sub-income  { background: linear-gradient(180deg, #34a96a 0%, #2a9152 100%); }
    .vp-rich-table thead th.vp-grp-expense,
    .vp-rich-table thead th.vp-sub-expense { background: linear-gradient(180deg, #e9954f 0%, #d97c30 100%); }
    .vp-rich-table thead th.vp-grp-income,
    .vp-rich-table thead th.vp-grp-expense { text-align: center; letter-spacing: .09em; }
    .vp-rich-table thead th.sorting { cursor: pointer; }
    .vp-rich-table thead th.sorting:hover { filter: brightness(1.06); }

    /* ---- body ------------------------------------------------ */
    .vp-rich-table tbody td {
        padding: 7px 10px;
        font-size: 12.5px;
        color: #3a3a52;
        border: 0;
        border-bottom: 1px solid #eef0f6;
        background: #fff;
        vertical-align: middle;
    }
    .vp-rich-table tbody tr:nth-child(even) td { background: #f8f8fc; }
    .vp-rich-table tbody tr:hover td { background: #efeefb; }
    .vp-rich-table tbody .vp-sl { color: #9a9ab5; font-weight: 600; }
    .vp-rich-table td.vp-party { white-space: nowrap; }

    /* income / expense column bands — overlay survives zebra + hover */
    .vp-col-income  { box-shadow: inset 0 0 0 9999px rgba(46,158,91,.05); }
    .vp-col-expense { box-shadow: inset 0 0 0 9999px rgba(224,131,58,.055); }
    .vp-grp-sep { border-left: 2px solid #e3e3ef !important; }

    /* document (voucher / invoice) link */
    .vp-doclink { display: inline-flex; align-items: center; gap: 5px; color: #4a4ab7; font-weight: 600; }
    .vp-doclink:hover, .vp-doclink:focus { color: #33338f; text-decoration: underline; }
    .vp-doclink i { font-size: 11px; opacity: .75; }

    /* ---- footer (totals / net) ------------------------------- */
    .vp-rich-table tfoot td { border: 0; box-shadow: none; }
    .vp-rich-table tfoot tr.vp-foot-total td {
        background: #ebeaf6 !important;
        color: #33334d;
        font-weight: 700;
        font-size: 12.5px;
        padding: 9px 10px;
        border-top: 2px solid #7E7EB8 !important;
    }
    .vp-rich-table tfoot tr.vp-foot-net td {
        background: #f6f6fc !important;
        font-weight: 700;
        font-size: 12.5px;
        padding: 8px 10px;
        border-bottom: 1px solid #e7e7ef !important;
    }
    .vp-foot-label { letter-spacing: .04em; }
    .vp-foot-label i { margin-right: 6px; opacity: .7; }
    .vp-pos { color: #2e9e5b !important; }
    .vp-neg { color: #d9534f !important; }

    /* ---- Professional table banner (shipping themed) --------- */
    .vp-table-title {
        display: flex;
        align-items: center;
        gap: 11px;
        background: linear-gradient(135deg, #8585bf 0%, #6c6ca6 100%);
        border: 0;
        border-radius: 8px;
        color: #fff;
        font-size: 12.5px;
        font-weight: 600;
        letter-spacing: .07em;
        text-transform: uppercase;
        padding: 11px 16px;
        margin-bottom: 10px;
        box-shadow: 0 4px 14px rgba(126, 126, 184, .30);
    }
    .vp-table-title i {
        background: rgba(255, 255, 255, .18);
        width: 28px;
        height: 28px;
        border-radius: 50%;
        display: inline-flex;
        align-items: center;
        justify-content: center;
        font-size: 14px;
        color: #fff;
    }
    .vp-table-title .vp-tt-sub {
        margin-left: auto;
        color: #fff;
        font-weight: 600;
        font-size: 11px;
        letter-spacing: .03em;
        text-transform: none;
        background: rgba(255, 255, 255, .16);
        padding: 3px 10px;
        border-radius: 11px;
    }

    /* ============================================================
       Extraordinary polish — floating card, colour-coded ledger
       ============================================================ */
    .vp-table-card {
        border: 0 !important;
        border-radius: 10px !important;
        overflow: hidden;
        box-shadow: 0 10px 30px rgba(60, 50, 120, .12), 0 1px 3px rgba(0, 0, 0, .05);
        background: #fff;
    }
    .vp-table-card .vp-rich-table { border: 0; }
    .vp-table-card .table-responsive { border: 0; margin-bottom: 0; }

    /* colour-coded amounts (income green, expense amber, zero muted) */
    .vp-rich-table tbody td.vp-col-income  { color: #1f7a44; font-weight: 600; }
    .vp-rich-table tbody td.vp-col-expense { color: #b4631f; font-weight: 600; }
    .vp-rich-table tbody td.vp-zero { color: #c3c3d0 !important; font-weight: 400 !important; }

    /* roomier rows + hover accent rail */
    .vp-rich-table tbody td { padding: 8px 12px; }
    .vp-rich-table tbody tr { transition: background .12s ease; }
    .vp-rich-table tbody tr:hover td:first-child { box-shadow: inset 3px 0 0 0 #7E7EB8; }

    /* document number as a pill chip */
    .vp-doclink {
        padding: 2px 9px;
        border-radius: 12px;
        background: #eeeefb;
        font-size: 11.5px;
        transition: background .15s ease, color .15s ease;
    }
    .vp-doclink .tool-tip-span { color: inherit !important; }
    .vp-doclink:hover, .vp-doclink:focus { background: #7E7EB8; color: #fff; text-decoration: none; }
    .vp-doclink:hover i, .vp-doclink:focus i { color: #fff; }

    /* premium totals bar */
    .vp-rich-table tfoot tr.vp-foot-total td {
        background: linear-gradient(180deg, #74749f 0%, #61618e 100%) !important;
        color: #fff !important;
        border-top: 0 !important;
    }
    .vp-rich-table tfoot tr.vp-foot-total td.vp-grp-sep { border-left: 2px solid rgba(255, 255, 255, .25) !important; }

    /* dynamic net profit / loss highlight */
    .vp-rich-table tfoot tr.vp-net-profit td { background: linear-gradient(180deg, #eefaf1 0%, #e1f4e7 100%) !important; }
    .vp-rich-table tfoot tr.vp-net-loss   td { background: linear-gradient(180deg, #fdeeee 0%, #fbe2e2 100%) !important; }
    .vp-rich-table tfoot tr.vp-foot-net td.num { font-size: 13px; }

    /* tri-colour card accent + smooth entrance */
    .vp-table-card { position: relative; animation: vp-rise .35s ease both; }
    .vp-table-card::before {
        content: "";
        position: absolute;
        top: 0; left: 0; right: 0;
        height: 3px;
        background: linear-gradient(90deg, #7E7EB8 0%, #2a9152 50%, #d97c30 100%);
        z-index: 4;
    }
    .vp-table-title { animation: vp-rise .3s ease both; }
    @keyframes vp-rise { from { opacity: 0; transform: translateY(8px); } to { opacity: 1; transform: none; } }

    /* richer gradient row hover */
    .vp-rich-table tbody tr:hover td { background: linear-gradient(180deg, #f3f1fc 0%, #ece9fb 100%); }

    /* contact-style leading icon on payer / supplier */
    .vp-party-ico { color: #b4b4c8; font-size: 11px; margin-right: 6px; }

    /* live profit / loss badge on the net row */
    .vp-net-badge {
        display: inline-block;
        margin-left: 9px;
        font-size: 10px;
        font-weight: 700;
        letter-spacing: .04em;
        padding: 2px 9px;
        border-radius: 10px;
        vertical-align: middle;
    }

    /* ---- Voyage details card grid ---------------------------- */
    .vp-detail-head {
        background-color: #7E7EB8;
        color: #fff;
        font-weight: 600;
        letter-spacing: .03em;
        padding: 10px 16px;
        border-radius: 4px 4px 0 0;
        text-align: center;
    }
    .vp-detail-head i { margin-right: 8px; }
    .vp-detail-grid { display: flex; flex-wrap: wrap; }
    .vp-detail-item {
        width: 50%;
        display: flex;
        gap: 12px;
        align-items: flex-start;
        padding: 12px 16px;
        border-bottom: 1px solid #eee;
    }
    .vp-detail-item:nth-child(odd) { border-right: 1px solid #eee; }
    .vp-detail-ico {
        flex: 0 0 32px;
        height: 32px; width: 32px;
        border-radius: 50%;
        background: #f0f0f8;
        color: #7E7EB8;
        display: flex;
        align-items: center;
        justify-content: center;
        font-size: 14px;
    }
    .vp-detail-meta .k {
        font-size: 10px;
        text-transform: uppercase;
        letter-spacing: .04em;
        color: #9a9ab5;
        font-weight: 600;
    }
    .vp-detail-meta .v { font-size: 14px; color: #34344e; font-weight: 600; }
    @media (max-width: 768px) {
        .vp-detail-item { width: 100%; }
        .vp-detail-item:nth-child(odd) { border-right: 0; }
    }
    </style>

    <!-- ============================================================
		             CONTEXT META STRIP + KPI CARDS  (shared by Report & Summary)
		             ============================================================ -->
		        <div class="col-xs-12" ng-if="showReportSection || showSummarySection">

					<div class="vp-meta-strip">
						<div class="vp-meta-item">
							<span class="vp-meta-label"><i class="fa fa-anchor"></i>Vsl</span>
							<span class="vp-meta-val">{{ voyprofrep.vesselcode || '-' }}</span>
						</div>
						<div class="vp-meta-item">
							<span class="vp-meta-label"><i class="fa fa-compass"></i>Vye</span>
							<span class="vp-meta-val">{{ voyprofrep.voyage || '-' }}</span>
						</div>
						<div class="vp-meta-item">
							<span class="vp-meta-label"><i class="fa fa-location-arrow"></i>Route</span>
							<span class="vp-meta-val">{{ voyageRoute || '-' }}</span>
						</div>
						<div class="vp-meta-item">
							<span class="vp-meta-label"><i class="fa fa-calendar"></i>Sailing Dt</span>
							<span class="vp-meta-val">{{ sailingDate || '-' }}</span>
						</div>
						<div class="vp-meta-item">
							<span class="vp-meta-label"><i class="fa fa-clock-o"></i>Total Days</span>
							<span class="vp-meta-val">{{ voyageTotalDays || '-' }}</span>
						</div>
						
						<!-- Voyage Start (Date + Time) -->
					    <div class="vp-meta-item">
					        <span class="vp-meta-label"><i class="fa fa-play-circle-o"></i>Voyage Start Dt</span>
					        <span class="vp-meta-val">{{ voyageSchedule.startDate || '-' }}</span>
					    </div>
					
					    <!-- Voyage End (Date + Time) -->
					    <div class="vp-meta-item">
					        <span class="vp-meta-label"><i class="fa fa-stop-circle-o"></i>Voyage End Dt</span>
					        <span class="vp-meta-val">{{ voyageSchedule.endDate || '-' }}</span>
					    </div>
						
						<div class="vp-meta-item" ng-if="voyprofrep.fromDate">
							<span class="vp-meta-label"><i class="fa fa-filter"></i>Period</span>
							<span class="vp-meta-val">{{ voyprofrep.fromDate }} &ndash; {{ voyprofrep.toDate }}</span>
						</div>
					</div>

					<div class="row vp-kpi-row">

						<!-- Income -->
						<div class="col-sm-6 col-md-3">
							<div class="vp-kpi vp-kpi-income">
								<div class="vp-kpi-title"><i class="fa fa-cubes"></i>Total Income</div>
								<div class="vp-kpi-amt">
									<span class="ccy">USD</span>
									<span class="val">{{ totals.incomeUsd | number:2 }}</span>
								</div>
								<div class="vp-kpi-amt">
									<span class="ccy">AED</span>
									<span class="val">{{ totals.incomeAed | number:2 }}</span>
								</div>
							</div>
						</div>

						<!-- Expense -->
						<div class="col-sm-6 col-md-3">
							<div class="vp-kpi vp-kpi-expense">
								<div class="vp-kpi-title"><i class="fa fa-tint"></i>Total Expense</div>
								<div class="vp-kpi-amt">
									<span class="ccy">USD</span>
									<span class="val">{{ totals.expenseUsd | number:2 }}</span>
								</div>
								<div class="vp-kpi-amt">
									<span class="ccy">AED</span>
									<span class="val">{{ totals.expenseAed | number:2 }}</span>
								</div>
							</div>
						</div>

						<!-- Net Profit / Loss -->
						<div class="col-sm-6 col-md-3">
							<div class="vp-kpi vp-kpi-net">
								<span class="vp-kpi-badge"
									ng-class="totals.netUsd >= 0 ? 'vp-badge-profit' : 'vp-badge-loss'">
									{{ totals.netUsd >= 0 ? 'PROFIT' : 'LOSS' }}
								</span>
								<div class="vp-kpi-title"><i class="fa fa-anchor"></i>Net Profit / Loss</div>
								<div class="vp-kpi-amt">
									<span class="ccy">USD</span>
									<span class="val" ng-class="totals.netUsd >= 0 ? 'pos' : 'neg'">{{ totals.netUsd | number:2 }}</span>
								</div>
								<div class="vp-kpi-amt">
									<span class="ccy">AED</span>
									<span class="val" ng-class="totals.netAed >= 0 ? 'pos' : 'neg'">{{ totals.netAed | number:2 }}</span>
								</div>
							</div>
						</div>
						
						<!-- Total TEUs Loaded -->
						<div class="col-sm-6 col-md-3">
							<div class="vp-kpi vp-kpi-teu">
								<div class="vp-detail-ico"><i class="fa fa-cubes"></i></div>
									<div class="vp-detail-meta">
										<div class="k">Total TEUs Loaded</div>
										<div class="v">{{ totalTeusLoaded || '-' }}</div>
									</div>
							</div>
						</div>

					</div>
				</div>

		        <!-- ============================================================
		             VIEW REPORT  (detail, one row per voucher)
		             ============================================================ -->
		        <div class="col-xs-12" ng-if="showReportSection">
						<div class="vp-table-title">
							<i class="fa fa-anchor"></i> Voyage Profit &amp; Loss &ndash; Ledger Detail
							<span class="vp-tt-sub">{{ rowCollection.length }} record(s)</span>
						</div>

								<div class="panel panel-default panel-default-list vp-table-card"
									st-table="displayedCollection" st-safe-src="rowCollection" st-items-by-page="itemsByPage">
									<div class="panel-body float-left padding-0">
										<div class="table-responsive ">
											<table
												class="table dataTable no-footer vp-rich-table">
												<thead class="dataTables-Main-Head">
													<tr>
													    <th style="width:4%">Sl. No</th>
														<th class="sorting" style="width:9%;white-space:nowrap" st-sort="particulars">Voucher No</th>
														<th class="sorting" style="width:8%;white-space:nowrap" st-sort="ledgerDate">Voucher Date</th>
														<th class="sorting" style="width:19%" st-sort="payerCode">Payer</th>
														<th class="sorting" style="width:19%" st-sort="supplierCode">Supplier</th>
														<th class="sorting width_8 num vp-sub-income vp-grp-sep" st-sort="incomeUsd">Income (USD)</th>
														<th class="sorting width_8 num vp-sub-income" st-sort="incomeAed">Income (AED)</th>
														<th class="sorting width_8 num vp-sub-expense vp-grp-sep" st-sort="expenseUsd">Expense (USD)</th>
														<th class="sorting width_8 num vp-sub-expense" st-sort="expenseAed">Expense (AED)</th>
													</tr>
												</thead>
												<tbody class="dataTables-Main-Body">
													<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
														ng-repeat="row in displayedCollection">
											<td>{{$index + 1}}</td>
											 <td><a href="" class="vp-doclink" ng-click="openVoucher(row.particulars)"><i class="fa fa-file-text-o" aria-hidden="true"></i> <span
										tooltip="{{row.particulars}}"
										class="tool-tip-span font-blue">{{row.particulars}}</span>
								</a></td>
											<td>{{row.ledgerDate}}</td>
											<td class="vp-party"><i class="fa fa-user vp-party-ico" aria-hidden="true"></i>{{ row.payerCode ? row.payerCode + (row.payerName ?	' - ' + row.payerName : '') : '-' }}</td>
											<td class="vp-party"><i class="fa fa-building-o vp-party-ico" aria-hidden="true"></i>{{ row.supplierCode ? row.supplierCode + (row.supplierName ? ' - ' + row.supplierName : '') : '-' }}</td>
											<td class="num vp-col-income vp-grp-sep" ng-class="{'vp-zero': !row.incomeUsd}">{{row.incomeUsd | number:2}}</td>
											<td class="num vp-col-income" ng-class="{'vp-zero': !row.incomeAed}">{{row.incomeAed | number:2}}</td>
											<td class="num vp-col-expense vp-grp-sep" ng-class="{'vp-zero': !row.expenseUsd}">{{row.expenseUsd | number:2}}</td>
											<td class="num vp-col-expense" ng-class="{'vp-zero': !row.expenseAed}">{{row.expenseAed | number:2}}</td>
													</tr>
												</tbody>

												<tfoot>
													<!-- TOTAL -->
													<tr class="vp-foot-total">
														<td colspan="5" class="text-center vp-foot-label"><i class="fa fa-calculator"></i>TOTAL</td>
														<td class="num vp-grp-sep">{{totals.incomeUsd | number:2}}</td>
														<td class="num">{{totals.incomeAed | number:2}}</td>
														<td class="num vp-grp-sep">{{totals.expenseUsd | number:2}}</td>
														<td class="num">{{totals.expenseAed | number:2}}</td>
													</tr>

													<!-- NET PROFIT / LOSS -->
													<tr class="vp-foot-net" ng-class="totals.netUsd >= 0 ? 'vp-net-profit' : 'vp-net-loss'">
														<td colspan="5" class="text-center vp-foot-label"><i class="fa fa-anchor"></i>NET PROFIT / LOSS <span class="vp-net-badge" ng-class="totals.netUsd >= 0 ? 'vp-badge-profit' : 'vp-badge-loss'">{{ totals.netUsd >= 0 ? 'PROFIT' : 'LOSS' }}</span></td>
														<td class="num vp-pos vp-grp-sep">{{ totals.netUsd > 0 ? (totals.netUsd | number:2) : '' }}</td>
														<td class="num vp-pos">{{ totals.netAed > 0 ? (totals.netAed | number:2) : '' }}</td>
														<td class="num vp-neg vp-grp-sep">{{ totals.netUsd < 0 ? (totals.netUsd | number:2) : '' }}</td>
														<td class="num vp-neg">{{ totals.netAed < 0 ? (totals.netAed | number:2) : '' }}</td>
													</tr>
												</tfoot>
											</table>
										</div>
										<footer class="panel-footer panel-footer-list">
										 <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
										</footer>
									</div>
								</div>
							</div>

		        <!-- ============================================================
		             VIEW SUMMARY  (one row per payer / supplier / invoice)
		             ============================================================ -->
		        <div class="col-xs-12" ng-if="showSummarySection">
						<div class="vp-table-title">
							<i class="fa fa-anchor"></i> Voyage Profit &amp; Loss &ndash; Summary
							<span class="vp-tt-sub">{{ rowCollection.length }} record(s)</span>
						</div>

								<div class="panel panel-default panel-default-list vp-table-card"
									st-table="displayedCollection" st-safe-src="rowCollection" st-items-by-page="itemsByPage">
									<div class="panel-body float-left padding-0">
										<div class="table-responsive ">
											<table
												class="table dataTable no-footer vp-rich-table">
												<thead class="dataTables-Main-Head">
													<tr>
													    <th style="width:4%">Sl. No</th>
														<th class="sorting" style="width:19%" st-sort="payerCode">Payer</th>
														<th class="sorting" style="width:19%" st-sort="supplierCode">Supplier</th>
														<th class="sorting" style="width:11%;white-space:nowrap" st-sort="invoiceNo">Invoice No</th>
														<th class="sorting width_8 num vp-sub-income vp-grp-sep" st-sort="incomeUsd">Income (USD)</th>
														<th class="sorting width_8 num vp-sub-income" st-sort="incomeAed">Income (AED)</th>
														<th class="sorting width_8 num vp-sub-expense vp-grp-sep" st-sort="expenseUsd">Expense (USD)</th>
														<th class="sorting width_8 num vp-sub-expense" st-sort="expenseAed">Expense (AED)</th>
													</tr>
												</thead>
												<tbody class="dataTables-Main-Body">
													<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
														ng-repeat="row in displayedCollection">
											<td>{{$index + 1}}</td>
											<td class="vp-party"><i class="fa fa-user vp-party-ico" aria-hidden="true"></i>{{ row.payerCode ? row.payerCode + (row.payerName ?	' - ' + row.payerName : '') : '-' }}</td>
											<td class="vp-party"><i class="fa fa-building-o vp-party-ico" aria-hidden="true"></i>{{ row.supplierCode ? row.supplierCode + (row.supplierName ? ' - ' + row.supplierName : '') : '-' }}</td>
											<td><a href="" class="vp-doclink" ng-click="openVoucher(row.invoiceNo)"><i class="fa fa-file-text-o" aria-hidden="true"></i> <span
										tooltip="{{row.invoiceNo}}"
										class="tool-tip-span font-blue">{{row.invoiceNo}}</span>
								</a></td>
											<td class="num vp-col-income vp-grp-sep" ng-class="{'vp-zero': !row.incomeUsd}">{{row.incomeUsd | number:2}}</td>
											<td class="num vp-col-income" ng-class="{'vp-zero': !row.incomeAed}">{{row.incomeAed | number:2}}</td>
											<td class="num vp-col-expense vp-grp-sep" ng-class="{'vp-zero': !row.expenseUsd}">{{row.expenseUsd | number:2}}</td>
											<td class="num vp-col-expense" ng-class="{'vp-zero': !row.expenseAed}">{{row.expenseAed | number:2}}</td>
													</tr>
												</tbody>

												<tfoot>
													<!-- TOTAL -->
													<tr class="vp-foot-total">
														<td colspan="4" class="text-center vp-foot-label"><i class="fa fa-calculator"></i>TOTAL</td>
														<td class="num vp-grp-sep">{{totals.incomeUsd | number:2}}</td>
														<td class="num">{{totals.incomeAed | number:2}}</td>
														<td class="num vp-grp-sep">{{totals.expenseUsd | number:2}}</td>
														<td class="num">{{totals.expenseAed | number:2}}</td>
													</tr>

													<!-- NET PROFIT / LOSS -->
													<tr class="vp-foot-net" ng-class="totals.netUsd >= 0 ? 'vp-net-profit' : 'vp-net-loss'">
														<td colspan="4" class="text-center vp-foot-label"><i class="fa fa-anchor"></i>NET PROFIT / LOSS <span class="vp-net-badge" ng-class="totals.netUsd >= 0 ? 'vp-badge-profit' : 'vp-badge-loss'">{{ totals.netUsd >= 0 ? 'PROFIT' : 'LOSS' }}</span></td>
														<td class="num vp-pos vp-grp-sep">{{ totals.netUsd > 0 ? (totals.netUsd | number:2) : '' }}</td>
														<td class="num vp-pos">{{ totals.netAed > 0 ? (totals.netAed | number:2) : '' }}</td>
														<td class="num vp-neg vp-grp-sep">{{ totals.netUsd < 0 ? (totals.netUsd | number:2) : '' }}</td>
														<td class="num vp-neg">{{ totals.netAed < 0 ? (totals.netAed | number:2) : '' }}</td>
													</tr>
												</tfoot>
											</table>
										</div>
										<footer class="panel-footer panel-footer-list">
										 <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
										</footer>
									</div>
								</div>
							</div>


							<!-- ============================================================
							     VOYAGE DETAILS
							     ============================================================ -->

				<div class="col-xs-12" ng-if="showVoyageDetails">
					<div class="panel panel-default">

						<div class="vp-detail-head"><i class="fa fa-anchor"></i>VOYAGE DETAILS</div>

						<div class="panel-body padding-0">
							<div class="vp-detail-grid">

								<div class="vp-detail-item">
									<div class="vp-detail-ico"><i class="fa fa-location-arrow"></i></div>
									<div class="vp-detail-meta">
										<div class="k">Voyage Route</div>
										<div class="v">{{ voyageRoute || '-' }}</div>
									</div>
								</div>

								<div class="vp-detail-item">
									<div class="vp-detail-ico"><i class="fa fa-calendar"></i></div>
									<div class="vp-detail-meta">
										<div class="k">Sailing Date</div>
										<div class="v">{{ sailingDate || '-' }}</div>
									</div>
								</div>

								<div class="vp-detail-item">
									<div class="vp-detail-ico"><i class="fa fa-clock-o"></i></div>
									<div class="vp-detail-meta">
										<div class="k">Voyage Total Days</div>
										<div class="v">{{ voyageTotalDays || '-' }}</div>
									</div>
								</div>

								<div class="vp-detail-item">
									<div class="vp-detail-ico"><i class="fa fa-cubes"></i></div>
									<div class="vp-detail-meta">
										<div class="k">Total TEUs Loaded</div>
										<div class="v">{{ totalTeusLoaded || '-' }}</div>
									</div>
								</div>

								<div class="vp-detail-item">
									<div class="vp-detail-ico"><i class="fa fa-tint"></i></div>
									<div class="vp-detail-meta">
										<div class="k">Bunker Consumption</div>
										<div class="v">{{ bunkerConsumption || '-' }}</div>
									</div>
								</div>

								<div class="vp-detail-item">
									<div class="vp-detail-ico"><i class="fa fa-tachometer"></i></div>
									<div class="vp-detail-meta">
										<div class="k">Utilization</div>
										<div class="v"><strong>TEU :</strong> {{ teuUtilization || '-' }}</div>
										<div class="v"><strong>Tonnage :</strong> {{ tonnageUtilization || '-' }}</div>
									</div>
								</div>

							</div>
						</div>
					</div>
				</div>


