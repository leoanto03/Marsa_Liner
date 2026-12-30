'use strict';
app.controller('sectorWiseRateCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $state) {

	$scope.swRate = {
		vesselId: '',
		vesselName: '',
		voyageNo: '',
		sector: '',
		pol: '',
		pod: '',
		mlo: '',
		mloName: '',
		fromDate: '',
		toDate: ''
	};

	$scope.getDropdownvalue = function() {

		//Get Sector dropDown
		$http.post('app/commonUtility/getSector').success(function(data) {
			$scope.sectorList = data.lCommonUtilityBean;
		});

		//Get Customer dropDown 
		$http.get('app/Quotation/getCustomerMaster').success(function(datas) {
			$scope.mloList = datas.lQuotationBean;
		});
	};

	$scope.$watch('swRate.sector', function(newValue, oldValue) {
		$scope.swRate.vesselId = '';
		$scope.vesselList = [];
		if (newValue != '') {
			$scope.onChangeSector($scope.swRate.sector);
		}

	});

	$scope.$watch('swRate.vesselId', function(newValue, oldValue) {
		$scope.swRate.voyageNo = '';
		$scope.voyageList = [];
		if (newValue != '') {
			$scope.onChangeVessel($scope.swRate.vesselId);
		}

	});

	$scope.$watch('swRate.voyageNo', function(newValue, oldValue) {
		$scope.swRate.pol = '';
		$scope.swRate.pod = '';
		$scope.pollist = [];
		$scope.podlist = [];
		if (newValue != '') {
			$scope.onChangeVoyage($scope.swRate.voyageNo);
		}

	});

	$scope.$watch('swRate.mlo', function(newValue, oldValue) {

		//		let match = $scope.mloList.find(o => o.id === newValue);   
		//		$scope.swRate.mloName = match ? match.name : '';

		$scope.swRate.mloName = ($scope.mloList.find(o => String(o.id) === newValue) || {}).mlo || null; // ONE LINE VERSION
		console.log($scope.swRate.mloName);
	});

	//Get Vessel dropDown
	$scope.onChangeSector = function(sector) {
		$http.post('app/commonUtility/getSectorVessel?sectorCode=' + sector).success(function(data) {
			$scope.vesselList = data;
		});
	};

	//Get Voyage dropDown
	$scope.onChangeVessel = function(vesselId) {
		$http.get('app/commonUtility/voyageList?vesselCode=' + vesselId).success(function(data) {
			$scope.voyageList = data;
		});
	};

	//Get POL and POD dropDown
	$scope.onChangeVoyage = function(voyageNo) {
		$http.get('app/loadingSummary/voyagePort?voyageCode=' + voyageNo).success(function(result) {
			$scope.pollist = result.listPolList;
			$scope.podlist = result.listPodList;
		});
	};

	$scope.getDropdownvalue();

	$scope.resetAll = function() {
		$('#vesselId').find('.fa-remove').click();
		$('#voyageNo').find('.fa-remove').click();
		$('#sector_id').find('.fa-remove').click();
		$('#mloshortname_id').find('.fa-remove').click();
		$('#pol_id').find('.fa-remove').click();
		$('#pod_id').find('.fa-remove').click();
		$scope.swRate.vesselId = '';
		$scope.swRate.voyageNo = '';
		$scope.swRate.sector = '';
		$scope.swRate.mlo = '';
		$scope.swRate.pol = '';
		$scope.swRate.pod = '';
		$scope.swRate.fromDate = '';
		$scope.swRate.toDate = '';
	}

	$scope.excelexport = function(swRate) {

		if ($scope.swRate.sector != null && $scope.swRate.sector != '' && $scope.swRate.sector != undefined
			|| $scope.swRate.vesselId != null && $scope.swRate.vesselId != '' && $scope.swRate.vesselId != undefined
			|| $scope.swRate.voyageNo != null && $scope.swRate.voyageNo != '' && $scope.swRate.voyageNo != undefined
			|| $scope.swRate.mlo != null && $scope.swRate.mlo != '' && $scope.swRate.mlo != undefined
			|| $scope.swRate.pol != null && $scope.swRate.pol != '' && $scope.swRate.pol != undefined
			|| $scope.swRate.pod != null && $scope.swRate.pod != '' && $scope.swRate.pod != undefined
			|| $scope.swRate.fromDate != null && $scope.swRate.fromDate != '' && $scope.swRate.fromDate != undefined
			|| $scope.swRate.toDate != null && $scope.swRate.toDate != '' && $scope.swRate.toDate != undefined) {

			$('.LoadingIndicator').show();

			$http.post("app/sectorWiseRateReport/generateExcel", $scope.swRate).success(function(response) {

				if (response.success) {
					$("#swRateexcrpt").bind('click', function() {
					});
					$('#swRateexcrpt').simulateClick('click');
					logger.logSuccess("Exported successfully!");
					$('.LoadingIndicator').hide();
				} else {
					if (response.message != '') {
						logger.logError(response.message);
					} else {
						logger.logError("Failed to export");
					}
					$('.LoadingIndicator').hide();
				}

			}).error(function(result) {
				logger.logError("Error Please Try Again");
			});
		} else {
			logger.logError("Please select any one field!");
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
	};

});