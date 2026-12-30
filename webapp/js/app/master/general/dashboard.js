// One calm palette for every dashboard chart: muted blues, greens and sands - nothing that
// reads as a warning. Database functions send their own loud colour on each row, and under
// colorByPoint a row's colour beats any palette, so dashCalm() drops it before charting.
var DASH_COLORS = ['#4f7fa3', '#8fa9bf', '#7a9e8c', '#b3a07a', '#9c8aab',
                   '#7fa8b3', '#a8898d', '#8c99a4', '#6f8f9f', '#b0a08c'];
function dashCalm(list) {
    if (!angular.isArray(list)) {
        return list;
    }
    return list.map(function(point) {
        if (!point || typeof point !== 'object') {
            return point;
        }
        var copy = angular.extend({}, point);
        delete copy.color;
        return copy;
    });
}
// Part-of-whole bars (they used to be pies) still show each bar's share of the total.
function withShares(points) {
    var total = 0;
    points.forEach(function(point) {
        total += Number(point.y) || 0;
    });
    return points.map(function(point) {
        point.share = total ? (Number(point.y) || 0) * 100 / total : 0;
        return point;
    });
}
if (window.Highcharts && Highcharts.setOptions) {
    Highcharts.setOptions({
        colors: DASH_COLORS,
        chart: {
            style: { fontFamily: 'inherit' },
            backgroundColor: 'transparent'
        },
        title: { style: { fontSize: '14px' } }
    });
}

'use strict';

app.filter('checkfunction', function () {
    return function (data, key) {
       
        var sum = parseFloat(data).toFixed(2);
         
        return sum;
    };
});
app.controller('DashBoardCtrl',  function(  $scope, $controller,$stateParams, validationService, $rootScope, $http, logger, $log, 
        ngDialog, $timeout, $modal, $injector, sharedProperties, $location, $filter, utilsService, $state, toaster) {
    
  
    angular.element('#todo').trigger('click');
    
    $scope.csr=false;
    $scope.operation=false;
    $scope.finance=false;
    $scope.financeDesgination = false;
    $scope.commercial = false;
    $scope.operationManager = false;
    $scope.operationExecutive = false;
    $scope.administrator=false;
    $scope.chairman=false;
    $scope.agent=false;
    $scope.userId = "";
    $scope.companyCode="";
    $scope.holidayMessage = "";
    $scope.pricing=false;
    $scope.bookTdrNotApprList = [];
    ///////highchart
    
    $scope.cuslist=[];
    $scope.custYaxis=[];
    $scope.customerVolume=[];
    
    $scope.dashBoardBean={
            banklist:'ALL',bankName:'ALL'
            };
        $scope.loadBankAccounts = function() {
        if (!$scope.canViewWidget('BANK_BALANCE')) { return; }
        $http.post('app/commonUtility/getBankAcct').success(function(data) {
            $scope.banklist = data.lCommonUtilityBean || [];
            $scope.banklist.push({id:'ALL', text:'ALL'});
        });
    };
    $scope.weeklyBillingx=[],$scope.weeklyBilling=[],$scope.receives=[],$scope.pays=[],$scope.revExpense=[],$scope.revExpensex=[],$scope.revExpensename=[];
    $scope.customerlist=[];         
    $scope.customerVolume=[];
    $scope.customerVolumeOverseas=[];
    $scope.customerVolumeLocal=[];
    $scope.topCustomerLimitOptions = [5, 10, 15, 20, 25];
    $scope.topCustomerLimit = { revenue: 10, volume: 10 };
    // From / To per chart (dd/mm/yyyy); both blank = the chart's current view
    $scope.chartDates = {
        revenue: { fromDate: '', toDate: '' },
        volume: { fromDate: '', toDate: '' },
        receivablePayable: { fromDate: '', toDate: '' },
        billing: { fromDate: '', toDate: '' },
        revenueExpense: { fromDate: '', toDate: '' },
        newCustomers: { fromDate: '', toDate: '' }
    };
    $scope.bankBalanceDate = { asOn: moment().format('DD/MM/YYYY') };
    $scope.bubbleList=[],$scope.newCustomer=[]; 
    $scope.banklistDump=[], $scope.cashFlow=[],$scope.cashFlowx=[],$scope.receivables=[],$scope.receivables1yr=[],$scope.receivablesMon=[],$scope.receivables1fyr=[],$scope.receivablesweek=[]; 
    $scope.payables=[],$scope.payables1yr=[],$scope.payablesMon=[],$scope.payables1fyr=[],$scope.payablesweek=[];
    $scope.dashboardPeriod = {
        revenue: 'Current view',
        volume: 'Current view',
        receivables: 'Ageing as on ' + moment().format('DD/MM/YYYY'),
        payables: 'Ageing as on ' + moment().format('DD/MM/YYYY'),
        receivablePayable: 'Current year',
        billing: 'Last 7 days',
        revenueExpense: 'Current year',
        newCustomers: 'Current view',
        bankBalance: 'As on ' + moment().format('DD/MM/YYYY')
    };
    var dashboardChartsRequested = false;
    $scope.dashboardWidgetCodes = {};
    $scope.dashboardAccessReady = false;
    $scope.dashboardAccessCanManage = false;

    $scope.canViewWidget = function(widgetCode) {
        return $scope.dashboardWidgetCodes[widgetCode] === true;
    };

    $scope.hasAnyDashboardWidget = function(widgetCodes) {
        for (var index = 0; index < widgetCodes.length; index++) {
            if ($scope.canViewWidget(widgetCodes[index])) {
                return true;
            }
        }
        return false;
    };

    $scope.hasFinancialDashboardAccess = function() {
        return $scope.hasAnyDashboardWidget([
            'TOP_CUSTOMERS_REVENUE', 'TOP_CUSTOMERS_VOLUME', 'ACCOUNTS_RECEIVABLE',
            'ACCOUNTS_PAYABLE', 'RECEIVABLES_PAYABLES', 'BILLING_REMITTANCE',
            'REVENUE_EXPENSES', 'NEW_CUSTOMERS', 'BANK_BALANCE'
        ]);
    };

    // The Customer Service row renders when any heading inside it is allowed; each heading keeps its own check.
    $scope.hasCustomerServiceDashboardAccess = function() {
        return $scope.hasAnyDashboardWidget([
            'CSR_WORK_QUEUE', 'TS_PENDING_ALLOCATION', 'CSR_PORT_PENDING_ALLOCATION',
            'CSR_BOOKING_TDR_NOT_APPROVED', 'CSR_BOOKING_ASSIGN_TDR', 'CSR_TOP_10_NVO_MLO',
            'CSR_BILLING_PENDING', 'CSR_PRICING_QUOTE_NOT_READY', 'CSR_ACTIVITY_REPORT', 'CSR_COMPLETED_VOYAGE'
        ]);
    };

    $scope.loadDashboardWidgetAccess = function() {
        $http.get('app/dashboard/access/my-widgets').success(function(data) {
            $scope.dashboardWidgetCodes = {};
            angular.forEach(data.widgetCodes || [], function(widgetCode) {
                $scope.dashboardWidgetCodes[widgetCode] = true;
            });
            $scope.dashboardAccessCanManage = data.canManage === true;
            $scope.dashboardAccessReady = data.success === true;
            if ($scope.canViewWidget('HOLIDAY_CALENDAR')) {
                $scope.loadHolidayCalendar();
            }
            if ($scope.canViewWidget('BANK_BALANCE')) {
                $scope.loadBankAccounts();
            }
            if ($scope.canViewWidget('CSR_COMPLETED_VOYAGE')) {
                $scope.loadCompletedVoyageList();
            }
            if ($scope.canViewWidget('ESTIMATES_APPROVED_PENDING')) {
                $scope.loadEstimateLists();
            }
            if ($scope.canViewWidget('SCHEDULER_LOG')) {
                $scope.loadSchedulerLog();
            }
            if ($scope.hasFinancialDashboardAccess()) {
                $timeout(function() {
                    $scope.loadDashboardCharts();
                }, 0);
            }
        }).error(function() {
            $scope.dashboardAccessReady = true;
            logger.logError('Unable to load dashboard access.');
        });
    };

    $scope.openDashboardAccess = function() {
        if ($scope.dashboardAccessCanManage) {
            $state.go('app.master.user.dashboardAccess');
        }
    };

    // What each chart shows while its From / To are blank
    var defaultRangeLabels = {
        revenue: 'Current view',
        volume: 'Current view',
        receivablePayable: 'Current year',
        billing: 'Last 7 days',
        revenueExpense: 'Current year',
        newCustomers: 'Current view'
    };

    function rangeLabel(key) {
        var range = $scope.chartDates[key];
        return range.fromDate && range.toDate ? range.fromDate + ' to ' + range.toDate : defaultRangeLabels[key];
    }

    // dd/mm/yyyy -> yyyymmdd, so two picked dates compare as numbers
    function dateNumber(value) {
        var parts = (value || '').split('/');
        return parts.length === 3 ? Number(parts[2] + parts[1] + parts[0]) : NaN;
    }

    function chartRangeParams(key, type) {
        return {
            date: $scope.chartDates[key].fromDate || '',
            toDate: $scope.chartDates[key].toDate || '',
            type: type
        };
    }
    $scope.evtList = {
            start : '',
            end : '',
            title : '',
            url : '',
            id : ''

        }
    
        $scope.loadHolidayCalendar = function() {
        if (!$scope.canViewWidget('HOLIDAY_CALENDAR')) { return; }
        $http.post('holidayCalender/holidayValues').success(function(datas) {
            if (datas.success === true) {
                $scope.evtList = datas.holidayList;
                $scope.holidayMessage = datas.holidayMessage || "No upcoming holidays in next 3 weeks!";
                $scope.displayTime = false;
                $scope.loadDrvTruckCalValues();
            }
        });
    };
    $scope.loadDrvTruckCalValues = function() {
        $('#allDrvTruckCalendar').fullCalendar('destroy');
        $('#allDrvTruckCalendar').fullCalendar({
            schedulerLicenseKey: 'GPL-My-Project-Is-Open-Source',
            header: {
                left: 'prev,next today',
                center: 'title',
                right: 'month,listWeek'
            },
            defaultDate: new Date(), // Set the initial date to the current date
            navLinks: true,
            editable: false,
            eventLimit: true,
            events: $scope.evtList,
            displayEventTime: false, 
           /* eventClick: function(calEvent, jsEvent, view) {
                $scope.planTripId = calEvent.tripId;
                $scope.truckId = calEvent.truckId;
                $scope.category = 'Truck';
                $scope.viewDriverEvents($scope, $http, ngDialog, logger, $injector, sharedProperties, toaster, $rootScope);
            },*/
            contentHeight: 400, // Set your desired content height in pixels
            aspectRatio: 1.0 // Adjust the aspect ratio as needed
        });
       
    };
    
    
    
    function customerRevenue() {
        Highcharts.chart('customerRevenue', {

            chart: {
                type: 'lollipop',
        style: {
                  fontFamily:'Lucida Grande,Lucida Sans Unicode, Arial, Helvetica, sans-serif'
                }

            },

            accessibility: {
                point: {
                    valueDescriptionFormat: '{index}. {xDescription}, {point.y}.'
                }
            },

            legend: {
                enabled: false
            },

            subtitle: {
                text: ''
            },

            title: {
            style: {
                  fontFamily:'Lucida Grande,Lucida Sans Unicode, Arial, Helvetica, sans-serif'
                },
                text: '<b>MARSALINER Top ' + $scope.topCustomerLimit.revenue + ' Customers by Revenue — ' + $scope.dashboardPeriod.revenue + '</b>'
            },

            tooltip: {
            style: {
                  fontFamily:'Lucida Grande,Lucida Sans Unicode, Arial, Helvetica, sans-serif'
                },
                shared: true
            },

            xAxis: {
                type: 'category'
            },

            yAxis: {
                title: {
                    text: 'Revenue (USD)'
                }
            },

            series: [{
                name: 'Revenue',
                data: dashCalm($scope.customerlist)
            }]

        });
        }
    
    function chartFuncVolume() {
        
        // Horizontal bars: up to 25 customer names stay readable, which a pie could not manage
        var volumeData = ($scope.customerVolume || []).map(function(row) {
            return { name: row.name, y: Number(row.y) || 0, share: row.value };
        });
        Highcharts.chart('containerVolume', {
            chart: {
                type: 'bar',
                height: Math.max(400, volumeData.length * 26 + 140)
            },
            title: {
                text: '<b>MARSALINER Top ' + $scope.topCustomerLimit.volume + ' Customers by Volume (TEUs) — ' + $scope.dashboardPeriod.volume + '</b>',
                align: 'center'
            },
            xAxis: {
                type: 'category'
            },
            yAxis: {
                title: {
                    text: 'TEUs'
                }
            },
            legend: {
                enabled: false
            },
            tooltip: {
                pointFormat: 'TEUs: <b>{point.y:,.0f}</b><br/>Share of total: {point.share}%'
            },
            plotOptions: {
                bar: {
                    dataLabels: {
                        enabled: true,
                        format: '{point.y:,.0f}'
                    }
                }
            },
            series: [{
                name: 'TEUs',
                color: DASH_COLORS[0],
                data: volumeData
            }]
        });
    }
        // Top 10 Customers Volume Level (2023) Bubble

    function chartFuncBubble() {
        Highcharts.chart('containerBubble', {
        chart: {
            type: 'packedbubble',
            height: '100%'
        },
        title: {
            text: '<b>MARSALINER New Customers Onboarded</b>',
            align: 'center'
        },
        tooltip: {
            useHTML: true,
            pointFormat: '<b>{point.name}:</b> {point.value} new'
        },
        plotOptions: {
            packedbubble: {
                minSize: '30%',
                maxSize: '100%',
                zMin: 0,
                layoutAlgorithm: {
                    gravitationalConstant: 0.001,
                    splitSeries: false,
                    seriesInteraction: false,
                    dragBetweenSeries: true,
                    parentNodeLimit: true
                },
                dataLabels: {
                    enabled: true,
                    format: '{point.name}',
                    filter: {
                        property: 'y',
                        operator: '>',
                        value: 15
                    },
                    style: {
                        color: '#ffffff',
                        textOutline: 'none',
                        fontWeight: 'normal'
                    }
                }
            }
        },
    series: [  {
            name: 'Local Customers',
            data: dashCalm($scope.customerVolumeLocal),
            color: DASH_COLORS[0]
         } ,{
            name: 'Overseas Customers',
            data: dashCalm($scope.customerVolumeOverseas),
            color: DASH_COLORS[2]
        } ]
    });
       

     }
    
            function chartFuncpayables() {

             // Create the chart
             Highcharts.chart('payables', {
                 chart: {
                     type: 'column'
                 },
                 title: {
                     align: 'center',
                     text: '<b>MARSALINER Accounts Payable — ' + $scope.dashboardPeriod.payables + '</b>'
                 },
                 subtitle: {
                     align: 'left',
                     text: ' '
                 },
                 accessibility: {
                     announceNewData: {
                         enabled: true
                     }
                 },
                 // same ageing slabs as Accounts Receivable, oldest on the right
                 xAxis: {
                     type: 'category',
                     title: {
                         text: 'Days since invoice date'
                     }
                 },
                 yAxis: {
                     title: {
                         text: 'Unpaid amount'
                     }
                 },
                 legend: {
                     enabled: false
                 },
                 plotOptions: {
                     series: {
                         borderWidth: 0,
                         dataLabels: {
                             enabled: true,
                             format: '{point.y:,.0f}'
                         }
                     }
                 },

                 tooltip: {
                     headerFormat: '',
                     pointFormat: '{point.name}: <b>{point.y:,.0f}</b> unpaid'
                 },

                 series: [
                     {
                         name: 'Payables',
                         color: DASH_COLORS[0],
                         data: dashCalm($scope.payables)
                     }
                 ]
             })
             }
    function chartFuncReceivables() {

     // Create the chart
     Highcharts.chart('receivables', {
         chart: {
             type: 'column'
         },
         title: {
             align: 'center',
             text: '<b>MARSALINER Accounts Receivable — ' + $scope.dashboardPeriod.receivables + '</b>'
         },
         subtitle: {
             align: 'left',
             text: ' '
         },
         accessibility: {
             announceNewData: {
                 enabled: true
             }
         },
         // ageing slabs in order, oldest on the right; one colour because the slabs are steps of one scale
         xAxis: {
             type: 'category',
             title: {
                 text: 'Days since invoice date'
             }
         },
         yAxis: {
             title: {
                 text: 'Unpaid amount'
             }
         },
         legend: {
             enabled: false
         },
         plotOptions: {
             series: {
                 borderWidth: 0,
                 dataLabels: {
                     enabled: true,
                     format: '{point.y:,.0f}'
                 }
             }
         },

         tooltip: {
             headerFormat: '',
             pointFormat: '{point.name}: <b>{point.y:,.0f}</b> unpaid'
         },

         series: [
             {
                 name: 'Receivables',
                 color: DASH_COLORS[0],
                 data: dashCalm($scope.receivables)
             }
         ]
     })
     }
            
    function receivablesPayables() { 
        Highcharts.chart('receivablePayable', {
    
    chart: {
        type: 'column'
    },
    title: {
        text: '<b>MARSALINER Receivables vs Payables — ' + $scope.dashboardPeriod.receivablePayable + '</b>'
    },
    subtitle: {
        text:
            ''
    },
    xAxis: {
        type: 'category'
    },
    yAxis: {
        allowDecimals: false,
        title: {
            text: 'Amount (USD)'
        }
    },
   series: [
        {
            name: 'Account Receivables',
             data: dashCalm($scope.receives),
             color: DASH_COLORS[0]
        } ,{
            name: 'Account Payables',
             data: dashCalm($scope.pays),
             color: DASH_COLORS[1]
        }  
    ]
});


}
            
            function weeklyBilling() {
                
                const chart = new Highcharts.Chart({
                     chart: {
                        renderTo: 'weeklyBilling',
                        type: 'column',
                        options3d: {
                            enabled: true,
                            alpha: 15,
                            beta: 30,
                            depth: 50,
                            viewDistance: 20
                        }
                    },
                    xAxis: {
                        categories:$scope.weeklyBillingx
                      },

                    yAxis: {
                    
                        title: {
                            enabled: false
                        }
                    },
                    tooltip: {
                        headerFormat: '<b>{point.key}</b><br>',
                        pointFormat: 'Revenue: {point.y}'
                    },
                    title: {
                        text: '<b>MARSALINER Billing vs Remittance — ' + $scope.dashboardPeriod.billing + '</b>',
                        align: 'center'
                    },
                 
                    legend: {
                        enabled: false
                    },
                    plotOptions: {
                        column: {
                            depth: 35
                        }
                    },
                    series: [{

                        data: $scope.weeklyBilling,
                        colorByPoint: true,
                     }]
                })
                 }
            
            function chartFuncbankBalance() { 
                
                Highcharts.chart('bankBalance', {
                    chart: {
                        type: 'packedbubble',
                    },
                    title: {
                        text: '<b>MARSALINER Bank Balance — ' + $scope.dashboardPeriod.bankBalance + '</b>'
                    },
                    tooltip: {
                        useHTML: true,
                /*'<b>{point.name}:</b> {point.y}</sub>'*/
                        pointFormat: '<b>{point.name}:</b> '+$scope.bankBalance
                    },
                    plotOptions: {
                     packedbubble: {
                            minSize: '50%',
                            maxSize: '100%',
                            zMin: 0,
                            zMax: 100,
                            layoutAlgorithm: {
                                gravitationalConstant: 0.01,
                                splitSeries: true,
                                seriesInteraction: true,
                                dragBetweenSeries: true,
                                parentNodeLimit: true
                            },
                            dataLabels: {
                                enabled: true,
                                format: '{point.name} : '+$scope.bankBalance,
                                filter: {
                                    property: 'y',
                                    operator: '>',
                                    value:0
                                },
                                style: {
                                    color: 'black',
                                    textOutline: 'none',
                                    fontWeight: 'normal'
                                }
                            }
                        }
                     
                    },
                    series: [{
                        name: 'Bank Balance For '+$scope.dashBoardBean.bankName,
                        data: [{name :'Closing Balance',y:$scope.bankBalance,value:10,color: DASH_COLORS[0]}],
                        color: DASH_COLORS[0]
                        }]

                }); 
                
                

        }
            
            function chartBubble() {
                Highcharts.chart('containerbub', {
                    chart: {
                        type: 'packedbubble',
                        height: '85%'
                    },
                    title: {
                        text: '<b>MARSALINER New Customers Onboarded — ' + $scope.dashboardPeriod.newCustomers + '</b>'
                    },
                    tooltip: {
                        useHTML: true,
                /*'<b>{point.name}:</b> {point.y}</sub>'*/
                        pointFormat: '<b>{point.name}:</b> {point.value}%'
                    },
                    plotOptions: {
                     packedbubble: {
                            minSize: '35%',
                            maxSize: '100%',
                            zMin: 0,
                            zMax: 100,
                            layoutAlgorithm: {
                                gravitationalConstant: 0.001,
                                splitSeries: false,
                                seriesInteraction: false,
                                dragBetweenSeries: true,
                                parentNodeLimit: true
                            },
                            dataLabels: {
                                enabled: true,
                                format: '{point.extraValue}',
                                filter: {
                                    property: 'y',
                                    operator: '>',
                                    value: 0
                                },
                                style: {
                                    color: 'black',
                                    textOutline: 'none',
                                    fontWeight: 'normal'
                                }
                            }
                        }
                     
                    },
                    series: [{
                         name: 'Customer Name',
                        data: $scope.newCustomer,
                        //color: DASH_COLORS[0]
                        }]

                });

                }
            
            function revExpense(){
                var colors = Highcharts.getOptions().colors,
           categories = [
                'Total Revenue','Total Expenses','Diff(Revenue-Exp)'
            ],
            data = $scope.revExpensex,
            browserData = [],
            versionsData = [],
            i,
            j,
            dataLen = data.length,
            drillDataLen,
            brightness;


        // Build the data arrays
        for (i = 0; i < dataLen; i += 1) {

            // add browser data
            browserData.push({
                name: '',
                y: data[i].y,
               color: DASH_COLORS[2]
            });

            // add version data
            drillDataLen = data[i].drilldown.data.length;
            for (j = 0; j < drillDataLen; j += 1) {
                brightness = 0.2 - (j / drillDataLen) / 5;
                versionsData.push({
                    name:  categories[j],
                    y: data[i].drilldown.data[j],
                    color: DASH_COLORS[versionsData.length % DASH_COLORS.length]
                });
            }
        }
            console.log(versionsData);

        // Create the chart
        Highcharts.chart('revExpense', {
            // columns, not a pie: Highcharts drops negative pie slices, so a loss used to vanish
            chart: {
                type: 'column'
            },
            title: {
                text: '<b>MARSALINER Revenue vs Expenses — ' + $scope.dashboardPeriod.revenueExpense + '</b>',
                align: 'center'
            },
            xAxis: {
                type: 'category'
            },
            yAxis: {
                title: {
                    text: 'Amount (USD)'
                }
            },
            legend: {
                enabled: false
            },
            tooltip: {
                pointFormat: '<b>{point.y:,.0f}</b> USD'
            },
            plotOptions: {
                column: {
                    dataLabels: {
                        enabled: true,
                        format: '{point.y:,.0f}'
                    }
                }
            },
            series: [{
                name: 'Amount',
                colorByPoint: true,
                data: versionsData
            }]
        });

            }
    
    // revenue, expense and the difference for revExpense(), one row per range returned by the server
    function setRevenueExpenseRows(rows) {
        $scope.revExpense = rows || [];
        $scope.revExpensex = [];
        $scope.revExpensename = [];
        for (var revenueIndex = 0; revenueIndex < $scope.revExpense.length; revenueIndex++) {
            var revenueBean = { y:'', color:'', drilldown:{name:'', categories: [], data:[]} };
            revenueBean.drilldown.name = $scope.revExpense[revenueIndex].name.toString();
            revenueBean.drilldown.data.push(Math.round($scope.revExpense[revenueIndex].revenue));
            revenueBean.drilldown.data.push(Math.round($scope.revExpense[revenueIndex].expense));
            revenueBean.drilldown.data.push(Math.round($scope.revExpense[revenueIndex].y));
            revenueBean.y = $scope.revExpense[revenueIndex].value;
            revenueBean.color = $scope.revExpense[revenueIndex].color;
            $scope.revExpensex.push(revenueBean);
            $scope.revExpensename.push($scope.revExpense[revenueIndex].name.toString());
        }
    }

    $scope.dashBoardCustomerList=function(){
        $http.post('app/dashboard/dashBoardCustomerList').success(function(data) {
            $scope.customerlist = data.cuslist || [];
            $scope.customerVolume = data.customerVolume || [];
            $scope.receivables = data.receivables || [];
            $scope.receivables1yr = data.receivables1yr || [];
            $scope.receivablesMon = data.receivablesMon || [];
            $scope.receivables1fyr = data.receivables1fyr || [];
            $scope.receivablesweek = data.receivablesWeek || [];
            $scope.payables = data.payables || [];
            $scope.payables1yr = data.payables1yr || [];
            $scope.payablesMon = data.payablesMon || [];
            $scope.payables1fyr = data.payables1fyr || [];
            $scope.payablesweek = data.payablesWeek || [];
            $scope.bankBalance = data.bankBalance && data.bankBalance.length ? Math.round(data.bankBalance[0].y) : 0;
            $scope.newCustomer = data.newCustomer || [];
            $scope.weeklyBilling = data.weeklyBilling || [];
            $scope.receives = data.receivablesList || [];
            $scope.pays = data.payablesList || [];
            setRevenueExpenseRows(data.totalRevExp);
            $scope.dashBoardBean.banklist='ALL';
            $scope.dashBoardBean.bankName='ALL';
            $scope.weeklyBillingx = [];

            for (var weeklyIndex = 0; weeklyIndex < $scope.weeklyBilling.length; weeklyIndex++) {
                $scope.weeklyBillingx.push($scope.weeklyBilling[weeklyIndex].name.toString());
            }

            $timeout(function() {
                if ($scope.canViewWidget('TOP_CUSTOMERS_REVENUE')) customerRevenue();
                if ($scope.canViewWidget('TOP_CUSTOMERS_VOLUME')) chartFuncVolume();
                if ($scope.canViewWidget('ACCOUNTS_RECEIVABLE')) chartFuncReceivables();
                if ($scope.canViewWidget('ACCOUNTS_PAYABLE')) chartFuncpayables();
                if ($scope.canViewWidget('RECEIVABLES_PAYABLES')) receivablesPayables();
                if ($scope.canViewWidget('BILLING_REMITTANCE')) weeklyBilling();
                if ($scope.canViewWidget('NEW_CUSTOMERS')) chartBubble();
                if ($scope.canViewWidget('BANK_BALANCE')) chartFuncbankBalance();
                if ($scope.canViewWidget('REVENUE_EXPENSES')) revExpense();
            }, 0);
        }).error(function() {
            logger.logError("Unable to load dashboard charts.");
        });
    };
    $scope.loadDashboardCharts = function() {
        if (dashboardChartsRequested) {
            return;
        }
        dashboardChartsRequested = true;
        $scope.dashBoardCustomerList();
    };
    
    function loadBankBalance() {
        if (!$scope.canViewWidget('BANK_BALANCE')) { return; }
        $scope.dashboardPeriod.bankBalance = 'As on ' + ($scope.bankBalanceDate.asOn || moment().format('DD/MM/YYYY'));
        $http.get('app/dashboard/getbankBalance', {
            params: {
                acctHead: $scope.dashBoardBean.banklist || 'ALL',
                asOn: $scope.bankBalanceDate.asOn || ''
            }
        }).success(function(data) {
            $scope.bankBalance = Math.round(data);
            if (document.getElementById('bankBalance')) {
                chartFuncbankBalance();
            }
        }).error(function() {
            logger.logError('Unable to load bank balance.');
        });
    }

    function loadRevenueChart() {
        var params = chartRangeParams('revenue', 'Revenue');
        params.topLimit = $scope.topCustomerLimit.revenue;
        $http.get('app/dashboard/allList', { params: params }).success(function(data) {
            $scope.customerlist = data.list || [];
            customerRevenue();
        }).error(function() {
            logger.logError('Unable to load customer revenue.');
        });
    }

    function loadVolumeChart() {
        var params = chartRangeParams('volume', 'volume');
        params.topLimit = $scope.topCustomerLimit.volume;
        $http.get('app/dashboard/allList', { params: params }).success(function(data) {
            $scope.customerVolume = data.list || [];
            chartFuncVolume();
        }).error(function() {
            logger.logError('Unable to load customer volume.');
        });
    }

    function loadReceivablePayableChart() {
        $http.get('app/dashboard/allList', { params: chartRangeParams('receivablePayable', 'receivablesPayables') }).success(function(data) {
            $scope.receives = data.list || [];
            $scope.pays = data.list1 || [];
            receivablesPayables();
        }).error(function() {
            logger.logError('Unable to load receivables vs payables.');
        });
    }

    function loadBillingChart() {
        $http.get('app/dashboard/allList', { params: chartRangeParams('billing', 'Weekly') }).success(function(data) {
            $scope.weeklyBilling = data.list || [];
            $scope.weeklyBillingx = [];
            for (var i = 0; i < $scope.weeklyBilling.length; i++) {
                $scope.weeklyBillingx.push($scope.weeklyBilling[i].name.toString());
            }
            weeklyBilling();
        }).error(function() {
            logger.logError('Unable to load billing vs remittance.');
        });
    }

    function loadNewCustomersChart() {
        $http.get('app/dashboard/allList', { params: chartRangeParams('newCustomers', 'newCustomer') }).success(function(data) {
            $scope.newCustomer = data.list || [];
            chartBubble();
        }).error(function() {
            logger.logError('Unable to load new customers.');
        });
    }

    function loadRevenueExpenseChart() {
        $http.get('app/dashboard/allList', { params: chartRangeParams('revenueExpense', 'revenueExp') }).success(function(data) {
            setRevenueExpenseRows(data.list);
            revExpense();
        }).error(function() {
            logger.logError('Unable to load revenue vs expenses.');
        });
    }

    var chartLoaders = {
        revenue: { widget: 'TOP_CUSTOMERS_REVENUE', load: loadRevenueChart },
        volume: { widget: 'TOP_CUSTOMERS_VOLUME', load: loadVolumeChart },
        receivablePayable: { widget: 'RECEIVABLES_PAYABLES', load: loadReceivablePayableChart },
        billing: { widget: 'BILLING_REMITTANCE', load: loadBillingChart },
        revenueExpense: { widget: 'REVENUE_EXPENSES', load: loadRevenueExpenseChart },
        newCustomers: { widget: 'NEW_CUSTOMERS', load: loadNewCustomersChart }
    };

    function reloadChart(key) {
        if (!$scope.canViewWidget(chartLoaders[key].widget)) { return; }
        $scope.dashboardPeriod[key] = rangeLabel(key);
        chartLoaders[key].load();
    }

    function isPickedDate(value) {
        return /^\d{2}\/\d{2}\/\d{4}$/.test(value || '');
    }

    // A chart reloads once both dates are picked, or once both are cleared back to its current view
    angular.forEach(chartLoaders, function(loader, key) {
        $scope.$watch('chartDates.' + key, function(range, previous) {
            if (range === previous || !$scope.dashboardAccessReady) { return; }
            var from = range.fromDate || '';
            var to = range.toDate || '';
            if (from === '' && to === '') {
                reloadChart(key);
            } else if (isPickedDate(from) && isPickedDate(to)) {
                if (dateNumber(from) > dateNumber(to)) {
                    logger.logError('From date must be on or before the To date.');
                    return;
                }
                reloadChart(key);
            }
        }, true);
    });

    $scope.clearChartDates = function(key) {
        $scope.chartDates[key] = { fromDate: '', toDate: '' };
    };

    $scope.revenueTopLimitChanged = function() {
        reloadChart('revenue');
    };

    $scope.volumeTopLimitChanged = function() {
        reloadChart('volume');
    };

    // Bank Balance is a closing balance, so it takes one As on date (blank = today)
    $scope.$watch('bankBalanceDate.asOn', function(value, previous) {
        if (value === previous || !$scope.dashboardAccessReady) { return; }
        if (!value || isPickedDate(value)) {
            loadBankBalance();
        }
    });

   $scope.cashFlowBtn = function(value) {
       var val='';
       $http.get('app/dashboard/allList?date='+val+'&toDate='+val+'&type='+'cashFlow'+'&id='+value).success(function(data) {
       $scope.cashFlow= data.list;
   $scope.cashFlowx=[];
   for(i=0;i<$scope.cashFlow.length ; i++){
           $scope.cashFlowx.push($scope.cashFlow[i].name.toString());
       }
       cashFlow();
            }).error(function(data) {
               logger.logError("Error Please Try Again");
               });
   }

   $scope.$watch('dashBoardBean.banklist', function(newValue, oldValue) {
       if (!$scope.dashboardAccessReady || !$scope.canViewWidget('BANK_BALANCE')) { return; }
       if (newValue != '' && newValue != undefined) {
           angular.forEach($scope.banklist || [], function(bank) {
               if (bank.id == newValue) {
                   $scope.dashBoardBean.bankName = bank.text;
               }
           });
           loadBankBalance();
       }
   });
    
    ///////////
   
    //app/usermaster/usercompanymodulelist
    
    $http.post('app/dashboard/getLoginCount').success(function(datas){
     if(datas.count==1){
       
         $location.path('/userupdatepwd');
         localStorage.setItem('getLoginDateDiff',0);
     }else{
        $http.post('app/dashboard/getLoginDateDiff').success(function(datas){
            if(datas.logCount>31)
                {
                $location.path('/userupdatepwd');
                localStorage.setItem('getLoginDateDiff',datas.logCount);
                }

         });
     }
     
    }).error(function(datas){
    }); 

    //$scope.csr = true;
    $scope.departmentName='';
    $scope.voyageList = function() {
        $http.post('app/dashboard/getUserObj').success(function(datas){
            $scope.userId = datas.userId;
            $scope.companyCode=datas.companyCode;
            if(datas){
                $scope.departmentName=datas.departmentName;
                $scope.loadDashboardWidgetAccess();

            }
        }).error(function(datas){
            logger.logError("Error");
        });
          
    };
   $scope.voyageList();
   
   
   
        
       $scope.loadCompletedVoyageList = function() {
        $http.post('voyage/actualVoyage/getActualVoyageListfordash').success(function(datas) {
            $scope.rowactualvoyageList = datas.getActualVoyageListfordash;
        }).error(function() {
            logger.logError("Error");
        });
    };

    $scope.loadEstimateLists = function() {
        $scope.check = false;
        $http.post('app/estimates/getestimateapproveVoyage').success(function(datas) {
            if (datas.getestimateapproveVoyage.length > 0) {
                $scope.rowestimateapproveVoyageList = datas.getestimateapproveVoyage;
            } else {
                $scope.check = true;
            }
        }).error(function() {
            logger.logError("Error");
        });
        $http.post('app/estimates/getestimatependingVoyage').success(function(datas) {
            if (datas.getestimateapproveVoyage.length > 0) {
                $scope.rowestimatependingVoyageList = datas.getestimateapproveVoyage;
            } else {
                $scope.check = true;
            }
        }).error(function() {
            logger.logError("Error");
        });
    };

    $scope.loadSchedulerLog = function() {
        $http.post('app/estimates/getloginScheduler').success(function(datas) {
            if (datas.getloginscheduler.length > 0) {
                $scope.rowestimatependingloginList = datas.getloginscheduler;
            }
        }).error(function() {
            logger.logError("Error");
        });
    };
//   $http.post('app/commonUtility/getCompVoyageDash').success(function(datas){       
//       $scope.rowRevCostCompleted= datas.commonUtilityBean;     
//       console.log('---getCompVoyageDash---');
//       console.log($scope.rowRevCostCompleted);
//         
//  }).error(function(datas){
//  logger.logError("Error");
//});
   $scope.allocateRev=function(voyage,jvtype,service){
     
       
       if(jvtype!=undefined && jvtype!='' && jvtype!=null){
           $('.LoadingIndicator').show();
       $scope.jvtariff={
               pol:'',
               customer:'',
               pod:'',
               slot:'',
               validTo:'',
               validFrom:'',
               jvtype:jvtype,
               voyage:voyage
               }     
       
       
       $http.post('app/dashboard/showdata',$scope.jvtariff).success(function(datas) {
           $('.LoadingIndicator').hide();
           if(datas.success == true){ 
               $scope.listJournalVoucherDTO=datas.listJournalVoucherDTO;
                 ngDialog.open({
                scope : $scope,
                template : 'jvrevenueallocation',
                controller : $controller('jvReportModelControl', {
                $scope : $scope,
                listJournalVoucherDTO : $scope.listJournalVoucherDTO
           }),
           className : 'ngdialog-theme-plain',
           showClose : false,
           closeByDocument : false,
           closeByEscape : false,
           preCloseCallback : $scope.getList
       });
               
             
      }else{
               logger.logError(datas.message);
           }
          
             }).error(function(datas) {
         });
       }else{
           logger.logError("JV Share not available for service "+service);
       }
   }
   
   
 //current_date
   $scope.currentDate = new Date();
   $scope.currentDate.setDate($scope.currentDate.getDate());   
   var date = $scope.currentDate.getDate();
   var month = $scope.currentDate.getMonth() + 1;
   var year = $scope.currentDate.getFullYear();
   $scope.todaysDate = date+'/'+month+'/'+year;

 
   $scope.closeDialog = function() {
       ngDialog.close();
   };     
});

