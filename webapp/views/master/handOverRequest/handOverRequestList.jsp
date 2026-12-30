<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
        <%@include file="/views/layout/panel-header.jsp"%>
        <div class="panel-body float-left padding-0" style="width: 100%;">
            <div class="table-responsive">
                <table class="table table-striped table-bordered table-hover dataTable no-footer">
                    <thead class="dataTables-Main-Head">
                        <tr>
                            <th class="sorting width_15" st-sort="horCode">HandOver Code</th>
                            <th class="sorting width_15" st-sort="activeAgentId">Old Agent</th>
                            <th class="sorting width_15" st-sort="preActiveAgentId">New Agent</th>
                            <th class="sorting width_15" st-sort="createdBy">Created By</th>
                            <th class="sorting width_10" st-sort="status">Status</th>
                            <th class="sorting width_15" st-sort="approvedBy">Approved By</th>
                            <th class="text-center width_15">Action</th>
                        </tr>
                    </thead>
                    <tbody class="dataTables-Main-Body">
                        <tr ng-repeat="item in displayedCollection" ng-class="$index % 2 == 0? 'even' : 'odd'">
                            <td class="font-blue" style="cursor:pointer" ng-click="view(item.sno)">{{item.horCode}}</td>
                            <td>{{item.activeAgentId}}</td>
                            <td>{{item.preActiveAgentId}}</td>
                            <td>{{item.createdBy}}</td>
                            <td><span class="label label-info">{{item.status}}</span></td>
                            <td>{{item.approvedBy || '-'}}</td>
                            <td class="td-actions text-center">
                                <i class="fa fa-pencil text-success" title="Edit" ng-if="item.status === 'Awaiting For Approval'" ng-click="editRow(item.sno)"></i>
                                <i class="fa fa-trash-o text-danger-dker" style="margin-left:10px" ng-if="item.status === 'Awaiting For Approval'" ng-click="deleteRow(item.sno)"></i>
                                <i class="fa fa-eye text-success" style="margin-left:10px" title="View" ng-if="item.status === 'Awaiting For Approval'" ng-click="view(item.sno)"></i>
                                <i class="fa fa-check text-primary" style="margin-left:10px" title="Approve" ng-if="item.status === 'Awaiting For Approval'" ng-click="approve(item.sno)"></i>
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