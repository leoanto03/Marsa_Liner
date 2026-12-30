'use strict';
app.controller('managestackListCtrl', function($scope,$state, $window, $rootScope, $location, $http,logger, $log, ngDialog, $modal, utilsService) {


    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;

    $scope.add = function() {
        $state.go('app.salesmarketing.stack.managestack.add');
    };
   

    $http.get('app/managestack/list').success(
            function(datas) {
                console.log(datas);
                $scope.rowCollection = datas.list;

            }).error(function(datas) {
    });

   

    $scope.deleteRow = function(rowid) {

        ngDialog.openConfirm().then(function() {
            var myURL = 'app/managestack/delete';
            $http({
                method : 'post',
                url : myURL,
                data : rowid,
            }).success(function(data) {
                if (data == 1) {
                    logger.logSuccess("Deleted Successfully");
                    $state.reload();
                }else if(data == 2){
                    logger.logError("Record Exists in Booking");
                }               
                else {
                    logger.logError("Error in deleting Record!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete!");
            });
        });

    };
    
	$scope.deactiveRow = function(rowid,method) {

		$http.post('app/managestack/deactive?rowid=' + rowid +'&method='+ method).success(function(data) {
			if (data == 1) {
				if(method === 'DA'){
				logger.logSuccess("De-Activated Successfully");
				} else {
					logger.logSuccess("Activated Successfully");
				}
				$state.reload();
			} else {
				logger.logError("Error in Deactivating the STACK!");
			}
		}).error(function(data) {
			logger.logSuccess("Error in Deactivating the STACK!");
		});


	};

    
});
