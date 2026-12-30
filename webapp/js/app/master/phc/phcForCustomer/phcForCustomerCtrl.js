/**
 * list page
 */
app.controller('phcForCustomerListCtrl', function($scope, $controller,$window, $rootScope, $location, $http, logger, $log, 
        ngDialog, $modal, utilsService,$state) {

    $scope.dataLoopCount = 0;
    $scope.from = 0;
    $scope.to = 100;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.isDelete=true;
    $scope.isUpload=true;
    
    $scope.customerList = [];
    $scope.payerList = [];
    
    $scope.phcForCustomer = {
            customerCode : '',
            customerName : '',
            payerList : [],
            payerCode : '',
            payerName : '',
            shortName : ''
    }
    
    $scope.getList = function() {
        var url = 'app/phcForCustomer/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            $scope.rowCollection = data.customerPayerList;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
        $http.get('app/phcForCustomer/getCustomerList').success(function(datas) {
            $scope.customerList = datas.customerList;
            }).error(function(datas) {
        });
        
        $http.get('app/phcForCustomer/getPayerList').success(function(datas) {
            $scope.payerList = datas.payerList;
        }).error(function(datas) {
        });
    };
    $scope.getList();

    $scope.add = function(){
        $state.go('app.master.phc.phcForCustomerAdd');
    };
  
    $scope.deleteRow = function(customerCode,payerCode) {
        angular.forEach($scope.customerList, function(val, index) {
            if (customerCode === $scope.customerList[index].id) {
                $scope.phcForCustomer.customerName = customerCode +"-"+ $scope.customerList[index].shortName;
            }
        });
        angular.forEach($scope.payerList, function (val, index) {
            if(payerCode === $scope.payerList[index].id){
                $scope.phcForCustomer.payerName = payerCode +"-"+ $scope.payerList[index].shortName;
            }
        });
        $scope.phcForCustomer.customerCode = customerCode;
        $scope.phcForCustomer.payerCode = payerCode;
        ngDialog.openConfirm().then(function() {
            $http.post('app/phcForCustomer/delete', $scope.phcForCustomer).success(function(data) {
            }).success(function(data) {
                if (data == true) {
                    logger.logSuccess("deleted successfully");
                    $scope.getList();
                } else {
                    logger.logError("Error in deleting!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete!");
            });
        });

    };
    
});

app.controller('phcForCustomerAddCtrl', function($scope,$controller,$window,$filter, $rootScope, $location, $http, logger, $log, ngDialog, $modal, 
        utilsService,sharedProperties,$state,$injector,$timeout,$stateParams,validationService,toaster) {
        
    var temp = angular.copy($scope.phcForCustomer);
    
    $scope.edit = false;
    
    $scope.getDropdownData= function(){
        $http.get('app/phcForCustomer/getCustomerList').success(function(datas) {
            $scope.customerList = datas.customerList;
            }).error(function(datas) {
        });
        
        $http.get('app/phcForCustomer/getPayerList').success(function(datas) {
            $scope.payerList = datas.payerList;
                $timeout(function() { // You might need this timeout to be sure its run after DOM render.
                    $("#txtPayerCode").multiselect({
                        maxHeight: 200,
                        includeSelectAllOption: true,
                        selectAllText: 'Select All',
                        enableFiltering: true,
                        enableCaseInsensitiveFiltering: true,
                        filterPlaceholder: 'Search',
                        onChange: function(element, checked) {
                          
                        }
                    });
                    $("#txtPayerCode").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
                   
                }, 2, false);
             }).error(function(datas) {
        });
        
    }
    $scope.getDropdownData();
    
    $scope.$watch('phcForCustomer.customerCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            angular.forEach($scope.customerList, function(val, index) {
                if (val.id === $scope.phcForCustomer.customerCode) {
                    $scope.phcForCustomer.shortName = $scope.customerList[index].shortName;
                }
            });
            $http.post('app/phcForCustomer/getPayerForCustomer', newValue).success(function(datas) {
                $scope.payerList = datas.payerList;
                $timeout(function() { // You might need this timeout to be sure its run after DOM render.
                    $("#txtPayerCode").multiselect('destroy')
                    $("#txtPayerCode").multiselect({
                        maxHeight: 200,
                        includeSelectAllOption: true,
                        selectAllText: 'Select All',
                        enableFiltering: true,
                        enableCaseInsensitiveFiltering: true,
                        filterPlaceholder: 'Search',
                        onChange: function(element, checked) {
                          var payerCodes = "";
                          if($scope.phcForCustomer.payerList.length>0){
                              angular.forEach($scope.payerList, function (item, index) {
                                  angular.forEach($scope.phcForCustomer.payerList, function (item1, key) {
                                      if($scope.payerList[index].id === item1){
                                          if(payerCodes == ""){
                                              payerCodes = item1;
                                              payerCodes += "-" + $scope.payerList[index].shortName;
                                          }else{
                                              payerCodes += ","+ item1;
                                              payerCodes += "-" + $scope.payerList[index].shortName;
                                          }   
                                      }
                                  });
                              });
                              $scope.phcForCustomer.payerCode = payerCodes;
                          }else{
                          }
                        }
                    });
                    $("#txtPayerCode").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
                   
                }, 2, false);
             }).error(function(datas) {
        });
        }
    });
    
    $scope.getPayerId=function(payer){
        return payer.id;
    }
    
    $scope.save= function(phcForCustomerForm,phcForCustomer){
        if (new validationService().checkFormValidity($scope.phcForCustomerForm)) {
            if($scope.phcForCustomer.payerList.length>0){
                $http.post('app/phcForCustomer/save', $scope.phcForCustomer).success(function(result) {
                    if (result.success == false) {
                        logger.logError("Unable to save");
                    } else {
                        $state.go('app.master.phc.phcForCustomer');
                        logger.logSuccess("Saved successfully");
                    }
                });
            }else
                logger.logError("Payer Field is Required");
        }else {
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.phcForCustomerForm.$validationSummary), 5000, 'trustedHtml');
        }
    }
      
    $scope.cancel = function(){
        $state.go('app.master.phc.phcForCustomer');
    };
});    

