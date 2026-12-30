<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-list" st-persist="kpiTable" st-table="displayedCollection" st-safe-src="rowCollection">
        <%@include file="/views/layout/panel-header.jsp"%>
        
        <div class="panel-body float-left padding-0" style="width: 100%;">
            <div class="table-responsive" style="border: 1px solid #CCC;">
                <table class="table table-striped table-bordered table-hover dataTable no-footer">
                    <thead class="dataTables-Main-Head">
                        <tr>
                            <th class="sorting width_10" st-sort="esCode">ES Code</th>
                            <th class="sorting width_10" st-sort="entity">Entity</th>
                            <th class="sorting width_15" st-sort="efreq">Evaluation Frequency</th>
                            <th class="sorting width_15" st-sort="schemeName">Scheme Name</th>
                            <th class="sorting width_10" st-sort="validFrom">Valid From</th>
                            <th class="sorting width_10" st-sort="validTill">Valid Till</th>
                            <th class="sorting width_10" st-sort="createdBy">Created By</th>
                            <th class="sorting width_10" st-sort="createdDate">Created Date</th>
                            <th class="sorting width_10 text-center">Action</th>
                        </tr>
                    </thead>
                    <tbody class="dataTables-Main-Body">
                        <tr ng-repeat="item in displayedCollection" ng-class="$index % 2 == 0? 'even' : 'odd'">
                            <td class="font-blue" style="cursor: pointer;" ng-click="view(item.esCode)">{{item.esCode}}</td>
                            <td>{{item.entity}}</td>
                            <td>{{item.efreq}}</td>
                            <td>{{item.schemeName}}</td>
                            <td>{{item.validFrom}}</td>
                            <td>{{item.validTill}}</td>
                            <td>{{item.createdBy}}</td>
                            <td>{{item.createdDate}}</td>
                            <td class="td-actions text-center">
                                <i class="fa fa-pencil text-success" title="Edit" style="cursor: pointer;" ng-click="editRow(item.esCode)"></i>
                                <i class="fa fa-trash-o text-danger-dker" title="Delete" style="cursor: pointer; margin-left: 8px;" ng-click="deleteRow(item.esCode)"></i>
                                <i class="fa fa-eye text-info" title="View" style="cursor: pointer; margin-left: 8px;" ng-click="view(item.esCode)"></i>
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