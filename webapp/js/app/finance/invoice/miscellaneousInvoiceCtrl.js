/**
 * 
 */

'use strict';
app.controller('miscellaneousInvoiceCtrl', function($scope, $stateParams, $controller ,$window, $rootScope, $location, $http, logger, $log, 
        ngDialog, $modal, utilsService, $state) {

    $scope.dataLoopCount = 0;
    $scope.from = 0;
    $scope.to = 100;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
$scope.currentURL=$location.protocol() + '://'+ $location.host() +':'+  $location.port()+"/#" +$location.path();
    
//    if(window.localStorage.getItem('giv_list')==$scope.currentURL){
//        alert('window ' + $scope.currentURL + ' is already opened');
//       // window.focus();
//        //window.open($rootScope.currentURL,'_self').close();
//      
//       // window.close();
//       // localStorage.removeItem('purchaseIv');
//    }else{
//        window.localStorage.setItem('giv', $scope.currentURL);
//        window.localStorage.removeItem('giv');
//    }
//    $(window).unload(function(){
//      //  debugger;
//       //alert("INSIDE UNLOAD")
//         localStorage.removeItem('giv');
//       });

    $scope.getTranslationList = function() {
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.from = 0;
        $scope.to = 100;
        $scope.rowCollection = [];
        $scope.GeneralInvoiceList = [];
        var url = 'app/generalinvoice/MiscInvoicelist?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode='+$('#form_code_id').val();
        $http.get(url).success(function(data) {
            console.log("data");
            console.log(data);
            if (data.success == true) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lGeneralInvoiceList);
            }
        });
    };

    $scope.getTranslationList();

    $scope.add = function() {
        $state.go('app.finance.invoice.miscellaneousinvoiceadd');
    };

    $scope.editRowBtn = function(InvoiceNo) {
        $location.path('/invoice/miscellaneousinvoice/edit/' + InvoiceNo);
    }

    $scope.deleteRow = function(InvoiceNo) {
        ngDialog.close();
        ngDialog.open({
            template : 'generalInvoiceDeleteModal',
            scope :$scope,
            controller: $controller('GIctrlDelete', {
                $scope: $scope,
                InvoiceNo: InvoiceNo
            })
        });       
   };
   
   /**
    * print
    */
   $scope.printGeneralInvoiceDiv = function(invoiceNo){       
       var url = 'app/generalinvoice/printMiscInvoice?invoiceNo=' + invoiceNo;
       var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
       wnd.print();   
    }
   
   
     $scope.view = function(invoiceNo) {       
          $location.path('/invoice/miscellaneousinvoice/view/' + invoiceNo);
   }
   /**
    * send mail
    */
   $scope.sendMail = function(invoiceNo) {       
       $http.get('app/generalinvoice/sendMail?invoiceNo='+invoiceNo).success(function(data) {
           if (data == true) {
               logger.logSuccess("Mail sent successfully!");
           }else{
               logger.logError("Unable to send Email");
           }
       }).error(function(data) {
           console.log("data" + data);
       });

   }
   
   $scope.bulkPrint = function(giRowData) {
       var invoiceNos = '';
       var len = giRowData.length;
       for (var i = 0; i < len; i++) {
           var rowData = giRowData[i];
           if (typeof rowData.check == "undefined") {
               rowData["check"] = false;
           }
           if (rowData.check == true) {
               if(invoiceNos==""){
                   invoiceNos= rowData.invoiceNo; 
               }
               else{
                   invoiceNos +=","+rowData.invoiceNo;
               }
           }
       }           
       var url = 'app/generalinvoice/bulkPrint?invoiceNos='+invoiceNos;
       var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
       wnd.print();
   }   
   
   $scope.verified = function(objTranslationItem) {
       $http.post('app/generalinvoice/toVerify', objTranslationItem).success(function(result) {
           if (result) {
               objTranslationItem.verified = true;
               logger.logSuccess("General Invoice verified successfully");
          //     $scope.getTranslationList();
           }
       });
   }
   
});

app.controller('GIctrlDelete', function($scope, $http,ngDialog,logger,$location,InvoiceNo) {
    $scope.DeleteConfirm = function(){
        $http.get('app/generalinvoice/delete?invoiceNo='+InvoiceNo).success(function(data) {
            if (data == true) {
                logger.logSuccess("Deleted successfully!");
                $scope.rowCollection = $scope.rowCollection.filter(function(obj) {
                    return obj.InvoiceNo !== InvoiceNo;
                });
                ngDialog.close();
            }else{
                logger.logError("Unable to Delete");
                ngDialog.close();
            }
        }).error(function(data) {
            console.log("data" + data);
        });
       
    }
    
    $scope.closeJVAccountDialog = function() {
        ngDialog.close();
     };
});

