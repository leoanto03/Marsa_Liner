<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
        <%@include file="/views/layout/panel-header.jsp"%>
        <div class="panel-body float-left padding-10" style="width: 100%;">
            <div class="table-responsive">
                <table class="table table-striped table-bordered table-hover dataTable no-footer">
                    <thead class="dataTables-Main-Head">
                        <tr>
                            <th class="sorting width_10" st-sort="documentId">Doc ID</th>
                            <th class="sorting width_15" st-sort="documentName">Doc Name</th>
                            <th class="sorting width_15" st-sort="documentNumber">Doc No</th>
                            <th class="sorting width_15" st-sort="docType">Doc Type</th>
                            <th class="sorting width_10" st-sort="issueDate">Issue Date</th>
                            <th class="sorting width_10" st-sort="expiryDate">Exp Date</th>
                            <th class="sorting width_10" st-sort="status">Status</th>
                            <th class="text-center width_10">Action</th>
                        </tr>
                    </thead>
                    <tbody class="dataTables-Main-Body">
                        <tr ng-repeat="item in displayedCollection" ng-class="$index % 2 == 0 ? 'even' : 'odd'">
                            <td class="font-blue" style="cursor:pointer" ng-click="viewCall(item.documentId)">{{item.documentId}}</td>
                            <td>{{item.documentName}}</td>
                            <td>{{item.documentNumber}}</td>
                            <td>{{item.docType}}</td>
                            <td>{{item.issueDate}}</td>
                            <td>{{item.expiryDate}}</td>
                            <td>
                                <span class="label label-success" ng-if="item.status=='ACTIVE'">Active</span>
                                <span class="label label-warning" ng-if="item.status=='EXPIRED'">Expired</span>
                                <span class="label label-default" ng-if="item.status=='INACTIVE'">Inactive</span>
                            </td>
                            <td class="td-actions text-center">
                                <i class="fa fa-pencil text-success" title="Edit" ng-click="editRow(item.documentId)"></i>
                                <i class="fa fa-trash-o text-danger-dker" style="margin-left:10px" title="Delete" ng-click="deleteRow(item.documentId)"></i>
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