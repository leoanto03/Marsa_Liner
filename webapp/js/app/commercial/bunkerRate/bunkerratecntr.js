app.controller('BunkerRateCntrl', function($scope, $rootScope, $http, $location, logger, 
        $log, ngDialog, $modal, utilsService, $window, $state, sharedProperties) {

    
    
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    
    $scope.rowBunkerConfirmCollection = [];
    $scope.displayedBunkerConfirmCollection = [];

    $scope.BunkerRateData = {
        supplierName : '',
        bunkerRequestNo : '',
        qdate : '',
        fueloil : '',
        gasoil : '',
        miscellaneous : '',
        remarks : '',
        fobarging : '',
        gobarging : '',
        fo_radio : '',
        go_radio : '',
        vendorCode : '',
        vendorCurrCode : '',
        vendorExgRate : ''
    }

    $scope.getList = function() {
        var url = 'bunkerRate/list';

        $http.get(url).success(function(data) {

            $scope.rowCollection = $scope.rowCollection.concat(data.lBunkerRate);
            console.log(data);
            sharedProperties.setObject($scope.emptyObject);

            $scope.showEmptyLabel = $scope.rowCollection.length == 0 ? true : false;
            console.log($scope.showEmptyLabel);
        }).error(function(data) {

            logger.logError("Please Try Again");
        });

    }

    $scope.getList();

    $scope.add = function() {
        $state.go('app.commercial.bunkerRate.list-add');
    }
    
    $scope.loadSubList=function(rowIndex){
        if(!$scope.rowCollection[rowIndex].isSubListStatus){
                $scope.rowCollection[rowIndex].isSubListStatus=true;
        }else{
            $scope.rowCollection[rowIndex].isSubListStatus=false;
        }
        
      };
   /* $scope.getDropdownvalue = function() {

         $http.get('booking/summary/stack').success(function(datas) {
            $scope.stackList = datas.stackList;     
        });

         $http.get('booking/summary/vessel?formCode='+$('#form_code_id').val()).success(function(data) {
             console.log("**************")
             console.log(data)
             $scope.vesselList = data.vesselList;   
         });
    };
    $scope.getDropdownvalue();
    $scope.$watch('BunkerRateData.vesselId', function(newValue, oldValue) {
        $scope.BunkerRateData.voyageNo = '';
       // $scope.bookingSummary.sectorId = '';
        $scope.voyageList = [];
        if(newValue != ''){
            $scope.onChangeVessel($scope.BunkerRateData.vesselId);
         
        }
    });
    $scope.getDropdownvalue();   
    */

    $scope.edit = function(obj) {
        console.log(obj)
        if (obj.approveStatus === 'Draft Approved') {
            
           // $location.url('/bunkerRate/editApprove?quotationId=' + obj.quotationId);
            $location.url('/bunkerRate/edit?quotationId=' + obj.quotationId);
          //  logger.logError("Can't Edit Approved Bunker Rate");
        } else if(obj.approveStatus === 'Not Approved')
            {
            
            $location.url('/bunkerRate/edit?quotationId=' + obj.quotationId);
           
            }
        }

    
    
 

    $scope.deleteRow = function(bunkerRate,index) {
            if (bunkerRate.confirmApproveStatus === "Approved") {
                logger.logError("Can't Delete Approved Bunker Rate");
            } else{
                ngDialog.openConfirm().then(function() {
                    var myURL = 'bunkerRate/delete';
                    $http({
                        method : 'post',
                        url : myURL,
                        data : bunkerRate.quotationId,
                    }).success(function(data) {
                        if (data) {
                            var tableData = $scope.rowCollection;
                            $scope.rowCollection.splice(index, 1);
                            logger.logSuccess("Deleted successfully");
                            $state.reload();
                        } else {
                            logger.logError("Error in deleting Bunker Rate!");
                        }
                    }).error(function(data) {
                        logger.logSuccess("Error in Delete!");
                    });
                });
            }
    }

    $scope.view = function(quoId) {
        $location.url('/bunkerRate/view?quotationId=' + quoId);
    }

    $scope.approve = function(purchaseOrder) {
        if (purchaseOrder.approveStatus === "Draft Approved" && purchaseOrder.confirmApproveStatus != "Approved") {
            $location.url('/bunkerRate/approveBunker?quotationId=' + purchaseOrder.quotationId);
        } else {
            logger.logError("Bunker Rate Already Approved");
        }
    }
    
    $scope.addDraftDetaills = function(purchaseOrder) {
            $location.url('/bunkerRate/approveBunker?quotationId=' + purchaseOrder.quotationId);
        
    }
    
    $scope.viewBunkerConfirmList = function(){
        $state.go('app.commercial.bunkerRate.confirm');
        
    }
    
    $scope.viewAllConfirmList = function(){
        $state.go('app.commercial.bunkerRate.allquotes');
        
    }
   

});

