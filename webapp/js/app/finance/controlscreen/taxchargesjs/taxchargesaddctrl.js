'use strict';
app.controller('taxchargesaddctrl', function($scope, $rootScope, $http, $location, logger,utilsService,$state,sharedProperties,$window,validationService,toaster,$stateParams,ngDialog,$controller){
        $scope.edit = false;
        $scope.manageTax = {
            taxId : '',
            taxName : '',
            taxTypeId : '',
            taxType : '',
            taxMethodId : '',
            taxMethod : '',
            taxFixedAmount : '',
            taxMethodAmount : '',
            taxPercentage : '',
            taxAccount : '',
            isactive : false,
            subTaxId : '',
            fromDate : '',
            toDate : '',
            subTaxName : '',
            currency   : '',
            code : ''
        };

        $scope.ValueList = [];
        $scope.ValueList1 = [];
        $scope.SubTaxList = [];
        $scope.taxAccountList = [];
        $scope.currencyList = [];

        $scope.onchange2 = function() {
            $('#percentage').hide();
        };

        $('#percentage').hide();
        $('#salesType').show();
        $('#purchaseType').hide();
        $('#serviceType').hide();
        
        
        
        var today = new Date();
        var dd = today.getDate();
        var mm = today.getMonth() + 1; // January is 0!
        var yyyy = today.getFullYear();
        if (dd < 10) {
            dd = '0' + dd;
        }
        if (mm < 10) {
            mm = '0' + mm;
        }

        var today = dd + '/' + mm + '/' + yyyy;
        // $scope.date = today;
        $scope.manageTax = {
            fromDate : '',
            toDate : '',
            product_id : '',
            customer_id : ''
        };
        $scope.manageTax.toDate = today;
        $scope.manageTax.fromDate = today;
        
        
        
        
        
        var currentDate = new Date();
        currentDate = ('0' + currentDate.getDate()).slice(-2)+"/"+('0' + (Number(currentDate.getMonth())+1)).slice(-2)+"/"+currentDate.getFullYear();
        
        $scope.$watchCollection('[manageTax.toDate]', function(newValue,oldValue){
            if($scope.manageTax.toDate!=undefined ){
                var frmDate = $scope.manageTax.fromDate;
                var toDate =$scope.manageTax.toDate
                var splitarray = new Array();
                   splitarray= frmDate.split(" ");
                    var date = splitarray[0];
                    var time = splitarray[1];
                frmDate = date.split("/");
                frmDate = new Date(frmDate[2], frmDate[1]-1, frmDate[0]);
                toDate = toDate.split("/");
                toDate = new Date(toDate[2], toDate[1]-1, toDate[0]);
                if(toDate<frmDate){
                    logger.logError(" To Date should  be greater than From Date");
                    $scope.manageTax.toDate="";
                }
            }
        });
        
        
        
        //date picker
        $('#fromdate').datetimepicker({
            format : 'DD/MM/YYYY'
        })
        
          //date picker
        $('#todate').datetimepicker({
            format : 'DD/MM/YYYY'
        })

        
        
        
        
        
        
        /**
         * Dropdown
         */
        $scope.valueList = function() {
            
            $http.get("/hospital/accounts/manageTax/methodList").success(function(response) {
               
                $scope.ValueList = response.valueList; // Tax Method
            });

            $http.get("/hospital/accounts/manageTax/acctList?subGrp=4010").success(function(response) {
                console.log("ACCOUNT LIST");
                console.log(response.acctList);
                $scope.taxAccountList = response.acctList; // Tax Account List
                                                            // with 4010
                                                            // subgroup
            });
            $http.get("/hospital/accounts/manageTax/subTaxList").success(function(response) {
                console.log("ACCOUNT LIST");
                console.log(response.subTaxList);
                $scope.SubTaxList = response.subTaxList;
            });
        };
        $scope.valueList();

        $scope.changeAmountDiscount = function(taxMethodAmount) {

            if ($scope.manageTax.taxMethodId == 10) {
                if (taxMethodAmount <= 0) {
                    logger.logError("Tax Amount should not be greater than 0!");
                    $scope.manageTax.taxMethodAmount = '';
                }
            } else if (taxMethodAmount > 100) {
                logger.logError("Tax Discount Percentage should not be greater than 100!");
                $scope.manageTax.taxMethodAmount = '';
            }
        }

        $scope.typeList = function() {
            $http.get("/hospital/accounts/manageTax/typeList").success(function(response) {
                $scope.ValueList1 = response.typeList; // Tax Type Field
            });
        };
        $scope.typeList();

        var taxMethod = "";
        var taxType = "";
        $scope.onchange1 = function(taxMethodId) {
            debugger
            var taxMethodId = $scope.manageTax.taxMethodId;
//            angular.forEach($scope.ValueList, function(value, key) {
//                if (taxMethodId == value.taxMethodId) {
//                    taxMethod = value.taxMethod;
//                }
//            });
            if (taxMethodId == "9") {
                $('#percentage').show();
                $scope.manageTax.taxMethodAmount = '';
            } else if (taxMethodId != "9") {
                $('#percentage').hide();
                $scope.manageTax.taxMethodAmount = '';
            }
        };

        /**
         * tax type - on change
         */
        $scope.focusTypes = function(taxTypeId) {
            var taxTypeId1 = taxTypeId;
            $scope.haveCode = false;
            $http.get("/hospital/accounts/manageTax/checkAccount?taxTypeId=" + taxTypeId + "&formCode=tax").success(function(response) {
                if (response.accountCode != undefined && response.accountCode != null && response.accountCode != 0) {

                    angular.forEach($scope.taxAccountList, function(value, key) {
                        if (response.accountCode == value.id) {
                            $scope.manageTax.taxAccount = value.id;
                            $scope.manageTax.acctName = value.text;
                            $scope.haveCode = true;
                        }
                    });
                } else {
                    $scope.manageTax.taxAccount = '';
                    $scope.manageTax.acctName = '';
                }
            });

            if (taxTypeId1 == 11) {
                $('#salesType').show();
                $('#purchaseType').hide();
                $('#serviceType').hide();
            } else if (taxTypeId1 == 12) {
                $('#purchaseType').show();
                $('#salesType').hide();
                $('#serviceType').hide();
            } else if (taxTypeId1 == 13) {
                $('#serviceType').show();
                $('#purchaseType').hide();
                $('#salesType').hide();
            }
        };

        
        
        
        $http.get('app/exchangerate/getCurrencyList').success(function(datas) {
            $scope.currencyList =datas.currencyList;
            console.log("$scope.currencyList::::::::::::::::::::::::::::::");
            console.log($scope.currencyList);
        });
        
        
        
        
        // manageTax.subTaxId
        $scope.isSubTaxPercentage = false;
        $scope.loadChildTaxDetails = function() {
            $scope.$watch("manageTax.subTaxId", function(newValue, oldValue) {
                if (newValue != "" && newValue != undefined && newValue != null) {
                    $http.get('/hospital/accounts/manageTax/getChildTaxDetails?subTaxId=' + newValue).success(function(data) {
                        if (data.manageTax.subTaxMethod == "Percentage") {

                            $scope.subTaxMethod = data.manageTax.subTaxMethod;
                            $scope.subTaxValue = data.manageTax.subTaxPercentage;
                            $scope.isSubTaxPercentage = true;
                        } else if (data.manageTax.subTaxMethod == "Fixed Amount") {
                            $scope.subTaxMethod = data.manageTax.subTaxMethod;
                            $scope.subTaxValue = data.manageTax.subTaxAmount;
                            $scope.isSubTaxPercentage = false;
                        }
                    }).error(function(datas) {
                    });
                } else {

                }
            });
        }
        // Top find which object Property is Updated
        var manageTaxObj = angular.copy($scope.manageTax, manageTaxObj);
        var arrayOfValues = Object.keys(manageTaxObj);
        $scope.checkWhichVariableHasUpdated = function(watchGroupList, newValuesObj, oldValuesObj) {
            var _lastUpdatedValue = null;
            angular.forEach(watchGroupList, function(value) {
                if (newValuesObj[value] != oldValuesObj[value])
                    _lastUpdatedValue = value;
            });
            $scope.selectedObj = newValuesObj;
            return _lastUpdatedValue;
        };

        // To load Dependent DropDown
        $scope.loadDropDown = function(changedVariable) {
            switch (changedVariable) {
            case "subTaxId": // Child Tax Dropdown
                $scope.loadChildTaxDetails();
                break;
            }
        };

        // To watch a Object Collection
        $scope.$watchCollection('manageTax', function(newVal, oldVal) {
            if (newVal != undefined) {
                var last_changed = $scope.checkWhichVariableHasUpdated(arrayOfValues, newVal, oldVal);
                if (angular.isDefined(last_changed) && last_changed != null) {
                    $scope.loadDropDown(last_changed);
                }
            }
        }, true);

        // Save functionality
        $scope.save = function(manageTaxForm, manageTax) {
            if (new validationService().checkFormValidity($scope.manageTaxForm)) {
                var dosk = $('#code').val();
                
                
                $http.post("/hospital/accounts/manageTax/save", manageTax).success(function(response) {
                    if (response.success) {
                        logger.logSuccess("Saved Successfully!");
                        $state.go("app.finance.controlscreen.taxcharges");
                    } else {
                        logger.logError(response.errors[0]);
                    }
                });
            } else {
                toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.manageTaxForm.$validationSummary), 5500, 'trustedHtml');
            }
        };
        
        
        
        
