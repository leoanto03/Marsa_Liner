app.controller('billingProvisionListCtrl', function($templateCache, $scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $sce, $filter, $timeout, validationService, toaster, $state, $stateParams) {

    $scope.hideUploadIcon = true;
    $scope.hideAddIcon = true;
    $scope.hideEditIcon = true;
    $scope.companyList = [];
    $scope.searchList = [];
    $scope.searchListNew = [];
    $scope.billingProvisionDetails = false;
    $scope.billingProvisionDetailsNew = false;

    $scope.billingProvision = {
        tillDate : '',
        companyCode : '',
        fileName : '',
        filePath : ''
    }

    $scope.dropDownList = function() {
        $http.post('app/billingProvision/getCompanyList').success(function(result) {
            $scope.companyList = result.companyList;
            console.log(result)
        }).error(function(result) {
            console.log("data" + result);
        });
    };

    $scope.dropDownList();

    $('#billingProvision_tillDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    });

    $scope.viewBillingProvisionReport = function() {
        $scope.billingProvision.tillDate = $('#tillDate').val();
        if ($scope.billingProvision.tillDate != '') {
            if ($scope.billingProvision.companyCode != '' && $scope.billingProvision.companyCode != undefined && $scope.billingProvision.companyCode != null) {
                $http.post('app/billingProvision/viewReport', $scope.billingProvision).success(function(datas) {
                    if (datas.listBean != null && datas.listBean.length > 0) {
                        $scope.searchList = datas.listBean;
                        $scope.billingProvisionDetails = true;
                        $scope.showEmptyLabel = false;
                    } else {
                        $scope.searchList = [];
                        $scope.billingProvisionDetails = true;
                        $scope.showEmptyLabel = true;
                    }
                    if (datas.listBeanNew != null && datas.listBeanNew.length > 0) {
                        $scope.searchListNew = datas.listBeanNew;
                        $scope.billingProvisionDetailsNew = true;
                        $scope.showEmptyLabelNew = false;
                    } else {
                        $scope.searchListNew = [];
                        $scope.billingProvisionDetailsNew = true;
                        $scope.showEmptyLabelNew = true;
                    }
                }).error(function(datas) {
                    logger.logError("Error Please Try Again");
                });
            } else {
                logger.logError("Please Select Company");
            }
        } else {
            logger.logError("Please Select Valid Date");
        }
    }

    $scope.exportBillingProvisionExcel = function() {
        $scope.billingProvision.tillDate = $('#tillDate').val();
        let parts = $scope.billingProvision.tillDate.split('/');
        $scope.billingProvision.filePath = "filePath/BillingProvisionExcelExport-" + parts[1] + "-" + parts[2] + ".xlsx";
        /*$scope.billingProvision.fileName = "BillingProvisionExcelExport-" + parts[1] + "-" + parts[2] + ".xlsx";*/
        if ($scope.billingProvision.tillDate != '' && $scope.billingProvision.tillDate != '') {
            if ($scope.billingProvision.companyCode != '' && $scope.billingProvision.companyCode != undefined && $scope.billingProvision.companyCode != null) {
                $http.get('app/billingProvision/exportBillingProvisionExcel?tillDate=' + $scope.billingProvision.tillDate + '&companyCode=' + $scope.billingProvision.companyCode).success(function(data) {
                    if (data) {
                    	$scope.billingProvision.fileName = data.fileName;
                        $("#BillingProvisionExcelExport").bind('click', function() {
                        });
                        $('#BillingProvisionExcelExport').simulateClick('click');
                        logger.logSuccess("Exported successfully!");
                    } else {
                        logger.logSuccess("Failed to export");
                    }
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
            } else {
                logger.logError("Please Select Company");
            }
        } else {
            logger.logError("Please Select Valid Date");
        }
    };

    $.fn.simulateClick = function() {
        return this.each(function() {
            if ('createEvent' in document) {
                var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
                evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
                this.dispatchEvent(evt);
            } else {
                this.click(); // IE
            }
        });
    }

    $scope.formreset = function() {
        $scope.billingProvision.tillDate = '';
        $scope.billingProvision.companyCode = '';
        $scope.billingProvisionDetails = false;
        $scope.billingProvisionDetailsNew = false;
    }

    $scope.approveBillingProvision = function() {
        $scope.billingProvision.tillDate = $('#tillDate').val();
        if ($scope.billingProvision.tillDate != '' && $scope.billingProvision.tillDate != '') {
            if ($scope.billingProvision.companyCode != '' && $scope.billingProvision.companyCode != undefined && $scope.billingProvision.companyCode != null) {
                $location.url('/misreport/reports/billingprovision/approve?tillDate=' + $scope.billingProvision.tillDate + '&companyCode=' + $scope.billingProvision.companyCode);
            } else {
                logger.logError("Please Select Company");
            }
        } else {
            logger.logError("Please Select Valid Date");
        }
    };

});

app.controller('billingProvisionApproveCtrl', function($templateCache, $scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $sce, $filter, $timeout, validationService, toaster, $state, $stateParams, $controller) {

    $scope.searchList = [];
    $scope.searchListNew = [];
    $scope.approveEnable = true;

    $scope.cancel = function() {
        $state.go("app.misreport.reports.billingprovision");
    };

    $scope.billingProvision = {
        tillDate : '',
        companyCode : '',
        ownVoyageList : [],
        tpVoyageList : [],
        totalProvisionAmountOwn : '',
        totalProvisionAmountTP : '',
        totalActualAmountOwn : '',
        totalActualAmountTP : '',
        billApprovedDate : '',
        fileName : ''
    }

    $scope.billingProvision.tillDate = $location.search().tillDate;
    $scope.billingProvision.companyCode = $location.search().companyCode;

    $http.post('app/billingProvision/viewReportApprove', $scope.billingProvision).success(function(datas) {
        if (datas.listBean != null && datas.listBean.length > 0) {
            $scope.searchList = datas.listBean;
            $scope.totalProvisionAmountOwn = datas.totalProvisionAmountOwn;
            $scope.totalActualAmountOwn = datas.totalProvisionAmountOwn;
            $scope.billingProvision.fileName = datas.fileName;
            $scope.approveEnable = false;
        }
        if (datas.listBeanNew != null && datas.listBeanNew.length > 0) {
            $scope.searchListNew = datas.listBeanNew;
            $scope.totalProvisionAmountTP = datas.totalProvisionAmountTp;
            $scope.totalActualAmountTP = datas.totalProvisionAmountTp;
            $scope.billingProvision.fileName = datas.fileName;
            $scope.approveEnable = false;
        }
    }).error(function(datas) {
        logger.logError("Error Please Try Again");
    });

    $scope.calculateTotalAmountOwn = function() {
        $scope.totalActualAmountOwn = 0.0;
        angular.forEach($scope.searchList, function(row, index) {
            $scope.totalActualAmountOwn = $scope.totalActualAmountOwn + parseFloat($scope.checkIsNaN(row.actualAmount));
        });
        $scope.totalActualAmountOwn = ($scope.totalActualAmountOwn).toFixed(2);
    }

    $scope.calculateActualAmountOwn = function(rowData, actualAmount) {
        rowData.actualAmount = $scope.checkIsNaN(rowData.actualAmount);
        $scope.calculateTotalAmountOwn();
    }

    $scope.calculateTotalAmountTp = function() {
        $scope.totalActualAmountTP = 0.0;
        angular.forEach($scope.searchListNew, function(row, index) {
            $scope.totalActualAmountTP = $scope.totalActualAmountTP + parseFloat($scope.checkIsNaN(row.actualAmount));
        });
        $scope.totalActualAmountTP = ($scope.totalActualAmountTP).toFixed(2);
    }

    $scope.calculateActualAmountTp = function(rowData, actualAmount) {
        rowData.actualAmount = $scope.checkIsNaN(rowData.actualAmount);
        $scope.calculateTotalAmountTp();
    }

    $scope.checkIsNaN = function(value) {
        if (isNaN(value) || value == "")
            value = 0
        return value;
    }

    $scope.openDatePopup = function(displayedCollection, displayedCollection1) {
        $scope.billingProvision.ownVoyageList = displayedCollection;
        $scope.billingProvision.tpVoyageList = displayedCollection1;
        $scope.billingProvision.tillDate = $location.search().tillDate;
        $scope.billingProvision.companyCode = $location.search().companyCode;
        $scope.billingProvision.totalProvisionAmountOwn = $scope.totalProvisionAmountOwn;
        $scope.billingProvision.totalProvisionAmountTP = $scope.totalProvisionAmountTp;
        $scope.billingProvision.totalActualAmountOwn = $scope.totalActualAmountOwn;
        $scope.billingProvision.totalActualAmountTP = $scope.totalActualAmountTP;
        $scope.poplist = $scope.billingProvision;
        $('#approvebutton').attr('disabled', true);
        ngDialog.open({
            scope : $scope,
            template : 'billingprovisionposting',
            controller : $controller('billProvisionDateCtrl', {
                $scope : $scope
            }),
            className : 'ngdialog-theme-plain',
            showClose : false,
            closeByDocument : false,
            closeByEscape : false,
            preCloseCallback : $scope.getList
        });
    }

    $scope.approveProvision = function(poplists) {
        $http.post('app/billingProvision/approveProvision', $scope.poplists).success(function(data) {
            if (data.success) {
                logger.logSuccess("Provision Allocated Successfully..!");
                $state.go('app.misreport.reports.billingprovision');
            } else {
                logger.logError("Provision Not Allocated");
                $scope.approveEnable = false;
            }
        }).error(function(data) {
        });
    }

});

app.controller('billProvisionDateCtrl', function($scope, $rootScope, sharedProperties, logger, $http, $filter, $location, $stateParams, validationService, toaster, $window, ngDialog, $timeout) {
    $timeout(function() {
        $('#bill_approve_Date').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime : false
        });
    }, 500);

    $scope.confirm = function() {
        $scope.billingProvision.billApprovedDate = $('#approvedDt').val();
        if ($scope.billingProvision.billApprovedDate == '' || $scope.billingProvision.billApprovedDate == null) {
            logger.logError("Please select date.");
        } else {
            var res = $scope.billingProvision.billApprovedDate.split("/");
            $http.get('app/cashbankreceipt/getloggedcompany?closingDate=' + $scope.billingProvision.billApprovedDate + '&company=' + $scope.poplist.companyCode).success(function(datas) {
                if (datas) {
                    logger.logError("Account closed for year" + '\n' + res[2]);
                } else {
                    $scope.poplists = {
                        ownVoyageList : $scope.poplist.ownVoyageList,
                        tpVoyageList : $scope.poplist.tpVoyageList,
                        tillDate : $scope.poplist.tillDate,
                        companyCode : $scope.poplist.companyCode,
                        totalProvisionAmountOwn : $scope.poplist.totalProvisionAmountOwn,
                        totalProvisionAmountTP : $scope.poplist.totalProvisionAmountTP,
                        totalActualAmountOwn : $scope.poplist.totalActualAmountOwn,
                        totalActualAmountTP : $scope.poplist.totalActualAmountTP,
                        billApprovedDate : $scope.billingProvision.billApprovedDate,
                        fileName : $scope.poplist.fileName
                    }
                    $scope.approveProvision($scope.poplists);
                    ngDialog.close();
                }
            });

        }
    }
    $scope.closePopup = function() {
        ngDialog.close();
        $('#approvebutton').attr('disabled', false);
    }
});