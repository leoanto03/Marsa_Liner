'use strict';
app.controller('customerAddCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService,sharedProperties) {

    $scope.locationList = [];
    $scope.supplierList = [];
    $scope.accountheadList = [];

    $scope.CustomerMasterData = {
        location : '',
        companycode : '',
        vendorcode:'',
        vendorname:'',
        acctheadcode:'',
        acctheadname:'',
        description:'',
        depreciation:'',
        assetcode:'',
        assetname:'',
        purchasedate:'',
        suppliername:'',
        depreciationtype:''
    };

    //Cancel
    $scope.cancel = function() {
        $location.path("/controlscreen/asset");
    };


    //Save
    $scope.save=function(CustomerMasterForm,CustomerMasterData,edit){
       var tableEnteredData = CustomerMasterData;
       $http.post('app/assetmaster/add', tableEnteredData).success(function(result) {
           if (result == false) {
               logger.logError("Company Name Already Exist");
    
           } else {
               logger.logSuccess("Company added successfully");
               $location.path('/controlscreen/asset');
           }
    
       })
    };


    //Reset on add mode
    $scope.reset = function() {
        $scope.CustomerMasterData=[];
     };

    /* Fetching Drop Down */

    $scope.getDropdownvalue = function() {
        $http.get('app/assetmaster/getlocation').success(function(datas) {
               $scope.locationList = datas;
           }).error(function(data) {
        });

     $http.get('app/assetmaster/getsupplier').success(function(datas) {
           $scope.supplierList = datas;
        }).error(function(data) {
        });

     $http.get('app/assetmaster/getaccounthead').success(function(datas) {
        $scope.accountheadList = datas;
         }).error(function(data) {
    
      });
    }
    $scope.getDropdownvalue();

});