app.controller('SailCtrl', function($scope, toaster, $rootScope, $http, $location, $interval, logger, utilsService, $state,
    sharedProperties, $window, $notification, $timeout, validationService) {

    $scope.versionflag = false;
    $http.post('app/dashboard/Scheduleversioncheck').success(function(datas) {
        if (datas.success) {
            $scope.version = datas.version;
            $scope.versionflag = true;

        }
    }).error(function(datas) {
        logger.logError("Error");
    });
     $timeout = setTimeout(myGreeting, 10000);
     function myGreeting() {
      $scope.versionflag = false;
      }

    $scope.calcOffset = function(ev) {
        var elementFind = angular.element("#Sail-list");
        $scope.style = {
            top: 3 - (elementFind[0].offsetHeight) + 'px',
            right: -elementFind[0].offsetWidth + 'px'
        };
    };
    $('body').on("click", function(event) {
        if (angular.element('#Sail-list').hasClass('active') &&
            document.readyState == 'complete' && $('.list-group').children().length > 0) {
            if ($(event.target)[0].parentElement.id != 'todo') {
                angular.element('#todo').trigger('click');
            }

        }
    });

});

/*Suresh Area*/

app.controller('piechartCtrl',  function($filter,$scope,toaster, $rootScope,ngDialog, $http, $location, logger, utilsService, $state,
        sharedProperties, $window , validationService, $timeout) {
       
    //chart 1
    $scope.pieDate = false;
    $scope.pieWeek = false;
    $scope.pieMonth = false;
    $scope.pieYear = false;
    
    //chart 2
    $scope.pieamDate = false;
    $scope.pieamWeek = false;
    $scope.pieamMonth = false;
    $scope.pieamYear = false;
    
    $scope.show1 = true;
    $scope.show2 = true;
    
    
    $scope.piechart = {
            typeId :'',
            Date :'',
            yearName :'',
            weekName :'',
            monthName :'',
            
            typeamId :'',
            Dateam :'',
            yearamName :'',
            weekamName :'',
            monthamName :''
                
    }    
       
    
    //marquee list
    $http.get('app/recentlyChanged/marqueelist').success(function(data) {
        console.log("marqueelist");
        console.log(data);
        $rootScope.marqueelist = data.marqueeName;

    }).error(function(data) {
    }); 
    
    
     //get List
    $scope.typeList = [ {
        id : '1',
        text : 'Date'
    }, {
        id : '2',
        text : 'Week'
    }, {
        id : '3',
        text : 'Month'
    }, {
        id : '4',
        text : 'Year'
    } ];
    
    $scope.monthList = [ {
        id : '0',
        text : 'Jan'
    }, {
        id : '1',
        text : 'Feb'
    }, {
        id : '2',
        text : 'Mar'
    }, {
        id : '3',
        text : 'April'
    } , {
        id : '4',
        text : 'May'
    }, {
        id : '5',
        text : 'Jun'
    }, {
        id : '6',
        text : 'Jul'
    }, {
        id : '7',
        text : 'Aug'
    }, {
        id : '8',
        text : 'Sep'
    }, {
        id : '9',
        text : 'Oct'
    }, {
        id : '10',
        text : 'Nov'
    }, {
        id : '11',
        text : 'Dec'
    }];
    
    $scope.weekList = [ {
        id : '01',
        text : '01'
    }, {
        id : '02',
        text : '02'
    }, {
        id : '03',
        text : '03'
    }, {
        id : '04',
        text : '04'
    } , {
        id : '05',
        text : '05'
    }, {
        id : '06',
        text : '06'
    }, {
        id : '07',
        text : '07'
    }, {
        id : '08',
        text : '08'
    }, {
        id : '09',
        text : '09'
    }, {
        id : '10',
        text : '10'
    }, {
        id : '11',
        text : '11'
    }, {
        id : '12',
        text : '12'
    }, {
        id : '13',
        text : '13'
    }, {
        id : '14',
        text : '14'
    } , {
        id : '15',
        text : '15'
    }, {
        id : '16',
        text : '16'
    }, {
        id : '17',
        text : '17'
    }, {
        id : '18',
        text : '18'
    }, {
        id : '19',
        text : '19'
    }, {
        id : '20',
        text : '20'
    },{
        id : '21',
        text : '21'
    }, {
        id : '22',
        text : '22'
    }, {
        id : '23',
        text : '23'
    }, {
        id : '24',
        text : '24'
    } , {
        id : '25',
        text : '25'
    }, {
        id : '26',
        text : '26'
    }, {
        id : '27',
        text : '27'
    }, {
        id : '28',
        text : '28'
    }, {
        id : '29',
        text : '29'
    }, {
        id : '30',
        text : '30'
    },{
        id : '31',
        text : '31'
    }, {
        id : '32',
        text : '32'
    }, {
        id : '33',
        text : '33'
    }, {
        id : '34',
        text : '34'
    } , {
        id : '35',
        text : '35'
    }, {
        id : '36',
        text : '36'
    }, {
        id : '37',
        text : '37'
    }, {
        id : '38',
        text : '38'
    }, {
        id : '39',
        text : '39'
    }, {
        id : '40',
        text : '40'
    },{
        id : '41',
        text : '41'
    }, {
        id : '42',
        text : '42'
    }, {
        id : '43',
        text : '43'
    }, {
        id : '44',
        text : '44'
    } , {
        id : '45',
        text : '45'
    }, {
        id : '46',
        text : '46'
    }, {
        id : '47',
        text : '47'
    }, {
        id : '48',
        text : '48'
    }, {
        id : '49',
        text : '49'
    }, {
        id : '50',
        text : '50'
    }, {
        id : '51',
        text : '51'
    }, {
        id : '52',
        text : '52'
    }];
    
  //get List Ends
    
    $scope.checkcurrentDate = new Date();
    
    //current_date
    $scope.currentDateChart = new Date();
    $scope.currentDateChart.setDate($scope.currentDateChart.getDate());   
    var date = $scope.currentDateChart.getDate();
    var month = $scope.currentDateChart.getMonth() + 1;
    var year = $scope.currentDateChart.getFullYear();
    $scope.currentDateChart = date+'/'+month+'/'+year;
    //previous _date
    $scope.previousDate = new Date();
    $scope.previousDate.setDate($scope.previousDate.getDate()- 1);   
    var date = $scope.previousDate.getDate();
    var month = $scope.previousDate.getMonth() + 1;
    var year = $scope.previousDate.getFullYear();
    $scope.yesterday = date+'/'+month+'/'+year;
    
    //Get Current Week
    var elm = document.createElement('input')
    elm.type = 'week'
    elm.valueAsDate = new Date()
    var week = elm.value.split('W').pop()  
    
    //Get Current Year
    var d = new Date();
    var year = d.getFullYear();
    
    //Get Current month
    var d = new Date();
    var month = d.getMonth();
    
    //Get Year
    $scope.getYearList = function(){
        var yearList = [];
        for(var i=0;i<5;i++){
            var currentYear = Number(moment().format("YYYY"));
            var obj = {id:(currentYear-i).toString(),text:(currentYear-i).toString()};
            yearList.push(obj);
        }
        console.log(yearList);
        return yearList;
    }
    
    $scope.yearList=$scope.getYearList();
    

   
    
    /*watch functionality*/
    $scope.$watch('piechart.typeId', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            
            if(newValue == '1'){
                $scope.pieDate = true;
                $scope.piechart.Date = $scope.yesterday;
                $scope.piechart.yearName ='';
                $scope.piechart.weekName ='';
                $scope.piechart.monthName ='';
                $scope.pieWeek = false;
                $scope.pieMonth = false;
                $scope.pieYear = false;
            }else if(newValue == '2'){               
                $scope.pieDate = false;              
                $scope.pieMonth = false;
                $scope.pieWeek = true;
                $scope.pieYear = true;
                $scope.piechart.yearName = year.toString();
                $scope.piechart.weekName = week.toString();
                $scope.piechart.Date ='';
                $scope.piechart.monthName ='';
            }else if(newValue == '3'){
                $scope.pieDate = false;              
                $scope.pieMonth = true;                
                $scope.pieWeek = false;
                $scope.pieYear = true;
                $scope.piechart.monthName = month.toString();
                $scope.piechart.yearName = year.toString();
                $scope.piechart.Date ='';
                $scope.piechart.weekName ='';
            }else if(newValue == '4'){
                $scope.pieDate = false;              
                $scope.pieMonth = false;
                $scope.pieWeek = false;
                $scope.pieYear = true;
                $scope.piechart.yearName = year.toString();
                $scope.piechart.Date ='';
                $scope.piechart.weekName ='';
                $scope.piechart.monthName ='';
            }
            
            
        }
     });
    
    $scope.viewChart = function(piechart){
        if ( $scope.piechart.Date != '' &&  $scope.piechart.Date != undefined) {
            
            
            var newValue = $scope.piechart.Date;
            var date = newValue.substring(0, 2);
            var month = newValue.substring(3, 5);
            var year = newValue.substring(6, 10);
            var newValue = new Date(year, month - 1, date);
            var today = new Date();
    
            if(newValue > today){               
              logger.logError("Date Cannot be greater than Current Date");
            }else{
                $http.post('app/dashboard/pieDate?date='+$scope.piechart.Date).success(function(datas){
                    
                    $scope.noofapproved = datas.chartBean.count1;
                    $scope.noofinvgenerated = datas.chartBean.count2;                 
                    
                    if($scope.noofapproved != 0 && $scope.noofinvgenerated == 0){
                        $scope.show1 = true;
                        $scope.loadChart();
                    }else if($scope.noofinvgenerated !=0 && $scope.noofapproved == 0){
                        $scope.show1 = true;
                        $scope.loadChart();
                    }else if($scope.noofapproved != 0 && $scope.noofinvgenerated != 0){
                        $scope.show1 = true;
                        $scope.loadChart();
                    }else if($scope.noofapproved == 0 && $scope.noofinvgenerated == 0){
                        $scope.show1 = false;
                        $scope.loadChart();
                    } 
                       
                    
                }).error(function(datas){
                    logger.logError("Error");
                }); 
            }            
            
           
            
        }else if ($scope.piechart.yearName != '' && $scope.piechart.yearName != undefined && $scope.piechart.weekName != '' && $scope.piechart.weekName != undefined) {
          
            $http.post('app/dashboard/pieWeek?year='+$scope.piechart.yearName+"&week="+$scope.piechart.weekName).success(function(datas){
                
                $scope.noofapproved = datas.chartBean.count1;
                $scope.noofinvgenerated = datas.chartBean.count2;
                if($scope.noofapproved != 0 && $scope.noofinvgenerated == 0){
                    $scope.show1 = true;
                    $scope.loadChart();
                }else if($scope.noofinvgenerated != 0 && $scope.noofapproved == 0){
                    $scope.show1 = true;
                    $scope.loadChart();
                }else if($scope.noofapproved != 0 && $scope.noofinvgenerated != 0){
                    $scope.show1 = true;
                    $scope.loadChart();
                } else if($scope.noofapproved == 0 && $scope.noofinvgenerated == 0){
                    $scope.show1 = false;
                    $scope.loadChart();
                }   
                
            }).error(function(datas){
                logger.logError("Error");
            });
        }else if ($scope.piechart.yearName != '' && $scope.piechart.yearName != undefined && $scope.piechart.monthName != '' && $scope.piechart.monthName != undefined) {
             $http.post('app/dashboard/pieMonth?year='+$scope.piechart.yearName+"&month="+$scope.piechart.monthName).success(function(datas){
                
                 $scope.noofapproved = datas.chartBean.count1;
                 $scope.noofinvgenerated = datas.chartBean.count2;
                 if($scope.noofapproved != 0 && $scope.noofinvgenerated == 0){
                     $scope.show1 = true;
                     $scope.loadChart();
                 }else if($scope.noofinvgenerated !=0 && $scope.noofapproved == 0){
                     $scope.show1 = true;
                     $scope.loadChart();
                 }else if($scope.noofapproved != 0 && $scope.noofinvgenerated != 0){
                     $scope.show1 = true;
                     $scope.loadChart();
                 }else if($scope.noofapproved == 0 && $scope.noofinvgenerated == 0){
                     $scope.show1 = false;
                     $scope.loadChart();
                 }   
                
            }).error(function(datas){
                logger.logError("Error");
            });
        }else if ($scope.piechart.yearName != '' && $scope.piechart.yearName != undefined ) {
            $http.post('app/dashboard/pieYear?year='+$scope.piechart.yearName).success(function(datas){
                
                $scope.noofapproved = datas.chartBean.count1;
                $scope.noofinvgenerated = datas.chartBean.count2;
                if($scope.noofapproved != 0 && $scope.noofinvgenerated == 0){
                    $scope.show1 = true;
                    $scope.loadChart();
                }else if($scope.noofinvgenerated !=0 && $scope.noofapproved == 0){
                    $scope.show1 = true;
                    $scope.loadChart();
                }else if($scope.noofapproved != 0 && $scope.noofinvgenerated != 0){
                    $scope.show1 = true;
                    $scope.loadChart();
                }else if($scope.noofapproved == 0 && $scope.noofinvgenerated == 0){
                    $scope.show1 = false;
                    $scope.loadChart();
                }  
            
        }).error(function(datas){
            logger.logError("Error");
        });
        }
    }
   
    
    $scope.loadChart = function(){
        
        $('#piechart1').highcharts({
            chart: {
                type: 'column'
            },
            title: {
                text: 'Pending to be Invoiced Loadings approved till on : '+$scope.yesterday+' Vs Invoice generated on/after : '+$scope.yesterday
            },
            xAxis: {
                type: 'category'
            },
            yAxis: {
                allowDecimals: false,
                title: {
                    text: 'Count'
                }
            },
            legend: {
                enabled: false
            },
            tooltip: {
                pointFormat : '{series.name}: <b>{point.y}</b> ({point.share:.1f} %)'
            },
            plotOptions: {
                column: {
                    dataLabels: {
                        enabled: true,
                        format: '{point.y} ({point.share:.1f} %)'
                    }
                }
            },
            series: [{
                name: 'Count',
                colorByPoint: true,
                data: withShares([{
                    name: 'Pending To Be Invoiced',
                    y:   Number($scope.noofapproved) || 0
                }, {
                    name: 'Invoice Generated',
                    y:   Number($scope.noofinvgenerated) || 0
                }])
            }]
        });
        
    }
    
    
    $scope.$watch('piechart.typeamId', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            
            if(newValue == '1'){
                $scope.pieamDate = true;
                $scope.piechart.Dateam = $scope.yesterday;
                $scope.piechart.yearamName ='';
                $scope.piechart.weekamName ='';
                $scope.piechart.monthamName ='';
                $scope.pieamWeek = false;
                $scope.pieamMonth = false;
                $scope.pieamYear = false;
            }else if(newValue == '2'){               
                $scope.pieamDate = false;              
                $scope.pieamMonth = false;
                $scope.pieamWeek = true;
                $scope.pieamYear = true;
                $scope.piechart.yearamName = year.toString();
                $scope.piechart.weekamName = week.toString();
                $scope.piechart.Dateam ='';
                $scope.piechart.monthamName ='';
            }else if(newValue == '3'){
                $scope.pieamDate = false;              
                $scope.pieamMonth = true;                
                $scope.pieamWeek = false;
                $scope.pieamYear = true;
                $scope.piechart.monthamName = month.toString();
                $scope.piechart.yearamName = year.toString();
                $scope.piechart.Dateam ='';
                $scope.piechart.weekamName ='';
            }else if(newValue == '4'){
                $scope.pieamDate = false;              
                $scope.pieamMonth = false;
                $scope.pieamWeek = false;
                $scope.pieamYear = true;
                $scope.piechart.yearamName = year.toString();
                $scope.piechart.Dateam ='';
                $scope.piechart.weekamName ='';
                $scope.piechart.monthamName ='';
            }
            
            
        }
     });
    
    
    $scope.viewamChart = function(piechart){
        if ( $scope.piechart.Dateam != '' &&  $scope.piechart.Dateam != undefined) {
            
            var newValuee = $scope.piechart.Dateam;
            var datee = newValuee.substring(0, 2);
            var monthe = newValuee.substring(3, 5);
            var yeare = newValuee.substring(6, 10);
            var newValuee = new Date(yeare, monthe - 1, datee);
            var todaye = new Date();
    
            if(newValuee > todaye){               
              logger.logError("Date Cannot be greater than Current Date");
            }else{
                
                $http.post('app/dashboard/pieamDate?date='+$scope.piechart.Dateam).success(function(datas){
                    
                    $scope.noofautoinvgenerated = datas.chartBean.count2;
                    $scope.noofmanualinvgenerated = datas.chartBean.count3;                 
                   if($scope.noofautoinvgenerated != 0 && $scope.noofmanualinvgenerated == 0){
                       $scope.show2 = true;
                        $scope.loadamChart();
                    }else if($scope.noofmanualinvgenerated !=0 && $scope.noofautoinvgenerated == 0){
                        $scope.show2 = true;
                        $scope.loadamChart();
                    }else if($scope.noofautoinvgenerated != 0 && $scope.noofmanualinvgenerated != 0){
                        $scope.show2 = true;
                        $scope.loadamChart();
                    } else if($scope.noofautoinvgenerated == 0 && $scope.noofmanualinvgenerated == 0){
                        $scope.show2 = false;
                        $scope.loadamChart();
                    } 
                    
                }).error(function(datas){
                    logger.logError("Error");
                });
            }
            
           
        }else if ($scope.piechart.yearamName != '' && $scope.piechart.yearamName != undefined && $scope.piechart.weekamName != '' && $scope.piechart.weekamName != undefined) {
          
            $http.post('app/dashboard/pieamWeek?year='+$scope.piechart.yearamName+"&week="+$scope.piechart.weekamName).success(function(datas){
                
               
               
                $scope.noofautoinvgenerated = datas.chartBean.count2;
                $scope.noofmanualinvgenerated = datas.chartBean.count3; 
                if($scope.noofautoinvgenerated != 0 && $scope.noofmanualinvgenerated == 0){
                    $scope.show2 = true;
                    $scope.loadamChart();
                }else if($scope.noofmanualinvgenerated !=0 && $scope.noofautoinvgenerated == 0){
                    $scope.show2 = true;
                    $scope.loadamChart();
                }else if($scope.noofautoinvgenerated != 0 && $scope.noofmanualinvgenerated != 0){
                    $scope.show2 = true;
                    $scope.loadamChart();
                } else if($scope.noofautoinvgenerated == 0 && $scope.noofmanualinvgenerated == 0){
                    $scope.show2 = false;
                    $scope.loadamChart();
                } 
                 
                
            }).error(function(datas){
                logger.logError("Error");
            });
        }else if ($scope.piechart.yearamName != '' && $scope.piechart.yearamName != undefined && $scope.piechart.monthamName != '' && $scope.piechart.monthamName != undefined) {
             $http.post('app/dashboard/pieamMonth?year='+$scope.piechart.yearamName+"&month="+$scope.piechart.monthamName).success(function(datas){
                
          
                
                 $scope.noofautoinvgenerated = datas.chartBean.count2;
                 $scope.noofmanualinvgenerated = datas.chartBean.count3; 
                 if($scope.noofautoinvgenerated != 0 && $scope.noofmanualinvgenerated == 0){
                     $scope.show2 = true;
                     $scope.loadamChart();
                 }else if($scope.noofmanualinvgenerated !=0 && $scope.noofautoinvgenerated == 0){
                     $scope.show2 = true;
                     $scope.loadamChart();
                 }else if($scope.noofautoinvgenerated != 0 && $scope.noofmanualinvgenerated != 0){
                     $scope.show2 = true;
                     $scope.loadamChart();
                 } else if($scope.noofautoinvgenerated == 0 && $scope.noofmanualinvgenerated == 0){
                     $scope.show2 = false;
                     $scope.loadamChart();
                 } 
                 
                
            }).error(function(datas){
                logger.logError("Error");
            });
        }else if ($scope.piechart.yearamName != '' && $scope.piechart.yearamName != undefined ) {
            $http.post('app/dashboard/pieamYear?year='+$scope.piechart.yearamName).success(function(datas){
                
              
               
                $scope.noofautoinvgenerated = datas.chartBean.count2;
                $scope.noofmanualinvgenerated = datas.chartBean.count3; 
                if($scope.noofautoinvgenerated != 0 && $scope.noofmanualinvgenerated == 0){
                    $scope.show2 = true;
                    $scope.loadamChart();
                }else if($scope.noofmanualinvgenerated !=0 && $scope.noofautoinvgenerated == 0){
                    $scope.show2 = true;
                    $scope.loadamChart();
                }else if($scope.noofautoinvgenerated != 0 && $scope.noofmanualinvgenerated != 0){
                    $scope.show2 = true;
                    $scope.loadamChart();
                } else if($scope.noofautoinvgenerated == 0 && $scope.noofmanualinvgenerated == 0){
                    $scope.show2 = false;
                    $scope.loadamChart();
                } 
                
            
        }).error(function(datas){
            logger.logError("Error");
        });
        }
    }
    
        $scope.loadamChart = function(){
        
        $('#piechart2').highcharts({
            chart: {
                type: 'column'
            },
            title: {
                text: 'Automation Vs Manual Invoice generated on/after : ' + $scope.yesterday
            },
            xAxis: {
                type: 'category'
            },
            yAxis: {
                allowDecimals: false,
                title: {
                    text: 'Count'
                }
            },
            legend: {
                enabled: false
            },
            tooltip: {
                pointFormat : '{series.name}: <b>{point.y}</b> ({point.share:.1f} %)'
            },
            plotOptions: {
                column: {
                    dataLabels: {
                        enabled: true,
                        format: '{point.y} ({point.share:.1f} %)'
                    }
                }
            },
            series: [{
                name: 'Count',
                colorByPoint: true,
                data: withShares([{
                    name: 'Automatic Invoice Generated',
                    y:   Number($scope.noofautoinvgenerated) || 0
                },{
                    name: 'Manual Invoice Generated',
                    y:   Number($scope.noofmanualinvgenerated) || 0
                }])
            }]
        });
        
    }
    
        $scope.onloadpieChart = function(){
            $scope.piechart.typeId ="1";       
            $scope.piechart.Date =$scope.yesterday;
            if ( $scope.piechart.Date != '' &&  $scope.piechart.Date != undefined) {
                $http.post('app/dashboard/pieDate?date='+$scope.piechart.Date).success(function(datas){
                   
                    $scope.noofapproved = datas.chartBean.count1;
                    $scope.noofinvgenerated = datas.chartBean.count2;
                    if($scope.noofapproved != 0 && $scope.noofinvgenerated == 0){
                        $scope.show1 = true;
                        $scope.loadChart();
                    }else if($scope.noofinvgenerated !=0 && $scope.noofapproved == 0){
                        $scope.show1 = true;
                        $scope.loadChart();
                    }else if($scope.noofapproved != 0 && $scope.noofinvgenerated !=0){
                        $scope.show1 = true;
                        $scope.loadChart();
                    }else if($scope.noofapproved == 0 && $scope.noofinvgenerated == 0){
                        $scope.show1 = false;
                        $scope.loadChart();
                    }     
                       
                    
                }).error(function(datas){
                    logger.logError("Error");
                });
            }
            $scope.piechart.typeamId ="1";
            $scope.piechart.Dateam =$scope.yesterday;  //remove
            if ( $scope.piechart.Dateam != '' &&  $scope.piechart.Dateam != undefined) {
                $http.post('app/dashboard/pieamDate?date='+$scope.piechart.Dateam).success(function(datas){
                   
                  
                   
                    $scope.noofautoinvgenerated = datas.chartBean.count2;
                    $scope.noofmanualinvgenerated = datas.chartBean.count3; 
                    if($scope.noofautoinvgenerated != 0 && $scope.noofmanualinvgenerated == 0){
                        $scope.show2 = true;
                        $scope.loadamChart();
                    }else if($scope.noofmanualinvgenerated !=0 && $scope.noofautoinvgenerated == 0){
                        $scope.show2 = true;
                        $scope.loadamChart();
                    }else if($scope.noofautoinvgenerated != 0 && $scope.noofmanualinvgenerated !=0){
                        $scope.show2 = true;
                        $scope.loadamChart();
                    }else if($scope.noofautoinvgenerated == 0 && $scope.noofmanualinvgenerated == 0){
                        $scope.show2 = false;
                        $scope.loadamChart();
                    }  
                     
                       
                    
                }).error(function(datas){
                    logger.logError("Error");
                });
            }
        }
        $scope.onloadpieChart();
        
        
    
});