//        if (new validationService().checkFormValidity($scope.SubGroupAccountForm)) {
//            if (accountHeadData.edit == false) {
//                var acctHeadNameExists = $scope.checkUniqueName(accountHeadData.accountHeadName);
//                if(acctHeadNameExists)
//                    toaster.pop('error', "Account Head Name Already Exists..!");
//                else
//                    $scope.save(accountHeadData);
//            }else{
//                $scope.save(accountHeadData);
//            }
//        } else {
//            toaster.pop('error', "Please fill the required fields", 
//                    logger.getErrorHtmlNew($scope.SubGroupAccountForm.$validationSummary), 5500, 'trustedHtml');
//        }

        // Edit functionality
        var taxId = $location.search().taxId;
        if (taxId == undefined || taxId == null || taxId == "") {
            $scope.edit = false;
        } else {
            $scope.edit = true;
            $http.post("/hospital/accounts/manageTax/edit", taxId).success(function(response) {
                if (response) {
                    console.log(response);
                    $scope.manageTax = response;
                    $scope.manageTax.taxMethodId = response.taxMethod;
//                    if (response.taxAccount != null)
//                        $scope.manageTax.taxAccount = response.taxAccount;
//                    $scope.loadChildTaxDetails();
//                    $scope.focusTypes(response.taxTypeId);
                }
            }).error(function(data) {
                logger.logError("Unable to fetch");
            });

        }

        // Update functionality
        $scope.update = function(manageTaxForm, manageTax) {

            if (new validationService().checkFormValidity($scope.manageTaxForm)) {
                $http.post('/hospital/accounts/manageTax/update', manageTax).success(function(result) {
                    if (result == true) {
                        logger.logSuccess("Updated Successfully!");
                        $state.go('app.finance.controlscreen.taxcharges');
                    } else {
                        logger.logError("Error In Update!");
                    }
                }).error(function(result) {
                });

            } else {
                toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.manageTaxForm.$validationSummary), 5500, 'trustedHtml');
            }
        };

        // Cancel functionality
        $scope.cancel = function() {
            $state.go("app.finance.controlscreen.taxcharges");
        };

        $scope.onChangeNumber = function(num) {
            num = num.replace(/[^0-9 .]/g, '');
            $('#taxMethodAmount').val(num);
            return num;
        }

        // Reset functionality
        $scope.reset = function(manageTaxForm) {
            if ($scope.manageTax.edit != true) {
                $scope.manageTax.code = '';
                $scope.manageTax.taxName = '';
                $scope.manageTax.taxMethodId = '';
                $scope.manageTax.taxMethodAmount = '';
                $scope.manageTax.taxTypeId = '';
                $scope.manageTax.taxAccount = '';
                $scope.manageTax.isactive = false;
                $scope.onchange2();
                $scope.typeList();
                $('#salesType').show();
                $('#purchaseType').hide();
                $('#serviceType').hide();
            } else {
                $http.post("/hospital/accounts/manageTax/edit", $scope.manageTax.taxId).success(function(response) {
                    $scope.manageTax = response;
                    $scope.onchange1(response.taxMethodId);
                    $scope.focusTypes(response.taxTypeId);
                });
            }
        };


});