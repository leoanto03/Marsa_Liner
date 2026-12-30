'use strict';
app.controller('purchaseInvoiceListCtrl', function($scope, $rootScope, $http, $location, logger, $log,$filter, ngDialog, $modal, utilsService, sharedProperties, $state, $window, $controller,$timeout,$injector,toaster) {

    $scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;

    $scope.initial = {};
    $scope.isAdd = true;
    $scope.hideDownloadIcon = true;

    $scope.rowCollection = [];
    $scope.columns = [];

    $scope.getPurchaseInvoiceList = function () {

        $http.get('app/petraPurchaseInvoice/getList').success(function (data) {

            if (data.length > 0) {

                $scope.rowCollection = data;

                $scope.columns = Object.keys(data[0]);
            }

        }).error(function () {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.getPurchaseInvoiceList();
    
    
    $scope.view = function(purchaseInvoiceNo) {
        debugger;
        $scope.isAdd = false;
        $location.path("/invoice/purchaseinvoice/PetraPurchaseInvoiceView/" + purchaseInvoiceNo);
    };
    
  
});

app.controller('petrapurchaseInvoiceViewCtrl', function($scope, $rootScope, $http, $stateParams,$location, logger, $log,$filter, ngDialog, $modal, utilsService, sharedProperties, $state, $window, $controller,$timeout,$injector,toaster) {

    $scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;

    $scope.initial = {};
    $scope.isAdd = true;
    $scope.hideDownloadIcon = true;

    $scope.rowCollection = [];
    $scope.columns = [];

    var purchaseInvoiceNo = $stateParams.purchaseInvoiceNo;

    $scope.header  = {};
    $scope.details = [];
    $scope.totals  = { totalAmount: 0, totalAdvance: 0, netAmount: 0 };
    
    $scope.goBack = function() {
        $location.path("/invoice/purchaseinvoice/PetraPurchaseInvoiceList");
  };

    $http.get('app/petraPurchaseInvoice/getViewData?purInvNo=' + purchaseInvoiceNo)
        .success(function(data) {
            console.log('--------------', data);

            $scope.header = data.header;

            $scope.details = data.details;

            var totalAmt = 0;
            angular.forEach(data.details, function(row) {
                totalAmt += parseFloat(row.totalAmt || 0);
            });

            $scope.totals.totalAmount   = totalAmt.toFixed(2);
            $scope.totals.totalAdvance  = '0.00';
            $scope.totals.netAmount     = totalAmt.toFixed(2);

        }).error(function(data) {
            console.error('Error fetching invoice data', data);
        });
});
