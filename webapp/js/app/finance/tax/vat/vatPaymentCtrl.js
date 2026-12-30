app.controller('vatPaymentCtrl', function($scope,$controller,$window,$filter, $rootScope, $location, $http, logger, $log, ngDialog, $modal, 
        utilsService,sharedProperties,$state,$injector,ListService,$timeout,$stateParams,validationService,toaster,LocalCurrencyExRate) {
    sharedProperties.getObject();
    $scope.viewDisable=true;

    $scope.draft = false;
    
    $scope.dataLoopCount = 0;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.companyList = [];
    
    $scope.pmtTypeList = [{id:'bank', text:'Bank'},{id:'cash', text:'Cash'}]
    $scope.dataList=[];
    $scope.bankAccountList = [];
    $scope.cashAccountList = [];
    $scope.cbpdtlAcctHeadList = [];
    $scope.subAccountCodeList = [];
    $scope.currencyList=[];
    $scope.voyageList=[];
    $scope.vesselList = [];
    $scope.sectorList=[];
    $scope.pmtOrderNoList=[];
     $scope.jvtypeList=[];
   
 
    $scope.validated = false;
    $scope.edit =false;
    $scope.isCurrency=true;
    $scope.cashbankpaymentModelData = {
            cbVoucherNo:'',cashbankPmtDate :'', cbpmtDate : '', pmtType:'bank', companyName : '', accountName : '',bankMode: 'CHEQUE', currencyCode : '',fromCurrency:0.0,toCurrency:0.0,exchangeRate : 0.0,
            paidTo :'',chequeNo:'',chequeDate :'', chequeDt:'', bcAmountHdr : 0.0, narration:'',localAmount:0.0, tcAmountHdr :0.0, cbptables: [],lBankList :[] , payOrderNo:'',receivedAmountUSD :0.0,receivedAmount :0.0,invoiceNo:'',
            files : [],userId : '',addblock : false, fileList: [],tradeflag:false,lockedvoyages:false };

  /*  $(function() {
        var year = (new Date).getFullYear();
        $( "#cashbankPmtDate" ).datetimepicker({
            minDate: new Date(year, 0, 1),
            maxDate: new Date(year, 11, 31),
            format : 'DD/MM/YYYY',
        pickTime: false
        });
    });*/
    
    $rootScope.uploadFile = function(element) {
			const maxSizeBytes = 12 * 1024 * 1024;
	  if(element.files[0].size > maxSizeBytes){
		logger.logError("File size exceeds 12MB. Please upload a smaller file.");
		return;
	    }
        $scope.excelfile = element.files[0];
        
        $timeout(function() {
            $scope.cashbankpaymentModelData.addblock=false;
            }, 100);
    }
    $scope.files = [];
    $scope.adduploadfiles = function() {
        $scope.cashbankpaymentModelData.addblock=true;
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.cashbankpaymentModelData.files, {
                filename : $scope.excelfile.name
            }, true);
        }
		var file = $scope.excelfile.name.split('.').pop();
		var ext = 'msg,pdf,txt,xls,xlsx,zip,xps,docx,doc,jpeg,png,jpg,MSG,PDF,TXT,XLS,XLSX,ZIP,XPS,DOCX,DOC,JPEG,PNG,JPG';
		if (!ext.includes(file)) {
			logger.logError("Please upload correct file extension name is irrelevant.File name -" + '\n' + '\'' + $scope.excelfile.name + '\'');
			$scope.cashbankpaymentModelData.files = [];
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
							if ($scope.cashbankpaymentModelData.files == undefined) {
								$scope.cashbankpaymentModelData.files = [];
							}
							$scope.cashbankpaymentModelData.files.push({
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

    var value = new Date().toLocaleDateString('en-GB');

  	 LocalCurrencyExRate.getLoggedCompany(value).success(function(datas) {
		    $scope.localCurrencyExRate = datas
		});
  	 
     $scope.$watch('cashbankpaymentModelData.bcAmountHdr', function(newValue, oldValue) {
         if (newValue != '' && newValue != undefined) {
      	   
        	    var amount = (parseFloat(newValue) || 0) *  (parseFloat($scope.localCurrencyExRate) || 0);
        	    console.log('--cc',amount);
                $scope.cashbankpaymentModelData.localAmount =parseFloat(amount.toFixed(2));
         }
     
     });
    
    $scope.checkNarpor= function(partyInvNo){
        $http.post('app/cashbankPayment/checkPartyInv',partyInvNo).success(function(datas) {
            if(datas.success){
                logger.logError("A payment (" +datas.bankpayment+ ") has already been generated against this POR (" +$scope.cashbankpaymentModelData.narration+ ").");
                $scope.cashbankpaymentModelData.narration='';
            }
        }).error(function(datas) {
        });  
    }

    $http.post('app/dashboard/getUserObj').success(function(datas) {
        /// changed To remove Upload Mandatory for SRIKANT- Sedu Advise
        if (datas.userId == 'E498') {
            $scope.agentviewonly = false;

        }
        else if(datas.agent && datas.userId != 'E498'){
            $scope.agentviewonly = true;
        }
        $scope.cashbankpaymentModelData.userId = datas.userId;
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

        angular.forEach($scope.cashbankpaymentModelData.files, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });
        
        $timeout(function() {
            $scope.cashbankpaymentModelData.addblock=false;
            }, 100);
        
        
        $scope.files = $scope.tempfiles;
        $scope.cashbankpaymentModelData.files = $scope.tempfilename;

    }
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }

    $scope.edit = false;
    $scope.cbpmtDtlTotalAmt ={
            totalBCAmount : '',
            totalTCAmount : ''
        }

      $scope.currentURL=$location.protocol() + '://'+ $location.host() +':'+  $location.port()+"/#" +$location.path();
    //alert( $scope.currentURL);
    if(window.localStorage.getItem('payment')==$scope.currentURL){
         alert('window ' + $scope.currentURL + ' is already opened');
        // window.focus();
        
         //window.open($rootScope.currentURL,'_self').close();
     
         setTimeout(window.close(),1000);
        
     }else{
         window.localStorage.setItem('payment', $scope.currentURL);
     }
    $(window).unload(function(){
        localStorage.removeItem('payment');
        });


    
  
    /** get Type of Payment - Bank/Cash *******************/
    
    
    $scope.tempPmtTypeList = ListService.getPmtTypeList();

    $scope.tempPmtTypeList.then(function(data){        
        $scope.pmtTypeList = data;
    });
    
    $scope.$watchCollection('[cashbankpaymentModelData.pmtType, cashbankpaymentModelData.companyName]', function(newVal,oldVal) {
        debugger;
        $scope.paymentMode = newVal[0];
        $scope.companyCode = newVal[1];
//        alert($scope.paymentMode);
//        alert($scope.companyCode);
       if ($scope.companyCode != '' && $scope.companyCode != undefined && $scope.paymentMode != '' && $scope.paymentMode != undefined){
           
              if ($scope.paymentMode == "cash") {
              $scope.show = false;
            
             $http.get('app/cashbankPayment/getBankAcctListwithcomp?companyCode='+ $scope.companyCode+'&paymentType='+$scope.paymentMode).success(function(data) {
              debugger;
                
                  $scope.cashAccountList = data.bankcashlist;
             
           }).error(function(data) {
            });
            $scope.pmtTypeGroup.show=false;
             $scope.pmtTypeGroup.hide=true;
             $scope.bankAccountList = [];
             $scope.cashbankpaymentModelData.chequeNo='';
             $scope.cashbankpaymentModelData.chequeDate='';
//              $scope.cashbankpaymentModelData.bcAmountHdr=0.0;
//            $scope.cashbankpaymentModelData.tcAmountHdr=0.0;
      } else if ($scope.paymentMode == "bank") {
           $scope.show = true;
          debugger;

           $http.get('app/cashbankPayment/getBankAcctListwithcomp?companyCode='+$scope.companyCode+'&paymentType='+$scope.paymentMode).success(function(data) {
              debugger;
              $scope.bankAccountList = data.bankcashlist;
            
           }).error(function(data) {
           });
            $scope.isCurrency=true;
          $scope.pmtTypeGroup.show=true;
           $scope.pmtTypeGroup.hide=false;            
           $scope.cashbankpaymentModelData.accountName='';
           $scope.cashAccountList = [];
//           $scope.cashbankpaymentModelData.bcAmountHdr=0.0;
//            $scope.cashbankpaymentModelData.tcAmountHdr=0.0;

     }
      }
     
   });
    
    
    $http.get('app/usermaster/getCompanyList?formCode=F0196').success(function(datas) {
        debugger;
        $scope.tempCompanyList = datas;
        $scope.companyList = datas;
        var foundItemDest = $filter('filter')($scope.companyList, { baseCompany:  1 })[0];
        $scope.cashbankpaymentModelData.companyName=foundItemDest.id;
        }).error(function(datas) {
    });
    
    $scope.pmtTypeGroup = {show: true,hide: false};    
    
    /** get Bank/Cash Account List and pmtTypeGroup show/hide with paymentType- bank/Cash **********************************/
    
    $scope.$watch('cashbankpaymentModelData.pmtType', function(newValue, oldValue) {
        debugger;
        if(newValue == "cash"){
            $scope.pmtTypeGroup.show=false;
            $scope.pmtTypeGroup.hide=true;
           // $scope.cashbankpaymentModelData.accountName='';
            $scope.getCashAccountList(newValue);
            $scope.bankAccountList = [];
            $scope.cashbankpaymentModelData.chequeNo='';
            $scope.cashbankpaymentModelData.chequeDate='';
//            $scope.cashbankpaymentModelData.bcAmountHdr=0.0;
//            $scope.cashbankpaymentModelData.tcAmountHdr=0.0;
            $scope.isCurrency=false;
        }else if(newValue == "bank"){
            $scope.isCurrency=true;
            $scope.pmtTypeGroup.show=true;
            $scope.pmtTypeGroup.hide=false;            
            $scope.cashbankpaymentModelData.accountName='';
            $scope.getBankAccountList(newValue);
            $scope.cashAccountList = [];
//            $scope.cashbankpaymentModelData.bcAmountHdr=0.0;
//            $scope.cashbankpaymentModelData.tcAmountHdr=0.0;
        }
    });
    
    
    
    $scope.$watch('cashbankpaymentModelData.companyName', function(newValue, oldValue) {
        debugger;
        if (newValue != '' && newValue != undefined) {
            $scope.company = newValue;
            $http.get('app/cashbankreceipt/getloggedcompany1?closingDate='+ $scope.cashbankpaymentModelData.cashbankPmtDate+"&company="+$scope.company).success(function(datas) {
                if(datas){
                    var res = $scope.cashbankpaymentModelData.cashbankPmtDate.split("/");
                    logger.logError("Account closed for year"+'\n'+ res[2]);
                    $scope.cashbankpaymentModelData.cashbankPmtDate = '';
                }
            })
            $http.get('app/commonUtility/getCompanyCurrency?CompanyCode='+newValue).success(function(datas) {
                $scope.companyCurrency=datas.currencyCode;
                }).error(function(datas) {
            }); 
        }
        
    });
    /**** Auto suggestion text box for Payment order *****/
    
   
    
    
    
    /****************** Bank / Cash Acct List *********** Dropdown in selectivity *******************/
    $scope.getBankAccountList = function(pmtType){
        $scope.dataList = ListService.getBankAcctList(pmtType);
        
        $scope.dataList.then(function(data){
            $scope.bankAccountList = data;
        });
    };
    $scope.getCashAccountList = function(pmtType){
        $scope.dataList = ListService.getCashAcctList(pmtType);
        $scope.dataList.then(function(data){
            $scope.cashAccountList = data;
        });
    };   
    
    $scope.$watch('cashbankpaymentModelData.currencyCode', function(newValue, oldValue) {
        debugger;
        if(newValue!=''&&newValue!=undefined){
            $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode='+newValue).success(function(data){
                if(data.success){
                    
                    $scope.cashbankpaymentModelData.fromCurrency=data.fromCurrency;
                    $scope.cashbankpaymentModelData.toCurrency=data.toCurrency;
                   
                    $http.get('app/commonUtility/getDatebasedExchangeRate?currencyCode='+newValue+'&invoicedate='+$scope.cashbankpaymentModelData.cashbankPmtDate).success(function(data) {
                    	 $scope.cashbankpaymentModelData.exchangeRate=data;
                }).error(function(data) {
                });
                }else{
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlExgRate='';
                }                
            }).error(function(data) {
            });
            
        }
    });
    
    
    $scope.$watch('cashbankpaymentModelData.accountName', function(newValue, oldValue, accountList) {
        debugger;
        console.log(accountList.cashbankpaymentModelData.pmtType);
        if(accountList.cashbankpaymentModelData.pmtType=='bank'){
            $scope.cashbankpaymentModelData.accountName = newValue;
            if(newValue!='' && newValue!=undefined){
                angular.forEach(accountList.bankAccountList, function (row, key) {
                    debugger;
                    if(newValue==row.id){
                        $scope.cashbankpaymentModelData.currencyCode = row.currencyCode;
                        $http.get('app/commonUtility/getDefaultExchangeRate?currencyCode='+$scope.cashbankpaymentModelData.currencyCode).success(function(data) {
                            debugger;
                            $scope.cashbankpaymentModelData.exchangeRate=data;
                            
                            var bcAmount = (($scope.cashbankpaymentModelData.tcAmountHdr) /  ($scope.cashbankpaymentModelData.exchangeRate));
                            //console.log("BC Amout" +bcamount);
                            $scope.cashbankpaymentModelData.bcAmountHdr = parseFloat(bcAmount).toFixed(2);
                            
                        }).error(function(data) {
                        });
                    }
                 });
                
            }else{
                $scope.cashbankpaymentModelData.currencyCode = "";
                $scope.cashbankpaymentModelData.exchangeRate = 0.0;
            }
        }else if(accountList.cashbankpaymentModelData.pmtType=='cash'){
            $scope.cashbankpaymentModelData.accountName = newValue;
            
            if(newValue!='' && newValue!=undefined){
                angular.forEach(accountList.cashAccountList, function (row, key) {
                    debugger;
                    if(newValue== row.id){
                        $scope.cashbankpaymentModelData.currencyCode = row.currencyCode;
                        $http.get('app/commonUtility/getDefaultExchangeRate?currencyCode='+ $scope.cashbankpaymentModelData.currencyCode).success(function(data) {
                            debugger;
                            $scope.cashbankpaymentModelData.exchangeRate=data;
                        }).error(function(data) {
                        });
                    }
                 });
            }else{
                $scope.cashbankpaymentModelData.currencyCode = "";
                $scope.cashbankpaymentModelData.exchangeRate = 0.0;
            }
        }
        
    });
    
    $('#cashbankPmt_Date').datetimepicker({
        minDate: "01/01/2016",
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    $('#cheque_Date').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    var today = new Date();
    var dd = today.getDate();
    var mm = today.getMonth() + 1;

    var yyyy = today.getFullYear();
    if (dd < 10) { dd = '0' + dd }
    if (mm < 10) { mm = '0' + mm }
    var today = dd + '/' + mm + '/' + yyyy;
    $scope.cashbankpaymentModelData.cashbankPmtDate = today;
    $scope.cashbankpaymentModelData.chequeDate = today;
    
    /*$scope.checkDatesCL = function(cashbankPmtDate){
        var res = $scope.cashbankpaymentModelData.cashbankPmtDate.split("/");
        $http.get('app/cashbankreceipt/getloggedcompany?closingDate='+$scope.cashbankpaymentModelData.cashbankPmtDate).success(function(datas) {
            if(datas){
                logger.logError("Account closed for year "+ res[2]);
                $scope.cashbankpaymentModelData.cashbankPmtDate = today;
            }
        })
    }*/
    
    $scope.$watch('cashbankpaymentModelData.cashbankPmtDate', function(value, oldValue) {
        if (value != '' && value != undefined) {
            var res = value.split("/");
             if($scope.cashbankpaymentModelData.companyName!=null && $scope.cashbankpaymentModelData.companyName!='' && $scope.cashbankpaymentModelData.companyName!=undefined){
                    $http.get('app/cashbankreceipt/getloggedcompany1?closingDate='+ $scope.cashbankpaymentModelData.cashbankPmtDate+"&company="+$scope.cashbankpaymentModelData.companyName).success(function(datas) {
                        if(datas){
                            var res =$scope.cashbankpaymentModelData.cashbankPmtDate.split("/");
                            logger.logError("Account closed for year"+'\n'+ res[2]);
                            $scope.cashbankpaymentModelData.cashbankPmtDate = today;
                        }else{
                            
                           /* let today = new Date();
                            let fiveDaysAgo = new Date(today);
                            fiveDaysAgo.setDate(today.getDate() - 0);
              
                            
                            const formatDate = (date) => {
                                let day = String(date.getDate()).padStart(2, '0');
                                let month = String(date.getMonth() + 1).padStart(2, '0');
                                let year = date.getFullYear();
                                return `${day}/${month}/${year}`;
                              };
                              
                              let todayFormatted = formatDate(today);
                              let fiveDaysAgoFormatted = formatDate(fiveDaysAgo);
                            
                            
                         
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
                            
                              var date1 = stringToDate($scope.cashbankpaymentModelData.cashbankPmtDate, "dd/MM/yyyy", "/");
                              var date2 = stringToDate(fiveDaysAgoFormatted, "dd/MM/yyyy", "/");
                              
                              
                            
                       if(date1<date2 || date1>date2){
                           logger.logError("System will not allow backdated entry.");
                           $scope.cashbankpaymentModelData.cashbankPmtDate='';
                       }*/
                            
                            
                            
                            var resd =$scope.cashbankpaymentModelData.cashbankPmtDate;
                            var res =$scope.cashbankpaymentModelData.cashbankPmtDate.split("/");
                            var year = (new Date).getFullYear();
                            if(res[2]>year){
                                logger.logError("System will not allow to post future year of entry"+'\n'+resd+". Please select current year's date.");
                                $scope.cashbankpaymentModelData.cashbankPmtDate = oldValue;
                            }
                        }
                    })
                }else{
                    $http.get('app/cashbankreceipt/getloggedcompany?closingDate='+value).success(function(datas) {
                        if(datas){
                            logger.logError("Account closed for year"+'\n'+ res[2]);
                            $scope.cashbankpaymentModelData.cashbankPmtDate = today;
                        }
                    })
                } 
            }
     });

    /**
     * bc to tc Amount Calculation on header
     */
    $scope.bcToTcHdrAmtCalculation= function(bcamount){
        if(bcamount!=undefined && bcamount!=0 && bcamount!=''){
            if($scope.cashbankpaymentModelData.tcAmountHdr!=undefined && $scope.cashbankpaymentModelData.tcAmountHdr!=0 && $scope.cashbankpaymentModelData.tcAmountHdr!=""){
                var tcAmt = Number(parseFloat($scope.cashbankpaymentModelData.tcAmountHdr) /(parseFloat(bcamount)));
                $scope.cashbankpaymentModelData.exchangeRate = parseFloat($scope.checkIsNaN(tcAmt)).toFixed(3);
            }
        else if($scope.cashbankpaymentModelData.exchangeRate!=undefined && $scope.cashbankpaymentModelData.exchangeRate!=0 && $scope.cashbankpaymentModelData.exchangeRate!=""){
                var tcAmt = Number((parseFloat(bcamount) * $scope.cashbankpaymentModelData.exchangeRate));
                $scope.cashbankpaymentModelData.tcAmountHdr = parseFloat($scope.checkIsNaN(tcAmt)).toFixed(2);
            }else{
                $scope.cashbankpaymentModelData.exchangeRate=1;
                var bcAmt =Number((parseFloat(bcamount) * $scope.cashbankpaymentModelData.exchangeRate));
                $scope.cashbankpaymentModelData.tcAmountHdr = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            }
        }
       
    }
    /**
     * tc to bc Amount Calculation on header
     */
    $scope.tcToBcHdrAmtCalculation= function(tcAmount){
        debugger;
        if(tcAmount!=undefined && tcAmount!=0 && tcAmount!=''){
            if($scope.cashbankpaymentModelData.exchangeRate!=undefined 
                    && $scope.cashbankpaymentModelData.exchangeRate!=0 && $scope.cashbankpaymentModelData.exchangeRate!=""){
                var bcAmt = Number((parseFloat(tcAmount) / $scope.cashbankpaymentModelData.exchangeRate));
                $scope.cashbankpaymentModelData.bcAmountHdr = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            }else{
                $scope.cashbankpaymentModelData.exchangeRate=1;
                var bcAmt = Number((parseFloat(tcAmount) / $scope.cashbankpaymentModelData.exchangeRate));
                $scope.cashbankpaymentModelData.bcAmountHdr = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            }
        }
      
    }
    $scope.checkIsNaN = function(value){
        if(isNaN(value))
            value = 0
            
        return value;
    }
     
    /**
     * Calculate bc and tc amount with Exchange Rate
     */
    $scope.exchageratehdr=function(excahgerate){
        debugger;
        if(excahgerate>0){
            if(parseFloat(excahgerate) < $scope.cashbankpaymentModelData.fromCurrency || parseFloat(excahgerate) > $scope.cashbankpaymentModelData.toCurrency){
                logger.logError("Please Enter Exchange Rate Between "+$scope.cashbankpaymentModelData.fromCurrency+" and "+
                        $scope.cashbankpaymentModelData.toCurrency);       
                //$scope.cashbankpaymentModelData.exchangeRate=0;
            }else{
               /* if(isNaN(parseFloat( $scope.cashbankpaymentModelData.tcAmountHdr, 10))){
                    debugger;
                    if(isNaN(parseFloat($scope.cashbankpaymentModelData.bcAmountHdr, 10))){
                        var bcAmt = Math.floor(((isNaN(parseFloat( $scope.cashbankpaymentModelData.tcAmountHdr, 10))?0: $scope.cashbankpaymentModelData.tcAmountHdr) / parseFloat(excahgerate))*100)/100;
                        var tcAmt = Math.floor(((isNaN(parseFloat($scope.cashbankpaymentModelData.bcAmountHdr, 10))?0:$scope.cashbankpaymentModelData.bcAmountHdr) * parseFloat(excahgerate))*100)/100;
                        
                        $scope.cashbankpaymentModelData.tcAmountHdr = parseFloat(tcAmt).toFixed(2);
                        $scope.cashbankpaymentModelData.bcAmountHdr = parseFloat(bcAmt).toFixed(2);
                    }else{*/
                        var tcAmt = Math.floor(((isNaN(parseFloat($scope.cashbankpaymentModelData.bcAmountHdr, 10))?0:$scope.cashbankpaymentModelData.bcAmountHdr) * parseFloat(excahgerate))*100)/100;
                        $scope.cashbankpaymentModelData.tcAmountHdr = parseFloat(tcAmt).toFixed(2);
//                    }
//                }
//                else {
//                    var bcAmt = Math.floor(((isNaN(parseFloat( $scope.cashbankpaymentModelData.tcAmountHdr, 10))?0: $scope.cashbankpaymentModelData.tcAmountHdr) / parseFloat(excahgerate))*100)/100;
//                    $scope.cashbankpaymentModelData.bcAmountHdr = parseFloat(bcAmt).toFixed(2);
//                } 
            }
        }else{
          //  $scope.cashbankpaymentModelData.bcAmountHdr = parseFloat(0).toFixed(2);
        }
        
     }
    
  
    $http.get('app/purchaseinvoice/getAccountListBP').success(function(datas) {
        $scope.cbpdtlAcctHeadList = datas;
        }).error(function(datas) {
            $scope.cbpdtlAcctHeadList = [];
    });
   
    $http.get('app/exchangerate/getCurrencyList').success(function(datas) {
        
        $scope.currencyList = datas.currencyList;
        }).error(function(datas) {
            $scope.currencyList = [];
    });

    
  
         
    $scope.loadCbpTable = function() {
        debugger;                
        var cbptable = {};
        cbptable = {
                siNo: 1,select : '', cbpdtlSubgroupCode:'', cbpdtlAccountHead : '', cbdtlsubAccountCode:'',
              cbpdtlPmtOrderNo : '',  cbpdtlCurrencyCode :'', cbpdtlExgRate: '',fromCurrency:0.0, toCurrency:0.0, 
              cbpDtlBcAmount : '', cbpDtlTcAmount : '',
              voyageCode : '',
              vesselCode : '',
              sectorCode : '',
              employeeCode :'',
              portCode :'',
              portSequence :'',
              departmentCode :'',
              agentCode :'',
              countryCode :'',
              customerCode:'',
              supplierCode:'',
              designationCode:'',
              costCenter :'',
              companyCode:'',
              quantityGO:'',
              quantityFO:'',
              assetCode:'',
              fromDate:'',
              toDate:'',
              isVoyage :false,
              isVessel :false,
              isService:false,
              isEmployee:false,
              isPort:false,
              isDepartment:false,
              isAgent:false,
              isLocation:false,
              isCustomer:false,
              isSupplier:false,
              isDesignation:false,
              isCostCenter:false,
              isCompany:false,
              isQuantityGO:false,
              isQuantityFO:false,
              isPortSequence:false,
              isFromDate:false,
              isToDate:false,
              isJvType:false,
              isSubAccountCode:false,
              attributeList :[],
              pmtOrderNoList:[]

          };
          debugger;
          
          var today = new Date();
          var dd = today.getDate();
          var mm = today.getMonth() + 1;

          var yyyy = today.getFullYear();
          if (dd < 10) { dd = '0' + dd }
          if (mm < 10) { mm = '0' + mm }
          var today = dd + '/' + mm + '/' + yyyy;
          cbptable.fromDate = today;
          cbptable.toDate = today;

          $scope.cashbankpaymentModelData.cbptables.push(cbptable);
             
        }
        
        //add Row
        $scope.addCBPmtRow = function(tables) {
          var len = tables.length;
          var table = {
                  select : '', cbpdtlSubgroupCode:'', cbpdtlAccountHead : '', cbdtlsubAccountCode
                  :'',cbpdtlPmtOrderNo : '',  cbpdtlCurrencyCode :'', cbpdtlExgRate: '',fromCurrency:0.0, toCurrency:0.0, 
                  cbpDtlBcAmount : '', cbpDtlTcAmount : '',
                  voyageCode : '',
                  vesselCode : '',
                  sectorCode : '',
                  employeeCode :'',
                  portCode :'',
                  portSequence :'',
                  departmentCode :'',
                  agentCode :'',
                  countryCode :'',
                  customerCode:'',
                  supplierCode:'',
                  designationCode:'',
                  costCenter :'',
                  companyCode:$scope.cashbankpaymentModelData.companyName,
                  quantityGO:'',
                  quantityFO:'',
                  assetCode:'',
                  fromDate:'',
                  toDate:'',
                  isVoyage :false,
                  isVessel :false,
                  isService:false,
                  isEmployee:false,
                  isPort:false,
                  isDepartment:false,
                  isAgent:false,
                  isLocation:false,
                  isCustomer:false,
                  isSupplier:false,
                  isDesignation:false,
                  isCostCenter:false,
                  isCompany:false,
                  isQuantityGO:false,
                  isQuantityFO:false,
                  isPortSequence:false,
                  isFromDate:false,
                  isToDate:false,
                  isSubAccountCode:false,
                  isJvType :false,
                  attributeList :[],
                  pmtOrderNoList:[]
    
              };
          
      
          var today = new Date();
          var dd = today.getDate();
          var mm = today.getMonth() + 1;

          var yyyy = today.getFullYear();
          if (dd < 10) { dd = '0' + dd }
          if (mm < 10) { mm = '0' + mm }
          var today = dd + '/' + mm + '/' + yyyy;
          tables.fromDate = today;
          tables.toDate = today;
          table.siNo = len+1;
          tables.push(table);
          debugger;
        };

        //remove Row
        $scope.removeCBPmtRow = function(table) {
            debugger;
            $scope.tablerow = [];
            angular.forEach(table, function(row, index) {
                var check = row.select;// $('#section' + index + ':checked').val();
                console.log(index);
                if (check == undefined || check == "") {
                    $scope.tablerow.push(row);
                }
            });
            //table.cbpTblRow = $scope.tablerow;
            $scope.cashbankpaymentModelData.cbptables = $scope.tablerow;
            $scope.totalAmountCalculation();
        };
        
        $scope.loadCbpTable();
            	
   	 $scope.$watch('cashbankpaymentModelData.companyName', function (newVal) {
   	        if (newVal) {
   	            angular.forEach($scope.cashbankpaymentModelData.cbptables, function (row) {
   	                if (!row.companyCode) {
   	                    row.companyCode = newVal;
   	                }
   	            });
   	        }
   	    });

       
    // account attributes implememtation
    $scope.getDropdownValues = function(){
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
    $http.get('app/jvTariff/getJvPartner').success(function(datas) {
        $scope.jvtypeList = datas.lJvTariffBean;
    }).error(function(data) {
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
    
    }
    $scope.getDropdownValues();
    
    // account attribute impl ends
        
        
    /**
     * bc to tc Amount Calculation on Detail Table
     */
    $scope.bcToTcAmountCalculation = function(bcAmount,trIndex,row){
        if(bcAmount!=undefined && bcAmount!=0 && bcAmount!=''){
            if(row.cbpDtlTcAmount!=undefined && row.cbpDtlTcAmount!=0 && row.cbpDtlTcAmount!=""){
                var cbpDtlTcAmount = Number((parseFloat(row.cbpDtlTcAmount)/parseFloat(bcAmount)));
                row.cbpdtlExgRate = parseFloat($scope.checkIsNaN(cbpDtlTcAmount)).toFixed(3);
                $scope.totalAmountCalculation();
            }
            else if(row.cbpdtlExgRate!=undefined && row.cbpdtlExgRate!=0 && row.cbpdtlExgRate!=""){
                var cbpDtlTcAmount = Number((parseFloat(bcAmount) * row.cbpdtlExgRate));
                row.cbpDtlTcAmount = parseFloat($scope.checkIsNaN(cbpDtlTcAmount)).toFixed(3);
                $scope.totalAmountCalculation();
            }else{
                $scope.cashbankpaymentModelData.cbpdtlExgRate=1;
                var bcAmt = Number((parseFloat(bcAmount) * row.cbpdtlExgRate));
                row.cbpDtlTcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(3);
                $scope.totalAmountCalculation();
            }
        }
       
    }
    
    /**
     * tc to bc Amount Calculation on Detail Table
     */
    
    $scope.tcToBcAmountCalculation = function(tcAmount,trIndex,row){
        //row.cbpDtlTcAmount =parseFloat(tcAmount);
        if(row.cbpdtlExgRate!=0 && row.cbpdtlExgRate!=""){
            if(row.cbpdtlExgRate ==1){
                var bcAmt = tcAmount;
                row.cbpDtlBcAmount = parseFloat(bcAmt).toFixed(2);
                $scope.totalAmountCalculation();
            }else{
                //var bcAmt = Math.floor((parseFloat(tcAmount) / row.cbpdtlExgRate)*100)/100;
                var bcAmt = Number(parseFloat(tcAmount) / row.cbpdtlExgRate);
                row.cbpDtlBcAmount = parseFloat(bcAmt).toFixed(2);
                $scope.totalAmountCalculation();
            }
           
        }
        else{
            row.cbpdtlExgRate=1.0;
            
            //var bcAmt  = Math.floor((parseFloat(tcAmount) / row.cbpdtlExgRate)*100/100);
            var bcAmt = Number(parseFloat(tcAmount) / row.cbpdtlExgRate);
            row.cbpDtlBcAmount = parseFloat(bcAmt).toFixed(2);
            $scope.totalAmountCalculation();
        }
    }
    
    $scope.amountCalculationexchange= function(exchagerate,index,row){
        if(exchagerate>0){
            if(parseFloat(exchagerate) < row.fromCurrency || parseFloat(exchagerate) > row.toCurrency){
                logger.logError("Please Enter Exchange Rate Between "+row.fromCurrency+" and "+
                        row.toCurrency);       
                row.exgRate=0;
            }else
                if(isNaN(parseFloat(row.cbpDtlTcAmount, 10))){
                    if(isNaN(parseFloat(row.cbpDtlBcAmount, 10))){
                        var bcAmt = Math.floor(((isNaN(parseFloat(row.cbpDtlTcAmount, 10))?0:row.cbpDtlTcAmount) / parseFloat(exchagerate))*100)/100;
                        var tcAmt =  Math.floor(((isNaN(parseFloat(row.cbpDtlBcAmount, 10))?0:row.cbpDtlBcAmount) * parseFloat(exchagerate))*100)/100;
                        
                        row.cbpDtlBcAmount = parseFloat(bcAmt).toFixed(2);
                        row.cbpDtlTcAmount = parseFloat(tcAmt).toFixed(2);
                    }else{
                        var tcAmt =  Math.floor(((isNaN(parseFloat(row.cbpDtlBcAmount, 10))?0:row.cbpDtlBcAmount) * parseFloat(exchagerate))*100)/100;
                        row.cbpDtlTcAmount = parseFloat(tcAmt).toFixed(2);
                    }
                }else {
                    var bcAmt = Math.floor(((isNaN(parseFloat(row.cbpDtlTcAmount, 10))?0:row.cbpDtlTcAmount) / parseFloat(exchagerate))*100)/100;
                    row.cbpDtlBcAmount = parseFloat(bcAmt).toFixed(2);
                }
         
            $scope.totalAmountCalculation();
        }else{
            row.cbpDtlBcAmount = 0;
            $scope.totalAmountCalculation();
        }
        
    }
 
    $scope.totalAmountCalculation= function(){
        debugger;
        var cbpDtlRowDatas = $scope.cashbankpaymentModelData.cbptables;
        var bcAmt=0,tcAmt=0,localAmt=0;
        angular.forEach(cbpDtlRowDatas, function (item, key) {
            var cbpTblRowData = cbpDtlRowDatas[key];
            
               bcAmt = bcAmt+parseFloat(item.cbpDtlBcAmount);
               tcAmt = tcAmt+parseFloat(item.cbpDtlTcAmount);
               localAmt = localAmt+parseFloat(item.localAmount);
               
               $scope.cbpmtDtlTotalAmt.totalBCAmount=bcAmt;
               $scope.cbpmtDtlTotalAmt.totalTCAmount=tcAmt;
               $scope.cbpmtDtlTotalAmt.totallocalAmount=localAmt;

         });
        
        $scope.cbpmtDtlTotalAmt.totalBCAmount=$scope.cbpmtDtlTotalAmt.totalBCAmount.toFixed(2);
        $scope.cbpmtDtlTotalAmt.totalTCAmount=$scope.cbpmtDtlTotalAmt.totalTCAmount.toFixed(2);
        $scope.cbpmtDtlTotalAmt.totallocalAmount=$scope.cbpmtDtlTotalAmt.totallocalAmount.toFixed(2);

    }

   

    
    //Draft Edit
    
    $scope.isEdit1 = false;
    var docNo=$stateParams.docNo;
    if(docNo == undefined || docNo == null || docNo ==""){
        $scope.draft = false;
    }else{
        $http.get('app/cashbankPayment/getVatPayment?voucherNo='+docNo).success(function(data) {
            debugger;
            $scope.isEdit1 = true;
            $scope.cashbankpaymentModelData =data;
            console.log($scope.cashbankpaymentModelData);
            if($scope.cashbankpaymentModelData.pmtType == "B"){
                $scope.pmtTypeGroup.show=false;
                $scope.pmtTypeGroup.hide=true;
                $scope.cashbankpaymentModelData.pmtType = "bank";
                $scope.cashAccountList =[];
                $scope.bankAccountList =data.lBankList;
                $scope.cashbankpaymentModelData.accountName=data.accountName;
                $scope.cashbankpaymentModelData.files=data.files;
                $scope.isCurrency=false;
            }
            else{
                $scope.cashbankpaymentModelData.pmtType = "cash";
                $scope.isCurrency=true;
                $scope.pmtTypeGroup.show=true;
                $scope.pmtTypeGroup.hide=false; 
                $scope.bankAccountList =[];
                $scope.cashAccountList =data.lBankList;
                $scope.cashbankpaymentModelData.accountName=data.accountName;
                $scope.cashbankpaymentModelData.tcAmountHdr=data.tcAmountHdr;
                $scope.cashbankpaymentModelData.bcAmountHdr=data.bcAmountHdr;
                $scope.cashbankpaymentModelData.files=data.files;
            }
            
            $scope.totalAmountCalculation();
        }).error(function(data) {
        });
    }
    
    $scope.submit = function(cashbankpaymentForm){
        if (new validationService().checkFormValidity($scope.cashbankpaymentForm)) {
            $scope.save();
        } else {
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.cashbankpaymentForm.$validationSummary), 5500, 'trustedHtml');
        }
    };

    
    /**
     * validate Exchange Rate on Save
     */
    $scope.logValidExgRateErrorMessage = "";
    
    $scope.validateExchangeRate = function(cashbankpaymentModelData){
        debugger;
        var HdrLogErrMessage="",DtlLogErrMessage = "",loggerMsg="", isFlag=true;
        if(parseFloat(cashbankpaymentModelData.exchangeRate) < cashbankpaymentModelData.fromCurrency 
                || parseFloat(cashbankpaymentModelData.exchangeRate) > cashbankpaymentModelData.toCurrency){
            HdrLogErrMessage="Header: Please Enter Exchange Rate Between "+cashbankpaymentModelData.fromCurrency+" and "+
            cashbankpaymentModelData.toCurrency+"<br><br>";      
           // cashbankpaymentModelData.exchangeRate=0;
            isFlag = false;
          
        }
        var cbrLength= cashbankpaymentModelData.cbptables.length;
        if(cbrLength>0){
            angular.forEach(cashbankpaymentModelData.cbptables,function(row,index){
            
                if(parseFloat(row.cbpdtlExgRate) < row.fromCurrency 
                        || parseFloat(row.cbpdtlExgRate) > row.toCurrency){
                    if(DtlLogErrMessage==""){
                        DtlLogErrMessage = "Row "+row.siNo+" : Please Enter Exchange Rate Between "+row.fromCurrency+" and "+
                        row.toCurrency+"<br>";      
               
                        //row.cbpdtlExgRate=0;
                        
                    }else{
                        DtlLogErrMessage += "Row "+row.siNo+" : Please Enter Exchange Rate Between "+row.fromCurrency+" and "+
                        row.toCurrency;
                        
                        //row.cbpdtlExgRate=0;                           
                    }                       
                }
            });   
            loggerMsg = HdrLogErrMessage+DtlLogErrMessage;
            if(loggerMsg !=""){
                isFlag = false;
                $scope.logValidExgRateErrorMessage = loggerMsg;                   
            }                   
        }         
       
        
        return isFlag;
    }
    
    $scope.save = function(){
       // $scope.cashbankpaymentModelData.cashbankPmtDate =  $("#txtCashbankPmtDate").val();
        var locakedclosevoyage=false;
        if($scope.cashbankpaymentModelData.bankMode=='CHEQUE' && $scope.cashbankpaymentModelData.pmtType=='bank'){
         
        	if (!$scope.cashbankpaymentModelData.chequeNo) {
            logger.logError("Cheque No is Required");
            return;
           }
        if (!$scope.cashbankpaymentModelData.chequeDate) {
            logger.logError("Cheque Date is Required");
            return;
        }
        
        }
          
        
        
        
    	if($scope.cashbankpaymentModelData.lockedvoyages==true && parseFloat($scope.cbpmtDtlTotalAmt.totalBCAmount)>500){
    		locakedclosevoyage=true;
    	}
        $scope.cashbankpaymentModelData.chequeDate =  $("#txtChequeDate").val();
        var isExgRateValid = $scope.validateExchangeRate($scope.cashbankpaymentModelData);
        if(!locakedclosevoyage){
        if (parseFloat($scope.cbpmtDtlTotalAmt.totalBCAmount) !=0 && parseFloat($scope.cashbankpaymentModelData.bcAmountHdr) !=0){
        if(isExgRateValid){
//            if(($scope.cbpmtDtlTotalAmt.totalBCAmount==$scope.cashbankpaymentModelData.bcAmountHdr)){
//          if( parseFloat($scope.objCBReceipt.bcAmountHdr) == parseFloat($scope.cbRcptDtlTotalAmt.totalBCAmount)){
          
            if( parseFloat($scope.cbpmtDtlTotalAmt.totalBCAmount) == parseFloat($scope.cashbankpaymentModelData.bcAmountHdr)){
            if($scope.edit==false){
                $http.post('app/cashbankPayment/save', $scope.cashbankpaymentModelData).success(function(result) {
                    console.log("result:::::::app/cashbankPayment/save:::::::::::");
                    debugger;
                    if(result.success) {
                        result.code = result.lCashbankpaymentBean[0].cbVoucherNo;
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
                                        $location.path("/transaction/cashbankpaymenthdr/list");
                                    }
                                });
                            });

                        }
                        
                        logger.logSuccess("Saved successfully!");
                        $location.path('/transaction/cashbankpaymenthdr/list');
                        
                        var voucherNo=result.lCashbankpaymentBean[0].cbVoucherNo;
                        $timeout(function() {
                            var url = 'app/cashbankPayment/print?cbVoucherNo=' + voucherNo;
                            var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                            wnd.print();   
                        }, 1000);
                    } else {
                        if(result.lCashbankpaymentBean[0].sErrorMessage !=''){
                            logger.logError(result.lCashbankpaymentBean[0].sErrorMessage);
                        }else{
                            logger.logError("Payment Code Already Exist!");
                        }                        
                    }
                }).error(function(result) {
                    console.log("data" + result);
                });
            }else{
                
                $http.post('app/cashbankPayment/update', $scope.cashbankpaymentModelData).success(function(result) {
                    
                    if(result) {
                        logger.logSuccess("Updated successfully!");
                        $location.path('/transaction/cashbankpaymenthdr/list');
                    } else {
                        logger.logError("Unable to Update.Please try again!..");
                    }
                }).error(function(result) {
                    console.log("data" + result);
                });
            }
            }else{
                logger.logError("Amount doesn't match!..");
            }
            
        }else{
            logger.logError($scope.logValidExgRateErrorMessage);
        }
            
        }else {
            logger.logError("Amount is not to be zero!..");
            $('#addBtn,#updateBtn').attr('disabled', false);
        }
    } else{
 	   logger.logError("The selected voyage is closed in the wpr. And the Total amount is above $500"); 
    }
    };
    
    
 
    /**
     * print payment voucher 
     */
    $scope.printPaymentVoucherDiv = function(voucherNo){
        var url = 'app/cashbankPayment/print?cbVoucherNo=' + voucherNo;
        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();   
     }
    
    $scope.cancel = function() {
		$state.go('app.finance.tax.vat.list');
    };
    
    
   
    $scope.showPaymentInvoicePopup=function(selectedIndex,rowData){
        if(rowData.cbdtlsubAccountCode == "" || rowData.cbdtlsubAccountCode ==undefined){
            logger.logError("please select Sub account code"); 
        }else{
            ngDialog.open({
                scope : $scope,
                template : 'views/finance/transaction/cashBankPaymentInvoiceDialog',
                controller : $controller('cashbankPaymentInvoiceDtlAddCtrl', {
                    $scope : $scope,
                    rowData:rowData,                                                                               
                    selectedRowId : selectedIndex
                }),
                className : 'ngdialog-theme-plain',
                showClose : false,
                closeByDocument : false,
                closeByEscape : false,
                preCloseCallback : $scope.getList
            });
        }
        
    }
    
    $scope.submitDraft = function(cashbankpaymentForm,cashbankpaymentModelData){
        if (new validationService().checkFormValidity($scope.cashbankpaymentForm,cashbankpaymentModelData)) {
            $scope.saveDraft();
        } else {
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.cashbankpaymentForm.$validationSummary), 5500, 'trustedHtml');
        }
    };
    
    $scope.saveDraft = function(){    
    	 var locakedclosevoyage=false;
    	  if($scope.cashbankpaymentModelData.bankMode=='CHEQUE' && $scope.cashbankpaymentModelData.pmtType=='bank'){
    	         
          	if (!$scope.cashbankpaymentModelData.chequeNo) {
              logger.logError("Cheque No is Required");
              return;
             }
          if (!$scope.cashbankpaymentModelData.chequeDate) {
              logger.logError("Cheque Date is Required");
              return;
          }
          
          }
     	if($scope.cashbankpaymentModelData.lockedvoyages==true && parseFloat($scope.cbpmtDtlTotalAmt.totalBCAmount)>500){
     		locakedclosevoyage=true;
     	}
    	
        /*if(!$scope.edit){*/
     	if(!locakedclosevoyage){
        if( parseFloat($scope.cbpmtDtlTotalAmt.totalBCAmount) == parseFloat($scope.cashbankpaymentModelData.bcAmountHdr)){
            $http.post('app/cashbankPayment/saveDraft', $scope.cashbankpaymentModelData).success(function(result) {
                if (result.success) {
                   
                    result.code = result.lCashbankpaymentBean[0].cbVoucherNo;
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
                                    $location.path("/transaction/cashbankpaymenthdr/list");
                                }
                            });
                        });

                    }
                    
                    logger.logSuccess("Cash Bank Payment draft successfully");
                    $location.path("/transaction/cashbankpaymenthdr/list");
                    
                    $('#addBtn,#updateBtn').attr('disabled',false);
                    
                    var voucherNo = result.lCashbankpaymentBean[0].cbVoucherNo;
                /*    $timeout(function() {
                        var url = 'app/cashbankreceipt/print?voucherNo=' + voucherNo;
                        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                        wnd.print();   
                    }, 1000);*/
                } else {
                    if(result.message !=''){
                        logger.logError(result.message);
                    }else{
                    logger.logError("Payment Code Already Exist");
                    $('#addBtn,#updateBtn').attr('disabled',false);
                    }
                }
  
             }).error(function(data) {
                 $('#addBtn,#updateBtn').attr('disabled',false);
                console.log(data);
             });
        }else{
            logger.logError("Amount doesn't match!..");
        }
     	}else{
     	   logger.logError("The selected voyage is closed in the wpr. And the Total amount is above $500"); 
        }
		   
       /* }else{
            $http.post('app/cashbankPayment/updateCashBankPaymentDataDraft', $scope.cashbankpaymentModelData).success(function(result) {
                if (result == false) {
                    $('#addBtn,#updateBtn').attr('disabled',false);
                    logger.logError("Receipt Code Already Exist");
                } else {
                    $('#addBtn,#updateBtn').attr('disabled',false);
                    logger.logSuccess("Updated successfully");
                    $location.path("/transaction/cashbankreceipt/list");
                }

             }).error(function(data) {
                console.log(data);
                $('#addBtn,#updateBtn').attr('disabled',false);
             });
        }*/



}
    
    $scope.$watch('cashbankpaymentModelData.cbptables', function(newRows) {

        newRows.forEach(function(row, index) {

            if (row.cbdtlsubAccountCode && index === 0 &&
                !$scope.cashbankpaymentModelData.paidTo) {

                var foundItem = $filter('filter')(
                		row.subAccountCodeList,
                    { id: row.cbdtlsubAccountCode }
                )[0];

                if (foundItem && foundItem.text) {
                    var spaidTo = foundItem.text.split('-')[1];
                    $scope.cashbankpaymentModelData.paidTo = spaidTo.trim();
                }
            }
        });

    }, true);


    
    $scope.isOwner = false;
    $scope.checkOwner = function(){
        $http.get('app/cashbankreceipt/checkOwnerUser').success(function(data) {
                console.log("owner")
                console.log(data)
                $scope.isOwner = data;
        });
    }
    $scope.checkOwner();
});
app.factory("ListService",function($http,$q,logger){
    var cbPaymentService = new Object();
    cbPaymentService.getPmtTypeList = function() {
        var typeData = $q.defer();
        var typeList = [ {
            "id" : "bank",
            "text" : "Bank"
          }, 
          {
            "id" : "cash",
            "text" : "Cash"
          }];
        typeData.resolve(typeList);
        return typeData.promise
    }
    
    cbPaymentService.getBankAcctList = function(pmtType){
        var bankAccountList = $q.defer();
        
        $http.get('app/cashbankPayment/getBankAcctList?paymentType='+pmtType).success(function(data) {
            console.log("data::::::::::::bankAccountList::getBankAcctList:::::::::");
            console.log(data);
            var acctList = [];
            
            angular.forEach(data, function (item, key) {
                var accObj = new Object();
                accObj.id = data[key].acctHeadCode;
                accObj.text = data[key].text;
                accObj.currencyCode = data[key].currencyCode;
                accObj.exchangeRate = data[key].exchangeRate;
                acctList.push(accObj);    
            });
            bankAccountList.resolve(acctList);            
        
        }).error(function(data) {
        
            bankAccountList.reject("Failed to get Bank Account List");
        
        });
        return bankAccountList.promise;
    }
    
    cbPaymentService.getCashAcctList = function(pmtType){
        var cashAccountList = $q.defer();
      
        $http.get('app/cashbankPayment/getBankAcctList?paymentType='+pmtType).success(function(data) {
           
            var acctList = [];
           
            angular.forEach(data, function (item, key) {
                var accObj = new Object();
                accObj.id = data[key].acctHeadCode;
                accObj.text = data[key].text;
                accObj.currencyCode = data[key].currencyCode;
                accObj.exchangeRate = data[key].exchangeRate;
                acctList.push(accObj);    
            });
            
            cashAccountList.resolve(acctList);
        
        }).error(function(data) {
        
            cashAccountList.reject("Failed to get Cash Account List");
        
        });
        return cashAccountList.promise;
    }
    
    cbPaymentService.getSubGroupListForDtl = function(){
        var cbpdtlSubGrpAcctList = $q.defer();
        $http.get('app/purchaseinvoice/getSubGroupList').success(function(datas) {
            cbpdtlSubGrpAcctList.resolve(datas);
        }).error(function(datas) {
            cbpdtlSubGrpAcctList.reject("Failed to get SubGroup List");
        });
        return cbpdtlSubGrpAcctList.promise;
    }
    cbPaymentService.getAccountListForDtl = function(){
        var cbpdtlAcctHeadList = $q.defer();
        $http.get('app/purchaseinvoice/getAccountListBP').success(function(datas) {
            
            var acctList = [];
            angular.forEach(datas, function (item, key) {
                var accObj = new Object();
                accObj.id = datas[key].accountHeadCode;
                accObj.text = datas[key].accountHeadName;                
                acctList.push(accObj);    
            });   
            
            cbpdtlAcctHeadList.resolve(acctList);
         }).error(function(datas) {
             cbpdtlAcctHeadList.reject("Failed to get Account List");
        });
        return cbpdtlAcctHeadList.promise;
    }
    
    cbPaymentService.getCurrencyListForDtl = function(){
        var cbpdtlCurrencyList = $q.defer();
        $http.get('app/exchangerate/getCurrencyList').success(function(datas) {
            cbpdtlCurrencyList.resolve(datas.currencyList);
        }).error(function(datas) {
            cbpdtlCurrencyList.reject("Failed to get Currency List");
        });
        return cbpdtlCurrencyList.promise;
    }
    return cbPaymentService;
});
app.controller('tableCtrlCP', function($scope,$http, $filter,logger,$timeout){    
    

    $scope.$watch('cashbankpaymentModelData.cbptables[trIndex].cbpdtlPmtOrderNo', function(newValue, oldValue) {
           if (newValue != '' && newValue != undefined) {
               debugger;
               if(newValue.includes("POR")){
               if(!$scope.isEdit1  ){
                   $http.get('app/cashbankPayment/validatePOR?porno='+newValue).success(function(data) {
                       if(data.success == false){
                       $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlPmtOrderNo='';
                       logger.logError(data.message);
                       }
                       }).error(function(data) {
                   });
           }
           }
           }
       });
    
    $scope.$watch('cashbankpaymentModelData.cbptables[trIndex].companyCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            if(!$scope.isEdit1)
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlAccountHead = '';
        }
    });
    
    $scope.$watch('cashbankpaymentModelData.cbptables[trIndex].cbpDtlBcAmount', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            
            	var amount = (parseFloat(newValue) || 0) * (parseFloat($scope.localCurrencyExRate) || 0);

                $scope.cashbankpaymentModelData.cbptables[$scope.$index].localAmount =  parseFloat(amount.toFixed(2));;
            $scope.totalAmountCalculation();
        }
    });
    
      $scope.$watch('cashbankpaymentModelData.cbptables[trIndex].companyCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
                $http.get('app/commonUtility/voyageListByCompany?company='+newValue).success(function(datas) {
                    $scope.voyageList = datas;
                    }).error(function(datas) {
                });
       
        }
    });
      
    //Voyage based PORT display //
      $scope.$watch('cashbankpaymentModelData.cbptables[trIndex].voyageCode', function(newValue, oldValue) {
          if(newValue!=undefined && newValue!=null && newValue!='' && newValue!='MISC.VOYAGES'){
              $http.post('app/commonUtility/getPortByVoyage?voyageId='+newValue).success(function(datas) {
                  $scope.portList = datas.portList;
              }); 
              
              $http.get('app/purchaseinvoice/getVoyagecheck?voyageCode='+newValue + '&accountcode='+$scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlAccountHead).success(function(datas) {
                  if(datas.success==true){
                  // logger.logError("The selected voyage("+newValue+") is closed("+datas.date+") in the wpr.");
    			  // $scope.cashbankpaymentModelData.cbptables[$scope.$index].voyageCode='';
                	  $scope.cashbankpaymentModelData.lockedvoyages=true;  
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

    $scope.$watch('cashbankpaymentModelData.cbptables[trIndex].voyageCode', function(newValue, oldValue) {
        debugger;
        if (newValue != '' && newValue != undefined) {
                $http.get('app/commonUtility/getVesselService?voyageCode='+newValue).success(function(datas) {
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].vesselCode=datas.vesselCode;
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].sectorCode=datas.sectorCode;
                    }).error(function(datas) {
                });
       
        }
    });
    
    $scope.$watch('cashbankpaymentModelData.cbptables[trIndex].cbdtlsubAccountCode', function(newValue, oldValue) {
    debugger;
    
    if (newValue != '' && newValue != undefined) {
        debugger;
            if($scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlAccountHead == '20010001' || $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlAccountHead=='10090017' ||
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlAccountHead=='10120001' || $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlAccountHead=='10040007' ||
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlAccountHead=='10070002' || $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlAccountHead=='10070002' ||
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlAccountHead=='20010002' || $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlAccountHead=='10070004' ||
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlAccountHead=='10040004'){
                $http.get('app/commonUtility/getSupplierCurrency?supplierCode='+newValue).success(function(data) {
                    if(data.success){
                        $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlCurrencyCode=data.currencyCode;
                        if(data.isAgent =='Y' && $scope.cashbankpaymentModelData.cbptables[$scope.$index].companyCode=='C0001' )
                            $scope.cashbankpaymentModelData.cbptables[$scope.$index].isCurrencyBlocked=false;
                        else
                            $scope.cashbankpaymentModelData.cbptables[$scope.$index].isCurrencyBlocked=false;
                    }else{
                        $scope.cashbankpaymentModelData.cbptables[$scope.$index].isCurrencyBlocked=false;
                    }
                }).error(function(data) {
                });
            }else{
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isCurrencyBlocked=false;
            }
    
        
        
        if($scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlAccountHead =='20010001'){
            $http.get('app/cashbankPayment/getPmtOrderNoList?supplierCode='+newValue).success(function(datas) {
                debugger;
                console.log(datas);
                if(datas.length>0){
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].pmtOrderNoList = datas;
                }
                else{
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].pmtOrderNoList = [];
                }
            }).error(function(data) {
            });
        }else if($scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlAccountHead =='10070002'){
            $http.get('app/cashbankPayment/getLPOList?supplierCode='+newValue).success(function(datas) {
                console.log(datas);
                if(datas.length>0){
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].pmtOrderNoList = datas;
                }
                else{
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].pmtOrderNoList = [];
                }
            }).error(function(data) {
            });
        }else{
            $scope.cashbankpaymentModelData.cbptables[$scope.$index].pmtOrderNoList = [];
            $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpDtlBcAmount=0.0;
            $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpDtlTcAmount=0.0;
            $scope.totalAmountCalculation();
        }
    }
   
    
});

