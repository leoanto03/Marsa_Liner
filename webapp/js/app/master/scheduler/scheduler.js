'use strict';
app.controller('scheduler', function($scope, $rootScope, $http, $location, logger, utilsService,$state,sharedProperties,$window) {

    
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    
   
    
    $scope.getTranslationListUtil = function(limit, offset) {
        var url = 'app/scheduler/list';
        $http.get(url).success(function(data) {
            
            if (data.success) {
                $scope.pushTranslationListUtil(data);
                $scope.dataLoopCount++;
            } else {
                if ($scope.dataLoopCount == 0) {
                    $scope.showEmptyLabel = true;
                }
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };
    
      $scope.trigger = function() {
        $http.post('app/scheduler/proformaInvoiceProvAmount').success(function(data) {
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }
    
    
    $scope.execute = function(obj){
		
		if(!obj.schedulerOnOff) {
			logger.logError("Unable to execute. Scheduler is Off");
			return;
		}
		
        $http.post('app/scheduler/execute', obj).success(function(result) {
            if (result.success) {
                logger.logSuccess("Executed successfully");
                
                // Get last runtime after execution
                let url = "app/scheduler/getSchd?schedulerId="+obj.schedId;
                $http.get(url).then(function(response) {
					obj.lastRunTime = response.data.lastRunTime;
				})
				.catch(function(error) {
					console.log("Unable to get scheduler", error);
				});
                
            } else {
                logger.logError("Error.Unable to execute");
            }
        }).error(function(result) {
            logger.logError("Error.Unable to execute");
        })
    }
    
//    $scope.enable = function(obj){
//        $http.post('app/scheduler/execute', obj.taskName).success(function(result) {
//            if (result.success) {
//                logger.logSuccess("Executed successfully");
//            } else {
//                logger.logError("Error.Unable to execute");
//            }
//        }).error(function(result) {
//            logger.logError("Error.Unable to save");
//        })
//    }
//    
//    $scope.disable = function(obj){
//        $http.post('app/scheduler/execute', obj.taskName).success(function(result) {
//            if (result.success) {
//                logger.logSuccess("Executed successfully");
//            } else {
//                logger.logError("Error.Unable to execute");
//            }
//        }).error(function(result) {
//            logger.logError("Error.Unable to save");
//        })
//    }
    
    $scope.pushTranslationListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.lschedulerBean)) {
            
            if ($scope.dataLoopCount == 0) {
                $scope.showEmptyLabel = true;
            }
        } else {
            $scope.rowCollection = $scope.rowCollection.concat(data.lschedulerBean);

        }
    };

    $scope.getTranslationList = function() {
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.offsetCount = 0;
        $scope.limitCount = 1000;
        $scope.rowCollection = [];
        $scope.getTranslationListUtil($scope.limitCount, $scope.offsetCount);
    };
    $scope.getTranslationList();
    
    window.setInterval(function(){
        $scope.getTranslationList();
      }, 55000);
      
          
    $scope.editRow = function(objSchedulerItem, index) {
		$location.url('/scheduler/scheduler/edit?schedulerId=' + objSchedulerItem.schedId);
	}
   
    
});


app.controller('editScheduler', function($scope, $rootScope, $http, $location, logger, utilsService,$state,sharedProperties,$window) {
	
	$scope.schedulerId = $location.search().schedulerId;
	$scope.schedulerInfo = {};
	
	$scope.getSchedulerInformation = function() {
		let url = 'app/scheduler/getSchd?schedulerId=' + $scope.schedulerId;
		$http.get(url).then(function(response) {
            // Success callback
            $scope.schedulerInfo = response.data;
        })
        .catch(function(error) {
            console.error('Error fetching scheduler information:', error);
        });
	}
	
	$scope.getSchedulerInformation();
	
		
	$scope.validateSchedulerInfo = function(updatedScheduler) {
		if(updatedScheduler.packageName == '' || updatedScheduler.packageName == null) {
			logger.logError("Please Enter Package Name");
			return false;
		} else if(updatedScheduler.methodName == '' || updatedScheduler.methodName == null) {
			logger.logError("Please Enter Method Name");
			return false;
		}
		
		return true;
	}
	
	$scope.updateScheduler = function(updatedScheduler) {
		
		let isValid = $scope.validateSchedulerInfo(updatedScheduler);
		if(!isValid) {
			return;
		}
		
		let url = 'app/scheduler/updateScheduler';
		$http.post(url, updatedScheduler).then(function(response) {
            // Success callback
            let message = "Scheduler Updated Successfully";
            logger.logSuccess(message);
            $state.go("app.master.scheduler.scheduler");
        })
        .catch(function(error) {
			let message = "Unable to " + ((updatedScheduler.schedulerOnOff == true) ? "ON" : "OFF") + " Scheduler";
			logger.logError(message);
            console.error('Error fetching scheduler information:', error);
        });
	}
	
	$scope.cancel = function() {
		$state.go("app.master.scheduler.scheduler");
	}
	
});
