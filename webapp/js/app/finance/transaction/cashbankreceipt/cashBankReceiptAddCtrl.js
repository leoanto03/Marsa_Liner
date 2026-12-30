app.controller('cashBankReceiptAddCtrl', function($scope, $rootScope,
        $controller, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, CBRECEIPT, $state, 
        sharedProperties, $stateParams, validationService, toaster, $timeout,LocalCurrencyExRate) {

    // Cash/Bank module awareness. From ui-router state data; empty for the combined
    // Cash Bank Receipt module, so behaviour is unchanged there.
    var cbrPmtType = ($state.current.data && $state.current.data.paymentType) ? $state.current.data.paymentType : '';
    var cbrTok     = cbrPmtType === 'C' ? 'cashreceipt' : (cbrPmtType === 'B' ? 'bankreceipt' : 'cashbankreceipt');
    $scope.cbrPmtType     = cbrPmtType;
    $scope.cbrModuleTitle = cbrPmtType === 'C' ? 'Cash Receipt' : (cbrPmtType === 'B' ? 'Bank Receipt' : 'Cash Bank Receipts');
    $scope.cbrPmtLocked   = (cbrPmtType === 'C' || cbrPmtType === 'B');
    $scope.cbrPmtLabel    = cbrPmtType === 'C' ? 'Cash' : (cbrPmtType === 'B' ? 'Bank' : '');

    $scope.show = true;
    $scope.accountListData = [];
    $scope.typeList = [];
    $scope.bankList = [];
    $scope.cashList = [];
    $scope.companyList = [];
    $scope.companyListHdrDtlAR = [];
   
    $scope.hide = true;

    $scope.receiptTable = false;

    $scope.receipt = false;

    $scope.objCBReceipt = {
        voucherNo : '',
        paymentMode : "B",
        accountName : '',
        companyCode : 'C0001',
        bankAcc : '',
        cashAcc : '',
        bcAmountHdr : '',
        tcAmountHdr : '',
        exchangeRate : '',
        currency : '',
        narration : '',
        fromCurrency : 0.0,
        toCurrency : 0.0,
        receivedFrom : '',
        cbReceiptDate : '',
        chequeDate : '',
        chequeNO : '',
        draftMode : '',
        draftNo : '',
        voucherNew : '',
        userId : '',
        bankMode: 'CHEQUE',
        cshBankDetail : [],
        files : [],
        addblock : false,
        cbReceiptDatear:'',
        allocamounts:'',
        tradeflag:false,
        lockedvoyages:false,
        cbInvoiceDtl:[]
    };

    // Default the receipt type per module (Cash Receipt is 'C', Bank Receipt is 'B');
    // combined module keeps the original 'B' default.
    if (cbrPmtType === 'C' || cbrPmtType === 'B') {
        $scope.objCBReceipt.paymentMode = cbrPmtType;
    }

    $http.post('app/dashboard/getUserObj').success(function(datas) {
        $scope.agent=datas.agent;
    }).error(function(datas) {
    });

    var value = new Date().toLocaleDateString('en-GB');

  	 LocalCurrencyExRate.getLoggedCompany(value).success(function(datas) {
		    $scope.localCurrencyExRate = datas
		});
  	 
    $rootScope.uploadFile = function(element) {
	  var maxSizeBytes = 12 * 1024 * 1024;
	  if(element.files[0].size > maxSizeBytes){
		logger.logError("File size exceeds 12MB. Please upload a smaller file.");
		return;
	    }
        $scope.excelfile = element.files[0];
        
        $timeout(function() {
            $scope.objCBReceipt.addblock=false;
            }, 100);
        
    }
    $scope.files = [];
    $scope.adduploadfiles = function() {
        $scope.objCBReceipt.addblock=true;
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            if($scope.objCBReceipt.files==null){
                $scope.objCBReceipt.files = [];
            }
            obj = $filter('filter')($scope.objCBReceipt.files, {
                filename : $scope.excelfile.name
            }, true);
        }
        
        var file= $scope.excelfile.name.split('.').pop();
        var ext='msg,pdf,txt,xls,xlsx,zip,xps,docx,doc,jpeg,png,jpg,eml,MSG,PDF,TXT,XLS,XLSX,ZIP,XPS,DOCX,DOC,JPEG,PNG,JPG,EML';
        if(!ext.includes(file)){
            logger.logError("Please upload correct file extension name is irrelevant.File name -"+'\n'+ '\'' +$scope.excelfile.name + '\'');
            $scope.objCBReceipt.files = [];
            $scope.excelfile.name='';
            $scope.excelfile='';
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
							$scope.objCBReceipt.files.push({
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
    $scope.agentviewonly = false;

  
if(!$scope.edit){
    $http.post('app/dashboard/getUserObj').success(function(datas) {
        // / changed To remove Upload Mandatory for SRIKANT- Sedu Advise
        if (datas.userId == 'E498') {
            $scope.agentviewonly = false;

        }
        else if(datas.agent && datas.userId != 'E498'){
            $scope.agentviewonly = true;
        }
        $scope.objCBReceipt.userId = datas.userId;
        $scope.companyCode = datas.companyCode;
    }).error(function(datas) {
    });
    console.log($scope.userId);
}
    $scope.deleteuploadfiles = function(filename) {
        $scope.tempfiles = [];
        $scope.tempfilename = [];
        angular.forEach($scope.files, function(row, index) {
            if (filename != row.name) {
                $scope.tempfiles.push(row);
            }

        });

        angular.forEach($scope.objCBReceipt.files, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });
        
        $timeout(function() {
            $scope.objCBReceipt.addblock=false;
            }, 100);
        
        $scope.files = $scope.tempfiles;
        $scope.objCBReceipt.files = $scope.tempfilename;

    }
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }

    $scope.edit = false;
    $scope.cbRcptDtlTotalAmt = {
        totalBCAmount : 0.0,
        totalTCAmount : 0.0
    }

    $scope.currentURL = $location.protocol() + '://' + $location.host() + ':' + $location.port() + "/#" + $location.path();
    if (window.localStorage.getItem('receipt') == $scope.currentURL) {
        alert('window ' + $scope.currentURL + ' is already opened');
        // window.focus();
        // window.open($rootScope.currentURL,'_self').close();
        setTimeout(window.close(), 1000);
        // localStorage.removeItem('receipt');
    } else {
        window.localStorage.setItem('receipt', $scope.currentURL);
    }

    $(window).unload(function() {

        localStorage.removeItem('receipt');
    });

    $scope.isEdit = false;
    var voucherNo = $stateParams.voucherNo;

    $scope.isEdit1 = false;
    if (voucherNo == undefined || voucherNo == null || voucherNo == "") {
        $scope.receipt = false;
    } else {
        $scope.edit = true;
        $scope.isEdit = true;
        /*
         * var locationurl =$location.url(); if(locationurl.indexOf("copy") >
         * -1){ $scope.edit =false; }else if(locationurl.indexOf("view") > -1){
         * $scope.isView = true; } else{ $scope.edit =true; }
         */
    }

    $scope.voucherNo1 = $stateParams.voucherNo1;
    if ($scope.voucherNo1 == undefined || $scope.voucherNo1 == null || $scope.voucherNo1 == "") {
        $scope.receipt = false;
    } else {
        /*
         * var locationurl =$location.url(); if(locationurl.indexOf("copy") >
         * -1){ $scope.receipt = false; $scope.edit =false; }else
         * if(locationurl.indexOf("view") > -1){ $scope.isView = true; } else{
         * $scope.receipt = true; $scope.edit =true; }
         */
        /* Draft Edit */
        $http.get('app/cashbankreceipt/getReceiptHdrforEdit?voucherNo=' + $scope.voucherNo1 + '&_=' + new Date().getTime()).success(function(data) {
            debugger;
            console.log("data::::::::::::::::::::::::::::::::::::::VIEW AND EDIT DATA::::::::::::::");
            console.log(data);
            $scope.isEdit = true;
            $scope.isEdit1 = true;
            // Suppress the tableCtrlCR voyage-watch auto-fill during this load so each
            // detail row's SAVED sector/vessel is preserved (not clobbered by the voyage
            // default). Cleared shortly after load so genuine user voyage changes still fill.
            $scope.cbrRowLoading = true;
            $timeout(function() { $scope.cbrRowLoading = false; }, 900);
//            $scope.objCBReceipt = data;
//            if ($scope.objCBReceipt.paymentMode == "B") {
//                $scope.cashList = [];
//                $scope.bankList = data.lCashBankAccountList;
//                $scope.objCBReceipt.bankAcc = data.accountName;
//                $scope.objCBReceipt.accountName = data.accountName;
//
//            } else {
//                $scope.bankList = [];
//                $scope.cashList = data.lCashBankAccountList;
//                $scope.objCBReceipt.cashAcc = data.accountName;
//                $scope.objCBReceipt.accountName = data.accountName;
//
//            }
//
//            $scope.totalAmountCalculation();
				$scope.objCBReceipt = data;
				$scope.objCBReceipt.companyCode = data.companyCode;
				if ($scope.objCBReceipt.paymentMode == "B") {
				$scope.cashList = [];
				$scope.objCBReceipt.bankAcc = data.accountName;
				$scope.objCBReceipt.accountName = data.accountName;
				$http.get('app/cashbankreceipt/getBankDrpDwnwithcomp?companyCode=' + data.companyCode).success(function(res) {
					$scope.bankList = res.banklist;
				});
						} else {
				$scope.bankList = [];
				$scope.objCBReceipt.cashAcc = data.accountName;
				$scope.objCBReceipt.accountName = data.accountName;
				$http.get('app/cashbankreceipt/getCashDrpDwnwithcomp?companyCode=' + data.companyCode).success(function(res) {
					$scope.cashList = res.cashlist;
				});
						}

				$scope.totalAmountCalculation();
        }).error(function(data) {
        });

    }

    $scope.userCompanyCode;
    $scope.disabled = false;

    $('#cheque_date').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    });
    
 /*
     * $(function() { var year = (new Date).getFullYear(); $( "#cbReceiptDate"
     * ).datetimepicker({ minDate: new Date(year, 0, 1), maxDate: new Date(year,
     * 11, 31), format : 'DD/MM/YYYY', pickTime: false }); });
     */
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
    //$scope.objCBReceipt.cbReceiptDate = today;
    $scope.objCBReceipt.chequeDate = today;
    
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
    //$scope.objCBReceipt.cbReceiptDatear = today;
  

    /*
     * $scope.checkDatesCL = function(cbReceiptDate) { var res =
     * $scope.objCBReceipt.cbReceiptDate.split("/");
     * $http.get('app/cashbankreceipt/getloggedcompany?closingDate=' +
     * $scope.objCBReceipt.cbReceiptDate).success(function(datas) { if (datas) {
     * logger.logError("Account closed for year " + res[2]);
     * $scope.objCBReceipt.cbReceiptDate = today; } }) }
     */
    
    $scope.$watch('objCBReceipt.cbReceiptDatear', function(value, oldValue) {
        if (value != '' && value != undefined) {
            var res = value.split("/");
             if($scope.objCBReceipt.companyCode!=null && $scope.objCBReceipt.companyCode!='' && $scope.objCBReceipt.companyCode!=undefined){
                    $http.get('app/cashbankreceipt/getloggedcompany1?closingDate='+$scope.objCBReceipt.cbReceiptDatear+"&company="+$scope.objCBReceipt.companyCode).success(function(datas) {
                        if(datas){
                            var res =$scope.objCBReceipt.cbReceiptDatear.split("/");
                            logger.logError("Account closed for year"+'\n'+ res[2]);
                            $scope.objCBReceipt.cbReceiptDatear = today;
                            $scope.objCBReceipt.cbReceiptDate=$scope.objCBReceipt.cbReceiptDatear;  
                        }else{
                            var today = new Date();
                            var fiveDaysAgo = new Date(today);
                            fiveDaysAgo.setDate(today.getDate() - 4);
              
                            
                            var formatDate = function(date) {
                                var day = ('0' + date.getDate()).slice(-2);
                                var month = ('0' + (date.getMonth() + 1)).slice(-2);
                                var year = date.getFullYear();
                                return day + '/' + month + '/' + year;
                              };
                              
                              var todayFormatted = formatDate(today);
                              var fiveDaysAgoFormatted = formatDate(fiveDaysAgo);
                              
                              var date1 = new Date($scope.objCBReceipt.cbReceiptDatear);
                              var date2 = new Date(fiveDaysAgoFormatted);
                              
                              function stringToDate(_date,_format,_delimiter)
                              {
                                          var formatLowerCase=_format.toLowerCase();
                                          var formatItems=formatLowerCase.split(_delimiter);
                                          var dateItems=_date.split(_delimiter);
                                          var monthIndex=formatItems.indexOf("mm");
                                          var dayIndex=formatItems.indexOf("dd");
                                          var yearIndex=formatItems.indexOf("yyyy");
                                          var month=parseInt(dateItems[monthIndex]);
                                          month-=1;
                                          var formatedDate = new Date(dateItems[yearIndex],month,dateItems[dayIndex]);
                                          return formatedDate;
                              }

                              stringToDate("17/9/2014","dd/MM/yyyy","/");
                              stringToDate("9/17/2014","mm/dd/yyyy","/")
                              stringToDate("9-17-2014","mm-dd-yyyy","-")
                            
                              var date1 = stringToDate($scope.objCBReceipt.cbReceiptDatear, "dd/MM/yyyy", "/");
                              var date2 = stringToDate(fiveDaysAgoFormatted, "dd/MM/yyyy", "/");
                              
                              
                            
                     /*  if(date1<date2){
                           logger.logError("System will not allow backdated entry.");
                           $scope.objCBReceipt.cbReceiptDatear='';
                       }else{
                           $scope.objCBReceipt.cbReceiptDate=$scope.objCBReceipt.cbReceiptDatear;  
                       }*/
                   
                            var resd =$scope.objCBReceipt.cbReceiptDatear;
                            $scope.objCBReceipt.cbReceiptDate=$scope.objCBReceipt.cbReceiptDatear;  
                            var res =$scope.objCBReceipt.cbReceiptDatear.split("/");
                            var year = (new Date).getFullYear();
                            if(res[2]>year){
                                logger.logError("System will not allow to post future year of entry"+'\n'+resd+". Please select current year's date.");
                                $scope.objCBReceipt.cbReceiptDatear = oldValue;
                            }else{
                                $scope.objCBReceipt.cbReceiptDate=$scope.objCBReceipt.cbReceiptDatear;  
                            }
                        }
                    })
                }else{
                    $http.get('app/cashbankreceipt/getloggedcompany?closingDate='+value).success(function(datas) {
                        if(datas){
                            logger.logError("Account closed for year"+'\n'+res[2]);
                            $scope.objCBReceipt.cbReceiptDatear = today;
                        }else{
                            
                            
                            
                            
                            var resd =$scope.objCBReceipt.cbReceiptDatear;
                            $scope.objCBReceipt.cbReceiptDate=$scope.objCBReceipt.cbReceiptDatear; 
                            var res =$scope.objCBReceipt.cbReceiptDatear.split("/");
                            var year = (new Date).getFullYear();
                            if(res[2]>year){
                                logger.logError("System will not allow to post future year of entry"+'\n'+resd+". Please select current year's date.");
                                $scope.objCBReceipt.cbReceiptDatear = oldValue;
                                $scope.objCBReceipt.cbReceiptDate=$scope.objCBReceipt.cbReceiptDatear; 
                            }
                        }
                    })
                } 
            }
    });
    
    $scope.$watch('objCBReceipt.cbReceiptDate', function(value, oldValue) {
        if (value != '' && value != undefined) {
         	 LocalCurrencyExRate.getLoggedCompany(value).success(function(datas) {
     		    $scope.localCurrencyExRate = datas
     		});
            var res = value.split("/");
             if($scope.objCBReceipt.companyCode!=null && $scope.objCBReceipt.companyCode!='' && $scope.objCBReceipt.companyCode!=undefined){
                    $http.get('app/cashbankreceipt/getloggedcompany1?closingDate='+$scope.objCBReceipt.cbReceiptDate+"&company="+$scope.objCBReceipt.companyCode).success(function(datas) {
                        if(datas){
                            var res =$scope.objCBReceipt.cbReceiptDate.split("/");
                            logger.logError("Account closed for year"+'\n'+ res[2]);
                            $scope.objCBReceipt.cbReceiptDate = today;
                        }else{
                        /*    let today = new Date();
                            let fiveDaysAgo = new Date(today);
                            fiveDaysAgo.setDate(today.getDate() - 4);
              
                            
                            var formatDate = function(date) {
                                var day = ('0' + date.getDate()).slice(-2);
                                var month = ('0' + (date.getMonth() + 1)).slice(-2);
                                var year = date.getFullYear();
                                return day + '/' + month + '/' + year;
                              };
                              
                              var todayFormatted = formatDate(today);
                              var fiveDaysAgoFormatted = formatDate(fiveDaysAgo);
                            
                            
                       if($scope.objCBReceipt.cbReceiptDate<fiveDaysAgoFormatted){
                           logger.logError("System will not allow backdated entry.");
                           $scope.objCBReceipt.cbReceiptDate='';
                       }*/
                            
                           /* let today = new Date();
                            let fiveDaysAgo = new Date(today);
                            fiveDaysAgo.setDate(today.getDate() - 0);
              
                            
                            var formatDate = function(date) {
                                var day = ('0' + date.getDate()).slice(-2);
                                var month = ('0' + (date.getMonth() + 1)).slice(-2);
                                var year = date.getFullYear();
                                return day + '/' + month + '/' + year;
                              };
                              
                              var todayFormatted = formatDate(today);
                              var fiveDaysAgoFormatted = formatDate(fiveDaysAgo);
                            
                            
                         
                              function stringToDate(_date,_format,_delimiter)
                              {
                                          var formatLowerCase=_format.toLowerCase();
                                          var formatItems=formatLowerCase.split(_delimiter);
                                          var dateItems=_date.split(_delimiter);
                                          var monthIndex=formatItems.indexOf("mm");
                                          var dayIndex=formatItems.indexOf("dd");
                                          var yearIndex=formatItems.indexOf("yyyy");
                                          var month=parseInt(dateItems[monthIndex]);
                                          month-=1;
                                          var formatedDate = new Date(dateItems[yearIndex],month,dateItems[dayIndex]);
                                          return formatedDate;
                              }

                              stringToDate("17/9/2014","dd/MM/yyyy","/");
                              stringToDate("9/17/2014","mm/dd/yyyy","/")
                              stringToDate("9-17-2014","mm-dd-yyyy","-")
                            
                              var date1 = stringToDate($scope.objCBReceipt.cbReceiptDate, "dd/MM/yyyy", "/");
                              var date2 = stringToDate(fiveDaysAgoFormatted, "dd/MM/yyyy", "/");
                              
                              
                            
                       if((date1<date2 || date1>date2) && ($scope.objCBReceipt.cbReceiptDatear=='')){
                           logger.logError("System will not allow backdated entry.");
                           $scope.objCBReceipt.cbReceiptDate='';
                       }*/
                            
                            var resd =$scope.objCBReceipt.cbReceiptDate;
                            var res =$scope.objCBReceipt.cbReceiptDate.split("/");
                            var year = (new Date).getFullYear();
                            if(res[2]>year){
                                logger.logError("System will not allow to post future year of entry"+'\n'+resd+". Please select current year's date.");
                                $scope.objCBReceipt.cbReceiptDate = oldValue;
                            }
                        }
                    })
                }else{
                    $http.get('app/cashbankreceipt/getloggedcompany?closingDate='+value).success(function(datas) {
                        if(datas){
                            logger.logError("Account closed for year"+'\n'+res[2]);
                            $scope.objCBReceipt.cbReceiptDate = today;
                        }else{
                            var resd =$scope.objCBReceipt.cbReceiptDate;
                            var res =$scope.objCBReceipt.cbReceiptDate.split("/");
                            var year = (new Date).getFullYear();
                            if(res[2]>year){
                                logger.logError("System will not allow to post future year of entry"+'\n'+resd+". Please select current year's date.");
                                $scope.objCBReceipt.cbReceiptDate = oldValue;
                            }
                        }
                    })
                } 
            }
    });

    /** GET TYPE OF RECEIPT - Bank/Cash ****************** */
    $scope.tempList = CBRECEIPT.getTypeList();

    $scope.tempList.then(function(data) {
        $scope.typeList = data;
    });

    $("#receipt_date").on("dp.change", function(e) {
        var from = $("#txtReceiptDate").val();

        $("#txtChequeDate").val(from);
    });

    $scope.$watch('objCBReceipt.narration', function(newValue, oldValue) {
        $scope.objCBReceipt.cshBankDetail[0].shortDetail = newValue;
    });
    
    $scope.$watch('objCBReceipt.bcAmountHdr', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.objCBReceipt.localAmount = $scope.cbrLocalAmtAed(
                $scope.objCBReceipt.tcAmountHdr, newValue, $scope.objCBReceipt.currency);
        }
    });

    $scope.$watch('objCBReceipt.paymentMode', function(newValue, oldValue) {
        if (newValue == "C") {
            $scope.show = false;

//            $scope.getCashList();
            $scope.bankList = [];
            $scope.objCBReceipt.chequeDate = '';
            $scope.objCBReceipt.chequeNO = '';
            $scope.objCBReceipt.bcAmountHdr = 0.0;
            $scope.objCBReceipt.tcAmountHdr = 0.0;
            $scope.objCBReceipt.paymentMode = "C";
        } else if (newValue == "B") {
            $scope.show = true;

//            $scope.getBankList();
            $scope.cashList = [];
            $scope.objCBReceipt.bcAmountHdr = 0.0;
            $scope.objCBReceipt.tcAmountHdr = 0.0;
        }
    });
    $scope.$watchCollection('[objCBReceipt.paymentMode, objCBReceipt.companyCode]', function(newVal,oldVal) {

        $scope.paymentMode = newVal[0];
        $scope.companyCode = newVal[1];
        if ($scope.companyCode != '' && $scope.companyCode != undefined && $scope.paymentMode != '' && $scope.paymentMode != undefined){
           
              if ($scope.paymentMode == "C") {
               $scope.show = false;
            
              $http.get('app/cashbankreceipt/getCashDrpDwnwithcomp?companyCode=' + $scope.companyCode).success(function(data) {
                debugger;
                
                    $scope.cashList = data.cashlist;
              
            }).error(function(data) {
            });
         
// $scope.getCashList();
            $scope.bankList = [];
            $scope.objCBReceipt.chequeDate = '';
            $scope.objCBReceipt.chequeNO = '';
            $scope.objCBReceipt.bcAmountHdr = 0.0;
            $scope.objCBReceipt.tcAmountHdr = 0.0;
            $scope.objCBReceipt.paymentMode = "C";
        } else if ($scope.paymentMode == "B") {
            $scope.show = true;
            debugger;
            $http.get('app/cashbankreceipt/getBankDrpDwnwithcomp?companyCode=' + $scope.companyCode).success(function(data) {
                debugger;
                $scope.bankList = data.banklist;
              
            }).error(function(data) {
            });

// $scope.getBankList();
            $scope.cashList = [];
            $scope.objCBReceipt.bcAmountHdr = 0.0;
            $scope.objCBReceipt.tcAmountHdr = 0.0;
        }
        }
      
    });
    /*
     * $scope.$watch('objCBReceipt.receivedFrom', function(newValue, oldValue) {
     * if(newValue!=''&& newValue!=undefined){
     * $scope.objCBReceipt.cshBankDetail[0].subAccountCode=newValue; } });
     */

    /**
     * ************** ******* cash account onchange - fetch into currency,
     * exchange rate ****************
     */
    $scope.$watch('objCBReceipt.cashAcc', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.objCBReceipt.bankAcc = newValue;
            $scope.objCBReceipt.bankAcc = '';
            $scope.objCBReceipt.accountName = newValue;

            $http.post('app/cashbankreceipt/getCurrencyAndExchangeRate', newValue).success(function(datas) {
                $scope.objCBReceipt.currency = datas.objCashBankReceiptListListBean[0].acctCurrency;
                $http.get('app/commonUtility/getDefaultExchangeRate?currencyCode=' + $scope.objCBReceipt.currency).success(function(data) {
                    debugger;
                    $scope.objCBReceipt.exchangeRate = $scope.resolveExgRate($scope.objCBReceipt.currency, data);
                }).error(function(data) {
                });
            }).error(function(datas) {
                logger.logError("Error Please Try Again");
            });
            // $scope.objCBReceipt.bcAmountHdr=0.0;
            // $scope.objCBReceipt.tcAmountHdr=0.0;
        }
    });

    /**
     * ************** ******* bankaccount onchange - fetch into currency,
     * exchange rate ****************
     */
    $scope.$watch('objCBReceipt.bankAcc', function(newValue, oldValue) {
        $scope.objCBReceipt.bankAcc = newValue;
        $scope.objCBReceipt.accountName = newValue;
        if (newValue != '' && newValue != undefined) {
            $scope.objCBReceipt.bankAcc = newValue;
            $scope.objCBReceipt.cashAcc = '';

            $http.post('app/cashbankreceipt/getCurrencyAndExchangeRate', newValue).success(function(datas) {
                $scope.objCBReceipt.currency = datas.objCashBankReceiptListListBean[0].acctCurrency;
                $http.get('app/commonUtility/getDefaultExchangeRate?currencyCode=' + $scope.objCBReceipt.currency).success(function(data) {
                    debugger;
                    $scope.objCBReceipt.exchangeRate = $scope.resolveExgRate($scope.objCBReceipt.currency, data);
                }).error(function(data) {
                });
            }).error(function(datas) {
                logger.logError("Error Please Try Again");
            });
        }
    });

    $scope.$watch('objCBReceipt.currency', function(newValue, oldValue) {
        debugger;
        if (newValue != '' && newValue != undefined) {
            /*
             * $http.get('app/commonUtility/getDefaultExchangeRate?currencyCode='+newValue).success(function(data) {
             * debugger; $scope.objCBReceipt.exchangeRate=data;
             * }).error(function(data) { });
             */

            $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode=' + newValue).success(function(data) {
                if (data.success) {

                    $scope.objCBReceipt.fromCurrency = data.fromCurrency;
                    $scope.objCBReceipt.toCurrency = data.toCurrency;
                    if($scope.objCBReceipt.cbReceiptDatear==''){
                    $http.get('app/commonUtility/getDatebasedExchangeRate?currencyCode='+newValue+'&invoicedate='+$scope.objCBReceipt.cbReceiptDate).success(function(data) {

                   	$scope.objCBReceipt.exchangeRate = $scope.resolveExgRate(newValue, data);
               }).error(function(data) {
               });
                    }else{
                        $http.get('app/commonUtility/getDatebasedExchangeRate?currencyCode='+newValue+'&invoicedate='+$scope.objCBReceipt.cbReceiptDatear).success(function(data) {

                           	$scope.objCBReceipt.exchangeRate = $scope.resolveExgRate(newValue, data);
                       }).error(function(data) {
                       });
                    }
                } else {
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].exchangeRate = '';
                }
            }).error(function(data) {
            });

        }
    });

    $scope.$watch('objCBReceipt.companyCode', function(newValue, oldValue) {
        debugger;
        if (newValue != '' && newValue != undefined) {
            $scope.company = newValue;
            $http.get('app/cashbankreceipt/getloggedcompany1?closingDate=' + $scope.objCBReceipt.cbReceiptDate+"&company="+$scope.company).success(function(datas) {
                if (datas) {
                    var res = $scope.objCBReceipt.cbReceiptDate.split("/");
                    logger.logError("Account closed for year" +'\n'+ res[2]);
                    $scope.objCBReceipt.cbReceiptDate = today;
                }
            })
            $http.get('app/commonUtility/getCompanyCurrency?CompanyCode=' + newValue).success(function(datas) {
                $scope.companyCurrency = datas.currencyCode;
            }).error(function(datas) {
            });
        }

    });

    $scope.$watch('objCBReceipt.subAccountCode', function(newValue, oldValue) {
        debugger;
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/getSupplierCurrency?supplierCode=' + newValue).success(function(datas) {
                $scope.objCBReceipt.currency = datas.currencyCode;
            }).error(function(datas) {
            });
        }

    });

    /**
     * **************** Bank / Cash Acct List *********** Dropdown in
     * selectivity ******************
     */
    $scope.getBankList = function() {
        $scope.tempList = CBRECEIPT.getBankList();
        $scope.tempList.then(function(data) {
            $scope.bankList = data;
        });
    };
    $scope.getCashList = function() {
        $scope.tempList = CBRECEIPT.getCashList();
        $scope.tempList.then(function(data) {
            $scope.cashList = data;
        });
    };

    /**
     * bc and tc amount calculation on header
     */
    $scope.bcToTcHdrAmtCalculation = function(bcamount) {
        debugger;

        if (bcamount != undefined && bcamount != 0 && bcamount != '') {
            // Preserve the currency-master exchange rate (e.g. AED 3.6725). Do NOT
            // back-calculate it from TC/BC -- that overwrote it with a rounded value.
            if ($scope.objCBReceipt.exchangeRate != undefined && $scope.objCBReceipt.exchangeRate != 0 && $scope.objCBReceipt.exchangeRate != "") {
                var tcAmt = Number((parseFloat(bcamount) * $scope.objCBReceipt.exchangeRate));
                $scope.objCBReceipt.tcAmountHdr = parseFloat($scope.checkIsNaN(tcAmt)).toFixed(2);
            } else {
                $scope.objCBReceipt.exchangeRate = 1;
                var bcAmt = Number((parseFloat(bcamount) * $scope.objCBReceipt.exchangeRate));
                $scope.objCBReceipt.tcAmountHdr = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            }
            // BC is the entered source -> set Local AED from it (3.6725).
            $scope.objCBReceipt.localAmount = $scope.cbrLocalAmtAed(
                $scope.objCBReceipt.tcAmountHdr, bcamount, $scope.objCBReceipt.currency);
        }

    }

    /**
     * tc and bc amount calculation on header
     */
    $scope.tcToBcHdrAmtCalculation = function(tcAmount) {
        debugger;
        // Cap TC to 2 decimals (covers paste of a 3+ decimal value). Typing up to
        // 2 decimals is left untouched so this doesn't fight the cursor on keyup.
        var tcStr = String(tcAmount);
        var dotIdx = tcStr.indexOf('.');
        if (dotIdx >= 0 && tcStr.length - dotIdx - 1 > 2) {
            tcAmount = parseFloat(tcAmount).toFixed(2);
            $scope.objCBReceipt.tcAmountHdr = tcAmount;
        }
        if ($scope.objCBReceipt.exchangeRate != 0 && $scope.objCBReceipt.exchangeRate != "") {
            // var bcAmt = Math.floor((parseFloat(tcAmount) /
            // $scope.objCBReceipt.exchangeRate)*1000)/1000;
            var bcAmt = Number(parseFloat(tcAmount) / $scope.objCBReceipt.exchangeRate);
            $scope.objCBReceipt.bcAmountHdr = parseFloat(bcAmt).toFixed(2);
        } else {
            $scope.objCBReceipt.exchangeRate = 1;
            var bcAmt = Number(parseFloat(tcAmount) / $scope.objCBReceipt.exchangeRate);
            // var bcAmt = isNaN(parseFloat(tcAmount)) /
            // isNaN($scope.objCBReceipt.exchangeRate)
            $scope.objCBReceipt.bcAmountHdr = parseFloat(bcAmt).toFixed(2);
        }
        // TC is the entered source -> set Local AED from it directly (3.6725).
        $scope.objCBReceipt.localAmount = $scope.cbrLocalAmtAed(
            $scope.objCBReceipt.tcAmountHdr, $scope.objCBReceipt.bcAmountHdr, $scope.objCBReceipt.currency);
    }
    $scope.checkIsNaN = function(value) {
        if (isNaN(value))
            value = 0

        return value;
    }

    // TC amount must match header-vs-detail only when header currency and every
    // detail row's currency are all the same. If any detail row is in a different
    // currency than the header, TC amounts naturally won't tie up, so skip that check.
    $scope.shouldValidateTCAmount = function() {
        var headerCurrency = $scope.objCBReceipt.currency;
        var allCurrenciesMatch = true;
        if ($scope.objCBReceipt.cshBankDetail && $scope.objCBReceipt.cshBankDetail.length > 0) {
            angular.forEach($scope.objCBReceipt.cshBankDetail, function(detail) {
                if (detail.currency && detail.currency != headerCurrency) {
                    allCurrenciesMatch = false;
                }
            });
        }
        return allCurrenciesMatch;
    }

    /**
     * AED local amount for CBR (header or a detail row), for ANY transaction currency.
     *  - When the transaction currency IS AED, local == TC exactly (TC is already the AED
     *    amount), so the TC and Local-AED columns always agree.
     *  - Otherwise local AED = BC amount x the fixed AED peg 3.6725.
     * Uses the literal 3.6725 (NOT $scope.localCurrencyExRate, which the server can return
     * imprecise, causing header/detail Local-Amount mismatches).
     */
    $scope.cbrLocalAmtAed = function(tcVal, bcVal, currency) {
        var tc = parseFloat(tcVal);
        var bc = parseFloat(bcVal);
        if (String(currency).toUpperCase().indexOf('AED') >= 0 && !isNaN(tc) && tc != 0) {
            return parseFloat(tc.toFixed(2));
        }
        var amount = (isNaN(bc) ? 0 : bc) * 3.6725;
        return parseFloat(amount.toFixed(2));
    };

    /**
     * AED is pegged -- always 3.6725, never a fetched/default/averaged rate.
     * Every place that sets an exchange rate (header or detail row, from a server
     * lookup, an invoice's own rate, or an average across invoices) routes the
     * result through this so AED can't end up at whatever the day's default happens
     * to be (e.g. 3.830).
     */
    $scope.resolveExgRate = function(currencyCode, fallbackRate) {
        if (String(currencyCode).toUpperCase().indexOf('AED') >= 0) {
            return 3.6725;
        }
        return fallbackRate;
    };

    /**
     * exchange rate calculation and fetch into bc amount,tc amount on header
     */
    $scope.calculateExchageRateHdr = function(excahgerate) {
        debugger;
        if (excahgerate > 0) {
            if (parseFloat(excahgerate) < $scope.objCBReceipt.fromCurrency || parseFloat(excahgerate) > $scope.objCBReceipt.toCurrency) {
                logger.logError("Please Enter Exchange Rate Between " + $scope.objCBReceipt.fromCurrency + " and " + $scope.objCBReceipt.toCurrency);
                $scope.objCBReceipt.exchangeRate = 0;
            } else {
                if (isNaN(parseFloat($scope.objCBReceipt.tcAmountHdr, 10))) {
                    debugger;
                    if (isNaN(parseFloat($scope.objCBReceipt.bcAmountHdr, 10))) {
                        var bcAmt = Math.floor(((isNaN(parseFloat($scope.objCBReceipt.tcAmountHdr, 10)) ? 0 : $scope.objCBReceipt.tcAmountHdr) / parseFloat(excahgerate)) * 100) / 100;
                        var tcAmt = Math.floor(((isNaN(parseFloat($scope.objCBReceipt.bcAmountHdr, 10)) ? 0 : $scope.objCBReceipt.bcAmountHdr) * parseFloat(excahgerate)) * 100) / 100;

                        $scope.objCBReceipt.tcAmountHdr = parseFloat(tcAmt).toFixed(2);
                        $scope.objCBReceipt.bcAmountHdr = parseFloat(bcAmt).toFixed(2);
                    } else {
                        var tcAmt = Math.floor(((isNaN(parseFloat($scope.objCBReceipt.bcAmountHdr, 10)) ? 0 : $scope.objCBReceipt.bcAmountHdr) * parseFloat(excahgerate)) * 100) / 100;
                        $scope.objCBReceipt.tcAmountHdr = parseFloat(tcAmt).toFixed(2);
                    }
                } else {
                    var bcAmt = Math.floor(((isNaN(parseFloat($scope.objCBReceipt.tcAmountHdr, 10)) ? 0 : $scope.objCBReceipt.tcAmountHdr) / parseFloat(excahgerate)) * 100) / 100;
                    $scope.objCBReceipt.bcAmountHdr = parseFloat(bcAmt).toFixed(2);
                }
            }
        } else {
            $scope.objCBReceipt.bcAmountHdr = parseFloat(0).toFixed(2);
        }

    }

    // cancel Functionality
    $scope.cancel = function() {
        debugger;
        $state.go("app.finance.transaction.cashbankreceipt");
    };

    $scope.cancelAgencyReceipt = function() {
        debugger;
        $state.go("app.finance.transaction.agencyreceipt");
    }
    // ///BL No List /////////////
    $scope.quotationDropDown = function() {
        $('#jvCode1').selectivity({
            ajax : {
                url : 'app/cashbankreceipt/getVoucherCode',
                dataType : 'json',
                minimumInputLength : 5,
                quietMillis : 250,
                params : function(term, offset) {
                    return {
                        jvcode : term,
                        page : 1 + Math.floor(offset / 30)
                    };
                },
                processItem : function(item) {
                    return {
                        id : item.id,
                        text : item.text
                    };
                },
                results : function(data, offset) {
                    console.log("journal")
                    console.log(data)
                    return {

                        results : data.lcbrBean,
                        more : (offset + data.lcbrBean.length > data.total_count)
                    };
                }
            },
            allowClear : true,
            placeholder : ' ',
            showSearchInputInDropdown : false,
            templates : {
                resultItem : function(item) {
                    return ('<div class="selectivity-result-item"  data-item-id="' + item.id + '">' + '<l>' + escape(item.text) + '</l>' + '</div>');
                }
            }
        });
    }
    $scope.quotationDropDown();
    $('#jvCode1').on('selectivity-selected', function(obj) {
        $scope.objCBReceipt.voucherNew = obj.id;
    });

    // ///End BL No List /////////////
    /**
     * 1st table ******************* cbp receipt detail
     * **********************************
     */
    
    $scope.userId = '';
    $scope.company = '';
    
    $scope.getDropdownValuesCom = function() {
    	if(!$scope.edit){
    $http.get('app/dashboard/getUserObj').success(function(datas) {
        $scope.userId = datas.userId;
        $scope.company = datas.companyCode;
        $scope.agent = datas.agent;
        $scope.getDropdownValues();
        }).error(function(datas) {
        });
    	}
    }
    $scope.getDropdownValuesCom();
    
    $scope.getDropdownValues = function() {
        

        $http.get('app/purchaseinvoice/getAccountListBR').success(function(datas) {
            $scope.accountList = datas;
            $scope.accountListData.push($scope.accountList);
        }).error(function(datas) {
        });
        $http.get('app/commonUtility/getAgentAccountList').success(function(datas) {
            $scope.agentaccountList = datas;
        }).error(function(datas) {
        });

        $http.get('app/purchaseinvoice/getCurrencyList').success(function(datas) {
            $scope.currencyList = datas;
        }).error(function(datas) {
        });

        $http.get('app/purchaseinvoice/getSubGroupList').success(function(datas) {
            $scope.subgroupList = datas;
        }).error(function(datas) {
        });

        // commented as per abbas request
        /*
         * $http.get('app/commonUtility/getSubAccountCodeList').success(function(datas) {
         * $scope.subAccountCodeList = datas.commonUtilityBean;
         * }).error(function(datas) { });
         */

        $http.get('app/commonUtility/getVoyageList').success(function(datas) {
            $scope.voyageList = datas;
        }).error(function(datas) {
        });

        $http.get('app/commonUtility/getVesselList').success(function(datas) {
            $scope.vesselList = datas;
        }).error(function(datas) {
        });

        $http.get('app/commonUtility/getSectorList').success(function(datas) {
            $scope.sectorList = datas;
        }).error(function(datas) {
        });

        $http.get('app/jvTariff/getJvPartner').success(function(datas) {
            $scope.jvtypeList = datas.lJvTariffBean;
        }).error(function(data) {
        });
        $http.get('app/commonUtility/getEmployeeList').success(function(datas) {
            $scope.employeeList = datas;
        }).error(function(datas) {
        });

        $http.get('app/commonUtility/getPortList').success(function(datas) {
            $scope.portList = datas;
        }).error(function(datas) {
        });

        $http.get('app/commonUtility/getDepartmentList').success(function(datas) {
            $scope.departmentList = datas;
        }).error(function(datas) {
        });

        $http.get('app/cashbankreceipt/getAgentHdrList').success(function(datas) {
            $scope.agentListHdr = datas;
         
            if($scope.agent || $scope.company=='C0029' || $scope.company=='C0028'){
                $scope.objCBReceipt.subAccountCode = datas[0].id;    
            }
        }).error(function(datas) {
        });

        $http.get('app/commonUtility/getAgentList').success(function(datas) {
            $scope.agentList = datas;
        }).error(function(datas) {
        });

        $http.get('app/commonUtility/getCountryList').success(function(datas) {
            $scope.countryList = datas;
        }).error(function(datas) {
        });

        $http.get('app/commonUtility/getCustomerList').success(function(datas) {
            $scope.customerList = datas;
        }).error(function(datas) {
        });

        $http.get('app/commonUtility/getDesignationList').success(function(datas) {
            $scope.designationList = datas;
        }).error(function(datas) {
        });

        $http.get('app/commonUtility/getSupplierList').success(function(datas) {
            $scope.supplierList = datas;
        }).error(function(datas) {
        });
        
        
/*
 * $scope.companyListHdrDtlAR = [ { id : 'C0001', text : 'MARSALINER-FDR' } ];
 */
      
      // $scope.objCBReceipt.companyCode = 'C0001'; 
        $http.get('app/usermaster/getCompanyList?formCode=' + $('#form_code_id').val()).success(function(datas) {
            debugger;
            $scope.companyList = datas;
            $scope.companyListHdrDtlAR = datas;
           /* 
             * var index = $scope.companyList.findIndex(function(o){ return o.id
             * === 'C0029'; }) if (index !== -1)
             * $scope.companyList.splice(index, 1);
             
            
            if($scope.company=='C0001'){
             
                var foundItemDest = $filter('filter')($scope.companyList, {
                    baseCompany : 1
                    
                })[0];
            
                $scope.companyListHdrDtlAR = datas;
                
                   
                     * if($scope.userId == 'E708'){ $scope.companyListHdrDtlAR =
                     * datas; }else{ $scope.companyListHdrDtlAR = [ { id :
                     * 'C0001', text : 'MARSALINER-FDR' } ]; }
                     
          
            }
            if($scope.company=='C0028'){
                $scope.companyListHdrDtlAR = [ {
                    id : 'C0001',
                    text : 'MARSALINER-FDR'
                } ];
            var foundItemDest = $filter('filter')($scope.companyList, {
                id : 'C0028'
            })[0];

        }
            if($scope.company=='C0029'){
                $scope.companyListHdrDtlAR = datas;

                var foundItemDest = $filter('filter')($scope.companyList, {
                    id : 'C0029'
                })[0];

                }
            $scope.objCBReceipt.companyCode = foundItemDest.id;*/
            //$scope.objCBReceipt.companyCode =  $scope.objCBReceipt.companyCode; 
        }).error(function(datas) {
        });
        
    }
    $scope.getDropdownValues();

    $scope.loadCBRcptTable = function() {
        cashBankReceiptDetail = {
            siNo : 1,
            subgroupcode : '',
            acctName : '',
            subAccountCode : '',
            shortDetail : '',
            currency : '',
            exgRate : '',
            bcamount : '',
            tcamount : '',
            fromCurrency : 0.0,
            toCurrency : 0.0,
            voyageCode : '',
            vesselCode : '',
            sectorCode : '',
            employeeCode : '',
            portCode : '',
            portSequence : '',
            departmentCode : '',
            agentCode : '',
            countryCode : '',
            customerCode : '',
            supplierCode : '',
            designationCode : '',
            costCenter : '',
            companyCode : $scope.company,
            quantityGO : '',
            quantityFO : '',
            isTradeDebtors : false,
            isVoyage : false,
            isJvType : false,

            isVessel : false,
            isService : false,
            isEmployee : false,
            isPort : false,
            isDepartment : false,
            isAgent : false,
            isLocation : false,
            isCustomer : false,
            isSupplier : false,
            isDesignation : false,
            isCostCenter : false,
            isCompany : false,
            isQuantityGO : false,
            isQuantityFO : false,
            isPortSequence : false,
            isSubAccountCode : false,
            isTCDisable : false,
            isBCDisable : false,
            attributeList : [],
            cbInvoiceDtl : []
        };
        $scope.objCBReceipt.cshBankDetail.push(cashBankReceiptDetail);

    };

    $scope.loadCBRcptTable();

    $scope.addCBRcptDtlRow = function(tables) {
        var len = tables.length;
        var table = {};
        table = {
            siNo : 1,
            subgroupcode : '',
            acctName : '',
            subAccountCode : '',
            shortDetail : '',
            currency : '',
            exgRate : '',
            bcamount : '',
            tcamount : '',
            voyageCode : '',
            vesselCode : '',
            sectorCode : '',
            employeeCode : '',
            portCode : '',
            portSequence : '',
            departmentCode : '',
            agentCode : '',
            countryCode : '',
            customerCode : '',
            supplierCode : '',
            designationCode : '',
            costCenter : '',
            companyCode : $scope.objCBReceipt.companyCode,
            quantityGO : '',
            quantityFO : '',
            isTradeDebtors : false,
            isVoyage : false,
            isJvType : false,

            isVessel : false,
            isService : false,
            isEmployee : false,
            isPort : false,
            isDepartment : false,
            isAgent : false,
            isLocation : false,
            isCustomer : false,
            isSupplier : false,
            isDesignation : false,
            isCostCenter : false,
            isCompany : false,
            isQuantityGO : false,
            isQuantityFO : false,
            isPortSequence : false,
            isSubAccountCode : false,
            isExDisable : false,
            isTCDisable : false,
            isBCDisable : false,
            attributeList : [],
            cbInvoiceDtl : []
        };
        table.siNo = len + 1;
        tables.push(table);
    };

    $scope.removeCBRcptRow = function(table) {
        $scope.tablerow = [];
        angular.forEach(table, function(row, index) {
            var check = row.select;
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            } else {

            }
        });
        $scope.objCBReceipt.cshBankDetail = $scope.tablerow;
        $scope.totalAmountCalculation();

    };

    $scope.$watch('objCBReceipt.companyCode', function (newVal) {
        if (newVal) {
            angular.forEach($scope.objCBReceipt.cshBankDetail, function (row) {
                if (!row.companyCode) {
                    row.companyCode = newVal;
                }
            });
        }
    });
    
    
    /**
     * bc to tc amount calculation on detail table
     */
    $scope.BCtoTCAmountCalculationForPartyAccountDetTbl = function(bcAmount, trIndex, row) {
        /*
         * if(bcAmount!=undefined && bcAmount!=0 && bcAmount!=''){
         * if(row.exgRate!=undefined && row.exgRate!=0 && row.exgRate!=""){ var
         * tcamount =Number((parseFloat(bcAmount) *row.exgRate)); row.tcamount =
         * parseFloat($scope.checkIsNaN(tcamount)).toFixed(3);
         * $scope.totalAmountCalculation(); }else{
         * $scope.objCBReceipt.exchangeRate=1; var bcAmt =
         * Number((parseFloat(bcAmount) * row.exgRate)); row.tcamount =
         * parseFloat($scope.checkIsNaN(bcAmt)).toFixed(3);
         * $scope.totalAmountCalculation(); } }
         */
        if (bcAmount != undefined && bcAmount != 0 && bcAmount != '') {
            // Preserve the row's currency-master rate (e.g. AED 3.6725); do NOT
            // back-calculate it from TC/BC (that rounded it to 3dp).
            if (row.exgRate != undefined && row.exgRate != 0 && row.exgRate != "") {
                var tcamount = Number((parseFloat(bcAmount) * row.exgRate));
                row.tcamount = parseFloat($scope.checkIsNaN(tcamount)).toFixed(2);
                $scope.totalAmountCalculation();
            } else {
                row.exgRate = 1;
                var bcAmt = Number((parseFloat(bcAmount) * row.exgRate));
                row.tcamount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
                $scope.totalAmountCalculation();
            }
            // BC is the entered source -> set Local AED from it (3.6725).
            row.localAmount = $scope.cbrLocalAmtAed(row.tcamount, bcAmount, row.currency);
            $scope.totalAmountCalculation();
        }

    }
    /**
     * tc to bc amount calculation on detail table
     */
    $scope.TCtoBCAmountCalculationForPartyAccountDetTbl = function(tcAmount, trIndex, row) {
        debugger;
        // Cap TC to 2 decimals (covers paste of a 3+ decimal value). Typing up to
        // 2 decimals is left untouched so this doesn't fight the cursor on keyup.
        var tcStr = String(tcAmount);
        var dotIdx = tcStr.indexOf('.');
        if (dotIdx >= 0 && tcStr.length - dotIdx - 1 > 2) {
            tcAmount = parseFloat(tcAmount).toFixed(2);
            row.tcamount = tcAmount;
        }
        if (row.exgRate != 0 && row.exgRate != "") {
            var bcAmt = Number(parseFloat(tcAmount) / parseFloat(row.exgRate));
            row.bcamount = parseFloat(bcAmt).toFixed(2);
            var bcAmt1 = Number(parseFloat(tcAmount) / row.exgRate);
            row.bcamount = parseFloat(bcAmt1).toFixed(2);
            $scope.totalAmountCalculation();
        } else {
            row.exgRate = 1.0;
            // var bcAmt = Math.floor((parseFloat(tcAmount) /
            // row.exgRate)*100/100);
            var bcAmt = Number(parseFloat(tcAmount) / row.exgRate);
            row.bcamount = parseFloat(bcAmt).toFixed(2);
            $scope.totalAmountCalculation();
        }
        // TC is the entered source -> set Local AED from it directly (3.6725).
        row.localAmount = $scope.cbrLocalAmtAed(row.tcamount, row.bcamount, row.currency);
        $scope.totalAmountCalculation();
    }

    /**
     * exchange rate calculation and fetch into bc amount,tc amount on detail
     * table
     */
    $scope.calculationExchangeRateOnDtlTable = function(exchagerate, index, row) {
        if (exchagerate > 0) {
            if (parseFloat(exchagerate) < row.fromCurrency || parseFloat(exchagerate) > row.toCurrency) {
                logger.logError("Please Enter Exchange Rate Between " + row.fromCurrency + " and " + row.toCurrency);
                row.exgRate = 0;
            } else {
                if (isNaN(parseFloat(row.tcamount, 10))) {
                    if (isNaN(parseFloat(row.bcamount, 10))) {
                        var bcAmt = Math.floor(((isNaN(parseFloat(row.tcamount, 10)) ? 0 : row.tcamount) / parseFloat(exchagerate)) * 100) / 100;
                        var tcAmt = Math.floor(((isNaN(parseFloat(row.bcamount, 10)) ? 0 : row.bcamount) * parseFloat(exchagerate)) * 100) / 100;

                        row.bcamount = parseFloat(bcAmt).toFixed(2);
                        row.tcamount = parseFloat(tcAmt).toFixed(2);
                    } else {
                        var tcAmt = Math.floor(((isNaN(parseFloat(row.bcamount, 10)) ? 0 : row.bcamount) * parseFloat(exchagerate)) * 100) / 100;
                        row.tcamount = parseFloat(tcAmt).toFixed(2);
                    }
                } else {
                    var bcAmt = Math.floor(((isNaN(parseFloat(row.tcamount, 10)) ? 0 : row.tcamount) / parseFloat(exchagerate)) * 100) / 100;
                    row.bcamount = parseFloat(bcAmt).toFixed(2);
                }
                $scope.totalAmountCalculation();
            }

        } else {
            row.bcamount = 0;
            $scope.totalAmountCalculation();
        }
    }

    $scope.totalAmountCalculation = function(allobcamounts) {
        debugger;
        var cbrDtlPartyAcctRowDatas = $scope.objCBReceipt.cshBankDetail;
        var bcAmt = 0, tcAmt = 0,localAmt=0;
        angular.forEach(cbrDtlPartyAcctRowDatas, function(item, key) {
            var cbpTblRowData = cbrDtlPartyAcctRowDatas[key];

            bcAmt = bcAmt + parseFloat(item.bcamount);
            tcAmt = tcAmt + parseFloat(item.tcamount);
            localAmt = localAmt + parseFloat(item.localAmount);

     /*       if(allobcamounts!=undefined && allobcamounts!=''){
            $scope.cbRcptDtlTotalAmt.allocamounts=allobcamounts;
          
            if($scope.cbRcptDtlTotalAmt.allocamounts!=bcAmt){
                logger.logError("Allocating invoice amount is not matched with bc amount.")
                $scope.objCBReceipt.cshBankDetail[key].exgRate=0;
                $scope.objCBReceipt.cshBankDetail[key].tcamount=0;
                $scope.objCBReceipt.cshBankDetail[key].bcamount=0;
            }
        }*/
            $scope.cbRcptDtlTotalAmt.totalBCAmount = bcAmt.toFixed(2);
            $scope.cbRcptDtlTotalAmt.totalTCAmount = tcAmt.toFixed(2);
            $scope.cbRcptDtlTotalAmt.totalLocalAmount = localAmt.toFixed(2);

        });
        if (cbrDtlPartyAcctRowDatas && cbrDtlPartyAcctRowDatas.length > 0) {
            $scope.objCBReceipt.bcAmountHdr = $scope.cbRcptDtlTotalAmt.totalBCAmount;
            $scope.objCBReceipt.localAmount = $scope.cbRcptDtlTotalAmt.totalLocalAmount;
            $scope.syncHdrTcAmount();
        }
    }

    // Header TC is in the cash/bank account's currency, while each row's TC is in that row's
    // own currency. Add the row TCs only when every row shares the header currency; otherwise
    // convert the BC total at the header rate (same rule as Cash/Bank Payment).
    $scope.syncHdrTcAmount = function() {
        if ($scope.shouldValidateTCAmount()) {
            $scope.objCBReceipt.tcAmountHdr = $scope.cbRcptDtlTotalAmt.totalTCAmount;
            return;
        }
        var bcTotal = parseFloat($scope.cbRcptDtlTotalAmt.totalBCAmount) || 0;
        var rate = parseFloat($scope.resolveExgRate($scope.objCBReceipt.currency, $scope.objCBReceipt.exchangeRate));
        if (rate > 0) {
            $scope.objCBReceipt.tcAmountHdr = (Math.round(bcTotal * rate * 100) / 100).toFixed(2);
        }
    };

    // The cash/bank account (and so its currency and rate) can be picked or changed after
    // the rows are filled, so the header TC has to follow.
    $scope.$watchCollection('[objCBReceipt.currency, objCBReceipt.exchangeRate]', function() {
        if (parseFloat($scope.cbRcptDtlTotalAmt.totalBCAmount)) {
            $scope.syncHdrTcAmount();
        }
    });

    /*
     * $scope.totalAmountCalculation= function(){ var cbrDtlPartyAcctRowDatas =
     * $scope.objCBReceipt.cshBankDetail; var bcAmt=0,tcAmt=0, totalBCAmt=0.0,
     * totalTCAmt=0.0;
     * 
     * angular.forEach(cbrDtlPartyAcctRowDatas, function (item, key) {
     * if(cbrDtlPartyAcctRowDatas[key].bcamount!="" ||
     * cbrDtlPartyAcctRowDatas[key].tcamount!=""){ bcAmt +=
     * parseFloat(cbrDtlPartyAcctRowDatas[key].bcamount); tcAmt +=
     * parseFloat(cbrDtlPartyAcctRowDatas[key].tcamount);
     *  } });
     * 
     * totalBCAmt+=bcAmt; totalTCAmt+=tcAmt;
     * 
     * $scope.cbRcptDtlTotalAmt.totalBCAmount=totalBCAmt.toFixed(2);
     * $scope.cbRcptDtlTotalAmt.totalTCAmount=totalTCAmt.toFixed(2); }
     */

    /**
     * Edit - fetch the details on Edit with "Voucher No"
     */

    if ($scope.edit || $scope.isView) {
        $http.get('app/cashbankreceipt/getReceiptVoucherDetailforEdit?voucherNo=' + voucherNo + '&_=' + new Date().getTime()).success(function(data) {
            $scope.isEdit1 = true;
            // Suppress the tableCtrlCR voyage-watch auto-fill during this load so each
            // detail row's SAVED sector/vessel is preserved (not clobbered by the voyage
            // default). Cleared shortly after load so genuine user voyage changes still fill.
            $scope.cbrRowLoading = true;
            $timeout(function() { $scope.cbrRowLoading = false; }, 900);
            debugger;
            console.log("data::::::::::::::::::::::::::::::::::::::VIEW AND EDIT DATA::::::::::::::");
            console.log(data);
//            $scope.objCBReceipt = data;
//            $scope.objCBReceipt.companyCode = data.companyCode;
//            if ($scope.objCBReceipt.paymentMode == "B") {
//                $scope.cashList = [];
//                $scope.bankList = data.lCashBankAccountList;
//                $scope.objCBReceipt.bankAcc = data.accountName;
//                $scope.objCBReceipt.accountName = data.accountName;
//
//            } else {
//                $scope.bankList = [];
//                $scope.cashList = data.lCashBankAccountList;
//                $scope.objCBReceipt.cashAcc = data.accountName;
//                $scope.objCBReceipt.accountName = data.accountName;
//
//            }
//
//            // Recompute from the just-loaded TC/BC/currency rather than trusting
//            // whatever localAmount was persisted (can be stale from before a fix,
//            // or saved while currency wasn't resolved correctly yet).
//            $scope.objCBReceipt.localAmount = $scope.cbrLocalAmtAed(
//                $scope.objCBReceipt.tcAmountHdr,
//                $scope.objCBReceipt.bcAmountHdr,
//                $scope.objCBReceipt.currency);
//
//            $scope.totalAmountCalculation();
//            $scope.receipt = true;
			$scope.objCBReceipt = data;
			$scope.objCBReceipt.companyCode = data.companyCode;
			if ($scope.objCBReceipt.paymentMode == "B") {
				$scope.cashList = [];
				$scope.objCBReceipt.bankAcc = data.accountName;
				$scope.objCBReceipt.accountName = data.accountName;
				$http.get('app/cashbankreceipt/getBankDrpDwnwithcomp?companyCode=' + data.companyCode).success(function(res) {
					$scope.bankList = res.banklist;
				});
			} else {
				$scope.bankList = [];
				$scope.objCBReceipt.cashAcc = data.accountName;
				$scope.objCBReceipt.accountName = data.accountName;
				$http.get('app/cashbankreceipt/getCashDrpDwnwithcomp?companyCode=' + data.companyCode).success(function(res) {
					$scope.cashList = res.cashlist;
				});
			}

			$scope.objCBReceipt.localAmount = $scope.cbrLocalAmtAed(
				$scope.objCBReceipt.tcAmountHdr,
				$scope.objCBReceipt.bcAmountHdr,
				$scope.objCBReceipt.currency);

			$scope.totalAmountCalculation();
			$scope.receipt = true;
        }).error(function(data) {
        });
    }

    /***************************************************************************
     * save functionality
     * ******************************************************************************************
     */
    $scope.logValidExgRateErrorMessage = "";

