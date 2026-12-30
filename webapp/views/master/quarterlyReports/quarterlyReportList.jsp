<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">

        <%@include file="/views/layout/panel-header.jsp"%>

        <div class="panel-body float-left padding-10" style="width: 100%;">
            <div class="table-responsive">
                <table class="table table-striped table-bordered table-hover dataTable no-footer">
                    <thead class="dataTables-Main-Head">
                        <tr>
                            <th class="sorting text-center" st-sort="reportDate">Date</th>
                            <th class="sorting text-center" st-sort="srNumber">SR No</th>
                            <th class="sorting text-center" st-sort="quarterCode">Quarter</th>
                            <th class="sorting text-center" st-sort="openDate">Open</th>
                            <th class="sorting text-center" st-sort="closeDate">Close</th>
                            <th class="text-center width_15">Action</th>
                        </tr>
                    </thead>
                    <tbody class="dataTables-Main-Body">
                        <tr ng-repeat="item in displayedCollection" ng-class="$index % 2 == 0 ? 'even' : 'odd'">
                            <td class="text-center">{{item.reportDate}}</td>
                            <td class="text-center">{{item.srNumber}}</td>
                            <td class="text-center font-blue" style="cursor:pointer"
                                title="Open Evidence Readiness Tracker for this quarter" ng-click="openTracker(item)">
                                <strong>{{item.quarterCode}}</strong>
                            </td>
                            <td class="text-center">{{item.openDate}}</td>
                            <td class="text-center">{{item.closeDate}}</td>
                            <td class="td-actions text-center">
                                <i class="fa fa-eye text-info" style="cursor:pointer" title="View" ng-click="viewRow(item.qrId)"></i>
                                <i class="fa fa-pencil text-success" style="cursor:pointer; margin-left:10px" title="Edit" ng-click="editRow(item.qrId)"></i>
                                <i class="fa fa-trash-o text-danger-dker" style="cursor:pointer; margin-left:10px" title="Delete" ng-click="deleteRow(item.qrId)"></i>
                            </td>
                        </tr>
                        <tr ng-if="!displayedCollection.length">
                            <td colspan="6" class="text-center text-danger">No records found.</td>
                        </tr>
                    </tbody>
                </table>
            </div>

            <!-- Hidden export link -->
            <a id="quarterlyExportLink" style="display:none" href="filePath/QuarterlyReport.xlsx" download="QuarterlyReport.xlsx"></a>

            <footer class="panel-footer panel-footer-list">
                <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
            </footer>
        </div>
    </div>
</div>
