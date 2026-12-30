/*'use strict';*/
app.controller('flsBookingVarianceCtrl', function($scope, $timeout, $stateParams, $filter, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, FLSVARIANCE, ngDialog, LoadingSummaryErrorService) {

    $scope.activity;
    $scope.service;
    $scope.hideAddIcon = true;
    $scope.hideUploadIcon = true;
    $scope.hideEditIcon = true;
    $scope.hideBreadcrumb = true;
    $scope.pageCounters = [ 10, 25, 50, 100, 500, 1000 ];
    $scope.itemsByPage = 150;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;

    $scope.flsSlotVarianceList = {
        vessel : '',
        voyage : '',
        pol : '',
        pod : '',
        slot : 'BA1000',
        mlo : ''
    }
    $scope.defaultvesselist = [];
    $scope.defaultvoyageList = [];

    $scope.getVesselList = function() {
        var formCode = $('#form_code_id').val();
        $http.post('portCosting/vessel', formCode).success(function(data) {
            $scope.defaultvesselist = data.vesselList;
            $scope.vesselist = data.vesselList;
        });

        $http.get('app/flsSlotVariance/mlomaster').success(function(data) {
            if (data.success) {
                $scope.mloList = data.commonUtilityBean;
            }
        });
    };

    $scope.getVesselList();

    FLSVARIANCE.dropDownList().then(function(result) {
        $scope.slotList = result.data.slotList;
    });

    $scope.$watch('flsSlotVarianceList.vessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.getVoyage(newValue.id);
            $scope.voyage = '';
        } else {
            $scope.voyageList = $scope.defaultvoyageList;
            $scope.voyage = '';
            $scope.flsSlotVarianceList.voyage = ''
        }
    });
    $scope.$watch('voyage', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.getVoyagePort(newValue.id);
            $scope.getActivityList(newValue.id);
        } else {
            $scope.vessel = '';
            $scope.flsSlotVarianceList.vessel = '';
            $scope.voyageList = [];
            $scope.activity = '';
            $scope.service = '';
        }
        
    });

    $scope.getActivityList = function(data) {
        var url1 = 'invoiceGenerate/activityList?voyageId=' + data;
        $http.post(url1).success(function(data) {
            $scope.activity = data.activity;
            $scope.service = data.service;
        }).error(function(data) {
            logger.logError("Please Try Again");
        });

    }

    $scope.getVoyage = function(vesselCode) {
        FLSVARIANCE.voyageList(vesselCode).then(function(result) {
            $scope.voyageList = result.data;
        });

    }
    $scope.getVoyagePort = function(voyageCode) {
        FLSVARIANCE.port(voyageCode).then(function(result) {
            $scope.voyagePolList = result.data.listPolList;
            $scope.voyagePodList = result.data.listPodList;

          $timeout(function() {
              $('#pol').multiselect('deselectAll', false);
              $('#pol').multiselect('updateButtonText');
              $("#pol").multiselect('rebuild');
          }, 2, false);
          $timeout(function() {
              $('#pod').multiselect('deselectAll', false);
              $('#pod').multiselect('updateButtonText');
              $("#pod").multiselect('rebuild');
          }, 2, false);
        });

    }

    $('.LoadingIndicator').hide();
    $scope.flsSlotVariance = function(values, methdName) {
        if (values.vessel === "") {
            logger.logError("Please select Vessel!");
        } else if (values.voyage === "") {
            logger.logError("Please select Voyage!");
        } else if ((values.pol === values.pod) && (values.pol != "" && values.pod != "")) {
            logger.logError("Pol and Pod Should Not Be Same!");
        } else {
            var vessel = values.vessel.id;
            var voyage = values.voyage;
            var pol = values.pol === "" ? [] : values.pol;
            var pod = values.pod === "" ? [] : values.pod;
            var slot = (values.slot === "") ? "%4%" : values.slot;
            var mlo = (values.mlo === "") ? "%5%" : values.mlo;
            console.log($location.hash());
            switch (methdName) {
            case 'FinalView':
                $state.go('app.operations.loading.flsBookingVarianceView', ({
                    voyage : voyage,
                    pol : pol,
                    pod : pod,
                    slot : slot,
                    mlo : mlo
                }));
                break;
            }
        }
    }


});
'use strict';
app.factory('FLSVARIANCE', function($http) {

    return {
        dropDownList : function() {
            return $http.get('app/loadingSummary/dropDownList').then(function(result) {
                return result;
            });
        },
        voyageList : function(vesselCode) {
            var url = 'app/commonUtility/voyageList?vesselCode='+ vesselCode;
            return $http.get(url).then(function(result) {
                return result;
            });
        },
        port : function(voyageCode) {
            var url = 'app/loadingSummary/voyagePort?voyageCode=' + voyageCode;
            return $http.get(url).then(function(result) {
                return result;
            });
        }
    }

});
'use strict';
app.controller('flsBookingVarianceViewCtrl', function($scope, $stateParams, $filter, $interval, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, $timeout, ngDialog) {
    $scope.globalLoadingSummary = {
        vessel : '',
        voyage : '',
        pol : '',
        pod : '',
        slot : '',
        mlo : ''
    }

    $scope.globalLoadingSummary = $stateParams;

    $scope.loadingSummaryView = {
        vessel : '',
        voyage : '',
    }
    $scope.rows = [];

    $scope.getViewLoadingSummary = function(loadingSummary) {
        var addloadingSummaryData = {
            'voyage' : loadingSummary.voyage,
            'pol' : (loadingSummary.pol == "%2%") ? '' : loadingSummary.pol,
            'pod' : (loadingSummary.pod == "%3%") ? '' : loadingSummary.pod,
            'slot' : (loadingSummary.slot == "%4%") ? '' : loadingSummary.slot,
            'mlo' : (loadingSummary.mlo == "%5%") ? '' : loadingSummary.mlo
        }
        $http.post('app/flsSlotVariance/viewLoadingSummaryBooking', addloadingSummaryData).success(function(result) {
            if (result.success) {
                $scope.lastRefreshed = result.lastUserDtls;
                $scope.loadingSummaryView.vessel = result.vessel;
                $scope.loadingSummaryView.voyage = result.voyage;
                $scope.rows = $scope.rows.concat(result.slotLoadingSummary);
            } else {
                $scope.errorValue = result.errors[0];
                $scope.openErrorDialog($scope.errorValue);
            }
        }).error(function(data) {
            console.log("data" + data);
        });

    }

    $scope.getLastestRefreshedLog = function() {
        $http.get('app/flsSlotVariance/refrshlog').success(function(data) {
            if (data.success) {
                $scope.lastRefreshed = data.lastUserDtls;
            }
        }).error(function(data) {
            console.log("data" + data);
        });
    };

    $scope.openErrorDialog = function(errorValue) {
        $scope.errorName = errorValue;
        ngDialog.open({
            template : 'myModalContentl',
            scope : $scope,

        });
    }
    $scope.closeErrorDialog = function() {
        ngDialog.close();
        $state.go("app.operations.loading.flsBookingVariance");
    }

    /*$interval(function() {
        $scope.getLastestRefreshedLog();
    }, 60000);*/

    $scope.getViewLoadingSummary($scope.globalLoadingSummary);

    $scope.cancelloadingsummary = function() {
        $state.go("app.operations.loading.flsBookingVariance");
    }
    
    $scope.loadingvsbookingExport = function() {
        var addloadingSummaryData = {
                'voyage' : $scope.globalLoadingSummary.voyage,
                'pol' : ($scope.globalLoadingSummary.pol == "%2%") ? '' : $scope.globalLoadingSummary.pol,
                'pod' : ($scope.globalLoadingSummary.pod == "%3%") ? '' : $scope.globalLoadingSummary.pod,
                'slot' : ($scope.globalLoadingSummary.slot == "%4%") ? '' : $scope.globalLoadingSummary.slot,
                'mlo' : ($scope.globalLoadingSummary.mlo == "%5%") ? '' : $scope.globalLoadingSummary.mlo
            }
        $http.post('app/flsSlotVariance/exportLoadingSummaryBooking', addloadingSummaryData).success(function(result) {
            if (result.success) {
                $("#LoadingvsBooking_varianceExport").bind('click', function() {
                });
                $('#LoadingvsBooking_varianceExport').simulateClick('click');
                logger.logSuccess("Exported successfully!");
            }
        }).error(function(datas){
            logger.logError("Error");
        });
    }
    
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
});
