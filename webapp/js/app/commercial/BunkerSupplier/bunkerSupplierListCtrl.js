'use strict';
app.controller('BunkerSupplierCtrl', function($scope, $rootScope, $http, $location, logger, ngDialog, utilsService, $state, sharedProperties, $window) {

	$scope.rowCollection = [];
	$scope.displayedCollection = [];
	$scope.itemsByPage = 150;
	$scope.hideUploadIcon = true;
	$scope.hideAddIcon = true;
	$scope.hideEditIcon = true;

	/*$scope.add = function() {
		$state.go('app.commercial.bunkerratesurveyor.managesurveyor.add');    
	};*/


	$scope.getList = function() {
		var url = 'app/bunkerSup/list';
		$http.get(url).success(function(data) {
			if (data.success) {
				$scope.rowCollection = data.supplierList; //$scope.rowCollection.concat(data.lmanageSurveyorBean);
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
	};

	$scope.getList();

	//Edit
	/*   $scope.editRow = function(manageId) { 
			$location.url('/managesurveyor/edit?name='+manageId);
	  }
	   
	   //Delete
	   $scope.deleteRow = function(manageId, index) {
		   ngDialog.openConfirm().then(function() {
			   var myURL = 'app/manageSurveyor/delete';
			   $http({
				   url : myURL,
				   data : manageId,
				   method : 'post',
				   dataType : 'json',
				   headers : {
					   'Accept' : 'application/json',
					   'Content-Type' : 'application/json'
				   }
			   }).success(function(data) {
				   console.log("delete data*********************");
				   console.log(data);
				   if (data == true) {
					   var tableData = $scope.rowCollection;
					   $scope.rowCollection.splice(index, 1);
					   logger.logSuccess("Manage Surveyor Deleted Successfully");
				   } else {
					   logger.logSuccess("You Can't Delete this Record, Related Data Exist");
				   }
			   }).error(function(data) {
				   logger.logSuccess("Error in Delete Manage Surveyor Detail!");
			   });
		   });
	   }; */


});
