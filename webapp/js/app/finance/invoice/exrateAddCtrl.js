'use strict';
app.controller('exrateAddCtrl', function($scope, $rootScope, sharedProperties, logger, $http, $filter, $location,
	$stateParams, validationService, toaster, $window, $timeout) {


	$scope.excData = {
		dfID: '',
		quotation: '',
		description: '',
		//exchangeRate: '',
		voyage: '',
		payercode: '',
		currency: '',
		customercode: '',
		examount: '',
		test: '',
		totalTCAmount: '',
		totalBCAmount: '',
		acchead: '',
		shortDetails: '',
		tcAmount: '',
		bcAmount: '',
		company: '',
		excDetail: [],
		pOList: [],
		subAccountCodeList: [],
		files: [],
		fileList: []
	};
	$scope.edit = false;



	$scope.loadTable = function() {
		var excData = {};
		excData = {
			select: '',
			acchead: '',
			shortDetails: '',
			tcAmount: '',
			bcAmount: ''
		};
		$scope.excData.excDetail.push(excData);
	}
	$scope.loadTable();

	$scope.addRow = function(excDetail) {
		var len = excDetail.length;
		var table = {
			select: '',
			acchead: '',
			shortDetails: '',
			tcAmount: '',
			bcAmount: ''
		};
		table.select = len + 1;
		excDetail.push(table);
	};
	$scope.removeRow = function(excDetail) {
		$scope.tablerow = [];
		angular.forEach(excDetail, function(row, index) {
			var check = row.select;

			if (check == undefined || check == "") {
				$scope.tablerow.push(row);
			} else {

			}
		});
		$scope.excData.excDetail = $scope.tablerow;
	};

	$scope.cancel = function() {
		$location.path("/exrate/exrateview");
	};

	$scope.actualVoyageList = [];
	$scope.voyageList = [];
	$scope.quotationNo = [];
	$http.get('app/invoice/exrate/getVoyageList').success(function(datas) {
		$scope.voyageList = datas;
	}).error(function(datas) {

	});



	$http.get('app/deadFreightQuotation/getCustomerList').success(function(datas) {
		$scope.customerList = datas.customerList;
	}).error(function(datas) {
	});

	$http.get('app/invoice/exrate/getPayerList').success(function(datas) {
		$scope.payerList = datas;
	}).error(function(datas) {
	});
	$http.get('app/invoice/lpo/getCurrencyList').success(function(datas) {
		$scope.currencyList = datas;
	}).error(function(datas) {
	});

	$http.get('app/generalinvoice/getAccountHeadListFilter').success(function(datas) {
		$scope.accountList = datas;
	}).error(function(datas) {
	});

	$http.get('app/invoice/exrate/getQuotation').success(function(datas) {
		$scope.quotationNoList = datas.lQuotationBean;
	}).error(function(datas) {
	});






	$scope.amountCalculationTCTable = function(tcAmount, index, row) {
		if (tcAmount != undefined && tcAmount != 0 && tcAmount != '') {
			if ($scope.excData.examount != undefined
				&& $scope.excData.examount != 0 && $scope.excData.examount != "") {
				var bcAmt = Number((parseFloat(tcAmount) / $scope.excData.examount));
				row.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
				$scope.calculateTotalAmount($scope.excData.excDetail);
			} else {
				$scope.excData.examount = 1;
				var bcAmt = Number((parseFloat(tcAmount) / $scope.excData.examount));
				row.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
				$scope.calculateTotalAmount($scope.excData.excDetail);
			}
		}
	}

	$scope.amountCalculationBCTable = function(bcAmount, index, row) {
		if (bcAmount != undefined && bcAmount != 0 && bcAmount != '') {
			if (row.tcAmount != undefined && row.tcAmount != 0 && row.tcAmount != "") {
				var tcAmount = Number((parseFloat(bcAmount) * $scope.excData.examount));
				row.tcAmount = parseFloat($scope.checkIsNaN(tcAmount)).toFixed(3);
//				$scope.excData.examount = parseFloat($scope.checkIsNaN(tcAmount)).toFixed(3);
				$scope.calculateTotalAmount($scope.excData.excDetail);
			}
			else if ($scope.excData.examount != undefined && $scope.excData.examount != 0 && $scope.excData.examount != "") {
				var tcAmount = Number((parseFloat(bcAmount) * $scope.excData.examount));
				row.tcAmount = parseFloat($scope.checkIsNaN(tcAmount)).toFixed(3);
				$scope.calculateTotalAmount($scope.excData.excDetail);
			} else {
				$scope.excData.examount = 1;
				var bcAmount = Number((parseFloat(bcAmount) * $scope.excData.examount));
				row.tcAmount = parseFloat($scope.checkIsNaN(bcAmount)).toFixed(3);
				$scope.calculateTotalAmount($scope.excData.excDetail);
			}
		}
	}
	$scope.checkIsNaN = function(value) {
		if (isNaN(value))
			value = 0

		return value;
	}
	$scope.calculateTotalAmount = function(excDetail) {
		var totalBCAmount = 0.0, totalTCAmount = 0.0;
		angular.forEach(excDetail, function(row, index) {
			totalBCAmount = totalBCAmount + parseFloat(row.bcAmount);
			totalTCAmount = totalTCAmount + parseFloat(row.tcAmount);
		});
		$scope.excData.totalTCAmount = totalTCAmount.toFixed(2);
		$scope.excData.totalBCAmount = totalBCAmount.toFixed(2);
	};

	$scope.onSubmit = function(lpoForm, excData) {
		console.log($scope.excData);


		if (new validationService().checkFormValidity($scope.lpoForm)) {
			$scope.save();
		} else {
			toaster.pop('error', "Please fill the required fields",
				logger.getErrorHtmlNew($scope.lpoForm.$validationSummary), 5000, 'trustedHtml');
		}
	};

	$scope.save = function(excData) {
		console.log("on save");
		console.log($scope.excData);
		if (!$scope.edit) {
			$http.post('app/invoice/exrate/save', $scope.excData).success(function(result) {
				if (result.success) {
					$scope.excData.dfID = result.dfId;
					if ($scope.files.length > 0) {

						angular.forEach($scope.files, function(files, index) {
							var frmData = new FormData();
							frmData.append("file", files);
							frmData.append("dfID", result.dfId);
							$.ajax({
								type: "POST",
								url: "app/invoice/exrate/saveuploadfile",
								data: frmData,
								contentType: false,
								processData: false,
								success: function(result) {
									logger.logSuccess("File Uploaded Sucessfully!");

								}
							});
						});

					}
					$location.path("/exrate/exrateview");
					logger.logSuccess("Saved successfully");

				} else {
					if (result.message != null && result.message != '') {
						logger.logError(result.message);
					} else {
						logger.logError("Not Saved!");
					}

				}
			}).error(function(result) {

			});

		}
		else {

			logger.logError("Amount Should Be Same");
		}

	}


	$scope.isFeederCompanyheader = false;

	$scope.$watch('excData.quotation', function(newValue, oldValue) {

		$scope.excData.excDetail = [];
		$scope.excData.totalBCAmount = 0;
		$scope.excData.totalTCAmount = 0;
		if (newValue != '' && newValue != undefined) {

			$http.post('app/invoice/exrate/getHeadcode', newValue).success(function(datas) {

				$scope.quotationsetdata = datas;
				$scope.excData.voyage = $scope.quotationsetdata[0].voyage;
				$scope.excData.payercode = $scope.quotationsetdata[0].payercode;
				$scope.excData.currency = $scope.quotationsetdata[0].currency;
				$scope.excData.examount = $scope.quotationsetdata[0].examount;
				$scope.excData.customercode = $scope.quotationsetdata[0].customercode;


				if ($scope.excData.examount >= $scope.quotObj.currency &&
					$scope.excData.examount <= $scope.quotObj.currency) {
					logger.logError("Please Enter Exchange Rate Between " + $scope.quotObj.currency + " and " + $scope.quotObj.currency);
					$scope.excData.examount = '';
				}

			}).error(function(datas) {
				logger.logError("Error Please Try Again");
			});

		}


	});

	$rootScope.uploadFile = function(element) {
		$scope.excelfile = element.files[0];
	}
	$scope.files = [];
	//$scope.reasonField = true;
	$scope.adduploadfiles = function() {
		var obj = []

		if ($scope.checkundefined($scope.excelfile)) {
			logger.logError("Please select the file");
		} else {
			obj = $filter('filter')($scope.excData.fileList, {
				filename: $scope.excelfile.name
			}, true);
		}

		var file = $scope.excelfile.name.split('.').pop();
		var ext = 'msg,pdf,txt,xls,xlsx,zip,xps,docx,doc,jpeg,png,jpg';
		if (!ext.includes(file)) {
			logger.logError("Please upload correct file extension name is irrelevant.File name -" + '\n' + '\'' + $scope.excelfile.name + '\'');
			$scope.objCBReceipt.files = [];
			$scope.excelfile.name = '';
			$scope.excelfile = '';
		}
		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + " same file already added");
		} else {
			var frmData = new FormData();
			frmData.append("file", $scope.excelfile);
			$.ajax({
				type: "POST",
				url: "app/commonUtility/validateFile",
				data: frmData,
				contentType: false,
				processData: false,
				success: function(result) {
					if (!result.success) {
						logger.logError(result.message);
					} else {
						$timeout(function() {
							$scope.files.push($scope.excelfile);
							$scope.excData.fileList.push({
								filename: $scope.excelfile.name,
								filepath: '',
								dfID: ''
							});
						}, 1000);
					}
				}
			});

		}

	}

	$scope.deleteuploadfiles = function(filename, index) {
		var dfID = $location.search().dfID;
		$scope.tempfiles = [];
		$scope.tempfilename = [];
		$scope.excData.filename = filename;
		$scope.excData.dfID = dfID
		angular.forEach($scope.files, function(row, index) {
			if (filename != row.name) {
				$scope.tempfiles.push(row);
			}
		});
		var myURL = 'app/invoice/exrate/deletefile';
		$http({
			method: 'post',
			url: myURL,
			data: $scope.excData,
		}).success(function(data) {
			if (data == true) {
				$scope.excData.fileList.splice(index, 1);
				$scope.tempfiles.push(row);
			}
		})
	}

	$scope.checkundefined = function(value) {
		var invalid = false;
		if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
			invalid = true;
		}
		return invalid;

	}



});

