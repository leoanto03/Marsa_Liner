'use strict';
app.controller('miscellaneousApproveAddCtrl', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, validationService, toaster, $controller, $stateParams, $filter, $timeout) {

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;

    $scope.cancel = function() {
        $location.path("/operations/voyage/miscellaneousapprove");
    };

    $scope.vesselList = [];
    $scope.voyageList = [];
    $scope.portList = [];
    $scope.expenseList = [];
    $scope.currencyList = [];

    $scope.miscellaneousApprove = {
        vesselCode : '',
        voyageCode : '',
        portCode : '',
        expenseCode : '',
        bcAmount : '',
        currencyCode : '',
        exchangeRate : '',
        tcAmount : '',
        files : []
    };

    $scope.getDropdownvalue = function() {
        $http.get('app/miscellaneousApprove/getVesselList').success(function(datas) {
            $scope.vesselList = datas.vesselList;
        });
    }
    $scope.getDropdownvalue();

    $scope.$watch('miscellaneousApprove.vesselCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/miscellaneousApprove/getVoyageList?vesselCode=' + newValue).success(function(datas) {
                $scope.voyageList = datas.getVoyageList;
            }).error(function(data) {

            });
        }
    });

    $scope.$watch('miscellaneousApprove.voyageCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/miscellaneousApprove/getPortList?voyageCode=' + newValue).success(function(datas) {
                $scope.portList = datas.getPortList;
            }).error(function(data) {

            });
        }
    });


