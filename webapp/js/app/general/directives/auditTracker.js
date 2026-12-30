'use strict';
/*
 * 2-Nov-2026: browser side of the Audit Log (views/admin/auditlog/ActivityLogList.jsp). Loaded by views/templates/index.jsp right after localCurrency.js.
 *
 *  1. Screen headers: every same-origin API call ({tenant}/app/... and {tenant}/api/...) carries X-Screen-Route / -State / -Template / -Title (URI encoded), so the server can
 *     name the screen of a WRITE event and of an error row. Never on the audit / error log calls themselves, on templates, scripts or third-party URLs.
 *  2. UI events: a VIEW on every screen change, a CLICK on buttons / links that act, a SELECT when a dropdown value is picked. They are collected in a small queue and
 *     sent in batches to {tenant}/app/activitylog/track - NOT through $http (that would flash the loading bar and start a digest for every click).
 *     Batches go out 2.5 s after the last event, at 20 events (so a call never holds more than the 50 the server takes), and when the page is hidden or left (navigator.sendBeacon, so the
 *     last events survive a closing tab).
 *     Timed batches use a plain XMLHttpRequest: only its answer can say "throttled" (the server accepts 300 events a minute per session) and then the tracker is quiet for 60 s.
 *  3. The tracker never throws into the page and never prevents or stops an event: listeners are passive, every handler is wrapped, failures are dropped silently.
 *
 * What is recorded as a CLICK: the nearest button, a[ng-click], a[ui-sref], [ng-click], .btn, input[type=button|submit] or [data-audit] element. Label = data-audit, aria-label, title,
 * its own text (60 characters at most; a record number alone gives way to the function name), the ng-click function name, or the icon ("fa-trash-o" = "delete"). The record key is the
 * first argument of the ng-click call when it is a string / number literal or a plain property path of the element's scope (no function call is ever evaluated) and looks like
 * an id. Not recorded: pagination, table header sorting, date pickers, the mega menu (a menu click already is a VIEW), anything inside .no-audit, disabled controls, and
 * the same click twice within 700 ms.
 */
