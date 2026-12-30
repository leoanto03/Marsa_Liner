
'use strict';
app.controller('disbursementInvoiceCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state, $window) {

  //  $scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.initial = {};
    $scope.isAdd = true;
    $scope.hideDownloadIcon = false;
    $scope.dtmax = new Date();
    $scope.allocno='';
    
    
   $scope.getDisbursementInvoiceList = function() {

        $http.get('app/disbursementinvoice/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode=' + $('#form_code_id').val()).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lDisbursementInvoiceList)) {
                //forloop
                for(var i =0;i<data.lDisbursementInvoiceList.length;i++){
                    var dateSplitted = data.lDisbursementInvoiceList[i].puchaseInvoiceDate.split("/").reverse().join("/");
                    var  ms = Date.parse(dateSplitted);
                    console.log(dateSplitted +" : " +ms)
                    data.lDisbursementInvoiceList[i].puchaseInvoiceDate1=ms;  
                    
                }
                $scope.rowCollection = $scope.rowCollection.concat(data.lDisbursementInvoiceList);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.getDisbursementInvoiceList();
    
    
    $scope.getSerachInvoiceList = function() {
        var code=$scope.allocno;
        $http.get('app/disbursementinvoice/searchlist?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode=' + $('#form_code_id').val()+'&allocno='+code).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lDisbursementInvoiceList)) {
                //forloop
             /*   for(var i =0;i<data.lDisbursementInvoiceList.length;i++){
                    var dateSplitted = data.lDisbursementInvoiceList[i].puchaseInvoiceDate.split("/").reverse().join("/");
                    var  ms = Date.parse(dateSplitted);
                    console.log(dateSplitted +" : " +ms)
                    data.lDisbursementInvoiceList[i].puchaseInvoiceDate1=ms;  
                    
                }*/
                $scope.rowCollection = data.lDisbursementInvoiceList
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };
    
    
    

    $('#allocno').selectivity({
        ajax : {
            url : 'app/disbursementinvoice/getdisbursementinvoice',
            dataType : 'json',
            minimumInputLength : 3,
            maximumInputLength : 10,
            quietMillis : 250,

            params : function(term, offset) {
                if (!isNaN(Number(term)) || term.length <= 20) {
                    return {
                        allocno : term,
                        page : 1 + Math.floor(offset / 30)
                    };
                } else {

                }

            },
            processItem : function(item) {
                return {
                    id : item.id,
                    text : item.text                  
                };
            },
           
            results : function(data, offset) {
                return {
                    results : data.lBean,
                    more :  (offset + data.lBean.length > data.total_count)
                   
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

    $('#allocno').on('selectivity-selected', function(obj) {
        $scope.allocno = obj.id;
    });
    $('#allocno').find(':text').blur(function() {
        var value = $(this).val();
        if (!angular.isDefined(value)) {
            $scope.allocno = '';
        }
    });
    $scope.getVPListAll = function() {

        $http.get('app/disbursementinvoice/getVPListAll?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode=' + $('#form_code_id').val()).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lDisbursementInvoiceList)) {
                //forloop
                for(var i =0;i<data.lDisbursementInvoiceList.length;i++){
                    var dateSplitted = data.lDisbursementInvoiceList[i].puchaseInvoiceDate.split("/").reverse().join("/");
                    var  ms = Date.parse(dateSplitted);
                    console.log(dateSplitted +" : " +ms)
                    data.lDisbursementInvoiceList[i].puchaseInvoiceDate1=ms;  
                    
                }
                $scope.rowCollection =data.lDisbursementInvoiceList;
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

    // ** ********Add,Edit and Delete******** *//*
    $scope.add = function() {
        $scope.isAdd = true;
        $location.path("/controlscreen/voyageProvisonalAllocationAdd");

    };

    $scope.view = function(disbursementNo, index) {
        $scope.isAdd = false;
        $location.path("/controlscreen/voyageProvisonalAllocationView/" + disbursementNo);
    };

    $scope.editRow = function(disbursementNo, index) {
        $scope.isAdd = false;
        $location.path("/controlscreen/voyageProvisonalAllocationEdit/" + disbursementNo);
    };
    /*
     * $scope.editPIARow = function(disbursementNo,index) { $scope.isAdd =
     * false;
     * $location.path("/controlscreen/voyageProvisonalAllocationPIAEdit/"+disbursementNo); };
     */

    
    
    $scope.deleteRow = function(disbursementNo, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/disbursementinvoice/delete';
            $http({
                method : 'post',
                url : myURL,
                data : disbursementNo,
            }).success(function(result) {
                if (result !=null && result != undefined && result !='') {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess(result.message);
                    $state.reload();
                } 
            }).error(function(result) {
                logger.logSuccess("Error in Delete!");
            });
        });

    };
    /**
     * print journal voucher
     */
    $scope.printJournalVoucherDiv = function(journalNo) {
        var url = 'app/journalVoucher/print?journalNo=' + journalNo;
        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();
    }
    

    // Un allocation Voyage List
    
    $scope.unAllocatedVoyageList = function(){
//        $scope.isAdd = true;
        $location.path("/controlscreen/voyageProvisonalUnAllocation");

    } 
    
});

'use strict';
app.controller('disbursementInvoiceAddCtrl', function($scope, $rootScope, sharedProperties, logger, $http, $filter, $location, $stateParams, validationService, toaster, $window, $timeout, ngDialog, $controller, FileSizeService, LocalCurrencyExRate) {
    $scope.purchaseInvoiceData = {
        puchaseInvoiceNo : '',
        puchaseInvoiceDate : '',
        partyInvoiceNo : '',
        currency : '',
        description : '',
        remarks : '',
        supplier : '',
        partyInvoiceDate : '',
        exchangeRate : '',
		localCurrencyExchangeRate : '',
        bcAmount : '',
		localAmount : '',
        purchaseOrderNo : '',
        dueDate : '',
        isDueDate : false,
        company : '',
        tcAmount : '',
        balanceAmount : 0,
        shortProvision : false,
        excessProvision : false,
        purchaseInvoiceDetail : [
           // { portChargeList:[] }
        ],
        isPartial : '',
        files:[],
        addblock : false //,
        // tradeFlag : true
    };
    
    $scope.provisionalAllocation = {
            invoiceNo : '',
            voyageCode : '',
            portSeq : ''
            
        }
    
$scope.allocatedchargesList = [];
    
    $scope.allocateCheck=function(row){
        $rootScope.estTotal = row.estAmount;
        $rootScope.estTotal=parseFloat($rootScope.estTotal).toFixed(2);
        $scope.port = angular.copy(row.portCode);
        ngDialog.close();
        ngDialog.open({
            template : 'allocatedchargesInfo',
            scope : $scope
        });
        
        $http.post('app/disbursementinvoice/getAllocateCharges', row).success(function(response) {
            $scope.allocatedchargesList = response;
            
        });
                
    }
    
       $scope.closeDialog = function() {
        ngDialog.close();
    };
    
   $scope.disbursementAlloc = {
            
            portChargeList:[] ,
            agencyChargeList:[],
            otherChargeList:[],
            thcChargeList:[],
            agencyMonFeeList:[]
            
    }
    $scope.isMultiDueDate = false;
    $scope.accountListData = [];
    $scope.subAccountListData = [];
    $scope.companyList = [];
    $scope.supplierList = [];
    $scope.purchaseOrderList = [];
    $scope.currencyList = [];
    $scope.supplierCur = [];
    $scope.purchaseCur = [];
    $scope.isEdit = false;
    $scope.isOnChange = false;
    $scope.voyageListNew = [];
	$scope.wprDisabledAccountHeads = [];

    // code added for attribute listing
    $scope.voyageList = [];
    $scope.vesselList = [];
    $scope.portList = [];

    $('#pi_date').datetimepicker({
        minDate : "01/01/2016",
        format : 'DD/MM/YYYY',
        pickTime : false
    });
    $('#party_date').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    });
    $('#du_date').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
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
    $scope.purchaseInvoiceData.puchaseInvoiceDate = today;
    $scope.purchaseInvoiceData.partyInvoiceDate = today;
    $scope.purchaseInvoiceData.dueDate = today;

    $scope.getCurrentDate = function() {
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
        $scope.purchaseInvoiceData.puchaseInvoiceDate = today;
        $scope.purchaseInvoiceData.partyInvoiceDate = today;
        $scope.purchaseInvoiceData.dueDate = today;
        debugger;

//        $scope.checkDatesCL = function(puchaseInvoiceDate) {
//            // $scope.validateDate(puchaseInvoiceDate);
//            var res = $scope.purchaseInvoiceData.puchaseInvoiceDate.split("/");
//            $http.get('app/cashbankreceipt/getloggedcompany?closingDate=' + $scope.purchaseInvoiceData.puchaseInvoiceDate).success(function(datas) {
//                if (datas) {
//                    logger.logError("Account closed for year " + res[2]);
//                    $scope.purchaseInvoiceData.puchaseInvoiceDate = today;
//                }else{
//                    var resd = $scope.purchaseInvoiceData.puchaseInvoiceDate;
//                    var res = $scope.purchaseInvoiceData.puchaseInvoiceDate.split("/");
//                    var year = (new Date).getFullYear();
//                    if(res[2]>year){
//                        logger.logError("System will not allow to post future year of entry"+'\n'+resd+". Please select current year's date.");
//                        $scope.purchaseInvoiceData.puchaseInvoiceDate = today;
//                    }
//                }
//            })
//        }
    }
    $scope.getCurrentDate();
    
	 var currentDate = new Date().toLocaleDateString('en-GB');
   	 LocalCurrencyExRate.getLoggedCompany(currentDate).success(function(datas) {
	    $scope.purchaseInvoiceData.localCurrencyExchangeRate = datas
	 });
    
    $scope.$watch('purchaseInvoiceData.puchaseInvoiceDate', function(value, oldValue) {
		logger.clearNew();
        if (value != '' && value != undefined) {
			
			LocalCurrencyExRate.getLoggedCompany(value).success(function(datas) {
			    $scope.purchaseInvoiceData.localCurrencyExchangeRate = datas
			});
			
            var res = value.split("/");
            if ($scope.purchaseInvoiceData.company != null && $scope.purchaseInvoiceData.company != '' && $scope.purchaseInvoiceData.company != undefined) {
                $http.get('app/cashbankreceipt/getloggedcompany1?closingDate=' + $scope.purchaseInvoiceData.puchaseInvoiceDate + "&company=" + $scope.purchaseInvoiceData.company).success(function(datas) {
                    if (datas) {
                        var res = $scope.purchaseInvoiceData.puchaseInvoiceDate.split("/");
                        logger.logErrorNew("Account closed for year" + '\n' + res[2]);
                        $scope.purchaseInvoiceData.puchaseInvoiceDate = today;
                    } else {
                        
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
                        
                          var date1 = stringToDate($scope.purchaseInvoiceData.puchaseInvoiceDate, "dd/MM/yyyy", "/");
                          var date2 = stringToDate(fiveDaysAgoFormatted, "dd/MM/yyyy", "/");
                          
                          
                        
                   if(date1<date2 || date1>date2){
                       logger.logErrorNew("System will not allow backdated entry.");
                       $scope.purchaseInvoiceData.puchaseInvoiceDate='';
                   }
                        
                        
                        var resd = $scope.purchaseInvoiceData.puchaseInvoiceDate;
                        var res = $scope.purchaseInvoiceData.puchaseInvoiceDate.split("/");
                        var year = (new Date).getFullYear();
                        if (res[2] > year) {
                            logger.logErrorNew("System will not allow to post future year of entry" + '\n' + resd + ". Please select current year's date.");
                            $scope.purchaseInvoiceData.puchaseInvoiceDate = today;
                        }
                    }
                })
            } else {
                $http.get('app/cashbankreceipt/getloggedcompany?closingDate=' + value).success(function(datas) {
                    if (datas) {
                        logger.logErrorNew("Account closed for year" + '\n' + res[2]);
                        $scope.purchaseInvoiceData.puchaseInvoiceDate = today;
                    }
                })
            }
        }
    });

    /**
     * load Detail Table
     */

    $scope.checkPartyInv = function(partyInvNo) {
		logger.clearNew();
        $http.post('app/disbursementinvoice/checkPartyInv', partyInvNo).success(function(datas) {
            if (datas.success) {
                logger.logErrorNew("Invoice already generated against this party invoice no:" + datas.purchaseInvoiceNo);
            }
        }).error(function(datas) {
        });
    }
    $scope.loadTable = function() {
        var table = {};
        table = {
            siNo : 1,
            subGrpCode : '',
            accountHeadCode : '',
            subAccountCode : '',
            currency : '',
            exchangeRate : '',
            bcAmount : '',
            tcAmount : '',
			localAmt : '',
            voyageCode : '',
            vesselCode : '',
            portCode : '',
            sysBcAmount : 0,
            portChargeStatus:false,
            estAmount : 0,
            status : 'A',
            allocType : false,
            subAcctList : [],
            subAcctDisable : true,
            draft : ''
        };

        $scope.purchaseInvoiceData.purchaseInvoiceDetail.push(table);

    }

    $scope.loadTable();

    $scope.addRow = function(purchaseInvoiceDetail) {
        var len = purchaseInvoiceDetail.length;
        var table = {
            siNo : 1,
            subGrpCode : '',
            accountHeadCode : '',
            subAccountCode : '',
            currency : '',
            exchangeRate : '',
            bcAmount : '',
            tcAmount : '',
			localAmt : '',
            voyageCode : '',
            vesselCode : '',
            portCode : '',
            sysBcAmount : 0,
            portChargeStatus:false,
            estAmount : 0,
            status : 'A',
            allocType : false,
            subAcctList : [],
            subAcctDisable : true,
            draft : ''
        };
        table.siNo = len + 1;
        purchaseInvoiceDetail.push(table);

    };

    $scope.removeRow = function(purchaseInvoiceDetail) {
        $scope.tablerow = [];
        angular.forEach(purchaseInvoiceDetail, function(row, index) {
            var check = row.select;
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            }
        });
        $scope.purchaseInvoiceData.purchaseInvoiceDetail = $scope.tablerow;

    };

    $scope.cancel = function() {
        $location.path("/controlscreen/voyageProvisonalAllocation");
    };

    $scope.$watch('purchaseInvoiceData.supplier', function(newValue, oldValue) {
        if (!$scope.edit) {
            if (newValue != '' && newValue != undefined) {
                $http.post('app/purchaseinvoice/getSupplierCur', newValue).success(function(datas) {
                    $scope.supplierCur = datas;
                    $scope.purchaseInvoiceData.currency = $scope.supplierCur[0].currency;
                   /* $http.get('app/commonUtility/getDefaultExchangeRate?currencyCode=' + $scope.purchaseInvoiceData.currency).success(function(data) {
                        $scope.purchaseInvoiceData.exchangeRate = data;
                    }).error(function(data) {
                    });*/
                    
					$http.get('app/commonUtility/getDatebasedExchangeRate?currencyCode=' + $scope.purchaseInvoiceData.currency + '&invoicedate=' + $scope.purchaseInvoiceData.puchaseInvoiceDate).success(function(data) {
						$scope.purchaseInvoiceData.exchangeRate = data;
					}).error(function(data) {
					});
                }).error(function(datas) {
                    logger.logError("Error Please Try Again");
                });
            } else {
                $scope.supplierCur = [];
                $scope.purchaseInvoiceData.currency = '';
                $scope.purchaseInvoiceData.exchangeRate = '';
            }
        }
    });

    $scope.$watch('purchaseInvoiceData.company', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/generalinvoice/getCompanyCurrency?CompanyCode=' + newValue).success(function(datas) {
                $scope.companyCurrency = datas.CurrencyCode;
            }).error(function(datas) {
            });
        }
    });

    /**
     * Drop Down Functionality
     */

    $scope.getDropdownvalue = function() {
        $scope.approveList = [];
        var data = {};
        data["id"] = 'P';
        data["text"] = 'Partial Allocate';
        $scope.approveList.push(data);
        var data = {};
        data["id"] = 'A';
        data["text"] = 'Allocate';
        $scope.approveList.push(data);

        $http.get('app/usermaster/getCompanyList?formCode=' + $('#form_code_id').val()).success(function(datas) {
            $scope.companyList = datas;
            console.log("Kathir Check Data" + $('#form_code_id').val())
            console.log(datas);
            var foundItemDest = $filter('filter')($scope.companyList, {
                baseCompany : 1
            })[0];
            $scope.purchaseInvoiceData.company = foundItemDest.id;
        }).error(function(datas) {
        });

        $http.get('app/purchaseinvoice/getSupplierList').success(function(datas) {
            $scope.supplierList = datas;
        }).error(function(datas) {
        });

        $http.get('app/purchaseinvoice/getPurchaseNo').success(function(datas) {
            $scope.purchaseOrderList = datas;
        }).error(function(datas) {
        });

        $http.get('app/purchaseinvoice/getAccountList').success(function(datas) {
            $scope.accountList = datas;
            $scope.accountListData.push($scope.accountList);

        }).error(function(datas) {
        });

        $http.get('app/purchaseinvoice/getCurrencyList').success(function(datas) {
            $scope.currencyList = datas;
        }).error(function(datas) {
        });
        
        $http.get('app/disbursementinvoice/getSmileCcgSeviceVoyagesList').success(function(datas) {
            $scope.voyageListNew = datas;
        }).error(function(datas) {
        });

        // code added for attribute dropdown list

      /*  $http.get('app/commonUtility/getVoyageListStack').success(function(datas) {
            $scope.voyageList = datas;
        }).error(function(datas) {
        });*/
		
		$http.get('app/disbursementinvoice/getWPRDisabledAccountHeads').success(function(datas) {
            $scope.wprDisabledAccountHeads = datas;
        }).error(function(datas) { });

    };

    $scope.getDropdownvalue();

    /**
     * Calculation BC, TC and Total Amount on header
     */

    // BC to TC Amt on header
    $scope.amountCalculation = function(bcamount) {
        // $scope.purchaseInvoiceData.exchangeRate =
        // ($scope.purchaseInvoiceData.tcAmount/((isNaN(parseFloat(localAmount,
        // 10))?0:localAmount))).toFixed(3);

        if (bcamount != undefined) {
            // $scope.purchaseInvoiceData.bcAmount =
            // Math.floor(((isNaN(parseFloat(USDAmount, 10))?0:USDAmount) /
            // parseFloat($scope.purchaseInvoiceData.exchangeRate))*100)/100;
            if ($scope.purchaseInvoiceData.tcAmount != 0 && $scope.purchaseInvoiceData.tcAmount != "" && $scope.purchaseInvoiceData.tcAmount != undefined) {
                $scope.purchaseInvoiceData.exchangeRate = ($scope.purchaseInvoiceData.tcAmount / parseFloat(bcamount)).toFixed(3);
            } else if ($scope.purchaseInvoiceData.exchangeRate != 0 && $scope.purchaseInvoiceData.exchangeRate != "" && $scope.purchaseInvoiceData.exchangeRate != undefined) {
                var bcAmt = (parseFloat(bcamount) * $scope.purchaseInvoiceData.exchangeRate);
                $scope.purchaseInvoiceData.tcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            } else {
                $scope.purchaseInvoiceData.exchangeRate = 1.0;
                var bcAmt = (parseFloat(bcamount) * $scope.purchaseInvoiceData.exchangeRate);
                $scope.purchaseInvoiceData.tcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            }
        } else {
            $scope.purchaseInvoiceData.tcAmount = 0;
        }

        /*
         * if(bcamount>0){ if($scope.purchaseInvoiceData.exchangeRate!=0 &&
         * $scope.purchaseInvoiceData.exchangeRate!=""){
         * $scope.purchaseInvoiceData.exchangeRate
         * =($scope.purchaseInvoiceData.tcAmount/parseFloat(bcamount)).toFixed(3);
         * }if($scope.purchaseInvoiceData.tcAmount==0){
         * $scope.purchaseInvoiceData.exchangeRate=1;
         * $scope.purchaseInvoiceData.tcAmount = (parseFloat(bcamount) *
         * $scope.purchaseInvoiceData.exchangeRate); } else{
         * $scope.purchaseInvoiceData.exchangeRate=1.0;
         * $scope.purchaseInvoiceData.exchangeRate =
         * ($scope.purchaseInvoiceData.tcAmount/parseFloat(bcamount)).toFixed(3); }
         * }else{ //do nothing here... }
         */
    }

    // TC to BC Amt on header
    $scope.amountLocalCalculation = function(tcAmount) {
        debugger;
        if (tcAmount != undefined) {
            // $scope.purchaseInvoiceData.bcAmount =
            // Math.floor(((isNaN(parseFloat(USDAmount, 10))?0:USDAmount) /
            // parseFloat($scope.purchaseInvoiceData.exchangeRate))*100)/100;
            if ($scope.purchaseInvoiceData.exchangeRate != 0 && $scope.purchaseInvoiceData.exchangeRate != "") {
                var bcAmt = (parseFloat(tcAmount) / $scope.purchaseInvoiceData.exchangeRate);
                $scope.purchaseInvoiceData.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            } else {
                $scope.purchaseInvoiceData.exchangeRate = 1.0;
                var bcAmt = (parseFloat(tcAmount) / $scope.purchaseInvoiceData.exchangeRate);
                $scope.purchaseInvoiceData.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            }
        } else {
            $scope.purchaseInvoiceData.bcAmount = 0;
        }

    }

    $scope.checkIsNaN = function(value) {
        if (isNaN(value))
            value = 0

        return value;
    }

    /**
     * amount calculation on detail table
     */

    // BC to TC, exgRate on detail
    $scope.amountCalculationBCTable = function(bcAmount, index, row) {
        // row.exchangeRate =
        // Math.floor((parseFloat(row.tcAmount)/parseFloat(bcamount,
        // 10))*100)/100;
        // $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);

        if (bcAmount != undefined) {
            // $scope.purchaseInvoiceData.bcAmount =
            // Math.floor(((isNaN(parseFloat(USDAmount, 10))?0:USDAmount) /
            // parseFloat($scope.purchaseInvoiceData.exchangeRate))*100)/100;
            if (row.tcAmount != 0 && row.tcAmount != "" && row.tcAmount != undefined) {
                row.exchangeRate = (row.tcAmount / parseFloat(bcAmount)).toFixed(4);

                $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
            } else if (row.exchangeRate != 0 && row.exchangeRate != "" && row.exchangeRate != undefined) {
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

        /*
         * if(bcAmount>0){ if(row.exchangeRate!=0 && row.exchangeRate!=""){
         * row.exchangeRate =(row.tcAmount/parseFloat(bcAmount)).toFixed(3);
         * 
         * $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
         * }if(row.tcAmount==0){ row.exchangeRate=1; row.tcAmount =
         * (parseFloat(bcAmount) * row.exchangeRate);
         * $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail); }
         * else{ row.exchangeRate = 1.0; row.exchangeRate =
         * (row.tcAmount/parseFloat(bcAmount)).toFixed(3);
         * $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail); }
         * }else{ //do nothing here... }
         */
    }

    // tc to bc amt on detail
    $scope.amountCalculationTCTable = function(tcAmount, index, row) {
        // row.bcAmount = Math.floor((parseFloat(tcamount, 10) /
        // parseFloat(row.exchangeRate))*100)/100
        // $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);

        if (row.exchangeRate != 0 && row.exchangeRate != "") {
            var bcAmt = (parseFloat(tcAmount) / row.exchangeRate);
            row.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
            if (row.estAmount >= row.bcAmount) {
                row.balanceAmount = (row.estAmount - row.bcAmount).toFixed(2);
            } else {
                row.balanceAmount = 0;
                /*
                 * logger.logError(row.bcAmount +": Approved amount shold be
                 * less than or equal to Estimates amount!"); row.balanceAmount
                 * =0; row.bcAmount=0; row.tcAmount=0;
                 */
            }
        } else {
            row.exchangeRate = 1.0;
            var bcAmt = (parseFloat(tcAmount) / row.exchangeRate);
            row.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
        }
    }

    $scope.amountCalculationexchange = function(exchagerate, index, row) {
		logger.clearNew();
        if (exchagerate > 0) {
            if (parseFloat(exchagerate) < row.fromCurrency || parseFloat(exchagerate) > row.toCurrency) {
                logger.logErrorNew("Row " + row.siNo + " : Please Enter Exchange Rate Between " + row.fromCurrency + " and " + row.toCurrency);
                row.exchangeRate = 0;
            } else {
                if (isNaN(parseFloat(row.tcAmount, 10))) {
                    if (isNaN(parseFloat(row.bcAmount, 10))) {
                        var bcAmt = ((isNaN(parseFloat(row.tcAmount, 10)) ? 0 : row.tcAmount) / parseFloat(exchagerate));
                        var tcAmt = ((isNaN(parseFloat(row.bcAmount, 10)) ? 0 : row.bcAmount) * parseFloat(exchagerate));

                        row.bcAmount = parseFloat(bcAmt).toFixed(2);
                        row.tcAmount = parseFloat(tcAmt).toFixed(2);
                    } else {
                        var tcAmt = ((isNaN(parseFloat(row.bcAmount, 10)) ? 0 : row.bcAmount) * parseFloat(exchagerate));
                        row.tcAmount = parseFloat(tcAmt).toFixed(2);
                    }
                } else {
                    var bcAmt = ((isNaN(parseFloat(row.tcAmount, 10)) ? 0 : row.tcAmount) / parseFloat(exchagerate));
                    row.bcAmount = parseFloat(bcAmt).toFixed(2);
                }

                $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
            }

        } else {
            row.bcAmount = 0;
            $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
        }
    }

    $scope.calculateTotalAmount = function(purchanceInvoiceDetail) {
        var totalBCAmount = 0.0, totalTCAmount = 0.0, totalLocalAmount = 0.0;
        angular.forEach(purchanceInvoiceDetail, function(row, index) {
            
            if(row.bcAmount != "" && row.bcAmount != '' && row.bcAmount != undefined && row.bcAmount != null){
                totalBCAmount = totalBCAmount + parseFloat(row.bcAmount);
				totalLocalAmount = totalLocalAmount + parseFloat(row.localAmt);
            }
            
            if(row.tcAmount != "" && row.tcAmount != '' && row.tcAmount != undefined && row.tcAmount != null){
                totalTCAmount = totalTCAmount + parseFloat(row.tcAmount);
            }
            
        });
        $scope.totalTCAmount = totalTCAmount.toFixed(2);
        $scope.totalBCAmount = totalBCAmount.toFixed(2);
		$scope.totalLocalAmount = totalLocalAmount.toFixed(2);
    };

    $scope.$watch('purchaseInvoiceData.currency', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            // get exchange rate for currency
            $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode=' + newValue).success(function(data) {
                if (data.success) {
                    $scope.purchaseInvoiceData.exchangeRate = data.exchangeRate;
                    $scope.purchaseInvoiceData.fromCurrency = data.fromCurrency;
                    $scope.purchaseInvoiceData.toCurrency = data.toCurrency;

                    $scope.exchageratehdr(data.exchangeRate);
                } else {
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate = '';
                }
            }).error(function(data) {
            });

			$http.get('app/commonUtility/getDatebasedExchangeRate?currencyCode=' + $scope.purchaseInvoiceData.currency + '&invoicedate=' + $scope.purchaseInvoiceData.puchaseInvoiceDate).success(function(data) {
				$scope.purchaseInvoiceData.exchangeRate = data;
			}).error(function(data) {
			});
        }
    });
	
	$scope.$watch('purchaseInvoiceData.bcAmount', function(newValue, oldValue) {
       if (newValue != '' && newValue != undefined) {
    	   
           $scope.purchaseInvoiceData.localAmount = parseFloat(newValue * $scope.purchaseInvoiceData.localCurrencyExchangeRate).toFixed(2);

       }
   
   });
   
   $scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].bcAmount', function(newValue, oldValue) {
       debugger;
       console.log($scope.purchaseInvoiceData.purchaseInvoiceDetail)
   	   $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].localAmt=parseFloat(newValue * $scope.purchaseInvoiceData.localCurrencyExchangeRate).toFixed(2);

   });

    $scope.exchageratehdr = function(excahgerate) {
		logger.clearNew();
        debugger;
        if (excahgerate > 0) {
            if (parseFloat(excahgerate) < $scope.purchaseInvoiceData.fromCurrency || parseFloat(excahgerate) > $scope.purchaseInvoiceData.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.purchaseInvoiceData.fromCurrency + " and " + $scope.purchaseInvoiceData.toCurrency);
                $scope.purchaseInvoiceData.exchangeRate = 0;
            } else {
                if (isNaN(parseFloat($scope.purchaseInvoiceData.tcAmount, 10))) {
                    if (isNaN(parseFloat($scope.purchaseInvoiceData.bcAmount, 10))) {
                        var bcAmt = ((isNaN(parseFloat($scope.purchaseInvoiceData.tcAmount, 10)) ? 0 : $scope.purchaseInvoiceData.tcAmount) / parseFloat(excahgerate));
                        var tcAmt = ((isNaN(parseFloat($scope.purchaseInvoiceData.bcAmount, 10)) ? 0 : $scope.purchaseInvoiceData.bcAmount) * parseFloat(excahgerate));

                        $scope.purchaseInvoiceData.tcAmount = parseFloat(tcAmt).toFixed(2);
                        $scope.purchaseInvoiceData.bcAmount = parseFloat(bcAmt).toFixed(2);
                    } else {
                        var tcAmt = ((isNaN(parseFloat($scope.purchaseInvoiceData.bcAmount, 10)) ? 0 : $scope.purchaseInvoiceData.bcAmount) * parseFloat(excahgerate));
                        $scope.purchaseInvoiceData.tcAmount = parseFloat(tcAmt).toFixed(2);
                    }
                } else {
                    var bcAmt = ((isNaN(parseFloat($scope.purchaseInvoiceData.tcAmount, 10)) ? 0 : $scope.purchaseInvoiceData.tcAmount) / parseFloat(excahgerate));
                    $scope.purchaseInvoiceData.bcAmount = parseFloat(bcAmt).toFixed(2);
                }
            }
        } else {
            excahgerate = 0;
            if (parseFloat(excahgerate) < $scope.purchaseInvoiceData.fromCurrency || parseFloat(excahgerate) > $scope.purchaseInvoiceData.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.purchaseInvoiceData.fromCurrency + " and " + $scope.purchaseInvoiceData.toCurrency);
                excahgerate = 0;
            } else {
                $scope.purchaseInvoiceData.bcAmount = parseFloat(0).toFixed(2);
            }
        }
    }

    $scope.logValidExgRateErrorMessage = "";

    $scope.validateExchangeRate = function(purchaseInvoiceData) {
        debugger;
        var HdrLogErrMessage = "", DtlLogErrMessage = "", loggerMsg = "", isFlag = true;
        if (parseFloat(purchaseInvoiceData.exchangeRate) < purchaseInvoiceData.fromCurrency || parseFloat(purchaseInvoiceData.exchangeRate) > purchaseInvoiceData.toCurrency) {
            HdrLogErrMessage = "Header: Please Enter Exchange Rate Between " + purchaseInvoiceData.fromCurrency + " and " + purchaseInvoiceData.toCurrency + "<br><br>";
            purchaseInvoiceData.exchangeRate = 0;
            isFlag = false;

        }
        var pinLength = purchaseInvoiceData.purchaseInvoiceDetail.length;
        if (pinLength > 0) {
            angular.forEach(purchaseInvoiceData.purchaseInvoiceDetail, function(row, index) {

                if (parseFloat(row.exchangeRate) < row.fromCurrency || parseFloat(row.exchangeRate) > row.toCurrency) {
                    if (DtlLogErrMessage == "") {
                        DtlLogErrMessage = "Row " + row.siNo + " : Please Enter Exchange Rate Between " + row.fromCurrency + " and " + row.toCurrency + "<br>";

                        row.exchangeRate = 0;

                    } else {
                        DtlLogErrMessage += "Row " + row.siNo + " : Please Enter Exchange Rate Between " + row.fromCurrency + " and " + row.toCurrency;

                        row.exchangeRate = 0;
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
    /**
     * save and update functionality
     * 
     * validation submit -
     * $scope.onSubmit(purchaseInvoiceForm,purchaseInvoiceData);
     */

    $scope.checkDraft = function() {
        var rowNum = '';
        var draftAlt = '';
        angular.forEach($scope.purchaseInvoiceData.purchaseInvoiceDetail, function(row, index) {
            $http.post('app/disbursementinvoice/checkDraft?acctHead=' + row.accountHeadCode + '&voyage=' + row.voyageCode + '&port=' + row.portCode+ '&invoiceNo=' + $scope.purchaseInvoiceData.puchaseInvoiceNo).success(function(result) {
                if (result.success) {

                } else {
                    rowNum = (index + 1) + ', ';
                }

            }).error(function(data) {
                console.log(data);
            });
        });
        if (rowNum != '') {
            draftAlt = rowNum + " already saved!";
        }
        return draftAlt;

    }

    $scope.onSubmit = function(purchaseInvoiceForm, purchaseInvoiceData) {
		logger.clearNew();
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
            logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.purchaseInvoiceData.fromCurrency + " and " + $scope.purchaseInvoiceData.toCurrency);
        } else {
            // if (new
            // validationService().checkFormValidity($scope.purchaseInvoiceForm))
            // {
            var alertmsg = $scope.checkValidation();
      
            if ($scope.checkundefined(alertmsg)) {
                angular.forEach($scope.purchaseInvoiceData.purchaseInvoiceDetail, function(row, index) {
                	if(row.isJVPRFlag != 'A'){
                	if (row.estAmount == 0) { 
                        
                        $scope.acctheadcode = true;

             
        
                        if(row.accountHeadCode=='20050001'||row.accountHeadCode=='20050002'
                            ||row.accountHeadCode=='20050003'||row.accountHeadCode=='20050004'
                            ||row.accountHeadCode=='20050017'||row.accountHeadCode=='20050005'
                            ||row.accountHeadCode=='20050021' || row.accountHeadCode=='20050026')
                        
                        {
                              $scope.purchaseInvoiceData.shortProvision = true;

                          }else{
                              $scope.purchaseInvoiceData.shortProvision = false;
                          }
                          
                     
                        $scope.isSuccess = true;
                        $scope.purchaseInvoiceData.shortProvision = true;
                    } else {
                       // if (row.accountHeadCode == '20050001' || row.accountHeadCode == '20050002' || row.accountHeadCode == '20050003' || row.accountHeadCode == '20050004' || row.accountHeadCode == '20050005' || row.accountHeadCode=='20050026' || row.accountHeadCode == '20050017') {
                        if (row.accountHeadCode == '20050001' || row.accountHeadCode == '20050004') {

                            if (row.status == 'P') {
                                if (parseFloat(row.bcAmount) > parseFloat(row.estAmount)) {
                                    alert(row.estAmount + row.bcAmount);
                                    $scope.isSuccess = false;
                                    $scope.chkEstBcAmt = true;
                                    logger.logErrorNew(" BC amount should not be greater than  Estimation amount");
                                }
                            }

                            // alert(row.estAmount+" "+row.bcAmount);

                            var estAmt = row.estAmount;
                            var allowAmt = 0;
                            if (row.bcAmount > 0) {
                                allowAmt = (row.estAmount * 10) / 100;
                            }

                            // 07-10-2016 - start
                            var spAmt = 0;
                            var epAmt = 0;
                            spAmt = (parseFloat(estAmt) + allowAmt) / 100;
                            epAmt = (parseFloat(estAmt) - allowAmt) / 100;

                            if (row.status == 'P') {
                                $scope.purchaseInvoiceData.shortProvision = true;
                                $scope.purchaseInvoiceData.excessProvision = true;
                            }

                           
                         
                             if (row.status == 'A' || parseFloat(row.estAmount) < parseFloat(row.bcAmount)) {
                                if (parseFloat(row.estAmount) < parseFloat(row.bcAmount)) {
                                    if ((spAmt < ((parseFloat(row.bcAmount)) / 100)) && !$scope.purchaseInvoiceData.shortProvision) {
                                        $scope.purchaseInvoiceData.shortProvision = true;
                                        // alert(row.status+"shortProvision");
                                    }
                                } else {
                                    if ((epAmt > ((parseFloat(row.bcAmount)) / 100)) && !$scope.purchaseInvoiceData.excessProvision) {
                                        $scope.purchaseInvoiceData.excessProvision = true;
                                        // alert(row.status+"excessProvision");
                                    }
                                }
                            }
                            
                            //
                            
                           if(Math.floor(row.estAmount) == Math.floor(row.bcAmount)){
                                 $scope.purchaseInvoiceData.excessProvision = false;
                                 $scope.purchaseInvoiceData.shortProvision = false;
                            }

                            

                        } else {
                            
                            if(row.accountHeadCode == '20050003' && $scope.voyageListNew[0].voyageCode.includes(row.voyageCode)){
                                
                                var estAmt = row.estAmount;
                                var allowAmt = 0;
                                if (row.bcAmount > 0) {
                                    allowAmt = (row.estAmount * 10) / 100;
                                }
                                
                                var spAmt = 0;
                                var epAmt = 0;
                                spAmt = (parseFloat(estAmt) + allowAmt) / 100;
                                epAmt = (parseFloat(estAmt)) / 100;
                                
                                if (row.status == 'A' || parseFloat(row.estAmount) < parseFloat(row.bcAmount)) {
                                    if (parseFloat(row.estAmount) < parseFloat(row.bcAmount)) {
                                        if ((spAmt < ((parseFloat(row.bcAmount)) / 100)) && !$scope.purchaseInvoiceData.shortProvision) {
                                            $scope.purchaseInvoiceData.shortProvision = true;
                                        }
                                    } else {
                                        if ((epAmt < ((parseFloat(row.bcAmount)) / 100)) && !$scope.purchaseInvoiceData.excessProvision) {
                                            $scope.purchaseInvoiceData.excessProvision = true;
                                        }
                                    }
                                }
                                
                                if(Math.floor(row.estAmount) == Math.floor(row.bcAmount)){
                                    $scope.purchaseInvoiceData.excessProvision = false;
                                    $scope.purchaseInvoiceData.shortProvision = false;
                               }
                                
                            } else {
                                
                                if (row.status == 'P') {
                                    if (parseFloat(row.bcAmount) > parseFloat(row.estAmount)) {
                                        alert(row.estAmount + row.bcAmount);
                                        $scope.isSuccess = false;
                                        $scope.chkEstBcAmt = true;
                                        logger.logErrorNew(" BC amount should not be greater than  Estimation amount");
                                    }
                                }
                                
                                var estAmt = row.estAmount;
                                var allowAmt = 0;
                                if (row.bcAmount > 0) {
                                    allowAmt = (row.estAmount * 10) / 100;
                                }
                                
                                var spAmt = 0;
                                var epAmt = 0;
                                spAmt = (parseFloat(estAmt) + allowAmt) / 100;
                                epAmt = (parseFloat(estAmt)) / 100;
                                
                                if (row.status == 'A' || parseFloat(row.estAmount) < parseFloat(row.bcAmount)) {
                                    if (parseFloat(row.estAmount) < parseFloat(row.bcAmount)) {
                                        if ((spAmt < ((parseFloat(row.bcAmount)) / 100)) && !$scope.purchaseInvoiceData.shortProvision) {
                                            $scope.purchaseInvoiceData.shortProvision = true;
                                        }
                                    } else {
                                        if ((epAmt < ((parseFloat(row.bcAmount)) / 100)) && !$scope.purchaseInvoiceData.excessProvision) {
                                            $scope.purchaseInvoiceData.excessProvision = true;
                                        }
                                    }
                                }
                                
                                if(Math.floor(row.estAmount) == Math.floor(row.bcAmount)){
                                    $scope.purchaseInvoiceData.excessProvision = false;
                                    $scope.purchaseInvoiceData.shortProvision = false;
                               }
                                
                            }
                            
                            // alert(row.estAmount+" "+row.bcAmount);

//                            var estAmt = row.sysBcAmount;
//                            var allowAmt = 0;
//                            if (row.bcAmount > 0) {
//                                allowAmt = (row.sysBcAmount * 10) / 100;
//                            }

                            // 07-10-2016 - start
//                            var spAmt = 0;
//                            var epAmt = 0;
//                            spAmt = (parseFloat(estAmt) + allowAmt) / 100;
//                            epAmt = (parseFloat(estAmt)) / 100;

                            /*if (row.status == 'P') {
                                $scope.purchaseInvoiceData.shortProvision = true;
                                $scope.purchaseInvoiceData.excessProvision = true;
                            }*/

                           
                         
//                             if (row.status == 'A' || parseFloat(row.sysBcAmount) < parseFloat(row.bcAmount)) {
//                                if (parseFloat(row.sysBcAmount) < parseFloat(row.bcAmount)) {
//                                    if ((spAmt < ((parseFloat(row.bcAmount)) / 100)) && !$scope.purchaseInvoiceData.shortProvision) {
//                                        $scope.purchaseInvoiceData.shortProvision = true;
//                                        // alert(row.status+"shortProvision");
//                                    }
//                                } else {
//                                    if ((epAmt < ((parseFloat(row.bcAmount)) / 100)) && !$scope.purchaseInvoiceData.excessProvision) {
//                                        $scope.purchaseInvoiceData.excessProvision = true;
//                                        // alert(row.status+"excessProvision");
//                                    }
//                                }
//                            }
                            
                            //
                            
//                           if(Math.floor(row.sysBcAmount) == Math.floor(row.bcAmount)){
//                                 $scope.purchaseInvoiceData.excessProvision = false;
//                                 $scope.purchaseInvoiceData.shortProvision = false;
//                            }
                            
                            /*$scope.isSuccess = true;
                            $scope.purchaseInvoiceData.shortProvision = true;
                            
                            if(Math.floor(row.sysBcAmount) == Math.floor(row.bcAmount)){
                                $scope.purchaseInvoiceData.excessProvision = false;
                                $scope.purchaseInvoiceData.shortProvision = false;
                           }*/
                        }
                        
                        
//                        var diffAmt = 0 , diffPer = 0;
//                        
//                        if(parseFloat(row.sysBcAmount) > parseFloat(row.estAmount)){
//                            
//                            diffAmt = parseFloat(row.sysBcAmount) - parseFloat(row.estAmount);
//                            
//                        }else{
//                            
//                            diffAmt = parseFloat(row.estAmount) - parseFloat(row.sysBcAmount);
//                        }
//                        
//                        if(parseFloat(row.estAmount) > 0)
//                            diffPer = (diffAmt / parseFloat(row.estAmount)) * 100;
//                        else
//                            diffPer =100;
//                        
//                        if (parseFloat(diffAmt) > 5000 || parseFloat(diffPer) > 25) {
//                            $scope.purchaseInvoiceData.shortProvision = true;
//                            $scope.purchaseInvoiceData.excessProvision = true;
//                        }
//                        
//                        
//                        var diffAmt1 = 0 , diffPer1 = 0;
//                        
//                        if(parseFloat(row.sysBcAmount) > parseFloat(row.bcAmount)){
//                            
//                            diffAmt1 = parseFloat(row.sysBcAmount) - parseFloat(row.bcAmount);
//                            
//                        }else{
//                            
//                            diffAmt1 = parseFloat(row.bcAmount) - parseFloat(row.sysBcAmount);
//                        }
                     
                        
//                        if (parseFloat(diffAmt1) > 1000) {
//                            $scope.purchaseInvoiceData.shortProvision = true;
//                            $scope.purchaseInvoiceData.excessProvision = true;
//                        }
                        
                        
                    }
                    
                    $scope.oprChk = true;
                    $scope.oprAcct = "";
                    angular.forEach($scope.accountList, function(rows, indexs) {
                        if (rows.accountHeadCode == row.accountHeadCode) { 
                            
                            if(rows.acctType == 'P'){
                                if(row.voyageCode == undefined || row.voyageCode == '' || row.voyageCode == null || row.voyageCode ==""){
                                    $scope.oprChk = false;
                                    $scope.oprAcct = rows.accountHeadCode;
                                }
                            }
                        }
                    });
                    
                    
                    if($scope.oprChk == false){
                        
                        logger.logErrorNew(" Please select the voyage for the Operation related Account : "+$scope.oprAcct);
                        $scope.isSuccess = false;
                        $scope.chkEstBcAmt = true;
                        
                    }

					// Locked Voyage _ Entries <$500
					if($scope.wprDisabledAccountHeads.includes(row.accountHeadCode) && row.pendingWPRClosed && row.bcAmount >= 500) {
						logger.logErrorNew("Pending WPR Closed for " + row.voyageCode + ".  Amount greater than 500 USD is not allowed");
						$scope.isSuccess = false;
					}
                    
                    if(Math.floor(row.estAmount) == Math.floor(row.bcAmount)){
                        $scope.purchaseInvoiceData.excessProvision = false;
                        $scope.purchaseInvoiceData.shortProvision = false;
                   }
                }else{
                	logger.logErrorNew("The estimation amount for this port is already available in the estimates. Kindly approve the estimates first !..");
                	$scope.isSuccess = false;
                	$scope.chkEstBcAmt = true;
                }
                    
                });
                if ($scope.isSuccess) {
                    console.log($scope.purchaseInvoiceData);
                    /*
                     * alert($scope.purchaseInvoiceData.shortProvision);
                     * alert($scope.purchaseInvoiceData.excessProvision);
                     */
                    $scope.save();
                } else {
                    if (!$scope.chkEstBcAmt) {
                        logger.logErrorNew(" Estimation amount should greater than 0")
                    }

                }

            } else {
                logger.logErrorNew(alertmsg);
                /*
                 * toaster.pop('error', "Please fill the required fields",
                 * logger.getErrorHtmlNew($scope.purchaseInvoiceForm.$validationSummary),
                 * 5000, 'trustedHtml');
                 */
            }
        } 
        } else {
            logger.logErrorNew(alertmsg);
      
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
    /**
     * save and update functionality
     * 
     * after validation submit -
     * $scope.onSubmit(purchaseInvoiceForm,purchaseInvoiceData);
     * 
     * 
     */
    
    $scope.save = function() {
	logger.clearNew();
        if($scope.acctheadcode == true){
        var isExgRateValid = $scope.validateExchangeRate($scope.purchaseInvoiceData);
        if (isExgRateValid) {
            if (!$scope.edit) {
                console.log($scope.purchaseInvoiceData);
                if (parseFloat($scope.totalBCAmount) !=0 && parseFloat($scope.purchaseInvoiceData.bcAmount) !=0){
                if ((parseFloat($scope.totalBCAmount) == parseFloat($scope.purchaseInvoiceData.bcAmount))) {
                    if($scope.files.length>0){
						
						var formData = new FormData();
						
						formData.append("disbursementInvoiceBean", new Blob([angular.toJson($scope.purchaseInvoiceData)], { type: "application/json" }));
						
						// Append files (if any)
						angular.forEach($scope.files, function (file) {
						    formData.append("file", file);
						});
						
						$http.post('app/disbursementinvoice/allocateInvoiceWithFile', formData, {
						    transformRequest: angular.identity,
						    headers: { 'Content-Type': undefined }
						}).success(function (result) {
							if (result.success) {
						        const hasProvisionDifference = result.shortProvision || result.excessProvision;
						        const isInvoiceCodeAvailable = result.code && result.code !== '';

						        if (!hasProvisionDifference) {
						            if (isInvoiceCodeAvailable) {
						                const url = 'app/disbursementinvoice/print?invoiceNo=' + result.code;
						                const wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
						                wnd.print();
						            }

						            logger.logSuccess("Allocated successfully");
						        } else {
						            logger.logSuccess("Saved successfully in draft mode");
						        }

						        $location.path("/controlscreen/voyageProvisonalAllocation");
						    } else {
						        logger.logErrorNew("Unable to allocate Exist");
						    }
						}).error(function () {
						    logger.logErrorNew("Server error. Try again.");
						});
                        
                    }else{
                        logger.logErrorNew("Please upload file");
                    }

                    
                } else{
               
                    logger.logErrorNew("Amount Should Be Same");
            }
                }else {
                    logger.logErrorNew("Amount is not to be zero!..");
                    $('#addBtn,#updateBtn').attr('disabled', false);
                }  
             
                
        } else {
                logger.logErrorNew("Unable to save.Please try again");
            }
        } else {
            logger.logErrorNew($scope.logValidExgRateErrorMessage);
        }
        }else {
            logger.logErrorNew("Selected account head code is not mapped for the Short Provision");
        }
    }
    
    
    
    $scope.showEstAmt = function(accountHeadCode, voyageCode, cmpCode) {
		logger.clearNew();
        if (accountHeadCode == '' || accountHeadCode == undefined || accountHeadCode == null) {
            logger.logErrorNew("Please select Account Name.");
        } else if (voyageCode == '' || voyageCode == undefined || voyageCode == null) {
            logger.logErrorNew("Please select Voyage.");
        } else {
            $http.post('app/disbursementinvoice/getEstAmtList?acctHdCode=' + accountHeadCode + '&voyage=' + voyageCode).success(function(data) {
                console.log(data);// lDisbursementAccountingBeanList anandh
                $scope.purchaseInvoiceDetailsOld = angular.copy($scope.purchaseInvoiceData.purchaseInvoiceDetail);
                $scope.purchaseInvoiceDetailsOld = [];
                if (data.lDisbursementAccountingBeanList.length > 0) {
                    angular.forEach($scope.purchaseInvoiceData.purchaseInvoiceDetail, function(row, index) {
                        
                        if((row.bcAmount == 0 && row.tcAmount == 0 ) || (row.bcAmount == undefined || row.tcAmount == undefined) ||  (row.bcAmount == '' || row.tcAmount == '')){
                            //$scope.removeRow($scope.purchaseInvoiceData.purchaseInvoiceDetail);
                        }else{
                           $scope.purchaseInvoiceDetailsOld.push(row);
                        }
                        
                        if (row.accountHeadCode == accountHeadCode && row.voyageCode == voyageCode) {
                            row.select = true;
                            if((row.bcAmount == 0 && row.tcAmount == 0 ) || (row.bcAmount == undefined || row.tcAmount == undefined) ||  (row.bcAmount == '' || row.tcAmount == '')){
                                $scope.removeRow($scope.purchaseInvoiceData.purchaseInvoiceDetail);
                            }
                               
                        }
                    }); 
                    //$scope.purchaseInvoiceData.purchaseInvoiceDetail = [];

                    angular.forEach(data.lDisbursementAccountingBeanList, function(row, index) {
                        var len = $scope.purchaseInvoiceData.purchaseInvoiceDetail.length;
                        var portcode = row.portSequence + "-" + row.portCode;
                        var table = {
                            siNo : 1,
                            subGrpCode : '',
                            companyCode : cmpCode,
                            accountHeadCode : row.accountHeadCode,
                            subAccountCode : '',
                            currency : '',
                            exchangeRate : '',
                            bcAmount : '',
                            tcAmount : '',
                            voyageCode : row.voyageNo,
                            vesselCode : '',
                            portCode : portcode,
                            sysBcAmount : 0,
                            portChargeStatus:false,
                            estAmount : 0,
                            status : 'A',
                            allocType : false,
                            subAcctList : [],
                            subAcctDisable : true,
                            draft : ''
                        };
                        
                        var isAvail = 0;

                        if($scope.purchaseInvoiceDetailsOld.length > 0 ){
                               angular.forEach($scope.purchaseInvoiceDetailsOld, function(rows, indexs) {
                                   
                                   if(rows.voyageCode != row.voyageNo){
                                       isAvail = 1;
                                   }else{
                                       if(rows.portCode != portcode){
                                           isAvail = 1;
                                       }else{
                                           if (rows.accountHeadCode != row.accountHeadCode) {
                                               isAvail = 1;
                                           }
                                       }
                                      
                                   }
                               
                            }); 
                               
                           if(isAvail == 1){
                               table.siNo = len + 1;
                               $scope.purchaseInvoiceData.purchaseInvoiceDetail.push(table);
                           }
                               
                        }else{
                            table.siNo = len + 1;
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail.push(table);
                        }
                        
                    });
                    
                    angular.forEach($scope.purchaseInvoiceDetailsOld, function(row, index) {
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail.push(row);
                    });
                }
                else
                {
                logger.logErrorNew("No estimate found in this voyage");

                }
            }).error(function(data) {
                console.log(data);
            });
        }
    }

    
    
    
    $scope.estimateRowSelected=0;
    $scope.chargesOprInfo = function(row,trIndex) {
    //    $rootScope.estTotal = 0;
        ngDialog.close();
        
        
      //  if(true){
        $scope.disbursementAlloc.portChargeList=row.portChargeList;
            
            ngDialog.open({
                scope : $scope,
                template : 'views/finance/invoice/purchaseinvoice/DisbursementAccountingEstimateSplit',
                controller : $controller('DisbursementAccountingEstimateSplitCtrl1', {
                    $scope : $scope,
                    purchaseObject : $scope.purchaseInvoiceData
                }),
                className : 'ngdialog-theme-plain',
                showClose : false,
                closeByDocument : false,
                closeByEscape : true
              
            });
            $scope.estimateRowSelected=trIndex;
            $scope.calculateEstPopup(row.portChargeList);
        //}
    };
    
    
    $scope.estimateRowSelectedAgency=0;
    $scope.chargesOprAgencyInfo1 = function(row,trIndex) {
    //    $rootScope.estTotal = 0;
        ngDialog.close();
        
        
      //  if(true){
        $scope.disbursementAlloc.agencyChargeList=row.agencyChargeList;
            
            ngDialog.open({
                scope : $scope,
                template : 'views/finance/invoice/purchaseinvoice/DisbursementAccountingEstimateSplitAgency',
                controller : $controller('DisbursementAccountingEstimateSplitCtrl1', {
                    $scope : $scope,
                    purchaseObject : $scope.purchaseInvoiceData
                }),
                className : 'ngdialog-theme-plain',
                showClose : false,
                closeByDocument : false,
                closeByEscape : true
              
            });
            $scope.estimateRowSelectedAgency=trIndex;
            $scope.calculateEstPopupAgency(row.agencyChargeList);
        //}
    };
    
  //added by gokul
    $scope.estimateRowSelectedAgencyMon=0;
    $scope.chargesOprMonitoringInfo1 = function(row,trIndex) {
    //    $rootScope.estTotal = 0;
        ngDialog.close();
        
        
      //  if(true){
        $scope.disbursementAlloc.agencyMonFeeList=row.agencyMonFeeList;
            
            ngDialog.open({
                scope : $scope,
                template : 'views/finance/invoice/purchaseinvoice/DisbursementAccountingEstimateSplitAgencyMonFee',
                controller : $controller('DisbursementAccountingEstimateSplitCtrl1', {
                    $scope : $scope,
                    purchaseObject : $scope.purchaseInvoiceData
                }),
                className : 'ngdialog-theme-plain',
                showClose : false,
                closeByDocument : false,
                closeByEscape : true
              
            });
            $scope.estimateRowSelectedAgencyMon=trIndex;
            $scope.calculateEstPopupAgencyMon(row.agencyMonFeeList);
        //}
    };
    
    $scope.estimateRowSelectedOther=0;
    $scope.estimateRowSelectedTHC=0;
    $scope.chargesOprOtherInfo1 = function(row,trIndex) {
    //    $rootScope.estTotal = 0;
        ngDialog.close();
        
        
      //  if(true){
        $scope.disbursementAlloc.otherChargeList=row.otherChargeList;
            
            ngDialog.open({
                scope : $scope,
                template : 'views/finance/invoice/purchaseinvoice/DisbursementAccountingEstimateSplitOtherExp',
                controller : $controller('DisbursementAccountingEstimateSplitCtrl1', {
                    $scope : $scope,
                    purchaseObject : $scope.purchaseInvoiceData
                }),
                className : 'ngdialog-theme-plain',
                showClose : false,
                closeByDocument : false,
                closeByEscape : true
              
            });
            $scope.estimateRowSelectedOther=trIndex;
            $scope.calculateEstPopupOther(row.otherChargeList);
        //}
    };
    
    $scope.chargesOprTHCInfo1 = function(row,trIndex) {
        //    $rootScope.estTotal = 0;
            ngDialog.close();
            
            
          //  if(true){
            $scope.disbursementAlloc.thcChargeList=row.thcChargeList;
                
                ngDialog.open({
                    scope : $scope,
                    template : 'views/finance/invoice/purchaseinvoice/DisbursementAccountingEstimateSplitTHCExp',
                    controller : $controller('DisbursementAccountingEstimateSplitCtrl1', {
                        $scope : $scope,
                        purchaseObject : $scope.purchaseInvoiceData
                    }),
                    className : 'ngdialog-theme-plain',
                    showClose : false,
                    closeByDocument : false,
                    closeByEscape : true
                  
                });
                $scope.estimateRowSelectedTHC=trIndex;
                $scope.calculateEstPopupTHC(row.thcChargeList);
            //}
        };
    
    
        $scope.estimateRowSelectedTSTHC=0;
        $scope.chargesOprTSTHCInfo1 = function(row,trIndex) {
            ngDialog.close();
            $scope.disbursementAlloc.tsthcChargeList=row.tsthcChargeList;
                
                ngDialog.open({
                    scope : $scope,
                    template : 'views/finance/invoice/purchaseinvoice/DisbursementAccountingEstimateSplitTSTHCExp',
                    controller : $controller('DisbursementAccountingEstimateSplitCtrl1', {
                        $scope : $scope,
                        purchaseObject : $scope.purchaseInvoiceData
                    }),
                    className : 'ngdialog-theme-plain',
                    showClose : false,
                    closeByDocument : false,
                    closeByEscape : true
                  
                });
                $scope.estimateRowSelectedTSTHC=trIndex;
                $scope.calculateEstPopupTSTHC(row.tsthcChargeList);
        };

        
        
          
        $scope.calculateEst2 = function(list,row1) {
            
            var estimateAct=0;
            
            var estimateActCorrect=0;
            
            angular.forEach(list, function(row, index) {
                if(row.select){
                    estimateAct=estimateAct+row.bcAmount;
                    
                    estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                }
             });
            
            
            $scope.popupTotal=parseFloat(estimateAct.toFixed(2));
            $scope.popupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));

            if(estimateAct != undefined && estimateAct != '' )
                row1.estAmount=parseFloat(estimateAct.toFixed(2));
            
            if(estimateActCorrect != undefined && estimateActCorrect != '' )
                row1.sysBcAmount=parseFloat(estimateActCorrect.toFixed(2));
            
            row1.portChargeList=list;
            
            ngDialog.close();
            
        };
        
        
        $scope.agencycalculateEst2 = function(list,row1) {
            
            var estimateAct=0;
            
            var estimateActCorrect=0;
            
            angular.forEach(list, function(row, index) {
                if(row.select){
                    estimateAct=estimateAct+row.bcAmount;
                    
                    estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                }
             });
            
            
            $scope.agencypopupTotal=parseFloat(estimateAct.toFixed(2));
            $scope.agencypopupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));

            if(estimateAct != undefined && estimateAct != '' )
                row1.estAmount=parseFloat(estimateAct.toFixed(2));
            
            if(estimateActCorrect != undefined && estimateActCorrect != '' )
                row1.sysBcAmount=parseFloat(estimateActCorrect.toFixed(2));
            
            row1.agencyChargeList=list;
            
            ngDialog.close();
            
        };
        
      //added by gokul
        
        
        $scope.agencyMoncalculateEst2 = function(list,row1) {
              
              var estimateAct=0;
              
              var estimateActCorrect=0;
              
              angular.forEach(list, function(row, index) {
                  if(row.select){
                      estimateAct=estimateAct+row.bcAmount;
                      
                      estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                  }
               });
              
              
              $scope.agencypopupTotal=parseFloat(estimateAct.toFixed(2));
              $scope.agencypopupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));

              if(estimateAct != undefined && estimateAct != '' )
                  row1.estAmount=parseFloat(estimateAct.toFixed(2));
              
              if(estimateActCorrect != undefined && estimateActCorrect != '' )
                  row1.sysBcAmount=parseFloat(estimateActCorrect.toFixed(2));
              
              row1.agencyMonFeeList=list;
              
              ngDialog.close();
              
          };
        
        //other cost
        
  $scope.othercalculateEst2 = function(list,row1) {
            
            var estimateAct=0;
            
            var estimateActCorrect=0;
            
            angular.forEach(list, function(row, index) {
                if(row.select){
                    estimateAct=estimateAct+row.bcAmount;
                    
                    estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                }
             });
            
            
            $scope.otherpopupTotal=parseFloat(estimateAct.toFixed(2));
            $scope.otherpopupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));

            if(estimateAct != undefined && estimateAct != '' )
                row1.estAmount=parseFloat(estimateAct.toFixed(2));
            
            if(estimateActCorrect != undefined && estimateActCorrect != '' )
                row1.sysBcAmount=parseFloat(estimateActCorrect.toFixed(2));
            
            row1.otherChargeList=list;
            
            ngDialog.close();
            
        };
        
 // PSA THC       
