'use strict';
app.controller('paymentInformationController', function($scope, $window, $rootScope, $location, $http, logger, $log, ngDialog, $modal, $state, $controller, $filter) {

	$scope.dataLoopCount = 0;
	$scope.offsetCount = 0;
	$scope.limitCount = 1000;
	$scope.updatedData = [];
	$scope.rowCollection = [];
	$scope.displayedCollection = [];
	$scope.itemsByPage = 150;
	$scope.emptyObject = {};
	$scope.statusList = [];

	$scope.paymentInformation = {
		companyCode: 'C0001',
		status: ''
	}

	$scope.statusList = [{
		id: 'P',
		text: 'Pending'
	}, {
		id: 'A',
		text: 'Approved'
	},
		, {
		id: 'R',
		text: 'Rejected'
	},
	{
		id: 'C',
		text: 'All'
	}


	];


	$scope.currentURL = $location.protocol() + '://' + $location.host() + ':' + $location.port() + "/#" + $location.path();
	if (window.localStorage.getItem('activepi_list') == $scope.currentURL) {
		alert('window ' + $scope.currentURL + ' is already opened');
		//window.focus();
		//window.open($rootScope.currentURL,'_self').close();
		setTimeout(window.close(), 5000);
		//localStorage.removeItem('receipt');
	} else {
		window.localStorage.setItem('activepi', $scope.currentURL);
		localStorage.removeItem('activepi');
	}
	$scope.companyList = [];
	$scope.getPaymentInformationList = function() {
		$scope.rowCollection = [];
		var url = 'app/paymentInformation/getCompanyList';
		$http.get(url).success(function(data) {
			console.log(data);
			$scope.companyList = data;
			var foundItemDest = $filter('filter')($scope.companyList, { baseCompany: 1 })[0];
			$scope.paymentInformation.companyCode = foundItemDest.id;
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});

		var url = 'app/paymentInformation/paymentInformationList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
		$http.get(url).success(function(data) {
			if (data.success == true) {
				console.log(data.lPaymentInformationList);
				$scope.rowCollection = $scope.rowCollection.concat(data.lPaymentInformationList);
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
		$scope.offsetCount = $scope.offsetCount + $scope.limitCount;
	};

	$scope.getPaymentInformationList();

	$scope.search = function(paymentInformation) {
        if( ($scope.paymentInformation.companyCode !=null && $scope.paymentInformation.companyCode !='' ) || ($scope.paymentInformation.status!=null && $scope.paymentInformation.status!='')){
            $http.post('app/paymentInformation/searchByFilter', $scope.paymentInformation).success(function(data) {
            if (data.success == true) {
                $scope.rowCollection = [];
                $scope.rowCollection = $scope.rowCollection.concat(data.lPaymentInformationList);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }else{
        logger.logError("Please Select Company or Status to Search");
    }
    }

	$scope.resetAll = function() {
		$scope.paymentInformation.companyCode = '';
		$scope.paymentInformation.status = '';
		$scope.getPaymentInformationList();
	}

	$scope.add = function() {
		$state.go('app.finance.transaction.paymentInformationAdd');
	};

	$scope.edit = function(rowData) {
		debugger;
		if (rowData.approvedBy == null) {
			$location.path("/transaction/paymentOrderEdit/" + rowData.paymentInformationNo);
		} else {
			logger.logError("Payment order already approved!..");
		}

	}

	$scope.checkApproved = function(rowData) {
		debugger;
		if (rowData.approvedBy == null && rowData.rejectedBy == null) {

		} else {
			rowData.select = false;
			logger.logError("Payment order already approved or Rejected!..");
		}

	};

	$scope.deletePO = function(rowData) {
		if (rowData.approvedBy == null) {
			ngDialog.close();
			ngDialog.open({
				template: 'PaymentOrderDeleteModal',
				scope: $scope,
				controller: $controller('paymenyOrderCtrlDelete', {
					$scope: $scope,
					spaymentOrderNo: rowData.paymentInformationNo
				})
			});
		} else {
			logger.logError("Payment order already approved!..");
		}


	};

	$scope.approvePaymentInformation = function(displayedCollection) {
		$scope.approvedData = [];
		angular.forEach(displayedCollection, function(row, index) {
			var check = row.select;
			if (check == true) {
				$scope.approvedData.push(row.paymentInformationNo);

			} else {

			}
		});
		if ($scope.approvedData.length > 0) {
			$http.get('app/paymentInformation/approvePaymentInformation?approvedList=' + $scope.approvedData).success(function(data) {
				debugger;
				if (data.success == true) {
					logger.logSuccess("Approved successfully!");
					$state.go('app.finance.transaction.paymentInformationList');
					angular.forEach($scope.displayedCollection, function(row, index) {
						row.select = false;
					});
				} else {
					logger.logError("Failed to Approve");
				}
			}).error(function(data) {
				console.log("data" + data);
			});
		} else {
			logger.logError("Please select atleast one row to approve !..");
		}
	}


	$scope.rejectPaymentInformation = function(displayedCollection) {
		$scope.rejectedData = [];
		angular.forEach(displayedCollection, function(row, index) {
			var check = row.select;
			if (check == true) {
				$scope.rejectedData.push(row.paymentInformationNo);

			} else {

			}
		});
		if ($scope.rejectedData.length > 0) {
			$http.get('app/paymentInformation/rejectPaymentInformation?rejectList=' + $scope.rejectedData).success(function(data) {
				debugger;
				if (data.success == true) {
					logger.logSuccess("Rejected successfully!");
					$state.go('app.finance.transaction.paymentInformationList');
					angular.forEach($scope.displayedCollection, function(row, index) {
						row.select = false;
					});
				} else {
					logger.logError("Failed to Reject");
				}
			}).error(function(data) {
				console.log("data" + data);
			});
		} else {
			logger.logError("Please select atleast one row to approve !..");
		}
	}


});

app.controller('paymenyOrderCtrlDelete', function($scope, $http, ngDialog, logger, $location, spaymentOrderNo) {
	console.log(spaymentOrderNo);
	$scope.DeleteConfirm = function() {
		$http.get('app/paymentInformation/deletePaymentInformation?paymentOrderNo=' + spaymentOrderNo).success(function(data) {
			debugger;
			if (data.success == true) {
				logger.logSuccess("Deleted successfully!");
				$state.go('app.finance.transaction.paymentInformationList');
				$scope.rowCollection = $scope.rowCollection.filter(function(obj) {
					return obj.paymentInformationNo !== spaymentOrderNo;
				});
				ngDialog.close();
			} else {
				logger.logError("Unable to Delete");
				ngDialog.close();
			}
		}).error(function(data) {
			console.log("data" + data);
		});

	}

	$scope.closeDialog = function() {
		ngDialog.close();
	};
});

app.controller('paymentInformationControllerAdd', function($scope, $window, $rootScope, $location, $http, logger, $log, ngDialog, $modal, $state, $controller, PIListService, $filter) {

	$scope.paymentInformation = {
		piFromDate: '',
		piToDate: '',
		companyCode: '',
		supplierCode: ''
	};
	$scope.rowCollection = [];
	$scope.displayedCollection = [];
	$scope.supplierList = [];

	$scope.dataList = PIListService.getSupplierList();
	$scope.dataList.then(function(supplierList) {
		$scope.supplierList = supplierList;
	});
	$scope.currentURL = $location.protocol() + '://' + $location.host() + ':' + $location.port() + "/#" + $location.path();
	if (window.localStorage.getItem('activepi') == $scope.currentURL) {
		alert('window ' + $scope.currentURL + ' is already opened');
		// window.focus();
		//window.open($rootScope.currentURL,'_self').close();
		setTimeout(window.close(), 5000);
	} else {
		window.localStorage.setItem('activepi', $scope.currentURL);
	}
	$(window).unload(function() {
		localStorage.removeItem('activepi');
	});
	$('#fromDate').datetimepicker({
		format: 'DD/MM/YYYY',
		pickTime: false
	})
	$('#toDate').datetimepicker({
		format: 'DD/MM/YYYY',
		pickTime: false
	})

	var today = new Date();
	var dd = today.getDate();
	var mm = today.getMonth() + 1;

	var yyyy = today.getFullYear();
	if (dd < 10) {
		dd = '0' + dd
	}
	if (mm < 10) {
		mm = '0' + mm
	}
	var today = dd + '/' + mm + '/' + yyyy;
	//$scope.paymentInformation.piFromDate = today;
	//$scope.paymentInformation.piToDate = today;

	$scope.resetForm = function() {
		$scope.paymentInformation.piFromDate = today;
		$scope.paymentInformation.piToDate = today;
		$scope.paymentInformation.supplierCode = "select";

	};

	$scope.paymentInformation.outAmount = 0;
	$scope.paymentInformation.outAmount1 = 0;
	$scope.paymentInformation.agent = 0;
	$scope.paymentInformation.totalAmount = 0;
	$scope.companyList = [];
	var formCodeID = $location.search().formCode;
	$http.get('app/usermaster/getCompanyList?formCode=' + 'F0257').success(function(datas) {

		$scope.companyList = datas;
		var foundItemDest = $filter('filter')($scope.companyList, {
			baseCompany: 1
		})[0];
		$scope.paymentInformation.companyCode = foundItemDest.id;

	}).error(function(datas) {
	});

	$scope.outStanding = [];
	$scope.$watch('paymentInformation.supplierCode', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			$scope.paymentInformation.outAmount = 0;
			$scope.paymentInformation.outAmount1 = 0;
			$scope.paymentInformation.agent = 0;
			$scope.paymentInformation.totalAmount = 0;


			$http.post('app/paymentInformation/outStanding?supplierCode=' + newValue + '&company=' + $scope.paymentInformation.companyCode).success(function(data) {
				$scope.outStanding = data.outStanding;
				if ($scope.outStanding.length != 0) {
					$scope.paymentInformation.outAmount = $scope.outStanding[0].outAmount;
					$scope.paymentInformation.agent = $scope.outStanding[1].outAmount;
					$scope.paymentInformation.outAmount1 = $scope.outStanding[2].outAmount;
					$scope.paymentInformation.totalAmount1 = $scope.paymentInformation.outAmount + $scope.paymentInformation.agent + $scope.paymentInformation.outAmount1;

					$scope.paymentInformation.totalAmount = $scope.paymentInformation.totalAmount1.toFixed(2);

					//                          if($scope.outStanding.length == 2){
					//                              $scope.paymentInformation.outAmount = $scope.outStanding[0].outAmount;
					//                              $scope.paymentInformation.outAmount1 = $scope.outStanding[1].outAmount;
					//                          }else{
					//                              if($scope.outStanding[0].outAcct == "TRADE CREDITORS")
					//                                  $scope.paymentInformation.outAmount1 = $scope.outStanding[0].outAmount;
					//                              else
					//                                  $scope.paymentInformation.outAmount = $scope.outStanding[0].outAmount;
					//                          }
					//                          if($scope.outStanding.length == 2){
					//                              
					//                              if($scope.outStanding[0].outAcct == "TRADE CREDITORS")
					//                                  $scope.paymentInformation.outAmount1 = $scope.outStanding[0].outAmount;
					//                                  //$scope.paymentInformation.outAmount = $scope.outStanding[1].outAmount;
					//
					//                              else  if($scope.outStanding[0].outAcct == "ADVANCE TO SUPPLIERS"){
					//                                  $scope.paymentInformation.outAmount = $scope.outStanding[0].outAmount;
					//                                  //$scope.paymentInformation.outAmount1 = $scope.outStanding[1].outAmount;
					//                                  
					//                              }
					////                              if($scope.outStanding[0].outAcct == "TRADE CREDITORS")
					////                                  $scope.paymentInformation.outAmount1 = $scope.outStanding[0].outAmount;
					////                              else
					////                                  $scope.paymentInformation.outAmount = $scope.outStanding[0].outAmount;
					//                          }else{
					//                              if($scope.outStanding[0].outAcct == "TRADE CREDITORS")
					//                                  $scope.paymentInformation.outAmount1 = $scope.outStanding[0].outAmount;
					//                              else
					//                                  $scope.paymentInformation.outAmount = $scope.outStanding[0].outAmount;
					//                          }
				}
			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});
		}
	});

	$scope.showPendingPaymentInformationList = function() {
		// console.log($scope.paymentInformation.piFromDate = $('#piFromDate').val());
		// console.log($scope.paymentInformation.piToDate = $('#piToDate').val());

		$scope.paymentInformation.piFromDate = $('#piFromDate').val();//'30/08/2004';
		$scope.paymentInformation.piToDate = $('#piToDate').val()//'30/10/2004';
		console.log($scope.paymentInformation.supplierCode);
		if ($scope.paymentInformation.companyCode != "") {
			$http.post('app/paymentInformation/showPendingPaymentInformationList', $scope.paymentInformation).success(function(data) {
				if (data.success == true) {
					console.log(data.lPaymentInformationList);
					$scope.rowCollection = data.lPaymentInformationList;
					for (var i = 0; i < $scope.rowCollection.length; i++) {
						if ($scope.rowCollection[i].dueDate == '01-01-0001')
							$scope.rowCollection[i].dueDate = '';
					};

				} else {
					logger.logError("Unable to fetch the data.Please try again later");
				}
				$scope.calculateTotalAmount();
			}).error(function(data) {
				console.log("data" + data);
			});

		}
		else {
			logger.logError("Please select company ");
		}

	};

	/**
	 * AED local amount for a Payment Information row, for ANY transaction currency.
	 *  - When the transaction currency IS AED, local == TC exactly (TC is already the AED
	 *    amount), so the TC and Local-AED columns always agree.
	 *  - Otherwise local AED = the BC amount being paid x the fixed AED peg 3.6725.
	 * Uses the literal 3.6725 (NOT a server-fetched rate), matching every other money page.
	 */
	$scope.piLocalAmtAed = function(tcVal, bcVal, currency) {
		var tc = parseFloat(tcVal);
		if (String(currency).toUpperCase().indexOf('AED') >= 0 && !isNaN(tc) && tc != 0) {
			return parseFloat(tc.toFixed(2));
		}
		var bc = parseFloat(bcVal);
		return parseFloat(((isNaN(bc) ? 0 : bc) * 3.6725).toFixed(2));
	};

	$scope.calculateBCAmount = function(rowData, payTCAmount) {
		// Cap TC to 2 decimals (covers paste of a 3+ decimal value). Typing up to
		// 2 decimals is left untouched so this doesn't fight the cursor on keyup.
		var tcStr = String(rowData.payTCAmount);
		var dotIdx = tcStr.indexOf('.');
		if (dotIdx >= 0 && tcStr.length - dotIdx - 1 > 2) {
			rowData.payTCAmount = parseFloat(rowData.payTCAmount).toFixed(2);
		}
		rowData.payAmount = parseFloat(rowData.payTCAmount) / parseFloat(rowData.exchangeRate);
		rowData.payAmount = rowData.payAmount.toFixed(2);
		// TC is the entered source -> set Local AED from it directly (3.6725).
		rowData.localAmountAed = $scope.piLocalAmtAed(rowData.payTCAmount, rowData.payAmount, rowData.currency);
		$scope.calculateTotalAmount();
	}

	$scope.calculateTCAmount = function(rowData, payBCAmount) {
		rowData.payTCAmount = parseFloat(rowData.payAmount) * parseFloat(rowData.exchangeRate);
		rowData.payTCAmount = rowData.payTCAmount.toFixed(2);
		// BC is the entered source -> set Local AED from it directly (3.6725).
		rowData.localAmountAed = $scope.piLocalAmtAed(rowData.payTCAmount, rowData.payAmount, rowData.currency);
		$scope.calculateTotalAmount();
	}

	$scope.SelectAll = function(isSelected) {
		if (isSelected) {
			$scope.isBreak = false;
			angular.forEach($scope.rowCollection, function(row, index) {
				if (!$scope.isBreak) {
					if (index == 0) {
						$scope.supplierName = row.supplierName;
					}
					if ($scope.supplierName == row.supplierName) {
						row.select = true;
						$scope.supplierName = row.supplierName;
						if (row.pendingAmount == row.bcAmount) {
							row.payTCAmount = row.tcAmount;
						//	row.payTCAmount = (row.bcAmount * row.exchangeRate).toFixed(2);
							row.payAmount = row.bcAmount;
						} else {
							row.payTCAmount = (row.pendingAmount * row.exchangeRate).toFixed(2);
							row.payAmount = row.pendingAmount;

						}
						row.localAmountAed = $scope.piLocalAmtAed(row.payTCAmount, row.payAmount, row.currency);
						$scope.calculateTotalAmount();
					} else {
						row.select = false;
						$scope.isBreak = true;
						logger.logError("System doesn't allow to select multiple supplier");
					}
				}
			});
		} else {
			angular.forEach($scope.rowCollection, function(row, index) {
				row.select = false;
			});
			$scope.calculateTotalAmount();
		}

	};



	$scope.checkMultiSupplier = function() {
		debugger;
		var iCounter = 0;
		angular.forEach($scope.rowCollection, function(row, index) {
			var check = row.select;
			if (check == true) {
				console.log(row);
				if (iCounter == 0) {
					iCounter++;
					$scope.supplierName = row.supplierName;
					if (row.pendingAmount == row.bcAmount) {
						console.log(row.payTCAmount);

						if (row.payTCAmount == 0) {

							row.payTCAmount = row.tcAmount;
							
							row.payAmount = row.bcAmount;
							//row.payTCAmount = (row.payAmount * row.exchangeRate).toFixed(2);
						} else {
							row.payTCAmount = row.payTCAmount;
							//row.payTCAmount = (row.payAmount * row.exchangeRate).toFixed(2);
							row.payAmount = row.payAmount;
						}
					} else {
						row.payTCAmount = (row.pendingAmount * row.exchangeRate).toFixed(2);
						;
						row.payAmount = row.pendingAmount;
					}
					row.localAmountAed = $scope.piLocalAmtAed(row.payTCAmount, row.payAmount, row.currency);

					$scope.calculateTotalAmount();
				} else {
					if ($scope.supplierName == row.supplierName) {
						$scope.supplierName = row.supplierName;

						if (row.payTCAmount == 0) {
							if (row.pendingAmount == row.bcAmount) {
								row.payTCAmount = row.tcAmount;
								row.payAmount = row.bcAmount;
							} else {
								row.payTCAmount = (row.pendingAmount * row.exchangeRate).toFixed(2);
								;
								row.payAmount = row.pendingAmount;
							}
						}
						else {
							row.payTCAmount = row.payTCAmount;
							row.payAmount = row.payAmount;
						}
						row.localAmountAed = $scope.piLocalAmtAed(row.payTCAmount, row.payAmount, row.currency);


						$scope.calculateTotalAmount();


					} else {
						row.select = false;
						logger.logError("System doesn't allow to select multiple supplier");
					}
				}
			} else {

			}
		});
		if (iCounter == 0) {
			$scope.totalTCAmount = 0.0;
			$scope.totalBCAmount = 0.0;
		}

	}
	$scope.calculateTotalAmount = function() {
		$scope.totalTCAmount = 0.0;
		$scope.totalBCAmount = 0.0;
		$scope.totalLocalAmount = 0.0;
		angular.forEach($scope.rowCollection, function(row, index) {
			var check = row.select;
			if (check == true) {
				$scope.totalTCAmount = $scope.totalTCAmount + parseFloat(row.payTCAmount);
				$scope.totalBCAmount = $scope.totalBCAmount + parseFloat(row.payAmount);
				$scope.totalLocalAmount = $scope.totalLocalAmount + parseFloat(row.localAmountAed);

			} else {

			}
		});
		$scope.totalBCAmount = ($scope.totalBCAmount).toFixed(2);
		$scope.totalTCAmount = ($scope.totalTCAmount).toFixed(2);
		$scope.totalLocalAmount = ($scope.totalLocalAmount).toFixed(2);

	}

	$scope.cancel = function() {
		$location.path("/transaction/paymentInformationList");
	}

	$scope.validateSelectedRow = function(selectedRowDatas) {
		$scope.isValidateSucess = true;
		angular.forEach(selectedRowDatas, function(row, index) {
			if ($scope.isValidateSucess) {
				if (row.payAmount == 0 || row.payAmount == "" || row.payAmount == null) {
					$scope.isValidateSucess = false;
				}
			}
		});
	};

	$scope.validateSelectedRowAmount = function(selectedRowDatas) {
		$scope.isValidateSucessAmount = true;
		angular.forEach(selectedRowDatas, function(row, index) {
			if ($scope.isValidateSucessAmount) {

				if (row.payAmount < 0 && row.pendingAmount < 0) {
					if (row.payAmount > row.pendingAmount) {
						$scope.isValidateSucessAmount = true;
					}
				} else if (row.payAmount > row.pendingAmount) {
					$scope.isValidateSucessAmount = false;
				}

			}
		});
	};
	$scope.viewdisable=false;
	$scope.savePaymentInformation = function(table) {
		$scope.viewdisable=true;
		debugger;
		$scope.tablerow = [];
		angular.forEach(table, function(row, index) {
			var check = row.select;
			if (check == true) {
				delete row['select'];
				$scope.tablerow.push(row);
			} else {

			}
		});
		console.log($scope.tablerow);
		if ($scope.tablerow.length > 0) {
			debugger;
			$scope.validateSelectedRow($scope.tablerow);
			$scope.validateSelectedRowAmount($scope.tablerow);
			if ($scope.isValidateSucess) {
				if ($scope.isValidateSucessAmount) {
					$('#savePOR').attr('disabled', true);
					$scope.approvedInvoiceList = [];
					var currencyNew = '';
					//var exchangeRateNew = '';
					var check = true;
					for (var i = 0; i < $scope.tablerow.length; i++) {
						if (currencyNew == '') {
							//exchangeRateNew = $scope.tablerow[i].exchangeRate;
							currencyNew = $scope.tablerow[i].currency;
						}
						else {
							if (currencyNew != $scope.tablerow[i].currency) {
								check = false;
							}
						}
					}
					if (check == true) {
						$http.post('app/paymentInformation/savePaymentInformation', $scope.tablerow).success(function(result) {
							if (result.success) {
								angular.forEach($scope.tablerow, function(row, index) {
									debugger;
									$scope.approvedInvoiceList.push(row.invoiceNo);
								});
								$scope.rowCollection = $scope.rowCollection.filter(function(obj) {
									return $scope.approvedInvoiceList.indexOf(obj.invoiceNo) === -1;
								});
								logger.logSuccess("Saved successfully!");
								$scope.viewdisable=false;
								$state.go('app.finance.transaction.paymentInformationList');
							} else {
								logger.logError("Unable to Save");
							}
						}).error(function(result) {
							console.log("data" + result);
						});
					} else {
						logger.logError("Allocating invoice(s) Currency should be same. Please select the same Currency");
						$scope.viewdisable=false;
					}
				} else {
					logger.logError("Excess amount entered for selected row!..");
					$scope.viewdisable=false;
				}
			} else {
				logger.logError("Please enter valid Amount for selected row...");
				$scope.viewdisable=false;
			}
		} else {
			logger.logError("Please Select Atleast one row!...");
			$scope.viewdisable=false;
		}

	};

	$scope.unallocatedAdvance = function() {
		//$state.go('app.finance.transaction.cashbankpayment.unallocated');
		$location.path("/transaction/cashbankpaymenthdr/unallocated");
	}



	$scope.paymentinformationexcel = function() {
		console.log("payment ")
		console.log()

		$http.post('app/paymentInformation/showPaymentInformationExcel', $scope.paymentInformation).success(function(data) {


			logger.logSuccess("Exported successfully.");
			$('#paymentexportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/PayementInformation.xlsx" download="PayementInformation.xlsx"></a>');
			$("#tbExcelExport").bind('click', function() {
			});
			$('#tbExcelExport').simulateClick('click');

		}).error(function(result) {
			logger.logError("Error Please Try Again");
		});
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


	}



});

app.controller('paymentOrderControllerEdit', function($scope, $window, $rootScope, $stateParams, $location, $http, logger, $log, ngDialog, $modal, $state, $controller, PIListService) {
	var paymentOrderNo = $stateParams.paymentOrderNo;
	console.log(paymentOrderNo);
	$http.get('app/paymentInformation/getPaymentOrderDetail?paymentOrderNo=' + paymentOrderNo).success(function(data) {
		$scope.outStanding = data.outStanding;
		$scope.paymentOrder = {
			paymentInformationNo: data.paymentInformationNo,
			paymentInformationDate: data.paymentInformationDate,
			supplierName: data.supplierName,
			lDetaillist: [],
			outAmount: 0,
			outAmount1: 0,
			agent: 0,
			totalAmount: 0,
			companyName: data.companyName,
			// Set when this POR came from a Cash/Bank Payment draft. Such a POR is
			// approved by that payment's own final approval, so Approve/Reject are
			// hidden here and a note is shown instead.
			draftNo: data.draftNo
		}
		if ($scope.outStanding.length != 0) {
			$scope.paymentOrder.outAmount = $scope.outStanding[0].outAmount;

			$scope.paymentOrder.agent = $scope.outStanding[1].outAmount;

			$scope.paymentOrder.outAmount1 = $scope.outStanding[2].outAmount;
			$scope.paymentOrder.totalAmount1 = $scope.paymentOrder.outAmount + $scope.paymentOrder.outAmount1 + $scope.paymentOrder.agent;
			$scope.paymentOrder.totalAmount = $scope.paymentOrder.totalAmount1.toFixed(2);

			//            if($scope.outStanding.length == 2){
			//                $scope.paymentOrder.outAmount = $scope.outStanding[0].outAmount;
			//               $scope.paymentOrder.outAmount1 = $scope.outStanding[1].outAmount;
			//            }else{
			//                if($scope.outStanding[0].outAcct == "TRADE CREDITORS")
			//                    $scope.paymentOrder.outAmount1 = $scope.outStanding[0].outAmount;
			//                else
			//                    $scope.paymentOrder.outAmount = $scope.outStanding[0].outAmount;
			//            }
		}

		$scope.paymentOrder.lDetaillist = data.lDetaillist;
		$scope.totalBCAmount = 0.0;
		$scope.totalTCAmount = 0.0;
		angular.forEach($scope.paymentOrder.lDetaillist, function(row, index) {
			$scope.totalBCAmount += row.payAmount;
			$scope.totalTCAmount += row.payTCAmount;
		});
		$scope.totalBCAmount = Math.floor($scope.totalBCAmount * 100) / 100;
		$scope.totalTCAmount = Math.floor($scope.totalTCAmount * 100) / 100;
	}).error(function(data) {
	});

	$scope.cancel = function() {
		$location.path("/transaction/paymentInformationList");
	}

	$scope.update = function(objpaymentOrder) {
		console.log(objpaymentOrder);
		$http.post('app/paymentInformation/updatePaymentInformation', objpaymentOrder).success(function(result) {
			if (result.success) {
				logger.logSuccess("updated successfully");
				$location.path("/transaction/paymentInformationList");
			} else {
				logger.logError("Unable to update");
			}
		}).error(function(result) {
			console.log("data" + result);
		});
	}

	$scope.calculateTCAmount = function(rowdata, detailList) {
		debugger;
		rowdata.payTCAmount = (rowdata.exchangeRate * ((isNaN(parseFloat(rowdata.payAmount, 10)) ? 0 : rowdata.payAmount))).toFixed(2);
		$scope.calculateTotalAmount(detailList);
	}

	$scope.calculateBCAmount = function(rowdata, detailList) {
		debugger;
		rowdata.payAmount = Math.floor(((isNaN(parseFloat(rowdata.payTCAmount, 10)) ? 0 : rowdata.payTCAmount) / parseFloat(rowdata.exchangeRate)) * 100) / 100;
		$scope.calculateTotalAmount(detailList);
	}

	$scope.calculateTotalAmount = function(detailList) {
		$scope.totalAmount = 0.0;
		angular.forEach($scope.paymentOrder.lDetaillist, function(row, index) {
			$scope.totalAmount += parseFloat(row.payAmount);
		});
	}
});

app.controller('paymentOrderControllerView', function($scope, $window, $rootScope, $stateParams, $location, $http, logger, $log, ngDialog, $modal, $state, $controller, PIListService, $injector, sharedProperties, toaster) 
		{
	var paymentOrderNo = $stateParams.paymentOrderNo;
	console.log(paymentOrderNo);
	$scope.outStanding = [];
	$http.get('app/paymentInformation/getPaymentOrderDetail?paymentOrderNo=' + paymentOrderNo).success(function(data) {
		debugger;
		$scope.outStanding = data.outStanding;
		console.log("$scope.outStanding")
		console.log($scope.outStanding)
		$scope.paymentOrder = {
			paymentOrderNo: data.paymentInformationNo,
			paymentOrderDate: data.paymentInformationDate,
			supplierName: data.supplierName,
			status: '',
			detailList: [],
			outAmount: 0,
			outAmount1: 0,
			agent: 0,
			totalAmount: 0,
			companyName: data.companyName,
			// Set when this POR came from a Cash/Bank Payment draft. Such a POR is
			// approved by that payment's own final approval, so Approve/Reject are
			// hidden here and a note is shown instead.
			draftNo: data.draftNo
		}
		if ($scope.outStanding.length != 0) {
			//            debugger;
			//            if($scope.outStanding.length == 2){
			//                $scope.paymentOrder.outAmount = $scope.outStanding[0].outAmount;
			//                $scope.paymentOrder.outAmount1 = $scope.outStanding[1].outAmount;
			//            }else{
			//   if($scope.outStanding[0].outAcct == "TRADE CREDITORS")
			$scope.paymentOrder.outAmount = $scope.outStanding[0].outAmount;
			$scope.paymentOrder.agent = $scope.outStanding[1].outAmount;
			$scope.paymentOrder.outAmount1 = $scope.outStanding[2].outAmount;
			$scope.paymentOrder.totalAmount1 = $scope.paymentOrder.outAmount + $scope.paymentOrder.outAmount1 + $scope.paymentOrder.agent;
			$scope.paymentOrder.totalAmount = $scope.paymentOrder.totalAmount1.toFixed(2);
			//                else
			//                    $scope.paymentOrder.outAmount = $scope.outStanding[0].outAmount;
			//            }
		}
		
		if ((data.approvedBy == null || data.approvedBy == undefined || data.approvedBy == '') && (data.rejectedBy == null || data.rejectedBy == undefined || data.rejectedBy == ''))
			$scope.paymentOrder.status = 'Pending';
		else if (data.rejectedBy != null && data.rejectedBy != undefined && data.rejectedBy != '') {
			$scope.paymentOrder.status = 'Rejected';
		} else {
			$scope.paymentOrder.status = 'Approved';
		}
		$scope.paymentOrder.detailList = data.lDetaillist;
		$scope.totalBCAmount = 0.0;
		$scope.totalTCAmount = 0.0;
		angular.forEach($scope.paymentOrder.detailList, function(row, index) {
			$scope.totalBCAmount += row.payAmount;
			$scope.totalTCAmount += row.payTCAmount;
		});

		var resArray = angular.copy($scope.paymentOrder.detailList, resArray);
		$scope.listTotalAmtGroupByCurr = resArray.reduce(function(res, obj) {
			if (!(obj.currency in res))
				res.__array.push(res[obj.currency] = obj);
			else {
				res[obj.currency].currency = obj.currency
				res[obj.currency].payAmount += Number(obj.payAmount);
				res[obj.currency].payTCAmount += Number(obj.payTCAmount)
				res[obj.currency].localAmountAed += Number(obj.localAmountAed)

			}
			return res;
		}, { __array: [] }).__array
			.sort(function(a, b) {
				debugger;
				return b.payAmount - a.payAmount;
			});

		angular.forEach($scope.listTotalAmtGroupByCurr, function(row, index) {
			row.payAmount = row.payAmount.toFixed(2);
			row.payTCAmount = row.payTCAmount.toFixed(2);
			row.localAmountAed = row.localAmountAed.toFixed(2);

		});

		console.log($scope.listTotalAmtGroupByCurr);

		// $scope.totalBCAmount = Math.floor($scope.totalBCAmount*100)/100;
		//$scope.totalTCAmount = Math.floor($scope.totalTCAmount*100)/100;

	}).error(function(data) {
	});





	$scope.close = function() {
		//		$location.path("/transaction/paymentInformationList");
		$state.go('app.finance.transaction.paymentInformationList');
	}

	$scope.approvePaymentInformation = function(paymentOrderNo) {
		$scope.approvedData = [];
		$scope.approvedData.push(paymentOrderNo);
		if ($scope.approvedData.length > 0) {
			$http.get('app/paymentInformation/approvePaymentInformation?approvedList=' + $scope.approvedData).success(function(data) {
				debugger;
				if (data.success == true) {
					logger.logSuccess("Approved successfully!");
					$location.path("/transaction/paymentInformationList");
				} else {
					logger.logError("Failed to Approve");
				}
			}).error(function(data) {
				console.log("data" + data);
			});
		} else {
			logger.logError("Please select atleast one row to approve !..");
		}
	}

	$scope.rejectPaymentInformation = function(paymentOrderNo) {
		$scope.rejectedData = [];
		$scope.rejectedData.push(paymentOrderNo);

		if ($scope.rejectedData.length > 0) {
			$http.get('app/paymentInformation/rejectPaymentInformation?rejectList=' + $scope.rejectedData).success(function(data) {
				debugger;
				if (data.success == true) {
					logger.logSuccess("Rejected successfully!");
					$state.go('app.finance.transaction.paymentInformationList');
					angular.forEach($scope.displayedCollection, function(row, index) {
						row.select = false;
					});
				} else {
					logger.logError("Failed to Reject");
				}
			}).error(function(data) {
				console.log("data" + data);
			});
		} else {
			logger.logError("Please select atleast one row to approve !..");
		}
	}

	$scope.printPaymentInfoDiv = function(paymentOrderNo) {
		var url = 'app/paymentInformation/print?paymentOrderNo=' + paymentOrderNo;
		var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
		wnd.print();

	}

	$scope.showPINDetails = function(value) {
		ngDialog.close();
		$rootScope.pinNo = value;
		if ($rootScope.pinNo.includes("PIN")) {

			$scope.showPINDetailsPopUp($scope, $http, ngDialog, logger, $injector, sharedProperties, $stateParams, toaster, $rootScope);

		} else if ($rootScope.pinNo.includes("PIA")) {

			$scope.showPINPAPDetailsPopUp($scope, $http, ngDialog, logger, $injector, sharedProperties, $stateParams, toaster, $rootScope);

		}
		//		 else if ($rootScope.pinNo.includes("PCN")) {
		//
		//			$scope.showCreditDetailsPopUp($scope, $http, ngDialog, logger, $injector, sharedProperties, $stateParams, toaster, $rootScope);
		//		}

	};

	$scope.showPINDetailsPopUp = function($scope, $http, ngDialog, logger, $injector, sharedProperties, $stateParams, toaster, $rootScope) {
		debugger;
		ngDialog.open({
			scope: $scope,
			template: 'views/finance/transaction/pinDtlsPopUp',
			controller: $controller('pinDtlsPopUpCtrl', {
				$scope: $scope,
				$http: $http,
				ngDialog: ngDialog,
				logger: logger,
				$injector: $injector,
				sharedProperties: sharedProperties,
				toaster: toaster,
				$rootScope: $rootScope
			}),
			className: 'ngdialog-theme-plain',
			showClose: false,
			closeByDocument: false,
			closeByEscape: false
		});
	};

	$scope.showPINPAPDetailsPopUp = function($scope, $http, ngDialog, logger, $injector, sharedProperties, $stateParams, toaster, $rootScope) {
		debugger;
		ngDialog.open({
			scope: $scope,
			template: 'views/finance/transaction/pinPapDtlsPopUp',
			controller: $controller('pinDtlsPopUpCtrl', {
				$scope: $scope,
				$http: $http,
				ngDialog: ngDialog,
				logger: logger,
				$injector: $injector,
				sharedProperties: sharedProperties,
				toaster: toaster,
				$rootScope: $rootScope
			}),
			className: 'ngdialog-theme-plain',
			showClose: false,
			closeByDocument: false,
			closeByEscape: false
		});
	};

	//	$scope.showCreditDetailsPopUp = function($scope, $http, ngDialog, logger, $injector, sharedProperties, $stateParams, toaster, $rootScope) {
	//		debugger;
	//		ngDialog.open({
	//			scope: $scope,
	//			template: 'views/finance/transaction/pinCreditDtlsPopUp',
	//			controller: $controller('pinDtlsPopUpCtrl', {
	//				$scope: $scope,
	//				$http: $http,
	//				ngDialog: ngDialog,
	//				logger: logger,
	//				$injector: $injector,
	//				sharedProperties: sharedProperties,
	//				toaster: toaster,
	//				$rootScope: $rootScope
	//			}),
	//			className: 'ngdialog-theme-plain',
	//			showClose: false,
	//			closeByDocument: false,
	//			closeByEscape: false
	//		});
	//	};


	$scope.cancel = function() {

		ngDialog.close();

	}

	//    $scope.showPINPIADetails = function(value){
	//        $rootScope.PINPIA = value;
	//        if(value.includes("PIA")){
	//            $scope.isAdd = false;
	//            window.open("#/controlscreen/voyageProvisonalAllocationView/" + value, '_blank');
	//        }else if(value.includes("PCN")){
	//            window.open("#/transaction/purchasecreditNotelist/view?purchasecreditCode=" + value, '_blank');
	//        }
	//        else{
	//            $scope.isAdd = false;
	//            window.open("#/invoice/purchaseinvoice/PurchaseInvoiceView/" + value, '_blank');
	//        }
	//        };

	//excel

	$scope.excel = function(paymentOrderNo) {
		console.log("payement order from jspr")
		console.log(paymentOrderNo)

		$http.post('app/paymentInformation/generateExcel?paymentOrderNo=' + paymentOrderNo).success(function(response) {



			$('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/PayementInformation.xlsx" download="PayementInformation.xlsx"></a>');
			$("#tbExcelExport").bind('click', function() {
			});
			$('#tbExcelExport').simulateClick('click');

		}).error(function(result) {
			logger.logError("Error Please Try Again");
		});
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


	}
	//excel

});

app.controller('pinDtlsPopUpCtrl', function($scope, $state, $http, $location, sharedProperties, toaster, $injector, logger, ngDialog, $rootScope, $controller, $stateParams, $window) {

	console.log($rootScope.pinNo);

	if ($rootScope.pinNo.includes("PIN")) {
		var purchaseInvoiceNo1;
		purchaseInvoiceNo1 = $rootScope.pinNo;
		$http.get('app/purchaseinvoice/getViewData?purInvNo=' + purchaseInvoiceNo1).success(function(data) {
			$scope.purchaseInvoiceData = data;
			console.log($scope.purchaseInvoiceData);
			$scope.purchaseInvoiceData = data;
			console.log($scope.purchaseInvoiceData);

		}).error(function(data) {
		});
	} else if ($rootScope.pinNo.includes("PIA")) {

		var disbursementNo = $rootScope.pinNo;
		console.log(disbursementNo);
		debugger;
		if (disbursementNo == undefined || disbursementNo == null || disbursementNo == "") {
			logger.logError("Please try again later.");
		} else {
			debugger;
			$http.get('app/paymentInformation/getViewData?disbursementNo=' + disbursementNo).success(function(data) {
				debugger;
				$scope.purchaseInvoiceData = data;
				$scope.puchaseInvoiceDateView = $scope.purchaseInvoiceData.puchaseInvoiceDate;
				$scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
			}).error(function(data) {
				logger.logError("Please try again later.");
			});

		}
	}
	//	else if ($rootScope.pinNo.includes("PCN")) {
	//
	//		var creditNo = $rootScope.pinNo;
	//
	//		if (creditNo == undefined || creditNo == null || creditNo == "") {
	//			logger.logError("Please try again later.");
	//		} else {
	//			debugger;
	//			$http.get('app/creditNote/getCreditNoteForView?creditCode=' + creditNo).success(function(data) {
	//				debugger;
	//				$scope.creditnoteAcctData = data;
	//
	//				$scope.totalAmountCalculation($scope.creditnoteAcctData.credittables);
	//			}).error(function(data) {
	//				logger.logError("Please try again later.");
	//			});
	//
	//		}
	//	}

	$scope.calculateTotalAmount = function(purchanceInvoiceDetail) {
		var totalBCAmount = 0.0, totalTCAmount = 0.0;
		angular.forEach(purchanceInvoiceDetail, function(row, index) {
			totalBCAmount = totalBCAmount + parseFloat(row.bcAmount);
			totalTCAmount = totalTCAmount + parseFloat(row.tcAmount);
		});
		$scope.totalTCAmount = totalTCAmount.toFixed(2);
		$scope.totalBCAmount = totalBCAmount.toFixed(2);
	};

	//	$scope.totalAmountCalculation = function(credittables) {
	//		var bcAmt = 0, tcAmt = 0;
	//		angular.forEach(credittables, function(row, index) {
	//			bcAmt = bcAmt + parseFloat(row.bcamount);
	//			tcAmt = tcAmt + parseFloat(row.tcamount);
	//			$scope.creditnoteAcctData.totalBCAmount = bcAmt.toFixed(2);
	//			$scope.creditnoteAcctData.totalTCAmount = tcAmt.toFixed(2);
	//
	//		});
	//
	//	}

	$scope.print = function(InvoiceNo) {
		var url = 'app/disbursementinvoice/print?invoiceNo=' + InvoiceNo;
		var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
		wnd.print();
	};

	$scope.printPurchaseInvoice = function(puchaseInvoiceNo) {
		var url = 'app/purchaseinvoice/print?purInvNo=' + puchaseInvoiceNo;
		var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
		wnd.print();
	}

	//	$scope.printDiv = function(creditCode) {
	//		var url = 'app/creditNote/print?creditCode=' + creditCode;
	//		var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
	//		wnd.print();
	//
	//	}

	$scope.close = function() {

		ngDialog.close();
		$state.reload();

	}

	$scope.cancel = function() {

		ngDialog.close();
		$state.reload();

	}

});



app.service("PIListService", function($http, $q) {
	this.getSupplierList = function() {
		var supplierList = $q.defer();
		$http.get('app/paymentInformation/getSupplierList').success(function(data) {

			supplierList.resolve(data);

		}).error(function(data) {

			supplierList.reject("Failed to get Supplier List");

		});
		return supplierList.promise;
	}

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