//    $scope.submit = function(cashBankReceiptForm) {
//        // $('#addBtn,#updateBtn').attr('disabled',true);
//        if (new validationService().checkFormValidity($scope.cashBankReceiptForm)) {
//         if ($scope.objCBReceipt.files!=null) {
//             if ($scope.objCBReceipt.files.length > 0) {
//                  $scope.save(cashBankReceiptForm);
//             }else{
//               logger.logError("The Supporting file is not uploaded.");
//             }
//         }else{
//              logger.logError("The Supporting file is not uploaded.");
//           }  
//        } else {
//            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.cashBankReceiptForm.$validationSummary), 5500, 'trustedHtml');
//            $('#addBtn,#updateBtn').attr('disabled', false);
//        }
//    };
    
    $scope.submit = function(cashBankReceiptForm) {
        if (new validationService().checkFormValidity($scope.cashBankReceiptForm)) {

            // DIRECTLY SAVE — no file checking
            $scope.save(cashBankReceiptForm);

        } else {
            toaster.pop(
                'error',
                "Please fill the required fields",
                logger.getErrorHtmlNew($scope.cashBankReceiptForm.$validationSummary),
                5500,
                'trustedHtml'
            );
            $('#addBtn,#updateBtn').attr('disabled', false);
        }
    };

    
    // SAVE DRAFT
    
    $scope.saveDraft = function(cashBankReceiptForm) {
        // $('#addBtn,#updateBtn').attr('disabled',true);
        if (new validationService().checkFormValidity($scope.cashBankReceiptForm)) {
           if ($scope.objCBReceipt.files!=null) {
              if ($scope.objCBReceipt.files.length > 0) {
                  $scope.saveDraftMain(cashBankReceiptForm);
              }else{
                  logger.logError("The Supporting file is not uploaded.");
              }
           }else{
               logger.logError("The Supporting file is not uploaded.");
           }  
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.cashBankReceiptForm.$validationSummary), 5500, 'trustedHtml');
            $('#addBtn,#updateBtn').attr('disabled', false);
        }
    };

    $scope.submitAgentReceipt = function(cashBankReceiptForm) {
        if (new validationService().checkFormValidity($scope.cashBankReceiptForm)) {
            $scope.saveAgentReceipt(cashBankReceiptForm);
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.cashBankReceiptForm.$validationSummary), 5500, 'trustedHtml');
        }
    };
    
    $scope.save = function() {
        // $scope.objCBReceipt.cbReceiptDate = $("#txtReceiptDate").val();
        $scope.objCBReceipt.chequeDate = $("#txtChequeDate").val();
        
        if($scope.objCBReceipt.bankMode=='CHEQUE' && $scope.objCBReceipt.pmtType=='B'){
        if (!$scope.objCBReceipt.chequeNO) {
            logger.logError("Cheque No is Required");
            return;
        }
        if (!$scope.objCBReceipt.chequeDate) {
            logger.logError("Cheque Date is Required");
            return;
        }
        }
        console.log("compay")
        var accountcheck1=false,accountcheck2=0,accountcheck3=false,accountcheck4=false;
        var accountcheck;
        for(var i=0;i<$scope.objCBReceipt.cshBankDetail.length;i++){
            var accountcheck=$scope.objCBReceipt.cshBankDetail[i].acctName
           
            if(accountcheck=='10080001'){
            accountcheck1=$scope.objCBReceipt.cshBankDetail[i].isTradeDebtors;
            accountcheck2=$scope.objCBReceipt.cshBankDetail[i].cbInvoiceDtl.length;
            }
            if(accountcheck1==true && accountcheck2>0){
                accountcheck3=true
            }
            if((accountcheck1==true && accountcheck2==0) || (accountcheck1==true && $scope.objCBReceipt.cshBankDetail[i].bcamount==0)){
                accountcheck4=true
            }
        }
       // if ($scope.files.length > 0 || ($scope.objCBReceipt.userId ="E312" ||
        // $scope.objCBReceipt.userId =="E365")) {
// if ($scope.files.length > 0) {
        var locakedclosevoyage=false;
    	if($scope.objCBReceipt.lockedvoyages==true &&  parseFloat($scope.cbRcptDtlTotalAmt.totalBCAmount)>500){
    		locakedclosevoyage=true;
    	}
    	if(!locakedclosevoyage){
            var isExgRateValid = $scope.validateExchangeRate($scope.objCBReceipt);
            if (parseFloat($scope.objCBReceipt.bcAmountHdr) !=0 && parseFloat($scope.cbRcptDtlTotalAmt.totalBCAmount) !=0){
            if (isExgRateValid) {
                if (parseFloat($scope.objCBReceipt.bcAmountHdr) == parseFloat($scope.cbRcptDtlTotalAmt.totalBCAmount)) {
                var tcCheckNeeded = $scope.shouldValidateTCAmount();
                if (!tcCheckNeeded || parseFloat($scope.objCBReceipt.tcAmountHdr) == parseFloat($scope.cbRcptDtlTotalAmt.totalTCAmount)) {
                    console.log("send data")
                    console.log($scope.objCBReceipt)
                    /* if(!$scope.edit){ */
                    if (accountcheck3){
                    $http.post('app/cashbankreceipt/saveCashBankReceiptData', $scope.objCBReceipt).success(function(result) {
                        console.log("result")
                        console.log(result)
                      

                            result.code = result.sReceiptCode;
                        
                        if($scope.files.length==0){
                            $scope.files.push( $scope.objCBReceipt.files) 
                            
                        }
                           if ($scope.files.length > 0) {

                                angular.forEach($scope.files, function(files, index) {
                                    var frmData = new FormData();
                                    frmData.append("file", files);
                                    frmData.append("quotation", result.code);
                                    $.ajax({
                                        type : "POST",
                                        url : "app/cashbankreceipt/saveuploadfile",
                                        data : frmData,
                                        contentType : false,
                                        processData : false,
                                        success : function(result) {
                                           
                                        }
                                    });
                                });

                            }else {
                              logger.logError("Please Select the File and Click Plus Button");
                            }
						if (result.success && $scope.files.length >= 1) {
							$('#addBtn,#updateBtn').attr('disabled', false);
							logger.logSuccess("File Created successfully!");
							logger.logSuccess("Cash Bank Receipt Mail Send Successfully!");
							//$location.path("/transaction/"+cbrTok+"/list");
							$state.go("app.finance.transaction."+cbrTok);
									var voucherNo = result.sReceiptCode;
									$timeout(function() {
										var url = 'app/cashbankreceipt/print?voucherNo=' + voucherNo;
										var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
										wnd.print();
									}, 1000);
								
							
                        } else {
                            if (result.message != '') {
                                logger.logError(result.message);
                            } else {
                                logger.logError("Receipt Code Already Exist");
                            }
                            $('#addBtn,#updateBtn').attr('disabled', false);

                        }

                    }).error(function(data) {
                        $('#addBtn,#updateBtn').attr('disabled', false);
                        console.log(data);
                    });
                    }else if (!accountcheck4){
                        $http.post('app/cashbankreceipt/saveCashBankReceiptData', $scope.objCBReceipt).success(function(result) {
                            console.log("result")
                            console.log(result)
                          
if($scope.files.length==0){
    $scope.files.push( $scope.objCBReceipt.files) 
    
}
                                result.code = result.sReceiptCode;
                               if ($scope.files.length > 0) {

                                    angular.forEach($scope.files, function(files, index) {
                                        var frmData = new FormData();
                                        frmData.append("file", files);
                                        frmData.append("quotation", result.code);
                                        $.ajax({
                                            type : "POST",
                                            url : "app/cashbankreceipt/saveuploadfile",
                                            data : frmData,
                                            contentType : false,
                                            processData : false,
                                            success : function(result) {
                                               
                                            }
                                        });
                                    });

                                }else {
                                  logger.logError("Please Select the File and Click Plus Button");
                                }
                            if (result.success && $scope.files.length >= 1) {
                                $('#addBtn,#updateBtn').attr('disabled', false);
                                logger.logSuccess("File Created successfully!");
                                logger.logSuccess("Cash Bank Receipt Mail Send Successfully!");
                                //$location.path("/transaction/"+cbrTok+"/list");
                                $state.go("app.finance.transaction."+cbrTok);
                                        var voucherNo = result.sReceiptCode;
                                        $timeout(function() {
                                            var url = 'app/cashbankreceipt/print?voucherNo=' + voucherNo;
                                            var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                                            wnd.print();
                                        }, 1000);
                                    
                                
                            } else {
                                if (result.message != '') {
                                    logger.logError(result.message);
                                } else {
                                    logger.logError("Receipt Code Already Exist");
                                }
                                $('#addBtn,#updateBtn').attr('disabled', false);

                            }

                        }).error(function(data) {
                            $('#addBtn,#updateBtn').attr('disabled', false);
                            console.log(data);
                        });
                    }
                    else{
                        logger.logError("Please select invoice allocation for Trade Debitor account and bc amount would not be zero to save!..");
                    }
                    /*
                     * }else{
                     * $http.post('app/cashbankreceipt/updateCashBankReceiptData',
                     * $scope.objCBReceipt).success(function(result) { if
                     * (result == false) {
                     * $('#addBtn,#updateBtn').attr('disabled',false);
                     * logger.logError("Receipt Code Already Exist"); } else {
                     * $('#addBtn,#updateBtn').attr('disabled',false);
                     * logger.logSuccess("Updated successfully");
                     * $location.path("/transaction/cashbankreceipt/list"); }
                     * 
                     * }).error(function(data) { console.log(data);
                     * $('#addBtn,#updateBtn').attr('disabled',false); }); }
                     */
                } else {
                    logger.logError("TC Amount doesn't match !..");
                    $('#addBtn,#updateBtn').attr('disabled', false);
                }
                } else {
                    logger.logError("Amount doesn't match !..");
                    $('#addBtn,#updateBtn').attr('disabled', false);
                }
            } else {
                logger.logError($scope.logValidExgRateErrorMessage);
            }
            }else {
                logger.logError("Amount is not to be zero!..");
                $('#addBtn,#updateBtn').attr('disabled', false);
            }
    	}else{
     	   logger.logError("The selected voyage is closed in the wpr. And the Total amount is above $500");
        }

// }

        /*
         * else { logger.logError("Please Select the File and Click Plus
         * Button"); }
         */

        // }
    }

    // draft

    $scope.saveDraftMain = function() {
        
        $scope.objCBReceipt.chequeDate = $("#txtChequeDate").val();
        
        var locakedclosevoyage=false;
        
        if($scope.objCBReceipt.lockedvoyages==true &&  parseFloat($scope.cbRcptDtlTotalAmt.totalBCAmount)>500){
        	locakedclosevoyage=true;
        }
            	
           	if(!locakedclosevoyage){
        
        var isExgRateValid = $scope.validateExchangeRate($scope.objCBReceipt);
        if(isExgRateValid){
            if (parseFloat($scope.objCBReceipt.bcAmountHdr) == parseFloat($scope.cbRcptDtlTotalAmt.totalBCAmount)) {
            var tcCheckNeeded = $scope.shouldValidateTCAmount();
            if (!tcCheckNeeded || parseFloat($scope.objCBReceipt.tcAmountHdr) == parseFloat($scope.cbRcptDtlTotalAmt.totalTCAmount)) {
                $http.post('app/cashbankreceipt/saveCashBankReceiptDataDraft', $scope.objCBReceipt).success(function(result) {
                    if (result.success) {

                        result.code = result.sReceiptCode;
                        if ($scope.files.length > 0) {

                            angular.forEach($scope.files, function(files, index) {
                                var frmData = new FormData();
                                frmData.append("file", files);
                                frmData.append("quotation", result.code);
                                $.ajax({
                                    type : "POST",
                                    url : "app/Quotation/saveuploadfile",
                                    data : frmData,
                                    contentType : false,
                                    processData : false,
                                    success : function(result) {
                                        logger.logSuccess("Created successfully!");
                                        $location.path("/transaction/"+cbrTok+"/list");
                                    }
                                });
                            });

                        }

                        logger.logSuccess("Cash Bank Receipt draft successfully");
                        $location.path("/transaction/"+cbrTok+"/list");

                        $('#addBtn,#updateBtn').attr('disabled', false);

                        var voucherNo = result.sReceiptCode;
                        /*
                         * $timeout(function() { var url =
                         * 'app/cashbankreceipt/print?voucherNo=' + voucherNo;
                         * var wnd = window.open(url, 'Simatech',
                         * 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                         * wnd.print(); }, 1000);
                         */
                    } else {
                        if(result.message!=''){
                            logger.logError(result.message);  
                        }else
                        logger.logError("Receipt Code Already Exist");
                        $('#addBtn,#updateBtn').attr('disabled', false);
                    }

                }).error(function(data) {
                    $('#addBtn,#updateBtn').attr('disabled', false);
                    console.log(data);
                }); 
            }else {
                logger.logError("TC Amount doesn't match !..");
            }
            }else {
                logger.logError("Amount doesn't match !..");
// $('#addBtn,#updateBtn').attr('disabled', false);
            }
        } else {
            logger.logError($scope.logValidExgRateErrorMessage);
        }
           	}else{
         	   logger.logError("The selected voyage is closed in the wpr. And the Total amount is above $500");
            }
        
        // } else {
        // logger.logError("Please Select the File");
        // }
        /*
         * }else{
         * $http.post('app/cashbankreceipt/updateCashBankReceiptDataDraft',
         * $scope.objCBReceipt).success(function(result) { if (result == false) {
         * $('#addBtn,#updateBtn').attr('disabled',false);
         * logger.logError("Receipt Code Already Exist"); } else {
         * $('#addBtn,#updateBtn').attr('disabled',false);
         * logger.logSuccess("Updated successfully");
         * $location.path("/transaction/cashbankreceipt/list"); }
         * 
         * }).error(function(data) { console.log(data);
         * $('#addBtn,#updateBtn').attr('disabled',false); }); }
         */

    }

    $scope.saveAgentReceipt = function() {
        debugger;
        // $scope.objCBReceipt.cbReceiptDate = $("#txtReceiptDate").val();

        $scope.objCBReceipt.chequeDate = $("#txtChequeDate").val();
        $scope.objCBReceipt.isAgent = 'Y';
        $scope.objCBReceipt.paymentMode = 'A';
        $scope.objCBReceipt.accountName = '10090017';
        var locakedclosevoyage=false;
        
        if($scope.objCBReceipt.lockedvoyages==true &&  parseFloat($scope.cbRcptDtlTotalAmt.totalBCAmount)>500){
        	locakedclosevoyage=true;
        }

        if(!locakedclosevoyage){
        if ($scope.agentviewonly == true) {
            if ($scope.files.length > 0) {
                var isExgRateValid = $scope.validateExchangeRate($scope.objCBReceipt);
                if (isExgRateValid) {
                    if (parseFloat($scope.objCBReceipt.bcAmountHdr) !=0 && parseFloat($scope.cbRcptDtlTotalAmt.totalBCAmount) !=0){
                    if (parseFloat($scope.objCBReceipt.bcAmountHdr) == parseFloat($scope.cbRcptDtlTotalAmt.totalBCAmount)) {
                    var tcCheckNeeded = $scope.shouldValidateTCAmount();
                    if (!tcCheckNeeded || parseFloat($scope.objCBReceipt.tcAmountHdr) == parseFloat($scope.cbRcptDtlTotalAmt.totalTCAmount)) {
                        console.log("send data")
                        console.log($scope.objCBReceipt)
                        /* if(!$scope.edit){ */
                        $http.post('app/cashbankreceipt/saveAgencyReceiptData', $scope.objCBReceipt).success(function(result) {
                            console.log("result")
                            console.log(result)
                            if (result.success) {

                                result.code = result.sReceiptCode;
                                if ($scope.files.length > 0) {

                                    angular.forEach($scope.files, function(files, index) {
                                        var frmData = new FormData();
                                        frmData.append("file", files);
                                        frmData.append("quotation", result.code);
                                        $.ajax({
                                            type : "POST",
                                            url : "app/Quotation/saveuploadfile",
                                            data : frmData,
                                            contentType : false,
                                            processData : false,
                                            success : function(result) {
                                                logger.logSuccess("Created successfully!");
                                                $location.path("/transaction/agencyreceipt/list");
                                            }
                                        });
                                    });

                                }

                                logger.logSuccess("Agency Receipt added successfully");
                                $location.path("/transaction/agencyreceipt/list");

                                $('#addBtn,#updateBtn').attr('disabled', false);

                                var voucherNo = result.sReceiptCode;
                                $timeout(function() {
                                    var url = 'app/cashbankreceipt/print?voucherNo=' + voucherNo;
                                    var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                                    wnd.print();
                                }, 1000);
                            } else {
                                if (result.message != '') {
                                    logger.logError(result.message);
                                } else {
                                    logger.logError("Receipt Code Already Exist");
                                }
                                $('#addBtn,#updateBtn').attr('disabled', false);

                            }

                        }).error(function(data) {
                            $('#addBtn,#updateBtn').attr('disabled', false);
                            console.log(data);
                        });

                    } else {
                        logger.logError("TC Amount doesn't match !..");
                        $('#addBtn,#updateBtn').attr('disabled', false);
                    }
                    } else {
                        logger.logError("Amount doesn't match !..");
                        $('#addBtn,#updateBtn').attr('disabled', false);
                    }
                }else {
                        logger.logError("Amount is not to be zero!..");
                        $('#addBtn,#updateBtn').attr('disabled', false);
                    }
                } else {
                    logger.logError($scope.logValidExgRateErrorMessage);
                }

            } else {
                logger.logError("Please Select the File and Click Plus Button");
            }
        } else {

            var isExgRateValid = $scope.validateExchangeRate($scope.objCBReceipt);
            if (parseFloat($scope.objCBReceipt.bcAmountHdr) !=0 && parseFloat($scope.cbRcptDtlTotalAmt.totalBCAmount) !=0){
            if (isExgRateValid) {
                if (parseFloat($scope.objCBReceipt.bcAmountHdr) !=0 && parseFloat($scope.cbRcptDtlTotalAmt.totalBCAmount) !=0){
                if (parseFloat($scope.objCBReceipt.bcAmountHdr) == parseFloat($scope.cbRcptDtlTotalAmt.totalBCAmount)) {
                var tcCheckNeeded = $scope.shouldValidateTCAmount();
                if (!tcCheckNeeded || parseFloat($scope.objCBReceipt.tcAmountHdr) == parseFloat($scope.cbRcptDtlTotalAmt.totalTCAmount)) {
                    console.log("send data")
                    console.log($scope.objCBReceipt)

                    $http.post('app/cashbankreceipt/saveAgencyReceiptData', $scope.objCBReceipt).success(function(result) {
                        console.log("result")
                        console.log(result)
                        if (result.success) {

                            result.code = result.sReceiptCode;
                            if ($scope.files.length > 0) {

                                angular.forEach($scope.files, function(files, index) {
                                    var frmData = new FormData();
                                    frmData.append("file", files);
                                    frmData.append("quotation", result.code);
                                    $.ajax({
                                        type : "POST",
                                        url : "app/Quotation/saveuploadfile",
                                        data : frmData,
                                        contentType : false,
                                        processData : false,
                                        success : function(result) {
                                            logger.logSuccess("Created successfully!");
                                            $location.path("/transaction/agencyreceipt/list");
                                        }
                                    });
                                });

                            }

                            logger.logSuccess("Agency Receipt added successfully");
                            $location.path("/transaction/agencyreceipt/list");
                            $('#addBtn,#updateBtn').attr('disabled', false);

                            var voucherNo = result.sReceiptCode;
                            $timeout(function() {
                                var url = 'app/cashbankreceipt/print?voucherNo=' + voucherNo;
                                var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                                wnd.print();
                            }, 1000);
                        } else {
                            if (result.message != '') {
                                logger.logError(result.message);
                            } else {
                                logger.logError("Receipt Code Already Exist");
                            }
                            $('#addBtn,#updateBtn').attr('disabled', false);

                        }

                    }).error(function(data) {
                        $('#addBtn,#updateBtn').attr('disabled', false);
                        console.log(data);
                    });

                } else {
                    logger.logError("TC Amount doesn't match !..");
                    $('#addBtn,#updateBtn').attr('disabled', false);
                }
                } else {
                    logger.logError("Amount doesn't match !..");
                    $('#addBtn,#updateBtn').attr('disabled', false);
                }
                }else {
                    logger.logError("Amount is not to be zero!..");
                    $('#addBtn,#updateBtn').attr('disabled', false);
                }
            } else {
                logger.logError($scope.logValidExgRateErrorMessage);
            }
            }else {
                logger.logError("Amount is not to be zero!..");
                $('#addBtn,#updateBtn').attr('disabled', false);
            }

        }
        }else{
     	   logger.logError("The selected voyage is closed in the wpr. And the Total amount is above $500"); 
        }
    }
    /**
     * validate Exchange Rate on Save
     */
    $scope.logValidExgRateErrorMessage = "";

    $scope.validateExchangeRate = function(objCBReceipt) {
        debugger;
        var HdrLogErrMessage = "", DtlLogErrMessage = "", loggerMsg = "", isFlag = true;
        if (parseFloat(objCBReceipt.exchangeRate) < objCBReceipt.fromCurrency || parseFloat(objCBReceipt.exchangeRate) > objCBReceipt.toCurrency) {
            HdrLogErrMessage = "Header: Please Enter Exchange Rate Between " + objCBReceipt.fromCurrency + " and " + objCBReceipt.toCurrency + "<br><br>";
          //  objCBReceipt.exchangeRate = 0;
            isFlag = false;

        }
        var cbrLength = objCBReceipt.cshBankDetail.length;
        if (cbrLength > 0) {
            angular.forEach(objCBReceipt.cshBankDetail, function(row, index) {

                if (parseFloat(row.exgRate) < row.fromCurrency || parseFloat(row.exgRate) > row.toCurrency) {
                    if (DtlLogErrMessage == "") {
                        DtlLogErrMessage = "Row " + row.siNo + " : Please Enter Exchange Rate Between " + row.fromCurrency + " and " + row.toCurrency + "<br>";

                       // row.exgRate = 0;

                    } else {
                        DtlLogErrMessage += "Row " + row.siNo + " : Please Enter Exchange Rate Between " + row.fromCurrency + " and " + row.toCurrency;

                       // row.exgRate = 0;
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

    $scope.isFileUpload = false;
    $scope.showReceiptInvoicePopup = function(selectedIndex, rowData, screenName) {
        if (screenName == "cashbankReceipt") {
            $scope.isFileUpload = false;
        } else if (screenName == "agencyReceipt") {
            $scope.isFileUpload = true;
        }
        if($scope.objCBReceipt.cbReceiptDate == ''){
            logger.logError("please select Voucher Dt");
        }
        else if (rowData.subAccountCode == "" || rowData.subAccountCode == undefined) {
            logger.logError("please select Sub account code");
        } else if (rowData.companyCode == "" || rowData.companyCode == undefined) {
            logger.logError("please select Company code");
        } else {
            ngDialog.open({
                scope : $scope,
                template : 'views/finance/transaction/cashbankreceipt/cashBankReceiptInvoiceDialog',
                controller : $controller('cashbankReceiptInvoiceDtlAddCtrl', {
                    $scope : $scope,
                    rowData : rowData,
                    selectedRowId : selectedIndex,
                    voucherdt:$scope.objCBReceipt.cbReceiptDate
                }),
                className : 'ngdialog-theme-plain',
                showClose : false,
                closeByDocument : false,
                closeByEscape : false,
                preCloseCallback : $scope.getList
            });
        }

    }

    $scope.isOwner = false;
    $scope.checkOwner = function() {
        $http.get('app/cashbankreceipt/checkOwnerUser').success(function(data) {
            console.log("owner")
            console.log(data)
            $scope.isOwner = data;
        });
    }
    $scope.checkOwner();

});








app.controller('overduefreightAddCtrl', function($scope, $rootScope,
        $controller, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, CBRECEIPT, $state, 
        sharedProperties, $stateParams, validationService, toaster, $timeout) {   
    $scope.show = true;
    $scope.accountListData = [];
    $scope.typeList = [];
    $scope.bankList = [];
    $scope.cashList = [];
    $scope.companyList = [];
    $scope.companyListHdrDtlAR = [];
   
    $scope.hide = true;

    $scope.receiptTable = false;

    $scope.receipt = false;

    $scope.objCBReceipt = {
        voucherNo : '',
        paymentMode : "B",
        accountName : '',
        companyCode : '',
        bankAcc : '',
        cashAcc : '',
        bcAmountHdr : '',
        tcAmountHdr : '',
        exchangeRate : '',
        currency : '',
        narration : '',
        fromCurrency : 0.0,
        toCurrency : 0.0,
        receivedFrom : '',
        cbReceiptDate : '',
        chequeDate : '',
        chequeNO : '',
        draftMode : '',
        draftNo : '',
        voucherNew : '',
        userId : '',
        cshBankDetail : [],
        files : [],
        cbInvoiceDtl:[],
    addblock : false
    };
    

    $rootScope.uploadFile = function(element) {

	    var maxSizeBytes = 12 * 1024 * 1024;
    if(element.files[0].size > maxSizeBytes){
    logger.logError("File size exceeds 12MB. Please upload a smaller file.");
    return;
      }

        $scope.excelfile = element.files[0];
        
        
        $timeout(function() {
            $scope.objCBReceipt.addblock=false;
            }, 100);
        
        
    }
    $scope.files = [];
    $scope.adduploadfiles = function() {
        var obj = []
        $scope.objCBReceipt.addblock=true;
        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.objCBReceipt.files, {
                filename : $scope.excelfile.name
            }, true);
        }
		var file = $scope.excelfile.name.split('.').pop();
		var ext = 'msg,pdf,txt,xls,xlsx,zip,xps,docx,doc,jpeg,png,jpg,MSG,PDF,TXT,XLS,XLSX,ZIP,XPS,DOCX,DOC,JPEG,PNG,JPG';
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
							$scope.objCBReceipt.files.push({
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
    $scope.agentviewonly = false;

  

    $http.post('app/dashboard/getUserObj').success(function(datas) {
        // / changed To remove Upload Mandatory for SRIKANT- Sedu Advise
        if (datas.userId == 'E498') {
            $scope.agentviewonly = false;

        }
        else if(datas.agent && datas.userId != 'E498'){
            $scope.agentviewonly = true;
        }
        $scope.objCBReceipt.userId = datas.userId;
        $scope.companyCode = datas.companyCode;
    }).error(function(datas) {
    });
    console.log($scope.userId);
    $scope.deleteuploadfiles = function(filename) {
        $scope.tempfiles = [];
        $scope.tempfilename = [];
        angular.forEach($scope.files, function(row, index) {
            if (filename != row.name) {
                $scope.tempfiles.push(row);
            }

        });

        angular.forEach($scope.objCBReceipt.files, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });
        
        $timeout(function() {
            $scope.objCBReceipt.addblock=false;
            }, 100);
        
        
        $scope.files = $scope.tempfiles;
        $scope.objCBReceipt.files = $scope.tempfilename;

    }
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }

    $scope.edit = false;
    $scope.cbRcptDtlTotalAmt = {
        totalBCAmount : 0.0,
        totalTCAmount : 0.0
    }

    $scope.currentURL = $location.protocol() + '://' + $location.host() + ':' + $location.port() + "/#" + $location.path();
    if (window.localStorage.getItem('receipt') == $scope.currentURL) {
        alert('window ' + $scope.currentURL + ' is already opened');
        // window.focus();
        // window.open($rootScope.currentURL,'_self').close();
        setTimeout(window.close(), 1000);
        // localStorage.removeItem('receipt');
    } else {
        window.localStorage.setItem('receipt', $scope.currentURL);
    }

    $(window).unload(function() {

        localStorage.removeItem('receipt');
    });

    $scope.isEdit = false;
    var voucherNo = $stateParams.voucherNo;

    $scope.isEdit1 = false;
    if (voucherNo == undefined || voucherNo == null || voucherNo == "") {
        $scope.receipt = false;
    } else {
        $scope.edit = true;
        $scope.isEdit = true;
        /*
         * var locationurl =$location.url(); if(locationurl.indexOf("copy") >
         * -1){ $scope.edit =false; }else if(locationurl.indexOf("view") > -1){
         * $scope.isView = true; } else{ $scope.edit =true; }
         */
    }

    $scope.voucherNo1 = $stateParams.voucherNo1;
    if ($scope.voucherNo1 == undefined || $scope.voucherNo1 == null || $scope.voucherNo1 == "") {
        $scope.receipt = false;
    } else {
        /*
         * var locationurl =$location.url(); if(locationurl.indexOf("copy") >
         * -1){ $scope.receipt = false; $scope.edit =false; }else
         * if(locationurl.indexOf("view") > -1){ $scope.isView = true; } else{
         * $scope.receipt = true; $scope.edit =true; }
         */
        /* Draft Edit */
        $http.get('app/cashbankreceipt/getReceiptHdrforEdit?voucherNo=' + $scope.voucherNo1 + '&_=' + new Date().getTime()).success(function(data) {
            debugger;
            console.log("data::::::::::::::::::::::::::::::::::::::VIEW AND EDIT DATA::::::::::::::");
            console.log(data);
            $scope.isEdit = true;
            $scope.isEdit1 = true;
            // Suppress the tableCtrlCR voyage-watch auto-fill during this load so each
            // detail row's SAVED sector/vessel is preserved (not clobbered by the voyage
            // default). Cleared shortly after load so genuine user voyage changes still fill.
            $scope.cbrRowLoading = true;
            $timeout(function() { $scope.cbrRowLoading = false; }, 900);
            $scope.objCBReceipt = data;
            if ($scope.objCBReceipt.paymentMode == "B") {
                $scope.cashList = [];
                $scope.bankList = data.lCashBankAccountList;
                $scope.objCBReceipt.bankAcc = data.accountName;
                $scope.objCBReceipt.accountName = data.accountName;

            } else {
                $scope.bankList = [];
                $scope.cashList = data.lCashBankAccountList;
                $scope.objCBReceipt.cashAcc = data.accountName;
                $scope.objCBReceipt.accountName = data.accountName;

            }

            $scope.totalAmountCalculation();
        }).error(function(data) {
        });

    }

    $scope.userCompanyCode;
    $scope.disabled = false;

    $('#cheque_date').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    });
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
    $scope.objCBReceipt.cbReceiptDate = today;
    $scope.objCBReceipt.chequeDate = today;

    /*
     * $scope.checkDatesCL = function(cbReceiptDate) { var res =
     * $scope.objCBReceipt.cbReceiptDate.split("/");
     * $http.get('app/cashbankreceipt/getloggedcompany?closingDate=' +
     * $scope.objCBReceipt.cbReceiptDate).success(function(datas) { if (datas) {
     * logger.logError("Account closed for year " + res[2]);
     * $scope.objCBReceipt.cbReceiptDate = today; } }) }
     */
    
    $scope.$watch('objCBReceipt.cbReceiptDate', function(value, oldValue) {
        if (value != '' && value != undefined) {
            var res = value.split("/");
             if($scope.objCBReceipt.companyCode!=null && $scope.objCBReceipt.companyCode!='' && $scope.objCBReceipt.companyCode!=undefined){
                    $http.get('app/cashbankreceipt/getloggedcompany1?closingDate='+$scope.objCBReceipt.cbReceiptDate+"&company="+$scope.objCBReceipt.companyCode).success(function(datas) {
                        if(datas){
                            var res =$scope.objCBReceipt.cbReceiptDate.split("/");
                            logger.logError("Account closed for year"+'\n'+ res[2]);
                            $scope.objCBReceipt.cbReceiptDate = today;
                        }else{
                            
                          /*  let today = new Date();
                            let fiveDaysAgo = new Date(today);
                            fiveDaysAgo.setDate(today.getDate() - 0);
              
                            
                            var formatDate = function(date) {
                                var day = ('0' + date.getDate()).slice(-2);
                                var month = ('0' + (date.getMonth() + 1)).slice(-2);
                                var year = date.getFullYear();
                                return day + '/' + month + '/' + year;
                              };
                              
                              var todayFormatted = formatDate(today);
                              var fiveDaysAgoFormatted = formatDate(fiveDaysAgo);
                            
                            
                         
                              function stringToDate(_date,_format,_delimiter)
                              {
                                          var formatLowerCase=_format.toLowerCase();
                                          var formatItems=formatLowerCase.split(_delimiter);
                                          var dateItems=_date.split(_delimiter);
                                          var monthIndex=formatItems.indexOf("mm");
                                          var dayIndex=formatItems.indexOf("dd");
                                          var yearIndex=formatItems.indexOf("yyyy");
                                          var month=parseInt(dateItems[monthIndex]);
                                          month-=1;
                                          var formatedDate = new Date(dateItems[yearIndex],month,dateItems[dayIndex]);
                                          return formatedDate;
                              }

                              stringToDate("17/9/2014","dd/MM/yyyy","/");
                              stringToDate("9/17/2014","mm/dd/yyyy","/")
                              stringToDate("9-17-2014","mm-dd-yyyy","-")
                            
                              var date1 = stringToDate($scope.objCBReceipt.cbReceiptDate, "dd/MM/yyyy", "/");
                              var date2 = stringToDate(fiveDaysAgoFormatted, "dd/MM/yyyy", "/");
                              
                              
                            
                       if(date1<date2 || date1>date2){
                           logger.logError("System will not allow backdated entry.");
                           $scope.objCBReceipt.cbReceiptDate='';
                       }*/
                       
                            var resd =$scope.objCBReceipt.cbReceiptDate;
                            var res =$scope.objCBReceipt.cbReceiptDate.split("/");
                            var year = (new Date).getFullYear();
                            if(res[2]>year){
                                logger.logError("System will not allow to post future year of entry"+'\n'+resd+". Please select current year's date.");
                                $scope.objCBReceipt.cbReceiptDate = oldValue;
                            }
                        }
                    })
                }else{
                    $http.get('app/cashbankreceipt/getloggedcompany?closingDate='+value).success(function(datas) {
                        if(datas){
                            logger.logError("Account closed for year"+'\n'+res[2]);
                            $scope.objCBReceipt.cbReceiptDate = today;
                        }else{
                            var resd =$scope.objCBReceipt.cbReceiptDate;
                            var res =$scope.objCBReceipt.cbReceiptDate.split("/");
                            var year = (new Date).getFullYear();
                            if(res[2]>year){
                                logger.logError("System will not allow to post future year of entry"+'\n'+resd+". Please select current year's date.");
                                $scope.objCBReceipt.cbReceiptDate = oldValue;
                            }
                        }
                    })
                } 
            }
    });

    /** GET TYPE OF RECEIPT - Bank/Cash ****************** */
    $scope.tempList = CBRECEIPT.getTypeList();

    $scope.tempList.then(function(data) {
        $scope.typeList = data;
    });

    $("#receipt_date").on("dp.change", function(e) {
        var from = $("#txtReceiptDate").val();

        $("#txtChequeDate").val(from);
    });

    $scope.$watch('objCBReceipt.narration', function(newValue, oldValue) {
        $scope.objCBReceipt.cshBankDetail[0].shortDetail = newValue;
    });

    $scope.$watch('objCBReceipt.paymentMode', function(newValue, oldValue) {
        if (newValue == "C") {
            $scope.show = false;

            $scope.getCashList();
            $scope.bankList = [];
            $scope.objCBReceipt.chequeDate = '';
            $scope.objCBReceipt.chequeNO = '';
            $scope.objCBReceipt.bcAmountHdr = 0.0;
            $scope.objCBReceipt.tcAmountHdr = 0.0;
            $scope.objCBReceipt.paymentMode = "C";
        } else if (newValue == "B") {
            $scope.show = true;

            $scope.getBankList();
            $scope.cashList = [];
            $scope.objCBReceipt.bcAmountHdr = 0.0;
            $scope.objCBReceipt.tcAmountHdr = 0.0;
        }
    });
    $scope.$watchCollection('[objCBReceipt.paymentMode, objCBReceipt.companyCode]', function(newVal,oldVal) {

        $scope.paymentMode = newVal[0];
        $scope.companyCode = newVal[1];
        if ($scope.companyCode != '' && $scope.companyCode != undefined && $scope.paymentMode != '' && $scope.paymentMode != undefined){
           
              if ($scope.paymentMode == "C") {
               $scope.show = false;
            
              $http.get('app/cashbankreceipt/getCashDrpDwnwithcomp?companyCode=' + $scope.companyCode).success(function(data) {
                debugger;
                
                    $scope.cashList = data.cashlist;
              
            }).error(function(data) {
            });
         
// $scope.getCashList();
            $scope.bankList = [];
            $scope.objCBReceipt.chequeDate = '';
            $scope.objCBReceipt.chequeNO = '';
            $scope.objCBReceipt.bcAmountHdr = 0.0;
            $scope.objCBReceipt.tcAmountHdr = 0.0;
            $scope.objCBReceipt.paymentMode = "C";
        } else if ($scope.paymentMode == "B") {
            $scope.show = true;
            debugger;
            $http.get('app/cashbankreceipt/getBankDrpDwnwithcomp?companyCode=' + $scope.companyCode).success(function(data) {
                debugger;
                $scope.bankList = data.banklist;
              
            }).error(function(data) {
            });

// $scope.getBankList();
            $scope.cashList = [];
            $scope.objCBReceipt.bcAmountHdr = 0.0;
            $scope.objCBReceipt.tcAmountHdr = 0.0;
        }
        }
      
    });
    /*
     * $scope.$watch('objCBReceipt.receivedFrom', function(newValue, oldValue) {
     * if(newValue!=''&& newValue!=undefined){
     * $scope.objCBReceipt.cshBankDetail[0].subAccountCode=newValue; } });
     */

    /**
     * ************** ******* cash account onchange - fetch into currency,
     * exchange rate ****************
     */
    $scope.$watch('objCBReceipt.cashAcc', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.objCBReceipt.bankAcc = newValue;
            $scope.objCBReceipt.bankAcc = '';
            $scope.objCBReceipt.accountName = newValue;

            $http.post('app/cashbankreceipt/getCurrencyAndExchangeRate', newValue).success(function(datas) {
                $scope.objCBReceipt.currency = datas.objCashBankReceiptListListBean[0].acctCurrency;
                $http.get('app/commonUtility/getDefaultExchangeRate?currencyCode=' + $scope.objCBReceipt.currency).success(function(data) {
                    debugger;
                    $scope.objCBReceipt.exchangeRate = $scope.resolveExgRate($scope.objCBReceipt.currency, data);
                }).error(function(data) {
                });
            }).error(function(datas) {
                logger.logError("Error Please Try Again");
            });
            // $scope.objCBReceipt.bcAmountHdr=0.0;
            // $scope.objCBReceipt.tcAmountHdr=0.0;
        }
    });

    /**
     * ************** ******* bankaccount onchange - fetch into currency,
     * exchange rate ****************
     */
    $scope.$watch('objCBReceipt.bankAcc', function(newValue, oldValue) {
        $scope.objCBReceipt.bankAcc = newValue;
        $scope.objCBReceipt.accountName = newValue;
        if (newValue != '' && newValue != undefined) {
            $scope.objCBReceipt.bankAcc = newValue;
            $scope.objCBReceipt.cashAcc = '';

            $http.post('app/cashbankreceipt/getCurrencyAndExchangeRate', newValue).success(function(datas) {
                $scope.objCBReceipt.currency = datas.objCashBankReceiptListListBean[0].acctCurrency;
                $http.get('app/commonUtility/getDefaultExchangeRate?currencyCode=' + $scope.objCBReceipt.currency).success(function(data) {
                    debugger;
                    $scope.objCBReceipt.exchangeRate = $scope.resolveExgRate($scope.objCBReceipt.currency, data);
                }).error(function(data) {
                });
            }).error(function(datas) {
                logger.logError("Error Please Try Again");
            });
        }
    });

    $scope.$watch('objCBReceipt.currency', function(newValue, oldValue) {
        debugger;
        if (newValue != '' && newValue != undefined) {
            /*
             * $http.get('app/commonUtility/getDefaultExchangeRate?currencyCode='+newValue).success(function(data) {
             * debugger; $scope.objCBReceipt.exchangeRate=data;
             * }).error(function(data) { });
             */

            $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode=' + newValue).success(function(data) {
                if (data.success) {

                    $scope.objCBReceipt.fromCurrency = data.fromCurrency;
                    $scope.objCBReceipt.toCurrency = data.toCurrency;
                    $http.get('app/commonUtility/getDatebasedExchangeRate?currencyCode='+newValue+'&invoicedate='+$scope.objCBReceipt.cbReceiptDate).success(function(data) {

                    	 $scope.objCBReceipt.exchangeRate = $scope.resolveExgRate(newValue, data);
                     }).error(function(data) {
                     });
                } else {
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].exchangeRate = '';
                }
            }).error(function(data) {
            });

        }
    });

    $scope.$watch('objCBReceipt.companyCode', function(newValue, oldValue) {
        debugger;
        if (newValue != '' && newValue != undefined) {
            $scope.company = newValue;
            $http.get('app/cashbankreceipt/getloggedcompany1?closingDate=' + $scope.objCBReceipt.cbReceiptDate+"&company="+$scope.company).success(function(datas) {
                if (datas) {
                    var res = $scope.objCBReceipt.cbReceiptDate.split("/");
                    logger.logError("Account closed for year" +'\n'+ res[2]);
                    $scope.objCBReceipt.cbReceiptDate = today;
                }
            })
            $http.get('app/commonUtility/getCompanyCurrency?CompanyCode=' + newValue).success(function(datas) {
                $scope.companyCurrency = datas.currencyCode;
            }).error(function(datas) {
            });
        }

    });

    $scope.$watch('objCBReceipt.subAccountCode', function(newValue, oldValue) {
        debugger;
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/getSupplierCurrency?supplierCode=' + newValue).success(function(datas) {
                $scope.objCBReceipt.currency = datas.currencyCode;
            }).error(function(datas) {
            });
        }

    });

    /**
     * **************** Bank / Cash Acct List *********** Dropdown in
     * selectivity ******************
     */
    $scope.getBankList = function() {
        $scope.tempList = CBRECEIPT.getBankList();
        $scope.tempList.then(function(data) {
            $scope.bankList = data;
        });
    };
    $scope.getCashList = function() {
        $scope.tempList = CBRECEIPT.getCashList();
        $scope.tempList.then(function(data) {
            $scope.cashList = data;
        });
    };

    /**
     * bc and tc amount calculation on header
     */
    $scope.bcToTcHdrAmtCalculation = function(bcamount) {
        debugger;

        if (bcamount != undefined && bcamount != 0 && bcamount != '') {
            if ($scope.objCBReceipt.tcAmountHdr != undefined && $scope.objCBReceipt.tcAmountHdr != 0 && $scope.objCBReceipt.tcAmountHdr != "") {
                var tcAmt = Number(parseFloat($scope.objCBReceipt.tcAmountHdr) / (parseFloat(bcamount)));
                $scope.objCBReceipt.exchangeRate = parseFloat($scope.checkIsNaN(tcAmt)).toFixed(3);
            } else if ($scope.objCBReceipt.exchangeRate != undefined && $scope.objCBReceipt.exchangeRate != 0 && $scope.objCBReceipt.exchangeRate != "") {
                var tcAmt = Number((parseFloat(bcamount) * $scope.objCBReceipt.exchangeRate));
                $scope.objCBReceipt.tcAmountHdr = parseFloat($scope.checkIsNaN(tcAmt)).toFixed(2);
            } else {
                $scope.objCBReceipt.exchangeRate = 1;
                var bcAmt = Number((parseFloat(bcamount) * $scope.objCBReceipt.exchangeRate));
                $scope.objCBReceipt.tcAmountHdr = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            }
        }

        /*
         * if(bcamount!=undefined && bcamount!=0 && bcamount!=''){
         * if($scope.objCBReceipt.exchangeRate!=undefined &&
         * $scope.objCBReceipt.exchangeRate!=0 &&
         * $scope.objCBReceipt.exchangeRate!=""){ var tcAmt =
         * Number((parseFloat(bcamount) * $scope.objCBReceipt.exchangeRate));
         * $scope.objCBReceipt.tcAmountHdr =
         * parseFloat($scope.checkIsNaN(tcAmt)).toFixed(2); }else{
         * $scope.objCBReceipt.exchangeRate=1; var bcAmt =
         * Number((parseFloat(bcamount) * $scope.objCBReceipt.exchangeRate));
         * $scope.objCBReceipt.tcAmountHdr =
         * parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2); } }
         */

    }

    /**
     * tc and bc amount calculation on header
     */
    $scope.tcToBcHdrAmtCalculation = function(tcAmount) {
        debugger;
        if ($scope.objCBReceipt.exchangeRate != 0 && $scope.objCBReceipt.exchangeRate != "") {
            // var bcAmt = Math.floor((parseFloat(tcAmount) /
            // $scope.objCBReceipt.exchangeRate)*1000)/1000;
            var bcAmt = Number(parseFloat(tcAmount) / $scope.objCBReceipt.exchangeRate);
            $scope.objCBReceipt.bcAmountHdr = parseFloat(bcAmt).toFixed(2);
        } else {
            $scope.objCBReceipt.exchangeRate = 1;
            var bcAmt = Number(parseFloat(tcAmount) / $scope.objCBReceipt.exchangeRate);
            // var bcAmt = isNaN(parseFloat(tcAmount)) /
            // isNaN($scope.objCBReceipt.exchangeRate)
            $scope.objCBReceipt.bcAmountHdr = parseFloat(bcAmt).toFixed(2);
        }
    }
    $scope.checkIsNaN = function(value) {
        if (isNaN(value))
            value = 0

        return value;
    }

    /**
     * AED is pegged -- always 3.6725, never a fetched/default/averaged rate.
     */
    $scope.resolveExgRate = function(currencyCode, fallbackRate) {
        if (String(currencyCode).toUpperCase().indexOf('AED') >= 0) {
            return 3.6725;
        }
        return fallbackRate;
    };

    /**
     * exchange rate calculation and fetch into bc amount,tc amount on header
     */
    $scope.calculateExchageRateHdr = function(excahgerate) {
        debugger;
        if (excahgerate > 0) {
            if (parseFloat(excahgerate) < $scope.objCBReceipt.fromCurrency || parseFloat(excahgerate) > $scope.objCBReceipt.toCurrency) {
                logger.logError("Please Enter Exchange Rate Between " + $scope.objCBReceipt.fromCurrency + " and " + $scope.objCBReceipt.toCurrency);
                $scope.objCBReceipt.exchangeRate = 0;
            } else {
                if (isNaN(parseFloat($scope.objCBReceipt.tcAmountHdr, 10))) {
                    debugger;
                    if (isNaN(parseFloat($scope.objCBReceipt.bcAmountHdr, 10))) {
                        var bcAmt = Math.floor(((isNaN(parseFloat($scope.objCBReceipt.tcAmountHdr, 10)) ? 0 : $scope.objCBReceipt.tcAmountHdr) / parseFloat(excahgerate)) * 100) / 100;
                        var tcAmt = Math.floor(((isNaN(parseFloat($scope.objCBReceipt.bcAmountHdr, 10)) ? 0 : $scope.objCBReceipt.bcAmountHdr) * parseFloat(excahgerate)) * 100) / 100;

                        $scope.objCBReceipt.tcAmountHdr = parseFloat(tcAmt).toFixed(2);
                        $scope.objCBReceipt.bcAmountHdr = parseFloat(bcAmt).toFixed(2);
                    } else {
                        var tcAmt = Math.floor(((isNaN(parseFloat($scope.objCBReceipt.bcAmountHdr, 10)) ? 0 : $scope.objCBReceipt.bcAmountHdr) * parseFloat(excahgerate)) * 100) / 100;
                        $scope.objCBReceipt.tcAmountHdr = parseFloat(tcAmt).toFixed(2);
                    }
                } else {
                    var bcAmt = Math.floor(((isNaN(parseFloat($scope.objCBReceipt.tcAmountHdr, 10)) ? 0 : $scope.objCBReceipt.tcAmountHdr) / parseFloat(excahgerate)) * 100) / 100;
                    $scope.objCBReceipt.bcAmountHdr = parseFloat(bcAmt).toFixed(2);
                }
            }
        } else {
            $scope.objCBReceipt.bcAmountHdr = parseFloat(0).toFixed(2);
        }

    }

    // cancel Functionality
    $scope.cancel = function() {
        debugger;
        $state.go("app.finance.transaction.cashbankreceipt");
    };

    $scope.cancelAgencyReceipt = function() {
        debugger;
        $state.go("app.finance.transaction.overduefreight");
    }
    // ///BL No List /////////////
    $scope.quotationDropDown = function() {
        $('#jvCode1').selectivity({
            ajax : {
                url : 'app/cashbankreceipt/getVoucherCode',
                dataType : 'json',
                minimumInputLength : 5,
                quietMillis : 250,
                params : function(term, offset) {
                    return {
                        jvcode : term,
                        page : 1 + Math.floor(offset / 30)
                    };
                },
                processItem : function(item) {
                    return {
                        id : item.id,
                        text : item.text
                    };
                },
                results : function(data, offset) {
                    console.log("journal")
                    console.log(data)
                    return {

                        results : data.lcbrBean,
                        more : (offset + data.lcbrBean.length > data.total_count)
                    };
                }
            },
            allowClear : true,
            placeholder : ' ',
            showSearchInputInDropdown : false,
            templates : {
                resultItem : function(item) {
                    return ('<div class="selectivity-result-item"  data-item-id="' + item.id + '">' + '<l>' + escape(item.text) + '</l>' + '</div>');
                }
            }
        });
    }
    $scope.quotationDropDown();
    $('#jvCode1').on('selectivity-selected', function(obj) {
        $scope.objCBReceipt.voucherNew = obj.id;
    });

    // ///End BL No List /////////////
    /**
     * 1st table ******************* cbp receipt detail
     * **********************************
     */
    
    $scope.userId = '';
    $scope.company = '';
    
    $scope.getDropdownValuesCom = function() {
    
    $http.get('app/dashboard/getUserObj').success(function(datas) {
        $scope.userId = datas.userId;
        $scope.company = datas.companyCode;
        $scope.agent = datas.agent;
        $scope.getDropdownValues();
        }).error(function(datas) {
        });
    }
    $scope.getDropdownValuesCom();
    
    $scope.getDropdownValues = function() {
        

        $http.get('app/purchaseinvoice/getAccountListBR').success(function(datas) {
            $scope.accountList = datas;
            $scope.accountListData.push($scope.accountList);
        }).error(function(datas) {
        });
        $http.get('app/commonUtility/getAgentAccountList').success(function(datas) {
            $scope.agentaccountList = datas;
        }).error(function(datas) {
        });

        $http.get('app/purchaseinvoice/getCurrencyList').success(function(datas) {
            $scope.currencyList = datas;
        }).error(function(datas) {
        });

        $http.get('app/purchaseinvoice/getSubGroupList').success(function(datas) {
            $scope.subgroupList = datas;
        }).error(function(datas) {
        });

        // commented as per abbas request
        /*
         * $http.get('app/commonUtility/getSubAccountCodeList').success(function(datas) {
         * $scope.subAccountCodeList = datas.commonUtilityBean;
         * }).error(function(datas) { });
         */

        $http.get('app/commonUtility/getVoyageList').success(function(datas) {
            $scope.voyageList = datas;
        }).error(function(datas) {
        });

        $http.get('app/commonUtility/getVesselList').success(function(datas) {
            $scope.vesselList = datas;
        }).error(function(datas) {
        });

        $http.get('app/commonUtility/getSectorList').success(function(datas) {
            $scope.sectorList = datas;
        }).error(function(datas) {
        });

        $http.get('app/jvTariff/getJvPartner').success(function(datas) {
            $scope.jvtypeList = datas.lJvTariffBean;
        }).error(function(data) {
        });
        $http.get('app/commonUtility/getEmployeeList').success(function(datas) {
            $scope.employeeList = datas;
        }).error(function(datas) {
        });

        $http.get('app/commonUtility/getPortList').success(function(datas) {
            $scope.portList = datas;
        }).error(function(datas) {
        });

        $http.get('app/commonUtility/getDepartmentList').success(function(datas) {
            $scope.departmentList = datas;
        }).error(function(datas) {
        });

        $http.get('app/cashbankreceipt/getAgentHdrList').success(function(datas) {
            $scope.agentListHdr = datas;
         
            if($scope.agent || $scope.company=='C0029' || $scope.company=='C0028'){
                $scope.objCBReceipt.subAccountCode = datas[0].id;    
            }
        });

        $http.get('app/commonUtility/getAgentList').success(function(datas) {
            $scope.agentList = datas;
        }).error(function(datas) {
        });

        $http.get('app/commonUtility/getCountryList').success(function(datas) {
            $scope.countryList = datas;
        }).error(function(datas) {
        });

        $http.get('app/commonUtility/getCustomerList').success(function(datas) {
            $scope.customerList = datas;
        }).error(function(datas) {
        });

        $http.get('app/commonUtility/getDesignationList').success(function(datas) {
            $scope.designationList = datas;
        }).error(function(datas) {
        });

        $http.get('app/commonUtility/getSupplierList').success(function(datas) {
            $scope.supplierList = datas;
        }).error(function(datas) {
        });
        
        
/*
 * $scope.companyListHdrDtlAR = [ { id : 'C0001', text : 'MARSALINER-FDR' } ];
 */
      
       $scope.objCBReceipt.companyCode = 'C0001'; 
       $http.get('app/usermaster/getCompanyList?formCode=' + 'F3684').success(function(datas) {
            debugger;
            $scope.companyList = datas;
            
            /*
             * var index = $scope.companyList.findIndex(function(o){ return o.id
             * === 'C0029'; }) if (index !== -1)
             * $scope.companyList.splice(index, 1);
             */
            
            if($scope.company=='C0001'){
             
                var foundItemDest = $filter('filter')($scope.companyList, {
                    baseCompany : 1
                    
                })[0];
            
                $scope.companyListHdrDtlAR = datas;
                
                   /*
                     * if($scope.userId == 'E708'){ $scope.companyListHdrDtlAR =
                     * datas; }else{ $scope.companyListHdrDtlAR = [ { id :
                     * 'C0001', text : 'MARSALINER-FDR' } ]; }
                     */
          
            }
            if($scope.company=='C0028'){
                $scope.companyListHdrDtlAR = [ {
                    id : 'C0001',
                    text : 'MARSALINER-FDR'
                } ];
            var foundItemDest = $filter('filter')($scope.companyList, {
                id : 'C0028'
            })[0];

        }
            if($scope.company=='C0029'){
                $scope.companyListHdrDtlAR = datas;

                var foundItemDest = $filter('filter')($scope.companyList, {
                    id : 'C0029'
                })[0];

                }
            $scope.objCBReceipt.companyCode = foundItemDest.id;
        }).error(function(datas) {
        });
        
    }
    $scope.getDropdownValues();

    $scope.loadCBRcptTable = function() {
        cashBankReceiptDetail = {
            siNo : 1,
            subgroupcode : '',
            acctName : '',
            subAccountCode : '',
            shortDetail : '',
            currency : '',
            exgRate : '',
            bcamount : '',
            tcamount : '',
            fromCurrency : 0.0,
            toCurrency : 0.0,
            voyageCode : '',
            vesselCode : '',
            sectorCode : '',
            employeeCode : '',
            portCode : '',
            portSequence : '',
            departmentCode : '',
            agentCode : '',
            countryCode : '',
            customerCode : '',
            supplierCode : '',
            designationCode : '',
            costCenter : '',
            companyCode : $scope.company,
            quantityGO : '',
            quantityFO : '',
            isTradeDebtors : false,
            isVoyage : false,
            isJvType : false,

            isVessel : false,
            isService : false,
            isEmployee : false,
            isPort : false,
            isDepartment : false,
            isAgent : false,
            isLocation : false,
            isCustomer : false,
            isSupplier : false,
            isDesignation : false,
            isCostCenter : false,
            isCompany : false,
            isQuantityGO : false,
            isQuantityFO : false,
            isPortSequence : false,
            isSubAccountCode : false,
            isTCDisable : false,
            isBCDisable : false,
            attributeList : [],
            cbInvoiceDtl : []
        };
        $scope.objCBReceipt.cshBankDetail.push(cashBankReceiptDetail);

    };

    $scope.loadCBRcptTable();

    $scope.addCBRcptDtlRow = function(tables) {
        var len = tables.length;
        var table = {};
        table = {
            siNo : 1,
            subgroupcode : '',
            acctName : '',
            subAccountCode : '',
            shortDetail : '',
            currency : '',
            exgRate : '',
            bcamount : '',
            tcamount : '',
            voyageCode : '',
            vesselCode : '',
            sectorCode : '',
            employeeCode : '',
            portCode : '',
            portSequence : '',
            departmentCode : '',
            agentCode : '',
            countryCode : '',
            customerCode : '',
            supplierCode : '',
            designationCode : '',
            costCenter : '',
            companyCode : $scope.objCBReceipt.companyCode,
            quantityGO : '',
            quantityFO : '',
            isTradeDebtors : false,
            isVoyage : false,
            isJvType : false,

            isVessel : false,
            isService : false,
            isEmployee : false,
            isPort : false,
            isDepartment : false,
            isAgent : false,
            isLocation : false,
            isCustomer : false,
            isSupplier : false,
            isDesignation : false,
            isCostCenter : false,
            isCompany : false,
            isQuantityGO : false,
            isQuantityFO : false,
            isPortSequence : false,
            isSubAccountCode : false,
            isExDisable : false,
            isTCDisable : false,
            isBCDisable : false,
            attributeList : [],
            cbInvoiceDtl : []
        };
        table.siNo = len + 1;
        tables.push(table);
    };

    $scope.removeCBRcptRow = function(table) {
        $scope.tablerow = [];
        angular.forEach(table, function(row, index) {
            var check = row.select;
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            } else {

            }
        });
        $scope.objCBReceipt.cshBankDetail = $scope.tablerow;
        $scope.totalAmountCalculation();

    };

    $scope.$watch('objCBReceipt.companyCode', function (newVal) {
        if (newVal) {
            angular.forEach($scope.objCBReceipt.cshBankDetail, function (row) {
                if (!row.companyCode) {
                    row.companyCode = newVal;
                }
            });
        }
    });
    
    /**
     * bc to tc amount calculation on detail table
     */
    $scope.BCtoTCAmountCalculationForPartyAccountDetTbl = function(bcAmount, trIndex, row) {
        /*
         * if(bcAmount!=undefined && bcAmount!=0 && bcAmount!=''){
         * if(row.exgRate!=undefined && row.exgRate!=0 && row.exgRate!=""){ var
         * tcamount =Number((parseFloat(bcAmount) *row.exgRate)); row.tcamount =
         * parseFloat($scope.checkIsNaN(tcamount)).toFixed(3);
         * $scope.totalAmountCalculation(); }else{
         * $scope.objCBReceipt.exchangeRate=1; var bcAmt =
         * Number((parseFloat(bcAmount) * row.exgRate)); row.tcamount =
         * parseFloat($scope.checkIsNaN(bcAmt)).toFixed(3);
         * $scope.totalAmountCalculation(); } }
         */
        if (bcAmount != undefined && bcAmount != 0 && bcAmount != '') {
            if (row.tcamount != undefined && row.tcamount != 0 && row.tcamount != "") {
                var tcamount = Number((parseFloat(row.tcamount) / parseFloat(bcAmount)));
                row.exgRate = parseFloat($scope.checkIsNaN(tcamount)).toFixed(3);
                var tcamount1 = Number((parseFloat(bcAmount) * row.exgRate));
                row.tcamount = parseFloat($scope.checkIsNaN(tcamount1)).toFixed(3); 
                $scope.totalAmountCalculation();
            } else if (row.exgRate != undefined && row.exgRate != 0 && row.exgRate != "") {
                var tcamount = Number((parseFloat(bcAmount) * row.exgRate));
                row.tcamount = parseFloat($scope.checkIsNaN(tcamount)).toFixed(3);
                $scope.totalAmountCalculation();
            } else {
                $scope.objCBReceipt.exgRate = 1;
                var bcAmt = Number((parseFloat(bcAmount) * row.exgRate));
                row.tcamount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(3);
                $scope.totalAmountCalculation();
            }
        }

    }
    /**
     * tc to bc amount calculation on detail table
     */
    $scope.TCtoBCAmountCalculationForPartyAccountDetTbl = function(tcAmount, trIndex, row) {
        debugger;
        if (row.exgRate != 0 && row.exgRate != "") {
            var bcAmt = Number(parseFloat(tcAmount) / parseFloat(row.exgRate));
            row.bcamount = parseFloat(bcAmt).toFixed(2);
            var bcAmt = Number(parseFloat(tcAmount) / row.exgRate);
            row.bcamount = parseFloat(bcAmt1).toFixed(2);
            $scope.totalAmountCalculation();
        } else {
            row.exgRate = 1.0;
            // var bcAmt = Math.floor((parseFloat(tcAmount) /
            // row.exgRate)*100/100);
            var bcAmt = Number(parseFloat(tcAmount) / row.exgRate);
            row.bcamount = parseFloat(bcAmt).toFixed(2);
            $scope.totalAmountCalculation();
        }
    }

    /**
     * exchange rate calculation and fetch into bc amount,tc amount on detail
     * table
     */
    $scope.calculationExchangeRateOnDtlTable = function(exchagerate, index, row) {
        if (exchagerate > 0) {
            if (parseFloat(exchagerate) < row.fromCurrency || parseFloat(exchagerate) > row.toCurrency) {
                logger.logError("Please Enter Exchange Rate Between " + row.fromCurrency + " and " + row.toCurrency);
                row.exgRate = 0;
            } else {
                if (isNaN(parseFloat(row.tcamount, 10))) {
                    if (isNaN(parseFloat(row.bcamount, 10))) {
                        var bcAmt = Math.floor(((isNaN(parseFloat(row.tcamount, 10)) ? 0 : row.tcamount) / parseFloat(exchagerate)) * 100) / 100;
                        var tcAmt = Math.floor(((isNaN(parseFloat(row.bcamount, 10)) ? 0 : row.bcamount) * parseFloat(exchagerate)) * 100) / 100;

                        row.bcamount = parseFloat(bcAmt).toFixed(2);
                        row.tcamount = parseFloat(tcAmt).toFixed(2);
                    } else {
                        var tcAmt = Math.floor(((isNaN(parseFloat(row.bcamount, 10)) ? 0 : row.bcamount) * parseFloat(exchagerate)) * 100) / 100;
                        row.tcamount = parseFloat(tcAmt).toFixed(2);
                    }
                } else {
                    var bcAmt = Math.floor(((isNaN(parseFloat(row.tcamount, 10)) ? 0 : row.tcamount) / parseFloat(exchagerate)) * 100) / 100;
                    row.bcamount = parseFloat(bcAmt).toFixed(2);
                }
                $scope.totalAmountCalculation();
            }

        } else {
            row.bcamount = 0;
            $scope.totalAmountCalculation();
        }
    }

    $scope.totalAmountCalculation = function() {
        debugger;
        var cbrDtlPartyAcctRowDatas = $scope.objCBReceipt.cshBankDetail;
        var bcAmt = 0, tcAmt = 0;
        angular.forEach(cbrDtlPartyAcctRowDatas, function(item, key) {
            var cbpTblRowData = cbrDtlPartyAcctRowDatas[key];

            bcAmt = bcAmt + parseFloat(item.bcamount);
            tcAmt = tcAmt + parseFloat(item.tcamount);
            $scope.cbRcptDtlTotalAmt.totalBCAmount = bcAmt.toFixed(2);
            $scope.cbRcptDtlTotalAmt.totalTCAmount = tcAmt.toFixed(2);

        });
    }

    /*
     * $scope.totalAmountCalculation= function(){ var cbrDtlPartyAcctRowDatas =
     * $scope.objCBReceipt.cshBankDetail; var bcAmt=0,tcAmt=0, totalBCAmt=0.0,
     * totalTCAmt=0.0;
     * 
     * angular.forEach(cbrDtlPartyAcctRowDatas, function (item, key) {
     * if(cbrDtlPartyAcctRowDatas[key].bcamount!="" ||
     * cbrDtlPartyAcctRowDatas[key].tcamount!=""){ bcAmt +=
     * parseFloat(cbrDtlPartyAcctRowDatas[key].bcamount); tcAmt +=
     * parseFloat(cbrDtlPartyAcctRowDatas[key].tcamount);
     *  } });
     * 
     * totalBCAmt+=bcAmt; totalTCAmt+=tcAmt;
     * 
     * $scope.cbRcptDtlTotalAmt.totalBCAmount=totalBCAmt.toFixed(2);
     * $scope.cbRcptDtlTotalAmt.totalTCAmount=totalTCAmt.toFixed(2); }
     */

    /**
     * Edit - fetch the details on Edit with "Voucher No"
     */

    if ($scope.edit || $scope.isView) {
        $http.get('app/cashbankreceipt/getReceiptVoucherDetailforEdit?voucherNo=' + voucherNo + '&_=' + new Date().getTime()).success(function(data) {
            $scope.isEdit1 = true;
            // Suppress the tableCtrlCR voyage-watch auto-fill during this load so each
            // detail row's SAVED sector/vessel is preserved (not clobbered by the voyage
            // default). Cleared shortly after load so genuine user voyage changes still fill.
            $scope.cbrRowLoading = true;
            $timeout(function() { $scope.cbrRowLoading = false; }, 900);
            debugger;
            console.log("data::::::::::::::::::::::::::::::::::::::VIEW AND EDIT DATA::::::::::::::");
            console.log(data);
            $scope.objCBReceipt = data;
            if ($scope.objCBReceipt.paymentMode == "B") {
                $scope.cashList = [];
                $scope.bankList = data.lCashBankAccountList;
                $scope.objCBReceipt.bankAcc = data.accountName;
                $scope.objCBReceipt.accountName = data.accountName;

            } else {
                $scope.bankList = [];
                $scope.cashList = data.lCashBankAccountList;
                $scope.objCBReceipt.cashAcc = data.accountName;
                $scope.objCBReceipt.accountName = data.accountName;

            }

            $scope.totalAmountCalculation();
            $scope.receipt = true;
        }).error(function(data) {
        });
    }

    /***************************************************************************
     * save functionality
     * ******************************************************************************************
     */
    $scope.logValidExgRateErrorMessage = "";

    $scope.submit = function(cashBankReceiptForm) {
        // $('#addBtn,#updateBtn').attr('disabled',true);
        if (new validationService().checkFormValidity($scope.cashBankReceiptForm)) {
            $scope.save(cashBankReceiptForm);
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.cashBankReceiptForm.$validationSummary), 5500, 'trustedHtml');
            $('#addBtn,#updateBtn').attr('disabled', false);
        }
    };

    $scope.submitAgentReceipt = function(cashBankReceiptForm) {
        if (new validationService().checkFormValidity($scope.cashBankReceiptForm)) {
            $scope.saveoverdue(cashBankReceiptForm);
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.cashBankReceiptForm.$validationSummary), 5500, 'trustedHtml');
        }
    };
    
    $scope.save = function() {
        // $scope.objCBReceipt.cbReceiptDate = $("#txtReceiptDate").val();
        $scope.objCBReceipt.chequeDate = $("#txtChequeDate").val();
        console.log("compay")
             if (parseFloat($scope.objCBReceipt.bcAmountHdr) !=0 && parseFloat($scope.cbRcptDtlTotalAmt.totalBCAmount) !=0){
        // if ($scope.files.length > 0 || ($scope.objCBReceipt.userId ="E312" ||
        // $scope.objCBReceipt.userId =="E365")) {
          if ($scope.files.length > 0) {
              if ($scope.files.length >= 1) {
            var isExgRateValid = $scope.validateExchangeRate($scope.objCBReceipt);
            if (isExgRateValid) {
                if (parseFloat($scope.objCBReceipt.bcAmountHdr) == parseFloat($scope.cbRcptDtlTotalAmt.totalBCAmount)) {
                    console.log("send data")
                    console.log($scope.objCBReceipt)
                    /* if(!$scope.edit){ */
                    $http.post('app/cashbankreceipt/saveCashBankReceiptData', $scope.objCBReceipt).success(function(result) {
                        console.log("result")
                        console.log(result)
                        if (result.success) {

                            result.code = result.sReceiptCode;
                            if ($scope.files.length > 0) {

                                angular.forEach($scope.files, function(files, index) {
                                    var frmData = new FormData();
                                    frmData.append("file", files);
                                    frmData.append("quotation", result.code);
                                    $.ajax({
                                        type : "POST",
                                        url : "app/Quotation/saveuploadfile",
                                        data : frmData,
                                        contentType : false,
                                        processData : false,
                                        success : function(result) {
                                            logger.logSuccess("Created successfully!");
                                            $location.path("/transaction/cashbankreceipt/list");
                                        }
                                    });
                                });

                            }

                            logger.logSuccess("Cash Bank Receipt added successfully");
                            $location.path("/transaction/cashbankreceipt/list");

                            $('#addBtn,#updateBtn').attr('disabled', false);

                            var voucherNo = result.sReceiptCode;
                            $timeout(function() {
                                var url = 'app/cashbankreceipt/print?voucherNo=' + voucherNo;
                                var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                                wnd.print();
                            }, 1000);
                        } else {
                            if (result.message != '') {
                                logger.logError(result.message);
                            } else {
                                logger.logError("Receipt Code Already Exist");
                            }
                            $('#addBtn,#updateBtn').attr('disabled', false);

                        }

                    }).error(function(data) {
                        $('#addBtn,#updateBtn').attr('disabled', false);
                        console.log(data);
                    });
                    /*
                     * }else{
                     * $http.post('app/cashbankreceipt/updateCashBankReceiptData',
                     * $scope.objCBReceipt).success(function(result) { if
                     * (result == false) {
                     * $('#addBtn,#updateBtn').attr('disabled',false);
                     * logger.logError("Receipt Code Already Exist"); } else {
                     * $('#addBtn,#updateBtn').attr('disabled',false);
                     * logger.logSuccess("Updated successfully");
                     * $location.path("/transaction/cashbankreceipt/list"); }
                     * 
                     * }).error(function(data) { console.log(data);
                     * $('#addBtn,#updateBtn').attr('disabled',false); }); }
                     */
                } else {
                    logger.logError("Amount doesn't match !..");
                    $('#addBtn,#updateBtn').attr('disabled', false);
                }
            } else {
                logger.logError($scope.logValidExgRateErrorMessage);
            }

        }
          }else {
           logger.logError("Please Select the File and Click Plus Button");
        } 
          }else{
            logger.logError("Amount doesn't match!..");
        }

        // }
    }

    // draft

    $scope.saveDraft = function() {
        /* if(!$scope.edit){ */

        // if ($scope.files.length > 0) {
var locakedclosevoyage=false;

if($scope.objCBReceipt.bankMode=='CHEQUE' && $scope.objCBReceipt.pmtType=='B'){
    if (!$scope.objCBReceipt.chequeNO ) {
        logger.logError("Cheque No is Required");
        return;
    }
    if (!$scope.objCBReceipt.chequeDate) {
        logger.logError("Cheque Date is Required");
        return;
    }
    }
        
if($scope.objCBReceipt.lockedvoyages==true &&  parseFloat($scope.cbRcptDtlTotalAmt.totalBCAmount)>500){
	locakedclosevoyage=true;
}
    	
   	if(!locakedclosevoyage){
        $http.post('app/cashbankreceipt/saveCashBankReceiptDataDraft', $scope.objCBReceipt).success(function(result) {
            if (result.success) {

                result.code = result.sReceiptCode;
                if ($scope.files.length > 0) {

                    angular.forEach($scope.files, function(files, index) {
                        var frmData = new FormData();
                        frmData.append("file", files);
                        frmData.append("quotation", result.code);
                        $.ajax({
                            type : "POST",
                            url : "app/Quotation/saveuploadfile",
                            data : frmData,
                            contentType : false,
                            processData : false,
                            success : function(result) {
                                logger.logSuccess("Created successfully!");
                                $location.path("/transaction/cashbankreceipt/list");
                            }
                        });
                    });

                }

                logger.logSuccess("Cash Bank Receipt draft successfully");
                $location.path("/transaction/cashbankreceipt/list");

                $('#addBtn,#updateBtn').attr('disabled', false);

                var voucherNo = result.sReceiptCode;
                /*
                 * $timeout(function() { var url =
                 * 'app/cashbankreceipt/print?voucherNo=' + voucherNo; var wnd =
                 * window.open(url, 'Simatech',
                 * 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                 * wnd.print(); }, 1000);
                 */
            } else {
                logger.logError("Receipt Code Already Exist");
                $('#addBtn,#updateBtn').attr('disabled', false);
            }

        }).error(function(data) {
            $('#addBtn,#updateBtn').attr('disabled', false);
            console.log(data);
        });
   	}else{
 	   logger.logError("The selected voyage is closed in the wpr. And the Total amount is above $500"); 
    }
        // } else {
        // logger.logError("Please Select the File");
        // }
        /*
         * }else{
         * $http.post('app/cashbankreceipt/updateCashBankReceiptDataDraft',
         * $scope.objCBReceipt).success(function(result) { if (result == false) {
         * $('#addBtn,#updateBtn').attr('disabled',false);
         * logger.logError("Receipt Code Already Exist"); } else {
         * $('#addBtn,#updateBtn').attr('disabled',false);
         * logger.logSuccess("Updated successfully");
         * $location.path("/transaction/cashbankreceipt/list"); }
         * 
         * }).error(function(data) { console.log(data);
         * $('#addBtn,#updateBtn').attr('disabled',false); }); }
         */

    }

    $scope.saveoverdue = function() {
        debugger;
        // $scope.objCBReceipt.cbReceiptDate = $("#txtReceiptDate").val();

        $scope.objCBReceipt.chequeDate = $("#txtChequeDate").val();
        $scope.objCBReceipt.isAgent = 'Y';
        $scope.objCBReceipt.paymentMode = 'A';
        $scope.objCBReceipt.accountName = '10090017';

        if ($scope.agentviewonly == true) {
            if ($scope.files.length > 0) {
                var isExgRateValid = $scope.validateExchangeRate($scope.objCBReceipt);
                if (parseFloat($scope.objCBReceipt.bcAmountHdr) !=0 && parseFloat($scope.cbRcptDtlTotalAmt.totalBCAmount) !=0){

                if (isExgRateValid) {
                    if (parseFloat($scope.objCBReceipt.bcAmountHdr) == parseFloat($scope.cbRcptDtlTotalAmt.totalBCAmount)) {
                        console.log("send data")
                        console.log($scope.objCBReceipt)
                        /* if(!$scope.edit){ */
                        $http.post('app/cashbankreceipt/saveoverdueData', $scope.objCBReceipt).success(function(result) {
                            console.log("result")
                            console.log(result)
                            if (result.success) {

                                result.code = result.sReceiptCode;
                                if ($scope.files.length > 0) {

                                    angular.forEach($scope.files, function(files, index) {
                                        var frmData = new FormData();
                                        frmData.append("file", files);
                                        frmData.append("quotation", result.code);
                                        $.ajax({
                                            type : "POST",
                                            url : "app/Quotation/saveuploadfile",
                                            data : frmData,
                                            contentType : false,
                                            processData : false,
                                            success : function(result) {
                                                logger.logSuccess("Created successfully!");
                                                $location.path("/transaction/overduefreight/list");
                                            }
                                        });
                                    });

                                }

                                logger.logSuccess("OverDue Freight added successfully");
                                $location.path("/transaction/overduefreight/list");

                                $('#addBtn,#updateBtn').attr('disabled', false);

                                var voucherNo = result.sReceiptCode;
                                $timeout(function() {
                                    var url =  'app/cashbankreceipt/printOverdue?voucherNo=' + voucherNo;
                                    var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                                    wnd.print();
                                }, 1000);
                            } else {
                                if (result.message != '') {
                                    logger.logError(result.message);
                                } else {
                                    logger.logError("Receipt Code Already Exist");
                                }
                                $('#addBtn,#updateBtn').attr('disabled', false);

                            }

                        }).error(function(data) {
                            $('#addBtn,#updateBtn').attr('disabled', false);
                            console.log(data);
                        });

                    } else {
                        logger.logError("Amount doesn't match !..");
                        $('#addBtn,#updateBtn').attr('disabled', false);
                    }
                } else {
                    logger.logError($scope.logValidExgRateErrorMessage);
                }
                }else {
                    logger.logError("Amount is not to be zero!..");
                   
                }

            } else {
                logger.logError("Please Select the File and Click Plus Button");
            }
        } else {

            var isExgRateValid = $scope.validateExchangeRate($scope.objCBReceipt);
            if (isExgRateValid) {
                if (parseFloat($scope.objCBReceipt.bcAmountHdr) == parseFloat($scope.cbRcptDtlTotalAmt.totalBCAmount)) {
                    console.log("send data")
                    console.log($scope.objCBReceipt)
                    /* if(!$scope.edit){ */
                    $http.post('app/cashbankreceipt/saveoverdueData', $scope.objCBReceipt).success(function(result) {
                        console.log("result")
                        console.log(result)
                        if (result.success) {

                            result.code = result.sReceiptCode;
                            if ($scope.files.length > 0) {

                                angular.forEach($scope.files, function(files, index) {
                                    var frmData = new FormData();
                                    frmData.append("file", files);
                                    frmData.append("quotation", result.code);
                                    $.ajax({
                                        type : "POST",
                                        url : "app/Quotation/saveuploadfile",
                                        data : frmData,
                                        contentType : false,
                                        processData : false,
                                        success : function(result) {
                                            logger.logSuccess("Created successfully!");
                                            $location.path("/transaction/overduefreight/list");
                                        }
                                    });
                                });

                            }

                            logger.logSuccess("OverDue Freight added successfully");
                            $location.path("/transaction/overduefreight/list");
                            $('#addBtn,#updateBtn').attr('disabled', false);

                            var voucherNo = result.sReceiptCode;
                            $timeout(function() {
                                var url =  'app/cashbankreceipt/printOverdue?voucherNo=' + voucherNo;
                                var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                                wnd.print();
                            }, 1000);
                        } else {
                            if (result.message != '') {
                                logger.logError(result.message);
                            } else {
                                logger.logError("Receipt Code Already Exist");
                            }
                            $('#addBtn,#updateBtn').attr('disabled', false);

                        }

                    }).error(function(data) {
                        $('#addBtn,#updateBtn').attr('disabled', false);
                        console.log(data);
                    });

                } else {
                    logger.logError("Amount doesn't match !..");
                    $('#addBtn,#updateBtn').attr('disabled', false);
                }
            } else {
                logger.logError($scope.logValidExgRateErrorMessage);
            }

        }
    }
    /**
     * validate Exchange Rate on Save
     */
    $scope.logValidExgRateErrorMessage = "";

    $scope.validateExchangeRate = function(objCBReceipt) {
        debugger;
        var HdrLogErrMessage = "", DtlLogErrMessage = "", loggerMsg = "", isFlag = true;
        if (parseFloat(objCBReceipt.exchangeRate) < objCBReceipt.fromCurrency || parseFloat(objCBReceipt.exchangeRate) > objCBReceipt.toCurrency) {
            HdrLogErrMessage = "Header: Please Enter Exchange Rate Between " + objCBReceipt.fromCurrency + " and " + objCBReceipt.toCurrency + "<br><br>";
            objCBReceipt.exchangeRate = 0;
            isFlag = false;

        }
        var cbrLength = objCBReceipt.cshBankDetail.length;
        if (cbrLength > 0) {
            angular.forEach(objCBReceipt.cshBankDetail, function(row, index) {

                if (parseFloat(row.exgRate) < row.fromCurrency || parseFloat(row.exgRate) > row.toCurrency) {
                    if (DtlLogErrMessage == "") {
                        DtlLogErrMessage = "Row " + row.siNo + " : Please Enter Exchange Rate Between " + row.fromCurrency + " and " + row.toCurrency + "<br>";

                        row.exgRate = 0;

                    } else {
                        DtlLogErrMessage += "Row " + row.siNo + " : Please Enter Exchange Rate Between " + row.fromCurrency + " and " + row.toCurrency;

                        row.exgRate = 0;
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

    $scope.isFileUpload = false;
    $scope.showReceiptInvoicePopup = function(selectedIndex, rowData, screenName) {
        if (screenName == "cashbankReceipt") {
            $scope.isFileUpload = false;
        } else if (screenName == "agencyReceipt") {
            $scope.isFileUpload = true;
        }
        if($scope.objCBReceipt.cbReceiptDate == ''){
            logger.logError("please select Voucher Dt");
        }
        else if (rowData.subAccountCode == "" || rowData.subAccountCode == undefined) {
            logger.logError("please select Sub account code");
        } else if (rowData.companyCode == "" || rowData.companyCode == undefined) {
            logger.logError("please select Company code");
        } else {
            ngDialog.open({
                scope : $scope,
                template : 'views/finance/transaction/cashbankreceipt/cashBankReceiptInvoiceDialog',
                controller : $controller('cashbankReceiptInvoiceDtlAddCtrl', {
                    $scope : $scope,
                    rowData : rowData,
                    selectedRowId : selectedIndex,
                    voucherdt:$scope.objCBReceipt.cbReceiptDate
                }),
                className : 'ngdialog-theme-plain',
                showClose : false,
                closeByDocument : false,
                closeByEscape : false,
                preCloseCallback : $scope.getList
            });
        }

    }

    $scope.isOwner = false;
    $scope.checkOwner = function() {
        $http.get('app/cashbankreceipt/checkOwnerUser').success(function(data) {
            console.log("owner")
            console.log(data)
            $scope.isOwner = data;
        });
    }
    $scope.checkOwner();

});

app.controller('cashbankReceiptInvoiceDtlAddCtrl', function($scope, $rootScope, $http, $filter, logger, ngDialog, rowData,
        selectedRowId,voucherdt) {
    $scope.totalBCAmount = 0.0;
    $scope.totalTCAmount = 0.0;
    $scope.itemsByPage = 100;
    debugger;
    if (rowData.subAccountCode == "" || rowData.subAccountCode == undefined) {
        logger.logError("please select Sub account code");
    } else {
        $scope.rowCollection = [];
        $http.get('app/cashbankreceipt/getIAReceiptListWithCompany?customerCode=' + rowData.subAccountCode + '&companyCode=' + rowData.companyCode+ '&voucherdt=' + voucherdt).success(function(datas) {
            debugger;
            console.log(datas)
            $scope.receiptList = datas.lReceiptList;
            $scope.pendingInvoices = datas.lPendingInvoice;
            $scope.rowCollection = datas.lPendingInvoice;
            debugger;
            if (rowData.cbInvoiceDtl.length > 0) {
                angular.forEach(rowData.cbInvoiceDtl, function(row, index) {
                    var foundItemVen = $filter('filter')($scope.rowCollection, {
                        invoiceNo : row.invoiceNo
                    })[0];
                    var indexVen = $scope.rowCollection.indexOf(foundItemVen);
                    if (indexVen > -1) {
                        $scope.rowCollection[indexVen].select = true;
                        $scope.rowCollection[indexVen].paidTCAmount = rowData.cbInvoiceDtl[index].paidTCAmount;
                        $scope.rowCollection[indexVen].paidBCAmount = rowData.cbInvoiceDtl[index].paidBCAmount;
                    }
                });
                $scope.calculateTotalAmountForIA();
            }
            if ($scope.rowCollection.length < 0) {
                logger.logError("No pending invoice for this customer");
            }
        }).error(function(datas) {
        });
    }
    $scope.checkamt = function(amount1, amount2) {
        if(amount1 < 0 && amount2 < 0){
             if (amount1 > amount2)
            logger.logError("Paid Amount should be lesser than Balance Amount");
        }else{
        if (amount2 > amount1)
            logger.logError("Paid Amount should be lesser than Balance Amount");
        }
    }

    $scope.cancelng = function() {
        ngDialog.close();
    }

    $scope.calculateBCAmountForIA = function(rowData) {
        debugger;
        rowData.paidBCAmount = (parseFloat(rowData.paidTCAmount) / parseFloat(rowData.exchangeRate)).toFixed(2);
        $scope.calculateTotalAmountForIA();
    }

    $scope.calculateTCAmountForIA = function(rowData) {
        debugger;
        rowData.paidTCAmount = (parseFloat(rowData.paidBCAmount) * parseFloat(rowData.exchangeRate)).toFixed(2);
        $scope.calculateTotalAmountForIA();
    }

    $scope.calculateTotalAmountForIA = function() {
        debugger;
        $scope.totalBCAmount = 0.0;
        $scope.totalTCAmount = 0.0;
        $scope.currencyCode = '';
        $scope.exchangerate = '';
        var iCounter = 0;
        // Sum of the selected invoices' own ex-rates -> averaged below, instead of
        // just keeping whichever row was processed last (that ignored the other
        // selected invoices' rates entirely).
        var exgRateSum = 0;
        angular.forEach($scope.rowCollection, function(row, index) {
            var check = row.select;
            if (check == true) {
                console.log(row);
                if (iCounter == 0) {
                    iCounter++;
                    $scope.currencyCode = row.currencyCode;
                    exgRateSum += parseFloat(row.exchangeRate);
                    $scope.totalBCAmount = parseFloat($scope.totalBCAmount) + parseFloat(row.paidBCAmount);
                    $scope.totalTCAmount = parseFloat($scope.totalTCAmount) + parseFloat(row.paidTCAmount);
                } else {
                    if ($scope.currencyCode == row.currencyCode) {
                        iCounter++;
                        exgRateSum += parseFloat(row.exchangeRate);
                        $scope.totalBCAmount = parseFloat($scope.totalBCAmount) + parseFloat(row.paidBCAmount);
                        $scope.totalTCAmount = parseFloat($scope.totalTCAmount) + parseFloat(row.paidTCAmount);
                    } else {
                        row.select = false;
                        logger.logError("System doesn't allow Multicurrency option");
                    }
                }
            } else {

            }
        });
        if (iCounter > 0) {
            // AED is pegged -- always 3.6725, not an average of whatever the selected
            // invoices happen to carry.
            $scope.exchangerate = String($scope.currencyCode).toUpperCase().indexOf('AED') >= 0 ?
                3.6725 : (exgRateSum / iCounter).toFixed(4);
        }
    }

    $scope.saveInvoiceDtl = function(displayedCollection) {
        debugger;
        var isFlag = true;
        rowData.cbInvoiceDtl = [];
        angular.forEach($scope.rowCollection, function(row, index) {

            if (isFlag) {
                var check = row.select;
                if (check == true) {
                    // if(row.paidBCAmount > row.balanceAmount ||
                    // row.paidTCAmount > row.balanceAmount )
                    if (row.paidBCAmount > row.balanceAmount) {
                        logger.logError("Paid Amount should be lesser than Balance Amount at Invoice No: " + row.invoiceNo);
                    } else {
                        if (row.paidBCAmount == 0 || row.paidBCAmount == null) {
                            isFlag = false;
                            logger.logError("Amount should be greater than 0 for selected row ");
                        } else {
                            isFlag = true;
                            rowData.cbInvoiceDtl.push(row);

                        }

                    }
                }
            }

        });

        if (rowData.cbInvoiceDtl.length > 0 && isFlag) {
            var sInvoiceNo = '';
            angular.forEach(rowData.cbInvoiceDtl, function(row, index) {
                if (index == 0)
                    sInvoiceNo = sInvoiceNo + row.invoiceNo
                else
                    sInvoiceNo = sInvoiceNo + ',' + row.invoiceNo;
            });
            rowData.bcamount = $scope.totalBCAmount.toFixed(2);
            rowData.tcamount = $scope.totalTCAmount.toFixed(2);
            rowData.currency = $scope.currencyCode;
            rowData.exgRate = $scope.exchangerate;
            rowData.isTCDisable = true;
            rowData.isBCDisable = true;
            rowData.isExDisable = true;
            // rowData.shortDetail=sInvoiceNo;
            // Header Exchange Rate is fetched from today's default rate when the currency
            // is first picked, so it goes stale once invoices are allocated at their own
            // (possibly different) rate. Sync it to the allocated invoices' rate so the
            // header doesn't show a rate that disagrees with what was actually allocated.
            if ($scope.objCBReceipt && $scope.currencyCode &&
                String($scope.objCBReceipt.currency).toUpperCase().indexOf(String($scope.currencyCode).toUpperCase()) >= 0) {
                $scope.objCBReceipt.exchangeRate = $scope.exchangerate;
            }
            $scope.totalAmountCalculation(rowData.bcamount);
            ngDialog.close();
        }
    }

    /**
     * Agency Receipts Screen
     * 
     * uploadAgencyReceiptInvoicePopup(trIndex,row)
     */

    $scope.fileUpload = function() {
        ngDialog.open({
            template : 'ARFileModal',
            scope : $scope
        });

    }
    $rootScope.uploadAgentReceiptFile = function(element) {
        $scope.excelfile = element.files[0];
        console.log($scope.excelfile);
    }

    $rootScope.uploadAgencyReceiptInvoicePopup = function() {
        debugger;
        var excelfile = $scope.excelfile;
        var fileExtension = excelfile.name;
        var fName = [];
        fName = fileExtension.split(".");
        console.log(fName);
        for (var i = 0; i < fName.length; i++) {
            if (fName[i] == "xls" || fName[i] == "xlsx") {
                var frmData = new FormData();
                frmData.append("file", excelfile);
                frmData.append("customerCode", rowData.subAccountCode);
                console.log("frmData:::::::::");
                console.log(frmData);
                $.ajax({
                    type : "POST",
                    url : "app/cashbankreceipt/pendingInvoiceUpload",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    async : false,
                    success : function(result) {
                        if (result.success) {
                            console.log(result);
                            console.log(result.cashBankReceiptListBean.cbInvoiceDtl);
                            console.log($scope.rowCollection);
                            $scope.rowCheckedUploadedInvoice($scope.rowCollection, result.cashBankReceiptListBean.cbInvoiceDtl);
                            logger.logSuccess("Pending Invoices Uploaded");
                        } else {
                            logger.logError(result.message);
                        }
                    }

                });
            }

        }
    }

    $scope.rowCheckedUploadedInvoice = function(rowCollection, cbInvoiceDtl) {
        angular.forEach(rowCollection, function(row, rowIndex) {
            angular.forEach(cbInvoiceDtl, function(invRow, invRowIndex) {
                if (row.invoiceNo == invRow.invoiceNo) {
                    row.select = true;
                }
            });

        });
    }

});

app.controller('cashBankReceiptViewCtrl', function($scope, $rootScope, $controller, $http, logger, $log, ngDialog, $modal,
$location, $filter, utilsService, CBRECEIPT, $state, sharedProperties, $stateParams, validationService, toaster,$timeout) {
    $scope.show = true;
    $scope.hide = true;

    $scope.cbRcptDtlTotalAmt = {
        totalBCAmount : 0.0,
        totalTCAmount : 0.0
    }
    
    $scope.objCBReceiptTemp = {

            voucherNo : '',

            paymentMode : "B",

            accountName : '',

            companyCode : '',

            bankAcc : '',

            cashAcc : '',

            bcAmountHdr : '',

            tcAmountHdr : '',

            exchangeRate : '',

            currency : '',

            narration : '',

            fromCurrency : 0.0,

            toCurrency : 0.0,

            receivedFrom : '',

            cbReceiptDate : '',

            chequeDate : '',

            chequeNO : '',

            draftMode : '',

            draftNo : '',

            voucherNew : '',

            userId : '',

            cshBankDetail : [],

            files : [],

            addblock : false,

            cbReceiptDatear:'',

            allocamounts:'',

            tradeflag:false,

            lockedvoyages:false

        };
    
    
    $scope.showInvoiceDetails = false;  

    $scope.toggleInvoiceDetails = function () {
        $scope.showInvoiceDetails = !$scope.showInvoiceDetails;
    };
    
    
    $scope.downloadZip = function(salesRpt) {
        console.log("Check 0 ");
        
        $http.post('app/cashbankreceipt/exportToExcel', salesRpt)
            .success(function(data) {
                if (data && data.fileName) {
                    // Set the file name and path
                    $scope.fileName = data.fileName + '.zip';
                    $scope.fileName1 = "/MARSALINER/quotationfilePath/" + data.fileName + '.zip';

                    // Wait for Angular to update ng-href
                    $timeout(function() {
                        var link = document.getElementById('RPTExport');
                        if (link) {
                            link.click();  // Trigger native click on hidden anchor
                        }
                    }, 200);

                    logger.logSuccess("Exported successfully!");
                } else {
                    logger.logError("Failed to export");
                }
            })
            .error(function(data) {
                logger.logError("Error Please Try Again");
            });
    };



 

    /*
     * $scope.downloadNewFile = function(id) { $("#tbnewExport" +
     * id).bind('click', function() { // alert('clicked');
     * 
     * }); $("#tbnewExport" + id).simulateClick('click'); }
     * 
     * $.fn.simulateClick = function() { return this.each(function() { if
     * ('createEvent' in document) { var doc = this.ownerDocument, evt =
     * doc.createEvent('MouseEvents'); evt.initMouseEvent('click', true, true,
     * doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
     * this.dispatchEvent(evt); } else { this.click(); // IE } }); }
     */
    
    $scope.receiptTable = false;

    $scope.loadCBRcptTable = function() {
        cashBankReceiptDetail = {
            siNo : 1,
            subgroupcode : '',
            acctName : '',
            subAccountCode : '',
            shortDetail : '',
            currency : '',
            exgRate : '',
            bcamount : '',
            tcamount : '',
            voyageCode : '',
            vesselCode : '',
            sectorCode : '',
            employeeCode : '',
            portCode : '',
            portSequence : '',
            departmentCode : '',
            agentCode : '',
            countryCode : '',
            customerCode : '',
            supplierCode : '',
            designationCode : '',
            costCenter : '',
            companyCode : '',
            quantityGO : '',
            quantityFO : '',
            isTradeDebtors : false,
            isVoyage : false,
            isJvType : false,

            isVessel : false,
            isService : false,
            isEmployee : false,
            isPort : false,
            isDepartment : false,
            isAgent : false,
            isLocation : false,
            isCustomer : false,
            isSupplier : false,
            isDesignation : false,
            isCostCenter : false,
            isCompany : false,
            isQuantityGO : false,
            isQuantityFO : false,
            isPortSequence : false,
            isSubAccountCode : false,
            attributeList : [],
            cbInvoiceDtl : []
        };
    };

    $scope.loadCBRcptTable();
    $scope.$watch('objCBReceipt.companyCode', function(newValue, oldValue) {
        debugger;
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/getCompanyCurrency?CompanyCode=' + newValue).success(function(datas) {
                $scope.companyCurrency = datas.currencyCode;
            }).error(function(datas) {
            });
        }

    });
    /**
     * View - fetch the details on Edit with "Voucher No"
     */
    debugger;
    var voucherNo = $stateParams.voucherNo;

    if (voucherNo == undefined || voucherNo == null || voucherNo == "") {

    } else {
        var locationurl = $location.url();
        if (locationurl.indexOf("view") > -1) {
            $scope.isView = true;
        }
    }
    if ($scope.isView) {
        $http.get('app/cashbankreceipt/getReceiptVoucherDetailforView?voucherNo=' + voucherNo).success(function(data) {
        	console.log(data);
            $scope.objCBReceipt = data;
            if ($scope.objCBReceipt.paymentMode == "B") {
                $scope.cashList = [];
                $scope.bankList = data.lCashBankAccountList;
                $scope.objCBReceipt.bankAcc = data.accountName;
                $scope.objCBReceipt.accountName = data.accountName;
                $scope.objCBReceipt.paymentMode = 'Bank';
                $scope.show = true;
            } else {
                $scope.bankList = [];
                $scope.cashList = data.lCashBankAccountList;
                $scope.objCBReceipt.cashAcc = data.accountName;
                $scope.objCBReceipt.accountName = data.accountName;
                $scope.objCBReceipt.paymentMode = 'Cash';
                $scope.show = false;
            }

            $scope.totalAmountCalculation();
        }).error(function(data) {
        });
    }

    $scope.totalAmountCalculation = function() {
        var cbrDtlPartyAcctRowDatas = $scope.objCBReceipt.cshBankDetail;
        var bcAmt = 0, tcAmt = 0,localAmt =0, totalBCAmt = 0.0, totalTCAmt = 0.0,allocamounts=0.0;
        angular.forEach(cbrDtlPartyAcctRowDatas, function(item, key) {
            if (cbrDtlPartyAcctRowDatas[key].bcamount != "" || cbrDtlPartyAcctRowDatas[key].tcamount != "") {
                bcAmt += parseFloat(cbrDtlPartyAcctRowDatas[key].bcamount);
                tcAmt += parseFloat(cbrDtlPartyAcctRowDatas[key].tcamount);
                localAmt += parseFloat(cbrDtlPartyAcctRowDatas[key].localAmount);

            }
        });
        totalBCAmt += bcAmt;
        totalTCAmt += tcAmt;
        $scope.cbRcptDtlTotalAmt.totalBCAmount = totalBCAmt.toFixed(2);
        $scope.cbRcptDtlTotalAmt.totalTCAmount = totalTCAmt.toFixed(2);
        $scope.cbRcptDtlTotalAmt.totalLocalAmount = localAmt.toFixed(2);

    }
    
    

    /**
     * print
     */
    $scope.printReceiptVoucherDiv = function(voucherNo) {
        var url = 'app/cashbankreceipt/print?voucherNo=' + voucherNo;
        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();

    }
    

    
    /**

         * Upload Logic...

         */
     
                $rootScope.uploadFile = function (element) {

                    var maxSizeBytes = 12 * 1024 * 1024;

                    if (element.files[0].size > maxSizeBytes) {

                        logger.logError("File size exceeds 12MB. Please upload a smaller file.");

                        return;

                    }

                    $timeout(function () {

                        $scope.objCBReceiptTemp.addblock = false;

                    }, 100);

                    $scope.excelfile = element.files[0];

                    var blob = $scope.excelfile.slice(0, $scope.excelfile.size, '');

                    $scope.excelfile = new File([blob], $scope.excelfile.name.replaceAll("#", "_"), { type: '' });

                }

                $scope.files = [];

                $scope.adduploadfiles = function () {

                    var obj = []

                    $scope.objCBReceiptTemp.addblock = true;

                    if ($scope.checkundefined($scope.excelfile)) {

                        logger.logError("Please select the file");

                    } else {

                        if ($scope.objCBReceiptTemp.fileList == null) {

                            $scope.objCBReceiptTemp.fileList = [];

                        }

                        obj = $filter('filter')($scope.files, {

                            filename: $scope.excelfile.name

                        }, true);

                    }

                    var file = $scope.excelfile.name.split('.').pop();

                    var ext = 'msg,pdf,txt,xls,xlsx,zip,xps,docx,doc,eml,jpeg,png,jpg,MSG,PDF,TXT,XLS,XLSX,ZIP,XPS,DOCX,DOC,JPEG,PNG,JPG,EML';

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

                            success: function (result) {

                                if (!result.success) {

                                    logger.logError(result.message);

                                } else {

                                    $timeout(function () {

                                        $scope.files.push({

                                            filename: $scope.excelfile.name,

                                            file: $scope.excelfile

                                        });

                                    }, 1000);

                                }

                            }

                        });

                    }

                }

                $scope.deleteuploadfiles = function (filelist, filename, index) {

                    $scope.tempfiles = [];

                    $scope.tempfilename = [];

                    $scope.objCBReceiptTemp.filename = filename;

                    angular.forEach($scope.files, function (row, index) {

                        if (filename != row.name) {

                            $scope.tempfiles.push(row);

                        }

                    });

                    $timeout(function () {

                        $scope.objCBReceiptTemp.addblock = false;

                    }, 100);

                    $scope.files = $scope.tempfiles;

                }

                $scope.upload = function (invoiceNo) {

                    if ($scope.files.length > 0) {

                        angular.forEach($scope.files, function (files, index) {

                            var frmData = new FormData();

                            frmData.append("file", files.file);

                            frmData.append("quotation", invoiceNo);

                            $.ajax({

                                type: "POST",

                                url: "app/Quotation/saveuploadfile",

                                data: frmData,

                                contentType: false,

                                processData: false,

                                success: function (result) {

                                    $timeout(function () {

                                        $scope.objCBReceiptTemp.fileList.push({

                                            filename: files.filename,

                                            filepath: '',

                                            invoiceno: invoiceNo

                                        });

                                        logger.logSuccess("File Uploaded successfully!");

                                        $location.path("/transaction/cashbankreceipt/list");

                                    }, 100);

                                }

                            });

                        });

                        $scope.cancel();

                    }

                    else {

                        logger.logError("Please choose a file and click add(+) button")

                    }


                }

                $scope.checkundefined = function (value) {

                    var invalid = false;

                    if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {

                        invalid = true;

                    }

                    return invalid;

                }

     

    $scope.cancel = function() {
        $state.go("app.finance.transaction.cashbankreceipt");
    }

    $scope.cancel1 = function() {
        $state.go('app.reports.finance.invoiceInformation');
    };

    $scope.cancelAgencyReceipt = function() {
        debugger;
        $state.go("app.finance.transaction.agencyreceipt");
    }

});

