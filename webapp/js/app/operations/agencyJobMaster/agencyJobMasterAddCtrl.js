'use strict';
app.controller('agencyJobAddCtrl', function($scope, $filter, $timeout, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, $modal, ngDialog, $controller, validationService, toaster,$stateParams) {
  
    $scope.agencyJobBean = {
		isEdit : false,
        agencyJobName : '',
        agencyJobCategory : 'GENERAL',
        actualCost : 0.0,
        revenue : 0.0
    };
    $scope.isEdit = false;

    $scope.saveConfirm = function(chHdrBeanTmp){
        console.log(chHdrBeanTmp);
            $http.post('app/charterHireMaster/add', chHdrBeanTmp).success(function(result) {
            if (result) {
                logger.logSuccess("Saved successfully");
                $state.go('app.operations.voyage.charterhiremasterlist');
            }else{
                logger.logError("Error.Unable to save");
            }
        }).error(function(result) {
            logger.logError("Error.Unable to save");
        })
    }

    $scope.cancel = function() {
        $state.go('app.operations.agencyJob.agencyJobList');

    }

    $scope.saveForm = function(agencyForm,agencyJobBean) {
        if (agencyJobBean.isEdit == false) {
			if ($scope.agencyJobBean.agencyJobName != null && $scope.agencyJobBean.agencyJobName != '' && $scope.agencyJobBean.agencyJobName != undefined) {
            var addRowData = agencyJobBean;
            $http.post('app/agencyJobMaster/add', addRowData).success(function(result) {
                if (result.success) {
                    logger.logSuccess("Saved successfully!");
                    $state.go('app.operations.agencyJob.agencyJobList');
                } else {
					if (result.message != null && result.message != '' && result.message != undefined) {
                    	logger.logError(result.message);						
					} else {
                    	logger.logError("Not Saved!");						
					}
                }
            }).error(function(result) {
                console.log("data" + result);
            });
			} else {
                 logger.logError("Please enter agency job name");
			}
        }

    }


});

app.controller('agencyJobEditCtrl', function($scope, $timeout,$stateParams, toaster, $injector, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, validationService) {

    $scope.agencyJobBean = {
		isEdit : true,
        agencyJobName : '',
        agencyJobCategory : 'GENERAL',
        actualCost : 0.0,
        revenue : 0.0
   };

    $scope.viewDisable = true;

    $scope.cancel = function() {
        $location.path("/operations/agencyJob/agencyJobList");
    };

    $scope.empmasterValidateData = {
        isEdit : true,
        empIdEdit : true,
        leaveDate : true,
    };
    $rootScope.isEdit = true;
    var agencyIDNew = $stateParams.agencyID;

    $http.post('app/agencyJobMaster/edit', agencyIDNew).success(function(result) {
        if (result.edit == false) {
            logger.logError("Please Try Again");
        } else {
            $scope.agencyJobBean.agencyJobId = result.agencyJobId;
            $scope.agencyJobBean.agencyJobName = result.agencyJobName;
            $scope.agencyJobBean.agencyJobCategory = result.agencyJobCategory;
            $scope.agencyJobBean.actualCost = result.actualCost;
            $scope.agencyJobBean.revenue = result.revenue;
        }
    }).error(function(data) {
        console.log("data" + data);
    });


    $scope.updateForm = function(agencyForm,agencyJobBean) {
        if (agencyJobBean.isEdit == true) {
			if ($scope.agencyJobBean.agencyJobName != null && $scope.agencyJobBean.agencyJobName != '' && $scope.agencyJobBean.agencyJobName != undefined) {
            var addRowData = agencyJobBean;
            $http.post('app/agencyJobMaster/update', addRowData).success(function(result) {
                if (result.success) {
                    logger.logSuccess("Updated successfully!");
                    $state.go('app.operations.agencyJob.agencyJobList');
                } else {
					if (result.message != null && result.message != '' && result.message != undefined) {
                    	logger.logError(result.message);						
					} else {
                    	logger.logError("Not Updated!");						
					}
                }
            }).error(function(result) {
                console.log("data" + result);
            });
			} else {
                 logger.logError("Please enter agency job name");
			}
        }

    }

   /* $scope.updateForm = function(empmasterForm, empmasterData, empmasterValidateData) {

        $scope.empmasterData.leaveDate = empmasterData.leaveDate;
        $scope.empmasterData.confDate = empmasterData.confDate;
        var updateRowData = empmasterData;
       
        var portCodes = "";
        angular.forEach($scope.empmasterData.lserviceLoc, function(item, key) {
            if (portCodes == "") {
                portCodes = item.id;
            } else {
                portCodes += "," + item.id;
            }
            $scope.empmasterData.serviceLoc = portCodes;
        });
        
        $http.post('app/empmaster/update', updateRowData).success(function(result) {
            if (result) {
                logger.logSuccess("Updated successfully!");
                $state.go('app.master.employee.empmaster');
            } else {
                logger.logError("Not Updated!");
            }
        }).error(function(data) {
            console.log("data" + data);
        });
    }*/

});