app.controller('exrateEditCtrl', function($scope, $rootScope, sharedProperties, logger, $http, $filter, $location,
	$stateParams, validationService, toaster, $window, $timeout) {


	$scope.excData = {
		dfID: '',
		quotation: '',
		description: '',
		//exchangeRate: '',
		voyage: '',
		payercode: '',
		currency: '',
		customercode: '',
		examount: '',
		totalTCAmount: '',
		totalBCAmount: '',
		acchead: '',
		shortDetails: '',
		tcAmount: '',
		bcAmount: '',
		company: '',
		excDetail: [],
		pOList: [],
		subAccountCodeList: [],
		files: [],
		fileList: []
	};
	$scope.edit = true;
	//$scope.dfID = sharedProperties.getObject();


	$scope.excData.excDetail = [{
		row: []
	}];

	$scope.addRow = function(excDetail) {
		var len = excDetail.length;
		var table = {
			select: '',
			acchead: '',
			shortDetails: '',
			tcAmount: '',
			bcAmount: ''
		};
		table = len + 1;
		excDetail.push(table);
	};

	$scope.removeRow = function(excDetail) {
		$scope.tablerow = [];
		angular.forEach(excDetail, function(row, index) {
			var check = row.select;

			if (check == undefined || check == "") {
				$scope.tablerow.push(row);
			} else {

			}
		});
		$scope.excData.excDetail = $scope.tablerow;
	};

	$scope.cancel = function() {
		$location.path("/exrate/exrateview");
	};

	$scope.actualVoyageList = [];
	$scope.voyageList = [];
	$scope.quotationNoList = [];
	$http.get('app/invoice/exrate/getVoyageList').success(function(datas) {
		$scope.voyageList = datas;
	}).error(function(datas) {

	});

	$http.get('app/deadFreightQuotation/getCustomerList').success(function(datas) {
		$scope.customerList = datas.customerList;
	}).error(function(datas) {
	});

	$http.get('app/invoice/exrate/getPayerList').success(function(datas) {
		$scope.payerList = datas;
	}).error(function(datas) {
	});

	$http.get('app/invoice/lpo/getCurrencyList').success(function(datas) {
		$scope.currencyList = datas;
	}).error(function(datas) {
	});

	$http.get('app/generalinvoice/getAccountHeadListFilter').success(function(datas) {
		$scope.accountList = datas;
	}).error(function(datas) {
	});


	$http.get('app/invoice/exrate/getQuotation').success(function(datas) {
		$scope.quotationNoList = datas.lQuotationBean;
	}).error(function(datas) {
	});






	var dfID = $stateParams.dfID;
	if (dfID == undefined) {
		var quotation = $scope.excData.quotation;
		var description = $scope.excData.description;
		var voyage = $scope.excData.voyage;
		var payercode = $scope.excData.payercode;
		var currency = $scope.excData.currency;
		var customercode = $scope.excData.customercode;
		var examount = $scope.excData.examount;
		var payercode = $scope.excData.payercode;
		$scope.excData.edit = false;
	} else {
		$http.post('app/invoice/exrate/edit', dfID).success(function(result) {

			if (result.edit == false) {
				logger.logError("Please Try Again");
			} else {
				//console.log("result");
				console.log(result);
				$scope.excData.quotation = result.quotation;
				$scope.excData.fileList = result.fileList;
				$scope.excData.description = result.description;
				$scope.excData.voyage = result.voyage;
				$scope.excData.payercode = result.payercode;
				$scope.excData.currency = result.currency;
				$scope.excData.customercode = result.customercode;
				$scope.excData.examount = result.examount;
				$scope.excData.payercode = result.payercode;
				$scope.excData.totalTCAmount = result.totalTCAmount;
				$scope.excData.totalBCAmount = result.totalBCAmount;
				$scope.excData.excDetail = result.excDetail;
				$scope.excData.edit = true;
				$timeout(function() {
					$scope.calculateTotalAmount($scope.excData.excDetail);
				}, 3, false);
			}

		}).error(function(data) {
			console.log("data" + data);
		});

	}

	$rootScope.uploadFile = function(element) {
		$scope.excelfile = element.files[0];
	}
	$scope.files = [];
	//$scope.reasonField = true;
	$scope.adduploadfiles = function() {
		var obj = []

		if ($scope.checkundefined($scope.excelfile)) {
			logger.logError("Please select the file");
		} else {
			obj = $filter('filter')($scope.excData.fileList, {
				filename: $scope.excelfile.name
			}, true);
		}

		var file = $scope.excelfile.name.split('.').pop();
		var ext = 'msg,pdf,txt,xls,xlsx,zip,xps,docx,doc,jpeg,png,jpg';
		if (!ext.includes(file)) {
			logger.logError("Please upload correct file extension name is irrelevant.File name -" + '\n' + '\'' + $scope.excelfile.name + '\'');
			$scope.objCBReceipt.files = [];
			$scope.excelfile.name = '';
			$scope.excelfile = '';
		}
		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + " same file already added");
		} else {
			var frmData = new FormData();
			frmData.append("file", $scope.excelfile);
			$.ajax({
				type: "POST",
				url: "app/commonUtility/validateFile",
				data: frmData,
				contentType: false,
				processData: false,
				success: function(result) {
					if (!result.success) {
						logger.logError(result.message);
					} else {
						$timeout(function() {
							$scope.files.push($scope.excelfile);
							$scope.excData.fileList.push({
								filename: $scope.excelfile.name,
								filepath: '',
								customerCode: ''
							});
						}, 1000);
					}
				}
			});

		}

	}

	$scope.deleteuploadfiles = function(filename, index) {
		var dfID = $stateParams.dfID;
		$scope.tempfiles = [];
		$scope.tempfilename = [];
		$scope.excData.filename = filename;
		$scope.excData.dfID = dfID
		angular.forEach($scope.files, function(row, index) {
			if (filename != row.name) {
				$scope.tempfiles.push(row);
			}
		});
		var myURL = 'app/invoice/exrate/deletefile';
		$http({
			method: 'post',
			url: myURL,
			data: $scope.excData,
		}).success(function(data) {
			if (data == true) {
				$scope.excData.fileList.splice(index, 1);
				$scope.tempfiles.push(row);
			}
		})
	}

	$scope.checkundefined = function(value) {
		var invalid = false;
		if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
			invalid = true;
		}
		return invalid;

	}


	$scope.$watch('excData.quotation', function(newValue, oldValue) {

		if ($scope.excData.edit != true) {
			$scope.excData.excDetail = [];
		}

		$scope.excData.totalBCAmount = 0;
		$scope.excData.totalTCAmount = 0;
		if (newValue != '' && newValue != undefined) {

			$http.post('app/invoice/exrate/getHeadcode', newValue).success(function(datas) {

				$scope.quotationsetdata = datas;
				$scope.excData.voyage = $scope.quotationsetdata[0].voyage;
				$scope.excData.payercode = $scope.quotationsetdata[0].payercode;
				$scope.excData.currency = $scope.quotationsetdata[0].currency;
				$scope.excData.examount = $scope.quotationsetdata[0].examount;
				$scope.excData.customercode = $scope.quotationsetdata[0].customercode;


			}).error(function(datas) {
				logger.logError("Error Please Try Again");
			});

		}


	});


	$scope.calculateExchangeRateOnDtlTbl = function(exchagerate, index, row) {
		if (exchagerate > 0) {
			if (isNaN(parseFloat(row.tcAmount, 10))) {
				if (isNaN(parseFloat(row.bcAmount, 10))) {
					var bcAmt = Math.floor(((isNaN(parseFloat(row.tcAmount, 10)) ? 0 : row.tcAmount) / parseFloat(exchagerate)) * 100) / 100;
					var tcAmt = Math.floor(((isNaN(parseFloat(row.bcAmount, 10)) ? 0 : row.bcAmount) * parseFloat(exchagerate)) * 100) / 100;

					row.bcAmount = parseFloat(bcAmt).toFixed(2);
					row.tcAmount = parseFloat(tcAmt).toFixed(2);
				} else {
					var tcAmt = Math.floor(((isNaN(parseFloat(row.bcAmount, 10)) ? 0 : row.bcAmount) * parseFloat(exchagerate)) * 100) / 100;
					row.tcAmount = parseFloat(tcAmt).toFixed(2);
				}
			} else {
				var bcAmt = Math.floor(((isNaN(parseFloat(row.tcAmount, 10)) ? 0 : row.tcAmount) / parseFloat(exchagerate)) * 100) / 100;
				row.bcAmount = parseFloat(bcAmt).toFixed(2);
			}

			$scope.calculateTotalAmount();
		} else {
			row.bcAmount = 0;
			$scope.calculateTotalAmount();
		}

	}

	$scope.amountCalculationexchange = function(exchagerate, index, row) {
		if (exchagerate > 0) {
			if (parseFloat(exchagerate) < row.fromCurrency || parseFloat(exchagerate) > row.toCurrency) {
				logger.logError("Row " + row.siNo + " : Please Enter Exchange Rate Between " + row.fromCurrency + " and " +
					row.toCurrency);
				row.exchangeRate = 0;
			} else {
				if (isNaN(parseFloat(row.tcAmount, 10))) {
					if (isNaN(parseFloat(row.bcAmount, 10))) {
						var bcAmt = Math.floor(((isNaN(parseFloat(row.tcAmount, 10)) ? 0 : row.tcAmount) / parseFloat(exchagerate)) * 100) / 100;
						var tcAmt = Math.floor(((isNaN(parseFloat(row.bcAmount, 10)) ? 0 : row.bcAmount) * parseFloat(exchagerate)) * 100) / 100;

						row.bcAmount = parseFloat(bcAmt).toFixed(2);
						row.tcAmount = parseFloat(tcAmt).toFixed(2);
					} else {
						var tcAmt = Math.floor(((isNaN(parseFloat(row.bcAmount, 10)) ? 0 : row.bcAmount) * parseFloat(exchagerate)) * 100) / 100;
						row.tcAmount = parseFloat(tcAmt).toFixed(2);
					}
				} else {
					var bcAmt = Math.floor(((isNaN(parseFloat(row.tcAmount, 10)) ? 0 : row.tcAmount) / parseFloat(exchagerate)) * 100) / 100;
					row.bcAmount = parseFloat(bcAmt).toFixed(2);
				}

				$scope.calculateTotalAmount($scope.lpoData.lpoDetail);
			}

		} else {
			row.bcAmount = 0;
			$scope.calculateTotalAmount($scope.lpoData.lpoDetail);
		}
	}
	$scope.amountCalculationTCTable = function(tcAmount, index, row) {
		if (tcAmount != undefined && tcAmount != 0 && tcAmount != '') {
			if ($scope.excData.examount != undefined
				&& $scope.excData.examount != 0 && $scope.excData.examount != "") {
				var bcAmt = Number((parseFloat(tcAmount) / $scope.excData.examount));
				row.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
				$scope.calculateTotalAmount($scope.excData.excDetail);
			} else {
				$scope.excData.examount = 1;
				var bcAmt = Number((parseFloat(tcAmount) / $scope.excData.examount));
				row.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
				$scope.calculateTotalAmount($scope.excData.excDetail);
			}
		}
	}

	$scope.amountCalculationBCTable = function(bcAmount, index, row) {
		if (bcAmount != undefined && bcAmount != 0 && bcAmount != '') {
			if (row.tcAmount != undefined && row.tcAmount != 0 && row.tcAmount != "") {
				var tcAmount = Number((parseFloat(row.tcAmount) / parseFloat(bcAmount)));
				$scope.excData.examount = parseFloat($scope.checkIsNaN(tcAmount)).toFixed(3);
				$scope.calculateTotalAmount($scope.excData.excDetail);
			}
			else if ($scope.excData.examount != undefined && $scope.excData.examount != 0 && $scope.excData.examount != "") {
				var tcAmount = Number((parseFloat(bcAmount) * $scope.excData.examount));
				row.tcAmount = parseFloat($scope.checkIsNaN(tcAmount)).toFixed(3);
				$scope.calculateTotalAmount($scope.excData.excDetail);
			} else {
				$scope.excData.examount = 1;
				var bcAmount = Number((parseFloat(bcAmount) * $scope.excData.examount));
				row.tcAmount = parseFloat($scope.checkIsNaN(bcAmount)).toFixed(3);
				$scope.calculateTotalAmount($scope.excData.excDetail);
			}
		}
	}
	$scope.checkIsNaN = function(value) {
		if (isNaN(value))
			value = 0

		return value;
	}
	$scope.calculateTotalAmount = function(excDetail) {
		var totalBCAmount = 0.0, totalTCAmount = 0.0;
		angular.forEach(excDetail, function(row, index) {
			totalBCAmount = totalBCAmount + parseFloat(row.bcAmount);
			totalTCAmount = totalTCAmount + parseFloat(row.tcAmount);
		});
		$scope.excData.totalTCAmount = totalTCAmount.toFixed(2);
		$scope.excData.totalBCAmount = totalBCAmount.toFixed(2);
	};

	$scope.update = function(lpoForm, excData) {


		$scope.excData.dfID = $stateParams.dfID;
		$http.post('app/invoice/exrate/update', $scope.excData).success(function(result) {
			if (result.success == true) {
				$scope.excData.dfID = result.dfId;
				if ($scope.files.length > 0) {

					angular.forEach($scope.files, function(files, index) {
						var frmData = new FormData();
						frmData.append("file", files);
						frmData.append("dfID", result.dfId);
						$.ajax({
							type: "POST",
							url: "app/invoice/exrate/saveuploadfile",
							data: frmData,
							contentType: false,
							processData: false,
							success: function(result) {
								logger.logSuccess("File Uploaded Sucessfully!");

							}
						});
					});

				}
				logger.logSuccess("Updated Successfully!");
				$location.path("/exrate/exrateview");

			} else {
				logger.logError("Not Updated!");
			}
		}).error(function(data) {
			console.log("data" + data);
		});

	}

});

