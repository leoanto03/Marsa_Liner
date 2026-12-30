'use strict';
// Not chained: in this app, app.filter is $filterProvider.register (see app.js).
app.filter('bsrDate', function() {
    return function(iso) {
        return iso ? iso.split('-').reverse().join('/') : '';
    };
});
app.filter('bsrAmount', ['$filter', function($filter) {
    return function(value) {
        return value ? $filter('number')(value, 2) : '';
    };
}]);

app.controller('bankStatementReconCtrl', function($scope, $http, $timeout, logger) {

    var base = 'app/bankStmtRecon/';

    $scope.filter = { bankAcct : '', fileType : 'EXCEL', currency : 'AED' };
    // the currencies of the configured banks, for the Currency radio buttons
    $scope.currencies = [];
    var fileTypes = {
        EXCEL : { name : 'Excel', accept : '.xls,.xlsx', pattern : /\.xlsx?$/i },
        PDF : { name : 'PDF', accept : '.pdf', pattern : /\.pdf$/i }
    };
    $scope.banks = [];
    $scope.data = null;
    $scope.busy = false;
    // pair number under the mouse, to light up both sides
    $scope.hover = { no : null };
    // 'open' = Unreconciled tab, 'done' = Reconciled tab
    $scope.view = { tab : 'open' };

    $('#bsr_from, #bsr_to').datetimepicker({ format : 'DD/MM/YYYY', pickTime : false });
    function defaultDates() {
        $('#bsrFromDate').val(moment().startOf('month').format('DD/MM/YYYY'));
        $('#bsrToDate').val(moment().format('DD/MM/YYYY'));
    }
    defaultDates();

    // Clears the screen only; uploaded statements and matches stay as they are.
    $scope.reset = function() {
        $scope.filter.bankAcct = '';
        $scope.filter.fileType = 'EXCEL';
        $scope.filter.currency = 'AED';
        defaultDates();
        $scope.data = null;
        $scope.shown = null;
        $scope.view.tab = 'open';
    };

    $http.get(base + 'getBankList').success(function(banks) {
        $scope.banks = banks;
        $scope.currencies = banks.map(function(b) { return b.currency; }).filter(function(c, i, all) {
            return c && all.indexOf(c) === i;
        }).sort();
    }).error(function() {
        logger.logError('Failed to get the bank list');
    });

    // Narrows the Bank dropdown to the chosen currency.
    $scope.ofCurrency = function(bank) {
        return !$scope.filter.currency || bank.currency === $scope.filter.currency;
    };

    // A bank of another currency cannot stay selected.
    $scope.currencyChanged = function() {
        var bank = $scope.banks.filter(function(b) { return b.id === $scope.filter.bankAcct; })[0];
        if (bank && !$scope.ofCurrency(bank)) {
            $scope.filter.bankAcct = '';
        }
    };

    $scope.bankName = function(acct) {
        var bank = $scope.banks.filter(function(b) { return b.id === acct; })[0];
        return bank ? bank.text : acct;
    };

    // Both dates are needed by every action; the bank by all except Load.
    function filters(bankOptional) {
        var from = moment($('#bsrFromDate').val(), 'DD/MM/YYYY', true);
        var to = moment($('#bsrToDate').val(), 'DD/MM/YYYY', true);
        if (!$scope.filter.bankAcct && !bankOptional) {
            logger.logError('Please select the bank, e.g. 10030308 - Emirates NBD');
            return null;
        }
        if (!from.isValid() || !to.isValid()) {
            logger.logError('Please enter the From and To dates');
            return null;
        }
        if (from.isAfter(to)) {
            logger.logError('The From date is after the To date');
            return null;
        }
        return {
            bankAcct : $scope.filter.bankAcct || '',
            currency : $scope.filter.bankAcct ? '' : $scope.filter.currency,
            fromDate : from.format('YYYY-MM-DD'),
            toDate : to.format('YYYY-MM-DD')
        };
    }

    // Puts the bank lines and vouchers of a match side by side.
    function pairRows(match) {
        var rows = [];
        for (var i = 0; i < Math.max(match.lines.length, match.entries.length); i++) {
            rows.push({ line : match.lines[i] || {}, entry : match.entries[i] || {} });
        }
        match.rows = rows;
    }

    function cents(value) {
        return Math.round((value || 0) * 100);
    }

    function sum(list, value) {
        return list.reduce(function(total, item) {
            return total + cents(value(item));
        }, 0) / 100;
    }

    function show(data) {
        data.matches.forEach(pairRows);
        // matched pairs come already ticked
        data.bankOnly.concat(data.bookOnly).forEach(function(row) {
            row.selected = !!row.pairNo;
            row.foundNo = row.pairNo;
        });
        data.foundCount = data.pairCount;
        // two sides only when there is a statement of one bank to compare with
        data.split = !!($scope.shown.bankAcct && data.lineCount);
        // without tabs there is only the unreconciled list to show
        var lines = data.matches.reduce(function(all, m) { return all.concat(m.lines); }, []);
        data.done = {
            from : $scope.shown.fromDate,
            to : $scope.shown.toDate,
            moneyIn : sum(lines, function(l) { return l.credit; }),
            moneyOut : sum(lines, function(l) { return l.debit; })
        };
        $scope.data = data;
        $scope.totals = {
            bankDebit : sum(data.bankOnly, function(l) { return l.debit; }),
            bankCredit : sum(data.bankOnly, function(l) { return l.credit; }),
            bookDebit : sum(data.bookOnly, function(e) { return e.voucherType === 'CBR' ? e.amount : 0; }),
            bookCredit : sum(data.bookOnly, function(e) { return e.voucherType === 'CBP' ? e.amount : 0; })
        };
        $scope.sumSelected();
    }

    // What has no partner: rows that are neither reconciled nor about to be.
    function findMismatch(data) {
        function alone(row) { return !row.pairNo; }
        var bank = data.bankOnly.filter(alone);
        var book = data.bookOnly.filter(alone);
        // last day the uploaded statement reaches (dates are yyyy-MM-dd, so text order is date order)
        var lines = data.matches.reduce(function(all, m) { return all.concat(m.lines); }, data.bankOnly);
        var lastDate = lines.reduce(function(last, l) { return l.txnDate > last ? l.txnDate : last; }, '');
        return {
            bankCount : bank.length,
            bankIn : sum(bank, function(l) { return l.credit; }),
            bankOut : sum(bank, function(l) { return l.debit; }),
            bookCount : book.length,
            bookIn : sum(book, function(e) { return e.voucherType === 'CBR' ? e.amount : 0; }),
            bookOut : sum(book, function(e) { return e.voucherType === 'CBP' ? e.amount : 0; }),
            lastDate : lastDate,
            afterStatement : book.filter(function(e) { return e.voucherDate > lastDate; }).length
        };
    }

    // Unticking any row of a pair drops the whole pair; its rows can then be matched by hand.
    $scope.tick = function(row) {
        var no = row.pairNo;
        if (no && !row.selected) {
            $scope.data.bankOnly.concat($scope.data.bookOnly).forEach(function(other) {
                if (other.pairNo === no) {
                    other.pairNo = null;
                    other.selected = false;
                }
            });
            $scope.data.pairCount--;
            $scope.hover.no = null;
        }
        $scope.sumSelected();
    };

    // Header checkbox: unticks everything, or brings back all the matches Load found.
    $scope.tickAll = function() {
        var on = !$scope.data.pairCount;
        $scope.data.bankOnly.concat($scope.data.bookOnly).forEach(function(row) {
            row.pairNo = on ? row.foundNo : null;
            row.selected = !!row.pairNo;
        });
        $scope.data.pairCount = on ? $scope.data.foundCount : 0;
        $scope.hover.no = null;
        $scope.sumSelected();
    };

    // Rows ticked by hand, for Match Selected; the ticked pairs belong to Reconcile.
    $scope.sumSelected = function() {
        var lines = $scope.data.bankOnly.filter(function(l) { return l.selected && !l.pairNo; });
        var entries = $scope.data.bookOnly.filter(function(e) { return e.selected && !e.pairNo; });
        $scope.mismatch = findMismatch($scope.data);
        $scope.selected = {
            lines : lines,
            entries : entries,
            bankTotal : sum(lines, function(l) { return l.debit || l.credit; }),
            bookTotal : sum(entries, function(e) { return e.amount; })
        };
    };

    // Reloads using the bank and dates the shown data was loaded with.
    function reload(query) {
        $scope.busy = true;
        $http.get(base + 'load', { params : query }).success(function(data) {
            $scope.busy = false;
            if (!data.success) {
                $scope.data = null;
                logger.logError(data.message);
                return;
            }
            $scope.shown = query;
            show(data);
        }).error(function() {
            $scope.busy = false;
            logger.logError('Failed to load');
        });
    }

    function finish(result, query) {
        $scope.busy = false;
        if (result.success) {
            logger.logSuccess(result.message);
        } else {
            logger.logError(result.message);
        }
        reload(query);
    }

    function post(action, params, query) {
        $scope.busy = true;
        $http({
            method : 'POST',
            url : base + action,
            data : $.param(params),
            headers : { 'Content-Type' : 'application/x-www-form-urlencoded' }
        }).success(function(result) {
            finish(result, query);
        }).error(function() {
            $scope.busy = false;
            logger.logError('The request failed');
        });
    }

    // What is already reconciled between the two dates, for one bank or all.
    $scope.viewReconciled = function() {
        var query = filters(true);
        if (query) {
            $scope.view.tab = 'done';
            reload(query);
        }
    };

    $scope.load = function() {
        var query = filters(true);
        if (query) {
            $scope.view.tab = 'open';
            reload(query);
        }
    };

    $scope.chooseFile = function() {
        if (filters()) {
            // outside the digest, otherwise the browser's click re-enters it
            $timeout(function() {
                // the dialog offers only the chosen type; upload() still checks the name
                $('#bsrFile').attr('accept', fileTypes[$scope.filter.fileType].accept).val('').off('change').on('change', function() {
                    if (this.files.length) {
                        upload(this.files[0]);
                    }
                }).click();
            }, 0, false);
        }
    };

    function upload(file) {
        var query = filters();
        if (!query) {
            return;
        }
        var type = fileTypes[$scope.filter.fileType];
        if (!type.pattern.test(file.name)) {
            $scope.$apply(function() {
                logger.logError('File type ' + type.name + ' is selected, but "' + file.name + '" is not a ' + type.name
                        + ' file. Choose the right file, or change the file type.');
            });
            return;
        }
        var form = new FormData();
        form.append('fileType', $scope.filter.fileType);
        form.append('file', file);
        form.append('bankAcct', query.bankAcct);
        form.append('fromDate', query.fromDate);
        form.append('toDate', query.toDate);
        $scope.$apply(function() {
            $scope.busy = true;
        });
        $.ajax({
            type : 'POST',
            url : base + 'upload',
            data : form,
            contentType : false,
            processData : false
        }).done(function(result) {
            $scope.$apply(function() {
                finish(result, query);
            });
        }).fail(function() {
            $scope.$apply(function() {
                $scope.busy = false;
                logger.logError('The upload failed');
            });
        });
    }

    $scope.reconcile = function() {
        var query = filters();
        if (!query) {
            return;
        }
        // nothing is reconciled that the user has not seen ticked
        if (!$scope.data || !angular.equals(query, $scope.shown) || $scope.view.tab === 'done') {
            $scope.view.tab = 'open';
            reload(query);
            logger.logError('Check the ticked matches, then click Reconcile again');
            return;
        }
        function paired(row) { return row.pairNo; }
        var lines = $scope.data.bankOnly.filter(paired);
        if (!lines.length) {
            logger.logError('There are no ticked matches to reconcile');
            return;
        }
        post('reconcile', angular.extend({
            txnIds : lines.map(function(l) { return l.txnId; }).join(','),
            voucherNos : $scope.data.bookOnly.filter(paired).map(function(e) { return e.voucherNo; }).join(',')
        }, query), query);
    };

    $scope.matchSelected = function() {
        var query = $scope.shown;
        $scope.busy = true;
        $http.post(base + 'manualMatch', {
            bankAcct : query.bankAcct,
            txnIds : $scope.selected.lines.map(function(l) { return l.txnId; }),
            voucherNos : $scope.selected.entries.map(function(e) { return e.voucherNo; })
        }).success(function(result) {
            finish(result, query);
        }).error(function() {
            $scope.busy = false;
            logger.logError('The request failed');
        });
    };

    $scope.undo = function(match) {
        if (window.confirm('Undo this reconciliation?')) {
            post('unmatch', { bankAcct : match.bankAcct, matchId : match.matchId }, $scope.shown);
        }
    };

    $scope.deleteUpload = function(upload) {
        if (window.confirm('Remove the lines uploaded from ' + upload.file_name + '?')) {
            post('deleteUpload', { bankAcct : $scope.shown.bankAcct, uploadId : upload.upload_id }, $scope.shown);
        }
    };
});
