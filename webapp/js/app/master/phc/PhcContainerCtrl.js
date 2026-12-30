'use strict';
app.controller('PhcContainerCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state,$window) {

    $scope.pageCounters = [14, 16, 17, 18, 150, 500, 1000 ];

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    
    $scope.emptyObject={};
    
    $scope.getList = function() {
        var url = 'app/phcContainer/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
       
        $http.get(url).success(function(data) {
            
           if (data.success == true && !utilsService.isUndefinedOrNull(data.lContainerBean)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lContainerBean);
               sharedProperties.setObject($scope.emptyObject);
                console.log("sakthiiiiiiiiiiiiiiii"+$scope.rowCollection);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };
   
    $scope.pushTranslationListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.lContainerBean)) {
            
            if ($scope.dataLoopCount == 0) {
                
                $scope.showEmptyLabel = true;
            }
        } 
    };

   $scope.getList();
  
   
   $scope.add = function() {
       $state.go('app.master.phc.phcContainerAdd');
   };
   
   
   
   /* DeleteRow */
   $scope.deleteRow = function(containerTypeId) {

       ngDialog.openConfirm().then(function() {
         // alert(deleteContainer);
          var url = 'app/phcContainer/delete?conId=' + containerTypeId;
          $http.get(url).success(function(result){
              if (result ==  true) {
                  logger.logSuccess("Deleted successfully");
                  $state.reload();
             } else {
                  logger.logError("Not Deleted ");
              }
          }).error(function(result) {
              logger.logError("Error Please Try Again");
          });
      })
      
      
       
   }
  
   $scope.editRow = function(containerData) {
      
       sharedProperties.setObject(containerData);
       $scope.add();
       
   };
   
});