app.controller('miscellaneousInvoiceCtrladd', function($scope, $window, $rootScope, $location, $filter, $http, logger, 
        $log, ngDialog, $modal, utilsService, ListService, $stateParams,$timeout,validationService,toaster) {

    $scope.mloList=[];
    $scope.PorthdrList=[];
    $scope.voyagehdrList=[];
    $scope.generalinvoice = {
        Company : '',
        CompanyCode : '',
        CustomerName : '', 
        MloName : '', 
        Voyage : '', 
        VesselName : '', 
        AccountName : '', 
        QuotationNumber : 'NIL',
       // Company : '', 
        ServiceName : '',
        CurrencyName : '', 
        ExchangeRate : '', 
        fromCurrency: '',
        toCurrency:'',
        Pol : '', 
        Pod : '', 
        Subject : '', 
        Unit20 : '', 
        Unit40 : '', 
       // Subject : '', 
        bl : '',
        ExchangeRateFrom : '', 
        ExchangeRateTo : '', 
        currencyValue : '',
        fraction : '', 
        InvoiceDate : '',
        TotalBCamount : '', 
        TotalTCamount : '', 
        BlRelated : true,
        isEdit : false,
        GIDtl : [],
        files:[]
    }
   

    $scope.currentURL=$location.protocol() + '://'+ $location.host() +':'+  $location.port()+"/#" +$location.path();
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
    
    $scope.$watch('generalinvoice.CompanyCode', function(newValue, oldValue) {
        debugger;
        if (newValue != '' && newValue != undefined) {
            if (newValue == 'C0003' || newValue == 'C0017') {
                $scope.dubai=false;
            }
            else{
                $scope.dubai=true;
            }
               
        }
    });
    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    $scope.files=[];
    $scope.adduploadfiles = function() {
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.generalinvoice.files, {
                filename : $scope.excelfile.name
            }, true);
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
							$scope.generalinvoice.files.push({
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

        angular.forEach($scope.generalinvoice.files, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });
        $scope.files = $scope.tempfiles;
        $scope.generalinvoice.files = $scope.tempfilename;

    }
    if(window.localStorage.getItem('giv')==$scope.currentURL){
        alert('window ' + $scope.currentURL + ' is already opened');
       // window.focus();
        //window.open($rootScope.currentURL,'_self').close();
      
       // window.close();
       // localStorage.removeItem('purchaseIv');
    }else{
        window.localStorage.setItem('giv', $scope.currentURL);
        //window.localStorage.removeItem('purchaseIv');
    }
    $(window).unload(function(){
      //  debugger;
       //alert("INSIDE UNLOAD")
         localStorage.removeItem('giv');
       });

    $scope.cancel = function() {
        $location.path("/invoice/miscellaneousinvoice/list");
    };
    $scope.onLoadDropdowns = function() {
        $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(datas) {
            $scope.companyList = datas;
            
            if($scope.companyList != undefined){
                
                if($scope.companyList.length == 1){
                    //var foundItemDest = $filter('filter')($scope.companyList, { baseCompany:  1 })[0];
                    var foundItemDest = $scope.companyList;
                    $scope.generalinvoice.CompanyCode=foundItemDest[0].id;
                }
            }
           
            }).error(function(datas) {
        });
        
        $scope.dataList = ListService.getCustomerList();
        $scope.dataList.then(function(customerLists) {
            $scope.customerhdrList = customerLists;
        });
        
        $scope.dataList = ListService.getVesselList();
        $scope.dataList.then(function(VesselLists) {
            $scope.VesselhdrList = VesselLists;
        });
        
        $scope.dataList = ListService.getQuotationList();
        $scope.dataList.then(function(quotationLists) {
            $scope.quotationhdrList = quotationLists;
        });
        
/*        $scope.dataList = ListService.getSubAccountList();        
        $scope.dataList.then(function(SubAccountLists) {
            $scope.subAccountCodeList = SubAccountLists;
        });*/
        
        $scope.dataList = ListService.getAccountHeadList();
        $scope.dataList.then(function(AccountHeadLists) {
            $scope.AccountHeadList = AccountHeadLists;
        });
        
        // Account Attribute implementation
        $http.get('app/commonUtility/getVoyageList').success(function(datas) {
            $scope.voyageList = datas;
            }).error(function(datas) {
        });
        
        $http.get('app/commonUtility/getVesselList').success(function(datas) {
            $scope.vesselList = datas;
            }).error(function(datas) {
        });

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
        
        $http.get('app/purchaseinvoice/getCurrencyList').success(function(datas) {
            $scope.currencyList = datas;
            }).error(function(datas) {
        });
        
        $http.get('app/commonUtility/getQuotationList').success(function(datas) {
            $scope.quotationList = datas;
            }).error(function(datas) {
        });
        $http.get('app/commonUtility/getVatTypeList').success(function(datas) {
            $scope.vatTypeList = datas;
            }).error(function(datas) {
        });
        $http.get('app/commonUtility/getVatPercList').success(function(datas) {
            $scope.vatPercList = datas;
            }).error(function(datas) {
        });
        $http.get('app/commonUtility/getVatAccountList').success(function(datas) {
            $scope.vatAccountList = datas;
            }).error(function(datas) {
        });
        
        $http.get('app/generalinvoice/getMLOMisc').success(function(datas) {
            $scope.mloList = datas;
            }).error(function(datas) {
        });
         
        
    };
    
    $scope.onLoadDropdowns();

    $('#invoice_date').datetimepicker({
        minDate: "01/01/2016",
        pickTime: false,
        format : 'DD/MM/YYYY'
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
    $scope.generalinvoice.InvoiceDate = today;
    $scope.checkDatesCL = function(InvoiceDate){
        var res = $scope.generalinvoice.InvoiceDate.split("/");
        $http.get('app/cashbankreceipt/getloggedcompany?closingDate='+$scope.generalinvoice.InvoiceDate).success(function(datas) {
            if(datas){
                logger.logError("Account closed for year "+ res[2]);
                $scope.generalinvoice.InvoiceDate = today;
            }
        })
    }

    debugger;
    var generalObj = angular.copy($scope.generalinvoice, generalObj);
    var listVariable = Object.keys(generalObj);

    $scope.$watchCollection('generalinvoice', function(newVal, oldVal) {
        if (newVal != undefined) {
            var userSelected = $scope.getValueForSelect(listVariable, newVal, oldVal);
            if (angular.isDefined(userSelected)) {
                $scope.selectedDropDown(userSelected);
            }
        }
    }, true);

  
    $scope.getValueForSelect = function(listVariable, newValObj, oldValObj) {
        var singleDeclaredvariable = null;
        angular.forEach(listVariable, function(value) {
            if (newValObj[value] != oldValObj[value])
                singleDeclaredvariable = value;
               
        });
        return singleDeclaredvariable;
    }

        
    $scope.onSubmit = function(generalInvoiceForm,generalinvoice) {
        if (new validationService().checkFormValidity($scope.generalInvoiceForm)) {
            $scope.save();
        } else {
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.generalInvoiceForm.$validationSummary), 5000, 'trustedHtml');
        }
    };
    
    $scope.display_limit = 50;
    
    $scope.increaseLimit = function () {
        if ($scope.display_limit < $scope.yearListVal.length) {
            $scope.display_limit += 50;
        }
      };
    $scope.logValidExgRateErrorMessage ="";
    
    $scope.save = function() {
        debugger;
        var isExgRateValid = $scope.validateExchangeRate($scope.generalinvoice);
        if(isExgRateValid){
           var isQuoteValid = $scope.validateQuotation($scope.generalinvoice.QuotationNumber);
//            if(isQuoteValid){
                if ($scope.generalinvoice.isEdit == false) {
                    $scope.calculateTotalAmount($scope.generalinvoice.GIDtl);
                       // $scope.generalinvoice.InvoiceDate = $("#txtInvoiceDate").val();
                        $http.post('app/generalinvoice/saveMiscInvoice', $scope.generalinvoice).success(function(data) {
                            if (data.success == true) {
                              
                                if ($scope.files.length > 0) {
    
                                    angular.forEach($scope.files, function(files, index) {
                                        var frmData = new FormData();
                                        frmData.append("file", files);
                                        frmData.append("quotation", data.code);
                                        $.ajax({
                                            type : "POST",
                                            url : "app/Quotation/saveuploadfile",
                                            data : frmData,
                                            contentType : false,
                                            processData : false,
                                            success : function(result) {
                                                logger.logSuccess("Created successfully!");
                                                $location.path("/invoice/miscellaneousinvoice/list");
                                            }
                                        });
                                    });
    
                                }else{
                                    logger.logSuccess("Created successfully!");
                                    $location.path("/invoice/miscellaneousinvoice/list");
                                }
                            } else {
                                if(data.message != null && data.message !=''){
                                    logger.logError(data.message);
                                }else{
                                logger.logError("Unable to Save");
                                }
                            }
                        }).error(function(data) {
                        });
                }else{
                    //$scope.generalinvoice.InvoiceDate = $("#txtInvoiceDate").val();
                    
                     $http.post('app/generalinvoice/updateMiscInvoice', $scope.generalinvoice).success(function(data) {
                        if (data == true) {
                            logger.logSuccess("Updated successfully!");
                            $location.path("/invoice/miscellaneousinvoice/list");
                        } else {
                            logger.logError("Unable to Save");
                        }
                    }).error(function(data) {
                    });
                
                }
//            }else{
//                logger.logError("Not a valid Quotation.");
//            }
        }else{
            logger.logError($scope.logValidExgRateErrorMessage);
        }
        
    };
    
    $scope.logValidExgRateErrorMessage = "";
    
    $scope.validateExchangeRate = function(generalinvoice){
        debugger;
        var HdrLogErrMessage="",DtlLogErrMessage = "",loggerMsg="", isFlag=true;
        if(parseFloat(generalinvoice.ExchangeRate) < parseFloat(generalinvoice.fromCurrency) 
                || parseFloat(generalinvoice.ExchangeRate) > parseFloat(generalinvoice.toCurrency)){
            HdrLogErrMessage="Please Enter Exchange Rate Between "+generalinvoice.fromCurrency+" and "+
            generalinvoice.toCurrency+"<br><br>";      
            //generalinvoice.ExchangeRate=0;
            $scope.generalinvoice.ExchangeRate ='';
            isFlag = false;
          
        }
        var pinLength= generalinvoice.GIDtl.length;
        if(pinLength>0){
            
            loggerMsg = HdrLogErrMessage;
            if(loggerMsg !=""){
                isFlag = false;
                $scope.logValidExgRateErrorMessage = loggerMsg;                   
            }                   
        }         
        
        return isFlag;
    }
    
    $scope.validateQuotation = function(quotNo){
        debugger;
        var  isFlag = false;
        angular.forEach( $scope.quotationhdrList, function(row, index) {
            var quotation = row.id;
            if (quotation.toLowerCase() == quotNo.toLowerCase()) {
                isFlag = true;
            } 
        });
        
        return isFlag;
    }
    
    /**
     * dropdown onchange
     */
    $scope.isFeederCompanyCurrency=false;
    $scope.selectedDropDown = function(userSelected) {
       switch (userSelected) {    
            case 'MloName':
                if(     $scope.generalinvoice.MloName=='PFOR0004' ||
                        $scope.generalinvoice.MloName=='PWAN0002'){
                    $scope.generalinvoice.CurrencyCode = 'AED';
                    $scope.generalinvoice.CurrencyName = 'AED';
                    $scope.generalinvoice.ExchangeRate =3.685;
                    $scope.generalinvoice.fromCurrency=3.660;
                    $scope.generalinvoice.toCurrency=3.686;
                }else if($scope.generalinvoice.MloName == 'PEVE0002'||
                        $scope.generalinvoice.MloName == 'PUNI0027'){
                    $scope.generalinvoice.CurrencyCode = 'AED';
                    $scope.generalinvoice.CurrencyName = 'AED';
                    $scope.generalinvoice.ExchangeRate =3.67;
                    $scope.generalinvoice.fromCurrency=3.660;
                    $scope.generalinvoice.toCurrency=3.686;
                }else if($scope.generalinvoice.MloName == 'PACE0001'){
                    $scope.generalinvoice.CurrencyCode = 'AED';
                    $scope.generalinvoice.CurrencyName = 'AED';
                    $scope.generalinvoice.ExchangeRate =3.68;
                    $scope.generalinvoice.fromCurrency=3.660;
                    $scope.generalinvoice.toCurrency=3.686;
                }
                else{
                    var index = $scope.getIndex($scope.mloList, $scope.generalinvoice.MloName);
                    if(index !=undefined){
                      
                        $scope.generalinvoice.CurrencyCode = $scope.mloList[index].CurrencyCode;
                        $scope.generalinvoice.CurrencyName = $scope.mloList[index].CurrencyCode;
                        if($scope.sailingDate !='' && $scope.sailingDate != undefined){
                            $http.get('app/commonUtility/getExchangeRateWithCurrencyBySailingDate?currencyCode='+ $scope.generalinvoice.CurrencyCode+'&sailingDate='+$scope.sailingDate).success(function(data) {
                                //$scope.generalinvoice.ExchangeRate=data;    
                                debugger;
                                $scope.generalinvoice.ExchangeRate=data.exchangeRate;
                                $scope.generalinvoice.fromCurrency=data.fromCurrency;
                                $scope.generalinvoice.toCurrency=data.toCurrency;     
                            }).error(function(data) {
                            });
                        }else{
                            $http.get('app/commonUtility/getExchangeRateWithCurrencyByMaxDate?currencyCode='+ $scope.generalinvoice.CurrencyCode).success(function(data) {
                                //$scope.generalinvoice.ExchangeRate=data;    
                                debugger;
                                $scope.generalinvoice.ExchangeRate=data.exchangeRate;
                                $scope.generalinvoice.fromCurrency=data.fromCurrency;
                                $scope.generalinvoice.toCurrency=data.toCurrency;     
                            }).error(function(data) {
                            });
                        }
                        
                    }
                }
               
                break;
                
            case 'VesselName':
                $scope.dataList = ListService.getVoyageList($scope.generalinvoice.VesselName);
                $scope.dataList.then(function(voyageLists) {
    
                    $scope.voyagehdrList = voyageLists;
    
                });
                break;
                
           
             
            case 'CompanyCode':
                debugger;
                $http.get('app/generalinvoice/getCompanyCurrency?CompanyCode='+$scope.generalinvoice.CompanyCode).success(function(datas) {
                    $scope.companyCurrency=datas.CurrencyCode;
                    }).error(function(datas) {
                });
                if($scope.generalinvoice.CompanyCode=="C0001"){
                    $scope.isFeederCompanyCurrency=true;
                }else{
                    $scope.isFeederCompanyCurrency=false;
                }
                
                break;
                
          case 'Voyage':
//                $scope.sailingDate='';
//                $scope.dataList = ListService.getCustomerListByVoyage($scope.generalinvoice.Voyage);
//                $scope.dataList.then(function(customerLists) {
//                    if(customerLists.length>0)
//                        $scope.customerhdrList = customerLists;
//                });
//                
                $scope.dataList = ListService.getPortList($scope.generalinvoice.Voyage);
                $scope.dataList.then(function(PortLists) {
                    $scope.PorthdrList = PortLists;
                });
//    
//                var index = $scope.getIndex($scope.voyagehdrList, $scope.generalinvoice.Voyage);
//                $scope.generalinvoice.ServiceName = $scope.voyagehdrList[index].ServiceName;
                break;
                
                
            case 'Pol':
                debugger;
                
                $scope.dataList = ListService.getMloList($scope.generalinvoice.CustomerName,$scope.generalinvoice.Pol);
                $scope.dataList.then(function(mloLists) {
                    $scope.mloList = mloLists;
                    debugger;
                    console.log($scope.mloList);
                });
                
                $scope.dataList = ListService.getQuotationList($scope.generalinvoice.CustomerName,$scope.generalinvoice.Pol,$scope.generalinvoice.Pod);
                $scope.dataList.then(function(quotationLists) {
    
                    $scope.quotationhdrList = quotationLists;
    
                });
                break;
                
            case 'Pod':
                debugger;
                
                $scope.dataList = ListService.getQuotationList($scope.generalinvoice.CustomerName,$scope.generalinvoice.Pol,$scope.generalinvoice.Pod);
                $scope.dataList.then(function(quotationLists) {
    
                    $scope.quotationhdrList = quotationLists;
    
                });
                break;   
             
            case 'CustomerName':
                $scope.dataList = ListService.getMloList($scope.generalinvoice.CustomerName,$scope.generalinvoice.Pol);
                $scope.dataList.then(function(mloLists) {
                    $scope.mloList = mloLists;
                    debugger;
                    console.log($scope.mloList);
                });
                
                $scope.dataList = ListService.getQuotationList($scope.generalinvoice.CustomerName,$scope.generalinvoice.Pol,$scope.generalinvoice.Pod);
                $scope.dataList.then(function(quotationLists) {
    
                    $scope.quotationhdrList = quotationLists;
    
                });
                
                $scope.dataList = ListService.getBlList($scope.generalinvoice.Voyage,$scope.generalinvoice.Pol,$scope.generalinvoice.CustomerName);
                $scope.dataList.then(function(blLists) {
                    $scope.blList = blLists;
                });
                
                if($scope.generalinvoice.Voyage !='' && $scope.generalinvoice.Pol !='' && $scope.generalinvoice.CustomerName !=''){
                    $http.get('app/generalinvoice/getSailingDate?voyageCode=' + $scope.generalinvoice.Voyage+'&pol=' +$scope.generalinvoice.Pol+'&customer='+$scope.generalinvoice.CustomerName).success(function(datas) {
                        $scope.sailingDate = datas.sailingDate;
                        }).error(function(datas) {
                    });
                }
                
            break;
            
            case 'bl':
                var obj = $filter('filter')($scope.blList, {
                    id : $scope.generalinvoice.bl
                });
                if(obj[0].count>0){
                    $scope.errorValue="General Invoice already raised with BL ("+$scope.generalinvoice.bl+") . Are you sure to Generate Invoice ?";
                    $scope.openErrorDialog($scope.errorValue);
                  //  logger.logError("General Invoice already generated with BL ("+$scope.generalinvoice.bl+") . System does not allow to generate Invoice using Invoiced BL");
                   // $scope.generalinvoice.bl='';
                    $scope.generalinvoice.GIDtl=[];
                    console.log($scope.generalinvoice.GIDtl);
                   
                }else{
               
             
                $http.get('app/generalinvoice/fetchDetailList?bl='+$scope.generalinvoice.bl).success(function(datas) {
                    console.log(datas.GIDtl);
                    $scope.generalinvoice.GIDtl = datas.GIDtl;
                    }).error(function(datas) {
                });
                
                }
            break;
            /*case 'ExchangeRate':   
                $scope.exchagerateGIhdr($scope.generalinvoice.ExchangeRate);    
                break;*/        
            case 'BlRelated':
               
                $scope.generalinvoice.bl='';
                $scope.generalinvoice.GIDtl=[];
                break;
            case 'CurrencyName':   
                $scope.getcurrencyValues($scope.generalinvoice.CurrencyName);    
                
            break;
        }
    }
    $scope.openErrorDialog = function(errorValue) {
        $scope.errorName = errorValue;
        ngDialog.open({
            template : 'myModalContentl',
            scope : $scope,

        });
    }
    $scope.closeErrorDialog = function(errorValue) {
//        $scope.generalinvoice.bl='';
        $scope.generalinvoice.bl='';
        $scope.generalinvoice.GIDtl=[];
        ngDialog.close();

        $state.go("app.finance.invoice.generalinvoiceadd");
    }
    $scope.generateConfirm= function() {
        $http.get('app/generalinvoice/fetchDetailList?bl='+$scope.generalinvoice.bl).success(function(datas) {
            console.log(datas.GIDtl);
            $scope.generalinvoice.GIDtl = datas.GIDtl;
            }).error(function(datas) {
        });
        ngDialog.close();
        $state.go("app.finance.invoice.generalinvoiceadd");
    }

    $scope.getIndex = function(list, name) {
        var foundItem = $filter('filter')(list, {
            id : name
        }, true)[0];
        var index = list.indexOf(foundItem);
        return index;
    }
 

    $scope.generalInvoiceDtlList = function() {
        var giRow = {
                select : '',
                subAccountCode: '',
                subGroupCode: '',
                accountHead : '',
                narration : '',
                narrationgl :'',
               
                bcAmount : '',
                tcAmount : '',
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
                isSubAccountCode :false,
                attributeList :[]
        };
        $scope.generalinvoice.GIDtl.push(giRow);
    }

    $scope.generalInvoiceDtlList();
    
    $scope.addRow = function(gitable) {
        var table = {
                select : '',
                subAccountCode: '',
                subGroupCode: '',
                accountHead : '',
                narration : '',
                narrationgl :'',
                bcAmount : '',
                tcAmount : '',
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
                isSubAccountCode:false,
                attributeList :[]
        };
        
        gitable.push(table);
    };
    // removeRow
    $scope.removeRow = function(GItable) {
        debugger;
        $scope.tablerow = [];
        angular.forEach(GItable, function(row, index) {
            var check = row.select;
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            } else {

            }
        });
        $scope.generalinvoice.GIDtl = $scope.tablerow;
    };
   
    $scope.getcurrencyValues = function(currencyValue){
        if(currencyValue!=null && currencyValue!=undefined && currencyValue!=""){
            $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode='+currencyValue).success(function(data) {
                debugger;
                //$scope.generalinvoice.ExchangeRate=data;                            
                $scope.generalinvoice.ExchangeRate=data.exchangeRate;
                $scope.generalinvoice.fromCurrency=data.fromCurrency;
                $scope.generalinvoice.toCurrency=data.toCurrency;     
            }).error(function(data) {
            });
        }else{
            $scope.generalinvoice.ExchangeRate='';
            $scope.generalinvoice.fromCurrency='';
            $scope.generalinvoice.toCurrency='';
        }
    }  
    
    $scope.exchagerateGIhdr = function(exchangeRate){
        debugger; 
        if(exchangeRate>0){
            if(parseFloat(exchangeRate) < $scope.generalinvoice.fromCurrency || parseFloat(exchangeRate) > $scope.generalinvoice.toCurrency){
                logger.logError("Please Enter Exchange Rate Between "+$scope.generalinvoice.fromCurrency+" and "+
                        $scope.generalinvoice.toCurrency);       
                $scope.generalinvoice.ExchangeRate=0;
            }else{
                var bcAmount=0.0, tcAmount=0.0;
                angular.forEach($scope.generalinvoice.GIDtl, function(giRow,giIndex){
                    debugger;
                    if(isNaN(parseFloat(giRow.tcAmount, 10))){
                        if(isNaN(parseFloat(giRow.bcAmount, 10))){
                          //  var bcAmt = (parseFloat(giRow.tcAmount) / exchangeRate);
                          //  var tcAmt = (parseFloat(giRow.bcAmount) * exchangeRate);
                            var bcAmt = Math.round(((isNaN(parseFloat(giRow.tcAmount, 10))?0:giRow.tcAmount) / parseFloat(exchangeRate))*100)/100;
                            var tcAmt = Math.round(((isNaN(parseFloat(giRow.bcAmount, 10))?0:giRow.bcAmount) * parseFloat(exchangeRate))*100)/100;
                            giRow.tcAmount = isNaN(tcAmt)?0:tcAmt.toFixed(2); 
                            giRow.bcAmount = isNaN(bcAmt)?0:bcAmt.toFixed(2); 
                        }else{
                           // var tcAmt = (parseFloat(giRow.bcAmount) * exchangeRate);
                            var tcAmt = Math.round(((isNaN(parseFloat(giRow.bcAmount, 10))?0:giRow.bcAmount) * parseFloat(exchangeRate))*100)/100;
                            giRow.tcAmount = isNaN(tcAmt)?0:tcAmt.toFixed(2);  
                        }
                    }else {
                        //var bcAmt = (parseFloat(giRow.tcAmount) / exchangeRate);
                        //giRow.bcAmount = isNaN(bcAmt)?0:bcAmt.toFixed(2); 
                        var bcAmt = Math.round(((isNaN(parseFloat( giRow.tcAmount, 10))?0: giRow.tcAmount) / parseFloat(exchangeRate))*100)/100;                    
                        giRow.bcAmount = parseFloat(bcAmt).toFixed(2);
                    } 
                });        
            }
              
            
        }
        $scope.calculateTotalAmount($scope.generalinvoice.GIDtl);
     }
    
    $scope.calculateTCtoBCAmount = function(tcAmount, trIndex, row) {
        debugger;
        if (tcAmount != null) {
            if ($scope.generalinvoice.ExchangeRate != 0 && $scope.generalinvoice.ExchangeRate != ""){
             // var bcAmount = (parseFloat(tcAmount) / $scope.generalinvoice.ExchangeRate).toFixed(2);
              var bcAmount = Math.round(((isNaN(parseFloat( tcAmount, 10))?0: tcAmount) / parseFloat($scope.generalinvoice.ExchangeRate))*100)/100;
               row.bcAmount= isNaN(bcAmount)?0:bcAmount;
            }
            else{
                tcAmount = Math.round(((isNaN(parseFloat( tcAmount, 10))?0: tcAmount))*100)/100;
                row.bcAmount = (parseFloat(tcAmount)).toFixed(2);
            }                
        } else {
            row.bcAmount = 0.0;
            row.tcAmount = 0.0;
        }
        if($scope.generalinvoice.CompanyCode=='C0001'){
            if($scope.generalinvoice.CurrencyName!='USD'){
                row.vatTcAmount=parseFloat((parseFloat(row.bcAmount)*3.6725)*(parseInt(row.vatPerc)/100)).toFixed(2);
                row.vatBcAmount=parseFloat((parseFloat(row.bcAmount))*(parseInt(row.vatPerc)/100)).toFixed(2);
            }else{
                row.vatTcAmount=parseFloat((parseFloat(row.bcAmount))*(parseInt(row.vatPerc)/100)).toFixed(2);
                row.vatBcAmount=parseFloat((parseFloat(row.bcAmount))*(parseInt(row.vatPerc)/100)).toFixed(2);
            }
        }
        $scope.calculateTotalAmount($scope.generalinvoice.GIDtl);
    };

    $scope.calculateBCtoTCAmount = function(bcAmount, trIndex, row) {
        debugger;
        if (bcAmount != null) {
            if ($scope.generalinvoice.ExchangeRate != 0 && $scope.generalinvoice.ExchangeRate != ""){
                //var tcAmt = (parseFloat(bcAmount) * $scope.generalinvoice.ExchangeRate).toFixed(2);
                var tcAmt = Math.round(((isNaN(parseFloat( bcAmount, 10))?0: bcAmount) * parseFloat($scope.generalinvoice.ExchangeRate))*100)/100;
                row.tcAmount =isNaN(tcAmt)?0:tcAmt;
            }                
            else{
                bcAmount = Math.round(((isNaN(parseFloat( bcAmount, 10))?0: bcAmount))*100)/100;
                var tcAmt = (parseFloat(bcAmount)).toFixed(2);
                row.tcAmount = isNaN(tcAmt)?0:tcAmt;
            }
                
        } else {
            row.bcAmount = 0.0;
            row.tcAmount = 0.0;
        }
        if($scope.generalinvoice.CompanyCode=='C0001'){
            if($scope.generalinvoice.CurrencyName!='USD'){
                row.vatTcAmount=parseFloat((parseFloat(row.bcAmount)*3.6725)*(parseInt(row.vatPerc)/100)).toFixed(2);
                row.vatBcAmount=parseFloat((parseFloat(row.bcAmount))*(parseInt(row.vatPerc)/100)).toFixed(2);
            }else{
                row.vatTcAmount=parseFloat((parseFloat(row.bcAmount))*(parseInt(row.vatPerc)/100)).toFixed(2);
                row.vatBcAmount=parseFloat((parseFloat(row.bcAmount))*(parseInt(row.vatPerc)/100)).toFixed(2);
            }
        }
        $scope.calculateTotalAmount($scope.generalinvoice.GIDtl);
    };
    
    $scope.calculateTotalAmount = function(tables) {
        debugger;
        var TotalBCamount = 0.0, TotalTCamount = 0.0;
        angular.forEach(tables, function(row, index) {
            TotalBCamount = (parseFloat(TotalBCamount) + parseFloat(row.bcAmount)).toFixed(2);
            TotalTCamount = (parseFloat(TotalTCamount) + parseFloat(row.tcAmount)).toFixed(2);
            if($scope.generalinvoice.CompanyCode=='C0001'){
            TotalBCamount = (parseFloat(TotalBCamount) + parseFloat(row.vatBcAmount)).toFixed(2);
            TotalTCamount = (parseFloat(TotalTCamount) + parseFloat(row.vatTcAmount)).toFixed(2);
            }

        });
        $scope.generalinvoice.TotalBCamount = TotalBCamount;
        $scope.generalinvoice.TotalTCamount = TotalTCamount;
    };
    
    $scope.getEdit = function(sInvoiceNo) {
        var url = 'app/generalinvoice/editMiscInvoice?generalInvoiceNo=' + sInvoiceNo;
        $http.get(url).success(function(result) {
            debugger;
//            $scope.generalinvoice.InvoiceDate = result.InvoiceDate;
            $scope.generalinvoice.bLlist= result.bLlist;
            $scope.customerList= result.customerList;
            $scope.mloList= result.mloList;
          
            $timeout(function() {
//                $scope.InvoiceDate = result.InvoiceDate;
                $scope.voyagehdrList= result.voyageList;
                $scope.PorthdrList= result.portList;
                $scope.VesselhdrList= result.vesselList;
            }, 1000);

            
           
            console.log(result.portList);

            $scope.generalinvoice.BlRelated = result.BlRelated;
            $scope.generalinvoice.Company = result.Company;
          
            $scope.generalinvoice.CompanyCode = result.CompanyCode;
            $scope.generalinvoice.CurrencyCode = result.CurrencyCode;
            $scope.generalinvoice.CurrencyName = result.CurrencyName;
            $scope.generalinvoice.CustomerCode = result.CustomerCode;
            $scope.generalinvoice.CustomerName = result.CustomerName;
            $scope.generalinvoice.ExchangeRate = result.ExchangeRate;
            $scope.generalinvoice.InvoiceDate = invoiceFormattedDate;
            $scope.generalinvoice.InvoiceNo = result.InvoiceNo;
//            alert(result.Pol)
           // $scope.generalinvoice.MloCode = result.MloName;
            $scope.generalinvoice.MloName = result.MloName;
            $scope.generalinvoice.Pod = result.Pod;
            $scope.generalinvoice.Pol = result.Pol;
            $scope.generalinvoice.Port = result.Port;
            $scope.generalinvoice.Voyage = result.Voyage;
            $scope.generalinvoice.PortSequence = result.PortSequence;
            $scope.generalinvoice.ServiceCode = result.ServiceCode;
            $scope.generalinvoice.ServiceName = result.ServiceName;
            $scope.generalinvoice.Subject = result.Subject;
            $scope.generalinvoice.InvoiceDate = result.InvoiceDate;
            /*$scope.generalinvoice.TotalBCamount = result.TotalBCamount;
            $scope.generalinvoice.TotalTCamount = result.TotalTCamount;*/
            $scope.generalinvoice.Unit20 = result.Unit20;
            $scope.generalinvoice.Unit40 = result.Unit40;
            //$scope.generalinvoice.VesselCode = result.VesselCode;
            $scope.generalinvoice.VesselName = result.VesselName;
         
           
           // $scope.getcurrencyValues($scope.generalinvoice.CurrencyName);
            var date= result.InvoiceDate;
            var d=new Date(date.split("-").reverse().join("/"));
            var dd=d.getDate();
            var mm=d.getMonth()+1;
            var yy=d.getFullYear();
            var invoiceFormattedDate=dd+"/"+mm+"/"+yy;
            
      
            
            $scope.generalinvoice.GIDtl = result.GIDtl;
            
            $scope.calculateTotalAmount($scope.generalinvoice.GIDtl);

        }).error(function(result) {
            logger.logError("Error Please Try Again");
        });

    }

    var InvoiceNo=$stateParams.InvoiceNo;
    if(InvoiceNo == undefined || InvoiceNo == null || InvoiceNo ==""){
        $scope.generalinvoice.isEdit=false;
    }else{
        $scope.generalinvoice.isEdit =true;
        $scope.getEdit(InvoiceNo);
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

});

