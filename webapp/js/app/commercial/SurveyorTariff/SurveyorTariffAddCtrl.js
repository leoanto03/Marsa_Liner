/**
 * 
 */'use strict';

app.controller('SurveyorTariffAddCtrl', function($scope,toaster,$filter, $state, $rootScope, $http, $location, logger, $log, ngDialog, utilsService,$injector,sharedProperties,validationService) {
   
   
    
    $scope.cancel = function() {
        $location.path("/surveyortariff/list");
    };

    $scope.reset=function(){
        $scope.tariff=[];
       
    }

    $scope.isEdit = false;
    $scope.tariff = {
            code:'',
            type : '',
            surveyor : '',
            currency:'',
            company : '',
            fee : '',
            fromDate : '',
            toDate:'',
      
        }
    
   
    $scope.getDropdownvalue = function() {

        $scope.surveyorTypeList = [ {"id" : "Bunker Quantity Survey","text" : "Bunker Quantity Survey"},
                                    {"id" : "Bunker ROB Survey","text" : "Bunker ROB Survey"},
                                    {"id" : "On-Hire/Off-Hire Survey","text" : "On-Hire/Off-Hire Survey"},
                                    {"id" : "Others","text" : "Others"}
                                   ];
   
        $http.get('app/manageSurveyor/getSupplierList').success(function(datas) {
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
  
    
    
    $scope.save = function(TenderCalenderForm,tenderCalendar) {
    
    
            if (new validationService().checkFormValidity($scope.TenderCalenderForm)) {
          
            
            var SaveData = $scope.tariff;
            console.log("Save Detail");
            console.log(SaveData);
            
            var myURL = 'app/surveyortariff/add';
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

app.controller('SurveyorTariffEditCtrl', function($timeout,$scope,$state,$filter, $rootScope, $http, $location, logger, $log, ngDialog, utilsService,toaster,validationService) {
    //CKEDITOR.loadFullCoreTimeout = 5;

    var path = $location.path();
    var splitPath = path.split("/");
    var code = splitPath[splitPath.length - 1];
    $scope.tariff = {
            code:'',
            type : '',
            surveyor : '',
            company : '',
            fee : '',
            fromDate : '',
            toDate:'',
      
        }
  

    $scope.getDropdownvalue = function() {

        $scope.surveyorTypeList = [ {"id" : "Bunker Quantity Survey","text" : "Bunker Quantity Survey"},
                                    {"id" : "Bunker ROB Survey","text" : "Bunker ROB Survey"},
                                    {"id" : "On-Hire/Off-Hire Survey","text" : "On-Hire/Off-Hire Survey"},
                                    {"id" : "Others","text" : "Others"}
                                   ];
        $http.get('app/purchaseinvoice/getCurrencyList').success(function(datas) {
            $scope.currencyList = datas;
        }).error(function(datas) {
        }); 
        $http.get('app/manageSurveyor/getSupplierList').success(function(datas) {
            $scope.supplierList = datas;
            console.log("$scope.supplierList::::::::::::::::::::");
            console.log($scope.supplierList);
            }).error(function(datas) {
        });

     
    // };
    }
     $scope.getDropdownvalue ();
    
    $scope.cancel = function() {
        $location.path("/surveyortariff/list");
    };

    $scope.isEdit = true;
    
        var url = 'app/surveyortariff/edit?code=' + code;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                debugger;
                console.log("EDIT data"); 
               
                console.log(data);

                $scope.tariff   =  data.surveyorTariffBean;
           

                $scope.tariff.isEdit = data.isEdit;                
            }
             
        });
 
       
  
      
    $scope.reset = function() {
        $scope.tariff=[];
        var url = 'app/surveyortariff/edit?code=' + code;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                debugger;
                console.log("edit data");        
                console.log(data);
                $scope.tariff   =  data.surveyorTariffBean;
               
              //  $scope.tenderCalendar.isEdit = data.isEdit;                
            }
             
        });

    };
    $scope.update = function(TenderCalenderForm,tenderCalendar) {
        if (new validationService().checkFormValidity($scope.TenderCalenderForm)) {
        var updateData = $scope.tariff;
        console.log("update data")
        console.log(updateData)
        
     var myURL = 'app/surveyortariff/update';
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
            $location.path("/surveyortariff/list");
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
