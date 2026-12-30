'use strict';
app.controller('creditgroupListCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state) {
   // $scope.pageCounters = [14, 16, 17, 18, 150, 500, 1000 ];

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.initial = {}; 
    $scope.isAdd = true; 
 //alert("Hi")
 $scope.add = function() {
     $state.go('app.finance.controlscreen.creditgroup.add');
 };
 $scope.getList=function(){
     $scope.dataLoopCount = 0;
     $scope.showEmptyLabel = false;
     $scope.from = 0;
     $scope.to = 100;
     $scope.rowCollection = [];
     var url = 'finance/creditgrp/list?limit=' + $scope.from + '&offset=' + $scope.to;
     $http.get(url).success(function(data) {
         console.log(data);
         if (data.success == true) {
             console.log(data.listBean)
             $scope.rowCollection = $scope.rowCollection.concat(data.listBean);
         }
     });
 }
 $scope.getList();
 $scope.editRow=function(groupId){
   
     $state.go('app.finance.controlscreen.creditgroup.edit',{groupId:groupId});
 }
 
 $scope.deleteRow=function(groupId){
     ngDialog.openConfirm().then(function() {
         var url = 'finance/creditgrp/delete?groupId=' + groupId;
         $http.get(url).success(function(result){
             if (result ==  true) {
                 logger.logSuccess("Deleted successfully");
                 $state.reload();
            } else {
                 logger.logError("Not Deleted ");
             }
         }).error(function(result) {
             logger.logError("Error Please Try Again");
         });
         
     })
 }
});

