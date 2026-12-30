<%--
    Report tabs of Voyage Forecast Vs Actual Analysis (MOTKT05102026944, point 10).
    Statically included inside VoyageEstimationReport.jsp's <tabset>, after MODEL SHIP.

    View-only: each tab shows one report for a voyage of the forecast's vessel, with that
    report's own Export where it has one. The forecast's Update All / Export / Cancel row is
    hidden while a report tab is open. Controllers: VoyageEstimationReportTabs.js.
    A tab body exists only while its tab is open (ng-if), so the report pages' own styles
    never reach the forecast tabs.
--%>

<script type="text/ng-template" id="rptVoyagePicker">
    <div class="rpt-picker">
        <label>Voyage</label>
        <select class="form-control input-sm" ng-model="rpt.voyage"
                ng-options="v as v for v in rptVoyageOptions()"></select>
        <span class="text-muted">Voyages of {{ vesselSummary.vesselCode }} only. Opens on this forecast's voyage.</span>
        <span ng-if="rpt.busy[rpt.active]" class="text-muted"><i class="fa fa-spinner fa-spin"></i> Loading...</span>
    </div>
    <div ng-if="!rptDefaultVoyage()" class="vp-unplanned-note">Pick the vessel and voyage of this forecast first.</div>
</script>

<%-- ================= FREIGHT MANIFEST: the report's own view page ================= --%>
<tab heading="FREIGHT MANIFEST" select="openReport('fm')">
  <div ng-if="rpt.active === 'fm'" ng-controller="rptFmTabCtrl" class="rpt-pane rpt-embed rpt-fm">
    <div ng-include="'rptVoyagePicker'"></div>
    <div ng-if="fmEmpty" class="text-muted rpt-empty">No freight manifest records for {{ rpt.voyage }}.</div>
    <div ng-if="fmReady" ng-controller="freightManifestReportCtrl"
         ng-include="'views/finance/transaction/FreightManifestView'"></div>
  </div>
</tab>

<%-- ================= COST VALIDATION: the list row, then each estimate's own view page ================= --%>
<tab heading="COST VALIDATION" select="openReport('cost')">
  <div ng-if="rpt.active === 'cost'" ng-controller="rptCostTabCtrl" class="rpt-pane rpt-embed rpt-cost">
    <div ng-include="'rptVoyagePicker'"></div>
    <div ng-if="costRows && !costRows.length" class="text-muted rpt-empty">No cost validation entry for {{ rpt.voyage }} yet.</div>
    <div ng-if="costRows.length" class="rpt-scroll">
      <table class="table table-bordered table-condensed rpt-table">
        <thead>
          <tr>
            <th>Estimates Code</th><th>JV No</th><th>Vessel Name</th><th>Voyage</th><th>Sector</th>
            <th>Voyage Costing</th><th>Estimates</th><th>JV Cost Posting</th><th>Owner</th><th>Status</th>
          </tr>
        </thead>
        <tbody>
          <tr ng-repeat="e in costRows">
            <td>{{ e.estimateCode }}</td>
            <td><span ng-repeat="jv in e.jvNoList">{{ jv }}<br></span></td>
            <td>{{ e.vesselName }}</td>
            <td>{{ e.voyageId }}</td>
            <td>{{ e.sectorName }}</td>
            <td>{{ e.voyageCostingStatus }}</td>
            <td>{{ e.estimatesStatus }}</td>
            <td><span ng-repeat="jv in e.jvCostPostJvNo">{{ jv }}<br></span></td>
            <td>{{ e.vesselOwner }}</td>
            <td>
              <span ng-if="e.status == 'P'">Pending</span>
              <span ng-if="e.status != 'P' && e.estLines > 0">
                <span ng-if="e.estPosted >= e.estLines">Approved</span>
                <span ng-if="e.estPosted < e.estLines">Partially Approved</span>
                <div class="text-muted">{{ e.estPosted }}/{{ e.estLines }} posted</div>
              </span>
              <span ng-if="e.status != 'P' && !(e.estLines > 0)">
                <span ng-if="e.status == 'A'">Approved</span>
                <span ng-if="e.status == 'PA'">Partially Approved</span>
                <span ng-if="!e.status">New</span>
              </span>
            </td>
          </tr>
        </tbody>
      </table>
    </div>
    <%-- every cost block of the estimate, read-only (Cost Validation > View) --%>
    <div ng-if="costViewReady">
      <div ng-repeat="e in costRows" ng-if="e.estimateCode" class="rpt-cost-entry">
        <div class="rpt-entry-title">Estimate {{ e.estimateCode }}</div>
        <div ng-controller="rptCostViewCtrl" ng-include="costViewTemplate"></div>
      </div>
    </div>
  </div>
