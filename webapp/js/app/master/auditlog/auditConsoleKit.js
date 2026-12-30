'use strict';
/*
 * 2-Nov-2026: shared pieces of the Audit Log + Error Log consoles (activityLogCtrl.js, errorLogCtrl.js; views/admin/auditlog/*.jsp; css/audit-console.css).
 * Lazy loaded together with the controller by the two states (ocLazyLoad). Everything that can be plain logic is plain logic on the `acKit` factory
 * (formatters, browser / OS parser, session + flow builders, JSON tree model, stack-trace parser, clipboard, accent colours), so it can be unit tested
 * without a browser; the directives below only draw it.
 *
 *  - Log data is hostile text (user agents, messages, payloads): every directive writes it with textContent / text nodes, never innerHTML.
 *  - The big trees (JSON payload, stack trace, flow chart) are drawn from a flattened list, capped, and rebuilt only for the rows that changed - a
 *    2,000-node payload stays instant. Directive rows are plain DOM written once (no per-row watchers).
 *  - Only ASCII in this file (the application serves scripts without a charset): non-ASCII characters are \u escapes.
 */
(function(angular) {
	var SEC = 1000, MIN = 60000, HOUR = 3600000;
	var SESSION_GAP = 30 * MIN;
	var SVG_NS = 'http://www.w3.org/2000/svg';

	// ---------------------------------------------------------------------------------------------------------------- event / action meta
	// icons are Font Awesome 4.2 (the version of all five projects); tone = css modifier (.ac-tone-*)
	var EVENTS = {
		WRITE : { label : 'Write', icon : 'fa-pencil', tone : 'write', glyph : '\uf040' },
		VIEW : { label : 'View', icon : 'fa-eye', tone : 'view', glyph : '\uf06e' },
		CLICK : { label : 'Click', icon : 'fa-hand-o-up', tone : 'click', glyph : '\uf0a6' },
		SELECT : { label : 'Select', icon : 'fa-list-ul', tone : 'select', glyph : '\uf0ca' },
		LOGIN : { label : 'Login', icon : 'fa-sign-in', tone : 'login', glyph : '\uf090' },
		LOGOUT : { label : 'Logout', icon : 'fa-sign-out', tone : 'logout', glyph : '\uf08b' }
	};
	var UNKNOWN_EVENT = { label : 'Event', icon : 'fa-circle-o', tone : 'view', glyph : '\uf10c' };
	var ACTIONS = {
		ADD : 'Add', UPDATE : 'Update', DELETE : 'Delete', REVERSAL : 'Reversal', APPROVE : 'Approve', REJECT : 'Reject', CANCEL : 'Cancel'
	};

	function eventMeta(type) {
		return EVENTS[String(type || '').toUpperCase()] || UNKNOWN_EVENT;
	}

	// ---------------------------------------------------------------------------------------------------------------- text / number helpers
	function pad2(n) {
		return (n < 10 ? '0' : '') + n;
	}

	function cut(s, n) {
		s = s === null || s === undefined ? '' : String(s);
		return s.length > n ? s.slice(0, Math.max(0, n - 1)) + '\u2026' : s;
	}

	function num(n) {
		n = Number(n);
		if (!isFinite(n)) {
			return '0';
		}
		// no toLocaleString: its output depends on the browser language (a 1,234 must stay a 1,234 for every user)
		var neg = n < 0, s = String(Math.floor(Math.abs(n)));
		var out = '';
		while (s.length > 3) {
			out = ',' + s.slice(-3) + out;
			s = s.slice(0, -3);
		}
		return (neg ? '-' : '') + s + out;
	}

	function duration(ms) {
		ms = Number(ms);
		if (!isFinite(ms) || ms < 0) {
			return '-';
		}
		if (ms < SEC) {
			return Math.round(ms) + ' ms';
		}
		if (ms < MIN) {
			return (ms < 10 * SEC ? (ms / SEC).toFixed(1).replace(/\.0$/, '') : Math.round(ms / SEC)) + ' s';
		}
		var h = Math.floor(ms / HOUR), m = Math.floor((ms % HOUR) / MIN), s = Math.floor((ms % MIN) / SEC);
		if (h > 0) {
			return h + 'h ' + pad2(m) + 'm';
		}
		return m + 'm ' + pad2(s) + 's';
	}

	// 'dd/MM/yyyy' <-> Date (local time)
	function fmtDate(d) {
		return pad2(d.getDate()) + '/' + pad2(d.getMonth() + 1) + '/' + d.getFullYear();
	}

	function parseDate(text) {
		var m = /^(\d{1,2})\/(\d{1,2})\/(\d{4})$/.exec(String(text || '').trim());
		if (!m) {
			return null;
		}
		var d = new Date(Number(m[3]), Number(m[2]) - 1, Number(m[1]));
		return d.getFullYear() === Number(m[3]) && d.getMonth() === Number(m[2]) - 1 && d.getDate() === Number(m[1]) ? d : null;
	}

	function addDays(d, n) {
		var x = new Date(d.getFullYear(), d.getMonth(), d.getDate());
		x.setDate(x.getDate() + n);
		return x;
	}

	// quick ranges of the filter panel: today / yesterday / 7 days (incl. today) / 30 days
	function quickRange(key, now) {
		var t = new Date((now || new Date()).getTime());
		var from = t, to = t;
		if (key === 'yesterday') {
			from = to = addDays(t, -1);
		} else if (key === '7') {
			from = addDays(t, -6);
		} else if (key === '30') {
			from = addDays(t, -29);
		}
		return { dateFrom : fmtDate(from), dateTo : fmtDate(to) };
	}

	// 'dd/MM/yyyy HH:mm:ss' -> pieces (the server's own clock, shown as sent)
	function splitStamp(text) {
		var m = /^(\d{2}\/\d{2}\/\d{4})[ T](\d{2}:\d{2}(?::\d{2})?)/.exec(String(text || ''));
		return m ? { date : m[1], time : m[2].length === 5 ? m[2] + ':00' : m[2] } : { date : '', time : '' };
	}

	function initials(name) {
		// the server masks the name typed at a failed sign-in of an unknown user: its first two characters + "***(length)" -> "bo***(3)" is "BO", not "B3"
		var parts = String(name || '').replace(/\*+\s*\(\d+\)\s*$/, '').replace(/[^A-Za-z0-9 ]+/g, ' ').trim().split(/\s+/).filter(Boolean);
		if (!parts.length) {
			return '?';
		}
		return (parts.length === 1 ? parts[0].slice(0, 2) : parts[0].charAt(0) + parts[parts.length - 1].charAt(0)).toUpperCase();
	}

	// 8 fixed avatar hues so one user keeps one colour on every screen
	function hueIndex(key) {
		var h = 0, s = String(key || '');
		for (var i = 0; i < s.length; i++) {
			h = (h * 31 + s.charCodeAt(i)) >>> 0;
		}
		return h % 8;
	}

	// 'app.finance.invoice.daInvoiceList' -> 'Da Invoice List' (only a fallback: the server names the screen from the user's menu)
	function humanizeState(state) {
		var last = String(state || '').split('.').pop();
		if (!last) {
			return '';
		}
		var words = last.replace(/([a-z0-9])([A-Z])/g, '$1 $2').replace(/[_-]+/g, ' ').trim();
		return words.charAt(0).toUpperCase() + words.slice(1);
	}

	// a click label that is only a function name (editRowDraft) reads as words ("Edit row draft"); real labels ("Save") stay as they are
	function humanizeLabel(label) {
		label = String(label || '');
		if (/^[a-z][a-z0-9]*[A-Z][A-Za-z0-9]*$/.test(label)) {
			var w = label.replace(/([a-z0-9])([A-Z])/g, '$1 $2').toLowerCase();
			return w.charAt(0).toUpperCase() + w.slice(1);
		}
		return label;
	}

	function screenName(row) {
		return (row && (row.formName || humanizeState(row.screenState))) || (row && row.screenRoute) || '';
	}

	// toastr (logger.logError) writes its message as HTML: server text goes through here first
	function escapeHtml(text) {
		return String(text === undefined || text === null ? '' : text).replace(/[&<>"']/g, function(c) {
			return { '&' : '&amp;', '<' : '&lt;', '>' : '&gt;', '"' : '&quot;', "'" : '&#39;' }[c];
		});
	}

	// ---------------------------------------------------------------------------------------------------------------- browser + OS from a user agent
	function browserOs(ua) {
		ua = String(ua || '').trim();
		if (!ua) {
			return { browser : '', os : '', device : '', text : '' };
		}
		var b = '', o = '', d = 'desktop', m;
		if ((m = /(?:Edg|EdgA|EdgiOS|Edge)\/(\d+)/.exec(ua))) {
			b = 'Edge ' + m[1];
		} else if ((m = /(?:OPR|Opera)\/(\d+)/.exec(ua))) {
			b = 'Opera ' + m[1];
		} else if ((m = /SamsungBrowser\/(\d+)/.exec(ua))) {
			b = 'Samsung Internet ' + m[1];
		} else if ((m = /(?:Firefox|FxiOS)\/(\d+)/.exec(ua))) {
			b = 'Firefox ' + m[1];
		} else if ((m = /(?:HeadlessChrome|Chrome|CriOS)\/(\d+)/.exec(ua))) {
			b = 'Chrome ' + m[1];
		} else if ((m = /Version\/(\d+)[\d.]*.*Safari/.exec(ua))) {
			b = 'Safari ' + m[1];
		} else if ((m = /MSIE (\d+)/.exec(ua)) || (m = /Trident\/.*rv:(\d+)/.exec(ua))) {
			b = 'Internet Explorer ' + m[1];
		} else if ((m = /^curl\/([\d.]+)/i.exec(ua))) {
			b = 'curl ' + m[1];
		} else if (/okhttp|Dalvik/i.test(ua)) {
			b = 'Android app';
		} else if (/Postman/i.test(ua)) {
			b = 'Postman';
		}
		if ((m = /Windows NT (\d+\.\d+)/.exec(ua))) {
			o = { '10.0' : 'Windows 10/11', '6.3' : 'Windows 8.1', '6.2' : 'Windows 8', '6.1' : 'Windows 7' }[m[1]] || 'Windows';
		} else if ((m = /Android (\d+)/.exec(ua))) {
			o = 'Android ' + m[1];
			d = /Mobile/.test(ua) ? 'mobile' : 'tablet';
		} else if (/iPad/.test(ua)) {
			o = 'iPadOS';
			d = 'tablet';
		} else if ((m = /iPhone OS (\d+)/.exec(ua))) {
			o = 'iOS ' + m[1];
			d = 'mobile';
		} else if (/Mac OS X/.test(ua)) {
			o = 'macOS';
		} else if (/CrOS/.test(ua)) {
			o = 'ChromeOS';
		} else if (/Linux|X11/.test(ua)) {
			o = 'Linux';
		}
		var text = b && o ? b + ' on ' + o : (b || o || cut(ua, 60));
		return { browser : b, os : o, device : d, text : text };
	}

	// ---------------------------------------------------------------------------------------------------------------- colours: the project's accent for the dark and the light surface
	function parseColor(text) {
		text = String(text || '').trim();
		var m = /^#([0-9a-f]{3})$/i.exec(text);
		if (m) {
			return [parseInt(m[1].charAt(0) + m[1].charAt(0), 16), parseInt(m[1].charAt(1) + m[1].charAt(1), 16), parseInt(m[1].charAt(2) + m[1].charAt(2), 16)];
		}
		m = /^#([0-9a-f]{6})$/i.exec(text);
		if (m) {
			return [parseInt(m[1].slice(0, 2), 16), parseInt(m[1].slice(2, 4), 16), parseInt(m[1].slice(4, 6), 16)];
		}
		m = /^rgba?\(\s*(\d+)[\s,]+(\d+)[\s,]+(\d+)/i.exec(text);
		return m ? [Number(m[1]), Number(m[2]), Number(m[3])] : null;
	}

	function toHex(c) {
		return '#' + c.map(function(v) {
			return (v < 16 ? '0' : '') + Math.max(0, Math.min(255, Math.round(v))).toString(16);
		}).join('');
	}

	function luminance(c) {
		var l = c.map(function(v) {
			v /= 255;
			return v <= 0.03928 ? v / 12.92 : Math.pow((v + 0.055) / 1.055, 2.4);
		});
		return 0.2126 * l[0] + 0.7152 * l[1] + 0.0722 * l[2];
	}

	function contrast(a, b) {
		var la = luminance(a), lb = luminance(b);
		return (Math.max(la, lb) + 0.05) / (Math.min(la, lb) + 0.05);
	}

	function mix(a, b, t) {
		return [a[0] + (b[0] - a[0]) * t, a[1] + (b[1] - a[1]) * t, a[2] + (b[2] - a[2]) * t];
	}

	// the colour closest to `fg` (moving towards `toward`) that reaches `min` contrast against `bg`
	function reach(fg, bg, min, toward) {
		for (var t = 0; t <= 1.0001; t += 0.02) {
			var c = mix(fg, toward, t);
			if (contrast(c, bg) >= min) {
				return c;
			}
		}
		return toward;
	}

	// the lightest dark surface text can land on: the dark card (white at 4.5 %) over the console background PLUS the accent glows of the page and the 16 % accent tint of a badge
	var WHITE = [255, 255, 255], BLACK = [0, 0, 0], SURFACE_DARK = [38, 54, 78], CARD_LIGHT = [243, 246, 251];

	// the darkest light surface accent text can land on: the light card under the 16 % accent tint of a count badge, the active tab or a frame bar (a lighter accent makes a darker tint)
	function lightSurface(base) {
		return mix(CARD_LIGHT, base, 0.16);
	}

	// raw = the project's --btn-primary as the browser resolves it; white text on the solid colour and the text colour on each surface reach 4.5:1
	function deriveAccent(raw) {
		var base = parseColor(raw) || [59, 130, 246];
		return {
			base : toHex(base),
			rgb : base.map(Math.round).join(', '),
			solid : toHex(reach(base, WHITE, 4.5, BLACK)),
			onDark : toHex(reach(base, SURFACE_DARK, 4.5, WHITE)),
			onLight : toHex(reach(base, lightSurface(base), 4.5, BLACK))
		};
	}

	// reads --btn-primary through a probe element (so any colour syntax the theme uses is resolved) and publishes the derived custom properties on `root`
	function applyAccent(root) {
		var probe = document.createElement('span');
		probe.style.cssText = 'position:absolute;visibility:hidden;width:0;height:0;color:var(--btn-primary,#3b82f6)';
		root.appendChild(probe);
		var raw = '';
		try {
			raw = window.getComputedStyle(probe).color;
		} catch (e) {
			raw = '';
		}
		root.removeChild(probe);
		var a = deriveAccent(raw);
		root.style.setProperty('--ac-accent', a.solid);
		root.style.setProperty('--ac-accent-rgb', a.rgb);
		root.style.setProperty('--ac-accent-fg-dark', a.onDark);
		root.style.setProperty('--ac-accent-fg-light', a.onLight);
		return a;
	}

	// the consoles are LIGHT (3-Nov-2026) unless the user chose the dark theme with the toggle: only a stored 'dark' makes a page dark
	function readTheme() {
		try {
			return window.localStorage.getItem('ac.theme') === 'dark' ? 'dark' : 'light';
		} catch (e) {
			return 'light';
		}
	}

	function writeTheme(theme) {
		try {
			window.localStorage.setItem('ac.theme', theme);
		} catch (e) {
			// private mode / blocked storage: the theme just is not remembered
		}
	}

	// ---------------------------------------------------------------------------------------------------------------- sessions of one user (timeline + flow chart)
	function screenKey(r) {
		return r.screenState || r.screenRoute || r.formName || '';
	}

	function newStep(kind, r) {
		var st = splitStamp(r.dateTime);
		return {
			kind : kind, row : r, ts : r.ts, time : st.time, date : st.date, key : screenKey(r), name : kind === 'screen' ? screenName(r) || 'Unknown screen' : EVENTS[kind.toUpperCase()].label,
			route : r.screenRoute || '', recordKey : r.recordKey || '', visit : 1, ms : 0, events : [], clicks : 0, selects : 0, writes : 0, saved : 0, failed : 0, inferred : false
		};
	}

	function attach(s, r) {
		var key = screenKey(r), st = (key && s.lastByKey[key]) || s.current;
		if (!st) {
			st = newStep('screen', r);
			st.inferred = true;
			st.visit = (s.visits[st.key] = (s.visits[st.key] || 0) + 1);
			s.steps.push(st);
			s.lastByKey[st.key] = st;
			s.current = st;
		}
		st.events.push(r);
		if (r.eventType === 'CLICK') {
			st.clicks++;
		} else if (r.eventType === 'SELECT') {
			st.selects++;
		} else if (r.eventType === 'WRITE') {
			st.writes++;
			if (r.status !== 'FAILED') {
				st.saved++;
			}
		}
		if (r.status === 'FAILED') {
			st.failed++;
		}
	}

	function addToSession(s, r) {
		s.rows.push(r);
		s.last = r.ts;
		var c = s.counts;
		c.events++;
		if (r.status === 'FAILED') {
			c.failed++;
		}
		if (!s.ip && r.ipAddress) {
			s.ip = r.ipAddress;
		}
		if (!s.userAgent && r.userAgent) {
			s.userAgent = r.userAgent;
		}
		if (r.eventType === 'LOGIN') {
			var li = newStep('login', r);
			if (r.status === 'FAILED') {
				li.failed = 1;
				s.signInFailed = true;
			}
			s.steps.push(li);
		} else if (r.eventType === 'LOGOUT') {
			s.steps.push(newStep('logout', r));
			s.closed = true;
			s.hasLogout = true;
		} else if (r.eventType === 'VIEW') {
			var st = newStep('screen', r);
			st.visit = (s.visits[st.key] = (s.visits[st.key] || 0) + 1);
			s.steps.push(st);
			s.lastByKey[st.key] = st;
			s.current = st;
			c.views++;
		} else {
			if (r.eventType === 'WRITE') {
				c.writes++;
			} else if (r.eventType === 'CLICK') {
				c.clicks++;
			} else if (r.eventType === 'SELECT') {
				c.selects++;
			}
			attach(s, r);
		}
	}

	// the timeline rows (oldest first) -> sessions: a LOGIN row starts one, a LOGOUT ends it, a new sessionRef is another one, and so is a gap of 30 minutes
	function buildSessions(rows) {
		var list = (rows || []).slice().sort(function(a, b) {
			return (a.ts - b.ts) || ((a.id || 0) - (b.id || 0));
		});
		var open = {}, sessions = [];
		list.forEach(function(r) {
			var key = r.sessionRef || '-';
			var s = open[key];
			if (r.eventType === 'LOGIN' || !s || s.closed || r.ts - s.last > SESSION_GAP) {
				s = {
					id : 's' + (sessions.length + 1), ref : r.sessionRef || '', userId : r.userId, userName : r.userName, ip : r.ipAddress || '', userAgent : r.userAgent || '',
					start : r.ts, startText : r.dateTime, last : r.ts, closed : false, hasLogin : r.eventType === 'LOGIN', hasLogout : false, signInFailed : false, rows : [], steps : [],
					counts : { events : 0, views : 0, writes : 0, failed : 0, clicks : 0, selects : 0 }, visits : {}, lastByKey : {}, current : null
				};
				sessions.push(s);
				open[key] = s;
			}
			addToSession(s, r);
		});
		sessions.sort(function(a, b) {
			return a.start - b.start;
		});
		sessions.forEach(function(s, n) {
			s.id = 's' + (n + 1);
			s.end = s.last;
			s.endText = (s.rows[s.rows.length - 1] || {}).dateTime || s.startText;
			s.duration = s.end - s.start;
			s.screens = {};
			s.steps.forEach(function(st, i) {
				var next = s.steps[i + 1];
				st.ms = Math.max(0, (next ? next.ts : s.end) - st.ts);
				st.open = !next && !s.hasLogout && st.kind === 'screen';
				if (st.kind === 'screen') {
					var a = s.screens[st.name] || (s.screens[st.name] = { key : st.name, name : st.name, visits : 0, ms : 0, writes : 0, failed : 0 });
					a.visits++;
					a.ms += st.ms;
					a.writes += st.writes;
					a.failed += st.failed;
				}
			});
			delete s.visits;
			delete s.lastByKey;
			delete s.current;
		});
		return sessions;
	}

	// most used screens over all sessions of a user (bars) + the totals of the summary card
	function summarize(sessions) {
		var by = {}, total = { sessions : sessions.length, events : 0, writes : 0, failed : 0, ms : 0, noLogout : 0 };
		sessions.forEach(function(s) {
			total.events += s.counts.events;
			total.writes += s.counts.writes;
			total.failed += s.counts.failed;
			total.ms += s.duration;
			if (!s.hasLogout) {
				total.noLogout++;
			}
			Object.keys(s.screens).forEach(function(k) {
				var a = s.screens[k], t = by[k] || (by[k] = { key : k, name : a.name, visits : 0, ms : 0, writes : 0, failed : 0 });
				t.visits += a.visits;
				t.ms += a.ms;
				t.writes += a.writes;
				t.failed += a.failed;
			});
		});
		var screens = Object.keys(by).map(function(k) {
			return by[k];
		}).sort(function(a, b) {
			return (b.visits - a.visits) || (b.ms - a.ms) || (a.name < b.name ? -1 : 1);
		});
		return { total : total, screens : screens, maxVisits : screens.length ? screens[0].visits : 0 };
	}

	// ---------------------------------------------------------------------------------------------------------------- flow chart: the steps of a session on a snake of node boxes
	var FLOW = { nodeW : 210, nodeH : 84, gapX : 56, gapY : 44, pad : 12, max : 4, minScale : 0.85 };

	function flowWidth(per) {
		return 2 * FLOW.pad + per * FLOW.nodeW + (per - 1) * FLOW.gapX;
	}

	// as many boxes per row as the container shows at 85 % of the full size or more: 4 on a desktop, 1 on a phone (the SVG scales with its container, text must stay readable)
	function flowPerRow(width) {
		width = Number(width);
		if (!isFinite(width)) {
			return FLOW.max;
		}
		for (var per = FLOW.max; per > 1; per--) {
			if (flowWidth(per) * FLOW.minScale <= width) {
				return per;
			}
		}
		return 1;
	}

	function tipOf(st) {
		var lines = [];
		if (st.kind === 'screen') {
			lines.push(st.name + (st.visit > 1 ? ' (visit #' + st.visit + ')' : ''));
			if (st.route) {
				lines.push(st.route);
			}
			if (st.recordKey) {
				lines.push('Record: ' + st.recordKey);
			}
			lines.push(st.time + (st.ms || !st.open ? ' - ' + duration(st.ms) : ' - last screen'));
		} else {
			lines.push(st.name + ' ' + st.time);
		}
		var shown = st.events.slice(0, 12);
		shown.forEach(function(e) {
			var what = e.eventType === 'WRITE' ? 'Saved' : eventMeta(e.eventType).label;
			lines.push(splitStamp(e.dateTime).time + '  ' + what + ': ' + cut(e.remarks || e.action || '', 70) + (e.status === 'FAILED' ? '  [FAILED]' : '') + (e.recordKey && e.eventType === 'WRITE' ? '  (' + e.recordKey + ')' : ''));
		});
		if (st.events.length > shown.length) {
			lines.push('... and ' + (st.events.length - shown.length) + ' more');
		}
		return lines.join('\n');
	}

	function countsOf(st) {
		var p = [];
		if (st.saved) {
			p.push(st.saved + ' saved');
		}
		if (st.failed) {
			p.push(st.failed + ' failed');
		}
		if (st.clicks) {
			p.push(st.clicks + (st.clicks === 1 ? ' click' : ' clicks'));
		}
		if (st.selects) {
			p.push(st.selects + (st.selects === 1 ? ' select' : ' selects'));
		}
		return p.join(' \u00b7 ');
	}

	function buildFlow(session, perRow) {
		var f = FLOW, per = Math.max(1, Math.min(f.max, perRow || f.max)), steps = session.steps, nodes = [], links = [];
		steps.forEach(function(st, i) {
			var row = Math.floor(i / per), col = i % per;
			if (row % 2) {
				col = per - 1 - col;      // odd rows run right to left: the snake
			}
			nodes.push({
				i : i, row : row, col : col, x : f.pad + col * (f.nodeW + f.gapX), y : f.pad + row * (f.nodeH + f.gapY), w : f.nodeW, h : f.nodeH, kind : st.kind, name : st.name,
				time : st.time, spent : st.kind === 'screen' ? (st.open ? '' : duration(st.ms)) : '', visit : st.visit, saved : st.saved, failed : st.failed, counts : countsOf(st),
				inferred : st.inferred, tip : tipOf(st)
			});
		});
		nodes.forEach(function(n, i) {
			var next = nodes[i + 1];
			if (!next) {
				return;
			}
			var cx = n.x + n.w / 2, cy = n.y + n.h / 2, d;
			if (next.row !== n.row) {
				d = 'M' + cx + ' ' + (n.y + n.h + 3) + ' L' + cx + ' ' + (next.y - 2);
			} else if (next.x > n.x) {
				d = 'M' + (n.x + n.w + 3) + ' ' + cy + ' L' + (next.x - 2) + ' ' + cy;
			} else {
				d = 'M' + (n.x - 3) + ' ' + cy + ' L' + (next.x + next.w + 2) + ' ' + cy;
			}
			links.push({ from : i, to : i + 1, d : d, turn : next.row !== n.row });
		});
		var rows = nodes.length ? Math.floor((nodes.length - 1) / per) + 1 : 0;
		var cols = Math.min(per, Math.max(1, nodes.length));
		return {
			perRow : per, rows : rows, nodes : nodes, links : links,
			width : flowWidth(per), height : 2 * f.pad + rows * f.nodeH + Math.max(0, rows - 1) * f.gapY, cols : cols
		};
	}

	function svgEl(name, attrs, text) {
		var e = document.createElementNS(SVG_NS, name);
		if (attrs) {
			Object.keys(attrs).forEach(function(k) {
				e.setAttribute(k, attrs[k]);
			});
		}
		if (text !== undefined && text !== null) {
			e.textContent = text;
		}
		return e;
	}

	// name over at most two lines of 24 characters (SVG text does not wrap)
	function nameLines(name) {
		name = String(name || '');
		if (name.length <= 24) {
			return [name];
		}
		var cutAt = name.lastIndexOf(' ', 24);
		if (cutAt < 10) {
			cutAt = 24;
		}
		return [name.slice(0, cutAt).trim(), cut(name.slice(cutAt).trim(), 24)];
	}

	var flowSeq = 0;

	// writes the SVG of a flow into `host` (textContent only; <title> carries the tooltips)
	function renderFlow(host, flow, label) {
		while (host.firstChild) {
			host.removeChild(host.firstChild);
		}
		var uid = 'acfa' + (++flowSeq);
		var svg = svgEl('svg', {
			'class' : 'ac-flow-svg', viewBox : '0 0 ' + flow.width + ' ' + flow.height, width : flow.width, height : flow.height, preserveAspectRatio : 'xMinYMin meet',
			role : 'group', 'aria-label' : label || 'Session flow'
		});
		svg.style.maxWidth = flow.width + 'px';
		var defs = svgEl('defs');
		var marker = svgEl('marker', { id : uid, viewBox : '0 0 10 10', refX : 9, refY : 5, markerWidth : 7, markerHeight : 7, orient : 'auto' });
		marker.appendChild(svgEl('path', { d : 'M0 0 L10 5 L0 10 z', 'class' : 'ac-flow-head' }));
		defs.appendChild(marker);
		svg.appendChild(defs);
		var gl = svgEl('g', { 'class' : 'ac-flow-links' });
		flow.links.forEach(function(l) {
			gl.appendChild(svgEl('path', { d : l.d, 'class' : 'ac-flow-link', 'marker-end' : 'url(#' + uid + ')' }));
		});
		svg.appendChild(gl);
		var gn = svgEl('g', { 'class' : 'ac-flow-nodes' });
		flow.nodes.forEach(function(n) {
			var cls = 'ac-fn ac-fn--' + n.kind + (n.failed ? ' ac-fn--failed' : n.saved ? ' ac-fn--saved' : '');
			var g = svgEl('g', { 'class' : cls, transform : 'translate(' + n.x + ' ' + n.y + ')', role : 'img', 'aria-label' : n.name + (n.time ? ' at ' + n.time : '') + (n.counts ? ', ' + n.counts : '') });
			g.appendChild(svgEl('title', null, n.tip));
			g.appendChild(svgEl('rect', { 'class' : 'ac-fn-box', width : n.w, height : n.h, rx : 12, ry : 12 }));
			g.appendChild(svgEl('circle', { 'class' : 'ac-fn-ico', cx : 27, cy : 26, r : 14 }));
			g.appendChild(svgEl('text', { 'class' : 'ac-fn-glyph', x : 27, y : 31, 'text-anchor' : 'middle' }, n.kind === 'login' ? EVENTS.LOGIN.glyph : n.kind === 'logout' ? EVENTS.LOGOUT.glyph : EVENTS.VIEW.glyph));
			g.appendChild(svgEl('text', { 'class' : 'ac-fn-kind', x : 50, y : 19 }, n.kind === 'screen' ? (n.inferred ? 'SCREEN (no view logged)' : 'SCREEN') : n.kind.toUpperCase()));
			var lines = n.kind === 'screen' ? nameLines(n.name) : [n.time];
			lines.forEach(function(t, k) {
				g.appendChild(svgEl('text', { 'class' : 'ac-fn-name', x : 50, y : 36 + k * 15 }, t));
			});
			if (n.kind === 'screen') {
				g.appendChild(svgEl('text', { 'class' : 'ac-fn-time', x : 14, y : 66 }, n.time + (n.spent ? ' \u00b7 ' + n.spent : '')));
			}
			if (n.counts) {
				g.appendChild(svgEl('text', { 'class' : n.failed ? 'ac-fn-counts is-failed' : 'ac-fn-counts', x : 14, y : 79 }, cut(n.counts, 34)));
			}
			if (n.visit > 1) {
				var b = svgEl('g', { 'class' : 'ac-fn-repeat', transform : 'translate(' + (n.w - 40) + ' 8)' });
				b.appendChild(svgEl('rect', { width : 32, height : 18, rx : 9, ry : 9 }));
				b.appendChild(svgEl('text', { x : 16, y : 13, 'text-anchor' : 'middle' }, '#' + n.visit));
				g.appendChild(b);
			}
			gn.appendChild(g);
		});
		svg.appendChild(gn);
		host.appendChild(svg);
		return svg;
	}

	// ---------------------------------------------------------------------------------------------------------------- JSON payload as a flattened tree
	var JSON_CAP = 400;       // rows drawn before "show more"
	var STR_SHOW = 220;       // characters of a long string shown in its row
	var STR_FULL = 20000;     // ... and when the row is opened

	function jsonModel(value) {
		var nodes = [], full = {}, rowCache = {}, term = '', hits = [], hitSet = {}, termVer = 0, snapshot = null;

		function add(val, key, isIdx, depth, parent) {
			var i = nodes.length;
			var n = { i : i, p : parent, d : depth, k : key, x : isIdx, t : 'z', v : null, n : 0, e : i + 1, open : depth <= 1, len : 0 };
			nodes.push(n);
			if (val === null || val === undefined) {
				n.t = 'z';
			} else if (Array.isArray(val)) {
				n.t = 'a';
				n.n = val.length;
				if (depth < 60) {
					for (var j = 0; j < val.length; j++) {
						add(val[j], String(j), true, depth + 1, i);
					}
				}
			} else if (typeof val === 'object') {
				n.t = 'o';
				var keys = Object.keys(val);
				n.n = keys.length;
				if (depth < 60) {
					for (var q = 0; q < keys.length; q++) {
						add(val[keys[q]], keys[q], false, depth + 1, i);
					}
				}
			} else if (typeof val === 'string') {
				n.t = 's';
				n.v = val;
				n.len = val.length;
			} else if (typeof val === 'number') {
				n.t = 'n';
				n.v = val;
			} else if (typeof val === 'boolean') {
				n.t = 'b';
				n.v = val;
			} else {
				n.t = 's';
				n.v = String(val);
				n.len = n.v.length;
			}
			n.e = nodes.length;
			return n;
		}

		add(value, '', false, 0, -1);
		var root = nodes[0];
		var rootIsContainer = root.t === 'o' || root.t === 'a';
		root.open = true;

		function isCont(n) {
			return n.t === 'o' || n.t === 'a';
		}

		function valueText(n) {
			if (n.t === 's') {
				var shown = full[n.i] ? cut(n.v, STR_FULL) : (n.len > STR_SHOW ? n.v.slice(0, STR_SHOW) : n.v);
				return JSON.stringify(shown) + (n.len > STR_SHOW && !full[n.i] ? '\u2026' : '');
			}
			return n.t === 'z' ? 'null' : String(n.v);
		}

		function marks(text, t) {
			var at = t ? text.toLowerCase().indexOf(t) : -1;
			return at < 0 ? null : [text.slice(0, at), text.slice(at, at + t.length), text.slice(at + t.length)];
		}

		function rowOf(n) {
			var hit = !!term && hitSet[n.i] === termVer;
			var k = n.i + (isCont(n) ? (n.open ? 'o' : 'c') : (full[n.i] ? 'f' : '')) + (hit ? 'h' + termVer : '');
			var r = rowCache[k];
			if (r) {
				return r;
			}
			var cont = isCont(n);
			r = {
				k : k, i : n.i, d : Math.min(n.d - (rootIsContainer ? 1 : 0), 14), key : n.i === 0 ? '' : n.k, isIdx : n.x, t : n.t, cont : cont && n.n > 0, open : n.open, hit : hit,
				text : cont ? (n.t === 'a' ? '[' + n.n + ']' : '{' + n.n + '}') : valueText(n), hint : '', long : n.t === 's' && n.len > STR_SHOW, kM : null, vM : null
			};
			if (n.t === 's' && n.len > 80) {
				r.hint = num(n.len) + ' chars';
			}
			if (hit) {
				r.kM = marks(r.key, term);
				r.vM = cont ? null : marks(r.text, term);
			}
			rowCache[k] = r;
			return r;
		}

		return {
			count : nodes.length,
			rows : function(cap) {
				var out = [], visible = 0, i = rootIsContainer ? 1 : 0, len = nodes.length;
				cap = cap || JSON_CAP;
				while (i < len) {
					var n = nodes[i];
					visible++;
					if (out.length < cap) {
						out.push(rowOf(n));
					}
					i = (isCont(n) && !n.open) ? n.e : i + 1;
				}
				return { rows : out, visible : visible };
			},
			toggle : function(i) {
				var n = nodes[i];
				if (n && isCont(n) && n.n > 0) {
					n.open = !n.open;
				}
			},
			isOpen : function(i) {
				return !!(nodes[i] && nodes[i].open);
			},
			expandAll : function() {
				nodes.forEach(function(n) {
					if (isCont(n)) {
						n.open = true;
					}
				});
			},
			collapseAll : function() {
				nodes.forEach(function(n) {
					if (isCont(n)) {
						n.open = false;
					}
				});
				root.open = true;
			},
			toggleFull : function(i) {
				if (nodes[i] && nodes[i].t === 's' && nodes[i].len > STR_SHOW) {
					full[i] = !full[i];
				}
			},
			// highlights the nodes whose key or value contains `text` and opens every parent of a match; an empty text puts the open / closed state back
			search : function(text) {
				var t = String(text || '').trim().toLowerCase();
				if (t === term) {
					return hits.length;
				}
				if (!term && t) {
					snapshot = nodes.map(function(n) {
						return n.open;
					});
				}
				term = t;
				termVer++;
				hits = [];
				hitSet = {};
				if (!t) {
					if (snapshot) {
						nodes.forEach(function(n, i) {
							n.open = snapshot[i];
						});
						snapshot = null;
					}
					return 0;
				}
				nodes.forEach(function(n) {
					var m = (n.i !== 0 && String(n.k).toLowerCase().indexOf(t) >= 0) || (!isCont(n) && String(n.t === 'z' ? 'null' : n.v).toLowerCase().indexOf(t) >= 0);
					if (m) {
						hits.push(n.i);
						hitSet[n.i] = termVer;
					}
				});
				var seen = {};
				hits.forEach(function(i) {
					for (var p = nodes[i].p; p >= 0 && !seen[p]; p = nodes[p].p) {
						seen[p] = true;
						nodes[p].open = true;
					}
				});
				return hits.length;
			},
			hits : function() {
				return hits.slice();
			},
			// position of node i among the drawn rows (-1 when it is inside a closed branch)
			rowIndex : function(i) {
				var pos = 0, k = rootIsContainer ? 1 : 0;
				while (k < nodes.length) {
					if (k === i) {
						return pos;
					}
					pos++;
					k = (isCont(nodes[k]) && !nodes[k].open) ? nodes[k].e : k + 1;
				}
				return -1;
			},
			node : function(i) {
				return nodes[i];
			}
		};
	}

	// ---------------------------------------------------------------------------------------------------------------- stack trace
	// "at com.x.Y.method(Y.java:12)", also with a module prefix ("at java.base@17.0.1/java.lang.Thread.run(Thread.java:833)")
	var FRAME = /^\s*at\s+(?:[\w.$@\-]+\/)?((?:[\w$<>]+\.)*[\w$<>]+)\.([\w$<>]+)\((.*)\)\s*$/;

	function parseStack(text, packages) {
		var pk = (packages || []).filter(Boolean);
		var src = String(text || '').replace(/\r\n?/g, '\n').split('\n');
		if (src.length && src[src.length - 1] === '') {
			src.pop();
		}
		var lines = [], app = 0, lib = 0;
		src.forEach(function(raw, i) {
			var line = { n : i + 1, kind : 'text', text : raw, cls : '', method : '', loc : '', app : false };
			var m = FRAME.exec(raw);
			if (m) {
				line.kind = 'frame';
				line.cls = m[1];
				line.method = m[2];
				line.loc = m[3];
				line.app = pk.some(function(p) {
					return m[1].indexOf(p) === 0;
				});
				if (line.app) {
					app++;
				} else {
					lib++;
				}
			} else if (/^\s*\.\.\.\s*\d+\s+(more|common frames omitted)/.test(raw)) {
				line.kind = 'more';
			} else if (/^\s*Caused by:/.test(raw)) {
				line.kind = 'cause';
			} else if (/^\s*Suppressed:/.test(raw)) {
				line.kind = 'suppressed';
			} else if (i === 0 || /^[\w.$]+(Exception|Error|Throwable)\b/.test(raw)) {
				line.kind = 'exc';
			}
			lines.push(line);
		});
		return { lines : lines, app : app, lib : lib };
	}

	// the lines to draw: runs of library frames fold into one "N library frames hidden" row when hideLib is on
	function stackView(parsed, hideLib) {
		if (!hideLib) {
			return parsed.lines;
		}
		var out = [], run = 0, first = 0;
		parsed.lines.forEach(function(l) {
			if (l.kind === 'frame' && !l.app) {
				if (!run) {
					first = l.n;
				}
				run++;
				return;
			}
			if (run) {
				out.push({ n : first, kind : 'fold', text : run + ' library frame' + (run === 1 ? '' : 's') + ' hidden', count : run });
				run = 0;
			}
			out.push(l);
		});
		if (run) {
			out.push({ n : first, kind : 'fold', text : run + ' library frame' + (run === 1 ? '' : 's') + ' hidden', count : run });
		}
		return out;
	}

	// ---------------------------------------------------------------------------------------------------------------- keyed rows (JSON tree, stack trace)
	// "track by" without Angular: items are drawn into `host` in order; the element of a key is built once (build(item)) and reused for as long as the key stays in the list, so a toggle
	// that changes ten rows of four hundred touches ten elements. (ng-repeat gives every row a scope and a directive link: 400 rows measured 40 - 80 ms, this about a tenth of it.)
	function keyedList(host) {
		var cache = {};
		return {
			update : function(items, keyOf, build) {
				var next = {}, ref = host.firstChild;
				for (var i = 0; i < items.length; i++) {
					var k = keyOf(items[i]), el = cache[k] || build(items[i]);
					next[k] = el;
					if (el === ref) {
						ref = ref.nextSibling;
					} else {
						host.insertBefore(el, ref);
					}
				}
				Object.keys(cache).forEach(function(k) {
					if (!next[k] && cache[k].parentNode === host) {
						host.removeChild(cache[k]);
					}
				});
				cache = next;
			}
		};
	}

	function appendSpan(parent, cls, text) {
		var s = document.createElement('span');
		s.className = cls;
		s.textContent = text;
		parent.appendChild(s);
		return s;
	}

	// text with the matched piece in a <mark> (m = [before, match, after] or null): text nodes only
	function appendMarked(parent, cls, text, m) {
		var host = appendSpan(parent, cls, m ? '' : text);
		if (m) {
			host.appendChild(document.createTextNode(m[0]));
			var mk = document.createElement('mark');
			mk.textContent = m[1];
			host.appendChild(mk);
			host.appendChild(document.createTextNode(m[2]));
		}
		return host;
	}

	// one row of the JSON tree: <div class="ac-jt-row ac-jt-t-s is-cont is-open" role="treeitem">. The caret and the colon are css (::before / ::after), so a row is a div and two spans.
	function buildJsonRow(r, uid) {
		var el = document.createElement('div');
		el.id = uid + '-' + r.i;
		el.setAttribute('data-i', r.i);
		el.setAttribute('role', 'treeitem');
		el.setAttribute('aria-level', r.d + 1);
		el.className = 'ac-jt-row ac-jt-t-' + r.t + (r.cont ? ' is-cont' + (r.open ? ' is-open' : '') : '') + (r.hit ? ' is-hit' : '');
		if (r.cont) {
			el.setAttribute('aria-expanded', r.open ? 'true' : 'false');
		}
		el.style.paddingLeft = (8 + r.d * 16) + 'px';
		if (r.key !== '') {
			appendMarked(el, 'ac-jt-key' + (r.isIdx ? ' is-idx' : ''), r.key, r.kM);
		}
		if (r.cont) {
			appendSpan(el, 'ac-jt-sum', r.text);
		} else {
			appendMarked(el, 'ac-jt-val' + (r.long ? ' is-long' : ''), r.text, r.vM);
		}
		if (r.hint) {
			appendSpan(el, 'ac-jt-hint', r.hint);
		}
		return el;
	}

	// one line of the stack trace (a line of a frame is split into class / method / location; a <wbr> after every dot of the class name lets a long frame wrap between packages)
	function buildStackLine(l) {
		var el = document.createElement('div');
		el.className = 'ac-st-line ac-st-' + l.kind + (l.kind === 'frame' ? (l.app ? ' is-app' : ' is-lib') : '');
		appendSpan(el, 'ac-st-no', String(l.n));
		var tx = appendSpan(el, 'ac-st-tx', '');
		if (l.kind === 'frame') {
			appendSpan(tx, 'ac-st-at', 'at ');
			var cls = appendSpan(tx, 'ac-st-cls', '');
			l.cls.split('.').forEach(function(part, i) {
				if (i) {
					cls.appendChild(document.createTextNode('.'));
					cls.appendChild(document.createElement('wbr'));
				}
				cls.appendChild(document.createTextNode(part));
			});
			cls.appendChild(document.createTextNode('.'));
			appendSpan(tx, 'ac-st-fn', l.method);
			appendSpan(tx, 'ac-st-loc', '(' + l.loc + ')');
		} else {
			tx.textContent = l.kind === 'fold' ? String.fromCharCode(8943) + ' ' + l.text : l.text;
		}
		return el;
	}

	// ---------------------------------------------------------------------------------------------------------------- pager
	function pageButtons(page, pages) {
		var out = [], set = {};
		function add(p) {
			if (p >= 1 && p <= pages && !set[p]) {
				set[p] = true;
				out.push(p);
			}
		}
		[1, page - 1, page, page + 1, pages].forEach(add);
		if (page <= 3) {
			[2, 3, 4].forEach(add);
		}
		if (page >= pages - 2) {
			[pages - 3, pages - 2, pages - 1].forEach(add);
		}
		out.sort(function(a, b) {
			return a - b;
		});
		var res = [];
		out.forEach(function(p, i) {
			var prev = out[i - 1];
			if (i && p - prev === 2) {
				res.push({ k : 'p' + (p - 1), page : p - 1 });       // a gap that would hide a single page shows that page
			} else if (i && p - prev > 2) {
				res.push({ k : 'g' + p, gap : true });
			}
			res.push({ k : 'p' + p, page : p });
		});
		return res;
	}

	// ---------------------------------------------------------------------------------------------------------------- row view models (precomputed once per response row, so the templates only bind with ::)
	function prepareAuditRow(r) {
		var meta = eventMeta(r.eventType), st = splitStamp(r.dateTime), remarks = r.remarks || '';
		var failed = r.status === 'FAILED';
		// the real server leaves userName / formName / remarks / durationMs null on some rows; a failed sign-in of an UNKNOWN user has userId null and only the masked name that was typed
		// ("bo***(3)"), a wrong password has the user id and no name: such a row shows what it has, and has no user to open a timeline for (hasUser)
		r.ui = {
			meta : meta, time : st.time, date : st.date, screen : screenName(r), user : r.userName || r.userId || '-', hasUser : !!r.userId, initials : initials(r.userName || r.userId), hue : hueIndex(r.userId || r.userName),
			action : r.eventType === 'WRITE' ? (ACTIONS[r.action] || humanizeLabel(r.action || '')) : '', what : r.eventType === 'CLICK' ? humanizeLabel(remarks) : remarks, failed : failed,
			statusText : failed ? 'Failed' : 'Success', showStatus : r.eventType === 'WRITE' || failed, os : null,
			duration : r.durationMs === null || r.durationMs === undefined ? '' : duration(r.durationMs), durationLabel : r.eventType === 'LOGOUT' ? 'Session length' : 'Duration'
		};
		return r;
	}

	function statusClass(code) {
		code = Number(code);
		return code >= 500 ? 'server' : code >= 400 ? 'client' : 'other';
	}

	function shortClass(name) {
		var s = String(name || '');
		return s.slice(s.lastIndexOf('.') + 1) || s;
	}

	var STATUS_TEXT = {
		400 : 'Bad request', 401 : 'Unauthorized', 403 : 'Forbidden', 404 : 'Not found', 405 : 'Method not allowed', 409 : 'Conflict', 415 : 'Unsupported media type', 422 : 'Unprocessable',
		429 : 'Too many requests', 500 : 'Internal error', 502 : 'Bad gateway', 503 : 'Unavailable', 504 : 'Gateway timeout'
	};

	var STATUS_ICON = { server : 'fa-times-circle', client : 'fa-exclamation-triangle', other : 'fa-info-circle' };

	// exceptionClass / exceptionShort / rootCause are null for an error that is only an HTTP status (a 404, a bare 500)
	function prepareErrorRow(e) {
		var st = splitStamp(e.occurredAt), kind = statusClass(e.httpStatus), method = String(e.httpMethod || '').toUpperCase();
		e.ui = {
			kind : kind, icon : STATUS_ICON[kind], statusText : STATUS_TEXT[e.httpStatus] || (e.httpStatus >= 500 ? 'Server error' : e.httpStatus >= 400 ? 'Client error' : 'Error'), time : st.time, date : st.date,
			exc : e.exceptionShort || shortClass(e.exceptionClass), user : e.userName || e.userId || '-', repeat : Number(e.repeatCount) > 1, method : method, methodKey : method ? method.toLowerCase() : 'other',
			duration : e.durationMs === null || e.durationMs === undefined ? '-' : duration(e.durationMs)
		};
		return e;
	}

	// the full record of GET errorlog/get: the browser / OS of its user agent
	function prepareErrorDetail(d) {
		d.ui = { os : browserOs(d.userAgent) };
		return d;
	}

	// ---------------------------------------------------------------------------------------------------------------- clipboard / download / aborting
	function copyViaTextarea(text) {
		var active = document.activeElement, ta = document.createElement('textarea'), ok = false;
		ta.value = text;
		ta.setAttribute('readonly', '');
		ta.setAttribute('aria-hidden', 'true');
		ta.style.cssText = 'position:fixed;top:0;left:0;width:1px;height:1px;padding:0;border:0;opacity:0;pointer-events:none';
		document.body.appendChild(ta);
		try {
			ta.focus();
			ta.select();
			ta.setSelectionRange(0, text.length);
			ok = document.execCommand('copy');
		} catch (e) {
			ok = false;
		}
		document.body.removeChild(ta);
		if (active && active.focus) {
			try {
				active.focus();
			} catch (e2) {
				// the element left the page meanwhile
			}
		}
		return ok;
	}

	function saveBlob(blob, filename) {
		if (window.navigator && window.navigator.msSaveBlob) {
			window.navigator.msSaveBlob(blob, filename);
			return;
		}
		var url = window.URL.createObjectURL(blob), a = document.createElement('a');
		a.href = url;
		a.download = filename;
		a.style.display = 'none';
		document.body.appendChild(a);
		a.click();
		window.setTimeout(function() {
			document.body.removeChild(a);
			window.URL.revokeObjectURL(url);
		}, 1000);
	}

	function stamp(now) {
		var d = now || new Date();
		return d.getFullYear() + pad2(d.getMonth() + 1) + pad2(d.getDate()) + '_' + pad2(d.getHours()) + pad2(d.getMinutes()) + pad2(d.getSeconds());
	}

	// "attachment; filename="AuditLog_20261102_140311.xlsx"" -> the file name (the screen's own is the fallback)
	function fileNameOf(disposition, fallback) {
		var m = /filename\*?=(?:UTF-8'')?"?([^";]+)"?/i.exec(String(disposition || ''));
		return m ? decodeURIComponent(m[1]) : fallback;
	}

	// ---------------------------------------------------------------------------------------------------------------- Angular part
	var kit = {
		SEC : SEC, MIN : MIN, HOUR : HOUR, EVENT_TYPES : ['WRITE', 'VIEW', 'CLICK', 'SELECT', 'LOGIN', 'LOGOUT'], ACTION_LIST : ['ADD', 'UPDATE', 'DELETE', 'REVERSAL', 'APPROVE', 'REJECT', 'CANCEL'],
		PAGE_SIZES : [10, 25, 50, 100], JSON_CAP : JSON_CAP, FLOW : FLOW,
		eventMeta : eventMeta, num : num, cut : cut, duration : duration, fmtDate : fmtDate, parseDate : parseDate, addDays : addDays, quickRange : quickRange, splitStamp : splitStamp,
		initials : initials, hueIndex : hueIndex, humanizeState : humanizeState, humanizeLabel : humanizeLabel, screenName : screenName, escapeHtml : escapeHtml, browserOs : browserOs,
		parseColor : parseColor, toHex : toHex, contrast : contrast, deriveAccent : deriveAccent, applyAccent : applyAccent, readTheme : readTheme, writeTheme : writeTheme,
		SURFACE_DARK : SURFACE_DARK, lightSurface : lightSurface,
		buildSessions : buildSessions, summarize : summarize, flowPerRow : flowPerRow, buildFlow : buildFlow, renderFlow : renderFlow, jsonModel : jsonModel,
		parseStack : parseStack, stackView : stackView, keyedList : keyedList, buildJsonRow : buildJsonRow, buildStackLine : buildStackLine, pageButtons : pageButtons, prepareAuditRow : prepareAuditRow, prepareErrorRow : prepareErrorRow, prepareErrorDetail : prepareErrorDetail, statusClass : statusClass,
		saveBlob : saveBlob, stamp : stamp, fileNameOf : fileNameOf, copyViaTextarea : copyViaTextarea, svgEl : svgEl,
		// the sequence guard of one request slot: begin() aborts the request in flight (its $http timeout promise resolves) and numbers the new one; current() is false for an answer that was overtaken
		requestSlot : function($q) {
			var seq = 0, cancel = null;
			return {
				begin : function() {
					if (cancel) {
						cancel.resolve();
					}
					cancel = $q.defer();
					var mine = ++seq, c = cancel;
					return {
						timeout : c.promise,
						current : function() {
							return mine === seq;
						},
						done : function() {
							if (cancel === c) {
								cancel = null;
							}
						}
					};
				},
				cancel : function() {
					seq++;
					if (cancel) {
						cancel.resolve();
						cancel = null;
					}
				}
			};
		},
		// $rootScope.$onFor (stateBreadCrumbs.js) when the application has it, else the same thing by hand
		onRoot : function($rootScope, scope, name, fn) {
			if ($rootScope.$onFor) {
				return $rootScope.$onFor(scope, name, fn);
			}
			var off = $rootScope.$on(name, fn);
			scope.$on('$destroy', off);
			return off;
		},
		// a screen's own listener on window / document, removed with its scope
		listen : function(scope, target, type, fn, opts) {
			target.addEventListener(type, fn, opts || false);
			scope.$on('$destroy', function() {
				target.removeEventListener(type, fn, opts || false);
			});
		},
		announce : function(root, text) {
			var live = root && root.querySelector ? root.querySelector('.ac-live') : null;
			if (live) {
				live.textContent = '';
				live.textContent = text;
			}
		}
	};

	// both screens load this file; a second load (another ?v= token) must not register every directive again
	if (typeof window !== 'undefined' && window.angular && typeof app !== 'undefined' && !window.__acKitRegistered) {
		window.__acKitRegistered = true;
		register(app);
	}

	function register(app) {
		app.factory('acKit', ['$q', function($q) {
			kit.copy = function(text) {
				var d = $q.defer();
				text = String(text === undefined || text === null ? '' : text);
				function fallback() {
					d.resolve(copyViaTextarea(text));
				}
				if (window.navigator && window.navigator.clipboard && window.isSecureContext) {
					window.navigator.clipboard.writeText(text).then(function() {
						d.resolve(true);
					}, fallback);
				} else {
					fallback();
				}
				return d.promise;
			};
			return kit;
		}]);

		// the width class of an element (xs < 560 px, sm < 760, md < 1240, lg): css reacts to the width of the element itself, not of the window
		function watchWidth(scope, el, prefix) {
			var last = '', re = new RegExp('\\b' + prefix + '-(xs|sm|md|lg)\\b', 'g'), ro = null;
			function measure() {
				var w = el.clientWidth, cls = w < 560 ? 'xs' : w < 760 ? 'sm' : w < 1240 ? 'md' : 'lg';
				if (cls !== last) {
					el.className = el.className.replace(re, '').replace(/\s+/g, ' ').trim() + ' ' + prefix + '-' + cls;
					last = cls;
				}
			}
			measure();
			if (window.ResizeObserver) {
				ro = new window.ResizeObserver(measure);
				ro.observe(el);
			} else {
				window.addEventListener('resize', measure);
			}
			scope.$on('$destroy', function() {
				if (ro) {
					ro.disconnect();
				} else {
					window.removeEventListener('resize', measure);
				}
			});
		}

		// ------------------------------------------------------------------------------------------------------------ ac-root: accent colour, ngAnimate off, ac-w-* of the console
		app.directive('acRoot', ['$animate', 'acKit', function($animate, acKit) {
			return {
				restrict : 'A',
				link : function(scope, element) {
					try {
						// ngAnimate would inspect every row the lists add (getComputedStyle per element); the console animates with plain css classes only
						$animate.enabled(false, element);
					} catch (e) {
						// no ngAnimate
					}
					acKit.applyAccent(element[0]);
					watchWidth(scope, element[0], 'ac-w');
					// ng-bs3-datepicker appends one widget per input to <body> and never removes it: every visit of the screen would leave two more behind
					scope.$on('$destroy', function() {
						if (window.jQuery) {
							window.jQuery(element[0]).find('input').each(function() {
								var dp = window.jQuery(this).data('DateTimePicker');
								if (dp && dp.destroy) {
									dp.destroy();
								}
							});
						}
					});
				}
			};
		}]);

		// ac-measure: ac-m-* on a card, so the grid inside lays itself out for the width the card really has (the inspector may sit beside it)
		app.directive('acMeasure', function() {
			return {
				restrict : 'A',
				link : function(scope, element) {
					watchWidth(scope, element[0], 'ac-m');
				}
			};
		});

		// ------------------------------------------------------------------------------------------------------------ ac-copy="expression": copies the text the expression gives, shows "Copied"
		app.directive('acCopy', ['$timeout', 'acKit', function($timeout, acKit) {
			return {
				restrict : 'A',
				link : function(scope, element, attrs) {
					var timer = null, el = element[0];
					function onClick() {
						var text = scope.$eval(attrs.acCopy);
						acKit.copy(text).then(function(ok) {
							el.setAttribute('data-copy', ok ? 'done' : 'failed');
							acKit.announce(el.closest ? el.closest('.ac-root') : null, ok ? 'Copied to the clipboard' : 'Copy failed - select the text and press Ctrl+C');
							$timeout.cancel(timer);
							timer = $timeout(function() {
								el.removeAttribute('data-copy');
							}, 1800, false);
						});
					}
					element.on('click', onClick);
					scope.$on('$destroy', function() {
						$timeout.cancel(timer);
						element.off('click', onClick);
					});
				}
			};
		}]);

		// ------------------------------------------------------------------------------------------------------------ ac-pager: page numbers + page size
		app.directive('acPager', ['acKit', function(acKit) {
			return {
				restrict : 'E',
				scope : { page : '=', pages : '=', total : '=', size : '=', capped : '=', onPage : '&', onSize : '&' },
				template : '<nav class="ac-pager" aria-label="Pages">'
					+ '<div class="ac-pager-info" aria-live="polite" ng-bind="info"></div>'
					+ '<div class="ac-pager-ctl">'
					+ '<label class="ac-pager-size"><span>Rows</span><select class="ac-select" ng-model="local.size" ng-options="s for s in sizes" ng-change="pickSize()" aria-label="Rows per page"></select></label>'
					+ '<ul class="ac-pager-pages">'
					+ '<li><button type="button" class="ac-pg" ng-disabled="page <= 1" ng-click="go(1)" aria-label="First page" title="First page"><i class="fa fa-angle-double-left"></i></button></li>'
					+ '<li><button type="button" class="ac-pg" ng-disabled="page <= 1" ng-click="go(page - 1)" aria-label="Previous page" title="Previous page"><i class="fa fa-angle-left"></i></button></li>'
					+ '<li ng-repeat="b in buttons track by b.k"><span class="ac-pg-gap" ng-if="b.gap">&hellip;</span>'
					+ '<button type="button" class="ac-pg" ng-if="!b.gap" ng-class="{\'is-active\': b.page === page}" ng-click="go(b.page)" ng-attr-aria-current="{{b.page === page ? \'page\' : undefined}}" ng-bind="b.page"></button></li>'
					+ '<li><button type="button" class="ac-pg" ng-disabled="page >= pages" ng-click="go(page + 1)" aria-label="Next page" title="Next page"><i class="fa fa-angle-right"></i></button></li>'
					+ '<li><button type="button" class="ac-pg" ng-disabled="page >= pages" ng-click="go(pages)" aria-label="Last page" title="Last page"><i class="fa fa-angle-double-right"></i></button></li>'
					+ '</ul></div></nav>',
				link : function(scope) {
					scope.sizes = acKit.PAGE_SIZES;
					scope.local = { size : scope.size };
					function recompute() {
						var page = scope.page || 1, size = scope.size || 25, total = scope.total || 0;
						scope.local.size = size;
						scope.buttons = acKit.pageButtons(page, Math.max(1, scope.pages || 1));
						var from = total ? (page - 1) * size + 1 : 0, to = Math.min(total, page * size);
						scope.info = total ? acKit.num(from) + '\u2013' + acKit.num(to) + ' of ' + (scope.capped ? '100,000+' : acKit.num(total)) : 'No rows';
					}
					scope.go = function(p) {
						if (p >= 1 && p <= scope.pages && p !== scope.page) {
							scope.onPage({ n : p });
						}
					};
					scope.pickSize = function() {
						scope.onSize({ n : scope.local.size });
					};
					scope.$watchGroup(['page', 'pages', 'total', 'size', 'capped'], recompute);
				}
			};
		}]);

		// ------------------------------------------------------------------------------------------------------------ ac-spark: errors per bucket
		app.directive('acSpark', ['acKit', function(acKit) {
			return {
				restrict : 'E',
				scope : { series : '=', bucket : '=' },
				link : function(scope, element) {
					var host = element[0];
					function draw() {
						while (host.firstChild) {
							host.removeChild(host.firstChild);
						}
						var s = scope.series || [];
						var W = 260, H = 64, base = H - 12, top = 6, gap = 2;
						var svg = acKit.svgEl('svg', { 'class' : 'ac-spark-svg', viewBox : '0 0 ' + W + ' ' + H, preserveAspectRatio : 'none', role : 'img', 'aria-label' : 'Errors per ' + (scope.bucket || 'hour') });
						svg.appendChild(acKit.svgEl('line', { 'class' : 'ac-spark-base', x1 : 0, x2 : W, y1 : base + 0.5, y2 : base + 0.5 }));
						if (s.length) {
							var max = 1, any = false;
							s.forEach(function(b) {
								max = Math.max(max, b.total || 0);
								any = any || (b.total || 0) > 0;
							});
							if (!any) {
								svg.appendChild(acKit.svgEl('text', { 'class' : 'ac-spark-empty', x : W / 2, y : base - 16, 'text-anchor' : 'middle' }, s.length > 1 ? 'No errors from ' + s[0].label + ' to ' + s[s.length - 1].label : 'No errors in ' + s[0].label));
							}
							var bw = Math.max(2, (W - gap * (s.length - 1)) / s.length);
							s.forEach(function(b, i) {
								var x = i * (bw + gap), h = Math.max(b.total ? 2 : 0, ((b.total || 0) / max) * (base - top)), hs = Math.min(h, ((b.server || 0) / max) * (base - top));
								var g = acKit.svgEl('g', { 'class' : 'ac-spark-bar' });
								g.appendChild(acKit.svgEl('title', null, b.label + ': ' + b.total + ' error' + (b.total === 1 ? '' : 's') + (b.server ? ' (' + b.server + ' server)' : '')));
								g.appendChild(acKit.svgEl('rect', { 'class' : 'ac-spark-total', x : x, y : base - h, width : bw, height : h, rx : 1.5 }));
								if (hs > 0) {
									g.appendChild(acKit.svgEl('rect', { 'class' : 'ac-spark-server', x : x, y : base - hs, width : bw, height : hs, rx : 1.5 }));
								}
								svg.appendChild(g);
							});
							svg.appendChild(acKit.svgEl('text', { 'class' : 'ac-spark-lbl', x : 0, y : H - 1 }, s[0].label));
							if (s.length > 1) {
								svg.appendChild(acKit.svgEl('text', { 'class' : 'ac-spark-lbl', x : W, y : H - 1, 'text-anchor' : 'end' }, s[s.length - 1].label));
							}
						}
						host.appendChild(svg);
					}
					scope.$watch('series', draw);
				}
			};
		}]);

		// ------------------------------------------------------------------------------------------------------------ ac-flow-chart session="s": the SVG snake of a session
		app.directive('acFlowChart', ['acKit', function(acKit) {
			return {
				restrict : 'E',
				scope : { session : '=' },
				link : function(scope, element) {
					var host = element[0], lastKey = '', ro = null, timer = null;
					function width() {
						return host.clientWidth || (host.parentNode && host.parentNode.clientWidth) || 1000;
					}
					function draw() {
						var s = scope.session;
						if (!s) {
							return;
						}
						var per = acKit.flowPerRow(width()), key = s.id + ':' + per + ':' + s.steps.length;
						if (key === lastKey) {
							return;
						}
						lastKey = key;
						acKit.renderFlow(host, acKit.buildFlow(s, per), 'Flow of session ' + s.id + ': ' + s.steps.length + ' steps');
					}
					function later() {
						window.clearTimeout(timer);
						timer = window.setTimeout(draw, 80);
					}
					scope.$watch('session', function() {
						lastKey = '';
						draw();
					});
					if (window.ResizeObserver) {
						ro = new window.ResizeObserver(later);
						ro.observe(host);
					} else {
						window.addEventListener('resize', later);
					}
					scope.$on('$destroy', function() {
						window.clearTimeout(timer);
						if (ro) {
							ro.disconnect();
						} else {
							window.removeEventListener('resize', later);
						}
					});
				}
			};
		}]);

		// ------------------------------------------------------------------------------------------------------------ ac-json-tree data="object": expandable, searchable, copyable
		var treeSeq = 0;
		app.directive('acJsonTree', ['acKit', function(acKit) {
			return {
				restrict : 'E',
				scope : { data : '=' },
				template : '<div class="ac-jt">'
					+ '<div class="ac-jt-bar">'
					+ '<label class="ac-jt-search"><i class="fa fa-search" aria-hidden="true"></i><input type="search" class="ac-input" placeholder="Search keys and values" aria-label="Search the payload" ng-model="vm.term" ng-model-options="{debounce: 300}" ng-change="vm.find()" ng-keydown="vm.searchKey($event)"></label>'
					+ '<span class="ac-jt-hits" aria-live="polite" ng-if="vm.term"><b ng-bind="vm.hitText"></b>'
					+ '<button type="button" class="ac-btn ac-btn--icon" ng-click="vm.step(-1)" ng-disabled="!vm.hitCount" aria-label="Previous match" title="Previous match"><i class="fa fa-angle-up"></i></button>'
					+ '<button type="button" class="ac-btn ac-btn--icon" ng-click="vm.step(1)" ng-disabled="!vm.hitCount" aria-label="Next match" title="Next match"><i class="fa fa-angle-down"></i></button></span>'
					+ '<span class="ac-jt-tools">'
					+ '<button type="button" class="ac-btn ac-btn--sm" ng-click="vm.expandAll()" title="Expand every node"><i class="fa fa-expand"></i><span>Expand all</span></button>'
					+ '<button type="button" class="ac-btn ac-btn--sm" ng-click="vm.collapseAll()" title="Collapse to the top level"><i class="fa fa-compress"></i><span>Collapse all</span></button>'
					+ '<button type="button" class="ac-btn ac-btn--sm ac-btn--primary ac-copy" ac-copy="vm.json()" title="Copy the payload as JSON"><i class="fa fa-copy"></i><span class="ac-copy-t">Copy JSON</span><span class="ac-copy-ok">Copied</span><span class="ac-copy-bad">Copy failed</span></button>'
					+ '</span></div>'
					+ '<div class="ac-jt-meta"><span ng-bind="vm.meta"></span></div>'
					+ '<div class="ac-jt-body" role="tree" tabindex="0" aria-label="Request payload">'
					+ '<div class="ac-jt-rows"></div>'
					+ '<button type="button" class="ac-jt-more" ng-if="vm.hidden > 0" ng-click="vm.showMore()">Show {{vm.nextChunk}} more of {{vm.hidden}} hidden rows</button>'
					+ '</div></div>',
				controllerAs : 'vm',
				controller : ['$scope', '$element', '$timeout', function($scope, $element, $timeout) {
					var vm = this, model = null, cap = acKit.JSON_CAP, active = -1, rowList = acKit.keyedList($element[0].querySelector('.ac-jt-rows'));
					vm.uid = 'acjt' + (++treeSeq);
					vm.rows = [];
					vm.term = '';
					vm.hidden = 0;
					vm.hitCount = 0;
					vm.hitPos = -1;

					function body() {
						return $element[0].querySelector('.ac-jt-body');
					}
					function keyOf(r) {
						return r.k;
					}
					function buildRow(r) {
						return acKit.buildJsonRow(r, vm.uid);
					}
					function redraw() {
						var res = model ? model.rows(cap) : { rows : [], visible : 0 };
						vm.rows = res.rows;
						rowList.update(res.rows, keyOf, buildRow);
						vm.hidden = Math.max(0, res.visible - res.rows.length);
						vm.nextChunk = Math.min(acKit.JSON_CAP, vm.hidden);
						vm.meta = model ? acKit.num(model.count) + ' nodes' + (res.visible > res.rows.length ? ' \u00b7 showing ' + acKit.num(res.rows.length) + ' of ' + acKit.num(res.visible) + ' rows' : '') : '';
					}
					function rebuild() {
						model = $scope.data === undefined || $scope.data === null ? null : acKit.jsonModel($scope.data);
						cap = acKit.JSON_CAP;
						vm.term = '';
						vm.hitCount = 0;
						vm.hitPos = -1;
						active = -1;
						redraw();
					}
					function rowEl(i) {
						return $element[0].querySelector('[data-i="' + i + '"]');
					}
					// the active row is a plain class + the tree's aria-activedescendant, set on the DOM (no digest is needed to move it)
					function setActive(i) {
						var old = rowEl(active), el = rowEl(i), b = body();
						if (old) {
							old.classList.remove('is-active');
						}
						active = i;
						if (el) {
							el.classList.add('is-active');
							b.setAttribute('aria-activedescendant', el.id);
							el.scrollIntoView({ block : 'nearest' });
						} else {
							b.removeAttribute('aria-activedescendant');
						}
					}
					vm.json = function() {
						return JSON.stringify($scope.data, null, 2);
					};
					vm.toggle = function(i) {
						model.toggle(i);
						redraw();
					};
					vm.expandAll = function() {
						model.expandAll();
						redraw();
					};
					vm.collapseAll = function() {
						model.collapseAll();
						cap = acKit.JSON_CAP;
						redraw();
					};
					vm.showMore = function() {
						cap += acKit.JSON_CAP;
						redraw();
					};
					vm.find = function() {
						if (!model) {
							return;
						}
						vm.hitCount = model.search(vm.term);
						vm.hitPos = -1;
						vm.hitText = vm.hitCount ? vm.hitCount + (vm.hitCount === 1 ? ' match' : ' matches') : 'No match';
						redraw();
						if (vm.hitCount) {
							vm.step(1);
						}
					};
					vm.step = function(dir) {
						var hits = model.hits();
						if (!hits.length) {
							return;
						}
						vm.hitPos = (vm.hitPos + dir + hits.length) % hits.length;
						vm.hitText = (vm.hitPos + 1) + ' of ' + hits.length;
						var at = model.rowIndex(hits[vm.hitPos]);
						if (at >= cap) {
							cap = Math.ceil((at + 1) / acKit.JSON_CAP) * acKit.JSON_CAP;
							redraw();
						}
						$timeout(function() {
							setActive(hits[vm.hitPos]);
						}, 0, false);
					};
					vm.searchKey = function(ev) {
						if (ev.keyCode === 13) {
							ev.preventDefault();
							vm.step(ev.shiftKey ? -1 : 1);
						}
					};
					// keyboard on the tree (roving through aria-activedescendant): arrows move, right / left open / close, Enter or Space toggles
					vm.keydown = function(ev) {
						var list = vm.rows, k = ev.keyCode, at = -1;
						for (var i = 0; i < list.length; i++) {
							if (list[i].i === active) {
								at = i;
								break;
							}
						}
						var r = at >= 0 ? list[at] : null;
						if (k === 40 || k === 38) {
							ev.preventDefault();
							var nx = Math.max(0, Math.min(list.length - 1, at < 0 ? 0 : at + (k === 40 ? 1 : -1)));
							if (list[nx]) {
								setActive(list[nx].i);
							}
						} else if (k === 36 || k === 35) {
							ev.preventDefault();
							setActive(list[k === 36 ? 0 : list.length - 1].i);
						} else if (r && r.cont && ((k === 39 && !r.open) || (k === 37 && r.open) || k === 13 || k === 32)) {
							ev.preventDefault();
							var keep = r.i;
							vm.toggle(keep);
							$timeout(function() {
								setActive(keep);
							}, 0, false);
						}
					};
					$scope.$watch('data', rebuild);
					vm._toggleFromDom = function(i, wantFull) {
						$scope.$apply(function() {
							if (wantFull) {
								model.toggleFull(i);
								redraw();
							} else {
								vm.toggle(i);
							}
							var keep = i;
							$timeout(function() {
								setActive(keep);
							}, 0, false);
						});
					};
				}],
				link : function(scope, element, attrs, ctrl) {
					var body = element[0].querySelector('.ac-jt-body');
					function onClick(ev) {
						var row = ev.target.closest ? ev.target.closest('.ac-jt-row') : null;
						if (!row || !body.contains(row)) {
							return;
						}
						var i = Number(row.getAttribute('data-i'));
						if (ev.target.closest('.ac-jt-val.is-long')) {
							ctrl._toggleFromDom(i, true);
						} else if (row.classList.contains('is-cont')) {
							ctrl._toggleFromDom(i, false);
						}
					}
					body.addEventListener('click', onClick);
					body.addEventListener('keydown', function(ev) {
						scope.$apply(function() {
							ctrl.keydown(ev);
						});
					});
					scope.$on('$destroy', function() {
						body.removeEventListener('click', onClick);
					});
				}
			};
		}]);

		// ------------------------------------------------------------------------------------------------------------ ac-stack-trace trace="text" packages="['com.x.']"
		app.directive('acStackTrace', ['acKit', function(acKit) {
			return {
				restrict : 'E',
				scope : { trace : '=', packages : '=' },
				template : '<div class="ac-st">'
					+ '<div class="ac-st-bar">'
					+ '<span class="ac-st-counts"><b ng-bind="parsed.lines.length"></b> lines \u00b7 <b ng-bind="parsed.app"></b> application \u00b7 <b ng-bind="parsed.lib"></b> library frames</span>'
					+ '<span class="ac-st-tools">'
					+ '<label class="ac-check"><input type="checkbox" ng-model="st.hideLib" ng-change="refresh()"><span>Hide library frames</span></label>'
					+ '<button type="button" class="ac-btn ac-btn--sm ac-btn--primary ac-copy" ac-copy="trace" title="Copy the whole stack trace"><i class="fa fa-copy"></i><span class="ac-copy-t">Copy trace</span><span class="ac-copy-ok">Copied</span><span class="ac-copy-bad">Copy failed</span></button>'
					+ '</span></div>'
					+ '<div class="ac-st-body" role="log" aria-label="Stack trace" tabindex="0">'
					+ '<div class="ac-st-lines"></div>'
					+ '<button type="button" class="ac-jt-more" ng-if="hidden > 0" ng-click="more()">Show {{nextChunk}} more of {{hidden}} lines</button>'
					+ '</div></div>',
				link : function(scope, element) {
					var CAP = 500, cap = CAP, all = [], lineList = acKit.keyedList(element[0].querySelector('.ac-st-lines'));
					function keyOf(l) {
						return l.n + l.kind;
					}
					scope.st = { hideLib : false };
					scope.parsed = { lines : [], app : 0, lib : 0 };
					function refresh() {
						all = acKit.stackView(scope.parsed, scope.st.hideLib);
						scope.view = all.slice(0, cap);
						lineList.update(scope.view, keyOf, acKit.buildStackLine);
						scope.hidden = Math.max(0, all.length - cap);
						scope.nextChunk = Math.min(CAP, scope.hidden);
					}
					scope.refresh = function() {
						cap = CAP;
						refresh();
					};
					scope.more = function() {
						cap += CAP;
						refresh();
					};
					scope.$watch('trace', function() {
						scope.parsed = acKit.parseStack(scope.trace, scope.packages);
						cap = CAP;
						refresh();
					});
				}
			};
		}]);
	}

	// node test hook: the unit tests load this file with a fake `app`/`window` and read the kit from here
	if (typeof module !== 'undefined' && module.exports) {
		module.exports = { kit : kit, register : register };
	}
})(typeof window !== 'undefined' ? window.angular : undefined);
