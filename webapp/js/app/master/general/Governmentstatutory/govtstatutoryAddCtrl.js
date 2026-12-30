'use strict';
app.controller('govtstatutoryAddCtrl', function($scope, $rootScope, $http, $location, logger, utilsService,$state,sharedProperties,$window) {

    $scope.govtstatutoryData = {
            statutoryCode : '',
            name : '',
            deptName : '',
            designation : '',
            countryName : '',
            nature : ''
    };
    
    $scope.cancel = function() {
        $location.path("/general/govtstatutory");
    };
    
    
    $scope.govtstatutoryValidateData = {
            isEdit : false
    };
    
    $scope.natureList = [];
    $scope.departmentList = [];
    $scope.countryList = [];
 // Drop Down Functionality

    $scope.getDropdownvalue = function() {
        $http.get('app/govtstatutory/getDepartment').success(function(datas) {
            $scope.departmentList = datas.departmentList; 
            console.log($scope.departmentList);
        });
        $http.get('app/govtstatutory/getCountry').success(function(datas) {
        $scope.countryList = datas.countryList;
        console.log($scope.countryList);
        
       });
        $http.get('app/govtstatutory/getNature').success(function(datas) {
    $scope.natureList = datas.natureList;
    console.log($scope.natureList);
   });
}
    $scope.getDropdownvalue();
    
    $scope.save = function(govtstatutoryAddForm, govtstatutoryData, govtstatutoryValidateData) {
        
        if (govtstatutoryValidateData.isEdit == false) {        

    var addRowData = govtstatutoryData;
    $http.post('app/govtstatutory/add', addRowData).success(function(result) {
        console.log("result" + result);
        if (result) {
            logger.logSuccess("Saved successfully!");
            $state.go('app.master.general.govtstatutory');
        } else {
            logger.logError("Not Saved!");
        }
    }).error(function(result) {
        console.log("data" + result);
    });
        }
    
    else{
        var updateRowData = govtstatutoryData;
        $http.post('app/govtstatutory/update', updateRowData).success(function(result) {
            if (result) {
                logger.logSuccess("Updated successfully!");
                $state.go('app.master.general.govtstatutory');
            } else {
                logger.logError("Not Updated!");
            }
        }).error(function(data) {
            console.log("data" + data);
        });

        
        }
    }
    
    
  //Fetch Values

    $scope.FetchingValues = function(data) {
        if (data.$$hashKey == undefined) {
            $scope.govtstatutoryValidateData.isEdit = false;
           
        } else {
            $scope.govtstatutoryData.statutoryCode = data.statutoryCode;
            $scope.govtstatutoryData.name = data.name;
            $scope.govtstatutoryData.deptName = data.deptName;
            $scope.govtstatutoryData.designation = data.designation;
            $scope.govtstatutoryData.countryName = data.countryName;
            $scope.govtstatutoryData.nature = data.nature;
            $scope.govtstatutoryValidateData.isEdit = true;
         
    }
    }
});