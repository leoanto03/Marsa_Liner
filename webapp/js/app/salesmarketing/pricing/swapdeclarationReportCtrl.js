'use strict';
app.controller('SwapdeclarationReportListCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $timeout, $filter, utilsService) {

    $scope.swapDeclareReport = {
        month : '',
        year : '',
        filePath : '',
        fileName : ''
    }

    $scope.monthList = [];

    var month = {};
    month.id = 1;
    month.text = 'January';
    $scope.monthList.push(month);

    month = {};
    month.id = 2;
    month.text = 'February';
    $scope.monthList.push(month);

    month = {};
    month.id = 3;
    month.text = 'March';
    $scope.monthList.push(month);

    month = {};
    month.id = 4;
    month.text = 'April';
    $scope.monthList.push(month);

    month = {};
    month.id = 5;
    month.text = 'May';
    $scope.monthList.push(month);

    month = {};
    month.id = 6;
    month.text = 'June';
    $scope.monthList.push(month);

    month = {};
    month.id = 7;
    month.text = 'July';
    $scope.monthList.push(month);

    month = {};
    month.id = 8;
    month.text = 'August';
    $scope.monthList.push(month);

    month = {};
    month.id = 9;
    month.text = 'September';
    $scope.monthList.push(month);

    month = {};
    month.id = 10;
    month.text = 'October';
    $scope.monthList.push(month);

    month = {};
    month.id = 11;
    month.text = 'November';
    $scope.monthList.push(month);

    month = {};
    month.id = 12;
    month.text = 'December';
    $scope.monthList.push(month);

    $scope.yearList = [];
    for (var i = 2015; i <= 2025; i++) {
        var year = {};
        year.id = i;
        year.text = '' + i;
        $scope.yearList.push(year);
    }

    $scope.formreset = function() {
        $scope.swapDeclareReport.month = '';
        $scope.swapDeclareReport.year = '';
    }

    $scope.exportSwapReport = function(swapDeclareReport) {

        if ($scope.swapDeclareReport.month != '' && $scope.swapDeclareReport.month != null && $scope.swapDeclareReport.month != undefined) {

            if ($scope.swapDeclareReport.year != '' && $scope.swapDeclareReport.year != null && $scope.swapDeclareReport.year != undefined) {

                $http.post("app/swapDeclarationReport/generateExcelReport", $scope.swapDeclareReport).success(function(response) {
                    $('#swapDeclarationExport').append('<a id="tbExcelExport" stype="display:none" href="filePath/SwapDeclaration_Report.xlsx" download="SwapDeclaration_Report.xlsx"></a>');
                    $("#tbExcelExport").bind('click', function() {
                    });
                    $('#tbExcelExport').simulateClick('click');
                    logger.logSuccess("Exported Successfully");
                }).error(function(result) {
                    logger.logError("Error Please Try Again");
                });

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

            } else {
                logger.logError("Please select Year");
            }

        } else {
            logger.logError("Please select Month");
        }
    }

});