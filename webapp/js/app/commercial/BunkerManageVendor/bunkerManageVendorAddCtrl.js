'use strict';
app.controller('bunkerManageVendorAddCtrl', function($scope, $rootScope, $http, $location, $injector, logger, utilsService, $state, sharedProperties, $window, validationService, toaster, $timeout) {

    //Cancel
    $scope.cancel = function() {
        $location.path("/bunkerManageVendor/list");
    };
    
    
    $scope.supplierList = [];
    $scope.currencyList = [];
    $scope.manageVendorData = {
        name : '',
        emailId : '',
        contactperson : '',
        address : '',
        ports : [],
        portCode : '',
        bmId : '',
        pols : [],
        pol : '',

    };
    var portCodes = "";
    $scope.edit = false;

    $scope.dropdownData = function() {
        $http.get('app/bunkerManageVendor/getPortName').success(function(datas) {
            $scope.portNameList = datas;
            $timeout(function() { // You might need this timeout to be sure its run after DOM render.      
                $("#txtPort").multiselect({
                    maxHeight : 200,
                    includeSelectAllOption : true,
                    selectAllText : 'Select All',
                    enableFiltering : true,
                    enableCaseInsensitiveFiltering : true,
                    filterPlaceholder : 'Search',
                    onChange : function(element, checked) {
                        var portCodes = "";
                        if ($scope.manageVendorData.ports.length > 0) {
                            angular.forEach($scope.manageVendorData.ports, function(item, key) {
                                if (portCodes == "") {
                                    portCodes = item;
                                } else {
                                    portCodes += "," + item;
                                }
                                $scope.manageVendorData.portCode = portCodes;
                            });
                        } else {
                            $("#txtPort").empty();
                        }
                    }
                });
            }, 2, false);
            if ($location.search().name != undefined && $location.search().name != '') {
                $scope.FetchingValues();
            }
        }).error(function(datas) {
        });
    
        $http.get('app/bunkerManageVendor/getSupplierList').success(function(datas) {
            $scope.supplierList = datas;
            console.log("$scope.supplierList::::::::::::::::::::");
            console.log($scope.supplierList);
            }).error(function(datas) {
        });
    }
    $scope.dropdownData();

    $scope.getPortOptionId = function(option) {
        return option.id;
    };
    
    
    
    //Top find which object Property is Updated  
    var surveyObj = angular.copy($scope.manageVendorData,surveyObj);
    var arrayOfValues = Object.keys(surveyObj);
    $scope.checkWhichVariableHasUpdated = function(watchGroupList, newValuesObj, oldValuesObj) {
      var _lastUpdatedValue = null;
      angular.forEach(watchGroupList, function(value) {
          if (newValuesObj[value] != oldValuesObj[value])
              _lastUpdatedValue = value;
      });
      $scope.selectedObj = newValuesObj;
      return _lastUpdatedValue;
  };

  //To load Dependent DropDown 
  $scope.loadDropDown = function(changedVariable) {
      switch (changedVariable) {
          case "name":
              $scope.loadSurveyorDetails() ;
              break;         
           }
  };

  //To watch a Object Collection
  $scope.$watchCollection('manageVendorData', function(newVal, oldVal) {
      if(newVal !=undefined){
      var last_changed = $scope.checkWhichVariableHasUpdated(arrayOfValues, newVal, oldVal);
      if (angular.isDefined(last_changed) && last_changed != null) {
          $scope.loadDropDown(last_changed);
      }
      }
  },true);
    
  $scope.loadSurveyorDetails = function(){
      var surveyName=$scope.manageVendorData.name
      if(surveyName != ""){
          $http.post('app/bunkerManageVendor/getSurveyorDetails',surveyName).success(function(datas) {
              $scope.manageVendorData.emailId = datas.emailId;
              $scope.manageVendorData.contactperson = datas.contactperson;
              $scope.manageVendorData.address = datas.address;
              }).error(function(datas) {
          });
      } else{
          $scope.manageVendorData.emailId = '';
          $scope.manageVendorData.contactperson = '';
          $scope.manageVendorData.address = '';
      }   
  }
    
    //edit Functionality
  


    $scope.save = function(manageVendorForm, manageVendorData) {
        //var isValidEmail =false;
        if (new validationService().checkFormValidity($scope.manageVendorForm)) {
            console.log(manageVendorData);
           /* if($scope.manageSurveyData.emailId != ''){
                isValidEmail=$scope.checkMail($scope.manageSurveyData.emailId);
            }
            if(isValidEmail){*/
            $http.post('app/bunkerManageVendor/add', $scope.manageVendorData).success(function(result) {
                console.log("result" + result);
                if (result) {
                    logger.logSuccess("Saved successfully!");
                    $state.go('app.commercial.bunkerLab.bunkerManageVendor');
                } else {
                    logger.logError("Unable to save!!");
                }
            }).error(function(result) {
                console.log("data" + result);
            });
            /* }else{
                logger.logError('Please enter valid mail id')
            }*/

        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.manageVendorForm.$validationSummary), 555000, 'trustedHtml');
        }
    };

    $scope.checkMail = function(emailIds) {
        var ids = [];
        var regex = /^[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,5}$/;
        var isValid = true;
        if (emailIds.indexOf(',') != -1) {
            ids = emailIds.split(',');
        } else if (emailIds.split(';')) {
            ids = emailIds.split(';')
        }
        if (ids.length > 0) {
            for ( var index in ids) {
                if (!regex.test(ids[index])) {
                    isValid = false;
                    break;
                }
            }
        } else {
            isValid = regex.test(emailIds)
        }
        return isValid;
    }

});