$scope.THCcalculateEst2 = function(list,row1) {
            
            var estimateAct=0;
            
            var estimateActCorrect=0;
            
            angular.forEach(list, function(row, index) {
                if(row.select){
                    estimateAct=estimateAct+row.bcAmount;
                    
                    estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                }
             });
            
            
            $scope.THCpopupTotal=parseFloat(estimateAct.toFixed(2));
            $scope.THCpopupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));

            if(estimateAct != undefined && estimateAct != '' )
                row1.estAmount=parseFloat(estimateAct.toFixed(2));
            
            if(estimateActCorrect != undefined && estimateActCorrect != '' )
                row1.sysBcAmount=parseFloat(estimateActCorrect.toFixed(2));
            
            row1.thcChargeList=list;
            
            ngDialog.close();
            
        };
        
              
        $scope.TSTHCcalculateEst2 = function(list,row1) {
                    
                    var estimateAct=0;
                    
                    var estimateActCorrect=0;
                    
                    angular.forEach(list, function(row, index) {
                        if(row.select){
                            estimateAct=estimateAct+row.bcAmount;
                            
                            estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                        }
                     });
                    
                    
                    $scope.TSTHCpopupTotal=parseFloat(estimateAct.toFixed(2));
                    $scope.TSTHCpopupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));

                    if(estimateAct != undefined && estimateAct != '' )
                        row1.estAmount=parseFloat(estimateAct.toFixed(2));
                    
                    if(estimateActCorrect != undefined && estimateActCorrect != '' )
                        row1.sysBcAmount=parseFloat(estimateActCorrect.toFixed(2));
                    
                    row1.tsthcChargeList=list;
                    
                    ngDialog.close();
                    
                };
        
            $scope.calculateEst = function(list) {
                
                var estimateAct=0;
                var estimateActCorrect=0;
                
                angular.forEach(list, function(row, index) {
                    if(row.select){
                        estimateAct=estimateAct+row.bcAmount;
                        
                        estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                    }
                 });
                
                $scope.popupTotal=parseFloat(estimateAct.toFixed(2));
                
                $scope.popupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));


              //  $scope.provisionalAllocation.provisionalList[$scope.estimateRowSelected].estAmount=parseFloat(estimateAct.toFixed(2));
                
               // $scope.provisionalAllocation.provisionalList[$scope.estimateRowSelected].portChargeList=list;
                
                ngDialog.close();
                
            };
            
            
          $scope.calculateEstPopup = function(list) {
                
                var estimateAct=0;
                var estimateActCorrect=0;
                
                angular.forEach(list, function(row, index) {
                    if(row.select){
                        estimateAct=estimateAct+row.bcAmount;
                        estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                    }
                 });
                
                $scope.popupTotal=parseFloat(estimateAct.toFixed(2));
                $scope.popupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));

                
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelected].estAmount = $scope.popupTotal;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelected].sysBcAmount = $scope.popupTotalCorrect;
                
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelected].portChargeList=list;
                
             
                
              
                
               
                
            };
            
            
         $scope.calculateEstPopupAgency = function(list) {
                
                var estimateAct=0;
                var estimateActCorrect=0;
                
                angular.forEach(list, function(row, index) {
                    if(row.select){
                        estimateAct=estimateAct+row.bcAmount;
                        estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                    }
                 });
                
                $scope.agencypopupTotal=parseFloat(estimateAct.toFixed(2));
                $scope.agencypopupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));

                
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelectedAgency].estAmount = $scope.agencypopupTotal;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelectedAgency].sysBcAmount = $scope.agencypopupTotalCorrect;
                
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelectedAgency].agencyChargeList=list;
                
             
                
              
                
               
                
            };
            
          //added by gokul
            
            $scope.calculateEstPopupAgencyMon = function(list) {
                   
                   var estimateAct=0;
                   var estimateActCorrect=0;
                   
                   angular.forEach(list, function(row, index) {
                       if(row.select){
                           estimateAct=estimateAct+row.bcAmount;
                           estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                       }
                    });
                   
                   $scope.agencypopupTotal=parseFloat(estimateAct.toFixed(2));
                   $scope.agencypopupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));

                   
                   $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelectedAgency].estAmount = $scope.agencypopupTotal;
                   $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelectedAgency].sysBcAmount = $scope.agencypopupTotalCorrect;
                   
                   $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelectedAgency].agencyMonFeeList=list;
                   
                
                   
                 
                   
                  
                   
               };
            
       $scope.calculateEstPopupOther = function(list) {
                
                var estimateAct=0;
                var estimateActCorrect=0;
                
                angular.forEach(list, function(row, index) {
                    if(row.select){
                        estimateAct=estimateAct+row.bcAmount;
                        estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                    }
                 });
                
                $scope.otherpopupTotal=parseFloat(estimateAct.toFixed(2));
                $scope.otherpopupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));

                
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelectedOther].estAmount = $scope.otherpopupTotal;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelectedOther].sysBcAmount = $scope.otherpopupTotalCorrect;
                
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelectedOther].otherChargeList=list;
                
             
                
              
                
               
                
            };
            
            //PSA thc      
            $scope.calculateEstPopupTHC = function(list) {
                
                var estimateAct=0;
                var estimateActCorrect=0;
                
                angular.forEach(list, function(row, index) {
                    if(row.select){
                        estimateAct=estimateAct+row.bcAmount;
                        estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                    }
                 });
                
                $scope.THCpopupTotal=parseFloat(estimateAct.toFixed(2));
                $scope.THCpopupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));

                
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelectedTHC].estAmount = $scope.THCpopupTotal;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelectedTHC].sysBcAmount = $scope.THCpopupTotalCorrect;
                
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelectedTHC].thcChargeList=list;
        
                
            };
            
         $scope.calculateEstPopupTSTHC = function(list) {
                
                var estimateAct=0;
                var estimateActCorrect=0;
                
                angular.forEach(list, function(row, index) {
                    if(row.select){
                        estimateAct=estimateAct+row.bcAmount;
                        estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                    }
                 });
                
                $scope.TSTHCpopupTotal=parseFloat(estimateAct.toFixed(2));
                $scope.TSTHCpopupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));

                
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelectedTSTHC].estAmount = $scope.TSTHCpopupTotal;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelectedTSTHC].sysBcAmount = $scope.TSTHCpopupTotalCorrect;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelectedTSTHC].tsthcChargeList=list;
        
                
            };
            
            $scope.popupCancel = function() {
                ngDialog.close();
            };
                
        
    $scope.chargesInfo1 = function(row,trIndex) {
        ngDialog.close();
        
        if(row.accountHeadCode == '20050005'){
            $scope.chargesOprInfo(row,trIndex);
        }
      
    };
    
    $scope.chargesOprAgencyInfo = function(row,trIndex) {
        ngDialog.close();
        
        if(row.accountHeadCode == '20050001'){
            $scope.chargesOprAgencyInfo1(row,trIndex);
        }
      
    };
    
  //added by gokul
    $scope.chargesOprMonitoringInfo = function(row,trIndex) {
        ngDialog.close();
        
        if(row.accountHeadCode == '20050031' || row.accountHeadCode == '10090030'){
            $scope.chargesOprMonitoringInfo1(row,trIndex);
        }
      
    };
    
    $scope.chargesOprOtherInfo = function(row,trIndex) {
        ngDialog.close();
        
        if(row.accountHeadCode == '20050002'){
            $scope.chargesOprOtherInfo1(row,trIndex);
        }
      
    };
    
    $scope.chargesOprTHCInfo = function(row,trIndex) {
        ngDialog.close();
        
        if(row.accountHeadCode == '20050004'){
            $scope.chargesOprTHCInfo1(row,trIndex);
        }
      
    };
    
    $scope.chargesOprTSTHCInfo = function(row,trIndex) {
        ngDialog.close();
        
        if(row.accountHeadCode == '20050017'){
            $scope.chargesOprTSTHCInfo1(row,trIndex);
        }
      
    };
    
    $scope.check=function(row){
        if(row.accountHeadCode=='20050004'){

           /* var str =row.portCode;
            var s=str.substring(2); */
            
			let parts = row.portCode.split("-");

			let portseq = parts[0];  // "10"
			let s = parts[1];     // "CNTAO"

       /*if(s=='PSA'){ ngDialog.close();
            ngDialog.open({
                template : 'THC',
                scope : $scope
            });
            $scope.getTHC(row);
        }
       else {*/
            if(s=='CNTAO' || s=='CNTAO' || s=='CNSHA' || s=='CNNSA' || s=='CNNGB' || s=='CNDCB' || s=='CNXMN' || s=='CNSHK' || s=='THLCH'){ ngDialog.close();
            ngDialog.open({
                template : 'THCOtherTerminal',
                scope : $scope
            });
            $scope.getTHCother(row);
        }
       else {
           ngDialog.close();
       ngDialog.open({
           template : 'THCOther',
           scope : $scope
       });
       $scope.getTHCother(row);
       }
    /*}*/
        
        }
        else if(row.accountHeadCode=='20050005'){

            ngDialog.close();
            $scope.port =row.portCode;
            
            var str =row.voyageCode;
            var res = str.split("-");
            $scope.vesselcode=res[0];
            
		$scope.disbursementAccount.filePath = "filePath/PortTariffDetails-" + row.voyageCode + ".xls";
		$scope.disbursementAccount.fileName = "PortTariffDetails-" + row.voyageCode + ".xls";
            
            var url = 'app/portTariffDetails/portTariffExcelExportDA?voyage=' + row.voyageCode +'&vessel=' + $scope.vesselcode +'&port=' + row.portCode;
            $http.get(url).success(function(data) {
                if (data.success == true) {
                    //$('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/PortTariffDetails.xls" download="PortTariffDetails.xls"></a>');
                    
                   // $('#portexportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/PortTariffDetails.xls" download="PortTariffDetails.xls"></a>');
                    $("#tbPortExcelExport").bind('click', function() {
                     });
                     $('#tbPortExcelExport').simulateClick('click');
                     
                     logger.logSuccess("Port Tariff Details Exported successfully!");
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
            
      
        
        }
        else if(row.accountHeadCode=='20050017'){

            $rootScope.estTotal = 0;
            ngDialog.close();
            
                ngDialog.open({
                    template : 'tsThc',
                    scope : $scope
                }); 
                $scope.getChargesOpr(row); 
            
            
        
        }
   
        // ADDED BY MOHAMED FOR FRIGHT TAX CHARGES (FRIGHT TAX CHARGES - THLCH)
        else if(row.accountHeadCode=='20050002'){
                $rootScope.totalteus =0.0;
                $rootScope.invoiceAmtDouble=0.0;
                $rootScope.totalAmount=0.0;
                $rootScope.freightTaxAmt=0.0;
                //$scope.port = angular.copy(row.portCode);
                
               $http.post('app/disbursementinvoice/getCharges', row).success(function(response) {
				if(response[response.length-1].totalteus !=0){
					ngDialog.close();
					ngDialog.open({
						template: 'FrightchargesInfo1',
						scope: $scope
					});
					$scope.chargesList = response;
					$rootScope.totalteus = response[response.length-1].totalteus;
					$rootScope.invoiceAmtDouble = response[response.length-1].invoiceAmtDouble;
					$rootScope.totalAmount = response[response.length-1].totalAmount;
					$rootScope.freightTaxAmt = response[response.length-1].freightTaxAmt;  
				}
				else{
					$rootScope.estTotal = 0.0;
					$scope.port = angular.copy(row.portCode);
					ngDialog.close();
					ngDialog.open({
						template: 'chargesInfo1',
						scope: $scope
					});
						$scope.chargesList = response;
						row.portCode = $scope.port;
						$scope.test = 0;
						for (var i = 0; i < $scope.chargesList.length; i++) {
							$scope.test += $scope.chargesList[i].estBcAmountTotal;
						}

						$rootScope.estTotal = $scope.test.toFixed(2);
				}
				                  
                    
                });
                      
        }
        
             /*else if(row.accountHeadCode=='20050002'&& row.port !== 'THLCH'){
                $rootScope.estTotal =0.0;
                $scope.port = angular.copy(row.portCode);
                ngDialog.close();
                ngDialog.open({
                    template : 'chargesInfo1',
                    scope : $scope
                });
                

                $http.post('app/disbursementinvoice/getCharges', row).success(function(response) {
                    $scope.chargesList = response;
                    row.portCode = $scope.port;
                    $scope.test= 0;
                    for (var i = 0; i < $scope.chargesList.length; i++) {
                        $scope.test += $scope.chargesList[i].estBcAmountTotal;
                    }
                    
                    $rootScope.estTotal= $scope.test.toFixed(2);
                    
                });
                      
        }*/
        
        // ADDED BY SUNDAR FOR ITT CHARGES (ITT Charge - Lanka CICT/SAGT)
        
        else if(row.accountHeadCode=='20050032'){

            $rootScope.estTotal = 0;
            ngDialog.close();
            
                ngDialog.open({
                    template : 'ittCharges',
                    scope : $scope
                }); 
                $scope.getChargesOpr(row); 
            
        }
        
        // END
        
        else{

            $rootScope.estTotal = 0;
            ngDialog.close();
            
            if(row.accountHeadCode != '20050003' && row.accountHeadCode=='20050001'){
                ngDialog.open({
                    template : 'chargesInfo',
                    scope : $scope
                });
                $scope.getCharges(row);
            }else if (row.accountHeadCode == '20050003' ){
                $scope.getSlotCostDtl(row);
            }
            
        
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
    };
    
  
    $scope.chargesList = [];
    $scope.getCharges = function(row) {
        $http.post('app/disbursementinvoice/getCharges', row).success(function(response) {
            $http.post('app/disbursementinvoice/getAmount',row).success(function(response1) {
                $scope.invList= response1.lProvisionalAllocationList;

            $scope.chargesList = response;
            $scope.boxcommission =response[0].boxcommission;
            /*for (var i = 0; i < $scope.chargesList.length; i++) {
                $rootScope.estTotal += $scope.chargesList[i].estBcAmountTotal;
            }*/
            $scope.allAmount=response1.total;
            $scope.balAmount= Number( $scope.boxcommission - response1.total);

        });    
            });
    }
    $scope.THCList=[];
    $scope.Transhipment=[];
    $scope.total='';
    $scope.getTHCother= function(row){
       let parts = row.portCode.split("-");

		let portseq = parts[0];  // "10"
		let port = parts[1];     // "CNTAO"
	
        //var portseq = row.portCode;
      	 row.portSequence=portseq;
        //var Str=row.portCode;
        //var port=Str.substring(2);
        var s=row.voyageCode;
        var vessle = s.substring(0,  s.indexOf('-'));
    var url = 'app/thcatuqr/DA1?accountCode='+row.accountHeadCode+'&voyage=' + row.voyageCode +'&vessel='+ vessle+'&port='+ port+'&portSeq='+ row.portSequence ;
    $http.get(url).success(function(data) {
            $scope.invList=data.voyageList;   
            $scope.THCList =data.lThcAtUqrBean[0];
            $scope.total=data.total;
            $scope.allAmount=data.amount;
            $scope.balAmount=Number(data.total-data.amount);
        
    });
    }
    $scope.getTHC= function(row){
        var portseq = row.portCode;
        row.portSequence=portseq.substring(0,1);
        var Str=row.portCode;
        var port=Str.substring(2);
        var s=row.voyageCode;
        var vessle = s.substring(0,  s.indexOf('-'));

    var url = 'app/thcatuqr/DA1?accountCode='+row.accountHeadCode+'&voyage=' + row.voyageCode +'&vessel=' + vessle+'&port='+ port+'&portSeq='+ row.portSequence ;
    $http.get(url).success(function(data) {
            $scope.invList=data.voyageList;   
            $scope.THCList =data.lThcAtUqrBean[0];
            $scope.Transhipment=data.lThcAtUqrBean[1];
            $scope.total=data.total;
            $scope.allAmount=data.amount;
            $scope.balAmount=Number(data.total-data.amount);
        
    });
    }
  
    $scope.head='';
    $scope.chargesOprList = [];
    $scope.details = {

            voyageCode : '',
            portCode : '',
            accountHeadCode : '',
            expenseTypeOpr :''
            
    }   
    $scope.balAmount='';
    $scope.getChargesOpr = function(row) {
        $scope.details.voyageCode=row.voyageCode;
        $scope.details.portCode=row.portCode;
            
            $scope.details.accountHeadCode=row.accountHeadCode;
            $http.post('app/disbursementinvoice/getCharges', $scope.details).success(function(response) {
                $http.post('app/disbursementinvoice/getAmount', $scope.details).success(function(response1) {
                    $scope.invList= response1.lProvisionalAllocationList;
                 var portCode = row.portCode.split("-");
                 var port = portCode[1];
                 var str = port;
                 $scope.port = str;
                 $scope.allAmount=response1.total;
                 $scope.test= 0;
                 $scope.chargesOprList = response;
                 for (var i = 0; i < $scope.chargesOprList.length; i++) {
                     $scope.test += $scope.chargesOprList[i].totalAmount;
                 } 
                 
                 $rootScope.estTotal= $scope.test.toFixed(2);
                 
                 
                 $scope.balAmount= Number($rootScope.estTotal - response1.total);
                 
                 if($scope.details.accountHeadCode == '20050032'){
                     $scope.totalitt = response[0].itttotaltues;
                 }

           });  
            }); 
            
       }   
    

    $scope.closeDialog = function() {
        ngDialog.close();
    };
    
    $scope.estimates = {

            voyageId : '',
            portCode : '',
            pod :'',
            accountHeadCode:''
    }

    
    $scope.getSlotCostDtl=function(row){
        logger.clearNew();
        $scope.estimates.voyageId=row.voyageCode;
        $scope.estimates.portCode=row.portCode;
        $scope.estimates.pod=row.portCode;
        $scope.estimates.accountHeadCode=row.accountHeadCode;
        if(row.estAmount>0){
            $http.post('app/estimates/getSlotCostDtl1',$scope.estimates).success(function(data) {

                $http.post('app/estimates/getAmount',$scope.estimates).success(function(data1) {
                    $scope.invList= data1.estimatesList;
                  $scope.allAmount=data1.amount;
                $scope.balAmount=Number(data.slotCostDtlList-data1.amount);
                    $scope.slotCostDtlList = data.slotCostDtlList; 
                    $scope.slotCostDtlObj=data.slotCostDtl;
                    $scope.balAmount=Number($scope.slotCostDtlObj.totalCost - data1.amount);

                    console.log("Estimate slot cost dtl");
                    console.log($scope.slotCostDtlList);
                    ngDialog.open({
                        template : 'slotCostDtl',
                        scope : $scope
                    });
                });
            });
        }else{
            logger.logErrorNew("Slot cost not found!.");
        }
        
    }
    
    
    // ADDED BY SUGAND
    
    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
        
        $timeout(function() {
            $scope.purchaseInvoiceData.addblock=false;
            }, 100);
        
    }
    
    
    $scope.files=[];
    $scope.adduploadfiles = function() {
		logger.clearNew();
        var obj = []
        $scope.purchaseInvoiceData.addblock=true;
        if ($scope.checkundefined($scope.excelfile)) {
            logger.logErrorNew("Please select the file");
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
            logger.logErrorNew($scope.excelfile.name + " same file already added");
        } else {
			if(FileSizeService.isWithinMaxFileSizeLimit($scope.files, $scope.excelfile)) {
	            $scope.files.push($scope.excelfile);
	            $scope.purchaseInvoiceData.files.push({
	                filename : $scope.excelfile.name,
	                filepath : '',
	                piaNo : ''
	            });
			}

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
    
    // END

});

app.controller('disbursementInvoiceViewOldCtrl', function($scope, $rootScope, sharedProperties, logger, $http, $filter, $location, $stateParams, validationService, toaster, $window) {

    var purchaseInvoiceNo = $stateParams.purchaseInvoiceNo;
    if (purchaseInvoiceNo == undefined || purchaseInvoiceNo == null || purchaseInvoiceNo == "") {
        $scope.edit = false;
    }
    // fetching edit details
    $scope.edit = true;
    $http.get('app/purchaseinvoice/getViewData?purInvNo=' + purchaseInvoiceNo).success(function(data) {
        debugger;
        console.log("Kathir Check");
        console.log(data);
        $scope.purchaseInvoiceData = data;
        $scope.purchaseInvoiceData.tradeFlag = data.tradeflag;
        console.log($scope.purchaseInvoiceData);

        angular.forEach($scope.purchaseInvoiceData.purchaseInvoiceDetail, function(value, key) {
            if (value.accountHeadCode != '' && value.accountHeadCode != undefined) {
                if (value.accountHeadCode == '10080001') {
                    $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR').success(function(datas) {
                        value.subAcctList = datas;
                    }).error(function(datas) {
                    });
                } else if (value.accountHeadCode == '10090004') {
                    $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR').success(function(datas) {
                        value.subAcctList = datas;
                    }).error(function(datas) {
                    });
                } else if (value.accountHeadCode == '20020002') {
                    // $scope.freightView = true;
                    $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR').success(function(datas) {
                        value.subAcctList = datas;
                    }).error(function(datas) {
                    });
                }
                
                else if (value.accountHeadCode == '20020006') {
                    // $scope.freightView = true;
                    $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR1').success(function(datas) {
                        value.subAcctList = datas;
                    }).error(function(datas) {
                    });
                }
                else if (value.accountHeadCode == '20010001' || value.accountHeadCode == '10090017' ||  value.accountHeadCode == '10040004') {
                    $http.get('app/commonUtility/getonlySupplier').success(function(datas) {
                        value.subAcctList = datas;
                    }).error(function(datas) {
                    });
                } else if (value.accountHeadCode == '10070002' || value.accountHeadCode == '10120001' || value.accountHeadCode == '10070004') {
                    $http.get('app/commonUtility/getSubAccountCodeListTradeCreditors').success(function(datas) {
                        value.subAcctList = datas;
                    }).error(function(datas) {
                    });

                } else if (value.accountHeadCode == '10070001') {
                    $http.get('app/commonUtility/getStaffListForAdvances').success(function(datas) {
                        value.subAcctList = datas;
                    }).error(function(datas) {
                    });
                } else if (value.accountHeadCode == '20010004') {
                    $http.get('app/commonUtility/getJvPartnerAccount').success(function(datas) {
                        value.subAcctList = datas;
                    }).error(function(datas) {
                    });
                } else if (value.accountHeadCode == '20010002') {
                    $http.get('app/commonUtility/getAgentList').success(function(datas) {
                        value.subAcctList = datas;
                    }).error(function(datas) {
                    });
                } else if (value.accountHeadCode == '40070011') {
                    $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR').success(function(datas) {
                        value.subAcctList = datas;
                    }).error(function(datas) {
                    });
                } else {
                    value.subAcctList = [];
                }

            }
        })

    }).error(function(data) {
    });

