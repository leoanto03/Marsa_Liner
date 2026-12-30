'use strict';
app.controller('acitivityMasterCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $state, $modal, utilsService) {
    $scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];
    $scope.dataLoopCount = 0;
    $scope.from = 0;
    $scope.to = 100;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.hideUploadIcon=true;

    $scope.add = function() {
        $state.go('app.master.general.activitymaster-add');
    };

    $scope.getTranslationList = function() {
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.from = 0;
        $scope.to = 100;
        $scope.rowCollection = [];

        var url = 'app/activityMaster/list?from=' + $scope.from + '&to=' + $scope.to;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                console.log(data);
                $scope.rowCollection = $scope.rowCollection.concat(data.objActivityMaster);
                console.log($scope.rowCollection.concat(data.objActivityMaster));
            }
        });
    };

    $scope.getTranslationList();
    /** ********Add,Edit and Delete******** */

    $scope.activityMaster = {
            activityCode : '',
            activityName : '',
            activityShortName : '',
            activityFlag : '',
            apllicableFor : ''
        }

    
    
    
    // remove to the real data holder
    $scope.deleteRow = function(activityCode, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/activityMaster/deleteActivityMaster';
            $http({
                url : myURL,
                data : activityCode,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {
                if (data == true) {
                    $scope.displayedCollection.splice(index, 1);
                    logger.logSuccess("Deleted Successfully");
                } else
                    logger.logError("You Can't Delete this Record, Related Data Exist");
            }).error(function(data) {
                logger.logError("Error in Delete Acitivity Master!");
            });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });

    
    };
    
    
    
    //Redirecting Page
    $scope.EditRow = function(objActivityMasterId, index) {
        $location.path('general/activityMaster/Edit/' + objActivityMasterId);
    };
    
    
     $scope.activitySync = function(activityCode, index) {
		var url = 'app/gfsIntegration/activitySync?activitycode=' + activityCode;
		$http.get(url).success(function(result) {
			if (result.success == true) {
				logger.logSuccess(result.message);
			} else {
				logger.logError(result.message);
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});

	};

});

