app.controller('supplierMonthlyFeedbackCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal,$stateParams, $controller, utilsService, $window, $state, sharedProperties, $timeout) {

    $scope.rowCollection = [];
    
    $scope.hideAddIcon=true;

    $scope.supplierMonthlyFeedback = {
		portCode : '',
		yearId : ''
};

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
	
	const startYear = 2016;
	const currentYear = new Date().getFullYear();
	$scope.yearList = [];

	for (let year = startYear; year <= currentYear; year++) {
		$scope.yearList.push({ id: year.toString(), text: year.toString() });
	}
	
    $scope.supplierMonthlyFeedback.yearId = $scope.yearList[$scope.yearList.length - 1].id;

	$scope.portofSupplyList = [];
	$scope.getDropdownvalue1 = function() {
		$http.get('bunkerRequest/getport').success(function(datas) {
			$scope.portofSupplyList = datas.portofSupplyList;
		}).error(function(datas) {
		});
	}
	$scope.getDropdownvalue1();

    $scope.search = function(supplierMonthlyFeedback) {
        $scope.rowCollection = [];
		var url = 'purchaseOrder/supplierMonthlyFeedbacklist?yearID=' + $scope.supplierMonthlyFeedback.yearId + "&port=" + $scope.supplierMonthlyFeedback.portCode;
        $http.get(url).success(function(data) {
            $scope.rowCollection = data.supplierMonthlyFeedback;
            console.log(data);
            sharedProperties.setObject($scope.emptyObject);
            $scope.showEmptyLabel = $scope.rowCollection.length == 0 ? true : false;
        }).error(function(data) {
            logger.logError("Please Try Again");
        });
    }
    $scope.search($scope.supplierMonthlyFeedback);
    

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
        $state.go('app.commercial.supplierFeedBack.confirmList');
        
    } 
    
    $scope.cancelPO=function(purchaseId,id,eStatus){
        if(eStatus == 'A'){
            logger.logError("Delete operation is restricted,Since the Estimation for this Voyage is already approved , the Voyage is Closed and also purchase invoice updated.");
         }else{ 
        $scope.purchaseNo=purchaseId;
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

app.controller('supplierFeedbackConfirmListCtrl',  function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window, $state, sharedProperties, $controller, $stateParams) {
    
   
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

        var url = 'purchaseOrder/supplierFeedbackconfirmList';
    $scope.getList = function() {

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
        $location.url('/purchaseOrder/view?purchaseId='+purchaseId);
    }
    
    $scope.cancelConfirm = function(){
        $state.go("app.commercial.supplierFeedBack.list");
    }
   
    
    $scope.cancelPO = function(){
        $state.go('app.commercial.supplierFeedBack.confirmList');
        
    }
    
    $scope.cancelPO=function(purchaseId,id){
        $scope.purchaseNo=purchaseId;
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
    
	$scope.deleteandReSendFeedbackButton = function(purchaseOrderNo, vesselEmailID, index) {
		if (vesselEmailID != null && vesselEmailID != '' && vesselEmailID != undefined && vesselEmailID != 'null') {
			$scope.purchaseNo = purchaseOrderNo;
			$scope.index = index;
			ngDialog.open({
				template: 'resendFeedback',
				scope: $scope
			});
		} else {
			logger.logError("Vessel Email ID not available, please update mail ID to send mail.");
		}
	}

	$scope.deleteandReSendFeedback = function() {
		$http.get('purchaseOrder/deleteandreSendMailFeedback?purchaseOrderNo=' + $scope.purchaseNo.purchaseOrderNo).success(function(data) {
			if (data.success) {
				logger.logSuccess("Mail Sent Successfully!");
				$scope.closePopup();
				setTimeout(function() {
					$http.get(url).success(function(data) {
						$scope.rowCollection = data.lPurchaseOrderBean;
						console.log(data);
						sharedProperties.setObject($scope.emptyObject);

						$scope.showEmptyLabel = $scope.rowCollection.length == 0 ? true : false;
					}).error(function(data) {
						logger.logError("Please Try Again");
					});
				}, 1000);
			} else {
				logger.logError("Mail Not Sent!");
			}
		}).error(function(data) {
			console.log("data" + data);
		});
	}
	
    $scope.closePopup = function(){
        ngDialog.close();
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