</tab>

<%-- ================= BUNKER CONSUMPTION: Voyage Costing's (RVC) bunker sheet, sea and port apart ================= --%>
<tab heading="BUNKER CONSUMPTION" select="openReport('bunker')">
  <div ng-if="rpt.active === 'bunker'" ng-controller="rptBunkerTabCtrl" class="rpt-pane">
    <div class="rpt-head-row">
      <div ng-include="'rptVoyagePicker'"></div>
      <button type="button" class="btn btn-primary btn-sm" ng-click="exportBunker()" ng-disabled="!bunker.rows.length">
        <i class="fa fa-file-excel-o"></i> Export Excel
      </button>
    </div>
    <div ng-if="bunker">
      <div class="rpt-kpis" ng-if="bunker.rows.length">
        <div class="rpt-kpi"><div class="text-muted">Sea consumption</div>
          <b>{{ bunker.total.seaFo | number:2 }}</b> VLSFO &middot; <b>{{ bunker.total.seaGo | number:2 }}</b> LSMGO</div>
        <div class="rpt-kpi"><div class="text-muted">Port consumption</div>
          <b>{{ bunker.total.portFo | number:2 }}</b> VLSFO &middot; <b>{{ bunker.total.portGo | number:2 }}</b> LSMGO</div>
        <div class="rpt-kpi"><div class="text-muted">Total consumption</div>
          <b>{{ bunker.total.seaFo + bunker.total.portFo | number:2 }}</b> VLSFO &middot; <b>{{ bunker.total.seaGo + bunker.total.portGo | number:2 }}</b> LSMGO</div>
      </div>
      <div class="rpt-scroll">
        <table class="table table-bordered table-condensed rpt-table">
          <thead>
            <tr>
              <th rowspan="2">Port</th><th rowspan="2">Stage</th><th rowspan="2">Date</th>
              <th colspan="2">Received (MT)</th><th colspan="2">ROB (MT)</th>
              <th colspan="2">Sea consumption (MT)</th><th colspan="2">Port consumption (MT)</th>
              <th rowspan="2">Distance</th><th rowspan="2">Sea hrs</th><th rowspan="2">Port hrs</th><th rowspan="2">Speed</th>
              <th colspan="2">Sea cons. / 24 hrs</th><th colspan="2">Port cons. / 24 hrs</th>
            </tr>
            <tr>
              <th>VLSFO</th><th>LSMGO</th><th>VLSFO</th><th>LSMGO</th><th>VLSFO</th><th>LSMGO</th><th>VLSFO</th><th>LSMGO</th>
              <th>VLSFO</th><th>LSMGO</th><th>VLSFO</th><th>LSMGO</th>
            </tr>
          </thead>
          <tbody>
            <tr ng-repeat="r in bunker.rows" ng-class="{'rpt-subtotal': r.portFo !== undefined, 'text-danger': r.nextVoyage}">
              <td>{{ r.port }}</td><td>{{ r.stage }}</td><td>{{ r.date }}</td>
              <td class="num">{{ r.recFo | number:2 }}</td><td class="num">{{ r.recGo | number:2 }}</td>
              <td class="num">{{ r.robFo | number:2 }}</td><td class="num">{{ r.robGo | number:2 }}</td>
              <td class="num">{{ r.seaFo | number:2 }}</td><td class="num">{{ r.seaGo | number:2 }}</td>
              <td class="num">{{ r.portFo | number:2 }}</td><td class="num">{{ r.portGo | number:2 }}</td>
              <td class="num">{{ r.dist | number:0 }}</td><td class="num">{{ r.seaHrs | number:2 }}</td>
              <td class="num">{{ r.portHrs | number:2 }}</td><td class="num">{{ r.speed | number:2 }}</td>
              <td class="num">{{ r.seaFo24 | number:2 }}</td><td class="num">{{ r.seaGo24 | number:2 }}</td>
              <td class="num">{{ r.portFo24 | number:2 }}</td><td class="num">{{ r.portGo24 | number:2 }}</td>
            </tr>
            <tr ng-if="!bunker.rows.length"><td colspan="19" class="text-center">No bunker figures in the port reports for {{ rpt.voyage }}</td></tr>
          </tbody>
          <tfoot ng-if="bunker.rows.length">
            <tr class="rpt-grand">
              <td colspan="7" class="num">Total</td>
              <td class="num">{{ bunker.total.seaFo | number:2 }}</td><td class="num">{{ bunker.total.seaGo | number:2 }}</td>
              <td class="num">{{ bunker.total.portFo | number:2 }}</td><td class="num">{{ bunker.total.portGo | number:2 }}</td>
              <td class="num">{{ bunker.total.dist | number:0 }}</td><td class="num">{{ bunker.total.seaHrs | number:2 }}</td>
              <td class="num">{{ bunker.total.portHrs | number:2 }}</td><td class="num">{{ bunker.total.speed | number:2 }}</td>
              <td class="num">{{ bunker.total.seaFo24 | number:2 }}</td><td class="num">{{ bunker.total.seaGo24 | number:2 }}</td>
              <td class="num">{{ bunker.total.portFo24 | number:2 }}</td><td class="num">{{ bunker.total.portGo24 | number:2 }}</td>
            </tr>
          </tfoot>
        </table>
      </div>
      <div class="rpt-foot text-muted" ng-if="bunker.rows.length">
        As Voyage Costing's Bunker Consumption sheet: port consumption = EOSP ROB + received - BOSP ROB;
        sea consumption = ROB on leaving the last port - ROB on arrival. Red row = next voyage's first arrival.
        Reefer counts and the port-wise cost tables are in the Excel.
      </div>
    </div>
  </div>
