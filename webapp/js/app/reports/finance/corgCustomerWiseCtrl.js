'use strict';
app.controller('corgCustomerWiseCtrl', function($scope, $rootScope, $http, $location, logger, ngDialog, utilsService, $state, sharedProperties, $window, $stateParams, $controller) {
    $scope.rowCollection = [];
    $scope.corgReport = {
        companyCode : 'C0000',
        selectedDate : '',
        fromDate : '',
        toDate : '',
        year : '',
        fromWeek : '',
        toWeek : '',
        customerCode : '',
        mloCode : '',
        chartType : 'L',
        totalWeek : '0',
        from : 0,
        to : 0,
        isConsolidated : 'C'

    }
    $scope.corgList = [];
    $scope.isChart = false;
    $scope.isChart1 = false;
    $scope.weekEndDate = '';
    $scope.cusCard = {};
    $scope.chartView = false;
    $scope.lineIntialized = false;
    $scope.consolidated = false;

    $scope.pending = function(obj, from, to, consolidated) {
        $scope.corgReport.from = from;
        $scope.corgReport.to = to;
        $scope.corgReport.week = obj.week;
        $scope.corgReport.isConsolidated = consolidated;
        ngDialog.open({
            scope : $scope,
            template : 'views/reports/finance/corgCustomerView',
            controller : $controller('custCardCtrl', {
                $scope : $scope,
                purchaseObject : $scope.corgReport
            }),
            className : 'ngdialog-theme-plain',
            showClose : false,
            closeByDocument : false,
            closeByEscape : false,
            preCloseCallback : $scope.getList
        });
    }

    $scope.$watch('corgReport.customerCode', function(newValue, oldValue) {
        $scope.corgReport.payerName = '';
        if (newValue != '' && newValue != undefined) {
            angular.forEach($scope.customerList, function(value, indexs) {
                if (newValue == value.id) {
                    $scope.corgReport.payerName = value.text;
                }
            });
        }
    });

    var barChart = '';
    // first chart
    $scope.viewCorgChart = function() {
        $scope.consolidated = false;
        $scope.isChart = true;
        $scope.isChart1 = false;
        $scope.remittanceData = [];
        $scope.invoicingData = [];
        $scope.weekListMap = [];
        $http.post('app/corgCustomerWise/viewCorgReportAsOnDate', $scope.corgReport).success(function(data) {
            if (data.success) {
                $scope.remittanceData = [];
                $scope.invoicingData = [];
                $scope.weekListMap = [];
                angular.forEach(data.lCorgList, function(value, key) {
                    $scope.weekListMap.push(value.week);
                    $scope.remittanceData.push(value.remittance);
                    $scope.invoicingData.push(value.invoicing);
                });
                // $scope.createBarChat();
                $scope.checkChartType();
            }
        });
    }

    $scope.checkChartType = function() {
        if ($scope.corgReport.chartType == 'L')
            $scope.lineChart();
        else
            $scope.barChart();
    }

    $scope.lineChart = function() {
        $scope.lineIntialized = true;
        var title = "";
        if ($scope.corgReport.mloName != undefined && $scope.corgReport.mloName != '') {
            title = " Customer :" + $scope.corgReport.mloName;
        }
        if ($scope.corgReport.payerName != undefined && $scope.corgReport.payerName != '') {
            title = title + "                    Payer :" + $scope.corgReport.payerName;
        }
        console.log($scope.weekListMap);
        document.getElementById("chartContainer").innerHTML = '&nbsp;';
        document.getElementById("chartContainer").innerHTML = '<canvas id="corgBar"   height="400" width="1200"></canvas>';

        var ctx = document.getElementById('corgBar').getContext('2d');
        var myChart = new Chart(ctx, {
            type : 'line',
            options : {
                title : {
                    display : true,
                    text : title,
                    position : 'top'
                },

                scales : {
                    yAxes : [ {
                        ticks : {
                            min : 0,

                        }
                    } ]
                },
                pointDotRadius : 10

            },
            data : {
                labels : $scope.weekListMap,
                datasets : [ {
                    label : "Invoicing",
                    backgroundColor : "rgba(0,0,255,1)",
                    borderColor : "rgba(0,0,255,1)",
                    borderWidth : 1,
                    fill : false,
                    data : $scope.invoicingData
                }, {
                    label : "Remittance",
                    backgroundColor : "rgba(165,42,42,1)",
                    borderColor : "rgba(165,42,42,1)",
                    borderWidth : 1,
                    fill : false,
                    data : $scope.remittanceData
                } ]
            }
        });
    }

    $scope.barChart = function() {
        $scope.lineIntialized = true;
        var title = "";
        if ($scope.corgReport.mloName != undefined && $scope.corgReport.mloName != '') {
            title = " Customer :" + $scope.corgReport.mloName;
        }
        if ($scope.corgReport.payerName != undefined && $scope.corgReport.payerName != '') {
            title = title + "                    Payer :" + $scope.corgReport.payerName;
        }
        console.log($scope.weekListMap);
        document.getElementById("chartContainer").innerHTML = '&nbsp;';
        document.getElementById("chartContainer").innerHTML = '<canvas id="corgBar"   height="400" width="1200"></canvas>';

        var ctx = document.getElementById('corgBar').getContext('2d');
        var myChart = new Chart(ctx, {
            type : 'bar',
            options : {
                title : {
                    display : true,
                    text : title,
                    position : 'top'
                },

                scales : {
                    yAxes : [ {
                        ticks : {
                            min : 0,

                        }
                    } ]
                },
                pointDotRadius : 10

            },
            data : {
                labels : $scope.weekListMap,
                datasets : [ {
                    label : "Invoicing",
                    backgroundColor : "rgba(0,0,255,1)",

                    data : $scope.invoicingData
                }, {
                    label : "Remittance",
                    backgroundColor : "rgba(165,42,42,1)",

                    data : $scope.remittanceData
                } ]
            }
        });
    }

    $scope.viewAgewiseChart = function() {
        $scope.consolidated = false;
        $scope.isChart = false;
        $scope.isChart1 = true;

        $http.post('app/corgCustomerWise/viewCorgReportAsOnDateWeekly', $scope.corgReport).success(function(data) {
            if (data.success) {
                console.log("final list");
                console.log(data)
                $scope.weekListAgeWise = [];
                $scope.lBelow30List = [];
                $scope.l30to45List = [];
                $scope.l45to60List = [];
                $scope.lAbove60List = [];
                // var data=$scope.custCard.wiseBean;
                $scope.weekListAgeWise = data.wiseBean.lWeekList;
                $scope.lBelow30List = data.wiseBean.lBelow30List;
                $scope.l30to45List = data.wiseBean.l3045List;
                $scope.l45to60List = data.wiseBean.l4560List;
                $scope.lAbove60List = data.wiseBean.lAbove60List;
                $scope.createSecondChat();
            }
        }).error(function(datas) {
            logger.logError("Error");
        });
    }

    // second chart
    $scope.createSecondChat = function() {

        var title = "";
        if ($scope.corgReport.mloName != undefined && $scope.corgReport.mloName != '') {
            title = "<b> Customer</b> :" + $scope.corgReport.mloName + " ";
        }
        if ($scope.corgReport.payerName != undefined && $scope.corgReport.payerName != '') {
            title = title + "<b>Payer</b> :" + $scope.corgReport.payerName + "";
        }
        var chart = {
            type : 'column'
        };
        var title = {
            text : title,
            style : {
                "color" : "#333333",
                "fontSize" : "12px"
            }
        };
        var xAxis = {

            categories : $scope.weekListAgeWise,

            title : {
                text : 'Weeks'
            },
            crosshair : true
        };
        var yAxis = {
            min : 0,
            title : {
                text : 'Outstandings'
            },
            stackLabels : {
                enabled : false,
                style : {
                    fontWeight : 'bold',
                    color : (Highcharts.theme && Highcharts.theme.textColor) || 'gray'
                }
            }
        };
        var legend = {
            align : 'right',
            x : -10,
            verticalAlign : 'top',
            y : 20,
            floating : true,
            backgroundColor : (Highcharts.theme && Highcharts.theme.background2) || 'white',
            borderColor : '#CCC',
            borderWidth : 1,
            shadow : false
        };

        var tooltip = {
            headerFormat : '<span style="font-size:10px"> Week {point.key}</span><table>',
            pointFormat : '<tr><td style="color:{series.color};padding:0">{series.name}: </td>' + '<td style="padding:0"><b>{point.y:.1f} USD</b></td></tr>',
            footerFormat : '</table>',
            shared : true,
            useHTML : true
        };
        var plotOptions = {
            column : {
                stacking : 'normal',
                series : {
                    colorByPoint : true
                }

            }
        };
        var credits = {
            enabled : false
        };

        var series = [ {
            name : 'Above 60',
            data : $scope.lAbove60List,
            colorByPoint : false,
            color : '#FF0000'
        }, {
            name : '45-60',
            data : $scope.l45to60List,
            colorByPoint : false,
            color : '#FE9A2E'
        }, {
            name : '30-45',
            data : $scope.l30to45List,
            color : '#0000FF'
        }, {
            name : 'BELOW 30',
            data : $scope.lBelow30List,
            colorByPoint : false,
            color : '#74DF00'
        } ];

        var json = {};
        json.chart = chart;
        json.title = title;
        json.xAxis = xAxis;
        json.yAxis = yAxis;
        json.legend = legend;
        json.tooltip = tooltip;
        json.plotOptions = plotOptions;
        json.credits = credits;
        json.series = series;
        $('#secondChart').highcharts(json);

    };

    $scope.reset = function() {
        $scope.corgReport = {
            companyCode : 'C0000',
            selectedDate : '',
            fromDate : '',
            toDate : '',
            year : '',
            fromWeek : '',
            toWeek : '',
            customerCode : ''

        }
        $('#fromDate').val('');
        $('#toDate').val('');
        $scope.corgReport.year = currentYear;
    }

    $('.datetimepick').datetimepicker({
        format : 'DD/MM/YYYY',
        calendarWeeks : true
    });

    $('#tb_fromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    });

    $('#tb_toDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    });

    var d = new Date();
    var currentYear = d.getFullYear();
    $scope.corgReport.year = currentYear;
    $scope.mloList = [];
    $scope.customerList = [];
    $scope.companyList = [];

    $http.get('app/usermaster/getCompanyList?formCode=' + $('#form_code_id').val()).success(function(data) {
        var obj = {
            'id' : 'C0000',
            'text' : 'ALL'
        }
        // $scope.companyList.push(obj);
        $scope.companyList = data;

    });

    $scope.getDropdownvalue = function() {
        /*
         * $scope.companyList=[]; var obj={ 'id':'C0000', 'text':'ALL' }
         * $scope.companyList.push(obj); obj={ 'id':'C0001', 'text':'DUBAI' }
         * $scope.companyList.push(obj); obj={ 'id':'C0003', 'text':'SINGAPORE' }
         * $scope.companyList.push(obj);
         */

        $scope.weekList = [];
        for (var i = 1; i <= 53; i++) {
            var week = {};
            if (i < 10) {
                week.id = '0' + i;
            } else {
                week.id = '' + i;
            }
            week.text = '' + i;
            $scope.weekList.push(week);
        }

        $scope.yearList = [];
        for (var i = 2015; i <= 2023; i++) {
            var year = {};
            year.id = i;
            year.text = '' + i;
            $scope.yearList.push(year);
        }
        console.log($scope.weekList);
        $scope.corgReport.week = $scope.corgReport.toWeek;
        $http.post('app/corg/getweekenddate', $scope.corgReport).success(function(data) {
            if (data.success) {
                $scope.weekEndDate = data.weekEndDate;
                console.log(" $scope.weekEndDate");
                console.log($scope.weekEndDate);
            } else {
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

        $http.get('app/corgCustomerWise/getCustomerList').success(function(datas) {
            $scope.mloList = datas.mloList;
        }).error(function(datas) {
        });

    }
    $scope.getDropdownvalue();

    $scope.$watch('corgReport.mloCode', function(newValue, oldValue) {
        $scope.corgReport.payerName = '';
        $scope.corgReport.mloName = '';
        $scope.corgReport.customerCode = '';
        $scope.customerList = [];
        if (newValue != '' && newValue != undefined) {
            angular.forEach($scope.mloList, function(value, indexs) {
                if (newValue == value.id) {
                    $scope.corgReport.mloName = value.text;
                }
            });
            $http.post('app/corgCustomerWise/getPayerForCustomer', newValue).success(function(datas) {
                $scope.customerList = datas.payerList;
            }).error(function(datas) {
            });
        }
    });

    $scope.$watch('corgReport.toWeek', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.corgReport.week = $scope.corgReport.toWeek;
            $http.post('app/corg/getweekenddate', $scope.corgReport).success(function(data) {
                if (data.success) {
                    $scope.weekEndDate = data.weekEndDate;
                    console.log($scope.weekEndDate);
                } else {
                    logger.logError("Error Please Try Again");
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }
    });

    $scope.$watch('corgReport.year', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.post('app/corg/getweekenddate', $scope.corgReport).success(function(data) {
                if (data.success) {
                    $scope.weekEndDate = data.weekEndDate;
                    console.log($scope.weekEndDate);
                } else {
                    logger.logError("Error Please Try Again");
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }
    });

    $scope.$watch('[corgReport.companyCode,corgReport.customerCode,corgReport.year,corgReport.fromWeek,corgReport.toWeek]', function(newValue, oldValue) {
        if (newValue != undefined && newValue != '') {
            $scope.chartView = false;
        }
    })

    $scope.viewCorgReportAsOnDate = function() {
        $scope.consolidated = false;
        $scope.isChart = false;
        $scope.isChart1 = false;
        $scope.rowCollection = [];
        /*
         * if($scope.corgReport.customerCode !='' &&
         * $scope.corgReport.customerCode !=undefined){
         */
        $http.post('app/corgCustomerWise/viewCorgReportAsOnDateWeekly', $scope.corgReport).success(function(data) {
            if (data.success) {
                debugger;
                $scope.custCard = data;
                $scope.corgList = data.lCorgList;
                $scope.rowCollection = data.lCorgList;
            } else {
                logger.logError("Error Please Try Again");
            }

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        /*
         * }else{ logger.logError("Please select payer"); }
         */
    }
    $scope.newtable = false;
    $scope.uploadExchangeRate = function() {
        if ($scope.newtable == true) {
            $scope.newtable = false;
        } else {
            $scope.newtable = true;
        }

    }

    $scope.exportCorgReport = function() {

        $http.post('app/corgCustomerWise/generateExcel', $scope.corgReport).success(function(data) {
            if (data) {
                debugger;
                $("#corgExport").bind('click', function() {
                });
                $('#corgExport').simulateClick('click');
                logger.logSuccess("Exported successfully!");
            } else {
                logger.logSuccess("Failed to export");
            }

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }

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

    $scope.consolidatedView = function() {
        $scope.consolidated = true;
        $scope.isChart = false;
        $scope.isChart1 = false;
        $scope.rowCollection = [];
        $http.post('app/corgCustomerWise/consolidatedView', $scope.corgReport).success(function(data) {
            if (data.success) {
                debugger;
                $scope.custCard = data;
                $scope.corgList = data.lCorgList;
                $scope.rowCollection = data.lCorgList;
            } else {
                logger.logError("Error Please Try Again");
            }

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }

});

app.controller('custCardCtrl', function($scope, $rootScope, $http, $location, logger, ngDialog, utilsService, $state, sharedProperties, $window, $stateParams) {

    console.log("&&&&&&&&&&")
    console.log($scope.corgReport)

    $scope.rowCollection1 = [];
    $http.post('app/corgCustomerWise/corgView', $scope.corgReport).success(function(data) {
        if (data.success) {
            console.log("corgView")
            console.log(data)
            $scope.rowCollection1 = data.lCorgList;
        } else {
            logger.logError("Error Please Try Again");
        }

    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });

    $scope.cancelng = function() {
        ngDialog.close();
    }

});

app.controller('supplierCardCtrl', function($scope, $rootScope, $http, $location, logger, ngDialog, utilsService, $state, sharedProperties, $window, $stateParams) {
    $scope.rowCollection = [];

    $scope.corgReport = {
        companyCode : 'C0000',
        supplierCode : '',
        selectedDate : '',
        fromDate : '',
        toDate : '',
        year : '',
        fromWeek : '',
        toWeek : '',
        customerCode : '',
        mloCode : '',
        chartType : 'L',
        totalWeek : '0'

    }

    $('.datetimepick').datetimepicker({
        format : 'DD/MM/YYYY',
        calendarWeeks : true
    });

    $('#tb_fromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    });

    $('#tb_toDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    });

    var d = new Date();
    var currentYear = d.getFullYear();
    $scope.corgReport.year = currentYear;
    $scope.mloList = [];
    $scope.customerList = [];
    $scope.getDropdownvalue = function() {
        $scope.companyList = [];
        var obj = {
            'id' : 'C0000',
            'text' : 'ALL'
        }
        $scope.companyList.push(obj);
        obj = {
            'id' : 'C0001',
            'text' : 'C0001 - MARSALINER-FDR'
        }
        $scope.companyList.push(obj);
        obj = {
            'id' : 'C0028',
            'text' : 'C0028 - MARSALINER-SIN'
        }
        $scope.companyList.push(obj);
        obj = {
            'id' : 'C0029',
            'text' : 'C0029 - MARSALINER-MALAYSIA'
        }
        $scope.companyList.push(obj);
        obj = {
            'id' : 'C0030',
            'text' : 'C0030 - MARSALINER-CYPRUS'
        }
        $scope.companyList.push(obj);

        $scope.weekList = [];
        for (var i = 1; i <= 53; i++) {
            var week = {};
            if (i < 10) {
                week.id = '0' + i;
            } else {
                week.id = '' + i;
            }
            week.text = '' + i;
            $scope.weekList.push(week);
        }

        $scope.yearList = [];
        for (var i = 2015; i <= 2023; i++) {
            var year = {};
            year.id = i;
            year.text = '' + i;
            $scope.yearList.push(year);
        }

        $http.get('app/commonUtility/getAccountCodeListSupplier').success(function(datas) {
            $scope.supplierList = datas;
        }).error(function(datas) {
        });

        console.log($scope.weekList);
        $scope.corgReport.week = $scope.corgReport.toWeek;
        $http.post('app/corg/getweekenddate', $scope.corgReport).success(function(data) {
            if (data.success) {
                $scope.weekEndDate = data.weekEndDate;
                console.log(" $scope.weekEndDate");
                console.log($scope.weekEndDate);
            } else {
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }
    $scope.getDropdownvalue();

    $scope.$watch('corgReport.toWeek', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.corgReport.week = $scope.corgReport.toWeek;
            $http.post('app/corg/getweekenddate', $scope.corgReport).success(function(data) {
                if (data.success) {
                    $scope.weekEndDate = data.weekEndDate;
                } else {
                    logger.logError("Error Please Try Again");
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }
    });

    $scope.$watch('corgReport.supplierCode', function(newValue, oldValue) {
        $scope.corgReport.supplierName = '';
        if (newValue != '' && newValue != undefined) {
            angular.forEach($scope.supplierList, function(value, indexs) {
                if (newValue == value.id) {
                    $scope.corgReport.supplierName = value.text;
                }
            });
        }
    });

    $scope.viewSupplierCard = function() {
        $scope.consolidated = false;
        $scope.isChart = false;
        $scope.isChart1 = false;
        $scope.rowCollection = [];
        $http.post('app/corgCustomerWise/viewSupplierCard', $scope.corgReport).success(function(data) {
            if (data.success) {
                console.log("data")
                console.log(data)
                debugger;
                $scope.custCard = data;
                $scope.corgList = data.lCorgList;
                $scope.rowCollection = data.lCorgList;
            } else {
                logger.logError("Error Please Try Again");
            }

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }

    $scope.exportSupplierReport = function() {

        $http.post('app/corgCustomerWise/generateSupplierExcel', $scope.corgReport).success(function(data) {
            if (data) {
                debugger;
                $("#supplierExport").bind('click', function() {
                });
                $('#supplierExport').simulateClick('click');
                logger.logSuccess("Exported successfully!");
            } else {
                logger.logSuccess("Failed to export");
            }

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }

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

});

app.controller('rebillSummaryCtrl', function($scope, $rootScope, $http, $location, logger, ngDialog, utilsService, $state, sharedProperties, $window, $stateParams) {
    $scope.rowCollection = [];
    $scope.offsetCount = 0;
    $scope.limitCount = 10;
    $scope.itemsByPage = 150;
    $scope.corgReport = {
        companyCode : '',
        fromDate : '',
        toDate : '',
        year : '',
        fromWeek : '',
        toWeek : '',
        customerCode : '',
        mloCode : '',
        chartType : 'L',
        totalWeek : '0'

    }

    $scope.reset = function() {
        $scope.corgReport = temp;
        $scope.rowCollection = [];
    }

    $('.datetimepick').datetimepicker({
        format : 'DD/MM/YYYY',
        calendarWeeks : true
    });

    $('#tb_fromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    });

    $('#tb_toDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    });

    var d = new Date();
    var currentYear = d.getFullYear();
    $scope.corgReport.year = currentYear;
    $scope.mloList = [];
    $scope.customerList = [];
    $scope.getDropdownvalue = function() {
        $scope.companyList = [];
        $http.get('app/usermaster/getCompanyList?formCode=' + $('#form_code_id').val()).success(function(data) {
            $scope.companyList = data;
            var defaultCompany = data.find(function(c) { return c.baseCompany === 1; });
            $scope.corgReport.companyCode = defaultCompany ? defaultCompany.id : (data.length ? data[0].id : '');
            temp = angular.copy($scope.corgReport);
        });

        $scope.weekList = [];
        for (var i = 1; i <= 53; i++) {
            var week = {};
            if (i < 10) {
                week.id = '0' + i;
            } else {
                week.id = '' + i;
            }
            week.text = '' + i;
            $scope.weekList.push(week);
        }

        $scope.yearList = [];
        for (var i = 2015; i <= 2023; i++) {
            var year = {};
            year.id = i;
            year.text = '' + i;
            $scope.yearList.push(year);
        }

        console.log($scope.weekList);
        $scope.corgReport.week = $scope.corgReport.toWeek;
        $http.post('app/corg/getweekenddate', $scope.corgReport).success(function(data) {
            if (data.success) {
                $scope.weekEndDate = data.weekEndDate;
                console.log(" $scope.weekEndDate");
            } else {
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }
    $scope.getDropdownvalue();

    $scope.$watch('corgReport.toWeek', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.corgReport.week = $scope.corgReport.toWeek;
            $http.post('app/corg/getweekenddate', $scope.corgReport).success(function(data) {
                if (data.success) {
                    $scope.weekEndDate = data.weekEndDate;
                } else {
                    logger.logError("Error Please Try Again");
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }
    });

    $scope.viewSummary1 = true;
    $scope.viewDetails1 = false;
    $scope.viewSummary = function() {
        $scope.viewSummary1 = true;
        $scope.viewDetails1 = false;
        $scope.rowCollection = [];
        $http.post('app/corgCustomerWise/viewSummary', $scope.corgReport).success(function(data) {
            if (data.success) {
                debugger;
                $scope.custCard = data;
                $scope.corgList = data.lCorgList;
                $scope.rowCollection = data.lCorgList;
            } else {
                logger.logError("Error Please Try Again");
            }

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    $scope.viewSummary();

    $scope.viewDetails = function() {
        $scope.viewSummary1 = false;
        $scope.viewDetails1 = true;
        $scope.rowCollection = [];
        $http.post('app/corgCustomerWise/viewRebillSum', $scope.corgReport).success(function(data) {
            if (data.success) {
                debugger;
                $scope.custCard = data;
                $scope.corgList = data.lCorgList;
                $scope.rowCollection = data.lCorgList;
            } else {
                logger.logError("Error Please Try Again");
            }

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }

    $scope.exportSummary = function() {
        $http.post('app/corgCustomerWise/exportRebill', $scope.corgReport).success(function(data) {
            if (data) {
                debugger;
                $("#summaryExcel").bind('click', function() {
                });
                $('#summaryExcel').simulateClick('click');
                logger.logSuccess("Exported successfully!");
            } else {
                logger.logSuccess("Failed to export");
            }

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }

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

});
app.controller('CNRequestCtrl', function($scope, $rootScope, $http, $location, logger, ngDialog, utilsService, $state, sharedProperties, $window, $stateParams) {
    $scope.rowCollection = [];
    $scope.offsetCount = 0;
    $scope.limitCount = 10;
    $scope.itemsByPage = 150;
    $scope.showExcel = true;
    $scope.hideEditIcon = true;
    $scope.add = function() {
        $state.go('app.reports.finance.CNRequestAdd');
    };

    $http.post('app/corgCustomerWise/listCNInvoice').success(function(data) {
        if (data.success) {
            $scope.rowCollection = data.lCorgList;
        } else {
            logger.logError("Error Please Try Again");
        }

    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });

    $scope.userId = '';
    $http.post('app/dashboard/getUserObj').success(function(datas) {
        $scope.userId = datas.userId;
    }).error(function(datas) {
    });
    $scope.excel = function() {

        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon = Number(d.getMonth()) + 1;
        var day = d.getDate();
        var yr = d.getFullYear();
        var ms = d.getMilliseconds();

        $scope.filename = "CNRequest" + day + "" + mon + "" + yr + "" + n + "" + s + "" + ms + ".xls";

        $http.post('app/corgCustomerWise/excelexport', "CNRequest" + day + "" + mon + "" + yr + "" + n + "" + s + "" + ms).success(function(data) {

            $('#exportsXl').remove();
            $('.excel').append('<div id="exportsXl"></div>');
            var file = '<a id="tbExcelExport" stype="display:none" href="filePath/' + $scope.filename + '" download="' + $scope.filename + '"></a>'

            $('#exportXl').append(file);
            $("#tbExcelExport").bind('click', function() {
            });
            $('#tbExcelExport').simulateClick('click');

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }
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
    $scope.rejectRow = function(cnReq) {

        ngDialog.openConfirm({
            template :

            ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">   Do you want to reject the CN Request?    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

            '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>' + '  </div>',
            plain : true,
            scope : $scope
        }).then(function(value) {
            $http.post('app/corgCustomerWise/reject', cnReq).success(function(data) {

                if (data == true) {
                    logger.logSuccess("CN Rejected Successfully");
                    $http.post('app/corgCustomerWise/listCNInvoice').success(function(data) {
                        if (data.success) {
                            $scope.rowCollection = data.lCorgList;
                        } else {
                            logger.logError("Error Please Try Again");
                        }

                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
                } else {
                    logger.logError(data.message);
                }

            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        });

    }

    $scope.deleteRow = function(cnReq) {

        ngDialog.openConfirm({
            template :

            ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">   Do you want to delete the CN Request?    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

            '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>' + '  </div>',
            plain : true,
            scope : $scope
        }).then(function(value) {
            $http.post('app/corgCustomerWise/delete', cnReq).success(function(data) {

                if (data == true) {
                    logger.logSuccess("CN deleted Successfully");
                    $http.post('app/corgCustomerWise/listCNInvoice').success(function(data) {
                        if (data.success) {
                            $scope.rowCollection = data.lCorgList;
                        } else {
                            logger.logError("Error Please Try Again");
                        }

                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
                } else {
                    logger.logError(data.message);
                }

            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        });

    }
    $scope.view = function(cnReq) {
        $location.path('/reports/finance/CNRequestView/' + cnReq);
    }

    $scope.approveRow = function(cnReq) {
        $location.path('/reports/finance/CNRequestApprove/' + cnReq);
    }

    $scope.editRow = function(cnReq) {
        $location.path('/reports/finance/CNRequestEdit/' + cnReq);
    }

});

app.controller('CNRequestAddCtrl', function($filter, $scope,$controller, $rootScope, $http, $location, logger, ngDialog, utilsService, $state, sharedProperties, $window, $timeout,$stateParams) {
    $scope.rowCollection = [];
    $scope.offsetCount = 0;
    $scope.limitCount = 10;
    $scope.itemsByPage = 150;
    $scope.edit = false;

    $scope.userId = '';
    
    
   
    
    
    
    
    
    $stateParams.invoiceNo = $location.search().invoiceNo;
   // alert("First:"+$stateParams.cnType);
    
    $scope.removeCredRow = function(table) {
        $scope.tablerow = [];
        angular.forEach(table, function(row, index) {
            var check = row.select;
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            } else {
            }
        });
        angular.forEach($scope.tablerow, function(row, index) {
            row.slNo = index + 1;
        });
        $scope.cnReq.credittables = $scope.tablerow;
        // $scope.totalAmountCalculation();
        var cnamt1 = 0;
        for (var i = 0; i < $scope.cnReq.credittables.length; i++) {
            var cnamt = 0;
            var cntempamt = $scope.cnReq.credittables[i].bcamount;
            cnamt = cntempamt;
            cnamt1 += cnamt;
            $scope.cnReq.creditAmount = cnamt1;
        }

    };
    

    

    $http.post('app/dashboard/getUserObj').success(function(datas) {
        $scope.userId = datas.userId;
    }).error(function(datas) {
    });
    $http.get('app/Quotation/getPayer').success(function(datas) {
        $scope.payerList = datas;
    }).error(function(datas) {
    });

    $scope.departmentList = [];
    $http.get('app/dispute/departmentListforCNReq').success(function(data) {
        if (data != null) {
            debugger;
            $scope.departmentList = data;
        }

    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });

    $scope.cnTypeList = [];
    $scope.cnTypeList = [ {
        id : 'P',
        text : 'Partial CN'
    }, {
        id : 'F',
        text : 'Full CN'
    }, {
        id : 'A',
        text : 'Additional debit note'
    } ];
    
    
    
    $scope.invoicedtlamount = 0.0;
    $scope.dtldisabled = true;
    $scope.$watch('cnReq.cnType', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            if (newValue == 'F') {
                var amount = 0.0;
                $scope.dtldisabled = true;
                angular.forEach($scope.invoicedtlamount, function(bean, idx) {
                    amount = amount + parseFloat(bean.tcamount);
                });
                $scope.cnReq.cnamount = amount;
                $scope.cnReq.credittables = angular.copy($scope.invoicedtlamount);
                $scope.cnamountCalculation();
            } else if (newValue == 'P') {
                $scope.dtldisabled = false;
            }
        }

    });
    
   
    
    $scope.catCNList = [];
    $scope.catCNList = [ {
        id : 'C',
        text : 'COD'
    }/*
         * , { id : 'M', text : 'INCORRECT MLO' }
         */, {
        id : 'P',
        text : 'INCORRECT PAYER'
    }, {
        id : 'TI',
        text : 'INCORRECT TDR INPUT'
    }, {
        id : 'DB',
        text : 'INCORRECT DF BILLING'
    }, {
        id : 'RD',
        text : 'RATE DISPUTE'
    }, {
        id : 'SE',
        text : 'SYSTEM ERROR'
    }, {
        id : 'W',
        text : 'WAIVER'
    }, {
        id : 'BR',
        text : 'BAF REFUND'
    } ];

    $scope.invoiceNoList = [];

    $('#invoiceNo').selectivity({
        ajax : {
            url : 'app/corgCustomerWise/listInvoice',
            dataType : 'json',
            minimumInputLength : 5,
            quietMillis : 250,
            params : function(term, offset) {
                return {
                    invoiceNo : term,
                    page : 1 + Math.floor(offset / 30)
                };
            },
            processItem : function(item) {
                return {
                    id : item.id,
                    text : item.text,
                    count : item.count
                };
            },
            results : function(data, offset) {
                return {
                    results : data.lCorgList,
                    more : (offset + data.lCorgList.length > data.total_count)
                };
            }
        },
        allowClear : true,
        placeholder : ' ',
        showSearchInputInDropdown : false,
        templates : {
            resultItem : function(item) {
                return ('<div class="selectivity-result-item"  data-item-id="' + item.id + '">' + '<l>' + escape(item.text) + '</l>' + '</div>');
            }
        }
    });
    var invoiceno = $stateParams.invoiceno;
    var quotNo = $stateParams.revQuo;
    $scope.disputesr = false;
    if (invoiceno != undefined && invoiceno != null && invoiceno != "") {
        $scope.disputesr = true;
       /* $scope.edit= true;*/
        var url = 'app/corgCustomerWise/viewInvoice?invoiceNo=' + invoiceno;
        $http.post(url).success(function(data) {
            if (data.success == true) {
                /*$scope.edit= true;*/
                $scope.cnReq = data.lCorgList[0];
                $scope.cnReq.dateRaised = today;

                $scope.creditNoteDtlList(invoiceno);
                $scope.changeFirst(invoiceno, quotNo);
              
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }
    $('#invoice').selectivity({
        ajax : {
            url : 'app/corgCustomerWise/listInvoice',
            dataType : 'json',
            minimumInputLength : 5,
            quietMillis : 250,
            params : function(term, offset) {
                return {
                    invoiceNo : term.toUpperCase(),
                    page : 1 + Math.floor(offset / 30)
                };
            },
            processItem : function(item) {
                return {
                    id : item.id,
                    text : item.text,
                    count : item.count
                };
            },
            results : function(data, offset) {
                return {
                    results : data.lCorgList,
                    more : (offset + data.lCorgList.length > data.total_count)
                };
            }
        },
        allowClear : true,
        placeholder : ' ',
        showSearchInputInDropdown : false,
        templates : {
            resultItem : function(item) {
                return ('<div class="selectivity-result-item"  data-item-id="' + item.id + '">' + '<l>' + escape(item.text) + '</l>' + '</div>');
            }
        }
    });

    $scope.cnReq = {
        dateRaised : ''
    };

   
   
    
    $('#date_raised').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    });

    var today = new Date();
    var dd = today.getDate();
    var mm = today.getMonth() + 1;

    var yyyy = today.getFullYear();
    if (dd < 10) {
        dd = '0' + dd
    }
    if (mm < 10) {
        mm = '0' + mm
    }
    var today = dd + '/' + mm + '/' + yyyy;
    $scope.cnReq.dateRaised = today;
    $http.get('app/commonUtility/getCrDtlAccountHeadData').success(function(datas) {
        $scope.crdtlAcctHeadList = datas.commonUtilityBean;
    }).error(function(data) {
    });

    $('#invoice').on('selectivity-selected', function(obj) {
        var invoice = obj.id;
        // var quotNo = $('#quotNo').val();

        console.log("-------");
        console.log(obj);
        if (obj.item.count > 0) {
            logger.logError("CN Request already generated with invoice (" + invoice + ").");
            $("#invoice .selectivity-single-select-input").val('');
        } else {

            var url = 'app/corgCustomerWise/viewInvoice?invoiceNo=' + invoice;
            $http.post(url).success(function(data) {
                if (data.success == true) {
                    $scope.cnReq = data.lCorgList[0];
                    $scope.cnReq.dateRaised = today;

                    $scope.creditNoteDtlList(invoice);
                    $scope.changeFirst(invoiceno, quotNo);

                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });

        }
    });
    $scope.bcamountCalculation = function(tcamount, index, row) {

        // row.tcamount =parseFloat(tcamount);
        if ($scope.cnReq.exchangeRate != 0 && $scope.cnReq.exchangeRate != "" && $scope.cnReq.exchangeRate != undefined) {
            var bcAmt = (parseFloat(tcamount) / $scope.cnReq.exchangeRate).toFixed(2);
            row.bcamount = bcAmt;
            $scope.cnamountCalculation();
        } else {
            $scope.cnReq.exchangeSRate = 1.0;
            var bcAmt = (parseFloat(tcamount) / $scope.cnReq.exchangeRate).toFixed(2);
            row.bcamount = bcAmt;
            $scope.cnamountCalculation();
        }

    }
    $scope.checkIsNaN = function(value) {
        if (isNaN(value))
            value = 0

        return value;
    }
    $scope.tcamountCalculation = function(bcamount, index, row) {
        /*
         * if(row.tcamount!=undefined && row.tcamount!=0 && row.tcamount!=""){
         * var tcamount =
         * Number((parseFloat(row.tcamount)/parseFloat(bcamount)));
         * $scope.cnReq.exchangeRate =
         * parseFloat($scope.checkIsNaN(tcamount)).toFixed(3); } else
         */if ($scope.cnReq.exchangeRate != undefined && $scope.cnReq.exchangeRate != 0 && $scope.cnReq.exchangeRate != "") {
            var tcamount = Number((parseFloat(bcamount) * $scope.cnReq.exchangeRate));
            row.tcamount = parseFloat($scope.checkIsNaN(tcamount)).toFixed(3);
            $scope.cnamountCalculation();

        } else {
            $scope.cnReq.exchangeRate = 1;
            var bcamount = Number((parseFloat(bcamount) * $scope.cnReq.exchangeRate));
            row.bcamount = parseFloat($scope.checkIsNaN(bcamount)).toFixed(3);
            $scope.cnamountCalculation();
        }

    }

    $scope.cnamountCalculation = function() {
        var cnamt1 = 0;
        $scope.cnReq.creditAmount = 0;
        for (var i = 0; i < $scope.cnReq.credittables.length; i++) {
            var cnamt = 0;
            var cntempamt = $scope.cnReq.credittables[i].bcamount;
            cnamt = cntempamt;
            cnamt1 += parseFloat(cnamt);
            $scope.cnReq.creditAmount = cnamt1;
        }

    }

    if (quotNo == null) {
        quotNo = "";

    }

    $scope.creditNoteDtlList = function(invoiceNo) {

        $http.get('app/creditNote/getCreditDtlFromInv?invoiceNo=' + invoiceNo).success(function(datas) {
            if (datas.length > 0) {
                $scope.cnReq.credittables = datas;
                $scope.cnReq.credittables.revQuo = null;
                var amount = 0.0;
                $scope.invoicedtlamount = angular.copy(datas);
                angular.forEach($scope.cnReq.credittables, function(bean, idx) {
                    amount = amount + parseFloat(bean.tcamount);
                });
                $scope.cnReq.cnamount = amount;

            }
        }).error(function(data) {
        });
        $http.get('app/corgCustomerWise/getInvoiceDetails?invoiceno=' + invoiceNo).success(function(datas) {
            if (datas.length > 0) {
                var invList = datas;
                $scope.cnReq.invoiceDate = invList[0].invoiceDate;
                $scope.cnReq.currencyCode = invList[0].currencyCode;
                $scope.cnReq.exchangeRate = invList[0].exgRate;
                $scope.cnReq.invoiceAmount = (invList[0].invoiceAmount).toFixed(2);
                $scope.cnReq.caCount = invList[0].caCount;
                $scope.cnReq.newBl = invList[0].newBl;
                $scope.cnReq.newPol = invList[0].newPol;
                $scope.cnReq.newPod = invList[0].newPod;

            }
        }).error(function(data) {
        });
        $scope.cnflag=false;
        if($stateParams.cnType!="null"){
            debugger
            $scope.cnflag=true;
            $scope.cnReq.cnType = $stateParams.cnType;
           // alert("Second:"+$scope.cnReq.cnType);
            
            }
        $scope.changeFirst(invoiceNo, $scope.cnReq.revQuo);
        /*
         * $http.get('app/creditNote/getActualInvDtl',
         * $scope.cnReq).success(function(datas) { // if (datas.length > 0) {
         * $scope.cnReq.actualInvtables = datas.actualInvList;
         * $scope.cnReq.rebillInvtables = datas.rebillInvList;
         * 
         * $scope.cnReq.invoiceAmount = datas.invoiceAmount;
         * $scope.cnReq.rebillamt = datas.rebillamt; $scope.cnReq.credBCAmount =
         * datas.credBCAmount; $scope.cnReq.creditAmount = datas.creditAmount;
         * $scope.cnReq.narration = datas.narration; // }
         * }).error(function(data) { });
         */

    }

    $scope.change = function(invoiceNo, quotNo) {
        debugger
        if ($scope.cnReq.newBl == "" || $scope.cnReq.newBl == null || $scope.cnReq.newBl == "undefined") {

            if (quotNo == null || quotNo == '') {
                $scope.cnReq.revQuo = '';
            } else {

                $scope.cnReq.revQuo = quotNo;
            }  
   /*         var companyCode = "C0001";
            $http.post('app/corgCustomerWise/getHdrDtlforRebill?invoiceno=' + invoiceNo).success(function(datas1) {
           
                $scope.cnRebillHdr.currencyCode = datas1.currencyCode;
                $scope.cnRebillHdr.exchangeRate = datas1.exchangeRate;
                $scope.cnRebillHdr.vesselName = datas1.vesselName;
                $scope.cnRebillHdr.voyage = datas1.voyage;
                $scope.cnRebillHdr.bl = datas1.bl;
                $scope.cnRebillHdr.serviceName = datas1.serviceName;
                $scope.cnRebillHdr.mloName = datas1.mloName;
                $scope.cnRebillHdr.customerName = datas1.customerName;
                $scope.cnRebillHdr.pol = datas1.pol;
                $scope.cnRebillHdr.pod = datas1.pod;
                $scope.cnRebillHdr.fpod = datas1.fpod;
                $scope.cnRebillHdr.blRelated = datas1.blRelated;
                $scope.cnRebillHdr.quotationNumber = quotNo;
                $scope.cnRebillHdr.companyCode = companyCode;
                $scope.cnRebillHdr.subject = "REBILLED AGAINST INV NO " + invoiceNo;
                $scope.cnRebillHdr.invoiceDate =  today;
                $scope.cnRebillHdr.InvoiceNo = invoiceNo;
            }).error(function(data) {
            });
            */
	
			$http.post('app/corgCustomerWise/getRevQuotationDtl', $scope.cnReq).success(function(datas) {
			if (datas.validQuote == "True") {
            $http.post('app/corgCustomerWise/getActualInvDtl', $scope.cnReq).success(function(datas) {

                $scope.cnReq.actualInvtables = datas.actualInvList;
                $scope.cnReq.rebillInvtables = datas.rebillInvList;
                $scope.cnReq.difftables = datas.diffInvList;
               /* $scope.cnReqforRebill.rebillInvforRebillTable = datas.rebillInvforRebillList;*/
               /* var rebilLength = datas.rebillInvforRebillList.length;
                $scope.cnReq.rebillInvforRebillTable=[];
                var j = 0;
                for(var i = 0 ;i < rebilLength-1;i++){
                    $scope.cnReqforRebill.rebillInvforRebillTable[j] = datas.rebillInvforRebillList[i];
                    j++;
                    
                }*/
                $scope.cnReq.invoiceAmount = datas.invoiceAmount;
                $scope.cnReq.rebillamt = datas.rebillamt;
                $scope.cnReq.credBCAmount = datas.credBCAmount;
                $scope.cnReq.creditAmount = datas.creditAmount;
                $scope.cnReq.narration = datas.narration;
                $scope.cnReq.penaltypayer = datas.mloName;
                if (datas.validQuote == "True") {
                    if (datas.rebillInvList.length > 1) {
                        $scope.cnReq.rebillInvtables = datas.rebillInvList;
                    } else {
                        logger.logError("Revised Quotation's Pol or Pod is not Match!!");
                    }

                } else {
                    logger.logError("Not a valid Quotation!!");

                }

            }).error(function(data) {
            });			
			} else {
					if (datas.errorMessage != null && datas.errorMessage != '' && datas.errorMessage != undefined) {
                    	logger.logError(datas.errorMessage);
						$scope.cnReq.revQuo = '';
					}
			}
            }).error(function(data) {
            });

        }

        else {
            // $scope.cnReq.pol = $scope.cnReq.newPol;
            // $scope.cnReq.pod = $scope.cnReq.newPod;

            if (quotNo == null || quotNo == '') {
                $scope.cnReq.revQuo = '';
            } else {

                $scope.cnReq.revQuo = quotNo;
            }
			
			$http.post('app/corgCustomerWise/getRevQuotationDtl', $scope.cnReq).success(function(datas) {
			if (datas.validQuote == "True") {
            $http.post('app/corgCustomerWise/getActualInvDtl', $scope.cnReq).success(function(datas) {
                // if (datas.length > 0) {
                $scope.cnReq.actualInvtables = datas.actualInvList;
                $scope.cnReq.rebillInvtables = datas.rebillInvList;
                $scope.cnReq.difftables = datas.diffInvList;
                
                $scope.cnReq.invoiceAmount = datas.invoiceAmount;
                $scope.cnReq.rebillamt = datas.rebillamt;
                $scope.cnReq.credBCAmount = datas.credBCAmount;
                $scope.cnReq.creditAmount = datas.creditAmount;
                $scope.cnReq.narration = datas.narration;
                $scope.cnReq.penaltypayer = datas.mloName;
                if (datas.validQuote == "True") {
                    if (datas.rebillInvList.length > 1) {
                        $scope.cnReq.rebillInvtables = datas.rebillInvList;
                    } else {
                        logger.logError("Revised Quotation's Pol or Pod is not Match!!");
                    }

                } else {
                    logger.logError("Not a valid Quotation!!");

                }

                // }
            }).error(function(data) {
            });			
			} else {
					if (datas.errorMessage != null && datas.errorMessage != '' && datas.errorMessage != undefined) {
                    	logger.logError(datas.errorMessage);
						$scope.cnReq.revQuo = '';
					}
			}
            }).error(function(data) {
            });

        }

    }

    $scope.changeFirst = function(invoiceNo, quotNo) {
        debugger
        if ($scope.cnReq.newBl == "" || $scope.cnReq.newBl == null || $scope.cnReq.newBl == "undefined") {

            if (quotNo == null || quotNo == '') {
                $scope.cnReq.revQuo = '';
            } else {

                $scope.cnReq.revQuo = quotNo;
            }

			$http.post('app/corgCustomerWise/getRevQuotationDtl', $scope.cnReq).success(function(datas) {
			if (datas.validQuote == "True") {
            $http.post('app/corgCustomerWise/getActualInvDtl', $scope.cnReq).success(function(datas) {

                $scope.cnReq.actualInvtables = datas.actualInvList;
                $scope.cnReq.rebillInvtables = datas.rebillInvList;
                $scope.cnReq.difftables = datas.diffInvList;
                
                $scope.cnReq.invoiceAmount = datas.invoiceAmount;
                $scope.cnReq.rebillamt = datas.rebillamt;
                $scope.cnReq.credBCAmount = datas.credBCAmount;
                $scope.cnReq.creditAmount = datas.creditAmount;
                $scope.cnReq.narration = datas.narration;
                $scope.cnReq.penaltypayer = datas.mloName;

            }).error(function(data) {
            });			
			} else {
					if (datas.errorMessage != null && datas.errorMessage != '' && datas.errorMessage != undefined) {
                    	logger.logError(datas.errorMessage);
						$scope.cnReq.revQuo = '';
					}
			}
            }).error(function(data) {
            });

        }

        else {
            // $scope.cnReq.pol = $scope.cnReq.newPol;
            // $scope.cnReq.pod = $scope.cnReq.newPod;

            if (quotNo == null || quotNo == '') {
                $scope.cnReq.revQuo = '';
            } else {

                $scope.cnReq.revQuo = quotNo;
            }

			$http.post('app/corgCustomerWise/getRevQuotationDtl', $scope.cnReq).success(function(datas) {
			if (datas.validQuote == "True") {	
            $http.post('app/corgCustomerWise/getActualInvDtl', $scope.cnReq).success(function(datas) {
                // if (datas.length > 0) {
                $scope.cnReq.actualInvtables = datas.actualInvList;
                $scope.cnReq.rebillInvtables = datas.rebillInvList;
                $scope.cnReq.difftables = datas.diffInvList;
                
                $scope.cnReq.invoiceAmount = datas.invoiceAmount;
                $scope.cnReq.rebillamt = datas.rebillamt;
                $scope.cnReq.credBCAmount = datas.credBCAmount;
                $scope.cnReq.creditAmount = datas.creditAmount;
                $scope.cnReq.narration = datas.narration;
                $scope.cnReq.penaltypayer = datas.mloName;

                // }
            }).error(function(data) {
            });			
			} else {
					if (datas.errorMessage != null && datas.errorMessage != '' && datas.errorMessage != undefined) {
                    	logger.logError(datas.errorMessage);
						$scope.cnReq.revQuo = '';
					}
			}
            }).error(function(data) {
            });

        }

    }

    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
    
    
    
/*    $scope.generateRebillMail = function(invoiceNo) {

        var obj={
                bean: $scope.cnRebillHdr,
                GIDtl:$scope.cnReqforRebill.rebillInvforRebillTable
        };
        
        $scope.calculateTotalAmount($scope.cnReqforRebill.rebillInvforRebillTable);
        // $scope.generalinvoice.InvoiceDate = $("#txtInvoiceDate").val();
     
         $http.post('app/generalinvoice/saveAutoGI', obj).success(function(data) {
             if (data.success == true) {
             
                     logger.logSuccess("Created successfully!");
                     $location.path("/invoice/generalinvoice/list");
                 
             } else {
                 if(data.message != null && data.message !=''){
                     logger.logError(data.message);
                 }else{
                 logger.logError("Unable to Save");
                 }
             }
         }).error(function(data) {
         });
    };
    */
    
    $scope.calculateTotalAmount = function(tables) {
        
       /* var TotalBCamount = 0.0, TotalTCamount = 0.0;
        angular.forEach(tables, function(row, index) {
            TotalBCamount = (parseFloat(TotalBCamount) + parseFloat(row.bcAmount)).toFixed(2);
            TotalTCamount = (parseFloat(TotalTCamount) + parseFloat(row.tcAmount)).toFixed(2);
            if($scope.cnRebillHdr.CompanyCode=='C0001'){
            TotalBCamount = (parseFloat(TotalBCamount) + parseFloat(row.vatBcAmount)).toFixed(2);
            TotalTCamount = (parseFloat(TotalTCamount) + parseFloat(row.vatTcAmount)).toFixed(2);
            }

        });
        $scope.generalinvoice.TotalBCamount = TotalBCamount;
        $scope.generalinvoice.TotalTCamount = TotalTCamount;*/
    };

    
    
    
    $scope.save = function() {

        $('#savebutton').attr('disabled', true);
        $scope.cnReq.dateRaised = $('#dateRaised').val();
        $scope.cnReq.approval = "Pending for 1st level approval";
        var isvalid = true;
        var msg = "";
        /*if ($scope.checkundefined($scope.cnReq.cnType)) {
            msg = msg + "<li>CN TYPE :Field is required.</li>";
            isvalid = false;
        }*/
        if ($scope.checkundefined($scope.cnReq.invoiceNo)) {
            msg = msg + "<li>INVOICE NO :Field is required.</li>";
            isvalid = false;
        }
        if ($scope.checkundefined($scope.cnReq.files) || $scope.cnReq.files.length == 0) {
            msg = msg + "<li>File Upload :File is required.</li>";
            isvalid = false;
        }

        if ($scope.checkundefined($scope.cnReq.catCN)) {
            msg = msg + "<li>Category Of CN :Field is required.</li>";
            isvalid = false;
        }
        if ($scope.checkundefined($scope.cnReq.expCN)) {
            msg = msg + "<li>Detailed Explanation For The CN Request :Field is required.</li>";
            isvalid = false;
        }
        /*
         * if ($scope.checkundefined($scope.cnReq.reqFee)) { msg = msg + "<li>Requesting
         * Office :Field is required.</li>"; isvalid = false; }
         */
        if ($scope.checkundefined($scope.cnReq.department)) {
            msg = msg + "<li>Department :Field is required.</li>";
            isvalid = false;
        }
        if ($scope.checkundefined($scope.cnReq.person)) {
            msg = msg + "<li>Person :Field is required.</li>";
            isvalid = false;
        }
       /* if ($scope.checkundefined($scope.cnReq.rebill) && $scope.cnReq.cnType == 'F' && ($scope.userId == 'M001' || $scope.userId == 'E151' || $scope.userId == 'E458' || $scope.userId == 'E527')) {
            msg = msg + "<li>Rebill Invoice :Field is required.</li>";
            isvalid = false;
        }*/
        var amount = 0.0;

        angular.forEach($scope.cnReq.credittables, function(bean, idx) {
            amount = amount + parseFloat(bean.bcamount);
        });

//        $scope.cnReq.cnamount = amount;
//        if (!$scope.checkundefined($scope.cnReq.cnamount) && $scope.cnReq.cnamount > 0 && !$scope.checkundefined($scope.cnReq.cnType) && $scope.cnReq.cnType == 'P') {
//            var per = $scope.cnReq.invoiceAmount * 0.75;
//            if (per <= $scope.cnReq.cnamount) {
//                msg = msg + "<li>Please recheck TC/BC amount</li>";
//                isvalid = false;
//            }
//        }

      
      
        if (!isvalid) {
            logger.logError(msg);
            $('#savebutton').attr('disabled', false);
        } else {

            $http.post('app/corgCustomerWise/save', $scope.cnReq).success(function(data) {
                if (data.success == true) {
                    logger.logSuccess("Saved Successfully");
                    $scope.cnReq.code = data.code;
                    $http.post('app/corgCustomerWise/sendReqMail', $scope.cnReq).success(function(data) {

                        if (data.success == true) {
                            logger.logSuccess("Mail Sent successfully!");
                            // $scope.getPaymentOrderList();
                        } else {
                            logger.logError("Mail Sent unSuccesfull");

                        }
                    })
                    if ($scope.files.length > 0) {

                        angular.forEach($scope.files, function(files, index) {
                            var frmData = new FormData();
                            frmData.append("file", files);
                            frmData.append("quotation", data.code);
                            $.ajax({
                                type : "POST",
                                url : "app/Quotation/saveuploadfile",
                                data : frmData,
                                contentType : false,
                                processData : false,
                                success : function(result) {
                                }
                            });
                        });

                    }
                    $('#savebutton').attr('disabled', false);

                    $state.go('app.reports.finance.CNRequest');
                } else {
                    $('#savebutton').attr('disabled', false);

                    logger.logError("Error Please Try Again");
                }
            }).error(function(data) {
                $('#savebutton').attr('disabled', false);

                logger.logError("Error Please Try Again");
            });

        }
    }
    $scope.downloadNewFile = function(id) {
        $("#tbnewExport" + id).bind('click', function() {
            // alert('clicked');

        });
        $("#tbnewExport" + id).simulateClick('click');
    }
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
    $scope.deleteuploadfiles = function(filename) {
        $scope.tempfiles = [];
        $scope.tempfilename = [];
        angular.forEach($scope.files, function(row, index) {
            if (filename != row.name) {
                $scope.tempfiles.push(row);
            }

        });

        angular.forEach($scope.cnReq.files, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });
        $scope.files = $scope.tempfiles;
        $scope.cnReq.files = $scope.tempfilename;

    }
    $scope.cancel = function() {
        $state.go('app.reports.finance.CNRequest');
    }
    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    $scope.files = [];
    $scope.cnReq.files = [];
    $scope.adduploadfiles = function() {
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.cnReq.files, {
                filename : $scope.excelfile.name
            }, true);
        }

		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + " same file already added");
		} else {
			var frmData = new FormData();
			frmData.append("file", $scope.excelfile);
			$.ajax({
				type: "POST",
				url: "app/commonUtility/validateFile",
				data: frmData,
				contentType: false,
				processData: false,
				success: function(result) {
					if (!result.success) {
						logger.logError(result.message);
					} else {
						$timeout(function() {
							$scope.files.push($scope.excelfile);
							if ($scope.checkundefined($scope.cnReq.files)) {
								$scope.cnReq.files = [];
							}
							$scope.cnReq.files.push({
								filename: $scope.excelfile.name,
								filepath: '',
								cnno: ''
							});
						}, 1000);
					}
				}
			});

		}

	}
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
    

});

app.controller('invoiceMailCtrl', function($scope, $http, ngDialog, logger, data) {
    console.log(data.invoice);
    $scope.SendConfirm = function() {/*
        $http.get('app/invoice/sendMail?invoiceno=' + data.invoice + '&selectedDropDown=' + data.selection).success(function(data) {
            if (data.success == true) {
                logger.logSuccess("Mail Sent Successfully!");
                
                 * $scope.rowCollection =
                 * $scope.rowCollection.filter(function(obj) { return
                 * obj.voucherNo !== sInvoiceNo; });
                 
                ngDialog.close();
            } else {
                logger.logError("Mail Not Sent!");
                ngDialog.close();
            }
        }).error(function(data) {
            console.log("data" + data);
        });

    */}

    $scope.closeDialog = function() {
        ngDialog.close();
    };
});


app.controller('CNRequestApproveCtrl', function($filter, $scope, $rootScope, $http, $location, logger, ngDialog, utilsService, $state, sharedProperties, $window,$timeout, $stateParams) {

    
    $scope.enableRebill = false;
    $scope.Isapp = false;
    $scope.IsRapp = false
    $scope.cnReqforRebill = {
            accountHead: '',
            accountHeadName:'',
            agentCode: '',
            bcAmount: 0,
            companyCode: '',
            containerNo: '',
            costCenter: '',
            countryCode: '',
            customerCode: '',
            departmentCode: '',
            designationCode: '',
            employeeCode: '',
            exvoyage: '',
            fromCurrency: '',
            imco: '',
            narration: '',
            narrationgl: '',
            pod: '',
            pol: '',
            portCode: '',
            portSequence: '',
            quantityFO: '',
            quantityGO: '',
            sectorCode: '',
            sectorName: '',
            stackSizeType: '',
            subAccountCode:'',
            subAccountName: '',
            subGroupCode: '',
            subGroupName: '',
            supplierCode: '',
            tcAmount: 0,
            toCurrency: 0,
            totalWeight: 0,
            vatAccount: '',
            vatBcAmount: '', 
            vatPerc:'',
            vatTcAmount: '',
            vatType: '',
            vatbcamount: 0,
            vattcamount: 0,
            vesselCode:'',
            voyageCode: ''
   
            
};
    
    $scope.cnReqforRebill.rebillInvforRebillTable = [];
    
    $scope.cnRebillHdr = {
            
            accountName:'', 
            blRelated: true,
            company: '',
            companyCode: '',
            currencyCode: '',
            currencyName: '',
            customerName: '',
            exchangeRate: 0,
            exchangeRateFrom:'',
            exchangeRateTo: '',
            invoiceDate: '',
            InvoiceNo:'',
            mloName: '',
            pod: '',
            pol: '',
            quotationNumber: '',
            serviceName: '',
            subject: '',
            totalBCamount: '',
            totalTCamount: '',
            unit20: '',
            unit40: '',
            vesselName: '',
            voyage:'',
            bl: '',
            currencyValue: '',
            fpod: '',
            fraction:'',
            fromCurrency: '',
            toCurrency: ''
};
    
    
    
    $scope.enRebill= function(rebilval){
        if(rebilval == 'Yes')
            {
            $scope.enableRebill = true;
            }
        else{
            $scope.enableRebill = false;
        }
        
    }  
    
    
    
    
    
    $scope.cnReq = {
        dateRaised : ''
    };
    $scope.disputesr = false;
    $('#date_raised').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    });

    var today = new Date();
    var dd = today.getDate();
    var mm = today.getMonth() + 1;

    var yyyy = today.getFullYear();
    if (dd < 10) {
        dd = '0' + dd
    }
    if (mm < 10) {
        mm = '0' + mm
    }
    var today = dd + '/' + mm + '/' + yyyy;
    $scope.cnReq.dateRaised = today;

    $scope.cnTypeList = [];
    $scope.cnTypeList = [ {
        id : 'P',
        text : 'Partial CN'
    }, {
        id : 'F',
        text : 'Full CN'
    },

    {
        id : 'A',
        text : 'Additional debit note'
    } ];

    $scope.userId = '';
    $http.post('app/dashboard/getUserObj').success(function(datas) {
        $scope.userId = datas.userId;
    }).error(function(datas) {
    });
    $scope.invoicedtlamount = 0.0;
    $scope.dtldisabled = true;

    $scope.creditNoteDtlList = function(invoiceNo) {
        $http.get('app/creditNote/getCreditDtlFromInv?invoiceNo=' + invoiceNo).success(function(datas) {
            if (datas.length > 0) {
                $scope.cnReq.credittables = datas;
                var amount = 0.0;
                $scope.invoicedtlamount = angular.copy(datas);
                angular.forEach($scope.cnReq.credittables, function(bean, idx) {
                    amount = amount + parseFloat(bean.tcamount);
                });
                $scope.cnReq.cnamount = amount;
               

            }
        }).error(function(data) {
        });
        $http.get('app/corgCustomerWise/getInvoiceDetails?invoiceno=' + invoiceNo).success(function(datas) {
            if (datas.length > 0) {
                var invList = datas;
                $scope.cnReq.invoiceDate = invList[0].invoiceDate;
                $scope.cnReq.currencyCode = invList[0].currencyCode;
                $scope.cnReq.exchangeRate = invList[0].exgRate;
                $scope.cnReq.invoiceAmount = (invList[0].invoiceAmount).toFixed(2);

            }
        }).error(function(data) {
        });

        $scope.changeFirst( invoiceNo , $scope.cnReq.revQuo);

        
    }

    
    $scope.change = function(invoiceNo, quotNo) {
        debugger
        if ($scope.cnReq.newBl == "" || $scope.cnReq.newBl == null || $scope.cnReq.newBl == "undefined") {

            if (quotNo == null || quotNo == '') {
                $scope.cnReq.revQuo = '';
            } else {

                $scope.cnReq.revQuo = quotNo;
            }

			$http.post('app/corgCustomerWise/getRevQuotationDtl', $scope.cnReq).success(function(datas) {
			if (datas.validQuote == "True") {	
            $http.post('app/corgCustomerWise/getActualInvDtl', $scope.cnReq).success(function(datas) {

                $scope.cnReq.actualInvtables = datas.actualInvList;
                $scope.cnReq.rebillInvtables = datas.rebillInvList;
                $scope.cnReq.difftables = datas.diffInvList;
                
                $scope.cnReq.invoiceAmount = datas.invoiceAmount;
                $scope.cnReq.rebillamt = datas.rebillamt;
                $scope.cnReq.credBCAmount = datas.credBCAmount;
                $scope.cnReq.creditAmount = datas.creditAmount;
                $scope.cnReq.narration = datas.narration;
                $scope.cnReq.penaltypayer = datas.mloName;
                if (datas.validQuote == "True") {
                    if (datas.rebillInvList.length > 1) {
                        $scope.cnReq.rebillInvtables = datas.rebillInvList;
                    } else {
                        logger.logError("Revised Quotation's Pol or Pod is not Match!!");
                    }

                } else {
                    logger.logError("Not a valid Quotation!!");

                }

            }).error(function(data) {
            });			
			} else {
					if (datas.errorMessage != null && datas.errorMessage != '' && datas.errorMessage != undefined) {
                    	logger.logError(datas.errorMessage);
						$scope.cnReq.revQuo = '';
					}
			}
            }).error(function(data) {
            });

        }

        else {
            // $scope.cnReq.pol = $scope.cnReq.newPol;
            // $scope.cnReq.pod = $scope.cnReq.newPod;

            if (quotNo == null || quotNo == '') {
                $scope.cnReq.revQuo = '';
            } else {

                $scope.cnReq.revQuo = quotNo;
            }

			$http.post('app/corgCustomerWise/getRevQuotationDtl', $scope.cnReq).success(function(datas) {
			if (datas.validQuote == "True") {	
            $http.post('app/corgCustomerWise/getActualInvDtl', $scope.cnReq).success(function(datas) {
                // if (datas.length > 0) {
                $scope.cnReq.actualInvtables = datas.actualInvList;
                $scope.cnReq.rebillInvtables = datas.rebillInvList;
                $scope.cnReq.difftables = datas.diffInvList;
                
                $scope.cnReq.invoiceAmount = datas.invoiceAmount;
                $scope.cnReq.rebillamt = datas.rebillamt;
                $scope.cnReq.credBCAmount = datas.credBCAmount;
                $scope.cnReq.creditAmount = datas.creditAmount;
                $scope.cnReq.narration = datas.narration;
                $scope.cnReq.penaltypayer = datas.mloName;
                if (datas.validQuote == "True") {
                    if (datas.rebillInvList.length > 1) {
                        $scope.cnReq.rebillInvtables = datas.rebillInvList;
                    } else {
                        logger.logError("Revised Quotation's Pol or Pod is not Match!!");
                    }

                } else {
                    logger.logError("Not a valid Quotation!!");

                }

                // }
            }).error(function(data) {
            });			
			} else {
					if (datas.errorMessage != null && datas.errorMessage != '' && datas.errorMessage != undefined) {
                    	logger.logError(datas.errorMessage);
						$scope.cnReq.revQuo = '';
					}
			}
            }).error(function(data) {
            });

        }

    }

    
    
    
    $scope.changeFirst = function(invoiceNo, quotNo) {
        debugger
        if ($scope.cnReq.newBl == "" || $scope.cnReq.newBl == null || $scope.cnReq.newBl == "undefined") {

            if (quotNo == null || quotNo == '') {
                $scope.cnReq.revQuo = '';
            } else {

                $scope.cnReq.revQuo = quotNo;
            }
			$http.post('app/corgCustomerWise/getRevQuotationDtl', $scope.cnReq).success(function(datas) {
			if (datas.validQuote == "True") {	
            $http.post('app/corgCustomerWise/getActualInvDtl', $scope.cnReq).success(function(datas) {

                $scope.cnReq.actualInvtables = datas.actualInvList;
                $scope.cnReq.rebillInvtables = datas.rebillInvList;
                $scope.cnReq.difftables = datas.diffInvList;
                
                $scope.cnReq.invoiceAmount = datas.invoiceAmount;
                $scope.cnReq.rebillamt = datas.rebillamt;
                $scope.cnReq.credBCAmount = datas.credBCAmount;
                $scope.cnReq.creditAmount = datas.creditAmount;
                $scope.cnReq.narration = datas.narration;
                $scope.cnReq.penaltypayer = datas.mloName;

            }).error(function(data) {
            });		
			} else {
					if (datas.errorMessage != null && datas.errorMessage != '' && datas.errorMessage != undefined) {
                    	logger.logError(datas.errorMessage);
						$scope.cnReq.revQuo = '';
					}
			}
            }).error(function(data) {
            });

        }

        else {
            // $scope.cnReq.pol = $scope.cnReq.newPol;
            // $scope.cnReq.pod = $scope.cnReq.newPod;

            if (quotNo == null || quotNo == '') {
                $scope.cnReq.revQuo = '';
            } else {

                $scope.cnReq.revQuo = quotNo;
            }

           $http.post('app/corgCustomerWise/getRevQuotationDtl', $scope.cnReq).success(function(datas) {
			if (datas.validQuote == "True") {
            $http.post('app/corgCustomerWise/getActualInvDtl', $scope.cnReq).success(function(datas) {
                // if (datas.length > 0) {
                $scope.cnReq.actualInvtables = datas.actualInvList;
                $scope.cnReq.rebillInvtables = datas.rebillInvList;
                $scope.cnReq.difftables = datas.diffInvList;
                
                $scope.cnReq.invoiceAmount = datas.invoiceAmount;
                $scope.cnReq.rebillamt = datas.rebillamt;
                $scope.cnReq.credBCAmount = datas.credBCAmount;
                $scope.cnReq.creditAmount = datas.creditAmount;
                $scope.cnReq.narration = datas.narration;
                $scope.cnReq.penaltypayer = datas.mloName;

                // }
            }).error(function(data) {
            });		
			} else {
					if (datas.errorMessage != null && datas.errorMessage != '' && datas.errorMessage != undefined) {
                    	logger.logError(datas.errorMessage);
						$scope.cnReq.revQuo = '';
					}
			}
            }).error(function(data) {
            });

        }

    }
    

    $scope.$watch('cnReq.cnType', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            if (newValue == 'F') {
                $scope.creditNoteDtlList($scope.cnReq.invoiceNo);

            } else if (newValue == 'P') {
                $scope.dtldisabled = false;
            }
        }

    });
    $scope.bcamountCalculation = function(tcamount, index, row) {

        // row.tcamount =parseFloat(tcamount);
        if ($scope.cnReq.exchangeRate != 0 && $scope.cnReq.exchangeRate != "" && $scope.cnReq.exchangeRate != undefined) {
            var bcAmt = (parseFloat(tcamount) / $scope.cnReq.exchangeRate).toFixed(2);
            row.bcamount = bcAmt;
        } else {
            $scope.cnReq.exchangeRate = 1.0;
            var bcAmt = (parseFloat(tcamount) / $scope.cnReq.exchangeRate).toFixed(2);
            row.bcamount = bcAmt;
        }

    }
    $scope.checkIsNaN = function(value) {
        if (isNaN(value))
            value = 0

        return value;
    }
    $scope.tcamountCalculation = function(bcamount, index, row) {
        /*
         * if(row.tcamount!=undefined && row.tcamount!=0 && row.tcamount!=""){
         * var tcamount =
         * Number((parseFloat(row.tcamount)/parseFloat(bcamount)));
         * $scope.cnReq.exchangeRate =
         * parseFloat($scope.checkIsNaN(tcamount)).toFixed(3); } else
         */if ($scope.cnReq.exchangeRate != undefined && $scope.cnReq.exchangeRate != 0 && $scope.cnReq.exchangeRate != "") {
            var tcamount = Number((parseFloat(bcamount) * $scope.cnReq.exchangeRate));
            row.tcamount = parseFloat($scope.checkIsNaN(tcamount)).toFixed(3);

        } else {
            $scope.cnReq.exchangeRate = 1;
            var bcamount = Number((parseFloat(bcamount) * $scope.cnReq.exchangeRate));
            row.bcamount = parseFloat($scope.checkIsNaN(bcamount)).toFixed(3);

        }

    }

    $scope.catCNList = [];
    $scope.catCNList = [ {
        id : 'C',
        text : 'COD'
    }/*
         * , { id : 'M', text : 'INCORRECT MLO' }
         */, {
        id : 'P',
        text : 'INCORRECT PAYER'
    }, {
        id : 'TI',
        text : 'INCORRECT TDR INPUT'
    }, {
        id : 'DB',
        text : 'INCORRECT DF BILLING'
    }, {
        id : 'RD',
        text : 'RATE DISPUTE'
    }, {
        id : 'SE',
        text : 'SYSTEM ERROR'
    }, {
        id : 'W',
        text : 'WAIVER'
    }, {
        id : 'BR',
        text : 'BAF REFUND'
    } ];

    $scope.invoiceNoList = [];

    var cnReq = $stateParams.cnReq;
    if (cnReq != undefined && cnReq != null && cnReq != "") {
        $scope.edit = true;

        $scope.departmentList = [];
        $http.get('app/dispute/departmentListforCNReq').success(function(data) {
            if (data != null) {
                debugger;
                $scope.departmentList = data;
            }

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

        $http.get('app/Quotation/getPayer').success(function(datas) {
            $scope.payerList = datas;

            $http.get('app/commonUtility/getCrDtlAccountHeadData').success(function(datas) {
                $scope.crdtlAcctHeadList = datas.commonUtilityBean;

                var url = 'app/corgCustomerWise/editCNInvoice?cnReq=' + cnReq;
                $http.post(url).success(function(data) {
                    if (data.success == true) {
                        $scope.cnReq = data.lCorgList[0];
                        console.log("*************")
                        console.log($scope.cnReq)
                        $scope.invoicedtlamount = angular.copy($scope.cnReq.credittables);
                        $http.get('app/corgCustomerWise/getInvoiceDetails?invoiceno=' + $scope.cnReq.invoiceNo).success(function(datas) {
                            if (datas.length > 0) {
                                var invList = datas;
                                $scope.cnReq.invoiceDate = invList[0].invoiceDate;
                                $scope.cnReq.currencyCode = invList[0].currencyCode;
                                $scope.cnReq.exchangeRate = invList[0].exgRate;
                                $scope.cnReq.invoiceAmount = (invList[0].invoiceAmount).toFixed(2);

                            }
                        }).error(function(data) {
                        });
                    }
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
            }).error(function(data) {
            });
        }).error(function(datas) {
        });
    }
    
    
    
    
    $scope.change1 = function(invoiceNo, quotNo) {
        debugger
        if ($scope.cnReq.newBl == "" || $scope.cnReq.newBl == null || $scope.cnReq.newBl == "undefined") {

            if (quotNo == null || quotNo == '') {
                $scope.cnReq.revQuo = '';
            } else {

                $scope.cnReq.revQuo = quotNo;
            }  
            var companyCode = "C0001";
            $http.post('app/corgCustomerWise/getHdrDtlforRebill?invoiceno=' + invoiceNo + '&quotno=' + quotNo).success(function(datas1) {
           
                $scope.cnRebillHdr.currencyCode = datas1.currencyCode;
                $scope.cnRebillHdr.exchangeRate = datas1.exchangeRate;
                $scope.cnRebillHdr.vesselName = datas1.vesselName;
                $scope.cnRebillHdr.voyage = datas1.voyage;
                $scope.cnRebillHdr.bl = datas1.bl;
                $scope.cnRebillHdr.serviceName = datas1.serviceName;
                $scope.cnRebillHdr.mloName = datas1.mloName;
                $scope.cnRebillHdr.customerName = datas1.customerName;
                $scope.cnRebillHdr.pol = datas1.pol;
                $scope.cnRebillHdr.pod = datas1.pod;
                $scope.cnRebillHdr.fpod = datas1.fpod;
                $scope.cnRebillHdr.blRelated = datas1.blRelated;
                $scope.cnRebillHdr.quotationNumber = quotNo;
                $scope.cnRebillHdr.companyCode = companyCode;
                $scope.cnRebillHdr.subject = "REBILLED AGAINST INV NO " + invoiceNo;
                $scope.cnRebillHdr.invoiceDate =  today;
                $scope.cnRebillHdr.InvoiceNo = invoiceNo;
            }).error(function(data) {
            });
           $http.post('app/corgCustomerWise/getRevQuotationDtl', $scope.cnReq).success(function(datas) {
			if (datas.validQuote == "True") {
            $http.post('app/corgCustomerWise/getActualInvDtl', $scope.cnReq).success(function(datas) {
               /* $scope.cnReqforRebill.rebillInvforRebillTable = datas.rebillInvforRebillList;*/
                var rebilLength = datas.rebillInvforRebillList.length;
                $scope.cnReq.rebillInvforRebillTable=[];
                $scope.cnReq.actualInvtables = datas.actualInvList;
                $scope.cnReq.rebillInvtables = datas.rebillInvList;
                $scope.cnReq.difftables = datas.diffInvList;
                $scope.cnReq.invoiceAmount = datas.invoiceAmount;
                $scope.cnReq.rebillamt = datas.rebillamt;
                $scope.cnReq.credBCAmount = datas.credBCAmount;
                $scope.cnReq.creditAmount = datas.creditAmount;
                $scope.cnReq.narration = datas.narration;
                $scope.cnReq.penaltypayer = datas.mloName;
                
                var j = 0;
                for(var i = 0 ;i < rebilLength-1;i++){
                    $scope.cnReqforRebill.rebillInvforRebillTable[j] = datas.rebillInvforRebillList[i];
                    j++;
                    
                }
                
                
                if (datas.validQuote == "True") {
                    if (datas.rebillInvList.length > 1) {
                        $scope.cnReq.rebillInvtables = datas.rebillInvList;
                    } else {
                        logger.logError("Revised Quotation's Pol or Pod is not Match!!");
                    }

                } else {
                    logger.logError("Not a valid Quotation!!");

                }

                
            }).error(function(data) {
            });
			
			} else {
					if (datas.errorMessage != null && datas.errorMessage != '' && datas.errorMessage != undefined) {
                    	logger.logError(datas.errorMessage);
						$scope.cnReq.revQuo = '';
					}
			}
            }).error(function(data) {
            });
        }
    }
    
    
    
    $scope.$watchCollection('[cnReq.invoiceNo,cnReq.revQuo]', function(newVal,oldVal) {
        if(($scope.cnReq.invoiceNo!=undefined && $scope.cnReq.invoiceNo!='') && 
                ($scope.cnReq.revQuo!=undefined && $scope.cnReq.revQuo!='')){
        $scope.change1($scope.cnReq.invoiceNo,$scope.cnReq.revQuo);
        }
           
        if(true){
        if(($scope.cnReq.rebInvNo==null || $scope.cnReq.rebInvNo=='' ) && ($scope.cnReq.rebill == 'Yes')){
            
            $scope.IsRapp = true;
            $scope.Isapp = false;
        }
        else{
            $scope.IsRapp = false;
            $scope.Isapp = true;
          }
        
       
        }
        
      /*  if(true){
            if(($scope.cnReq.rebInvNo!=null || $scope.cnReq.rebInvNo!='' )){
                
                $scope.Isapp = true;
            }
            else{
                $scope.Isapp = false;
              }
            }*/
    });
    
  
    
    $scope.Isapprove=function(){
 
                ngDialog.open({
                    template : 'dialogBox',
                    scope :$scope
                });
    }
    
    $scope.boxcancel=function(){
        ngDialog.close();
        
    }
    
    
    
    
    $scope.downloadNewFile = function(id) {
        $("#tbnewExport" + id).bind('click', function() {
            // alert('clicked');

        });
        $("#tbnewExport" + id).simulateClick('click');
    }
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
    
/*    $scope.$watch('cnReq.rebInvNo',function(newValue, oldValue) {
        if (newValue == '' || newValue == null) {
         
          $scope.Isapp =true;
        }
        else{
          $scope.Isapp =false;
        }
        });*/
   
    $scope.approve = function() {
        $('#approvebutton').attr('disabled', true);
        $scope.cnReq.dateRaised = $('#dateRaised').val();
        $scope.cnReq.approval = "Approved";
        var isvalid = true;
        var msg = "";
        if ($scope.checkundefined($scope.cnReq.cnType)) {
            msg = msg + "<li>CN TYPE :Field is required.</li>";
            isvalid = false;
        }
        if ($scope.checkundefined($scope.cnReq.invoiceNo)) {
            msg = msg + "<li>INVOICE NO :Field is required.</li>";
            isvalid = false;
        }
        if ($scope.checkundefined($scope.cnReq.files) || $scope.cnReq.files.length == 0) {
            msg = msg + "<li>File Upload :File is required.</li>";
            isvalid = false;
        }

        if ($scope.checkundefined($scope.cnReq.catCN)) {
            msg = msg + "<li>Category Of CN :Field is required.</li>";
            isvalid = false;
        }
        if ($scope.checkundefined($scope.cnReq.expCN)) {
            msg = msg + "<li>Detailed Explanation For The CN Request :Field is required.</li>";
            isvalid = false;
        }
        if ($scope.checkundefined($scope.cnReq.reqFee)) {
            msg = msg + "<li>Requesting Office :Field is required.</li>";
            isvalid = false;
        }
        if ($scope.checkundefined($scope.cnReq.department)) {
            msg = msg + "<li>Department :Field is required.</li>";
            isvalid = false;
        }
        if ($scope.checkundefined($scope.cnReq.person)) {
            msg = msg + "<li>Person :Field is required.</li>";
            isvalid = false;
        }
        if ($scope.checkundefined($scope.cnReq.rebill) && $scope.cnReq.cnType == 'F' && ($scope.userId == 'M001' || $scope.userId == 'E151' || $scope.userId == 'E458' || $scope.userId == 'E527')) {
            msg = msg + "<li>Rebill Invoice :Field is required.</li>";
            isvalid = false;
        }

        var amount = 0.0;

        angular.forEach($scope.cnReq.credittables, function(bean, idx) {
            amount = amount + parseFloat(bean.bcamount);
        });

       /* $scope.cnReq.cnamount = amount;
        if (!$scope.checkundefined($scope.cnReq.cnamount) && $scope.cnReq.cnamount > 0 && !$scope.checkundefined($scope.cnReq.cnType) && $scope.cnReq.cnType == 'P') {
            var per = $scope.cnReq.invoiceAmount * 0.75;
            if (per <= $scope.cnReq.cnamount) {
                msg = msg + "<li>Please recheck TC/BC amount</li>";
                isvalid = false;
            }
        }*/

        if (!isvalid) {
            $('#approvebutton').attr('disabled', false);
            logger.logError(msg);
        } else {
            
            
      /*      if($scope.cnReq.rebInvNo == null || $scope.cnReq.rebInvNo == '' ){
                var obj={
                        bean: $scope.cnRebillHdr,
                        GIDtl:$scope.cnReqforRebill.rebillInvforRebillTable
                };*/
                
              /*  $scope.calculateTotalAmount($scope.cnReqforRebill.rebillInvforRebillTable);*/
                // $scope.generalinvoice.InvoiceDate = $("#txtInvoiceDate").val();
             
            var obj={
                    bean: $scope.cnRebillHdr,
                    GIDtl:$scope.cnReqforRebill.rebillInvforRebillTable
            };
                 $http.post('app/generalinvoice/saveAutoGIFinal', obj).success(function(data) {
                     if (data.success == true) {
                     
                             logger.logSuccess("Created successfully,Invoice no :"+ data.code);
                        
                             /*$location.path("/invoice/generalinvoice/list");*/
                         
                     } else {
                         if(data.message != null && data.message !=''){
                             logger.logError(data.message);
                         }else{
                         logger.logError("Unable to Save");
                         }
                     }
                 });
          //}
            
            
            $http.post('app/corgCustomerWise/approve', $scope.cnReq).success(function(data) {
                if (data) {
                    if ($scope.files.length > 0) {

                        angular.forEach($scope.files, function(files, index) {
                            var frmData = new FormData();
                            frmData.append("file", files);
                            frmData.append("quotation", cnReq);
                            $.ajax({
                                type : "POST",
                                url : "app/Quotation/saveuploadfile",
                                data : frmData,
                                contentType : false,
                                processData : false,
                                success : function(result) {
                                }
                            });
                        });
                        
                     
                  
                    }
                    $('#approvebutton').attr('disabled', false);
                    ngDialog.close();
                    logger.logSuccess("Approved Successfully");
                    $state.go('app.reports.finance.CNRequest');
                } else {
                    $('#approvebutton').attr('disabled', false);
                    logger.logError("Error Please Try Again");
                }
            }).error(function(data) {
                $('#approvebutton').attr('disabled', false);
                logger.logError("Error Please Try Again");
            });
        }
    }
    
    
    
    $scope.approveforRebill = function() {
        $('#approvebutton').attr('disabled', true);
        $scope.cnReq.dateRaised = $('#dateRaised').val();
        $scope.cnReq.approval = "Approved";
        var isvalid = true;
        var msg = "";
        if ($scope.checkundefined($scope.cnReq.cnType)) {
            msg = msg + "<li>CN TYPE :Field is required.</li>";
            isvalid = false;
        }
        if ($scope.checkundefined($scope.cnReq.invoiceNo)) {
            msg = msg + "<li>INVOICE NO :Field is required.</li>";
            isvalid = false;
        }
        if ($scope.checkundefined($scope.cnReq.files) || $scope.cnReq.files.length == 0) {
            msg = msg + "<li>File Upload :File is required.</li>";
            isvalid = false;
        }

        if ($scope.checkundefined($scope.cnReq.catCN)) {
            msg = msg + "<li>Category Of CN :Field is required.</li>";
            isvalid = false;
        }
        if ($scope.checkundefined($scope.cnReq.expCN)) {
            msg = msg + "<li>Detailed Explanation For The CN Request :Field is required.</li>";
            isvalid = false;
        }
        if ($scope.checkundefined($scope.cnReq.reqFee)) {
            msg = msg + "<li>Requesting Office :Field is required.</li>";
            isvalid = false;
        }
        if ($scope.checkundefined($scope.cnReq.department)) {
            msg = msg + "<li>Department :Field is required.</li>";
            isvalid = false;
        }
        if ($scope.checkundefined($scope.cnReq.person)) {
            msg = msg + "<li>Person :Field is required.</li>";
            isvalid = false;
        }
        if ($scope.checkundefined($scope.cnReq.rebill) && $scope.cnReq.cnType == 'F' && ($scope.userId == 'M001' || $scope.userId == 'E151' || $scope.userId == 'E458' || $scope.userId == 'E527')) {
            msg = msg + "<li>Rebill Invoice :Field is required.</li>";
            isvalid = false;
        }

        var amount = 0.0;

        angular.forEach($scope.cnReq.credittables, function(bean, idx) {
            amount = amount + parseFloat(bean.bcamount);
        });

       /* $scope.cnReq.cnamount = amount;
        if (!$scope.checkundefined($scope.cnReq.cnamount) && $scope.cnReq.cnamount > 0 && !$scope.checkundefined($scope.cnReq.cnType) && $scope.cnReq.cnType == 'P') {
            var per = $scope.cnReq.invoiceAmount * 0.75;
            if (per <= $scope.cnReq.cnamount) {
                msg = msg + "<li>Please recheck TC/BC amount</li>";
                isvalid = false;
            }
        }*/

        if (!isvalid) {
            $('#approvebutton').attr('disabled', false);
            logger.logError(msg);
        } else {
            $http.post('app/corgCustomerWise/approve', $scope.cnReq).success(function(data) {
                if (data) {
                    if ($scope.cnReq.files.length > 0) {

                        angular.forEach($scope.files, function(files, index) {
                            var frmData = new FormData();
                            frmData.append("file", files);
                            frmData.append("quotation", cnReq);
                            $.ajax({
                                type : "POST",
                                url : "app/Quotation/saveuploadfile",
                                data : frmData,
                                contentType : false,
                                processData : false,
                                success : function(result) {
                                }
                            });
                        });
                        
                        if($scope.cnReq.rebInvNo == null || $scope.cnReq.rebInvNo == '' ){
                        var obj={
                                bean: $scope.cnRebillHdr,
                                GIDtl:$scope.cnReqforRebill.rebillInvforRebillTable
                        };
                        
                      /*  $scope.calculateTotalAmount($scope.cnReqforRebill.rebillInvforRebillTable);*/
                        // $scope.generalinvoice.InvoiceDate = $("#txtInvoiceDate").val();
                     
                         $http.post('app/generalinvoice/saveAutoGI', obj).success(function(data) {
                             if (data.success == true) {
                             
                                     logger.logSuccess("Created successfully,Invoice no :"+ data.code);
                                
                                     /*$location.path("/invoice/generalinvoice/list");*/
                                 
                             } else {
                                 if(data.message != null && data.message !=''){
                                     logger.logError(data.message);
                                 }else{
                                 logger.logError("Unable to Save");
                                 }
                             }
                         });
                    }
                    }
                    $('#approvebutton').attr('disabled', false);
                    ngDialog.close();
                    logger.logSuccess("Approved Successfully");
                    $state.go('app.reports.finance.CNRequest');
                } else {
                    $('#approvebutton').attr('disabled', false);
                    logger.logError("Error Please Try Again");
                }
            }).error(function(data) {
                $('#approvebutton').attr('disabled', false);
                logger.logError("Error Please Try Again");
            });
        }
    }
    
    

    $scope.cancel = function() {
        $state.go('app.reports.finance.CNRequest');
    }
    $scope.deleteuploadfiles = function(filename) {
        $scope.tempfiles = [];
        $scope.tempfilename = [];
        angular.forEach($scope.files, function(row, index) {
            if (filename != row.name) {
                $scope.tempfiles.push(row);
            }

        });

        angular.forEach($scope.cnReq.files, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });
        $scope.files = $scope.tempfiles;
        $scope.cnReq.files = $scope.tempfilename;

    }

    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
    $scope.files = [];
    $scope.cnReq.files = [];
    $scope.adduploadfiles = function() {
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.cnReq.files, {
                filename : $scope.excelfile.name
            }, true);
        }

        if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + " same file already added");
		} else {
			var frmData = new FormData();
			frmData.append("file", $scope.excelfile);
			$.ajax({
				type: "POST",
				url: "app/commonUtility/validateFile",
				data: frmData,
				contentType: false,
				processData: false,
				success: function(result) {
					if (!result.success) {
						logger.logError(result.message);
					} else {
						$timeout(function() {
							$scope.files.push($scope.excelfile);
							if ($scope.checkundefined($scope.cnReq.files)) {
								$scope.cnReq.files = [];
							}
							$scope.cnReq.files.push({
								filename: $scope.excelfile.name,
								filepath: '',
								cnno: ''
							});
						}, 1000);
					}
				}
			});

		}

	}

});
app.controller('CNRequestViewCtrl', function($filter, $scope, $rootScope, $http, $location, logger, ngDialog, utilsService, $state, sharedProperties, $window,$timeout, $stateParams) {
    $scope.cnReq = {
        dateRaised : ''
    };
    $scope.userId = '';
    $scope.disputesr = false;
    $http.post('app/dashboard/getUserObj').success(function(datas) {
        $scope.userId = datas.userId;
    }).error(function(datas) {
    });

    $('#date_raised').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    });

    var today = new Date();
    var dd = today.getDate();
    var mm = today.getMonth() + 1;

    var yyyy = today.getFullYear();
    if (dd < 10) {
        dd = '0' + dd
    }
    if (mm < 10) {
        mm = '0' + mm
    }
    var today = dd + '/' + mm + '/' + yyyy;
    $scope.cnReq.dateRaised = today;

    $scope.cnTypeList = [];
    $scope.cnTypeList = [ {
        id : 'P',
        text : 'Partial CN'
    }, {
        id : 'F',
        text : 'Full CN'
    },

    {
        id : 'A',
        text : 'Additional debit note'
    } ];
    $scope.invoicedtlamount = 0.0;
    $scope.dtldisabled = true;

    $scope.creditNoteDtlList = function(invoiceNo) {
        $http.get('app/creditNote/getCreditDtlFromInv?invoiceNo=' + invoiceNo).success(function(datas) {
            if (datas.length > 0) {
                $scope.cnReq.credittables = datas;
                var amount = 0.0;
                $scope.invoicedtlamount = angular.copy(datas);
                angular.forEach($scope.cnReq.credittables, function(bean, idx) {
                    amount = amount + parseFloat(bean.tcamount);
                });
                $scope.cnReq.cnamount = amount;

                $http.get('app/corgCustomerWise/getInvoiceDetails?invoiceno=' + invoiceNo).success(function(datas) {
                    if (datas.length > 0) {
                        var invList = datas;
                        $scope.cnReq.invoiceDate = invList[0].invoiceDate;
                        $scope.cnReq.currencyCode = invList[0].currencyCode;
                        $scope.cnReq.exchangeRate = invList[0].exgRate;
                        $scope.cnReq.invoiceAmount = (invList[0].invoiceAmount).toFixed(2);

                        $scope.cnReq.caCount = invList[0].caCount;
                        $scope.cnReq.newBl = invList[0].newBl;
                        $scope.cnReq.newPol = invList[0].newPol;
                        $scope.cnReq.newPod = invList[0].newPod;

                    }
                }).error(function(data) {
                });
                $scope.changeFirst(invoiceNo, $scope.cnReq.revQuo);

            }
        }).error(function(data) {
        });

    }

    $scope.$watch('cnReq.cnType', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            if (newValue == 'F') {
                var amount = 0.0;
                $scope.dtldisabled = true;
                $scope.creditNoteDtlList($scope.cnReq.invoiceNo);
                $scope.cnamountCalculation();
            } else if (newValue == 'P') {
                $scope.dtldisabled = false;
            }
        }

    });
    $scope.bcamountCalculation = function(tcamount, index, row) {

        // row.tcamount =parseFloat(tcamount);
        if ($scope.cnReq.exchangeRate != 0 && $scope.cnReq.exchangeRate != "" && $scope.cnReq.exchangeRate != undefined) {
            var bcAmt = (parseFloat(tcamount) / $scope.cnReq.exchangeRate).toFixed(2);
            row.bcamount = bcAmt;
            $scope.cnamountCalculation();
        } else {
            $scope.cnReq.exchangeRate = 1.0;
            var bcAmt = (parseFloat(tcamount) / $scope.cnReq.exchangeRate).toFixed(2);
            row.bcamount = bcAmt;
            $scope.cnamountCalculation();
        }

    }
    $scope.checkIsNaN = function(value) {
        if (isNaN(value))
            value = 0

        return value;
    }
    $scope.tcamountCalculation = function(bcamount, index, row) {
        /*
         * if(row.tcamount!=undefined && row.tcamount!=0 && row.tcamount!=""){
         * var tcamount =
         * Number((parseFloat(row.tcamount)/parseFloat(bcamount)));
         * $scope.cnReq.exchangeRate =
         * parseFloat($scope.checkIsNaN(tcamount)).toFixed(3); } else
         */if ($scope.cnReq.exchangeRate != undefined && $scope.cnReq.exchangeRate != 0 && $scope.cnReq.exchangeRate != "") {
            var tcamount = Number((parseFloat(bcamount) * $scope.cnReq.exchangeRate));
            row.tcamount = parseFloat($scope.checkIsNaN(tcamount)).toFixed(3);
            $scope.cnamountCalculation();
        } else {
            $scope.cnReq.exchangeRate = 1;
            var bcamount = Number((parseFloat(bcamount) * $scope.cnReq.exchangeRate));
            row.bcamount = parseFloat($scope.checkIsNaN(bcamount)).toFixed(3);
            $scope.cnamountCalculation();
        }

    }

    $scope.removeCredRow = function(table) {
        $scope.tablerow = [];
        angular.forEach(table, function(row, index) {
            var check = row.select;
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            } else {
            }
        });
        angular.forEach($scope.tablerow, function(row, index) {
            row.slNo = index + 1;
        });
        $scope.cnReq.credittables = $scope.tablerow;
        // $scope.totalAmountCalculation();
        var cnamt1 = 0;
        for (var i = 0; i < $scope.cnReq.credittables.length; i++) {
            var cnamt = 0;
            var cntempamt = $scope.cnReq.credittables[i].bcamount;
            cnamt = cntempamt;
            cnamt1 += cnamt;
            $scope.cnReq.creditAmount = cnamt1;
        }

    };

    $scope.cnamountCalculation = function() {
        var cnamt1 = 0;
        $scope.cnReq.creditAmount = 0;
        for (var i = 0; i < $scope.cnReq.credittables.length; i++) {
            var cnamt = 0;
            var cntempamt = $scope.cnReq.credittables[i].bcamount;
            cnamt = cntempamt;
            cnamt1 += parseFloat(cnamt);
            $scope.cnReq.creditAmount = cnamt1;
        }

    }

    $scope.change = function(invoiceNo, quotNo) {
        debugger
        if ($scope.cnReq.newBl == "" || $scope.cnReq.newBl == null || $scope.cnReq.newBl == "undefined") {

            if (quotNo == null || quotNo == '') {
                $scope.cnReq.revQuo = '';
            } else {

                $scope.cnReq.revQuo = quotNo;
            }

            $http.post('app/corgCustomerWise/getRevQuotationDtl', $scope.cnReq).success(function(datas) {
			if (datas.validQuote == "True") {
            $http.post('app/corgCustomerWise/getActualInvDtl', $scope.cnReq).success(function(datas) {

                $scope.cnReq.actualInvtables = datas.actualInvList;
                $scope.cnReq.rebillInvtables = datas.rebillInvList;
                $scope.cnReq.difftables = datas.diffInvList;
                
                $scope.cnReq.invoiceAmount = datas.invoiceAmount;
                $scope.cnReq.rebillamt = datas.rebillamt;
                $scope.cnReq.credBCAmount = datas.credBCAmount;
                $scope.cnReq.creditAmount = datas.creditAmount;
                $scope.cnReq.narration = datas.narration;
                $scope.cnReq.penaltypayer = datas.mloName;
                $scope.cnReq.oldBcamount = datas.oldBcamount;
                $scope.cnReq.newBcamount = datas.newBcamount;
                
                if (datas.validQuote == "True") {
                    if (datas.rebillInvList.length > 1) {
                        $scope.cnReq.rebillInvtables = datas.rebillInvList;
                    } else {
                        logger.logError("Revised Quotation's Pol or Pod is not Match!!");
                    }

                } else {
                    logger.logError("Not a valid Quotation!!");

                }

            }).error(function(data) {
            });				
			} else {
					if (datas.errorMessage != null && datas.errorMessage != '' && datas.errorMessage != undefined) {
                    	logger.logError(datas.errorMessage);
						$scope.cnReq.revQuo = '';
					}
			}
            }).error(function(data) {
            });

        }

        else {
            // $scope.cnReq.pol = $scope.cnReq.newPol;
            // $scope.cnReq.pod = $scope.cnReq.newPod;

            if (quotNo == null || quotNo == '') {
                $scope.cnReq.revQuo = '';
            } else {

                $scope.cnReq.revQuo = quotNo;
            }

			$http.post('app/corgCustomerWise/getRevQuotationDtl', $scope.cnReq).success(function(datas) {
			if (datas.validQuote == "True") {
            $http.post('app/corgCustomerWise/getActualInvDtl', $scope.cnReq).success(function(datas) {
                // if (datas.length > 0) {
                $scope.cnReq.actualInvtables = datas.actualInvList;
                $scope.cnReq.rebillInvtables = datas.rebillInvList;
                $scope.cnReq.difftables = datas.diffInvList;

                $scope.cnReq.invoiceAmount = datas.invoiceAmount;
                $scope.cnReq.rebillamt = datas.rebillamt;
                $scope.cnReq.credBCAmount = datas.credBCAmount;
                $scope.cnReq.creditAmount = datas.creditAmount;
                $scope.cnReq.narration = datas.narration;
                $scope.cnReq.penaltypayer = datas.mloName;
                if (datas.validQuote == "True") {
                    if (datas.rebillInvList.length > 1) {
                        $scope.cnReq.rebillInvtables = datas.rebillInvList;
                    } else {
                        logger.logError("Revised Quotation's Pol or Pod is not Match!!");
                    }

                } else {
                    logger.logError("Not a valid Quotation!!");

                }

                // }
            }).error(function(data) {
            });			
			} else {
					if (datas.errorMessage != null && datas.errorMessage != '' && datas.errorMessage != undefined) {
                    	logger.logError(datas.errorMessage);
						$scope.cnReq.revQuo = '';
					}
			}
            }).error(function(data) {
            });

        }

    }

    $scope.changeFirst = function(invoiceNo, quotNo) {
        debugger
        if ($scope.cnReq.newBl == "" || $scope.cnReq.newBl == null || $scope.cnReq.newBl == "undefined") {

            if (quotNo == null || quotNo == '') {
                $scope.cnReq.revQuo = '';
            } else {

                $scope.cnReq.revQuo = quotNo;
            }

			$http.post('app/corgCustomerWise/getRevQuotationDtl', $scope.cnReq).success(function(datas) {
			if (datas.validQuote == "True") {
            $http.post('app/corgCustomerWise/getActualInvDtl', $scope.cnReq).success(function(datas) {

                $scope.cnReq.actualInvtables = datas.actualInvList;
                $scope.cnReq.rebillInvtables = datas.rebillInvList;
                $scope.cnReq.difftables = datas.diffInvList;
                
                $scope.cnReq.invoiceAmount = datas.invoiceAmount;
                $scope.cnReq.rebillamt = datas.rebillamt;
                $scope.cnReq.credBCAmount = datas.credBCAmount;
                $scope.cnReq.creditAmount = datas.creditAmount;
                $scope.cnReq.narration = datas.narration;
                $scope.cnReq.penaltypayer = datas.mloName;

            }).error(function(data) {
            });			
			} else {
					if (datas.errorMessage != null && datas.errorMessage != '' && datas.errorMessage != undefined) {
                    	logger.logError(datas.errorMessage);
						$scope.cnReq.revQuo = '';
					}
			}
            }).error(function(data) {
            });

        }

        else {
            // $scope.cnReq.pol = $scope.cnReq.newPol;
            // $scope.cnReq.pod = $scope.cnReq.newPod;

            if (quotNo == null || quotNo == '') {
                $scope.cnReq.revQuo = '';
            } else {

                $scope.cnReq.revQuo = quotNo;
            }

			$http.post('app/corgCustomerWise/getRevQuotationDtl', $scope.cnReq).success(function(datas) {
			if (datas.validQuote == "True") {
            $http.post('app/corgCustomerWise/getActualInvDtl', $scope.cnReq).success(function(datas) {
                // if (datas.length > 0) {
                $scope.cnReq.actualInvtables = datas.actualInvList;
                $scope.cnReq.rebillInvtables = datas.rebillInvList;
                $scope.cnReq.difftables = datas.diffInvList;
                
                $scope.cnReq.invoiceAmount = datas.invoiceAmount;
                $scope.cnReq.rebillamt = datas.rebillamt;
                $scope.cnReq.credBCAmount = datas.credBCAmount;
                $scope.cnReq.creditAmount = datas.creditAmount;
                $scope.cnReq.narration = datas.narration;
                $scope.cnReq.penaltypayer = datas.mloName;

                // }
            }).error(function(data) {
            });		
			} else {
					if (datas.errorMessage != null && datas.errorMessage != '' && datas.errorMessage != undefined) {
                    	logger.logError(datas.errorMessage);
						$scope.cnReq.revQuo = '';
					}
			}
            }).error(function(data) {
            });

        }

    }

    $scope.catCNList = [];
    $scope.catCNList = [ {
        id : 'C',
        text : 'COD'
    }/*
         * , { id : 'M', text : 'INCORRECT MLO' }
         */, {
        id : 'P',
        text : 'INCORRECT PAYER'
    }, {
        id : 'TI',
        text : 'INCORRECT TDR INPUT'
    }, {
        id : 'DB',
        text : 'INCORRECT DF BILLING'
    }, {
        id : 'RD',
        text : 'RATE DISPUTE'
    }, {
        id : 'SE',
        text : 'SYSTEM ERROR'
    }, {
        id : 'W',
        text : 'WAIVER'
    }, {
        id : 'BR',
        text : 'BAF REFUND'
    } ];

    $scope.invoiceNoList = [];

    var cnReq = $stateParams.cnReq;
    if (cnReq != undefined && cnReq != null && cnReq != "") {
        $scope.edit = true;

        $scope.departmentList = [];
        $http.get('app/dispute/departmentListforCNReq').success(function(data) {
            if (data != null) {
                debugger;
                $scope.departmentList = data;
            }

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

        $http.get('app/Quotation/getPayer').success(function(datas) {
            $scope.payerList = datas;

            $http.get('app/commonUtility/getCrDtlAccountHeadData').success(function(datas) {
                $scope.crdtlAcctHeadList = datas.commonUtilityBean;
                var url = 'app/corgCustomerWise/viewCNInvoice?cnReq=' + cnReq;
                $http.post(url).success(function(data) {
                    if (data.success == true) {
                        $scope.cnReq = data.lCorgList[0];
                        console.log("*************")
                        console.log($scope.cnReq);
                        $scope.invoicedtlamount = angular.copy($scope.cnReq.credittables);
                        $http.get('app/corgCustomerWise/getInvoiceDetails?invoiceno=' + $scope.cnReq.invoiceNo).success(function(datas) {
                            if (datas.length > 0) {
                                var invList = datas;
                                $scope.cnReq.invoiceDate = invList[0].invoiceDate;
                                $scope.cnReq.currencyCode = invList[0].currencyCode;
                                $scope.cnReq.exchangeRate = invList[0].exgRate;
                                $scope.cnReq.invoiceAmount = (invList[0].invoiceAmount).toFixed(2);

                            }
                        }).error(function(data) {
                        });

                    }
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
            }).error(function(data) {
            });
        }).error(function(data) {
        });
    }

    $scope.downloadNewFile = function(id) {
        $("#tbnewExport" + id).bind('click', function() {
            // alert('clicked');

        });
        $("#tbnewExport" + id).simulateClick('click');
    }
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
    $scope.update = function() {
        $('#updatebutton').attr('disabled', true);
        $scope.cnReq.dateRaised = $('#dateRaised').val();
        $scope.cnReq.approval = "Pending for 1st level approval";
        var isvalid = true;
        var msg = "";
        if ($scope.checkundefined($scope.cnReq.cnType)) {
            msg = msg + "<li>CN TYPE :Field is required.</li>";
            isvalid = false;
        }
        if ($scope.checkundefined($scope.cnReq.invoiceNo)) {
            msg = msg + "<li>INVOICE NO :Field is required.</li>";
            isvalid = false;
        }
        if ($scope.checkundefined($scope.cnReq.files) || $scope.cnReq.files.length == 0) {
            msg = msg + "<li>File Upload :File is required.</li>";
            isvalid = false;
        }

        if ($scope.checkundefined($scope.cnReq.catCN)) {
            msg = msg + "<li>Category Of CN :Field is required.</li>";
            isvalid = false;
        }
        if ($scope.checkundefined($scope.cnReq.expCN)) {
            msg = msg + "<li>Detailed Explanation For The CN Request :Field is required.</li>";
            isvalid = false;
        }
        if ($scope.checkundefined($scope.cnReq.reqFee)) {
            msg = msg + "<li>Requesting Office :Field is required.</li>";
            isvalid = false;
        }
        if ($scope.checkundefined($scope.cnReq.department)) {
            msg = msg + "<li>Department :Field is required.</li>";
            isvalid = false;
        }
        if ($scope.checkundefined($scope.cnReq.person)) {
            msg = msg + "<li>Person :Field is required.</li>";
            isvalid = false;
        }
        if ($scope.checkundefined($scope.cnReq.rebill) && $scope.cnReq.cnType == 'F' && ($scope.userId == 'M001' || $scope.userId == 'E151' || $scope.userId == 'E458' || $scope.userId == 'E527')) {
            msg = msg + "<li>Rebill Invoice :Field is required.</li>";
            isvalid = false;
        }

        var amount = 0.0;

        angular.forEach($scope.cnReq.credittables, function(bean, idx) {
            amount = amount + parseFloat(bean.bcamount);
        });

        $scope.cnReq.cnamount = amount;
        if (!$scope.checkundefined($scope.cnReq.cnamount) && $scope.cnReq.cnamount > 0 && !$scope.checkundefined($scope.cnReq.cnType) && $scope.cnReq.cnType == 'P') {
            var per = $scope.cnReq.invoiceAmount * 0.75;
            if (per <= $scope.cnReq.cnamount) {
                msg = msg + "<li>Please recheck TC/BC amount</li>";
                isvalid = false;
            }
        }

        if (!isvalid) {
            logger.logError(msg);
            $('#updatebutton').attr('disabled', false);

        } else {
            $http.post('app/corgCustomerWise/update', $scope.cnReq).success(function(data) {
                if (data) {
                    if ($scope.files.length > 0) {

                        angular.forEach($scope.files, function(files, index) {
                            var frmData = new FormData();
                            frmData.append("file", files);
                            frmData.append("quotation", cnReq);
                            $.ajax({
                                type : "POST",
                                url : "app/Quotation/saveuploadfile",
                                data : frmData,
                                contentType : false,
                                processData : false,
                                success : function(result) {
                                }
                            });
                        });

                    }
                    logger.logSuccess("Updated Successfully");
                    $state.go('app.reports.finance.CNRequest');
                    $('#updatebutton').attr('disabled', false);
                } else {
                    logger.logError("Error Please Try Again");
                    $('#updatebutton').attr('disabled', false);
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $('#updatebutton').attr('disabled', false);
            });
        }
    }

    $scope.cancel = function() {
        $state.go('app.reports.finance.CNRequest');
    }
    $scope.deleteuploadfiles = function(filename) {
        $scope.tempfiles = [];
        $scope.tempfilename = [];
        angular.forEach($scope.files, function(row, index) {
            if (filename != row.name) {
                $scope.tempfiles.push(row);
            }

        });

        angular.forEach($scope.cnReq.files, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });
        $scope.files = $scope.tempfiles;
        $scope.cnReq.files = $scope.tempfilename;

    }

    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
    $scope.files = [];
    $scope.cnReq.files = [];
    $scope.adduploadfiles = function() {
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.cnReq.files, {
                filename : $scope.excelfile.name
            }, true);
        }

		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + " same file already added");
		} else {
			var frmData = new FormData();
			frmData.append("file", $scope.excelfile);
			$.ajax({
				type: "POST",
				url: "app/commonUtility/validateFile",
				data: frmData,
				contentType: false,
				processData: false,
				success: function(result) {
					if (!result.success) {
						logger.logError(result.message);
					} else {
						$timeout(function() {
							$scope.files.push($scope.excelfile);
							if ($scope.checkundefined($scope.cnReq.files)) {
								$scope.cnReq.files = [];
							}
							$scope.cnReq.files.push({
								filename: $scope.excelfile.name,
								filepath: '',
								cnno: ''
							});
						}, 1000);
					}
				}
			});

		}

    }
});

app.controller('cnRequesttablectrl', function($scope, $http, $filter, logger) {

    $scope.$watch('creditnoteAcctData.credittables[trIndex].crdtlAccountHead', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {

        }
    });

    $scope.$watch('creditnoteAcctData.getActualInvDtl[trIndex].crdtlAccountHead', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {

        }
    });

    $scope.$watch('creditnoteAcctData.getRebillInvDtl[trIndex].crdtlAccountHead', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {

        }
    });

 

    
});

