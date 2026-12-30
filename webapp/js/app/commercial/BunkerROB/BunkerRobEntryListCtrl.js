'use strict';
app.controller('BunkerRobEntListCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window,$state,sharedProperties) {

    $scope.displayCollection=[];
    $scope.rowCollection=[];
    $scope.showEmptyLabel=false;
    $scope.selection = [];
    
    $scope.getList=function(){
        var url='bunkerRequest/bunkerRobEntrylist';
        
        $http.get(url).success(function(data)
              { 
                  $scope.rowCollection = $scope.rowCollection.concat(data.lBunkerRequest);
                   console.log(data); 
                    $scope.showEmptyLabel=$scope.rowCollection.length==0?true:false;
                 }).error(function(data){ 
                    logger.logError("Please Try Again");
           }); 
    }
    
    $scope.getList();
   
    $scope.add=function(){ 
        $state.go('app.commercial.bunkerRobEntry.add'); 
    }
    
  
   // Redirecting Page For Edit  Functionality

    $scope.editBunker = function(requestNo) { 
        if(requestNo !=""){
              $location.path("/bunkerRobEntry/edit/"+requestNo);
        } 

    }
    
    $scope.deleteRow = function(bunkerId, index) {
        
        ngDialog.openConfirm().then(function() {
            var myURL = 'bunkerRequest/deleteBunkerRob';
            $http({
                method : 'post',
                url : myURL,
                data : bunkerId,
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("Bunker ROB deleted successfully");
                    $state.reload();
                } else {
                    logger.logError("Error in deleting Bunker ROB!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Deleting Bunker ROB!");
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