$scope.allocatedchargesList = [];
    
    $scope.allocateCheck=function(row){
        $rootScope.estTotal = row.estAmount;
        $rootScope.estTotal=parseFloat($rootScope.estTotal).toFixed(2);
        $scope.port = angular.copy(row.portCode);
        ngDialog.close();
        ngDialog.open({
            template : 'allocatedchargesInfo',
            scope : $scope
        });
        
        $http.post('app/disbursementinvoice/getAllocateCharges', row).success(function(response) {
            $scope.allocatedchargesList = response;
            
        });
                
    }
    
       $scope.closeDialog = function() {
        ngDialog.close();
    };
    
    $scope.cancel = function() {
        $location.path("/invoice/purchaseinvoice/PurchaseInvoiceList");
    };

    $scope.approve = function(puchaseInvoiceNo) {
		logger.clearNew();
        debugger;
        $http.get('app/disbursementinvoice/approve?purInvNo=' + purchaseInvoiceNo).success(function(data) {
            debugger;
            if (data.success) {
                logger.logSuccess("Approved successfully");
                var url = 'app/disbursementinvoice/print?invoiceNo=' + purchaseInvoiceNo;
                var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                wnd.print();
            } else {
                logger.logError("Please try again later.");
            }

        }).error(function(data) {
        });
    }

    $scope.reject = function(puchaseInvoiceNo) {
		logger.clearNew();
        $http.get('app/disbursementinvoice/reject?purInvNo=' + purchaseInvoiceNo).success(function(data) {
            if (data.success) {
                logger.logErrorNew("Rejected successfully");
            }
        }).error(function(data) {
        });
    }

    /**
     * print PIN...
     */
    $scope.printPurchaseInvoice = function(puchaseInvoiceNo) {
        var url = 'app/purchaseinvoice/print?purInvNo=' + puchaseInvoiceNo;
        var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();
    }
});

app.controller('disbursementInvoiceViewCtrl', function($scope, $rootScope, sharedProperties, logger, $http, $filter, $location, $stateParams, validationService, toaster, $window, $timeout, ngDialog,$controller) {

    var disbursementNo = $stateParams.disbursementNo;
    $scope.provisionalAllocation = {
            invoiceNo : '',
            voyageCode : '',
            portSeq : ''
            
        }
    
 $scope.disbursementAlloc = {
            
            portChargeList:[]    
            
    }
    console.log(disbursementNo);
    debugger;
    if (disbursementNo == undefined || disbursementNo == null || disbursementNo == "") {
        logger.logError("Please try again later.");
    } else {
        debugger;
        $http.get('app/disbursementinvoice/getViewData?disbursementNo=' + disbursementNo).success(function(data) {
            debugger;
           
            $scope.purchaseInvoiceData = data;
            $scope.purchaseInvoiceData.tradeFlag = data.tradeFlag; 
            console.log($scope.purchaseInvoiceData);
            $scope.puchaseInvoiceDateView = $scope.purchaseInvoiceData.puchaseInvoiceDate;

            angular.forEach($scope.purchaseInvoiceData.purchaseInvoiceDetail, function(value, key) {
                if (value.accountHeadCode != '' && value.accountHeadCode != undefined) {
                    if (value.accountHeadCode == '10080001') {
                        $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR').success(function(datas) {
                            value.subAcctList = datas;
                        }).error(function(datas) {
                        });
                    } else if (value.accountHeadCode == '10090004') {
                        $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR').success(function(datas) {
                            value.subAcctList = datas;
                        }).error(function(datas) {
                        });
                    } else if (value.accountHeadCode == '20020002') {
                        // $scope.freightView = true;
                        $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR').success(function(datas) {
                            value.subAcctList = datas;
                        }).error(function(datas) {
                        });
                    } 
                    
                    else if (value.accountHeadCode == '20020006') {
                        // $scope.freightView = true;
                        $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR1').success(function(datas) {
                            value.subAcctList = datas;
                        }).error(function(datas) {
                        });
                    }
                    else if (value.accountHeadCode == '20010001' || value.accountHeadCode == '10090017'  || value.accountHeadCode == '10040004') {
                        $http.get('app/commonUtility/getonlySupplier').success(function(datas) {
                            value.subAcctList = datas;
                        }).error(function(datas) {
                        });
                    } else if (value.accountHeadCode == '10070002' || value.accountHeadCode == '10120001' || value.accountHeadCode == '10070004') {
                        $http.get('app/commonUtility/getSubAccountCodeListTradeCreditors').success(function(datas) {
                            value.subAcctList = datas;
                        }).error(function(datas) {
                        });

                    } else if (value.accountHeadCode == '10070001') {
                        $http.get('app/commonUtility/getStaffListForAdvances').success(function(datas) {
                            value.subAcctList = datas;
                        }).error(function(datas) {
                        });
                    } else if (value.accountHeadCode == '20010004') {
                        $http.get('app/commonUtility/getJvPartnerAccount').success(function(datas) {
                            value.subAcctList = datas;
                        }).error(function(datas) {
                        });
                    } else if (value.accountHeadCode == '20010002') {
                        $http.get('app/commonUtility/getAgentList').success(function(datas) {
                            value.subAcctList = datas;
                        }).error(function(datas) {
                        });
                    } else if (value.accountHeadCode == '40070011') {
                        $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR').success(function(datas) {
                            value.subAcctList = datas;
                        }).error(function(datas) {
                        });
                    } else {
                        value.subAcctList = [];
                    }

                }
                
                
                ////popdetail
                
                
                
              
              
                
                //end popupdetails
                
            })
            
            
            
          

        }).error(function(data) {
            logger.logError("Please try again later.");
        });
        
        
        

        $scope.cancel = function() {
            $location.path("/controlscreen/voyageProvisonalAllocation");
        };
    }
    
    
    $scope.chargesInfo1 = function(row,trIndex) {
        ngDialog.close();
        
        if(row.accountHeadCode == '20050005'){
            $scope.chargesOprInfo(row,trIndex);
        }
      
    };
    
    $scope.chargesOprAgencyInfo = function(row,trIndex) {
        ngDialog.close();
        
        if(row.accountHeadCode == '20050001'){
            $scope.chargesOprAgencyInfo1(row,trIndex);
        }
      
    };
    $scope.chargesOprOtherInfo = function(row,trIndex) {
        ngDialog.close();
        
        if(row.accountHeadCode == '20050002'){
            $scope.chargesOprOtherInfo1(row,trIndex);
        }
      
    };
    
    $scope.chargesOprTHCInfo = function(row,trIndex) {
        ngDialog.close();
        
        if(row.accountHeadCode == '20050004'){
            $scope.chargesOprTHCInfo1(row,trIndex);
        }
      
    };
    
    $scope.chargesOprTSTHCInfo = function(row,trIndex) {
        ngDialog.close();
        
        if(row.accountHeadCode == '20050017'){
            $scope.chargesOprTSTHCInfo1(row,trIndex);
        }
      
    };


$scope.estimateRowSelected=0;
    $scope.chargesOprInfo = function(row,trIndex) {
    //    $rootScope.estTotal = 0;
        ngDialog.close();
        
        
      //  if(true){
        $scope.disbursementAlloc.portChargeList=row.portChargeList;
            ngDialog.open({
                scope : $scope,
                template : 'views/finance/invoice/purchaseinvoice/DisbursementAccountingEstimateSplit',
                controller : $controller('DisbursementAccountingEstimateSplitCtrl1', {
                    $scope : $scope,
                    purchaseObject : $scope.purchaseInvoiceData
                }),
                className : 'ngdialog-theme-plain',
                showClose : false,
                closeByDocument : false,
                closeByEscape : true
              
            });
            
            $scope.estimateRowSelected=trIndex;
            $scope.calculateEstPopup(row.portChargeList);
        //}
    };
    
    
    $scope.estimateRowSelectedAgency=0;
    $scope.chargesOprAgencyInfo1 = function(row,trIndex) {
    //    $rootScope.estTotal = 0;
        ngDialog.close();
        
        
      //  if(true){
        $scope.disbursementAlloc.agencyChargeList=row.agencyChargeList;
            
            ngDialog.open({
                scope : $scope,
                template : 'views/finance/invoice/purchaseinvoice/DisbursementAccountingEstimateSplitAgency',
                controller : $controller('DisbursementAccountingEstimateSplitCtrl1', {
                    $scope : $scope,
                    purchaseObject : $scope.purchaseInvoiceData
                }),
                className : 'ngdialog-theme-plain',
                showClose : false,
                closeByDocument : false,
                closeByEscape : true
              
            });
            $scope.estimateRowSelectedAgency=trIndex;
            $scope.calculateEstPopupAgency(row.agencyChargeList);
        //}
    };
      
    
    $scope.estimateRowSelectedOther=0;
    $scope.chargesOprOtherInfo1 = function(row,trIndex) {
    //    $rootScope.estTotal = 0;
        ngDialog.close();
        
        
      //  if(true){
        $scope.disbursementAlloc.otherChargeList=row.otherChargeList;
            
            ngDialog.open({
                scope : $scope,
                template : 'views/finance/invoice/purchaseinvoice/DisbursementAccountingEstimateSplitOtherExp',
                controller : $controller('DisbursementAccountingEstimateSplitCtrl1', {
                    $scope : $scope,
                    purchaseObject : $scope.purchaseInvoiceData
                }),
                className : 'ngdialog-theme-plain',
                showClose : false,
                closeByDocument : false,
                closeByEscape : true
              
            });
            $scope.estimateRowSelectedOther=trIndex;
            $scope.calculateEstPopupOther(row.otherChargeList);
        //}
    };
    
    
    $scope.estimateRowSelectedTHC=0;
    $scope.chargesOprTHCInfo1 = function(row,trIndex) {
    //    $rootScope.estTotal = 0;
        ngDialog.close();
        
        
      //  if(true){
        $scope.disbursementAlloc.thcChargeList=row.thcChargeList;
            
            ngDialog.open({
                scope : $scope,
                template : 'views/finance/invoice/purchaseinvoice/DisbursementAccountingEstimateSplitTHCExp',
                controller : $controller('DisbursementAccountingEstimateSplitCtrl1', {
                    $scope : $scope,
                    purchaseObject : $scope.purchaseInvoiceData
                }),
                className : 'ngdialog-theme-plain',
                showClose : false,
                closeByDocument : false,
                closeByEscape : true
              
            });
            $scope.estimateRowSelectedTHC=trIndex;
            $scope.calculateEstPopupTHC(row.thcChargeList);
        //}
    };
    
    
    $scope.estimateRowSelectedTSTHC=0;
    $scope.chargesOprTSTHCInfo1 = function(row,trIndex) {
        ngDialog.close();
        $scope.disbursementAlloc.tsthcChargeList=row.tsthcChargeList;
            
            ngDialog.open({
                scope : $scope,
                template : 'views/finance/invoice/purchaseinvoice/DisbursementAccountingEstimateSplitTSTHCExp',
                controller : $controller('DisbursementAccountingEstimateSplitCtrl1', {
                    $scope : $scope,
                    purchaseObject : $scope.purchaseInvoiceData
                }),
                className : 'ngdialog-theme-plain',
                showClose : false,
                closeByDocument : false,
                closeByEscape : true
              
            });
            $scope.estimateRowSelectedTSTHC=trIndex;
            $scope.calculateEstPopupTSTHC(row.tsthcChargeList);
    };

        
        
          
        $scope.calculateEst2 = function(list,row1) {
            
            var estimateAct=0;
            var estimateActCorrect=0;
            
            angular.forEach(list, function(row, index) {
                if(row.select){
                    estimateAct=estimateAct+row.bcAmount;
                    estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                }
             });
            
            $scope.popupTotal=parseFloat(estimateAct.toFixed(2));
            $scope.popupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));

            if(estimateAct != undefined && estimateAct != '' )
                row1.estAmount=parseFloat(estimateAct.toFixed(2));
            
            if(estimateActCorrect != undefined && estimateActCorrect != '' )
                row1.sysBcAmount=parseFloat(estimateActCorrect.toFixed(2));
            
            row1.portChargeList=list;
            
            ngDialog.close();
            
        };
        
 $scope.agencycalculateEst2 = function(list,row1) {
            
            var estimateAct=0;
            
            var estimateActCorrect=0;
            
            angular.forEach(list, function(row, index) {
                if(row.select){
                    estimateAct=estimateAct+row.bcAmount;
                    
                    estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                }
             });
            
            
            $scope.agencypopupTotal=parseFloat(estimateAct.toFixed(2));
            $scope.agencypopupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));

            if(estimateAct != undefined && estimateAct != '' )
                row1.estAmount=parseFloat(estimateAct.toFixed(2));
            
            if(estimateActCorrect != undefined && estimateActCorrect != '' )
                row1.sysBcAmount=parseFloat(estimateActCorrect.toFixed(2));
            
            row1.agencyChargeList=list;
            
            ngDialog.close();
            
        };
        
        
 $scope.othercalculateEst2 = function(list,row1) {
            
            var estimateAct=0;
            
            var estimateActCorrect=0;
            
            angular.forEach(list, function(row, index) {
                if(row.select){
                    estimateAct=estimateAct+row.bcAmount;
                    
                    estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                }
             });
            
            
            $scope.otherpopupTotal=parseFloat(estimateAct.toFixed(2));
            $scope.otherpopupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));

            if(estimateAct != undefined && estimateAct != '' )
                row1.estAmount=parseFloat(estimateAct.toFixed(2));
            
            if(estimateActCorrect != undefined && estimateActCorrect != '' )
                row1.sysBcAmount=parseFloat(estimateActCorrect.toFixed(2));
            
            row1.otherChargeList=list;
            
            ngDialog.close();
            
        };
        
$scope.THCcalculateEst2 = function(list,row1) {
            
            var estimateAct=0;
            
            var estimateActCorrect=0;
            
            angular.forEach(list, function(row, index) {
                if(row.select){
                    estimateAct=estimateAct+row.bcAmount;
                    
                    estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                }
             });
            
            
            $scope.THCpopupTotal=parseFloat(estimateAct.toFixed(2));
            $scope.THCpopupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));

            if(estimateAct != undefined && estimateAct != '' )
                row1.estAmount=parseFloat(estimateAct.toFixed(2));
            
            if(estimateActCorrect != undefined && estimateActCorrect != '' )
                row1.sysBcAmount=parseFloat(estimateActCorrect.toFixed(2));
            
            row1.thcChargeList=list;
            
            ngDialog.close();
            
        };
        
        $scope.TSTHCcalculateEst2 = function(list,row1) {
            
            var estimateAct=0;
            
            var estimateActCorrect=0;
            
            angular.forEach(list, function(row, index) {
                if(row.select){
                    estimateAct=estimateAct+row.bcAmount;
                    
                    estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                }
             });
            
            
            $scope.TSTHCpopupTotal=parseFloat(estimateAct.toFixed(2));
            $scope.TSTHCpopupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));

            if(estimateAct != undefined && estimateAct != '' )
                row1.estAmount=parseFloat(estimateAct.toFixed(2));
            
            if(estimateActCorrect != undefined && estimateActCorrect != '' )
                row1.sysBcAmount=parseFloat(estimateActCorrect.toFixed(2));
            
            row1.tsthcChargeList=list;
            
            ngDialog.close();
            
        };
        
        
            $scope.calculateEst = function(list) {
                
                var estimateAct=0;
                var estimateActCorrect=0;
                
                angular.forEach(list, function(row, index) {
                    if(row.select){
                        estimateAct=estimateAct+row.bcAmount;
                        estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;

                    }
                 });
                
                $scope.popupTotal=parseFloat(estimateAct.toFixed(2));
                
                $scope.popupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));


              //  $scope.provisionalAllocation.provisionalList[$scope.estimateRowSelected].estAmount=parseFloat(estimateAct.toFixed(2));
                
               // $scope.provisionalAllocation.provisionalList[$scope.estimateRowSelected].portChargeList=list;
                
                ngDialog.close();
                
            };
            
            
          $scope.calculateEstPopup = function(list) {
                
                var estimateAct=0;
                var estimateActCorrect=0;
                
                angular.forEach(list, function(row, index) {
                    if(row.select){
                        estimateAct=estimateAct+row.bcAmount;
                        estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                    }
                 });
                
                $scope.popupTotal=parseFloat(estimateAct.toFixed(2));
                $scope.popupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));
                
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelected].estAmount = $scope.popupTotal;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelected].sysBcAmount = $scope.popupTotalCorrect;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelected].portChargeList=list;
                
             
                
              
                
               
                
            };
            
         $scope.calculateEstPopupAgency = function(list) {
                
                var estimateAct=0;
                var estimateActCorrect=0;
                
                angular.forEach(list, function(row, index) {
                    if(row.select){
                        estimateAct=estimateAct+row.bcAmount;
                        estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                    }
                 });
                
                $scope.agencypopupTotal=parseFloat(estimateAct.toFixed(2));
                $scope.agencypopupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));

                
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelectedAgency].estAmount = $scope.agencypopupTotal;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelectedAgency].sysBcAmount = $scope.agencypopupTotalCorrect;
                
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelectedAgency].agencyChargeList=list;
                
             
                
              
                
               
                
            };
            
 $scope.calculateEstPopupOther = function(list) {
                
                var estimateAct=0;
                var estimateActCorrect=0;
                
                angular.forEach(list, function(row, index) {
                    if(row.select){
                        estimateAct=estimateAct+row.bcAmount;
                        estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                    }
                 });
                
                $scope.otherpopupTotal=parseFloat(estimateAct.toFixed(2));
                $scope.otherpopupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));

                
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelectedOther].estAmount = $scope.otherpopupTotal;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelectedOther].sysBcAmount = $scope.otherpopupTotalCorrect;
                
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelectedOther].otherChargeList=list;
                
             
                
              
                
               
                
            };
            
            
