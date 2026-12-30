<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>

<div class="panel panel-default panel-default-list"
	ng-controller="VoyageFinancialReportCtrl">

	<!-- ================= HEADER ================= -->
	<div class="panel-heading">
		<b>Voyage Financial Report</b>
	</div>

	<div class="panel-body">
	
<style>
  /* Visible, dark text on every tab (override default Bootstrap muting). */
  .nav-tabs > li > a {
    opacity: 1 !important;
    visibility: visible !important;
    color: #333 !important;
  }

  /* Default (inactive) tab look. Scoped to .panel-default-list so it only
     affects this screen. We deliberately exclude .active so the existing
     green active-state styling stays in effect, and we do NOT style :hover
     here (the application's existing green hover keeps working). */
  .panel-default-list .nav-tabs {
    border-bottom: 2px solid #3f94b6;
    padding-left: 4px;
  }
  .panel-default-list .nav-tabs > li:not(.active) > a {
    background-color: #eef3f7;
    border: 1px solid #c8d1d9;
    border-bottom-color: transparent;
    color: #333 !important;
    margin-right: 4px;
    border-radius: 4px 4px 0 0;
    font-weight: 500;
  }
</style>
	
	<style>

/* 🔹 Add space between rows */
.row {
    margin-bottom: 15px;
}

/* 🔹 Add spacing inside each field block */
.form-group {
    margin-bottom: 12px;
}

/* 🔹 Improve label alignment */
.control-label {
    text-align: left;
    padding-top: 6px;
}

/* 🔹 Add horizontal breathing space */
.col-md-4 {
    padding-left: 15px;
    padding-right: 15px;
}

/* 🔹 Add space above buttons */
.form-actions {
    margin-top: 15px;
}

/* 🔹 Button spacing */
.form-actions .btn {
    margin-right: 8px;
}

</style>
	
	

		

		<!-- ================= TABS ================= -->
		
		<!-- Global Vessel + Voyage selectors (shared across all 3 tabs).
		     Use the <selectivity> directive instead of plain <select> so the
		     widget matches the rest of the application. The directive does
		     NOT fire ng-change, so the controller watches `selectedVessel`
		     and `selectedVoyage` directly. -->
		<div class="row m-b-sm">

    <!-- Vessel -->
    <div class="col-sm-6 col-md-4 col-lg-4">
        <fieldset>
            <div class="form-group">
                <label class="col-md-5 control-label">Vessel</label>
                <div class="col-md-7">
                    <selectivity list="vesselList"
                        property="selectedVessel" id="vfr_vessel_id">
                    </selectivity>
                </div>
            </div>
        </fieldset>
    </div>

    <!-- Voyage -->
    <div class="col-sm-6 col-md-4 col-lg-4">
        <fieldset>
            <div class="form-group">
                <label class="control-label col-md-5">Voyage</label>
                <div class="col-md-7">
                    <selectivity list="voyageList"
                        property="selectedVoyage" id="vfr_voyage_id">
                    </selectivity>
                </div>
            </div>
        </fieldset>
    </div>