app.controller('agencyReceiptViewCtrl', function($scope, $rootScope, $controller, $http, logger, $log, ngDialog, $modal, $location
        , $filter, utilsService, CBRECEIPT, $state, sharedProperties, $stateParams, validationService, toaster) {
    $scope.show = true;
    $scope.hide = true;

    $scope.cbRcptDtlTotalAmt = {
        totalBCAmount : 0.0,
        totalTCAmount : 0.0
    }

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
    $scope.loadCBRcptTable = function() {
        cashBankReceiptDetail = {
            siNo : 1,
            subgroupcode : '',
            acctName : '',
            subAccountCode : '',
            shortDetail : '',
            currency : '',
            exgRate : '',
            bcamount : '',
            tcamount : '',
            voyageCode : '',
            vesselCode : '',
            sectorCode : '',
            employeeCode : '',
            portCode : '',
            portSequence : '',
            departmentCode : '',
            agentCode : '',
            countryCode : '',
            customerCode : '',
            supplierCode : '',
            designationCode : '',
            costCenter : '',
            companyCode : '',
            quantityGO : '',
            quantityFO : '',
            isTradeDebtors : false,
            isVoyage : false,
            isVessel : false,
            isService : false,
            isEmployee : false,
            isPort : false,
            isDepartment : false,
            isAgent : false,
            isLocation : false,
            isCustomer : false,
            isSupplier : false,
            isDesignation : false,
            isCostCenter : false,
            isCompany : false,
            isQuantityGO : false,
            isQuantityFO : false,
            isPortSequence : false,
            isSubAccountCode : false,
            attributeList : [],
            cbInvoiceDtl : []
        };
    };

    $scope.loadCBRcptTable();
    $scope.$watch('objCBReceipt.companyCode', function(newValue, oldValue) {
        debugger;
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/getCompanyCurrency?CompanyCode=' + newValue).success(function(datas) {
                $scope.companyCurrency = datas.currencyCode;
            }).error(function(datas) {
            });
        }

    });
    /**
     * View - fetch the details on Edit with "Voucher No"
     */
    debugger;
    var voucherNo = $stateParams.voucherNo;

    if (voucherNo == undefined || voucherNo == null || voucherNo == "") {

    } else {
        var locationurl = $location.url();
        if (locationurl.indexOf("view") > -1) {
            $scope.isView = true;
        }
    }
    if ($scope.isView) {
        $http.get('app/cashbankreceipt/getAgencyReceiptVoucherDetailforView?voucherNo=' + voucherNo).success(function(data) {
            $scope.objCBReceipt = data;

            $scope.totalAmountCalculation();
        }).error(function(data) {
        });
    }

    $scope.totalAmountCalculation = function() {
        var cbrDtlPartyAcctRowDatas = $scope.objCBReceipt.cshBankDetail;
        var bcAmt = 0, tcAmt = 0,localAmt = 0, totalBCAmt = 0.0, totalTCAmt = 0.0;
        angular.forEach(cbrDtlPartyAcctRowDatas, function(item, key) {
            if (cbrDtlPartyAcctRowDatas[key].bcamount != "" || cbrDtlPartyAcctRowDatas[key].tcamount != "") {
                bcAmt += parseFloat(cbrDtlPartyAcctRowDatas[key].bcamount);
                tcAmt += parseFloat(cbrDtlPartyAcctRowDatas[key].tcamount);
                localAmt += parseFloat(cbrDtlPartyAcctRowDatas[key].localAmount);

            }
        });
        totalBCAmt += bcAmt;
        totalTCAmt += tcAmt;
        $scope.cbRcptDtlTotalAmt.totalBCAmount = totalBCAmt.toFixed(2);
        $scope.cbRcptDtlTotalAmt.totalTCAmount = totalTCAmt.toFixed(2);
        $scope.cbRcptDtlTotalAmt.totalLocalAmount = localAmt.toFixed(2);

    }

    /**
     * print
     */
    $scope.printReceiptVoucherDiv = function(voucherNo) {
        var url = 'app/cashbankreceipt/printAgentReceipt?voucherNo=' + voucherNo;
        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();

    }

    $scope.cancel = function() {
        $state.go("app.finance.transaction.cashbankreceipt");
    }

    $scope.cancelAgencyReceipt = function() {
        debugger;
        $state.go("app.finance.transaction.agencyreceipt");
    }

});





