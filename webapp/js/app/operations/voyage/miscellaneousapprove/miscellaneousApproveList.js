'use strict';
app.controller('miscellaneousApproveListCtrl', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, validationService, toaster, $controller, $stateParams) {

    $scope.emptyobject = {};
    $scope.isAdd = true;
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.emptyObject = {};

    $http.post('app/dashboard/getUserObj').success(function(datas) {
        $scope.userDetails = datas;
    }).error(function(datas) {
    });

    $scope.add = function() {
        $state.go('app.operations.voyage.miscellaneousapprove.add');
    };

    $scope.view = function(miscNo) {
        $location.url('/operations/voyage/miscellaneousapprove/view?miscNo=' + miscNo);
    }

    $scope.miscellaneousApprove = {
        vesselCode : '',
        voyageCode : '',
        portCode : '',
        expenseCode : '',
        bcAmount : '',
        currencyCode : '',
        exchangeRate : '',
        tcAmount : '',
        review : '',
        command : ''
    };

    $scope.getTranslationList = function() {
        var url = 'app/miscellaneousApprove/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lMiscellaneousApproveBean)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lMiscellaneousApproveBean);
                sharedProperties.setObject($scope.emptyobject);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
        sharedProperties.setObject($scope.emptyObject);
    };

    $scope.getTranslationList();

    $scope.confirmFirstLevel = function(miscellaneousApprove) {
        $scope.miscellaneousApprove.portCode = miscellaneousApprove.portCode;
        $scope.miscellaneousApprove.voyageCode = miscellaneousApprove.voyageCode;
        $scope.miscellaneousApprove.vesselCode = miscellaneousApprove.vesselCode;
        $scope.miscellaneousApprove.expenseCode = miscellaneousApprove.expenseCode;
        $scope.miscellaneousApprove.currencyCode = miscellaneousApprove.currencyCode;
        $scope.miscellaneousApprove.exchangeRate = miscellaneousApprove.exchangeRate;
        $scope.miscellaneousApprove.tcAmount = miscellaneousApprove.tcAmount;
        $scope.miscellaneousApprove.bcAmount = miscellaneousApprove.bcAmount;
        $scope.miscellaneousApprove.currencyCode = miscellaneousApprove.currencyCode;
        $scope.miscellaneousApprove.exchangeRate = miscellaneousApprove.exchangeRate;
        $scope.miscellaneousApprove.miscNo = miscellaneousApprove.miscNo;
        ngDialog.open({
            scope : $scope,
            template : 'views/operations/voyage/miscellaneousapprove/miscellaneousApproveFirstLevel',
            controller : $controller('miscellaneousApproveFirstLevel', {
                $stateParams : $stateParams,
                $scope : $scope,
                $rootScope : $rootScope,
                $http : $http,
                $location : $location,
                logger : logger,
                utilsService : utilsService,
                $state : $state,
                $window : $window
            }),
            showClose : false,
            closeByDocument : false,
            closeByEscape : false,
            preCloseCallback : $scope.getTranslationListUtil
        });
    }

    $scope.confirmSecondLevel = function(miscellaneousApprove) {
        $scope.miscellaneousApprove.portCode = miscellaneousApprove.portCode;
        $scope.miscellaneousApprove.voyageCode = miscellaneousApprove.voyageCode;
        $scope.miscellaneousApprove.vesselCode = miscellaneousApprove.vesselCode;
        $scope.miscellaneousApprove.expenseCode = miscellaneousApprove.expenseCode;
        $scope.miscellaneousApprove.currencyCode = miscellaneousApprove.currencyCode;
        $scope.miscellaneousApprove.exchangeRate = miscellaneousApprove.exchangeRate;
        $scope.miscellaneousApprove.tcAmount = miscellaneousApprove.tcAmount;
        $scope.miscellaneousApprove.bcAmount = miscellaneousApprove.bcAmount;
        $scope.miscellaneousApprove.currencyCode = miscellaneousApprove.currencyCode;
        $scope.miscellaneousApprove.exchangeRate = miscellaneousApprove.exchangeRate;
        $scope.miscellaneousApprove.miscNo = miscellaneousApprove.miscNo;
        ngDialog.open({
            scope : $scope,
            template : 'views/operations/voyage/miscellaneousapprove/miscellaneousApproveSecondLevel',
            controller : $controller('miscellaneousApproveSecondLevel', {
                $stateParams : $stateParams,
                $scope : $scope,
                $rootScope : $rootScope,
                $http : $http,
                $location : $location,
                logger : logger,
                utilsService : utilsService,
                $state : $state,
                $window : $window
            }),
            showClose : false,
            closeByDocument : false,
            closeByEscape : false,
            preCloseCallback : $scope.getTranslationListUtil
        });

    }

    $scope.deleteRow = function(miscNo, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/miscellaneousApprove/delete';
            $http({
                method : 'post',
                url : myURL,
                data : miscNo,
            }).success(function(result) {
                if (result != null && result != undefined && result != '') {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    $state.reload();
                }
            }).error(function(result) {
                logger.logSuccess("Error in Delete!");
            });
        });

    };
    
    $scope.infoList = [];

    $scope.infoDetails = function(row) {
        ngDialog.close();
        ngDialog.open({
            template : 'allocatedInfo',
            scope : $scope
        });
        $http.post('app/miscellaneousApprove/getAllocatedInfo', row).success(function(response) {
            $scope.infoList = response;
        });
    }
    
    $scope.closeDialog = function() {
        ngDialog.close();
    };

});

