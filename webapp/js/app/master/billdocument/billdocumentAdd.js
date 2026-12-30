'use strict';
app.controller('billAddCtrl', function($scope, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window,
        validationService,toaster) {
    
    $scope.locationList = [];
    $scope.mloList = [];
    
    $scope.billData = {
        feeId : '',
        location : '',
        mloName : '',
        billamount : '',
        documentamount : '',
        billfees : 'N',
        documentfees : 'N'
    };
    $scope.billValidateData = {
        isEdit : false,
        feeIdEdit : false
    };
  
    /**
     * Validation
     */
    $scope.validate = function(billAddForm,billData,billValidateData) {
        if (new validationService().checkFormValidity($scope.billAddForm)) {
            if (billData.isEdit == false) {
                    $scope.save($scope.billAddForm, billData);    
            }else{
                $scope.update($scope.billAddForm, billData);  
            }                     
        } else {
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.billAddForm.$validationSummary), 5500, 'trustedHtml');
        }
    };
    /**
     * Drop Down Functionality
     */
    $scope.getDropdownValue = function(){
        $http.get('app/billdocument/getLocationName').success(function(datas) {
            $scope.locationList = datas.locationList;
            $scope.billData.location = 'C0003';
        }).error(function(data) {
        });
        $http.get('app/billdocument/getMLO').success(function(datas) {       
           $scope.mloList = datas.mloList;
        }).error(function(data) {
        });    
    }
    $scope.getDropdownValue();

    /**
     *  Edit Functionality
     */

    $scope.isEdit = false;
    var feeId = $location.search().feeId;

    if (feeId == undefined) {
        var location = $scope.billData.location;
        var mloName = $scope.billData.mloName;
        var billfees = $scope.billData.billfees;
        var billamount = $scope.billData.billamount;
        var documentfees = $scope.billData.documentfees;
        var documentamount = $scope.billData.documentamount;
        $scope.billData.isEdit = false;
    } else {
        $http.post('app/billdocument/edit', feeId).success(function(result) {
            if (result.isEdit == false) {
                logger.logError("Please Try Again");
            } else {
                $scope.billData.isEdit = true;
                console.log("result::::::::::::::::::::::");
                console.log(result);
                //$scope.billData = result;
                $scope.billData.feeId = result.feeId;
                $scope.billData.location = result.location;
                $scope.billData.mloName = result.mloName;
                $scope.billData.billfees = result.billfees;
                $scope.billData.billamount = result.billamount;
                $scope.billData.documentfees = result.documentfees;
                $scope.billData.documentamount = result.documentamount;

                
            }
        }).error(function(data) {
            console.log("data" + data);
        });
    }

    /**
     * save functionality
     */
    $scope.save = function(billAddForm, billData) {
         $http.post('app/billdocument/add', $scope.billData).success(function(result) {
            if (result == "false") {
                logger.logError("save not added");
            } else {
                logger.logSuccess("Bill added successfully");
                $location.path('/phc/bill');
            }
        }).error(function(data) {
            console.log("data" + data);
        });
    };
    
    $scope.update = function(billAddForm, billData) {
        $http.post('app/billdocument/update', $scope.billData).success(function(result) {
           if (result == "false") {
               logger.logError("Error in Update");
           } else {
               logger.logSuccess("Bill updated successfully");
               $location.path('/phc/bill');
           }
       }).error(function(data) {
           console.log("data" + data);
       });
   };
    
    $scope.cancel = function() {
        $location.path("phc/bill");
    };
});