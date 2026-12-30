app.controller('assetAddCtrl', function($scope, $state, $http, $filter, ngDialog, logger, 
        $injector, $location,validationService, 
    sharedProperties, $controller, toaster, $rootScope) {
    
    $scope.accountHeadList=[];
    $scope.companyList = [];
    $scope.supplierList = [];
    $scope.purchaseTypeList =[];
    $scope.rowCollectionAppreciation = [];
    $scope.rowCollectionAppreciate = [];
    $scope.isEdit = false;
    $scope.assetMasterData = {
            assetNo : '',
            categoryNo : '',
            noOfSimilarAsset : '',
            companyId : '',
            accountHeadCode: '',
            description : '',
            quantity :'',
            capitalisationDate:'',
            supplierCode:'',
            purchaseType:'',
            partyInvoiceNo:'',
            partyInvoiceDate:'',
            currencyCode:'',
            exchangeRate:'',
            totalBCAmount:'',
            totalTCAmount:'',
            assetUsefulPeriod:'',
            depStartDate:'',
            depEndDate:''
    };
    
    $scope.getTodayDate= function(){
        var today = new Date();
        var dd = today.getDate();
        var mm = today.getMonth() + 1;

        var yyyy = today.getFullYear();
        if (dd < 10) {
            dd = '0' + dd
        }
        if (mm < 10) {
            mm = '0' + mm
        }
        var today = dd + '/' + mm + '/' + yyyy;
        $scope.assetMasterData.capitalisationDate = today;    
    }
    $scope.getTodayDate();
    
    
    $scope.getpurchaseTypeList = function() {
        var data = {};
        data["id"] = "New Purchase";
        data["text"] = "New Purchase";
        $scope.purchaseTypeList.push(data);
        data = {};
        data["id"] = "Used Purchase";
        data["text"] = "Used Purchase";
        $scope.purchaseTypeList.push(data);

    }
   $scope.getpurchaseTypeList();
   
   $scope.generateAssetNo = function() {
       $http.get('app/assetmaster/getAssetNo').success(function(data) {
           debugger;
           $scope.assetMasterData.assetNo = data.assetNo;
           }).error(function(datas) {
       });
   }
   
   $scope.generateAssetNo();
   
   $scope.getDropdownvalue = function() {
        
        $http.get('app/exchangerate/getCurrencyList').success(function(datas) {
            $scope.currencyList =datas.currencyList;
        });
        
        $http.get('app/purchaseinvoice/getAccountList').success(function(datas) {
            $scope.accountHeadList = datas;
            }).error(function(datas) {
        });
        
        $http.get('app/purchaseinvoice/getSupplierList').success(function(datas) {
            $scope.supplierList = datas;
            }).error(function(datas) {
        });
        
        $http.get('app/commonUtility/getCompanyList').success(function(datas) {
            $scope.companyList = datas;
            }).error(function(datas) {
        });
        
        $http.get('app/assetmaster/getAssetCategory').success(function(datas) {
            $scope.categoryList = datas.lAssetMasterBean;
            }).error(function(datas) {
        });
    };
           
    $scope.getDropdownvalue();
    
    
    $scope.$watch('assetMasterData.categoryNo', function(newValue, oldValue) {
        
        if (newValue != '' && newValue != undefined) {
            $http.get('app/assetCategory/depreciationlist?assetCategoryId='+newValue).success(function(data) {
                
                $scope.rowCollectionAppreciation = data.depreciationList;
            }).error(function(data) {
            });
            
        }else{
            var i=0;
            $http.get('app/assetCategory/depreciationlist?assetCategoryId='+i).success(function(data) {
                
                $scope.rowCollectionAppreciation = data.depreciationList;
            }).error(function(data) {
            });
        }
    });
    
  $scope.$watch('assetMasterData.categoryNo', function(newValue, oldValue) {
        
        if (newValue != '' && newValue != undefined) {
            var assetCategoryId = newValue;
            $http.get('asset/valuation/getvaluationList?assetCategoryId='+assetCategoryId).success(function(data) {
                
                $scope.rowCollectionAppreciate = data.getvaluationList;
            }).error(function(data) {
            });
            
        }else{
            var assetCategoryId=0;
            $http.get('asset/valuation/getvaluationList?assetCategoryId='+ assetCategoryId).success(function(data) {
                
                $scope.rowCollectionAppreciate = data.getvaluationList;
            }).error(function(data) {
            });
        }
    });
    
    
    $scope.cancel = function(){
        $state.go("app.finance.asset.asset.list");
    }
    $scope.isEdit = false;
    
    $scope.$watch('assetMasterData.currencyCode', function(newValue, oldValue) {
        debugger;
        if (newValue != '' && newValue != undefined) {
            // get exchange rate for currency
            $http.get('app/commonUtility/getExchangeRate?currencyCode='+newValue).success(function(data) {
                debugger;
                $scope.assetMasterData.exchangeRate=data;
            }).error(function(data) {
            });
            
        }
    });
    
    $scope.calculateBCAmount= function(tcAmount){
        $scope.assetMasterData.totalBCAmount =  Math.floor(((isNaN(parseFloat(tcAmount, 10))?0:tcAmount) / parseFloat($scope.assetMasterData.exchangeRate))*100)/100;
        
    }

    $scope.calculateEXrate= function(bcAmount){
        $scope.assetMasterData.exchangeRate = ($scope.assetMasterData.totalTCAmount/((isNaN(parseFloat(bcAmount, 10))?0:bcAmount))).toFixed(2);
    }
    
    $scope.submit = function(assetForm,assetMasterData) {
        if (new validationService().checkFormValidity($scope.assetForm)) {
            $scope.save();
        } else {
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.assetForm.$validationSummary), 5000, 'trustedHtml');
        }
    };
    
    $scope.save = function(){
        debugger;
        console.log($scope.assetMasterData);
        $http.post('app/assetmaster/saveAssetMaster', $scope.assetMasterData).success(function(result) {
            if (result == false) {
                logger.logError("Unable to add Asset Details");
            } else {
                $state.go("app.finance.asset.asset.list");
                logger.logSuccess("Asset Details added successfully");
            }
        })
    };
    