</tab>

<%-- ================= VOYAGE PROFITABILITY: same body as Voyage Financial Report ================= --%>
<tab heading="VOYAGE PROFITABILITY" select="openReport('profit')">
  <div ng-if="rpt.active === 'profit'" ng-controller="rptProfitTabCtrl" class="rpt-pane rpt-profit">
    <div ng-include="'rptVoyagePicker'"></div>
    <%@include file="/views/operations/report/voyageProfitabilityTabBody.jsp"%>
  </div>
</tab>

<%-- ================= OFF HIRE: the Off Hire view page for every entry of the voyage ================= --%>
<tab heading="OFF HIRE" select="openReport('offhire')">
  <div ng-if="rpt.active === 'offhire'" ng-controller="rptOffHireTabCtrl" class="rpt-pane rpt-embed rpt-offhire">
    <div class="rpt-head-row">
      <div ng-include="'rptVoyagePicker'"></div>
      <button type="button" class="btn btn-primary btn-sm" ng-click="exportOffHire()" ng-disabled="!offHireDetails.length">
        <i class="fa fa-file-excel-o"></i> Export Excel
      </button>
    </div>
    <div ng-if="offHireDetails && !offHireDetails.length" class="text-muted rpt-empty">No off-hire entries for {{ rpt.voyage }}.</div>
    <div ng-repeat="OffHire in offHireDetails" class="rpt-offhire-entry">
      <div class="rpt-entry-title">Off Hire {{ OffHire.offHireId }} &middot; {{ OffHire.portId }}</div>
      <div ng-include="'views/operations/ops Reports/offHireView'"></div>
    </div>
  </div>
</tab>

