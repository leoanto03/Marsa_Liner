'use strict';

app.controller('dashboardAccessCtrl', function($scope, $http, $state, $filter, logger) {
    $scope.widgets = [];
    $scope.departments = [];
    $scope.designations = [];
    $scope.users = [];
    $scope.companies = [];
    $scope.loading = false;
    $scope.saving = false;
    $scope.accessDenied = false;
    $scope.canManage = false;
    $scope.canEdit = false;
    $scope.message = '';
    $scope.searchText = '';

    $scope.loadDashboardAccess = function() {
        $scope.loading = true;
        $scope.accessDenied = false;
        $http.get('app/dashboard/access/setup').success(function(data) {
            $scope.loading = false;
            $scope.canManage = data.canManage === true;
            $scope.canEdit = data.canEdit === true;
            if (data.success !== true || !$scope.canManage) {
                $scope.accessDenied = true;
                $scope.message = data.message || 'You do not have permission to open Dashboard Access Setup.';
                return;
            }
            $scope.widgets = data.widgets || [];
            $scope.departments = data.departments || [];
            $scope.designations = data.designations || [];
            $scope.users = data.users || [];
            $scope.companies = data.companies || [];
            angular.forEach($scope.widgets, function(widget) {
                widget.companyCode = widget.companyCode || 'ALL';
                widget.departments = widget.departments || [];
                widget.designations = widget.designations || [];
                widget.allowedUsers = widget.allowedUsers || [];
                widget.deniedDepartments = widget.deniedDepartments || [];
                widget.deniedDesignations = widget.deniedDesignations || [];
                widget.deniedUsers = widget.deniedUsers || [];
            });
        }).error(function() {
            $scope.loading = false;
            $scope.accessDenied = true;
            $scope.message = 'Unable to load dashboard access settings.';
        });
    };

    $scope.filteredWidgets = function() {
        return $filter('filter')($scope.widgets, $scope.searchText);
    };

    $scope.saveDashboardAccess = function() {
        if (!$scope.canEdit || $scope.saving) {
            return;
        }
        $scope.saving = true;
        $http.post('app/dashboard/access/setup', $scope.widgets).success(function(data) {
            $scope.saving = false;
            if (data.success === true) {
                logger.logSuccess(data.message || 'Dashboard access rules saved successfully.');
                $scope.loadDashboardAccess();
            } else {
                logger.logError(data.message || 'Unable to save dashboard access rules.');
            }
        }).error(function() {
            $scope.saving = false;
            logger.logError('Unable to save dashboard access rules.');
        });
    };

    $scope.backToDashboard = function() {
        $state.go('app.master.dashboard');
    };
});
