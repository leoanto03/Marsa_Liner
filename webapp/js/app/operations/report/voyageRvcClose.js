'use strict';
app.controller('voyageRvcCloseListCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService,$state,$window, $controller,$stateParams) {
	
	$scope.offsetCount = 0;
	$scope.limitCount = 1000;
	$scope.rowCollection = [];
	$scope.displayedCollection = [];
	$scope.itemsByPage = 150;
	$scope.emptyObject = {};

   	$scope.getList = function() {
		$http.get('voyageCosting/getRvcVoyageCloseList').success(function(data) {
			$scope.rowCollection = $scope.rowCollection.concat(data.summaryList);
		});
	};
	
	$scope.getList();
	
	$scope.viewDetails = function(rowObj) {
		
		$scope.details = rowObj;
		
		ngDialog.close();
	    ngDialog.open({
	        template : 'voyageRvcCloseDetails',
	        scope : $scope
	    });
	}
	 
	 $scope.closeDialog = function() {
	     ngDialog.close();
	 };
	 
	 $scope.cancel = function() {
		$location.path("/operations/report/voyageCosting");
	 }
});
