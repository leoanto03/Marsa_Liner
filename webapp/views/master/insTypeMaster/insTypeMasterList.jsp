<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
        <%@include file="/views/layout/panel-header.jsp"%>
        <div class="panel-body float-left padding-10" style="width: 100%;">
            <div class="table-responsive" style="border: 1px solid #CCC;">
                <table class="table table-striped table-bordered table-hover dataTable no-footer">
                    <thead style="background-color: #e2e2e2;">
                        <tr>
                            <th class="sorting width_15" st-sort="insTypeCode">Ins Type Code</th>
                            <th class="sorting width_15" st-sort="insTypeShortName">Short Name</th>
                            <th class="sorting width_20" st-sort="insTypeName">Ins Type Name</th>
                            <th class="sorting width_15" st-sort="insCategory">Category</th>
                            <th class="sorting width_10" st-sort="isActive">Active</th>
                            <th class="text-center width_10">Action</th>
                        </tr>
                    </thead>
                    <tbody class="dataTables-Main-Body">
                        <tr ng-repeat="item in displayedCollection" ng-class="$index % 2 == 0 ? 'even' : 'odd'">
                            <td class="font-blue" ng-click="viewRow(item.insTypeCode)" style="cursor: pointer;">{{item.insTypeCode}}</td>
                            <td>{{item.insTypeShortName}}</td>
                            <td>{{item.insTypeName}}</td>
                            <td>{{item.insCategory}}</td>
                            <td>
                                <span class="label label-success" ng-if="item.active">Active</span>
                                <span class="label label-danger" ng-if="!item.active">Inactive</span>
                            </td>
                            <td class="td-actions text-center">
                                <i class="fa fa-pencil text-success" style="cursor:pointer" data-toggle="tooltip" title="Edit" ng-click="editRow(item.insTypeCode)"></i>
                                <i class="fa fa-trash-o text-danger-dker" style="cursor:pointer; margin-left:10px" data-toggle="tooltip" title="Delete" ng-click="deleteRow(item.insTypeCode)"></i>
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