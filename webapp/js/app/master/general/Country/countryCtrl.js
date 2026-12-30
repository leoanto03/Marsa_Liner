'use strict';
app.controller('countryCtrl', function($scope, $rootScope, $http, $location, logger, ngDialog, utilsService,$state,sharedProperties,$window) {

    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    
    $scope.emptyObject={};
    
    $scope.add = function() {
        $state.go('app.master.general.country-Add');    
    };
    
 // Redirecting Page For Edit Functionality
   /* $scope.editRow = function(countryData) {
        sharedProperties.setObject(countryData);
        $scope.add();
    };
    */
    $scope.editRow = function(conId) {
        
    $location.url('/general/country/edit?conId='+conId);
    }
    
    
    
    $scope.getList = function() {
        var url = 'app/country/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lCountryBean)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lCountryBean);
                sharedProperties.setObject($scope.emptyObject);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };

    $scope.getList();
    
    // remove to the real data holder
    $scope.deleteRow = function(conId, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/country/delete';
            $http({
                method : 'post',
                url : myURL,
                data : conId,
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("deleted successfully");
                    $state.reload();
                } else {
                    logger.logError("You Can't Delete this Record, Related Data Exist");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete!");
            });
        });

    };
    
      $scope.syncCountry = function(conId, index) {
		var url = 'app/gfsIntegration/countrySync?countryid=' + conId;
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
