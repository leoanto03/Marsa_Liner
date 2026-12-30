'use strict';

// ================= LIST CONTROLLER =================
app.controller('riskTypeListCtrl', function (
    $scope, ngDialog, $stateParams, logger, $rootScope, $http, $state
) {

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.showEmptyLabel = false;
    $scope.offsetCount = 0;
    $scope.limitCount = 100;

    $rootScope.riskTypeListt = [];

    $scope.add = function () {
        $state.go('app.master.riskType.add');
    };

    $scope.editRow = function (riskTypeCode) {
        $state.go('app.master.riskType.edit', { riskTypeCode: riskTypeCode });
    };

    $scope.view = function (riskTypeCode) {
        $state.go('app.master.riskType.view', { riskTypeCode: riskTypeCode });
    };

    $scope.getList = function () {
        $http.get('api/riskType/list').success(function (data) {
            $scope.rowCollection = data || [];
            $rootScope.riskTypeListt = angular.copy($scope.rowCollection);
            $scope.showEmptyLabel = ($scope.rowCollection.length === 0);
        }).error(function () {
            logger.logError("Error! Please try again.");
        });
    };

    $scope.getList();

    $scope.deleteRow = function (riskTypeCode) {
        ngDialog.openConfirm().then(function () {
            $http.post('api/riskType/delete', riskTypeCode)
                .success(function (data) {
                    if (data === true) {
                        logger.logSuccess("Deleted Successfully");
                        $state.reload();
                    } else {
                        logger.logError("Error in Delete");
                    }
                })
                .error(function () {
                    logger.logError("Error in deleting record!");
                });
        });
    };
});


// ================= ADD / EDIT / VIEW CONTROLLER =================
app.controller('riskTypeAddEditCtrl', function (
    $scope, logger, $rootScope, $stateParams, $http, $state, validationService, toaster
) {

    $scope.riskType = {
        riskTypeCode: '',
        riskTypeName: '',
        status: true
    };

    $scope.isEdit = false;
    $scope.isView = ($state.current.name === 'app.master.riskType.view');

    var typeId = $stateParams.riskTypeCode;

    if (typeId) {
        $scope.isEdit = !$scope.isView;

        $http.post('api/riskType/edit?riskTypeCode=' + typeId)
            .success(function (data) {
                if (data) {
                    $scope.riskType = {
                        riskTypeCode: data.riskTypeCode,
                        riskTypeName: data.riskTypeName,
                        status: data.status,
                        createdby: data.createdby,
                        createddate: data.createddate,
                        modifiedby: data.modifiedby,
                        modifieddate: data.modifieddate,
                    };
                }
            });
    }

    $scope.cancel = function () {
        $state.go('app.master.riskType.list');
    };

    $scope.save = function (riskTypeForm) {
        if (new validationService().checkFormValidity(riskTypeForm)) {
            if (isDuplicateName($scope.riskType.riskTypeName)) {
                logger.logError("Risk Type Name already exists!");
                return;
            }

            $http.post('api/riskType/insert', $scope.riskType)
                .success(function (data) {
                    if (data.isSuccess) {
                        logger.logSuccess("Saved Successfully!");
                        $scope.cancel();
                    } else {
                        logger.logError(data.message);
                    }
                });
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(riskTypeForm.$validationSummary), 10000, 'trustedHtml');
        }
    };

    $scope.update = function (riskTypeForm) {
        if (new validationService().checkFormValidity(riskTypeForm)) {
            if (isDuplicateNameEdit($scope.riskType.riskTypeName, $scope.riskType.riskTypeCode)) {
                logger.logError("Risk Type Name already exists!");
                return;
            }

            $http.post('api/riskType/update', $scope.riskType)
                .success(function (data) {
                    if (data.isSuccess) {
                        logger.logSuccess("Updated Successfully!");
                        $scope.cancel();
                    } else {
                        logger.logError(data.message);
                    }
                });
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(riskTypeForm.$validationSummary), 10000, 'trustedHtml');
        }
    };

    function isDuplicateName(name) {
        if (!name) return false;
        return ($rootScope.riskTypeListt || []).some(function (item) {
            return item.riskTypeName && item.riskTypeName.toLowerCase() === name.toLowerCase();
        });
    }

    function isDuplicateNameEdit(name, code) {
        if (!name) return false;
        return ($rootScope.riskTypeListt || []).some(function (item) {
            return item.riskTypeName && item.riskTypeName.toLowerCase() === name.toLowerCase()
                && item.riskTypeCode !== code;
        });
    }

    $scope.reset = function () {
        if (!$scope.isEdit) {
            $scope.riskType = { riskTypeCode: '', riskTypeName: '', status: true };
        } else {
            $http.post('api/riskType/edit?riskTypeCode=' + typeId)
                .success(function (data) {
                    if (data) {
                        $scope.riskType = {
                            riskTypeCode: data.riskTypeCode,
                            riskTypeName: data.riskTypeName,
                            status: data.status,
                            createdby: data.createdby,
                            createddate: data.createddate,
                            modifiedby: data.modifiedby,
                            modifieddate: data.modifieddate,
                        };
                    }
                });
        }
    };
});
