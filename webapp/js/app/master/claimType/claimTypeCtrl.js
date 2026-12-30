'use strict';

// ================= LIST CONTROLLER =================
app.controller('claimTypeListCtrl', function (
    $scope, ngDialog, $stateParams, logger, $rootScope, $http, $state
) {

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.showEmptyLabel = false;
    $scope.offsetCount = 0;
    $scope.limitCount = 100;

    $rootScope.claimTypeListt = [];

    $scope.add = function () {
        $state.go('app.master.claimType.add');
    };

    $scope.editRow = function (claimTypeCode) {
        $state.go('app.master.claimType.edit', { claimTypeCode: claimTypeCode });
    };

    $scope.view = function (claimTypeCode) {
        $state.go('app.master.claimType.view', { claimTypeCode: claimTypeCode });
    };

    $scope.getList = function () {
        $http.get('api/claimType/list').success(function (data) {
            $scope.rowCollection = data || [];
            $rootScope.claimTypeListt = angular.copy($scope.rowCollection);
            $scope.showEmptyLabel = ($scope.rowCollection.length === 0);
        }).error(function () {
            logger.logError("Error! Please try again.");
        });
    };

    $scope.getList();

    $scope.deleteRow = function (claimTypeCode) {
        ngDialog.openConfirm().then(function () {
            $http.post('api/claimType/delete', claimTypeCode)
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
app.controller('claimTypeAddEditCtrl', function (
    $scope, logger, $rootScope, $stateParams, $http, $state, validationService, toaster
) {

    $scope.claimType = {
        claimTypeCode: '',
        claimTypeName: '',
        status: true
    };

    $scope.isEdit = false;
    $scope.isView = ($state.current.name === 'app.master.claimType.view');

    var typeId = $stateParams.claimTypeCode;

    if (typeId) {
        $scope.isEdit = !$scope.isView;

        $http.post('api/claimType/edit?claimTypeCode=' + typeId)
            .success(function (data) {
                if (data) {
                    $scope.claimType = {
                        claimTypeCode: data.claimTypeCode,
                        claimTypeName: data.claimTypeName,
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
        $state.go('app.master.claimType.list');
    };

    $scope.save = function (claimTypeForm) {
        if (new validationService().checkFormValidity(claimTypeForm)) {
            if (isDuplicateName($scope.claimType.claimTypeName)) {
                logger.logError("Claim Type Name already exists!");
                return;
            }

            $http.post('api/claimType/insert', $scope.claimType)
                .success(function (data) {
                    if (data.isSuccess) {
                        logger.logSuccess("Saved Successfully!");
                        $scope.cancel();
                    } else {
                        logger.logError(data.message);
                    }
                });
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(claimTypeForm.$validationSummary), 10000, 'trustedHtml');
        }
    };

    $scope.update = function (claimTypeForm) {
        if (new validationService().checkFormValidity(claimTypeForm)) {
            if (isDuplicateNameEdit($scope.claimType.claimTypeName, $scope.claimType.claimTypeCode)) {
                logger.logError("Claim Type Name already exists!");
                return;
            }

            $http.post('api/claimType/update', $scope.claimType)
                .success(function (data) {
                    if (data.isSuccess) {
                        logger.logSuccess("Updated Successfully!");
                        $scope.cancel();
                    } else {
                        logger.logError(data.message);
                    }
                });
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(claimTypeForm.$validationSummary), 10000, 'trustedHtml');
        }
    };

    function isDuplicateName(name) {
        if (!name) return false;
        return ($rootScope.claimTypeListt || []).some(function (item) {
            return item.claimTypeName && item.claimTypeName.toLowerCase() === name.toLowerCase();
        });
    }

    function isDuplicateNameEdit(name, code) {
        if (!name) return false;
        return ($rootScope.claimTypeListt || []).some(function (item) {
            return item.claimTypeName && item.claimTypeName.toLowerCase() === name.toLowerCase()
                && item.claimTypeCode !== code;
        });
    }

    $scope.reset = function () {
        if (!$scope.isEdit) {
            $scope.claimType = { claimTypeCode: '', claimTypeName: '', status: true };
        } else {
            $http.post('api/claimType/edit?claimTypeCode=' + typeId)
                .success(function (data) {
                    if (data) {
                        $scope.claimType = {
                            claimTypeCode: data.claimTypeCode,
                            claimTypeName: data.claimTypeName,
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
