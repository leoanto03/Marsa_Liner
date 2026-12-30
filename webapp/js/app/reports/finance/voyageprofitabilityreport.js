'use strict';

app.factory('VOYPROFIT', function ($http, $q) {

    var VOYPROFIT = {};

    VOYPROFIT.getVesselList = function () {
        var deferred = $q.defer();

        $http.post('app/operations/arrivalcorrectionreport/vesselList')
            .success(function (response) {
                deferred.resolve(response.vesselList);
            })
            .error(function (error) {
                deferred.reject(error);
            });

        return deferred.promise;
    };

    VOYPROFIT.getVoyageList = function (vesselCode) {
        var deferred = $q.defer();

        $http.get('app/commonUtility/voyageList?vesselCode=' + vesselCode)
            .success(function (response) {
                deferred.resolve(response);
            })
            .error(function (error) {
                deferred.reject(error);
            });

        return deferred.promise;
    };

    return VOYPROFIT;
});

    app.controller('voyprofitabilityreportCtrl', function($scope, $rootScope,$http, logger, $log, ngDialog, $modal, $window,$location,$filter,$timeout,$controller,VOYPROFIT, utilsService) {
        $scope.voyprofrep={
        		companyCode : 'C0001',
                fromDate:'',
                toDate:'',
                company:'',
                vesselcode:'',
                voyage:'',
                currency:'USD'
             }
        $scope.totals = {
        	    incomeUsd: 0,
        	    incomeAed: 0,
        	    expenseUsd: 0,
        	    expenseAed: 0,
        	    netUsd: 0,
        	    netAed: 0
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
        
     // Hide sections initially
        $scope.showReportSection = false;
        $scope.showSummarySection = false;
        $scope.showVoyageDetails = false;
        
        $scope.itemsByPage = 100;

        $scope.formreset = function () {

            // Reset form model
            $scope.voyprofrep = {
                companyCode: 'C0001',
                fromDate: '',
                toDate: '',
//                company: '',
                vesselcode: '',
                voyage: '',
                currency: 'USD'
            };

            // Reset lists
            $scope.rowCollection = [];
            $scope.displayedCollection = [];
            $scope.voyageList = [];
            $scope.voyageDetails = {};

            // Reset totals
            $scope.totals = {
                incomeUsd: 0,
                incomeAed: 0,
                expenseUsd: 0,
                expenseAed: 0,
                netUsd: 0,
                netAed: 0
            };

            // Hide sections
            $scope.showReportSection = false;
            $scope.showSummarySection = false;
            $scope.showVoyageDetails = false;

            // Optional: Clear date inputs (if using jQuery datepicker)
            $('#fromDate').val('');
            $('#toDate').val('');
        };

        
        $scope.loadVessels = function() {

            VOYPROFIT.getVesselList($scope.voyprofrep)
                .then(function(data) {
                    $scope.vesselList = data;
                }, function() {
                    logger.logError("Failed to load vessels");
                });

        };
        
        $scope.loadVessels();
        
        $scope.$watch('voyprofrep.vesselcode', function(newVal) {

            if (!newVal) return;

            VOYPROFIT.getVoyageList(newVal)
                .then(function(data) {
                    $scope.voyageList = data;
                }, function() {
                    logger.logError("Failed to load voyages");
                });

        });
        
        $http.get('app/usermaster/getCompanyList?formCode=' + 'F0166').success(function(datas) {
            $scope.companyList = datas;

            var foundItemDest = $filter('filter')($scope.companyList, {
                baseCompany : 1
            })[0];
            $scope.voyprofrep.companyCode = foundItemDest.id;
        }).error(function(datas) {
        });

        $timeout(function () {

            $('#voyprof_fromDate').datetimepicker({
                format: 'DD/MM/YYYY',
                pickTime: false
            });

            $('#voyprof_toDate').datetimepicker({
                format: 'DD/MM/YYYY',
                pickTime: false
            });

        }, 100);

        
        $scope.viewVoyProfit = function () {

            $scope.voyprofrep.fromDate = $('#fromDate').val();
            $scope.voyprofrep.toDate = $('#toDate').val();
            
            if (!$scope.validateDateRange()) {
                return;
            }

            // Convert empty string to null
            if (!$scope.voyprofrep.fromDate || $scope.voyprofrep.fromDate.trim() === '') {
                $scope.voyprofrep.fromDate = null;
            }

            if (!$scope.voyprofrep.toDate || $scope.voyprofrep.toDate.trim() === '') {
                $scope.voyprofrep.toDate = null;
            }
            
            // VALIDATION BLOCK
            
            if (!$scope.voyprofrep.companyCode) {
                logger.logError("Please select Company");
                return;
            }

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
            
            $http.post('app/voyprofreport/getVoyageProfitabilityReport',
                       $scope.voyprofrep)
                .success(function (data) {

                    if (data.success) {

                        // View Report: consolidate detail lines into one row per voucher.
                        // Account Head column is hidden in the list, so lines that differ
                        // only by account head are merged and their Income/Expense summed.
                        $scope.rowCollection = $scope.consolidateByVoucher(data.voyageProfitabilityList);
                        $scope.voyageRoute = data.voyageList[0].voyage;
                        $scope.sailingDate = data.voyageList[0].sailingDate;
                        $scope.voyageTotalDays = data.voyageList[0].voyageTotalDays;
                        $scope.totalTeusLoaded = data.voyageList[0].totalTeusLoaded;
                        $scope.totalTeusLoaded = data.voyageList[0].totalTeusLoaded;
                        $scope.bunkerConsumption = data.voyageList[0].bunkerConsumption;
                        $scope.teuUtilization = data.voyageList[0].teuUtilization; $scope.tonnageUtilization = data.voyageList[0].tonnageUtilization;
                        $scope.eta = data.voyageList[0].commenceDate;
                        $scope.etd = data.voyageList[0].completionDate;
                        $scope.proforma = data.voyageList[0].proformaDays;
                        
                        $scope.displayedCollection =
                            [].concat($scope.rowCollection);

                        $scope.calculateTotals();
                        
                        // SHOW sections
                        $scope.showReportSection = true;
                        $scope.showVoyageDetails = true;
                        $scope.showSummarySection = false;

                    } else {
                        logger.logError("No Records Found!");

                        // Hide if no data
                        $scope.showReportSection = false;
                        $scope.showVoyageDetails = false;
                    }

                }).error(function () {
                    logger.logError("Error Please Try Again");
                });
        };
        
        
        $scope.viewSummary = function () {

            $scope.voyprofrep.fromDate = $('#fromDate').val();
            $scope.voyprofrep.toDate = $('#toDate').val();
            
            if (!$scope.validateDateRange()) {
                return;
            }

            // Convert empty string to null
            if (!$scope.voyprofrep.fromDate || $scope.voyprofrep.fromDate.trim() === '') {
                $scope.voyprofrep.fromDate = null;
            }

            if (!$scope.voyprofrep.toDate || $scope.voyprofrep.toDate.trim() === '') {
                $scope.voyprofrep.toDate = null;
            }
            
            // VALIDATION BLOCK
            
            if (!$scope.voyprofrep.companyCode) {
                logger.logError("Please select Company");
                return;
            }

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
            
            $http.post('app/voyprofreport/viewSummary',
                       $scope.voyprofrep)
                .success(function (data) {

                    if (data.success) {

                    	
                    	 $scope.rowCollection = data.voyageProfitabilityList;
                         $scope.voyageRoute = data.voyageList[0].voyage;
                         $scope.sailingDate = data.voyageList[0].sailingDate;
                         $scope.voyageTotalDays = data.voyageList[0].voyageTotalDays;
                         $scope.totalTeusLoaded = data.voyageList[0].totalTeusLoaded;
                         $scope.totalTeusLoaded = data.voyageList[0].totalTeusLoaded;
                         $scope.bunkerConsumption = data.voyageList[0].bunkerConsumption;
                         $scope.teuUtilization = data.voyageList[0].teuUtilization; $scope.tonnageUtilization = data.voyageList[0].tonnageUtilization;
                         $scope.eta = data.voyageList[0].commenceDate;
                         $scope.etd = data.voyageList[0].completionDate;
                         $scope.proforma = data.voyageList[0].proformaDays;
                    	
                        $scope.rowCollection = data.voyageProfitabilityList;
                        $scope.displayedCollection =
                            [].concat($scope.rowCollection);

                        $scope.calculateTotals();
                        
                        // SHOW sections
                        $scope.showSummarySection = true;
                        $scope.showVoyageDetails = true;
                        $scope.showReportSection = false;

                    } else {
                        logger.logError("No Records Found!");

                        // Hide if no data
                        $scope.showSummarySection = false;
                        $scope.showVoyageDetails = false;
                    }

                }).error(function () {
                    logger.logError("Error Please Try Again");
                });
        };
        
        $scope.exportExcel = function(){
        	
        	 // Convert empty string to null
            if (!$scope.voyprofrep.fromDate || $scope.voyprofrep.fromDate.trim() === '') {
                $scope.voyprofrep.fromDate = null;
            }

            if (!$scope.voyprofrep.toDate || $scope.voyprofrep.toDate.trim() === '') {
                $scope.voyprofrep.toDate = null;
            }
            
            // VALIDATION BLOCK
            
            if (!$scope.voyprofrep.companyCode) {
                logger.logError("Please select Company");
                return;
            }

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
            
        	 $http.post('app/voyprofreport/exportExcel', $scope.voyprofrep).success(function(data) {
        		 
        		 $scope.exportedFileName = data;  // store for binding	
             	
                 if($scope.exportedFileName && $scope.exportedFileName !== ""){
                  // trigger <a> click
                     $timeout(function() {
                         $('#voyProfExport').simulateClick('click')
                     }, 100);                   
                     logger.logSuccess("Exported successfully!");
                 }else{
                     logger.logSuccess("Failed to export");
                 }
        		 
        	 }).error(function () {
                 logger.logError("Error Please Try Again");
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
        
        // Consolidate View Report detail lines into one row per voucher.
        // Rows are grouped by Voucher No + Date + Payer + Supplier; rows that
        // differ only by the (now-hidden) Account Head collapse into a single
        // row with their Income/Expense amounts summed.
        $scope.consolidateByVoucher = function (list) {

            var map = {};
            var consolidated = [];

            angular.forEach(list, function (item) {

                var key = [
                    item.particulars,
                    item.ledgerDate,
                    item.payerCode,
                    item.payerName,
                    item.supplierCode,
                    item.supplierName
                ].join('||');

                if (!map[key]) {
                    map[key] = {
                        particulars  : item.particulars,
                        ledgerDate   : item.ledgerDate,
                        payerCode    : item.payerCode,
                        payerName    : item.payerName,
                        supplierCode : item.supplierCode,
                        supplierName : item.supplierName,
                        incomeUsd    : 0,
                        incomeAed    : 0,
                        expenseUsd   : 0,
                        expenseAed   : 0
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

            $scope.totals.netUsd =
                $scope.totals.incomeUsd - $scope.totals.expenseUsd;

            $scope.totals.netAed =
                $scope.totals.incomeAed - $scope.totals.expenseAed;

        }; 
        
        $scope.validateDateRange = function () {

            var from = $('#fromDate').val();
            var to   = $('#toDate').val();

            if (from && !to) {
                logger.logError("Please select To Date");
                return false;
            }

            if (!from && to) {
                logger.logError("Please select From Date");
                return false;
            }

            return true;
        };
        
        
        $scope.openVoyageDaysPopup = function () {
            ngDialog.open({
                scope: $scope,
                template: 'views/reports/finance/voyageDaysPopup',
                controller: $controller('voyageDaysPopupController', {
                    $scope: $scope
                }),
                className: 'ngdialog-theme-plain',
                showClose: false,
                closeByDocument: false,
                closeByEscape: false
            });

        };
        
        app.controller('voyageDaysPopupController',
        	    function ($scope,ngDialog) {

        	        $scope.closePopup = function () {
        	            ngDialog.close();
        	        };

        	    });
        
        
        $scope.openVoucher = function(voucherNo){
            utilsService.reportVoucherPrint(voucherNo);
        };
        
    });