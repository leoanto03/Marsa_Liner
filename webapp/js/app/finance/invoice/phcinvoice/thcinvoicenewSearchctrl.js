'use strict';
app.factory('INVOICEGENERATE', function($http, $q, logger) {
	var INVOICEGENERATE = new Object();
	INVOICEGENERATE.getSectorList = function(i) {
		var sectorData = $q.defer();
		var sectorList;
		$http.post('invoiceGenerate/listService').success(function(data) {
			sectorList = data.lInvoiceGenarateService;
			sectorData.resolve(sectorList);

		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
		return sectorData.promise
	}

	INVOICEGENERATE.getVesselList = function(j) {
		var vesselData = $q.defer();
		var vesselList;
		$http.post('invoiceGenerate/listVessel').success(function(data) {
			vesselList = data.lInvoiceGenarateVessel;
			vesselData.resolve(vesselList);

		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
		return vesselData.promise
	}

	INVOICEGENERATE.getVoyageDefaultList = function(k) {
		var voyageData = $q.defer();
		var voyageList;
		$http.post('invoiceGenerate/listDefaultVoyage').success(function(data) {
			voyageList = data.lInvoiceGenarateDefaultVoyage;
			voyageData.resolve(voyageList);

		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
		return voyageData.promise

	}
	INVOICEGENERATE.getVoyageList = function(thcGenerateData) {
		var voyageData = $q.defer();
		var voyageList;
		$http.get('app/commonUtility/voyageList?vesselCode=' + thcGenerateData.vesselCode).success(function(data) {
			voyageList = data;
			voyageData.resolve(voyageList);

		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
		return voyageData.promise
	}

	INVOICEGENERATE.getpolList = function(thcGenerateData) {
		var polData = $q.defer();
		var polList;
		$http.post('invoiceGenerate/listPolPod?voyageId=' + thcGenerateData.voyage).success(function(data) {
			polList = data.lInvoiceGenaratePol;
			polData.resolve(polList);

		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
		return polData.promise
	}

	INVOICEGENERATE.getpodList = function(thcGenerateData) {
		var podData = $q.defer();
		var podList;
		$http.post('invoiceGenerate/listPolPod?voyageId=' + thcGenerateData.voyage).success(function(data) {
			podList = data.lInvoiceGenaratePod;
			podData.resolve(podList);

		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
		return podData.promise
	}

	INVOICEGENERATE.getslotList = function(thcGenerateData) {
		var slotData = $q.defer();
		var slotList;
		$http.post('invoiceGenerate/listPolPod?voyageId=' + thcGenerateData.voyage).success(function(data) {
			slotList = data.lInvoiceGenarateSlot;
			console.log("DI");
			console.log(data.lInvoiceGenarateSlot);
			slotData.resolve(slotList);

		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
		return slotData.promise
	}

	INVOICEGENERATE.getcustomerList = function(thcGenerateData) {
		var customerData = $q.defer();
		var customerList;
		$http.post('invoiceGenerate/listPolPod?voyageId=' + thcGenerateData.voyage).success(function(data) {
			console.log("LI");
			console.log(data.lInvoiceGenarateCustomer);
			customerList = data.lInvoiceGenarateCustomer;
			customerData.resolve(customerList);

		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
		return customerData.promise
	}

	return INVOICEGENERATE;
});

app.controller('thcInvoiceSearchCtrl', function($scope, $rootScope,$filter, $timeout,$http, $location, logger, utilsService, $state, $window, sharedProperties, INVOICEGENERATE,ngDialog,$controller,$stateParams) {
                                                   
	$scope.thcGenerateData = {
		sectorCode: '',
		sectorName: '',
		vesselCode: '',
		vesselName: '',
		voyage: '',
		pol: '',
		pod: '',
		slot: '',
		customer: '',
	};

	$scope.sectorList = [];
	$scope.vesselList = [];
	$scope.voyageList = [];
	$scope.polList = [];
	$scope.podList = [];
	$scope.slotList = [];
	$scope.customerList = [];
	$scope.activity;
	$scope.company;
	$scope.service;

	$scope.tempList = INVOICEGENERATE.getSectorList();

	$scope.tempList.then(function(data) {
		$scope.sectorList = data;
	});

	$scope.tempList1 = INVOICEGENERATE.getVesselList();

	$scope.tempList1.then(function(data) {
		$scope.vesselList = data;
	});

	$scope.tempList2 = INVOICEGENERATE.getVoyageDefaultList();

	$scope.tempList2.then(function(data) {
		$scope.voyageList = data;
	});

	$scope.$watch('thcGenerateData.vesselCode', function(newValue, oldValue) {

		$scope.thcGenerateData.voyage = ''
		$scope.thcGenerateData.pol = ''
		$scope.thcGenerateData.pod = ''
		$scope.thcGenerateData.slot = ''
		$scope.thcGenerateData.customer = ''

		$scope.voyageList = [];
		$scope.polList = [];
		$scope.podList = [];
		$scope.slotList = [];
		$scope.customerList = [];

		if (newValue != '') {
			$scope.getVoyageList();
		}
	});

	$scope.getVoyageList = function() {
		$scope.tempList = INVOICEGENERATE.getVoyageList($scope.thcGenerateData);
		$scope.tempList.then(function(data) {
			$scope.voyageList = data;
		});

	};

	$scope.$watch('thcGenerateData.voyage', function(newValue, oldValue) {

		$scope.thcGenerateData.pol = ''
		$scope.thcGenerateData.pod = ''
		$scope.thcGenerateData.slot = ''
		$scope.thcGenerateData.customer = ''

		$scope.polList = [];
		$scope.podList = [];
		$scope.slotList = [];
		$scope.customerList = [];

		if (newValue != '') {
			// $scope.getOnchangeVesselList();
			$scope.getpolList();
			$scope.getpodList();
			$scope.getslotList();
			$scope.getcustomerList();
			$scope.getActivityList($scope.thcGenerateData.voyage);

		}
	});

	$scope.getpolList = function() {
		$scope.tempList = INVOICEGENERATE.getpolList($scope.thcGenerateData);
		$scope.tempList.then(function(data) {
			$scope.polList = data;
		});

	};

	$scope.getpodList = function() {
		$scope.tempList = INVOICEGENERATE.getpodList($scope.thcGenerateData);
		$scope.tempList.then(function(data) {
			$scope.podList = data;
		});

	};

	$scope.getslotList = function() {
		$scope.tempList = INVOICEGENERATE.getslotList($scope.thcGenerateData);
		$scope.tempList.then(function(data) {
			$scope.slotList = data;
		});

	};

	$scope.getcustomerList = function() {
		$scope.tempList = INVOICEGENERATE.getcustomerList($scope.thcGenerateData);
		$scope.tempList.then(function(data) {
			console.log(data);
			$scope.customerList = data;
		});

	};

	// //////////////view function//////////////////////////////
	$scope.view = function(data) {

		if ($scope.thcGenerateData.vesselCode == '') {
			logger.logError("Please select a Vessel!");
		} else if ($scope.thcGenerateData.voyage == '') {
			logger.logError("Please select a voyage!");
		} else {
			$http.post('app/jakartaTHC/loadlist', $scope.thcGenerateData).success(function(data) {
				if (data.success == true && !utilsService.isUndefinedOrNull(data.loadlist)) {
					$scope.rowCollection = data.loadlist;

					/*angular.forEach($scope.rowCollection, function(row, index) {
						if (row.status == 'Approved') {
							$scope.tempFlag = true;
						} else {
							$scope.tempFlag = false;
						}
					})*/

				} else {
					logger.logError("No Records Found");
				}
			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});
		}

	}


	// ///////////Reset function////////////////

	$scope.reset = function() {
		$state.reload();
	}

	$scope.getActivityList = function(data) {

		var url1 = 'invoiceGenerate/activityList?voyageId=' + data;

		$http.post(url1).success(function(data) {
			console.log(data);
			$scope.activity = data.activity;
			$scope.company = data.companyName;
			$scope.service = data.service;
		}).error(function(data) {

			logger.logError("Please Try Again");
		});

	};

	$scope.popUpData = {
		voyage: '',
		customer:'',
		payer:'',
		customerName: '',
		payerName: '',
		pol: '',
		pod: '',
		blno: '',
		jakId: '',
		sailingDt: '',
		remarks: ''
	}

	$scope.generateTHC = function(viewBean) {

		$scope.popUpData = angular.copy(viewBean);

		ngDialog.open({
			scope: $scope,
			template: 'views/finance/invoice/phcinvoice/thcInvoiceNewPopUp',
			controller: $controller('generateTHC', {
				$stateParams: $stateParams,
				$scope: $scope,
				$rootScope: $rootScope,
				$filter: $filter,
				$timeout: $timeout,
				$http: $http,
				$location: $location,
				logger: logger,
				utilsService: utilsService,
				$state: $state,
				$window: $window,
				sharedProperties: sharedProperties
			}),
			showClose: false,
			closeByDocument: false,
			closeByEscape: false,
			preCloseCallback: $scope.getTranslationListUtil
		});

		/*$http.post('app/jakartaTHC/generateTHC', viewBean).success(function(data) {
				if (data.success == true) {
					logger.logSuccess("THC Invoice Generated - "+ data.thcId);
					
				} else {
					logger.logError("No Records Found");
				}
			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});*/


	}

});

app.controller('generateTHC', function($scope, $stateParams, $rootScope, $filter, $timeout, $http, $location, logger, utilsService, $state, $window, sharedProperties, ngDialog) {

	$scope.phcinvoiceObj = {
		PHCInvoiceCode: '',
		accountName: '',
		vessel: '',
		voyage: '',
		pol: '',
		pod: '',
		pot: '',
		blNo: '',
		flag: '',
		customerCode: '',
		customer: '',
		invoiceNo: '',
		invoiceDate: '',
		currencyCode: 'SGD',
		feeType: '',
		exchangeRate: '',
		feeRate: '0',
		noOfBill: '0',
		totalBCFee: '0',
		totalTCFee: '0',
		companyCode: '',
		company: '',
		slotStatus: 'N',
		totalTCAmount: '',
		credittables: []
	};

	$scope.viewPhcPendingList = function() {

		var viewData = $scope.popUpData;
		$http.post('app/jakartaTHC/getJakartaTHCDetails', viewData).success(function(datas) {

			$scope.rowObject = datas.phcInvoice;
			$scope.phcinvoiceObj.customerCode = $scope.rowObject.mlo;
			$scope.phcinvoiceObj.customer = $scope.rowObject.customerName;
			$scope.phcinvoiceObj.pol = $scope.rowObject.pol;
			$scope.phcinvoiceObj.pod = $scope.rowObject.pod;
			$scope.phcinvoiceObj.pot = $scope.rowObject.pot === "-" ? $scope.rowObject.fpod : $scope.rowObject.pot;
			$scope.phcinvoiceObj.vessel = $scope.rowObject.vessel;
			$scope.phcinvoiceObj.voyage = $scope.rowObject.voyage;
			$scope.phcinvoiceObj.blNo = $scope.rowObject.blNo;
			$scope.phcinvoiceObj.companyCode = $scope.rowObject.companyCode;
			$scope.phcinvoiceObj.company = $scope.rowObject.company;
			$scope.phcinvoiceObj.exchangeRate = $scope.rowObject.exchangeRate;
			$scope.phcinvoiceObj.credittables = $scope.rowObject.credittables;
			$scope.phcinvoiceObj.shipment = $scope.rowObject.shipment;
			$scope.phcinvoiceObj.quotationNo = $scope.popUpData.jakId;
			$scope.phcinvoiceObj.accountName = $scope.popUpData.payer;
			$scope.phcinvoiceObj.acctName = $scope.popUpData.payerName;
			$scope.load1 = true;

			$http.post('app/PHCInvoice/checkSlotStatus', $scope.phcinvoiceObj.blNo).success(function(data) {
				$scope.phcinvoiceObj.slotStatus = data.status;
				$scope.load1 = false;
			});

			$scope.totalAmountCalculation();

			if (datas.message != null && datas.message != undefined && datas.message != '') {
				logger.logError(datas.message);
			}

		}).error(function(data) {
		});
	}

	$scope.viewPhcPendingList();

	$('#invoiceDate').datetimepicker({
		format: 'DD/MM/YYYY',
		pickTime: false
	});
	var today = new Date();
	var dd = today.getDate();
	var mm = today.getMonth() + 1;

	var yyyy = today.getFullYear();
	if (dd < 10) {
		dd = '0' + dd;
	}
	if (mm < 10) {
		mm = '0' + mm;
	}
	var today = dd + '/' + mm + '/' + yyyy;
	$('#invoiceDate').val(today);
	$scope.phcinvoiceObj.invoiceDate = today;

	$scope.tcamountCalculation = function(bcamount, index, row) {
		row.bcamount = parseFloat(bcamount);
		if ($scope.phcinvoiceObj.exchangeRate != 0 && $scope.phcinvoiceObj.exchangeRate != "") {
			var tcAmt = (parseFloat(bcamount) * $scope.phcinvoiceObj.exchangeRate).toFixed(2);
			row.tcamount = tcAmt;
			$scope.totalAmountCalculation();
		} else {
			$scope.phcinvoiceObj.exchangeRate = 1.0;
			var tcAmt = (parseFloat(bcamount) * $scope.phcinvoiceObj.exchangeRate).toFixed(2);
			row.tcamount = tcAmt;
			$scope.totalAmountCalculation();
		}

	}


	$scope.rateCalculation = function(qty, index, row) {
		var tcamount = qty * row.conRate;
		row.tcamount = parseFloat(tcamount);
		if ($scope.phcinvoiceObj.exchangeRate != 0 && $scope.phcinvoiceObj.exchangeRate != "") {
			var bcAmt = (parseFloat(tcamount) / $scope.phcinvoiceObj.exchangeRate).toFixed(2);
			row.bcamount = bcAmt;
			$scope.totalAmountCalculation();
		} else {
			if ($scope.phcinvoiceObj.exchangeRate != "" && $scope.phcinvoiceObj.exchangeRate != null) {
				var bcAmt = (parseFloat(tcamount) / $scope.phcinvoiceObj.exchangeRate).toFixed(2);
				row.bcamount = bcAmt;
				$scope.totalAmountCalculation();
			} else {
				row.bcamount = 0;
			}
		}

	}

	$scope.exchageratePHChdr = function(exchangeRate) {
		if (exchangeRate > 0) {
			
			angular.forEach($scope.phcinvoiceObj.credittables, function(phcRow, giIndex) {
				if (isNaN(parseFloat(phcRow.tcamount, 10))) {
					if (isNaN(parseFloat(phcRow.bcamount, 10))) {
						var bcAmt = (parseFloat(phcRow.tcamount) / exchangeRate);
						var tcAmt = (parseFloat(phcRow.bcamount) * exchangeRate);
						phcRow.tcamount = isNaN(tcAmt) ? 0 : tcAmt.toFixed(2);
						phcRow.bcamount = isNaN(bcAmt) ? 0 : bcAmt.toFixed(2);
					} else {
						var tcAmt = (parseFloat(phcRow.bcamount) * exchangeRate);
						phcRow.tcamount = isNaN(tcAmt) ? 0 : tcAmt.toFixed(2);
					}
				} else {
					var bcAmt = (parseFloat(phcRow.tcamount) / exchangeRate);
					phcRow.bcamount = isNaN(bcAmt) ? 0 : bcAmt.toFixed(2);
				}
			});
			angular.forEach($scope.phcinvoiceObj.doorOpenTable, function(item, key) {
				if (isNaN(parseFloat(item.tcamount, 10))) {
					if (isNaN(parseFloat(item.bcamount, 10))) {
						var bcAmt = (parseFloat(item.tcamount) / exchangeRate);
						var tcAmt = (parseFloat(item.bcamount) * exchangeRate);
						item.tcamount = isNaN(tcAmt) ? 0 : tcAmt.toFixed(2);
						item.bcamount = isNaN(bcAmt) ? 0 : bcAmt.toFixed(2);
					} else {
						var tcAmt = (parseFloat(item.bcamount) * exchangeRate);
						item.tcamount = isNaN(tcAmt) ? 0 : tcAmt.toFixed(2);
					}
				} else {
					var bcAmt = (parseFloat(item.tcamount) / exchangeRate);
					item.bcamount = isNaN(bcAmt) ? 0 : bcAmt.toFixed(2);
				}

			});

		} else {
			logger.logError("Please Check Exchange Rate!")
		}
		$scope.totalAmountCalculation();
	}

	$scope.bcamountCalculation = function(tcamount, index, row) {

		row.tcamount = parseFloat(tcamount);
		if ($scope.phcinvoiceObj.exchangeRate != 0 && $scope.phcinvoiceObj.exchangeRate != "") {
			var bcAmt = (parseFloat(tcamount) / $scope.phcinvoiceObj.exchangeRate).toFixed(2);
			row.bcamount = bcAmt;
			$scope.totalAmountCalculation();
		} else {
			$scope.phcinvoiceObj.exchangeRate = 1.0;
			var bcAmt = (parseFloat(tcamount) / $scope.phcinvoiceObj.exchangeRate).toFixed(2);
			row.bcamount = bcAmt;
			$scope.totalAmountCalculation();
		}

	}

	$scope.save = function() {

		if ($scope.phcinvoiceObj.slotStatus == 'N') {
			logger.logError("Fls Slot Variance for this BL no!");
		} else {
			
			if($scope.phcinvoiceObj.totalBCAmount > 0){

			var myURL = 'app/jakartaTHC/saveTHC';
			var PHCInvoiceNewBean = $scope.phcinvoiceObj;
			$http({
				url: myURL,
				data: PHCInvoiceNewBean,
				method: 'post',
				dataType: 'json',
				headers: {
					'Accept': 'application/json',
					'Content-Type': 'application/json'
				}
			}).success(function(result) {
				if (result.success) {
					logger.logSuccess("Saved successfully!");
					if (result.message != null && result.message != undefined && result.message != '') {
						logger.logSuccess(result.message);
					}
					ngDialog.close();
					$state.reload();
					var phcInvoiceNo = result.lPHCInvoiceBean[0].phcinvoiceCode;
					$timeout(function() {
						$scope.printPHCInvoice(phcInvoiceNo, 'both', 0);
					}, 1000);

				} else {
					logger.logError("Invoice not saved. Please check whether the payer has been invoiced already against this BL no!");
				}
			}).error(function(result) {
				console.log("data" + result);
			});
			}else{
				logger.logError("Invoice Amount should not be ZERO!");
			}
		}
	};

	$scope.printPHCInvoice = function(phcInvoiceNo, selection, index) {
		var url = 'app/PHCInvoice/print?phcInvoiceNo=' + phcInvoiceNo + '&selectedPrintOption=' + selection;
		var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
		wnd.print();
	}
	/**
	 * total Amount Calculation - calculate from credit note detail table..
	 */
	$scope.totalAmountCalculation = function() {
		var crDtlRowDatas = $scope.phcinvoiceObj.credittables;
		var bcAmt = 0, tcAmt = 0;
		$scope.phcinvoiceObj.totalBCAmount = 0;
		$scope.phcinvoiceObj.totalTCAmount = 0;
		angular.forEach(crDtlRowDatas, function(item, key) {
			bcAmt += parseFloat(crDtlRowDatas[key].bcamount);
			tcAmt += parseFloat(crDtlRowDatas[key].tcamount);
			$scope.phcinvoiceObj.totalBCAmount = bcAmt;
			$scope.phcinvoiceObj.totalTCAmount = tcAmt;

		});
		angular.forEach($scope.phcinvoiceObj.doorOpenTable, function(item, key) {
			bcAmt += parseFloat($scope.phcinvoiceObj.doorOpenTable[key].bcamount);
			tcAmt += parseFloat($scope.phcinvoiceObj.doorOpenTable[key].tcamount);
			$scope.phcinvoiceObj.totalBCAmount = bcAmt;
			$scope.phcinvoiceObj.totalTCAmount = tcAmt;

		});

		$scope.phcinvoiceObj.totalBCAmount = (parseFloat($scope.phcinvoiceObj.totalBCAmount) + parseFloat($scope.phcinvoiceObj.totalBCFee)).toFixed(2);
		$scope.phcinvoiceObj.totalTCAmount = (parseFloat($scope.phcinvoiceObj.totalTCAmount) + parseFloat($scope.phcinvoiceObj.totalTCFee)).toFixed(2);
	}

	$scope.cancelTopendingList = function() {
		ngDialog.close();
	};

	$scope.tcAmountCalculation = function(selectedRow, index) {
		if (selectedRow && $scope.phcinvoiceObj.credittables[index].conRate) {
			$scope.phcinvoiceObj.totalBCAmount = parseFloat($scope.phcinvoiceObj.totalBCAmount) + parseFloat($scope.phcinvoiceObj.credittables[index].bcamount);
			$scope.phcinvoiceObj.totalTCAmount = parseFloat($scope.phcinvoiceObj.totalTCAmount) + parseFloat($scope.phcinvoiceObj.credittables[index].tcamount);

		} else if (!selectedRow && $scope.phcinvoiceObj.credittables[index].conRate > 0) {
			$scope.phcinvoiceObj.totalBCAmount = parseFloat($scope.phcinvoiceObj.totalBCAmount) - parseFloat($scope.phcinvoiceObj.credittables[index].bcamount);
			$scope.phcinvoiceObj.totalTCAmount = parseFloat($scope.phcinvoiceObj.totalTCAmount) - parseFloat($scope.phcinvoiceObj.credittables[index].tcamount);

		}
	}

	$scope.tcAmountCalculationDO = function(selectedRow, index) {
		if (selectedRow && $scope.phcinvoiceObj.doorOpenTable[index].conRate) {
			$scope.phcinvoiceObj.totalBCAmount = parseFloat($scope.phcinvoiceObj.totalBCAmount) + parseFloat($scope.phcinvoiceObj.doorOpenTable[index].bcamount);
			$scope.phcinvoiceObj.totalTCAmount = parseFloat($scope.phcinvoiceObj.totalTCAmount) + parseFloat($scope.phcinvoiceObj.doorOpenTable[index].tcamount);

		} else if (!selectedRow && $scope.phcinvoiceObj.doorOpenTable[index].conRate > 0) {
			$scope.phcinvoiceObj.totalBCAmount = parseFloat($scope.phcinvoiceObj.totalBCAmount) - parseFloat($scope.phcinvoiceObj.doorOpenTable[index].bcamount);
			$scope.phcinvoiceObj.totalTCAmount = parseFloat($scope.phcinvoiceObj.totalTCAmount) - parseFloat($scope.phcinvoiceObj.doorOpenTable[index].tcamount);

		}
	}


});