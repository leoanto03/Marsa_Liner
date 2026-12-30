'use strict';
app.controller('danaospurchaseinvoicectrl', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.hideUploadIcon=true;
    $scope.hideAddIcon=true;
    $scope.hideEditIcon=true;
    $scope.danaospurchaseinvoiceList = function() {
        var url = 'app/danaosPurchaseInvoice/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lDanaosPurchaseInvoiceBean);
                console.log($scope.rowCollection);
               // sharedProperties.setObject($scope.emptyObject);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };
    $scope.danaospurchaseinvoiceList();
});
app.controller('danaospurchaseinvoiceviewctrl', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {
    var path = $location.path();
    var splitPath = path.split("/");
    var selectedpath= splitPath[splitPath.length - 1]; 
    $http.post('app/danaosPurchaseInvoice/listview',selectedpath).success(function(result) {
        $scope.danaosPinCollection=result;
        $scope.rowCollection=result.lMigratedDanaosPinBean;
        
        for(var i=0;i<result.lMigratedDanaosPinBean.length;i++){
            
        }
    });
    $scope.printPurchaseInvoice= function(puchaseInvoiceNo){
        var url = 'app/purchaseinvoice/print?purInvNo=' + puchaseInvoiceNo;
        var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();   
     };
    
    $scope.cancel = function() {
        $location.path("/Danaos/migratedDanaosPurchaseInvoice");
    };
});
