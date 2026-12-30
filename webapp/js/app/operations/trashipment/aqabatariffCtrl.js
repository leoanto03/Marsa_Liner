/**
 * 
 */'use strict';

app.controller('aqabatariffAddCtrl', function($scope, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, $controller, ngDialog) {

    var maybeObject = {};
    maybeObject = sharedProperties.getObject();

    $scope.containerTypeList = [];
    $scope.currencyList = [];
    
    $scope.hideBreadcrumb=true;

    $scope.containerTypeList = maybeObject.listRateControlBean;

    $scope.rateControlDataClear = {};
    
    $scope.typelist = [];

    $scope.typelist.push('Import');
    $scope.typelist.push('Export');
    
  /*  $scope.containertypetypelist = [];

    $scope.containertypetypelist.push('Both');
    $scope.containertypetypelist.push('WITHOUT EMPTY');
    $scope.containertypetypelist.push('WITH EMPTY');*/
    
     $scope.cusCategorytypelist = [];

    $scope.cusCategorytypelist.push('CAT B MLO');
    $scope.cusCategorytypelist.push('GENERAL');
    
    $scope.rateControlData = {
        pol : '',
        pod : '',
        todate : '',
        fromdate : '',
        type :'Import',
        currency : '',
        /*containertypew:'Both',*/
        cusCategory:''
    };
    
    $scope.getDropdownValue = function() {
        $http.get('app/exchangerate/getCurrencyList').success(function(datas) {
            $scope.currencyList = datas.currencyList;
        }).error(function(data) {
        });

    }
    $scope.getDropdownValue();

    $scope.checked = false;

    $scope.rateControlDataClear = angular.copy($scope.rateControlData);

    $scope.cancelRateControl = function() {
        $scope.rateControlData = angular.copy($scope.rateControlDataClear);
        $state.go('app.finance.controlscreen.aqabatariff');
    }

    $scope.cancel = function() {
        $state.go('app.finance.controlscreen.aqabatariff');
    };

    $scope.reset = function() {
        $scope.rateControlData.fromdate = data.fromdate;
        $scope.rateControlData.todate = data.todate;
    };
    

    $scope.getCalc = function(index, rate) {
        console.log(rate);
        $scope.displayedCollection[index].rateaed = rate;

    };

    $scope.checkPort = function() {
        console.log(rateControlData.pol);
        if (rateControlData.pol == "AEJE1" || rateControlData.pol == "AEJE2" || rateControlData.pol == "AEJE3") {
            console.log(rateControlData.pol);
            rateControlData.currency = 'AED';
        }
    };

    $scope.$watch('rateControlData.pol', function(newValue, oldValue) {
        console.log(oldValue);
        console.log(newValue);

        if (newValue == "AEJE1" || newValue == "AEJE2" || newValue == "AEJE3") {
            $scope.rateControlData.currency = 'AED';
        } else {
            $scope.rateControlData.currency = '';
        }

    });

    $scope.save = function(aqabaAddForm, rateControlData, rateControlValidate) {

        var isValid = true;
        var warningMsg = "";

        var addRowData = rateControlData;
        var rateControlList = $scope.displayedCollection;

        var objWholeData = {
            'pol' : rateControlData.pol,
            'pod' : rateControlData.pod,
            'fromdate' : rateControlData.fromdate,
            'todate' : rateControlData.todate,
            'type' : rateControlData.type,
            'currency' : rateControlData.currency,
            /*'containertypew' : rateControlData.containertypew,*/
            'cusCategory':rateControlData.cusCategory,
            'lratecontrol' : rateControlList
        };

          if ($scope.rateControlData.fromdate == '') {
            warningMsg = "<li>Please Enter From Date!</li>";
            isValid = false;
        }
        if ($scope.rateControlData.todate == '') {
            warningMsg += "<li>Please Enter To Date!</li>";
            isValid = false;
        }
        if ($scope.rateControlData.pol == '') {
            warningMsg += "<li>Please Select Port!</li>";
            isValid = false;
        }

        if ($scope.rateControlData.currency == '') {
            warningMsg += "<li>Please Select Currency!</li>";
            isValid = false;
        }
        
        if ($scope.rateControlData.cusCategory == '') {
            warningMsg += "<li>Please Select Customer Category!</li>";
            isValid = false;
        }


        if (rateControlData.pol == "AEJE1" || rateControlData.pol == "AEJE2" || rateControlData.pol == "AEJE3") {

            for ( var i = 0; i < 14; i++) {
                if (i == 1 || i == 2 || i == 4 || i == 5) {
                    if ($scope.displayedCollection[i].rateaed == 0.00 || $scope.displayedCollection[i].rateaed == 0) {
                        warningMsg = "<li>Please Enter values for D40, D45, M40, M45 Rates!</li>";
                        isValid = false;
                    }
                }
            }

        }

        /*
         * if($scope.rateControlData.pod == ''){ warningMsg+="<li>Please
         * Select POD!</li>"; isValid=false; }
         */

        if (isValid) {

            var myURL = 'app/aqabaTariff/add';
            $http({
                url : myURL,
                data : objWholeData,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }

            }).success(function(data) {
                if (data) {
                    logger.logSuccess("Saved successfully!");
                    $state.go('app.finance.controlscreen.aqabatariff');
                } else {
                    logger.logError("Not Saved!");
                }
            }).error(function(data) {
                logger.logError("Not Saved!");
            });

        } else {
            logger.logError("\n" + warningMsg);
            isValid = true;
        }

    }

    $scope.FetchContainerList = function() {
        $http.get('app/aqabaTariff/getContainerTypeList').success(function(data) {
            $scope.containerTypeList = data.listRateControlBean;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }

    $scope.getDropdownvalue = function() {
        $http.get('app/distance/getPort').success(function(datas) {
            console.log(datas.portList);
            $scope.polList = datas.portList;
            $scope.podList = datas.portList;
        });

    }

    $scope.getDropdownvalue();

    $scope.onChangeport = function(pod, pol) {

        if (pod != null && pol != null && pod != "" && pol != "") {
            if (pod == pol) {
                logger.logError("POL and POD names should be different");
            }
        } else {
        }
    };
    /*$scope.algorithmView = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'algorithmModal',
            scope : $scope,
            controller : $controller('algorithmModalCtrl', {
                $scope : $scope
            })
        });
    }*/
});

/*app.controller('algorithmModalCtrl', function($scope, $http, ngDialog, logger, $location) {

    $scope.closeHelpDialog = function() {
        ngDialog.close();
    };
});*/

app.controller('aqabatariffEditCtrl', function($scope, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {
    var path = $location.path();
    var splitPath = path.split("/");
    var selectedRateControlCode = splitPath[splitPath.length - 1];

    $scope.rateControlDataClear = {};

    $scope.rateControlValidate = {
        isEdit : true,
        rEdit : true
    }

  	$scope.typelist = [];

    $scope.typelist.push('Both');
    $scope.typelist.push('Import');
    $scope.typelist.push('Export');

    $scope.rateControlData = {
       pol : '',
        pod : '',
        todate : '',
        fromdate : '',
        type :'',
        currency : '',
       /* containertypew:'',*/
        cusCategory : ''
    };

    $scope.currencyList = [];

    $scope.getDropdownValue = function() {
        $http.get('app/exchangerate/getCurrencyList').success(function(datas) {
            $scope.currencyList = datas.currencyList;
        }).error(function(data) {
        });

    }

    $scope.getDropdownValue();

    
    $scope.getDropdownEditvalue = function() {
        $http.get('app/distance/getPort').success(function(datas) {
            $scope.polList = datas.portList;
            $scope.podList = datas.portList;
            $scope.getRateControlEditData(selectedRateControlCode);
        });
    }

    $scope.getDropdownEditvalue();

    $scope.containerTypeList = [];

    $scope.getRateControlEditData = function(selectedRateControlCode) {
        var url = 'app/aqabaTariff/getEditList?rateControlCode=' + selectedRateControlCode;
        $http.get(url).success(function(result) {
            $scope.rateControlData.rateControlCode = result.lratecontrol[0].rateControlCode;
            $scope.rateControlData.pol = result.lratecontrol[0].pol;
             $scope.rateControlData.pod = result.lratecontrol[0].pod;
            $scope.rateControlData.fromdate = result.lratecontrol[0].fromdate;
            $scope.rateControlData.todate = result.lratecontrol[0].todate;
            $scope.rateControlData.type = result.lratecontrol[0].type;
            $scope.rateControlData.currency = result.lratecontrol[0].currency;
             /*$scope.rateControlData.containertypew = result.lratecontrol[0].containertypew; */
             $scope.rateControlData.cusCategory = result.lratecontrol[0].cusCategory;
            $scope.containerTypeList = result.lratecontrol[0].lratecontrol;

        }).error(function(result) {
            logger.logError("Error Please Try Again");
        });
    }

    $scope.getRateControlEditData(selectedRateControlCode);

    /*
     * $scope.onChangeport = function(pod, pol) {
     * 
     * if (pod != null && pol != null && pod != "" && pol != "") { if (pod ==
     * pol) { alert("POL and POD names should be different"); } } else { } };
     */

    $scope.FetchEditContainerType = function() {
        $http.get('app/otherPortCost/getContainerTypeList').success(function(data) {
            $scope.containerTypeList = data.listRateControlBean;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }

    $scope.cancel = function() {
        $scope.rateControlData = angular.copy($scope.rateControlDataClear);
        $state.go('app.finance.controlscreen.aqabatariff');
    }

     $scope.getCalc = function(index, rate) {
        console.log(rate);
        $scope.displayedCollection[index].rateaed = rate;

    };

    $scope.save = function(aqabaAddForm, rateControlData, rateControlValidate) {

       var isValid = true;
        var warningMsg = "";

        var addRowData = rateControlData;
        var rateControlList = $scope.displayedCollection;

        var objWholeData = {
            'pol' : rateControlData.pol,
            'pod' : rateControlData.pod,
            'fromdate' : rateControlData.fromdate,
            'todate' : rateControlData.todate,
            'type' : rateControlData.type,
            'currency' : rateControlData.currency,
            'rateControlCode' : selectedRateControlCode,
            /*'containertypew' : rateControlData.containertypew,*/
            'cusCategory' : rateControlData.cusCategory,
            'lratecontrol' : rateControlList
        };

          if ($scope.rateControlData.fromdate == '') {
            warningMsg = "<li>Please Enter From Date!</li>";
            isValid = false;
        }
        if ($scope.rateControlData.todate == '') {
            warningMsg += "<li>Please Enter To Date!</li>";
            isValid = false;
        }
        if ($scope.rateControlData.pol == '') {
            warningMsg += "<li>Please Select Port!</li>";
            isValid = false;
        }
        if ($scope.rateControlData.pod == '') {
            warningMsg += "<li>Please Select Port!</li>";
            isValid = false;
        }

        if ($scope.rateControlData.currency == '') {
            warningMsg += "<li>Please Select Currency!</li>";
            isValid = false;
        }

        if ($scope.rateControlData.type == '') {
            warningMsg += "<li>Please Select Type!</li>";
            isValid = false;
        }

        if (rateControlData.pol == "AEJE1" || rateControlData.pol == "AEJE2" || rateControlData.pol == "AEJE3") {

            for ( var i = 0; i < 14; i++) {
                if (i == 1 || i == 2 || i == 4 || i == 5) {
                    if ($scope.displayedCollection[i].rateaed == 0.00 || $scope.displayedCollection[i].rateaed == 0) {
                        warningMsg = "<li>Please Enter values for D40, D45, M40, M45 Rates!</li>";
                        isValid = false;
                    }
                }
            }

        }

        if (isValid) {

            var myURL = 'app/aqabaTariff/update';
            $http({
                url : myURL,
                data : objWholeData,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }

            }).success(function(data) {
                if (data) {
                    logger.logSuccess("Updated successfully!");
                    $state.go('app.finance.controlscreen.aqabatariff');
                } else {
                    logger.logError("Not Updated!");
                }
            }).error(function(data) {
                logger.logError("Not Updated!");
            });

        } else {
            logger.logError("\n" + warningMsg);
            isValid = true;
        }

    }

    $scope.FetchingValues = function(data) {
        if (data.$$hashKey == undefined) {
            $scope.rateControlData = angular.copy($scope.rateControlDataClear);
            $scope.rateControlValidate.isEdit = false;
        } else {
            $scope.rateControlData.rateControlCode = data.rateControlCode;
            $scope.rateControlValidate.isEdit = true;
        }
    }

});

/* View */

app.controller('aqabatariffViewCtrl', function($scope, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {
    var path = $location.path();
    var splitPath = path.split("/");
    var selectedRateControlCode = splitPath[splitPath.length - 1];

    $scope.rateControlDataClear = {};

    $scope.rateControlValidate = {
        isEdit : true,
        rEdit : true
    }


    $scope.portList = [];

    $scope.rateControlData = {
       pol : '',
        pod : '',
        todate : '',
        fromdate : '',
        type :'',
        currency : '',
        /*containertypew:'',*/
        cusCategory:''
        
    };

    $scope.typelist = [];

    $scope.typelist.push('Both');
    $scope.typelist.push('Load');
    $scope.typelist.push('Discharge');

    $scope.getDropdownEditvalue = function() {
        $http.get('app/distance/getPort').success(function(datas) {
            $scope.polList = datas.portList;
            $scope.podList = datas.portList;
            $scope.getRateControlEditData(selectedRateControlCode);
        });
    }

    $scope.getDropdownEditvalue();

    $scope.containerTypeList = [];
   $scope.getRateControlEditData = function(selectedRateControlCode) {
        var url = 'app/aqabaTariff/getEditList?rateControlCode=' + selectedRateControlCode;
        $http.get(url).success(function(result) {
            $scope.rateControlData.rateControlCode = result.lratecontrol[0].rateControlCode;
            $scope.rateControlData.pol = result.lratecontrol[0].pol;
             $scope.rateControlData.pod = result.lratecontrol[0].pod;
            $scope.rateControlData.fromdate = result.lratecontrol[0].fromdate;
            $scope.rateControlData.todate = result.lratecontrol[0].todate;
            $scope.rateControlData.type = result.lratecontrol[0].type;
            $scope.rateControlData.currency = result.lratecontrol[0].currency;
            /* $scope.rateControlData.containertypew = result.lratecontrol[0].containertypew;*/
             $scope.rateControlData.cusCategory = result.lratecontrol[0].cusCategory;
            $scope.containerTypeList = result.lratecontrol[0].lratecontrol;

        }).error(function(result) {
            logger.logError("Error Please Try Again");
        });
    }

    $scope.getRateControlEditData(selectedRateControlCode);

    $scope.onChangeport = function(pod, pol) {

        if (pod != null && pol != null && pod != "" && pol != "") {
            if (pod == pol) {
                alert("POL and POD names should be different");
            }
        } else {
        }
    };

    $scope.FetchEditContainerType = function() {
        $http.get('app/otherPortCost/getContainerTypeList').success(function(data) {
            $scope.containerTypeList = data.listRateControlBean;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }

    $scope.cancel = function() {
        $scope.rateControlData = angular.copy($scope.rateControlDataClear);
        $state.go('app.finance.controlscreen.aqabatariff');
    }


    $scope.FetchingValues = function(data) {
        if (data.$$hashKey == undefined) {
            $scope.rateControlData = angular.copy($scope.rateControlDataClear);
            $scope.rateControlValidate.isEdit = false;
        } else {
            $scope.rateControlData.rateControlCode = data.rateControlCode;
            $scope.rateControlValidate.isEdit = true;
        }
    }

});
