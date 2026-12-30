app.controller('purchaseOrderCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal,$stateParams, $controller, utilsService, $window, $state, sharedProperties, $timeout) {

    $scope.rowCollection = [];
    
    $scope.hideAddIcon=true;

    $scope.poQuantityDetails = {
		ponumber : '',
		type : '',
		quantity : '',
		rate : '',
		bunkerValue : '',
		barging : '',
		totalBunkerValue : '',
		invoiceNo : '',
		remarks : '',
		verifyRemarks : '',
		initial : '',
		phySupplier : ''
};

 $scope.poFeedbackBean = {
		poNumber : '',
		type : '',
		quantity : '',
		rate : '',
		bunkerValue : '',
		barging : '',
		totalBunkerValue : '',
		invoiceNo : '',
		remarks : '',
		verifyRemarks : '',
		initial : '',
		phySupplier : ''
	};

    $scope.getList = function() {
        $scope.rowCollection = [];
        var url = 'purchaseOrder/list';

        $http.get(url).success(function(data) {
            $scope.rowCollection = $scope.rowCollection.concat(data.lPurchaseOrderBean);
            console.log(data);
            sharedProperties.setObject($scope.emptyObject);

            $scope.showEmptyLabel = $scope.rowCollection.length == 0 ? true : false;
        }).error(function(data) {
            logger.logError("Please Try Again");
        });

    }

    $scope.getList();

    $scope.editPurchase = function(purchaseId,eStatus) {
        if(eStatus == 'A'){
            logger.logError("Edit operation is restricted,Since the Estimation for this Voyage is already approved , the Voyage is Closed and also purchase invoice updated.");
         }else{ 
        $location.url('/purchaseOrder/edit?purchaseId='+purchaseId);
         }
    }
    
    $scope.viewPurchase = function(purchaseId) {
        $location.url('/purchaseOrder/view?purchaseId='+purchaseId);
    }
    
    
    $scope.verify=function(objItem,indexNo){
        var remarksId="remarks"+indexNo;
        var verifyRemarks=$("#remarks"+indexNo).val();
        console.log(verifyRemarks);
        $scope.verifyValue={
              purchaseOrderNo : '',
              verifyRemarks : ''
        }
        $scope.verifyValue.purchaseOrderNo= objItem.purchaseOrderNo;
        $scope.verifyValue.verifyRemarks= verifyRemarks;
//       var url='purchaseOrder/verifyRemarks?purchaseNo='+objItem.purchaseOrderNo+'&verifyRemarks='+verifyRemarks;
       if(verifyRemarks!="" && verifyRemarks!=null){
           $http.post("purchaseOrder/verifyRemarks",$scope.verifyValue).success(function(response) {
               console.log(response);
               if(response.success==true){
                   logger.logSuccess(response.purchaseOrderBean.msg);
                   $scope.rowCollection = [];
                   $scope.getList();
               }else{
                   logger.logError("Error in VerifyPO");
               }
           })
       }else{
           logger.logError("Please enter the Verify Remarks");
       }
    }
    

    $scope.viewPOConfirmList = function(){
        $state.go('app.commercial.purchaseOrder.confirmList');
        
    } 
    
    $scope.cancelPO=function(purchaseId,bunkerConfID,id,eStatus){
        if(eStatus == 'A'){
            logger.logError("Delete operation is restricted,Since the Estimation for this Voyage is already approved , the Voyage is Closed and also purchase invoice updated.");
         }else{ 
        $scope.purchaseNo=purchaseId;
        $scope.bunkerConfID=bunkerConfID;
        ngDialog.open({
            template : 'CancelPO',
            scope :$scope
        });
         }
    }
    
    $scope.yesCancelPo=function(){
        $http.post('purchaseOrder/cancelPO',$scope.purchaseNo).success(function(response) {
            console.log(response);
            if(response.success==true){
                if(response.purchaseOrderBean.cancelStatus==true){
                    logger.logSuccess(response.purchaseOrderBean.msg);
                    $scope.rowCollection = [];
                    $scope.getList();
                }else{
                    logger.logError(response.purchaseOrderBean.msg);
                }
            }else{
                logger.logError("Error in CancelPO");
            }
        });
        ngDialog.close();
    }
    
    $scope.noCancelPO=function(){
        ngDialog.close();
    }
    

    $scope.viewPODetails = function(object) {
	 $scope.poQuantityDetails.bunkerConfNo = object.bunkerConf;
	 $scope.poQuantityDetails.supplierName = object.supplierName;
	 $scope.poQuantityDetails.vessel = object.vessel;
	 $scope.poQuantityDetails.voyage = object.voyage;
	 $scope.poQuantityDetails.port = object.port;
	 $scope.poQuantityDetails.bndNo = object.bndNo;
	 $scope.poQuantityDetails.initial = object.initial;
	 $scope.poQuantityDetails.phySupplier = object.phySupplier;

	 $scope.poQuantityDetails.poNumber = object.purchaseOrderNo;
	 $scope.poQuantityDetails.type = object.bunkerName;
	 $scope.poQuantityDetails.quantityNomin = object.quantityNomin;
     $scope.poQuantityDetails.quantity = object.quantityNew;
	 $scope.poQuantityDetails.rate = object.price.toLocaleString();
	 $scope.poQuantityDetails.bunkerValue = object.amount.toLocaleString();
	 $scope.poQuantityDetails.barging = object.totalBargingFee;
	 $scope.poQuantityDetails.totalBunkerValue = object.totalBunkerValue.toLocaleString();
	 $scope.poQuantityDetails.invoiceNo = object.remarks;
	 $scope.poQuantityDetails.remarks = object.verifyRemarks;
     $scope.poQuantityDetails.creditNo = object.creditNo;
     $scope.poQuantityDetails.vesselEmailID = object.vesselEmailID;
     $scope.poQuantityDetails.rowCollectionDtl = object.purchaseOrderBunkDtlBean;
	 $scope.poQuantityDetails.verifyRemarks = '';
	 $scope.poQuantityDetails.uploadfiles = object.uploadfiles;
		 		ngDialog.open({
            		scope : $scope,
            		template : 'views/commercial/PurchaseOrder/PurchaseOrderViewQuantityDetails',
            		controller : $controller('viewQuantityDetails', {
                	$stateParams :$stateParams,
                	$scope : $scope, 
                	$rootScope :$rootScope, 
                	$http:$http, 
                	$location:$location,
                	logger:logger, 
                	utilsService:utilsService, 
                	$state:$state, 
                	$window:$window
            	}),
            	showClose : false,
            	closeByDocument : false,
            	closeByEscape : false,
            	preCloseCallback : $scope.getTranslationListUtil
        		});
                 
   } 


    $scope.Export = function() {
        $http.post('purchaseOrder/generateExcelReport').success(function(data) {
            console.log(data);
            if (data.success == true) {
                logger.logSuccess("Report Exported successfully!");
                $scope.poQuantityDetails.filePath="filePath/"+data.fileName;
                $scope.poQuantityDetails.fileName=data.fileName;
                $timeout(function(){ $('#tbExcelExport').simulateClick('click')},100);
                 
            }
       }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
   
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

	$scope.sendMailPOFeedback = function(object, purchaseOrderNo, vesselEmailID, index) {
		if (object.quantityNew != null && object.quantityNew != "" && object.quantityNew != undefined && object.quantityNew != 0) {
			if (vesselEmailID != null && vesselEmailID != '' && vesselEmailID != undefined && vesselEmailID != 'null') {
				$http.get('purchaseOrder/sendMailPOFeedback?purchaseOrderNo=' + purchaseOrderNo).success(function(data) {
					if (data.success) {
						logger.logSuccess("Mail Sent Successfully!");
						$scope.getList();
					} else {
						logger.logError("Mail Not Sent!");
					}
				}).error(function(data) {
					console.log("data" + data);
				});
			} else {
				logger.logError("Vessel Email ID not available, please update mail ID to send mail.");
			}
		} else {
			logger.logError("Delivered Qty not available. Please update Delivered Qty.");
		}
	}
	
	$scope.viewFeedback = function(object) {
			$scope.poFeedbackBean.poNumber = object.purchaseOrderNo;
			ngDialog.open({
				scope: $scope,
				template: 'views/commercial/PurchaseOrder/PurchaseOrderFeedback',
				controller: $controller('feedbackCtrl', {
					$stateParams: $stateParams,
					$scope: $scope,
					$rootScope: $rootScope,
					$http: $http,
					$location: $location,
					logger: logger,
					utilsService: utilsService,
					$state: $state,
					$window: $window
				}),
				showClose: false,
				closeByDocument: false,
				closeByEscape: false,
				preCloseCallback: $scope.getTranslationListUtil
			});

   }

//$scope.cancelPO = function(purchaseId,id) {
//        ngDialog.open().then(function() {
//            var url = 'purchaseOrder/cancelPO';
//            $http({
//                method : 'post',
//                url : url,
//                data : purchaseId,
//            }).success(function(response) {
//                if(response.success==true){
//                    if(response.purchaseOrderBean.cancelStatus==true){
//                        logger.logSuccess(response.purchaseOrderBean.msg);
//                        $scope.rowCollection = [];
//                        $scope.getList();
//                    }else{
//                        logger.logError(response.purchaseOrderBean.msg);
//                    }
//                }else{
//                    logger.logError("Error in CancelPO");
//                }
//            })
//        });
//    }
    
})

app.controller('purchaseOrderConfirmListCtrl',  function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window, $state, sharedProperties, $controller, $stateParams) {
    
   
    $scope.poFeedbackBean = {
		poNumber : '',
		type : '',
		quantity : '',
		rate : '',
		bunkerValue : '',
		barging : '',
		totalBunkerValue : '',
		invoiceNo : '',
		remarks : '',
		verifyRemarks : '',
		initial : '',
		phySupplier : ''
	};
    
   $scope.rowCollection = [];
    
    $scope.hideAddIcon=true;

    $scope.getList = function() {
        var url = 'purchaseOrder/confirmList';

        $http.get(url).success(function(data) {
            $scope.rowCollection = $scope.rowCollection.concat(data.lPurchaseOrderBean);
            console.log(data);
            sharedProperties.setObject($scope.emptyObject);

            $scope.showEmptyLabel = $scope.rowCollection.length == 0 ? true : false;
        }).error(function(data) {
            logger.logError("Please Try Again");
        });

    }

    $scope.getList();

    $scope.editPurchase = function(purchaseId) {
        $location.url('/purchaseOrder/edit?purchaseId='+purchaseId);
    }
    
    $scope.viewPurchase = function(purchaseId) {
        $location.url('/purchaseOrder/confirmlistview?purchaseId='+purchaseId);
    }
    
    $scope.cancelConfirm = function(){
        $state.go("app.commercial.purchaseOrder.list");
    }
   
    
    $scope.cancelPO = function(){
        $state.go('app.commercial.purchaseOrder.confirmList');
        
    }
    
    $scope.cancelPO=function(purchaseId,bunkerConfID,id){
        $scope.purchaseNo=purchaseId;
        $scope.bunkerConfID=bunkerConfID;
        ngDialog.open({
            template : 'CancelPO',
            scope :$scope
        });
    } 
    
    $scope.yesCancelPo=function(){
        $http.post('purchaseOrder/cancelPO',$scope.purchaseNo).success(function(response) {
            console.log(response);
            if(response.success==true){
                if(response.purchaseOrderBean.cancelStatus==true){
                    logger.logSuccess(response.purchaseOrderBean.msg);
                    $scope.rowCollection = [];
                    $scope.getList();
                }else{
                    logger.logError(response.purchaseOrderBean.msg);
                }
            }else{
                logger.logError("Error in CancelPO");
            }
        });
        ngDialog.close();
    }

	$scope.sendMailPOFeedback = function(object, purchaseOrderNo, vesselEmailID, index) {
		if (vesselEmailID != null && vesselEmailID != '' && vesselEmailID != undefined && vesselEmailID != 'null') {
			$http.get('purchaseOrder/sendMailPOFeedback?purchaseOrderNo=' + purchaseOrderNo).success(function(data) {
				if (data.success) {
					logger.logSuccess("Mail Sent Successfully!");
					 $scope.getList();
				} else {
					logger.logError("Mail Not Sent!");
				}
			}).error(function(data) {
				console.log("data" + data);
			});
		} else {
			logger.logError("Vessel Email ID not available, please update mail ID to send mail.");
		}
	}
	
	$scope.viewFeedback = function(object) {
	 $scope.poFeedbackBean.poNumber = object.purchaseOrderNo;
		 		ngDialog.open({
            		scope : $scope,
            		template : 'views/commercial/PurchaseOrder/PurchaseOrderFeedback',
            		controller : $controller('feedbackCtrl', {
                	$stateParams :$stateParams,
                	$scope : $scope, 
                	$rootScope :$rootScope, 
                	$http:$http, 
                	$location:$location,
                	logger:logger, 
                	utilsService:utilsService, 
                	$state:$state, 
                	$window:$window
            	}),
            	showClose : false,
            	closeByDocument : false,
            	closeByEscape : false,
            	preCloseCallback : $scope.getTranslationListUtil
        		});
                 
   } 
    
    $scope.noCancelPO=function(){
        ngDialog.close();
    }
    
    
});

