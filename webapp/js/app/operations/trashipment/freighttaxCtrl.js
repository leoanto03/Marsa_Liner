/**
 * 
 */'use strict';

app.controller('freighttaxAddCtrl', function($scope, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, $controller, ngDialog) {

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
        rate : '1',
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
    
    $scope.rateControlValidate = {
        isEdit : false,
        rEdit : false
    };


    $scope.cancel = function() {
        $state.go('app.finance.controlscreen.freighttax');
    };

    $scope.reset = function() {
        $scope.rateControlData.fromdate = data.fromdate;
        $scope.rateControlData.todate = data.todate;
    };
    $scope.loadlist = [];

    $scope.loadlist.push('TRANSHIPMENT');
    $scope.loadlist.push('REGULAR');



    $scope.save = function(rateControlAddForm, rateControlData, rateControlValidate) {
	
	logger.clearNew();

        var isValid = true;
        var warningMsg = "";

        var addRowData = rateControlData;
        var rateControlList = $scope.displayedCollection;

        var objWholeData = {
            'pol' : rateControlData.pol,
            'pod' : rateControlData.pod,
            'fromdate' : rateControlData.fromdate,
            'todate' : rateControlData.todate,
            'currency' : rateControlData.currency,
            'rate' : rateControlData.rate,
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

        if ($scope.rateControlData.rate == '') {
            warningMsg += "<li>Please Enter Rate!</li>";
            isValid = false;
        }


        if (isValid) {
	 $http.post('app/freightTaxTariff/CheckAgfDateRange',rateControlData).success(function(result) {
                    debugger;
                    if (result==true) {

            var myURL = 'app/freightTaxTariff/add';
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
                    $state.go('app.finance.controlscreen.freighttax');
                } else {
                    logger.logErrorNew("Not Saved!");
                }
            }).error(function(data) {
                logger.logErrorNew("Not Saved!");
            });
             } else {
               logger.logErrorNew("Already Freight tax Tariff exists with Eneterd From_Dt & To_Dt dates !");
           		}
			}).error(function(result) {
       			});
        } else {
            logger.logErrorNew("\n" + warningMsg);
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
	logger.clearNew();
        if (pod != null && pol != null && pod != "" && pol != "") {
            if (pod == pol) {
                logger.logErrorNew("POL and POD names should be different");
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

app.controller('freighttaxEditCtrl', function($scope, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {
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
        rateType : '',
        loadType : '',
        currency : '',
        rate : '1',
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
        var url = 'app/freightTaxTariff/getEditList?rateControlCode=' + selectedRateControlCode;
        $http.get(url).success(function(result) {
            $scope.rateControlData.rateControlCode = result.lratecontrol[0].rateControlCode;
            $scope.rateControlData.pol = result.lratecontrol[0].pol;
            $scope.rateControlData.pod = result.lratecontrol[0].pod;
            $scope.rateControlData.fromdate = result.lratecontrol[0].fromdate;
            $scope.rateControlData.todate = result.lratecontrol[0].todate;
            $scope.rateControlData.currency = result.lratecontrol[0].currency;
            $scope.rateControlData.rate = result.lratecontrol[0].rate;
            $scope.containerTypeList = result.lratecontrol[0].lratecontrol;

        }).error(function(result) {
            logger.logError("Error Please Try Again");
        });
    }

    $scope.getRateControlEditData(selectedRateControlCode);


    $scope.FetchEditContainerType = function() {
        $http.get('app/otherPortCost/getContainerTypeList').success(function(data) {
            $scope.containerTypeList = data.listRateControlBean;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }

    $scope.cancel = function() {
        $scope.rateControlData = angular.copy($scope.rateControlDataClear);
        $state.go('app.finance.controlscreen.freighttax');
    }

    $scope.save = function(rateControlAddForm, rateControlData, rateControlValidate) {
		logger.clearNew();
        var isValid = true;
        var warningMsg = "";

        var addRowData = rateControlData;

        var rateControlList = $scope.displayedCollection;

        var objWholeData = {
            'pol' : rateControlData.pol,
            'pod' : rateControlData.pod,
            'fromdate' : rateControlData.fromdate,
            'todate' : rateControlData.todate,
            'currency' : rateControlData.currency,
            'rate' : rateControlData.rate,
            'rateControlCode' : selectedRateControlCode,
            'lratecontrol' : rateControlList,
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

        if ($scope.rateControlData.exchangeRate == '') {
            warningMsg += "<li>Please Enter Rate!</li>";
            isValid = false;
        }

        if (isValid) {

            var myURL = 'app/freightTaxTariff/update';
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
                    $state.go('app.finance.controlscreen.freighttax');
                } else {
                    logger.logErrorNew("Not Updated!");
                }
            }).error(function(data) {
                logger.logErrorNew("Not Updated!");
            });

        } else {
            logger.logErrorNew("\n" + warningMsg);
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

app.controller('freighttaxViewCtrl', function($scope, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {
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
        var url = 'app/freightTaxTariff/getEditList?rateControlCode=' + selectedRateControlCode;
        $http.get(url).success(function(result) {
            $scope.rateControlData.rateControlCode = result.lratecontrol[0].rateControlCode;
            $scope.rateControlData.pol = result.lratecontrol[0].pol;
            $scope.rateControlData.pod = result.lratecontrol[0].pod;
            $scope.rateControlData.fromdate = result.lratecontrol[0].fromdate;
            $scope.rateControlData.todate = result.lratecontrol[0].todate;
            $scope.rateControlData.currency = result.lratecontrol[0].currency;
            $scope.rateControlData.rate = result.lratecontrol[0].rate;
            $scope.containerTypeList = result.lratecontrol[0].lratecontrol;

        }).error(function(result) {
            logger.logError("Error Please Try Again");
        });
    }

    $scope.getRateControlEditData(selectedRateControlCode);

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
        $state.go('app.finance.controlscreen.freighttax');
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
