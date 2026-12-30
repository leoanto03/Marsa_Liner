'use strict';

/**
 * Catalina console log viewer.
 *
 * Reads through app/serverLog/read, which can open any log file in the Tomcat
 * logs directory - not just the live catalina.out - and reconstructs a
 * wall-clock time for every line. That matters because the logback console
 * pattern is "%-4relative ...", so application lines carry milliseconds since
 * JVM start rather than a date; the server derives the real time from Tomcat's
 * own dated lines.
 *
 * If that endpoint is not deployed yet the controller falls back to the older
 * app/portMaster/getFile, which returns a fixed block of untimed lines.
 */
app.controller('consolerrorListCtrl', function($scope, $stateParams, $state, $http,
        $location, ngDialog, logger, utilsService, $interval, $timeout, $sce) {

    /* ── View state ─────────────────────────────────────────────────── */
    $scope.view = {
        path        : '',       // blank means the server's default console log
        mode        : 'TAIL',   // TAIL | RANGE | HEAD
        fromDate    : '',
        toDate      : '',
        lines       : 500,
        search      : '',
        newestFirst : false,
        wrap        : false,
        hideTrace   : false,
        showTime    : true,
        follow      : true,
        autoRefresh : false,
        intervalSec : 10
    };

    $scope.levels = { error: true, warn: true, info: true, debug: true, other: true };

    $scope.logFiles     = [];
    $scope.allLines     = [];
    $scope.visibleLines = [];
    $scope.searchActive = false;

    $scope.loading      = false;
    $scope.loadError    = '';
    $scope.lastRefresh  = null;
    $scope.fetchedCount = 0;
    $scope.matchCount   = 0;
    $scope.counts       = { error: 0, warn: 0 };
    $scope.isFullscreen = false;
    $scope.legacyMode   = false;   // true when the fallback endpoint was used
    $scope.meta         = null;    // scan stats from the server

    var refreshPromise = null;
    var filterPromise  = null;
    var searchPromise  = null;

    /* ── Line classification ────────────────────────────────────────── */

    var LEVEL_RE = /\b(SEVERE|FATAL|ERROR|WARNING|WARN|INFO|DEBUG|TRACE)\b/;
    var TRACE_RE = /^\s+at\s|^\s*(?:Caused by:|\.\.\.\s*\d+\s+more)/;

    function classify(text) {
        if (TRACE_RE.test(text)) { return 'trace'; }
        var head  = text.length > 160 ? text.substring(0, 160) : text;
        var match = LEVEL_RE.exec(head);
        if (!match) { return 'other'; }
        switch (match[1]) {
            case 'SEVERE':
            case 'FATAL':
            case 'ERROR':   return 'error';
            case 'WARNING':
            case 'WARN':    return 'warn';
            case 'INFO':    return 'info';
            default:        return 'debug';
        }
    }

    /* ── Log file list ──────────────────────────────────────────────── */

    $scope.loadLogFiles = function() {
        $http({
            url     : 'app/serverLog/list',
            method  : 'post',
            data    : {},
            headers : { 'Accept': 'application/json', 'Content-Type': 'application/json' }
        }).success(function(data) {
            if (data.success === true) {
                $scope.logFiles = data.files || [];
                // Default to whichever file the server considers current.
                if (!$scope.view.path) {
                    for (var i = 0; i < $scope.logFiles.length; i++) {
                        if ($scope.logFiles[i].current) {
                            $scope.view.path = $scope.logFiles[i].fullPath;
                            break;
                        }
                    }
                }
            }
        }).error(function() {
            // Not fatal - the reader falls back to the server's default log.
            $scope.logFiles = [];
        });
    };

    $scope.onLogFileChange = function() {
        $scope.view.mode = 'TAIL';
        $scope.refresh();
    };

    /* ── Fetch ──────────────────────────────────────────────────────── */

    $scope.refresh = function() {
        $scope.loading   = true;
        $scope.loadError = '';

        var payload = {
            path     : $scope.view.path,
            mode     : $scope.view.mode,
            fromDate : $scope.view.fromDate,
            toDate   : $scope.view.toDate,
            maxLines : parseInt($scope.view.lines, 10) || 500,
            search   : $scope.view.search
        };

        $http({
            url     : 'app/serverLog/read',
            method  : 'post',
            data    : payload,
            headers : { 'Accept': 'application/json', 'Content-Type': 'application/json' }
        }).success(function(data) {
            $scope.loading    = false;
            $scope.legacyMode = false;

            if (data.success !== true) {
                $scope.loadError = data.message || 'Could not read that log.';
                $scope.allLines  = [];
                applyFilter();
                return;
            }

            $scope.meta = data;
            $scope.allLines = (data.lines || []).map(function(l) {
                return {
                    n      : l.lineNo,
                    text   : l.text,
                    cls    : classify(l.text || ''),
                    ts     : l.timestamp,
                    origin : l.timeOrigin
                };
            });

            finishLoad();

        }).error(function(resp, status) {
            // 404 means the new endpoint is not deployed; anything else is a
            // real failure but the older reader is still worth trying.
            legacyFetch(status);
        });
    };

    /** Older endpoint: a fixed block of lines with no timestamps. */
    function legacyFetch(status) {
        $http.get('app/portMaster/getFile').success(function(response) {
            $scope.loading    = false;
            $scope.legacyMode = true;
            $scope.meta       = null;

            var raw = (response && response.getTextList) ? response.getTextList : [];
            var clean = [];
            for (var i = 0; i < raw.length; i++) {
                if (raw[i] !== null && raw[i] !== undefined) { clean.push(raw[i]); }
            }
            clean.reverse();

            $scope.allLines = clean.map(function(text, idx) {
                return { n: idx + 1, text: text, cls: classify(text), ts: '', origin: 'NONE' };
            });

            finishLoad();
        }).error(function() {
            $scope.loading   = false;
            $scope.allLines  = [];
            $scope.loadError = 'Could not read the log file (status ' + (status || '?') + '). '
                             + 'It may be missing, or not readable by the Tomcat user.';
            applyFilter();
        });
    }

    function finishLoad() {
        $scope.fetchedCount = $scope.allLines.length;
        $scope.counts.error = countOf('error');
        $scope.counts.warn  = countOf('warn');
        $scope.lastRefresh  = new Date();
        applyFilter();
    }

    function countOf(cls) {
        var n = 0;
        for (var i = 0; i < $scope.allLines.length; i++) {
            if ($scope.allLines[i].cls === cls) { n++; }
        }
        return n;
    }

    /* ── Date helpers ───────────────────────────────────────────────── */

    function isoDay(d) {
        function pad(x) { return (x < 10 ? '0' : '') + x; }
        return d.getFullYear() + '-' + pad(d.getMonth() + 1) + '-' + pad(d.getDate());
    }

    /** Load a whole day - the common "what happened on X" question. */
    $scope.showDay = function(offsetDays) {
        var d = new Date();
        d.setDate(d.getDate() + (offsetDays || 0));
        $scope.view.mode     = 'RANGE';
        $scope.view.fromDate = isoDay(d);
        $scope.view.toDate   = isoDay(d);
        $scope.refresh();
    };

    $scope.applyRange = function() {
        if (!$scope.view.fromDate && !$scope.view.toDate) {
            logger.logError('Enter a From or To date first.');
            return;
        }
        $scope.view.mode = 'RANGE';
        $scope.refresh();
    };

    $scope.backToTail = function() {
        $scope.view.mode     = 'TAIL';
        $scope.view.fromDate = '';
        $scope.view.toDate   = '';
        $scope.refresh();
    };

    /* ── Download ───────────────────────────────────────────────────── */

    /** Downloads the whole log file straight from the server. */
    $scope.downloadFile = function() {
        var path = $scope.view.path;
        if (!path) {
            logger.logError('Choose a log file first.');
            return;
        }
        window.location.href = 'app/serverLog/download?path=' + encodeURIComponent(path);
    };

    /** Downloads only what is on screen, timestamps included. */
    $scope.downloadView = function() {
        if (!$scope.visibleLines.length) {
            logger.logError('Nothing to download.');
            return;
        }
        var text = $scope.visibleLines.map(function(l) {
            return ($scope.view.showTime && l.ts ? '[' + l.ts + '] ' : '') + l.text;
        }).join('\n');

        var blob = new Blob([text], { type: 'text/plain;charset=utf-8;' });
        var url  = URL.createObjectURL(blob);
        var a    = document.createElement('a');
        a.href   = url;
        a.download = 'log_view_' + new Date().toISOString().slice(0,19).replace(/[:T]/g,'-') + '.log';
        document.body.appendChild(a);
        a.click();
        $timeout(function() {
            document.body.removeChild(a);
            URL.revokeObjectURL(url);
        }, 500);
    };

    /* ── Filtering (client side, over what was fetched) ─────────────── */

    function escapeHtml(s) {
        return s.replace(/&/g, '&amp;').replace(/</g, '&lt;').replace(/>/g, '&gt;');
    }

    function escapeRegex(s) {
        return s.replace(/[.*+?^${}()|[\]\\]/g, '\\$&');
    }

    function applyFilter() {
        var term    = ($scope.view.search || '').trim();
        var hasTerm = term.length > 0;
        var re      = hasTerm ? new RegExp(escapeRegex(term), 'gi') : null;

        var out = [];
        for (var i = 0; i < $scope.allLines.length; i++) {
            var ln = $scope.allLines[i];

            if (!$scope.levels[ln.cls]) { continue; }
            if ($scope.view.hideTrace && ln.cls === 'trace') { continue; }

            if (hasTerm) {
                re.lastIndex = 0;
                out.push({
                    n: ln.n, cls: ln.cls, text: ln.text, ts: ln.ts, origin: ln.origin,
                    html: $sce.trustAsHtml(
                        escapeHtml(ln.text).replace(re, '<span class="lv-hit">$&</span>'))
                });
            } else {
                out.push(ln);
            }
        }

        if ($scope.view.newestFirst) { out.reverse(); }

        $scope.searchActive = hasTerm;
        $scope.visibleLines = out;
        $scope.matchCount   = out.length;

        if ($scope.view.follow) { scrollToNewest(); }
    }

    function scheduleFilter() {
        if (filterPromise) { $timeout.cancel(filterPromise); }
        filterPromise = $timeout(applyFilter, 120);
    }

    /*
     * The search term goes to the server so it covers the whole file rather
     * than only the slice already loaded. It is debounced generously since
     * each change re-reads the log.
     */
    $scope.$watch('view.search', function(now, before) {
        if (now === before) { return; }
        if (searchPromise) { $timeout.cancel(searchPromise); }
        searchPromise = $timeout(function() { $scope.refresh(); }, 450);
    });

    $scope.$watch('view.hideTrace', scheduleFilter);
    $scope.$watch('view.newestFirst', scheduleFilter);
    $scope.$watchCollection('levels', scheduleFilter);

    $scope.toggleLevel = function(level) {
        $scope.levels[level] = !$scope.levels[level];
    };

    $scope.clearSearch = function() {
        $scope.view.search = '';
    };

    $scope.showAllLevels = function() {
        angular.forEach($scope.levels, function(v, k) { $scope.levels[k] = true; });
    };

    $scope.errorsOnly = function() {
        $scope.levels = { error: true, warn: true, info: false, debug: false, other: false };
    };

    /* ── Scrolling ──────────────────────────────────────────────────── */

    function scrollToNewest() {
        $timeout(function() {
            var el = document.getElementById('lvBody');
            if (!el) { return; }
            el.scrollTop = $scope.view.newestFirst ? 0 : el.scrollHeight;
        }, 0);
    }

    $scope.scrollTop = function() {
        var el = document.getElementById('lvBody');
        if (el) { el.scrollTop = 0; }
    };

    $scope.scrollBottom = function() {
        var el = document.getElementById('lvBody');
        if (el) { el.scrollTop = el.scrollHeight; }
    };

    /* ── Auto refresh ───────────────────────────────────────────────── */

    function stopAutoRefresh() {
        if (refreshPromise) {
            $interval.cancel(refreshPromise);
            refreshPromise = null;
        }
    }

    function startAutoRefresh() {
        stopAutoRefresh();
        var secs = parseInt($scope.view.intervalSec, 10);
        if (isNaN(secs) || secs < 2) { secs = 10; }
        refreshPromise = $interval($scope.refresh, secs * 1000);
    }

    $scope.toggleAutoRefresh = function() {
        if ($scope.view.autoRefresh) { startAutoRefresh(); } else { stopAutoRefresh(); }
    };

    $scope.$watch('view.intervalSec', function() {
        if ($scope.view.autoRefresh) { startAutoRefresh(); }
    });

    /* ── Copy ───────────────────────────────────────────────────────── */

    $scope.copyLog = function() {
        var text = $scope.visibleLines.map(function(l) {
            return ($scope.view.showTime && l.ts ? '[' + l.ts + '] ' : '') + l.text;
        }).join('\n');

        if (!text) { logger.logError('Nothing to copy.'); return; }

        if (navigator.clipboard && window.isSecureContext) {
            navigator.clipboard.writeText(text).then(function() {
                logger.logSuccess($scope.visibleLines.length + ' line(s) copied.');
            });
        } else {
            var ta = document.createElement('textarea');
            ta.value = text;
            ta.style.position = 'fixed';
            ta.style.opacity  = '0';
            document.body.appendChild(ta);
            ta.select();
            try {
                document.execCommand('copy');
                logger.logSuccess($scope.visibleLines.length + ' line(s) copied.');
            } catch (e) {
                logger.logError('Copy failed.');
            }
            document.body.removeChild(ta);
        }
    };

    /* ── Fullscreen ─────────────────────────────────────────────────── */

    $scope.toggleFullscreen = function() {
        $scope.isFullscreen = !$scope.isFullscreen;
        var el = document.getElementById('lvPanel');
        if (!el) { return; }
        if ($scope.isFullscreen) {
            el.className += ' lv-fullscreen';
            document.body.style.overflow = 'hidden';
        } else {
            el.className = el.className.replace(/\s*lv-fullscreen/, '');
            document.body.style.overflow = '';
        }
    };

    /* ── JS/JSP File Override (routes to its own screen) ──────────────── */

    $scope.openFileOverride = function() {
        $state.go('app.master.fileoverride.list');
    };

    /* ── Teardown ───────────────────────────────────────────────────── */

    $scope.$on('$destroy', function() {
        stopAutoRefresh();
        if (filterPromise) { $timeout.cancel(filterPromise); }
        if (searchPromise) { $timeout.cancel(searchPromise); }
        document.body.style.overflow = '';
    });

    $scope.loadLogFiles();
    $scope.refresh();
});
