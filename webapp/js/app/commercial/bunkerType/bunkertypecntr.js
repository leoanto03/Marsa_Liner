'use strict';
app.controller('BunkerTypeCntrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window,$state,sharedProperties) {

    $scope.displayCollection=[];
    $scope.rowCollection=[];
    $scope.showEmptyLabel=false;
    $scope.selection = [];
    
    $scope.getList=function(){
        var url='bunkerType/list';
        
        $http.get(url).success(function(data)
                {
            // if (data.success == true && !utilsService.isUndefinedOrNull(data.lBunkerRequest))
                  //   {
                        $scope.rowCollection = $scope.rowCollection.concat(data.lBunkerRequest);
                        console.log(data.lBunkerRequest);
                     sharedProperties.setObject($scope.emptyObject);
                     //   }
                    
                    $scope.showEmptyLabel=$scope.rowCollection.length==0?true:false;
                    console.log($scope.showEmptyLabel);
                }).error(function(data){
                    
                    logger.logError("Please Try Again");
                });
        
        
    }
    
    $scope.getList();
   
    $scope.add=function(){
        
        $state.go('app.commercial.bunkerType.add');
        
    }
    
    $scope.editBunker= function(objItem) {            
        sharedProperties.setObject(objItem);
        $state.go('app.commercial.bunkerType.add');
   } 
    
    $scope.deleteRow = function(bunkerId, index) {
       
        
        ngDialog.openConfirm().then(function() {
            var myURL = 'bunkerType/delete';
            $http({
                method : 'post',
                url : myURL,
                data : bunkerId,
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("Bunker Type deleted successfully");
                    $state.reload();
                } else {
                    logger.logError("Error in deleting Bunker Type!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Deleting Bunker Type!");
            });
            console.log('Modal promise resolved. Value: ');
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });
        
        
    }
    
    
  

    $scope.toggleSelection = function(bunkerId) {
      var idx = $scope.selection.indexOf(bunkerId);
    
      if (idx > -1) {
        $scope.selection.splice(idx, 1);
      }

      else {
        $scope.selection.push(bunkerId);
      }
    };
    
    $scope.deleteSelected=function(){
        
        ngDialog.openConfirm().then(function() {
            var myURL = 'bunkerType/deleteall';
            $http({
                method : 'post',
                url : myURL,
                data : $scope.selection,
            }).success(function(data) {
                if (data == true) {
                    logger.logSuccess("Selected Bunker Types updated successfully");
                    $state.reload();
                } else {
                    logger.logError("Error in Updating Bunker Types!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Updating Bunker Type!");
            });
            console.log('Modal promise resolved. Value: ');
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });
        
    };

});