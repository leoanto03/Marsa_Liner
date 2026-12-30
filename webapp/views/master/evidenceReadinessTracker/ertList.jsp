<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-list" st-persist="gateOutTable" st-table="displayedCollection" st-safe-src="rowCollection">
        
        <%@include file="/views/layout/panel-header.jsp"%>

        <div class="panel-body float-left padding-0" style="width: 100%;">
            <br>
            <!-- SEARCH FILTERS -->
            <div class="row">
                <div class="col-md-3">
                    <div class="form-group">
                        <label class="col-md-5 control-label">From Date</label>
                        <div class="col-md-7 inputGroupContainer">
                            <ng-bs3-datepicker data-ng-model="legal.fromDate" date-format="DD/MM/YYYY" friendly-name="From Date" />
                        </div>
                    </div>
                </div>
                
                <div class="col-md-3">
                    <div class="form-group">
                        <label class="col-md-5 control-label">To Date</label>
                        <div class="col-md-7 inputGroupContainer">
                            <ng-bs3-datepicker data-ng-model="legal.toDate" date-format="DD/MM/YYYY" friendly-name="To Date" />
                        </div>
                    </div>
                </div>

                <div class="col-md-6">
                    <div class="text-center" style="margin-bottom: 15px;">
                        <button class="btn btn-success" type="button" ng-click="getList()">
                            <i class="fa fa-search"></i> Search
                        </button>
                        <button class="btn btn-primary" type="button" ng-click="exportExcel()">
                            <i class="fa fa-file-excel-o"></i> Export Excel
                        </button>
                    </div>
                </div>

                <!-- Hidden Export Link -->
                <a id="ertExportLink" style="display:none" href="filePath/ertReport.xls" download="ertReport.xls"></a>
            </div>

            <!-- DATA TABLE -->
            <div class="table-responsive">
                <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer">
                    <thead class="dataTables-Main-Head">
                        <tr>
                            <th class="sorting text-center" st-sort="claimCode">Claim Code</th>
                            <th class="sorting text-center" st-sort="claimType">Claim Type</th>
                            <th class="sorting text-center" st-sort="requiredDocType">Required Doc</th>
                            <th class="sorting text-center" st-sort="claimStatus">Current Status</th>
                        </tr>
                    </thead>
                    <tbody class="dataTables-Main-Body">
                        <tr ng-repeat="collection in displayedCollection" ng-class="$index % 2 == 0 ? 'even' : 'odd'">
                            <td class="text-center font-blue" style="cursor:pointer" ng-click="viewRow(collection.claimCode)">{{collection.claimCode}}</td>
                            <td class="text-center">{{collection.claimType}}</td>
                            <td class="text-center">{{collection.requiredDocType}}</td>
                            <td class="text-center" style="min-width:170px;">
                                <div style="font-weight:600;">{{collection.claimStatus}}</div>
                                <div class="progress" ng-if="collection.maxFlowOrderNo" style="height:16px; margin:5px 0 0; background:#eee;"
                                     title="Stage {{collection.flowOrderNo}} of {{collection.maxFlowOrderNo}}">
                                    <div class="progress-bar progress-bar-success" role="progressbar"
                                         ng-style="{width: progressPct(collection) + '%'}"
                                         style="min-width:24px; line-height:16px;">
                                        {{collection.flowOrderNo}}/{{collection.maxFlowOrderNo}}
                                    </div>
                                </div>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>

            <footer class="panel-footer panel-footer-list">
                <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
            </footer>
        </div>
    </div>
</div>