/*    //update
    $scope.updateBtn = function(assetForm,assetMasterData) {
        if (new validationService().checkFormValidity($scope.assetForm)) {
            $scope.update();
        } else {
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.assetForm.$validationSummary), 5000, 'trustedHtml');
        }
    };
    
    $scope.update = function(){
        debugger;
        console.log($scope.assetMasterData);
        $http.post('app/assetmaster/UpdateAssetMaster', $scope.assetMasterData).success(function(result) {
            if (result == false) {
                logger.logError("Unable to add Asset Details");
            } else {
                $state.go("app.finance.asset.asset.list");
                logger.logSuccess("Asset Details added successfully");
            }
        })
    };
    
    
    var assetId = $location.search().assetId;

    $http.post('app/assetmaster/editAssetMaster', assetId).success(function(result) {
        if (result) {
            $scope.assetMasterData=result;
            $scope.isEdit = true;

            $('#confDate').show();
            $('#leaveDate').show();

        }
    }).error(function(data) {
        console.log("data" + data);
    });*/
    
});





app.controller('assetEditCtrl', function($scope, $state, $http, $filter, ngDialog, logger, 
        $injector, $location,validationService, 
    sharedProperties, $controller, toaster, $rootScope) {
    
    $scope.accountHeadList=[];
    $scope.companyList = [];
    $scope.supplierList = [];
    $scope.purchaseTypeList =[];
    $scope.rowCollectionAppreciation = [];
    $scope.rowCollectionAppreciate = [];
    $scope.assetMasterData = {
            assetNo : '',
            categoryNo : '',
            noOfSimilarAsset : '',
            companyId : '',
            accountHeadCode: '',
            description : '',
            quantity :'',
            capitalisationDate:'',
            supplierCode:'',
            purchaseType:'',
            partyInvoiceNo:'',
            partyInvoiceDate:'',
            currencyCode:'',
            exchangeRate:'',
            totalBCAmount:'',
            totalTCAmount:'',
            assetUsefulPeriod:'',
            depStartDate:'',
            depEndDate:''
    };
    
    $scope.getTodayDate= function(){
        var today = new Date();
        var dd = today.getDate();
        var mm = today.getMonth() + 1;

        var yyyy = today.getFullYear();
        if (dd < 10) {
            dd = '0' + dd
        }
        if (mm < 10) {
            mm = '0' + mm
        }
        var today = dd + '/' + mm + '/' + yyyy;
        $scope.assetMasterData.capitalisationDate = today;    
    }
    $scope.getTodayDate();
    
    
    $scope.getpurchaseTypeList = function() {
        var data = {};
        data["id"] = "New Purchase";
        data["text"] = "New Purchase";
        $scope.purchaseTypeList.push(data);
        data = {};
        data["id"] = "Used Purchase";
        data["text"] = "Used Purchase";
        $scope.purchaseTypeList.push(data);

    }
   $scope.getpurchaseTypeList();
   
   $scope.generateAssetNo = function() {
       $http.get('app/assetmaster/getAssetNo').success(function(data) {
           debugger;
           $scope.assetMasterData.assetNo = data.assetNo;
           }).error(function(datas) {
       });
   }
   
   $scope.generateAssetNo();
   
   $scope.getDropdownvalue = function() {
        
        $http.get('app/exchangerate/getCurrencyList').success(function(datas) {
            $scope.currencyList =datas.currencyList;
        });
        
        $http.get('app/purchaseinvoice/getAccountList').success(function(datas) {
            $scope.accountHeadList = datas;
            }).error(function(datas) {
        });
        
        $http.get('app/purchaseinvoice/getSupplierList').success(function(datas) {
            $scope.supplierList = datas;
            }).error(function(datas) {
        });
        
        $http.get('app/commonUtility/getCompanyList').success(function(datas) {
            $scope.companyList = datas;
            }).error(function(datas) {
        });
        
        $http.get('app/assetmaster/getAssetCategory').success(function(datas) {
            $scope.categoryList = datas.lAssetMasterBean;
            }).error(function(datas) {
        });
    };
    
    $scope.getDropdownvalue();
    
$scope.$watch('assetMasterData.categoryNo', function(newValue, oldValue) {
        
        if (newValue != '' && newValue != undefined) {
            $http.get('app/assetCategory/depreciationlist?assetCategoryId='+newValue).success(function(data) {
                
                $scope.rowCollectionAppreciation = data.depreciationList;
            }).error(function(data) {
            });
            
        }else{
            var i=0;
            $http.get('app/assetCategory/depreciationlist?assetCategoryId='+i).success(function(data) {
                
                $scope.rowCollectionAppreciation = data.depreciationList;
            }).error(function(data) {
            });
        }
    });
    
  $scope.$watch('assetMasterData.categoryNo', function(newValue, oldValue) {
        
        if (newValue != '' && newValue != undefined) {
            var assetCategoryId = newValue;
            $http.get('asset/valuation/getvaluationList?assetCategoryId='+newValue).success(function(data) {
                
                $scope.rowCollectionAppreciate = data.getvaluationList;
            }).error(function(data) {
            });
            
        }else{
            var j=0;
            $http.get('asset/valuation/getvaluationList?assetCategoryId='+ j).success(function(data) {
                
                $scope.rowCollectionAppreciate = data.getvaluationList;
            }).error(function(data) {
            });
        }
    });
    
    $scope.cancel = function(){
        $state.go("app.finance.asset.asset.list");
    }
    
    $scope.$watch('assetMasterData.currencyCode', function(newValue, oldValue) {
        debugger;
        if (newValue != '' && newValue != undefined) {
            // get exchange rate for currency
            $http.get('app/commonUtility/getExchangeRate?currencyCode='+newValue).success(function(data) {
                debugger;
                $scope.assetMasterData.exchangeRate=data;
            }).error(function(data) {
            });
            
        }
    });
    
    $scope.calculateBCAmount= function(tcAmount){
        $scope.assetMasterData.totalBCAmount =  Math.floor(((isNaN(parseFloat(tcAmount, 10))?0:tcAmount) / parseFloat($scope.assetMasterData.exchangeRate))*100)/100;
        
    }

    $scope.calculateEXrate= function(bcAmount){
        $scope.assetMasterData.exchangeRate = ($scope.assetMasterData.totalTCAmount/((isNaN(parseFloat(bcAmount, 10))?0:bcAmount))).toFixed(2);
    }
    
    $scope.submit = function(assetForm,assetMasterData) {
        if (new validationService().checkFormValidity($scope.assetForm)) {
            $scope.save();
        } else {
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.assetForm.$validationSummary), 5000, 'trustedHtml');
        }
    };
    
