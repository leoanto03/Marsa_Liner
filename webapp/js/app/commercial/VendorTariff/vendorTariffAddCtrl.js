/**
 * 
 */'use strict';

app.controller('VendorTariffAddCtrl', function($scope,toaster,$filter, $state, $rootScope, $http, $location, logger, $log, ngDialog, utilsService,$injector,sharedProperties,validationService) {
   
   
    
    $scope.cancel = function() {
        $location.path("/vendorTariff/list");
    };

    $scope.reset=function(){
        $scope.tariff=[];
       
    }

    $scope.isEdit = false;
    $scope.tariff = {
            code:'',
            type : '',
            vendor : '',
            currency:'',
            company : '',
            fee : '',
            fromDate : '',
            toDate:'',
      
        }
    
   
    $scope.getDropdownvalue = function() {

        $scope.vendorTypeList = [ {"id" : "Bunker Quantity Survey","text" : "Bunker Quantity Survey"},
                                    {"id" : "Bunker ROB Survey","text" : "Bunker ROB Survey"},
                                    {"id" : "On-Hire/Off-Hire Survey","text" : "On-Hire/Off-Hire Survey"},
                                    {"id" : "Others","text" : "Others"}
                                   ];
   
        $http.post('app/labInvoiceConf/getSupplierList').success(function(datas) {
            $scope.supplierList = datas.labList;
            console.log("$scope.supplierList::::::::::::::::::::");
            console.log($scope.supplierList);
            }).error(function(datas) {
                
        });

     
        $http.get('app/purchaseinvoice/getCurrencyList').success(function(datas) {
            $scope.currencyList = datas;
        }).error(function(datas) {
        });
    }
     $scope.getDropdownvalue ();
  
    
    
    $scope.save = function(TenderCalenderForm,tenderCalendar) {
    
    
            if (new validationService().checkFormValidity($scope.TenderCalenderForm)) {
          
            
            var SaveData = $scope.tariff;
            console.log("Save Detail");
            console.log(SaveData);
            
            var myURL = 'app/vendortariff/add';
            $http({
                url : myURL,
                data : SaveData,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {
                debugger;
                if(data.success==true){
            
                  
               logger.logSuccess(" Added Successfully");
                $scope.cancel();
              }
              else{
                  logger.logError(data.message);
              }
            }).error(function(data) {
                logger.logSuccess("Unable to Save");
            });
        
        
        }else{
            
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.TenderCalenderForm.$validationSummary), 555000, 'trustedHtml');
                       
        }
               
    };
    
    
   

});

