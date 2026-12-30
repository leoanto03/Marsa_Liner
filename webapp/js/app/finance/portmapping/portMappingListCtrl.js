'use strict';
app.controller('portMappingController', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {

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
        $state.go('app.finance.controlscreen.vendorportmapping.add');
    };

    $scope.editRow = function(vendorCode) {
        $location.url('/controlscreen/vendorportmapping/edit?vendorCode=' + vendorCode);
    };

    $scope.view = function(vendorCode) {
        $location.url('/controlscreen/vendorportmapping/view?vendorCode=' + vendorCode);
    }

    $scope.getTranslationList = function() {
        var url = 'app/vendorPortMapping/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lVendorPortMappingBean)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lVendorPortMappingBean);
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
            var myURL = 'app/vendorPortMapping/delete';
            $http({
                method : 'post',
                url : myURL,
                data : vendorCode,
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("Vendor Mapping Deleted Successfully");
                    $state.reload();
                } else {
                    logger.logError("Error in Deleting Vendor Mapping");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Vendor Mapping");
            });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });

    };

});
