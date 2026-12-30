app.controller('swapExcessPurchaseInvoiceGenCtrl', function($scope, $stateParams, $rootScope,$filter,$timeout, $http, $location, logger, utilsService, $state, $window, sharedProperties, ngDialog, $controller) {

	$scope.rowCollection = [];
	$scope.viewFlag = false;
	$scope.swapdecList = [];
	$scope.supplierList = [];
	
	$scope.invoiceGenerateData = {
		swapDec:'',
		supplier:'',
		fromdate:'',
		status:'',
		filePath:'',
		fileName:''
	}
	
	
	$scope.getDropdown = function() {

		$http.post('app/swapDecNew/getSwapList').success(function(data) {
			$scope.swapdecList = data;

		}).error(function(data) {
		});

		$http.get('app/swapPurchaseExcessReport/getPartnersList').success(function(datas) {
			$scope.supplierList = datas;
		});
	}

	$scope.getDropdown();
	
	$scope.statusList = [
		{ id: 'Approved', text: 'Approved' },
		{ id: 'Pending', text: 'Pending' },
		{ id: 'All', text: 'All' }
	];
	
	$scope.reset = function() {
		$state.reload();
	};
	$scope.search = function(params) {
		$http.post('app/swapPurchaseExcessReport/getSearchList', $scope.invoiceGenerateData).success(function(data) {
			if (data.success) {
				$scope.rowCollection = data.excessList;
			} else {
				logger.logError("No Records Found");
				$scope.rowCollection= [];
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
	}
	
	$scope.exportExcel = function(params){
		
		//if ($scope.invoiceGenerateData.swapDec != undefined && $scope.invoiceGenerateData.swapDec != '') {
			$http.post('app/swapPurchaseExcessReport/excelExport', $scope.invoiceGenerateData).success(function(data) {
				if (data.success == true) {
					logger.logSuccess("Report Exported successfully!");
					$scope.invoiceGenerateData.filePath = "filePath/" + data.fileName;
					$scope.invoiceGenerateData.fileName = data.fileName;
					$timeout(function() { $('#excelExport1').simulateClick('click') }, 100);
				}else{
					if(data.message != ""){
						logger.logError(data.message);
					}else{
						logger.logError("Error while Export!");
					}
				}
			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});
		/*} else {
			logger.logError("Please Select the Swap!");
		}*/
		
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
	
	$scope.purchaseInvoiceData = {
		puchaseInvoiceNo: '',
		puchaseInvoiceDate: '',
		partyInvoiceNo: '',
		currency: '',
		description: '',
		remarks: '',
		supplier: '',
		supplierName: '',
		partyInvoiceDate: '',
		exchangeRate: '',
		bcAmount: '',
		purchaseOrderNo: '',
		dueDate: '',
		isDueDate: false,
		company: '',
		tcAmount: '',
		balanceAmount: 0,
		shortProvision: false,
		excessProvision: false,
		purchaseInvoiceDetail: [],
		isPartial: '',
		files: [],
		addblock: false,
		quotNo:''
	};

	$scope.getTranslationListUtil = function() {
		var url = 'app/swapPurchaseExcessReport/getInvoiceList';
		$http.get(url).success(function(data) {
			if (data.success) {

				$scope.rowCollection = data.excessList;

			} else {
				logger.logError("No Records Found");
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
	};

	$scope.getTranslationListUtil();

	$scope.generateExcessInv = function(obj) {

		$scope.invoice = obj.excessId;
		$scope.sId = obj.swapId;
		$scope.sCycle = obj.cycles;

		ngDialog.open({
			scope: $scope,
			template: 'views/finance/invoice/generalInvoice/voyageProvisionalAllocationDFView',
			controller: $controller('generateVPA', {
				$stateParams: $stateParams,
				$scope: $scope,
				$rootScope: $rootScope,
				$filter:$filter,
				$timeout:$timeout,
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
			preCloseCallback: $scope.getTranslationListUtil,
			className: 'custom-width-height' // Add a custom class
		});
	}
	
});
app.controller('generateVPA', function($scope, $stateParams, $rootScope,$filter,$timeout, $http, $location, logger, utilsService, $state, $window, sharedProperties, ngDialog) {

    var childDialog;
	var inv = $scope.invoice;
	var sid = $scope.sId;
	var cyc = $scope.sCycle;
	console.log(inv);
	$scope.viewFlag = false;

	$scope.purchaseInvoiceData = {
		puchaseInvoiceNo: '',
		puchaseInvoiceDate: '',
		partyInvoiceNo: '',
		currency: '',
		description: '',
		remarks: '',
		supplier: '',
		supplierName: '',
		partyInvoiceDate: '',
		exchangeRate: '',
		bcAmount: '',
		purchaseOrderNo: '',
		dueDate: '',
		isDueDate: false,
		company: '',
		tcAmount: '',
		balanceAmount: 0,
		shortProvision: false,
		excessProvision: false,
		purchaseInvoiceDetail: [],
		isPartial: '',
		files: [],
		addblock: false,
		quotNo:'',
		quotType:''
	};
	
	$http.get('app/swapPurchaseExcessReport/getdfviewList?seaId=' + inv + '&swapId=' + sid + '&cycle=' + cyc).success(function(data) {

		if (data.success) {
			$scope.purchaseInvoiceData = data;

			if ($scope.purchaseInvoiceData.files == null) {
				$scope.purchaseInvoiceData.files = [];
			}

			$scope.purchaseInvoiceData.estAmt = 0;
			$scope.purchaseInvoiceData.estAmtDifference = 0;

			for (var i = 0; i < $scope.purchaseInvoiceData.purchaseInvoiceDetail.length; i++) {
				$scope.purchaseInvoiceData.estAmt = $scope.purchaseInvoiceData.estAmt + $scope.purchaseInvoiceData.purchaseInvoiceDetail[i].estAmount;
				 $scope.purchaseInvoiceData.purchaseInvoiceDetail[i].status = 'A';
				console.log($scope.purchaseInvoiceData.estAmt);

			}
			$scope.purchaseInvoiceData.estAmtDifference = $scope.purchaseInvoiceData.estAmt - $scope.purchaseInvoiceData.bcAmount;

			$scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
		} else {
			logger.logError(data.message);
			ngDialog.close();
		}

	}).error(function(data) {
	});
    
    $scope.cancel = function() {
        //$location.path("/swapPurchaseExcessInvoiceGen");
        //$state.go('app.finance.controlscreen.swap.swapPurchaseExcessInvoiceGen');
        ngDialog.close();
    };
    
    $scope.checkPartyInv = function(partyInvNo) {
        $http.post('app/disbursementinvoice/checkPartyInv', partyInvNo).success(function(datas) {
            if (datas.success) {
                logger.logError("Invoice already generated against this party invoice no:" + datas.purchaseInvoiceNo);
            }
        }).error(function(datas) {
        });
    }
    
    $scope.allocateCheck=function(row){
        $rootScope.estTotal = row.estAmount;
        $rootScope.estTotal=parseFloat($rootScope.estTotal).toFixed(2);
      //  $scope.port = angular.copy(row.portCode);
       childDialog = ngDialog.open({
            template : 'allocatedchargesInfo',
            scope : $scope
        });
        
        $http.post('app/swapPurchaseExcessReport/getAllocateCharges?seaId=' + inv + '&swapId='+ sid + '&cycle='+ cyc + '&voyage='+ row.voyageCode).success(function(response) {
            $scope.allocatedchargesList = response;
            
        });
                
    }
    
       $scope.closeDialog = function() {
	if(childDialog){
        ngDialog.close(childDialog.id);
        }
    };
    
     $scope.amountCalculationBCTable = function(bcAmount, index, row) {

        if (bcAmount != undefined) {
           
           if (row.exchangeRate != 0 && row.exchangeRate != "" && row.exchangeRate != undefined) {
                var bcAmt = (parseFloat(bcAmount) * row.exchangeRate);
                row.tcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
                $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
            } else {
                row.exchangeRate = 1.0;
                var bcAmt = (parseFloat(bcAmount) * row.exchangeRate);
                row.tcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
                $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
            }
        } else {
            row.tcAmount = 0;
        }
        
         if (row.estAmount >= row.bcAmount) {
                row.balanceAmount = (row.estAmount - row.bcAmount).toFixed(2);
            } else {
                row.balanceAmount = 0;
               
            }

    }

    // tc to bc amt on detail
    $scope.amountCalculationTCTable = function(tcAmount, index, row) {

        if (row.exchangeRate != 0 && row.exchangeRate != "") {
            var bcAmt = (parseFloat(tcAmount) / row.exchangeRate);
            row.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
            if (row.estAmount >= row.bcAmount) {
                row.balanceAmount = (row.estAmount - row.bcAmount).toFixed(2);
            } else {
                row.balanceAmount = 0;
               
            }
        } else {
            row.exchangeRate = 1.0;
            var bcAmt = (parseFloat(tcAmount) / row.exchangeRate);
            row.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
        }
    }

    $scope.calculateTotalAmount = function(purchanceInvoiceDetail) {
        var totalBCAmount = 0.0, totalTCAmount = 0.0;
        angular.forEach(purchanceInvoiceDetail, function(row, index) {
            
            if(row.bcAmount != "" && row.bcAmount != '' && row.bcAmount != undefined && row.bcAmount != null){
                totalBCAmount = totalBCAmount + parseFloat(row.bcAmount);
            }
            
            if(row.tcAmount != "" && row.tcAmount != '' && row.tcAmount != undefined && row.tcAmount != null){
                totalTCAmount = totalTCAmount + parseFloat(row.tcAmount);
            }
        });
        $scope.totalTCAmount = totalTCAmount.toFixed(2);
        $scope.totalBCAmount = totalBCAmount.toFixed(2);
    };
    
    $scope.checkIsNaN = function(value) {
        if (isNaN(value))
            value = 0

        return value;
    }
    
     $scope.purchaseInvoiceData.isPartial = 'N';
    $scope.setStatus = function(row) {
        if (row.allocType) {
            row.status = 'P';
            $scope.purchaseInvoiceData.isPartial = 'Y';
        }
        if (!row.allocType) {
            row.status = 'A'
            $scope.purchaseInvoiceData.isPartial = 'N';
        }
    }
    
      $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
        
        $timeout(function() {
            $scope.purchaseInvoiceData.addblock=false;
            }, 100);
        
    }
    
    $scope.files=[];
    $scope.adduploadfiles = function() {
        var obj = []
        $scope.purchaseInvoiceData.addblock=true;
        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            
            //special character with file name changes //
            
            var blob = $scope.excelfile.slice(0, $scope.excelfile.size, ''); 
            $scope.excelfile = new File([blob], $scope.excelfile.name.replaceAll("#","_"), {type: ''});
            console.log($scope.excelfile);
            
            obj = $filter('filter')($scope.purchaseInvoiceData.files, {
                filename : $scope.excelfile.name
            }, true);
        }

        if (obj != undefined && obj.length > 0) {
            logger.logError($scope.excelfile.name + " same file already added");
        } else {
            $scope.files.push($scope.excelfile);
            $scope.purchaseInvoiceData.files.push({
                filename : $scope.excelfile.name,
                filepath : '',
                piaNo : ''
            });

        }

    }
    
    $scope.deleteuploadfiles = function(filename) {
        $scope.tempfiles = [];
        $scope.tempfilename = [];
        angular.forEach($scope.files, function(row, index) {
            if (filename != row.name) {
                $scope.tempfiles.push(row);
            }

        });

        angular.forEach($scope.purchaseInvoiceData.files, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });
        
        $timeout(function() {
            $scope.purchaseInvoiceData.addblock=false;
            }, 100);
        $scope.files = $scope.tempfiles;
        $scope.purchaseInvoiceData.files = $scope.tempfilename;

    }
    
    
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
    
    
    $scope.onSubmit = function(purchaseInvoiceForm, purchaseInvoiceData) {
        if(purchaseInvoiceData)
        {
        debugger;
        console.log($scope.purchaseInvoiceData);
        $scope.purchaseInvoiceData.puchaseInvoiceDate = purchaseInvoiceData.puchaseInvoiceDate;
        $scope.purchaseInvoiceData.partyInvoiceDate = $('#party_invoice_date').val();
        $scope.purchaseInvoiceData.dueDate = $('#due_date').val();
        $scope.isSuccess = true;
        $scope.purchaseInvoiceData.shortProvision = false;
        $scope.purchaseInvoiceData.excessProvision = false;
        $scope.chkEstBcAmt = false;
        $scope.acctheadcode = true;

        if (parseFloat($scope.purchaseInvoiceData.exchangeRate) < $scope.purchaseInvoiceData.fromCurrency || parseFloat($scope.purchaseInvoiceData.exchangeRate) > $scope.purchaseInvoiceData.toCurrency) {
            logger.logError("Please Enter Exchange Rate Between " + $scope.purchaseInvoiceData.fromCurrency + " and " + $scope.purchaseInvoiceData.toCurrency);
        } else {
            
                if ($scope.isSuccess) {
	               if($scope.totalBCAmount>0){
                    console.log($scope.purchaseInvoiceData);
                     if($scope.files.length>0){
	$scope.purchaseInvoiceData.bcAmount = $scope.totalBCAmount;
	$scope.purchaseInvoiceData.tcAmount = $scope.totalTCAmount;
	
                        $http.post('app/disbursementinvoice/allocateInvoice', $scope.purchaseInvoiceData).success(function(result) {
                            if (result.success) {
                                    if (result.code != '') {
                                        
                                        angular.forEach($scope.files, function(files, index) {
                                            var frmData = new FormData();
                                            frmData.append("file", files);
                                            frmData.append("piano", result.code);
                                            $.ajax({
                                                type : "POST",
                                                url : "app/disbursementinvoice/saveuploadfile",
                                                data : frmData,
                                                contentType : false,
                                                processData : false,
                                                success : function(result) {
	
                                                }
                                            });
                                        });
                                        
                                                $scope.updateBean = {
		                                             quotNo:$scope.purchaseInvoiceData.quotNo,
		                                             quotType:$scope.purchaseInvoiceData.quotType,
		                                             piaNo:result.code
	                                                }
	                                                
	                                $http.post('app/swapPurchaseExcessReport/updatePiano', $scope.updateBean).success(function(resultset) {
                                        if (resultset.success) {
                                        ngDialog.close();
                                        var url = 'app/disbursementinvoice/print?invoiceNo=' + result.code;
                                        var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                                        wnd.print();
                                        
                                        }
                                        });
                                    }
                                    $location.path("/controlscreen/voyageProvisonalAllocation");
                                    logger.logSuccess("Allocated successfully");
                                

                            } else {
                                logger.logError(" Unable to generate the PIA!");
                            }

                        }).error(function(data) {
                            console.log(data);
                        });
                        
                    }else{
                        logger.logError("Please upload file");
                    }
                     }else{
                        logger.logError("Amount should not be Zero!");
                    }
                } else {
                    if (!$scope.chkEstBcAmt) {
                        logger.logError(" Estimation amount should greater than 0")
                    }

                }
                }
                }
                
    };
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
    $scope.checkNumberundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null') {
            invalid = true;
        }
        return invalid;

    }
    
    $scope.checkValidation = function() {

        var alertmsg = "<ui><h4>Please fill the required fields</h4>";
        var msg = "";
        if ($scope.checkundefined($scope.purchaseInvoiceData.company)) {
            msg = msg + "<li>Compnay :Field is required.</li>";
        }
        if ($scope.checkundefined($scope.purchaseInvoiceData.partyInvoiceNo)) {
            msg = msg + "<li>PARTY INVOICE NO:Field is required.</li>";
        }

        if ($scope.checkundefined($scope.purchaseInvoiceData.supplier)) {
            msg = msg + "<li>SUPPLIER :Field is required.</li>";
        }
        if ($scope.checkundefined($scope.purchaseInvoiceData.currency)) {
            msg = msg + "<li>CURRENCY :Field is required.</li>";
        }
        if ($scope.checkundefined($scope.purchaseInvoiceData.exchangeRate)) {
            msg = msg + "<li>EXCHANGE RATE :Field is required.</li>";
        }
        if ($scope.checkundefined($scope.purchaseInvoiceData.tcAmount)) {
            msg = msg + "<li>TC AMOUNT :Field is required.</li>";
        }
        if ($scope.checkundefined($scope.purchaseInvoiceData.bcAmount)) {
            msg = msg + "<li>BC AMOUNT :Field is required.</li>";
        }

        angular.forEach($scope.purchaseInvoiceData.purchaseInvoiceDetail, function(row, index) {

            if ($scope.checkundefined(row.companyCode)) {
                msg = msg + "<li>Row :" + (index + 1) + "# COMPANY CODE :Field is required.</li>";
            }

            if ($scope.checkundefined(row.accountHeadCode)) {
                msg = msg + "<li>Row :" + (index + 1) + "# ACCOUNT HEAD :Field is required.</li>";
            }
            
            if(row.accountHeadCode == '10080001' ||  row.accountHeadCode == '10090004' || row.accountHeadCode == '20020002' || row.accountHeadCode == '20020006' || row.accountHeadCode == '20010001' || row.accountHeadCode == '10090017' 
                || row.accountHeadCode == '10070002' || row.accountHeadCode == '10120001' || row.accountHeadCode == '10070004' || row.accountHeadCode == '10070001' || row.accountHeadCode == '20010004'
                    || row.accountHeadCode == '20010002' ||  row.accountHeadCode == '40070011' || row.accountHeadCode == '10040004'){
                
            if ($scope.checkundefined(row.subAccountCode)) {
                msg = msg + "<li>Row :" + (index + 1) + "# SUB ACCOUNT CODE :Field is required.</li>";
            }
            }
            
            if ($scope.checkundefined(row.currency)) {
                msg = msg + "<li>Row :" + (index + 1) + "# CURRENCY :Field is required.</li>";
            }
            if ($scope.checkundefined(row.exchangeRate)) {
                msg = msg + "<li>Row :" + (index + 1) + "# EXCHANGE RATE :Field is required.</li>";
            }
            if ($scope.checkundefined(row.bcAmount)) {
                msg = msg + "<li>Row :" + (index + 1) + "# BC AMOUNT :Field is required.</li>";
            }
            if ($scope.checkundefined(row.tcAmount)) {
                msg = msg + "<li>Row :" + (index + 1) + "# TC AMOUNT :Field is required.</li>";
            }

        });

        alertmsg = alertmsg + msg + "</ui>";
        if ($scope.checkundefined(msg)) {
            return '';
        } else {
            return alertmsg;
        }

    }

});