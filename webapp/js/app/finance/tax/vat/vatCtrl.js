'use strict';
app.controller('vatCtrl', function($scope, ngDialog, $rootScope, $http, $location,
                                    logger, utilsService, $state, sharedProperties, $window) {
    $scope.emptyobject         = {};
    $scope.showExcel           = true;
    $scope.dataLoopCount       = 0;
    $scope.offsetCount         = 0;
    $scope.limitCount          = 1000;
    $scope.updatedData         = [];
    $scope.rowCollection       = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage         = 150;
    $scope.emptyObject         = {};

//    $scope.add = function() {
//        $state.go('app.finance.tax.vat.add');
//    };
    
    $scope.view = function(docNo) {
    	console.log('docNo',docNo);
        $location.path("/tax/vat/view/" + docNo);
    };
    
    $scope.loadVatList = function() {
        $http.get('app/vatreturn/getVatReturnList')
             .success(function(data) {
                 $scope.rowCollection       = data;
                 $scope.displayedCollection = data;
             })
             .error(function() {
                 logger.logError("Failed to load VAT Return list.");
             });
    };
    
    $scope.deleteRow = function(docNo, index) {
        ngDialog.openConfirm({
            template : '<p>Are you sure you want to delete <strong>' + docNo + '</strong>?</p>'
                     + '<div class="text-center" style="margin-top:12px;">'
                     + '<button class="btn btn-danger btn-sm" ng-click="confirm()">Delete</button>&nbsp;'
                     + '<button class="btn btn-default btn-sm" ng-click="closeThisDialog()">Cancel</button>'
                     + '</div>',
            plain    : true
        }).then(function() {
            $http.post('app/vatreturn/deleteVatReturn', { docNo: docNo })
                 .success(function(data) {
                     if (data.status === 'SUCCESS') {
                         $scope.rowCollection.splice(index, 1);
                         logger.logSuccess("VAT Return deleted successfully.");
                     } else {
                         logger.logError(data.message || "Delete failed.");
                     }
                 })
                 .error(function() {
                     logger.logError("Server error during delete.");
                 });
        });
    };
    
    $scope.add = function() {
        $state.go('app.finance.tax.vat.add');
    };
    
    $scope.loadVatList();
});