/*{
        "id" : "Re-Stow Cost",
        "text" : "Re-Stow Cost"
    },*/

    $scope.expenseList = [  {
        "id" : "ITT Cost",
        "text" : "ITT Cost"
    } ];

    $http.get('app/exchangerate/getCurrencyList').success(function(datas) {
        $scope.currencyList = datas.currencyList;
    }).error(function(datas) {
        logger.logError("Error Please Try Again");
    });
    
    $scope.$watch('miscellaneousApprove.currencyCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/getExchangeRateWithCurrencyByMaxDate?currencyCode=' + newValue).success(function(data) {
                if (data.success) {
                    $scope.miscellaneousApprove.exchangeRate = data.exchangeRate;
                    $scope.miscellaneousApprove.fromCurrency = data.fromCurrency;
                    $scope.miscellaneousApprove.toCurrency = data.toCurrency;
                }
            }).error(function(data) {
            });

        }
    });
    
    $scope.calculateExchageRateHdr = function(excahgerate) {
        if (excahgerate > 0) {
            if(parseFloat(excahgerate) < $scope.miscellaneousApprove.fromCurrency || parseFloat(excahgerate) > $scope.miscellaneousApprove.toCurrency){
                logger.logError("Please Enter Exchange Rate Between "+$scope.miscellaneousApprove.fromCurrency+" and "+
                        $scope.miscellaneousApprove.toCurrency);       
                $scope.miscellaneousApprove.exchangeRate=0;
            }
            else{
            if (isNaN(parseFloat($scope.miscellaneousApprove.tcAmount, 10))) {
                if (isNaN(parseFloat($scope.miscellaneousApprove.bcAmount, 10))) {
                    var bcAmt = Math.floor(((isNaN(parseFloat($scope.miscellaneousApprove.tcAmount, 10)) ? 0 : $scope.miscellaneousApprove.tcAmount) / parseFloat(excahgerate)) * 100) / 100;
                    var tcAmt = Math.floor(((isNaN(parseFloat($scope.miscellaneousApprove.bcAmount, 10)) ? 0 : $scope.miscellaneousApprove.bcAmount) * parseFloat(excahgerate)) * 100) / 100;

                    $scope.miscellaneousApprove.tcAmount = parseFloat(tcAmt).toFixed(2);
                    $scope.miscellaneousApprove.bcAmount = parseFloat(bcAmt).toFixed(2);
                } else {
                    var tcAmt = Math.floor(((isNaN(parseFloat($scope.miscellaneousApprove.bcAmount, 10)) ? 0 : $scope.miscellaneousApprove.bcAmount) * parseFloat(excahgerate)) * 100) / 100;
                    $scope.miscellaneousApprove.tcAmount = parseFloat(tcAmt).toFixed(2);
                }
            } else {
                var bcAmt = Math.floor(((isNaN(parseFloat($scope.miscellaneousApprove.tcAmount, 10)) ? 0 : $scope.miscellaneousApprove.tcAmount) / parseFloat(excahgerate)) * 100) / 100;
                $scope.miscellaneousApprove.bcAmount = parseFloat(bcAmt).toFixed(2);
            }
        }
        } else {
            $scope.miscellaneousApprove.bcAmount = parseFloat(0).toFixed(2);
        }
    }
    
    $scope.tcToBcHdrAmtCalculation = function(tcAmount) {
        if (tcAmount != undefined && tcAmount != 0 && tcAmount != '') {
            if ($scope.miscellaneousApprove.exchangeRate != undefined && $scope.miscellaneousApprove.exchangeRate != 0 && $scope.miscellaneousApprove.exchangeRate != "") {
                var bcAmt = Number((parseFloat(tcAmount) / $scope.miscellaneousApprove.exchangeRate));
                $scope.miscellaneousApprove.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            } else {
                $scope.miscellaneousApprove.exchangeRate = 1;
                var bcAmt = Number((parseFloat(tcAmount) / $scope.miscellaneousApprove.exchangeRate));
                $scope.miscellaneousApprove.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
                $scope.calculateExchageRateHdr($scope.miscellaneousApprove.exchangeRate);
            }
        }
    }
    
    $scope.bcToTcHdrAmtCalculation = function(bcAmount) {
        if (bcAmount != undefined && bcAmount != 0 && bcAmount != '') {
            if ($scope.miscellaneousApprove.tcAmount != undefined && $scope.miscellaneousApprove.tcAmount != 0 && $scope.miscellaneousApprove.tcAmount != "") {
                var tcAmount = Number((parseFloat(bcAmount) * $scope.miscellaneousApprove.exchangeRate));
                $scope.miscellaneousApprove.tcAmount = parseFloat($scope.checkIsNaN(tcAmount)).toFixed(2);
            } else if ($scope.miscellaneousApprove.exchangeRate != undefined && $scope.miscellaneousApprove.exchangeRate != 0 && $scope.miscellaneousApprove.exchangeRate != "") {
                var tcAmount = Number((parseFloat(bcAmount) * $scope.miscellaneousApprove.exchangeRate));
                $scope.miscellaneousApprove.tcAmount = parseFloat($scope.checkIsNaN(tcAmount)).toFixed(2);
            } else {
                row.exchangeRate = 1;
                var bcAmount = Number((parseFloat(bcAmount) * $scope.miscellaneousApprove.exchangeRate));
                $scope.miscellaneousApprove.tcAmount = parseFloat($scope.checkIsNaN(bcAmount)).toFixed(2);
            }
        }
    }
    
    $scope.checkIsNaN = function(value) {
        if (isNaN(value))
            value = 0
        return value;
    }

    $scope.reset = function() {
        $scope.miscellaneousApprove = {
            vesselCode : '',
            voyageCode : '',
            portCode : '',
            expenseCode : '',
            bcAmount : '',
            currencyCode : '',
            exchangeRate : '',
            tcAmount : ''
        };
    }

    $scope.validate = function(miscellaneousApproveAddForm, miscellaneousApprove, miscellaneousApproveValidateData) {
        if (new validationService().checkFormValidity($scope.miscellaneousApproveAddForm)) {
            if ($scope.miscellaneousApprove.files.length > 0) {
                $scope.save(miscellaneousApprove);
            } else {
                logger.logError("The Supporting File is not uploaded.");
            }
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.miscellaneousApproveAddForm.$validationSummary), 555000, 'trustedHtml');
        }
    }

    $scope.save = function(miscellaneousApprove) {
        $http.post('app/miscellaneousApprove/saveMiscApprove', $scope.miscellaneousApprove).success(function(data) {
            if (data.success && data.message == "") {
                logger.logSuccess("Saved Successfully..!");
                var miscNo = data.miscNo;
                if ($scope.files.length > 0) {
                    angular.forEach($scope.files, function(files, index) {
                        var frmData = new FormData();
                        frmData.append("file", files);
                        frmData.append("quotation", miscNo);
                        $.ajax({
                            type : "POST",
                            url : "app/miscellaneousApprove/saveuploadfile",
                            data : frmData,
                            contentType : false,
                            processData : false,
                            success : function(result) {
                                logger.logSuccess("Created successfully!");
                                $state.go('app.operations.voyage.miscellaneousapprove');
                                $state.reload();
                            }
                        });
                    });
                }
                $state.go('app.operations.voyage.miscellaneousapprove');
            } else if (data.message != "") {
                logger.logError(data.message);
            } else {
                logger.logError("Not Saved!!");
            }
        });
    }

    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
        $timeout(function() {
            $scope.miscellaneousApprove.addblock = false;
        }, 100);
    }

    $scope.files = [];
    $scope.adduploadfiles = function() {
        $scope.miscellaneousApprove.addblock = true;
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.miscellaneousApprove.files, {
                filename : $scope.excelfile.name
            }, true);
        }

        var file = $scope.excelfile.name.split('.').pop();
        var ext = 'msg,pdf,txt,xls,xlsx,zip,xps,docx,doc,jpeg,png,jpg,MSG,PDF,TXT,XLS,XLSX,ZIP,XPS,DOCX,DOC,JPEG,PNG,JPG';
        if (!ext.includes(file)) {
            logger.logError("Please upload correct file extension name is irrelevant.File name -" + '\n' + '\'' + $scope.excelfile.name + '\'');
            $scope.miscellaneousApprove.files = [];
            $scope.excelfile.name = '';
            $scope.excelfile = '';
        }
        if (obj != undefined && obj.length > 0) {
            logger.logError($scope.excelfile.name + " same file already added");
        } else {
            var frmData = new FormData();
            frmData.append("file", $scope.excelfile);
            $.ajax({
                type : "POST",
                url : "app/commonUtility/validateFile",
                data : frmData,
                contentType : false,
                processData : false,
                success : function(result) {
                    if (!result.success) {
                        logger.logError(result.message);
                    } else {
                        $timeout(function() {
                            $scope.files.push($scope.excelfile);
                            $scope.miscellaneousApprove.files.push({
                                filename : $scope.excelfile.name,
                                filepath : '',
                                invoiceno : ''
                            });
                        }, 1000);
                    }
                }
            });

        }

    }

    $scope.deleteuploadfiles = function(filename) {
        $scope.tempfiles = [];
        $scope.tempfilename = [];
        angular.forEach($scope.files, function(row, index) {
            if (filename != row.name) {
                $scope.tempfiles.push(row);
            }

        });

        angular.forEach($scope.miscellaneousApprove.files, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });

        $timeout(function() {
            $scope.miscellaneousApprove.addblock = false;
        }, 100);
        $scope.files = $scope.tempfiles;
        $scope.miscellaneousApprove.files = $scope.tempfilename;

    }

    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }

});