app.controller('PurchaseOrderLabInvoiceConfListCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window, $state, sharedProperties) {

    $scope.rowCollection = [];
    
    $scope.hideAddIcon=true;

    $scope.getList = function() {
        $scope.rowCollection = [];
        var url = 'purchaseOrder/labInvConfPOlist';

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

    $scope.downloadNewFile = function(id,path,filename) {
        $window.open(path+"/"+filename, 'Simatech', 'height=700,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
    }
    
    $scope.editPurchase = function(bunkerCode,eStatus) {
        if(eStatus == 'A'){
            logger.logError("Edit operation is restricted,Since the Estimation for this Voyage is already approved , the Voyage is Closed and also purchase invoice updated.");
         }else{ 
        	//$location.url('/purchaseOrderSurveyor/edit?purchaseId='+purchaseId);
          	$state.go('app.commercial.bunkerLab.labInvoiceConfirmation.edit',{bunkerCode:bunkerCode})
         }
    }
    
    $scope.viewPurchase = function(purchaseId) {
        //$location.url('/purchaseOrderSurveyor/edit?purchaseId='+purchaseId);
        $state.go('app.commercial.bunkerLab.labInvoiceConfirmation.edit',{bunkerCode:bunkerCode})
    }
    
    
    $scope.verify=function(objItem,indexNo){
        var remarksId="remarks"+indexNo;
        var verifyRemarks=$("#remarks"+indexNo).val();
        console.log(verifyRemarks);
        $scope.verifyValue={
              purchaseOrderNo : '',
              verifyRemarks : '',
              bunkerSurveyNo : ''
        }
        $scope.verifyValue.purchaseOrderNo= objItem.purchaseOrderNo;
        $scope.verifyValue.verifyRemarks= verifyRemarks;
        $scope.verifyValue.bunkerSurveyNo= objItem.bunkerConf;
//       var url='purchaseOrder/verifyRemarks?purchaseNo='+objItem.purchaseOrderNo+'&verifyRemarks='+verifyRemarks;
       if(verifyRemarks!="" && verifyRemarks!=null){
           $http.post("purchaseOrder/verifyRemarksLabInvConfPO",$scope.verifyValue).success(function(response) {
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
        $state.go('app.commercial.bunkerLab.labInvoiceConfPurchaseOrderConfirmList');
        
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
        $http.post('purchaseOrder/cancelLabInvConfPO',$scope.purchaseNo).success(function(response) {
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
    
    
//    $scope.cancelPO = function(purchaseId,id) {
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

'use strict';
app.controller('PurchaseOrderLabInvoiceConfConfirmListCtrl',  function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window,$state,sharedProperties,$timeout) {
    
    debugger;
    
   $scope.rowCollection = [];
    
    $scope.hideAddIcon=true;

    $scope.getList = function() {
        var url = 'purchaseOrder/labInvoiceConfirmListPO';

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

    $scope.downloadNewFile = function(id,path,filename) {
        $window.open(path+"/"+filename, 'Simatech', 'height=700,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
    }
    
    $scope.editPurchase = function(bunkerCode) {
        //$location.url('/labInvoiceConfirmation/edit?bunkerCode='+purchaseId);
          $state.go('app.commercial.bunkerLab.labInvoiceConfirmation.edit',{bunkerCode:bunkerCode})
    }
    
    $scope.viewPurchase = function(purchaseId) {
        $location.url('/labInvoice/view?bunkerCode='+purchaseId);
    }
    
    $scope.cancelConfirm = function(){
        $state.go("app.commercial.bunkerLab.labInvoiceConfPurchaseOrderlist");
    }
    
    $scope.cancelPO=function(purchaseId,id){
        $scope.purchaseNo=purchaseId;
        ngDialog.open({
            template : 'CancelPO',
            scope :$scope
        });
    } 
    
    $scope.yesCancelPo=function(){
        $http.post('purchaseOrder/cancelLabInvConfPO',$scope.purchaseNo).success(function(response) {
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

   
   $scope.sendMailLabInvConPO = function(purchaseOrderNo) {
		$http.get('purchaseOrder/sendMailLabInvConfPO?purchaseOrderNo=' + purchaseOrderNo).success(function(data) {
			if (data.success == true) {
				logger.logSuccess("Mail Sent Successfully!");

				ngDialog.close();
			} else if(data.success == false) {
				logger.logError("Mail Not Sent!");
				ngDialog.close();
			}
		}).error(function(data) {
			console.log("data" + data);
		});

	}
    
});
