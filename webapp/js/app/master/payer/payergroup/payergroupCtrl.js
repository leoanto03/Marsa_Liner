'use strict';
app.controller('PayerGroupCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state,$window) {

    $scope.pageCounters = [14, 16, 17, 18, 150, 500, 1000 ];

    //Populate Grid
    $scope.getCustomerList = function() {
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.from = 0;
        $scope.to = 100;
        $scope.rowCollection = [];

        var url = 'app/payergroup/customerList';
        $http.get(url).success(function(data) {
            console.log("customerList*************************");
            console.log(data);
            if (data.success == true) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lcustomergroupBean);
            }
        });
    };

    $scope.getCustomerList();
  
   
   $scope.add = function() {
       $state.go('app.master.payer.payergroup-add');
   };
   
// Delete
   $scope.deleteRow = function(customergroupcode, index) {
       ngDialog.openConfirm().then(function() {
           var myURL = 'app/payergroup/delete';
           $http({
               url : myURL,
               data : customergroupcode,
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
                   logger.logSuccess("Payer Group Deleted Successfully");
               } else {
                   logger.logSuccess("Error in Delete Payer Group Master!");
               }
           }).error(function(data) {
               logger.logSuccess("Error in Delete Asset Master!");
           });
       });
   };
   
 
   //Edit
   $scope.editedRow = function(customergroupcode) { 
        $location.url('/payer/payergroupEdit?customergroupcode='+customergroupcode);
  }
   
  

   
});