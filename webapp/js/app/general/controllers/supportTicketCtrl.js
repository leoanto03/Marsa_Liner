'use strict';

/*
 * Header IT Support ticket button - a ticket icon with a live badge, next to the bell.
 *
 *   badge  : tickets of the signed-in user in status Open / ReOpened ("99+" above 99).
 *   red    : at least one ticket waits for the user's action (pulsing "has-action" state);
 *            with no open ticket the badge then shows "!" instead of a number.
 *   click  : opens the IT Support list (ui-sref in header.jsp).
 *
 * Counts come from GET api/ITSupport/getMyTicketSummary, which works out "mine" on the server
 * from the session user. Same pattern as the bell: once at load, then every 60 seconds, and
 * errors are ignored (the button just stays calm). No loading bar for the background poll.
 *
 * refreshItTicketBadge is also exposed as window.refreshItTicketBadge so the IT Support
 * screens can refresh the badge right after a ticket changes.
 */
app.controller('supportTicketCtrl', function($scope, $http, $interval) {

    var DEFAULT_TITLE = 'IT Support Tickets';
    var POLL_MS = 60000;

    $scope.badgeText  = '';   // empty = badge hidden
    $scope.hasAction  = false;
    $scope.titleText  = DEFAULT_TITLE;

    function plural(n, one, many) {
        return n + (n === 1 ? one : many);
    }

    function apply(open, action) {
        var title = DEFAULT_TITLE;
        if (open > 0) {
            $scope.badgeText = open > 99 ? '99+' : String(open);
            title = plural(open, ' open ticket', ' open tickets');
        } else if (action > 0) {
            $scope.badgeText = '!';   // nothing open, but one waits for me: red "!" instead of a count
        } else {
            $scope.badgeText = '';
        }
        // A ticket waiting for my confirmation / approval is not "open" but still needs me.
        if (action > 0) {
            title = (open > 0 ? title + ', ' : '') + plural(action, ' needs your action', ' need your action');
        }
        $scope.hasAction = action > 0;
        $scope.titleText = title;
    }

    function refreshItTicketBadge() {
        $http.get('api/ITSupport/getMyTicketSummary', { params : { limit : 0 }, ignoreLoadingBar : true })
            .success(function(data) {
                var ok = data && data.success;
                apply(ok ? (parseInt(data.openCount, 10) || 0) : 0,
                      ok ? (parseInt(data.actionCount, 10) || 0) : 0);
            }).error(function() {
                // Silent: a failed poll must not nag on every page, and the endpoint may be
                // missing on an older server.
            });
    }

    $scope.refreshItTicketBadge = refreshItTicketBadge;
    window.refreshItTicketBadge = refreshItTicketBadge;
    refreshItTicketBadge();

    // One timer per controller; it is cancelled with the scope, so a re-rendered header cannot stack them.
    var poll = $interval(refreshItTicketBadge, POLL_MS);

    $scope.$on('$destroy', function() {
        $interval.cancel(poll);
        if (window.refreshItTicketBadge === refreshItTicketBadge) {
            delete window.refreshItTicketBadge;
        }
    });
});
