'use strict';
app.controller('purchaseinvoiceCtrl', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {
    $scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.purchaseData = {
        inCode : '',
        docNo : '',
        inDate : '',
        orderCode : '',
        vessel : '',
        delPort : '',
        delDate : ''

    }
    $scope.hideUploadIcon=true;
    $scope.hideAddIcon=true;
    $scope.hideEditIcon=true;
    
    $scope.getTranslationList = function(limit, offset) {
        var url = 'app/purchase/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            console.log(data);
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lPurchaceInvoiceResultBean)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lPurchaceInvoiceResultBean);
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

app.controller('purchaseinvoiceViewCtrl', function($scope, $rootScope, $stateParams, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window, $state, sharedProperties) {
    var path = $location.path();

    var splitPath = path.split("/");
    var selectedpath = splitPath[splitPath.length - 1];
    // alert("path"+selectedpath);
    $scope.rowCollection = [];
    $scope.displayedCollection = [];

    $scope.purchaseData = {
        inCode : '',
        inDate : '',
        vessel : '',
        department1 : '',
        supplier : '',
        reqCode:'',
        departmentNo1 : '',
        orderCode:'',
        shipReq:'',
        delDate : '',
        delPort:'',
        currency:'',
        exchangeRate:'',
        referenceCode:'',
        item : '',
        product : '',
        deliveryQuantity : '',
        invoiceQuantity : '',
        discount2 : '',
        unitPrice : '',
        total : '',
        totalUsd : '',
        totalDiscount : '',
        netTotal : '',
        purTotal : ''

    }
   
    var purchaseData = selectedpath;
    var inCode = $stateParams.inCode;
    console.log(inCode);
    $http.post('app/purchase/view', inCode).success(function(result) {
        console.log("resultttt");
        console.log(result);

        $scope.purchaseData.inCode = result.inCode;
        $scope.purchaseData.inDate = result.inDate;
        $scope.purchaseData.vessel = result.vessel;
        $scope.purchaseData.department1 = result.department1;        
        $scope.purchaseData.supplier = result.supplier;
        $scope.purchaseData.reqCode = result.reqCode;
        
        $scope.purchaseData.orderCode = result.orderCode;
        $scope.purchaseData.shipReq = result.shipReq;
        $scope.purchaseData.delPort = result.delPort;
        $scope.purchaseData.delDate = result.delDate;
        $scope.purchaseData.currency = result.currency;
        $scope.purchaseData.exchangeRate = result.exchangeRate;
        $scope.purchaseData.referenceCode = result.referenceCode;    
        
        $scope.purchaseData.item = result.item;
        $scope.purchaseData.product = result.product;
        $scope.purchaseData.deliveryQuantity = result.deliveryQuantity;
        $scope.purchaseData.invoiceQuantity = result.invoiceQuantity;
        $scope.purchaseData.unitPrice = result.unitPrice;
        $scope.purchaseData.discount2 = result.discount2;
        $scope.purchaseData.purTotal = result.purTotal;
        $scope.purchaseData.totalDiscount = result.totalDiscount;
        $scope.purchaseData.netTotal = result.netTotal;        
        console.log(result.purTotal);
        $scope.rowCollection = $scope.rowCollection.concat(result.myGrid);
    })
    
    $scope.cancel = function() {
            $location.path("/purchase/list");
    };
})

