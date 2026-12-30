'use strict';
/**
 * Express Sync (26-Nov-2026): ONE Ocean single invoice and its approved credit notes to Marsa Express.
 *
 * <express-sync-button invoice-no="..."> on the single invoice view opens the screen for that invoice; the screen can
 * also be opened from the menu and given an invoice number. Check and Sync always act on the invoice that is shown,
 * never on whatever is typed in the box since. The server decides every right and rule again.
 */
app.directive('expressSyncButton', ['$http', '$state', function($http, $state) {
	return {
		restrict : 'E',
		scope : {
			invoiceNo : '='
		},
		template : '<button class="btn btn-info" type="button" ng-if="show" ng-click="open()">'
				+ '<i class="fa fa-exchange"></i> Sync to Express</button>',
		link : function(scope) {
			scope.show = false;
			scope.$watch('invoiceNo', function(no) {
				scope.show = false;
				if (!no) {
					return;
				}
				$http.get('app/expresssync/button', {
					params : {
						invoiceNo : no
					}
				}).success(function(data) {
					scope.show = !!(data && data.success && data.show) && scope.invoiceNo === no;
				});
			});
			scope.open = function() {
				$state.go('app.finance.invoice.expresssync', {
					invoiceNo : scope.invoiceNo
				});
			};
		}
	};
}]);

app.controller('expressSyncCtrl', ['$scope', '$http', '$state', '$stateParams', '$window', 'logger',
		function($scope, $http, $state, $stateParams, $window, logger) {

	$scope.form = {
		invoiceNo : $stateParams.invoiceNo || ''
	};
	$scope.data = null;
	$scope.documents = [];
	$scope.busy = false;
	$scope.resultTitle = '';

	function shownNo() {
		return $scope.data && $scope.data.invoice ? $scope.data.invoice.docNo : '';
	}

	function show(data) {
		$scope.data = data;
		$scope.documents = data && data.invoice ? [ data.invoice ].concat(data.creditNotes || []) : [];
	}

	function request(method, url, invoiceNo, busyText, done) {
		if ($scope.busy) {
			return;
		}
		$scope.busy = true;
		$scope.busyText = busyText;
		$http({
			method : method,
			url : url,
			params : {
				invoiceNo : invoiceNo
			}
		}).success(function(data) {
			$scope.busy = false;
			show(data);
			if (!data.success) {
				logger.logError(data.message || 'The request failed.');
			} else if (done) {
				done(data);
			}
		}).error(function() {
			$scope.busy = false;
			logger.logError('The Ocean server did not answer. Load the invoice again to see what was saved.');
		});
	}

	$scope.load = function() {
		var no = ($scope.form.invoiceNo || '').trim().toUpperCase();
		if (!no) {
			logger.logError('Enter an invoice number.');
			return;
		}
		$scope.form.invoiceNo = no;
		$scope.resultTitle = '';
		show(null);
		request('GET', 'app/expresssync/view', no, 'Reading ' + no + ' ...');
	};

	$scope.check = function() {
		var no = shownNo();
		$scope.resultTitle = 'Check result (nothing was saved)';
		request('POST', 'app/expresssync/check', no, 'Checking ' + no + ' with Express (nothing is saved) ...', function(data) {
			summarise(data.results || [], 'Check');
		});
	};

	$scope.sync = function() {
		var no = shownNo();
		if (!$window.confirm('Sync invoice ' + no + ' and its approved credit notes to Marsa Express?\n'
				+ 'Express posts them to its ledger.')) {
			return;
		}
		$scope.resultTitle = 'Sync result';
		request('POST', 'app/expresssync/sync', no, 'Syncing ' + no + ' to Express ...', function(data) {
			summarise(data.results || [], 'Sync');
		});
	};

	function summarise(results, what) {
		var bad = results.filter(function(r) {
			return r.status === 'FAILED' || r.status === 'ERROR' || r.status === 'NOT_ELIGIBLE';
		});
		if (bad.length) {
			logger.logError(what + ' finished: ' + bad.length + ' document(s) not accepted. See the reasons below.');
		} else if (what === 'Sync') {
			logger.logSuccess('Sync finished. See the result below.');
		} else {
			logger.logSuccess('Check finished: no problem found.');
		}
	}

	$scope.back = function() {
		var no = shownNo() || $stateParams.invoiceNo;
		if (no) {
			$state.go('app.finance.invoice.viewsingleinvoice', {
				invoiceNo : no
			});
		} else {
			$state.go('app.finance.invoice.view');
		}
	};

	$scope.lines = function(text) {
		return text ? String(text).split('\n') : [];
	};

	var CLASSES = {
		'Success' : 'label-success', 'SUCCESS' : 'label-success',
		'Posted' : 'label-success', 'Approved' : 'label-success',
		'ALREADY_SYNCED' : 'label-info', 'CHECKED' : 'label-primary',
		'Failed' : 'label-danger', 'FAILED' : 'label-danger', 'ERROR' : 'label-danger', 'NOT_ELIGIBLE' : 'label-danger',
		'Not posted' : 'label-danger', 'Rejected' : 'label-danger', 'Missing in Express' : 'label-danger',
		'Pending approval' : 'label-warning', 'Approval not completed' : 'label-warning', 'Approved (lines not found)' : 'label-warning',
		'Reversed in Express' : 'label-warning'
	};

	$scope.labelClass = function(status) {
		return CLASSES[status] || 'label-default';
	};

	var RESULT_TEXT = {
		'SUCCESS' : 'Success', 'ALREADY_SYNCED' : 'Already synced', 'CHECKED' : 'Check passed', 'FAILED' : 'Failed',
		'ERROR' : 'Error', 'NOT_ELIGIBLE' : 'Not eligible', 'SKIPPED' : 'Not synced'
	};

	$scope.resultText = function(status) {
		return RESULT_TEXT[status] || status;
	};

	if ($scope.form.invoiceNo) {
		$scope.load();
	}
}]);
