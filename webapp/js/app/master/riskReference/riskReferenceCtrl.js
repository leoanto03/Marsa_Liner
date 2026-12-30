'use strict';

// ================= LIST CONTROLLER =================
app.controller('riskReferenceListCtrl', function (
    $scope, ngDialog, $stateParams, logger, $rootScope, $http, $state
) {

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.showEmptyLabel = false;
    $scope.offsetCount = 0;
    $scope.limitCount = 100;

    $rootScope.riskReferenceListt = [];

    $scope.add = function () {
        $state.go('app.master.riskReference.add');
    };

    $scope.editRow = function (riskReferenceCode) {
        $state.go('app.master.riskReference.edit', { riskReferenceCode: riskReferenceCode });
    };

    $scope.view = function (riskReferenceCode) {
        $state.go('app.master.riskReference.view', { riskReferenceCode: riskReferenceCode });
    };

    $scope.getList = function () {
        $http.get('api/riskReference/list').success(function (data) {
            $scope.rowCollection = data || [];
            $rootScope.riskReferenceListt = angular.copy($scope.rowCollection);
            $scope.showEmptyLabel = ($scope.rowCollection.length === 0);
        }).error(function () {
            logger.logError("Error! Please try again.");
        });
    };

    $scope.getList();

    $scope.deleteRow = function (riskReferenceCode) {
        ngDialog.openConfirm().then(function () {
            $http.post('api/riskReference/delete', riskReferenceCode)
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
app.controller('riskReferenceAddEditCtrl', function (
    $scope, logger, $rootScope, $stateParams, $http, $state, validationService, toaster
) {

    $scope.riskReference = {
        riskReferenceCode: '',
        riskReferenceName: '',
        status: true
    };

    $scope.isEdit = false;
    $scope.isView = ($state.current.name === 'app.master.riskReference.view');

    var typeId = $stateParams.riskReferenceCode;

    if (typeId) {
        $scope.isEdit = !$scope.isView;

        $http.post('api/riskReference/edit?riskReferenceCode=' + typeId)
            .success(function (data) {
                if (data) {
                    $scope.riskReference = {
                        riskReferenceCode: data.riskReferenceCode,
                        riskReferenceName: data.riskReferenceName,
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
        $state.go('app.master.riskReference.list');
    };

    $scope.save = function (riskReferenceForm) {
        if (new validationService().checkFormValidity(riskReferenceForm)) {
            if (isDuplicateName($scope.riskReference.riskReferenceName)) {
                logger.logError("Risk Reference Name already exists!");
                return;
            }

            $http.post('api/riskReference/insert', $scope.riskReference)
                .success(function (data) {
                    if (data.isSuccess) {
                        logger.logSuccess("Saved Successfully!");
                        $scope.cancel();
                    } else {
                        logger.logError(data.message);
                    }
                });
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(riskReferenceForm.$validationSummary), 10000, 'trustedHtml');
        }
    };

    $scope.update = function (riskReferenceForm) {
        if (new validationService().checkFormValidity(riskReferenceForm)) {
            if (isDuplicateNameEdit($scope.riskReference.riskReferenceName, $scope.riskReference.riskReferenceCode)) {
                logger.logError("Risk Reference Name already exists!");
                return;
            }

            $http.post('api/riskReference/update', $scope.riskReference)
                .success(function (data) {
                    if (data.isSuccess) {
                        logger.logSuccess("Updated Successfully!");
                        $scope.cancel();
                    } else {
                        logger.logError(data.message);
                    }
                });
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(riskReferenceForm.$validationSummary), 10000, 'trustedHtml');
        }
    };

    function isDuplicateName(name) {
        if (!name) return false;
        return ($rootScope.riskReferenceListt || []).some(function (item) {
            return item.riskReferenceName && item.riskReferenceName.toLowerCase() === name.toLowerCase();
        });
    }

    function isDuplicateNameEdit(name, code) {
        if (!name) return false;
        return ($rootScope.riskReferenceListt || []).some(function (item) {
            return item.riskReferenceName && item.riskReferenceName.toLowerCase() === name.toLowerCase()
                && item.riskReferenceCode !== code;
        });
    }

    $scope.reset = function () {
        if (!$scope.isEdit) {
            $scope.riskReference = { riskReferenceCode: '', riskReferenceName: '', status: true };
        } else {
            $http.post('api/riskReference/edit?riskReferenceCode=' + typeId)
                .success(function (data) {
                    if (data) {
                        $scope.riskReference = {
                            riskReferenceCode: data.riskReferenceCode,
                            riskReferenceName: data.riskReferenceName,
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
