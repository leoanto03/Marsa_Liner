'use strict';
app.controller('onHireCtrl', function($scope, $rootScope, $http, $location, logger,ngDialog, 
        utilsService,$state,sharedProperties,$window) {
    
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.hireList = [];
    $scope.itemsByPage = 150;
    
    $scope.hideUploadIcon = true;
    $scope.hideEditIcon = true;
    
    $scope.getList = function() {
        var url = 'app/onHire/list';
        $http.get(url).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.onHireList)) {
                $scope.hireList = data.onHireList;
                sharedProperties.setObject($scope.emptyObject);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.getList();

    $scope.add = function() {
        $state.go('app.operations.opsreports.onHire-add');
    };
    
    $scope.deleteonHire = function(onHireId,index){
        ngDialog.openConfirm().then(function() { 
        var url='app/onHire/deleteOnHire?onHireId='+onHireId;
        $http.get(url).success(function(data){
            if(data.success){
                logger.logSuccess("On Hire deleted successfully");
                $scope.hireList =data.onHireList;
                $scope.refresh();
            }else{
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logSuccess("Error in Delete!");
        });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });
    };
    
    $scope.refresh = function() {
        $scope.getList();
    };
    
    $scope.editOnHire = function(objHireItem) {
        $location.url('/operations/opsreports/onHire/Add?onHireId='+objHireItem.onHireId);
    };
    
    $scope.viewRow = function(objHireItem,index){
        $state.go('app.operations.opsreports.onHire-view',{"onHireId":objHireItem.onHireId});
    }
});

app.controller('onHireViewCtrl', function($scope,$stateParams, $rootScope, $http, $location, 
        logger,ngDialog, 
        utilsService,$state,sharedProperties,$window) {
    $scope.onHireData = {
            onHireId : ''
    };
     $scope.OnHire = {};
    $scope.onHireData = $stateParams;
    
    $scope.viewOnHire = function(){
    var url = 'app/onHire/viewOnHire?onHireId=' +  $scope.onHireData.onHireId ;
    $http.get(url).success(function(data) {
        if (data.success == true && !utilsService.isUndefinedOrNull(data.onHireBean)) {
            $scope.OnHire = data.onHireBean;
           // $scope.leadShortNameList = data.leadNames;
            sharedProperties.setObject($scope.emptyObject);
        }
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
   }
    
    $scope.viewOnHire();
    
    $scope.loadList = function(){
        $state.go('app.operations.opsreports.onHire');
    }
    
});
