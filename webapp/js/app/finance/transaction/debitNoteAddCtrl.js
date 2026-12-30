app.controller('debitNoteAddCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, 
        utilsService,$state,sharedProperties,$window, $injector,ListService,$timeout,$filter,validationService, toaster, creditNoteService,LocalCurrencyExRate) {

    sharedProperties.getObject();

    $scope.dataLoopCount = 0;
    $scope.from = 0;
    $scope.to = 100;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;

    $scope.accountHeadList = [];
    $scope.dtlSubAcctList =[];
    $scope.crdtlAcctHeadList = {
            accountHeadCode: '',
            accountHeadName: ''
    };
    $scope.invoiceNoList = [];
    $scope.companyList = [];
    $scope.invoiceDetails=[];
    $scope.validated = false;
    $scope.viewDisable=true;
    
    
    $scope.DebitNoteMasterData = {
            debitNoteNo :'', acctHeadName : '', invoiceNo : '', invoiceDate :'', currencyCode : '', exchangeRate: '',
            debitNoteDate: '', validDebitNoteDate: '', companyCode: '', companyName :'',
            narration: '', tcAmount : '', bcAmount : '', debittables: [], accountHeadList: [],fromCurrency:0.0,toCurrency:0.0,withOutInv : 'N',lockedvoyages:false

    };
    $scope.debitnoteDtlTotalAmt={
            totalBCAmount:'',totalTCAmount :'',totalLocalAmount:''
    }
    $scope.edit =false;
    $scope.currentURL=$location.protocol() + '://'+ $location.host() +':'+  $location.port()+"/#" +$location.path();
    if(window.localStorage.getItem('debitnote')==$scope.currentURL){
         alert('window ' + $scope.currentURL + ' is already opened');
         setTimeout(window.close(),5000);
        // window.focus();
         //window.open($rootScope.currentURL,'_self').close();
         //$window.location.reload();
         //window.close();
     }else{
         window.localStorage.setItem('debitnote', $scope.currentURL);
     }
    $(window).unload(function(){
      localStorage.removeItem('debitnote');
        });

    /****Date Picker*****/
    /**
     * datepicker ******************************************************************************************************
     */
     $('#dn_date').datetimepicker({
        minDate: "01/01/2016",
        format : 'DD/MM/YYYY',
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
    $scope.DebitNoteMasterData.debitNoteDate = today;

    var value = new Date().toLocaleDateString('en-GB');

  	 LocalCurrencyExRate.getLoggedCompany(value).success(function(datas) {
		    $scope.localCurrencyExRate = datas
		});
    
    angular.element(document).ready(function () {
        $http.get('app/commonUtility/getCrDtlAccountHeadData').success(function(datas) {
            $scope.crdtlAcctHeadList = datas.commonUtilityBean;
        }).error(function(data) {
        });
        
        $scope.$watch('DebitNoteMasterData.currencyCode', function(newValue, oldValue) {
            debugger;
            if(newValue!=''&&newValue!=undefined){
                $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode='+newValue).success(function(data){
                    if(data.success){
                       
                        $scope.DebitNoteMasterData.fromCurrency=data.fromCurrency;
                        $scope.DebitNoteMasterData.toCurrency=data.toCurrency;   
                        
                        $http.get('app/commonUtility/getDatebasedExchangeRate?currencyCode='+newValue+'&invoicedate='+$scope.DebitNoteMasterData.debitNoteDate).success(function(data) {
                        	 $scope.DebitNoteMasterData.exchangeRate=data;
                    }).error(function(data) {
                    });
                    }else{
                        $scope.DebitNoteMasterData.debittables[$scope.$index].cbpdtlExgRate='';
                    }                
                }).error(function(data) {
                });
                
            }
        });
        
        $scope.$watch('DebitNoteMasterData.debitNoteDate', function(newValue, oldValue) {
            if (newValue != '' && newValue != undefined) {
                var res = newValue.split("/");
                 if($scope.DebitNoteMasterData.companyCode!=null && $scope.DebitNoteMasterData.companyCode!='' && $scope.DebitNoteMasterData.companyCode!=undefined){
                        $http.get('app/cashbankreceipt/getloggedcompany1?closingDate='+ $scope.DebitNoteMasterData.debitNoteDate+"&company="+$scope.DebitNoteMasterData.companyCode).success(function(datas) {
                            if(datas){
                                var res = $scope.DebitNoteMasterData.debitNoteDate.split("/");
                                logger.logError("Account closed for year"+'\n'+ res[2]);
                                $scope.DebitNoteMasterData.debitNoteDate = today;
                            }else{
                                
                                let today = new Date();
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
                                
                                  var date1 = stringToDate($scope.DebitNoteMasterData.debitNoteDate, "dd/MM/yyyy", "/");
                                  var date2 = stringToDate(fiveDaysAgoFormatted, "dd/MM/yyyy", "/");
                                  
                                  
                                
                           if(date1<date2 || date1>date2){
                               logger.logError("System will not allow backdated entry.");
                               $scope.DebitNoteMasterData.debitNoteDate='';
                           }
                                
                                
                                
                                
                                
                                var resd =$scope.DebitNoteMasterData.debitNoteDate;
                                var res =$scope.DebitNoteMasterData.debitNoteDate.split("/");
                                var year = (new Date).getFullYear();
                                if(res[2]>year){
                                    logger.logError("System will not allow to post future year of entry"+'\n'+resd+". Please select current year's date.");
                                    $$scope.DebitNoteMasterData.debitNoteDate = today;
                                }
                            }
                        })
                    }else{
                        $http.get('app/cashbankreceipt/getloggedcompany?closingDate='+newValue).success(function(datas) {
                            if(datas){
                                logger.logError("Account closed for year"+'\n'+res[2]);
                                $scope.DebitNoteMasterData.debitNoteDate =today;
                            }
                        })
                    } 
                }
        }); 
        
       
        
        $scope.exchageratehdr=function(exchangeRate){
            debugger;
            if(exchangeRate>0){
                if(parseFloat(exchangeRate) < $scope.DebitNoteMasterData.fromCurrency || parseFloat(exchangeRate) > $scope.DebitNoteMasterData.toCurrency){
                    logger.logError("Please Enter Exchange Rate Between "+$scope.DebitNoteMasterData.fromCurrency+" and "+
                            $scope.DebitNoteMasterData.toCurrency);       
                   $scope.DebitNoteMasterData.exchangeRate=0;
                }else{
                    if(isNaN(parseFloat( $scope.DebitNoteMasterData.debittables[$scope.$index].tcAmount, 10))){
                        debugger;
                        if(isNaN(parseFloat($scope.DebitNoteMasterData.debittables[$scope.$index].bcAmount, 10))){
                            var bcAmt = Math.floor(((isNaN(parseFloat( $scope.DebitNoteMasterData.debittables[$scope.$index].tcAmount, 10))?0: $scope.DebitNoteMasterData.debittables[$scope.$index].tcAmount) / parseFloat(excahgerate))*100)/100;
                            var tcAmt = Math.floor(((isNaN(parseFloat($scope.DebitNoteMasterData.debittables[$scope.$index].bcAmount, 10))?0:$scope.DebitNoteMasterData.debittables[$scope.$index].bcAmount) * parseFloat(excahgerate))*100)/100;
                            
                            $scope.DebitNoteMasterData.debittables[$scope.$index].tcAmount = parseFloat(tcAmt).toFixed(2);
                            $scope.DebitNoteMasterData.debittables[$scope.$index].bcAmount = parseFloat(bcAmt).toFixed(2);
                        }else{
                            var tcAmt = Math.floor(((isNaN(parseFloat($scope.DebitNoteMasterData.debittables[$scope.$index].bcAmount, 10))?0:$scope.DebitNoteMasterData.debittables[$scope.$index].bcAmount) * parseFloat(exchangeRate))*100)/100;
                            $scope.DebitNoteMasterData.debittables[$scope.$index].tcAmount = parseFloat(tcAmt).toFixed(2);
                        }
                    }
                    else {
                        var bcAmt = Math.floor(((isNaN(parseFloat( $scope.DebitNoteMasterData.debittables[$scope.$index].tcAmount, 10))?0: $scope.DebitNoteMasterData.debittables[$scope.$index].tcAmount) / parseFloat(exchangeRate))*100)/100;
                        $scope.DebitNoteMasterData.debittables[$scope.$index].bcAmount = parseFloat(bcAmt).toFixed(2);
                    } 
                }
            }else{
                $scope.DebitNoteMasterData.debittables[$scope.$index].bcAmount = parseFloat(0).toFixed(2);
            }
            
         }
        
       

       /* $http.get('app/commonUtility/getSubAccountCodeList').success(function(datas) {
            $scope.dtlSubAcctList= datas.commonUtilityBean;
        }).error(function(data) {
        });*/

        $http.get('app/debitnote/getAccountHead').success(function(datas) {
            if(datas.length>0){
                $scope.accountHeadList = datas;
            }else{
                $scope.accountHeadList = [];
            }
        }).error(function(data) {
        });
    });
    

    
    $scope.getDropDownList = function() {
        $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(datas) {
            $scope.companyList = datas;
            debugger;
            var foundItemDest = $filter('filter')($scope.companyList, { baseCompany:  1 })[0];
            $scope.DebitNoteMasterData.companyCode=foundItemDest.id;
            }).error(function(datas) {
        });
        
        $http.get('app/commonUtility/getVoyageList').success(function(datas) {
            $scope.voyageList = datas;
            }).error(function(datas) {
            logger.logError("Error Please Try Again");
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

     };
    $scope.getDropDownList();
    $scope.cancel = function() {
        $location.path("/transaction/debitnote");
    };

    $scope.submit = function(DebitNoteForm) {
        debugger;
    //    $scope.DebitNoteMasterData.debitNoteDate = $('#debitNoteDate').val();
        if (new validationService().checkFormValidity($scope.DebitNoteForm)) {
            $scope.save();
        } else {
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.DebitNoteForm.$validationSummary), 5000, 'trustedHtml');
        }
    };


    $scope.save = function() {
    	var locakedclosevoyage=false;
    	if($scope.DebitNoteMasterData.lockedvoyages==true && $scope.debitnoteDtlTotalAmt.totalBCAmount>500){
    		locakedclosevoyage=true
    	}
        $scope.DebitNoteMasterData.tcAmount = $scope.debitnoteDtlTotalAmt.totalBCAmount;
        $scope.DebitNoteMasterData.bcAmount = $scope.debitnoteDtlTotalAmt.totalTCAmount;
        $scope.DebitNoteMasterData.localAmount = $scope.debitnoteDtlTotalAmt.totalLocalAmount;

        var isExgRateValid = $scope.validateExchangeRate($scope.DebitNoteMasterData);
        if(!locakedclosevoyage){
        if($scope.debitnoteDtlTotalAmt.totalBCAmount!=0){
     if(isExgRateValid){
        if($scope.edit==false){
            console.log("Saving Data Check :::: ");
            console.log($scope.DebitNoteMasterData);
            $http.post('app/debitnote/save', $scope.DebitNoteMasterData).success(function(result) {
                console.log("Call Save Class::::");
                console.log(result);
    
                if(result.success) {
                    logger.logSuccess("Saved successfully!");
                    $location.path('/transaction/debitnote');
                    
                    var debitNoteCode = result.lDebitNoteBean[0].debitNoteNo;
                    $timeout(function() {
                        var url = 'app/debitnote/print?debitNoteNo=' + debitNoteCode;
                        var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                        wnd.print();
                    },1000);
                } else {
                    logger.logError("Not Saved!");
                }
            }).error(function(result) {
                console.log("data" + result);
            });
        }
        else{
            console.log("Updating Data Check :::: ");
            console.log($scope.DebitNoteMasterData);
            $http.post('app/debitnote/update', $scope.DebitNoteMasterData).success(function(result) {
                console.log("::::::::::::  result    :::::::::::   "+result);
                if (result) {
                    logger.logSuccess("Updated successfully!");
                    $location.path('/transaction/debitnote');
                } else {
                    logger.logError("Not Updated!");
                }
            }).error(function(data) {
                console.log("data" + data);
            });
    
    
        }
    }else{
        logger.logError($scope.logValidExgRateErrorMessage);
    }
        }else{
            logger.logError("Amount is not to be zero!..");
        }
    }else{
 	   logger.logError("The selected voyage is closed in the wpr. And the Total amount is above $500"); 
    }
	   
        
    };
    
    
    /**
     * validate Exchange Rate on Save
     */
    $scope.logValidExgRateErrorMessage = "";
    
    $scope.validateExchangeRate = function(DebitNoteMasterData){
        debugger;
        var HdrLogErrMessage="",DtlLogErrMessage = "",loggerMsg="", isFlag=true;
        if(parseFloat(DebitNoteMasterData.exchangeRate) < DebitNoteMasterData.fromCurrency 
                || parseFloat(DebitNoteMasterData.exchangeRate) > DebitNoteMasterData.toCurrency){
            HdrLogErrMessage="Header: Please Enter Exchange Rate Between "+DebitNoteMasterData.fromCurrency+" and "+
            DebitNoteMasterData.toCurrency+"<br><br>";      
           // cashbankpaymentModelData.exchangeRate=0;
            $scope.logValidExgRateErrorMessage = HdrLogErrMessage;    
            isFlag = false;
        }
        
        return isFlag;
    }
     
            
                              
            
       
        
        
   

    $scope.totalAmountCalculation = function(){
        var drDtlRowDatas = $scope.DebitNoteMasterData.debittables;
        var bcAmt=0,tcAmt=0,localAmt=0;
        angular.forEach(drDtlRowDatas, function (item, key) {
            bcAmt += parseFloat(drDtlRowDatas[key].tcAmount);
            tcAmt += parseFloat(drDtlRowDatas[key].bcAmount);
            localAmt += parseFloat(drDtlRowDatas[key].localAmount);

            $scope.debitnoteDtlTotalAmt.totalLocalAmount=localAmt;
            $scope.debitnoteDtlTotalAmt.totalBCAmount=bcAmt;
            $scope.debitnoteDtlTotalAmt.totalTCAmount=tcAmt;
         });
    
    }


   
    /**
     * AED local amount for a Debit Note detail row, for ANY transaction currency.
     * Currency is header-level here (DebitNoteMasterData.currencyCode), not per-row.
     *  - When the transaction currency IS AED, local == TC exactly (TC is already the AED
     *    amount), so the TC and Local-AED columns always agree.
     *  - Otherwise local AED = the displayed/stored BC amount x the fixed AED peg 3.6725.
     */
    $scope.dnLocalAmtAed = function(tcVal, bcVal, currency){
        var tc = parseFloat(tcVal);
        if (String(currency).toUpperCase().indexOf('AED') >= 0 && !isNaN(tc) && tc != 0) {
            return parseFloat(tc.toFixed(2));
        }
        var bc = parseFloat(bcVal);
        return parseFloat(((isNaN(bc) ? 0 : bc) * 3.6725).toFixed(2));
    };

    // tc to bc amt on detail
    $scope.bcamountCalculation= function(tcamount,index,row){
        // Cap TC to 2 decimals (covers paste of a 3+ decimal value). Typing up to
        // 2 decimals is left untouched so this doesn't fight the cursor on keyup.
        var tcStr = String(tcamount);
        var dotIdx = tcStr.indexOf('.');
        if (dotIdx >= 0 && tcStr.length - dotIdx - 1 > 2) {
            tcamount = parseFloat(tcamount).toFixed(2);
            row.tcAmount = tcamount;
        }
        if($scope.DebitNoteMasterData.exchangeRate!=0 && $scope.DebitNoteMasterData.exchangeRate!=""){
            row.bcAmount=(parseFloat(tcamount)/$scope.DebitNoteMasterData.exchangeRate).toFixed(2);
            $scope.totalAmountCalculation();
        }else{
            $scope.DebitNoteMasterData.exchangeRate=1.0;
            row.bcAmount=(parseFloat(tcamount)/$scope.DebitNoteMasterData.exchangeRate).toFixed(2);
            $scope.totalAmountCalculation();
        }
        // TC is the entered source -> set Local AED from it directly (3.6725).
        row.localAmount = $scope.dnLocalAmtAed(tcamount, row.bcAmount, $scope.DebitNoteMasterData.currencyCode);
        $scope.totalAmountCalculation();
    }

    // bc to tc amt on detail
    $scope.tcamountCalculation= function(bcamount,index,row){
        // Preserve the header currency-master rate (e.g. AED 3.6725). Do NOT
        // back-calculate it from TC/BC.
        if($scope.DebitNoteMasterData.exchangeRate != undefined && $scope.DebitNoteMasterData.exchangeRate !=0 &&  $scope.DebitNoteMasterData.exchangeRate !=""){
            var tcAmount = Number((parseFloat(bcamount) * $scope.DebitNoteMasterData.exchangeRate));
            row.tcAmount = parseFloat($scope.checkIsNaN(tcAmount)).toFixed(2);
            $scope.totalAmountCalculation();
        }else{
            $scope.DebitNoteMasterData.exchangeRate = 1;
            var tcAmt = Number((parseFloat(bcamount) * $scope.DebitNoteMasterData.exchangeRate));
            row.tcAmount = parseFloat($scope.checkIsNaN(tcAmt)).toFixed(2);
            $scope.totalAmountCalculation();
        }
        // BC is the entered source -> set Local AED from it directly (3.6725).
        row.localAmount = $scope.dnLocalAmtAed(row.tcAmount, bcamount, $scope.DebitNoteMasterData.currencyCode);
        $scope.totalAmountCalculation();
    }

    $scope.checkIsNaN = function(value){
        if(isNaN(value))
            value = 0

        return value;
    }
    
    /**
     * Debit Note Detail Table ******************************************************************************************
     */
    $scope.loadDrTable = function() {
      var drtable = {};

      drtable ={
          select : '',
          drdtlAccountHead:'',
          subAcctCode :'',
          dtlNarration : '',
          tcAmount : '',
          bcAmount : '',
          slNo:1,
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
          attributeList :[]

      };
      $scope.DebitNoteMasterData.debittables.push(drtable);
      $scope.row = {
              edit : false,
              amount : '', amountUSD : '', dtlNarration : ''
      };
  }
     //add Row
  $scope.addCredRow = function(tables) {
    var len = tables.length;
    var table = {
            select : '',
            drdtlAccountHead:'',
            subAcctCode :'',
            dtlNarration : '',
            tcAmount : '',
            bcAmount : '',
            slNo:1,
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
            attributeList :[]

    };
    table.slNo = len+1;
    tables.push(table);
  };
  $scope.loadDrTable();

  //remove Row
  $scope.removeCredRow = function(table) {
      $scope.tablerow = [];
      angular.forEach(table, function(row, index) {
          var check = row.select;// $('#section' + index + ':checked').val();
          console.log(index);
          if (check == undefined || check == "") {
              $scope.tablerow.push(row);
          } else {

          }
      });
      angular.forEach($scope.tablerow,function(row,index){              
          row.slNo=index+1;             
       });
      $scope.DebitNoteMasterData.debittables = $scope.tablerow;
      //$scope.fetchAcctHeadDescription();
      $scope.totalAmountCalculation();
  };


  /**
   * Fetching Invoice Dropdown with AcctHead Code *****************************************************************
   */

  $scope.$watch('DebitNoteMasterData.companyCode', function(newValue, oldValue) {
      debugger;
      if (newValue != '' && newValue != undefined) {
      $http.get('app/generalinvoice/getCompanyCurrency?CompanyCode='+newValue).success(function(datas) {
          $scope.companyCurrency=datas.CurrencyCode;
          }).error(function(datas) {
      });
      }
 });
  
  $scope.$watch('voyage', function(newValue, oldValue) {
      if (newValue != '' && newValue != undefined) {
          $http.get('app/debitnote/getInvoiceNo?acctHeadCode='+newValue).success(function(datas) {
              if(datas.length>0){
                  $scope.invoiceNoList = datas;
              }else{
                  $scope.DebitNoteMasterData.invoiceDate = "";
                  $scope.DebitNoteMasterData.currencyCode = "";
                  $scope.DebitNoteMasterData.exchangeRate = "";
                  $scope.DebitNoteMasterData.acctHeadName ="";
              }
          }).error(function(data) {
          });
      }else{
          $scope.invoiceNoList = [];
          $scope.DebitNoteMasterData.invoiceDate = "";
          $scope.DebitNoteMasterData.currencyCode = "";
          $scope.DebitNoteMasterData.exchangeRate = "";
          $scope.DebitNoteMasterData.acctHeadName ="";
      }
 });
  
  