$scope.calculateEstPopupTHC = function(list) {
                
                var estimateAct=0;
                var estimateActCorrect=0;
                
                angular.forEach(list, function(row, index) {
                    if(row.select){
                        estimateAct=estimateAct+row.bcAmount;
                        estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                    }
                 });
                
                $scope.THCpopupTotal=parseFloat(estimateAct.toFixed(2));
                $scope.THCpopupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));

                
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelectedTHC].estAmount = $scope.THCpopupTotal;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelectedTHC].sysBcAmount = $scope.THCpopupTotalCorrect;
                
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelectedTHC].thcChargeList=list;
                
             
                
              
                
               
                
            };
            
   $scope.calculateEstPopupTSTHC = function(list) {
                
                var estimateAct=0;
                var estimateActCorrect=0;
                
                angular.forEach(list, function(row, index) {
                    if(row.select){
                        estimateAct=estimateAct+row.bcAmount;
                        estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                    }
                 });
                
                $scope.TSTHCpopupTotal=parseFloat(estimateAct.toFixed(2));
                $scope.TSTHCpopupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));

                
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelectedTSTHC].estAmount = $scope.TSTHCpopupTotal;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelectedTSTHC].sysBcAmount = $scope.TSTHCpopupTotalCorrect;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelectedTSTHC].tsthcChargeList=list;
        
                
            };
            
            $scope.popupCancel = function() {
                ngDialog.close();
            };
                

    $scope.approveVoyageProvisionalAlloc = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'approveVoyageProviAlloc',
            scope : $scope
        });
    };
    $scope.port = "";
    $scope.check=function(row){
        if(row.accountHeadCode=='20050004'){

          /*  var str =row.portCode;
            var s=str.substring(2); */
            
            let parts = row.portCode.split("-");

			let portseq = parts[0];  // "10"
			let s = parts[1];  
       /*if(s=='PSA'){ ngDialog.close();
            ngDialog.open({
                template : 'THC',
                scope : $scope
            });
            $scope.getTHC(row);
        }
       else {*/
            if(s=='CNTAO' || s=='CNTAO' || s=='CNSHA' || s=='CNNSA' || s=='CNNGB' || s=='CNDCB' || s=='CNXMN' || s=='CNSHK' || s=='THLCH'){ ngDialog.close();
            ngDialog.open({
                template : 'THCOtherTerminal',
                scope : $scope
            });
            $scope.getTHCother(row);
        }
       else {
           ngDialog.close();
       ngDialog.open({
           template : 'THCOther',
           scope : $scope
       });
       $scope.getTHCother(row);
       }
    /*}*/
        
        }
        else if(row.accountHeadCode=='20050005'){

            ngDialog.close();
            $scope.port =row.portCode;
            
            var str =row.voyageCode;
            var res = str.split("-");
            $scope.vesselcode=res[0];
            
            $scope.disbursementAccount.filePath = "filePath/PortTariffDetails-" + row.voyageCode + ".xls";
			$scope.disbursementAccount.fileName = "PortTariffDetails-" + row.voyageCode + ".xls";
            
            var url = 'app/portTariffDetails/portTariffExcelExportDA?voyage=' + row.voyageCode +'&vessel=' + $scope.vesselcode +'&port=' + row.portCode;
            $http.get(url).success(function(data) {
                if (data.success == true) {
                    //$('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/PortTariffDetails.xls" download="PortTariffDetails.xls"></a>');
                    
                   // $('#portexportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/PortTariffDetails.xls" download="PortTariffDetails.xls"></a>');
                    $("#tbPortExcelExport").bind('click', function() {
                     });
                     $('#tbPortExcelExport').simulateClick('click');
                     
                     logger.logSuccess("Port Tariff Details Exported successfully!");
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
            
            
            
       // $scope.expense=row.expense;
          /*  ngDialog.open({
                template : 'porttariff123',
                controller : $controller('PortTariffDetailAddCtrl',{
                    $scope : $scope,
                        $http : $http,
                        ngDialog : ngDialog,
                        logger : logger,
                        sharedProperties : sharedProperties,
                        toaster : toaster,
                        $rootScope : $rootScope,
                        port : $scope.port,
                        $stateParams:$stateParams,
                        row:row
                        }),

                scope : $scope
            });*/
        
        }
        else if(row.accountHeadCode=='20050017'){

            $rootScope.estTotal = 0;
            ngDialog.close();
            
                ngDialog.open({
                    template : 'tsThc',
                    scope : $scope
                }); 
                $scope.getChargesOpr(row); 
            
            
        
        }else if(row.accountHeadCode=='20050002'){
            $rootScope.estTotal = 0;
            $scope.port = angular.copy(row.portCode);
            ngDialog.close();
            ngDialog.open({
                template : 'chargesInfo1',
                scope : $scope
            });
            

            $http.post('app/disbursementinvoice/getCharges', row).success(function(response) {
                $scope.chargesList = response;
                row.portCode = $scope.port;
                $scope.test= 0;
                
                for (var i = 0; i < $scope.chargesList.length; i++) {
                    $scope.test += $scope.chargesList[i].estBcAmountTotal;
                }
                $rootScope.estTotal= $scope.test.toFixed(2);
                
            });
                  
    }
        
       // ADDED BY SUNDAR FOR ITT CHARGES (ITT Charge - Lanka CICT/SAGT)
        
        else if(row.accountHeadCode=='20050032'){

            $rootScope.estTotal = 0;
            ngDialog.close();
            
                ngDialog.open({
                    template : 'ittCharges',
                    scope : $scope
                }); 
                $scope.getChargesOpr(row); 
            
        }
        
        // END
        
        else{

            $rootScope.estTotal = 0;
            ngDialog.close();
            
            if(row.accountHeadCode != '20050003' && row.accountHeadCode=='20050001'){
                ngDialog.open({
                    template : 'chargesInfo',
                    scope : $scope
                });
                $scope.getCharges(row);
            }else if (row.accountHeadCode == '20050003' ){
                $scope.getSlotCostDtl(row);
            }
            
        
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
    
    
    $scope.allocatedchargesList = [];
    
    $scope.allocateCheck=function(row){
        

        $rootScope.estTotal = row.estAmount;
        $rootScope.estTotal=parseFloat($rootScope.estTotal).toFixed(2);
        $scope.port = angular.copy(row.portCode);
        ngDialog.close();
        ngDialog.open({
            template : 'allocatedchargesInfo',
            scope : $scope
        });
        
     
        $http.post('app/disbursementinvoice/getAllocateCharges', row).success(function(response) {
            $scope.allocatedchargesList = response;
            
        });
              

        
    }

    
    $scope.chargesList = [];
    $scope.getCharges = function(row) {
        $http.post('app/disbursementinvoice/getCharges', row).success(function(response) {
            $http.post('app/disbursementinvoice/getAmount',row).success(function(response1) {
                $scope.invList= response1.lProvisionalAllocationList;

            $scope.chargesList = response;
            $scope.boxcommission =response[0].boxcommission;
            /*for (var i = 0; i < $scope.chargesList.length; i++) {
                $rootScope.estTotal += $scope.chargesList[i].estBcAmountTotal;
            }*/
            $scope.allAmount=response1.total;
            $scope.balAmount= Number( $scope.boxcommission - response1.total);

        });    
            });
    }
    $scope.THCList=[];
    $scope.Transhipment=[];
    $scope.total='';
    $scope.getTHCother= function(row){

		let parts = row.portCode.split("-");

		let portseq = parts[0];  // "10"
		let port = parts[1];     // "CNTAO"
	
        //var portseq = row.portCode;
      	 row.portSequence=portseq;
        //var Str=row.portCode;
        //var port=Str.substring(2);
        var s=row.voyageCode;
        var vessle = s.substring(0,  s.indexOf('-'));
    var url = 'app/thcatuqr/DA1?accountCode='+row.accountHeadCode+'&voyage=' + row.voyageCode +'&vessel='+ vessle+'&port='+ port+'&portSeq='+ row.portSequence ;
    $http.get(url).success(function(data) {
            $scope.invList=data.voyageList;   
            $scope.THCList =data.lThcAtUqrBean[0];
            $scope.total=data.total;
            $scope.allAmount=data.amount;
            $scope.balAmount=Number(data.total-data.amount);
        
    });
    }
    $scope.getTHC= function(row){
        var portseq = row.portCode;
        row.portSequence=portseq.substring(0,1);
        var Str=row.portCode;
        var port=Str.substring(2);
        var s=row.voyageCode;
        var vessle = s.substring(0,  s.indexOf('-'));

    var url = 'app/thcatuqr/DA1?accountCode='+row.accountHeadCode+'&voyage=' + row.voyageCode +'&vessel=' + vessle+'&port='+ port+'&portSeq='+ row.portSequence ;
    $http.get(url).success(function(data) {
            $scope.invList=data.voyageList;   
            $scope.THCList =data.lThcAtUqrBean[0];
            $scope.Transhipment=data.lThcAtUqrBean[1];
            $scope.total=data.total;
            $scope.allAmount=data.amount;
            $scope.balAmount=Number(data.total-data.amount);
        
    });
    }
  
    $scope.head='';
    $scope.chargesOprList = [];
    $scope.details = {

            voyageCode : '',
            portCode : '',
            accountHeadCode : '',
            expenseTypeOpr :''
            
    }   
    $scope.balAmount='';
    $scope.getChargesOpr = function(row) {
        $scope.details.voyageCode=row.voyageCode;
        $scope.details.portCode=row.portCode;
            
            $scope.details.accountHeadCode=row.accountHeadCode;
            $http.post('app/disbursementinvoice/getCharges', $scope.details).success(function(response) {
                $http.post('app/disbursementinvoice/getAmount', $scope.details).success(function(response1) {
                    $scope.invList= response1.lProvisionalAllocationList;
                 var portCode = row.portCode.split("-");
                 var port = portCode[1];
                 var str = port;
                 $scope.port = str;
                 $scope.allAmount=response1.total;
                 $scope.test= 0;
                 $scope.chargesOprList = response;
                 for (var i = 0; i < $scope.chargesOprList.length; i++) {
                     $scope.test  +=  $scope.chargesOprList[i].totalAmount;
                 } 
                 $rootScope.estTotal= $scope.test.toFixed(2);
                 $scope.balAmount= Number($rootScope.estTotal - response1.total);
                 
                 if($scope.details.accountHeadCode == '20050032'){
                     $scope.totalitt = response[0].itttotaltues;
                 }

           });  
            }); 
            
       }   

 
    
    $scope.estimates = {

            voyageId : '',
            portCode : '',
            pod :'',
            accountHeadCode:''
    }

    
    $scope.getSlotCostDtl=function(row){
        logger.clearNew();
        $scope.estimates.voyageId=row.voyageCode;
        $scope.estimates.portCode=row.portCode;
        $scope.estimates.pod=row.portCode;
        $scope.estimates.accountHeadCode=row.accountHeadCode;
        if(row.estAmount>0){
            $http.post('app/estimates/getSlotCostDtl1',$scope.estimates).success(function(data) {

                $http.post('app/estimates/getAmount',$scope.estimates).success(function(data1) {
                    $scope.invList= data1.estimatesList;
                  $scope.allAmount=data1.amount;
                $scope.balAmount=Number(data.slotCostDtlList-data1.amount);
                    $scope.slotCostDtlList = data.slotCostDtlList; 
                    $scope.slotCostDtlObj=data.slotCostDtl;
                    $scope.balAmount=Number($scope.slotCostDtlObj.totalCost - data1.amount);

                    console.log("Estimate slot cost dtl");
                    console.log($scope.slotCostDtlList);
                    ngDialog.open({
                        template : 'slotCostDtl',
                        scope : $scope
                    });
                });
            });
        }else{
            logger.logErrorNew("Slot cost not found!.");
        }
        
    }
    $scope.closeDialog = function() {
        ngDialog.close();
    };

    $scope.confirmDialog = function() {
        ngDialog.close();
        $('#approveBtn').attr('disabled', true);
        $scope.purchaseInvoiceData.puchaseInvoiceDate=$('#approvedDate').val();
        $http.post('app/disbursementinvoice/approveNew', $scope.purchaseInvoiceData).success(function(data) {
      //  $http.get('app/disbursementinvoice/approve?purInvNo=' + $scope.purchaseInvoiceData.puchaseInvoiceNo + '&invoiceDate=' + $('#approvedDate').val()).success(function(data) {
            debugger;
            if (data.success) {
                $location.path("/controlscreen/voyageProvisonalAllocation");
                logger.logSuccess("Approved successfully");
                var url = 'app/disbursementinvoice/print?invoiceNo=' + data.code;
                var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                wnd.print();
                $('#approveBtn').attr('disabled', false);
            } else {
                logger.logError("Please try again later.");
                $('#approveBtn').attr('disabled', false);
            }
        });
    }

    $scope.approve = function(puchaseInvoiceNo, purchaseInvoiceDate) {
        debugger;
        /*
         * $http.get('app/disbursementinvoice/approve?purInvNo='+puchaseInvoiceNo+'&invoiceDate='+purchaseInvoiceDate).success(function(data) {
         * debugger; if(data.success){
         * 
         * var url = 'app/disbursementinvoice/print?invoiceNo=' + data.code; var
         * wnd = $window.open(url, 'Simatech',
         * 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
         * wnd.print(); logger.logSuccess("Approved successfully");
         * $location.path("/controlscreen/voyageProvisonalAllocation"); }else{
         * logger.logError("Please try again later."); }
         * 
         * }).error(function(data) { });
         */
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
        $scope.purchaseInvoiceData.puchaseInvoiceDate = today;
        
        $timeout(function() {
            $('#invoiceApprovedDate').datetimepicker({
                format : 'DD/MM/YYYY',
                pickTime : false
            });
        }, 500);
        $scope.approveVoyageProvisionalAlloc();
    }

    $scope.reject = function(puchaseInvoiceNo) {
		logger.clearNew();
        $http.get('app/disbursementinvoice/reject?purInvNo=' + puchaseInvoiceNo).success(function(data) {
            if (data.success) {
                logger.logErrorNew("Rejected successfully");
                $location.path("/controlscreen/voyageProvisonalAllocation");
            }
        }).error(function(data) {
        });
    }

    $scope.print = function(InvoiceNo) {
        var url = 'app/disbursementinvoice/print?invoiceNo=' + InvoiceNo;
        var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();
    };

});

app.controller('disbursementInvoiceEditCtrlOLD', function($scope, $rootScope, sharedProperties, logger, $http, $filter, $location, $stateParams, validationService, toaster, $window, $timeout, ngDialog, $controller) {

    $scope.purchaseInvoiceData = {
        puchaseInvoiceNo : '',
        puchaseInvoiceDate : '',
        partyInvoiceNo : '',
        currency : '',
        description : '',
        remarks : '',
        supplier : '',
        partyInvoiceDate : '',
        exchangeRate : '',
        bcAmount : '',
        purchaseOrderNo : '',
        dueDate : '',
        isDueDate : false,
        company : '',
        tcAmount : '',
        balanceAmount : 0,
        shortProvision : false,
        excessProvision : false,
        purchaseInvoiceDetail : [],
        isPartial : '' //,
        // tradeFlag : true
    };
    $scope.purchaseInvoiceDataDft = {
        puchaseInvoiceNo : '',
        puchaseInvoiceDate : '',
        partyInvoiceNo : '',
        currency : '',
        description : '',
        remarks : '',
        supplier : '',
        partyInvoiceDate : '',
        exchangeRate : '',
        bcAmount : '',
        purchaseOrderNo : '',
        dueDate : '',
        isDueDate : false,
        company : '',
        tcAmount : '',
        balanceAmount : 0,
        shortProvision : false,
        excessProvision : false,
        purchaseInvoiceDetail : [],
        isPartial : '',
    };
    $scope.isMultiDueDate = false;
    $scope.accountListData = [];
    $scope.subAccountListData = [];
    $scope.companyList = [];
    $scope.supplierList = [];
    $scope.purchaseOrderList = [];
    $scope.currencyList = [];
    $scope.supplierCur = [];
    $scope.purchaseCur = [];
    $scope.isEdit = false;
    $scope.isOnChange = false;
    $scope.exchangeRateDraft = "";
    $scope.supplierDraft = "";
    $scope.currencyDraft = "";
    $scope.fromCurrencyDraft = "";
    $scope.toCurrencyDraft = "";

    // code added for attribute listing
    $scope.voyageList = [];
    $scope.vesselList = [];
    $scope.portList = [];
    $scope.voyageListNew = [];

    $('#pi_date').datetimepicker({
        minDate : "01/01/2016",
        format : 'DD/MM/YYYY',
        pickTime : false
    });
    $('#party_date').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    });
    $('#du_date').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    });

    $scope.getCurrentDate = function() {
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
        $scope.purchaseInvoiceData.puchaseInvoiceDate = today;
        $scope.purchaseInvoiceData.partyInvoiceDate = today;
        $scope.purchaseInvoiceData.dueDate = today;
    }
    $scope.getCurrentDate();

    /**
     * load Detail Table
     */
    $scope.loadTable = function() {
        var table = {};
        table = {
            siNo : 1,
            subGrpCode : '',
            accountHeadCode : '',
            subAccountCode : '',
            currency : '',
            exchangeRate : '',
            bcAmount : '',
            tcAmount : '',
            voyageCode : '',
            vesselCode : '',
            portCode : '',
            sysBcAmount : 0,
            portChargeStatus:false,
            estAmount : 0,
            status : 'A',
            allocType : false,
            subAcctList : [],
            subAcctDisable : true,
            draft : ''
        };

        $scope.purchaseInvoiceData.purchaseInvoiceDetail.push(table);

    }

    $scope.loadTable();

    $scope.addRow = function(purchaseInvoiceDetail) {
        var len = purchaseInvoiceDetail.length;
        var table = {
            siNo : 1,
            subGrpCode : '',
            accountHeadCode : '',
            subAccountCode : '',
            currency : '',
            exchangeRate : '',
            bcAmount : '',
            tcAmount : '',
            voyageCode : '',
            vesselCode : '',
            portCode : '',
            sysBcAmount : 0,
            portChargeStatus:false,
            estAmount : 0,
            status : 'A',
            allocType : false,
            subAcctList : [],
            subAcctDisable : true,
            draft : ''
        };
        table.siNo = len + 1;
        purchaseInvoiceDetail.push(table);

    };
    
$scope.allocatedchargesList = [];
    
    $scope.allocateCheck=function(row){
        $rootScope.estTotal = row.estAmount;
        $rootScope.estTotal=parseFloat($rootScope.estTotal).toFixed(2);
        $scope.port = angular.copy(row.portCode);
        ngDialog.close();
        ngDialog.open({
            template : 'allocatedchargesInfo',
            scope : $scope
        });
        
        $http.post('app/disbursementinvoice/getAllocateCharges', row).success(function(response) {
            $scope.allocatedchargesList = response;
            
        });
                
    }
    
       $scope.closeDialog = function() {
        ngDialog.close();
    };

    $scope.removeRow = function(purchaseInvoiceDetail) {
        $scope.tablerow = [];
        angular.forEach(purchaseInvoiceDetail, function(row, index) {
            var check = row.select;
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            }
        });
        $scope.purchaseInvoiceData.purchaseInvoiceDetail = $scope.tablerow;
        $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
    };
   
    $scope.$watch('purchaseInvoiceData.supplier', function(newValue, oldValue) {
        if (!$scope.edit) {
            if (newValue != '' && newValue != undefined) {
                debugger;
                if ($scope.supplierDraft == newValue) {
                    $scope.purchaseInvoiceData.exchangeRate = $scope.exchangeRateDraft;
                    $scope.purchaseInvoiceData.currency = $scope.currencyDraft;
                    /*
                     * $scope.purchaseInvoiceData.fromCurrency =
                     * $scope.fromCurrencyDraft;
                     * $scope.purchaseInvoiceData.toCurrency =
                     * $scope.toCurrencyDraft;
                     */

                    $scope.exchageratehdr(data.exchangeRate);
                } else {
                    $http.post('app/purchaseinvoice/getSupplierCur', newValue).success(function(datas) {
                        $scope.supplierCur = datas;
                        $scope.purchaseInvoiceData.currency = $scope.supplierCur[0].currency;
                        /*$http.get('app/commonUtility/getDefaultExchangeRate?currencyCode=' + $scope.purchaseInvoiceData.currency).success(function(data) {
                            $scope.purchaseInvoiceData.exchangeRate = data;
                        }).error(function(data) {
                        });*/
						$http.get('app/commonUtility/getDatebasedExchangeRate?currencyCode=' + $scope.purchaseInvoiceData.currency + '&invoicedate=' + $scope.purchaseInvoiceData.puchaseInvoiceDate).success(function(data) {
							$scope.purchaseInvoiceData.exchangeRate = data;
						}).error(function(data) {
						});
                    }).error(function(datas) {
                        logger.logError("Error Please Try Again");
                    });
                }
            } else {
                $scope.supplierCur = [];
                $scope.purchaseInvoiceData.currency = '';
                $scope.purchaseInvoiceData.exchangeRate = '';
            }
        }
    });

    $scope.$watch('purchaseInvoiceData.company', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/generalinvoice/getCompanyCurrency?CompanyCode=' + newValue).success(function(datas) {
                $scope.companyCurrency = datas.CurrencyCode;
            }).error(function(datas) {
            });
        }
    });

    /**
     * Drop Down Functionality
     */

    $scope.getDropdownvalue = function() {
        $scope.approveList = [];
        var data = {};
        data["id"] = 'P';
        data["text"] = 'Partial Allocate';
        $scope.approveList.push(data);
        var data = {};
        data["id"] = 'A';
        data["text"] = 'Allocate';
        $scope.approveList.push(data);

        $http.get('app/usermaster/getCompanyList?formCode=' + $('#form_code_id').val()).success(function(datas) {
            $scope.companyList = datas;
            console.log("Kathir Check Data")
            console.log(datas);
            var foundItemDest = $filter('filter')($scope.companyList, {
                baseCompany : 1
            })[0];
            $scope.purchaseInvoiceData.company = foundItemDest.id;
        }).error(function(datas) {
        });

        $http.get('app/purchaseinvoice/getSupplierList').success(function(datas) {
            $scope.supplierList = datas;
        }).error(function(datas) {
        });

        $http.get('app/purchaseinvoice/getPurchaseNo').success(function(datas) {
            $scope.purchaseOrderList = datas;
        }).error(function(datas) {
        });

        $http.get('app/purchaseinvoice/getAccountList').success(function(datas) {
            $scope.accountList = datas;
            $scope.accountListData.push($scope.accountList);

        }).error(function(datas) {
        });

        $http.get('app/purchaseinvoice/getCurrencyList').success(function(datas) {
            $scope.currencyList = datas;
        }).error(function(datas) {
        });
        
        $http.get('app/disbursementinvoice/getSmileCcgSeviceVoyagesList').success(function(datas) {
            $scope.voyageListNew = datas;
        }).error(function(datas) {
        });

        // code added for attribute dropdown list

     /*   $http.get('app/commonUtility/getVoyageListStack').success(function(datas) {
            $scope.voyageList = datas;
        }).error(function(datas) {
        });*/

    };

    $scope.getDropdownvalue();

    /**
     * Calculation BC, TC and Total Amount on header
     */

    // BC to TC Amt on header
    $scope.amountCalculation = function(bcamount) {
        // $scope.purchaseInvoiceData.exchangeRate =
        // ($scope.purchaseInvoiceData.tcAmount/((isNaN(parseFloat(localAmount,
        // 10))?0:localAmount))).toFixed(3);

        if (bcamount != undefined) {
            // $scope.purchaseInvoiceData.bcAmount =
            // Math.floor(((isNaN(parseFloat(USDAmount, 10))?0:USDAmount) /
            // parseFloat($scope.purchaseInvoiceData.exchangeRate))*100)/100;
            if ($scope.purchaseInvoiceData.tcAmount != 0 && $scope.purchaseInvoiceData.tcAmount != "" && $scope.purchaseInvoiceData.tcAmount != undefined) {
                $scope.purchaseInvoiceData.exchangeRate = ($scope.purchaseInvoiceData.tcAmount / parseFloat(bcamount)).toFixed(4);
            } else if ($scope.purchaseInvoiceData.exchangeRate != 0 && $scope.purchaseInvoiceData.exchangeRate != "" && $scope.purchaseInvoiceData.exchangeRate != undefined) {
                var bcAmt = (parseFloat(bcamount) * $scope.purchaseInvoiceData.exchangeRate);
                $scope.purchaseInvoiceData.tcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            } else {
                $scope.purchaseInvoiceData.exchangeRate = 1.0;
                var bcAmt = (parseFloat(bcamount) * $scope.purchaseInvoiceData.exchangeRate);
                $scope.purchaseInvoiceData.tcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            }
        } else {
            $scope.purchaseInvoiceData.tcAmount = 0;
        }

        /*
         * if(bcamount>0){ if($scope.purchaseInvoiceData.exchangeRate!=0 &&
         * $scope.purchaseInvoiceData.exchangeRate!=""){
         * $scope.purchaseInvoiceData.exchangeRate
         * =($scope.purchaseInvoiceData.tcAmount/parseFloat(bcamount)).toFixed(3);
         * }if($scope.purchaseInvoiceData.tcAmount==0){
         * $scope.purchaseInvoiceData.exchangeRate=1;
         * $scope.purchaseInvoiceData.tcAmount = (parseFloat(bcamount) *
         * $scope.purchaseInvoiceData.exchangeRate); } else{
         * $scope.purchaseInvoiceData.exchangeRate=1.0;
         * $scope.purchaseInvoiceData.exchangeRate =
         * ($scope.purchaseInvoiceData.tcAmount/parseFloat(bcamount)).toFixed(3); }
         * }else{ //do nothing here... }
         */
    }

    // TC to BC Amt on header
    $scope.amountLocalCalculation = function(tcAmount) {
        debugger;
        if (tcAmount != undefined) {
            // $scope.purchaseInvoiceData.bcAmount =
            // Math.floor(((isNaN(parseFloat(USDAmount, 10))?0:USDAmount) /
            // parseFloat($scope.purchaseInvoiceData.exchangeRate))*100)/100;
            if ($scope.purchaseInvoiceData.exchangeRate != 0 && $scope.purchaseInvoiceData.exchangeRate != "") {
                var bcAmt = (parseFloat(tcAmount) / $scope.purchaseInvoiceData.exchangeRate);
                $scope.purchaseInvoiceData.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            } else {
                $scope.purchaseInvoiceData.exchangeRate = 1.0;
                var bcAmt = (parseFloat(tcAmount) / $scope.purchaseInvoiceData.exchangeRate);
                $scope.purchaseInvoiceData.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            }
        } else {
            $scope.purchaseInvoiceData.bcAmount = 0;
        }
    }
    $scope.checkIsNaN = function(value) {
        if (isNaN(value))
            value = 0

        return value;
    }

    /**
     * amount calculation on detail table
     */

    // BC to TC, exgRate on detail
    $scope.amountCalculationBCTable = function(bcAmount, index, row) {
        // row.exchangeRate =
        // Math.floor((parseFloat(row.tcAmount)/parseFloat(bcamount,
        // 10))*100)/100;
        // $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);

        if (bcAmount != undefined) {
            // $scope.purchaseInvoiceData.bcAmount =
            // Math.floor(((isNaN(parseFloat(USDAmount, 10))?0:USDAmount) /
            // parseFloat($scope.purchaseInvoiceData.exchangeRate))*100)/100;
            if (row.tcAmount != 0 && row.tcAmount != "" && row.tcAmount != undefined) {
                row.exchangeRate = (row.tcAmount / parseFloat(bcAmount)).toFixed(4);

                $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
            } else if (row.exchangeRate != 0 && row.exchangeRate != "" && row.exchangeRate != undefined) {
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

        /*
         * if(bcAmount>0){ if(row.exchangeRate!=0 && row.exchangeRate!=""){
         * row.exchangeRate =(row.tcAmount/parseFloat(bcAmount)).toFixed(3);
         * 
         * $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
         * }if(row.tcAmount==0){ row.exchangeRate=1; row.tcAmount =
         * (parseFloat(bcAmount) * row.exchangeRate);
         * $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail); }
         * else{ row.exchangeRate = 1.0; row.exchangeRate =
         * (row.tcAmount/parseFloat(bcAmount)).toFixed(3);
         * $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail); }
         * }else{ //do nothing here... }
         */
    }

    // tc to bc amt on detail
    $scope.amountCalculationTCTable = function(tcAmount, index, row) {
        // row.bcAmount = Math.floor((parseFloat(tcamount, 10) /
        // parseFloat(row.exchangeRate))*100)/100
        // $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);

        if (row.exchangeRate != 0 && row.exchangeRate != "") {
            var bcAmt = (parseFloat(tcAmount) / row.exchangeRate);
            row.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
            if (row.estAmount >= row.bcAmount) {
                row.balanceAmount = (row.estAmount - row.bcAmount).toFixed(2);
            } else {
                row.balanceAmount = 0;
                /*
                 * logger.logError(row.bcAmount +": Approved amount shold be
                 * less than or equal to Estimates amount!"); row.balanceAmount
                 * =0; row.bcAmount=0; row.tcAmount=0;
                 */
            }
        } else {
            row.exchangeRate = 1.0;
            var bcAmt = (parseFloat(tcAmount) / row.exchangeRate);
            row.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
        }
    }

    $scope.amountCalculationexchange = function(exchagerate, index, row) {
		logger.clearNew();
        if (exchagerate > 0) {
            if (parseFloat(exchagerate) < row.fromCurrency || parseFloat(exchagerate) > row.toCurrency) {
                logger.logErrorNew("Row " + row.siNo + " : Please Enter Exchange Rate Between " + row.fromCurrency + " and " + row.toCurrency);
                row.exchangeRate = 0;
            } else {
                if (isNaN(parseFloat(row.tcAmount, 10))) {
                    if (isNaN(parseFloat(row.bcAmount, 10))) {
                        var bcAmt = ((isNaN(parseFloat(row.tcAmount, 10)) ? 0 : row.tcAmount) / parseFloat(exchagerate));
                        var tcAmt = ((isNaN(parseFloat(row.bcAmount, 10)) ? 0 : row.bcAmount) * parseFloat(exchagerate));

                        row.bcAmount = parseFloat(bcAmt).toFixed(2);
                        row.tcAmount = parseFloat(tcAmt).toFixed(2);
                    } else {
                        var tcAmt = ((isNaN(parseFloat(row.bcAmount, 10)) ? 0 : row.bcAmount) * parseFloat(exchagerate));
                        row.tcAmount = parseFloat(tcAmt).toFixed(2);
                    }
                } else {
                    var bcAmt = ((isNaN(parseFloat(row.tcAmount, 10)) ? 0 : row.tcAmount) / parseFloat(exchagerate));
                    row.bcAmount = parseFloat(bcAmt).toFixed(2);
                }

                $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
            }

        } else {
            row.bcAmount = 0;
            $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
        }
    }

    $scope.calculateTotalAmount = function(purchanceInvoiceDetail) {
        var totalBCAmount = 0.0, totalTCAmount = 0.0, totalLocalAmount = 0.0;
        angular.forEach(purchanceInvoiceDetail, function(row, index) {
			
            if(row.bcAmount != "" && row.bcAmount != '' && row.bcAmount != undefined && row.bcAmount != null){
                totalBCAmount = totalBCAmount + parseFloat(row.bcAmount);
				totalLocalAmount = totalLocalAmount + parseFloat(row.localAmt);
            }
            
            if(row.tcAmount != "" && row.tcAmount != '' && row.tcAmount != undefined && row.tcAmount != null){
                totalTCAmount = totalTCAmount + parseFloat(row.tcAmount);
            }
        });
        $scope.totalTCAmount = totalTCAmount.toFixed(2);
        $scope.totalBCAmount = totalBCAmount.toFixed(2);
		$scope.totalLocalAmount = totalLocalAmount.toFixed(2);
    };

    $scope.$watch('purchaseInvoiceData.currency', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            // get exchange rate for currency
            /*
             * if($scope.supplierDraft == $scope.purchaseInvoiceData.supplier &&
             * $scope.currencyDraft == newValue){
             * $scope.purchaseInvoiceData.exchangeRate=$scope.exchangeRateDraft;
             * //$scope.purchaseInvoiceData.fromCurrency=$scope.fromCurrencyDraft;
             * //$scope.purchaseInvoiceData.toCurrency=$scope.toCurrencyDraft;
             * $scope.purchaseInvoiceData.currency=$scope.currencyDraft;
             * 
             * $scope.exchageratehdr(data.exchangeRate); }else{
             */
            $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode=' + newValue).success(function(data) {
                if (data.success) {

                    $scope.purchaseInvoiceData.fromCurrency = data.fromCurrency;
                    $scope.purchaseInvoiceData.toCurrency = data.toCurrency;

                    if ($scope.supplierDraft == $scope.purchaseInvoiceData.supplier && $scope.currencyDraft == newValue) {
                        $scope.purchaseInvoiceData.exchangeRate = $scope.exchangeRateDraft;
                        $scope.exchageratehdr($scope.purchaseInvoiceData.exchangeRate);
                    } else {
                        $scope.purchaseInvoiceData.exchangeRate = data.exchangeRate;
                        $scope.exchageratehdr(data.exchangeRate);
                    }

                } else {
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate = '';
                }
            }).error(function(data) {
            });
            /* } */
            
			$http.get('app/commonUtility/getDatebasedExchangeRate?currencyCode=' + $scope.purchaseInvoiceData.currency + '&invoicedate=' + $scope.purchaseInvoiceData.puchaseInvoiceDate).success(function(data) {
				$scope.purchaseInvoiceData.exchangeRate = data;
			}).error(function(data) {
			});

        }
    });

    $scope.exchageratehdr = function(excahgerate) {
		logger.clearNew();
        debugger;
        if (excahgerate > 0) {
            if (parseFloat(excahgerate) < $scope.purchaseInvoiceData.fromCurrency || parseFloat(excahgerate) > $scope.purchaseInvoiceData.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.purchaseInvoiceData.fromCurrency + " and " + $scope.purchaseInvoiceData.toCurrency);
                $scope.purchaseInvoiceData.exchangeRate = 0;
            } else {
                if (isNaN(parseFloat($scope.purchaseInvoiceData.tcAmount, 10))) {
                    if (isNaN(parseFloat($scope.purchaseInvoiceData.bcAmount, 10))) {
                        var bcAmt = ((isNaN(parseFloat($scope.purchaseInvoiceData.tcAmount, 10)) ? 0 : $scope.purchaseInvoiceData.tcAmount) / parseFloat(excahgerate));
                        var tcAmt = ((isNaN(parseFloat($scope.purchaseInvoiceData.bcAmount, 10)) ? 0 : $scope.purchaseInvoiceData.bcAmount) * parseFloat(excahgerate));

                        $scope.purchaseInvoiceData.tcAmount = parseFloat(tcAmt).toFixed(2);
                        $scope.purchaseInvoiceData.bcAmount = parseFloat(bcAmt).toFixed(2);
                    } else {
                        var tcAmt = ((isNaN(parseFloat($scope.purchaseInvoiceData.bcAmount, 10)) ? 0 : $scope.purchaseInvoiceData.bcAmount) * parseFloat(excahgerate));
                        $scope.purchaseInvoiceData.tcAmount = parseFloat(tcAmt).toFixed(2);
                    }
                } else {
                    var bcAmt = ((isNaN(parseFloat($scope.purchaseInvoiceData.tcAmount, 10)) ? 0 : $scope.purchaseInvoiceData.tcAmount) / parseFloat(excahgerate));
                    $scope.purchaseInvoiceData.bcAmount = parseFloat(bcAmt).toFixed(2);
                }
            }
        } else {
            excahgerate = 0;
            if (parseFloat(excahgerate) < $scope.purchaseInvoiceData.fromCurrency || parseFloat(excahgerate) > $scope.purchaseInvoiceData.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.purchaseInvoiceData.fromCurrency + " and " + $scope.purchaseInvoiceData.toCurrency);
                excahgerate = 0;
            } else {
                $scope.purchaseInvoiceData.bcAmount = parseFloat(0).toFixed(2);
            }
        }
    }

    $scope.logValidExgRateErrorMessage = "";

    $scope.validateExchangeRate = function(purchaseInvoiceData) {
        debugger;
        var HdrLogErrMessage = "", DtlLogErrMessage = "", loggerMsg = "", isFlag = true;
        if (parseFloat(purchaseInvoiceData.exchangeRate) < purchaseInvoiceData.fromCurrency || parseFloat(purchaseInvoiceData.exchangeRate) > purchaseInvoiceData.toCurrency) {
            HdrLogErrMessage = "Header: Please Enter Exchange Rate Between " + purchaseInvoiceData.fromCurrency + " and " + purchaseInvoiceData.toCurrency + "<br><br>";
            purchaseInvoiceData.exchangeRate = 0;
            isFlag = false;

        }
        var pinLength = purchaseInvoiceData.purchaseInvoiceDetail.length;
        if (pinLength > 0) {
            angular.forEach(purchaseInvoiceData.purchaseInvoiceDetail, function(row, index) {

                if (parseFloat(row.exchangeRate) < row.fromCurrency || parseFloat(row.exchangeRate) > row.toCurrency) {
                    if (DtlLogErrMessage == "") {
                        DtlLogErrMessage = "Row " + row.siNo + " : Please Enter Exchange Rate Between " + row.fromCurrency + " and " + row.toCurrency + "<br>";

                        row.exchangeRate = 0;

                    } else {
                        DtlLogErrMessage += "Row " + row.siNo + " : Please Enter Exchange Rate Between " + row.fromCurrency + " and " + row.toCurrency;

                        row.exchangeRate = 0;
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

    var disbursementNo = $stateParams.disbursementNo;
    console.log(disbursementNo);
    debugger;
    if (disbursementNo == undefined || disbursementNo == null || disbursementNo == "") {
        logger.logError("Please try again later.");
    } else {
        debugger;
        $http.get('app/disbursementinvoice/getViewData?disbursementNo=' + disbursementNo).success(function(data) {
            debugger;
            $scope.purchaseInvoiceData = data;
            $scope.purchaseInvoiceDataDft = data;

            $scope.exchangeRateDraft = data.exchangeRate;
            $scope.supplierDraft = data.supplier;
            $scope.currencyDraft = data.currency;
            $scope.fromCurrencyDraft = data.fromCurrency;
            $scope.toCurrencyDraft = data.toCurrency;
            console.log($scope.purchaseInvoiceData);
        }).error(function(data) {
            logger.logError("Please try again later.");
        });
        $scope.cancel = function() {
            $location.path("/controlscreen/voyageProvisonalAllocation");
        };
    }

    $scope.onSubmit = function(purchaseInvoiceForm, purchaseInvoiceData) {
		logger.clearNew();
        debugger;
        console.log($scope.purchaseInvoiceData);
        $scope.purchaseInvoiceData.puchaseInvoiceDate = purchaseInvoiceData.puchaseInvoiceDate;
        $scope.purchaseInvoiceData.partyInvoiceDate = $('#party_invoice_date').val();
        $scope.purchaseInvoiceData.dueDate = $('#due_date').val();
        $scope.isSuccess = true;
        $scope.purchaseInvoiceData.shortProvision = false;
        $scope.purchaseInvoiceData.excessProvision = false;
        $scope.chkEstBcAmt = false;

        if (parseFloat($scope.purchaseInvoiceData.exchangeRate) < $scope.purchaseInvoiceData.fromCurrency || parseFloat($scope.purchaseInvoiceData.exchangeRate) > $scope.purchaseInvoiceData.toCurrency) {
            logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.purchaseInvoiceData.fromCurrency + " and " + $scope.purchaseInvoiceData.toCurrency);
        } else {
            if (new validationService().checkFormValidity(purchaseInvoiceForm)) {
                if ($scope.purchaseInvoiceData.dueDate != "" && $scope.purchaseInvoiceData.dueDate != undefined) {
                    if ((parseFloat($scope.totalBCAmount) == parseFloat($scope.purchaseInvoiceData.bcAmount))) {
                        console.log($scope.purchaseInvoiceData);

                        $http.post('app/disbursementinvoice/updateProvisionAllocDraft', $scope.purchaseInvoiceData).success(function(result) {
                            if (result.success) {
                                $location.path("/controlscreen/voyageProvisonalAllocation");
                                logger.logSuccess("Updated successfully");
                            } else {
                                logger.logErrorNew(" Unable to allocate Exist");
                            }

                        }).error(function(data) {
                            console.log(data);
                        });

                    } else {
                        logger.logErrorNew("Amount Should Be Same");
                    }
                } else {
                    logger.logErrorNew("Please choose Due Date");
                }
            } else {
                toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(purchaseInvoiceForm.$validationSummary), 5000, 'trustedHtml');
            }
        }
    };

});

app.controller('disbursementInvoiceEditCtrl', function($scope, $rootScope, sharedProperties, logger, $http, $filter, $location, $stateParams, validationService, toaster, $window, $timeout, ngDialog, $controller, FileSizeService) {
    $scope.purchaseInvoiceData = {
        puchaseInvoiceNo : '',
        puchaseInvoiceDate : '',
        partyInvoiceNo : '',
        currency : '',
        description : '',
        remarks : '',
        supplier : '',
        partyInvoiceDate : '',
        exchangeRate : '',
		localCurrencyExchangeRate : '',
        bcAmount : '',
		localAmount : '',
        purchaseOrderNo : '',
        dueDate : '',
        isDueDate : false,
        company : '',
        tcAmount : '',
        balanceAmount : 0,
        shortProvision : false,
        excessProvision : false,
        purchaseInvoiceDetail : [],
        isPartial : '',
        isFrmDraft : '',
        files:[],
        addblock :false //,
        // tradeFlag : true
    };

    $scope.purchaseInvoiceDataDft = {
        puchaseInvoiceNo : '',
        puchaseInvoiceDate : '',
        partyInvoiceNo : '',
        currency : '',
        description : '',
        remarks : '',
        supplier : '',
        partyInvoiceDate : '',
        exchangeRate : '',
        bcAmount : '',
        purchaseOrderNo : '',
        dueDate : '',
        isDueDate : false,
        company : '',
        tcAmount : '',
        balanceAmount : 0,
        shortProvision : false,
        excessProvision : false,
        purchaseInvoiceDetail : [],
        isPartial : '',
        isFrmDraft : '',
    };
    
    
    $scope.provisionalAllocation = {
            invoiceNo : '',
            voyageCode : '',
            portSeq : ''
            
        }
    
$scope.allocatedchargesList = [];
    
    $scope.allocateCheck=function(row){
        $rootScope.estTotal = row.estAmount;
        $rootScope.estTotal=parseFloat($rootScope.estTotal).toFixed(2);
        $scope.port = angular.copy(row.portCode);
        ngDialog.close();
        ngDialog.open({
            template : 'allocatedchargesInfo',
            scope : $scope
        });
        
        $http.post('app/disbursementinvoice/getAllocateCharges', row).success(function(response) {
            $scope.allocatedchargesList = response;
            
        });
                
    }
    
       $scope.closeDialog = function() {
        ngDialog.close();
    };
    
    $scope.disbursementAlloc = {
            
            portChargeList:[]    
            
    }

    $scope.isMultiDueDate = false;
    $scope.accountListData = [];
    $scope.subAccountListData = [];
    $scope.companyList = [];
    $scope.supplierList = [];
    $scope.purchaseOrderList = [];
    $scope.currencyList = [];
    $scope.supplierCur = [];
    $scope.purchaseCur = [];
    $scope.isEdit = false;
    $scope.isOnChange = false;

    // code added for attribute listing
    $scope.voyageList = [];
    $scope.vesselList = [];
    $scope.portList = [];
    $scope.voyageListNew = [];

    $('#pi_date').datetimepicker({
        minDate : "01/01/2016",
        format : 'DD/MM/YYYY',
        pickTime : false
    });
    $('#party_date').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    });
    $('#du_date').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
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
    $scope.purchaseInvoiceData.puchaseInvoiceDate = today;
    $scope.purchaseInvoiceData.partyInvoiceDate = today;
    $scope.purchaseInvoiceData.dueDate = today;

    $scope.getCurrentDate = function() {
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
        $scope.purchaseInvoiceData.puchaseInvoiceDate = today;
        $scope.purchaseInvoiceData.partyInvoiceDate = today;
        $scope.purchaseInvoiceData.dueDate = today;
    }
    $scope.getCurrentDate();

    /**
     * load Detail Table
     */
    $scope.loadTable = function() {
        var table = {};
        table = {
            siNo : 1,
            subGrpCode : '',
            accountHeadCode : '',
            subAccountCode : '',
            currency : '',
            exchangeRate : '',
            bcAmount : '',
            tcAmount : '',
            voyageCode : '',
            vesselCode : '',
            portCode : '',
            sysBcAmount : 0,
            portChargeStatus:false,
            estAmount : 0,
            status : 'A',
            allocType : false,
            isFrmDraft : '',
            subAcctList : [],
            subAcctDisable : true,
            portList : [],
            draft : ''
        };

        $scope.purchaseInvoiceData.purchaseInvoiceDetail.push(table);

    }

    $scope.loadTable();

    $scope.addRow = function(purchaseInvoiceDetail) {
        var len = purchaseInvoiceDetail.length;
        var table = {
            siNo : 1,
            subGrpCode : '',
            accountHeadCode : '',
            subAccountCode : '',
            currency : '',
            exchangeRate : '',
            bcAmount : '',
            tcAmount : '',
            voyageCode : '',
            vesselCode : '',
            portCode : '',
            sysBcAmount : 0,
            portChargeStatus:false,
            estAmount : 0,
            status : 'A',
            allocType : false,
            isFrmDraft : '',
            subAcctList : [],
            subAcctDisable : true,
            portList : [],
            draft : ''
        };
        table.siNo = len + 1;
        purchaseInvoiceDetail.push(table);

    };

    $scope.removeRow = function(purchaseInvoiceDetail) {
        $scope.tablerow = [];
        angular.forEach(purchaseInvoiceDetail, function(row, index) {
            var check = row.select;
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            }
        });
        $scope.purchaseInvoiceData.purchaseInvoiceDetail = $scope.tablerow;

    };
    
    
    $scope.$watch('purchaseInvoiceData.puchaseInvoiceDate', function(value, oldValue) {
		logger.clearNew();
        if (value != '' && value != undefined) {
            var res = value.split("/");
            if ($scope.purchaseInvoiceData.company != null && $scope.purchaseInvoiceData.company != '' && $scope.purchaseInvoiceData.company != undefined) {
                $http.get('app/cashbankreceipt/getloggedcompany1?closingDate=' + $scope.purchaseInvoiceData.puchaseInvoiceDate + "&company=" + $scope.purchaseInvoiceData.company).success(function(datas) {
                    if (datas) {
                        var res = $scope.purchaseInvoiceData.puchaseInvoiceDate.split("/");
                        logger.logErrorNew("Account closed for year" + '\n' + res[2]);
                        $scope.purchaseInvoiceData.puchaseInvoiceDate = today;
                    } else {
                        var resd = $scope.purchaseInvoiceData.puchaseInvoiceDate;
                        var res = $scope.purchaseInvoiceData.puchaseInvoiceDate.split("/");
                        var year = (new Date).getFullYear();
                        if (res[2] > year) {
                            logger.logErrorNew("System will not allow to post future year of entry" + '\n' + resd + ". Please select current year's date.");
                            $scope.purchaseInvoiceData.puchaseInvoiceDate = today;
                        }
                    }
                })
            } else {
                $http.get('app/cashbankreceipt/getloggedcompany?closingDate=' + value).success(function(datas) {
                    if (datas) {
                        logger.logErrorNew("Account closed for year" + '\n' + res[2]);
                        $scope.purchaseInvoiceData.puchaseInvoiceDate = today;
                    }
                })
            }
        }
    });
    
    $scope.check=function(row){
        if(row.accountHeadCode=='20050004'){

         /*   var str =row.portCode;
            var s=str.substring(2); */
            
            let parts = row.portCode.split("-");

			let portseq = parts[0];  // "10"
			let s = parts[1];  
       /*if(s=='PSA'){ ngDialog.close();
            ngDialog.open({
                template : 'THC',
                scope : $scope
            });
            $scope.getTHC(row);
        }
       else {*/
            if(s=='CNTAO' || s=='CNTAO' || s=='CNSHA' || s=='CNNSA' || s=='CNNGB' || s=='CNDCB' || s=='CNXMN' || s=='CNSHK' || s=='THLCH'){ ngDialog.close();
            ngDialog.open({
                template : 'THCOtherTerminal',
                scope : $scope
            });
            $scope.getTHCother(row);
        }
       else {
           ngDialog.close();
       ngDialog.open({
           template : 'THCOther',
           scope : $scope
       });
       $scope.getTHCother(row);
       }
    /*}*/
        
        }
        else if(row.accountHeadCode=='20050005'){

            ngDialog.close();
            $scope.port =row.portCode;
            
            var str =row.voyageCode;
            var res = str.split("-");
            $scope.vesselcode=res[0];
            
            $scope.disbursementAccount.filePath = "filePath/PortTariffDetails-" + row.voyageCode + ".xls";
			$scope.disbursementAccount.fileName = "PortTariffDetails-" + row.voyageCode + ".xls";
            
            var url = 'app/portTariffDetails/portTariffExcelExportDA?voyage=' + row.voyageCode +'&vessel=' + $scope.vesselcode +'&port=' + row.portCode;
            $http.get(url).success(function(data) {
                if (data.success == true) {
                    //$('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/PortTariffDetails.xls" download="PortTariffDetails.xls"></a>');
                    
                   // $('#portexportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/PortTariffDetails.xls" download="PortTariffDetails.xls"></a>');
                    $("#tbPortExcelExport").bind('click', function() {
                     });
                     $('#tbPortExcelExport').simulateClick('click');
                     
                     logger.logSuccess("Port Tariff Details Exported successfully!");
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
            
            
            
       // $scope.expense=row.expense;
          /*  ngDialog.open({
                template : 'porttariff123',
                controller : $controller('PortTariffDetailAddCtrl',{
                    $scope : $scope,
                        $http : $http,
                        ngDialog : ngDialog,
                        logger : logger,
                        sharedProperties : sharedProperties,
                        toaster : toaster,
                        $rootScope : $rootScope,
                        port : $scope.port,
                        $stateParams:$stateParams,
                        row:row
                        }),

                scope : $scope
            });*/
        
        }
        else if(row.accountHeadCode=='20050017'){

            $rootScope.estTotal = 0;
            ngDialog.close();
            
                ngDialog.open({
                    template : 'tsThc',
                    scope : $scope
                }); 
                $scope.getChargesOpr(row); 
            
            
        
        }else if(row.accountHeadCode=='20050002'){
            $rootScope.estTotal = 0;
            $scope.port = angular.copy(row.portCode);
            ngDialog.close();
            ngDialog.open({
                template : 'chargesInfo1',
                scope : $scope
            });
            

            $http.post('app/disbursementinvoice/getCharges', row).success(function(response) {
                $scope.chargesList = response;
                row.portCode = $scope.port;
                
                $scope.test= 0;
                
                for (var i = 0; i < $scope.chargesList.length; i++) {
                    $scope.test += $scope.chargesList[i].estBcAmountTotal;
                }
                
                $rootScope.estTotal= $scope.test.toFixed(2);
                
            });
                  
    }
        
       // ADDED BY SUNDAR FOR ITT CHARGES (ITT Charge - Lanka CICT/SAGT)
        
        else if(row.accountHeadCode=='20050032'){

            $rootScope.estTotal = 0;
            ngDialog.close();
            
                ngDialog.open({
                    template : 'ittCharges',
                    scope : $scope
                }); 
                $scope.getChargesOpr(row); 
            
        }
        
        // END
        
        else{

            $rootScope.estTotal = 0;
            ngDialog.close();
            
            if(row.accountHeadCode != '20050003'  && row.accountHeadCode=='20050001'){
                ngDialog.open({
                    template : 'chargesInfo',
                    scope : $scope
                });
                $scope.getCharges(row);
            }else if (row.accountHeadCode == '20050003' ){
                $scope.getSlotCostDtl(row);
            }
            
        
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
    
    $scope.chargesList = [];
    $scope.getCharges1 = function(row) {
        $http.post('app/disbursementinvoice/getCharges', row).success(function(response) {
            $scope.chargesList = response;
            row.portCode = $scope.port;
            $scope.test= 0;
            for (var i = 0; i < $scope.chargesList.length; i++) {
                $scope.test += $scope.chargesList[i].estBcAmountTotal;
            }
            
            $rootScope.estTotal= $scope.test.toFixed(2);
            
        });
    }
    $scope.chargesList = [];
    $scope.getCharges = function(row) {
        $http.post('app/disbursementinvoice/getCharges', row).success(function(response) {
            $http.post('app/disbursementinvoice/getAmount',row).success(function(response1) {
                $scope.invList= response1.lProvisionalAllocationList;

            $scope.chargesList = response;
            $scope.boxcommission =response[0].boxcommission;
            /*for (var i = 0; i < $scope.chargesList.length; i++) {
                $rootScope.estTotal += $scope.chargesList[i].estBcAmountTotal;
            }*/
            $scope.allAmount=response1.total;
            $scope.balAmount= Number( $scope.boxcommission - response1.total);

        });    
            });
    }
    $scope.THCList=[];
    $scope.Transhipment=[];
    $scope.total='';
    $scope.getTHCother= function(row){
       let parts = row.portCode.split("-");

		let portseq = parts[0];  // "10"
		let port = parts[1];     // "CNTAO"
	
        //var portseq = row.portCode;
      	 row.portSequence=portseq;
        //var Str=row.portCode;
        //var port=Str.substring(2);
        var s=row.voyageCode;
        var vessle = s.substring(0,  s.indexOf('-'));
    var url = 'app/thcatuqr/DA1?accountCode='+row.accountHeadCode+'&voyage=' + row.voyageCode +'&vessel='+ vessle+'&port='+ port+'&portSeq='+ row.portSequence ;
    $http.get(url).success(function(data) {
            $scope.invList=data.voyageList;   
            $scope.THCList =data.lThcAtUqrBean[0];
            $scope.total=data.total;
            $scope.allAmount=data.amount;
            $scope.balAmount=Number(data.total-data.amount);
        
    });
    }
    $scope.getTHC= function(row){
        var portseq = row.portCode;
        row.portSequence=portseq.substring(0,1);
        var Str=row.portCode;
        var port=Str.substring(2);
        var s=row.voyageCode;
        var vessle = s.substring(0,  s.indexOf('-'));

    var url = 'app/thcatuqr/DA1?accountCode='+row.accountHeadCode+'&voyage=' + row.voyageCode +'&vessel=' + vessle+'&port='+ port+'&portSeq='+ row.portSequence ;
    $http.get(url).success(function(data) {
            $scope.invList=data.voyageList;   
            $scope.THCList =data.lThcAtUqrBean[0];
            $scope.Transhipment=data.lThcAtUqrBean[1];
            $scope.total=data.total;
            $scope.allAmount=data.amount;
            $scope.balAmount=Number(data.total-data.amount);
        
    });
    }
  
    $scope.head='';
    $scope.chargesOprList = [];
    $scope.details = {

            voyageCode : '',
            portCode : '',
            accountHeadCode : '',
            expenseTypeOpr :''
            
    }   
    $scope.balAmount='';
    $scope.getChargesOpr = function(row) {
        $scope.details.voyageCode=row.voyageCode;
        $scope.details.portCode=row.portCode;
            
            $scope.details.accountHeadCode=row.accountHeadCode;
            $http.post('app/disbursementinvoice/getCharges', $scope.details).success(function(response) {
                $http.post('app/disbursementinvoice/getAmount', $scope.details).success(function(response1) {
                    $scope.invList= response1.lProvisionalAllocationList;
                 var portCode = row.portCode.split("-");
                 var port = portCode[1];
                 var str = port;
                 $scope.port = str;
                 $scope.allAmount=response1.total;
                 $scope.test= 0;
                 $scope.chargesOprList = response;
                 for (var i = 0; i < $scope.chargesOprList.length; i++) {
                     $scope.test += $scope.chargesOprList[i].totalAmount;
                 } 
                 $rootScope.estTotal= $scope.test.toFixed(2);
                 $scope.balAmount= Number($rootScope.estTotal - response1.total);
                 
                 if($scope.details.accountHeadCode == '20050032'){
                     $scope.totalitt = response[0].itttotaltues;
                 }

           });  
            }); 
            
       }   

    $scope.closeDialog = function() {
        ngDialog.close();
    };
    
    $scope.estimates = {

            voyageId : '',
            portCode : '',
            pod :'',
            accountHeadCode:''
    }

    
    $scope.getSlotCostDtl=function(row){
        logger.clearNew();
        $scope.estimates.voyageId=row.voyageCode;
        $scope.estimates.portCode=row.portCode;
        $scope.estimates.pod=row.portCode;
        $scope.estimates.accountHeadCode=row.accountHeadCode;
        if(row.estAmount>0){
            $http.post('app/estimates/getSlotCostDtl1',$scope.estimates).success(function(data) {

                $http.post('app/estimates/getAmount',$scope.estimates).success(function(data1) {
                    $scope.invList= data1.estimatesList;
                  $scope.allAmount=data1.amount;
                $scope.balAmount=Number(data.slotCostDtlList-data1.amount);
                    $scope.slotCostDtlList = data.slotCostDtlList; 
                    $scope.slotCostDtlObj=data.slotCostDtl;
                    $scope.balAmount=Number($scope.slotCostDtlObj.totalCost - data1.amount);

                    console.log("Estimate slot cost dtl");
                    console.log($scope.slotCostDtlList);
                    ngDialog.open({
                        template : 'slotCostDtl',
                        scope : $scope
                    });
                });
            });
        }else{
            logger.logErrorNew("Slot cost not found!.");
        }
        
    }
    
    
    $scope.chargesInfo1 = function(row,trIndex) {
        ngDialog.close();
        
        if(row.accountHeadCode == '20050005'){
            $scope.chargesOprInfo(row,trIndex);
        }
      
    };
    
    $scope.chargesOprAgencyInfo = function(row,trIndex) {
        ngDialog.close();
        
        if(row.accountHeadCode == '20050001'){
            $scope.chargesOprAgencyInfo1(row,trIndex);
        }
      
    };
    
    $scope.chargesOprOtherInfo = function(row,trIndex) {
        ngDialog.close();
        
        if(row.accountHeadCode == '20050002'){
            $scope.chargesOprOtherInfo1(row,trIndex);
        }
      
    };
    
    $scope.chargesOprTHCInfo = function(row,trIndex) {
        ngDialog.close();
        
        if(row.accountHeadCode == '20050004'){
            $scope.chargesOprTHCInfo1(row,trIndex);
        }
      
    };
    
    $scope.chargesOprTSTHCInfo = function(row,trIndex) {
        ngDialog.close();
        
        if(row.accountHeadCode == '20050017'){
            $scope.chargesOprTSTHCInfo1(row,trIndex);
        }
      
    };
    
    
    $scope.estimateRowSelected=0;
    $scope.chargesOprInfo = function(row,trIndex) {
    //    $rootScope.estTotal = 0;
        ngDialog.close();
        
        $scope.disbursementAlloc.portChargeList=row.portChargeList;
      //  if(true){
            
            ngDialog.open({
                scope : $scope,
                template : 'views/finance/invoice/purchaseinvoice/DisbursementAccountingEstimateSplit',
                controller : $controller('DisbursementAccountingEstimateSplitCtrl1', {
                    $scope : $scope,
                    purchaseObject : $scope.purchaseInvoiceData
                }),
                className : 'ngdialog-theme-plain',
                showClose : false,
                closeByDocument : false,
                closeByEscape : true
              
            });
            
            $scope.estimateRowSelected=trIndex;
            $scope.calculateEstPopup(row.portChargeList);
        //}
    };
      
    
    $scope.estimateRowSelectedAgency=0;
    $scope.chargesOprAgencyInfo1 = function(row,trIndex) {
    //    $rootScope.estTotal = 0;
        ngDialog.close();
        
        
      //  if(true){
        $scope.disbursementAlloc.agencyChargeList=row.agencyChargeList;
            
            ngDialog.open({
                scope : $scope,
                template : 'views/finance/invoice/purchaseinvoice/DisbursementAccountingEstimateSplitAgency',
                controller : $controller('DisbursementAccountingEstimateSplitCtrl1', {
                    $scope : $scope,
                    purchaseObject : $scope.purchaseInvoiceData
                }),
                className : 'ngdialog-theme-plain',
                showClose : false,
                closeByDocument : false,
                closeByEscape : true
              
            });
            $scope.estimateRowSelectedAgency=trIndex;
            $scope.calculateEstPopupAgency(row.agencyChargeList);
        //}
    };
    
    $scope.estimateRowSelectedOther=0;
    $scope.chargesOprOtherInfo1 = function(row,trIndex) {
    //    $rootScope.estTotal = 0;
        ngDialog.close();
        
        
      //  if(true){
        $scope.disbursementAlloc.otherChargeList=row.otherChargeList;
            
            ngDialog.open({
                scope : $scope,
                template : 'views/finance/invoice/purchaseinvoice/DisbursementAccountingEstimateSplitOtherExp',
                controller : $controller('DisbursementAccountingEstimateSplitCtrl1', {
                    $scope : $scope,
                    purchaseObject : $scope.purchaseInvoiceData
                }),
                className : 'ngdialog-theme-plain',
                showClose : false,
                closeByDocument : false,
                closeByEscape : true
              
            });
            $scope.estimateRowSelectedOther=trIndex;
            $scope.calculateEstPopupOther(row.otherChargeList);
        //}
    };
    
    
    $scope.estimateRowSelectedTHC=0;
    $scope.chargesOprTHCInfo1 = function(row,trIndex) {
    //    $rootScope.estTotal = 0;
        ngDialog.close();
        
        
      //  if(true){
        $scope.disbursementAlloc.thcChargeList=row.thcChargeList;
            
            ngDialog.open({
                scope : $scope,
                template : 'views/finance/invoice/purchaseinvoice/DisbursementAccountingEstimateSplitTHCExp',
                controller : $controller('DisbursementAccountingEstimateSplitCtrl1', {
                    $scope : $scope,
                    purchaseObject : $scope.purchaseInvoiceData
                }),
                className : 'ngdialog-theme-plain',
                showClose : false,
                closeByDocument : false,
                closeByEscape : true
              
            });
            $scope.estimateRowSelectedTHC=trIndex;
            $scope.calculateEstPopupTHC(row.thcChargeList);
        //}
    };
    
    $scope.estimateRowSelectedTSTHC=0;
    $scope.chargesOprTSTHCInfo1 = function(row,trIndex) {
        ngDialog.close();
        $scope.disbursementAlloc.tsthcChargeList=row.tsthcChargeList;
            
            ngDialog.open({
                scope : $scope,
                template : 'views/finance/invoice/purchaseinvoice/DisbursementAccountingEstimateSplitTSTHCExp',
                controller : $controller('DisbursementAccountingEstimateSplitCtrl1', {
                    $scope : $scope,
                    purchaseObject : $scope.purchaseInvoiceData
                }),
                className : 'ngdialog-theme-plain',
                showClose : false,
                closeByDocument : false,
                closeByEscape : true
              
            });
            $scope.estimateRowSelectedTSTHC=trIndex;
            $scope.calculateEstPopupTSTHC(row.tsthcChargeList);
    };

        
        
          
        $scope.calculateEst2 = function(list,row1) {
            
            var estimateAct=0;
            var estimateActCorrect=0;
            angular.forEach(list, function(row, index) {
                if(row.select){
                    estimateAct=estimateAct+row.bcAmount;
                    estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                }
             });
            
            $scope.popupTotal=parseFloat(estimateAct.toFixed(2));
            
            $scope.popupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));


            if(estimateAct != undefined && estimateAct != '')
                row1.estAmount=parseFloat(estimateAct.toFixed(2));
            
            if(estimateActCorrect != undefined && estimateActCorrect != '')
                row1.sysBcAmount=parseFloat(estimateActCorrect.toFixed(2));
            
            row1.portChargeList=list;
            
            ngDialog.close();
            
        };
        
 $scope.agencycalculateEst2 = function(list,row1) {
            
            var estimateAct=0;
            
            var estimateActCorrect=0;
            
            angular.forEach(list, function(row, index) {
                if(row.select){
                    estimateAct=estimateAct+row.bcAmount;
                    
                    estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                }
             });
            
            
            $scope.agencypopupTotal=parseFloat(estimateAct.toFixed(2));
            $scope.agencypopupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));

            if(estimateAct != undefined && estimateAct != '' )
                row1.estAmount=parseFloat(estimateAct.toFixed(2));
            
            if(estimateActCorrect != undefined && estimateActCorrect != '')
                row1.sysBcAmount=parseFloat(estimateActCorrect.toFixed(2));
            
            row1.agencyChargeList=list;
            
            ngDialog.close();
            
        };
        
 $scope.othercalculateEst2 = function(list,row1) {
            
            var estimateAct=0;
            
            var estimateActCorrect=0;
            
            angular.forEach(list, function(row, index) {
                if(row.select){
                    estimateAct=estimateAct+row.bcAmount;
                    
                    estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                }
             });
            
            
            $scope.otherpopupTotal=parseFloat(estimateAct.toFixed(2));
            $scope.otherpopupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));

            if(estimateAct != undefined && estimateAct != '' )
                row1.estAmount=parseFloat(estimateAct.toFixed(2));
            
            if(estimateActCorrect != undefined && estimateActCorrect != '')
                row1.sysBcAmount=parseFloat(estimateActCorrect.toFixed(2));
            
            row1.otherChargeList=list;
            
            ngDialog.close();
            
        };
        
        
        
