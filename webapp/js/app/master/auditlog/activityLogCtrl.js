'use strict';
/*
 * 2-Nov-2026: Audit Log console (views/admin/auditlog/ActivityLogList.jsp). Three views on one data model:
 *  - Table:    POST {tenant}/app/activitylog/page  (server side filter / sort / paging, stats only when the filter changed), live tail, Excel export
 *  - Timeline: POST {tenant}/app/activitylog/timeline - the events of one user, grouped into sessions by acKit.buildSessions (chain of screens)
 *  - Flow:     the same sessions drawn as an SVG snake (<ac-flow-chart>)
 *  GET {tenant}/app/activitylog/users feeds the user picker.
 * Smoothness rules: every request goes through a request slot (a newer request aborts the one in flight and an overtaken answer is ignored), text inputs are debounced
 * by ng-model-options, row cells are bound once (::), heavy parts are ng-if'd, listeners / timers are removed with the scope. Own calls pass ignoreLoadingBar: the console shows
 * its own skeletons. Server text is escaped before it goes to a toast (toastr writes HTML).
 */
app.controller('activityLogCtrl', [ '$scope', '$http', '$stateParams', '$timeout', '$q', 'logger', 'acKit', function($scope, $http, $stateParams, $timeout, $q, logger, acKit) {
	// 'app/activitylog/', not the kit's $stateParams.tenantid + '/app/activitylog/':
	// this project has no tenant segment in its URLs or its states, and every
	// other $http call here is relative in exactly this way.
	var base = 'app/activitylog/';
	var pageSlot = acKit.requestSlot($q), tlSlot = acKit.requestSlot($q), userSlot = acKit.requestSlot($q);
	var DEBOUNCE_DATES = 250, LIVE_MS = 10000, FIRST_OPEN = 3, STEPS_FIRST = 60, EVENTS_FIRST = 8;
	var liveTimer = null, dateTimer = null, tableKey = '';

	var today = acKit.quickRange('today');
	$scope.theme = acKit.readTheme();
	$scope.view = 'table';
	$scope.f = { dateFrom : today.dateFrom, dateTo : today.dateTo, userId : '', types : {}, action : '', formName : '', recordKey : '', status : '', q : '' };
	$scope.range = 'today';
	$scope.typeList = acKit.EVENT_TYPES.map(function(k) {
		var m = acKit.eventMeta(k);
		return { key : k, label : m.label, icon : m.icon, tone : m.tone };
	});
	$scope.actionList = acKit.ACTION_LIST;
	$scope.typesCount = 0;
	$scope.activeFilters = 0;
	$scope.dateError = '';
	$scope.users = [];
	$scope.topUsers = [];
	$scope.columns = [ { key : 'dateTime', label : 'Time' }, { key : 'userId', label : 'User' }, { key : 'eventType', label : 'Event' }, { key : 'action', label : 'Action' },
		{ key : 'formName', label : 'Screen' }, { key : 'recordKey', label : 'Record' }, { key : 'status', label : 'Status' }, { key : 'ipAddress', label : 'IP' } ];

	// ------------------------------------------------------------------------------------------------------------------ table state
	$scope.p = { page : 1, size : 25, pages : 1, total : 0, capped : false, sort : 'dateTime', dir : 'desc' };
	$scope.rows = [];
	$scope.skelRows = [ 1, 2, 3, 4, 5, 6, 7, 8 ];
	$scope.busy = false;
	$scope.loaded = false;
	$scope.error = '';
	$scope.openId = null;
	$scope.live = false;
	$scope.exporting = false;
	$scope.stats = null;
	$scope.countText = '';
	$scope.tiles = [
		{ key : 'events', label : 'Events', icon : 'fa-bolt', tone : 'view', value : '0', hint : 'Show every event of this date range' },
		{ key : 'users', label : 'Users', icon : 'fa-users', tone : 'select', value : '0', hint : 'Open the user timeline' },
		{ key : 'writes', label : 'Writes', icon : 'fa-pencil', tone : 'write', value : '0', hint : 'Show only saves (add, update, delete ...)' },
		{ key : 'failed', label : 'Failed', icon : 'fa-exclamation-triangle', tone : 'bad', value : '0', hint : 'Show only failed events' },
		{ key : 'logins', label : 'Logins', icon : 'fa-sign-in', tone : 'login', value : '0', hint : 'Show only sign-ins' }
	];

	$scope.num = acKit.num;
	$scope.duration = acKit.duration;
	$scope.hue = acKit.hueIndex;
	$scope.initials = acKit.initials;

	function trim(v) {
		return String(v === undefined || v === null ? '' : v).trim();
	}

	function selectedTypes() {
		return acKit.EVENT_TYPES.filter(function(k) {
			return $scope.f.types[k];
		});
	}

	function refreshDerived() {
		var f = $scope.f;
		$scope.typesCount = selectedTypes().length;
		$scope.activeFilters = (f.userId ? 1 : 0) + ($scope.typesCount ? 1 : 0) + (f.action ? 1 : 0) + (trim(f.formName) ? 1 : 0) + (trim(f.recordKey) ? 1 : 0) + (f.status ? 1 : 0) + (trim(f.q) ? 1 : 0);
	}

	function pageBody(withStats) {
		var f = $scope.f, p = $scope.p;
		return {
			dateFrom : f.dateFrom, dateTo : f.dateTo, userId : f.userId || '', eventTypes : selectedTypes(), action : f.action || '', formName : trim(f.formName), recordKey : trim(f.recordKey),
			status : f.status || '', q : trim(f.q), sort : p.sort, dir : p.dir, page : p.page, size : p.size, withStats : !!withStats
		};
	}

	function filterKey() {
		var b = pageBody(false);
		return JSON.stringify([ b.dateFrom, b.dateTo, b.userId, b.eventTypes, b.action, b.formName, b.recordKey, b.status, b.q ]);
	}

	// both dates must be dd/mm/yyyy and From must not be after To; otherwise no request goes out and the filter says why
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

	// ------------------------------------------------------------------------------------------------------------------ table load
	function setStats(s) {
		$scope.stats = s;
		$scope.tiles.forEach(function(t) {
			t.value = acKit.num(s[t.key]);
		});
	}

	function load(withStats, opts) {
		opts = opts || {};
		if (!validDates()) {
			return $q.when();
		}
		var t = pageSlot.begin(), wanted = $scope.p.page;
		$scope.busy = true;
		$scope.error = '';
		tableKey = filterKey();
		return $http.post(base + 'page', pageBody(withStats), { timeout : t.timeout, ignoreLoadingBar : true }).then(function(res) {
			if (!t.current()) {
				return;
			}
			t.done();
			var d = res.data;
			if (!d || d.success !== true) {
				$scope.error = failText(res, 'audit log');
				$scope.busy = false;
				return;
			}
			// a page beyond the data (the list shrank since this page was opened): the server answers no rows with the exact total and pages - go to the last page
			if (!(d.rows || []).length && d.total > 0 && d.pages > 0 && wanted > d.pages && !opts.retried) {
				if (d.stats) {
					setStats(d.stats);
				}
				$scope.p.page = d.pages;
				return load(false, { live : opts.live, retried : true });
			}
			var known = {};
			$scope.rows.forEach(function(r) {
				known[r.id] = true;
			});
			var rows = (d.rows || []).map(acKit.prepareAuditRow);
			if (opts.live) {
				rows.forEach(function(r) {
					r.ui.fresh = !known[r.id];
				});
			}
			$scope.rows = rows;
			var p = $scope.p;
			p.page = d.page || 1;
			p.size = d.size || p.size;
			p.pages = Math.max(1, d.pages || 1);
			p.total = d.total || 0;
			p.capped = !!d.totalCapped;
			$scope.countText = (p.capped ? '100,000+' : acKit.num(p.total)) + ' event' + (p.total === 1 ? '' : 's');
			if (d.stats) {
				setStats(d.stats);
			}
			$scope.loaded = true;
			$scope.busy = false;
			if (!opts.live) {
				scrollGridTop();
			}
		}, function(res) {
			if (!t.current()) {
				return;
			}
			t.done();
			$scope.error = failText(res, 'audit log');
			$scope.busy = false;
		});
	}

	// the filter changed: back to page 1, new stats
	$scope.apply = function() {
		refreshDerived();
		if ($scope.view === 'table') {
			$scope.p.page = 1;
			load(true);
		}
	};

	$scope.refresh = function() {
		load(true);
	};

	$scope.goPage = function(n) {
		$scope.p.page = n;
		load(false);
	};

	$scope.setSize = function(n) {
		$scope.p.size = n;
		$scope.p.page = 1;
		load(false);
	};

	$scope.sortBy = function(key) {
		var p = $scope.p;
		if (p.sort === key) {
			p.dir = p.dir === 'asc' ? 'desc' : 'asc';
		} else {
			p.sort = key;
			p.dir = key === 'dateTime' ? 'desc' : 'asc';
		}
		p.page = 1;
		load(false);
	};

	// the "Sort" select of the small layouts
	$scope.resort = function() {
		$scope.p.page = 1;
		load(false);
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

	// ------------------------------------------------------------------------------------------------------------------ filters
	$scope.toggleType = function(key) {
		$scope.f.types[key] = !$scope.f.types[key];
		$scope.apply();
	};

	$scope.clearTypes = function() {
		$scope.f.types = {};
		$scope.apply();
	};

	$scope.quick = function(key) {
		var r = acKit.quickRange(key);
		$scope.f.dateFrom = r.dateFrom;
		$scope.f.dateTo = r.dateTo;
		$scope.range = key;
	};

	$scope.resetFilters = function() {
		var r = acKit.quickRange('today');
		$scope.f = { dateFrom : r.dateFrom, dateTo : r.dateTo, userId : '', types : {}, action : '', formName : '', recordKey : '', status : '', q : '' };
		$scope.range = 'today';
		$scope.dateError = '';
		refreshDerived();
		loadUsers();
		$scope.reloadView();
	};

	$scope.onUser = function() {
		refreshDerived();
		$scope.reloadView();
	};

	$scope.filterRecord = function(key) {
		$scope.f.recordKey = key;
		$scope.apply();
	};

	$scope.tileClick = function(t) {
		var f = $scope.f;
		if (t.key === 'users') {
			$scope.setView('timeline');
			return;
		}
		f.types = t.key === 'writes' ? { WRITE : true } : t.key === 'logins' ? { LOGIN : true } : {};
		f.status = t.key === 'failed' ? 'FAILED' : t.key === 'events' ? '' : f.status;
		$scope.apply();
	};

	// whichever view is on screen reloads (table: page 1 + stats, timeline / flow: the user's sessions)
	$scope.reloadView = function() {
		if ($scope.view === 'table') {
			$scope.p.page = 1;
			load(true);
		} else {
			$scope.loadTimeline(false);
		}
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
				loadUsers();
				$scope.reloadView();
			}
		}, DEBOUNCE_DATES);
	});

	function loadUsers() {
		var t = userSlot.begin(), f = $scope.f;
		return $http.get(base + 'users', { params : { dateFrom : f.dateFrom, dateTo : f.dateTo }, timeout : t.timeout, ignoreLoadingBar : true }).then(function(res) {
			if (!t.current()) {
				return;
			}
			t.done();
			var list = res.data && res.data.success ? (res.data.users || []) : [];
			// the picked user stays in the list even when this range has no events of his
			if ($scope.f.userId && !list.some(function(u) {
				return u.id === $scope.f.userId;
			})) {
				list.unshift({ id : $scope.f.userId, name : $scope.tl.userName || $scope.f.userId, events : 0 });
			}
			// a name is null for a typed user name that does not exist (failed sign-ins): the id stands for it
			list.forEach(function(u) {
				u.label = (u.name ? u.name + ' (' + u.id + ')' : u.id) + ' - ' + acKit.num(u.events);
			});
			$scope.users = list;
			$scope.topUsers = list.filter(function(u) {
				return u.events > 0;
			}).slice(0, 8);
		}, function() {
			t.done();
		});
	}

	// ------------------------------------------------------------------------------------------------------------------ row details
	$scope.toggleRow = function(r) {
		$scope.openId = $scope.openId === r.id ? null : r.id;
		if ($scope.openId && !r.ui.os) {
			r.ui.os = acKit.browserOs(r.userAgent);
		}
	};

	function siblingRow(el, dir) {
		for (var s = dir > 0 ? el.nextElementSibling : el.previousElementSibling; s; s = dir > 0 ? s.nextElementSibling : s.previousElementSibling) {
			if (s.classList.contains('ac-gr') && !s.classList.contains('ac-gr--skel')) {
				return s;
			}
		}
		return null;
	}

	$scope.rowKey = function(ev, r) {
		if (ev.target !== ev.currentTarget) {
			return;
		}
		if (ev.keyCode === 13 || ev.keyCode === 32) {
			ev.preventDefault();
			$scope.toggleRow(r);
		} else if (ev.keyCode === 40 || ev.keyCode === 38) {
			ev.preventDefault();
			var next = siblingRow(ev.currentTarget, ev.keyCode === 40 ? 1 : -1);
			if (next) {
				next.focus();
			}
		}
	};

	// the row as the server sent it (without the view model)
	$scope.rowJson = function(r) {
		var o = {};
		Object.keys(r).forEach(function(k) {
			if (k !== 'ui') {
				o[k] = r[k];
			}
		});
		return JSON.stringify(o, null, 2);
	};

	// ------------------------------------------------------------------------------------------------------------------ live tail
	function scheduleLive() {
		$timeout.cancel(liveTimer);
		if (!$scope.live) {
			return;
		}
		liveTimer = $timeout(function() {
			if (!$scope.live || $scope.view !== 'table') {
				scheduleLive();
				return;
			}
			if (document.hidden) {
				scheduleLive();
				return;
			}
			load(false, { live : true }).then(scheduleLive);
		}, LIVE_MS);
	}

	$scope.toggleLive = function() {
		$scope.live = !$scope.live;
		if ($scope.live) {
			var p = $scope.p;
			if (p.page !== 1 || p.sort !== 'dateTime' || p.dir !== 'desc') {
				p.page = 1;
				p.sort = 'dateTime';
				p.dir = 'desc';
				load(true);
			}
		}
		scheduleLive();
		acKit.announce(document.querySelector('.ac-root'), $scope.live ? 'Live tail on: the newest page reloads every 10 seconds' : 'Live tail off');
	};

	// ------------------------------------------------------------------------------------------------------------------ export
	function bytesToText(buf) {
		try {
			return new window.TextDecoder('utf-8').decode(new Uint8Array(buf));
		} catch (e) {
			return '';
		}
	}

	function errorOf(buf, fallback) {
		try {
			var o = JSON.parse(bytesToText(buf));
			return (o && o.message) || fallback;
		} catch (e) {
			return fallback;
		}
	}

	$scope.exportXlsx = function() {
		if ($scope.exporting) {
			return;
		}
		if (!validDates()) {
			return;
		}
		var body = pageBody(false);
		delete body.page;
		delete body.size;
		delete body.withStats;
		$scope.exporting = true;
		$http.post(base + 'export', body, { responseType : 'arraybuffer', ignoreLoadingBar : true }).then(function(res) {
			var type = String(res.headers('Content-Type') || '').toLowerCase();
			if (type.indexOf('application/json') >= 0) {
				logger.logError(acKit.escapeHtml(errorOf(res.data, 'The export was refused.')));
				return;
			}
			acKit.saveBlob(new window.Blob([ res.data ], { type : type || 'application/octet-stream' }), acKit.fileNameOf(res.headers('Content-Disposition'), 'AuditLog_' + acKit.stamp() + '.xlsx'));
		}, function(res) {
			logger.logError(acKit.escapeHtml(errorOf(res.data, res.status > 0 ? 'The export failed (HTTP ' + res.status + ').' : 'The server could not be reached.')));
		})['finally'](function() {
			$scope.exporting = false;
		});
	};

	// ------------------------------------------------------------------------------------------------------------------ timeline + flow
	$scope.tl = { userId : '', userName : '', hue : 0, initials : '', loading : false, error : '', sessions : [], shown : [], summary : null, truncated : false, limit : 0, countText : '', newestFirst : true, key : '' };

	function resetTimeline() {
		var tl = $scope.tl;
		tl.sessions = [];
		tl.shown = [];
		tl.summary = null;
		tl.error = '';
		tl.truncated = false;
		tl.countText = '';
		tl.key = '';
	}

	function stepIcon(kind) {
		return kind === 'login' ? 'fa-sign-in' : kind === 'logout' ? 'fa-sign-out' : 'fa-eye';
	}

	function chipText(e) {
		if (e.eventType === 'WRITE') {
			return (e.ui.action || 'Save') + (e.recordKey ? ' ' + e.recordKey : '');
		}
		return acKit.cut(e.ui.what || e.ui.meta.label, 40);
	}

	function chipTip(e) {
		return e.ui.time + '  ' + e.ui.meta.label + (e.ui.action ? ' ' + e.ui.action : '') + (e.ui.what ? ': ' + e.ui.what : '') + (e.recordKey ? '  [' + e.recordKey + ']' : '') + (e.ui.failed ? '  - FAILED' : '');
	}

	function decorate(sessions) {
		sessions.forEach(function(s, i) {
			var d = acKit.splitStamp(s.endText), a = acKit.splitStamp(s.startText);
			s.no = i + 1;
			s.ua = acKit.browserOs(s.userAgent);
			s.endClock = d.date && d.date !== a.date ? d.date + ' ' + d.time : d.time;
			s.open = false;
			s.steps.forEach(function(st) {
				st.icon = stepIcon(st.kind);
				st.events.forEach(function(e) {
					e.ui.chip = chipText(e);
					e.ui.tip = chipTip(e);
				});
				st.evShown = st.events.slice(0, EVENTS_FIRST);
			});
			s.stepsShown = s.steps.slice(0, STEPS_FIRST);
		});
	}

	function orderSessions(keepOpen) {
		var tl = $scope.tl, list = tl.sessions.slice();
		if (tl.newestFirst) {
			list.reverse();
		}
		tl.shown = list;
		if (!keepOpen) {
			list.forEach(function(s, i) {
				s.open = i < FIRST_OPEN;
			});
		}
	}

	$scope.loadTimeline = function(force) {
		var tl = $scope.tl, f = $scope.f;
		tl.userId = f.userId || '';
		if (!tl.userId) {
			tlSlot.cancel();
			tl.loading = false;
			resetTimeline();
			return;
		}
		if (!validDates()) {
			return;
		}
		var key = tl.userId + '|' + f.dateFrom + '|' + f.dateTo;
		if (!force && key === tl.key && tl.sessions.length) {
			return;
		}
		var u = $scope.users.filter(function(x) {
			return x.id === tl.userId;
		})[0];
		tl.userName = (u && u.name) || tl.userId;       // a typed user name that does not exist (failed sign-ins) has no name
		tl.hue = acKit.hueIndex(tl.userId);
		tl.initials = acKit.initials(tl.userName);
		var t = tlSlot.begin();
		tl.loading = true;
		tl.error = '';
		$http.post(base + 'timeline', { userId : tl.userId, dateFrom : f.dateFrom, dateTo : f.dateTo }, { timeout : t.timeout, ignoreLoadingBar : true }).then(function(res) {
			if (!t.current()) {
				return;
			}
			t.done();
			tl.loading = false;
			var d = res.data;
			if (!d || d.success !== true) {
				resetTimeline();
				tl.error = failText(res, 'timeline');
				return;
			}
			var rows = (d.rows || []).map(acKit.prepareAuditRow);
			if (rows.length && rows[0].userName) {
				tl.userName = rows[0].userName;
				tl.initials = acKit.initials(tl.userName);
			}
			var sessions = acKit.buildSessions(rows);
			decorate(sessions);
			tl.sessions = sessions;
			tl.summary = acKit.summarize(sessions);
			tl.truncated = !!d.truncated;
			tl.limit = d.limit || rows.length;
			tl.key = key;
			tl.countText = sessions.length ? sessions.length + ' session' + (sessions.length === 1 ? '' : 's') + ' \u00b7 ' + acKit.num(rows.length) + ' events' : '';
			orderSessions(false);
		}, function(res) {
			if (!t.current()) {
				return;
			}
			t.done();
			tl.loading = false;
			resetTimeline();
			tl.error = failText(res, 'timeline');
		});
	};

	$scope.pickUser = function(id) {
		$scope.f.userId = id;
		$scope.onUser();
	};

	$scope.openTimeline = function(userId) {
		if (!userId) {
			return;               // a failed sign-in of an unknown user has no user id: there is no timeline to open
		}
		$scope.f.userId = userId;
		refreshDerived();
		$scope.setView('timeline');
	};

	$scope.tlOrderToggle = function() {
		$scope.tl.newestFirst = !$scope.tl.newestFirst;
		orderSessions(true);
	};

	$scope.expandSessions = function(open) {
		$scope.tl.shown.forEach(function(s) {
			s.open = open;
		});
	};

	$scope.moreSteps = function(s) {
		s.stepsShown = s.steps;
	};

	$scope.moreEvents = function(st) {
		st.evShown = st.events;
	};

	$scope.sessionKey = function(ev, s) {
		if (ev.target === ev.currentTarget && (ev.keyCode === 13 || ev.keyCode === 32)) {
			ev.preventDefault();
			s.open = !s.open;
		}
	};

	$scope.setView = function(v) {
		if ($scope.view === v) {
			return;
		}
		$scope.view = v;
		if (v === 'table') {
			if (tableKey !== filterKey() || !$scope.loaded) {
				$scope.p.page = 1;
				load(true);
			}
		} else {
			$scope.loadTimeline(false);
		}
	};

	$scope.toggleTheme = function() {
		$scope.theme = $scope.theme === 'dark' ? 'light' : 'dark';
		acKit.writeTheme($scope.theme);
	};

	$scope.$on('$destroy', function() {
		$timeout.cancel(liveTimer);
		$timeout.cancel(dateTimer);
		pageSlot.cancel();
		tlSlot.cancel();
		userSlot.cancel();
	});

	loadUsers();
	load(true);
} ]);