app.controller('exrateViewCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter, utilsService, $stateParams) {

	$scope.excData = {
		dfID: '',
		quotation: '',
		description: '',
		//exchangeRate: '',
		voyage: '',
		payercode: '',
		currency: '',
		customercode: '',
		examount: '',
		totalTCAmount: '',
		totalBCAmount: '',
		acchead: '',
		shortDetails: '',
		tcAmount: '',
		bcAmount: '',
		company: '',
		excDetail: [],
		pOList: [],
		subAccountCodeList: [],
		files: [],
		fileList: []
	};




	$scope.edit = true;
	//$scope.dfID = sharedProperties.getObject();

	$scope.loadTable = function() {
		var excData = {};
		excData = {
			siNo: 1,
			acchead: '',
			shortDetails: '',
			bcAmount: '',
			tcAmount: ''
		};
		$scope.excData.excDetail.push(excData);
	}
	$scope.loadTable();

	//$scope.excData.excDetail = [{
	//row: []
	//}];

	$http.get('app/deadFreightQuotation/getCustomerList').success(function(datas) {
		$scope.customerList = datas.customerList;
	}).error(function(datas) {
	});

	$http.get('app/invoice/exrate/getPayerList').success(function(datas) {
		$scope.payerList = datas;
	}).error(function(datas) {
	});

	$http.get('app/invoice/lpo/getCurrencyList').success(function(datas) {
		$scope.currencyList = datas;
	}).error(function(datas) {
	});

	$http.get('app/generalinvoice/getAccountHeadListFilter').success(function(datas) {
		$scope.accountList = datas;
	}).error(function(datas) {
	});


	var dfID = $stateParams.dfID;
	$http.post('app/invoice/exrate/getViewDetails', dfID).success(function(result) {

		if (result.edit == false) {
			logger.logError("Please Try Again");
		} else {

			$scope.excData.quotation = result.quotation;
			$scope.excData.fileList = result.fileList;
			$scope.excData.description = result.description;
			$scope.excData.voyage = result.voyage;
			$scope.excData.payercode = result.payercode;
			$scope.excData.currency = result.currency;
			$scope.excData.customercode = result.customercode;
			$scope.excData.examount = result.examount;
			$scope.excData.payercode = result.payercode;
			$scope.excData.totalTCAmount = result.totalTCAmount;
			$scope.excData.totalBCAmount = result.totalBCAmount;
			$scope.excData.excDetail = result.excDetail;
			$scope.calculateTotalAmount($scope.excData.excDetail);
			$scope.excData.edit = true;
		}

	}).error(function(data) {
		console.log("data" + data);
	});


	$scope.calculateTotalAmount = function(excDetail) {
		var totalBCAmount = 0.0, totalTCAmount = 0.0;
		angular.forEach(excDetail, function(row, index) {
			totalBCAmount = totalBCAmount + parseFloat(row.bcAmount);
			totalTCAmount = totalTCAmount + parseFloat(row.tcAmount);
		});
		$scope.excData.totalBCAmount = totalBCAmount.toFixed(2);
		$scope.excData.totalTCAmount = totalTCAmount.toFixed(2);
	};

	// $scope.print = function() {
	//   var url = 'app/Quotation/print?quotationNo=' + quotation;
	// var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
	//wnd.print();
	// }

	$scope.cancel = function() {
		$location.path("/exrate/exrateview");
	};

});