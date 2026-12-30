app.controller('disbursementAccountingSubmitCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal,
	utilsService, $filter, sharedProperties, $state, $timeout, $stateParams, validationService, toaster, $window, $controller, $injector) {
	$scope.disbursementAccount = {
		disbursemnetCode: '',
		disdisbursemnetDate: '',
		companyCode: '',
		companyName: '',
		supplierName: '',
		supplierCode: '',
		vesselName: '',
		vesselCode: '',
		month: 0,
		year: 0,
		voyageNo: '',
		disbursementMode: 'F',
		portName: '',
		portCode: '',
		portSequence: 0,
		agentName: '',
		slotAccName: '',
		slotAccCode: 'BA1000',
		partyInvoiceNo: '',
		partyInvoiceDate: '',
		purchaseNo: '',
		dueDate: '',
		currencyCode: '',
		currencyName: '',
		exchangeRate: 0.0,
		amountLocal: 0.0,
		amountUsd: 0.0,
		description: '',
		arrivalDate: '',
		sailedDate: '',
		grt: 0,
		nrt: 0,
		status: '',
		submit: '',
		createdBy: '',
		submittedBy: '',
		monthOfYear: '',
		containerList: [],
		credittables: [],
		operationtables: [],

		delDtlIds: [],
		totalLocalAmount: 0.0,
		totalUsdAmount: 0.0,
		grandTotalLocalAmount: 0.0,
		grandTotalUsdAmount: 0.0,
		outBoundLaden: 0,
		outBoundEmpty: 0,
		inBoundLaden: 0,
		inBoundEmpty: 0,
		outBoundLaden40: 0,
		outBoundEmpty40: 0,
		inBoundLaden40: 0,
		inBoundEmpty40: 0,
		indiaPort: false,
		status: '',
		files: [],
		message: '',
		postpone: false,
		postponed: false
	};
	$scope.serviceTaxPerc = 14.0;
	$scope.swachhBharatTaxPerc = 0.5;
	$scope.krishiKalyanTaxPerc = 0.5;
	$scope.iGSTPerc = 18.0;
	$scope.sGSTPerc = 9.0;
	$scope.cGSTPerc = 9.0;
	$scope.isEdit = $stateParams.isedit;
	$scope.isBoxCommision = false;
	$scope.tempDropDownObj = {};
	$scope.tempvesseldetails = {};
	$scope.tempsupplierdetails = {};
	$scope.chareList = [];
	$scope.fromCurrency = 0;
	$scope.toCurrency = 0;
	$scope.editSupplierCode = "";
	$rootScope.view = false;
	$scope.companyShortName = '';

	$rootScope.aaa = true;
	$scope.checkundefined = function(value) {
		var invalid = false;
		if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
			invalid = true;
		}
		return invalid;

	}

	$scope.type = $stateParams.type;

	// Vessel DA
	//    console.log('Prem '+$location.search().agent);
	//    $scope.disbursementAccount.supplierCode = $location.search().agent;
	//    $scope.disbursementAccount.companyCode = $location.search().companyCode;
	//    $scope.disbursementAccount.vesselCode = $location.search().vesselCode;
	//    $scope.disbursementAccount.voyageNo = $location.search().voyageNo;
	//    $scope.disbursementAccount.month = $location.search().month;
	//    $scope.disbursementAccount.year = $location.search().year;
	//    $scope.disbursementAccount.portCode = $location.search().port;
	$scope.agentListNew = function() {
		$http.get('app/disbursementaccounting/supplier').success(function(data) {
			console.log("supplier");
			console.log(data);
			$scope.supplierList = data;
			$scope.userCode = data[0].userId;
			console.log($scope.userCode);
			if ($stateParams.supplierCode != undefined && $stateParams.supplierCode != null) {
				$scope.disbursementAccount.supplierCode = $stateParams.supplierCode;
			}

		}).error(function(data) {
		});
	}



	$scope.agentListNew();


	if ($stateParams.companyCode != undefined && $stateParams.companyCode != "") {
		$scope.disbursementAccount.companyCode = $stateParams.companyCode;
	}


	$scope.disbursementAccount.voyageNo = $stateParams.voyage;
	$scope.disbursementAccount.month = parseInt($stateParams.month);
	$scope.disbursementAccount.year = parseInt($stateParams.year);
	$scope.disbursementAccount.portCode = $stateParams.port;



	$scope.isagent = function() {
		//alert(0);
		$scope.isAgent1 = false;
		$http.post('app/disbursementaccounting/isAgent').success(function(data) {

			$scope.isAgent1 = data;

		}).error(function(data) {
			$scope.isAgent1 = false;
		});
	}
	$scope.isagent();


	$scope.monthoftheyear = function() {
		if ($stateParams.supplierCode != null && $stateParams.companyCode != null && $stateParams.supplierCode != undefined && $stateParams.companyCode != undefined) {
			$http.get('app/disbursementaccounting/mda?supplierCode=' + $stateParams.supplierCode + '&companyCode=' + $stateParams.companyCode).success(function(datas) {
				$scope.disbursementAccount.monthOfYear = datas.monthOfYear;
				$scope.companyShortName = datas.shortName;
			}).error(function(datas) {
			});
		} else {
			$http.get('app/disbursementaccounting/mda?supplierCode=' + $scope.disbursementAccount.supplierCode + '&companyCode=' + $scope.disbursementAccount.companyCode).success(function(datas) {
				$scope.disbursementAccount.monthOfYear = datas.monthOfYear;
				$scope.companyShortName = datas.shortName;
			}).error(function(datas) {
			});
		}

	}

	$scope.monthoftheyear();

	// Supplier List 

	$http.get('app/purchaseinvoice/getSupplierList').success(function(datas) {
		$scope.vendorList = datas;
	}).error(function(datas) {
	});
	//.................    

	$scope.selectAll = function(selectall) {
		$scope.selectallpostponed = false;
		angular.forEach($scope.disbursementAccount.credittables, function(row, index) {

			row.select = selectall;
			row.postponed = false;
			var obj = row.select;
			var obj1 = $filter('filter')($scope.disbursementAccount.credittables, {
				select: true
			}, true);

			if (obj != undefined && obj1.length == $scope.disbursementAccount.credittables.length) {
				$scope.selectall = true;
			} else {
				$scope.selectall = false;
			}

			$scope.totalAmtCal(obj);

		});

		$scope.selectAllOpr(selectall);
	}

	$scope.selectAllpostponed = function(selectall) {
		$scope.selectall = false;
		$scope.disbursementAccount.postponed = selectall;
		angular.forEach($scope.disbursementAccount.credittables, function(row, index) {

			if (row.rowDisabled) {



			} else {
				row.select = false;
				row.postponed = selectall;
			}



		});

		$scope.selectAllOprPostponed(selectall);
	}

	$scope.selectAllOpr = function(selectallOpr) {
		$scope.selectallOprpostponed = false;
		angular.forEach($scope.disbursementAccount.operationtables, function(rowOpr, index) {

			rowOpr.select = selectallOpr;
			rowOpr.postponed = false;
		});
	}

	// ADDED BY SUGAND
	$scope.selectAllOprPostponed = function(selectallOpr) {
		$scope.selectallOpr = false;
		angular.forEach($scope.disbursementAccount.operationtables, function(rowOpr, index) {

			if (rowOpr.rowoprDisabled) {

			} else {
				rowOpr.postponed = selectallOpr;
				rowOpr.select = false;
			}



		});
	}
	//

	$scope.mda = function(supplierCode) {

		$scope.supplierCode = supplierCode;

		ngDialog.open({
			template: 'fileGenModal',
			scope: $scope,
			controller: $controller('empAttendenceAddStatusCtrl', {
				$scope: $scope,
				$http: $http,
				ngDialog: ngDialog,
				logger: logger,
				$injector: $injector,
				sharedProperties: sharedProperties,
				toaster: toaster,
				$rootScope: $rootScope
			}),
			closeByEscape: false,
		})

	}
	/* $scope.mda = function(){
		 $http.post('app/disbursementaccounting/mda',$scope.disbursementAccount).success(function(datas) { 
			 
		 }
	 }
	   */

	$scope.exportPortTariff = function() {
		$scope.disbursementAccount.filePath = "filePath/PortTariffDetails-" + $scope.disbursementAccount.voyageNo + ".xls";
		$scope.disbursementAccount.fileName = "PortTariffDetails-" + $scope.disbursementAccount.voyageNo + ".xls";
		var url = 'app/portTariffDetails/portTariffExcelExportDA?voyage=' + $scope.disbursementAccount.voyageNo + '&vessel=' + $scope.disbursementAccount.vesselCode + '&port=' + $scope.disbursementAccount.portCode;
		$http.get(url).success(function(data) {
			if (data.success == true) {
				//$('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/PortTariffDetails.xls" download="PortTariffDetails.xls"></a>');

				// $('#portexportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/PortTariffDetails.xls" download="PortTariffDetails.xls"></a>');
				$("#tbPortExcelExport").bind('click', function() {
				});
				$('#tbPortExcelExport').simulateClick('click');

				logger.logSuccess("Port Tariff Details Exported successfully!");
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
	}

	$scope.thcCostDetails = function() {

		var d = new Date();
		var n = d.getMinutes();
		var s = d.getSeconds();
		var mon = Number(d.getMonth()) + 1;
		var day = d.getDate();
		var yr = d.getFullYear();
		var ms = d.getMilliseconds();

		$scope.filename = "THCUQRCOST" + day + "" + mon + "" + yr + "" + n + "" + s + "" + ms + ".xls";

		$scope.filenames = "THCUQRCOST" + day + "" + mon + "" + yr + "" + n + "" + s + "" + ms;


		var url = 'app/thcatuqr/excelDA?voyage=' + $scope.disbursementAccount.voyageNo + '&vessel=' + $scope.disbursementAccount.vesselCode + '&filename=' + $scope.filenames + '&port=' + $scope.disbursementAccount.portCode;
		$http.get(url).success(function(data) {

			$('#sexportXl').remove();
			$('.test').append('<div id="sexportXl"></div>');
			var file = '<a id="tbExcelExport" stype="display:none" href="filePath/' + $scope.filename + '" download="' + $scope.filename + '"></a>'

			$('#sexportXl').append(file);
			$("#tbExcelExport").bind('click', function() {
			});
			$('#tbExcelExport').simulateClick('click');

		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});

	}

	$scope.chargesInfo = function(row) {

		ngDialog.close();
		ngDialog.open({
			template: 'chargesInfo',
			scope: $scope
		});
		$scope.getCharges(row);
	};
	$scope.THCList = [];
	$scope.Transhipment = [];
	$scope.total = '';
	$scope.thcDialog = function(rowOpr, disbursementAccount) {
		var str = disbursementAccount.portCode;
		var s = str.substring(2);
		/*if(s=='PSA'){ ngDialog.close();
			 ngDialog.open({
				 template : 'THC',
				 scope : $scope
			 });
			 $scope.getTHC(rowOpr);
		 }
		else {*/
		if (s == 'CNTAO' || s == 'CNTAO' || s == 'CNSHA' || s == 'CNNSA' || s == 'CNNGB' || s == 'CNDCB' || s == 'CNXMN' || s == 'CNSHK' || s == 'THLCH') {
			ngDialog.close();
			ngDialog.open({
				template: 'THCOtherTerminal',
				scope: $scope
			});
			$scope.getTHCother(rowOpr);
		}
		else {
			ngDialog.close();
			ngDialog.open({
				template: 'THCOther',
				scope: $scope
			});
			$scope.getTHCother(rowOpr);
		}
		/*}*/
	};
	$scope.getTHCother = function(rowOpr) {
		if ($stateParams.port != undefined && $stateParams.port != null) {
			$scope.disbursementAccount.portCode = $stateParams.port;
		}
		var Str = $scope.disbursementAccount.portCode;
		$scope.disbursementAccount.portCode = Str.substring(2);
		$scope.disbursementAccount.portSequence = Str.split("-")[0];
		var url = 'app/thcatuqr/DA?voyage=' + $scope.disbursementAccount.voyageNo + '&vessel=' + $scope.disbursementAccount.vesselCode + '&port=' + $scope.disbursementAccount.portCode + '&portSeq=' + $scope.disbursementAccount.portSequence;
		$http.get(url).success(function(data) {
			$scope.THCList = data.lThcAtUqrBean[0];
			$scope.total = data.total;

		});
	}
	$scope.getTHC = function(rowOpr) {
		if ($stateParams.port != undefined && $stateParams.port != null) {
			$scope.disbursementAccount.portCode = $stateParams.port;
		}
		var Str = $scope.disbursementAccount.portCode;
		$scope.disbursementAccount.portCode = Str.substring(2);
		$scope.disbursementAccount.portSequence = Str.split("-")[0];
		var url = 'app/thcatuqr/DA?voyage=' + $scope.disbursementAccount.voyageNo + '&vessel=' + $scope.disbursementAccount.vesselCode + '&port=' + $scope.disbursementAccount.portCode + '&portSeq=' + $scope.disbursementAccount.portSequence;
		$http.get(url).success(function(data) {
			$scope.THCList = data.lThcAtUqrBean[0];

			$scope.Transhipment = data.lThcAtUqrBean[1];
			$scope.total = data.total;

		});
	}
	$scope.openDialog = function(row) {
		ngDialog.close();
		$scope.port = $scope.disbursementAccount.portCode;
		$scope.expense = row.expense;
		ngDialog.open({
			template: 'porttariff123',
			controller: $controller('PortTariffDetailAddCtrl', {
				$scope: $scope,
				$http: $http,
				ngDialog: ngDialog,
				logger: logger,
				$injector: $injector,
				sharedProperties: sharedProperties,
				toaster: toaster,
				$rootScope: $rootScope,
				port: $scope.port,
				$stateParams: $stateParams,
				expense: $scope.expense
			}),

			scope: $scope
		});

		//$scope.getCharges(row);
	}
	$scope.chargesList = [];
	$scope.getCharges = function(row) {
		$http.post('app/disbursementaccounting/agencytariffList', $scope.disbursementAccount).success(function(data) {
			console.log(data);
			var portCode = $scope.disbursementAccount.portCode.split("-");
			var port = portCode[1];
			var str = port;
			var china = str.substring(0, 2);
			$scope.port = china;
			$scope.chargesList = data.agencyExpList;
			$scope.boxcommission = data.agencyExpList[0].boxcommission + data.agencyExpList[0].serviceTax;
		});
	}

	$scope.closeDialog = function() {
		ngDialog.close();
	};

	$scope.chargesOprInfo = function(row, disbursementAccount) {
		$rootScope.estTotal = 0;
		ngDialog.close();

		if (row.expenseTypeOpr == 'EC009') {
			ngDialog.open({
				template: 'tsThc',
				scope: $scope
			});
			$scope.getChargesOpr(row, disbursementAccount);
		} else if (row.expenseTypeOpr == 'EC003' || row.expenseTypeOpr == 'EC018') {
			ngDialog.open({
				template: 'thcCost',
				scope: $scope
			});
			$scope.getChargesOpr(row, disbursementAccount);
		} else if (row.expenseTypeOpr == 'EC014') {
			ngDialog.open({
				template: 'agencyCrc',
				scope: $scope
			});
			$scope.getChargesOpr(row, disbursementAccount);
		} else if (row.expenseTypeOpr == 'EC013') {

			if ($scope.disbursementAccount.portCode.includes("SOBBO")) {
				ngDialog.open({
					template: 'tallySobbo',
					scope: $scope
				});
			} else {
				ngDialog.open({
					template: 'agencyCrc',
					scope: $scope
				});
			}


			$scope.getChargesOpr(row, disbursementAccount);
		} else if (row.expenseTypeOpr == 'EC012') {
			ngDialog.open({
				template: 'agencyCrc',
				scope: $scope
			});
			$scope.getChargesOpr(row, disbursementAccount);
		} else if (row.expenseTypeOpr == 'EC015') {
			ngDialog.open({
				template: 'agencyCrc',
				scope: $scope
			});
			$scope.getChargesOpr(row, disbursementAccount);
		} else if (row.expenseTypeOpr == 'EC008') {

			$scope.getSlotCostDtlOpr(row, disbursementAccount);
		} else if (row.expenseTypeOpr == 'EC017') {
			ngDialog.open({
				template: 'importLift',
				scope: $scope
			});
			$scope.getChargesOpr(row, disbursementAccount);
		} else if (row.expenseTypeOpr == 'EC022') {
			ngDialog.open({
				template: 'agencyMonitoringTemp',
				scope: $scope
			});
			$scope.getChargesOpr(row, disbursementAccount);
		} else if (row.expenseTypeOpr == 'EC024') {
			ngDialog.open({
				template: 'ittCharges',
				scope: $scope
			});
			$scope.getChargesOpr(row, disbursementAccount);
		} else if (row.expenseTypeOpr == 'EC025') {
			ngDialog.open({
				template: 'lashingUnlashing',
				scope: $scope
			});
			$scope.getChargesOpr(row, disbursementAccount);
		} else if (row.expenseTypeOpr == 'EC026') {
			ngDialog.open({
				template: 'DARDANELLES',
				scope: $scope
			});
			$scope.getChargesOpr(row, disbursementAccount);
		} else if (row.expenseTypeOpr == 'EC028') {
			ngDialog.open({
				template: 'PORT CHANGE CHARGE',
				scope: $scope
			});
			$scope.getChargesOpr(row, disbursementAccount);
		} else if (row.expenseTypeOpr == 'EC029') {
			ngDialog.open({
				template: 'SUEZ CANAL TRANSIT CHARGES',
				scope: $scope
			});
			$scope.getChargesOpr(row, disbursementAccount);
		} else if (row.expenseTypeOpr == 'EC030') {
			ngDialog.open({
				template: 'FREIGHT TAX',
				scope: $scope
			});
			$scope.getChargesOpr(row, disbursementAccount);
		} else if (row.expenseTypeOpr == 'EC031') {
			ngDialog.open({
				template: 'RE-STOW COST(BUDGETED)',
				scope: $scope
			});
			$scope.getChargesOpr(row, disbursementAccount);
		} else if (row.expenseTypeOpr == 'EC032') {
			ngDialog.open({
				template: 'ITT COST(BUDGETED)',
				scope: $scope
			});
			$scope.getChargesOpr(row, disbursementAccount);
		} else if (row.expenseTypeOpr == 'EC033') {
			ngDialog.open({
				template: 'STATE AGENT EMPTY MONITORING',
				scope: $scope
			});
			$scope.getChargesOpr(row, disbursementAccount);
		} else {
		}

	};
	$scope.head = '';
	$scope.chargesOprList = [];
	$scope.details = {

		voyageCode: '',
		portCode: '',
		accountHeadCode: '',
		expenseTypeOpr: ''

	}

	$scope.getChargesOpr = function(row, disbursementAccount) {
		$scope.details.voyageCode = disbursementAccount.voyageNo;
		$scope.details.portCode = disbursementAccount.portCode;
		if (row.expenseTypeOpr == 'EC003' || row.expenseTypeOpr == 'EC018') {

			$scope.details.accountHeadCode = '20050004';
			$http.post('app/disbursementinvoice/getCharges', $scope.details).success(function(response) {

				var portCode = row.portCode.split("-");
				var port = portCode[1];
				var str = port;
				$scope.port = str;

				$scope.chargesOprList = response;
				$scope.total = response[0].total;
				$scope.head = 'STEVEDORING/HANDLING CHARGES/THC PAID - LOADING';
			});

		} else if (row.expenseTypeOpr == 'EC009') {

			$scope.details.accountHeadCode = '20050017';
			$http.post('app/disbursementinvoice/getCharges', $scope.details).success(function(response) {

				console.log("TS THC Beak Up...............");
				console.log(response);
				$scope.chargesOprList = response;
				$scope.head = 'THC EXPENSES - TRANSHIPMENT';

				for (var i = 0; i < $scope.chargesOprList.length; i++) {
					$rootScope.estTotal += $scope.chargesOprList[i].totalAmount;
				}
			});

		} else if (row.expenseTypeOpr == 'EC014') {
			$scope.details.expenseTypeOpr = 'EC014';
			$http.post('app/disbursementaccounting/getCharges', $scope.details).success(function(response) {

				$scope.chargesOprList = response;
				$scope.total = response[0].tcAmount;
				$scope.head = 'AGENCY CRC';

			});

		} else if (row.expenseTypeOpr == 'EC013') {
			$scope.details.expenseTypeOpr = 'EC013';
			$http.post('app/disbursementaccounting/getCharges', $scope.details).success(function(response) {

				$scope.chargesOprList = response;
				$scope.total = response[0].tcAmount;
				$scope.head = 'TALLY';

			});

		} else if (row.expenseTypeOpr == 'EC012') {
			$scope.details.expenseTypeOpr = 'EC012';
			if ($scope.disbursementAccount.supplierCode != null && $scope.disbursementAccount.supplierCode != '' && $scope.disbursementAccount.supplierCode != undefined) {
				$scope.details.vendorCode = $scope.disbursementAccount.supplierCode;
			}
			$http.post('app/disbursementaccounting/getCharges', $scope.details).success(function(response) {

				$scope.chargesOprList = response;
				$scope.total = response[0].tcAmount;
				$scope.head = 'Terminal Stevedore';
			});

		} else if (row.expenseTypeOpr == 'EC015' || row.expenseTypeOpr == 'EC019') {
			$scope.details.expenseTypeOpr = 'EC015';
			$http.post('app/disbursementaccounting/getCharges', $scope.details).success(function(response) {

				$scope.chargesOprList = response;
				$scope.total = response[0].tcAmount;
				$scope.head = 'LASHING / UNLASHING';

			});

		} else if (row.expenseTypeOpr == 'EC017') {
			$scope.details.expenseTypeOpr = 'EC017';
			$http.post('app/disbursementaccounting/getCharges', $scope.details).success(function(response) {

				$scope.chargesOprList = response;
				$scope.total = response[0].tcAmount;
				$scope.head = 'Import Empty Lift on Charge';

			});

		} else if (row.expenseTypeOpr == 'EC022') {
			$scope.details.expenseTypeOpr = 'EC022';
			$http.post('app/disbursementaccounting/getCharges', $scope.details).success(function(response) {

				$scope.chargesOprList = response;
				$scope.total = response[0].tcAmount;
				$scope.head = 'Agency Monitoring Fees';

			});

		} else if (row.expenseTypeOpr == 'EC024') {
			$scope.details.expenseTypeOpr = 'EC024';
			$http.post('app/disbursementaccounting/getCharges', $scope.details).success(function(response) {

				$scope.chargesOprList = response;
				$scope.total = response[0].itttotaltues;
				$scope.head = 'ITT CHARGES';

			});

		} else if (row.expenseTypeOpr == 'EC025') {
			$scope.details.expenseTypeOpr = 'EC025';
			$http.post('app/disbursementaccounting/getCharges', $scope.details).success(function(response) {

				$scope.chargesOprList = response;
				$scope.ctotal = response[0].totalmoves;
				$scope.rtotal = response[0].lashunlashrate;
				$scope.head = 'LASHING/UNLASHING';

			});

		} else if (row.expenseTypeOpr == 'EC026') {
			$scope.details.expenseTypeOpr = 'EC026';
			$http.post('app/disbursementaccounting/getCharges', $scope.details).success(function(response) {

				$scope.chargesOprList = response;
				$scope.ctotal = response[0].totalmoves;
				$scope.rtotal = response[0].lashunlashrate;
				$scope.head = 'DARDANELLES';

			});

		} else if (row.expenseTypeOpr == 'EC028') {
			$scope.details.expenseTypeOpr = 'EC028';
			$http.post('app/disbursementaccounting/getCharges', $scope.details).success(function(response) {

				$scope.chargesOprList = response;
				$scope.total = response[0].pccTotalTues;
				$scope.head = 'PORT CHANGE CHARGE';

			});

		} else if (row.expenseTypeOpr == 'EC030') {
			$scope.details.expenseTypeOpr = 'EC030';
			$rootScope.totalteus = 0.0;
			$rootScope.invoiceAmtDouble = 0.0;
			$rootScope.totalAmount = 0.0;
			$rootScope.freightTaxAmt = 0.0;
			//$scope.port = angular.copy(row.portCode);
			$http.post('app/disbursementaccounting/getCharges', $scope.details).success(function(response) {

				$scope.chargesList = response;
				$rootScope.totalteus = response[response.length - 1].totalteus;
				$rootScope.invoiceAmtDouble = response[response.length - 1].invoiceAmtDouble;
				$rootScope.totalAmount = response[response.length - 1].totalAmount;
				$rootScope.freightTaxAmt = response[response.length - 1].freightTaxAmt;
				$scope.head = 'FREIGHT TAX';
			});

		} else if (row.expenseTypeOpr == 'EC033') {
			$scope.details.expenseTypeOpr = 'EC033';
			$http.post('app/disbursementaccounting/getCharges', $scope.details).success(function(response) {

				$scope.chargesOprList = response;
				$scope.total = response[0].totalUsd;
				$scope.head = 'STATE AGENT EMPTY MONITORING';

			});

		} else {
			/*$http.post('app/disbursementinvoice/getCharges', $scope.details).success(function(response) {
			   
				 $scope.chargesOprList = response;  
				 
				 
				 for (var i = 0; i < $scope.chargesOprList.length; i++) {
					 $rootScope.estTotal += $scope.chargesOprList[i].estBcAmountTotal;
				 } 
			 
				  
		   }); */
		}



	}

	$scope.estimates = {

		voyageId: '',
		portCode: '',
		pod: ''
	}
	$scope.getSlotCostDtlOpr = function(row, disbursementAccount) {

		$scope.estimates.voyageId = disbursementAccount.voyageNo;
		$scope.estimates.portCode = disbursementAccount.portCode;
		$scope.estimates.pod = disbursementAccount.portCode;
		//       if(row.estAmount>0){
		$http.post('app/estimates/getSlotCostDtl1', $scope.estimates).success(function(data) {

			$scope.slotCostDtlList = data.slotCostDtlList;
			$scope.slotCostDtlObj = data.slotCostDtl;
			console.log("Estimate slot cost dtl");
			console.log($scope.slotCostDtlList);
			ngDialog.open({
				template: 'slotCostDtl',
				scope: $scope
			});
		});
		/*}else{
			logger.logError("Slot cost not found!.");
		}*/

	}


	$scope.additionalCharge = function(row, disbursementAccount) {
		if (row.expenseTypeOpr == 'EC013' || row.expenseTypeOpr == 'EC015') {
			$scope.additionalChargeKRPUS(row, disbursementAccount);
		} else if (row.expenseTypeOpr == 'EC012') {
			$scope.additionalChargeCHINA(row, disbursementAccount);
		}
	}

	$scope.additionalChargeKRPUS = function(row, disbursementAccount) {
		$rootScope.estTotal = 0;
		ngDialog.open({
			template: 'views/finance/transaction/accountpayables/disbursementAccountingBreakup.jsp',
			scope: $scope,
			controller: $controller('additionalChargeBreakupCtrl', {
				$scope: $scope,
				row: row,
				row1: disbursementAccount,
				$http: $http,
				ngDialog: ngDialog,
				logger: logger,
				$injector: $injector,
				sharedProperties: sharedProperties,
				toaster: toaster,
				$rootScope: $rootScope
			}),
			closeByEscape: false,
		})

	}


	$scope.additionalChargeCHINA = function(row, disbursementAccount) {
		$rootScope.estTotal = 0;
		ngDialog.open({
			template: 'views/finance/transaction/accountpayables/disbursementAccountingBreakup1.jsp',
			scope: $scope,
			controller: $controller('additionalChargeBreakupCtrl1', {
				$scope: $scope,
				row: row,
				row1: disbursementAccount,
				$http: $http,
				ngDialog: ngDialog,
				logger: logger,
				$injector: $injector,
				sharedProperties: sharedProperties,
				toaster: toaster,
				$rootScope: $rootScope
			}),
			closeByEscape: false,
		})

	}


	$scope.refershdata = function() {
		var url = 'app/disbursementaccounting/refresh';
		$http.get(url).success(function(data) {
			if (data.success == true) {
				$scope.getOtherCost();
				logger.logSuccess("Refreshed successfully");
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});

	}

	/*$scope.additionalCharge = function(row,disbursementAccount) {
		$rootScope.estTotal = 0;
		ngDialog.close();
	    
	  if(row.expenseTypeOpr == 'EC013'){
			ngDialog.open({
				template : 'additionalChargeTally',
				scope : $scope
			}); 
			$scope.getAdditionalCharge(row,disbursementAccount); 
		}else if(row.expenseTypeOpr == 'EC012'){
				ngDialog.open({
					template : 'testaa',
					scope : $scope
				}); 
			 
			$scope.getAdditionalCharge(row,disbursementAccount); 
		}else if(row.expenseTypeOpr == 'EC015'){
			ngDialog.open({
				template : 'additionalChargeLashing',
				scope : $scope
			}); 
			$scope.getAdditionalCharge(row,disbursementAccount); 
		}else{
		}
	    
	    
	};*/


	/*$scope.getAdditionalCharge = function(row,disbursementAccount) {
		$scope.details.voyageCode=disbursementAccount.voyageNo;
		$scope.details.portCode=disbursementAccount.portCode;
		 if(row.expenseTypeOpr == 'EC013'){
			$scope.details.expenseTypeOpr = 'EC013';
			$http.post('app/disbursementaccounting/additionalCharge', $scope.details).success(function(response) {
				 
				$scope.chargesOprList = response;  
				$scope.total = response[0].tcAmount;
						   
		   });   
		    
		}else if(row.expenseTypeOpr == 'EC012'){
			$scope.details.expenseTypeOpr = 'EC012';
			$http.post('app/disbursementaccounting/additionalCharge', $scope.details).success(function(response) {
				 
				$scope.chargesOprList = response;  
				$scope.total = response[0].tcAmount;
						   
		   });   
		    
		}else if(row.expenseTypeOpr == 'EC015'){
			$scope.details.expenseTypeOpr = 'EC015';
			$http.post('app/disbursementaccounting/additionalCharge', $scope.details).success(function(response) {
				 
				$scope.chargesOprList = response;  
				$scope.total = response[0].tcAmount;
						   
		   });   
		    
		}else{
			$http.post('app/disbursementinvoice/getCharges', $scope.details).success(function(response) {
			   
				 $scope.chargesOprList = response;  
				 
				 
				 for (var i = 0; i < $scope.chargesOprList.length; i++) {
					 $rootScope.estTotal += $scope.chargesOprList[i].estBcAmountTotal;
				 } 
			 
				  
		   });   
		}
		    
	    
	   
	}*/


	$scope.reset = function() {


		$scope.disbursementAccount.disbursemnetCode = '';
		$scope.disbursementAccount.disdisbursemnetDate = '';
		$scope.disbursementAccount.companyCode = '';
		$scope.disbursementAccount.companyName = '';
		$scope.disbursementAccount.supplierName = '';
		$scope.disbursementAccount.supplierCode = '';
		$scope.disbursementAccount.vesselName = '';
		$scope.disbursementAccount.vesselCode = '';
		$scope.disbursementAccount.month = 0;
		$scope.disbursementAccount.year = 0;
		$scope.disbursementAccount.voyageNo = '';
		$scope.disbursementAccount.disbursementMode = 'F';
		$scope.disbursementAccount.portName = '';
		$scope.disbursementAccount.portCode = '';
		$scope.disbursementAccount.portSequence = 0;
		$scope.disbursementAccount.agentName = '';
		$scope.disbursementAccount.slotAccName = '';
		$scope.disbursementAccount.slotAccCode = 'BA1000';
		$scope.disbursementAccount.partyInvoiceNo = '';
		$scope.disbursementAccount.partyInvoiceDate = '';
		$scope.disbursementAccount.purchaseNo = '';
		$scope.disbursementAccount.dueDate = '';
		$scope.disbursementAccount.currencyCode = '';
		$scope.disbursementAccount.currencyName = '';
		$scope.disbursementAccount.exchangeRate = 0.0;
		$scope.disbursementAccount.amountLocal = 0.0;
		$scope.disbursementAccount.amountUsd = 0.0;
		$scope.disbursementAccount.description = '';
		$scope.disbursementAccount.arrivalDate = '';
		$scope.disbursementAccount.sailedDate = '';
		$scope.disbursementAccount.grt = 0;
		$scope.disbursementAccount.nrt = 0;
		$scope.disbursementAccount.status = '';
		$scope.disbursementAccount.submit = '';
		$scope.disbursementAccount.createdBy = '';
		$scope.disbursementAccount.submittedBy = '';
		$scope.disbursementAccount.containerList = [];
		$scope.disbursementAccount.credittables = [];
		$scope.disbursementAccount.operationtables = [];

		$scope.disbursementAccount.delDtlIds = [];
		$scope.disbursementAccount.totalLocalAmount = 0.0;
		$scope.disbursementAccount.totalUsdAmount = 0.0;
		$scope.disbursementAccount.grandTotalLocalAmount = 0.0;
		$scope.disbursementAccount.grandTotalUsdAmount = 0.0;
		$scope.disbursementAccount.outBoundLaden = 0;
		$scope.disbursementAccount.outBoundEmpty = 0;
		$scope.disbursementAccount.inBoundLaden = 0;
		$scope.disbursementAccount.inBoundEmpty = 0;
		$scope.disbursementAccount.outBoundLaden40 = 0;
		$scope.disbursementAccount.outBoundEmpty40 = 0;
		$scope.disbursementAccount.inBoundLaden40 = 0;
		$scope.disbursementAccount.inBoundEmpty40 = 0;
		$scope.disbursementAccount.indiaPort = false;
		$scope.disbursementAccount.status = '';
		$scope.files = [];
		$scope.disbursementAccount.message = '';

	}

	$scope.agentAgencyGrandTotalFlag = false;
	$scope.agentOtherAgencySelectionFlag = false;

	$scope.selectone = function(row, index) {
		var obj = row.select;
		var obj1 = $filter('filter')($scope.disbursementAccount.credittables, {
			select: true
		}, true);

		$scope.disbursementAccount.credittables[index].postponed = false;

		if (obj != undefined && obj1.length == $scope.disbursementAccount.credittables.length) {
			$scope.selectall = true;
		} else {
			$scope.selectall = false;
		}

		$scope.totalAmtCal(obj);

		// ADDED BY SUGAND
		if ($scope.disbursementAccount.indiaPort) {
			if (row.expenseType == 'EC005') {
				if (obj) {
					row.chkIndTax = 'Y';
				} else {
					row.chkIndTax = 'N';
				}
			}
			else {
				if (row.serviceTaxFlag != undefined) {
					if (obj && row.serviceTaxFlag) {
						row.chkIndTax = 'Y';
					} else {
						row.chkIndTax = 'N';
					}
				} else {
					if (obj) {
						row.chkIndTax = 'Y';
					} else {
						row.chkIndTax = 'N';
					}
				}
			}


			$scope.chkIndTax(row);
		}

		// END

		if (obj && row.expenseType == 'EC005' && $scope.isAgent1) {
			$scope.agentAgencyGrandTotalFlag = true;
		} else {
			$scope.agentAgencyGrandTotalFlag = false;
		}

	}

	// ADDED BY SUGAND
	$scope.selectpostponed = function(obj, index) {
		//$scope.disbursementAccount.postponed = obj;
		var obj1111 = $filter('filter')($scope.disbursementAccount.credittables, {
			postponed: true
		}, true);

		$scope.disbursementAccount.credittables[index].select = false;
		$scope.disbursementAccount.credittables[index].postponed = obj;


		if (obj1111 != undefined && obj1111.length == $scope.disbursementAccount.credittables.length) {
			$scope.selectallpostponed = true;
		} else {
			$scope.selectallpostponed = false;
		}

		if (obj1111.length > 0 && $scope.disbursementAccount.postponed == false) {
			$scope.disbursementAccount.postponed = true;
		} else if (obj1111.length == 0) {
			$scope.disbursementAccount.postponed = false;
		}

		$scope.agentAgencyGrandTotalFlag = false;

	}

	$scope.selectoneOprPostponed = function(obj, index) {
		var obj1 = $filter('filter')($scope.disbursementAccount.operationtables, {
			postponed: true
		}, true);


		$scope.disbursementAccount.operationtables[index].select = false;
		$scope.disbursementAccount.operationtables[index].postponed = obj;

		if (obj != undefined && obj1.length == $scope.disbursementAccount.operationtables.length) {
			$scope.selectallOprpostponed = true;
		} else {
			$scope.selectallOprpostponed = false;
		}

		if (obj1.length > 0 && $scope.disbursementAccount.postponed == false) {
			$scope.disbursementAccount.postponed = true;
		} else if (obj1.length == 0) {
			$scope.disbursementAccount.postponed = false;
		}

		$scope.agentAgencyGrandTotalFlag = false;
	}

	$scope.selectoneOpr = function(obj, index) {
		var obj1 = $filter('filter')($scope.disbursementAccount.operationtables, {
			select: true
		}, true);


		$scope.disbursementAccount.operationtables[index].select = obj;
		$scope.disbursementAccount.operationtables[index].postponed = false;

		$scope.calculateTotalAmount($scope.disbursementAccount.operationtables);

		if (obj != undefined && obj1.length == $scope.disbursementAccount.operationtables.length) {
			$scope.selectallOpr = true;
		} else {
			$scope.selectallOpr = false;
		}

		$scope.agentAgencyGrandTotalFlag = false;
	}

	$rootScope.uploadFile = function(element) {
		// logger.logSuccess("your file size "+ (element.files[0].size)/1024 + "
		// KB");
		logger.logSuccess("your file size " + Math.round((element.files[0].size) / 1024) + " KB");
		$scope.excelfile = element.files[0];
	}

	$scope.files = [];
	$scope.disbursementAccount.files = [];
	$scope.downloadNewFile = function(id) {

		$("#tbnewExport" + id).bind('click', function() {
			// alert('clicked');

		});
		$("#tbnewExport" + id).simulateClick('click');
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
	$scope.adduploadfiles = function() {
		var obj = []

		if ($scope.checkundefined($scope.excelfile)) {
			logger.logError("Please select the file");
		} else {
			obj = $filter('filter')($scope.disbursementAccount.files, {
				filename: $scope.excelfile.name
			}, true);
		}

		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + " same file already added");
		} else {
			$scope.files.push($scope.excelfile);
			if ($scope.checkundefined($scope.disbursementAccount.files)) {
				$scope.disbursementAccount.files = [];
			}
			$scope.disbursementAccount.files.push({
				filename: $scope.excelfile.name,
				filepath: '',
				disbursementid: ''
			});

		}

	}

	$scope.deleteuploadfiles = function(disbursemnetCode, filename) {
		$scope.tempfiles = [];
		$scope.tempfilename = [];

		var myURL = 'app/disbursementaccounting/deleteuploadfile';
		$http({
			url: myURL,
			data: disbursemnetCode,
			method: 'post',

		}).success(function(data) {
			if (data == true) {
				$scope.displayedCollection.splice(index, 1);
				logger.logSuccess("File Deleted Successfully");
			} else
				logger.logError("Cannot Delete DA File!");
		}).error(function(data) {
			logger.logSuccess("Cannot Delete DA File!");
		});
		angular.forEach($scope.files, function(row, index) {
			if (filename != row.name) {
				$scope.tempfiles.push(row);
			}

		});

		angular.forEach($scope.disbursementAccount.files, function(row, index) {
			if (filename != row.filename) {
				$scope.tempfilename.push(row);
			}

		});
		$scope.files = $scope.tempfiles;
		$scope.disbursementAccount.files = $scope.tempfilename;

	}

	$('.datetimepick').datetimepicker({
		format: 'DD/MM/YYYY',

	});

	$scope.monthList = [];

	var month = {};
	month.id = 1;
	month.text = 'January';
	$scope.monthList.push(month);

	month = {};
	month.id = 2;
	month.text = 'February';
	$scope.monthList.push(month);

	month = {};
	month.id = 3;
	month.text = 'March';
	$scope.monthList.push(month);

	month = {};
	month.id = 4;
	month.text = 'April';
	$scope.monthList.push(month);

	month = {};
	month.id = 5;
	month.text = 'May';
	$scope.monthList.push(month);

	month = {};
	month.id = 6;
	month.text = 'June';
	$scope.monthList.push(month);

	month = {};
	month.id = 7;
	month.text = 'July';
	$scope.monthList.push(month);

	month = {};
	month.id = 8;
	month.text = 'August';
	$scope.monthList.push(month);

	month = {};
	month.id = 9;
	month.text = 'September';
	$scope.monthList.push(month);

	month = {};
	month.id = 10;
	month.text = 'October';
	$scope.monthList.push(month);

	month = {};
	month.id = 11;
	month.text = 'November';
	$scope.monthList.push(month);

	month = {};
	month.id = 12;
	month.text = 'December';
	$scope.monthList.push(month);



	var today = new Date();
	var dd = today.getDate();
	var mm = today.getMonth() + 1; // January is 0!
	var yyyy = today.getFullYear();
	if (dd < 10) {
		dd = '0' + dd;
	}
	if (mm < 10) {
		mm = '0' + mm;
	}
	var todayDate = dd + '/' + mm + '/' + yyyy;

	$scope.disbursementAccount.disdisbursemnetDate = todayDate;


	$scope.yearList = [];
	for (var i = yyyy; i >= 2010; i--) {
		var year = {};
		year.id = i;
		year.text = '' + i;
		$scope.yearList.push(year);
	}


	$scope.autoEntryList = [

		{ id: 'Y', text: 'Yes' },
		{ id: 'N', text: 'No' }

	]



	$scope.$watch('disbursementAccount.month', function(newValue, oldValue) {
		console.log(" disdisbursemnetDate-year watch");

		if (newValue != '') {

			if ($scope.disbursementAccount.year != '' && $scope.disbursementAccount.supplierCode != '' && $scope.disbursementAccount.companyCode != '') {
				$scope.monthoftheyear();
				var year = parseInt($scope.disbursementAccount.year);
				var agent = $scope.disbursementAccount.supplierCode;
				var month = parseInt(newValue);
				var companyCode = $scope.disbursementAccount.companyCode;

				// COMMENTED BY SUGAND - AKHIL VARGHESE - E956 Raised Ticket - GFSTKT2811202262


				//                $http.get('app/disbursementaccounting/checkagentinMSA?agent=' + $scope.disbursementAccount.supplierCode + "&companyCode=" +companyCode).success(function(datas){
				//                    
				//                    console.log(datas);
				//                    if(datas.status==0)
				//                        {
				//                        
				//                        }
				//                    else
				//                        {
				//                        if(month!=null && year!=null && companyCode!=null && month!=undefined && year!=undefined && companyCode!=undefined && month!=NaN && year!=NaN && companyCode!=NaN)            
				//{
				//
				//                $http.get('app/disbursementaccounting/checkMsaForDisDate?agent=' + agent + "&month=" + month + "&year=" +year + "&companyCode=" +companyCode).success(function(data){
				//                     console.log(data);
				//                    if(data.status == 0 &&  $scope.isEdit !='true' &&  agent !='VSIM0001' &&  isNaN(month) != true) {
				//                        logger.logError("Cannot save DA for the Year "+year +" and month "+month+", since MSA is not submitted for previous month.");
				//                        $scope.disbursementAccount.month='';
				//                        $scope.disbursementAccount.year='';
				//                    }
				//                    else if(data.status == 2 &&  $scope.isEdit !='true' &&  agent !='VSIM0001' &&  isNaN(month) != true)  {
				//                        logger.logError("Cannot save DA for the Year "+year +" and month "+month+", since MSA is already submitted for the month.");
				//                        $scope.disbursementAccount.month='';
				//                        $scope.disbursementAccount.year='';
				//                    }
				//                    else if(data.status == 3 &&  $scope.isEdit !='true' &&  agent !='VSIM0001' &&  isNaN(month) != true)  {
				//                        logger.logError("Cannot save DA for the Year "+year +", since the selected year is older.");
				//                        $scope.disbursementAccount.month='';
				//                        $scope.disbursementAccount.year='';
				//                    }
				//                    else if(data.status == 4 &&  $scope.isEdit !='true' &&  agent !='VSIM0001' &&  isNaN(month) != true)  {
				//                        logger.logError("Please submit previous month MSA to proceed.");
				//                        $scope.disbursementAccount.month='';
				//                        $scope.disbursementAccount.year='';
				//                    }
				//                }).error(function(data) {
				//                });
				//                        } 
				//                        
				//                        }
				//                }).error(function(data) {
				//                });  

				// END

			}

		}
	});

	$scope.$watch('disbursementAccount.year', function(newValue, oldValue) {
		console.log(" disdisbursemnetDate-year watch");

		if (newValue != '') {


			if ($scope.disbursementAccount.month != '' && $scope.disbursementAccount.supplierCode != '' && $scope.disbursementAccount.companyCode != '') {
				var year = parseInt(newValue);
				var agent = $scope.disbursementAccount.supplierCode;
				var month = parseInt($scope.disbursementAccount.month);
				var companyCode = $scope.disbursementAccount.companyCode;

				// COMMENTED BY SUGAND - AKHIL VARGHESE - E956 Raised Ticket - GFSTKT2811202262


				//                $http.get('app/disbursementaccounting/checkagentinMSA?agent=' + agent + "&companyCode=" +companyCode).success(function(datas){
				//                    
				//                    console.log(datas);
				//                if(datas.status==0)
				//                {
				//                
				//                }
				//            else
				//                {
				//                if(month!=null && year!=null && companyCode!=null && month!=undefined && year!=undefined && companyCode!=undefined && month!=NaN && year!=NaN && companyCode!=NaN)
				//                    {
				//                $http.get('app/disbursementaccounting/checkMsaForDisDate?agent=' + agent + "&month=" + month + "&year=" +newValue + "&companyCode=" +companyCode).success(function(data){
				//                     console.log(data);
				//                     if(data.status == 0 &&  $scope.isEdit !='true' &&  agent !='VSIM0001') {
				//                         logger.logError("Cannot save DA for the Year "+newValue +" and month "+month+", since MSA is not submitted for previous month.");
				//                         $scope.disbursementAccount.month='';
				//                         $scope.disbursementAccount.year='';
				//                     }
				//                     else if(data.status == 2 &&  $scope.isEdit !='true' &&  agent !='VSIM0001')  {
				//                         logger.logError("Cannot save DA for the Year "+newValue +" and month "+month+", since MSA is already submitted for the month.");
				//                         $scope.disbursementAccount.month='';
				//                         $scope.disbursementAccount.year='';
				//                     }
				//                     else if(data.status == 3 &&  $scope.isEdit !='true' &&  agent !='VSIM0001')  {
				//                         logger.logError("Cannot save DA for the Year "+newValue +", since the selected year is older.");
				//                         $scope.disbursementAccount.month='';
				//                         $scope.disbursementAccount.year='';
				//                     }
				//                     else if(data.status == 4 &&  $scope.isEdit !='true' &&  agent !='VSIM0001')  {
				//                         logger.logError("Please submit previous month MSA to proceed.");
				//                         $scope.disbursementAccount.month='';
				//                         $scope.disbursementAccount.year='';
				//                     }
				//                }).error(function(data) {
				//                });
				//                }
				//                }
				//            }).error(function(data) {
				//            });


				// END

			}

		}
	});

	$scope.submit = function(disbursementAccountingForm, disbursementAccount) {



		$('#savebt,#updatebt').attr('disabled', true);
		// $scope.disbursementAccount.disdisbursemnetDate=$('#disdisbursemnetDate').val();
		/* $scope.disbursementAccount.partyInvoiceDate=$('#partyInvoiceDate').val(); */
		$scope.disbursementAccount.dueDate = $('#dueDate').val();
		$scope.disbursementAccount.arrivalDate = $('#arrivalDate').val();
		$scope.disbursementAccount.sailedDate = $('#sailedDate').val();
		$scope.disbursementAccountingForm = disbursementAccountingForm;
		var errorMsg = '';
		if ($scope.disbursementAccount.disdisbursemnetDate == null || $scope.disbursementAccount.disdisbursemnetDate == '') {
			errorMsg += "<b>Disbursement Date-</b> Field is required!<br>";
		}
		/*
		 * if($scope.disbursementAccount.partyInvoiceDate==null ||
		 * $scope.disbursementAccount.partyInvoiceDate==''){ errorMsg+="<b>Party
		 * Invoice Date-</b> Field is required!<br>"; }
		 */
		if (new validationService().checkFormValidity($scope.disbursementAccountingForm) && errorMsg == '') {
			if ($stateParams.isedit == 'false') {
				if ($scope.files.length > 0) {

					var isExgRateValid = $scope.validateExchangeRate($scope.disbursementAccount);

					if (isExgRateValid) {
						if ($stateParams.isedit == 'false') {
							$scope.save();
						}
						if ($stateParams.isedit == 'true') {
							$scope.update();
						}
					} else {
						logger.logError($scope.logValidExgRateErrorMessage);
					}

				} else {
					logger.logError("Please Select the File and Click Plus Button");
				}
			} else {

				if ($scope.disbursementAccount.files.length > 0) {

					var isExgRateValid = $scope.validateExchangeRate($scope.disbursementAccount);

					if (isExgRateValid) {
						if ($stateParams.isedit == 'false') {
							$scope.save();
						}
						if ($stateParams.isedit == 'true') {
							$scope.update();
						}
					} else {
						logger.logError($scope.logValidExgRateErrorMessage);
					}

				} else {
					logger.logError("Please Select the File and Click Plus Button");
				}

			}
		} else {
			$('#savebt,#updatebt').attr('disabled', false);
			toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.disbursementAccountingForm.$validationSummary) + errorMsg, 5500, 'trustedHtml');
		}

	};

	$scope.save = function() {
		console.log("save");

		$scope.autoEntryCount = 0;
		$scope.autoEntryCountOpr = 0;
		$scope.creditCount = 0;
		$scope.oprCount = 0;

		// $scope.disbursementAccount.disdisbursemnetDate=$('#disdisbursemnetDate').val();
		$scope.disbursementAccount.partyInvoiceDate = $('#partyInvoiceDate').val();
		$scope.disbursementAccount.dueDate = $('#dueDate').val();
		$scope.disbursementAccount.arrivalDate = $('#arrivalDate').val();
		$scope.disbursementAccount.sailedDate = $('#sailedDate').val();
		if ($scope.disbursementAccount.credittables.length > 0) {
			$scope.selectcount = 0;

		} else {
			$scope.selectcount = 1;

		}
		console.log($scope.disbursementAccount);
		var autoCheck = false;


		angular.forEach($scope.disbursementAccount.credittables, function(value, key) {
			if (value.select == true) {
				$scope.selectcount++;
				$scope.creditCount++;
				if ($scope.disbursementAccount.supplierCode == 'VGLO0006' || $scope.disbursementAccount.supplierCode == 'VGLO0004') {
					if (value.autoEntry == '' || value.autoEntry == null || value.autoEntry == undefined) {
						$scope.autoEntryCount++;
					}
				}
			}
			if (value.autoEntry == 'Y') {
				if (value.vendorCode == null || value.vendorCode == '') {
					autoCheck = true;
				}
			}

		});
		var autoCheck1 = false;

		angular.forEach($scope.disbursementAccount.operationtables, function(value, key) {
			if (value.select == true) {
				$scope.selectcount++;
				$scope.oprCount++;
				if ($scope.disbursementAccount.supplierCode == 'VGLO0006' || $scope.disbursementAccount.supplierCode == 'VGLO0004') {
					if (value.autoEntryOpr == '' || value.autoEntryOpr == null || value.autoEntryOpr == undefined) {
						$scope.autoEntryCountOpr++;
					}
				}
			}
			if (value.autoEntryOpr == 'Y') {
				if (value.vendorCodeOpr == null || value.vendorCodeOpr == '') {
					autoCheck1 = true;
				}
			}
		});



		if ($scope.isEdit == "false") {
			if ($scope.selectcount > 0) {

				var yyyy = $scope.disbursementAccount.month;
				var yyyy1 = $scope.disbursementAccount.year;
				/*
				 * var alertmsg =
				 * $scope.checkValidation($scope.disbursementAccount);
				 * if($scope.checkundefined(alertmsg)) {
				 */

				$http.get('app/disbursementaccounting/checkagentinMSA?agent=' + $scope.disbursementAccount.supplierCode + "&companyCode=" + companyCode).success(function(datas) {

					console.log(datas);

					if (datas.status == 0) {
						if (($scope.creditCount > 0 && $scope.autoEntryCount == 0) || ($scope.oprCount > 0 && $scope.autoEntryCountOpr == 0)) {

							if ($scope.files.length > 0) {
								if (autoCheck == false && autoCheck1 == false) {

									$http.post('app/disbursementaccounting/save', $scope.disbursementAccount).success(function(result) {
										console.log("result:::::::save:::::::::::");
										console.log(result);

										if (result.success) {

											if ($scope.files.length > 0) {

												angular.forEach($scope.files, function(files, index) {
													var frmData = new FormData();
													//var code = result.disbursementAcctCode();
													frmData.append("file", files);
													frmData.append("disbursementId", result.disbursementAccountingList[0].disbursemnetCode);
													$.ajax({
														type: "POST",
														url: "app/disbursementaccounting/saveuploadfile",
														data: frmData,
														contentType: false,
														processData: false,
														success: function(results) {

															$http.get('app/disbursementaccounting/checkFileUpload?daCode=' + result.disbursementAccountingList[0].disbursemnetCode).success(function(datas) {

																if (datas.status > 0) {

																	logger.logSuccess("DA Saved Succesfully and Submit is Pending");
																	//$location.path('/transaction/accountpayables/disbursementaccountingt/list');
																	if ($stateParams.status === 'P') {
																		$state.go('app.finance.transaction.disbursementaccounting.mdaView', {
																			agentCode: $stateParams.supplierCode,
																			month: parseInt($stateParams.month),
																			year: parseInt($stateParams.year),
																			companyCode: $stateParams.companyCode,
																			companyName: $scope.companyShortName,
																			submitStatus: 'Pending',
																			status: $stateParams.status
																		});
																	} else if ($stateParams.status === 'A') {
																		$state.go('app.finance.transaction.disbursementaccounting.mdaView', {
																			agentCode: $stateParams.supplierCode,
																			month: parseInt($stateParams.month),
																			year: parseInt($stateParams.year),
																			companyCode: $stateParams.companyCode,
																			companyName: $scope.companyShortName,
																			submitStatus: 'Submitted',
																			status: $stateParams.status
																		});
																	} else if ($stateParams.status === 'add') {
																		$state.go('app.finance.transaction.disbursementaccounting.mdaAdd', {
																			agentCode: $stateParams.supplierCode,
																			month: parseInt($stateParams.month),
																			year: parseInt($stateParams.year),
																			companyCode: $stateParams.companyCode,
																			companyName: $scope.companyShortName
																		});
																	} else if ($stateParams.status === 'Pending') {
																		$state.go('app.finance.transaction.disbursementaccounting.mdaEdit', {
																			agentCode: $stateParams.supplierCode,
																			month: parseInt($stateParams.month),
																			year: parseInt($stateParams.year),
																			companyCode: $stateParams.companyCode,
																			companyName: $scope.companyShortName,
																			submitStatus: $stateParams.status
																		});
																	} else if ($stateParams.status === 'Submitted') {
																		$state.go('app.finance.transaction.disbursementaccounting.mdaEdit', {
																			agentCode: $stateParams.supplierCode,
																			month: parseInt($stateParams.month),
																			year: parseInt($stateParams.year),
																			companyCode: $stateParams.companyCode,
																			companyName: $scope.companyShortName,
																			submitStatus: $stateParams.status
																		});
																	}

																} else {

																	logger.logError("File Not Saved!");
																	/// $location.path('/transaction/accountpayables/disbursementaccountingt/list');
																}

															})

														}
													});
												});

											}





										}


									}).error(function(result) {
										console.log("data" + result);
									});
								} else {
									logger.logError("Please select vendor!");

								}
							}
							else {
								logger.logError("Please Upload File and then save!!");

							}

						} else {

							logger.logError("Please Select the Auto Entry..!");
						}



					}
					else {

						if ($scope.disbursementAccount.supplierCode != 'VSIM0001') {
							//                $http.get('app/disbursementaccounting/checkMsaForDisDate?agent=' + $scope.disbursementAccount.supplierCode + "&month=" + yyyy +"&year=" +yyyy1 + "&companyCode=" +$scope.disbursementAccount.companyCode).success(function(data){
							//                    console.log(data);
							//                   if(data.status != 1 && $scope.isEdit !='true')
							//                       {
							//                       logger.logError("Cannot save DA for the Year "+yyyy1 +" and month "+yyyy+", since MSA is not submitted for previous month.");
							//                       }
							//                   else{

							if (($scope.creditCount > 0 && $scope.autoEntryCount == 0) || ($scope.oprCount > 0 && $scope.autoEntryCountOpr == 0)) {

								if ($scope.files.length > 0) {
									if (autoCheck == false && autoCheck1 == false) {
										$http.post('app/disbursementaccounting/save', $scope.disbursementAccount).success(function(result) {
											console.log("result:::::::save:::::::::::");
											console.log(result);

											if (result.success) {

												if ($scope.files.length > 0) {

													angular.forEach($scope.files, function(files, index) {
														var frmData = new FormData();
														//var code = result.disbursementAcctCode();
														frmData.append("file", files);
														frmData.append("disbursementId", result.disbursementAccountingList[0].disbursemnetCode);
														$.ajax({
															type: "POST",
															url: "app/disbursementaccounting/saveuploadfile",
															data: frmData,
															contentType: false,
															processData: false,
															success: function(results) {

																$http.get('app/disbursementaccounting/checkFileUpload?daCode=' + result.disbursementAccountingList[0].disbursemnetCode).success(function(datas) {

																	if (datas.status > 0) {

																		logger.logSuccess("DA Saved Succesfully and Submit is Pending");
																		$location.path('/transaction/accountpayables/disbursementaccountingt/list');

																	} else {

																		logger.logError("File Not Saved!");
																		$location.path('/transaction/accountpayables/disbursementaccountingt/list');
																	}

																})


															}
														});
													});

												}
												/*logger.logSuccess("Saved Succesfully!");
												$location.path('/transaction/accountpayables/disbursementaccountingt/list');*/
											}

										}).error(function(result) {
											console.log("data" + result);
										});
									} else {
										logger.logError("Please Select Vendor..!");
									}
								}
								else {
									logger.logError("Please Upload File and then save!!");

								}
								/*
								  * if (result.disbursementAccountingList[0].message == '') {
								  * 
								  * if (result.disbursementAccountingList[0].disDupKey) { if
								  * ($scope.files.length > 0) {
								  * 
								  * angular.forEach($scope.files, function(files, index) {
								  * var frmData = new FormData(); frmData.append("file",
								  * files); frmData.append("disbursementId",
								  * result.disbursementAccountingList[0].disbursemnetCode);
								  * $.ajax({ type : "POST", url :
								  * "app/disbursementaccounting/saveuploadfile", data :
								  * frmData, contentType : false, processData : false,
								  * success : function(result) { } }); });
								  *  } logger.logSuccess("Saved Succesfully!");
								  * $location.path('/transaction/accountpayables/disbursementaccountingt/list'); }
								  * else {
								  * 
								  * logger.logError("Disbursement account has Already
								  * Exist!"); $('#savebt,#updatebt').attr('disabled', false); } }
								  * else {
								  * logger.logError(result.disbursementAccountingList[0].message);
								  * $('#savebt,#updatebt').attr('disabled', false); }
								  */
								/*
								 * if(result) { logger.logSuccess("Saved Succesfully!");
								 * $location.path('/transaction/accountpayables/disbursementaccountingt/list'); }
								 * else { logger.logError("Disbursement account has Already
								 * Exist!"); }
								 */
							} else {
								logger.logError("Please Select the Auto Entry..!");
							}


							//}
							//});
						}

						else {
							if ($scope.files.length > 0) {

								$http.post('app/disbursementaccounting/save', $scope.disbursementAccount).success(function(result) {
									console.log("result:::::::save:::::::::::");
									console.log(result);


									if (result.success) {

										if ($scope.files.length > 0) {

											angular.forEach($scope.files, function(files, index) {
												var frmData = new FormData();
												//var code = result.disbursementAcctCode();
												frmData.append("file", files);
												frmData.append("disbursementId", result.disbursementAccountingList[0].disbursemnetCode);
												$.ajax({
													type: "POST",
													url: "app/disbursementaccounting/saveuploadfile",
													data: frmData,
													contentType: false,
													processData: false,
													success: function(result) {

														$http.get('app/disbursementaccounting/checkFileUpload?daCode=' + result.disbursementAccountingList[0].disbursemnetCode).success(function(datas) {

															if (datas.status > 0) {

																logger.logSuccess("DA Saved Succesfully and Submit is Pending");
																$location.path('/transaction/accountpayables/disbursementaccountingt/list');

															} else {

																logger.logError("File Not Saved!");
																$location.path('/transaction/accountpayables/disbursementaccountingt/list');
															}

														})


													}
												});
											});

										}
										/*logger.logSuccess("Saved Succesfully!");
										$location.path('/transaction/accountpayables/disbursementaccountingt/list');*/
									}

								}).error(function(result) {
									console.log("data" + result);
								});
							}
							else {
								logger.logError("Please Upload File and then save!!");

							}
						}
					}

				});
				/*
				 * } else { logger.logError(alertmsg); }
				 */
			} else {
				logger.logError("Please select atleast one row!");
				$('#savebt,#updatebt').attr('disabled', false);

			}
		} else {

		}

	};







	$scope.update = function() {
		console.log("update");

		// $scope.disbursementAccount.disdisbursemnetDate=$('#disdisbursemnetDate').val();
		$scope.disbursementAccount.partyInvoiceDate = $('#partyInvoiceDate').val();
		$scope.disbursementAccount.dueDate = $('#dueDate').val();
		$scope.disbursementAccount.arrivalDate = $('#arrivalDate').val();
		$scope.disbursementAccount.sailedDate = $('#sailedDate').val();
		$scope.disbursementAccount.delDtlIds = list;
		console.log($scope.disbursementAccount);
		console.log($scope.disbursementAccount.delDtlIds);

		if ($scope.isEdit == "true") {
			/*
			 * var alertmsg =
			 * $scope.checkValidation($scope.disbursementAccount);
			 * if($scope.checkundefined(alertmsg)) {
			 */
			$http.post('app/disbursementaccounting/update', $scope.disbursementAccount).success(function(result) {
				console.log("result:::::::update::::::::::");
				console.log(result);
				if (result) {

					if ($scope.files.length > 0) {

						angular.forEach($scope.files, function(files, index) {
							var frmData = new FormData();
							frmData.append("file", files);
							frmData.append("disbursementId", $stateParams.disbursementAcctCode);
							$.ajax({
								type: "POST",
								url: "app/disbursementaccounting/saveuploadfile",
								data: frmData,
								contentType: false,
								processData: false,
								success: function(result) {

									$http.get('app/disbursementaccounting/checkFileUpload?daCode=' + $stateParams.disbursementAcctCode).success(function(datas) {

										if (datas.status > 0) {

											logger.logSuccess("DA Updated Succesfully. Submission is Pending");
											// ADDED BY SUGAND
											if ($stateParams.mdastatus === 'add') {
												$state.go('app.finance.transaction.disbursementaccounting.mdaAdd', {
													agentCode: $scope.disbursementAccount.supplierCode,
													month: $scope.disbursementAccount.month,
													year: $scope.disbursementAccount.year,
													companyCode: $scope.disbursementAccount.companyCode,
													companyName: $scope.companyShortName
												});
											} else if ($stateParams.mdastatus === 'Pending') {
												$state.go('app.finance.transaction.disbursementaccounting.mdaEdit', {
													agentCode: $scope.disbursementAccount.supplierCode,
													month: $scope.disbursementAccount.month,
													year: $scope.disbursementAccount.year,
													companyCode: $scope.disbursementAccount.companyCode,
													companyName: $scope.companyShortName,
													submitStatus: $stateParams.mdastatus
												});
											} else {
												$location.path('/transaction/accountpayables/disbursementaccountingt/list');
											}

										} else {

											logger.logError("File Not Saved!");
											// ADDED BY SUGAND
											if ($stateParams.mdastatus === 'add') {
												$state.go('app.finance.transaction.disbursementaccounting.mdaAdd', {
													agentCode: $scope.disbursementAccount.supplierCode,
													month: $scope.disbursementAccount.month,
													year: $scope.disbursementAccount.year,
													companyCode: $scope.disbursementAccount.companyCode,
													companyName: $scope.companyShortName
												});
											} else if ($stateParams.mdastatus === 'Pending') {
												$state.go('app.finance.transaction.disbursementaccounting.mdaEdit', {
													agentCode: $scope.disbursementAccount.supplierCode,
													month: $scope.disbursementAccount.month,
													year: $scope.disbursementAccount.year,
													companyCode: $scope.disbursementAccount.companyCode,
													companyName: $scope.companyShortName,
													submitStatus: $stateParams.mdastatus
												});
											} else {
												$location.path('/transaction/accountpayables/disbursementaccountingt/list');
											}
										}

									})



								}
							});
						});

					}
					logger.logSuccess("DA Updated Succesfully and Submit is Pending");
					//$location.path('/transaction/accountpayables/disbursementaccountingt/list');
					// ADDED BY SUGAND
					if ($stateParams.mdastatus === 'add') {
						$state.go('app.finance.transaction.disbursementaccounting.mdaAdd', {
							agentCode: $scope.disbursementAccount.supplierCode,
							month: $scope.disbursementAccount.month,
							year: $scope.disbursementAccount.year,
							companyCode: $scope.disbursementAccount.companyCode,
							companyName: $scope.companyShortName
						});
					} else if ($stateParams.mdastatus === 'Pending') {
						$state.go('app.finance.transaction.disbursementaccounting.mdaEdit', {
							agentCode: $scope.disbursementAccount.supplierCode,
							month: $scope.disbursementAccount.month,
							year: $scope.disbursementAccount.year,
							companyCode: $scope.disbursementAccount.companyCode,
							companyName: $scope.companyShortName,
							submitStatus: $stateParams.mdastatus
						});
					} else {
						$location.path('/transaction/accountpayables/disbursementaccountingt/list');
					}
				} else {
					logger.logError("Can't Update");
				}
			}).error(function(result) {
				console.log("data" + result);
			});
			/*
			 * } else { logger.logError(alertmsg); }
			 */
		} else {

		}

	};

	// ADDED BY SUG FOR TEST
	$scope.submitFinal1 = function(disbursementAccountingForm, disbursementAccount) {

		if ($stateParams.status === 'P') {
			$state.go('app.finance.transaction.disbursementaccounting.mdaView', {
				agentCode: $stateParams.supplierCode,
				month: parseInt($stateParams.month),
				year: parseInt($stateParams.year),
				companyCode: $stateParams.companyCode,
				companyName: $scope.companyShortName,
				submitStatus: 'Pending',
				status: $stateParams.status
			});
		} else if ($stateParams.status === 'A') {
			$state.go('app.finance.transaction.disbursementaccounting.mdaView', {
				agentCode: $stateParams.supplierCode,
				month: parseInt($stateParams.month),
				year: parseInt($stateParams.year),
				companyCode: $stateParams.companyCode,
				companyName: $scope.companyShortName,
				submitStatus: 'Submitted',
				status: $stateParams.status
			});
		} else if ($stateParams.status === 'add') {
			$state.go('app.finance.transaction.disbursementaccounting.mdaAdd', {
				agentCode: $stateParams.supplierCode,
				month: parseInt($stateParams.month),
				year: parseInt($stateParams.year),
				companyCode: $stateParams.companyCode,
				companyName: $scope.companyShortName
			});
		} else if ($stateParams.status === 'Pending') {
			$state.go('app.finance.transaction.disbursementaccounting.mdaEdit', {
				agentCode: $stateParams.supplierCode,
				month: parseInt($stateParams.month),
				year: parseInt($stateParams.year),
				companyCode: $stateParams.companyCode,
				companyName: $scope.companyShortName,
				submitStatus: $stateParams.status
			});
		} else if ($stateParams.status === 'Submitted') {
			$state.go('app.finance.transaction.disbursementaccounting.mdaEdit', {
				agentCode: $stateParams.supplierCode,
				month: parseInt($stateParams.month),
				year: parseInt($stateParams.year),
				companyCode: $stateParams.companyCode,
				companyName: $scope.companyShortName,
				submitStatus: $stateParams.status
			});
		}



	}

	$scope.submitFinal = function(disbursementAccountingForm, disbursementAccount) {






		// $scope.disbursementAccount.disdisbursemnetDate=$('#disdisbursemnetDate').val();
		/* $scope.disbursementAccount.partyInvoiceDate=$('#partyInvoiceDate').val(); */
		$scope.disbursementAccount.dueDate = $('#dueDate').val();
		$scope.disbursementAccount.arrivalDate = $('#arrivalDate').val();
		$scope.disbursementAccount.sailedDate = $('#sailedDate').val();
		$scope.disbursementAccountingForm = disbursementAccountingForm;
		var errorMsg = '';
		if ($scope.disbursementAccount.disdisbursemnetDate == null || $scope.disbursementAccount.disdisbursemnetDate == '') {
			errorMsg += "<b>Disbursement Date-</b> Field is required!<br>";
		}

		var vendorFlag = false;
		angular.forEach($scope.disbursementAccount.credittables, function(value, key) {
			if (value.select == true) {

				if (value.expenseType != 'EC005' && ($scope.disbursementAccount.supplierCode == 'VGLO0006' || $scope.disbursementAccount.supplierCode == 'VGLO0004')) {
					if (value.autoEntry == 'Y') {
						if (value.vendorCode == '' || value.vendorCode == null || value.vendorCode == undefined) {
							vendorFlag = true;
						}
					}
				}
				if ($scope.disbursementAccount.supplierCode == 'VGLO0006' || $scope.disbursementAccount.supplierCode == 'VGLO0004') {
					if (value.autoEntry == '' || value.autoEntry == null || value.autoEntry == undefined) {
						$scope.autoEntryCount++;
					}
				}

				$scope.selectcount++;
			}

		});

		angular.forEach($scope.disbursementAccount.operationtables, function(value, key) {
			if (value.select == true) {
				$scope.selectcount++;

				if ($scope.disbursementAccount.supplierCode == 'VGLO0006' || $scope.disbursementAccount.supplierCode == 'VGLO0004') {
					if (value.autoEntryOpr == 'Y') {
						if (value.vendorCodeOpr == '' || value.vendorCodeOpr == null || value.vendorCodeOpr == undefined) {

							vendorFlag = true;
						}
					}
				}
				if (value.autoEntryOpr == '' || value.autoEntryOpr == null || value.autoEntryOpr == undefined) {
					$scope.autoEntryCountOpr++;
				}

			}



		});



		/*
		 * if($scope.disbursementAccount.partyInvoiceDate==null ||
		 * $scope.disbursementAccount.partyInvoiceDate==''){ errorMsg+="<b>Party
		 * Invoice Date-</b> Field is required!<br>"; }
		 */
		if (new validationService().checkFormValidity($scope.disbursementAccountingForm) && errorMsg == '') {
			if ($stateParams.isedit == 'false') {

				if (vendorFlag == false) {

					if ($scope.files.length > 0) {

						var isExgRateValid = $scope.validateExchangeRate($scope.disbursementAccount);

						if (isExgRateValid) {
							if ($stateParams.isedit == 'false') {
								// $scope.finalSave();


								// $scope.finalSave();

								// ADDED BY SUGAND --- 




								var year = parseInt($scope.disbursementAccount.year);
								var agent = $scope.disbursementAccount.supplierCode;
								var month = parseInt($scope.disbursementAccount.month);
								var companyCode = $scope.disbursementAccount.companyCode;
								$http.get('app/disbursementaccounting/checkagentinMSA?agent=' + $scope.disbursementAccount.supplierCode + "&companyCode=" + companyCode).success(function(datas) {

									console.log(datas);
									if (datas.status == 0) {
										$scope.finalSave();
									} else {
										//                                         if(month!=null && year!=null && companyCode!=null && month!=undefined && year!=undefined && companyCode!=undefined && month!=NaN && year!=NaN && companyCode!=NaN) 
										//                                             {
										//                                         $http.get('app/disbursementaccounting/checkMsaForDisDate?agent=' + agent + "&month=" + month + "&year=" + year + "&companyCode=" +companyCode).success(function(data) {
										//                                             console.log(data);
										//                                             if (data.status == 0 && $stateParams.isedit == 'false' && agent != 'VSIM0001') {
										//                                                 logger.logError("Cannot submit DA for the Year " + year + " and month " + month + ", since MSA is not submitted for previous month.");
										//                                                 $scope.disbursementAccount.month = '';
										//                                                 $scope.disbursementAccount.year = '';
										//                                                 $('#savebt,#updatebt').attr('disabled', false);
										//
										//                                             } else if (data.status == 2 && $stateParams.isedit == 'false' && agent != 'VSIM0001') {
										//                                                 logger.logError("Cannot submit DA for the Year " + year + " and month " + month + ", since MSA is already submitted for the month.");
										//                                                 $scope.disbursementAccount.month = '';
										//                                                 $scope.disbursementAccount.year = '';
										//                                                 $('#savebt,#updatebt').attr('disabled', false);
										//                                             } else if (data.status == 3 && $stateParams.isedit == 'false' && agent != 'VSIM0001') {
										//                                                 logger.logError("Cannot submit DA for the Year " + year + ", since the selected year is older.");
										//                                                 $scope.disbursementAccount.month = '';
										//                                                 $scope.disbursementAccount.year = '';
										//                                                 $('#savebt,#updatebt').attr('disabled', false);
										//                                             } else if (data.status == 4 && $stateParams.isedit == 'false' && agent != 'VSIM0001') {
										//                                                 logger.logError("Please submit previous month MSA to proceed.");
										//                                                 $scope.disbursementAccount.month = '';
										//                                                 $scope.disbursementAccount.year = '';
										//                                                 $('#savebt,#updatebt').attr('disabled', false);
										//                                             } else {
										//                                                 $scope.finalSave();
										//                                             }
										//                                         }).error(function(data) {
										//                                         });
										//                                     }

										$scope.finalSave();
									}
								}).error(function(data) {
								});






								// END



							}
							if ($stateParams.isedit == 'true') {

								// ADDED BY SUGAND - AKHIL VARGHESE - E956 Raised Ticket - GFSTKT2811202262


								var year = parseInt($scope.disbursementAccount.year);
								var agent = $scope.disbursementAccount.supplierCode;
								var month = parseInt($scope.disbursementAccount.month);
								var companyCode = $scope.disbursementAccount.companyCode;
								$http.get('app/disbursementaccounting/checkagentinMSA?agent=' + $scope.disbursementAccount.supplierCode + "&companyCode=" + companyCode).success(function(datas) {

									console.log(datas);
									if (datas.status == 0) {
										$scope.finalUpdate();
									} else {
										//                                        if(month!=null && year!=null && companyCode!=null && month!=undefined && year!=undefined && companyCode!=undefined && month!=NaN && year!=NaN && companyCode!=NaN) 
										//                                            {
										//                                        $http.get('app/disbursementaccounting/checkMsaForDisDate?agent=' + agent + "&month=" + month + "&year=" + year + "&companyCode=" +companyCode).success(function(data) {
										//                                            console.log(data);
										//                                            if (data.status == 0 && $scope.isEdit == 'true' && agent != 'VSIM0001') {
										//                                                logger.logError("Cannot submit DA for the Year " + year + " and month " + month + ", since MSA is not submitted for previous month.");
										//                                                $scope.disbursementAccount.month = '';
										//                                                $scope.disbursementAccount.year = '';
										//                                                $('#savebt,#updatebt').attr('disabled', false);
										//
										//                                            } else if (data.status == 2 && $scope.isEdit == 'true' && agent != 'VSIM0001') {
										//                                                logger.logError("Cannot submit DA for the Year " + year + " and month " + month + ", since MSA is already submitted for the month.");
										//                                                $scope.disbursementAccount.month = '';
										//                                                $scope.disbursementAccount.year = '';
										//                                                $('#savebt,#updatebt').attr('disabled', false);
										//                                            } else if (data.status == 3 && $scope.isEdit == 'true' && agent != 'VSIM0001') {
										//                                                logger.logError("Cannot submit DA for the Year " + year + ", since the selected year is older.");
										//                                                $scope.disbursementAccount.month = '';
										//                                                $scope.disbursementAccount.year = '';
										//                                                $('#savebt,#updatebt').attr('disabled', false);
										//                                            } else if (data.status == 4 && $scope.isEdit == 'true' && agent != 'VSIM0001') {
										//                                                logger.logError("Please submit previous month MSA to proceed.");
										//                                                $scope.disbursementAccount.month = '';
										//                                                $scope.disbursementAccount.year = '';
										//                                                $('#savebt,#updatebt').attr('disabled', false);
										//                                            } else {
										//                                                $scope.finalUpdate();
										//                                            }
										//                                        }).error(function(data) {
										//                                        });
										//                                    }

										$scope.finalUpdate();
									}
								}).error(function(data) {
								});

								// END

							}
						} else {
							logger.logError($scope.logValidExgRateErrorMessage);

						}

					} else {
						logger.logError("Please Select the File and Click Plus Button");
					}
				} else {
					logger.logError("Please Select the Vendor");
				}

			} else {

				if (vendorFlag == false) {
					if ($scope.disbursementAccount.files.length > 0) {

						var isExgRateValid = $scope.validateExchangeRate($scope.disbursementAccount);

						if (isExgRateValid) {
							if ($stateParams.isedit == 'false') {
								// $scope.finalSave();

								// ADDED BY SUGAND --- 




								var year = parseInt($scope.disbursementAccount.year);
								var agent = $scope.disbursementAccount.supplierCode;
								var month = parseInt($scope.disbursementAccount.month);
								var companyCode = $scope.disbursementAccount.companyCode;
								$http.get('app/disbursementaccounting/checkagentinMSA?agent=' + $scope.disbursementAccount.supplierCode + "&companyCode=" + companyCode).success(function(datas) {

									console.log(datas);
									if (datas.status == 0) {
										$scope.finalSave();
									} else {
										//                                        if(month!=null && year!=null && companyCode!=null && month!=undefined && year!=undefined && companyCode!=undefined && month!=NaN && year!=NaN && companyCode!=NaN) 
										//                                            {
										//                                        $http.get('app/disbursementaccounting/checkMsaForDisDate?agent=' + agent + "&month=" + month + "&year=" + year + "&companyCode=" +companyCode).success(function(data) {
										//                                            console.log(data);
										//                                            if (data.status == 0 && $stateParams.isedit == 'false' && agent != 'VSIM0001') {
										//                                                logger.logError("Cannot submit DA for the Year " + year + " and month " + month + ", since MSA is not submitted for previous month.");
										//                                                $scope.disbursementAccount.month = '';
										//                                                $scope.disbursementAccount.year = '';
										//                                                $('#savebt,#updatebt').attr('disabled', false);
										//
										//                                            } else if (data.status == 2 && $stateParams.isedit == 'false' && agent != 'VSIM0001') {
										//                                                logger.logError("Cannot submit DA for the Year " + year + " and month " + month + ", since MSA is already submitted for the month.");
										//                                                $scope.disbursementAccount.month = '';
										//                                                $scope.disbursementAccount.year = '';
										//                                                $('#savebt,#updatebt').attr('disabled', false);
										//                                            } else if (data.status == 3 && $stateParams.isedit == 'false' && agent != 'VSIM0001') {
										//                                                logger.logError("Cannot submit DA for the Year " + year + ", since the selected year is older.");
										//                                                $scope.disbursementAccount.month = '';
										//                                                $scope.disbursementAccount.year = '';
										//                                                $('#savebt,#updatebt').attr('disabled', false);
										//                                            } else if (data.status == 4 && $stateParams.isedit == 'false' && agent != 'VSIM0001') {
										//                                                logger.logError("Please submit previous month MSA to proceed.");
										//                                                $scope.disbursementAccount.month = '';
										//                                                $scope.disbursementAccount.year = '';
										//                                                $('#savebt,#updatebt').attr('disabled', false);
										//                                            } else {
										//                                                $scope.finalSave();
										//                                            }
										//                                        }).error(function(data) {
										//                                        });
										//                                    }

										$scope.finalSave();
									}
								}).error(function(data) {
								});






								// END

							}
							if ($stateParams.isedit == 'true') {

								var year = parseInt($scope.disbursementAccount.year);
								var agent = $scope.disbursementAccount.supplierCode;
								var month = parseInt($scope.disbursementAccount.month);
								var companyCode = $scope.disbursementAccount.companyCode;
								$http.get('app/disbursementaccounting/checkagentinMSA?agent=' + $scope.disbursementAccount.supplierCode + "&companyCode=" + companyCode).success(function(datas) {

									console.log(datas);
									if (datas.status == 0) {
										$scope.finalUpdate();
									} else {
										//                                        if(month!=null && year!=null && companyCode!=null && month!=undefined && year!=undefined && companyCode!=undefined && month!=NaN && year!=NaN && companyCode!=NaN) 
										//                                            {
										//                                        $http.get('app/disbursementaccounting/checkMsaForDisDate?agent=' + agent + "&month=" + month + "&year=" + year + "&companyCode=" +companyCode).success(function(data) {
										//                                            console.log(data);
										//                                            if (data.status == 0 && $scope.isEdit == 'true' && agent != 'VSIM0001') {
										//                                                logger.logError("Cannot submit DA for the Year " + year + " and month " + month + ", since MSA is not submitted for previous month.");
										//                                                $scope.disbursementAccount.month = '';
										//                                                $scope.disbursementAccount.year = '';
										//                                                $('#savebt,#updatebt').attr('disabled', false);
										//
										//                                            } else if (data.status == 2 && $scope.isEdit == 'true' && agent != 'VSIM0001') {
										//                                                logger.logError("Cannot submit DA for the Year " + year + " and month " + month + ", since MSA is already submitted for the month.");
										//                                                $scope.disbursementAccount.month = '';
										//                                                $scope.disbursementAccount.year = '';
										//                                                $('#savebt,#updatebt').attr('disabled', false);
										//                                            } else if (data.status == 3 && $scope.isEdit == 'true' && agent != 'VSIM0001') {
										//                                                logger.logError("Cannot submit DA for the Year " + year + ", since the selected year is older.");
										//                                                $scope.disbursementAccount.month = '';
										//                                                $scope.disbursementAccount.year = '';
										//                                                $('#savebt,#updatebt').attr('disabled', false);
										//                                            } else if (data.status == 4 && $scope.isEdit == 'true' && agent != 'VSIM0001') {
										//                                                logger.logError("Please submit previous month MSA to proceed.");
										//                                                $scope.disbursementAccount.month = '';
										//                                                $scope.disbursementAccount.year = '';
										//                                                $('#savebt,#updatebt').attr('disabled', false);
										//                                            } else {
										//                                                $scope.finalUpdate();
										//                                            }
										//                                        }).error(function(data) {
										//                                        });
										//                                    }

										$scope.finalUpdate();

									}
								}).error(function(data) {
								});

							}
						} else {
							logger.logError($scope.logValidExgRateErrorMessage);
						}

					} else {
						logger.logError("Please Select the File and Click Plus Button");
					}
				} else {
					logger.logError("Please Select the Vendor");
				}

			}

		} else {
			$('#savebt,#updatebt').attr('disabled', false);
			toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.disbursementAccountingForm.$validationSummary) + errorMsg, 5500, 'trustedHtml');
		}

	};

	$scope.finalSave = function() {


		$scope.noInvoiceNumber = false;
		$scope.postponedchecked = false;

		for (var i = 0; i < $scope.disbursementAccount.credittables.length; i++) {
			if ($scope.disbursementAccount.credittables[i].select == true) {
				if ($scope.disbursementAccount.credittables[i].invoiceNo == undefined || $scope.disbursementAccount.credittables[i].invoiceNo == null || $scope.disbursementAccount.credittables[i].invoiceNo == '') {
					$scope.noInvoiceNumber = true;
				}
			}

		}

		for (var i = 0; i < $scope.disbursementAccount.credittables.length; i++) {
			if ($scope.disbursementAccount.credittables[i].postponed == true) {
				if ($scope.disbursementAccount.credittables[i].remarks == undefined || $scope.disbursementAccount.credittables[i].remarks == null || $scope.disbursementAccount.credittables[i].remarks == '') {
					$scope.postponedchecked = true;
				}
			}
		}

		for (var i = 0; i < $scope.disbursementAccount.operationtables.length; i++) {
			if ($scope.disbursementAccount.operationtables[i].postponed == true) {
				if ($scope.disbursementAccount.operationtables[i].remarksOpr == undefined || $scope.disbursementAccount.operationtables[i].remarksOpr == null || $scope.disbursementAccount.operationtables[i].remarksOpr == '') {
					$scope.postponedchecked = true;
				}
			}
		}

		if ($scope.noInvoiceNumber && $scope.postponedchecked) {
			logger.logError("Invoice Number is mandatory and Remarks is mandatory for the postponed rows");
			$('#savebt,#updatebt').attr('disabled', false);
		} else if ($scope.noInvoiceNumber && !$scope.postponedchecked) {
			logger.logError("Invoice Number is mandatory");
			$('#savebt,#updatebt').attr('disabled', false);
		} else if (!$scope.noInvoiceNumber && $scope.postponedchecked) {
			logger.logError("Remarks is mandatory for the postponed rows");
			$('#savebt,#updatebt').attr('disabled', false);
		}



		else {

			// ADDED BY SUGAND
			$scope.expAgency = 'EC005';

			$http.post('app/disbursementaccounting/getdisbursementExpList', $scope.expAgency).success(function(datas) {
				console.log("Pop up expense list");
				console.log(datas);
				$scope.expenseListPopup = datas.portExpList;



			}).error(function(data) {
			});

			var fullList = [];
			var fullOprList = [];
			$scope.pendingList = null;
			$scope.pendingOprList = null;

			var obj1111 = $filter('filter')($scope.disbursementAccount.credittables, {
				select: false,
				postponed: false
			}, true);

			if (obj1111 != undefined) {
				if (obj1111.length > 0) {
					fullList = obj1111;
				}
			}




			var obj1 = $filter('filter')($scope.disbursementAccount.operationtables, {
				select: false,
				postponed: false
			}, true);

			var obj2 = $filter('filter')($scope.disbursementAccount.operationtables, {
				select: "",
				postponed: false
			}, true);

			for (var i in obj2) {
				obj1.push(obj2[i]);
			}

			if (obj1 != undefined) {
				if (obj1.length > 0) {
					fullOprList = obj1;
				}
			}

			$scope.pendingList = fullList;
			$scope.pendingOprList = fullOprList;


			if (fullList.length > 0) {
				ngDialog.close();
				ngDialog.open({
					template: 'daPendingPopUp',
					scope: $scope
				});
			} else {
				$scope.finalSaveOriginal();
			}



			console.log("Submit Call Completed");

			// END
		}


	}

	$scope.finalSaveOriginal = function() {
		console.log("save");
		ngDialog.close();
		$('#savebt,#updatebt').attr('disabled', true);
		// $scope.disbursementAccount.disdisbursemnetDate=$('#disdisbursemnetDate').val();
		$scope.disbursementAccount.partyInvoiceDate = $('#partyInvoiceDate').val();
		$scope.disbursementAccount.dueDate = $('#dueDate').val();
		$scope.disbursementAccount.arrivalDate = $('#arrivalDate').val();
		$scope.disbursementAccount.sailedDate = $('#sailedDate').val();

		console.log($scope.disbursementAccount);
		$scope.selectcount = 0;
		$scope.autoEntryCount = 0;
		$scope.autoEntryCountOpr = 0;
		$scope.creditCount = 0;
		$scope.oprCount = 0;
		$scope.amountChecked = true;

		if ($scope.disbursementAccount.credittables.length > 0) {
			$scope.selectcount = 0;

		} else {
			$scope.selectcount = 1;

		}
		console.log($scope.disbursementAccount);


		angular.forEach($scope.disbursementAccount.credittables, function(value, key) {
			if (value.select == true) {
				$scope.selectcount++;
				$scope.creditCount++;
				if ($scope.disbursementAccount.supplierCode == 'VGLO0006' || $scope.disbursementAccount.supplierCode == 'VGLO0004') {
					if (value.autoEntry == '' || value.autoEntry == null || value.autoEntry == undefined) {
						$scope.autoEntryCount++;
					}
				}

				// NEWLY ADDED BY SUGAND & SUNDAR (MSA APRIL 2024)

				if ((value.actualtcAmount < 1 && value.actualtcAmount > 0) || (value.actualbcAmount < 1 && value.actualbcAmount > 0)) {
					if (value.actualtcAmount > 0 && value.actualbcAmount > 0) {
						if ($scope.amountChecked) {
							$scope.amountChecked = true;
						}
					} else {
						$scope.amountChecked = false;
					}
				} else {
					if (parseInt(value.actualtcAmount) > 0 && parseInt(value.actualbcAmount) > 0) {
						if ($scope.amountChecked) {
							$scope.amountChecked = true;
						}
					} else {
						$scope.amountChecked = false;
					}
				}

				// END

			}

		});

		angular.forEach($scope.disbursementAccount.operationtables, function(value, key) {
			if (value.select == true) {
				$scope.selectcount++;
				$scope.oprCount++;
				if ($scope.disbursementAccount.supplierCode == 'VGLO0006' || $scope.disbursementAccount.supplierCode == 'VGLO0004') {
					if (value.autoEntryOpr == '' || value.autoEntryOpr == null || value.autoEntryOpr == undefined) {
						$scope.autoEntryCountOpr++;
					}
				}

				// NEWLY ADDED BY SUGAND
				//                if(parseInt(value.actualtcAmountOpr)>0 && parseInt(value.actualbcAmountOpr)>0){
				//                    
				//                    if($scope.amountChecked){
				//                        $scope.amountChecked = true;
				//                    }
				//                }else{
				//                    $scope.amountChecked = false;
				//                }

				// END
			}

		});

		if ($scope.isEdit == "false") {
			if ($scope.selectcount > 0) {
				if ($scope.amountChecked) {


					/*
					 * var alertmsg =
					 * $scope.checkValidation($scope.disbursementAccount);
					 * if($scope.checkundefined(alertmsg)) {
					 */
					$scope.postponedchecked = false;

					for (var i = 0; i < $scope.disbursementAccount.credittables.length; i++) {
						if ($scope.disbursementAccount.credittables[i].postponed == true) {
							if ($scope.disbursementAccount.credittables[i].remarks == undefined || $scope.disbursementAccount.credittables[i].remarks == null || $scope.disbursementAccount.credittables[i].remarks == '') {
								$scope.postponedchecked = true;
							}
						}
					}

					for (var i = 0; i < $scope.disbursementAccount.operationtables.length; i++) {
						if ($scope.disbursementAccount.operationtables[i].postponed == true) {
							if ($scope.disbursementAccount.operationtables[i].remarksOpr == undefined || $scope.disbursementAccount.operationtables[i].remarksOpr == null || $scope.disbursementAccount.operationtables[i].remarksOpr == '') {
								$scope.postponedchecked = true;
							}
						}
					}


					if ($scope.postponedchecked) {
						logger.logError("Remarks should not empty for the selected postponed row");
					}

					else if (($scope.creditCount > 0 && $scope.autoEntryCount == 0) || ($scope.oprCount > 0 && $scope.autoEntryCountOpr == 0)) {
						$scope.disbursementAccount.editFlag = false;
						$http.post('app/disbursementaccounting/finalSave', $scope.disbursementAccount).success(function(result) {
							console.log("result:::::::save:::::::::::");
							console.log(result);
							if (result.disbursementAccountingList[0].message == '') {
								if (result.disbursementAccountingList[0].disDupKey) {
									if ($scope.files.length > 0) {

										angular.forEach($scope.files, function(files, index) {
											var frmData = new FormData();
											frmData.append("file", files);
											frmData.append("disbursementId", result.disbursementAccountingList[0].disbursemnetCode);
											$.ajax({
												type: "POST",
												url: "app/disbursementaccounting/saveuploadfile",
												data: frmData,
												contentType: false,
												processData: false,
												success: function(results) {

													$http.get('app/disbursementaccounting/checkFileUpload?daCode=' + result.disbursementAccountingList[0].disbursemnetCode).success(function(datas) {

														if (datas.status > 0) {

															logger.logSuccess("Submitted Successfully");
															if ($stateParams.status === 'P') {
																$state.go('app.finance.transaction.disbursementaccounting.mdaView', {
																	agentCode: $stateParams.supplierCode,
																	month: parseInt($stateParams.month),
																	year: parseInt($stateParams.year),
																	companyCode: $stateParams.companyCode,
																	companyName: $scope.companyShortName,
																	submitStatus: 'Pending',
																	status: $stateParams.status
																});
															} else if ($stateParams.status === 'A') {
																$state.go('app.finance.transaction.disbursementaccounting.mdaView', {
																	agentCode: $stateParams.supplierCode,
																	month: parseInt($stateParams.month),
																	year: parseInt($stateParams.year),
																	companyCode: $stateParams.companyCode,
																	companyName: $scope.companyShortName,
																	submitStatus: 'Submitted',
																	status: $stateParams.status
																});
															} else if ($stateParams.status === 'add') {
																$state.go('app.finance.transaction.disbursementaccounting.mdaAdd', {
																	agentCode: $stateParams.supplierCode,
																	month: parseInt($stateParams.month),
																	year: parseInt($stateParams.year),
																	companyCode: $stateParams.companyCode,
																	companyName: $scope.companyShortName
																});
															} else if ($stateParams.status === 'Pending') {
																$state.go('app.finance.transaction.disbursementaccounting.mdaEdit', {
																	agentCode: $stateParams.supplierCode,
																	month: parseInt($stateParams.month),
																	year: parseInt($stateParams.year),
																	companyCode: $stateParams.companyCode,
																	companyName: $scope.companyShortName,
																	submitStatus: $stateParams.status
																});
															} else if ($stateParams.status === 'Submitted') {
																$state.go('app.finance.transaction.disbursementaccounting.mdaEdit', {
																	agentCode: $stateParams.supplierCode,
																	month: parseInt($stateParams.month),
																	year: parseInt($stateParams.year),
																	companyCode: $stateParams.companyCode,
																	companyName: $scope.companyShortName,
																	submitStatus: $stateParams.status
																});
															}
															//     $location.path('/transaction/accountpayables/disbursementaccountingt/list');

														} else {

															logger.logError("File Not Saved!");
															//    $location.path('/transaction/accountpayables/disbursementaccountingt/list');
														}

													})


												}
											});
										});

									}

									//   logger.logSuccess("Submitted Succesfully!");     


									if ($scope.disbursementAccount.supplierCode == 'VGLO0006' || $scope.disbursementAccount.supplierCode == 'VGLO0004') {
										if (result.disbursementAccountingList[0].debitNoteNumber != null
											&& result.disbursementAccountingList[0].debitNoteNumber != undefined
											&& result.disbursementAccountingList[0].debitNoteNumber != "") {

											var url = 'app/purchaseCreditNote/print?creditCode=' + result.disbursementAccountingList[0].debitNoteNumber;
											var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
											wnd.print();

										}
										else {
											logger.logError("Purchase Credit Note not generated.. Due to Expense Total Amount 0 or ExpenseType not selected !");
										}

									} else {
										$location.path('/transaction/accountpayables/disbursementaccountingt/list');
									}





								} else {
									logger.logError("Disbursement account has Already Exist!");
									$('#savebt,#updatebt').attr('disabled', false);
								}
							} else {
								logger.logError(result.disbursementAccountingList[0].message);
								$('#savebt,#updatebt').attr('disabled', false);
							}
							/*
							 * if(result) { logger.logSuccess("Saved Succesfully!");
							 * $location.path('/transaction/accountpayables/disbursementaccountingt/list'); }
							 * else { logger.logError("Disbursement account has Already
							 * Exist!"); }
							 */
						}).error(function(result) {
							console.log("data" + result);
						});
						/*
						 * } else { logger.logError(alertmsg); }
						 */
					} else {
						logger.logError("Please select Auto Entry..!");
					}
				} else {
					logger.logError("Actual amount should not be zero for the selected row");
				}
			} else {
				logger.logError("Please select atleast one row!");
				$('#savebt,#updatebt').attr('disabled', false);

			}
		} else {
		}

	};
	//    
	//    $scope.callDialog = function($scope, debitNoteNo, $http, ngDialog, logger, $injector, sharedProperties, toaster, $rootScope) {
	//
	//      ngDialog.open({
	//      scope: $scope,
	////      template : 'views/finance/controlscreen/claimapprovermapping/claimapprovermappingEdit',
	//     
	////      template: 'views/finance/transaction/accountpayables/DebitNoteEditfromDA',
	//
	//      template: 'debitNote',
	//      controller: $controller('debitNoteViewCtrl', {
	//          $scope: $scope,
	//          debitNoteNo: debitNoteNo,
	//          $http:$http,
	//          ngDialog:ngDialog,
	//          logger:logger,
	//          $injector:$injector, 
	//          sharedProperties:sharedProperties, 
	//          toaster:toaster,
	//          $rootScope:$rootScope,
	//          validationService:validationService
	//      }),
	//      className: 'ngdialog-theme-plain',
	//      showClose: false,
	//      closeByDocument: false,
	//      closeByEscape: false,
	//      preCloseCallback : $scope.getList                       
	//      
	//      
	//      });
	//    }

	$scope.finalUpdate = function() {

		$scope.noInvoiceNumber = false;
		$scope.postponedchecked = false;

		for (var i = 0; i < $scope.disbursementAccount.credittables.length; i++) {
			if ($scope.disbursementAccount.credittables[i].select == true) {
				if ($scope.disbursementAccount.credittables[i].invoiceNo == undefined || $scope.disbursementAccount.credittables[i].invoiceNo == null || $scope.disbursementAccount.credittables[i].invoiceNo == '') {
					$scope.noInvoiceNumber = true;
				}
			}

		}

		for (var i = 0; i < $scope.disbursementAccount.credittables.length; i++) {
			if ($scope.disbursementAccount.credittables[i].postponed == true) {
				if ($scope.disbursementAccount.credittables[i].remarks == undefined || $scope.disbursementAccount.credittables[i].remarks == null || $scope.disbursementAccount.credittables[i].remarks == '') {
					$scope.postponedchecked = true;
				}
			}
		}

		for (var i = 0; i < $scope.disbursementAccount.operationtables.length; i++) {
			if ($scope.disbursementAccount.operationtables[i].postponed == true) {
				if ($scope.disbursementAccount.operationtables[i].remarksOpr == undefined || $scope.disbursementAccount.operationtables[i].remarksOpr == null || $scope.disbursementAccount.operationtables[i].remarksOpr == '') {
					$scope.postponedchecked = true;
				}
			}
		}

		if ($scope.noInvoiceNumber && $scope.postponedchecked) {
			logger.logError("Invoice Number is mandatory and Remarks is mandatory for the postponed rows");
			$('#savebt,#updatebt').attr('disabled', false);
		} else if ($scope.noInvoiceNumber && !$scope.postponedchecked) {
			logger.logError("Invoice Number is mandatory");
			$('#savebt,#updatebt').attr('disabled', false);
		} else if (!$scope.noInvoiceNumber && $scope.postponedchecked) {
			logger.logError("Remarks is mandatory for the postponed rows");
			$('#savebt,#updatebt').attr('disabled', false);
		}

		else {
			// ADDED BY SUGAND
			$scope.expAgency = 'EC005';

			$http.post('app/disbursementaccounting/getdisbursementExpList', $scope.expAgency).success(function(datas) {
				console.log("Pop up expense list");
				console.log(datas);
				$scope.expenseListPopup = datas.portExpList;



			}).error(function(data) {
			});

			var fullList = [];
			var fullOprList = [];
			$scope.pendingList = null;
			$scope.pendingOprList = null;

			var obj1111 = $filter('filter')($scope.disbursementAccount.credittables, {
				select: false,
				postponed: false
			}, true);

			if (obj1111 != undefined) {
				if (obj1111.length > 0) {
					fullList = obj1111;
				}
			}




			var obj1 = $filter('filter')($scope.disbursementAccount.operationtables, {
				select: false,
				postponed: false
			}, true);

			var obj2 = $filter('filter')($scope.disbursementAccount.operationtables, {
				select: "",
				postponed: false
			}, true);

			for (var i in obj2) {
				obj1.push(obj2[i]);
			}



			if (obj1 != undefined) {
				if (obj1.length > 0) {
					fullOprList = obj1;
				}
			}

			$scope.pendingList = fullList;
			$scope.pendingOprList = fullOprList;


			if (fullList.length > 0) {
				ngDialog.close();
				ngDialog.open({
					template: 'daPendingPopUpEdit',
					scope: $scope
				});
			} else {
				$scope.finalUpdateOriginal();
			}



			console.log("Edit Submit Call Completed");


			// END
		}



	}

	$scope.finalUpdateOriginal = function() {
		console.log("update");
		ngDialog.close();
		$('#savebt,#updatebt').attr('disabled', true);
		// $scope.disbursementAccount.disdisbursemnetDate=$('#disdisbursemnetDate').val();
		$scope.disbursementAccount.partyInvoiceDate = $('#partyInvoiceDate').val();
		$scope.disbursementAccount.dueDate = $('#dueDate').val();
		$scope.disbursementAccount.arrivalDate = $('#arrivalDate').val();
		$scope.disbursementAccount.sailedDate = $('#sailedDate').val();
		$scope.disbursementAccount.delDtlIds = list;
		console.log($scope.disbursementAccount);
		console.log($scope.disbursementAccount.delDtlIds);

		if ($scope.isEdit == "true") {
			/*
			 * var alertmsg =
			 * $scope.checkValidation($scope.disbursementAccount);
			 * if($scope.checkundefined(alertmsg)) {
			 */


			// ADDED BY SUGAND

			$scope.selectsubmitcount = 0;
			$scope.amountChecked = true;

			if ($scope.disbursementAccount.credittables.length > 0) {
				$scope.selectsubmitcount = 0;

			} else {
				$scope.selectsubmitcount = 1;

			}

			angular.forEach($scope.disbursementAccount.credittables, function(value, key) {
				if (value.select == true) {
					$scope.selectsubmitcount++;

					// NEWLY ADDED BY SUGAND & SUNDAR (MSA APRIL 2024)

					if ((value.actualtcAmount < 1 && value.actualtcAmount > 0) || (value.actualbcAmount < 1 && value.actualbcAmount > 0)) {
						if (value.actualtcAmount > 0 && value.actualbcAmount > 0) {
							if ($scope.amountChecked) {
								$scope.amountChecked = true;
							}
						} else {
							$scope.amountChecked = false;
						}
					} else {
						if (parseInt(value.actualtcAmount) > 0 && parseInt(value.actualbcAmount) > 0) {
							if ($scope.amountChecked) {
								$scope.amountChecked = true;
							}
						} else {
							$scope.amountChecked = false;
						}
					}

					// END

				}

			});

			angular.forEach($scope.disbursementAccount.operationtables, function(value, key) {
				if (value.select == true) {
					$scope.selectsubmitcount++;
					/* if(parseInt(value.actualtcAmountOpr)>0 && parseInt(value.actualbcAmountOpr)>0){
					    
						 if($scope.amountChecked){
							 $scope.amountChecked = true;
						 }
					 }else{
						 $scope.amountChecked = false;
					 }*/


				}

			});

			if ($scope.selectsubmitcount > 0) {
				if ($scope.amountChecked) {




					//OLD CODE STARTS HERE
					$scope.disbursementAccount.editFlag = true;
					$http.post('app/disbursementaccounting/finalUpdate', $scope.disbursementAccount).success(function(result) {
						console.log("result:::::::update::::::::::");
						console.log(result);
						if (result) {

							if ($scope.files.length > 0) {

								angular.forEach($scope.files, function(files, index) {
									var frmData = new FormData();
									frmData.append("file", files);
									frmData.append("disbursementId", $stateParams.disbursementAcctCode);
									$.ajax({
										type: "POST",
										url: "app/disbursementaccounting/saveuploadfile",
										data: frmData,
										contentType: false,
										processData: false,
										success: function(result) {

											$http.get('app/disbursementaccounting/checkFileUpload?daCode=' + $stateParams.disbursementAcctCode).success(function(datas) {

												if (datas.status > 0) {

													logger.logSuccess("Submitted Succesfully");
													//     $location.path('/transaction/accountpayables/disbursementaccountingt/list');

												} else {

													logger.logError("File Not Saved!");
													//    $location.path('/transaction/accountpayables/disbursementaccountingt/list');
												}

											})



										}
									});
								});

							}
							logger.logSuccess("Submitted Succesfully!");
							//$location.path('/transaction/accountpayables/disbursementaccountingt/list');

							// ADDED BY SUGAND
							if ($stateParams.mdastatus === 'add') {
								$state.go('app.finance.transaction.disbursementaccounting.mdaAdd', {
									agentCode: $scope.disbursementAccount.supplierCode,
									month: $scope.disbursementAccount.month,
									year: $scope.disbursementAccount.year,
									companyCode: $scope.disbursementAccount.companyCode,
									companyName: $scope.companyShortName
								});
							} else if ($stateParams.mdastatus === 'Pending') {
								$state.go('app.finance.transaction.disbursementaccounting.mdaEdit', {
									agentCode: $scope.disbursementAccount.supplierCode,
									month: $scope.disbursementAccount.month,
									year: $scope.disbursementAccount.year,
									companyCode: $scope.disbursementAccount.companyCode,
									companyName: $scope.companyShortName,
									submitStatus: $stateParams.mdastatus
								});
							} else {
								$location.path('/transaction/accountpayables/disbursementaccountingt/list');
							}

							if ($scope.disbursementAccount.supplierCode == 'VGLO0006' || $scope.disbursementAccount.supplierCode == 'VGLO0004') {
								if (result.disbursementAccountingList[0].debitNoteNumber != null
									&& result.disbursementAccountingList[0].debitNoteNumber != undefined
									&& result.disbursementAccountingList[0].debitNoteNumber != "") {

									var url = 'app/debitnote/print?debitNoteNo=' + result.disbursementAccountingList[0].debitNoteNumber;
									var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
									wnd.print();
									//                                  $scope.callDialog($scope, result.disbursementAccountingList[0].debitNoteNumber, $http, ngDialog, logger, $injector, sharedProperties,
									//                                          toaster, $rootScope);                               
								}
								else {
									logger.logError("Debit Note not generated.. Cause  Expense Total Amount 0 or ExpenseType not selected !");

								}
							} else {
								//$location.path('/transaction/accountpayables/disbursementaccountingt/list');


								// ADDED BY SUGAND
								if ($stateParams.mdastatus === 'add') {
									$state.go('app.finance.transaction.disbursementaccounting.mdaAdd', {
										agentCode: $scope.disbursementAccount.supplierCode,
										month: $scope.disbursementAccount.month,
										year: $scope.disbursementAccount.year,
										companyCode: $scope.disbursementAccount.companyCode,
										companyName: $scope.companyShortName
									});
								} else if ($stateParams.mdastatus === 'Pending') {
									$state.go('app.finance.transaction.disbursementaccounting.mdaEdit', {
										agentCode: $scope.disbursementAccount.supplierCode,
										month: $scope.disbursementAccount.month,
										year: $scope.disbursementAccount.year,
										companyCode: $scope.disbursementAccount.companyCode,
										companyName: $scope.companyShortName,
										submitStatus: $stateParams.mdastatus
									});
								} else {
									$location.path('/transaction/accountpayables/disbursementaccountingt/list');
								}



							}
						} else {
							logger.logError("Can't Update");
							$('#savebt,#updatebt').attr('disabled', false);
						}
					}).error(function(result) {
						console.log("data" + result);
					});
				} else {
					logger.logError("Actual amount should not be zero for the selected row");
					$('#savebt,#updatebt').attr('disabled', false);
				}

			} else {
				logger.logError("Please select atleast one row!");
				$('#savebt,#updatebt').attr('disabled', false);

			}

			//END



			/*
			 * } else { logger.logError(alertmsg); }
			 */
		} else {

		}

	};



	/*  $scope.updateuploadfile = function() {
		  console.log("updateuploadfile");
		  
		 
		  if ($scope.isEdit == "false") {
			  
		    
  
			 if ($scope.files.length > 0) {
  
						  angular.forEach($scope.files, function(files, index) {
							  var frmData = new FormData();
							  frmData.append("file", files);
							  frmData.append("disbursementId", $stateParams.disbursementAcctCode);
							  $.ajax({
								  type : "POST",
								  url : "app/disbursementaccounting/saveuploadfile",
								  data : frmData,
								  contentType : false,
								  processData : false,
								  success : function(result) {
								  }
							  });
						  });
  
	  
	  
	  
	  
	  
	  
	  
	  /*
	   * $scope.checkValidation = function(disbursementAccount) { var alertmsg = "<ui><h4>Please
	   * fill the required fields</h4>"; var msg = "";
	   * angular.forEach(disbursementAccount.credittables, function(row, index) {
	   * if (row.select == true) {
	   * 
	   * if ($scope.checkundefined(row.actualtcAmount) && row.actualtcAmount != 0) {
	   * msg = msg + "<li> Row :" + (index + 1) + "# TC Amount :Field is
	   * required.</li>"; }else if($scope.checkundefined(row.actualbcAmount) &&
	   * row.actualbcAmount != 0){ msg = msg + "<li> Row :" + (index + 1) + "# BC
	   * Amount :Field is required.</li>"; } } });
	   * 
	   * alertmsg = alertmsg + msg + "</ui>"; if ($scope.checkundefined(msg)) {
	   * return ''; } else { return alertmsg; } }
	   */

	// debit note number print ...........



	$scope.exportExcel = function() {

		$http.post('app/disbursementaccounting/excelExport', $scope.disbursementAccount).success(function(data) {
			if (data.success == true) {
				$("#disAcctExport").bind('click', function() {
				});
				$('#disAcctExport').simulateClick('click');
				logger.logSuccess("Exported successfully!");
			} else {
				logger.logError("Failed to Export!..");
			}

		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});

	};





	/**
	 * validate Exchange Rate on Save
	 */
	$scope.logValidExgRateErrorMessage = "";

	$scope.validateExchangeRate = function(disbursementAccount) {

		var HdrLogErrMessage = "", DtlLogErrMessage = "", loggerMsg = "", isFlag = true;
		if (parseFloat(disbursementAccount.exchangeRate) < $scope.fromCurrency || parseFloat(disbursementAccount.exchangeRate) > $scope.toCurrency) {
			HdrLogErrMessage = "Header: Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency + "<br><br>";
			disbursementAccount.exchangeRate = 0;
			isFlag = false;

		}
		var disDtlLength = disbursementAccount.credittables.length;
		if (disDtlLength > 0) {
			angular.forEach(disbursementAccount.credittables, function(row, index) {
				if (row.daCode == '') {
					if (parseFloat(row.exchangeRate) < $scope.fromCurrency || parseFloat(row.exchangeRate) > $scope.toCurrency) {
						if (DtlLogErrMessage == "") {
							DtlLogErrMessage = "Row " + row.siNo + " : Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency + "<br>";

							row.exchangeRate = 0;

						} else {
							DtlLogErrMessage += "Row " + row.siNo + " : Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency;

							row.exchangeRate = 0;
						}
					}
				}
			});
			loggerMsg = HdrLogErrMessage + DtlLogErrMessage;
			if (loggerMsg != "") {
				isFlag = false;
				$scope.logValidExgRateErrorMessage = loggerMsg;
			}
		}

		return isFlag;
	}

	$scope.arrEdit = false;
	$scope.editDisbursementAcct = function() {

		$scope.operation = $stateParams.operation;

		if ($scope.operation == 'view') {
			$rootScope.view = true;
		} else {
			$rootScope.view = false;
		}

		if ($stateParams.disbursementAcctCode == undefined || $stateParams.disbursementAcctCode == null || $stateParams.disbursementAcctCode == "") {

			$stateParams.disbursementAcctCode = $location.search().disbursementAcctCode
		}

		if ($stateParams.isedit == undefined || $stateParams.isedit == null || $stateParams.isedit == "") {

			$stateParams.isedit = $location.search().isedit
		}
		if ($stateParams.isview == undefined || $stateParams.isview == null || $stateParams.isview == "") {

			$rootScope.view = false;
			$stateParams.isview = $location.search().isview
		}
		/*
		 * if ($stateParams.isview == 'true') {
		 * 
		 * }else{
		 */

		if ($stateParams.isedit == 'true') {

			$http.post('app/disbursementaccounting/edit', $stateParams.disbursementAcctCode).success(function(data) {
				console.log("edit********************************8");
				console.log(data);

				$stateParams.vesselCode = data.vesselCode;
				$stateParams.voyage = data.voyageNo;
				$scope.editSupplierCode = data.supplierCode;
				$scope.editCurrencyCode = data.currencyCode;
				$scope.editExchangeRate = data.exchangeRate;
				$scope.disbursementAccount = data;
				$scope.calculateTotalAmount($scope.disbursementAccount.credittables);
				//ADDED BY SUGAND - DA RELATED CHANGES
				$scope.calculateTotalAgencyAmount($scope.disbursementAccount.credittables);
				// END
				$scope.calculategst();
				$scope.editPort = data.portCode;
				$scope.disbursementAccount.operationtables = data.operationtables;
				//$scope.calculateTotalAmountOpr($scope.disbursementAccount.operationtables);
				$scope.calculateTotalAgencyAmountOpr($scope.disbursementAccount.operationtables);
				$scope.enableTaxComponent();
				$scope.tempList1 = data.credittables;
				$scope.tempListOpr = data.operationtables;
				var DATemp = [];
				DATemp = $scope.disbursementAccount.credittables;
				for (var i = 0; i < DATemp.length; i++) {
					$scope.disbursementAccount.credittables[i]['isDisabled'] = true;
				}
				angular.forEach($scope.disbursementAccount.credittables, function(row, index) {

					for (var i = 0; i < $scope.disbursementAccount.credittables.length; i++) {
						$scope.disbursementAccount.credittables[i].rowDisabled = false;
						if ($scope.tempList != null && $scope.tempList != 0) {
							for (var j = 0; j < $scope.tempList.length; j++) {

								if ($scope.disbursementAccount.credittables[i].expense == $scope.tempList[j].expense && $scope.disbursementAccount.credittables[i].expenseType == $scope.tempList[j].expenseType) {
									$scope.disbursementAccount.credittables[i].rowDisabled = true;
									$scope.disbursementAccount.credittables[i].remarks = $scope.disbursementAccount.credittables[i].remarks;
									console.log("coming status")

								}
							}
						}
					}
					$http.get('app/disbursementaccounting/getdebitNoteNo?voyageNo=' + $scope.disbursementAccount.voyageNo
						+ "&vessel=" + $scope.disbursementAccount.vesselCode + "&port=" + $scope.disbursementAccount.portCode
						+ "&expense=" + $scope.disbursementAccount.credittables[index].expense
						+ "&DAnum=" + $stateParams.disbursementAcctCode).
						success(function(data) {
							//                    $scope.debitNoteNumber123 = data.debitNoteNumber;
							$scope.disbursementAccount.credittables[index].debitNoteNumber = data.debitNoteNumber;

						});
				})


				angular.forEach($scope.disbursementAccount.operationtables, function(row, index) {

					$http.get('app/disbursementaccounting/getdebitNoteNo?voyageNo=' + $scope.disbursementAccount.voyageNo
						+ "&vessel=" + $scope.disbursementAccount.vesselCode + "&port=" + $scope.disbursementAccount.portCode
						+ "&expense=" + $scope.disbursementAccount.operationtables[index].expenseOpr
						+ "&DAnum=" + $stateParams.disbursementAcctCode).
						success(function(data) {
							$scope.debitNoteNumber123 = data.debitNoteNumber;
							$scope.disbursementAccount.operationtables[index].debitNoteNumberopr = data.debitNoteNumber;

						});
				});



			}).error(function(data) {
			});

		}
	}
	$scope.editDisbursementAcct();



	$scope.approveDisbursement = function() {

		if ($stateParams.isedit == 'true') {
			$http.post('app/disbursementaccounting/approve', $stateParams.disbursementAcctCode).success(function(data) {
				console.log("approve");

				if (data.success) {
					logger.logSuccess("Approved Succesfully!");
					$location.path('/transaction/accountpayables/disbursementaccountingt/list');
				} else {
					logger.logError("Unable to Approve");
				}
			}).error(function(data) {
			});
		}
	}

	$scope.getDropdownvalueHeader = function() {

		$http.get('app/disbursementaccounting/getVessel').success(function(datas) {
			console.log("vessel");
			console.log(datas);
			$scope.vesselList = datas;
			$scope.disbursementAccount.vesselCode = $stateParams.vesselCode;
		}).error(function(data) {
		});


		$http.get('app/disbursementaccounting/supplier').success(function(data) {
			console.log("supplier");
			console.log(data);
			$scope.supplierList = data;
			$scope.userCode = data[0].userId;

		}).error(function(data) {
		});

		$http.get('app/disbursementaccounting/currency').success(function(datas) {
			$scope.currencyList = datas;
		}).error(function(data) {
		});

		$http.get('app/disbursementaccounting/slotAccList').success(function(datas) {
			$scope.slotAccList = datas;
			// $scope.disbursementAccount.slotAccCode='BA1000';
		}).error(function(data) {
		});

		$http.get('app/disbursementaccounting/subGroupAcctList').success(function(datas) {
			$scope.subGroupAcctLsit = datas;
			console.log("::::::::::::::subGroupAcctLsit::::::::::::::::::");
			console.log($scope.subGroupAcctLsit);
		}).error(function(data) {
		});
	};
	$scope.getDropdownvalueHeader();

	$scope.getVoyage = function(vesselId, company) {
		$scope.vesselId = vesselId;
		$scope.company = company;
		$http.get('app/disbursementaccounting/getVoyage?vessel=' + $scope.vesselId + "&company=" + $scope.company).success(function(data) {
			console.log("voyage");
			console.log(data);
			$scope.voyageList = data;
			if ($stateParams.voyage != undefined) {
				$scope.disbursementAccount.voyageNo = $stateParams.voyage;
			}

		}).error(function(data) {
		});

	};




	$scope.getVoyage1 = function(vesselId) {
		console.log("vessel code");
		console.log(vesselId);
	};

	$scope.$watch('disbursementAccount.companyCode', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			$http.get('app/generalinvoice/getCompanyCurrency?CompanyCode=' + newValue).success(function(datas) {
				$scope.companyCurrency = datas.CurrencyCode;

				if ($scope.disbursementAccount.vesselCode != '' && $scope.disbursementAccount.vesselCode != null)
					$scope.getVoyage($scope.disbursementAccount.vesselCode, $scope.disbursementAccount.companyCode);

			}).error(function(datas) {
			});
		}
	});


	if ($stateParams.isedit == 'false') {

		$scope.$watchCollection('[disbursementAccount.supplierCode,disbursementAccount.companyCode]', function(newVal, oldVal) {

			if (newVal != '' && newVal != undefined) {
				$http.get('app/disbursementaccounting/mda?supplierCode=' + $scope.disbursementAccount.supplierCode + '&companyCode=' + $scope.disbursementAccount.companyCode).success(function(datas) {
					$scope.disbursementAccount.monthOfYear = datas.monthOfYear;
					$scope.companyShortName = datas.shortName;
				}).error(function(datas) {
				});
			}

		});

		/*$scope.$watch('disbursementAccount.supplierCode', function(newValue, oldValue) {
			if (newValue != '' && newValue != undefined) {
				$http.get('app/disbursementaccounting/mda?supplierCode='+ newValue).success(function(datas) {
					$scope.disbursementAccount.monthOfYear = datas.monthOfYear;
				}).error(function(datas) {
				});
			}
		});*/
	}


	$scope.$watch('disbursementAccount.vesselCode', function(newValue, oldValue) {
		// $scope.disbursementAccount.voyageNo = '';
		console.log("vessel code11");
		console.log($scope.disbursementAccount.vesselCode);
		$scope.voyageList = [];

		if ($scope.vesselList != null) {
			$scope.tempvesseldetails = $scope.vesselList.filter(function(obj) {
				return obj.id == newValue;
			});

			$scope.tempvesseldetails = $scope.tempvesseldetails[0];

			if (newValue != '' && newValue != undefined) {
				if ($scope.tempvesseldetails.grt != undefined)
					$scope.disbursementAccount.grt = $scope.tempvesseldetails.grt;
				if ($scope.tempvesseldetails.nrt != undefined)
					$scope.disbursementAccount.nrt = $scope.tempvesseldetails.nrt;

				console.log($scope.disbursementAccount.companyCode);
				$scope.getVoyage($scope.disbursementAccount.vesselCode, $scope.disbursementAccount.companyCode);
			}
		}


	});

	$scope.$watch('disbursementAccount.voyageNo', function(newValue, oldValue) {
		$scope.portList = [];
		if (newValue != '' && newValue != null && newValue != undefined) {

			$http.get('app/disbursementaccounting/getSector?voyageNo=' + newValue).success(function(datas) {
				console.log("Sector");
				// alert("I m here ");
				console.log(datas);
				if (datas != null && datas != undefined)
					$scope.disbursementAccount.sectorCode = datas[0].sector;
			}).error(function(data) {
			});
			$scope.refreshCosting($scope.disbursementAccount.voyageNo, $scope.disbursementAccount.portCode, $scope.disbursementAccount.supplierCode);
			//$scope.checkvessel($scope.disbursementAccount.voyageNo);
		}
	});
	$scope.$watch('disbursementAccount.supplierCode', function(newValue, oldValue) {
		console.log("supplier watch");




		console.log($scope.tempDropDownObj);
		if (newValue != '') {

			$scope.tempsupplierdetails = $scope.supplierList.filter(function(obj) {
				return obj.id == newValue;
			});

			$scope.tempsupplierdetails = $scope.tempsupplierdetails[0];

			if ($scope.editSupplierCode != newValue) {
				$scope.setCurrency($scope.tempsupplierdetails);
				$scope.setCurrencyDtl();
			} else {
				if ($scope.tempsupplierdetails.currencyCode != undefined) {
					$scope.disbursementAccount.currencyCode = $scope.tempsupplierdetails.currencyCode;
				}
				if ($scope.disbursementAccount.currencyCode != null && $scope.disbursementAccount.currencyCode != '') {

					$http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode=' + $scope.disbursementAccount.currencyCode).success(function(data) {
						if (data.success) {

							$scope.fromCurrency = data.fromCurrency;
							$scope.toCurrency = data.toCurrency;
						}
					}).error(function(data) {
					});

				}
			}


			if ($scope.disbursementAccount.month != '' && $scope.disbursementAccount.year != '') {
				var year = parseInt($scope.disbursementAccount.year);
				var agent = newValue;
				var month = parseInt($scope.disbursementAccount.month);
				var companyCode = $scope.disbursementAccount.companyCode;

				// COMMENTED BY SUGAND - AKHIL VARGHESE - E956 Raised Ticket - GFSTKT2811202262


				//                $http.get('app/disbursementaccounting/checkagentinMSA?agent=' + agent + "&companyCode=" +companyCode).success(function(datas){
				//                    
				//                    console.log(datas);
				//                    if(datas.status==0)
				//                        {      
				//                        
				//                        }
				//                    else
				//                        {
				//                        if(month!=null && year!=null && companyCode!=null && month!=undefined && year!=undefined && companyCode!=undefined && month!=NaN && year!=NaN && companyCode!=NaN)            
				//{
				//                        
				//                $http.get('app/disbursementaccounting/checkMsaForDisDate?agent=' + agent + "&month=" + month + "&year=" +year + "&companyCode=" +companyCode).success(function(data){
				//                     console.log(data);
				//                    if(data.status != 1 &&  $scope.isEdit !='true' && agent != 'VSIM0001' &&  isNaN(month) != true)
				//                        {
				//                        logger.logError("Cannot save DA for the Year "+year +" and month "+month+", since MSA is not submitted for previous month.");
				//                        $scope.disbursementAccount.year='';
				//                        $scope.disbursementAccount.month=''
				//                        };
				//                }).error(function(data) {
				//                });
				//                        }
				//                }
				//                }).error(function(data) {
				//                });

				// END

			}

			$scope.calculateAmtBCtoTCAll();
			$scope.editSupplierCode = "";
		}
	});

	/*
	 * $scope.$watch('disbursementAccount.currencyCode', function(newValue,
	 * oldValue) {
	 * 
	 * $scope.disbursementAccount.exchangeRate=0; if(newValue != ''){
	 * if($scope.tempDropDownObj.exchangeRate!=undefined){
	 * $scope.disbursementAccount.exchangeRate =
	 * $scope.tempDropDownObj.exchangeRate; } } });
	 */

	/*
	 * $scope.$watch('disbursementAccount.currencyCode', function(newValue,
	 * oldValue) { if (newValue != '' && newValue != undefined) {
	 * if($scope.editCurrencyCode!=newValue){
	 * $http.get('app/commonUtility/getExchangeRate?currencyCode='+newValue).success(function(data) {
	 * $scope.disbursementAccount.exchangeRate=data;
	 * if(!isNaN($scope.disbursementAccount.totalBCAmount)){
	 * if(!isNaN($scope.disbursementAccount.exchangeRate)){
	 * $scope.disbursementAccount.amountUsd=parseFloat($scope.disbursementAccount.totalBCAmount).toFixed(2);
	 * $scope.disbursementAccount.amountLocal=(parseFloat($scope.disbursementAccount.totalBCAmount)*parseFloat($scope.disbursementAccount.exchangeRate)).toFixed(2); } }
	 * $scope.setCurrencyDtl(); }).error(function(data) { }); }else{
	 * $scope.disbursementAccount.exchangeRate=$scope.editExchangeRate;
	 * $scope.setCurrencyDtl(); } } });
	 */
	$scope.setCurrencyDtl = function() {
		// alert("Set curr dtl:
		// "+$scope.editCurrencyCode+"="+$scope.disbursementAccount.currencyCode);
		var i = 0;
		angular.forEach($scope.disbursementAccount.credittables, function(value, key) {
			if ($stateParams.isedit != 'true') {

				$scope.disbursementAccount.credittables[i].currency = $scope.disbursementAccount.currencyCode;
				$scope.disbursementAccount.credittables[i].exchangeRate = $scope.disbursementAccount.exchangeRate;
			} else {
				$scope.disbursementAccount.credittables[i].currency = $scope.disbursementAccount.currencyCode;
				$scope.disbursementAccount.credittables[i].exchangeRate = $scope.disbursementAccount.exchangeRate;
				$scope.amountCalculationexchange($scope.disbursementAccount.exchangeRate, i, $scope.disbursementAccount.credittables[i]);
			}
			i++;
		});
	}
	$scope.refreshCosting = function(voyageNo, portCode, supplierCode) {
		var msg = false;
		var url = 'app/disbursementaccountingsubmit/refresh?voyage=' + $scope.disbursementAccount.voyageNo;
		$http.get(url).success(function(datass) {
			$scope.getPort(voyageNo, portCode, supplierCode);
		}).error(function(data) {
			$scope.getPort(voyageNo, portCode, supplierCode);
			// logger.logError("Please try again later.");
		});
		return msg;
	}
	$scope.voyagecount = "false";
	$scope.checkvoyage = function(voyageNo, portCode, supplierCode) {
		$http.get('app/disbursementaccounting/getvoyagecount?voyageNo=' + voyageNo + "&portCode=" + portCode).success(function(data) {
			console.log('port');
			console.log(data);
			$scope.voyagecount = data.status;

		}).error(function(data) {
		});

	};

	var portRef = false;

	$scope.refreshPortCost = function() {

		if ($scope.disbursementAccount.voyageNo != '' && $scope.disbursementAccount.voyageNo != undefined && $scope.disbursementAccount.voyageNo != null) {

			$http.get('app/disbursementaccounting/getVesselOperator?voyageNo=' + $scope.disbursementAccount.voyageNo).success(function(datas) {
				console.log(datas);
				if (datas.status == "false") {
					$http.get('app/portTariffDetails/chargesData?voyage=' + $scope.disbursementAccount.voyageNo + "&vessel=" + $scope.disbursementAccount.vesselCode).success(function(data) {

						console.log("Charge Detailes.................................");
						console.log(data);
						$scope.portstatus = false;

						$scope.chareList = data.lPortTariffBean;
						portRef = true;

						if ($scope.isEdit == "true") {
							$scope.getDisbursementAcctContainerList($scope.tempDropDownObj);
						}
					});
				} else {
					$http.get('app/portTariffDetails/chargesData?voyage=' + $scope.disbursementAccount.voyageNo + "&vessel=" + $scope.disbursementAccount.vesselCode).success(function(data) {

						console.log("Charge Detailes.................................");
						console.log(data);

						$scope.chareList = data.lPortTariffBean
						$scope.portstatus = true;
						portRef = true;

						if ($scope.isEdit == "true") {
							$scope.getDisbursementAcctContainerList($scope.tempDropDownObj);
						}

					});
				}
			}).error(function(data) {

			});
		} else {
			logger.logError("Please select the voyage and refresh");
		}
	}

	$scope.portstatus = false;
	$scope.checkvessel = function(voyageNo, port) {
		$http.get('app/disbursementaccounting/getVesselOperator?voyageNo=' + $scope.disbursementAccount.voyageNo).success(function(datas) {
			console.log(datas);
			if (datas.status == "false") {
				$http.get('app/portTariffDetails/portTariffRefreshDA?voyage=' + $scope.disbursementAccount.voyageNo + "&vessel=" + $scope.disbursementAccount.vesselCode + "&portCode=" + port).success(function(data) {

					console.log("Charge Detailes.................................");
					console.log(data);
					$scope.portstatus = false;
					$scope.chareList = data.lPortTariffBean

					if ($stateParams.operation != undefined) {
						if ($stateParams.operation == 'view') {
							$scope.getDisbursementAcctContainerListview($scope.tempDropDownObj);
						} else {
							$scope.getDisbursementAcctContainerList($scope.tempDropDownObj);

						}
					} else {
						$scope.getDisbursementAcctContainerList($scope.tempDropDownObj);

					}
					$scope.checkvoyage($scope.disbursementAccount.voyageNo, $scope.disbursementAccount.portCode);
					$scope.enableTaxComponent();

				});
			} else {

				console.log("Non MARSALINER Voyage.................................");
				$scope.portstatus = true;

				if ($stateParams.operation != undefined) {
					if ($stateParams.operation == 'view') {
						$scope.getDisbursementAcctContainerListview($scope.tempDropDownObj);
					} else {
						$scope.getDisbursementAcctContainerList($scope.tempDropDownObj);

					}
				} else {
					$scope.getDisbursementAcctContainerList($scope.tempDropDownObj);

				}
				$scope.checkvoyage($scope.disbursementAccount.voyageNo, $scope.disbursementAccount.portCode);
				$scope.enableTaxComponent();

			}
		}).error(function(data) {

		});
	}

	$scope.getPort = function(voyageNo, portCode, supplierCode) {
		$http.get('app/disbursementaccounting/port?voyageNo=' + voyageNo + "&supplierCode=" + supplierCode).success(function(data) {
			console.log('port');
			console.log(data);
			$scope.portList = data;
			if ($stateParams.port != undefined) {
				$scope.disbursementAccount.portCode = $stateParams.port;
				$scope.getDisbursementAcctContainerList("");
			} else {
				$scope.disbursementAccount.portCode = portCode;
				$scope.getDisbursementAcctContainerList("");
			}


		}).error(function(data) {
		});

	};

	$scope.isExpSel = true;
	$scope.$watch('disbursementAccount.companyCode', function(newValue, oldValue) {

		if (newValue != '') {

			if ($scope.isEdit == "false") {

				$scope.isExpSel = false;
				$scope.isExpText = true

			}
			$scope.disbursementAccount.portCode = '';

		}
	});

	$scope.$watch('disbursementAccount.portCode', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {

			if ($scope.disbursementAccount.companyCode != "") {

				if (newValue == '0-PSA') {
					portRef = true;
				}

				if (portRef == true) {
					if ($stateParams.operation != undefined) {
						if ($stateParams.operation == 'view') {
							$scope.getDisbursementAcctContainerListview($scope.tempDropDownObj);
						} else {
							$scope.getDisbursementAcctContainerList($scope.tempDropDownObj);
						}
					} else {
						$scope.getDisbursementAcctContainerList($scope.tempDropDownObj);

					}
					$scope.checkvoyage($scope.disbursementAccount.voyageNo, $scope.disbursementAccount.portCode);
					$scope.enableTaxComponent();
				} else {

					$scope.checkvessel($scope.disbursementAccount.voyageNo, $scope.disbursementAccount.portCode);
				}

			} else {
				logger.logError("Please select Company");

			}
			$scope.gststatus = false;
			var portCode = newValue.split("-");
			var port = portCode[1];
			if (port == "KICT" || port == "PICT" || port == "QICT" || port == "SAPT" || port == "SOBBO" || port == "KGTL") {
				$scope.gststatus = true;
			}
		}
	});


	if (true) {

		$scope.getDisbursementAcctContainerList = function(portObj) {
			console.log(portObj);
			// $scope.chareList=[];
			if (portObj.portSequence != undefined) {
				$scope.disbursementAccount.portCode = portObj.id;
			}
			if (portObj.id != undefined) {
				$scope.disbursementAccount.portSequence = portObj.portSequence;
			}
			var portcode = $scope.disbursementAccount.portCode;
			// /////

			var voyageNo = $scope.disbursementAccount.voyageNo.split("-");
			var vessel = voyageNo[0]

			var portCode = $scope.disbursementAccount.portCode.split("-");
			var port = portCode[1];
			var portSequ = portCode[0];
			if (portcode != null && portcode != undefined) {
				if (portcode.indexOf("-") != -1) {
					var portArr = portcode.split("-");
					// $scope.disbursementAccount.portCode = portArr[1];
				}
				// ////

				/*
				 * $scope.$watch('disbursementAccount.voyageNo', function(newValue,
				 * oldValue) { if (newValue != '' && newValue != undefined) {
				 * 
				 * $scope.companyCurrency=datas.CurrencyCode;
				 * }).error(function(datas) { }); } });
				 */

			}

			$scope.disbursementAccount.portCode = portcode;


			$http.post('app/disbursementaccounting/containerQtyList', $scope.disbursementAccount).success(function(data) {
				console.log("container QTY list");
				console.log(data);
				$scope.disbursementAccount.containerList = data.disbursementAcctBean.containerList;
				$scope.disbursementAccount.arrivalDate = data.disbursementAcctBean.arrivalDate;
				$scope.disbursementAccount.sailedDate = data.disbursementAcctBean.sailedDate;
				$scope.disbursementAccount.indiaPort = data.disbursementAcctBean.indiaPort;
				$scope.disbursementAccount.postpone = data.disbursementAcctBean.postpone;
				$scope.agencyTariffList = data.agencyTariffList;
				$scope.agencyTariffCurrency = data.agencyTariffCurrency;
				console.log("Agency tariff list");
				console.log($scope.agencyTariffList);
				//  $scope.tempList = data.disbursementAcctBean1.credittables;
				//  $scope.tempOprList = data.disbursementAcctBean1.operationtables;
				$scope.tempList = data.creditTableList;
				$scope.tempOprList = data.oprTableList;

				// ///

				/*
				 * if ($stateParams.isedit == 'true') {
				 */
				// alert($stateParams.isedit);
				if ($stateParams.isedit != 'true' || $stateParams.operation == 'view') {
					//$http.get('app/disbursementaccounting/exRateWithSailing?currencyCode=' + $scope.disbursementAccount.currencyCode+"&sailedDate="+$scope.disbursementAccount.sailedDate).success(function(data) {
					$scope.disbursementAccount.exchangeRate = data.exchangeRate;
					$scope.setCurrencyDtl();
					/*  }).error(function(data) {
					  });*/
				}
				$scope.disbursementAccount.credittables = [];
				var exRate = 0;
				if ($scope.disbursementAccount.exchangeRate == '') {
					exRate = 0;
				} else {
					exRate = $scope.disbursementAccount.exchangeRate;
				}


				for (var key in $scope.agencyTariffList) {

					var isAdded = false;
					if ($stateParams.isedit == 'true') {

						angular.forEach($scope.tempList, function(row, index) {
							if (row.expenseType == 'EC005') {
								if (row.expense == key) {
									if (row.actualtcAmount > 0)
										$scope.addagencyTariffRow('EC005', key, row.bcAmount, row.exchangeRate, row.tcAmount);
									isAdded = true;
								}
							}
						});

						if (isAdded != true) {
							if (($scope.agencyTariffList[key] * exRate) > 0)
								$scope.addagencyTariffRow('EC005', key, $scope.agencyTariffList[key], exRate, ($scope.agencyTariffList[key] * exRate).toFixed(2));
						}
					} else {
						if (($scope.agencyTariffList[key] * exRate).toFixed(2) > 0)
							$scope.addagencyTariffRow('EC005', key, $scope.agencyTariffList[key], exRate, ($scope.agencyTariffList[key] * exRate).toFixed(2));
					}


				}

				if ($stateParams.isedit == 'false' || $stateParams.isedit == 'true') {
					angular.forEach($scope.chareList, function(row, index) {

						if (port == row.portCode && portSequ == row.portseq) {
							$scope.disbursementAccount.gstlocal = row.gst;
							$scope.disbursementAccount.gst = parseFloat(row.gstlocal * exRate).toFixed(2);
							$scope.calList = row.calcTariff;

							angular.forEach($scope.calList, function(value, index) {

								if (value.chargeUsd != null) {
									if ($scope.portstatus == true) {
										if (value.chargeType == 'AUDIT FEE') {
											if (value.currency == 'USD') {
												if (value.expense != 'ED019' && value.expense != 'ED020' && value.expense != 'ED021' && value.expense != 'ED038' && value.expense != 'ED221' && value.expense != 'ED222' && value.expense != 'ED223' && value.expense != 'ED224' && value.expense != 'ED225' && value.expense != 'ED226' && value.expense != 'ED227' && value.expense != 'ED228' && value.expense != 'ED230' && value.expense != 'ED231' && value.expense != 'ED236' && value.expense != 'ED239' && value.expense != 'ED240' && value.expense != 'ED241' && value.expense != 'ED244' && value.expense != 'ED243' && value.expense != 'ED245' && value.expense != 'ED246' && value.expense != 'ED247') {
													//$scope.addagencyTariffRow('EC001', value.chargeType, value.chargeUsd, exRate, (value.chargeUsd * exRate).toFixed(2));
													if ((value.chargeUsd * exRate) > 0)
														$scope.addagencyTariffRowCurrencyCheck('EC001', value.chargeType, value.chargeUsd, exRate, (value.chargeUsd * exRate).toFixed(2), value.currency, value.serviceTaxFlag, value.expenseType);

												}

											} else {

												if (value.expense != 'ED019' && value.expense != 'ED020' && value.expense != 'ED021' && value.expense != 'ED038' && value.expense != 'ED221' && value.expense != 'ED222' && value.expense != 'ED223' && value.expense != 'ED224' && value.expense != 'ED225' && value.expense != 'ED226' && value.expense != 'ED227' && value.expense != 'ED228' && value.expense != 'ED230' && value.expense != 'ED231' && value.expense != 'ED236' && value.expense != 'ED239' && value.expense != 'ED240' && value.expense != 'ED241' && value.expense != 'ED244' && value.expense != 'ED243' && value.expense != 'ED245' && value.expense != 'ED246' && value.expense != 'ED247') {
													//$scope.addagencyTariffRow('EC001', value.chargeType, (value.chargeLocal/exRate).toFixed(2), exRate, value.chargeLocal);
													if (value.chargeLocal > 0)
														$scope.addagencyTariffRowCurrencyCheck('EC001', value.chargeType, (value.chargeLocal / exRate).toFixed(2), exRate, value.chargeLocal, value.currency, value.serviceTaxFlag, value.expenseType);

												}

											}

										}
										// ADDED BY SUGAND - Port & Agency Tariff - TRIZM - Turkey

										else if (value.chargeType == 'GARBAGE' && (port == 'TRALI' || port == 'TRKMX' || port == 'TRDIL' || port == 'TRSOC')) {
											if (value.currency == 'EUR') {
												if (value.expense != 'ED019' && value.expense != 'ED020' && value.expense != 'ED021' && value.expense != 'ED038' && value.expense != 'ED221' && value.expense != 'ED222' && value.expense != 'ED223' && value.expense != 'ED224' && value.expense != 'ED225' && value.expense != 'ED226' && value.expense != 'ED227' && value.expense != 'ED228' && value.expense != 'ED230' && value.expense != 'ED231' && value.expense != 'ED236' && value.expense != 'ED239' && value.expense != 'ED240' && value.expense != 'ED241' && value.expense != 'ED244' && value.expense != 'ED243' && value.expense != 'ED245' && value.expense != 'ED246' && value.expense != 'ED247') {
													//$scope.addagencyTariffRow('EC001', value.chargeType, value.chargeUsd, exRate, (value.chargeUsd * exRate).toFixed(2));
													if ((value.chargeUsd * exRate) > 0)
														$scope.addagencyTariffRowCurrencyCheck('EC001', value.chargeType, value.chargeUsd, exRate, (value.chargeUsd * exRate).toFixed(2), value.currency, value.serviceTaxFlag, value.expenseType);

												}

											} else {
												if (value.expense != 'ED019' && value.expense != 'ED020' && value.expense != 'ED021' && value.expense != 'ED038' && value.expense != 'ED221' && value.expense != 'ED222' && value.expense != 'ED223' && value.expense != 'ED224' && value.expense != 'ED225' && value.expense != 'ED226' && value.expense != 'ED227' && value.expense != 'ED228' && value.expense != 'ED230' && value.expense != 'ED231' && value.expense != 'ED236' && value.expense != 'ED239' && value.expense != 'ED240' && value.expense != 'ED241' && value.expense != 'ED244' && value.expense != 'ED243' && value.expense != 'ED245' && value.expense != 'ED246' && value.expense != 'ED247') {
													//$scope.addagencyTariffRow('EC001', value.chargeType, (value.chargeLocal/exRate).toFixed(2), exRate, value.chargeLocal);
													if (value.chargeLocal > 0)
														$scope.addagencyTariffRowCurrencyCheck('EC001', value.chargeType, (value.chargeLocal / exRate).toFixed(2), exRate, value.chargeLocal, value.curreny, value.serviceTaxFlag, value.expenseType);

												}
											}

										}

										// ADDED BY SUNDAR FOR IRAQ PORTS - [Port tariff Iraq - currency IQD] && [Currency value error _ Iraq]

										else if (port == 'ICT' || port == 'UQR' || port == 'IQBGT' || port == 'IQUQC') {
											if (value.currency == 'IQD') {
												if (value.expense != 'ED019' && value.expense != 'ED020' && value.expense != 'ED021' && value.expense != 'ED038' && value.expense != 'ED221' && value.expense != 'ED222' && value.expense != 'ED223' && value.expense != 'ED224' && value.expense != 'ED225' && value.expense != 'ED226' && value.expense != 'ED227' && value.expense != 'ED228' && value.expense != 'ED230' && value.expense != 'ED231' && value.expense != 'ED236' && value.expense != 'ED239' && value.expense != 'ED240' && value.expense != 'ED241' && value.expense != 'ED244' && value.expense != 'ED243' && value.expense != 'ED245' && value.expense != 'ED246' && value.expense != 'ED247') {
													// $scope.addagencyTariffRow('EC001', value.chargeType, value.chargeUsd, exRate, value.chargeLocal);  
													if ((value.chargeUsd * exRate) > 0)
														$scope.addagencyTariffRowCurrencyCheck('EC001', value.chargeType, value.chargeUsd, exRate, (value.chargeUsd * exRate).toFixed(2), value.currency, value.serviceTaxFlag, value.expenseType);

												}
											} else {
												if (value.expense != 'ED019' && value.expense != 'ED020' && value.expense != 'ED021' && value.expense != 'ED038' && value.expense != 'ED221' && value.expense != 'ED222' && value.expense != 'ED223' && value.expense != 'ED224' && value.expense != 'ED225' && value.expense != 'ED226' && value.expense != 'ED227' && value.expense != 'ED228' && value.expense != 'ED230' && value.expense != 'ED231' && value.expense != 'ED236' && value.expense != 'ED239' && value.expense != 'ED240' && value.expense != 'ED241' && value.expense != 'ED244' && value.expense != 'ED243' && value.expense != 'ED245' && value.expense != 'ED246' && value.expense != 'ED247') {
													//$scope.addagencyTariffRow('EC001', value.chargeType, value.chargeUsd, exRate, value.chargeUsd);
													if ((value.chargeUsd) > 0)
														$scope.addagencyTariffRowCurrencyCheck('EC001', value.chargeType, value.chargeUsd, exRate, (value.chargeUsd).toFixed(2), value.currency, value.serviceTaxFlag, value.expenseType);

												}
											}
										}

										// END

										// ADDED BY SUNDAR FOR MAD CURRENCY BASED MOROCCO PORTS (Local Currency Issue - Morocco)

										else if (port == 'MAROC' || port == 'MASOM') {
											if (value.currency == 'MAD') {
												if (value.expense != 'ED019' && value.expense != 'ED020' && value.expense != 'ED021' && value.expense != 'ED038' && value.expense != 'ED221' && value.expense != 'ED222' && value.expense != 'ED223' && value.expense != 'ED224' && value.expense != 'ED225' && value.expense != 'ED226' && value.expense != 'ED227' && value.expense != 'ED228' && value.expense != 'ED230' && value.expense != 'ED231' && value.expense != 'ED236' && value.expense != 'ED239' && value.expense != 'ED240' && value.expense != 'ED241' && value.expense != 'ED244' && value.expense != 'ED243' && value.expense != 'ED245' && value.expense != 'ED246' && value.expense != 'ED247') {
													//$scope.addagencyTariffRow('EC001', value.chargeType, value.chargeUsd, exRate, (value.chargeUsd * exRate).toFixed(2));  
													if ((value.chargeUsd * exRate) > 0)
														$scope.addagencyTariffRowCurrencyCheck('EC001', value.chargeType, value.chargeUsd, exRate, (value.chargeUsd * exRate).toFixed(2), value.currency, value.serviceTaxFlag, value.expenseType);

												}
											} else {
												if (value.expense != 'ED019' && value.expense != 'ED020' && value.expense != 'ED021' && value.expense != 'ED038' && value.expense != 'ED221' && value.expense != 'ED222' && value.expense != 'ED223' && value.expense != 'ED224' && value.expense != 'ED225' && value.expense != 'ED226' && value.expense != 'ED227' && value.expense != 'ED228' && value.expense != 'ED230' && value.expense != 'ED231' && value.expense != 'ED236' && value.expense != 'ED239' && value.expense != 'ED240' && value.expense != 'ED241' && value.expense != 'ED244' && value.expense != 'ED243' && value.expense != 'ED245' && value.expense != 'ED246' && value.expense != 'ED247') {
													//$scope.addagencyTariffRow('EC001', value.chargeType, value.chargeUsd, exRate, value.chargeUsd);
													if ((value.chargeUsd) > 0)
														$scope.addagencyTariffRowCurrencyCheck('EC001', value.chargeType, value.chargeUsd, exRate, (value.chargeUsd).toFixed(2), value.currency, value.serviceTaxFlag, value.expenseType);

												}
											}
										}

										// END

									} else {

										if (value.currency == 'USD') {

											if (value.expense != 'ED019' && value.expense != 'ED020' && value.expense != 'ED021' && value.expense != 'ED038' && value.expense != 'ED221' && value.expense != 'ED222' && value.expense != 'ED223' && value.expense != 'ED224' && value.expense != 'ED225' && value.expense != 'ED226' && value.expense != 'ED227' && value.expense != 'ED228' && value.expense != 'ED230' && value.expense != 'ED231' && value.expense != 'ED236' && value.expense != 'ED239' && value.expense != 'ED240' && value.expense != 'ED241' && value.expense != 'ED244' && value.expense != 'ED243' && value.expense != 'ED245' && value.expense != 'ED246' && value.expense != 'ED247') {
												//$scope.addagencyTariffRow('EC001', value.chargeType, value.chargeUsd, exRate, (value.chargeUsd * exRate).toFixed(2));
												if ((value.chargeUsd * exRate) > 0)
													$scope.addagencyTariffRowCurrencyCheck('EC001', value.chargeType, value.chargeUsd, exRate, (value.chargeUsd * exRate).toFixed(2), value.currency, value.serviceTaxFlag, value.expenseType);

											}

										}
										// ADDED BY SUGAND - Port & Agency Tariff - TRIZM - Turkey

										else if (value.currency == 'EUR' && value.chargeType == 'GARBAGE' && (port == 'TRALI' || port == 'TRKMX' || port == 'TRDIL' || port == 'TRSOC')) {

											if (value.expense != 'ED019' && value.expense != 'ED020' && value.expense != 'ED021' && value.expense != 'ED038' && value.expense != 'ED221' && value.expense != 'ED222' && value.expense != 'ED223' && value.expense != 'ED224' && value.expense != 'ED225' && value.expense != 'ED226' && value.expense != 'ED227' && value.expense != 'ED228' && value.expense != 'ED230' && value.expense != 'ED231' && value.expense != 'ED236' && value.expense != 'ED239' && value.expense != 'ED240' && value.expense != 'ED241' && value.expense != 'ED244' && value.expense != 'ED243' && value.expense != 'ED245' && value.expense != 'ED246' && value.expense != 'ED247') {
												//$scope.addagencyTariffRow('EC001', value.chargeType, value.chargeUsd, exRate, (value.chargeUsd * exRate).toFixed(2));
												if ((value.chargeUsd * exRate) > 0)
													$scope.addagencyTariffRowCurrencyCheck('EC001', value.chargeType, value.chargeUsd, exRate, (value.chargeUsd * exRate).toFixed(2), value.currency, value.serviceTaxFlag, value.expenseType);

											}

										}

										// ADDED BY SUNDAR FOR IRAQ PORTS - [Port tariff Iraq - currency IQD] && [Currency value error _ Iraq]

										else if (value.currency == 'IQD' && (port == 'ICT' || port == 'UQR' || port == 'IQBGT' || port == 'IQUQC')) {

											if (port == 'ICT' && value.currency == 'IQD') {
												//$scope.addagencyTariffRow('EC001', value.chargeType, value.chargeUsd, exRate, value.chargeUsd);
												if ((value.chargeUsd) > 0)
													$scope.addagencyTariffRowCurrencyCheck('EC001', value.chargeType, value.chargeUsd, exRate, (value.chargeUsd).toFixed(2), value.currency, value.serviceTaxFlag, value.expenseType);

											} else if (value.expense != 'ED019' && value.expense != 'ED020' && value.expense != 'ED021' && value.expense != 'ED038' && value.expense != 'ED221' && value.expense != 'ED222' && value.expense != 'ED223' && value.expense != 'ED224' && value.expense != 'ED225' && value.expense != 'ED226' && value.expense != 'ED227' && value.expense != 'ED228' && value.expense != 'ED230' && value.expense != 'ED231' && value.expense != 'ED236' && value.expense != 'ED239' && value.expense != 'ED240' && value.expense != 'ED241' && value.expense != 'ED244' && value.expense != 'ED243' && value.expense != 'ED245' && value.expense != 'ED246' && value.expense != 'ED247') {
												//$scope.addagencyTariffRow('EC001', value.chargeType, value.chargeUsd, exRate, value.chargeLocal);
												if ((value.chargeUsd * exRate) > 0)
													$scope.addagencyTariffRowCurrencyCheck('EC001', value.chargeType, value.chargeUsd, exRate, (value.chargeUsd * exRate).toFixed(2), value.currency, value.serviceTaxFlag, value.expenseType);

											}

										}

										// ADDED BY SUNDAR FOR MAD CURRENCY BASED MOROCCO PORTS (Local Currency Issue - Morocco)

										else if (value.currency == 'MAD' && (port == 'MAROC' || port == 'MASOM')) {

											if (value.expense != 'ED019' && value.expense != 'ED020' && value.expense != 'ED021' && value.expense != 'ED038' && value.expense != 'ED221' && value.expense != 'ED222' && value.expense != 'ED223' && value.expense != 'ED224' && value.expense != 'ED225' && value.expense != 'ED226' && value.expense != 'ED227' && value.expense != 'ED228' && value.expense != 'ED230' && value.expense != 'ED231' && value.expense != 'ED236' && value.expense != 'ED239' && value.expense != 'ED240' && value.expense != 'ED241' && value.expense != 'ED244' && value.expense != 'ED243' && value.expense != 'ED245' && value.expense != 'ED246' && value.expense != 'ED247') {
												//$scope.addagencyTariffRow('EC001', value.chargeType, value.chargeUsd, exRate, (value.chargeUsd * exRate).toFixed(2));
												if ((value.chargeUsd * exRate) > 0)
													$scope.addagencyTariffRowCurrencyCheck('EC001', value.chargeType, value.chargeUsd, exRate, (value.chargeUsd * exRate).toFixed(2), value.currency, value.serviceTaxFlag, value.expenseType);

											}

										}

										// END

										else {

											if (value.expense != 'ED019' && value.expense != 'ED020' && value.expense != 'ED021' && value.expense != 'ED038' && value.expense != 'ED221' && value.expense != 'ED222' && value.expense != 'ED223' && value.expense != 'ED224' && value.expense != 'ED225' && value.expense != 'ED226' && value.expense != 'ED227' && value.expense != 'ED228' && value.expense != 'ED230' && value.expense != 'ED231' && value.expense != 'ED236' && value.expense != 'ED239' && value.expense != 'ED240' && value.expense != 'ED241' && value.expense != 'ED244' && value.expense != 'ED243' && value.expense != 'ED245' && value.expense != 'ED246' && value.expense != 'ED247') {
												//$scope.addagencyTariffRow('EC001', value.chargeType, (value.chargeLocal/exRate).toFixed(2), exRate, value.chargeLocal);
												if ((value.chargeUsd * exRate) > 0)
													$scope.addagencyTariffRowCurrencyCheck('EC001', value.chargeType, value.chargeUsd, exRate, (value.chargeUsd * exRate).toFixed(2), value.currency, value.serviceTaxFlag, value.expenseType);

											}

										}
									}
								}
							});

						}

					});

				}


				if ($stateParams.isedit == 'true') {

					// port cost actual amount issue GAS



					angular.forEach($scope.chareList, function(row, index) {

						if (port == row.portCode && portSequ == row.portseq) {
							$scope.disbursementAccount.gstlocal = row.gst;
							$scope.disbursementAccount.gst = parseFloat(row.gstlocal * exRate).toFixed(2);
							// $scope.calList = row.calcTariff;

							angular.forEach($scope.tempList, function(value, index) {

								if (value.actualbcAmount != null) {
									if ($scope.expenseType == 'EC001') {
										if (value.expenseDesc == 'AUDIT FEE') {
											if (value.currency == 'USD') {

												if (value.expense != 'ED019' && value.expense != 'ED020' && value.expense != 'ED021' && value.expense != 'ED038' && value.expense != 'ED221' && value.expense != 'ED222' && value.expense != 'ED223' && value.expense != 'ED224' && value.expense != 'ED225' && value.expense != 'ED226' && value.expense != 'ED227' && value.expense != 'ED228' && value.expense != 'ED230' && value.expense != 'ED231' && value.expense != 'ED236' && value.expense != 'ED239' && value.expense != 'ED240' && value.expense != 'ED241' && value.expense != 'ED244' && value.expense != 'ED243' && value.expense != 'ED245' && value.expense != 'ED246' && value.expense != 'ED247') {
													if ((value.actualbcAmount * exRate) > 0)
														$scope.addagencyTariffRow('EC001', value.expenseDesc, value.actualbcAmount, exRate, (value.actualbcAmount * exRate).toFixed(2));
												}

											} else {

												if (value.expense != 'ED019' && value.expense != 'ED020' && value.expense != 'ED021' && value.expense != 'ED038' && value.expense != 'ED221' && value.expense != 'ED222' && value.expense != 'ED223' && value.expense != 'ED224' && value.expense != 'ED225' && value.expense != 'ED226' && value.expense != 'ED227' && value.expense != 'ED228' && value.expense != 'ED230' && value.expense != 'ED231' && value.expense != 'ED236' && value.expense != 'ED239' && value.expense != 'ED240' && value.expense != 'ED241' && value.expense != 'ED244' && value.expense != 'ED243' && value.expense != 'ED245' && value.expense != 'ED246' && value.expense != 'ED247') {
													if (value.actualtcAmount > 0)
														$scope.addagencyTariffRow('EC001', value.expenseDesc, (value.actualtcAmount / exRate).toFixed(2), exRate, value.actualtcAmount);
												}

											}

										}
									} else {

										if (value.currency == 'USD' && value.expenseType != 'EC005') {

											if (value.expense != 'ED019' && value.expense != 'ED020' && value.expense != 'ED021' && value.expense != 'ED038' && value.expense != 'ED221' && value.expense != 'ED222' && value.expense != 'ED223' && value.expense != 'ED224' && value.expense != 'ED225' && value.expense != 'ED226' && value.expense != 'ED227' && value.expense != 'ED228' && value.expense != 'ED230' && value.expense != 'ED231' && value.expense != 'ED236' && value.expense != 'ED239' && value.expense != 'ED240' && value.expense != 'ED241' && value.expense != 'ED244' && value.expense != 'ED243' && value.expense != 'ED245' && value.expense != 'ED246' && value.expense != 'ED247') {
												if ((value.actualbcAmount * exRate) > 0)
													$scope.addagencyTariffRow('EC001', value.expenseDesc, value.actualbcAmount, exRate, (value.actualbcAmount * exRate).toFixed(2));
											}

										} else if (value.expenseType != 'EC005') {
											if (value.expense != 'ED019' && value.expense != 'ED020' && value.expense != 'ED021' && value.expense != 'ED038' && value.expense != 'ED221' && value.expense != 'ED222' && value.expense != 'ED223' && value.expense != 'ED224' && value.expense != 'ED225' && value.expense != 'ED226' && value.expense != 'ED227' && value.expense != 'ED228' && value.expense != 'ED230' && value.expense != 'ED231' && value.expense != 'ED236' && value.expense != 'ED239' && value.expense != 'ED240' && value.expense != 'ED241' && value.expense != 'ED244' && value.expense != 'ED243' && value.expense != 'ED245' && value.expense != 'ED246' && value.expense != 'ED247') {
												if (value.actualtcAmount > 0)
													$scope.addagencyTariffRow('EC001', value.expenseDesc, (value.actualtcAmount / exRate).toFixed(2), exRate, value.actualtcAmount);
											}
										}
									}
								}
							});

						}

					});

				}

				if ($stateParams.isedit == 'false') {

					// angular.forEach($scope.disbursementAccount.credittables, function(row, index) {


					for (var i = 0; i < $scope.disbursementAccount.credittables.length; i++) {
						$scope.disbursementAccount.credittables[i].rowDisabled = false;
						if ($scope.tempList != null && $scope.tempList != 0) {
							for (var j = 0; j < $scope.tempList.length; j++) {

								if ($scope.disbursementAccount.credittables[i].expense == $scope.tempList[j].expense && $scope.disbursementAccount.credittables[i].expenseType == $scope.tempList[j].expenseType) {
									//$scope.disbursementAccount.credittables[i].rowDisabled = true;
									console.log("coming status")
									$scope.disbursementAccount.credittables[i].actualtcAmount = $scope.tempList[j].actualtcAmount;
									$scope.disbursementAccount.credittables[i].actualbcAmount = $scope.tempList[j].actualbcAmount;
									$scope.disbursementAccount.credittables[i].tcTax = $scope.tempList[j].tcTax;
									$scope.disbursementAccount.credittables[i].bcTax = $scope.tempList[j].bcTax;
									$scope.disbursementAccount.credittables[i].dtlSeqId = $scope.tempList[j].dtlSeqId;
									$scope.disbursementAccount.credittables[i].exchangeRate = $scope.tempList[j].exchangeRate;
									$scope.disbursementAccount.credittables[i].remarks = $scope.tempList[j].remarks;
									$scope.disbursementAccount.credittables[i].daCode = $scope.tempList[j].daCode;
									$scope.disbursementAccount.credittables[i].chkIndTax = $scope.tempList[j].chkIndTax;

									if ($scope.tempList[j].daCode != '' && $scope.tempList[j].daCode != "" && $scope.tempList[j].daCode != null) {

										if ($scope.disbursementAccount.disbursemnetCode != $scope.tempList[j].daCode) {
											$scope.disbursementAccount.credittables[i].rowDisabled = true;
										} else {
											$scope.disbursementAccount.credittables[i].rowDisabled = false;
											$scope.disbursementAccount.credittables[i].select = true;

										}
									}

								}

							}
						}
					}
					/*  if (row.rowDisabled == false && row.expenseType == 'EC001') {
						  row.actualtcAmount = 0.0;
						  row.actualbcAmount = 0.0;
					  }*/
					//});
				}



				if ($stateParams.isedit == 'false') {


					//                      angular.forEach($scope.disbursementAccount.operationtables, function(row, index) {

					for (var i = 0; i < $scope.disbursementAccount.operationtables.length; i++) {
						$scope.disbursementAccount.operationtables[i].rowoprDisabled = false;
						if ($scope.tempOprList != null && $scope.tempOprList != 0) {
							for (var j = 0; j < $scope.tempOprList.length; j++) {

								if ($scope.disbursementAccount.operationtables[i].expenseOpr == $scope.tempOprList[j].expenseOpr && $scope.disbursementAccount.operationtables[i].expenseTypeOpr == $scope.tempOprList[j].expenseTypeOpr) {
									//$scope.disbursementAccount.operationtables[i].rowoprDisabled = true;
									$scope.disbursementAccount.operationtables[i].actualtcAmountOpr = $scope.tempOprList[j].actualtcAmountOpr;
									$scope.disbursementAccount.operationtables[i].actualbcAmountOpr = $scope.tempOprList[j].actualbcAmountOpr;
									$scope.disbursementAccount.operationtables[i].tcTaxOpr = $scope.tempOprList[j].tcTaxOpr;
									$scope.disbursementAccount.operationtables[i].bcTaxOpr = $scope.tempOprList[j].bcTaxOpr;
									$scope.disbursementAccount.operationtables[i].dtlSeqIdOpr = $scope.tempOprList[j].dtlSeqIdOpr;
									$scope.disbursementAccount.operationtables[i].exchangeRateOpr = $scope.tempOprList[j].exchangeRateOpr;
									$scope.disbursementAccount.operationtables[i].remarksOpr = $scope.tempOprList[j].remarksOpr;
									$scope.disbursementAccount.operationtables[i].daCodeOpr = $scope.tempOprList[j].daCodeOpr;

									if ($scope.tempOprList[j].daCodeOpr != '' && $scope.tempOprList[j].daCodeOpr != "" && $scope.tempOprList[j].daCodeOpr != null) {

										if ($scope.disbursementAccount.disbursemnetCode != $scope.tempOprList[j].daCodeOpr) {
											$scope.disbursementAccount.operationtables[i].rowoprDisabled = true;
										} else {
											$scope.disbursementAccount.operationtables[i].rowoprDisabled = false;
											$scope.disbursementAccount.operationtables[i].select = true;

										}
									}


								}
								//                                      else{
								//                                          $scope.disbursementAccount.operationtables[i].actualtcAmountOpr = '';
								//                                          $scope.disbursementAccount.operationtables[i].actualbcAmountOpr = '';
								//                                      }

							}
						}
						//                              else{
						//                                  $scope.disbursementAccount.operationtables[i].actualtcAmountOpr = '';
						//                                  $scope.disbursementAccount.operationtables[i].actualbcAmountOpr = '';
						//                              }
					}
					//                          if (row.rowoprDisabled == false && row.expenseType == 'EC001') {
					//                              row.actualtcAmount = 0.0;
					//                              row.actualbcAmount = 0.0;
					//                          }
					//                      });
				}




				if ($stateParams.isedit == 'false') {
					angular.forEach($scope.disbursementAccount.credittables, function(row, index) {

						if (row.expenseType != 'EC005') {

							if ((row.expenseType == 'EC001' || row.select == false) && (row.daCode == '' || row.daCode == null || row.daCode == undefined)) {

								row.actualtcAmount = 0.0;
								row.actualbcAmount = 0.0;
							}
						}

					});
				}

				// D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40
				var inCont = $scope.disbursementAccount.containerList[1];
				var outCont = $scope.disbursementAccount.containerList[0];
				$scope.disbursementAccount.inBoundLaden = parseInt(inCont.d20) + parseInt(inCont.r20) + parseInt(inCont.rI20) + parseInt(inCont.oog20) + parseInt(inCont.flexi20) + parseInt(inCont.im20);
				$scope.disbursementAccount.inBoundLaden40 = parseInt(inCont.d40) + parseInt(inCont.d45) + parseInt(inCont.r40) + parseInt(inCont.rI40) + parseInt(inCont.oog40) + parseInt(inCont.flexi40) + parseInt(inCont.im40);
				$scope.disbursementAccount.inBoundEmpty = parseInt(inCont.m20);
				$scope.disbursementAccount.inBoundEmpty40 = parseInt(inCont.m40) + parseInt(inCont.m45);
				$scope.disbursementAccount.outBoundLaden = parseInt(outCont.d20) + parseInt(outCont.r20) + parseInt(outCont.rI20) + parseInt(outCont.oog20) + parseInt(outCont.flexi20) + parseInt(outCont.im20);
				$scope.disbursementAccount.outBoundLaden40 = parseInt(outCont.d40) + parseInt(outCont.d45) + parseInt(outCont.r40) + parseInt(outCont.rI40) + parseInt(outCont.oog40) + parseInt(outCont.flexi40) + parseInt(outCont.im40);
				$scope.disbursementAccount.outBoundEmpty = parseInt(outCont.m20);
				$scope.disbursementAccount.outBoundEmpty40 = parseInt(outCont.m40) + parseInt(outCont.m45);

				$scope.calculateTotalAmount($scope.disbursementAccount.credittables);
				//ADDED BY SUGAND - DA RELATED CHANGES
				$scope.calculateTotalAgencyAmount($scope.disbursementAccount.credittables);
				// END
				$scope.calculategst();
				$scope.calculateAmtBCtoTCAll();
				/*
				 * } else { $scope.calculateAmtBCtoTCAll(); }
				 */
			}).error(function(data) {
			});







		};
	}



	$scope.exportContainer = function(portObj) {

		$scope.disbursementAccount.status = portObj;
		$http.post('app/disbursementaccounting/exportContainerDetails', $scope.disbursementAccount).success(function(data) {
			if (data.success == true) {

				$('#sexportXX').remove();
				$('.test1').append('<div id="sexportXX"></div>');
				var file = '<a id="daloading" stype="display:none" href="filePath/DA Loading Details.xlsx" download="DA Loading Details.xlsx"></a>'

				$('#sexportXX').append(file);
				$("#daloading").bind('click', function() {
				});
				$('#daloading').simulateClick('click');


				logger.logSuccess("Exported successfully!");

			} else {
				logger.logError("Failed to Export!..");
			}

		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});


		/* console.log(portObj);
		 // $scope.chareList=[];
		 if (portObj.portSequence != undefined) {
			 $scope.disbursementAccount.portCode = portObj.id;
		 }
		 if (portObj.id != undefined) {
			 $scope.disbursementAccount.portSequence = portObj.portSequence;
		 }
		 var portcode = $scope.disbursementAccount.portCode;
		 // /////
 
		 var voyageNo = $scope.disbursementAccount.voyageNo.split("-");
		 var vessel = voyageNo[0]
 
		 var portCode = $scope.disbursementAccount.portCode.split("-");
		 var port = portCode[1];
		 var portSequ = portCode[0];
		 if (portcode != null && portcode != undefined) {
			 if (portcode.indexOf("-") != -1) {
				 var portArr = portcode.split("-");
				 $scope.disbursementAccount.portCode = portArr[1];
			 }
			 // ////
 
			 
			  * $scope.$watch('disbursementAccount.voyageNo', function(newValue,
			  * oldValue) { if (newValue != '' && newValue != undefined) {
			  * 
			  * $scope.companyCurrency=datas.CurrencyCode;
			  * }).error(function(datas) { }); } });
			  
 
		 }
		 $http.post('app/disbursementaccounting/exportContainerDetails', $scope.disbursementAccount).success(function(data) {
			 console.log("container QTY list");
			 console.log(data);
			 $scope.disbursementAccount.containerList = data.disbursementAcctBean.containerList;
			 $scope.disbursementAccount.arrivalDate = data.disbursementAcctBean.arrivalDate;
			 $scope.disbursementAccount.sailedDate = data.disbursementAcctBean.sailedDate;
			 $scope.disbursementAccount.indiaPort = data.disbursementAcctBean.indiaPort;
			 $scope.agencyTariffList = data.agencyTariffList;
			 console.log("Agency tariff list");
			 console.log($scope.agencyTariffList);
			 $scope.tempList = data.disbursementAcctBean1.credittables;
 
			 // ///
 
			 
			  * if ($stateParams.isedit == 'true') {
			  
			// alert($stateParams.isedit);
			 if ($stateParams.isedit != 'true') {
			 //$http.get('app/disbursementaccounting/exRateWithSailing?currencyCode=' + $scope.disbursementAccount.currencyCode+"&sailedDate="+$scope.disbursementAccount.sailedDate).success(function(data) {
				 $scope.disbursementAccount.exchangeRate=  data.exchangeRate;
				 $scope.setCurrencyDtl();
			 }).error(function(data) {
			 });
			 }
			 $scope.disbursementAccount.credittables = [];
			 var exRate = 0;
			 if ($scope.disbursementAccount.exchangeRate == '') {
				 exRate = 0;
			 } else {
				 exRate = $scope.disbursementAccount.exchangeRate;
			 }
 
			 for ( var key in $scope.agencyTariffList) {
 
				 $scope.addagencyTariffRow('EC005', key, $scope.agencyTariffList[key], exRate, ($scope.agencyTariffList[key] * exRate).toFixed(2));
 
			 }
 
			 angular.forEach($scope.chareList, function(row, index) {
 
				 if (port == row.portCode && portSequ == row.portseq) {
					 $scope.disbursementAccount.gstlocal = row.gst;
					 $scope.disbursementAccount.gst = row.gstlocal * exRate;
					 $scope.calList = row.calcTariff;
 
					 angular.forEach($scope.calList, function(value, index) {
 
						 if (value.chargeUsd != null) {
							 if ($scope.portstatus == true) {
								 if (value.chargeType == 'AUDIT FEE') {
									 if(value.currency == 'USD'){
										 
										 $scope.addagencyTariffRow('EC001', value.chargeType, value.chargeUsd, exRate, (value.chargeUsd * exRate).toFixed(2));
 
										 
									 }else{
										 
										 $scope.addagencyTariffRow('EC001', value.chargeType, (value.chargeLocal/exRate).toFixed(2), exRate, value.chargeLocal);
										 
									 }
 
								 }
							 } else {
							    
								 if(value.currency == 'USD'){
									 
									 $scope.addagencyTariffRow('EC001', value.chargeType, value.chargeUsd, exRate, (value.chargeUsd * exRate).toFixed(2));
 
									 
								 }else{
									 
									 $scope.addagencyTariffRow('EC001', value.chargeType, (value.chargeLocal/exRate).toFixed(2), exRate, value.chargeLocal);
									 
								 }
							 }
						 }
					 });
 
				 }
 
			 });
				 angular.forEach($scope.disbursementAccount.credittables, function(row, index) {
					 ;
 
					 for (var i = 0; i < $scope.disbursementAccount.credittables.length; i++) {
						 $scope.disbursementAccount.credittables[i].rowDisabled = false;
						 if ($scope.tempList != null && $scope.tempList != 0) {
							 for (var j = 0; j < $scope.tempList.length; j++) {
 
								 if ($scope.disbursementAccount.credittables[i].expense == $scope.tempList[j].expense && $scope.disbursementAccount.credittables[i].expenseType == $scope.tempList[j].expenseType) {
									 $scope.disbursementAccount.credittables[i].rowDisabled = true;
									 console.log("coming status")
									 $scope.disbursementAccount.credittables[i].actualtcAmount = $scope.tempList[j].actualtcAmount;
									 $scope.disbursementAccount.credittables[i].actualbcAmount = $scope.tempList[j].actualbcAmount;
									 $scope.disbursementAccount.credittables[i].tcTax = $scope.tempList[j].tcTax;
									 $scope.disbursementAccount.credittables[i].bcTax = $scope.tempList[j].bcTax;
									 $scope.disbursementAccount.credittables[i].dtlSeqId = $scope.tempList[j].dtlSeqId;
									 $scope.disbursementAccount.credittables[i].exchangeRate = $scope.tempList[j].exchangeRate;
									 $scope.disbursementAccount.credittables[i].remarks = $scope.tempList[j].remarks;
 
								 }
 
							 }
						 }
					 }
					 if (row.rowDisabled == false && row.expenseType == 'EC001') {
						 row.actualtcAmount = 0.0;
						 row.actualbcAmount = 0.0;
					 }
				 });
			 
			 if ($stateParams.isedit == 'false') {
				 angular.forEach($scope.disbursementAccount.credittables, function(row, index) {
 
					 if (row.expenseType == 'EC001' || row.select == false) {
 
						 row.actualtcAmount = 0.0;
						 row.actualbcAmount = 0.0;
					 }
				 });
			 }
 
			 // D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40
			 var inCont = $scope.disbursementAccount.containerList[1];
			 var outCont = $scope.disbursementAccount.containerList[0];
			 $scope.disbursementAccount.inBoundLaden = parseInt(inCont.d20) + parseInt(inCont.r20) + parseInt(inCont.rI20) + parseInt(inCont.oog20) + parseInt(inCont.flexi20) + parseInt(inCont.im20);
			 $scope.disbursementAccount.inBoundLaden40 = parseInt(inCont.d40) + parseInt(inCont.d45) + parseInt(inCont.r40) + parseInt(inCont.rI40) + parseInt(inCont.oog40) + parseInt(inCont.flexi40) + parseInt(inCont.im40);
			 $scope.disbursementAccount.inBoundEmpty = parseInt(inCont.m20);
			 $scope.disbursementAccount.inBoundEmpty40 = parseInt(inCont.m40) + parseInt(inCont.m45);
			 $scope.disbursementAccount.outBoundLaden = parseInt(outCont.d20) + parseInt(outCont.r20) + parseInt(outCont.rI20) + parseInt(outCont.oog20) + parseInt(outCont.flexi20) + parseInt(outCont.im20);
			 $scope.disbursementAccount.outBoundLaden40 = parseInt(outCont.d40) + parseInt(outCont.d45) + parseInt(outCont.r40) + parseInt(outCont.rI40) + parseInt(outCont.oog40) + parseInt(outCont.flexi40) + parseInt(outCont.im40);
			 $scope.disbursementAccount.outBoundEmpty = parseInt(outCont.m20);
			 $scope.disbursementAccount.outBoundEmpty40 = parseInt(outCont.m40) + parseInt(outCont.m45);
 
			 $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
			 $scope.calculateAmtBCtoTCAll();
			 
			  * } else { $scope.calculateAmtBCtoTCAll(); }
			  
		 }).error(function(data) {
		 });*/
		//  $scope.disbursementAccount.portCode = portcode;

	};

	if ($stateParams.isedit == 'true') {

		$scope.getDisbursementAcctContainerListview = function(portObj) {
			console.log(portObj);
			// $scope.chareList=[];
			if (portObj.portSequence != undefined) {
				$scope.disbursementAccount.portCode = portObj.id;
			}
			if (portObj.id != undefined) {
				$scope.disbursementAccount.portSequence = portObj.portSequence;
			}
			var portcode = $scope.disbursementAccount.portCode;
			// /////

			var voyageNo = $scope.disbursementAccount.voyageNo.split("-");
			var vessel = voyageNo[0]

			var portCode = $scope.disbursementAccount.portCode.split("-");
			var port = portCode[1];
			var portSequ = portCode[0];
			if (portcode != null && portcode != undefined) {
				if (portcode.indexOf("-") != -1) {
					var portArr = portcode.split("-");
					$scope.disbursementAccount.portCode = portArr[1];
				}
				// ////

				/*
				 * $scope.$watch('disbursementAccount.voyageNo', function(newValue,
				 * oldValue) { if (newValue != '' && newValue != undefined) {
				 * 
				 * $scope.companyCurrency=datas.CurrencyCode;
				 * }).error(function(datas) { }); } });
				 */

			}
			$http.post('app/disbursementaccounting/containerQtyList', $scope.disbursementAccount).success(function(data) {
				console.log("container QTY list");
				console.log(data);
				$scope.disbursementAccount.containerList = data.disbursementAcctBean.containerList;
				$scope.disbursementAccount.arrivalDate = data.disbursementAcctBean.arrivalDate;
				$scope.disbursementAccount.sailedDate = data.disbursementAcctBean.sailedDate;
				$scope.disbursementAccount.indiaPort = data.disbursementAcctBean.indiaPort;
				$scope.disbursementAccount.postpone = data.disbursementAcctBean.postpone;
				$scope.agencyTariffList = data.agencyTariffList;
				$scope.agencyTariffCurrency = data.agencyTariffCurrency;
				console.log("Agency tariff list");
				console.log($scope.agencyTariffList);
				$scope.tempList = data.disbursementAcctBean1.credittables;
				$scope.tempOprList = data.disbursementAcctBean1.operationtables;



				angular.forEach($scope.disbursementAccount.credittables, function(row, index) {


					for (var i = 0; i < $scope.disbursementAccount.credittables.length; i++) {
						$scope.disbursementAccount.credittables[i].rowDisabled = false;
						if ($scope.tempList != null && $scope.tempList != 0) {
							for (var j = 0; j < $scope.tempList.length; j++) {

								if ($scope.disbursementAccount.credittables[i].expense == $scope.tempList[j].expense && $scope.disbursementAccount.credittables[i].expenseType == $scope.tempList[j].expenseType) {
									/*$scope.disbursementAccount.credittables[i].rowDisabled = true;
									console.log("coming status")
									$scope.disbursementAccount.credittables[i].actualtcAmount = $scope.tempList[j].actualtcAmount;
									$scope.disbursementAccount.credittables[i].actualbcAmount = $scope.tempList[j].actualbcAmount;
									$scope.disbursementAccount.credittables[i].tcTax = $scope.tempList[j].tcTax;
									$scope.disbursementAccount.credittables[i].bcTax = $scope.tempList[j].bcTax;
									$scope.disbursementAccount.credittables[i].dtlSeqId = $scope.tempList[j].dtlSeqId;
									$scope.disbursementAccount.credittables[i].exchangeRate = $scope.tempList[j].exchangeRate;
									$scope.disbursementAccount.credittables[i].remarks = $scope.tempList[j].remarks;*/
									$scope.disbursementAccount.credittables[i].daCode = $scope.tempList[j].daCode;

								}

							}
						}
					}

				});


				for (var i = 0; i < $scope.disbursementAccount.operationtables.length; i++) {
					$scope.disbursementAccount.operationtables[i].rowoprDisabled = false;
					if ($scope.tempOprList != null && $scope.tempOprList != 0) {
						for (var j = 0; j < $scope.tempOprList.length; j++) {

							if ($scope.disbursementAccount.operationtables[i].expenseOpr == $scope.tempOprList[j].expenseOpr && $scope.disbursementAccount.operationtables[i].expenseTypeOpr == $scope.tempOprList[j].expenseTypeOpr) {
								/*$scope.disbursementAccount.operationtables[i].rowoprDisabled = true;
								$scope.disbursementAccount.operationtables[i].actualtcAmountOpr = $scope.tempOprList[j].actualtcAmountOpr;
								$scope.disbursementAccount.operationtables[i].actualbcAmountOpr = $scope.tempOprList[j].actualbcAmountOpr;
								$scope.disbursementAccount.operationtables[i].tcTaxOpr = $scope.tempOprList[j].tcTaxOpr;
								$scope.disbursementAccount.operationtables[i].bcTaxOpr = $scope.tempOprList[j].bcTaxOpr;
								$scope.disbursementAccount.operationtables[i].dtlSeqIdOpr = $scope.tempOprList[j].dtlSeqIdOpr;
								$scope.disbursementAccount.operationtables[i].exchangeRateOpr = $scope.tempOprList[j].exchangeRateOpr;
								$scope.disbursementAccount.operationtables[i].remarksOpr = $scope.tempOprList[j].remarksOpr;*/
								$scope.disbursementAccount.operationtables[i].daCodeOpr = $scope.tempOprList[j].daCodeOpr;


							}
							//                            else{
							//                                $scope.disbursementAccount.operationtables[i].actualtcAmountOpr = '';
							//                                $scope.disbursementAccount.operationtables[i].actualbcAmountOpr = '';
							//                            }

						}
					}
					//                    else{
					//                        $scope.disbursementAccount.operationtables[i].actualtcAmountOpr = '';
					//                        $scope.disbursementAccount.operationtables[i].actualbcAmountOpr = '';
					//                    }
				}

				// ///

				/*
				 * if ($stateParams.isedit == 'true') {
				 */
				/*
				 * $scope.disbursementAccount.credittables = []; var exRate = 0; if
				 * ($scope.disbursementAccount.exchangeRate == '') { exRate = 0; }
				 * else { exRate = $scope.disbursementAccount.exchangeRate; }
				 * 
				 * for ( var key in $scope.agencyTariffList) {
				 * 
				 * $scope.addagencyTariffRow('EC005', key,
				 * $scope.agencyTariffList[key], exRate,
				 * ($scope.agencyTariffList[key] * exRate).toFixed(2));
				 *  }
				 * 
				 * angular.forEach($scope.chareList, function(row, index) {
				 * 
				 * if (port == row.portCode && portSequ == row.portseq) {
				 * $scope.disbursementAccount.gstlocal = row.gst;
				 * $scope.disbursementAccount.gst = row.gstlocal * exRate;
				 * $scope.calList = row.calcTariff;
				 * 
				 * angular.forEach($scope.calList, function(value, index) {
				 * 
				 * if (value.chargeUsd != null) { if ($scope.portstatus == true) {
				 * if (value.chargeType == 'AUDIT FEE') {
				 * $scope.addagencyTariffRow('EC001', value.chargeType,
				 * value.chargeUsd, exRate, (value.chargeUsd * exRate).toFixed(2));
				 *  } } else { //
				 * $scope.addagencyTariffRow('EC001',key,key,exRate,(key*exRate).toFixed(2));
				 * $scope.addagencyTariffRow('EC001', value.chargeType,
				 * value.chargeUsd, exRate, (value.chargeUsd * exRate).toFixed(2)); } }
				 * });
				 *  }
				 * 
				 * });
				 */
				/*
				 * angular.forEach($scope.disbursementAccount.credittables,
				 * function(row, index) {
				 * 
				 * for (var i = 0; i <
				 * $scope.disbursementAccount.credittables.length; i++) {
				 * $scope.disbursementAccount.credittables[i].rowDisabled =
				 * false; if ($scope.tempList != null && $scope.tempList != 0) {
				 * for (var j = 0; j < $scope.tempList.length; j++) {
				 * 
				 * if ($scope.disbursementAccount.credittables[i].expense ==
				 * $scope.tempList[j].expense &&
				 * $scope.disbursementAccount.credittables[i].expenseType ==
				 * $scope.tempList[j].expenseType) {
				 * $scope.disbursementAccount.credittables[i].rowDisabled =
				 * true; console.log("coming status")
				 * $scope.disbursementAccount.credittables[i].actualtcAmount =
				 * $scope.tempList[j].actualtcAmount;
				 * $scope.disbursementAccount.credittables[i].actualbcAmount =
				 * $scope.tempList[j].actualbcAmount;
				 * $scope.disbursementAccount.credittables[i].tcTax =
				 * $scope.tempList[j].tcTax;
				 * $scope.disbursementAccount.credittables[i].bcTax =
				 * $scope.tempList[j].bcTax;
				 * $scope.disbursementAccount.credittables[i].dtlSeqId =
				 * $scope.tempList[j].dtlSeqId;
				 * $scope.disbursementAccount.credittables[i].exchangeRate =
				 * $scope.tempList[j].exchangeRate;
				 *  }
				 *  } } } if (row.rowDisabled == false && row.expenseType ==
				 * 'EC001') { row.actualtcAmount = 0.0; row.actualbcAmount =
				 * 0.0; } });
				 */

				if ($stateParams.isedit == 'false') {
					angular.forEach($scope.disbursementAccount.credittables, function(row, index) {

						if (row.expenseType != 'EC005') {
							if (row.expenseType == 'EC001' || row.select == false) {

								row.actualtcAmount = 0.0;
								row.actualbcAmount = 0.0;
							}
						}
					});
				}

				// D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40
				var inCont = $scope.disbursementAccount.containerList[1];
				var outCont = $scope.disbursementAccount.containerList[0];
				$scope.disbursementAccount.inBoundLaden = parseInt(inCont.d20) + parseInt(inCont.r20) + parseInt(inCont.rI20) + parseInt(inCont.oog20) + parseInt(inCont.flexi20) + parseInt(inCont.im20);
				$scope.disbursementAccount.inBoundLaden40 = parseInt(inCont.d40) + parseInt(inCont.d45) + parseInt(inCont.r40) + parseInt(inCont.rI40) + parseInt(inCont.oog40) + parseInt(inCont.flexi40) + parseInt(inCont.im40);
				$scope.disbursementAccount.inBoundEmpty = parseInt(inCont.m20);
				$scope.disbursementAccount.inBoundEmpty40 = parseInt(inCont.m40) + parseInt(inCont.m45);
				$scope.disbursementAccount.outBoundLaden = parseInt(outCont.d20) + parseInt(outCont.r20) + parseInt(outCont.rI20) + parseInt(outCont.oog20) + parseInt(outCont.flexi20) + parseInt(outCont.im20);
				$scope.disbursementAccount.outBoundLaden40 = parseInt(outCont.d40) + parseInt(outCont.d45) + parseInt(outCont.r40) + parseInt(outCont.rI40) + parseInt(outCont.oog40) + parseInt(outCont.flexi40) + parseInt(outCont.im40);
				$scope.disbursementAccount.outBoundEmpty = parseInt(outCont.m20);
				$scope.disbursementAccount.outBoundEmpty40 = parseInt(outCont.m40) + parseInt(outCont.m45);

				$scope.calculateTotalAmount($scope.disbursementAccount.credittables);
				//ADDED BY SUGAND - DA RELATED CHANGES
				$scope.calculateTotalAgencyAmount($scope.disbursementAccount.credittables);
				// END
				$scope.calculategst();
				$scope.calculateAmtBCtoTCAll();
				/*
				 * } else { $scope.calculateAmtBCtoTCAll(); }
				 */
			}).error(function(data) {
			});
			$scope.disbursementAccount.portCode = portcode;
		};
	}





	$scope.checkIsNaN = function(value) {
		if (isNaN(value))
			value = 0

		return value;
	}

	$scope.tcToBcHdrAmtCalculation = function(tcAmount) {

		if (tcAmount != undefined && tcAmount != 0 && tcAmount != '') {
			if ($scope.disbursementAccount.exchangeRate != undefined && $scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {
				var bcAmt = Number((parseFloat(tcAmount) / $scope.disbursementAccount.exchangeRate));
				$scope.disbursementAccount.gstlocalActual = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
				$scope.calculateTotalAmount($scope.disbursementAccount.credittables);
				//ADDED BY SUGAND - DA RELATED CHANGES
				$scope.calculateTotalAgencyAmount($scope.disbursementAccount.credittables);
				// END
				$scope.calculategst();
			} else {
				$scope.agentCorrection.exchangeRate = 1;
				var bcAmt = Number((parseFloat(tcAmount) / $scope.disbursementAccount.exchangeRate));
				$scope.disbursementAccount.gstlocalActual = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
				$scope.calculateTotalAmount($scope.disbursementAccount.credittables);
				//ADDED BY SUGAND - DA RELATED CHANGES
				$scope.calculateTotalAgencyAmount($scope.disbursementAccount.credittables);
				// END
				$scope.calculategst();

			}
		} else {
			$scope.disbursementAccount.gstlocalActual = '';
		}

	}

	$scope.bcToTcHdrAmtCalculation = function(bcAmount) {

		if (bcAmount != undefined && bcAmount != 0 && bcAmount != '') {
			if ($scope.disbursementAccount.tcAmount != undefined && $scope.disbursementAccount.tcAmount != 0 && $scope.disbursementAccount.tcAmount != "") {
				var tcAmount = Number((parseFloat($scope.disbursementAccount.tcAmount) / parseFloat(bcAmount)));
				$scope.disbursementAccount.exchangeRate = parseFloat($scope.checkIsNaN(tcAmount)).toFixed(3);
				// $scope.totalCalculation();
			} else if ($scope.disbursementAccount.exchangeRate != undefined && $scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {
				var tcAmount = Number((parseFloat(bcAmount) * $scope.disbursementAccount.exchangeRate));
				$scope.disbursementAccount.gstActual = parseFloat($scope.checkIsNaN(tcAmount)).toFixed(3);
				$scope.calculateTotalAmount($scope.disbursementAccount.credittables);
				//ADDED BY SUGAND - DA RELATED CHANGES
				$scope.calculateTotalAgencyAmount($scope.disbursementAccount.credittables);
				// END
				$scope.calculategst();

				// $scope.totalCalculation();
			} else {
				row.exchangeRate = 1;
				var bcAmount = Number((parseFloat(bcAmount) * $scope.disbursementAccount.exchangeRate));
				$scope.disbursementAccount.gstActual = parseFloat($scope.checkIsNaN(bcAmount)).toFixed(3);
				$scope.calculateTotalAmount($scope.disbursementAccount.credittables);
				//ADDED BY SUGAND - DA RELATED CHANGES
				$scope.calculateTotalAgencyAmount($scope.disbursementAccount.credittables);
				// END
				$scope.calculategst();

				// $scope.totalCalculation();
			}
		}
	}

	$scope.calculateAmtBCtoTCAll = function() {

		angular.forEach($scope.disbursementAccount.credittables, function(row, index) {
			if (row.bcAmount != "") {
				if (row.exchangeRate != 0 && row.exchangeRate != "" && !isNaN(row.exchangeRate)) {
					console.log("test");
					if (row.isDiabled) {
						row.tcAmount = (row.exchangeRate * parseFloat(row.bcAmount)).toFixed(2);
						$scope.calTaxAmount(row);
					}
					// row.tcAmount =
					// (row.exchangeRate*parseFloat(row.bcAmount)).toFixed(2);
					// $scope.calTaxAmount(row);
					$scope.calculateTotalAmount($scope.disbursementAccount.credittables);
					//ADDED BY SUGAND - DA RELATED CHANGES
					$scope.calculateTotalAgencyAmount($scope.disbursementAccount.credittables);
					// END
					$scope.calculategst();
				} else {
					// row.bcAmount =0;
					row.tcAmount = 0;
					$scope.calTaxAmount(row);
					$scope.calculateTotalAmount($scope.disbursementAccount.credittables);
					//ADDED BY SUGAND - DA RELATED CHANGES
					$scope.calculateTotalAgencyAmount($scope.disbursementAccount.credittables);
					// END
					$scope.calculategst();
				}

			} else {
				row.tcAmount = 0;
				row.bcAmount = 0;
				$scope.calTaxAmount(row);
				$scope.calculateTotalAmount($scope.disbursementAccount.credittables);
				//ADDED BY SUGAND - DA RELATED CHANGES
				$scope.calculateTotalAgencyAmount($scope.disbursementAccount.credittables);
				// END
				$scope.calculategst();
			}
		});
		$scope.calculateTotalAmount($scope.disbursementAccount.credittables);
		//ADDED BY SUGAND - DA RELATED CHANGES
		$scope.calculateTotalAgencyAmount($scope.disbursementAccount.credittables);
		// END
		$scope.calculategst();
	}

	$scope.calculateAmtBCtoTCAllOpr = function() {

		angular.forEach($scope.disbursementAccount.operationtables, function(rowOpr, index) {
			if (rowOpr.bcAmountOpr != "") {
				if ($scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "" && !isNaN($scope.disbursementAccount.exchangeRate)) {
					console.log("test");
					if (rowOpr.isDiabled) {
						rowOpr.tcAmountOpr = (rowOpr.exchangeRateOpr * parseFloat(rowOpr.bcAmountOpr)).toFixed(2);
						$scope.calTaxAmountOpr(rowOpr);
					}
					// row.tcAmount =
					// (row.exchangeRate*parseFloat(row.bcAmount)).toFixed(2);
					// $scope.calTaxAmount(row);
					//$scope.calculateTotalAmountOpr($scope.disbursementAccount.operationtables);
					$scope.calculateTotalAgencyAmountOpr($scope.disbursementAccount.operationtables);
				} else {
					// row.bcAmount =0;
					rowOpr.tcAmountOpr = 0;
					$scope.calTaxAmountOpr(rowOpr);
					//$scope.calculateTotalAmountOpr($scope.disbursementAccount.operationtables);
					$scope.calculateTotalAgencyAmountOpr($scope.disbursementAccount.operationtables);
				}

			} else {
				rowOpr.tcAmountOpr = 0;
				rowOpr.bcAmountOpr = 0;
				$scope.calTaxAmountOpr(rowOpr);
				//$scope.calculateTotalAmountOpr($scope.disbursementAccount.operationtables);
				$scope.calculateTotalAgencyAmountOpr($scope.disbursementAccount.operationtables);
			}
		});
		//$scope.calculateTotalAmountOpr($scope.disbursementAccount.operationtables);
		$scope.calculateTotalAgencyAmountOpr($scope.disbursementAccount.operationtables);
	}

	/*
	 * var d=new Date(); var year=d.getFullYear(); var month=d.getMonth()+1; if
	 * (month<10){ month="0" + month; }; var day=d.getDate(); if(day<10){
	 * day="0" + day; }
	 */
	// $scope.disbursementAccount.disdisbursemnetDate = day + "/" + month + "/"
	// + year;
	$scope.isGST = false;
	$scope.enableTaxComponent = function() {
		// $scope.disbursementAccount.disdisbursemnetDate=$('#disdisbursemnetDate').val();
		if ($scope.disbursementAccount.disdisbursemnetDate != undefined && $scope.disbursementAccount.disdisbursemnetDate.length == 10) {
			var disbursement = $scope.disbursementAccount.disdisbursemnetDate.split('/');
			var dDateObj = new Date(disbursement[2], disbursement[1] - 1, disbursement[0]);
			var serviceTaxLastDate = new Date(2016, 5, 30);
			if (serviceTaxLastDate < dDateObj) {
				$scope.isGST = true;
			} else {
				$scope.isGST = false;
			}
		}
	};
	$scope.calTaxAmount = function(row) {

		if ($scope.isGST == true) {
			if (row.isInterState == true) {
				$scope.calInterStateGSTAmount(row);
			} else {
				$scope.calIntraStateGSTAmount(row);
			}
		} else {
			$scope.calServiceTaxAmount(row);
		}
	}

	$scope.calServiceTaxAmount = function(row) {
		if (row.expense != "ED039" && row.chkIndTax == 'Y') {
			if ($scope.disbursementAccount.indiaPort) {
				if (row.actualtcAmount != '' && row.actualtcAmount != 0) {
					row.serviceTax = ((row.actualtcAmount * $scope.serviceTaxPerc) / 100).toFixed(2);
					row.swachhBharatTax = ((row.actualtcAmount * $scope.swachhBharatTaxPerc) / 100).toFixed(2);
					row.krishiKalyanTax = ((row.actualtcAmount * $scope.krishiKalyanTaxPerc) / 100).toFixed(2);
				} else {
					row.serviceTax = 0;
					row.swachhBharatTax = 0;
					row.krishiKalyanTax = 0;
				}
			} else {

				row.serviceTax = 0;
				row.swachhBharatTax = 0;
				row.krishiKalyanTax = 0;
			}
		} else {
			row.serviceTax = 0;
			row.swachhBharatTax = 0;
			row.krishiKalyanTax = 0;
		}
		var tcTaxVal = (parseFloat(row.serviceTax) + parseFloat(row.swachhBharatTax) + parseFloat(row.krishiKalyanTax)).toFixed(2);
		row.tcTax = tcTaxVal;
		if (row.exchangeRate > 0) {
			row.bcTax = (tcTaxVal / row.exchangeRate).toFixed(2);
		} else {
			row.bcTax = 0;
		}
	}

	$scope.calInterStateGSTAmount = function(row) {

		// alert($scope.disbursementAccount.indiaPort);alert(row.chkIndTax);
		if (row.expense != "ED039" && row.chkIndTax == 'Y') {
			if ($scope.disbursementAccount.indiaPort) {
				if (row.actualtcAmount != '' && row.actualtcAmount != 0) {
					row.iGST = ((row.actualtcAmount * $scope.iGSTPerc) / 100).toFixed(2);
				} else {
					row.iGST = 0;
				}
			} else {
				row.iGST = 0;
			}
		} else {
			row.iGST = 0;
		}
		var tcTaxVal = (parseFloat(row.iGST)).toFixed(2);
		row.tcTax = tcTaxVal;
		if (row.exchangeRate > 0) {
			row.bcTax = (tcTaxVal / row.exchangeRate).toFixed(2);
		} else {
			row.bcTax = 0;
		}

		if ($scope.disbursementAccount.indiaPort) {
			if (row.tcAmount != '' && row.tcAmount != 0) {
				row.bcTaxAsp = ((row.bcAmount * 0.18)).toFixed(2);
				row.tcTaxAsp = ((row.tcAmount * 0.18)).toFixed(2);
			}
		}

	}

	$scope.calIntraStateGSTAmount = function(row) {

		// alert($scope.disbursementAccount.indiaPort);alert(row.chkIndTax);
		if (row.expense != "ED039" && row.chkIndTax == 'Y') {
			if ($scope.disbursementAccount.indiaPort) {
				if (row.actualtcAmount != '' && row.actualtcAmount != 0) {
					row.sGST = ((row.actualtcAmount * $scope.sGSTPerc) / 100).toFixed(2);
					row.cGST = ((row.actualtcAmount * $scope.cGSTPerc) / 100).toFixed(2);

				} else {
					row.sGST = 0;
					row.cGST = 0;
				}
			} else {
				row.sGST = 0;
				row.cGST = 0;
			}
		} else {
			row.sGST = 0;
			row.cGST = 0;
		}
		if ($scope.disbursementAccount.indiaPort) {
			if (row.tcAmount != '' && row.tcAmount != 0) {
				row.bcTaxAsp = ((row.bcAmount * 0.18)).toFixed(2);
				row.tcTaxAsp = ((row.tcAmount * 0.18)).toFixed(2);
			}
		}

		var tcTaxVal = (parseFloat(row.sGST) + parseFloat(row.cGST)).toFixed(2);
		row.tcTax = tcTaxVal;
		if (row.exchangeRate > 0) {
			row.bcTax = (tcTaxVal / row.exchangeRate).toFixed(2);
		} else {
			row.bcTax = 0;
		}
	}

	$scope.chkIndTax = function(row) {
		if (row.chkIndTax == 'N') {
			row.serviceTax = 0;
			row.swachhBharatTax = 0;
			row.krishiKalyanTax = 0;
			row.bcTax = 0;
			row.tcTax = 0;
			row.isInterState = false;
			row.iGST = 0;
			row.sGST = 0;
			row.cGST = 0;
			row.bcTaxAsp = 0;
			row.tcTaxAsp = 0;
		} else {
			$scope.calTaxAmount(row);
		}
		$scope.calculateAmtBCtoTCAll();
	}



	$scope.$watch('disbursementAccount.portCode', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			// if ($stateParams.isedit != 'true') {
			$scope.getOtherCost();
			// }
		}
	});

	$scope.getOtherCost = function() {

		$http.get('app/disbursementaccounting/getOptExpenses').success(function(datas) {
			$scope.OptexpenseTypeList = datas.expCodeList;
			$scope.disbursementAccount.operationtables = [];
			angular.forEach($scope.OptexpenseTypeList, function(rowOpr, index) {
				$scope.addRowOpNew(rowOpr.expenseTypeOpr, rowOpr.expenseOpr, 0, $scope.disbursementAccount.exchangeRate, 0, rowOpr.acctTypeOpr);
			});
			$scope.operationExpTypeDisableCond();

			//  $scope.removeEmptyCost();

		}).error(function(datas) {
		});

	}

	// operation Expense Type Disble Condition ...................

	$scope.operationExpTypeDisableCond = function() {

		angular.forEach($scope.disbursementAccount.operationtables, function(row, index) {

			for (var i = 0; i < $scope.disbursementAccount.operationtables.length; i++) {
				$scope.disbursementAccount.operationtables[i].rowoprDisabled = false;
				if ($scope.tempOprList != null && $scope.tempOprList != 0) {
					for (var j = 0; j < $scope.tempOprList.length; j++) {

						if ($scope.disbursementAccount.operationtables[i].expenseOpr == $scope.tempOprList[j].expenseOpr && $scope.disbursementAccount.operationtables[i].expenseTypeOpr == $scope.tempOprList[j].expenseTypeOpr) {
							$scope.disbursementAccount.operationtables[i].rowoprDisabled = true;
							console.log("coming status")
							$scope.disbursementAccount.operationtables[i].actualtcAmountOpr = $scope.tempOprList[j].actualtcAmountOpr;
							$scope.disbursementAccount.operationtables[i].actualbcAmountOpr = $scope.tempOprList[j].actualbcAmountOpr;
							$scope.disbursementAccount.operationtables[i].tcTaxOpr = $scope.tempOprList[j].tcTaxOpr;
							$scope.disbursementAccount.operationtables[i].bcTaxOpr = $scope.tempOprList[j].bcTaxOpr;
							$scope.disbursementAccount.operationtables[i].dtlSeqIdOpr = $scope.tempOprList[j].dtlSeqIdOpr;
							$scope.disbursementAccount.operationtables[i].exchangeRateOpr = $scope.tempOprList[j].exchangeRateOpr;
							$scope.disbursementAccount.operationtables[i].remarksOpr = $scope.tempOprList[j].remarksOpr;



						}

					}
				}

			}
			//        if (row.rowoprDisabled == false && row.expenseType == 'EC001') {
			//            row.actualtcAmount = 0.0;
			//            row.actualbcAmount = 0.0;
			//        }
			if ($stateParams.isedit == 'true') {

				$http.get('app/disbursementaccounting/getdebitNoteNo?voyageNo=' + $scope.disbursementAccount.voyageNo
					+ "&vessel=" + $scope.disbursementAccount.vesselCode + "&port=" + $scope.disbursementAccount.portCode
					+ "&expense=" + $scope.disbursementAccount.operationtables[index].expenseOpr
					+ "&DAnum=" + $stateParams.disbursementAcctCode).
					success(function(data) {
						$scope.debitNoteNumber123 = data.debitNoteNumber;
						$scope.disbursementAccount.operationtables[index].debitNoteNumberopr = data.debitNoteNumber;

					});
			}
		});

	}

	//........................END ...........................



	$scope.addRowOpNew = function(expType, exp, cost, exRate, tcAmt, acctTypeOpr) {

		var len = $scope.disbursementAccount.operationtables.length;
		var table1 = {
			siNo: 1,
			expenseTypeOpr: expType,
			expenseOpr: exp,
			subGrpCodeOpr: '',
			accountHeadCodeOpr: '',
			subAccountCodeOpr: '',
			invoiceNoOpr: '',
			refIdOpr: '',
			shortDetailOpr: '',
			dtlSeqIdOpr: 0,
			currencyOpr: '',
			exchangeRateOpr: '',
			bcAmountOpr: '',
			tcAmountOpr: '',
			voyageCodeOpr: '',
			vesselCodeOpr: '',
			sectorCodeOpr: '',
			employeeCode: '',
			portCode: '',
			portSequence: '',
			departmentCode: '',
			agentCode: '',
			countryCode: '',
			customerCode: '',
			supplierCode: '',
			designationCode: '',
			costCenter: '',
			companyCode: '',
			quantityGO: '',
			quantityFO: '',
			isVoyage: false,
			isVessel: false,
			isService: false,
			isEmployee: false,
			isPort: false,
			isDepartment: false,
			isAgent: false,
			isLocation: false,
			isCustomer: false,
			isSupplier: false,
			isDesignation: false,
			isCostCenter: false,
			isCompany: false,
			isQuantityGO: false,
			isQuantityFO: false,
			isPortSequence: false,
			isSubAccountCode: false,
			attributeList: [],
			subAccountCodeList: [],
			isDisabled: false,
			rowoprDisabled: '',
			serviceTaxOpr: 0,
			swachhBharatTaxOpr: 0,
			krishiKalyanTaxOpr: 0,
			tcTaxOpr: 0,
			bcTaxOpr: 0,
			chkIndTaxOpr: 'N',
			select: '',
			debitNoteNumberopr: '',
			autoEntryOpr: '',
			postponed: false,
			shortDetail: acctTypeOpr
		};
		table1.siNo = len + 1;
		table1.currencyOpr = $scope.disbursementAccount.currencyCode;
		table1.exchangeRateOpr = $scope.disbursementAccount.exchangeRate;

		// ADDED BY SUGAND

		if ($stateParams.isedit == 'true') {
			if ($scope.disbursementAccount.operationtables.length > 0) {
				//if($scope.disbursementAccount.operationtables.find(p => p.expenseOpr === table1.expenseOpr)) {
				//var index = $scope.disbursementAccount.operationtables.findIndex(x=>x.expenseOpr === $scope.tempListOpr[j].expenseOpr);
				//scope.disbursementAccount.operationtables.splice(index, 1);
				//$scope.disbursementAccount.operationtables.push(table1);

				if ($scope.disbursementAccount.operationtables.find(p => p.expenseOpr === table1.expenseOpr)) {
					var index = $scope.disbursementAccount.operationtables.findIndex(x => x.expenseOpr === table1.expenseOpr);
					$scope.disbursementAccount.operationtables.splice(index, 1);
					$scope.disbursementAccount.operationtables.push(table1);
				}
				//                else{
				//                    $scope.disbursementAccount.operationtables.push(table1);
				//                }

				if ($scope.tempListOpr.length > 0) {
					for (var j = 0; j < $scope.tempListOpr.length; j++) {
						var index = $scope.disbursementAccount.operationtables.findIndex(x => x.expenseOpr === $scope.tempListOpr[j].expenseOpr);

						if (index >= 0) {
							//$scope.disbursementAccount.operationtables[index].rowoprDisabled = true;
							$scope.disbursementAccount.operationtables[index].actualtcAmountOpr = $scope.tempListOpr[j].actualtcAmountOpr;
							$scope.disbursementAccount.operationtables[index].actualbcAmountOpr = $scope.tempListOpr[j].actualbcAmountOpr;
							$scope.disbursementAccount.operationtables[index].tcTaxOpr = $scope.tempListOpr[j].tcTaxOpr;
							$scope.disbursementAccount.operationtables[index].bcTaxOpr = $scope.tempListOpr[j].bcTaxOpr;
							$scope.disbursementAccount.operationtables[index].dtlSeqIdOpr = $scope.tempListOpr[j].dtlSeqIdOpr;
							$scope.disbursementAccount.operationtables[index].exchangeRateOpr = $scope.tempListOpr[j].exchangeRateOpr;
							$scope.disbursementAccount.operationtables[index].remarksOpr = $scope.tempListOpr[j].remarksOpr;
							$scope.disbursementAccount.operationtables[index].daCodeOpr = $scope.tempListOpr[j].daCodeOpr;
							$scope.disbursementAccount.operationtables[index].invoiceNoOpr = $scope.tempListOpr[j].invoiceNoOpr;
							$scope.disbursementAccount.operationtables[index].select = $scope.tempListOpr[j].select;
							$scope.disbursementAccount.operationtables[index].expenseOpr = $scope.tempListOpr[j].expenseOpr;
							$scope.disbursementAccount.operationtables[index].expenseTypeOpr = $scope.tempListOpr[j].expenseTypeOpr;
							$scope.disbursementAccount.operationtables[index].shortDetail = $scope.tempListOpr[j].shortDetail;

							//     $scope.disbursementAccount.operationtables.push(table1);

						} else {
							$scope.disbursementAccount.operationtables.push(table1);
						}
						//                                                                                     

					}
				} else {
					$scope.disbursementAccount.operationtables.push(table1);
				}



				// }else{
				// $scope.disbursementAccount.operationtables.push(table1);
				// }
			} else {
				$scope.disbursementAccount.operationtables.push(table1);
			}

		} else {
			$scope.disbursementAccount.operationtables.push(table1);
		}

		// END
	};

	$scope.addagencyTariffRow = function(expType, exp, cost, exRate, tcAmt) {
		var len = $scope.disbursementAccount.credittables.length;
		var table = {
			siNo: 1,
			expenseType: expType,
			expense: exp,
			subGrpCode: '',
			accountHeadCode: '',
			subAccountCode: '',
			invoiceNo: '',
			refId: '',
			shortDetail: '',
			dtlSeqId: 0,
			currency: '',
			exchangeRate: '',
			bcAmount: cost,
			tcAmount: tcAmt,
			voyageCode: '',
			vesselCode: '',
			sectorCode: '',
			employeeCode: '',
			portCode: '',
			portSequence: '',
			departmentCode: '',
			agentCode: '',
			countryCode: '',
			customerCode: '',
			supplierCode: '',
			designationCode: '',
			costCenter: '',
			companyCode: '',
			quantityGO: '',
			quantityFO: '',
			isVoyage: false,
			isVessel: false,
			isService: false,
			isEmployee: false,
			isPort: false,
			isDepartment: false,
			isAgent: false,
			isLocation: false,
			isCustomer: false,
			isSupplier: false,
			isDesignation: false,
			isCostCenter: false,
			isCompany: false,
			isQuantityGO: false,
			isQuantityFO: false,
			isPortSequence: false,
			isSubAccountCode: false,
			attributeList: [],
			subAccountCodeList: [],
			isDisabled: true,
			rowDisabled: '',
			serviceTax: 0,
			swachhBharatTax: 0,
			krishiKalyanTax: 0,
			tcTax: 0,
			bcTax: 0,
			chkIndTax: 'N',
			actualbcAmount: '',
			actualtcAmount: '',
			allocType: false,
			vendorCode: '',
			select: false,
			bcTaxAsp: 0,
			tcTaxAsp: 0,
			autoEntry: '',
			postponed: false
		};
		table.siNo = len + 1;
		table.currency = $scope.disbursementAccount.currencyCode;
		table.exchangeRate = exRate;
		table.tariffcurrency = '';
		// ADDED BY SUGAND EXPENSES LIST
		if ($stateParams.isedit == 'true') {
			if ($scope.disbursementAccount.credittables.length > 0) {
				if ($scope.disbursementAccount.credittables.find(p => p.expense === table.expense)) {
					var index = $scope.disbursementAccount.credittables.findIndex(x => x.expense === table.expense);
					table.serviceTaxFlag = $scope.disbursementAccount.credittables[index].serviceTaxFlag;
					$scope.disbursementAccount.credittables.splice(index, 1);
					$scope.disbursementAccount.credittables.push(table);
				} else {
					$scope.disbursementAccount.credittables.push(table);
				}



				for (var i = 0; i < $scope.tempList1.length; i++) {
					var index = $scope.disbursementAccount.credittables.findIndex(x => x.expense === $scope.tempList1[i].expense);
					if (index >= 0) {
						$scope.disbursementAccount.credittables[index].select = $scope.tempList1[i].select;
						$scope.disbursementAccount.credittables[index].chkIndTax = $scope.tempList1[i].chkIndTax;
						$scope.disbursementAccount.credittables[index].exchangeRate = $scope.tempList1[i].exchangeRate;
						$scope.disbursementAccount.credittables[index].chargeExpType = $scope.tempList1[i].chargeExpType;
						// ADDED BY SUGAND
						$scope.disbursementAccount.credittables[index].daCode = $scope.tempList1[i].daCode;
						if ($scope.tempList1[i].daCode != null && $scope.tempList1[i].daCode != undefined && $scope.tempList1[i].daCode != '') {
							if ($scope.disbursementAccount.disbursemnetCode != $scope.tempList1[i].daCode) {
								//$scope.disbursementAccount.credittables[index].rowDisabled = true;
								$scope.disbursementAccount.credittables[index].select = false;
							}
						}

						// END
						$scope.disbursementAccount.credittables[index].tcTax = $scope.tempList1[i].tcTax;
						$scope.disbursementAccount.credittables[index].bcTax = $scope.tempList1[i].bcTax;
						$scope.disbursementAccount.credittables[index].invoiceNo = $scope.tempList1[i].invoiceNo;
						$scope.disbursementAccount.credittables[index].actualtcAmount = $scope.tempList1[i].actualtcAmount;
						$scope.disbursementAccount.credittables[index].actualbcAmount = $scope.tempList1[i].actualbcAmount;
						// $scope.disbursementAccount.credittables[index].tcAmount = $scope.tempList1[i].tcAmount;
						// $scope.disbursementAccount.credittables[index].bcAmount = $scope.tempList1[i].bcAmount;
					} else {
						//$scope.disbursementAccount.credittables.push(table);
					}

				}


			} else {
				$scope.disbursementAccount.credittables.push(table);
			}
		} else {
			$scope.disbursementAccount.credittables.push(table);
		}
		$scope.calTaxAmount(table);
	};

	$scope.addagencyTariffRowCurrencyCheck = function(expType, exp, cost, exRate, tcAmt, currency, serviceTaxFlag, chargeExpType) {
		var len = $scope.disbursementAccount.credittables.length;
		var table = {
			siNo: 1,
			expenseType: expType,
			expense: exp,
			subGrpCode: '',
			accountHeadCode: '',
			subAccountCode: '',
			invoiceNo: '',
			refId: '',
			shortDetail: '',
			dtlSeqId: 0,
			currency: '',
			exchangeRate: '',
			bcAmount: cost,
			tcAmount: tcAmt,
			voyageCode: '',
			vesselCode: '',
			sectorCode: '',
			employeeCode: '',
			portCode: '',
			portSequence: '',
			departmentCode: '',
			agentCode: '',
			countryCode: '',
			customerCode: '',
			supplierCode: '',
			designationCode: '',
			costCenter: '',
			companyCode: '',
			quantityGO: '',
			quantityFO: '',
			isVoyage: false,
			isVessel: false,
			isService: false,
			isEmployee: false,
			isPort: false,
			isDepartment: false,
			isAgent: false,
			isLocation: false,
			isCustomer: false,
			isSupplier: false,
			isDesignation: false,
			isCostCenter: false,
			isCompany: false,
			isQuantityGO: false,
			isQuantityFO: false,
			isPortSequence: false,
			isSubAccountCode: false,
			attributeList: [],
			subAccountCodeList: [],
			isDisabled: true,
			rowDisabled: '',
			serviceTax: 0,
			swachhBharatTax: 0,
			krishiKalyanTax: 0,
			tcTax: 0,
			bcTax: 0,
			chkIndTax: 'N',
			actualbcAmount: cost,
			actualtcAmount: tcAmt,
			allocType: false,
			vendorCode: '',
			select: false,
			bcTaxAsp: 0,
			tcTaxAsp: 0,
			autoEntry: '',
			postponed: false,
			chargeExpType: chargeExpType
		};
		table.siNo = len + 1;
		table.currency = $scope.disbursementAccount.currencyCode;
		table.tariffcurrency = currency;
		table.exchangeRate = exRate;
		table.serviceTaxFlag = serviceTaxFlag;
		// ADDED BY SUGAND EXPENSES LIST
		if ($stateParams.isedit == 'true') {
			if ($scope.disbursementAccount.credittables.length > 0) {
				if ($scope.disbursementAccount.credittables.find(p => p.expense === table.expense)) {
					var index = $scope.disbursementAccount.credittables.findIndex(x => x.expense === table.expense);
					$scope.disbursementAccount.credittables.splice(index, 1);
					$scope.disbursementAccount.credittables.push(table);
				} else {
					$scope.disbursementAccount.credittables.push(table);
				}



				for (var i = 0; i < $scope.tempList1.length; i++) {
					var index = $scope.disbursementAccount.credittables.findIndex(x => x.expense === $scope.tempList1[i].expense);
					if (index >= 0) {
						$scope.disbursementAccount.credittables[index].select = $scope.tempList1[i].select;
						$scope.disbursementAccount.credittables[index].chkIndTax = $scope.tempList1[i].chkIndTax;
						$scope.disbursementAccount.credittables[index].exchangeRate = $scope.tempList1[i].exchangeRate;
						// ADDED BY SUGAND
						$scope.disbursementAccount.credittables[index].daCode = $scope.tempList1[i].daCode;
						if ($scope.tempList1[i].daCode != null && $scope.tempList1[i].daCode != undefined && $scope.tempList1[i].daCode != '') {
							if ($scope.disbursementAccount.disbursemnetCode != $scope.tempList1[i].daCode) {
								//$scope.disbursementAccount.credittables[index].rowDisabled = true;
								$scope.disbursementAccount.credittables[index].select = false;
							}
						}

						// END
						$scope.disbursementAccount.credittables[index].tcTax = $scope.tempList1[i].tcTax;
						$scope.disbursementAccount.credittables[index].bcTax = $scope.tempList1[i].bcTax;
						$scope.disbursementAccount.credittables[index].invoiceNo = $scope.tempList1[i].invoiceNo;
						$scope.disbursementAccount.credittables[index].actualtcAmount = $scope.tempList1[i].actualtcAmount;
						$scope.disbursementAccount.credittables[index].actualbcAmount = $scope.tempList1[i].actualbcAmount;
						// $scope.disbursementAccount.credittables[index].tcAmount = $scope.tempList1[i].tcAmount;
						//  $scope.disbursementAccount.credittables[index].bcAmount = $scope.tempList1[i].bcAmount;
					} else {
						//$scope.disbursementAccount.credittables.push(table);
					}

				}


			} else {
				$scope.disbursementAccount.credittables.push(table);
			}
		} else {
			$scope.disbursementAccount.credittables.push(table);
		}
		$scope.calTaxAmount(table);
	};

	/*
	 * $scope.getExchnageRate = function(currencyCode) { console.log("get
	 * exchange rate"); $http.post('app/disbursementaccounting/getExchangeRate',
	 * currencyCode).success(function(data) { console.log("exchange rate");
	 * console.log(data); $scope.disbursementAccount.exchangeRate =
	 * data.exchangeRate; }).error(function(data) { }); };
	 */

	$scope.setExchangeRate = function($item, $model, $label) {
		console.log("::::::::::::::exchange rate::::::::::::::::::");
		console.log($item);
		$scope.disbursementAccount.exchangeRate = $item.exchangeRate;
		console.log($item);
	};

	$scope.fetchAcctHeadDescription = function($item, row, $value) {
		console.log("::::::::::::::getAcctHead::::::::::::::::::");
		console.log($item);
		console.log(row);
		console.log($value);
		row.subGroupAcctCode = $item.id;
		row.subGroupAcct = $item.text;
		row.acctType = $item.acctType;
		console.log(row.subGroupAcct);
		$http.post('app/disbursementaccounting/getAcctHead', $item.acctType).success(function(datas) {
			console.log("::::::::::::::getAcctHead 11111111::::::::::::::::::");
			$scope.acctHeadList = datas;

			console.log($scope.acctHeadList);
		}).error(function(data) {
		});

	};
	$scope.setAcctHeadCode = function($item, row, $value) {
		console.log("::::::::::::::getAcctHead::::::::::::::::::");
		console.log($item);
		console.log(row);
		console.log($value);
		row.accountHeadCode = $item.id;
		row.accountHead = $item.text;
		console.log(row.accountHead);

	};
	$scope.setCurrency = function(obj) {
		// alert("setCurrency");
		console.log("Exchagne reate");
		console.log(obj);

		if (obj.currencyCode != undefined) {
			$scope.disbursementAccount.currencyCode = obj.currencyCode;
		} else {

			if ($stateParams.supplierCode != undefined && $stateParams.supplierCode != "") {
				$scope.disbursementAccount.supplierCode = $stateParams.supplierCode;
			}
			if ($stateParams.companyCode != undefined && $stateParams.companyCode != null) {
				$scope.disbursementAccount.companyCode = $stateParams.companyCode;
			}

			$http.get('app/disbursementaccounting/mda?supplierCode=' + $scope.disbursementAccount.supplierCode + '&companyCode=' + $scope.disbursementAccount.companyCode).success(function(datas) {
				$scope.disbursementAccount.monthOfYear = datas.monthOfYear;
				$scope.companyShortName = datas.shortName;
			}).error(function(datas) {
			});
		}
		if ($scope.disbursementAccount.currencyCode != null && $scope.disbursementAccount.currencyCode != '') {

			$http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode=' + $scope.disbursementAccount.currencyCode).success(function(data) {
				if (data.success) {

					$scope.fromCurrency = data.fromCurrency;
					$scope.toCurrency = data.toCurrency;
				}
			}).error(function(data) {
			});

			$scope.setCurrencyDtl();
		}
		if (obj.exchangeRate != undefined) {
			console.log(obj.exchangeRate);
			$scope.disbursementAccount.exchangeRate = obj.exchangeRate;
		}

	};

	$scope.loadCrTable = function() {
		var containertbl = {};
		containertbl.crTblRow = [{
			containerType: 'Loading',
			M20: 0,
			M40: 0,
			M45: 0,
			D20: 0,
			D40: 0,
			D45: 0,
			R20: 0,
			R40: 0,
			OOG20: 0,
			OOG40: 0,
			RI20: 0,
			RI40: 0,
			totalTues: 0
		}, {
			containerType: 'Discharged',
			M20: 0,
			M40: 0,
			M45: 0,
			D20: 0,
			D40: 0,
			D45: 0,
			R20: 0,
			R40: 0,
			OOG20: 0,
			OOG40: 0,
			RI20: 0,
			RI40: 0,
			totalTues: 0
		}, {
			containerType: 'Total',
			M20: 0,
			M40: 0,
			M45: 0,
			D20: 0,
			D40: 0,
			D45: 0,
			R20: 0,
			R40: 0,
			OOG20: 0,
			OOG40: 0,
			RI20: 0,
			RI40: 0,
			totalTues: 0
		}];
		$scope.disbursementAccount.containerList.push(containertbl);

	}

	$scope.loadCrTable();
	/*
	 * $scope.fetchAcctHeadDescription =
	 * function(accountHeadCode,index,row,acctHeadList){ row.description = "";
	 * if(accountHeadCode!=null){ angular.forEach(acctHeadList, function (item,
	 * key) { if(accountHeadCode==acctHeadList[key].accountHeadCode){
	 * row.description = acctHeadList[key].accountHeadCode+"-
	 * "+acctHeadList[key].accountHeadName; } }); }else{ row.description = ""; } }
	 */
	$scope.reverse = function(id) {
		// alert(id);
	}

	$scope.convertToFloat = function(value) {
		console.log(typeof (value));
		if (value != null && (value != "" || value != 'NaN')) {
			return parseFloat(value);
		} else {
			return 0;
		}
	}
	$scope.cancel = function() {
		if ($stateParams.status === 'P') {
			$state.go('app.finance.transaction.disbursementaccounting.mdaView', {
				agentCode: $stateParams.supplierCode,
				month: parseInt($stateParams.month),
				year: parseInt($stateParams.year),
				companyCode: $stateParams.companyCode,
				companyName: $scope.companyShortName,
				submitStatus: 'Pending',
				status: $stateParams.status
			});
		} else if ($stateParams.status === 'A') {
			$state.go('app.finance.transaction.disbursementaccounting.mdaView', {
				agentCode: $stateParams.supplierCode,
				month: parseInt($stateParams.month),
				year: parseInt($stateParams.year),
				companyCode: $stateParams.companyCode,
				companyName: $scope.companyShortName,
				submitStatus: 'Submitted',
				status: $stateParams.status
			});
		} else if ($stateParams.status === 'add') {
			$state.go('app.finance.transaction.disbursementaccounting.mdaAdd', {
				agentCode: $stateParams.supplierCode,
				month: parseInt($stateParams.month),
				year: parseInt($stateParams.year),
				companyCode: $stateParams.companyCode,
				companyName: $scope.companyShortName
			});
		} else if ($stateParams.status === 'Pending') {
			$state.go('app.finance.transaction.disbursementaccounting.mdaEdit', {
				agentCode: $stateParams.supplierCode,
				month: parseInt($stateParams.month),
				year: parseInt($stateParams.year),
				companyCode: $stateParams.companyCode,
				companyName: $scope.companyShortName,
				submitStatus: $stateParams.status
			});
		} else if ($stateParams.status === 'Submitted') {
			$state.go('app.finance.transaction.disbursementaccounting.mdaEdit', {
				agentCode: $stateParams.supplierCode,
				month: parseInt($stateParams.month),
				year: parseInt($stateParams.year),
				companyCode: $stateParams.companyCode,
				companyName: $scope.companyShortName,
				submitStatus: $stateParams.status
			});
		} else {
			// ADDED BY SUGAND
			if ($stateParams.mdastatus === 'add') {
				$state.go('app.finance.transaction.disbursementaccounting.mdaAdd', {
					agentCode: $scope.disbursementAccount.supplierCode,
					month: $scope.disbursementAccount.month,
					year: $scope.disbursementAccount.year,
					companyCode: $scope.disbursementAccount.companyCode,
					companyName: $scope.companyShortName
				});
			} else if ($stateParams.mdastatus === 'Pending') {
				$state.go('app.finance.transaction.disbursementaccounting.mdaEdit', {
					agentCode: $scope.disbursementAccount.supplierCode,
					month: $scope.disbursementAccount.month,
					year: $scope.disbursementAccount.year,
					companyCode: $scope.disbursementAccount.companyCode,
					companyName: $scope.companyShortName,
					submitStatus: $stateParams.mdastatus
				});
			} else {
				$location.path('/transaction/accountpayables/disbursementaccountingt/list');
			}
			// END
		}



	};

	$scope.getDropdownvalue = function() {
		// alert($('#form_code_id').val());
		$http.get('app/usermaster/getCompanyList?formCode=' + 'F0170').success(function(datas) {
			$scope.companyList = [];
			var ii = 0;
			console.log("disbursement company");
			console.log(datas);
			var company1 = $filter('filter')(datas, {
				text: 'SSP-SIN'
			})[0];
			var company2 = $filter('filter')(datas, {
				text: 'MARSALINER-FDR'
			})[0];
			var company3 = $filter('filter')(datas, {
				text: 'SSP-MALAYSIA'
			})[0];
			var company4 = $filter('filter')(datas, {
				text: 'MARSALINER-SIN'
			})[0];
			var company5 = $filter('filter')(datas, {
				text: 'MARSALINER-MALAYSIA'
			})[0];
			if (company1 != undefined) {
				$scope.companyList.push(company1);
			}
			if (company2 != undefined) {
				$scope.companyList.push(company2);
				ii = 1;
			}
			if (company3 != undefined) {
				$scope.companyList.push(company3);
			}
			if (company4 != undefined) {
				$scope.companyList.push(company4);
			}
			if (company5 != undefined) {
				$scope.companyList.push(company5);
			}

			if (ii == 0) {
				var data1 = {
					baseCompany: 0,
					companyCode: null,
					companyCodesMapped: null,
					companyUserId: 0,
					filename: null,
					id: "C0001",
					moduleCode: null,
					text: "MARSALINER-FDR",
					userId: null,
					userName: null
				}

				$scope.companyList.push(data1);
			}

			console.log("companyList");
			console.log($scope.companyList);
			var foundItemDest = $filter('filter')($scope.companyList, {
				baseCompany: 0
			})[0];

			if ($scope.disbursementAccount.companyCode == undefined || $scope.disbursementAccount.companyCode == "" || $scope.disbursementAccount.companyCode == null) {
				$scope.disbursementAccount.companyCode = foundItemDest.id;
			}


			if ($stateParams.companyCode != undefined && $stateParams.companyCode != "") {
				$scope.disbursementAccount.companyCode = $stateParams.companyCode;
			}

		}).error(function(datas) {
		});
		$http.get('app/disbursementaccounting/getExpense').success(function(datas) {
			$scope.expenseTypeList = datas;
		}).error(function(datas) {
		});
		$http.get('app/disbursementaccounting/getOperationExpense').success(function(datas) {
			$scope.OperationexpenseTypeList = datas;
		}).error(function(datas) {
		});

		/*
		 * $http.get('app/purchaseinvoice/getSupplierList').success(function(datas) {
		 * $scope.supplierList = datas; }).error(function(datas) { });
		 */

		$http.get('app/purchaseinvoice/getPurchaseNo').success(function(datas) {
			$scope.purchaseOrderList = datas;
		}).error(function(datas) {
		});

		$http.get('app/purchaseinvoice/getAccountList').success(function(datas) {
			$scope.accountList = datas;
			$scope.accountListData = $scope.accountList;

		}).error(function(datas) {
		});

		$http.get('app/purchaseinvoice/getSubAccountList').success(function(datas) {
			$scope.subAccountList = datas;
		}).error(function(datas) {
		});

		/*
		 * $http.get('app/purchaseinvoice/getCurrencyList').success(function(datas) {
		 * $scope.currencyList = datas; }).error(function(datas) { });
		 * 
		 * 
		 * $http.get('app/commonUtility/getVoyageList').success(function(datas) {
		 * $scope.voyageList = datas; }).error(function(datas) { });
		 * 
		 * $http.get('app/commonUtility/getVesselList').success(function(datas) {
		 * $scope.vesselList = datas; }).error(function(datas) { });
		 * 
		 * $http.get('app/commonUtility/getSectorList').success(function(datas) {
		 * $scope.sectorList = datas; }).error(function(datas) { });
		 * 
		 * $http.get('app/commonUtility/getEmployeeList').success(function(datas) {
		 * $scope.employeeList = datas; }).error(function(datas) { });
		 * 
		 * $http.get('app/commonUtility/getPortList').success(function(datas) {
		 * $scope.portList = datas; }).error(function(datas) { });
		 * 
		 * $http.get('app/commonUtility/getDepartmentList').success(function(datas) {
		 * $scope.departmentList = datas; }).error(function(datas) { });
		 * 
		 * $http.get('app/commonUtility/getAgentList').success(function(datas) {
		 * $scope.agentList = datas; }).error(function(datas) { });
		 * 
		 * $http.get('app/commonUtility/getCountryList').success(function(datas) {
		 * $scope.countryList = datas; }).error(function(datas) { });
		 * 
		 * $http.get('app/commonUtility/getCustomerList').success(function(datas) {
		 * $scope.customerList = datas; }).error(function(datas) { });
		 * 
		 * $http.get('app/commonUtility/getDesignationList').success(function(datas) {
		 * $scope.designationList = datas; }).error(function(datas) { });
		 */
		if ($stateParams.companyCode != undefined && $stateParams.companyCode != "") {
			$scope.disbursementAccount.companyCode = $stateParams.companyCode;
		}


	};

	$scope.getDropdownvalue();

	$scope.loadTable = function() {

		var table = {};
		table = {
			siNo: 1,
			expenseType: '',
			expense: '',
			subGrpCode: '',
			accountHeadCode: '',
			subAccountCode: '',
			invoiceNo: '',
			refId: '',
			shortDetail: '',
			dtlSeqId: 0,
			currency: '',
			exchangeRate: '',
			bcAmount: '',
			tcAmount: '',
			voyageCode: '',
			vesselCode: '',
			sectorCode: '',
			employeeCode: '',
			portCode: '',
			portSequence: '',
			departmentCode: '',
			agentCode: '',
			countryCode: '',
			customerCode: '',
			supplierCode: '',
			designationCode: '',
			costCenter: '',
			companyCode: '',
			quantityGO: '',
			quantityFO: '',
			isVoyage: false,
			isVessel: false,
			isService: false,
			isEmployee: false,
			isPort: false,
			isDepartment: false,
			isAgent: false,
			isLocation: false,
			isCustomer: false,
			isSupplier: false,
			isDesignation: false,
			isCostCenter: false,
			isCompany: false,
			isQuantityGO: false,
			isQuantityFO: false,
			isPortSequence: false,
			isSubAccountCode: false,
			attributeList: [],
			subAccountCodeList: [],
			isDisabled: false,

			serviceTax: 0,
			swachhBharatTax: 0,
			krishiKalyanTax: 0,
			tcTax: 0,
			bcTax: 0,
			chkIndTax: 'N',
			select: ''
		};

		// $scope.disbursementAccount.credittables.push(table);

	}

	$scope.loadTable();

	$scope.addRow = function(credittables) {

		var len = credittables.length;
		var table = {
			siNo: 1,
			expenseType: '',
			expense: '',
			subGrpCode: '',
			accountHeadCode: '',
			subAccountCode: '',
			invoiceNo: '',
			refId: '',
			shortDetail: '',
			dtlSeqId: 0,
			currency: '',
			exchangeRate: '',
			bcAmount: 0,
			tcAmount: 0,
			voyageCode: '',
			vesselCode: '',
			sectorCode: '',
			employeeCode: '',
			portCode: '',
			portSequence: '',
			departmentCode: '',
			agentCode: '',
			countryCode: '',
			customerCode: '',
			supplierCode: '',
			designationCode: '',
			costCenter: '',
			companyCode: '',
			quantityGO: '',
			quantityFO: '',
			isVoyage: false,
			isVessel: false,
			isService: false,
			isEmployee: false,
			isPort: false,
			isDepartment: false,
			isAgent: false,
			isLocation: false,
			isCustomer: false,
			isSupplier: false,
			isDesignation: false,
			isCostCenter: false,
			isCompany: false,
			isQuantityGO: false,
			isQuantityFO: false,
			isPortSequence: false,
			isSubAccountCode: false,
			attributeList: [],
			subAccountCodeList: [],
			isDisabled: false,

			serviceTax: 0,
			swachhBharatTax: 0,
			krishiKalyanTax: 0,
			iGst: 0,
			sGst: 0,
			cGst: 0,
			isInterState: true,
			tcTax: 0,
			bcTax: 0,
			chkIndTax: 'N',
			vendorCode: '',
			select: false
		};
		table.siNo = len + 1;
		table.currency = $scope.disbursementAccount.currencyCode;
		table.exchangeRate = $scope.disbursementAccount.exchangeRate;
		credittables.push(table);
	};
	var list = [];

	$scope.removeRow = function(credittables) {

		$scope.tablerow = [];
		angular.forEach(credittables, function(row, index) {
			var check = row.select;
			console.log(index);
			if (check == undefined || check == "") {
				$scope.tablerow.push(row);
			} else {
				list.push(row.dtlSeqId);
			}
		});
		$scope.disbursementAccount.credittables = $scope.tablerow;
		$scope.calculateTotalAmount($scope.disbursementAccount.credittables);
		//ADDED BY SUGAND - DA RELATED CHANGES
		$scope.calculateTotalAgencyAmount($scope.disbursementAccount.credittables);
		// END
		$scope.calculategst();
	};

	$scope.loadTable = function() {

		var table1 = {};
		table1 = {
			siNo: 1,
			expenseTypeOpr: '',
			expenseOpr: '',
			subGrpCodeOpr: '',
			accountHeadCodeOpr: '',
			subAccountCodeOpr: '',
			invoiceNoOpr: '',
			refIdOpr: '',
			shortDetailOpr: '',
			dtlSeqIdOpr: 0,
			currencyOpr: '',
			exchangeRateOpr: '',
			bcAmountOpr: '',
			tcAmountOpr: '',
			voyageCodeOpr: '',
			vesselCodeOpr: '',
			sectorCodeOpr: '',
			employeeCode: '',
			portCode: '',
			portSequence: '',
			departmentCode: '',
			agentCode: '',
			countryCode: '',
			customerCode: '',
			supplierCode: '',
			designationCode: '',
			costCenter: '',
			companyCode: '',
			quantityGO: '',
			quantityFO: '',
			isVoyage: false,
			isVessel: false,
			isService: false,
			isEmployee: false,
			isPort: false,
			isDepartment: false,
			isAgent: false,
			isLocation: false,
			isCustomer: false,
			isSupplier: false,
			isDesignation: false,
			isCostCenter: false,
			isCompany: false,
			isQuantityGO: false,
			isQuantityFO: false,
			isPortSequence: false,
			isSubAccountCode: false,
			attributeList: [],
			subAccountCodeList: [],
			isDisabled: false,
			serviceTaxOpr: 0,
			swachhBharatTaxOpr: 0,
			krishiKalyanTaxOpr: 0,
			tcTaxOpr: 0,
			bcTaxOpr: 0,
			chkIndTaxOpr: 'N',
			select: '',
			vendorCodeOpr: ''
		};

		// $scope.disbursementAccount.operationtables.push(table1);

	}

	$scope.loadTable();

	$scope.addRowOp = function(operationtables) {

		var len = operationtables.length;
		var table1 = {
			siNo: 1,
			expenseTypeOpr: '',
			expenseOpr: '',
			subGrpCodeOpr: '',
			accountHeadCodeOpr: '',
			subAccountCodeOpr: '',
			invoiceNoOpr: '',
			refIdOpr: '',
			shortDetailOpr: '',
			dtlSeqIdOpr: 0,
			currencyOpr: '',
			exchangeRateOpr: '',
			bcAmountOpr: '',
			tcAmountOpr: '',
			voyageCodeOpr: '',
			vesselCodeOpr: '',
			sectorCodeOpr: '',
			employeeCode: '',
			portCode: '',
			portSequence: '',
			departmentCode: '',
			agentCode: '',
			countryCode: '',
			customerCode: '',
			supplierCode: '',
			designationCode: '',
			costCenter: '',
			companyCode: '',
			quantityGO: '',
			quantityFO: '',
			isVoyage: false,
			isVessel: false,
			isService: false,
			isEmployee: false,
			isPort: false,
			isDepartment: false,
			isAgent: false,
			isLocation: false,
			isCustomer: false,
			isSupplier: false,
			isDesignation: false,
			isCostCenter: false,
			isCompany: false,
			isQuantityGO: false,
			isQuantityFO: false,
			isPortSequence: false,
			isSubAccountCode: false,
			attributeList: [],
			subAccountCodeList: [],
			isDisabled: false,
			serviceTaxOpr: 0,
			swachhBharatTaxOpr: 0,
			krishiKalyanTaxOpr: 0,
			tcTaxOpr: 0,
			bcTaxOpr: 0,
			chkIndTaxOpr: 'N',
			select: ''
		};
		table1.siNo = len + 1;
		table1.currencyOpr = $scope.disbursementAccount.currencyCode;
		table1.exchangeRateOpr = $scope.disbursementAccount.exchangeRate;
		operationtables.push(table1);
	};
	var list = [];

	$scope.removeRowOp = function(operationtables) {

		$scope.tablerow = [];
		angular.forEach(operationtables, function(rowOpr, index) {
			var check = rowOpr.select;
			console.log(index);
			if (check == undefined || check == "") {
				$scope.tablerow.push(rowOpr);
			} else {
				list.push(rowOpr.dtlSeqIdOpr);
			}
		});
		$scope.disbursementAccount.operationtables = $scope.tablerow;
		//$scope.calculateTotalAmountOpr($scope.disbursementAccount.operationtables);
		$scope.calculateTotalAgencyAmountOpr($scope.disbursementAccount.operationtables);
	};

	// BC to TC Amt on header
	$scope.amountCalculation = function(bcamount) {

		if (bcamount > 0) {
			if ($scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {
				$scope.disbursementAccount.exchangeRate = ($scope.disbursementAccount.tcAmount / parseFloat(bcamount)).toFixed(2);
			}
			if ($scope.disbursementAccount.tcAmount == 0) {
				// $scope.disbursementAccount.exchangeRate=1;
				$scope.disbursementAccount.tcAmount = parseFloat(bcamount) * $scope.disbursementAccount.exchangeRate;
			} else {
				// $scope.disbursementAccount.exchangeRate=1.0;
				$scope.disbursementAccount.exchangeRate = ($scope.disbursementAccount.tcAmount / parseFloat(bcamount)).toFixed(2);
			}
		} else {
		}
	}

	// TC to BC Amt on header
	$scope.amountLocalCalculation = function(amountLocal) {
		if ($scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {
			var bcAmt = parseFloat(amountLocal) / $scope.disbursementAccount.exchangeRate;
			$scope.disbursementAccount.amountUsd = parseFloat(bcAmt).toFixed(2);
		} else {
			// $scope.disbursementAccount.exchangeRate=1.0;
			var bcAmt = parseFloat(amountLocal) / $scope.disbursementAccount.exchangeRate;
			$scope.disbursementAccount.amountUsd = parseFloat(bcAmt).toFixed(2);
		}

	}

	/**
	 * Calculate bc and tc amount with Exchange Rate
	 */

	$scope.exchageratehdrVal = function(excahgerate) {
		if (excahgerate > 0) {
			console.log("from currency: " + $scope.fromCurrency + " : " + $scope.toCurrency);
			if (parseFloat(excahgerate) < $scope.fromCurrency || parseFloat(excahgerate) > $scope.toCurrency) {
				logger.logError("Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
				$scope.disbursementAccount.exchangeRate = 0;
			}

		}
	}

	$scope.exchageratehdr = function(excahgerate) {
		if (excahgerate > 0) {

			$scope.calculateTotalAmount($scope.disbursementAccount.credittables);
			//ADDED BY SUGAND - DA RELATED CHANGES
			$scope.calculateTotalAgencyAmount($scope.disbursementAccount.credittables);
			// END
			$scope.calculategst();
		}

		/*
		 * if(excahgerate>0){ console.log("exchagne hdr="+excahgerate);
		 * if(!isNaN($scope.disbursementAccount.amountLocal)){
		 * console.log("exchagne hdr="+excahgerate); var bcAmt =
		 * Math.floor(((isNaN(parseFloat(
		 * $scope.disbursementAccount.amountLocal, 10))?0:
		 * $scope.disbursementAccount.amountLocal) /
		 * parseFloat(excahgerate))*100)/100; //var tcAmt =
		 * Math.floor(((isNaN(parseFloat($scope.disbursementAccount.amountUsd,
		 * 10))?0:$scope.disbursementAccount.amountUsd) *
		 * parseFloat(excahgerate))*100)/100; console.log("exchagne hdr bc
		 * amt="+isNaN($scope.disbursementAccount.amountLocal)); //
		 * $scope.disbursementAccount.amountLocal =
		 * parseFloat(tcAmt).toFixed(2); $scope.disbursementAccount.amountUsd =
		 * parseFloat(bcAmt).toFixed(2); }else{
		 * $scope.calculateTotalAmount($scope.disbursementAccount.credittables); }
		 * 
		 * if(!isNaN($scope.disbursementAccount.amountUsd)){ // var bcAmt =
		 * Math.floor(((isNaN(parseFloat(
		 * $scope.disbursementAccount.amountLocal, 10))?0:
		 * $scope.disbursementAccount.amountLocal) /
		 * parseFloat(excahgerate))*100)/100; var tcAmt =
		 * Math.floor(((isNaN(parseFloat($scope.disbursementAccount.amountUsd,
		 * 10))?0:$scope.disbursementAccount.amountUsd) *
		 * parseFloat(excahgerate))*100)/100; console.log("exchagne hdr bc
		 * amt="+isNaN($scope.disbursementAccount.amountLocal));
		 * $scope.disbursementAccount.amountLocal =
		 * parseFloat(tcAmt).toFixed(2); // $scope.disbursementAccount.amountUsd =
		 * parseFloat(bcAmt).toFixed(2); }else{
		 * $scope.calculateTotalAmount($scope.disbursementAccount.credittables); } }
		 */

	}

	/**
	 * amount calculation on detail table
	 */

	// BC to TC, exgRate on detail
	$scope.amountCalculationBCTable = function(bcAmount, index, row) {

		if (row.bcAmount != "" && !isNaN(row.bcAmount)) {
			if (parseFloat(row.tcAmount) != 0 && row.tcAmount != "" && !isNaN(row.tcAmount)) {
				console.log("test");
				row.exchangeRate = (parseFloat(row.tcAmount) / parseFloat(bcAmount)).toFixed(2);
				$scope.calTaxAmount(row);
				$scope.calculateTotalAmount($scope.disbursementAccount.credittables);
				//ADDED BY SUGAND - DA RELATED CHANGES
				$scope.calculateTotalAgencyAmount($scope.disbursementAccount.credittables);
				// END
				$scope.calculategst();
			} else {
				row.bcAmount = 0;
				row.exchangeRate = 0;
				$scope.calTaxAmount(row);
				$scope.calculateTotalAmount($scope.disbursementAccount.credittables);
				//ADDED BY SUGAND - DA RELATED CHANGES
				$scope.calculateTotalAgencyAmount($scope.disbursementAccount.credittables);
				// END
				$scope.calculategst();
				logger.logError("Please enter the TC Amount in Row" + (index + 1));
			}
		} else {
			row.tcAmount = 0;
			$scope.calTaxAmount(row);
			$scope.calculateTotalAmount($scope.disbursementAccount.credittables);
			//ADDED BY SUGAND - DA RELATED CHANGES
			$scope.calculateTotalAgencyAmount($scope.disbursementAccount.credittables);
			// END
			$scope.calculategst();
			logger.logError("Please enter the BC Amount in Row" + (index + 1));
		}
	}

	// BC to ExchRate on detail
	$scope.bcToExchangeRate = function(bcAmount, index, row) {

		if (row.bcAmount != "" && !isNaN(row.bcAmount)) {
			if (row.exchangeRate != 0 && row.exchangeRate != "" && !isNaN(row.exchangeRate)) {
				console.log("test");
				row.tcAmount = (row.exchangeRate * parseFloat(bcAmount)).toFixed(2);
				$scope.calculateTotalAmount($scope.disbursementAccount.credittables);
				//ADDED BY SUGAND - DA RELATED CHANGES
				$scope.calculateTotalAgencyAmount($scope.disbursementAccount.credittables);
				// END
				$scope.calculategst();
			} else {
				row.bcAmount = 0;
				row.tcAmount = 0;
				$scope.calculateTotalAmount($scope.disbursementAccount.credittables);
				//ADDED BY SUGAND - DA RELATED CHANGES
				$scope.calculateTotalAgencyAmount($scope.disbursementAccount.credittables);
				// END
				$scope.calculategst();
			}
		} else {
			row.tcAmount = 0;
			$scope.calculateTotalAmount($scope.disbursementAccount.credittables);
			//ADDED BY SUGAND - DA RELATED CHANGES
			$scope.calculateTotalAgencyAmount($scope.disbursementAccount.credittables);
			// END
			$scope.calculategst();
		}
	}

	// tc to bc amt on detail
	$scope.amountCalculationTCTable = function(tcAmount, index, row) {
		if (row.expenseType == "" || row.expenseType == null || row.expenseType == undefined) {
			row.bcAmount = 0;
			row.tcAmount = 0;
			logger.logerror("Please select Expense Type");
		}
		if (!isNaN(tcAmount)) {
			if (parseFloat(row.exchangeRate) != 0 && row.exchangeRate != "" && !isNaN(row.exchangeRate)) {
				// var bcAmt = Math.floor((parseFloat(tcAmount) /
				// row.exchangeRate)*100)/100;
				var bcAmt = parseFloat(tcAmount) / row.exchangeRate;
				row.bcAmount = parseFloat(bcAmt).toFixed(2);
				$scope.calTaxAmount(row);
				$scope.calculateTotalAmount($scope.disbursementAccount.credittables);
				//ADDED BY SUGAND - DA RELATED CHANGES
				$scope.calculateTotalAgencyAmount($scope.disbursementAccount.credittables);
				// END
				$scope.calculategst();
			} else {
				// row.exchangeRate=1.0;
				// var bcAmt = Math.floor((parseFloat(tcAmount) /
				// row.exchangeRate)*100/100);
				row.bcAmount = 0;
				row.tcAmount = 0;
				$scope.calTaxAmount(row);
				$scope.calculateTotalAmount($scope.disbursementAccount.credittables);
				//ADDED BY SUGAND - DA RELATED CHANGES
				$scope.calculateTotalAgencyAmount($scope.disbursementAccount.credittables);
				// END
				$scope.calculategst();
				logger.logError("Please enter the Exchange Rate in Row" + (index + 1));
			}
		} else {
			row.bcAmount = 0;
			$scope.calTaxAmount(row);
			$scope.calculateTotalAmount($scope.disbursementAccount.credittables);
			//ADDED BY SUGAND - DA RELATED CHANGES
			$scope.calculateTotalAgencyAmount($scope.disbursementAccount.credittables);
			// END
			$scope.calculategst();
			logger.logError("Please enter the TC Amount in Row" + (index + 1));
		}
	}

	// tc to bc amt on detail
	$scope.bcAmtCalcChangeCurrency = function(tcAmount, exchangeRate, indx) {
		if (!isNaN(tcAmount)) {
			if (exchangeRate != 0 && exchangeRate != "" && !isNaN(exchangeRate)) {
				// var bcAmt = Math.floor((parseFloat(tcAmount) /
				// row.exchangeRate)*100)/100;
				var bcAmt = parseFloat(tcAmount) / exchangeRate;
				$scope.disbursementAccount.credittables[indx].bcAmount = parseFloat(bcAmt).toFixed(2);
				$scope.calculateTotalAmount($scope.disbursementAccount.credittables);
				//ADDED BY SUGAND - DA RELATED CHANGES
				$scope.calculateTotalAgencyAmount($scope.disbursementAccount.credittables);
				// END
				$scope.calculategst();
			} else {
				// row.exchangeRate=1.0;
				// var bcAmt = Math.floor((parseFloat(tcAmount) /
				// row.exchangeRate)*100/100);
				$scope.disbursementAccount.credittables[indx].bcAmount = 0;
				$scope.disbursementAccount.credittables[indx].tcAmount = 0;
				$scope.calculateTotalAmount($scope.disbursementAccount.credittables);
				//ADDED BY SUGAND - DA RELATED CHANGES
				$scope.calculateTotalAgencyAmount($scope.disbursementAccount.credittables);
				// END
				$scope.calculategst();
			}
		} else {
			row.bcAmount = 0;

			$scope.calculateTotalAmount($scope.disbursementAccount.credittables);
			//ADDED BY SUGAND - DA RELATED CHANGES
			$scope.calculateTotalAgencyAmount($scope.disbursementAccount.credittables);
			// END
			$scope.calculategst();
		}
	}
	$scope.amountCalculationexchangeVal = function(exchagerate, index, row) {
		if (exchagerate > 0) {
			if (parseFloat(exchagerate) < $scope.fromCurrency || parseFloat(exchagerate) > $scope.toCurrency) {
				logger.logError("Row " + row.siNo + " : Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
				//row.exchangeRate = 0;
				row.exchangeRate = $scope.disbursementAccount.exchangeRate;
			}
			$scope.calTaxAmount(row);
			$scope.amountCalculationexchange(exchagerate, index, row);
		}
	}

	$scope.amountCalculationexchange = function(exchagerate, index, row) {

		if (row.isDisabled) {

			if (exchagerate > 0) {

				if (isNaN(parseFloat(row.tcAmount, 10))) {
					if (isNaN(parseFloat(row.bcAmount, 10))) {
						var bcAmt = (isNaN(parseFloat(row.tcAmount, 10)) ? 0 : row.tcAmount) / parseFloat(exchagerate);
						var tcAmt = (isNaN(parseFloat(row.bcAmount, 10)) ? 0 : row.bcAmount) * parseFloat(exchagerate);

						row.bcAmount = parseFloat(bcAmt).toFixed(2);
						row.tcAmount = parseFloat(tcAmt).toFixed(2);
					} else {
						var tcAmt = (isNaN(parseFloat(row.bcAmount, 10)) ? 0 : row.bcAmount) * parseFloat(exchagerate);
						row.tcAmount = parseFloat(tcAmt).toFixed(2);
					}
				} else {
					// ADDED BY SUGAND
					if ((row.expenseType == 'EC005' && $scope.agencyTariffCurrency == 'USD') || (row.expenseType == 'EC001' && row.tariffcurrency == 'USD')) {
						var tcAmt = (isNaN(parseFloat(row.bcAmount, 10)) ? 0 : row.bcAmount) * parseFloat(exchagerate);
						row.tcAmount = parseFloat(tcAmt).toFixed(2);
					} else {
						var bcAmt = (isNaN(parseFloat(row.tcAmount, 10)) ? 0 : row.tcAmount) / parseFloat(exchagerate);
						row.bcAmount = parseFloat(bcAmt).toFixed(2);
					}

				}
			}

			$scope.amountCalcBctoTc(exchagerate, index, row);
		} else {
			if (exchagerate > 0) {

				if (isNaN(parseFloat(row.tcAmount, 10))) {
					if (isNaN(parseFloat(row.bcAmount, 10))) {
						var bcAmt = (isNaN(parseFloat(row.tcAmount, 10)) ? 0 : row.tcAmount) / parseFloat(exchagerate);
						var tcAmt = (isNaN(parseFloat(row.bcAmount, 10)) ? 0 : row.bcAmount) * parseFloat(exchagerate);

						row.bcAmount = parseFloat(bcAmt).toFixed(2);
						row.tcAmount = parseFloat(tcAmt).toFixed(2);
					} else {
						var tcAmt = (isNaN(parseFloat(row.bcAmount, 10)) ? 0 : row.bcAmount) * parseFloat(exchagerate);
						row.tcAmount = parseFloat(tcAmt).toFixed(2);
					}
				} else {
					var bcAmt = (isNaN(parseFloat(row.tcAmount, 10)) ? 0 : row.tcAmount) / parseFloat(exchagerate);
					row.bcAmount = parseFloat(bcAmt).toFixed(2);
				}

				// For Actual Amount

				if (isNaN(parseFloat(row.actualtcAmount, 10))) {
					if (isNaN(parseFloat(row.actualbcAmount, 10))) {
						var bcAmt = (isNaN(parseFloat(row.actualtcAmount, 10)) ? 0 : row.actualtcAmount) / parseFloat(exchagerate);
						var tcAmt = (isNaN(parseFloat(row.actualbcAmount, 10)) ? 0 : row.actualbcAmount) * parseFloat(exchagerate);

						row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
						row.actualtcAmount = parseFloat(tcAmt).toFixed(2);
					} else {
						var tcAmt = (isNaN(parseFloat(row.actualbcAmount, 10)) ? 0 : row.actualbcAmount) * parseFloat(exchagerate);
						row.actualtcAmount = parseFloat(tcAmt).toFixed(2);
					}
				} else {
					var bcAmt = (isNaN(parseFloat(row.actualtcAmount, 10)) ? 0 : row.actualtcAmount) / parseFloat(exchagerate);
					row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
				}

				$scope.calculateTotalAmount($scope.disbursementAccount.credittables);
				//ADDED BY SUGAND - DA RELATED CHANGES
				$scope.calculateTotalAgencyAmount($scope.disbursementAccount.credittables);
				// END
				$scope.calculategst();
			} else {
				row.actualbcAmount = 0;
				$scope.calculateTotalAmount($scope.disbursementAccount.credittables);
				//ADDED BY SUGAND - DA RELATED CHANGES
				$scope.calculateTotalAgencyAmount($scope.disbursementAccount.credittables);
				// END
				$scope.calculategst();
			}
		}
	}

	$scope.calculategst = function() {

		if ($scope.disbursementAccount.gstActual != undefined && $scope.disbursementAccount.gstlocalActual != undefined) {

			$scope.disbursementAccount.totalActualTCAmount = (parseFloat($scope.disbursementAccount.totalActualTCAmount) + parseFloat($scope.disbursementAccount.gstActual));
			$scope.disbursementAccount.totalActualBCAmount = (parseFloat($scope.disbursementAccount.totalActualBCAmount) + parseFloat($scope.disbursementAccount.gstlocalActual));
		}
	}

	$scope.totalAmtCal = function(obj) {
		$scope.calculateTotalAmount($scope.disbursementAccount.credittables);
		//ADDED BY SUGAND - DA RELATED CHANGES
		$scope.calculateTotalAgencyAmount($scope.disbursementAccount.credittables);
		// END
		$scope.calculategst();
	}

	$scope.calculateTotalAmount = function(credittables) {

		// alert("calc");
		var totalBCAmount = 0.0, totalTCAmount = 0.0;
		var totalActualBCAmount = 0.0, totalActualTCAmount = 0.0;


		angular.forEach(credittables, function(row, index) {
			if (row.select == true) {
				var bcAmount = 0, tcAmount = 0, actualbcAmount = 0, actualtcAmount = 0, bcTaxAsp = 0, tcTaxAsp = 0
				if (isNaN(row.bcAmount)) {
					bcAmount = 0;
				} else {
					bcAmount = row.bcAmount;
					if (row.chkIndTax != 'N') {
						bcTaxAsp = parseFloat(bcAmount * 0.18)
					} else {
						bcTaxAsp = 0;
					}

				}

				if (isNaN(row.tcAmount)) {
					tcAmount = 0;
				} else {
					tcAmount = row.tcAmount;
					if (row.chkIndTax != 'N') {
						tcTaxAsp = parseFloat(tcAmount * 0.18)
					} else {
						tcTaxAsp = 0;
					}

				}

				if (isNaN(row.actualbcAmount) || row.actualbcAmount == "" || row.actualbcAmount == null) {
					actualbcAmount = 0;
				} else {
					actualbcAmount = row.actualbcAmount;
				}

				if (isNaN(row.actualtcAmount) || row.actualtcAmount == "" || row.actualtcAmount == null) {
					actualtcAmount = 0;
				} else {
					actualtcAmount = row.actualtcAmount;
				}

				//           if ( row.chkIndTax!='N') {
				totalBCAmount = totalBCAmount + parseFloat(bcAmount) + parseFloat(bcTaxAsp);
				totalTCAmount = totalTCAmount + parseFloat(tcAmount) + parseFloat(tcTaxAsp);

				totalActualBCAmount = totalActualBCAmount + parseFloat(actualbcAmount) + parseFloat(row.bcTax);
				totalActualTCAmount = totalActualTCAmount + parseFloat(actualtcAmount) + parseFloat(row.tcTax);
				//          }


				if (row.chkIndTax != 'N') {
					/* $scope.disbursementAccount.totalTCAmount = parseFloat(totalTCAmount.toFixed(2)) + parseFloat((row.tcAmount*0.18).toFixed(2));
					 $scope.disbursementAccount.totalBCAmount = parseFloat(totalBCAmount.toFixed(2)) + parseFloat((row.bcAmount*0.18).toFixed(2));*/

					$scope.disbursementAccount.totalTCAmount = parseFloat(totalTCAmount.toFixed(2));
					$scope.disbursementAccount.totalBCAmount = parseFloat(totalBCAmount.toFixed(2));
				} else {
					$scope.disbursementAccount.totalTCAmount = parseFloat(totalTCAmount.toFixed(2));
					$scope.disbursementAccount.totalBCAmount = parseFloat(totalBCAmount.toFixed(2));
				}
				if ($scope.disbursementAccount.gstActual != undefined && $scope.disbursementAccount.gstlocalActual != undefined) {

					$scope.disbursementAccount.totalActualTCAmount = parseFloat(totalActualTCAmount) + parseFloat($scope.disbursementAccount.gstActual);
					$scope.disbursementAccount.totalActualBCAmount = parseFloat(totalActualBCAmount) + parseFloat($scope.disbursementAccount.gstlocalActual);
				} else {
					$scope.disbursementAccount.totalActualTCAmount = parseFloat(totalActualTCAmount.toFixed(2));
					$scope.disbursementAccount.totalActualBCAmount = parseFloat(totalActualBCAmount.toFixed(2));
				}

			} else {

				$scope.disbursementAccount.totalTCAmount = parseFloat(totalTCAmount.toFixed(2));
				$scope.disbursementAccount.totalBCAmount = parseFloat(totalBCAmount.toFixed(2));
				$scope.disbursementAccount.totalActualTCAmount = parseFloat(totalActualTCAmount.toFixed(2));
				$scope.disbursementAccount.totalActualBCAmount = parseFloat(totalActualBCAmount.toFixed(2));

			}
		});
		//       if(row.chkIndTax!='N'){

		/* if ($scope.disbursementAccount.gst != undefined && $scope.disbursementAccount.gstlocal != undefined ) {
			 $scope.disbursementAccount.totalTCAmount = parseFloat(totalTCAmount.toFixed(2)) + parseFloat($scope.disbursementAccount.gst.toFixed(2));
			 $scope.disbursementAccount.totalBCAmount = parseFloat(totalBCAmount.toFixed(2)) + parseFloat($scope.disbursementAccount.gstlocal.toFixed(2));
		 } else {
			 $scope.disbursementAccount.totalTCAmount = parseFloat(totalTCAmount.toFixed(2));
			 $scope.disbursementAccount.totalBCAmount = parseFloat(totalBCAmount.toFixed(2));
		 }
//        }
		 if ($scope.disbursementAccount.gstActual != undefined && $scope.disbursementAccount.gstlocalActual != undefined ) {

			 $scope.disbursementAccount.totalActualTCAmount = totalActualTCAmount + ($scope.disbursementAccount.gstActual);
			 $scope.disbursementAccount.totalActualBCAmount = totalActualBCAmount + ($scope.disbursementAccount.gstlocalActual);
		 } else {
			 $scope.disbursementAccount.totalActualTCAmount = parseFloat(totalActualTCAmount.toFixed(2));
			 $scope.disbursementAccount.totalActualBCAmount = parseFloat(totalActualBCAmount.toFixed(2));
		 }*/



		if ($scope.disbursementAccount.totalTCAmountOpr != undefined && $scope.disbursementAccount.totalBCAmountOpr != undefined) {
			$scope.disbursementAccount.grandtotalTCAmount = parseFloat((isNaN($scope.disbursementAccount.totalTCAmountOpr) ? 0 : $scope.disbursementAccount.totalTCAmountOpr)) + parseFloat($scope.disbursementAccount.totalTCAmount);
			$scope.disbursementAccount.grandtotalBCAmount = parseFloat((isNaN($scope.disbursementAccount.totalBCAmountOpr) ? 0 : $scope.disbursementAccount.totalBCAmountOpr)) + parseFloat($scope.disbursementAccount.totalBCAmount);
		} else {

			$scope.disbursementAccount.grandtotalTCAmount = parseFloat($scope.disbursementAccount.totalTCAmount);
			$scope.disbursementAccount.grandtotalBCAmount = parseFloat($scope.disbursementAccount.totalBCAmount);

		}

		if ($scope.disbursementAccount.totalActualTCAmountOpr != undefined && $scope.disbursementAccount.totalActualBCAmountOpr != undefined) {
			$scope.disbursementAccount.grandtotalActualTCAmount = parseFloat((isNaN($scope.disbursementAccount.totalActualTCAmountOpr) ? 0 : $scope.disbursementAccount.totalActualTCAmountOpr)) + parseFloat($scope.disbursementAccount.totalActualTCAmount);
			$scope.disbursementAccount.grandtotalActualBCAmount = parseFloat((isNaN($scope.disbursementAccount.totalActualBCAmountOpr) ? 0 : $scope.disbursementAccount.totalActualBCAmountOpr)) + parseFloat($scope.disbursementAccount.totalActualBCAmount);
		} else {
			$scope.disbursementAccount.grandtotalActualTCAmount = parseFloat($scope.disbursementAccount.totalActualTCAmount);
			$scope.disbursementAccount.grandtotalActualBCAmount = parseFloat($scope.disbursementAccount.totalActualBCAmount);
		}
		if (!isNaN($scope.disbursementAccount.exchangeRate)) {
			if ($scope.disbursementAccount.exchangeRate > 0) {
				$scope.disbursementAccount.amountUsd = $scope.disbursementAccount.totalBCAmount;
				$scope.disbursementAccount.amountLocal = ($scope.disbursementAccount.totalBCAmount * $scope.disbursementAccount.exchangeRate).toFixed(2);
			} else {
				$scope.disbursementAccount.amountUsd = 0;
				$scope.disbursementAccount.amountLocal = 0;
			}
		}
	};





	$scope.calculateTotalAgencyAmount = function(credittables) {

		// ADDED BY SUGAND - DA RELATED CHANGES

		$scope.porttcTaxAsp = 0.0;
		$scope.portbcTaxAsp = 0.0;

		$scope.porttcTax = 0.0;
		$scope.portbcTax = 0.0;

		// AGENCY  
		$scope.agencytcTaxAsp = 0.0;
		$scope.agencybcTaxAsp = 0.0;

		$scope.agencytcTax = 0.0;
		$scope.agencybcTax = 0.0;

		// OTHER

		$scope.othertcTaxAsp = 0.0;
		$scope.otherbcTaxAsp = 0.0;

		$scope.othertcTax = 0.0;
		$scope.otherbcTax = 0.0;

		// TERMINAL

		$scope.terminaltcTaxAsp = 0.0;
		$scope.terminalbcTaxAsp = 0.0;

		$scope.terminaltcTax = 0.0;
		$scope.terminalbcTax = 0.0;

		// WOT

		$scope.agencytcWOTAsp = 0.0;
		$scope.agencybcWOTAsp = 0.0;

		$scope.agencytcWOT = 0.0;
		$scope.agencybcWOT = 0.0;

		//

		$scope.porttcWOTAsp = 0.0;
		$scope.portbcWOTAsp = 0.0;

		$scope.porttcWOT = 0.0;
		$scope.portbcWOT = 0.0;

		//

		$scope.othertcWOTAsp = 0.0;
		$scope.otherbcWOTAsp = 0.0;

		$scope.othertcWOT = 0.0;
		$scope.otherbcWOT = 0.0;

		//

		$scope.terminaltcWOTAsp = 0.0;
		$scope.terminalbcWOTAsp = 0.0;

		$scope.terminaltcWOT = 0.0;
		$scope.terminalbcWOT = 0.0;


		$scope.originalterminaltcWOTAsp = 0.0;
		$scope.originalterminalbcWOTAsp = 0.0;

		$scope.originalterminaltcWOT = 0.0;
		$scope.originalterminalbcWOT = 0.0;

		// alert("calc");
		var totalBCAmount = 0.0, totalTCAmount = 0.0;
		var totalActualBCAmount = 0.0, totalActualTCAmount = 0.0;

		// Port
		var totalPortBCAmount = 0.0, totalPortTCAmount = 0.0;
		var totalActualPortBCAmount = 0.0, totalActualPortTCAmount = 0.0;

		// Other
		var totalOtherBCAmount = 0.0, totalOtherTCAmount = 0.0;
		var totalActualOtherBCAmount = 0.0, totalActualOtherTCAmount = 0.0;

		// Terminal/Container
		var totalTerminalBCAmount = 0.0, totalTerminalTCAmount = 0.0;
		var totalActualTerminalBCAmount = 0.0, totalActualTerminalTCAmount = 0.0;

		// Port
		var totalporttcTaxAsp = 0.0, totalportbcTaxAsp = 0.0;

		var totalporttcTax = 0.0, totalportbcTax = 0.0;

		// Agency  
		var totalagencytcTaxAsp = 0.0, totalagencybcTaxAsp = 0.0;

		var totalagencytcTax = 0.0, totalagencybcTax = 0.0;

		// Other
		var totalothertcTaxAsp = 0.0, totalotherbcTaxAsp = 0.0;

		var totalothertcTax = 0.0, totalotherbcTax = 0.0;

		// Terminal
		var totalterminaltcTaxAsp = 0.0, totalterminalbcTaxAsp = 0.0;

		var totalterminaltcTax = 0.0, totalterminalbcTax = 0.0;

		// Agency Total  
		var totalagencytcWotAsp = 0.0, totalagencybcWotAsp = 0.0;

		var totalagencytcWot = 0.0, totalagencybcWot = 0.0;

		// Port Total  
		var totalporttcWotAsp = 0.0, totalportbcWotAsp = 0.0;

		var totalporttcWot = 0.0, totalportbcWot = 0.0;

		// Other Total  
		var totalothertcWotAsp = 0.0, totalotherbcWotAsp = 0.0;

		var totalothertcWot = 0.0, totalotherbcWot = 0.0;

		// Terminal Total  
		var totalterminaltcWotAsp = 0.0, totalterminalbcWotAsp = 0.0;

		var totalterminaltcWot = 0.0, totalterminalbcWot = 0.0;

		// AGENCY CHARGES
		$scope.disbursementAccount.totalAgencyTCAmount = 0.0;
		$scope.disbursementAccount.totalAgencyBCAmount = 0.0;
		$scope.disbursementAccount.totalActualAgencyTCAmount = 0.0;
		$scope.disbursementAccount.totalActualAgencyBCAmount = 0.0;

		//MARINE CHARGES
		$scope.disbursementAccount.totalPortTCAmount = 0.0;
		$scope.disbursementAccount.totalPortBCAmount = 0.0;
		$scope.disbursementAccount.totalActualPortTCAmount = 0.0;
		$scope.disbursementAccount.totalActualPortBCAmount = 0.0;

		// TERMINAL/CONTAINER
		$scope.disbursementAccount.totalOtherTCAmount = 0.0;
		$scope.disbursementAccount.totalOtherBCAmount = 0.0;
		$scope.disbursementAccount.totalActualOtherTCAmount = 0.0;
		$scope.disbursementAccount.totalActualOtherBCAmount = 0.0;

		//OTHER CHARGES
		$scope.disbursementAccount.totalTerminalTCAmount = 0.0;
		$scope.disbursementAccount.totalTerminalBCAmount = 0.0;
		$scope.disbursementAccount.totalActualTerminalTCAmount = 0.0;
		$scope.disbursementAccount.totalActualTerminalBCAmount = 0.0;


		angular.forEach(credittables, function(row, index) {
			if (row.select == true && row.expenseType == 'EC005') {
				var bcAmount = 0, tcAmount = 0, actualbcAmount = 0, actualtcAmount = 0, bcTaxAsp = 0, tcTaxAsp = 0
				if (isNaN(row.bcAmount)) {
					bcAmount = 0;
				} else {
					bcAmount = row.bcAmount;
					if ($scope.disbursementAccount.indiaPort) {
						bcTaxAsp = parseFloat(bcAmount * 0.18);
					} else {
						bcTaxAsp = 0;
					}

				}

				if (isNaN(row.tcAmount)) {
					tcAmount = 0;
				} else {
					tcAmount = row.tcAmount;
					if ($scope.disbursementAccount.indiaPort) {
						tcTaxAsp = parseFloat(tcAmount * 0.18);

					} else {
						tcTaxAsp = 0;
					}

				}

				if (isNaN(row.actualbcAmount) || row.actualbcAmount == "" || row.actualbcAmount == null) {
					actualbcAmount = 0;
				} else {
					actualbcAmount = row.actualbcAmount;
				}

				if (isNaN(row.actualtcAmount) || row.actualtcAmount == "" || row.actualtcAmount == null) {
					actualtcAmount = 0;
				} else {
					actualtcAmount = row.actualtcAmount;
				}

				// NEWLY ADDED BY SUGAND - DA RELATED CHANGS
				totalagencytcTaxAsp = parseFloat(totalagencytcTaxAsp) + parseFloat((tcTaxAsp).toFixed(2));
				totalagencybcTaxAsp = parseFloat(totalagencybcTaxAsp) + parseFloat((bcTaxAsp).toFixed(2));

				totalagencytcTax = parseFloat(totalagencytcTax) + parseFloat(row.tcTax);
				totalagencybcTax = parseFloat(totalagencybcTax) + parseFloat(row.bcTax);


				$scope.agencytcTaxAsp = parseFloat((totalagencytcTaxAsp).toFixed(2));
				$scope.agencybcTaxAsp = parseFloat((totalagencybcTaxAsp).toFixed(2));

				$scope.agencytcTax = parseFloat((totalagencytcTax).toFixed(2));
				$scope.agencybcTax = parseFloat((totalagencybcTax).toFixed(2));


				// WOT

				totalagencytcWotAsp = totalagencytcWotAsp + parseFloat(tcAmount);
				totalagencybcWotAsp = totalagencybcWotAsp + parseFloat(bcAmount);

				totalagencytcWot = totalagencytcWot + parseFloat(actualtcAmount);
				totalagencybcWot = totalagencybcWot + parseFloat(actualbcAmount);

				$scope.agencytcWOTAsp = totalagencytcWotAsp;
				$scope.agencybcWOTAsp = totalagencybcWotAsp;

				$scope.agencytcWOT = totalagencytcWot;
				$scope.agencybcWOT = totalagencybcWot;



				// END

				//           if ( row.chkIndTax!='N') {
				totalBCAmount = totalBCAmount + parseFloat(bcAmount) + parseFloat(bcTaxAsp);
				totalTCAmount = totalTCAmount + parseFloat(tcAmount) + parseFloat(tcTaxAsp);

				totalActualBCAmount = totalActualBCAmount + parseFloat(actualbcAmount) + parseFloat(row.bcTax);
				totalActualTCAmount = totalActualTCAmount + parseFloat(actualtcAmount) + parseFloat(row.tcTax);




				//          }


				if ($scope.disbursementAccount.indiaPort) {
					/* $scope.disbursementAccount.totalTCAmount = parseFloat(totalTCAmount.toFixed(2)) + parseFloat((row.tcAmount*0.18).toFixed(2));
					 $scope.disbursementAccount.totalBCAmount = parseFloat(totalBCAmount.toFixed(2)) + parseFloat((row.bcAmount*0.18).toFixed(2));*/

					$scope.disbursementAccount.totalAgencyTCAmount = parseFloat(totalTCAmount.toFixed(2));
					$scope.disbursementAccount.totalAgencyBCAmount = parseFloat(totalBCAmount.toFixed(2));
				} else {
					$scope.disbursementAccount.totalAgencyTCAmount = parseFloat(totalTCAmount.toFixed(2));
					$scope.disbursementAccount.totalAgencyBCAmount = parseFloat(totalBCAmount.toFixed(2));
				}
				if ($scope.disbursementAccount.gstActual != undefined && $scope.disbursementAccount.gstlocalActual != undefined && false) {  // SET DEFAULT FALSE BY SUGAND DUE TO SEPARATE TOTAL AMOUNT

					$scope.disbursementAccount.totalActualAgencyTCAmount = parseFloat(totalActualTCAmount) + parseFloat($scope.disbursementAccount.gstActual);
					$scope.disbursementAccount.totalActualAgencyBCAmount = parseFloat(totalActualBCAmount) + parseFloat($scope.disbursementAccount.gstlocalActual);
				} else {
					$scope.disbursementAccount.totalActualAgencyTCAmount = parseFloat(totalActualTCAmount.toFixed(2));
					$scope.disbursementAccount.totalActualAgencyBCAmount = parseFloat(totalActualBCAmount.toFixed(2));
				}

			} else if (row.select == true && row.expenseType == 'EC001' && (row.chargeExpType == 'PORT EXPENSES' || row.chargeExpType == null || row.chargeExpType == '' || row.chargeExpType == undefined)) {
				var bcAmount = 0, tcAmount = 0, actualbcAmount = 0, actualtcAmount = 0, bcTaxAsp = 0, tcTaxAsp = 0
				if (isNaN(row.bcAmount)) {
					bcAmount = 0;
				} else {
					bcAmount = row.bcAmount;
					if (row.chkIndTax != 'N') {
						bcTaxAsp = parseFloat(bcAmount * 0.18);

					} else {
						bcTaxAsp = 0;
					}

				}

				if (isNaN(row.tcAmount)) {
					tcAmount = 0;
				} else {
					tcAmount = row.tcAmount;
					if (row.chkIndTax != 'N') {
						tcTaxAsp = parseFloat(tcAmount * 0.18);
					} else {
						tcTaxAsp = 0;
					}

				}

				if (isNaN(row.actualbcAmount) || row.actualbcAmount == "" || row.actualbcAmount == null) {
					actualbcAmount = 0;
				} else {
					actualbcAmount = row.actualbcAmount;
				}

				if (isNaN(row.actualtcAmount) || row.actualtcAmount == "" || row.actualtcAmount == null) {
					actualtcAmount = 0;
				} else {
					actualtcAmount = row.actualtcAmount;
				}

				// NEWLY ADDED BY SUGAND - DA RELATED CHANGS
				totalporttcTaxAsp = totalporttcTaxAsp + parseFloat((tcTaxAsp).toFixed(2));
				totalportbcTaxAsp = totalportbcTaxAsp + parseFloat((bcTaxAsp).toFixed(2));

				totalporttcTax = totalporttcTax + parseFloat(row.tcTax);
				totalportbcTax = totalportbcTax + parseFloat(row.bcTax);


				$scope.porttcTaxAsp = parseFloat((totalporttcTaxAsp).toFixed(2));
				$scope.portbcTaxAsp = parseFloat((totalportbcTaxAsp).toFixed(2));

				$scope.porttcTax = parseFloat((totalporttcTax).toFixed(2));
				$scope.portbcTax = parseFloat((totalportbcTax).toFixed(2));

				// WOT

				totalporttcWotAsp = totalporttcWotAsp + parseFloat(tcAmount);
				totalportbcWotAsp = totalportbcWotAsp + parseFloat(bcAmount);

				totalporttcWot = totalporttcWot + parseFloat(actualtcAmount);
				totalportbcWot = totalportbcWot + parseFloat(actualbcAmount);

				$scope.porttcWOTAsp = totalporttcWotAsp;
				$scope.portbcWOTAsp = totalportbcWotAsp;

				$scope.porttcWOT = totalporttcWot;
				$scope.portbcWOT = totalportbcWot;

				// END

				//           if ( row.chkIndTax!='N') {
				totalPortBCAmount = totalPortBCAmount + parseFloat(bcAmount) + parseFloat(bcTaxAsp);
				totalPortTCAmount = totalPortTCAmount + parseFloat(tcAmount) + parseFloat(tcTaxAsp);

				totalActualPortBCAmount = totalActualPortBCAmount + parseFloat(actualbcAmount) + parseFloat(row.bcTax);
				totalActualPortTCAmount = totalActualPortTCAmount + parseFloat(actualtcAmount) + parseFloat(row.tcTax);
				//          }


				if (row.chkIndTax != 'N') {
					/* $scope.disbursementAccount.totalPortTCAmount = parseFloat(totalPortTCAmount.toFixed(2)) + parseFloat((row.tcAmount*0.18).toFixed(2));
					 $scope.disbursementAccount.totalPortBCAmount = parseFloat(totalPortBCAmount.toFixed(2)) + parseFloat((row.bcAmount*0.18).toFixed(2));*/

					$scope.disbursementAccount.totalPortTCAmount = parseFloat(totalPortTCAmount.toFixed(2));
					$scope.disbursementAccount.totalPortBCAmount = parseFloat(totalPortBCAmount.toFixed(2));
				} else {
					$scope.disbursementAccount.totalPortTCAmount = parseFloat(totalPortTCAmount.toFixed(2));
					$scope.disbursementAccount.totalPortBCAmount = parseFloat(totalPortBCAmount.toFixed(2));
				}
				if ($scope.disbursementAccount.gstActual != undefined && $scope.disbursementAccount.gstlocalActual != undefined && false) {

					$scope.disbursementAccount.totalActualPortTCAmount = parseFloat(totalActualPortTCAmount) + parseFloat($scope.disbursementAccount.gstActual);
					$scope.disbursementAccount.totalActualPortBCAmount = parseFloat(totalActualPortBCAmount) + parseFloat($scope.disbursementAccount.gstlocalActual);
				} else {
					$scope.disbursementAccount.totalActualPortTCAmount = parseFloat(totalActualPortTCAmount.toFixed(2));
					$scope.disbursementAccount.totalActualPortBCAmount = parseFloat(totalActualPortBCAmount.toFixed(2));
				}

			} else if (row.select == true && row.expenseType == 'EC001' && row.chargeExpType == 'OTHER EXPENSES') {
				var bcAmount = 0, tcAmount = 0, actualbcAmount = 0, actualtcAmount = 0, bcTaxAsp = 0, tcTaxAsp = 0
				if (isNaN(row.bcAmount)) {
					bcAmount = 0;
				} else {
					bcAmount = row.bcAmount;
					if (row.chkIndTax != 'N') {
						bcTaxAsp = parseFloat(bcAmount * 0.18);
					} else {
						bcTaxAsp = 0;
					}

				}

				if (isNaN(row.tcAmount)) {
					tcAmount = 0;
				} else {
					tcAmount = row.tcAmount;
					if (row.chkIndTax != 'N') {
						tcTaxAsp = parseFloat(tcAmount * 0.18);
					} else {
						tcTaxAsp = 0;
					}

				}

				if (isNaN(row.actualbcAmount) || row.actualbcAmount == "" || row.actualbcAmount == null) {
					actualbcAmount = 0;
				} else {
					actualbcAmount = row.actualbcAmount;
				}

				if (isNaN(row.actualtcAmount) || row.actualtcAmount == "" || row.actualtcAmount == null) {
					actualtcAmount = 0;
				} else {
					actualtcAmount = row.actualtcAmount;
				}

				// NEWLY ADDED BY SUGAND - DA RELATED CHANGS
				totalothertcTaxAsp = totalothertcTaxAsp + parseFloat((tcTaxAsp).toFixed(2));
				totalotherbcTaxAsp = totalotherbcTaxAsp + parseFloat((bcTaxAsp).toFixed(2));

				totalothertcTax = totalothertcTax + parseFloat(row.tcTax);
				totalotherbcTax = totalotherbcTax + parseFloat(row.bcTax);


				$scope.othertcTaxAsp = parseFloat((totalothertcTaxAsp).toFixed(2));
				$scope.otherbcTaxAsp = parseFloat((totalotherbcTaxAsp).toFixed(2));

				$scope.othertcTax = parseFloat((totalothertcTax).toFixed(2));
				$scope.otherbcTax = parseFloat((totalotherbcTax).toFixed(2));

				// WOT

				totalothertcWotAsp = totalothertcWotAsp + parseFloat(tcAmount);
				totalotherbcWotAsp = totalotherbcWotAsp + parseFloat(bcAmount);

				totalothertcWot = totalothertcWot + parseFloat(actualtcAmount);
				totalotherbcWot = totalotherbcWot + parseFloat(actualbcAmount);

				$scope.othertcWOTAsp = totalothertcWotAsp;
				$scope.otherbcWOTAsp = totalotherbcWotAsp;

				$scope.othertcWOT = totalothertcWot;
				$scope.otherbcWOT = totalotherbcWot;

				// END

				//           if ( row.chkIndTax!='N') {
				totalOtherBCAmount = totalOtherBCAmount + parseFloat(bcAmount) + parseFloat(bcTaxAsp);
				totalOtherTCAmount = totalOtherTCAmount + parseFloat(tcAmount) + parseFloat(tcTaxAsp);

				totalActualOtherBCAmount = totalActualOtherBCAmount + parseFloat(actualbcAmount) + parseFloat(row.bcTax);
				totalActualOtherTCAmount = totalActualOtherTCAmount + parseFloat(actualtcAmount) + parseFloat(row.tcTax);
				//          }


				if (row.chkIndTax != 'N') {
					/* $scope.disbursementAccount.totalOtherTCAmount = parseFloat(totalOtherTCAmount.toFixed(2)) + parseFloat((row.tcAmount*0.18).toFixed(2));
					 $scope.disbursementAccount.totalOtherBCAmount = parseFloat(totalOtherBCAmount.toFixed(2)) + parseFloat((row.bcAmount*0.18).toFixed(2));*/

					$scope.disbursementAccount.totalOtherTCAmount = parseFloat(totalOtherTCAmount.toFixed(2));
					$scope.disbursementAccount.totalOtherBCAmount = parseFloat(totalOtherBCAmount.toFixed(2));
				} else {
					$scope.disbursementAccount.totalOtherTCAmount = parseFloat(totalOtherTCAmount.toFixed(2));
					$scope.disbursementAccount.totalOtherBCAmount = parseFloat(totalOtherBCAmount.toFixed(2));
				}
				if ($scope.disbursementAccount.gstActual != undefined && $scope.disbursementAccount.gstlocalActual != undefined && false) {

					$scope.disbursementAccount.totalActualOtherTCAmount = parseFloat(totalActualOtherTCAmount) + parseFloat($scope.disbursementAccount.gstActual);
					$scope.disbursementAccount.totalActualOtherBCAmount = parseFloat(totalActualOtherBCAmount) + parseFloat($scope.disbursementAccount.gstlocalActual);
				} else {
					$scope.disbursementAccount.totalActualOtherTCAmount = parseFloat(totalActualOtherTCAmount.toFixed(2));
					$scope.disbursementAccount.totalActualOtherBCAmount = parseFloat(totalActualOtherBCAmount.toFixed(2));
				}

			} else if (row.select == true && row.expenseType == 'EC001' && row.chargeExpType == 'TERMINAL/CONTAINER') {
				var bcAmount = 0, tcAmount = 0, actualbcAmount = 0, actualtcAmount = 0, bcTaxAsp = 0, tcTaxAsp = 0
				if (isNaN(row.bcAmount)) {
					bcAmount = 0;
				} else {
					bcAmount = row.bcAmount;
					if (row.chkIndTax != 'N') {
						bcTaxAsp = parseFloat(bcAmount * 0.18);
					} else {
						bcTaxAsp = 0;
					}

				}

				if (isNaN(row.tcAmount)) {
					tcAmount = 0;
				} else {
					tcAmount = row.tcAmount;
					if (row.chkIndTax != 'N') {
						tcTaxAsp = parseFloat(tcAmount * 0.18);
					} else {
						tcTaxAsp = 0;
					}

				}

				if (isNaN(row.actualbcAmount) || row.actualbcAmount == "" || row.actualbcAmount == null) {
					actualbcAmount = 0;
				} else {
					actualbcAmount = row.actualbcAmount;
				}

				if (isNaN(row.actualtcAmount) || row.actualtcAmount == "" || row.actualtcAmount == null) {
					actualtcAmount = 0;
				} else {
					actualtcAmount = row.actualtcAmount;
				}

				// NEWLY ADDED BY SUGAND - DA RELATED CHANGS
				totalterminaltcTaxAsp = totalterminaltcTaxAsp + parseFloat((tcTaxAsp).toFixed(2));
				totalterminalbcTaxAsp = totalterminalbcTaxAsp + parseFloat((bcTaxAsp).toFixed(2));

				totalterminaltcTax = totalterminaltcTax + parseFloat(row.tcTax);
				totalterminalbcTax = totalterminalbcTax + parseFloat(row.bcTax);


				$scope.terminaltcTaxAsp = parseFloat((totalterminaltcTaxAsp).toFixed(2));
				$scope.terminalbcTaxAsp = parseFloat((totalterminalbcTaxAsp).toFixed(2));

				$scope.terminaltcTax = parseFloat((totalterminaltcTax).toFixed(2));
				$scope.terminalbcTax = parseFloat((totalterminalbcTax).toFixed(2));

				// WOT

				totalterminaltcWotAsp = totalterminaltcWotAsp + parseFloat(tcAmount);
				totalterminalbcWotAsp = totalterminalbcWotAsp + parseFloat(bcAmount);

				totalterminaltcWot = totalterminaltcWot + parseFloat(actualtcAmount);
				totalterminalbcWot = totalterminalbcWot + parseFloat(actualbcAmount);

				$scope.terminaltcWOTAsp = totalterminaltcWotAsp;
				$scope.terminalbcWOTAsp = totalterminalbcWotAsp;

				$scope.terminaltcWOT = totalterminaltcWot;
				$scope.terminalbcWOT = totalterminalbcWot;

				//

				$scope.originalterminaltcWOTAsp = $scope.terminaltcWOTAsp;
				$scope.originalterminalbcWOTAsp = $scope.terminalbcWOTAsp;

				$scope.originalterminaltcWOT = $scope.terminaltcWOT;
				$scope.originalterminalbcWOT = $scope.terminalbcWOT;

				// END

				//           if ( row.chkIndTax!='N') {
				totalTerminalBCAmount = totalTerminalBCAmount + parseFloat(bcAmount) + parseFloat(bcTaxAsp);
				totalTerminalTCAmount = totalTerminalTCAmount + parseFloat(tcAmount) + parseFloat(tcTaxAsp);

				totalActualTerminalBCAmount = totalActualTerminalBCAmount + parseFloat(actualbcAmount) + parseFloat(row.bcTax);
				totalActualTerminalTCAmount = totalActualTerminalTCAmount + parseFloat(actualtcAmount) + parseFloat(row.tcTax);
				//          }


				if (row.chkIndTax != 'N') {
					/* $scope.disbursementAccount.totalOtherTCAmount = parseFloat(totalOtherTCAmount.toFixed(2)) + parseFloat((row.tcAmount*0.18).toFixed(2));
					 $scope.disbursementAccount.totalOtherBCAmount = parseFloat(totalOtherBCAmount.toFixed(2)) + parseFloat((row.bcAmount*0.18).toFixed(2));*/

					$scope.disbursementAccount.totalTerminalTCAmount = parseFloat(totalTerminalTCAmount.toFixed(2));
					$scope.disbursementAccount.totalTerminalBCAmount = parseFloat(totalTerminalBCAmount.toFixed(2));
				} else {
					$scope.disbursementAccount.totalTerminalTCAmount = parseFloat(totalTerminalTCAmount.toFixed(2));
					$scope.disbursementAccount.totalTerminalBCAmount = parseFloat(totalTerminalBCAmount.toFixed(2));
				}
				if ($scope.disbursementAccount.gstActual != undefined && $scope.disbursementAccount.gstlocalActual != undefined && false) {

					$scope.disbursementAccount.totalActualTerminalTCAmount = parseFloat(totalActualTerminalTCAmount) + parseFloat($scope.disbursementAccount.gstActual);
					$scope.disbursementAccount.totalActualTerminalBCAmount = parseFloat(totalActualTerminalBCAmount) + parseFloat($scope.disbursementAccount.gstlocalActual);
				} else {
					$scope.disbursementAccount.totalActualTerminalTCAmount = parseFloat(totalActualTerminalTCAmount.toFixed(2));
					$scope.disbursementAccount.totalActualTerminalBCAmount = parseFloat(totalActualTerminalBCAmount.toFixed(2));
				}

			}
		});
		//       if(row.chkIndTax!='N'){

		/* if ($scope.disbursementAccount.gst != undefined && $scope.disbursementAccount.gstlocal != undefined ) {
			 $scope.disbursementAccount.totalTCAmount = parseFloat(totalTCAmount.toFixed(2)) + parseFloat($scope.disbursementAccount.gst.toFixed(2));
			 $scope.disbursementAccount.totalBCAmount = parseFloat(totalBCAmount.toFixed(2)) + parseFloat($scope.disbursementAccount.gstlocal.toFixed(2));
		 } else {
			 $scope.disbursementAccount.totalTCAmount = parseFloat(totalTCAmount.toFixed(2));
			 $scope.disbursementAccount.totalBCAmount = parseFloat(totalBCAmount.toFixed(2));
		 }
//        }
		 if ($scope.disbursementAccount.gstActual != undefined && $scope.disbursementAccount.gstlocalActual != undefined ) {

			 $scope.disbursementAccount.totalActualTCAmount = totalActualTCAmount + ($scope.disbursementAccount.gstActual);
			 $scope.disbursementAccount.totalActualBCAmount = totalActualBCAmount + ($scope.disbursementAccount.gstlocalActual);
		 } else {
			 $scope.disbursementAccount.totalActualTCAmount = parseFloat(totalActualTCAmount.toFixed(2));
			 $scope.disbursementAccount.totalActualBCAmount = parseFloat(totalActualBCAmount.toFixed(2));
		 }*/



		if ($scope.disbursementAccount.totalTCAmountOpr != undefined && $scope.disbursementAccount.totalBCAmountOpr != undefined) {
			$scope.disbursementAccount.grandtotalTCAmount = parseFloat((isNaN($scope.disbursementAccount.totalTCAmountOpr) ? 0 : $scope.disbursementAccount.totalTCAmountOpr)) + parseFloat($scope.disbursementAccount.totalTCAmount);
			$scope.disbursementAccount.grandtotalBCAmount = parseFloat((isNaN($scope.disbursementAccount.totalBCAmountOpr) ? 0 : $scope.disbursementAccount.totalBCAmountOpr)) + parseFloat($scope.disbursementAccount.totalBCAmount);
		} else {

			$scope.disbursementAccount.grandtotalTCAmount = parseFloat($scope.disbursementAccount.totalTCAmount);
			$scope.disbursementAccount.grandtotalBCAmount = parseFloat($scope.disbursementAccount.totalBCAmount);

		}

		if ($scope.disbursementAccount.totalActualTCAmountOpr != undefined && $scope.disbursementAccount.totalActualBCAmountOpr != undefined) {
			$scope.disbursementAccount.grandtotalActualTCAmount = parseFloat((isNaN($scope.disbursementAccount.totalActualTCAmountOpr) ? 0 : $scope.disbursementAccount.totalActualTCAmountOpr)) + parseFloat($scope.disbursementAccount.totalActualTCAmount);
			$scope.disbursementAccount.grandtotalActualBCAmount = parseFloat((isNaN($scope.disbursementAccount.totalActualBCAmountOpr) ? 0 : $scope.disbursementAccount.totalActualBCAmountOpr)) + parseFloat($scope.disbursementAccount.totalActualBCAmount);
		} else {
			$scope.disbursementAccount.grandtotalActualTCAmount = parseFloat($scope.disbursementAccount.totalActualTCAmount);
			$scope.disbursementAccount.grandtotalActualBCAmount = parseFloat($scope.disbursementAccount.totalActualBCAmount);
		}
		if (!isNaN($scope.disbursementAccount.exchangeRate)) {
			if ($scope.disbursementAccount.exchangeRate > 0) {
				$scope.disbursementAccount.amountUsd = $scope.disbursementAccount.totalBCAmount;
				$scope.disbursementAccount.amountLocal = ($scope.disbursementAccount.totalBCAmount * $scope.disbursementAccount.exchangeRate).toFixed(2);
			} else {
				$scope.disbursementAccount.amountUsd = 0;
				$scope.disbursementAccount.amountLocal = 0;
			}
		}

		$scope.calculateTotalAgencyAmountOpr($scope.disbursementAccount.operationtables);

	};


	// END


	$scope.disbursementAccount.grandtotalTCAmount = parseFloat($scope.disbursementAccount.totalTCAmount);
	$scope.disbursementAccount.grandtotalBCAmount = parseFloat($scope.disbursementAccount.totalBCAmount);

	$scope.disbursementAccount.grandtotalActualTCAmount = parseFloat($scope.disbursementAccount.totalActualTCAmount);
	$scope.disbursementAccount.grandtotalActualBCAmount = parseFloat($scope.disbursementAccount.totalActualBCAmount);

	$scope.calculateExchageRateHdr = function(exchagerateOpr, index, rowOpr) {

		if (excahgerate > 0) {

			if (isNaN(parseFloat(rowOpr.tcAmountOpr, 10))) {

				if (isNaN(parseFloat($scope.agentCorrection.bcAmount, 10))) {
					var bcAmt = Math.floor(((isNaN(parseFloat($scope.agentCorrection.tcAmount, 10)) ? 0 : $scope.agentCorrection.tcAmount) / parseFloat(excahgerate)) * 100) / 100;
					var tcAmt = Math.floor(((isNaN(parseFloat($scope.agentCorrection.bcAmount, 10)) ? 0 : $scope.agentCorrection.bcAmount) * parseFloat(excahgerate)) * 100) / 100;

					$scope.agentCorrection.tcAmount = parseFloat(tcAmt).toFixed(2);
					$scope.agentCorrection.bcAmount = parseFloat(bcAmt).toFixed(2);
				} else {
					var tcAmt = Math.floor(((isNaN(parseFloat($scope.agentCorrection.bcAmount, 10)) ? 0 : $scope.agentCorrection.bcAmount) * parseFloat(excahgerate)) * 100) / 100;
					$scope.agentCorrection.tcAmount = parseFloat(tcAmt).toFixed(2);
				}
			} else {
				var bcAmt = Math.floor(((isNaN(parseFloat($scope.agentCorrection.tcAmount, 10)) ? 0 : $scope.agentCorrection.tcAmount) / parseFloat(excahgerate)) * 100) / 100;
				$scope.agentCorrection.bcAmount = parseFloat(bcAmt).toFixed(2);
			}

		} else {
			$scope.agentCorrection.bcAmount = parseFloat(0).toFixed(2);
		}

	}

	$scope.calculateExchageRateHdr = function(exchagerateOpr, index, rowOpr) {

		if (excahgerate > 0) {

			if (isNaN(parseFloat(rowOpr.tcAmountOpr, 10))) {

				if (isNaN(parseFloat($scope.agentCorrection.bcAmount, 10))) {
					var bcAmt = Math.floor(((isNaN(parseFloat($scope.agentCorrection.tcAmount, 10)) ? 0 : $scope.agentCorrection.tcAmount) / parseFloat(excahgerate)) * 100) / 100;
					var tcAmt = Math.floor(((isNaN(parseFloat($scope.agentCorrection.bcAmount, 10)) ? 0 : $scope.agentCorrection.bcAmount) * parseFloat(excahgerate)) * 100) / 100;

					$scope.agentCorrection.tcAmount = parseFloat(tcAmt).toFixed(2);
					$scope.agentCorrection.bcAmount = parseFloat(bcAmt).toFixed(2);
				} else {
					var tcAmt = Math.floor(((isNaN(parseFloat($scope.agentCorrection.bcAmount, 10)) ? 0 : $scope.agentCorrection.bcAmount) * parseFloat(excahgerate)) * 100) / 100;
					$scope.agentCorrection.tcAmount = parseFloat(tcAmt).toFixed(2);
				}
			} else {
				var bcAmt = Math.floor(((isNaN(parseFloat($scope.agentCorrection.tcAmount, 10)) ? 0 : $scope.agentCorrection.tcAmount) / parseFloat(excahgerate)) * 100) / 100;
				$scope.agentCorrection.bcAmount = parseFloat(bcAmt).toFixed(2);
			}

		} else {
			$scope.agentCorrection.bcAmount = parseFloat(0).toFixed(2);
		}

	}

	// operation table

	$scope.amountCalculationexchangeValOpr = function(exchagerateOpr, index, rowOpr) {
		if (exchagerateOpr > 0) {
			if (parseFloat(exchagerateOpr) < $scope.fromCurrency || parseFloat(exchagerateOpr) > $scope.toCurrency) {
				logger.logError("Row " + rowOpr.siNo + " : Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
				//rowOpr.exchangeRateOpr = 0;
				rowOpr.exchangeRateOpr = $scope.disbursementAccount.exchangeRate;
			}
			$scope.calTaxAmountOpr(rowOpr);
			$scope.amountCalculationexchangeOpr(exchagerateOpr, index, rowOpr);
		}
	}

	$scope.amountCalculationexchangeOpr = function(exchagerateOpr, index, rowOpr) {

		if (rowOpr.isDisabled) {


			if (exchagerateOpr > 0) {


				if (isNaN(parseFloat(rowOpr.tcAmountOpr, 10))) {
					if (isNaN(parseFloat(rowOpr.bcAmountOpr, 10))) {
						var bcAmtOpr = (isNaN(parseFloat(rowOpr.tcAmountOpr, 10)) ? 0 : rowOpr.tcAmountOpr) / parseFloat(exchagerateOpr);
						var tcAmtOpr = (isNaN(parseFloat(rowOpr.bcAmountOpr, 10)) ? 0 : rowOpr.bcAmountOpr) * parseFloat(exchagerateOpr);

						rowOpr.bcAmountOpr = parseFloat(bcAmtOpr).toFixed(2);
						rowOpr.tcAmountOpr = parseFloat(tcAmtOpr).toFixed(2);
					} else {
						var tcAmtOpr = (isNaN(parseFloat(rowOpr.bcAmountOpr, 10)) ? 0 : rowOpr.bcAmountOpr) * parseFloat(exchagerateOpr);
						rowOpr.tcAmountOpr = parseFloat(tcAmtOpr).toFixed(2);
					}
				} else {
					var bcAmtOpr = (isNaN(parseFloat(rowOpr.tcAmountOpr, 10)) ? 0 : rowOpr.tcAmountOpr) / parseFloat(exchagerateOpr);
					rowOpr.bcAmountOpr = parseFloat(bcAmtOpr).toFixed(2);
				}
			}
			$scope.amountCalcBctoTcOpr(exchagerateOpr, index, rowOpr);

		} else {
			if (exchagerateOpr > 0) {


				if (isNaN(parseFloat(rowOpr.tcAmountOpr, 10))) {
					if (isNaN(parseFloat(rowOpr.bcAmountOpr, 10))) {
						var bcAmtOpr = (isNaN(parseFloat(rowOpr.tcAmountOpr, 10)) ? 0 : rowOpr.tcAmountOpr) / parseFloat(exchagerateOpr);
						var tcAmtOpr = (isNaN(parseFloat(rowOpr.bcAmountOpr, 10)) ? 0 : rowOpr.bcAmountOpr) * parseFloat(exchagerateOpr);

						rowOpr.bcAmountOpr = parseFloat(bcAmtOpr).toFixed(2);
						rowOpr.tcAmountOpr = parseFloat(tcAmtOpr).toFixed(2);
					} else {
						var tcAmtOpr = (isNaN(parseFloat(rowOpr.bcAmountOpr, 10)) ? 0 : rowOpr.bcAmountOpr) * parseFloat(exchagerateOpr);
						rowOpr.tcAmountOpr = parseFloat(tcAmtOpr).toFixed(2);
					}
				} else {
					var bcAmtOpr = (isNaN(parseFloat(rowOpr.tcAmountOpr, 10)) ? 0 : rowOpr.tcAmountOpr) / parseFloat(exchagerateOpr);
					rowOpr.bcAmountOpr = parseFloat(bcAmtOpr).toFixed(2);
				}


				// For Actual Amount

				if (isNaN(parseFloat(rowOpr.actualtcAmountOpr, 10))) {
					if (isNaN(parseFloat(rowOpr.actualbcAmountOpr, 10))) {
						var bcAmtOpr = (isNaN(parseFloat(rowOpr.actualtcAmountOpr, 10)) ? 0 : rowOpr.actualtcAmountOpr) / parseFloat(exchagerateOpr);
						var tcAmtOpr = (isNaN(parseFloat(rowOpr.actualbcAmountOpr, 10)) ? 0 : rowOpr.actualbcAmountOpr) * parseFloat(exchagerateOpr);

						rowOpr.actualbcAmountOpr = parseFloat(bcAmtOpr).toFixed(2);
						rowOpr.actualtcAmountOpr = parseFloat(tcAmtOpr).toFixed(2);
					} else {
						var tcAmtOpr = (isNaN(parseFloat(rowOpr.actualbcAmountOpr, 10)) ? 0 : rowOpr.actualbcAmountOpr) * parseFloat(exchagerateOpr);
						rowOpr.actualtcAmountOpr = parseFloat(tcAmtOpr).toFixed(2);
					}
				} else {
					var bcAmtOpr = (isNaN(parseFloat(rowOpr.actualtcAmountOpr, 10)) ? 0 : rowOpr.actualtcAmountOpr) / parseFloat(exchagerateOpr);
					rowOpr.actualbcAmountOpr = parseFloat(bcAmtOpr).toFixed(2);
				}

				//$scope.calculateTotalAmountOpr($scope.disbursementAccount.operationtables);
				$scope.calculateTotalAgencyAmountOpr($scope.disbursementAccount.operationtables);
			} else {
				rowOpr.actualbcAmountOpr = 0;
				//$scope.calculateTotalAmountOpr($scope.disbursementAccount.operationtables);
				$scope.calculateTotalAgencyAmountOpr($scope.disbursementAccount.operationtables);
			}
		}
	}

	$scope.amountCalcBctoTc = function(exchagerate, index, row) {

		if (exchagerate > 0) {

			/*
			  * if (!isNaN(parseFloat(row.bcAmount, 10))) {
			  * 
			  * var tcAmt = (isNaN(parseFloat(row.bcAmount, 10)) ? 0 :
			  * row.bcAmount) * parseFloat(exchagerate); row.tcAmount =
			  * parseFloat(tcAmt).toFixed(2);
			  *  } else {
			  * 
			  * row.bcAmount = 0; row.tcAmount = 0; }
			  */
			// / Actual

			if (isNaN(row.actualbcAmount) || row.actualbcAmount == "" || row.actualbcAmount == null) {
				row.actualbcAmount = 0;
			}

			if (!isNaN(parseFloat(row.actualbcAmount, 10))) {

				// ADDED BY SUGAND
				if ((row.expenseType == 'EC005' && $scope.agencyTariffCurrency == 'USD') || (row.expenseType == 'EC001' && row.tariffcurrency == 'USD')) {
					var tcAmt = (isNaN(parseFloat(row.actualbcAmount, 10)) ? 0 : row.actualbcAmount) * parseFloat(exchagerate);
					row.actualtcAmount = parseFloat(tcAmt).toFixed(2);
				} else {
					var bcAmt = (isNaN(parseFloat(row.actualtcAmount, 10)) ? 0 : row.actualtcAmount) / parseFloat(exchagerate);
					row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
				}

			} else {

				row.bcAmount = 0;
				row.tcAmount = 0;
			}

			$scope.calculateTotalAmount($scope.disbursementAccount.credittables);
			//ADDED BY SUGAND - DA RELATED CHANGES
			$scope.calculateTotalAgencyAmount($scope.disbursementAccount.credittables);
			// END
			$scope.calculategst();
		} else {
			row.tcAmount = 0;
			$scope.calculateTotalAmount($scope.disbursementAccount.credittables);
			//ADDED BY SUGAND - DA RELATED CHANGES
			$scope.calculateTotalAgencyAmount($scope.disbursementAccount.credittables);
			// END
			$scope.calculategst();
		}
	}

	$scope.calculateTotalAmountOpr = function(operationtables) {
		// alert("calc");
		var totalBCAmountOpr = 0.0, totalTCAmountOpr = 0.0;
		var totalActualBCAmountOpr = 0.0, totalActualTCAmountOpr = 0.0;
		angular.forEach(operationtables, function(rowOpr, index) {
			var bcAmountOpr = 0, tcAmountOpr = 0, actualbcAmountOpr = 0, actualtcAmountOpr = 0
			if (isNaN(rowOpr.bcAmountOpr)) {
				bcAmountOpr = 0;

			} else if (rowOpr.bcAmountOpr == "") {
				tcAmountOpr = 0;

			} else {
				bcAmountOpr = rowOpr.bcAmountOpr;
			}

			if (isNaN(rowOpr.tcAmountOpr)) {
				tcAmountOpr = 0;

			} else if (rowOpr.tcAmountOpr == "") {
				tcAmountOpr = 0;

			} else {
				tcAmountOpr = rowOpr.tcAmountOpr;
			}

			if (isNaN(rowOpr.actualbcAmountOpr) || rowOpr.actualbcAmountOpr == "") {
				actualbcAmountOpr = 0;
			} else {
				actualbcAmountOpr = rowOpr.actualbcAmountOpr;
			}

			if (isNaN(rowOpr.actualtcAmountOpr) || rowOpr.actualtcAmountOpr == "") {
				actualtcAmountOpr = 0;
			} else {
				actualtcAmountOpr = rowOpr.actualtcAmountOpr;
			}

			totalBCAmountOpr = totalBCAmountOpr + parseFloat(bcAmountOpr) + parseFloat(rowOpr.bcTaxOpr);
			totalTCAmountOpr = totalTCAmountOpr + parseFloat(tcAmountOpr) + parseFloat(rowOpr.tcTaxOpr);

			totalActualBCAmountOpr = totalActualBCAmountOpr + parseFloat(actualbcAmountOpr) + parseFloat(rowOpr.bcTaxOpr);
			totalActualTCAmountOpr = totalActualTCAmountOpr + parseFloat(actualtcAmountOpr) + parseFloat(rowOpr.tcTaxOpr);

		});
		$scope.disbursementAccount.totalTCAmountOpr = totalTCAmountOpr.toFixed(2);
		$scope.disbursementAccount.totalBCAmountOpr = totalBCAmountOpr.toFixed(2);

		$scope.disbursementAccount.totalActualTCAmountOpr = totalActualTCAmountOpr.toFixed(2);
		$scope.disbursementAccount.totalActualBCAmountOpr = totalActualBCAmountOpr.toFixed(2);

		$scope.disbursementAccount.grandtotalTCAmount = parseFloat($scope.disbursementAccount.totalTCAmountOpr) + parseFloat($scope.disbursementAccount.totalTCAmount);
		$scope.disbursementAccount.grandtotalBCAmount = parseFloat($scope.disbursementAccount.totalBCAmountOpr) + parseFloat($scope.disbursementAccount.totalBCAmount);

		$scope.disbursementAccount.grandtotalActualTCAmount = parseFloat($scope.disbursementAccount.totalActualTCAmountOpr) + parseFloat($scope.disbursementAccount.totalActualTCAmount);
		$scope.disbursementAccount.grandtotalActualBCAmount = parseFloat($scope.disbursementAccount.totalActualBCAmountOpr) + parseFloat($scope.disbursementAccount.totalActualBCAmount);

		if (!isNaN($scope.disbursementAccount.exchangeRateOpr)) {
			if ($scope.disbursementAccount.exchangeRateOpr > 0) {
				$scope.disbursementAccount.amountUsd = $scope.disbursementAccount.totalBCAmountOpr;
				$scope.disbursementAccount.amountLocal = ($scope.disbursementAccount.totalBCAmountOpr * $scope.disbursementAccount.exchangeRateOpr).toFixed(2);
			} else {
				$scope.disbursementAccount.amountUsd = 0;
				$scope.disbursementAccount.amountLocal = 0;
			}
		}
	};

	// ADDED BY SUGAND - DA RELATED CHANGES

	$scope.calculateTotalAgencyAmountOpr = function(operationtables) {



		// alert("calc");
		var totalBCAmountOpr = 0.0, totalTCAmountOpr = 0.0;
		var totalActualBCAmountOpr = 0.0, totalActualTCAmountOpr = 0.0;

		const calculatedExpense = [];

		angular.forEach(operationtables, function(rowOpr, index) {
			if (rowOpr.select == true && !calculatedExpense.includes(rowOpr.expenseTypeOpr)) {

				calculatedExpense.push(rowOpr.expenseTypeOpr);

				$scope.terminaltcWOTAsp = $scope.originalterminaltcWOTAsp;
				$scope.terminalbcWOTAsp = $scope.originalterminalbcWOTAsp;

				$scope.terminaltcWOT = $scope.originalterminaltcWOT;
				$scope.terminalbcWOT = $scope.originalterminalbcWOT;

				var bcAmountOpr = 0, tcAmountOpr = 0, actualbcAmountOpr = 0, actualtcAmountOpr = 0
				if (isNaN(rowOpr.bcAmountOpr)) {
					bcAmountOpr = 0;

				} else if (rowOpr.bcAmountOpr == "") {
					tcAmountOpr = 0;

				} else {
					bcAmountOpr = rowOpr.bcAmountOpr;
				}

				if (isNaN(rowOpr.tcAmountOpr)) {
					tcAmountOpr = 0;

				} else if (rowOpr.tcAmountOpr == "") {
					tcAmountOpr = 0;

				} else {
					tcAmountOpr = rowOpr.tcAmountOpr;
				}

				if (isNaN(rowOpr.actualbcAmountOpr) || rowOpr.actualbcAmountOpr == "") {
					actualbcAmountOpr = 0;
				} else {
					actualbcAmountOpr = rowOpr.actualbcAmountOpr;
				}

				if (isNaN(rowOpr.actualtcAmountOpr) || rowOpr.actualtcAmountOpr == "") {
					actualtcAmountOpr = 0;
				} else {
					actualtcAmountOpr = rowOpr.actualtcAmountOpr;
				}

				totalBCAmountOpr = totalBCAmountOpr + parseFloat(bcAmountOpr) + parseFloat(rowOpr.bcTaxOpr);
				totalTCAmountOpr = totalTCAmountOpr + parseFloat(tcAmountOpr) + parseFloat(rowOpr.tcTaxOpr);

				totalActualBCAmountOpr = totalActualBCAmountOpr + parseFloat(actualbcAmountOpr) + parseFloat(rowOpr.bcTaxOpr);
				totalActualTCAmountOpr = totalActualTCAmountOpr + parseFloat(actualtcAmountOpr) + parseFloat(rowOpr.tcTaxOpr);

				// ADDED BY SUGAND - ADDING CREDIT TABLE EXPENSE

				$scope.terminaltcWOTAsp = $scope.terminaltcWOTAsp + totalTCAmountOpr;
				$scope.terminalbcWOTAsp = $scope.terminalbcWOTAsp + totalBCAmountOpr;

				$scope.terminaltcWOT = $scope.terminaltcWOT + totalActualTCAmountOpr;
				$scope.terminalbcWOT = $scope.terminalbcWOT + totalActualBCAmountOpr

				// END
			}


		});
		$scope.disbursementAccount.totalTCAmountOpr = totalTCAmountOpr.toFixed(2);
		$scope.disbursementAccount.totalBCAmountOpr = totalBCAmountOpr.toFixed(2);

		$scope.disbursementAccount.totalActualTCAmountOpr = totalActualTCAmountOpr.toFixed(2);
		$scope.disbursementAccount.totalActualBCAmountOpr = totalActualBCAmountOpr.toFixed(2);

		$scope.disbursementAccount.grandtotalTCAmount = parseFloat($scope.disbursementAccount.totalTCAmountOpr) + parseFloat($scope.disbursementAccount.totalTCAmount);
		$scope.disbursementAccount.grandtotalBCAmount = parseFloat($scope.disbursementAccount.totalBCAmountOpr) + parseFloat($scope.disbursementAccount.totalBCAmount);

		//$scope.disbursementAccount.grandtotalActualTCAmount = parseFloat($scope.terminaltcWOT) + parseFloat($scope.disbursementAccount.totalActualTCAmount); 
		//$scope.disbursementAccount.grandtotalActualBCAmount = parseFloat($scope.terminalbcWOT) + parseFloat($scope.disbursementAccount.totalActualBCAmount); 

		$scope.disbursementAccount.grandtotalActualTCAmount = parseFloat($scope.disbursementAccount.totalActualTCAmountOpr) + parseFloat($scope.disbursementAccount.totalActualTCAmount);
		$scope.disbursementAccount.grandtotalActualBCAmount = parseFloat($scope.disbursementAccount.totalActualBCAmountOpr) + parseFloat($scope.disbursementAccount.totalActualBCAmount);

		$scope.disbursementAccount.totalActualTerminalTCAmount = $scope.terminaltcWOT;
		$scope.disbursementAccount.totalActualTerminalBCAmount = $scope.terminalbcWOT;

		$scope.disbursementAccount.totalTerminalTCAmount = $scope.terminaltcWOTAsp;
		$scope.disbursementAccount.totalTerminalBCAmount = $scope.terminalbcWOTAsp;


		if (!isNaN($scope.disbursementAccount.exchangeRateOpr)) {
			if ($scope.disbursementAccount.exchangeRateOpr > 0) {
				$scope.disbursementAccount.amountUsd = $scope.disbursementAccount.totalBCAmountOpr;
				$scope.disbursementAccount.amountLocal = ($scope.disbursementAccount.totalBCAmountOpr * $scope.disbursementAccount.exchangeRateOpr).toFixed(2);
			} else {
				$scope.disbursementAccount.amountUsd = 0;
				$scope.disbursementAccount.amountLocal = 0;
			}
		}

		// ADDED FOR TERMINAL CHARGES TOTALV CALCULATING ISSUE(Issue Reporting - Terminal Charges total is incorrect in MARSALINER system)

		$scope.disbursementAccount.totalActualTerminalTCAmount = $scope.terminaltcWOT + $scope.terminaltcTax;
		$scope.disbursementAccount.totalActualTerminalBCAmount = $scope.terminalbcWOT + $scope.terminalbcTax;

		$scope.disbursementAccount.totalTerminalTCAmount = $scope.terminaltcWOTAsp + $scope.terminaltcTaxAsp;
		$scope.disbursementAccount.totalTerminalBCAmount = $scope.terminalbcWOTAsp + $scope.terminalbcTaxAsp;

	};

	// END

	//ADDED BY GOKUL 10% restriction 
	$scope.chargesDAList = [];
	$scope.vendor = "";

	$http.get('app/disbursementaccounting/daRestriction?supplierCode=' + $stateParams.supplierCode).success(function(data) {
		console.log(data);
		$scope.chargesDAList = data.daChargesList;
		$scope.vendor = data.vendor;

	});

	//Agency charges restriction

	$scope.actualamountCalculationTCTableAgency = function(tcAmount, index, row) {

		if (row.expenseType == "" || row.expenseType == null || row.expenseType == undefined) {
			row.actualbcAmount = 0;
			row.actualtcAmount = 0;
			logger.logerror("Please select Expense Type");
		}
		if (!isNaN(tcAmount)) {
			if (parseFloat(row.exchangeRate) != 0 && row.exchangeRate != "" && !isNaN(row.exchangeRate)) {
				var bcAmt = Math.floor((parseFloat(tcAmount) / row.exchangeRate) * 100) / 100;

				var port = $scope.disbursementAccount.portCode;

				var PerAmt = (parseFloat(row.bcAmount) * 10) / 100
				var totalPerAmt = parseFloat(row.bcAmount) + PerAmt;


				//var bcAmt = parseFloat(tcAmount) / row.exchangeRate;

				//ADDED BY MOHAMED FOR 10% INCREASE ADDED (Libya MSA / DA Error _ Agency Charge)

				if (bcAmt > totalPerAmt) {
					if ($scope.voyagecount == "false") {

						logger.logError("Actual BC Amount should not increase more than 10 Percentage")
						row.actualtcAmount = ""
					} else {
						row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
						$scope.calTaxAmount(row);
					}
				}

				// ADDED BY SUNDAR FOR INCREASE CHECK (10% VARIATION IN PROVISION)

				/*if (parseFloat(bcAmt.toFixed(2)) > row.bcAmount) {

					if ($scope.voyagecount == "false") {
						logger.logError("Actual BC amount should not exceed the system BC amount..!!");
						row.actualtcAmount = "";
					} else {
						row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
						$scope.calTaxAmount(row);
					}

				} */
				else {

					row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
					$scope.calTaxAmount(row);
				}




				// $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
			} else {
				// row.exchangeRate=1.0;
				// var bcAmt = Math.floor((parseFloat(tcAmount) /
				// row.exchangeRate)*100/100);
				row.actualbcAmount = 0;
				row.actualtcAmount = 0;
				$scope.calTaxAmount(row);
				// $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
				logger.logError("Please enter the Exchange Rate in Row" + (index + 1));
			}
			//             
			// if(!isNaN($scope.disbursementAccount.totalActualTCAmount))
			// {
			// var beforeAmount=
			// parseFloat($scope.disbursementAccount.totalActualTCAmount).toFixed(2);
			//                 
			// var totalAmt = parseFloat(beforeAmount) + parseFloat(tcAmount) ;
			//                 
			// $scope.disbursementAccount.totalActualTCAmount = totalAmt;
			// }
			// else{
			//                 
			// $scope.disbursementAccount.totalActualTCAmount =
			// row.actualtcAmount;
			// }
			//            
			$scope.calculateTotalAmount($scope.disbursementAccount.credittables);
			//ADDED BY SUGAND - DA RELATED CHANGES
			$scope.calculateTotalAgencyAmount($scope.disbursementAccount.credittables);
			// END
			$scope.calculategst();

		} else {
			row.actualbcAmount = 0;
			$scope.calTaxAmount(row);
			// $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
			if (row.actualbcAmount != 0) {

				logger.logError("Please enter the TC Amount in Row" + (index + 1));
			}
		}

	}

	// for less then 10% validation
	$scope.actualamountCalculationTCTableCondAgency = function(tcAmount, index, row) {

		if (row.expenseType == "" || row.expenseType == null || row.expenseType == undefined) {
			row.actualbcAmount = 0;
			row.actualtcAmount = 0;
			logger.logerror("Please select Expense Type");
		}
		if (!isNaN(tcAmount) && tcAmount != 0) {
			if (parseFloat(row.exchangeRate) != 0 && row.exchangeRate != "" && !isNaN(row.exchangeRate)) {

				row.select = true;
				row.postponed = false;
				var bcAmt = Math.floor((parseFloat(tcAmount) / row.exchangeRate) * 100) / 100;

				var port = $scope.disbursementAccount.portCode;

				var PerAmt = (parseFloat(row.bcAmount) * 10) / 100
				var totalPerAmt = parseFloat(row.bcAmount) + PerAmt;

				var PerAmt = (parseFloat(row.bcAmount) * 10) / 100
				var totalPerAmtless = parseFloat(row.bcAmount) - PerAmt;



				var bcAmt = parseFloat(tcAmount) / row.exchangeRate;

				//ADDED BY MOHAMED FOR 10% INCREASE ADDED (Libya MSA / DA Error _ Agency Charge)

				if (bcAmt > totalPerAmt) {

					logger.logError("Actual BC Amount should not increase more than 10 Percentage")
					row.actualtcAmount = ""
					row.select = false;

				}

				// ADDED BY SUNDAR FOR INCREASE CHECK (10% VARIATION IN PROVISION)

				/*if (parseFloat(bcAmt.toFixed(2)) > row.bcAmount) {

					logger.logError("Actual BC amount should not exceed the system BC amount..!!");
					row.actualtcAmount = "";
					row.select = false;

				}*/

				/* else if (bcAmt < totalPerAmtless) {
					 
					 if((port.includes("ADANI") && (row.expense == "HATCH COVER CHARGES" || row.expense == "GEAR BOX CHARGES"))){
						 
						 row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
						 $scope.calTaxAmount(row);
						 
					 }
					 // ADDED BY SUGAND - 
					 else if((port.includes("UQR") || port.includes("IQBGT") || port.includes("ICT") || port.includes("IQUQC") || port.includes("IQSS")
							 || port.includes("IQIST") || port.includes("IQSJ") || port.includes("IQSK")
							 && (row.expense == "CUSTOMS SUPERVISION"))){
						 
						 row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
						 $scope.calTaxAmount(row);
						 
					 }
					 // ADDED BY SUGAND FOR SOBBO PORT (SOBBO - Tariff update / Restriction)
					 
					 else if(port.includes("SOBBO") && (row.expense == "WATCHMEN SERVICE CHARGES" || row.expense == "GARBAGE" || row.expense == "LASHING/UNLASHING" || row.expense == "Lashing/Unlashing On deck" || row.expense == "Lashing/Unlashing Under deck")){
						 
						 row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
						 $scope.calTaxAmount(row);
						 
					 }
					 
					 // END
					 
					 //ADDED BY GOKUL FOR PORT (TURKEY - decrease Restriction)
					 
//                                else if((port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRMPT"))){
//                                    
//                                    row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
//                                    $scope.calTaxAmount(row);
//                                    
//                                }
					 
					 //END
					 
					 else if (port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM")
							 || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")){
						 row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
						 $scope.calTaxAmount(row);
					 }
						 else{
					   
						 logger.logError("Actual BC Amount should not decrease less than 10 Percentage")
						 row.actualtcAmount = ""
							 row.select = false;
					 }
					 

				 } */

				else {

					row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
					$scope.calTaxAmount(row);

					// ADDED BY SUGAND
					if (row.serviceTaxFlag != undefined) {
						if ($scope.disbursementAccount.indiaPort) {
							if (row.select && row.serviceTaxFlag) {
								row.chkIndTax = 'Y';
							} else {
								row.chkIndTax = 'N';
							}
							$scope.chkIndTax(row);
						} /*else if($scope.disbursementAccount.uaeport){
                                        if(row.select && row.serviceTaxFlag){
                                            row.chkIndTax = 'Y';
                                        }else{
                                            row.chkIndTax = 'N';
                                        } 
                                        $scope.chkIndTax(row);
                                                            }*/

					}
					else if ($scope.disbursementAccount.indiaPort) {
						if (row.select) {
							row.chkIndTax = 'Y';
						} else {
							row.chkIndTax = 'N';
						}
						$scope.chkIndTax(row);
					} /*else if($scope.disbursementAccount.uaeport){
                                    if(row.select){
                                        row.chkIndTax = 'Y';
                                    }else{
                                        row.chkIndTax = 'N';
                                    }
                                    $scope.chkIndTax(row);
                                }*/
					else {
						$scope.calTaxAmount(row);
					}
					//END
				}







				// $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
			} else {
				// row.exchangeRate=1.0;
				// var bcAmt = Math.floor((parseFloat(tcAmount) /
				// row.exchangeRate)*100/100);
				row.actualbcAmount = 0;
				row.actualtcAmount = 0;
				$scope.calTaxAmount(row);
				// $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
				logger.logError("Please enter the Exchange Rate in Row" + (index + 1));
			}
			//             
			// if(!isNaN($scope.disbursementAccount.totalActualTCAmount))
			// {
			// var beforeAmount=
			// parseFloat($scope.disbursementAccount.totalActualTCAmount).toFixed(2);
			//                 
			// var totalAmt = parseFloat(beforeAmount) + parseFloat(tcAmount) ;
			//                 
			// $scope.disbursementAccount.totalActualTCAmount = totalAmt;
			// }
			// else{
			//                 
			// $scope.disbursementAccount.totalActualTCAmount =
			// row.actualtcAmount;
			// }
			//            
			$scope.calculateTotalAmount($scope.disbursementAccount.credittables);
			//ADDED BY SUGAND - DA RELATED CHANGES
			$scope.calculateTotalAgencyAmount($scope.disbursementAccount.credittables);
			// END
			$scope.calculategst();

		} else {
			row.actualbcAmount = 0;
			$scope.calTaxAmount(row);
			// $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
			if (row.actualbcAmount != 0) {
				logger.logError("Please enter the TC Amount in Row" + (index + 1));
			}
		}

	}

	$scope.actualamountCalculationBCTableAgency = function(bcAmount, index, row) {

		if (row.actualbcAmount != "" && !isNaN(row.actualbcAmount)) {
			//         if (parseFloat(row.actualtcAmount) != 0 && row.actualtcAmount != "" && !isNaN(row.actualtcAmount)) {
			console.log("test");
			var tcAmt = Math.floor((parseFloat(bcAmount) * row.exchangeRate) * 100) / 100;
			row.actualtcAmount = parseFloat(tcAmt).toFixed(2);
			//row.exchangeRate = (parseFloat(row.tcAmount) / parseFloat(bcAmount)).toFixed(2);
			$scope.calTaxAmount(row);

			var port = $scope.disbursementAccount.portCode;

			var PerAmt = (parseFloat(row.bcAmount) * 10) / 100
			var totalPerAmt = parseFloat(row.bcAmount) + PerAmt;

			//ADDED BY MOHAMED FOR 10% INCREASE ADDED (Libya MSA / DA Error _ Agency Charge)

			if (bcAmount > totalPerAmt) {
				if ($scope.voyagecount == "false") {

					logger.logError("Actual BC Amount should not increase more than 10 Percentage")
					row.actualbcAmount = ""
				}
			}

			// ADDED BY SUNDAR FOR INCREASE CHECK (10% VARIATION IN PROVISION)

			/*if (bcAmount > row.bcAmount) {
				if ($scope.voyagecount == "false") {
					logger.logError("Actual BC amount should not exceed the system BC amount..!!");
					row.actualbcAmount = "";
				}
			}*/


			// $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
			/*} else {
				row.actualbcAmount = 0;
				row.exchangeRate = 0;
				$scope.calTaxAmount(row);
				// $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
				logger.logError("Please enter the TC Amount in Row" + (index + 1));
			}*/

			// if(!isNaN($scope.disbursementAccount.totalActualBCAmount))
			// {
			// var beforeAmount=
			// parseFloat($scope.disbursementAccount.totalActualBCAmount).toFixed(2);
			//                     
			// var totalAmt = parseFloat(beforeAmount) + parseFloat(bcAmount) ;
			//                     
			// $scope.disbursementAccount.totalActualBCAmount = totalAmt;
			// }
			// else{
			//                     
			// $scope.disbursementAccount.totalActualBCAmount =
			// row.actualbcAmount;
			// }

			$scope.calculateTotalAmount($scope.disbursementAccount.credittables);
			//ADDED BY SUGAND - DA RELATED CHANGES
			$scope.calculateTotalAgencyAmount($scope.disbursementAccount.credittables);
			// END
			$scope.calculategst();

		} else {
			//row.actualtcAmount = 0;
			$scope.calTaxAmount(row);
			// $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
			//logger.logError("Please enter the BC Amount in Row" + (index + 1));
		}
	}

	// for less then 10% condition
	$scope.actualamountCalculationBCTableCondAgency = function(bcAmount, index, row) {
		if (bcAmount != 0) {
			if (row.actualbcAmount != "" && !isNaN(row.actualbcAmount) && parseFloat(row.actualbcAmount) != 0) {
				//             if (parseFloat(row.actualtcAmount) != 0 && row.actualtcAmount != "" && !isNaN(row.actualtcAmount)) {
				console.log("test");
				var tcAmt = Math.floor((parseFloat(bcAmount) * row.exchangeRate) * 100) / 100;
				row.actualtcAmount = parseFloat(tcAmt).toFixed(2);
				// row.exchangeRate = (parseFloat(row.tcAmount) / parseFloat(bcAmount)).toFixed(2);
				$scope.calTaxAmount(row);
				row.select = true;
				row.postponed = false;
				var port = $scope.disbursementAccount.portCode;



				// ADDED BY SUGAND
				if (row.serviceTaxFlag != undefined) {
					if ($scope.disbursementAccount.indiaPort) {
						if (row.select && row.serviceTaxFlag) {
							row.chkIndTax = 'Y';
						} else {
							row.chkIndTax = 'N';
						}
						$scope.chkIndTax(row);
					} /*else if($scope.disbursementAccount.uaeport){
                            if(row.select && row.serviceTaxFlag){
                                row.chkIndTax = 'Y';
                            }else{
                                row.chkIndTax = 'N';
                            } 
                            $scope.chkIndTax(row);
                                                }*/

				}
				else if ($scope.disbursementAccount.indiaPort) {
					if (row.select) {
						row.chkIndTax = 'Y';
					} else {
						row.chkIndTax = 'N';
					}
					$scope.chkIndTax(row);
				} /*else if($scope.disbursementAccount.uaeport){
                        if(row.select){
                            row.chkIndTax = 'Y';
                        }else{
                            row.chkIndTax = 'N';
                        }
                        $scope.chkIndTax(row);
                    }*/
				else {
					$scope.calTaxAmount(row);
				}
				//END

				var PerAmt = (parseFloat(row.bcAmount) * 10) / 100
				var totalPerAmt = parseFloat(row.bcAmount) + PerAmt;

				var PerAmt = (parseFloat(row.bcAmount) * 10) / 100
				var totalPerAmtless = parseFloat(row.bcAmount) - PerAmt;


				// END

				//ADDED BY MOHAMED FOR 10% INCREASE ADDED (Libya MSA / DA Error _ Agency Charge)
				if (bcAmount > totalPerAmt) {
					if ($scope.voyagecount == "false") {

						logger.logError("Actual BC Amount should not increase more than 10 Percentage")
						row.actualbcAmount = ""
					}
				}

				// ADDED BY SUNDAR FOR INCREASE CHECK (10% VARIATION IN PROVISION)

				/*if (bcAmount > row.bcAmount) {
					if ($scope.voyagecount == "false") {
						logger.logError("Actual BC amount should not exceed the system BC amount..!!");
						row.actualbcAmount = "";
					}
				}*/

				/* else if (bcAmount < totalPerAmtless) {

					 
					 if((port.includes("ADANI")
						 || port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") 
						 || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN") && (row.expense == "HATCH COVER CHARGES" || row.expense == "GEAR BOX CHARGES"))){
						 
						 
						 
					 }else if((port.includes("UQR") || port.includes("IQBGT") || port.includes("ICT") || port.includes("IQUQC") || port.includes("IQSS")
							 || port.includes("IQIST") || port.includes("IQSJ") || port.includes("IQSK")
							 && (row.expense == "CUSTOMS SUPERVISION"))){
						 
						 
						 
					 }
					 
					 // ADDED BY SUGAND FOR SOBBO PORT (SOBBO - Tariff update / Restriction)
					 
					 else if(port.includes("SOBBO") && (row.expense == "WATCHMEN SERVICE CHARGES" || row.expense == "GARBAGE" || row.expense == "LASHING/UNLASHING" || row.expense == "Lashing/Unlashing On deck" || row.expense == "Lashing/Unlashing Under deck")){
						 
						 
					 }
					 
					 // END
					 
				   //ADDED BY GOKUL FOR PORT (TURKEY - decrease Restriction)
					 
//                            else if((port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRMPT"))){
//                                
//                                row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
//                                $scope.calTaxAmount(row);
//                                
//                            }
					 
					 //END
					 
					 else{
						 
						  if ($scope.voyagecount == "false"){ 
						 logger.logError("Actual BC Amount should not decrease less than 10 Percentage")
						 row.actualbcAmount = ""
						  } 
					 }
					 

				 }*/


				// $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
				/*} else {
					row.actualbcAmount = 0;
					row.exchangeRate = 0;
					$scope.calTaxAmount(row);
					// $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
					logger.logError("Please enter the TC Amount in Row" + (index + 1));
				}*/

				// if(!isNaN($scope.disbursementAccount.totalActualBCAmount))
				// {
				// var beforeAmount=
				// parseFloat($scope.disbursementAccount.totalActualBCAmount).toFixed(2);
				//                     
				// var totalAmt = parseFloat(beforeAmount) +
				// parseFloat(bcAmount) ;
				//                     
				// $scope.disbursementAccount.totalActualBCAmount = totalAmt;
				// }
				// else{
				//                     
				// $scope.disbursementAccount.totalActualBCAmount =
				// row.actualbcAmount;
				// }

				$scope.calculateTotalAmount($scope.disbursementAccount.credittables);
				//ADDED BY SUGAND - DA RELATED CHANGES
				$scope.calculateTotalAgencyAmount($scope.disbursementAccount.credittables);
				// END
				$scope.calculategst();

			}
		} else {
			// row.actualtcAmount = 0;
			$scope.calTaxAmount(row);
			// $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
			//logger.logError("Please enter the BC Amount in Row" + (index + 1));
		}
	}

	//END

	// Actual

	$scope.actualamountCalculationTCTable = function(tcAmount, index, row) {

		if (row.expenseType == "" || row.expenseType == null || row.expenseType == undefined) {
			row.actualbcAmount = 0;
			row.actualtcAmount = 0;
			logger.logerror("Please select Expense Type");
		}
		if (!isNaN(tcAmount)) {
			if (parseFloat(row.exchangeRate) != 0 && row.exchangeRate != "" && !isNaN(row.exchangeRate)) {
				var bcAmt = Math.floor((parseFloat(tcAmount) / row.exchangeRate) * 100) / 100;

				var port = $scope.disbursementAccount.portCode;

				var PerAmt = (parseFloat(row.bcAmount) * 10) / 100
				var totalPerAmt = parseFloat(row.bcAmount) + PerAmt;


				var bcAmt = parseFloat(tcAmount) / row.exchangeRate;

				if ($scope.vendor || ($scope.vendor && $scope.chargesDAList.includes(row.expense))) {
					if (($scope.disbursementAccount.supplierCode == 'VBLU0003' && (port.includes("OMSOH")))) {
						if (bcAmt > totalPerAmt) {
							if ($scope.voyagecount == "false") {

								logger.logError("Actual BC Amount should not increase more than 10 Percentage")
								row.actualtcAmount = ""
							} else {
								row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
								$scope.calTaxAmount(row);
							}
						} else {

							row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
							$scope.calTaxAmount(row);
						}
					} else {
						row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
						$scope.calTaxAmount(row);
					}
				}

				//             var port = $scope.disbursementAccount.portCode;
				else if ((row.expense == "GARBAGE" && (port.includes("SAJUB") || port.includes("SADMM") || port.includes("SARGT") || port.includes("SAJED") || port.includes("SASCT") || port.includes("NCT")
					|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
					//                        || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
					/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
					|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
						|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
					//                        || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI")        
				))
					|| (port.includes("JEA")
						|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
						//                                || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
						/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
						|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
							|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
						//                                || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI") && row.expense == "TUG USAGE CHRGS") || (port.includes("CNSHK")
						&& row.expense == "TUG USAGE CHRGS") || (port.includes("CNSHK")
							|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
							//                                 || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
							/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
							|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
								|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
							//                                 || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI") && row.expense == "HKG 2 ND PILOTAGE PACKAGE")
							&& row.expense == "HKG 2 ND PILOTAGE PACKAGE")
					|| (port.includes("INHZA")
						|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
						//                                || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
						/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
						|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
							|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
						//                                || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI") && row.expense == "GANGWAY CHARGES")
						&& row.expense == "GANGWAY CHARGES")
					|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
					//                                || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
					/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
					|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
						|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
					//                                || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI")){
				) {

					row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
					$scope.calTaxAmount(row);
				} else if (row.expense == "Terminal Stevedore" && (port.includes("CNDCB")
					|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
					//                        || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
					/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
					|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
						|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
					//                        || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI"))
				)
					|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
					//                        || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
					/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
					|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
						|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
					//                        || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI")){
				) {

					row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
					$scope.calTaxAmount(row);
				} else if ((port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNNSA") || port.includes("CNTAO") || port.includes("CNXMN") || port.includes("CNDCB")
					|| port.includes("KRPUS") || port.includes("KRKAN") || port.includes("PSA") || port.includes("CNSHK")
					|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
					//                        || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
					/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
					|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
						|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
					//                        || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI")  
				)) {

					row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
					$scope.calTaxAmount(row);
				}

				// ADDED BY SUGAND - 10 % Restriction - SMI _ NDEC-2303
				else if (port.includes("GTI") && $scope.disbursementAccount.voyageNo == "NDEC-2303" && (row.expense == "HATCH COVER MOVES VIA QUAY" || row.expense == "GEAR BOX CHARGES 20")
				) {
					row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
					$scope.calTaxAmount(row);
				}

				// END

				else {

					if ((port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNNSA") || port.includes("CNTAO") || port.includes("CNXMN") || port.includes("CNDCB")
						|| port.includes("KRPUS") || port.includes("KRKAN") || port.includes("PSA") || port.includes("CNSHK")
						|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
						//                            || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
						/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
						|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
							|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
						//                            || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI")
					)) {

					} else {
					/*	if ((port.includes("PTLIS") || port.includes("PTLEI")) && parseFloat(bcAmt.toFixed(2)) > parseFloat(row.bcAmount.toFixed(2))) {  //// ADDED BY MOHAMED RIYAS 10 % Variation -_ Marine Charge_ PTLIS,PTLEI
							if ($scope.voyagecount == "false") {
								logger.logError("Actual BC amount should not exceed the system BC amount..!!");
								row.actualtcAmount = "";
							}
						} else */
						if (bcAmt > totalPerAmt) {
							if ($scope.voyagecount == "false") {

								logger.logError("Actual BC Amount should not increase more than 10 Percentage")
								row.actualtcAmount = ""
							} else {
								row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
								$scope.calTaxAmount(row);
							}
						} else {

							row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
							$scope.calTaxAmount(row);
						}

					}

				}


				// $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
			} else {
				// row.exchangeRate=1.0;
				// var bcAmt = Math.floor((parseFloat(tcAmount) /
				// row.exchangeRate)*100/100);
				row.actualbcAmount = 0;
				row.actualtcAmount = 0;
				$scope.calTaxAmount(row);
				// $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
				logger.logError("Please enter the Exchange Rate in Row" + (index + 1));
			}
			//             
			// if(!isNaN($scope.disbursementAccount.totalActualTCAmount))
			// {
			// var beforeAmount=
			// parseFloat($scope.disbursementAccount.totalActualTCAmount).toFixed(2);
			//                 
			// var totalAmt = parseFloat(beforeAmount) + parseFloat(tcAmount) ;
			//                 
			// $scope.disbursementAccount.totalActualTCAmount = totalAmt;
			// }
			// else{
			//                 
			// $scope.disbursementAccount.totalActualTCAmount =
			// row.actualtcAmount;
			// }
			//            
			$scope.calculateTotalAmount($scope.disbursementAccount.credittables);
			//ADDED BY SUGAND - DA RELATED CHANGES
			$scope.calculateTotalAgencyAmount($scope.disbursementAccount.credittables);
			// END
			$scope.calculategst();

		} else {
			row.actualbcAmount = 0;
			$scope.calTaxAmount(row);
			// $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
			if (row.actualbcAmount != 0) {

				logger.logError("Please enter the TC Amount in Row" + (index + 1));
			}
		}

	}


	// for less then 10% validation
	$scope.actualamountCalculationTCTableCond = function(tcAmount, index, row) {

		if (row.expenseType == "" || row.expenseType == null || row.expenseType == undefined) {
			row.actualbcAmount = 0;
			row.actualtcAmount = 0;
			logger.logerror("Please select Expense Type");
		}
		if (!isNaN(tcAmount) && tcAmount != 0) {
			if (parseFloat(row.exchangeRate) != 0 && row.exchangeRate != "" && !isNaN(row.exchangeRate)) {

				row.select = true;
				row.postponed = false;
				var bcAmt = Math.floor((parseFloat(tcAmount) / row.exchangeRate) * 100) / 100;

				var port = $scope.disbursementAccount.portCode;

				var PerAmt = (parseFloat(row.bcAmount) * 10) / 100
				var totalPerAmt = parseFloat(row.bcAmount) + PerAmt;

				var PerAmt = (parseFloat(row.bcAmount) * 10) / 100
				var totalPerAmtless = parseFloat(row.bcAmount) - PerAmt;



				var bcAmt = parseFloat(tcAmount) / row.exchangeRate;

				if ($scope.vendor || ($scope.vendor && $scope.chargesDAList.includes(row.expense))) {
					if (($scope.disbursementAccount.supplierCode == 'VBLU0003' && (port.includes("OMSOH")))) {
						if (bcAmt > totalPerAmt) {
							if ($scope.voyagecount == "false") {

								logger.logError("Actual BC Amount should not increase more than 10 Percentage")
								row.actualtcAmount = ""
							} else {
								row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
								$scope.calTaxAmount(row);
							}
						} else {

							row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
							$scope.calTaxAmount(row);
						}
					} else {
						row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
						$scope.calTaxAmount(row);
					}
				}

				//               var port = $scope.disbursementAccount.portCode;
				else if ((row.expense == "GARBAGE" && (port.includes("SAJUB") || port.includes("SADMM") || port.includes("SARGT") || port.includes("SAJED") || port.includes("SASCT") || port.includes("NCT")
					|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
					//                           || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
					/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
					|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
						|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
					//                           || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI")     
				))
					|| (port.includes("JEA")
						|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
						//                                || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
						/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
						|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
							|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
						//                                || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI") && row.expense == "TUG USAGE CHRGS") || (port.includes("CNSHK") && row.expense == "HKG 2 ND PILOTAGE PACKAGE")
						&& row.expense == "TUG USAGE CHRGS") || (port.includes("CNSHK") && row.expense == "HKG 2 ND PILOTAGE PACKAGE")
					|| (port.includes("INHZA")
						|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
						//                                || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
						/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
						|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
							|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
						//                                || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI") && row.expense == "GANGWAY CHARGES")){
						&& row.expense == "GANGWAY CHARGES")) {

					row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
					$scope.calTaxAmount(row);
				} else if (row.expense == "Terminal Stevedore" && (port.includes("CNDCB")
					|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
					//                        || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
					/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
					|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
						|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
					//                        || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI"))){
				)) {

					row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
					$scope.calTaxAmount(row);

				} else if (row.expense == "IMMIGRATION CLEARANCE CHARGES" && (port.includes("AEKHL")
					|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
					//                        || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
					/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
					|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
						|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
					//                        || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI"))){
				)) {

					if (tcAmount < 66 || tcAmount > 132) {
						logger.logError("Actual TC Amount should between 66 to 132")
						row.actualtcAmount = ""
						row.select = false;
					}

				} else if ((port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNNSA") || port.includes("CNTAO") || port.includes("CNXMN") || port.includes("CNDCB")
					|| port.includes("KRPUS") || port.includes("KRKAN") || port.includes("PSA") || port.includes("CNSHK")
					|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
					//                        || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
					/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
					|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
						|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
					//                        || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI")
				)) {

					row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
					$scope.calTaxAmount(row);


				}
				// ADDED BY SUGAND - 10 % Restriction - SMI _ NDEC-2303
				else if (port.includes("GTI") && $scope.disbursementAccount.voyageNo == "NDEC-2303" && (row.expense == "HATCH COVER MOVES VIA QUAY" || row.expense == "GEAR BOX CHARGES 20")
				) {
					row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
					$scope.calTaxAmount(row);
				}

				// END

				else {
					if ((port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNNSA") || port.includes("CNTAO") || port.includes("CNXMN") || port.includes("CNDCB")
						|| port.includes("KRPUS") || port.includes("KRKAN") || port.includes("PSA") || port.includes("CNSHK")
						|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
						//                            || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
						/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
						|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
							|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
						//                            || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI")    
					)) {

					} else {
						if ((port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNNSA") || port.includes("CNTAO") || port.includes("CNXMN") || port.includes("CNDCB")
							|| port.includes("KRPUS") || port.includes("KRKAN") || port.includes("PSA") || port.includes("CNSHK")
							|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
							//                                || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
							/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
							|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
								|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
							//                                || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI")
						)) {

						} else {
							
							/*if ((port.includes("PTLIS") || port.includes("PTLEI")) && parseFloat(bcAmt.toFixed(2)) > parseFloat(row.bcAmount.toFixed(2))) {  //// ADDED BY MOHAMED RIYAS 10 % Variation -_ Marine Charge_ PTLIS,PTLEI
								if ($scope.voyagecount == "false") {
									logger.logError("Actual BC amount should not exceed the system BC amount..!!");
									row.actualtcAmount = "";
								}
							} else */
							if (bcAmt > totalPerAmt) {

								logger.logError("Actual BC Amount should not increase more than 10 Percentage")
								row.actualtcAmount = ""
								row.select = false;

							} else if (bcAmt < totalPerAmtless) {

								if ((port.includes("ADANI") && (row.expense == "HATCH COVER CHARGES" || row.expense == "GEAR BOX CHARGES"))) {

									row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
									$scope.calTaxAmount(row);

								}
								// ADDED BY SUGAND - 
								else if ((port.includes("UQR") || port.includes("IQBGT") || port.includes("ICT") || port.includes("IQUQC") || port.includes("IQSS")
									|| port.includes("IQIST") || port.includes("IQSJ") || port.includes("IQSK")
									&& (row.expense == "CUSTOMS SUPERVISION"))) {

									row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
									$scope.calTaxAmount(row);

								}
								// ADDED BY SUGAND FOR SOBBO PORT (SOBBO - Tariff update / Restriction)

								else if (port.includes("SOBBO") && (row.expense == "WATCHMEN SERVICE CHARGES" || row.expense == "GARBAGE" || row.expense == "LASHING/UNLASHING" || row.expense == "Lashing/Unlashing On deck" || row.expense == "Lashing/Unlashing Under deck")) {

									row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
									$scope.calTaxAmount(row);

								}

								// END

								//ADDED BY GOKUL FOR PORT (TURKEY - decrease Restriction)

								//                                else if((port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRMPT"))){
								//                                    
								//                                    row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
								//                                    $scope.calTaxAmount(row);
								//                                    
								//                                }

								//END

								// ADDED BY SUNDAR FOR REMOVE DECRESE LEVEL RESTRICTION (10 % Restriction _ Egypt) -- (GLOBAL LOGISTICS SERVICE - VIETNAM PORT TARIFF) -- (10% VARIATION TO BE APPLIED FOR NOATUM MARITIME) -- (IDJKT_PORT TARIFF) -- (PORT TARIFF UPDATE AT MUKALLA) -- (PORT TARIFF NEW Request - ESALG,ESAPM,ESCSP,ESTTI - TT2500016)

								else if (port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
									|| port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN") || port.includes("ESALG") || port.includes("ESTTI")
									//                                		|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
									|| port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI") || port.includes("EGEDI")
									|| port.includes("VNHPH") || port.includes("VNSGN") || port.includes("VNVUT") || port.includes("VNCMT") || port.includes("VNITC") || port.includes("IDJKT") || port.includes("YEMKX")) {
									
									row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
									$scope.calTaxAmount(row);
								}
								
								// ADDED BY MOHAMED FOR REMOVE DECRESE LEVEL RESTRICTION (10% VARIATION - LIBYA) -- (AL BAHRAIN SHIPPING AGENCY - LIBYA)

								else if ($scope.disbursementAccount.supplierCode == 'VALB0007') {
									
									row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
									$scope.calTaxAmount(row);
								}
								
								//end
								
								// ADDED BY MOHAMED RIYAS 10 % Variation -_ Marine Charge_ PTLIS,PTLEI
								else if (port.includes("PTLIS") || port.includes("PTLEI")) {
									row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
									$scope.calTaxAmount(row);
								}
								// END
								
								else {

									logger.logError("Actual BC Amount should not decrease less than 10 Percentage")
									row.actualtcAmount = ""
									row.select = false;
								}


							} else {

								row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
								$scope.calTaxAmount(row);

								// ADDED BY SUGAND
								if (row.serviceTaxFlag != undefined) {
									if ($scope.disbursementAccount.indiaPort) {
										if (row.select && row.serviceTaxFlag) {
											row.chkIndTax = 'Y';
										} else {
											row.chkIndTax = 'N';
										}
										$scope.chkIndTax(row);
									} /*else if($scope.disbursementAccount.uaeport){
                                        if(row.select && row.serviceTaxFlag){
                                            row.chkIndTax = 'Y';
                                        }else{
                                            row.chkIndTax = 'N';
                                        } 
                                        $scope.chkIndTax(row);
                                                            }*/

								}
								else if ($scope.disbursementAccount.indiaPort) {
									if (row.select) {
										row.chkIndTax = 'Y';
									} else {
										row.chkIndTax = 'N';
									}
									$scope.chkIndTax(row);
								} /*else if($scope.disbursementAccount.uaeport){
                                    if(row.select){
                                        row.chkIndTax = 'Y';
                                    }else{
                                        row.chkIndTax = 'N';
                                    }
                                    $scope.chkIndTax(row);
                                }*/
								else {
									$scope.calTaxAmount(row);
								}
								//END
							}

						}
					}

				}


				// $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
			} else {
				// row.exchangeRate=1.0;
				// var bcAmt = Math.floor((parseFloat(tcAmount) /
				// row.exchangeRate)*100/100);
				row.actualbcAmount = 0;
				row.actualtcAmount = 0;
				$scope.calTaxAmount(row);
				// $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
				logger.logError("Please enter the Exchange Rate in Row" + (index + 1));
			}
			//             
			// if(!isNaN($scope.disbursementAccount.totalActualTCAmount))
			// {
			// var beforeAmount=
			// parseFloat($scope.disbursementAccount.totalActualTCAmount).toFixed(2);
			//                 
			// var totalAmt = parseFloat(beforeAmount) + parseFloat(tcAmount) ;
			//                 
			// $scope.disbursementAccount.totalActualTCAmount = totalAmt;
			// }
			// else{
			//                 
			// $scope.disbursementAccount.totalActualTCAmount =
			// row.actualtcAmount;
			// }
			//            
			$scope.calculateTotalAmount($scope.disbursementAccount.credittables);
			//ADDED BY SUGAND - DA RELATED CHANGES
			$scope.calculateTotalAgencyAmount($scope.disbursementAccount.credittables);
			// END
			$scope.calculategst();

		} else {
			row.actualbcAmount = 0;
			$scope.calTaxAmount(row);
			// $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
			if (row.actualbcAmount != 0) {
				logger.logError("Please enter the TC Amount in Row" + (index + 1));
			}
		}

	}

	// operation

	$scope.bcamountCalculation = function(actualtcAmountOpr, index, rowOpr) {

		// row.tcamount =parseFloat(tcamount);
		if ($scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {
			var bcAmt = (parseFloat(actualtcAmountOpr) / $scope.disbursementAccount.exchangeRate).toFixed(2);
			rowOpr.actualbcAmountOpr = bcAmt;
			$scope.totalAmountCalculationOpr();
		} else {
			$scope.disbursementAccount.exchangeRate = 1.0;
			var bcAmt = (parseFloat(actualtcAmountOpr) / $scope.disbursementAccount.exchangeRate).toFixed(2);
			rowOpr.actualbcAmountOpr = bcAmt;
			$scope.totalAmountCalculationOpr();
		}

	}

	$scope.totalAmountCalculationOpr = function() {

		var crDtlRowDatas = $scope.disbursementAccount.operationtables;
		var bcAmt = 0, tcAmt = 0;
		angular.forEach(crDtlRowDatas, function(item, key) {
			bcAmt += parseFloat(crDtlRowDatas[key].actualbcAmountOpr);
			tcAmt += parseFloat(crDtlRowDatas[key].actualtcAmountOpr);
			$scope.disbursementAccount.totalActualBCAmountOpr = bcAmt.toFixed(2);
			$scope.disbursementAccount.totalActualTCAmountOpr = tcAmt.toFixed(2);

		});

		$scope.disbursementAccount.grandtotalTCAmount = parseFloat($scope.disbursementAccount.totalTCAmountOpr) + parseFloat($scope.disbursementAccount.totalTCAmount);
		$scope.disbursementAccount.grandtotalBCAmount = parseFloat($scope.disbursementAccount.totalBCAmountOpr) + parseFloat($scope.disbursementAccount.totalBCAmount);

		$scope.disbursementAccount.grandtotalActualTCAmount = parseFloat($scope.disbursementAccount.totalActualTCAmountOpr) + parseFloat($scope.disbursementAccount.totalActualTCAmount);
		$scope.disbursementAccount.grandtotalActualBCAmount = parseFloat($scope.disbursementAccount.totalActualBCAmountOpr) + parseFloat($scope.disbursementAccount.totalActualBCAmount);
	}

	$scope.totalbcamountCalculation = function(tcAmountOpr, index, rowOpr) {

		// row.tcamount =parseFloat(tcamount);
		if ($scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {
			var bcAmt = (parseFloat(tcAmountOpr) / $scope.disbursementAccount.exchangeRate).toFixed(2);
			rowOpr.bcAmountOpr = bcAmt;
			$scope.totalAmountCalculationOprTotal();
		} else {
			$scope.disbursementAccount.exchangeRate = 1.0;
			var bcAmt = (parseFloat(tcAmountOpr) / $scope.disbursementAccount.exchangeRate).toFixed(2);
			rowOpr.bcAmountOpr = bcAmt;
			$scope.totalAmountCalculationOprTotal();
		}

	}

	$scope.totalAmountCalculationOprTotal = function() {

		var crDtlRowDatas = $scope.disbursementAccount.operationtables;
		var bcAmt = 0, tcAmt = 0;
		angular.forEach(crDtlRowDatas, function(item, key) {
			bcAmt += parseFloat(crDtlRowDatas[key].bcAmountOpr);
			tcAmt += parseFloat(crDtlRowDatas[key].tcAmountOpr);
			$scope.disbursementAccount.totalBCAmountOpr = bcAmt.toFixed(2);
			$scope.disbursementAccount.totalTCAmountOpr = tcAmt.toFixed(2);

		});

	}

	// operation


	$scope.actualamountCalculationTCTableOpr = function(tcAmountOpr, index, rowOpr) {

		if (rowOpr.expenseTypeOpr == "" || rowOpr.expenseTypeOpr == null || rowOpr.expenseTypeOpr == undefined) {
			rowOpr.actualbcAmountOpr = 0;
			rowOpr.actualtcAmountOpr = 0;
			logger.logerror("Please select Expense Type");

		}/*else if(rowOpr.expenseTypeOpr == "EC003" || rowOpr.expenseTypeOpr =="EC008"  ){*/

		if (rowOpr.bcAmountOpr == "" || rowOpr.bcAmountOpr == null || rowOpr.bcAmountOpr == undefined || rowOpr.bcAmountOpr == "0") {
			rowOpr.bcAmountOpr = 0;
		}

		if (!isNaN(tcAmountOpr)) {
			if (parseFloat(rowOpr.exchangeRateOpr) != 0 && rowOpr.exchangeRateOpr != "" && !isNaN(rowOpr.exchangeRateOpr)) {

				var PerAmtOpr = (parseFloat(rowOpr.bcAmountOpr) * 10) / 100
				var totalPerAmtOpr = parseFloat(rowOpr.bcAmountOpr) + PerAmtOpr;

				var bcAmtOpr = parseFloat(tcAmountOpr) / rowOpr.exchangeRateOpr;

				if (rowOpr.expenseTypeOpr == "EC003" || rowOpr.expenseTypeOpr == "EC018" || (rowOpr.expenseTypeOpr == "EC008") || rowOpr.expenseTypeOpr == "EC009" || row.expenseTypeOpr == "EC012" || rowOpr.expenseTypeOpr == "EC013" || rowOpr.expenseTypeOpr == "EC014" || row.expenseTypeOpr == "EC020" || row.expenseTypeOpr == "EC011" || row.expenseTypeOpr == "EC015" || row.expenseTypeOpr == "EC019") {

					if ($scope.vendor) {
						row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
						$scope.calTaxAmountOpr(row);
					}

					else if (port.includes("CNDCB") || port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNNSA") || port.includes("CNXMN") || port.includes("CNTAO")
						|| port.includes("KRPUS") || port.includes("KRKAN") || port.includes("PSA") || port.includes("CNSHK") || (port.includes("INCOK") && rowOpr.expenseTypeOpr == "EC009")

						|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
						//                || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
						/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
						|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
							|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
						//                || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI") ||
						||
						(rowOpr.expenseTypeOpr == "EC008" && (bcAmtOpr < totalPerAmtOpr))
					) {

						row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);

					} else if (rowOpr.expenseTypeOpr != "EC008") {
						if (row.expenseTypeOpr == "EC012" && (port.includes("CNDCB")
							|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
							//                                   || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
							/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
							|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
								|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
							//                                   || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI")) ){
						)) {

							row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
							//$scope.calTaxAmountOpr(row);

						} else {


							if (port.includes("CNDCB") || port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNNSA") || port.includes("CNXMN") || port.includes("CNTAO")
								|| port.includes("KRPUS") || port.includes("KRKAN") || port.includes("PSA") || port.includes("CNSHK") || (port.includes("INCOK") && rowOpr.expenseTypeOpr == "EC009")

								|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
								//                                || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
								/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
								|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
									|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
								//                                || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI")
							) {

								//                               } else if((port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRMPT"))){ //ADDED BY GOKUL FOR PORT (TURKEY - decrease Restriction)
								//                                   
								//                                   row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
								//                                   $scope.calTaxAmountOpr(row);

							} else {
								if (bcAmtOpr > totalPerAmtOpr) {
									if ($scope.voyagecount == "false") {

										logger.logError("Actual BC Amount should not increase more than 10 Percentage")
										rowOpr.actualtcAmountOpr = ""
									} else {
										rowOpr.actualbcAmountOpr = parseFloat(bcAmtOpr).toFixed(2);
										$scope.calTaxAmountOpr(rowOpr);
									}
								} else if (bcAmtOpr < totalPerAmtOpr) {

									// ADDED BY SUNDAR FOR REMOVE DECRESE LEVEL RESTRICTION (10 % Restriction _ Egypt) -- (GLOBAL LOGISTICS SERVICE - VIETNAM PORT TARIFF) -- (10% VARIATION TO BE APPLIED FOR NOATUM MARITIME) -- (IDJKT_PORT TARIFF) -- (PORT TARIFF UPDATE AT MUKALLA) -- (PORT TARIFF NEW Request - ESALG,ESAPM,ESCSP,ESTTI - TT2500016)

									if (port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI") || port.includes("EGEDI")
										|| port.includes("VNHPH") || port.includes("VNSGN") || port.includes("VNVUT") || port.includes("VNCMT") || port.includes("VNITC")
										|| port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC")
										|| port.includes("ESBST") || port.includes("ESTPN") || port.includes("ESALG") || port.includes("ESTTI") || port.includes("IDJKT") || port.includes("YEMKX")) {
										rowOpr.actualbcAmountOpr = parseFloat(bcAmtOpr).toFixed(2);
										$scope.calTaxAmountOpr(rowOpr);
									}

									// END

									else if ($scope.voyagecount == "false" && (rowOpr.expenseTypeOpr != "EC020")) {

										logger.logError("Actual BC Amount should not decrease less than 10 Percentage")
										rowOpr.actualtcAmountOpr = ""
									} else {
										rowOpr.actualbcAmountOpr = parseFloat(bcAmtOpr).toFixed(2);
										$scope.calTaxAmountOpr(rowOpr);
									}
								}

								else {

									if (rowOpr.expenseTypeOpr != "EC020") {

										rowOpr.actualbcAmountOpr = parseFloat(bcAmtOpr).toFixed(2);
										$scope.calTaxAmountOpr(rowOpr);

									} else {

										if (bcAmtOpr > parseFloat(rowOpr.bcAmountOpr) && $scope.voyagecount == "false") {

											logger.logError("Actual BC Amount should not greater than BC amount")
											rowOpr.actualtcAmountOpr = ""



										} else {

											rowOpr.actualbcAmountOpr = parseFloat(bcAmtOpr).toFixed(2);
											$scope.calTaxAmountOpr(rowOpr);

										}


									}
								}

							}
						}

					} else {

						if (port.includes("CNDCB") || port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNNSA") || port.includes("CNXMN") || port.includes("CNTAO")
							|| port.includes("KRPUS") || port.includes("KRKAN") || port.includes("PSA") || port.includes("CNSHK") || (port.includes("INCOK") && rowOpr.expenseTypeOpr == "EC009")

							|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
							//                                   || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
							/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
							|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
								|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
							//                                   || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI")
						) {

							row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);

						} else if ($scope.disbursementAccount.supplierCode != 'VSIM0006') {

							if (port.includes("CNDCB") || port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNNSA") || port.includes("CNXMN") || port.includes("CNTAO")
								|| port.includes("KRPUS") || port.includes("KRKAN") || port.includes("PSA") || port.includes("CNSHK") || (port.includes("INCOK") && rowOpr.expenseTypeOpr == "EC009")

								|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
								//                                || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
								/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
								|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
									|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
								//                                || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI")
							) {

								//                               }  else if((port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRMPT"))){ //ADDED BY GOKUL FOR PORT (TURKEY - decrease Restriction)
								//                                       
								//                                       row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
								//                                       $scope.calTaxAmountOpr(row);

							} else {
								if (bcAmtOpr > totalPerAmtOpr) {
									if ($scope.voyagecount == "false") {

										logger.logError("Actual BC Amount should not increase more than 10 Percentage")
										rowOpr.actualtcAmountOpr = ""
									} else {
										rowOpr.actualbcAmountOpr = parseFloat(bcAmtOpr).toFixed(2);
										$scope.calTaxAmountOpr(rowOpr);
									}
								} else if (bcAmtOpr < totalPerAmtOpr) {

									// ADDED BY SUNDAR FOR REMOVE DECRESE LEVEL RESTRICTION (10 % Restriction _ Egypt) -- (GLOBAL LOGISTICS SERVICE - VIETNAM PORT TARIFF) -- (10% VARIATION TO BE APPLIED FOR NOATUM MARITIME) -- (IDJKT_PORT TARIFF) -- (PORT TARIFF UPDATE AT MUKALLA) -- (PORT TARIFF NEW Request - ESALG,ESAPM,ESCSP,ESTTI - TT2500016)

									if (port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI") || port.includes("EGEDI")
										|| port.includes("VNHPH") || port.includes("VNSGN") || port.includes("VNVUT") || port.includes("VNCMT") || port.includes("VNITC")
										|| port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC")
										|| port.includes("ESBST") || port.includes("ESTPN") || port.includes("ESALG") || port.includes("ESTTI") || port.includes("IDJKT") || port.includes("YEMKX")) {
										rowOpr.actualbcAmountOpr = parseFloat(bcAmtOpr).toFixed(2);
										$scope.calTaxAmountOpr(rowOpr);
									}

									// END

									else if ($scope.voyagecount == "false") {

										logger.logError("Actual BC Amount should not decrease less than 10 Percentage")
										rowOpr.actualtcAmountOpr = ""
									} else {
										rowOpr.actualbcAmountOpr = parseFloat(bcAmtOpr).toFixed(2);
										$scope.calTaxAmountOpr(rowOpr);
									}
								}

							}

						}

						else {

							rowOpr.actualbcAmountOpr = parseFloat(bcAmtOpr).toFixed(2);
							$scope.calTaxAmountOpr(rowOpr);
						}

					}

				} else {

					rowOpr.actualbcAmountOpr = parseFloat(bcAmtOpr).toFixed(2);
					$scope.calTaxAmountOpr(rowOpr);
				}
			} else {
				rowOpr.actualbcAmountOpr = 0;
				rowOpr.actualtcAmountOpr = 0;
				$scope.calTaxAmountOpr(rowOpr);
				logger.logError("Please enter the Exchange Rate in Row" + (index + 1));
			}
			//$scope.calculateTotalAmountOpr($scope.disbursementAccount.operationtables);
			$scope.calculateTotalAgencyAmountOpr($scope.disbursementAccount.operationtables);

		} else {
			rowOpr.actualbcAmountOpr = 0;
			$scope.calTaxAmountOpr(rowOpr);
			logger.logError("Please enter the TC Amount in Row" + (index + 1));
		}
		/*}*/

	}


	// EC003 = THC
	// EC008 = Slot
	// EC009 = T/S THC
	// for less then 10% validation
	$scope.actualamountCalculationTCTableCondOpr = function(tcAmount, index, row) {

		if (row.expenseTypeOpr == "" || row.expenseTypeOpr == null || row.expenseTypeOpr == undefined) {
			row.actualbcAmountOpr = 0;
			row.actualtcAmountOpr = 0;
			logger.logerror("Please select Expense Type");

		}/*
             * else if(row.expenseTypeOpr == "EC003" || row.expenseTypeOpr
             * =="EC008" ){
             */

		if (row.bcAmountOpr == "" || row.bcAmountOpr == null || row.bcAmountOpr == undefined || row.bcAmountOpr == "0") {
			row.bcAmountOpr = 0;
		}

		if (!isNaN(tcAmount) && tcAmount != 0) {
			if (parseFloat(row.exchangeRateOpr) != 0 && row.exchangeRateOpr != "" && !isNaN(row.exchangeRateOpr)) {
				row.select = true;
				row.postponed = false;
				var bcAmt = Math.floor((parseFloat(tcAmount) / row.exchangeRateOpr) * 100) / 100;

				var PerAmt = (parseFloat(row.bcAmountOpr) * 10) / 100
				var totalPerAmt = parseFloat(row.bcAmountOpr) + PerAmt;
				var port = $scope.disbursementAccount.portCode;

				if ((row.expenseTypeOpr == "EC003" && port.includes("PSA")
					|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
					//                            || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
					/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
					|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
						|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
					//                            || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI")) || (row.expenseTypeOpr == "EC018" && port.includes("PSA")
				) || (row.expenseTypeOpr == "EC018" && port.includes("PSA")
					|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
					//                                    || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
					/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
					|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
						|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
						//                                    || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI"))){
					)) {
					var PerAmt = (parseFloat(row.bcAmountOpr))
					var totalPerAmtless = parseFloat(row.bcAmountOpr) - PerAmt;
				} else {
					var PerAmt = (parseFloat(row.bcAmountOpr) * 10) / 100
					var totalPerAmtless = parseFloat(row.bcAmountOpr) - PerAmt;
				}


				var bcAmt = parseFloat(tcAmount) / row.exchangeRateOpr;
				//           var port = $scope.disbursementAccount.portCode;

				// ADDED BY SUNDAR FOR INCREASE CHECK (10% VARIATION IN PROVISION)

				if ((row.expenseTypeOpr == "EC003" && !port.includes("IDJKT")) || row.expenseTypeOpr == "EC009"
					|| (row.expenseTypeOpr == "EC018" && !port.includes("IDJKT"))) {

					if (parseFloat(bcAmt.toFixed(2)) > row.bcAmountOpr) {

						logger.logError("Actual BC amount should not exceed the system BC amount..!!");
						row.actualtcAmountOpr = "";
						row.select = false;

					} else {

						row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
						$scope.calTaxAmountOpr(row);

					}

				} else {

					if (row.expenseTypeOpr == "EC003" || row.expenseTypeOpr == "EC018" || (row.expenseTypeOpr == "EC008") || row.expenseTypeOpr == "EC009" || row.expenseTypeOpr == "EC012" || row.expenseTypeOpr == "EC013" || row.expenseTypeOpr == "EC014" || row.expenseTypeOpr == "EC020" || row.expenseTypeOpr == "EC011" || row.expenseTypeOpr == "EC015" || row.expenseTypeOpr == "EC019") {

						if ($scope.vendor) {
							row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
							$scope.calTaxAmountOpr(row);
						}

						else if (row.expenseTypeOpr == "EC008" && (bcAmt < totalPerAmtless)) {
							row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
						}

						else if (row.expenseTypeOpr != "EC008") {

							if (port.includes("CNDCB") || port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNNSA") || port.includes("CNXMN") || port.includes("CNTAO")
								|| port.includes("KRPUS") || port.includes("KRKAN") || port.includes("PSA") || port.includes("CNSHK") || (port.includes("INCOK") && row.expenseTypeOpr == "EC009")

								|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
								//                                || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
								/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
								|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
									|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
								//                                || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI")
							) {

								row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);

							} else if ((row.expenseTypeOpr == "EC012" || row.expenseTypeOpr == "EC013") && (port.includes("CNDCB") || port.includes("CNNGB") ||
								port.includes("CNSHA") || port.includes("CNXMN") || port.includes("CNTAO") || port.includes("KRPUS") || port.includes("KRKAN") || port.includes("PSA") || port.includes("CNSHK"))

								|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
								//                                   || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
								/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
								|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
									|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
								//                                   || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI")
							) {

								row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
								//$scope.calTaxAmountOpr(row);


							} else if ((row.expenseTypeOpr == "EC012" || row.expenseTypeOpr == "EC013" || row.expenseTypeOpr == "EC015") && (port.includes("KRPUS") || port.includes("KRKAN")
								|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
								//                                    || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
								/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
								|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
									|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
								//                                    || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI")) ){
							)) {

								row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);

							}

							// ADDED BY SUNDAR TO REMOVE INCREASE & DECRESE LEVEL RESTRICTION (10% VARIATION IN PROVISION)

							else if (port.includes("IDJKT") && (row.expenseTypeOpr == "EC003" || row.expenseTypeOpr == "EC018")) {
								row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
							}

							// END                            

							else {

								if (port.includes("CNDCB") || port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNNSA") || port.includes("CNXMN") || port.includes("CNTAO")
									|| port.includes("KRPUS") || port.includes("PSA") || port.includes("CNSHK") || (port.includes("INCOK") && row.expenseTypeOpr == "EC009")


									|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
									//                       || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
									/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
									|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
										|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
									//                       || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI")
								) {

									//                                } else if((port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRMPT"))){ //ADDED BY GOKUL FOR PORT (TURKEY - decrease Restriction)
									//                                    
									//                                    row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
									//                                    $scope.calTaxAmountOpr(row);

								} else {
									if (bcAmt > totalPerAmt) {

										logger.logError("Actual BC Amount should not increase more than 10 Percentage")
										row.actualtcAmountOpr = ""
										row.select = false;

									} else if (bcAmt < totalPerAmtless) {

										// ADDED BY SUNDAR FOR REMOVE DECRESE LEVEL RESTRICTION (10 % Restriction _ Egypt) -- (GLOBAL LOGISTICS SERVICE - VIETNAM PORT TARIFF) -- (10% VARIATION TO BE APPLIED FOR NOATUM MARITIME) -- (IDJKT_PORT TARIFF) -- (PORT TARIFF UPDATE AT MUKALLA) -- (PORT TARIFF NEW Request - ESALG,ESAPM,ESCSP,ESTTI - TT2500016)

										if (port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI") || port.includes("EGEDI")
											|| port.includes("VNHPH") || port.includes("VNSGN") || port.includes("VNVUT") || port.includes("VNCMT") || port.includes("VNITC")
											|| port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC")
											|| port.includes("ESBST") || port.includes("ESTPN") || port.includes("ESALG") || port.includes("ESTTI") || port.includes("IDJKT") || port.includes("YEMKX")) {
											row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
											$scope.calTaxAmountOpr(row);
										}

										// END

										else if (row.expenseTypeOpr != "EC020") {
											logger.logError("Actual BC Amount should not decrease less than 10 Percentage")
											row.actualtcAmountOpr = ""
											row.select = false;
										} else {
											row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
											$scope.calTaxAmountOpr(row);
										}

									} else {


										if (row.expenseTypeOpr != "EC020") {

											row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
											$scope.calTaxAmountOpr(row);

										} else {

											if (parseFloat(bcAmt).toFixed(2) > parseFloat(row.bcAmountOpr)) {

												logger.logError("Actual BC Amount should not greater than BC amount")
												row.actualtcAmountOpr = ""
												row.select = false;


											} else {

												row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
												$scope.calTaxAmountOpr(row);

											}


										}
									}

								}
							}



						} else {

							if (row.expenseTypeOpr == "EC008" && (bcAmt < totalPerAmtless)) {
								row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
							}

							else if (port.includes("CNDCB") || port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNNSA") || port.includes("CNXMN") || port.includes("CNTAO")
								|| port.includes("KRPUS") || port.includes("KRKAN") || port.includes("PSA") || port.includes("CNSHK") || (port.includes("INCOK") && row.expenseTypeOpr == "EC009")

								|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
								//                             || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
								/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
								|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
									|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
								//                             || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI")
							) {

								row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);

							} else if ($scope.disbursementAccount.supplierCode != 'VSIM0006') {

								if (port.includes("CNDCB") || port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNNSA") || port.includes("CNXMN") || port.includes("CNTAO")
									|| port.includes("KRPUS") || port.includes("KRKAN") || port.includes("PSA") || port.includes("CNSHK") || (port.includes("INCOK") && row.expenseTypeOpr == "EC009")

									|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
									//                                  || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
									/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
									|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
										|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
									//                                  || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI")
								) {

									//                                } else if((port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRMPT"))){ //ADDED BY GOKUL FOR PORT (TURKEY - decrease Restriction)
									//                                    
									//                                    row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
									//                                    $scope.calTaxAmountOpr(row);   

								} else {
									if (bcAmt > totalPerAmt) {

										logger.logError("Actual BC Amount should not increase more than 10 Percentage")
										row.actualtcAmountOpr = "";
										row.select = false;

									} else if (bcAmt < totalPerAmtless) {

										// ADDED BY SUNDAR FOR REMOVE DECRESE LEVEL RESTRICTION (10 % Restriction _ Egypt) -- (GLOBAL LOGISTICS SERVICE - VIETNAM PORT TARIFF) -- (10% VARIATION TO BE APPLIED FOR NOATUM MARITIME) -- (IDJKT_PORT TARIFF) -- (PORT TARIFF UPDATE AT MUKALLA) -- (PORT TARIFF NEW Request - ESALG,ESAPM,ESCSP,ESTTI - TT2500016)

										if (port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI") || port.includes("EGEDI")
											|| port.includes("VNHPH") || port.includes("VNSGN") || port.includes("VNVUT") || port.includes("VNCMT") || port.includes("VNITC")
											|| port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC")
											|| port.includes("ESBST") || port.includes("ESTPN") || port.includes("ESALG") || port.includes("ESTTI") || port.includes("IDJKT") || port.includes("YEMKX")) {
											row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
											$scope.calTaxAmountOpr(row);
										}

										// END

										else {

											logger.logError("Actual BC Amount should not decrease less than 10 Percentage")
											row.actualtcAmountOpr = "";
											row.select = false;

										}

									} else {

										row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
										$scope.calTaxAmountOpr(row);
									}




								}

							} else {
								row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
								$scope.calTaxAmountOpr(row);
							}

						}

					} else {
						row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
						$scope.calTaxAmountOpr(row);
					}
				}
			} else {
				row.actualbcAmountOpr = 0;
				row.actualtcAmountOpr = 0;
				$scope.calTaxAmountOpr(row);
				logger.logError("Please enter the Exchange Rate in Row" + (index + 1));
			}
			//$scope.calculateTotalAmountOpr($scope.disbursementAccount.operationtables);
			$scope.calculateTotalAgencyAmountOpr($scope.disbursementAccount.operationtables);

		} else {
			row.actualbcAmountOpr = 0;
			$scope.calTaxAmountOpr(row);
			if (row.actualbcAmountOpr != 0) {
				logger.logError("Please enter the TC Amount in Row" + (index + 1));
			}

			$scope.calculateTotalAgencyAmountOpr($scope.disbursementAccount.operationtables);
		}
		/* } */

	}


	$scope.actualamountCalculationBCTableOpr = function(bcAmountOpr, index, rowOpr) {

		if (rowOpr.expenseTypeOpr == "EC003" || rowOpr.expenseTypeOpr == "EC018" || rowOpr.expenseTypeOpr == "EC008" || rowOpr.expenseTypeOpr == "EC009" || rowOpr.expenseTypeOpr == "EC012" || rowOpr.expenseTypeOpr == "EC013" || rowOpr.expenseTypeOpr == "EC014" || row.expenseTypeOpr == "EC020" || row.expenseTypeOpr == "EC011" || row.expenseTypeOpr == "EC015" || row.expenseTypeOpr == "EC019") {
			// if($scope.disbursementAccount.agent != 'VSIM0006' &&
			// rowOpr.expenseTypeOpr !="EC008"){


			if (rowOpr.actualbcAmountOpr != "" && !isNaN(rowOpr.actualbcAmountOpr)) {
				if (parseFloat(rowOpr.actualtcAmountOpr) != 0 && rowOpr.actualtcAmountOpr != "" && !isNaN(rowOpr.actualtcAmountOpr)) {
					rowOpr.exchangeRateOpr = (parseFloat(rowOpr.tcAmountOpr) / parseFloat(bcAmountOpr)).toFixed(2);
					$scope.calTaxAmountOpr(rowOpr);

					var port = $scope.disbursementAccount.portCode;

					if ($scope.vendor) {
						row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
						$scope.calTaxAmountOpr(row);
					}

					//                    else if((port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRMPT"))){ //ADDED BY GOKUL FOR PORT (TURKEY - decrease Restriction)
					//                        
					//                        row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
					//                        $scope.calTaxAmountOpr(row);
					//                    }    

					else if (port.includes("CNDCB") || port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNNSA") || port.includes("CNXMN") || port.includes("CNTAO")
						|| port.includes("KRPUS") || port.includes("KRKAN") || port.includes("PSA") || port.includes("CNSHK") || (port.includes("INCOK") && rowOpr.expenseTypeOpr == "EC009")
						|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
						//                    || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
						/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
						|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
							|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
						//                    || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI")
						|| (rowOpr.expenseTypeOpr == "EC008" && (bcAmountOpr < totalPerAmtOpr))
					) {
						var PerAmtOpr = (parseFloat(rowOpr.bcAmountOpr))
						var totalPerAmtOpr = parseFloat(rowOpr.bcAmountOpr) + PerAmtOpr;

					} else {
						var PerAmtOpr = (parseFloat(rowOpr.bcAmountOpr) * 10) / 100
						var totalPerAmtOpr = parseFloat(rowOpr.bcAmountOpr) + PerAmtOpr;
					}


					if (bcAmountOpr > totalPerAmtOpr) {
						if ($scope.voyagecount == "false") {

							logger.logError("Actual BC Amount should not increase more than 10 Percentage")
							rowOpr.actualbcAmountOpr = ""
						}
					} else if (bcAmountOpr < totalPerAmtOpr) {

						// ADDED BY SUNDAR FOR REMOVE DECRESE LEVEL RESTRICTION (10 % Restriction _ Egypt) -- (GLOBAL LOGISTICS SERVICE - VIETNAM PORT TARIFF) -- (10% VARIATION TO BE APPLIED FOR NOATUM MARITIME) -- (IDJKT_PORT TARIFF) -- (PORT TARIFF UPDATE AT MUKALLA) -- (PORT TARIFF NEW Request - ESALG,ESAPM,ESCSP,ESTTI - TT2500016)

						if (port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI") || port.includes("EGEDI")
							|| port.includes("VNHPH") || port.includes("VNSGN") || port.includes("VNVUT") || port.includes("VNCMT") || port.includes("VNITC")
							|| port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC")
							|| port.includes("ESBST") || port.includes("ESTPN") || port.includes("ESALG") || port.includes("ESTTI") || port.includes("IDJKT") || port.includes("YEMKX")) {

						}

						// END

						else if ($scope.voyagecount == "false") {

							if (rowOpr.expenseTypeOpr != "EC020") {
								logger.logError("Actual BC Amount should not decrease less than 10 Percentage")
								rowOpr.actualbcAmountOpr = ""
							}
						}
					} else {
						if (rowOpr.expenseTypeOpr == "EC020") {
							if ($scope.voyagecount == "false") {

								if (bcAmountOpr > parseFloat(rowOpr.bcAmountOpr))

									logger.logError("Actual BC Amount should not greater than BC amount")
								rowOpr.actualbcAmountOpr = ""
							}
						}


					}


				} else {
					rowOpr.actualbcAmountOpr = 0;
					rowOpr.exchangeRateOpr = 0;
					$scope.calTaxAmountOpr(rowOpr);
					logger.logError("Please enter the TC Amount in Row" + (index + 1));
				}

				//$scope.calculateTotalAmountOpr($scope.disbursementAccount.operationtables);
				$scope.calculateTotalAgencyAmountOpr($scope.disbursementAccount.operationtables);

			} else {
				rowOpr.actualtcAmountOpr = 0;
				$scope.calTaxAmountOpr(rowOpr);
				logger.logError("Please enter the BC Amount in Row" + (index + 1));
			}
		}

	}


	$scope.actualamountCalculationBCTableCondOpr = function(bcAmountOpr, index, row) {

		if (row.expenseTypeOpr == "EC003" || row.expenseTypeOpr == "EC018" || row.expenseTypeOpr == "EC008" || row.expenseTypeOpr == "EC009" || row.expenseTypeOpr == "EC012" || row.expenseTypeOpr == "EC013" || row.expenseTypeOpr == "EC020" || row.expenseTypeOpr == "EC014" || row.expenseTypeOpr == "EC011" || row.expenseTypeOpr == "EC015" || row.expenseTypeOpr == "EC019") {

			// if($scope.disbursementAccount.agent != 'VSIM0006' &&
			// row.expenseTypeOpr !="EC008"){


			if (bcAmountOpr != 0) {
				if (row.actualbcAmountOpr != "" && !isNaN(row.actualbcAmountOpr) && parseFloat(row.actualbcAmountOpr) != 0) {
					// if (parseFloat(row.actualtcAmountOpr) != 0 && row.actualtcAmountOpr != "" && !isNaN(row.actualtcAmountOpr)) {
					var bcAmt = row.actualbcAmountOpr;
					var tcAmt = Math.floor((parseFloat(bcAmountOpr) * row.exchangeRateOpr) * 100) / 100;
					row.actualtcAmountOpr = parseFloat(tcAmt).toFixed(2);
					//  row.exchangeRateOpr = (parseFloat(row.tcAmountOpr) / parseFloat(bcAmountOpr)).toFixed(2);
					$scope.calTaxAmountOpr(row);
					row.select = true;
					row.postponed = false;
					var port = $scope.disbursementAccount.portCode;

					// ADDED BY SUNDAR FOR INCREASE CHECK (10% VARIATION IN PROVISION)

					if ((row.expenseTypeOpr == "EC003" && !port.includes("IDJKT")) || row.expenseTypeOpr == "EC009"
						|| (row.expenseTypeOpr == "EC018" && !port.includes("IDJKT"))) {

						if (bcAmountOpr > row.bcAmountOpr) {

							logger.logError("Actual BC amount should not exceed the system BC amount..!!");
							row.actualbcAmountOpr = "";
							row.select = false;

						} else {

							row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
							$scope.calTaxAmountOpr(row);

						}

					} else {

						if ($scope.vendor) {
							row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
							$scope.calTaxAmountOpr(row);
						}

						//                        else if((port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRMPT"))){ //ADDED BY GOKUL FOR PORT (TURKEY - decrease Restriction)
						//                            
						//                            row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
						//                            $scope.calTaxAmountOpr(row);
						//                        }

						else if (port.includes("KRPUS") || port.includes("KRKAN") || port.includes("KRINC")) {
							row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
							//                          $scope.calTaxAmountOpr(row);

						}

						// ADDED BY SUNDAR TO REMOVE INCREASE & DECRESE LEVEL RESTRICTION (10% VARIATION IN PROVISION)

						else if (port.includes("IDJKT") && (row.expenseTypeOpr == "EC003" || row.expenseTypeOpr == "EC018")) {
							row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
						}

						// END

						else if (port.includes("CNDCB") || port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNNSA") || port.includes("CNXMN") || port.includes("CNTAO")
							|| port.includes("PSA") || port.includes("CNSHK") || (port.includes("INCOK") && row.expenseTypeOpr == "EC009")

							|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
							//               || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
							/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
							|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
								|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
							//               || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI")
							|| (row.expenseTypeOpr == "EC008" && (bcAmountOpr < totalPerAmtless))
						) {
							var PerAmt = (parseFloat(row.bcAmountOpr))
							var totalPerAmt = parseFloat(row.bcAmountOpr) + PerAmt;

							var PerAmt = (parseFloat(row.bcAmountOpr))
							var totalPerAmtless = parseFloat(row.bcAmountOpr) - PerAmt;

						} else {
							var PerAmt = (parseFloat(row.bcAmountOpr) * 10) / 100
							var totalPerAmt = parseFloat(row.bcAmountOpr) + PerAmt;

							var PerAmt = (parseFloat(row.bcAmountOpr) * 10) / 100
							var totalPerAmtless = parseFloat(row.bcAmountOpr) - PerAmt;
						}




						if (row.expenseTypeOpr == "EC008" && (bcAmountOpr < totalPerAmtless)) {

						}
						else if (bcAmountOpr > totalPerAmt) {
							if ($scope.voyagecount == "false") {

								logger.logError("Actual BC Amount should not increase more than 10 Percentage")
								row.actualbcAmountOpr = ""
							}
						} else if (bcAmountOpr < totalPerAmtless) {

							// ADDED BY SUNDAR FOR REMOVE DECRESE LEVEL RESTRICTION (10 % Restriction _ Egypt) -- (GLOBAL LOGISTICS SERVICE - VIETNAM PORT TARIFF) -- (10% VARIATION TO BE APPLIED FOR NOATUM MARITIME) -- (IDJKT_PORT TARIFF) -- (PORT TARIFF UPDATE AT MUKALLA) -- (PORT TARIFF NEW Request - ESALG,ESAPM,ESCSP,ESTTI - TT2500016)

							if (port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI") || port.includes("EGEDI")
								|| port.includes("VNHPH") || port.includes("VNSGN") || port.includes("VNVUT") || port.includes("VNCMT") || port.includes("VNITC")
								|| port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC")
								|| port.includes("ESBST") || port.includes("ESTPN") || port.includes("ESALG") || port.includes("ESTTI") || port.includes("IDJKT") || port.includes("YEMKX")) {

							}

							// END

							else if (row.expenseTypeOpr != "EC020") {
								logger.logError("Actual BC Amount should not decrease less than 10 Percentage")
								row.actualbcAmountOpr = ""
							}
						} else {
							if (row.expenseTypeOpr == "EC020") {
								if ($scope.voyagecount == "false") {

									if (bcAmountOpr > parseFloat(row.bcAmountOpr))

										logger.logError("Actual BC Amount should not greater than BC amount")
									row.actualbcAmountOpr = ""
								}
							}


						}

						/*} else {
							row.actualbcAmountOpr = 0;
							row.exchangeRateOpr = 0;
							$scope.calTaxAmountOpr(row);
							logger.logError("Please enter the TC Amount in Row" + (index + 1));
						}*/

						//$scope.calculateTotalAmountOpr($scope.disbursementAccount.operationtables);
						$scope.calculateTotalAgencyAmountOpr($scope.disbursementAccount.operationtables);

					}
				}
			} else {
				//  row.actualtcAmountOpr = 0;
				$scope.calTaxAmountOpr(row);
				logger.logError("Please enter the BC Amount in Row" + (index + 1));
			}
		}

	}

	//

	$scope.actualamountCalculationBCTable = function(bcAmount, index, row) {

		if (row.actualbcAmount != "" && !isNaN(row.actualbcAmount)) {
			//         if (parseFloat(row.actualtcAmount) != 0 && row.actualtcAmount != "" && !isNaN(row.actualtcAmount)) {
			console.log("test");
			var tcAmt = Math.floor((parseFloat(bcAmount) * row.exchangeRate) * 100) / 100;
			row.actualtcAmount = parseFloat(tcAmt).toFixed(2);
			//row.exchangeRate = (parseFloat(row.tcAmount) / parseFloat(bcAmount)).toFixed(2);
			$scope.calTaxAmount(row);

			var port = $scope.disbursementAccount.portCode;

			if (port.includes("CNDCB") || port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNNSA") || port.includes("CNXMN") || port.includes("CNTAO")
				|| port.includes("PSA") || port.includes("CNSHK")

				|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
				//                        || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
				/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
				|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
					|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
				//                        || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI")
			) {

				var PerAmt = (parseFloat(row.bcAmount))
				var totalPerAmt = parseFloat(row.bcAmount) + PerAmt;
			} else {
				var PerAmt = (parseFloat(row.bcAmount) * 10) / 100
				var totalPerAmt = parseFloat(row.bcAmount) + PerAmt;
			}

			if ($scope.vendor || ($scope.vendor && $scope.chargesDAList.includes(row.expense))) {
				if (($scope.disbursementAccount.supplierCode == 'VBLU0003' && (port.includes("OMSOH")))) {
						if (bcAmount > totalPerAmt) {
							if ($scope.voyagecount == "false") {

								logger.logError("Actual BC Amount should not increase more than 10 Percentage")
								row.actualbcAmount = ""
							} else {
								row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
								$scope.calTaxAmount(row);
							}
						} else {

							row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
							$scope.calTaxAmount(row);
						}
					} else {
						row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
						$scope.calTaxAmount(row);
					}
			}

			else if (port.includes("KRPUS") || port.includes("KRKAN") || port.includes("KRINC")) {
				row.actualbcAmount = parseFloat(bcAmount).toFixed(2);
				$scope.calTaxAmount(row);
			}


			else if ((row.expense == "GARBAGE" && (port.includes("SAJUB") || port.includes("SADMM") || port.includes("SARGT") || port.includes("SAJED") || port.includes("SASCT") || port.includes("NCT")
				|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
				//                        || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
				/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
				|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
					|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
				//                        || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI")) )
			))
				|| (port.includes("JEA")
					|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
					//                                || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
					/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
					|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
						|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
					//                                || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI") && row.expense == "TUG USAGE CHRGS") || (port.includes("CNSHK")
					&& row.expense == "TUG USAGE CHRGS") || (port.includes("CNSHK")
						|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
						//                                || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
						/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
						|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
							|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
						//                                || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI") && row.expense == "HKG 2 ND PILOTAGE PACKAGE")
						&& row.expense == "HKG 2 ND PILOTAGE PACKAGE")
				|| (port.includes("INHZA")
					|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
					//                                || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
					/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
					|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
						|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
					//                                || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI") && row.expense == "GANGWAY CHARGES")
					&& row.expense == "GANGWAY CHARGES")
				|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
				//                                || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
				/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
				|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
					|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
				//                                || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI")){
			) {

				row.actualbcAmount = parseFloat(bcAmount).toFixed(2);
				$scope.calTaxAmount(row);
			}


			// ADDED BY SUGAND - 10 % Restriction - SMI _ NDEC-2303
			else if (port.includes("GTI") && $scope.disbursementAccount.voyageNo == "NDEC-2303" && (row.expense == "HATCH COVER MOVES VIA QUAY" || row.expense == "GEAR BOX CHARGES 20")
			) {
				row.actualbcAmount = parseFloat(bcAmount).toFixed(2);
				$scope.calTaxAmount(row);
			}

			// END
			else {
			/*	if((port.includes("PTLIS") || port.includes("PTLEI")) && parseFloat(bcAmount) > parseFloat(row.bcAmount.toFixed(2))){  //// ADDED BY MOHAMED RIYAS 10 % Variation -_ Marine Charge_ PTLIS,PTLEI
					if ($scope.voyagecount == "false") {
						logger.logError("Actual BC amount should not exceed the system BC amount..!!");
						row.actualtcAmount = "";
					}	
				} else*/ 
				if (bcAmount > totalPerAmt) {
					if ($scope.voyagecount == "false") {

						logger.logError("Actual BC Amount should not increase more than 10 Percentage")
						row.actualbcAmount = ""
					}
				}
			}

			// $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
			/*} else {
				row.actualbcAmount = 0;
				row.exchangeRate = 0;
				$scope.calTaxAmount(row);
				// $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
				logger.logError("Please enter the TC Amount in Row" + (index + 1));
			}*/

			// if(!isNaN($scope.disbursementAccount.totalActualBCAmount))
			// {
			// var beforeAmount=
			// parseFloat($scope.disbursementAccount.totalActualBCAmount).toFixed(2);
			//                     
			// var totalAmt = parseFloat(beforeAmount) + parseFloat(bcAmount) ;
			//                     
			// $scope.disbursementAccount.totalActualBCAmount = totalAmt;
			// }
			// else{
			//                     
			// $scope.disbursementAccount.totalActualBCAmount =
			// row.actualbcAmount;
			// }

			$scope.calculateTotalAmount($scope.disbursementAccount.credittables);
			//ADDED BY SUGAND - DA RELATED CHANGES
			$scope.calculateTotalAgencyAmount($scope.disbursementAccount.credittables);
			// END
			$scope.calculategst();

		} else {
			//row.actualtcAmount = 0;
			$scope.calTaxAmount(row);
			// $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
			//logger.logError("Please enter the BC Amount in Row" + (index + 1));
		}
	}

	// for less then 10% condition
	$scope.actualamountCalculationBCTableCond = function(bcAmount, index, row) {
		if (bcAmount != 0) {
			if (row.actualbcAmount != "" && !isNaN(row.actualbcAmount) && parseFloat(row.actualbcAmount) != 0) {
				//             if (parseFloat(row.actualtcAmount) != 0 && row.actualtcAmount != "" && !isNaN(row.actualtcAmount)) {
				console.log("test");
				var tcAmt = Math.floor((parseFloat(bcAmount) * row.exchangeRate) * 100) / 100;
				row.actualtcAmount = parseFloat(tcAmt).toFixed(2);
				// row.exchangeRate = (parseFloat(row.tcAmount) / parseFloat(bcAmount)).toFixed(2);
				$scope.calTaxAmount(row);
				row.select = true;
				row.postponed = false;
				var port = $scope.disbursementAccount.portCode;



				// ADDED BY SUGAND
				if (row.serviceTaxFlag != undefined) {
					if ($scope.disbursementAccount.indiaPort) {
						if (row.select && row.serviceTaxFlag) {
							row.chkIndTax = 'Y';
						} else {
							row.chkIndTax = 'N';
						}
						$scope.chkIndTax(row);
					} /*else if($scope.disbursementAccount.uaeport){
                            if(row.select && row.serviceTaxFlag){
                                row.chkIndTax = 'Y';
                            }else{
                                row.chkIndTax = 'N';
                            } 
                            $scope.chkIndTax(row);
                                                }*/

				}
				else if ($scope.disbursementAccount.indiaPort) {
					if (row.select) {
						row.chkIndTax = 'Y';
					} else {
						row.chkIndTax = 'N';
					}
					$scope.chkIndTax(row);
				} /*else if($scope.disbursementAccount.uaeport){
                        if(row.select){
                            row.chkIndTax = 'Y';
                        }else{
                            row.chkIndTax = 'N';
                        }
                        $scope.chkIndTax(row);
                    }*/
				else {
					$scope.calTaxAmount(row);
				}
				//END

				if (port.includes("CNDCB") || port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNNSA") || port.includes("CNXMN") || port.includes("CNTAO")
					|| port.includes("PSA") || port.includes("CNSHK")

					|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
					//                   || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
					/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
					|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
						|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
					//                   || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI")   
				) {

					var PerAmt = (parseFloat(row.bcAmount))
					var totalPerAmt = parseFloat(row.bcAmount) + PerAmt;

					var PerAmt = (parseFloat(row.bcAmount))
					var totalPerAmtless = parseFloat(row.bcAmount) - PerAmt;
				} else {
					var PerAmt = (parseFloat(row.bcAmount) * 10) / 100
					var totalPerAmt = parseFloat(row.bcAmount) + PerAmt;

					var PerAmt = (parseFloat(row.bcAmount) * 10) / 100
					var totalPerAmtless = parseFloat(row.bcAmount) - PerAmt;
				}

				if ($scope.vendor || ($scope.vendor && $scope.chargesDAList.includes(row.expense))) {
					if (($scope.disbursementAccount.supplierCode == 'VBLU0003' && (port.includes("OMSOH")))) {
						if (bcAmount > totalPerAmt) {
							if ($scope.voyagecount == "false") {

								logger.logError("Actual BC Amount should not increase more than 10 Percentage")
								row.actualbcAmount = ""
							} else {
								row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
								$scope.calTaxAmount(row);
							}
						} else {

							row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
							$scope.calTaxAmount(row);
						}
					} else {
						row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
						$scope.calTaxAmount(row);
					}
				}

				else if (port.includes("KRPUS") || port.includes("KRKAN") || port.includes("KRINC")) {
					row.actualbcAmount = parseFloat(bcAmount).toFixed(2);
					$scope.calTaxAmount(row);
				}


				else if ((row.expense == "GARBAGE" && (port.includes("SAJUB") || port.includes("SADMM") || port.includes("SARGT") || port.includes("SAJED") || port.includes("SASCT") || port.includes("NCT")
					|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
					//                            || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
					/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
					|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
						|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
					//                            || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI")))
				))
					|| (port.includes("JEA")
						|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
						//                                    || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
						/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
						|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
							|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
						//                                    || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI") && row.expense == "TUG USAGE CHRGS") || (port.includes("CNSHK")
						&& row.expense == "TUG USAGE CHRGS") || (port.includes("CNSHK")
							|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
							//                                    || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
							/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
							|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
								|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
							//                                    || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI") && row.expense == "HKG 2 ND PILOTAGE PACKAGE")
							&& row.expense == "HKG 2 ND PILOTAGE PACKAGE")
					|| (port.includes("INHZA") && row.expense == "GANGWAY CHARGES")
					|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
					//                            || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
					/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
					|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
						|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
					//                            || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI")){
				) {

					row.actualbcAmount = parseFloat(bcAmount).toFixed(2);
					$scope.calTaxAmount(row);
				} else if (row.expense == "Terminal Stevedore" && (port.includes("CNDCB")
					|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
					//                            || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
					/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
					|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
						|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
					//                            || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI"))){
				)) {

					row.actualbcAmount = parseFloat(bcAmount).toFixed(2);
					$scope.calTaxAmount(row);


				}
				// ADDED BY SUGAND - 10 % Restriction - SMI _ NDEC-2303
				else if (port.includes("GTI") && $scope.disbursementAccount.voyageNo == "NDEC-2303" && (row.expense == "HATCH COVER MOVES VIA QUAY" || row.expense == "GEAR BOX CHARGES 20")
				) {
					row.actualbcAmount = parseFloat(bcAmount).toFixed(2);
					$scope.calTaxAmount(row);
				}

				// END

				else {
					
					/*if ((port.includes("PTLIS") || port.includes("PTLEI")) && parseFloat(bcAmount) > parseFloat(row.bcAmount.toFixed(2))) {  //// ADDED BY MOHAMED RIYAS 10 % Variation -_ Marine Charge_ PTLIS,PTLEI
						if ($scope.voyagecount == "false") {
							logger.logError("Actual BC amount should not exceed the system BC amount..!!");
							row.actualtcAmount = "";
						}
					} else */
					if (bcAmount > totalPerAmt) {
						if ($scope.voyagecount == "false") {

							logger.logError("Actual BC Amount should not increase more than 10 Percentage")
							row.actualbcAmount = ""
						}
					} else if (bcAmount < totalPerAmtless) {


						if ((port.includes("ADANI")
							|| port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRSOC") || port.includes("TRMPT") || port.includes("TRGEM") || port.includes("TRIZT")
							//                                || port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")
							/*|| ($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))*/
							|| (($scope.disbursementAccount.supplierCode != 'VNOA0001' && (port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC") || port.includes("ESBST") || port.includes("ESTPN")))
								|| ($scope.disbursementAccount.supplierCode == 'VNOA0001' && (port.includes("ESALG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESTTI"))))
							//                                || port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI") && (row.expense == "HATCH COVER CHARGES" || row.expense == "GEAR BOX CHARGES"))){
							&& (row.expense == "HATCH COVER CHARGES" || row.expense == "GEAR BOX CHARGES"))) {



						} else if ((port.includes("UQR") || port.includes("IQBGT") || port.includes("ICT") || port.includes("IQUQC") || port.includes("IQSS")
							|| port.includes("IQIST") || port.includes("IQSJ") || port.includes("IQSK")
							&& (row.expense == "CUSTOMS SUPERVISION"))) {



						}

						// ADDED BY SUGAND FOR SOBBO PORT (SOBBO - Tariff update / Restriction)

						else if (port.includes("SOBBO") && (row.expense == "WATCHMEN SERVICE CHARGES" || row.expense == "GARBAGE" || row.expense == "LASHING/UNLASHING" || row.expense == "Lashing/Unlashing On deck" || row.expense == "Lashing/Unlashing Under deck")) {


						}

						// END

						// ADDED BY SUNDAR FOR REMOVE DECRESE LEVEL RESTRICTION (10 % Restriction _ Egypt) -- (GLOBAL LOGISTICS SERVICE - VIETNAM PORT TARIFF) -- (10% VARIATION TO BE APPLIED FOR NOATUM MARITIME) -- (IDJKT_PORT TARIFF) -- (PORT TARIFF UPDATE AT MUKALLA) -- (PORT TARIFF NEW Request - ESALG,ESAPM,ESCSP,ESTTI - TT2500016)

						else if (port.includes("EGDAM") || port.includes("EGALY") || port.includes("EGEDK") || port.includes("EGPSD") || port.includes("EGPSE") || port.includes("EGALI") || port.includes("EGEDI")
							|| port.includes("VNHPH") || port.includes("VNSGN") || port.includes("VNVUT") || port.includes("VNCMT") || port.includes("VNITC")
							|| port.includes("ESSAG") || port.includes("ESAPM") || port.includes("ESCSP") || port.includes("ESBCN") || port.includes("ESVLC")
							|| port.includes("ESBST") || port.includes("ESTPN") || port.includes("ESALG") || port.includes("ESTTI") || port.includes("IDJKT") || port.includes("YEMKX")) {

						}
						// ADDED BY MOHAMED FOR REMOVE DECRESE LEVEL RESTRICTION (10% VARIATION - LIBYA) -- (AL BAHRAIN SHIPPING AGENCY - LIBYA)
						else if ($scope.disbursementAccount.supplierCode == 'VALB0007') {
									
						}

						// END
						
						// ADDED BY MOHAMED RIYAS 10 % Variation -_ Marine Charge_ PTLIS,PTLEI
						else if(port.includes("PTLIS") || port.includes("PTLEI")){
							
						}
						// END
						
						//ADDED BY GOKUL FOR PORT (TURKEY - decrease Restriction)

						//                            else if((port.includes("TRKMX") || port.includes("TRDIL") || port.includes("TRALI") || port.includes("TRMPT"))){
						//                                
						//                                row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
						//                                $scope.calTaxAmount(row);
						//                                
						//                            }

						//END

						else {

							/* if ($scope.voyagecount == "false"){ */
							logger.logError("Actual BC Amount should not decrease less than 10 Percentage")
							row.actualbcAmount = ""
							/* } */
						}


					}
				}


				// $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
				/*} else {
					row.actualbcAmount = 0;
					row.exchangeRate = 0;
					$scope.calTaxAmount(row);
					// $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
					logger.logError("Please enter the TC Amount in Row" + (index + 1));
				}*/

				// if(!isNaN($scope.disbursementAccount.totalActualBCAmount))
				// {
				// var beforeAmount=
				// parseFloat($scope.disbursementAccount.totalActualBCAmount).toFixed(2);
				//                     
				// var totalAmt = parseFloat(beforeAmount) +
				// parseFloat(bcAmount) ;
				//                     
				// $scope.disbursementAccount.totalActualBCAmount = totalAmt;
				// }
				// else{
				//                     
				// $scope.disbursementAccount.totalActualBCAmount =
				// row.actualbcAmount;
				// }

				$scope.calculateTotalAmount($scope.disbursementAccount.credittables);
				//ADDED BY SUGAND - DA RELATED CHANGES
				$scope.calculateTotalAgencyAmount($scope.disbursementAccount.credittables);
				// END
				$scope.calculategst();

			}
		} else {
			// row.actualtcAmount = 0;
			$scope.calTaxAmount(row);
			// $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
			//logger.logError("Please enter the BC Amount in Row" + (index + 1));
		}
	}




	$scope.calTaxAmountOpr = function(rowOpr) {

		if ($scope.isGST == true) {
			if (rowOpr.isInterStateOpr == true) {
				$scope.calInterStateGSTAmountOpr(rowOpr);
			} else {
				$scope.calIntraStateGSTAmountOpr(rowOpr);
			}
		} else {
			$scope.calServiceTaxAmountOpr(rowOpr);
		}
	}

	$scope.calInterStateGSTAmountOpr = function(rowOpr) {

		// alert($scope.disbursementAccount.indiaPort);alert(row.chkIndTax);
		if (rowOpr.expenseOpr != "ED039" && rowOpr.chkIndTaxOpr == 'Y') {
			if ($scope.disbursementAccount.indiaPort) {
				if (rowOpr.actualtcAmountOpr != '' && rowOpr.actualtcAmountOpr != 0) {
					rowOpr.iGSTOpr = ((rowOpr.actualtcAmountOpr * $scope.iGSTPerc) / 100).toFixed(2);
				} else {
					rowOpr.iGSTOpr = 0;
				}
			} else {
				rowOpr.iGSTOpr = 0;
			}
		} else {
			rowOpr.iGSTOpr = 0;
		}
		var tcTaxValOpr = (parseFloat(rowOpr.iGSTOpr)).toFixed(2);
		rowOpr.tcTaxOpr = tcTaxValOpr;
		if ($scope.disbursementAccount.exchangeRate > 0) {
			rowOpr.bcTaxOpr = (tcTaxValOpr / $scope.disbursementAccount.exchangeRate).toFixed(2);
		} else {
			rowOpr.bcTaxOpr = 0;
		}
	}

	$scope.calIntraStateGSTAmountOpr = function(rowOpr) {

		// alert($scope.disbursementAccount.indiaPort);alert(row.chkIndTax);
		if (rowOpr.expenseOpr != "ED039" && rowOpr.chkIndTaxOpr == 'Y') {
			if ($scope.disbursementAccount.indiaPort) {
				if (rowOpr.actualtcAmountOpr != '' && rowOpr.actualtcAmountOpr != 0) {
					rowOpr.sGSTOpr = ((rowOpr.actualtcAmountOpr * $scope.sGSTPerc) / 100).toFixed(2);
					rowOpr.cGSTOpr = ((rowOpr.actualtcAmountOpr * $scope.cGSTPerc) / 100).toFixed(2);
				} else {
					rowOpr.sGSTOpr = 0;
					rowOpr.cGSTOpr = 0;
				}
			} else {
				rowOpr.sGSTOpr = 0;
				rowOpr.cGSTOpr = 0;
			}
		} else {
			rowOpr.sGSTOpr = 0;
			rowOpr.cGSTOpr = 0;
		}
		var tcTaxValOpr = (parseFloat(rowOpr.sGSTOpr) + parseFloat(rowOpr.cGSTOpr)).toFixed(2);
		rowOpr.tcTaxOpr = tcTaxValOpr;
		if ($scope.disbursementAccount.exchangeRate > 0) {
			rowOpr.bcTaxOpr = (tcTaxValOpr / $scope.disbursementAccount.exchangeRate).toFixed(2);
		} else {
			rowOpr.bcTaxOpr = 0;
		}
	}

	$scope.calServiceTaxAmountOpr = function(rowOpr) {
		if (rowOpr.expenseOpr != "ED039" && rowOpr.chkIndTaxOpr == 'Y') {
			if ($scope.disbursementAccount.indiaPort) {
				if (rowOpr.actualtcAmountOpr != '' && rowOpr.actualtcAmountOpr != 0) {
					rowOpr.serviceTaxOpr = ((rowOpr.actualtcAmountOpr * $scope.serviceTaxPercOpr) / 100).toFixed(2);
					rowOpr.swachhBharatTaxOpr = ((rowOpr.actualtcAmountOpr * $scope.swachhBharatTaxPercOpr) / 100).toFixed(2);
					rowOpr.krishiKalyanTaxOpr = ((rowOpr.actualtcAmountOpr * $scope.krishiKalyanTaxPercOpr) / 100).toFixed(2);
				} else {
					rowOpr.serviceTaxOpr = 0;
					rowOpr.swachhBharatTaxOpr = 0;
					rowOpr.krishiKalyanTaxOpr = 0;
				}
			} else {

				rowOpr.serviceTaxOpr = 0;
				rowOpr.swachhBharatTaxOpr = 0;
				rowOpr.krishiKalyanTaxOpr = 0;
			}
		} else {
			rowOpr.serviceTaxOpr = 0;
			rowOpr.swachhBharatTaxOpr = 0;
			rowOpr.krishiKalyanTaxOpr = 0;
		}
		var tcTaxValOpr = (parseFloat(rowOpr.serviceTaxOpr) + parseFloat(rowOpr.swachhBharatTaxOpr) + parseFloat(rowOpr.krishiKalyanTaxOpr)).toFixed(2);
		rowOpr.tcTaxOpr = tcTaxValOpr;
		if (rowOpr.exchangeRateOpr > 0) {
			rowOpr.bcTaxOpr = (tcTaxValOpr / rowOpr.exchangeRateOpr).toFixed(2);
		} else {
			rowOpr.bcTaxOpr = 0;
		}
	}


	/*
	  * $scope.uploadfile = function() {  console.log("testing")
	  * 
	  * if ($scope.files.length > 0) {
	  * 
	  * angular.forEach($scope.files, function(files, index) { $.ajax({ type :
	  * "POST", url : "app/disbursementaccounting/saveuploadfile", data :
	  * frmData, contentType : false, processData : false, success :
	  * function(result) { } }); });
	  *  } logger.logSuccess("Updated Succesfully!");
	  * $location.path('/transaction/accountpayables/disbursementaccountingt/list');
	  * else { logger.logError("Can't Update"); }
	  * 
	  *  }
	  */


	$scope.updateuploadfile = function() {
		console.log("updateuploadfile");


		if ($scope.isEdit == "true") {

			if ($scope.files.length > 0) {

				angular.forEach($scope.files, function(files, index) {
					var frmData = new FormData();
					frmData.append("file", files);
					frmData.append("disbursementId", $stateParams.disbursementAcctCode);
					$.ajax({
						type: "POST",
						url: "app/disbursementaccounting/saveuploadfile",
						data: frmData,
						contentType: false,
						processData: false,
						success: function(result) {
						}
					});
				});

			}
			logger.logSuccess("Upload file Updated Succesfully!");
			$location.path('/transaction/accountpayables/disbursementaccountingt/list');
		}

	};


	$scope.changedExrate = function(exchangeRate) {

		var exchangeRate = parseFloat($scope.disbursementAccount.exchangeRate)

		for (var i = 0; i < $scope.disbursementAccount.credittables.length; i++) {

			if ($scope.disbursementAccount.credittables[i].actualtcAmount > 0) {

			} else {
				$scope.disbursementAccount.credittables[i].exchangeRate = exchangeRate;
			}

		}

		for (var j = 0; j < $scope.disbursementAccount.operationtables.length; j++) {

			if ($scope.disbursementAccount.operationtables[j].actualtcAmountOpr > 0) {

			} else {
				$scope.disbursementAccount.operationtables[j].exchangeRateOpr = exchangeRate;
			}
		}

	}

});

app.controller('tableCtrl', function($scope, $http, $filter, logger, $rootScope, $timeout, $stateParams) {



	// debit note number print ...........
	$scope.printdebitNote = function(debitNoteNumber) {
		var url = 'app/debitnote/print?debitNoteNo=' + debitNoteNumber;
		var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
		wnd.print();
	}



	$scope.$watch('disbursementAccount.currencyCode', function(newValue, oldValue) {
		console.log("supplier watch");

		if (newValue != '') {
			if ($scope.disbursementAccount.operationtables.length > 0) {
				$scope.disbursementAccount.operationtables[0].currencyOpr = newValue;
				$scope.disbursementAccount.operationtables[0].exchangeRateOpr = $scope.disbursementAccount.exchangeRate;
			}


		}
	});

	$scope.chkIndTaxOpr = function(rowOpr) {
		// alert("hii");
		if (rowOpr.chkIndTaxOpr == 'N') {
			rowOpr.serviceTaxOpr = 0;
			rowOpr.swachhBharatTaxOpr = 0;
			rowOpr.krishiKalyanTaxOpr = 0;
			rowOpr.bcTaxOpr = 0;
			rowOpr.tcTaxOpr = 0;
			rowOpr.isInterStateOpr = false;
			rowOpr.iGSTOpr = 0;
			rowOpr.sGSTOpr = 0;
			rowOpr.cGSTOpr = 0;
		} else {
			$scope.calTaxAmountOpr(rowOpr);
		}
		$scope.calculateAmtBCtoTCAllOpr();
	}

	$scope.calTaxAmountOpr = function(rowOpr) {

		if ($scope.isGST == true) {
			if (rowOpr.isInterStateOpr == true) {
				$scope.calInterStateGSTAmountOpr(rowOpr);
			} else {
				$scope.calIntraStateGSTAmountOpr(rowOpr);
			}
		} else {
			$scope.calServiceTaxAmountOpr(rowOpr);
		}
	}

	$scope.calculateAmtBCtoTCAllOpr = function() {

		angular.forEach($scope.disbursementAccount.operationtables, function(rowOpr, index) {
			if (rowOpr.bcAmountOpr != "") {
				if ($scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "" && !isNaN($scope.disbursementAccount.exchangeRate)) {
					console.log("test");
					if (rowOpr.isDiabled) {
						rowOpr.tcAmountOpr = (rowOpr.exchangeRateOpr * parseFloat(rowOpr.bcAmountOpr)).toFixed(2);
						$scope.calTaxAmountOpr(rowOpr);
					}
					// row.tcAmount =
					// (row.exchangeRate*parseFloat(row.bcAmount)).toFixed(2);
					// $scope.calTaxAmount(row);
					//$scope.calculateTotalAmountOpr($scope.disbursementAccount.operationtables);
					$scope.calculateTotalAgencyAmountOpr($scope.disbursementAccount.operationtables);
				} else {
					// row.bcAmount =0;
					rowOpr.tcAmountOpr = 0;
					$scope.calTaxAmountOpr(rowOpr);
					//$scope.calculateTotalAmountOpr($scope.disbursementAccount.operationtables);
					$scope.calculateTotalAgencyAmountOpr($scope.disbursementAccount.operationtables);
				}

			} else {
				rowOpr.tcAmountOpr = 0;
				rowOpr.bcAmountOpr = 0;
				$scope.calTaxAmountOpr(rowOpr);
				//$scope.calculateTotalAmountOpr($scope.disbursementAccount.operationtables);
				$scope.calculateTotalAgencyAmountOpr($scope.disbursementAccount.operationtables);
			}
		});
		//$scope.calculateTotalAmountOpr($scope.disbursementAccount.operationtables);
		$scope.calculateTotalAgencyAmountOpr($scope.disbursementAccount.operationtables);
	}

	$scope.calInterStateGSTAmountOpr = function(rowOpr) {

		// alert($scope.disbursementAccount.indiaPort);alert(row.chkIndTax);
		if (rowOpr.expenseOpr != "ED039" && rowOpr.chkIndTaxOpr == 'Y') {
			if ($scope.disbursementAccount.indiaPort) {
				if (rowOpr.actualtcAmountOpr != '' && rowOpr.actualtcAmountOpr != 0) {
					rowOpr.iGSTOpr = ((rowOpr.actualtcAmountOpr * $scope.iGSTPerc) / 100).toFixed(2);
				} else {
					rowOpr.iGSTOpr = 0;
				}
			} else {
				rowOpr.iGSTOpr = 0;
			}
		} else {
			rowOpr.iGSTOpr = 0;
		}
		var tcTaxValOpr = (parseFloat(rowOpr.iGSTOpr)).toFixed(2);
		rowOpr.tcTaxOpr = tcTaxValOpr;
		if ($scope.disbursementAccount.exchangeRate > 0) {
			rowOpr.bcTaxOpr = (tcTaxValOpr / $scope.disbursementAccount.exchangeRate).toFixed(2);
		} else {
			rowOpr.bcTaxOpr = 0;
		}
	}

	$scope.calIntraStateGSTAmountOpr = function(rowOpr) {

		// alert($scope.disbursementAccount.indiaPort);alert(row.chkIndTax);
		if (rowOpr.expenseOpr != "ED039" && rowOpr.chkIndTaxOpr == 'Y') {
			if ($scope.disbursementAccount.indiaPort) {
				if (rowOpr.actualtcAmountOpr != '' && rowOpr.actualtcAmountOpr != 0) {
					rowOpr.sGSTOpr = ((rowOpr.actualtcAmountOpr * $scope.sGSTPerc) / 100).toFixed(2);
					rowOpr.cGSTOpr = ((rowOpr.actualtcAmountOpr * $scope.cGSTPerc) / 100).toFixed(2);
				} else {
					rowOpr.sGSTOpr = 0;
					rowOpr.cGSTOpr = 0;
				}
			} else {
				rowOpr.sGSTOpr = 0;
				rowOpr.cGSTOpr = 0;
			}
		} else {
			rowOpr.sGSTOpr = 0;
			rowOpr.cGSTOpr = 0;
		}
		var tcTaxValOpr = (parseFloat(rowOpr.sGSTOpr) + parseFloat(rowOpr.cGSTOpr)).toFixed(2);
		rowOpr.tcTaxOpr = tcTaxValOpr;
		if ($scope.disbursementAccount.exchangeRate > 0) {
			rowOpr.bcTaxOpr = (tcTaxValOpr / $scope.disbursementAccount.exchangeRate).toFixed(2);
		} else {
			rowOpr.bcTaxOpr = 0;
		}
	}

	$scope.calServiceTaxAmountOpr = function(rowOpr) {
		if (rowOpr.expenseOpr != "ED039" && rowOpr.chkIndTaxOpr == 'Y') {
			if ($scope.disbursementAccount.indiaPort) {
				if (rowOpr.actualtcAmountOpr != '' && rowOpr.actualtcAmountOpr != 0) {
					rowOpr.serviceTaxOpr = ((rowOpr.actualtcAmountOpr * $scope.serviceTaxPercOpr) / 100).toFixed(2);
					rowOpr.swachhBharatTaxOpr = ((rowOpr.actualtcAmountOpr * $scope.swachhBharatTaxPercOpr) / 100).toFixed(2);
					rowOpr.krishiKalyanTaxOpr = ((rowOpr.actualtcAmountOpr * $scope.krishiKalyanTaxPercOpr) / 100).toFixed(2);
				} else {
					rowOpr.serviceTaxOpr = 0;
					rowOpr.swachhBharatTaxOpr = 0;
					rowOpr.krishiKalyanTaxOpr = 0;
				}
			} else {

				rowOpr.serviceTaxOpr = 0;
				rowOpr.swachhBharatTaxOpr = 0;
				rowOpr.krishiKalyanTaxOpr = 0;
			}
		} else {
			rowOpr.serviceTaxOpr = 0;
			rowOpr.swachhBharatTaxOpr = 0;
			rowOpr.krishiKalyanTaxOpr = 0;
		}
		var tcTaxValOpr = (parseFloat(rowOpr.serviceTaxOpr) + parseFloat(rowOpr.swachhBharatTaxOpr) + parseFloat(rowOpr.krishiKalyanTaxOpr)).toFixed(2);
		rowOpr.tcTaxOpr = tcTaxValOpr;
		if (rowOpr.exchangeRateOpr > 0) {
			rowOpr.bcTaxOpr = (tcTaxValOpr / rowOpr.exchangeRateOpr).toFixed(2);
		} else {
			rowOpr.bcTaxOpr = 0;
		}
	}


	$rootScope.aaa = true;

	$scope.$watchCollection('[disbursementAccount.operationtables[trIndex].expenseTypeOpr,disbursementAccount.voyageNo,disbursementAccount.portCode,disbursementAccount.supplierCode,disbursementAccount.companyCode,disbursementAccount.slotAccCode]', function(newVal, oldVal) {

		//console.log("Expense Operator");
		//console.log($scope.disbursementAccount.operationtables[$scope.$index]);
		//console.log($scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr);
		if ($scope.disbursementAccount.operationtables.length > 0) {
			if ($scope.disbursementAccount.operationtables[$scope.$index] != undefined) {
				$http.post('app/disbursementaccounting/getdisbursementExpList', $scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr).success(function(datas) {
					console.log("expense list");
					console.log(datas);
					$scope.expenseListOpr = datas.portExpList;
					console.log($scope.disbursementAccount.companyCode);

					if ($stateParams.port != undefined && $stateParams.port != null) {
						$scope.disbursementAccount.portCode = $stateParams.port;
					}

					$http.get('app/disbursementaccounting/getOprExpenses?expenseTypeOpr=' + $scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr + '&voyageNo=' + $scope.disbursementAccount.voyageNo + '&portCode=' + $scope.disbursementAccount.portCode + '&supplierCode=' + $scope.disbursementAccount.supplierCode + '&companyCode=' + $scope.disbursementAccount.companyCode + '&slotAccCode=' + $scope.disbursementAccount.slotAccCode).success(function(resultBean) {

						if ($scope.isEdit == "false") {

							if ($scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC001') {

								$scope.isExpSelOpr = false;
								$scope.isExpTextOpr = true

							} else {

								$scope.isExpSelOpr = true;
								$scope.isExpTextOpr = false
							}

						}

						console.log(resultBean);
						if (resultBean.success == true) {

							if ($stateParams.operation != 'view') {

								if ($scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC010') {
									$scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = 0;
									$scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = 0;
								}

								if ($scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC003' || $scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC018' && resultBean.disbursementAccountingDetailBean != null) {
									$scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.bcAmountOpr;
									$scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = resultBean.disbursementAccountingDetailBean.tcAmountOpr;
									if ($scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {
										var tcAmt = 0;
										if (parseFloat($scope.disbursementAccount.exchangeRate).toFixed(2) == 1.00) {
											if ($scope.disbursementAccount.portCode.match('PSA')) {
												$scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.tcAmountOpr;
												$scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = resultBean.disbursementAccountingDetailBean.tcAmountOpr;
											} else {
												$scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.bcAmountOpr;
												$scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = resultBean.disbursementAccountingDetailBean.bcAmountOpr;
											}

										} else {
											if ($scope.disbursementAccount.portCode.includes('IDJKT')) {
												$scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.tcAmountOpr;
												tcAmt = (parseFloat($scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr) * $scope.disbursementAccount.exchangeRate).toFixed(2);
												$scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = tcAmt;
											} else {
												tcAmt = (parseFloat($scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr) / $scope.disbursementAccount.exchangeRate).toFixed(2);
												$scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = tcAmt;
											}
										}


										$scope.totalAmountCalculationOprTotal();

									} else {
										$scope.disbursementAccount.exchangeRate = 1.0;
										$scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.bcAmountOpr;
										$scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = resultBean.disbursementAccountingDetailBean.bcAmountOpr;
										$scope.totalAmountCalculationOprTotal();
									}
								} else if ($scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC012' || $scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC013' ||
									$scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC014' || $scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC015'
									|| $scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC016' || $scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC017'
									|| $scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC019') {
									if (resultBean.disbursementAccountingDetailBean != null) {
										$scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = resultBean.disbursementAccountingDetailBean.tcAmountOpr;
									}
									if ($scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {
										var tcAmt = (parseFloat($scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr) / $scope.disbursementAccount.exchangeRate).toFixed(2);
										$scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = tcAmt;
										$scope.totalAmountCalculationOprTotal();
									} else {
										$scope.disbursementAccount.exchangeRate = 1.0;
										$scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.tcAmountOpr;
										$scope.totalAmountCalculationOprTotal();
									}
								}
								else if ($scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC011' && ($scope.disbursementAccount.portCode.match('NSICT') || $scope.disbursementAccount.portCode.match('NSIGT') ||
									$scope.disbursementAccount.portCode.match('GTI') || $scope.disbursementAccount.portCode.match('IJNPT') || $scope.disbursementAccount.portCode.match('BMCT'))) {

									if (resultBean.disbursementAcctBean.sailedDate != undefined && resultBean.disbursementAcctBean.sailedDate != null &&
										resultBean.disbursementAcctBean.sailedDate != '') {
										var today1 = "01/01/2021";
										var dayDiff = moment(today1, "DD/MM/YYYY").diff(moment(resultBean.disbursementAcctBean.sailedDate, "DD/MM/YYYY"), 'day');
									} else if ($scope.disbursementAccount.arrivalDate != undefined && $scope.disbursementAccount.arrivalDate != null &&
										$scope.disbursementAccount.arrivalDate != '') {
										var today1 = "01/01/2021";
										var dayDiff = moment(today1, "DD/MM/YYYY").diff(moment($scope.disbursementAccount.arrivalDate, "DD/MM/YYYY"), 'day');
									} else {
										var today1 = "01/01/2021";
										var dayDiff = moment(today1, "DD/MM/YYYY").diff(moment(resultBean.disbursementAcctBean.etaDate, "DD/MM/YYYY"), 'day');
									}

									if (resultBean.disbursementAccountingDetailBean.tcAmountOpr > 0 && resultBean.disbursementAccountingDetailBean.tcAmountOpr != undefined) {

										if (dayDiff <= 0) {
											$scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = 885;
											if ($scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {
												var bcAmt = (parseFloat($scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr) / $scope.disbursementAccount.exchangeRate).toFixed(2);
												$scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = bcAmt;
												$scope.totalAmountCalculationOprTotal();
											} else {
												$scope.disbursementAccount.exchangeRate = 1.0;
												$scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = 885;
												$scope.totalAmountCalculationOprTotal();
											}
										} else {

											$scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = 590;
											if ($scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {
												var bcAmt = (parseFloat($scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr) / $scope.disbursementAccount.exchangeRate).toFixed(2);
												$scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = bcAmt;
												$scope.totalAmountCalculationOprTotal();
											} else {
												$scope.disbursementAccount.exchangeRate = 1.0;
												$scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = 590;
												$scope.totalAmountCalculationOprTotal();
											}

										}
									} else {
										$scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.tcAmountOpr;
										if ($scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {
											var tcAmt = (parseFloat($scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr) * $scope.disbursementAccount.exchangeRate).toFixed(2);
											$scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = tcAmt;
											$scope.totalAmountCalculationOprTotal();
										} else {
											$scope.disbursementAccount.exchangeRate = 1.0;
											$scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.tcAmountOpr;
											$scope.totalAmountCalculationOprTotal();
										}
									}

								}

								else if ($scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC020') {
									if (resultBean.disbursementAccountingDetailBean != null) {
										if (resultBean.disbursementAccountingDetailBean.bcAmountOpr > 0 && resultBean.disbursementAccountingDetailBean.bcAmountOpr != undefined) {
											$scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.bcAmountOpr;
											if ($scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {
												var tcAmt = (parseFloat($scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr) * $scope.disbursementAccount.exchangeRate).toFixed(2);
												$scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = tcAmt;
												$scope.disbursementAccount.operationtables[$scope.$index].exchangeRateOpr = $scope.disbursementAccount.exchangeRate;
												$scope.totalAmountCalculationOprTotal();
											} else {
												$scope.disbursementAccount.exchangeRate = 1.0;
												$scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.bcAmountOpr;
												$scope.totalAmountCalculationOprTotal();
											}
										} else {
											$scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.tcAmountOpr;
											if ($scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {
												var tcAmt = (parseFloat($scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr) * $scope.disbursementAccount.exchangeRate).toFixed(2);
												$scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = tcAmt;
												$scope.totalAmountCalculationOprTotal();
											} else {
												$scope.disbursementAccount.exchangeRate = 1.0;
												$scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.tcAmountOpr;
												$scope.totalAmountCalculationOprTotal();
											}
										}
									}


								}

								else if ($scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC021') {
									if (resultBean.disbursementAccountingDetailBean != null) {
										if (resultBean.disbursementAccountingDetailBean.tcAmountOpr > 0 && resultBean.disbursementAccountingDetailBean.tcAmountOpr != undefined) {
											$scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = 100;
											if ($scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {

												var tcAmt = (parseFloat($scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr) * $scope.disbursementAccount.exchangeRate).toFixed(2);
												$scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = tcAmt;
												$scope.disbursementAccount.operationtables[$scope.$index].exchangeRateOpr = $scope.disbursementAccount.exchangeRate;
												$scope.totalAmountCalculationOprTotal();
											} else {
												$scope.disbursementAccount.exchangeRate = 1.0;
												$scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = 100;
												$scope.totalAmountCalculationOprTotal();
											}
										} else {
											$scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.tcAmountOpr;
											if ($scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {
												var tcAmt = (parseFloat($scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr) * $scope.disbursementAccount.exchangeRate).toFixed(2);
												$scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = tcAmt;
												$scope.totalAmountCalculationOprTotal();
											} else {
												$scope.disbursementAccount.exchangeRate = 1.0;
												$scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.tcAmountOpr;
												$scope.totalAmountCalculationOprTotal();
											}
										}
									}


								}
								else if ($scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC022') {
									if (resultBean.disbursementAccountingDetailBean != null) {
										if (resultBean.disbursementAccountingDetailBean.bcAmountOpr > 0 && resultBean.disbursementAccountingDetailBean.bcAmountOpr != undefined) {
											if ($scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {

												$scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.bcAmountOpr;
												var tcAmt = (parseFloat($scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr) * $scope.disbursementAccount.exchangeRate).toFixed(2);
												$scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = tcAmt;
												$scope.disbursementAccount.operationtables[$scope.$index].exchangeRateOpr = $scope.disbursementAccount.exchangeRate;
												$scope.totalAmountCalculationOprTotal();
											} else {
												$scope.disbursementAccount.exchangeRate = 1.0;
												$scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.bcAmountOpr;
												var tcAmt = (parseFloat($scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr) * $scope.disbursementAccount.exchangeRate).toFixed(2);
												$scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = tcAmt;
												$scope.totalAmountCalculationOprTotal();
											}
										}

									} else {
										/*$scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.tcAmountOpr;
										if ($scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {
											var tcAmt = (parseFloat($scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr) * $scope.disbursementAccount.exchangeRate).toFixed(2);
											$scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = tcAmt;
											$scope.totalAmountCalculationOprTotal();
										} else {
											$scope.disbursementAccount.exchangeRate = 1.0;
											$scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.tcAmountOpr;
											$scope.totalAmountCalculationOprTotal();
										}*/
									}

								}

								// ADDED BY SUNDAR FOR IPA STEVEDORING CURRENCY PICKING

								else if ($scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC023') {

									var portCode = $scope.disbursementAccount.portCode.split("-");
									var port = portCode[1];

									if (port == 'ICT' || port == 'UQR' || port == 'IQBGT') {
										if (resultBean.disbursementAccountingDetailBean.tcAmountOpr > 0 && resultBean.disbursementAccountingDetailBean.tcAmountOpr != undefined) {
											var exRate = 1455;
											$scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = resultBean.disbursementAccountingDetailBean.tcAmountOpr;
											var bcAmt = (parseFloat($scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr) / exRate).toFixed(2);
											$scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = bcAmt;
											$scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = bcAmt;
											$scope.totalAmountCalculationOprTotal();
										}
									} else {
										if (resultBean.disbursementAccountingDetailBean != null) {
											$scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.tcAmountOpr;
										}
										if ($scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {
											var tcAmt = (parseFloat($scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr) * $scope.disbursementAccount.exchangeRate).toFixed(2);
											$scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = tcAmt;
											$scope.totalAmountCalculationOprTotal();
										} else {
											$scope.disbursementAccount.exchangeRate = 1.0;
											$scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.tcAmountOpr;
											$scope.totalAmountCalculationOprTotal();
										}
									}

								}

								// END

								else if ($scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC024' || $scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC025' || $scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC026' || $scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC027' || $scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC028' || $scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC029' || $scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC030' || $scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC031' || $scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC032' || $scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC033' || $scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC034') {

									//                            if(resultBean.disbursementAccountingDetailBean.tcAmountOpr > 0 && resultBean.disbursementAccountingDetailBean.tcAmountOpr != undefined){
									//                                $scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = resultBean.disbursementAccountingDetailBean.tcAmountOpr;
									//                                if ($scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {
									//                                    var bcAmt = (parseFloat($scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr) / $scope.disbursementAccount.exchangeRate).toFixed(2);
									//                                    $scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = bcAmt;
									//                                    $scope.disbursementAccount.operationtables[$scope.$index].exchangeRateOpr=$scope.disbursementAccount.exchangeRate;
									//                                    $scope.totalAmountCalculationOprTotal();
									//                                }
									//                            }else{
									//                                $scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = resultBean.disbursementAccountingDetailBean.tcAmountOpr;
									//                                if ($scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {
									//                                    var bcAmt = (parseFloat($scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr) / $scope.disbursementAccount.exchangeRate).toFixed(2);
									//                                    $scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = bcAmt;
									//                                    $scope.totalAmountCalculationOprTotal();
									//                                } else {
									//                                    $scope.disbursementAccount.exchangeRate = 1.0;
									//                                    $scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.tcAmountOpr;
									//                                    $scope.totalAmountCalculationOprTotal();
									//                                }
									//                            }

									if (resultBean.disbursementAccountingDetailBean.bcAmountOpr > 0 && resultBean.disbursementAccountingDetailBean.bcAmountOpr != undefined) {
										if ($scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {
											$scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.bcAmountOpr;
											var tcAmt = (parseFloat($scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr) * $scope.disbursementAccount.exchangeRate).toFixed(2);
											$scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = tcAmt;
											$scope.disbursementAccount.operationtables[$scope.$index].exchangeRateOpr = $scope.disbursementAccount.exchangeRate;
											$scope.totalAmountCalculationOprTotal();
										} else {
											$scope.disbursementAccount.exchangeRate = 1.0;
											$scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.bcAmountOpr;
											var tcAmt = (parseFloat($scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr) * $scope.disbursementAccount.exchangeRate).toFixed(2);
											$scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = tcAmt;
											$scope.totalAmountCalculationOprTotal();
										}
									}

								}

								else {
									if (resultBean.disbursementAccountingDetailBean != null) {
										$scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.tcAmountOpr;
									}
									if ($scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {
										var tcAmt = (parseFloat($scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr) * $scope.disbursementAccount.exchangeRate).toFixed(2);
										$scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = tcAmt;
										$scope.totalAmountCalculationOprTotal();
									} else {
										$scope.disbursementAccount.exchangeRate = 1.0;
										$scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.tcAmountOpr;
										$scope.totalAmountCalculationOprTotal();
									}
								}


								//          $scope.getTcAmt(disbursementAccount.operationtables);
								console.log("Flag ::::::: " + $scope.oprList);

								$scope.totalAmountCalculationOprTotal = function() {

									var crDtlRowDatas = $scope.disbursementAccount.operationtables;
									var bcAmt = 0, tcAmt = 0;
									angular.forEach(crDtlRowDatas, function(item, key) {
										bcAmt += parseFloat(crDtlRowDatas[key].$scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr);
										tcAmt += parseFloat(crDtlRowDatas[key].actualtcAmountOpr.$scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr);
										$scope.disbursementAccount.totalTCAmountOpr = bcAmt.toFixed(2);
										$scope.disbursementAccount.totalBCAmountOpr = tcAmt.toFixed(2);

									});

								}


								//$scope.removeEmptyCost($scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr);
							}

						}
						/*  $scope.oprList = false;
						  for(var i=0;$scope.disbursementAccount.operationtables.length>i;i++){
							  if($scope.disbursementAccount.operationtables[i].tcAmountOpr>0){
								  $scope.oprList = true;  
							  }
							  
						  }*/

						$scope.getOprCheck();
					}).error(function(resultBean) {
					});

				});
			}

		}

	});

	$scope.totalAmountCalculationOprTotal = function() {

		var crDtlRowDatas = $scope.disbursementAccount.operationtables;
		var bcAmt = 0, tcAmt = 0;
		angular.forEach(crDtlRowDatas, function(item, key) {
			bcAmt += parseFloat(crDtlRowDatas[key].bcAmountOpr);
			tcAmt += parseFloat(crDtlRowDatas[key].tcAmountOpr);
			$scope.disbursementAccount.totalBCAmountOpr = bcAmt.toFixed(2);
			$scope.disbursementAccount.totalTCAmountOpr = tcAmt.toFixed(2);

		});

	}
	$scope.getOprCheck = function() {
		var count = 0;
		angular.forEach($scope.disbursementAccount.operationtables, function(row, index) {
			var check = row.tcAmountOpr;
			if ((check > 0 && check != undefined && check != '') || (row.expenseTypeOpr == 'EC010')) {
				count++;

			}

		});

		if (count > 0) {
			// $('#loading-bar-spinner').hide();
			$rootScope.aaa = true;
		} else {
			// $('#loading-bar-spinner').hide();
			$rootScope.aaa = false;
		}
	}


	/*$scope.getTcAmt=function(operationtables){
		$scope.oprList = false;
		angular.forEach(operationtables, function(row, index) {
				var check = row.tcAmountOpr;
				if (check > 0 && check != undefined && check != '') {
					$scope.oprList = true;
				}
				$('#loading-bar-spinner').hide();
		});   
	}*/

	/*
	 * $scope.$watch('disbursementAccount.operationtables[trIndex].expenseTypeOpr',
	 * function(newValue, oldValue) {
	 * 
	 * if (newValue != '' && newValue != undefined) {
	 * $http.post('app/disbursementaccounting/getdisbursementExpList',newValue).success(function(datas) {
	 * console.log("expense list"); console.log(datas); $scope.expenseList =
	 * datas.portExpList;
	 * 
	 * 
	 * if($scope.isEdit=="false"){
	 * 
	 * if(newValue=='EC001'){
	 * 
	 * 
	 * if($scope.disbursementAccount.companyCode=='C0001'){
	 * 
	 * $scope.isExpSel=false; $scope.isExpText=true } else{
	 * 
	 * $scope.isExpSel=true; $scope.isExpText=false } } else{
	 * 
	 * $scope.isExpSel=true; $scope.isExpText=false } }
	 * 
	 * 
	 * }).error(function(data) { }); }else{
	 * $scope.disbursementAccount.operationtables[$scope.$index].vesselCode='';
	 * $scope.disbursementAccount.operationtables[$scope.$index].sectorCode=''; }
	 * 
	 * 
	 * 
	 * $scope.calculateTotalAmount($scope.disbursementAccount.operationtables);
	 * });
	 */

	$scope.$watch('disbursementAccount.credittables[trIndex].expenseType', function(newValue, oldValue) {

		if (newValue != '' && newValue != undefined) {
			$http.post('app/disbursementaccounting/getdisbursementExpList', newValue).success(function(datas) {
				console.log("expense list");
				console.log(datas);
				$scope.expenseList = datas.portExpList;

				if ($scope.isEdit == "false") {

					if (newValue == 'EC001') {

						$scope.isExpSel = false;
						$scope.isExpText = true

					} else {

						$scope.isExpSel = true;
						$scope.isExpText = false
					}

				} else {

					if (newValue == 'EC001') {

						$scope.isExpSel = false;
						$scope.isExpText = true

					} else {

						$scope.isExpSel = true;
						$scope.isExpText = false
					}
				}

			}).error(function(data) {
			});
		} else {
			if ($scope.disbursementAccount.credittables.length > 0) {
				if ($scope.disbursementAccount.credittables[$scope.$index] != undefined) {
					$scope.disbursementAccount.credittables[$scope.$index].vesselCode = '';
					$scope.disbursementAccount.credittables[$scope.$index].sectorCode = '';
				}

			}

		}

		if (newValue != '' && newValue != undefined) {
			angular.forEach($scope.disbursementAccount.credittables, function(row, index) {
				if (row.expenseType == 'EC005') {
					if (oldValue != 'EC005' && $scope.$index == index) {
						document.getElementById("tcAmount" + index).value = 0;
						document.getElementById("bcAmount" + index).value = 0;
						row.tcAmount = 0;
						row.bcAmount = 0;
					}
					if (document.getElementById("tcAmount" + index) != null && document.getElementById("bcAmount" + index) != null) {
						document.getElementById("tcAmount" + index).readOnly = true;
						document.getElementById("bcAmount" + index).readOnly = true;
					}

				} else {
					if (document.getElementById("tcAmount" + index) != null && document.getElementById("bcAmount" + index) != null) {
						document.getElementById("tcAmount" + index).readOnly = false;
						document.getElementById("bcAmount" + index).readOnly = false;
					}

				}
			});
		}

		$scope.calculateTotalAmount($scope.disbursementAccount.credittables);
		//ADDED BY SUGAND - DA RELATED CHANGES
		$scope.calculateTotalAgencyAmount($scope.disbursementAccount.credittables);
		// END
		$scope.calculategst();
	});





	$scope.isBoxCommision = false;
	$scope.$watch('disbursementAccount.credittables[trIndex].expense', function(newValue, oldValue) {

		angular.forEach($scope.disbursementAccount.credittables, function(row, index) {

			if (!$scope.isBoxCommision) {
				if (row.expense == 'ED038') {

					$scope.isBoxCommision = true;
				}
			}

			if (row.expenseType != '' && row.expenseType != undefined) {
				if ((row.expenseType == 'EC005' && row.expense != 'ED038') && (row.expenseType == 'EC005' && row.expense != 'ED019')) {
					if ((oldValue != 'ED038' && $scope.$index == index) && (oldValue != 'ED019' && $scope.$index == index)) {
						/*
						 * document.getElementById("tcAmount" + index).value =
						 * 0; document.getElementById("bcAmount" + index).value =
						 * 0;
						 */
						if (document.getElementById("tcAmount" + index) != null && document.getElementById("bcAmount" + index) != null) {
							document.getElementById("tcAmount" + index).readOnly = false;
							document.getElementById("bcAmount" + index).readOnly = false;
						}


					}
				}
			}
		});
		console.log($scope.isBoxCommision);

	});

	/* Voyage On Change............... */

	/*$scope.$watch('disbursementAccount.credittables[trIndex].voyageCode',
			function(newValue, oldValue) { if (newValue != '' && newValue !=
				undefined) {

				angular.forEach($scope.voyageList, function(value, indexs) { if(newValue ==
					value.voyageCode){
					$scope.disbursementAccount.credittables[$scope.$index].vesselCode=value.vesselCode;
					$scope.disbursementAccount.credittables[$scope.$index].sectorCode=value.sectorCode; }
				}); }else{
					$scope.disbursementAccount.credittables[$scope.$index].vesselCode='';
					$scope.disbursementAccount.credittables[$scope.$index].sectorCode=''; }
	});*/


	/*
	 * $scope.$watch('disbursementAccount.credittables[trIndex].currency',
	 * function(newValue, oldValue) { if (newValue != '' && newValue !=
	 * undefined) {
	 * $http.get('app/commonUtility/getExchangeRate?currencyCode='+newValue).success(function(data) {
	 * 
	 * $scope.disbursementAccount.credittables[$scope.$index].exchangeRate=data;
	 * $scope.bcAmtCalcChangeCurrency($scope.disbursementAccount.credittables[$scope.$index].tcAmount
	 * ,data,$scope.$index)
	 * $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
	 * 
	 * }).error(function(data) { }); } });
	 */
});

app.directive('formatNumber', function($filter) {
	return {
		require: 'ngModel',
		link: function(scope, element, attrs, ngModelCtrl) {
			function formatViewValue(value) {
				return value ? $filter('number')(parseFloat(value), 2) : ''; // Ensure it's a valid float
			}

			// Convert formatted value back to number when updating model
			ngModelCtrl.$parsers.push(function(value) {
				return value ? parseFloat(value.replace(/,/g, '')) : null; // Convert back to clean number
			});

			// Format the value when loading data
			ngModelCtrl.$formatters.push(function(value) {
				return formatViewValue(value);
			});

			// Format on blur
			element.bind('blur', function() {
				var formattedValue = formatViewValue(ngModelCtrl.$modelValue);
				element.val(formattedValue);
			});

			// Remove formatting when user focuses on input
			element.bind('focus', function() {
				element.val(ngModelCtrl.$modelValue);
			});
		}
	};
});