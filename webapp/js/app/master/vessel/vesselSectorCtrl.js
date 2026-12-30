'use strict';
app.controller('vesselSectorCtrl', function($state, $scope, $rootScope,$window, $http, $location, logger, $log, ngDialog, $modal, utilsService,sharedProperties) {

        $scope.dataLoopCount = 0;
        $scope.offsetCount = 0;
        $scope.limitCount = 1000;
        $scope.updatedData = [];
        $scope.rowCollection = [];
        $scope.displayedCollection = [];
        $scope.itemsByPage = 150;
        $scope.sectorList = [];
        $scope.vesselList = [];
        //$scope.vesselSectorData = [];

        $scope.vesselSectorData = {
            vesselCode : '',
            vesselName : '',
            sector : '',
            capacity : ''

        };
        
        
        $scope.add = function(){
   		 $state.go('app.master.vessel.service-add');
   	 };
       


        $scope.getTranslationListUtil = function(limit, offset) {
            var url = 'app/vesselSector/list?limit=' + limit + '&offset=' + offset;
            $http.get(url).success(function(data) {
                if (data.success == true) {
                    $scope.pushTranslationListUtil(data);
                    console.log(data);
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
            if (utilsService.isUndefinedOrNull(data.lVesselSectorBean)) {
                console.log(lVesselSectorBean);
                if ($scope.dataLoopCount == 0) {
                    $scope.showEmptyLabel = true;
                }
            } else {
                $scope.rowCollection = $scope.rowCollection.concat(data.lVesselSectorBean);

            }
        };

        $scope.getDropdownvalue = function() {
            $http.get('app/vesselSector/getSector').success(function(datas) {
                $scope.sectorList = datas;
            }).error(function(data) {

            });
            $http.get('app/vesselSector/getVessel').success(function(datas) {
                $scope.vesselList = datas;
            }).error(function(data) {

            });

        }


        $scope.getTranslationList = function() {
            $scope.dataLoopCount = 0;
            $scope.showEmptyLabel = false;
            $scope.offsetCount = 0;
            $scope.limitCount = 1000;
            $scope.rowCollection = [];
            $scope.getTranslationListUtil($scope.limitCount, $scope.offsetCount);
        };

        $scope.getTranslationList();
        $scope.getDropdownvalue();

        /** ********Add,Edit and Delete******** */

       
      // Redirecting Page For Edit  Functionality

$scope.editedRow = function(serviceId){
   $location.url('/vessel/service/edit?serviceId='+serviceId);
   
}        


$scope.deleteRow = function(serviceId, index) {
    ngDialog.openConfirm().then(function() {
        var myURL = 'app/vesselSector/delete';
        $http({
            method : 'post',
            url : myURL,
            data : serviceId,
        }).success(function(data) {
            if (data == true) {
                var tableData = $scope.rowCollection;
                $scope.rowCollection.splice(index, 1);
                logger.logSuccess("deleted successfully");
                $state.reload();
            } else {
                logger.logError("Error in deleting Vessel Service!");
            }
        }).error(function(data) {
            logger.logSuccess("Error in Delete!");
        });
    });

};


});

