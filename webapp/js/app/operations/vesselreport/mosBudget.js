'use strict';

// MOS Budget vs Actual and MOS Projection vs Actual share this controller and view; the route picks the plan.
app.controller('mosBudgetCtrl', function($scope, $http, $window, $timeout, $state, logger, ngDialog) {
    var KIND = $state.current && $state.current.name === 'app.operations.vesselreport.mosprojection' ? 'PROJECTION' : 'BUDGET';
    var WORD = KIND === 'PROJECTION' ? 'Projection' : 'Budget', LOWER_WORD = WORD.toLowerCase();
    // A projection is kept and compared by quarter, so it has no monthly view; the budget keeps both.
    var QUARTERLY = KIND === 'PROJECTION';
    var KIND_PARAM = '&kind=' + KIND;
    $scope.kind = KIND;
    $scope.word = WORD;
    $scope.quarterly = QUARTERLY;
    // The view's ng-init spans fill these from this user's rights on F3896 (budget) and F3904 (projection).
    $scope.rights = { BUDGET: {}, PROJECTION: {} };
    $scope.can = function(property) { return !!$scope.rights[KIND][property]; };
    var CHART_MONTHS = [ 'Jan', 'Feb', 'Mar', 'Apr', 'May', 'Jun', 'Jul', 'Aug', 'Sep', 'Oct', 'Nov', 'Dec' ];
    // Budget navy; each Actual bar light green when above its budget, light pink when below (same as the Excel export).
    // For the costs it is the other way round: green at or under budget, pink over budget.
    var BUDGET_COLOUR = '#002060', GOOD_COLOUR = '#a9d08e', BAD_COLOUR = '#f4b6c2';
    var charts = [];
    $scope.budget = { financialYear: new Date().getFullYear(), uploadType: 'OPERATION', period: QUARTERLY ? 'Q1' : 'FY' };
    $scope.uploadTypes = [ { code: 'OPERATION', text: 'Operation ' + LOWER_WORD }, { code: 'ADMIN', text: 'Admin cost' } ];
    // A projection is uploaded one quarter at a time, so it is not offered a full year.
    $scope.periods = [
        { code: 'Q1', text: 'Q1 (Jan - Mar)' }, { code: 'Q2', text: 'Q2 (Apr - Jun)' },
        { code: 'Q3', text: 'Q3 (Jul - Sep)' }, { code: 'Q4', text: 'Q4 (Oct - Dec)' }
    ];
    if (!QUARTERLY) { $scope.periods.push({ code: 'FY', text: 'Full year (Jan - Dec)' }); }
    function hasPeriod(code) {
        for (var i = 0; i < $scope.periods.length; i++) { if ($scope.periods[i].code === code) { return true; } }
        return false;
    }
    $scope.statuses = [];
    $scope.uploading = false;
    // code = the field suffix in the chart data (budgetTeu, actualTeu, ...); view code = its list (months / quarters).
    // cost = lower is better (Operation Cost is the "Cost" field).
    $scope.chartMeasures = [
        { code: 'Teu', text: 'TEU', kpiLabel: 'TEU' }, { code: 'Revenue', text: 'Revenue', kpiLabel: 'Revenue (USD)' },
        { code: 'Cost', text: 'Operation Cost', kpiLabel: 'Operation Cost (USD)', cost: true },
        { code: 'Admin', text: 'Admin Cost', kpiLabel: 'Admin Cost (USD)', cost: true },
        { code: 'TotalCost', text: 'Total Cost', kpiLabel: 'Total Cost (USD)', cost: true },
        { code: 'Profit', text: 'Profit', kpiLabel: 'Profit (USD)' }
    ];
    $scope.chartViews = QUARTERLY ? [ { code: 'quarters', text: 'Quarterly' } ]
        : [ { code: 'months', text: 'Monthly' }, { code: 'quarters', text: 'Quarterly' } ];
    $scope.chartOptions = { measure: 'Teu', view: QUARTERLY ? 'quarters' : 'months' };
    $scope.chartData = null;
    $scope.kpis = [];

    $scope.selectBudgetFile = function(element) {
        var selectFile = function() { $scope.selectedFile = element.files && element.files.length ? element.files[0] : null; };
        if ($scope.$$phase) { selectFile(); } else { $scope.$apply(selectFile); }
    };
    $scope.loadStatus = function() {
        if (!$scope.budget.financialYear) { return; }
        $http.get('app/mosbudget/status?financialYear=' + encodeURIComponent($scope.budget.financialYear) + KIND_PARAM).success(function(data) {
            if (data.success) { $scope.statuses = data.statuses || []; }
            else if (data.message) { logger.logError(data.message); }
        });
        $scope.loadCharts();
    };
    $scope.setUploadType = function(code) {
        if ($scope.budget.uploadType === code) { return; }
        $scope.budget.uploadType = code;
        // The chosen file belongs to the other upload type, so ask for it again.
        var fileInput = document.getElementById('mosBudgetFile');
        if (fileInput) { fileInput.value = ''; }
        $scope.selectedFile = null;
    };
    $scope.downloadTemplate = function() {
        if ($scope.budget.uploadType === 'ADMIN') {
            if (!$scope.budget.financialYear) { logger.logError('Please select the Financial Year.'); return; }
            $window.location.href = 'app/mosbudget/downloadAdminTemplate?financialYear=' + encodeURIComponent($scope.budget.financialYear) + KIND_PARAM;
        } else {
            $window.location.href = 'app/mosbudget/downloadTemplate?' + KIND_PARAM.substring(1);
        }
    };
    $scope.uploadBudget = function() {
        if (!$scope.budget.financialYear || !$scope.budget.period) { logger.logError('Please select the Financial Year and Period.'); return; }
        if (!$scope.selectedFile) {
            logger.logError($scope.budget.uploadType === 'ADMIN' ? 'Please select the HR & Admin ' + LOWER_WORD + ' file.'
                : 'Please select the completed MOS ' + WORD + ' Upload Template.');
            return;
        }
        var data = new FormData();
        data.append('file', $scope.selectedFile);
        $scope.uploading = true;
        $http.post('app/mosbudget/upload?financialYear=' + encodeURIComponent($scope.budget.financialYear) + '&uploadType=' + encodeURIComponent($scope.budget.uploadType)
            + '&period=' + encodeURIComponent($scope.budget.period) + KIND_PARAM, data, {
            transformRequest: angular.identity, headers: { 'Content-Type': undefined }
        }).success(function(result) {
            if (result.success) { $scope.statuses = result.statuses || []; logger.logSuccess(result.message); $scope.loadCharts(); }
            else { logger.logError(result.message || WORD + ' upload failed.'); }
        }).error(function() { logger.logError(WORD + ' upload failed.');
        }).finally(function() { $scope.uploading = false; });
    };
    $scope.downloadUploadedFile = function(status) {
        $window.location.href = 'app/mosbudget/uploadedFile?uploadId=' + encodeURIComponent(status.budgetUploadId);
    };
    $scope.reupload = function(status) {
        $scope.setUploadType(status.uploadType);
        // An older full-year projection is no longer an offered period, so re-upload it as its first quarter.
        $scope.budget.period = hasPeriod(status.quarter) ? status.quarter : 'Q1';
        var what = (status.uploadType === 'ADMIN' ? 'admin cost' : 'operation ' + LOWER_WORD)
            + ' for ' + ($scope.budget.period === 'FY' ? 'Full year' : $scope.budget.period) + ' ' + status.financialYear;
        logger.log('Select the corrected ' + what + ', then click ' + (status.uploadType === 'ADMIN' ? 'Upload Admin Cost.' : 'Upload Operation ' + WORD + '.'));
        var fileInput = document.getElementById('mosBudgetFile');
        if (fileInput) { fileInput.value = ''; $scope.selectedFile = null; fileInput.click(); }
    };
    $scope.periodLabel = function(status) { return status.quarter === 'FY' ? 'Full year' : status.quarter; };
    // A full-year upload whose quarter(s) a later quarterly upload replaced says which quarters it still supplies.
    $scope.coverNote = function(status) {
        if (!status.coveredQuarters) { return 'Replaced by a later upload'; }
        if (status.quarter === 'FY' && status.coveredQuarters !== 'Q1,Q2,Q3,Q4') { return 'In use for ' + status.coveredQuarters.split(',').join(', '); }
        return '';
    };
    $scope.deleteUpload = function(status) {
        ngDialog.openConfirm().then(function() {
            $scope.deleting = true;
            $http.post('app/mosbudget/delete?uploadId=' + encodeURIComponent(status.budgetUploadId) + '&financialYear=' + encodeURIComponent($scope.budget.financialYear)
                + KIND_PARAM)
            .success(function(result) {
                if (result.success) { $scope.statuses = result.statuses || []; logger.logSuccess(result.message); $scope.loadCharts(); }
                else { logger.logError(result.message || WORD + ' delete failed.'); }
            }).error(function() { logger.logError(WORD + ' delete failed.');
            }).finally(function() { $scope.deleting = false; });
        });
    };
    $scope.exportBudgetVsActual = function() {
        if (!$scope.budget.financialYear) { logger.logError('Please select the Financial Year.'); return; }
        $window.location.href = 'app/mosbudget/export?financialYear=' + encodeURIComponent($scope.budget.financialYear) + KIND_PARAM;
    };

    // Budget (or Projection) vs Actual charts: the same figures as the Excel export's Chart sheet.
    $scope.loadCharts = function() {
        var financialYear = $scope.budget.financialYear;
        if (!financialYear) { return; }
        $http.get('app/mosbudget/chartData?financialYear=' + encodeURIComponent(financialYear) + KIND_PARAM).success(function(data) {
            if (financialYear !== $scope.budget.financialYear) { return; }
            if (data.success) { showCharts(data.chartData); }
            else if (data.message) { logger.logError(data.message); }
        });
    };
    // Legend words for the green / pink Actual bars of the selected measure (the costs read the other way round).
    $scope.isCostMeasure = function() {
        var cost = false;
        angular.forEach($scope.chartMeasures, function(item) { if (item.code === $scope.chartOptions.measure) { cost = !!item.cost; } });
        return cost;
    };
    $scope.setChartMeasure = function(code) { $scope.chartOptions.measure = code; drawCharts(); };
    $scope.setChartView = function(code) { $scope.chartOptions.view = code; drawCharts(); };

    function showCharts(chartData) {
        destroyCharts();
        $scope.chartData = chartData && chartData.months && chartData.months.length ? chartData : null;
        $scope.kpis = [];
        if (!$scope.chartData) { return; }
        angular.forEach($scope.chartMeasures, function(measure) {
            var budget = Number(chartData.yearToDate['budget' + measure.code]) || 0;
            var actual = Number(chartData.yearToDate['actual' + measure.code]) || 0;
            var variance = Math.round(actual - budget) || 0;
            // Under budget is good for the costs and bad for TEU, Revenue and Profit.
            $scope.kpis.push({ label: measure.kpiLabel, budget: budget, actual: actual, variance: variance,
                good: measure.cost ? variance < 0 : variance > 0 });
        });
        var uploaded = ' (operation: ' + coverageText(chartData.uploadedQuarters) + ' · admin cost: ' + coverageText(chartData.adminQuarters) + ')';
        $scope.chartPeriodText = chartData.notStarted
            ? WORD + ' for ' + periodLabel(chartData) + ' ' + chartData.financialYear + ' - not started yet, so no actuals' + uploaded
            : WORD + ' vs Actual comparison for ' + periodLabel(chartData) + ' ' + chartData.financialYear + uploaded;
        $timeout(drawCharts);
    }
    function coverageText(quarters) {
        if (!quarters || !quarters.length) { return 'not uploaded'; }
        return quarters.length === 4 ? 'full year' : quarters.join(', ');
    }
    function periodLabel(chartData) {
        // A quarterly plan reads in whole quarters; a monthly one in months.
        var from = QUARTERLY ? 'Q' + (Math.floor((chartData.periodFromMonth - 1) / 3) + 1) : CHART_MONTHS[chartData.periodFromMonth - 1];
        var to = QUARTERLY ? 'Q' + (Math.floor((chartData.periodToMonth - 1) / 3) + 1) : CHART_MONTHS[chartData.periodToMonth - 1];
        return from === to ? from : from + ' – ' + to;
    }
    function drawCharts() {
        destroyCharts();
        var chartData = $scope.chartData;
        if (!chartData || !window.Highcharts || !document.getElementById('mosBudgetMainChart')) { return; }
        var measure = null;
        angular.forEach($scope.chartMeasures, function(item) { if (item.code === $scope.chartOptions.measure) { measure = item; } });
        var points = chartData[$scope.chartOptions.view];
        var labels = points.map(function(point) { return point.label; });
        var view = $scope.chartOptions.view === 'quarters' ? 'Quarterly' : 'Monthly';
        charts.push(Highcharts.chart('mosBudgetMainChart', chartConfig(measure.text + ' - ' + WORD + ' vs Actual (' + view + ')', labels, points, measure, true)));
        charts.push(Highcharts.chart('mosBudgetYtdChart', chartConfig(measure.text + ' - YTD', [ chartData.periodFromMonth ? periodLabel(chartData) : 'YTD' ],
            [ chartData.yearToDate ], measure, false)));
    }
    function destroyCharts() {
        // A chart whose container or Highcharts instance has already gone throws on destroy, and that would
        // stop the figures being refreshed. Clearing the list matters; the failed destroy does not.
        angular.forEach(charts, function(chart) {
            try { chart.destroy(); } catch (ignored) { /* already gone */ }
        });
        charts = [];
    }
    function formatChartNumber(value) {
        return Highcharts.numberFormat(value, 0, '.', ',');
    }
    function chartValues(points, field, crowded, budgetField, isCost) {
        // Zero is left as a gap, so a month with no budget or no sailing shows no bar and no "0" label.
        // Upright labels of a negative bar (a loss) hang below it instead of running up into it.
        // With budgetField (the Actual series) each bar is light green when it beats its budget, light pink when not:
        // TEU, Revenue and Profit beat it at or above budget, the costs at or under budget.
        return points.map(function(point) {
            var value = Number(point[field]) || null;
            if (value === null) { return null; }
            var bar = { y: value };
            if (budgetField) {
                var budget = Number(point[budgetField]) || 0;
                bar.color = (isCost ? value <= budget : value >= budget) ? GOOD_COLOUR : BAD_COLOUR;
            }
            if (value < 0) { bar.dataLabels = { align: 'right', y: 4 }; }
            return bar;
        });
    }
    function exportMenuItems() {
        // offline-exporting.js (loaded with this screen) makes the downloads in the browser. Without it Highcharts
        // would post the chart to its public export server, so only Print is offered then.
        return Highcharts.Chart.prototype.exportChartLocal ? [ 'printChart', 'separator', 'downloadPNG', 'downloadJPEG', 'downloadSVG' ] : [ 'printChart' ];
    }
    function chartConfig(title, categories, points, measure, crowded) {
        // Every colour is set here: other screens change Highcharts' global theme (the bunker graph makes it dark).
        var ink = '#333333', muted = '#666666', line = '#cccccc';
        return {
            chart: { type: 'column', backgroundColor: '#ffffff', plotBackgroundColor: null, style: { fontFamily: 'inherit' } },
            title: { text: title, align: 'left', style: { color: ink, fontSize: '13px', fontWeight: 'bold', textTransform: 'none' } },
            credits: { enabled: false },
            legend: { enabled: false },
            exporting: {
                enabled: true,
                fallbackToExportServer: false,
                filename: 'MOS_' + WORD + '_FY' + $scope.chartData.financialYear + '_' + measure.text,
                buttons: { contextButton: { menuItems: exportMenuItems(), symbolStroke: muted, theme: { fill: '#ffffff' } } }
            },
            navigation: { buttonOptions: { symbolStroke: muted, theme: { fill: '#ffffff' } } },
            xAxis: { categories: categories, lineColor: line, tickColor: line, gridLineWidth: 0, title: { text: null },
                labels: { style: { color: muted, fontSize: '11px' } } },
            yAxis: { title: { text: null }, softMin: 0, maxPadding: 0.25, gridLineColor: '#e6e6e6', lineColor: line,
                labels: { style: { color: muted, fontSize: '11px' }, formatter: function() { return formatChartNumber(this.value); } } },
            tooltip: { shared: true, backgroundColor: '#ffffff', borderColor: line, style: { color: ink },
                headerFormat: '<span style="font-size: 11px">{point.key}</span><br/>',
                pointFormatter: function() {
                    return '<span style="color:' + this.color + '">●</span> ' + this.series.name + ': <b>' + formatChartNumber(this.y) + '</b><br/>';
                } },
            // Budget and Actual bars touch, with the gap only between months, as in an Excel clustered column chart.
            // centerInCategory: a month with only a Budget bar (no actual yet) shows it centred, not beside an empty slot.
            // No maxPointWidth: a capped bar narrower than its slot opens a gap at some widths and zoom levels; the bar
            // width comes from groupPadding alone (the YTD chart's single period keeps its pair to the middle 20%).
            plotOptions: { column: { borderWidth: 0, groupPadding: crowded ? 0.15 : 0.4, pointPadding: 0, centerInCategory: true,
                // Upright labels on every chart: side-by-side bars are too narrow for level ones, which then hide each other.
                dataLabels: { enabled: true, crop: false, overflow: 'allow', rotation: -90, align: 'left', y: -4,
                    color: ink, style: { color: ink, fontSize: crowded ? '10px' : '11px', fontWeight: 'normal', textOutline: 'none' },
                    formatter: function() { return this.y ? formatChartNumber(this.y) : null; } } } },
            series: [
                { name: WORD, color: BUDGET_COLOUR, data: chartValues(points, 'budget' + measure.code, crowded) },
                { name: 'Actual', color: GOOD_COLOUR, data: chartValues(points, 'actual' + measure.code, crowded, 'budget' + measure.code, measure.cost) }
            ]
        };
    }
    $scope.$on('$destroy', destroyCharts);

    $scope.loadStatus();
});