app.controller('VendorTariffEditCtrl', function($timeout,$scope,$state,$filter, $rootScope, $http, $location, logger, $log, ngDialog,sharedProperties, utilsService,toaster,validationService,$stateParams) {
    //CKEDITOR.loadFullCoreTimeout = 5;

    $scope.code = sharedProperties.getObject();
    /*var path = $location.path();
    var splitPath = path.split("/");
    var code = splitPath[splitPath.length - 1];*/
   
    
    $scope.isEdit = true;
   
    $scope.tariff = {
            code:'',
            type : '',
            vendor : '',
            currency : '',
            vendorFee : '',
            fromDate : '',
            toDate:'',
      
        }
  

    $scope.getDropdownvalue = function() {

        $scope.surveyorTypeList = [ {"id" : "Bunker Quantity Survey","text" : "Bunker Quantity Survey"},
                                    {"id" : "Bunker ROB Survey","text" : "Bunker ROB Survey"},
                                    {"id" : "On-Hire/Off-Hire Survey","text" : "On-Hire/Off-Hire Survey"},
                                    {"id" : "Others","text" : "Others"}
                                   ];
   
        $http.get('app/bunkerManageVendor/getSupplierList').success(function(datas) {
            $scope.supplierList = datas;
            console.log("$scope.supplierList::::::::::::::::::::");
            console.log($scope.supplierList);
            }).error(function(datas) {
        });

     
        $http.get('app/purchaseinvoice/getCurrencyList').success(function(datas) {
            $scope.currencyList = datas;
        }).error(function(datas) {
        });
    }
     $scope.getDropdownvalue ();
    
    $scope.cancel = function() {
        $location.path("/vendorTariff/list");
    };

    
    
    if ($scope.code == undefined) {
        var type = $scope.tariff.type;
        var vendor = $scope.tariff.vendor; 
        var currency = $scope.tariff.currency;
        var vendorFee = $scope.tariff.vendorFee;
        var fromDate = $scope.tariff.fromDate;
        var toDate = $scope.tariff.toDate;
        $scope.isEdit = false;
    } else { 
        $http.post('app/vendortariff/edit', $scope.code).success(function(result) {

            if (result.edit == false) {
                logger.logError("Please Try Again");
        }else {
            console.log("result::::::::::::::::;EDIT_DATA");
            console.log(result);

            $scope.isEdit = true;
            $scope.tariff.code = result.vendorTariffBean.code;
            $scope.tariff.type = result.vendorTariffBean.type;
            $scope.tariff.vendor = result.vendorTariffBean.vendor;
            $scope.tariff.currency = result.vendorTariffBean.currency;
            $scope.tariff.vendorFee = result.vendorTariffBean.vendorFee;
            $scope.tariff.fromDate = result.vendorTariffBean.fromDate;
            $scope.tariff.toDate = result.vendorTariffBean.toDate;
            

           
        }

        }).error(function(data) {
            console.log("data" + data);
        });
    
    }
    
   
   /* var url = 'app/vendortariff/edit?code=' + code;
    $http.get(url).success(function(data) {
        if (data.success == true) {
            debugger;
            console.log("EDIT data"); 
           
            console.log(data);

            $scope.tariff   =  data.vendorTariffBean;
       

            $scope.tariff.isEdit = data.isEdit;                
        }
         
    });
       */
    /*$scope.reset = function() {
        $scope.tariff = [];
        }*/
      
   /* $scope.reset = function() {
        $scope.tariff=[];
        var url = 'app/vendortariff/edit?code=' + code;
        $http.get(url).success(function(data) {
//        $http.post('app/vendortariff/edit', $scope.code).success(function(data) {
            if (data.success == true) {
                debugger;
                console.log("edit data");        
                console.log(data);
                $scope.tariff   =  data.vendorTariffBean;
               
              //  $scope.tenderCalendar.isEdit = data.isEdit;                
            }
             
        });

    };*/
    
   /* $scope.update = function(TenderCalenderForm, tariff) {
        if (new validationService().checkFormValidity($scope.TenderCalenderForm)) {
            $scope.tariff.code = $scope.code;
            $http.post('app/vendortariff/update', $scope.tariff).success(function(result) {
                if (result) {
                    logger.logSuccess("Updated successfully!");
//                    $state.go('app.commercial.bunkerLab.bunkerManageVendor')
                    $location.path("/vendorTariff/list");
                } else {
                    logger.logError("Unable to update!");
                }
            }).error(function(result) {
                console.log("data" + result);
            });
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.TenderCalenderForm.$validationSummary), 555000, 'trustedHtml');
        }
    }*/
    
    $scope.update = function(TenderCalenderForm,tenderCalendar) {
        if (new validationService().checkFormValidity($scope.TenderCalenderForm)) {
        var updateData = $scope.tariff;
        console.log("update data")
        console.log(updateData)
        
     var myURL = 'app/vendortariff/update';
        $http({
            url : myURL,
            data : updateData,
            method : 'post',
            dataType : 'json',
            headers : {
                'Accept' : 'application/json',
                'Content-Type' : 'application/json'
            }
        }).success(function(data) {
            logger.logSuccess(" Updated Successfully");
            $location.path("/vendorTariff/list");
           // $scope.cancel();
            if(data.success==true){
                
        
             
                
            }else{
                logger.logSuccess("Not Updated!");
            }
        }).error(function(data) {
            logger.logSuccess("Error!");
        });
        }
        
        else{
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.TenderCalenderForm.$validationSummary), 555000, 'trustedHtml');
                       }

    };
});
