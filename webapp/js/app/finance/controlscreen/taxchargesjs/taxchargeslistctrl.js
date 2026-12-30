'use strict';

app.controller('taxchargelistctrl', function($scope, $rootScope, $http,
        $location, logger, utilsService, ngDialog, $state, sharedProperties,
        $window, $stateParams) {
     $scope.offsetCount = 0;
     $scope.limitCount = 1000;
     $scope.rowCollection = [];
     $scope.displayedCollection = [];
     $scope.itemsByPage = 150;
     $scope.isUpload = true;
     $scope.isDelete = true;

     $scope.manageTax = {
         taxId : '',
         taxTypeId : '',
         taxMethodId : '',
         taxCode : '',
         taxName : '',
         taxMethod : '',
         taxMethodAmount : '',
         taxType : '',
         taxAccount : '',
         isactive : false

     };

     // Get tax list
     $scope.getList = function() {
         $http.get("/hospital/accounts/manageTax/list").success(function(response) {
             console.log(response.taxList);
             
             
             
             $scope.rowCollection = response.taxList;
         });
     };
     $scope.getList();
     
     


     // Add functionality
     $scope.add = function() {
         $state.go("app.finance.controlscreen.taxcharges.taxchargesAdd");
     };
     
     
     $scope.view = function(distanceNo){
         $location.url('/controlscreen/taxcharges/controlscreen/taxchargesView?taxId='+distanceNo);
     }

     // Delete functionality
     $scope.deleteRow = function(collection) {
         ngDialog.openConfirm().then(function() {
             $http.post("/hospital/accounts/manageTax/delete", collection.taxId).success(function(response) {
                 if (response.success == true) {
                     logger.logSuccess("Deleted Successfully!");
                     $scope.getList();
                 } else
                     logger.logError("You can't delete this record,Deletion Failed");
             }).error(function(result) {
                 logger.logError("Error Please Try Again");
             });
         });
     };

     // Edit functionality
     $scope.editRow = function(taxId) {
         $location.url('/controlscreen/taxcharges/controlscreen/taxcharges/taxchargesAdd?taxId=' + taxId);
     };

 });



