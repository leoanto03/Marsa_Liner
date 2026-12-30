'use strict';
app.controller('coastalCommissionAddCtrl', function($scope, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, validationService, toaster, $filter, $timeout) {
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;

    $scope.cancel = function() {
        $location.path("/controlscreen/coastalCommission");
    };

    $scope.vesselList = [];
    $scope.voyageList = [];
    $scope.coastalCommissionDetails = false;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.totalProvisionAmount = 0;

    $scope.coastalCommission = {
        vesselCode : '',
        voyageCode : '',
        allocationBeanList : [],
        totalProvisionAmount : '',
        totalActualAmount : '',
        files : []
    };

    $scope.getDropdownvalue = function() {
        $http.get('app/coastalCommission/getVesselList').success(function(datas) {
            $scope.vesselList = datas.vesselList;
        });
    }
    $scope.getDropdownvalue();

    $scope.$watch('coastalCommission.vesselCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/coastalCommission/getVoyageList?vesselCode=' + newValue).success(function(datas) {
                $scope.voyageList = datas.getVoyageList;
                $timeout(function() {
                    $('#voyage_code').multiselect('deselectAll', false);
                    $('#voyage_code').multiselect('updateButtonText');
                    $("#voyage_code").multiselect('rebuild');
                }, 2, false);
            }).error(function(data) {

            });
        }
    });

    $("#voyage_code").multiselect({
        maxHeight : 200,
        includeSelectAllOption : true,
        disableIfEmpty : true,
        enableCaseInsensitiveFiltering : true,
        onDropdownHide : function(event) {

        }
    });

    $("#multiselect-button").addClass("width_100 input-sm line-height-5");

    $scope.validate = function(coastalCommissionAddForm, coastalCommission, coastalCommissionValidateData) {
		logger.clearNew();
        if (new validationService().checkFormValidity($scope.coastalCommissionAddForm)) {
            if ($scope.coastalCommission.voyageObj.length > 0) {
                $scope.getProvision();
            } else {
                logger.logErrorNew("Kindly Select Atleast One Voyage..!!");
            }
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.coastalCommissionAddForm.$validationSummary), 555000, 'trustedHtml');
        }
    }

    $scope.getProvision = function() {
        if ($scope.coastalCommission.voyageObj != undefined) {
            if ($scope.coastalCommission.voyageObj.length > 0) {
                $scope.coastalCommission.voyageCode = $scope.coastalCommission.voyageObj.join(",");
            }
        }
        $http.post('app/coastalCommission/getProvisionAmountList', $scope.coastalCommission).success(function(data) {
            if (data.success == true) {
                if (data.lGetProvisionAmountList != null && data.lGetProvisionAmountList.length > 0) {
                    $scope.rowCollection = data.lGetProvisionAmountList;
                    $scope.coastalCommissionDetails = true;
                    $scope.showEmptyLabel = false;
                } else {
                    $scope.rowCollection = [];
                    $scope.coastalCommissionDetails = false;
                    $scope.showEmptyLabel = true;
                    logger.logError("No Records Found..!!");
                }
            } else {
                logger.logError("Unable to fetch the data.Please try again later");
            }
        });
        $http.post('app/coastalCommission/getProvisionAmount', $scope.coastalCommission).success(function(data) {
            $scope.totalProvisionAmount = data.totalProvisionAmount;
            $scope.totalActualAmount = data.totalProvisionAmount;
        }).error(function(data) {
        });
    }

    $scope.calculateTotalAmount = function() {
        $scope.totalActualAmount = 0.0;
        angular.forEach($scope.rowCollection, function(row, index) {
            $scope.totalActualAmount = $scope.totalActualAmount + parseFloat(row.actualAmount);
        });
        $scope.totalActualAmount = ($scope.totalActualAmount).toFixed(2);
    }

    $scope.calculateActualAmount = function(rowData, actualAmount) {
        rowData.actualAmount = rowData.actualAmount;
        $scope.calculateTotalAmount();
    }

    $scope.approveProvision = function(displayedCollection) {
		logger.clearNew();
        $scope.coastalCommission.allocationBeanList = displayedCollection;
        $scope.coastalCommission.totalProvisionAmount = $scope.totalProvisionAmount;
        $scope.coastalCommission.totalActualAmount = $scope.totalActualAmount;
        if ($scope.coastalCommission.files.length > 0) {
            if ($scope.totalProvisionAmount == $scope.totalActualAmount) {
                $http.post('app/coastalCommission/approveProvisionAmountForDirectGI', $scope.coastalCommission).success(function(data) {
                    if (data.success && data.message == "") {
                        logger.logSuccess("Provision Allocated Successfully..!");
                        var ccInvoiceNo = data.ccInvoiceNo;
                        var giInvoiceNo = data.giInvoiceNo;
                        if ($scope.files.length > 0) {
                            angular.forEach($scope.files, function(files, index) {
                                var frmData = new FormData();
                                frmData.append("file", files);
                                frmData.append("quotation", ccInvoiceNo);
                                frmData.append("giInvNo", giInvoiceNo);
                                $.ajax({
                                    type : "POST",
                                    url : "app/coastalCommission/saveuploadfile",
                                    data : frmData,
                                    contentType : false,
                                    processData : false,
                                    success : function(result) {
                                        logger.logSuccess("Created successfully!");
                                        $state.go('app.finance.controlscreen.coastalCommission');
                                        $state.reload();
                                    }
                                });
                            });
                        }
                        $state.go('app.finance.controlscreen.coastalCommission');
                    } else if (data.message != "") {
                        logger.logErrorNew(data.message);
                    } else {
                        logger.logErrorNew("Provision Not Allocated");
                    }
                }).error(function(data) {
                });
            } else {
                $http.post('app/coastalCommission/approveProvisionAmountForDraftGI', $scope.coastalCommission).success(function(data) {
                    if (data.success && data.message == "") {
                        logger.logSuccess("Draft Provision Allocated Successfully..!");
                        var ccInvoiceNo = data.ccInvoiceNo;
                        var giInvoiceNo = data.giInvoiceNo;
                        if ($scope.files.length > 0) {
                            angular.forEach($scope.files, function(files, index) {
                                var frmData = new FormData();
                                frmData.append("file", files);
                                frmData.append("quotation", ccInvoiceNo);
                                frmData.append("giInvNo", giInvoiceNo);
                                $.ajax({
                                    type : "POST",
                                    url : "app/coastalCommission/saveuploadfiledraft",
                                    data : frmData,
                                    contentType : false,
                                    processData : false,
                                    success : function(result) {
                                        logger.logSuccess("Created successfully!");
                                        $state.go('app.finance.controlscreen.coastalCommission');
                                        $state.reload();
                                    }
                                });
                            });
                        }
                        $state.go('app.finance.controlscreen.coastalCommission');
                    } else if (data.message != "") {
                        logger.logErrorNew(data.message);
                    } else {
                        logger.logErrorNew("Provision Not Allocated");
                    }
                }).error(function(data) {
                });
            }
        } else {
            logger.logErrorNew("The Supporting File is not uploaded.");
        }
    }

    $scope.reset = function() {
        $scope.coastalCommission = {
            vesselCode : '',
            voyageCode : '',
            allocationBeanList : [],
            totalProvisionAmount : '',
            totalActualAmount : '',
            files : []
        };
        $scope.cleardata('voyage_code');
        $scope.voyageList = [];
        $scope.coastalCommissionDetails = false;
        $scope.showEmptyLabel = true;
        $scope.totalActualAmount = 0.0;
    }

    $scope.cleardata = function(id) {
        $timeout(function() {
            $("#" + id).multiselect('deselectAll', false);
            $("#" + id).multiselect('updateButtonText');
            $("#" + id).multiselect('rebuild');
        }, 2, false);
    }

    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
        $timeout(function() {
            $scope.coastalCommission.addblock = false;
        }, 100);
    }

    $scope.files = [];
    $scope.adduploadfiles = function() {
		logger.clearNew();
        $scope.coastalCommission.addblock = true;
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logErrorNew("Please select the file");
        } else {
            obj = $filter('filter')($scope.coastalCommission.files, {
                filename : $scope.excelfile.name
            }, true);
        }

        var file = $scope.excelfile.name.split('.').pop();
        var ext = 'msg,pdf,txt,xls,xlsx,zip,xps,docx,doc,jpeg,png,jpg,MSG,PDF,TXT,XLS,XLSX,ZIP,XPS,DOCX,DOC,JPEG,PNG,JPG';
        if (!ext.includes(file)) {
            logger.logErrorNew("Please upload correct file extension name is irrelevant.File name -" + '\n' + '\'' + $scope.excelfile.name + '\'');
            $scope.coastalCommission.files = [];
            $scope.excelfile.name = '';
            $scope.excelfile = '';
        }
        if (obj != undefined && obj.length > 0) {
            logger.logErrorNew($scope.excelfile.name + " same file already added");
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
                            $scope.coastalCommission.files.push({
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

        angular.forEach($scope.coastalCommission.files, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });

        $timeout(function() {
            $scope.coastalCommission.addblock = false;
        }, 100);
        $scope.files = $scope.tempfiles;
        $scope.coastalCommission.files = $scope.tempfilename;

    }

    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;
    }

});