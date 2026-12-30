<div class="wrapper-md" ng-controller="unifiedReportCtrl">
    <div class="panel panel-default">
        <div class="panel-heading padding-0">
            <ul class="nav nav-tabs nav-justified">
                <li ng-class="{active: activeTab === 'PERFORMANCE'}" ng-hide="userDetails.agent">
                    <a href ng-click="setTab('PERFORMANCE')">
                        <i class="fa fa-tachometer"></i> Performance Tracker
                    </a>
                </li>
                <li ng-class="{active: activeTab === 'FORECAST'}"  ng-hide="!userDetails.agent">
                    <a href ng-click="setTab('FORECAST')">
                        <i class="fa fa-line-chart"></i> Agent Forecast Report
                    </a>
                </li>
            </ul>
        </div>

        <div class="panel-body">
            <div ng-if="activeTab === 'PERFORMANCE' && !userDetails.agent" ng-controller="salesRptCtrl">
                <div ng-include="'views/reports/sales/dailysalesRptBTLAdd'"></div>
            </div>

            <div ng-if="activeTab === 'FORECAST'" ng-controller="agentPerformanceTrackerCtrl">
                <div ng-include="'views/reports/sales/agentPerformanceTracker'"></div>
            </div>
        </div>
    </div>
</div>