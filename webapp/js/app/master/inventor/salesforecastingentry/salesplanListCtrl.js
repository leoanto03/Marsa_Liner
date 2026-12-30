/**
 * 
 */
/**
 * 
 */
'use strict';

app.controller('salesplanctrl', function($scope, $rootScope, $http, $location, logger, utilsService, ngDialog, $state,sharedProperties,$window,$stateParams) {

	
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    
    
    $scope.getList=function(){
        $http.get($stateParams.tenantid+'/app/salesplan/list').success(function(datas) {
            console.log(datas);
            $scope.rowCollection = datas;
        	
            }).error(function(datas) {
        });
        };
        $scope.getList();
        
    $scope.add = function() {
        $state.go('app.crm.salesplan.add',{tenantid:$stateParams.tenantid});
    };
    
    $scope.editRow = function(code) {
    	
        $location.url($stateParams.tenantid+'/master/inventory/salesplanedit?code='+code);
    };
    
    $scope.view = function(code) {
    	
        $location.url($stateParams.tenantid+'/master/inventory/salesplanview?code='+code);
    };
   

    
    $scope.deleteRow = function(code) {
        ngDialog.openConfirm().then(function() {
        
            var url = $stateParams.tenantid+'/app/salesplan/delete?code=' + code;
            $http.get(url).success(function(result){
                if (result.isSuccess ==  true) {
                    logger.logSuccess("Deleted successfully");
                    $state.reload();
               } else {
                    logger.logError("You Can't Delete this Record, Related Data Exist! ");
                }
            }).error(function(result) {
                logger.logError("Error Please Try Again");
            });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });
    };

    

    
});
