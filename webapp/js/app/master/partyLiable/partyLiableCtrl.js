'use strict';

// ================= LIST CONTROLLER =================
app.controller('partyLiableListCtrl', function (
    $scope, ngDialog, $stateParams, logger, $rootScope, $http, $state
) {

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.showEmptyLabel = false;
    $scope.offsetCount = 0;
    $scope.limitCount = 100;

    $rootScope.partyLiableListt = [];

    $scope.add = function () {
        $state.go('app.master.partyLiable.add');
    };

    $scope.editRow = function (partyLiableCode) {
        $state.go('app.master.partyLiable.edit', { partyLiableCode: partyLiableCode });
    };

    $scope.view = function (partyLiableCode) {
        $state.go('app.master.partyLiable.view', { partyLiableCode: partyLiableCode });
    };

    $scope.getList = function () {
        $http.get('api/partyLiable/list').success(function (data) {
            $scope.rowCollection = data || [];
            $rootScope.partyLiableListt = angular.copy($scope.rowCollection);
            $scope.showEmptyLabel = ($scope.rowCollection.length === 0);
        }).error(function () {
            logger.logError("Error! Please try again.");
        });
    };

    $scope.getList();

    $scope.deleteRow = function (partyLiableCode) {
        ngDialog.openConfirm().then(function () {
            $http.post('api/partyLiable/delete', partyLiableCode)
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
app.controller('partyLiableAddEditCtrl', function (
    $scope, logger, $rootScope, $stateParams, $http, $state, validationService, toaster
) {

    $scope.partyLiable = {
        partyLiableCode: '',
        partyLiableName: '',
        status: true
    };

    $scope.isEdit = false;
    $scope.isView = ($state.current.name === 'app.master.partyLiable.view');

    var typeId = $stateParams.partyLiableCode;

    if (typeId) {
        $scope.isEdit = !$scope.isView;

        $http.post('api/partyLiable/edit?partyLiableCode=' + typeId)
            .success(function (data) {
                if (data) {
                    $scope.partyLiable = {
                        partyLiableCode: data.partyLiableCode,
                        partyLiableName: data.partyLiableName,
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
        $state.go('app.master.partyLiable.list');
    };

    $scope.save = function (partyLiableForm) {
        if (new validationService().checkFormValidity(partyLiableForm)) {
            if (isDuplicateName($scope.partyLiable.partyLiableName)) {
                logger.logError("Party Liable Name already exists!");
                return;
            }
            $http.post('api/partyLiable/insert', $scope.partyLiable)
                .success(function (data) {
                    if (data.isSuccess) {
                        logger.logSuccess("Saved Successfully!");
                        $scope.cancel();
                    } else {
                        logger.logError(data.message);
                    }
                });
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(partyLiableForm.$validationSummary), 10000, 'trustedHtml');
        }
    };

    $scope.update = function (partyLiableForm) {
        if (new validationService().checkFormValidity(partyLiableForm)) {
            if (isDuplicateNameEdit($scope.partyLiable.partyLiableName, $scope.partyLiable.partyLiableCode)) {
                logger.logError("Party Liable Name already exists!");
                return;
            }
            $http.post('api/partyLiable/update', $scope.partyLiable)
                .success(function (data) {
                    if (data.isSuccess) {
                        logger.logSuccess("Updated Successfully!");
                        $scope.cancel();
                    } else {
                        logger.logError(data.message);
                    }
                });
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(partyLiableForm.$validationSummary), 10000, 'trustedHtml');
        }
    };

    function isDuplicateName(name) {
        if (!name) return false;
        return ($rootScope.partyLiableListt || []).some(function (item) {
            return item.partyLiableName && item.partyLiableName.toLowerCase() === name.toLowerCase();
        });
    }

    function isDuplicateNameEdit(name, code) {
        if (!name) return false;
        return ($rootScope.partyLiableListt || []).some(function (item) {
            return item.partyLiableName && item.partyLiableName.toLowerCase() === name.toLowerCase()
                && item.partyLiableCode !== code;
        });
    }

    $scope.reset = function () {
        if (!$scope.isEdit) {
            $scope.partyLiable = { partyLiableCode: '', partyLiableName: '', status: true };
        } else {
            $http.post('api/partyLiable/edit?partyLiableCode=' + typeId)
                .success(function (data) {
                    if (data) {
                        $scope.partyLiable = {
                            partyLiableCode: data.partyLiableCode,
                            partyLiableName: data.partyLiableName,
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
