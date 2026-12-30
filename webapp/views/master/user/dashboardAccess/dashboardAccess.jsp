<div class="panel-body padder-lg" ng-init="loadDashboardAccess()">
    <input type="hidden" value="${form_code}" id="form_code_id">
    <div class="row">
        <div class="col-md-12">
            <div class="panel panel-default">
                <div class="panel-heading">
                    <span class="font-bold">Dashboard Access Setup</span>
                    <div class="pull-right">
                        <button type="button" class="btn btn-default btn-xs" ng-click="backToDashboard()">Back to Dashboard</button>
                        <button type="button" class="btn btn-default btn-xs" ng-click="loadDashboardAccess()" ng-disabled="saving">Reload</button>
                        <button type="button" class="btn btn-success btn-xs" ng-click="saveDashboardAccess()" ng-if="canEdit" ng-disabled="saving">Save Access Rules</button>
                    </div>
                </div>
                <div class="panel-body">
                    <div class="alert alert-info" ng-if="loading">Loading dashboard headings and current access rules…</div>
                    <div class="alert alert-danger" ng-if="accessDenied">{{message}}</div>
                    <div ng-if="!loading && !accessDenied">
                        <div class="text-muted m-b-sm">
                            <p class="m-b-xs">For each heading, the first matching step decides:</p>
                            <ol class="m-b-xs">
                                <li>the login is under <strong>Users denied</strong> &rarr; hidden</li>
                                <li>the login is under <strong>Users allowed</strong> &rarr; shown</li>
                                <li>the login's department or designation is <strong>denied</strong> &rarr; hidden</li>
                                <li>a ticked box, allowed department or allowed designation matches &rarr; shown</li>
                            </ol>
                            <p class="m-b-xs">Department and designation rules apply to staff logins only. An agent login sees a heading only through <strong>All agent users</strong>, <strong>All signed-in users</strong> or by name.</p>
                            <p class="m-b-0">A heading whose name contains <strong>&gt;</strong> sits inside the heading before it, so that heading must be allowed too.</p>
                        </div>
                        <div class="alert alert-warning" ng-if="!canEdit">You can view these rules but not change them.</div>
                        <div class="row m-b-sm">
                            <div class="col-md-5">
                                <input type="text" class="form-control" ng-model="searchText" placeholder="Search dashboard headings">
                            </div>
                            <div class="col-md-7 text-right text-muted p-t-7">
                                Company scope applies to all rules within that heading.
                            </div>
                        </div>
                        <div class="panel panel-default" ng-repeat="widget in filteredWidgets() track by widget.widgetCode">
                            <div class="panel-heading clearfix">
                                <span class="font-bold">{{widget.widgetName}}</span>
                                <span class="text-muted"> — {{widget.widgetGroup}}</span>
                                <span class="pull-right text-muted">{{widget.widgetCode}}</span>
                            </div>
                            <div class="panel-body dashboard-access-widget">
                                <div class="row">
                                    <div class="col-md-3">
                                        <label>Company scope</label>
                                        <select class="form-control input-sm" ng-model="widget.companyCode" ng-disabled="!canEdit"
                                                ng-options="company.id as company.text for company in companies"></select>
                                        <div class="checkbox m-t-sm">
                                            <label><input type="checkbox" ng-model="widget.allUsers" ng-disabled="!canEdit"> All signed-in users</label>
                                        </div>
                                        <div class="checkbox">
                                            <label><input type="checkbox" ng-model="widget.allAgents" ng-disabled="!canEdit"> All agent users</label>
                                        </div>
                                    </div>
                                    <div class="col-md-3">
                                        <label>Departments allowed</label>
                                        <select multiple size="6" class="form-control input-sm" ng-model="widget.departments" ng-disabled="!canEdit"
                                                ng-options="department.id as department.text for department in departments"></select>
                                    </div>
                                    <div class="col-md-3">
                                        <label>Designations allowed</label>
                                        <select multiple size="6" class="form-control input-sm" ng-model="widget.designations" ng-disabled="!canEdit"
                                                ng-options="designation.id as designation.text for designation in designations"></select>
                                    </div>
                                    <div class="col-md-3">
                                        <label>Users allowed</label>
                                        <select multiple size="6" class="form-control input-sm" ng-model="widget.allowedUsers" ng-disabled="!canEdit"
                                                ng-options="user.id as user.text for user in users"></select>
                                    </div>
                                </div>
                                <div class="row m-t-sm">
                                    <div class="col-md-3 col-md-offset-3">
                                        <label class="text-danger">Departments denied</label>
                                        <select multiple size="4" class="form-control input-sm" ng-model="widget.deniedDepartments" ng-disabled="!canEdit"
                                                ng-options="department.id as department.text for department in departments"></select>
                                    </div>
                                    <div class="col-md-3">
                                        <label class="text-danger">Designations denied</label>
                                        <select multiple size="4" class="form-control input-sm" ng-model="widget.deniedDesignations" ng-disabled="!canEdit"
                                                ng-options="designation.id as designation.text for designation in designations"></select>
                                    </div>
                                    <div class="col-md-3">
                                        <label class="text-danger">Users denied</label>
                                        <select multiple size="4" class="form-control input-sm" ng-model="widget.deniedUsers" ng-disabled="!canEdit"
                                                ng-options="user.id as user.text for user in users"></select>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>
