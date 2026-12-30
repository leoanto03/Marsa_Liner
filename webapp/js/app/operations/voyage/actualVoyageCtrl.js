'use strict';
app.factory('ACTUALVOYAGE', function($http, $q, logger) {
    var ACTUALVOYAGE = new Object();
    ACTUALVOYAGE.getActualVoyageList = function(obj) {
        var voyageData = $q.defer();
        var List;
        $http.post('voyage/actualVoyage/getActualVoyageList', obj).success(function(actualVoyageResultBean) {
            if (actualVoyageResultBean.success = true) {
                voyageData.resolve(actualVoyageResultBean);
            } else {
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return voyageData.promise;
    }

    ACTUALVOYAGE.getActualVoyagefilterList = function(obj) {
        var voyageData = $q.defer();
        var List;
        $http.post('voyage/actualVoyage/getActualVoyagefilterList', obj).success(function(actualVoyageResultBean) {
            if (actualVoyageResultBean.success = true) {
                voyageData.resolve(actualVoyageResultBean);
            } else {
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return voyageData.promise;
    }

    ACTUALVOYAGE.getActualVoyageViewList = function(obj) {
        var voyageData = $q.defer();
        var List;
        $http.post('voyage/actualVoyage/getActualVoyageViewList', obj).success(function(actualVoyageResultBean) {
            if (actualVoyageResultBean.success = true) {
                voyageData.resolve(actualVoyageResultBean);
            } else {
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return voyageData.promise;
    }
    return ACTUALVOYAGE;

})

// ─── LIST controller — only this block is changed ────────────────────────────
app.controller('actualVoyageCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, ACTUALVOYAGE, $state, sharedProperties) {
    $scope.voyageList = [];
    $scope.actualVoyageList = [];
    $scope.rowCollection = [];

    // Third Party = voyage.third_party 'T', everything else Own; the tabs filter the loaded list
    $scope.voyageTab = 'OWN';
    $scope.voyageTabCount = { own: 0, third: 0 };
    $scope.voyageHeader = {
        voyageId : '',
        actualStartDate : '',
        actualEndDate : '',
        status : ''
    };
    
 // In actualVoyageCtrl:
    $scope.statusList = [
        { id: 'Close', text: 'Closed' },
        { id: 'Completed', text: 'Completed' },
        { id: 'Ongoing', text: 'Ongoing' },
        { id: 'Scheduled', text: 'Scheduled' }
    ];

    // Parse "DD/MM/YYYY HH:mm:ss" → ms for column sort keys.
    // Returns 0 safely when date is null/empty (no crash).
    function parseDateToMs(dateStr) {
        if (!dateStr || dateStr.trim() === '') return 0;
        try {
            var parts    = dateStr.split(' ');
            var datePart = parts[0].split('/').reverse().join('/');
            var timePart = parts[1] || '00:00:00';
            var ms = Date.parse(datePart + ' ' + timePart);
            return isNaN(ms) ? 0 : ms;
        } catch(e) { return 0; }
    }

    // Exposed to JSP: returns true when the given date string is in the past.
    // Used to derive "Completed" status for voyages whose end date has passed.
    $scope.isEndDatePassed = function(dateStr) {
        var ms = parseDateToMs(dateStr);
        return ms > 0 && ms < Date.now();
    };
    
    // Exposed to JSP: returns true when the given date string is still in the future.
// Used to derive "Scheduled" status for voyages that haven't started yet.
$scope.isStartDateFuture = function(dateStr) {
    var ms = parseDateToMs(dateStr);
    return ms > 0 && ms > Date.now();
};

    // ── Booking / Loading / BL / freight invoice progress ──────────────────
    // Fetched separately from the list so the (optimised) list query is left
    // alone. Counts are booking lines. opsStatus / finStatus fill the Ops. and
    // Fin. Status columns; overallStatus (from opsStatus) colours the info icon.
    $scope.loadProgressRollup = function(voyageRows) {
        if (!voyageRows || voyageRows.length === 0) return;

        var voyageIds = [];
        for (var i = 0; i < voyageRows.length; i++) {
            if (voyageRows[i].voyageId) voyageIds.push(voyageRows[i].voyageId);
        }
        if (voyageIds.length === 0) return;

        $scope.progressLoaded = false;

        $http.post('voyage/actualVoyage/getVoyageProgressRollup', voyageIds).success(function(rollupList) {
            var byVoyage = {};
            for (var r = 0; r < rollupList.length; r++) {
                byVoyage[rollupList[r].voyageId] = rollupList[r];
            }
            for (var v = 0; v < voyageRows.length; v++) {
                var progress = byVoyage[voyageRows[v].voyageId] || null;
                voyageRows[v].progress = progress;
                // Sort keys for the Ops. / Fin. Status columns: Pending, Partial, Completed
                voyageRows[v].opsStatusOrder = progress ? statusOrder(progress.opsStatus) : 9;
                voyageRows[v].finStatusOrder = progress ? statusOrder(progress.finStatus) : 9;
            }
            $scope.progressLoaded = true;
        }).error(function() {
            // Progress is supplementary — a failure here must not blank the list
            $scope.progressLoaded = true;
            $log.error('Unable to load voyage progress rollup');
        });
    }

    // Tooltip text for the icon, so the roll-up is readable without opening it
    $scope.progressTitle = function(actualVoyage) {
        var p = actualVoyage.progress;
        if (!p) return 'Booking / Loading / BL / Freight Invoice status';
        return 'Ops. ' + $scope.voyageStatusLabel(p.opsStatus) + ': ' + $scope.opsStatusTitle(p)
            + ' | Freight invoiced ' + p.invDoneTotal + '/' + p.invExpectedTotal;
    }

    function statusOrder(code) {
        if (code === 'P') return 1;
        if (code === 'A') return 2;
        if (code === 'C') return 3;
        return 9;
    }

    // Ops. / Fin. Status: 'C' completed, 'A' partial, 'P' pending
    $scope.voyageStatusLabel = function(code) {
        if (code === 'C') return 'Completed';
        if (code === 'A') return 'Partial';
        return 'Pending';
    }

    $scope.opsStatusTitle = function(p) {
        return p.bookedTotal + ' booking lines, ' + p.loadedTotal + ' loaded, BL ' + p.blCreatedTotal + '/' + p.blExpectedTotal;
    }

    // Estimate: 'N' not created, 'P' nothing posted, 'A' part posted, 'C' all posted (counted in posted lines)
    $scope.estimateLabel = function(p) {
        if (!p || p.estimateStatus === 'N') return 'Not created';
        var count = p.estLinesTotal > 0 ? ' ' + p.estPostedTotal + '/' + p.estLinesTotal : '';
        if (p.estimateStatus === 'C') return 'Posted' + count;
        if (p.estimateStatus === 'A') return 'Partially posted' + count;
        return 'Not posted' + count;
    }

    $scope.finStatusTitle = function(p) {
        return 'Freight invoiced ' + p.invDoneTotal + '/' + p.invExpectedTotal + ', estimate ' + $scope.estimateLabel(p);
    }

    $scope.showVoyageProgress = function(actualVoyage) {
        $scope.progressVoyage  = actualVoyage;
        $scope.progressPorts   = [];
        $scope.progressLoading = true;

        ngDialog.open({
            template : 'voyageProgressModal',
            scope    : $scope,
            className: 'ngdialog-theme-default ngdialog-voyage-progress'
        });

        $http.get('voyage/actualVoyage/getVoyagePortProgress?voyageId=' + actualVoyage.voyageId).success(function(portList) {
            $scope.progressPorts   = portList;
            $scope.progressLoading = false;
        }).error(function() {
            $scope.progressLoading = false;
            logger.logError("Error Please Try Again");
        });
    }

    // 'C' completed, 'A' partial, 'P' pending, 'NA' not applicable
    $scope.progressLabel = function(code, done, total) {
        if (code === 'C')  return 'Completed';
        if (code === 'A')  return 'Partial ' + done + '/' + total;
        if (code === 'NA') return '-';
        return 'Pending';
    }

    $scope.progressClass = function(code) {
        if (code === 'C')  return 'status-badge status-progress-done';
        if (code === 'A')  return 'status-badge status-progress-partial';
        if (code === 'NA') return 'status-badge status-progress-na';
        return 'status-badge status-progress-pending';
    }

    $scope.closeProgressDialog = function() {
        ngDialog.close();
    }
    // ── end progress block ───────────────────────────────────────────────────

    $scope.applyVoyageTab = function() {
        var list = $scope.actualVoyageList || [];
        var own = [];
        var third = [];
        for (var i = 0; i < list.length; i++) {
            if (list[i].thirdParty === 'T') {
                third.push(list[i]);
            } else {
                own.push(list[i]);
            }
        }
        $scope.voyageTabCount = { own: own.length, third: third.length };
        $scope.rowCollection = $scope.voyageTab === 'THIRD' ? third : own;
    }

    $scope.selectVoyageTab = function(tab) {
        $scope.voyageTab = tab;
        $scope.applyVoyageTab();
    }

    $scope.getActualVoyageList = function() {
        $scope.tempList = ACTUALVOYAGE.getActualVoyageList($scope.voyageHeader);
        $scope.tempList.then(function(data) {
            $scope.actualVoyageList = data.actualVoyageList;
            $scope.voyageList = data.voyageList;
            console.log($scope.actualVoyageList);
            $scope.applyVoyageTab();

            // Attach sort keys — null-safe so missing dates don't crash the loop
            for (var i = 0; i < data.actualVoyageList.length; i++) {
                data.actualVoyageList[i].vesselName1 = parseDateToMs(data.actualVoyageList[i].actualStartDate);
                data.actualVoyageList[i].voyageId1   = parseDateToMs(data.actualVoyageList[i].actualEndDate);
            }

            $scope.loadProgressRollup($scope.actualVoyageList);
        });
    }

    $scope.getActualVoyageListFiltr = function() {
        $scope.tempList = ACTUALVOYAGE.getActualVoyagefilterList($scope.voyageHeader);
        $scope.tempList.then(function(data) {
            $scope.actualVoyageList = data.actualVoyageList;
            $scope.voyageList = data.voyageList;
            console.log($scope.actualVoyageList);
            $scope.applyVoyageTab();

            // Same null-safe sort keys for filter results
            for (var i = 0; i < data.actualVoyageList.length; i++) {
                data.actualVoyageList[i].vesselName1 = parseDateToMs(data.actualVoyageList[i].actualStartDate);
                data.actualVoyageList[i].voyageId1   = parseDateToMs(data.actualVoyageList[i].actualEndDate);
            }

            $scope.loadProgressRollup($scope.actualVoyageList);
        });
    }

    $scope.viewVoyage = function(objVoyage) {
        console.log(objVoyage);
        $location.url('operations/voyage/actualVoyage/view?voyageId=' + objVoyage.voyageId + '&vesselName=' + objVoyage.vesselName + '&vesselCode=' + objVoyage.vesselCode);
    }

    $scope.getActualVoyageList();

    $scope.searchActualVoyage = function() {
        $scope.getActualVoyageListFiltr();
    }

    // Excel of the current search: one sheet per tab (Own / Third Party), with the Ops. / Fin. Status columns
    $scope.exportActualVoyageList = function() {
        // Unfiltered export pulls every voyage, so at least one filter must be chosen
        var h = $scope.voyageHeader || {};
        var hasFilter = [h.voyageId, h.status, h.actualStartDate, h.actualEndDate].some(function(v) {
            return v !== undefined && v !== null && String(v).trim() !== '';
        });
        if (!hasFilter) {
            logger.logError('Please select at least one filter: Voyage, Status, Schedule Start Date or Schedule End Date.');
            return;
        }
        $http.post('voyage/actualVoyage/exportActualVoyageList', $scope.voyageHeader).success(function(data) {
            if (data.success === true && data.filePath) {
                var link = document.createElement('a');
                link.href = 'filePath/' + encodeURIComponent(data.filePath);
                link.download = 'Actual_Voyage_List.xlsx';
                document.body.appendChild(link);
                link.click();
                document.body.removeChild(link);
                logger.logSuccess('Actual Voyage list exported.');
            } else {
                logger.logError(data.errorMessage || 'Unable to export the Actual Voyage list.');
            }
        }).error(function() {
            logger.logError('Unable to export the Actual Voyage list.');
        });
    }
});
// ─── END of list controller changes ──────────────────────────────────────────


// ─── View controller — COMPLETELY UNCHANGED from original ────────────────────
app.controller('actualVoyageViewCtrl', function($scope, $stateParams, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, ACTUALVOYAGE, $state, sharedProperties) {
    $scope.viewRowCollection = [];
    $scope.actualVoyageDtlList = [];
    
    $scope.voyageHeader = {
        vesselCode : '',
        voyageId : '',
        actualStartDate : '',
        actualEndDate : '',
        activityType : '',
        serviceName : '',
        totalPortTime : '',
        totalSteamingTime : '',
        totalVoyageTime : '',
        vesselName : '',
        lastModifiedBy:'',
        closedBy:'',
        lastModifiedDt:''
    };
    $scope.feedbackData = {
        booking : '',
        bookingratingCode : '',
        planning : '',
        planningratingCode : '',
        operation : '',
        operationratingCode : '',
        trade : '',
        traderatingCode : '',
        transhipment : '',
        transhipmentratingCode : '',
        bunkerratingCode : '',
        bunker : '',
        agentratingCode:'',
        agent :'',
        voyage:'',
    };

    $scope.completionDateObj = {
        voyageId : '',
        completionDate : '',
        completionStatus : '',
        bunkerOffHireFromFo: 0,
        bunkerOffHireFromFoRate: 0,
        bunkerOffHireFromDo: 0,
        bunkerOffHireFromDoRate: 0,
        bunkerOffHireFromLsmgo: 0,
        bunkerOffHireFromLsmgoRate: 0,
        bunkerOffHireFromVlsfo: 0,
        bunkerOffHireFromVlsfoRate: 0
    };
    
    $scope.closeVoyageDelayReason = '';
    $scope.totalPortTime = 0;
    $scope.totalSteamingTime = 0;
    $scope.totalVoyageTime = 0;

    $scope.getActualVoyageViewList = function(obj) {
        $scope.tempList = ACTUALVOYAGE.getActualVoyageViewList(obj);
        $scope.tempList.then(function(data) {
            $scope.viewRowCollection = [];
            console.log(data)
            $scope.voyageHeader = data.actualVoyageHdrList[0];
            $scope.userid = data.userid;
			$scope.lastModifiedBy = $scope.voyageHeader.lastModifiedBy;
			$scope.closedBy = $scope.voyageHeader.closedBy;
            $scope.actualVoyageDtlList = data.actualVoyageDtlList;
            $scope.completionDateObj = data.completionDateBean;
            $scope.startDatee = data.prevStartComplDate;
            $scope.viewRowCollection = $scope.viewRowCollection.concat($scope.actualVoyageDtlList);
            $scope.timeCalculation($scope.actualVoyageDtlList);
            $scope.averageSpeed = Math.round(data.averageSpeed * 10) / 10;
            if ($scope.completionDateObj.completionStatus == 'Close' || $scope.completionDateObj.completionStatus == 'Draft' ) {
                $('#close_voyage_btn').hide();
                $http.get('voyage/actualVoyage/getQuantity?voyageId=' + voyageId).success(function(data) {
                    console.log(data);
                    $scope.completionDateObj.bunkerOffHireFromFo=data.bunkerOffHireFromFo;
                    $scope.completionDateObj.bunkerOffHireFromFoRate=data.bunkerOffHireFromFoRate;
                    $scope.completionDateObj.bunkerOffHireFromDo=data.bunkerOffHireFromDo;
                    $scope.completionDateObj.bunkerOffHireFromDoRate=data.bunkerOffHireFromDoRate;
                    $scope.completionDateObj.bunkerOffHireFromLsmgo=data.bunkerOffHireFromLsmgo;
                    $scope.completionDateObj.bunkerOffHireFromLsmgoRate=data.bunkerOffHireFromLsmgoRate;
                    $scope.completionDateObj.bunkerOffHireFromVlsfo=data.bunkerOffHireFromVlsfo;
                    $scope.completionDateObj.bunkerOffHireFromVlsfoRate=data.bunkerOffHireFromVlsfoRate;
                }).error(function(data) {
                });
            } else {
				$scope.completionDateObj.bunkerOffHireFromFo= 0;
                $scope.completionDateObj.bunkerOffHireFromFoRate= 0;
                $scope.completionDateObj.bunkerOffHireFromDo= 0;
                $scope.completionDateObj.bunkerOffHireFromDoRate= 0;
                $scope.completionDateObj.bunkerOffHireFromLsmgo= 0;
                $scope.completionDateObj.bunkerOffHireFromLsmgoRate= 0;
                $scope.completionDateObj.bunkerOffHireFromVlsfo= 0;
                $scope.completionDateObj.bunkerOffHireFromVlsfoRate= 0;
                $('#close_voyage_btn').show();
            }
        })
    }

    if ($location.search().voyageId != undefined && $location.search().voyageId != '') {
        var obj = {
            'voyageId' : $location.search().voyageId,
            'vesselCode' : $location.search().vesselCode
        }
        $scope.getActualVoyageViewList(obj);
    }
    if ($location.search().vesselName != undefined) {
        $scope.voyageHeader.vesselName = $location.search().vesselName;
    }

    $scope.timeCalculation = function(actualVoyageDtlList) {
        var totalPortTime;
        var totalSteamingTime;
        var totVoyageTime;
        var totPortHour = 0;
        var totPortMin = 0;
        var totSteamingHour = 0;
        var totSteamingMin = 0;

        for ( var index in actualVoyageDtlList) {
            var portHour = actualVoyageDtlList[index].portStayHour
            var portContHour = actualVoyageDtlList[index].portStayContHour;
            var portMin = actualVoyageDtlList[index].portStayMin;
            var steamingHour = actualVoyageDtlList[index].steamingHour;
            var steamingContHour = actualVoyageDtlList[index].steamingContHour;
            var steamingMin = actualVoyageDtlList[index].steamingMin;
            if (portHour != null && portHour != '')
                totPortHour += parseInt(portHour);
            if (portContHour != null && portContHour != '')
                totPortHour += parseInt(portContHour);
            if (portMin != null && portMin != '')
                totPortMin += parseInt(portMin);
            if (steamingHour != null && steamingHour != '')
                totSteamingHour += parseInt(steamingHour);
            if (steamingContHour != null && steamingContHour != '')
                totSteamingHour += parseInt(steamingContHour);
            if (steamingMin != null && steamingMin != '')
                totSteamingMin += parseInt(steamingMin);
        }
        if (totPortMin > 60) {
            totPortHour += parseInt(totPortMin) / 60;
            totPortMin = parseInt(totPortMin) % 60;
        }
        if (totSteamingMin > 60) {
            totSteamingHour += parseInt(totSteamingMin) / 60;
            totSteamingMin = parseInt(totSteamingMin) % 60;
        }
        var totVoyageDays = 0;
        var totVoyageHours = 0;
        var totVoyageMins = 0;
        if (totPortHour > 0 || totSteamingHour > 0) {
            totVoyageDays = (parseInt(totPortHour) + parseInt(totSteamingHour)) / 24;
            totVoyageHours = (parseInt(totPortHour) + parseInt(totSteamingHour)) % 24;
            totVoyageMins = parseInt(totPortMin) + parseInt(totSteamingMin);
            if (totVoyageMins > 60) {
                totVoyageHours += parseInt(totVoyageMins) / 60;
                totVoyageMins = parseInt(totVoyageMins) % 60;
            }
        }
        $scope.totalPortTime = parseInt(totPortHour) + " Hrs " + parseInt(totPortMin) + " Mins";
        $scope.totalSteamingTime = parseInt(totSteamingHour) + " Hrs " + parseInt(totSteamingMin) + " Mins";
        if($scope.startDatee=='' || $scope.startDatee==undefined || $scope.startDatee==null){
            $scope.startDatee = $scope.voyageHeader.actualStartDate; 
        }
        var days = moment($scope.completionDateObj.completionDate, 'DD/MM/YYYY HH:mm:ss').diff(moment($scope.startDatee, 'DD/MM/YYYY HH:mm:ss'), 'days')
        var hours = moment($scope.completionDateObj.completionDate, 'DD/MM/YYYY HH:mm:ss').diff(moment($scope.startDatee, 'DD/MM/YYYY HH:mm:ss'), 'hours');
        hours = hours - days*24;
        var minutes = moment($scope.completionDateObj.completionDate, 'DD/MM/YYYY HH:mm:ss').diff(moment($scope.startDatee, 'DD/MM/YYYY HH:mm:ss'), 'minutes');
        minutes = minutes - (days*24*60 + hours*60);
        $scope.totalVoyageTime= days+"Days "+hours+"Hrs "+minutes+"Mins ";
        $scope.voyageHeader.totalPortTime = $scope.totalPortTime;
        $scope.voyageHeader.totalSteamingTime = $scope.totalSteamingTime;
        $scope.voyageHeader.totalVoyageTime = $scope.totalVoyageTime;
    }

    $scope.cancel = function() {
        $location.path('operations/voyage/actualVoyage');
    }

    $scope.ratingList = [ {
        'ratingCode' : '1',
        'ratingName' : '1'
    }, {
        'ratingCode' : '2',
        'ratingName' : '2'
    }, {
        'ratingCode' : '3',
        'ratingName' : '3'
    }, {
        'ratingCode' : '4',
        'ratingName' : '4'
    }, {
        'ratingCode' : '5',
        'ratingName' : '5'
    }];
    
    $scope.reviewVoyage = function(objVoyage) {
        console.log(objVoyage);
        $http.get('voyage/actualVoyage/getvoyagecount?voyageId=' + objVoyage.voyageId).success(function(data) {
            console.log(data);
            if(data.voyagecount == 0){
                $location.url('operations/voyage/actualVoyage/add?voyageId=' + objVoyage.voyageId + '&vesselName=' + objVoyage.vesselName + '&vesselCode=' + objVoyage.vesselCode);
            }else{
                $location.url('operations/voyage/actualVoyage/edit?voyageId=' + objVoyage.voyageId + '&vesselName=' + objVoyage.vesselName + '&vesselCode=' + objVoyage.vesselCode);
            }
        }).error(function(data) {
        });
    }

    var voyageId = $location.search().voyageId;
   
    $http.get('voyage/actualVoyage/getEditList?voyageId=' + voyageId).success(function(data) {
        console.log(data);
        $scope.feedbackData = data
        $scope.feedbackData.bookingratingCode=data.bookingratingCode.toString();
        $scope.feedbackData.planningratingCode=data.planningratingCode.toString();
        $scope.feedbackData.traderatingCode=data.traderatingCode.toString();
        $scope.feedbackData.operationratingCode=data.operationratingCode.toString();
        $scope.feedbackData.bunkerratingCode=data.bunkerratingCode.toString();
        $scope.feedbackData.agentratingCode=data.agentratingCode.toString();
        $scope.feedbackData.transhipmentratingCode=data.transhipmentratingCode.toString();
        $scope.feedbackData.booking = data.emp_name;
        $scope.feedbackData.voyage = voyageId;
    }).error(function(data) {
    });

    $http.get('voyage/actualVoyage/getbookingList?voyageId=' + voyageId).success(function(data) {
        console.log(data.emp_name);
        $scope.feedbackData.booking = data.emp_name;
        $scope.feedbackData.voyage = voyageId;
    }).error(function(data) {
    });

    $http.get('app/agent/agentList').success(function(data) {
        if (data != null) {
            debugger;
            $scope.agentList = data;
        }
    })

    $http.get('voyage/actualVoyage/getdropdownList').success(function(datas) {
        console.log(datas);
        $scope.planninglist = datas.planninglist;
        $scope.operationlist = datas.operationlist;
        $scope.bunkerlist = datas.commericallist;
        $scope.transhipmentlist = datas.transhipmentlist;
        $scope.tradelist = datas.tradelist;
    }).error(function(datas) {
    });

    $scope.closeVoyage = function(){
        var voyageId=$scope.completionDateObj.voyageId;
        var bunkerROBValCond = false;
        var totalQty = 0;
        var totalRate = 0;
        var totalQtyCond = false;
        var totalRateCond = false;
        if ($scope.completionDateObj.bunkerOffHireFromFo != null || $scope.completionDateObj.bunkerOffHireFromFo != '' || $scope.completionDateObj.bunkerOffHireFromFo != undefined) {
			totalQty = totalQty + parseInt($scope.completionDateObj.bunkerOffHireFromFo);
		} else {
			bunkerROBValCond = true;
		}
        if ($scope.completionDateObj.bunkerOffHireFromFoRate != null || $scope.completionDateObj.bunkerOffHireFromFoRate != '' || $scope.completionDateObj.bunkerOffHireFromFoRate != undefined) {
			totalRate = totalRate + parseInt($scope.completionDateObj.bunkerOffHireFromFoRate);
		} else {
			bunkerROBValCond = true;
		}
        if ($scope.completionDateObj.bunkerOffHireFromDo != null || $scope.completionDateObj.bunkerOffHireFromDo != '' || $scope.completionDateObj.bunkerOffHireFromDo != undefined) {
			totalQty = totalQty + parseInt($scope.completionDateObj.bunkerOffHireFromDo);
		} else {
			bunkerROBValCond = true;
		}
        if ($scope.completionDateObj.bunkerOffHireFromDoRate != null || $scope.completionDateObj.bunkerOffHireFromDoRate != '' || $scope.completionDateObj.bunkerOffHireFromDoRate != undefined) {
			totalRate = totalRate + parseInt($scope.completionDateObj.bunkerOffHireFromDoRate);
		} else {
			bunkerROBValCond = true;
		}
        if ($scope.completionDateObj.bunkerOffHireFromLsmgo != null || $scope.completionDateObj.bunkerOffHireFromLsmgo != '' || $scope.completionDateObj.bunkerOffHireFromLsmgo != undefined) {
			totalQty = totalQty + parseInt($scope.completionDateObj.bunkerOffHireFromLsmgo);
		} else {
			bunkerROBValCond = true;
		}
        if ($scope.completionDateObj.bunkerOffHireFromLsmgoRate != null || $scope.completionDateObj.bunkerOffHireFromLsmgoRate != '' || $scope.completionDateObj.bunkerOffHireFromLsmgoRate != undefined) {
			totalRate = totalRate + parseInt($scope.completionDateObj.bunkerOffHireFromLsmgoRate);
		} else {
			bunkerROBValCond = true;
		}
        if ($scope.completionDateObj.bunkerOffHireFromVlsfo != null || $scope.completionDateObj.bunkerOffHireFromVlsfo != '' || $scope.completionDateObj.bunkerOffHireFromVlsfo != undefined) {
			totalQty = totalQty + parseInt($scope.completionDateObj.bunkerOffHireFromVlsfo);
		} else {
			bunkerROBValCond = true;
		}
        if ($scope.completionDateObj.bunkerOffHireFromVlsfoRate != null || $scope.completionDateObj.bunkerOffHireFromVlsfoRate != '' || $scope.completionDateObj.bunkerOffHireFromVlsfoRate != undefined) {
			totalRate = totalRate + parseInt($scope.completionDateObj.bunkerOffHireFromVlsfoRate);
		} else {
			bunkerROBValCond = true;
		}
		if (totalQty == 0) {
			totalQtyCond = true;
		}
		if (totalRate == 0) {
			totalRateCond = true;
		}
        
        if (!bunkerROBValCond && (!totalQtyCond || !totalRateCond)) {
        if($scope.completionDateObj.completionDate == '') {
            logger.logError('Please select completion time')
        }else{
			let parts = $scope.completionDateObj.completionDate.split(/[\/\s:]+/);
			let day = parts[0];
			let month = parts[1];
			let year = parts[2];
			let hour = parts[3];
			let min = parts[4];
			var voyageClosingDate = new Date(year, month - 1, day, hour, min);
			$scope.currentDate = new Date();
			console.log("DOW : " + voyageClosingDate.getDay());
			let wod = voyageClosingDate.getDay();
			let actualClosingDateTemp = voyageClosingDate;
			if ((wod == 5 && hour >= 12)) {
				actualClosingDateTemp.setDate(voyageClosingDate.getDate() + 2);
				actualClosingDateTemp.setHours(18);
				actualClosingDateTemp.setMinutes(0);
			} else if ((wod == 6)) {
				actualClosingDateTemp.setDate(voyageClosingDate.getDate() + 1);
				actualClosingDateTemp.setHours(18);
				actualClosingDateTemp.setMinutes(0);
			} else if ((wod == 0 && hour < 18)) {
				actualClosingDateTemp.setHours(18);
				actualClosingDateTemp.setMinutes(0);
			}
			var differenceInMs = $scope.currentDate - actualClosingDateTemp;
			var differenceInDays = differenceInMs / (1000 * 60 * 60 * 24);
			if (differenceInDays > 1) {
				$scope.voyageClosingDateStr = angular.copy($scope.completionDateObj.completionDate);
				setCurrentDateStr();
				showConfirmCloseVoyagePopup();
			} else {
			    $scope.confirmCloseVoyage();
			}
        }
      } else {
            logger.logError("Please enter bunker ROB value!");
	}
    }
    
	function showConfirmCloseVoyagePopup() {
		ngDialog.close();
		ngDialog.open({
			template: 'close_voyage_popup',
			scope: $scope,
			controller: 'actualVoyageViewCtrlPop'
		});
	}
    
	$scope.confirmCloseVoyage = function() {
		ngDialog.close();
		$scope.completionDateObj.voyageId = $scope.voyageHeader.voyageId;
		$http.post("voyage/actualVoyageslot/checkVoyageNextPrtSelected", $scope.completionDateObj).success(function(response) {
		if (response.success) {
		var myURL = 'voyage/actualVoyage/closeVoyage';
		$http({
			method: 'post',
			url: myURL,
			data: $scope.completionDateObj,
		}).success(function(data) {
			if (data.success == true) {
				logger.logSuccess("Voyage Closed Successfully");
				$location.path('operations/voyage/actualVoyage');
			} else {
				if (data.message != '') {
					logger.logError(data.message);
				} else {
					logger.logError("Error in Delete Voyage!");
				}
			}
		}).error(function(data) {
			logger.logError("Error in Delete Voyagee!");
		});
		} else {
			logger.logError(response.message);
		}
		}).error(function(result) {
				logger.logError("Error Please Try Again");
		});
	}
	
	$scope.popupConfirm = function() {
		$scope.confirmCloseVoyage();
	}
	
	$scope.popupCancel = function() {
		$scope.closeVoyageDelayReason = null;
		ngDialog.close();
	}
	
	function setCurrentDateStr() {
		let date = new Date();
		let day = date.getDate();
		let month = date.getMonth() + 1;
		let year = date.getFullYear();
		let hours = date.getHours();
		let minutes = date.getMinutes();
		day = (day < 10) ? '0' + day : day;
		month = (month < 10) ? '0' + month : month;
		hours = (hours < 10) ? '0' + hours : hours;
		minutes = (minutes < 10) ? '0' + minutes : minutes;
		$scope.currentDateStr = day + '/' + month + '/' + year + ' ' + hours + ':' + minutes;
	}
    
    $scope.saveFeedback = function() {
        $http.post('voyage/actualVoyage/save', $scope.feedbackData).success(function(result) {
            if(result.success){
                logger.logSuccess("Saved Succesfully!");
                $scope.closeVoyageAfter();
            }else{
                logger.logError("Error in save please try again");   
            }
        });
    }

    $scope.cancelfeedback =  function(){
        $location.path('operations/voyage/actualVoyage');
    }

    $scope.changeDateFormat = function(dateStr) {
        var dateTime = '';
        var time = '';
        var date = '';
        if (dateStr != '') {
            dateTime = dateStr.split(' ');
            time = dateTime[1].split(':')
            date = dateTime[0].split("/");
            return new Date(date[2], date[1] - 1, date[0], time[0], time[1]);
        }
    }

    $scope.excel = function(voyageHeader, displayedCollection, totalPortTime, totalSteamingTime, totalVoyageTime) {
        console.log(totalVoyageTime);
        var objWholeData = {
            'actualVoyageHdrBean' : voyageHeader,
            'actualVoyageDtlList' : displayedCollection,
        };
        console.log("whole data");
        console.log(objWholeData);
        $http.post("voyage/actualVoyage/generateExcel", objWholeData).success(function(response) {
            $("#tbPdfExport").bind('click', function() {});
            $('#tbPdfExport').simulateClick('click');
        }).error(function(result) {
            logger.logError("Error Please Try Again");
        });
        $.fn.simulateClick = function() {
            return this.each(function() {
                if ('createEvent' in document) {
                    var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
                    evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
                    this.dispatchEvent(evt);
                } else {
                    this.click();
                }
            });
        }
    }
});


app.controller('actualVoyageViewCtrlPop', function($scope, $stateParams, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, ACTUALVOYAGE, $state, sharedProperties) {
	$scope.popupConfirm = function() {
		$scope.completionDateObj.voyageClosingDelayReason = $scope.closeVoyageDelayReason;
		$scope.confirmCloseVoyage();
	}
})