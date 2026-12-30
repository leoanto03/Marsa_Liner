'use strict';
app.controller('cashandBankAddCtrl', function($scope, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties,toaster,validationService) {

    var maybeObject = {};
    maybeObject = sharedProperties.getObject();
    $scope.bankList = [];
    $scope.cashandBankDataClear = {};
    $scope.cashandBankData = {
        bankCode : '',
        bankName : '',
        branchName : '',
        address : '',
        accountNumber : '',
        chequeNumber : '',
        accountheadCode : '',
    };
    
    $scope.submitted = false;
    $scope.cashandValidateBankData = {
        isEdit : false,
        bankCodeEdit : false
    };

    $scope.cashandBankDataClear = angular.copy($scope.cashandBankData);

    $scope.cancelCashandBank = function() {
        $scope.cashandBankData = angular.copy($scope.cashandBankDataClear);
        $state.go('app.master.financeControl.cashandBank');

    }
    
    $scope.reset=function(){
        $scope.cashandBankData=[];
        $scope.getDropDownValue();
    }

    $scope.getDropDownValue = function() {
        $http.get('app/cashAndBank/getAccountheadList').success(function(data) {
            $scope.accountHeadList = data;
            $scope.FetchingValues(sharedProperties.getObject());

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
        $http.get('app/cashAndBank/list').success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.listcashAndBankBean)) {
                $scope.bankList = data.listcashAndBankBean;
                console.log($scope.bankList);
           } else {
               $scope.bankList = [];
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            $scope.bankList = [];
            logger.logError("Error Please Try Again");
        });
        
    }
    $scope.getDropDownValue();
    
    /**
     *  Auto suggestion text box for Bank Name 
     */
    $scope.fetchSelectedBankName = function($model,cashandBankData){
        if($scope.bankList.length>0){
            angular.forEach($scope.bankList, function(key,index){
                debugger;
                if ($model === key.bankName){
                    cashandBankData.bankName = key.bankName;    
                }else{
                    cashandBankData.bankName=$model;
                }  
            })
              
            
        }else{
            cashandBankData.bankName=$model;
        }
        return cashandBankData.bankName;
      }
    

    /**
     * check Duplicate Name
     */
    $scope.checkUniqueName = function(bankName){
        var screenName= 'cashAndBankMaster', fieldName='bankName', isExists=false;
        $.ajax({
            type : "GET",
            url : 'app/commonUtility/checkUniqueNameExists?codeAndName='+bankName+'&formfield='+fieldName+'&screenName='+screenName,
            data : "",
            async: false,
            contentType: false,
            processData: false,
            success : function(response) {
                if(response)
                    isExists=true;
                else
                    isExists=false;
            }           
        });       
        return isExists;
    }
    
    var s1;
    $scope.save = function(cashandbankForm, cashandBankData) {
        $scope.submitted = true;
        if (new validationService().checkFormValidity($scope.cashandbankForm)) {
            var bankNameExists = $scope.checkUniqueName(cashandBankData.bankName);
            if(bankNameExists){
                toaster.pop('error', "Bank Name Already Exists..!");
            }else{
                $http.post('app/cashAndBank/add', cashandBankData).success(function(result) {
                    console.log("result" + result);
                    if (result) {
                        logger.logSuccess("Cash And Bank Saved successfully!");
                        $state.go('app.master.financeControl.cashandBank');
                    } else {
                        logger.logError("Cash And Bank Not Saved!");
                    }
                }).error(function(data) {
                    logger.logError("Error Not Saved!");
                });
            }
         }
         else {
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.cashandbankForm.$validationSummary), 5000, 'trustedHtml');
        }
    };
             
    $scope.update = function(cashandbankForm, cashandBankData) {            
            if (new validationService().checkFormValidity($scope.cashandbankForm)) {
                $http.post('app/cashAndBank/update', cashandBankData).success(function(result) {
                    if (result) {
                        logger.logSuccess("CashandBank Updated successfully!");
                        $state.go('app.master.financeControl.cashandBank');
                    } else {
                        logger.logError("Cash And Bank Not Updated!");
                    }
                }).error(function(data) {
                    logger.logError("Error Not Updated!");
                });        
            }else{                
                toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.cashandbankForm.$validationSummary), 5000, 'trustedHtml');
            }            
   };

    $scope.FetchingValues = function(data) {
        if (data.$$hashKey == undefined) {
            $scope.cashandBankData = angular.copy($scope.cashandBankDataClear);
            $scope.cashandValidateBankData.isEdit = false;
            $scope.cashandValidateBankData.bankCodeEdit = false;
        } else {
            $scope.cashandBankData.bankCode = data.bankCode;
            $scope.cashandBankData.bankName = data.bankName;
            $scope.cashandBankData.branchName = data.branchName;
            $scope.cashandBankData.address = data.address;
            $scope.cashandBankData.accountNumber = data.accountNumber;
            $scope.cashandBankData.chequeNumber = data.chequeNumber;
            $scope.cashandBankData.accountheadCode = data.accountheadCode;
            $scope.cashandValidateBankData.isEdit = true;
            $scope.cashandValidateBankData.bankCodeEdit = true;
        }

    }

})