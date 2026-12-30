'use strict';
app.controller('countryAddCtrl', function($scope, $rootScope, $http, $injector, $location, logger, utilsService, $state, sharedProperties, $window,validationService,toaster) {


    $scope.countryList = [];
    
    $scope.getDropdownvalue = function() {
        $http.get('app/country/getCountry').success(function(datas) {
            $scope.countryList = datas;
           }).error(function(datas) {
        });
    }
    $scope.getDropdownvalue();
    
    
    $scope.cancel = function() {
        $location.path("/general/country");
    };
 
   
    
   
    
    
    $scope.countryHideData = {
      conIdEdit : false  
    };
    
    
    $scope.countryData = {
        conId : '',
        conName : '',
        conAbb : '',
        portAbb : '',
        region :'',
        clientType : 'Local',
        isEdit : false
    }; 
    
    $http.get('app/commonUtility/regionList').success(function(datas) {
    	console.log(datas);
        $scope.regionlist = datas.regionlCommonUtilityBean;
    });

    // Save Functionality
    
    $scope.reset=function(){
        $scope.countryData=[];
        $scope.getDropdownvalue();
    }

    $scope.save = function(countryAddForm,countryData) {
        
        if (new validationService().checkFormValidity($scope.countryAddForm)) {
            $http.post('app/country/add', countryData).success(function(result) {
                if (result) {
                    logger.logSuccess("Saved successfully!");
                    $state.go('app.master.general.country');
                } else {
                    logger.logError("Country Name Already Exists!");
                }
            }).error(function(result) {
                console.log("data" + result);
            });
        }
        
        
        else{
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.countryAddForm.$validationSummary), 5000, 'trustedHtml');
                       }
    };

        $scope.update = function(countryAddForm,countryData) {
            if (new validationService().checkFormValidity($scope.countryAddForm)) {
                var conId = $location.search().conId;
                    $scope.countryData.conId=conId;
                $http.post('app/country/update', countryData).success(function(result) {
                    if (result) {
                        logger.logSuccess("Updated successfully!");
                        $state.go('app.master.general.country');
                    } else {
                        logger.logError("Country Name Already Exists!");
                    }
                }).error(function(data) {
                    console.log("data" + data);
                });
            }else{
                toaster.pop('error', "Please fill the required fields", 
                logger.getErrorHtmlNew($scope.countryAddForm.$validationSummary), 5000, 'trustedHtml');
            }
    }
    
    $scope.isEdit=false;
    var conId = $location.search().conId;
    if(conId == undefined){
       var conName = $scope.countryData.conName; 
       var conAbb = $scope.countryData.conAbb; 
        var portAbb = $scope.countryData.portAbb;
        var clientType = $scope.countryData.clientType;
        $scope.countryData.isEdit=false;
    }else {
    $http.post('app/country/edit',conId).success(function(result) {
   
        if (result.isEdit == false) {
            logger.logError("Please Try Again");
        } else {
            console.log("result");
            console.log(result);
            $scope.countryData.conName=result.conName;
            $scope.countryData.conAbb=result.conAbb;
            $scope.countryData.portAbb=result.portAbb;
            $scope.countryData.clientType=result.clientType;
            $scope.countryData.region = result.region;
            $scope.countryData.isEdit=true;
        }
    }).error(function(data) {
        console.log("data" + data);
    });
    }
       
    
    $scope.reset1=function(){
        $scope.countryData=[];
        $scope.getDropdownvalue();
        $http.post('app/country/edit',conId).success(function(result) {
            
            if (result.isEdit == false) {
                logger.logError("Please Try Again");
            } else {
                console.log("result");
                console.log(result);
                $scope.countryData.conName=result.conName;
                $scope.countryData.conAbb=result.conAbb;
                $scope.countryData.portAbb=result.portAbb;
                $scope.countryData.clientType=result.clientType;
                $scope.countryData.region = result.region;
                $scope.countryData.isEdit=true;
            }
        }).error(function(data) {
            console.log("data" + data);
        });
    }

});