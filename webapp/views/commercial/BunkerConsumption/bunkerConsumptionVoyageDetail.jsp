<%--
    Drill-down dialog for the Bunker Consumption Report.
    Opened from bunkerconsumptionList.jsp when the user clicks a voyage
    hyperlink in the consolidated list.

    Backed by GET /app/bunkerConsumption/voyageDetail?voyageId=...
    Reads $scope.detailHeader / $scope.detailLegs that the list
    controller populates inside openVoyageDetail().

    Read-only - editing arrival/departure events lives on the
    operations vessel arrival / departure screens.

    Style block below scopes the dialog width to this popup only,
    matching the existing project pattern in
    views/master/service/servicePortWindowPop.jsp - the sizing does NOT
    leak into other ngDialog popups because it only applies while this
    template is mounted in the DOM.
--%>
<style type="text/css">
    .ngdialog-content {
        width: 92% !important;
        max-width: 1400px !important;
        margin: 30px auto !important;
        max-height: 90vh;
        overflow-y: auto;
    }
    .bunker-detail-table {
        font-size: 12px;
    }
    .bunker-detail-table thead th {
        font-weight: normal;
        vertical-align: middle;
    }
</style>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-form">
        <p style="margin: 8px 12px; font-weight: bold;">Bunker Consumption - Voyage Detail</p>

        <div class="panel-body">

            <%-- Header strip --------------------------------------------------- --%>
            <form class="form-horizontal" name="bunkerConsumptionVoyageDetailForm"
                  novalidate>
                <div class="row">
                    <div class="col-sm-4 col-md-4 col-lg-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Vessel Name<span style="color:red;">*</span></label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm"
                                       ng-model="detailHeader.vesselName" readonly />
                            </div>
                        </div>
                    </div>
                    <div class="col-sm-4 col-md-4 col-lg-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Voyage No<span style="color:red;">*</span></label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm"
                                       ng-model="detailHeader.voyageId" readonly />
                            </div>
                        </div>
                    </div>
                    <div class="col-sm-4 col-md-4 col-lg-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Voyage Date</label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm"
                                       ng-model="detailHeader.voyageDate" readonly />
                            </div>
                        </div>
                    </div>
                </div>
                <div class="row">
                    <div class="col-sm-4 col-md-4 col-lg-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Vessel Type</label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm"
                                       ng-model="detailHeader.vesselType" readonly />
                            </div>
                        </div>
                    </div>
                    <div class="col-sm-4 col-md-4 col-lg-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Company</label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm"
                                       ng-model="detailHeader.companyName" readonly />
                            </div>
                        </div>
                    </div>
                    <div class="col-sm-4 col-md-4 col-lg-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Leg</label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm"
                                       ng-model="detailHeader.leg" readonly />
                            </div>
                        </div>
                    </div>
                </div>
                <div class="row">
                    <div class="col-sm-4 col-md-4 col-lg-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Port</label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm"
                                       ng-model="detailHeader.port" readonly />
                            </div>
                        </div>
                    </div>
                </div>
            </form>

            <%-- Legs grid ------------------------------------------------------- --%>
            <div class="table-responsive" style="margin-top: 10px;">
                <table class="table table-striped table-bordered table-hover bunker-detail-table"
                       style="width:100%">
                    <thead style="background-color:#2c3e50;color:white;">
                        <tr>
                            <th rowspan="2" class="text-center">Sl No</th>
                            <th rowspan="2" class="text-center">Parameter</th>
                            <th rowspan="2" class="text-center">Date</th>
                            <th rowspan="2" class="text-center">Time</th>
                            <th colspan="2" class="text-center">Supply (MT)</th>
                            <th colspan="2" class="text-center">ROB (MT)</th>
                            <th colspan="2" class="text-center">Consumption (MT)</th>
                        </tr>
                        <tr>
                            <th class="text-center">F.O.</th>
                            <th class="text-center">G.O.</th>
                            <th class="text-center">F.O.</th>
                            <th class="text-center">G.O.</th>
                            <th class="text-center">F.O.</th>
                            <th class="text-center">G.O.</th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr ng-repeat="leg in detailLegs">
                            <td class="text-center">{{leg.slNo}}</td>
                            <td>{{leg.parameter}}</td>
                            <td>{{leg.date}}</td>
                            <td>{{leg.time}}</td>
                            <td class="text-right">{{leg.supplyFo | number:3}}</td>
                            <td class="text-right">{{leg.supplyDo | number:3}}</td>
                            <td class="text-right">{{leg.robFo    | number:3}}</td>
                            <td class="text-right">{{leg.robDo    | number:3}}</td>
                            <td class="text-right">{{leg.consumptionFo | number:3}}</td>
                            <td class="text-right">{{leg.consumptionDo | number:3}}</td>
                        </tr>
                        <tr ng-if="!detailLegs || detailLegs.length === 0">
                            <td colspan="10" class="text-center">No leg events found</td>
                        </tr>
                    </tbody>
                    <tfoot style="background-color:#f5f5f5; font-weight: bold;"
                           ng-if="detailLegs && detailLegs.length > 0">
                        <tr>
                            <td colspan="6" class="text-right">ROB</td>
                            <td class="text-right">{{detailClosingRobFo | number:3}}</td>
                            <td class="text-right">{{detailClosingRobDo | number:3}}</td>
                            <td></td>
                            <td></td>
                        </tr>
                        <tr>
                            <td colspan="6" class="text-right">Consumption</td>
                            <td></td>
                            <td></td>
                            <td class="text-right">{{detailTotalConsFo | number:3}}</td>
                            <td class="text-right">{{detailTotalConsDo | number:3}}</td>
                        </tr>
                    </tfoot>
                </table>
            </div>

            <div class="form-actions">
                <div class="row">
                    <div class="col-md-12 text-center">
                        <button class="btn btn-danger" type="button"
                                ng-click="closeThisDialog()">
                            <i class="fa fa-close"></i> Close
                        </button>
                    </div>
                </div>
            </div>

        </div>
    </div>
</div>
