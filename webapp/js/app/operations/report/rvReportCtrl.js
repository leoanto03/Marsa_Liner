'use strict';
app.controller('rvReportCtrl', function($scope, $stateParams, $filter, $interval, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, $timeout, ngDialog) {
    $scope.report = {
        commenceDate : '',
        complationDate : '',
        serviceList : [],
    }

    $http.get('app/commonUtility/getSectorList').success(function(data) {
        if (data.length>0) {
            $scope.sectorList = data;
            $timeout(function() {
                $('#service').multiselect('deselectAll', false);
                $('#service').multiselect('updateButtonText');
                $("#service").multiselect('rebuild');
            }, 2, false);
        }
    }).error(function(data) {
        console.log("data" + data);
    });

    $.fn.simulateClick = function() {
        return this.each(function() {
            if ('createEvent' in document) {
                var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
                evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
                this.dispatchEvent(evt);
            } else {
                this.click(); // IE
            }
        });
    }
    
    $scope.rvExport = function(addloadingSummaryData) {
        $http.post('app/performance/generateRVExcel', addloadingSummaryData).success(function(result) {
            if (result.success) {
                $("#rvExport").bind('click', function() {
                });
                $('#rvExport').simulateClick('click');
                logger.logSuccess("Exported successfully!");
            }
        }).error(function(datas){
            logger.logError("Error");
        });
    }
    
});