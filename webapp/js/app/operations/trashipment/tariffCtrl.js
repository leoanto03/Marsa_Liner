'use strict';

app.controller('tariffAddCtrl', function($scope, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, $controller, ngDialog,validationService,toaster) {

    
    $scope.hideBreadcrumb=true;

   /* $scope.getDropdownvalue = function() {
        $http.get('app/tariffs/getTariffs').success(function(datas) {
            $scope.tariffsList = datas;
        }).error(function(datas) {
        });
    }
    $scope.getDropdownvalue();*/
    
    $scope.isEdit = false;

    $scope.cancel = function() {
        $state.go('app.operations.transhipment.tariffs');
    };
    
    $scope.tariffData = {
            costId : '',
            pol : '',
            pod : '',
            m20 : '',
            m40 : '',
            m45 : '',
            d20 : '',
            d40 : '',
            d45 : '',
            r20 : '',
            r40 : '',
            oog20 : '',
            oog40 : '',
            imco20 : '',
            imco40 : '',
            flexi20 : '',
            flexi40 : '',
            di20 : '',
            di40 : '',
            stack : '',
            shipment : '',
            lType : '',
            cType : ''
        };   
     
    
    $scope.save = function(tariffsAddForm, tariffData) {

       if (new validationService().checkFormValidity($scope.tariffsAddForm)) {
            $http.post('app/tariffs/add', $scope.tariffData).success(function(result) {
                if (result.success) {
                    logger.logSuccess("Saved successfully!");
                    $state.go('app.operations.transhipment.tariffs');
                } else {
                    logger.logError(result.message);
                }
            }).error(function(result) {
                console.log("result" + result);
            });
        }

        else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.tariffsAddForm.$validationSummary), 555000, 'trustedHtml');
        }
    };
    
    $scope.getDropdownvalue = function() {
        $http.get('app/distance/getPort').success(function(datas) {
           // console.log(datas.portList);
            $scope.polList = datas.portList;  
            $scope.podList = datas.portList;
          });
    }
    
    $scope.getDropdownvalue();
    
    

});
    
    /*$scope.algorithmView = function() {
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
*/
    
    
   