<%-- ================= PORT PRODUCTIVITY: the report's full grid (charts stay on the report) ================= --%>
<tab heading="PORT PRODUCTIVITY" select="openReport('port')">
  <div ng-if="rpt.active === 'port'" ng-controller="rptPortTabCtrl" class="rpt-pane">
    <div class="rpt-head-row">
      <div ng-include="'rptVoyagePicker'"></div>
      <button type="button" class="btn btn-primary btn-sm" ng-click="exportPort()" ng-disabled="!portRows.length">
        <i class="fa fa-file-excel-o"></i> Export Excel
      </button>
    </div>
    <div ng-if="portRows && !portRows.length" class="text-muted rpt-empty">No arrival / departure reports for {{ rpt.voyage }}.</div>
    <div ng-if="portRows.length" class="rpt-scroll">
      <table class="table table-bordered table-condensed rpt-table">
        <thead>
          <tr>
            <th>Vessel</th><th>Voyage</th><th>Port</th><th>Port Seq</th><th>Vessel Flag</th>
            <th>Vessel Arrived Outer Harbour (EOSP) On</th><th>Vessel Arrived Pilot Station On</th>
            <th>Anchored On</th><th>Anchor Away</th><th>Pilot On Board On</th><th>Pilot Away</th>
            <th>Berthed On</th><th>Berth Number</th><th>No of Tugs</th><th>No of Mandatory Tugs on Arrival</th>
            <th>No of Bow Thrusters Arrival</th><th>Arrival Draft FWD</th><th>Arrival Draft AFT</th>
            <th>Expected Time of Departure</th><th>Berthing Delay</th><th>Departure Date</th>
            <th>Commenced Loading</th><th>Completed Loading</th><th>Commenced Discharge</th>
            <th>P.O.B for Sailing</th><th>Vessel Ready For Sailing</th><th>Completed Discharge</th>
            <th>Commencement of Sea Passage (COSP)</th><th>Vessel Unberthed</th><th>Next Port</th>
            <th>Draft Aft</th><th>Draft Fwd</th><th>ETA Next Port</th><th>Speed</th><th>Miscellaneous Cost</th>
            <th>No of Hatches</th><th>Total Hatch Cover Moves</th><th>Gearbox</th><th>Port Stay</th>
            <th>No. Of Auxillaries</th><th>Fo Consumption Qty</th><th>Go Consumption Qty</th>
            <th>Fo Supplied Qty</th><th>Fo Supplied Rate</th><th>Go Supplied Qty</th><th>Go Supplied Rate</th>
            <th>Week No</th><th>Idling Time-Post Berthing</th><th>Sailing Delay</th><th>Berth productivity</th>
          </tr>
        </thead>
        <tbody>
          <tr ng-repeat="c in portRows">
            <td>{{ c.vesselCode }}</td><td>{{ c.voyageCode }}</td><td>{{ c.port }}</td><td>{{ c.portSeq }}</td>
            <td>{{ c.vesselFlag }}</td><td>{{ c.eosp }}</td><td>{{ c.pilotStation }}</td><td>{{ c.anchored }}</td>
            <td>{{ c.anchoredAway }}</td><td>{{ c.pilotOnBoard }}</td><td>{{ c.pilotAway }}</td><td>{{ c.berthed }}</td>
            <td>{{ c.berthNo }}</td><td>{{ c.noOfTugs }}</td><td>{{ c.arrmandtugused }}</td><td>{{ c.arrbowthrusters }}</td>
            <td>{{ c.draftFwd }}</td><td>{{ c.draftAwt }}</td><td>{{ c.etd }}</td><td>{{ c.berthingDelay }}</td>
            <td>{{ c.departureDate }}</td><td>{{ c.comLoading }}</td><td>{{ c.compLoading }}</td><td>{{ c.cmDischarged }}</td>
            <td>{{ c.pobForSail }}</td><td>{{ c.vesselSail }}</td><td>{{ c.compDischarge }}</td><td>{{ c.cosp }}</td>
            <td>{{ c.vesselUnBerth }}</td><td>{{ c.nxtPort }}</td><td>{{ c.draftAf }}</td><td>{{ c.draftFw }}</td>
            <td>{{ c.etaNxtPort }}</td><td>{{ c.speed }}</td><td>{{ c.miscCost }}</td><td>{{ c.noOfHatches }}</td>
            <td>{{ c.totalHatches }}</td><td>{{ c.gearBox }}</td><td>{{ c.portStay }}</td><td>{{ c.ancillaries }}</td>
            <td class="num">{{ c.foConsumpionQty }}</td><td class="num">{{ c.goConsumptionQty }}</td>
            <td class="num">{{ c.foSuppliedQty }}</td><td class="num">{{ c.foSuppliedRate }}</td>
            <td class="num">{{ c.goSuppliedQty }}</td><td class="num">{{ c.goSuppliedRate }}</td><td>{{ c.weekNo }}</td>
            <td class="num">{{ c.idlePostTime | number:2 }}</td><td class="num">{{ c.idleBerth | number:2 }}</td>
            <td class="num">{{ c.berthProd | number:2 }}</td>
          </tr>
        </tbody>
      </table>
    </div>
  </div>
</tab>
