'use strict';
app.controller('customerMasterCtrl', function($scope, $rootScope, $http, $location, logger, ngDialog,
        utilsService,$state,sharedProperties,$window) {
    
    $scope.showExcel = true;
   /* $scope.pageCounters = [ 10, 15, 20, 25, 50,75,100,125, 150];*/
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.customerList = [];
    $scope.isAgent = false;
    $scope.itemsByPage = 150;
    $scope.getList = function() {
        var url = 'app/customer/customerList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.customerList)) {
                console.log("list")
                console.log(data)
                $scope.customerList = data.customerList;
                $scope.isAgent = data.agent;
                $scope.customerShortNameList = data.customerNames;
                sharedProperties.setObject($scope.emptyObject);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };

    $scope.getList();
    
    $scope.userId = '';
    $http.post('app/dashboard/getUserObj').success(function(datas) { 
        $scope.userDetails=datas;
        $scope.userId = datas.userId;
    }).error(function(datas) {
    });
    
    $scope.excel=function(){
                              $http.post("app/customer/generateExcel").success(function(response) {
                                 
                      
                                  
                                      $('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/CustomerMaster.xlsx" download="CustomerMaster.xlsx"></a>');
                                      $("#tbExcelExport").bind('click', function() {
                                      });
                                      $('#tbExcelExport').simulateClick('click');
                      
                               }).error(function(result) {
                                   logger.logError("Error Please Try Again");
                               });
                                             $.fn.simulateClick = function() {   return this.each(function() {
                                           if ('createEvent' in document) {
                                               var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
                                               evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
                                                this.dispatchEvent(evt);
                                            } else {
                                               this.click(); // IE
                                           }
                                       });
                                   }

                              
              
          }
          


    $scope.add = function() {
        $state.go('app.finance.controlscreen.customer-add');
    };


$scope.deleteCustomer=function(customerCode,index){
    ngDialog.openConfirm().then(function() { 
    var url='app/customer/deleteCustomer?customerCode='+customerCode;
    $http.get(url).success(function(success){
        if(success){
            logger.logSuccess("Customer deleted successfully");
            $scope.customerList.splice(index,1);
        }else{
            logger.logError("Error Please Try Again");
        }
    }).error(function(data) {
        logger.logSuccess("Error in Delete!");
    });
    }, function(reason) {
        console.log('Modal promise rejected. Reason: ', reason);
    });


/*    if (deleteUser) {
      $window.alert('Going to delete the user');
    }*/
/*    ngDialog.openConfirm().then(function() {
    var url='app/customer/deleteCustomer?customerCode='+customerCode;
    $http.get(url).success(function(success){
        if(success){
            logger.logSuccess("Customer deleted successfully");
            $scope.customerList.splice(index,1);
        }else{
            logger.logError("Error Please Try Again");
        }
    }).error(function(data) {
        logger.logSuccess("Error in Delete!");
    });
    });*/

};

//Redirecting Page For Edit Functionality
$scope.editRow = function(objCustomerItem) {
    console.log(objCustomerItem);
    $location.url('/controlscreen/customer/add?customerCode='+objCustomerItem.customerCode);
   // sharedProperties.setObject(objCustomerItem);
   // $scope.add();
};
$scope.viewRow = function(objCustomerItem) {
    console.log(objCustomerItem);
    $location.url('/controlscreen/customer/view?customerCode='+objCustomerItem.customerCode);
   // sharedProperties.setObject(objCustomerItem);
   // $scope.add();
};



});

