/**
 * 
 */
'use strict';
app.controller('scheduleSimulatorlistCtrl', function($scope, $rootScope, $http, sharedProperties, $stateParams, $location, logger, $log, ngDialog, $state, $modal, utilsService) {


    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.hideUploadIcon = true;
    $scope.hideEditIcon=true;

    $scope.emptyObject = {};

    $scope.add = function() {
        $state.go('app.operations.report.scheduleSimulator');
    };

    $scope.getList = function() {
        var url = 'app/operations/ScheduleSimulator/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.post(url).success(function(data) {
            if (data.success == true) {
                $scope.rowCollection = $scope.rowCollection.concat(data.schduleBean);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.getList();
    /** ********Add,Edit and Delete******** */



    // remove to the real data holder
    $scope.deleteRow = function(proformaName, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/operations/ScheduleSimulator/delete';
            $http({
                url: myURL,
                data: proformaName,
                method: 'post',
                dataType: 'json',
                headers: {
                    'Accept': 'application/json',
                    'Content-Type': 'application/json'
                }
            }).success(function(data) {
                if (data == false) {
                    logger.logError("Delete UnSuccessfull");
                } else {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess(" Deleted Successfully");
                    //$scope.getList();
                }
            }).error(function(data) {
                logger.logError("Error in Delete!");
            });
        }), function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        }

    };

    // Redirecting Page  

    $scope.EditRow = function(proformaName,index) {
       sharedProperties.setObject(proformaName);
        $state.go('app.operations.report.scheduleSimulatoredit');
        //  $location.path('/vessel/vesselConsumption/edit?vesselCode='+$scope.rowCollection[index].vesselCode);
    };

});