</div>
		<ul class="nav nav-tabs">
    <!-- 1️⃣ COSTING FIRST -->
    <li ng-class="{active: activeTab=='COST'}">
        <a href="" ng-click="setTab('COST')">Cost Summary</a>
    </li>

    <!-- 2️⃣ ESTIMATES SECOND - visible only to users who hold the "Add"
         right on this form. Uses the same authorization pattern as
         panel-header.jsp and EstimatesList.jsp: ${form_code} is injected
         per-request by CommonPagesController (views/** handler) from the
         logged-in user's URL->formCode map, and ${add} is the session-scoped
         rights suffix loaded from user_rights_form.properties. No form code
         or right suffix is hard-coded here. -->
    <security:authorize access="hasRole('${form_code}_${add}')">
    <li ng-class="{active: activeTab=='EST'}">
        <a href="" ng-click="setTab('EST')">Cost Validation</a>
    </li>
    </security:authorize>

    <!-- 3️⃣ PROFITABILITY THIRD -->
    <li ng-class="{active: activeTab=='PROFIT'}">
        <a href="" ng-click="setTab('PROFIT')">Profitability</a>
    </li>
</ul>

		<div class="tab-content m-t-sm">

			<!-- ===================================================== -->
			<!-- 🔹 ESTIMATES TAB -->
			<!-- ===================================================== -->
			<div ng-show="activeTab=='EST'">
			
			

				<div class="table-responsive">
					<table
						class="table table-striped table-hover dataTable no-footer">

						<thead class="dataTables-Main-Head">
<tr>
	<th>Estimates Code</th>
	<th>JV No</th>
	<th>Vessel Name</th>
	<th>Voyage</th>
	<th>Sector</th>
	<th>Voyage Costing</th>
	<th>Estimates</th>
	<th>JV Cost Posting</th>
	<th>Owner</th>
	<th>Status</th>
	<th class="text-center">Action</th>
</tr>
</thead>

<tbody>
<tr ng-repeat="estimate in estimatesList"
	data-ng-class="$index % 2 == 0? 'even' : 'odd'">

	<td>
		<span ng-if="estimate.vesselOwner!='Third Party'">
  <a href="#/controlscreen/estimateView/{{estimate.estimateCode}}/view/{{estimate.vesselOwner}}/{{estimate.voyageCostingStatus}}">
    <span class="font-blue">{{estimate.estimateCode}}</span>
  </a>
</span>

<span ng-if="estimate.vesselOwner=='Third Party'">
  <a href="#/controlscreen/estimateThirdPartyView/{{estimate.estimateCode}}/view/{{estimate.vesselOwner}}/{{estimate.voyageCostingStatus}}">
    <span class="font-blue">{{estimate.estimateCode}}</span>
  </a>
</span>
	</td>

	<td>
		<span ng-repeat="jv in estimate.jvNoList">
  <a ng-click="printJournalVoucherDiv(jv)">
    <span class="font-blue">{{jv}}</span>
  </a>
</span>
	</td>

	<td>{{estimate.vesselName}}</td>
	<td>{{estimate.voyageId}}</td>
	<td>{{estimate.sectorName}}</td>
	<td>{{estimate.voyageCostingStatus}}</td>
	<td>{{estimate.estimatesStatus}}</td>

	<td>
		<span ng-repeat="jv2 in estimate.jvCostPostJvNo">
			<span class="font-blue">{{jv2}}</span>
		</span>
	</td>

	<td>{{estimate.vesselOwner}}</td>

	<td>
		<span ng-if="estimate.status=='A'">Approved</span>
		<span ng-if="estimate.status=='P'">Pending</span>
		<span ng-if="estimate.status=='PA'">Partially Approved</span>
	</td>

	<td class="text-center">

		<!-- ADD -->
		<span ng-if="estimate.estimatesStatus=='N'">
			<i class="fa fa-plus text-success"
				ng-click="add(estimate)"></i>
		</span>

		<!-- EDIT -->
		<span ng-if="(estimate.status=='P' || estimate.status=='A' || estimate.status=='PA')">
			<i class="fa fa-pencil text-success"
				ng-click="editRow(estimate)"></i>
		</span>

		<!-- DELETE -->
		<span ng-if="estimate.status=='P'">
			<i class="fa fa-trash text-danger"
				ng-click="deleteRow(estimate,$index)"></i>
		</span>

		<!-- APPROVE -->
		<span>
			<i class="fa fa-check text-success"
				ng-click="approve(estimate)"></i>
		</span>

	</td>

</tr>
</tbody>

					</table>
				</div>

			</div>

			<!-- ===================================================== -->
			<!-- 🔹 COSTING TAB -->
			<!-- ===================================================== -->
			<div ng-show="activeTab=='COST'">

			<!-- Export-to-Excel button. Triggers the same chain as the standalone
			     Voyage Costing screen (exportDataOpt -> checkTdrApprovedOpt ->
			     exportVoyageCostingOpt -> exportRVC/exportDraftRVC) so the file
			     produced is identical to the one that screen downloads.
			     "Export Voyage Performance" produces a separate file
			     (VoyagePerformance-{voyage}.xlsx) that will, in subsequent
			     phases, layer on a Freight Manifest sheet, OPS Remarks sheet,
			     Pending BL sheet, and Pre-Voyage-Estimation-sourced proforma
			     values. In this phase the file content matches the standard
			     export — only the filename differs, so the existing button is
			     not affected. -->
			<div class="form-actions" ng-if="selectedVoyage">
				<div class="row">
					<div class="col-md-12">
						<button id="exportXlOptCostSummary" type="button"
							class="btn btn-success btn-m"
							style="background-color:#00cdc9;border-color:#00cdc9;"
							ng-click="exportDataOpt()"
							ng-disabled="voyageCosting.isCheckOpt">
							<i class="fa fa-file-excel-o"></i> Export To Excel
						</button>
						<button id="exportXlOptVoyPerf" type="button"
							class="btn btn-success btn-m"
							style="background-color:#7E7EB8;border-color:#7E7EB8;margin-left:8px;"
							ng-click="exportVoyagePerformance()"
							ng-disabled="voyageCosting.isCheckPerf">
							<i class="fa fa-file-excel-o"></i> Export Voyage Performance
						</button>
						<!-- Hidden anchor whose click is simulated to trigger the
						     browser download once the backend has produced the file. -->
						<a id="voyCostXLExportOpt" style="display:none"
							href="{{voyageCosting.filePathOpt}}"
							download="{{voyageCosting.fileNameOpt}}"></a>
						<a id="voyPerfXLExport" style="display:none"
							href="{{voyageCosting.filePathPerf}}"
							download="{{voyageCosting.fileNamePerf}}"></a>
					</div>
				</div>
			</div>

			<div ng-if="reportClicked && !voyageCostingSummary" class="text-center m-t-md">
    		<b>No Data Found</b>
			</div>

	<div ng-if="voyageCostingSummary" class="panel panel-default m-t-sm">

		<div class="panel-heading text-center"
			style="background-color:#3f94b6;color:white;">
			<b>Voyage Cost Summary</b>
		</div>

		<div class="panel-body">

			<!--
			   Vertical-stack layout per requirement. Each section is its own
			   table; wider sections sit inside .vfr-scroll-wrap which gives
			   horizontal scroll on narrow viewports while the first column
			   (label) stays visually anchored. Numbers render via Angular's
			   `number:2` filter, which gives comma-separated thousands.
			-->
			<style>
				.vfr-scroll-wrap { overflow-x: auto; -webkit-overflow-scrolling: touch; }
				.vfr-scroll-wrap > table { margin-bottom: 0; min-width: 600px; }
				.vfr-scroll-wrap > table th.vfr-sticky,
				.vfr-scroll-wrap > table td.vfr-sticky {
					position: sticky;
					left: 0;
					background: #fff;
					z-index: 2;
				}
				.vfr-section-title {
					background-color: #3f94b6;
					color: #fff;
					padding: 6px 12px;
					margin-top: 14px;
					font-weight: bold;
					border-radius: 3px;
				}
				.vfr-num    { text-align: right; }
				.vfr-total  { font-weight: bold; background: #f5f5f5; }
				.vfr-net    { font-weight: bold; background: #e9efef; }
			</style>

			<!-- ================ Section: Statement of Facts ================ -->
			<div class="vfr-section-title">Statement of Facts</div>
			<table class="table table-bordered table-condensed">
				<tr>
					<td><b>Sector</b></td>     <td>{{voyageCostingSummary.sector}}</td>
					<td><b>Activity</b></td>   <td>{{voyageCostingSummary.activity}}</td>
				</tr>
				<tr>
					<td><b>Vessel</b></td>     <td>{{voyageCostingSummary.vessel}}</td>
					<td><b>Operated By</b></td><td>{{voyageCostingSummary.operatedBy}}</td>
				</tr>
				<tr>
					<td><b>Voyage</b></td>     <td>{{voyageCostingSummary.voyage}}</td>
					<td><b>RVC Generated Date</b></td><td>{{voyageCostingSummary.rvcGeneratedDate}}</td>
				</tr>
				<tr>
					<td><b>On-Hire</b></td>    <td>{{voyageCostingSummary.statementFacts.onHire}}</td>
					<td><b>RVC Last Generated Date</b></td><td>{{voyageCostingSummary.rvcLastGeneratedDate}}</td>
				</tr>
				<tr>
					<td><b>Commencement</b></td><td>{{voyageCostingSummary.statementFacts.commencement}}</td>
					<td><b>Completion Date by User</b></td><td>{{voyageCostingSummary.completionDateByUser}}</td>
				</tr>
				<tr>
					<td><b>Completion</b></td>  <td>{{voyageCostingSummary.statementFacts.completion}}</td>
					<td></td><td></td>
				</tr>
				<tr>
					<td><b>Off Hire</b></td>     <td>{{voyageCostingSummary.statementFacts.offHire}}</td>
					<td></td><td></td>
				</tr>
				<tr>
					<td><b>Off Hire End</b></td> <td>{{voyageCostingSummary.statementFacts.offHireEnd}}</td>
					<td></td><td></td>
				</tr>
				<tr>
					<td><b>Total Off Hire Days</b></td><td>{{voyageCostingSummary.statementFacts.totalOffHireDays}}</td>
					<td></td><td></td>
				</tr>
			</table>

			<!-- ================ Section: R/V Days ================ -->
			<div class="vfr-section-title">R/V Days</div>
			<table class="table table-bordered table-condensed">
				<tr>
					<td><b>R/V Days</b></td>
					<td>{{voyageCostingSummary.rvDaysDetails.rvDaysFormatted}}</td>
				</tr>
			</table>

			<!-- ================ Section: Charter Hire Cost ================ -->
			<div class="vfr-section-title">Charter Hire Cost</div>
			<div class="vfr-scroll-wrap">
				<table class="table table-bordered table-condensed">
					<thead>
						<tr style="background:#fafafa;">
							<th class="vfr-sticky">&nbsp;</th>
							<th class="vfr-num">Per Day</th>
							<th class="vfr-num">Proforma</th>
							<th class="vfr-num">Actuals</th>
							<th class="vfr-num">Variance</th>
						</tr>
					</thead>
					<tbody>
						<tr ng-repeat="row in [voyageCostingSummary.charterHire.charterHire,
						                       voyageCostingSummary.charterHire.offHireDeductions,
						                       voyageCostingSummary.charterHire.netCharterHire]"
						    ng-class="{'vfr-net': $index === 2}">
							<td class="vfr-sticky">{{row.label}}</td>
							<td class="vfr-num">{{row.perDay   | number:2}}</td>
							<td class="vfr-num">{{row.proforma | number:2}}</td>
							<td class="vfr-num">{{row.actuals  | number:2}}</td>
							<td class="vfr-num">{{row.variance | number:2}}</td>
						</tr>
					</tbody>
				</table>
			</div>

			<!-- ================ Section: Bunker Cost ================ -->
			<div class="vfr-section-title">Bunker Cost</div>
			<div class="vfr-scroll-wrap">
				<table class="table table-bordered table-condensed">
					<thead>
						<tr style="background:#fafafa;">
							<th class="vfr-sticky">&nbsp;</th>
							<th class="vfr-num">Proforma</th>
							<th class="vfr-num">Actuals</th>
							<th class="vfr-num">Variance</th>
						</tr>
					</thead>
					<tbody>
						<tr ng-repeat="row in [voyageCostingSummary.bunkerCost.foHs,
						                       voyageCostingSummary.bunkerCost.go,
						                       voyageCostingSummary.bunkerCost.goLs,
						                       voyageCostingSummary.bunkerCost.foVls,
						                       voyageCostingSummary.bunkerCost.speedUpDeductions,
						                       voyageCostingSummary.bunkerCost.offHireDeductions,
						                       voyageCostingSummary.bunkerCost.netBunkerCost]"
						    ng-class="{'vfr-net': $index === 6}">
							<td class="vfr-sticky">{{row.label}}</td>
							<td class="vfr-num">{{row.proforma | number:2}}</td>
							<td class="vfr-num">{{row.actuals  | number:2}}</td>
							<td class="vfr-num">{{row.variance | number:2}}</td>
						</tr>
					</tbody>
				</table>
			</div>

			<!-- ================ Section: Operational Overhead ================ -->
			<div class="vfr-section-title">Operational Overhead</div>
			<div class="vfr-scroll-wrap">
				<table class="table table-bordered table-condensed">
					<thead>
						<tr style="background:#fafafa;">
							<th class="vfr-sticky">&nbsp;</th>
							<th class="vfr-num">Proforma</th>
							<th class="vfr-num">Actuals</th>
							<th class="vfr-num">Variance</th>
						</tr>
					</thead>
					<tbody>
						<tr ng-repeat="row in [voyageCostingSummary.operationalOverhead.charterersLiabilityCover,
						                       voyageCostingSummary.operationalOverhead.awrp,
						                       voyageCostingSummary.operationalOverhead.ewri,
						                       voyageCostingSummary.operationalOverhead.kr,
						                       voyageCostingSummary.operationalOverhead.loh,
						                       voyageCostingSummary.operationalOverhead.armedGuards,
						                       voyageCostingSummary.operationalOverhead.crewBonus,
						                       voyageCostingSummary.operationalOverhead.insuranceTotal,
						                       voyageCostingSummary.operationalOverhead.miscellaneous,
						                       voyageCostingSummary.operationalOverhead.cveCharges,
						                       voyageCostingSummary.operationalOverhead.ssrCost,
						                       voyageCostingSummary.operationalOverhead.reeferAllocationAllowance,
						                       voyageCostingSummary.operationalOverhead.miscTotal,
						                       voyageCostingSummary.operationalOverhead.netOperationalCost]"
						    ng-class="{'vfr-total': $index === 7 || $index === 12, 'vfr-net': $index === 13}">
							<td class="vfr-sticky">{{row.label}}</td>
							<td class="vfr-num">{{row.proforma | number:2}}</td>
							<td class="vfr-num">{{row.actuals  | number:2}}</td>
							<td class="vfr-num">{{row.variance | number:2}}</td>
						</tr>
					</tbody>
				</table>
			</div>

			<!-- ================ Section: Bunker Stock ================ -->
			<div class="vfr-section-title">Bunker Stock</div>
			<div class="vfr-scroll-wrap">
				<table class="table table-bordered table-condensed">
					<thead>
						<tr style="background:#fafafa;">
							<th class="vfr-sticky">&nbsp;</th>
							<th class="vfr-num">FO(HS)</th>
							<th class="vfr-num">GO</th>
							<th class="vfr-num">GO(LS)</th>
							<th class="vfr-num">FO(VLS)</th>
						</tr>
					</thead>
					<tbody>
						<tr>
							<td class="vfr-sticky">Opening Stock</td>
							<td class="vfr-num">{{voyageCostingSummary.bunkerStock.foHs.opening  | number:2}}</td>
							<td class="vfr-num">{{voyageCostingSummary.bunkerStock.go.opening    | number:2}}</td>
							<td class="vfr-num">{{voyageCostingSummary.bunkerStock.goLs.opening  | number:2}}</td>
							<td class="vfr-num">{{voyageCostingSummary.bunkerStock.foVls.opening | number:2}}</td>
						</tr>
						<tr>
							<td class="vfr-sticky">Supplied</td>
							<td class="vfr-num">{{voyageCostingSummary.bunkerStock.foHs.supplied  | number:2}}</td>
							<td class="vfr-num">{{voyageCostingSummary.bunkerStock.go.supplied    | number:2}}</td>
							<td class="vfr-num">{{voyageCostingSummary.bunkerStock.goLs.supplied  | number:2}}</td>
							<td class="vfr-num">{{voyageCostingSummary.bunkerStock.foVls.supplied | number:2}}</td>
						</tr>
						<tr>
							<td class="vfr-sticky">Closing Stock</td>
							<td class="vfr-num">{{voyageCostingSummary.bunkerStock.foHs.closing  | number:2}}</td>
							<td class="vfr-num">{{voyageCostingSummary.bunkerStock.go.closing    | number:2}}</td>
							<td class="vfr-num">{{voyageCostingSummary.bunkerStock.goLs.closing  | number:2}}</td>
							<td class="vfr-num">{{voyageCostingSummary.bunkerStock.foVls.closing | number:2}}</td>
						</tr>
						<tr>
							<td class="vfr-sticky">Consumption</td>
							<td class="vfr-num">{{voyageCostingSummary.bunkerStock.foHs.consumption  | number:2}}</td>
							<td class="vfr-num">{{voyageCostingSummary.bunkerStock.go.consumption    | number:2}}</td>
							<td class="vfr-num">{{voyageCostingSummary.bunkerStock.goLs.consumption  | number:2}}</td>
							<td class="vfr-num">{{voyageCostingSummary.bunkerStock.foVls.consumption | number:2}}</td>
						</tr>
					</tbody>
				</table>
			</div>

			<!-- ================ Section: Vessel Particulars ================ -->
			<div class="vfr-section-title">Vessel Particulars</div>
			<table class="table table-bordered table-condensed">
				<tr>
					<td><b>Vessel Capacity</b></td><td>{{voyageCostingSummary.vesselParticulars.vesselCapacity | number:2}}</td>
					<td><b>FO Type</b></td>        <td>{{voyageCostingSummary.vesselParticulars.foType}}</td>
				</tr>
				<tr>
					<td><b>GRT</b></td>            <td>{{voyageCostingSummary.vesselParticulars.grt | number:2}}</td>
					<td><b>GO Type</b></td>        <td>{{voyageCostingSummary.vesselParticulars.goType}}</td>
				</tr>
				<tr>
					<td><b>NRT</b></td>            <td>{{voyageCostingSummary.vesselParticulars.nrt | number:2}}</td>
					<td><b>FO at Sea</b></td>      <td>{{voyageCostingSummary.vesselParticulars.foAtSea}}</td>
				</tr>
				<tr>
					<td><b>LOA</b></td>            <td>{{voyageCostingSummary.vesselParticulars.loa | number:2}}</td>
					<td><b>GO at Sea</b></td>      <td>{{voyageCostingSummary.vesselParticulars.goAtSea}}</td>
				</tr>
				<tr>
					<td><b>VOA</b></td>            <td>{{voyageCostingSummary.vesselParticulars.voa | number:2}}</td>
					<td><b>FO in Port</b></td>     <td>{{voyageCostingSummary.vesselParticulars.foInPort}}</td>
				</tr>
				<tr>
					<td></td><td></td>
					<td><b>GO in Port</b></td>     <td>{{voyageCostingSummary.vesselParticulars.goInPort}}</td>
				</tr>
			</table>

		</div>

	</div>

</div>

			<!-- ===================================================== -->
			<!-- 🔹 PROFITABILITY TAB (EMPTY FOR NOW) -->
			<!-- ===================================================== -->
			<div ng-show="activeTab=='PROFIT'">
    <%@include file="/views/operations/report/voyageProfitabilityTabBody.jsp"%>
</div>

		</div>

	</div>

	

</div>