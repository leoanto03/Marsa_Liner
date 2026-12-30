<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
        <%@include file="/views/layout/panel-header.jsp"%>
        <div class="panel-body float-left padding-10" style="width: 100%;">
            <div class="table-responsive">
                <table class="table table-striped table-bordered table-hover dataTable no-footer">
                    <thead class="dataTables-Main-Head">
                        <tr>
                            <th class="sorting width_10" st-sort="insDocId">Doc ID</th>
                            <th class="sorting width_15" st-sort="insuranceCompany">Insurance Co.</th>
                            <th class="sorting width_15" st-sort="policyNumber">Policy Number</th>
                            <th class="sorting width_10" st-sort="policyStartDate">Start Date</th>
                            <th class="sorting width_10" st-sort="policyExpiryDate">End Date</th>
                            <th class="sorting width_10" st-sort="policyStatus">Status</th>
                            <th class="text-center width_10">Action</th>
                        </tr>
                    </thead>
                    <tbody class="dataTables-Main-Body">
                        <tr ng-repeat="item in displayedCollection" ng-class="$index % 2 == 0 ? 'even' : 'odd'">
                            <td class="font-blue" style="cursor:pointer" ng-click="viewcall(item.insDocId)">{{item.insDocId}}</td>
                            <td>{{item.insuranceCompany}}</td>
                            <td>{{item.policyNumber}}</td>
                            <td>{{item.policyStartDate}}</td>
                            <td>{{item.policyExpiryDate}}</td>
                            <td>
                                <span class="label label-success" ng-if="item.policyStatus=='ACTIVE'">Active</span>
                                <span class="label label-warning" ng-if="item.policyStatus=='EXPIRED'">Expired</span>
                                <span class="label label-default" ng-if="item.policyStatus=='INACTIVE'">Inactive</span>
                            </td>
                            <td class="td-actions text-center">
                                <i class="fa fa-pencil text-success" title="Edit" ng-click="editRow(item.insDocId)"></i>
                                <i class="fa fa-trash-o text-danger-dker" style="margin-left:10px" title="Delete" ng-click="deleteRow(item.insDocId)"></i>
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