<!-- <link href="/css/schedule-voyage-handson.css" rel="stylesheet"
	type="text/css"> -->

<style>
.selected {
	background-color: #d1ecf1 !important;
	/* Light blue highlight for selected row */
}

.sector-table td .form-control {
    width: 100%;
    padding: 2px 4px;
    font-size: 12px;
    height: 26px;
}
.sector-table select {
    min-width: 100px;
}

.sector-table td {
    min-width: 120px;
}


tbody tr {
	cursor: pointer;
}

.vp-source-note {
    font-size: 11px;
    background: #f4f8fb;
    border: 1px solid #d1d9e1;
    border-radius: 3px;
    padding: 5px 8px;
    line-height: 1.6;
}
.vp-src-on { color: #1e7e34; font-weight: bold; }
.vp-src-off { color: #b35c00; font-weight: bold; }
input[readonly].vp-actual { background-color: #f3eefa; cursor: not-allowed; color: #6A1B9A !important; }

/* Summary table, chart and calculation note (26-Oct-2026) */
/* the MODEL SHIP tab's styles (fixed layout, nowrap, centred cells) reach every table on the page */
.vp-summary-table, .vp-gp-table { table-layout: auto !important; }
.vp-summary-table td, .vp-summary-table th, .vp-gp-table td { white-space: normal !important; }
.vp-summary-table td:first-child, .vp-gp-table td:first-child { text-align: left !important; }
.vp-summary-table td { vertical-align: middle !important; }
.vp-summary-table .vp-breakdown-row td { font-size: 11px; color: #777; padding-top: 0 !important; }
.vp-summary-table .vp-total-line td { border-top: 2px solid #c9d3dd !important; }
.vp-chart-legend { font-size: 11px; color: #555; margin-bottom: 6px; }
.vp-chart-legend span { margin-right: 14px; }
.vp-chart-swatch { display: inline-block; width: 10px; height: 10px; border-radius: 2px; vertical-align: -1px; }
.vp-chart-group { margin-bottom: 10px; }
.vp-chart-title { font-size: 11px; color: #888; margin-bottom: 3px; }
.vp-chart-row { display: flex; align-items: center; margin-bottom: 4px; font-size: 11px; }
.vp-chart-label { width: 72px; color: #555; }
.vp-chart-bars { flex: 1; }
.vp-chart-line { display: flex; align-items: center; margin: 1px 0; }
.vp-chart-key { width: 12px; color: #999; }
.vp-chart-bar { height: 8px; border-radius: 0 3px 3px 0; min-width: 0; }
.vp-chart-value { margin-left: 5px; color: #555; }
.vp-bar-f { background-color: #7E57C2; }   /* forecast purple */
.vp-bar-a { background-color: #2E9E5B; }   /* actual green */
.vp-calc-toggle { font-size: 15px; color: #7E7EB8; margin-left: 4px; }
.vp-calc-toggle:hover { color: #0f4c5c; }
.vp-version-cell { text-align: left; line-height: 30px; }
.vp-version-cell .btn { margin-left: 8px; }
/* report tabs (voyageEstimationReportTabs.jsp) - undo the page-wide fixed-width table rules */
.rpt-pane { text-align: left; padding: 10px 4px; }
.rpt-picker { display: flex; align-items: center; gap: 10px; margin-bottom: 10px; font-size: 12px; }
.rpt-picker label { margin: 0; font-weight: bold; }
.rpt-picker select { width: 160px; }
.rpt-scroll { overflow-x: auto; max-height: 560px; overflow-y: auto; }
table.rpt-table { table-layout: auto !important; width: 100%; min-width: 0 !important; border: 1px solid #d1d9e1; }
table.rpt-table th, table.rpt-table td { width: auto !important; white-space: nowrap; text-align: left; font-size: 11px; border: 1px solid #d1d9e1 !important; padding: 3px 6px !important; }
table.rpt-table thead th { background: #0f4c5c; color: #fff; text-align: center; vertical-align: middle; position: sticky; top: 0; }
table.rpt-table td.num { text-align: right; }
table.rpt-table td.rpt-wrap { white-space: normal; min-width: 200px; }
table.rpt-table tr.rpt-subtotal td { background: #eef3fa; }
table.rpt-table tr.rpt-grand td { background: #d9e1f2; }
.rpt-meta { display: flex; flex-wrap: wrap; gap: 6px 18px; font-size: 12px; margin-bottom: 8px; }
.rpt-kpis { display: flex; gap: 10px; margin-bottom: 10px; }
.rpt-kpi { border: 1px solid #d1d9e1; border-radius: 4px; padding: 6px 14px; min-width: 160px; font-size: 13px; }
.rpt-empty, .rpt-foot { font-size: 12px; margin: 8px 0; }
/* this page's table rules (fixed layout, 65px columns, centred cells) must not squeeze the report tables */
.rpt-pane table:not(.vp-rich-table) { table-layout: auto !important; min-width: 0 !important; }
.rpt-pane table:not(.vp-rich-table) th, .rpt-pane table:not(.vp-rich-table) td { width: auto !important; }
/* the Profitability ledger keeps its own column widths, as on Voyage Financial Report */
.rpt-pane table.vp-rich-table { min-width: 0 !important; }
.rpt-pane .vp-rich-table th, .rpt-pane .vp-rich-table td { text-align: left; white-space: normal; }
.rpt-pane .vp-rich-table td.num, .rpt-pane .vp-rich-table th.num { text-align: right; }
.rpt-head-row { display: flex; align-items: flex-start; justify-content: space-between; gap: 10px; }
/* embedded report pages: drop their own breadcrumb header and their Cancel / Back to List buttons */
.rpt-embed .panel-heading-form, .rpt-embed .panel-heading { display: none; }
.rpt-fm .form-actions .btn-danger, .rpt-offhire .form-actions, .rpt-cost .form-actions { display: none; }
.rpt-cost-entry { margin-top: 14px; }
.rpt-embed .wrapper-md { padding: 0; }
.rpt-offhire-entry { margin-bottom: 14px; }
.rpt-offhire .b-1x { overflow-x: auto; }   /* the view's bunker table is a fixed 890px wide */
.rpt-entry-title { font-weight: bold; font-size: 13px; color: #0f4c5c; margin: 6px 0; }
.rpt-profit .rpt-picker { margin-bottom: 14px; }
.vp-calc-note { font-size: 11px; background: #f4f8fb; border: 1px solid #d1d9e1; border-radius: 3px; padding: 6px 8px; line-height: 1.7; color: #555; }
/* tab 1 layout (27-Oct-2026): three-column header, then Summary, then sections that open on a click */
.vp-head { border: 1px solid #d1d9e1; border-radius: 4px; background: #fbfcfe; padding: 6px 10px 4px; margin-bottom: 6px; }
.vp-head-tools { text-align: right; font-size: 11px; margin-bottom: 4px; }
.vp-head .vp-source-note { margin-bottom: 8px; }
.vp-field { display: flex; align-items: center; margin-bottom: 6px; }
.vp-field > label { flex: 0 0 140px; margin: 0; font-size: 11px; font-weight: bold; color: #555; text-transform: uppercase; }
.vp-field > .form-control, .vp-field > .vp-field-group, .vp-field > .vp-version-cell { flex: 1; min-width: 0; }
.vp-field-group { display: flex; align-items: center; gap: 4px; }
.vp-field-group .form-control { flex: 1; min-width: 0; }
.vp-field-var { flex: 0 0 56px; text-align: right; font-size: 12px; font-weight: bold; }
.vp-field-unit { flex: 0 0 56px; font-size: 11px; color: #777; }   /* same width as .vp-field-var */
.vp-field-wide { padding: 0 15px; }
.vp-section { border: 1px solid #d1d9e1; border-radius: 4px; margin-top: 10px; text-align: left; }
.vp-section-head { background: #eef3fa; padding: 7px 10px; cursor: pointer; font-weight: bold; color: #0f4c5c; user-select: none; }
.vp-section-head .fa { width: 14px; }
.vp-section-head small { font-weight: normal; color: #777; }
.vp-section-body { padding: 8px 15px; }   /* 15px absorbs the bootstrap .row negative margins */
.vp-sector-head { overflow: hidden; margin-bottom: 6px; }
/* GP ladder beside the legs: two narrow columns, so the leg table gets the width */
table.vp-gp-compact th, table.vp-gp-compact td { font-size: 11px; padding: 4px 6px !important; }
table.vp-gp-compact td:last-child { text-align: right !important; }
table.vp-sector-rows td { vertical-align: middle; }
table.vp-sector-rows select { height: 26px; padding: 2px 4px; font-size: 12px; min-width: 70px; }
.vp-leg-pick { display: flex; align-items: center; gap: 5px; }
.vp-leg-pick select { min-width: 140px !important; }

.table-primary {
	background-color: #007bff !important;
	color: white;
}

dialog.custom-width-1000 .ngdialog-content {
    width: 1000px !important;
}

/* Ensure inputs inside the dialog table are visible and properly sized */
#Proforma_details .form-control {
    width: 100% !important;
    padding: 6px 8px !important;
    height: 30px !important;
    font-size: 13px !important;
}

/* Add some spacing to the dialog table */
#Proforma_details .table th, 
#Proforma_details .table td {
    padding: 8px 4px !important;
    vertical-align: middle;
}



/* Lock column alignment */
table {
    table-layout: fixed;
}

table:not(:first-child) {
    min-width: 260px;
}

table:not(:first-child) th,
table:not(:first-child) td {
    width: 65px;
}

.input-group .form-control[id^="arrivalInput"], 
.form-control[ng-model="row.departure"]{
    min-width: 120px !important;
    font-size: 12px; 
    padding: 6px 4px;
}
 

</style>


<input type="hidden" value="${form_code}" id="form_code_id">
<div class="wrapper-md">


		
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-0">
				<li><a>Operations</a></li>
				<li><a x-ui-sref="app.finance.controlscreen">Voyage</a></li>
				<li><a x-ui-sref="app.finance.controlscreen.customer">Voyage
						Forecast Vs Actual Analysis</a></li>
				<li><a x-ui-sref="app.finance.controlscreen.customer-add">Add</a>
				</li>
			</ol>
		</div>
		
		</div>
		</div>
		
		

<tabset justified="true" class="tab-container"> 
<tab
		heading="{{tabs[0].title}}" select="openReport('')">


		<div class="">
			<form class="" name="bookingRequestForm" role="form"
				ng-submit="validatePlanVoyage(vesselSectorData);" novalidate>
	

<br>
<br>

			</form>

</div>
			<div
				style="padding: 5px; border: 2px solid #007bff; border-radius: 10px; background-color: white; box-shadow: 2px 2px 10px rgba(0, 0, 0, 0.1); text-align: center;">
		
		

				




<%-- ================= TAB 1 LAYOUT (27-Oct-2026) =================
     Header in three columns, then the Summary with its chart, then the detail sections
     (Port calls, Bunker, GP & slot cost) which open on a click. --%>

<%-- Header: voyage | service | days, hire and capacity --%>
<div class="vp-head" style="text-align: left;">
    <div class="vp-head-tools">
        <a href="" ng-click="showSources = !showSources" title="Where the actual figures come from">
            <i class="fa fa-info-circle"></i> Data sources</a>
    </div>

    <%-- Where this voyage's actuals stand: costed figures are locked, the rest is open to key --%>
    <div class="vp-source-note" ng-show="showSources">
        <b>Actuals</b> &mdash;
        <span ng-class="actualsInfo.costingLoaded ? 'vp-src-on' : 'vp-src-off'">
            Voyage Details {{ actualsInfo.costingLoaded ? 'found - R/V days and bunker quantities (locked)' : 'not closed yet' }}</span> |
        <span ng-class="actualsInfo.bunkerLoaded ? 'vp-src-on' : 'vp-src-off'">
            Bunker {{ actualsInfo.bunkerLoaded ? 'loaded from Voyage Details (locked)' : 'not available - key the figures' }}</span> |
        <span ng-class="actualsInfo.rvDaysLoaded ? 'vp-src-on' : 'vp-src-off'">
            R/V days {{ actualsInfo.rvDaysLoaded ? (actualsInfo.costingLoaded ? 'from commencement to completion' : 'so far, from the port reports') : 'no data yet' }}</span> |
        <span ng-class="actualsInfo.portTimesLoaded ? 'vp-src-on' : 'vp-src-off'">
            Arrival &amp; departure {{ actualsInfo.portTimesLoaded ? 'loaded from the port reports - EOSP to BOSP (locked)' : 'no reports yet' }}</span> |
        <span ng-class="actualsInfo.loaded ? 'vp-src-on' : 'vp-src-off'">
            Loading &amp; revenue {{ actualsInfo.loaded ? 'loaded' : 'nothing sailed yet' }}</span>
        <br>
        <span ng-class="actualsInfo.ledgerLoaded ? 'vp-src-on' : 'vp-src-off'">
            Actual costs {{ actualsInfo.ledgerLoaded ? 'from the ledger - posted entries only (a line not yet posted shows 0)' : 'nothing posted in the ledger yet - all actual costs show 0' }}</span>
        <br>
        <span class="text-muted">Keyed by hand, no source in the system: ECA, weather, port charge per call (information only once the voyage is costed).
        Distance follows the standard leg distance and speed is derived from it. Actual revenue is net of credit notes.</span>
    </div>

    <div class="row">
        <%-- column 1: the voyage --%>
        <div class="col-sm-4">
            <div class="vp-field">
                <label>Vessel</label>
                <%-- on edit the vessel is fixed; a plain box re-reads the name once the vessel list arrives,
                     which the typeahead formatter does not (it shows the code if the forecast loads first) --%>
                <input type="text" class="form-control input-sm text-uppercase" ng-if="isEdit" disabled
                       ng-value="vesselNameOf(vesselSummary.vesselCode)">
                <input type="text" class="form-control input-sm text-uppercase" ng-if="!isEdit"
                       ng-model="vesselSummary.vesselCode"
                       typeahead="v.id as v.text for v in vesselList | filter:$viewValue | limitTo:10"
                       typeahead-input-formatter="vesselNameOf($model)"
                       typeahead-on-select="onVesselSelect($item)"
                       typeahead-min-length='1'>
            </div>
            <div class="vp-field">
                <label>Voyage</label>
                <input type="text" class="form-control input-sm text-uppercase"
                       ng-model="vesselSummary.voyageNo"
                       ng-disabled="isEdit"
                       typeahead="voy.id as voy.text for voy in voyageList | filter:$viewValue | limitTo:10"
                       typeahead-min-length='1'>
            </div>
            <%-- versions (MOTKT23092026932): copies show as "voyage (n)"; Duplicate is on the list page --%>
            <div class="vp-field" ng-if="isEdit">
                <label>Version</label>
                <div class="vp-version-cell">
                    <strong>{{ versionName() }}</strong>
                    <span ng-if="vesselSummary.finalVersion" class="label label-success"
                          title="{{ vesselSummary.finalizedBy ? 'Finalized by ' + vesselSummary.finalizedBy + ' on ' + vesselSummary.finalizedDate : '' }}">Final</span>
                    <button type="button" class="btn btn-xs btn-success" ng-if="!vesselSummary.finalVersion" ng-click="finalizeVersion()"
                            title="Performance Tracker and Agent Forecast will use this version">
                        <i class="fa fa-check"></i> Mark as Final
                    </button>
                </div>
            </div>
        </div>

        <%-- column 2: the service - read from the voyage itself --%>
        <div class="col-sm-4">
            <div class="vp-field">
                <label>Service</label>
                <input type="text" class="form-control input-sm" readonly
                       ng-value="voyageInfo ? (voyageInfo.serviceName || voyageInfo.serviceCode) : ''"
                       placeholder="Voyage not found">
            </div>
            <div class="vp-field">
                <label>Service Type</label>
                <select class="form-control input-sm" ng-model="vesselSummary.serviceType"
                        ng-options="t.id as t.text for t in serviceTypes"></select>
            </div>
            <div class="vp-field">
                <label>Voyage Status</label>
                <input type="text" class="form-control input-sm" readonly
                       ng-value="voyageInfo ? (voyageInfo.voyageStatus + (voyageInfo.voyageDate ? ' - from ' + voyageInfo.voyageDate : '')) : ''">
            </div>
        </div>

        <%-- column 3: days, hire and capacity --%>
        <div class="col-sm-4">
            <div class="vp-field">
                <label>R/V Days F / A</label>
                <div class="vp-field-group">
                    <input type="text" class="form-control input-sm vp-proforma text-right" ng-model="vesselSummary.rvdays" readonly
                           title="Proforma: sea days + port days of the port grid">
                    <%-- read-only once Voyage Details or the port reports give the actual --%>
                    <input type="number" class="form-control input-sm text-right vp-actual" ng-model="vesselSummary.actRvdays"
                           ng-readonly="actualsInfo.rvDaysLoaded"
                           title="{{actualsInfo.costingLoaded ? 'Voyage Details: completion - commencement' : (actualsInfo.rvDaysLoaded ? 'So far, from the port reports' : 'No data yet - key the actual')}}">
                    <span class="vp-field-var" ng-class="varClass(varCost(vesselSummary.rvdays, vesselSummary.actRvdays))">
                        {{ varCost(vesselSummary.rvdays, vesselSummary.actRvdays) | number:2 }}</span>
                </div>
            </div>
            <div class="vp-field">
                <label>Charter Hire / Day</label>
                <%-- same trailing slot as the rows above and below, so the boxes end in line --%>
                <div class="vp-field-group">
                    <input type="text" class="form-control input-sm text-right" ng-model="vesselSummary.charter_hire">
                    <span class="vp-field-unit">USD</span>
                </div>
            </div>
            <div class="vp-field">
                <label>Effective TEU @ 14 MT</label>
                <div class="vp-field-group">
                    <input type="text" class="form-control input-sm text-right" ng-model="vesselSummary.eff_teu">
                    <input type="text" class="form-control input-sm text-right" ng-model="vesselSummary.eff_teu_weight" readonly>
                    <span class="vp-field-unit">Tons</span>
                </div>
            </div>
        </div>
    </div>

    <%-- the rotation planned and the rotation actually called --%>
    <div class="vp-field vp-field-wide">
        <label>POC - Forecast</label>
        <div class="vp-field-group">
            <input type="text" class="form-control input-sm vp-proforma" ng-model="vesselSummary.poc" readonly>
            <button ng-click="addPorts()" class="btn btn-sm btn-primary" style="background-color: red;" title="Ports of call">
                <i class="fa fa-list-alt"></i>
            </button>
            <button ng-click="adddetails(service)" class="btn btn-sm btn-primary" type="button" title="Voyage Details"
                    style="background-color: rgb(51, 51, 51);">
                <i class="fa fa-list-alt"></i>
            </button>
        </div>
    </div>
    <div class="vp-field vp-field-wide">
        <label>POC - Actuals</label>
        <input type="text" class="form-control input-sm vp-actual" ng-model="vesselSummary.actPoc" readonly
               placeholder="{{ actualsInfo.portTimesLoaded ? '' : 'No port calls reported yet' }}">
    </div>
</div>

<%-- Summary: forecast, actual and variance on one line per item. Round off cost, Total Ops Cost
     and Forecasted Gross Profit were removed on 26-Oct-2026 (MOTKT05102026944) - total cost,
     slot cost and P&L now all come from the cost lines themselves. --%>
<div class="row m-t-md" style="text-align: left;">
    <div class="col-sm-7">
        <h4>Summary
            <a href="" class="vp-calc-toggle" ng-click="showCalc = !showCalc" title="How it's calculated">
                <i class="fa fa-info-circle"></i></a>
        </h4>
        <%-- the calculation note opens from the info icon, so it takes no room until asked for --%>
        <div class="vp-calc-note" ng-show="showCalc">
            <b>How it's calculated</b>
            <a href="" class="pull-right text-muted" ng-click="showCalc = false" title="Close"><i class="fa fa-times"></i></a><br>
            Total cost = port charge + bunker + EWRI + misc + others + charter hire<br>
            Actual costs = entries posted in the ledger for the voyage (0 until posted), grouped as in the Voyage Profitability Report:
            port charge = port expenses (less the misc heads) + agency fees + container commission, bunker = fuel oil consumption,
            EWRI = war risk expenses, misc = misc. port expenses + misc. operations + upgrading and misc. + miscellaneous expenses,
            charter hire, others = every other expense head<br>
            Net revenue = invoices - credit notes<br>
            P&amp;L = net revenue - total cost<br>
            Slot cost / TEU = total cost / effective TEU<br>
            R/V slot cost = (total cost + target G.P) / effective TEU<br>
            Variance: green = better than forecast, red = worse. Negative amounts show in red.
        </div>
        <div class="table-responsive">
            <table class="table table-striped b-t b-light vp-summary-table" style="width: 100%;">
                <thead style="background-color: #00bfbf; color: white;">
                    <tr>
                        <th style="width: 40%;">Particulars</th>
                        <th class="text-center">Forecast</th>
                        <th class="text-center">Actual</th>
                        <th class="text-center" style="width: 16%;">Variance</th>
                    </tr>
                </thead>
                <tbody>
                    <tr>
                        <td>Port charge</td>
                        <td class="text-right vp-proforma">{{ getVoyageTotal('portCharge') | currency:'$' }}</td>
                        <td class="text-right vp-actual">{{ getPortChargeAct() | currency:'$' }}</td>
                        <td class="text-right" ng-class="varClass(varCost(getVoyageTotal('portCharge'), getPortChargeAct()))">
                            <strong>{{ varCost(getVoyageTotal('portCharge'), getPortChargeAct()) | currency:'$' }}</strong></td>
                    </tr>
                    <tr class="vp-breakdown-row">
                        <td>Port expenses + agency fees + container commission (ledger)</td>
                        <td></td>
                        <td class="text-right">{{ ledgerActual('portExpense') | number:2 }} + {{ ledgerActual('agency') | number:2 }} + {{ ledgerActual('commission') | number:2 }}</td>
                        <td></td>
                    </tr>
                    <tr>
                        <td>Bunker</td>
                        <td class="text-right vp-proforma">{{ getBunkerCost() | currency:'$' }}</td>
                        <td class="text-right vp-actual">{{ getBunkerCostAct() | currency:'$' }}</td>
                        <td class="text-right" ng-class="varClass(varCost(getBunkerCost(), getBunkerCostAct()))">
                            <strong>{{ varCost(getBunkerCost(), getBunkerCostAct()) | currency:'$' }}</strong></td>
                    </tr>
                    <%-- EWRI on its own line (02-Nov-2026); Others is every other expense head --%>
                    <tr>
                        <td>EWRI
                            <small class="text-muted">(war risk expenses)</small></td>
                        <td><input type="number" class="form-control input-sm text-right vp-proforma" ng-model="vesselSummary.ewri"></td>
                        <td class="text-right vp-actual">{{ getEwriAct() | currency:'$' }}</td>
                        <td class="text-right" ng-class="varClass(varCost(vesselSummary.ewri, getEwriAct()))">
                            <strong>{{ varCost(vesselSummary.ewri, getEwriAct()) | currency:'$' }}</strong></td>
                    </tr>
                    <%-- Misc on its own line (12-Nov-2026); actual = the four misc ledger heads only --%>
                    <tr>
                        <td>Misc
                            <small class="text-muted">(misc. port, operations, upgrading and misc. expenses)</small></td>
                        <td><input type="number" class="form-control input-sm text-right vp-proforma" ng-model="vesselSummary.misc"></td>
                        <td class="text-right vp-actual">{{ getMiscAct() | currency:'$' }}</td>
                        <td class="text-right" ng-class="varClass(varCost(vesselSummary.misc, getMiscAct()))">
                            <strong>{{ varCost(vesselSummary.misc, getMiscAct()) | currency:'$' }}</strong></td>
                    </tr>
                    <tr>
                        <td>Others
                            <small class="text-muted">(survey and other ledger expenses)</small></td>
                        <td><input type="number" class="form-control input-sm text-right vp-proforma" ng-model="vesselSummary.otherCharge"></td>
                        <td class="text-right vp-actual">{{ getOtherChargeAct() | currency:'$' }}</td>
                        <td class="text-right" ng-class="varClass(varCost(vesselSummary.otherCharge, getOtherChargeAct()))">
                            <strong>{{ varCost(vesselSummary.otherCharge, getOtherChargeAct()) | currency:'$' }}</strong></td>
                    </tr>
                    <tr>
                        <td>Charter hire</td>
                        <td class="text-right vp-proforma">{{ getTtlHire() | currency:'$' }}</td>
                        <td class="text-right vp-actual">{{ getTtlHireAct() | currency:'$' }}</td>
                        <td class="text-right" ng-class="varClass(varCost(getTtlHire(), getTtlHireAct()))">
                            <strong>{{ varCost(getTtlHire(), getTtlHireAct()) | currency:'$' }}</strong></td>
                    </tr>
                    <tr class="vp-total-line">
                        <td><strong>Total cost</strong></td>
                        <td class="text-right vp-proforma" ng-class="{'vp-neg': getTotalExpense() < 0}"><strong>{{ getTotalExpense() | currency:'$' }}</strong></td>
                        <td class="text-right vp-actual" ng-class="{'vp-neg': getTotalExpenseAct() < 0}"><strong>{{ getTotalExpenseAct() | currency:'$' }}</strong></td>
                        <td class="text-right" ng-class="varClass(varCost(getTotalExpense(), getTotalExpenseAct()))">
                            <strong>{{ varCost(getTotalExpense(), getTotalExpenseAct()) | currency:'$' }}</strong></td>
                    </tr>
                    <tr>
                        <td>Revenue</td>
                        <td class="text-right vp-proforma">{{ getTotal('revenue') | currency:'$' }}</td>
                        <td class="text-right vp-actual">{{ getRevenueGrossAct() | currency:'$' }}</td>
                        <td></td>
                    </tr>
                    <tr class="vp-breakdown-row">
                        <td>Less credit notes</td>
                        <td></td>
                        <td class="text-right">{{ -getCreditNoteAct() | currency:'$' }}</td>
                        <td></td>
                    </tr>
                    <%-- revenue is favourable when the actual beats the forecast: actual - forecast --%>
                    <tr class="vp-total-line">
                        <td><strong>Net revenue</strong></td>
                        <td class="text-right vp-proforma" ng-class="{'vp-neg': getTotal('revenue') < 0}"><strong>{{ getTotal('revenue') | currency:'$' }}</strong></td>
                        <td class="text-right vp-actual" ng-class="{'vp-neg': getTotalActual('revenue') < 0}"><strong>{{ getTotalActual('revenue') | currency:'$' }}</strong></td>
                        <td class="text-right" ng-class="varClass(varRevenue(getTotal('revenue'), getTotalActual('revenue')))">
                            <strong>{{ varRevenue(getTotal('revenue'), getTotalActual('revenue')) | currency:'$' }}</strong></td>
                    </tr>
                    <tr class="vp-total-line">
                        <td><strong>P&amp;L</strong></td>
                        <%-- profit green, loss red - in both columns, not only in the variance --%>
                        <td class="text-right" ng-class="plClass(getPlForecast())"><strong>{{ getPlForecast() | currency:'$' }}</strong></td>
                        <td class="text-right" ng-class="plClass(getPlActual())"><strong>{{ getPlActual() | currency:'$' }}</strong></td>
                        <td class="text-right" ng-class="varClass(varRevenue(getPlForecast(), getPlActual()))">
                            <strong>{{ varRevenue(getPlForecast(), getPlActual()) | currency:'$' }}</strong></td>
                    </tr>
                    <tr>
                        <td>Slot cost / TEU</td>
                        <td class="text-right vp-proforma">{{ getSlotCost() | currency:'$' }}</td>
                        <td class="text-right vp-actual">{{ getSlotCostAct() | currency:'$' }}</td>
                        <td class="text-right" ng-class="varClass(varCost(getSlotCost(), getSlotCostAct()))">
                            <strong>{{ varCost(getSlotCost(), getSlotCostAct()) | currency:'$' }}</strong></td>
                    </tr>
                </tbody>
            </table>
        </div>
    </div>

    <%-- forecast vs actual bars beside the Summary --%>
    <div class="col-sm-5">
        <h4>Forecast vs actual</h4>
        <div class="vp-chart-legend">
            <span><i class="vp-chart-swatch vp-bar-f"></i> F = forecast</span>
            <span><i class="vp-chart-swatch vp-bar-a"></i> A = actual</span>
        </div>
        <div class="vp-chart-group" ng-repeat="group in chartGroups">
            <div class="vp-chart-title">{{ group.title }}</div>
            <div class="vp-chart-row" ng-repeat="item in group.items">
                <span class="vp-chart-label">{{ item.label }}</span>
                <div class="vp-chart-bars">
                    <div class="vp-chart-line">
                        <span class="vp-chart-key">F</span>
                        <div class="vp-chart-bar vp-bar-f" ng-style="{ width: (chartWidth(group, item, 'f') * 0.7) + '%' }"></div>
                        <span class="vp-chart-value" ng-class="{'vp-neg': chartValue(item, 'f') < 0}">{{ chartValue(item, 'f') | number:0 }}</span>
                    </div>
                    <div class="vp-chart-line">
                        <span class="vp-chart-key">A</span>
                        <div class="vp-chart-bar vp-bar-a" ng-style="{ width: (chartWidth(group, item, 'a') * 0.7) + '%' }"></div>
                        <span class="vp-chart-value" ng-class="{'vp-neg': chartValue(item, 'a') < 0}">{{ chartValue(item, 'a') | number:0 }}</span>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>

<%-- ================= PORT CALLS (collapsible) ================= --%>
<div class="vp-section">
    <div class="vp-section-head" ng-click="sec.ports = !sec.ports">
        <i class="fa" ng-class="sec.ports ? 'fa-chevron-down' : 'fa-chevron-right'"></i> Port calls
        <small>&middot; arrival, departure, distance, speed, sea and port days per call</small>
    </div>
    <div class="vp-section-body" ng-show="sec.ports">
<%-- Main Voyage Details Table --%>
<div class="row">
    <div class="col-sm-12">
        <div class="table-responsive">
            <table class="table table-striped b-t b-light" style="width: 100%; table-layout: auto;">
                <thead style="background-color: #00bfbf; color: white;">
                    <tr>
                        <th class="text-center">No</th>
                        <th class="text-center">Category</th>
                        <th class="text-center">Port Name</th>
                        <th class="text-center">Distance</th>
                        <th class="text-center">ECA</th>
                        <th class="text-center">Weather(%)</th>
                        <th class="text-center">Speed</th>
                        <th class="text-center">Sea day</th>
                        <th class="text-center">Port day</th>
                        <th class="text-center">Port charge</th>
                        <th class="text-center">Arrival</th>
                        <th class="text-center">Departure</th>
                        <th class="text-center" style="min-width: 180px;">Ops Remarks</th>
                    </tr>
                </thead>
                <tbody>
                    <%-- Proforma line - the plan --%>
                    <tr ng-repeat-start="row in vesselVoyageDetails">
                        <td class="text-center" rowspan="2">{{ $index + 1 }}</td>
                        <td class="vp-proforma"><strong>Proforma</strong></td>
                        <td rowspan="2"><input type="text" class="form-control text-left" ng-model="row.portName" readonly ></td>
                        <td><input type="number" class="form-control text-right vp-proforma" ng-model="row.distance" readonly ></td>
                        <td><input type="number" class="form-control text-right vp-proforma" ng-model="row.eca" readonly></td>
                        <td><input type="number" class="form-control text-right vp-proforma" ng-model="row.weather" readonly></td>
                        <td><input type="number" class="form-control text-right vp-proforma" ng-model="row.speed" readonly></td>
                        <td><input type="number" class="form-control text-right vp-proforma" ng-model="row.seadays" readonly ></td>
                        <td><input type="number" class="form-control text-right vp-proforma" ng-model="row.portdays" readonly></td>
                        <td><input type="number" class="form-control text-right vp-proforma" ng-model="row.portCharge" readonly></td>
                    <td>
    <div class="input-group">
        <input type="text"
               class="form-control vp-proforma"
               id="arrivalInput{{$index}}"
               ng-model="row.arrival"
               ng-init="initDatePicker($index)"
               ng-readonly="$index > 0">
        <span class="input-group-addon">
            <span class="glyphicon glyphicon-calendar"></span>
        </span>
    </div>
</td>

<td>
    <input type="text" class="form-control text-right vp-proforma"
           ng-model="row.departure"
           readonly >
</td>
                        <%-- one remark per call, spanning its proforma and actual lines --%>
                        <td rowspan="2" style="vertical-align: middle;">
                            <textarea class="form-control input-sm" rows="2" maxlength="500"
                                      ng-model="row.remarks" placeholder="Ops remarks"></textarea>
                        </td>
                    </tr>
                    <%-- Actual line - keyed, except arrival / departure which come from
                         the arrival & departure reports once the vessel has sailed --%>
                    <tr ng-repeat-end>
                        <td class="vp-actual"><strong>Actual</strong>
                            <%-- the closing call is read from the next voyage's first arrival --%>
                            <div ng-if="$last && row.actArrival && !row.actDeparture" class="text-muted" style="font-size: 10px;">
                                end call{{ row.actEndCallPort ? ' at ' + row.actEndCallPort : '' }}</div></td>
                        <%-- distance is the standard leg distance from distance_master, speed falls
                             out of it once the real sea days are known; ECA and weather have no
                             source anywhere in the database, so they stay keyed --%>
                        <td><input type="number" class="form-control text-right vp-actual" ng-model="row.actDistance"
                                   ng-readonly="actualsInfo.portTimesLoaded"></td>
                        <td><input type="number" class="form-control text-right vp-actual" ng-model="row.actEca"></td>
                        <td><input type="number" class="form-control text-right vp-actual" ng-model="row.actWeather"></td>
                        <td><input type="number" class="form-control text-right vp-actual" ng-model="row.actSpeed"
                                   ng-readonly="actualsInfo.portTimesLoaded"></td>
                        <%-- sea day / port day are worked out from the berthing and sailing times,
                             so they lock as soon as the reports exist --%>
                        <td><input type="number" class="form-control text-right vp-actual" ng-model="row.actSeadays"
                                   ng-readonly="actualsInfo.portTimesLoaded"></td>
                        <td><input type="number" class="form-control text-right vp-actual" ng-model="row.actPortdays"
                                   ng-readonly="actualsInfo.portTimesLoaded"></td>
                        <%-- port charge per call is not captured anywhere in Marsa - always keyed --%>
                        <td><input type="number" class="form-control text-right vp-actual" ng-model="row.actPortCharge"></td>
                        <td><input type="text" class="form-control vp-actual" ng-model="row.actArrival"
                                   ng-readonly="actualsInfo.portTimesLoaded"></td>
                        <td><input type="text" class="form-control text-right vp-actual" ng-model="row.actDeparture"
                                   ng-readonly="actualsInfo.portTimesLoaded"></td>
                    </tr>

                      <tr ng-if="vesselVoyageDetails.length > 0" class="vp-proforma">

                        <td class="text-center" colspan="2"><strong>Total - Proforma</strong></td>
                        <td></td>
                        <td class="text-center" id="TotDist">{{ getVoyageTotal ('distance') | number:2 }}</td>
                        <td class="text-center" id="TotEca">{{ getVoyageTotal ('eca') | number:2 }}</td>
                        <td class="text-center" id="AvgWeather">
					         {{ getVoyageAverage('weather') | number:2 }}%
					    </td>

					    <td class="text-center" id="AvgSpeed">
					         {{ getVoyageAverage('speed') | number:2 }}
					    </td>
                        <td class="text-center" id="TotSeaDay">{{ getVoyageTotal ('seadays') | number:2 }}</td>
                        <td class="text-center" id="TotportDay">{{ getVoyageTotal  ('portdays') | number:2 }}</td>
                        <td class="text-center" id="TotportCharge">{{ getVoyageTotal ('portCharge') | number:2 }}</td>
                        <td></td>
                        <td></td>
                        <td></td>
                    </tr>

                      <tr ng-if="vesselVoyageDetails.length > 0" class="vp-actual">
                        <td class="text-center" colspan="2"><strong>Total - Actual</strong></td>
                        <td></td>
                        <td class="text-center">{{ getVoyageTotal ('actDistance') | number:2 }}</td>
                        <td class="text-center">{{ getVoyageTotal ('actEca') | number:2 }}</td>
                        <td class="text-center">{{ getVoyageAverage('actWeather') | number:2 }}%</td>
                        <td class="text-center">{{ getVoyageAverage('actSpeed') | number:2 }}</td>
                        <td class="text-center">{{ getVoyageTotal ('actSeadays') | number:2 }}</td>
                        <td class="text-center">{{ getVoyageTotal ('actPortdays') | number:2 }}</td>
                        <td class="text-center" title="Keyed per port - the Summary uses the Voyage Costing figure once the voyage is costed">
                            {{ getVoyageTotal ('actPortCharge') | number:2 }}
                            <div class="text-muted" style="font-size: 10px;" ng-if="actualsInfo.portCostLoaded">keyed, info only</div></td>
                        <td></td>
                        <td></td>
                        <td></td>
                    </tr>

                      <tr ng-if="vesselVoyageDetails.length > 0" class="vp-variance-row">
                        <td class="text-center" colspan="2"><strong>Total - Variance</strong></td>
                        <td></td>
                        <td class="text-center" ng-class="varClass(varCost(getVoyageTotal('distance'), getVoyageTotal('actDistance')))">{{ varCost(getVoyageTotal('distance'), getVoyageTotal('actDistance')) | number:2 }}</td>
                        <td class="text-center" ng-class="varClass(varCost(getVoyageTotal('eca'), getVoyageTotal('actEca')))">{{ varCost(getVoyageTotal('eca'), getVoyageTotal('actEca')) | number:2 }}</td>
                        <td class="text-center" ng-class="varClass(varCost(getVoyageAverage('weather'), getVoyageAverage('actWeather')))">{{ varCost(getVoyageAverage('weather'), getVoyageAverage('actWeather')) | number:2 }}%</td>
                        <td class="text-center" ng-class="varClass(varCost(getVoyageAverage('speed'), getVoyageAverage('actSpeed')))">{{ varCost(getVoyageAverage('speed'), getVoyageAverage('actSpeed')) | number:2 }}</td>
                        <td class="text-center" ng-class="varClass(varCost(getVoyageTotal('seadays'), getVoyageTotal('actSeadays')))">{{ varCost(getVoyageTotal('seadays'), getVoyageTotal('actSeadays')) | number:2 }}</td>
                        <td class="text-center" ng-class="varClass(varCost(getVoyageTotal('portdays'), getVoyageTotal('actPortdays')))">{{ varCost(getVoyageTotal('portdays'), getVoyageTotal('actPortdays')) | number:2 }}</td>
                        <td class="text-center" ng-class="varClass(varCost(getVoyageTotal('portCharge'), getVoyageTotal('actPortCharge')))">{{ varCost(getVoyageTotal('portCharge'), getVoyageTotal('actPortCharge')) | number:2 }}</td>
                        <td></td>
                        <td></td>
                        <td></td>
                    </tr>
                </tbody>
            </table>
        </div>
    </div>
</div>
    </div>
</div>

<%-- ================= BUNKER (collapsible) ================= --%>
<div class="vp-section">
    <div class="vp-section-head" ng-click="sec.bunker = !sec.bunker">
        <i class="fa" ng-class="sec.bunker ? 'fa-chevron-down' : 'fa-chevron-right'"></i> Bunker
        <small>&middot; R/V consumption, and consumption and price at sea and in port</small>
    </div>
    <div class="vp-section-body" ng-show="sec.bunker">
<div class="row m-t-md">
    <div class="col-sm-6">
        <h4>R/V Bunker Consumption</h4>
        <div class="table-responsive">
            <table class="table table-striped b-t b-light" style="width: 100%;">
                <thead style="background-color: #00bfbf; color: white;">
                    <tr>
                        <th></th>
                        <th class="text-center">Quantity</th>
                        <th class="text-center" style="width: 50px;">UOM</th>
                        <th class="text-center" style="width: 100px;">Variance</th>
                    </tr>
                </thead>
                <tbody>
                    <tr class="vp-proforma">
                        <td>VLSFO Cons. - Proforma</td>
                        <td><input type="text" id="VLSFOCons"class="form-control text-right vp-proforma" ng-value="getVlsoCons() | number:2" readonly
 ></td>
                        <td>MT</td>
                        <td rowspan="2" class="text-right" style="vertical-align: middle;"
                            ng-class="varClass(varCost(getVlsoCons(), getVlsoConsAct()))">
                            <strong>{{ varCost(getVlsoCons(), getVlsoConsAct()) | number:2 }}</strong>
                        </td>
                    </tr>
                    <tr class="vp-actual">
                        <td>VLSFO Cons. - Actuals</td>
                        <td><input type="text" class="form-control text-right vp-actual" ng-value="getVlsoConsAct() | number:2" readonly ></td>
                        <td>MT</td>
                    </tr>
                    <tr class="vp-proforma">
                        <td>MGO Cons. - Proforma</td>
                        <td><input type="text" id="MGOCons" class="form-control text-right vp-proforma" ng-value="getMgoCons() | number:2" readonly  ></td>
                        <td>MT</td>
                        <td rowspan="2" class="text-right" style="vertical-align: middle;"
                            ng-class="varClass(varCost(getMgoCons(), getMgoConsAct()))">
                            <strong>{{ varCost(getMgoCons(), getMgoConsAct()) | number:2 }}</strong>
                        </td>
                    </tr>
                    <tr class="vp-actual">
                        <td>MGO Cons. - Actuals</td>
                        <td><input type="text" class="form-control text-right vp-actual" ng-value="getMgoConsAct() | number:2" readonly  ></td>
                        <td>MT</td>
                    </tr>
                </tbody>
            </table>
        </div>
    </div>

    <div class="col-sm-6">
        <h4>Bunker consumption and price (Leg & Port)</h4>
        <div class="table-responsive">
            <table class="table table-striped b-t b-light" style="width: 100%;">
                <thead>
                    <tr style="background-color: #00bfbf; color: white;">
                        <th></th>
                        <th class="text-center">SEA</th>
                        <th class="text-center">PORT</th>
                        <th class="text-center">PRICE</th>
                    </tr>
                </thead>
                <tbody>
                    <tr class="vp-proforma">
                        <td>VLSFO - Proforma</td>
                        <td><input type="number" id="VlsoSea"class="form-control text-right vp-proforma" ng-model="vesselSummary.vlsoSea" /></td>
                        <td><input type="number" id="VlsoPort" class="form-control text-right vp-proforma" ng-model="vesselSummary.vlsoPort" /></td>
                        <td><input type="number" id="VlsoPrice" class="form-control text-right vp-proforma"ng-model="vesselSummary.vlsoPrice" /></td>
                    </tr>
                    <tr class="vp-actual">
                        <td>VLSFO - Actuals</td>
                        <%-- per-day sea / port burn is not captured; the price is, from bunker_consumption --%>
                        <td><input type="number" class="form-control text-right vp-actual" ng-model="vesselSummary.actVlsoSea" /></td>
                        <td><input type="number" class="form-control text-right vp-actual" ng-model="vesselSummary.actVlsoPort" /></td>
                        <td><input type="number" class="form-control text-right vp-actual" ng-model="vesselSummary.actVlsoPrice"
                                   ng-readonly="actualsInfo.bunkerLoaded" /></td>
                    </tr>
                    <tr class="vp-variance-row">
                        <td>VLSFO - Variance</td>
                        <td class="text-right" ng-class="varClass(varCost(vesselSummary.vlsoSea, vesselSummary.actVlsoSea))">{{ varCost(vesselSummary.vlsoSea, vesselSummary.actVlsoSea) | number:2 }}</td>
                        <td class="text-right" ng-class="varClass(varCost(vesselSummary.vlsoPort, vesselSummary.actVlsoPort))">{{ varCost(vesselSummary.vlsoPort, vesselSummary.actVlsoPort) | number:2 }}</td>
                        <td class="text-right" ng-class="varClass(varCost(vesselSummary.vlsoPrice, vesselSummary.actVlsoPrice))">{{ varCost(vesselSummary.vlsoPrice, vesselSummary.actVlsoPrice) | number:2 }}</td>
                    </tr>
                    <tr class="vp-proforma">
                        <td>MGO - Proforma</td>
                        <td><input type="number" id="MgoSea" class="form-control text-right vp-proforma" ng-model="vesselSummary.mgoSea" /></td>
                        <td><input type="number" id="MgoPort" class="form-control text-right vp-proforma" ng-model="vesselSummary.mgoPort" /></td>
                        <td><input type="number" id="MgoPrice" class="form-control text-right vp-proforma" ng-model="vesselSummary.mgoPrice" /></td>
                    </tr>
                    <tr class="vp-actual">
                        <td>MGO - Actuals</td>
                        <td><input type="number" class="form-control text-right vp-actual" ng-model="vesselSummary.actMgoSea" /></td>
                        <td><input type="number" class="form-control text-right vp-actual" ng-model="vesselSummary.actMgoPort" /></td>
                        <td><input type="number" class="form-control text-right vp-actual" ng-model="vesselSummary.actMgoPrice"
                                   ng-readonly="actualsInfo.bunkerLoaded" /></td>
                    </tr>
                    <tr class="vp-variance-row">
                        <td>MGO - Variance</td>
                        <td class="text-right" ng-class="varClass(varCost(vesselSummary.mgoSea, vesselSummary.actMgoSea))">{{ varCost(vesselSummary.mgoSea, vesselSummary.actMgoSea) | number:2 }}</td>
                        <td class="text-right" ng-class="varClass(varCost(vesselSummary.mgoPort, vesselSummary.actMgoPort))">{{ varCost(vesselSummary.mgoPort, vesselSummary.actMgoPort) | number:2 }}</td>
                        <td class="text-right" ng-class="varClass(varCost(vesselSummary.mgoPrice, vesselSummary.actMgoPrice))">{{ varCost(vesselSummary.mgoPrice, vesselSummary.actMgoPrice) | number:2 }}</td>
                    </tr>
                </tbody>
            </table>
        </div>
    </div>


</div>
    </div>
</div>

<%-- ================= GP & SLOT COST (collapsible) =================
     Forecast cost only: R/V slot cost = (total cost + target G.P) / effective TEU, and each
     leg's minimum slot rate = that slot cost x the leg's share of the rotation distance. --%>
<div class="vp-section">
    <div class="vp-section-head" ng-click="sec.gp = !sec.gp">
        <i class="fa" ng-class="sec.gp ? 'fa-chevron-down' : 'fa-chevron-right'"></i> GP &amp; Slot cost
        <small>&middot; break-even to 1,000,000 G.P, and the minimum slot rate per leg</small>
    </div>
    <div class="vp-section-body" ng-show="sec.gp">
        <div class="row" style="text-align: left;">
            <div class="col-sm-2">
                <div class="table-responsive">
                    <table class="table table-striped b-t b-light vp-gp-table vp-gp-compact" style="width: 100%;">
                        <thead>
                            <tr style="background-color: #00bfbf; color: white;">
                                <th>Target G.P</th>
                                <th class="text-center">R/V SLOT COST</th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td>Break-even (0)</td>
                                <td class="text-right">{{ getSlotCost() | number:2 }}</td>
                            </tr>
                            <tr ng-repeat="gp in gpLevels">
                                <td class="text-right">{{ gp | number:0 }}</td>
                                <td class="text-right">{{ getRvSlotCost(gp) | number:2 }}</td>
                            </tr>
                            <tr>
                                <td><strong>This forecast: <span ng-class="{'vp-neg': getPlForecast() < 0}">{{ getPlForecast() | number:0 }}</span></strong></td>
                                <td class="text-right"><strong>{{ getRvSlotCost(getPlForecast()) | number:2 }}</strong></td>
                            </tr>
                        </tbody>
                    </table>
                </div>
            </div>

            <%-- one row per leg (was one column per leg) --%>
            <div class="col-sm-10">
                <div class="vp-sector-head">
                    <b>Sectorial Percentage &amp; Slot cost</b>
                    <span class="pull-right">
                        <button type="button" class="btn btn-xs btn-primary" ng-click="addSectorColumn()">
                            <i class="fa fa-plus"></i> Add Leg
                        </button>
                        <button type="button" class="btn btn-xs btn-danger" ng-click="removeSectorColumn()" ng-if="sectorLegs.length > 0">
                            <i class="fa fa-minus"></i> Remove Leg
                        </button>
                    </span>
                </div>
                <div class="rpt-scroll">
                    <table class="table table-bordered table-condensed rpt-table vp-sector-rows">
                        <thead>
                            <tr>
                                <th>Dir.</th>
                                <th>Leg (POL - POD)</th>
                                <th>%</th>
                                <th>Break-even</th>
                                <th ng-repeat="gp in gpLevels">{{ gp / 1000 | number:0 }}K G.P</th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr ng-repeat="s in sectorLegs">
                                <td>
                                    <select class="form-control input-sm" ng-model="s.direction">
                                        <option value="WB">WB</option>
                                        <option value="EB">EB</option>
                                        <option value="NB">NB</option>
                                        <option value="SB">SB</option>
                                    </select>
                                </td>
                                <td>
                                    <div class="vp-leg-pick">
                                        <select class="form-control input-sm" ng-model="s.polIndex"
                                                ng-options="idx*1 as ((idx*1 + 1) + '. ' + row.portName) for (idx, row) in vesselVoyageDetails"
                                                ng-change="validateAndCalculateLeg(s)">
                                            <option value="">--Select--</option>
                                        </select>
                                        <span>-</span>
                                        <select class="form-control input-sm" ng-model="s.podIndex"
                                                ng-options="idx*1 as ((idx*1 + 1) + '. ' + row.portName) for (idx, row) in vesselVoyageDetails"
                                                ng-change="validateAndCalculateLeg(s)">
                                            <option value="">--Select--</option>
                                        </select>
                                    </div>
                                </td>
                                <td class="num">{{ s.calculatedPercent }}</td>
                                <td class="num">{{ getLegRate(s, null) | number:2 }}</td>
                                <td class="num" ng-repeat="gp in gpLevels">{{ getLegRate(s, gp) | number:2 }}</td>
                            </tr>
                            <tr ng-if="!sectorLegs.length">
                                <td colspan="{{ 4 + gpLevels.length }}" class="text-center text-muted">No legs - use Add Leg.</td>
                            </tr>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>
</div>

<br>
<br>

		</div>
		</tab>
	
	
	<tab heading="{{tabs[1].title}}" select="openReport('')">
    <style>
    .container { display: flex; flex-direction: column; gap: 20px; background-color: #fff; padding: 15px 5px; width: 100%;  max-width: 100%; overflow-x: auto; }
    .table-row { display: flex; gap: 5px; align-items: flex-start; }
    table { border-collapse: collapse; background-color: white; border: 1px solid #000; }
    th, td { border: 1px solid #000; padding: 2px 4px; text-align: center; font-size: 11px; white-space: nowrap; }
    
    .main-header { background-color: #3a7bd5; color: white; font-weight: bold; }
    .sub-header { background-color: #6a9de3; color: white; }
    .percent-row td { background-color: #f2f7fc; color: #0000FF; font-weight: bold; }
    .total-loading-header { background-color: #4CAF50 !important; color: white; }
    .total-revenue-header { background-color: #FF9800 !important; color: white; }
    .total-row-footer { background-color: #eee; font-weight: bold; }
    
.matrix-input {
    width: 100% !important;
    box-sizing: border-box;
    height: 24px;         
    font-size: 11px;      
    padding: 2px;
    border: 1px solid #ccc;
    text-align: center;
}

.diagonal-hidden {
    background-color: #f2f2f2 !important;
}
.diagonal-hidden .main-header {
    background-color: #999 !important;
}
.diagonal-hidden input {
    background-color: #eee;
    /* keep the border box, just make it invisible - removing it changes the
       input's width and the column edges stop matching the rows below */
    border: 1px solid transparent !important;
    pointer-events: none;
    color: transparent;
}
    
   .matrix-input {
    width: 100% !important;   
    box-sizing: border-box;   
    height: 24px;         
    font-size: 11px;      
    padding: 2px;
    border: 1px solid #ccc;
    text-align: center;
    display: block;
}
    
    .matrix-input:focus {
        outline: 1px solid #3a7bd5;
        border-color: #3a7bd5;
        background-color: #ffffee;
    }
  
  /*   sticky field */
       .table-row table:first-child {
    position: sticky;
    left: 0;
    z-index: 2;
    box-shadow: 2px 0 5px rgba(0,0,0,0.1);
}
    
   .table-row table {
    table-layout: fixed;
    border-collapse: collapse;
}

/*
 * A fixed-layout table whose width does not equal the sum of its columns makes the
 * browser share out the surplus, and the column edges stop lining up row to row.
 * Each table is therefore exactly (number of columns x 65px).
 */
.table-row table:not(:first-child) {
    width: 260px;          /* matrix block: TEUS + TON + RATE + REVENUE */
    min-width: 260px;
}

.table-row table:not(:first-child) th,
.table-row table:not(:first-child) td {
    width: 65px;
}

.table-row table.row-total-table {
    width: 195px;          /* TEUS + TON + REVENUE */
    min-width: 195px;
}

/* the label column (POL/POD + STATUS, or TOTAL + band) is the same width on every row,
   so the TOTAL row's port columns sit under the port columns above */
.table-row table.ms-label-table {
    width: 150px;
    min-width: 150px;
}
.table-row table.ms-label-table th,
.table-row table.ms-label-table td {
    width: 75px;
    white-space: normal;
}

.table-row table.remarks-table {
    width: 240px;
    min-width: 240px;
}

.table-row {
    display: flex;
    flex-wrap: nowrap; 
    align-items: flex-start;
    gap: 5; /* Set to 0 if you want them to look like one continuous table */
}
.comparison-table th, .comparison-table td {
    width: 65px;
    min-width: 65px;
    border: 1px solid #000;
}

.text-danger {
    color: red;
    font-weight: bold;
}


.percent-label, .forecast-label {
    text-transform: uppercase;
    font-size: 11px;
}

/*
 * Each POL block is a row of separate tables sitting side by side, so their rows
 * only line up if every row is pinned to the same height. Without this the label
 * column drifts further out of step with the values on each row down the block.
 */
.table-row table thead tr { height: 20px; }
.table-row table tbody tr { height: 28px; }
.table-row table tr { height: 28px; }

/* pin the cells too - a row only honours its height if no cell inside is taller */
.table-row table thead th { height: 20px; }
.table-row table tbody td,
.table-row table tbody th { height: 28px; }

.table-row table th,
.table-row table td {
    padding: 1px 4px;
    box-sizing: border-box;
    vertical-align: middle;
    line-height: 1.2;
}
/* every input measures the full cell, so its edges sit on the cell edges */
.matrix-input {
    height: 22px !important;
    width: 100% !important;
    box-sizing: border-box !important;
    padding: 1px 2px;
    margin: 0;
    line-height: 1.2;
    border: 1px solid #ccc;
}

/* the label column drove the drift: its cells must measure exactly like a value row */
.percent-label, .forecast-label {
    height: 28px !important;
    padding: 1px 4px !important;
    line-height: 1.2;
}
/* the two header cells span the matrix's two header rows */
.table-row table:first-child thead th { height: 40px; }

.percent-label {
    color: blue; /* Matches the blue text for PERCENT in your image */
    font-weight: bold;
}

.row-total-table {
    width: 195px;
    min-width: 195px;
    table-layout: fixed;
}

.row-total-table td,
.row-total-table th {
    width: 65px;
}

/* --- proforma / actual / variance bands --- */
/* proforma blue, actuals purple - input.form-control out-specifies a bare class,
   so every actual selector has to name the element too */
.vp-proforma, .vp-proforma td, input.vp-proforma { color: #0000CC; }
.vp-actual, .vp-actual td, input.vp-actual, td.vp-actual, .vp-actual input { color: #6A1B9A !important; font-weight: bold; }
.vp-actual-row td, .vp-actual-row input { background-color: #fbf8fe; color: #6A1B9A !important; font-weight: bold; }
.vp-variance-row td { background-color: #f4f6f9; font-weight: bold; }
.vp-pos { color: #1e7e34 !important; }
.vp-neg { color: #c0392b !important; }
.vp-unplanned { background: #fff3cd !important; color: #8a6d1b !important; }

.remarks-table { width: 240px; min-width: 240px; table-layout: fixed; }
.remarks-header { background: #607d8b !important; color: #fff; }
/* one remark spans the block's four bands: 4 rows x 28px */
.remarks-cell { padding: 3px !important; height: 112px; vertical-align: middle; }
.remarks-cell textarea {
    width: 100%;
    box-sizing: border-box;
    height: 104px;
    font-size: 11px;
    padding: 3px;
    border: 1px solid #ccc;
    text-align: left;
    resize: vertical;
}

.vp-unplanned-note {
    font-size: 11px;
    color: #8a6d1b;
    background: #fff3cd;
    border: 1px solid #f0d98c;
    border-radius: 3px;
    padding: 5px 8px;
    margin-top: 8px;
}
    </style>
    
    <div class="top-info" style="margin-bottom: 10px; font-weight: bold;">
        {{vesselSummary.voyageDate}}
        <span style="margin-left:20px;">TEUS: {{vesselSummary.eff_teu}}</span>
        <span style="margin-left:20px;">TON: {{vesselSummary.eff_teu_weight}}</span>
    </div>
    
    <div class="container">
    
        <div class="table-row" ng-repeat="row in dynamicRows">

            <!-- Left Header Table -->
            <table class="ms-label-table">
    <%-- one header row of 40px, matching the two 20px header rows of the matrix tables.
         No rowspan here: the section has a single row, so a span would be invalid. --%>
    <thead>
        <tr class="main-header">
            <th style="vertical-align: middle; height: 40px;">POL/POD</th>
            <th style="vertical-align: middle; height: 40px;">STATUS</th>
        </tr>
    </thead>
    <tbody>
        <tr>
            <td rowspan="4" style="font-weight:bold; background:#f9f9f9; vertical-align: middle;"
                ng-class="{'vp-unplanned': row.code === UNPLANNED_KEY}">
                {{row.code}}
            </td>
            <td class="percent-label">PERCENT</td>
        </tr>
        <tr>
            <td class="forecast-label vp-proforma">Forecast</td>
        </tr>
        <tr>
            <td class="forecast-label vp-actual">Actuals</td>
        </tr>
        <tr>
            <td class="forecast-label">Variance</td>
        </tr>
    </tbody>
</table>


  <!-- Matrix Table -->
   <table ng-repeat="col in portCodes track by $index"
       ng-class="{'diagonal-hidden': row.code === col}">
    <thead>
        <tr class="main-header">
            <th colspan="4">{{col}}</th>
        </tr>
        <tr class="sub-header">
            <th>TEUS</th>
            <th>TON</th>
            <th>RATE</th>
            <th>REVENUE</th>
        </tr>
    </thead>
    <tbody>
        <tr class="percent-row">
            <td><input type="number" ng-model="row.cells[col].teuPercent" ng-change="calculateFromPercent(row, col, 'teu')" class="matrix-input" ng-disabled="row.code === col"></td>
            <td><input type="number" ng-model="row.cells[col].tonPercent" ng-change="calculateFromPercent(row, col, 'ton')" class="matrix-input" ng-disabled="row.code === col"></td>
            <td></td>
            <td></td>
        </tr>
        <tr>
    <td>
        <input type="number" ng-model="row.cells[col].teus"
               ng-change="calculateManual(row, 'teus', col)"
               class="matrix-input vp-proforma" ng-disabled="row.code === col">
    </td>
    <td>
        <input type="number" ng-model="row.cells[col].ton"
               ng-change="calculateManual(row, 'ton', col)"
               class="matrix-input vp-proforma" ng-disabled="row.code === col">
    </td>
    <td>
        <input type="number" ng-model="row.cells[col].rate"
               ng-change="calculateManual(row, 'rate', col)"
               class="matrix-input vp-proforma" ng-disabled="row.code === col">
    </td>
    <td>
        <input type="number" ng-model="row.cells[col].revenue"
               ng-change="calculateManual(row, 'revenue', col)"
               class="matrix-input vp-proforma" ng-disabled="row.code === col">
    </td>
</tr>
        <%-- Sailed figures - loading_summary for TEUS/TON, BL-wise invoice for revenue --%>
        <tr class="vp-actual-row">
            <td>{{row.cells[col].actTeus | number:0}}</td>
            <td>{{row.cells[col].actTon | number:0}}</td>
            <td>{{row.cells[col].actRate | number:0}}</td>
            <td>{{row.cells[col].actRevenue | number:0}}</td>
        </tr>
        <tr class="vp-variance-row">
            <td ng-class="varClass(varCell(row.cells[col], 'teus'))">{{varCell(row.cells[col], 'teus') | number:0}}</td>
            <td ng-class="varClass(varCell(row.cells[col], 'ton'))">{{varCell(row.cells[col], 'ton') | number:0}}</td>
            <td ng-class="varClass(varCell(row.cells[col], 'rate'))">{{varCell(row.cells[col], 'rate') | number:0}}</td>
            <td ng-class="varClass(varCell(row.cells[col], 'revenue'))">{{varCell(row.cells[col], 'revenue') | number:0}}</td>
        </tr>
    </tbody>
</table>

        <!-- Row Totals -->
        <table class="row-total-table">
            <thead>
                <tr>
                    <th class="total-loading-header" colspan="2">TOTAL LOADING</th>
                    <th class="total-revenue-header" rowspan="2">TOTAL REVENUE</th>
                </tr>
                <tr class="sub-header">
                    <th style="background:#a7c8ed; color:#000;">TEUS</th>
                    <th style="background:#a7c8ed; color:#000;">TON</th>
                </tr>
            </thead>
            <tbody>
                <%-- vessel fill on sailing from this port: (loaded here + ROB) / capacity --%>
                <tr class="percent-row">
                    <td ng-class="{'vp-neg': getPortFill(row, 'teu') > 100}"
                        title="On board on sailing: {{ getOnBoard(row, 'teu') | number:0 }} of {{ vesselSummary.eff_teu | number:0 }} TEU (loaded here + ROB)">
                        {{ getPortFill(row, 'teu') | number:2 }}%</td>
                    <td ng-class="{'vp-neg': getPortFill(row, 'ton') > 100}"
                        title="On board on sailing: {{ getOnBoard(row, 'ton') | number:0 }} of {{ vesselSummary.eff_teu_weight | number:0 }} tons (loaded here + ROB)">
                        {{ getPortFill(row, 'ton') | number:2 }}%</td>
                    <td>&nbsp;</td>
                </tr>
                <tr class="vp-proforma">
                    <td>{{row.data.totalTeus | number:0}}</td>
                    <td>{{row.data.totalTon | number:0}}</td>
                    <td>{{row.data.totalRevenue | number:0}}</td>
                </tr>
                <tr class="vp-actual-row">
                    <td>{{getRowActual(row, 'teus') | number:0}}</td>
                    <td>{{getRowActual(row, 'ton') | number:0}}</td>
                    <td>{{getRowActual(row, 'revenue') | number:0}}</td>
                </tr>
                <tr class="vp-variance-row">
                    <td ng-class="varClass(getRowActual(row, 'teus') - row.data.totalTeus)">{{getRowActual(row, 'teus') - row.data.totalTeus | number:0}}</td>
                    <td ng-class="varClass(getRowActual(row, 'ton') - row.data.totalTon)">{{getRowActual(row, 'ton') - row.data.totalTon | number:0}}</td>
                    <td ng-class="varClass(getRowActual(row, 'revenue') - row.data.totalRevenue)">{{getRowActual(row, 'revenue') - row.data.totalRevenue | number:0}}</td>
                </tr>
            </tbody>
        </table>

        <%-- Sales and Trade remarks kept against this POL (stored in worksheet_matrix as remarks / tradeRemarks) --%>
        <table class="remarks-table">
            <thead>
                <tr>
                    <th class="remarks-header" style="height: 40px; vertical-align: middle;">SALES REMARKS</th>
                </tr>
            </thead>
            <tbody>
                <tr>
                    <td class="remarks-cell">
                        <textarea ng-model="row.remarks" maxlength="500"
                                  placeholder="Sales remarks"></textarea>
                    </td>
                </tr>
            </tbody>
        </table>
        <table class="remarks-table">
            <thead>
                <tr>
                    <th class="remarks-header" style="height: 40px; vertical-align: middle;">TRADE REMARKS</th>
                </tr>
            </thead>
            <tbody>
                <tr>
                    <td class="remarks-cell">
                        <textarea ng-model="row.tradeRemarks" maxlength="500"
                                  placeholder="Trade remarks"></textarea>
                    </td>
                </tr>
            </tbody>
        </table>
        
        
          <!-- OPS Btl & Diff -->
      <%--   <table class="comparison-table">
    <thead>
        <tr>
            <th class="main-header" colspan="2" style="background-color: #fdfdfd; color: #000;">OPS BTL</th>
            <th class="main-header" colspan="2" style="background-color: #fdfdfd; color: #000;">DIFFERENCE</th>
        </tr>
        <tr class="sub-header" style="background-color: #fff; color: #000;">
            <th>TEU</th>
            <th>TON</th>
            <th>TEU</th>
            <th>TON</th>
        </tr>
    </thead>
    <tbody>
        <tr style="height: 40px;">
            <td>
                <input type="number" 
                       ng-model="row.data.opsTeu" 
                       class="matrix-input" 
                       style="background-color: #fffbe6;">
            </td>
            <td>
                <input type="number" 
                       ng-model="row.data.opsTon" 
                       class="matrix-input" 
                       style="background-color: #fffbe6;">
            </td>
            
            <td ng-class="{'text-danger': (row.data.opsTeu - row.data.totalTeus) < 0}">
                {{(row.data.opsTeu - row.data.totalTeus) | number:0}}
            </td>
            <td ng-class="{'text-danger': (row.data.opsTon - row.data.totalTon) < 0}">
                {{(row.data.opsTon - row.data.totalTon) | number:0}}
            </td>
        </tr>
    </tbody>
</table> --%>

    </div>

    
    
    <div class="table-row" style="font-weight:bold; border-top:2px solid #000; margin-top:10px;">

    <!-- Left Label -->
    <table class="ms-label-table">
        <tr>
            <td rowspan="3" style="background:#3a7bd5; color:white; vertical-align:middle;">TOTAL</td>
            <td class="forecast-label vp-proforma">Forecast</td>
        </tr>
        <tr><td class="forecast-label vp-actual">Actuals</td></tr>
        <tr><td class="forecast-label">Variance</td></tr>
    </table>

    <!-- Column Totals -->
<table ng-repeat="col in portCodes track by $index" style="width:260px; table-layout:fixed;">
    <tr class="vp-proforma">
        <td style="width:65px;">{{getFinalColumnTeus(col) | number:0}}</td>
        <td style="width:65px;">{{getFinalColumnTon(col) | number:0}}</td>
        <td style="width:65px; background:#f9f9f9;">{{getFinalColumnRate(col) | number:0}}</td>
        <td style="width:65px;">{{getFinalColumnRevenue(col) | number:0}}</td>
    </tr>
    <tr class="vp-actual-row">
        <td>{{getFinalColumnActual(col, 'teus') | number:0}}</td>
        <td>{{getFinalColumnActual(col, 'ton') | number:0}}</td>
        <td>{{getFinalColumnActualRate(col) | number:0}}</td>
        <td>{{getFinalColumnActual(col, 'revenue') | number:0}}</td>
    </tr>
    <tr class="vp-variance-row">
        <td ng-class="varClass(getFinalColumnActual(col, 'teus') - getFinalColumnTeus(col))">{{getFinalColumnActual(col, 'teus') - getFinalColumnTeus(col) | number:0}}</td>
        <td ng-class="varClass(getFinalColumnActual(col, 'ton') - getFinalColumnTon(col))">{{getFinalColumnActual(col, 'ton') - getFinalColumnTon(col) | number:0}}</td>
        <td ng-class="varClass(getFinalColumnActualRate(col) - getFinalColumnRate(col))">{{getFinalColumnActualRate(col) - getFinalColumnRate(col) | number:0}}</td>
        <td ng-class="varClass(getFinalColumnActual(col, 'revenue') - getFinalColumnRevenue(col))">{{getFinalColumnActual(col, 'revenue') - getFinalColumnRevenue(col) | number:0}}</td>
    </tr>
</table>
    <table class="row-total-table">
            <tr class="vp-proforma">
                <td> {{getTotal('teus') | number:0}}</td>
                <td> {{getTotal('ton') | number:0}}</td>
                <td class="total-revenue-header">
                    {{getTotal('revenue') | number:0}}
                </td>
            </tr>
            <tr class="vp-actual-row">
                <td>{{getTotalActual('teus') | number:0}}</td>
                <td>{{getTotalActual('ton') | number:0}}</td>
                <td class="total-revenue-header">{{getTotalActual('revenue') | number:0}}</td>
            </tr>
            <tr class="vp-variance-row">
                <td ng-class="varClass(getTotalActual('teus') - getTotal('teus'))">{{getTotalActual('teus') - getTotal('teus') | number:0}}</td>
                <td ng-class="varClass(getTotalActual('ton') - getTotal('ton'))">{{getTotalActual('ton') - getTotal('ton') | number:0}}</td>
                <td ng-class="varClass(getTotalActual('revenue') - getTotal('revenue'))">{{getTotalActual('revenue') - getTotal('revenue') | number:0}}</td>
            </tr>
        </table>

</div>

    <%-- Shown only when the voyage carried cargo between ports the rotation never listed --%>
    <div ng-if="hasUnplanned" class="vp-unplanned-note">
        <i class="fa fa-info-circle"></i>
        OTHERS holds cargo carried between ports that are not in this rotation
        ({{actualsInfo.unplannedTeus | number:0}} TEU). It is counted in the actual totals.
    </div>

    <div ng-if="actualsInfo.uninvoiced > 0" class="vp-unplanned-note">
        <i class="fa fa-info-circle"></i>
        {{actualsInfo.uninvoiced}} of {{actualsInfo.blCount}} B/Ls on this voyage are not invoiced yet,
        so actual revenue will rise as billing completes.
    </div>
    
        <!-- Grand Total -->
<!--     <div class="table-row total-row-footer">
        <table style="width:100%;">
            <tr>
                <td style="width:150px; background:#3a7bd5; color:white;">TOTAL</td>
                <td>TEUS: {{getTotal('teus') | number:0}}</td>
                <td>TON: {{getTotal('ton') | number:0}}</td>
                <td class="total-revenue-header">
                    REVENUE: {{getTotal('revenue') | number:0}}
                </td>
            </tr>
        </table>
    </div> -->
    
      <%-- Total Ops Cost / Forecasted Gross Profit and the Voyage Est Summary panel were removed on 26-Oct-2026 (MOTKT05102026944) --%>

   </div>


 </tab>

 <%-- Freight Manifest, Cost Validation, Bunker, Voyage Profitability, Off Hire, Port Productivity
      for a voyage of this vessel, shown in place (MOTKT05102026944, point 10) --%>
 <%@include file="/views/operations/voyage/voyageEstimationReportTabs.jsp"%>

</tabset>
				<%-- forecast actions: only on the VOYAGE COST - P&L and MODEL SHIP tabs, never on a report tab --%>
				<div class="row m-t-sm" ng-show="!rpt.active"
				style="display: flex; justify-content: center;">

				<button class="btn btn-success" ng-click="saveAll()">
        {{ isEdit ? 'Update All' : 'Save All' }}
    </button>
					&nbsp;&nbsp;
				&nbsp;&nbsp;

<button class="btn btn-info" type="button" ng-click="exportExcel()">
        <i class="fa fa-file-excel-o"></i> Export Excel
    </button>
    &nbsp;&nbsp;
				&nbsp;&nbsp;

				<button class="btn btn-danger " type="button" id="cancel"
					ng-model="cancel" ng-click="cancel();">
					<i class="fa fa-close"></i> Cancel
				</button>
			</div>


	
	
	
	<script type="text/ng-template" id="port_addition">  

<div class="wrapper-md">
    <div class="panel panel-default panel-default-form">
        <%@include file="/views/layout/panel-header-form.jsp"%>

        <div class="panel-body">
            <form class="form-horizontal" name="DgMloForm" role="form">

                <div class="row">
                    <fieldset>

                        <table class="table table-striped b-t b-light">
                            <thead>
                                <tr>
                                    <th style="width:50px;"></th>
                                    <th style="width:100px;">Sequence</th>
                                    <th class="text-center">
                                        Port Code <span style="color:red;">*</span>
                                    </th>
                                </tr>
                            </thead>

                            <tbody ng-repeat="(trIndex, row) in dialogPorts">
                                <tr>
                                    <td>
                                        <input type="checkbox" ng-model="row.select">
                                    </td>

                                    <td>
                                        <input type="text"
                                               class="form-control input-sm"
                                               ng-model="row.sequence"
                                               readonly>
                                    </td>

                                    <td>
                                    <selectivity list="portList" 
             property="row.port" 
             ng-model="row.port" 
             id="port{{trIndex}}" 
             name="port{{trIndex}}">
</selectivity>

                                    </td>
                                </tr>
                            </tbody>
                        </table>

                        <div class="row" style="margin-top:10px;">
                            <div class="col-md-12 text-left">

                                <button ng-click="addRow()"
                                        class="btn btn-sm btn-info"
                                        type="button">
                                    <i class="fa fa-plus"></i> Add Row
                                </button>

                                <button ng-click="removeRow()"
                                        class="btn btn-sm btn-danger"
                                        type="button">
                                    <i class="fa fa-trash-o"></i> Delete
                                </button>

                            </div>
                        </div>

                    </fieldset>
                </div>

                <div class="form-actions" style="margin-top:20px;">
                    <div class="text-right">

                        <button class="btn btn-success"
                                ng-click="saveportcost()"
                                type="button">
                            <i class="fa fa-save"></i> Save
                        </button>

                        <button class="btn btn-danger"
                                ng-click="closeDialog()"
                                type="button">
                            Cancel
                        </button>

                    </div>
                </div>

            </form>
        </div>
    </div>
</div>

</script>
	
	
	<script type="text/ng-template" id="Proforma_details"> 
<div class="wrapper-md" id="Proforma_details">
    <div class="panel panel-default panel-default-form ">
        <div class="panel-heading font-bold">Port-wise Details Entry</div>
        <div class="panel-body">
            <div class="table-responsive">
                <table class="table table-striped b-t b-light">
                    <thead style="background-color: #00bfbf; color: white;">
                        <tr>
                            <th style="width: 15%">Port Name</th>
                            <th style="width: 12%">Distance</th>
                            <th style="width: 10%">ECA</th>
                            <th style="width: 12%">Weather(%)</th>
                            <th style="width: 10%">Speed</th>
                            <th style="width: 12%">Port Stay</th>
                            <th style="width: 12%">Port Charge</th>
                            <th style="width: 15%">Sea Day</th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr ng-repeat="(index, row) in service.proformadetails">
                            <td><input type="text" class="form-control" ng-model="row.portName" readonly/></td>
                            <td><input type="number" class="form-control text-right" ng-model="row.distance" ng-change="distanceChanged(index)" ng-readonly="$first"/></td>
                            <td><input type="number" class="form-control text-right" ng-model="row.eca" ng-readonly="$first"/></td>
                            <td><input type="number" class="form-control text-right" ng-model="row.weather" ng-readonly="$first"/></td>
                            <td><input type="number" class="form-control text-right" ng-model="row.speed" ng-change="speedChanged(index)" ng-readonly="$first"/></td>
                            <td><input type="number" class="form-control text-right" ng-model="row.portstay" ng-readonly="$last"/></td>
                            <td><input type="number" class="form-control text-right" ng-model="row.portCharge"/></td>
                            <td><input type="number" class="form-control text-right" ng-model="row.seadays" readonly/></td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <div class="form-actions text-right m-t-md">
                <button class="btn btn-success" ng-click="saveprofo(service)">Save to Table</button>
                <button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>
            </div>
        </div>
    </div>
</div>
</script>
	
