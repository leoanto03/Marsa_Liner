'use strict';
app.controller('boundWiseSetupListCtrl', function(sharedProperties, $templateCache, $injector, $location, $scope, $rootScope, $http, logger, $log, ngDialog, $modal, toaster, validationService,$controller,$stateParams,utilsService ,$state,$window ) {
	$scope.Boundwise = {};
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.List = [];
    
    $scope.add = function(){
		 $state.go('app.master.service.boundwisesetupadd');
	 };

      $scope.getList = function() {
        var url = 'app/boundwise/List?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).then(function(response) {
            if (response.data.success && !utilsService.isUndefinedOrNull(response.data.list)) {
                $scope.List = response.data.list;
                console.log("Agent list retrieved:", $scope.List);
                sharedProperties.setObject($scope.emptyObject);
            }
        }, function(error) {
            logger.logError("Error retrieving agent list. Please try again.");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };
    $scope.getList();




});