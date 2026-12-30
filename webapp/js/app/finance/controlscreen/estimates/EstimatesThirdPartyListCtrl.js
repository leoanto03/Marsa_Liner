'use strict';
app.controller('estimateThirdPartyListCtrl', function($scope, $rootScope, $http, $location, logger, utilsService, ngDialog, $state,sharedProperties,$window,$filter) {

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.hideAddIcon=true;
    $scope.hideEditIcon=true;
    
    $scope.getList1 = function() {
        var url = "app/estimates/JVlist";
        $http.post(url).success(function(data) {
            if (data.success == true) {
               
                $scope.jvNoList= data.jvNoList;
               
            }else{
                logger.logError(data.message);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
        
    };
    $scope.getList = function() {
        var url = "app/estimates/thirdPartyList";
        $http.post(url).success(function(data) {
            if (data.success == true) {
                console.log("estimates list");
                console.log(data.estimatesList)
           //     $scope.rowCollection = data.estimatesList;
              //  $scope.jvNoList= data.jvNoList;
                if($scope.estFilter=='B'){
                    $scope.rowCollection = data.estimatesList;
                }
                if($scope.estFilter=='A' || $scope.estFilter=='P'){
                    var arryObj = $filter('filter')(data.estimatesList, { status:  $scope.estFilter});
                    $scope.rowCollection =arryObj;
                }
                if($scope.estFilter=='N'){
                    var arryObj = $filter('filter')(data.estimatesList, { status:null });
                    $scope.rowCollection =arryObj;
                }
            }else{
                logger.logError(data.message);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
        $scope.getList1();
    };

    $scope.getList();
    
   

    

    
  
     $scope.estimateTypeList=[];
         var est2={};
         est2.id='B';
         est2.text='All';
         $scope.estimateTypeList.push(est2);
         
         var est3={};
         est3.id='N';
         est3.text='New';
         $scope.estimateTypeList.push(est3);
         
         var est1={};
         est1.id='P';
         est1.text='Pending';
         $scope.estimateTypeList.push(est1);
                 
        var est={};
        est.id='A';
        est.text='Approved';
        $scope.estimateTypeList.push(est);
        
        
   
        
        $scope.estFilter='B';
    
    $scope.add = function(estObj) {
        if(estObj.vesselOwner=='Third Party' || estObj.vesselOwner=='Owned - Chartered out'){
            $state.go('app.finance.controlscreen.estimates-thirdparty-add',{ vesselName:estObj.vesselName,vesselCode:estObj.vesselCode,voyageId:estObj.voyageId,vesselOwner:estObj.vesselOwner,voyageCostingStatus:estObj.voyageCostingStatus,voyageClose:estObj.voyageClose});
        }else{
            $state.go('app.finance.controlscreen.estimates-add',{ vesselName:estObj.vesselName,vesselCode:estObj.vesselCode,voyageId:estObj.voyageId,vesselOwner:estObj.vesselOwner,voyageCostingStatus:estObj.voyageCostingStatus,voyageClose:estObj.voyageClose});
        }
    };
    
    /*$scope.editRow = function(SubGroupMasterData) {
        sharedProperties.setObject(SubGroupMasterData);
        $scope.add();
    };*/
    $scope.editRow = function(obj) {
        
        if(obj.vesselOwner=='Third Party' || obj.vesselOwner=='Owned - Chartered out'){
            $state.go('app.finance.controlscreen.estimates-thirdparty-edit',{estimateCode:obj.estimateCode,vesselOwner:obj.vesselOwner,voyageCostingStatus:obj.voyageCostingStatus,voyageClose:obj.voyageClose});
        }else{
            $state.go('app.finance.controlscreen.estimates-edit',{estimateCode:obj.estimateCode,vesselOwner:obj.vesselOwner,voyageCostingStatus:obj.voyageCostingStatus,voyageClose:obj.voyageClose});
        }
    }
    
    $scope.approve = function(obj){
        if(obj.vesselOwner=='Third Party' || obj.vesselOwner=='Owned - Chartered out'){
            $location.path("/controlscreen/estimateThirdPartyView/"+obj.estimateCode+"/approve/"+obj.vesselOwner+"/"+obj.voyageCostingStatus);
        }else{
            $location.path("/controlscreen/estimateView/"+obj.estimateCode+"/approve/"+obj.vesselOwner+"/"+obj.voyageCostingStatus);
        }
    };
    
    
    $scope.deleteRow = function(obj, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/estimatesthirdparty/delete';
            $http({
                method : 'post',
                url : myURL,
                data : obj.estimateCode,
            }).success(function(data) {
                if (data.success) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("deleted successfully");
                    $state.reload();
                } else {
                    logger.logError("Error in deleting Record!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete!");
            });
        });

    };
    /**
     * print journal voucher 
     */
    $scope.printJournalVoucherDiv = function(journalNo){
        var url = 'app/journalVoucher/print?journalNo=' + journalNo;
        
        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();   
     }
    
    $scope.jvBulkPrint = function(){
        var url = 'app/journalVoucher/bulkPrint?fromJournalNo=' + $scope.fromJvNo+'&toJournalNo='+$scope.toJvNo;
        
        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();   
     }
});
