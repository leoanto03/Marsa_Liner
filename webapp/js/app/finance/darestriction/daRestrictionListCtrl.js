'use strict';
app.controller('daRestrictionController', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {

    $scope.emptyobject = {};
    $scope.isAdd = true;
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.emptyObject = {};

    $scope.add = function() {
        $state.go('app.finance.controlscreen.darestrictionmapping.add');
    };

    $scope.editRow = function(vendorCode) {
        $location.url('/controlscreen/darestrictionmapping/edit?vendorCode=' + vendorCode);
    };

    $scope.view = function(vendorCode) {
        $location.url('/controlscreen/darestrictionmapping/view?vendorCode=' + vendorCode);
    }

    $scope.getTranslationList = function() {
        var url = 'app/daRestrictionMapping/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lDARestrictionMappingBean)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lDARestrictionMappingBean);
                sharedProperties.setObject($scope.emptyobject);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
        sharedProperties.setObject($scope.emptyObject);
    };

    $scope.getTranslationList();

    // remove to the real data holder
    $scope.deleteRow = function(vendorCode, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/daRestrictionMapping/delete';
            $http({
                method : 'post',
                url : myURL,
                data : vendorCode,
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("DA Restriction Mapping Deleted Successfully");
                    $state.reload();
                } else {
                    logger.logError("Error in Deleting DA Restriction Mapping");
                }
            }).error(function(data) {
                logger.logSuccess("Error in DA Restriction Mapping");
            });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });

    };

});