/*  $scope.$watch('DebitNoteMasterData.acctHeadName', function(newValue, oldValue) {
      if (newValue != '' && newValue != undefined) {
          $http.get('app/debitnote/getInvoiceNo?acctHeadCode='+newValue).success(function(datas) {
              if(datas.length>0){
                  $scope.invoiceNoList = datas;
              }else{
                  $scope.DebitNoteMasterData.invoiceDate = "";
                  $scope.DebitNoteMasterData.currencyCode = "";
                  $scope.DebitNoteMasterData.exchangeRate = "";
              }
          }).error(function(data) {
          });
      }else{
          $scope.invoiceNoList = [];
          $scope.DebitNoteMasterData.invoiceDate = "";
          $scope.DebitNoteMasterData.currencyCode = "";
          $scope.DebitNoteMasterData.exchangeRate = "";
      }
 });*/


  /**
   * fetch invoice date, currency code, exchange rate from invoice No  ***********************************************
   */

  $scope.$watch('DebitNoteMasterData.invoiceNo', function(newValue, oldValue) {
      var invList =  $scope.invoiceNoList;
      if (newValue != '' && newValue != undefined) {
          angular.forEach(invList, function (item, key) {
              if(newValue==invList[key].invoiceNo){
                  console.log(item);
                  $scope.DebitNoteMasterData.invoiceDate = invList[key].invoiceDate;
                  $scope.DebitNoteMasterData.currencyCode = invList[key].currencyCode;
				  const myTimeout = setTimeout(myGreeting, 100);
				  function myGreeting() {
					  $scope.DebitNoteMasterData.exchangeRate = invList[key].exchangeRate
				  }
                   $scope.DebitNoteMasterData.acctHeadName = invList[key].payerCode;
                  $scope.vessel=invList[key].vesselCode;
                  //$scope.voyage=invList[key].voyage;
                  $scope.blNo=invList[key].blNo;
                  $scope.customer=invList[key].customerName;
              }
           });

      }else{
          $scope.DebitNoteMasterData.invoiceDate = "";
          $scope.DebitNoteMasterData.currencyCode = "";
          $scope.DebitNoteMasterData.exchangeRate = "";
          $scope.vessel="";
          //$scope.voyage=invList[key].voyage;
          $scope.blNo="";
          $scope.customer="";
      }
 });



  /*
   *
   * Edit Functionality
   * */

  var debitNoteNo = $location.search().debitNoteNo;
  if (debitNoteNo != undefined) {
      var formData=new FormData();
      formData.append("debitNoteNo", debitNoteNo);
      $scope.edit = true;
     $http.get('app/debitnote/getDebitNoteForEdit?debitNoteNo=' + debitNoteNo).success(function(data) {
          $scope.accountHeadList = data.accountHeadList;
          $scope.DebitNoteMasterData = data;

          $scope.totalAmountCalculation();

      }).error(function(data) {
          logger.logError("Unable to Get Data");
      });

  } else {
      $scope.edit = false;
  }

  $scope.isOwner = false;
  $scope.checkOwner = function(){
      $http.get('app/cashbankreceipt/checkOwnerUser').success(function(data) {
              console.log("owner")
              console.log(data)
              $scope.isOwner = data;
      });
  }
  $scope.checkOwner();
  
  creditNoteService.dropDownList().then(function(result) {
      $scope.countryList  =result.data.listCountryList;
      $scope.CurrencyList =result.data.listCurrencyList
      
  });
  
  
});