app.controller('tariffEditCtrl', function($scope, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window,validationService,toaster) {
   
    $scope.isEdit = true;
  

    $scope.tariffData = {
            costId : '',
            pol : '',
            pod : '',
            m20 : '',
            m40 : '',
            m45 : '',
            d20 : '',
            d40 : '',
            d45 : '',
            r20 : '',
            r40 : '',
            oogr20 : '',
            oogr40 : '',
            imco20 : '',
            imco40 : '',
            flexi20 : '',
            flexi40 : '',
            di20 : '',
            di40 : '',
            stack : '',
            shipment : '',
            lType : '',
            cType : ''
            
        };
    
    
    $scope.tariffDataHideData={
            isEdit : true,
            costIdEdit:true,
    }

    $scope.getDropdownEditvalue = function() {
        $http.get('app/distance/getPort').success(function(datas) {
            $scope.polList = datas.portList;
            $scope.podList = datas.portList;
           // $scope.getTariffsEditData(selectedCostId);
        });
    }

    $scope.getDropdownEditvalue();
    
    $scope.update = function(tariffsAddForm, tariffData) {
        if (new validationService().checkFormValidity($scope.tariffsAddForm)) {
            var costId = $location.search().costId;
            $scope.tariffData.costId = costId;
            $http.post('app/tariffs/update',$scope.tariffData).success(function(result) {
                if (result) {
                    logger.logSuccess("Updated successfully!");
                    $state.go('app.operations.transhipment.tariffs');
                } else {
                    logger.logError("Already Exists!");
                }
            }).error(function(data) {
                console.log("data" + data);
            });
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.tariffsAddForm.$validationSummary), 555000, 'trustedHtml');
        }
    }

    $scope.isEdit = true;
    var cost = $location.search().costId;
    if (cost == undefined) {
        var pol = $scope.tariffData.pol;
        var pod = $scope.tariffData.pod;
        var m20 = $scope.tariffData.m20;
        var m40 = $scope.tariffData.m40;
        var m45 = $scope.tariffData.m45;
        var d20 = $scope.tariffData.d20;
        var d40 = $scope.tariffData.d40;
        var d45 = $scope.tariffData.d45;
        var r20 = $scope.tariffData.r20;
        var r40 = $scope.tariffData.r40;
        var oogr20 = $scope.tariffData.oogr20;
        var oogr40 = $scope.tariffData.oogr40;
        var imco20 = $scope.tariffData.imco20;
        var imco40 = $scope.tariffData.imco40;
        var flexi20 = $scope.tariffData.flexi20;
        var flexi40 = $scope.tariffData.flexi40;
        var di20 = $scope.tariffData.di20;
        var di40 = $scope.tariffData.di40;   
        var stack = $scope.tariffData.stack; 
        var shipment = $scope.tariffData.shipment; 
        var lType = $scope.tariffData.lType; 
        var cType = $scope.tariffData.cType; 
        $scope.tariffData.isEdit = false;
    } else {
        $http.post('app/tariffs/edit', cost).success(function(result) {

            if (result.isEdit == false) {
                logger.logError("Please Try Again");
            } else {
                //console.log("result");
                console.log(result);
                $scope.tariffData.costId = result.costId;
                $scope.tariffData.pol = result.pol;
                $scope.tariffData.pod = result.pod;
                $scope.tariffData.m20 = result.m20;
                $scope.tariffData.m40 = result.m40;
                $scope.tariffData.m45 = result.m45;
                $scope.tariffData.d20 = result.d20;
                $scope.tariffData.d40 = result.d40;
                $scope.tariffData.d45 = result.d45;
                $scope.tariffData.r20 = result.r20;
                $scope.tariffData.r40 = result.r40;
                $scope.tariffData.oogr20 = result.oogr20;
                $scope.tariffData.oogr40 = result.oogr40;
                $scope.tariffData.imco20 = result.imco20;
                $scope.tariffData.imco40 = result.imco40;
                $scope.tariffData.flexi20 = result.flexi20;
                $scope.tariffData.flexi40 = result.flexi40;
                $scope.tariffData.di20 = result.di20;
                $scope.tariffData.di40 = result.di40;
                $scope.tariffData.stack = result.stack;
                $scope.tariffData.shipment = result.shipment;
                $scope.tariffData.lType = result.lType;
                $scope.tariffData.cType = result.cType;
                $scope.tariffData.isEdit = true;
            }
        }).error(function(data) {
            console.log("data" + data);
        });
    }
    
    $scope.cancel = function() {
        $scope.tariffData = angular.copy($scope.tariffDataClear);
        $state.go('app.operations.transhipment.tariffs');
    }
    
    
    
});

/* View 

app.controller('tariffViewCtrl', function($scope, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {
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
        stack : '',
        shipment : ''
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
        var url = 'app/tariffs/getRateControlEditList?rateControlCode=' + selectedRateControlCode;
        $http.get(url).success(function(result) {
            $scope.rateControlData.rateControlCode = result.lratecontrol[0].rateControlCode;
            $scope.rateControlData.pol = result.lratecontrol[0].pol;
            // $scope.rateControlData.pod=result.lratecontrol[0].pod;
            $scope.rateControlData.fromdate = result.lratecontrol[0].fromdate;
            $scope.rateControlData.todate = result.lratecontrol[0].todate;
            $scope.rateControlData.rateType = result.lratecontrol[0].rateType;
            $scope.rateControlData.currency = result.lratecontrol[0].currency;
            $scope.rateControlData.exchangeRate = result.lratecontrol[0].exchangeRate;
            $scope.rateControlData.stack = result.lratecontrol[0].stack;
            $scope.rateControlData.shipment = result.lratecontrol[0].shipment;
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
        $http.get('app/tariffs/getContainerTypeList').success(function(data) {
            $scope.containerTypeList = data.listRateControlBean;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }

    $scope.cancel = function() {
        $scope.rateControlData = angular.copy($scope.rateControlDataClear);
        $state.go('app.operations.transhipment.tariffs');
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
            //'pod' : rateControlData.pod,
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
        
         * if($scope.rateControlData.pod == ''){ warningMsg+="<li>Please
         * Select POD!</li>"; isValid=false; }
         

        if (isValid) {

            var myURL = 'app/tariffs/update';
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
                    $state.go('app.operations.transhipment.tariffs');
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

});*/
