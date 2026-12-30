'use strict';

app.controller('VoyageFinancialReportCtrl',
	function ($scope, $http, $state, logger, $filter, $location, ngDialog, $controller, $localStorage, utilsService) {

	// Persistence key for the Vessel + Voyage filter selection. We use
	// $localStorage (ngStorage) so the selection survives navigation away
	// from this screen and back, and even browser-tab close/reopen. Cleared
	// only on explicit logout or by the user changing the selection.
	var VFR_STORAGE_KEY = 'vfrSelection';

	// During the init-time restoration we manipulate selectedVessel /
	// selectedVoyage directly and don't want the watchers to re-fire the
	// usual onGlobal* handlers (which would clobber the saved voyage when
	// vessel changes, write incomplete state to localStorage, etc.). The
	// watchers below check this flag and bail out while it's true.
	$scope.__suppressStateSync = false;

	// Default landing tab: Costing Summary (the first tab in the JSP).
	$scope.activeTab = 'COST';
	$scope.selectedVessel = '';
	$scope.selectedVoyage = '';
	$scope.vesselList = [];
	$scope.voyageList = [];

	// Mirror model used by the standalone Voyage Costing screen. The
	// Export-to-Excel chain copied below reads voyageCosting.vesselId /
	// voyageCosting.voyageNo, so we keep these in sync with the global
	// selectedVessel / selectedVoyage values whenever they change.
	$scope.voyageCosting = {
		vesselId      : '',
		voyageNo      : '',
		isCheckOpt    : false,
		filePathOpt   : '',
		fileNameOpt   : '',
		// State for the new "Export Voyage Performance" button. Kept separate
		// from isCheckOpt / filePathOpt / fileNameOpt so the two buttons can
		// be disabled / point at independent files without interfering.
		isCheckPerf   : false,
		filePathPerf  : '',
		fileNamePerf  : ''
	};
	
	 // Voyage Start & End Date 
	
	$scope.voyageSchedule = {
		    startDate: '',
		    endDate: ''
		};

	// User rights for the export confirmation dialogs. Loaded lazily
	// the same way voyageCostingCtrl does it.
	$scope.draftRvcExportUsers = [];
	$scope.voyageWithoutApproveRvcUsers = [];
	$scope.userId = '';

	$http.get('voyageCosting/getButtonsUserRights').success(function (data) {
		if (data && data.success) {
			$scope.draftRvcExportUsers = data.draftRvcExportUsers;
			$scope.voyageWithoutApproveRvcUsers = data.voyageWithoutApproveRvcUsers;
		}
	});

	$http.post('app/dashboard/getUserObj').success(function (data) {
		if (data) { $scope.userId = data.userId; }
	});

	$scope.setTab = function (tab) {

    $scope.activeTab = tab;

    // Auto load based on tab
    if(tab === 'EST'){
        $scope.loadEstimates();
    }

    if(tab === 'COST' && $scope.selectedVoyage){
        $scope.loadVoyageCostingSummary();
    }
};

	$scope.summary = {
		vesselName: '',
		voyageNo: '',
		totalEstimate: 0,
		totalActual: 0,
		profit: 0,
		
	};

	$scope.estimatesList = [];
	$scope.estFilter = 'B'; 

	$scope.loadEstimates = function () {

		var url = "app/estimates/list";

		$http.post(url).success(function (data) {

			if (data.success == true) {

				var list = data.estimatesList;

if ($scope.estFilter == 'A' || $scope.estFilter == 'P') {
    list = $filter('filter')(list, {
        status: $scope.estFilter
    });
}

if ($scope.estFilter == 'N') {
    list = $filter('filter')(list, {
        status: null
    });
}


if ($scope.selectedVessel) {
    list = $filter('filter')(list, {
        vesselCode: $scope.selectedVessel
    });
}


if ($scope.selectedVoyage) {
    list = $filter('filter')(list, {
        voyageId: $scope.selectedVoyage
    });
}


$scope.estimatesList = list;

// Auto-navigate when the filter narrows the list to a single estimate.
// Once a vessel + voyage are chosen, only one row will ever match, so
// asking the user to click the row's icon afterwards is redundant. We
// fire the same handler that the row icon would (`add` for "no estimate
// yet", `editRow` for already-created estimates with status P/A/PA).
//
// Guards:
//  * activeTab === 'EST'   — never auto-navigate from the Costing or
//    Profitability tabs; the user might be viewing them and casually
//    flipping vessel/voyage.
//  * selectedVoyage truthy — without a voyage filter, even a single-row
//    result would normally be shown as a list to browse.
//  * row status known     — if the row matches neither the add nor the
//    edit precondition, leave the list visible rather than guessing.
if (list.length === 1 && $scope.activeTab === 'EST' && $scope.selectedVoyage) {
    var only = list[0];
    if (only.estimatesStatus === 'N') {
        $scope.add(only);
    } else if (only.status === 'P' || only.status === 'A' || only.status === 'PA') {
        $scope.editRow(only);
    }
    // else: ambiguous state, leave the user on the list.
}

			} else {
				logger.logError(data.message);
			}

		}).error(function () {
			logger.logError("Error loading estimates");
		});
	};

	$scope.costingList = [];

	$scope.loadCosting = function () {
		$http.get('app/voyage/getCosting')
			.success(function (data) {
				$scope.costingList = data;
			})
			.error(function () {
				logger.logError("Error loading costing");
			});
	};

	
	
	// Format helpers used by the Profitability tab's date defaults.
	// The backend's getSummary endpoint returns commencement as
	// "dd/mm/yyyy hh24:mi" (see VoyageFinancialReportQueryUtil) so we slice
	// off the time portion before handing it to <ng-bs3-datepicker>, which
	// expects a plain "DD/MM/YYYY" string.
	function todayDdMmYyyy() {
		var d = new Date();
		var dd   = ('0' + d.getDate()).slice(-2);
		var mm   = ('0' + (d.getMonth() + 1)).slice(-2);
		var yyyy = d.getFullYear();
		return dd + '/' + mm + '/' + yyyy;
	}
//	function dateOnly(dateTimeStr) {
//		// "15/01/2024 08:30" -> "15/01/2024". Returns '' for null/undefined.
//		if (!dateTimeStr) { return ''; }
//		return String(dateTimeStr).split(' ')[0];
//	}
	
	function dateOnly(dateTimeStr) {
	    if (!dateTimeStr || String(dateTimeStr).trim() === '-') { 
	        return ''; 
	    }
	    var val = String(dateTimeStr).split(' ')[0].trim();
	    return val === '-' ? '' : val;
	}

	$scope.voyprofrep = {
    companyCode: '',
    // From Date is auto-populated from the selected voyage's commencement
    // date when the Costing Summary loads (see loadVoyageCostingSummary).
    fromDate: '',
    // To Date defaults to today; user can override before generating the report.
    toDate: todayDdMmYyyy(),
    vesselcode: '',
    voyage: ''
};

$scope.rowCollection = [];
$scope.displayedCollection = [];

$scope.totals = {
    incomeUsd: 0,
    incomeAed: 0,
    expenseUsd: 0,
    expenseAed: 0,
    netUsd: 0,
    netAed: 0
};

$scope.showReportSection = false;
$scope.showSummarySection = false;
$scope.showVoyageDetails = false;

// Rows per page for the smart-table ledger / summary grids (mirrors the
// standalone Voyage Profitability Report).
$scope.itemsByPage = 100;

	$scope.loadProfit = function () {
		$http.get('app/voyage/getProfitability')
			.success(function (data) {
				$scope.profit = data;
				$scope.profitLoaded = true;
			})
			.error(function () {
				logger.logError("Error loading profitability");
			});
	};

	
	
	
	$scope.loadVessels = function() {

    var formCode = 'F3659'; // same as voyage costing

    $http.get('voyageCosting/vessel?formCode=' + formCode)
        .success(function(data){
            $scope.vesselList = data.vesselList;
        })
        .error(function(){
            logger.logError("Error loading vessels");
        });
};


	// 🔷 GLOBAL VESSEL CHANGE
$scope.onGlobalVesselChange = function(vesselCode){

    $scope.selectedVessel = vesselCode;

    // Selecting a new vessel invalidates any previously selected voyage.
    $scope.selectedVoyage = '';
    $scope.voyprofrep.voyage = '';
    $scope.voyageCosting.voyageNo = '';

   // Reset Voyage Start & End Date 
    $scope.voyageSchedule.startDate = '';
    $scope.voyageSchedule.endDate = '';
    
    // Load voyages based on vessel
    $http.get('app/commonUtility/voyageList?vesselCode=' + vesselCode)
        .success(function(data){
            $scope.voyageList = data;
        });

    // Sync with profitability + voyage-costing models so all three tabs see
    // the same selection.
    $scope.voyprofrep.vesselcode = vesselCode;
    $scope.voyageCosting.vesselId = vesselCode;

    // Estimates list is filtered client-side by vesselCode (see loadEstimates),
    // so when the vessel changes while the Estimates tab is active we need
    // to re-run the filter. Mirrors what onGlobalVoyageChange already does.
    if($scope.activeTab === 'EST'){
        $scope.loadEstimates();
    }

    // Persist the new selection (voyage cleared above, vessel just changed).
    $localStorage[VFR_STORAGE_KEY] = { vessel: vesselCode || '', voyage: '' };
};


	// 🔷 GLOBAL VOYAGE CHANGE
$scope.onGlobalVoyageChange = function(voyage){

    $scope.selectedVoyage = voyage;

    // Sync with profitability + voyage-costing models
    $scope.voyprofrep.voyage = voyage;
    $scope.voyageCosting.voyageNo = voyage;

    // 🔁 Auto refresh based on active tab
    if($scope.activeTab === 'EST'){
        $scope.loadEstimates();
    }

    // Always load the costing summary once a voyage is picked, regardless of
    // the active tab. The Profitability tab consumes its commencement date
    // for the From-Date default, so we need it loaded even if the user goes
    // directly from voyage selection to the Profitability tab.
    if(voyage){
        $scope.loadVoyageCostingSummary();
    }

    // Persist the now-complete vessel+voyage selection.
    $localStorage[VFR_STORAGE_KEY] = {
        vessel : $scope.selectedVessel || '',
        voyage : voyage || ''
    };
};


	



	/*$scope.onVesselChange = function(vesselCode){

    $scope.selectedVessel = vesselCode;

    $http.get('app/commonUtility/voyageList?vesselCode=' + vesselCode)
        .success(function(data){
            $scope.voyageList = data;
        });
};*/


	$scope.showReport = function(){

    if(!$scope.selectedVessel){
        logger.logError("Please select vessel");
        return;
    }

    if(!$scope.selectedVoyage){
        logger.logError("Please select voyage");
        return;
    }

    $scope.reportClicked = true;
    $scope.loading = true;

    // switch to COST tab automatically
    $scope.activeTab = 'COST';

    $scope.loadVoyageCostingSummary();
};


	$scope.init = function () {
	$scope.loadEstimates();
	$scope.loadVessels();



};


	$scope.init();

	// The <selectivity> directive does not emit ng-change events; it just
	// two-way-binds its `property` attribute. So instead of wiring change
	// handlers on the markup we watch the bound scalars here. Fires only
	// when the value actually changes (skips the initial undefined->''
	// assignment) so we don't trigger a spurious onGlobalVesselChange('')
	// at controller init.
	//
	// __suppressStateSync gates these watchers during the initial restore
	// from localStorage so the cascading state-sync logic doesn't wipe the
	// saved voyage when we set the saved vessel.
	$scope.$watch('selectedVessel', function (newValue, oldValue) {
		if (newValue === oldValue) { return; }
		if ($scope.__suppressStateSync) { return; }
		$scope.onGlobalVesselChange(newValue);
	});

	$scope.$watch('selectedVoyage', function (newValue, oldValue) {
		if (newValue === oldValue) { return; }
		if ($scope.__suppressStateSync) { return; }
		$scope.onGlobalVoyageChange(newValue);
	});

	// =====================================================================
	// Restore previously-selected Vessel + Voyage from localStorage.
	//
	// Wait until vesselList is loaded (otherwise the <selectivity> widget
	// can't render the saved value), then push the saved vessel into scope.
	// We bypass onGlobalVesselChange (via __suppressStateSync) so it
	// doesn't clear the saved voyage; we re-load the voyage list manually
	// and set the saved voyage when it returns. Once both are in place we
	// release the flag and trigger the per-tab loaders directly.
	// =====================================================================
	(function restoreSelection() {
		var saved = $localStorage[VFR_STORAGE_KEY];
		if (!saved || !saved.vessel) { return; }

		var unwatchVesselList = $scope.$watch('vesselList.length', function (len) {
			if (!len) { return; }
			unwatchVesselList();
			applySavedSelection(saved);
		});
	})();

	function applySavedSelection(saved) {
		$scope.__suppressStateSync = true;
		$scope.selectedVessel        = saved.vessel;
		$scope.voyprofrep.vesselcode = saved.vessel;
		$scope.voyageCosting.vesselId = saved.vessel;

		$http.get('app/commonUtility/voyageList?vesselCode=' + saved.vessel)
			.success(function (data) {
				$scope.voyageList = data;
				if (saved.voyage) {
					$scope.selectedVoyage         = saved.voyage;
					$scope.voyprofrep.voyage      = saved.voyage;
					$scope.voyageCosting.voyageNo = saved.voyage;
				}
				// Release the suppression flag, then drive the tab-specific
				// loads ourselves (since the watchers were silenced).
				$scope.__suppressStateSync = false;
				if (saved.voyage) {
					$scope.loadVoyageCostingSummary();
					if ($scope.activeTab === 'EST') {
						$scope.loadEstimates();
					}
				}
			})
			.error(function () {
				$scope.__suppressStateSync = false;
			});
	}
	
/*	$scope.onVoyageChange = function(voyage){
    $scope.selectedVoyage = voyage;
    $scope.voyprofrep.voyage = voyage;
};*/


	/*	$scope.onProfitVesselChange = function(vesselCode){

    $scope.voyprofrep.vesselcode = vesselCode;

    $http.get('app/commonUtility/voyageList?vesselCode=' + vesselCode)
        .success(function(data){
            $scope.profitVoyageList = data;
        });
};*/
/*
$scope.onProfitVoyageChange = function(voyage){
    $scope.voyprofrep.voyage = voyage;
};*/

 $scope.profitVoyageList = [];


	$scope.viewVoyProfit = function () {

    if (!$scope.voyprofrep.companyCode) {
        logger.logError("Please select Company");
        return;
    }

    if (!$scope.voyprofrep.vesselcode) {
        logger.logError("Please select Vessel");
        return;
    }

    if (!$scope.voyprofrep.voyage) {
        logger.logError("Please select Voyage");
        return;
    }

//	if (!$scope.voyprofrep.fromDate) {
//        logger.logError("Please enter From Date");
//        return;
//    }

    if (!$scope.voyprofrep.toDate) {
        logger.logError("Please enter To Date");
        return;
    }

    $http.post('app/voyprofreport/getVoyageProfitabilityReport',
        $scope.voyprofrep)
        .success(function (data) {

            if (data.success) {

                // Consolidate detail lines into one row per voucher (the
                // Account Head column is hidden in the redesigned ledger view;
                // see consolidateByVoucher).
                $scope.rowCollection = $scope.consolidateByVoucher(data.voyageProfitabilityList);
                $scope.displayedCollection = [].concat($scope.rowCollection);

                // voyage details
                if (data.voyageList && data.voyageList.length > 0) {
                    var v = data.voyageList[0];

                    $scope.voyageRoute = v.voyage;
                    $scope.sailingDate = v.sailingDate;
                    $scope.voyageTotalDays = v.voyageTotalDays;
                    $scope.totalTeusLoaded = v.totalTeusLoaded;
                    $scope.bunkerConsumption = v.bunkerConsumption;
                    $scope.teuUtilization = v.teuUtilization; $scope.tonnageUtilization = v.tonnageUtilization;
                    $scope.eta = v.commenceDate;
                    $scope.etd = v.completionDate;
                    $scope.proforma = v.proformaDays;
                }

                $scope.calculateTotals();

                $scope.showReportSection = true;
                $scope.showSummarySection = false;
                $scope.showVoyageDetails = true;

            } else {
                logger.logError("No Records Found");
            }

        }).error(function () {
            logger.logError("Error loading profitability");
        });
};




			$scope.viewSummary = function () {

    $http.post('app/voyprofreport/viewSummary',
        $scope.voyprofrep)
        .success(function (data) {

            if (data.success) {

                $scope.rowCollection = data.voyageProfitabilityList;
                $scope.displayedCollection = [].concat($scope.rowCollection);

                // Populate voyage-level details so the summary strip (VSL / VYE /
                // Route / Sailing Dt / Total Days) also renders for the Summary
                // view, not just View Report.
                if (data.voyageList && data.voyageList.length > 0) {
                    var v = data.voyageList[0];
                    $scope.voyageRoute = v.voyage;
                    $scope.sailingDate = v.sailingDate;
                    $scope.voyageTotalDays = v.voyageTotalDays;
                    $scope.totalTeusLoaded = v.totalTeusLoaded;
                    $scope.bunkerConsumption = v.bunkerConsumption;
                    $scope.teuUtilization = v.teuUtilization; $scope.tonnageUtilization = v.tonnageUtilization;
                }

                $scope.calculateTotals();

                $scope.showSummarySection = true;
                $scope.showReportSection = false;
                $scope.showVoyageDetails = true;

            } else {
                logger.logError("No Records Found");
            }

        }).error(function () {
            logger.logError("Error loading summary");
        });
};




				$scope.calculateTotals = function () {

    $scope.totals.incomeUsd = 0;
    $scope.totals.incomeAed = 0;
    $scope.totals.expenseUsd = 0;
    $scope.totals.expenseAed = 0;

    angular.forEach($scope.displayedCollection, function (item) {
        $scope.totals.incomeUsd += parseFloat(item.incomeUsd) || 0;
        $scope.totals.incomeAed += parseFloat(item.incomeAed) || 0;
        $scope.totals.expenseUsd += parseFloat(item.expenseUsd) || 0;
        $scope.totals.expenseAed += parseFloat(item.expenseAed) || 0;
    });

    $scope.totals.netUsd = $scope.totals.incomeUsd - $scope.totals.expenseUsd;
    $scope.totals.netAed = $scope.totals.incomeAed - $scope.totals.expenseAed;
};

    // Consolidate report detail lines into one row per voucher. The redesigned
    // ledger view no longer shows the Account Head column, so lines that differ
    // only by account head are merged and their Income/Expense amounts summed.
    // (Same logic as the standalone Voyage Profitability Report.)
    $scope.consolidateByVoucher = function (list) {

        var map = {};
        var consolidated = [];

        angular.forEach(list, function (item) {

            var key = [
                item.particulars, item.ledgerDate,
                item.payerCode, item.payerName,
                item.supplierCode, item.supplierName
            ].join('||');

            if (!map[key]) {
                map[key] = {
                    particulars  : item.particulars,
                    ledgerDate   : item.ledgerDate,
                    payerCode    : item.payerCode,
                    payerName    : item.payerName,
                    supplierCode : item.supplierCode,
                    supplierName : item.supplierName,
                    incomeUsd : 0, incomeAed : 0,
                    expenseUsd: 0, expenseAed: 0
                };
                consolidated.push(map[key]);
            }

            map[key].incomeUsd  += parseFloat(item.incomeUsd)  || 0;
            map[key].incomeAed  += parseFloat(item.incomeAed)  || 0;
            map[key].expenseUsd += parseFloat(item.expenseUsd) || 0;
            map[key].expenseAed += parseFloat(item.expenseAed) || 0;
        });

        return consolidated;
    };





			$scope.exportExcel = function(){

    		$http.post('app/voyprofreport/exportExcel', $scope.voyprofrep)
        	.success(function(data){

            if(data){
                window.location = 'filePath/' + data;
            } else {
                logger.logError("Export failed");
            }

        }).error(function(){
            logger.logError("Export error");
        });
};




			$http.get('app/usermaster/getCompanyList?formCode=F0166')
    .success(function(datas) {
        $scope.companyList = datas;

        if (datas && datas.length > 0) {
            var base = $filter('filter')(datas, { baseCompany: 1 })[0];
            if (base) {
                $scope.voyprofrep.companyCode = base.id;
            }
        }
    })
    .error(function(){
        logger.logError("Error loading company list");
    });



	
	// =========================================================================
	// Costing Summary tab: Export-to-Excel chain.
	//
	// This block is a faithful copy of the standalone Voyage Costing screen's
	// "Export To Excel" button flow (voyageCostingCtrl.js). Keeping it
	// byte-equivalent guarantees the produced file is the same one users
	// download from that screen.
	//
	// Flow:
	//   exportDataOpt
	//     -> voyageCosting/checkNextVoyageArrivalReport (closed-voyage check
	//        with role-based confirmation dialog)
	//     -> checkTdrApprovedOpt
	//        -> voyageCosting/checkTdrApproved (TDR approval check + dialog)
	//        -> exportVoyageCostingOpt
	//           -> voyageCosting/checkRVCReviewVoyageApproval (manager approval)
	//           -> voyageCosting/getCostDetails (loads cost confirmation list)
	//           -> opens cost-list ngDialog with VoyageCostingCostCtrl /
	//              VoyageCostingCostDraftCtrl (registered in voyageCostingCtrl.js,
	//              eagerly lazy-loaded alongside this controller in operations.js)
	//   The dialog confirmation finally calls $scope.exportRVC or
	//   $scope.exportDraftRVC, which hit voyageCostingOptmzd/exportExcelOptmzd
	//   and trigger the hidden #voyCostXLExportOpt anchor click for download.
	// =========================================================================

	$scope.exportDataOpt = function () {
		$scope.voyageCosting.isCheckOpt = true;

		if (!$scope.voyageCosting.voyageNo) {
			logger.logError("Please select the Voyage!");
			$scope.voyageCosting.isCheckOpt = false;
			return;
		}

		var url = 'voyageCosting/checkNextVoyageArrivalReport?voyage=' + $scope.voyageCosting.voyageNo;
		$http.get(url).success(function (data) {

			var str = $scope.draftRvcExportUsers;

			if (data.success === true) {
				if (data.status === false) {
					var statuscheck = str.includes(data.userId);
					if (statuscheck === true) {
						ngDialog.openConfirm({
							template :
								' <div class="modal-header">CONFIRMATION</div> ' +
								' <div class="row"><div class="col-lg-12"><div class="col-lg-12">' +
								' Voyage is not closed. Do you want to Generate Report ..? ' +
								' </div></div></div> ' +
								' <div class="modal-footer">' +
								'   <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' +
								'   <button class="btn btn-danger" ng-click="closeThisDialog(); enableExcelButtonOpt();">NO</button>' +
								' </div>',
							plain : true,
							scope : $scope
						}).then(function () {
							$scope.checkTdrApprovedOpt();
						}, function () {
							$scope.voyageCosting.isCheckOpt = false;
						});
					} else {
						ngDialog.openConfirm({
							template :
								' <div class="modal-header">CONFIRMATION</div> ' +
								' <div class="row"><div class="col-lg-12"><div class="col-lg-12">' +
								' Voyage is not closed. Voyage Costing Cannot Be Generated ..! ' +
								' </div></div></div> ' +
								' <div class="modal-footer">' +
								' <button class="btn btn-danger" ng-click="closeThisDialog(); enableExcelButton();">Close</button>' +
								' </div>',
							plain : true,
							scope : $scope
						}).then(function () {
							$scope.checkTdrApprovedOpt();
						}, function () {
							$scope.voyageCosting.isCheckOpt = false;
						});
					}
				} else {
					$scope.checkTdrApprovedOpt();
				}
			} else {
				$scope.checkTdrApprovedOpt();
			}
		}).error(function () {
			logger.logError("Error Please Try Again");
			$scope.voyageCosting.isCheckOpt = false;
		});
	};

	$scope.checkTdrApprovedOpt = function () {
		var url = 'voyageCosting/checkTdrApproved?voyage=' + $scope.voyageCosting.voyageNo;
		$http.get(url).success(function (data) {

			if (data.success === true) {
				if (data.tdrApproveStatus !== '') {
					ngDialog.openConfirm({
						template :
							' <div class="modal-header">CONFIRMATION</div> ' +
							' <div class="row"><div class="col-lg-12"><div class="col-lg-12">' +
							' Loadings are not approved in these port ' + data.tdrApproveStatus +
							' . Do you want to Generate Report ..? ' +
							' </div></div></div> ' +
							' <div class="modal-footer">' +
							'   <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' +
							'   <button class="btn btn-danger" ng-click="closeThisDialog(); enableExcelButtonOpt();">NO</button>' +
							' </div>',
						plain : true,
						scope : $scope
					}).then(function () {
						$scope.exportVoyageCostingOpt();
					}, function () {
						$scope.voyageCosting.isCheckOpt = false;
					});
				} else {
					$scope.exportVoyageCostingOpt();
				}
			} else {
				$scope.exportVoyageCostingOpt();
			}
		}).error(function () {
			logger.logError("Error Please Try Again");
			$scope.voyageCosting.isCheckOpt = false;
		});
	};

	$scope.exportVoyageCostingOpt = function () {
		var url = 'voyageCosting/checkRVCReviewVoyageApproval?voyage=' + $scope.voyageCosting.voyageNo;
		$http.get(url).success(function (data) {
			var hodorCapt = $scope.voyageWithoutApproveRvcUsers;

			if (data.success !== true) { return; }

			if (data.status === false) {
				var statusHODCapt = hodorCapt.includes(data.userId);
				if (statusHODCapt === true) {
					$http.get('voyageCosting/getCostDetails?voyage=' + $scope.voyageCosting.voyageNo)
						.success(function (data1) {
							if (data1.success && data1.costList.length > 0) {
								ngDialog.close();
								$scope.costList = data1.costList;
								ngDialog.open({
									scope     : $scope,
									template  : 'views/finance/controlscreen/estimates/costList',
									controller: $controller('VoyageCostingCostDraftCtrl', { $scope : $scope }),
									className : 'ngdialog-theme-plain',
									showClose : false,
									closeByDocument : false,
									closeByEscape   : true
								});
							}
						}).error(function () {
							logger.logError("Error Please Try Again");
						});
				} else {
					ngDialog.openConfirm({
						template :
							' <div class="modal-header">CONFIRMATION</div> ' +
							' <div class="row"><div class="col-lg-12"><div class="col-lg-12">' +
							' Voyage is not Approved for RVC generation! Please check with Manager. ' +
							' </div></div></div> ' +
							' <div class="modal-footer">' +
							' <button class="btn btn-danger" ng-click="closeThisDialog(); enableExcelButtonOpt();">Close</button>' +
							' </div>',
						plain : true,
						scope : $scope
					}).then(function () {
						$scope.checkTdrApprovedOpt();
					}, function () {});
				}
			} else {
				$http.get('voyageCosting/getCostDetails?voyage=' + $scope.voyageCosting.voyageNo)
					.success(function (data1) {
						if (data1.success && data1.costList.length > 0) {
							ngDialog.close();
							$scope.costList = data1.costList;
							ngDialog.open({
								scope     : $scope,
								template  : 'views/finance/controlscreen/estimates/costList',
								controller: $controller('VoyageCostingCostCtrl', { $scope : $scope }),
								className : 'ngdialog-theme-plain',
								showClose : false,
								closeByDocument : false,
								closeByEscape   : true
							});
						}
					}).error(function () {
						logger.logError("Error Please Try Again");
					});
			}
		}).error(function () {
			logger.logError("Error Please Try Again");
		});
	};

	// Final two functions invoked by the cost-list dialog controllers
	// (VoyageCostingCostCtrl / VoyageCostingCostDraftCtrl) - they actually
	// regenerate the file on the server then click the hidden anchor to
	// trigger the browser download.
	$scope.exportRVC = function () {
		$scope.voyageCosting.filePathOpt = "filePath/VoyageCosting-" + $scope.voyageCosting.voyageNo + ".xlsx";
		$scope.voyageCosting.fileNameOpt = "VoyageCosting-" + $scope.voyageCosting.voyageNo + ".xlsx";
		$scope._runExportChain(false);
	};

	$scope.exportDraftRVC = function () {
		$scope.voyageCosting.filePathOpt = "filePath/Draft_VoyageCosting-" + $scope.voyageCosting.voyageNo + ".xlsx";
		$scope.voyageCosting.fileNameOpt = "Draft_VoyageCosting-" + $scope.voyageCosting.voyageNo + ".xlsx";
		$scope._runExportChain(false);
	};

	// Shared backend chain used by both exportRVC and exportDraftRVC. The
	// standalone screen has two near-identical copies of this; consolidating
	// here keeps the merged controller smaller without changing behaviour.
	$scope._runExportChain = function () {
		var voyage  = $scope.voyageCosting.voyageNo;
		var vessel  = $scope.voyageCosting.vesselId;

		// Special-case ARNI-0080 mirrors the standalone screen exactly.
		if (voyage !== 'ARNI-0080') {
			$http.get('voyageCostingOptmzd/refreshCosting?voyage=' + voyage + '&vessel=' + vessel + '&writeExcelCheck=false')
				.success(function () {
					$http.get('voyageCosting/refresh?voyage=' + voyage)
						.success(function () { $scope._exportExcelOptmzd(); })
						.error(function () {
							logger.logError("Error Please Try Again");
							$scope.voyageCosting.isCheckOpt = false;
						});
				}).error(function () {
					logger.logError("Error Please Try Again");
					$scope.voyageCosting.isCheckOpt = false;
				});
		} else {
			$http.get('app/agencyTariffDetails/refreshCosting?voyage=' + voyage)
				.success(function () { $scope._exportExcelOptmzd(); })
				.error(function () {
					logger.logError("Error Please Try Again");
					$scope.voyageCosting.isCheckOpt = false;
				});
		}
	};

	$scope._exportExcelOptmzd = function () {
		$scope.voyageCosting.isCheckOpt = true;
		$http.get('voyageCostingOptmzd/exportExcelOptmzd?voyage=' + $scope.voyageCosting.voyageNo + '&revenueParam=FALSE')
			.success(function (data) {
				if (data.success === true) {
					$scope.voyageCosting.isCheckOpt = false;
					logger.logSuccess("Report Exported successfully!");
					$("#voyCostXLExportOpt").bind('click', function () {});
					$('#voyCostXLExportOpt').simulateClick('click');
				}
			}).error(function () {
				logger.logError("Error Please Try Again");
				$scope.voyageCosting.isCheckOpt = false;
			});
	};

	// Helpers referenced inside the confirmation dialog templates above.
	$scope.enableExcelButtonOpt = function () { $scope.voyageCosting.isCheckOpt = false; };
	$scope.enableExcelButton    = function () { $scope.voyageCosting.isCheckOpt = false; };

	// =========================================================================
	// "Export Voyage Performance" button (Phase 1).
	//
	// Mirrors the refresh chain used by the standard Export-to-Excel button
	// (voyageCostingOptmzd/refreshCosting -> voyageCosting/refresh) so the
	// underlying data is up-to-date, then hits the new
	// /exportVoyagePerformance endpoint. The endpoint currently produces the
	// same workbook content as /exportExcelOptmzd, just under a different
	// filename (VoyagePerformance-{voyage}.xlsx); subsequent phases will
	// customise the workbook (Freight Manifest sheet, OPS Remarks sheet,
	// Pending BL sheet, proforma values from Pre-Voyage Estimation).
	//
	// No TDR-approval / RVC-approval / voyage-closed dialogs are run because
	// this report is informational and intended to work for in-progress
	// voyages too.
	// =========================================================================
	$scope.exportVoyagePerformance = function () {
		if (!$scope.voyageCosting.voyageNo) {
			logger.logError("Please select the Voyage!");
			return;
		}
		$scope.voyageCosting.isCheckPerf = true;

		var voyage = $scope.voyageCosting.voyageNo;
		var vessel = $scope.voyageCosting.vesselId;

		// Set the download anchor target up front so it's ready by the time
		// the backend has produced the file.
		$scope.voyageCosting.filePathPerf = "filePath/VoyagePerformance-" + voyage + ".xlsx";
		$scope.voyageCosting.fileNamePerf = "VoyagePerformance-" + voyage + ".xlsx";

		// Same ARNI-0080 special-case as the standard export.
		if (voyage !== 'ARNI-0080') {
			$http.get('voyageCostingOptmzd/refreshCosting?voyage=' + voyage + '&vessel=' + vessel + '&writeExcelCheck=false')
				.success(function () {
					$http.get('voyageCosting/refresh?voyage=' + voyage)
						.success(function () { $scope._exportVoyagePerformanceBackend(); })
						.error(function () {
							logger.logError("Error Please Try Again");
							$scope.voyageCosting.isCheckPerf = false;
						});
				}).error(function () {
					logger.logError("Error Please Try Again");
					$scope.voyageCosting.isCheckPerf = false;
				});
		} else {
			$http.get('app/agencyTariffDetails/refreshCosting?voyage=' + voyage)
				.success(function () { $scope._exportVoyagePerformanceBackend(); })
				.error(function () {
					logger.logError("Error Please Try Again");
					$scope.voyageCosting.isCheckPerf = false;
				});
		}
	};

	$scope._exportVoyagePerformanceBackend = function () {
		$http.get('voyageCostingOptmzd/exportVoyagePerformance?voyage=' + $scope.voyageCosting.voyageNo + '&revenueParam=FALSE')
			.success(function (data) {
				if (data.success === true) {
					$scope.voyageCosting.isCheckPerf = false;
					logger.logSuccess("Voyage Performance Report Exported successfully!");
					$("#voyPerfXLExport").bind('click', function () {});
					$('#voyPerfXLExport').simulateClick('click');
				} else {
					$scope.voyageCosting.isCheckPerf = false;
					logger.logError("Failed to export Voyage Performance Report");
				}
			}).error(function () {
				logger.logError("Error Please Try Again");
				$scope.voyageCosting.isCheckPerf = false;
			});
	};

	$scope.cancel = function () {
		$state.go('app.operations.dashboard');
	};
	
	
	
	
$scope.add = function(estObj) {
	if(estObj.vesselOwner=='Third Party'){
		$state.go('app.finance.controlscreen.estimates-thirdparty-add',{
			vesselName:estObj.vesselName,
			vesselCode:estObj.vesselCode,
			voyageId:estObj.voyageId,
			vesselOwner:estObj.vesselOwner,
			voyageCostingStatus:estObj.voyageCostingStatus,
			voyageClose: estObj.voyageClose
		});
	}else{
		$state.go('app.finance.controlscreen.estimates-add',{
			vesselName:estObj.vesselName,
			vesselCode:estObj.vesselCode,
			voyageId:estObj.voyageId,
			vesselOwner:estObj.vesselOwner,
			voyageCostingStatus:estObj.voyageCostingStatus,
			voyageClose: estObj.voyageClose
		});
	}
};

$scope.editRow = function(obj) {
	if(obj.vesselOwner=='Third Party'){
		$state.go('app.finance.controlscreen.estimates-thirdparty-edit',{
			estimateCode:obj.estimateCode,
			vesselOwner:obj.vesselOwner,
			voyageCostingStatus:obj.voyageCostingStatus,
			voyageClose: obj.voyageClose
		});
	}else{
		$state.go('app.finance.controlscreen.estimates-edit',{
			estimateCode:obj.estimateCode,
			vesselOwner:obj.vesselOwner,
			voyageCostingStatus:obj.voyageCostingStatus,
			voyageClose: obj.voyageClose,
			voyageParam:obj.voyageId,
			vesselParam:obj.vesselName
		});
	}
};


$scope.printJournalVoucherDiv = function(journalNo){
    var url = 'app/journalVoucher/print?journalNo=' + journalNo;

    var wnd = window.open(url, 'Simatech',
        'height=700,width=800,toolbar=no,scrollbars=yes,resizable=yes');

    wnd.print();
};



$scope.loadVoyageCostingSummary = function () {

    if (!$scope.selectedVoyage) {
        logger.logError("Please select voyage first");
        return;
    }

    $scope.loading = true;

    // Switched from voyageFinancialReport/getSummary to the new
    // voyageCostingFullSummary endpoint. The new endpoint returns a
    // superset (header + StatementFacts + RvDays + Charter Hire +
    // Bunker Cost + Operational Overhead + Bunker Stock + Vessel
    // Particulars), so all existing JSP bindings keep working and the
    // new sections render alongside.
    var url = 'voyageCostingFullSummary/get?voyage=' + $scope.selectedVoyage;

    $http.get(url).success(function (data) {

        $scope.loading = false;

        if (data && data.voyage) {

            $scope.voyageCostingSummary = data;

            // Profitability tab default: From Date = commencement date of the
            // selected voyage (the value shown on the Costing Summary tab).
            // To Date stays as the today-default unless the user changed it.
            // We overwrite voyprofrep.fromDate on every voyage load so the
            // default tracks the currently-selected voyage; the user can
            // still edit it manually before clicking View Report.
            
            
//            if (data.statementFacts && data.statementFacts.commencement) {
//                $scope.voyprofrep.fromDate = dateOnly(data.statementFacts.commencement);
//            }
            
         // Retain original Statement of Facts dates independently
            if (data.statementFacts) {
                // Keep raw string to preserve both date and time (e.g. "15/01/2026 14:30")
                $scope.voyageSchedule.startDate = data.statementFacts.commencement || '';
                $scope.voyageSchedule.endDate   = data.statementFacts.completion || '';

                // Keep datepicker input formatted as DD/MM/YYYY without time
                if (data.statementFacts.commencement) {
                    $scope.voyprofrep.fromDate = dateOnly(data.statementFacts.commencement);
                }
            }

        } else {
            $scope.voyageCostingSummary = null;
            $scope.voyageSchedule.startDate = '';
            $scope.voyageSchedule.endDate = '';
            logger.logError("No costing data found");
        }

    }).error(function () {
        $scope.loading = false;
        $scope.voyageSchedule.startDate = '';
        $scope.voyageSchedule.endDate = '';
        logger.logError("Error loading costing summary");
    });
};

$scope.deleteRow = function(obj, index) {

	if(confirm("Are you sure to delete?")){

		$http.post('app/estimates/delete', obj.estimateCode)
			.success(function(data){
				if(data.success){
					$scope.estimatesList.splice(index,1);
					logger.logSuccess("Deleted successfully");
				}else{
					logger.logError("Delete failed");
				}
			});
	}
};

$scope.approve = function(obj){

	if(obj.vesselOwner=='Third Party'){
		$location.path("/controlscreen/estimateThirdPartyView/"+obj.estimateCode+"/approve/"+obj.vesselOwner+"/"+obj.voyageCostingStatus);
	}else{
		$location.path("/controlscreen/estimateView/"+obj.estimateCode+"/approve/"+obj.vesselOwner+"/"+obj.voyageCostingStatus);
	}
};

$scope.printInvoice = function(invoiceNo){

    var url = 'app/invoice/print?invoiceno=' + invoiceNo + '&selectedDropDown=both';

    var wnd = window.open(url, 'Invoice',
        'height=700,width=900,toolbar=no,scrollbars=yes,resizable=yes');

    wnd.print();
};

// Voucher / invoice document print used by the Profitability ledger & summary
// links. Same helper the standalone Voyage Profitability Report uses, so the
// two screens behave identically (voucher numbers print as vouchers).
$scope.openVoucher = function(voucherNo){
    utilsService.reportVoucherPrint(voucherNo);
};





});