app.controller('debitNoteViewCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, 
        utilsService,$state,sharedProperties,$window, $injector,ListService,$timeout,$filter,validationService, toaster) {
    $scope.debitNoteTable = false;
    
    var debitNoteNo = $location.search().debitNoteNo;
    if(debitNoteNo != null && debitNoteNo != undefined){
    $scope.viewDr=true;
    
    $http.get('app/debitnote/getDebitNoteForview?debitNoteNo=' + debitNoteNo).success(function(data) {
        $scope.DebitNoteMasterData = data;
        console.log("$scope.DebitNoteMasterData::::::VIEW DATA:::::::::::::::;");
        console.log($scope.DebitNoteMasterData);
        
        var drDtlRowDatas = $scope.DebitNoteMasterData.debittables;
        var bcAmt=0,tcAmt=0,localAmt=0;
        $scope.debitnoteDtlTotalAmt={ totalBCAmount:0.0, totalTCAmount:0.0,totalLocalAmount:0.0 }
        angular.forEach(drDtlRowDatas, function (item, key) {
            bcAmt += parseFloat(drDtlRowDatas[key].bcAmount);
            tcAmt += parseFloat(drDtlRowDatas[key].tcAmount);
            localAmt += parseFloat(drDtlRowDatas[key].localAmount);

            $scope.debitnoteDtlTotalAmt.totalLocalAmount=localAmt.toFixed(2);
            $scope.debitnoteDtlTotalAmt.totalBCAmount=bcAmt.toFixed(2);
            $scope.debitnoteDtlTotalAmt.totalTCAmount=tcAmt.toFixed(2);
         });
        
    }).error(function(data) {
        logger.logError("Unable to Get Data");
    });
    }
    
    var debitNoteNo1 = $location.search().debitNoteNo1;
   if(debitNoteNo1 != null && debitNoteNo1 != undefined){
    $scope.viewDr=true;
    $http.get('app/debitnote/getDebitNoteForview?debitNoteNo=' + debitNoteNo1).success(function(data) {
        $scope.debitNoteTable = true;
        $scope.DebitNoteMasterData = data;
        console.log("$scope.DebitNoteMasterData::::::VIEW DATA:::::::::::::::;");
        console.log($scope.DebitNoteMasterData);
        
        var drDtlRowDatas = $scope.DebitNoteMasterData.debittables;
        var bcAmt=0,tcAmt=0,localAmt=0;
        $scope.debitnoteDtlTotalAmt={ totalBCAmount:0.0, totalTCAmount:0.0,totalLocalAmount:0.0 }
        angular.forEach(drDtlRowDatas, function (item, key) {
            bcAmt += parseFloat(drDtlRowDatas[key].tcAmount);
            tcAmt += parseFloat(drDtlRowDatas[key].bcAmount);
            localAmt += parseFloat(drDtlRowDatas[key].localAmount);

            $scope.debitnoteDtlTotalAmt.totalLocalAmount=localAmt.toFixed(2);
            $scope.debitnoteDtlTotalAmt.totalBCAmount=bcAmt.toFixed(2);
            $scope.debitnoteDtlTotalAmt.totalTCAmount=tcAmt.toFixed(2);
         });
        
    }).error(function(data) {
        logger.logError("Unable to Get Data");
    });
   }
    
    $scope.cancel = function() {
        $location.path("/transaction/debitnote");
    };

    $scope.cancel1 = function() {
        $state.go('app.reports.finance.invoiceInformation');
    };
    
    /**
     * print Debit Note
     */
    $scope.printDebitNoteDiv = function(debitNoteNo){
        var url = 'app/debitnote/print?debitNoteNo=' + debitNoteNo;
        var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();   
     }
    
});
app.service("ListService",function($http,$q){
    this.getDateInDDMMYYYY=function convert(str) {
        var date = new Date(str),
            mnth = ("0" + (date.getMonth()+1)).slice(-2),
            day  = ("0" + date.getDate()).slice(-2);
        return [ day, mnth, date.getFullYear() ].join("-");
    }
});

