'use strict';

/*
 * Deployment Alert banner.
 *
 * Lives in the app shell (homepagelayout.jsp), so like the notification bell it
 * does one thing: poll a single endpoint and show a dismissible strip while an
 * alert is live. The strip auto-clears once the alert's window closes (the
 * server stops returning it) or the admin disables it -- no refresh needed.
 */
app.controller('deploymentAlertBannerCtrl', function($scope, $http, $interval) {

    $scope.alert = { visible: false };

    // Per-user, per-browser dismissal so an acknowledged banner does not pop back
    // on the next poll. Keyed by notice id, so a brand-new alert still shows.
    var DISMISS_KEY = 'marsaDeploymentAlertDismissed';
    function dismissedId() {
        try { return window.localStorage.getItem(DISMISS_KEY); } catch (e) { return null; }
    }
    function rememberDismissed(id) {
        try { window.localStorage.setItem(DISMISS_KEY, String(id)); } catch (e) { /* private mode */ }
    }

    $scope.check = function() {
        $http.get('app/deploymentAlert/activeAlert?_=' + new Date().getTime()).success(function(data) {
            var a = (data && data.success) ? data.alert : null;
            if (a && a.noticeId && String(a.noticeId) !== dismissedId()) {
                $scope.alert = {
                    visible : true,
                    noticeId : a.noticeId,
                    message : a.message,
                    severity : a.severity || 'WARNING'
                };
            } else {
                $scope.alert = { visible: false };
            }
        }).error(function() {
            // Silent: the banner must never disrupt the page it rides on.
            $scope.alert = { visible: false };
        });
    };
    $scope.check();

    $scope.dismiss = function() {
        if ($scope.alert && $scope.alert.noticeId) {
            rememberDismissed($scope.alert.noticeId);
        }
        $scope.alert = { visible: false };
    };

    // Same cadence as the notification bell.
    var poll = $interval(function() { $scope.check(); }, 60000);
    $scope.$on('$destroy', function() { $interval.cancel(poll); });
});
