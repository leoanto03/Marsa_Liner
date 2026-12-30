'use strict';
/**
 * E-Invoice Export (Finance > Tax).
 *
 * Lists the sales (AR) or supplier (AP) invoices of a period, shows which
 * mandatory e-invoice details each one lacks, and exports them in the UAE
 * e-invoice upload template. Nothing on this screen writes.
 */
app.controller('eInvoiceCtrl', function($scope, $http, logger) {

    $scope.eInvoice    = { invoiceType : 'AR', fromDate : '', toDate : '' };
    $scope.itemsByPage = 50;
    $scope.isBusy      = false;

    $('#eInvoice_fromDate, #eInvoice_toDate').datetimepicker({
        format   : 'DD/MM/YYYY',
        pickTime : false
    });

    $scope.clearResult = function() {
        $scope.rowCollection       = [];
        $scope.displayedCollection = [];
        $scope.missingSummary      = [];
        $scope.isSearched          = false;
    };
    $scope.clearResult();

    // DD/MM/YYYY -> Date, or null when it is not a real date
    function toDate(text) {
        var parts = /^(\d{2})\/(\d{2})\/(\d{4})$/.exec(text || '');
        if (!parts) { return null; }
        var date = new Date(+parts[3], parts[2] - 1, +parts[1]);
        return date.getMonth() === parts[2] - 1 && date.getDate() === +parts[1] ? date : null;
    }

    // the date picker does not update ng-model, so the inputs are read directly
    function readFilters() {
        $scope.eInvoice.fromDate = $('#fromDate').val();
        $scope.eInvoice.toDate   = $('#toDate').val();
        var from = toDate($scope.eInvoice.fromDate);
        var to   = toDate($scope.eInvoice.toDate);

        if (!from) { logger.logError('Please select From Date'); return false; }
        if (!to)   { logger.logError('Please select To Date');   return false; }
        if (from > to) {
            logger.logError('From Date cannot be later than To Date');
            return false;
        }
        return true;
    }

    function post(url, onSuccess) {
        if (!readFilters()) { return; }
        $scope.isBusy = true;
        $http.post(url, $scope.eInvoice).success(function(data) {
            $scope.isBusy = false;
            if (data.success) {
                onSuccess(data);
            } else {
                logger.logError(data.message || 'Error Please Try Again');
            }
        }).error(function() {
            $scope.isBusy = false;
            logger.logError('Error Please Try Again');
        });
    }

    $scope.search = function() {
        post('app/eInvoiceExport/getDocuments', function(data) {
            data.documents.forEach(function(row) {
                row.missingText = row.missing.join(', ');
                row.checkText   = row.checks.join(', ');
            });
            $scope.isPayable           = $scope.eInvoice.invoiceType === 'AP';
            $scope.rowCollection       = data.documents;
            $scope.displayedCollection = [].concat(data.documents);
            $scope.missingSummary      = data.missingSummary;
            $scope.isSearched          = true;
        });
    };

    $scope.exportExcel = function() {
        post('app/eInvoiceExport/exportExcel', function(data) {
            $('#eInvoiceExcel').attr({
                href     : 'filePath/' + data.fileName,
                download : data.fileName
            })[0].click();
            logger.logSuccess('Exported successfully!');
        });
    };

    $scope.reset = function() {
        $scope.eInvoice = { invoiceType : 'AR', fromDate : '', toDate : '' };
        $('#fromDate, #toDate').val('');
        $scope.clearResult();
    };
});