$scope.THCcalculateEst2 = function(list,row1) {
            
            var estimateAct=0;
            
            var estimateActCorrect=0;
            
            angular.forEach(list, function(row, index) {
                if(row.select){
                    estimateAct=estimateAct+row.bcAmount;
                    
                    estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                }
             });
            
            
            $scope.THCpopupTotal=parseFloat(estimateAct.toFixed(2));
            $scope.THCpopupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));

            if(estimateAct != undefined && estimateAct != '' )
                row1.estAmount=parseFloat(estimateAct.toFixed(2));
            
            if(estimateActCorrect != undefined && estimateActCorrect != '' )
                row1.sysBcAmount=parseFloat(estimateActCorrect.toFixed(2));
            
            row1.thcChargeList=list;
            
            ngDialog.close();
            
        };
        
        $scope.TSTHCcalculateEst2 = function(list,row1) {
            
            var estimateAct=0;
            
            var estimateActCorrect=0;
            
            angular.forEach(list, function(row, index) {
                if(row.select){
                    estimateAct=estimateAct+row.bcAmount;
                    
                    estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                }
             });
            
            
            $scope.TSTHCpopupTotal=parseFloat(estimateAct.toFixed(2));
            $scope.TSTHCpopupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));

            if(estimateAct != undefined && estimateAct != '')
                row1.estAmount=parseFloat(estimateAct.toFixed(2));
            
            if(estimateActCorrect != undefined && estimateActCorrect != '' )
                row1.sysBcAmount=parseFloat(estimateActCorrect.toFixed(2));
            
            row1.tsthcChargeList=list;
            
            ngDialog.close();
            
        };
        
        
            $scope.calculateEst = function(list) {
                
                var estimateAct=0;
                var estimateActCorrect=0;

                
                angular.forEach(list, function(row, index) {
                    if(row.select){
                        estimateAct=estimateAct+row.bcAmount;
                        estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                    }
                 });
                
                $scope.popupTotal=parseFloat(estimateAct.toFixed(2));
                $scope.popupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));
                ngDialog.close();
                
            };
            
            
          $scope.calculateEstPopup = function(list) {
                
                var estimateAct=0;
                var estimateActCorrect=0;
                
                angular.forEach(list, function(row, index) {
                    if(row.select){
                        estimateAct=estimateAct+row.bcAmount;
                        
                        estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                    }
                 });
                
                $scope.popupTotal=parseFloat(estimateAct.toFixed(2));
                
                $scope.popupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelected].estAmount = $scope.popupTotal;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelected].sysBcAmount = $scope.popupTotalCorrect;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelected].portChargeList=list;
                
            };
            
          $scope.calculateEstPopupAgency = function(list) {
                
                var estimateAct=0;
                var estimateActCorrect=0;
                
                angular.forEach(list, function(row, index) {
                    if(row.select){
                        estimateAct=estimateAct+row.bcAmount;
                        estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                    }
                 });
                
                $scope.agencypopupTotal=parseFloat(estimateAct.toFixed(2));
                $scope.agencypopupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));

                
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelectedAgency].estAmount = $scope.agencypopupTotal;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelectedAgency].sysBcAmount = $scope.agencypopupTotalCorrect;
                
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelectedAgency].agencyChargeList=list;
                
                
            };
            
 $scope.calculateEstPopupOther = function(list) {
                
                var estimateAct=0;
                var estimateActCorrect=0;
                
                angular.forEach(list, function(row, index) {
                    if(row.select){
                        estimateAct=estimateAct+row.bcAmount;
                        estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                    }
                 });
                
                $scope.otherpopupTotal=parseFloat(estimateAct.toFixed(2));
                $scope.otherpopupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));

                
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelectedOther].estAmount = $scope.otherpopupTotal;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelectedOther].sysBcAmount = $scope.otherpopupTotalCorrect;
                
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelectedOther].otherChargeList=list;
               
                
            };
            
            
 $scope.calculateEstPopupTHC = function(list) {
                
                var estimateAct=0;
                var estimateActCorrect=0;
                
                angular.forEach(list, function(row, index) {
                    if(row.select){
                        estimateAct=estimateAct+row.bcAmount;
                        estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                    }
                 });
                
                $scope.THCpopupTotal=parseFloat(estimateAct.toFixed(2));
                $scope.THCpopupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));

                
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelectedTHC].estAmount = $scope.THCpopupTotal;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelectedTHC].sysBcAmount = $scope.THCpopupTotalCorrect;
                
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelectedTHC].thcChargeList=list;
                
            };
            
   $scope.calculateEstPopupTSTHC = function(list) {
                
                var estimateAct=0;
                var estimateActCorrect=0;
                
                angular.forEach(list, function(row, index) {
                    if(row.select){
                        estimateAct=estimateAct+row.bcAmount;
                        estimateActCorrect=estimateActCorrect+row.bcAmountCorrected;
                    }
                 });
                
                $scope.TSTHCpopupTotal=parseFloat(estimateAct.toFixed(2));
                $scope.TSTHCpopupTotalCorrect=parseFloat(estimateActCorrect.toFixed(2));

                
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelectedTSTHC].estAmount = $scope.TSTHCpopupTotal;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelectedTSTHC].sysBcAmount = $scope.TSTHCpopupTotalCorrect;
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.estimateRowSelectedTSTHC].tsthcChargeList=list;
        
                
            };
            
            $scope.popupCancel = function() {
                ngDialog.close();
            };
                

    $scope.cancel = function() {
        $location.path("/controlscreen/voyageProvisonalAllocation");
    };

    $scope.$watch('purchaseInvoiceData.supplier', function(newValue, oldValue) {
        if (!$scope.edit) {
            if (newValue != '' && newValue != undefined) {
                if (newValue != $scope.supplierDraft) {
                    $http.post('app/purchaseinvoice/getSupplierCur', newValue).success(function(datas) {
                        $scope.supplierCur = datas;
                        $scope.purchaseInvoiceData.currency = $scope.supplierCur[0].currency;
                      /*  $http.get('app/commonUtility/getDefaultExchangeRate?currencyCode=' + $scope.purchaseInvoiceData.currency).success(function(data) {
                            $scope.purchaseInvoiceData.exchangeRate = data;
                        }).error(function(data) {
                        });*/
						$http.get('app/commonUtility/getDatebasedExchangeRate?currencyCode=' + $scope.purchaseInvoiceData.currency + '&invoicedate=' + $scope.purchaseInvoiceData.puchaseInvoiceDate).success(function(data) {
							$scope.purchaseInvoiceData.exchangeRate = data;
						}).error(function(data) {
						});
                    }).error(function(datas) {
                        logger.logError("Error Please Try Again");
                    });
                }
            } else {
                $scope.supplierCur = [];
                $scope.purchaseInvoiceData.currency = '';
                $scope.purchaseInvoiceData.exchangeRate = '';
            }
        }
    });

    $scope.$watch('purchaseInvoiceData.company', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/generalinvoice/getCompanyCurrency?CompanyCode=' + newValue).success(function(datas) {
                $scope.companyCurrency = datas.CurrencyCode;
            }).error(function(datas) {
            });
        }
    });
	
	$scope.$watch('purchaseInvoiceData.bcAmount', function(newValue, oldValue) {
       if (newValue != '' && newValue != undefined) {
    	   
           $scope.purchaseInvoiceData.localAmount = parseFloat(newValue * $scope.purchaseInvoiceData.localCurrencyExchangeRate).toFixed(2);

       }
   
   });

    /**
     * Drop Down Functionality
     */

    $scope.getDropdownvalue = function() {
        $scope.approveList = [];
        var data = {};
        data["id"] = 'P';
        data["text"] = 'Partial Allocate';
        $scope.approveList.push(data);
        var data = {};
        data["id"] = 'A';
        data["text"] = 'Allocate';
        $scope.approveList.push(data);

        $http.get('app/usermaster/getCompanyList?formCode=' + $('#form_code_id').val()).success(function(datas) {
            $scope.companyList = datas;
            console.log("Kathir Check Data" + $('#form_code_id').val())
            console.log(datas);
            var foundItemDest = $filter('filter')($scope.companyList, {
                baseCompany : 1
            })[0];
            $scope.purchaseInvoiceData.company = foundItemDest.id;
        }).error(function(datas) {
        });

        $http.get('app/purchaseinvoice/getSupplierList').success(function(datas) {
            $scope.supplierList = datas;
        }).error(function(datas) {
        });

        $http.get('app/purchaseinvoice/getPurchaseNo').success(function(datas) {
            $scope.purchaseOrderList = datas;
        }).error(function(datas) {
        });

        $http.get('app/purchaseinvoice/getAccountList').success(function(datas) {
            $scope.accountList = datas;
            $scope.accountListData.push($scope.accountList);

        }).error(function(datas) {
        });

        $http.get('app/purchaseinvoice/getCurrencyList').success(function(datas) {
            $scope.currencyList = datas;
        }).error(function(datas) {
        });
        
        $http.get('app/disbursementinvoice/getSmileCcgSeviceVoyagesList').success(function(datas) {
            $scope.voyageListNew = datas;
        }).error(function(datas) {
        });

        // code added for attribute dropdown list

       /* $http.get('app/commonUtility/getVoyageListStack').success(function(datas) {
            $scope.voyageList = datas;
        }).error(function(datas) {
        });*/

    };

    $scope.getDropdownvalue();

    /**
     * Calculation BC, TC and Total Amount on header
     */

    // BC to TC Amt on header
    $scope.amountCalculation = function(bcamount) {
        // $scope.purchaseInvoiceData.exchangeRate =
        // ($scope.purchaseInvoiceData.tcAmount/((isNaN(parseFloat(localAmount,
        // 10))?0:localAmount))).toFixed(3);

        if (bcamount != undefined) {
            // $scope.purchaseInvoiceData.bcAmount =
            // Math.floor(((isNaN(parseFloat(USDAmount, 10))?0:USDAmount) /
            // parseFloat($scope.purchaseInvoiceData.exchangeRate))*100)/100;
            if ($scope.purchaseInvoiceData.tcAmount != 0 && $scope.purchaseInvoiceData.tcAmount != "" && $scope.purchaseInvoiceData.tcAmount != undefined) {
                $scope.purchaseInvoiceData.exchangeRate = ($scope.purchaseInvoiceData.tcAmount / parseFloat(bcamount)).toFixed(4);
            } else if ($scope.purchaseInvoiceData.exchangeRate != 0 && $scope.purchaseInvoiceData.exchangeRate != "" && $scope.purchaseInvoiceData.exchangeRate != undefined) {
                var bcAmt = (parseFloat(bcamount) * $scope.purchaseInvoiceData.exchangeRate);
                $scope.purchaseInvoiceData.tcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            } else {
                $scope.purchaseInvoiceData.exchangeRate = 1.0;
                var bcAmt = (parseFloat(bcamount) * $scope.purchaseInvoiceData.exchangeRate);
                $scope.purchaseInvoiceData.tcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            }
        } else {
            $scope.purchaseInvoiceData.tcAmount = 0;
        }

        /*
         * if(bcamount>0){ if($scope.purchaseInvoiceData.exchangeRate!=0 &&
         * $scope.purchaseInvoiceData.exchangeRate!=""){
         * $scope.purchaseInvoiceData.exchangeRate
         * =($scope.purchaseInvoiceData.tcAmount/parseFloat(bcamount)).toFixed(3);
         * }if($scope.purchaseInvoiceData.tcAmount==0){
         * $scope.purchaseInvoiceData.exchangeRate=1;
         * $scope.purchaseInvoiceData.tcAmount = (parseFloat(bcamount) *
         * $scope.purchaseInvoiceData.exchangeRate); } else{
         * $scope.purchaseInvoiceData.exchangeRate=1.0;
         * $scope.purchaseInvoiceData.exchangeRate =
         * ($scope.purchaseInvoiceData.tcAmount/parseFloat(bcamount)).toFixed(3); }
         * }else{ //do nothing here... }
         */
    }

    // TC to BC Amt on header
    $scope.amountLocalCalculation = function(tcAmount) {
        debugger;
        if (tcAmount != undefined) {
            // $scope.purchaseInvoiceData.bcAmount =
            // Math.floor(((isNaN(parseFloat(USDAmount, 10))?0:USDAmount) /
            // parseFloat($scope.purchaseInvoiceData.exchangeRate))*100)/100;
            if ($scope.purchaseInvoiceData.exchangeRate != 0 && $scope.purchaseInvoiceData.exchangeRate != "") {
                var bcAmt = (parseFloat(tcAmount) / $scope.purchaseInvoiceData.exchangeRate);
                $scope.purchaseInvoiceData.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            } else {
                $scope.purchaseInvoiceData.exchangeRate = 1.0;
                var bcAmt = (parseFloat(tcAmount) / $scope.purchaseInvoiceData.exchangeRate);
                $scope.purchaseInvoiceData.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            }
        } else {
            $scope.purchaseInvoiceData.bcAmount = 0;
        }

    }

    $scope.checkIsNaN = function(value) {
        if (isNaN(value))
            value = 0

        return value;
    }

    /**
     * amount calculation on detail table
     */

    // BC to TC, exgRate on detail
    $scope.amountCalculationBCTable = function(bcAmount, index, row) {

        if (bcAmount != undefined) {
           
            if (row.tcAmount != 0 && row.tcAmount != "" && row.tcAmount != undefined) {
                row.exchangeRate = (row.tcAmount / parseFloat(bcAmount)).toFixed(4);

                $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
            } else if (row.exchangeRate != 0 && row.exchangeRate != "" && row.exchangeRate != undefined) {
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

    $scope.amountCalculationexchange = function(exchagerate, index, row) {
		logger.clearNew();
        if (exchagerate > 0) {
            if (parseFloat(exchagerate) < row.fromCurrency || parseFloat(exchagerate) > row.toCurrency) {
                logger.logErrorNew("Row " + row.siNo + " : Please Enter Exchange Rate Between " + row.fromCurrency + " and " + row.toCurrency);
                row.exchangeRate = 0;
            } else {
                if (isNaN(parseFloat(row.tcAmount, 10))) {
                    if (isNaN(parseFloat(row.bcAmount, 10))) {
                        var bcAmt = ((isNaN(parseFloat(row.tcAmount, 10)) ? 0 : row.tcAmount) / parseFloat(exchagerate));
                        var tcAmt = ((isNaN(parseFloat(row.bcAmount, 10)) ? 0 : row.bcAmount) * parseFloat(exchagerate));

                        row.bcAmount = parseFloat(bcAmt).toFixed(2);
                        row.tcAmount = parseFloat(tcAmt).toFixed(2);
                    } else {
                        var tcAmt = ((isNaN(parseFloat(row.bcAmount, 10)) ? 0 : row.bcAmount) * parseFloat(exchagerate));
                        row.tcAmount = parseFloat(tcAmt).toFixed(2);
                    }
                } else {
                    var bcAmt = ((isNaN(parseFloat(row.tcAmount, 10)) ? 0 : row.tcAmount) / parseFloat(exchagerate));
                    row.bcAmount = parseFloat(bcAmt).toFixed(2);
                }

                $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
            }

        } else {
            row.bcAmount = 0;
            $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
        }
    }

    $scope.calculateTotalAmount = function(purchanceInvoiceDetail) {
        var totalBCAmount = 0.0, totalTCAmount = 0.0, totalLocalAmount = 0.0;
        angular.forEach(purchanceInvoiceDetail, function(row, index) {
            
            if(row.bcAmount != "" && row.bcAmount != '' && row.bcAmount != undefined && row.bcAmount != null){
                totalBCAmount = totalBCAmount + parseFloat(row.bcAmount);
				totalLocalAmount = totalLocalAmount + parseFloat(row.localAmt);
            }
            
            if(row.tcAmount != "" && row.tcAmount != '' && row.tcAmount != undefined && row.tcAmount != null){
                totalTCAmount = totalTCAmount + parseFloat(row.tcAmount);
            }
        });
        $scope.totalTCAmount = totalTCAmount.toFixed(2);
        $scope.totalBCAmount = totalBCAmount.toFixed(2);
		$scope.totalLocalAmount = totalLocalAmount.toFixed(2);
    };

    /*
     * $scope.$watch('purchaseInvoiceData.currency', function(newValue,
     * oldValue) { if (newValue != '' && newValue != undefined) { // get
     * exchange rate for currency
     * $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode='+newValue).success(function(data){
     * if(data.success){
     * $scope.purchaseInvoiceData.exchangeRate=data.exchangeRate;
     * $scope.purchaseInvoiceData.fromCurrency=data.fromCurrency;
     * $scope.purchaseInvoiceData.toCurrency=data.toCurrency;
     * 
     * $scope.exchageratehdr(data.exchangeRate); }else{
     * $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate=''; }
     * }).error(function(data) { });
     *  } });
     */

    $scope.exchageratehdr = function(excahgerate) {
		logger.clearNew();
        debugger;
        if (excahgerate > 0) {
            if (parseFloat(excahgerate) < $scope.purchaseInvoiceData.fromCurrency || parseFloat(excahgerate) > $scope.purchaseInvoiceData.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.purchaseInvoiceData.fromCurrency + " and " + $scope.purchaseInvoiceData.toCurrency);
                $scope.purchaseInvoiceData.exchangeRate = 0;
            } else {
                if (isNaN(parseFloat($scope.purchaseInvoiceData.tcAmount, 10))) {
                    if (isNaN(parseFloat($scope.purchaseInvoiceData.bcAmount, 10))) {
                        var bcAmt = ((isNaN(parseFloat($scope.purchaseInvoiceData.tcAmount, 10)) ? 0 : $scope.purchaseInvoiceData.tcAmount) / parseFloat(excahgerate));
                        var tcAmt = ((isNaN(parseFloat($scope.purchaseInvoiceData.bcAmount, 10)) ? 0 : $scope.purchaseInvoiceData.bcAmount) * parseFloat(excahgerate));

                        $scope.purchaseInvoiceData.tcAmount = parseFloat(tcAmt).toFixed(2);
                        $scope.purchaseInvoiceData.bcAmount = parseFloat(bcAmt).toFixed(2);
                    } else {
                        var tcAmt = ((isNaN(parseFloat($scope.purchaseInvoiceData.bcAmount, 10)) ? 0 : $scope.purchaseInvoiceData.bcAmount) * parseFloat(excahgerate));
                        $scope.purchaseInvoiceData.tcAmount = parseFloat(tcAmt).toFixed(2);
                    }
                } else {
                    var bcAmt = ((isNaN(parseFloat($scope.purchaseInvoiceData.tcAmount, 10)) ? 0 : $scope.purchaseInvoiceData.tcAmount) / parseFloat(excahgerate));
                    $scope.purchaseInvoiceData.bcAmount = parseFloat(bcAmt).toFixed(2);
                }
            }
        } else {
            excahgerate = 0;
            if (parseFloat(excahgerate) < $scope.purchaseInvoiceData.fromCurrency || parseFloat(excahgerate) > $scope.purchaseInvoiceData.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.purchaseInvoiceData.fromCurrency + " and " + $scope.purchaseInvoiceData.toCurrency);
                excahgerate = 0;
            } else {
                $scope.purchaseInvoiceData.bcAmount = parseFloat(0).toFixed(2);
            }
        }
    }

    $scope.logValidExgRateErrorMessage = "";

    $scope.validateExchangeRate = function(purchaseInvoiceData) {
        debugger;
        var HdrLogErrMessage = "", DtlLogErrMessage = "", loggerMsg = "", isFlag = true;
        if (parseFloat(purchaseInvoiceData.exchangeRate) < purchaseInvoiceData.fromCurrency || parseFloat(purchaseInvoiceData.exchangeRate) > purchaseInvoiceData.toCurrency) {
            HdrLogErrMessage = "Header: Please Enter Exchange Rate Between " + purchaseInvoiceData.fromCurrency + " and " + purchaseInvoiceData.toCurrency + "<br><br>";
            purchaseInvoiceData.exchangeRate = 0;
            isFlag = false;

        }
        var pinLength = purchaseInvoiceData.purchaseInvoiceDetail.length;
        if (pinLength > 0) {
            angular.forEach(purchaseInvoiceData.purchaseInvoiceDetail, function(row, index) {

                if (parseFloat(row.exchangeRate) < row.fromCurrency || parseFloat(row.exchangeRate) > row.toCurrency) {
                    if (DtlLogErrMessage == "") {
                        DtlLogErrMessage = "Row " + row.siNo + " : Please Enter Exchange Rate Between " + row.fromCurrency + " and " + row.toCurrency + "<br>";

                        row.exchangeRate = 0;

                    } else {
                        DtlLogErrMessage += "Row " + row.siNo + " : Please Enter Exchange Rate Between " + row.fromCurrency + " and " + row.toCurrency;

                        row.exchangeRate = 0;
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
    /**
     * save and update functionality
     * 
     * validation submit -
     * $scope.onSubmit(purchaseInvoiceForm,purchaseInvoiceData);
     */

    $scope.onSubmitqqqq = function(purchaseInvoiceForm, purchaseInvoiceData) {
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
    /**
     * save and update functionality
     * 
     * after validation submit -
     * $scope.onSubmit(purchaseInvoiceForm,purchaseInvoiceData);
     */

    $scope.save = function() {/*
                                 * var isExgRateValid =
                                 * $scope.validateExchangeRate($scope.purchaseInvoiceData);
                                 * if(isExgRateValid){ if(!$scope.edit){
                                 * console.log($scope.purchaseInvoiceData);
                                 * if((parseFloat($scope.totalBCAmount)==parseFloat($scope.purchaseInvoiceData.bcAmount))){
                                 * 
                                 * $http.post('app/disbursementinvoice/allocateInvoice',
                                 * $scope.purchaseInvoiceData).success(function(result) {
                                 * if (result.success) {
                                 * if(!$scope.purchaseInvoiceData.shortProvision &&
                                 * !$scope.purchaseInvoiceData.excessProvision){
                                 * if(result.code!=''){ var url =
                                 * 'app/disbursementinvoice/print?invoiceNo=' +
                                 * result.code; var wnd = $window.open(url,
                                 * 'Simatech',
                                 * 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                                 * wnd.print(); }
                                 * $location.path("/controlscreen/voyageProvisonalAllocation");
                                 * logger.logSuccess("Allocated successfully");
                                 * }else{
                                 * $location.path("/controlscreen/voyageProvisonalAllocation");
                                 * logger.logSuccess("Saved successfully in
                                 * draft mode"); }
                                 *  } else { logger.logError(" Unable to
                                 * allocate Exist"); }
                                 * 
                                 * }).
                                 * 
                                 * error(function(data) { console.log(data); }); }
                                 * else logger.logError("Amount Should Be
                                 * Same"); }else{ logger.logError("Unable to
                                 * save.Please try again"); } }else{
                                 * logger.logError($scope.logValidExgRateErrorMessage); }
                                 */
    }

    $scope.showEstAmt = function(accountHeadCode, voyageCode, cmpCode) {
		logger.clearNew();
        if (accountHeadCode == '' || accountHeadCode == undefined || accountHeadCode == null) {
            logger.logErrorNew("Please select Account Name.");
        } else if (voyageCode == '' || voyageCode == undefined || voyageCode == null) {
            logger.logErrorNew("Please select Voyage.");
        } else {
            $http.post('app/disbursementinvoice/getEstAmtList?acctHdCode=' + accountHeadCode + '&voyage=' + voyageCode).success(function(data) {
                console.log(data);// lDisbursementAccountingBeanList anandh
                $scope.purchaseInvoiceDetailsOld = angular.copy($scope.purchaseInvoiceData.purchaseInvoiceDetail);
                $scope.purchaseInvoiceDetailsOld = [];
                if (data.lDisbursementAccountingBeanList.length > 0) {
                    angular.forEach($scope.purchaseInvoiceData.purchaseInvoiceDetail, function(row, index) {
                        if((row.bcAmount == 0 && row.tcAmount == 0 ) || (row.bcAmount == undefined || row.tcAmount == undefined) ||  (row.bcAmount == '' || row.tcAmount == '')){
                            //$scope.removeRow($scope.purchaseInvoiceData.purchaseInvoiceDetail);
                        }else{
                            $scope.purchaseInvoiceDetailsOld.push(row);
                        }
                        
                        if (row.accountHeadCode == accountHeadCode && row.voyageCode == voyageCode) {
                            row.select = true;
                            
                            if((row.bcAmount == 0 && row.tcAmount == 0 ) || (row.bcAmount == undefined || row.tcAmount == undefined) ||  (row.bcAmount == '' || row.tcAmount == '')){
                                $scope.removeRow($scope.purchaseInvoiceData.purchaseInvoiceDetail);
                            }
                               
                        }
                    });
                   // $scope.purchaseInvoiceData.purchaseInvoiceDetail = [];
                    
                    $scope.purchaseInvoiceDetailsOld = angular.copy($scope.purchaseInvoiceData.purchaseInvoiceDetail);

                    angular.forEach(data.lDisbursementAccountingBeanList, function(row, index) {
                        var len = $scope.purchaseInvoiceData.purchaseInvoiceDetail.length;
                        var portcode = row.portSequence + "-" + row.portCode;
                        var table = {
                            siNo : 1,
                            subGrpCode : '',
                            companyCode : cmpCode,
                            accountHeadCode : row.accountHeadCode,
                            subAccountCode : '',
                            currency : '',
                            exchangeRate : '',
                            bcAmount : '',
                            tcAmount : '',
                            voyageCode : row.voyageNo,
                            vesselCode : '',
                            portCode : portcode,
                            sysBcAmount : 0,
                            portChargeStatus:false,
                            estAmount : 0,
                            status : 'A',
                            allocType : false,
                            subAcctList : [],
                            subAcctDisable : true,
                            draft : ''
                        };
                        
                        var isAvail = 0;

                        if($scope.purchaseInvoiceDetailsOld.length > 0 ){
                               angular.forEach($scope.purchaseInvoiceDetailsOld, function(rows, indexs) {
                                   
                                   if(rows.voyageCode != row.voyageNo){
                                       isAvail = 1;
                                   }else{
                                       if(rows.portCode != portcode){
                                           isAvail = 1;
                                       }else{
                                           if (rows.accountHeadCode != row.accountHeadCode) {
                                               isAvail = 1;
                                           }
                                       }
                                      
                                   }
                               
                            }); 
                               
                               if(isAvail == 1){
                                   table.siNo = len + 1;
                                   $scope.purchaseInvoiceData.purchaseInvoiceDetail.push(table);
                               }
                               
                        }else{
                            table.siNo = len + 1;
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail.push(table);
                        }
                       
                    });
                    
                    angular.forEach($scope.purchaseInvoiceDetailsOld, function(row, index) {
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail.push(row);
                    });
                }
                else {
                    logger.logErrorNew("Estimation amount not available !..");
                }
                    

            }).error(function(data) {
                console.log(data);
            });
        }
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

    var disbursementNo = $stateParams.disbursementNo;
    console.log(disbursementNo);
    debugger;
    if (disbursementNo == undefined || disbursementNo == null || disbursementNo == "") {
        logger.logError("Please try again later.");
    } else {
        debugger;
        $http.get('app/disbursementinvoice/getViewData?disbursementNo=' + disbursementNo).success(function(data) {
            debugger;
            $scope.purchaseInvoiceData = data;
            $scope.purchaseInvoiceDataDft = data;
            
            if($scope.purchaseInvoiceData.files == null){
                $scope.purchaseInvoiceData.files = [];
            }

            angular.forEach($scope.purchaseInvoiceDataDft.purchaseInvoiceDetail, function(row, index) {
                $scope.purchaseInvoiceDataDft.purchaseInvoiceDetail[index].isFrmDraft = 'YESDRT';
            });

            $scope.exchangeRateDraft = data.exchangeRate;
            $scope.supplierDraft = data.supplier;
            $scope.currencyDraft = data.currency;
            $scope.fromCurrencyDraft = data.fromCurrency;
            $scope.toCurrencyDraft = data.toCurrency;
            console.log($scope.purchaseInvoiceData);

            $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
       
            
        }).error(function(data) {
            logger.logError("Please try again later.");
        });
        $scope.cancel = function() {
            $location.path("/controlscreen/voyageProvisonalAllocation");
        };
    }

    $scope.chargesInfo = function(row) {
        $rootScope.estTotal = 0;
        ngDialog.close();
        ngDialog.open({
            template : 'chargesInfo',
            scope : $scope
        });
        $scope.getCharges(row);
    };
    $scope.chargesList = [];
    $scope.getCharges = function(row) {
        $http.post('app/disbursementinvoice/getCharges', row).success(function(response) {
            $http.post('app/disbursementinvoice/getAmount',row).success(function(response1) {
                $scope.invList= response1.lProvisionalAllocationList;

            $scope.chargesList = response;
            $scope.boxcommission =response[0].boxcommission;
            if(row.estAmount==row.sysBcAmount){
                $scope.correctedAmt = 0; 
            }else{
                $scope.correctedAmt = row.estAmount-row.sysBcAmount;
            }
         
            $scope.allAmount=response1.total;
            $scope.balAmount= Number( $scope.boxcommission + $scope.correctedAmt - response1.total);

        });    
            });
    }

    $scope.approveVoyageProvisionalAlloc = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'approveVoyageProviAlloc',
            scope : $scope
        });
    };

    $scope.closeDialog = function() {
        ngDialog.close();
    };

    $scope.confirmDialog = function() {
        ngDialog.close();
        $('#approveBtn').attr('disabled', true);
        
   $scope.purchaseInvoiceData.puchaseInvoiceDate=$('#approvedDate').val();
        
        $http.post('app/disbursementinvoice/approveNew', $scope.purchaseInvoiceData).success(function(data) {
        
            debugger;
            if (data.success) {
                $location.path("/controlscreen/voyageProvisonalAllocation");
                logger.logSuccess("Approved successfully");
                var url = 'app/disbursementinvoice/print?invoiceNo=' + data.code;
                var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                wnd.print();
                $('#approveBtn').attr('disabled', false);
            } else {
                logger.logError("Please try again later.");
                $('#approveBtn').attr('disabled', false);
            }
        });
    }

    $scope.onSubmit = function(purchaseInvoiceForm, purchaseInvoiceData, isAproCl) {
		logger.clearNew();
        debugger;
        console.log($scope.purchaseInvoiceData);
        $scope.purchaseInvoiceData.puchaseInvoiceDate = purchaseInvoiceData.puchaseInvoiceDate;
        $scope.purchaseInvoiceData.partyInvoiceDate = $('#party_invoice_date').val();
        $scope.purchaseInvoiceData.dueDate = $('#due_date').val();
        $scope.isSuccess = true;
        $scope.purchaseInvoiceData.shortProvision = false;
        $scope.purchaseInvoiceData.excessProvision = false;
        $scope.chkEstBcAmt = false;
        if ($scope.purchaseInvoiceData.purchaseInvoiceDetail.length > 0) {

            if (parseFloat($scope.purchaseInvoiceData.exchangeRate) < $scope.purchaseInvoiceData.fromCurrency || parseFloat($scope.purchaseInvoiceData.exchangeRate) > $scope.purchaseInvoiceData.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.purchaseInvoiceData.fromCurrency + " and " + $scope.purchaseInvoiceData.toCurrency);
            } else {
                
                var alertmsg = $scope.checkValidation();
                
                if ($scope.checkundefined(alertmsg)) {
                    
                    if ($scope.purchaseInvoiceData.dueDate != "" && $scope.purchaseInvoiceData.dueDate != undefined) {
                        if ((parseFloat($scope.totalBCAmount) == parseFloat($scope.purchaseInvoiceData.bcAmount))) {
                            console.log($scope.purchaseInvoiceData);

                            $http.post('app/disbursementinvoice/updateProvisionAllocDraft', $scope.purchaseInvoiceData).success(function(result) {
                                if (result.success) {

                                    if (isAproCl == "approve") {
                                        

                                        $timeout(function() {
                                            $('#invoiceApprovedDate').datetimepicker({
                                                format : 'DD/MM/YYYY',
                                                pickTime : false
                                            });
                                        }, 500);

                                        $scope.approveVoyageProvisionalAlloc();

                                    } else {
                                        
                                        
                                     // ADDED BY SUGAND 
                                        
                                        angular.forEach($scope.files, function(files, index) {
                                            var frmData = new FormData();
                                            frmData.append("file", files);
                                            frmData.append("piano", $scope.purchaseInvoiceData.puchaseInvoiceNo);
                                            $.ajax({
                                                type : "POST",
                                                url : "app/disbursementinvoice/saveuploadfile",
                                                data : frmData,
                                                contentType : false,
                                                processData : false,
                                                success : function(result) {
                                                    //logger.logSuccess("Created successfully!");
                                                    //$location.path("/controlscreen/voyageProvisonalAllocation");
                                                }
                                            });
                                        });
                                        
                                        // END
                                        
                                        
                                        $location.path("/controlscreen/voyageProvisonalAllocation");
                                        logger.logSuccess("Updated successfully");
                                    }

                                } else {
                                    logger.logErrorNew(" Unable to allocate Exist");
                                    $('#approveBtn').attr('disabled', false);
                                }

                            }).error(function(data) {
                                console.log(data);
                                $('#approveBtn').attr('disabled', false);
                            });

                        } else {
                            logger.logErrorNew("Amount Should Be Same");
                            $('#approveBtn').attr('disabled', false);
                        }
                    } else {
                        logger.logErrorNew("Please choose Due Date");
                    }
                } else {
                  /*  toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(purchaseInvoiceForm.$validationSummary), 5000, 'trustedHtml');
                    $('#approveBtn').attr('disabled', false);*/
                    logger.logErrorNew(alertmsg);
                }
            }

        } else {
            logger.logErrorNew("Please select alteast one Detail ");
            $('#approveBtn').attr('disabled', false);
        }

    };
    
 // ADDED BY SUGAND
    
    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
        
        $timeout(function() {
            $scope.purchaseInvoiceData.addblock=false;
            }, 100);
    }
    
    
    $scope.files=[];
    $scope.adduploadfiles = function() {
		logger.clearNew();
        var obj = []
        $scope.purchaseInvoiceData.addblock=true;
        if ($scope.checkundefined($scope.excelfile)) {
            logger.logErrorNew("Please select the file");
        } else {
            obj = $filter('filter')($scope.purchaseInvoiceData.files, {
                filename : $scope.excelfile.name
            }, true);
        }

        if (obj != undefined && obj.length > 0) {
            logger.logErrorNew($scope.excelfile.name + " same file already added");
        } else {
			if(FileSizeService.isWithinMaxFileSizeLimit($scope.files, $scope.excelfile)) {
	            $scope.files.push($scope.excelfile);
	            $scope.purchaseInvoiceData.files.push({
	                filename : $scope.excelfile.name,
	                filepath : '',
	                piaNo : ''
	            });
			}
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
    
    // END

});

app.controller('tableCtrl1', function($scope, $http, $filter, logger, $stateParams) {
    $scope.purchaseInvoiceData.estAmt = 0;
    $scope.purchaseInvoiceData.estAmtDifference=0;

    for (var i = 0; i < $scope.purchaseInvoiceData.purchaseInvoiceDetail.length; i++) {
        // alert($scope.purchaseInvoiceData.purchaseInvoiceDetail[i].estAmount);
        $scope.purchaseInvoiceData.estAmt = $scope.purchaseInvoiceData.estAmt + $scope.purchaseInvoiceData.purchaseInvoiceDetail[i].estAmount;
        console.log($scope.purchaseInvoiceData.estAmt);
         
    }
    $scope.purchaseInvoiceData.estAmtDifference =  $scope.purchaseInvoiceData.estAmt - $scope.purchaseInvoiceData.bcAmount;
    

    $scope.totalEstcal = function() {
        $scope.purchaseInvoiceData.estAmt = 0;
        $scope.purchaseInvoiceData.estAmtDifference=0;
        
        for (var i = 0; i < $scope.purchaseInvoiceData.purchaseInvoiceDetail.length; i++) {
            // alert($scope.purchaseInvoiceData.purchaseInvoiceDetail[i].estAmount);
            $scope.purchaseInvoiceData.estAmt = $scope.purchaseInvoiceData.estAmt + $scope.purchaseInvoiceData.purchaseInvoiceDetail[i].estAmount;
            console.log($scope.purchaseInvoiceData.estAmt);
            
            if($scope.purchaseInvoiceData.purchaseInvoiceDetail[i].estAmount==0){
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[i].sysBcAmount=0;
            }
             
        }
        $scope.purchaseInvoiceData.estAmtDifference =  $scope.purchaseInvoiceData.estAmt - $scope.purchaseInvoiceData.bcAmount;
    
};

    
    ///
    
    
    
    $scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].portCode', function(newValue, oldValue) {
        // if($scope.purchaseInvoiceDataDft == undefined ||
        // $scope.purchaseInvoiceDataDft.purchaseInvoiceDetail[$scope.$index].isFrmDraft
        // != 'YESDRT'){
        var checkDrf = true;
        if (newValue != '' && newValue != undefined) {
          //  var isSelect = $scope.estimatePartiallAllocation();
            if (true) {
                console.log($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index]);
                $http.post('app/disbursementinvoice/getEstAmount', $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index]).success(function(data) {
                   
                    console.log("Correct Est data ...........");
                    console.log(data);
                    
                    //estimate split up 
                    
                  //  angular.forEach($scope.purchaseInvoiceData.purchaseInvoiceDetail, function(row1, index) {                    
                        
                        var expenses=  $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode;
                        var narration=  $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].narration;
                        if(expenses=='20050005' && narration!='SHORT PROVISION' && narration!='EXCESS PROVISION'){
                          
                      /*   var str = row1.portCode;
                         var res = str.split("-");
                          
                         $scope.provisionalAllocation.voyageCode= row1.voyageCode;
                         $scope.provisionalAllocation.portSeq=res[0];*/
                            
                            var str =$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode;
                            var res = str.split("-");
                             
                            $scope.provisionalAllocation.voyageCode= $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode;
                            $scope.provisionalAllocation.portSeq=res[0];
                            $scope.provisionalAllocation.invoiceNo=$scope.purchaseInvoiceData.puchaseInvoiceNo;
                         
                         $scope.splitcalculate($scope.provisionalAllocation,$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index]);
                     
                          
                      }
                        else  if(expenses=='20050001' && narration!='SHORT PROVISION' && narration!='EXCESS PROVISION'){
                            
                            /*   var str = row1.portCode;
                               var res = str.split("-");
                                
                               $scope.provisionalAllocation.voyageCode= row1.voyageCode;
                               $scope.provisionalAllocation.portSeq=res[0];*/
                                  
                                  var str =$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode;
                                  var res = str.split("-");
                                   
                                  $scope.provisionalAllocation.voyageCode= $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode;
                                  $scope.provisionalAllocation.portSeq=res[0];
                                  $scope.provisionalAllocation.invoiceNo=$scope.purchaseInvoiceData.puchaseInvoiceNo;
                               
                               $scope.splitcalculateAgency($scope.provisionalAllocation,$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index]);
                           
                                
                            }
                        
                            else  if(expenses=='20050002' && narration!='SHORT PROVISION' && narration!='EXCESS PROVISION'){
                            
                            /*   var str = row1.portCode;
                               var res = str.split("-");
                                
                               $scope.provisionalAllocation.voyageCode= row1.voyageCode;
                               $scope.provisionalAllocation.portSeq=res[0];*/
                                  
                                  var str =$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode;
                                  var res = str.split("-");
                                  $scope.provisionalAllocation.port=str;
                                  $scope.provisionalAllocation.voyageCode= $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode;
                                  $scope.provisionalAllocation.portSeq=res[0];
                                  $scope.provisionalAllocation.invoiceNo=$scope.purchaseInvoiceData.puchaseInvoiceNo;
                                  $scope.provisionalAllocation.accountHeadCode = $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode;
                               
                               $scope.splitcalculateOther($scope.provisionalAllocation,$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index]);
                           
                                
                            }
                        
                            else  if(expenses=='20050004' && narration!='SHORT PROVISION' && narration!='EXCESS PROVISION' &&
                                    ($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode.indexOf("PSA") > -1 
                                            || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode.indexOf("CNXMN") > -1
                                            || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode.indexOf("CNHUA") > -1
                                            || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode.indexOf("CNSHA") > -1
                                            || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode.indexOf("CNNGB") > -1
                                            || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode.indexOf("KRINC") > -1
                                            || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode.indexOf("KRPUS") > -1
                                            || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode.indexOf("KRKAN") > -1
                                            || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode.indexOf("CNTSN") > -1
                                            || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode.indexOf("CNTAO") > -1
                                            || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode.indexOf("CNSHK") > -1
                                            || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode.indexOf("CNXGG") > -1
                                            || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode.indexOf("CNNSA") > -1)){
                                
                               
                                
                                /*   var str = row1.portCode;
                                   var res = str.split("-");
                                    
                                   $scope.provisionalAllocation.voyageCode= row1.voyageCode;
                                   $scope.provisionalAllocation.portSeq=res[0];*/
                                      
                                      var str =$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode;
                                      var res = str.split("-");
                                      $scope.provisionalAllocation.port=str;
                                      $scope.provisionalAllocation.voyageCode= $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode;
                                      $scope.provisionalAllocation.portSeq=res[0];
                                      $scope.provisionalAllocation.invoiceNo=$scope.purchaseInvoiceData.puchaseInvoiceNo;
                                   
                                   $scope.splitcalculateTHC($scope.provisionalAllocation,$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index]);
                               
                                    
                                }
                        
                        // TS THC breakup for Jeddah port
                        
                        
                         /*   else  if(expenses=='20050017' && narration!='SHORT PROVISION' && narration!='EXCESS PROVISION' &&
                                    ($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode.indexOf("SARGT") > -1 
                                            || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode.indexOf("SASCT") > -1
                                            || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode.indexOf("NCT") > -1
                                            || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode.indexOf("SAJED") > -1
                                           )){
                             
                                      var str =$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode;
                                      var res = str.split("-");
                                      $scope.provisionalAllocation.port=str;
                                      $scope.provisionalAllocation.voyageCode= $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode;
                                      $scope.provisionalAllocation.portSeq=res[0];
                                      $scope.provisionalAllocation.invoiceNo=$scope.purchaseInvoiceData.puchaseInvoiceNo;
                                   
                                   $scope.splitcalculateTSTHC($scope.provisionalAllocation,$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index]);
                               
                                    
                                }*/
                        
                        // end TS THC breakup for Jeddah port  
                
                        else  if(expenses=='20050004' && narration!='SHORT PROVISION' && narration!='EXCESS PROVISION'){
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sysBcAmount = data.sysBcAmount;
                        } 
                         else  if(expenses=='20050003' && narration!='SHORT PROVISION' && narration!='EXCESS PROVISION'){
                             $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sysBcAmount = data.sysBcAmount;                    
                        }
                        else  if(expenses=='20050017' && narration!='SHORT PROVISION' && narration!='EXCESS PROVISION'){
                             $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sysBcAmount = data.sysBcAmount;
                         }
                        
                        var correctedEst =$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sysBcAmount;
                        
                        if(data.actualEstAmt > 0){
                            if(correctedEst == 0 || correctedEst == undefined || correctedEst == ''){
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sysBcAmount = data.actualEstAmt;
                            }
                        }
                        // ADDED BY SUGAND ELSE CONDITION
                        else{
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sysBcAmount = data.actualEstAmt;
                        }
                        
                        $scope.totalEstcal();
                        
                }).error(function(data) {
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount = 0;
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sysBcAmount = 0;
                    logger.logError("Please try again later.");
                    
                });
            }


        }

        // }
    });
    
    $scope.splitcalculate = function(provisionalAllocation,row1) {
 
        
        $http.post('app/disbursementinvoice/getDisPortCostSplit',provisionalAllocation).success(function(result1) {
            
            if(result1.lDisbursementInvoiceList.length>0  && result1.lDisbursementInvoiceList!=undefined){
                row1.portChargeStatus=true;
                }else{
                    row1.portChargeStatus=false;
                    row1.sysBcAmount=parseFloat(result1.total.toFixed(2));
                }
            
            
            
            $scope.disbursementAlloc.portChargeList=result1.lDisbursementInvoiceList; 
            
            angular.forEach($scope.disbursementAlloc.portChargeList, function(row, index) { 
                
                if(row.status=='Approved'){
                    
                    if($scope.purchaseInvoiceData.puchaseInvoiceNo.indexOf("PIA")>0){
                    if($scope.purchaseInvoiceData.puchaseInvoiceNo==row.piaNo){
                        
                    row.select=true;
                   
                    }
                    else{
                        
                    row.select=false;
                        
                    }
                }else{
                    
                    
                    row.select=false;
                    
                }
                    
                  }
                else{
                    
                    if ($scope.purchaseInvoiceData.puchaseInvoiceNo!='' && $scope.purchaseInvoiceData.puchaseInvoiceNo!=undefined ){
                        
                        if(row.draft=='D'){
                            if($scope.purchaseInvoiceData.puchaseInvoiceNo==row.piaNo){
                                row.select=true;
                                
                            } else{
                                row.status='Approved';
                                row.select=false;
                            } 
                            }else{
                                row.select=false;
                            }
                            
                    }else{
                        
                        if(row.draft=='D'){
                            if($scope.purchaseInvoiceData.puchaseInvoiceNo==row.piaNo){
                                row.select=true;
                                
                            } else{
                                row.status='Approved';
                                row.select=false;
                            } 
                            }else{
                                row.select=true;
                            }
                        
                    }
                }
                
            });
            
            if(row1.portChargeStatus){
                $scope.calculateEst2($scope.disbursementAlloc.portChargeList,row1);
            }
            
            
            
        }).error(function(data) {
            logger.logError("Please try again later.");
        }); 
        
        
    }
    
    
  $scope.splitcalculateAgency = function(provisionalAllocation,row1) {
 
        
        $http.post('app/disbursementinvoice/getDisAgencyCostSplit',provisionalAllocation).success(function(result1) {
            
            if(result1.lDisbursementInvoiceList.length>0  && result1.lDisbursementInvoiceList!=undefined){
                row1.agencyChargeStatus=true;
                }else{
                    row1.agencyChargeStatus=false;
                    row1.sysBcAmount=parseFloat(result1.total.toFixed(2));
                    
                }
            
            
            
            $scope.disbursementAlloc.agencyChargeList=result1.lDisbursementInvoiceList; 
            
            angular.forEach($scope.disbursementAlloc.agencyChargeList, function(row, index) { 
                
                if(row.status=='Approved'){
                    
                    if($scope.purchaseInvoiceData.puchaseInvoiceNo.indexOf("PIA")>0){
                    if($scope.purchaseInvoiceData.puchaseInvoiceNo==row.piaNo){
                        
                    row.select=true;
                   
                    }
                    else{
                        
                    row.select=false;
                        
                    }
                }else{
                    
                    
                    row.select=false;
                    
                }
                    
                  }
                else{
                    
                    if ($scope.purchaseInvoiceData.puchaseInvoiceNo!='' && $scope.purchaseInvoiceData.puchaseInvoiceNo!=undefined ){
                        
                        if(row.draft=='D'){
                            if($scope.purchaseInvoiceData.puchaseInvoiceNo==row.piaNo){
                                row.select=true;
                                
                            } else{
                                row.status='Approved';
                                row.select=false;
                            } 
                            }else{
                                row.select=false;
                            }
                            
                    }else{
                        
                        if(row.draft=='D'){
                            if($scope.purchaseInvoiceData.puchaseInvoiceNo==row.piaNo){
                                row.select=true;
                                
                            } else{
                                row.status='Approved';
                                row.select=false;
                            } 
                            }else{
                                row.select=true;
                            }
                        
                    }
                }
                
            });
            
            if(row1.agencyChargeStatus){
                $scope.agencycalculateEst2($scope.disbursementAlloc.agencyChargeList,row1);
            }
            
            
            
            
        }).error(function(data) {
            logger.logError("Please try again later.");
        }); 
        
        
    }
  
  $scope.splitcalculateOther = function(provisionalAllocation,row1) {
      
      $('#loading-bar-spinner').show();
      $http.post('app/disbursementinvoice/getDisOtherCostSplit',provisionalAllocation).success(function(result1) {
          $('#loading-bar-spinner').hide();
          if(result1.lDisbursementInvoiceList.length>0  && result1.lDisbursementInvoiceList!=undefined){
              row1.otherChargeStatus=true;
              }else{
                  row1.otherChargeStatus=false;
                  if(row1.estAmount>0){
                  row1.sysBcAmount=parseFloat(row1.estAmount.toFixed(2));
                  }
              }
  
          
          
          $scope.disbursementAlloc.otherChargeList=result1.lDisbursementInvoiceList; 
          
          angular.forEach($scope.disbursementAlloc.otherChargeList, function(row, index) { 
              
              if(row.bcAmountCorrected==0 && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode != "RAFA-0012" &&
                      $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode != "3-ICT"){
                  
                  row.bcAmountCorrected=row.bcAmount;
              }
              
              if($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode == "PRFCT-0021" 
                  && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode == "4-NLRTM") {
                 
             if(row.status!='Approved'){
                      
                      if($scope.purchaseInvoiceData.puchaseInvoiceNo.indexOf("PIA")>0){
                      if($scope.purchaseInvoiceData.puchaseInvoiceNo==row.piaNo){
                          
                      row.select=true;
                     
                      }
                      else{
                          
                      row.select=false;
                          
                      }
                  }else{
                      
                      
                      row.select=false;
                      
                  }
                      
                    }
                  else{
                      
                      if ($scope.purchaseInvoiceData.puchaseInvoiceNo!='' && $scope.purchaseInvoiceData.puchaseInvoiceNo!=undefined ){
                          
                          if(row.draft=='D'){
                              if($scope.purchaseInvoiceData.puchaseInvoiceNo==row.piaNo){
                                  row.select=true;
                                  
                              } else{
                                  row.status='Approved';
                                  row.select=false;
                              } 
                              }else{
                                  row.select=false;
                              }
                              
                      }else{
                          
                          if(row.draft=='D'){
                              if($scope.purchaseInvoiceData.puchaseInvoiceNo==row.piaNo){
                                  row.select=true;
                                  
                              } else{
                                  row.status='Approved';
                                  row.select=false;
                              } 
                              }else{
                                  row.select=true;
                              }
                          
                      }
                  }
                  
                  
              }else{
                  
                  if(row.status=='Approved'){
                      
                      if($scope.purchaseInvoiceData.puchaseInvoiceNo.indexOf("PIA")>0){
                      if($scope.purchaseInvoiceData.puchaseInvoiceNo==row.piaNo){
                          
                      row.select=true;
                     
                      }
                      else{
                          
                      row.select=false;
                          
                      }
                  }else{
                      
                      
                      row.select=false;
                      
                  }
                      
                    }
                  else{
                      
                      if ($scope.purchaseInvoiceData.puchaseInvoiceNo!='' && $scope.purchaseInvoiceData.puchaseInvoiceNo!=undefined ){
                          
                          if(row.draft=='D'){
                              if($scope.purchaseInvoiceData.puchaseInvoiceNo==row.piaNo){
                                  row.select=true;
                                  
                              } else{
                                  row.status='Approved';
                                  row.select=false;
                              } 
                              }else{
                                  row.select=false;
                              }
                              
                      }else{
                          
                          if(row.draft=='D'){
                              if($scope.purchaseInvoiceData.puchaseInvoiceNo==row.piaNo){
                                  row.select=true;
                                  
                              } else{
                                  row.status='Approved';
                                  row.select=false;
                              } 
                              }else{
                                  row.select=true;
                              }
                          
                      }
                  }  
                  
              }
              
              
              
          });
          
          
          $scope.othercalculateEst2($scope.disbursementAlloc.otherChargeList,row1);
          
          
      }).error(function(data) {
          logger.logError("Please try again later.");
      }); 
      
      
  }
    
  
  //PSA thc
  
  $scope.splitcalculateTHC = function(provisionalAllocation,row1) {
      
      
      $http.post('app/disbursementinvoice/getDisTHCCostSplit',provisionalAllocation).success(function(result1) {
          
          if(result1.lDisbursementInvoiceList.length>0  && result1.lDisbursementInvoiceList!=undefined){
              row1.THCChargeStatus=true;
              }else{
                  row1.THCChargeStatus=false; 
                  row1.sysBcAmount=parseFloat(row1.estAmount.toFixed(2));
              }
          
          
          
          $scope.disbursementAlloc.thcChargeList=result1.lDisbursementInvoiceList; 
          
          angular.forEach($scope.disbursementAlloc.thcChargeList, function(row, index) { 
              
              if(row.status=='Approved'){
                  
                  if($scope.purchaseInvoiceData.puchaseInvoiceNo.indexOf("PIA")>0){
                  if($scope.purchaseInvoiceData.puchaseInvoiceNo==row.piaNo){
                      
                  row.select=true;
                 
                  }
                  else{
                      
                  row.select=false;
                      
                  }
              }else{
                  
                  
                  row.select=false;
                  
              }
                  
                }
              else{
                  
                  if ($scope.purchaseInvoiceData.puchaseInvoiceNo!='' && $scope.purchaseInvoiceData.puchaseInvoiceNo!=undefined ){
                      
                      if(row.draft=='D'){
                          if($scope.purchaseInvoiceData.puchaseInvoiceNo==row.piaNo){
                              row.select=true;
                              
                          } else{
                              row.status='Approved';
                              row.select=false;
                          } 
                          }else{
                              row.select=false;
                          }
                          
                  }else{
                      
                      if(row.draft=='D'){
                          if($scope.purchaseInvoiceData.puchaseInvoiceNo==row.piaNo){
                              row.select=true;
                              
                          } else{
                              row.status='Approved';
                              row.select=false;
                          } 
                          }else{
                              row.select=true;
                          }
                      
                  }
              }
              
          });
          
          
          $scope.THCcalculateEst2($scope.disbursementAlloc.thcChargeList,row1);
          
          
      }).error(function(data) {
          logger.logError("Please try again later.");
      }); 
      
      
  }
 
  // TS THC Jedahh
  
  $scope.splitcalculateTSTHC = function(provisionalAllocation,row1) {
      
      
      $http.post('app/disbursementinvoice/getDisTSTHCCostSplit',provisionalAllocation).success(function(result1) {
          
          if(result1.lDisbursementInvoiceList.length>0  && result1.lDisbursementInvoiceList!=undefined){
              row1.TSTHCChargeStatus=true;
              }else{
                  row1.TSTHCChargeStatus=false; 
                  row1.sysBcAmount=parseFloat(row1.estAmount.toFixed(2));
              }
          
          
          
          $scope.disbursementAlloc.tsthcChargeList=result1.lDisbursementInvoiceList; 
          
          angular.forEach($scope.disbursementAlloc.tsthcChargeList, function(row, index) { 
              
              if(row.status=='Approved'){
                  
                  if($scope.purchaseInvoiceData.puchaseInvoiceNo.indexOf("PIA")>0){
                  if($scope.purchaseInvoiceData.puchaseInvoiceNo==row.piaNo){
                      
                  row.select=true;
                 
                  }
                  else{
                      
                  row.select=false;
                      
                  }
              }else{
                  
                  
                  row.select=false;
                  
              }
                  
                }
              else{
                  
                  if ($scope.purchaseInvoiceData.puchaseInvoiceNo!='' && $scope.purchaseInvoiceData.puchaseInvoiceNo!=undefined ){
                      
                      if(row.draft=='D'){
                          if($scope.purchaseInvoiceData.puchaseInvoiceNo==row.piaNo){
                              row.select=true;
                              
                          } else{
                              row.status='Approved';
                              row.select=false;
                          } 
                          }else{
                              row.select=false;
                          }
                          
                  }else{
                      
                      if(row.draft=='D'){
                          if($scope.purchaseInvoiceData.puchaseInvoiceNo==row.piaNo){
                              row.select=true;
                              
                          } else{
                              row.status='Approved';
                              row.select=false;
                          } 
                          }else{
                              row.select=true;
                          }
                      
                  }
              }
              
          });
          
          
          $scope.TSTHCcalculateEst2($scope.disbursementAlloc.tsthcChargeList,row1);
          
          
      }).error(function(data) {
          logger.logError("Please try again later.");
      }); 
      
      
  }
    
});