app.controller('miscellaneousInvoiceViewCtrl', function($scope, $window, $rootScope, $location, $filter, $http, logger, 
        $log, ngDialog, $modal, utilsService, ListService, $stateParams,$timeout,validationService,toaster,$state) {
    
    $scope.generalinvoice = {
            invoiceNo:'', invoiceDate:'', company:'', companyCode:'', blRelated:'', customerName:'', QuotationNumber:'', customerCode:'',
            mloCode:'', mloName:'', subject:'', currencyName:'', currencyCode:'', exchangeRate:'',
            voyage:'', vesselCode:'', vesselName:'', serviceCode:'', serviceName:'', unit20:'', unit40:'', pol:'', pod:'',
            sailingDate:'', bl:'', port:'', portSequence:'', accountHeadName:'', accountHeadCode:'', 
            TotalBCamount:'', TotalTCamount:'', giDtl:[],

            customerAddress:'', customerPhoneNo:'', customerFaxNo:'', customerEmail:'', companyAddress:'',
            companyPhoneNo:'', companyFaxNo:'', companyEmail:'', companyCurrency:'',
        }
    
    $scope.generalInvoiceDtlList = function() {
        var giRow = {
                select : '',
                subAccountCode: '',  subGroupCode: '', accountHead : '', narration : '', bcAmount : '',narrationgl:'',
                tcAmount : '', voyageCode : '', vesselCode : '', sectorCode : '', employeeCode :'',
                portCode :'', portSequence :'', departmentCode :'', agentCode :'', countryCode :'',
                customerCode:'', supplierCode:'', designationCode:'', costCenter :'', companyCode:'',
                quantityGO:'', quantityFO:'', 
                isVoyage :false, isVessel :false, isService:false, isEmployee:false, isPort:false,
                isDepartment:false, isAgent:false, isLocation:false, isCustomer:false, isSupplier:false,
                isDesignation:false, isCostCenter:false, isCompany:false, isQuantityGO:false, isQuantityFO:false,
                isPortSequence:false, isSubAccountCode :false,
                attributeList :[]
        };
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
    $scope.generalInvoiceDtlList();
    $scope.viewDisable =true;
    var invoiceNo=$stateParams.invoiceNo;
    if(invoiceNo == undefined || invoiceNo == null || invoiceNo ==""){
        $scope.viewDisable=false;
    }else{
     
            var url = 'app/generalinvoice/MiscInvoiceView?invoiceNo=' + invoiceNo;
            $http.get(url).success(function(result) {
                debugger;
                console.log(result);
                $scope.generalinvoice = result;
            }).error(function(result) {
                logger.logError("Error Please Try Again");
            });
    }
    
    $scope.generalInvoiceTable = false;
   
    var invoiceNo1=$stateParams.invoiceNo1;
    if(invoiceNo1 == undefined || invoiceNo1 == null || invoiceNo1 ==""){
        $scope.viewDisable=false;
    }else{
        debugger;
        $scope.generalInvoiceTable = true;
            var url = 'app/generalinvoice/MiscInvoiceView?invoiceNo=' + invoiceNo1;
            $http.get(url).success(function(result) {
                debugger;
                console.log(result);
                $scope.generalinvoice = result;
            }).error(function(result) {
                logger.logError("Error Please Try Again");
            });
    }
    
    $scope.cancel1 = function() {
        $state.go('app.reports.finance.invoiceInformation');
    };
    
    /**
     * print
     */
    $scope.printGeneralInvoiceDiv = function(invoiceNo){
        
        console.log("print invoice")
        var url = 'app/generalinvoice/printMiscInvoice?invoiceNo=' + invoiceNo;
        var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();   
     }

    $scope.cancel = function() {
        $location.path("/invoice/miscellaneousinvoice/list");
    };
});

app.service("ListService", function($http, $q) {

    this.getCustomerList = function() {
        var customerList = $q.defer();
        $http.get('app/generalinvoice/getCustomerList').success(function(data) {
            customerList.resolve(data);
        }).error(function(data) {
            customerList.reject("Failed to get Customer List");
        });
        return customerList.promise;
    }

//    this.getCustomerListByVoyage = function(VoyageCode) {
//        var customerList = $q.defer();
//        $http.get('app/generalinvoice/getCustomerListByVoyage?VoyageCode=' + VoyageCode).success(function(data) {
//            customerList.resolve(data);
//        }).error(function(data) {
//            customerList.reject("Failed to get Customer List");
//        });
//        return customerList.promise;
//    }
    
    this.getMloList = function(customerCode,pol) {
        var mloList = $q.defer();
//        $http.get('app/generalinvoice/getMloList?CustomerCode=' + customerCode+'&pol=' +pol).success(function(data) {
        $http.get('app/generalinvoice/getMLOMisc').success(function(data) {
            mloList.resolve(data);
            

        }).error(function(data) {

            mloList.reject("Failed to get Mlo List");

        });
        return mloList.promise;
    }

    this.getVesselList = function() {
        var voyageList = $q.defer();
        $http.get('app/generalinvoice/getVesselList').success(function(data) {
            voyageList.resolve(data);

        }).error(function(data) {

            voyageList.reject("Failed to get Voyage Vessel List");

        });
        return voyageList.promise;
    }
    this.getVoyageList = function(vesselCode) {
        var voyageList = $q.defer();
        $http.get('app/commonUtility/voyageList?vesselCode='+vesselCode).success(function(data) {
            voyageList.resolve(data);

        }).error(function(data) {

            voyageList.reject("Failed to get Voyage Vessel List");

        });
        return voyageList.promise;
    }

    this.getQuotationList = function(CustomerName,Pol,Pod) {
        var quotationList = $q.defer();
        $http.get('app/generalinvoice/getQuotationList?customerName=' +CustomerName +'&pol=' +Pol +'&pod=' +Pod).success(function(data) {
            quotationList.resolve(data);
        }).error(function(data) {
            quotationList.reject("Failed to get Quotation List");
        });
        return quotationList.promise;
    }
    
    this.getCompanyCurrency = function(companyCode) {
        var voyageList = $q.defer();
        $http.get('app/generalinvoice/getVoyageList?vesselCode=' + vesselCode).success(function(data) {
            voyageList.resolve(data);

        }).error(function(data) {

            voyageList.reject("Failed to get Voyage Vessel List");

        });
        return voyageList.promise;
    }
    
    this.getBlList = function(VoyageId,pol,customer) {
        var blList = $q.defer();
        $http.get('app/generalinvoice/getBlList?voyageCode=' + VoyageId+'&pol=' +pol+'&customer='+customer).success(function(data) {
            blList.resolve(data);

        }).error(function(data) {

            blList.reject("Failed to get Mlo List");

        });
        return blList.promise;
    }

    this.getPortList = function(VoyageId) {

        var portList = $q.defer();
        $http.get('app/generalinvoice/getportList?voyageCode=' + VoyageId).success(function(data) {
            portList.resolve(data);

        }).error(function(data) {

            portList.reject("Failed to get portList List");

        });
        return portList.promise;
    }
    
    this.getSubAccountList = function(){
        var subAccountList = $q.defer();
        $http.get('app/commonUtility/getSubAccountCodeList').success(function(datas) {
            subAccountList.resolve(datas.commonUtilityBean);
        }).error(function(data) {
            subAccountList.reject("Failed to get Sub Account Code List");
        });
        return subAccountList.promise;
    }
    
    this.getAccountHeadList = function() {

        var accountHeadList = $q.defer();
        $http.get('app/generalinvoice/getAccountHeadListRevenue').success(function(data) {
            debugger;
            accountHeadList.resolve(data);

        }).error(function(data) {

            accountHeadList.reject("Failed to get Account head List");

        });
        return accountHeadList.promise;
    }
    
    

    this.getDateInDDMMYYYY = function convert(str) {
        var date = new Date(str), mnth = ("0" + (date.getMonth() + 1)).slice(-2), day = ("0" + date.getDate()).slice(-2);
        return [ day, mnth, date.getFullYear() ].join("-");
    }
});

app.controller('GItableCtrl', function($scope,$http, $filter,logger){
    debugger;
    $scope.$watch('generalinvoice.GIDtl[trIndex].voyageCode', function(newValue, oldValue) {
        debugger;
        if (newValue != '' && newValue != undefined) {
                $http.get('app/commonUtility/getVesselService?voyageCode='+newValue).success(function(datas) {
                    $scope.generalinvoice.GIDtl[$scope.$index].vesselCode=datas.vesselCode;
                    $scope.generalinvoice.GIDtl[$scope.$index].sectorCode=datas.sectorCode;
                    }).error(function(datas) {
                });
       
        }
    });
    
    
    $scope.$watch('generalinvoice.GIDtl[trIndex].vatPerc', function(newValue, oldValue) {
      
        debugger;
        if (newValue != '' && newValue != undefined) {
            if($scope.generalinvoice.GIDtl[$scope.$index].bcAmount!='' && $scope.generalinvoice.GIDtl[$scope.$index].tcAmount!=null && $scope.generalinvoice.GIDtl[$scope.$index].tcAmount!=undefined){                  
                if($scope.generalinvoice.CurrencyName!='USD'){
                    $scope.generalinvoice.GIDtl[$scope.$index].vatTcAmount =  parseFloat((parseFloat($scope.generalinvoice.GIDtl[$scope.$index].bcAmount)*3.6725)*(parseInt(newValue)/100)).toFixed(2);
                    $scope.generalinvoice.GIDtl[$scope.$index].vatBcAmount =  parseFloat((parseFloat($scope.generalinvoice.GIDtl[$scope.$index].bcAmount))*(parseInt(newValue)/100)).toFixed(2);
                    }
                   else{
                       $scope.generalinvoice.GIDtl[$scope.$index].vatTcAmount =  parseFloat((parseFloat($scope.generalinvoice.GIDtl[$scope.$index].bcAmount))*(parseInt(newValue)/100)).toFixed(2);
                       $scope.generalinvoice.GIDtl[$scope.$index].vatBcAmount =  parseFloat((parseFloat($scope.generalinvoice.GIDtl[$scope.$index].bcAmount))*(parseInt(newValue)/100)).toFixed(2);}
                    }
              $scope.calculateTotalAmount($scope.generalinvoice.GIDtl);
       }
      
    });
    
    $scope.$watch('generalinvoice.GIDtl[trIndex].accountHead', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.generalinvoice.GIDtl[$scope.$index].voyageCode = $scope.generalinvoice.Voyage;
            $scope.generalinvoice.GIDtl[$scope.$index].vesselCode = $scope.generalinvoice.VesselName;
            $scope.generalinvoice.GIDtl[$scope.$index].sectorCode = $scope.generalinvoice.ServiceName;
             if($scope.generalinvoice.CompanyCode=='C0001'){
       
            var acc=[];
            acc.push($scope.generalinvoice.GIDtl[$scope.$index]);
            var obj=angular.copy($scope.generalinvoice);
            obj.GIDtl =acc;
            $http.post('app/generalinvoice/vatAccount',obj).success(function(datas) {
          if(datas.success==true){
              
              if($scope.generalinvoice.GIDtl[$scope.$index].tcAmount=='' || $scope.generalinvoice.GIDtl[$scope.$index].tcAmount==null || $scope.generalinvoice.GIDtl[$scope.$index].tcAmount==undefined){                  
                  $scope.generalinvoice.GIDtl[$scope.$index].tcAmount = 0;                
              }
              if($scope.generalinvoice.GIDtl[$scope.$index].bcAmount=='' || $scope.generalinvoice.GIDtl[$scope.$index].bcAmount==null || $scope.generalinvoice.GIDtl[$scope.$index].bcAmount==undefined){                  
                  $scope.generalinvoice.GIDtl[$scope.$index].bcAmount = 0;                
              }
              $scope.generalinvoice.GIDtl[$scope.$index].vatAccount = datas.bGeneralInvoice.vatAccount;
              $scope.generalinvoice.GIDtl[$scope.$index].vatType = datas.bGeneralInvoice.vatType;
              $scope.generalinvoice.GIDtl[$scope.$index].vatTcAmount =  datas.bGeneralInvoice.vatTcAmount;
              $scope.generalinvoice.GIDtl[$scope.$index].vatBcAmount =  datas.bGeneralInvoice.vatBcAmount;
              $scope.generalinvoice.GIDtl[$scope.$index].vatPerc =  parseInt(datas.bGeneralInvoice.vatPerc).toString();
            
            }else if(datas.success==false){
              $scope.generalinvoice.GIDtl[$scope.$index].accountHead='';
             // logger.logError(datas.message);
              }
                }).error(function(datas) {
            });
            
            }
            if(newValue == '10080001'){
                $scope.generalinvoice.GIDtl[$scope.$index].isSubAccountCode =true;
                $http.get('app/commonUtility/getSubAccountCodeListTradeDebtors').success(function(datas) {
                    $scope.generalinvoice.GIDtl[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                });
            }else if(newValue == '20010001' || newValue == '10040004'){
                $scope.generalinvoice.GIDtl[$scope.$index].isSubAccountCode =true;
                $http.get('app/commonUtility/getSubAccountCodeListTradeCreditors').success(function(datas) {
                    $scope.generalinvoice.GIDtl[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                });   
            }else if(newValue == '20010004'){
                $scope.generalinvoice.GIDtl[$scope.$index].isSubAccountCode =true;
                $http.get('app/commonUtility/getJvPartnerAccount').success(function(datas) {
                    $scope.generalinvoice.GIDtl[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                });   
            }else if(newValue == '10070001'){
                
                $scope.generalinvoice.GIDtl[$scope.$index].isSubAccountCode =true;
                $http.get('app/commonUtility/getStaffListForAdvances').success(function(datas) {
                    $scope.generalinvoice.GIDtl[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                });   
            }else if(newValue == '10090017'){
                $scope.generalinvoice.GIDtl[$scope.$index].isSubAccountCode =true;
                $http.get('app/commonUtility/getonlySupplier').success(function(datas) {
                    $scope.generalinvoice.GIDtl[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                });   
            }else{
                $scope.generalinvoice.GIDtl[$scope.$index].subAccountCodeList=[];
                $scope.generalinvoice.GIDtl[$scope.$index].isSubAccountCode =false;
            }
            
                $http.get('app/commonUtility/getAttributesList?accountCode='+newValue).success(function(datas) {
                $scope.generalinvoice.GIDtl[$scope.$index].attributeList=datas;
                if(newValue==oldValue){
                    $scope.isOnChange =false;
                }else{
                    $scope.isOnChange =true;
                }
                if(!$scope.generalinvoice.isEdit || $scope.isOnChange)    {
                     
//                $scope.generalinvoice.GIDtl[$scope.$index].voyageCode='';
//                $scope.generalinvoice.GIDtl[$scope.$index].vesselCode='';
//                $scope.generalinvoice.GIDtl[$scope.$index].sectorCode='';
                $scope.generalinvoice.GIDtl[$scope.$index].employeeCode='';
                $scope.generalinvoice.GIDtl[$scope.$index].portCode='';
                $scope.generalinvoice.GIDtl[$scope.$index].portSequence='';
                $scope.generalinvoice.GIDtl[$scope.$index].departmentCode='';
                $scope.generalinvoice.GIDtl[$scope.$index].agentCode='';
                $scope.generalinvoice.GIDtl[$scope.$index].countryCode='';
                $scope.generalinvoice.GIDtl[$scope.$index].customerCode='';
                $scope.generalinvoice.GIDtl[$scope.$index].supplierCode='';
                $scope.generalinvoice.GIDtl[$scope.$index].designationCode='';
                $scope.generalinvoice.GIDtl[$scope.$index].costCenter='';
                $scope.generalinvoice.GIDtl[$scope.$index].companyCode='';
                $scope.generalinvoice.GIDtl[$scope.$index].quantityGO='';
                $scope.generalinvoice.GIDtl[$scope.$index].quantityFO='';
                }
                
                $scope.generalinvoice.GIDtl[$scope.$index].isVoyage=false;
                $scope.generalinvoice.GIDtl[$scope.$index].isVessel=false;
                $scope.generalinvoice.GIDtl[$scope.$index].isService=false;
                $scope.generalinvoice.GIDtl[$scope.$index].isEmployee=false;
                $scope.generalinvoice.GIDtl[$scope.$index].isPort=false;
                $scope.generalinvoice.GIDtl[$scope.$index].isDepartment=false;
                $scope.generalinvoice.GIDtl[$scope.$index].isAgent=false;
                $scope.generalinvoice.GIDtl[$scope.$index].isLocation=false;
                $scope.generalinvoice.GIDtl[$scope.$index].isCustomer=false;
                $scope.generalinvoice.GIDtl[$scope.$index].isSupplier=false;
                $scope.generalinvoice.GIDtl[$scope.$index].isDesignation=false;
                $scope.generalinvoice.GIDtl[$scope.$index].isCostCenter=false;
                $scope.generalinvoice.GIDtl[$scope.$index].isCompany=false;
                $scope.generalinvoice.GIDtl[$scope.$index].isQuantityGO=false;
                $scope.generalinvoice.GIDtl[$scope.$index].isQuantityFO=false;
                $scope.generalinvoice.GIDtl[$scope.$index].isPortSequence=false;
             
                // code added for mandatory
                $scope.generalinvoice.GIDtl[$scope.$index].isVoyageMan=false;
                $scope.generalinvoice.GIDtl[$scope.$index].isVesselMan=false;
                $scope.generalinvoice.GIDtl[$scope.$index].isServiceMan=false;
                $scope.generalinvoice.GIDtl[$scope.$index].isEmployeeMan=false;
                $scope.generalinvoice.GIDtl[$scope.$index].isPortMan=false;
                $scope.generalinvoice.GIDtl[$scope.$index].isDepartmentMan=false;
                $scope.generalinvoice.GIDtl[$scope.$index].isAgentMan=false;
                $scope.generalinvoice.GIDtl[$scope.$index].isLocationMan=false;
                $scope.generalinvoice.GIDtl[$scope.$index].isCustomerMan=false;
                $scope.generalinvoice.GIDtl[$scope.$index].isSupplierMan=false;
                $scope.generalinvoice.GIDtl[$scope.$index].isDesignationMan=false;
                $scope.generalinvoice.GIDtl[$scope.$index].isCostCenterMan=false;
                $scope.generalinvoice.GIDtl[$scope.$index].isQuantityGOMan=false;
                $scope.generalinvoice.GIDtl[$scope.$index].isQuantityFOMan=false;
                $scope.generalinvoice.GIDtl[$scope.$index].isPortSequenceMan=false;
                
                angular.forEach($scope.generalinvoice.GIDtl[$scope.$index].attributeList, function(row, rowindex) {
                    debugger;
                    if(row.attributeName == "Voyage"){
                        $scope.generalinvoice.GIDtl[$scope.$index].isVoyage=true;                       
                       /* if($scope.generalinvoice.Voyage !='')
                            $scope.generalinvoice.GIDtl[$scope.$index].voyageCode=$scope.generalinvoice.Voyage;*/
                        console.log("row.isMandatory" +row.isMandatory)
                        if(row.isMandatory == 'Y'){
                            if($scope.isOwner)
                                $scope.generalinvoice.GIDtl[$scope.$index].isVoyageMan=false;
                            else
                                $scope.generalinvoice.GIDtl[$scope.$index].isVoyageMan=true;
                        }
                    }else if(row.attributeName == "Vessel"){
                        $scope.generalinvoice.GIDtl[$scope.$index].isVessel=true;
                        
                        /*if($scope.generalinvoice.VesselName!='')
                            $scope.generalinvoice.GIDtl[$scope.$index].vesselCode =$scope.generalinvoice.VesselName;*/
                        
                        if(row.isMandatory == 'Y'){
                            if($scope.isOwner)
                                $scope.generalinvoice.GIDtl[$scope.$index].isVesselMan=false;
                            else
                                $scope.generalinvoice.GIDtl[$scope.$index].isVesselMan=true;
                        }
                    }else if(row.attributeName == "Service"){
                        $scope.generalinvoice.GIDtl[$scope.$index].isService=true;
                        if(row.isMandatory == 'Y'){
                            if($scope.isOwner)
                                $scope.generalinvoice.GIDtl[$scope.$index].isServiceMan=false;
                            else
                                $scope.generalinvoice.GIDtl[$scope.$index].isServiceMan=true;
                        }
                    }else if(row.attributeName == "Employee"){
                        $scope.generalinvoice.GIDtl[$scope.$index].isEmployee=true;
                       /* if(row.isMandatory == 'Y'){
                            $scope.generalinvoice.GIDtl[$scope.$index].isEmployeeMan=true;
                        }*/
                    }else if(row.attributeName == "Port"){
                        $scope.generalinvoice.GIDtl[$scope.$index].isPort=true;
                        /*if(row.isMandatory == 'Y'){
                            $scope.generalinvoice.GIDtl[$scope.$index].isPortMan=true;
                        }*/
                    }else if(row.attributeName == "Department"){
                        $scope.generalinvoice.GIDtl[$scope.$index].isDepartment=true;
                        /*if(row.isMandatory == 'Y'){
                            $scope.generalinvoice.GIDtl[$scope.$index].isDepartmentMan=true;
                        }*/
                    }else if(row.attributeName == "Agent"){
                        $scope.generalinvoice.GIDtl[$scope.$index].isAgent=true;
                      /*  if(row.isMandatory == 'Y'){
                            $scope.generalinvoice.GIDtl[$scope.$index].isAgentMan=true;
                        }*/
                    }else if(row.attributeName == "Location"){
                        $scope.generalinvoice.GIDtl[$scope.$index].isLocation=true;
                       /* if(row.isMandatory == 'Y'){
                            $scope.generalinvoice.GIDtl[$scope.$index].isLocationMan=true;
                        }*/
                    }else if(row.attributeName == "Customer"){
                        $scope.generalinvoice.GIDtl[$scope.$index].isCustomer=true;
                       /* if(row.isMandatory == 'Y'){
                            $scope.generalinvoice.GIDtl[$scope.$index].isCustomerMan=true;
                        }*/
                    }else if(row.attributeName == "Supplier"){
                        $scope.generalinvoice.GIDtl[$scope.$index].isSupplier=true;
                       /* if(row.isMandatory == 'Y'){
                            $scope.generalinvoice.GIDtl[$scope.$index].isSupplierMan=true;
                        }*/
                    }else if(row.attributeName == "Designation"){
                        $scope.generalinvoice.GIDtl[$scope.$index].isDesignation=true;
                     /*   if(row.isMandatory == 'Y'){
                            $scope.generalinvoice.GIDtl[$scope.$index].isDesignationMan=true;
                        }*/
                    }else if(row.attributeName == "Cost Center"){
                        $scope.generalinvoice.GIDtl[$scope.$index].isCostCenter=true;
                      /*  if(row.isMandatory == 'Y'){
                            $scope.generalinvoice.GIDtl[$scope.$index].isCostCenterMan=true;
                        }*/
                    }else if(row.attributeName == "Company"){
                        $scope.generalinvoice.GIDtl[$scope.$index].isCompany=true;
                       /* if(row.isMandatory == 'Y'){
                            $scope.generalinvoice.GIDtl[$scope.$index].isCompanyMan=true;
                        }*/
                    }else if(row.attributeName == "Quantity (MT) GO"){
                        $scope.generalinvoice.GIDtl[$scope.$index].isQuantityGO=true;
                        /*if(row.isMandatory == 'Y'){
                            $scope.generalinvoice.GIDtl[$scope.$index].isQuantityGOMan=true;
                        }*/
                    }else if(row.attributeName == "Quantity (MT) FO"){
                        $scope.generalinvoice.GIDtl[$scope.$index].isQuantityFO=true;
                       /* if(row.isMandatory == 'Y'){
                            $scope.generalinvoice.GIDtl[$scope.$index].isQuantityFOMan=true;
                        }*/
                    }else if(row.attributeName == "Port with Sequence"){
                        $scope.generalinvoice.GIDtl[$scope.$index].isPortSequence=true;
                        /*if(row.isMandatory == 'Y'){
                            $scope.generalinvoice.GIDtl[$scope.$index].isPortSequenceMan=true;
                        }*/
                    }
                    });
                }).error(function(datas) {
            });
        }else{
            $scope.generalinvoice.GIDtl[$scope.$index].subAccountCodeList=[];
        
        }
    });
});
app.controller('GItableViewCtrl', function($scope,$http, $filter,logger){
    
    $scope.$watch('generalinvoice.giDtl[trIndex].accountHead', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
           
            
            if(newValue == '10080001'){
                $http.get('app/commonUtility/getSubAccountCodeListTradeDebtors').success(function(datas) {
                    $scope.generalinvoice.giDtl[$scope.$index].subAccountCodeList = datas;
                    $scope.generalinvoice.giDtl[$scope.$index].isSubAccountCode =true;
                    }).error(function(datas) {
                });
            }else if(newValue == '20010001' || newValue == '10040004'){
                $http.get('app/commonUtility/getSubAccountCodeListTradeCreditors').success(function(datas) {
                    $scope.generalinvoice.giDtl[$scope.$index].subAccountCodeList = datas;
                    $scope.generalinvoice.giDtl[$scope.$index].isSubAccountCode =true;
                    }).error(function(datas) {
                });   
            }else if(newValue == '20010004'){
                $http.get('app/commonUtility/getJvPartnerAccount').success(function(datas) {
                    $scope.generalinvoice.GIDtl[$scope.$index].subAccountCodeList = datas;
                    $scope.generalinvoice.giDtl[$scope.$index].isSubAccountCode =true;
                    }).error(function(datas) {
                });   
            }else if(newValue == '10070001'){
                $http.get('app/commonUtility/getStaffListForAdvances').success(function(datas) {
                    $scope.generalinvoice.giDtl[$scope.$index].subAccountCodeList = datas;
                    $scope.generalinvoice.giDtl[$scope.$index].isSubAccountCode =true;
                    }).error(function(datas) {
                });   
            }else{
                $scope.generalinvoice.giDtl[$scope.$index].subAccountCodeList=[];
                $scope.generalinvoice.giDtl[$scope.$index].isSubAccountCode =false;
            }
            
                debugger;
                $http.get('app/commonUtility/getAttributesList?accountCode='+newValue).success(function(datas) {
                $scope.generalinvoice.giDtl[$scope.$index].attributeList=datas;
                if(newValue==oldValue){
                    $scope.isOnChange =false;
                }else{
                    $scope.isOnChange =true;
                }
                if(!$scope.viewDisable || $scope.isOnChange){
//                    $scope.generalinvoice.giDtl[$scope.$index].voyageCode='';
//                    $scope.generalinvoice.giDtl[$scope.$index].vesselCode='';
//                   $scope.generalinvoice.giDtl[$scope.$index].sectorCode='';
                    $scope.generalinvoice.giDtl[$scope.$index].employeeCode='';
                    $scope.generalinvoice.giDtl[$scope.$index].portCode='';
                    $scope.generalinvoice.giDtl[$scope.$index].portSequence='';
                    $scope.generalinvoice.giDtl[$scope.$index].departmentCode='';
                    $scope.generalinvoice.giDtl[$scope.$index].agentCode='';
                    $scope.generalinvoice.giDtl[$scope.$index].countryCode='';
                    $scope.generalinvoice.giDtl[$scope.$index].customerCode='';
                    $scope.generalinvoice.giDtl[$scope.$index].supplierCode='';
                    $scope.generalinvoice.giDtl[$scope.$index].designationCode='';
                    $scope.generalinvoice.giDtl[$scope.$index].costCenter='';
                    $scope.generalinvoice.giDtl[$scope.$index].companyCode='';
                    $scope.generalinvoice.giDtl[$scope.$index].quantityGO='';
                    $scope.generalinvoice.giDtl[$scope.$index].quantityFO='';
                }
                
                $scope.generalinvoice.giDtl[$scope.$index].isVoyage=false;
                $scope.generalinvoice.giDtl[$scope.$index].isVessel=false;
                $scope.generalinvoice.giDtl[$scope.$index].isService=false;
                $scope.generalinvoice.giDtl[$scope.$index].isEmployee=false;
                $scope.generalinvoice.giDtl[$scope.$index].isPort=false;
                $scope.generalinvoice.giDtl[$scope.$index].isDepartment=false;
                $scope.generalinvoice.giDtl[$scope.$index].isAgent=false;
                $scope.generalinvoice.giDtl[$scope.$index].isLocation=false;
                $scope.generalinvoice.giDtl[$scope.$index].isCustomer=false;
                $scope.generalinvoice.giDtl[$scope.$index].isSupplier=false;
                $scope.generalinvoice.giDtl[$scope.$index].isDesignation=false;
                $scope.generalinvoice.giDtl[$scope.$index].isCostCenter=false;
                $scope.generalinvoice.giDtl[$scope.$index].isCompany=false;
                $scope.generalinvoice.giDtl[$scope.$index].isQuantityGO=false;
                $scope.generalinvoice.giDtl[$scope.$index].isQuantityFO=false;
                $scope.generalinvoice.giDtl[$scope.$index].isPortSequence=false;
             
                angular.forEach($scope.generalinvoice.giDtl[$scope.$index].attributeList, function(row, rowindex) {
                    if(row.attributeName == "Voyage"){
                        $scope.generalinvoice.giDtl[$scope.$index].isVoyage=true;
                    }else if(row.attributeName == "Vessel"){
                        $scope.generalinvoice.giDtl[$scope.$index].isVessel=true;
                    }else if(row.attributeName == "Service"){
                        $scope.generalinvoice.giDtl[$scope.$index].isService=true;
                    }else if(row.attributeName == "Employee"){
                        $scope.generalinvoice.giDtl[$scope.$index].isEmployee=true;
                    }else if(row.attributeName == "Port"){
                        $scope.generalinvoice.giDtl[$scope.$index].isPort=true;
                    }else if(row.attributeName == "Department"){
                        $scope.generalinvoice.giDtl[$scope.$index].isDepartment=true;
                    }else if(row.attributeName == "Agent"){
                        $scope.generalinvoice.giDtl[$scope.$index].isAgent=true;
                    }else if(row.attributeName == "Location"){
                        $scope.generalinvoice.giDtl[$scope.$index].isLocation=true;
                    }else if(row.attributeName == "Customer"){
                        $scope.generalinvoice.giDtl[$scope.$index].isCustomer=true;
                    }else if(row.attributeName == "Supplier"){
                        $scope.generalinvoice.giDtl[$scope.$index].isSupplier=true;
                    }else if(row.attributeName == "Designation"){
                        $scope.generalinvoice.giDtl[$scope.$index].isDesignation=true;
                    }else if(row.attributeName == "Cost Center"){
                        $scope.generalinvoice.giDtl[$scope.$index].isCostCenter=true;
                    }else if(row.attributeName == "Company"){
                        $scope.generalinvoice.giDtl[$scope.$index].isCompany=true;
                    }else if(row.attributeName == "Quantity (MT) GO"){
                        $scope.generalinvoice.giDtl[$scope.$index].isQuantityGO=true;
                    }else if(row.attributeName == "Quantity (MT) FO"){
                        $scope.generalinvoice.giDtl[$scope.$index].isQuantityFO=true;
                    }else if(row.attributeName == "Port with Sequence"){
                        $scope.generalinvoice.giDtl[$scope.$index].isPortSequence=true;
                    }
                    });
                }).error(function(datas) {
            });
        }else{
            $scope.generalinvoice.giDtl[$scope.$index].subAccountCodeList=[];
        
        }
    });
    
    
});
