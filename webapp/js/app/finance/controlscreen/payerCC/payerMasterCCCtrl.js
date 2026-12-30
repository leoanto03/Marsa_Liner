'use strict';
app.controller('payerMasterCCCtrl', function($scope, $rootScope, $http, $location, logger, ngDialog,
        utilsService,$state,sharedProperties,$window) {
   /* $scope.pageCounters = [ 10, 15, 20, 25, 50,75,100,125, 150];*/
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.showExcel = true;
    $scope.customerList = [];
    $scope.customerExcel =  [];
    $scope.itemsByPage = 150;
    $scope.isAgent = false;
    $scope.getList = function() {
        var url = 'app/payer/payerList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.customerList)) {
                console.log("full data")
                console.log(data)
                $scope.customerList = data.customerList;
                $scope.isAgent = data.agent;
                $scope.customerShortNameList = data.customerNames;
                $scope.customerExcel =   data.lPortMasterBeanExcel;
                sharedProperties.setObject($scope.emptyObject);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
 
    };

    $scope.getList();

    $http.post('app/dashboard/getUserObj').success(function(datas) { 
        $scope.userDetails=datas;
    }).error(function(datas) {
    });
    
    $scope.hideUploadIcon=true;
    $scope.hideEditIcon=true;
    $scope.add = function() {
        $state.go('app.finance.controlscreen.payer-add');
    };


$scope.deleteCustomer=function(customerCode,index){
    ngDialog.openConfirm().then(function() { 
    var url='app/payer/deleteCustomer?customerCode='+customerCode;
    $http.get(url).success(function(success){
        if(success){
            logger.logSuccess("Payer deleted successfully");
            $state.reload();
            /*$scope.customerList = $scope.customerList.filter(function(obj) {
                return obj.customerCode !== customerCode;
            });*/
        }else{
            logger.logError("Error Please Try Again");
        }
    }).error(function(data) {
        logger.logSuccess("Error in Delete!");
    });
    }, function(reason) {
        console.log('Modal promise rejected. Reason: ', reason);
    });
};

//Redirecting Page For Edit Functionality
$scope.editRow = function(objCustomerItem) {
    console.log(objCustomerItem);
    $location.url('/controlscreen/payerCreditControlUpdate/Edit?customerCode='+objCustomerItem.customerCode);
  };


$scope.viewRow = function(objCustomerItem) {
    console.log(objCustomerItem);
    $location.url('/controlscreen/payer/view?customerCode='+objCustomerItem.customerCode);
   // sharedProperties.setObject(objCustomerItem);
   // $scope.add();
};
//excel
//excel 
$scope.excelNew=function(){
    console.log("rowCollection");
    console.log($scope.excelBean);
          var objWholeData = {
             'lPortMasterBeanExcel'  :  $scope.customerExcel              
                            };  
                          $http.post("app/payer/generateExcel",objWholeData).success(function(response) {
                         $('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/PayerMaster.xlsx" download="PayerMaster.xlsx"></a>');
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


});

