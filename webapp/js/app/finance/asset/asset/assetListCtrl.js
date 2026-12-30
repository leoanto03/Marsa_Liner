app.controller('assetListCtrl', function($scope, $state, $http, ngDialog, logger, $location, $controller, $injector, sharedProperties, toaster, $rootScope, utilsService) {

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.numPages = 0;
    $scope.isDisplay = false;
    $scope.isUpload = true;

    $scope.assetViewHeader = {
        assetNo : '',
        assetName : '',
        supplierCode : '',
        companyCode : '',
        purchaseFrom : '',
        purchaseTo : ''

    };

    $scope.getTranslationListUtil = function() {
        var url = 'app/assetmaster/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            console.log($scope.payerList);
            $scope.assetNoList = data.assetNoList;
            $scope.assetNameList = data.assetNameList;
            $scope.supplierList = data.supplierList;
            $scope.companyList = data.companyList;
            $scope.purchaseFromList = data.purchaseFromList;
            $scope.purchaseToList = data.purchaseToList;

            console.log("data loaded")
            console.log(data.lAssetMasterBean)

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.getTranslationListUtil();

    $scope.searchAssetDtl = function() {
      
        console.log(" $scope.assetViewHeader")
        console.log($scope.assetViewHeader)
        
        if($scope.assetViewHeader.purchaseFrom == undefined || $scope.assetViewHeader.purchaseFrom == ''){
	logger.logError("Please Select Purchase From Date");
} else if($scope.assetViewHeader.purchaseTo == undefined || $scope.assetViewHeader.purchaseTo == ''){
	logger.logError("Please Select Purchase To Date");
}else{  
	$scope.rowCollection = [];
	
        $http.post('app/assetmaster/searchAssetDtl', $scope.assetViewHeader).success(function(data) {
            if (data.success == true) {

                angular.forEach(data.invoiceBean, function(row, index) {
                    data.invoiceBean[index].printList = "both";

                });

                $scope.rowCollection = $scope.rowCollection.concat(data.lAssetMasterBean);
                console.log($scope.rowCollection)
            } else {
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        }
    }

    $scope.getAssetList = function() {

        $http.get('app/assetmaster/getAssetList').success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lAssetMasterBean)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lAssetMasterBean);
                console.log($scope.rowCollection);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.getAssetList();

    ;
    $scope.add = function() {
        $state.go("app.finance.asset.asset.add");
    };

    $scope.editRow = function(row) {
        sharedProperties.setObject(row.id);
        $location.url('/finance/asset/asset/edit?assetId=' + row.assetNo);
    }

    $scope.formreset = function() {

        $scope.assetViewHeader = {
            assetNo : '',
            assetName : '',
            supplierCode : '',
            companyCode : '',
            purchaseFrom : '',
            purchaseTo : ''

        };
        $scope.searchAssetDtl();
    };
    
    
    
    $scope.exportExcel=function(){
        debugger;
        if($scope.assetViewHeader.purchaseFrom == undefined || $scope.assetViewHeader.purchaseFrom == ''){
	logger.logError("Please Select Purchase From Date");
} else if($scope.assetViewHeader.purchaseTo == undefined || $scope.assetViewHeader.purchaseTo == ''){
	logger.logError("Please Select Purchase To Date");
}else{
      
            $http.post('app/assetmaster/exportExcel', $scope.assetViewHeader).success(function(data) {
                if(data){
                    debugger;
                    $("#TBExport").bind('click', function() {
                    });
                    $('#TBExport').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                }else{
                    logger.logSuccess("Failed to export");
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
            }
    
    }
    
    $.fn.simulateClick = function() {
        return this.each(function() {
            if ('createEvent' in document) {
                var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
                evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
                this.dispatchEvent(evt);
            } else {
                this.click(); // IE
            }
        });
    }

});
