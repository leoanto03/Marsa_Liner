'use strict';
app.controller('insMasterListCtrl', function($scope, $http, logger, $state, ngDialog) {
      
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;  

    // Backend API Base Path (Update this if your Java Controller mapping is different)
    var basePath = 'app/insuranceMaster/';

    $scope.getList = function(){
        $http.get(basePath + 'leaseDoclist').success(function(datas) {
            $scope.rowCollection = datas;
        }).error(function() {
            logger.logError("Error in fetching list");
        });
    };
    $scope.getList();

    // Fix: State routing points to app.master.insMaster.*
    $scope.add = function(){
        $state.go('app.master.insMaster.add');
    }; 
    
    $scope.editRow = function(documentId) {
	    $state.go('app.master.insMaster.edit', { documentId: documentId });
	};
    
    $scope.viewcall = function(documentId) {
        $state.go('app.master.insMaster.view', { documentId: documentId });
    };
    
    $scope.deleteRow = function(documentId) {
        ngDialog.openConfirm().then(function() {
            $http.get(basePath + 'delete?documentId=' + documentId).success(function(result){
                if (result == true) {
                    logger.logSuccess("Deleted Successfully");
                    $scope.getList(); 
                } else {
                    logger.logError("Error in Delete");
                }
            });
        });
    };
});
