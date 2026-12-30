'use strict';

/*
 * Approval notifications.
 *
 * Two controllers:
 *   cbpNotificationBellCtrl - the header bell and its unread badge. Lives on every page,
 *                             so it does nothing but poll one count.
 *   cbpNotificationListCtrl - the Notifications screen.
 *
 * Notifications are raised by the Cash/Bank Payment approval chain and addressed to the
 * maker, the level 1 approver and the level 2 approver. Clicking one that carries a draft
 * number opens that draft's approval popup directly.
 */

/*
 * Route for the Notifications screen. Declared here rather than in a module route file so
 * the state and the controllers that serve it load together from one script tag.
 */
app.config([ '$stateProvider', function($stateProvider) {
    $stateProvider.state('app.general', {
        abstract : true,
        data : { title : 'General' }
    }).state('app.general.notifications', {
        url : '/general/notifications',
        data : { title : 'Notifications' },
        views : {
            "content@app" : {
                controller  : 'cbpNotificationListCtrl',
                templateUrl : 'views/general/notificationList'
            }
        }
    });
} ]);


app.controller('cbpNotificationBellCtrl', function($scope, $http, $interval, $state) {

    $scope.unreadCount = 0;

    $scope.getUnreadCount = function() {
        $http.get('app/cashbankPayment/notificationCount').success(function(data) {
            $scope.unreadCount = (data && data.success) ? (data.unreadCount || 0) : 0;
        }).error(function() {
            // Silent: a failed poll must not spam the user on every page.
            $scope.unreadCount = 0;
        });
    };
    $scope.getUnreadCount();

    $scope.goToNotifications = function() {
        $state.go('app.general.notifications');
    };

    // Same cadence as the todo panel.
    var poll = $interval(function() {
        $scope.getUnreadCount();
    }, 60000);

    $scope.$on('$destroy', function() {
        $interval.cancel(poll);
    });

    // The list screen broadcasts after marking read, so the badge updates without waiting
    // for the next poll.
    $scope.$on('cbpNotificationsRead', function(event, unreadCount) {
        $scope.unreadCount = unreadCount || 0;
    });
});