/*Suresh Area*/

app.controller('PricingCtrl',  function($filter,$scope,toaster, $rootScope,ngDialog, $http, $location, logger, utilsService, $state,
        sharedProperties, $window , validationService, $timeout) {
    $scope.hideBreadcrumb=true;
    $scope.hideUploadIcon=true;
    $scope.hideDownloadIcon=true;
    $scope.hideAddIcon=true;
    $scope.hideEditIcon=true;
    $scope.hideDownloadIcon=false;
    
    $scope.colShowHide=false;
    $scope.colShow = function(param){
            $scope.showHide=true;
    }
    
    $scope.colHide = function(param){
            $scope.showHide=false;
    }

    
    $http.post('app/dashboard/getQuotationDelay').success(function(datas){
        if(datas.success){           
            $scope.rowCollectionBl= datas.pendingBlList; 
            
            if(datas.count==1){
                
                $location.path('/userupdatepwd');
                localStorage.setItem('getLoginDateDiff',0);
            }else{
                    if(datas.logCount>31)
                        {
                        $location.path('/userupdatepwd');
                        localStorage.setItem('getLoginDateDiff',datas.logCount);
                        }
                    
            }
        }        
        }).error(function(datas){
        logger.logError("Error");
    });
    
    $scope.showTeus=function(pendingBl){
        $scope.pendingBl=pendingBl;
        
        $http.post('app/dashboard/quotationdetails').success(function(datas){
            if(datas.success){           
                $scope.pendingBl.list= datas;            
            }        
            }).error(function(datas){
            logger.logError("Error");
        });
        
        
        ngDialog.open({
            template : 'findcontainer',
            scope : $scope
        });
    
    }
    
    
  $scope.closeDialog = function() {
        
        ngDialog.close();
        
    };
    
});

