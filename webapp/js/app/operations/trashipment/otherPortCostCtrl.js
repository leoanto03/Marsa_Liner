/**
 * 
 */'use strict';

app.controller('otherPortCostAddCtrl', function($scope, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, $controller, ngDialog) {

    var maybeObject = {};
    maybeObject = sharedProperties.getObject();

    $scope.containerTypeList = [];
    $scope.currencyList = [];
    
    $scope.hideBreadcrumb=true;

    $scope.containerTypeList = maybeObject.listRateControlBean;

    $scope.rateControlDataClear = {};
    $scope.rateControlData = {
        pol : '',
        pod : '',
        todate : '',
        fromdate : '',
        rateType : 'Both',
        loadType : 'Both',
        currency : '',
        exchangeRate : '1',
        stack : ''
    };

    $scope.stackList = [
        {id: 'IWS', text: 'IWS'},
        {id: 'MARSALINER', text: 'MARSALINER'}
      ];
    
    $scope.getDropdownValue = function() {
        $http.get('app/exchangerate/getCurrencyList').success(function(datas) {
            $scope.currencyList = datas.currencyList;
        }).error(function(data) {
        });

    }
    $scope.getDropdownValue();

    $scope.checked = false;

    $('#fromdate').datetimepicker({
        format: 'DD/MM/YYYY', 
        pickTime: false,
    });
    $('#todate').datetimepicker({
        format: 'DD/MM/YYYY', 
        pickTime: false,
    });
    $scope.rateControlValidate = {
        isEdit : false,
        rEdit : false
    };

    $scope.typelist = [];

    $scope.typelist.push('TERMINAL STEVEDORE');
    $scope.typelist.push('Tally');
    $scope.typelist.push('AGENCY CRC');
    $scope.typelist.push('Lashing');
    $scope.typelist.push('Import Empty Lift on Charge');
    $scope.typelist.push('IPA STEVEDORING');
    $scope.typelist.push('ITT CHARGES'); // ADDED BY SUNDAR FOR ITT CHARGES (ITT Charge - Lanka CICT/SAGT)
    $scope.typelist.push('LASHING/UNLASHING'); // ADDED BY SUNDAR FOR DARDANELLES (Suez canal transit / Dardanelles / Lashing & Unlashing / MIsc cost)
    $scope.typelist.push('DARDANELLES'); // ADDED BY SUNDAR FOR DARDANELLES (Suez canal transit / Dardanelles / Lashing & Unlashing / MIsc cost)
    $scope.typelist.push('PORT CHANGE CHARGE'); // ADDED BY SUNDAR FOR PORT CHANGE CHARGE (Port tariff - THLCH _ PCC)
    $scope.typelist.push('STATE AGENT EMPTY MONITORING'); // ADDED BY SUNDAR FOR STATE AGENT EMPTY MONITORING (TARIFF UPDATE AT IRAQ PORT)
    $scope.typelist.push('Re-StowCost(budget)'); // ADDED BY Mohamed riyas FOR RE-STOW COST APPROVAL THROUGH SYSTEM ----GFSTKT06022025570
	 $scope.typelist.push('T/S COST FOR PRIVATE VENDOR'); // ADDED BY MOHAMED RIYAS FOR T/S COST FOR PRIVATE VENDOR (TALLY NEW Request - KEMBA - TT2500162)

    $scope.rateControlDataClear = angular.copy($scope.rateControlData);

    $scope.cancelRateControl = function() {
        $scope.rateControlData = angular.copy($scope.rateControlDataClear);
        $state.go('app.salesmarketing.pricing.ratecontrol.ratecontrolList');
    }

    $scope.cancel = function() {
        $state.go('app.finance.controlscreen.otherPortCost');
    };

    $scope.reset = function() {
        $scope.rateControlData.fromdate = data.fromdate;
        $scope.rateControlData.todate = data.todate;
    };
    $scope.loadlist = [];

    $scope.loadlist.push('TRANSHIPMENT');
    $scope.loadlist.push('REGULAR');

    $scope.getCalc = function(index, rate) {

        console.log($scope.rateControlData.exchangeRate);
        console.log(rate);

        $scope.displayedCollection[index].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);

        if (index == 1) {

            $scope.displayedCollection[2].rate = rate;
            $scope.displayedCollection[2].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);

        } else if (index == 3) {
            $scope.displayedCollection[6].rate = rate;
            $scope.displayedCollection[8].rate = rate;
            $scope.displayedCollection[12].rate = rate;

            $scope.displayedCollection[6].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[8].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[12].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);

        } else if (index == 4) {
            $scope.displayedCollection[5].rate = rate;
            $scope.displayedCollection[7].rate = rate;
            $scope.displayedCollection[9].rate = rate;
            $scope.displayedCollection[13].rate = rate;

            $scope.displayedCollection[5].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[7].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[9].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[13].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);

        }

    };

    $scope.getCalcAed = function(index, rateaed) {

        $scope.displayedCollection[index].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);

        if (index == 1) {

            $scope.displayedCollection[2].rateaed = rateaed;
            $scope.displayedCollection[2].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);

        } else if (index == 3) {
            $scope.displayedCollection[6].rateaed = rateaed;
            $scope.displayedCollection[8].rateaed = rateaed;
            $scope.displayedCollection[12].rateaed = rateaed;

            $scope.displayedCollection[6].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[8].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[12].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);

        } else if (index == 4) {
            $scope.displayedCollection[5].rateaed = rateaed;
            $scope.displayedCollection[7].rateaed = rateaed;
            $scope.displayedCollection[9].rateaed = rateaed;
            $scope.displayedCollection[13].rateaed = rateaed;

            $scope.displayedCollection[5].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[7].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[9].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[13].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);

        }

    };

    $scope.exchagerateCalc = function() {
        for ( var i = 0; i < 14; i++) {
            $scope.displayedCollection[i].rateaed = (parseFloat($scope.displayedCollection[i].rate) * $scope.rateControlData.exchangeRate).toFixed(2);
        }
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

    $scope.save = function(rateControlAddForm, rateControlData, rateControlValidate) {

        var isValid = true;
        var warningMsg = "";

        $scope.rateControlData.fromdate = $('#fromdate').val();
        $scope.rateControlData.todate = $('#todate').val();

        var addRowData = rateControlData;
        var rateControlList = $scope.displayedCollection;

        var objWholeData = {
            'pol' : rateControlData.pol,
            'pod' : rateControlData.pod,
            'fromdate' : rateControlData.fromdate,
            'todate' : rateControlData.todate,
            'rateType' : rateControlData.rateType,
            'loadType' : rateControlData.loadType,
            'currency' : rateControlData.currency,
            'exchangeRate' : rateControlData.exchangeRate,
            'lratecontrol' : rateControlList,
            'stack' : rateControlData.stack,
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

        if ($scope.rateControlData.exchangeRate == '') {
            warningMsg += "<li>Please Enter Exchange Rate!</li>";
            isValid = false;
        }

        if ($scope.rateControlData.exchangeRate == '') {
            warningMsg += "<li>Please Enter Exchange Rate!</li>";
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

            var myURL = 'app/otherPortCost/add';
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
                    $state.go('app.finance.controlscreen.otherPortCost');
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
        $http.get('app/tsPortCost/getContainerTypeList').success(function(data) {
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
    $scope.algorithmView = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'algorithmModal',
            scope : $scope,
            controller : $controller('algorithmModalCtrl', {
                $scope : $scope
            })
        });
    }
});

app.controller('algorithmModalCtrl', function($scope, $http, ngDialog, logger, $location) {

    $scope.closeHelpDialog = function() {
        ngDialog.close();
    };
});

app.controller('otherPortCostEditCtrl', function($scope, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {
    var path = $location.path();
    var splitPath = path.split("/");
    var selectedRateControlCode = splitPath[splitPath.length - 1];

    $scope.rateControlDataClear = {};

    $scope.rateControlValidate = {
        isEdit : true,
        rEdit : true
    }


    $('#fromdate').datetimepicker({
        format: 'DD/MM/YYYY', 
        pickTime: false,
    });
    $('#todate').datetimepicker({
        format: 'DD/MM/YYYY', 
        pickTime: false,
    });


    $scope.portList = [];

    $scope.rateControlData = {
        pol : '',
        pod : '',
        todate : '',
        fromdate : '',
        rateType : '',
        loadType : '',
        currency : '',
        exchangeRate : '1',
        stack : ''
    };

    $scope.currencyList = [];

    $scope.getDropdownValue = function() {
        $http.get('app/exchangerate/getCurrencyList').success(function(datas) {
            $scope.currencyList = datas.currencyList;
        }).error(function(data) {
        });

    }

    $scope.getDropdownValue();

    $scope.typelist = [];

    $scope.typelist.push('TERMINAL STEVEDORE');
    $scope.typelist.push('Tally');
    $scope.typelist.push('AGENCY CRC');
    $scope.typelist.push('Lashing');
    $scope.typelist.push('Import Empty Lift on Charge');
    $scope.typelist.push('IPA STEVEDORING');
    $scope.typelist.push('ITT CHARGES'); // ADDED BY SUNDAR FOR ITT CHARGES (ITT Charge - Lanka CICT/SAGT)
    $scope.typelist.push('LASHING/UNLASHING'); // ADDED BY SUNDAR FOR DARDANELLES (Suez canal transit / Dardanelles / Lashing & Unlashing / MIsc cost)
    $scope.typelist.push('DARDANELLES'); // ADDED BY SUNDAR FOR DARDANELLES (Suez canal transit / Dardanelles / Lashing & Unlashing / MIsc cost)
    $scope.typelist.push('PORT CHANGE CHARGE'); // ADDED BY SUNDAR FOR PORT CHANGE CHARGE (Port tariff - THLCH _ PCC)
    $scope.typelist.push('STATE AGENT EMPTY MONITORING'); // ADDED BY SUNDAR FOR STATE AGENT EMPTY MONITORING (TARIFF UPDATE AT IRAQ PORT)
    $scope.typelist.push('Re-StowCost(budget)'); // ADDED BY Mohamed riyas FOR RE-STOW COST APPROVAL THROUGH SYSTEM ----GFSTKT06022025570
    $scope.typelist.push('T/S COST FOR PRIVATE VENDOR'); // ADDED BY MOHAMED RIYAS FOR T/S COST FOR PRIVATE VENDOR (TALLY NEW Request - KEMBA - TT2500162)
    $scope.loadlist = [];

    $scope.loadlist.push('TRANSHIPMENT');
    $scope.loadlist.push('REGULAR');
    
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
        var url = 'app/otherPortCost/getRateControlEditList?rateControlCode=' + selectedRateControlCode;
        $http.get(url).success(function(result) {
            $scope.rateControlData.rateControlCode = result.lratecontrol[0].rateControlCode;
            $scope.rateControlData.pol = result.lratecontrol[0].pol;
            $scope.rateControlData.fromdate = result.lratecontrol[0].fromdate;
            $scope.rateControlData.todate = result.lratecontrol[0].todate;
            $scope.rateControlData.rateType = result.lratecontrol[0].rateType;
            $scope.rateControlData.loadType = result.lratecontrol[0].loadType;
            $scope.rateControlData.currency = result.lratecontrol[0].currency;
            $scope.rateControlData.exchangeRate = result.lratecontrol[0].exchangeRate;
            $scope.rateControlData.stack = result.lratecontrol[0].stack;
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
        $state.go('app.finance.controlscreen.otherPortCost');
    }

    $scope.getCalc = function(index, rate) {

        console.log($scope.rateControlData.exchangeRate);
        console.log(rate);

        $scope.displayedCollection[index].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);

        if (index == 1) {

            $scope.displayedCollection[2].rate = rate;
            $scope.displayedCollection[2].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);

        } else if (index == 3) {
            $scope.displayedCollection[6].rate = rate;
            $scope.displayedCollection[8].rate = rate;
            $scope.displayedCollection[12].rate = rate;

            $scope.displayedCollection[6].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[8].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[12].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);

        } else if (index == 4) {
            $scope.displayedCollection[5].rate = rate;
            $scope.displayedCollection[7].rate = rate;
            $scope.displayedCollection[9].rate = rate;
            $scope.displayedCollection[13].rate = rate;

            $scope.displayedCollection[5].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[7].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[9].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[13].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);

        }

    };

    $scope.getCalcAed = function(index, rateaed) {

        $scope.displayedCollection[index].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);

        if (index == 1) {

            $scope.displayedCollection[2].rateaed = rateaed;
            $scope.displayedCollection[2].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);

        } else if (index == 3) {
            $scope.displayedCollection[6].rateaed = rateaed;
            $scope.displayedCollection[8].rateaed = rateaed;
            $scope.displayedCollection[12].rateaed = rateaed;

            $scope.displayedCollection[6].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[8].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[12].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);

        } else if (index == 4) {
            $scope.displayedCollection[5].rateaed = rateaed;
            $scope.displayedCollection[7].rateaed = rateaed;
            $scope.displayedCollection[9].rateaed = rateaed;
            $scope.displayedCollection[13].rateaed = rateaed;

            $scope.displayedCollection[5].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[7].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[9].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[13].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);

        }

    };

    $scope.exchagerateCalc = function() {
        for ( var i = 0; i < 14; i++) {
            $scope.displayedCollection[i].rateaed = (parseFloat($scope.displayedCollection[i].rate) * $scope.rateControlData.exchangeRate).toFixed(2);
        }
    };

    $scope.save = function(rateControlAddForm, rateControlData, rateControlValidate) {

        var isValid = true;
        var warningMsg = "";

        var addRowData = rateControlData;

        var rateControlList = $scope.displayedCollection;

        $scope.rateControlData.fromdate = $('#fromdate').val();
        $scope.rateControlData.todate = $('#todate').val();

        var objWholeData = {
            'pol' : rateControlData.pol,
            'pod' : rateControlData.pod,
            'fromdate' : rateControlData.fromdate,
            'todate' : rateControlData.todate,
            'rateType' : rateControlData.rateType,
            'loadType': rateControlData.loadType,
            'currency' : rateControlData.currency,
            'exchangeRate' : rateControlData.exchangeRate,
            'rateControlCode' : selectedRateControlCode,
            'lratecontrol' : rateControlList,
            'stack' : rateControlData.stack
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
            warningMsg += "<li>Please Select POL!</li>";
            isValid = false;
        }
        /*
         * if($scope.rateControlData.pod == ''){ warningMsg+="<li>Please
         * Select POD!</li>"; isValid=false; }
         */

        if (isValid) {

            var myURL = 'app/otherPortCost/update';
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
                    $state.go('app.finance.controlscreen.otherPortCost');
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

app.controller('otherPortCostViewCtrl', function($scope, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {
    var path = $location.path();
    var splitPath = path.split("/");
    var selectedRateControlCode = splitPath[splitPath.length - 1];

    $scope.rateControlDataClear = {};

    $scope.rateControlValidate = {
        isEdit : true,
        rEdit : true
    }

    $('.datetimepick').datetimepicker({
        format : 'DD/MM/YYYY',
    });

    $scope.portList = [];

    $scope.rateControlData = {
        pol : '',
        pod : '',
        todate : '',
        fromdate : '',
        rateType : '',
        loadType : '',
        stack : ''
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
        var url = 'app/otherPortCost/getRateControlEditList?rateControlCode=' + selectedRateControlCode;
        $http.get(url).success(function(result) {
            $scope.rateControlData.rateControlCode = result.lratecontrol[0].rateControlCode;
            $scope.rateControlData.pol = result.lratecontrol[0].pol;
            // $scope.rateControlData.pod=result.lratecontrol[0].pod;
            $scope.rateControlData.fromdate = result.lratecontrol[0].fromdate;
            $scope.rateControlData.todate = result.lratecontrol[0].todate;
            $scope.rateControlData.rateType = result.lratecontrol[0].rateType;
            $scope.rateControlData.loadType = result.lratecontrol[0].loadType;
            $scope.rateControlData.currency = result.lratecontrol[0].currency;
            $scope.rateControlData.exchangeRate = result.lratecontrol[0].exchangeRate;
            $scope.rateControlData.stack = result.lratecontrol[0].stack;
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
        $state.go('app.finance.controlscreen.otherPortCost');
    }

    $scope.save = function(rateControlAddForm, rateControlData, rateControlValidate) {

        var isValid = true;
        var warningMsg = "";

        var addRowData = rateControlData;

        var rateControlList = $scope.displayedCollection;

        $scope.rateControlData.fromdate = $('#fromdate').val();
        $scope.rateControlData.todate = $('#todate').val();

        var objWholeData = {
            'pol' : rateControlData.pol,
            'pod' : rateControlData.pod,
            'fromdate' : rateControlData.fromdate,
            'todate' : rateControlData.todate,
            'rateControlCode' : selectedRateControlCode,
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
            warningMsg += "<li>Please Select POL!</li>";
            isValid = false;
        }
        /*
         * if($scope.rateControlData.pod == ''){ warningMsg+="<li>Please
         * Select POD!</li>"; isValid=false; }
         */

        if (isValid) {

            var myURL = 'app/otherPortCost/update';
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
                    $state.go('app.finance.controlscreen.otherPortCost');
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
