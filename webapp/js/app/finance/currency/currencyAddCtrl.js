'use strict';
app.controller('currencyAddCtrl', function($scope, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window,validationService,toaster) {
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.currencyList = [];
    $scope.viewDisable=true;
    $scope.$watch('currencyData.currencyCode', function(newVal, oldVal) {
        if (newVal.length > 3) {
            $scope.currencyData.currencyCode = oldVal;
        }
    });
    $scope.$watch('currencyData.fromc', function(newVal, oldVal) {
        if (newVal.length > 5) {
            $scope.currencyData.fromc = oldVal;
        }
    });
    $scope.$watch('currencyData.toc', function(newVal, oldVal) {
        if (newVal.length > 10) {
            $scope.currencyData.toc = oldVal;
        }
    });
    $scope.$watch('currencyData.currencyDefault', function(newVal, oldVal) {
        if (newVal.length > 100) {
            $scope.currencyData.currencyDefault = oldVal;
        }
    });
    $scope.$watch('currencyData.currencyFraction', function(newVal, oldVal) {
        if (newVal.length > 1) {
            $scope.currencyData.currencyFraction = oldVal;
        }
    });

    $scope.cancel = function() {
        $location.path("/controlscreen/currency");
    };
    $rootScope.isEdit = false;
    $scope.currencyData = {
        currencyCode : '',
        currencyName : '',
        currencyDefault : '',
        currencyFraction : '',
        fromc : '',
        toc : '',
        bookCurrency : 'N',
        isActive : 'N'
    };
    $scope.currencyDataClear = {};
    $scope.currencyValidateData = {
        isEdit : false,
    };
    $scope.currencyDataClear = angular.copy($scope.currencyData);

    //for validation

    $scope.validate = function(currencyAddForm,currencyData,currencyValidateData) {
        if (new validationService().checkFormValidity($scope.currencyAddForm)) {
			
			if(currencyData.currencyDefault < currencyData.fromc || currencyData.currencyDefault > currencyData.toc) {
				logger.logError("Default Value is not in range");
				return;
			}
			
            if(!$scope.currencyValidateData.isEdit){
                debugger;
                var isCurrCodeExists = $scope.checkUniqueCode(currencyData.currencyCode);
                var isCurrNameExists =  $scope.checkUniqueName(currencyData.currencyName);
                if(isCurrCodeExists && isCurrNameExists){
                    if(isCurrCodeExists)
                        toaster.pop('error', "Currency Code Already Exists");
                    else if(isCurrNameExists)
                        toaster.pop('error', "Currency Name Already Exists");
                }else{
                  $scope.save(currencyAddForm,currencyData,currencyValidateData);
                }
            }else{
                $scope.save(currencyAddForm,currencyData,currencyValidateData);
            }
        } else {
            toaster.pop('error', "Please fill the required fields",
                    logger.getErrorHtmlNew($scope.currencyAddForm.$validationSummary), 555000, 'trustedHtml');
        }
    };

    /**
     * get Currency List
     */
    $scope.getCurrencyNameList = function() {
        var url = 'app/currency/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lCurrencyBean)) {
                $scope.currencyList = data.lCurrencyBean;
            }
        }).error(function(data) {

            $scope.currencyList = [];
        });

    };
    $scope.getCurrencyNameList();

    /**
     * auto suggest text box for 'Currency Code' field
     */
    $scope.fetchSelectedCurrencyCode = function($model,currencyData){
        if($scope.currencyList.length>0){
            angular.forEach($scope.currencyList, function(key,index){
                if ($model === key.currencyCode){
                    currencyData.currencyCode = key.currencyCode;
                }else{
                    currencyData.currencyCode=$model;
                }
            })


        }else{
            currencyData.currencyCode=$model;
        }
        return currencyData.currencyCode;
      }

    /**
     * check Duplicate Code
     */
    $scope.checkUniqueCode = function(currencyCode){
        var screenName= 'currency',fieldName='currencyCode', isExists=false;

        $.ajax({
            type : "GET",
            url : 'app/commonUtility/checkUniqueNameExists?codeAndName='+currencyCode+'&formfield='+fieldName+'&screenName='+screenName,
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
    /**
     * check Duplicate Name
     */
    $scope.checkUniqueName = function(currencyName){
        var screenName= 'currency', fieldName='currencyName', isExists=false;
        $.ajax({
            type : "GET",
            url : 'app/commonUtility/checkUniqueNameExists?codeAndName='+currencyName+'&formfield='+fieldName+'&screenName='+screenName,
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
    /**
     * auto suggest text box for 'Currency Name' field
     */
    $scope.fetchSelectedcurrencyName = function($model,currencyData){
        if($scope.currencyList.length>0){
            angular.forEach($scope.currencyList, function(key,index){
                if ($model === key.currencyName){
                    currencyData.currencyName = key.currencyName;
                }else{
                    currencyData.currencyName=$model;
                }
            })

        }else{
            currencyData.currencyName=$model;
        }
        return currencyData.currencyName;
      }
    // Validation for Vessel Capacity for allowing decimal with 2 digits after
    // point.
    $scope.$watch('currencyData.fromc', function(newValue, oldValue) {
        console.log(newValue);
        var index_dot, arr = String(newValue).split("");
        if (arr.length == undefined)
            return;
        else if (arr.length === 0)
            return;
        else if (arr.length === 1 && (arr[0] == '' || arr[0] === '.'))
            return;
        else if (arr.length === 2 && newValue === '.')
            return;
        else if ((newValue != undefined && newValue != '' && isNaN(newValue)) || ((index_dot = String(newValue).indexOf('.')) != -1 && String(newValue).length - index_dot > 3)) {
            $scope.currencyData.fromc = oldValue;

        }
    });

    // Validation for Vessel Capacity for allowing decimal with 2 digits after
    // point.
    $scope.$watch('currencyData.toc', function(newValue, oldValue) {
        console.log(newValue);
        var index_dot, arr = String(newValue).split("");
        if (arr.length == undefined)
            return;
        else if (arr.length === 0)
            return;
        else if (arr.length === 1 && (arr[0] == '' || arr[0] === '.'))
            return;
        else if (arr.length === 2 && newValue === '.')
            return;
        else if ((newValue != undefined && newValue != '' && isNaN(newValue)) || ((index_dot = String(newValue).indexOf('.')) != -1 && String(newValue).length - index_dot > 3)) {
            $scope.currencyData.toc = oldValue;

        }
    });

    // Validation for Vessel Capacity for allowing decimal with 2 digits after
    // point.
    $scope.$watch('currencyData.capacity', function(newValue, oldValue) {
        console.log(newValue);
        var index_dot, arr = String(newValue).split("");
        if (arr.length == undefined)
            return;
        else if (arr.length === 0)
            return;
        else if (arr.length === 1 && (arr[0] == '' || arr[0] === '.'))
            return;
        else if (arr.length === 2 && newValue === '.')
            return;
        else if ((newValue != undefined && newValue != '' && isNaN(newValue)) || ((index_dot = String(newValue).indexOf('.')) != -1 && String(newValue).length - index_dot > 3)) {
            $scope.currencyData.capacity = oldValue;

        }
    });

    // Validation for Vessel Capacity for allowing decimal with 2 digits after
    // point.
    $scope.$watch('currencyData.currencyDefault', function(newValue, oldValue) {
        console.log(newValue);
        var index_dot, arr = String(newValue).split("");
        if (arr.length == undefined)
            return;
        else if (arr.length === 0)
            return;
        else if (arr.length === 1 && (arr[0] == '' || arr[0] === '.'))
            return;
        else if (arr.length === 2 && newValue === '.')
            return;
        else if ((newValue != undefined && newValue != '' && isNaN(newValue)) || ((index_dot = String(newValue).indexOf('.')) != -1 && String(newValue).length - index_dot > 4)) {
            $scope.currencyData.currencyDefault = oldValue;

        }
    });

    // Validation for Basic Pay For only allowing numbers
    $scope.$watch('currencyData.currencyFraction', function(newValue, oldValue) {
        console.log(newValue);
        var index_dot, arr = String(newValue).split("");
        if (arr.length == undefined)
            return;
        else if (arr.length === 0)
            return;
        else if (arr.length === 1 && (arr[0] == '' || arr[0] === '.'))
            return;
        else if (arr.length === 2 && newValue === '.')
            return;
        else if ((newValue != undefined && newValue != '' && isNaN(newValue)) || ((index_dot = String(newValue).indexOf('.')) != -1 && String(newValue).length - index_dot > 3)) {
            $scope.currencyData.currencyFraction = oldValue;

        }
    });



    var s1;
    $scope.save = function(currencyAddForm, currencyData, currencyValidateData) {
      console.log("hello");
      console.log(currencyAddForm, currencyData, currencyValidateData);
        $scope.submitted = true;

        if (currencyValidateData.isEdit == false) {
            if (currencyAddForm.$invalid) {
                logger.logError(s1);
                s1 = "";

            } else {

                var addRowData = currencyData;
                console.log("addRowData");
                console.log(addRowData);


                $http.post('app/currency/add', addRowData).success(function(data) {
                    console.log("result");
                    console.log(data);
                   if (data.success == false) {
                        logger.logError(data.errors);
                    }
                    else if (data.success==true) {
                        logger.logSuccess("Saved successfully!");
                        $state.go('app.finance.controlscreen.currency');
                    }
                }).error(function(data) {
                    console.log("data");
                });

            }
        } else {

            var updateRowData = currencyData;

            console.log("Update");
            console.log(updateRowData);

            $http.post('app/currency/update', updateRowData).success(function(result) {
                if (result == false) {
                    logger.logError(" Currency Name Already Exist");
                }

                else if (result) {
                    logger.logSuccess("Updated successfully!");
                    $state.go('app.finance.controlscreen.currency');
                } else {
                    logger.logError("Not Updated!");
                }
            }).error(function(result) {
                console.log("data" + result);
            });

        }
    }
    // Fetch Values

    $scope.FetchingValues = function(data) {
        debugger;
        console.log("Edit Values");
        console.log(data);
        if (data.$$hashKey == undefined) {
            $scope.currencyData = angular.copy($scope.currencyDataClear);
            $scope.currencyValidateData.isEdit = false;
        } else {
            $scope.currencyData.currencyCode = data.currencyCode;
            $scope.currencyData.currencyName = data.currencyName;
            $scope.currencyData.currencyDefault = data.currencyDefault;
            $scope.currencyData.currencyFraction = data.currencyFraction;
            $scope.currencyData.fromc = data.fromc;
            $scope.currencyData.toc = data.toc;
            $scope.currencyData.isActive = data.isActive;
            $scope.currencyData.bookCurrency = data.bookCurrency;
            $scope.currencyValidateData.isEdit = true;
            $scope.currencyValidateData.currencyCodeEdit = true;
        }
    }
    $scope.FetchingValues(sharedProperties.getObject());

});