app.controller('cbpNotificationListCtrl', function($scope, $rootScope, $http, $location, $state, logger) {

    $scope.notifications = [];
    $scope.searchText    = '';
    $scope.unreadCount   = 0;
    $scope.totalCount    = 0;
    $scope.loading       = true;

    $scope.itemsByPage   = 10;
    $scope.pageCounters  = [10, 25, 50, 100];

    /*
     * Filters. All applied client-side over the loaded rows, so they respond instantly and
     * cost no round trip - the screen loads one page of drafts, not the whole history.
     */
    $scope.filter = { stage : '', paymentType : '', read : '' };

    /*
     * Stage choices, built for the signed-in user rather than fixed.
     *
     * A level 2 approver is never shown a draft sitting at level 1, so offering them
     * "Awaiting Approval 1" is a filter that can only come back empty. The list is built
     * from the levels they hold (sent with the notifications) plus whatever stages their
     * own rows are actually in - a maker sees "Rejected" because they have a rejected
     * draft to correct, not because of how they are configured.
     */
    $scope.approverLevels = [];
    $scope.stageOptions   = [ { id : '', text : 'All Stages' } ];

    function holdsLevel(level) {
        return $scope.approverLevels.indexOf(level) !== -1;
    }

    function stagePresentInRows(stage) {
        for (var i = 0; i < $scope.notifications.length; i++) {
            if ($scope.notifications[i].stage === stage) {
                return true;
            }
        }
        return false;
    }

    function buildStageOptions() {
        var options = [ { id : '', text : 'All Stages' } ];

        // Strictly the levels the user is configured for. Not widened by what happens to
        // be in their rows: a level 2 approver who also makes drafts would otherwise get
        // "Awaiting Approval 1" back the moment one of their own drafts sat at level 1,
        // and that stage is not theirs to work on whoever raised it.
        if (holdsLevel(1)) {
            options.push({ id : 'AWAITING1', text : 'Awaiting Approval 1' });
        }
        if (holdsLevel(2)) {
            options.push({ id : 'AWAITING2', text : 'Awaiting Approval 2' });
        }

        // Everyone who is on the chain at all sees outcomes.
        options.push({ id : 'APPROVED', text : 'Approved' });

        // Maker-only stages: offered when the user actually has one.
        if (stagePresentInRows('REJECTED')) {
            options.push({ id : 'REJECTED', text : 'Rejected' });
        }
        if (stagePresentInRows('REMOVED')) {
            options.push({ id : 'REMOVED', text : 'Draft Deleted' });
        }

        $scope.stageOptions = options;

        // A stage that is no longer offered must not stay selected, or the list would
        // filter on something the user can no longer see or clear.
        var stillOffered = false;
        angular.forEach(options, function(opt) {
            if (opt.id === $scope.filter.stage) {
                stillOffered = true;
            }
        });
        if (!stillOffered) {
            $scope.filter.stage = '';
        }
    }

    $scope.moduleOptions = [
        { id : '',  text : 'Cash & Bank' },
        { id : 'C', text : 'Cash Payment' },
        { id : 'B', text : 'Bank Payment' }
    ];

    $scope.readOptions = [
        { id : '',  text : 'Read & Unread' },
        { id : 'N', text : 'Unread only' },
        { id : 'Y', text : 'Read only' }
    ];

    /** Human label for a stage code; also what the search box matches on. */
    var STAGE_LABELS = {
        AWAITING1 : 'Awaiting Approval 1',
        AWAITING2 : 'Awaiting Approval 2',
        APPROVED  : 'Approved',
        REJECTED  : 'Rejected',
        REMOVED   : 'Draft Deleted'
    };

    $scope.stageLabel = function(stage) {
        return STAGE_LABELS[stage] || stage || '';
    };

    /**
     * The dropdowns, then the free-text box.
     *
     * Written as a predicate rather than chained Angular filters because the search has to
     * cover the stage label and the approver names, which are not plain fields on the row.
     */
    $scope.matchesFilters = function(row) {
        if ($scope.filter.stage && row.stage !== $scope.filter.stage) {
            return false;
        }
        if ($scope.filter.paymentType && row.paymentType !== $scope.filter.paymentType) {
            return false;
        }
        if ($scope.filter.read && row.isRead !== $scope.filter.read) {
            return false;
        }
        var text = ($scope.searchText || '').trim().toLowerCase();
        if (!text) {
            return true;
        }
        var haystack = [ row.draftNo, row.voucherNo, row.raisedByName, row.message,
                         row.level1Name, row.level2Name, $scope.stageLabel(row.stage) ]
                       .join(' ').toLowerCase();
        return haystack.indexOf(text) !== -1;
    };

    $scope.clearFilters = function() {
        $scope.filter = { stage : '', paymentType : '', read : '' };
        $scope.searchText = '';
    };

    $scope.filtersActive = function() {
        return !!($scope.filter.stage || $scope.filter.paymentType || $scope.filter.read
                  || ($scope.searchText || '').trim());
    };

    /** Rows currently passing the filters - drives both the table and the counts. */
    $scope.visibleRows = function() {
        var out = [];
        angular.forEach($scope.notifications, function(row) {
            if ($scope.matchesFilters(row)) {
                out.push(row);
            }
        });
        return out;
    };

    $scope.loadNotifications = function() {
        $scope.loading = true;
        $http.get('app/cashbankPayment/notificationList?limit=500&offset=0&_=' + new Date().getTime())
            .success(function(data) {
                $scope.notifications  = (data && data.notificationList) ? data.notificationList : [];
                $scope.approverLevels = (data && data.approverLevels) ? data.approverLevels : [];
                buildStageOptions();
                $scope.loading        = false;
            }).error(function() {
                $scope.notifications  = [];
                $scope.approverLevels = [];
                buildStageOptions();
                $scope.loading        = false;
                logger.logError("Unable to load notifications.");
            });
    };
    $scope.loadNotifications();

    /*
     * Counts are over rows, not raw notifications.
     *
     * The server still counts individual events - that is what the header bell wants, one
     * per thing that happened. This screen shows one row per draft, so counting events
     * here would print "35 unread" above twenty rows.
     */
    $scope.unreadRowCount = function() {
        var n = 0;
        angular.forEach($scope.notifications, function(row) {
            if (row.isRead !== 'Y') {
                n++;
            }
        });
        return n;
    };

    $scope.markAllAsRead = function() {
        $http.get('app/cashbankPayment/markAllNotificationsRead').success(function(data) {
            if (data && data.success) {
                angular.forEach($scope.notifications, function(row) {
                    row.isRead      = 'Y';
                    row.unreadCount = 0;
                });
                $scope.unreadCount = 0;
                $rootScope.$broadcast('cbpNotificationsRead', 0);
                logger.logSuccess("All notifications marked as read.");
            } else {
                logger.logError("Unable to mark notifications as read.");
            }
        }).error(function() {
            logger.logError("Unable to mark notifications as read.");
        });
    };

    /**
     * Opening a notification marks it read and, when it names a draft, jumps to that
     * module's draft list with the draft number so the approval popup opens on arrival.
     */
    $scope.openNotification = function(row) {
        if (row.isRead !== 'Y') {
            // draftNo marks the whole row - every event rolled into it - rather than the
            // single id the row happens to carry, which would leave it bold on reload.
            var url = 'app/cashbankPayment/markNotificationRead?notificationId=' + row.notificationId
                    + (row.draftNo ? '&draftNo=' + encodeURIComponent(row.draftNo) : '');
            $http.get(url).success(function(data) {
                    row.isRead      = 'Y';
                    row.unreadCount = 0;
                    var remaining = (data && data.unreadCount) || 0;
                    $scope.unreadCount = remaining;
                    $rootScope.$broadcast('cbpNotificationsRead', remaining);
                });
        }

        if (!row.draftNo) {
            return;
        }

        var token = row.paymentType === 'C' ? 'cashpayment'
                  : (row.paymentType === 'B' ? 'bankpayment' : 'cashbankpayment');

        // openDraftNo is picked up by the draft list controller on load.
        $location.path('/transaction/' + token + '/draft').search({ openDraftNo : row.draftNo });
    };
});