app.controller('bunkerManageVendorEditCtrl', function($scope, $rootScope, $http, $location, $injector, logger, utilsService, $state, sharedProperties, $window, validationService, toaster, $timeout) {

    
    $scope.cancel = function() {
        $location.path("/bunkerManageVendor/list");
    };
    
    $scope.bmId = sharedProperties.getObject();
    $scope.supplierList = [];
    $scope.currencyList = [];
    $scope.manageVendorData = {
        name : '',
        emailId : '',
        contactperson : '',
        address : '',
        ports : [],
        portCode : '',
        bmId : '',
        pols : [],
        pol : '',

    };
    var portCodes = "";
    $scope.edit = true;

    $scope.dropdownData = function() {
       $http.get('app/bunkerManageVendor/getPortName').success(function(datas) {
            $scope.portNameList = datas;
            $timeout(function() { // You might need this timeout to be sure its run after DOM render.      
                $("#txtPort").multiselect({
                    maxHeight : 200,
                    includeSelectAllOption : true,
                    selectAllText : 'Select All',
                    enableFiltering : true,
                    enableCaseInsensitiveFiltering : true,
                    filterPlaceholder : 'Search',
                    onChange : function(element, checked) {
                        var portCodes = result.portCodes;
                        if (datas.ports.length > 0) {
                            angular.forEach($scope.manageVendorData.ports, function(item, key) {
                                if (portCodes == "") {
                                    portCodes = item;
                                } else {
                                    portCodes += "," + item;
                                }
                                $scope.manageVendorData.portCode = portCodes;
                            });
                        } else {
                            $("#txtPort").empty();
                        }
                    }
                });
            }, 2, false);
            if ($location.search().name != undefined && $location.search().name != '') {
                $scope.FetchingValues();
            }
        }).error(function(datas) {
        });
    
        $http.get('app/bunkerManageVendor/getSupplierList').success(function(datas) {
            $scope.supplierList = datas;
            console.log("$scope.supplierList::::::::::::::::::::");
            console.log($scope.supplierList);
            }).error(function(datas) {
        });
    }
    $scope.dropdownData();

    $scope.getPortOptionId = function(option) {
        return option.id;
    };
    
    
    
    //Top find which object Property is Updated  
    var surveyObj = angular.copy($scope.manageVendorData,surveyObj);
    var arrayOfValues = Object.keys(surveyObj);
    $scope.checkWhichVariableHasUpdated = function(watchGroupList, newValuesObj, oldValuesObj) {
      var _lastUpdatedValue = null;
      angular.forEach(watchGroupList, function(value) {
          if (newValuesObj[value] != oldValuesObj[value])
              _lastUpdatedValue = value;
      });
      $scope.selectedObj = newValuesObj;
      return _lastUpdatedValue;
  };

  //To load Dependent DropDown 
  $scope.loadDropDown = function(changedVariable) {
      switch (changedVariable) {
          case "name":
              $scope.loadSurveyorDetails() ;
              break;         
           }
  };

  //To watch a Object Collection
  $scope.$watchCollection('manageVendorData', function(newVal, oldVal) {
      if(newVal !=undefined){
      var last_changed = $scope.checkWhichVariableHasUpdated(arrayOfValues, newVal, oldVal);
      if (angular.isDefined(last_changed) && last_changed != null) {
          $scope.loadDropDown(last_changed);
      }
      }
  },true);
    
  $scope.loadSurveyorDetails = function(){
      var surveyName=$scope.manageVendorData.name
      if(surveyName != ""){
          $http.post('app/bunkerManageVendor/getSurveyorDetails',surveyName).success(function(datas) {
              $scope.manageVendorData.emailId = datas.emailId;
              $scope.manageVendorData.contactperson = datas.contactperson;
              $scope.manageVendorData.address = datas.address;
              }).error(function(datas) {
          });
      } else{
          $scope.manageVendorData.emailId = '';
          $scope.manageVendorData.contactperson = '';
          $scope.manageVendorData.address = '';
      }   
  }
    
    //edit Functionality

  /*  if ($scope.bmId == undefined || $scope.bmId == '') {
    var name = $scope.manageVendorData.name;
    var emailId = $scope.manageVendorData.emailId; 
    var contactperson = $scope.manageVendorData.contactperson;
    var address = $scope.manageVendorData.address;
    var portCode = $scope.manageVendorData.portCode;
    $scope.edit = false;
} else {
    $http.post('app/bunkerManageVendor/edit', $scope.bmId).success(function(result) {

        if (result.edit == false) {
            logger.logError("Please Try Again");
        } else {
          $http.get('app/bunkerManageVendor/getPortName').success(function(result) {
              $scope.manageVendorData.portCode=result.portCode;
                for(var j=0;j<result.portCode.length;j++){
                    
                    result.portCode[j].ports = $scope.manageVendorData.portCode
                    
                    var valArr = result.portCode[j].ports.split(',');
                    var  i = 0,size = valArr.length;

                    result.portCode[j].ports = [];
                    
                    for (i; i < size; i++) {
//                        for(){}
                    angular.forEach($scope.manageVendorData.portCode, function(value, key) {
                        if (valArr[i] == value.id) {
                            
                            result.portCode[j].ports.push(value);
                        }
                        });
                    }
                    
                }
            });
            
          $scope.edit= true;
            //console.log("result");
            console.log(result);
            $scope.manageVendorData.bmId = result.bmId;
            $scope.manageVendorData.name = result.name;
            $scope.manageVendorData.emailId = result.emailId;
            $scope.manageVendorData.contactperson = result.contactperson;
            $scope.manageVendorData.address = result.address;
            $scope.manageVendorData.portCode = result.portCode;
            
            var valArr = result.portCode.split(',');
            var i = 0, size = valArr.length;
            console.log(valArr)
            for (i; i < size; i++) {
                $("#txtPort").multiselect('select', valArr[i]);
            
        }
    }).error(function(data) {
        console.log("data" + data);
    });
}*/



      if ($scope.bmId == undefined) {
          var name = $scope.manageVendorData.name;
          var emailId = $scope.manageVendorData.emailId; 
          var contactperson = $scope.manageVendorData.contactperson;
          var address = $scope.manageVendorData.address;
          var portCode = $scope.manageVendorData.portCode;
          $scope.edit = false;
      } else { 
          $http.post('app/bunkerManageVendor/edit', $scope.bmId).success(function(result) {

              if (result.edit == false) {
                  logger.logError("Please Try Again");
          }else {
              console.log("result::::::::::::::::;EDIT_DATA");
              console.log(result);

              $scope.edit = true;
              $scope.manageVendorData.name = result.name;
              $scope.manageVendorData.emailId = result.emailId;
              $scope.manageVendorData.contactperson = result.contactperson;
              $scope.manageVendorData.address = result.address;
              $scope.manageVendorData.portCode = result.portCode;
              $scope.manageVendorData.bmId = result.bmId;

              var valArr = result.portCode.split(',');
              var i = 0, size = valArr.length;
              console.log(valArr)
              for (i; i < size; i++) {
                  $("#txtPort").multiselect('select', valArr[i]);

              }
          }

          }).error(function(data) {
              console.log("data" + data);
          });
      
      }
  

  //Update Functionality
  $scope.update = function(manageVendorForm, manageVendorData) {
      if (new validationService().checkFormValidity($scope.manageVendorForm)) {
          var portCodes = "";
          if ($scope.manageVendorData.ports.length > 0) {
              angular.forEach($scope.manageVendorData.ports, function(item, key) {
                  if (portCodes == "") {
                      portCodes = item;
                  } else {
                      portCodes += "," + item;
                  }
                  $scope.manageVendorData.portCode = portCodes;
              });
          } else {
              $("#txtPort").empty();
          }
          $scope.manageVendorData.bmId = $scope.bmId;
          $http.post('app/bunkerManageVendor/update', $scope.manageVendorData).success(function(result) {
              if (result) {
                  logger.logSuccess("Updated successfully!");
//                  $state.go('app.commercial.bunkerLab.bunkerManageVendor')
                  $location.path('/bunkerManageVendor/list');
              } else {
                  logger.logError("Unable to update!");
              }
          }).error(function(result) {
              console.log("data" + result);
          });
      } else {
          toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.manageVendorForm.$validationSummary), 555000, 'trustedHtml');
      }
  }

  $scope.reset = function() {
      $scope.manageVendorData = [];
      $scope.FetchingValues();

  };




});