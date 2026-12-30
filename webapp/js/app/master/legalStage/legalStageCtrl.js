'use strict';

// ================= LIST CONTROLLER =================
app.controller('legalStageListCtrl', function (
    $scope, ngDialog, $stateParams, logger, $rootScope, $http, $state
) {

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.showEmptyLabel = false;
    $scope.offsetCount = 0;
    $scope.limitCount = 100;

    $rootScope.legalStageListt = [];

    // Navigate ADD page
    $scope.add = function () {
        $state.go('app.master.legalStage.add');
    };

    // Edit
    $scope.editRow = function (legalCode) {
        $state.go('app.master.legalStage.edit', { legalCode: legalCode });
    };

    // View
    $scope.view = function (legalCode) {
        $state.go('app.master.legalStage.view', { legalCode: legalCode });
    };

    // Get List
    $scope.getList = function () {
        var url = 'api/legalStage/list';

        $http.get(url).success(function (data) {
            $scope.rowCollection = data || [];
            $rootScope.legalStageListt = angular.copy($scope.rowCollection);
            $scope.showEmptyLabel = ($scope.rowCollection.length === 0);
        }).error(function () {
            logger.logError("Error! Please try again.");
        });
    };

    $scope.getList();

    // Delete
    $scope.deleteRow = function (legalCode) {
        ngDialog.openConfirm().then(function () {
            var myURL = 'api/legalStage/delete';

            $http.post(myURL, legalCode)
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
app.controller('legalStageAddEditCtrl', function (
    $scope, logger, $rootScope, $stateParams, $http, $state, validationService, toaster
) {

    $scope.legal = {
        legalCode: '',
        legalName: '',
        flowOrderNo: '',
        createdby: '',
        createddate: '',
        modifiedby: '',
        modifieddate: '',
        liststatus: '',
        status: true
    };

    $scope.isEdit = false;
    $scope.isView = ($state.current.name === 'app.master.legalStage.view');

    var typeId = $stateParams.legalCode;

    // ================= EDIT / VIEW FETCH =================
    if (typeId) {
    $scope.isEdit = !$scope.isView; 
    
    $http.post('api/legalStage/edit?legalCode=' + typeId)
        .success(function (data) {
            if (data) {
                $scope.legal = {
                    legalCode: data.legalCode,
                    legalName: data.legalName,   // ✅ capital N
                    flowOrderNo: Number(data.flowOrderNo),
                    status: data.status,
                    createdby: data.createdby,
                    createddate: data.createddate,
                    modifiedby: data.modifiedby,
                    modifieddate: data.modifieddate,
                };
            }
        });
}

    // ================= CANCEL =================
    $scope.cancel = function () {
        $state.go('app.master.legalStage.list');
    };

    // ================= SAVE =================
    $scope.save = function (legalform) {
        if (new validationService().checkFormValidity(legalform)) {
            if (isDuplicateLegalName($scope.legal.legalName)) {
                logger.logError("Legal Name already exists!");
                return;
            }

            if (isDuplicateFlow($scope.legal.flowOrderNo)) {
                logger.logError("Give Unique Flow Number");
                return;
            }

            $http.post('api/legalStage/insert', $scope.legal)
                .success(function (data) {
                    if (data.isSuccess) {
                        logger.logSuccess("Saved Successfully!");
                        $scope.cancel();
                    } else {
                        logger.logError(data.message);
                    }
                });
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(legalform.$validationSummary), 10000, 'trustedHtml');
        }
    };

    // ================= UPDATE =================
    $scope.update = function (legalform) {
        if (new validationService().checkFormValidity(legalform)) {
            if (isDuplicateLegalNameEdit($scope.legal.legalName, $scope.legal.legalCode)) {
                logger.logError("Legal Name already exists!");
                return;
            }

            if (isDuplicateFlowEdit($scope.legal.flowOrderNo, $scope.legal.legalCode)) {
                logger.logError("Give Unique Flow Number");
                return;
            }

            $http.post('api/legalStage/update', $scope.legal)
                .success(function (data) {
                    if (data.isSuccess) {
                        logger.logSuccess("Updated Successfully!");
                        $scope.cancel();
                    } else {
                        logger.logError(data.message);
                    }
                });
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(legalform.$validationSummary), 10000, 'trustedHtml');
        }
    };

    // ================= DUPLICATE VALIDATIONS =================

    function isDuplicateLegalName(name) {
        return $rootScope.legalStageListt.some(function (item) {
            return item.legalName && item.legalName.toLowerCase() === name.toLowerCase();
        });
    }

    function isDuplicateFlow(flow) {
        return $rootScope.legalStageListt.some(function (item) {
            return Number(item.flowOrderNo) === Number(flow);
        });
    }

    function isDuplicateLegalNameEdit(name, code) {
        return $rootScope.legalStageListt.some(function (item) {
            return item.legalName && item.legalName.toLowerCase() === name.toLowerCase()
                && item.legalCode !== code;
        });
    }

    function isDuplicateFlowEdit(flow, code) {
        return $rootScope.legalStageListt.some(function (item) {
            return Number(item.flowOrderNo) === Number(flow)
                && item.legalCode !== code;
        });
    }
    
    // ================= Reset function =================

	$scope.reset = function () {
	    // ADD page
	    if (!$scope.isEdit) {
	        $scope.legal = {
	            legalCode: '',
	            legalName: '',
	            flowOrderNo: '',
	            createdby: '',
	            createddate: '',
	            modifiedby: '',
	            modifieddate: '',
	            liststatus: '',
	            status: true
	        };
	    }
	    // EDIT page
	    else {
	        $http.post('api/legalStage/edit?legalCode=' + typeId)
	            .success(function (data) {
	                if (data) {
	                    $scope.legal = {
						    legalCode: data.legalCode,
						    legalName: data.legalName,  
						    flowOrderNo: Number(data.flowOrderNo),
						    status : data.status,
						    createdby: data.createdby,
						    createddate : data.createddate,
						    modifiedby: data.modifiedby,
						    modifieddate: data.modifieddate,
						};
	                }
	            });
	    }
	};
});