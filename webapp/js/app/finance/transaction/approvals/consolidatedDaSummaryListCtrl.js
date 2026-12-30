app.controller('consolidateddasummarylistCtrl', function($templateCache, $scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $sce, $filter, $timeout, validationService, toaster) {

    $scope.hideUploadIcon = true;
    $scope.hideAddIcon = true;
    $scope.hideEditIcon = true;
    $scope.supplierList = [];
    $scope.companyList = [];

    $scope.consolidatedDaSummary = {
        supplierCode : '',
        companyCode : '',
        filePath : '',
        fileName : '',
        expenseType : ''
    }

    $('#mnthYear').datetimepicker({
        format : "MMMM-YYYY",
        viewMode : "months",
    })

    $('#mnthYearNew').datetimepicker({
        format : "MMMM-YYYY",
        viewMode : "months",
    })

    $scope.expensesList = [ {
        "id" : "20050001",
        "text" : "Agency Charges"
    }, {
        "id" : "20050005",
        "text" : "Port Expenses"
    }, {
        "id" : "20050017",
        "text" : "Operation Expenses"
    }, {
        "id" : "20050002",
        "text" : "Other Cost Item"
    } ];

    $scope.dropDownList = function() {
        $http.post('app/consolidatedDaSummary/getAgentList').success(function(result) {
            $scope.supplierList = result.agentList;
            console.log(result)
        }).error(function(result) {
            console.log("data" + result);
        });
        $http.post('app/consolidatedDaSummary/getCompanyList').success(function(result) {
            $scope.companyList = result.companyList;
            console.log(result)
        }).error(function(result) {
            console.log("data" + result);
        });
    };
    $scope.dropDownList();

    $scope.exportConsolidatedExcel = function() { // work

        if (new validationService().checkFormValidity($scope.consolidatedDaSummaryForm)) {
            $scope.consolidatedDaSummary.mnthYear = $('#mnthYear').find(':text').val();
            $scope.consolidatedDaSummary.mnthYearNew = $('#mnthYearNew').find(':text').val();
            if ($scope.consolidatedDaSummary.mnthYear != null && $scope.consolidatedDaSummary.mnthYear != '' && $scope.consolidatedDaSummary.mnthYear != undefined) {
                if ($scope.consolidatedDaSummary.mnthYearNew != null && $scope.consolidatedDaSummary.mnthYearNew != '' && $scope.consolidatedDaSummary.mnthYearNew != undefined) {
                    $http.get('app/consolidatedDaSummary/exportConsolidatedExcel?agent=' + $scope.consolidatedDaSummary.supplierCode + '&monthYear=' + $scope.consolidatedDaSummary.mnthYear + '&monthYearNew=' + $scope.consolidatedDaSummary.mnthYearNew + '&companyCode=' + $scope.consolidatedDaSummary.companyCode + '&expenseType=' + $scope.consolidatedDaSummary.expenseType).success(function(data) {
                        if ($scope.consolidatedDaSummary.expenseType == '20050002') {
                            if (data) {
                                debugger;
                                $("#ConsolidatedUnbudgetedSummaryExport").bind('click', function() {
                                });
                                $('#ConsolidatedUnbudgetedSummaryExport').simulateClick('click');
                                logger.logSuccess("Exported successfully!");
                            } else {
                                logger.logSuccess("Failed to export");
                            }
                        } else {
                            if (data) {
                                debugger;
                                $("#ConsolidatedDASummaryExport").bind('click', function() {
                                });
                                $('#ConsolidatedDASummaryExport').simulateClick('click');
                                logger.logSuccess("Exported successfully!");
                            } else {
                                logger.logSuccess("Failed to export");
                            }
                        }
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
                } else {
                    logger.logError("Please Fill the To Month & Year");
                }
            } else {
                logger.logError("Please Fill the From Month & Year");
            }
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.consolidatedDaSummaryForm.$validationSummary), 5000, 'trustedHtml');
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
        $scope.consolidatedDaSummary.supplierCode = '';
        $scope.consolidatedDaSummary.companyCode = '';
        $scope.consolidatedDaSummary.mnthYears = '';
        $scope.consolidatedDaSummary.mnthYearsNew = '';
        $scope.consolidatedDaSummary.expenseType = '';
    }

});