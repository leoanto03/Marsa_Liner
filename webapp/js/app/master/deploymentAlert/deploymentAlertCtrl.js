'use strict';

/*
 * Deployment Alert admin screen.
 *
 * One screen: compose + enable a notice at the top, see/disable the live one and
 * browse recent history below. Enabling retires any open notice on the server,
 * so there is only ever one live banner.
 *
 * Note on times: AngularJS 1.4 binds <input type="datetime-local"> to a Date
 * object, so doc.startTime / doc.endTime are Dates here and are serialised to
 * the "yyyy-MM-ddTHH:mm" strings the server expects only at save time.
 */
app.controller('deploymentAlertCtrl', function($scope, $http, $interval, logger, toaster, ngDialog) {

    $scope.severityList = [
        { code : 'INFO',     name : 'Info' },
        { code : 'WARNING',  name : 'Warning' },
        { code : 'CRITICAL', name : 'Critical' }
    ];

    function blank() {
        return { noticeId : null, message : '', severity : 'WARNING',
                 startTime : null, endTime : null, durationMins : 7 };
    }
    $scope.doc = blank();
    $scope.current = null; // the live/enabled notice, drives the Disable button + preview
    $scope.history = [];

    $scope.load = function() {
        $http.get('app/deploymentAlert/current?_=' + new Date().getTime()).success(function(data) {
            $scope.current = (data && data.alert) ? data.alert : null;
            $scope.history = (data && data.alertList) ? data.alertList : [];
        }).error(function() {
            logger.logError('Unable to load deployment alerts');
        });
    };
    $scope.load();

    // Date -> "yyyy-MM-ddTHH:mm" in local time, the format the server stores/returns.
    function toLocalString(d) {
        if (!(d instanceof Date) || isNaN(d.getTime())) { return ''; }
        var p = function(n) { return (n < 10 ? '0' : '') + n; };
        return d.getFullYear() + '-' + p(d.getMonth() + 1) + '-' + p(d.getDate())
             + 'T' + p(d.getHours()) + ':' + p(d.getMinutes());
    }

    // Convenience helpers: set start to UAE "now", and derive end from a duration.
    // Uses UAE now (not the browser's) so a scheduler in any timezone still lands
    // on the correct GST instant.
    $scope.setStartNow = function() {
        $scope.doc.startTime = uaeNowDate();
        $scope.onScheduleChange();
    };
    $scope.applyDuration = function() {
        if (!($scope.doc.startTime instanceof Date) || !$scope.doc.durationMins) { return; }
        $scope.doc.endTime = new Date($scope.doc.startTime.getTime() + ($scope.doc.durationMins * 60000));
    };

    /*
     * Auto-generated message. On by default: the banner text is written from the
     * selected start time + duration and refreshed whenever either changes. The
     * prod server runs on UAE time, so the times entered are UAE (GST) and the
     * text says so, letting users in other zones convert. The moment the admin
     * edits the text themselves, auto switches off so their wording is never
     * overwritten; re-ticking the box regenerates it.
     */
    $scope.autoMessage = true;

    var MONTHS = ['Jan','Feb','Mar','Apr','May','Jun','Jul','Aug','Sep','Oct','Nov','Dec'];
    function fmtTime(d) {
        var h = d.getHours(), m = d.getMinutes(), ap = h < 12 ? 'AM' : 'PM';
        var h12 = h % 12; if (h12 === 0) { h12 = 12; }
        return h12 + ':' + (m < 10 ? '0' : '') + m + ' ' + ap;
    }
    function fmtDate(d) {
        return (d.getDate() < 10 ? '0' : '') + d.getDate() + '-' + MONTHS[d.getMonth()] + '-' + d.getFullYear();
    }
    function buildDefaultMessage() {
        var s = $scope.doc.startTime;
        if (!(s instanceof Date) || isNaN(s.getTime())) { return ''; }
        var dur = $scope.doc.durationMins;
        var tail = dur ? (' Deployment normally takes about ' + dur + ' minute' + (dur == 1 ? '' : 's') + '.') : '';
        return 'The system will be down on ' + fmtDate(s) + ' at ' + fmtTime(s)
             + ' GST (UAE time). Please plan your work accordingly.' + tail;
    }
    $scope.regenIfAuto = function() {
        if ($scope.autoMessage) { $scope.doc.message = buildDefaultMessage(); }
    };
    // Start time or duration changed: recompute end, then refresh the auto text.
    $scope.onScheduleChange = function() {
        $scope.applyDuration();
        $scope.regenIfAuto();
    };
    // Admin typed their own message -> stop auto-overwriting it.
    $scope.onMessageEdit = function() {
        $scope.autoMessage = false;
    };

    /*
     * Live UAE clock. Shown on the screen so whoever schedules can read the
     * current GST time instead of converting in their head. Returns a Date whose
     * *local* fields equal the UAE wall clock (via Intl), so it feeds the Now
     * button and datetime-local correctly whatever timezone the browser is in;
     * falls back to browser now if Intl/timeZone is unavailable.
     */
    function uaeNowDate() {
        try {
            var parts = new Intl.DateTimeFormat('en-US', {
                timeZone : 'Asia/Dubai', year : 'numeric', month : '2-digit', day : '2-digit',
                hour : '2-digit', minute : '2-digit', second : '2-digit', hour12 : false
            }).formatToParts(new Date());
            var o = {};
            for (var i = 0; i < parts.length; i++) { o[parts[i].type] = parts[i].value; }
            var hh = (o.hour === '24') ? 0 : parseInt(o.hour, 10);
            return new Date(parseInt(o.year, 10), parseInt(o.month, 10) - 1, parseInt(o.day, 10),
                            hh, parseInt(o.minute, 10), parseInt(o.second, 10));
        } catch (e) {
            return new Date();
        }
    }
    function fmtClock(d) {
        var h = d.getHours(), m = d.getMinutes(), s = d.getSeconds(), ap = h < 12 ? 'AM' : 'PM';
        var h12 = h % 12; if (h12 === 0) { h12 = 12; }
        var p = function(n) { return (n < 10 ? '0' : '') + n; };
        return fmtDate(d) + '  ' + h12 + ':' + p(m) + ':' + p(s) + ' ' + ap;
    }
    $scope.uaeNow = fmtClock(uaeNowDate());
    var clock = $interval(function() { $scope.uaeNow = fmtClock(uaeNowDate()); }, 1000);
    $scope.$on('$destroy', function() { $interval.cancel(clock); });

    $scope.severityClass = function(sev) {
        return sev === 'INFO' ? 'da-info' : (sev === 'CRITICAL' ? 'da-critical' : 'da-warning');
    };

    $scope.saveEnable = function() {
        if (!$scope.doc.message) { toaster.pop('error', 'Required', 'Please enter a message'); return; }
        if (!$scope.doc.startTime || !$scope.doc.endTime) {
            toaster.pop('error', 'Required', 'Please set start and end time'); return;
        }
        if ($scope.doc.endTime.getTime() < $scope.doc.startTime.getTime()) {
            toaster.pop('error', 'Invalid', 'End time is before start time'); return;
        }
        var payload = {
            message : $scope.doc.message,
            severity : $scope.doc.severity,
            startTime : toLocalString($scope.doc.startTime),
            endTime : toLocalString($scope.doc.endTime)
        };
        $http.post('app/deploymentAlert/save', payload).success(function(res) {
            if (res && res.success) {
                logger.logSuccess(res.message || 'Deployment alert enabled');
                $scope.doc = blank();
                $scope.load();
            } else {
                logger.logError((res && res.message) || 'Unable to save');
            }
        }).error(function() { logger.logError('Unable to save'); });
    };

    $scope.disable = function(noticeId) {
        ngDialog.openConfirm().then(function() {
            $http.get('app/deploymentAlert/disable?noticeId=' + noticeId).success(function(res) {
                if (res && res.success) {
                    logger.logSuccess(res.message || 'Deployment alert disabled');
                    $scope.load();
                } else {
                    logger.logError((res && res.message) || 'Unable to disable');
                }
            }).error(function() { logger.logError('Unable to disable'); });
        });
    };

    $scope.reset = function() {
        $scope.doc = blank();
        $scope.autoMessage = true;
    };
});
