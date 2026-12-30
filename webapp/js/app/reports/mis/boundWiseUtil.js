'use strict';
app.controller('boundWiseUtilCtrl', function($templateCache, $scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $sce, $filter, $timeout) {

	$scope.hideUploadIcon = true;
	$scope.hideAddIcon = true;
	$scope.hideEditIcon = true;
	$scope.voyageList = [];
	$scope.serviceList = [];

	$scope.bWise = {
		fromDate: '',
		toDate: '',
		sectorId: '',
		lsector: [],
		filePath: '',
		fileName: ''
	}

	$http.get('app/agencyTariff/service').success(function(datas) {
		$scope.serviceList = datas.avgServiceList;

		// service list
		$timeout(function() { // You might need this timeout to be sure its
			// run after DOM render.
			$("#sectorId").multiselect({
				maxHeight: 200,
				includeSelectAllOption: true,
				selectAllText: 'Select All',
				enableFiltering: true,
				enableCaseInsensitiveFiltering: true,
				filterPlaceholder: 'Search',
				onChange: function(element, checked) {
					console.log(element);
					var ct = "";
					if ($scope.serviceList.length > 0) {
						$scope.bWise.sectorId = '';
						angular.forEach($scope.bWise.lsector, function(item, key) {
							if (ct == "") {
								ct = "'" + item.id + "'";
							} else {
								ct += ",'" + item.id + "'";
							}
							$scope.bWise.sectorId = ct;
						});
					}

					else {
						$scope.serviceList = [];
						$scope.serviceList = 'Select';
					}
				}
			});
			$("#sectorId").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
		}, 2, false);

	}).error(function(datas) {
	});


	$scope.excelExport = function(bean) {
		if ($scope.bWise.fromDate != null && $scope.bWise.fromDate != '' && $scope.bWise.toDate != null && $scope.bWise.toDate != '') {
			if ($scope.bWise.sectorId != null && $scope.bWise.sectorId != '') {
				$http.post('app/bwiseUtil/generateExcelReport', $scope.bWise).success(function(data) {
					if (data.success == true) {
						logger.logSuccess("Report Exported successfully!");
						$scope.bWise.filePath = "filePath/" + data.fileName;
						$scope.bWise.fileName = data.fileName;
						$timeout(function() {
							$('#excelExportBwiseUtil').simulateClick('click')
						}, 100);
					}
				}).error(function(data) {
					logger.logError("Error Please Try Again");
				});
			} else {
				logger.logError("Please select Sector");
			}
		} else {
			logger.logError("Please Select From and To Date");
		}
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