app.controller('OverReceiptViewCtrl', function($scope, $rootScope, $controller, $http, logger, $log, ngDialog, $modal, $location
        , $filter, utilsService, CBRECEIPT, $state, sharedProperties, $stateParams, validationService, toaster) {
    $scope.show = true;
    $scope.hide = true;

    $scope.cbRcptDtlTotalAmt = {
        totalBCAmount : 0.0,
        totalTCAmount : 0.0
    }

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
    $scope.loadCBRcptTable = function() {
        cashBankReceiptDetail = {
            siNo : 1,
            subgroupcode : '',
            acctName : '',
            subAccountCode : '',
            shortDetail : '',
            currency : '',
            exgRate : '',
            bcamount : '',
            tcamount : '',
            voyageCode : '',
            vesselCode : '',
            sectorCode : '',
            employeeCode : '',
            portCode : '',
            portSequence : '',
            departmentCode : '',
            agentCode : '',
            countryCode : '',
            customerCode : '',
            supplierCode : '',
            designationCode : '',
            costCenter : '',
            companyCode : '',
            quantityGO : '',
            quantityFO : '',
            isTradeDebtors : false,
            isVoyage : false,
            isVessel : false,
            isService : false,
            isEmployee : false,
            isPort : false,
            isDepartment : false,
            isAgent : false,
            isLocation : false,
            isCustomer : false,
            isSupplier : false,
            isDesignation : false,
            isCostCenter : false,
            isCompany : false,
            isQuantityGO : false,
            isQuantityFO : false,
            isPortSequence : false,
            isSubAccountCode : false,
            attributeList : [],
            cbInvoiceDtl : []
        };
    };

    $scope.loadCBRcptTable();
    $scope.$watch('objCBReceipt.companyCode', function(newValue, oldValue) {
        debugger;
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/getCompanyCurrency?CompanyCode=' + newValue).success(function(datas) {
                $scope.companyCurrency = datas.currencyCode;
            }).error(function(datas) {
            });
        }

    });
    /**
     * View - fetch the details on Edit with "Voucher No"
     */
    debugger;
    var voucherNo = $stateParams.voucherNo;

    if (voucherNo == undefined || voucherNo == null || voucherNo == "") {

    } else {
        var locationurl = $location.url();
        if (locationurl.indexOf("view") > -1) {
            $scope.isView = true;
        }
    }
    if ($scope.isView) {
        $http.get('app/cashbankreceipt/getOverdueDetailforView?voucherNo=' + voucherNo).success(function(data) {
            $scope.objCBReceipt = data;

            $scope.totalAmountCalculation();
        }).error(function(data) {
        });
    }

    $scope.totalAmountCalculation = function() {
        var cbrDtlPartyAcctRowDatas = $scope.objCBReceipt.cshBankDetail;
        var bcAmt = 0, tcAmt = 0, totalBCAmt = 0.0, totalTCAmt = 0.0;
        angular.forEach(cbrDtlPartyAcctRowDatas, function(item, key) {
            if (cbrDtlPartyAcctRowDatas[key].bcamount != "" || cbrDtlPartyAcctRowDatas[key].tcamount != "") {
                bcAmt += parseFloat(cbrDtlPartyAcctRowDatas[key].bcamount);
                tcAmt += parseFloat(cbrDtlPartyAcctRowDatas[key].tcamount);
            }
        });
        totalBCAmt += bcAmt;
        totalTCAmt += tcAmt;
        $scope.cbRcptDtlTotalAmt.totalBCAmount = totalBCAmt.toFixed(2);
        $scope.cbRcptDtlTotalAmt.totalTCAmount = totalTCAmt.toFixed(2);
    }

    /**
     * print
     */
    $scope.printReceiptVoucherDiv = function(voucherNo) {
        var url = 'app/cashbankreceipt/printOverdue?voucherNo=' + voucherNo;
        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();

    }

    $scope.cancel = function() {
        $state.go("app.finance.transaction.cashbankreceipt");
    }

    $scope.cancelAgencyReceipt = function() {
        debugger;
        $state.go("app.finance.transaction.overduefreight");
    }

});