app.controller('miscellaneousApproveFirstLevel', function($stateParams, $scope, $rootScope, $http, $location, logger, utilsService, $state, $window, ngDialog) {
    $scope.cancelDialog = function() {
        ngDialog.close();
    };
    $scope.approveFirstLevel = function(objItem) {
        if (objItem.review != null && objItem.review != undefined && objItem.review != '') {
//            if (objItem.command != null && objItem.command != undefined && objItem.command != '') {
                $http.post('app/miscellaneousApprove/approveFirstLevel', objItem).success(function(response) {
                    if (response.success) {
                        logger.logSuccess('First Level Approved SuccessFully...!!!');
                        ngDialog.close();
                        $state.reload();
                    } else {
                        if (response.message != null && response.message != '' && response.message != undefined) {
                            logger.logError(response.message);
                        }
                        ngDialog.close();
                    }
                });
//            } else {
//                logger.logError('Please enter First Level Approve Command...!');
//            }
        } else {
            logger.logError('Please enter First Level Approve Remark...!');
        }
    }
    $scope.rejectFirstLevel = function(objItem) {
        if (objItem.review != null && objItem.review != undefined && objItem.review != '') {
//            if (objItem.command != null && objItem.command != undefined && objItem.command != '') {
                $http.post('app/miscellaneousApprove/rejectFirstLevel', objItem).success(function(response) {
                    if (response.success) {
                        logger.logSuccess('First Level Rejected SuccessFully...!!!');
                        ngDialog.close();
                        $state.reload();
                    } else {
                        if (response.message != null && response.message != '' && response.message != undefined) {
                            logger.logError(response.message);
                        }
                        ngDialog.close();
                    }
                });
//            } else {
//                logger.logError('Please enter First Level Reject Command...!');
//            }
        } else {
            logger.logError('Please enter First Level Reject Remark...!');
        }
    }

});

app.controller('miscellaneousApproveSecondLevel', function($stateParams, $scope, $rootScope, $http, $location, logger, utilsService, $state, $window, ngDialog) {
    $scope.cancelDialog = function() {
        ngDialog.close();
    };
    $scope.approveSecondLevel = function(objItem) {
        if (objItem.review != null && objItem.review != undefined && objItem.review != '') {
//            if (objItem.command != null && objItem.command != undefined && objItem.command != '') {
                $http.post('app/miscellaneousApprove/approveSecondLevel', objItem).success(function(response) {
                    if (response.success) {
                        logger.logSuccess('Second Level Approved SuccessFully...!!!');
                        ngDialog.close();
                        $state.reload();
                    } else {
                        if (response.message != null && response.message != '' && response.message != undefined) {
                            logger.logError(response.message);
                        }
                        ngDialog.close();
                    }
                });
//            } else {
//                logger.logError('Please enter Second Level Approve Command...!');
//            }
        } else {
            logger.logError('Please enter Second Level Approve Remark...!');
        }
    }
    $scope.rejectSecondLevel = function(objItem) {
        if (objItem.review != null && objItem.review != undefined && objItem.review != '') {
//            if (objItem.command != null && objItem.command != undefined && objItem.command != '') {
                $http.post('app/miscellaneousApprove/rejectSecondLevel', objItem).success(function(response) {
                    if (response.success) {
                        logger.logSuccess('Second Level Rejected SuccessFully...!!!');
                        ngDialog.close();
                        $state.reload();
                    } else {
                        if (response.message != null && response.message != '' && response.message != undefined) {
                            logger.logError(response.message);
                        }
                        ngDialog.close();
                    }
                });
//            } else {
//                logger.logError('Please enter Second Level Reject Command...!');
//            }
        } else {
            logger.logError('Please enter Second Level Reject Remark...!');
        }
    }
});

