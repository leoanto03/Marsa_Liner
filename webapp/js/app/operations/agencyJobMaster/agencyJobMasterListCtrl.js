'use strict';
app.controller('agencyJobController', function($scope, $rootScope, $http, $location, logger, utilsService,$state,sharedProperties,$window,ngDialog,$filter) {

    $scope.rowCollection=[];
  	$scope.itemsByPage = 150;
    
    $scope.pageCounters = [14, 16, 17, 18, 150, 500, 1000 ];
    $scope.itemsByPage = 150;


    $scope.add=function(){
        $state.go('app.operations.agencyJob.agencyJobAdd');
    }
    
    $rootScope.closeThisDialog = function() {
        ngDialog.close();
    };
    
    $scope.getAgencyJobMasterList = function() {
        $http.get('app/agencyJobMaster/list').success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.agencyJobMasterList)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.agencyJobMasterList);
           } else {
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

   $scope.getAgencyJobMasterList();
   
    //edit functionality
   $scope.editRow = function(agencyId,index) {
       $location.path("/operations/agencyJob/edit/"+agencyId);
   }
   
   //view functionality
   $scope.viewForm = function(agencyId) {
       $location.path('/operations/agencyJob/view/' + agencyId);       
   }
   
    // remove to the real data holder
    $scope.deleteRow = function(agencyId, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/agencyJobMaster/delete';
            $http({
                method : 'post',
                url : myURL,
                data : agencyId,
            }).success(function(data) {
                if (data == true) {
                   	$scope.getAgencyJobMasterList();
                    logger.logSuccess("Deleted successfully");
                    $state.reload();
                } else {
                    logger.logError("Error in Deleting Agency Job!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete!");
            });
        });

    };
   

});
