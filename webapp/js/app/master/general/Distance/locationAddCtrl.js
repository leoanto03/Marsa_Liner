'use strict';
app.controller('locationAddCtrl', function($scope, $rootScope, $injector, $http, $location, logger, utilsService, $state, sharedProperties, $window,toaster,validationService) {

   
    $scope.viewDisable=true;
    $scope.cancel = function() {
        $location.path("/general/location");
    };

   

    $scope.reset=function(){
          $scope.locationData = {
        lNo: '',
        locationCode: '',
        locationName: '',
        countryId: '',
        countryName: '',
        isEdit: false
    };
        $scope.getDropdownvalue();
    }

    $scope.locationData = {
            lNo : '',
            locationCode : '',
            locationName : '',        
            countryId : '',
            countryName : '',
        isEdit : false
    };
 
    $scope.countryList = [];
    $scope.dropdown = function()
    {
    var url = 'app/portMaster/getCountryInfo';
    $http.get(url).success(function(data) {
        if (data.success == true) {
            $scope.countryList = data.objcountryList;
                } else {
            alert("ERROR");
        }

    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
    }
    $scope.dropdown();
    
    $scope.isEdit=false;
    var locationCode = $location.search().locationCode;
    if(locationCode == undefined){/*
       var fromPort = $scope.distanceData.fromPort; 
       var toPort = $scope.distanceData.toPort; 
        var disMiles = $scope.distanceData.disMiles;
        $scope.distanceData.isEdit=false;
    */}else {
    $http.post('app/location/edit',locationCode).success(function(result) {
        if (result.isEdit == false) {
            logger.logError("Error Please Try Again");
        } else {
            console.log("************")
            console.log(result)
            $scope.locationData.countryId=result.countryId;
            $scope.locationData.locationName=result.locationName;
            $scope.locationData.locationCode=result.locationCode;
            $scope.locationData.isEdit=true;
        }
    }).error(function(data) {
        console.log("data" + data);
    });
    }

    $scope.save = function(locationAddForm,locationData) {
        if (new validationService().checkFormValidity($scope.locationAddForm)) {
         
          $http.post('app/location/add', locationData).success(function(result) {
                console.log("result" + result);
                if (result) {
                    logger.logSuccess("Saved successfully!");
                    $state.go('app.master.general.location');
                } else {
                    logger.logError("Data Already Exist, Please use edit option");
                }
            }).error(function(result) {
                console.log("data" + result);
            });
            
      }
        else{
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.locationAddForm.$validationSummary), 5000, 'trustedHtml');
                       }
    };
    
        
        
        
    $scope.reset1=function(){
        $scope.locationData=[];
        $http.post('app/location/edit',locationCode).success(function(result) {
            if (result.isEdit == false) {
                logger.logError("Error Please Try Again");
            } else {
                console.log("************")
                console.log(result)
                $scope.locationData.countryId=result.countryId;
                $scope.locationData.locationName=result.locationName;
                $scope.locationData.locationCode=result.locationCode;
                $scope.locationData.isEdit=true;
            }
        }).error(function(data) {
            console.log("data" + data);
        });
        
    }
        
        
        
    $scope.update = function(locationAddForm,locationData) {
        if (new validationService().checkFormValidity($scope.locationAddForm)) {
          
            var locationCode = $location.search().locationCode;
            $scope.locationData.locationCode = $location.search().locationCode;
            $http.post('app/location/update', locationData).success(function(result) {
                if (result) {
                    logger.logSuccess("Updated successfully!");
                    $state.go('app.master.general.location');
                } else {
                    logger.logError("Error! Update Unsuccessfull!");
                }
            }).error(function(data) {
                console.log("data" + data);
            });
        
      }
        
        else{
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.locationAddForm.$validationSummary), 5000, 'trustedHtml');
                       }
    }
});