app.controller('miscellaneousApproveViewCtrl', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, validationService, toaster, $controller, $stateParams) {

    $scope.miscellaneousApprove = {
        vesselCode : '',
        voyageCode : '',
        portCode : '',
        expenseCode : '',
        bcAmount : '',
        currencyCode : '',
        exchangeRate : '',
        tcAmount : '',
        review : '',
        command : '',
        files : [],
        firstLevelStatus : '',
        secondLevelStatus : ''
    };

    $scope.cancel = function() {
        $state.go("app.operations.voyage.miscellaneousapprove");
    };

    $http.post('app/dashboard/getUserObj').success(function(datas) {
        $scope.userDetails = datas;
    }).error(function(datas) {
    });

    var miscNo = $location.search().miscNo;

    $scope.getPendingRecordDetails = function(miscNo) {
        if (miscNo != undefined) {
            $http.get('app/miscellaneousApprove/getMiscView?miscNo=' + miscNo).success(function(data) {
                console.log('View Data:::::::::::::::::');
                console.log(data);
                $scope.miscellaneousApprove = data;
            }).error(function(data) {
                logger.logError("Unable to Get Data");
            });

        }
    }

    $scope.getPendingRecordDetails(miscNo);

    $scope.approveFirstLevel = function(objItem) {
        if (objItem.review != null && objItem.review != undefined && objItem.review != '') {
//            if (objItem.command != null && objItem.command != undefined && objItem.command != '') {
                $http.post('app/miscellaneousApprove/approveFirstLevel', objItem).success(function(response) {
                    if (response.success) {
                        logger.logSuccess('First Level Approved SuccessFully...!!!');
                        $state.go('app.operations.voyage.miscellaneousapprove');
                    } else {
                        if (response.message != null && response.message != '' && response.message != undefined) {
                            logger.logError(response.message);
                        }
                    }
                });
//            } else {
//                logger.logError('Please enter First Level Approve Command...!');
//            }
        } else {
            logger.logError('Please enter First Level Approve Remark...!');
        }
    }

    $scope.approveSecondLevel = function(objItem) {
        if (objItem.review != null && objItem.review != undefined && objItem.review != '') {
//            if (objItem.command != null && objItem.command != undefined && objItem.command != '') {
                $http.post('app/miscellaneousApprove/approveSecondLevel', objItem).success(function(response) {
                    if (response.success) {
                        logger.logSuccess('Second Level Approved SuccessFully...!!!');
                        $state.go('app.operations.voyage.miscellaneousapprove');
                    } else {
                        if (response.message != null && response.message != '' && response.message != undefined) {
                            logger.logError(response.message);
                        }
                        ngDialog.close();
                    }
                });
//            } else {
//                logger.logError('Please enter Second Level Approve Command...!');
//            }
        } else {
            logger.logError('Please enter Second Level Approve Remark...!');
        }
    }

    $scope.rejectFirstLevel = function(objItem) {
        if (objItem.review != null && objItem.review != undefined && objItem.review != '') {
//            if (objItem.command != null && objItem.command != undefined && objItem.command != '') {
                $http.post('app/miscellaneousApprove/rejectFirstLevel', objItem).success(function(response) {
                    if (response.success) {
                        logger.logSuccess('First Level Rejected SuccessFully...!!!');
                        ngDialog.close();
                        $state.reload();
                    } else {
                        if (response.message != null && response.message != '' && response.message != undefined) {
                            logger.logError(response.message);
                        }
                        ngDialog.close();
                    }
                });
//            } else {
//                logger.logError('Please enter First Level Reject Command...!');
//            }
        } else {
            logger.logError('Please enter First Level Reject Remark...!');
        }
    }

    $scope.rejectSecondLevel = function(objItem) {
        if (objItem.review != null && objItem.review != undefined && objItem.review != '') {
//            if (objItem.command != null && objItem.command != undefined && objItem.command != '') {
                $http.post('app/miscellaneousApprove/rejectSecondLevel', objItem).success(function(response) {
                    if (response.success) {
                        logger.logSuccess('Second Level Rejected SuccessFully...!!!');
                        ngDialog.close();
                        $state.reload();
                    } else {
                        if (response.message != null && response.message != '' && response.message != undefined) {
                            logger.logError(response.message);
                        }
                        ngDialog.close();
                    }
                });
//            } else {
//                logger.logError('Please enter Second Level Reject Command...!');
//            }
        } else {
            logger.logError('Please enter Second Level Reject Remark...!');
        }
    }

});
