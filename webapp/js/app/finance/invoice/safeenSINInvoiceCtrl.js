'use strict';
app.controller('safeeninvoiceSINController', function($scope, $stateParams, $rootScope, $http, $location, logger, utilsService, $state, $window, ngDialog, $modal, $controller) {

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
	$scope.invoiceViewHeader = {
		vesselid: '',
		blno: '',
		invoicedate: '',
		vessel: '',
		voyageCode: '',
		sailingdate:'',
		companycode: '',
		voyageCode: '',
		voyage:'',
		invoiceNo: '',
		pol: '',
		pod: '',
		customer: '',
		mloCode: '',
		invoiceNo: '',
		payercode: '',
		currency: '',
		exchangerate: '',
		servicename: '',
		quotation: '',
		invoiceDraftDetailList: [],
		totbcAmount: '',
		tottcAmount: ''
	};
	
	 $scope.reset=function(){
        $scope.invoiceViewHeader.vesselid='';
        $scope.invoiceViewHeader.voyage='';
        $scope.invoiceViewHeader.pol='';
        $scope.invoiceViewHeader.pod='';
        $scope.getDraftList();
        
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
	
	$scope.generalInvoiceListView = function() {
		$state.go('app.finance.invoice.safeenGeneralSinInvoiceList');
	}
	
	$scope.cnView = function() {
		$state.go('app.finance.invoice.safeenSINInvoiceCnList');
	}
	$scope.cancel = function() {
		$location.path("/invoice/safeenSINinvoiceview");
	};
	$scope.getDraftList = function() {
		var url = 'app/safeenInvoice/invoiceSINlist?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
		$http.get(url).success(function(data) {
			angular.forEach(data.detailsBean, function(row, index) {
				data.detailsBean[index].printList = "both";

			});
			$scope.rowCollection = $scope.rowCollection.concat(data.detailsBean);
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
	};

	$scope.getDraftList();
	$scope.view = function(invoiceNo) {
		if (invoiceNo.startsWith("SINSF")) {
			$state.go('app.finance.invoice.safeenSINInvoiceViewPage', ({
				'invoiceNo': invoiceNo
			}));
		} else if (invoiceNo.startsWith("SINSG")) {
			$state.go('app.finance.invoice.safeenGeneralInvoiceSinView', ({
				'invoiceNo': invoiceNo
			}));
		}else if (invoiceNo.startsWith("SINCN")) {
			$state.go('app.finance.invoice.safeenCreditNoteSINView', ({
				'invoiceNo': invoiceNo
			}));
		}

	}
	
	

	$scope.viewList = function() {
		if ($stateParams.invoiceNo != null && $stateParams.invoiceNo != undefined && $stateParams.invoiceNo != '') {
			var invoiceNo = $stateParams.invoiceNo;
			$http.get('app/safeenInvoice/safeenSINInvoiceView?invoiceNo=' + invoiceNo).success(function(data) {
				console.log(data);
				if (data.success == true) {
					$scope.invoiceViewHeader = data.invoiceViewdetails;
					$scope.viewInvoiceHeaderDtl = data.searchList;
					$scope.viewInvoiceHeaderDtl[0].slNo = 0;
					angular.forEach($scope.viewInvoiceHeaderDtl, function(row, index) {
						console.log("HI = " + index);
						$scope.viewInvoiceHeaderDtl[index].slNo = index + 1;
					});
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
	
	$scope.$watch('invoiceViewHeader.vesselid', function(newValue, oldValue) {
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
    
    $scope.$watch('invoiceViewHeader.voyage', function(newValue, oldValue) {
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

		if ($scope.invoiceViewHeader.vesselid != undefined && $scope.invoiceViewHeader.vesselid != '') {
			if ($scope.invoiceViewHeader.voyage != undefined && $scope.invoiceViewHeader.voyage != '') {
				$scope.invoiceViewHeader.params = `${$scope.invoiceViewHeader.vesselid}+,+${$scope.invoiceViewHeader.voyage}+,+${$scope.invoiceViewHeader.pol}+,+${$scope.invoiceViewHeader.pod}`;
				//$http.post('app/safeenInvoice/searchPHCInvoiceDtl?params=' + $scope.invoiceViewHeader.params).success(function(data) {
					$http.post('app/safeenInvoice/searchPHCInvoiceDtl', $scope.invoiceViewHeader).success(function(data) {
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

		if ($scope.invoiceViewHeader.vesselid != undefined && $scope.invoiceViewHeader.vesselid != '') {
			if ($scope.invoiceViewHeader.voyage != undefined && $scope.invoiceViewHeader.voyage != '') {
				$scope.invoiceViewHeader.params = `${$scope.invoiceViewHeader.vesselid}+,+${$scope.invoiceViewHeader.voyage}+,+${$scope.invoiceViewHeader.pol}+,+${$scope.invoiceViewHeader.pod}`;
				//$http.post('app/safeenInvoice/ExportExcel?params=' + $scope.invoiceViewHeader.params).success(function(data) {
					$http.post('app/safeenInvoice/ExportExcel', $scope.invoiceViewHeader).success(function(data) {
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

		if (printinvoicevalue.startsWith("SINSF")) {
			$scope.printInvoice(printinvoicevalue, selection, index);
		} else if (printinvoicevalue.startsWith("SINSG")) {
            $scope.printGeneralInvoice(printinvoicevalue, selection, index);
		} else if (printinvoicevalue.startsWith("SINCN")) {
            $scope.printCNInvoice(printinvoicevalue, selection, index);
		}
		
		/*else {
			console.log("Invoice view Print");
			var url = 'app/safeenInvoice/printCN?invoiceno=' + invoiceNo + '&selectedDropDown=' + selection;
			var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
			wnd.print();
		}*/
		}
	
	$scope.printCNInvoice = function(printinvoicevalue, selection, index) {
		if (utilsService.isUndefinedOrNull(selection)) {
			logger.logError("Please select Drop down");
		} else if (utilsService.isUndefinedOrNull(printinvoicevalue)) {
			logger.logError("Please Enter Invoice Number");
		} else {
			console.log("Invoice view Print");
			var url = 'app/safeenInvoice/printCN?invoiceno=' + printinvoicevalue + '&selectedDropDown=' + selection;
			var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
			wnd.print();
		}

	};

	$scope.printInvoice = function(printinvoicevalue, selection, index) {
		if (utilsService.isUndefinedOrNull(selection)) {
			logger.logError("Please select Drop down");
		} else if (utilsService.isUndefinedOrNull(printinvoicevalue)) {
			logger.logError("Please Enter Invoice Number");
		} else {
			console.log("Invoice view Print");
			var url = 'app/safeenInvoice/printSIN?invoiceno=' + printinvoicevalue + '&selectedDropDown=' + selection;
			var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
			wnd.print();
		}

	};

	$scope.printGeneralInvoice = function(printinvoicevalue, selection, index) {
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


app.controller('safeeninvoiceSINDraftController', function($scope, $rootScope, $http, $location, logger, utilsService, $state, $window, ngDialog, $modal, $controller) {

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
		var url = 'app/safeenInvoice/draftSINlist?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
		$http.get(url).success(function(data) {
			$scope.rowCollection = $scope.rowCollection.concat(data.draftListBean);
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
	};

	$scope.getDraftList();

	$scope.editRow = function(InvoiceNo) {
		$location.path('/invoice/invoicesindraftadd/' + InvoiceNo);
	};







	$scope.cancel = function() {
		$location.path("/invoice/safeenSINinvoiceview");
	};

});

app.controller('safeeninvoiceSINcnController', function($scope,$stateParams, $rootScope, $http, $location, logger, utilsService, $state, $window, ngDialog, $modal, $controller) {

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
		var url = 'app/safeenInvoice/creditNoteSINList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
		$http.get(url).success(function(data) {

			$scope.rowCollection = $scope.rowCollection.concat(data.creditNotesyncbean);
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
	};

	$scope.getDraftList();

	/*$scope.editRow = function(creditnoteno) {
		$state.go('app.finance.invoice.safeenCreditNoteSINInvoiceView', ({
			'creditnoteno': creditnoteno
		}));
	};*/

	$scope.viewCN = function(creditnoteno) {
		$state.go('app.finance.invoice.safeenCreditNoteSINInvoiceView', ({
			'creditnoteno': creditnoteno
		}));
	}
	
	$scope.editRow = function(creditnoteno) {
		$location.path('/invoice/safeenCreditNoteSINInvoiceAdd/' + creditnoteno);
	};


	$scope.viewList = function() {
		if ($stateParams.creditnoteno != null && $stateParams.creditnoteno != undefined && $stateParams.creditnoteno != '') {
			var creditnoteno = $stateParams.creditnoteno;
			$http.get('app/safeenInvoice/safeenCNSINInvoiceView?creditnoteno=' + creditnoteno).success(function(data) {
				console.log(data);
				if (data.success == true) {
					$scope.invoiceViewHeader = data.creditNoteHDRInvoiceViewdetails;
					$scope.viewInvoiceHeaderDtl = data.creditNoteInvoiceViewdetails;
					$scope.viewInvoiceHeaderDtl[0].dtlcreditnoteslno = 0;
					angular.forEach($scope.viewInvoiceHeaderDtl, function(row, index) {
						console.log("HI = " + index);
						$scope.viewInvoiceHeaderDtl[index].dtlcreditnoteslno = index + 1;
					});
				} else {
					logger.logError("Error Please Try Again");
				}
			});
		}
	};
	$scope.viewList();

	$scope.cancel = function() { 
		$location.path("/invoice/safeenSINinvoiceview");
	};
	$scope.canceladd = function() {
		$location.path("/invoice/cnSINView");
	};

});

app.controller('safeeninvoiceCNViewSINController', function($scope,$stateParams, $rootScope, $http, $location, logger, utilsService, $state, $window, ngDialog, $modal, $controller) {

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



	$scope.viewList = function() {
		var invoiceNo = $stateParams.invoiceNo;
		if ($stateParams.invoiceNo != null && $stateParams.invoiceNo != undefined && $stateParams.invoiceNo != '') {
			
			$http.get('app/safeenInvoice/safeenSINCNnvoiceView?invoiceNo=' + invoiceNo).success(function(data) {
				console.log(data);
				if (data.success == true) {
					$scope.invoiceViewHeader = data.creditNoteHDRInvoiceViewdetails;
					$scope.viewInvoiceHeaderDtl = data.creditNoteInvoiceViewdetails;
					$scope.viewInvoiceHeaderDtl[0].dtlcreditnoteslno = 0;
					angular.forEach($scope.viewInvoiceHeaderDtl, function(row, index) {
						console.log("HI = " + index);
						$scope.viewInvoiceHeaderDtl[index].dtlcreditnoteslno = index + 1;
					});
				} else {
					logger.logError("Error Please Try Again");
				}
			});
		}
	};
	$scope.viewList();
	
	
	$scope.clickInvoiceFunction = function(printinvoicevalue, selection, index) {
		console.log(printinvoicevalue);
		$scope.printInvoice(printinvoicevalue, selection, index);
	}

	$scope.printInvoice = function(printinvoicevalue, selection, index) {
		var invoiceNo = $stateParams.invoiceNo;
		if (utilsService.isUndefinedOrNull(selection)) {
			logger.logError("Please select Drop down");
		} else if ($stateParams.invoiceNo == null || $stateParams.invoiceNo == undefined || $stateParams.invoiceNo == '') {
			logger.logError("Please Enter Invoice Number");
		} else {
			console.log("Invoice view Print");
			var url = 'app/safeenInvoice/printCN?invoiceno=' + invoiceNo + '&selectedDropDown=' + selection;
			var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
			wnd.print();
		}

	};

	$scope.cancel = function() { 
		$location.path("/invoice/safeenSINinvoiceview");
	};
	$scope.canceladd = function() {
		$location.path("/invoice/cnSINView");
	};

});


app.controller('safeeninvoiceSINcnAddController', function($scope, $stateParams, $rootScope, $http, $location, logger, utilsService, $state, $window, ngDialog, $modal, $controller) {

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


	$scope.invoiceViewHeader = {
		vessel: '',
		blno: '',
		invoicedt: '',
		sailingdate: '',
		creditnotedate: '',
		companycode: '',
		voyage: '',
		invoiceNo: '',
		pol: '',
		pod: '',
		customer: '',
		payercode: '',
		creditnotecurrency: '',
		creditnotenarration: '',
		exchangerate: '',
		servicename: '',
		quotation: '',
		invoiceDraftDetailList: [],
		creditNoteInvoiceViewdetails: [],
		totbcAmount: '',
		tottcAmount: '',


	}

	$scope.invoiceViewHeader.creditNoteInvoiceViewdetails = [{
		row: []
	}];

	$scope.addRown = function(creditNoteInvoiceViewdetails) {
		var len = creditNoteInvoiceViewdetails.length;
		var table = {
			slNo: '',
			dtlpol: '',
			dtlpod: '',
			voyage: '',
			vessel: '',
			dtlcreditnotenarration: '',
			conatainername: '',
			rate: '',
			qty: '',
			exchangerate: '',
			tcAmount: '',
			dtlcreditnoteamount: '',
			bcAmount: '',
			dtlcreditnoteamountusd: ''


		};
		table = len + 1;
		creditNoteInvoiceViewdetails.push(table);
	};




	$scope.editRow = function(creditnoteno) {
		$location.path('/invoice/safeenCreditNoteSINInvoiceAdd/' + creditnoteno);
	};

	$http.get('app/safeenInvoice/getPayerList').success(function(datas) {
		$scope.payerList = datas;
	}).error(function(datas) {
	});



	$scope.viewList = function() {
		if ($stateParams.creditnoteno != null && $stateParams.creditnoteno != undefined && $stateParams.creditnoteno != '') {
			var creditnoteno = $stateParams.creditnoteno;
			$http.get('app/safeenInvoice/safeenCNSINInvoiceEdit?creditnoteno=' + creditnoteno).success(function(data) {
				console.log(data);
				if (data.success == true) {
					$scope.invoiceViewHeader = data.creditNoteHDRInvoiceViewdetails;
					$scope.invoiceViewHeader.creditNoteInvoiceViewdetails = data.creditNoteInvoiceViewdetails;
					//$scope.invoiceViewHeader.creditNoteInvoiceViewdetails=angular.copy(data.creditNoteInvoiceViewdetails);
					$scope.creditNoteInvoiceViewdetails[0].dtlcreditnoteslno = 0;
					angular.forEach($scope.creditNoteInvoiceViewdetails, function(row, index) {
						console.log("HI = " + index);
						$scope.creditNoteInvoiceViewdetails[index].dtlcreditnoteslno = index + 1;
					});
				} else {
					logger.logError("Error Please Try Again");
				}
			});
		}
	};
	$scope.viewList();
	
	$scope.onSubmit = function() {
		console.log("on save");
		/*var creditnoteno = $stateParams.creditnoteno;
		$scope.invoiceViewHeader.creditnoteno = creditnoteno;*/
		if ($scope.invoiceViewHeader.payercode != null && $scope.invoiceViewHeader.payercode != undefined && $scope.invoiceViewHeader.payercode != '') {
			$http.post('app/safeenInvoice/generateCN', $scope.invoiceViewHeader).success(function(result) {
				if (result.success == true) {
					logger.logSuccess("Saved Successfully");
					$location.path("/invoice/cnSINView");
				} else {
					logger.logError(result.message);
				}
			}).error(function(result) {
			});
		} else {
			logger.logError("payer is empty.payer not linked with customer");
		}

	}


	$scope.$watch('invoiceViewHeader.payercode', function(newValue, oldValue) {

		$http.get('app/commonUtility/getPayerCurrency?payerid=' + $scope.invoiceViewHeader.payercode).success(function(data) {

			debugger;
			$scope.invoiceViewHeader.creditnotecurrency = data.currencyCode;

		}).error(function(data) {
		});

	})

	$scope.$watch('invoiceViewHeader.creditnotecurrency', function(newValue, oldValue) {

		$http.get('app/commonUtility/getExchangeRateWithCurrencyBySailingDate?currencyCode=' + $scope.invoiceViewHeader.creditnotecurrency + '&sailingDate=' + $scope.invoiceViewHeader.invoicedt).success(function(data) {

			debugger;
			$scope.invoiceViewHeader.creditnoteexchangerate = data.exchangeRate;
			$scope.invoiceViewHeader.creditNoteInvoiceViewdetails[0].creditnoteexchangerate = data.exchangeRate;
			$scope.exRate = angular.copy($scope.invoiceViewHeader.creditnoteexchangerate);

			angular.forEach($scope.invoiceViewHeader.creditNoteInvoiceViewdetails, function(row, index) {
				row.exchangerate = data.exchangeRate;
				row.dtlcreditnoteamount = (parseFloat(row.dtlcreditnoteamountusd) * parseFloat(row.exchangerate)).toFixed(2);
			});

			$scope.invoiceViewHeader.bcamount = $scope.invoiceViewHeader.bcamount;
			$scope.invoiceViewHeader.tottcAmount = $scope.invoiceViewHeader.tcamount;

			$scope.calculateTotalAmount($scope.invoiceViewHeader.creditNoteInvoiceViewdetails);

		}).error(function(data) {
		});

	})
	$scope.$watch('invoiceViewHeader.invoicedt', function(newValue, oldValue) {

		$http.get('app/commonUtility/getExchangeRateWithCurrencyBySailingDate?currencyCode=' + $scope.invoiceViewHeader.creditnotecurrency + '&sailingDate=' + $scope.invoiceViewHeader.invoicedt).success(function(data) {

			debugger;
			$scope.invoiceViewHeader.creditnoteexchangerate = data.exchangeRate;
			$scope.invoiceViewHeader.creditNoteInvoiceViewdetails[0].creditnoteexchangerate = data.exchangeRate;
			$scope.exRate = angular.copy($scope.invoiceViewHeader.creditnoteexchangerate);

			angular.forEach($scope.invoiceViewHeader.creditNoteInvoiceViewdetails, function(row, index) {
				row.exchangerate = data.exchangeRate;
				row.dtlcreditnoteamount = (parseFloat(row.dtlcreditnoteamountusd) * parseFloat(row.exchangerate)).toFixed(2);
			});

			$scope.invoiceViewHeader.bcamount = $scope.invoiceViewHeader.bcamount;
			$scope.invoiceViewHeader.tcamount = $scope.invoiceViewHeader.tcamount;

			$scope.calculateTotalAmount($scope.invoiceViewHeader.creditNoteInvoiceViewdetails);

		}).error(function(data) {
		});

	})

	$scope.calculateTotalAmount = function(tables) {
		debugger;
		var TotalBCamount = 0.0, TotalTCamount = 0.0;
		angular.forEach(tables, function(row, index) {
			/// TotalBCamount = (parseFloat(TotalBCamount) + parseFloat(row.bcAmount)).toFixed(2);
			TotalTCamount = (parseFloat(TotalTCamount) + parseFloat(row.dtlcreditnoteamount)).toFixed(2);

		});
		if (TotalBCamount == 'NaN' || TotalTCamount == 'NaN') {
			if (TotalBCamount == 'NaN') {
				$scope.invoiceViewHeader.tcamount = 0.0;
			}
			if (TotalTCamount == 'NaN') {
				$scope.invoiceViewHeader.tcamount = 0.0;
			}
		}
		else {
			$scope.invoiceViewHeader.tcamount = TotalTCamount;

		}
	};

	$scope.cancel = function() {
		$location.path("/invoice/cnSINView");
	};
	$scope.canceladd = function() {
		$location.path("/invoice/cnSINView");
	};

});

app.controller('safeeninvoiceSINDraftAddController', function($scope, $stateParams, $rootScope, $http, $location, logger, utilsService, $state, $window, ngDialog, $modal, $controller) {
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
		$location.path("/invoice/invoiceSINdraftview");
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
		$http.post('app/safeenInvoice/editDraftSINInvoiceDetails', sInvoiceNo).success(function(datas) {
			$scope.safeenInvoiceData = datas.draftDetailsBean;

			$scope.safeenInvoice.blno = $scope.safeenInvoiceData[0].blno;
			$scope.safeenInvoice.invoiceNo = $scope.safeenInvoiceData[0].invoiceNo;
			$scope.safeenInvoice.companycode = $scope.safeenInvoiceData[0].companycode;
			$scope.safeenInvoice.currency = $scope.safeenInvoiceData[0].currency;
			$scope.safeenInvoice.invoicedate = $scope.safeenInvoiceData[0].invoicedate;
			$scope.safeenInvoice.sailingdate = $scope.safeenInvoiceData[0].sailingdate;
			$scope.safeenInvoice.pod = $scope.safeenInvoiceData[0].pod;
			$scope.safeenInvoice.pol = $scope.safeenInvoiceData[0].pol;
			$scope.safeenInvoice.voyage = $scope.safeenInvoiceData[0].voyage;
			$scope.safeenInvoice.vesselid = $scope.safeenInvoiceData[0].vesselid;
			$scope.safeenInvoice.payercode = $scope.safeenInvoiceData[0].payercode;
			//$scope.safeenInvoice.exchangerate = $scope.safeenInvoiceData[0].exchangerate;
			$scope.safeenInvoice.customer = $scope.safeenInvoiceData[0].customer;
			//$scope.safeenInvoice.currency = $scope.safeenInvoiceData[0].currency;
			$scope.safeenInvoice.invoiceDraftDetailList = $scope.safeenInvoiceData[0].invoiceDraftDetailList;
			$scope.exRate = angular.copy($scope.safeenInvoice.exchangerate);

			angular.forEach($scope.safeenInvoice.invoiceDraftDetailList, function(row, index) {
				row.tcAmount = (parseFloat(row.bcAmount) * parseFloat(row.exchangerate)).toFixed(2);
			});

			$scope.safeenInvoice.totbcAmount = $scope.safeenInvoiceData[0].totbcAmount;
			$scope.safeenInvoice.tottcAmount = $scope.safeenInvoiceData[0].tottcAmount;

			$scope.calculateTotalAmount($scope.safeenInvoice.invoiceDraftDetailList);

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

		$http.get('app/commonUtility/getExchangeRateWithCurrencyBySailingDate?currencyCode=' + $scope.safeenInvoice.currency + '&sailingDate=' + $scope.safeenInvoice.sailingdate).success(function(data) {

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

	})
	$scope.$watch('safeenInvoice.sailingdate', function(newValue, oldValue) {

		$http.get('app/commonUtility/getExchangeRateWithCurrencyBySailingDate?currencyCode=' + $scope.safeenInvoice.currency + '&sailingDate=' + $scope.safeenInvoice.sailingdate).success(function(data) {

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

	})


	$scope.onSubmit = function() {
		console.log("on save");
		var InvoiceNo = $stateParams.InvoiceNo;
		$scope.safeenInvoice.invoiceNo = InvoiceNo;
		if ($scope.safeenInvoice.payercode != null && $scope.safeenInvoice.payercode != undefined && $scope.safeenInvoice.payercode != '') {
			$http.post('app/safeenInvoice/invoiceSINApprove', $scope.safeenInvoice).success(function(result) {
				if (result.success == true) {
					logger.logSuccess("Saved Successfully");
					$location.path("invoice/safeenSINinvoiceview");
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
						//$scope.generalinvoice.ExchangeRate=data;                            
						//  $scope.generalinvoice.ExchangeRate=data.exchangeRate;
						var fromCurrency = data.fromCurrency;
						var toCurrency = data.toCurrency;

						if (parseFloat(exchangeRate) < fromCurrency || parseFloat(exchangeRate) > toCurrency) {
							logger.logError("Please Enter Exchange Rate Between " + fromCurrency + " and " + toCurrency);
							giRow.exchangerate = $scope.exRate;
							var tcAmt = Math.round(((isNaN(parseFloat(giRow.bcAmount, 10)) ? 0 : giRow.bcAmount) * parseFloat(giRow.exchangerate)) * 100) / 100;
								giRow.tcAmount = isNaN(tcAmt) ? 0 : tcAmt.toFixed(2);
						} else {


							debugger;
							if (giIndex == index) {
								var tcAmt = Math.round(((isNaN(parseFloat(giRow.bcAmount, 10)) ? 0 : giRow.bcAmount) * parseFloat(exchangeRate)) * 100) / 100;
								giRow.tcAmount = isNaN(tcAmt) ? 0 : tcAmt.toFixed(2);

							}

						}

						$scope.calculateTotalAmount($scope.safeenInvoice.invoiceDraftDetailList);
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
			TotalTCamount = (parseFloat(TotalTCamount) + parseFloat(row.tcAmount)).toFixed(2);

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

app.controller('invoiceDeleteCtrl', function($scope, $state, $http, ngDialog, logger, data) {
	$scope.deleteConfirm = function() {
		$http.get('app/safeenInvoice/deleteSINInvoice?phcInvoiceNo=' + data.phcInvoiceNo).success(function(data) {
			if (data.success == true) {
				logger.logSuccess("Invoice deleted Successfully!");
				$scope.rowCollection.splice(data.index, 1);
				ngDialog.close();
				$state.reload();

			} else {
				logger.logError("Unable to delete!");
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
