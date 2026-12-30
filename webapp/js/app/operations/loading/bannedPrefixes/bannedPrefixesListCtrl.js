'use strict';
    app.controller('banPrefixesCtrl', function($scope, $rootScope, $http, sharedProperties,$location, logger, $log, ngDialog, $state, $modal, utilsService) {

    
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    
    
 
    
    $scope.emptyObject={};
    
    $scope.add = function() {
        $state.go("app.operations.loading.bannedPrefixes.add");    
    };
    
    $scope.editRow = function(bpId){
        
        sharedProperties.setObject(bpId);
        $state.go("app.operations.loading.bannedPrefixes.edit");
//        $location.url('/dgMaster/edit?dgId='+ dgId);

     
    };
    
    
    
    
    
    //$location.path('dgMaster/edit/' + dgId); 
   // $state.go("app.edi.dg.edit");    
//  $location.path('edi/dgMaster/add');
       //$location.path('port/portMaster/Edit/' + dgId);
      //  $state.go("app.edi.dg.dg-edit") 
   
     $scope.getList = function() {
        var url = 'app/banPrefixes/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.post(url).success(function(data) {
            if (data.success == true) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lbanPrefixesBean);
                sharedProperties.setObject($scope.emptyObject);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };

    $scope.getList();
    
    // remove to the real data holder
    $scope.deleteRow = function(bpId, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/banPrefixes/delete';
            $http({
                method : 'post',
                url : myURL,
                data : bpId,
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("deleted successfully");
                    $state.reload();
                } else {
                    logger.logError("You Can't Delete this Record, Related Data Exist");
                }
            }).error(function(data) {
               
                logger.logSuccess("Error in Delete!");
            });
        });

    };   
    
       
});