app.controller('tableCtrl', function($scope, $http, $filter, logger, $stateParams) {
    
    $scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].companyCode', function(newValue, oldValue) {
        $http.get('app/commonUtility/voyageListByCompany?company='+newValue).success(function(datas) {
            $scope.voyageList = datas;
        }).error(function(datas) {
        });
    });
    
    $scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].accountHeadCode', function(newValue, oldValue) {
        

        if (newValue != '' && newValue != undefined) {
            if (newValue == '10080001') {
                $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR').success(function(datas) {
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctList = datas;
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctDisable = false;
                }).error(function(datas) {
                });
            } else if (newValue == '10090004') {
                $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR').success(function(datas) {
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctList = datas;
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctDisable = false;
                }).error(function(datas) {
                });
            } else if (newValue == '20020002') {
                // $scope.freightView = true;
                $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR').success(function(datas) {
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctList = datas;
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctDisable = false;
                }).error(function(datas) {
                });
            } 
            
            else if (newValue == '20020006') {
                // $scope.freightView = true;
                $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR1').success(function(datas) {
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctList = datas;
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctDisable = false;
                }).error(function(datas) {
                });
            }
            else if (newValue == '20010001' || newValue == '10090017' || newValue == '10040004'|| newValue == '20050015') {
                $http.get('app/commonUtility/getonlySupplier').success(function(datas) {
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctList = datas;
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctDisable = false;
                }).error(function(datas) {
                });
            } else if (newValue == '10070002' || newValue == '10120001' || newValue == '10070004') {
                $http.get('app/commonUtility/getSubAccountCodeListTradeCreditors').success(function(datas) {
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctList = datas;
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctDisable = false;
                }).error(function(datas) {
                });

            } else if (newValue == '10070001') {
                $http.get("app/commonUtility/getStaffListForAdvances?companyCode="+$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode).success(function(datas) {
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctList = datas;
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctDisable = false;
                }).error(function(datas) {
                });
            } else if (newValue == '20010004') {
                $http.get('app/commonUtility/getJvPartnerAccount').success(function(datas) {
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctList = datas;
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctDisable = false;
                }).error(function(datas) {
                });
            } else if (newValue == '20010002') {
                $http.get('app/commonUtility/getAgentList').success(function(datas) {
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctList = datas;
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctDisable = false;
                }).error(function(datas) {
                });
            } else if (newValue == '40070011') {
                $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR').success(function(datas) {
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctList = datas;
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctDisable = false;
                }).error(function(datas) {
                });
            }
            else if (newValue == '10050001' || newValue == '10050002') {
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctDisable=false;

                $http.get('app/commonUtility/getVessel').success(function(datas) {

                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctList = datas;
                }).error(function(datas) {
                });
            }
            else {
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctList = [];
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].subAcctDisable = true;
            }
			
        }

    });
    
    
    $scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].subAccountCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            if($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode == '20010001' || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='10090017'||
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='10120001' || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='10070004' ||
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='10070002' ||$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='20010004' ||
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='20010002' ||$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='20050015' ||
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=='10040004'){
                $http.get('app/commonUtility/getSupplierCurrency?supplierCode='+newValue).success(function(data) {
                    if(data.success){
                        
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].currency=data.currencyCode;
                        if(data.isAgent =='Y' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].companyCode =='C0001')
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isCurrencyBlocked=true;
                        else
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].currency=data.currencyCode;
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isCurrencyBlocked=false;
                    }else{
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isCurrencyBlocked=false;
                    }
                }).error(function(data) {
                });
            }else{
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isCurrencyBlocked=false;
            }
        }else{
            
        }
    });

    /* Voyage On Change............... */
    $scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].voyageCode', function(newValue, oldValue) {
        if ($scope.purchaseInvoiceDataDft == undefined || $scope.purchaseInvoiceDataDft.purchaseInvoiceDetail[$scope.$index].isFrmDraft != 'YESDRT') {
            if (newValue != '' && newValue != undefined) {
                debugger;
                var checkDrf = true;
                if ($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode != "" && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode != undefined) {

                    // if($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode
                    // == '50070007'){
                    var isSelect = $scope.estimatePartiallAllocation();
                    if (!isSelect) {
                        console.log($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index]);
                        $http.post('app/disbursementinvoice/getEstAmount', $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index]).success(function(data) {
                            console.log(data);
                            debugger;
                            if (data.estAmount != 0) {
                                if (checkDrf) {
                                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount = data.estAmount;
                                }
                            } else {
                                if (data.isApproved != 'N') {
                                    if (checkDrf) {
                                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount = data.estAmount;
                                    }
                                    if (data.actualEstAmt == 0) {
                                        if ($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode == '20050001' || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode == '20050002' || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode == '20050003' || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode == '20050004' || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode == '20050005' ||  $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode == '20050026' || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode == '20050017') {
                                           // logger.logError("Estimation amount not available !..");
                                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount = 0;
                                             $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sysBcAmount = 0;
                                        }

                                    } else {
                                       // logger.logError("Estimation already allocated !..");
                                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount = 0;
                                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sysBcAmount = 0;
                                    }
                                  
                                } else {
                                    //logger.logError("Estimation not approved for this port !..");
                                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount = 0;
                                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sysBcAmount = 0;
                                }

                                // $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount=0.0;
                            }

                        }).error(function(data) {
                            logger.logError("Please try again later.");
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount = 0;
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sysBcAmount = 0;
                        });
                    }
                    // }else{
                    $http.post('app/estimates/port', newValue).success(function(result) {
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portList = result;
                    }).error(function(data) {
                        logger.logError("Please try again later.");
                    });

					// Locked Voyage _ Entries <$500
					$http.get('app/weekReport/checkPendingWPRClosed?voyageId='+$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode).success(function(data) {
						$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].pendingWPRClosed = data;
					}).error(function(data) { });
								
                    // }
                } else {
                    logger.logError("Please select Account Name.");
                }

            } else {
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portList = [];
            }

        } else {
            if (newValue != '' && newValue != undefined) {
                $http.post('app/estimates/port', newValue).success(function(result) {
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portList = result;
                }).error(function(data) {
                    logger.logError("Please try again later.");
                });
            }
        }
    });

    $scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].currency', function(newValue, oldValue) {
        if ($scope.purchaseInvoiceDataDft == undefined || $scope.purchaseInvoiceDataDft.purchaseInvoiceDetail[$scope.$index].isFrmDraft != 'YESDRT') {
            if (newValue != '' && newValue != undefined) {
                // get exchange rate for currency
                /* $http.get('app/commonUtility/getDefaultExchangeRate?currencyCode='+newValue).success(function(data) */
                $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode=' + newValue).success(function(data) {
                    if (data.success) {
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].fromCurrency = data.fromCurrency;
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].toCurrency = data.toCurrency;
                        
                        $http.get('app/commonUtility/getDatebasedExchangeRate?currencyCode=' + newValue + '&invoicedate=' + $scope.purchaseInvoiceData.puchaseInvoiceDate).success(function(data) {
							$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate = data;
						}).error(function(data) {
						});
                        
                        $scope.amountCalculationexchange(data.exchangeRate, [ $scope.$index ], $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index]);
                    } else {
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate = '';
                    }
                }).error(function(data) {
                });
            }

        }
    });

    $scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].portCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            console.log("Second call Correctde Est.......... ");
            for (var i = 0; i < $scope.purchaseInvoiceData.purchaseInvoiceDetail.length; i++) {
               // alert($scope.purchaseInvoiceData.purchaseInvoiceDetail[i].estAmount);
                $scope.purchaseInvoiceData.estAmt = 0;
                $scope.purchaseInvoiceData.estAmt = $scope.purchaseInvoiceData.estAmt + $scope.purchaseInvoiceData.purchaseInvoiceDetail[i].estAmount;

            }
        }
    });
	

	$scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].bcAmount', function(newValue, oldValue) {
	    debugger;
	    console.log($scope.purchaseInvoiceData.purchaseInvoiceDetail)
		$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].localAmt=parseFloat(newValue * $scope.purchaseInvoiceData.localCurrencyExchangeRate).toFixed(2);
	    $scope.calculateTotalAmount($scope.purchaseInvoiceData.purchaseInvoiceDetail);
	});

    $scope.clearPartiallAllocation = function(indx) {

        indx++;
        // alert(indx);
        for (var i = indx; i < $scope.purchaseInvoiceData.purchaseInvoiceDetail.length; i++) {
            // alert(i);
            $scope.purchaseInvoiceData.purchaseInvoiceDetail[i].estAmount = 0;
            $scope.purchaseInvoiceData.purchaseInvoiceDetail[i].sysBcAmount = 0;
            $scope.purchaseInvoiceData.purchaseInvoiceDetail[i].tcAmount = 0;
            $scope.purchaseInvoiceData.purchaseInvoiceDetail[i].bcAmount = 0;
            $scope.purchaseInvoiceData.purchaseInvoiceDetail[i].balanceAmount = 0;
        }
    }

    $scope.estimatePartiallAllocation = function() {
        if ($scope.purchaseInvoiceDataDft == undefined || $scope.purchaseInvoiceDataDft.purchaseInvoiceDetail[$scope.$index].isFrmDraft != 'YESDRT') {
            debugger;
            var isSelect = false, first = true, first1 = false;
            var estAmt = $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount;
            for (var i = 0; i < $scope.purchaseInvoiceData.purchaseInvoiceDetail.length; i++) {

                /*
                 * if($scope.$index==i &&
                 * $scope.purchaseInvoiceData.purchaseInvoiceDetail[i].status=='A' &&
                 * !first1){
                 * if($scope.purchaseInvoiceData.purchaseInvoiceDetail[i].balanceAmount!=''){
                 * 
                 * estAmt
                 * =parseFloat($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].balanceAmount);
                 *  } first1=true; $scope.clearPartiallAllocation((i++));
                 * isSelect=true; break; }
                 */
                if ($scope.$index != i && $scope.purchaseInvoiceData.purchaseInvoiceDetail[i].accountHeadCode == $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode && $scope.purchaseInvoiceData.purchaseInvoiceDetail[i].portCode == $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode && $scope.purchaseInvoiceData.purchaseInvoiceDetail[i].voyageCode == $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode) {
                    if ($scope.purchaseInvoiceData.purchaseInvoiceDetail[i].status == 'P') {
                        if ($scope.purchaseInvoiceData.purchaseInvoiceDetail[i].balanceAmount != '') {
                            if (first) {
                                estAmt = parseFloat($scope.purchaseInvoiceData.purchaseInvoiceDetail[i].balanceAmount);
                                first = false;
                            }
                            if (estAmt > parseFloat($scope.purchaseInvoiceData.purchaseInvoiceDetail[i].balanceAmount)) {
                                estAmt = parseFloat($scope.purchaseInvoiceData.purchaseInvoiceDetail[i].balanceAmount);
                            }
                        }
                        isSelect = true;
                    } else {
                        estAmt = 0;
                        break;
                    }
                }
            }
            if (isSelect) {
                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount = estAmt;
            }
            return isSelect;

        }
    }
    /*
     * $scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].status',
     * function(newValue, oldValue) { if (newValue != '' && newValue !=
     * undefined) { var isSelect=$scope.estimatePartiallAllocation(); } });
     */

    $scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].portCode', function(newValue, oldValue) {
		logger.clearNew();
        // if($scope.purchaseInvoiceDataDft == undefined ||
        // $scope.purchaseInvoiceDataDft.purchaseInvoiceDetail[$scope.$index].isFrmDraft
        // != 'YESDRT'){
        var checkDrf = true;
        if (newValue != '' && newValue != undefined) {
            var isSelect = $scope.estimatePartiallAllocation();
            if (!isSelect) {
                console.log($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index]);
                $http.post('app/disbursementinvoice/getEstAmount', $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index]).success(function(data) {
                    console.log(data);
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount = 0;
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isJVPRFlag = data.isJVPRFlag;
                   // $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sysBcAmount = 0;
                    debugger;
                    if (data.estAmount != 0) {
                        if (checkDrf) {
                            
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount = data.estAmount;
                            
                            if($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sysBcAmount == 0 || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sysBcAmount == '' 
                                || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sysBcAmount == undefined){
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sysBcAmount = data.estAmount; 
                            } 
                           
                        }
                    } else {
                        if (data.isApproved != 'N') {

                            if (data.actualEstAmt == 0) {
                                if ($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode == '20050001' || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode == '20050002' || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode == '20050003' || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode == '20050004' || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode == '20050005' || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode == '20050026' || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode == '20050017' || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode == '20050031' || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode == '10090030') {
                                    logger.logErrorNew("Estimation amount not available !..");
                                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount = 0;
                                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sysBcAmount = 0;
                                }

                            } else {
                                logger.logErrorNew("Estimation already allocated !..");
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount = 0;
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sysBcAmount = 0;
                            }
                           
                        } else {
                        	if(data.isJVPRFlag == 'A'){
                        		$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount = 0;
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sysBcAmount = 0;
                                logger.logErrorNew("The estimation amount for this port is already available in the estimates. Kindly approve the estimates first !..");
                        	}else{
                        		$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount = 0;
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sysBcAmount = 0;
                                logger.logErrorNew("Estimation not approved for this port !..");	
                        	}
                            
                        }

                    }
                    
                    //estimate split up 
                    
                        
                        var expenses=  $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode;
                        if(expenses=='20050005'){
                      
                            $scope.port1 =$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode;
                            
                            var str =$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode;
                            var res = str.split("-");
                            $scope.vesselcode1=res[0];
                            
                            var str =$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode;
                            var res = str.split("-");
                             
                            $scope.provisionalAllocation.voyageCode= $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode;
                            $scope.provisionalAllocation.portSeq=res[0];
                            $scope.provisionalAllocation.invoiceNo=$scope.purchaseInvoiceData.puchaseInvoiceNo;
                         
                         $scope.splitcalculate($scope.provisionalAllocation,$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index]);
                     
                          
                      }
                        
                        else  if(expenses=='20050001'){
                            
                                  $scope.port1 =$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode;
                                  
                                  var str =$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode;
                                  var res = str.split("-");
                                  $scope.vesselcode1=res[0];
                                  
                                  
                                  var str =$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode;
                                  var res = str.split("-");
                                   
                                  $scope.provisionalAllocation.voyageCode= $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode;
                                  $scope.provisionalAllocation.portSeq=res[0];
                                  $scope.provisionalAllocation.invoiceNo=$scope.purchaseInvoiceData.puchaseInvoiceNo;
                               
                               $scope.splitcalculateAgency($scope.provisionalAllocation,$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index]);
                           
                                
                            }
                
                       //added by gokul
                        
                        else  if(expenses=='20050031' || expenses=='10090030'){
                            
                            $scope.port1 =$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode;
                            
                            var str =$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode;
                            var res = str.split("-");
                            $scope.vesselcode1=res[0];
                            
                            
                            var str =$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode;
                            var res = str.split("-");
                             
                            $scope.provisionalAllocation.voyageCode= $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode;
                            $scope.provisionalAllocation.portSeq=res[0];
                            $scope.provisionalAllocation.port=res[1];
                            $scope.provisionalAllocation.invoiceNo=$scope.purchaseInvoiceData.puchaseInvoiceNo;
                            $scope.provisionalAllocation.accountHeadCode = $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode;
                         
                         $scope.splitcalculateAgencyMon($scope.provisionalAllocation,$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index]);
                       } 
                       
                        else  if(expenses=='20050002'){
                           
                        
                                 $scope.port1 =$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode;
                                 
                                 var str =$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode;
                                 var res = str.split("-");
                                 $scope.vesselcode1=res[0];
                           
                                 
                                 var str =$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode;
                                 var res = str.split("-");
                                 
                                 $scope.provisionalAllocation.port=str;
                                 $scope.provisionalAllocation.voyageCode= $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode;
                                 $scope.provisionalAllocation.portSeq=res[0];
                                 $scope.provisionalAllocation.invoiceNo=$scope.purchaseInvoiceData.puchaseInvoiceNo;
                                 $scope.provisionalAllocation.accountHeadCode = $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode;
                              
                              $scope.splitcalculateOther($scope.provisionalAllocation,$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index]);
                          
                               
                           }
                        else  if(expenses=='20050004' && ($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode.indexOf("PSA") > -1 
                                || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode.indexOf("CNXMN") > -1
                                || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode.indexOf("CNHUA") > -1
                                || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode.indexOf("CNSHA") > -1
                                || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode.indexOf("CNNGB") > -1
                                || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode.indexOf("KRINC") > -1
                                || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode.indexOf("KRPUS") > -1
                                || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode.indexOf("KRKAN") > -1
                                || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode.indexOf("CNTSN") > -1
                                || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode.indexOf("CNTAO") > -1
                                || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode.indexOf("CNSHK") > -1
                                || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode.indexOf("CNXGG") > -1
                                || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode.indexOf("ESBST") > -1
                                || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode.indexOf("ESBCN") > -1
                                || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode.indexOf("CNNSA") > -1)){
                            
                            
                            $scope.port1 =$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode;
                            
                            var str =$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode;
                            var res = str.split("-");
                            $scope.vesselcode1=res[0];
                      
                            
                            var str =$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode;
                            var res = str.split("-");
                            
                            $scope.provisionalAllocation.port=str;
                            $scope.provisionalAllocation.voyageCode= $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode;
                            $scope.provisionalAllocation.portSeq=res[0];
                            $scope.provisionalAllocation.invoiceNo=$scope.purchaseInvoiceData.puchaseInvoiceNo;
                         
                         $scope.splitcalculateTHC($scope.provisionalAllocation,$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index]);
                     
                          
                      }
                        
                     /*   else  if(expenses=='20050017' && ($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode.indexOf("SARGT") > -1 
                                || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode.indexOf("SASCT") > -1
                                || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode.indexOf("NCT") > -1
                                || $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode.indexOf("SAJED") > -1
                                )){
                            
                            
                            $scope.port1 =$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode;
                            
                            var str =$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode;
                            var res = str.split("-");
                            $scope.vesselcode1=res[0];
                      
                            
                            var str =$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode;
                            var res = str.split("-");
                            
                            $scope.provisionalAllocation.port=str;
                            $scope.provisionalAllocation.voyageCode= $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode;
                            $scope.provisionalAllocation.portSeq=res[0];
                            $scope.provisionalAllocation.invoiceNo=$scope.purchaseInvoiceData.puchaseInvoiceNo;
                         
                         $scope.splitcalculateTSTHC($scope.provisionalAllocation,$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index]);
                     
                          
                      }*/
                       
                       else  if(expenses=='20050004'){
                           $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sysBcAmount = data.sysBcAmount;
                       } 
                        else  if(expenses=='20050003'){
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sysBcAmount = data.sysBcAmount;                    
                       }
                       else  if(expenses=='20050017'){
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sysBcAmount = data.sysBcAmount;
                       }
                        
                        var correctedEst =$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sysBcAmount;
                    
                        if(data.estAmount > 0){
                            if(correctedEst == 0 || correctedEst == undefined || correctedEst == ''){
                                
                                if( $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode != '' &&
                                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode != undefined 
                                        &&  $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode !=null){
                                
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sysBcAmount = data.estAmount;
                                
                                }
                            }
                        }

                }).error(function(data) {
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount = 0;
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sysBcAmount = 0;
                    logger.logError("Please try again later.");
                    
                });
            }

            if ($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode != '' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode != undefined && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode != '' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode != undefined && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode != '' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode != undefined) {
                $http.post('app/disbursementinvoice/checkDraft?acctHead=' + $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode + '&voyage=' + $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode + '&port=' + newValue+ '&invoiceNo=' + $scope.purchaseInvoiceData.puchaseInvoiceNo).success(function(result) {
                    if (result.success) {
                        console.log("AMOUNT CHECK");
                        console.log(result);
                    } else {
                        console.log("AMOUNT CHECK");
                        console.log(result);
                        if ($stateParams.disbursementNo != result.code) {

                            /*if (result.message == "PA") {
                                logger.logError("Draft Saved as Partial! <br>Row " + ($scope.$index + 1) + " - " + $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode + " - " + $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode + " - " + $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode + " <br>Draft No: " + result.code);
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount = 0;
                                checkDrf = false;
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode = "";
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode = "";
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode = "";
                            } else {
                                logger.logError("Draft Already Exists! <br>Row " + ($scope.$index + 1) + " - " + $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode + " - " + $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode + " - " + $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode + " <br>Draft No: " + result.code);
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount = 0;
                                checkDrf = false;
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode = "";
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode = "";
                                $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode = "";
                            }*/
                            // $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode
                            // = "";
                            // $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount
                            // = 0;

                        }
                    }

                }).error(function(data) {
                    console.log(data);
                });
            }

            
            // account head and voyayge and port should not be same logic
            
            angular.forEach($scope.purchaseInvoiceData.purchaseInvoiceDetail, function(row, index) { 
				logger.clearNew();
                
                if(row.portCode==$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode && 
                        row.voyageCode==$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode &&
                        row.accountHeadCode==$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode && $scope.$index!=index){
                   
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode='';
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode='';
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode=''
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount = 0;
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sysBcAmount = 0;
                        
                  logger.logErrorNew("Account Name, Voyage and Port should not be same");
                    
                }
                
                
            });
            
            // duplicate PDA or PIA logic
            if ($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode != '' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode != undefined && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode != '' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode != undefined && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode != '' && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode != undefined) {
				logger.clearNew();
                $http.post('app/disbursementinvoice/checkDraft?acctHead=' + $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode + '&voyage=' + $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode + '&port=' + newValue+ '&invoiceNo=' + $scope.purchaseInvoiceData.puchaseInvoiceNo).success(function(result) {
                    if (result.success) {

                    } else {
                        /*if(result.message == "PIA"){

                            logger.logError("PIA Already Exists! <br>Row " + ($scope.$index + 1) + " - " + $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode + " - " + $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode + " - " + $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode + " <br>PIA No: " + result.code);
                            
                            if( $scope.purchaseInvoiceData.puchaseInvoiceNo == undefined || $scope.purchaseInvoiceData.puchaseInvoiceNo == '' || 
                                    $scope.purchaseInvoiceData.puchaseInvoiceNo==null ){
                                
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount = 0;
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sysBcAmount = 0;
                            checkDrf = false;
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode = "";
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode = "";
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode = "";
                            
                        }
                        }
                         else*/ if (result.message == "PA") {
                            logger.logErrorNew("Draft Saved as Partial! <br>Row " + ($scope.$index + 1) + " - " + $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode + " - " + $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode + " - " + $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode + " <br>Draft No: " + result.code);
                            
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount = 0;
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sysBcAmount = 0;
                            checkDrf = false;
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode = "";
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode = "";
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode = "";
                       
                        } else if(result.message != "PIA"){
                            logger.logErrorNew("Draft Already Exists! <br>Row " + ($scope.$index + 1) + " - " + $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode + " - " + $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode + " - " + $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode + " <br>Draft No: " + result.code);
                            
                            if( $scope.purchaseInvoiceData.puchaseInvoiceNo == undefined || $scope.purchaseInvoiceData.puchaseInvoiceNo == '' || 
                                    $scope.purchaseInvoiceData.puchaseInvoiceNo==null ){
                                
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].estAmount = 0;
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].sysBcAmount = 0;
                            checkDrf = false;
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].accountHeadCode = "";
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode = "";
                            $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode = "";
                            
                        }
                        }
                    }
                    
                    
                    

                }).error(function(data) {
                    console.log(data);
                });
            }
            
            
        }

        // }
    });
    
    $scope.splitcalculate = function(provisionalAllocation,row1) {
 
        
        $http.post('app/disbursementinvoice/getDisPortCostSplit',provisionalAllocation).success(function(result1) {
           
            if(result1.lDisbursementInvoiceList.length>0 && result1.lDisbursementInvoiceList!=undefined){
            row1.portChargeStatus=true;
            }else{
                
                row1.portChargeStatus=false;
                row1.sysBcAmount=parseFloat(result1.total.toFixed(2));
            }
            
            $scope.disbursementAlloc.portChargeList=result1.lDisbursementInvoiceList; 
            
            angular.forEach($scope.disbursementAlloc.portChargeList, function(row, index) { 
                
                if(row.status=='Approved'){
                    row.select=false;
                  }
                else{
                    
                    if ($scope.purchaseInvoiceData.puchaseInvoiceNo!='' && $scope.purchaseInvoiceData.puchaseInvoiceNo!=undefined ){
                        
                        if(row.draft=='D'){
                            if($scope.purchaseInvoiceData.puchaseInvoiceNo==row.piaNo){
                                row.select=true;
                                
                            } else{
                                row.status='Approved';
                                row.select=false;
                            } 
                            }else{
                                row.select=false;
                            }
                            
                    }else{
                        
                        if(row.draft=='D'){
                            if($scope.purchaseInvoiceData.puchaseInvoiceNo==row.piaNo){
                                row.select=true;
                                
                            } else{
                                row.status='Approved';
                                row.select=false;
                            } 
                            }else{
                                row.select=true;
                            }
                        
                    }
                }
                
            });
            
            if(row1.portChargeStatus){
                $scope.calculateEst2($scope.disbursementAlloc.portChargeList,row1);
            }
           
            
            
        }).error(function(data) {
            logger.logError("Please try again later.");
        }); 
        
        
    }
    
