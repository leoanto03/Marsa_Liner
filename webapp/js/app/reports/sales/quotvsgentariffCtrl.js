'use strict';
app.controller('quotgenreportCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, $timeout, utilsService, $controller, $stateParams, $state, $window, sharedProperties) {
	$('#validFromDate').datetimepicker({
		format: 'DD/MM/YYYY',
		pickTime: false
	})
	$('#validToDate').datetimepicker({
		format: 'DD/MM/YYYY',
		pickTime: false
	})
	$scope.pageCounters = [10, 15, 25, 50, 75, 100, 125, 150, 500];
	$scope.vesselList = [];
	$scope.voyageList = [];
	$scope.freightReport = {
		mloshtname: '',
		validFrom: '',
		pod: '',
		pol: '',
		poliso: '',
		podiso: '',
		validTo: '',
		quotationNo: '',
		contType: '',
		vessel: '',
		lpol: [],
		lfpod: [],
		lpoliso: [],
		lpodiso: [],
		lsector: [],
		sector: '',
		voyage: '',
		frmDate: '',
		toDate: '',
		serCheck: false,
		genQuotation: [],
		method:'',
		bason:'VP'
	};



	$scope.containerList = [];
	$scope.messageHeaderList = [];
	$scope.polList = [];
	$scope.fpodList = [];
	$scope.portpolIsoList = [];
	$scope.portpodIsoList = [];
	$scope.mlomaster = [];
	$scope.getDropdownvalue = function() {
	
		var formCode = $('#form_code_id').val();

		$http.get('app/Quotation/getCustomerMaster').success(function(datas) {
			$scope.mlomaster = datas.lQuotationBean;
		}).error(function(data) {

		});
		
		$http.get('app/TransQuot/getPortISO').success(function(datas) {
			$scope.portpolIsoList = datas;
			//POL ISO list
			$timeout(function() { // You might need this timeout to be sure
				// its run after DOM render.
				$("#poliso_id").multiselect({
					maxHeight: 200,
					includeSelectAllOption: true,
					selectAllText: 'Select All',
					enableFiltering: true,
					enableCaseInsensitiveFiltering: true,
					filterPlaceholder: 'Search',
					onChange: function(element, checked) {
						console.log(element);
						var ct = "";
						if ($scope.portpolIsoList.length > 0) {
							$scope.freightReport.poliso = '';
							angular.forEach($scope.freightReport.lpoliso, function(item, key) {
								if (ct == "") {
									ct = "'" + item.id + "'";
								} else {
									ct += ",'" + item.id + "'";
								}
								$scope.freightReport.poliso = ct;
							});
						}

						else {
							$scope.portpolIsoList = [];
							$scope.portpolIsoList = 'Select';
						}
					}
				});
				$("#poliso_id").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
			}, 2, false);

		}).error(function(data) {

		});

		$http.get('app/commonUtility/getPortISoCodeList').success(function(datas) {
			$scope.portpodIsoList = datas;

			// PODISO list
			$timeout(function() { // You might need this timeout to be sure
				// its run after DOM render.
				$("#podiso_id").multiselect({
					maxHeight: 200,
					includeSelectAllOption: true,
					selectAllText: 'Select All',
					enableFiltering: true,
					enableCaseInsensitiveFiltering: true,
					filterPlaceholder: 'Search',
					onChange: function(element, checked) {
						console.log(element);
						var ct = "";
						if ($scope.portpodIsoList.length > 0) {
							$scope.freightReport.podiso = '';
							angular.forEach($scope.freightReport.lpodiso, function(item, key) {
								if (ct == "") {
									ct = "'" + item.id + "'";
								} else {
									ct += ",'" + item.id + "'";
								}
								$scope.freightReport.podiso = ct;
							});
						}

						else {
							$scope.portpodIsoList = [];
							$scope.portpodIsoList = 'Select';
						}
					}
				});
				$("#podiso_id").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
			}, 2, false);

		}).error(function(data) {

		});

		$http.get('app/TransQuot/getPort').success(function(datas) {
			$scope.polList = datas;
			// pol list
			$timeout(function() { // You might need this timeout to be sure
				// its run after DOM render.
				$("#pol").multiselect({
					maxHeight: 200,
					includeSelectAllOption: true,
					selectAllText: 'Select All',
					enableFiltering: true,
					enableCaseInsensitiveFiltering: true,
					filterPlaceholder: 'Search',
					onChange: function(element, checked) {
						console.log(element);
						var ct = "";
						if ($scope.polList.length > 0) {
							$scope.freightReport.pol = '';
							angular.forEach($scope.freightReport.lpol, function(item, key) {
								if (ct == "") {
									ct = "'" + item.id + "'";
								} else {
									ct += ",'" + item.id + "'";
								}
								$scope.freightReport.pol = ct;
							});
						}

						else {
							$scope.polList = [];
							$scope.polList = 'Select';
						}
					}
				});
				$("#pol").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
			}, 2, false);

		}).error(function(data) {

		});


		$http.get('app/TransQuot/getPotPort').success(function(datas) {
			$scope.fpodList = datas;

			// fpod list
			$timeout(function() { // You might need this timeout to be sure
				// its run after DOM render.
				$("#fpod").multiselect({
					maxHeight: 200,
					includeSelectAllOption: true,
					selectAllText: 'Select All',
					enableFiltering: true,
					enableCaseInsensitiveFiltering: true,
					filterPlaceholder: 'Search',
					onChange: function(element, checked) {
						console.log(element);
						var ct = "";
						if ($scope.fpodList.length > 0) {
							$scope.freightReport.pod = '';
							angular.forEach($scope.freightReport.lfpod, function(item, key) {
								if (ct == "") {
									ct = "'" + item.id + "'";
								} else {
									ct += ",'" + item.id + "'";
								}
								$scope.freightReport.pod = ct;
							});
						}

						else {
							$scope.fpodList = [];
							$scope.fpodList = 'Select';
						}
					}
				});
				$("#fpod").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
			}, 2, false);

		}).error(function(data) {

		});

		$http.get('app/commonUtility/getSector').success(function(datas) {
			$scope.sectorList = datas.commonUtilityBean;

			//Sector list
			$timeout(function() { // You might need this timeout to be sure
				// its run after DOM render.
				$("#sectorid").multiselect({
					maxHeight: 200,
					includeSelectAllOption: true,
					selectAllText: 'Select All',
					enableFiltering: true,
					enableCaseInsensitiveFiltering: true,
					filterPlaceholder: 'Search',
					onChange: function(element, checked) {
						console.log(element);
						var ct = "";
						if ($scope.sectorList.length > 0) {
							$scope.freightReport.sector = '';
							angular.forEach($scope.freightReport.lsector, function(item, key) {
								if (ct == "") {
									ct = "'" + item.id + "'";
								} else {
									ct += ",'" + item.id + "'";
								}
								$scope.freightReport.sector = ct;
							});
						}

						else {
							$scope.sectorList = [];
							$scope.sectorList = 'Select';
						}
					}
				});
				$("#sectorid").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
			}, 2, false);

		}).error(function(data) {

		});

	}
	$scope.getDropdownvalue();

	$scope.doMloShortName = function(mloName) {
		$scope.qtyrate.mlo = mloName;
	};

	$scope.doMloName = function(mloName) {
		$scope.qtyrate.mloshtname = mloName;

	};

	$scope.onSelectmlo = function($item, $model, $label) {
		$scope.qtyrate.mlo = $item.mloName;
	};

	$scope.onSelectmloName = function($item, $model, $label) {
		$scope.qtyrate.mloshtname = $item.mloName;

	};


	$scope.$watch('freightReport.poliso', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			$http.get('app/commonUtility/getPortByISO?portIso=' + newValue).success(function(datas) {

				$scope.port = datas.selectList;
				$scope.rowCollection = [];
			}).error(function(data) {

			});
		} else {
			$http.get('app/TransQuot/getPort').success(function(datas) {
				$scope.port = datas;
			}).error(function(data) {

			});

		}
	});

	$scope.$watch('freightReport.podiso', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			$http.get('app/commonUtility/getPortByISO?portIso=' + newValue).success(function(datas) {

				$scope.portFpod = datas.selectList;
				$scope.rowCollection = [];
			}).error(function(data) {

			});
		} else {
			$http.get('app/TransQuot/getPort').success(function(datas) {
				$scope.portFpod = datas;
			}).error(function(data) {

			});

		}
	});

	$scope.cleardata = function(id) {
		$timeout(function() {
			$("#" + id).multiselect('deselectAll', false);
			$("#" + id).multiselect('updateButtonText');
			$("#" + id).multiselect('rebuild');

		}, 2, false);
	}

	$scope.checkundefined = function(value) {
		var invalid = false;
		if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
			invalid = true;
		}
		return invalid;

	}

	$scope.exportData = function() {
		//if (($scope.freightReport.validFrom != "" && $scope.freightReport.validFrom != undefined)) {
			
			$scope.freightReport.validFrom = $('#validFrom').val();
			$scope.freightReport.validTo = $('#validTo').val();
			$scope.freightReport.method = 'ongoing';

			var d = new Date();
			var n = d.getMinutes();
			var hr = d.getHours();
			var s = d.getSeconds();
			var mon = Number(d.getMonth()) + 1;
			var day = d.getDate();
			var yr = d.getFullYear();
			var ms = d.getMilliseconds();

			$scope.freightReport.filename = "Quotation_vs_General_RR_Report_" + day + "_" + mon + "_" + yr + "_" + hr + "" + n + "" + s + ".xlsx";
			$scope.filename = "Quotation_vs_General_RR_Report_" + day + "_" + mon + "_" + yr + "_" + hr + "" + n + "" + s + ".xlsx";

			$http.post('app/quotvsgentariff/viewExcelReport', $scope.freightReport).success(function(data) {
				$('#exportXl').remove();
				$('.excel').append('<div id="exportXl"></div>');
				var file = '<a id="tbExport" stype="display:none" href="filePath/' + $scope.filename + '" download="' + $scope.filename + '"></a>'
				$('#exportXl').append(file);
				$("#tbExport").bind('click', function() {
					//  alert('clicked');
				});
				$('#tbExport').simulateClick('click');
			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});
//		} else {
//			logger.logError("Please select atleast the customer or the Valid From date for fetching the Report..!");
//		}
	};
	
	$scope.exportDataOneOff = function() {
		//if (($scope.freightReport.validFrom != "" && $scope.freightReport.validFrom != undefined)) {
			
			$scope.freightReport.validFrom = $('#validFrom').val();
			$scope.freightReport.validTo = $('#validTo').val();
			$scope.freightReport.method = 'oneoff';

			var d = new Date();
			var n = d.getMinutes();
			var hr = d.getHours();
			var s = d.getSeconds();
			var mon = Number(d.getMonth()) + 1;
			var day = d.getDate();
			var yr = d.getFullYear();
			var ms = d.getMilliseconds();

			$scope.freightReport.filename = "Quotation_vs_General_RR_Report_" + day + "_" + mon + "_" + yr + "_" + hr + "" + n + "" + s + "_oneoff.xlsx";
			$scope.filename = "Quotation_vs_General_RR_Report_" + day + "_" + mon + "_" + yr + "_" + hr + "" + n + "" + s + "_oneoff.xlsx";

			$http.post('app/quotvsgentariff/viewExcelReport', $scope.freightReport).success(function(data) {
				$('#exportXlone').remove();
				$('.excel').append('<div id="exportXlone"></div>');
				var file = '<a id="tbExportone" stype="display:none" href="filePath/' + $scope.filename + '" download="' + $scope.filename + '"></a>'
				$('#exportXlone').append(file);
				$("#tbExportone").bind('click', function() {
					//  alert('clicked');
				});
				$('#tbExportone').simulateClick('click');
			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});
//		} else {
//			logger.logError("Please select atleast the customer or the Valid From date for fetching the Report..!");
//		}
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


});