
    app.controller('PinApprovalList', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, 
            $modal, utilsService, sharedProperties, $state,$window,$controller) {

        //$scope.pageCounters = [14, 16, 17, 18, 150, 500, 1000 ];

        $scope.offsetCount = 0;
        $scope.limitCount = 1000;
        $scope.rowCollection = [];
        $scope.displayedCollection = [];
        $scope.itemsByPage = 150;
        $scope.initial = {}; 
        $scope.isAdd = true; 
        $scope.hideDownloadIcon= true;
        
        $scope.fromToPurInvList=[];
        $scope.bulkPurInvoice = {
                fromPurInvoiceNo:'',
                toPurInvoiceNo:''
        }
        
        $scope.purchaseInvoiceData = {
                puchaseInvoiceNo :'',
                puchaseInvoiceDate :'',
                supplier :'',
                partyInvoiceNo :'',
                partyInvoiceDate :'',
                purchaseNo :'',
                dueDate :'',
                currency :'',
                exgRate :'',
                amountLocal :'',
                amountUSD :'',
                company :'',
                description :'',
                type:'',
                purInvDetail : [],
                detailArr:[],
                edit : false
             };
      
        $scope.getPurchaseInvoiceList = function() {
           console.log("call list")
            $http.get('app/purchaseinvoice/DraftlistInsurancePIN?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode='+'F3591').success(function(data) {
                console.log("data")
                console.log(data)
               if (data.success == true && !utilsService.isUndefinedOrNull(data.objPuInvHdrLstBean)) {
                   
                   console.log("hello")
                   console.log(data.objPuInvHdrLstBean)
                    $scope.rowCollection = $scope.rowCollection.concat(data.objPuInvHdrLstBean);
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        };

        $scope.getPurchaseInvoiceList();

        
      
        // Redirecting Page For Edit Functionality

        $scope.editRow = function(purchaseInvoiceNo,index) {
            $scope.isAdd  = false;
            $location.path("/invoice/purchaseinvoice/PurchaseInvoiceEditTemp/"+purchaseInvoiceNo);
        };
        // remove to the real data holder
        $scope.deleteRow = function(purchaseInvoiceNo, index) {
            ngDialog.openConfirm().then(function() {
                var myURL = 'app/purchaseinvoice/delete';
                $http({
                    method : 'post',
                    url : myURL,
                    data : purchaseInvoiceNo,
                }).success(function(data) {
                    if (data == true) {
                        var tableData = $scope.rowCollection;
                        $scope.rowCollection.splice(index, 1);
                        logger.logSuccess("Purchase Invoice deleted successfully");
                    } else {
                        logger.logError("Error in deleting Purchase Invoice master!");
                    }
                }).error(function(data) {
                    logger.logSuccess("Error in Delete Purchase Invoice Master!");
                });
                console.log('Modal promise resolved. Value: ');
            }, function(reason) {
                console.log('Modal promise rejected. Reason: ', reason);
            });

        };
        
     // Redirecting Page For View Functionality
        $scope.view = function(purchaseInvoiceNo,index) {
            $scope.isAdd  = false;
            $location.path("/invoice/purchaseinvoice/PurchaseInvoiceView/"+purchaseInvoiceNo);
        };

            
    });

