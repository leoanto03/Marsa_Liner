app.controller('bookingvsratereqCtrl', function(
	$scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, $timeout, $window, $localStorage) {
		
	$scope.pageCounters = [10, 15, 25, 50, 75, 100, 125, 150];
	$scope.itemsByPage = 150;
    
	$(function() {
		$('[data-toggle="tooltip"]').tooltip();
	});

	$scope.resetData = function() {
		$scope.bookingvsratereq = {
			voyageNo: '',
			pol: '',
			pod: '',
			filePath: '',
			fileName: ''
		};
		$scope.rowCollection = [];
	};

	$scope.bookingvsratereq = {
		voyageNo: '',
		pol: '',
		pod: '',
		filePath: '',
		fileName: ''
	};

	$http.get('app/commonUtility/getVoyageList').success(function(datas) {
		$scope.voyageList = datas;
	}).error(function(datas) {
	});

	$scope.$watch('bookingvsratereq.voyageNo', function(newValue, oldValue) {

		$scope.polList = [];
		$scope.podList = [];

		if (newValue != '') {

			$http.post('app/loadingSummary/voyagePort?voyageCode=' + newValue).success(function(data) {
				$scope.polList = data.listPolList;
				$scope.podList = data.listPodList;
			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});

		}
	});

	$scope.viewData = function() {

		if ($scope.bookingvsratereq.voyageNo != null && $scope.bookingvsratereq.voyageNo != undefined && $scope.bookingvsratereq.voyageNo != '') {

			$http.post('app/loadingUnitReport/getSearchList', $scope.bookingvsratereq).success(function(data) {

				if (data.success == true) {
					$scope.rowCollection = data.rowList;
				} else {
					$scope.rowCollection = [];
				}
			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});
		} else {
			logger.logError("Please select voyage!");
		}
	};

	$scope.exportData = function() {
		$scope.bookingvsratereq.filePath = "filePath/BookingvsRateRequest.xlsx";
		$scope.bookingvsratereq.fileName = "BookingvsRateRequest.xlsx";

		if ($scope.bookingvsratereq.voyageNo != null && $scope.bookingvsratereq.voyageNo != undefined && $scope.bookingvsratereq.voyageNo != '') {

			$http.post('app/loadingUnitReport/exportBookingvsRateRequest', $scope.bookingvsratereq).success(function(data) {
				console.log(data);
				console.log(data.fileName);
				if (data.success == true) {
					logger.logSuccess(data.message);
					$("#bookvsRateReqXLExport").bind('click', function() {
					});
					$('#bookvsRateReqXLExport').simulateClick('click');
				} else {
					logger.logError(data.message);
				}
			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});
		} else {
			logger.logError("Please select vessel!");
		}
	};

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
	
	
	// Approve Row Wise
	
	$scope.approveRR = function(rowitem) {

		if (rowitem.raterequestno != null && rowitem.raterequestno != '-' && rowitem.raterequestno != '') {

			$http.post('app/loadingUnitReport/approveRR', rowitem.raterequestno).success(function(data) {

				if (data.success == true) {
					logger.logSuccess(data.message);
					$scope.viewData();
				} else {
					logger.logError(data.message);
				}
			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});
		} else {
			logger.logError("Rate Request Quote is not available!");
		}
	};
	
	// Reject Row Wise
	
	$scope.rejectRR = function(rowitem) {

		if (rowitem.raterequestno != null && rowitem.raterequestno != '-' && rowitem.raterequestno != '') {

			$http.post('app/loadingUnitReport/rejectRR', rowitem.raterequestno).success(function(data) {

				if (data.success == true) {
					logger.logSuccess(data.message);
					$scope.viewData();
				} else {
					logger.logError(data.message);
				}
			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});
		} else {
			logger.logError("Rate Request Quote is not available!");
		}
	};
	
	// File Upload Option
	$scope.uploadData = function() {
		ngDialog.close();
		ngDialog.open({
			template: 'fileModal',
			scope: $scope
		});
	};

	$rootScope.uploadFile = function(element) {
		$scope.excelfile = element.files[0];
	}

	$rootScope.closeFileDialog = function() {
		ngDialog.close();
	};

	$rootScope.uploadSummary = function() {
		ngDialog.close();
		var excelfile = $scope.excelfile;
		var fileExtension = excelfile.name;
		var fName = [];
		fName = fileExtension.split(".");

		var frmData = new FormData();
		frmData.append("file", excelfile);
		$.ajax({
			type: "POST",
			url: "app/loadingUnitReport/uploadfile",
			data: frmData,
			contentType: false,
			processData: false,
			success: function(result) {
				if (result.success) {
					logger.logSuccess(result.message);
				} else {
					logger.logError(result.message);
				}

			}

		});
	}


});


