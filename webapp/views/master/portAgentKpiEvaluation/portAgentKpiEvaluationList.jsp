<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
        <%@include file="/views/layout/panel-header.jsp"%>
        <div class="panel-body float-left padding-0" style="width: 100%;">
            <div class="table-responsive">
                <table class="table table-striped table-bordered table-hover dataTable no-footer">
                    <thead class="dataTables-Main-Head">
                        <tr>
                            <th class="sorting width_10" st-sort="portcode">ID</th>
                            <th class="sorting width_20" st-sort="agentName">Agent</th>
                            <th class="sorting width_20" st-sort="schemeName">Scheme</th>
                            <th class="sorting width_15" st-sort="evalFreq">Frequency Type</th>
                            <th class="sorting width_15" st-sort="interpretation">Interpretation</th>
                            <th class="text-center width_10">Action</th>
                        </tr>
                    </thead>
                    <tbody class="dataTables-Main-Body">
                        <tr ng-repeat="item in displayedCollection" ng-class="$index % 2 == 0? 'even' : 'odd'">
                            <td class="font-blue" style="cursor:pointer" ng-click="view(item.portcode)">{{item.portcode}}</td>
                            <td>{{item.agentName}}</td>
                            <td>{{item.schemeName}}</td>
                            <td>{{item.evalFreq}}</td>
                            <td>{{item.interpretation}}</td>
                            <td class="td-actions text-center">
                                <i class="fa fa-pencil text-success" title="Edit" ng-click="editRow(item.portcode)"></i>
                                <i class="fa fa-trash-o text-danger-dker" style="margin-left:10px" title="Delete" ng-click="deleteRow(item.portcode)"></i>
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