/*$scope.$watch('cashbankpaymentModelData.cbptables[trIndex].cbpdtlPmtOrderNo', function(newValue, oldValue) {
    debugger;
    if (newValue != '' && newValue != undefined) {
        if($scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlAccountHead =='20010001'){
        angular.forEach($scope.cashbankpaymentModelData.cbptables[$scope.$index].pmtOrderNoList, function(row, rowindex) {
            if(row.id ==newValue)
            {
            $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpDtlBcAmount=row.pmtOrderAmount;
            $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpDtlTcAmount=(row.pmtOrderAmount*$scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlExgRate).toFixed(2);
            $scope.totalAmountCalculation();
            }
        });
        }else if($scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlAccountHead =='10070002'){
            $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpDtlBcAmount=0.0;
            $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpDtlTcAmount=0.0;
            $scope.totalAmountCalculation();
        }else{
            $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpDtlBcAmount=0.0;
            $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpDtlTcAmount=0.0;
            $scope.totalAmountCalculation();
        }
    }
   
});*/

$scope.$watch('cashbankpaymentModelData.cbptables[trIndex].cbpdtlAccountHead', function(newValue, oldValue) {
    debugger;
    if (newValue != '' && newValue != undefined) {
       /* var isFlag=true;
        var foundItemDest = $filter('filter')($scope.cashbankpaymentModelData.cbptables, { cbpdtlAccountHead:  newValue });
        if(foundItemDest.length>=2){
            isFlag = false;
        }
        if(isFlag){*/
        var subAcct = $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbdtlsubAccountCode;
        $scope.cashbankpaymentModelData.cbptables[$scope.$index].isCurrencyBlocked=false;
        $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbdtlsubAccountCode = '';
//        $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpDtlTcAmount = 0;
//        $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpDtlBcAmount = 0;
            if(newValue == '10080001'){
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].accounttype=response.accountType;
                   // if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }else{
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isSubAccountCode =true;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbdtlsubAccountCode = subAcct;
                $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCP').success(function(datas) {
                    debugger;
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].isTradeCreditors=false;
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                });
                    }
                });
            }     
            else  if( newValue == '20020002'){
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].accounttype=response.accountType;
                    //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }else{
                        
                    
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isSubAccountCode =true;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isSubAccountCodeMAN =true;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbdtlsubAccountCode = subAcct;

                $http.get('app/commonUtility/getSubAccountCodeListTradeDebtors').success(function(datas) {
                    debugger;
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                });
                    }
                });
            }
            
            else  if(newValue == '20010001' || newValue == '10090017' || newValue == '10040007' || newValue =='10040008' || newValue=='10070002' || newValue=='10120001' || newValue=='10070004' || newValue=='10040004')
            {
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                	
                	if(newValue == '20010001' ){
                        $scope.cashbankpaymentModelData.cbptables[$scope.$index].isTradeCreditors=true;
                	}
                	
                	
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].accounttype=response.accountType;
                    //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }else{
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isSubAccountCode =true;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isSubAccountCodeMAN =true;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbdtlsubAccountCode = subAcct;
                $http.get('app/commonUtility/getonlySupplier').success(function(datas) {
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                }); 
                    }
                });
            }
            
            
            else if(newValue =='20020006'){ 
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].accounttype=response.accountType;
                    //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode = false;
                        
                    }else{
                        $scope.cashbankpaymentModelData.cbptables[$scope.$index].isSubAccountCode =true;
                        $scope.cashbankpaymentModelData.cbptables[$scope.$index].isSubAccountCodeMAN =true;
                        $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbdtlsubAccountCode = subAcct;
                        $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR1').success(function(datas) {
                  
                        $scope.cashbankpaymentModelData.cbptables[$scope.$index].subAccountCodeList = datas; 
                        
                });
            }
                    
                });
            }
            
            /*else  if(newValue == '20010001' || newValue == '10090017' || newValue == '10040007' || newValue =='10040008'){
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isSubAccountCode =true;
                $http.get('app/commonUtility/getonlySupplier').success(function(datas) {
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                });                                              
            }*//*else if( newValue=='10070002' || newValue=='10120001' || newValue=='10070004'|| newValue == '20020002'){
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isSubAccountCode =true;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbdtlsubAccountCode = subAcct;
                $http.get('app/commonUtility/getSubAccountCodeListTradeCreditors').success(function(datas) {
                    if(newValue=='10070002')
                        $scope.cashbankpaymentModelData.cbptables[$scope.$index].isTradeCreditors=false;
                    else if(newValue == '20010001')
                        $scope.cashbankpaymentModelData.cbptables[$scope.$index].isTradeCreditors=false;
                    
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                });   
            }*/else if(newValue == '10070001'){
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].accounttype=response.accountType;
                    //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }else{
                if($scope.cashbankpaymentModelData.cbptables[$scope.$index].companyCode == 'C0003')
                    $scope.currencyList = [{id:'SGD',text:'SGD'}];
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isSubAccountCode =true;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isSubAccountCodeMAN =true;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbdtlsubAccountCode = subAcct;
                $http.get("app/commonUtility/getStaffListForAdvances?companyCode="+$scope.cashbankpaymentModelData.cbptables[$scope.$index].companyCode ).success(function(datas) {
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].isTradeCreditors=false;
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                });  
                    }
                });
            }
            
            else if(newValue == '20010004'){
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].accounttype=response.accountType;
                    //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }else{
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isSubAccountCode =true;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbdtlsubAccountCode = subAcct;
                $http.get('app/commonUtility/getJvPartnerAccount').success(function(datas) {
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].isTradeCreditors=false;
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                });   
                    }
                });
            }else if(newValue == '10040004'){
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].accounttype=response.accountType;
                    //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }else{
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isSubAccountCode =true;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbdtlsubAccountCode = subAcct;
                $scope.subAccountCodeList = [];
                $http.get('app/commonUtility/getVendorList').success(function(datas) {
                    console.log("sub acct 5")
                      console.log(datas)
                      $scope.cashbankpaymentModelData.cbptables[$scope.$index].isTradeCreditors=false;
                      $scope.cashbankpaymentModelData.cbptables[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                });   
                    }
                });
            }else if(newValue == '20010002'){
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].accounttype=response.accountType;
                    //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }else{
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isSubAccountCode =true;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbdtlsubAccountCode = subAcct;
                $http.get('app/commonUtility/getAgentList').success(function(datas) {
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].isTradeCreditors=false;
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                });
                    }
                });
            }
		else if (newValue == '20050015') {
			$http.get("app/purchaseinvoice/getaccounttype?accountType=" + newValue).success(function(response) {
				$scope.cashbankpaymentModelData.cbptables[$scope.$index].accounttype = response.accountType;
				
				$scope.cashbankpaymentModelData.cbptables[$scope.$index].isSubAccountCode = true;
					$scope.cashbankpaymentModelData.cbptables[$scope.$index].isSubAccountCodeCHA = true;

					$http.get('app/commonUtility/getonlypayerForJV').success(function(datas) {
						$scope.cashbankpaymentModelData.cbptables[$scope.$index].subAccountCodeList = datas;
					}).error(function(datas) {
					});
				
			});


		}
	
            
            else if(newValue == '10050001' ||newValue == '10050002' || newValue == '50020002' || newValue == '50020001'){
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].accounttype=response.accountType;
                    //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }else{
                
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isSubAccountCode =true;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isSubAccountCodeMAN =true;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbdtlsubAccountCode = subAcct;

                $http.get('app/commonUtility/getVessel').success(function(datas) {
                   
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                });
                    }
                });
            }else{
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isTradeCreditors=false;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].subAccountCodeList=[];
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isSubAccountCode =false;
            }
            
            if(newValue.substring(0, 4)=='1000'){
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isAsset=true;
                $http.get('app/commonUtility/getassetList').success(function(datas) {
                    debugger;
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].assetList = datas;
                    }).error(function(datas) {
                });
            }
            
            $http.get('app/commonUtility/getAttributesList?accountCode='+newValue).success(function(datas) {
            debugger;
            $scope.cashbankpaymentModelData.cbptables[$scope.$index].attributeList=datas;
            if(newValue==oldValue){
                $scope.isOnChange =false;
            }else{
                $scope.isOnChange =true;
            }
            if(!$scope.edit || $scope.isOnChange){
               $scope.cashbankpaymentModelData.cbptables[$scope.$index].voyageCode='';
               $scope.cashbankpaymentModelData.cbptables[$scope.$index].vesselCode='';
               $scope.cashbankpaymentModelData.cbptables[$scope.$index].sectorCode='';
               $scope.cashbankpaymentModelData.cbptables[$scope.$index].employeeCode='';
               $scope.cashbankpaymentModelData.cbptables[$scope.$index].portCode='';
               $scope.cashbankpaymentModelData.cbptables[$scope.$index].portSequence='';
               $scope.cashbankpaymentModelData.cbptables[$scope.$index].departmentCode='';
               $scope.cashbankpaymentModelData.cbptables[$scope.$index].agentCode='';
               $scope.cashbankpaymentModelData.cbptables[$scope.$index].countryCode='';
               $scope.cashbankpaymentModelData.cbptables[$scope.$index].customerCode='';
               $scope.cashbankpaymentModelData.cbptables[$scope.$index].supplierCode='';
               $scope.cashbankpaymentModelData.cbptables[$scope.$index].designationCode='';
               $scope.cashbankpaymentModelData.cbptables[$scope.$index].costCenter='';
               // commented for inter-company transaction
               /*$scope.cashbankpaymentModelData.cbptables[$scope.$index].companyCode='';*/
               $scope.cashbankpaymentModelData.cbptables[$scope.$index].quantityGO='';
               $scope.cashbankpaymentModelData.cbptables[$scope.$index].quantityFO='';
               $scope.cashbankpaymentModelData.cbptables[$scope.$index].jvType='';
            }
            
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isVoyage=false;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isVessel=false;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isService=false;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isEmployee=false;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isPort=false;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isDepartment=false;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isAgent=false;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isLocation=false;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isCustomer=false;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isSupplier=false;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isDesignation=false;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isCostCenter=false;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isJvType=false;

                // commented for inter-company transaction
                /*$scope.cashbankpaymentModelData.cbptables[$scope.$index].isCompany=false;*/
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isQuantityGO=false;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isQuantityFO=false;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isPortSequence=false;
                
                // code added for mandatory
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isVoyageMan=false;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isVesselMan=false;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isServiceMan=false;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isEmployeeMan=false;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isPortMan=false;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isDepartmentMan=false;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isAgentMan=false;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isLocationMan=false;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isCustomerMan=false;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isSupplierMan=false;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isDesignationMan=false;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isCostCenterMan=false;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isQuantityGOMan=false;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isQuantityFOMan=false;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isPortSequenceMan=false;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].isJvTypeMan=false;
                

            angular.forEach($scope.cashbankpaymentModelData.cbptables[$scope.$index].attributeList, function(row, rowindex) {
                debugger;
                if(row.attributeName == "Voyage"){
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].isVoyage=true;
                    if(row.isMandatory == 'Y' && $scope.cashbankpaymentModelData.cbptables[$scope.$index].companyCode !='C0002'){
                        if($scope.isOwner)
                            $scope.cashbankpaymentModelData.cbptables[$scope.$index].isVoyageMan=false;
                        else
                            $scope.cashbankpaymentModelData.cbptables[$scope.$index].isVoyageMan=true;
                    }
                }else if(row.attributeName == "Vessel"){
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].isVessel=true;
                    if(row.isMandatory == 'Y' && $scope.cashbankpaymentModelData.cbptables[$scope.$index].companyCode !='C0002' ){
                        if($scope.isOwner)
                            $scope.cashbankpaymentModelData.cbptables[$scope.$index].isVesselMan=false;
                        else
                            $scope.cashbankpaymentModelData.cbptables[$scope.$index].isVesselMan=true;
                    }
                }else if(row.attributeName == "Service"){
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].isService=true;
                    if(row.isMandatory == 'Y' && $scope.cashbankpaymentModelData.cbptables[$scope.$index].companyCode !='C0002' ){
                        if($scope.isOwner)
                            $scope.cashbankpaymentModelData.cbptables[$scope.$index].isServiceMan=false;
                        else
                            $scope.cashbankpaymentModelData.cbptables[$scope.$index].isServiceMan=true;
                    }
                }else if(row.attributeName == "Employee"){
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].isEmployee=true;
                    if(row.isMandatory == 'Y' && $scope.cashbankpaymentModelData.cbptables[$scope.$index].companyCode =='C0001'){
                        if($scope.isOwner)
                            $scope.cashbankpaymentModelData.cbptables[$scope.$index].isEmployeeMan=false;
                        else
                            $scope.cashbankpaymentModelData.cbptables[$scope.$index].isEmployeeMan=true;
                    }
                }else if(row.attributeName == "Port"){
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].isPort=true;
                    if(row.isMandatory == 'Y' && $scope.cashbankpaymentModelData.cbptables[$scope.$index].companyCode =='C0001'){
                        if($scope.isOwner)
                            $scope.cashbankpaymentModelData.cbptables[$scope.$index].isPortMan=false;
                        else
                            $scope.cashbankpaymentModelData.cbptables[$scope.$index].isPortMan=true;
                    }
                }else if(row.attributeName == "Department"){
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].isDepartment=true;
                    if(row.isMandatory == 'Y' && $scope.cashbankpaymentModelData.cbptables[$scope.$index].companyCode =='C0001'){
                        if($scope.isOwner)
                            $scope.cashbankpaymentModelData.cbptables[$scope.$index].isDepartmentMan=false;
                        else
                            $scope.cashbankpaymentModelData.cbptables[$scope.$index].isDepartmentMan=true;
                    }
                }else if(row.attributeName == "Agent"){
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].isAgent=true;
                    if(row.isMandatory == 'Y' && $scope.cashbankpaymentModelData.cbptables[$scope.$index].companyCode =='C0001'){
                        if($scope.isOwner)
                            $scope.cashbankpaymentModelData.cbptables[$scope.$index].isAgentMan=false;
                        else
                            $scope.cashbankpaymentModelData.cbptables[$scope.$index].isAgentMan=true;
                    }
                }else if(row.attributeName == "Location"){
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].isLocation=true;
                    if(row.isMandatory == 'Y' && $scope.cashbankpaymentModelData.cbptables[$scope.$index].companyCode =='C0001'){
                        if($scope.isOwner)
                            $scope.cashbankpaymentModelData.cbptables[$scope.$index].isLocationMan=false;
                        else
                            $scope.cashbankpaymentModelData.cbptables[$scope.$index].isLocationMan=true;
                    }
                }else if(row.attributeName == "Customer"){
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].isCustomer=true;
                    if(row.isMandatory == 'Y' && $scope.cashbankpaymentModelData.cbptables[$scope.$index].companyCode =='C0001'){
                        if($scope.isOwner)
                            $scope.cashbankpaymentModelData.cbptables[$scope.$index].isCustomerMan=false;
                        else
                            $scope.cashbankpaymentModelData.cbptables[$scope.$index].isCustomerMan=true;
                    }
                }else if(row.attributeName == "Supplier"){
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].isSupplier=true;
                    if(row.isMandatory == 'Y' && $scope.cashbankpaymentModelData.cbptables[$scope.$index].companyCode =='C0001'){
                        if($scope.isOwner)
                            $scope.cashbankpaymentModelData.cbptables[$scope.$index].isSupplierMan=false;
                        else
                            $scope.cashbankpaymentModelData.cbptables[$scope.$index].isSupplierMan=true;
                    }
                }else if(row.attributeName == "Designation"){
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].isDesignation=true;
                    if(row.isMandatory == 'Y' && $scope.cashbankpaymentModelData.cbptables[$scope.$index].companyCode =='C0001'){
                        if($scope.isOwner)
                            $scope.cashbankpaymentModelData.cbptables[$scope.$index].isDesignationMan=false;
                        else
                            $scope.cashbankpaymentModelData.cbptables[$scope.$index].isDesignationMan=true;
                    }
                }else if(row.attributeName == "Cost Center"){
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].isCostCenter=true;
                    if(row.isMandatory == 'Y' && $scope.cashbankpaymentModelData.cbptables[$scope.$index].companyCode =='C0001'){
                        if($scope.isOwner)
                            $scope.cashbankpaymentModelData.cbptables[$scope.$index].isCostCenterMan=false;
                        else
                            $scope.cashbankpaymentModelData.cbptables[$scope.$index].isCostCenterMan=true;
                    }
                }else if(row.attributeName == "Company"){
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].isCompany=true;
                    if(row.isMandatory == 'Y' && $scope.cashbankpaymentModelData.cbptables[$scope.$index].companyCode =='C0001'){
                        if($scope.isOwner)
                            $scope.cashbankpaymentModelData.cbptables[$scope.$index].isCompanyMan=false;
                        else
                            $scope.cashbankpaymentModelData.cbptables[$scope.$index].isCompanyMan=true;
                    }
                }else if(row.attributeName == "Quantity (MT) GO"){
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].isQuantityGO=true;
                    if(row.isMandatory == 'Y' && $scope.cashbankpaymentModelData.cbptables[$scope.$index].companyCode =='C0001'){
                        if($scope.isOwner)
                            $scope.cashbankpaymentModelData.cbptables[$scope.$index].isQuantityGOMan=false;
                        else
                            $scope.cashbankpaymentModelData.cbptables[$scope.$index].isQuantityGOMan=true;
                    }
                }else if(row.attributeName == "Quantity (MT) FO"){
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].isQuantityFO=true;
                    if(row.isMandatory == 'Y' && $scope.cashbankpaymentModelData.cbptables[$scope.$index].companyCode =='C0001'){
                        if($scope.isOwner)
                            $scope.cashbankpaymentModelData.cbptables[$scope.$index].isQuantityFOMan=false;
                        else
                            $scope.cashbankpaymentModelData.cbptables[$scope.$index].isQuantityFOMan=true;
                    }
                }else if(row.attributeName == "Port with Sequence"){
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].isPortSequence=true;
                    if(row.isMandatory == 'Y' && $scope.cashbankpaymentModelData.cbptables[$scope.$index].companyCode =='C0001'){
                        if($scope.isOwner)
                            $scope.cashbankpaymentModelData.cbptables[$scope.$index].isPortSequenceMan=false;
                        else
                            $scope.cashbankpaymentModelData.cbptables[$scope.$index].isPortSequenceMan=true;
                    }
                }else if(row.attributeName == "From Date"){
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].isFromDate=true;
                }else if(row.attributeName == "To Date"){
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].isToDate=true;
                }else if(row.attributeName == "JV Type"){
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].isJvType=true;
                    if(row.isMandatory == 'Y' && $scope.cashbankpaymentModelData.cbptables[$scope.$index].companyCode =='C0001'){
                        if($scope.isOwner)
                            $scope.cashbankpaymentModelData.cbptables[$scope.$index].isJvTypeMan=false;
                        else
                            $scope.cashbankpaymentModelData.cbptables[$scope.$index].isJvTypeMan=true;
                    }
                }
                });
            }).error(function(datas) {
        });
            
            angular.forEach($scope.cbpdtlAcctHeadList, function(value, indexs) {
                if(newValue == value.accountHeadCode){
                    if($scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlCurrencyCode==''){
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlCurrencyCode=value.currency;
                    }
                    // get exchange rate for currency
                    $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode='+value.currency).success(function(data) {
                        /*$http.get('app/commonUtility/getDefaultExchangeRate?currencyCode='+$scope.objCBReceipt.cshBankDetail[$scope.$index].currency).success(function(data) {*/
                            //$scope.objCBReceipt.cshBankDetail[$scope.$index].exgRate=data;
                            if(data.success){
                                $scope.cashbankpaymentModelData.cbptables[$scope.$index].fromCurrency=data.fromCurrency;
                                $scope.cashbankpaymentModelData.cbptables[$scope.$index].toCurrency=data.toCurrency;
                               
                                
                                $http.get('app/commonUtility/getDatebasedExchangeRate?currencyCode='+value.currency+'&invoicedate='+$scope.cashbankpaymentModelData.cashbankPmtDate).success(function(data) {
                                	 $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlExgRate=data;
                           }).error(function(data) {
                           });

                            }else{
                                $scope.cashbankpaymentModelData.cbptables[$scope.$index].fromCurrency='';
                                $scope.cashbankpaymentModelData.cbptables[$scope.$index].toCurrency='';
                                $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlExgRate=''; 
                            }
                        }).error(function(data) {
                        });
                    
                }
            });
                        
            $timeout(function() {
                var len=$scope.$index;
                if( $scope.cashbankpaymentModelData.cbptables[$scope.$index].isFromDate==true){
                $('#toDate' + len).datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime: false
                })
                $('#fromDate' + len).datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime: false
                })
               
                
                $("#toDate" + len).on("dp.change", function(e) {
                    var from = $("#txtfromDate" + len).val();
                    var date = from.split("/");
                    from = new Date(date[2], date[1] - 1, date[0]);
                    var to = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid To greater then  Valid From");
                        $("#txttoDate" + len).val('')
                    }else{
                        $scope.cashbankpaymentModelData.cbptables[$scope.$index].toDate = $("#txttoDate" + len).val();
                    }

                });
                
                $("#fromDate" + len).on("dp.change", function(e) {
                    var to = $("#txttoDate" + len).val();
                    var date = to.split("/");
                    to = new Date(date[2], date[1] - 1, date[0]);

                    var from = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid From less then  Valid To");
                        $("#txtfromDate" + len).val('')
                    }else{
                        $scope.cashbankpaymentModelData.cbptables[$scope.$index].fromDate = $("#txtfromDate" + len).val(); 
                    }

                });
                }
                }, 500);
       /* }else{
            $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlAccountHead='';
            logger.logError("Account already selected.Please select others!..");
        }*/
        
        }else{
            $scope.cashbankpaymentModelData.cbptables[$scope.$index].subAccountCodeList=[];
        }
    });

    $scope.$watch('cashbankpaymentModelData.cbptables[trIndex].cbpdtlCurrencyCode', function(newValue, oldValue) {
        debugger;
        if (newValue != '' && newValue != undefined) {
            // get exchange rate for currency
            $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode='+newValue).success(function(data){
            /*$http.get('app/commonUtility/getDefaultExchangeRate?currencyCode='+newValue).success(function(data) {*/
                debugger;
                //$scope.objCBReceipt.cshBankDetail[$scope.$index].exgRate=data;
                if(data.success){
                    if(($scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpDtlTcAmount !=0 || $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpDtlTcAmount != '') && ($scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpDtlBcAmount !=0 || $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpDtlBcAmount != '')){
                        $scope.cashbankpaymentModelData.cbptables[$scope.$index].fromCurrency=data.fromCurrency;
                        $scope.cashbankpaymentModelData.cbptables[$scope.$index].toCurrency=data.toCurrency;
                       // $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlExgRate=data.exchangeRate;
                        $http.get('app/commonUtility/getDatebasedExchangeRate?currencyCode='+newValue+'&invoicedate='+$scope.cashbankpaymentModelData.cashbankPmtDate).success(function(data) {
                       	 $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlExgRate=data;
                  }).error(function(data) {
                  });
                     //   $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlExgRate =($scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpDtlTcAmount/$scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpDtlBcAmount).toFixed(3);
                       
                        var dtlAmount  = (($scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpDtlTcAmount) /  ($scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlExgRate));
                        //console.log("BC Amout" +BcAmount );
                     //   $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpDtlBcAmount  = parseFloat(dtlAmount ).toFixed(2);
                        $scope.totalAmountCalculation();  
                    
                    }else{
                        $scope.cashbankpaymentModelData.cbptables[$scope.$index].fromCurrency=data.fromCurrency;
                        $scope.cashbankpaymentModelData.cbptables[$scope.$index].toCurrency=data.toCurrency;
                        $http.get('app/commonUtility/getDatebasedExchangeRate?currencyCode='+newValue+'&invoicedate='+$scope.cashbankpaymentModelData.cashbankPmtDate).success(function(data) {
                          	 $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlExgRate=data;
                     }).error(function(data) {
                     });
                    } 
                }else{
                    $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlExgRate='';
                }  
            }).error(function(data) {
            });
            
        }
         /*if (newValue != '' && newValue != undefined) {
            // get exchange rate for currency
            $http.get('app/commonUtility/getDefaultExchangeRate?currencyCode='+newValue).success(function(data) {
                debugger;
                $scope.cashbankpaymentModelData.cbptables[$scope.$index].cbpdtlExgRate=data;
            }).error(function(data) {
            });
            
        }*/
    });
    
});
