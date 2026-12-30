app.controller('financeControlTowerCtrl', function($scope, $http, $filter, logger, utilsService) {

    var PAGE = 100;
    var TOLERANCE = 1;   // a USD difference up to this is not reported
    var year = new Date().getFullYear();
    $scope.filter = { from: new Date(year, 0, 1), to: new Date(year, 11, 31) };

    // one tile per kind of problem; "tone" says how serious a non-empty list is
    $scope.checks = [
        { key: 'tb', icon: 'fa-book', tone: 'danger', title: 'Trial Balance',
          help: 'The vouchers whose USD debit and credit differ by more than 1, biggest first, counting every entry up to '
              + 'the To date. Correct them in the voucher.' },
        { key: 'differences', icon: 'fa-exchange', tone: 'danger', title: 'Voucher vs Ledger',
          help: 'The voucher and the ledger differ. Choose which side is right, or Generic for the standard value, '
              + 'then save: the other side takes that value. Missing or extra lines can only be corrected in the voucher.' },
        { key: 'allocation', icon: 'fa-link', tone: 'danger', title: 'Allocation',
          help: 'Receipts and payments where the invoices allocated to a party do not add up to the BC (USD) amount of '
              + 'its lines. Correct the allocation or the voucher.' },
        { key: 'aed', icon: 'fa-money', tone: 'danger', title: 'Wrong AED',
          help: 'The AED amount is missing or does not match the USD amount at 3.6725.' },
        { key: 'tc', icon: 'fa-question-circle', tone: 'warning', title: 'Doubtful TC',
          help: 'The TC amount is not the BC (USD) amount x the ex-rate posted on the line. Lines with no usable ex-rate '
              + 'are highlighted: enter the rate and save it. Check the source document before correcting.' },
        { key: 'party', icon: 'fa-users', tone: 'warning', title: 'Supplier & Bank',
          help: 'Trade Creditor lines with no supplier, and bank or cash lines in a currency other than the account\'s. '
              + 'Opening balances dated the day before From are included.' },
        { key: 'unbalancedAed', icon: 'fa-random', tone: 'warning', title: 'AED not balanced',
          help: 'USD debits and credits agree but AED does not.' },
        { key: 'history', icon: 'fa-history', tone: 'info', title: 'Fix History',
          help: 'Everything changed from this screen, newest first. Undo puts the old values back.' }
    ];
    $scope.tab = 'differences';
    $scope.search = { text: '', screen: '', currency: '' };
    $scope.only = { field: '', problem: '' };   // which kind of difference or TC problem to list, '' for all
    $scope.fields = [];
    $scope.problems = [];
    var PROBLEMS = { tc: 'TC does not fit the rate', norate: 'Ex-rate not posted', oddrate: 'Ex-rate looks wrong',
            supplier: 'Supplier missing', bank: 'Bank currency' };
    $scope.suppliers = [];
    $scope.bulk = { supplier: '' };
    var supplierNames = {};
    $scope.screens = [];     // the screens found in the open list, with how many rows each
    $scope.currencies = [];  // the same for currencies
    $scope.issues = {};
    $scope.history = [];
    $scope.limit = PAGE;
    $scope.canFix = false;
    $scope.busy = false;
    $scope.checked = false;
    $scope.shown = null;   // the voucher whose lines are open

    function dates() {
        return {
            fromDate: $filter('date')($scope.filter.from, 'dd/MM/yyyy'),
            toDate: $filter('date')($scope.filter.to, 'dd/MM/yyyy')
        };
    }

    function call(action, data, done) {
        $scope.busy = true;
        $http.post('app/financeControlTower/' + action, data || {}).success(function(result) {
            $scope.busy = false;
            if (result && result.success) {
                done(result);
            } else {
                logger.logError(result && result.message ? result.message : 'Please try again');
            }
        }).error(function() {
            $scope.busy = false;
            logger.logError('Please try again');
        });
    }

    // suggested TC, without its sign; the user can change it. On an AED line the TC is the AED
    // amount itself, so the ledger's own AED is offered when it agrees with the USD amount;
    // USD x 3.6725 can be a few fils away from the money that actually moved.
    function suggestedTc(line) {
        var debit = !!line.tc_dr;
        var amount = Math.abs(debit ? line.tc_ref_dr : line.tc_ref_cr);
        var aed = Math.abs(debit ? line.aed_dr : line.aed_cr);
        if (line.currency === 'AED' && Math.abs(aed - amount) <= Math.max(1, amount * 0.01)) {
            amount = aed;
        }
        return Math.round(amount * 1000) / 1000;
    }

    function rateRow(line) {
        return line.tc_issue === 'norate' || line.tc_issue === 'oddrate';
    }

    // the rate the line's own amounts point to; a USD or AED line has only one it can have
    function suggestedRate(line) {
        if (line.currency === 'USD') {
            return 1;
        }
        var tc = Math.abs(line.tc_dr || line.tc_cr), bc = Math.abs(line.tc_dr ? line.bc_dr : line.bc_cr);
        var rate = tc && bc ? tc / bc : null;
        if (line.currency === 'AED' && !(Math.abs(rate - 3.6725) <= 0.05)) {
            return 3.6725;
        }
        if (rate === null) {
            return null;
        }
        if (Math.abs(rate - 3.6725) <= 0.001) {
            return 3.6725;
        }
        return Math.abs(rate - 1) <= 0.001 ? 1 : Math.round(rate * 1000000) / 1000000;
    }

    // TC equal to the USD amount in another currency: the currency may be what is wrong
    function sameSize(line) {
        var tc = Math.abs(line.tc_dr || line.tc_cr), bc = Math.abs(line.tc_dr ? line.bc_dr : line.bc_cr);
        return Math.abs(tc - bc) <= Math.max(1, bc * 0.01);
    }

    // "first" is a check the user asked for: it opens the Trial Balance tab when that is out
    $scope.scan = function(first) {
        if (!$scope.filter.from || !$scope.filter.to || $scope.filter.from > $scope.filter.to) {
            logger.logError('Please select a valid date range');
            return;
        }
        call('scan', dates(), function(result) {
            var aed = [], tc = [], unbalancedAed = [], causes = {};
            angular.forEach(result.lines, function(line) {
                if (line.aed_wrong) {
                    aed.push(line);
                }
                if (line.tc_issue) {
                    // no figure is offered where the line has no rate to work it out from
                    line.correctAmount = line.tc_issue === 'tc' ? suggestedTc(line) : null;
                    line.newRate = rateRow(line) ? suggestedRate(line) : null;
                    line.problem = PROBLEMS[line.tc_issue];
                    line.sameAsUsd = line.tc_issue === 'tc' && line.currency !== 'USD' && sameSize(line);
                    tc.push(line);
                }
            });
            angular.forEach(result.vouchers, function(voucher) {
                // one that is out in USD belongs to the Trial Balance tab
                if (Math.abs(voucher.bc_difference) <= TOLERANCE) {
                    voucher.fixable = Math.abs(voucher.after_wrong_lines) <= 1 || Math.abs(voucher.after_all_lines) <= 1;
                    unbalancedAed.push(voucher);
                }
            });
            angular.forEach(result.differences, function(row) {
                causes[row.voucher_no] = causes[row.voucher_no] || {};
                causes[row.voucher_no][row.field] = true;
            });
            var total = 0, large = [];
            angular.forEach(result.trialBalance, function(row) {
                total += row.bc_difference;
                row.big = Math.abs(row.bc_difference) > TOLERANCE;
                if (row.big) {
                    large.push(row);
                }
                row.differs = causes[row.voucher_no] ? Object.keys(causes[row.voucher_no]).join(', ') : '';
                row.cause = row.other_company ? 'Other side is in company ' + row.other_company
                        : row.differs ? 'Voucher vs Ledger: ' + row.differs
                        : row.big ? 'Debit and credit differ' : 'Small difference';
            });
            // offsetting vouchers can leave the total at nil and still be wrong
            $scope.tb = { difference: Math.round(total * 100) / 100, large: large.length, asAt: $scope.filter.to };
            $scope.tb.over = Math.abs($scope.tb.difference) > TOLERANCE;
            $scope.tb.out = $scope.tb.over || large.length > 0;
            // when only small ones add up to more than the limit, they are what there is to list
            var listed = large.length ? large : $scope.tb.over ? result.trialBalance : [];
            // USD differences are what reach the Trial Balance, so they lead
            var usd = [], others = [];
            angular.forEach(result.differences, function(row) {
                (row.field === 'USD amount' ? usd : others).push(row);
            });
            $scope.issues = { tb: listed, aed: aed, tc: tc, unbalancedAed: unbalancedAed,
                    differences: usd.concat(others), allocation: result.allocations || [], party: result.party || [] };
            angular.forEach($scope.issues.party, preparePartyRow);
            $scope.closedUpTo = result.closedUpTo;
            if ($scope.tab === 'party') {
                loadSuppliers();
            }
            prepare($scope.issues);
            recount();
            $scope.canFix = result.canFix;
            $scope.checked = true;
            $scope.checkedAt = new Date();
            $scope.shown = null;
            if (first) {
                $scope.tab = $scope.tb.out ? 'tb' : 'differences';
                $scope.limit = PAGE;
            }
        });
    };

    /* ---------- how amounts are shown ---------- */

    var DR_CR = /^(\S+) Dr \/ (\S+) Cr$/;

    function figure(value) {
        return isNaN(Number(value)) ? value : $filter('number')(Number(value), 2);
    }

    // one side only, "270,562.77 Cr", unless both sides hold something
    function sides(dr, cr) {
        var parts = [];
        if (Number(dr) !== 0) {
            parts.push(figure(dr) + ' Dr');
        }
        if (Number(cr) !== 0) {
            parts.push(figure(cr) + ' Cr');
        }
        return parts.length ? parts.join(' / ') : '0.00';
    }

    function amounts(line) {
        line.tcText = sides(line.tc_dr || 0, line.tc_cr || 0);
        line.bcText = sides(line.bc_dr || 0, line.bc_cr || 0);
        line.aedText = sides(line.aed_dr || 0, line.aed_cr || 0);
        line.expText = sides(line.exp_dr || 0, line.exp_cr || 0);
    }

    function prepare(issues) {
        angular.forEach(issues.aed, amounts);
        angular.forEach(issues.tc, amounts);
        angular.forEach(issues.differences, function(row) {
            var doc = DR_CR.exec(row.doc_value || ''), gl = DR_CR.exec(row.gl_value || '');
            row.isAmount = /^(TC|USD|AED) amount$/.test(row.field);
            row.docText = doc ? sides(doc[1], doc[2]) : row.isAmount ? figure(row.doc_value) : row.doc_value;
            row.glText = gl ? sides(gl[1], gl[2]) : row.isAmount ? figure(row.gl_value) : row.gl_value;
            var gap = !row.isAmount ? 0 : doc && gl ? (doc[1] - doc[2]) - (gl[1] - gl[2]) : row.doc_value - row.gl_value;
            // NaN and nothing both leave the note out
            row.gap = Math.abs(gap) >= 0.005 ? Math.abs(gap) : 0;
            row.choice = '';
            var standard = DR_CR.exec(row.generic || '');
            row.genericText = standard ? sides(standard[1], standard[2]) : row.field === 'AED amount' && row.generic ? money(+row.generic) : row.generic;
        });
    }

    /* ---------- tiles ---------- */

    function count(key) {
        return $scope.matching(key).length;
    }

    $scope.tileValue = function(key) {
        if (key === 'history') {
            return $scope.history.length ? $filter('number')(count(key)) : '\u2014';
        }
        if (!$scope.checked) {
            return '\u2013';
        }
        if (key === 'tb' && !filtered()) {
            if ($scope.tb.over) {
                return $filter('number')(Math.abs($scope.tb.difference), 2);
            }
            return $scope.tb.out ? $filter('number')(count(key)) : '\u2014';
        }
        return $filter('number')(count(key));
    };

    var STATES = {
        out: { tone: 'bad', icon: 'fa-exclamation-circle', word: 'Out of balance' },
        tallied: { tone: 'ok', icon: 'fa-check', word: 'Within USD 1' },
        danger: { tone: 'bad', icon: 'fa-exclamation-circle', word: 'To fix' },
        warning: { tone: 'warn', icon: 'fa-eye', word: 'To check' },
        clear: { tone: 'ok', icon: 'fa-check', word: 'Clear' },
        found: { tone: 'idle', icon: 'fa-search', word: 'Matches' },
        history: { tone: 'idle', icon: 'fa-undo', word: 'Changes and undo' },
        idle: { tone: 'idle', icon: 'fa-clock-o', word: 'Not checked' }
    };

    // the same objects every time, so that the page settles
    $scope.state = function(key) {
        if (key === 'history') {
            return STATES.history;
        }
        if (!$scope.checked) {
            return STATES.idle;
        }
        if (filtered()) {
            return STATES.found;
        }
        if (key === 'tb') {
            return $scope.tb.out ? STATES.out : STATES.tallied;
        }
        return count(key) ? STATES[$filter('filter')($scope.checks, { key: key }, true)[0].tone] : STATES.clear;
    };

    function source(key) {
        return (key === 'history' ? $scope.history : $scope.issues[key]) || [];
    }

    // the search box looks at every value of a row
    function searched(rows) {
        return $scope.search.text ? $filter('filter')(rows, $scope.search.text) : rows;
    }

    // the screen the voucher was entered on: Receipt, Payment, Sales invoice...
    function ofScreen(rows) {
        return $scope.search.screen ? $filter('filter')(rows, { kind: $scope.search.screen }, true) : rows;
    }

    // a line has its own currency; a voucher row has every currency of its ledger lines
    function currenciesOf(row) {
        if (row.currency) {
            return [row.currency.trim()];
        }
        return row.currencies ? row.currencies.split(', ') : [];
    }

    function ofCurrency(rows) {
        var currency = $scope.search.currency;
        return currency ? rows.filter(function(row) { return currenciesOf(row).indexOf(currency) >= 0; }) : rows;
    }

    function filtered() {
        return !!($scope.search.text || $scope.search.screen || $scope.search.currency);
    }

    // how many rows of a card match the search and filters, so it shows where they appear
    $scope.matching = function(key) {
        return ofCurrency(ofScreen(searched(source(key))));
    };

    // the rows of the open tab after search and filters
    $scope.visible = function() {
        var rows = $scope.matching($scope.tab);
        if ($scope.tab === 'differences' && $scope.only.field) {
            rows = $filter('filter')(rows, { field: $scope.only.field }, true);
        }
        if (($scope.tab === 'tc' || $scope.tab === 'party') && $scope.only.problem) {
            rows = $filter('filter')(rows, { problem: $scope.only.problem }, true);
        }
        return rows;
    };

    function countFields() {
        var counts = {};
        var rows = $scope.matching('differences');
        angular.forEach(rows, function(row) {
            counts[row.field] = (counts[row.field] || 0) + 1;
        });
        $scope.fields = Object.keys(counts).sort(function(a, b) {
            return (b === 'USD amount') - (a === 'USD amount') || a.localeCompare(b);
        }).map(function(name) {
            return { name: name, count: counts[name] };
        });
        $scope.allCount = rows.length;
        if (!counts[$scope.only.field]) {
            $scope.only.field = '';
        }
    }

    function countProblems() {
        var counts = {}, rows = $scope.matching($scope.tab === 'party' ? 'party' : 'tc');
        angular.forEach(rows, function(row) {
            counts[row.problem] = (counts[row.problem] || 0) + 1;
        });
        $scope.problems = [PROBLEMS.norate, PROBLEMS.oddrate, PROBLEMS.tc, PROBLEMS.supplier, PROBLEMS.bank].filter(function(name) {
            return counts[name];
        }).map(function(name) {
            return { name: name, count: counts[name] };
        });
        $scope.problemTotal = rows.length;
        if (!counts[$scope.only.problem]) {
            $scope.only.problem = '';
        }
    }

    var SCREENS = ['Receipt', 'Payment', 'Journal', 'Sales invoice', 'Purchase invoice', 'General invoice',
            'Provisional invoice', 'Credit note', 'Debit note', 'Purchase credit note', 'Ledger entry'];

    function countScreens() {
        var counts = {}, total = 0;
        angular.forEach(ofCurrency(searched(source($scope.tab))), function(row) {
            if (row.kind) {
                counts[row.kind] = (counts[row.kind] || 0) + 1;
                total++;
            }
        });
        // the chosen screen stays on show with nil, so that it can be seen and switched off
        $scope.screens = SCREENS.filter(function(name) {
            return counts[name] || name === $scope.search.screen;
        }).map(function(name) {
            return { name: name, count: counts[name] || 0 };
        });
        $scope.screenTotal = total;
    }

    function countCurrencies() {
        var counts = {}, rows = ofScreen(searched(source($scope.tab)));
        angular.forEach(rows, function(row) {
            angular.forEach(currenciesOf(row), function(currency) {
                counts[currency] = (counts[currency] || 0) + 1;
            });
        });
        if ($scope.search.currency && !counts[$scope.search.currency]) {
            counts[$scope.search.currency] = 0;
        }
        $scope.currencies = Object.keys(counts).sort().map(function(name) {
            return { name: name, count: counts[name] };
        });
        $scope.currencyTotal = rows.length;
    }

    function recount() {
        countScreens();
        countCurrencies();
        countFields();
        countProblems();
    }

    $scope.filtersChanged = function() {
        $scope.limit = PAGE;
        recount();
    };

    $scope.pickScreen = function(name) {
        $scope.search.screen = name;
        $scope.filtersChanged();
    };

    $scope.pickProblem = function(name) {
        $scope.only.problem = name;
        $scope.limit = PAGE;
    };

    $scope.pickCurrency = function(name) {
        $scope.search.currency = name;
        $scope.filtersChanged();
    };

    $scope.clearSearch = function() {
        $scope.search.text = '';
        $scope.filtersChanged();
    };

    $scope.pick = function(field) {
        $scope.only.field = field;
        $scope.limit = PAGE;
    };

    $scope.more = function() {
        $scope.limit += PAGE;
    };

    // the search text when it could be a voucher number
    $scope.searchedVoucher = function() {
        var text = ($scope.search.text || '').trim().toUpperCase();
        return /^[A-Z]+\d{3,}$/.test(text) ? text : '';
    };

    $scope.select = function(key) {
        $scope.tab = key;
        $scope.limit = PAGE;
        $scope.shown = null;
        recount();
        if (key === 'party') {
            loadSuppliers();
        }
        if (key === 'history') {
            call('history', {}, function(result) {
                angular.forEach(result.history, describe);
                $scope.history = result.history;
                recount();
            });
        }
    };

    $scope.current = function() {
        return $filter('filter')($scope.checks, { key: $scope.tab }, true)[0];
    };

    $scope.showLines = function(voucherNo) {
        call('voucherLines', { voucherNo: voucherNo }, function(result) {
            var debit = 0, credit = 0;
            angular.forEach(result.lines, function(line) {
                amounts(line);
                debit += line.bc_dr || 0;
                credit += line.bc_cr || 0;
            });
            $scope.shown = { voucherNo: voucherNo, lines: result.lines, debit: debit, credit: credit,
                    difference: Math.round((debit - credit) * 1000) / 1000 };
        });
    };

    // from the Trial Balance list to what Voucher vs Ledger says about that voucher
    $scope.compare = function(voucherNo) {
        $scope.search = { text: voucherNo, screen: '', currency: '' };
        $scope.only.field = $scope.only.problem = '';
        $scope.select('differences');
    };

    // a function, because the panel sits under ng-if and "shown = null" there would only set a local copy
    $scope.closeLines = function() {
        $scope.shown = null;
    };

    $scope.openVoucher = function(voucherNo) {
        if (voucherNo) {
            utilsService.reportVoucherPrint(voucherNo);
        }
    };

    function money(value) {
        return $filter('number')(value, 2);
    }

    /* ---------- fix history ---------- */

    var changedNames = { TC: 'TC', BC: 'USD', AED: 'Local AED', ACC: 'Account', SUB: 'Sub account', CUR: 'Currency',
            RAT: 'Exchange rate', VRT: 'Exchange rate (voucher)', VCH: 'Voucher', DAT: 'Date', NAR: 'Narration', PIN: 'Supplier invoice no' };

    // what a history row changed, with the old and new values as text
    function describe(entry) {
        var type = entry.fix_type;
        entry.changed = changedNames[type] || type;
        if (type === 'TC' || type === 'BC' || type === 'AED') {
            var ledgerUnchanged = entry.old_debit === entry.new_debit && entry.old_credit === entry.new_credit;
            if (entry.old_value && ledgerUnchanged) {
                entry.changed += ' (voucher)';
                entry.before = voucherAmounts(entry.old_value);
                entry.after = voucherAmounts(entry.new_value);
                return;
            }
            entry.changed += entry.old_value ? ' (ledger and voucher)' : ' (ledger)';
            entry.before = money(entry.old_debit) + ' Dr / ' + money(entry.old_credit) + ' Cr';
            entry.after = money(entry.new_debit) + ' Dr / ' + money(entry.new_credit) + ' Cr';
        } else if (type === 'VCH') {
            // columns that came out as they were (the AED, kept for Undo) are not shown
            var old = (entry.old_value || '').split(';'), now = (entry.new_value || '').split(';');
            var moved = old.map(function(part, i) { return i; }).filter(function(i) { return old[i] !== now[i]; });
            entry.before = voucherColumns(moved.map(function(i) { return old[i]; }).join(';'));
            entry.after = voucherColumns(moved.map(function(i) { return now[i]; }).join(';'));
        } else if (type === 'VRT') {
            // kept as "exchange_rate=3.6725"
            entry.before = text(type, (entry.old_value || '').split('=')[1]);
            entry.after = text(type, (entry.new_value || '').split('=')[1]);
        } else {
            entry.before = text(type, entry.old_value);
            entry.after = text(type, entry.new_value);
        }
    }

    // "sub_account_code=VALI0002" or several columns, as kept in the fix log
    function voucherColumns(value) {
        return (value || '').split(';').map(function(part) {
            var column = part.split('=')[0], held = part.slice(column.length + 1).replace(/%3B/g, ';').replace(/%25/g, '%') || '(blank)';
            var label = /currency/.test(column) ? 'Currency' : /rate|rate$/.test(column) ? 'Rate'
                    : /usd|^total$|^bc_amount/.test(column) ? (/credit/.test(column) ? 'USD Cr' : /debit/.test(column) ? 'USD Dr' : 'USD')
                    : /amt_aed|local_amount|^local_/.test(column) ? (/credit/.test(column) ? 'AED Cr' : /debit/.test(column) ? 'AED Dr' : 'AED')
                    : /narration/.test(column) ? 'Narration' : column === 'partyinvoice_no' ? 'Supplier invoice'
                    : column === 'sub_group_code' ? 'Group' : /^sub_|^supplier$/.test(column) ? 'Sub account'
                    : /account|acct|bank|particulars|act_name/.test(column) ? 'Account'
                    : /credit/.test(column) ? 'TC Cr' : /debit/.test(column) ? 'TC Dr' : 'TC';
            return label + ' ' + held;
        }).join(', ');
    }

    // "tc_amount=44070.0000" as kept in the fix log
    function voucherAmounts(value) {
        return value.split(';').map(function(part) {
            return money(part.split('=')[1] || 0);
        }).join(' / ');
    }

    function text(type, value) {
        if (value === null || value === undefined || value === '') {
            return '(blank)';
        }
        if (type === 'ACC') {
            return value.split('|')[0];
        }
        if (type === 'DAT') {
            return value.substring(8, 10) + '/' + value.substring(5, 7) + '/' + value.substring(0, 4);
        }
        return value;
    }

    /* ---------- fixes ---------- */

    function change(action, data) {
        call(action, data, function(result) {
            logger.logSuccess(result.message);
            if ($scope.tab === 'history') {
                $scope.select('history');
            }
            $scope.scan();
        });
    }

    function lineName(row) {
        return row.sl === 0 ? 'Header' : 'Line ' + row.sl;
    }

    function lineKey(line) {
        return { ledgerNo: line.ledger_no, voucherNo: line.voucher_no, accountHead: line.account_head };
    }

    /* ---------- voucher against ledger ---------- */

    var SIDES = { voucher: 'Voucher', ledger: 'Ledger', generic: 'Generic' };

    $scope.canTake = function(row, side) {
        return side === 'voucher' ? !!row.can_use : side === 'ledger' ? !!row.can_ledger : !!row.generic;
    };

    // clicking the chosen side again takes the choice away
    $scope.take = function(row, side) {
        row.choice = row.choice === side ? '' : side;
        row.typed = row.choice === 'generic' && row.generic_amount !== undefined ? row.generic_amount : null;
    };

    // every row that the search and filters leave, shown so far or not
    $scope.takeAll = function(side) {
        var left = 0;
        angular.forEach($scope.visible(), function(row) {
            if (side && !$scope.canTake(row, side)) {
                left++;
                return;
            }
            row.choice = '';
            if (side) {
                $scope.take(row, side);
            }
        });
        if (left) {
            logger.logError(left + ' row(s) cannot take the ' + SIDES[side] + ' value and were not changed');
        }
    };

    $scope.chosen = function() {
        return $scope.tab === 'differences' ? $scope.visible().filter(function(row) { return row.choice; }) : [];
    };

    function becomes(row) {
        var head = row.voucher_no + ', ' + lineName(row).toLowerCase() + ', ' + row.field + ': ';
        if (row.choice === 'voucher') {
            return head + 'ledger ' + row.glText + ' becomes ' + row.docText;
        }
        if (row.choice === 'ledger') {
            return head + 'voucher ' + row.docText + ' becomes ' + row.glText;
        }
        var typed = row.typed > 0 && row.typed !== row.generic_amount;
        return head + 'both become ' + (typed ? money(row.typed) + ' (typed)' : row.genericText);
    }

    $scope.saveDifferences = function(rows) {
        rows = rows.filter(function(row) { return row.choice; });
        if (!rows.length) {
            logger.logError('Choose Voucher, Ledger or Generic first');
            return;
        }
        var list = rows.slice(0, 10).map(becomes);
        if (rows.length > 10) {
            list.push('... and ' + (rows.length - 10) + ' more row(s)');
        }
        var closed = rows.filter(isClosed).length;
        if (!window.confirm('Save ' + rows.length + ' row(s)?\n\n' + list.join('\n')
                + (closed ? '\n\nCLOSED PERIOD: ' + closed + ' row(s) are dated in a period that is closed. This changes a closed year.' : ''))) {
            return;
        }
        var data = dates();
        data.lines = rows.map(function(row) {
            return { voucherNo: row.voucher_no, sl: row.sl, field: row.field, side: row.choice,
                    amount: row.choice === 'generic' && row.typed !== row.generic_amount ? row.typed : 0 };
        });
        change('fixDifferences', data);
    };

    $scope.fixLineAed = function(line) {
        if (window.confirm(line.voucher_no + ', account ' + line.account_head + '\n\nAED debit ' + money(line.aed_dr)
                + ' becomes ' + money(line.exp_dr) + '\nAED credit ' + money(line.aed_cr) + ' becomes '
                + money(line.exp_cr) + '\n\nThe ledger and the voucher are both updated. Save this correction?')) {
            change('fixLineAed', lineKey(line));
        }
    };

    $scope.fixVoucherAed = function(voucher) {
        if (window.confirm('Recalculate the AED amounts of ' + voucher.voucher_no
                + '?\n\nAED difference now: ' + money(voucher.aed_difference)
                + '\nAfterwards it will be within 1.00.\n\nThe ledger and the voucher are both updated.')) {
            change('fixVoucherAed', { voucherNo: voucher.voucher_no });
        }
    };

    // what saving a row does: the TC first, then the rate, so the voucher's AED is worked out from the new TC
    function steps(line) {
        var list = [];
        if (line.correctAmount > 0) {
            list.push({ action: 'fixLineTc', line: line, amount: line.correctAmount,
                text: 'TC ' + money(Math.abs(line.tc_dr || line.tc_cr)) + '  becomes  ' + money(line.correctAmount) + ' ' + line.currency });
        }
        if (rateRow(line) && line.newRate > 0) {
            list.push({ action: 'fixLineRate', line: line, rate: line.newRate,
                text: 'ex-rate ' + (line.conversion_rate || 'blank') + '  becomes  ' + line.newRate });
        }
        return list;
    }

    function note(line) {
        if (!line.reason || line.reason === line.autoNote) {
            var parts = [];
            if (line.correctAmount > 0) {
                parts.push('Correct TC ' + money(line.correctAmount));
            }
            if (rateRow(line) && line.newRate > 0) {
                parts.push('Ex-rate ' + line.newRate);
            }
            line.reason = line.autoNote = parts.join(', ');
        }
    }

    function warnings(lines) {
        var same = lines.filter(function(line) { return line.sameAsUsd && line.correctAmount > 0; }).length;
        var misfit = lines.filter(function(line) {
            if (!rateRow(line) || !(line.newRate > 0)) {
                return false;
            }
            var tc = line.correctAmount || Math.abs(line.tc_dr || line.tc_cr);
            var by = Math.abs(line.tc_dr ? line.bc_dr : line.bc_cr) * line.newRate;
            return tc > 0 && Math.abs(tc - by) > Math.max(1, by * 0.01);
        }).length;
        return (same ? '\n\nCHECK: ' + same + ' line(s) have a TC equal to the USD amount. The currency may be wrong, not the TC.' : '')
                + (misfit ? '\n\nCHECK: on ' + misfit + ' line(s) BC (USD) x this rate does not give the TC, so they will still be listed.' : '');
    }

    function send(step) {
        var data = lineKey(step.line);
        data.amount = step.amount;
        data.rate = step.rate;
        data.reason = step.line.reason;
        return data;
    }

    function save(lines) {
        var queue = [], list = [];
        for (var i = 0; i < lines.length; i++) {
            var line = lines[i];
            // a rate needs no explanation beyond itself; an amount does
            if (rateRow(line) && !(line.correctAmount > 0) && !line.reason) {
                note(line);
            }
            var mine = steps(line);
            if (!mine.length || !line.reason) {
                logger.logError(line.voucher_no + ': ' + (rateRow(line) ? 'enter the ex-rate' : 'enter the correct TC amount and where it comes from'));
                return;
            }
            queue = queue.concat(mine);
            list = list.concat(mine.map(function(step) { return line.voucher_no + ': ' + step.text; }));
        }
        if (list.length > 15) {
            list = list.slice(0, 15).concat('... and ' + (queue.length - 15) + ' more change(s)');
        }
        if (!window.confirm('Save ' + queue.length + ' change(s)?\n\n' + list.join('\n') + warnings(lines)
                + '\n\nThe ledger and the voucher are both updated.')) {
            return;
        }
        // one change on its own shows what the server says about it
        if (queue.length === 1) {
            change(queue[0].action, send(queue[0]));
            return;
        }
        $scope.busy = true;
        var saved = 0, failed = [], stopped = [];
        function next(i) {
            if (i === queue.length) {
                $scope.busy = false;
                if (saved) {
                    logger.logSuccess(saved + ' change(s) saved');
                }
                if (failed.length) {
                    logger.logError(failed.length + ' not saved. ' + failed.slice(0, 3).join(' | '));
                }
                $scope.scan();
                return;
            }
            var step = queue[i];
            // where the TC of a line was refused, its rate is left too
            if (stopped.indexOf(step.line) >= 0) {
                next(i + 1);
                return;
            }
            var refused = function(message) {
                failed.push(step.line.voucher_no + ': ' + message);
                stopped.push(step.line);
                next(i + 1);
            };
            $http.post('app/financeControlTower/' + step.action, send(step)).then(function(response) {
                if (response.data && response.data.success) {
                    saved++;
                    next(i + 1);
                } else {
                    refused((response.data && response.data.message) || 'not saved');
                }
            }, function() {
                refused('no answer from the server');
            });
        }
        next(0);
    }

    $scope.saveRow = function(line) {
        save([line]);
    };

    $scope.tick = function(line) {
        if (line.selected) {
            note(line);
        } else if (line.reason === line.autoNote) {
            line.reason = '';
        }
    };

    $scope.amountChanged = function(line) {
        if (line.selected) {
            note(line);
        }
    };

    function shownRows() {
        return $scope.visible().slice(0, $scope.limit);
    }

    // only ticked rows that the search and screen filter still show are saved
    $scope.ticked = function() {
        return $scope.tab === 'tc' ? shownRows().filter(function(line) { return line.selected; }) : [];
    };

    // tick-all leaves out the rows that have no figure to save
    function tickable() {
        return shownRows().filter(function(line) { return steps(line).length; });
    }

    $scope.allTicked = function() {
        var rows = tickable();
        return rows.length > 0 && rows.every(function(line) { return line.selected; });
    };

    $scope.tickAll = function() {
        var on = !$scope.allTicked();
        angular.forEach(on ? tickable() : shownRows(), function(line) {
            line.selected = on;
            $scope.tick(line);
        });
    };

    $scope.saveTicked = function() {
        save($scope.ticked());
    };

    /* ---------- supplier and bank currency ---------- */

    function preparePartyRow(line) {
        amounts(line);
        line.problem = PROBLEMS[line.party_issue];
        line.supplierText = '';
        line.supplierCode = '';
        var debit = !!line.bc_dr, bc = Math.abs(debit ? line.bc_dr : line.bc_cr);
        var aed = Math.abs(debit ? line.aed_dr : line.aed_cr);
        // a USD or AED amount is known; any other currency has to come from the bank statement
        line.known = line.account_currency === 'USD' || line.account_currency === 'AED';
        line.rightTc = line.account_currency === 'USD' ? bc
                : line.account_currency === 'AED' ? (Math.abs(aed - bc * 3.6725) <= Math.max(1, bc * 0.036725) ? aed : bc * 3.6725) : null;
        line.correctAmount = null;
    }

    var suppliersLoading = false;
    function loadSuppliers() {
        if ($scope.suppliers.length || suppliersLoading) {
            return;
        }
        suppliersLoading = true;
        $http.post('app/financeControlTower/suppliers', {}).then(function(response) {
            suppliersLoading = false;
            $scope.suppliers = (response.data && response.data.suppliers) || [];
            angular.forEach($scope.suppliers, function(supplier) {
                supplierNames[supplier.code.toUpperCase()] = supplier.name;
            });
            angular.forEach($scope.issues.party, $scope.supplierTyped);
        }, function() {
            suppliersLoading = false;
            logger.logError('The supplier list could not be loaded');
        });
    }

    // "VALI0002 - AL ITTIHAD" picked from the list, or a code typed by hand
    function codeOf(text) {
        return (text || '').split(' - ')[0].trim().toUpperCase();
    }

    $scope.supplierTyped = function(line) {
        line.supplierCode = codeOf(line.supplierText);
        line.supplierKnown = !!supplierNames[line.supplierCode];
    };

    function setSupplierOf(line, code) {
        line.supplierText = supplierNames[code] ? code + ' - ' + supplierNames[code] : code;
        $scope.supplierTyped(line);
    }

    function ready(line) {
        return line.party_issue === 'supplier' ? !!line.supplierKnown : line.known || line.correctAmount > 0;
    }

    // every row that the search and filters leave, shown so far or not
    $scope.partyTicked = function() {
        return $scope.tab === 'party' ? $scope.visible().filter(function(line) { return line.selected; }) : [];
    };

    $scope.partyAllTicked = function() {
        var rows = $scope.visible();
        return rows.length > 0 && rows.every(function(line) { return line.selected; });
    };

    $scope.partyTickAll = function() {
        var on = !$scope.partyAllTicked();
        angular.forEach($scope.visible(), function(line) {
            line.selected = on;
        });
    };

    $scope.applySupplier = function() {
        var code = codeOf($scope.bulk.supplier);
        if (!supplierNames[code]) {
            logger.logError('Choose a supplier from the list');
            return;
        }
        var rows = $scope.partyTicked().filter(function(line) { return line.party_issue === 'supplier'; });
        if (!rows.length) {
            logger.logError('Tick the lines of this supplier first');
            return;
        }
        angular.forEach(rows, function(line) {
            setSupplierOf(line, code);
        });
        logger.logSuccess(rows.length + ' line(s) filled. Check them, then Save selected.');
    };

    // the exported file, with its Supplier Code column filled in
    function readCsv(text) {
        var rows = [], row = [], value = '', quoted = false;
        for (var i = 0; i < text.length; i++) {
            var c = text.charAt(i);
            if (quoted) {
                if (c !== '"') {
                    value += c;
                } else if (text.charAt(i + 1) === '"') {
                    value += '"';
                    i++;
                } else {
                    quoted = false;
                }
            } else if (c === '"') {
                quoted = true;
            } else if (c === ',') {
                row.push(value);
                value = '';
            } else if (c === '\n' || c === '\r') {
                if (value !== '' || row.length) {
                    row.push(value);
                    rows.push(row);
                }
                row = [];
                value = '';
            } else {
                value += c;
            }
        }
        if (value !== '' || row.length) {
            row.push(value);
            rows.push(row);
        }
        return rows;
    }

    $scope.fillSuppliers = function(text) {
        var rows = readCsv(text.replace(/^\uFEFF/, ''));
        var head = (rows.shift() || []).map(function(name) { return name.trim(); });
        var voucher = head.indexOf('Voucher No.'), number = head.indexOf('Line No.'), supplier = head.indexOf('Supplier Code');
        if (voucher < 0 || number < 0 || supplier < 0) {
            logger.logError('The file needs the columns Voucher No., Line No. and Supplier Code. Use Export to get it.');
            return;
        }
        var byLine = {};
        angular.forEach($scope.issues.party, function(line) {
            if (line.party_issue === 'supplier') {
                byLine[line.voucher_no + '|' + line.sl] = line;
            }
        });
        var filled = 0, unknown = [], missing = 0;
        angular.forEach(rows, function(row) {
            var code = codeOf(row[supplier]);
            if (!code) {
                return;
            }
            var line = byLine[(row[voucher] || '').trim() + '|' + (row[number] || '').trim()];
            if (!line) {
                missing++;
            } else if (!supplierNames[code]) {
                unknown.push(code);
            } else {
                setSupplierOf(line, code);
                line.selected = true;
                filled++;
            }
        });
        if (filled) {
            logger.logSuccess(filled + ' line(s) filled and ticked. Check them, then Save selected.');
        }
        if (unknown.length || missing) {
            logger.logError((unknown.length ? unknown.length + ' with an unknown supplier code (' + unknown.slice(0, 3).join(', ') + '). ' : '')
                    + (missing ? missing + ' line(s) of the file are not in this list.' : ''));
        }
    };

    $scope.chooseSupplierFile = function() {
        var input = document.createElement('input');
        input.type = 'file';
        input.accept = '.csv';
        input.onchange = function() {
            var reader = new FileReader();
            reader.onload = function() {
                $scope.$apply(function() {
                    $scope.fillSuppliers(reader.result);
                });
            };
            if (input.files[0]) {
                reader.readAsText(input.files[0]);
            }
        };
        input.click();
    };

    // the date as yyyy-mm-dd, so it can be compared with the closed-up-to date
    function isClosed(line) {
        var part = (line.ledger_date || '').split('/');
        return !!$scope.closedUpTo && part[2] + '-' + part[1] + '-' + part[0] <= $scope.closedUpTo;
    }

    $scope.saveParty = function(rows) {
        var lines = rows.filter(ready);
        if (!lines.length) {
            logger.logError('Choose the supplier, or enter the amount, first');
            return;
        }
        var list = lines.slice(0, 10).map(function(line) {
            return line.voucher_no + ' line ' + line.sl + ': ' + (line.party_issue === 'supplier' ? 'supplier ' + line.supplierCode
                    : line.currency + ' becomes ' + line.account_currency + ' ' + money(line.known ? line.rightTc : line.correctAmount));
        });
        if (lines.length > 10) {
            list.push('... and ' + (lines.length - 10) + ' more line(s)');
        }
        var closed = lines.filter(isClosed).length;
        if (!window.confirm('Save ' + lines.length + ' line(s)?\n\n' + list.join('\n')
                + (rows.length > lines.length ? '\n\n' + (rows.length - lines.length) + ' ticked line(s) have nothing entered and are left as they are.' : '')
                + (closed ? '\n\nCLOSED PERIOD: ' + closed + ' line(s) are dated in a period that is closed. This changes a closed year.' : '')
                + '\n\nThe ledger and the voucher are both updated.')) {
            return;
        }
        change('fixParty', { lines: lines.map(function(line) {
            return { ledgerNo: line.ledger_no, voucherNo: line.voucher_no, accountHead: line.account_head,
                    supplier: line.supplierCode, amount: line.correctAmount };
        }) });
    };

    $scope.undo = function(entry) {
        if (window.confirm('Undo this fix on ' + entry.voucher_no + '? All lines changed with it go back.'
                + '\n\nOn cash, bank and purchase vouchers the database recalculates the voucher\'s own AED figure.')) {
            change('undo', { batchId: entry.batch_id });
        }
    };

    /* ---------- export ---------- */

    // heading and value of each column, per tab
    var columns = {
        tb: [['Voucher No.', 'voucher_no'], ['Date', 'ledger_date'], ['Screen', 'kind'], ['Currency', 'currencies'], ['No. of Lines', 'lines'], ['BC (USD) Debit', 'bc_debit'],
                ['BC (USD) Credit', 'bc_credit'], ['Difference (USD)', 'bc_difference'], ['Reason', 'cause']],
        differences: [['Standard Value', 'genericText'], ['Voucher No.', 'voucher_no'], ['Date', 'ledger_date'], ['Screen', 'kind'], ['Currency', 'currencies'], ['Voucher Line (0 = header)', 'sl'],
                ['Field that Differs', 'field'], ['Value in Voucher', 'doc_value'], ['Value in Ledger', 'gl_value']],
        allocation: [['Voucher No.', 'voucher_no'], ['Date', 'ledger_date'], ['Screen', 'kind'], ['Currency', 'currencies'], ['Party Code', 'party'],
                ['Account Code', 'account_head'], ['Voucher Lines', 'line_nos'], ['BC (USD) of Lines', 'line_bc'],
                ['Allocated USD', 'allocated'], ['Difference (USD)', 'difference'], ['No. of Invoices', 'invoices'],
                ['Invoices', 'invoice_list']],
        aed: [['Voucher No.', 'voucher_no'], ['Date', 'ledger_date'], ['Screen', 'kind'], ['Account Code', 'account_head'], ['Account Name', 'account_name'],
                ['Currency', 'currency'], ['TC Debit', 'tc_dr'], ['TC Credit', 'tc_cr'], ['BC (USD) Debit', 'bc_dr'], ['BC (USD) Credit', 'bc_cr'],
                ['Local Amount (AED) Debit', 'aed_dr'], ['Local Amount (AED) Credit', 'aed_cr'],
                ['Correct Local Amount (AED) Debit', 'exp_dr'], ['Correct Local Amount (AED) Credit', 'exp_cr']],
        tc: [['Voucher No.', 'voucher_no'], ['Date', 'ledger_date'], ['Screen', 'kind'], ['Account Code', 'account_head'], ['Account Name', 'account_name'],
                ['Currency', 'currency'], ['BC (USD) Debit', 'bc_dr'], ['BC (USD) Credit', 'bc_cr'], ['Posted Ex-Rate', 'conversion_rate'],
                ['TC Debit', 'tc_dr'], ['TC Credit', 'tc_cr'], ['Problem', 'problem']],
        party: [['Voucher No.', 'voucher_no'], ['Line No.', 'sl'], ['Date', 'ledger_date'], ['Account Code', 'account_head'], ['Account Name', 'account_name'],
                ['Problem', 'problem'], ['BC (USD) Debit', 'bc_dr'], ['BC (USD) Credit', 'bc_cr'], ['Currency', 'currency'], ['TC Debit', 'tc_dr'], ['TC Credit', 'tc_cr'],
                ['Narration', 'narration'], ['Supplier Code', 'supplierCode']],
        unbalancedAed: [['Voucher No.', 'voucher_no'], ['Date', 'ledger_date'], ['Screen', 'kind'], ['Currency', 'currencies'], ['No. of Lines', 'lines'],
                ['Local Amount (AED) Difference', 'aed_difference']],
        history: [['Changed On', 'fixed_at'], ['Changed By', 'fixed_by'], ['Voucher No.', 'voucher_no'], ['Screen', 'kind'], ['Currency', 'currencies'], ['Account Code', 'account_head'],
                ['What was Changed', 'changed'], ['Old Value', 'before'], ['New Value', 'after'], ['Source / Reason', 'reason'],
                ['Undone On', 'undone_at']]
    };

    function cell(value) {
        var s = value === null || value === undefined ? '' : String(value);
        // text that a spreadsheet would read as a formula is kept as text
        if (/^[=+\-@]/.test(s) && isNaN(s)) {
            s = '\'' + s;
        }
        return '"' + s.replace(/"/g, '""') + '"';
    }

    $scope.exportRows = function() {
        var cols = columns[$scope.tab];
        var lines = [cols.map(function(c) { return cell(c[0]); }).join(',')];
        angular.forEach($scope.visible(), function(row) {
            lines.push(cols.map(function(c) { return cell(row[c[1]]); }).join(','));
        });
        var file = new Blob(['﻿' + lines.join('\r\n')], { type: 'text/csv;charset=utf-8' });
        var link = document.createElement('a');
        link.href = window.URL.createObjectURL(file);
        link.download = 'ControlTower_' + $scope.tab + '.csv';
        document.body.appendChild(link);
        link.click();
        document.body.removeChild(link);
        window.URL.revokeObjectURL(link.href);
    };

    $scope.scan(true);
});