app.controller('tableCtrlCR', function($scope, $http, $filter, logger) {
    debugger;

    // $scope.freightView = false;
    
    $scope.$watch('objCBReceipt.cshBankDetail[trIndex].companyCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            if (!$scope.isEdit1)
                $scope.objCBReceipt.cshBankDetail[$scope.$index].acctName = '';
        }
    });
    
    $scope.$watch('objCBReceipt.cshBankDetail[trIndex].bcamount', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            if (!$scope.isEdit1) {
                var row = $scope.objCBReceipt.cshBankDetail[$scope.$index];
                row.localAmount = $scope.cbrLocalAmtAed(row.tcamount, newValue, row.currency);
            }
            $scope.totalAmountCalculation();
        }
    });
    
      $scope.$watch('objCBReceipt.cshBankDetail[trIndex].companyCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
                $http.get('app/commonUtility/voyageListByCompany?company='+newValue).success(function(datas) {
                    $scope.voyageList = datas;
                    }).error(function(datas) {
                });
       
        }
    });
      
    //Voyage based PORT display //
      $scope.$watch('objCBReceipt.cshBankDetail[trIndex].voyageCode', function(newValue, oldValue) {
          if(newValue!=undefined && newValue!=null && newValue!='' && newValue!='MISC.VOYAGES'){
              $http.post('app/commonUtility/getPortByVoyage?voyageId='+newValue).success(function(datas) {
                  $scope.portList = datas.portList;
              }); 
              
              $http.get('app/purchaseinvoice/getVoyagecheck?voyageCode='+newValue + '&accountcode='+$scope.objCBReceipt.cshBankDetail[$scope.$index].acctName).success(function(datas) {
                  if(datas.success==true){
                 //  logger.logError("The selected voyage("+newValue+") is closed("+datas.date+") in the wpr.");
    			 //  $scope.objCBReceipt.cshBankDetail[$scope.$index].voyageCode='';
                	  $scope.objCBReceipt.lockedvoyages=true;
                  }
                  
                  // $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sectorCode=datas.sectorCode;
                   }).error(function(datas) {
               });
          }
          else{
              $http.get('app/commonUtility/getPortList').success(function(datas) {
                  $scope.portList = datas;
                  }).error(function(datas) {
              });  
          }
      })
      //Voyage based PORT display //
    
   
     /* $scope.companyListHdrDtlAR = [ {
        id : 'C0001',
        text : 'MARSALINER-FDR'
    } ];*/
      
   //    $scope.objCBReceipt.companyCode = 'C0001'; 
    
    
    $scope.$watch('objCBReceipt.cshBankDetail[trIndex].voyageCode', function(newValue, oldValue) {
        debugger;
        // Preserve the SAVED sector/vessel when a draft/voucher is re-opened for edit.
        // During the edit/draft load cbrRowLoading is true, so we skip the getVesselService
        // auto-fill that would otherwise overwrite the saved values with the voyage default.
        // A genuine user voyage change after load (cbrRowLoading false) still auto-fills.
        if ($scope.cbrRowLoading) return;
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/getVesselService?voyageCode=' + newValue).success(function(datas) {
                $scope.objCBReceipt.cshBankDetail[$scope.$index].vesselCode = datas.vesselCode;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].sectorCode = datas.sectorCode;
            }).error(function(datas) {
            });

        }
    });

    /* Account On Change............... */
    $scope.income = false;
    $scope.$watch('objCBReceipt.cshBankDetail[trIndex].acctName', function(newValue, oldValue) {
        debugger;
        if (newValue != '' && newValue != undefined) {
            // $scope.freightView = false;
            $scope.objCBReceipt.cshBankDetail[$scope.$index].isTCDisable = false;
            $scope.objCBReceipt.cshBankDetail[$scope.$index].isBCDisable = false;
            $scope.objCBReceipt.cshBankDetail[$scope.$index].tcamount = 0;
            $scope.objCBReceipt.cshBankDetail[$scope.$index].bcamount = 0;
            
            if (!$scope.voucherNo1) {
                $scope.objCBReceipt.cshBankDetail[$scope.$index].subAccountCode = '';
            }
            if (newValue == '10080001') {
                $scope.income = false;
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].accounttype=response.accountType;
                  // if (response.accountType == 'P' && (newValue.substring(0,
                    // 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }else{
               
                
                    
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].isTCDisable = true;
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].isBCDisable = true;
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].isSubAccountCodeMAN = true;
                
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isTradeDebtors = true;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isSubAccountCode = true;
                $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR1').success(function(datas) {
                    debugger;
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].subAccountCodeList = datas;
                }).error(function(datas) {
                });
                    }
                });
            }
            else if (newValue == '10090004') {
                $scope.income = false;
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].accounttype=response.accountType;
                  // if (response.accountType == 'P' && (newValue.substring(0,
                    // 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }else{
                if ($scope.objCBReceipt.cshBankDetail[$scope.$index].companyCode == 'C0001') {
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].isTCDisable = false;
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].isBCDisable = false;
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].isSubAccountCodeMAN = true;
                }
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isTradeDebtors = true;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isSubAccountCode = true;
                $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR').success(function(datas) {
                    debugger;
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].subAccountCodeList = datas;
                }).error(function(datas) {
                });
                    }
                });
            } else if (newValue == '20020002'  || newValue == '20040001') {
                // $scope.freightView = true;
                $scope.income = false;
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].accounttype=response.accountType;
                  // if (response.accountType == 'P' && (newValue.substring(0,
                    // 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }else{
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isTradeDebtors = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isSubAccountCode = true;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isSubAccountCodeMAN = true;
                $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR').success(function(datas) {
                    debugger;
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].subAccountCodeList = datas;
                }).error(function(datas) {
                });
                    }
                });
            }
            else if (newValue == '20050015') {
				$http.get("app/purchaseinvoice/getaccounttype?accountType=" + newValue).success(function(response) {
					$scope.objCBReceipt.cshBankDetail[$scope.$index].accounttype = response.accountType;

					$scope.objCBReceipt.cshBankDetail[$scope.$index].isSubAccountCode = true;
					$scope.objCBReceipt.cshBankDetail[$scope.$index].isSubAccountCodeMAN = true;

					$http.get('app/commonUtility/getonlypayerForJV').success(function(datas) {
						$scope.objCBReceipt.cshBankDetail[$scope.$index].subAccountCodeList = datas;
					}).error(function(datas) {
					});

				});


			}
            
            
            else if(newValue =='20020006'){ 
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].accounttype=response.accountType;
                    // if (response.accountType == 'P' && (newValue.substring(0,
                    // 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode = false;
                        
                    }else{
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].isTradeDebtors = false;
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].isSubAccountCode = true;
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].isSubAccountCodeMAN = true;
                $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR1').success(function(datas) {
                   
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].subAccountCodeList = datas;
                    
                });
            }
                    
                });
            }else if (newValue == '20010001' || newValue == '10090017' || newValue == '10040004') {
                $scope.income = false;
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].accounttype=response.accountType;
                  // if (response.accountType == 'P' && (newValue.substring(0,
                    // 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }else{
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isTradeDebtors = true;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isSubAccountCode = true;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isSubAccountCodeMAN = true;
                $http.get('app/commonUtility/getonlySupplier').success(function(datas) {
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].subAccountCodeList = datas;
                }).error(function(datas) {
                });
                    }
                });
            } 
            
            else if (newValue == '10070002' || newValue == '10120001' || newValue == '10070004'  || newValue == '10040007' ) {
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].accounttype=response.accountType;
                  // if (response.accountType == 'P' && (newValue.substring(0,
                    // 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }else{
                
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isTradeDebtors = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isSubAccountCode = true;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isSubAccountCodeMAN = true;
                $http.get('app/commonUtility/getonlySupplier').success(function(datas) {
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].subAccountCodeList = datas;
                }).error(function(datas) {
                });
                    }
                });

            }  else if( $scope.objCBReceipt.cshBankDetail[$scope.$index].companyCode != 'C0029' &&  newValue == '10040008'){
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].accounttype=response.accountType;
                  // if (response.accountType == 'P' && (newValue.substring(0,
                    // 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }else{
        
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].isTradeDebtors = false;
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].isSubAccountCode = true;
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].isSubAccountCodeMAN = true;
                    $http.get('app/commonUtility/getonlySupplier').success(function(datas) {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                    });
                    }
                });
            }
            else if (newValue == '10070001') {
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].accounttype=response.accountType;
                  // if (response.accountType == 'P' && (newValue.substring(0,
                    // 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }else{
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].isSubAccountCode = true;
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].isSubAccountCodeMAN = true;
                if ($scope.objCBReceipt.cshBankDetail[$scope.$index].companyCode == 'C0003')
                    $scope.currencyList = [ {
                        id : 'SGD',
                        text : 'SGD'
                    } ];
                $scope.income = false;
                
                $http.get("app/commonUtility/getStaffListForAdvances?companyCode="+$scope.objCBReceipt.cshBankDetail[$scope.$index].companyCode).success(function(datas) {
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].subAccountCodeList = datas;
                }).error(function(datas) {
                });
                    }
                });
            } else if (newValue == '20010004') {
                $scope.income = false;
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].accounttype=response.accountType;
                  // (response.accountType == 'P' && (newValue.substring(0,
                    // 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }else{
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isSubAccountCode = true;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isSubAccountCodeMAN = true;
                $http.get('app/commonUtility/getJvPartnerAccount').success(function(datas) {
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].subAccountCodeList = datas;
                }).error(function(datas) {
                });
                    }
                });
            } else if (newValue == '20010002') {
                $scope.income = false;
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].accounttype=response.accountType;
                  // if (response.accountType == 'P' && (newValue.substring(0,
                    // 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }else{
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isSubAccountCode = true;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isSubAccountCodeMAN = true;
                $http.get('app/commonUtility/getAgentList').success(function(datas) {
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].subAccountCodeList = datas;
                }).error(function(datas) {
                });
                    }
                });
            }
            
            else if(newValue == '20010002'){
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].accounttype=response.accountType;
                  // if (response.accountType == 'P' && (newValue.substring(0,
                    // 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }else{

                $scope.objCBReceipt.cshBankDetail[$scope.$index].isSubAccountCode = true;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isSubAccountCodeMAN = true;
                $http.get('app/commonUtility/getAgentList').success(function(datas) {
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                });   
                    }
                });
            } else if (newValue == '40070011') {
                $scope.income = true;
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].accounttype=response.accountType;
                  // if (response.accountType == 'P' && (newValue.substring(0,
                    // 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }else{
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isTradeDebtors = true;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isSubAccountCode = true;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isSubAccountCodeMAN = true;
                $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR').success(function(datas) {
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].subAccountCodeList = datas;
                }).error(function(datas) {
                });
                    }
                });
            }
            else if(newValue == '10050001' ||newValue == '10050002' || newValue == '50020002' || newValue == '50020001'){
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].accounttype=response.accountType;
                  // if (response.accountType == 'P' && (newValue.substring(0,
                    // 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }else{
                
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isSubAccountCode = true;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isSubAccountCodeMAN = true;

               $http.get('app/commonUtility/getVessel').success(function(datas) {
                  
                   $scope.objCBReceipt.cshBankDetail[$scope.$index].subAccountCodeList = datas;
                   }).error(function(datas) {
               });   
                    }
                });
           }else {
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isTradeDebtors = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].subAccountCodeList = [];
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isSubAccountCode = false;
            }

            $http.get('app/commonUtility/getAttributesList?accountCode=' + newValue).success(function(datas) {
                debugger;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].attributeList = datas;
                if (newValue == oldValue) {
                    $scope.isOnChange = false;
                } else {
                    $scope.isOnChange = true;
                }
                if (!$scope.edit || $scope.isOnChange) {
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].voyageCode = '';
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].jvType = '';

                    $scope.objCBReceipt.cshBankDetail[$scope.$index].vesselCode = '';
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].sectorCode = '';
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].employeeCode = '';
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].portCode = '';
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].portSequence = '';
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].departmentCode = '';
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].agentCode = '';
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].countryCode = '';
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].customerCode = '';
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].supplierCode = '';
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].designationCode = '';
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].costCenter = '';
                    /* $scope.objCBReceipt.cshBankDetail[$scope.$index].companyCode=''; */
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].quantityGO = '';
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].quantityFO = '';
                }

                $scope.objCBReceipt.cshBankDetail[$scope.$index].isVoyage = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isJvType = false;

                $scope.objCBReceipt.cshBankDetail[$scope.$index].isVessel = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isService = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isEmployee = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isPort = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isDepartment = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isAgent = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isLocation = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isCustomer = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isSupplier = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isDesignation = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isCostCenter = false;
                /* $scope.objCBReceipt.cshBankDetail[$scope.$index].isCompany=false; */
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isQuantityGO = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isQuantityFO = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isPortSequence = false;

                // code added for mandatory
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isVoyageMan = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isVoyageMan = false;

                $scope.objCBReceipt.cshBankDetail[$scope.$index].isVesselMan = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isServiceMan = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isEmployeeMan = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isPortMan = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isDepartmentMan = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isAgentMan = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isLocationMan = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isCustomerMan = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isSupplierMan = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isDesignationMan = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isCostCenterMan = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isQuantityGOMan = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isQuantityFOMan = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isPortSequenceMan = false;

                angular.forEach($scope.objCBReceipt.cshBankDetail[$scope.$index].attributeList, function(row, rowindex) {
                    debugger;
                    if (row.attributeName == "Voyage") {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].isVoyage = true;
                        if (row.isMandatory == 'Y' && $scope.objCBReceipt.cshBankDetail[$scope.$index].companyCode != 'C0002') {
                            if ($scope.isOwner)
                                $scope.objCBReceipt.cshBankDetail[$scope.$index].isVoyageMan = false;
                            else
                                $scope.objCBReceipt.cshBankDetail[$scope.$index].isVoyageMan = true;
                        }
                    } else if (row.attributeName == "Vessel") {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].isVessel = true;
                        if (row.isMandatory == 'Y' && $scope.objCBReceipt.cshBankDetail[$scope.$index].companyCode != 'C0002') {
                            if ($scope.isOwner)
                                $scope.objCBReceipt.cshBankDetail[$scope.$index].isVesselMan = false;
                            else
                                $scope.objCBReceipt.cshBankDetail[$scope.$index].isVesselMan = true;
                        }
                    }  else if (row.attributeName == "JV Type") {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].isJvType = true;
                        if (row.isMandatory == 'Y' && $scope.objCBReceipt.cshBankDetail[$scope.$index].companyCode != 'C0002') {
                            if ($scope.isOwner)
                                $scope.objCBReceipt.cshBankDetail[$scope.$index].isJvTypeMan = false;
                            else
                                $scope.objCBReceipt.cshBankDetail[$scope.$index].isJvTypeMan = true;
                        }
                    }else if (row.attributeName == "Service") {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].isService = true;
                        if (row.isMandatory == 'Y' && $scope.objCBReceipt.cshBankDetail[$scope.$index].companyCode != 'C0002') {
                            if ($scope.isOwner)
                                $scope.objCBReceipt.cshBankDetail[$scope.$index].isServiceMan = false;
                            else
                                $scope.objCBReceipt.cshBankDetail[$scope.$index].isServiceMan = true;
                        }
                    } else if (row.attributeName == "Employee") {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].isEmployee = true;
                        if (row.isMandatory == 'Y' && $scope.objCBReceipt.cshBankDetail[$scope.$index].companyCode == 'C0001') {
                            if ($scope.isOwner)
                                $scope.objCBReceipt.cshBankDetail[$scope.$index].isEmployeeMan = false;
                            else
                                $scope.objCBReceipt.cshBankDetail[$scope.$index].isEmployeeMan = true;
                        }
                    } else if (row.attributeName == "Port") {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].isPort = true;
                        if (row.isMandatory == 'Y' && $scope.objCBReceipt.cshBankDetail[$scope.$index].companyCode == 'C0001') {
                            if ($scope.isOwner)
                                $scope.objCBReceipt.cshBankDetail[$scope.$index].isPortMan = false;
                            else
                                $scope.objCBReceipt.cshBankDetail[$scope.$index].isPortMan = true;
                        }
                    } else if (row.attributeName == "Department") {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].isDepartment = true;
                        if (row.isMandatory == 'Y' && $scope.objCBReceipt.cshBankDetail[$scope.$index].companyCode == 'C0001') {
                            if ($scope.isOwner)
                                $scope.objCBReceipt.cshBankDetail[$scope.$index].isDepartmentMan = false;
                            else
                                $scope.objCBReceipt.cshBankDetail[$scope.$index].isDepartmentMan = true;
                        }
                    } else if (row.attributeName == "Agent") {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].isAgent = true;
                        if (row.isMandatory == 'Y' && $scope.objCBReceipt.cshBankDetail[$scope.$index].companyCode == 'C0001') {
                            if ($scope.isOwner)
                                $scope.objCBReceipt.cshBankDetail[$scope.$index].isAgentMan = false;
                            else
                                $scope.objCBReceipt.cshBankDetail[$scope.$index].isAgentMan = true;
                        }
                    } else if (row.attributeName == "Location") {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].isLocation = true;
                        if (row.isMandatory == 'Y' && $scope.objCBReceipt.cshBankDetail[$scope.$index].companyCode == 'C0001') {
                            if ($scope.isOwner)
                                $scope.objCBReceipt.cshBankDetail[$scope.$index].isLocationMan = false;
                            else
                                $scope.objCBReceipt.cshBankDetail[$scope.$index].isLocationMan = true;
                        }
                    } else if (row.attributeName == "Customer") {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].isCustomer = true;
                        if (row.isMandatory == 'Y' && $scope.objCBReceipt.cshBankDetail[$scope.$index].companyCode == 'C0001') {
                            if ($scope.isOwner)
                                $scope.objCBReceipt.cshBankDetail[$scope.$index].isCustomerMan = false;
                            else
                                $scope.objCBReceipt.cshBankDetail[$scope.$index].isCustomerMan = true;
                        }
                    } else if (row.attributeName == "Supplier") {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].isSupplier = true;
                        if (row.isMandatory == 'Y' && $scope.objCBReceipt.cshBankDetail[$scope.$index].companyCode == 'C0001') {
                            if ($scope.isOwner)
                                $scope.objCBReceipt.cshBankDetail[$scope.$index].isSupplierMan = false;
                            else
                                $scope.objCBReceipt.cshBankDetail[$scope.$index].isSupplierMan = true;
                        }
                    } else if (row.attributeName == "Designation") {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].isDesignation = true;
                        if (row.isMandatory == 'Y' && $scope.objCBReceipt.cshBankDetail[$scope.$index].companyCode == 'C0001') {
                            if ($scope.isOwner)
                                $scope.objCBReceipt.cshBankDetail[$scope.$index].isDesignationMan = false;
                            else
                                $scope.objCBReceipt.cshBankDetail[$scope.$index].isDesignationMan = true;
                        }
                    } else if (row.attributeName == "Cost Center") {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].isCostCenter = true;
                        if (row.isMandatory == 'Y' && $scope.objCBReceipt.cshBankDetail[$scope.$index].companyCode == 'C0001') {
                            if ($scope.isOwner)
                                $scope.objCBReceipt.cshBankDetail[$scope.$index].isCostCenterMan = false;
                            else
                                $scope.objCBReceipt.cshBankDetail[$scope.$index].isCostCenterMan = true;
                        }
                    } else if (row.attributeName == "Company") {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].isCompany = true;
                        if (row.isMandatory == 'Y' && $scope.objCBReceipt.cshBankDetail[$scope.$index].companyCode == 'C0001') {
                            if ($scope.isOwner)
                                $scope.objCBReceipt.cshBankDetail[$scope.$index].isCompanyMan = false;
                            else
                                $scope.objCBReceipt.cshBankDetail[$scope.$index].isCompanyMan = true;
                        }
                    } else if (row.attributeName == "Quantity (MT) GO") {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].isQuantityGO = true;
                        if (row.isMandatory == 'Y' && $scope.objCBReceipt.cshBankDetail[$scope.$index].companyCode == 'C0001') {
                            if ($scope.isOwner)
                                $scope.objCBReceipt.cshBankDetail[$scope.$index].isQuantityGOMan = false;
                            else
                                $scope.objCBReceipt.cshBankDetail[$scope.$index].isQuantityGOMan = true;
                        }
                    } else if (row.attributeName == "Quantity (MT) FO") {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].isQuantityFO = true;
                        if (row.isMandatory == 'Y' && $scope.objCBReceipt.cshBankDetail[$scope.$index].companyCode == 'C0001') {
                            if ($scope.isOwner)
                                $scope.objCBReceipt.cshBankDetail[$scope.$index].isQuantityFOMan = false;
                            else
                                $scope.objCBReceipt.cshBankDetail[$scope.$index].isQuantityFOMan = true;
                        }
                    } else if (row.attributeName == "Port with Sequence") {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].isPortSequence = true;
                        if (row.isMandatory == 'Y' && $scope.objCBReceipt.cshBankDetail[$scope.$index].companyCode == 'C0001') {
                            if ($scope.isOwner)
                                $scope.objCBReceipt.cshBankDetail[$scope.$index].isPortSequenceMan = false;
                            else
                                $scope.objCBReceipt.cshBankDetail[$scope.$index].isPortSequenceMan = true;
                        }
                    }
                });

            }).error(function(datas) {
            });
            $scope.objCBReceipt.cshBankDetail[$scope.$index].subgroupcode = newValue.substring(0, 4);

            angular.forEach($scope.accountList, function(value, indexs) {
                if (newValue == value.accountHeadCode) {
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].currency = value.currency;
                    // get exchange rate for currency
                    $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode=' + $scope.objCBReceipt.cshBankDetail[$scope.$index].currency).success(function(data) {
                        /* $http.get('app/commonUtility/getDefaultExchangeRate?currencyCode='+$scope.objCBReceipt.cshBankDetail[$scope.$index].currency).success(function(data) { */
                        // $scope.objCBReceipt.cshBankDetail[$scope.$index].exgRate=data;
                        if (data.success) {
                            $scope.objCBReceipt.cshBankDetail[$scope.$index].fromCurrency = data.fromCurrency;
                            $scope.objCBReceipt.cshBankDetail[$scope.$index].toCurrency = data.toCurrency;
                          
                    
                            
                            if($scope.objCBReceipt.cbReceiptDatear==''){
                                $http.get('app/commonUtility/getDatebasedExchangeRate?currencyCode='+$scope.objCBReceipt.cshBankDetail[$scope.$index].currency+'&invoicedate='+$scope.objCBReceipt.cbReceiptDate).success(function(data) {

                                	$scope.objCBReceipt.cshBankDetail[$scope.$index].exgRate = $scope.resolveExgRate($scope.objCBReceipt.cshBankDetail[$scope.$index].currency, data);
                           }).error(function(data) {
                           });
                                }else{
                                    $http.get('app/commonUtility/getDatebasedExchangeRate?currencyCode='+$scope.objCBReceipt.cshBankDetail[$scope.$index].currency+'&invoicedate='+$scope.objCBReceipt.cbReceiptDatear).success(function(data) {

                                    	$scope.objCBReceipt.cshBankDetail[$scope.$index].exgRate = $scope.resolveExgRate($scope.objCBReceipt.cshBankDetail[$scope.$index].currency, data);
                                   }).error(function(data) {
                                   });
                                }

                        } else {
                            $scope.objCBReceipt.cshBankDetail[$scope.$index].fromCurrency = '';
                            $scope.objCBReceipt.cshBankDetail[$scope.$index].toCurrency = '';
                            $scope.objCBReceipt.cshBankDetail[$scope.$index].exgRate = '';
                        }
                    }).error(function(data) {
                    });

                }
            });
            /*
             * }else{ debugger; if(
             * $scope.objCBReceipt.cshBankDetail[$scope.$index].acctName !='')
             * logger.logError("Please select Company First");
             * 
             * $scope.objCBReceipt.cshBankDetail[$scope.$index].acctName=''; }
             */
        } else {
            $scope.objCBReceipt.cshBankDetail[$scope.$index].currency = '';
            $scope.objCBReceipt.cshBankDetail[$scope.$index].exgRate = 1.0;
        }
    });

    $scope.$watch('objCBReceipt.cshBankDetail[trIndex].currency', function(newValue, oldValue) {
        debugger;
        if (newValue != '' && newValue != undefined) {
            // get exchange rate for currency
            $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode=' + newValue).success(function(data) {
                /* $http.get('app/commonUtility/getDefaultExchangeRate?currencyCode='+newValue).success(function(data) { */
                debugger;
                // $scope.objCBReceipt.cshBankDetail[$scope.$index].exgRate=data;
                if (data.success) {
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].fromCurrency = data.fromCurrency;
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].toCurrency = data.toCurrency;
                    // AED is pegged -- always 3.6725, regardless of what was set before.
                    if (String(newValue).toUpperCase().indexOf('AED') >= 0) {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].exgRate = 3.6725;
                        return;
                    }
                    // Preserve an already-set rate (e.g. from invoice allocation, which sets
                    // currency and tcamount/bcamount together) -- do NOT back-calculate
                    // exgRate from TC/BC here, that overwrites the invoice's real rate with
                    // a rounded TC/BC ratio (see the same fix applied to the header/detail
                    // amount calculations above).
                    var alreadyHasExgRate = $scope.objCBReceipt.cshBankDetail[$scope.$index].exgRate != undefined &&
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].exgRate != 0 &&
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].exgRate != '';
                    if (alreadyHasExgRate) {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].fromCurrency = data.fromCurrency;
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].toCurrency = data.toCurrency;
                    } else if (($scope.objCBReceipt.cshBankDetail[$scope.$index].tcamount != 0 || $scope.objCBReceipt.cshBankDetail[$scope.$index].tcamount != '') && ($scope.objCBReceipt.cshBankDetail[$scope.$index].bcamount != 0 || $scope.objCBReceipt.cshBankDetail[$scope.$index].bcamount != '') && ($scope.objCBReceipt.cshBankDetail[$scope.$index].acctName!='70000002' && $scope.objCBReceipt.cshBankDetail[$scope.$index].acctName!='80000001')) {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].fromCurrency = data.fromCurrency;
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].toCurrency = data.toCurrency;
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].exgRate = ($scope.objCBReceipt.cshBankDetail[$scope.$index].tcamount / $scope.objCBReceipt.cshBankDetail[$scope.$index].bcamount).toFixed(3);
                    } else {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].fromCurrency = data.fromCurrency;
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].toCurrency = data.toCurrency;
                        if($scope.objCBReceipt.cbReceiptDatear=='' || $scope.objCBReceipt.cbReceiptDatear==undefined){
                            $http.get('app/commonUtility/getDatebasedExchangeRate?currencyCode='+$scope.objCBReceipt.cshBankDetail[$scope.$index].currency+'&invoicedate='+$scope.objCBReceipt.cbReceiptDate).success(function(data) {
                           
                            	$scope.objCBReceipt.cshBankDetail[$scope.$index].exgRate = data;
                       }).error(function(data) {
                       });
                            }else{
                                $http.get('app/commonUtility/getDatebasedExchangeRate?currencyCode='+$scope.objCBReceipt.cshBankDetail[$scope.$index].currency+'&invoicedate='+$scope.objCBReceipt.cbReceiptDatear).success(function(data) {
                                    
                                	$scope.objCBReceipt.cshBankDetail[$scope.$index].exgRate = data;
                               }).error(function(data) {
                               });
                            } 
                    }
                } else {
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].exgRate = '';
                }
            }).error(function(data) {
            });

        }
    });

    $scope.$watch('objCBReceipt.cshBankDetail[trIndex].vesselCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.objCBReceipt.cshBankDetail[$scope.$index].voyageList = [];
            angular.forEach($scope.voyageList, function(row, index) {
                if (row.vesselCode == newValue)
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].voyageList.push(row);
            });
        } else {
            $scope.objCBReceipt.cshBankDetail[$scope.$index].voyageList = $scope.voyageList;
        }
    });

    $scope.$watch('objCBReceipt.cshBankDetail[trIndex].subAccountCode', function(newValue, oldValue) {
        debugger;
        if (newValue != '' && newValue != undefined) {
            if ($scope.objCBReceipt.receivedFrom == '') {
                debugger;
                if ($scope.$index == 0) {
                    var foundItemDest = $filter('filter')($scope.objCBReceipt.cshBankDetail[$scope.$index].subAccountCodeList, {
                        id : newValue
                    })[0];
                    var sReceivedfrom = foundItemDest.text.split('-')[1];
                    $scope.objCBReceipt.receivedFrom = sReceivedfrom.trim();
                }
            }

            if ($scope.objCBReceipt.cshBankDetail[$scope.$index].acctName == '20010001' || $scope.objCBReceipt.cshBankDetail[$scope.$index].acctName == '10120001' || $scope.objCBReceipt.cshBankDetail[$scope.$index].acctName == '20010002' || $scope.objCBReceipt.cshBankDetail[$scope.$index].acctName == '10040004'
            ||$scope.objCBReceipt.cshBankDetail[$scope.$index].acctName == '20050015' || $scope.objCBReceipt.cshBankDetail[$scope.$index].acctName == '10070002' || $scope.objCBReceipt.cshBankDetail[$scope.$index].acctName == '10090017'|| $scope.objCBReceipt.cshBankDetail[$scope.$index].acctName == '10070004' || $scope.objCBReceipt.cshBankDetail[$scope.$index].acctName == '10040007') {
                $http.get('app/commonUtility/getSupplierCurrency?supplierCode=' + newValue).success(function(data) {
                    if (data.success) {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].currency = data.currencyCode;
                        if (data.isAgent == 'Y' && $scope.objCBReceipt.cshBankDetail[$scope.$index].companyCode == 'C0001')
                            $scope.objCBReceipt.cshBankDetail[$scope.$index].isCurrencyBlocked = false;
                        else
                            $scope.objCBReceipt.cshBankDetail[$scope.$index].isCurrencyBlocked = false;
                    } else {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].isCurrencyBlocked = false;
                    }
                }).error(function(data) {
                });
            } else {
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isCurrencyBlocked = false;
            }

        }
    });
});