(function(angular, window, document) {
	if (!angular || window.__acTrackerLoaded) {
		return;
	}
	window.__acTrackerLoaded = true;

	var IDLE_MS = 2500, MAX_WAIT_MS = 10000, FLUSH_AT = 20, PAUSE_MS = 60000, SAME_CLICK_MS = 700;
	var CLICKABLE = 'button, a[ng-click], a[data-ng-click], a[data-ui-sref], a[ui-sref], [ng-click], [data-ng-click], .btn, input[type=button], input[type=submit], [data-audit]';
	// pagination, header sorting, date pickers, the mega menu and the console's own controls: not business actions
	var IGNORED = '.no-audit, .pagination, .ln-pg, [st-pagination], th[st-sort], [st-sort], .sorting, .sorting_asc, .sorting_desc, ng-bs3-datepicker, .input-group.date, '
		+ '.bootstrap-datetimepicker-widget, .datepicker, .pika-single, .ui-datepicker, .meganizr, [mzr-menu], .mzr-palette, [data-toggle=dropdown]';
	var ICONS = {
		'trash' : 'delete', 'trash-o' : 'delete', 'remove' : 'delete', 'pencil' : 'edit', 'pencil-square-o' : 'edit', 'pencil-square' : 'edit', 'edit' : 'edit', 'plus' : 'add', 'plus-circle' : 'add',
		'plus-square' : 'add', 'print' : 'print', 'search' : 'search', 'refresh' : 'refresh', 'undo' : 'undo', 'repeat' : 'redo', 'save' : 'save', 'floppy-o' : 'save', 'download' : 'download',
		'upload' : 'upload', 'file-excel-o' : 'export excel', 'file-pdf-o' : 'export pdf', 'eye' : 'view', 'check' : 'confirm', 'check-circle' : 'approve', 'times' : 'close',
		'times-circle' : 'close', 'close' : 'close', 'envelope' : 'mail', 'envelope-o' : 'mail', 'copy' : 'copy', 'files-o' : 'copy', 'filter' : 'filter', 'expand' : 'expand',
		'compress' : 'collapse', 'arrow-left' : 'back', 'chevron-left' : 'back', 'angle-left' : 'back', 'key' : 'password', 'lock' : 'lock', 'unlock' : 'unlock', 'link' : 'link',
		'paperclip' : 'attach', 'info-circle' : 'info', 'exchange' : 'reverse', 'ban' : 'cancel', 'external-link' : 'open'
	};

	// 'app', not the kit's 'neuboard': this project's AngularJS module is named
	// 'app' (webapp/js/app/app.js does angular.module('app', [...])).
	var module = angular.module('app');

	// ---------------------------------------------------------------------------------------------------------------- small helpers
	var matchesFn = Element.prototype.matches || Element.prototype.webkitMatchesSelector || Element.prototype.msMatchesSelector;

	function is(el, selector) {
		return !!el && el.nodeType === 1 && matchesFn.call(el, selector);
	}

	function closest(el, selector) {
		for (; el && el.nodeType === 1; el = el.parentNode) {
			if (matchesFn.call(el, selector)) {
				return el;
			}
		}
		return null;
	}

	function cut(s, n) {
		s = s === null || s === undefined ? '' : String(s);
		return s.length > n ? s.slice(0, n) : s;
	}

	function squash(s) {
		return String(s || '').replace(/\s+/g, ' ').trim();
	}

	// the visible text of an element without number-only badges ("Invoice List <span>130</span>" = "Invoice List")
	function textOf(el) {
		var out = '';
		(function walk(node) {
			for (var c = node.firstChild; c; c = c.nextSibling) {
				if (c.nodeType === 3) {
					out += c.nodeValue;
				} else if (c.nodeType === 1 && !/^(script|style|svg)$/i.test(c.tagName)) {
					if (/^\(?[\d.,]+\)?$/.test(squash(c.textContent))) {
						out += ' ';
					} else {
						walk(c);
					}
				}
			}
		})(el);
		return squash(out);
	}

	function looksLikeId(s) {
		return /^[A-Za-z0-9][A-Za-z0-9_\-.\/:#]{0,59}$/.test(s) && (/\d/.test(s) || /^[A-Z][A-Z0-9_\-]{2,}$/.test(s));
	}

	// "view('X', y)" / "view(row.invoiceNo)" -> the first argument as source text, or null (a nested call, no arguments, not a call at all)
	function firstArgument(expr) {
		var open = expr.indexOf('(');
		if (open < 0) {
			return null;
		}
		var depth = 0, quote = '', start = open + 1;
		for (var i = start; i < expr.length; i++) {
			var ch = expr.charAt(i);
			if (quote) {
				if (ch === '\\') {
					i++;
				} else if (ch === quote) {
					quote = '';
				}
			} else if (ch === '"' || ch === "'") {
				quote = ch;
			} else if (ch === '(') {
				return null;       // a function call inside the argument list is never evaluated
			} else if (ch === '[' || ch === '{') {
				depth++;
			} else if (ch === ']' || ch === '}') {
				depth--;
			} else if ((ch === ',' && depth === 0) || (ch === ')' && depth === 0)) {
				return squash(expr.slice(start, i));
			}
		}
		return null;
	}

	function functionName(expr) {
		var m = /([A-Za-z_$][\w$]*)\s*\(/.exec(expr || '');
		return m ? m[1] : '';
	}

	var PATH = /^[A-Za-z_$][\w$]*(?:\.[A-Za-z_$][\w$]*|\[\d+\]|\['[^']*'\]|\["[^"]*"\])*$/;

	function recordKeyOf(el) {
		var expr = el.getAttribute('ng-click') || el.getAttribute('data-ng-click') || '';
		var arg = expr ? firstArgument(expr) : null;
		if (!arg) {
			return '';
		}
		var value = null, m;
		if ((m = /^'((?:[^'\\]|\\.)*)'$/.exec(arg)) || (m = /^"((?:[^"\\]|\\.)*)"$/.exec(arg))) {
			value = m[1].replace(/\\(.)/g, '$1');
		} else if (/^-?\d+(\.\d+)?$/.test(arg)) {
			value = arg;
		} else if (PATH.test(arg) && !/^(true|false|null|undefined)$/.test(arg)) {
			var scope = angular.element(el).scope();
			if (scope) {
				var v = scope.$eval(arg);
				if (typeof v === 'string' || typeof v === 'number') {
					value = String(v);
				}
			}
		}
		value = value === null ? '' : squash(value);
		return looksLikeId(value) ? value : '';
	}

	function iconLabel(el) {
		var icon = el.querySelector('[class*="fa-"], [class*="glyphicon-"], [class*="icon-"]');
		var cls = icon ? icon.className : (el.className || '');
		var m = /\b(?:fa|glyphicon|icon)-([a-z0-9-]+)/.exec(String(cls.baseVal !== undefined ? cls.baseVal : cls));
		if (!m) {
			return '';
		}
		return ICONS[m[1]] || m[1].replace(/-/g, ' ');
	}

	function labelOf(el, key) {
		var l = squash(el.getAttribute('data-audit')) || squash(el.getAttribute('aria-label')) || squash(el.getAttribute('title')) || squash(el.getAttribute('data-original-title'));
		if (l) {
			return cut(l, 120);
		}
		var fn = functionName(el.getAttribute('ng-click') || el.getAttribute('data-ng-click'));
		var text = el.tagName === 'INPUT' ? squash(el.value) : textOf(el);
		if (text && text.length <= 60 && !(key && text === key && fn)) {
			return text;
		}
		return cut(fn || iconLabel(el) || squash(el.getAttribute('data-ui-sref')).replace(/\(.*$/, '').split('.').pop(), 120);
	}

	function cssEscape(s) {
		return window.CSS && window.CSS.escape ? window.CSS.escape(s) : String(s).replace(/["\\]/g, '\\$&');
	}

	// "Customer *" / "Invoice No:" -> "Customer" / "Invoice No"
	function plain(s) {
		return squash(s).replace(/\s*[*:]+$/, '');
	}

	// the label of a form field: label[for], else the nearest label of its form group, else friendly-name / aria-label / name / id
	function fieldLabel(el) {
		var lab = el.id ? document.querySelector('label[for="' + cssEscape(el.id) + '"]') : null;
		if (lab && textOf(lab)) {
			return plain(textOf(lab));
		}
		var p = el.parentNode;
		for (var depth = 0; p && p.nodeType === 1 && depth < 5 && !/^(FORM|BODY|HTML)$/.test(p.tagName); depth++, p = p.parentNode) {
			for (var c = p.firstElementChild; c; c = c.nextElementSibling) {
				if (c.tagName === 'LABEL' && textOf(c)) {
					return plain(textOf(c));
				}
			}
		}
		var holder = closest(el, '[friendly-name], [data-friendly-name]');
		return plain((holder && (holder.getAttribute('friendly-name') || holder.getAttribute('data-friendly-name'))) || el.getAttribute('aria-label') || el.getAttribute('name') || el.id);
	}

	var anchor = document.createElement('a');

	// A call the headers belong on: same origin, not the audit log itself, and
	// not a template / script / style / image.
	//
	// The kit additionally required the path to look like {tenant}/app/... or
	// {tenant}/api/... . This project has no tenant segment, and about a third
	// of its write endpoints are not under app/ or api/ either (the same reason
	// AuditLogInterceptor is mapped on /** here and AuditRequestUtil.isApiPath
	// was widened to match). Requiring that shape would leave those calls
	// without the screen headers, so the audit row would not know which screen
	// made them. The static-path and file-extension guards below are what keep
	// the headers off everything that is not an API call.
	//
	// The leading-segment test is gone rather than loosened, so a context path
	// (/feedertech_v2-1.0/app/...) is handled by the same code as a root
	// deployment.
	function apiUrl(url) {
		url = String(url || '');
		if (!url || /\/(activitylog|errorlog)\//i.test(url)) {
			return false;
		}
		anchor.href = url;
		if (anchor.host !== window.location.host) {
			return false;
		}
		var path = anchor.pathname.charAt(0) === '/' ? anchor.pathname : '/' + anchor.pathname;
		return !/\/(js|css|img|images|fonts|views|filePath|lib)\//.test(path)
			&& !/\.(js|css|html?|jsp|json|png|jpe?g|gif|svg|ico|woff2?|ttf|eot|map)$/i.test(path);
	}

	// ---------------------------------------------------------------------------------------------------------------- $http: the four screen headers
	module.factory('auditScreenHeaders', ['$injector', function($injector) {
		function enc(v) {
			return encodeURIComponent(cut(v, 300));
		}
		return {
			request : function(config) {
				try {
					if (config && apiUrl(config.url)) {
						var h = config.headers = config.headers || {}, st = $injector.get('$state').current || {};
						var route = $injector.get('$location').path();
						if (route && !h['X-Screen-Route']) {
							h['X-Screen-Route'] = enc(route);
						}
						if (st.name && !h['X-Screen-State']) {
							h['X-Screen-State'] = enc(st.name);
						}
						if (typeof st.templateUrl === 'string' && !h['X-Screen-Template']) {
							h['X-Screen-Template'] = enc(st.templateUrl);
						}
						if (st.data && st.data.title && !h['X-Screen-Title']) {
							h['X-Screen-Title'] = enc(st.data.title);
						}
					}
				} catch (e) {
					// headers are a courtesy: the call goes out without them
				}
				return config;
			}
		};
	}]);

	module.config(['$httpProvider', function($httpProvider) {
		$httpProvider.interceptors.push('auditScreenHeaders');
	}]);

	// ---------------------------------------------------------------------------------------------------------------- the tracker
	module.factory('auditTracker', ['$rootScope', '$injector', '$stateParams', function($rootScope, $injector, $stateParams) {
		var queue = [], timer = 0, firstAt = 0, pausedUntil = 0, lastView = '', lastClick = { key : '', at : 0 };

		// No tenant segment in this project's URLs, so the track URL is the
		// plain relative one every other call here uses ($http.post('app/...')).
		// The kit built it as {tenant}/app/activitylog/track.
		function url() {
			return 'app/activitylog/track';
		}

		function screen() {
			var st = $injector.get('$state').current || {};
			return {
				route : cut($injector.get('$location').path(), 500), state : cut(st.name, 200), template : typeof st.templateUrl === 'string' ? cut(st.templateUrl, 500) : '',
				title : cut(st.data && st.data.title, 255)
			};
		}

		function send(events, leaving) {
			var body = JSON.stringify({ events : events });
			if (leaving && window.navigator && window.navigator.sendBeacon && window.Blob) {
				try {
					if (window.navigator.sendBeacon(url(), new window.Blob([body], { type : 'application/json' }))) {
						return;
					}
				} catch (e) {
					// fall through to the plain request
				}
			}
			try {
				var xhr = new window.XMLHttpRequest();
				xhr.open('POST', url(), true);
				xhr.setRequestHeader('Content-Type', 'application/json');
				xhr.setRequestHeader('X-Requested-With', 'XMLHttpRequest');
				xhr.onreadystatechange = function() {
					if (xhr.readyState !== 4 || xhr.status !== 200) {
						return;
					}
					try {
						var res = JSON.parse(xhr.responseText);
						if (res && res.throttled) {
							pausedUntil = Date.now() + PAUSE_MS;
							queue = [];
						}
					} catch (e) {
						// an answer that is not JSON (a login page): nothing to read
					}
				};
				xhr.send(body);
			} catch (e2) {
				// dropped silently
			}
		}

		function flush(reason) {
			window.clearTimeout(timer);
			timer = 0;
			firstAt = 0;
			if (!queue.length) {
				return;
			}
			var now = Date.now(), batch = queue;
			queue = [];
			if (now < pausedUntil) {
				return;
			}
			var events = batch.map(function(e) {
				return {
					type : e.type, route : e.route, state : e.state, template : e.template, title : e.title, recordKey : e.recordKey, label : e.label,
					ageMs : Math.max(0, now - e.at)
				};
			});
			send(events, reason === 'leave');
		}

		function schedule() {
			var now = Date.now();
			if (!firstAt) {
				firstAt = now;
			}
			window.clearTimeout(timer);
			timer = window.setTimeout(function() {
				flush('idle');
			}, Math.max(0, Math.min(IDLE_MS, firstAt + MAX_WAIT_MS - now)));
		}

		function track(evt) {
			try {
				var now = Date.now();
				if (now < pausedUntil) {
					return;
				}
				var s = screen();
				queue.push({
					type : evt.type, at : now, route : evt.route !== undefined ? evt.route : s.route, state : evt.state !== undefined ? evt.state : s.state,
					template : evt.template !== undefined ? evt.template : s.template, title : evt.title !== undefined ? evt.title : s.title, recordKey : cut(evt.recordKey, 255), label : cut(evt.label, 120)
				});
				if (queue.length >= FLUSH_AT) {
					flush('size');
				} else {
					schedule();
				}
			} catch (e) {
				// never into the page
			}
		}

		// ------------------------------------------------------------------------------------------------------------ VIEW
		$rootScope.$on('$stateChangeSuccess', function(event, toState, toParams) {
			try {
				if (!toState || toState.abstract) {
					return;
				}
				toParams = toParams || {};
				// the kit remembered toParams.tenantid here to build the track
				// URL; this project has no tenant parameter, so there is nothing
				// to remember (the k !== 'tenantid' guard below simply never
				// matches and is left as the kit wrote it)
				var key = toState.name + '|' + JSON.stringify(toParams);
				if (key === lastView) {
					return;
				}
				lastView = key;
				var record = '';
				Object.keys(toParams).some(function(k) {
					var v = toParams[k];
					if (k !== 'tenantid' && v !== undefined && v !== null && String(v) !== '') {
						record = String(v);
						return true;
					}
					return false;
				});
				track({
					type : 'VIEW', route : cut($injector.get('$location').path(), 500), state : cut(toState.name, 200), template : typeof toState.templateUrl === 'string' ? cut(toState.templateUrl, 500) : '',
					title : cut(toState.data && toState.data.title, 255), recordKey : record, label : ''
				});
			} catch (e) {
				// never into the page
			}
		});

		// ------------------------------------------------------------------------------------------------------------ CLICK
		function onClick(ev) {
			try {
				if (ev.isTrusted === false) {
					return;       // a script's own click() is not something the user did
				}
				var target = ev.target && ev.target.nodeType === 1 ? ev.target : (ev.target && ev.target.parentNode);
				var hit = closest(target, CLICKABLE);
				if (!hit || closest(hit, IGNORED) || hit.disabled || hit.hasAttribute('disabled') || is(hit, '.disabled, [aria-disabled=true]')) {
					return;
				}
				var key = recordKeyOf(hit), label = labelOf(hit, key);
				if (!label) {
					return;
				}
				var now = Date.now(), same = label + '|' + key + '|' + $injector.get('$state').current.name;
				if (same === lastClick.key && now - lastClick.at < SAME_CLICK_MS) {
					return;
				}
				lastClick = { key : same, at : now };
				track({ type : 'CLICK', label : label, recordKey : key });
			} catch (e) {
				// never into the page
			}
		}

		// ------------------------------------------------------------------------------------------------------------ SELECT
		function selected(el, text) {
			try {
				text = squash(text);
				if (!text || closest(el, IGNORED)) {
					return;
				}
				track({ type : 'SELECT', label : cut((fieldLabel(el) || 'Field') + ': ' + text, 120) });
			} catch (e) {
				// never into the page
			}
		}

		function onChange(ev) {
			var el = ev.target;
			if (ev.isTrusted === false || !el || el.tagName !== 'SELECT' || el.multiple || el.selectedIndex < 0) {
				return;
			}
			selected(el, el.options[el.selectedIndex].text);
		}

		var passive = { capture : true, passive : true };
		document.addEventListener('click', onClick, passive);
		document.addEventListener('change', onChange, passive);
		if (window.jQuery) {
			window.jQuery(document).on('selectivity-selected', function(e) {
				selected(e.target, e.item && e.item.text);
			});
		}

		// ------------------------------------------------------------------------------------------------------------ leaving the page
		document.addEventListener('visibilitychange', function() {
			if (document.visibilityState === 'hidden') {
				flush('leave');
			}
		}, passive);
		window.addEventListener('pagehide', function() {
			flush('leave');
		}, passive);

		return {
			track : track,
			flush : flush,
			pending : function() {
				return queue.length;
			},
			pausedUntil : function() {
				return pausedUntil;
			}
		};
	}]);

	module.run(['auditTracker', function() {
		// instantiates the tracker with the application
	}]);
})(window.angular, window, document);
