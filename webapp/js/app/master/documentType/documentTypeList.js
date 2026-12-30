'use strict';

app.controller('documentTypeList', function($scope, $timeout, $stateParams, sharedProperties, toaster,
		$filter, $rootScope, $http, $location, logger, $state, ngDialog, $controller, $injector, $window) {
	
	$scope.rowCollection = [];
	$scope.displayedCollection = [];
	
	$scope.itemsByPage = 150;

	$scope.legal = { pod: '' };
	
	// Fetch List
	$scope.getList = function() {
		$http.post('app/legal/documentTypeList', $scope.legal).success(function(datas) {
			if(datas.length > 0) {
				$scope.rowCollection = datas;
			} else {
				logger.logError("No Record Found !...");
			}
		}).error(function(data) {
			logger.logError("Error in fetching list!...");
		});
	};
	$scope.getList();
	
	// Add Navigation
	$scope.add = function() {
        $state.go('app.master.documentType.add');
	};
	
	// Edit Navigation
	$scope.edit = function(lctcCode) {
    $state.go('app.master.documentType.edit', { lctcCode: lctcCode });
};

// View Navigation
$scope.view = function(legalClaimCode) {
    $state.go('app.master.documentType.view', { lctcCode: legalClaimCode });
};
	
	// Delete Function with Confirmation Notification
	$scope.deleteRow = function(lctcCode) {
        ngDialog.openConfirm().then(function() {
            $http.post('app/legal/deleteDocumentType?legalClaimId=' + lctcCode).success(function(datas) {
                if(datas.success) {
                    logger.logSuccess("Deleted Successfully...!");
                    $scope.getList(); // Reload list after delete
                } else {
                    logger.logError(datas.message || "Error in Delete !...");
                }
            }).error(function(data) {
                logger.logError("Network Error in Delete!...");
            });
        });
	};

	// Excel Export
	$scope.exportExcel = function() {
	    $http.post('app/legal/documentTypeExportExcel', $scope.legal).success(function(response) {
	        if (response) {
	            $('#documentExportLink').simulateClick('click');
	            logger.logSuccess("Report Exported successfully!");
	        } else {
	            logger.logError("Failed to export");
	        }
	    }).error(function(response) {
	        logger.logError("Error Please Try Again");
	    });
	};
	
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
	};
});
