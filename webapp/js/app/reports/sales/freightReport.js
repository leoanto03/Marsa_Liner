'use strict';
app.controller('freightreportCtrl', function($scope,$state, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, $timeout) {
	$('#validFromDate').datetimepicker({
		format: 'DD/MM/YYYY',
		pickTime: false
	})
	$('#validToDate').datetimepicker({
		format: 'DD/MM/YYYY',
		pickTime: false
	})
	$scope.vesselList = [];
	$scope.voyageList = [];
	$scope.lVoyageListNew = [];
	$scope.freightReport = {
		mloshtname: '',
		validFrom: '',
		pod: '',
		pol: '',
		validTo: '',
		sector: '',
		quotationtype: '',
		quotationNo: '',
		contType: '',
		vessel: '',
		voyage: '',
		vesselli: [],
		voyageli: [],
		sectorli: [],
		invQuotes: true,
		mlo: ''
	};

	$scope.containerList = [];
	$scope.quotationTypeList = [];
	$scope.messageHeaderList = [];
	$scope.port = [];
	$scope.mlomaster = [];

	$scope.getQuotationType = function() {
		var data = {};
		data["id"] = "TENDER";
		data["text"] = "Tender";
		$scope.quotationTypeList.push(data);
		data = {};
		data["id"] = "CONTRACT";
		data["text"] = "Contract";
		$scope.quotationTypeList.push(data);
		data = {};
		data["id"] = "ONGOING";
		data["text"] = "OnGoing";
		$scope.quotationTypeList.push(data);
		data = {};
		data["id"] = "ONEOFF";
		data["text"] = "OneOff";
		$scope.quotationTypeList.push(data);
		data = {};
		data["id"] = "DEADFREIGHT";
		data["text"] = "DeadFreight";
	}
	$scope.getQuotationType();

	$scope.getContainerTypeList = function() {

		var data = {};
		data["id"] = "D20";
		data["text"] = "D20";
		$scope.containerList.push(data);
		data = {};
		data["id"] = "D40";
		data["text"] = "D40";
		$scope.containerList.push(data);
		data = {};
		data["id"] = "M20";
		data["text"] = "M20";
		$scope.containerList.push(data);
		data = {};
		data["id"] = "M40";
		data["text"] = "M40";
		$scope.containerList.push(data);
		data = {};
		data["id"] = "R20";
		data["text"] = "R20";
		$scope.containerList.push(data);
		data = {};
		data["id"] = "R40";
		data["text"] = "R40";
		$scope.containerList.push(data);

	}
	$scope.getDropdownvalue = function() {
		$http.get('app/freightReport/reportDesign').success(function(datas) {
			$scope.messageHeaderList = datas.headerList;

		}).error(function(data) {

		});

		var formCode = $('#form_code_id').val();
		$http.post('portCosting/vessel', formCode).success(function(data) {
			$scope.vesselList = data.vesselList;
			$timeout(function() {

				$("#ves_id").multiselect('destroy').multiselect({
					maxHeight: 200,
					includeSelectAllOption: true,
					selectAllText: 'Select All',
					enableFiltering: true,
					enableCaseInsensitiveFiltering: true,
					filterPlaceholder: 'Search',
					onChange: function(element, checked) {
						console.log(element);
						var ct = "";
						if ($scope.vesselList.length > 0) {
							$scope.freightReport.vessel = '';
							angular.forEach($scope.freightReport.vesselli, function(item, key) {
								if (ct == "") {
									ct = "'" + item.id + "'";
								} else {
									ct += ",'" + item.id + "'";
								}
								$scope.freightReport.vessel = ct;
							});
							$scope.vesselPerfChartData();
						} else {
							$scope.vesselList = [];
							$scope.vesselList = 'Select';
						}
					}
				});
				$("#ves_id").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
			}, 10, false);
		});

		$http.get('app/Quotation/getMloMaster').success(function(datas) {
			$scope.mlomaster = datas.lQuotationBean;
		}).error(function(data) {

		});

		$http.get('app/TransQuot/getPort').success(function(datas) {
			$scope.port = datas;
		}).error(function(data) {

		});
		$scope.getContainerTypeList();
	}

	$scope.vesselPerfChartData = function() {
		var url = 'app/freightReport/voyageListMultiselect?vesselCode=' + $scope.freightReport.vessel;
		$http.get(url).success(function(datas) {
			console.log(datas);
			$('.LoadingIndicator').show();

			$scope.voyageList = datas.chartBean.chartLabel;
			$scope.lVoyageListNew = [];
			angular.forEach($scope.voyageList, function(item, key) {
				var templist = {
					id: item,
					text: item
				}
				$scope.lVoyageListNew.push(templist);

			});

			$timeout(function() {
				$("#voy_id").multiselect('destroy').multiselect({
					maxHeight: 200,
					includeSelectAllOption: true,
					selectAllText: 'Select All',
					enableFiltering: true,
					enableCaseInsensitiveFiltering: true,
					filterPlaceholder: 'Search',
					onChange: function(element, checked) {
						console.log(element);
						var ct = "";
						if ($scope.lVoyageListNew.length > 0) {
							$scope.freightReport.voyage = '';
							angular.forEach($scope.freightReport.voyageli, function(item, key) {
								if (ct == "") {
									ct = "'" + item.id + "'";
								} else {
									ct += ",'" + item.id + "'";
								}
								$scope.freightReport.voyage = ct;
							});
						}

						else {
							$scope.lVoyageListNew = [];
							$scope.lVoyageListNew = 'Select';
						}
					}
				});
				$("#voy_id").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
			}, 15, false);


			$('.LoadingIndicator').hide();


		}).error(function(datas) {
			logger.logError("Error");
		});

	};
	$scope.vesselPerfChartData();

	$scope.getVesselList = function() {

		var url = 'app/commonUtility/getSector';
		$http.get(url).success(function(datas) {

			$scope.lsectorList = datas.lCommonUtilityBean;


			if ($scope.freightReport.sectorli.length === 0) {
				$scope.freightReport.sectorli = [$scope.lsectorList[0]];
			}

			$timeout(function() {
				$("#sec_id").multiselect('destroy').multiselect({
					maxHeight: 200,
					includeSelectAllOption: true,
					selectAllText: 'Select All',
					enableFiltering: true,
					enableCaseInsensitiveFiltering: true,
					filterPlaceholder: 'Search',
					onChange: function(element, checked) {
						console.log(element);
						var ct = "";
						if ($scope.lsectorList.length > 0) {
							$scope.freightReport.sectorId = '';
							angular.forEach($scope.freightReport.sectorli, function(item, key) {
								if (ct == "") {
									ct = "'" + item.id + "'";
								} else {
									ct += ",'" + item.id + "'";
								}
								$scope.freightReport.sectorId = ct;
							});
							$scope.servicePerfChartData();
						} else {
							$scope.lsectorList = [];
							$scope.lsectorList = 'Select';
						}
					}
				});
				$("#sec_id").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');

				if ($scope.freightReport.sectorId == '') {
					$scope.freightReport.sectorId = "'" + $scope.freightReport.sectorli[0].id + "'";
					$scope.servicePerfChartData();
				}

			}, 1, false);
		}).error(function(datas) {
			logger.logError("Error");
		});
	};
	$scope.getVesselList();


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

	$scope.exportData = function(qtyrate) {

		$('.LoadingIndicator').show();

		$scope.freightReport.validFrom = $('#validFrom').val();
		$scope.freightReport.validTo = $('#validTo').val();

		if ($scope.freightReport.mloshtname != "" && $scope.freightReport.mloshtname != undefined) {
			var temp = $scope.mlomaster.filter(item => item.id === $scope.freightReport.mloshtname);
			$scope.freightReport.mlo = temp[0].mlo;
		}
		
		
		var splitvessel = $scope.freightReport.vessel.replaceAll("'", "").split(",");
		var newvessel = '';
		angular.forEach(splitvessel, function(row, ind) {
			if (newvessel == '') {
				newvessel = "'" + row + "%";
			} else {
				newvessel = newvessel + "|" + row + "%";
			}
		});
		if (newvessel != '') {
			newvessel = newvessel + "'";
		}

		$scope.freightReport.vessel = newvessel;
		
		if($scope.freightReport.sectorli.length > 0){

		angular.forEach($scope.freightReport.sectorli, function(row, ind) {
			if ($scope.freightReport.sector == '') {
				$scope.freightReport.sector = "'" + row + "'";
			} else {
				$scope.freightReport.sector = $scope.freightReport.sector + ",'" + row + "'";
			}
		});
		
		} else {
			$scope.freightReport.sector = '';
		}

		//	 if(($scope.freightReport.mloshtname != "" && $scope.freightReport.mloshtname != undefined) || ($scope.freightReport.voyage != "" && $scope.freightReport.voyage != undefined) || ($scope.freightReport.pod != "" && $scope.freightReport.pod != undefined) ||
		//        ($scope.freightReport.pol != "" && $scope.freightReport.pol != undefined) || ($scope.freightReport.vessel != "" && $scope.freightReport.vessel != undefined) ||
		//        ($scope.freightReport.validTo != "" && $scope.freightReport.validTo != undefined) || ($scope.freightReport.validFrom != "" && $scope.freightReport.validFrom != undefined)){

		$http.post('app/freightReport/viewExcel', $scope.freightReport).success(function(data) {
			$("#tbPdfExport").bind('click', function() {
			});
			$('#tbPdfExport').simulateClick('click');

			$('.LoadingIndicator').hide();
		}).error(function(data) {
			logger.logError("Error Please Try Again");
			$('.LoadingIndicator').hide();
		});

		//        }else{
		//			logger.logError("Please select at least one field for Export!..");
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

	$scope.reset = function() {
		$state.reload();
	}
	$scope.search = function(qtyrate) {

		$('.LoadingIndicator').show();

		$scope.freightReport.validFrom = $('#validFrom').val();
		$scope.freightReport.validTo = $('#validTo').val();
		
		var splitvessel = $scope.freightReport.vessel.replaceAll("'", "").split(",");
		var newvessel = '';
		angular.forEach(splitvessel, function(row, ind) {
			if (newvessel == '') {
				newvessel = "'" + row + "%";
			} else {
				newvessel = newvessel + "|" + row + "%";
			}
		});
		if (newvessel != '') {
			newvessel = newvessel + "'";
		}

		$scope.freightReport.vessel = newvessel;

		angular.forEach($scope.freightReport.sectorli, function(row, ind) {
			if ($scope.freightReport.sector == '') {
				$scope.freightReport.sector = "'" + row + "'";
			} else {
				$scope.freightReport.sector = $scope.freightReport.sector + ",'" + row + "'";
			}
		});

		//     if(($scope.freightReport.mloshtname != "" && $scope.freightReport.mloshtname != undefined) || ($scope.freightReport.voyage != "" && $scope.freightReport.voyage != undefined) || ($scope.freightReport.pod != "" && $scope.freightReport.pod != undefined) ||
		//        ($scope.freightReport.pol != "" && $scope.freightReport.pol != undefined) || ($scope.freightReport.vessel != "" && $scope.freightReport.vessel != undefined) ||
		//        ($scope.freightReport.validTo != "" && $scope.freightReport.validTo != undefined) || ($scope.freightReport.validFrom != "" && $scope.freightReport.validFrom != undefined)){
		$scope.rowCollection = [];

		$http.post('app/freightReport/list', $scope.freightReport).success(function(data) {
			if (data.success == true) {
				$scope.pushTranslationListUtil(data);
			} else {
				$scope.showEmptyLabel = true;
				logger.logError("Error Please Try Again");
				$('.LoadingIndicator').hide();
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
			$('.LoadingIndicator').hide();
		});
		//        }else{
		//			logger.logError("Please select at least one field for Search!..");
		//		}
	}

	$scope.pushTranslationListUtil = function(data) {
		if (utilsService.isUndefinedOrNull(data.lFreightReportBean)) {
			$scope.showEmptyLabel = true;
		} else {
			$scope.rowCollection = $scope.rowCollection.concat(data.lFreightReportBean);
		}

		$('.LoadingIndicator').hide();

	};

	$scope.selectedVisibility = [];
	$scope.getSelectedColumn = function(index) {

		var value = $scope.messageHeaderList.indexOf(index);
		var indexExsists = $scope.selectedVisibility.indexOf(index);
		if (indexExsists == -1) {
			$scope.selectedVisibility.push(value);
		}

	};


	$scope.onDropComplete = function(index, obj, evt) {
		var otherIndex = $scope.messageHeaderList.indexOf(obj);

		if (index != undefined) {
			$scope.messageHeaderList.splice(otherIndex, 1);
			$scope.messageHeaderList.splice(index, 0, obj);
		}

		else if (index = "undefined") {
			$scope.messageHeaderList.splice(otherIndex, 1);
			$scope.messageHeaderList.splice($scope.messageHeaderList.length, 0, obj);
		}


	};

	$scope.visiablefun = function(title) {
		var data = $filter('filter')($scope.messageHeaderList, {
			title: "" + title
		});
		var sdsds = false;
		var index = $scope.messageHeaderList.indexOf(data[0]);
		if ($scope.messageHeaderList[index] != undefined)
			sdsds = $scope.messageHeaderList[index]['visible'];

		return sdsds;
	}
});