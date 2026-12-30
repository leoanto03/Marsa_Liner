'use strict';
app.controller('finyearCtrl', function($scope, $rootScope, $http, $location,ngDialog, logger, utilsService,$state,sharedProperties,$window) {
        $scope.offsetCount = 0;
        $scope.limitCount = 1000;
        $scope.rowCollection = [];
        $scope.displayedCollection = [];
        $scope.itemsByPage = 150;
        $scope.numPages = 0;
        $scope.isUpload=true;

      //Populate Grid
        $scope.getTranslationList = function() {
            $scope.dataLoopCount = 0;
            $scope.showEmptyLabel = false;
            $scope.from = 0;
            $scope.to = 100;
            $scope.rowCollection = [];
            var url = 'app/financialyear/list?limit=' + $scope.from + '&offset=' + $scope.to;
            $http.get(url).success(function(data) {
                console.log("data*************************************");
                console.log(data);
                if (data.success == true) {
                    $scope.rowCollection = $scope.rowCollection.concat(data.lfinancialyearBean);
                }
            });
        };

        $scope.getTranslationList();


        $scope.add = function() {
        $state.go('app.master.general.finyear-Add'); };

        $scope.editRow = function(finId) {
            debugger;
            $location.url('/general/finyear/edit?finId='+finId);
        };

        $scope.deleteRow = function(finId, index) {
            debugger;
            ngDialog.openConfirm().then(function() {
                var myURL = 'app/financialyear/delete?finId='+finId;
                $http({
                    method : 'get',
                    url : myURL,
                    data : finId,
                }).success(function(data) {
                    if (data == true) {
                        var tableData = $scope.rowCollection;
                        $scope.rowCollection.splice(index, 1);
                        logger.logSuccess("deleted successfully");
                        $state.reload();
                    } else {
                        logger.logError("Error in deleting Record!");
                    }
                }).error(function(data) {
                    logger.logSuccess("Error in Delete!");
                });
            });

        };

});
