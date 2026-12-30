'use strict';
app.controller('expenseviewctrl', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.hideUploadIcon=true;
    $scope.ExTypeData={
           exType:'',
           exDesc:'',
           exDescCode:'',
           exTypeName:'',
           id:'',
           text:''
    };
    $scope.add = function() {
        $state.go('app.finance.transaction.accountpayables.disbursementaccounting.addExpences');
    };
    
    $scope.edit = function(expObj) {
        $state.go('app.finance.transaction.accountpayables.disbursementaccounting.editExpences',{exDescCode:expObj.exDescCode,exDesc:expObj.exDesc,exTypeName:expObj.exTypeName});
    };
    
    $scope.deleteRow= function(expObj) {
        $http.post('app/disbursementaccounting/expensesDelete?exDescCode='+expObj.exDescCode).success(function(result) {
            if (result) {
                logger.logSuccess("Deleted successfully!");
            } else {
                logger.logError("Unable to Delete!");
            }
        }).error(function(result) {
            console.log("data" + result);
        });
    };
    
    $scope.getExpenseList=function(){
        $http.get('app/disbursementaccounting/expensesTypeList').success(function(datas){           
            console.log(datas);
            if (datas.success == true) {
                $scope.rowCollection = $scope.rowCollection.concat(datas.lExpensesList);
            }
         // $Scope.expensesTypeList= datas.lExpensesList;  
        }).error(function(){
        });
    };
    $scope.getExpenseList();
});
app.controller('addexpensesctrl', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {
    $scope.ExTypeData={
            exType:'',
            exDesc:'',
            exDescCode:'',
            exTypeName:'',
            id:'',
            text:''
     };
    $scope.isEdit=false;
    $scope.getExpensesType = function() {
        $http.get('app/disbursementaccounting/expensesType').success(function(datas) {
            $scope.expensesList  = datas.lExpensesList ;
        }).error(function(datas) {
        });
    };
    $scope.getExpensesType();
    
$scope.saveExpence= function() {
    $http.post('app/disbursementaccounting/expensesAdd',$scope.ExTypeData).success(function(result) {
        if (result) {
            logger.logSuccess("Saved successfully!");
            $state.go('app.finance.transaction.accountpayables.disbursementaccounting.ExpensesList');
        } else {
            logger.logError("Not Saved!");
        }
    }).error(function(result) {
        console.log("data" + result);
    });
};
$scope.goToDisbursementAcct = function() {
    $location.path("transaction/accountpayables/disbursementaccountingt/list");
};
$scope.cancel = function() {
    
    $location.path("transaction/accountpayables/disbursementaccountingt/ExpensesList");
};
});


app.controller('editexpensesctrl', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window,$stateParams) {
    $scope.ExTypeData={
            exType:'',
            exDesc:'',
            exDescCode:'',
            exTypeName:'',
            id:'',
            text:''
     };
    $scope.isEdit=true;
    $scope.ExTypeData.exDescCode=$stateParams.exDescCode;
    $scope.ExTypeData.exDesc=$stateParams.exDesc;
    $scope.ExTypeData.exTypeName=$stateParams.exTypeName;
    
$scope.editExpence= function() {
    $http.post('app/disbursementaccounting/expensesEdit',$scope.ExTypeData).success(function(result) {
        if (result) {
            logger.logSuccess("Updated successfully!");
            $state.go('app.finance.transaction.accountpayables.disbursementaccounting.ExpensesList');
        } else {
            logger.logError("Not Update!");
        }
    }).error(function(result) {
        console.log("data" + result);
    });
};



$scope.goToDisbursementAcct = function() {
    $location.path("transaction/accountpayables/disbursementaccountingt/list");
};
$scope.cancel = function() {
    
    $location.path("transaction/accountpayables/disbursementaccountingt/ExpensesList");
};


});