/*    $scope.save = function(){
        debugger;
        console.log($scope.assetMasterData);
        $http.post('app/assetmaster/saveAssetMaster', $scope.assetMasterData).success(function(result) {
            if (result == false) {
                logger.logError("Unable to add Asset Details");
            } else {
                $state.go("app.finance.asset.asset.list");
                logger.logSuccess("Asset Details added successfully");
            }
        })
    };*/
    
    //update
    $scope.updateBtn = function(assetForm,assetMasterData) {
        if (new validationService().checkFormValidity($scope.assetForm)) {
            $scope.update();
        } else {
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.assetForm.$validationSummary), 5000, 'trustedHtml');
        }
    };
    
    $scope.update = function(){
        debugger;
        console.log($scope.assetMasterData);
        $http.post('app/assetmaster/UpdateAssetMaster', $scope.assetMasterData).success(function(result) {
            if (result == false) {
                logger.logError("Unable to add Asset Details");
            } else {
                $state.go("app.finance.asset.asset.list");
                logger.logSuccess("Asset Details added successfully");
            }
        })
    };
    
    
    var assetId = $location.search().assetId;

    $http.post('app/assetmaster/editAssetMaster', assetId).success(function(result) {
        if (result) {
            $scope.assetMasterData=result;
            $scope.isEdit = true;

            $('#confDate').show();
            $('#leaveDate').show();

        }
    }).error(function(data) {
        console.log("data" + data);
    });
    
});

