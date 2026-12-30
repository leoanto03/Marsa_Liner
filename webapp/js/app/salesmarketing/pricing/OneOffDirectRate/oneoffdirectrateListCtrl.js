'use strict';
    app.controller('OneOffDirectRateListCtrl', function($scope, $rootScope, $http, sharedProperties,$location, logger, $log, ngDialog, $state, $modal, utilsService) {

    
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    
    
 
    
    $scope.emptyObject={};
    
    $scope.add = function() {
        $state.go("app.salesmarketing.pricing.oneoffdirectrateAdd");    
    };
    $scope.adddraft = function(odrId) {
       // sharedProperties.setObject(odrId);
       
        $location.path("/oneoffdirectrate/editdraft/" + odrId);
    };
    
    $scope.editRow = function(odrId){
        
        sharedProperties.setObject(odrId);
        $state.go("app.salesmarketing.pricing.oneoffdirectrateedit");     
    };
    
$scope.viewdraft = function(odrId){
        
       // sharedProperties.setObject(odrId);
    $location.path("/oneoffdirectrate/viewdraft/" + odrId);

        //$state.go("app.salesmarketing.pricing.oneoffdirectrateviewdraft");     
    };
    
    
     $scope.getList = function() {
        var url = 'app/oneOffDirect/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.post(url).success(function(data) {
            if (data.success == true) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lOneOffDirectRateBean);
                sharedProperties.setObject($scope.emptyObject);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };

    $scope.getList();
    
    // remove to the real data holder
    $scope.deleteRow = function(odrId, index) {
       // ngDialog.openConfirm().then(function() {
        ngDialog.open({
            template : 'views/layout/modalDialogId5',
            
        });
            var myURL = 'app/oneOffDirect/delete';
            $http({
                method : 'post',
                url : myURL,
                data : odrId,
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
        
        

    };   
    
       
});
