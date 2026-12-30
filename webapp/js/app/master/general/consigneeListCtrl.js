'use strict';
app.controller('consigneeListCtrl', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {

    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.emptyObject = {};
    $scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];
    $scope.itemsByPage = 150;

    $scope.add = function() {
        $state.go('app.master.general.consignee-add');
    };

    $scope.emptyobject = {};
    $scope.getTranslationListUtil = function(limit, offset) {
        var url = 'app/consignee/list?limit=' + limit + '&offset=' + offset;
        $http.get(url).success(function(data) {

            if (data.success == true) {
                $scope.pushTranslationListUtil(data);
                $scope.dataLoopCount++;
            } else {
                if ($scope.dataLoopCount == 0) {
                    $scope.showEmptyLabel = true;
                }
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.pushTranslationListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.lConsigneeBean)) {

            if ($scope.dataLoopCount == 0) {
                $scope.showEmptyLabel = true;
            }
        } else {
            $scope.rowCollection = $scope.rowCollection.concat(data.lConsigneeBean);
            sharedProperties.setObject($scope.emptyObject);

        }
    };

    $scope.getTranslationList = function() {
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.offsetCount = 0;
        $scope.limitCount = 1000;
        $scope.rowCollection = [];
        $scope.getTranslationListUtil($scope.limitCount, $scope.offsetCount);
    };

    $scope.getTranslationList();

    // remove to the real data holder
    $scope.deleteRow = function(conId, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/consignee/delete';
            $http({
                method : 'post',
                url : myURL,
                data : conId,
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

    /*  
     *//**
         * Delete Row
         */
    /*
     * $scope.deleteRow = function(conId) {
     * 
     * var deleteConfigee = $window.confirm('Are you sure you want to delete?');
     * 
     * if(deleteConfigee == true){ var url = 'app/consignee/delete?conId=' +
     * conId; $http.get(url).success(function(result){ if (result == true) {
     * logger.logSuccess("Deleted successfully"); $state.reload(); } else {
     * logger.logError("Not Deleted "); } }).error(function(result) {
     * logger.logError("Error Please Try Again"); }); }else{ $state.reload(); } };
     * 
     * 
     * 
     */

    // Redirecting Page For Edit Functionality
    $scope.editRow = function(consigneeData) {
        sharedProperties.setObject(consigneeData);
        $scope.add();
    };

});