app.controller('PricingAdminCtrl',  function($filter,$scope,toaster, $rootScope,ngDialog, $http, $location, logger, utilsService, $state,
        sharedProperties, $window , validationService, $timeout) {
    $scope.hideBreadcrumb=true;
    $scope.hideUploadIcon=true;
    $scope.hideDownloadIcon=true;
    $scope.hideAddIcon=true;
    $scope.hideEditIcon=true;
    $scope.hideDownloadIcon=false;
    
    $scope.colShowHide=false;
    $scope.colShow = function(param){
            $scope.showHide=true;
    }
    
    $scope.colHide = function(param){
            $scope.showHide=false;
    }
     
    if ($scope.canViewWidget('CSR_PRICING_QUOTE_NOT_READY')) {
        $http.post('app/dashboard/getQuotationDelay').success(function(datas){
            if(datas.success){           
                $scope.rowCollectionBl= datas.pendingBlList;   
               
                if(datas.count==1){
                    
                    $location.path('/userupdatepwd');
                    localStorage.setItem('getLoginDateDiff',0);
                }else{
                        if(datas.logCount>31)
                            {
                            $location.path('/userupdatepwd');
                            localStorage.setItem('getLoginDateDiff',datas.logCount);
                            }
                        
                }
            }        
        }).error(function(datas){
            logger.logError("Error");
        });
    }
    
    $scope.showTeus=function(pendingBl){
        $scope.pendingBl=pendingBl;
        
//        $http.post('app/dashboard/quotationdetails').success(function(datas){
//            if(datas.success){           
//                $scope.pendingBl.list= datas;            
//            }        
//            })
//            .error(function(datas){
//            logger.logError("Error");
//        });
        
        ngDialog.open({
            template : 'findcontainer',
            scope : $scope
        });
    }
    
    
  $scope.closeDialog = function() {
        ngDialog.close();
    };
    
});

//app.controller('topCtrl',  function($filter,$scope,toaster, $rootScope,ngDialog, $http, $location, logger, utilsService, $state,
//        sharedProperties, $window , validationService, $timeout) {
//    
//     
//    var date = new Date();
//    var year = date.getFullYear();
//    $scope.yearList = [];
//    $scope.year = year.toString();
//    $scope.years = year.toString();
//    
//    $scope.getYearList = function(){
//        var yearList = [];
//        for(var i=0;i<5;i++){
//            var currentYear = Number(moment().format("YYYY"));
//            var obj = {id:(currentYear-i).toString(),text:(currentYear-i).toString()};
//            yearList.push(obj);
//        }
//        console.log(yearList);
//        return yearList;
//    }
//    
//    $scope.yearList=$scope.getYearList();
//    $scope.get10List = function() {
//        $http({
//            url: "app/csrreports/toptennvomlo", 
//            method: "GET",
//            params: {
//                'year':$scope.year
//            }
//         }).success(function(data) {
//             $scope.nvoCollection =data[0];
//             $scope.mloCollection=data[1];
//             console.log(data)
//         });
//    };
////    $scope.get15List = function() {
////        $http({
////            url: "app/csrreports/topFifteenCust", 
////            method: "GET",
////            params: {
////                'year':$scope.years
////            }
////         }).success(function(data) {
////             $scope.ssfList =data[0];
////             $scope.xclList=data[1];
////             $scope.oelList=data[2];
////         });
////    };
//    if($scope.userId=='M001' || $scope.userId=='E225'){
//      $scope.get10List();
////      $scope.get15List();
//    }
//    
//  $scope.closeDialog = function() {
//        ngDialog.close();
//    };
//    
//});

