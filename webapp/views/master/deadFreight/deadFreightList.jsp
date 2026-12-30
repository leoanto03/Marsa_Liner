


<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
        <%@include file="/views/layout/panel-header.jsp"%>
        <div class="panel-body float-left padding-0" style="width: 100%;">
            <div class="table-responsive">
                <table class="table table-striped table-bordered table-hover dataTable no-footer">
                    <thead class="dataTables-Main-Head">
                        <tr>
                            <th class="sorting width_10" st-sort="code">Code</th>
                            <th class="sorting width_20" st-sort="feederOperator">Party Involved</th>
                            <th class="sorting width_15" st-sort="service">Service</th>
                            <th class="sorting width_15" st-sort="vessel">Vessel</th>
                            <th class="sorting width_30" st-sort="remarks">Remarks</th>
                            <th class="text-center width_10">Actions</th>
                        </tr>
                    </thead>
                    <tbody class="dataTables-Main-Body">
                        <tr ng-repeat="item in displayedCollection">
                            <td class="font-blue" ng-click="view(item.code)" style="cursor:pointer">{{item.code}}</td>
                            <td>{{item.feederOperator}}</td>
                            <td>{{item.service}}</td>
                            <td>{{item.vessel}}</td>
                            <td>{{item.remarks}}</td>
                            <td class="td-actions text-center">
                                <security:authorize access="hasRole('${ROLE_MODIFIER}')">
                                    <i class="fa fa-pencil text-success" style="cursor:pointer" title="Edit" ng-click="editRow(item)"></i>
                                </security:authorize>
                                <security:authorize access="hasRole('${ROLE_DELETE}')">
                                    <i class="fa fa-trash-o text-danger-dker" style="cursor:pointer; margin-left:10px" title="Delete" ng-click="deleteRow(item)"></i>
                                </security:authorize>
                                <i class="fa fa-eye text-info" style="cursor:pointer; margin-left:10px" title="View" ng-click="view(item.code)"></i>
                                <i class="fa fa-download text-primary" style="cursor:pointer; margin-left:10px" title="Download Slot Agreement (filled)" ng-click="downloadDoc(item.code)"></i>
                                <label class="text-success" style="cursor:pointer; margin-left:10px; margin-bottom:0" title="Upload Signed Copy">
                                    <i class="fa fa-upload"></i>
                                    <input type="file" style="display:none" onchange="angular.element(this).scope().uploadSigned(this, '{{item.code}}')" />
                                </label>
                                <i class="fa fa-folder-open text-warning" style="cursor:pointer; margin-left:10px" title="View Signed Copies" ng-click="viewSigned(item.code)"></i>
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

<!-- Signed copies popup (consolidated view) -->
<script type="text/ng-template" id="dfSignedDialog">
    <div class="ngdialog-content" style="padding:18px;">
        <h4 style="margin-top:0;">Signed Copies</h4>
        <table class="table table-bordered table-striped">
            <thead><tr><th>File</th><th>Uploaded By</th><th>Uploaded</th><th class="text-center" style="width:40px;"></th></tr></thead>
            <tbody>
                <tr ng-repeat="d in signedDocs">
                    <td><a ng-click="openSignedFile(d.filePath)" style="cursor:pointer" class="text-info"><i class="fa fa-paperclip"></i> {{d.fileName}}</a></td>
                    <td>{{d.uploadedBy}}</td>
                    <td>{{d.uploadedDate}}</td>
                    <td class="text-center"><i class="fa fa-trash-o text-danger" style="cursor:pointer" ng-click="deleteSignedDoc(d.signedId)"></i></td>
                </tr>
                <tr ng-if="!signedDocs.length"><td colspan="4" class="text-center text-muted">No signed copies uploaded yet.</td></tr>
            </tbody>
        </table>
        <div class="text-right"><button class="btn btn-sm btn-default" ng-click="closeThisDialog()">Close</button></div>
    </div>
</script>