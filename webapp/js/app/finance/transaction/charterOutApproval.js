'use strict';
app.controller('charterOutApprovalCtrl', function($scope, $rootScope, $controller,$http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state) {
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.companyList=[];
    $scope.mReconObj={companyCode:''};
    
    $scope.getListDetail=function(){
        $http.get('app/charteroutapproval/getListOfGL?companyCode='+$scope.mReconObj.companyCode).success(function(datas){
            $scope.rowCollection = datas.companyReconciliationList;
            $scope.companyList=datas.companyList;
         });
    }
    
    $scope.getListDetail();
    
    $scope.jvPost=function(obj){
        $location.url('transaction/journalvoucher/add?ledgerNo='+obj.ledgerNo)
    }
   
});