app.controller('CsrCtrl',  function($filter,$scope,toaster, $rootScope,ngDialog, $http, $location, logger, utilsService, $state,
        sharedProperties, $window , validationService, $timeout) {
    
    $scope.colShowHide=false;
    $scope.colShow = function(param){
            $scope.showHide=true;
    }
    
    $scope.colHide = function(param){
            $scope.showHide=false;
    }
     
    
    var date = new Date();
    var year = date.getFullYear();
    $scope.yearList = [];
    $scope.year = year.toString();
    $scope.years = year.toString();
    
    $scope.getYearList = function(){
        var yearList = [];
        for(var i=0;i<5;i++){
            var currentYear = Number(moment().format("YYYY"));
            var obj = {id:(currentYear-i).toString(),text:(currentYear-i).toString()};
            yearList.push(obj);
        }
        console.log(yearList);
        return yearList;
    }
    
    $scope.yearList=$scope.getYearList();
    
       
    
    $scope.get10List = function() {
        $http({
            url: "app/csrreports/toptennvomlo", 
            method: "GET",
            params: {
                'year':$scope.year
            }
         }).success(function(data) {
             $scope.nvoCollection =data[0];
             $scope.mloCollection=data[1];
             console.log(data)
         });
    };
//    $scope.get15List = function() {
//        $http({
//            url: "app/csrreports/topFifteenCust", 
//            method: "GET",
//            params: {
//                'year':$scope.years
//            }
//         }).success(function(data) {
//             $scope.ssfList =data[0];
//             $scope.xclList=data[1];
//             $scope.oelList=data[2];
//         });
//    };
    if ($scope.canViewWidget('CSR_TOP_10_NVO_MLO')) {
      $scope.get10List();
//      $scope.get15List();
    }
    
    $scope.holdbutton=function(obj){
       obj.holdbut=true;
        $scope.d={
               holdbut:true,
                transdtlid:obj.transdtlid
        }
        $http.post('app/dashboard/updateTransPendin',$scope.d).success(function(data) {
  if(data.success==true){
                
            }else{
                
            }
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
    }
    $scope.holdTdrApproval=function(obj){
      
        $location.path('operations/loading/transLoadingSearch/holdcontainer/' + obj.bookingDetailId);
     }
    
    $scope.retrivebutton=function(obj){
        obj.holdbut=false;
        $scope.d={
                holdbut:false,
                transdtlid:obj.transdtlid
        }
        $http.post('app/dashboard/updateTransPendin', $scope.d).success(function(data) {
            if(data.success==true){
                
            }else{
                
            }
        
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
    }
    
  $scope.closeDialog = function() {
        ngDialog.close();
    };
    
    $scope.vesselAlloc={
            voyage:'',
            vessel:''
    };
    
    $scope.details={
            timePeriod : '0'
    }
    
    $scope.timePeriodList = [{id:'0',text:'Today'},
                             {id:'7',text:'Last Seven Days'},
                             {id:'90',text:'Last 3 Months'},
                             {id:'180',text:'Last 6 Months'},
                             {id:'365',text:'Current Year'}
                             ];
    
    $scope.cyfodata={
            vessel:'',
            voyage:'',
            rotation:'',
            polseq:'',
            pol:'',
            pod:''
    }
    $scope.hideBreadcrumb=true;
    $scope.hideUploadIcon=true;
    $scope.hideDownloadIcon=true;
    $scope.hideAddIcon=true;
    $scope.hideEditIcon=true;
    $scope.hideDownloadIcon=false;
    
    $scope.closeDialog = function() {
        
        
        ngDialog.close();
        
    };
    if ($scope.canViewWidget('CSR_BILLING_PENDING')) {
    $http.post('app/dashboard/getFinanceList').success(function(datas){
        if(datas.success){
            $scope.rowCollectionBl= datas.pendingBlList;
            
          /*  if(datas.count==1){
                $location.path('/userupdatepwd');
            }else{
                //$http.post('app/dashboard/getLoginDateDiff').success(function(datas){
                    if(datas.logCount>91 || datas.logCount=='null' || datas.logCount== '' || datas.logCount==' ' || datas.logCount=='NULL')
                        {
                        $location.path('/userupdatepwd');
                        }
            }*/
            if(datas.count==1){
                
                $location.path('/userupdatepwd');
                localStorage.setItem('getLoginDateDiff',0);
            }else{
                    if(datas.logCount>31)
                        {
                        $location.path('/userupdatepwd');
                        localStorage.setItem('getLoginDateDiff',datas.logCount);
                        }
                    
            }        
            
        }        
        }).error(function(datas){
        logger.logError("Error");
    });
    }
    $scope.$watch('cyfodata.vessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/voyageList?vesselCode='+newValue).success(function(data) {
                $scope.voyageList=data; 
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        }else{          
            $scope.voyageList=[];
            $scope.cyfodata.voyage='';
            $scope.cyfoportList=[];
            $scope.cyfodata.pol='';
        }
     });
    $scope.$watch('details.timePeriod', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.post('app/dashboard/getDescriptionCount',newValue).success(function(data) {
                $scope.descriptionCountList=data.csrDepartmentBeans; 
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        }else{          
            $scope.voyageList=[];
            $scope.cyfodata.voyage='';
            $scope.cyfoportList=[];
            $scope.cyfodata.pol='';
        }
     });
    $scope.pendingBl={};
    $scope.showTeus=function(pendingBl){
        $scope.pendingBl=pendingBl;
        ngDialog.open({
            template : 'findcontainer',
            scope : $scope
        });
    
    }
    $scope.$watch('cyfodata.voyage', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.post('app/transcontdetail/voyageport',newValue).success(function(data) {
                $scope.cyfoportList=data.commonUtilityBean; 
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
     
        }else{          
            $scope.cyfoportList=[];
            $scope.cyfodata.pol='';
            $scope.cyfodata.pod='';
        }
     });   
 $scope.clearData=function(obj){
        
        if(obj=='ROTATION'){
            $scope.cyfodata.rotation='';
            $('#rotation_id .selectivityId').click();
        }
        else if(obj=='VESSEL'){
            $scope.cyfodata.vessel='';
            $('#vessel_id .selectivityId').click();
        }
         else if(obj=='VOYAGE'){
            $scope.cyfodata.voyage='';
            $('#voyage_id .selectivityId').click();
        }
        
         else if(obj=='PENDINGPOD'){
             $scope.pending.pod='';
             $('#pendingpod_id .selectivityId').click();
         }else if(obj=='PENDINGPOL'){
             $scope.pending.pol='';
             $('#pendingpol_id .selectivityId').click();
         }else if(obj=='FIFOPOL'){
             $scope.fifodata.pol='';
             $('#fifopol_id .selectivityId').click();
         }else if(obj=='FIFOPOD'){
             $scope.fifodata.pod='';
             $('#fifopod_id .selectivityId').click();
         }

       
    }
 $scope.pendingCYFO=[]
 
  
    $scope.vesselallList=[];
    
    $scope.getDropdown=function(){
        var formCode = $('#form_code_id').val();
        $http.post('portCosting/vessel', formCode).success(function(data) {
            $scope.vesselallList = data.vesselList;
        });
    
       
    }
    $scope.getDropdown();
    $scope.barLabel=[];
   
     Chart.defaults.global.animationSteps = 50;
    Chart.defaults.global.animationEasing = "easeOutBounce";
    Chart.defaults.global.responsive = true;
    Chart.defaults.global.scaleFontSize = 14;
    Chart.defaults.global.scaleFontColor ="#1a1a1a";
    Chart.defaults.global.scaleFontFamily ="'Source Sans Pro','Helvetica Neue', 'Helvetica', 'Arial', 'sans-serif'";
    
    $scope.bookingLoad={
            yearId:''
    };
    
    $scope.getYearList = function(){
        var yearList = [];
        for(var i=0;i<5;i++){
            var currentYear = Number(moment().format("YYYY"));
            var obj = {id:(currentYear-i).toString(),text:(currentYear-i).toString()};
            yearList.push(obj);
        }
        console.log(yearList);
        return yearList;
    }
    
    $scope.yearList=$scope.getYearList();
    if($scope.companyCode =='C0001'){

        $("#pendingpol_id").multiselect({
            maxHeight: 200,   
            includeSelectAllOption: true,
            enableCaseInsensitiveFiltering: true,
            disableIfEmpty: true,
            onDropdownHide: function (event) {
                
            }
          });
        $("#multiselect-button").addClass("width_100 input-sm line-height-5");
        
        $("#pendingpod_id").multiselect({
            maxHeight: 200,   
            includeSelectAllOption: true,
            enableCaseInsensitiveFiltering: true,
            disableIfEmpty: true,
            onDropdownHide: function (event) {
                
            }
          });
        $("#multiselect-button").addClass("width_100 input-sm line-height-5");
        
        
        $("#cyfopendingpol_id").multiselect({
            maxHeight: 200,   
            includeSelectAllOption: true,
            enableCaseInsensitiveFiltering: true,
            disableIfEmpty: true,
            onDropdownHide: function (event) {
                
            }
          });
        $("#multiselect-button").addClass("width_100 input-sm line-height-5");
        
        $("#cyfopendingpod_id").multiselect({
            maxHeight: 200,   
            includeSelectAllOption: true,
            enableCaseInsensitiveFiltering: true,
            disableIfEmpty: true,
            onDropdownHide: function (event) {
                
            }
          });
        $("#multiselect-button").addClass("width_100 input-sm line-height-5");
        
        $("#cytkpendingpol_id").multiselect({
            maxHeight: 200,   
            includeSelectAllOption: true,
            enableCaseInsensitiveFiltering: true,
            disableIfEmpty: true,
            onDropdownHide: function (event) {
                
            }
          });
        $("#multiselect-button").addClass("width_100 input-sm line-height-5");
        
        $("#cytkpendingpod_id").multiselect({
            maxHeight: 200,   
            includeSelectAllOption: true,
            enableCaseInsensitiveFiltering: true,
            disableIfEmpty: true,
            onDropdownHide: function (event) {
                
            }
          });
        $("#multiselect-button").addClass("width_100 input-sm line-height-5");
        
        $("#cycypendingpol_id").multiselect({
            maxHeight: 200,   
            includeSelectAllOption: true,
            enableCaseInsensitiveFiltering: true,
            disableIfEmpty: true,
            onDropdownHide: function (event) {
                
            }
          });
        $("#multiselect-button").addClass("width_100 input-sm line-height-5");
        
        $("#cycypendingpod_id").multiselect({
            maxHeight: 200,   
            includeSelectAllOption: true,
            enableCaseInsensitiveFiltering: true,
            disableIfEmpty: true,
            onDropdownHide: function (event) {
                
            }
          });
        $("#multiselect-button").addClass("width_100 input-sm line-height-5");
        
    }
    $scope.bookingLoad.yearId =  $scope.yearList[0].id;
    $scope.pendingPort=[]; 
    $scope.multiselectList=[];
    $scope.dropDownList=function(){
        $http.post('app/dashboard/dropdownList').success(function(datas){
            if(datas.success){
                $scope.vesselList=datas.vesselNameList;
               // $scope.voyageList=datas.voyageNameList;
                $scope.rowCollectionSchedules = datas.csrDepartmentBeans;
                if($scope.vesselList.length > 0){
                $scope.vesselAlloc.vessel = $scope.vesselList[0].id;
                }
                $scope.vesselAlloc.yearId =  $scope.yearList[0].id;
                $scope.onFilter('');
            }
        }).error(function(datas){
            logger.logError("Error");
        });
        
        $http.get('app/Quotation/getPort').success(function(datas) {
            $scope.portList = datas.lQuotationBean;
            
            angular.forEach(datas.lQuotationBean, function(value, key) {
                $scope.multiselectList.push(value.id);
            });
            if($scope.companyCode =='C0001' || $scope.companyCode =='C0029'){

                $("#pendingpol_id").multiselect({
                    maxHeight: 200,   
                    includeSelectAllOption: true,
                    enableCaseInsensitiveFiltering: true,
                    disableIfEmpty: true,
                    onDropdownHide: function (event) {
                        
                    }
                  });
                $("#multiselect-button").addClass("width_100 input-sm line-height-5");
                
                $("#pendingpod_id").multiselect({
                    maxHeight: 200,   
                    includeSelectAllOption: true,
                    enableCaseInsensitiveFiltering: true,
                    disableIfEmpty: true,
                    onDropdownHide: function (event) {
                        
                    }
                  });
                $("#multiselect-button").addClass("width_100 input-sm line-height-5");
                
                
                $("#cyfopendingpol_id").multiselect({
                    maxHeight: 200,   
                    includeSelectAllOption: true,
                    enableCaseInsensitiveFiltering: true,
                    disableIfEmpty: true,
                    onDropdownHide: function (event) {
                        
                    }
                  });
                $("#multiselect-button").addClass("width_100 input-sm line-height-5");
                
                $("#cyfopendingpod_id").multiselect({
                    maxHeight: 200,   
                    includeSelectAllOption: true,
                    enableCaseInsensitiveFiltering: true,
                    disableIfEmpty: true,
                    onDropdownHide: function (event) {
                        
                    }
                  });
                $("#multiselect-button").addClass("width_100 input-sm line-height-5");
                
                
              
            $timeout(function() {
                $('#pendingpol_id').multiselect('deselectAll', false);
                $('#pendingpol_id').multiselect('updateButtonText');
                $("#pendingpol_id").multiselect('rebuild');
            
            }, 2, false);
            
            $timeout(function() {
                $('#pendingpod_id').multiselect('deselectAll', false);
                $('#pendingpod_id').multiselect('updateButtonText');
                $("#pendingpod_id").multiselect('rebuild');
            
            }, 2, false);
            
            $timeout(function() {
                $('#cyfopendingpol_id').multiselect('deselectAll', false);
                $('#cyfopendingpol_id').multiselect('updateButtonText');
                $("#cyfopendingpol_id").multiselect('rebuild');
            
            }, 2, false);
            
            $timeout(function() {
                $('#cyfopendingpod_id').multiselect('deselectAll', false);
                $('#cyfopendingpod_id').multiselect('updateButtonText');
                $("#cyfopendingpod_id").multiselect('rebuild');
            
            }, 2, false);
            
            $timeout(function() {
                $('#cytkpendingpol_id').multiselect('deselectAll', false);
                $('#cytkpendingpol_id').multiselect('updateButtonText');
                $("#cytkpendingpol_id").multiselect('rebuild');
            
            }, 2, false);
            
            $timeout(function() {
                $('#cytkpendingpod_id').multiselect('deselectAll', false);
                $('#cytkpendingpod_id').multiselect('updateButtonText');
                $("#cytkpendingpod_id").multiselect('rebuild');
            
            }, 2, false);
            
            $timeout(function() {
                $('#cycypendingpol_id').multiselect('deselectAll', false);
                $('#cycypendingpol_id').multiselect('updateButtonText');
                $("#cycypendingpol_id").multiselect('rebuild');
            
            }, 2, false);
            
            $timeout(function() {
                $('#cycypendingpod_id').multiselect('deselectAll', false);
                $('#cycypendingpod_id').multiselect('updateButtonText');
                $("#cycypendingpod_id").multiselect('rebuild');
            
            }, 2, false);
            
            $scope.pendingpol='';
            $scope.pendingpod='';
            $scope.pendingPort('pendingpol','pendingpod');
            $scope.pendingCyfoPort('cyfopendingpol','cyfopendingpod');
            if ($scope.canViewWidget('CSR_PORT_PENDING_ALLOCATION')) {
                $scope.pendingCytkPort('cyfopendingpol','cyfopendingpod');
            }
            $scope.pendingCycyPort('cycypendingpol','cycypendingpod');
            $scope.pendingTblapproval();
            }
    
        }).error(function(data) {

        });
      
    };
    $scope.portList=[];
    $scope.pending={
            pol:'',
            pod:''
    }
    $scope.pendingPortList=[];
    $scope.pendingPort=function(pendingpol,pendingpod){
        $scope.pending.pol ='';
        $scope.pending.pod ='';
        $scope[pendingpol]= $('#pendingpol_id').val();
        $scope[pendingpod]=  $('#pendingpod_id').val();
        if($scope[pendingpol]!=undefined && $scope[pendingpol]!=''){
            $scope.pending.pol =$scope[pendingpol].toString().replace('string:','').split(",string:").join("','");
         }
        if($scope[pendingpod]!=undefined && $scope[pendingpod]!=''){
            $scope.pending.pod =$scope[pendingpod].toString().replace('string:','').split(",string:").join("','");
         }
        $http.post('app/dashboard/getPendingPorts?pol='+$scope.pending.pol+"&pod="+$scope.pending.pod).success(function(datas){
            if(datas.success){
                $scope.pendingPortList =datas.csrDepartmentBeans;
            }
        }).error(function(datas){
            logger.logError("Error");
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
    
    $scope.pendingPortExport=function(pendingpol,pendingpod){
        $scope.pending.pol ='';
        $scope.pending.pod ='';
        $scope[pendingpol]= $('#pendingpol_id').val();
        $scope[pendingpod]=  $('#pendingpod_id').val();
        if($scope[pendingpol]!=undefined && $scope[pendingpol]!=''){
            $scope.pending.pol =$scope[pendingpol].toString().replace('string:','').split(",string:").join("','");
         }
        if($scope[pendingpod]!=undefined && $scope[pendingpod]!=''){
            $scope.pending.pod =$scope[pendingpod].toString().replace('string:','').split(",string:").join("','");
         }
        $http.post('app/dashboard/pendingListExcel?pol='+$scope.pending.pol+"&pod="+$scope.pending.pod).success(function(datas){
            if(datas.success){
                $("#tsPendingExport").bind('click', function() {
                });
                $('#tsPendingExport').simulateClick('click');
                logger.logSuccess("Exported successfully!");
            }
        }).error(function(datas){
            logger.logError("Error");
        });
        
      
    }
    $scope.cyfopending={
            pol:'',
            pod:''
    }
    $scope.cytkpending={
            pol:'',
            pod:''
    }
    
    $scope.cycypending={
            pol:'',
            pod:''
    }
    $scope.pendingCyfoPortList=[];
    $scope.pendingCytkPortList=[];
    $scope.pendingCycyPortList=[];
    $scope.pendingCyfoPort=function(cyfopendingpol,cyfopendingpod){
        $scope.cyfopending.pod ='';
        $scope.cyfopending.pol ='';
        $scope[cyfopendingpol]= $('#cyfopendingpol_id').val();
        $scope[cyfopendingpod]=  $('#cyfopendingpod_id').val();
        if($scope[cyfopendingpol]!=undefined && $scope[cyfopendingpol]!=''){
            $scope.cyfopending.pol =$scope[cyfopendingpol].toString().replace('string:','').split(",string:").join("','");
         }
        if($scope[cyfopendingpod]!=undefined && $scope[cyfopendingpod]!=''){
            $scope.cyfopending.pod =$scope.cyfopendingpod.toString().replace('string:','').split(",string:").join("','");
         }
        $http.post('app/dashboard/getPendingCyfoPorts?pol='+$scope.cyfopending.pol+"&pod="+$scope.cyfopending.pod).success(function(datas){
            if(datas.success){
                $scope.pendingCyfoPortList =datas.csrDepartmentBeans;
            }
        }).error(function(datas){
            logger.logError("Error");
        });
        
      
    }
    
    $scope.pendingCytkPort=function(cytkpendingpol,cytkpendingpod){
        $scope.cytkpending.pod ='';
        $scope.cytkpending.pol ='';
        $scope[cytkpendingpol]= $('#cytkpendingpol_id').val();
        $scope[cytkpendingpod]=  $('#cytkpendingpod_id').val();
        if($scope[cytkpendingpol]!=undefined && $scope[cytkpendingpol]!=''){
            $scope.cytkpending.pol =$scope[cytkpendingpol].toString().replace('string:','').split(",string:").join("','");
         }
        if($scope[cytkpendingpod]!=undefined && $scope[cytkpendingpod]!=''){
            $scope.cytkpending.pod =$scope.cytkpendingpod.toString().replace('string:','').split(",string:").join("','");
         }
        $http.post('app/dashboard/getPendingCytkPorts?pol='+$scope.cytkpending.pol+"&pod="+$scope.cytkpending.pod).success(function(datas){
            if(datas.success){
                $scope.pendingCytkPortList =datas.csrDepartmentBeans;
            }
        }).error(function(datas){
            logger.logError("Error");
        });
    }
    
    $scope.pendingCycyPort=function(cycypendingpol,cycypendingpod){
        $scope.cycypending.pod ='';
        $scope.cycypending.pol ='';
        $scope[cycypendingpol]= $('#cycypendingpol_id').val();
        $scope[cycypendingpod]=  $('#cycypendingpod_id').val();
        if($scope[cycypendingpol]!=undefined && $scope[cycypendingpol]!=''){
            $scope.cycypending.pol =$scope[cycypendingpol].toString().replace('string:','').split(",string:").join("','");
         }
        if($scope[cycypendingpod]!=undefined && $scope[cycypendingpod]!=''){
            $scope.cycypending.pod =$scope.cycypendingpod.toString().replace('string:','').split(",string:").join("','");
         }
        $http.post('app/dashboard/getPendingCycyPorts?pol='+$scope.cycypending.pol+"&pod="+$scope.cycypending.pod).success(function(datas){
            if(datas.success){
                $scope.pendingCycyPortList =datas.csrDepartmentBeans;
            }
        }).error(function(datas){
            logger.logError("Error");
        });
    }
    
    $scope.pendingTblapprovalList=[];
    $scope.pendingTblapproval=function(cyfopendingpol,cyfopendingpod){     
        $http.post('app/dashboard/getTBLPendingTDR').success(function(datas){
            if(datas.success){
                $scope.pendingTblapprovalList =datas.transModifyBean;    
                }
        }).error(function(datas){
            logger.logError("Error");
        });
        
      
    }
    $scope.dropDownList();
    
    
    $scope.voyageList = function() {
        $http.post('app/dashboard/getVoyageList').success(function(datas){
            if(datas.success){
                $scope.rowCollection =datas.csrDepartmentBeans;
            }
        }).error(function(datas){
            logger.logError("Error");
        });
          
    };
   $scope.voyageList();
  
        $scope.$watch('bookingLoad.yearId',function(newValue,oldValue){
            if(newValue!=''&&newValue!=null){
                $http.get('app/dashboard/getBooking?year='+newValue).success(function(datas){
                    console.log(datas);
                    if(datas.success){
                        $scope.labelName=datas.chartBean.chartLabel;
                        $scope.booking=datas.chartBean.chartMeasures;
                        $scope.loading=datas.chartBean.secChartMeasures;
                       $scope.createLineChat();
                    }
                }).error(function(datas){
                    logger.logError("Error");
                }); 
            }
        });
    $scope.$watch('vesselAlloc.yearId',function(newValue){
        if(newValue!=undefined){
            $http.get('app/dashboard/getVesselBooking?year='+newValue).success(function(datas){
                console.log(datas);
                if(datas.success){
                    $scope.vesselList=datas.vesselNameList;
                    if($scope.vesselList.length > 0){
                        $scope.vesselAlloc.vessel = $scope.vesselList[0].id;
                        }
                        $scope.onFilter($scope.vesselAlloc);
                }
            }).error(function(datas){
                logger.logError("Error");
            }) ;
        }
    });
 
    $scope.bkcrdtNtAppr = function(){
        $http.post('app/dashboard/getBookingCreatedTdrNotAppr').success(function(dataee){
            if(dataee.success){           
                $scope.bookTdrNotApprList= dataee.bookingRequestList;   
            }        
        }).error(function(dataee){
            logger.logError("Error");
        });
    }
    $scope.bkcrdtNtAppr();
    
    $scope.removeBookingCreatedTdrNotAppr = function(obj){
        if(obj.remarks!=''&& obj.remarks!=undefined){
            $http.post('app/dashboard/saveBookingCreatedTdrNotAppr',obj).success(function(dataee){
                if(dataee.success){           
                    logger.logSuccess('Allowed for close');
                    $scope.bkcrdtNtAppr();
                }        
            }).error(function(dataee){
                logger.logError("Error");
            });
        }else{
            logger.logError("Please select!");    
        }
    }
    
$scope.isIntialized = false;
    $scope.onFilter=function(vesselAlloc){
        var voyage= $scope.vesselAlloc.yearId;
        var vessel= $scope.vesselAlloc.vessel;
        var url='app/dashboard/getVesselAllocation?vesselId='+vessel+'&year='+voyage;
        $http.get(url).success(function(datas){
            console.log(datas);
            if(datas.success){
             var result= datas.chartBean;
             $scope.barLabel=result.chartLabel;
             $scope.barData=result.chartMeasures;
             $scope.createBarChart();
            }
        }).error(function(datas){
            logger.logError("Error");
        });
    };
          $scope.lineIntialized=false;
        var lineChart;
    $scope.createLineChat=function(){
    if(! $scope.lineIntialized){
        $scope.lineIntialized=true;
        
        var data = {
                labels:$scope.labelName,
                datasets: [
                    {
                        label: "Booking",
                        //fillColor:gradient,
                        fillColor: "rgba(79,127,163,0.12)",
                        strokeColor: "#4f7fa3",
                        pointColor: "#4f7fa3",
                        pointHighlightStroke: "rgba(220,220,220,1)",
                        data: $scope.booking
                    },
                    {
                        label: "Loading",
                        fillColor: "rgba(255,255,255,0.2)",
                        strokeColor: "rgba(122,158,140,1)",
                        pointColor: "rgba(122,158,140,1)",
                        pointHighlightStroke: "rgba(151,187,205,1)",
                        data: $scope.loading
                    }
                ]
            };
        var surveryInProgressBar2=document.getElementById("surveryInProgressBar2").getContext("2d");
        lineChart=new Chart(surveryInProgressBar2).Line(data,{
            pointDotRadius: 3,
        }); 
    }else{
        lineChart.destroy();
        $scope.lineIntialized = false;
        $scope.createLineChat();
    } 
    
    };
        var barChart;
        $scope.createBarChart = function(){
           
            if(!$scope.isIntialized){
                $scope.isIntialized = true;
                var surveryInProgressBar=document.getElementById("surveryInProgressBar").getContext("2d");
                var gradient = surveryInProgressBar.createLinearGradient(0, 0, 0, 400);
                gradient.addColorStop(0, 'rgba(79,127,163,0.90)');   
                gradient.addColorStop(1, 'rgba(79,127,163,0.50)');
                var surveryInProgressBarData = {
                    labels: $scope.barLabel,
                    datasets: [
                        {
                            label: "Completed",
                            fillColor:gradient,
                            strokeColor: "#3f6a8a",
                            highlightStroke: "rgba(79,127,163,1)",
                            data: $scope.barData
                        }
                    ]
                };
                var surveryInProgressBar=document.getElementById("surveryInProgressBar").getContext("2d");
                barChart= new Chart(surveryInProgressBar).Bar(surveryInProgressBarData,{
                pointDotRadius: 10,
            });
          }else{
              barChart.destroy();
              $scope.isIntialized = false;
              $scope.createBarChart();
          } 
        };
    
});
app.controller('OperationCtrl',  function($scope,toaster, $rootScope, $http, $location, logger, utilsService, $state,
        sharedProperties, $window , validationService) {
    $scope.operationObj={
            voyageId:''
    };
    
    
    $scope.approvedLoadingWithVarianceList = function() {
        $scope.approvedLoadingList=[];
        $http.post('app/dashboard/approvedLoadingWithVarianceList',$scope.operationObj.voyageId).success(function(datas){
            if(datas.success){
                console.log(datas)
                $scope.approvedLoadingList=datas.approvedLoadingWithVarianceList;
            }
        }).error(function(datas){
            logger.logError("Error");
        });
        
    };
    
    $scope.$watch('operationObj.voyageId',function(newValue,oldValue){
        if(newValue!='' && newValue!=null){
            $scope.approvedLoadingWithVarianceList();
        }
    });
    
    $scope.OperationList = function() {
        $http.post('app/dashboard/getOperationList').success(function(datas){
            if(datas.success){
                $scope.rowCollectionFls =datas.flsPendingList;
                $scope.rowCollectionUnlocked = datas.unlockedPendingList;
                $scope.approvedVoyageList=datas.approvedVoyageList;
                if( $scope.approvedVoyageList.length >0)
                    $scope.operationObj.voyageId=$scope.approvedVoyageList[0].id;

                if(datas.count==1){

                    $location.path('/userupdatepwd');
                    localStorage.setItem('getLoginDateDiff',0);
                }else{
                        if(datas.logCount>31)
                            {
                            $location.path('/userupdatepwd');
                            localStorage.setItem('getLoginDateDiff',datas.logCount);
                            }

                }
            }
        }).error(function(datas){
            logger.logError("Error");
        });

    };
   
    $scope.OperationList();
    
       
    
});

app.controller('CHApprovalCtrl',  function($scope,toaster, $rootScope, $http, $location, logger, utilsService, $state,
        sharedProperties, $window , validationService) {
  
    
    $scope.purchaseInvoiceDataDB = {
            puchaseInvoiceNo :'',
            puchaseInvoiceDate :'',
            supplier :'',
            partyInvoiceNo :'',
            partyInvoiceDate :'',
            purchaseNo :'',
            dueDate :'',
            currency :'',
            exgRate :'',
            amountLocal :'',
            amountUSD :'',
            company :'',
            description :'',
            type:'',
         
           charterHire:'',
           charterName:'',
           vesselName:'',
           statemnetCode:'',
            purInvDetail : [],
            detailArr:[],
            edit : false
         };
    
    $scope.getPurchaseInvoiceListCHApproval = function() {
        console.log("call list")
         $http.post('app/dashboard/DashBoardListCh').success(function(data) {
             console.log("data")
             console.log(data)
            if (data.success == true && !utilsService.isUndefinedOrNull(data.objPuInvHdrLstBean)) {
                
                console.log("hello")
                console.log(data.objPuInvHdrLstBean)
                 $scope.rowCollectionCHApproval =data.objPuInvHdrLstBean;
             }
         }).error(function(data) {
            // logger.logError("Error Please Try Again");
         });
     };

     $scope.getPurchaseInvoiceListCHApproval();
    $scope.approvedLoadingWithVarianceList = function() {
        $scope.approvedLoadingList=[];
        $http.post('app/dashboard/approvedLoadingWithVarianceList',$scope.operationObj.voyageId).success(function(datas){
            if(datas.success){
                console.log(datas)
                $scope.approvedLoadingList=datas.approvedLoadingWithVarianceList;
            }
        }).error(function(datas){
            logger.logError("Error");
        });
        
    };
  
 
    
});

app.controller('actualvoyageCtrl',  function($scope,toaster, $rootScope, $http, $location, logger, utilsService, $state,
        sharedProperties, $window , validationService) {
    
    $scope.weekList = [ {
        id : '01',
        text : '01'
    }, {
        id : '02',
        text : '02'
    }, {
        id : '03',
        text : '03'
    }, {
        id : '04',
        text : '04'
    } , {
        id : '05',
        text : '05'
    }, {
        id : '06',
        text : '06'
    }, {
        id : '07',
        text : '07'
    }, {
        id : '08',
        text : '08'
    }, {
        id : '09',
        text : '09'
    }, {
        id : '10',
        text : '10'
    }, {
        id : '11',
        text : '11'
    }, {
        id : '12',
        text : '12'
    }, {
        id : '13',
        text : '13'
    }, {
        id : '14',
        text : '14'
    } , {
        id : '15',
        text : '15'
    }, {
        id : '16',
        text : '16'
    }, {
        id : '17',
        text : '17'
    }, {
        id : '18',
        text : '18'
    }, {
        id : '19',
        text : '19'
    }, {
        id : '20',
        text : '20'
    },{
        id : '21',
        text : '21'
    }, {
        id : '22',
        text : '22'
    }, {
        id : '23',
        text : '23'
    }, {
        id : '24',
        text : '24'
    } , {
        id : '25',
        text : '25'
    }, {
        id : '26',
        text : '26'
    }, {
        id : '27',
        text : '27'
    }, {
        id : '28',
        text : '28'
    }, {
        id : '29',
        text : '29'
    }, {
        id : '30',
        text : '30'
    },{
        id : '31',
        text : '31'
    }, {
        id : '32',
        text : '32'
    }, {
        id : '33',
        text : '33'
    }, {
        id : '34',
        text : '34'
    } , {
        id : '35',
        text : '35'
    }, {
        id : '36',
        text : '36'
    }, {
        id : '37',
        text : '37'
    }, {
        id : '38',
        text : '38'
    }, {
        id : '39',
        text : '39'
    }, {
        id : '40',
        text : '40'
    },{
        id : '41',
        text : '41'
    }, {
        id : '42',
        text : '42'
    }, {
        id : '43',
        text : '43'
    }, {
        id : '44',
        text : '44'
    } , {
        id : '45',
        text : '45'
    }, {
        id : '46',
        text : '46'
    }, {
        id : '47',
        text : '47'
    }, {
        id : '48',
        text : '48'
    }, {
        id : '49',
        text : '49'
    }, {
        id : '50',
        text : '50'
    }, {
        id : '51',
        text : '51'
    }, {
        id : '52',
        text : '52'
    }];
    
  //Get Year
    $scope.getYearList = function(){
        var yearList = [];
        for(var i=0;i<5;i++){
            var currentYear = Number(moment().format("YYYY"));
            var obj = {id:(currentYear-i).toString(),text:(currentYear-i).toString()};
            yearList.push(obj);
        }
        console.log(yearList);
        return yearList;
    }
    
    $scope.yearList=$scope.getYearList();
    $scope.typeList=[{
        id      :'A',
        text    : 'All'
    },{
        id      :'P',
        text    : 'Pending'
    },{
        id      :'D',
        text    : 'Completed'
    }]
    $scope.manageractualvoyage = {
            listType : 'P',
    }
    $scope.showmanageractualvoyage = function(manageractualvoyage){
        $scope.weekvalue  = manageractualvoyage.weekName;
        $scope.yearvalue  = manageractualvoyage.yearName;
        var url='voyage/actualVoyage/getActualVoyageDashBoardparam?year='+$scope.yearvalue+'&week='+$scope.weekvalue+'&type='+$scope.manageractualvoyage.listType;
        $http.post(url).success(function(datas){
            
            console.log(datas);
            $scope.rowvoyagecomDetails= datas.getActualVoyagecopyList; 
                       
               
        }).error(function(datas){
        logger.logError("Error");
    });
    }
    
    $scope.voyageDetail = {
            activityType   : '',      
            actualEndDate  :'',
            actualStartDate : '',
            completionDate:'',
            completionStatus:'',
            createdBy :'',
            sectorName :'',
            thirdpartyName :'',
            vesselCode :'',
            vesselName :'',
            vesselOptr :'',
            voyageId :'',
           
    };
    
   
    $http.post('voyage/actualVoyage/getActualVoyagecopyList').success(function(datas){
               
            console.log(datas);
            $scope.rowvoyageDetails= datas.getActualVoyagecopyList; 
                       
               
        }).error(function(datas){
        logger.logError("Error");
    });
    
    var url='voyage/actualVoyage/getActualVoyageDashBoardparam?year=&week=&type=P';
    $http.post(url).success(function(datas){
        
        console.log(datas);
        $scope.rowvoyagecomDetails= datas.getActualVoyagecopyList; 
                   
           
    }).error(function(datas){
    logger.logError("Error");
//    $http.post('voyage/actualVoyage/getActualVoyageDashBoard').success(function(datas){
//        
//        console.log(datas);
//        $scope.rowvoyagecomDetails= datas.getActualVoyagecopyList; 
//                   
//           
//    }).error(function(datas){
//    logger.logError("Error");
    });

    $scope.save = function(voyageDetail){
        $scope.voyageDetail =  voyageDetail;
        $http.post('voyage/actualVoyage/saveassignVoyage', $scope.voyageDetail).success(function(datas){           
           if(datas.success){
               logger.logSuccess("Assigned Successfully!");
               $state.reload();
           }else{
               logger.logError("Error in Assigned");
               $state.reload();
           }       
        }).error(function(datas){
        logger.logError("Error");
    });
    }
    
    $scope.saveMultiple = function(voyageDetail){
        $scope.voyageDetail =  voyageDetail;
        var isselected = false;
        for (var ii=0;ii<voyageDetail.length;ii++){
            if(voyageDetail[ii].select==true){
                isselected = true;
                break;
            }
        }
        if(isselected){
            $http.post('voyage/actualVoyage/saveassignVoyageMultiple', $scope.voyageDetail).success(function(datas){           
                if(datas.success){
                    logger.logSuccess("Assigned Successfully!");
                    $state.reload();
                }else{
                    logger.logError("Error in Assigned");
                    $state.reload();
                }       
             }).error(function(datas){
                 logger.logError("Error");
             });
        }else{
            logger.logError("Please select!");
        }
    }
    
});

app.controller('claimsUnbudgetedCtrl',  function($scope,toaster, $rootScope, $http, $location, logger, utilsService, $state,
        sharedProperties, $window , validationService) {
    
  
    //Get Year
    $scope.getYearList = function(){
        var yearList = [];
        for(var i=0;i<5;i++){
            var currentYear = Number(moment().format("YYYY"));
            var obj = {id:(currentYear-i).toString(),text:(currentYear-i).toString()};
            yearList.push(obj);
        }
        console.log(yearList);
        return yearList;
    }
    
    $scope.yearList=$scope.getYearList();
    
  /*  $scope.showmanageractualvoyage = function(manageractualvoyage){
        $scope.weekvalue  = manageractualvoyage.weekName;
        $scope.yearvalue  = manageractualvoyage.yearName;
        var url='voyage/actualVoyage/getActualVoyageDashBoardparam?year='+$scope.yearvalue+'&week='+$scope.weekvalue;
        $http.post(url).success(function(datas){
            
            console.log(datas);
            $scope.rowvoyagecomDetails= datas.getActualVoyagecopyList; 
                       
               
        }).error(function(datas){
        logger.logError("Error");
    });
    }*/
    
   /* $scope.voyageDetail = {
            activityType   : '',      
            actualEndDate  :'',
            actualStartDate : '',
            completionDate:'',
            completionStatus:'',
            createdBy :'',
            sectorName :'',
            thirdpartyName :'',
            vesselCode :'',
            vesselName :'',
            vesselOptr :'',
            voyageId :'',
           
    };*/
    $scope.approveclaim = function(agentCorrectionId) {
        $state.go('app.finance.transaction.disbursementaccounting.agentCorrectionApproveClaim', {
            agentCorrectionId : agentCorrectionId,
        });
    };
    $scope.claimEmp = "";
    $scope.isAgent = true;
    $http.get('app/dashboard/getlist').success(function(data) {
        if (data != null) {

            $scope.rowCollection = data.soaCustomerList;
            $scope.useremail = data.userId;
            $scope.userId = data.empId;
            if(data.soaCustomerList.length > 0){
                $scope.claimEmp = data.soaCustomerList[0].claimEmplist;
                }
            
            console.log($scope.rowCollection);
            console.log($scope.useremail);
            if (data.userAgent == 'True') {
                $scope.isAgent = false;
                angular.forEach($scope.rowCollection, function(value, key) {
                    if (value.level1Approval == 'Level One Approved') {
                        value.level1Approval = 'Pending'
                    }
                });

            }
            angular.forEach($scope.rowCollection, function(value, key) {

                if (value.status == 'Pending') {

                    if (value.level2Approval == 'Pending') {

                        if (value.level1Approval == 'Pending') {

                            value.status = value.status

                        } else {

                            value.status = value.level1Approval
                        }

                    } else {

                        $http.get('app/agent/getApproverName?agentCorrectionId=' + value.agentCorrectionId).success(function(data) {

                            // value.status = value.level2Approval + " by " +
                            // data.approverName
                            value.status = value.level2Approval

                        });

                    }

                } else {

                    // value.status = value.status;

                    $http.get('app/agent/getApproverName?agentCorrectionId=' + value.agentCorrectionId).success(function(data) {

                        // value.status = value.status + " by " +
                        // data.approverName
                        value.status = value.status

                    });

                }
                if (value.mdaNo != null && value.mdaNo != "") {

                    $scope.claim.isMdaNo = 'True'

                }

            });

        }

    });
    
   /* $http.post('voyage/actualVoyage/getActualVoyageDashBoard').success(function(datas){
        
        console.log(datas);
        $scope.rowvoyagecomDetails= datas.getActualVoyagecopyList; 
                   
           
    }).error(function(datas){
    logger.logError("Error");
});

    $scope.save = function(voyageDetail){
        $scope.voyageDetail =  voyageDetail;
        $http.post('voyage/actualVoyage/saveassignVoyage', $scope.voyageDetail).success(function(datas){           
           if(datas.success){
               logger.logSuccess("Assigned Successfully!");
               $state.reload();
           }else{
               logger.logError("Error in Assigned");
               $state.reload();
           }       
        }).error(function(datas){
        logger.logError("Error");
    });
    }*/
    
});

app.controller('OperationManagerCtrl',  function($scope,toaster, $rootScope, $http, $location, logger, utilsService, $state,
        sharedProperties, $window , validationService) {
    
    $scope.voyageList = [];
    $scope.vesselUtil = {
            vesselCode:'', 
            voyage:''
    };
    
    
    
    $scope.OperationList = function() {
        $http.post('app/dashboard/getOperationManagerList').success(function(datas){
            if(datas.success){
                        $scope.arrrivalList =datas.arrrivalList;
                        $scope.invoiceDelays = datas.invoiceDelays;
                        $scope.bunkerPendingList = datas.bunkerPendingList;
                        $scope.vesselList = datas.vesselList;
                        // first vessel on the list; 'LGU' used to be hard-coded here and is not a Marsa vessel
                        $scope.vesselUtil.vesselCode = ($scope.vesselList && $scope.vesselList.length > 0)
                                ? $scope.vesselList[0].id : '';
                        
                        if(datas.count==1){
                            
                            $location.path('/userupdatepwd');
                            localStorage.setItem('getLoginDateDiff',0);
                        }else{
                                if(datas.logCount>31)
                                    {
                                    $location.path('/userupdatepwd');
                                    localStorage.setItem('getLoginDateDiff',datas.logCount);
                                    }
                                
                        }                        
            }
        }).error(function(datas){
            logger.logError("Error");
       });
          
    };
    
    $scope.$watch('vesselUtil.vesselCode',function(newValue,oldValue){
        if(newValue!='' && newValue!=null){
            $http.get('app/commonUtility/voyageList?vesselCode='+newValue).success(function(datas){
                console.log(datas);
                // this endpoint returns a plain array, so there is no .success to test; take the newest voyage
                 $scope.voyageList = angular.isArray(datas) ? datas : (datas.voyageList || []);
                 if ($scope.voyageList.length > 0) {
                     $scope.vesselUtil.voyage = $scope.voyageList[$scope.voyageList.length - 1].id;
                     $scope.onFilter($scope.vesselUtil);
                 }
            }).error(function(datas){
                logger.logError("Error");
            }); 
        }
    });
    
    $scope.onFilter=function(vesselAlloc){
        var voyage= vesselAlloc.voyage;
        var url='app/dashboard/getVesselUtilReport?voyageId='+voyage;
        $http.get(url).success(function(datas){
            console.log(datas);
            if(datas.success){
                var chartValues = datas.chartBean;
             var result= datas.utilizationReport;
             $scope.barLabel=chartValues.chartLabel;
             $scope.barData=chartValues.chartMeasures;
             $scope.barDataTon=chartValues.tonChartMeasures;
             $scope.createBarChart();
             console.log(result);
            }
        }).error(function(datas){
            logger.logError("Error");
        });
    };
    
    var barChart;
    $scope.createBarChart = function(){
        if(!$scope.isIntialized){
            $scope.isIntialized = true;
            var surveryInProgressBar=document.getElementById("opsMgrVesselUtilChart").getContext("2d");
            var gradient = surveryInProgressBar.createLinearGradient(0, 0, 0, 400);
            gradient.addColorStop(0, 'rgba(79,127,163,0.90)');   
            gradient.addColorStop(1, 'rgba(79,127,163,0.50)');
            var surveryInProgressBarData = {
                labels: $scope.barLabel,
                datasets: [
                    {
                        label: "% of TEU capacity",
                        fillColor:gradient,
                        strokeColor: "#3f6a8a",
                        highlightStroke: "rgba(79,127,163,1)",
                        data: $scope.barData
                    },
                    {
                        label: "% of deadweight",
                        fillColor: "rgba(122,158,140,0.80)",
                        strokeColor: "#5f8574",
                        highlightStroke: "rgba(122,158,140,1)",
                        data: $scope.barDataTon
                    }
                ]
            };
            var surveryInProgressBar=document.getElementById("opsMgrVesselUtilChart").getContext("2d");
            barChart= new Chart(surveryInProgressBar).Bar(surveryInProgressBarData,{
            pointDotRadius: 10,
        });
      }else{
          barChart.destroy();
          $scope.isIntialized = false;
          $scope.createBarChart();
      } 
    };
    
   $scope.OperationList();
   
});

app.controller('OperationExecutiveCtrl',  function($scope,toaster, $rootScope, $http, $location, logger, utilsService, $state,
        sharedProperties, $window , validationService) {
    
    $scope.voyageList = [];
    $scope.vesselUtil = {
            vesselCode:'', 
            yearId:''
    };
    
        
    $scope.OperationList = function() {
        $http.post('app/dashboard/getOperationExecutiveList').success(function(datas){
            if(datas.success){
                        // an empty dataset must not stop the charts after it from drawing
                        var emptyChart = { chartLabel: [], chartMeasures: [] };
                        $scope.unLockedCount = datas.unLockedCount || emptyChart;
                        $scope.correctionAdviseCount = datas.correctionAdviseCount || emptyChart;
                        $scope.flsApprovalDelays = datas.flsApprovalDelays || emptyChart;
                        $scope.vesselList = datas.vesselList;
                        if($scope.vesselList.length > 0){
                            $scope.vesselUtil.vesselCode = $scope.vesselList[0].id;
                            }
                            $scope.vesselUtil.yearId =  $scope.yearList[0].id;
                            $scope.onFilter('');
                        $scope.correctionAdviseLineChat();
                        $scope.unLockedLineChat();
                        $scope.flsLineChat();
                        
                        if(datas.count==1){
                            
                            $location.path('/userupdatepwd');
                            localStorage.setItem('getLoginDateDiff',0);
                        }else{
                                if(datas.logCount>31)
                                    {
                                    $location.path('/userupdatepwd');
                                    localStorage.setItem('getLoginDateDiff',datas.logCount);
                                    }
                                
                        }
            }
        }).error(function(datas){
            logger.logError("Error");
       });
          
    };
    
    $scope.isIntialized = false;
    $scope.onFilter=function(vesselAlloc){
        var voyage= $scope.vesselUtil.yearId;
        var vessel= $scope.vesselUtil.vesselCode;
        var url='app/dashboard/getVesselDelay?vesselId='+vessel+'&year='+voyage;
        $http.get(url).success(function(datas){
            console.log(datas);
            if(datas.success){
             var result= datas.unLockedCount;
             $scope.barLabel=result.chartLabel;
             $scope.barData=result.chartMeasures;
             $scope.createBarChart();
            }
        }).error(function(datas){
            logger.logError("Error");
        });
    };
    
    var barChart;
    $scope.createBarChart = function(){
       
        if(!$scope.isIntialized){
            $scope.isIntialized = true;
            var surveryInProgressBar=document.getElementById("surveryInProgressBar4").getContext("2d");
            var gradient = surveryInProgressBar.createLinearGradient(0, 0, 0, 400);
            gradient.addColorStop(0, 'rgba(79,127,163,0.90)');   
            gradient.addColorStop(1, 'rgba(79,127,163,0.50)');
            var surveryInProgressBarData = {
                labels: $scope.barLabel,
                datasets: [
                    {
                        label: "Punctual %",
                        fillColor:gradient,
                        strokeColor: "#3f6a8a",
                        highlightStroke: "rgba(79,127,163,1)",
                        data: $scope.barData
                    }
                ]
            };
            var surveryInProgressBar=document.getElementById("surveryInProgressBar4").getContext("2d");
            barChart= new Chart(surveryInProgressBar).Bar(surveryInProgressBarData,{
            pointDotRadius: 10,
        });
      }else{
          barChart.destroy();
          $scope.isIntialized = false;
          $scope.createBarChart();
      } 
    };
    
    $scope.getYearList = function(){
        var yearList = [];
        for(var i=0;i<5;i++){
            var currentYear = Number(moment().format("YYYY"));
            var obj = {id:(currentYear-i).toString(),text:(currentYear-i).toString()};
            yearList.push(obj);
        }
        console.log(yearList);
        return yearList;
    }
    
    $scope.yearList=$scope.getYearList();
    
    $scope.lineIntialized=false;
    var lineChart;
    $scope.unLockedLineChat=function(){
        if(! $scope.lineIntialized){
            $scope.lineIntialized=true;
            
            var data = {
                    labels:$scope.unLockedCount.chartLabel,
                    datasets: [
                               {
                                   label: "Unlocked count",
                                   //fillColor:gradient,
                                   fillColor: "rgba(79,127,163,0.12)",
                                   strokeColor: "#4f7fa3",
                                   pointColor: "#4f7fa3",
                                   pointHighlightStroke: "rgba(220,220,220,1)",
                                   data: $scope.unLockedCount.chartMeasures
                               }
                               ]
            };
            var surveryInProgressBar2=document.getElementById("opsExecUnlockedChart").getContext("2d");
            lineChart=new Chart(surveryInProgressBar2).Line(data,{
                pointDotRadius: 3,
            }); 
        }else{
            lineChart.destroy();
            $scope.lineIntialized = false;
            $scope.unLockedLineChat();
        } 
        
    };
    
    $scope.flslineIntialized=false;
    var flslineChart;
    $scope.flsLineChat=function(){
        if(! $scope.flslineIntialized){
            $scope.flslineIntialized=true;
            
            var data = {
                    labels:$scope.flsApprovalDelays.chartLabel,
                    datasets: [
                               {
                                   label: "fls count",
                                   //fillColor:gradient,
                                   fillColor: "rgba(79,127,163,0.12)",
                                   strokeColor: "#4f7fa3",
                                   pointColor: "#4f7fa3",
                                   pointHighlightStroke: "rgba(220,220,220,1)",
                                   data: $scope.flsApprovalDelays.chartMeasures
                               }
                               ]
            };
            var surveryInProgressBar2=document.getElementById("opsExecFlsChart").getContext("2d");
            flslineChart=new Chart(surveryInProgressBar2).Line(data,{
                pointDotRadius: 3,
            }); 
        }else{
            flslineChart.destroy();
            $scope.flslineIntialized = false;
            $scope.flsLineChat();
        } 
        
    };
     
    $scope.correctionAdviselineIntialized=false;
    var correctionAdviselineChart;
          $scope.correctionAdviseLineChat=function(){
            if(! $scope.correctionAdviselineIntialized){
                $scope.correctionAdviselineIntialized=true;
                
                var data = {
                        labels:$scope.correctionAdviseCount.chartLabel,
                        datasets: [
                            {
                                label: "Ca count",
                                //fillColor:gradient,
                                fillColor: "rgba(79,127,163,0.12)",
                                strokeColor: "#4f7fa3",
                                pointColor: "#4f7fa3",
                                pointHighlightStroke: "rgba(220,220,220,1)",
                                data: $scope.correctionAdviseCount.chartMeasures
                            }
                        ]
                    };
                var surveryInProgressBar2=document.getElementById("opsExecCaChart").getContext("2d");
                correctionAdviselineChart=new Chart(surveryInProgressBar2).Line(data,{
                    pointDotRadius: 3,
                }); 
            }else{
                correctionAdviselineChart.destroy();
                $scope.correctionAdviselineIntialized = false;
                $scope.correctionAdviseLineChat();
            } 
            
        };
    
   $scope.OperationList();
   
   
});

app.controller('FinanceCtrl',  function($scope,toaster, $rootScope, $http, $location, logger, utilsService, $state,
        sharedProperties, $window , validationService) {

    $scope.barLabel=[];
    $scope.firstdata = [];
    $scope.secondData = [];
    
    $scope.rowSummary = [
                         {title:'No of Credit Note',count:0},
                         {title:'No of Debit Note',count:0}
    ];
    
    
    $scope.colShowHide=false;
    $scope.colShow = function(param){
            $scope.showHide=true;
    }
    
    $scope.colHide = function(param){
            $scope.showHide=false;
    }

   
    Chart.defaults.global.animationSteps = 50;
    Chart.defaults.global.animationEasing = "easeOutBounce";
    Chart.defaults.global.responsive = true;
    Chart.defaults.global.scaleFontSize = 14;
    Chart.defaults.global.scaleFontColor ="#1a1a1a";
    Chart.defaults.global.scaleFontFamily ="'Source Sans Pro','Helvetica Neue', 'Helvetica', 'Arial', 'sans-serif'";
    Chart.types.Bar.extend({
        name: "BarAlt",
        draw: function(){
            this.options.barValueSpacing = this.chart.width / 5;
            Chart.types.Bar.prototype.draw.apply(this, arguments);
        }
    });
    
    $scope.creditCount = 0;
    $scope.debitCount = 0;
    $scope.voyageList = function() {
       $http.post('app/dashboard/getFinanceList').success(function(datas){
            if(datas.success){
                $scope.rowSummary[0].count = datas.creditNote.creditCount;
                $scope.rowSummary[1].count = datas.creditNote.debitCount;
                $scope.barLabel=datas.chartBean.chartLabel;
                $scope.firstdata.push(datas.chartBean.chartMeasures[0]);
                $scope.firstdata.push(null);
                $scope.secondData.push(null);
                $scope.secondData.push(datas.chartBean.chartMeasures[1]);
                $scope.rowCollectionBl= datas.pendingBlList;
                $scope.rowCollectionInvc = datas.pendingInvoiceList;
                $scope.createChart();
                console.log($scope.rowSummary);
                console.log($scope.firstdata);
                console.log($scope.secondData);
                
                    if(datas.count==1){
                      
                        $location.path('/userupdatepwd');
                        localStorage.setItem('getLoginDateDiff',0);
                    }else{
                            if(datas.logCount>31)
                                {
                                $location.path('/userupdatepwd');
                                localStorage.setItem('getLoginDateDiff',datas.logCount);
                                }
                            
                    }
                    
            }        
            }).error(function(datas){
            logger.logError("Error");
        });
          
    };
   $scope.voyageList();


    
$scope.isIntialized = false;

$scope.createChart = function(){
    var surveryInProgressBar=document.getElementById("financeReversalsChart").getContext("2d");
    var gradient = surveryInProgressBar.createLinearGradient(0, 0, 0, 400);
    gradient.addColorStop(0, 'rgba(79,127,163,0.90)');   
    gradient.addColorStop(1, 'rgba(79,127,163,0.50)');
    var chartData = {
            labels:$scope.barLabel,
            datasets: [
                {
                    fillColor:gradient,
                    strokeColor: "#3f6a8a",
                    highlightStroke: "rgba(79,127,163,1)",
                    data: $scope.firstdata
                },
                {
                    fillColor:gradient,
                    strokeColor: "#3f6a8a",
                    highlightStroke: "rgba(79,127,163,1)",
                    data: $scope.secondData
                }
            ]
        };
    new Chart(surveryInProgressBar).BarAlt(chartData,{
    });
};
});

app.controller('FinanceDesignCtrl',  function($scope,toaster, $rootScope, $http, $location, logger, utilsService, $state,
        sharedProperties, $window , validationService) {
 
    $scope.itemsByPage = 150;
    $scope.rowCollectionBankBalance= [];
    $scope.rowCollectionCashBalance = [];
    $scope.rowCollectionaccPayable = [];
    $scope.rowCollectionaccRecievable = [];
    $scope.accountAgeWisePayable =[];
    $scope.accountAgeWiseRecievable=[] ;
   
    $scope.financeList = function() {
       $http.post('app/dashboard/getFinancialController').success(function(datas){
            if(datas.success){
                $scope.rowCollectionBankBalance= datas.bankBalanceList;
                $scope.rowCollectionCashBalance = datas.cashBalanceList;
                $scope.accountAgeWiseList = datas.accountAgeWiseList;
                $scope.accountAgeWisePayable = datas.accPayables;
                $scope.accountAgeWiseRecievable = datas.accRecievables;
                
                if(datas.count==1){
                    $location.path('/userupdatepwd');
                    localStorage.setItem('getLoginDateDiff',0);
                   }else{
                   if(datas.logCount>31)
                   {
                   $location.path('/userupdatepwd');
                   localStorage.setItem('getLoginDateDiff',datas.logCount);
                   }
                   }         
                
            }        
            }).error(function(datas){
            logger.logError("Error");
        });
          
    };
   $scope.financeList();

});
app.controller('AccountantDesignCtrl',  function($scope,toaster, $rootScope, $http, $location, logger, utilsService, $state,
        sharedProperties, $window , validationService) {
 
    $scope.itemsByPage = 150;
    $scope.rowCollectionBankBalance= [];
    $scope.rowCollectionCashBalance = [];
    $scope.rowCollectionaccPayable = [];
    $scope.rowCollectionaccRecievable = [];
    $scope.rowSummary = [] ;
    
   
    
    $scope.financeList = function() {
       $http.post('app/dashboard/getAccountantDesignation').success(function(datas){
            if(datas.success){
                $scope.rowCollectionBankBalance= datas.bankBalanceList;
                $scope.rowCollectionCashBalance = datas.cashBalanceList;
                $scope.rowCollectionaccPayable = datas.accPayableList;
                $scope.rowCollectionaccRecievable = datas.accRecievableList;
                $scope.rowSummary.push(datas.creditNote);
                
                if(datas.count==1){
                    $location.path('/userupdatepwd');
                    localStorage.setItem('getLoginDateDiff',0);
                   }else{
                   if(datas.logCount>31)
                   {
                   $location.path('/userupdatepwd');
                   localStorage.setItem('getLoginDateDiff',datas.logCount);
                   }
                   }
            }        
            }).error(function(datas){
            logger.logError("Error");
        });
          
    };
   $scope.financeList();

});
app.controller('CommercialCtrl',  function($scope,toaster, $rootScope, $http, $location, logger, utilsService, $state,
        sharedProperties, $window , validationService) {
 
    $scope.itemsByPage = 150;
    $scope.supplierQuatityList= [];
    $scope.supplierAmountList = [];
    $scope.vesselList = [] ;
    $scope.voyageList = [];
    $scope.vesselUtil={
            vesselCode:'',
            voyage:''
    }
    
    
    
    $scope.financeList = function() {
       $http.post('app/dashboard/getCommercialList').success(function(datas){
            if(datas.success){
                $scope.supplierQuatityList= datas.supplierQuatityList;
                $scope.supplierAmountList = datas.supplierAmountList;
                $scope.vesselList = datas.vesselList;
                if( $scope.vesselList.length >0)
                    $scope.vesselUtil.vesselCode=$scope.vesselList[0].id;
               
                if(datas.count==1){
                    $location.path('/userupdatepwd');
                    localStorage.setItem('getLoginDateDiff',0);
                   }else{
                   if(datas.logCount>31)
                   {
                   $location.path('/userupdatepwd');
                   localStorage.setItem('getLoginDateDiff',datas.logCount);
                   }
                   }
         
            
            }        
            }).error(function(datas){
            logger.logError("Error");
        });
          
    };
   $scope.financeList();
   
   
   $scope.$watch('vesselUtil.vesselCode',function(newValue,oldValue){
       if(newValue!='' && newValue!=null){
           $http.get('app/commonUtility/voyageList?vesselCode=' + newValue).success(function(datas){
               // this endpoint returns a plain array; there is no .success to test
               $scope.voyageList = angular.isArray(datas) ? datas : (datas.voyageList || []);
               if ($scope.voyageList.length > 0) {
                   $scope.vesselUtil.voyage = $scope.voyageList[$scope.voyageList.length - 1].id;
               } else {
                   $scope.vesselUtil.voyage = '';
               }
           }).error(function(datas){
               logger.logError("Error");
           }); 
       }
   });
   $scope.$watch('vesselUtil.voyage',function(newValue,oldValue){
       if(newValue!='' && newValue!=null){
           $scope.onFilter($scope.vesselUtil)
       }
   });
   
   $scope.onFilter=function(vesselAlloc){
       var voyage= vesselAlloc.voyage;
       var url='app/dashboard/getVesselUtilReport?voyageId='+voyage;
       $http.get(url).success(function(datas){
           console.log(datas);
           if(datas.success){
               var chartValues = datas.chartBean;
            var result= datas.utilizationReport;
            $scope.barLabel=chartValues.chartLabel;
            $scope.barData=chartValues.chartMeasures;
            $scope.barDataTon=chartValues.tonChartMeasures;
            $scope.createBarChart();
            console.log(result);
           }
       }).error(function(datas){
           logger.logError("Error");
       });
   };
   
   var barChart;
   $scope.createBarChart = function(){
      
       if(!$scope.isIntialized){
           $scope.isIntialized = true;
           var surveryInProgressBar=document.getElementById("commercialVesselUtilChart").getContext("2d");
           var gradient = surveryInProgressBar.createLinearGradient(0, 0, 0, 400);
           gradient.addColorStop(0, 'rgba(79,127,163,0.90)');   
           gradient.addColorStop(1, 'rgba(79,127,163,0.50)');
           var surveryInProgressBarData = {
               labels: $scope.barLabel,
               datasets: [
                   {
                       label: "% of TEU capacity",
                       fillColor:gradient,
                       strokeColor: "#3f6a8a",
                       highlightStroke: "rgba(79,127,163,1)",
                       data: $scope.barData
                   },
                   {
                       label: "% of deadweight",
                       fillColor: "rgba(122,158,140,0.80)",
                       strokeColor: "#5f8574",
                       highlightStroke: "rgba(122,158,140,1)",
                       data: $scope.barDataTon
                   }
               ]
           };
           var surveryInProgressBar=document.getElementById("commercialVesselUtilChart").getContext("2d");
           barChart= new Chart(surveryInProgressBar).Bar(surveryInProgressBarData,{
           pointDotRadius: 10,
           scaleOverride:true,
           scaleStartValue:0,
           scaleStepWidth:10,
           scaleSteps:10
       });
     }else{
         barChart.destroy();
         $scope.isIntialized = false;
         $scope.createBarChart();
     } 
   };
  

});

app.controller('administratorCtrl',  function($filter,$scope,toaster, $rootScope, $http, $location, logger, utilsService, $state,
        sharedProperties, $window , validationService) {
    $scope.adminObj={
            pol:'',
            year:''
    };
    $scope.vesselPerf={
            vessel:'',
            year:''
    };
    
    $scope.barLabel=[];
    $scope.itemsByPage = 150;
     Chart.defaults.global.animationSteps = 50;
    Chart.defaults.global.animationEasing = "easeOutBounce";
    Chart.defaults.global.responsive = true;
    Chart.defaults.global.scaleFontSize = 14;
    Chart.defaults.global.scaleFontColor ="#1a1a1a";
    Chart.defaults.global.scaleFontFamily ="'Source Sans Pro','Helvetica Neue', 'Helvetica', 'Arial', 'sans-serif'";
    
   
    
    
 /*   $scope.getYearList = function(){
        var yearList = [];
        for(var i=0;i<5;i++){
            var currentYear = Number(moment().format("YYYY"));
            var obj = {id:(currentYear-i).toString(),text:(currentYear-i).toString()};
            yearList.push(obj);
        }
        console.log(yearList);
        return yearList;
    }
    
    $scope.yearList=$scope.getYearList();
  
    $scope.bookingLoad.yearId =  $scope.yearList[0].id;*/
    $scope.pendingPort=[]; 
    $scope.companyList=[];
    $scope.voyageCosting=[];
    $scope.dropDownList=function(){
        $scope.vesselallList=[];
        
            var formCode = $('#form_code_id').val();
            $http.post('portCosting/vessel', formCode).success(function(data) {
                $scope.yearList=$scope.getYearList();
                if($scope.yearList.length > 0){
                    $scope.adminObj.year = $scope.yearList[0].id;
                   // $scope.vesselPerf.vessel=$scope.vesselallList[0].id;
                    }
            });
            $scope.getYearList = function(){
                var yearList = [];
                for(var i=0;i<5;i++){
                    var currentYear = Number(moment().format("YYYY"));
                    var obj = {id:(currentYear-i).toString(),text:(currentYear-i).toString()};
                    yearList.push(obj);
                }
                console.log(yearList);
                return yearList;
            }
            
        
        $http.get('app/Quotation/getPort').success(function(datas) {
            $scope.portList = datas.lQuotationBean;
            if($scope.portList.length > 0){
                $scope.adminObj.pol = $scope.portList[0].id;
                }
        }).error(function(data) {

        });
    };
    if(!$scope.chairman){
        $scope.dropDownList();
    }
    
    var barChart;
    $scope.createBarChart = function(){
       
        if(!$scope.isIntialized){
            $scope.isIntialized = true;
            var surveryInProgressBar=document.getElementById("adminSectorPerfChart").getContext("2d");
            var gradient = surveryInProgressBar.createLinearGradient(0, 0, 0, 400);
            gradient.addColorStop(0, 'rgba(79,127,163,0.90)');   
            gradient.addColorStop(1, 'rgba(79,127,163,0.50)');
            var surveryInProgressBarData = {
                labels: $scope.barLabel,
                datasets: [
                    {
                        label: "Completed",
                        fillColor:gradient,
                        strokeColor: "#3f6a8a",
                        highlightStroke: "rgba(79,127,163,1)",
                        data: $scope.barData
                    }
                ]
            };
            var surveryInProgressBar=document.getElementById("adminSectorPerfChart").getContext("2d");
            barChart= new Chart(surveryInProgressBar).Bar(surveryInProgressBarData,{
            pointDotRadius: 10,
            scaleOverride:true,
            scaleStartValue:0,
            scaleStepWidth:10,
            scaleSteps:10
        });
      }else{
          barChart.destroy();
          $scope.isIntialized = false;
          $scope.createBarChart();
      } 
    };
    var voyageCostBarChart;
    $scope.isBarIntialized=false;
    $scope.createBarChartForVoyageCost = function(){
       
        if(!$scope.isBarIntialized){
            $scope.isBarIntialized = true;
            var surveryInProgressBar=document.getElementById("adminVoyageCostingChart").getContext("2d");
            var gradient = surveryInProgressBar.createLinearGradient(0, 0, 0, 400);
            gradient.addColorStop(0, 'rgba(79,127,163,0.90)');   
            gradient.addColorStop(1, 'rgba(79,127,163,0.50)');
            var surveryInProgressBarData = {
                labels: $scope.barLabelVoyageCosting,
                datasets: [
                    {
                        label: "Completed",
                        fillColor:gradient,
                        strokeColor: "#3f6a8a",
                        highlightStroke: "rgba(79,127,163,1)",
                        data: $scope.barDataVoyageCosting
                    }
                ]
            };
            var surveryInProgressBar=document.getElementById("adminVoyageCostingChart").getContext("2d");
            voyageCostBarChart= new Chart(surveryInProgressBar).Bar(surveryInProgressBarData,{
            pointDotRadius: 10,
        });
      }else{
          voyageCostBarChart.destroy();
          $scope.isBarIntialized = false;
          $scope.createBarChartForVoyageCost();
      } 
    };
    
    
    
    $scope.getGeorgeData=function(){
        var url='app/dashboard/getDataForGeorge';
        $http.get(url).success(function(datas){
            $scope.voyageCosting=datas.voyageCosting;
            $scope.barLabelVoyageCosting=datas.chartBean.chartLabel;
            $scope.barDataVoyageCosting=datas.chartBean.chartMeasures;
            $scope.createBarChartForVoyageCost();
          
            if(datas.count==1){
                $location.path('/userupdatepwd');
                localStorage.setItem('getLoginDateDiff',0);
               }else{
               if(datas.logCount>31)
               {
               $location.path('/userupdatepwd');
               localStorage.setItem('getLoginDateDiff',datas.logCount);
               }
               }      
            
        }).error(function(datas){
            logger.logError("Error");
        });
    };
    $scope.getGeorgeData();
    $scope.sectorPerfChartData=function(){
        var url='app/dashboard/sectorPerfChartData';
        $http.get(url).success(function(datas){
            console.log(datas);
            $scope.barLabel=datas.chartBean.chartLabel;
            $scope.barData=datas.chartBean.chartMeasures;
            $scope.createBarChart();
        }).error(function(datas){
            logger.logError("Error");
        });
    
    }
    $scope.sectorPerfChartData();
    
    $scope.fetchNoOfTeus=function(){
        $http.get('app/dashboard/getTeusOfTS?year='+$scope.adminObj.year+'&pol='+$scope.adminObj.pol).success(function(datas){
            console.log(datas);
            if(datas.success){
                $scope.labelName=datas.chartBean.chartLabel;
                $scope.booking=datas.chartBean.chartMeasures;
               $scope.createLineChat();
            }
        }).error(function(datas){
            logger.logError("Error");
        }); 
    
    }
  
        $scope.$watch('adminObj.year',function(newValue,oldValue){
            if(newValue!=''&&newValue!=null){
                $scope.fetchNoOfTeus();
            }
        });
        $scope.$watch('adminObj.pol',function(newValue,oldValue){
            if(newValue!=''&&newValue!=null){
                $scope.fetchNoOfTeus();
            }
        });
        $scope.$watch('sectorPerf.company',function(newValue,oldValue){
            if(newValue!=''&&newValue!=null){
                $scope.sectorPerfChartData();
            }
        });
        
        var lineChart;
    $scope.createLineChat=function(){
    if(! $scope.lineIntialized){
        $scope.lineIntialized=true;
        
        var data = {
                labels:$scope.labelName,
                datasets: [
                    {
                        label: "No Of Teus",
                        //fillColor:gradient,
                        fillColor: "rgba(79,127,163,0.12)",
                        strokeColor: "#4f7fa3",
                        pointColor: "#4f7fa3",
                        pointHighlightStroke: "rgba(220,220,220,1)",
                        data: $scope.booking
                    },
                    {/*
                        label: "Loading",
                        fillColor: "rgba(255,255,255,0.2)",
                        strokeColor: "rgba(122,158,140,1)",
                        pointColor: "rgba(122,158,140,1)",
                        pointHighlightStroke: "rgba(151,187,205,1)",
                        data: $scope.loading
                    */}
                ]
            };
        var surveryInProgressBar2=document.getElementById("adminTeusTsChart").getContext("2d");
        lineChart=new Chart(surveryInProgressBar2).Line(data,{
            pointDotRadius: 3,
        }); 
    }else{
        lineChart.destroy();
        $scope.lineIntialized = false;
        $scope.createLineChat();
    } 
    
    };
    
    $scope.getServiceList=function(){
        var url='app/dashboard/getServiceList';
        $http.get(url).success(function(datas){
            $scope.serviceList=datas.serviceList;
            if($scope.serviceList.length > 0){
                $scope.voyagePerf.serviceId = $scope.serviceList[0].id;
                $scope.voyagePerfChartData();
                }
        }).error(function(datas){
            logger.logError("Error");
        });
    };
    $scope.voyagePerf={
            serviceId:''
    }
    $scope.vesselPerf={
            vesselId:''
    }
    $scope.serviceList=[];
    $scope.getServiceList();
    $scope.voyagePerfChartData=function(){
        var url='app/dashboard/voyagePerfChartData?serviceId='+$scope.voyagePerf.serviceId;
        $http.get(url).success(function(datas){
            console.log(datas);
            $scope.barLabel=datas.chartBean.chartLabel;
            $scope.barData=datas.chartBean.chartMeasures;
            $scope.createSBarChart('sectorInProgressBar',$scope.barLabel,$scope.barData);
        }).error(function(datas){
            logger.logError("Error");
        });
    
    }
    $scope.$watch('voyagePerf.serviceId',function(newValue,oldValue){
        if(newValue!=''&&newValue!=null){
            $scope.voyagePerfChartData();
        }
    });
    
    var sbarChart;
    $scope.sisIntialized = false;
    $scope.createSBarChart = function(id, barLabel, barData){
       
        if(!$scope.sisIntialized){
            $scope.sisIntialized = true;
            var surveryInProgressBar=document.getElementById(id).getContext("2d");
            var gradient = surveryInProgressBar.createLinearGradient(0, 0, 0, 400);
            gradient.addColorStop(0, 'rgba(79,127,163,0.90)');   
            gradient.addColorStop(1, 'rgba(79,127,163,0.50)');
            var surveryInProgressBarData = {
                labels: barLabel,
                datasets: [
                    {
                        label: "Completed",
                        fillColor:gradient,
                        strokeColor: "#3f6a8a",
                        highlightStroke: "rgba(79,127,163,1)",
                        data: barData
                    }
                ]
            };
            var surveryInProgressBar=document.getElementById(id).getContext("2d");
            sbarChart= new Chart(surveryInProgressBar).Bar(surveryInProgressBarData,{
            pointDotRadius: 10,
            scaleOverride:true,
            scaleStartValue:0,
            scaleStepWidth:10,
            scaleSteps:10
        });
      }else{
          sbarChart.destroy();
          $scope.sisIntialized = false;
          $scope.createSBarChart(id,$scope.barLabel,$scope.barData);
      } 
    };
    
    $scope.getVesselList=function(){
        var url='app/dashboard/getVesselList';
        $http.get(url).success(function(datas){
            $scope.lVesselList=datas.vesselList;
            if($scope.lVesselList.length > 0){
                $scope.vesselPerf.vesselId = $scope.lVesselList[0].id;
              }
            console.log($scope.lVesselList)
        }).error(function(datas){
            logger.logError("Error");
        });
    };
    $scope.getVesselList();
    $scope.vesselPerfChartData=function(){
        var url='app/dashboard/vesselPerfChartData?vesselId='+$scope.vesselPerf.vesselId;
        $http.get(url).success(function(datas){
            console.log(datas);
            $scope.createVBarChart('vesselInProgressBar',datas.chartBean.chartLabel,datas.chartBean.chartMeasures);
        }).error(function(datas){
            logger.logError("Error");
        });
    
    }
    $scope.$watch('vesselPerf.vesselId',function(newValue,oldValue){
        if(newValue!=''&&newValue!=null){
            $scope.vesselPerfChartData();
        }
    });
    
    var vbarChart;
    $scope.visIntialized = false;
    $scope.createVBarChart = function(id, barLabel, barData){
       
        if(!$scope.visIntialized){
            $scope.visIntialized = true;
            var surveryInProgressBar=document.getElementById(id).getContext("2d");
            var gradient = surveryInProgressBar.createLinearGradient(0, 0, 0, 400);
            gradient.addColorStop(0, 'rgba(79,127,163,0.90)');   
            gradient.addColorStop(1, 'rgba(79,127,163,0.50)');
            var surveryInProgressBarData = {
                labels: barLabel,
                datasets: [
                    {
                        label: "Completed",
                        fillColor:gradient,
                        strokeColor: "#3f6a8a",
                        highlightStroke: "rgba(79,127,163,1)",
                        data: barData
                    }
                ]
            };
            var surveryInProgressBar=document.getElementById(id).getContext("2d");
            vbarChart= new Chart(surveryInProgressBar).Bar(surveryInProgressBarData,{
            pointDotRadius: 10,
            scaleOverride:true,
            scaleStartValue:0,
            scaleStepWidth:10,
            scaleSteps:10
        });
      }else{
          vbarChart.destroy();
          $scope.visIntialized = false;
          $scope.createVBarChart(id,barLabel,barData);
      } 
    };
    
});


app.controller('charimanCtrl',  function($filter,$scope,toaster, $rootScope, $http, $location, logger, utilsService, $state,
        sharedProperties, $window , validationService) {
    //////CHAIRMAN DASHBOARD//////////
        $scope.summaryObj={
                accountPayable:'',
                accountReceivable:'',
                monthlyInvoice:'',
                monthlyInvoiceAvg:'',
                noOfWeek:'',
                weeklyInvoice:'',
                weeklyInvoiceAvg:''
        };
        
        $scope.itemsByPage=150;
        $scope.customerDtl=[];
        $scope.wrpList=[];
        
        $scope.fetchData=function(){
            var url='app/dashboard/getDataForChairman';
            $http.get(url).success(function(datas){
                console.log(datas);
                $scope.summaryObj=datas.summaryData;
                $scope.customerDtl=datas.customerDtl;
                $scope.wrpList=datas.wrpList;
                
                if(datas.count==1){
                    $location.path('/userupdatepwd');
                    localStorage.setItem('getLoginDateDiff',0);
                   }else{
                   if(datas.logCount>31)
                   {
                   $location.path('/userupdatepwd');
                   localStorage.setItem('getLoginDateDiff',datas.logCount);
                   }
                   }                
                
            }).error(function(datas){
                logger.logError("Error");
            });
        };
        $scope.fetchData();
        $scope.vesselUtil={
           vesselId : ''
        }
        $scope.voyagePerf={
                vesselId : ''
        }        
        $scope.getVesselList=function(){
            var url='app/dashboard/getVesselList';
            $http.get(url).success(function(datas){
                $scope.lVesselList=datas.vesselList;
                if($scope.lVesselList.length > 0){
                    $scope.vesselUtil.vesselId = $scope.lVesselList[0].id;
                    $scope.voyagePerf.vesselId = $scope.lVesselList[0].id;
                  }
            }).error(function(datas){
                logger.logError("Error");
            });
        };
        $scope.getVesselList();
        $scope.voyagePerfChartData=function(){
            var url='app/dashboard/voyMinMaxPerfChart?vesselId='+$scope.voyagePerf.vesselId;
            $http.get(url).success(function(datas){
                console.log(datas);
                $scope.createVoBarChart('voyageInProgressBar',datas.chartBean.chartLabel,datas.chartBean.chartMeasures);
            }).error(function(datas){
                logger.logError("Error");
            });
        
        };
        $scope.$watch('voyagePerf.vesselId',function(newValue,oldValue){
            if(newValue!=''&&newValue!=null){
                $scope.voyagePerfChartData();
            }
        });
        
        var vobarChart;
        $scope.voisIntialized = false;
        $scope.createVoBarChart = function(id, barLabel, barData){
           
            if(!$scope.voisIntialized){
                $scope.voisIntialized = true;
                var surveryInProgressBar=document.getElementById(id).getContext("2d");
                var gradient = surveryInProgressBar.createLinearGradient(0, 0, 0, 400);
                gradient.addColorStop(0, 'rgba(79,127,163,0.90)');   
                gradient.addColorStop(1, 'rgba(79,127,163,0.50)');
                var surveryInProgressBarData = {
                    labels: barLabel,
                    datasets: [
                        {
                            label: "Completed",
                            fillColor:gradient,
                            strokeColor: "#3f6a8a",
                            highlightStroke: "rgba(79,127,163,1)",
                            data: barData
                        }
                    ]
                };
                var surveryInProgressBar=document.getElementById(id).getContext("2d");
                vobarChart= new Chart(surveryInProgressBar).Bar(surveryInProgressBarData,{
                pointDotRadius: 10,
                scaleOverride:true,
                scaleStartValue:0,
                scaleStepWidth:10,
                scaleSteps:10
            });
          }else{
              vobarChart.destroy();
              $scope.voisIntialized = false;
              $scope.createVoBarChart(id,barLabel,barData);
          } 
        };
        
        $scope.vesselPerfChartData=function(){
            var url='app/dashboard/vesselPerfChartData?vesselId='+$scope.vesselUtil.vesselId;
            $http.get(url).success(function(datas){
                console.log(datas);
                $scope.createVBarChart('vesselUtilInProgressBar',datas.chartBean.chartLabel,datas.chartBean.chartMeasures);
            }).error(function(datas){
                logger.logError("Error");
            });
        
        }
        $scope.$watch('vesselUtil.vesselId',function(newValue,oldValue){
            if(newValue!=''&&newValue!=null){
                $scope.vesselPerfChartData();
            }
        });
        
        var vbarChart;
        $scope.visIntialized = false;
        $scope.createVBarChart = function(id, barLabel, barData){
            if(!$scope.visIntialized){
                $scope.visIntialized = true;
                var surveryInProgressBar=document.getElementById(id).getContext("2d");
                var gradient = surveryInProgressBar.createLinearGradient(0, 0, 0, 400);
                gradient.addColorStop(0, 'rgba(79,127,163,0.90)');   
                gradient.addColorStop(1, 'rgba(79,127,163,0.50)');
                var surveryInProgressBarData = {
                    labels: barLabel,
                    datasets: [
                        {
                            label: "Completed",
                            fillColor:gradient,
                            strokeColor: "#3f6a8a",
                            highlightStroke: "rgba(79,127,163,1)",
                            data: barData
                        }
                    ]
                };
                var surveryInProgressBar=document.getElementById(id).getContext("2d");
                vbarChart= new Chart(surveryInProgressBar).Bar(surveryInProgressBarData,{
                pointDotRadius: 10,
                scaleOverride:true,
                scaleStartValue:0,
                scaleStepWidth:10,
                scaleSteps:10
            });
          }else{
              vbarChart.destroy();
              $scope.visIntialized = false;
              $scope.createVBarChart(id,barLabel,barData);
          } 
        };
        
});


app.directive('calcHeight',function () { 
    function link(scope, element, attrs) { 
      scope.$watch(function(){ 
        scope.style = { 
            height:element[0].offsetHeight+'px', 
            width:element[0].offsetWidth+'px' 
          };
      });
    }
      return {
        restrict: 'AE', 
        link: link 
      };
}); 
app.controller('jvReportModelControls', [ '$timeout','$scope', 'logger','$modalInstance','listJournalVoucherDTO', '$http','$state', function($timeout,$scope,logger, $modalInstance, listJournalVoucherDTO, $http,$state) {
    $scope.listJournalVoucherDTO=listJournalVoucherDTO;
    $scope.ok = function() {
       alert('test')
            $modalInstance.close();
        }
    $timeout(function() {
    $('#datetimepicker1').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    }, 500);
} ]);


app.controller('jvReportModelControl', function($scope, $rootScope,sharedProperties, 
        logger,$http,$filter, $location,$stateParams, validationService, toaster, $window,listJournalVoucherDTO,ngDialog, $timeout) {
    $timeout(function() {
        $('#datetimepicker1').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime: false
        });
        }, 500);
    
    $scope.data=listJournalVoucherDTO;
   
    $scope.confirm = function(){
      console.log($scope.data);
        ngDialog.close();
        
        angular.forEach($scope.data, function(row, index) {
            row.dataOfIssue=$('#dataOfIssue').val();
        });
        $scope.obj={
                listJournalVoucherDTO:$scope.data
        }
        
        $http.post('app/jvreport/insertjv',$scope.obj).success(function(datas) {
            if(datas.success == true){
                logger.logSuccess(datas.message);
            }else{
                logger.logError(datas.message);
            }
           
              }).error(function(datas) {
          });
    }
});


app.controller('weeklybillingCtrl',  function($scope,toaster, $rootScope, $http, $location, logger, utilsService, $state,
        sharedProperties, $window , validationService) {
    
    $scope.weekList = [ {
        id : '01',
        text : '01'
    }, {
        id : '02',
        text : '02'
    }, {
        id : '03',
        text : '03'
    }, {
        id : '04',
        text : '04'
    } , {
        id : '05',
        text : '05'
    }, {
        id : '06',
        text : '06'
    }, {
        id : '07',
        text : '07'
    }, {
        id : '08',
        text : '08'
    }, {
        id : '09',
        text : '09'
    }, {
        id : '10',
        text : '10'
    }, {
        id : '11',
        text : '11'
    }, {
        id : '12',
        text : '12'
    }, {
        id : '13',
        text : '13'
    }, {
        id : '14',
        text : '14'
    } , {
        id : '15',
        text : '15'
    }, {
        id : '16',
        text : '16'
    }, {
        id : '17',
        text : '17'
    }, {
        id : '18',
        text : '18'
    }, {
        id : '19',
        text : '19'
    }, {
        id : '20',
        text : '20'
    },{
        id : '21',
        text : '21'
    }, {
        id : '22',
        text : '22'
    }, {
        id : '23',
        text : '23'
    }, {
        id : '24',
        text : '24'
    } , {
        id : '25',
        text : '25'
    }, {
        id : '26',
        text : '26'
    }, {
        id : '27',
        text : '27'
    }, {
        id : '28',
        text : '28'
    }, {
        id : '29',
        text : '29'
    }, {
        id : '30',
        text : '30'
    },{
        id : '31',
        text : '31'
    }, {
        id : '32',
        text : '32'
    }, {
        id : '33',
        text : '33'
    }, {
        id : '34',
        text : '34'
    } , {
        id : '35',
        text : '35'
    }, {
        id : '36',
        text : '36'
    }, {
        id : '37',
        text : '37'
    }, {
        id : '38',
        text : '38'
    }, {
        id : '39',
        text : '39'
    }, {
        id : '40',
        text : '40'
    },{
        id : '41',
        text : '41'
    }, {
        id : '42',
        text : '42'
    }, {
        id : '43',
        text : '43'
    }, {
        id : '44',
        text : '44'
    } , {
        id : '45',
        text : '45'
    }, {
        id : '46',
        text : '46'
    }, {
        id : '47',
        text : '47'
    }, {
        id : '48',
        text : '48'
    }, {
        id : '49',
        text : '49'
    }, {
        id : '50',
        text : '50'
    }, {
        id : '51',
        text : '51'
    }, {
        id : '52',
        text : '52'
    }];
    
    //Get Year
    $scope.getYearList = function(){
        var yearList = [];
        for(var i=0;i<5;i++){
            var currentYear = Number(moment().format("YYYY"));
            var obj = {id:(currentYear-i).toString(),text:(currentYear-i).toString()};
            yearList.push(obj);
        }
        console.log(yearList);
        return yearList;
    }
    
    $scope.yearList=$scope.getYearList();
    
    Date.prototype.getWeek = function() {
        var onejan = new Date(this.getFullYear(), 0, 1);
        return Math.ceil((((this - onejan) / 86400000) + onejan.getDay() + 1) / 7);
    }
    
    var weekOfYear =  (new Date()).getWeek();
    console.log(weekOfYear);
    
    $scope.currentDate = new Date();
    $scope.currentDate.setDate($scope.currentDate.getDate());   
    var date = $scope.currentDate.getDate();
    var month = $scope.currentDate.getMonth() + 1;
    var year = $scope.currentDate.getFullYear();
    
    $scope.weeklybill = {
            yearId   : '',      
            fromweek  :'',
            toweek : '' 
    };
    
    $scope.weeklybill.yearId =  $scope.yearList[0].id;
    $scope.weeklybill.fromweek = (weekOfYear-10).toString();
    $scope.weeklybill.toweek = weekOfYear.toString();
 
    
    $scope.onFilter=function(weeklybill){
        var yearId= $scope.weeklybill.yearId;
        var fromweek= $scope.weeklybill.fromweek;
        var toweek= $scope.weeklybill.toweek;
        var url='app/dashboard/getWeeklyBillingData?yearId='+yearId+'&fromweek='+fromweek+'&toweek='+toweek;
        $http.get(url).success(function(datas){
            console.log(datas);
            if(datas.success){
                $scope.labelName = datas.chartBean.chartLabel;
                $scope.local = datas.chartBean.locChartMeasures;
                $scope.india = datas.chartBean.chartMeasures;
                $scope.pmamt = datas.chartBean.secChartMeasures;
                $scope.uniamt = datas.chartBean.uniChartMeasures;
                $scope.singamt = datas.chartBean.singChartMeasures;
                $scope.frsamt = datas.chartBean.frsChartMeasures;
                $scope.gfsamt = datas.chartBean.malChartMeasures;
                $scope.createLineChat();
            }
        }).error(function(datas){
            logger.logError("Error");
        });
    };
    
    $scope.onFilter();
    $scope.createLineChat = function() {

        var title = {
            text : 'Weekly Billing'
        };

        var subtitle = {
            text : [ $scope.weeklybill.yearId ]
        };

        var xAxis = {
            categories : $scope.labelName,
            crosshair : true,
            title : {
                text : 'Week'
            }
        };
        var yAxis = {
            title : {
                text : 'Amount'
            }
        };
        var tooltip = {
            headerFormat : '<span style="font-size:10px">{point.key}</span><table>',
            pointFormat : '<tr><td style="color:{series.color};padding:0">{series.name}: </td>' + '<td style="padding:0"><b>{point.y:.1f} $</b></td></tr>',
            footerFormat : '</table>',
            shared : true,
            useHTML : true
        };
        var credits = {
            enabled : true
        };
        var plotOptions = {
            line : {
                dataLabels : {
                    enabled : true
                },
                enableMouseTracking : true
            }
        };
        var series = [ {
            name : 'LOCAL',
            data : $scope.local,
            color: DASH_COLORS[0],
        }, {
            name : 'INDIA',
            data : $scope.india,
            color: DASH_COLORS[1],
        },{
            name : 'PERMA AND MERLION',
            data : $scope.pmamt,
            color: DASH_COLORS[2],
        }
        ,{
            name : 'SINGAPORE',
            data : $scope.singamt,
            color: DASH_COLORS[3],
        }
        ,{
            name : 'FREESEAS SHIPPING',
            data : $scope.frsamt,
            color: DASH_COLORS[4],
        }
        ,{
            name : 'UNICON LOGISTICS',
            data : $scope.uniamt,
            color: DASH_COLORS[5],
        }
        ,{
/*            name : 'IWS/SSF/MARSALINER/IWCS',
*/            name : 'IWS/SSF/IWCS',
			data : $scope.gfsamt,
            color: DASH_COLORS[6],
        }];


        var json = {};
        json.title = title;
        json.subtitle = subtitle;
        json.xAxis = xAxis;
        json.yAxis = yAxis;
        json.series = series;
        json.credits = credits;
        json.tooltip = tooltip;
        json.plotOptions = plotOptions;
        $('#container').highcharts(json);

    };

        
     
});


// speed

app.controller('speedometerCtrl',  function($scope,toaster, $rootScope, $http, $location, logger, utilsService, $state,
        sharedProperties, $window , validationService) {
    
    $scope.weekList = [ {
        id : '01',
        text : '01'
    }, {
        id : '02',
        text : '02'
    }, {
        id : '03',
        text : '03'
    } ];
    
    $scope.optionList = [ {
        id : 'Port',
        text : 'Port'
    }, {
        id : 'Sector',
        text : 'Sector'
    }, {
        id : 'Time Frame',
        text : 'Time Frame'
    } ];
    
    
    $scope.portflag = false;
    $scope.sectorflag = false;
    $scope.datetflag = false;
    $scope.speed  = 0;
    $scope.weeklybill = {
            fromDate : '',
            toDate :'',
            sector  :'',
            port : '' ,
            option:'Port'
    };
    $scope.$watch('weeklybill.option', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            if(newValue == "Port"){
                $scope.portflag = true;
                $scope.sectorflag = false;
                $scope.datetflag = false;
            }else if(newValue == "Sector"){
                $scope.sectorflag = true;
                $scope.portflag = false;
                 $scope.datetflag = false;
            }else if(newValue == "Time Frame"){
                $scope.datetflag = true;
                $scope.portflag = false;
                $scope.sectorflag = false;
            }
      }else{
          $scope.portflag = false;
          $scope.sectorflag = false;
          $scope.datetflag = false;
      }
 })
 
  $scope.polList = [];
    $scope.pol = function(){
        $http.get('app/commonUtility/getPortList').success(function(datas) {
            $scope.polList = datas;
        });
    }
    $scope.pol();
    
    $scope.sector = function(){
    $http.get('app/commonUtility/getSector').success(function(datas) {
        $scope.serviceList=[];
        $scope.serviceList = datas.commonUtilityBean;
    
    });
    }
    $scope.sector(); 
      
    
    
    $scope.onFilter=function(weeklybill){
        var option= $scope.weeklybill.option;
        var port= $scope.weeklybill.port;
        var sector= $scope.weeklybill.sector;
        var fromDate= $scope.weeklybill.fromDate;
        var toDate= $scope.weeklybill.toDate;
        
        if(option == "Port" && port != ""){
            var url='app/dashboard/getSpeedoData?option='+option+'&port='+port+'&sector='+sector+'&fromDate='+fromDate+'&toDate='+toDate;
            $http.get(url).success(function(datas){
                console.log(datas);
                     $scope.speed = datas.speed[0].speed; 
                    $scope.speedometer();
                 
            }).error(function(datas){
                logger.logError("Error");
            });
        } 
        else if(option == "Sector" && sector != ""){
            var url='app/dashboard/getSpeedoData?option='+option+'&port='+port+'&sector='+sector+'&fromDate='+fromDate+'&toDate='+toDate;
            $http.get(url).success(function(datas){
                console.log(datas);
                     $scope.speed = datas.speed[0].speed; 
                    $scope.speedometer();
                 
            }).error(function(datas){
                logger.logError("Error");
            });
        } else if(option == "Time Frame" && fromDate != "" && toDate != ""){
            var url='app/dashboard/getSpeedoData?option='+option+'&port='+port+'&sector='+sector+'&fromDate='+fromDate+'&toDate='+toDate;
            $http.get(url).success(function(datas){
                console.log(datas);
                     $scope.speed = datas.speed[0].speed; 
                    $scope.speedometer();
                 
            }).error(function(datas){
                logger.logError("Error");
            });
        } else{
            logger.logError("Please Fill the seleted filter options");
        }
    };
    
      
     $scope.speedometer = function(){
    Highcharts.chart('speedometer', {

        chart: {
            type: 'gauge',
            plotBackgroundColor: null,
            plotBackgroundImage: null,
            plotBorderWidth: 0,
            plotShadow: false,
            height: '80%'
        },

        title: {
            text: 'TDR On Time Completion'
        },

        pane: {
            startAngle: -90,
            endAngle: 89.9,
            background: null,
            center: ['50%', '75%'],
            size: '100%'
        },

        // the value axis
        yAxis: {
            min: 0,
            max: 100,
            tickPixelInterval: 72,
            tickPosition: 'inside',
            tickColor: Highcharts.defaultOptions.chart.backgroundColor || '#FFFFFF',
            tickLength: 20,
            tickWidth: 2,
            minorTickInterval: null,
            labels: {
                distance: 20,
                style: {
                    fontSize: '14px'
                }
            },
            lineWidth: 0,
            plotBands: [{
                from: 0,
                to: 40,
                color: '#b07d74', // green
                thickness: 20
            }, {
                from: 40,
                to: 70,
                color: '#b3a07a', // yellow
                thickness: 20
            }, {
                from: 70,
                to: 100,
                color: '#7a9e8c', // red
                thickness: 20
            }]
        },

        series: [{
            name: '',
            data: [$scope.speed],
            tooltip: {
                valueSuffix: ' %'
            },
            dataLabels: {
                format: '{y} Completed Percentage',
                borderWidth: 0,
                color: (
                    Highcharts.defaultOptions.title &&
                    Highcharts.defaultOptions.title.style &&
                    Highcharts.defaultOptions.title.style.color
                ) || '#333333',
                style: {
                    fontSize: '16px'
                }
            },
            dial: {
                radius: '80%',
                backgroundColor: 'gray',
                baseWidth: 12,
                baseLength: '0%',
                rearLength: '0%'
            },
            pivot: {
                backgroundColor: 'gray',
                radius: 6
            }

        }]

    });
    
    }
     $scope.speedometer();
});



app.controller('surveyorPOApprovalCtrl',  function($scope,toaster, $rootScope, $http, $location, logger, utilsService, $state,
        sharedProperties, $window , validationService) {
  
    
    $scope.purchaseInvoiceDataDB = {
            puchaseInvoiceNo :'',
            puchaseInvoiceDate :'',
            supplier :'',
            partyInvoiceNo :'',
            partyInvoiceDate :'',
            purchaseNo :'',
            dueDate :'',
            currency :'',
            exgRate :'',
            amountLocal :'',
            amountUSD :'',
            company :'',
            description :'',
            type:'',
         
            purchaseOrderNo:'',
           statemnetCode:'',
            purInvDetail : [],
            detailArr:[],
            edit : false
         };
    
    $scope.getPurchaseInvoiceListSPOApproval = function() {
        console.log("call list")
         $http.post('app/dashboard/DashBoardListsurveyorPOList').success(function(data) {
             console.log("data")
             console.log(data)
            if (data.success == true && !utilsService.isUndefinedOrNull(data.objPuInvHdrLstBean)) {
                $scope.rowCollectionSPOApproval =data.objPuInvHdrLstBean;
             }
         }).error(function(data) {
            // logger.logError("Error Please Try Again");
         });
     };

     $scope.getPurchaseInvoiceListSPOApproval();
  
 
    
});


// TDR pending on the newest sailings. One call returns a row per voyage and port; the chart
// totals them and the popup lists them, so the figure and the detail can never disagree.
app.controller('tdrPendingSailingsCtrl', function($scope, $http, logger, ngDialog) {

    $scope.tdrPendingRows = [];
    $scope.tdrSailedTotal = 0;
    $scope.tdrPendingTotal = 0;
    $scope.tdrPendingLoaded = false;

    $scope.loadTdrPendingSailings = function() {
        $http.get('app/dashboard/getTdrPendingSailings').success(function(data) {
            $scope.tdrPendingRows = (data && data.tdrPendingSailings) || [];
            $scope.tdrSailedTotal = 0;
            $scope.tdrPendingTotal = 0;
            for (var i = 0; i < $scope.tdrPendingRows.length; i++) {
                $scope.tdrSailedTotal += $scope.tdrPendingRows[i].totalCount;
                $scope.tdrPendingTotal += $scope.tdrPendingRows[i].pendingCount;
            }
            $scope.tdrPendingLoaded = true;
            $scope.drawTdrPendingChart();
        }).error(function() {
            $scope.tdrPendingLoaded = true;
        });
    }

    $scope.showTdrPendingDetail = function() {
        if ($scope.tdrPendingRows.length === 0) {
            return;
        }
        ngDialog.open({
            template : 'tdrPendingDetailModal',
            scope    : $scope,
            className: 'ngdialog-theme-default ngdialog-tdr-pending'
        });
    }

    $scope.drawTdrPendingChart = function() {
        var done = $scope.tdrSailedTotal - $scope.tdrPendingTotal;
        Highcharts.chart('tdrPendingChart', {
            chart: {
                type: 'column',
                height: 230
            },
            title: {
                text: '<b>' + $scope.tdrSailedTotal + '</b> loadings sailed',
                align: 'center'
            },
            subtitle: {
                text: $scope.tdrPendingTotal + ' still without TDR'
            },
            xAxis: {
                type: 'category'
            },
            yAxis: {
                allowDecimals: false,
                title: {
                    text: null
                }
            },
            legend: {
                enabled: false
            },
            tooltip: {
                pointFormat: '<b>{point.y}</b> loadings ({point.share:.0f}%)'
            },
            plotOptions: {
                column: {
                    cursor: 'pointer',
                    dataLabels: {
                        enabled: true,
                        format: '{point.y}'
                    },
                    point: {
                        events: {
                            // open the same detail the link opens, whichever slice is clicked
                            click: function() {
                                if ($scope.$$phase) {
                                    $scope.showTdrPendingDetail();
                                } else {
                                    $scope.$apply(function() {
                                        $scope.showTdrPendingDetail();
                                    });
                                }
                            }
                        }
                    }
                }
            },
            series: [ {
                name: 'Loadings',
                data: withShares([ {
                    name: 'TDR pending',
                    y: $scope.tdrPendingTotal,
                    color: '#b07d74'
                }, {
                    name: 'TDR done',
                    y: done < 0 ? 0 : done,
                    color: '#7a9e8c'
                } ])
            } ]
        });
    }

    $scope.loadTdrPendingSailings();
});
