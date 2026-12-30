'use strict';
app.controller('legalListCtrl', function($scope, $timeout, $stateParams,sharedProperties,toaster,
		$filter, $rootScope, $http, $location, logger, $state, ngDialog,$controller,$injector ,$window) {
	
	$scope.itemsByPage = 150;
	$scope.numPages = 0;
	$scope.offsetCount = 0;
	$scope.limitCount = 1000;
	$scope.rowCollection = [];
	$scope.displayedCollection = [];
	$scope.itemsByPage = 150;
	$scope.legal = {
		pod: '',	
	}
	
	$scope.getList = function() {
		$http.post('app/legal/list', $scope.legal).success(function(datas) {
			if(datas.length > 0) {
				$scope.rowCollection = datas;
			} else {
				logger.logError("No Record Found !...");
			}
		});
	}
	$scope.getList();
	
	$scope.add = function() {
        $state.go('app.master.legal.add');
	}
	
	$scope.edit = function(legalClaimCode) {
		$state.go('app.master.legal.edit', { legalClaimCode: legalClaimCode });
	}
	
	$scope.view = function(legalClaimCode) {
		$state.go('app.master.legal.view', { legalClaimCode: legalClaimCode });
	}
	
	$scope.exportExcel = function() {
	    $http.post('app/legal/exportExcel', $scope.legal).success(function(response) {
	        if (response) {
	            $("#legalExportLink").bind('click', function() {
	            });
	            $('#legalExportLink').simulateClick('click');
	            logger.logSuccess("Legal Report Exported successfully!");
	        } else {
	            logger.logError("Failed to export");
	        }
	    }).error(function(response) {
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
	            this.click();
	        }
	    });
	}

});
