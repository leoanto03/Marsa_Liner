'use strict';
app.controller('prepaidExpensesMappingCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state,validationService,toaster) {
    $scope.prepaidExpMap={
        expCode:'',
        preExpCode:''
}
    $scope.getListValue=function(){
        $http.get('app/preExpMap/getDropValue').success(function(datas){
            $scope.prepaidExpList=datas.preExpCodeList;
            $scope.expList=datas.expCodeList;
        });
    }
    $scope.getListValue();
    
    $scope.submit=function(prepaidExpMappingForm){
        if (new validationService().checkFormValidity($scope.prepaidExpMappingForm)) {
        /*$http.post('app/preExpMap/save',$scope.prepaidExpMap).success(function(datas){
            if(datas.success){
                $state.go('app.finance.controlscreen.prepaidExpenseAccounting');
                logger.logSuccess("Saved Successfully");   
            }
        });*/
        }else {
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.prepaidExpMappingForm.$validationSummary), 5500, 'trustedHtml');
        }
    }
    $scope.cancel=function(){
        $state.go('app.finance.controlscreen.prepaidExpenseAccounting');
    }
});
app.controller('prepaidExpensesMappingListCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state) {
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    
    $scope.getList=function(){
        $http.get('app/preExpMap/list').success(function(datas){
           $scope.rowCollection = datas.listValue;
        });
    }
    $scope.getList();
    $scope.add=function(){
        $state.go('app.finance.controlscreen.prepaidExpenseAccounting.add');
    }
});