app.factory('CBRECEIPT', function($http, $q, logger) {
    var CBRECEIPT = new Object();
    CBRECEIPT.getBankList = function(i) {
        var bankData = $q.defer();
        var bankList;
        $http.post('app/cashbankreceipt/getBankDrpDwn').success(function(datas) {
            bankList = datas.objCashBankReceiptListBean;
            if (datas.message == "success") {
                bankData.resolve(bankList);
            } else {
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return bankData.promise
    }
    CBRECEIPT.getCashList = function(i) {
        var cashData = $q.defer();
        var cashList;
        $http.post('app/cashbankreceipt/getCashDrpDwn').success(function(datas) {

            cashList = datas.objCashBankReceiptListBean;
            if (datas.message == "success") {
                cashData.resolve(cashList);
            } else {
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return cashData.promise
    }
    CBRECEIPT.getTypeList = function(i) {
        var typeData = $q.defer();
        var typeList = [ {
            "id" : "B",
            "text" : "Bank"
        }, {
            "id" : "C",
            "text" : "Cash"
        } ];
        typeData.resolve(typeList);
        return typeData.promise
    }

    return CBRECEIPT;
});
app.controller('agentReceiptProformaInvoiceAllocationCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, CBRECEIPT, $state, sharedProperties, $stateParams, validationService, toaster) {


    $scope.exchangeLoss = 0.0;
    $scope.invoiceAllocation = {
        companyCode : '',
        receiptCode : '',
        customerCode : '',
        balanceAmount : '',
        invcompanyCode : '',
        accountCode : ''

    }

    var receiptcode;
    $scope.getDropdownValues = function() {
        debugger;
        $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR').success(function(datas) {
            $scope.customerList = datas;
        }).error(function(datas) {
        });

        $http.get('app/usermaster/getCompanyList?formCode=' + 'F0373').success(function(datas) {
            debugger;
            $scope.companyList = datas;
            
           /*
             * var index = $scope.companyList.findIndex(function(o){ return o.id
             * === 'C0029'; }) if (index !== -1)
             * $scope.companyList.splice(index, 1);
             */
            
            var foundItemDest = $filter('filter')($scope.companyList, {
                baseCompany : 1
            })[0];
            $scope.invoiceAllocation.companyCode = foundItemDest.id;

        }).error(function(datas) {
        });

        /*
         * $http.post('app/cashbankreceipt/getIAReceiptList?customerCode='+$scope.invoiceAllocation.customerCode).success(function(datas) {
         * $scope.receiptList = datas.lReceiptList; }).error(function(datas) {
         * });
         */
    }

    $scope.getDropdownValues();

    $scope.$watch('invoiceAllocation.companyCode', function(newValue, oldValue) {
        $scope.invoiceAllocation.balanceAmount = 0.0;
        $scope.balanceAmountTC = 0.0;
        $scope.invoiceAllocation.receiptCode = '';

        if (newValue != '' && newValue != undefined) {
            $scope.invoiceAllocation.customerCode = '';
            $scope.invoiceAllocation.invcompanyCode = newValue;
        }
    });

    $scope.$watch('invoiceAllocation.customerCode', function(newValue, oldValue) {
        $scope.invoiceAllocation.balanceAmount = 0.0;
        $scope.balanceAmountTC = 0.0;
        $scope.invoiceAllocation.receiptCode = '';
        if (newValue != '' && newValue != undefined) {
            if ($scope.invoiceAllocation.companyCode != '' && $scope.invoiceAllocation.companyCode != undefined && $scope.invoiceAllocation.invcompanyCode != '') {
                $http.get('app/cashbankreceipt/getPIAReceiptListWithMultiCompany?customerCode=' + newValue + '&companyCode=' + $scope.invoiceAllocation.companyCode + '&invcompanyCode=' + $scope.invoiceAllocation.invcompanyCode).success(function(datas) {
                    debugger;
                    $scope.receiptList = datas.lReceiptList;
                    $scope.pendingInvoices = datas.lPendingInvoice;
                    $scope.rowCollection = datas.lPendingInvoice;
                }).error(function(datas) {
                });
            } else {
                $scope.invoiceAllocation.customerCode = ''
                logger.logError("Please select Company first!..");
            }
        }
    });

    $scope.$watch('invoiceAllocation.invcompanyCode', function(newValue, oldValue) {
        $scope.invoiceAllocation.balanceAmount = 0.0;
        $scope.balanceAmountTC = 0.0;
        $scope.invoiceAllocation.receiptCode = '';
        if (newValue != '' && newValue != undefined) {
            if ($scope.invoiceAllocation.companyCode != '' && $scope.invoiceAllocation.companyCode != undefined) {
                $http.get('app/cashbankreceipt/getPIAReceiptListWithMultiCompany?customerCode=' + $scope.invoiceAllocation.customerCode + '&companyCode=' + $scope.invoiceAllocation.companyCode + '&invcompanyCode=' + $scope.invoiceAllocation.invcompanyCode).success(function(datas) {
                    debugger;
                    $scope.receiptList = datas.lReceiptList;
                    $scope.pendingInvoices = datas.lPendingInvoice;
                    $scope.rowCollection = datas.lPendingInvoice;
                }).error(function(datas) {
                });
            } else {
                $scope.invoiceAllocation.customerCode = ''
                logger.logError("Please select Company and customer first!..");
            }
        }
    });

    $scope.$watch('exchangeLoss', function(newValue, oldValue) {
        $scope.calculateTotalAmountForIA();
    });

    $scope.$watch('invoiceAllocation.receiptCode', function(newValue, oldValue) {
        debugger;
        if (newValue != '' && newValue != undefined) {
            $http.get('app/cashbankreceipt/getAdvanceAmountProforma?receiptCode=' + newValue + '&customerCode=' + $scope.invoiceAllocation.customerCode + '&companyCode=' + $scope.invoiceAllocation.companyCode).success(function(datas) {
                console.log("&&&&&&&&&&&&&&")
                console.log(datas)
                $scope.invoiceAllocation.balanceAmount = datas.balanceAmount;
                $scope.balanceAmountTC = datas.balanceAmountTC;
                $scope.currencyCode = datas.currencyCode;
                $scope.accountCode = datas.accountCode;
                receiptcode=$scope.invoiceAllocation.receiptCode;
            }).error(function(datas) {
            });
        }
    });

    $scope.calculateBCAmountForIA = function(rowData) {
        debugger;
        rowData.paidBCAmount = (parseFloat(rowData.paidTCAmount) / parseFloat(rowData.exchangeRate)).toFixed(2);
        $scope.calculateTotalAmountForIA();
    }

    $scope.calculateTCAmountForIA = function(rowData) {
        debugger;
        rowData.paidTCAmount = (parseFloat(rowData.paidBCAmount) * parseFloat(rowData.exchangeRate)).toFixed(2);
        $scope.calculateTotalAmountForIA();
    }

    $scope.cancel = function() {
        $state.go("app.finance.transaction.agencyreceipt");
    }

    $scope.calculateTotalAmountForIA = function() {
        debugger;

        $scope.totalBCAmount = 0.0;
        $scope.totalTCAmount = 0.0;
        angular.forEach($scope.displayedCollection, function(row, index) {
            var check = row.select;
            if (check == true) {
                console.log(row);
                $scope.totalBCAmount = parseFloat($scope.totalBCAmount) + parseFloat(row.paidBCAmount);
                $scope.totalTCAmount = parseFloat($scope.totalTCAmount) + parseFloat(row.paidTCAmount);
                $scope.totalTCAmount = $scope.totalTCAmount.toFixed(2)
            } else {

            }
        });

        $scope.totalBCAmount += parseFloat($scope.exchangeLoss);
        console.log("changed bc amount")
        console.log($scope.totalBCAmount)
        $scope.totalBCAmount = $scope.totalBCAmount.toFixed(2)
    }
    $scope.allocateProformaInvoice = function(tableList) {
        // commited by RAVEENA
        debugger;
        $('#allocateInvoice').attr('disabled', true);
        $scope.totalAmount = 0.0;
        var isFlag = true;
        $scope.tablerow = [];
        angular.forEach(tableList, function(row, index) {
            if (isFlag) {
                var check = row.select;
                if (check == true) {
                    if (row.paidBCAmount == 0 || row.paidBCAmount == null) {
                        isFlag = false;
                        logger.logError("Amount should be greater than 0 for selected row ");
                    } else if ($scope.totalBCAmount > $scope.invoiceAllocation.balanceAmount) {
                        isFlag = false;
                        logger.logError("Allocation amount exceeding balance amount..");
                    } else {
                        isFlag = true;
                        $scope.tablerow.push(row);
                    }
                }
            }

        });

        if ($scope.tablerow.length > 0 && isFlag) {
            $('#allocateInvoice').attr('disabled', true);
            $scope.invoiceAllocation = {
                lPendingInvoice : $scope.tablerow,
                sReceiptCode : $scope.invoiceAllocation.receiptCode,
                companyCode : $scope.invoiceAllocation.companyCode,
                customerCode : $scope.invoiceAllocation.customerCode,
                balanceAmount : $scope.invoiceAllocation.balanceAmount,
                invcompanyCode : $scope.invoiceAllocation.invcompanyCode,
                allocationAmount : $scope.totalBCAmount,
                allocationTCAmt : $scope.totalTCAmount,
                exchangeLoss : $scope.exchangeLoss,
                accountCode : $scope.accountCode
            }
            if($scope.invoiceAllocation.receiptCode==undefined){
            	$scope.invoiceAllocation.receiptCode=receiptcode
            }
            $http.post('app/cashbankreceipt/allocateProformaInvoice', $scope.invoiceAllocation).success(function(datas) {
                if (datas == true) {
                    logger.logSuccess("Invoice allocated successfully");
                    $state.go("app.finance.transaction.agencyreceipt");
                } else {
                    $('#allocateInvoice').attr('disabled', false);
                    logger.logError("Unable to allocate.Please try again ");
                }
            }).error(function(datas) {
            });
        } else {
            $('#allocateInvoice').attr('disabled', false);
            if (isFlag) {
                logger.logError("Please select atleast 1 invoice to allocate!..");
            } else {

            }

        }

    }
   
});
app.controller('agentReceiptInvoiceAllocationCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, CBRECEIPT, $state, sharedProperties, $stateParams, validationService, toaster) 
		{

    $scope.exchangeLoss = 0.0;
    $scope.invoiceAllocation = {
        companyCode : '',
        receiptCode : '',
        customerCode : '',
        balanceAmount : '',
        invcompanyCode : '',
        voucherDate : '',
        allocateDate : ''

    }
    var receiptcode;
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
    $scope.invoiceAllocation.allocateDate = today;
    
    $scope.$watch('invoiceAllocation.allocateDate', function(value, oldValue) {
        if (value != '' && value != undefined) {
            var res = value.split("/");
             if($scope.invoiceAllocation.companyCode!=null && $scope.invoiceAllocation.companyCode!='' && $scope.invoiceAllocation.companyCode!=undefined){
                    $http.get('app/cashbankreceipt/getloggedcompany1?closingDate='+$scope.invoiceAllocation.allocateDate+"&company="+$scope.invoiceAllocation.companyCode).success(function(datas) {
                        if(datas){
                            var res =$scope.invoiceAllocation.allocateDate.split("/");
                            logger.logError("Account closed for year"+'\n'+ res[2]);
                            $scope.invoiceAllocation.allocateDate = today;
                        }else{
                            var today = new Date();
                            var fiveDaysAgo = new Date(today);
                            fiveDaysAgo.setDate(today.getDate() - 4);
              
                            
                            var formatDate = function(date) {
                                var day = ('0' + date.getDate()).slice(-2);
                                var month = ('0' + (date.getMonth() + 1)).slice(-2);
                                var year = date.getFullYear();
                                return day + '/' + month + '/' + year;
                              };
                              
                              var todayFormatted = formatDate(today);
                              var fiveDaysAgoFormatted = formatDate(fiveDaysAgo);
                            
                            
                         
                              function stringToDate(_date,_format,_delimiter)
                              {
                                          var formatLowerCase=_format.toLowerCase();
                                          var formatItems=formatLowerCase.split(_delimiter);
                                          var dateItems=_date.split(_delimiter);
                                          var monthIndex=formatItems.indexOf("mm");
                                          var dayIndex=formatItems.indexOf("dd");
                                          var yearIndex=formatItems.indexOf("yyyy");
                                          var month=parseInt(dateItems[monthIndex]);
                                          month-=1;
                                          var formatedDate = new Date(dateItems[yearIndex],month,dateItems[dayIndex]);
                                          return formatedDate;
                              }

                              stringToDate("17/9/2014","dd/MM/yyyy","/");
                              stringToDate("9/17/2014","mm/dd/yyyy","/")
                              stringToDate("9-17-2014","mm-dd-yyyy","-")
                            
                              var date1 = stringToDate($scope.invoiceAllocation.allocateDate, "dd/MM/yyyy", "/");
                              var date2 = stringToDate(fiveDaysAgoFormatted, "dd/MM/yyyy", "/");
                              
                              
                            
                       if(date1<date2){
                           logger.logError("System will not allow backdated entry.");
                           $scope.invoiceAllocation.allocateDate='';
                       }
                   
                            var resd =$scope.invoiceAllocation.allocateDate;
                            var res =$scope.invoiceAllocation.allocateDate.split("/");
                            var year = (new Date).getFullYear();
                            if(res[2]>year){
                                logger.logError("System will not allow to post future year of entry"+'\n'+resd+". Please select current year's date.");
                                $scope.invoiceAllocation.allocateDate = oldValue;
                            }
                        }
                    })
                }else{
                    $http.get('app/cashbankreceipt/getloggedcompany?closingDate='+value).success(function(datas) {
                        if(datas){
                            logger.logError("Account closed for year"+'\n'+res[2]);
                            $scope.invoiceAllocation.allocateDate = today;
                        }else{
                            var resd =$scope.invoiceAllocation.allocateDate;
                            var res =$scope.invoiceAllocation.allocateDate.split("/");
                            var year = (new Date).getFullYear();
                            if(res[2]>year){
                                logger.logError("System will not allow to post future year of entry"+'\n'+resd+". Please select current year's date.");
                                $scope.invoiceAllocation.allocateDate = oldValue;
                            }
                        }
                    })
                } 
            }
    });
    

    $scope.getDropdownValues = function() {
        debugger;
        $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR').success(function(datas) {
            $scope.customerList = datas;
        }).error(function(datas) {
        });

        $http.get('app/usermaster/getCompanyList?formCode=' + 'F0373').success(function(datas) {
            debugger;
            $scope.companyList = datas;
            
           /*
             * var index = $scope.companyList.findIndex(function(o){ return o.id
             * === 'C0029'; }) if (index !== -1)
             * $scope.companyList.splice(index, 1);
             */
            
            var foundItemDest = $filter('filter')($scope.companyList, {
                baseCompany : 1
            })[0];
            $scope.invoiceAllocation.companyCode = foundItemDest.id;

        }).error(function(datas) {
        });

        /*
         * $http.post('app/cashbankreceipt/getIAReceiptList?customerCode='+$scope.invoiceAllocation.customerCode).success(function(datas) {
         * $scope.receiptList = datas.lReceiptList; }).error(function(datas) {
         * });
         */
    }

    $scope.getDropdownValues();

    $scope.$watch('invoiceAllocation.companyCode', function(newValue, oldValue) {
        $scope.invoiceAllocation.balanceAmount = 0.0;
        $scope.balanceAmountTC = 0.0;
        $scope.invoiceAllocation.receiptCode = '';

        if (newValue != '' && newValue != undefined) {
            $scope.invoiceAllocation.customerCode = '';
            $scope.invoiceAllocation.invcompanyCode = newValue;
        }
    });

    $scope.$watch('invoiceAllocation.customerCode', function(newValue, oldValue) {
        $scope.invoiceAllocation.balanceAmount = 0.0;
        $scope.balanceAmountTC = 0.0;
        $scope.invoiceAllocation.receiptCode = '';
        if (newValue != '' && newValue != undefined) {
            if ($scope.invoiceAllocation.companyCode != '' && $scope.invoiceAllocation.companyCode != undefined && $scope.invoiceAllocation.invcompanyCode != '') {
                $http.get('app/cashbankreceipt/getIAReceiptListWithMultiCompany?customerCode=' + newValue + '&companyCode=' + $scope.invoiceAllocation.companyCode + '&invcompanyCode=' + $scope.invoiceAllocation.invcompanyCode+ '&voucherdt=' + $scope.invoiceAllocation.voucherDate).success(function(datas) {
                    debugger;
                    $scope.receiptList = datas.lReceiptList;
                    $scope.pendingInvoices = datas.lPendingInvoice;
                    $scope.rowCollection = datas.lPendingInvoice;
                }).error(function(datas) {
                });
            } else {
                $scope.invoiceAllocation.customerCode = ''
                logger.logError("Please select Company first!..");
            }
        }
    });

    $scope.$watch('invoiceAllocation.invcompanyCode', function(newValue, oldValue) {
        $scope.invoiceAllocation.balanceAmount = 0.0;
        $scope.balanceAmountTC = 0.0;
        $scope.invoiceAllocation.receiptCode = '';
        if (newValue != '' && newValue != undefined) {
            if ($scope.invoiceAllocation.companyCode != '' && $scope.invoiceAllocation.companyCode != undefined) {
                $http.get('app/cashbankreceipt/getIAReceiptListWithMultiCompany?customerCode=' + $scope.invoiceAllocation.customerCode + '&companyCode=' + $scope.invoiceAllocation.companyCode + '&invcompanyCode=' + $scope.invoiceAllocation.invcompanyCode+ '&voucherdt=' + $scope.invoiceAllocation.voucherDate).success(function(datas) {
                    debugger;
                    $scope.receiptList = datas.lReceiptList;
                    $scope.pendingInvoices = datas.lPendingInvoice;
                    $scope.rowCollection = datas.lPendingInvoice;
                }).error(function(datas) {
                });
            } else {
                $scope.invoiceAllocation.customerCode = ''
                logger.logError("Please select Company and customer first!..");
            }
        }
    });

    $scope.$watch('exchangeLoss', function(newValue, oldValue) {
        $scope.calculateTotalAmountForIA();
    });
    
    // Voucher Date
    $scope.$watch('invoiceAllocation.receiptCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
                $http.get('app/cashbankreceipt/getVoucherDate?receiptCode=' + newValue).success(function(datas) {
                    debugger;
                    $scope.invoiceAllocation.voucherDate = datas.voucherDate;
                    
                    if ($scope.invoiceAllocation.companyCode != '' && $scope.invoiceAllocation.companyCode != undefined) {
                        $http.get('app/cashbankreceipt/getIAReceiptListWithMultiCompany?customerCode=' + $scope.invoiceAllocation.customerCode + '&companyCode=' + $scope.invoiceAllocation.companyCode + '&invcompanyCode=' + $scope.invoiceAllocation.invcompanyCode + '&voucherdt=' + $scope.invoiceAllocation.voucherDate).success(function(datas) {
                            debugger;
                            $scope.receiptList = datas.lReceiptList;
                            $scope.pendingInvoices = datas.lPendingInvoice;
                            $scope.rowCollection = datas.lPendingInvoice;
                        }).error(function(datas) {
                        });
                    } else {
                        $scope.invoiceAllocation.customerCode = ''
                        logger.logError("Please select Company and customer first!..");
                    }
                    
                }).error(function(datas) {
                });
            
        }
    });
    
    // Allocate Date
    $scope.$watch('invoiceAllocation.allocateDate', function(newValue, oldValue) {
       /* if (newValue != '' && newValue != undefined) {
            if($scope.invoiceAllocation.voucherDate != '' && $scope.invoiceAllocation.voucherDate != undefined && $scope.invoiceAllocation.voucherDate != null){
                var voucherDate = $scope.invoiceAllocation.voucherDate;
                if( moment(voucherDate, "DD/MM/YYYY").isBetween(moment(newValue, "DD/MM/YYYY"))){

           // if(voucherDate>newValue){
                    $scope.invoiceAllocation.allocateDate = ''
                    logger.logError("Please select Allocate Date greater than Voucher Date!..");

                }
            }
        }*/
        
          if (newValue != '' && newValue != undefined) {
            var res = newValue.split("/");
             if($scope.invoiceAllocation.companyCode!=null && $scope.invoiceAllocation.companyCode!='' && $scope.invoiceAllocation.companyCode!=undefined){
                    $http.get('app/cashbankreceipt/getloggedcompany1?closingDate='+ $scope.invoiceAllocation.allocateDate+"&company="+$scope.invoiceAllocation.companyCode).success(function(datas) {
                        if(datas){
                            var res =$scope.invoiceAllocation.allocateDate.split("/");
                            logger.logError("Account closed for year"+'\n'+ res[2]);
                            $scope.invoiceAllocation.allocateDate = '';
                        }else{
                            
                            
                            
                            
                            
                            
                            var resd =$scope.invoiceAllocation.allocateDate;
                            var res =$scope.invoiceAllocation.allocateDate.split("/");
                            var year = (new Date).getFullYear();
                            if(res[2]>year){
                                logger.logError("System will not allow to post future year of entry"+'\n'+resd+". Please select current year's date.");
                                $scope.invoiceAllocation.allocateDate = oldValue;
                            }
                        }
                    })
                }else{
                    $http.get('app/cashbankreceipt/getloggedcompany?closingDate='+value).success(function(datas) {
                        if(datas){
							var res = $scope.invoiceAllocation.allocateDate.split("/");
                            logger.logError("Account closed for year"+'\n'+ res[2]);
                            $scope.invoiceAllocation.allocateDate = '';
                        }
                    })
                } 
            }
    });


    $scope.$watch('invoiceAllocation.receiptCode', function(newValue, oldValue) {
        debugger;
        if (newValue != '' && newValue != undefined) {
            $http.get('app/cashbankreceipt/getAdvanceAmount?receiptCode=' + newValue + '&customerCode=' + $scope.invoiceAllocation.customerCode + '&companyCode=' + $scope.invoiceAllocation.companyCode).success(function(datas) {
                $scope.invoiceAllocation.balanceAmount = datas.balanceAmount;
                $scope.balanceAmountTC = datas.balanceAmountTC;
                $scope.currencyCode = datas.currencyCode;
                $scope.accountCode = datas.accountCode;
                receiptcode=$scope.invoiceAllocation.receiptCode;
            }).error(function(datas) {
            });
        }
    });

    $scope.calculateBCAmountForIA = function(rowData) {
        debugger;
        rowData.paidBCAmount = (parseFloat(rowData.paidTCAmount) / parseFloat(rowData.exchangeRate)).toFixed(2);
        $scope.calculateTotalAmountForIA();
    }

    $scope.calculateTCAmountForIA = function(rowData) {
        debugger;
        rowData.paidTCAmount = (parseFloat(rowData.paidBCAmount) * parseFloat(rowData.exchangeRate)).toFixed(2);
        $scope.calculateTotalAmountForIA();
    }

    $scope.cancel = function() {
        $state.go("app.finance.transaction.agencyreceipt");
    }

    $scope.calculateTotalAmountForIA = function() {
        debugger;

        $scope.totalBCAmount = 0.0;
        $scope.totalTCAmount = 0.0;
        angular.forEach($scope.displayedCollection, function(row, index) {
            var check = row.select;
            if (check == true) {
                console.log(row);
                $scope.totalBCAmount = parseFloat($scope.totalBCAmount) + parseFloat(row.paidBCAmount);
                $scope.totalTCAmount = parseFloat($scope.totalTCAmount) + parseFloat(row.paidTCAmount);
            } else {

            }
        });

        $scope.totalBCAmount += parseFloat($scope.exchangeLoss);
    }
    $scope.allocateInvoice = function(tableList,invoiceAllocation) {
        debugger;
        if(invoiceAllocation.allocateDate!='' && invoiceAllocation.allocateDate!=null && invoiceAllocation.allocateDate!=undefined){
            
        $scope.totalAmount = 0.0;
        var isFlag = true;
        $scope.tablerow = [];
        angular.forEach(tableList, function(row, index) {
            if (isFlag) {
                var check = row.select;
                if (check == true) {
                    if (row.paidBCAmount == 0 || row.paidBCAmount == null) {
                        isFlag = false;
                        logger.logError("Amount should be greater than 0 for selected row ");
                    } else if ($scope.totalBCAmount > $scope.invoiceAllocation.balanceAmount) {
                        isFlag = false;
                        logger.logError("Allocation amount exceeding balance amount..");
                    } else {
                        isFlag = true;
                        $scope.tablerow.push(row);
                    }
                }
            }

        });

        if ($scope.tablerow.length > 0 && isFlag) {
            $scope.invoiceAllocation = {
                lPendingInvoice : $scope.tablerow,
                sReceiptCode : $scope.invoiceAllocation.receiptCode,
                companyCode : $scope.invoiceAllocation.companyCode,
                customerCode : $scope.invoiceAllocation.customerCode,
                balanceAmount : $scope.invoiceAllocation.balanceAmount,
                invcompanyCode : $scope.invoiceAllocation.invcompanyCode,
                allocationAmount : $scope.totalBCAmount,
                allocationTCAmt : $scope.totalTCAmount,
                exchangeLoss : $scope.exchangeLoss,
                accountCode : $scope.accountCode,
                allocateDate : $scope.invoiceAllocation.allocateDate
            }
            if($scope.invoiceAllocation.receiptCode==undefined){
            	$scope.invoiceAllocation.receiptCode=receiptcode
            }
            $http.post('app/cashbankreceipt/allocateInvoice', $scope.invoiceAllocation).success(function(datas) {
                if (datas.success == true) {
                    logger.logSuccess("Invoice allocated successfully");
                    $state.go("app.finance.transaction.agencyreceipt");
                }else if(datas.message!=''){
                	logger.logError(datas.message);
                } 
                else {
                    logger.logError("Unable to allocate.Please try again ");
                }
            }).error(function(datas) {
            });
        } else {
            if (isFlag) {
                logger.logError("Please select atleast 1 invoice to allocate!..");
            } else {

            }

        }
     }
        else{
            logger.logError("Please select Allocation Date..!"); 
        }
    }
});

