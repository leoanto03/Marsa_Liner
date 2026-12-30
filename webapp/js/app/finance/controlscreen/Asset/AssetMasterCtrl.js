'use strict';
app.controller('AssetMasterCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state,$window) {
    
    $scope.itemsByPage = 150; 
    
    //Add
    $scope.add = function(){
        $state.go('app.finance.controlscreen.assetmaster-add');
    };
    
    //Populate Grid
    $scope.getTranslationList = function() {
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.from = 0;
        $scope.to = 100;
        $scope.rowCollection = [];
        var url = 'app/assetmaster/list?limit=' + $scope.from + '&offset=' + $scope.to;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lAssetMasterBean);
            }
        });
    };
    
    $scope.getTranslationList();
               
    // Delete
    $scope.deleteRow = function(assetcode, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/assetmaster/delete';
            $http({
                url : myURL,
                data : assetcode,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("Asset Deleted Successfully");
                } else {
                    logger.logSuccess("Error in Delete Asset Master!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete Asset Master!");
            });
        });
    };
    
    //Edit
    $scope.editedRow = function(assetcode) { 
        $location.url('/controlscreen/asset/edit?assetcode='+assetcode);
   }
 
});