app.controller('tableCtrl', function($scope,$http, $filter,logger){
    
    
    $scope.$watch('DebitNoteMasterData.companyCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
                $http.get('app/commonUtility/voyageListByCompany?company='+newValue).success(function(datas) {
                    $scope.voyageList = datas;
                    }).error(function(datas) {
                });
       
        }
    });
    
    
    
  //Voyage based PORT display //
    $scope.$watch('DebitNoteMasterData.debittables[trIndex].voyageCode', function(newValue, oldValue) {
        if(newValue!=undefined && newValue!=null && newValue!='' && newValue!='MISC.VOYAGES'){
            $http.post('app/commonUtility/getPortwithoutseqByVoyage?voyageId='+newValue).success(function(datas) {
                $scope.portList = datas.portList;
            }); 
          
            $http.get('app/purchaseinvoice/getVoyagecheck?voyageCode='+newValue + '&accountcode='+$scope.DebitNoteMasterData.debittables[$scope.$index].drdtlAccountHead).success(function(datas) {
                if(datas.success==true){
              //   logger.logError("The selected voyage("+newValue+") is closed("+datas.date+") in the wpr.");
  			  // $scope.DebitNoteMasterData.debittables[$scope.$index].voyageCode='';
                	$scope.DebitNoteMasterData.lockedvoyages=true;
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
    $scope.$watch('DebitNoteMasterData.debittables[trIndex].bcAmount', function(newValue, oldValue) {
        if(newValue!=undefined && newValue!=null && newValue!=''){
            var row = $scope.DebitNoteMasterData.debittables[$scope.$index];
            row.localAmount = $scope.dnLocalAmtAed(row.tcAmount, newValue, $scope.DebitNoteMasterData.currencyCode);
        }
    })
   //Voyage based PORT display //
    
    $scope.$watch('DebitNoteMasterData.debittables[trIndex].drdtlAccountHead', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            if(newValue == '10080001'){
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.DebitNoteMasterData.debittables[$scope.$index].accounttype=response.accountType;
                    //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }
                    else{
                $http.get('app/commonUtility/getSubAccountCodeListTradeDebtors').success(function(datas) {
                    $scope.DebitNoteMasterData.debittables[$scope.$index].subAccountCodeList = datas;
                    $scope.DebitNoteMasterData.debittables[$scope.$index].isSubAccountCode =true;
                    }).error(function(datas) {
                });
                //mine
                    }
                
                });
            }
            else if (newValue == '20050015') {
				$http.get("app/purchaseinvoice/getaccounttype?accountType=" + newValue).success(function(response) {
					$scope.DebitNoteMasterData.debittables[$scope.$index].accounttype = response.accountType;

					$scope.DebitNoteMasterData.debittables[$scope.$index].isSubAccountCode = true;
					$scope.DebitNoteMasterData.debittables[$scope.$index].isSubAccountCodeMAN = true;

					$http.get('app/commonUtility/getonlypayerForJV').success(function(datas) {
						$scope.DebitNoteMasterData.debittables[$scope.$index].subAccountCodeList = datas;
					}).error(function(datas) {
					});

				});


			}
            else if(newValue =='20020006'){ 
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.DebitNoteMasterData.debittables[$scope.$index].accounttype=response.accountType;
                    //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode = false;
                        
                    }else{
                      $scope.DebitNoteMasterData.debittables[$scope.$index].isSubAccountCode =true;
                      $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR1').success(function(datas) {
                        $scope.DebitNoteMasterData.debittables[$scope.$index].subAccountCodeList  = datas; 
                
                });
            }
                    
                });
            }
            
            else if(newValue=='10070002' || newValue=='10120001' || newValue == '20010001' || newValue == '10090017' || newValue == '10070004' || newValue == '10040007' || newValue == '10040008' || newValue == '10040004')
            {
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.DebitNoteMasterData.debittables[$scope.$index].accounttype=response.accountType;
                    //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }else{
                $http.get('app/commonUtility/tradecreditorslist').success(function(datas) {
                    $scope.DebitNoteMasterData.debittables[$scope.$index].subAccountCodeList = datas;
                    $scope.DebitNoteMasterData.debittables[$scope.$index].isSubAccountCode =true;
                    }).error(function(datas) {
                });  
                    }
                });
            }
            
        /*    else if(newValue == '20010001'){
                $http.get('app/commonUtility/getSubAccountCodeListTradeCreditors').success(function(datas) {
                    $scope.DebitNoteMasterData.debittables[$scope.$index].subAccountCodeList = datas;
                    $scope.DebitNoteMasterData.debittables[$scope.$index].isSubAccountCode =true;
                    }).error(function(datas) {
                });   
            }*/
            
            else if(newValue == '10070001'){
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.DebitNoteMasterData.debittables[$scope.$index].accounttype=response.accountType;
                    //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }else{
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isSubAccountCode =true;
                $http.get("app/commonUtility/getStaffListForAdvances?companyCode="+$scope.DebitNoteMasterData.companyCode).success(function(datas) {
                    $scope.DebitNoteMasterData.debittables[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                }); 
                }
                });
            
                
            }
            
            
            else if (newValue == '20010002') {
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.DebitNoteMasterData.debittables[$scope.$index].accounttype=response.accountType;
                    //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }else{
                $http.get('app/commonUtility/getAgentList').success(function(datas) {
                    $scope.DebitNoteMasterData.debittables[$scope.$index].subAccountCodeList = datas;
                    $scope.DebitNoteMasterData.debittables[$scope.$index].isSubAccountCode =true;
                    }).error(function(datas) {
                });  
                    }
                });
                
               
            }else if(newValue == '20010004'){
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.DebitNoteMasterData.debittables[$scope.$index].accounttype=response.accountType;
                    //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }
                    else{
                $http.get('app/commonUtility/getJvPartnerAccount').success(function(datas) {
                    $scope.DebitNoteMasterData.debittables[$scope.$index].subAccountCodeList = datas;
                    $scope.DebitNoteMasterData.debittables[$scope.$index].isSubAccountCode =true;                    
                    }).error(function(datas) {
                }); 
                    }
                });
            }else if(newValue == '10050001' ||newValue == '10050002' || newValue == '50020002' || newValue == '50020001'){
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.DebitNoteMasterData.debittables[$scope.$index].accounttype=response.accountType;
                    //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }
                    else{
                $http.get('app/commonUtility/getVessel').success(function(datas) {
                   
                    $scope.DebitNoteMasterData.debittables[$scope.$index].subAccountCodeList = datas;
                    $scope.DebitNoteMasterData.debittables[$scope.$index].isSubAccountCode =true;
                    }).error(function(datas) {
                });  
                    }
                });
            } /*else if(newValue == '10090017'){
                $http.get('app/commonUtility/getonlySupplier').success(function(datas) {
                    $scope.DebitNoteMasterData.debittables[$scope.$index].subAccountCodeList = datas;
                    $scope.DebitNoteMasterData.debittables[$scope.$index].isSubAccountCode =true;
                    }).error(function(datas) {
                });   
            }*/
            
            else{
                $scope.DebitNoteMasterData.debittables[$scope.$index].subAccountCodeList=[];
                $scope.DebitNoteMasterData.debittables[$scope.$index].isSubAccountCode =false;
            }
            
                $http.get('app/commonUtility/getAttributesList?accountCode='+newValue).success(function(datas) {
                $scope.DebitNoteMasterData.debittables[$scope.$index].attributeList=datas;
                if(newValue==oldValue){
                    $scope.isOnChange =false;
                }else{
                    $scope.isOnChange =true;
                }
                if(!$scope.edit || $scope.isOnChange){
                $scope.DebitNoteMasterData.debittables[$scope.$index].voyageCode='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].vesselCode='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].sectorCode='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].employeeCode='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].portCode='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].portSequence='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].departmentCode='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].agentCode='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].countryCode='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].customerCode='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].supplierCode='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].designationCode='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].costCenter='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].companyCode='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].quantityGO='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].quantityFO='';
                }
                
                $scope.DebitNoteMasterData.debittables[$scope.$index].isVoyage=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isVessel=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isService=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isEmployee=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isPort=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isDepartment=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isAgent=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isLocation=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isCustomer=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isSupplier=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isDesignation=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isCostCenter=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isCompany=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isQuantityGO=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isQuantityFO=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isPortSequence=false;
             
             // code added for mandatory
                $scope.DebitNoteMasterData.debittables[$scope.$index].isVoyageMan=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isVesselMan=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isServiceMan=false;
                
                angular.forEach($scope.DebitNoteMasterData.debittables[$scope.$index].attributeList, function(row, rowindex) {
                    if(row.attributeName == "Voyage"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isVoyage=true;
                        
                        if(row.isMandatory == 'Y'){
                            if($scope.isOwner)
                                $scope.DebitNoteMasterData.debittables[$scope.$index].isVoyageMan=false;
                            else
                                $scope.DebitNoteMasterData.debittables[$scope.$index].isVoyageMan=true;
                        }
                    }else if(row.attributeName == "Vessel"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isVessel=true;
                        
                        if(row.isMandatory == 'Y'){
                            if($scope.isOwner)
                                $scope.DebitNoteMasterData.debittables[$scope.$index].isVesselMan=false;
                            else
                                $scope.DebitNoteMasterData.debittables[$scope.$index].isVesselMan=true;
                        }
                    }else if(row.attributeName == "Service"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isService=true;
                        if(row.isMandatory == 'Y' ){
                            if($scope.isOwner)
                                $scope.DebitNoteMasterData.debittables[$scope.$index].isServiceMan=false;
                            else
                                $scope.DebitNoteMasterData.debittables[$scope.$index].isServiceMan=true;
                        }
                    }else if(row.attributeName == "Employee"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isEmployee=true;
                    }else if(row.attributeName == "Port"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isPort=true;
                    }else if(row.attributeName == "Department"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isDepartment=true;
                    }else if(row.attributeName == "Agent"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isAgent=true;
                    }else if(row.attributeName == "Location"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isLocation=true;
                    }else if(row.attributeName == "Customer"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isCustomer=true;
                    }else if(row.attributeName == "Supplier"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isSupplier=true;
                    }else if(row.attributeName == "Designation"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isDesignation=true;
                    }else if(row.attributeName == "Cost Center"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isCostCenter=true;
                    }else if(row.attributeName == "Company"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isCompany=true;
                    }else if(row.attributeName == "Quantity (MT) GO"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isQuantityGO=true;
                    }else if(row.attributeName == "Quantity (MT) FO"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isQuantityFO=true;
                    }else if(row.attributeName == "Port with Sequence"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isPortSequence=true;
                    }
                    });
                }).error(function(datas) {
            });
        }
    });
});
app.controller('tableViewCtrl', function($scope,$http, $filter,logger){
    $scope.$watch('DebitNoteMasterData.debittables[trIndex].drdtlAccountHead', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            if(newValue == '10080001'){
                $http.get('app/commonUtility/getSubAccountCodeListTradeDebtors').success(function(datas) {
                    $scope.DebitNoteMasterData.debittables[$scope.$index].subAccountCodeList = datas;
                    $scope.DebitNoteMasterData.debittables[$scope.$index].isSubAccountCode =true;
                    }).error(function(datas) {
                });
            }
            
            
            else if(newValue=='10070002' || newValue=='10120001' || newValue == '20010001' || newValue == '10090017' || newValue == '10070004' || newValue == '10040007' || newValue == '10040008' || newValue == '10040004'){
                $http.get('app/commonUtility/tradecreditorslist').success(function(datas) {
                    $scope.DebitNoteMasterData.debittables[$scope.$index].subAccountCodeList = datas;
                    $scope.DebitNoteMasterData.debittables[$scope.$index].isSubAccountCode =true;
                    }).error(function(datas) {
                });   
            }
            
         /*   else if(newValue == '20010001'){
                $http.get('app/commonUtility/getSubAccountCodeListTradeCreditors').success(function(datas) {
                    $scope.DebitNoteMasterData.debittables[$scope.$index].subAccountCodeList = datas;
                    $scope.DebitNoteMasterData.debittables[$scope.$index].isSubAccountCode =true;
                    }).error(function(datas) {
                });   
            }*/
            
            else if(newValue == '10070001'){
                $http.get('app/commonUtility/getStaffListForAdvances').success(function(datas) {
                    $scope.DebitNoteMasterData.debittables[$scope.$index].subAccountCodeList = datas;
                    $scope.DebitNoteMasterData.debittables[$scope.$index].isSubAccountCode =true;
                    }).error(function(datas) {
                });   
            }
            
            else if (newValue == '20010002') {
                $http.get('app/commonUtility/getAgentList').success(function(datas) {
                    $scope.DebitNoteMasterData.debittables[$scope.$index].subAccountCodeList = datas;
                    $scope.DebitNoteMasterData.debittables[$scope.$index].isSubAccountCode =true;
                    }).error(function(datas) {
                });  
               
            }else if(newValue == '20010004'){

                $http.get('app/commonUtility/getJvPartnerAccount').success(function(datas) {
                    $scope.DebitNoteMasterData.debittables[$scope.$index].subAccountCodeList = datas;
                    $scope.DebitNoteMasterData.debittables[$scope.$index].isSubAccountCode =true;                    
                    }).error(function(datas) {
                });   
            }else if(newValue == '10050001' ||newValue == '10050002' || newValue == '50020002' || newValue == '50020001'){

                $http.get('app/commonUtility/getVessel').success(function(datas) {
                   
                    $scope.DebitNoteMasterData.debittables[$scope.$index].subAccountCodeList = datas;
                    $scope.DebitNoteMasterData.debittables[$scope.$index].isSubAccountCode =true;
                    }).error(function(datas) {
                });   
            } else{
                $scope.DebitNoteMasterData.debittables[$scope.$index].subAccountCodeList=[];
                $scope.DebitNoteMasterData.debittables[$scope.$index].isSubAccountCode =false;
            }
            
                $http.get('app/commonUtility/getAttributesList?accountCode='+newValue).success(function(datas) {
                $scope.DebitNoteMasterData.debittables[$scope.$index].attributeList=datas;
                if(newValue==oldValue){
                    $scope.isOnChange =false;
                }else{
                    $scope.isOnChange =true;
                }
                if(!$scope.viewDr || $scope.isOnChange){
                $scope.DebitNoteMasterData.debittables[$scope.$index].voyageCode='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].vesselCode='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].sectorCode='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].employeeCode='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].portCode='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].portSequence='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].departmentCode='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].agentCode='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].countryCode='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].customerCode='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].supplierCode='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].designationCode='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].costCenter='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].companyCode='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].quantityGO='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].quantityFO='';
                }
                
                $scope.DebitNoteMasterData.debittables[$scope.$index].isVoyage=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isVessel=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isService=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isEmployee=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isPort=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isDepartment=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isAgent=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isLocation=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isCustomer=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isSupplier=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isDesignation=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isCostCenter=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isCompany=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isQuantityGO=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isQuantityFO=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isPortSequence=false;
             
                angular.forEach($scope.DebitNoteMasterData.debittables[$scope.$index].attributeList, function(row, rowindex) {
                    if(row.attributeName == "Voyage"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isVoyage=true;
                    }else if(row.attributeName == "Vessel"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isVessel=true;
                    }else if(row.attributeName == "Service"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isService=true;
                    }else if(row.attributeName == "Employee"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isEmployee=true;
                    }else if(row.attributeName == "Port"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isPort=true;
                    }else if(row.attributeName == "Department"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isDepartment=true;
                    }else if(row.attributeName == "Agent"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isAgent=true;
                    }else if(row.attributeName == "Location"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isLocation=true;
                    }else if(row.attributeName == "Customer"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isCustomer=true;
                    }else if(row.attributeName == "Supplier"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isSupplier=true;
                    }else if(row.attributeName == "Designation"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isDesignation=true;
                    }else if(row.attributeName == "Cost Center"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isCostCenter=true;
                    }else if(row.attributeName == "Company"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isCompany=true;
                    }else if(row.attributeName == "Quantity (MT) GO"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isQuantityGO=true;
                    }else if(row.attributeName == "Quantity (MT) FO"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isQuantityFO=true;
                    }else if(row.attributeName == "Port with Sequence"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isPortSequence=true;
                    }
                    });
                }).error(function(datas) {
            });
        }
    });
});

app.factory('creditNoteService',function($http){

    return{
        exchangeRate : function(currencyCode){
            var url = 'app/vendorMaster/exchangeRate?currencyCode=' + currencyCode;
            return $http.get(url).then(function(result){
                return result;
            });
        },
        
        dropDownList :function(){
            return $http.get('app/vendorMaster/dropDownList').then(function(result){
                return result;
            });
        }
        
    }
    
});