app.controller('cashBankReceiptInvoiceAllocationCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, CBRECEIPT, $state, sharedProperties, $stateParams, validationService, toaster) 
        {
    

    $scope.exchangeLoss = 0.0;
    $scope.invoiceAllocation = {
        companyCode : '',
        receiptCode : '',
        customerCode : '',
        balanceAmount : '',
        invcompanyCode : '',
        accountCode : '',
        voucherDate : '',
        allocateDate : ''

    }
    var receiptcode;
    $scope.getDropdownValues = function() {
        debugger;
        $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR').success(function(datas) {
            $scope.customerList = datas;
        }).error(function(datas) {
        });

        $http.get('app/usermaster/getCompanyList?formCode=' + 'F0197').success(function(datas) {
            debugger;
            $scope.companyList = datas;
            var foundItemDest = $filter('filter')($scope.companyList, {
                baseCompany : 1
            })[0];
            $scope.invoiceAllocation.companyCode = foundItemDest.id;

        }).error(function(datas) {
        });
    }
    



    $scope.getDropdownValues();
    if(!$scope.edit){
    $http.post('app/dashboard/getUserObj').success(function(datas){
        $scope.userId = datas.userId;
        $scope.companyCode=datas.companyCode;
    }).error(function(datas){
        logger.logError("Error");
    });

    }
   $scope.invcompanylist = [];
    
    var month = {};
    month.id ='C0001';
    month.text = 'C0001-MARSALINER-FDR';
    $scope.invcompanylist.push(month);

    month = {};
    month.id = 'C0028';
    month.text = 'C0028-MARSALINER-SIN';
    $scope.invcompanylist.push(month);
    
    month = {};
    month.id = 'C0031';
    month.text = 'C0031-GLOBAL MARITIME SERVICES';
    $scope.invcompanylist.push(month);
    
    month = {};
    month.id = 'C0032';
    month.text = 'C0032-SINGAPORE AGENCY';
    $scope.invcompanylist.push(month);

    $scope.$watch('invoiceAllocation.companyCode', function(newValue, oldValue) {
        $scope.invoiceAllocation.balanceAmount = 0.0;
        $scope.balanceAmountTC = 0.0;
        $scope.invoiceAllocation.receiptCode = '';
        
        if (newValue != '' && newValue != undefined && newValue == 'C0028' &&  ($scope.userId=='E699' ||  $scope.userId=='E1144' ||  $scope.userId=='E865' ||  $scope.userId=='E1441' ||  $scope.userId=='E1275' ||  $scope.userId=='E1414') ) {
            $scope.invcomp=true;
        }else{
            
            $scope.invoiceAllocation.customerCode = '';
            $scope.invoiceAllocation.invcompanyCode = newValue;
            $scope.invcomp=false;
        }
    });

    $scope.$watch('invoiceAllocation.customerCode', function(newValue, oldValue) {
        $scope.invoiceAllocation.balanceAmount = 0.0;
        $scope.balanceAmountTC = 0.0;
        $scope.invoiceAllocation.receiptCode = '';
        if (newValue != '' && newValue != undefined) {
            if ($scope.invoiceAllocation.companyCode != '' && $scope.invoiceAllocation.companyCode != undefined ) {
                $http.get('app/cashbankreceipt/getIAReceiptListWithMultiCompany?customerCode=' + newValue + '&companyCode=' + $scope.invoiceAllocation.companyCode + '&invcompanyCode=' + $scope.invoiceAllocation.invcompanyCode+ '&voucherdt=' + $scope.invoiceAllocation.voucherDate).success(function(datas) {
                    debugger;
                    $scope.receiptList = datas.lReceiptList;
                    $scope.pendingInvoices = datas.lPendingInvoice;
                    $scope.rowCollection = datas.lPendingInvoice;
                }).error(function(datas) {
                });
            } else {
                $scope.invoiceAllocation.customerCode = ''
                logger.logError("Please select Company first!..");
            }
        }
    });

    $scope.$watch('invoiceAllocation.invcompanyCode', function(newValue, oldValue) {
        $scope.invoiceAllocation.balanceAmount = 0.0;
        $scope.balanceAmountTC = 0.0;
        $scope.invoiceAllocation.receiptCode = '';
        if (newValue != '' && newValue != undefined) {
            if ($scope.invoiceAllocation.companyCode != '' && $scope.invoiceAllocation.companyCode != undefined) {
                $http.get('app/cashbankreceipt/getIAReceiptListWithMultiCompany?customerCode=' + $scope.invoiceAllocation.customerCode + '&companyCode=' + $scope.invoiceAllocation.companyCode + '&invcompanyCode=' + $scope.invoiceAllocation.invcompanyCode+ '&voucherdt=' + $scope.invoiceAllocation.voucherDate).success(function(datas) {
                    debugger;
                    $scope.receiptList = datas.lReceiptList;
                    $scope.pendingInvoices = datas.lPendingInvoice;
                    $scope.rowCollection = datas.lPendingInvoice;
                }).error(function(datas) {
                });
            } else {
                $scope.invoiceAllocation.customerCode = ''
                logger.logError("Please select Company and customer first!..");
            }
        }
    });

    $scope.$watch('exchangeLoss', function(newValue, oldValue) {
        $scope.calculateTotalAmountForIA();
    });
    
    // Voucher Date
    $scope.$watch('invoiceAllocation.receiptCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
                $http.get('app/cashbankreceipt/getVoucherDate?receiptCode=' + newValue).success(function(datas) {
                   // debugger;
                    $scope.invoiceAllocation.voucherDate = datas.voucherDate;
                    
                    if ($scope.invoiceAllocation.companyCode != '' && $scope.invoiceAllocation.companyCode != undefined) {
                        $http.get('app/cashbankreceipt/getIAReceiptListWithMultiCompany?customerCode=' + $scope.invoiceAllocation.customerCode + '&companyCode=' + $scope.invoiceAllocation.companyCode + '&invcompanyCode=' + $scope.invoiceAllocation.invcompanyCode+ '&voucherdt=' + $scope.invoiceAllocation.voucherDate).success(function(datas) {
                            // debugger;
                            $scope.receiptList = datas.lReceiptList;
                            $scope.pendingInvoices = datas.lPendingInvoice;
                            $scope.rowCollection = datas.lPendingInvoice;
                            receiptcode=$scope.invoiceAllocation.receiptCode;
                        }).error(function(datas) {
                        });
                    } else {
                        $scope.invoiceAllocation.customerCode = ''
                        logger.logError("Please select Company and customer first!..");
                    }
                    
                }).error(function(datas) {
                });
            
        }
    });
    
    
    
    // Allocate Date
    $scope.$watch('invoiceAllocation.allocateDate', function(newValue, oldValue) {
       /* if (newValue != '' && newValue != undefined) {
            if($scope.invoiceAllocation.voucherDate != '' && $scope.invoiceAllocation.voucherDate != undefined && $scope.invoiceAllocation.voucherDate != null){
                var voucherDate = $scope.invoiceAllocation.voucherDate;
                if( moment(voucherDate, "DD/MM/YYYY").isBetween(moment(newValue, "DD/MM/YYYY"))){

           // if(voucherDate>newValue){
                    $scope.invoiceAllocation.allocateDate = ''
                    logger.logError("Please select Allocation Date greater than Voucher Date!..");

               // }
            }
        }
        }*/
        
        if (newValue != '' && newValue != undefined) {
            var res = newValue.split("/");
             if($scope.invoiceAllocation.companyCode!=null && $scope.invoiceAllocation.companyCode!='' && $scope.invoiceAllocation.companyCode!=undefined){
                    $http.get('app/cashbankreceipt/getloggedcompany1?closingDate='+ $scope.invoiceAllocation.allocateDate+"&company="+$scope.invoiceAllocation.companyCode).success(function(datas) {
                        if(datas){
                            var res =$scope.invoiceAllocation.allocateDate.split("/");
                            logger.logError("Account closed for year"+'\n'+ res[2]);
                            $scope.invoiceAllocation.allocateDate = '';
                        }else{
                            
                            /*let today = new Date();
                            let fiveDaysAgo = new Date(today);
                            fiveDaysAgo.setDate(today.getDate() - 0);
              
                            
                            var formatDate = function(date) {
                                var day = ('0' + date.getDate()).slice(-2);
                                var month = ('0' + (date.getMonth() + 1)).slice(-2);
                                var year = date.getFullYear();
                                return day + '/' + month + '/' + year;
                              };
                              
                              var todayFormatted = formatDate(today);
                              var fiveDaysAgoFormatted = formatDate(fiveDaysAgo);
                            
                            
                         
                              function stringToDate(_date,_format,_delimiter)
                              {
                                          var formatLowerCase=_format.toLowerCase();
                                          var formatItems=formatLowerCase.split(_delimiter);
                                          var dateItems=_date.split(_delimiter);
                                          var monthIndex=formatItems.indexOf("mm");
                                          var dayIndex=formatItems.indexOf("dd");
                                          var yearIndex=formatItems.indexOf("yyyy");
                                          var month=parseInt(dateItems[monthIndex]);
                                          month-=1;
                                          var formatedDate = new Date(dateItems[yearIndex],month,dateItems[dayIndex]);
                                          return formatedDate;
                              }

                              stringToDate("17/9/2014","dd/MM/yyyy","/");
                              stringToDate("9/17/2014","mm/dd/yyyy","/")
                              stringToDate("9-17-2014","mm-dd-yyyy","-")
                            
                              var date1 = stringToDate($scope.invoiceAllocation.allocateDate, "dd/MM/yyyy", "/");
                              var date2 = stringToDate(fiveDaysAgoFormatted, "dd/MM/yyyy", "/");
                              
                              
                            
                       if(date1<date2 || date1>date2){
                           logger.logError("System will not allow backdated entry.");
                           $scope.invoiceAllocation.allocateDate='';
                       }*/
                            
                            
                            var resd =$scope.invoiceAllocation.allocateDate;
                            var res =$scope.invoiceAllocation.allocateDate.split("/");
                            var year = (new Date).getFullYear();
                            if(res[2]>year){
                                logger.logError("System will not allow to post future year of entry"+'\n'+resd+". Please select current year's date.");
                                $scope.invoiceAllocation.allocateDate = oldValue;
                            }
                        }
                    })
                }else{
                    $http.get('app/cashbankreceipt/getloggedcompany?closingDate='+value).success(function(datas) {
                        if(datas){
							var res = $scope.invoiceAllocation.allocateDate.split("/");
                            logger.logError("Account closed for year"+'\n'+ res[2]);
                            $scope.invoiceAllocation.allocateDate = '';
                        }
                    })
                } 
            }
        
    });

    $scope.$watch('invoiceAllocation.receiptCode', function(newValue, oldValue) {
        // debugger;
        if (newValue != '' && newValue != undefined) {
            $http.get('app/cashbankreceipt/getAdvanceAmount?receiptCode=' + newValue + '&customerCode=' + $scope.invoiceAllocation.customerCode + '&companyCode=' + $scope.invoiceAllocation.companyCode ).success(function(datas) {
                console.log("&&&&&&&&&&&&&&")
                console.log(datas)
                $scope.invoiceAllocation.balanceAmount = datas.balanceAmount;
                $scope.balanceAmountTC = datas.balanceAmountTC;
                $scope.currencyCode = datas.currencyCode;
                $scope.accountCode = datas.accountCode;
                
                if ($scope.invoiceAllocation.companyCode != '' && $scope.invoiceAllocation.companyCode != undefined) {
                    $http.get('app/cashbankreceipt/getIAReceiptListWithMultiCompany?customerCode=' + $scope.invoiceAllocation.customerCode + '&companyCode=' + $scope.invoiceAllocation.companyCode + '&invcompanyCode=' + $scope.invoiceAllocation.invcompanyCode+ '&voucherdt=' + $scope.invoiceAllocation.voucherDate).success(function(datas) {
                        debugger;
                        $scope.receiptList = datas.lReceiptList;
                        $scope.pendingInvoices = datas.lPendingInvoice;
                        $scope.rowCollection = datas.lPendingInvoice;
                        receiptcode=$scope.invoiceAllocation.receiptCode;
                    }).error(function(datas) {
                    });
                } else {
                    $scope.invoiceAllocation.customerCode = ''
                    logger.logError("Please select Company and customer first!..");
                }
                
            }).error(function(datas) {
            });
        }
    });

    $scope.calculateBCAmountForIA = function(rowData) {
        debugger;
        rowData.paidBCAmount = (parseFloat(rowData.paidTCAmount) / parseFloat(rowData.exchangeRate)).toFixed(2);
        if(rowData.paidBCAmount>rowData.invoiceAmount){
          	 logger.logError("Allocating invoice amount exceeding. Please give correct Inv amount to allocate");
          	rowData.paidTCAmount=0;
          	rowData.paidBCAmount=0;
          }
        $scope.calculateTotalAmountForIA();
    }
    
  

    $scope.calculateTCAmountForIA = function(rowData) {
        debugger;
        rowData.paidTCAmount = (parseFloat(rowData.paidBCAmount) * parseFloat(rowData.exchangeRate)).toFixed(2);
        if(rowData.paidBCAmount>rowData.invoiceAmount){
       	 logger.logError("Allocating invoice amount exceeding. Please give correct Inv amount to allocate");
       	rowData.paidTCAmount=0;
       	rowData.paidBCAmount=0;
       }
        $scope.calculateTotalAmountForIA();
    }

    $scope.cancel = function() {
        $state.go("app.finance.transaction.cashbankreceipt");
    }

    $scope.calculateTotalAmountForIA = function() {
        debugger;

        $scope.totalBCAmount = 0.0;
        $scope.totalTCAmount = 0.0;
        angular.forEach($scope.displayedCollection, function(row, index) {
            var check = row.select;
            if (check == true) {
                console.log(row);
                $scope.totalBCAmount = parseFloat($scope.totalBCAmount) + parseFloat(row.paidBCAmount);
                $scope.totalTCAmount = parseFloat($scope.totalTCAmount) + parseFloat(row.paidTCAmount);
                // $scope.totalTCAmount = $scope.totalTCAmount.toFixed(2)
            } else {

            }
        });

        $scope.totalBCAmount += parseFloat($scope.exchangeLoss);
        $scope.totalTCAmount += parseFloat($scope.exchangeLoss);
        console.log("changed bc amount")
        console.log($scope.totalBCAmount)
        $scope.totalBCAmount = $scope.totalBCAmount.toFixed(2)
        $scope.totalTCAmount =$scope.totalTCAmount.toFixed(2)
    }
    $scope.allocateInvoice = function(tableList,invoiceAllocation) {
        debugger;
        if(invoiceAllocation.allocateDate!='' && invoiceAllocation.allocateDate!=null && invoiceAllocation.allocateDate!=undefined){
          
            $('#allocateInvoice').attr('disabled', true);
            $scope.totalAmount = 0.0;
            var isFlag = true;
            $scope.tablerow = [];
            angular.forEach(tableList, function(row, index) {
                if (isFlag) {
                    var check = row.select;
                    if (check == true) {
                        if (row.paidBCAmount == 0 || row.paidBCAmount == null) {
                            isFlag = false;
                            logger.logError("Amount should be greater than 0 for selected row ");
                        } else if ($scope.totalBCAmount > $scope.invoiceAllocation.balanceAmount) {
                            isFlag = false;
                            logger.logError("Allocation amount exceeding balance amount.");
                        } else {
                            isFlag = true;
                            $scope.tablerow.push(row);
                        }
                    }
                }

            });

            if ($scope.tablerow.length > 0 && isFlag) {
                $('#allocateInvoice').attr('disabled', true);
                $scope.invoiceAllocation = {
                    lPendingInvoice : $scope.tablerow,
                    sReceiptCode : $scope.invoiceAllocation.receiptCode,
                    companyCode : $scope.invoiceAllocation.companyCode,
                    customerCode : $scope.invoiceAllocation.customerCode,
                    balanceAmount : $scope.invoiceAllocation.balanceAmount,
                    invcompanyCode : $scope.invoiceAllocation.invcompanyCode,
                    allocationAmount : $scope.totalBCAmount,
                    allocationTCAmt : $scope.totalTCAmount,
                    exchangeLoss : $scope.exchangeLoss,
                    accountCode : $scope.accountCode,
                    allocateDate : $scope.invoiceAllocation.allocateDate
                }
                if($scope.invoiceAllocation.receiptCode==undefined){
                	$scope.invoiceAllocation.receiptCode=receiptcode
                }
                $http.post('app/cashbankreceipt/allocateInvoice', $scope.invoiceAllocation).success(function(datas) {
                    if (datas.success == true) {
                        logger.logSuccess("Invoice allocated successfully");
                        $state.go("app.finance.transaction.cashbankreceipt");
                    } else if(datas.message!=null && datas.message!="" && datas.message!=undefined){
                        $('#allocateInvoice').attr('disabled', true);
                        logger.logError(datas.message);
                        $state.reload();
                    }else{
                        $('#allocateInvoice').attr('disabled', true);
                        logger.logError("Unable to allocate.Please try again");
                    }
                }).error(function(datas) {
                });
            } else {
                $('#allocateInvoice').attr('disabled', false);
                if (isFlag) {
                    logger.logError("Please select atleast 1 invoice to allocate..!");
                } else {

                }

            }
        }else{
            logger.logError("Please select Allocation Date..!"); 
        }
        

    }
});