app.controller('vatAddCtrl', function($scope, ngDialog, $modal, $rootScope, $http, $location,
                                       logger, utilsService, $state, sharedProperties, $window) {

    $http.get('app/usermaster/getCompanyList?formCode=F3852')
         .success(function(datas) { $scope.companyList = datas; })
         .error(function() {});

    $http.get('app/commonUtility/getVATDateList')
         .success(function(datas) { $scope.yearMonthList = datas; })
         .error(function() {});

    $scope.vat = {
        companyCode : null,
        monthYear   : []
    };
    $scope.reportData = null;

    $scope.hasAmount = function(val) {
        var n = parseFloat(val);
        return !isNaN(n) && n !== 0;
    };

    $scope.fmt = function(val) {
        if (val === null || val === undefined || val === '') return '';
        var n = parseFloat(val);
        return isNaN(n) ? val : n.toLocaleString('en-US', {
            minimumFractionDigits : 2,
            maximumFractionDigits : 2
        });
    };

    // ── Search ──
    $scope.searchVatReport = function() {

        var companyVal  = $scope.vat.companyCode;
        var monthYearArr = $scope.vat.monthYear; // array of selected monthYear ids e.g. ["202601","202602"]

        if (companyVal && typeof companyVal === 'object') companyVal = companyVal.id;

        if (!companyVal || !monthYearArr || monthYearArr.length === 0) {
            logger.logError("Please select required fields");
            return;
        }

        // Build month IN clause: ('01','02')  and collect distinct years
        var months = [];
        var years  = [];
        angular.forEach(monthYearArr, function(val) {
            val = val.toString();
            var yr  = val.substring(0, 4);
            var mon = val.substring(4, 6);
            if (months.indexOf(mon) === -1) months.push(mon);
            if (years.indexOf(yr)   === -1) years.push(yr);
        });

        // Format as SQL IN clause strings: '01','02'
        var monthInClause = months.map(function(m) { return "'" + m + "'"; }).join(',');
        var yearInClause  = years.map(function(y)  { return "'" + y + "'"; }).join(',');

        // Use first selected value as monthYear for reference/display
        var firstMonthYear = monthYearArr[0].toString();

        var payload = {
            companyCode  : companyVal,
            monthYear    : firstMonthYear,
            type         : 1,
            month        : monthInClause,
            year         : yearInClause,
            monthList    : months,
            yearList     : years
        };

        console.log("VAT Search Payload:", payload);

        // Keep the search params around so the breakup popup can reuse them
        $scope.lastVatPayload = payload;

        $http.post('app/vatreturn/getVATAmountDetails', payload)
             .success(function(data) {
                 $scope.reportData = data;

                 // Calculate Net VAT Due (row 15) = Output VAT − Input VAT
                 var outputVat = parseFloat(data.stdVATamountTotal)  || 0;
                 var inputVat  = parseFloat(data.stdExpensesVATTotal) || 0;
                 $scope.reportData.netVatDue = (outputVat - inputVat)
                     .toLocaleString('en-US', { minimumFractionDigits: 2, maximumFractionDigits: 2 });
             })
             .error(function() {
                 logger.logError("Failed to fetch VAT data. Please try again.");
             });
    };

    // ── Breakup popup (drill-down) for a VAT line amount ──
    $scope.openVatBreakup = function(section, title) {
        if (!$scope.lastVatPayload) {
            logger.logError("Please search first.");
            return;
        }

        var req = angular.copy($scope.lastVatPayload);
        req.section = section;

        $http.post('app/vatreturn/getVatBreakupDetails', req)
             .success(function(data) {
                 $scope.vatBreakupTitle = title;
                 $scope.vatBreakupList  = data || [];

                 var amountTotal = 0, taxTotal = 0;
                 angular.forEach($scope.vatBreakupList, function(line) {
                     amountTotal += parseFloat(line.amount) || 0;
                     taxTotal    += parseFloat(line.tax)    || 0;
                 });
                 $scope.vatBreakupAmountTotal = amountTotal;
                 $scope.vatBreakupTaxTotal    = taxTotal;

                 $scope.vatBreakupModal = $modal.open({
                     templateUrl : 'vatBreakupModal',
                     scope       : $scope,
                     size        : 'lg',
                     windowClass : 'modal-xl vat-breakup-modal-wide',
                     backdrop    : 'static'
                 });
             })
             .error(function() {
                 logger.logError("Failed to load breakup details. Please try again.");
             });
    };

    $scope.closeVatBreakupModal = function() {
        if ($scope.vatBreakupModal) {
            $scope.vatBreakupModal.close();
        }
    };

    // ── PIN -> opens the print preview for the underlying voucher/invoice ──
    $scope.printVatVoucher = function(voucherNo) {
        if (!voucherNo) return;
        utilsService.reportVoucherPrint(voucherNo);
    };

    // ── Finalize ──
    $scope.finalizeReport = function() {
        if (!$scope.reportData) {
            logger.logError("No report data to finalize.");
            return;
        }

        // Attach companyCode + monthYear to payload (already in reportData
        // if your API returned them; if not, merge from $scope.vat)
        var payload = angular.copy($scope.reportData);
        payload.companyCode = $scope.vat.companyCode;
        payload.monthYear   = $scope.vat.monthYear.length > 0 ? $scope.vat.monthYear[0].toString() : '';

        $http.post('app/vatreturn/finalizeVATReturn', payload)
             .success(function(data) {
                 if (data.status === 'SUCCESS') {
                     logger.logSuccess("VAT Return Finalized. Doc No: " + data.docNo);

                     // Show doc number on screen
                     $scope.finalizedDocNo = data.docNo;

                     // Disable finalize button after success
                     $scope.isFinalized = true;
                     $state.go('app.finance.tax.vat.list');


                 } else {
                     logger.logError(data.message || "Failed to finalize VAT Return.");
                 }
             })
             .error(function() {
                 logger.logError("Server error while finalizing VAT Return.");
             });
    };
});
app.controller('vatViewCtrl', function($scope, ngDialog, $rootScope, $http,
		$location, logger, utilsService, $state, sharedProperties, $window, $stateParams) {

	$scope.emptyobject = {};
	$scope.showExcel = true;
	$scope.dataLoopCount = 0;
	$scope.offsetCount = 0;
	$scope.limitCount = 1000;
	$scope.updatedData = [];
	$scope.rowCollection = [];
	$scope.displayedCollection = [];
	$scope.itemsByPage = 150;
	$scope.emptyObject = {};

	$scope.hdrData = null;
	$scope.outputRows = [];
	$scope.inputRows = [];
	$scope.netRows = [];
	$scope.isLoading = false;

	// ── Format "022026" → "Feb 2026" ──
	var monthNames = [ 'Jan', 'Feb', 'Mar', 'Apr', 'May', 'Jun', 'Jul', 'Aug',
			'Sep', 'Oct', 'Nov', 'Dec' ];

	$scope.formatMonthYear = function(monthYear) {
		if (!monthYear || monthYear.length < 6)
			return monthYear;
		var mm = parseInt(monthYear.substring(0, 2), 10);
		var yyyy = monthYear.substring(2, 6);
		var name = (mm >= 1 && mm <= 12) ? monthNames[mm - 1] : monthYear;
		return name + ' ' + yyyy;
	};
    console.log('$stateParams.docNo',$stateParams.docNo);
	// ── Load data using docNo passed from list page ──
	$scope.loadVatView = function() {
	    var selectedItem =  $stateParams.docNo;

	    if (!selectedItem) {
	        logger.logError("No VAT Return selected.");
	        $state.go('app.finance.tax.vat.list');
	        return;
	    }

	    $scope.isLoading = true;

	    $http.post('app/vatreturn/getVatReturnByDocNo', { docNo: selectedItem })
	    .success(function(data) {
	        $scope.isLoading = false;
	        if (data.status === 'ERROR') {
	            logger.logError(data.message);
	            return;
	        }
	        $scope.hdrData    = data.header;
	        $scope.outputRows = [];
	        $scope.inputRows  = [];
	        $scope.netRows    = [];
	        angular.forEach(data.details, function(row) {
	            if      (row.section === 'OUTPUT') { $scope.outputRows.push(row); }
	            else if (row.section === 'INPUT')  { $scope.inputRows.push(row);  }
	            else if (row.section === 'NET')    { $scope.netRows.push(row);    }
	        });
	    })
	    .error(function() {
	        $scope.isLoading = false;
	        logger.logError("Failed to load VAT Return details.");
	    });
	};

    $scope.openPayment = function() {
        $location.path("/tax/vat/payment/" + $scope.hdrData.docNo);

    };

    $scope.openReceipt = function () {
        $state.go('app.finance.tax.vat.receipt',
            { docNo: $scope.hdrData.docNo },
            { reload: true }
        );
    };
    
	$scope.goBack = function() {
		$state.go('app.finance.tax.vat.list');
	};

	// ── Init ──
	$scope.loadVatView();
});
