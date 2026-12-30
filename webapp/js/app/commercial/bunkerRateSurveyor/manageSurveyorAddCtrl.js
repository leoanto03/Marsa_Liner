'use strict';
app.controller('managesurveyorAddCtrl', function($scope, $rootScope, $http, $location, $injector, logger, utilsService, $state, sharedProperties, $window, validationService, toaster, $timeout) {

    //Cancel
    $scope.cancel = function() {
        $location.path("/managesurveyor/list");
    };
    
    $scope.supplierList = [];
    $scope.currencyList = [];
    $scope.manageSurveyData = {
        name : '',
        emailId : '',
        contactperson : '',
        address : '',
        ports : [],
        portCode : '',
        manageId : '',
        pols : [],
        pol : '',

    };
    var portCodes = "";
    $scope.edit = false;

    $scope.dropdownData = function() {
        $http.get('app/manageSurveyor/getPortName').success(function(datas) {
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
                        if ($scope.manageSurveyData.ports.length > 0) {
                            angular.forEach($scope.manageSurveyData.ports, function(item, key) {
                                if (portCodes == "") {
                                    portCodes = item;
                                } else {
                                    portCodes += "," + item;
                                }
                                $scope.manageSurveyData.portCode = portCodes;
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
    
        $http.get('app/manageSurveyor/getSupplierList').success(function(datas) {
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
    var surveyObj = angular.copy($scope.manageSurveyData,surveyObj);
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
  $scope.$watchCollection('manageSurveyData', function(newVal, oldVal) {
      if(newVal !=undefined){
      var last_changed = $scope.checkWhichVariableHasUpdated(arrayOfValues, newVal, oldVal);
      if (angular.isDefined(last_changed) && last_changed != null) {
          $scope.loadDropDown(last_changed);
      }
      }
  },true);
    
  $scope.loadSurveyorDetails = function(){
      var surveyName=$scope.manageSurveyData.name
      if(surveyName != ""){
          $http.post('app/manageSurveyor/getSurveyorDetails',surveyName).success(function(datas) {
              $scope.manageSurveyData.emailId = datas.emailId;
              $scope.manageSurveyData.contactperson = datas.contactperson;
              $scope.manageSurveyData.address = datas.address;
              }).error(function(datas) {
          });
      } else{
          $scope.manageSurveyData.emailId = '';
          $scope.manageSurveyData.contactperson = '';
          $scope.manageSurveyData.address = '';
      }   
  }
    
    //edit Functionality
    var manageId = $location.search().name;
    $scope.FetchingValues = function() {
        if (manageId != "" && manageId != null && manageId != undefined) {

            var myURL = 'app/manageSurveyor/edit';
            $http({
                url : myURL,
                data : manageId,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(result) {
                console.log("result::::::::::::::::;EDIT_DATA");
                console.log(result);

                $scope.edit = true;
                $scope.manageSurveyData.name = result.name;
                $scope.manageSurveyData.emailId = result.emailId;
                $scope.manageSurveyData.contactperson = result.contactperson;
                $scope.manageSurveyData.address = result.address;
                $scope.manageSurveyData.portCode = result.portCode;
                $scope.manageSurveyData.manageId = result.manageId;

                var valArr = result.portCode.split(',');
                var i = 0, size = valArr.length;
                console.log(valArr)
                for (i; i < size; i++) {
                    $("#txtPort").multiselect('select', valArr[i]);

                }

            }).error(function(data) {
            });
        } else {
            //do nothing
        }
    }

    //Update Functionality
    $scope.update = function(manageSurveyForm, manageSurveyData) {
        if (new validationService().checkFormValidity($scope.manageSurveyForm)) {
            $http.post('app/manageSurveyor/update', $scope.manageSurveyData).success(function(result) {
                if (result) {
                    logger.logSuccess("Updated successfully!");
                    $location.path('/managesurveyor/list');
                } else {
                    logger.logError("Unable to update!");
                }
            }).error(function(result) {
                console.log("data" + result);
            });
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.manageSurveyForm.$validationSummary), 555000, 'trustedHtml');
        }
    }

    $scope.reset = function() {
        $scope.manageSurveyData = [];
        $scope.FetchingValues();

    };

    $scope.save = function(manageSurveyForm, manageSurveyData) {
        var isValidEmail =false;
        if (new validationService().checkFormValidity($scope.manageSurveyForm)) {
            console.log(manageSurveyData);
           /* if($scope.manageSurveyData.emailId != ''){
                isValidEmail=$scope.checkMail($scope.manageSurveyData.emailId);
            }
            if(isValidEmail){*/
            $http.post('app/manageSurveyor/add', $scope.manageSurveyData).success(function(result) {
                console.log("result" + result);
                if (result) {
                    logger.logSuccess("Saved successfully!");
                    $state.go('app.commercial.bunkerratesurveyor.managesurveyor.list');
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
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.manageSurveyForm.$validationSummary), 555000, 'trustedHtml');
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