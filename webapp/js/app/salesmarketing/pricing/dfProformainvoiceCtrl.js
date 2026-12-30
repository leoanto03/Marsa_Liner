'use strict';
app.controller('dfProformaInvoiceCtrl', function($scope, $stateParams, $controller ,$window, $rootScope, $location, $http, logger, $log, 
        ngDialog, $modal, utilsService, $state) {

    $scope.dataLoopCount = 0;
    $scope.from = 0;
    $scope.to = 100;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.chkvoyage = true;
    
    $scope.generalinvoice = {
            chkvoyage:'',
    }
    $scope.generalinvoice.chkvoyage=true;
    
     $scope.getPendingApprovalList = function() {
		$state.go('app.finance.invoice.generalinvoicedraft');
	}
	
    
$scope.currentURL=$location.protocol() + '://'+ $location.host() +':'+  $location.port()+"/#" +$location.path();
    
    if(window.localStorage.getItem('giv_list')==$scope.currentURL){
        alert('window ' + $scope.currentURL + ' is already opened');
       // window.focus();
        //window.open($rootScope.currentURL,'_self').close();
      
       // window.close();
       // localStorage.removeItem('purchaseIv');
    }else{
        window.localStorage.setItem('giv', $scope.currentURL);
        window.localStorage.removeItem('giv');
    }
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
        var url = 'app/dfProformainvoice/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            console.log("data");
            console.log(data);
            if (data.success == true) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lGeneralInvoiceList);
                $scope.payerList = data.payerList;

            }
        });
    };

     $scope.getTranslationList();
    $scope.getGIListAll = function() {
        var start = new Date().getTime(); 
        debugger;
        console.log("form code 1")
        console.log($('#form_code_id').val())
        $scope.GeneralInvoiceList = [];
        var url = 'app/generalinvoice/getGIListAll?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode='+$('#form_code_id').val();
            $http.get(url).success(function(data) {
            debugger;
            console.log("data:::::::::::::::::GIListAll:::::::::::");
            $('#loading-bar-spinner').show();
            if (data.success == true) {
                debugger
            $scope.rowCollection = data.lGeneralInvoiceList;
            $scope.payerList = data.payerList;
            console.log("full list");
            console.log($scope.rowCollection);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
       
    };
    
    $http.get('app/commonUtility/getCustomerList').success(function(datas) {
        $scope.customerList = datas;
        }).error(function(datas) {
    });
    
    $http.get('app/commonUtility/getVesselList').success(function(datas) {
        $scope.vesselList = datas;
        }).error(function(datas) {
    });
    
   /* var url = 'app/invoice/getVesselList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
    $http.get(url).success(function(data) {
        console.log($scope.payerList);
        $scope.vesselList = data.vesselList;
        $scope.payerList = data.payerList;

        console.log("$scope.payerList");
        console.log($scope.payerList);
        $scope.customerList = data.customerList;
    });*/

    
    $scope.$watch('generalinvoice.vesselid', function(newValue, oldValue) {
        $scope.generalinvoice.voyageCode = '';
        if ($scope.generalinvoice.vesselid != '') {
            $scope.generalinvoice.vessel = $scope.vesselObj.text;
            $http.get('app/commonUtility/voyageList?vesselCode='+ $scope.generalinvoice.vesselid).success(function(data) {
                $scope.voyageList = data;
            });
        } else {
            $scope.generalinvoice.vessel = '';
        }
    })

    $scope.$watch('generalinvoice.voyageCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/PHCInvoice/getPort?voyageCode=' + newValue).success(function(datas) {
                if (datas.length > 0) {
                    $scope.portList = datas;
                }
            }).error(function(data) {
            });
        } else {
            $scope.voyageList = [];
        }
    });

    
    $scope.searchInvoiceDtl = function() {
        $scope.rowCollection = [];

if(($scope.generalinvoice.vesselid != null && $scope.generalinvoice.vesselid != undefined && $scope.generalinvoice.vesselid != '') 
        || ($scope.generalinvoice.invoiceNo != null && $scope.generalinvoice.invoiceNo != undefined && $scope.generalinvoice.invoiceNo != '')){

        console.log(" $scope.generalinvoice")
        console.log($scope.generalinvoice)
        $http.post('app/dfProformainvoice/searchInvoiceDtl', $scope.generalinvoice).success(function(data) {
            if (data.success == true) {
                
                angular.forEach(data.invoiceBean, function(row, index) {
                    data.invoiceBean[index].printList = "both";

                });

                $scope.rowCollection = $scope.rowCollection.concat(data.lProformaInvoiceList);
                console.log($scope.rowCollection)
            } else {
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        }else{
	  logger.logError("Please Select vessel/voyage or Invoice no");
}
    }
    
    
    $scope.excelNew = function(generalinvoice) {
    $http.post("app/dfProformainvoice/generateExcelNew", generalinvoice)
        .success(function(response) {
            console.log(response);
            if (response == true) {
                $('#exportXl').append('<a id="tbExcelExport" style="display:none" href="filePath/GeneralInvoice.xlsx" download="ProformaInvoice.xlsx"></a>');
                $("#tbExcelExport").bind('click', function() {});
                $('#tbExcelExport').simulateClick('click');
                logger.logSuccess("Exported successfully!");
            } else {
                logger.logError("Failed to Export!..");
            }
        })
        .error(function(data) {
            logger.logError("Error Please Try Again");
        });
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

    
    $scope.add = function() {
        $state.go('app.salesmarketing.deadfreight.dfproformainvoiceadd');
    };

    $scope.editRowBtn = function(InvoiceNo) {
        $location.path('/invoice/generalinvoice/edit/' + InvoiceNo);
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
      var url = 'app/dfProformainvoice/print?invoiceNo=' +invoiceNo+'&chkvoyage='+$scope.chkvoyage;
      var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
       wnd.print();   
    }
   
   
     $scope.view = function(invoiceNo) {       
          $location.path('/invoice/dfproformainvoice/view/' + invoiceNo);
   }
   /**
    * send mail
    */
   $scope.sendMail = function(invoiceNo) {   
      // $http.get('app/coprarEdi/loadcoprar?voyage='+voyage+'&pol='+ pol).success(function(data) {
       $http.get('app/generalinvoice/sendMail?invoiceNo='+invoiceNo+'&chkvoyage='+$scope.chkvoyage).success(function(data) {
           if (data == true) {
               logger.logSuccess("Mail sent successfully!");
           }else{
               logger.logError("Unable to send Email");
           }
       }).error(function(data) {
           console.log("data" + data);
       });

   }
   
   $scope.showDFBLPopup = function(invoiceNo) {
               ngDialog.open({
                   scope : $scope,
                   template : 'views/finance/invoice/generalInvoice/GIDFpopup',
                   controller : $controller('GIDFpopupCtrl', {
                       $scope : $scope,
                       invoiceNo : invoiceNo 
                   }),
                   className : 'ngdialog-theme-plain',
                   showClose : false,
                   closeByDocument : false,
                   closeByEscape : false,
                   preCloseCallback : $scope.getList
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
   

   $rootScope.name=true;
   $scope.Checkvoyage = function (chkvoyage) {
       $scope.chkvoyage = chkvoyage;
       $rootScope.name=chkvoyage;
     
  };
   
   $scope.getEnvoiceList = function() {
		$state.go('app.finance.invoice.myrinvoice');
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

app.controller('DupliacteInvoice', function($scope, $http,ngDialog,logger,$location,InvoiceDetails) {
    $scope.ConfirmInvoice = function(){
       
        $scope.save();
        ngDialog.close();
    }
    
    $scope.closeDialogBox = function() {
        ngDialog.close();
     };
});

app.controller('dfProformaInvoiceCtrladd', function($scope, $window, $rootScope, $location, $filter, $http, logger, 
        $log, ngDialog, $modal, utilsService, ListService, $stateParams,$timeout,validationService,toaster,$controller) {
     $scope.mloList=[];
    $scope.PorthdrList=[];
    $scope.voyagehdrList=[];
    $scope.generalinvoice = {
        Company : '',
        CompanyCode : '',
        CustomerName : '', 
        workOrder : '',
        MloName : '', 
        voyage : '', 
        VesselName : '', 
        AccountName : '', 
        QuotationNumber : '',
       // Company : '', 
        ServiceName : '',
        CurrencyName : '', 
        ExchangeRate : '', 
        fromCurrency: '',
        toCurrency:'',
        Pol : '', 
        pol:'',
        pod:'',
        Pod : '', 
        Subject : '', 
        Unit20 : '', 
        Unit40 : '', 
       // Subject : '', 
        bl : '',
        dfbl:'',
        loadingNo:'',
        ExchangeRateFrom : '', 
        ExchangeRateTo : '', 
        currencyValue : '',
        fraction : '', 
        InvoiceDate : '',
        TotalBCamount : '', 
        TotalTCamount : '',
        ExchangeRate:'', 
        BlRelated : true,
       dfRelated : false,
        isEdit : false,
        gIDtl : [],
        files:[],
        dfbls:[],
        subslot:'',
        addblock : false,
        lockedvoyages:false
    }
    
    $scope.currentURL=$location.protocol() + '://'+ $location.host() +':'+  $location.port()+"/#" +$location.path();
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
    
    $http.get('app/dfProformainvoice/getBookingID').success(function(blLists) {
        		 $scope.blList = blLists;
        		 }).error(function(blLists) {
					logger.logError("Error..!!");
    			 });
    			 
/*	$scope.onLoadDropdowns = function() {
		$http.get('app/usermaster/getCompanyList?formCode=' + $('#form_code_id').val())
			.success(function(lCompanyList) {
				$scope.companyList = lCompanyList;

				// If exactly one company, pre-select it
				if ($scope.companyList && $scope.companyList.length === 1) {
					$scope.generalinvoice.CompanyCode = $scope.companyList[0].id;
				}
			})
			.error(function() {
				logger.logError("Failed to load company list.");
			});
	};
	
	$scope.onLoadDropdowns();*/
    			 
	$scope.onLoadDropdowns = function() {
		$http.get('app/usermaster/getCompanyList?formCode=F3851')
			.success(function(lCompanyList) {
				$scope.companyList = lCompanyList;

				// If exactly one company, pre-select it
				if ($scope.companyList && $scope.companyList.length === 1) {
					$scope.generalinvoice.CompanyCode = $scope.companyList[0].id;
				}
			})
			.error(function() {
				logger.logError("Failed to load company list.");
			});
	};
	
	$scope.onLoadDropdowns();

$scope.$watch('generalinvoice.bl', function(newValue, oldValue) {
    if (newValue && newValue != '') {
        $http.get('app/dfProformainvoice/getBookingIDValue?bookReqId=' + newValue)
            .success(function(response) {
                if (response && response.length > 0) {
                    let booking = response[0];
                    $scope.generalinvoice.VesselName = booking.vessel;
                    $scope.generalinvoice.voyage = booking.voyage;
                    $scope.generalinvoice.pol = booking.pol;
                    $scope.generalinvoice.pod = booking.pod;
                    $scope.generalinvoice.fpod = booking.fpod;
                    $scope.generalinvoice.CustomerName = booking.customer;
                    $scope.generalinvoice.MloName = booking.payer;
                    $scope.generalinvoice.ServiceName = booking.sector;

                    // Fetch MLO list
                    $http.get('app/dfProformainvoice/getMloList', {
                        params: {
                            customer: booking.customercode,
                            pol: booking.pol,
                        }
                    }).success(function(lMLOList) {
                        $scope.mloList = lMLOList;
                    }).error(function() {
                        logger.logError("Error loading MLO list.");
                    });

                    // Watch for payer (MLO) selection to set currency and exchange rate
                    $scope.$watch('generalinvoice.MloName', function(newVal, oldVal) {
                        if (newVal && $scope.mloList && $scope.mloList.length > 0) {
                            let selectedMlo = $scope.mloList.find(mlo => mlo.id === newVal);
                            if (selectedMlo) {
                                $scope.generalinvoice.CurrencyName = selectedMlo.currencycode;
                                $scope.generalinvoice.ExchangeRate = selectedMlo.exchangerate;
                            }
                        }
                    });

                    // Fetch quotation list
                    $http.get('app/dfProformainvoice/getQuotation', {
                        params: {
                            sector: booking.sector,
                            voyage: booking.voyage,
                            customer: booking.customercode
                        }
                    }).success(function(quotationLists) {
                        $scope.quotationhdrList = quotationLists;
                    }).error(function() {
                        logger.logError("Error loading quotation list.");
                    });

                    // Watch for Quotation selection to get amount and calculate TC
                    $scope.$watch('generalinvoice.QuotationNumber', function(newVal, oldVal) {
                        if (newVal && newVal != '') {
                            $http.get('app/dfProformainvoice/getBookingIDValueQuotation', {
                                params: {
                                    quotationNumber: newVal
                                }
                            }).success(function(data) {
                                // Ensure gIDtl[0] exists
                                if (!$scope.generalinvoice.gIDtl) {
                                    $scope.generalinvoice.gIDtl = [{}];
                                } else if (!$scope.generalinvoice.gIDtl[0]) {
                                    $scope.generalinvoice.gIDtl[0] = {};
                                }

                                let bcAmount = parseFloat(data) || 0;
                                let exchangeRate = parseFloat($scope.generalinvoice.ExchangeRate) || 1;

                                $scope.generalinvoice.gIDtl[0].bcAmount = bcAmount;
                                $scope.generalinvoice.gIDtl[0].tcAmount = bcAmount * exchangeRate;
                                
                                $scope.generalinvoice.TotalTCamount = bcAmount * exchangeRate;
                                $scope.generalinvoice.TotalBCamount = bcAmount;
                                
                                
                            }).error(function() {
                                logger.logError("Failed to fetch quotation amount.");
                            });
                        }
                    });

                } else {
                    // Show error if no booking data
                    logger.logError("No Booking Available For The Given Booking ID.");
                }
            }).error(function() {
                logger.logError("Failed to fetch Booking details.");
            });
    }
});

	$http.get('app/dfProformainvoice/getCurrency').success(function(currencyLists) {
		$scope.currencyList = currencyLists;
	}).error(function(currencyLists) {
		logger.logError("Error..!!");
	});
    			 
	$scope.$watch('generalinvoice.CurrencyName', function(newValue, oldValue) {
		if (newValue && newValue != '') {
			$http.get('app/dfProformainvoice/getExchangeRate?currencyCode=' + newValue).success(function(data) {
				if (data) {
					$scope.generalinvoice.ExchangeRate = data[0].exchangerate;
				} else {
					logger.logError("Exchange rate not found.");
					$scope.generalinvoice.ExchangeRate = '';
				}
			}).error(function(err) {
				logger.logError("Failed to fetch exchange rate.");
			});
		}
	});


    
    $scope.$watch('generalinvoice.CompanyCode', function(newValue, oldValue) {
        debugger;
        if (newValue != '' && newValue != undefined) {
            $scope.company = newValue;
            $http.get('app/cashbankreceipt/getloggedcompany1?closingDate='+$scope.generalinvoice.InvoiceDate+"&company="+$scope.company).success(function(datas) {
                if(datas){
                    var res = $scope.generalinvoice.InvoiceDate.split("/");
                    logger.logError("Account closed for year "+'\n'+res[2]);
                   $scope.generalinvoice.InvoiceDate ='';
                    
                }else{
                    
                   
                    
                    
                    var resd =$scope.generalinvoice.InvoiceDate;
                    var res =$scope.generalinvoice.InvoiceDate.split("/");
                    var year = (new Date).getFullYear();
                    if(res[2]>year){
                        logger.logError("System will not allow to post future year of entry"+'\n'+resd+". Please select current year's date.");
                        $scope.generalinvoice.InvoiceDate = today;
                    }
                }
            })
            if (newValue == 'C0003' || newValue == 'C0017') {
                $scope.dubai=false;
            }
            else if(newValue=='C0029'){
                $scope.generalinvoice.BlRelated= false;
                // ADDED BY SUG
                $http.get('app/generalinvoice/getAccountHeadListFilter').success(function(data) {
                    debugger;
                    $scope.AccountHeadList = data;
                    
                    }).error(function(data) {
                    logger.logError("Error..!!");

                });
                
                //
            }
            else if(newValue=='C0033'){
                $scope.generalinvoice.BlRelated= false;
                // ADDED BY SUG
                $http.get('app/generalinvoice/getAccountHeadListFilter').success(function(data) {
                    debugger;
                    $scope.AccountHeadList = data;
                    
                    }).error(function(data) {
                    logger.logError("Error..!!");

                });
                
                //
            }
            else{
                $scope.dubai=true;
            }
            
            $scope.generalinvoice.VesselName='';
            $scope.generalinvoice.voyage='';
            $scope.generalinvoice.ServiceName='';
            $scope.generalinvoice.CustomerName='';
            $scope.generalinvoice.MloName='';
            $scope.generalinvoice.CurrencyName='';
            $scope.generalinvoice.ExchangeRate='';
            $scope.isFeederCompanyCurrency=true;
            if (newValue == 'C0028' || newValue == 'C0029'||newValue == 'C0030') {
                $scope.generalinvoice.CustomerName='';
            $scope.generalinvoice.MloName='';
            $scope.generalinvoice.CurrencyName='';
            $scope.generalinvoice.ExchangeRate='';
            $scope.isFeederCompanyCurrency=false;
            }
            
            $http.get('app/generalinvoice/getVesselListFilter?companyCode='+ newValue).success(function(data) {
                $scope.VesselhdrList = data;
            }).error(function(data) {
                logger.logError("Error..!!");

            });
            
                 
        }
    });
    
//    $scope.$watch('generalinvoice.bl', function(newValue, oldValue) {
//        if (newValue != '' && newValue != undefined) {
//            $http.get('app/generalinvoice/getWorkOrderNo?blNo=' + newValue).success(function(datas) {
//               
//                    $scope.generalinvoice.workOrder = datas.workOrderCode;
//                
//            }).error(function(data) {
//            });
//        } else {
//            $scope.generalinvoice.workOrder = '';
//        }
//    });
    
    $scope.$watch('generalinvoice.ServiceName', function(newValue, oldValue) {
        debugger;
        //alert($scope.generalinvoice.ServiceName);
        if (newValue != '' && newValue != undefined) {
			$http.get('app/generalinvoice/checkMalaysianService?serviceCode='+newValue).success(function(datas) {
                $scope.booleanMalaysianService = datas;
				//if ((newValue == 'CI5' || newValue == 'CWX' || newValue == 'SC1'  || newValue == 'SCS') && ($scope.generalinvoice.CompanyCode=='C0029') ) {
                if (($scope.booleanMalaysianService) && ($scope.generalinvoice.CompanyCode=='C0029') ) {
                debugger;
                	$http.get('app/generalinvoice/getAccountHeadListFilter').success(function(data) {
                    debugger;
                    	$scope.AccountHeadList = data;
                	}).error(function(data) {
                    	logger.logError("Error..!!");
					});
                } else {
                	$scope.dataList = ListService.getAccountHeadList();
                	$scope.dataList.then(function(AccountHeadLists) {
                    $scope.AccountHeadList = AccountHeadLists;
                	});
            	}
                }).error(function(datas) {
                });
        }
    });
    
    $rootScope.uploadFile = function(element) {
		const maxSizeBytes = 12 * 1024 * 1024;
	  if(element.files[0].size > maxSizeBytes){
		logger.logError("File size exceeds 12MB. Please upload a smaller file.");
		return;
	    }
        $scope.excelfile = element.files[0];
        
        $timeout(function() {
            $scope.generalinvoice.addblock=false;
            }, 100);
        
        
    }
    $scope.files=[];
    $scope.adduploadfiles = function() {
        $scope.generalinvoice.addblock=true;
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.generalinvoice.files, {
                filename : $scope.excelfile.name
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
        
        $timeout(function() {
            $scope.generalinvoice.addblock=false;
            }, 100);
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
        $location.path("/deadfrieght/dfproformainvoice/list");
    };
//    $scope.onLoadDropdowns = function() {
//        $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(datas) {
//			console.log($('#form_code_id').val());
//            $scope.companyList = datas;
//            
//            if($scope.companyList != undefined){
//                
//                if($scope.companyList.length == 1){
//                    //var foundItemDest = $filter('filter')($scope.companyList, { baseCompany:  1 })[0];
//                    var foundItemDest = $scope.companyList;
//                    $scope.generalinvoice.CompanyCode=foundItemDest[0].id;
//                }
//            }
//           
//            }).error(function(datas) {
//        });
//        
//        $scope.dataList = ListService.getCustomerList();
//        $scope.dataList.then(function(customerLists) {
//            $scope.customerhdrList = customerLists;
//        });
//        
//        $scope.dataList = ListService.getVesselList();
//        $scope.dataList.then(function(VesselLists) {
//            $scope.VesselhdrList = VesselLists;
//        });
//        
//        $scope.dataList = ListService.getQuotationList();
//        $scope.dataList.then(function(quotationLists) {
//            $scope.quotationhdrList = quotationLists;
//        });
//        
///*        $scope.dataList = ListService.getSubAccountList();        
//        $scope.dataList.then(function(SubAccountLists) {
//            $scope.subAccountCodeList = SubAccountLists;
//        });*/
//        
//        $scope.dataList = ListService.getAccountHeadList();
//        $scope.dataList.then(function(AccountHeadLists) {
//            $scope.AccountHeadList = AccountHeadLists;
//        });
//        
//        // Account Attribute implementation
//        $http.get('app/commonUtility/getVoyageList').success(function(datas) {
//            $scope.voyageList = datas;
//            }).error(function(datas) {
//        });
//        
//        /*$http.get('app/commonUtility/getVesselList').success(function(datas) {
//            $scope.vesselList = datas;
//            }).error(function(datas) {
//        });*/
//        
//         $http.get('app/commonUtility/getBothVesselList').success(function(datas) {
//            $scope.vesselList = datas;
//            }).error(function(datas) {
//        });
//
//        $http.get('app/commonUtility/getSupplierList').success(function(datas) {
//            $scope.supplierList = datas;
//            }).error(function(datas) {
//        });
//        
//        /*$http.get('app/commonUtility/getSectorList').success(function(datas) {
//            $scope.sectorList = datas;
//            }).error(function(datas) {
//        });*/
//        
//        $http.get('app/commonUtility/getBothSectorList').success(function(datas) {
//            $scope.sectorList = datas;
//            }).error(function(datas) {
//        });
//        
//        $http.get('app/commonUtility/getEmployeeList').success(function(datas) {
//            $scope.employeeList = datas;
//            }).error(function(datas) {
//        });
//        
//        $http.get('app/commonUtility/getPortList').success(function(datas) {
//            $scope.portList = datas;
//            }).error(function(datas) {
//        });
//        
//        $http.get('app/commonUtility/getDepartmentList').success(function(datas) {
//            $scope.departmentList = datas;
//            }).error(function(datas) {
//        });
//        
//        $http.get('app/commonUtility/getAgentList').success(function(datas) {
//            $scope.agentList = datas;
//            }).error(function(datas) {
//        });
//        
//        $http.get('app/commonUtility/getCountryList').success(function(datas) {
//            $scope.countryList = datas;
//            }).error(function(datas) {
//        });
//        
//        $http.get('app/commonUtility/getCustomerList').success(function(datas) {
//            $scope.customerList = datas;
//            }).error(function(datas) {
//        });
//        
//        $http.get('app/commonUtility/getDesignationList').success(function(datas) {
//            $scope.designationList = datas;
//            }).error(function(datas) {
//        });
//        
//        $http.get('app/purchaseinvoice/getCurrencyList').success(function(datas) {
//            $scope.currencyList = datas;
//            }).error(function(datas) {
//        });
//        
//        $http.get('app/commonUtility/getQuotationList').success(function(datas) {
//            $scope.quotationList = datas;
//            }).error(function(datas) {
//        });
//        $http.get('app/commonUtility/getVatTypeList?company='+$scope.generalinvoice.CompanyCode).success(function(datas) {
//            $scope.vatTypeList = datas;
//            }).error(function(datas) {
//        });
//        $http.get('app/commonUtility/getVatPercList?company='+$scope.generalinvoice.CompanyCode).success(function(datas) {
//            $scope.vatPercList = datas;
//            }).error(function(datas) {
//        });
//        $http.get('app/commonUtility/getVatAccountListInv?company='+$scope.generalinvoice.CompanyCode+"&currency="+$scope.generalinvoice.CurrencyName).success(function(datas) {
//            $scope.vatAccountList = datas;
//            }).error(function(datas) {
//        });
//        $http.get('app/commonUtility/getSubSLot').success(function(datas) {
//            $scope.subSlotList = datas;
//            }).error(function(datas) {
//        });
//        
//    };
//    
//    $scope.onLoadDropdowns();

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
    /*$scope.checkDatesCL = function(InvoiceDate){
        var res = $scope.generalinvoice.InvoiceDate.split("/");
        $http.get('app/cashbankreceipt/getloggedcompany?closingDate='+$scope.generalinvoice.InvoiceDate).success(function(datas) {
            if(datas){
                logger.logError("Account closed for year "+ res[2]);
                $scope.generalinvoice.InvoiceDate = today;
            }
        })
    }*/
    
    $scope.$watch('generalinvoice.InvoiceDate', function(value, oldValue) {
        if (value != '' && value != undefined) {
            var res = value.split("/");
             if($scope.generalinvoice.CompanyCode!=null && $scope.generalinvoice.CompanyCode!='' && $scope.generalinvoice.CompanyCode!=undefined){
                    $http.get('app/cashbankreceipt/getloggedcompany1?closingDate='+$scope.generalinvoice.InvoiceDate+"&company="+$scope.generalinvoice.CompanyCode).success(function(datas) {
                        if(datas){
                            var res =$scope.generalinvoice.InvoiceDate.split("/");
                            logger.logError("Account closed for year"+'\n'+ res[2]);
                            $scope.generalinvoice.InvoiceDate = today;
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
                            
                              var date1 = stringToDate($scope.generalinvoice.InvoiceDate, "dd/MM/yyyy", "/");
                              var date2 = stringToDate(fiveDaysAgoFormatted, "dd/MM/yyyy", "/");
                              
                              
                            
                       if(date1<date2 || date1>date2){
                           logger.logError("System will not allow backdated entry.");
                           $scope.generalinvoice.InvoiceDate='';
                       }
                            
                            var resd = $scope.generalinvoice.InvoiceDate;
                            var res = $scope.generalinvoice.InvoiceDate.split("/");
                            var year = (new Date).getFullYear();
                            if(res[2]>year){
                                logger.logError("System will not allow to post future year of entry"+'\n'+resd+". Please select current year's date.");
                                $scope.generalinvoice.InvoiceDate = today;
                            }
                        }
                    })
                }else{
                    $http.get('app/cashbankreceipt/getloggedcompany?closingDate='+value).success(function(datas) {
						if (datas) {
							var res = $scope.generalinvoice.InvoiceDate.split("/");
                            logger.logError("Account closed for year"+'\n'+res[2]);
                            $scope.generalinvoice.InvoiceDate= today;
                        }else{
                            var resd = $scope.generalinvoice.InvoiceDate;
                            var res = $scope.generalinvoice.InvoiceDate.split("/");
                            var year = (new Date).getFullYear();
                            if(res[2]>year){
                                logger.logError("System will not allow to post future year of entry"+'\n'+resd+". Please select current year's date.");
                                $scope.generalinvoice.InvoiceDate = today;
                            }
                        }
                    })
                } 
            }
    });

    debugger;
    var generalObj = angular.copy($scope.generalinvoice, generalObj);
    var listVariable = Object.keys(generalObj);

    $scope.$watchCollection('generalinvoice', function(newVal, oldVal) {
        if (newVal != undefined && newVal.CompanyCode!='') {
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

        
    /*$scope.onSubmit = function(generalInvoiceForm,generalinvoice) {
        if (new validationService().checkFormValidity($scope.generalInvoiceForm)) {
            //$scope.save();
            $scope.checkInvoice();
        } else {
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.generalInvoiceForm.$validationSummary), 5000, 'trustedHtml');
        }
    };*/
    //print preview
    $scope.onSubmitPrintPreview = function(generalInvoiceForm,generalinvoice) {
        if (new validationService().checkFormValidity($scope.generalInvoiceForm)) {
            $scope.printPreview();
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
    
   /* $scope.checkInvoice = function() {
        
        $http.post('app/generalinvoice/checkDupInvoice', $scope.generalinvoice).success(function(data) {
            if (data.success == true) {
                ngDialog.open({
                    template : 'checkDuplicateInvoiceModal',
                    scope :$scope,
                    controller: $controller('DupliacteInvoice', {
                        $scope: $scope,
                        InvoiceDetails: $scope.generalinvoice
                    })
                }); 
                
            } else {
                
                $scope.save();
            }
        }).error(function(data) {
        });
        
    }*/
    
    /*$scope.save = function() {
        debugger;
        var isExgRateValid = $scope.validateExchangeRate($scope.generalinvoice);
        var locakedvoyagecheck=false;
        if($scope.generalinvoice.lockedvoyages==true && $scope.generalinvoice.TotalBCamount>500){
        	locakedvoyagecheck=true;
        }
        if(!locakedvoyagecheck){
        if(isExgRateValid){
            var isQuoteValid = $scope.validateQuotation($scope.generalinvoice.QuotationNumber);
            if(isQuoteValid){
                if($scope.generalinvoice.TotalBCamount!=0){
                if ($scope.generalinvoice.isEdit == false) {
                    $scope.calculateTotalAmount($scope.generalinvoice.gIDtl);
                       // $scope.generalinvoice.InvoiceDate = $("#txtInvoiceDate").val();
                    
              //   if($scope.generalinvoice.ExchangeRate > 0 || $scope.generalinvoice.ExchangeRate != 0.000){
                    console.log($scope.generalinvoice.dfbl);
                  // 
                        $http.post('app/generalinvoice/save', $scope.generalinvoice).success(function(data) {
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
                                                $location.path("/invoice/generalinvoice/list");
                                            }
                                        });
                                    });
    
                                }else{
                                    logger.logSuccess("Created successfully!");
                                    $location.path("/invoice/generalinvoice/list");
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
                   //     }
                        
                }else{
                    //$scope.generalinvoice.InvoiceDate = $("#txtInvoiceDate").val();
                    
                     $http.post('app/generalinvoice/update', $scope.generalinvoice).success(function(data) {
                        if (data == true) {
                            logger.logSuccess("Updated successfully!");
                            $location.path("/invoice/generalinvoice/list");
                        } else {
                            logger.logError("Unable to Save");
                        }
                    }).error(function(data) {
                    });
                
                }
                }else{
                    logger.logError("Amount is not to be zero!..");
                }
             }else{
                logger.logError("Not a valid Quotation.");
            }
        }else{
            logger.logError($scope.logValidExgRateErrorMessage);
        }
        }else{
     	   logger.logError("The selected voyage is closed in the wpr. And the Total amount is above $500"); 
        }
        
    };*/
    
    $scope.save = function() {
    if (!$scope.generalinvoice || $scope.generalinvoice.TotalBCamount == 0) {
        logger.logError("Amount should not be zero.");
        return;
    }

    if (!$scope.validateQuotation($scope.generalinvoice.QuotationNumber)) {
        logger.logError("Not a valid Quotation.");
        return;
    }

//    if (!$scope.validateExchangeRate($scope.generalinvoice)) {
//        logger.logError($scope.logValidExgRateErrorMessage);
//        return;
//    }

    // Save invoice header and details
    $http.post('app/dfProformainvoice/save', $scope.generalinvoice).success(function(data) {
        if (data.success) {
            // Upload files if present
            if ($scope.files && $scope.files.length > 0) {
                angular.forEach($scope.files, function(file) {
                    var frmData = new FormData();
                    frmData.append("file", file);
                    frmData.append("invoiceNo", data.code); // Pass returned invoice no
                    $.ajax({
                        type: "POST",
                        url: "app/dfProformainvoice/saveuploadfile",
                        data: frmData,
                        contentType: false,
                        processData: false,
                        success: function() {
                            logger.logSuccess("Saved successfully with file.");
                            $location.path("/deadfrieght/dfproformainvoice/list");
                        }
                    });
                });
            } else {
                logger.logSuccess("Saved successfully.");
                $location.path("/deadfrieght/dfproformainvoice/list");
            }
        } else {
            logger.logError(data.message || "Unable to save invoice.");
        }
    });
};

    
    //print preview
    
    $scope.printPreview = function() {
        debugger;
        var isExgRateValid = $scope.validateExchangeRate($scope.generalinvoice);
      
        if(isExgRateValid){
         //   var isQuoteValid = $scope.validateQuotation($scope.generalinvoice.QuotationNumber);
            if($scope.generalinvoice.BlRelated == true && $scope.generalinvoice.QuotationNumber!='NIL')
                var isQuoteValid = $scope.validateQuotation($scope.generalinvoice.QuotationNumber);
                else 
                   isQuoteValid = true;
            if(isQuoteValid){
                if ($scope.generalinvoice.isEdit == false) {
                    $scope.calculateTotalAmount($scope.generalinvoice.gIDtl);
                       // $scope.generalinvoice.InvoiceDate = $("#txtInvoiceDate").val();
                    
                        $http.post('app/generalinvoice/savepreview', $scope.generalinvoice).success(function(data) {
                            if (data.success == true) {
                              console.log("print invoice")
                                var url = 'app/generalinvoice/printPreview?invoiceNo=' + data.code;
                                var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                                wnd.print(); 
                            } else {
                                if(data.message != null && data.message !=''){
                                    logger.logError(data.message);
                                }else{
                                logger.logError("Unable to Save");
                                }
                            }
                        }).error(function(data) {
                        });
                        
            }   
            }else{
                logger.logError("Not a valid Quotation.");
            }
        }else{
            logger.logError($scope.logValidExgRateErrorMessage);
        }
        
    };
    
    $scope.logValidExgRateErrorMessage = "";
    
//    $scope.validateExchangeRate = function(generalinvoice){
//        debugger;
//        var HdrLogErrMessage="",DtlLogErrMessage = "",loggerMsg="", isFlag=true;
//        if(parseFloat(generalinvoice.ExchangeRate) < parseFloat(generalinvoice.fromCurrency) 
//                || parseFloat(generalinvoice.ExchangeRate) > parseFloat(generalinvoice.toCurrency)){
//            HdrLogErrMessage="Please Enter Exchange Rate Between "+generalinvoice.fromCurrency+" and "+
//            generalinvoice.toCurrency+"<br><br>";      
//            //generalinvoice.ExchangeRate=0;
//            $scope.generalinvoice.ExchangeRate ='';
//            isFlag = false;
//          
//        }
//        var pinLength= generalinvoice.gIDtl.length;
//        if(pinLength>0){
//            
//            loggerMsg = HdrLogErrMessage;
//            if(loggerMsg !=""){
//                isFlag = false;
//                $scope.logValidExgRateErrorMessage = loggerMsg;                   
//            }                   
//        }         
//        
//        return isFlag;
//    }
    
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
                else if($scope.generalinvoice.MloName == 'PCOS0021'){
                    $scope.generalinvoice.CurrencyCode = 'AED';
                    $scope.generalinvoice.CurrencyName = 'AED';
                    $scope.generalinvoice.ExchangeRate =3.6725;
                    $scope.generalinvoice.fromCurrency=3.6725;
                    $scope.generalinvoice.toCurrency=3.6725;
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
                                
                                if(data.exchangeRate == '' || data.exchangeRate == null || data.exchangeRate == undefined)
                                {
                                $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode='+ $scope.generalinvoice.CurrencyCode).success(function(data) {
                                    //$scope.generalinvoice.ExchangeRate=data;    
                                    debugger;
                                    $scope.generalinvoice.ExchangeRate=data.exchangeRate;
                                    $scope.generalinvoice.fromCurrency=data.fromCurrency;
                                    $scope.generalinvoice.toCurrency=data.toCurrency;     
                                }).error(function(data) {
                                });
                                }
                                else
                                {
                                    //$scope.generalinvoice.ExchangeRate=data;                            
                                    $scope.generalinvoice.ExchangeRate=data.exchangeRate;
                                    $scope.generalinvoice.fromCurrency=data.fromCurrency;
                                    $scope.generalinvoice.toCurrency=data.toCurrency;     
                                    $scope.exchagerateGIhdr($scope.generalinvoice.ExchangeRate);
                                        }
                                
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
                debugger;
               /* $scope.dataList = ListService.getVoyageList($scope.generalinvoice.VesselName);
                $scope.dataList.then(function(voyageLists) {
    
                    $scope.voyagehdrList = voyageLists;
    
                });*/
                
                if($scope.generalinvoice.CompanyCode =='' ){
                    logger.logError("Please select Company..!!");
                    $scope.generalinvoice.VesselName='';
                }                   
                 else{
                    debugger;
                   $scope.voyageList=[];
                    $http.get('app/commonUtility/voyageListByVesselAndCompany?vesselCode='+$scope.generalinvoice.VesselName+'&company=' +$scope.generalinvoice.CompanyCode).success(function(datas) {
                    $scope.voyagehdrList = datas;
                    }).error(function(datas) {
                    logger.logError("Error Please Try Again");
                });
               }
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
                
                if($scope.generalinvoice.CompanyCode=="C0029"){
                    debugger;
                $http.get('app/generalinvoice/getAccountHeadListFilter').success(function(data) {
                    debugger;
                    $scope.AccountHeadList = data;
                    
                    var index = $scope.getIndex($scope.AccountHeadList, '40000001');
                    $scope.AccountHeadList.splice(index, 1);
                    var index  = $scope.getIndex($scope.AccountHeadList, '50010002');
                    $scope.AccountHeadList.splice(index, 1);
                    var index  = $scope.getIndex($scope.AccountHeadList, '40020001');
                    $scope.AccountHeadList.splice(index, 1);
                    
                }).error(function(data) {
                    logger.logError("Error..!!");

                });
                 
                }
                $scope.generalinvoice.gIDtl=[];
               /* if($scope.generalinvoice.CompanyCode !='' ) {
                    debugger;
                    $scope.generalinvoice.VesselName='';
                    $scope.generalinvoice.Voyage='';
                   $scope.voyageList=[];
                    $http.get('app/commonUtility/voyageListByCompany?company='+$scope.generalinvoice.CompanyCode).success(function(datas) {
                    $scope.voyageList = datas;
                    }).error(function(datas) {
                    logger.logError("Error Please Try Again");
                });
               }*/
                
                break;
                
            case 'Voyage':
                debugger;
                $scope.sailingDate='';
                $scope.dataList = ListService.getCustomerListByVoyage($scope.generalinvoice.Voyage);
                $scope.dataList.then(function(customerLists) {
                    if(customerLists.length>0)
                        $scope.customerhdrList = customerLists;
                });
                
                $scope.dataList = ListService.getPortList($scope.generalinvoice.Voyage);
                $scope.dataList.then(function(PortLists) {
                    $scope.PorthdrList = PortLists;
                });
    
                var index = $scope.getIndex($scope.voyagehdrList, $scope.generalinvoice.Voyage);
                
                $scope.generalinvoice.ServiceName = $scope.voyagehdrList[index].sectorId;
                $scope.DFblNos=[]; 
                $scope.DFloNos=[]; 
                if($scope.generalinvoice.dfRelated==true ){
                    $http.get('app/generalinvoice/getDFBlList?VoyageCode='+ $scope.generalinvoice.Voyage+'&customer=' +$scope.generalinvoice.CustomerName+'&subslot=' +$scope.generalinvoice.subslot).success(function(data) {
                        debugger;
                        $scope.DFblNos=data.lDFBlList;
                        $scope.DFloNos=data.lDFLOList;
                    $timeout(function() { 
                        $('#txtBlNO').multiselect('deselectAll', false);
                        $('#txtBlNO').multiselect('updateButtonText');
                        $("#txtBlNO").multiselect('rebuild');
                    }, 2, false); 
                    
                        $("#txtBlNO").multiselect({
                            maxHeight: 400,
                            includeSelectAllOption: true,
                            selectAllText: 'Select All',
                            enableFiltering: true,
                            enableCaseInsensitiveFiltering: true,
                            filterPlaceholder: 'Search',
                            onChange: function(element, checked) {
                                debugger;
                              var blCodes = "";
                              if($scope.generalinvoice.dfbls.length>0){
                                  angular.forEach($scope.generalinvoice.dfbls, function (item, key) {
                                      debugger;
                                      if($scope.generalinvoice.dfbls.length>0){
                                          debugger;
                                          if($scope.generalinvoice.dfbls[key]!=undefined){
                                               
                                              if(blCodes==""){
                                                  blCodes = item.id;
                                              }else{
                                                  blCodes +=","+ item.id;
                                              }       
                                              $scope.generalinvoice.dfbl = blCodes;
                                          }                             
                                      }                              
                                  });
                              }else{
                                  $scope.generalinvoice.dfbl = '';
                              }
                              console.log($scope.generalinvoice.dfbl);
                            }
                          });
                        $("#txtBlNO").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
                        
                      
                        
                        $timeout(function() { 
                            $('#txtloNO').multiselect('deselectAll', false);
                            $('#txtloNO').multiselect('updateButtonText');
                            $("#txtloNO").multiselect('rebuild');
                        }, 2, false); 
                        $("#txtloNO").multiselect({
                            maxHeight: 400,
                            includeSelectAllOption: true,
                            selectAllText: 'Select All',
                            enableFiltering: true,
                            enableCaseInsensitiveFiltering: true,
                            filterPlaceholder: 'Search',
                            onChange: function(element, checked) {
                                debugger;
                              var blCodes = "";
                              if($scope.generalinvoice.dflos.length>0){
                                  angular.forEach($scope.generalinvoice.dflos, function (item, key) {
                                      debugger;
                                      if($scope.generalinvoice.dflos.length>0){
                                          debugger;
                                          if($scope.generalinvoice.dflos[key]!=undefined){
                                               
                                              if(blCodes==""){
                                                  blCodes = item.id;
                                              }else{
                                                  blCodes +=","+ item.id;
                                              }       
                                              $scope.generalinvoice.dflo = blCodes;
                                          }                             
                                      }                              
                                  });
                              }else{
                                  $scope.generalinvoice.dflo = '';
                              }
                              console.log($scope.generalinvoice.dflo);
                            }
                          });
                        $("#txtloNO").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
                        
                    }).error(function(data) {
                    });
                    }
                else{
                    $scope.DFblNos='';
                }
                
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
            
			   if ($scope.generalinvoice.CompanyCode == 'C0032') {
				   $scope.dataList = ListService.getSafeenPayerBothList($scope.generalinvoice.CustomerName, $scope.generalinvoice.Pol);
				   $scope.dataList.then(function(mloLists) {
					   $scope.mloList = mloLists;
					   debugger;
					   console.log($scope.mloList);
				   });
			   } else {
				   $scope.dataList = ListService.getMloList($scope.generalinvoice.CustomerName, $scope.generalinvoice.Pol);
				   $scope.dataList.then(function(mloLists) {
					   $scope.mloList = mloLists;
					   debugger;
					   console.log($scope.mloList);
				   });
			   }
                   
                $scope.dataList = ListService.getQuotationList($scope.generalinvoice.CustomerName,$scope.generalinvoice.Pol,$scope.generalinvoice.Pod);
                $scope.dataList.then(function(quotationLists) {
    
                    $scope.quotationhdrList = quotationLists;
    
                });
                
//                $scope.dataList = ListService.getBlList($scope.generalinvoice.Voyage,$scope.generalinvoice.Pol,$scope.generalinvoice.CustomerName);
//                $scope.dataList.then(function(blLists) {
//                    $scope.blList = blLists;
//                });
                
                
                
                if($scope.generalinvoice.Voyage !='' && $scope.generalinvoice.Pol !='' && $scope.generalinvoice.CustomerName !=''){
                    $http.get('app/generalinvoice/getSailingDate?voyageCode=' + $scope.generalinvoice.Voyage+'&pol=' +$scope.generalinvoice.Pol+'&customer='+$scope.generalinvoice.CustomerName).success(function(datas) {
                        $scope.sailingDate = datas.sailingDate;
                        }).error(function(datas) {
                    });
                }
                
                $scope.generalinvoice.bl='';
                $scope.generalinvoice.dfbl='';
                $scope.generalinvoice.dflo='';
                $scope.generalinvoice.gIDtl=[];
                $scope.DFblNos=[];
                $scope.DFloNos=[];
                if($scope.generalinvoice.dfRelated==true){
                    $scope.generalinvoice.BlRelated=false;
                    if($scope.generalinvoice.Voyage !=''  ){
                    $http.get('app/generalinvoice/getDFBlList?VoyageCode='+ $scope.generalinvoice.Voyage+'&customer=' +$scope.generalinvoice.CustomerName+'&subslot=' +$scope.generalinvoice.subslot).success(function(data) {
                        debugger;
                        $scope.DFblNos=data.lDFBlList;
                        $scope.DFloNos=data.lDFLOList;

                            $timeout(function() { 
                                $('#txtBlNO').multiselect('deselectAll', false);
                                $('#txtBlNO').multiselect('updateButtonText');
                                $("#txtBlNO").multiselect('rebuild');
                            }, 2, false); 
                            
                                $("#txtBlNO").multiselect({
                                    maxHeight: 400,
                                    includeSelectAllOption: true,
                                    selectAllText: 'Select All',
                                    enableFiltering: true,
                                    enableCaseInsensitiveFiltering: true,
                                    filterPlaceholder: 'Search',
                                    onChange: function(element, checked) {
                                        debugger;
                                      var blCodes = "";
                                      if($scope.generalinvoice.dfbls.length>0){
                                          angular.forEach($scope.generalinvoice.dfbls, function (item, key) {
                                              debugger;
                                              if($scope.generalinvoice.dfbls.length>0){
                                                  debugger;
                                                  if($scope.generalinvoice.dfbls[key]!=undefined){
                                                       
                                                      if(blCodes==""){
                                                          blCodes = item.id;
                                                      }else{
                                                          blCodes +=","+ item.id;
                                                      }       
                                                      $scope.generalinvoice.dfbl = blCodes;
                                                  }                             
                                              }                              
                                          });
                                      }else{
                                          $scope.generalinvoice.dfbl = '';
                                      }
                                      console.log($scope.generalinvoice.dfbl);
                                    }
                                  });
                                $("#txtBlNO").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
                              
                                
                                $timeout(function() { 
                                    $('#txtloNO').multiselect('deselectAll', false);
                                    $('#txtloNO').multiselect('updateButtonText');
                                    $("#txtloNO").multiselect('rebuild');
                                }, 2, false); 
                                $("#txtloNO").multiselect({
                                    maxHeight: 400,
                                    includeSelectAllOption: true,
                                    selectAllText: 'Select All',
                                    enableFiltering: true,
                                    enableCaseInsensitiveFiltering: true,
                                    filterPlaceholder: 'Search',
                                    onChange: function(element, checked) {
                                        debugger;
                                      var blCodes = "";
                                      if($scope.generalinvoice.dflos.length>0){
                                          angular.forEach($scope.generalinvoice.dflos, function (item, key) {
                                              debugger;
                                              if($scope.generalinvoice.dflos.length>0){
                                                  debugger;
                                                  if($scope.generalinvoice.dflos[key]!=undefined){
                                                       
                                                      if(blCodes==""){
                                                          blCodes = item.id;
                                                      }else{
                                                          blCodes +=","+ item.id;
                                                      }       
                                                      $scope.generalinvoice.dflo = blCodes;
                                                  }                             
                                              }                              
                                          });
                                      }else{
                                          $scope.generalinvoice.dflo = '';
                                      }
                                      console.log($scope.generalinvoice.dflo);
                                    }
                                  });
                                $("#txtloNO").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
                                
                            
                    }).error(function(data) {
                    });
                    } else{
                        $scope.DFblNos='';
                    }
                }
                $scope.generalinvoice.TotalBCamount = 0.0;
                $scope.generalinvoice.TotalTCamount = 0.0;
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
                    $scope.generalinvoice.gIDtl=[];
                    
                if($scope.generalinvoice.MloName=='PFOR0004' ||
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
                else if($scope.generalinvoice.MloName == 'PCOS0021'){
                    $scope.generalinvoice.CurrencyCode = 'AED';
                    $scope.generalinvoice.CurrencyName = 'AED';
                    $scope.generalinvoice.ExchangeRate =3.6725;
                    $scope.generalinvoice.fromCurrency=3.6725;
                    $scope.generalinvoice.toCurrency=3.6725;
                }
                else{
                    
                    
                    $http.get('app/generalinvoice/getSailingDateByBl?bl='+$scope.generalinvoice.bl).success(function(datas) {
                        $scope.sailingDate = datas.sailingDate;
                        
                        $http.get('app/commonUtility/getExchangeRateWithCurrencyBySailingDate?currencyCode='+ $scope.generalinvoice.CurrencyCode+'&sailingDate='+$scope.sailingDate).success(function(data) {
                            //$scope.generalinvoice.ExchangeRate=data;    
                                //$scope.generalinvoice.ExchangeRate=data;                            
                                $scope.generalinvoice.ExchangeRate=data.exchangeRate;
                                $scope.generalinvoice.fromCurrency=data.fromCurrency;
                                $scope.generalinvoice.toCurrency=data.toCurrency;     
                                $scope.exchagerateGIhdr($scope.generalinvoice.ExchangeRate);
                            
                        }).error(function(data) {
                        });
                        }).error(function(datas) {
                    });
                    
                    }
                    
                    console.log($scope.generalinvoice.gIDtl);
                   
                }else{
               
             
                $http.get('app/generalinvoice/fetchDetailList?bl='+$scope.generalinvoice.bl).success(function(datas) {
                    console.log(datas.gIDtl);
                    $scope.generalinvoice.gIDtl = datas.gIDtl;
                    $scope.exchagerateGIhdr($scope.generalinvoice.ExchangeRate);
                    }).error(function(datas) {
                });
                
                if($scope.generalinvoice.MloName=='PFOR0004' ||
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
                else if($scope.generalinvoice.MloName == 'PCOS0021'){
                    $scope.generalinvoice.CurrencyCode = 'AED';
                    $scope.generalinvoice.CurrencyName = 'AED';
                    $scope.generalinvoice.ExchangeRate =3.6725;
                    $scope.generalinvoice.fromCurrency=3.6725;
                    $scope.generalinvoice.toCurrency=3.6725;
                }
                else{
                
                $http.get('app/generalinvoice/getSailingDateByBl?bl='+$scope.generalinvoice.bl).success(function(datas) {
                    $scope.sailingDate = datas.sailingDate;
                    
                    $http.get('app/commonUtility/getExchangeRateWithCurrencyBySailingDate?currencyCode='+ $scope.generalinvoice.CurrencyCode+'&sailingDate='+$scope.sailingDate).success(function(data) {
                        //$scope.generalinvoice.ExchangeRate=data;    
                            //$scope.generalinvoice.ExchangeRate=data;                            
                            $scope.generalinvoice.ExchangeRate=data.exchangeRate;
                            $scope.generalinvoice.fromCurrency=data.fromCurrency;
                            $scope.generalinvoice.toCurrency=data.toCurrency;     
                            $scope.exchagerateGIhdr($scope.generalinvoice.ExchangeRate);
                        
                    }).error(function(data) {
                    });
                    }).error(function(datas) {
                });
                
                }
                
                
                }
            break;
            /*case 'ExchangeRate':   
                $scope.exchagerateGIhdr($scope.generalinvoice.ExchangeRate);    
                break;*/        
            case 'BlRelated':
               
                $scope.generalinvoice.bl='';
                $scope.generalinvoice.dfbl='';
                $scope.generalinvoice.dflo='';
                $scope.generalinvoice.gIDtl=[];
                if($scope.generalinvoice.BlRelated==true){
                    $scope.generalinvoice.dfRelated=false;
                }
                break;
            case 'dfRelated':
                
                $scope.generalinvoice.bl='';
                $scope.generalinvoice.dfbl='';
                $scope.generalinvoice.dflo='';
                $scope.generalinvoice.gIDtl=[];
                $scope.DFblNos=[];
                $scope.DFloNos=[];
                if($scope.generalinvoice.dfRelated==true){
                    $scope.generalinvoice.BlRelated=false;
                    if($scope.generalinvoice.Voyage !=''  ){
                    $http.get('app/generalinvoice/getDFBlList?VoyageCode='+ $scope.generalinvoice.Voyage+'&customer=' +$scope.generalinvoice.CustomerName+'&subslot=' +$scope.generalinvoice.subslot).success(function(data) {
                        debugger;
                        $scope.DFblNos=data.lDFBlList;
                        $scope.DFloNos=data.lDFLOList;

                            $timeout(function() { 
                                $('#txtBlNO').multiselect('deselectAll', false);
                                $('#txtBlNO').multiselect('updateButtonText');
                                $("#txtBlNO").multiselect('rebuild');
                            }, 2, false); 
                                $("#txtBlNO").multiselect({
                                    maxHeight: 400,
                                    includeSelectAllOption: true,
                                    selectAllText: 'Select All',
                                    enableFiltering: true,
                                    enableCaseInsensitiveFiltering: true,
                                    filterPlaceholder: 'Search',
                                    onChange: function(element, checked) {
                                        debugger;
                                      var blCodes = "";
                                      if($scope.generalinvoice.dfbls.length>0){
                                          angular.forEach($scope.generalinvoice.dfbls, function (item, key) {
                                              debugger;
                                              if($scope.generalinvoice.dfbls.length>0){
                                                  debugger;
                                                  if($scope.generalinvoice.dfbls[key]!=undefined){
                                                       
                                                      if(blCodes==""){
                                                          blCodes = item.id;
                                                      }else{
                                                          blCodes +=","+ item.id;
                                                      }       
                                                      $scope.generalinvoice.dfbl = blCodes;
                                                  }                             
                                              }                              
                                          });
                                      }else{
                                          $scope.generalinvoice.dfbl = '';
                                      }
                                      console.log($scope.generalinvoice.dfbl);
                                    }
                                  });
                                $("#txtBlNO").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
                               
                                
                                $timeout(function() { 
                                    $('#txtloNO').multiselect('deselectAll', false);
                                    $('#txtloNO').multiselect('updateButtonText');
                                    $("#txtloNO").multiselect('rebuild');
                                }, 2, false); 
                                $("#txtloNO").multiselect({
                                    maxHeight: 400,
                                    includeSelectAllOption: true,
                                    selectAllText: 'Select All',
                                    enableFiltering: true,
                                    enableCaseInsensitiveFiltering: true,
                                    filterPlaceholder: 'Search',
                                    onChange: function(element, checked) {
                                        debugger;
                                      var blCodes = "";
                                      if($scope.generalinvoice.dflos.length>0){
                                          angular.forEach($scope.generalinvoice.dflos, function (item, key) {
                                              debugger;
                                              if($scope.generalinvoice.dflos.length>0){
                                                  debugger;
                                                  if($scope.generalinvoice.dflos[key]!=undefined){
                                                       
                                                      if(blCodes==""){
                                                          blCodes = item.id;
                                                      }else{
                                                          blCodes +=","+ item.id;
                                                      }       
                                                      $scope.generalinvoice.dflo = blCodes;
                                                  }                             
                                              }                              
                                          });
                                      }else{
                                          $scope.generalinvoice.dflo = '';
                                      }
                                      console.log($scope.generalinvoice.dflo);
                                    }
                                  });
                                $("#txtloNO").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
                                
                            
                    }).error(function(data) {
                    });
                    } else{
                        $scope.DFblNos='';
                    }
                }
                break;   
                case 'subslot':
                
                $scope.generalinvoice.bl='';
                $scope.generalinvoice.dfbl='';
                $scope.generalinvoice.dflo='';
                $scope.generalinvoice.gIDtl=[];
                $scope.DFblNos=[];
                $scope.DFloNos=[];
                if($scope.generalinvoice.dfRelated==true){
                    $scope.generalinvoice.BlRelated=false;
                    if($scope.generalinvoice.Voyage !=''  ){
                    $http.get('app/generalinvoice/getDFBlList?VoyageCode='+ $scope.generalinvoice.Voyage+'&customer=' +$scope.generalinvoice.CustomerName+'&subslot=' +$scope.generalinvoice.subslot).success(function(data) {
                           
                        debugger;
                        $scope.DFblNos=data.lDFBlList;
                        $scope.DFloNos=data.lDFLOList;
                            $timeout(function() { 
                                $('#txtBlNO').multiselect('deselectAll', false);
                                $('#txtBlNO').multiselect('updateButtonText');
                                $("#txtBlNO").multiselect('rebuild');
                            }, 2, false);
                           
                            
                                $("#txtBlNO").multiselect({
                                    maxHeight: 400,
                                    includeSelectAllOption: true,
                                    selectAllText: 'Select All',
                                    enableFiltering: true,
                                    enableCaseInsensitiveFiltering: true,
                                    filterPlaceholder: 'Search',
                                    onChange: function(element, checked) {
                                        debugger;
                                      var blCodes = "";
                                      if($scope.generalinvoice.dfbls.length>0){
                                          angular.forEach($scope.generalinvoice.dfbls, function (item, key) {
                                              debugger;
                                              if($scope.generalinvoice.dfbls.length>0){
                                                  debugger;
                                                  if($scope.generalinvoice.dfbls[key]!=undefined){
                                                       
                                                      if(blCodes==""){
                                                          blCodes = item.id;
                                                      }else{
                                                          blCodes +=","+ item.id;
                                                      }       
                                                      $scope.generalinvoice.dfbl = blCodes;
                                                  }                             
                                              }                              
                                          });
                                      }else{
                                          $scope.generalinvoice.dfbl = '';
                                      }
                                      console.log($scope.generalinvoice.dfbl);
                                    }
                                  });
                                $("#txtBlNO").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
                               
                                
                                $timeout(function() { 
                                    $('#txtloNO').multiselect('deselectAll', false);
                                    $('#txtloNO').multiselect('updateButtonText');
                                    $("#txtloNO").multiselect('rebuild');
                                }, 2, false); 
                                $("#txtloNO").multiselect({
                                    maxHeight: 400,
                                    includeSelectAllOption: true,
                                    selectAllText: 'Select All',
                                    enableFiltering: true,
                                    enableCaseInsensitiveFiltering: true,
                                    filterPlaceholder: 'Search',
                                    onChange: function(element, checked) {
                                        debugger;
                                      var blCodes = "";
                                      if($scope.generalinvoice.dflos.length>0){
                                          angular.forEach($scope.generalinvoice.dflos, function (item, key) {
                                              debugger;
                                              if($scope.generalinvoice.dflos.length>0){
                                                  debugger;
                                                  if($scope.generalinvoice.dflos[key]!=undefined){
                                                       
                                                      if(blCodes==""){
                                                          blCodes = item.id;
                                                      }else{
                                                          blCodes +=","+ item.id;
                                                      }       
                                                      $scope.generalinvoice.dflo = blCodes;
                                                  }                             
                                              }                              
                                          });
                                      }else{
                                          $scope.generalinvoice.dflo = '';
                                      }
                                      console.log($scope.generalinvoice.dflo);
                                    }
                                  });
                                $("#txtloNO").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
                                
                            
                    }).error(function(data) {
                    });
                    } else{
                        $scope.DFblNos='';
                    }
                }
                break;   
            case 'CurrencyName':   
                $scope.getcurrencyValues($scope.generalinvoice.CurrencyName);    
                
            break;
        }
    }
    
    
    $scope.generateSel=function(id){
        $("#"+id).multiselect({
            maxHeight: 200,   
            includeSelectAllOption: true,
            disableIfEmpty: true,
            enableCaseInsensitiveFiltering: true,
            onDropdownHide: function (event) {
                
            }
          });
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
        $scope.generalinvoice.gIDtl=[];
        ngDialog.close();

        $state.go("app.finance.invoice.generalinvoiceadd");
    }
    $scope.generateConfirm= function() {
        $http.get('app/generalinvoice/fetchDetailList?bl='+$scope.generalinvoice.bl).success(function(datas) {
            console.log(datas.gIDtl);
            $scope.generalinvoice.gIDtl = datas.gIDtl;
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
        $scope.generalinvoice.gIDtl.push(giRow);
    }

    $scope.generalInvoiceDtlList();
    
    $scope.addRow = function(gitable) {
        var table = {
                select : '',
                subAccountCode: '',
                subGroupCode: '',
                accountHead : '',
                narration : '',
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
        $scope.generalinvoice.gIDtl = $scope.tablerow;
    };
   
    $scope.getcurrencyValues = function(currencyValue){
        if(currencyValue!=null && currencyValue!=undefined && currencyValue!=""){
            $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode='+currencyValue).success(function(data) {
                debugger;
                //$scope.generalinvoice.ExchangeRate=data;                            
            //    $scope.generalinvoice.ExchangeRate=data.exchangeRate;
                $scope.generalinvoice.fromCurrency=data.fromCurrency;
                $scope.generalinvoice.toCurrency=data.toCurrency; 
                
                $http.get('app/commonUtility/getDatebasedExchangeRate?currencyCode='+currencyValue+'&invoicedate='+$scope.generalinvoice.InvoiceDate).success(function(data) {
                        $scope.generalinvoice.ExchangeRate=data;
                }).error(function(data) {
                });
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
                angular.forEach($scope.generalinvoice.gIDtl, function(giRow,giIndex){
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
//                        var bcAmt = Math.round(((isNaN(parseFloat( giRow.tcAmount, 10))?0: giRow.tcAmount) / parseFloat(exchangeRate))*100)/100;                    
                        var bcAmt = giRow.bcAmount;
                        var tcAmt = Math.round(((isNaN(parseFloat(giRow.bcAmount, 10))?0:giRow.bcAmount) * parseFloat(exchangeRate))*100)/100;
                        giRow.tcAmount = isNaN(tcAmt)?0:tcAmt.toFixed(2);  
                        giRow.bcAmount = parseFloat(bcAmt).toFixed(2);
                    } 
                });        
            }
              
            
        }
        $scope.calculateTotalAmount($scope.generalinvoice.gIDtl);
     }
    
    $scope.exchagerateGIhdrtemp = function(){
        debugger; 
        
        var bcAmount=0.0, tcAmount=0.0;
        
        
        giRow.tcAmount = 0.0;
        giRow.bcAmount = 0.0;
        TotalBCamount = 0.0, TotalTCamount = 0.0;
        $scope.generalinvoice.TotalBCamount = 0.0;
        $scope.generalinvoice.TotalTCamount = 0.0;
        //$scope.calculateTotalAmount($scope.generalinvoice.gIDtl);
        
        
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
            
            //if(row.vatTcAmount=='NaN'|| row.vatBcAmount=='NaN'){
               
            
        }
        $scope.calculateTotalAmount($scope.generalinvoice.gIDtl);
    };

    $scope.calculateBCtoTCAmount = function(bcAmount, trIndex, row) {
        debugger;
        if (bcAmount != null) {
            if ($scope.generalinvoice.ExchangeRate != 0 && $scope.generalinvoice.ExchangeRate != ""){
                //var tcAmt = (parseFloat(bcAmount) * $scope.generalinvoice.ExchangeRate).toFixed(2);
               /* var bcAmount = parseFloat(bcAmount) || 0; // Ensure bcAmount is a number, default to 0 if not
				var exchangeRate = parseFloat($scope.generalinvoice.ExchangeRate);
				var tcAmt = Math.round((bcAmount * exchangeRate) * 100) / 100;*/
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
        $scope.calculateTotalAmount($scope.generalinvoice.gIDtl);
    };
    
    $scope.calculateTotalAmount = function(tables) {
        debugger;
        var TotalBCamount = 0.0, TotalTCamount = 0.0;
     
        angular.forEach(tables, function(row, index) {
            
            if($scope.generalinvoice.gIDtl[index].vatBcAmount=='NaN'){
                $scope.generalinvoice.gIDtl[index].vatBcAmount =0.0;
         
            }
            if($scope.generalinvoice.gIDtl[index].vatTcAmount=='NaN'){
                $scope.generalinvoice.gIDtl[index].vatTcAmount  =0.0;
            }
            
            TotalBCamount = (parseFloat(TotalBCamount) + parseFloat(row.bcAmount)).toFixed(2);
            TotalTCamount = (parseFloat(TotalTCamount) + parseFloat(row.tcAmount)).toFixed(2);
            if($scope.generalinvoice.CompanyCode=='C0001'){
            TotalBCamount = (parseFloat(TotalBCamount) + parseFloat(row.vatBcAmount)).toFixed(2);
            TotalTCamount = (parseFloat(TotalTCamount) + parseFloat(row.vatTcAmount)).toFixed(2);
            }else if($scope.generalinvoice.CompanyCode=='C0029'){
                TotalBCamount = (parseFloat(TotalBCamount) + parseFloat(row.vatBcAmount)).toFixed(2);
                TotalTCamount = (parseFloat(TotalTCamount) + parseFloat(row.vatTcAmount)).toFixed(2);
            }else if($scope.generalinvoice.CompanyCode=='C0033'){
                TotalBCamount = (parseFloat(TotalBCamount) + parseFloat(row.vatBcAmount)).toFixed(2);
                TotalTCamount = (parseFloat(TotalTCamount) + parseFloat(row.vatTcAmount)).toFixed(2);
            }
            
           

        });
      if(TotalBCamount=='NaN' || TotalTCamount=='NaN'){  
          if(TotalBCamount=='NaN'){
        $scope.generalinvoice.TotalBCamount = 0.0;
        }
        if(TotalTCamount=='NaN'){
        $scope.generalinvoice.TotalTCamount = 0.0;
        
        }
      }
        else{
            $scope.generalinvoice.TotalBCamount = TotalBCamount;
            $scope.generalinvoice.TotalTCamount = TotalTCamount;
            
        }
     
      
      
    };
    
    $scope.getEdit = function(sInvoiceNo) {
        var url = 'app/generalinvoice/edit?generalInvoiceNo=' + sInvoiceNo;
        $http.get(url).success(function(result) {
            debugger;
            $scope.generalinvoice.InvoiceDate = result.InvoiceDate;
            $scope.generalinvoice.bLlist= result.bLlist;
            $scope.generalinvoice.customerList= result.customerList;
            $scope.mloList= result.mloList;
            $scope.generalinvoice.voyagehdrList= result.voyageList;
            $scope.generalinvoice.porthdrList= result.portList;
            $scope.generalinvoice.VesselhdrList= result.vesselList;

            $scope.generalinvoice.BlRelated = result.BlRelated;
            $scope.generalinvoice.dfRelated = result.dfRelated;
            $scope.generalinvoice.Company = result.Company;
            $scope.generalinvoice.CompanyCode = result.CompanyCode;
            $scope.generalinvoice.CurrencyCode = result.CurrencyCode;
            $scope.generalinvoice.CurrencyName = result.CurrencyName;
            $scope.generalinvoice.CustomerCode = result.CustomerCode;
            $scope.generalinvoice.CustomerName = result.CustomerName;
            $scope.generalinvoice.ExchangeRate = result.ExchangeRate;
           
           // $scope.getcurrencyValues($scope.generalinvoice.CurrencyName);
            var date= result.InvoiceDate;
            var d=new Date(date.split("-").reverse().join("/"));
            var dd=d.getDate();
            var mm=d.getMonth()+1;
            var yy=d.getFullYear();
            var invoiceFormattedDate=dd+"/"+mm+"/"+yy;
            
            $scope.generalinvoice.InvoiceDate = invoiceFormattedDate;
            $scope.generalinvoice.InvoiceNo = result.InvoiceNo;
           // $scope.generalinvoice.MloCode = result.MloName;
            $scope.generalinvoice.MloName = result.MloName;
            $scope.generalinvoice.Pod = result.Pod;
            $scope.generalinvoice.Pol = result.Pol;
            $scope.generalinvoice.Port = result.Port;
            $scope.generalinvoice.PortSequence = result.PortSequence;
            $scope.generalinvoice.ServiceCode = result.ServiceCode;
            $scope.generalinvoice.ServiceName = result.ServiceName;
            $scope.generalinvoice.Subject = result.Subject;
            /*$scope.generalinvoice.TotalBCamount = result.TotalBCamount;
            $scope.generalinvoice.TotalTCamount = result.TotalTCamount;*/
            $scope.generalinvoice.Unit20 = result.Unit20;
            $scope.generalinvoice.Unit40 = result.Unit40;
            //$scope.generalinvoice.VesselCode = result.VesselCode;
            $scope.generalinvoice.VesselName = result.VesselName;
            $scope.generalinvoice.Voyage = result.Voyage;
            
            $scope.generalinvoice.gIDtl = result.gIDtl;
            
            $scope.calculateTotalAmount($scope.generalinvoice.gIDtl);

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


app.controller('GIDFpopupCtrl', function($scope, $rootScope, $http, $filter, logger, ngDialog, invoiceNo,$timeout,$location,$state ) {
    $scope.generalinvoice.dfbls=[];
    $scope.generalinvoice.dfbl ='';
    $scope.DFblNo=[];
    $scope.generalinvoice.dflos=[];
    $scope.generalinvoice.dflo ='';
    $scope.DFloNo=[];
    $scope.generalinvoice.invoiceNo =invoiceNo;
    debugger;
  
$http.get('app/generalinvoice/getDFBlListByInvoiceNo?InvoiceNo='+ invoiceNo).success(function(data) {
    console.log("getDFBlListByInvoiceNo :"+ data);
    $scope.DFblNos=data.lDFBlList; 
    $scope.DFloNos=data.lDFLOList; 
}).error(function(data) {
});

$http.get('app/generalinvoice/getSelectedDFBlListByInvoiceNo?InvoiceNo='+ invoiceNo).success(function(data) {
    $timeout(function() { 
        if(data.mulBl == null){
            $scope.generalinvoice.dfbls=[];   
          }else{
               $scope.generalinvoice.dfbls= data.mulBl;
          }

          if(data.mulLo == null){
            $scope.generalinvoice.dflos=[];   
          }else{
               $scope.generalinvoice.dflos= data.mulLo;
          } 
        }, 2, false);
    
      
}).error(function(data) {
});




    $scope.cancelng = function() {
        ngDialog.close();
    }

   

    $scope.saveAllocatedDFBL = function(displayedCollection) {
        debugger;
        $scope.generalinvoice.dfbl='';
        $scope.generalinvoice.dflo='';
        if($scope.generalinvoice.dfbls.length>0){
            $scope.generalinvoice.dfbl=$scope.generalinvoice.dfbls.join(",");
        }
        
        console.log($scope.generalinvoice.dfbl);
        
        if($scope.generalinvoice.dflos.length>0){
            $scope.generalinvoice.dflo=$scope.generalinvoice.dflos.join(",");
        }
        console.log($scope.generalinvoice.dflo);
       
        
        $http.post('app/generalinvoice/AllocateDfBL', $scope.generalinvoice).success(function(data) {
            if (data.success == true) {
                    logger.logSuccess("Allocated successfully!");
                    $scope.cancelng();
                    $state.go($state.current, {}, {reload: true});
            } else {
                if(data.message != null && data.message !=''){
                    logger.logError(data.message);
                }else{
                logger.logError("Unable to Allocate");
                }
            }
        }).error(function(data) {
        });
        
    }

     

});

app.controller('dfProformaInvoiceViewCtrl', function($scope, $window, $rootScope, $location, $filter, $http, logger, 
        $log, ngDialog, $modal, utilsService, ListService, $stateParams,$timeout,validationService,toaster,$state) {
    
    $scope.generalinvoice = {
            invoiceNo:'',workOrder:'', invoiceDate:'', company:'', companyCode:'', blRelated:'',  dfRelated : '', customerName:'', QuotationNumber:'', customerCode:'',
            mloCode:'', mloName:'', subject:'', currencyName:'', currencyCode:'', exchangeRate:'',
            voyageCode:'', vesselCode:'', vesselName:'', serviceCode:'', serviceName:'', unit20:'', unit40:'', pol:'', pod:'',
            sailingDate:'', bl:'', port:'', portSequence:'', accountHeadName:'', accountHeadCode:'', 
            TotalBCamount:'',gIDtl:[], TotalTCamount:'', gIDtl:[],chkvoyage:'',

            customerAddress:'', customerPhoneNo:'', customerFaxNo:'', customerEmail:'', companyAddress:'',
            companyPhoneNo:'', companyFaxNo:'', companyEmail:'', companyCurrency:''
        }
    
    
    var test= $rootScope.name;
    
    
    $scope.voyage=true;
    
    if (test==false) {
        
        $scope.voyage = false;
        
    } else {
        
       
    }
    
    $scope.generalInvoiceDtlList = function() {
        var giRow = {
                select : '',
                subAccountCode: '',  subGroupCode: '', accountHead : '', narration : '', bcAmount : '',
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
     
  
            var url = 'app/dfProformainvoice/getDfProformaInvoiceView?invoiceNo=' + invoiceNo;
            $http.get(url).success(function(result) {
                debugger;
                console.log(result);
                 result.invoiceNo = invoiceNo;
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
            var url = 'app/generalinvoice/getGeneralInvoiceView?invoiceNo=' + invoiceNo1;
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
  
          var url = 'app/dfProformainvoice/print?invoiceNo=' +invoiceNo+'&chkvoyage='+$scope.voyage;
        //var url = 'app/generalinvoice/print?invoiceNo=' +invoiceNo;
        var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();   
     }

    $scope.cancel = function() {
        $location.path("/deadfrieght/dfproformainvoice/list");
    };
    
    $scope.cancelStack = function() {
        $location.path("/invoice/stackinvoice/list");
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

    this.getCustomerListByVoyage = function(VoyageCode) {
        var customerList = $q.defer();
        $http.get('app/generalinvoice/getCustomerListByVoyage?VoyageCode=' + VoyageCode).success(function(data) {
            customerList.resolve(data);
        }).error(function(data) {
            customerList.reject("Failed to get Customer List");
        });
        return customerList.promise;
    }
    
    this.getMloList = function(customerCode,pol) {
        var mloList = $q.defer();
        $http.get('app/generalinvoice/getMloList?CustomerCode=' + customerCode+'&pol=' +pol).success(function(data) {
            mloList.resolve(data);
            

        }).error(function(data) {

            mloList.reject("Failed to get Mlo List");

        });
        return mloList.promise;
    }
    
    this.getSafeenPayerBothList = function(customerCode,pol) {
        var mloList = $q.defer();
        $http.get('app/generalinvoice/getMloListNew?CustomerCode=' + customerCode+'&pol=' +pol).success(function(data) {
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
        $http.get('app/commonUtility/voyageList?vesselCode='+ vesselCode).success(function(data) {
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
    
//    this.getBlList = function(VoyageId,pol,customer) {
//        var blList = $q.defer();
//        $http.get('app/generalinvoice/getBlList?voyageCode=' + VoyageId+'&pol=' +pol+'&customer='+customer).success(function(data) {
//            blList.resolve(data);
//
//        }).error(function(data) {
//
//            blList.reject("Failed to get Mlo List");
//
//        });
//        return blList.promise;
//    }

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
        $http.get('app/generalinvoice/getAccountHeadList').success(function(data) {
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
    $scope.$watch('generalinvoice.gIDtl[trIndex].voyageCode', function(newValue, oldValue) {
        debugger;
        if (newValue != '' && newValue != undefined) {
                $http.get('app/commonUtility/getVesselService?voyageCode='+newValue).success(function(datas) {
                    $scope.generalinvoice.gIDtl[$scope.$index].vesselCode=datas.vesselCode;
                    $scope.generalinvoice.gIDtl[$scope.$index].sectorCode=datas.sectorCode;
                    }).error(function(datas) {
                });
          
                $http.get('app/purchaseinvoice/getVoyagecheck?voyageCode='+newValue + '&accountcode='+$scope.generalinvoice.gIDtl[$scope.$index].accountHead).success(function(datas) {
                    if(datas.success==true){
                     //logger.logError("The selected voyage("+newValue+") is closed("+datas.date+") in the wpr.");
      			   //$scope.generalinvoice.gIDtl[$scope.$index].voyageCode='';
                    	$scope.generalinvoice.lockedvoyages=true;
                    }
                    
                    // $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sectorCode=datas.sectorCode;
                     }).error(function(datas) {
                 });
                
       
        }
        
       
    });
    
    
    
    $scope.$watch('generalinvoice.CompanyCode', function(newValue, oldValue) {
    	  $http.get('app/commonUtility/getBothVesselListCompany?CompanyCode='+newValue).success(function(datas) {
              $scope.vesselList = datas;
              }).error(function(datas) {
          });
    	
    });
    
  //Voyage based PORT display //
    $scope.$watch('generalinvoice.gIDtl[trIndex].voyageCode', function(newValue, oldValue) {
        if(newValue!=undefined && newValue!=null && newValue!='' && newValue!='MISC.VOYAGES'){
            $http.post('app/commonUtility/getPortByVoyage?voyageId='+newValue).success(function(datas) {
                $scope.portList = datas.portList;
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
    
/*    $scope.$watch('generalinvoice.gIDtl[trIndex].vatPerc', function(newValue, oldValue) {
      
        debugger;
        if (newValue != '' && newValue != undefined) {
            if($scope.generalinvoice.gIDtl[$scope.$index].bcAmount!='' && $scope.generalinvoice.gIDtl[$scope.$index].tcAmount!=null && $scope.generalinvoice.gIDtl[$scope.$index].tcAmount!=undefined){                  
                if($scope.generalinvoice.CurrencyName!='USD' && $scope.generalinvoice.CurrencyName!='MYR'){
                    $scope.generalinvoice.gIDtl[$scope.$index].vatTcAmount =  parseFloat((parseFloat($scope.generalinvoice.gIDtl[$scope.$index].bcAmount)*3.6725)*(parseInt(newValue)/100)).toFixed(2);
                    $scope.generalinvoice.gIDtl[$scope.$index].vatBcAmount =  parseFloat((parseFloat($scope.generalinvoice.gIDtl[$scope.$index].bcAmount))*(parseInt(newValue)/100)).toFixed(2);
                    }else if($scope.generalinvoice.CurrencyName=='MYR'){
                        $scope.generalinvoice.gIDtl[$scope.$index].vatTcAmount =  parseFloat((parseFloat($scope.generalinvoice.gIDtl[$scope.$index].bcAmount)*$scope.generalinvoice.ExchangeRate)*(parseInt(newValue)/100)).toFixed(2);
                        $scope.generalinvoice.gIDtl[$scope.$index].vatBcAmount =  parseFloat((parseFloat($scope.generalinvoice.gIDtl[$scope.$index].bcAmount))*(parseInt(newValue)/100)).toFixed(2);
                    }
                   else{
                       $scope.generalinvoice.gIDtl[$scope.$index].vatTcAmount =  parseFloat((parseFloat($scope.generalinvoice.gIDtl[$scope.$index].bcAmount))*(parseInt(newValue)/100)).toFixed(2);
                       $scope.generalinvoice.gIDtl[$scope.$index].vatBcAmount =  parseFloat((parseFloat($scope.generalinvoice.gIDtl[$scope.$index].bcAmount))*(parseInt(newValue)/100)).toFixed(2);}
                    }
              $scope.calculateTotalAmount($scope.generalinvoice.gIDtl);
       }
      
    });*/
    
    $scope.$watch('generalinvoice.gIDtl[trIndex].accountHead', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.generalinvoice.gIDtl[$scope.$index].voyageCode = $scope.generalinvoice.voyage;
            $scope.generalinvoice.gIDtl[$scope.$index].vesselCode = $scope.generalinvoice.VesselName;
            $scope.generalinvoice.gIDtl[$scope.$index].sectorCode = $scope.generalinvoice.ServiceName;
            
            if($scope.generalinvoice.CompanyCode !='' ) {
                debugger;
               $scope.voyageList=[];
                $http.get('app/commonUtility/voyageListByCompany?company='+$scope.generalinvoice.CompanyCode).success(function(datas) {
                $scope.voyageList = datas;
                }).error(function(datas) {
                logger.logError("Error Please Try Again");
            });
           }
            
             if($scope.generalinvoice.CompanyCode=='C0001'){
       
            var acc=[];
            acc.push($scope.generalinvoice.gIDtl[$scope.$index]);
            var obj=angular.copy($scope.generalinvoice);
            obj.gIDtl =acc;
            $http.post('app/dfProformainvoice/vatAccount',obj).success(function(datas)
             { 
          if(datas.success==true){
              
              if($scope.generalinvoice.gIDtl[$scope.$index].tcAmount=='' || $scope.generalinvoice.gIDtl[$scope.$index].tcAmount==null || $scope.generalinvoice.gIDtl[$scope.$index].tcAmount==undefined){                  
                  $scope.generalinvoice.gIDtl[$scope.$index].tcAmount = 0;                
              }
              if($scope.generalinvoice.gIDtl[$scope.$index].bcAmount=='' || $scope.generalinvoice.gIDtl[$scope.$index].bcAmount==null || $scope.generalinvoice.gIDtl[$scope.$index].bcAmount==undefined){                  
                  $scope.generalinvoice.gIDtl[$scope.$index].bcAmount = 0;                
              }
              $scope.generalinvoice.gIDtl[$scope.$index].vatAccount = datas.bGeneralInvoice.vatAccount;
              $scope.generalinvoice.gIDtl[$scope.$index].vatType = datas.bGeneralInvoice.vatType;
              $scope.generalinvoice.gIDtl[$scope.$index].vatTcAmount =  datas.bGeneralInvoice.vatTcAmount;
              $scope.generalinvoice.gIDtl[$scope.$index].vatBcAmount =  datas.bGeneralInvoice.vatBcAmount;
              $scope.generalinvoice.gIDtl[$scope.$index].vatPerc =  parseInt(datas.bGeneralInvoice.vatPerc).toString();
            
            }else if(datas.success==false){
              $scope.generalinvoice.gIDtl[$scope.$index].accountHead='';
              $scope.generalinvoice.gIDtl[$scope.$index].isSubAccountCode =false;

              logger.logError(datas.message);
              return;
              }
                 }).error(function(datas) {
            });
            
            $http.get('app/commonUtility/getVatAccountListInv?company='+$scope.generalinvoice.CompanyCode+"&currency="+$scope.generalinvoice.CurrencyName).success(function(datas) {
                $scope.vatAccountList = datas;
                }).error(function(datas) {
            });
            
            $http.get('app/commonUtility/getVatTypeList?company='+$scope.generalinvoice.CompanyCode).success(function(datas) {
                $scope.vatTypeList = datas;
                }).error(function(datas) {
            });
            $http.get('app/commonUtility/getVatPercList?company='+$scope.generalinvoice.CompanyCode).success(function(datas) {
                $scope.vatPercList = datas;
                }).error(function(datas) {
            });
            
            }else if ($scope.generalinvoice.CompanyCode=='C0029'){
                
                var acc=[];
                acc.push($scope.generalinvoice.gIDtl[$scope.$index]);
                var obj=angular.copy($scope.generalinvoice);
                obj.gIDtl =acc;
                $http.post('app/generalinvoice/vatAccount',obj).success(function(datas) { 
              if(datas.success==true){
                  
                  if($scope.generalinvoice.gIDtl[$scope.$index].tcAmount=='' || $scope.generalinvoice.gIDtl[$scope.$index].tcAmount==null || $scope.generalinvoice.gIDtl[$scope.$index].tcAmount==undefined){                  
                      $scope.generalinvoice.gIDtl[$scope.$index].tcAmount = 0;                
                  }
                  if($scope.generalinvoice.gIDtl[$scope.$index].bcAmount=='' || $scope.generalinvoice.gIDtl[$scope.$index].bcAmount==null || $scope.generalinvoice.gIDtl[$scope.$index].bcAmount==undefined){                  
                      $scope.generalinvoice.gIDtl[$scope.$index].bcAmount = 0;                
                  }
                  $scope.generalinvoice.gIDtl[$scope.$index].vatAccount = datas.bGeneralInvoice.vatAccount;
                  $scope.generalinvoice.gIDtl[$scope.$index].vatType = datas.bGeneralInvoice.vatType;
                  $scope.generalinvoice.gIDtl[$scope.$index].vatTcAmount =  datas.bGeneralInvoice.vatTcAmount;
                  $scope.generalinvoice.gIDtl[$scope.$index].vatBcAmount =  datas.bGeneralInvoice.vatBcAmount;
                  $scope.generalinvoice.gIDtl[$scope.$index].vatPerc =  parseInt(datas.bGeneralInvoice.vatPerc).toString();
                
                }else if(datas.success==false){
                  $scope.generalinvoice.gIDtl[$scope.$index].accountHead='';
                  logger.logError(datas.message);
                  }
                     }).error(function(datas) {
                });
                
                $http.get('app/commonUtility/getVatAccountListInv?company='+$scope.generalinvoice.CompanyCode+"&currency="+$scope.generalinvoice.CurrencyName).success(function(datas) {
                    $scope.vatAccountList = datas;
                    }).error(function(datas) {
                });
                
                $http.get('app/commonUtility/getVatTypeList?company='+$scope.generalinvoice.CompanyCode).success(function(datas) {
                    $scope.vatTypeList = datas;
                    }).error(function(datas) {
                });
                $http.get('app/commonUtility/getVatPercList?company='+$scope.generalinvoice.CompanyCode).success(function(datas) {
                    $scope.vatPercList = datas;
                    }).error(function(datas) {
                });
            }
             
else if ($scope.generalinvoice.CompanyCode=='C0033'){
                
                var acc=[];
                acc.push($scope.generalinvoice.gIDtl[$scope.$index]);
                var obj=angular.copy($scope.generalinvoice);
                obj.gIDtl =acc;
                $http.post('app/generalinvoice/vatAccount',obj).success(function(datas) { 
              if(datas.success==true){
                  
                  if($scope.generalinvoice.gIDtl[$scope.$index].tcAmount=='' || $scope.generalinvoice.gIDtl[$scope.$index].tcAmount==null || $scope.generalinvoice.gIDtl[$scope.$index].tcAmount==undefined){                  
                      $scope.generalinvoice.gIDtl[$scope.$index].tcAmount = 0;                
                  }
                  if($scope.generalinvoice.gIDtl[$scope.$index].bcAmount=='' || $scope.generalinvoice.gIDtl[$scope.$index].bcAmount==null || $scope.generalinvoice.gIDtl[$scope.$index].bcAmount==undefined){                  
                      $scope.generalinvoice.gIDtl[$scope.$index].bcAmount = 0;                
                  }
                  $scope.generalinvoice.gIDtl[$scope.$index].vatAccount = datas.bGeneralInvoice.vatAccount;
                  $scope.generalinvoice.gIDtl[$scope.$index].vatType = datas.bGeneralInvoice.vatType;
                  $scope.generalinvoice.gIDtl[$scope.$index].vatTcAmount =  datas.bGeneralInvoice.vatTcAmount;
                  $scope.generalinvoice.gIDtl[$scope.$index].vatBcAmount =  datas.bGeneralInvoice.vatBcAmount;
                  $scope.generalinvoice.gIDtl[$scope.$index].vatPerc =  parseInt(datas.bGeneralInvoice.vatPerc).toString();
                
                }else if(datas.success==false){
                  $scope.generalinvoice.gIDtl[$scope.$index].accountHead='';
                  logger.logError(datas.message);
                  }
                     }).error(function(datas) {
                });
                
                $http.get('app/commonUtility/getVatAccountListInv?company='+$scope.generalinvoice.CompanyCode+"&currency="+$scope.generalinvoice.CurrencyName).success(function(datas) {
                    $scope.vatAccountList = datas;
                    }).error(function(datas) {
                });
                
                $http.get('app/commonUtility/getVatTypeList?company='+$scope.generalinvoice.CompanyCode).success(function(datas) {
                    $scope.vatTypeList = datas;
                    }).error(function(datas) {
                });
                $http.get('app/commonUtility/getVatPercList?company='+$scope.generalinvoice.CompanyCode).success(function(datas) {
                    $scope.vatPercList = datas;
                    }).error(function(datas) {
                });
            }
            if(newValue == '10080001'){
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.generalinvoice.gIDtl[$scope.$index].accounttype=response.accountType;
                   //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                     //   isSubAccountCode =false;
                        $scope.generalinvoice.gIDtl[$scope.$index].isSubAccountCode =true;

                        
                    }
                $scope.generalinvoice.gIDtl[$scope.$index].isSubAccountCode =true;
                $http.get('app/commonUtility/getSubAccountCodeListTradeDebtors').success(function(datas) {
                    $scope.generalinvoice.gIDtl[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                });
                });
            }
            
            else  if(newValue == '20010001' || newValue == '10090017' || newValue == '10040007' || newValue =='10040008' || newValue=='10070002' || newValue=='10120001' || newValue=='10070004' || newValue=='10040004'){
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.generalinvoice.gIDtl[$scope.$index].accounttype=response.accountType;
                   //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }
                $scope.generalinvoice.gIDtl[$scope.$index].isSubAccountCode =true;
                $http.get('app/commonUtility/getonlySupplier').success(function(datas) {
                    $scope.generalinvoice.gIDtl[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                });   
                });
            }
            
            else if(newValue =='20020006'){ 
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.generalinvoice.gIDtl[$scope.$index].accounttype=response.accountType;
                   // if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode = false;
                        
                    }else{
                        $scope.generalinvoice.gIDtl[$scope.$index].isSubAccountCode =true;
                        $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR1').success(function(datas) {
                  
                            $scope.generalinvoice.gIDtl[$scope.$index].subAccountCodeList= datas; 
                        
                });
            }
                    
                });
            }
            /*else if(newValue == '20010001'){
                $scope.generalinvoice.gIDtl[$scope.$index].isSubAccountCode =true;
                $http.get('app/commonUtility/getSubAccountCodeListTradeCreditors').success(function(datas) {
                    $scope.generalinvoice.gIDtl[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                });   
            }*/else if(newValue == '20010004'){
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.generalinvoice.gIDtl[$scope.$index].accounttype=response.accountType;
                   //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }
                $scope.generalinvoice.gIDtl[$scope.$index].isSubAccountCode =true;
                $http.get('app/commonUtility/getJvPartnerAccount').success(function(datas) {
                    $scope.generalinvoice.gIDtl[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                });
                });
            }else if(newValue == '10070001'){
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.generalinvoice.gIDtl[$scope.$index].accounttype=response.accountType;
                   //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }
                
                $scope.generalinvoice.gIDtl[$scope.$index].isSubAccountCode =true;
                $http.get("app/commonUtility/getStaffListForAdvances?companyCode="+$scope.generalinvoice.CompanyCode).success(function(datas) {
                    $scope.generalinvoice.gIDtl[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                });   
                });
            }else if(newValue == '20010004'){
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.generalinvoice.gIDtl[$scope.$index].accounttype=response.accountType;
                   // (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }
                $scope.generalinvoice.gIDtl[$scope.$index].isSubAccountCode =true;
                $http.get('app/commonUtility/getJvPartnerAccount').success(function(datas) {
                    $scope.generalinvoice.gIDtl[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                }); 
                });
            }else if(newValue == '20050015'){
                    $http.get('app/commonUtility/getonlypayerForJV').success(function(datas) {
                        $scope.generalinvoice.gIDtl[$scope.$index].subAccountCodeList = datas;
                        $scope.generalinvoice.gIDtl[$scope.$index].isSubAccountCode=true;
                        }).error(function(datas) {
                    });   
                }
            else if(newValue == '20010002'){
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.generalinvoice.gIDtl[$scope.$index].accounttype=response.accountType;
                   //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }
                $scope.generalinvoice.gIDtl[$scope.$index].isSubAccountCode =true;
                $http.get('app/commonUtility/getAgentList').success(function(datas) {
                    $scope.generalinvoice.gIDtl[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                });   
                });
            }else if(newValue == '10050001' ||newValue == '10050002' || newValue == '50020002' || newValue == '50020001'){
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.generalinvoice.gIDtl[$scope.$index].accounttype=response.accountType;
                   //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }
                $scope.generalinvoice.gIDtl[$scope.$index].isSubAccountCode =true;
                $http.get('app/commonUtility/getVessel').success(function(datas) {
                    $scope.generalinvoice.gIDtl[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                });   
                });
            }/*else if(newValue == '10090017'){
                $scope.generalinvoice.gIDtl[$scope.$index].isSubAccountCode =true;
                $http.get('app/commonUtility/getonlySupplier').success(function(datas) {
                    $scope.generalinvoice.gIDtl[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                });   
            }*/else{
                $scope.generalinvoice.gIDtl[$scope.$index].subAccountCodeList=[];
                $scope.generalinvoice.gIDtl[$scope.$index].isSubAccountCode =false;
            }
            
                $http.get('app/commonUtility/getAttributesList?accountCode='+newValue).success(function(datas) {
                $scope.generalinvoice.gIDtl[$scope.$index].attributeList=datas;
                if(newValue==oldValue){
                    $scope.isOnChange =false;
                }else{
                    $scope.isOnChange =true;
                }
                if(!$scope.generalinvoice.isEdit || $scope.isOnChange){
                     
                //$scope.generalinvoice.gIDtl[$scope.$index].voyageCode='';
                //$scope.generalinvoice.gIDtl[$scope.$index].vesselCode='';
                //$scope.generalinvoice.gIDtl[$scope.$index].sectorCode='';
                $scope.generalinvoice.gIDtl[$scope.$index].employeeCode='';
                $scope.generalinvoice.gIDtl[$scope.$index].portCode='';
                $scope.generalinvoice.gIDtl[$scope.$index].portSequence='';
                $scope.generalinvoice.gIDtl[$scope.$index].departmentCode='';
                $scope.generalinvoice.gIDtl[$scope.$index].agentCode='';
                $scope.generalinvoice.gIDtl[$scope.$index].countryCode='';
                $scope.generalinvoice.gIDtl[$scope.$index].customerCode='';
                $scope.generalinvoice.gIDtl[$scope.$index].supplierCode='';
                $scope.generalinvoice.gIDtl[$scope.$index].designationCode='';
                $scope.generalinvoice.gIDtl[$scope.$index].costCenter='';
                $scope.generalinvoice.gIDtl[$scope.$index].companyCode='';
                $scope.generalinvoice.gIDtl[$scope.$index].quantityGO='';
                $scope.generalinvoice.gIDtl[$scope.$index].quantityFO='';
                }
                
                $scope.generalinvoice.gIDtl[$scope.$index].isVoyage=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isVessel=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isService=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isEmployee=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isPort=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isDepartment=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isAgent=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isLocation=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isCustomer=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isSupplier=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isDesignation=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isCostCenter=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isCompany=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isQuantityGO=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isQuantityFO=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isPortSequence=false;
             
                // code added for mandatory
                $scope.generalinvoice.gIDtl[$scope.$index].isVoyageMan=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isVesselMan=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isServiceMan=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isEmployeeMan=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isPortMan=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isDepartmentMan=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isAgentMan=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isLocationMan=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isCustomerMan=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isSupplierMan=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isDesignationMan=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isCostCenterMan=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isQuantityGOMan=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isQuantityFOMan=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isPortSequenceMan=false;
                
                angular.forEach($scope.generalinvoice.gIDtl[$scope.$index].attributeList, function(row, rowindex) {
                    debugger;
                    if(row.attributeName == "Voyage"){
                        $scope.generalinvoice.gIDtl[$scope.$index].isVoyage=true;                       
                       /* if($scope.generalinvoice.Voyage !='')
                            $scope.generalinvoice.gIDtl[$scope.$index].voyageCode=$scope.generalinvoice.Voyage;*/
                        console.log("row.isMandatory" +row.isMandatory)
                        if(row.isMandatory == 'Y'){
                            if($scope.isOwner)
                                $scope.generalinvoice.gIDtl[$scope.$index].isVoyageMan=false;
                            else
                                $scope.generalinvoice.gIDtl[$scope.$index].isVoyageMan=true;
                        }
                    }else if(row.attributeName == "Vessel"){
                        $scope.generalinvoice.gIDtl[$scope.$index].isVessel=true;
                        
                        /*if($scope.generalinvoice.VesselName!='')
                            $scope.generalinvoice.gIDtl[$scope.$index].vesselCode =$scope.generalinvoice.VesselName;*/
                        
                        if(row.isMandatory == 'Y'){
                            if($scope.isOwner)
                                $scope.generalinvoice.gIDtl[$scope.$index].isVesselMan=false;
                            else
                                $scope.generalinvoice.gIDtl[$scope.$index].isVesselMan=true;
                        }
                    }else if(row.attributeName == "Service"){
                        $scope.generalinvoice.gIDtl[$scope.$index].isService=true;
                        if(row.isMandatory == 'Y'){
                            if($scope.isOwner)
                                $scope.generalinvoice.gIDtl[$scope.$index].isServiceMan=false;
                            else
                                $scope.generalinvoice.gIDtl[$scope.$index].isServiceMan=true;
                        }
                    }else if(row.attributeName == "Employee"){
                        $scope.generalinvoice.gIDtl[$scope.$index].isEmployee=true;
                       /* if(row.isMandatory == 'Y'){
                            $scope.generalinvoice.gIDtl[$scope.$index].isEmployeeMan=true;
                        }*/
                    }else if(row.attributeName == "Port"){
                        $scope.generalinvoice.gIDtl[$scope.$index].isPort=true;
                        /*if(row.isMandatory == 'Y'){
                            $scope.generalinvoice.gIDtl[$scope.$index].isPortMan=true;
                        }*/
                    }else if(row.attributeName == "Department"){
                        $scope.generalinvoice.gIDtl[$scope.$index].isDepartment=true;
                        /*if(row.isMandatory == 'Y'){
                            $scope.generalinvoice.gIDtl[$scope.$index].isDepartmentMan=true;
                        }*/
                    }else if(row.attributeName == "Agent"){
                        $scope.generalinvoice.gIDtl[$scope.$index].isAgent=true;
                      /*  if(row.isMandatory == 'Y'){
                            $scope.generalinvoice.gIDtl[$scope.$index].isAgentMan=true;
                        }*/
                    }else if(row.attributeName == "Location"){
                        $scope.generalinvoice.gIDtl[$scope.$index].isLocation=true;
                       /* if(row.isMandatory == 'Y'){
                            $scope.generalinvoice.gIDtl[$scope.$index].isLocationMan=true;
                        }*/
                    }else if(row.attributeName == "Customer"){
                        $scope.generalinvoice.gIDtl[$scope.$index].isCustomer=true;
                       /* if(row.isMandatory == 'Y'){
                            $scope.generalinvoice.gIDtl[$scope.$index].isCustomerMan=true;
                        }*/
                    }else if(row.attributeName == "Supplier"){
                        $scope.generalinvoice.gIDtl[$scope.$index].isSupplier=true;
                       /* if(row.isMandatory == 'Y'){
                            $scope.generalinvoice.gIDtl[$scope.$index].isSupplierMan=true;
                        }*/
                    }else if(row.attributeName == "Designation"){
                        $scope.generalinvoice.gIDtl[$scope.$index].isDesignation=true;
                     /*   if(row.isMandatory == 'Y'){
                            $scope.generalinvoice.gIDtl[$scope.$index].isDesignationMan=true;
                        }*/
                    }else if(row.attributeName == "Cost Center"){
                        $scope.generalinvoice.gIDtl[$scope.$index].isCostCenter=true;
                      /*  if(row.isMandatory == 'Y'){
                            $scope.generalinvoice.gIDtl[$scope.$index].isCostCenterMan=true;
                        }*/
                    }else if(row.attributeName == "Company"){
                        $scope.generalinvoice.gIDtl[$scope.$index].isCompany=true;
                       /* if(row.isMandatory == 'Y'){
                            $scope.generalinvoice.gIDtl[$scope.$index].isCompanyMan=true;
                        }*/
                    }else if(row.attributeName == "Quantity (MT) GO"){
                        $scope.generalinvoice.gIDtl[$scope.$index].isQuantityGO=true;
                        /*if(row.isMandatory == 'Y'){
                            $scope.generalinvoice.gIDtl[$scope.$index].isQuantityGOMan=true;
                        }*/
                    }else if(row.attributeName == "Quantity (MT) FO"){
                        $scope.generalinvoice.gIDtl[$scope.$index].isQuantityFO=true;
                       /* if(row.isMandatory == 'Y'){
                            $scope.generalinvoice.gIDtl[$scope.$index].isQuantityFOMan=true;
                        }*/
                    }else if(row.attributeName == "Port with Sequence"){
                        $scope.generalinvoice.gIDtl[$scope.$index].isPortSequence=true;
                        /*if(row.isMandatory == 'Y'){
                            $scope.generalinvoice.gIDtl[$scope.$index].isPortSequenceMan=true;
                        }*/
                    }
                    });
                }).error(function(datas) {
            });
        }else{
            $scope.generalinvoice.gIDtl[$scope.$index].subAccountCodeList=[];
        
        }
    });
});
app.controller('GItableViewCtrl', function($scope,$http, $filter,logger){
    
    $scope.$watch('generalinvoice.gIDtl[trIndex].accountHead', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
           
            
            if(newValue == '10080001'){
                $http.get('app/commonUtility/getSubAccountCodeListTradeDebtors').success(function(datas) {
                    $scope.generalinvoice.gIDtl[$scope.$index].subAccountCodeList = datas;
                    $scope.generalinvoice.gIDtl[$scope.$index].isSubAccountCode =true;
                    }).error(function(datas) {
                });
            }else if(newValue == '20010001' || newValue == '10040004'){
                $http.get('app/commonUtility/getSubAccountCodeListTradeCreditors').success(function(datas) {
                    $scope.generalinvoice.gIDtl[$scope.$index].subAccountCodeList = datas;
                    $scope.generalinvoice.gIDtl[$scope.$index].isSubAccountCode =true;
                    }).error(function(datas) {
                });   
            }else if(newValue == '20010004'){
                $http.get('app/commonUtility/getJvPartnerAccount').success(function(datas) {
                    $scope.generalinvoice.gIDtl[$scope.$index].subAccountCodeList = datas;
                    $scope.generalinvoice.gIDtl[$scope.$index].isSubAccountCode =true;
                    }).error(function(datas) {
                });   
            }else if(newValue == '10070001'){
                $http.get('app/commonUtility/getStaffListForAdvances').success(function(datas) {
                    $scope.generalinvoice.gIDtl[$scope.$index].subAccountCodeList = datas;
                    $scope.generalinvoice.gIDtl[$scope.$index].isSubAccountCode =true;
                    }).error(function(datas) {
                });   
            }else{
                $scope.generalinvoice.gIDtl[$scope.$index].subAccountCodeList=[];
                $scope.generalinvoice.gIDtl[$scope.$index].isSubAccountCode =false;
            }
            
                debugger;
                $http.get('app/commonUtility/getAttributesList?accountCode='+newValue).success(function(datas) {
                $scope.generalinvoice.gIDtl[$scope.$index].attributeList=datas;
                if(newValue==oldValue){
                    $scope.isOnChange =false;
                }else{
                    $scope.isOnChange =true;
                }
                if(!$scope.viewDisable || $scope.isOnChange){
                   // $scope.generalinvoice.gIDtl[$scope.$index].voyageCode='';
                   // $scope.generalinvoice.gIDtl[$scope.$index].vesselCode='';
                   // $scope.generalinvoice.gIDtl[$scope.$index].sectorCode='';
                    $scope.generalinvoice.gIDtl[$scope.$index].employeeCode='';
                    $scope.generalinvoice.gIDtl[$scope.$index].portCode='';
                    $scope.generalinvoice.gIDtl[$scope.$index].portSequence='';
                    $scope.generalinvoice.gIDtl[$scope.$index].departmentCode='';
                    $scope.generalinvoice.gIDtl[$scope.$index].agentCode='';
                    $scope.generalinvoice.gIDtl[$scope.$index].countryCode='';
                    $scope.generalinvoice.gIDtl[$scope.$index].customerCode='';
                    $scope.generalinvoice.gIDtl[$scope.$index].supplierCode='';
                    $scope.generalinvoice.gIDtl[$scope.$index].designationCode='';
                    $scope.generalinvoice.gIDtl[$scope.$index].costCenter='';
                    $scope.generalinvoice.gIDtl[$scope.$index].companyCode='';
                    $scope.generalinvoice.gIDtl[$scope.$index].quantityGO='';
                    $scope.generalinvoice.gIDtl[$scope.$index].quantityFO='';
                }
                
                $scope.generalinvoice.gIDtl[$scope.$index].isVoyage=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isVessel=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isService=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isEmployee=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isPort=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isDepartment=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isAgent=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isLocation=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isCustomer=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isSupplier=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isDesignation=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isCostCenter=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isCompany=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isQuantityGO=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isQuantityFO=false;
                $scope.generalinvoice.gIDtl[$scope.$index].isPortSequence=false;
             
                angular.forEach($scope.generalinvoice.gIDtl[$scope.$index].attributeList, function(row, rowindex) {
                    if(row.attributeName == "Voyage"){
                        $scope.generalinvoice.gIDtl[$scope.$index].isVoyage=true;
                    }else if(row.attributeName == "Vessel"){
                        $scope.generalinvoice.gIDtl[$scope.$index].isVessel=true;
                    }else if(row.attributeName == "Service"){
                        $scope.generalinvoice.gIDtl[$scope.$index].isService=true;
                    }else if(row.attributeName == "Employee"){
                        $scope.generalinvoice.gIDtl[$scope.$index].isEmployee=true;
                    }else if(row.attributeName == "Port"){
                        $scope.generalinvoice.gIDtl[$scope.$index].isPort=true;
                    }else if(row.attributeName == "Department"){
                        $scope.generalinvoice.gIDtl[$scope.$index].isDepartment=true;
                    }else if(row.attributeName == "Agent"){
                        $scope.generalinvoice.gIDtl[$scope.$index].isAgent=true;
                    }else if(row.attributeName == "Location"){
                        $scope.generalinvoice.gIDtl[$scope.$index].isLocation=true;
                    }else if(row.attributeName == "Customer"){
                        $scope.generalinvoice.gIDtl[$scope.$index].isCustomer=true;
                    }else if(row.attributeName == "Supplier"){
                        $scope.generalinvoice.gIDtl[$scope.$index].isSupplier=true;
                    }else if(row.attributeName == "Designation"){
                        $scope.generalinvoice.gIDtl[$scope.$index].isDesignation=true;
                    }else if(row.attributeName == "Cost Center"){
                        $scope.generalinvoice.gIDtl[$scope.$index].isCostCenter=true;
                    }else if(row.attributeName == "Company"){
                        $scope.generalinvoice.gIDtl[$scope.$index].isCompany=true;
                    }else if(row.attributeName == "Quantity (MT) GO"){
                        $scope.generalinvoice.gIDtl[$scope.$index].isQuantityGO=true;
                    }else if(row.attributeName == "Quantity (MT) FO"){
                        $scope.generalinvoice.gIDtl[$scope.$index].isQuantityFO=true;
                    }else if(row.attributeName == "Port with Sequence"){
                        $scope.generalinvoice.gIDtl[$scope.$index].isPortSequence=true;
                    }
                    });
                }).error(function(datas) {
            });
        }else{
            $scope.generalinvoice.gIDtl[$scope.$index].subAccountCodeList=[];
        
        }
    });
    
    
});
