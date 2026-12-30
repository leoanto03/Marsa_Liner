app.controller('safeenGeneralSinInvoiceDraftController', function($scope, $rootScope, $http, $location, logger, utilsService, $state, $window, ngDialog, $modal, $controller) {

	$scope.offsetCount = 0;
	$scope.limitCount = 100;
	$scope.rowCollection = [];
	$scope.displayedCollection = [];
	$scope.vesselList = [];
	$scope.customerList = [];
	$scope.voyageList = [];
	$scope.portList = [];
	$scope.itemsByPage = 150;
	$scope.showEmptyLabel = false;


	$scope.getDraftList = function() {
		var url = 'app/safeenInvoice/generalInvoicedraftSINlist?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
		$http.get(url).success(function(data) {
			$scope.rowCollection = $scope.rowCollection.concat(data.generalInvoiceDraftList);
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
	};

	$scope.getDraftList();

	$scope.editRow = function(InvoiceNo) {
		$location.path('/invoice/safeenGenaralinvoiceadd/' + InvoiceNo);
	};







	$scope.cancel = function() {
		$location.path("/invoice/safeenSINinvoiceview");
	};

});

'use strict';
app.controller('safeenGeneralSinInvoiceController', function($scope, $stateParams, $rootScope, $http, $location, logger, utilsService, $state, $window, ngDialog, $modal, $controller) {

	$scope.offsetCount = 0;
	$scope.limitCount = 100;
	$scope.rowCollection = [];
	$scope.displayedCollection = [];
	$scope.vesselList = [];
	$scope.customerList = [];
	$scope.voyageList = [];
	$scope.portList = [];
	$scope.itemsByPage = 150;
	$scope.showEmptyLabel = false;
	$scope.FusrId = $("#userId").val();
	$scope.invView = {
		selAll: false
	}
	$scope.safeenInvoice = {
		//vesselid: '',
		vessel: '',
		voyageCode: '',
		pol: '',
		pod: '',
		//quationNo: '',
		mloCode: '',
		invoiceNo: '',
		//invoiceDate: '',
		//sectorId: ''
	};
	
	 $scope.reset=function(){
        $scope.safeenInvoice.vessel='';
        $scope.safeenInvoice.voyageCode='';
        $scope.safeenInvoice.pol='';
        $scope.safeenInvoice.pod='';
       
        
    }
	$scope.viewInvoiceHeaderDtl = [{
		slNo: '',
		accountHead: '',
		amountaed: '',
		amountusd: '',
	}];

	$scope.vesselObj = new Object();
	$scope.fileName = "";
	/*$scope.add = function() {
		$state.go('app.finance.invoice.invoiceadd');
	}*/

	$scope.draftView = function() {
		$state.go('app.finance.invoice.safeenSINInvoiceDraft');
	}
	
	$scope.generalInvoicedraftView = function() {
		$state.go('app.finance.invoice.safeenGeneralSinInvoiceDraft');
	}
	
	$scope.cnView = function() {
		$state.go('app.finance.invoice.safeenSINInvoiceCnList');
	}
	$scope.cancel = function() {
		$location.path("/invoice/safeenSINinvoiceview");
	};
	$scope.close = function() {
		$location.path("/invoice/safeenSINinvoiceview");
	};
	
	$scope.getDraftList = function() {
		var url = 'app/safeenInvoice/invoiceGeneralInvoiceSINlist?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
		$http.get(url).success(function(data) {
			angular.forEach(data.generalInvoiceListBena, function(row, index) {
				data.generalInvoiceListBena[index].printList = "both";

			});
			$scope.rowCollection = $scope.rowCollection.concat(data.generalInvoiceListBena);
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
	};

	$scope.getDraftList();
	
	
	$scope.view = function(invoiceno) {
		$state.go('app.finance.invoice.safeenGeneralInvoiceSinView', ({
			'invoiceNo': invoiceno
		}));
	}

	$scope.viewList = function() {
		if ($stateParams.invoiceNo != null && $stateParams.invoiceNo != undefined && $stateParams.invoiceNo != '') {
			var invoiceNo = $stateParams.invoiceNo;
			$http.get('app/safeenInvoice/safeenGeneralInvoiceSINView?invoiceNo=' + invoiceNo).success(function(data) {
				console.log(data);
				if (data.success == true) {
					$scope.safeenInvoice = data.generalInvoiceViewBean;
					$scope.viewInvoiceHeaderDtl = data.generalInvoiceViewBean;
					$scope.safeenInvoice.invoiceDraftDetailList=$scope.viewInvoiceHeaderDtl.generalInvoiceDetailList;
					
					
					/*$scope.invoiceDraftDetailList[0].slNo = 0;
					angular.forEach($scope.viewInvoiceHeaderDtl, function(row, index) {
						console.log("HI = " + index);
						$scope.invoiceDraftDetailList[index].slNo = index + 1;
					});*/
				} else {
					logger.logError("Error Please Try Again");
				}
			});
		}
	};
	$scope.viewList();
	$scope.safeenSync = function() {
		var url = 'app/safeenInvoice/syncSINList';

		$http.get(url).success(function(data) {
			console.log(data);
			if (data.success == true) {
				logger.logSuccess("Sync Successfully!...");
			} else {
				logger.logError("Sync Failed...");
			}
		});
	};

	$http.get('app/safeenInvoice/getVesselList').success(function(datas) {
		$scope.vesselphcList = datas;
	}).error(function(datas) {
	});
	
	$scope.$watch('invoiceViewHeader.vessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined && newValue!=null) {
            $scope.voyageList = [];
            $http.get('app/safeenInvoice/voyageList?vesselCode=' + newValue).success(function(datas) {
                if (datas.length > 0) {
                    $scope.voyageList = datas;
                }
            }).error(function(data) {
            });
        }
    });
    
    $scope.$watch('invoiceViewHeader.voyageCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined && newValue!=null) {
            $scope.portList = [];
            $http.get('app/safeenInvoice/portList?voyage=' + newValue).success(function(datas) {
                if (datas.length > 0) {
                    $scope.poltList = datas;
                    $scope.podtList = datas;
                }
            }).error(function(data) {
            });
        }
    });
    
	$scope.searchInvoiceDtl = function() {

		if ($scope.invoiceViewHeader.vessel != undefined && $scope.invoiceViewHeader.vessel != '') {
			if ($scope.invoiceViewHeader.voyageCode != undefined && $scope.invoiceViewHeader.voyageCode != '') {
				$scope.invoiceViewHeader.params = `${$scope.invoiceViewHeader.vessel}+,+${$scope.invoiceViewHeader.voyageCode}`;
				$http.post('app/safeenInvoice/searchPHCInvoiceDtl?params=' + $scope.invoiceViewHeader.params).success(function(data) {
					$scope.rowCollection = data.viewList;
					angular.forEach(data.detailsBean, function(row, index) {
						data.detailsBean[index].printList = "both";

					});


				})
			} else {
				logger.logError("Please Select Voayge!..")
			}
		} else {
			logger.logError("Please Select Vessel!..")
		}
	};
	
	$scope.exportExcel = function() {

		if ($scope.invoiceViewHeader.vessel != undefined && $scope.invoiceViewHeader.vessel != '') {
			if ($scope.invoiceViewHeader.voyageCode != undefined && $scope.invoiceViewHeader.voyageCode != '') {
				$scope.invoiceViewHeader.params = `${$scope.invoiceViewHeader.vessel}+,+${$scope.invoiceViewHeader.voyageCode}`;
				$http.post('app/safeenInvoice/ExportExcel?params=' + $scope.invoiceViewHeader.params).success(function(data) {
					//$scope.rowCollection = data.viewList;
					if (data) {
						debugger;
						$("#exportXl").bind('click', function() {
						});
						$('#exportXl').simulateClick('click');
						logger.logSuccess("Exported successfully!");
					} else {
						logger.logError("Failed to export");
					}


				})
			} else {
				logger.logError("Please Select Voayge!..")
			}
		} else {
			logger.logError("Please Select Vessel!..")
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



	$scope.clickInvoiceFunction = function(printinvoicevalue, selection, index) {
		console.log(printinvoicevalue);
		$scope.printInvoice(printinvoicevalue, selection, index);
	}

	$scope.printInvoice = function(printinvoicevalue, selection, index) {
		if (utilsService.isUndefinedOrNull(selection)) {
			logger.logError("Please select Drop down");
		} else if (utilsService.isUndefinedOrNull(printinvoicevalue)) {
			logger.logError("Please Enter Invoice Number");
		} else {
			console.log("Invoice view Print");
			var url = 'app/safeenInvoice/printGIN?invoiceno=' + printinvoicevalue + '&selectedDropDown=' + selection;
			var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
			wnd.print();
		}

	};



	/* Delete Invoice */

	$scope.deleteRow = function(invoiceNo, index) {
		// ngDialog.close();
		ngDialog.open({
			template: 'invoiceDeleteModal',
			scope: $scope,
			controller: $controller('invoiceDeleteCtrl', {
				$scope: $scope,
				data: {
					"phcInvoiceNo": invoiceNo,
					"index": index
				}
			})
		});
	};

});


app.controller('safeenGeneralSinInvoiceAddController', function($scope, $stateParams, $rootScope, $http, $location, logger, utilsService, $state, $window, ngDialog, $modal, $controller) {
	$scope.polList = [];


	$scope.safeenInvoice = {
		vesselid: '',
		blno: '',
		invoicedate: '',
		sailingdate:'',
		companycode: '',
		voyage: '',
		invoiceNo: '',
		pol: '',
		pod: '',
		customer: '',
		payercode: '',
		currency: '',
		exchangerate: '',
		servicename: '',
		quotation: '',
		invoiceDraftDetailList: [],
		totbcAmount: '',
		tottcAmount: '',


	}
	$scope.cancel = function() {
		$location.path("/invoice/safeenGeneralSinInvoiceDraft");
	};
	
	$scope.close = function() {
		$location.path("/invoice/safeenSINinvoiceview");
	};


	$scope.safeenInvoice.invoiceDraftDetailList = [{
		row: []
	}];

	$scope.addRown = function(invoiceDraftDetailList) {
		var len = invoiceDraftDetailList.length;
		var table = {
			slNo: '',
			dtlpol: '',
			dtlpod: '',
			conatainername: '',
			rate: '',
			qty: '',
			exchangerate: '',
			tcAmount: '',
			bcAmount: ''


		};
		table = len + 1;
		invoiceDraftDetailList.push(table);
	};

	$scope.removeRow = function(invoiceDraftDetailList) {
		$scope.tablerow = [];
		angular.forEach(invoiceDraftDetailList, function(row, index) {
			var check = row.select;

			if (check == undefined || check == "") {
				$scope.tablerow.push(row);
			} else {

			}
		});
		$scope.safeenInvoice.invoiceDraftDetailList = $scope.tablerow;
	};


	var InvoiceNo = $stateParams.InvoiceNo;


	$scope.getEdit = function(sInvoiceNo) {
		$http.post('app/safeenInvoice/editDraftGeneralInvoiceDetails', sInvoiceNo).success(function(datas) {
			$scope.safeenInvoiceData = datas.generalInvoiceDraftBean;

			$scope.safeenInvoice.blno = $scope.safeenInvoiceData[0].blno;
			$scope.safeenInvoice.invoiceNo = $scope.safeenInvoiceData[0].invoiceNo;
			$scope.safeenInvoice.companycode = $scope.safeenInvoiceData[0].companycode;
			$scope.safeenInvoice.currency = $scope.safeenInvoiceData[0].currency;
			$scope.safeenInvoice.invoicedate = $scope.safeenInvoiceData[0].invoicedate;
			$scope.safeenInvoice.blno = $scope.safeenInvoiceData[0].blno;
			$scope.safeenInvoice.sailingdate = $scope.safeenInvoiceData[0].sailingdate;
			$scope.safeenInvoice.pod = $scope.safeenInvoiceData[0].pod;
			$scope.safeenInvoice.pol = $scope.safeenInvoiceData[0].pol;
			$scope.safeenInvoice.voyage = $scope.safeenInvoiceData[0].voyage;
			$scope.safeenInvoice.vesselid = $scope.safeenInvoiceData[0].vesselid;
			$scope.safeenInvoice.payercode = $scope.safeenInvoiceData[0].payercode;
			$scope.safeenInvoice.sector = $scope.safeenInvoiceData[0].sector;
			$scope.safeenInvoice.subject = $scope.safeenInvoiceData[0].subject;
			$scope.safeenInvoice.tues20 = $scope.safeenInvoiceData[0].tues20;
			$scope.safeenInvoice.tues40 = $scope.safeenInvoiceData[0].tues40;
			//$scope.safeenInvoice.exchangerate = $scope.safeenInvoiceData[0].exchangerate;
			$scope.safeenInvoice.customer = $scope.safeenInvoiceData[0].customer;
			//$scope.safeenInvoice.currency = $scope.safeenInvoiceData[0].currency;
			$scope.safeenInvoice.invoiceDraftDetailList = $scope.safeenInvoiceData[0].generalInvoiceDetailList;
			$scope.exRate = angular.copy($scope.safeenInvoice.exchangerate);

			angular.forEach($scope.safeenInvoice.invoiceDraftDetailList, function(row, index) {
				row.tcamount = (parseFloat(row.bcamount) * parseFloat(row.exchangerate)).toFixed(2);
			});

			$scope.safeenInvoice.totbcAmount = $scope.safeenInvoiceData[0].bcamount;
			$scope.safeenInvoice.tottcAmount = $scope.safeenInvoiceData[0].tcamount;

			//$scope.calculateTotalAmount($scope.safeenInvoice.invoiceDraftDetailList);

		}).error(function(data) {

		});
	}
	$scope.getEdit(InvoiceNo);
	
	$scope.$watch('safeenInvoice.payercode', function(newValue, oldValue) {

		$http.get('app/commonUtility/getPayerCurrency?payerid=' + $scope.safeenInvoice.payercode).success(function(data) {

			debugger;
			$scope.safeenInvoice.currency = data.currencyCode;

		}).error(function(data) {
		});

	})

	/*$scope.$watch('safeenInvoice.currency', function(newValue, oldValue) {

		$http.get('app/commonUtility/getExchangeRateWithCurrencyByMaxDate?currencyCode=' + $scope.safeenInvoice.currency).success(function(data) {

			debugger;
			$scope.safeenInvoice.exchangerate = data.exchangeRate;
			$scope.safeenInvoice.invoiceDraftDetailList[0].exchangerate = data.exchangeRate;
			$scope.exRate = angular.copy($scope.safeenInvoice.exchangerate);

			angular.forEach($scope.safeenInvoice.invoiceDraftDetailList, function(row, index) {
				row.exchangerate = data.exchangeRate;
				row.tcAmount = (parseFloat(row.bcAmount) * parseFloat(row.exchangerate)).toFixed(2);
			});

			$scope.safeenInvoice.totbcAmount = $scope.safeenInvoiceData[0].totbcAmount;
			$scope.safeenInvoice.tottcAmount = $scope.safeenInvoiceData[0].tottcAmount;

			$scope.calculateTotalAmount($scope.safeenInvoice.invoiceDraftDetailList);

		}).error(function(data) {
		});

	})*/
	
	$scope.$watch('safeenInvoice.currency', function(newValue, oldValue) {

		$http.get('app/commonUtility/getExchangeRateWithCurrencyBySailingDate?currencyCode=' + $scope.safeenInvoice.currency + '&sailingDate=' + $scope.safeenInvoice.invoicedate).success(function(data) {

			debugger;
			$scope.safeenInvoice.exchangerate = data.exchangeRate;
			$scope.safeenInvoice.invoiceDraftDetailList[0].exchangerate = data.exchangeRate;
			$scope.exRate = angular.copy($scope.safeenInvoice.exchangerate);

			angular.forEach($scope.safeenInvoice.invoiceDraftDetailList, function(row, index) {
				row.exchangerate = data.exchangeRate;
				row.tcamount = (parseFloat(row.bcamount) * parseFloat(row.exchangerate)).toFixed(2);
			});

			$scope.safeenInvoice.totbcAmount = $scope.safeenInvoiceData[0].bcamount;
			$scope.safeenInvoice.tottcAmount = $scope.safeenInvoiceData[0].tottcAmount;

			$scope.calculateTotalAmount($scope.safeenInvoice.invoiceDraftDetailList);

		}).error(function(data) {
		});

	})
	$scope.$watch('safeenInvoice.invoicedate', function(newValue, oldValue) {

		$http.get('app/commonUtility/getExchangeRateWithCurrencyBySailingDate?currencyCode=' + $scope.safeenInvoice.currency + '&sailingDate=' + $scope.safeenInvoice.invoicedate).success(function(data) {

			debugger;
			$scope.safeenInvoice.exchangerate = data.exchangeRate;
			$scope.safeenInvoice.invoiceDraftDetailList[0].exchangerate = data.exchangeRate;
			$scope.exRate = angular.copy($scope.safeenInvoice.exchangerate);

			angular.forEach($scope.safeenInvoice.invoiceDraftDetailList, function(row, index) {
				row.exchangerate = data.exchangeRate;
				row.tcamount = (parseFloat(row.bcamount) * parseFloat(row.exchangerate)).toFixed(2);
			});

			$scope.safeenInvoice.totbcAmount = $scope.safeenInvoiceData[0].bcamount;
			$scope.safeenInvoice.tottcAmount = $scope.safeenInvoiceData[0].tottcAmount;

			$scope.calculateTotalAmount($scope.safeenInvoice.invoiceDraftDetailList);

		}).error(function(data) {
		});

	})


	$scope.onSubmit = function() {
		console.log("on save");
		var InvoiceNo = $stateParams.InvoiceNo;
		$scope.safeenInvoice.invoiceNo = InvoiceNo;
		if ($scope.safeenInvoice.payercode != null && $scope.safeenInvoice.payercode != undefined && $scope.safeenInvoice.payercode != '') {
			$http.post('app/safeenInvoice/generalInvoiceSINApprove', $scope.safeenInvoice).success(function(result) {
				if (result.success == true) {
					logger.logSuccess("Saved Successfully");
					$location.path("/invoice/safeenGeneralSinInvoiceDraft");
				} else {
					logger.logError(result.message);
				}
			}).error(function(result) {
			});
		} else {
			logger.logError("payer is empty.payer not linked with customer");
		}

	}

	$scope.exchagerateGIhdr = function(currency, exchangeRate, index) {
		debugger;
		if (exchangeRate > 0) {
			angular.forEach($scope.safeenInvoice.invoiceDraftDetailList, function(giRow, giIndex) {

				if ((currency != undefined && currency != null && currency != '')) {

					$http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode=' + currency).success(function(data) {
						debugger;
					
						var fromCurrency = data.fromCurrency;
						var toCurrency = data.toCurrency;

						if (parseFloat(exchangeRate) < fromCurrency || parseFloat(exchangeRate) > toCurrency) {
							logger.logError("Please Enter Exchange Rate Between " + fromCurrency + " and " + toCurrency);
							giRow.exchangerate = $scope.exRate;
							var tcAmt = Math.round(((isNaN(parseFloat(giRow.bcAmount, 10)) ? 0 : giRow.bcAmount) * parseFloat(giRow.exchangerate)) * 100) / 100;
								giRow.tcamount = isNaN(tcAmt) ? 0 : tcAmt.toFixed(2);
						} else {


							debugger;
							if (giIndex == index) {
								var tcAmt = Math.round(((isNaN(parseFloat(giRow.bcAmount, 10)) ? 0 : giRow.bcAmount) * parseFloat(exchangeRate)) * 100) / 100;
								giRow.tcamount = isNaN(tcAmt) ? 0 : tcAmt.toFixed(2);

							}

						}

					//	$scope.calculateTotalAmount($scope.safeenInvoice.invoiceDraftDetailList);
					}).error(function(data) {
					});
				} else {
					giRow.exchangerate = 0;
				}
			});

		}
	}

	$scope.calculateTotalAmount = function(tables) {
		debugger;
		var TotalBCamount = 0.0, TotalTCamount = 0.0;
		angular.forEach(tables, function(row, index) {
			/// TotalBCamount = (parseFloat(TotalBCamount) + parseFloat(row.bcAmount)).toFixed(2);
			TotalTCamount = (parseFloat(TotalTCamount) + parseFloat(row.tcamount)).toFixed(2);

		});
		if (TotalBCamount == 'NaN' || TotalTCamount == 'NaN') {
			if (TotalBCamount == 'NaN') {
				$scope.safeenInvoice.tottcAmount = 0.0;
			}
			if (TotalTCamount == 'NaN') {
				$scope.safeenInvoice.tottcAmount = 0.0;
			}
		}
		else {
			$scope.safeenInvoice.tottcAmount = TotalTCamount;

		}
	};



	$scope.vesselist = [];
	$scope.voyageList = [];
	$scope.getvessel = function() {
		$http.get('app/commonUtility/getVesselList').success(function(datas) {
			$scope.vesselList = datas;
		});
	}
	$scope.getvessel();
	$scope.$watch('safeenInvoice.vesselid', function(newValue, oldValue) {

		$http.get('app/commonUtility/voyageList?vesselCode=' + newValue).success(function(data) {
			$scope.voyageList = data;
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});

	});


	/*$scope.$watch('safeenInvoice.invoicedate', function(newValue, oldValue) {

		$http.get('app/safeenInvoice/getExchangeRateWithDate?date=' + newValue).success(function(data) {
			angular.forEach($scope.safeenInvoice.invoiceDraftDetailList, function(giRow, giIndex) {
				giRow.exchangerate = data.exchangerate;
				var tcAmt = Math.round(((isNaN(parseFloat(giRow.bcAmount, 10)) ? 0 : giRow.bcAmount) * parseFloat(giRow.exchangerate)) * 100) / 100;
				giRow.tcAmount = isNaN(tcAmt) ? 0 : tcAmt.toFixed(2);
			});

			$scope.calculateTotalAmount($scope.safeenInvoice.invoiceDraftDetailList);

		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});

	});*/


	$http.get('app/commonUtility/getSupplierList').success(function(datas) {
		$scope.supplierList = datas;
	}).error(function(datas) {
	});

	$http.get('app/commonUtility/getSectorList').success(function(datas) {
		$scope.sectorList = datas;
	}).error(function(datas) {
	});

	$http.get('app/commonUtility/getEmployeeList').success(function(datas) {
		$scope.employeeList = datas;
	}).error(function(datas) {
	});

	$http.get('app/commonUtility/getPortList').success(function(datas) {
		$scope.portList = datas;
	}).error(function(datas) {
	});

	$http.get('app/commonUtility/getPortList').success(function(datas) {
		$scope.polList = datas;
	});

	/*$http.get('app/invoice/exrate/getPayerList').success(function(datas) {
		$scope.payerList = datas;
	}).error(function(datas) {
	});*/
	
	$http.get('app/safeenInvoice/getPayerList').success(function(datas) {
		$scope.payerList = datas;
	}).error(function(datas) {
	});


	$http.get('app/safeenInvoice/getCustomerList').success(function(datas) {
		$scope.customerList = datas;
	}).error(function(datas) {
	});

});