$scope.splitcalculateAgency = function(provisionalAllocation,row1) {
 
        
        $http.post('app/disbursementinvoice/getDisAgencyCostSplit',provisionalAllocation).success(function(result1) {
           
            if(result1.lDisbursementInvoiceList.length>0 && result1.lDisbursementInvoiceList!=undefined){
            row1.agencyChargeStatus=true;
            }else{
                
                row1.agencyChargeStatus=false;
                row1.sysBcAmount=parseFloat(result1.total.toFixed(2));
            }
            
            $scope.disbursementAlloc.agencyChargeList=result1.lDisbursementInvoiceList; 
            
            angular.forEach($scope.disbursementAlloc.agencyChargeList, function(row, index) { 
                
                if(row.status=='Approved'){
                    row.select=false;
                  }
                else{
                    
                    if ($scope.purchaseInvoiceData.puchaseInvoiceNo!='' && $scope.purchaseInvoiceData.puchaseInvoiceNo!=undefined ){
                        
                        if(row.draft=='D'){
                            if($scope.purchaseInvoiceData.puchaseInvoiceNo==row.piaNo){
                                row.select=true;
                                
                            } else{
                                row.status='Approved';
                                row.select=false;
                            } 
                            }else{
                                row.select=false;
                            }
                            
                    }else{
                        
                        if(row.draft=='D'){
                            if($scope.purchaseInvoiceData.puchaseInvoiceNo==row.piaNo){
                                row.select=true;
                                
                            } else{
                                row.status='Approved';
                                row.select=false;
                            } 
                            }else{
                                row.select=true;
                            }
                        
                    }
                }
                
            });
            
            if(row1.agencyChargeStatus){
                $scope.agencycalculateEst2($scope.disbursementAlloc.agencyChargeList,row1);
            }
            
            
            
            
        }).error(function(data) {
            logger.logError("Please try again later.");
        }); 
        
        
    }

//added by gokul
$scope.splitcalculateAgencyMon = function(provisionalAllocation,row1) {
    
    
    $http.post('app/disbursementinvoice/getAgencyMonFeeSplit',provisionalAllocation).success(function(result1) {
       
        if(result1.lDisbursementInvoiceList.length>0 && result1.lDisbursementInvoiceList!=undefined){
        row1.agencyMonFeeStatus=true;
        }else{
            
            row1.agencyMonFeeStatus=false;
            row1.sysBcAmount=parseFloat(result1.total.toFixed(2));
        }
        
        $scope.disbursementAlloc.agencyMonFeeList=result1.lDisbursementInvoiceList; 
        
        angular.forEach($scope.disbursementAlloc.agencyMonFeeList, function(row, index) { 
            
            if(row.status=='Approved'){
                row.select=false;
              }else{
                  row.select=true; 
              }
            
        });
        
        if(row1.agencyMonFeeStatus){
            $scope.agencyMoncalculateEst2($scope.disbursementAlloc.agencyMonFeeList,row1);
        }
        
    }).error(function(data) {
        logger.logError("Please try again later.");
    }); 
    
    
}


