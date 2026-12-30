'use strict';
/*
 * 2-Nov-2026: Error Log console (views/admin/auditlog/errorLogList.jsp). POST {tenant}/app/errorlog/page feeds the KPI cards, the sparkline and the master grid (server side filter /
 * sort / paging; the KPIs are computed over the filter WITHOUT the status, so they stay put when a card sets the status). A row opens the inspector (docked beside the list from 1200 px,
 * a drawer below): the list fields show at once, GET {tenant}/app/errorlog/get?id= brings the full record (stack trace, payload, user agent ...) which is cached for the next visit.
 *  - keyboard: arrows move through the list (the inspector follows after a short pause), Enter / Space opens, Esc closes and gives the focus back to the row, the tabs answer to
 *    the left / right arrows, in drawer mode Tab stays inside the drawer;
 *  - every request goes through a request slot (a newer one aborts the one in flight, an overtaken answer is ignored); own calls pass ignoreLoadingBar (the screen has skeletons);
 *  - all listeners / timers are removed with the scope; server text is escaped before it goes to a toast.
 */
app.controller('errorLogCtrl', [ '$scope', '$http', '$stateParams', '$timeout', '$q', '$window', 'logger', 'acKit', function($scope, $http, $stateParams, $timeout, $q, $window, logger, acKit) {
	// 'app/errorlog/', not the kit's $stateParams.tenantid + '/app/errorlog/':
	// this application has no tenant segment in its URLs or its states.
	var base = 'app/errorlog/';
	var pageSlot = acKit.requestSlot($q), detailSlot = acKit.requestSlot($q);
	var DEBOUNCE_DATES = 250, FOLLOW_MS = 140, CACHE_MAX = 30, TABS = [ 'overview', 'request', 'stack' ];
	var dateTimer = null, followTimer = null, cache = {}, cacheOrder = [], byId = {}, mq = null, mqHandler = null, kpiKey = '';

	var week = acKit.quickRange('7');
	$scope.theme = acKit.readTheme();
	$scope.f = { dateFrom : week.dateFrom, dateTo : week.dateTo, status : '', exceptionName : '', userId : '', endpoint : '', traceId : '', q : '' };
	$scope.range = '7';
	$scope.statusList = [ { v : '', l : 'All statuses' }, { v : '5xx', l : '5xx - server errors' }, { v : '4xx', l : '4xx - client errors' }, { v : '500', l : '500 - Internal error' },
		{ v : '400', l : '400 - Bad request' }, { v : '401', l : '401 - Unauthorized' }, { v : '403', l : '403 - Forbidden' }, { v : '404', l : '404 - Not found' }, { v : '405', l : '405 - Method not allowed' },
		{ v : '409', l : '409 - Conflict' }, { v : '422', l : '422 - Unprocessable' }, { v : '503', l : '503 - Unavailable' }, { v : '504', l : '504 - Gateway timeout' } ];
	$scope.columns = [ { key : 'occurredAt', label : 'Time' }, { key : 'httpStatus', label : 'Status' }, { key : 'exceptionClass', label : 'Exception' }, { key : 'userId', label : 'User' },
		{ key : 'endpoint', label : 'Endpoint' }, { key : 'durationMs', label : 'Duration' } ];
	$scope.activeFilters = 0;
	$scope.dateError = '';
	$scope.p = { page : 1, size : 25, pages : 1, total : 0, capped : false, sort : 'occurredAt', dir : 'desc' };
	$scope.rows = [];
	$scope.skelRows = [ 1, 2, 3, 4, 5, 6, 7, 8 ];
	$scope.kpi = null;
	$scope.busy = false;
	$scope.loaded = false;
	$scope.error = '';
	$scope.countText = '';
	$scope.exporting = false;
	$scope.num = acKit.num;

	// inspector
	$scope.selId = null;
	$scope.sel = null;
	$scope.tabId = null;
	$scope.tab = 'overview';
	$scope.detail = null;
	$scope.detailLoading = false;
	$scope.detailError = '';
	mq = $window.matchMedia ? $window.matchMedia('(min-width: 1200px)') : null;
	$scope.docked = mq ? mq.matches : true;

	function trim(v) {
		return String(v === undefined || v === null ? '' : v).trim();
	}

	function refreshDerived() {
		var f = $scope.f;
		$scope.activeFilters = (f.status ? 1 : 0) + (trim(f.exceptionName) ? 1 : 0) + (trim(f.userId) ? 1 : 0) + (trim(f.endpoint) ? 1 : 0) + (trim(f.traceId) ? 1 : 0) + (trim(f.q) ? 1 : 0);
	}

	function pageBody() {
		var f = $scope.f, p = $scope.p;
		return {
			dateFrom : f.dateFrom, dateTo : f.dateTo, status : f.status || '', exceptionName : trim(f.exceptionName), userId : trim(f.userId), endpoint : trim(f.endpoint), traceId : trim(f.traceId),
			q : trim(f.q), sort : p.sort, dir : p.dir, page : p.page, size : p.size
		};
	}

	// what the KPI cards and the chart are computed over (the filter WITHOUT the status): they stay valid while only the page, the sort or the page size change
	function kpiKeyOf(b) {
		return JSON.stringify([ b.dateFrom, b.dateTo, b.exceptionName, b.userId, b.endpoint, b.traceId, b.q ]);
	}

	function validDates() {
		var a = acKit.parseDate($scope.f.dateFrom), b = acKit.parseDate($scope.f.dateTo);
		$scope.dateError = !a || !b ? 'Enter both dates as dd/mm/yyyy.' : a > b ? 'From date is after To date.' : '';
		return !$scope.dateError;
	}

	function detectRange() {
		var keys = [ 'today', 'yesterday', '7', '30' ];
		for (var i = 0; i < keys.length; i++) {
			var r = acKit.quickRange(keys[i]);
			if (r.dateFrom === $scope.f.dateFrom && r.dateTo === $scope.f.dateTo) {
				return keys[i];
			}
		}
		return '';
	}

	function failText(res, what) {
		var d = res && res.data;
		if (d && d.success === false && d.message) {
			return d.message;
		}
		return res && res.status > 0 ? 'The server answered ' + res.status + ' for the ' + what + '.' : 'The server could not be reached.';
	}

	function scrollGridTop() {
		$timeout(function() {
			var w = document.getElementById('acGridWrap');
			if (w) {
				w.scrollTop = 0;
			}
		}, 0, false);
	}

	// the row that takes the Tab key (roving tabindex): the selected one when it is on this page, else the first
	function updateTabId() {
		$scope.tabId = byId[$scope.selId] ? $scope.selId : ($scope.rows.length ? $scope.rows[0].id : null);
	}

	$scope.rowTab = function(e) {
		return e.id === $scope.tabId ? 0 : -1;
	};

	// ------------------------------------------------------------------------------------------------------------------ list
	// opts.kpi === false: a page / sort / page-size click. The filter did not change, so the server need not count the cards and the chart again ("withKpi": false, an answer without a kpi key)
	// and they stay as they are - but only while the cards on screen were computed for exactly this filter (a filter change whose answer has not arrived yet asks for them again).
	function load(opts) {
		opts = opts || {};
		if (!validDates()) {
			return $q.when();
		}
		var t = pageSlot.begin();
		$scope.busy = true;
		$scope.error = '';
		var body = pageBody(), key = kpiKeyOf(body), wanted = body.page;
		if (opts.kpi === false && $scope.kpi && kpiKey === key) {
			body.withKpi = false;
		}
		return $http.post(base + 'page', body, { timeout : t.timeout, ignoreLoadingBar : true }).then(function(res) {
			if (!t.current()) {
				return;
			}
			t.done();
			var d = res.data;
			if (!d || d.success !== true) {
				$scope.error = failText(res, 'error log');
				$scope.busy = false;
				return;
			}
			if (d.kpi) {
				$scope.kpi = d.kpi;
				kpiKey = key;
			}
			// a page beyond the data (the list shrank since this page was opened): the server answers no rows with the exact total and pages - go to the last page
			if (!(d.rows || []).length && d.total > 0 && d.pages > 0 && wanted > d.pages && !opts.retried) {
				$scope.p.page = d.pages;
				return load({ kpi : false, retried : true });
			}
			var rows = (d.rows || []).map(acKit.prepareErrorRow);
			byId = {};
			rows.forEach(function(r) {
				byId[r.id] = r;
			});
			$scope.rows = rows;
			var p = $scope.p;
			p.page = d.page || 1;
			p.size = d.size || p.size;
			p.pages = Math.max(1, d.pages || 1);
			p.total = d.total || 0;
			p.capped = !!d.totalCapped;
			$scope.countText = (p.capped ? '100,000+' : acKit.num(p.total)) + ' error' + (p.total === 1 ? '' : 's');
			updateTabId();
			$scope.loaded = true;
			$scope.busy = false;
			scrollGridTop();
		}, function(res) {
			if (!t.current()) {
				return;
			}
			t.done();
			$scope.error = failText(res, 'error log');
			$scope.busy = false;
		});
	}

	$scope.apply = function() {
		refreshDerived();
		$scope.p.page = 1;
		load();
	};

	$scope.refresh = function() {
		load();
	};

	// page, page size and sort do not change what the cards count: they ask for the rows only
	$scope.goPage = function(n) {
		$scope.p.page = n;
		load({ kpi : false });
	};

	$scope.setSize = function(n) {
		$scope.p.size = n;
		$scope.p.page = 1;
		load({ kpi : false });
	};

	$scope.sortBy = function(key) {
		var p = $scope.p;
		if (p.sort === key) {
			p.dir = p.dir === 'asc' ? 'desc' : 'asc';
		} else {
			p.sort = key;
			p.dir = key === 'occurredAt' || key === 'durationMs' || key === 'httpStatus' ? 'desc' : 'asc';
		}
		p.page = 1;
		load({ kpi : false });
	};

	$scope.resort = function() {
		$scope.p.page = 1;
		load({ kpi : false });
	};

	$scope.sortKey = function(ev, key) {
		if (ev.keyCode === 13 || ev.keyCode === 32) {
			ev.preventDefault();
			$scope.sortBy(key);
		}
	};

	$scope.ariaSort = function(key) {
		return $scope.p.sort === key ? ($scope.p.dir === 'asc' ? 'ascending' : 'descending') : 'none';
	};

	$scope.sortIcon = function(key) {
		return $scope.p.sort === key ? ($scope.p.dir === 'asc' ? 'fa-sort-asc' : 'fa-sort-desc') : 'fa-sort';
	};

	// a KPI card sets the status filter (the cards themselves do not change: they are computed without it)
	$scope.cardStatus = function(status) {
		$scope.f.status = status;
		$scope.apply();
	};

	$scope.quick = function(key) {
		var r = acKit.quickRange(key);
		$scope.f.dateFrom = r.dateFrom;
		$scope.f.dateTo = r.dateTo;
		$scope.range = key;
	};

	$scope.resetFilters = function() {
		var r = acKit.quickRange('7');
		$scope.f = { dateFrom : r.dateFrom, dateTo : r.dateTo, status : '', exceptionName : '', userId : '', endpoint : '', traceId : '', q : '' };
		$scope.range = '7';
		$scope.dateError = '';
		$scope.apply();
	};

	// the dates changed (typed, picked or by a quick range): one reload after a short pause
	$scope.$watchGroup([ 'f.dateFrom', 'f.dateTo' ], function(now, old) {
		if (now[0] === old[0] && now[1] === old[1]) {
			return;
		}
		$scope.range = detectRange();
		$timeout.cancel(dateTimer);
		dateTimer = $timeout(function() {
			if (validDates()) {
				$scope.p.page = 1;
				load();
			}
		}, DEBOUNCE_DATES);
	});

	// ------------------------------------------------------------------------------------------------------------------ inspector
	function remember(id, detail) {
		if (!cache[id]) {
			cacheOrder.push(id);
			if (cacheOrder.length > CACHE_MAX) {
				delete cache[cacheOrder.shift()];
			}
		}
		cache[id] = detail;
	}

	function loadDetail(id) {
		$scope.detailError = '';
		if (cache[id]) {
			detailSlot.cancel();
			$scope.detail = cache[id];
			$scope.detailLoading = false;
			return;
		}
		$scope.detail = null;
		$scope.detailLoading = true;
		var t = detailSlot.begin();
		$http.get(base + 'get', { params : { id : id }, timeout : t.timeout, ignoreLoadingBar : true }).then(function(res) {
			if (!t.current()) {
				return;
			}
			t.done();
			$scope.detailLoading = false;
			var d = res.data;
			if (!d || d.success !== true || !d.error) {
				$scope.detailError = failText(res, 'error record');
				return;
			}
			var detail = acKit.prepareErrorDetail(d.error);
			remember(id, detail);
			$scope.detail = detail;
		}, function(res) {
			if (!t.current()) {
				return;
			}
			t.done();
			$scope.detailLoading = false;
			$scope.detailError = failText(res, 'error record');
		});
	}

	function focusRow(id) {
		$timeout(function() {
			var el = document.querySelector('#acGridWrap .ac-gr[data-id="' + id + '"]');
			if (el) {
				el.focus();
			}
		}, 0, false);
	}

	$scope.select = function(e) {
		$timeout.cancel(followTimer);
		$scope.selId = e.id;
		$scope.sel = e;
		updateTabId();
		loadDetail(e.id);
		if (!$scope.docked) {
			// the drawer takes the focus (Esc / the close button give it back to the row)
			$timeout(function() {
				var b = document.getElementById('acInspClose');
				if (b) {
					b.focus();
				}
			}, 30, false);
		}
	};

	$scope.closeInspector = function() {
		var id = $scope.selId;
		$timeout.cancel(followTimer);
		detailSlot.cancel();
		$scope.selId = null;
		$scope.sel = null;
		$scope.detail = null;
		$scope.detailError = '';
		$scope.detailLoading = false;
		updateTabId();
		if (id !== null) {
			focusRow(id);
		}
	};

	$scope.retryDetail = function() {
		if ($scope.selId !== null) {
			delete cache[$scope.selId];
			loadDetail($scope.selId);
		}
	};

	$scope.setTab = function(t) {
		$scope.tab = t;
	};

	// left / right arrows move between the tabs (the tab list is one stop of the Tab key)
	$scope.tabKey = function(ev) {
		var at = TABS.indexOf($scope.tab), k = ev.keyCode;
		if (k !== 37 && k !== 39) {
			return;
		}
		ev.preventDefault();
		$scope.tab = TABS[(at + (k === 39 ? 1 : TABS.length - 1)) % TABS.length];
		$timeout(function() {
			var b = document.querySelector('.ac-tab.is-active');
			if (b) {
				b.focus();
			}
		}, 0, false);
	};

	function rowElements() {
		return [].slice.call(document.querySelectorAll('#acGridWrap .ac-gr[data-id]'));
	}

	// arrows / Home / End move the focus; with the inspector docked (or open) the selection follows after a short pause, so holding an arrow key does not fire a request per row
	function moveFocus(el, key) {
		var list = rowElements(), i = list.indexOf(el);
		var next = key === 40 ? list[i + 1] : key === 38 ? list[i - 1] : key === 36 ? list[0] : list[list.length - 1];
		if (!next) {
			return;
		}
		next.focus();
		if ($scope.sel || $scope.docked) {
			var row = byId[next.getAttribute('data-id')];
			if (row) {
				$timeout.cancel(followTimer);
				$scope.selId = row.id;
				$scope.sel = row;
				updateTabId();
				$scope.detailError = '';
				if (!cache[row.id]) {
					$scope.detail = null;
					$scope.detailLoading = true;
				}
				followTimer = $timeout(function() {
					loadDetail(row.id);
				}, FOLLOW_MS);
			}
		}
	}

	$scope.rowKey = function(ev, e) {
		if (ev.target !== ev.currentTarget) {
			return;
		}
		var k = ev.keyCode;
		if (k === 13 || k === 32) {
			ev.preventDefault();
			$scope.select(e);
		} else if (k === 40 || k === 38 || k === 36 || k === 35) {
			ev.preventDefault();
			moveFocus(ev.currentTarget, k);
		}
	};

	// in drawer mode the drawer is modal: Tab / Shift+Tab cycle inside it
	$scope.inspectorKey = function(ev) {
		if ($scope.docked || ev.keyCode !== 9) {
			return;
		}
		var box = document.getElementById('acInspector');
		var items = [].slice.call(box.querySelectorAll('button:not(:disabled), a[href], input:not(:disabled), select:not(:disabled), [tabindex="0"]')).filter(function(el) {
			return el.offsetParent !== null;
		});
		if (!items.length) {
			return;
		}
		var first = items[0], last = items[items.length - 1];
		if (ev.shiftKey && document.activeElement === first) {
			ev.preventDefault();
			last.focus();
		} else if (!ev.shiftKey && document.activeElement === last) {
			ev.preventDefault();
			first.focus();
		}
	};

	// Esc closes the inspector (a search box that still has text keeps its own Esc: it clears itself first)
	acKit.listen($scope, document, 'keydown', function(ev) {
		if (ev.keyCode !== 27 || !$scope.sel || ev.defaultPrevented) {
			return;
		}
		var t = ev.target;
		if (t && t.tagName === 'INPUT' && t.type === 'search' && t.value) {
			return;
		}
		$scope.$apply(function() {
			$scope.closeInspector();
		});
	});

	// the drawer is modal: a focus that lands outside it (a script, a Tab that left the last control, a click on the page header) goes back to the close button
	acKit.listen($scope, document, 'focusin', function(ev) {
		if ($scope.docked || !$scope.sel) {
			return;
		}
		var box = document.getElementById('acInspector'), close = document.getElementById('acInspClose');
		if (box && close && !box.contains(ev.target)) {
			close.focus();
		}
	});

	// docked (>= 1200 px) or drawer: leaving the docked layout closes the inspector instead of throwing a modal drawer over the page
	if (mq) {
		mqHandler = function(ev) {
			$scope.$applyAsync(function() {
				$scope.docked = ev.matches;
				if (!ev.matches && $scope.sel) {
					$scope.closeInspector();
				}
			});
		};
		if (mq.addEventListener) {
			mq.addEventListener('change', mqHandler);
		} else {
			mq.addListener(mqHandler);
		}
	}

	// ------------------------------------------------------------------------------------------------------------------ export + theme
	function errorOf(buf, fallback) {
		try {
			var o = JSON.parse(new $window.TextDecoder('utf-8').decode(new Uint8Array(buf)));
			return (o && o.message) || fallback;
		} catch (e) {
			return fallback;
		}
	}

	$scope.exportXlsx = function() {
		if ($scope.exporting || !validDates()) {
			return;
		}
		var body = pageBody();
		delete body.page;
		delete body.size;
		$scope.exporting = true;
		$http.post(base + 'export', body, { responseType : 'arraybuffer', ignoreLoadingBar : true }).then(function(res) {
			var type = String(res.headers('Content-Type') || '').toLowerCase();
			if (type.indexOf('application/json') >= 0) {
				logger.logError(acKit.escapeHtml(errorOf(res.data, 'The export was refused.')));
				return;
			}
			acKit.saveBlob(new $window.Blob([ res.data ], { type : type || 'application/octet-stream' }), acKit.fileNameOf(res.headers('Content-Disposition'), 'ErrorLog_' + acKit.stamp() + '.xlsx'));
		}, function(res) {
			logger.logError(acKit.escapeHtml(errorOf(res.data, res.status > 0 ? 'The export failed (HTTP ' + res.status + ').' : 'The server could not be reached.')));
		})['finally'](function() {
			$scope.exporting = false;
		});
	};

	$scope.toggleTheme = function() {
		$scope.theme = $scope.theme === 'dark' ? 'light' : 'dark';
		acKit.writeTheme($scope.theme);
	};

	$scope.$on('$destroy', function() {
		$timeout.cancel(dateTimer);
		$timeout.cancel(followTimer);
		pageSlot.cancel();
		detailSlot.cancel();
		if (mq && mqHandler) {
			if (mq.removeEventListener) {
				mq.removeEventListener('change', mqHandler);
			} else {
				mq.removeListener(mqHandler);
			}
		}
	});

	load();
} ]);