// Code added for Proforma invoice allocation
app.controller('cbrProformaInvoiceAllocationCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, CBRECEIPT, $state, sharedProperties, $stateParams, validationService, toaster) {

    $scope.exchangeLoss = 0.0;
    $scope.invoiceAllocation = {
        companyCode : '',
        receiptCode : '',
        customerCode : '',
        balanceAmount : '',
        invcompanyCode : '',
        accountCode : ''

    }

    $scope.getDropdownValues = function() {
        debugger;
        $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR').success(function(datas) {
            $scope.customerList = datas;
        }).error(function(datas) {
        });

        $http.get('app/usermaster/getCompanyList?formCode=' + 'F0197').success(function(datas) {
            debugger;
            $scope.companyList = datas;

           /*
             * var index = $scope.companyList.findIndex(function(o){ return o.id
             * === 'C0029'; }) if (index !== -1)
             * $scope.companyList.splice(index, 1);
             */
            
            var foundItemDest = $filter('filter')($scope.companyList, {
                baseCompany : 1
            })[0];
            $scope.invoiceAllocation.companyCode = foundItemDest.id;

        }).error(function(datas) {
        });

        /*
         * $http.post('app/cashbankreceipt/getIAReceiptList?customerCode='+$scope.invoiceAllocation.customerCode).success(function(datas) {
         * $scope.receiptList = datas.lReceiptList; }).error(function(datas) {
         * });
         */
    }

    $scope.getDropdownValues();

    $scope.$watch('invoiceAllocation.companyCode', function(newValue, oldValue) {
        $scope.invoiceAllocation.balanceAmount = 0.0;
        $scope.balanceAmountTC = 0.0;
        $scope.invoiceAllocation.receiptCode = '';

        if (newValue != '' && newValue != undefined) {
            $scope.invoiceAllocation.customerCode = '';
            $scope.invoiceAllocation.invcompanyCode = newValue;
        }
    });

    $scope.$watch('invoiceAllocation.customerCode', function(newValue, oldValue) {
        $scope.invoiceAllocation.balanceAmount = 0.0;
        $scope.balanceAmountTC = 0.0;
        $scope.invoiceAllocation.receiptCode = '';
        if (newValue != '' && newValue != undefined) {
            if ($scope.invoiceAllocation.companyCode != '' && $scope.invoiceAllocation.companyCode != undefined && $scope.invoiceAllocation.invcompanyCode != '') {
                $http.get('app/cashbankreceipt/getPIAReceiptListWithMultiCompany?customerCode=' + newValue + '&companyCode=' + $scope.invoiceAllocation.companyCode + '&invcompanyCode=' + $scope.invoiceAllocation.invcompanyCode).success(function(datas) {
                    debugger;
                    $scope.receiptList = datas.lReceiptList;
                    $scope.pendingInvoices = datas.lPendingInvoice;
                    $scope.rowCollection = datas.lPendingInvoice;
                }).error(function(datas) {
                });
            } else {
                $scope.invoiceAllocation.customerCode = ''
                logger.logError("Please select Company first!..");
            }
        }
    });

    $scope.$watch('invoiceAllocation.invcompanyCode', function(newValue, oldValue) {
        $scope.invoiceAllocation.balanceAmount = 0.0;
        $scope.balanceAmountTC = 0.0;
        $scope.invoiceAllocation.receiptCode = '';
        if (newValue != '' && newValue != undefined) {
            if ($scope.invoiceAllocation.companyCode != '' && $scope.invoiceAllocation.companyCode != undefined) {
                $http.get('app/cashbankreceipt/getPIAReceiptListWithMultiCompany?customerCode=' + $scope.invoiceAllocation.customerCode + '&companyCode=' + $scope.invoiceAllocation.companyCode + '&invcompanyCode=' + $scope.invoiceAllocation.invcompanyCode).success(function(datas) {
                    debugger;
                    $scope.receiptList = datas.lReceiptList;
                    $scope.pendingInvoices = datas.lPendingInvoice;
                    $scope.rowCollection = datas.lPendingInvoice;
                }).error(function(datas) {
                });
            } else {
                $scope.invoiceAllocation.customerCode = ''
                logger.logError("Please select Company and customer first!..");
            }
        }
    });

    $scope.$watch('exchangeLoss', function(newValue, oldValue) {
        $scope.calculateTotalAmountForIA();
    });

    $scope.$watch('invoiceAllocation.receiptCode', function(newValue, oldValue) {
        debugger;
        if (newValue != '' && newValue != undefined) {
            $http.get('app/cashbankreceipt/getAdvanceAmountProforma?receiptCode=' + newValue + '&customerCode=' + $scope.invoiceAllocation.customerCode + '&companyCode=' + $scope.invoiceAllocation.companyCode).success(function(datas) {
                console.log("&&&&&&&&&&&&&&")
                console.log(datas)
                $scope.invoiceAllocation.balanceAmount = datas.balanceAmount;
                $scope.balanceAmountTC = datas.balanceAmountTC;
                $scope.currencyCode = datas.currencyCode;
                $scope.accountCode = datas.accountCode;
                receiptcode=$scope.invoiceAllocation.receiptCode;
            }).error(function(datas) {
            });
        }
    });

    $scope.calculateBCAmountForIA = function(rowData) {
        debugger;
        rowData.paidBCAmount = (parseFloat(rowData.paidTCAmount) / parseFloat(rowData.exchangeRate)).toFixed(2);
        $scope.calculateTotalAmountForIA();
    }
    
   

    $scope.calculateTCAmountForIA = function(rowData) {
        debugger;
        rowData.paidTCAmount = (parseFloat(rowData.paidBCAmount) * parseFloat(rowData.exchangeRate)).toFixed(2);
        $scope.calculateTotalAmountForIA();
    }

    $scope.cancel = function() {
        $state.go("app.finance.transaction.cashbankreceipt");
    }

    $scope.calculateTotalAmountForIA = function() {
        debugger;

        $scope.totalBCAmount = 0.0;
        $scope.totalTCAmount = 0.0;
        angular.forEach($scope.displayedCollection, function(row, index) {
            var check = row.select;
            if (check == true) {
                console.log(row);
                $scope.totalBCAmount = parseFloat($scope.totalBCAmount) + parseFloat(row.paidBCAmount);
                $scope.totalTCAmount = parseFloat($scope.totalTCAmount) + parseFloat(row.paidTCAmount);
                $scope.totalTCAmount = $scope.totalTCAmount.toFixed(2)
            } else {

            }
        });

        $scope.totalBCAmount += parseFloat($scope.exchangeLoss);
        console.log("changed bc amount")
        console.log($scope.totalBCAmount)
        $scope.totalBCAmount = $scope.totalBCAmount.toFixed(2)
    }
    $scope.allocateProformaInvoice = function(tableList) {
        debugger;
        $('#allocateInvoice').attr('disabled', true);
        $scope.totalAmount = 0.0;
        var isFlag = true;
        $scope.tablerow = [];
        angular.forEach(tableList, function(row, index) {
            if (isFlag) {
                var check = row.select;
                if (check == true) {
                    if (row.paidBCAmount == 0 || row.paidBCAmount == null) {
                        isFlag = false;
                        logger.logError("Amount should be greater than 0 for selected row ");
                    } else if ($scope.totalBCAmount > $scope.invoiceAllocation.balanceAmount) {
                        isFlag = false;
                        logger.logError("Allocation amount exceeding balance amount..");
                    } else {
                        isFlag = true;
                        $scope.tablerow.push(row);
                    }
                }
            }

        });

        if ($scope.tablerow.length > 0 && isFlag) {
            $('#allocateInvoice').attr('disabled', true);
            $scope.invoiceAllocation = {
                lPendingInvoice : $scope.tablerow,
                sReceiptCode : $scope.invoiceAllocation.receiptCode,
                companyCode : $scope.invoiceAllocation.companyCode,
                customerCode : $scope.invoiceAllocation.customerCode,
                balanceAmount : $scope.invoiceAllocation.balanceAmount,
                invcompanyCode : $scope.invoiceAllocation.invcompanyCode,
                allocationAmount : $scope.totalBCAmount,
                allocationTCAmt : $scope.totalTCAmount,
                exchangeLoss : $scope.exchangeLoss,
                accountCode : $scope.accountCode
            }
          
            $http.post('app/cashbankreceipt/allocateProformaInvoice', $scope.invoiceAllocation).success(function(datas) {
                if (datas == true) {
                    logger.logSuccess("Invoice allocated successfully");
                    $state.go("app.finance.transaction.cashbankreceipt");
                } else {
                    $('#allocateInvoice').attr('disabled', false);
                    logger.logError("Unable to allocate.Please try again ");
                }
            }).error(function(datas) {
            });
        } else {
            $('#allocateInvoice').attr('disabled', false);
            if (isFlag) {
                logger.logError("Please select atleast 1 invoice to allocate!..");
            } else {

            }

        }

    }
});

app.controller('tableViewCtrl', function($scope, $http, $filter, logger) {
    /* Account On Change............... */
    $scope.$watch('objCBReceipt.cshBankDetail[trIndex].acctName', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            debugger;
            if (newValue == '10080001' || newValue == '20020002'  || newValue == '20040001') {
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isTradeDebtors = true;
                $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR').success(function(datas) {
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].subAccountCodeList = datas;
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].isSubAccountCode = true;
                }).error(function(datas) {
                });
            } 
            
            else if(newValue =='20020006'){ 
                   
                $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR1').success(function(datas) {
                   
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].subAccountCodeList = datas;
                    
                });
            }
            else if (newValue == '10090004') {
                
                if ($scope.objCBReceipt.cshBankDetail[$scope.$index].companyCode == 'C0001') {
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].isTCDisable = false;
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].isBCDisable = false;
                }
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isTradeDebtors = true;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isSubAccountCode = true;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isSubAccountCodeMAN = true;
                $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR').success(function(datas) {
                    debugger;
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].subAccountCodeList = datas;
                }).error(function(datas) {
                });
            } else if (newValue == '20010001' || newValue == '10070002' || newValue == '10040004') {
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isTradeDebtors = false;
                $http.get('app/commonUtility/getSubAccountCodeListTradeCreditors').success(function(datas) {
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].subAccountCodeList = datas;
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].isSubAccountCode = true;
                }).error(function(datas) {
                });
            } else if (newValue == '10070001') {
                $http.get('app/commonUtility/getStaffListForAdvances').success(function(datas) {
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].subAccountCodeList = datas;
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].isSubAccountCode = true;
                }).error(function(datas) {
                });
            } else if (newValue == '40070011') {
                $scope.income = true;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isSubAccountCode = true;
                $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR').success(function(datas) {
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].subAccountCodeList = datas;
                }).error(function(datas) {
                });
            } else {
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isTradeDebtors = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].subAccountCodeList = [];
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isSubAccountCode = false;
            }

            $http.get('app/commonUtility/getAttributesList?accountCode=' + newValue).success(function(datas) {
                debugger;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].attributeList = datas;
                if (newValue == oldValue) {
                    $scope.isOnChange = false;
                } else {
                    $scope.isOnChange = true;
                }
                if (!$scope.isView || $scope.isOnChange) {
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].voyageCode = '';
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].jvType = '';

                    $scope.objCBReceipt.cshBankDetail[$scope.$index].vesselCode = '';
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].sectorCode = '';
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].employeeCode = '';
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].portCode = '';
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].portSequence = '';
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].departmentCode = '';
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].agentCode = '';
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].countryCode = '';
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].customerCode = '';
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].supplierCode = '';
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].designationCode = '';
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].costCenter = '';
                    /* $scope.objCBReceipt.cshBankDetail[$scope.$index].companyCode=''; */
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].quantityGO = '';
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].quantityFO = '';
                }

                $scope.objCBReceipt.cshBankDetail[$scope.$index].isVoyage = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isVessel = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isService = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isEmployee = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isPort = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isDepartment = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isAgent = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isLocation = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isCustomer = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isSupplier = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isDesignation = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isCostCenter = false;
                /* $scope.objCBReceipt.cshBankDetail[$scope.$index].isCompany=false; */
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isQuantityGO = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isQuantityFO = false;
                $scope.objCBReceipt.cshBankDetail[$scope.$index].isPortSequence = false;

                angular.forEach($scope.objCBReceipt.cshBankDetail[$scope.$index].attributeList, function(row, rowindex) {
                    if (row.attributeName == "Voyage") {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].isVoyage = true;
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].voyageList = $scope.voyageList;
                    } else if (row.attributeName == "Vessel") {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].isVessel = true;
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].vesselList = $scope.vesselList;
                    } else if (row.attributeName == "Service") {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].isService = true;
                    } else if (row.attributeName == "Employee") {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].isEmployee = true;
                    } else if (row.attributeName == "Port") {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].isPort = true;
                    } else if (row.attributeName == "Department") {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].isDepartment = true;
                    } else if (row.attributeName == "Agent") {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].isAgent = true;
                    } else if (row.attributeName == "Location") {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].isLocation = true;
                    } else if (row.attributeName == "Customer") {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].isCustomer = true;
                    } else if (row.attributeName == "Supplier") {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].isSupplier = true;
                    } else if (row.attributeName == "Designation") {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].isDesignation = true;
                    } else if (row.attributeName == "Cost Center") {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].isCostCenter = true;
                    } else if (row.attributeName == "Company") {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].isCompany = true;
                    } else if (row.attributeName == "Quantity (MT) GO") {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].isQuantityGO = true;
                    } else if (row.attributeName == "Quantity (MT) FO") {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].isQuantityFO = true;
                    } else if (row.attributeName == "Port with Sequence") {
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].isPortSequence = true;
                    }
                });

            }).error(function(datas) {
            });
            $scope.objCBReceipt.cshBankDetail[$scope.$index].subgroupcode = newValue.substring(0, 4);

            angular.forEach($scope.accountList, function(value, indexs) {
                if (newValue == value.accountHeadCode) {
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].currency = value.currency;
                    // get exchange rate for currency
                    $http.get('app/commonUtility/getExchangeRate?currencyCode=' + $scope.objCBReceipt.cshBankDetail[$scope.$index].currency).success(function(data) {
                        if($scope.objCBReceipt.cshBankDetail[$scope.$index].exgRate==''){
                        $scope.objCBReceipt.cshBankDetail[$scope.$index].exgRate = data;
                        }
                    }).error(function(data) {
                    });

                }
            });

        } else {
            $scope.objCBReceipt.cshBankDetail[$scope.$index].currency = '';
            $scope.objCBReceipt.cshBankDetail[$scope.$index].exgRate = 1.0;
        }
    });

    $scope.$watch('objCBReceipt.cshBankDetail[trIndex].currency', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            // get exchange rate for currency
            $http.get('app/commonUtility/getExchangeRate?currencyCode=' + newValue).success(function(data) {
                if($scope.objCBReceipt.cshBankDetail[$scope.$index].exgRate==''){
                $scope.objCBReceipt.cshBankDetail[$scope.$index].exgRate = data;
                }
            }).error(function(data) {
            });

        }
    });

    $scope.$watch('objCBReceipt.cshBankDetail[trIndex].vesselCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.objCBReceipt.cshBankDetail[$scope.$index].voyageList = [];
            angular.forEach($scope.voyageList, function(row, index) {
                if (row.vesselCode == newValue)
                    $scope.objCBReceipt.cshBankDetail[$scope.$index].voyageList.push(row);
            });
        } else {
            $scope.objCBReceipt.cshBankDetail[$scope.$index].voyageList = $scope.voyageList;
        }
    });

    $scope.$watch('objCBReceipt.cshBankDetail[trIndex].subAccountCode', function(newValue, oldValue) {
        debugger;
        if (newValue != '' && newValue != undefined) {
            if ($scope.objCBReceipt.receivedFrom == '') {
                debugger;
                var foundItemDest = $filter('filter')($scope.objCBReceipt.cshBankDetail[$scope.$index].subAccountCodeList, {
                    id : newValue
                })[0];
                console.log(foundItemDest);
            }
        }
    });

    /*
     * $scope.$watch('objCBReceipt.cshBankDetail[trIndex].voyageCode',
     * function(newValue, oldValue) { if (newValue != '' && newValue !=
     * undefined) { var foundItemDest = $filter('filter')($scope.voyageList, {
     * id: newValue })[0];
     * $scope.objCBReceipt.cshBankDetail[$scope.$index].vesselCode=foundItemDest.vesselCode; }
     * });
     */

});