$scope.splitcalculateOther = function(provisionalAllocation,row1) {
    
    $('#loading-bar-spinner').show();
    $http.post('app/disbursementinvoice/getDisOtherCostSplit',provisionalAllocation).success(function(result1) {
        $('#loading-bar-spinner').hide();
        if(result1.lDisbursementInvoiceList.length>0 && result1.lDisbursementInvoiceList!=undefined){
        row1.otherChargeStatus=true;
       
        }else{
            
            row1.otherChargeStatus=false;
            if(row1.estAmount>0){
            row1.sysBcAmount=parseFloat(row1.estAmount.toFixed(2));
        }
        }
        
        $scope.disbursementAlloc.otherChargeList=result1.lDisbursementInvoiceList; 
        
        angular.forEach($scope.disbursementAlloc.otherChargeList, function(row, index) { 
            
            if(row.bcAmountCorrected==0 && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode != "RAFA-0012" &&
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode != "3-ICT"){
                
                row.bcAmountCorrected=row.bcAmount;
            }
            
            if($scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].voyageCode == "PRFCT-0021" 
                && $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].portCode == "4-NLRTM") {
                
                if(row.status!='Approved'){
                    row.select=false;
                  }
                else{
                    
                    if ($scope.purchaseInvoiceData.puchaseInvoiceNo!='' && $scope.purchaseInvoiceData.puchaseInvoiceNo!=undefined ){
                        
                        if(row.draft=='D'){
                            if($scope.purchaseInvoiceData.puchaseInvoiceNo==row.piaNo){
                                row.select=true;
                                
                            } else{
                                row.status='Approved';
                                row.select=false;
                            } 
                            }else{
                                row.select=false;
                            }
                            
                    }else{
                        
                        if(row.draft=='D'){
                            if($scope.purchaseInvoiceData.puchaseInvoiceNo!=row.piaNo){
                                row.select=true;
                                
                            } else{
                                row.status='Approved';
                                row.select=false;
                            } 
                            }else{
                                row.select=true;
                            }
                        
                    }
                }
                
            } else {
                
                if(row.status=='Approved'){
                    row.select=false;
                  }
                else{
                    
                    if ($scope.purchaseInvoiceData.puchaseInvoiceNo!='' && $scope.purchaseInvoiceData.puchaseInvoiceNo!=undefined ){
                        
                        if(row.draft=='D'){
                            if($scope.purchaseInvoiceData.puchaseInvoiceNo==row.piaNo){
                                row.select=true;
                                
                            } else{
                                row.status='Approved';
                                row.select=false;
                            } 
                            }else{
                                row.select=false;
                            }
                            
                    }else{
                        
                        if(row.draft=='D'){
                            if($scope.purchaseInvoiceData.puchaseInvoiceNo==row.piaNo){
                                row.select=true;
                                
                            } else{
                                row.status='Approved';
                                row.select=false;
                            } 
                            }else{
                                row.select=true;
                            }
                        
                    }
                }
                
            }
            
        });
        
        
        $scope.othercalculateEst2($scope.disbursementAlloc.otherChargeList,row1);
        
        
    }).error(function(data) {
        logger.logError("Please try again later.");
    }); 
    
    
}

//PSA thc

$scope.splitcalculateTHC = function(provisionalAllocation,row1) {
    
    
    $http.post('app/disbursementinvoice/getDisTHCCostSplit',provisionalAllocation).success(function(result1) {
       
        if(result1.lDisbursementInvoiceList.length>0 && result1.lDisbursementInvoiceList!=undefined){
        row1.THCChargeStatus=true;
        }else{
            
        	if(result1.total > 0){
        		row1.THCChargeStatus=false;
        		row1.sysBcAmount=parseFloat(result1.total.toFixed(2));
        	} else {
        		row1.THCChargeStatus=false;
                row1.sysBcAmount=parseFloat(row1.estAmount.toFixed(2));
        	}
        }
        
        $scope.disbursementAlloc.thcChargeList=result1.lDisbursementInvoiceList; 
        
        angular.forEach($scope.disbursementAlloc.thcChargeList, function(row, index) { 
            
            if(row.status=='Approved'){
                row.select=false;
              }
            else{
                
                if ($scope.purchaseInvoiceData.puchaseInvoiceNo!='' && $scope.purchaseInvoiceData.puchaseInvoiceNo!=undefined ){
                    
                    if(row.draft=='D'){
                        if($scope.purchaseInvoiceData.puchaseInvoiceNo==row.piaNo){
                            row.select=true;
                            
                        } else{
                            row.status='Approved';
                            row.select=false;
                        } 
                        }else{
                            row.select=false;
                        }
                        
                }else{
                    
                    if(row.draft=='D'){
                        if($scope.purchaseInvoiceData.puchaseInvoiceNo==row.piaNo){
                            row.select=true;
                            
                        } else{
                            row.status='Approved';
                            row.select=false;
                        } 
                        }else{
                            row.select=true;
                        }
                    
                }
            }
            
        });
        
        
        $scope.THCcalculateEst2($scope.disbursementAlloc.thcChargeList,row1);
        
        
    }).error(function(data) {
        logger.logError("Please try again later.");
    }); 
    
    
}

// TS THC Jedahh

$scope.splitcalculateTSTHC = function(provisionalAllocation,row1) {
    
    
    $http.post('app/disbursementinvoice/getDisTSTHCCostSplit',provisionalAllocation).success(function(result1) {
        
        if(result1.lDisbursementInvoiceList.length>0  && result1.lDisbursementInvoiceList!=undefined){
            row1.TSTHCChargeStatus=true;
            }else{
                row1.TSTHCChargeStatus=false; 
                row1.sysBcAmount=parseFloat(row1.estAmount.toFixed(2));
            }
        
        
        
        $scope.disbursementAlloc.tsthcChargeList=result1.lDisbursementInvoiceList; 
        
        angular.forEach($scope.disbursementAlloc.tsthcChargeList, function(row, index) { 
            
            if(row.status=='Approved'){
                
                if($scope.purchaseInvoiceData.puchaseInvoiceNo.indexOf("PIA")>0){
                if($scope.purchaseInvoiceData.puchaseInvoiceNo==row.piaNo){
                    
                row.select=true;
               
                }
                else{
                    
                row.select=false;
                    
                }
            }else{
                
                
                row.select=false;
                
            }
                
              }
            else{
                
                if ($scope.purchaseInvoiceData.puchaseInvoiceNo!='' && $scope.purchaseInvoiceData.puchaseInvoiceNo!=undefined ){
                    
                    if(row.draft=='D'){
                        if($scope.purchaseInvoiceData.puchaseInvoiceNo==row.piaNo){
                            row.select=true;
                            
                        } else{
                            row.status='Approved';
                            row.select=false;
                        } 
                        }else{
                            row.select=false;
                        }
                        
                }else{
                    
                    if(row.draft=='D'){
                        if($scope.purchaseInvoiceData.puchaseInvoiceNo==row.piaNo){
                            row.select=true;
                            
                        } else{
                            row.status='Approved';
                            row.select=false;
                        } 
                        }else{
                            row.select=true;
                        }
                    
                }
            }
            
        });
        
        
        $scope.TSTHCcalculateEst2($scope.disbursementAlloc.tsthcChargeList,row1);
        
        
    }).error(function(data) {
        logger.logError("Please try again later.");
    }); 
    
    
}


    

    $scope.$watch('purchaseInvoiceData.purchaseInvoiceDetail[trIndex].status', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {

            if (newValue == 'A') {
                $("#balanceAmount" + $scope.$index).attr("disabled", "disabled");
                $("#balanceAmount" + $scope.$index).val(0);

            } else {
                debugger;
                $("#balanceAmount" + $scope.$index).removeAttr("disabled");
                if ($("#bcAmount" + $scope.$index).val() != '' && $("#bcAmount" + $scope.$index).val() > 0) {
                    $("#balanceAmount" + $scope.$index).val($("#estAmount" + $scope.$index).val() - $("#bcAmount" + $scope.$index).val());
                }

            }
        }
    });

});
app.controller('disbursementInvoiceVoyageUnallocatedCtrl', function($scope, $rootScope,$filter, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state, $window, $timeout) {

	$scope.pageCounters = [14, 16, 17, 18, 150, 500, 1000];

	$scope.offsetCount = 0;
	$scope.limitCount = 1000;
	$scope.rowCollection1 = [];
	$scope.displayedCollection = [];
	$scope.itemsByPage = 150;
	$scope.initial = {};
	$scope.isAdd = true;
	$scope.hideDownloadIcon = false;
	$scope.dtmax = new Date();


	$scope.voyageProvAlloc = {
		accountHeadCode: '',
		vessel: '',
		voyage: '',
		fromDate: '',
		toDate: '',
		port: '',
		companyCode: ''
	}

	$scope.portList = [];

	$scope.getDropDownList = function() {

		$http.get('app/usermaster/getCompanyList?formCode=F0403').success(function(data) {
			console.log("data")
			console.log(data)
			$scope.companyList = data;
			var foundItemDest = $filter('filter')($scope.companyList, { baseCompany: 1 })[0];
			$scope.voyageProvAlloc.companyCode = foundItemDest.id;
		}).error(function(data) {
		});

		$http.get('app/disbursementinvoice/PortList1').success(function(datas) {
			$scope.portList = datas;
			$timeout(function() {
				$('#port_id').multiselect('deselectAll', false);
				$('#port_id').multiselect('updateButtonText');
				$("#port_id").multiselect('rebuild');

			}, 2, false);
		}).error(function(datas) {
		});
	}
	$scope.getDropDownList();


	$scope.$watch('voyageProvAlloc.voyage', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			$http.get('app/disbursementinvoice/PortList?voyage=' + newValue).success(function(datas) {
				$scope.portList = datas;
				$timeout(function() {
					$('#port_id').multiselect('deselectAll', false);
					$('#port_id').multiselect('updateButtonText');
					$("#port_id").multiselect('rebuild');

				}, 2, false);
			});
		}
	});

	$("#port_id").multiselect({
		maxHeight: 200,
		includeSelectAllOption: true,
		disableIfEmpty: true,
		enableCaseInsensitiveFiltering: true,
		onDropdownHide: function(event) {

		},

		onChange: function(element, checked) {
			console.log(element);
			console.log($scope.port);
			$scope.voyageProvAlloc.port = '';
			if ($scope.port.length > 0) {
				$scope.voyageProvAlloc.port = $scope.port.join(",");
			}
		}
	});

	$("#multiselect-button").addClass("width_100 input-sm line-height-5");

	$scope.accountList = [];
	$http.get('app/purchaseinvoice/getAccountList').success(function(datas) {
		$scope.accountList = datas;
	}).error(function(datas) {
	});


	$http.get('app/agencyTariffDetails/vessel').success(function(datas) {
		$scope.vesselList = datas.lAgencyTariffDetailBean;
		//  $scope.defaultvesselList = datas.lPortTariffBean;
		$scope.tab = 0;
	}).error(function(data) {

	});

	$scope.voyageList = []
	$scope.$watch('voyageProvAlloc.vessel', function(newValue, oldValue) {
		var tempvoyagelist = [];
		if (newValue != '' && newValue != undefined) {
			$http.get('app/commonUtility/voyageList?vesselCode=' + newValue).success(function(datas) {
				console.log(datas);
				$scope.voyageList = datas;
				$scope.portList = [];
				$timeout(function() {
					$('#port_id').multiselect('deselectAll', false);
					$('#port_id').multiselect('updateButtonText');
					$("#port_id").multiselect('rebuild');

				}, 2, false);
			}).error(function(data) {

			});
		}

	});


	$scope.viewreport = function() {
		logger.clearNew();

		if ($scope.voyageProvAlloc.companyCode != undefined && $scope.voyageProvAlloc.companyCode != '' && $scope.voyageProvAlloc.companyCode != null) {
			if ($scope.voyageProvAlloc.fromDate != null && $scope.voyageProvAlloc.fromDate != '' && $scope.voyageProvAlloc.fromDate != undefined) {
				if ($scope.voyageProvAlloc.toDate != null && $scope.voyageProvAlloc.toDate != '' && $scope.voyageProvAlloc.toDate != undefined) {
					$http.post("app/disbursementinvoice/unAllotedlist1", $scope.voyageProvAlloc).success(function(data) {
						if (data.success == true && !utilsService.isUndefinedOrNull(data.disbursementInvoiceList)) {
							//forloop
							//                for(var i =0;i<data.lDisbursementInvoiceList.length;i++){
							//                    var dateSplitted = data.lDisbursementInvoiceList[i].puchaseInvoiceDate.split("/").reverse().join("/");
							//                    var  ms = Date.parse(dateSplitted);
							//                    console.log(dateSplitted +" : " +ms)
							//                    data.lDisbursementInvoiceList[i].puchaseInvoiceDate1=ms;  
							//                    
							//                }
							$scope.rowCollection1 = data.disbursementInvoiceList;
						}else{
							$scope.rowCollection1 =[];
						}
					}).error(function(data) {
						logger.logError("Error Please Try Again");
					});
				} else {
					logger.logErrorNew("Please select valid date range");
				}
			} else {
				logger.logErrorNew("Please select valid date range");
			}
		} else {
			logger.logErrorNew("Please Select Company Code");
		}


	};




	$scope
		.$watch(
			'voyageProvAlloc.toDate',
			function(newValue, oldValue,
				scope) {
				if (newValue != ''
					&& newValue != undefined) {
					logger.clearNew();
					var words = newValue
						.split('/');
					var dateObj = words[1]
						+ '-'
						+ words[0]
						+ '-'
						+ words[2];
					var currDate = new Date();
					var check = new Date(
						dateObj);
					if (check > currDate) {
						logger
							.logErrorNew('Selected date can not be greater than today date');
						$scope.voyageProvAlloc.toDate = '';
					} else {

						var words = newValue.split('/');
						var toDate = words[1] + '-' + words[0] + '-' + words[2];
						var toDateformat = new Date(toDate);
						if ($scope.voyageProvAlloc.fromDate != '') {
							var fromDatearray = $scope.voyageProvAlloc.fromDate.split('/');
							var fromDate = fromDatearray[1] + '-' + fromDatearray[0] + '-' + fromDatearray[2];
							var fromdateformat = new Date(fromDate);
							if (toDateformat < fromdateformat) {
								logger.logErrorNew('Selected date should be greater than from date.');
								$scope.voyageProvAlloc.toDate = '';
							}
						}

					}
				}
			});




	$scope
		.$watch('voyageProvAlloc.fromDate',
			function(newValue, oldValue, scope) {
				logger.clearNew();
				if (newValue != ''
					&& newValue != undefined) {
					var words = newValue.split('/');
					var fromDate = words[1] + '-' + words[0] + '-' + words[2];
					var fromdateformat = new Date(fromDate);
					if ($scope.voyageProvAlloc.toDate != '') {
						var toDates = $scope.voyageProvAlloc.toDate.split('/');
						var toDate = toDates[1] + '-' + toDates[0] + '-' + toDates[2];
						var toDateformat = new Date(toDate);
						if (toDateformat < fromdateformat) {
							logger.logErrorNew('Selected date should be less than to date.');
							$scope.voyageProvAlloc.fromDate = '';
						}
					}
				}
			});


	$scope.exportExcel = function(generalinvoice) {
		logger.clearNew();
		if ($scope.voyageProvAlloc.fromDate != null && $scope.voyageProvAlloc.fromDate != '' && $scope.voyageProvAlloc.fromDate != undefined) {
			if ($scope.voyageProvAlloc.toDate != null && $scope.voyageProvAlloc.toDate != '' && $scope.voyageProvAlloc.toDate != undefined) {
				$http.post("app/disbursementinvoice/ExcelExport", $scope.voyageProvAlloc).success(function(response) {
					console.log(response);
					if (response == true) {
						$('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/UnAllocatedEntries.xlsx" download="UnAllocatedEntries.xlsx"></a>');
						$("#tbExcelExport").bind('click', function() {
						});
						$('#tbExcelExport').simulateClick('click');
						logger.logSuccess("Exported successfully!");
					} else {
						logger.logErrorNew("Failed to Export!..");
					}

				}).error(function(data) {
					logger.logError("Error Please Try Again");
				});
			} else {
				logger.logError("Please Select To Date");

			}

		} else {
			$http.post("app/disbursementinvoice/ExcelExport", $scope.voyageProvAlloc).success(function(response) {
				console.log(response);
				if (response == true) {
					$('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/UnAllocatedEntries.xlsx" download="UnAllocatedEntries.xlsx"></a>');
					$("#tbExcelExport").bind('click', function() {
					});
					$('#tbExcelExport').simulateClick('click');
					logger.logSuccess("Exported successfully!");
				} else {
					logger.logErrorNew("Failed to Export!..");
				}

			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});

		}

		/* console.log("revenue excel")
		 console.log(objWholeData);
			 */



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
	//$scope.voyageUnallocatedList();
	$scope.back = function() {
		$location.path("/controlscreen/voyageProvisonalAllocation");

	}
});


app.controller('DisbursementAccountingEstimateSplitCtrl1', function($scope, $http, ngDialog, logger,toaster, $rootScope,$filter){
    
    
    
    
    $scope.seldel = function(calculateEstPopup,selectAll){
    
    angular.forEach(calculateEstPopup, function(row,index) { 
        
        if(row.status!='Approved'){
            
            if(selectAll){
                
                row.select=true; 
            }else{
                row.select=false; 
            }
            
        }else{
            row.select=false; 
        }
        
    });
    }
    
});


app.controller('PortTariffDetailAddCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, $stateParams,port,row) {

    //$scope.vesselList = [];
    //$scope.voyageList = [];
    //$scope.testcalculaton = [];
    //$scope.portTariffUnit = [];
    $scope.edit = false;
//    $scope.expense=expense;
    $scope.port12 = port;
    $scope.flag='';
    var s = $scope.port12.substring(0,1);
    $scope.portsequence = s;
    $scope.port123 = $scope.port12.substring(2);
    var voy =row.voyageCode;
    row.vesselCode=voy.substring(0,voy.indexOf("-"));


   // $scope.porttariff.vesselCode;
 
   /* $scope.cancel = function() {
        $location.path('/portTariffDetails/List');
    }*/
    $scope.getDropdownvalue = function() {
        
        $http.get('app/portTariffDetails/vessel?formCode='+$('#form_code_id').val()).success(function(datas) {
            $scope.vesselList = datas.lPortTariffBean;
           /* var str =$scope.expense ;
            var res = str.replace("&", "@");
*/
            var acctHdCode=row.accountHeadCode;
            $scope.obj = {
                vessel : row.vesselCode,
                voyage : row.voyageCode,
                port : $scope.port123,
                portseq : $scope.portsequence,
               // expense1:res,

                //grt : $scope.porttariff.grt
            }
            $http.post('app/disbursementinvoice/editDetails', $scope.obj).success(function(datas) {
                $scope.portTariffdetails = datas.lPortTariffBean;
                $scope.flag='yes';
                $scope.manaulCalcParam='';

                $http.get('app/portTariffDetails/portTariffTest?acctHdCode='+acctHdCode+"&vessel="+row.vesselCode+"&voyage="
                        +row.voyageCode+"&port="+$scope.port123+"&portseq="+$scope.portsequence+"&flag="+$scope.flag+"&manaulCalcParam="+$scope.manaulCalcParam).success(function(handdatas) {
                            
                            handsontableforport(handdatas.listData);
                }).error(function(data) {

                });
              
                $scope.porttariff.vesselCode = $scope.portTariffdetails[0].vesselCode;
                $scope.porttariff.voyageCode = $scope.portTariffdetails[0].voyageCode;
                $scope.porttariff.portCode = $scope.portTariffdetails[0].portCode;
                $scope.porttariff.portseq = $scope.portTariffdetails[0].portseq;
                $scope.vessel = $scope.portTariffdetails[0].vesselCode;
                $scope.voyage = $scope.portTariffdetails[0].voyageCode;
                $scope.port = $scope.portTariffdetails[0].portseq + '-' + $scope.portTariffdetails[0].portCode;
                var obj = $filter('filter')($scope.vesselList, {
                    vesselCode : $scope.portTariffdetails[0].vesselCode
                });
                
                var tag = $scope.porttariff.tugBerthNo;
                var berth = $scope.porttariff.tugHrsBerth;
                var tagsail = $scope.porttariff.tugUnberthNo;
                var unberth = $scope.porttariff.tugHrsUnberth;

                $scope.porttariff.noday = parseInt(Math.ceil($scope.porttariff.nohrs / 24));

                var arr = [];
                arr[0] = berth;
                if (berth != null) {

                    if (berth.indexOf(":") != -1)
                        arr = berth.split(":");
                }

                var BERTHHRS = parseFloat(arr[0] == null || arr[0] == '' ? "1" : arr[0]);
                $scope.porttariff.tugHrsBerth = BERTHHRS;
                var arr = [];
                arr[0] = unberth;
                if (unberth != null) {

                    if (unberth.indexOf(":") != -1)
                        arr = unberth.split(":");
                }

                var UNBERTH = parseFloat(arr[0] == null || arr[0] == '' ? "1" : arr[0]);
                $scope.porttariff.tugHrsUnberth = UNBERTH;
                $scope.porttariff.tughrs = (parseFloat(tag)) + (parseFloat(tagsail));
                $scope.porttariff.tughrs = Math.round($scope.porttariff.tughrs);
                if ($scope.porttariff.tughrs == 0)
                    $scope.porttariff.tughrs = 4;

                $scope.porttariff.arrivalDate = $scope.portTariffdetails[0].arrivalDate;
                $scope.porttariff.berthedDate = $scope.portTariffdetails[0].berthedDate;
                $scope.porttariff.departureDate = $scope.portTariffdetails[0].departureDate;
                $scope.porttariff.tugBerthNo = $scope.portTariffdetails[0].tugBerthNo;
                $scope.porttariff.tugUnberthNo = $scope.portTariffdetails[0].tugUnberthNo;
                $scope.porttariff.tugHrsBerth = $scope.portTariffdetails[0].tugHrsBerth;
                $scope.porttariff.tugHrsUnberth = $scope.portTariffdetails[0].tugHrsUnberth;
                $scope.porttariff.currency = $scope.portTariffdetails[0].currency;
                $scope.porttariff.hatchcover = $scope.portTariffdetails[0].hatchcover;
                $scope.porttariff.gearbox = $scope.portTariffdetails[0].gearbox;
                $scope.porttariff.nohrs = $scope.portTariffdetails[0].nohrs;
                $scope.porttariff.nomoves = $scope.portTariffdetails[0].nomoves;
                $scope.porttariff.grt = $scope.portTariffdetails[0].grt;
                $scope.porttariff.nrt = $scope.portTariffdetails[0].nrt;
                $scope.porttariff.loa = $scope.portTariffdetails[0].loa;
                $scope.porttariff.loadtons = $scope.portTariffdetails[0].loadtons;
                $scope.porttariff.distons = $scope.portTariffdetails[0].distons;
                $scope.porttariff.exchangeRate = $scope.portTariffdetails[0].exchangeRate;

            
            }).error(function(data) {

            });
        }).error(function(data) {

        });

    }
    $('#arrivalDateTime').datetimepicker({
        format : 'DD/MM/YYYY HH:mm'
    })
    $('#berthedDateTime').datetimepicker({
        format : 'DD/MM/YYYY HH:mm'
    })
    $('#departureDateTime').datetimepicker({
        format : 'DD/MM/YYYY HH:mm'
    })
    $scope.getDropdownvalue();

    $scope.onSelectportseq = function($item) {
        if ($scope.porttariffs.port != '' && $scope.porttariffs.port != undefined) {

            $scope.obj = {
                vesselCode : $scope.porttariffs.vessel.vesselCode,
                voyageCode : $scope.porttariffs.voyage.voyageCode,
                portCode : $scope.porttariffs.port.portCode,
                portseq : $scope.porttariffs.port.portseq,
                grt : $scope.porttariff.grt
            }
            $scope.portTariffdetails = [];
            $http.post('app/portTariffDetails/vesseldetails', $scope.obj).success(function(datas) {
                $scope.portTariffdetails = datas.lPortTariffBean;

                $scope.porttariff.arrivalDate = new Date($scope.portTariffdetails[0].arrivalDate);
                $scope.porttariff.berthedDate = new Date($scope.portTariffdetails[0].berthedDate);
                $scope.porttariff.departureDate = new Date($scope.portTariffdetails[0].departureDate);
                $scope.porttariff.tugBerthNo = $scope.portTariffdetails[0].tugBerthNo;
                $scope.porttariff.tugUnberthNo = $scope.portTariffdetails[0].tugUnberthNo;
                $scope.porttariff.tugHrsBerth = $scope.portTariffdetails[0].tugHrsBerth;
                $scope.porttariff.tugHrsUnberth = $scope.portTariffdetails[0].tugHrsUnberth;
                $scope.porttariff.currency = $scope.portTariffdetails[0].currency;
                $scope.porttariff.hatchcover = $scope.portTariffdetails[0].hatchcover;
                $scope.porttariff.gearbox = $scope.portTariffdetails[0].gearbox;
                $scope.porttariff.nohrs = $scope.portTariffdetails[0].nohrs;
                $scope.porttariff.nomoves = $scope.portTariffdetails[0].nomoves;
                $scope.porttariff.grt = $scope.portTariffdetails[0].grt;
                $scope.porttariff.nrt = $scope.portTariffdetails[0].nrt;
                $scope.porttariff.loa = $scope.portTariffdetails[0].loa;
                $scope.porttariff.loadtons = $scope.portTariffdetails[0].loadtons;
                $scope.porttariff.distons = $scope.portTariffdetails[0].distons;
                $scope.porttariff.exchangeRate = $scope.portTariffdetails[0].exchangeRate;

                var tag = $scope.porttariff.tugBerthNo;
                var berth = $scope.porttariff.tugHrsBerth;
                var tagsail = $scope.porttariff.tugUnberthNo;
                var unberth = $scope.porttariff.tugHrsUnberth;

                $scope.porttariff.noday = parseInt(Math.ceil($scope.porttariff.nohrs / 24));

                var arr = [];
                arr[0] = berth;
                if (berth != null) {

                    if (berth.indexOf(":") != -1)
                        arr = berth.split(":");
                }

                var BERTHHRS = parseFloat(arr[0] == null || arr[0] == '' ? "1" : arr[0]);
                $scope.porttariff.tugHrsBerth = BERTHHRS;
                var arr = [];
                arr[0] = unberth;
                if (unberth != null) {

                    if (unberth.indexOf(":") != -1)
                        arr = unberth.split(":");
                }

                var UNBERTH = parseFloat(arr[0] == null || arr[0] == '' ? "1" : arr[0]);
                $scope.porttariff.tugHrsUnberth = UNBERTH;
                $scope.porttariff.tughrs = (parseFloat(tag) * BERTHHRS) + (parseFloat(tagsail) * UNBERTH);
                $scope.porttariff.tughrs = Math.round($scope.porttariff.tughrs);
                if ($scope.porttariff.tughrs == 0)
                    $scope.porttariff.tughrs = 4;

                $http.post('app/portTariffDetails/CalculationPortdetails', $scope.porttariff).success(function(datas) {

                    var data = [];

                    var date1 = new Date($scope.porttariff.departureDate);
                    var date2 = new Date($scope.porttariff.berthedDate);
                    var diff = date1.getTime() - date2.getTime();
                    var days = Math.abs(diff / (1000 * 60 * 60 * 24));

                    var diffDays = $scope.porttariff.othrs;

                    var dataa = [ [ "VESSEL", $scope.porttariffs.vessel.vesselCode, "Voyage ", $scope.porttariffs.voyage.voyageCode, "", "", "", "" ], [ "NO OF DAYS", parseFloat(Math.round($scope.porttariff.nohrs / 24)).toFixed(2), "NO OF TUG HOURS", parseFloat(parseInt($scope.porttariff.tugBerthNo) + parseInt($scope.porttariff.tugUnberthNo)).toFixed(2), "", "", "", "" ], [ "PORT", $scope.porttariff.portCode, "NO OF HOURS", $scope.porttariff.nohrs.toFixed(2), "", "", "", "" ], [ "GRT", $scope.porttariff.grt, "NRT", $scope.porttariff.nrt, "", "", "", "" ], [ "HATCH COVER MOVES", $scope.porttariff.hatchcover, "GEAR BOX", $scope.porttariff.gearbox, "", "", "", "" ], [ "BERTHED ON", $scope.porttariff.berthedDate, "SAILED ON", $scope.porttariff.departureDate, "ARRIVAL TIME", $scope.porttariff.arrivalDate, "", "" ], [ "UNITS (8HR SLAB)", parseFloat(days * 24).toFixed(2), "", "", "", "", "" ], [ " ", "", " ", "", "", "", "", "" ], [ " ", "", "RATE", "Currency", "Exchange Rate", "Calculation", "Local", "USD" ] ]

                    var portList = [];
                    angular.forEach(datas.listData, function(list, idx) {

                        angular.forEach(list, function(calcu, idx) {
                            var details = [];
                            if (idx != 0 && idx != list.length - 2 && idx != list.length - 1 && idx != list.length - 3 && idx != list.length - 4) {

                                details.push(calcu[0]);
                                details.push(calcu[2]);
                                details.push(calcu[1]);

                                if (calcu[3] != undefined && calcu[3] != '') {
                                    details.push(list[0]);
                                    details.push(list[list.length - 3]);
                                    details.push(calcu[3]);
                                    details.push(calcu[4].toFixed(2));
                                    var usdvalue = parseFloat(parseFloat(calcu[4]) / parseFloat(list[list.length - 3])).toFixed(2);
                                    var resusd = isNaN(usdvalue) ? "" : usdvalue;
                                    details.push(resusd);

                                } else {
                                    details.push("");
                                    details.push("");
                                    details.push("");
                                    details.push("");
                                    details.push("");
                                }
                                details.push(list[list.length - 2]);
                                //  details.push(list[list.length - 3]);
                                dataa.push(details)
                            }

                        });

                    });
                    console.log(dataa);
                    var total = 0.0;
                    var totalusd = 0.0;
                    angular.forEach(dataa, function(list, idx) {
                        if (list[6] != "" && list[7] != "") {

                            total = parseFloat(total) + parseFloat(isNaN(list[6]) ? 0 : list[6]);
                            totalusd = parseFloat(totalusd) + parseFloat(isNaN(list[7]) ? 0 : list[7]);
                            console.log(total + '---' + totalusd);
                        }
                    });
                    var servicecount = 0;
                    if (servicecount > 0) {
                        dataa.push([ "", "", "", "", "", "SERVICE TAX", parseFloat((total * 14) / 100).toFixed(2), parseFloat((totalusd * 14) / 100).toFixed(2) ]);
                        total = total + (total * 14) / 100;
                        totalusd = totalusd + (totalusd * 14) / 100

                    }
                    dataa.push([ "", "", "", "", "", "TOTAL", parseFloat(total).toFixed(2), parseFloat(totalusd).toFixed(2) ]);
                    handsontableforport(dataa);

                    $scope.tabdata = angular.copy(datas.lPortTariffBean);
                }).error(function(data) {

                });
            }).error(function(data) {

            });

        }

    };

    

    function handsontableforport(data) {
     
//        alert(6);
      
        var hot = $("#detailsdata").handsontable({
            data: data,
            minSpareRows: 1,
            colHeaders: true,
            rowHeaders: true,
            contextMenu: true,
            manualColumnResize: true,
            colWidths : [ 100, 150, 150, 150, 150, 150, 150, 150 ],
            formulas: true,
            afterChange: function(changedCells, source) {
                console.log(source, 'changedCells: ', changedCells);
                if(source === 'alter' || source === 'edit' || source === 'autofill' || source === "loadData") {
                    changedCells = JSON.parse(JSON.stringify(changedCells));
                    
                  var handsondata = $("#detailsdata").handsontable("getData");
                  
                  console.log(handsondata);
                    
                    
                    var rowi, coli, newVal, computedVal;
                  
                    for(var i=0; i<handsondata.length; i++) {
                        if(data[i].length>0 && data[i][1]!=null && data[i][1]=="TOTAL"){

                          var  localVal = this.plugin.matrix.getItem(
                                    this.plugin.utils.translateCellCoords({row: i, col: 6})
                            );
                          var  localUsdVal = this.plugin.matrix.getItem(
                                  this.plugin.utils.translateCellCoords({row: i, col: 7})
                          );
                            if(localVal) {
                                    $scope.porttariff.total=localVal.value; 
                            }  
                            if(localUsdVal) {
                                $scope.porttariff.totalUsd=localUsdVal.value;
                             
                        }  
                    
                        }
                    }
                    
                }
            }
          })
    }

    $scope.grtchange = function() {
        $('#detailsdata').handsontable('setDataAtCell', 3, 1, parseFloat($scope.porttariff.grt).toFixed(2));
    }
    $scope.nrtchange = function() {
        $('#detailsdata').handsontable('setDataAtCell', 3, 3, parseFloat($scope.porttariff.nrt).toFixed(2));
    }
    $scope.nohrschange = function() {
        var days = Math.round($scope.porttariff.nohrs / 24)
        $('#detailsdata').handsontable('setDataAtCell', 1, 1, days.toFixed(2));
        $('#detailsdata').handsontable('setDataAtCell', 2, 3, parseFloat($scope.porttariff.nohrs).toFixed(2));
    }
    $scope.gearboxchange = function() {
        $('#detailsdata').handsontable('setDataAtCell', 4, 3, parseFloat($scope.porttariff.gearbox).toFixed(2));
    }
    $scope.hatchcoverchange = function() {
        $('#detailsdata').handsontable('setDataAtCell', 4, 1, parseFloat($scope.porttariff.hatchcover).toFixed(2));
    }

    $scope.tugBerthNochange = function() {
        var tughrs = parseInt($scope.porttariff.tugBerthNo) + parseInt($scope.porttariff.tugUnberthNo);
        $('#detailsdata').handsontable('setDataAtCell', 1, 3, tughrs.toFixed(2));
    }
    $scope.tugUnberthNochange = function() {
        var tughrs = parseInt($scope.porttariff.tugBerthNo) + parseInt($scope.porttariff.tugUnberthNo);
        $('#detailsdata').handsontable('setDataAtCell', 1, 3, tughrs.toFixed(2));
    }

    $("#departureDateTime").on("dp.change", function(e) {

        var date1 = new Date($("#departureDate").val());
        var date2 = new Date($("#berthedDate").val());
        var diff = date1.getTime() - date2.getTime();
        var days = Math.abs(diff / (1000 * 60 * 60 * 24));

        var diffDays = days * 24;

        $("#detailsdata").handsontable("setDataAtCell", 2, 3, diffDays.toFixed(2));
        $('#detailsdata').handsontable('setDataAtCell', 6, 1, diffDays.toFixed(2));
        $('#detailsdata').handsontable('setDataAtCell', 5, 3, $("#departureDate").val());

    });
    $("#arrivalDateTime").on("dp.change", function(e) {

        $('#detailsdata').handsontable('setDataAtCell', 5, 5, $("#arrivalDate").val());
    });

    $("#berthedDateTime").on("dp.change", function(e) {

        var date1 = new Date($("#departureDate").val());
        var date2 = new Date($("#berthedDate").val());
        var diff = date1.getTime() - date2.getTime();
        var days = Math.abs(diff / (1000 * 60 * 60 * 24));

        var diffDays = days * 24;

        $("#detailsdata").handsontable("setDataAtCell", 2, 3, diffDays.toFixed(2));
        $('#detailsdata').handsontable('setDataAtCell', 6, 1, diffDays.toFixed(2));
        $('#detailsdata').handsontable('setDataAtCell', 5, 1, $("#berthedDate").val());
    });

    function firstRowRenderer(instance, td, row, col, prop, value, cellProperties) {
        Handsontable.renderers.TextRenderer.apply(this, arguments);
        td.style.fontWeight = 'bold';
        td.style.color = '#ffffff';
        td.style.background = '#5F9EA0';
    }

    });


