<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>

<div class="breadcrumb-wrapper ng-scope">

    <div class="panel panel-default panel-default-list" st-persist="kpiTable" st-table="displayedCollection" st-safe-src="rowCollection">
        
        
        <%@include file="/views/layout/panel-header.jsp"%>

        <style>
            table {
                width: 100%;
                table-layout: fixed;
            }
            table td {
                word-wrap: break-word;
            }
            .tool-tip-span {
                cursor: pointer;
            }
        </style>

        <div class="panel-body float-left padding-0" style="width: 100%;">
            <div class="table-responsive">
                <table class="table table-striped table-hover dataTable no-footer">
                    <thead class="dataTables-Main-Head">
                        <tr>
                            <th class="sorting width_10" st-sort="gradeId">Grade Id</th>
                            <th class="sorting width_10" st-sort="scoreFrom">Score From</th>
                            <th class="sorting width_10" st-sort="scoreTo">Score To</th>
                            <th class="sorting width_10" st-sort="cycle">Cycle</th>
                            <th class="sorting width_15" st-sort="interpretation">Interpretation</th>
                            <th class="sorting width_15" st-sort="actionRequired">Action Required</th>
                            <th class="sorting width_10" st-sort="createdby">Created By</th>
                            <th class="sorting width_10" st-sort="createddate">Created Date</th>
                            <th class="sorting width_10" st-sort="liststatus">Status</th>
                            <th class="text-center width_10">Action</th>
                        </tr>
                    </thead>

                    <tbody class="dataTables-Main-Body">
                        <tr ng-repeat="objItem in displayedCollection" ng-class="$index % 2 == 0? 'even' : 'odd'">
                            
                            <!-- Grade ID with View Link & Tooltip -->
                            <td>
                                <a ng-click="view(objItem.gradeId)">
                                    <span tooltip="{{objItem.gradeId}}" class="tool-tip-span font-blue">{{objItem.gradeId}}</span>
                                </a>
                            </td>

                            <td data-toggle="tooltip" title="{{objItem.scoreFrom}}">{{objItem.scoreFrom}}</td>
                            <td data-toggle="tooltip" title="{{objItem.scoreTo}}">{{objItem.scoreTo}}</td>
                            <td data-toggle="tooltip" title="{{objItem.cycle}}">{{objItem.cycle}}</td>
                            <td data-toggle="tooltip" title="{{objItem.interpretation}}">{{objItem.interpretation}}</td>
                            <td data-toggle="tooltip" title="{{objItem.actionRequired}}">{{objItem.actionRequired}}</td>
                            <td data-toggle="tooltip" title="{{objItem.createdby}}">{{objItem.createdby}}</td>
                            <td data-toggle="tooltip" title="{{objItem.createddate}}">{{objItem.createddate}}</td>
                            <td data-toggle="tooltip" title="{{objItem.liststatus}}">{{objItem.liststatus}}</td>

                            <!-- Action Buttons with Security Check -->
                            <td class="td-actions text-center">
                                <security:authorize access="hasRole('${form_code}_${modify}')">
                                    <span class="edit-button padding-right-5" data-ng-click="editRow(objItem.gradeId)" tooltip="Edit Row">
                                        <i class="fa fa-pencil text-success"></i>
                                    </span>
                                </security:authorize>

                                <security:authorize access="hasRole('${form_code}_${delete}')">
                                    <span class="delete-button" data-ng-click="deleteRow(objItem.gradeId)" tooltip="Delete Row">
                                        <i class="fa fa-trash-o text-danger-dker"></i>
                                    </span>
                                </security:authorize>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>

            <!-- Footer -->
            <footer class="panel-footer panel-footer-list">
                <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
            </footer>
        </div>
    </div>
</div>