'use strict';
app.controller('surchargeListCtrl', function($state, $scope, $rootScope,$window, $http, $location, logger, $log, ngDialog, $modal, utilsService,sharedProperties) {

        $scope.dataLoopCount = 0;
        $scope.offsetCount = 0;
        $scope.limitCount = 1000;
        $scope.updatedData = [];
        $scope.rowCollection = [];
        $scope.displayedCollection = [];
        $scope.itemsByPage = 150;
       
        $scope.hideUploadIcon=true;
        
        
        $scope.surchargeData = {
        		surchargeCode : '',
        		  surchargeName : '',
        		  accountHeadCode : '',
        		  accountHeadName : '',
        		  description : '',
        		  isActive : '',
        		  isDefault : '',
        		  surDeclrn : '',
        		  locChargeIdfn : '',
        		  rowId : ''
        		
        		
        }
        
        
        
        $scope.add = function(){
   		 $state.go('app.master.general.surcharge-add');
   	 };
       


        $scope.getTranslationListUtil = function(limit, offset) {
            var url = 'app/surcharge/list?limit=' + limit + '&offset=' + offset;
            $http.get(url).success(function(data) {
                if (data.success == true) {
                    $scope.pushTranslationListUtil(data);
                    console.log(data);
                    $scope.dataLoopCount++;
                } else {
                    if ($scope.dataLoopCount == 0) {
                        $scope.showEmptyLabel = true;
                    }
                    logger.logError("Error Please Try Again");
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        };

        $scope.pushTranslationListUtil = function(data) {
            if (utilsService.isUndefinedOrNull(data.lSurChargeBean)) {
                
                if ($scope.dataLoopCount == 0) {
                    $scope.showEmptyLabel = true;
                }
            } else {
                $scope.rowCollection = $scope.rowCollection.concat(data.lSurChargeBean);

            }
        };

      

        $scope.getTranslationList = function() {
            $scope.dataLoopCount = 0;
            $scope.showEmptyLabel = false;
            $scope.offsetCount = 0;
            $scope.limitCount = 1000;
            $scope.rowCollection = [];
            $scope.getTranslationListUtil($scope.limitCount, $scope.offsetCount);
        };

        $scope.getTranslationList();
       
        /** ********Add,Edit and Delete******** */

        // remove to the real data holder
        $scope.deleteRow = function(surchargeCode, index) {
        

            ngDialog.openConfirm().then(function() {
                var myURL = 'app/surcharge/delete';
                $http({
                    url : myURL,
                    data : surchargeCode,
                    method : 'post',
                    dataType : 'json',
                    headers : {
                        'Accept' : 'application/json',
                        'Content-Type' : 'application/json'
                    }
                }).success(function(data) {
                    if (data == true) {
                        var tableData = $scope.rowCollection;
                        $scope.rowCollection.splice(index, 1);
                        logger.logSuccess("Deleted Successfully");
                    } else
                        logger.logError("Error in Delete Surcharge Master!");
                }).error(function(data) {
                    logger.logSuccess("Error in Delete Surcharge Master!");
                });
            }, function(reason) {
                console.log('Modal promise rejected. Reason: ', reason);
            });

        
        
        
        
        };

       
    

        
     // Redirecting Page For Edit Functionality
        $scope.editRow = function(surchargeCode){
            $location.url('/general/surcharge/edit?surchargeCode='+surchargeCode);
        };
     
        
        //Navigating to View Form
        $scope.view = function(surchargeCode){
            $location.url('/general/surcharge/view?surchargeCode='+surchargeCode);
        };

   

});

