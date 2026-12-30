'use strict';
app.controller('CompanyGroupCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state,$window) {
     
    $scope.pageCounters = [14, 16, 17, 18, 150, 500, 1000 ];
    $scope.index=[];
    $scope.checked = [];
    var index="";
    $scope.itemsByPage = 150;
    
    //Add
    $scope.add = function(){
        $state.go('app.master.general.companygroup.add');
    };
    
    //Populate Grid
    $scope.getTranslationList = function() {
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.from = 0;
        $scope.to = 100;
        $scope.rowCollection = [];

        var url = 'app/companygroup/companyGroubTableList';
        $http.get(url).success(function(data) {
            
            if (data.success == true) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lCompanyGroupBean);
            }
        });
    };

    $scope.getTranslationList();
    
    
    //Edit
    $scope.editedRow = function(Data) { 

        sharedProperties.setObject(Data);
        $location.path('/general/companygroup/edit');
    }
    
    // Delete
    $scope.deleteRow = function(companycode, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/companygroup/delete';
            $http({
                method : 'post',
                url : myURL,
                data : companycode,
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("Company Detail Deleted Successfully");
                    $state.reload();
                } else {
                    logger.logError("You Can't Delete this Record, Related Data Exist!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete!");
            });
        });

    };    
   
});
