app.controller('transhipmetReportCtrl', function($scope, $rootScope, $http, $location, $timeout, logger, ngDialog, utilsService, $state, sharedProperties, $window, $stateParams) {

	$scope.rowCollection = [];
	$scope.displayedCollection = [];

	$scope.throughShipmentReport = {
		voyage: '',
		pol: '',
		pod: '',
		fpod: '',
		validFrom: '',
		validTo: '',
		bound: '',
		sector: ''

	}

	$scope.reset = function() {
		$scope.throughShipmentReport = {
			voyage: '',
			pol: '',
			pod: '',
			fpod: '',
			validFrom: '',
			validTo: '',
			bound: '',
			sector: ''

		}
		$scope.rowCollection = [];
		$scope.cleardata('pod_id');
		$scope.cleardata('fpod_id');
		$scope.cleardata('pol_id');
		$scope.cleardata('sectorList_id');
		$scope.cleardata('voyage_id');

	}
	$scope.cleardata = function(id) {
		$timeout(function() {
			$("#" + id).multiselect('deselectAll', false);
			$("#" + id).multiselect('updateButtonText');
			$("#" + id).multiselect('rebuild');

		}, 2, false);
	}

	$scope.generateSel = function(id) {
		$("#" + id).multiselect({
			maxHeight: 200,
			includeSelectAllOption: true,
			disableIfEmpty: true,
			enableCaseInsensitiveFiltering: true,
			onDropdownHide: function(event) {

			}
		});
	}
	$scope.generateSel('pod_id');
	$scope.generateSel('fpod_id');
	$scope.generateSel('pol_id');
	$scope.generateSel('sectorList_id');
	$scope.generateSel('voyage_id');

	$http.get('app/jvreport/voyage').success(function(datas) {
		$scope.voyageList = datas.lJvTariffBean;
		$scope.cleardata('voyage_id');
	});

	$http.get('app/reportBuilder/getServiceData').success(function(datas) {
		$scope.sectorList = datas.lReportBuilderBean;
		$scope.cleardata('sectorList_id');

	}).error(function(data) {
	});

	$http.get('app/Quotation/getMloMaster').success(function(datas) {
		$scope.mlomaster = datas.lQuotationBean;
	}).error(function(data) {

	});
	$scope.$watch('throughShipmentReport.sector', function(newValue, oldValue) {
		if (newValue && newValue !== '') {
			var url = 'app/loadingAvg/getVoyageService?service=' + newValue;
			$http.post(url).success(function(data) {
				$scope.voyageList = data;
			}).error(function() {
				logger.logError("Error loading vessels. Please try again.");
			});
		}
	});
	$http.get('app/commonUtility/getPortList').success(function(datas) {
		$scope.polList = datas;
		$scope.podList = datas;
		$scope.potList = datas;
		$scope.cleardata('fpod_id');
		$scope.cleardata('pod_id');
		$scope.cleardata('pol_id');
	});
	$scope.$watch('throughShipmentReport.voyage', function(newValue, oldValue) {
		if (newValue && newValue !== '') {
			var url = 'app/commonUtility//getPortByVoyage?voyageId=' + newValue;
			$http.post(url).success(function(data) {
				$scope.polList = data.portList;
				$scope.podList = data.portList;
				$scope.cleardata('fpod_id');
				$scope.cleardata('pod_id');
				$scope.cleardata('pol_id');
			}).error(function() {
				logger.logError("Error loading vessels. Please try again.");
			});
		}
	});
	$scope.checkundefined = function(value) {
		var invalid = false;
		if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
			invalid = true;
		}
		return invalid;

	}

	$scope.reportexcelexport = function(throughShipmentReport) {

		var d = new Date();
		var n = d.getMinutes();
		var s = d.getSeconds();
		var mon = Number(d.getMonth()) + 1;
		var day = d.getDate();
		var yr = d.getFullYear();
		var ms = d.getMilliseconds();

		$scope.filename = "ThroughShipmentReport" + day + "" + mon + "" + yr + "" + n + "" + s + "" + ms + ".xlsx";

		$scope.throughShipmentReport.filename = "ThroughShipmentReport" + day + "" + mon + "" + yr + "" + n + "" + s + "" + ms;

		$scope.throughShipmentReport.pol = $scope.checkundefined($scope.throughShipmentReport.pol) ? '' : $scope.throughShipmentReport.pol.join(",");
		$scope.throughShipmentReport.pod = $scope.checkundefined($scope.throughShipmentReport.pod) ? '' : $scope.throughShipmentReport.pod.join(",");
		$scope.throughShipmentReport.fpod = $scope.checkundefined($scope.throughShipmentReport.fpod) ? '' : $scope.throughShipmentReport.fpod.join(",");
		$scope.throughShipmentReport.sector = $scope.checkundefined($scope.throughShipmentReport.sector) ? '' : $scope.throughShipmentReport.sector.join(",");
		$scope.throughShipmentReport.voyage = $scope.checkundefined($scope.throughShipmentReport.voyage) ? '' : $scope.throughShipmentReport.voyage.join(",");

		if (($scope.throughShipmentReport.voyage != "" && $scope.throughShipmentReport.voyage != undefined) ||
			($scope.throughShipmentReport.validTo != "" && $scope.throughShipmentReport.validTo != undefined) ||
			($scope.throughShipmentReport.validFrom != "" && $scope.throughShipmentReport.validFrom != undefined) ||
			($scope.throughShipmentReport.sector != "" && $scope.throughShipmentReport.sector != undefined)) {

			$http.post('app/thruShipment/excelExport', $scope.throughShipmentReport).success(function(data) {
				$('#excelexportdataXl').remove();
				$('.excelexportdata').append('<div id="excelexportdataXl"></div>');
				var file = '<a id="tbExcelExport" stype="display:none" href="filePath/' + $scope.filename + '" download="' + $scope.filename + '"></a>'

				$('#excelexportdataXl').append(file);
				$("#tbExcelExport").bind('click', function() {
				});
				$('#tbExcelExport').simulateClick('click');

			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});

		} else {
			logger.logError("Please select at least one field for Export!..");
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