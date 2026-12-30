'use strict';
app.controller('leadMasterCtrl', function($scope, $rootScope, $http, $location, logger,ngDialog, 
        utilsService,$state,sharedProperties,$window) {
    
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.leadList = [];
    $scope.itemsByPage = 150;
    
    $scope.hideUploadIcon = true;
    $scope.hideEditIcon = true;
    
    $scope.getList = function() {
        var url = 'app/lead/leadList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.leadMastList)) {
                $scope.leadList = data.leadMastList;
                $scope.leadShortNameList = data.leadNames;
                sharedProperties.setObject($scope.emptyObject);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };

    $scope.getList();
    
    
    
    $scope.add = function() {
        $state.go('app.master.lead.viewLead-add');
    };
    
    $scope.deleteLead=function(leadId,index){
        ngDialog.openConfirm().then(function() { 
        var url='app/lead/deleteLead?leadId='+leadId;
        $http.get(url).success(function(success){
            if(success){
                logger.logSuccess("Lead deleted successfully");
                $scope.leadList.splice(index,1);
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
    
    $scope.editLeadRow = function(objLeadItem) {
        $location.url('/general/lead/Add?leadId='+objLeadItem.leadId);
    };
});