app.controller('viewQuantityDetails', function($stateParams , $scope , $rootScope, $http, $location,logger, utilsService, $state, $window,ngDialog) {
    $scope.cancel = function() {
        ngDialog.close();    
    };
 $scope.viewAndDownloadFile = function(filepath, filename) {
        
        var poNo = "";
        if ($scope.purchaseOrder && $scope.purchaseOrder.purchaseOrderNo) {
            poNo = $scope.purchaseOrder.purchaseOrderNo;
        } else if ($scope.poQuantityDetails && $scope.poQuantityDetails.poNumber) {
            poNo = $scope.poQuantityDetails.poNumber;
        }

        var apiUrl = "purchaseOrder/viewOrDownloadFile?poNumber=" + poNo + "&fileName=" + filename;

        var wnd = $window.open(apiUrl, 'FileViewer', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');

        if (wnd) {
            var ext = filename.split('.').pop().toLowerCase();
            if (ext === 'pdf' || ext === 'jpg' || ext === 'jpeg' || ext === 'png') {
                setTimeout(function() {
                    wnd.print();
                }, 1000);
            }
        }
    };

    $scope.downloadFile = function(filepath, filename) {
        var link = document.createElement('a');
        link.href = filepath;
        link.download = filename;
        document.body.appendChild(link);
        link.click();
        document.body.removeChild(link);
    };

    $scope.closeViewer = function() {
        ngDialog.close();
    };

    $scope.verify=function(objItem,indexNo){
		
        console.log($scope.poQuantityDetails.verifyRemarks);
        $scope.verifyValue={
              purchaseOrderNo : '',
              verifyRemarks : '',
              voyage : '',
              vessel : '',
              bunkerConf : '',
              totalBunkerValue : '',
              remarks: ''
        }
        $scope.verifyValue.purchaseOrderNo = $scope.poQuantityDetails.poNumber;
        $scope.verifyValue.verifyRemarks = $scope.poQuantityDetails.verifyRemarks;
        $scope.verifyValue.voyage = $scope.poQuantityDetails.voyage;
        $scope.verifyValue.vessel = $scope.poQuantityDetails.vessel;
        $scope.verifyValue.bunkerConf = $scope.poQuantityDetails.bunkerConfNo;
        $scope.verifyValue.totalBunkerValue = $scope.poQuantityDetails.totalBunkerValue.replace(',', '');
        $scope.verifyValue.remarks = $scope.poQuantityDetails.invoiceNo;
        $scope.verifyValue.creditNo = $scope.poQuantityDetails.creditNo;
        $scope.verifyValue.vesselEmailID = $scope.poQuantityDetails.vesselEmailID;
        $scope.verifyValue.rowCollections = $scope.poQuantityDetails.rowCollections;
//       var url='purchaseOrder/verifyRemarks?purchaseNo='+objItem.purchaseOrderNo+'&verifyRemarks='+verifyRemarks;
       if($scope.poQuantityDetails.verifyRemarks!="" && $scope.poQuantityDetails.verifyRemarks!=null){
    	   if ($scope.poQuantityDetails.quantity!=null && $scope.poQuantityDetails.quantity!="" && $scope.poQuantityDetails.quantity!=undefined && $scope.poQuantityDetails.quantity!=0) {
               $http.post("purchaseOrder/verifyRemarks",$scope.verifyValue).success(function(response) {
                   console.log(response);
                   if(response.success==true){
                       logger.logSuccess(response.purchaseOrderBean.msg);
                       $scope.rowCollection = [];
                       $scope.getList();
                       ngDialog.close();  
                   }else{
                       logger.logError("Error in VerifyPO");
                   }
               })
    	   }else{
    		   logger.logError("Delivered Qty not available. Please update Delivered Qty.");
    	   }
       }else{
           logger.logError("Please enter the Verify Remarks");
       }
    }
  
});

app.controller('feedbackCtrl', function($stateParams , $scope , $rootScope, $http, $location,logger, utilsService, $state, $window,ngDialog) {
    $scope.cancel = function() {
        ngDialog.close();    
    };

	var purchaseId = $scope.poFeedbackBean.poNumber;
    $http.post('purchaseOrder/viewPOFeedback',purchaseId).success(function(result) {
        if(result.success == true){
            $scope.purchaseOrder=result.purchaseOrderBean;
        }else{
            logger.logError("Error in view");
        }
    });
  
});

