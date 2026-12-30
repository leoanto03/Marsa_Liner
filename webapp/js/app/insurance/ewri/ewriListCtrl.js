'use strict';
app.controller('ewriListCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, 
        utilsService, sharedProperties, $state,validationService) {

	$scope.rowCollection = [];
	$scope.displayedCollection = [];

	$scope.getList = function() {
		var url = 'app/ewrimaster/list';
		$http.get(url).success(function(data) {
			if (data.success == true) {
				$scope.rowCollection = $scope.rowCollection.concat(data.ewapprovalList);
				console.log("*********")
				console.log($scope.rowCollection)
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
	};

	$scope.getList();

	$scope.add = function() {
		$state.go('app.insurance.ewri.add');
	}

	$scope.editRow = function(insuranceMaster, index) {
	    $location.url('/insurance/ewri/add?ewid='+insuranceMaster.insuranceTypeId);
    };
    
	$scope.deleteRow = function(insuranceMaster, index) {
		ngDialog.openConfirm().then(function() {
			var myURL = 'app/ewrimaster/deleteinsurancemaster/' + insuranceMaster.insuranceTypeId;
			$http.get(myURL).success(function(data) {
				if (data == true) {
					logger.logSuccess("Vessel master deleted successfully");
					$state.reload();
				} else {
					logger.logError("You Can't Delete this Record, Related Data Exist");
				}
			}).error(function(data) {
				logger.logError("Error Occurred");
			});
			console.log('Modal promise resolved. Value: ');
		}, function(reason) {
			console.log('Modal promise rejected. Reason: ', reason);
		});
	};
	
});

app.controller('algorithmModalCtrl', function($scope, $http, ngDialog, logger, $location) {

    $scope.closeHelpDialog = function() {
        ngDialog.close();
    };
});