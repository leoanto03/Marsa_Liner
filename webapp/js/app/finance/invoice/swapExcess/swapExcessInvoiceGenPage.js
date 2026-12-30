app.controller('swapExcessInvoiceGenCtrl', function($scope, $stateParams, $rootScope,$filter,$timeout, $http, $location, logger, utilsService, $state, $window, sharedProperties, ngDialog, $controller) {

	$scope.rowCollection = [];
	$scope.viewFlag = false;
	
	$scope.swapdecList = [];
	$scope.customerList = [];
	
	$scope.invoiceGenerateData = {
		swapDec:'',
		customer:'',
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

		$http.get('app/swapExcessReport/getCustomerList').success(function(datas) {
			$scope.customerList = datas;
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
		$http.post('app/swapExcessReport/getSearchList', $scope.invoiceGenerateData).success(function(data) {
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
			$http.post('app/swapExcessReport/excessExportInvoice', $scope.invoiceGenerateData).success(function(data) {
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
	
	$scope.generalinv = {
		excessId : '',
		swapDec:'',
		companyCode: '',
		invoiceDate: '',
		voyage: '',
		vessel: '',
		service: '',
		pol: '',
		pod: '',
		fpod: '',
		customer: '',
		customerName:'',
		payer: '',
		payerName: '',
		currency: '',
		exchangeRate: '',
		subject: '',
		unit20: '',
		unit40: '',
		totalBCamount: '',
		totalTCamount: '',
		oldAmount:0,
		detailList:[],
		GIDtl: [{
			slNo: 1,
			accountHead: '',
			subAccountCode: '',
			narration: '',
			tcAmount: 0,
			bcAmount: 0,
			voyageCode: '',
			vesselCode: '',
			serviceCode: ''
		}]
	}

	$scope.getTranslationListUtil = function() {
		var url = 'app/swapExcessReport/getInvoiceList';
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
			template: 'views/finance/invoice/swapExcess/swapExcessInvoiceGenPopUp',
			controller: $controller('generateGeneralInvoice', {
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
			preCloseCallback: $scope.getTranslationListUtil
		});
	}
	
	 var excessCode = $location.search().exCode;
	 
	$scope.getDataForApproval = function() {
		var frmData = new FormData();
		frmData.append("seaId", excessCode);
		console.log("frmData:::::::::");
		console.log(frmData);
		$.ajax({
			type: "POST",
			url: "app/swapExcessReport/getDataForApproval",
			data: frmData,
			contentType: false,
			processData: false,
			async: false,
			success: function(data) {
				if (data.success) {
					
					$scope.generalinv.excessId = data.swapExcRepBean.excessId;
					$scope.generalinv.swapDec = data.swapExcRepBean.swapDec;
					$scope.generalinv.companyCode = data.swapExcRepBean.companyCode;
					$scope.generalinv.voyage = data.swapExcRepBean.voyage;
					$scope.generalinv.vessel = data.swapExcRepBean.vessel;
					$scope.generalinv.service = data.swapExcRepBean.service;
					$scope.generalinv.pol = data.swapExcRepBean.pol;
					$scope.generalinv.pod = data.swapExcRepBean.pod;
					$scope.generalinv.fpod = data.swapExcRepBean.fpod;
					$scope.generalinv.customer = data.swapExcRepBean.customer;
					$scope.generalinv.payer = data.swapExcRepBean.payer;
					$scope.generalinv.customerName = data.swapExcRepBean.customerName;
					$scope.generalinv.payerName = data.swapExcRepBean.payerName;
					$scope.generalinv.currency = data.swapExcRepBean.currency;
					//$scope.generalinv.exchangeRate = data.swapExcRepBean.exchangeRate;
					$scope.generalinv.subject = data.swapExcRepBean.subject;
					$scope.generalinv.unit20 = data.swapExcRepBean.unit20;
					$scope.generalinv.unit40 = data.swapExcRepBean.unit40;
					$scope.generalinv.invoiceDate = data.swapExcRepBean.invoiceDate;

					$scope.generalinv.GIDtl = angular.copy(data.swapExcRepBean.detailList);
					
					$scope.viewFlag = true;
					
				} else {
					logger.logError("Error while Fetching List!");
				}
			}
		});
	}
	$scope.getDataForApproval();
	
	$scope.calculateBCtoTCAmount = function() {
        debugger;
       angular.forEach($scope.generalinv.GIDtl,function(row,index){
            if ($scope.generalinv.exchangeRate != 0 && $scope.generalinv.exchangeRate != ""){
                //var tcAmt = (parseFloat(bcAmount) * $scope.generalinvoice.ExchangeRate).toFixed(2);
                var tcAmt = Math.round(((isNaN(parseFloat( row.bcAmount, 10))?0: row.bcAmount) * parseFloat($scope.generalinv.exchangeRate))*100)/100;
                row.tcAmount =isNaN(tcAmt)?0:tcAmt;
            }                
            else{
                var bcAmount = Math.round(((isNaN(parseFloat( row.bcAmount, 10))?0: row.bcAmount))*100)/100;
                var tcAmt = (parseFloat(bcAmount)).toFixed(2);
                row.tcAmount = isNaN(tcAmt)?0:tcAmt;
            }
         }); 
        $scope.calculateTotalAmount($scope.generalinv.GIDtl);
    };
    
    $scope.calculateTotalAmount = function(tables) {
        debugger;
        var TotalBCamount = 0.0, TotalTCamount = 0.0;
        angular.forEach(tables, function(row, index) {
            TotalBCamount = (parseFloat(TotalBCamount) + parseFloat(row.bcAmount)).toFixed(2);
            TotalTCamount = (parseFloat(TotalTCamount) + parseFloat(row.tcAmount)).toFixed(2);
        });
      if(TotalBCamount=='NaN' || TotalTCamount=='NaN'){  
          if(TotalBCamount=='NaN'){
        $scope.generalinv.totalBCamount = 0.0;
        }
        if(TotalTCamount=='NaN'){
        $scope.generalinv.totalTCamount = 0.0;
        
        }
      }
        else{
            $scope.generalinv.totalBCamount = TotalBCamount;
            $scope.generalinv.totalTCamount = TotalTCamount;
            
        }
    };

	$scope.$watch('generalinv.currency', function(newValue, oldValue) {
      
        debugger;
        if (newValue != '' && newValue != undefined) {
			var url = 'app/swapExcessReport/getExchangeRate?currency='+newValue+ '&date='+ $scope.generalinv.invoiceDate;
			$http.get(url).success(function(data) {
				if (data.success) {

					$scope.generalinv.exchangeRate = data.exchangeRate;
					//$scope.calculateTCtoBCAmount();
					$scope.calculateBCtoTCAmount();

				} else {
					logger.logError("Error in fetching Exchange Rate!");
				}
			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});
       }
      
    });
    
	$scope.onSubmit = function(generateGeneralInvSwap, generalinv) {
		
		generalinv.detailList = angular.copy(generalinv.GIDtl);
		
		$http.post('app/swapExcessReport/saveGI', generalinv).success(function(data) {
			if (data.success) {
				logger.logSuccess("Invoice Generated and JV reversed Successfully!");
				$location.path("/invoice/swapExcessInvoiceGen");
			} else {
				if(data.message != null && data.message != ''){
					logger.logError(data.message);
				}else{
				logger.logError("Error while Saving GI!");
				}
			}
		});
	}
	
	$scope.rejectGI = function(generateGeneralInvSwap, generalinv) {
	
	}
	


});
app.controller('generateGeneralInvoice', function($scope, $stateParams, $rootScope,$filter,$timeout, $http, $location, logger, utilsService, $state, $window, sharedProperties, ngDialog) {

	var inv = $scope.invoice;
	var sid = $scope.sId;
	var cyc = $scope.sCycle;
	console.log(inv);
	$scope.viewFlag = false;

	$scope.generalinv = {
		excessId : '',
		swapDec:'',
		companyCode: '',
		invoiceDate: '',
		voyage: '',
		vessel: '',
		service: '',
		pol: '',
		pod: '',
		fpod: '',
		customer: '',
		customerName:'',
		payer: '',
		payerName: '',
		currency: '',
		exchangeRate: '',
		subject: '',
		unit20: '',
		unit40: '',
		totalBCamount: '',
		totalTCamount: '',
		oldAmount:0,
		detailList:[],
        files:[],
		GIDtl: [{
			slNo: 1,
			accountHead: '',
			subAccountCode: '',
			narration: '',
			tcAmount: 0,
			bcAmount: 0,
			voyageCode: '',
			vesselCode: '',
			serviceCode: ''
		}]
	}
	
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
    $scope.generalinv.invoiceDate = today;

	$scope.getDataForInv = function() {
		var frmData = new FormData();
		frmData.append("seaId", inv);
		frmData.append("swapId", sid);
		frmData.append("cycle", cyc);
		console.log("frmData:::::::::");
		console.log(frmData);
		$.ajax({
			type: "POST",
			url: "app/swapExcessReport/getDataForInv",
			data: frmData,
			contentType: false,
			processData: false,
			async: false,
			success: function(data) {
				if (data.success) {
					
					$scope.generalinv.excessId = data.swapExcRepBean.excessId;
					$scope.generalinv.swapDec = data.swapExcRepBean.swapDec;
					$scope.generalinv.companyCode = data.swapExcRepBean.companyCode;
					$scope.generalinv.voyage = data.swapExcRepBean.voyage;
					$scope.generalinv.vessel = data.swapExcRepBean.vessel;
					$scope.generalinv.service = data.swapExcRepBean.service;
					$scope.generalinv.pol = data.swapExcRepBean.pol;
					$scope.generalinv.pod = data.swapExcRepBean.pod;
					$scope.generalinv.fpod = data.swapExcRepBean.fpod;
					$scope.generalinv.customer = data.swapExcRepBean.customer;
					$scope.generalinv.payer = data.swapExcRepBean.payer;
					$scope.generalinv.customerName = data.swapExcRepBean.customerName;
					$scope.generalinv.payerName = data.swapExcRepBean.payerName;
					$scope.generalinv.currency = data.swapExcRepBean.currency;
					//$scope.generalinv.exchangeRate = data.swapExcRepBean.exchangeRate;
					$scope.generalinv.subject = data.swapExcRepBean.subject;
					$scope.generalinv.unit20 = data.swapExcRepBean.unit20;
					$scope.generalinv.unit40 = data.swapExcRepBean.unit40;

					$scope.generalinv.GIDtl = angular.copy(data.swapExcRepBean.detailList);
					
					angular.forEach($scope.generalinv.GIDtl, function(row, index) {
						$scope.generalinv.oldAmount = row.bcAmount;
					});
					
				} else {
					logger.logError("Error while Fetching List!");
				}
			}
		});
	}
	$scope.getDataForInv();
	
	 $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    $scope.files=[];
    $scope.adduploadfiles = function() {
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.generalinv.files, {
                filename : $scope.excelfile.name
            }, true);
        }
		var file = $scope.excelfile.name.split('.').pop();
		var ext = 'msg,pdf,txt,xls,xlsx,zip,xps,docx,doc,jpeg,png,jpg,MSG,PDF,TXT,XLS,XLSX,ZIP,XPS,DOCX,DOC,JPEG,PNG,JPG';
		if (!ext.includes(file)) {
			logger.logError("Please upload correct file extension name is irrelevant.File name -" + '\n' + '\'' + $scope.excelfile.name + '\'');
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
							$scope.generalinv.files.push({
								filename: $scope.excelfile.name,
								filepath: '',
								invoiceno: ''
							});
						}, 1000);
					}
				}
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

        angular.forEach($scope.generalinv.files, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });
        
        $scope.files = $scope.tempfiles;
        $scope.generalinv.files = $scope.tempfilename;

    }
	
/*	$scope.calculateTCtoBCAmount = function() {
        debugger;
        angular.forEach($scope.generalinv.GIDtl,function(row,index){
            if ($scope.generalinv.exchangeRate != 0 && $scope.generalinv.exchangeRate != ""){
             // var bcAmount = (parseFloat(tcAmount) / $scope.generalinvoice.ExchangeRate).toFixed(2);
              var bcAmount = Math.round(((isNaN(parseFloat( row.tcAmount, 10))?0: row.tcAmount) / parseFloat($scope.generalinv.exchangeRate))*100)/100;
               row.bcAmount= isNaN(bcAmount)?0:bcAmount;
            }
            else{
                var tcAmount = Math.round(((isNaN(parseFloat( row.tcAmount, 10))?0: row.tcAmount))*100)/100;
                row.bcAmount = (parseFloat(tcAmount)).toFixed(2);
            }                
        }); 
        $scope.calculateTotalAmount($scope.generalinv.GIDtl);
    };*/
    
    $scope.approveFlag = false;
    $scope.calculateBCtoTCAmount = function() {
        debugger;
       angular.forEach($scope.generalinv.GIDtl,function(row,index){
            if ($scope.generalinv.exchangeRate != 0 && $scope.generalinv.exchangeRate != ""){
                //var tcAmt = (parseFloat(bcAmount) * $scope.generalinvoice.ExchangeRate).toFixed(2);
                var tcAmt = Math.round(((isNaN(parseFloat( row.bcAmount, 10))?0: row.bcAmount) * parseFloat($scope.generalinv.exchangeRate))*100)/100;
                row.tcAmount =isNaN(tcAmt)?0:tcAmt;
            }                
            else{
                var bcAmount = Math.round(((isNaN(parseFloat( row.bcAmount, 10))?0: row.bcAmount))*100)/100;
                var tcAmt = (parseFloat(bcAmount)).toFixed(2);
                row.tcAmount = isNaN(tcAmt)?0:tcAmt;
            }
            
		   if ($scope.generalinv.oldAmount != row.bcAmount) {
			   $scope.approveFlag = true;
		   }else{
			$scope.approveFlag = false;
		}
                
         }); 
        $scope.calculateTotalAmount($scope.generalinv.GIDtl);
    };
    
    $scope.calculateTotalAmount = function(tables) {
        debugger;
        var TotalBCamount = 0.0, TotalTCamount = 0.0;
        angular.forEach(tables, function(row, index) {
            TotalBCamount = (parseFloat(TotalBCamount) + parseFloat(row.bcAmount)).toFixed(2);
            TotalTCamount = (parseFloat(TotalTCamount) + parseFloat(row.tcAmount)).toFixed(2);
        });
      if(TotalBCamount=='NaN' || TotalTCamount=='NaN'){  
          if(TotalBCamount=='NaN'){
        $scope.generalinv.totalBCamount = 0.0;
        }
        if(TotalTCamount=='NaN'){
        $scope.generalinv.totalTCamount = 0.0;
        
        }
      }
        else{
            $scope.generalinv.totalBCamount = TotalBCamount;
            $scope.generalinv.totalTCamount = TotalTCamount;
            
        }
    };

	$scope.cancel = function() {
		ngDialog.close();
	}
	
	$scope.$watch('generalinv.currency', function(newValue, oldValue) {
      
        debugger;
        if (newValue != '' && newValue != undefined) {
			var url = 'app/swapExcessReport/getExchangeRate?currency='+newValue+ '&date='+ $scope.generalinv.invoiceDate;
			$http.get(url).success(function(data) {
				if (data.success) {

					$scope.generalinv.exchangeRate = data.exchangeRate;
					//$scope.calculateTCtoBCAmount();
					$scope.calculateBCtoTCAmount();

				} else {
					logger.logError("Error in fetching Exchange Rate!");
				}
			}).error(function(data) {
				logger.logError("Error Please Try Again");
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
    
	$scope.onSubmit = function(generateGeneralInvSwap, generalinv) {
		
		generalinv.detailList = angular.copy(generalinv.GIDtl);
		
		$http.post('app/swapExcessReport/saveGI', generalinv).success(function(data) {
			if (data.success) {
				
				 if ($scope.files.length > 0) {
    
                    angular.forEach($scope.files, function(files, index) {
                         var frmData = new FormData();
                         frmData.append("file", files);
                         frmData.append("quotation", data.invNo);
                          $.ajax({
                              type : "POST",
                              url : "app/Quotation/saveuploadfile",
                              data : frmData,
                              contentType : false,
                              processData : false,
                              success : function(result) {
                                logger.logSuccess("Invoice Generated and JV reversed Successfully!");
				                $scope.cancel();
				                $location.path("/invoice/swapExcessInvoiceGen");
                              }
                              });
                              });
    
                                }else{
                                    logger.logSuccess("Invoice Generated and JV reversed Successfully!");
				$scope.cancel();
				$location.path("/invoice/swapExcessInvoiceGen");
                                }
                                
				
			} else {
				if(data.message != null && data.message != ''){
					logger.logError(data.message);
				}else{
				logger.logError("Error while Saving GI!");
				}
			}
		});
	}
	
	$scope.onSubmitDraft = function(generateGeneralInvSwap, generalinv) {
		
		generalinv.detailList = angular.copy(generalinv.GIDtl);
		
		$http.post('app/swapExcessReport/saveDraft', generalinv).success(function(data) {
			if (data.success) {
				
				if ($scope.files.length > 0) {
    
                    angular.forEach($scope.files, function(files, index) {
                         var frmData = new FormData();
                         frmData.append("file", files);
                         frmData.append("quotation", data.invNo);
                          $.ajax({
                              type : "POST",
                              url : "app/Quotation/saveuploadfile",
                              data : frmData,
                              contentType : false,
                              processData : false,
                              success : function(result) {
                               logger.logSuccess("Draft saved Successfully!");
				               $scope.cancel();
				               $location.path("/invoice/swapExcessInvoiceGen");
                              }
                              });
                              });
    
                                }else{
                                  logger.logSuccess("Draft saved Successfully!");
				                  $scope.cancel();
				                  $location.path("/invoice/swapExcessInvoiceGen");
                                }
                                
				
			} else {
				logger.logError("Error while Saving Draft!");
			}
		});
	}

});