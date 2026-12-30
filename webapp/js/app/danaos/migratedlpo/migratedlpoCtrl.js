'use strict';
app.controller('migratedlpoCtrl', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {
    $scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.hideUploadIcon=true;
    $scope.hideAddIcon=true;
    $scope.hideEditIcon=true;
    $scope.getTranslationList = function(limit, offset) {
        var url = 'app/migratedlpo/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            console.log(data);
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lmigratedlpoResultBean)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lmigratedlpoResultBean);
                console.log($scope.rowCollection);
            }

        }).error(function(data) {

            logger.logError("Error Please Try Again");
        });

        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
        sharedProperties.setObject($scope.emptyObject);

    };

    $scope.getTranslationList();
})

// for View Page

app.controller('migratedlpoViewCtrl', function($scope, $rootScope, $stateParams, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window, $state, sharedProperties) {
    var path = $location.path();
    var splitPath = path.split("/");
    var selectedpath = splitPath[splitPath.length - 1];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];

    $http.post('app/migratedlpo/view',selectedpath).success(function(result) {
        $scope.lpoCollection=result;
        console.log(result);
        $scope.rowCollection=result.migratesLpoDetailBean;
        console.log($scope.rowCollection);
    });
    $scope.printLPO= function(lpoNo){
        var url = 'app/invoice/lpo/print?lpoNo=' + lpoNo;
        var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();   
     }
    $scope.cancel = function() {
        $location.path("/migratedlpo/list");
    };
})

